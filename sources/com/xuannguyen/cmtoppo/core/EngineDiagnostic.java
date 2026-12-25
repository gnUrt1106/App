package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.tracing.Trace;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public abstract class EngineDiagnostic {
    public static final String command;
    public static final String rootCommand;

    static {
        ShellBridge.Companion.getClass();
        List list = PrivilegedRootTransport.TCP_CLIENTS;
        command = ObjectListKt$$ExternalSyntheticOutline0.m("{ /system/bin/timeout -k 1 12 /system/bin/sh -c ", Trace.quote("line() {\n    label=$1; shift\n    value=$(\"$@\" 2>&1 | /system/bin/head -c 2048)\n    printf '%s\\n' \"${value:-Unavailable}\" | /system/bin/sed \"s|^|$label |\"\n}\nfor p in /system/bin/update_engine /system/bin/update_engine_client; do\n    line engine_binary /system/bin/timeout 2 /system/bin/sha256sum \"$p\"\ndone\nflags=$(/system/bin/timeout 2 /system/bin/update_engine_client --help 2>&1 |\n    /system/bin/grep -oE '^[[:space:]]*-{1,2}[a-z][a-z0-9_]*' |\n    /system/bin/sed 's/^[[:space:]]*--*//' | /system/bin/sort -u | /system/bin/head -c 1024)\nprintf '%s\\n' \"${flags:-Unavailable}\" | /system/bin/sed 's/^/engine_client_flag /'\nline engine_status /system/bin/timeout -k 1 3 /system/bin/update_engine_client --follow\nline ro.boot.snapshot_merge.status /system/bin/getprop ro.boot.snapshot_merge.status\nprops=$(/system/bin/getprop | /system/bin/grep '^\\[ro\\.virtual_ab\\.' | /system/bin/head -c 2048)\nprintf '%s\\n' \"${props:-Unavailable}\" | /system/bin/sed 's/^/engine_property /'\nfor p in /system/etc/security/otacerts.zip /my_engineering/etc/security/otacerts.zip /product/etc/security/otacerts.zip /vendor/etc/security/otacerts.zip /system_ext/etc/security/otacerts.zip /odm/etc/security/otacerts.zip; do\n    if [ -f \"$p\" ]; then\n        line \"engine_cert_bytes $p\" /system/bin/stat -L -c %s \"$p\"\n        line engine_cert_sha256 /system/bin/timeout 2 /system/bin/sha256sum \"$p\"\n    fi\ndone\nline engine_mnt_diagnostics /system/bin/readlink /proc/$$/ns/mnt\nline ro.product.ab_ota_partitions /system/bin/getprop ro.product.ab_ota_partitions\nfor p in /dev/block/by-name/*_a; do\n    if [ -e \"${p%_a}_b\" ]; then\n        name=${p##*/}; printf 'engine_ab_pair %s %s\\n' \"$name\" \"${name%_a}_b\"\n    fi\ndone\nset -- $(/system/bin/df -Pk /data 2>/dev/null | /system/bin/tail -n 1)\navailable=${4:-}\ncase \"$available\" in\n    ''|*[!0-9]*) echo 'engine_data_free_kib Unavailable';;\n    *) printf 'engine_data_free_kib %s\\n' \"$available\";;\nesac"), " || echo 'engine Unavailable'; } 2>/dev/null | /system/bin/head -c 10000");
        rootCommand = ObjectListKt$$ExternalSyntheticOutline0.m("{ /system/bin/timeout -k 1 20 /system/bin/sh -c ", Trace.quote("line() {\n    label=$1; shift\n    value=$(\"$@\" 2>&1 | /system/bin/head -c 2048)\n    printf '%s\\n' \"${value:-Unavailable}\" | /system/bin/sed \"s|^|$label |\"\n}\nline engine_mnt_root /system/bin/readlink /proc/$$/ns/mnt\npids=$(/system/bin/pidof update_engine)\nif [ -z \"$pids\" ]; then echo 'engine_mnt_service Unavailable'; fi\nfor pid in $pids; do\n    line \"engine_mnt_service pid=$pid\" /system/bin/readlink /proc/$pid/ns/mnt\ndone\nmeasure() {\n    p=$1\n    [ -b \"$p\" ] || return 0\n    bytes=$(/system/bin/blockdev --getsize64 \"$p\" 2>/dev/null)\n    printf 'engine_partition_bytes %s %s\\n' \"$p\" \"${bytes:-Unavailable}\"\n    digest=$(/system/bin/sha256sum \"$p\" 2>/dev/null) || digest=Unavailable\n    printf 'engine_partition_sha256 %s %s\\n' \"$p\" \"${digest%% *}\"\n}\nfor name in preloader_raw rot_boot_fmc rot_boot_fw; do\n    for slot in a b; do measure \"/dev/block/by-name/${name}_$slot\"; done\ndone\nslot=$(/system/bin/getprop ro.boot.slot_suffix)\ncase \"$slot\" in _a|_b) ;; *) echo 'engine_running_slot Unavailable'; exit 0;; esac\nprintf 'engine_running_slot %s\\n' \"$slot\"\nfor name in system_dlkm_oki mcf_ota; do\n    for dir in /dev/block/mapper /dev/block/by-name; do\n        if [ -b \"$dir/$name$slot\" ]; then measure \"$dir/$name$slot\"; break; fi\n    done\ndone"), " || echo 'engine_hashes Unavailable'; } 2>/dev/null | /system/bin/head -c 4096");
    }

    public static String capture(RuntimePolicy runtimePolicy, ShellBridge$$ExternalSyntheticLambda1 shellBridge$$ExternalSyntheticLambda1, ShellBridge$$ExternalSyntheticLambda1 shellBridge$$ExternalSyntheticLambda2) {
        Object objCreateFailure;
        Object objCreateFailure2;
        if (!runtimePolicy.diagnostics.contains("engine")) {
            return "";
        }
        try {
            objCreateFailure = ShellBridge.diagnostics$lambda$209(shellBridge$$ExternalSyntheticLambda1.f$0, command);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        Throwable thM691exceptionOrNullimpl = Result.m691exceptionOrNullimpl(objCreateFailure);
        if (thM691exceptionOrNullimpl != null) {
            objCreateFailure = ObjectListKt$$ExternalSyntheticOutline0.m("engine Unavailable: ", thM691exceptionOrNullimpl.getClass().getSimpleName(), "\n");
        }
        String str = (String) objCreateFailure;
        try {
            objCreateFailure2 = ShellBridge.diagnostics$lambda$211(shellBridge$$ExternalSyntheticLambda2.f$0, rootCommand);
        } catch (Throwable th2) {
            objCreateFailure2 = ResultKt.createFailure(th2);
        }
        Throwable thM691exceptionOrNullimpl2 = Result.m691exceptionOrNullimpl(objCreateFailure2);
        if (thM691exceptionOrNullimpl2 != null) {
            objCreateFailure2 = ObjectListKt$$ExternalSyntheticOutline0.m("engine_hashes Unavailable: ", thM691exceptionOrNullimpl2.getClass().getSimpleName(), "\n");
        }
        List list = ErrorReport.files;
        return runtimePolicy.clipDiagnostic(ErrorReport.redact$app(str + "\n" + ((String) objCreateFailure2)));
    }
}
