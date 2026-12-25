package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.tracing.Trace;
import com.xuannguyen.cmtoppo.service.ServiceClient$post$1;
import java.io.File;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.UnsignedKt;
import kotlin.collections.AbstractMap$$ExternalSyntheticLambda0;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.ReversedListReadOnly;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__IndentKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class TemporaryRootCleanup {
    public static final Regex K_SU_REGEX;
    public static final ArrayList launchers;
    public static final ArrayList n6SidecarPaths;
    public static final List persistentLaunchers;
    public static final ArrayList playIntegrityFixedPurgePaths;
    public static final List volatileLaunchers;

    static {
        List listListOf = UnsignedKt.listOf((Object[]) new String[]{"/data/local/tmp/su", "/data/local/tmp/.n6f/su", "/data/local/tmp/.n6g/su", "/data/local/tmp/.k5/su", "/data/local/tmp/.k7/su", "/data/local/tmp/.k8/su", "/data/local/tmp/.k9/su", "/data/local/tmp/.k10/su", "/data/local/tmp/.k11/su", "/data/local/tmp/.k12/su", "/data/local/tmp/.k13/su", "/data/local/tmp/.m1/su", "/data/local/tmp/.v98260/su"});
        persistentLaunchers = listListOf;
        List listListOf2 = UnsignedKt.listOf((Object[]) new String[]{"/data/local/tmp/.k8", "/data/local/tmp/.k8s", "/data/local/tmp/.k8a", "/data/local/tmp/.k9", "/data/local/tmp/.k9s", "/data/local/tmp/.k9a"});
        List listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"/data/local/tmp/.k10", "/data/local/tmp/.k10s", "/data/local/tmp/.k10a", "/data/local/tmp/.k11", "/data/local/tmp/.k11s", "/data/local/tmp/.k11a", "/data/local/tmp/.k12", "/data/local/tmp/.k12s", "/data/local/tmp/.k12a", "/data/local/tmp/.k13", "/data/local/tmp/.k13s", "/data/local/tmp/.k13a"});
        ArrayList arrayListPlus = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) listListOf2, (Iterable) listListOf3), (Iterable) UnsignedKt.listOf((Object[]) new String[]{"/data/local/tmp/.m1", "/data/local/tmp/.m1s", "/data/local/tmp/.m1a", "/data/local/tmp/.n6cn", "/data/local/tmp/.n8b", "/data/local/tmp/sur3", "/data/local/tmp/.mod", "/data/local/tmp/.mod.out", "/data/local/tmp/.mp", "/data/local/tmp/.cp", "/data/local/tmp/.cc.log", "/tmp/.n6cn", "/tmp/root_cmd.sh", "/tmp/fullroot.ok", "/data/local/tmp/.v98260", "/data/local/tmp/pc98260-root.sock", "/data/local/tmp/ksu_stage.sh", "/data/local/tmp/ksud-init.log", "/data/local/tmp/ksud_run"})), (Iterable) UnsignedKt.listOf((Object[]) new String[]{"/data/local/tmp/.k5", "/data/local/tmp/.k5s", "/data/local/tmp/.k5a", "/data/local/tmp/.k7", "/data/local/tmp/.k7s", "/data/local/tmp/.k7a", "/data/local/tmp/.n6f", "/data/local/tmp/.n6g", "/data/local/tmp/.n6root", "/data/local/tmp/.cmt-n6root-carrier-boot.json", "/data/local/tmp/cmt-staging", "/data/local/tmp/ch", "/data/local/tmp/nv_bak", "/data/local/tmp/.rmx5200", "/data/local/tmp/.pma110", "/data/local/tmp/.opd2515", "/data/local/tmp/.rmx5210", "/data/local/tmp/.phn110", "/data/local/tmp/payload.sh", "/data/local/tmp/.stash", "/data/local/tmp/.ksud_tmp", "/data/local/tmp/policy.bin", "/data/local/tmp/capdump"}));
        n6SidecarPaths = arrayListPlus;
        playIntegrityFixedPurgePaths = CollectionsKt.plus((Collection) arrayListPlus, (Iterable) UnsignedKt.listOf((Object[]) new String[]{"/data/local/tmp/su", "/data/local/tmp/n6pre.so", "/data/local/tmp/.cmt-temp-su.sha256", "/data/local/tmp/pkl", "/data/local/tmp/cmtoppo-core", "/data/local/tmp/.cmt-temp-cleanup"}));
        K_SU_REGEX = new Regex("^/data/local/tmp/\\.((?:k|m)\\d+|v98260)/su$");
        List listListOf4 = UnsignedKt.listOf((Object[]) new String[]{"/tmp/su", "/tmp/subin_cph2841/su", "/tmp/subin_cve64560/su", "/tmp/.p98260c/su", "/tmp/.n6cn/su"});
        volatileLaunchers = listListOf4;
        launchers = CollectionsKt.plus((Collection) listListOf, (Iterable) listListOf4);
    }

    public static String backupNameFor(String str, boolean z) {
        int iHashCode = str.hashCode();
        if (iHashCode != -904661489) {
            if (iHashCode != -904631698) {
                if (iHashCode == -238698636 && str.equals("/data/local/tmp/su")) {
                    return z ? "su.disabled" : "su";
                }
            } else if (str.equals("/data/local/tmp/.n6g/su")) {
                return z ? "n6g-su.disabled" : "n6g-su";
            }
        } else if (str.equals("/data/local/tmp/.n6f/su")) {
            return z ? "n6f-su.disabled" : "n6f-su";
        }
        MatcherMatchResult matcherMatchResultMatchEntire = K_SU_REGEX.matchEntire(str);
        if (matcherMatchResultMatchEntire == null) {
            throw new IllegalStateException("Unsupported persistent launcher path: ".concat(str).toString());
        }
        String str2 = ((ReversedListReadOnly) matcherMatchResultMatchEntire.getGroupValues()).get(1) + "-su";
        return z ? str2.concat(".disabled") : str2;
    }

    public static String directory(String str) {
        if (ErrorCode$EnumUnboxingLocalUtility.m726m("[a-f0-9]{8}(?:-[a-f0-9]{4}){3}-[a-f0-9]{12}", str)) {
            return "/data/local/tmp/.cmt-temp-cleanup/".concat(str);
        }
        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
        return null;
    }

    public static String hardPurgeForPlayIntegrityScript(String str, boolean z, boolean z2) {
        if (str != null && !ErrorCode$EnumUnboxingLocalUtility.m726m("[a-f0-9]{8}(?:-[a-f0-9]{4}){3}-[a-f0-9]{12}", str)) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return null;
        }
        ShellBridge.Companion companion = ShellBridge.Companion;
        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.distinct(playIntegrityFixedPurgePaths), " ", null, null, null, 62);
        String str2 = z2 ? "1" : "0";
        String str3 = "";
        String str4 = z ? "test \"$cur_uid\" = 2000 || test \"$cur_uid\" = 0 || exit 1" : "";
        if (str != null) {
            companion.getClass();
            List list = PrivilegedRootTransport.TCP_CLIENTS;
            str3 = "test \"$(cat /proc/sys/kernel/random/boot_id)\" = " + ((Object) Trace.quote(str));
        }
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("\n            set -eu\n            cur_uid=$(id -u)\n            ", str4, "\n            test -d /data/local/tmp && test ! -L /data/local/tmp || exit 1\n            ", str3, "\n            proc_dir=\"/proc\"\n            allow_live_agent=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, str2, "\n            is_ancestor_pid() {\n              target=\"$1\"\n              cur=\"$$\"\n              depth=0\n              while test -n \"$cur\" && test \"$cur\" -gt 1 && test \"$depth\" -lt 32; do\n                if test \"$cur\" = \"$target\"; then return 0; fi\n                nxt=\"\"\n                if test -r \"$proc_dir/$cur/status\"; then\n                  while IFS= read -r line; do\n                    case \"$line\" in\n                      PPid:*) set -- $line; nxt=\"${2:-}\"; break ;;\n                    esac\n                  done < \"$proc_dir/$cur/status\"\n                fi\n                case \"$nxt\" in ''|*[!0-9]*) break ;; esac\n                if test \"$nxt\" = \"$cur\"; then break; fi\n                cur=\"$nxt\"\n                depth=$((depth + 1))\n              done\n              return 1\n            }\n            extract_agent_pid() {\n              case \"$1\" in\n                /data/local/tmp/agent.[0-9]*.cmd|/data/local/tmp/agent.[0-9]*.exit|/data/local/tmp/agent.[0-9]*.hb|/data/local/tmp/agent.[0-9]*.res)\n                  base=${1##*/}\n                  ap=${base#agent.}\n                  ap=${ap%%.*}\n                  case \"$ap\" in\n                    ''|*[!0-9]*) ;;\n                    *) if test \"$ap\" -gt 1; then printf '%s' \"$ap\"; fi ;;\n                  esac\n                  ;;\n              esac\n            }\n            if test \"$cur_uid\" = 0 && test -d \"$proc_dir\"; then\n              for item in /data/local/tmp/agent.[0-9]*.hb /data/local/tmp/agent.[0-9]*.cmd /data/local/tmp/agent.[0-9]*.res /data/local/tmp/agent.[0-9]*.exit; do\n                if test ! -e \"$item\" || test -L \"$item\"; then continue; fi\n                ap=$(extract_agent_pid \"$item\")\n                if test -n \"$ap\" && test -d \"$proc_dir/$ap\"; then\n                  if ! is_ancestor_pid \"$ap\"; then\n                    ap_uid=\"\"\n                    if test -r \"$proc_dir/$ap/status\"; then\n                      while IFS= read -r line; do\n                        case \"$line\" in\n                          Uid:*) set -- $line; ap_uid=\"${2:-}\"; break ;;\n                        esac\n                      done < \"$proc_dir/$ap/status\"\n                    fi\n                    ap_exe=$(readlink \"$proc_dir/$ap/exe\" 2>/dev/null || true)\n                    ap_cmd=$(tr '\\000' ' ' < \"$proc_dir/$ap/cmdline\" 2>/dev/null || true)\n                    case \"$ap_uid\" in\n                      0|2000)\n                        case \"$ap_exe|$ap_cmd\" in\n                          *system_server*|*zygote*|*/adbd*|*/init*) ;;\n                          */data/local/tmp/*|*cmt*|*agent.*)\n                            kill -9 \"$ap\" 2>/dev/null || true\n                            ;;\n                        esac\n                        ;;\n                    esac\n                  fi\n                fi\n              done\n            fi\n            purge_entry() {\n              p=\"$1\"\n              if test -L \"$p\"; then return 0; fi\n              if test -e \"$p\"; then rm -rf \"$p\" || true; fi\n            }\n            for item in ", strJoinToString$default, "; do\n              purge_entry \"$item\"\n            done\n            for item in /data/local/tmp/.k[0-9]* /data/local/tmp/.m[0-9]* /data/local/tmp/.sc[0-9]* /data/local/tmp/.sc_n6cn_* /data/local/tmp/agent.[0-9]*.cmd /data/local/tmp/agent.[0-9]*.exit /data/local/tmp/agent.[0-9]*.hb /data/local/tmp/agent.[0-9]*.res /data/local/tmp/cmt-finish-*; do\n              purge_entry \"$item\"\n            done\n            sync\n            for item in /data/local/tmp/agent.[0-9]*.cmd /data/local/tmp/agent.[0-9]*.exit /data/local/tmp/agent.[0-9]*.hb /data/local/tmp/agent.[0-9]*.res; do\n              purge_entry \"$item\"\n            done\n            leftovers=\"\"\n            check_leftover() {\n              p=\"$1\"\n              if test -L \"$p\"; then return 0; fi\n              if test -e \"$p\"; then\n                if test \"$allow_live_agent\" = 1; then\n                  ap=$(extract_agent_pid \"$p\")\n                  if test -n \"$ap\" && test -d \"$proc_dir/$ap\" && is_ancestor_pid \"$ap\"; then\n                    rm -f \"$p\" 2>/dev/null || true\n                    printf 'CMT_PLAY_INTEGRITY_PURGE_ACTIVE_AGENT: %s\\n' \"$p\"\n                    return 0\n                  fi\n                fi\n                if test -z \"$leftovers\"; then leftovers=\"$p\"; else leftovers=\"$leftovers,$p\"; fi\n              fi\n            }\n            for item in ");
        sbM3m.append(strJoinToString$default);
        sbM3m.append("; do\n              check_leftover \"$item\"\n            done\n            for item in /data/local/tmp/.k[0-9]* /data/local/tmp/.m[0-9]* /data/local/tmp/.sc[0-9]* /data/local/tmp/.sc_n6cn_* /data/local/tmp/agent.[0-9]*.cmd /data/local/tmp/agent.[0-9]*.exit /data/local/tmp/agent.[0-9]*.hb /data/local/tmp/agent.[0-9]*.res /data/local/tmp/cmt-finish-*; do\n              check_leftover \"$item\"\n            done\n            if test -n \"$leftovers\"; then\n              printf 'CMT_PLAY_INTEGRITY_PURGE_LEFTOVER: %s\\n' \"$leftovers\"\n              exit 1\n            fi\n            printf 'CMT_PLAY_INTEGRITY_PURGE_CLEAN\\n'\n        ");
        return StringsKt__IndentKt.trimIndent(sbM3m.toString()).concat("\n");
    }

    public static String observedPhase(boolean z, boolean z2, ArrayList arrayList, boolean z3, int i) {
        if (!z) {
            return "POWER_UNKNOWN";
        }
        if (!z2) {
            return "UNOBSERVED";
        }
        int i2 = 0;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                if (Intrinsics.areEqual((String) obj, "INSPECTION_FAILED")) {
                    return "INSPECTION_FAILED";
                }
            }
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            while (i2 < size2) {
                Object obj2 = arrayList.get(i2);
                i2++;
                if (!Intrinsics.areEqual((String) obj2, "ABSENT")) {
                    return "ROOT_REMAINS";
                }
            }
        }
        if (z3) {
            return i > 0 ? "PARTIAL_CLEANUP" : "CLEAN_BOOT_OBSERVED";
        }
        return "SECURITY_STATE_UNCONFIRMED";
    }

    public static String postbootRetireScript$default(String str, String str2, String str3, boolean z, ArrayList arrayList) {
        String strTrimIndent;
        if (!ErrorCode$EnumUnboxingLocalUtility.m$1(str2, "[a-f0-9]{8}(?:-[a-f0-9]{4}){3}-[a-f0-9]{12}", str2)) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return null;
        }
        if (str3 != null && !ErrorCode$EnumUnboxingLocalUtility.m726m("[a-f0-9]{64}", str3)) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return null;
        }
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList));
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                arrayList2.add((String) ((Pair) obj).first);
            }
            if (CollectionsKt.distinct(arrayList2).size() == arrayList.size()) {
                int size2 = arrayList.size();
                while (i < size2) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    Pair pair = (Pair) obj2;
                    String str4 = (String) pair.first;
                    String str5 = (String) pair.second;
                    if (!persistentLaunchers.contains(str4)) {
                        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                        return null;
                    }
                    if (str5 != null && !ErrorCode$EnumUnboxingLocalUtility.m726m("[a-f0-9]{64}", str5)) {
                        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                        return null;
                    }
                }
                String strDirectory = directory(str);
                String strConcat = strDirectory.concat("/backup");
                ServiceClient$post$1 serviceClient$post$1 = new ServiceClient$post$1(1, ShellBridge.Companion, ShellBridge.Companion.class, "quote", "quote(Ljava/lang/String;)Ljava/lang/String;", 0, (byte) 22);
                AbstractMap$$ExternalSyntheticLambda0 abstractMap$$ExternalSyntheticLambda0 = new AbstractMap$$ExternalSyntheticLambda0((byte) 11);
                abstractMap$$ExternalSyntheticLambda0.f$0 = serviceClient$post$1;
                VarHandle.storeStoreFence();
                String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, "\n", null, null, abstractMap$$ExternalSyntheticLambda0, 30);
                Object objInvoke = serviceClient$post$1.invoke(str2);
                Object objInvoke2 = serviceClient$post$1.invoke(strDirectory);
                Object objInvoke3 = serviceClient$post$1.invoke(strConcat);
                if (str3 == null) {
                    strTrimIndent = "";
                } else {
                    strTrimIndent = StringsKt__IndentKt.trimIndent("\n              n6=/data/local/tmp/n6pre.so\n              if test -f \"$n6\" && test ! -L \"$n6\"; then\n                nhash=$(sha256sum \"$n6\")\n                if test \"${nhash%% *}\" = " + serviceClient$post$1.invoke(str3) + "; then\n                  mv \"$n6\" \"$backup/n6pre.so.disabled\" && moved=$((moved+1)) || skipped=$((skipped+1))\n                fi\n              fi\n            ");
                }
                String strJoinToString$default2 = CollectionsKt.joinToString$default(n6SidecarPaths, " ", null, null, null, 62);
                String str6 = z ? "core=/data/local/tmp/cmtoppo-core\nif test -d \"$core\" && test ! -L \"$core\"; then\n  mv \"$core\" \"$backup/cmtoppo-core\" && moved=$((moved+1)) || skipped=$((skipped+1))\nfi" : "";
                StringBuilder sb = new StringBuilder("\n            set -eu\n            set -eu\ntest \"$(id -u)\" = 2000\ntest -d /data/local/tmp && test ! -L /data/local/tmp && test -w /data/local/tmp || exit 1\nfor lock in /data/local/tmp/.cmtoppo.lock /data/local/tmp/.cmtoppo-root.lock; do\n  test ! -L \"$lock\"\n  if test -e \"$lock\"; then test -f \"$lock\"; test \"$(stat -c '%h' \"$lock\")\" = 1; fi\ndone\nif test -r /data/local/tmp/.cmtoppo.lock; then\n  exec 8</data/local/tmp/.cmtoppo.lock\n  /system/bin/flock -n 0 <&8\nelse\n  # No staging files are moved when the legacy root-owned lock is unreadable.\n  printf 'CMT_FLASH_LOCK_UNOBSERVED\\n'\nfi\nexec 9>>/data/local/tmp/.cmtoppo-root.lock\n/system/bin/flock -n 0 <&9\ntest \"$(getprop sys.boot_completed)\" = 1\ncase \"$(getprop ro.boot.snapshot_merge.status)\" in ''|none) ;; *) exit 1;; esac\nawk '$5 ~ /^\\/data\\/local\\/tmp\\// { found=1 } END { exit found }' /proc/self/mountinfo\ntest ! -L /tmp\nif test -e /tmp; then test -d /tmp; test \"$(stat -f -c '%T' /tmp)\" = tmpfs; fi\nprintf 'CMT_TEMP_ADB_GUARDS_PASSED\\n'\n            test \"$(cat /proc/sys/kernel/random/boot_id)\" = ");
                sb.append(objInvoke);
                sb.append("\n            umask 077\n            report=");
                sb.append(objInvoke2);
                sb.append("\n            backup=");
                sb.append(objInvoke3);
                sb.append("\n            test -d \"$report\" && test ! -L \"$report\" || exit 1\n            mkdir \"$backup\"\n            test \"$(stat -c '%d' /data/local/tmp)\" = \"$(stat -c '%d' \"$backup\")\"\n            moved=0\n            skipped=0\n            ");
                sb.append(strJoinToString$default);
                sb.append("\n            ");
                ObjectListKt$$ExternalSyntheticOutline0.m(sb, strTrimIndent, "\n            pin=/data/local/tmp/.cmt-temp-su.sha256\n            if test -f \"$pin\" && test ! -L \"$pin\"; then rm -f \"$pin\" || true; fi\n            pkl=/data/local/tmp/pkl\n            if test -f \"$pkl\" && test ! -L \"$pkl\"; then rm -f \"$pkl\" || true; fi\n            for sidecar in ", strJoinToString$default2, "; do\n              if test -e \"$sidecar\" && test ! -L \"$sidecar\"; then rm -rf \"$sidecar\" || true; fi\n            done\n            for kdir in /data/local/tmp/.k[0-9]* /data/local/tmp/.m[0-9]*; do\n              if test -e \"$kdir\" && test ! -L \"$kdir\"; then rm -rf \"$kdir\" || true; fi\n            done\n            for sc in /data/local/tmp/.sc[0-9]* /data/local/tmp/.sc_n6cn_* /data/local/tmp/agent.[0-9]*.cmd /data/local/tmp/agent.[0-9]*.exit /data/local/tmp/agent.[0-9]*.hb /data/local/tmp/agent.[0-9]*.res; do\n              if test -f \"$sc\" && test ! -L \"$sc\"; then rm -f \"$sc\" || true; fi\n            done\n            for fin in /data/local/tmp/cmt-finish-*; do\n              if test -d \"$fin\" && test ! -L \"$fin\"; then rm -rf \"$fin\" || true; fi\n            done\n            ");
                sb.append(str6);
                sb.append("\n            printf '{\"moved\":%s,\"skipped\":%s}\\n' \"$moved\" \"$skipped\" > \"$report/files.tmp\"\n            sync\n            mv \"$report/files.tmp\" \"$report/files.json\"\n            sync\n            printf 'CMT_TEMP_POSTBOOT_RETIRED moved=%s skipped=%s\\n' \"$moved\" \"$skipped\"\n        ");
                return StringsKt__IndentKt.trimIndent(sb.toString()).concat("\n");
            }
        }
        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
        return null;
    }

    public static void requireCompletedJobs(File file) throws IOException {
        String text;
        file.getClass();
        Path path = file.toPath();
        LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
        if (Files.notExists(path, linkOption)) {
            return;
        }
        if (!Files.isDirectory(file.toPath(), linkOption)) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_TEMP_ROOT_JOBS_UNKNOWN");
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_TEMP_ROOT_JOBS_UNREADABLE");
            return;
        }
        for (File file2 : fileArrListFiles) {
            String name = file2.getName();
            if (ErrorCode$EnumUnboxingLocalUtility.m$1(name, "[a-f0-9-]{36}", name)) {
                if (!Files.isDirectory(file2.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                    Util$$ExternalSyntheticLambda2.m$1("CMT_TEMP_ROOT_JOB_UNKNOWN");
                    return;
                }
                List listListOf = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "quarantine.requested", "write.started", "run.admission.requested"});
                if (listListOf.isEmpty()) {
                    continue;
                } else {
                    Iterator it = listListOf.iterator();
                    while (it.hasNext()) {
                        Path pathM = ErrorCode$EnumUnboxingLocalUtility.m(file2, (String) it.next());
                        LinkOption linkOption2 = LinkOption.NOFOLLOW_LINKS;
                        if (!Files.notExists(pathM, linkOption2)) {
                            if (!Files.isRegularFile(ErrorCode$EnumUnboxingLocalUtility.m(file2, "done"), linkOption2)) {
                                Util$$ExternalSyntheticLambda2.m$1("CMT_TEMP_ROOT_JOB_UNFINISHED");
                                return;
                            }
                            File file3 = new File(file2, "executor.protocol");
                            if (!Files.notExists(file3.toPath(), linkOption2)) {
                                if (Files.isRegularFile(file3.toPath(), linkOption2)) {
                                    long length = file3.length();
                                    if (1 <= length && length < 17) {
                                        text = FilesKt.readText(file3, Charsets.UTF_8);
                                    }
                                }
                                Util$$ExternalSyntheticLambda2.m$1("CMT_TEMP_ROOT_PROTOCOL_UNREADABLE");
                                return;
                            }
                            text = "";
                            String string = StringsKt.trim(text).toString();
                            if (!ArraysKt.toSet(new String[]{"", "1", "2"}).contains(string)) {
                                Util$$ExternalSyntheticLambda2.m$1("CMT_TEMP_ROOT_PROTOCOL_UNKNOWN");
                                return;
                            } else {
                                if (!Intrinsics.areEqual(string, "2") || InstallCompletion.acceptedRecord(file2)) {
                                    break;
                                }
                                Util$$ExternalSyntheticLambda2.m$1("CMT_TEMP_ROOT_POSTBOOT_PENDING");
                                return;
                            }
                        }
                    }
                }
            }
        }
    }

    public static String script$default(String str, String str2, List list) throws JSONException {
        str2.getClass();
        list.getClass();
        Pattern patternCompile = Pattern.compile("[a-f0-9]{8}(?:-[a-f0-9]{4}){3}-[a-f0-9]{12}");
        patternCompile.getClass();
        if (!patternCompile.matcher(str2).matches()) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return null;
        }
        if (!list.isEmpty()) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add((String) ((Pair) it.next()).first);
            }
            if (CollectionsKt.distinct(arrayList).size() == list.size()) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    Pair pair = (Pair) it2.next();
                    String str3 = (String) pair.first;
                    String str4 = (String) pair.second;
                    if (!persistentLaunchers.contains(str3)) {
                        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                        return null;
                    }
                    if (str4 != null && !ErrorCode$EnumUnboxingLocalUtility.m726m("[a-f0-9]{64}", str4)) {
                        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                        return null;
                    }
                }
                String strDirectory = directory(str);
                String strConcat = strDirectory.concat("/backup");
                ServiceClient$post$1 serviceClient$post$1 = new ServiceClient$post$1(1, ShellBridge.Companion, ShellBridge.Companion.class, "quote", "quote(Ljava/lang/String;)Ljava/lang/String;", 0, (byte) 23);
                JSONObject jSONObjectPut = new JSONObject().put("schema", 2).put("operationId", str).put("boot", str2).put("backup", strConcat).put("mode", "adb_only").put("scope", "known_launcher_and_volatile_tmp").put("privilegedChecks", "UNOBSERVED");
                String strJoinToString$default = CollectionsKt.joinToString$default(list, "\n", null, null, new RootLog$$ExternalSyntheticLambda0((byte) 20), 30);
                AbstractMap$$ExternalSyntheticLambda0 abstractMap$$ExternalSyntheticLambda0 = new AbstractMap$$ExternalSyntheticLambda0((byte) 10);
                abstractMap$$ExternalSyntheticLambda0.f$0 = serviceClient$post$1;
                VarHandle.storeStoreFence();
                String strJoinToString$default2 = CollectionsKt.joinToString$default(list, "\n", null, null, abstractMap$$ExternalSyntheticLambda0, 30);
                Object objInvoke = serviceClient$post$1.invoke(str);
                Object objInvoke2 = serviceClient$post$1.invoke(str2);
                Object objInvoke3 = serviceClient$post$1.invoke(strDirectory);
                Object objInvoke4 = serviceClient$post$1.invoke(strConcat);
                String string = jSONObjectPut.toString();
                string.getClass();
                Object objInvoke5 = serviceClient$post$1.invoke(string);
                Object objInvoke6 = serviceClient$post$1.invoke(str);
                String string2 = new JSONObject(jSONObjectPut.toString()).put("outcome", "REQUESTED").toString();
                string2.getClass();
                return StringsKt__IndentKt.trimIndent("\n            set -eu\n            exec 3>&1\n            unsent() { trap - EXIT HUP INT TERM; printf 'CMT_TEMP_ROOT_NOT_SENT: %s\\n' " + objInvoke + " >&3; exit 1; }\n            trap unsent EXIT HUP INT TERM\n            set -eu\ntest \"$(id -u)\" = 2000\ntest -d /data/local/tmp && test ! -L /data/local/tmp && test -w /data/local/tmp || exit 1\nfor lock in /data/local/tmp/.cmtoppo.lock /data/local/tmp/.cmtoppo-root.lock; do\n  test ! -L \"$lock\"\n  if test -e \"$lock\"; then test -f \"$lock\"; test \"$(stat -c '%h' \"$lock\")\" = 1; fi\ndone\nif test -r /data/local/tmp/.cmtoppo.lock; then\n  exec 8</data/local/tmp/.cmtoppo.lock\n  /system/bin/flock -n 0 <&8\nelse\n  # No staging files are moved when the legacy root-owned lock is unreadable.\n  printf 'CMT_FLASH_LOCK_UNOBSERVED\\n'\nfi\nexec 9>>/data/local/tmp/.cmtoppo-root.lock\n/system/bin/flock -n 0 <&9\ntest \"$(getprop sys.boot_completed)\" = 1\ncase \"$(getprop ro.boot.snapshot_merge.status)\" in ''|none) ;; *) exit 1;; esac\nawk '$5 ~ /^\\/data\\/local\\/tmp\\// { found=1 } END { exit found }' /proc/self/mountinfo\ntest ! -L /tmp\nif test -e /tmp; then test -d /tmp; test \"$(stat -f -c '%T' /tmp)\" = tmpfs; fi\nprintf 'CMT_TEMP_ADB_GUARDS_PASSED\\n'\n            test \"$(cat /proc/sys/kernel/random/boot_id)\" = " + objInvoke2 + "\n            umask 077\n            report=" + objInvoke3 + "\n            backup=" + objInvoke4 + "\n            test -d \"$report\" && test ! -L \"$report\" || exit 1\n            printf '%s\\n' " + objInvoke5 + " > \"$report/intent.tmp\"\n            sync\n            mv \"$report/intent.tmp\" \"$report/intent.json\"\n            sync\n            exec >\"$report/cleanup.log\" 2>&1\n            mkdir \"$backup\"\n            test \"$(stat -c '%d' /data/local/tmp)\" = \"$(stat -c '%d' \"$backup\")\"\n            rollback() {\n              trap - EXIT HUP INT TERM\n              restored=1\n              " + strJoinToString$default + "\n              printf 'CMT_TEMP_ROOT_POWER_NOT_SENT restored=%s\\n' \"$restored\"\n              if test \"$restored\" = 1; then printf 'CMT_TEMP_ROOT_NOT_SENT: %s\\n' " + objInvoke6 + " >&3; fi\n              sync\n              exit 1\n            }\n            trap rollback EXIT HUP INT TERM\n            moved=0\n            skipped=0\n            " + strJoinToString$default2 + "\n            printf '{\"moved\":%s,\"skipped\":%s}\\n' \"$moved\" \"$skipped\" > \"$report/files.tmp\"\n            sync\n            mv \"$report/files.tmp\" \"$report/files.json\"\n            printf 'CMT_TEMP_FILES_ARCHIVED moved=%s skipped=%s\\n' \"$moved\" \"$skipped\"\n            # Keep live sockets intact; the normal reboot retires volatile /tmp.\n            printf '%s\\n' " + serviceClient$post$1.invoke(string2) + " > \"$report/power.tmp\"\n            sync\n            mv \"$report/power.tmp\" \"$report/power.json\"\n            sync\n            trap - EXIT\n            trap '' HUP INT TERM\n            /system/bin/reboot || true\n            printf 'CMT_TEMP_ROOT_POWER_UNKNOWN\\n' >&3\n        ").concat("\n");
            }
        }
        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
        return null;
    }

    public static ArrayList validatePersistentLaunchers$app(ArrayList arrayList) throws JSONException {
        String string;
        int size = arrayList.size();
        List list = persistentLaunchers;
        if (size == list.size()) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList));
            int size2 = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size2) {
                Object obj = arrayList.get(i2);
                i2++;
                arrayList2.add(((JSONObject) obj).getString("path"));
            }
            if (arrayList2.equals(list)) {
                int size3 = arrayList.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    JSONObject jSONObject = (JSONObject) obj2;
                    String string2 = jSONObject.getString("path");
                    String string3 = jSONObject.getString("state");
                    if (!ArraysKt.toSet(new String[]{"KNOWN", "ABSENT"}).contains(string3)) {
                        Util$$ExternalSyntheticLambda2.m((Object) ErrorCode$EnumUnboxingLocalUtility.m("CMT_TEMP_ROOT_UNKNOWN: ", string2, " state=", string3));
                        return null;
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList));
                int size4 = arrayList.size();
                while (i < size4) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    JSONObject jSONObject2 = (JSONObject) obj3;
                    String string4 = jSONObject2.getString("path");
                    if (Intrinsics.areEqual(jSONObject2.getString("state"), "KNOWN")) {
                        string = jSONObject2.getString("sha256");
                        if (!ErrorCode$EnumUnboxingLocalUtility.m$1(string, "[a-f0-9]{64}", string)) {
                            Util$$ExternalSyntheticLambda2.m$1((Object) ObjectListKt$$ExternalSyntheticOutline0.m("Invalid launcher sha256 for ", string4));
                            return null;
                        }
                    } else {
                        string = null;
                    }
                    arrayList3.add(new Pair(string4, string));
                }
                return arrayList3;
            }
        }
        Util$$ExternalSyntheticLambda2.m("Incomplete persistent launcher inspection");
        return null;
    }
}
