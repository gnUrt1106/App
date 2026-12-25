package com.xuannguyen.cmtoppo.core;

import android.os.Binder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.system.StructStat;
import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ComposerKt$$ExternalSyntheticLambda1;
import androidx.compose.runtime.Recomposer$$ExternalSyntheticLambda4;
import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import androidx.compose.ui.unit.DpKt;
import androidx.core.os.BundleKt;
import androidx.emoji2.text.EmojiProcessor;
import androidx.startup.StartupException;
import androidx.tracing.Trace;
import com.xuannguyen.cmtoppo.BuildConfig;
import com.xuannguyen.cmtoppo.DeviceInfo;
import com.xuannguyen.cmtoppo.DeviceKt;
import com.xuannguyen.cmtoppo.MainActivityKt$App$11$1$2$6$1;
import com.xuannguyen.cmtoppo.service.KeyGenerationFailure;
import com.xuannguyen.cmtoppo.service.License;
import com.xuannguyen.cmtoppo.service.PayloadDelivery;
import com.xuannguyen.cmtoppo.service.ServiceClient$post$1;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.lang.invoke.VarHandle;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.SynchronizedLazyImpl;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__IteratorsJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.ReversedListReadOnly;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.builders.SetBuilder;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import kotlin.sequences.ConstrainedOnceSequence;
import kotlin.sequences.FilteringSequence;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.LinesIterator;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__IndentKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.Dispatcher;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.conscrypt.PSKKeyManager;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class ShellBridge extends IShellBridge.Stub {
    public static final int $stable = 8;
    private static final String BASE = "/data/local/tmp/cmtoppo-core";
    private static final String CORE = "/data/local/tmp/cmtoppo-core/cmt-core";
    public static final Companion Companion = new Companion();
    private static final Regex JOB;
    private static final long REBOOT_TIMEOUT_SECONDS = 900;
    private static final String SU = "/data/local/tmp/su";
    private static final String TCP_HASH = "2db40816cc9baf701d0acb7e4c70581bdf1c424b318d41053c7426507246e340";
    private final String apk;
    private final Object evacuationLock = new Object();
    private String bootDiagnosticPlan;
    private int calls;
    private final Lazy deviceIsVivo$delegate;
    private volatile float engineLiveFraction;
    private volatile long engineLivePolledAt;
    private volatile String engineLiveStatus;
    private volatile long engineLiveUpdatedAt;
    private final Object engineObserverLock;
    private Process engineObserverProcess;
    private HistoricalSessionPolicy.InterruptedObserverHandle inspectableAccess;
    private boolean keyFailureDiagnostic;
    private final Object lifetime;
    private String observerLeasePrefix;
    private File observerNativeBootFile;
    private String observerObservedPhase;
    private int observerPid;
    private String observerSignatureHash;
    private boolean observerSingleFirePerBoot;
    private String observerWireHash;
    private final int ownerUid;
    private boolean reserveFailureDiagnostic;
    private boolean retiring;
    private final PrivilegedRootTransport rootTransport;
    private boolean secondaryUserFailureDiagnostic;
    private SupportDecision supportDecision;
    private List<UeCatalog.KernelRoot> trustedKernelRoots;
    private RuntimePackage trustedRuntime;
    private volatile HistoricalSessionPolicy.InterruptedObserverHandle writeObserver;
    private boolean x10LayoutFailureDiagnostic;
    private boolean x10pmLayoutFailureDiagnostic;

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class Companion {
        public static String buildPostPurgeRootLockCleanupScript$app(int i) {
            if (i < 0) {
                Util$$ExternalSyntheticLambda2.m("Invalid protectPid");
                return null;
            }
            return StringsKt__IndentKt.trimIndent("\n                cmt_lock=\"/data/local/tmp/.cmtoppo-root.lock\"\n                cmt_protect_pid=" + i + "\n                cmt_is_ancestor() {\n                  _t=\"$1\"\n                  _c=\"$$\"\n                  _d=0\n                  while [ -n \"$_c\" ] && [ \"$_c\" -gt 1 ] && [ \"$_d\" -lt 32 ]; do\n                    if [ \"$_c\" = \"$_t\" ]; then return 0; fi\n                    _n=\"\"\n                    if [ -r \"/proc/$_c/status\" ]; then\n                      while IFS= read -r _ln; do\n                        case \"$_ln\" in\n                          PPid:*) set -- $_ln; _n=\"${2:-}\"; break ;;\n                        esac\n                      done < \"/proc/$_c/status\"\n                    fi\n                    case \"$_n\" in ''|*[!0-9]*) break ;; esac\n                    if [ \"$_n\" = \"$_c\" ]; then break; fi\n                    _c=\"$_n\"\n                    _d=$((_d + 1))\n                  done\n                  return 1\n                }\n                cmt_is_protected_proc() {\n                  _p=\"$1\"\n                  if [ -z \"$_p\" ] || [ \"$_p\" -le 1 ] || [ \"$_p\" = \"$cmt_protect_pid\" ] || [ \"$_p\" = \"$$\" ]; then\n                    return 0\n                  fi\n                  _comm=\"\"\n                  if [ -r \"/proc/$_p/comm\" ]; then\n                    IFS= read -r _comm < \"/proc/$_p/comm\" || true\n                  fi\n                  case \"$_comm\" in\n                    update_engine|app_process|app_process64|app_process32) return 0 ;;\n                  esac\n                  _cmd=$(/system/bin/tr '\\0' ' ' < \"/proc/$_p/cmdline\" 2>/dev/null || true)\n                  case \"$_cmd\" in\n                    *update_engine*|*app_process*) return 0 ;;\n                  esac\n                  return 1\n                }\n                cmt_non_anc=\"\"\n                cmt_anc=\"\"\n                for _pdir in /proc/[0-9]*; do\n                  _pid=\"${_pdir#/proc/}\"\n                  case \"$_pid\" in ''|*[!0-9]*) continue ;; esac\n                  if cmt_is_protected_proc \"$_pid\"; then continue; fi\n                  _hit=0\n                  if [ -r \"$_pdir/comm\" ]; then\n                    IFS= read -r _c < \"$_pdir/comm\" || true\n                    if [ \"$_c\" = \"ghostkey\" ]; then _hit=1; fi\n                  fi\n                  if [ \"$_hit\" = 0 ] && [ -d \"$_pdir/fd\" ]; then\n                    for _fd in \"$_pdir\"/fd/*; do\n                      [ -L \"$_fd\" ] || continue\n                      _lnk=$(/system/bin/readlink \"$_fd\" 2>/dev/null || true)\n                      case \"$_lnk\" in\n                        \"$cmt_lock\"|\"$cmt_lock (deleted)\") _hit=1; break ;;\n                      esac\n                    done\n                  fi\n                  if [ \"$_hit\" = 1 ]; then\n                    if cmt_is_ancestor \"$_pid\"; then\n                      cmt_anc=\"$cmt_anc $_pid\"\n                    else\n                      cmt_non_anc=\"$cmt_non_anc $_pid\"\n                    fi\n                  fi\n                done\n                for _kp in $cmt_non_anc; do\n                  kill -9 \"$_kp\" 2>/dev/null || true\n                done\n                if [ -n \"$cmt_anc\" ]; then\n                  _reap_cmd='for _fdp in /proc/$$/fd/*; do _f=\"${_fdp##*/}\"; case \"$_f\" in \"\"|*[!0-9]*) continue ;; 0|1|2) continue ;; esac; eval \"exec ${_f}>&-\" 2>/dev/null || true; done; /system/bin/sleep 0.15 2>/dev/null || /system/bin/sleep 1; _lock=\"$1\"; shift; for _ap in \"$@\"; do kill -9 \"$_ap\" 2>/dev/null || true; done; /system/bin/sleep 0.1 2>/dev/null || true; if [ -f \"$_lock\" ] && [ ! -L \"$_lock\" ] && (exec 8<\"$_lock\" && /system/bin/flock -n 0 <&8) 2>/dev/null; then /system/bin/rm -f \"$_lock\" 2>/dev/null || true; fi'\n                  if [ -x /system/bin/setsid ]; then\n                    /system/bin/setsid /system/bin/sh -c \"$_reap_cmd\" _ \"$cmt_lock\" $cmt_anc >/dev/null 2>&1 </dev/null &\n                  elif [ -x /system/bin/toybox ]; then\n                    /system/bin/toybox setsid /system/bin/sh -c \"$_reap_cmd\" _ \"$cmt_lock\" $cmt_anc >/dev/null 2>&1 </dev/null &\n                  else\n                    nohup /system/bin/sh -c \"$_reap_cmd\" _ \"$cmt_lock\" $cmt_anc >/dev/null 2>&1 </dev/null &\n                  fi\n                else\n                  if [ -f \"$cmt_lock\" ] && [ ! -L \"$cmt_lock\" ] && (exec 8<\"$cmt_lock\" && /system/bin/flock -n 0 <&8) 2>/dev/null; then\n                    /system/bin/rm -f \"$cmt_lock\" 2>/dev/null || true\n                  fi\n                fi\n            ").concat("\n");
        }

        public static List conversionOtaCommands$app(JSONObject jSONObject, boolean z, boolean z2) throws JSONException {
            jSONObject.getClass();
            if (!jSONObject.optBoolean("present")) {
                Util$$ExternalSyntheticLambda2.m$1("OTA package is unavailable");
                return null;
            }
            JSONArray jSONArray = jSONObject.getJSONArray("componentNames");
            int length = jSONArray.length();
            if (1 > length || length >= 513 || jSONArray.length() != jSONObject.getInt("components")) {
                Util$$ExternalSyntheticLambda2.m$1("Invalid OTA component inventory");
                return null;
            }
            int i = 0;
            IntRange intRangeUntil = UnsignedKt.until(0, jSONArray.length());
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil));
            Iterator it = intRangeUntil.iterator();
            while (true) {
                IntProgressionIterator intProgressionIterator = (IntProgressionIterator) it;
                if (!intProgressionIterator.hasNext) {
                    break;
                }
                arrayList.add(jSONArray.getString(intProgressionIterator.nextInt()));
            }
            if (CollectionsKt.distinct(arrayList).size() == arrayList.size()) {
                if (!arrayList.isEmpty()) {
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        String str = (String) obj;
                        if (ErrorCode$EnumUnboxingLocalUtility.m$1(str, "[A-Za-z_$][A-Za-z0-9_$.]*", str)) {
                        }
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList));
                int size2 = arrayList.size();
                while (i < size2) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ShellBridge.Companion.getClass();
                    List list = PrivilegedRootTransport.TCP_CLIENTS;
                    arrayList2.add("/system/bin/runcon u:r:shell:s0 /system/bin/cmd package disable --user 0 " + Trace.quote("com.oplus.ota/" + ((String) obj2)) + " >/dev/null");
                }
                if (z) {
                    return UnsignedKt.listOf("/system/bin/runcon u:r:shell:s0 /system/bin/cmd package disable-user --user 0 com.oplus.ota");
                }
                return CollectionsKt.plus((!z2 || jSONObject.optBoolean("packageEnabled", true)) ? EmptyList.INSTANCE : UnsignedKt.listOf("/system/bin/runcon u:r:shell:s0 /system/bin/cmd package enable --user 0 com.oplus.ota"), (Iterable) arrayList2);
            }
            Util$$ExternalSyntheticLambda2.m$1("Invalid OTA component name");
            return null;
        }

        public static String keepPrewriteObserverRefreshScript$app(String str, String str2, String str3, String str4) {
            str.getClass();
            str2.getClass();
            for (String str5 : UnsignedKt.listOf((Object[]) new String[]{str3, str4})) {
                if (!ErrorCode$EnumUnboxingLocalUtility.m727m("[a-f0-9]{64}", str5, str5)) {
                    Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                    return null;
                }
            }
            List list = PrivilegedRootTransport.TCP_CLIENTS;
            String strQuote = Trace.quote(str);
            String strQuote2 = Trace.quote(str2);
            String strQuote3 = Trace.quote(str3);
            String strQuote4 = Trace.quote(str4);
            StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("\n                set -eu\n                job=", strQuote, "\n                apk=", strQuote2, "\n                newsha=");
            sbM3m.append(strQuote3);
            sbM3m.append("\n                contract=");
            sbM3m.append(strQuote4);
            sbM3m.append("\n                for m in preflight.ok write.started engine.session engine.step art-source.json art-target-boot.json quarantine.requested preservation-private done; do\n                  if test -e \"$job/$m\"; then exit 0; fi\n                done\n                test -f \"$job/ota.prepare.ok\" && test ! -L \"$job/ota.prepare.ok\"\n                test \"$(cat \"$job/ota.prepare.ok\")\" = \"$contract\"\n                test -f \"$job/prepare.apk.sha\" && test ! -L \"$job/prepare.apk.sha\"\n                oldsha=$(tr -d '\\r\\n' < \"$job/prepare.apk.sha\")\n                case \"$oldsha\" in *[!0-9a-f]*) exit 1;; esac\n                test \"${#oldsha}\" -eq 64\n                curapk=\"\"\n                if test -f \"$job/prepare.apk\" && test ! -L \"$job/prepare.apk\"; then curapk=$(cat \"$job/prepare.apk\"); fi\n                curusersapk=\"\"\n                if test -f \"$job/users.apk\" && test ! -L \"$job/users.apk\"; then curusersapk=$(cat \"$job/users.apk\"); fi\n                curuserssha=\"\"\n                if test -f \"$job/users.apk.sha\" && test ! -L \"$job/users.apk.sha\"; then curuserssha=$(tr -d '\\r\\n' < \"$job/users.apk.sha\"); fi\n                if test \"$oldsha\" != \"$newsha\" || test \"$curapk\" != \"$apk\" || test ! -f \"$curapk\" || (test -n \"$curuserssha\" && test \"$curuserssha\" != \"$newsha\") || (test -n \"$curusersapk\" && (test \"$curusersapk\" != \"$apk\" || test ! -f \"$curusersapk\")); then\n                  uid=$(stat -c '%u' \"$job\")\n                  check_out=$(CLASSPATH=\"$apk\" /system/bin/runcon u:r:shell:s0 /system/bin/app_process /system/bin com.xuannguyen.cmtoppo.core.OtaBlock prepare-check)\n                  test \"$check_out\" = \"CMT_OTA_PREPARE_CHECKED\"\n                  for f in prepare.apk prepare.apk.sha users.apk users.apk.sha; do\n                    if test -f \"$job/$f\" && test ! -L \"$job/$f\" && test ! -e \"$job/$f.before-$oldsha\"; then\n                      cp \"$job/$f\" \"$job/$f.before-$oldsha\"\n                      chown \"$uid\" \"$job/$f.before-$oldsha\"\n                      chmod 600 \"$job/$f.before-$oldsha\"\n                    fi\n                  done\n                  if test -n \"$curuserssha\" && test \"$curuserssha\" != \"$oldsha\"; then\n                    case \"$curuserssha\" in *[!0-9a-f]*) ;; *)\n                      if test \"${#curuserssha}\" -eq 64 && test -f \"$job/users.apk.sha\" && test ! -L \"$job/users.apk.sha\" && test ! -e \"$job/users.apk.sha.before-$curuserssha\"; then\n                        cp \"$job/users.apk.sha\" \"$job/users.apk.sha.before-$curuserssha\"\n                        chown \"$uid\" \"$job/users.apk.sha.before-$curuserssha\"\n                        chmod 600 \"$job/users.apk.sha.before-$curuserssha\"\n                      fi\n                    ;; esac\n                  fi\n                  printf '%s' \"$apk\" > \"$job/prepare.apk.tmp\"\n                  printf '%s\\n' \"$newsha\" > \"$job/prepare.apk.sha.tmp\"\n                  printf '%s' \"$apk\" > \"$job/users.apk.tmp\"\n                  printf '%s' \"$newsha\" > \"$job/users.apk.sha.tmp\"\n                  chown \"$uid\" \"$job/prepare.apk.tmp\" \"$job/prepare.apk.sha.tmp\" \"$job/users.apk.tmp\" \"$job/users.apk.sha.tmp\"\n                  chmod 600 \"$job/prepare.apk.tmp\" \"$job/prepare.apk.sha.tmp\" \"$job/users.apk.tmp\" \"$job/users.apk.sha.tmp\"\n                  mv \"$job/prepare.apk.tmp\" \"$job/prepare.apk\"\n                  mv \"$job/prepare.apk.sha.tmp\" \"$job/prepare.apk.sha\"\n                  mv \"$job/users.apk.tmp\" \"$job/users.apk\"\n                  mv \"$job/users.apk.sha.tmp\" \"$job/users.apk.sha\"\n                  sync\n                  echo CMT_PAD_MINI_OBSERVER_REFRESHED\n                fi\n                if test -f \"$job/probe.boot\" && test -f \"$job/dryrun.boot\"; then\n                  if test \"$(cat \"$job/probe.boot\")\" != \"$(cat \"$job/dryrun.boot\")\"; then\n                    echo CMT_PAD_MINI_DRYRUN_NEEDED\n                  fi\n                fi\n            ");
            return StringsKt__IndentKt.trimIndent(sbM3m.toString()).concat("\n");
        }

        public static ArrayList otaRestoreCommands$app(JSONObject jSONObject) throws JSONException {
            jSONObject.getClass();
            if (!jSONObject.optBoolean("present")) {
                Util$$ExternalSyntheticLambda2.m$1("OTA package is unavailable");
                return null;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("componentStates");
            Iterator<String> itKeys = jSONObject2.keys();
            itKeys.getClass();
            Sequence sequenceAsSequence = SequencesKt.asSequence(itKeys);
            ShellBridge$$ExternalSyntheticLambda0 shellBridge$$ExternalSyntheticLambda0 = new ShellBridge$$ExternalSyntheticLambda0((byte) 1);
            shellBridge$$ExternalSyntheticLambda0.f$0 = jSONObject2;
            VarHandle.storeStoreFence();
            List<String> list = SequencesKt.toList(SequencesKt.sorted(new FilteringSequence(sequenceAsSequence, true, shellBridge$$ExternalSyntheticLambda0)));
            if (list.size() <= 512) {
                if (!list.isEmpty()) {
                    for (String str : list) {
                        if (ErrorCode$EnumUnboxingLocalUtility.m$1(str, "[A-Za-z_$][A-Za-z0-9_$.]*", str)) {
                        }
                    }
                }
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list));
                for (String str2 : list) {
                    ShellBridge.Companion.getClass();
                    List list2 = PrivilegedRootTransport.TCP_CLIENTS;
                    arrayList.add("/system/bin/runcon u:r:shell:s0 /system/bin/cmd package default-state --user 0 " + Trace.quote("com.oplus.ota/" + str2) + " >/dev/null");
                }
                return arrayList;
            }
            Util$$ExternalSyntheticLambda2.m$1("Invalid OTA component name");
            return null;
        }

        public static String quote(String str) {
            str.getClass();
            List list = PrivilegedRootTransport.TCP_CLIENTS;
            return Trace.quote(str);
        }

        public static String rebootCommand$app(String str) {
            str.getClass();
            List list = SequencesKt.toList(new FilteringSequence(StringsKt.lineSequence(str), true, new RootLog$$ExternalSyntheticLambda0((byte) 12)));
            String str2 = (String) CollectionsKt.lastOrNull(list);
            if (CollectionsKt.contains(ArraysKt.toSet(new String[]{"normal", "recovery"}), str2)) {
                List<String> listDropLast = CollectionsKt.dropLast(list);
                if (!listDropLast.isEmpty()) {
                    for (String str3 : listDropLast) {
                        Set set = ArraysKt.toSet(new String[]{"rescue_verified", "resize_verified"});
                        CoreEvent coreEvent = DpKt.parse(str3);
                        if (CollectionsKt.contains(set, coreEvent != null ? coreEvent.phase : null)) {
                        }
                    }
                }
                String str4 = Intrinsics.areEqual(str2, "recovery") ? "reboot,recovery" : "reboot";
                List list2 = PrivilegedRootTransport.TCP_CLIENTS;
                return ObjectListKt$$ExternalSyntheticOutline0.m("/system/bin/runcon u:r:init:s0 /system/bin/setprop sys.powerctl ", Trace.quote(str4), " || { printf 'CMT_REBOOT_NOT_SENT: power request rejected\\n'; exit 1; }");
            }
            Util$$ExternalSyntheticLambda2.m$1("CMT_REBOOT_NOT_SENT: invalid native reboot verification");
            return null;
        }
    }

    public static /* synthetic */ boolean $r8$lambda$2soCJTSlZl7mGwey4cImOepIiSk(String str, JSONObject jSONObject) {
        return unquiesceKeepOta$lambda$272(jSONObject, str);
    }

    public static /* synthetic */ boolean $r8$lambda$WmBZ4fsZXn9fHzL392u6BQ4o8cc(ShellBridge shellBridge, String str) {
        return rootOnce$lambda$70(str, shellBridge);
    }

    static {
        String strQuote = Pattern.quote(BuildConfig.APPLICATION_ID);
        strQuote.getClass();
        JOB = new Regex("/data/user/0/" + strQuote + "/no_backup/jobs/[a-f0-9-]{36}");
    }

    public ShellBridge(int i, String str) {
        str.getClass();
        this.ownerUid = i;
        this.apk = str;
        this.lifetime = new Object();
        this.trustedKernelRoots = EmptyList.INSTANCE;
        ShellBridge$$ExternalSyntheticLambda3 shellBridge$$ExternalSyntheticLambda3 = new ShellBridge$$ExternalSyntheticLambda3((byte) 1);
        shellBridge$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        this.deviceIsVivo$delegate = new SynchronizedLazyImpl(shellBridge$$ExternalSyntheticLambda3);
        Dispatcher dispatcher = new Dispatcher();
        dispatcher.runningSyncCalls = this;
        dispatcher.executorServiceOrNull = new File(BASE);
        dispatcher.readyAsyncCalls = new File("/data/local/tmp");
        dispatcher.runningAsyncCalls = new File("/tmp");
        VarHandle.storeStoreFence();
        PrivilegedRootTransport privilegedRootTransport = new PrivilegedRootTransport();
        privilegedRootTransport.port = dispatcher;
        privilegedRootTransport.n6cnExecLock = new Object();
        privilegedRootTransport.deployedJob = "";
        privilegedRootTransport.deployedProfile = "";
        privilegedRootTransport.deployedPhase = "";
        privilegedRootTransport.deployedRootHash = "";
        privilegedRootTransport.deployedHelperHash = "";
        privilegedRootTransport.deployedRootKind = "";
        privilegedRootTransport.rootBudgetMs = 600000L;
        privilegedRootTransport.rootSupervisorStamp = "";
        privilegedRootTransport.p98260SupervisorStamp = "";
        VarHandle.storeStoreFence();
        this.rootTransport = privilegedRootTransport;
        this.bootDiagnosticPlan = "";
        this.observerWireHash = "";
        this.observerSignatureHash = "";
        this.observerLeasePrefix = "license";
        this.observerObservedPhase = "";
        this.engineObserverLock = new Object();
        this.engineLiveStatus = "";
        this.engineLiveFraction = -1.0f;
    }

    private final RomProfile authenticatedProfile(String str) throws IOException {
        RomProfile profile;
        if (!ErrorCode$EnumUnboxingLocalUtility.m727m("[a-f0-9]{64}", str, str)) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return null;
        }
        RuntimePackage runtimePackage = this.trustedRuntime;
        if (runtimePackage != null && (profile = runtimePackage.getProfile()) != null) {
            RomProfile romProfile = Intrinsics.areEqual(profile.hash, str) ? profile : null;
            if (romProfile != null) {
                return romProfile;
            }
        }
        ZipFile zipFile = new ZipFile(this.apk);
        try {
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            enumerationEntries.getClass();
            FilteringSequence filteringSequence = new FilteringSequence(SequencesKt.asSequence(CollectionsKt__IteratorsJVMKt.iterator(enumerationEntries)), true, new RootLog$$ExternalSyntheticLambda0((byte) 11));
            Recomposer$$ExternalSyntheticLambda4 recomposer$$ExternalSyntheticLambda4 = new Recomposer$$ExternalSyntheticLambda4((byte) 17);
            recomposer$$ExternalSyntheticLambda4.f$0 = zipFile;
            recomposer$$ExternalSyntheticLambda4.f$1 = str;
            VarHandle.storeStoreFence();
            RomProfile romProfile2 = (RomProfile) SequencesKt.firstOrNull(SequencesKt.mapNotNull(filteringSequence, recomposer$$ExternalSyntheticLambda4));
            if (romProfile2 == null) {
                throw new IllegalStateException("Deployed profile is not authenticated");
            }
            zipFile.close();
            return romProfile2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                ResultKt.closeFinally(zipFile, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean authenticatedProfile$lambda$286$lambda$281(ZipEntry zipEntry) {
        String name = zipEntry.getName();
        name.getClass();
        if (StringsKt__StringsJVMKt.startsWith(name, "assets/core/", false)) {
            String name2 = zipEntry.getName();
            name2.getClass();
            if (StringsKt__StringsJVMKt.endsWith(name2, "/profile.json", false)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RomProfile authenticatedProfile$lambda$286$lambda$285(ZipFile zipFile, String str, ZipEntry zipEntry) throws IOException {
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        try {
            inputStream.getClass();
            byte[] bytes = UnsignedKt.readBytes(inputStream);
            inputStream.close();
            byte[] bArr = RomProfileKt.sha256(bytes).equals(str) ? bytes : null;
            if (bArr != null) {
                return new RomProfile(bArr, null, null, null, null, 30);
            }
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                ResultKt.closeFinally(inputStream, th);
                throw th2;
            }
        }
    }

    private final String checkedPreparation(String str, boolean z) throws Throwable {
        Object objCreateFailure;
        Throwable thM691exceptionOrNullimpl;
        Object objCreateFailure2;
        String message;
        if (!existingRootReady()) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_ROOT_PROBE_UNCONFIRMED: no existing root channel");
            return null;
        }
        if (z && !deployedRuntimeProfile().getKeepLab()) {
            prepareKeepIdentity(str, "check");
        }
        String str2 = z ? "plan" : "probe";
        try {
            objCreateFailure = checkedPreparation$execute(this, str2, str, z);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        if (!checkedPreparation$confirmed(z, (String) (objCreateFailure instanceof Result.Failure ? "" : objCreateFailure)) && ((thM691exceptionOrNullimpl = Result.m691exceptionOrNullimpl(objCreateFailure)) == null || (message = thM691exceptionOrNullimpl.getMessage()) == null || !StringsKt.contains(message, "REFUSED/FAILED", false))) {
            PrivilegedRootTransport privilegedRootTransport = this.rootTransport;
            if (!privilegedRootTransport.rootOverTcp && privilegedRootTransport.probeTcpAgent(privilegedRootTransport.requiresFullRootCaps())) {
                privilegedRootTransport.rootOverTcp = true;
                try {
                    objCreateFailure2 = checkedPreparation$execute(this, str2, str, z);
                } catch (Throwable th2) {
                    objCreateFailure2 = ResultKt.createFailure(th2);
                }
                objCreateFailure = objCreateFailure2;
            }
        }
        ResultKt.throwOnFailure(objCreateFailure);
        String str3 = (String) objCreateFailure;
        if (checkedPreparation$confirmed(z, str3)) {
            return str3;
        }
        String strTakeLast = StringsKt.takeLast(2048, str3);
        if (StringsKt.isBlank(strTakeLast)) {
            strTakeLast = "empty output";
        }
        throw new IllegalStateException(("CMT_ROOT_PROBE_UNCONFIRMED: " + str2 + "; " + ((Object) strTakeLast)).toString());
    }

    private static final boolean checkedPreparation$confirmed(boolean z, String str) {
        Iterator it = StringsKt.lineSequence(str).iterator();
        while (true) {
            LinesIterator linesIterator = (LinesIterator) it;
            if (!linesIterator.hasNext()) {
                return false;
            }
            CoreEvent coreEvent = DpKt.parse((String) linesIterator.next());
            String str2 = coreEvent != null ? coreEvent.phase : null;
            if (Intrinsics.areEqual(str2, "root_probe_passed")) {
                return true;
            }
            if (z && CollectionsKt.contains(ArraysKt.toSet(new String[]{"session_ready", "sim_plan_ready"}), str2)) {
                return true;
            }
        }
    }

    private static final String checkedPreparation$execute(ShellBridge shellBridge, String str, String str2, boolean z) {
        shellBridge.prepareRootRuntime();
        Companion.getClass();
        List list = PrivilegedRootTransport.TCP_CLIENTS;
        return shellBridge.root(ObjectListKt$$ExternalSyntheticOutline0.m(Trace.quote(CORE), " ", str, " ", Companion.quote(str2)), z ? REBOOT_TIMEOUT_SECONDS : 60L);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0032  */
    /* JADX WARN: Code duplicated, block: B:14:0x0036  */
    /* JADX WARN: Code duplicated, block: B:39:0x008a  */
    /* JADX WARN: Code duplicated, block: B:40:0x008c  */
    /* JADX WARN: Code duplicated, block: B:59:0x013b  */
    /* JADX WARN: Code duplicated, block: B:61:0x0164  */
    /* JADX WARN: Code duplicated, block: B:63:0x016a  */
    /* JADX WARN: Code duplicated, block: B:65:0x0172  */
    /* JADX WARN: Code duplicated, block: B:73:0x0187  */
    /* JADX WARN: Code duplicated, block: B:75:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:76:0x01af  */
    /* JADX WARN: Code duplicated, block: B:79:0x0304  */
    /* JADX WARN: Code duplicated, block: B:81:0x0308  */
    /* JADX WARN: Code duplicated, block: B:83:0x030c  */
    /* JADX WARN: Code duplicated, block: B:85:0x0310  */
    /* JADX WARN: Code duplicated, block: B:87:0x0314  */
    /* JADX WARN: Code duplicated, block: B:98:0x00db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:76:0x01af, please report this as an issue */
    private final String cleanKeepReboot(String str, String str2) throws JSONException {
        String str3;
        String strSha256;
        String str4;
        RomProfile romProfileDeployedRuntimeProfile;
        String str5;
        File file;
        String deployedHelperHash;
        Pattern patternCompile;
        ServiceClient$post$1 serviceClient$post$1;
        String strTrimIndent;
        if (getRootAttemptPending()) {
            Util$$ExternalSyntheticLambda2.m$1("Root attempt is still running");
            return null;
        }
        try {
            File fileDeployKeepFinishUtility = deployKeepFinishUtility();
            String strKeepBootStamp = keepBootStamp(fileDeployKeepFinishUtility);
            String strPinnedSessionSuHash = pinnedSessionSuHash();
            PrivilegedRootTransport privilegedRootTransport = this.rootTransport;
            privilegedRootTransport.getClass();
            String str6 = privilegedRootTransport.activeLocalSuPath;
            if (str6 == null) {
                str6 = privilegedRootTransport.deployedN6SuPath;
                if (str6 == null) {
                    str6 = SU;
                }
            } else {
                if (str6.equals("n6cn-init-svc:/tmp/root_cmd.sh")) {
                    str6 = null;
                }
                if (str6 == null) {
                    str6 = privilegedRootTransport.deployedN6SuPath;
                    if (str6 == null) {
                        str6 = SU;
                    }
                }
            }
            try {
                StructStat structStatLstat = Os.lstat(str6);
                if (OsConstants.S_ISREG(structStatLstat.st_mode)) {
                    Regex regex = N6RootLifecycle.NC_SOCKET_SU_REGEX;
                    if (N6RootLifecycle.suSizeAllowed(structStatLstat.st_size)) {
                        strSha256 = RomProfileKt.sha256(new FileInputStream(new File(str6)));
                        Set set = KeepDataFinish.temporarySuHashes;
                        if (!KeepDataFinish.recognizedSu(strSha256, structStatLstat.st_uid, structStatLstat.st_nlink, strPinnedSessionSuHash)) {
                            strSha256 = null;
                        }
                        if (strSha256 != null) {
                            str3 = "KNOWN";
                        }
                        Companion companion = Companion;
                        if (strSha256 == null) {
                            str4 = "";
                        } else {
                            str4 = strSha256;
                        }
                        String str7 = "CMT_TEMP_ROOT state=" + ((Object) str3) + " observedHash=" + str4 + " providerHash=" + getDeployedRootHash();
                        companion.getClass();
                        List list = PrivilegedRootTransport.TCP_CLIENTS;
                        root(keepFinishLog("printf '%s\\n' ".concat(Trace.quote(str7)), str, "keep-finish.log", true), 15L);
                        romProfileDeployedRuntimeProfile = deployedRuntimeProfile();
                        boolean oemEngine = romProfileDeployedRuntimeProfile.getOemEngine();
                        if (romProfileDeployedRuntimeProfile.prebootDisplaySyncFor(true)) {
                            try {
                                cleanKeepReboot$lambda$305(this, str, romProfileDeployedRuntimeProfile, fileDeployKeepFinishUtility, strKeepBootStamp);
                            } catch (Exception e) {
                                if (!oemEngine) {
                                    throw new IllegalStateException(ObjectListKt$$ExternalSyntheticOutline0.m("CMT_REBOOT_NOT_SENT: ", e.getMessage()), e);
                                }
                                List list2 = ErrorReport.files;
                                String message = e.getMessage();
                                String strReplace = ErrorReport.redact$app(message != null ? message : "").replace('\n', ' ');
                                strReplace.getClass();
                                String strReplace2 = strReplace.replace('\r', ' ');
                                strReplace2.getClass();
                                try {
                                    cleanKeepReboot$lambda$306(this, str, "CMT_KEEP_DISPLAY_PREBOOT_FAILED detail=".concat(StringsKt.take(512, strReplace2)));
                                } catch (Throwable th) {
                                    ResultKt.createFailure(th);
                                }
                            }
                        }
                        str5 = "/data/local/tmp/cmt-finish-" + UUID.randomUUID();
                        file = new File(BASE, "keep-finish.sh");
                        if (!Files.isSymbolicLink(file.toPath())) {
                            Util$$ExternalSyntheticLambda2.m$1("Check failed.");
                            return null;
                        }
                        SimUpgrade simUpgrade = JobStore.Companion;
                        Set set2 = KeepDataFinish.temporarySuHashes;
                        deployedHelperHash = getDeployedHelperHash();
                        str.getClass();
                        deployedHelperHash.getClass();
                        strKeepBootStamp.getClass();
                        str2.getClass();
                        patternCompile = Pattern.compile("[a-f0-9]{64}");
                        patternCompile.getClass();
                        if (patternCompile.matcher(deployedHelperHash).matches()) {
                            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                            return null;
                        }
                        if (KeepDataFinish.validBootStamp(strKeepBootStamp)) {
                            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                            return null;
                        }
                        if (ErrorCode$EnumUnboxingLocalUtility.m726m("/data/local/tmp/cmt-finish-[a-f0-9-]{36}", str5)) {
                            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                            return null;
                        }
                        if (strSha256 == null && !ErrorCode$EnumUnboxingLocalUtility.m726m("[a-f0-9]{64}", strSha256)) {
                            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                            return null;
                        }
                        if (TemporaryRootCleanup.persistentLaunchers.contains(str6)) {
                            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                            return null;
                        }
                        Companion companion2 = Companion;
                        Class<Companion> cls = Companion.class;
                        serviceClient$post$1 = new ServiceClient$post$1(1, companion2, cls, "quote", "quote(Ljava/lang/String;)Ljava/lang/String;", 0, (byte) 13);
                        Object objInvoke = serviceClient$post$1.invoke(str5);
                        Object objInvoke2 = serviceClient$post$1.invoke(strKeepBootStamp);
                        Object objInvoke3 = serviceClient$post$1.invoke(deployedHelperHash);
                        if (strSha256 == null) {
                            strTrimIndent = "printf 'CMT_TEMP_ROOT_UNKNOWN_OR_ABSENT: preserved\\n'";
                        } else {
                            strTrimIndent = StringsKt__IndentKt.trimIndent("\n            test -f \"$su\" && test ! -L \"$su\"\n            su_meta=\"$(stat -c '%u:%h' \"$su\")\"\n            test \"$su_meta\" = 2000:1 || test \"$su_meta\" = 0:1\n            test \"$(sha256sum \"$su\" | cut -d ' ' -f 1)\" = " + serviceClient$post$1.invoke(strSha256) + "\n            mv \"$su\" \"$backup/su.disabled\"\n            su_moved=1\n            ");
                        }
                        Object objInvoke4 = serviceClient$post$1.invoke(str.concat("/keep-finish.backup"));
                        Object objInvoke5 = serviceClient$post$1.invoke(str.concat("/keep-finish.backup"));
                        Object objInvoke6 = serviceClient$post$1.invoke(str.concat("/keep-finish.backup"));
                        Object objInvoke7 = serviceClient$post$1.invoke(str.concat("/keep-power.json"));
                        JSONObject jSONObjectPut = ErrorCode$EnumUnboxingLocalUtility.m(1, "schema").put("operationId", StringsKt.substringAfterLast$default(str5)).put("helperSha256", deployedHelperHash).put("boot", strKeepBootStamp).put("outcome", "REQUESTED");
                        Regex regex2 = OplusExSystemServiceRestore.UUID_DIR_REGEX;
                        SimUpgrade.atomic(file, StringsKt__IndentKt.trimIndent("\n            set -eu\n            base=/data/local/tmp/cmtoppo-core\n            backup=" + objInvoke + "\n            su=" + str6 + "\n            test -d \"$base\" && test ! -L \"$base\"\n            test \"$(\"$base/keep-finish\" boot-stamp)\" = " + objInvoke2 + "\n            test -f \"$base/cmt-core\" && test ! -L \"$base/cmt-core\"\n            test \"$(sha256sum \"$base/cmt-core\" | cut -d ' ' -f 1)\" = " + objInvoke3 + "\n            umask 077\n            mkdir \"$backup\"\n            core_moved=0; su_moved=0\n            rollback() {\n              rc=$?\n              trap - EXIT HUP INT TERM\n              if test \"$su_moved\" = 1; then\n                if test ! -e \"$su\" && test ! -L \"$su\"; then mv \"$backup/su.disabled\" \"$su\" || printf 'CMT_FINISH_RESTORE_REQUIRED: %s\\n' \"$backup\"; else printf 'CMT_FINISH_RESTORE_REQUIRED: %s\\n' \"$backup\"; fi\n              fi\n              if test \"$core_moved\" = 1; then\n                if test ! -e \"$base\" && test ! -L \"$base\"; then mv \"$backup/cmtoppo-core\" \"$base\" || printf 'CMT_FINISH_RESTORE_REQUIRED: %s\\n' \"$backup\"; else printf 'CMT_FINISH_RESTORE_REQUIRED: %s\\n' \"$backup\"; fi\n              fi\n              printf 'CMT_REBOOT_NOT_SENT_OR_NOT_COMPLETED: inspect device; backup=%s\\n' \"$backup\"\n              test \"$rc\" != 0 || rc=1\n              exit \"$rc\"\n            }\n            trap rollback EXIT HUP INT TERM\n            " + strTrimIndent + "\n            mv \"$base\" \"$backup/cmtoppo-core\"\n            core_moved=1\n            test ! -L " + objInvoke4 + "\n            printf '%s\\n' \"$backup\" > " + objInvoke5 + "\n            chmod 644 " + objInvoke6 + "\n            sync\n            printf 'CMT_TEMP_ROOT_ARCHIVED: %s\\n' \"$backup\"\n            # Reboot sends SIGTERM before SIGKILL; never restore root tools during shutdown.\n            power_record=" + objInvoke7 + "\n            test ! -e \"$power_record\" && test ! -L \"$power_record\"\n            printf '%s\\n' '" + jSONObjectPut + "' > \"$power_record.tmp\"\n            chmod 644 \"$power_record.tmp\"\n            sync\n            mv \"$power_record.tmp\" \"$power_record\"\n            sync\n            trap - EXIT\n            trap '' HUP INT TERM\n            if test -f /data/local/tmp/.cmt-exsys-restore && test ! -L /data/local/tmp/.cmt-exsys-restore && test \"$(stat -c '%u:%h' /data/local/tmp/.cmt-exsys-restore 2>/dev/null || true)\" = 2000:1; then\n  if test \"$(id -u)\" = 0; then\n    if /system/bin/runcon u:r:shell:s0 /system/bin/pm list packages -d --user 0 2>/dev/null | grep -Fxq 'package:com.oplus.exsystemservice'; then\n      /system/bin/runcon u:r:shell:s0 /system/bin/pm enable --user 0 com.oplus.exsystemservice >/dev/null 2>&1 || /system/bin/pm enable --user 0 com.oplus.exsystemservice >/dev/null 2>&1 || true\n    fi\n  else\n    if /system/bin/pm list packages -d --user 0 2>/dev/null | grep -Fxq 'package:com.oplus.exsystemservice'; then\n      /system/bin/pm enable --user 0 com.oplus.exsystemservice >/dev/null 2>&1 || true\n    fi\n  fi\nfi\n            # Once dispatch begins, even a nonzero exit cannot prove no power request reached init.\n            cmt_power_rc=0\n            ( " + str2 + " ) || cmt_power_rc=$?\n            printf '%s\\n' '" + ErrorCode$EnumUnboxingLocalUtility.m(1, "schema").put("operationId", StringsKt.substringAfterLast$default(str5)).put("helperSha256", deployedHelperHash).put("boot", strKeepBootStamp).put("outcome", "UNKNOWN") + "' > \"$power_record.tmp\"\n            chmod 644 \"$power_record.tmp\"\n            sync\n            mv \"$power_record.tmp\" \"$power_record\"\n            sync\n            printf 'CMT_POWER_UNKNOWN: exit=%s; inspect device; backup=%s\\n' \"$cmt_power_rc\" \"$backup\"\n            exit 0\n        ").concat("\n"));
                        return root(keepFinishLog(CollectionsKt.joinToString$default(UnsignedKt.listOf((Object[]) new String[]{fileDeployKeepFinishUtility.getPath(), str, getDeployedProfile(), strKeepBootStamp, "-", "reboot"}), " ", null, null, new ServiceClient$post$1(1, companion2, cls, "quote", "quote(Ljava/lang/String;)Ljava/lang/String;", 0, (byte) 15), 30), str, "keep-finish.log", true), REBOOT_TIMEOUT_SECONDS);
                    }
                }
                str3 = "UNKNOWN";
            } catch (ErrnoException e2) {
                if (e2.errno != OsConstants.ENOENT) {
                    throw new IllegalStateException("CMT_REBOOT_NOT_SENT: CMT_TEMP_ROOT_INSPECTION_FAILED", e2);
                }
                str3 = "ABSENT";
            } catch (IOException e3) {
                throw new IllegalStateException("CMT_REBOOT_NOT_SENT: CMT_TEMP_ROOT_INSPECTION_FAILED", e3);
            }
            strSha256 = null;
            Companion companion3 = Companion;
            if (strSha256 == null) {
                str4 = "";
            } else {
                str4 = strSha256;
            }
            String str8 = "CMT_TEMP_ROOT state=" + ((Object) str3) + " observedHash=" + str4 + " providerHash=" + getDeployedRootHash();
            companion3.getClass();
            List list3 = PrivilegedRootTransport.TCP_CLIENTS;
            root(keepFinishLog("printf '%s\\n' ".concat(Trace.quote(str8)), str, "keep-finish.log", true), 15L);
            romProfileDeployedRuntimeProfile = deployedRuntimeProfile();
            boolean oemEngine2 = romProfileDeployedRuntimeProfile.getOemEngine();
            if (romProfileDeployedRuntimeProfile.prebootDisplaySyncFor(true)) {
                cleanKeepReboot$lambda$305(this, str, romProfileDeployedRuntimeProfile, fileDeployKeepFinishUtility, strKeepBootStamp);
            }
            str5 = "/data/local/tmp/cmt-finish-" + UUID.randomUUID();
            file = new File(BASE, "keep-finish.sh");
            if (!Files.isSymbolicLink(file.toPath())) {
                Util$$ExternalSyntheticLambda2.m$1("Check failed.");
                return null;
            }
            SimUpgrade simUpgrade2 = JobStore.Companion;
            Set set3 = KeepDataFinish.temporarySuHashes;
            deployedHelperHash = getDeployedHelperHash();
            str.getClass();
            deployedHelperHash.getClass();
            strKeepBootStamp.getClass();
            str2.getClass();
            patternCompile = Pattern.compile("[a-f0-9]{64}");
            patternCompile.getClass();
            if (patternCompile.matcher(deployedHelperHash).matches()) {
                Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                return null;
            }
            if (KeepDataFinish.validBootStamp(strKeepBootStamp)) {
                Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                return null;
            }
            if (ErrorCode$EnumUnboxingLocalUtility.m726m("/data/local/tmp/cmt-finish-[a-f0-9-]{36}", str5)) {
                Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                return null;
            }
            if (strSha256 == null) {
            }
            if (TemporaryRootCleanup.persistentLaunchers.contains(str6)) {
                Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                return null;
            }
            Companion companion4 = Companion;
            Class<Companion> cls2 = Companion.class;
            serviceClient$post$1 = new ServiceClient$post$1(1, companion4, cls2, "quote", "quote(Ljava/lang/String;)Ljava/lang/String;", 0, (byte) 13);
            Object objInvoke8 = serviceClient$post$1.invoke(str5);
            Object objInvoke9 = serviceClient$post$1.invoke(strKeepBootStamp);
            Object objInvoke10 = serviceClient$post$1.invoke(deployedHelperHash);
            if (strSha256 == null) {
                strTrimIndent = "printf 'CMT_TEMP_ROOT_UNKNOWN_OR_ABSENT: preserved\\n'";
            } else {
                strTrimIndent = StringsKt__IndentKt.trimIndent("\n            test -f \"$su\" && test ! -L \"$su\"\n            su_meta=\"$(stat -c '%u:%h' \"$su\")\"\n            test \"$su_meta\" = 2000:1 || test \"$su_meta\" = 0:1\n            test \"$(sha256sum \"$su\" | cut -d ' ' -f 1)\" = " + serviceClient$post$1.invoke(strSha256) + "\n            mv \"$su\" \"$backup/su.disabled\"\n            su_moved=1\n            ");
            }
            Object objInvoke11 = serviceClient$post$1.invoke(str.concat("/keep-finish.backup"));
            Object objInvoke12 = serviceClient$post$1.invoke(str.concat("/keep-finish.backup"));
            Object objInvoke13 = serviceClient$post$1.invoke(str.concat("/keep-finish.backup"));
            Object objInvoke14 = serviceClient$post$1.invoke(str.concat("/keep-power.json"));
            JSONObject jSONObjectPut2 = ErrorCode$EnumUnboxingLocalUtility.m(1, "schema").put("operationId", StringsKt.substringAfterLast$default(str5)).put("helperSha256", deployedHelperHash).put("boot", strKeepBootStamp).put("outcome", "REQUESTED");
            Regex regex3 = OplusExSystemServiceRestore.UUID_DIR_REGEX;
            SimUpgrade.atomic(file, StringsKt__IndentKt.trimIndent("\n            set -eu\n            base=/data/local/tmp/cmtoppo-core\n            backup=" + objInvoke8 + "\n            su=" + str6 + "\n            test -d \"$base\" && test ! -L \"$base\"\n            test \"$(\"$base/keep-finish\" boot-stamp)\" = " + objInvoke9 + "\n            test -f \"$base/cmt-core\" && test ! -L \"$base/cmt-core\"\n            test \"$(sha256sum \"$base/cmt-core\" | cut -d ' ' -f 1)\" = " + objInvoke10 + "\n            umask 077\n            mkdir \"$backup\"\n            core_moved=0; su_moved=0\n            rollback() {\n              rc=$?\n              trap - EXIT HUP INT TERM\n              if test \"$su_moved\" = 1; then\n                if test ! -e \"$su\" && test ! -L \"$su\"; then mv \"$backup/su.disabled\" \"$su\" || printf 'CMT_FINISH_RESTORE_REQUIRED: %s\\n' \"$backup\"; else printf 'CMT_FINISH_RESTORE_REQUIRED: %s\\n' \"$backup\"; fi\n              fi\n              if test \"$core_moved\" = 1; then\n                if test ! -e \"$base\" && test ! -L \"$base\"; then mv \"$backup/cmtoppo-core\" \"$base\" || printf 'CMT_FINISH_RESTORE_REQUIRED: %s\\n' \"$backup\"; else printf 'CMT_FINISH_RESTORE_REQUIRED: %s\\n' \"$backup\"; fi\n              fi\n              printf 'CMT_REBOOT_NOT_SENT_OR_NOT_COMPLETED: inspect device; backup=%s\\n' \"$backup\"\n              test \"$rc\" != 0 || rc=1\n              exit \"$rc\"\n            }\n            trap rollback EXIT HUP INT TERM\n            " + strTrimIndent + "\n            mv \"$base\" \"$backup/cmtoppo-core\"\n            core_moved=1\n            test ! -L " + objInvoke11 + "\n            printf '%s\\n' \"$backup\" > " + objInvoke12 + "\n            chmod 644 " + objInvoke13 + "\n            sync\n            printf 'CMT_TEMP_ROOT_ARCHIVED: %s\\n' \"$backup\"\n            # Reboot sends SIGTERM before SIGKILL; never restore root tools during shutdown.\n            power_record=" + objInvoke14 + "\n            test ! -e \"$power_record\" && test ! -L \"$power_record\"\n            printf '%s\\n' '" + jSONObjectPut2 + "' > \"$power_record.tmp\"\n            chmod 644 \"$power_record.tmp\"\n            sync\n            mv \"$power_record.tmp\" \"$power_record\"\n            sync\n            trap - EXIT\n            trap '' HUP INT TERM\n            if test -f /data/local/tmp/.cmt-exsys-restore && test ! -L /data/local/tmp/.cmt-exsys-restore && test \"$(stat -c '%u:%h' /data/local/tmp/.cmt-exsys-restore 2>/dev/null || true)\" = 2000:1; then\n  if test \"$(id -u)\" = 0; then\n    if /system/bin/runcon u:r:shell:s0 /system/bin/pm list packages -d --user 0 2>/dev/null | grep -Fxq 'package:com.oplus.exsystemservice'; then\n      /system/bin/runcon u:r:shell:s0 /system/bin/pm enable --user 0 com.oplus.exsystemservice >/dev/null 2>&1 || /system/bin/pm enable --user 0 com.oplus.exsystemservice >/dev/null 2>&1 || true\n    fi\n  else\n    if /system/bin/pm list packages -d --user 0 2>/dev/null | grep -Fxq 'package:com.oplus.exsystemservice'; then\n      /system/bin/pm enable --user 0 com.oplus.exsystemservice >/dev/null 2>&1 || true\n    fi\n  fi\nfi\n            # Once dispatch begins, even a nonzero exit cannot prove no power request reached init.\n            cmt_power_rc=0\n            ( " + str2 + " ) || cmt_power_rc=$?\n            printf '%s\\n' '" + ErrorCode$EnumUnboxingLocalUtility.m(1, "schema").put("operationId", StringsKt.substringAfterLast$default(str5)).put("helperSha256", deployedHelperHash).put("boot", strKeepBootStamp).put("outcome", "UNKNOWN") + "' > \"$power_record.tmp\"\n            chmod 644 \"$power_record.tmp\"\n            sync\n            mv \"$power_record.tmp\" \"$power_record\"\n            sync\n            printf 'CMT_POWER_UNKNOWN: exit=%s; inspect device; backup=%s\\n' \"$cmt_power_rc\" \"$backup\"\n            exit 0\n        ").concat("\n"));
            return root(keepFinishLog(CollectionsKt.joinToString$default(UnsignedKt.listOf((Object[]) new String[]{fileDeployKeepFinishUtility.getPath(), str, getDeployedProfile(), strKeepBootStamp, "-", "reboot"}), " ", null, null, new ServiceClient$post$1(1, companion4, cls2, "quote", "quote(Ljava/lang/String;)Ljava/lang/String;", 0, (byte) 15), 30), str, "keep-finish.log", true), REBOOT_TIMEOUT_SECONDS);
        } catch (Exception e4) {
            throw new IllegalStateException(ObjectListKt$$ExternalSyntheticOutline0.m("CMT_REBOOT_NOT_SENT: ", e4.getMessage()), e4);
        }
    }

    private static final Unit cleanKeepReboot$lambda$305(ShellBridge shellBridge, String str, RomProfile romProfile, File file, String str2) throws JSONException {
        shellBridge.runPrebootDisplaySync(str, romProfile, file, str2);
        return Unit.INSTANCE;
    }

    private static final Unit cleanKeepReboot$lambda$306(ShellBridge shellBridge, String str, String str2) {
        str2.getClass();
        Companion.getClass();
        List list = PrivilegedRootTransport.TCP_CLIENTS;
        shellBridge.root(shellBridge.keepFinishLog("printf '%s\\n' ".concat(Trace.quote(str2)), str, "keep-finish.log", true), 15L);
        return Unit.INSTANCE;
    }

    private final void deleteExSystemServiceMarkerIfRegular() {
        try {
            File file = new File("/data/local/tmp/.cmt-exsys-restore");
            Path path = file.toPath();
            if (!Files.notExists(path, LinkOption.NOFOLLOW_LINKS) && !Files.isSymbolicLink(path)) {
                StructStat structStatLstat = Os.lstat(file.getPath());
                if (OsConstants.S_ISREG(structStatLstat.st_mode) && structStatLstat.st_uid == 2000) {
                    file.delete();
                }
            }
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean deploy$lambda$49(ShellBridge shellBridge) {
        return shellBridge.existingRootReady();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String deploy$lambda$50(ShellBridge shellBridge) {
        return shellBridge.deviceBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DeviceInfo deploy$lambda$51() {
        return DeviceKt.readDeviceInfo(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int deploy$lambda$52(ShellBridge shellBridge) {
        return Integer.parseInt(StringsKt.trim(exec$default(shellBridge, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/settings", "get", "global", "boot_count"}), 5L, null, 4, null)).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String deploy$lambda$53(ShellBridge shellBridge) {
        return StringsKt.trim(exec$default(shellBridge, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/getprop", "ro.boot.slot_suffix"}), 5L, null, 4, null)).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String deploy$lambda$54(ShellBridge shellBridge, String str) {
        return shellBridge.workerStatus(str);
    }

    private final File deployKeepFinishUtility() throws IOException {
        ZipFile zipFile = new ZipFile(this.apk);
        try {
            ZipEntry entry = zipFile.getEntry("lib/arm64-v8a/libcmt-keep-finish.so");
            if (entry == null) {
                throw new IllegalStateException("Required value was null.");
            }
            InputStream inputStream = zipFile.getInputStream(entry);
            try {
                inputStream.getClass();
                byte[] bytes = UnsignedKt.readBytes(inputStream);
                inputStream.close();
                zipFile.close();
                File file = new File(BASE, "keep-finish");
                if (Files.isSymbolicLink(file.toPath())) {
                    Util$$ExternalSyntheticLambda2.m$1("Check failed.");
                    return null;
                }
                SimUpgrade simUpgrade = JobStore.Companion;
                SimUpgrade.atomic(file, bytes);
                if (file.setExecutable(true, true) && RomProfileKt.sha256(new FileInputStream(file)).equals(RomProfileKt.sha256(bytes))) {
                    return file;
                }
                Util$$ExternalSyntheticLambda2.m$1("Check failed.");
                return null;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    ResultKt.closeFinally(inputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                ResultKt.closeFinally(zipFile, th3);
                throw th4;
            }
        }
    }

    private final RomProfile deployedRuntimeProfile() {
        return authenticatedProfile(getDeployedProfile());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean deviceIsVivo_delegate$lambda$21(ShellBridge shellBridge) {
        Object objCreateFailure;
        try {
            objCreateFailure = Boolean.valueOf(StringsKt.trim(exec$default(shellBridge, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/getprop", "ro.vivo.hardware.version"}), 3L, null, 4, null)).toString().length() > 0 || StringsKt__StringsJVMKt.equals(StringsKt.trim(exec$default(shellBridge, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/getprop", "ro.product.brand"}), 3L, null, 4, null)).toString(), "vivo"));
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        Object obj = Boolean.FALSE;
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = obj;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String diagnostics$lambda$199$lambda$198(ShellBridge shellBridge, String str) {
        str.getClass();
        return shellBridge.root(str, 30L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String diagnostics$lambda$209(ShellBridge shellBridge, String str) {
        str.getClass();
        return exec$default(shellBridge, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/sh", "-c", str}), 15L, null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String diagnostics$lambda$211(ShellBridge shellBridge, String str) {
        str.getClass();
        if (!shellBridge.getRootAttemptPending() && shellBridge.existingRootReady()) {
            return shellBridge.root(str, 25L);
        }
        Util$$ExternalSyntheticLambda2.m$1("Existing root unavailable");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String enginePackageProbe$lambda$23(ShellBridge shellBridge, String str) {
        str.getClass();
        return StringsKt.trim(exec$default(shellBridge, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/getprop", str}), 5L, null, 4, null)).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String enginePackageProbe$lambda$25(ShellBridge shellBridge, String str) {
        Object objCreateFailure;
        str.getClass();
        try {
            objCreateFailure = StringsKt.trim(exec$default(shellBridge, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/readlink", "-f", "/dev/block/by-name/".concat(str)}), 5L, null, 4, null)).toString();
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = null;
        }
        return (String) objCreateFailure;
    }

    private final File ensureStagingDir(String str) throws ErrnoException {
        if (Process.myUid() != 2000) {
            Util$$ExternalSyntheticLambda2.m$1("SHELL_UID_REQUIRED");
            return null;
        }
        File file = new File("/data/local/tmp/cmt-staging");
        Path path = file.toPath();
        LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
        if (Files.notExists(path, linkOption)) {
            if (!file.mkdir()) {
                Util$$ExternalSyntheticLambda2.m$1("Check failed.");
                return null;
            }
            Os.chmod(file.getPath(), 448);
        }
        StructStat structStatLstat = Os.lstat(file.getPath());
        if (!OsConstants.S_ISDIR(structStatLstat.st_mode) || structStatLstat.st_uid != 2000 || (structStatLstat.st_mode & 511) != 448) {
            Util$$ExternalSyntheticLambda2.m$1("INVALID_STAGING_DIR");
            return null;
        }
        if (str.length() == 0) {
            return file;
        }
        File file2 = new File(file, str);
        if (Files.notExists(file2.toPath(), linkOption)) {
            if (!file2.mkdir()) {
                Util$$ExternalSyntheticLambda2.m$1("Check failed.");
                return null;
            }
            Os.chmod(file2.getPath(), 448);
        }
        StructStat structStatLstat2 = Os.lstat(file2.getPath());
        if (OsConstants.S_ISDIR(structStatLstat2.st_mode) && structStatLstat2.st_uid == 2000 && (structStatLstat2.st_mode & 511) == 448) {
            return file2;
        }
        Util$$ExternalSyntheticLambda2.m$1("INVALID_STAGING_SUBDIR");
        return null;
    }

    public static /* synthetic */ File ensureStagingDir$default(ShellBridge shellBridge, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        return shellBridge.ensureStagingDir(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String exec(List<String> list, long j, String str) throws IOException {
        String strResult;
        InputStream errorStream;
        int i = CommandOutput.$r8$clinit;
        list.getClass();
        Process processStart = new ProcessBuilder(list).redirectErrorStream(true).start();
        try {
            try {
                processStart.getOutputStream().close();
            } catch (Throwable th) {
                if (processStart.isAlive()) {
                    try {
                        processStart.destroyForcibly();
                    } catch (Throwable th2) {
                        ResultKt.createFailure(th2);
                    }
                }
                try {
                    processStart.getOutputStream().close();
                } catch (Throwable th3) {
                    ResultKt.createFailure(th3);
                }
                try {
                    processStart.getInputStream().close();
                } catch (Throwable th4) {
                    ResultKt.createFailure(th4);
                }
                try {
                    processStart.getErrorStream().close();
                    throw th;
                } catch (Throwable th5) {
                    ResultKt.createFailure(th5);
                    throw th;
                }
            }
        } catch (Throwable th6) {
            ResultKt.createFailure(th6);
        }
        InputStream inputStream = processStart.getInputStream();
        inputStream.getClass();
        CommandOutput commandOutput = new CommandOutput("cmt-command-output");
        commandOutput.input = inputStream;
        commandOutput.limit = 131072;
        commandOutput.completionToken = str;
        commandOutput.output = new StringBuilder();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        commandOutput.frameDone = countDownLatch;
        commandOutput.start();
        VarHandle.storeStoreFence();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        try {
            if (str != null) {
                timeUnit.getClass();
                if (!countDownLatch.await(j, timeUnit)) {
                    BundleKt.terminateProcess(processStart);
                    commandOutput.join(1000L);
                    throw new IllegalStateException("Lệnh hết thời hạn; không tự chạy lại. Kiểm tra log/tiến trình trước khi thử tiếp.");
                }
                boolean zWaitFor = processStart.waitFor(250L, TimeUnit.MILLISECONDS);
                if (!zWaitFor) {
                    try {
                        processStart.getInputStream().close();
                    } catch (Throwable th7) {
                        ResultKt.createFailure(th7);
                    }
                    BundleKt.terminateProcess(processStart);
                }
                commandOutput.join(2000L);
                strResult = commandOutput.result();
                if (zWaitFor && processStart.exitValue() != 0) {
                    String strTakeLast = StringsKt.takeLast(4096, strResult);
                    if (StringsKt.isBlank(strTakeLast)) {
                        strTakeLast = "Lệnh lỗi " + processStart.exitValue();
                    }
                    throw new IllegalStateException(strTakeLast.toString());
                }
                if (processStart.isAlive()) {
                    try {
                        processStart.destroyForcibly();
                    } catch (Throwable th8) {
                        ResultKt.createFailure(th8);
                    }
                }
                try {
                    processStart.getOutputStream().close();
                } catch (Throwable th9) {
                    ResultKt.createFailure(th9);
                }
                try {
                    processStart.getInputStream().close();
                } catch (Throwable th10) {
                    ResultKt.createFailure(th10);
                }
                errorStream = processStart.getErrorStream();
            } else {
                if (!processStart.waitFor(j, timeUnit)) {
                    BundleKt.terminateProcess(processStart);
                    commandOutput.join(1000L);
                    throw new IllegalStateException("Lệnh hết thời hạn; không tự chạy lại. Kiểm tra log/tiến trình trước khi thử tiếp.");
                }
                commandOutput.join(2000L);
                strResult = commandOutput.result();
                if (processStart.exitValue() != 0) {
                    String strTakeLast2 = StringsKt.takeLast(4096, strResult);
                    if (StringsKt.isBlank(strTakeLast2)) {
                        strTakeLast2 = "Lệnh lỗi " + processStart.exitValue();
                    }
                    throw new IllegalStateException(strTakeLast2.toString());
                }
                if (processStart.isAlive()) {
                    try {
                        processStart.destroyForcibly();
                    } catch (Throwable th11) {
                        ResultKt.createFailure(th11);
                    }
                }
                try {
                    processStart.getOutputStream().close();
                } catch (Throwable th12) {
                    ResultKt.createFailure(th12);
                }
                try {
                    processStart.getInputStream().close();
                } catch (Throwable th13) {
                    ResultKt.createFailure(th13);
                }
                errorStream = processStart.getErrorStream();
            }
            errorStream.close();
        } catch (Throwable th14) {
            ResultKt.createFailure(th14);
        }
        return strResult;
    }

    public static /* synthetic */ String exec$default(ShellBridge shellBridge, List list, long j, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        return shellBridge.exec(list, j, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean existingRootReady() {
        return this.rootTransport.isReady();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String factoryIdentityEvidence$lambda$254(RomProfile romProfile, String str, String str2, int i) throws Exception {
        String str3 = romProfile.deviceId;
        if (!str2.matches("[a-f0-9]{64}")) {
            Util$$ExternalSyntheticLambda2.m("Factory challenge shape");
            return null;
        }
        String strBrand = DpKt.brand(str3);
        byte[] bytes = str2.getBytes(StandardCharsets.UTF_8);
        Iterator it = DpKt.candidates(str3, str).iterator();
        while (it.hasNext()) {
            LinkedHashMap linkedHashMapRequest = DpKt.request(strBrand, (String[]) it.next(), bytes, true, i);
            if (linkedHashMapRequest != null) {
                linkedHashMapRequest.put("challenge", str2);
                return new JSONObject(linkedHashMapRequest).toString();
            }
        }
        Util$$ExternalSyntheticLambda2.m$1("CMT_FACTORY_IDENTITY_UNCONFIRMED: factory IDs rejected");
        return null;
    }

    private final String getDeployedHelperHash() {
        return this.rootTransport.deployedHelperHash;
    }

    private final String getDeployedJob() {
        return this.rootTransport.deployedJob;
    }

    private final String getDeployedPhase() {
        return this.rootTransport.deployedPhase;
    }

    private final String getDeployedProfile() {
        return this.rootTransport.deployedProfile;
    }

    private final String getDeployedRootHash() {
        return this.rootTransport.deployedRootHash;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getDeviceIsVivo() {
        return ((Boolean) this.deviceIsVivo$delegate.getValue()).booleanValue();
    }

    private final boolean getRootAttemptPending() {
        return this.rootTransport.getAttemptPending();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean ghostkeyRunning() {
        Object objCreateFailure;
        try {
            objCreateFailure = Boolean.valueOf(!StringsKt.isBlank(exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/pidof", "ghostkey"}), 5L, null, 4, null)));
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        Object obj = Boolean.FALSE;
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = obj;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }

    private final boolean hasTmpRootSidecars(boolean z) {
        Object objCreateFailure;
        ArrayList arrayList = TemporaryRootCleanup.n6SidecarPaths;
        if (arrayList == null || !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Path path = new File((String) obj).toPath();
                if (Files.exists(path, LinkOption.NOFOLLOW_LINKS) && !Files.isSymbolicLink(path)) {
                    return true;
                }
            }
        }
        try {
            objCreateFailure = new File("/data/local/tmp").listFiles();
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = null;
        }
        Object obj2 = (Object[]) objCreateFailure;
        if (obj2 == null) {
            obj2 = new File[0];
        }
        for (File file : (File[]) obj2) {
            Path path2 = file.toPath();
            if (!Files.isSymbolicLink(path2)) {
                String name = file.getName();
                if (ErrorCode$EnumUnboxingLocalUtility.m$1(name, "^\\.k[0-9].*$", name) || Intrinsics.areEqual(file.getName(), "ch") || Intrinsics.areEqual(file.getName(), "nv_bak")) {
                    return true;
                }
                String name2 = file.getName();
                if (ErrorCode$EnumUnboxingLocalUtility.m$1(name2, "^\\.sc[0-9]+$", name2) && Files.isRegularFile(path2, LinkOption.NOFOLLOW_LINKS)) {
                    return true;
                }
                if (z) {
                    String name3 = file.getName();
                    name3.getClass();
                    if (StringsKt__StringsJVMKt.startsWith(name3, "cmt-finish-", false) && Files.isDirectory(path2, LinkOption.NOFOLLOW_LINKS)) {
                        return true;
                    }
                }
                if (z && Intrinsics.areEqual(file.getName(), ".cmt-temp-cleanup") && Files.isDirectory(path2, LinkOption.NOFOLLOW_LINKS)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [boolean, int] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    private final JSONObject inspectInterruptedWrite(HistoricalSessionPolicy.InterruptedObserverHandle interruptedObserverHandle) throws JSONException {
        String str;
        Object obj;
        CharSequence charSequence;
        boolean zMatchesQuery;
        Integer num;
        String str2;
        Object objCreateFailure;
        byte[] bArrDecode;
        Object objCreateFailure2;
        CharSequence charSequenceSubSequence;
        HistoricalSessionPolicy historicalSessionPolicy = HistoricalSessionPolicy.INSTANCE;
        String deployedJob = getDeployedJob();
        String deployedProfile = getDeployedProfile();
        ComposerKt$$ExternalSyntheticLambda1 composerKt$$ExternalSyntheticLambda1 = new ComposerKt$$ExternalSyntheticLambda1((byte) 24);
        composerKt$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        ServiceClient$post$1 serviceClient$post$1 = new ServiceClient$post$1(1, Companion, Companion.class, "quote", "quote(Ljava/lang/String;)Ljava/lang/String;", 0, (byte) 16);
        String str3 = "current";
        interruptedObserverHandle.getClass();
        String str4 = interruptedObserverHandle.operation;
        String str5 = interruptedObserverHandle.plan;
        String str6 = interruptedObserverHandle.path;
        String str7 = interruptedObserverHandle.slot;
        RuntimePackage runtimePackage = interruptedObserverHandle.runtime;
        deployedJob.getClass();
        deployedProfile.getClass();
        RuntimePackage runtimePackage2 = runtimePackage;
        JSONObject jSONObjectPut = new JSONObject().put("state", "UNKNOWN").put("observation", "interrupted_write_v1");
        try {
            Object string = StringsKt.trim(inspectInterruptedWrite$lambda$238(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/getprop", "ro.boot.slot_suffix"}), 5)).toString();
            jSONObjectPut.put("currentSlot", string).put("sourceSlot", str7).put("plan", str5).put("operation", str4);
            jSONObjectPut.put("bootReason", StringsKt.take(PSKKeyManager.MAX_KEY_LENGTH_BYTES, StringsKt.trim(inspectInterruptedWrite$lambda$238(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/getprop", "sys.boot.reason"}), 5)).toString()));
            if (!Intrinsics.areEqual(string, "_".concat(str7))) {
                JSONObject jSONObjectPut2 = jSONObjectPut.put("cause", "SOURCE_SLOT_CHANGED");
                jSONObjectPut2.getClass();
                return jSONObjectPut2;
            }
            if (deployedJob.length() > 0 && (!deployedJob.equals(str6) || !deployedProfile.equals(runtimePackage2.getProfile().hash))) {
                JSONObject jSONObjectPut3 = jSONObjectPut.put("cause", "OTHER_DEPLOYMENT");
                jSONObjectPut3.getClass();
                return jSONObjectPut3;
            }
            ?? Equals = str7.equals("a");
            JSONObject jSONObject = new JSONObject(new String(runtimePackage2.getProfile().raw, Charsets.UTF_8)).getJSONObject("device").getJSONObject("bootHal");
            String string2 = jSONObject.getString("service");
            try {
                if (!Intrinsics.areEqual(string2, "android.hardware.boot.IBootControl/default")) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                Map mapMapOf = MapsKt__MapsKt.mapOf(new Pair("active", 1), new Pair("current", 2), new Pair("slots", 3), new Pair("merge", 4), new Pair("bootable", 6), new Pair("successful", 7), new Pair("versionCode", 16777215));
                if (!existingRootReady()) {
                    JSONObject jSONObjectPut4 = jSONObjectPut.put("cause", "EXISTING_ACCESS_UNAVAILABLE");
                    jSONObjectPut4.getClass();
                    return jSONObjectPut4;
                }
                File file = new File(CORE);
                try {
                    String strDeploymentHelperHash = runtimePackage2.deploymentHelperHash("run", "");
                    try {
                        charSequence = "";
                        try {
                            if (Files.isRegularFile(file.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                                long length = file.length();
                                if (1 <= length && length < 4194305 && RomProfileKt.sha256(new FileInputStream(file)).equals(strDeploymentHelperHash)) {
                                    String str8 = (String) serviceClient$post$1.invoke(CORE);
                                    SimUpgrade simUpgrade = WorkerObservation.Companion;
                                    String strInspectInterruptedWriteOnBridge$query = HistoricalSessionPolicy.inspectInterruptedWriteOnBridge$query(composerKt$$ExternalSyntheticLambda1, str8, serviceClient$post$1, interruptedObserverHandle, "worker-status");
                                    simUpgrade.getClass();
                                    WorkerObservation workerObservation = SimUpgrade.parse(strInspectInterruptedWriteOnBridge$query);
                                    if (workerObservation != WorkerObservation.IDLE) {
                                        JSONObject jSONObjectPut5 = jSONObjectPut.put("state", workerObservation.name());
                                        jSONObjectPut5.getClass();
                                        return jSONObjectPut5;
                                    }
                                    Iterator it = StringsKt.lineSequence(HistoricalSessionPolicy.inspectInterruptedWriteOnBridge$query(composerKt$$ExternalSyntheticLambda1, str8, serviceClient$post$1, interruptedObserverHandle, "operation-query")).iterator();
                                    Object obj2 = null;
                                    boolean z = false;
                                    while (true) {
                                        LinesIterator linesIterator = (LinesIterator) it;
                                        if (!linesIterator.hasNext()) {
                                            String str9 = str3;
                                            if (!z) {
                                                throw new NoSuchElementException("Sequence contains no element matching the predicate.");
                                            }
                                            JSONObject jSONObject2 = new JSONObject((String) obj2);
                                            boolean zAreEqual = Intrinsics.areEqual(new File(str6).getName(), "02a4ce72-44a3-4dd9-a7cf-e7c441c422bd");
                                            if (zAreEqual) {
                                                String str10 = runtimePackage2.getProfile().effectiveContractHash;
                                                str10.getClass();
                                                zMatchesQuery = Trace.matchesPostFinalizeQuery(jSONObject2, str10, strDeploymentHelperHash, str5, str4);
                                            } else {
                                                zMatchesQuery = Trace.matchesQuery(jSONObject2, runtimePackage2.getProfile(), strDeploymentHelperHash, str5, str4);
                                            }
                                            if (!zMatchesQuery) {
                                                JSONObject jSONObjectPut6 = jSONObjectPut.put("cause", "JOURNAL_CHANGED");
                                                jSONObjectPut6.getClass();
                                                return jSONObjectPut6;
                                            }
                                            if (zAreEqual) {
                                                jSONObjectPut.put("postFinalize", true).put("snapshotMergeStatus", StringsKt.take(64, StringsKt.trim(inspectInterruptedWrite$lambda$238(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/getprop", "ro.boot.snapshot_merge.status"}), 5)).toString()));
                                            }
                                            if (zAreEqual) {
                                                num = 8;
                                                try {
                                                    objCreateFailure2 = (String) composerKt$$ExternalSyntheticLambda1.invoke("/system/bin/ls -1A /metadata/ota/snapshots", 8);
                                                } catch (Throwable th) {
                                                    objCreateFailure2 = ResultKt.createFailure(th);
                                                }
                                                if (objCreateFailure2 instanceof Result.Failure) {
                                                    objCreateFailure2 = "<unreadable>";
                                                }
                                                str2 = (String) objCreateFailure2;
                                            } else {
                                                num = 8;
                                                str2 = (String) composerKt$$ExternalSyntheticLambda1.invoke("/system/bin/ls -1A /metadata/ota/snapshots", 8);
                                            }
                                            List listLines = StringsKt.lines(StringsKt.trim(str2).toString());
                                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLines));
                                            Iterator it2 = listLines.iterator();
                                            while (it2.hasNext()) {
                                                arrayList.add(StringsKt.trim((String) it2.next()).toString());
                                            }
                                            List listSorted = CollectionsKt.sorted(arrayList);
                                            String str11 = Equals == 0 ? "_a" : "_b";
                                            List list = runtimePackage2.getProfile().images;
                                            ArrayList arrayList2 = new ArrayList();
                                            for (Object obj3 : list) {
                                                if (((RomImage) obj3).logical) {
                                                    arrayList2.add(obj3);
                                                }
                                            }
                                            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2));
                                            int size = arrayList2.size();
                                            for (int i = 0; i < size; i++) {
                                                Object obj4 = arrayList2.get(i);
                                                int i2 = size;
                                                arrayList3.add(((RomImage) obj4).name + str11);
                                                size = i2;
                                            }
                                            List listSorted2 = CollectionsKt.sorted(arrayList3);
                                            jSONObjectPut.put("snapshotRecords", new JSONArray((Collection) CollectionsKt.take(listSorted, 64)));
                                            if (zAreEqual) {
                                                jSONObjectPut.put("snapshotRecordsExpected", listSorted.equals(listSorted2));
                                            } else if (!listSorted.equals(listSorted2)) {
                                                JSONObject jSONObjectPut7 = jSONObjectPut.put("cause", "SNAPSHOT_RECORDS_CHANGED");
                                                jSONObjectPut7.getClass();
                                                return jSONObjectPut7;
                                            }
                                            if (zAreEqual) {
                                                try {
                                                    Base64.Decoder decoder = Base64.getDecoder();
                                                    String str12 = (String) composerKt$$ExternalSyntheticLambda1.invoke("/system/bin/head -c 4097 /metadata/ota/state | /system/bin/base64", num);
                                                    StringBuilder sb = new StringBuilder();
                                                    for (int i3 = 0; i3 < str12.length(); i3++) {
                                                        char cCharAt = str12.charAt(i3);
                                                        if (!TuplesKt.isWhitespace(cCharAt)) {
                                                            sb.append(cCharAt);
                                                        }
                                                    }
                                                    objCreateFailure = decoder.decode(sb.toString());
                                                } catch (Throwable th2) {
                                                    objCreateFailure = ResultKt.createFailure(th2);
                                                }
                                                if (objCreateFailure instanceof Result.Failure) {
                                                    objCreateFailure = null;
                                                }
                                                bArrDecode = (byte[]) objCreateFailure;
                                            } else {
                                                Base64.Decoder decoder2 = Base64.getDecoder();
                                                String str13 = (String) composerKt$$ExternalSyntheticLambda1.invoke("/system/bin/head -c 4097 /metadata/ota/state | /system/bin/base64", num);
                                                StringBuilder sb2 = new StringBuilder();
                                                for (int i4 = 0; i4 < str13.length(); i4++) {
                                                    char cCharAt2 = str13.charAt(i4);
                                                    if (!TuplesKt.isWhitespace(cCharAt2)) {
                                                        sb2.append(cCharAt2);
                                                    }
                                                }
                                                bArrDecode = decoder2.decode(sb2.toString());
                                            }
                                            Integer numSnapshotState = bArrDecode != null ? Trace.snapshotState(bArrDecode, runtimePackage2.getProfile().sourceFingerprint) : null;
                                            jSONObjectPut.put("snapshotState", numSnapshotState != null ? numSnapshotState.intValue() : -1).put("snapshotStateHash", bArrDecode != null ? RomProfileKt.sha256(bArrDecode) : "UNREADABLE");
                                            if (zAreEqual || (numSnapshotState != null && numSnapshotState.intValue() == 1)) {
                                                int i5 = 1 - Equals;
                                                try {
                                                    Integer numInspectInterruptedWriteOnBridge$readHal = HistoricalSessionPolicy.inspectInterruptedWriteOnBridge$readHal(mapMapOf, jSONObject, string2, composerKt$$ExternalSyntheticLambda1, "versionCode", null);
                                                    Integer numInspectInterruptedWriteOnBridge$readHal2 = HistoricalSessionPolicy.inspectInterruptedWriteOnBridge$readHal(mapMapOf, jSONObject, string2, composerKt$$ExternalSyntheticLambda1, "current", null);
                                                    Integer numInspectInterruptedWriteOnBridge$readHal3 = HistoricalSessionPolicy.inspectInterruptedWriteOnBridge$readHal(mapMapOf, jSONObject, string2, composerKt$$ExternalSyntheticLambda1, "active", null);
                                                    Integer numInspectInterruptedWriteOnBridge$readHal4 = HistoricalSessionPolicy.inspectInterruptedWriteOnBridge$readHal(mapMapOf, jSONObject, string2, composerKt$$ExternalSyntheticLambda1, "merge", null);
                                                    Integer numInspectInterruptedWriteOnBridge$readHal5 = HistoricalSessionPolicy.inspectInterruptedWriteOnBridge$readHal(mapMapOf, jSONObject, string2, composerKt$$ExternalSyntheticLambda1, "successful", Integer.valueOf(i5));
                                                    Integer numInspectInterruptedWriteOnBridge$readHal6 = HistoricalSessionPolicy.inspectInterruptedWriteOnBridge$readHal(mapMapOf, jSONObject, string2, composerKt$$ExternalSyntheticLambda1, "bootable", Integer.valueOf(i5));
                                                    Integer numInspectInterruptedWriteOnBridge$readHal7 = HistoricalSessionPolicy.inspectInterruptedWriteOnBridge$readHal(mapMapOf, jSONObject, string2, composerKt$$ExternalSyntheticLambda1, "bootable", Integer.valueOf((int) Equals));
                                                    Integer numInspectInterruptedWriteOnBridge$readHal8 = HistoricalSessionPolicy.inspectInterruptedWriteOnBridge$readHal(mapMapOf, jSONObject, string2, composerKt$$ExternalSyntheticLambda1, "successful", Integer.valueOf((int) Equals));
                                                    jSONObjectPut.put("halVersion", numInspectInterruptedWriteOnBridge$readHal).put(str9, numInspectInterruptedWriteOnBridge$readHal2).put("active", numInspectInterruptedWriteOnBridge$readHal3).put("merge", numInspectInterruptedWriteOnBridge$readHal4);
                                                    jSONObjectPut.put("sourceSuccessful", numInspectInterruptedWriteOnBridge$readHal5).put("targetBootable", numInspectInterruptedWriteOnBridge$readHal7).put("targetSuccessful", numInspectInterruptedWriteOnBridge$readHal8);
                                                    if (!zAreEqual) {
                                                        int i6 = jSONObject.getInt("version");
                                                        if (numInspectInterruptedWriteOnBridge$readHal != null) {
                                                            if (numInspectInterruptedWriteOnBridge$readHal.intValue() == i6) {
                                                                Integer numInspectInterruptedWriteOnBridge$readHal9 = HistoricalSessionPolicy.inspectInterruptedWriteOnBridge$readHal(mapMapOf, jSONObject, string2, composerKt$$ExternalSyntheticLambda1, "slots", null);
                                                                if (numInspectInterruptedWriteOnBridge$readHal9 != null) {
                                                                    if (numInspectInterruptedWriteOnBridge$readHal9.intValue() == 2) {
                                                                        if (numInspectInterruptedWriteOnBridge$readHal2 != null) {
                                                                            if (numInspectInterruptedWriteOnBridge$readHal2.intValue() == i5) {
                                                                                if (numInspectInterruptedWriteOnBridge$readHal3 != null) {
                                                                                    if (numInspectInterruptedWriteOnBridge$readHal3.intValue() == i5) {
                                                                                        if (numInspectInterruptedWriteOnBridge$readHal5 != null) {
                                                                                            if (numInspectInterruptedWriteOnBridge$readHal5.intValue() == 1) {
                                                                                                if (numInspectInterruptedWriteOnBridge$readHal6 != null) {
                                                                                                    if (numInspectInterruptedWriteOnBridge$readHal6.intValue() == 1) {
                                                                                                        if (numInspectInterruptedWriteOnBridge$readHal4 != null) {
                                                                                                            if (numInspectInterruptedWriteOnBridge$readHal4.intValue() == 0) {
                                                                                                                if (numInspectInterruptedWriteOnBridge$readHal7 != null) {
                                                                                                                    if (numInspectInterruptedWriteOnBridge$readHal7.intValue() == 0) {
                                                                                                                        if (numInspectInterruptedWriteOnBridge$readHal8 == null || numInspectInterruptedWriteOnBridge$readHal8.intValue() != 0) {
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        JSONObject jSONObjectPut8 = jSONObjectPut.put("cause", "BOOT_CONTROL_CHANGED");
                                                        jSONObjectPut8.getClass();
                                                        return jSONObjectPut8;
                                                    }
                                                    jSONObjectPut.put("slots", HistoricalSessionPolicy.inspectInterruptedWriteOnBridge$readHal(mapMapOf, jSONObject, string2, composerKt$$ExternalSyntheticLambda1, "slots", null));
                                                    SimUpgrade simUpgrade2 = WorkerObservation.Companion;
                                                    String strInspectInterruptedWriteOnBridge$query2 = HistoricalSessionPolicy.inspectInterruptedWriteOnBridge$query(composerKt$$ExternalSyntheticLambda1, str8, serviceClient$post$1, interruptedObserverHandle, "worker-status");
                                                    simUpgrade2.getClass();
                                                    JSONObject jSONObjectPut9 = jSONObjectPut.put("state", SimUpgrade.parse(strInspectInterruptedWriteOnBridge$query2).name());
                                                    jSONObjectPut9.getClass();
                                                    return jSONObjectPut9;
                                                } catch (Exception e) {
                                                    e = e;
                                                    str = "cause";
                                                    obj = charSequence;
                                                }
                                            }
                                            JSONObject jSONObjectPut10 = jSONObjectPut.put("cause", "SNAPSHOT_NOT_INITIATED");
                                            jSONObjectPut10.getClass();
                                            return jSONObjectPut10;
                                        }
                                        Object next = linesIterator.next();
                                        String str14 = (String) next;
                                        str14.getClass();
                                        it = it;
                                        int length2 = str14.length();
                                        str3 = str3;
                                        int i7 = 0;
                                        while (true) {
                                            if (i7 >= length2) {
                                                charSequenceSubSequence = charSequence;
                                                break;
                                            }
                                            if (!TuplesKt.isWhitespace(str14.charAt(i7))) {
                                                charSequenceSubSequence = str14.subSequence(i7, str14.length());
                                                break;
                                            }
                                            i7++;
                                        }
                                        if (StringsKt__StringsJVMKt.startsWith(charSequenceSubSequence.toString(), "{", false)) {
                                            if (z) {
                                                throw new IllegalArgumentException("Sequence contains more than one matching element.");
                                            }
                                            obj2 = next;
                                            z = true;
                                        }
                                    }
                                    JSONObject jSONObjectPut11 = jSONObjectPut.put(str, "LIVE_CHECK_FAILED");
                                    List list2 = ErrorReport.files;
                                    String message = e.getMessage();
                                    JSONObject jSONObjectPut12 = jSONObjectPut11.put("detail", StringsKt.take(1200, ErrorReport.redact$app(message == null ? obj : message)));
                                    jSONObjectPut12.getClass();
                                    return jSONObjectPut12;
                                }
                            }
                            JSONObject jSONObjectPut13 = jSONObjectPut.put("cause", "PINNED_HELPER_UNAVAILABLE");
                            jSONObjectPut13.getClass();
                            return jSONObjectPut13;
                        } catch (Exception e2) {
                            e = e2;
                            str = "cause";
                            obj = charSequence;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        str = "cause";
                        obj = "";
                    }
                } catch (Exception e4) {
                    e = e4;
                    charSequence = "";
                }
            } catch (Exception e5) {
                e = e5;
                str = Equals;
                obj = runtimePackage2;
            }
        } catch (Exception e6) {
            e = e6;
            str = "cause";
            obj = "";
        }
    }

    private static final String inspectInterruptedWrite$lambda$238(ShellBridge shellBridge, List list, int i) {
        list.getClass();
        return exec$default(shellBridge, list, i, null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String inspectInterruptedWrite$lambda$239(ShellBridge shellBridge, String str, int i) {
        str.getClass();
        return shellBridge.root(str, i);
    }

    private final List<Pair> inspectPersistentLaunchers() {
        List list = TemporaryRootCleanup.persistentLaunchers;
        List list2 = TemporaryRootCleanup.persistentLaunchers;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(temporaryLauncher((String) it.next()));
        }
        return TemporaryRootCleanup.validatePersistentLaunchers$app(arrayList);
    }

    private final Boolean isExSystemServiceDisabled() {
        Object objCreateFailure;
        boolean z;
        try {
            String strExec$default = exec$default(this, OplusExSystemServiceRestore.LIST_DISABLED_ARGV, 10L, null, 4, null);
            strExec$default.getClass();
            Iterator it = StringsKt.lineSequence(strExec$default).iterator();
            while (true) {
                LinesIterator linesIterator = (LinesIterator) it;
                if (!linesIterator.hasNext()) {
                    z = false;
                    break;
                }
                if (Intrinsics.areEqual(StringsKt.trim((String) linesIterator.next()).toString(), "package:com.oplus.exsystemservice")) {
                    z = true;
                    break;
                }
            }
            objCreateFailure = Boolean.valueOf(z);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = null;
        }
        return (Boolean) objCreateFailure;
    }

    private final boolean isPreAdmissionSingleFireBootLocked() {
        Object objCreateFailure;
        if (!this.observerSingleFirePerBoot) {
            return false;
        }
        String currentBootId = readCurrentBootId();
        try {
            Regex regex = N6RootLifecycle.NC_SOCKET_SU_REGEX;
            N6RootLifecycle.requireCarrierBootAllowed(new File("/data/local/tmp/.cmt-n6root-carrier-boot.json"), currentBootId, true, this.observerNativeBootFile);
            objCreateFailure = Boolean.FALSE;
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        Object obj = Boolean.TRUE;
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = obj;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }

    private final String job(String str) {
        if (JOB.matches(str)) {
            return str;
        }
        Util$$ExternalSyntheticLambda2.m("Invalid private job path");
        return null;
    }

    private final String keepBootStamp(File file) {
        Companion companion = Companion;
        String path = file.getPath();
        path.getClass();
        companion.getClass();
        List list = PrivilegedRootTransport.TCP_CLIENTS;
        String string = StringsKt.trim(root(Trace.quote(path).concat(" boot-stamp"), 15L)).toString();
        Set set = KeepDataFinish.temporarySuHashes;
        if (KeepDataFinish.validBootStamp(string)) {
            return string;
        }
        Util$$ExternalSyntheticLambda2.m$1("Keep boot time unavailable");
        return null;
    }

    private final String keepFinishLog(String str, String str2, String str3, boolean z) {
        Companion.getClass();
        List list = PrivilegedRootTransport.TCP_CLIENTS;
        String strQuote = Trace.quote(str2 + "/" + str3);
        String str4 = z ? ">>" : ">";
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("umask 022; test ! -L ", strQuote, " || exit 1; ", str, " ");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, str4, " ", strQuote, " 2>&1; cmt_rc=$?; chmod 644 ");
        sbM3m.append(strQuote);
        sbM3m.append("; cat ");
        sbM3m.append(strQuote);
        sbM3m.append("; exit $cmt_rc");
        return sbM3m.toString();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0047  */
    private final String knownPreloadStagingHash() {
        Object objCreateFailure;
        try {
            File file = new File("/data/local/tmp/n6pre.so");
            StructStat structStatLstat = Os.lstat(file.getPath());
            if (OsConstants.S_ISREG(structStatLstat.st_mode)) {
                long j = structStatLstat.st_size;
                if (1 > j || j >= 8388609) {
                    objCreateFailure = null;
                } else {
                    objCreateFailure = RomProfileKt.sha256(new FileInputStream(file));
                    Set set = KeepDataFinish.temporarySuHashes;
                    int i = structStatLstat.st_uid;
                    long j2 = structStatLstat.st_nlink;
                    if (i != 2000 || j2 != 1 || !KeepDataFinish.knownPreloadStagingHashes.contains(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                }
            } else {
                objCreateFailure = null;
            }
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        return (String) (objCreateFailure instanceof Result.Failure ? null : objCreateFailure);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeEngineProgress$lambda$423$lambda$418(Process process, ShellBridge shellBridge) {
        try {
            InputStream inputStream = process.getInputStream();
            inputStream.getClass();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8), 8192);
            try {
                for (String str : (ConstrainedOnceSequence) UnsignedKt.lineSequence(bufferedReader)) {
                    Pair callbackLine = UeEngineProgress.parseCallbackLine(str);
                    if (callbackLine != null) {
                        String str2 = (String) callbackLine.first;
                        float fFloatValue = ((Number) callbackLine.second).floatValue();
                        shellBridge.engineLiveStatus = str2;
                        shellBridge.engineLiveFraction = fFloatValue;
                        shellBridge.engineLiveUpdatedAt = SystemClock.elapsedRealtime();
                        if (!Intrinsics.areEqual(str2, "IDLE")) {
                            if (Intrinsics.areEqual(str2, "UPDATED_NEED_REBOOT")) {
                            }
                        }
                        process.destroyForcibly();
                        bufferedReader.close();
                        synchronized (shellBridge.engineObserverLock) {
                            if (shellBridge.engineObserverProcess == process) {
                                shellBridge.engineObserverProcess = null;
                            }
                        }
                        return;
                    }
                    if (StringsKt.contains(str, "onPayloadApplicationComplete(", false)) {
                        process.destroyForcibly();
                        bufferedReader.close();
                        synchronized (shellBridge.engineObserverLock) {
                            if (shellBridge.engineObserverProcess == process) {
                                shellBridge.engineObserverProcess = null;
                            }
                        }
                        return;
                    }
                }
                bufferedReader.close();
                synchronized (shellBridge.engineObserverLock) {
                    if (shellBridge.engineObserverProcess == process) {
                        shellBridge.engineObserverProcess = null;
                    }
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    ResultKt.closeFinally(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Exception unused) {
            synchronized (shellBridge.engineObserverLock) {
                if (shellBridge.engineObserverProcess == process) {
                    shellBridge.engineObserverProcess = null;
                }
            }
        } catch (Throwable th3) {
            synchronized (shellBridge.engineObserverLock) {
                if (shellBridge.engineObserverProcess == process) {
                    shellBridge.engineObserverProcess = null;
                }
                throw th3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeEngineProgress$lambda$423$lambda$421(Process process, ShellBridge shellBridge) {
        while (process.isAlive()) {
            try {
                Thread.sleep(3000L);
                if (SystemClock.elapsedRealtime() - shellBridge.engineLivePolledAt > 12000) {
                    try {
                        process.destroyForcibly();
                        return;
                    } catch (Throwable th) {
                        ResultKt.createFailure(th);
                        return;
                    }
                }
            } catch (InterruptedException unused) {
                return;
            }
        }
    }

    private final String photosAiLabelCommand(String str) {
        Companion companion = Companion;
        String str2 = this.apk;
        companion.getClass();
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("CLASSPATH=", Companion.quote(str2), " /system/bin/app_process /system/bin ", PhotosAiLabel.class.getName(), " ");
        sbM3m.append(str);
        return sbM3m.toString();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0059  */
    private final String pinnedSessionSuHash() {
        Object objCreateFailure;
        String string;
        try {
            File file = new File("/data/local/tmp/.cmt-temp-su.sha256");
            StructStat structStatLstat = Os.lstat(file.getPath());
            if (OsConstants.S_ISREG(structStatLstat.st_mode) && structStatLstat.st_uid == 2000 && structStatLstat.st_nlink == 1) {
                long j = structStatLstat.st_size;
                if (64 > j || j >= 129) {
                    objCreateFailure = string;
                    objCreateFailure = null;
                } else {
                    string = StringsKt.trim(FilesKt.readText(file, Charsets.UTF_8)).toString();
                    Pattern patternCompile = Pattern.compile("[a-f0-9]{64}");
                    patternCompile.getClass();
                    string.getClass();
                    if (!patternCompile.matcher(string).matches()) {
                        objCreateFailure = string;
                        objCreateFailure = null;
                    }
                }
            } else {
                objCreateFailure = string;
                objCreateFailure = null;
            }
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        objCreateFailure = string;
        return (String) (objCreateFailure instanceof Result.Failure ? null : objCreateFailure);
    }

    private static final Unit plan$lambda$183(ShellBridge shellBridge, String str) throws JSONException {
        SimUpgrade simUpgrade = WorkerObservation.Companion;
        String strWorkerStatus = shellBridge.workerStatus(str);
        simUpgrade.getClass();
        SimUpgrade.parse(strWorkerStatus).requireIdle();
        if (shellBridge.existingRootReady()) {
            return Unit.INSTANCE;
        }
        Util$$ExternalSyntheticLambda2.m$1("CMT_ROOT_PROBE_UNCONFIRMED");
        return null;
    }

    private static final String plan$lambda$184(ShellBridge shellBridge, String str, int i) {
        str.getClass();
        return shellBridge.root(str, i);
    }

    private static final String plan$lambda$194(ShellBridge shellBridge, String str, int i) {
        str.getClass();
        return shellBridge.root(str, i);
    }

    private final String powerReboot(String str) throws JSONException {
        Object objCreateFailure;
        Object obj = null;
        if (!existingRootReady()) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_REBOOT_NOT_SENT: existing root channel is unavailable");
            return null;
        }
        RomProfile romProfileDeployedRuntimeProfile = deployedRuntimeProfile();
        if (romProfileDeployedRuntimeProfile.getDevicePolicy()) {
            try {
                prepareKeepIdentity(str, "apply");
                Companion.getClass();
                cleanKeepReboot(str, "\"${backup}/cmtoppo-core/cmt-core\" reboot ".concat(Companion.quote(str)));
                return "Đã gửi lệnh khởi động lại; đang chờ thiết bị phản hồi";
            } catch (IOException unused) {
                return "Kênh root đóng trước xác nhận; kiểm tra máy, không tự gửi lại lệnh reboot.";
            }
        }
        try {
            Companion.getClass();
            List list = PrivilegedRootTransport.TCP_CLIENTS;
            String strRoot = root(Trace.quote(CORE) + " reboot-check " + Companion.quote(str), REBOOT_TIMEOUT_SECONDS);
            String strRebootCommand$app = Companion.rebootCommand$app(strRoot);
            try {
                if (romProfileDeployedRuntimeProfile.isVivo()) {
                    Iterator it = StringsKt.lineSequence(strRoot).iterator();
                    while (true) {
                        LinesIterator linesIterator = (LinesIterator) it;
                        if (!linesIterator.hasNext()) {
                            break;
                        }
                        Object next = linesIterator.next();
                        if (!StringsKt.isBlank((String) next)) {
                            obj = next;
                        }
                    }
                    String str2 = (String) obj;
                    if (!CollectionsKt.contains((romProfileDeployedRuntimeProfile.getVivoRegionSwitch() && romProfileDeployedRuntimeProfile.wipeData) ? ArraysKt.toSet(new String[]{"normal", "recovery"}) : TuplesKt.setOf("normal"), str2)) {
                        if (str2 == null) {
                            str2 = "missing";
                        }
                        throw new IllegalStateException(("CMT_REBOOT_NOT_SENT: unexpected reboot mode for Vivo: " + str2).toString());
                    }
                    try {
                        objCreateFailure = StringsKt.trim(FilesKt.readText(new File("/proc/sys/kernel/random/boot_id"), Charsets.UTF_8)).toString();
                    } catch (Throwable th) {
                        objCreateFailure = ResultKt.createFailure(th);
                    }
                    if (objCreateFailure instanceof Result.Failure) {
                        objCreateFailure = "";
                    }
                    String str3 = (String) objCreateFailure;
                    List list2 = AppSelinuxHealScript.CRITICAL_PACKAGES;
                    String strBuildRootInvocationCommand$default = AppSelinuxHealScript.buildRootInvocationCommand$default(false);
                    if (StringsKt.isBlank(str3)) {
                        root(strBuildRootInvocationCommand$default + "\n" + strRebootCommand$app, 25L);
                    } else {
                        List list3 = TemporaryRootCleanup.persistentLaunchers;
                        root(strBuildRootInvocationCommand$default + "\n" + TemporaryRootCleanup.hardPurgeForPlayIntegrityScript(str3, true, true) + "\n" + strRebootCommand$app, 30L);
                    }
                } else {
                    Iterator it2 = StringsKt.lineSequence(strRoot).iterator();
                    while (true) {
                        LinesIterator linesIterator2 = (LinesIterator) it2;
                        if (!linesIterator2.hasNext()) {
                            break;
                        }
                        Object next2 = linesIterator2.next();
                        if (!StringsKt.isBlank((String) next2)) {
                            obj = next2;
                        }
                    }
                    if (Intrinsics.areEqual(obj, "normal")) {
                        prepareKeepIdentity(str, "apply");
                        cleanKeepReboot(str, strRebootCommand$app);
                    } else {
                        root(strRebootCommand$app, 20L);
                    }
                }
                return "Đã gửi lệnh khởi động lại; đang chờ thiết bị phản hồi";
            } catch (IOException unused2) {
                return "Kênh root đóng trước xác nhận; kiểm tra máy, không tự gửi lại lệnh reboot.";
            }
        } catch (Exception e) {
            throw new IllegalStateException(ObjectListKt$$ExternalSyntheticOutline0.m("CMT_REBOOT_NOT_SENT: ", e.getMessage()), e);
        }
    }

    private final String prepareKeepIdentity(String str, String str2) throws IOException {
        RuntimePolicy runtimePolicy;
        RomProfile romProfileDeployedRuntimeProfile = deployedRuntimeProfile();
        if (romProfileDeployedRuntimeProfile.getKeepLab()) {
            return "Identity is bound to the signed native lab transaction";
        }
        if (romProfileDeployedRuntimeProfile.wipeData || romProfileDeployedRuntimeProfile.optionalWipe || romProfileDeployedRuntimeProfile.getCapacityGuard() || romProfileDeployedRuntimeProfile.getSuperSync() || !romProfileDeployedRuntimeProfile.getTargetRegion().equals("GLO")) {
            return "";
        }
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            boolean zRequiresCnOverride = DpKt.requiresCnOverride(romProfileDeployedRuntimeProfile.deviceId);
            Binder.restoreCallingIdentity(jClearCallingIdentity);
            if (romProfileDeployedRuntimeProfile.getDevicePolicy()) {
                if (zRequiresCnOverride) {
                    return root(keepFinishLog("printf '%s\\n' CMT_FACTORY_IDENTITY_PMX110_HARDWARE_VERIFIED", str, "keep-identity.log", false), 30L);
                }
                Util$$ExternalSyntheticLambda2.m$1("CMT_FACTORY_IDENTITY_UNCONFIRMED: X10 maintenance requires verified PMX110 hardware");
                return null;
            }
            if (zRequiresCnOverride) {
                File fileDeployKeepFinishUtility = deployKeepFinishUtility();
                return root(keepFinishLog(CollectionsKt.joinToString$default(UnsignedKt.listOf((Object[]) new String[]{fileDeployKeepFinishUtility.getPath(), str, romProfileDeployedRuntimeProfile.hash, keepBootStamp(fileDeployKeepFinishUtility), romProfileDeployedRuntimeProfile.deviceId, str2}), " ", null, null, new ServiceClient$post$1(1, Companion, Companion.class, "quote", "quote(Ljava/lang/String;)Ljava/lang/String;", 0, (byte) 18), 30), str, "keep-identity.log", false), 30L);
            }
            RuntimePackage runtimePackage = romProfileDeployedRuntimeProfile.runtime;
            if (runtimePackage != null && (runtimePolicy = runtimePackage.policy) != null && runtimePolicy.factoryIdentityFromApp) {
                return root(keepFinishLog("printf '%s\n' CMT_FACTORY_IDENTITY_NATIVE_GLOBAL_VERIFIED", str, "keep-identity.log", false), 30L);
            }
            Util$$ExternalSyntheticLambda2.m$1("CMT_FACTORY_IDENTITY_UNCONFIRMED: native Global requires the signed factory-identity helper update");
            return null;
        } catch (Throwable th) {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
            throw th;
        }
    }

    private final void prepareRootRuntime() {
        this.rootTransport.prepareRootRuntime();
    }

    /* JADX WARN: Code duplicated, block: B:165:0x0180 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x0099 A[Catch: all -> 0x008d, TryCatch #6 {all -> 0x008d, blocks: (B:27:0x006a, B:29:0x0072, B:31:0x007d, B:40:0x0095, B:41:0x0098, B:42:0x0099, B:43:0x00f7, B:45:0x00fd, B:47:0x0109, B:49:0x0114, B:51:0x0137, B:58:0x0178, B:59:0x017b, B:30:0x0076, B:48:0x010d, B:38:0x0093, B:56:0x0176), top: B:157:0x006a, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00fd A[Catch: all -> 0x008d, TryCatch #6 {all -> 0x008d, blocks: (B:27:0x006a, B:29:0x0072, B:31:0x007d, B:40:0x0095, B:41:0x0098, B:42:0x0099, B:43:0x00f7, B:45:0x00fd, B:47:0x0109, B:49:0x0114, B:51:0x0137, B:58:0x0178, B:59:0x017b, B:30:0x0076, B:48:0x010d, B:38:0x0093, B:56:0x0176), top: B:157:0x006a, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0109 A[Catch: all -> 0x008d, TRY_LEAVE, TryCatch #6 {all -> 0x008d, blocks: (B:27:0x006a, B:29:0x0072, B:31:0x007d, B:40:0x0095, B:41:0x0098, B:42:0x0099, B:43:0x00f7, B:45:0x00fd, B:47:0x0109, B:49:0x0114, B:51:0x0137, B:58:0x0178, B:59:0x017b, B:30:0x0076, B:48:0x010d, B:38:0x0093, B:56:0x0176), top: B:157:0x006a, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x017c  */
    /* JADX WARN: Code duplicated, block: B:67:0x0188  */
    /* JADX WARN: Instruction removed from duplicated block: B:42:0x0099, please report this as an issue */
    private final void protectConversionFromOta(String str) throws IOException {
        RomProfile profile;
        Object next;
        Iterator it;
        String strOptString;
        ZipEntry entry;
        InputStream inputStream;
        byte[] bytes;
        String str2;
        RuntimePackage runtimePackage = this.trustedRuntime;
        if (runtimePackage == null || (profile = runtimePackage.getProfile()) == null || !Intrinsics.areEqual(profile.hash, getDeployedProfile()) || !profile.getProtectsConversionFromOta()) {
            profile = null;
        }
        if (profile == null || (str2 = profile.id) == null) {
            Iterator it2 = ProfileRegistryKt.regionalProfileHashes.entrySet().iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!((Set) ((Map.Entry) next).getValue()).contains(getDeployedProfile()));
            Map.Entry entry2 = (Map.Entry) next;
            if (entry2 != null) {
                str2 = (String) entry2.getKey();
            } else {
                ZipFile zipFile = new ZipFile(this.apk);
                try {
                    ZipEntry entry3 = zipFile.getEntry("assets/core/v2_padmini_glo16_601_global16_601_cnodm_wipe/profile.json");
                    if (entry3 != null) {
                        InputStream inputStream2 = zipFile.getInputStream(entry3);
                        try {
                            inputStream2.getClass();
                            String strSha256 = RomProfileKt.sha256(inputStream2);
                            inputStream2.close();
                            if (!strSha256.equals(getDeployedProfile())) {
                                it = UnsignedKt.listOf((Object[]) new String[]{"assets/core/v2_x10pm_cn114_global106/profile.json", "assets/core/v2_x10pm_glo17_integrity_ota/profile.json", "assets/core/v2_x10pm_glo106_cn105/profile.json", "assets/core/v2_n5_cn17_global600/profile.json", "assets/core/v2_n5_cn17_glo17/profile.json", "assets/core/v2_n5_glo16_glo17/profile.json", "assets/core/v2_n5_glo200_glo17/profile.json", "assets/core/v2_n5_glo200_cn17/profile.json", "assets/core/v2_n5_glo16_cn17/profile.json", "assets/core/v2_n5_glo17_cn17/profile.json", "assets/core/v2_cn17_global170102_cnmcf/profile.json", "assets/core/v2_glo17_display_repair/profile.json", "assets/core/v2_cn17_global170102_cnmcf_guard/profile.json", "assets/core/v2_cn17_global170102_cnodm_guard/profile.json", "assets/core/v2_cn16_global170102_cnmcf_guard/profile.json", "assets/core/v2_glo500_global170102_cnmcf_guard/profile.json", "assets/core/v2_glo600_global170102_cnmcf_guard/profile.json", "assets/core/v2_glo17_global170102_guard/profile.json", "assets/core/v2_glo17_cn170102_restore/profile.json", "assets/core/v2_x9pro_ota_lock/profile.json", "assets/core/v2_x9pro_ota_unlock/profile.json", "assets/core/v2_x9u_sim_glo17/profile.json", "assets/core/v2_x9u_glo600_sim_glo17/profile.json", "assets/core/session_legacy_" + getDeployedProfile() + "/profile.json"}).iterator();
                                do {
                                    if (it.hasNext()) {
                                        strOptString = null;
                                        break;
                                    }
                                    entry = zipFile.getEntry((String) it.next());
                                    if (entry != null) {
                                        inputStream = zipFile.getInputStream(entry);
                                        try {
                                            inputStream.getClass();
                                            bytes = UnsignedKt.readBytes(inputStream);
                                            inputStream.close();
                                            strOptString = new JSONObject(new String(bytes, Charsets.UTF_8)).optString("id");
                                            if (RomProfileKt.sha256(bytes).equals(getDeployedProfile()) || !ArraysKt.toSet(new String[]{"v2_x10pm_cn114_global106", "v2_x10pm_glo17_integrity_ota", "v2_x10pm_glo106_cn105", "v2_n5_cn17_global600", "v2_n5_cn17_glo17", "v2_n5_glo16_glo17", "v2_n5_glo200_glo17", "v2_n5_glo200_cn17", "v2_n5_glo16_cn17", "v2_n5_glo17_cn17", "v2_cn17_global170102_cnmcf", "v2_glo17_display_repair", "v2_x9pro_ota_lock", "v2_x9pro_ota_unlock", "v2_x9u_sim_glo17", "v2_x9u_glo600_sim_glo17", "v2_cn17_global170102_cnmcf_guard", "v2_cn17_global170102_cnodm_guard", "v2_cn16_global170102_cnmcf_guard", "v2_glo500_global170102_cnmcf_guard", "v2_glo600_global170102_cnmcf_guard", "v2_glo17_global170102_guard", "v2_glo17_cn170102_restore"}).contains(strOptString)) {
                                                strOptString = null;
                                            }
                                        } catch (Throwable th) {
                                            try {
                                                throw th;
                                            } catch (Throwable th2) {
                                                ResultKt.closeFinally(inputStream, th);
                                                throw th2;
                                            }
                                        }
                                    } else {
                                        strOptString = null;
                                    }
                                } while (strOptString == null);
                            } else {
                                strOptString = "v2_padmini_glo16_601_global16_601_cnodm_wipe";
                            }
                            zipFile.close();
                            if (strOptString == null) {
                                return;
                            } else {
                                str2 = strOptString;
                            }
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                ResultKt.closeFinally(inputStream2, th3);
                                throw th4;
                            }
                        }
                    } else {
                        it = UnsignedKt.listOf((Object[]) new String[]{"assets/core/v2_x10pm_cn114_global106/profile.json", "assets/core/v2_x10pm_glo17_integrity_ota/profile.json", "assets/core/v2_x10pm_glo106_cn105/profile.json", "assets/core/v2_n5_cn17_global600/profile.json", "assets/core/v2_n5_cn17_glo17/profile.json", "assets/core/v2_n5_glo16_glo17/profile.json", "assets/core/v2_n5_glo200_glo17/profile.json", "assets/core/v2_n5_glo200_cn17/profile.json", "assets/core/v2_n5_glo16_cn17/profile.json", "assets/core/v2_n5_glo17_cn17/profile.json", "assets/core/v2_cn17_global170102_cnmcf/profile.json", "assets/core/v2_glo17_display_repair/profile.json", "assets/core/v2_cn17_global170102_cnmcf_guard/profile.json", "assets/core/v2_cn17_global170102_cnodm_guard/profile.json", "assets/core/v2_cn16_global170102_cnmcf_guard/profile.json", "assets/core/v2_glo500_global170102_cnmcf_guard/profile.json", "assets/core/v2_glo600_global170102_cnmcf_guard/profile.json", "assets/core/v2_glo17_global170102_guard/profile.json", "assets/core/v2_glo17_cn170102_restore/profile.json", "assets/core/v2_x9pro_ota_lock/profile.json", "assets/core/v2_x9pro_ota_unlock/profile.json", "assets/core/v2_x9u_sim_glo17/profile.json", "assets/core/v2_x9u_glo600_sim_glo17/profile.json", "assets/core/session_legacy_" + getDeployedProfile() + "/profile.json"}).iterator();
                        do {
                            if (it.hasNext()) {
                                strOptString = null;
                                break;
                            }
                            entry = zipFile.getEntry((String) it.next());
                            if (entry != null) {
                                inputStream = zipFile.getInputStream(entry);
                                inputStream.getClass();
                                bytes = UnsignedKt.readBytes(inputStream);
                                inputStream.close();
                                strOptString = new JSONObject(new String(bytes, Charsets.UTF_8)).optString("id");
                                if (RomProfileKt.sha256(bytes).equals(getDeployedProfile())) {
                                    strOptString = null;
                                } else {
                                    strOptString = null;
                                }
                            } else {
                                strOptString = null;
                            }
                        } while (strOptString == null);
                        zipFile.close();
                        if (strOptString == null) {
                            return;
                        } else {
                            str2 = strOptString;
                        }
                    }
                } catch (Throwable th5) {
                    try {
                        throw th5;
                    } catch (Throwable th6) {
                        ResultKt.closeFinally(zipFile, th5);
                        throw th6;
                    }
                }
            }
        }
        if (!Intrinsics.areEqual(str, getDeployedJob())) {
            Util$$ExternalSyntheticLambda2.m$1("OTA guard requires its own licensed deployment");
            return;
        }
        int i = 1;
        if ((profile == null || !profile.getSimLockUpgrade()) && !ArraysKt.toSet(new String[]{"v2_x9u_sim_glo17", "v2_x9u_glo600_sim_glo17"}).contains(str2)) {
            boolean zContains = ArraysKt.toSet(new String[]{"v2_x10pm_cn114_global106", "v2_x10pm_glo17_integrity_ota", "v2_x10pm_glo106_cn105"}).contains(str2);
            String str3 = zContains ? "stopped" : "running";
            Companion companion = Companion;
            String str4 = profile != null ? profile.deviceId : null;
            int i2 = 0;
            boolean z = profile != null && profile.getKeepLab();
            companion.getClass();
            str2.getClass();
            boolean z2 = str2.equals("v2_padmini_glo16_601_global16_601_cnodm_wipe") || (Intrinsics.areEqual(str4, "oppo_pad_mini") && !z);
            boolean z3 = Intrinsics.areEqual(profile != null ? profile.deviceId : null, "oppo_pad_mini") && profile.getKeepLab();
            try {
                JSONObject jSONObjectProtectConversionFromOta$otaStatus = protectConversionFromOta$otaStatus(z2 || z3);
                List<String> listConversionOtaCommands$app = Companion.conversionOtaCommands$app(jSONObjectProtectConversionFromOta$otaStatus, z2, z3);
                long jElapsedRealtime = SystemClock.elapsedRealtime() + 120000;
                for (String str5 : listConversionOtaCommands$app) {
                    i2 += i;
                    long jElapsedRealtime2 = (jElapsedRealtime - SystemClock.elapsedRealtime()) / 1000;
                    if (jElapsedRealtime2 <= 0) {
                        throw new IllegalStateException("OTA component blocking timed out");
                    }
                    boolean z4 = z2;
                    try {
                        root(str5, Math.min(15L, jElapsedRealtime2));
                        z2 = z4;
                        i = 1;
                    } catch (Exception e) {
                        throw new IllegalStateException("OTA component " + i2 + "/" + listConversionOtaCommands$app.size() + ": " + e.getMessage(), e);
                    }
                }
                StringBuilder sb = new StringBuilder();
                sb.append("\n                set -e\n                /system/bin/runcon u:r:shell:s0 /system/bin/am force-stop --user 0 com.oplus.ota\n                if ");
                sb.append(!zContains);
                sb.append("; then\n                    /system/bin/runcon u:r:init:s0 /system/bin/start update_engine\n                    for cmt_wait in 1 2 3 4 5; do test \"$(getprop init.svc.update_engine)\" = running && break; sleep 1; done\n                    test \"$(getprop init.svc.update_engine)\" = running\n                fi\n                if test \"$(getprop init.svc.update_engine)\" != stopped; then\n                    engine_status=$(/system/bin/timeout 3 /system/bin/runcon u:r:shell:s0 /system/bin/update_engine_client --follow 2>&1 || true)\n                    printf '%s\\n' \"$engine_status\" | grep -Fq 'onStatusUpdate(UPDATE_STATUS_IDLE (0),'\n                    if printf '%s\\n' \"$engine_status\" | grep -F 'onStatusUpdate(' | grep -Fv 'onStatusUpdate(UPDATE_STATUS_IDLE (0),'; then exit 1; fi\n                    if ");
                sb.append(zContains);
                sb.append("; then /system/bin/runcon u:r:init:s0 /system/bin/stop update_engine; fi\n                fi\n                for cmt_wait in 1 2 3 4 5; do test \"$(getprop init.svc.update_engine)\" = ");
                sb.append(str3);
                sb.append(" && break; sleep 1; done\n                test \"$(getprop init.svc.update_engine)\" = ");
                sb.append(str3);
                sb.append("\n            ");
                root(StringsKt__IndentKt.trimIndent(sb.toString()), 30L);
                JSONObject jSONObjectProtectConversionFromOta$otaStatus2 = protectConversionFromOta$otaStatus(z2);
                if (jSONObjectProtectConversionFromOta$otaStatus2.optBoolean("blocked") && Intrinsics.areEqual(jSONObjectProtectConversionFromOta$otaStatus2.optString("apkSha256"), jSONObjectProtectConversionFromOta$otaStatus.getString("apkSha256")) && Intrinsics.areEqual(jSONObjectProtectConversionFromOta$otaStatus2.getJSONArray("componentNames").toString(), jSONObjectProtectConversionFromOta$otaStatus.getJSONArray("componentNames").toString())) {
                    return;
                }
                throw new IllegalStateException(("OTA component readback failed: " + jSONObjectProtectConversionFromOta$otaStatus2).toString());
            } catch (Exception e2) {
                throw new IllegalStateException(ObjectListKt$$ExternalSyntheticOutline0.m("CONVERSION_OTA_GUARD: ", e2.getMessage()), e2);
            }
        }
    }

    private static final JSONObject protectConversionFromOta$otaStatus(boolean z) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            JSONObject jSONObjectPackageStatus = z ? OtaBlock.packageStatus() : OtaBlock.status();
            jSONObjectPackageStatus.getClass();
            Binder.restoreCallingIdentity(jClearCallingIdentity);
            return jSONObjectPackageStatus;
        } catch (Throwable th) {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int readBootDiagnostic$lambda$227(ShellBridge shellBridge) {
        return Integer.parseInt(StringsKt.trim(exec$default(shellBridge, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/settings", "get", "global", "boot_count"}), 5L, null, 4, null)).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String readCurrentBootId() {
        Object objCreateFailure;
        try {
            objCreateFailure = StringsKt.trim(FilesKt.readText(new File("/proc/sys/kernel/random/boot_id"), Charsets.UTF_8)).toString();
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = "";
        }
        return (String) objCreateFailure;
    }

    private final String readEnvelope(ParcelFileDescriptor parcelFileDescriptor, int i) throws IOException {
        ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor);
        try {
            byte[] nBytes = autoCloseInputStream.readNBytes(i + 1);
            autoCloseInputStream.close();
            if (nBytes.length <= i) {
                return new String(nBytes, Charsets.UTF_8);
            }
            Util$$ExternalSyntheticLambda2.m$1((Object) ObjectListKt$$ExternalSyntheticOutline0.m(nBytes.length, i, "CMT_ENVELOPE_TOO_LARGE: size=", " max="));
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                ResultKt.closeFinally(autoCloseInputStream, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002e  */
    private final OplusExSystemServiceRestore.MarkerRecord readExSystemServiceMarker() {
        Object objCreateFailure;
        Regex regex = OplusExSystemServiceRestore.UUID_DIR_REGEX;
        File file = new File("/data/local/tmp/.cmt-exsys-restore");
        try {
            Path path = file.toPath();
            if (Files.notExists(path, LinkOption.NOFOLLOW_LINKS) || Files.isSymbolicLink(path)) {
                objCreateFailure = null;
            } else {
                String path2 = file.getPath();
                path2.getClass();
                RegularFileStat exSystemServiceMarker$lambda$62 = readExSystemServiceMarker$lambda$62(this, path2);
                if (exSystemServiceMarker$lambda$62 != null && exSystemServiceMarker$lambda$62.uid == 2000 && exSystemServiceMarker$lambda$62.nlink == 1) {
                    long j = exSystemServiceMarker$lambda$62.size;
                    if (1 > j || j >= 2049) {
                        objCreateFailure = null;
                    } else {
                        objCreateFailure = OplusExSystemServiceRestore.parseMarkerJson(FilesKt.readText(file, Charsets.UTF_8));
                    }
                } else {
                    objCreateFailure = null;
                }
            }
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        return (OplusExSystemServiceRestore.MarkerRecord) (objCreateFailure instanceof Result.Failure ? null : objCreateFailure);
    }

    private static final RegularFileStat readExSystemServiceMarker$lambda$62(ShellBridge shellBridge, String str) {
        Object objCreateFailure;
        str.getClass();
        try {
            StructStat structStatLstat = Os.lstat(str);
            objCreateFailure = !OsConstants.S_ISREG(structStatLstat.st_mode) ? null : new RegularFileStat(structStatLstat.st_uid, structStatLstat.st_nlink, structStatLstat.st_size);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        return (RegularFileStat) (objCreateFailure instanceof Result.Failure ? null : objCreateFailure);
    }

    private final void recordExSystemServiceMarker(String str, String str2) throws JSONException {
        if (Process.myUid() != 2000) {
            return;
        }
        String string = StringsKt.trim(readCurrentBootId()).toString();
        File file = new File("/data/local/tmp/.cmt-exsys-restore");
        if (Files.isSymbolicLink(file.toPath())) {
            return;
        }
        SimUpgrade simUpgrade = JobStore.Companion;
        Regex regex = OplusExSystemServiceRestore.UUID_DIR_REGEX;
        ErrorCode$EnumUnboxingLocalUtility.m(str, string, str2);
        if (!OplusExSystemServiceRestore.DISABLING_PRELOAD_HASHES.contains(str)) {
            Util$$ExternalSyntheticLambda2.m("Preload hash does not disable com.oplus.exsystemservice");
            return;
        }
        String string2 = StringsKt.trim(string).toString();
        if (!OplusExSystemServiceRestore.BOOT_ID_REGEX.matches(string2)) {
            Util$$ExternalSyntheticLambda2.m("Invalid bootId for exsystemservice marker");
            return;
        }
        String string3 = StringsKt.trim(str2).toString();
        if (string3.length() <= 0 || string3.length() > 128) {
            Util$$ExternalSyntheticLambda2.m("Invalid jobId for exsystemservice marker");
            return;
        }
        SimUpgrade.atomic(file, new JSONObject().put("schema", 1).put("preloadSha256", str).put("bootId", string2).put("jobId", string3) + "\n");
        try {
            Os.chmod(file.getPath(), 384);
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
    }

    private final void releaseAndCleanStaleRootLockAfterPurge() throws InterruptedException {
        ShellBridge shellBridge;
        PrivilegedRootTransport privilegedRootTransport = this.rootTransport;
        privilegedRootTransport.getClass();
        File file = new File((File) privilegedRootTransport.port.readyAsyncCalls, ".cmtoppo-root.lock");
        Companion companion = Companion;
        int iMyPid = Process.myPid();
        companion.getClass();
        try {
            List listListOf = UnsignedKt.listOf((Object[]) new String[]{"/system/bin/sh", "-c", Companion.buildPostPurgeRootLockCleanupScript$app(iMyPid)});
            shellBridge = this;
            try {
                exec$default(shellBridge, listListOf, 5L, null, 4, null);
            } catch (Throwable th) {
                th = th;
                ResultKt.createFailure(th);
            }
        } catch (Throwable th2) {
            th = th2;
            shellBridge = this;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() + 2000;
        while (BundleKt.lockHeld(file) && SystemClock.elapsedRealtime() < jElapsedRealtime) {
            Thread.sleep(100L);
        }
        if (shellBridge.getRootAttemptPending() || BundleKt.lockHeld(file)) {
            return;
        }
        // Keep the 0-byte lock file inode intact so concurrent flock callers serialize on the same file.
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String[] resolveFactoryIdentity$lambda$255(RomProfile romProfile, String str, int i) {
        String str2 = romProfile.deviceId;
        String strBrand = DpKt.brand(str2);
        byte[] bArr = new byte[32];
        new SecureRandom().nextBytes(bArr);
        for (String[] strArr : DpKt.candidates(str2, str)) {
            if (DpKt.request(strBrand, strArr, bArr, false, i) != null) {
                return strArr;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void restoreExSystemServiceBeforeReboot() {
        if (Process.myUid() != 2000 || getDeviceIsVivo()) {
            return;
        }
        try {
            OplusExSystemServiceRestore.MarkerRecord exSystemServiceMarker = readExSystemServiceMarker();
            Regex regex = OplusExSystemServiceRestore.UUID_DIR_REGEX;
            Boolean boolIsExSystemServiceDisabled = isExSystemServiceDisabled();
            if (exSystemServiceMarker == null || !Intrinsics.areEqual(boolIsExSystemServiceDisabled, Boolean.TRUE)) {
                return;
            }
            exec$default(this, OplusExSystemServiceRestore.ENABLE_ARGV, 10L, null, 4, null);
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
    }

    private final String retainedLeasePrefix(String str, RuntimePackage runtimePackage) {
        Regex regex = RetainedWorker.HEX_64;
        return RetainedWorker.leasePrefix(new License(RetainedWorker.read(new File(BASE, "license.wire"), 2048), RetainedWorker.read(new File(BASE, "license.sig"), 512)), str, runtimePackage);
    }

    public static /* synthetic */ String retainedLeasePrefix$default(ShellBridge shellBridge, String str, RuntimePackage runtimePackage, int i, Object obj) {
        if ((i & 2) != 0) {
            runtimePackage = null;
        }
        return shellBridge.retainedLeasePrefix(str, runtimePackage);
    }

    /* JADX WARN: Code duplicated, block: B:179:0x0473 A[Catch: all -> 0x0462, TryCatch #1 {all -> 0x0462, blocks: (B:79:0x021c, B:81:0x0224, B:86:0x0239, B:89:0x0244, B:167:0x045c, B:168:0x0461, B:175:0x0469, B:176:0x046c, B:177:0x046d, B:178:0x0472, B:179:0x0473, B:180:0x047a, B:88:0x0240, B:173:0x0467), top: B:189:0x021c, inners: #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x01af  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:75:0x0203  */
    /* JADX WARN: Code duplicated, block: B:81:0x0224 A[Catch: all -> 0x0462, TRY_LEAVE, TryCatch #1 {all -> 0x0462, blocks: (B:79:0x021c, B:81:0x0224, B:86:0x0239, B:89:0x0244, B:167:0x045c, B:168:0x0461, B:175:0x0469, B:176:0x046c, B:177:0x046d, B:178:0x0472, B:179:0x0473, B:180:0x047a, B:88:0x0240, B:173:0x0467), top: B:189:0x021c, inners: #3, #4 }] */
    private final String retainedWorkerStatus(String str) throws JSONException, IOException, ErrnoException {
        boolean z;
        String str2;
        String str3;
        String str4;
        ZipFile zipFile;
        ZipEntry entry;
        long size;
        boolean z2;
        String str5;
        String str6;
        boolean z3;
        String strExec$default;
        JSONObject jSONObjectPut;
        String str7;
        List listFilterNotNull;
        String str8;
        String str9;
        Regex regex = RetainedWorker.HEX_64;
        if (!RomProfileKt.sha256(RetainedWorker.read(new File(BASE, ErrorCode$EnumUnboxingLocalUtility.m$1(this.observerLeasePrefix, ".wire")), 2048)).equals(this.observerWireHash) || !RomProfileKt.sha256(RetainedWorker.read(new File(BASE, ErrorCode$EnumUnboxingLocalUtility.m$1(this.observerLeasePrefix, ".sig")), 512)).equals(this.observerSignatureHash) || !RomProfileKt.sha256(RetainedWorker.read(new File(CORE), 4194304)).equals(getDeployedHelperHash())) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_WORKER_DEPLOYMENT_CHANGED");
            return null;
        }
        boolean zExistingRootReady = existingRootReady();
        String str10 = "readOnly";
        String str11 = "helperSha256";
        if (!zExistingRootReady && Intrinsics.areEqual(this.observerObservedPhase, "root") && isPreAdmissionSingleFireBootLocked()) {
            String string = new JSONObject().put("state", "UNKNOWN").put("cause", "CMT_ROOT_RESTART_REQUIRED").put("detail", "Pre-admission root exited on singleFirePerBoot boot; reboot once to continue").put("observation", "retained_worker_v1").put("observedPhase", "root").put("helperSha256", getDeployedHelperHash()).put("readOnly", true).put("privileged", false).put("rootRestartRequired", true).toString();
            string.getClass();
            return string;
        }
        try {
            if (!zExistingRootReady && Intrinsics.areEqual(this.observerObservedPhase, "root") && this.observerSingleFirePerBoot && !getRootAttemptPending()) {
                z = zExistingRootReady;
                if (!BundleKt.lockHeld(new File("/data/local/tmp/.cmtoppo-root.lock"))) {
                    String currentBootId = readCurrentBootId();
                    Regex regex2 = N6RootLifecycle.NC_SOCKET_SU_REGEX;
                    File file = new File("/data/local/tmp/.cmt-n6root-carrier-boot.json");
                    String deployedRootHash = getDeployedRootHash();
                    File file2 = this.observerNativeBootFile;
                    currentBootId.getClass();
                    deployedRootHash.getClass();
                    String string2 = StringsKt.trim(currentBootId).toString();
                    if (N6RootLifecycle.BOOT_ID_REGEX.matches(string2) && N6RootLifecycle.N6CN_SHA256_REGEX.matches(deployedRootHash)) {
                        N6RootLifecycle.CarrierBootRecord carrierBootRecord = N6RootLifecycle.readCarrierBootRecord(file);
                        str7 = "privileged";
                        if (carrierBootRecord == null || !Intrinsics.areEqual(carrierBootRecord.bootId, string2)) {
                            if (file2 != null) {
                                File parentFile = file2.getParentFile();
                                listFilterNotNull = ArraysKt.filterNotNull(new File[]{file2, parentFile != null ? new File(parentFile, "cmt_boot_id") : null});
                            } else {
                                str11 = "helperSha256";
                                listFilterNotNull = null;
                            }
                            if (listFilterNotNull == null) {
                                listFilterNotNull = EmptyList.INSTANCE;
                            }
                            Iterator it = listFilterNotNull.iterator();
                            str8 = null;
                            while (true) {
                                if (!it.hasNext()) {
                                    if (carrierBootRecord == null) {
                                        str9 = null;
                                    } else {
                                        if (!Intrinsics.areEqual(carrierBootRecord.payloadHash, deployedRootHash) || Intrinsics.areEqual(carrierBootRecord.bootId, string2)) {
                                            carrierBootRecord = null;
                                        }
                                        if (carrierBootRecord != null) {
                                            str9 = carrierBootRecord.bootId;
                                        } else {
                                            str9 = null;
                                        }
                                    }
                                    if (str9 == null) {
                                        break;
                                    }
                                    str8 = str9;
                                    break;
                                }
                                String nativeCarrierBootId = N6RootLifecycle.readNativeCarrierBootId((File) it.next());
                                if (nativeCarrierBootId != null) {
                                    if (!nativeCarrierBootId.equals(string2)) {
                                        if (str8 == null) {
                                            str8 = nativeCarrierBootId;
                                        }
                                    }
                                }
                            }
                            if (str8 != null) {
                                String string3 = ErrorCode$EnumUnboxingLocalUtility.m724m("state", "IDLE").put("pid", this.observerPid).put("processState", "?").put("observation", "retained_worker_v1").put("observedPhase", "root").put(str11, getDeployedHelperHash()).put(str10, true).put(str7, false).put("preAdmissionRebooted", true).put("priorBootId", str8).put("currentBootId", currentBootId).toString();
                                string3.getClass();
                                return string3;
                            }
                            str2 = str7;
                            str3 = str10;
                            str4 = str11;
                        }
                        str8 = null;
                        if (str8 != null) {
                            String string4 = ErrorCode$EnumUnboxingLocalUtility.m724m("state", "IDLE").put("pid", this.observerPid).put("processState", "?").put("observation", "retained_worker_v1").put("observedPhase", "root").put(str11, getDeployedHelperHash()).put(str10, true).put(str7, false).put("preAdmissionRebooted", true).put("priorBootId", str8).put("currentBootId", currentBootId).toString();
                            string4.getClass();
                            return string4;
                        }
                        str2 = str7;
                        str3 = str10;
                        str4 = str11;
                    } else {
                        str7 = "privileged";
                    }
                    str10 = "readOnly";
                    str11 = "helperSha256";
                    str8 = null;
                    if (str8 != null) {
                        String string5 = ErrorCode$EnumUnboxingLocalUtility.m724m("state", "IDLE").put("pid", this.observerPid).put("processState", "?").put("observation", "retained_worker_v1").put("observedPhase", "root").put(str11, getDeployedHelperHash()).put(str10, true).put(str7, false).put("preAdmissionRebooted", true).put("priorBootId", str8).put("currentBootId", currentBootId).toString();
                        string5.getClass();
                        return string5;
                    }
                    str2 = str7;
                    str3 = str10;
                    str4 = str11;
                }
                zipFile = new ZipFile(this.apk);
                entry = zipFile.getEntry("assets/diagnostics/worker-observer");
                if (entry != null) {
                    throw new IllegalStateException("Required value was null.");
                }
                size = entry.getSize();
                if (1 <= size || size >= 65537) {
                    throw new IllegalStateException("Check failed.");
                }
                InputStream inputStream = zipFile.getInputStream(entry);
                try {
                    byte[] nBytes = inputStream.readNBytes(65537);
                    inputStream.close();
                    if (nBytes.length > 65536) {
                        throw new IllegalStateException("Check failed.");
                    }
                    zipFile.close();
                    String strSha256 = RomProfileKt.sha256(nBytes);
                    File file3 = new File("/data/local/tmp/cmtoppo-observers");
                    if (Files.isSymbolicLink(file3.toPath())) {
                        Util$$ExternalSyntheticLambda2.m$1("Check failed.");
                        return null;
                    }
                    if (!file3.exists() && !file3.mkdir()) {
                        Util$$ExternalSyntheticLambda2.m$1("Check failed.");
                        return null;
                    }
                    StructStat structStatLstat = Os.lstat(file3.getPath());
                    if (!OsConstants.S_ISDIR(structStatLstat.st_mode) || structStatLstat.st_uid != Process.myUid()) {
                        Util$$ExternalSyntheticLambda2.m$1("Check failed.");
                        return null;
                    }
                    File file4 = new File(file3, strSha256);
                    if (Files.isSymbolicLink(file4.toPath())) {
                        Util$$ExternalSyntheticLambda2.m$1("Check failed.");
                        return null;
                    }
                    if (file4.exists()) {
                        z2 = true;
                    } else {
                        File file5 = Files.createTempFile(file3.toPath(), "reader-", ".tmp", new FileAttribute[0]).toFile();
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(file5);
                            try {
                                fileOutputStream.write(nBytes);
                                fileOutputStream.getFD().sync();
                                fileOutputStream.close();
                                z2 = true;
                                if (!file5.setExecutable(true, true)) {
                                    throw new IllegalStateException("Check failed.");
                                }
                                Files.move(file5.toPath(), file4.toPath(), StandardCopyOption.ATOMIC_MOVE);
                                file5.delete();
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    ResultKt.closeFinally(fileOutputStream, th);
                                    throw th2;
                                }
                            }
                        } catch (Throwable th3) {
                            file5.delete();
                            throw th3;
                        }
                    }
                    if (!RomProfileKt.sha256(RetainedWorker.read(file4, 65536)).equals(strSha256) || !file4.canExecute()) {
                        Util$$ExternalSyntheticLambda2.m$1("Check failed.");
                        return null;
                    }
                    List listListOf = UnsignedKt.listOf((Object[]) new String[]{file4.getPath(), str, String.valueOf(this.ownerUid), String.valueOf(this.observerPid)});
                    if (z) {
                        strExec$default = root(CollectionsKt.joinToString$default(listListOf, " ", null, null, new ServiceClient$post$1(1, Companion, Companion.class, "quote", "quote(Ljava/lang/String;)Ljava/lang/String;", 0, (byte) 19), 30), 10L);
                        str6 = "state";
                        str5 = "processState";
                        z3 = z2;
                    } else {
                        str5 = "processState";
                        str6 = "state";
                        z3 = z2;
                        strExec$default = exec$default(this, listListOf, 10L, null, 4, null);
                    }
                    String string6 = StringsKt.trim(strExec$default).toString();
                    int i = this.observerPid;
                    String deployedHelperHash = getDeployedHelperHash();
                    string6.getClass();
                    deployedHelperHash.getClass();
                    JSONObject jSONObject = new JSONObject(string6);
                    if (ArraysKt.toSet(new String[]{"IDLE", "RUNNING_THIS_JOB", "RUNNING_OTHER_JOB", "UNKNOWN"}).contains(jSONObject.getString(str6)) && jSONObject.getInt("pid") == i) {
                        String string7 = jSONObject.getString(str5);
                        if (ErrorCode$EnumUnboxingLocalUtility.m$1(string7, "[A-Za-z?]", string7)) {
                            if (!z) {
                                jSONObject.put("shellObservedState", jSONObject.getString(str6)).put(str6, "UNKNOWN").put("cause", "CMT_WORKER_EXISTING_ACCESS_UNAVAILABLE");
                            }
                            boolean z4 = z;
                            JSONObject jSONObjectPut2 = jSONObject.put("observation", "retained_worker_v1").put(str4, deployedHelperHash).put(str3, z3).put(str2, z4);
                            jSONObjectPut2.getClass();
                            if (this.observerObservedPhase.length() > 0) {
                                jSONObjectPut2.put("observedPhase", this.observerObservedPhase);
                            }
                            if (!z4) {
                                try {
                                    StructStat structStatLstat2 = Os.lstat(SU);
                                    jSONObjectPut = new JSONObject().put("mode", structStatLstat2.st_mode).put("uid", structStatLstat2.st_uid).put("bytes", structStatLstat2.st_size);
                                } catch (ErrnoException e) {
                                    jSONObjectPut = new JSONObject().put("errno", e.errno);
                                }
                                jSONObjectPut2.put("rootClient", jSONObjectPut);
                            }
                            String string8 = jSONObjectPut2.toString();
                            string8.getClass();
                            return string8;
                        }
                    }
                    Util$$ExternalSyntheticLambda2.m$1("CMT_WORKER_OBSERVATION_INVALID");
                    return null;
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        ResultKt.closeFinally(inputStream, th4);
                        throw th5;
                    }
                }
            }
            z = zExistingRootReady;
            entry = zipFile.getEntry("assets/diagnostics/worker-observer");
            if (entry != null) {
                throw new IllegalStateException("Required value was null.");
            }
            size = entry.getSize();
            if (1 <= size) {
            }
            throw new IllegalStateException("Check failed.");
        } catch (Throwable th6) {
            try {
                throw th6;
            } catch (Throwable th7) {
                ResultKt.closeFinally(zipFile, th6);
                throw th7;
            }
        }
        str2 = "privileged";
        str3 = "readOnly";
        str4 = "helperSha256";
        zipFile = new ZipFile(this.apk);
    }

    private final String root(String str, long j) {
        return PrivilegedRootTransport.execute$default(this.rootTransport, str, j);
    }

    public static /* synthetic */ String root$default(ShellBridge shellBridge, String str, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 60;
        }
        return shellBridge.root(str, j);
    }

    private static final boolean rootOnce$lambda$70(String str, ShellBridge shellBridge) {
        HistoricalSessionPolicy historicalSessionPolicy = HistoricalSessionPolicy.INSTANCE;
        String name = new File(str).getName();
        name.getClass();
        return HistoricalSessionPolicy.requiresExistingRootForSession(shellBridge.deployedRuntimeProfile(), name);
    }

    private final JSONObject runPrebootDisplaySync(String str, RomProfile romProfile, File file, String str2) throws JSONException {
        LinesIterator linesIterator;
        Companion companion = Companion;
        companion.getClass();
        List list = PrivilegedRootTransport.TCP_CLIENTS;
        String string = StringsKt.trim(root("cat ".concat(Trace.quote(str + "/session.sha")), 15L)).toString();
        if (!ErrorCode$EnumUnboxingLocalUtility.m727m("[a-f0-9]{64}", string, string)) {
            Util$$ExternalSyntheticLambda2.m$1("Check failed.");
            return null;
        }
        String string2 = StringsKt.trim(root("sed -n '3p' ".concat(Trace.quote(str + "/session.plan")), 15L)).toString();
        if (string2.length() <= 0 || string2.length() >= 512 || StringsKt.contains$default((CharSequence) string2, '\n')) {
            Util$$ExternalSyntheticLambda2.m$1("Check failed.");
            return null;
        }
        Iterator it = StringsKt.lineSequence(root(keepFinishLog(CollectionsKt.joinToString$default(UnsignedKt.listOf((Object[]) new String[]{file.getPath(), str, romProfile.hash, str2, "-", "display-preboot", string2, romProfile.targetVersion, string}), " ", null, null, new ServiceClient$post$1(1, companion, Companion.class, "quote", "quote(Ljava/lang/String;)Ljava/lang/String;", 0, (byte) 20), 30), str, "keep-display-preboot.log", true), 30L)).iterator();
        do {
            linesIterator = (LinesIterator) it;
            if (!linesIterator.hasNext()) {
                Util$$ExternalSyntheticLambda2.m$1("Display cache update is unconfirmed; inspect the receipt before reboot");
                return null;
            }
        } while (!Intrinsics.areEqual((String) linesIterator.next(), "CMT_KEEP_DISPLAY_VERIFIED"));
        JSONObject jSONObjectPut = new JSONObject().put("schema", 1).put("outcome", "VERIFIED").put("profileSha256", romProfile.hash).put("planSha256", string).put("sourceFingerprint", string2).put("targetVersion", romProfile.targetVersion).put("boot", str2);
        jSONObjectPut.getClass();
        return jSONObjectPut;
    }

    private static final long simUpgradeStatus$blockValue(ShellBridge shellBridge, String str, String str2) {
        String string = StringsKt.trim(exec$default(shellBridge, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/readlink", "-f", ObjectListKt$$ExternalSyntheticOutline0.m("/dev/block/by-name/", str)}), 5L, null, 4, null)).toString();
        if (ErrorCode$EnumUnboxingLocalUtility.m727m("/dev/block/[a-z]+[0-9]+", string, string)) {
            return Math.multiplyExact(Long.parseLong(StringsKt.trim(FilesKt.readText(new File(ErrorCode$EnumUnboxingLocalUtility.m("/sys/class/block/", StringsKt.substringAfterLast$default(string, '/'), "/", str2)), Charsets.UTF_8)).toString()), 512L);
        }
        Util$$ExternalSyntheticLambda2.m$1("X10 block device is unavailable");
        return 0L;
    }

    private static final CharSequence stageEvacuatedRom$lambda$406(byte b) {
        return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(b & 255)}, 1));
    }

    private final void stopEngineObserver(boolean z) {
        synchronized (this.engineObserverLock) {
            try {
                Process process = this.engineObserverProcess;
                if (process != null) {
                    process.destroyForcibly();
                }
            } catch (Throwable th) {
                ResultKt.createFailure(th);
            }
            this.engineObserverProcess = null;
            if (z) {
                this.engineLiveStatus = "";
                this.engineLiveFraction = -1.0f;
                this.engineLiveUpdatedAt = 0L;
            }
        }
    }

    public static /* synthetic */ void stopEngineObserver$default(ShellBridge shellBridge, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        shellBridge.stopEngineObserver(z);
    }

    private final JSONObject temporaryLauncher(String str) throws JSONException {
        JSONObject jSONObjectM724m = ErrorCode$EnumUnboxingLocalUtility.m724m("path", str);
        try {
            StructStat structStatLstat = Os.lstat(str);
            String str2 = "UNKNOWN";
            if (OsConstants.S_ISREG(structStatLstat.st_mode)) {
                Regex regex = N6RootLifecycle.NC_SOCKET_SU_REGEX;
                if (N6RootLifecycle.suSizeAllowed(structStatLstat.st_size)) {
                    String strSha256 = RomProfileKt.sha256(new FileInputStream(new File(str)));
                    Set set = KeepDataFinish.temporarySuHashes;
                    if (KeepDataFinish.recognizedSu(strSha256, structStatLstat.st_uid, structStatLstat.st_nlink, pinnedSessionSuHash()) || (StringsKt__StringsJVMKt.startsWith(str, "/tmp/", false) && strSha256.equals(TCP_HASH) && ArraysKt.toSet(new Integer[]{0, 2000}).contains(Integer.valueOf(structStatLstat.st_uid)) && structStatLstat.st_nlink == 1)) {
                        str2 = "KNOWN";
                    }
                    JSONObject jSONObjectPut = jSONObjectM724m.put("state", str2).put("sha256", strSha256);
                    jSONObjectPut.getClass();
                    return jSONObjectPut;
                }
            }
            JSONObject jSONObjectPut2 = jSONObjectM724m.put("state", "UNKNOWN");
            jSONObjectPut2.getClass();
            return jSONObjectPut2;
        } catch (ErrnoException e) {
            JSONObject jSONObjectPut3 = jSONObjectM724m.put("state", e.errno == OsConstants.ENOENT ? "ABSENT" : "INSPECTION_FAILED");
            jSONObjectPut3.getClass();
            return jSONObjectPut3;
        } catch (IOException unused) {
            JSONObject jSONObjectPut4 = jSONObjectM724m.put("state", "INSPECTION_FAILED");
            jSONObjectPut4.getClass();
            return jSONObjectPut4;
        }
    }

    private static final JSONObject temporaryRootStatus$record(File file, String str) {
        File file2 = new File(file, str);
        Path path = file.toPath();
        LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
        if (Files.isDirectory(path, linkOption) && Files.isRegularFile(file2.toPath(), linkOption)) {
            long length = file2.length();
            if (1 <= length && length < 8193) {
                return new JSONObject(FilesKt.readText(file2, Charsets.UTF_8));
            }
        }
        Util$$ExternalSyntheticLambda2.m$1("Check failed.");
        return null;
    }

    private final UeCatalog.KernelRoot trustedUeRoot(File file, String str, String str2) {
        Object next;
        if (str != null && !StringsKt.isBlank(str)) {
            Iterator<T> it = this.trustedKernelRoots.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                UeCatalog.KernelRoot kernelRoot = (UeCatalog.KernelRoot) next;
                if (kernelRoot.deviceId.equals(str) && kernelRoot.rootSha256.equals(str2)) {
                    break;
                }
            }
            UeCatalog.KernelRoot kernelRoot2 = (UeCatalog.KernelRoot) next;
            if (kernelRoot2 != null) {
                return kernelRoot2;
            }
            SimUpgrade simUpgrade = JobStore.Companion;
            UeCatalog.KernelRoot pinnedRoot = SimUpgrade.readPinnedRoot(file);
            if (pinnedRoot != null && pinnedRoot.deviceId.equals(str) && pinnedRoot.rootSha256.equals(str2)) {
                return pinnedRoot;
            }
        }
        return null;
    }

    private static final boolean unquiesceKeepOta$lambda$272(JSONObject jSONObject, String str) {
        return jSONObject.getInt(str) == 2;
    }

    private static final JSONObject unquiesceKeepOta$state() {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            JSONObject jSONObjectPackageStatus = OtaBlock.packageStatus();
            jSONObjectPackageStatus.getClass();
            return jSONObjectPackageStatus;
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    private final String vivoRfEnvPrefix(RomProfile romProfile) {
        Object objCreateFailure;
        Object objCreateFailure2;
        LinkedHashMap linkedHashMap;
        Iterator it;
        boolean z;
        int iIntValue;
        Object objCreateFailure3;
        Object objCreateFailure4;
        Integer num;
        String str;
        String str2;
        if (!romProfile.getVivoRfUpgrade() && !romProfile.getVivoSm31Stage2()) {
            return "";
        }
        ArrayList arrayList = new ArrayList(3);
        try {
            try {
                objCreateFailure = exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/sh", "-c", "dumpsys isub 2>/dev/null | grep -E 'id=|subId=|simSlotIndex=' | head -n 16"}), 4L, null, 4, null);
                while (true) {
                    LinesIterator linesIterator = (LinesIterator) it;
                    z = false;
                    if (!linesIterator.hasNext()) {
                        break;
                    }
                    String str3 = (String) linesIterator.next();
                    Pattern patternCompile = Pattern.compile("\\b(?:subId|id)\\s*=\\s*(\\d+)");
                    patternCompile.getClass();
                    str3.getClass();
                    Matcher matcher = patternCompile.matcher(str3);
                    matcher.getClass();
                    MatcherMatchResult matcherMatchResultFindNext = ResultKt.findNext(matcher, 0, str3);
                    Integer intOrNull = (matcherMatchResultFindNext == null || (str2 = (String) ((ReversedListReadOnly) matcherMatchResultFindNext.getGroupValues()).get(1)) == null) ? null : StringsKt__StringsJVMKt.toIntOrNull(str2);
                    Pattern patternCompile2 = Pattern.compile("\\bsimSlotIndex\\s*=\\s*([01])\\b");
                    patternCompile2.getClass();
                    Matcher matcher2 = patternCompile2.matcher(str3);
                    matcher2.getClass();
                    MatcherMatchResult matcherMatchResultFindNext2 = ResultKt.findNext(matcher2, 0, str3);
                    Integer intOrNull2 = (matcherMatchResultFindNext2 == null || (str = (String) ((ReversedListReadOnly) matcherMatchResultFindNext2.getGroupValues()).get(1)) == null) ? null : StringsKt__StringsJVMKt.toIntOrNull(str);
                    if (intOrNull != null && intOrNull.intValue() > 0 && intOrNull2 != null) {
                        linkedHashMap.put(intOrNull, Integer.valueOf(intOrNull2.intValue() + 1));
                    }
                }
            } catch (Throwable th) {
                objCreateFailure = ResultKt.createFailure(th);
            }
            objCreateFailure2 = StringsKt.trim(exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/settings", "get", "global", "multi_sim_data_call"}), 3L, null, 4, null)).toString();
        } catch (Throwable th2) {
            objCreateFailure2 = ResultKt.createFailure(th2);
        }
        boolean z2 = objCreateFailure instanceof Result.Failure;
        Object obj = objCreateFailure;
        if (z2) {
            obj = "";
        }
        String str4 = (String) obj;
        boolean z3 = objCreateFailure2 instanceof Result.Failure;
        Object obj2 = objCreateFailure2;
        if (z3) {
            obj2 = "";
        }
        Integer intOrNull3 = StringsKt__StringsJVMKt.toIntOrNull((String) obj2);
        Integer num2 = null;
        if (intOrNull3 == null || intOrNull3.intValue() <= 0) {
            intOrNull3 = null;
        }
        linkedHashMap = new LinkedHashMap();
        it = StringsKt.lineSequence(str4).iterator();
        if (!linkedHashMap.isEmpty()) {
            Set setEntrySet = linkedHashMap.entrySet();
            setEntrySet.getClass();
            String strJoinToString$default = CollectionsKt.joinToString$default(setEntrySet, ",", null, null, new RootLog$$ExternalSyntheticLambda0((byte) 10), 30);
            Companion.getClass();
            List list = PrivilegedRootTransport.TCP_CLIENTS;
            arrayList.add("CMT_VIVO_RF_SUB_SLOT_MAP=".concat(Trace.quote(strJoinToString$default)));
        }
        if (intOrNull3 != null && (num = (Integer) linkedHashMap.get(Integer.valueOf(intOrNull3.intValue()))) != null) {
            num2 = num;
        } else if (intOrNull3 != null && 1 <= (iIntValue = intOrNull3.intValue()) && iIntValue < 3) {
            num2 = intOrNull3;
        }
        if (num2 != null && new IntRange(1, 2, 1).contains(num2.intValue())) {
            arrayList.add("CMT_VIVO_RF_DATA_SLOT=" + num2);
        }
        try {
            try {
                objCreateFailure4 = StringsKt.trim(FilesKt.readText(new File("/sys/class/net/wlan0/operstate"), Charsets.UTF_8)).toString();
            } catch (Throwable th3) {
                objCreateFailure4 = ResultKt.createFailure(th3);
            }
            boolean z4 = objCreateFailure4 instanceof Result.Failure;
            Object obj3 = objCreateFailure4;
            if (z4) {
                obj3 = "";
            }
            if (!StringsKt__StringsJVMKt.equals((String) obj3, "up")) {
                Iterator it2 = StringsKt.lineSequence(exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/sh", "-c", "getprop service.adb.tcp.port; getprop init.svc.adbd_wifi"}), 3L, null, 4, null)).iterator();
                while (true) {
                    LinesIterator linesIterator2 = (LinesIterator) it2;
                    if (!linesIterator2.hasNext()) {
                        break;
                    }
                    String string = StringsKt.trim((String) linesIterator2.next()).toString();
                    if (!Intrinsics.areEqual(string, "running")) {
                        Integer intOrNull4 = StringsKt__StringsJVMKt.toIntOrNull(string);
                        if ((intOrNull4 != null ? intOrNull4.intValue() : 0) > 0) {
                        }
                    }
                    z = true;
                    break;
                }
            }
            z = true;
            break;
            objCreateFailure3 = Boolean.valueOf(z);
        } catch (Throwable th4) {
            objCreateFailure3 = ResultKt.createFailure(th4);
        }
        Boolean bool = Boolean.FALSE;
        boolean z5 = objCreateFailure3 instanceof Result.Failure;
        Object obj4 = objCreateFailure3;
        if (z5) {
            obj4 = bool;
        }
        arrayList.add("CMT_VIVO_RF_WIFI_UP=" + (((Boolean) obj4).booleanValue() ? 1 : 0));
        return arrayList.isEmpty() ? "" : CollectionsKt.joinToString$default(arrayList, " ", null, null, null, 62).concat(" ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence vivoRfEnvPrefix$lambda$111(Map.Entry entry) {
        entry.getClass();
        return entry.getKey() + ":" + entry.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0045  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d9  */
    private final <T> T withFactoryKeyMintRetry(Function1 function1) {
        Throwable[] suppressed;
        String str;
        String str2;
        int i;
        Object objCreateFailure;
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        int i2 = 0;
        int i3 = 0;
        int i4 = 1;
        while (true) {
            try {
                try {
                    T t = (T) function1.invoke(Integer.valueOf(i4));
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                    return t;
                } catch (FactoryIdentity$GenerationFailure e) {
                    Regex regex = KeyGenerationFailure.internalCodeSuffix;
                    KeyGenerationFailure keyGenerationFailureFrom = PayloadDelivery.from(e);
                    i3++;
                    Long lRetryDelayMillis = keyGenerationFailureFrom.retryDelayMillis(i3);
                    if (i4 == 1) {
                        Throwable[] suppressed2 = e.getSuppressed();
                        suppressed2.getClass();
                        if (suppressed2.length == 0) {
                            Integer num = keyGenerationFailureFrom.publicCode;
                            if (num != null && num.intValue() == 16) {
                                i = 1;
                            } else if (keyGenerationFailureFrom.keyMintNotProvisioned) {
                                i = 1;
                            } else {
                                i = i2;
                            }
                            if (i != 0) {
                                try {
                                    objCreateFailure = Boolean.valueOf(Intrinsics.areEqual(Class.forName("android.content.pm.IPackageManager").getMethod("hasSystemFeature", String.class, Integer.TYPE).invoke(Class.forName("android.app.AppGlobals").getMethod("getPackageManager", null).invoke(null, null), "android.hardware.strongbox_keystore", Integer.valueOf(i2)), Boolean.TRUE));
                                } catch (Throwable th) {
                                    objCreateFailure = ResultKt.createFailure(th);
                                }
                                Object obj = Boolean.FALSE;
                                if (objCreateFailure instanceof Result.Failure) {
                                    objCreateFailure = obj;
                                }
                                if (((Boolean) objCreateFailure).booleanValue()) {
                                    i4 = 2;
                                }
                            }
                        }
                    }
                    if (lRetryDelayMillis == null) {
                        break;
                    }
                    Throwable[] suppressed3 = e.getSuppressed();
                    suppressed3.getClass();
                    if (suppressed3.length != 0) {
                        break;
                    }
                    Thread.sleep(lRetryDelayMillis.longValue());
                    Integer num2 = keyGenerationFailureFrom.retryPolicy;
                    if (num2 != null) {
                        suppressed = e.getSuppressed();
                        suppressed.getClass();
                        if (suppressed.length == 0) {
                            str = "";
                        } else {
                            str = " cleanup=unconfirmed";
                        }
                        if (i4 == 2) {
                            str2 = "StrongBox";
                        } else {
                            str2 = "TEE";
                        }
                        throw new IllegalStateException(str + ": attempts=" + i3 + " backend=" + str2 + str + " " + keyGenerationFailureFrom.getMessage(), e);
                    }
                    suppressed = e.getSuppressed();
                    suppressed.getClass();
                    if (suppressed.length == 0) {
                        str = "";
                    } else {
                        str = " cleanup=unconfirmed";
                    }
                    if (i4 == 2) {
                        str2 = "StrongBox";
                    } else {
                        str2 = "TEE";
                    }
                    throw new IllegalStateException(str + ": attempts=" + i3 + " backend=" + str2 + str + " " + keyGenerationFailureFrom.getMessage(), e);
                }
            } catch (Throwable th2) {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
                throw th2;
            }
        }
        Integer num3 = keyGenerationFailureFrom.retryPolicy;
        String str3 = (num3 != null && num3.intValue() == 3) ? "CMT_FACTORY_IDENTITY_NETWORK" : "CMT_FACTORY_IDENTITY_UNCONFIRMED";
        suppressed = e.getSuppressed();
        suppressed.getClass();
        if (suppressed.length == 0) {
            str = "";
        } else {
            str = " cleanup=unconfirmed";
        }
        if (i4 == 2) {
            str2 = "StrongBox";
        } else {
            str2 = "TEE";
        }
        throw new IllegalStateException(str3 + ": attempts=" + i3 + " backend=" + str2 + str + " " + keyGenerationFailureFrom.getMessage(), e);
    }

    private final void writeAppOwnedJobFiles(String str, Map<String, byte[]> map, List<String> list) {
        Companion.getClass();
        String strQuote = Companion.quote(str);
        ListBuilder listBuilderCreateListBuilder = UnsignedKt.createListBuilder();
        listBuilderCreateListBuilder.add("set -eu");
        listBuilderCreateListBuilder.add("umask 077");
        listBuilderCreateListBuilder.add("test -d " + strQuote + " && test ! -L " + strQuote);
        for (String str2 : list) {
            Companion.getClass();
            List list2 = PrivilegedRootTransport.TCP_CLIENTS;
            listBuilderCreateListBuilder.add("/system/bin/rm -f -- ".concat(Trace.quote(str + "/" + str2)));
        }
        for (Map.Entry<String, byte[]> entry : map.entrySet()) {
            String key = entry.getKey();
            String strEncodeToString = Base64.getEncoder().encodeToString(entry.getValue());
            Companion.getClass();
            List list3 = PrivilegedRootTransport.TCP_CLIENTS;
            String strQuote2 = Trace.quote(str + "/" + key);
            listBuilderCreateListBuilder.add("test ! -L ".concat(strQuote2));
            String strQuote3 = Trace.quote(str + "/." + key + ".tmp.XXXXXX");
            StringBuilder sb = new StringBuilder("cmt_tmp=$(/system/bin/mktemp ");
            sb.append(strQuote3);
            sb.append(")");
            listBuilderCreateListBuilder.add(sb.toString());
            strEncodeToString.getClass();
            listBuilderCreateListBuilder.add("printf '%s' " + Trace.quote(strEncodeToString) + " | /system/bin/base64 -d > \"$cmt_tmp\"");
            int i = this.ownerUid;
            listBuilderCreateListBuilder.add("/system/bin/chown " + i + ":" + i + " \"$cmt_tmp\"");
            listBuilderCreateListBuilder.add("/system/bin/chmod 0600 \"$cmt_tmp\"");
            listBuilderCreateListBuilder.add("/system/bin/mv -f \"$cmt_tmp\" ".concat(strQuote2));
        }
        listBuilderCreateListBuilder.add("/system/bin/sync");
        root(CollectionsKt.joinToString$default(UnsignedKt.build(listBuilderCreateListBuilder), "\n", null, null, null, 62), 15L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void writeAppOwnedJobFiles$default(ShellBridge shellBridge, String str, Map map, List list, int i, Object obj) {
        if ((i & 4) != 0) {
            list = EmptyList.INSTANCE;
        }
        shellBridge.writeAppOwnedJobFiles(str, map, list);
    }

    /* JADX WARN: Code duplicated, block: B:114:0x024e  */
    private final String x10LayoutReview() {
        Object objCreateFailure;
        Throwable thM691exceptionOrNullimpl;
        Object obj;
        Object next;
        Object next2;
        String str;
        try {
            ZipFile zipFile = new ZipFile(this.apk);
            try {
                ZipEntry entry = zipFile.getEntry("assets/diagnostics/x10-layout/reader");
                if (entry == null) {
                    zipFile.close();
                    return "state=NOT_PACKAGED";
                }
                long size = entry.getSize();
                if (1 > size || size >= 262145) {
                    throw new IllegalStateException("Check failed.");
                }
                ZipEntry entry2 = zipFile.getEntry("assets/diagnostics/x10-layout/index.json");
                if (entry2 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                long size2 = entry2.getSize();
                if (1 > size2 || size2 >= 1025) {
                    throw new IllegalStateException("Check failed.");
                }
                InputStream inputStream = zipFile.getInputStream(entry2);
                inputStream.getClass();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8), 8192);
                try {
                    String text = UnsignedKt.readText(bufferedReader);
                    bufferedReader.close();
                    JSONObject jSONObject = new JSONObject(text);
                    InputStream inputStream2 = zipFile.getInputStream(entry);
                    try {
                        inputStream2.getClass();
                        byte[] bytes = UnsignedKt.readBytes(inputStream2);
                        inputStream2.close();
                        zipFile.close();
                        String string = jSONObject.getString("helperSha256");
                        String string2 = jSONObject.getString("profileSha256");
                        string2.getClass();
                        Pattern patternCompile = Pattern.compile("[a-f0-9]{64}");
                        patternCompile.getClass();
                        if (!patternCompile.matcher(string2).matches() || !RomProfileKt.sha256(bytes).equals(string)) {
                            throw new IllegalStateException("Check failed.");
                        }
                        if (!getRootAttemptPending() && existingRootReady()) {
                            File fileCreateTempFile = File.createTempFile("cmt-x10-reader-", ".bin", new File("/data/local/tmp"));
                            try {
                                fileCreateTempFile.getClass();
                                FilesKt.writeBytes(fileCreateTempFile, bytes);
                                Companion companion = Companion;
                                String path = fileCreateTempFile.getPath();
                                path.getClass();
                                companion.getClass();
                                List list = PrivilegedRootTransport.TCP_CLIENTS;
                                String strRoot = root(StringsKt__IndentKt.trimIndent("\n                set -eu\n                case \"$(/system/bin/getprop ro.boot.slot_suffix)\" in\n                    _a) slot=a ;;\n                    _b) slot=b ;;\n                    *) echo state=SLOT_UNAVAILABLE; exit 0 ;;\n                esac\n                umask 077\n                job=$(/system/bin/mktemp -d /data/local/tmp/cmtoppo-probe-x10.XXXXXXXX)\n                trap '/system/bin/rm -rf -- \"$job\"' EXIT\n                /system/bin/cp " + Trace.quote(path) + " \"$job/reader\"\n                test \"$(/system/bin/sha256sum \"$job/reader\" | /system/bin/cut -d ' ' -f 1)\" = " + Companion.quote(string) + "\n                /system/bin/chmod 500 \"$job/reader\"\n                printf '%s\\n' \"$slot\" >\"$job/source.slot\"\n                printf '%s' " + Trace.quote(string2) + " >\"$job/profile.sha\"\n                # The read-only reader uses a Wipe profile; this temporary job is never an install session.\n                printf '%s' wipe >\"$job/data.policy\"\n                if /system/bin/timeout 30 \"$job/reader\" probe \"$job\"; then\n                    echo state=PASSED\n                else\n                    if [ \"$?\" = 124 ]; then echo state=TIMEOUT; else echo state=REFUSED; fi\n                    test ! -f \"$job/worker.log\" || /system/bin/tail -c 2400 \"$job/worker.log\"\n                fi\n            "), 40L);
                                Iterator it = StringsKt.lineSequence(strRoot).iterator();
                                do {
                                    LinesIterator linesIterator = (LinesIterator) it;
                                    obj = null;
                                    if (!linesIterator.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = linesIterator.next();
                                } while (!StringsKt__StringsJVMKt.startsWith((String) next, "REFUSED/FAILED:", false));
                                String str2 = (String) next;
                                if (str2 != null && StringsKt__StringsJVMKt.startsWith(str2, "REFUSED/FAILED: X10 layout review worker busy", false)) {
                                    str = "state=WORKER_BUSY";
                                } else if (str2 == null || !StringsKt__StringsJVMKt.startsWith(str2, "REFUSED/FAILED: X10 layout review lock unavailable", false)) {
                                    Iterator it2 = StringsKt.lineSequence(strRoot).iterator();
                                    do {
                                        LinesIterator linesIterator2 = (LinesIterator) it2;
                                        if (!linesIterator2.hasNext()) {
                                            next2 = null;
                                            break;
                                        }
                                        next2 = linesIterator2.next();
                                    } while (!StringsKt__StringsJVMKt.startsWith((String) next2, "state=", false));
                                    str = (String) next2;
                                    if (str == null) {
                                        str = "state=UNOBSERVED";
                                    }
                                } else {
                                    str = "state=LOCK_UNAVAILABLE";
                                }
                                Iterator it3 = StringsKt.lineSequence(strRoot).iterator();
                                while (true) {
                                    LinesIterator linesIterator3 = (LinesIterator) it3;
                                    if (!linesIterator3.hasNext()) {
                                        break;
                                    }
                                    Object next3 = linesIterator3.next();
                                    if (StringsKt__StringsJVMKt.startsWith((String) next3, "CMT_X10_LAYOUT_REVIEW ", false)) {
                                        obj = next3;
                                        break;
                                    }
                                }
                                String strJoinToString$default = (String) obj;
                                if (str.equals("state=PASSED") && strJoinToString$default == null) {
                                    throw new IllegalStateException("X10 layout evidence missing");
                                }
                                if (strJoinToString$default == null) {
                                    strJoinToString$default = CollectionsKt.joinToString$default(ArraysKt.filterNotNull(new String[]{str2, StringsKt.takeLast(2700, strRoot)}), "\n", null, null, null, 62);
                                }
                                List list2 = ErrorReport.files;
                                String strReplace = ErrorReport.redact$app(strJoinToString$default).replace('\n', ' ');
                                strReplace.getClass();
                                objCreateFailure = str + " helperSha256=" + string + " profileSha256=" + string2 + " " + StringsKt.trim(strReplace).toString();
                                fileCreateTempFile.delete();
                                thM691exceptionOrNullimpl = Result.m691exceptionOrNullimpl(objCreateFailure);
                                if (thM691exceptionOrNullimpl != null) {
                                    objCreateFailure = "state=UNOBSERVED errorClass=".concat(thM691exceptionOrNullimpl.getClass().getSimpleName());
                                }
                                return (String) objCreateFailure;
                            } catch (Throwable th) {
                                fileCreateTempFile.delete();
                                throw th;
                            }
                        }
                        return "state=ROOT_UNAVAILABLE";
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            ResultKt.closeFinally(inputStream2, th2);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        ResultKt.closeFinally(bufferedReader, th4);
                        throw th5;
                    }
                }
                thM691exceptionOrNullimpl = Result.m691exceptionOrNullimpl(objCreateFailure);
                if (thM691exceptionOrNullimpl != null) {
                    objCreateFailure = "state=UNOBSERVED errorClass=".concat(thM691exceptionOrNullimpl.getClass().getSimpleName());
                }
                return (String) objCreateFailure;
            } catch (Throwable th6) {
                try {
                    throw th6;
                } catch (Throwable th7) {
                    ResultKt.closeFinally(zipFile, th6);
                    throw th7;
                }
            }
        } catch (Throwable th8) {
            objCreateFailure = ResultKt.createFailure(th8);
        }
        objCreateFailure = ResultKt.createFailure(th8);
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public String cancelEngine(String str) throws JSONException {
        str.getClass();
        stopEngineObserver$default(this, false, 1, null);
        String strJob = job(str);
        if (!Intrinsics.areEqual(strJob, getDeployedJob()) || !Intrinsics.areEqual(getDeployedPhase(), "engine-cancel") || !deployedRuntimeProfile().getOemEngine()) {
            Util$$ExternalSyntheticLambda2.m$1("Check failed.");
            return null;
        }
        SimUpgrade simUpgrade = WorkerObservation.Companion;
        String strWorkerStatus = workerStatus(strJob);
        simUpgrade.getClass();
        SimUpgrade.parse(strWorkerStatus).requireIdle();
        Companion.getClass();
        strJob.getClass();
        List list = PrivilegedRootTransport.TCP_CLIENTS;
        String strPrepareWorkerLogPrefix = Trace.prepareWorkerLogPrefix(strJob);
        String strQuote = Trace.quote(CORE);
        String strQuote2 = Trace.quote(strJob);
        String strQuote3 = Trace.quote(strJob.concat("/worker.log"));
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m(strPrepareWorkerLogPrefix, " && ", strQuote, " engine-cancel ", strQuote2);
        sbM3m.append(" >> ");
        sbM3m.append(strQuote3);
        sbM3m.append(" 2>&1");
        return root(sbM3m.toString(), 3600L);
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized String changePhotosAiLabel(boolean z) {
        String strQuote;
        try {
            if (getRootAttemptPending()) {
                throw new IllegalStateException("CMT_ROOT_RESTART_REQUIRED");
            }
            JSONObject jSONObject = new JSONObject(photosAiLabelStatus());
            boolean zOptBoolean = true;
            if (z ? !jSONObject.optBoolean("installed") : jSONObject.optBoolean("applied")) {
                String string = jSONObject.toString();
                string.getClass();
                return string;
            }
            if (!z && !jSONObject.optBoolean("supported")) {
                throw new IllegalStateException("CMT_PHOTOS_UNSUPPORTED");
            }
            if (!jSONObject.optBoolean("rootReady")) {
                throw new IllegalStateException("CMT_PHOTOS_ROOT_REQUIRED");
            }
            File file = Files.createTempDirectory(Path.of("/data/local/tmp", new String[0]), "cmt-photos-ai-", new FileAttribute[0]).toFile();
            File file2 = new File(file, "run.sh");
            try {
                Os.chmod(file.getPath(), 448);
                List<String> listListOf = UnsignedKt.listOf((Object[]) new String[]{"ANDROID_DATA", "ANDROID_ROOT", "ANDROID_ART_ROOT", "ANDROID_I18N_ROOT", "ANDROID_TZDATA_ROOT", "ANDROID_RUNTIME_ROOT", "BOOTCLASSPATH", "DEX2OATBOOTCLASSPATH", "SYSTEMSERVERCLASSPATH"});
                ArrayList arrayList = new ArrayList();
                for (String str : listListOf) {
                    String str2 = System.getenv(str);
                    if (str2 != null) {
                        String str3 = str + "=" + str2;
                        Companion.getClass();
                        List list = PrivilegedRootTransport.TCP_CLIENTS;
                        strQuote = Trace.quote(str3);
                    } else {
                        strQuote = null;
                    }
                    if (strQuote != null) {
                        arrayList.add(strQuote);
                    }
                }
                String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, " ", null, null, null, 62);
                List list2 = AppSelinuxHealScript.CRITICAL_PACKAGES;
                String strBuildRootInvocationCommand$default = AppSelinuxHealScript.buildRootInvocationCommand$default(true);
                SimUpgrade simUpgrade = JobStore.Companion;
                Companion companion = Companion;
                String str4 = this.apk;
                companion.getClass();
                SimUpgrade.atomic(file2, "set -eu\numask 077\ntest ! -L /data/local/tmp/.cmtoppo.lock\nif test -e /data/local/tmp/.cmtoppo.lock; then\n  test -f /data/local/tmp/.cmtoppo.lock\n  test \"$(stat -c '%h' /data/local/tmp/.cmtoppo.lock)\" = 1\nfi\nexec 8>>/data/local/tmp/.cmtoppo.lock\n/system/bin/flock -n 0 <&8 || { printf 'CMT_PHOTOS_WORKER_ACTIVE\\n'; exit 1; }\n/system/bin/runcon u:r:shell:s0 /system/bin/env " + strJoinToString$default + " CLASSPATH=" + Companion.quote(str4) + " /system/bin/app_process /system/bin " + PhotosAiLabel.class.getName() + " " + (z ? "remove" : "apply") + "\n" + strBuildRootInvocationCommand$default + "\n/system/bin/sync\n");
                String strSha256 = RomProfileKt.sha256(new FileInputStream(file2));
                String path = file2.getPath();
                path.getClass();
                List list3 = PrivilegedRootTransport.TCP_CLIENTS;
                String strQuote2 = Trace.quote(path);
                String path2 = file2.getPath();
                path2.getClass();
                String strQuote3 = Trace.quote(path2);
                String strQuote4 = Trace.quote(strSha256);
                String path3 = file2.getPath();
                path3.getClass();
                root("test ! -L " + strQuote2 + " && test \"$(sha256sum " + strQuote3 + " | cut -d ' ' -f 1)\" = " + strQuote4 + " && /system/bin/sh " + Trace.quote(path3), 30L);
                String strPhotosAiLabelStatus = photosAiLabelStatus();
                JSONObject jSONObject2 = new JSONObject(strPhotosAiLabelStatus);
                if (!z) {
                    zOptBoolean = jSONObject2.optBoolean("applied");
                } else if (jSONObject2.optBoolean("installed")) {
                    zOptBoolean = false;
                }
                if (!zOptBoolean) {
                    throw new IllegalStateException("CMT_PHOTOS_UNCONFIRMED");
                }
                file2.delete();
                file.delete();
                return strPhotosAiLabelStatus;
            } catch (Throwable th) {
                file2.delete();
                file.delete();
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized String cleanTemporaryRoot(String str) throws Throwable {
        Object obj;
        Object obj2;
        Throwable th;
        String strDirectory;
        Exception exc;
        try {
            try {
                str.getClass();
                List list = TemporaryRootCleanup.persistentLaunchers;
                strDirectory = TemporaryRootCleanup.directory(str);
                try {
                    try {
                        if (getRootAttemptPending() || Process.myUid() != 2000) {
                            throw new IllegalStateException("ADB shell is required");
                        }
                        long jClearCallingIdentity = Binder.clearCallingIdentity();
                        try {
                            OtaBlock.requireNoPendingStagedSessions();
                            Binder.restoreCallingIdentity(jClearCallingIdentity);
                            File file = new File("/data/local/tmp/.cmt-temp-cleanup");
                            if (Files.notExists(file.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                                try {
                                    if (!file.mkdir()) {
                                        throw new IllegalStateException("Check failed.");
                                    }
                                    Os.chmod(file.getPath(), 448);
                                } catch (Exception e) {
                                    exc = e;
                                } catch (Throwable th2) {
                                    obj2 = this;
                                    th = th2;
                                    throw th;
                                }
                            }
                            StructStat structStatLstat = Os.lstat(file.getPath());
                            if (!OsConstants.S_ISDIR(structStatLstat.st_mode) || structStatLstat.st_uid != 2000 || (structStatLstat.st_mode & 511) != 448) {
                                throw new IllegalStateException("Invalid ADB cleanup directory");
                            }
                            String string = StringsKt.trim(FilesKt.readText(new File("/proc/sys/kernel/random/boot_id"), Charsets.UTF_8)).toString();
                            List<Pair> listInspectPersistentLaunchers = inspectPersistentLaunchers();
                            File file2 = new File(strDirectory);
                            if (!file2.mkdir()) {
                                throw new IllegalStateException("Operation already exists");
                            }
                            Os.chmod(file2.getPath(), 448);
                            SimUpgrade simUpgrade = JobStore.Companion;
                            SimUpgrade.atomic(new File(file2, "cleanup.sh"), TemporaryRootCleanup.script$default(str, string, listInspectPersistentLaunchers));
                            try {
                            } catch (Throwable th3) {
                                th = th3;
                                obj = this;
                                th = th;
                                obj2 = obj;
                                throw th;
                            }
                        } catch (Throwable th4) {
                            Binder.restoreCallingIdentity(jClearCallingIdentity);
                            throw th4;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        exc = e;
                    }
                } catch (Exception e3) {
                    e = e3;
                }
                exc = e;
                throw new IllegalStateException("CMT_TEMP_ROOT_NOT_SENT: " + exc.getMessage(), exc);
            } catch (Throwable th5) {
                th = th5;
                obj = str;
            }
        } catch (Throwable th6) {
            th = th6;
            obj = this;
        }
        return exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/sh", strDirectory.concat("/cleanup.sh")}), 30L, null, 4, null);
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized String cleanupSnapshot(String str) {
        String strRoot;
        CoreEvent coreEvent;
        try {
            str.getClass();
            String strJob = job(str);
            prepareRootRuntime();
            try {
                Companion.getClass();
                List list = PrivilegedRootTransport.TCP_CLIENTS;
                strRoot = root(Trace.quote(CORE) + " cleanup " + Companion.quote(strJob), REBOOT_TIMEOUT_SECONDS);
                this.rootTransport.cleanupStagedPayloadsIfIdle();
                Iterator it = StringsKt.lineSequence(strRoot).iterator();
                do {
                    LinesIterator linesIterator = (LinesIterator) it;
                    if (!linesIterator.hasNext()) {
                        throw new IllegalStateException("Helper chưa xác nhận dọn snapshot thành công; giữ nguyên máy và gửi báo cáo.");
                    }
                    coreEvent = DpKt.parse((String) linesIterator.next());
                } while (!Intrinsics.areEqual(coreEvent != null ? coreEvent.phase : null, "snapshot_cleanup_complete"));
            } catch (Throwable th) {
                this.rootTransport.cleanupStagedPayloadsIfIdle();
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return strRoot;
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized void clearEvacuatedRom(String str) {
        Object objCreateFailure;
        str.getClass();
        Pattern patternCompile = Pattern.compile("[a-f0-9]{64}");
        patternCompile.getClass();
        if (patternCompile.matcher(str).matches()) {
            try {
                objCreateFailure = ensureStagingDir("rom");
            } catch (Throwable th) {
                objCreateFailure = ResultKt.createFailure(th);
            }
            if (objCreateFailure instanceof Result.Failure) {
                objCreateFailure = null;
            }
            File file = (File) objCreateFailure;
            if (file == null) {
                return;
            }
            new File(file, str.concat(".zip")).delete();
            new File(file, str.concat(".tmp")).delete();
        }
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.lambda$collectConnectedVars$1(InitCodeVariables.java:124)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:121)
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized java.lang.String deploy(android.os.ParcelFileDescriptor r32, android.os.ParcelFileDescriptor r33, java.lang.String r34, java.lang.String r35, java.lang.String r36, java.lang.String r37, java.lang.String r38) {
        /*
            Method dump skipped, instruction units count: 1674
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.core.ShellBridge.deploy(android.os.ParcelFileDescriptor, android.os.ParcelFileDescriptor, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public void destroy() {
        stopEngineObserver$default(this, false, 1, null);
        System.exit(0);
        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public String deviceBinding() {
        ShellBridge shellBridge;
        Object objCreateFailure;
        Object objCreateFailure2;
        try {
            shellBridge = this;
            try {
                objCreateFailure = StringsKt.trim(exec$default(shellBridge, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/getprop", "ro.serialno"}), 5L, null, 4, null)).toString();
            } catch (Throwable th) {
                th = th;
                objCreateFailure = ResultKt.createFailure(th);
            }
        } catch (Throwable th2) {
            th = th2;
            shellBridge = this;
        }
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = "";
        }
        String str = (String) objCreateFailure;
        if (StringsKt.isBlank(str) || str.equals("unknown")) {
            try {
                objCreateFailure2 = StringsKt.trim(exec$default(shellBridge, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/getprop", "ro.boot.serialno"}), 5L, null, 4, null)).toString();
            } catch (Throwable th3) {
                objCreateFailure2 = ResultKt.createFailure(th3);
            }
            str = (String) (objCreateFailure2 instanceof Result.Failure ? "" : objCreateFailure2);
        }
        if (StringsKt.isBlank(str) || str.equals("unknown")) {
            Util$$ExternalSyntheticLambda2.m((Object) ObjectListKt$$ExternalSyntheticOutline0.m(Process.myUid(), "CMT_DEVICE_ID_UNREADABLE: uid="));
            return null;
        }
        byte[] bytes = "CMTOppo|".concat(str).getBytes(Charsets.UTF_8);
        bytes.getClass();
        return RomProfileKt.sha256(bytes);
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized String diagnosticSnapshot(String str, String str2, String str3) {
        String str4;
        try {
            str.getClass();
            str2.getClass();
            str3.getClass();
            String strJob = job(str);
            if (!Intrinsics.areEqual(strJob, getDeployedJob()) || !Intrinsics.areEqual(getDeployedPhase(), "root") || getRootAttemptPending()) {
                throw new IllegalStateException("Check failed.");
            }
            SimUpgrade simUpgrade = WorkerObservation.Companion;
            String strWorkerStatus = workerStatus(strJob);
            simUpgrade.getClass();
            if (!SimUpgrade.parse(strWorkerStatus).getAllowsPreparation() || !existingRootReady()) {
                throw new IllegalStateException("CMT_DIAGNOSTIC_ACCESS_UNAVAILABLE");
            }
            Regex regex = RuntimePackage.RELEASE_LABEL;
            byte[] bArrDecode = Base64.getDecoder().decode(BuildConfig.RUNTIME_PUBLIC_KEY);
            bArrDecode.getClass();
            byte[] bArrDecode2 = Base64.getDecoder().decode(BuildConfig.LICENSE_PUBLIC_KEY);
            bArrDecode2.getClass();
            RuntimePackage runtimePackageVerify = Trace.verify(str2, bArrDecode, bArrDecode2);
            RuntimePackage runtimePackage = this.trustedRuntime;
            if (runtimePackage == null) {
                throw new IllegalStateException("Required value was null.");
            }
            if (!runtimePackageVerify.enabled || !Intrinsics.areEqual(runtimePackageVerify.getProfile().hash, getDeployedProfile()) || runtimePackageVerify.revision < runtimePackage.revision) {
                throw new IllegalStateException("Check failed.");
            }
            List<String> listListOf = UnsignedKt.listOf((Object[]) new String[]{"profile.json", "assets.json", "bundle.json", "snapshot.pb"});
            if (!listListOf.isEmpty()) {
                for (String str5 : listListOf) {
                    if (!Arrays.equals(runtimePackageVerify.asset(str5), runtimePackage.asset(str5))) {
                        throw new IllegalStateException("CMT_DIAGNOSTIC_RUNTIME_CHANGED");
                    }
                }
            }
            if (Intrinsics.areEqual(runtimePackageVerify.archive, runtimePackage.archive) && Intrinsics.areEqual(runtimePackageVerify.rootKind, runtimePackage.rootKind) && runtimePackageVerify.rootNeedsMemfd == runtimePackage.rootNeedsMemfd) {
                Pattern patternCompile = Pattern.compile("[a-f0-9]{64}");
                patternCompile.getClass();
                if (!patternCompile.matcher(str3).matches()) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                EmojiProcessor emojiProcessor = runtimePackageVerify.diagnosticHelper;
                if (emojiProcessor == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                File file = new File("/data/local/tmp/cmtoppo-diagnostics");
                if (!file.exists() && !file.mkdir()) {
                    throw new IllegalStateException("Check failed.");
                }
                StructStat structStatLstat = Os.lstat(file.getPath());
                if (!OsConstants.S_ISDIR(structStatLstat.st_mode) || structStatLstat.st_uid != Process.myUid()) {
                    throw new IllegalStateException("Check failed.");
                }
                Os.chmod(file.getPath(), 448);
                File file2 = new File(file, ((String) emojiProcessor.mMetadataRepo) + ".dex");
                if (!file2.exists()) {
                    if (Files.isSymbolicLink(file2.toPath())) {
                        throw new IllegalStateException("Check failed.");
                    }
                    SimUpgrade simUpgrade2 = JobStore.Companion;
                    byte[] bArr = (byte[]) emojiProcessor.mSpanFactory;
                    bArr.getClass();
                    SimUpgrade.atomic(file2, bArr);
                }
                StructStat structStatLstat2 = Os.lstat(file2.getPath());
                if (!OsConstants.S_ISREG(structStatLstat2.st_mode) || structStatLstat2.st_nlink != 1 || structStatLstat2.st_uid != Process.myUid() || structStatLstat2.st_size != ((byte[]) emojiProcessor.mSpanFactory).length || !RomProfileKt.sha256(new FileInputStream(file2)).equals((String) emojiProcessor.mMetadataRepo)) {
                    throw new IllegalStateException("CMT_DIAGNOSTIC_INVALID");
                }
                Os.chmod(file2.getPath(), PSKKeyManager.MAX_KEY_LENGTH_BYTES);
                Companion companion = Companion;
                String path = file2.getPath();
                path.getClass();
                companion.getClass();
                List list = PrivilegedRootTransport.TCP_CLIENTS;
                str4 = (String) SequencesKt.last(StringsKt.lineSequence(StringsKt.trimEnd(root(StringsKt__IndentKt.trimIndent("\n            (\n                set -eu\n                test -f /data/local/tmp/.cmtoppo.lock && test ! -L /data/local/tmp/.cmtoppo.lock\n                exec 8<> /data/local/tmp/.cmtoppo.lock\n                /system/bin/flock -n 0 <&8\n                test \"$(/system/bin/sha256sum " + Trace.quote(path) + " | cut -d ' ' -f 1)\" = " + Companion.quote((String) emojiProcessor.mMetadataRepo) + "\n                CLASSPATH=" + Trace.quote(this.apk + ":" + file2.getPath()) + " /system/bin/timeout 45 /system/bin/runcon u:r:shell:s0 /system/bin/app_process /system/bin com.xuannguyen.cmtoppo.diagnostics.ReadOnlyDiagnostics " + Companion.quote(strJob) + " " + Companion.quote(getDeployedProfile()) + " " + Trace.quote(str3) + "\n            )\n        "), 60L)).toString()));
                JSONObject jSONObject = new JSONObject(str4);
                if (jSONObject.getInt("schema") == 1 && Intrinsics.areEqual(jSONObject.getString("session"), new File(strJob).getName()) && Intrinsics.areEqual(jSONObject.getString("profileSha256"), getDeployedProfile()) && Intrinsics.areEqual(jSONObject.getString("planSha256"), str3)) {
                    byte[] bytes = str4.getBytes(Charsets.UTF_8);
                    bytes.getClass();
                    if (bytes.length <= 8192) {
                    }
                }
                throw new IllegalStateException("CMT_DIAGNOSTIC_RESULT_INVALID");
            }
            throw new IllegalStateException("CMT_DIAGNOSTIC_RUNTIME_CHANGED");
        } catch (Throwable th) {
            throw th;
        }
        return str4;
    }

    /* JADX WARN: Code duplicated, block: B:131:0x030f  */
    /* JADX WARN: Code duplicated, block: B:173:0x0451  */
    /* JADX WARN: Code duplicated, block: B:25:0x0049  */
    /* JADX WARN: Code duplicated, block: B:289:0x06b5  */
    /* JADX WARN: Code duplicated, block: B:290:0x06b6 A[Catch: all -> 0x000e, TryCatch #4 {all -> 0x000e, blocks: (B:4:0x0003, B:6:0x0007, B:13:0x0017, B:15:0x001e, B:17:0x002c, B:19:0x003b, B:20:0x003f, B:26:0x004a, B:27:0x0053, B:29:0x0059, B:31:0x0068, B:32:0x006c, B:36:0x009f, B:38:0x00fe, B:40:0x0105, B:43:0x010e, B:45:0x0112, B:72:0x01a8, B:89:0x022b, B:75:0x01b0, B:78:0x01c1, B:80:0x01ce, B:88:0x01fd, B:81:0x01d3, B:84:0x01dd, B:87:0x01f7, B:71:0x01a4, B:91:0x0235, B:93:0x0239, B:108:0x02a2, B:111:0x02a7, B:113:0x02ab, B:116:0x02b5, B:118:0x02bd, B:120:0x02d1, B:121:0x02e4, B:124:0x02f2, B:126:0x0300, B:133:0x0312, B:134:0x0316, B:136:0x031d, B:139:0x0325, B:142:0x032e, B:144:0x0334, B:146:0x0340, B:148:0x034c, B:150:0x0352, B:152:0x0360, B:154:0x036f, B:157:0x03ff, B:159:0x0406, B:162:0x041e, B:164:0x0422, B:176:0x0457, B:198:0x04e6, B:211:0x0537, B:201:0x04ed, B:204:0x051b, B:206:0x0529, B:210:0x0533, B:197:0x04e2, B:212:0x0546, B:215:0x0550, B:217:0x0557, B:228:0x0595, B:229:0x0599, B:230:0x059c, B:231:0x059d, B:234:0x05a7, B:236:0x05ac, B:238:0x05b8, B:240:0x05c2, B:255:0x0610, B:256:0x0614, B:257:0x0617, B:258:0x0618, B:259:0x0627, B:261:0x062d, B:263:0x063b, B:265:0x0650, B:292:0x06d6, B:287:0x06af, B:291:0x06d4, B:290:0x06b6, B:286:0x06ab, B:293:0x06eb, B:333:0x07be, B:343:0x080d, B:345:0x0812, B:336:0x07c5, B:339:0x07d7, B:342:0x07e9, B:332:0x07ba, B:167:0x042f, B:170:0x0447, B:156:0x03f8, B:107:0x029e, B:12:0x0011, B:218:0x055b, B:227:0x0588, B:223:0x0564, B:225:0x056c, B:226:0x0574, B:48:0x011c, B:50:0x0128, B:52:0x0134, B:54:0x013a, B:56:0x0153, B:58:0x0159, B:60:0x0179, B:65:0x018c, B:66:0x0193, B:67:0x0194, B:68:0x019b, B:69:0x019c, B:70:0x01a3, B:296:0x06f3, B:298:0x06ff, B:300:0x070b, B:302:0x0711, B:304:0x0717, B:310:0x0732, B:180:0x0463, B:182:0x0475, B:184:0x047b, B:186:0x0481, B:190:0x04b4, B:193:0x04d2, B:194:0x04d9, B:195:0x04da, B:196:0x04e1, B:313:0x073b, B:316:0x0742, B:318:0x074a, B:322:0x076c, B:324:0x0774, B:329:0x078b, B:330:0x07b2, B:331:0x07b9, B:321:0x0755, B:312:0x0737, B:241:0x05c6, B:249:0x05dc, B:251:0x05ef, B:254:0x05fc), top: B:357:0x0003, inners: #0, #3, #5, #6, #7, #8 }] */
    /* JADX WARN: Code duplicated, block: B:309:0x0731  */
    /* JADX WARN: Instruction removed from duplicated block: B:290:0x06b6, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v107 */
    /* JADX WARN: Type inference failed for: r2v17, types: [kotlin.Result$Failure] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v46, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v38, types: [java.lang.Object[], java.lang.String[]] */
    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized String diagnostics() {
        RuntimePolicy runtimePolicy;
        RuntimePolicy runtimePolicy2;
        Collection collection;
        StringBuilder sb;
        int i;
        char c;
        byte b;
        ?? CreateFailure;
        String str;
        String str2;
        Object objCreateFailure;
        Object objCreateFailure2;
        Object objCreateFailure3;
        Throwable thM691exceptionOrNullimpl;
        String strCapture;
        String strTake;
        Object objCreateFailure4;
        Object objCreateFailure5;
        String strTake2;
        Object obj;
        ArrayList arrayList;
        try {
            RuntimePackage runtimePackage = this.trustedRuntime;
            if (runtimePackage == null || (runtimePolicy = runtimePackage.policy) == null) {
                runtimePolicy = new RuntimePolicy();
            }
            runtimePolicy2 = runtimePolicy;
            List list = runtimePolicy2.diagnostics;
            SupportDecision supportDecision = this.supportDecision;
            if (supportDecision != null) {
                ArrayList arrayList2 = supportDecision.checks;
                arrayList = new ArrayList();
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    if (list.contains((String) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                if (arrayList.isEmpty()) {
                    collection = null;
                }
                if (collection == null) {
                    collection = arrayList;
                    collection = list;
                }
            } else {
                collection = arrayList;
                collection = list;
            }
            collection = arrayList;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : list) {
                if (Intrinsics.areEqual((String) obj3, "engine")) {
                    arrayList3.add(obj3);
                }
            }
            List listDistinct = CollectionsKt.distinct(CollectionsKt.plus(collection, (Iterable) arrayList3));
            Pair pair = TuplesKt.to("identity", "id; getprop ro.build.fingerprint; getprop ro.build.display.id; getprop ro.boot.prjname; getprop ro.product.model; getprop ro.vivo.hardware.version; getprop ro.hardware.bbk; getprop ro.boot.oem_name; getprop ro.vivo.oem.name; getprop ro.vivo.product.version; getprop ro.boot.slot_suffix; getprop ro.boot.flash.locked; getprop ro.boot.verifiedbootstate; getprop ro.build.version.sdk; getprop ro.vivo.product.overseas; getprop vendor.mtk.md1.status; getprop gsm.version.baseband; getprop ro.boot.hardware; getprop ro.boot.ota_overlay_parts; uname -r");
            Pair pair2 = TuplesKt.to("libraries", "/system/bin/sha256sum /system/lib64/libsnapshot.so /system/lib64/libc++.so /system/lib64/libbootloader_message.so\ngetprop ro.build.version.security_patch; getprop ro.vendor.build.security_patch\ngrep -F 'moduleName=\"com.android.art\"' /apex/apex-info-list.xml 2>/dev/null || true\nfor p in /apex/com.android.art/etc/aconfig_flags.pb /apex/com.android.art/bin/dexopt_chroot_setup /system/apex/com.google.android.art_compressed.apex /system/apex/com.android.art.capex /system/apex/com.android.art.apex; do\n    if [ -f \"$p\" ]; then /system/bin/sha256sum \"$p\" 2>&1; fi\ndone\nif [ -f /apex/com.android.art/etc/aconfig_flags.pb ]; then\n    echo ART_FLAGS_GZIP_BASE64_BEGIN\n    /system/bin/gzip -c /apex/com.android.art/etc/aconfig_flags.pb | /system/bin/base64\n    echo ART_FLAGS_GZIP_BASE64_END\nfi\necho CMT_ART_FAILURE_LOG_BEGIN\n/system/bin/logcat -b main -b system -d -v threadtime -t 160 -s ArtServicePreReboot ArtService artd dex2oat dexopt_chroot_setup 2>&1 | /system/bin/tail -c 5000\necho CMT_ART_FAILURE_LOG_END");
            Pair pair3 = TuplesKt.to("partitions", "for n in modem_a modem_b bluetooth_a bluetooth_b; do ls -ld /dev/block/by-name/$n 2>&1 || true; done; for p in /sys/class/block/*; do n=$(sed -n 's/^PARTNAME=//p' $p/uevent 2>/dev/null); case $n in modem_a|modem_b|bluetooth_a|bluetooth_b) echo $p:$n; cat $p/dev $p/size;; esac; done");
            Pair pair4 = TuplesKt.to("storage", "df /data /metadata; getprop ro.crypto.state");
            Pair pair5 = TuplesKt.to("network", "getprop init.svc.adbd; getprop persist.adb.tls_server.enable; getprop service.adb.tls.port" + (this.keyFailureDiagnostic ? "; logcat -d -v brief -t 80 -s RkpdRegistrationBinder RkpdProvisioner RkpdServerInterface RemoteProvisioningService keystore2; pm list features | grep -F android.hardware.strongbox_keystore || true" : ""));
            Companion companion = Companion;
            String str3 = this.apk;
            companion.getClass();
            Map mapMapOf = MapsKt__MapsKt.mapOf(pair, pair2, pair3, pair4, pair5, TuplesKt.to("snapshot", StringsKt__IndentKt.trimIndent("\n                echo CMT_BOOT_DIAGNOSTIC_BEGIN\n                for p in ro.boot.slot_suffix ro.boot.bootreason sys.boot.reason sys.boot.reason.last ro.boot.vbmeta.device_state ro.virtual_ab.enabled ro.boot.snapshot_merge.status sys.boot_completed init.svc.update_engine; do\n                    printf '%s=' \"$p\"; /system/bin/getprop \"$p\"\n                done\n                /system/bin/timeout 3 /system/bin/sh -c '\n                    for args in \"get-current-slot\" \"get-active-boot-slot\" \"is-slot-bootable 0\" \"is-slot-bootable 1\" \"is-slot-marked-successful 0\" \"is-slot-marked-successful 1\"; do\n                        printf \"bootctl %s\\n\" \"$args\"\n                        /system/bin/bootctl $args 2>&1\n                        echo exit=$?\n                    done\n                ' || true\n                /system/bin/timeout 2 /system/bin/logcat -b all -d -v brief -t 60 -s BootReceiver update_engine snapuserd fs_mgr libfs_avb 2>&1 | /system/bin/tail -c 1500\n                echo\n                echo CMT_BOOT_DIAGNOSTIC_END\n                if [ \"$(/system/bin/getprop ro.boot.bootreason)\" = kernel_panic ]; then\n                    echo CMT_KERNEL_DIAGNOSTIC_BEGIN\n                    /system/bin/timeout 4 /system/bin/dumpsys dropbox --print SYSTEM_LAST_KMSG 2>&1 | /system/bin/tail -c 12000\n                    echo\n                    echo CMT_KERNEL_DIAGNOSTIC_END\n                fi\n                CLASSPATH=" + Companion.quote(str3) + " /system/bin/timeout 3 /system/bin/app_process /system/bin " + OtaBlock.class.getName() + " status 2>&1 || true\n            ")));
            sb = new StringBuilder();
            RuntimePackage runtimePackage2 = this.trustedRuntime;
            RomProfile profile = runtimePackage2 != null ? runtimePackage2.getProfile() : null;
            byte b2 = 1;
            if (this.x10pmLayoutFailureDiagnostic) {
                if (Intrinsics.areEqual(profile != null ? profile.hash : null, "f7a4fb7c23ca27439e676faf667896d89e37a9e405be875334179ea6be5088e0")) {
                    String str4 = "BINDING";
                    try {
                        if (!Intrinsics.areEqual(getDeployedProfile(), profile.hash) || !Intrinsics.areEqual(getDeployedPhase(), "root") || getRootAttemptPending()) {
                            throw new IllegalStateException("Check failed.");
                        }
                        SimUpgrade simUpgrade = WorkerObservation.Companion;
                        String strWorkerStatus = workerStatus(getDeployedJob());
                        simUpgrade.getClass();
                        if (!SimUpgrade.parse(strWorkerStatus).getAllowsPreparation() || !existingRootReady()) {
                            throw new IllegalStateException("Check failed.");
                        }
                        str4 = "CAPTURE";
                        String strCapture2 = ResultKt.capture(new File(BASE), new ShellBridge$$ExternalSyntheticLambda1(this, b2));
                        byte[] bytes = strCapture2.getBytes(Charsets.UTF_8);
                        bytes.getClass();
                        if (bytes.length > 26000 || !StringsKt__StringsJVMKt.endsWith(StringsKt.trimEnd(strCapture2).toString(), "CMT_X10PM_LAYOUT_END", false)) {
                            throw new IllegalStateException("Check failed.");
                        }
                        objCreateFailure5 = strCapture2;
                        Throwable thM691exceptionOrNullimpl2 = Result.m691exceptionOrNullimpl(objCreateFailure5);
                        if (thM691exceptionOrNullimpl2 == null) {
                            obj = objCreateFailure5;
                        } else {
                            Pattern patternCompile = Pattern.compile("CMT_X10PM_CAPTURE_REFUSED [^\r\n]*");
                            patternCompile.getClass();
                            String message = thM691exceptionOrNullimpl2.getMessage();
                            if (message == null) {
                                message = "";
                            }
                            Matcher matcher = patternCompile.matcher(message);
                            matcher.getClass();
                            MatcherMatchResult matcherMatchResultFindNext = ResultKt.findNext(matcher, 0, message);
                            if (matcherMatchResultFindNext != null) {
                                strTake2 = matcherMatchResultFindNext.getValue();
                            } else {
                                List list2 = ErrorReport.files;
                                String message2 = thM691exceptionOrNullimpl2.getMessage();
                                if (message2 == null) {
                                    message2 = "";
                                }
                                String str5 = (String) SequencesKt.lastOrNull(StringsKt.lineSequence(StringsKt.trimEnd(ErrorReport.redact$app(message2)).toString()));
                                if (str5 == null) {
                                    str5 = "";
                                }
                                strTake2 = StringsKt.take(240, str5);
                            }
                            obj = "CMT_X10PM_LAYOUT_UNOBSERVED stage=" + ((Object) str4) + " type=" + thM691exceptionOrNullimpl2.getClass().getSimpleName() + " " + strTake2 + "\n";
                        }
                        sb.append((String) obj);
                        sb.append('\n');
                    } catch (Throwable th) {
                        objCreateFailure5 = ResultKt.createFailure(th);
                    }
                }
            }
            if (Intrinsics.areEqual(profile != null ? profile.id : null, "v2_x10_cn116_glo103_keep")) {
                try {
                    c = ' ';
                    i = 1;
                    b = 2;
                    try {
                        List listLines = StringsKt.lines(StringsKt.trim(exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/sh", "-c", "set -eu\ntest \"$(/system/bin/getprop ro.boot.prjname)\" = 26011\nfor part in super userdata; do\n    node=$(/system/bin/readlink -f \"/dev/block/by-name/$part\")\n    sys=$(/system/bin/readlink -f \"/sys/class/block/${node##*/}\")\n    start=$(/system/bin/cat \"$sys/start\")\n    size=$(/system/bin/cat \"$sys/size\")\n    printf '%s %s %s %s\\n' \"$part\" \"${sys%/*}\" \"$start\" \"$size\"\ndone"}), 5L, null, 4, null)).toString());
                        CreateFailure = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLines));
                        Iterator it = listLines.iterator();
                        while (it.hasNext()) {
                            CreateFailure.add(StringsKt.split$default((String) it.next(), new char[]{' '}));
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        CreateFailure = ResultKt.createFailure(th);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    i = 1;
                    c = ' ';
                    b = 2;
                }
                boolean z = CreateFailure instanceof Result.Failure;
                ?? r2 = CreateFailure;
                if (z) {
                    r2 = 0;
                }
                List list3 = (List) r2;
                List list4 = list3 != null ? (List) CollectionsKt.getOrNull(0, list3) : null;
                List list5 = list3 != null ? (List) CollectionsKt.getOrNull(i, list3) : null;
                ArrayList arrayListFilterNotNull = ArraysKt.filterNotNull(new List[]{list4, list5});
                ArrayList arrayList4 = new ArrayList();
                int size2 = arrayListFilterNotNull.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj4 = arrayListFilterNotNull.get(i3);
                    i3++;
                    CollectionsKt__MutableCollectionsKt.addAll(CollectionsKt.drop((List) obj4, b), arrayList4);
                }
                ArrayList arrayList5 = new ArrayList();
                int size3 = arrayList4.size();
                int i4 = 0;
                while (i4 < size3) {
                    Object obj5 = arrayList4.get(i4);
                    i4++;
                    Long longOrNull = StringsKt__StringsJVMKt.toLongOrNull((String) obj5);
                    if (longOrNull != null) {
                        long jLongValue = longOrNull.longValue();
                        if (0 > jLongValue || jLongValue >= 18014398509481984L) {
                            longOrNull = null;
                        }
                    } else {
                        longOrNull = null;
                    }
                    if (longOrNull != null) {
                        arrayList5.add(longOrNull);
                    }
                }
                sb.append("CMT_X10_GEOMETRY ");
                if (list3 != null && list3.size() == b && list4 != null && list4.size() == 4 && list5 != null && list5.size() == 4 && Intrinsics.areEqual(CollectionsKt.first(list4), "super") && Intrinsics.areEqual(CollectionsKt.first(list5), "userdata") && arrayList5.size() == 4 && ((Number) arrayList5.get(i)).longValue() > 0 && ((Number) arrayList5.get(3)).longValue() > 0) {
                    sb.append("same_disk=" + Intrinsics.areEqual(list4.get(i), list5.get(i)) + " super_start_bytes=" + (((Number) arrayList5.get(0)).longValue() * 512) + " ");
                    sb.append("super_bytes=" + (((Number) arrayList5.get(i)).longValue() * 512) + " userdata_start_bytes=" + (((Number) arrayList5.get(b)).longValue() * 512) + " userdata_bytes=" + (((Number) arrayList5.get(3)).longValue() * 512));
                } else {
                    sb.append("UNOBSERVED");
                }
                sb.append('\n');
                if (this.x10LayoutFailureDiagnostic) {
                    sb.append("CMT_X10_LAYOUT_RESULT ");
                    sb.append(x10LayoutReview());
                    sb.append('\n');
                }
            } else {
                c = ' ';
                b = 2;
                listDistinct = listDistinct;
            }
            String str6 = profile != null ? profile.id : null;
            boolean z2 = this.secondaryUserFailureDiagnostic;
            if (Intrinsics.areEqual(str6, "v2_n6_cn17_109_glo17_101_keep")) {
                str = "n6-system-space-diagnostics";
            } else if (CollectionsKt.contains(ArraysKt.toSet(new String[]{"v2_x9pro_cn17_102_glo17_102_keep", "v2_x9pro_cn17_105_glo17_102_keep", "v2_x9pro_glo17_102_full_keep"}), str6) || (str6 != null && StringsKt__StringsJVMKt.endsWith(str6, "_ue_keep", false))) {
                str = "x9pro-dormant-space-diagnostics";
                if (!z2) {
                    str = null;
                }
            } else {
                str = null;
            }
            if (listDistinct.contains("identity") && profile != null && str != null) {
                try {
                    DeviceInfo deviceInfo = DeviceKt.readDeviceInfo(null);
                    if (!profile.matches(deviceInfo.fingerprint, deviceInfo.kernel, deviceInfo.version, deviceInfo.projectId)) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (getRootAttemptPending() || !existingRootReady()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    Companion companion2 = Companion;
                    String str7 = this.apk;
                    companion2.getClass();
                    objCreateFailure4 = new JSONObject((String) SequencesKt.last(StringsKt.lineSequence(StringsKt.trimEnd(root("CLASSPATH=" + Companion.quote(str7) + " /system/bin/runcon u:r:shell:s0 /system/bin/app_process /system/bin com.xuannguyen.cmtoppo.core.KeepUsersMain " + str, Intrinsics.areEqual(profile.id, "v2_x9pro_cn17_105_glo17_102_keep") ? 40L : 30L)).toString())));
                    Throwable thM691exceptionOrNullimpl3 = Result.m691exceptionOrNullimpl(objCreateFailure4);
                    if (thM691exceptionOrNullimpl3 != null) {
                        JSONObject jSONObjectPut = new JSONObject().put("state", "unobserved").put("errorClass", thM691exceptionOrNullimpl3.getClass().getSimpleName());
                        Pattern patternCompile2 = Pattern.compile("CMT_USERS_[A-Z0-9_]+");
                        patternCompile2.getClass();
                        String message3 = thM691exceptionOrNullimpl3.getMessage();
                        if (message3 == null) {
                            message3 = "";
                        }
                        Matcher matcher2 = patternCompile2.matcher(message3);
                        matcher2.getClass();
                        MatcherMatchResult matcherMatchResultFindNext2 = ResultKt.findNext(matcher2, 0, message3);
                        String value = matcherMatchResultFindNext2 != null ? matcherMatchResultFindNext2.getValue() : null;
                        if (value == null) {
                            value = "";
                        }
                        objCreateFailure4 = jSONObjectPut.put("check", value);
                    }
                    sb.append("CMT_USERS_SYSTEM_SPACE_DIAGNOSTIC ");
                    sb.append((JSONObject) objCreateFailure4);
                    sb.append('\n');
                } catch (Throwable th4) {
                    objCreateFailure4 = ResultKt.createFailure(th4);
                }
            }
            if (listDistinct.contains("snapshot") && profile != null && profile.getKeepLab()) {
                long jClearCallingIdentity = Binder.clearCallingIdentity();
                try {
                    try {
                        OtaBlock.requireNoPendingStagedSessions();
                        strTake = "CLEAR";
                    } catch (Throwable th5) {
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                        throw th5;
                    }
                } catch (Exception e) {
                    List list6 = ErrorReport.files;
                    String message4 = e.getMessage();
                    if (message4 == null) {
                        message4 = e.getClass().getSimpleName();
                    }
                    strTake = StringsKt.take(512, (String) SequencesKt.first(StringsKt.lineSequence(ErrorReport.redact$app(message4))));
                }
                sb.append("CMT_STAGED_STATUS ");
                sb.append(strTake);
                sb.append('\n');
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
            if (listDistinct.contains("identity") && profile != null && profile.keepLayout && Intrinsics.areEqual(profile.getSourceRegion(), "GLO") && Intrinsics.areEqual(profile.deviceId, "find_x9_ultra")) {
                long jClearCallingIdentity2 = Binder.clearCallingIdentity();
                try {
                    try {
                        boolean zRequiresCnOverride = DpKt.requiresCnOverride(profile.deviceId);
                        sb.append("\nCMT_FACTORY_DIAGNOSTIC mode=");
                        sb.append(zRequiresCnOverride ? "cn_verified" : "native_global_verified");
                        sb.append(" delegated=");
                        sb.append(runtimePolicy2.factoryIdentityFromApp);
                        sb.append('\n');
                    } catch (Exception e2) {
                        sb.append("\nCMT_FACTORY_DIAGNOSTIC error=");
                        String message5 = e2.getMessage();
                        if (message5 == null) {
                            message5 = "";
                        }
                        sb.append(StringsKt.take(600, StringsKt__StringsJVMKt.replace$default(message5, '\n', c)));
                        sb.append('\n');
                    }
                    Binder.restoreCallingIdentity(jClearCallingIdentity2);
                } catch (Throwable th6) {
                    Binder.restoreCallingIdentity(jClearCallingIdentity2);
                    throw th6;
                }
            }
            for (String str8 : CollectionsKt.sortedWith(listDistinct, new RuntimeStore$profiles$$inlined$sortedBy$1((byte) 10))) {
                if (sb.length() >= runtimePolicy2.diagnosticBytes) {
                    break;
                }
                sb.append("CMT_DIAGNOSTIC ");
                sb.append(str8);
                sb.append('\n');
                if (Intrinsics.areEqual(str8, "engine")) {
                    strCapture = EngineDiagnostic.capture(runtimePolicy2, new ShellBridge$$ExternalSyntheticLambda1(this, b), new ShellBridge$$ExternalSyntheticLambda1(this, (byte) 3));
                } else {
                    try {
                        ?? r3 = new String[3];
                        r3[0] = "/system/bin/sh";
                        try {
                            r3[1] = "-c";
                            Object obj6 = mapMapOf.get(str8);
                            if (obj6 == null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            r3[b] = obj6;
                            try {
                                objCreateFailure3 = exec$default(this, UnsignedKt.listOf((Object[]) r3), Intrinsics.areEqual(str8, "snapshot") ? 15L : 10L, null, 4, null);
                            } catch (Throwable th7) {
                                th = th7;
                                objCreateFailure3 = ResultKt.createFailure(th);
                            }
                            thM691exceptionOrNullimpl = Result.m691exceptionOrNullimpl(objCreateFailure3);
                            if (thM691exceptionOrNullimpl == null) {
                                objCreateFailure3 = "Unavailable: " + thM691exceptionOrNullimpl.getClass().getSimpleName() + "\n";
                            }
                            strCapture = (String) objCreateFailure3;
                            th = th7;
                        } catch (Throwable th8) {
                            th = th8;
                        }
                    } catch (Throwable th9) {
                        th = th9;
                    }
                    objCreateFailure3 = ResultKt.createFailure(th);
                    thM691exceptionOrNullimpl = Result.m691exceptionOrNullimpl(objCreateFailure3);
                    if (thM691exceptionOrNullimpl == null) {
                        objCreateFailure3 = "Unavailable: " + thM691exceptionOrNullimpl.getClass().getSimpleName() + "\n";
                    }
                    strCapture = (String) objCreateFailure3;
                }
                sb.append(StringsKt.take(UnsignedKt.coerceAtLeast(runtimePolicy2.diagnosticBytes - sb.length(), 0), strCapture));
            }
            boolean z3 = true;
            if (!this.reserveFailureDiagnostic || profile == null) {
                str2 = "";
            } else {
                try {
                    if (Intrinsics.areEqual(getDeployedProfile(), profile.hash) && Intrinsics.areEqual(getDeployedPhase(), "root") && !getRootAttemptPending() && existingRootReady()) {
                        SimUpgrade simUpgrade2 = WorkerObservation.Companion;
                        String strWorkerStatus2 = workerStatus(getDeployedJob());
                        simUpgrade2.getClass();
                        if (!SimUpgrade.parse(strWorkerStatus2).getAllowsPreparation()) {
                            z3 = false;
                        }
                    } else {
                        z3 = false;
                    }
                    objCreateFailure2 = Boolean.valueOf(z3);
                } catch (Throwable th10) {
                    try {
                        objCreateFailure2 = ResultKt.createFailure(th10);
                    } catch (Throwable th11) {
                        objCreateFailure = ResultKt.createFailure(th11);
                    }
                }
                Object obj7 = Boolean.FALSE;
                if (objCreateFailure2 instanceof Result.Failure) {
                    objCreateFailure2 = obj7;
                }
                boolean zBooleanValue = ((Boolean) objCreateFailure2).booleanValue();
                String strRoot = zBooleanValue ? root("d=/mnt/vendor/oplusreserve\necho CMT_RESERVE_DIAGNOSTIC_BEGIN\n/system/bin/timeout 5 /system/bin/df -Pk $d 2>&1 | /system/bin/head -c 360\n/system/bin/timeout 5 /system/bin/df -Pi $d 2>&1 | /system/bin/head -c 360\n/system/bin/timeout 5 /system/bin/stat -f $d 2>&1 | /system/bin/head -c 600\n/system/bin/grep -F \" $d \" /proc/mounts 2>&1 | /system/bin/head -c 360\necho CMT_RESERVE_SSV\n/system/bin/timeout 5 /system/bin/ls -laZ $d/system/ssv 2>&1 | /system/bin/head -c 1600\necho CMT_RESERVE_ROOT\n/system/bin/timeout 5 /system/bin/ls -la $d 2>&1 | /system/bin/head -c 600\necho CMT_RESERVE_DIAGNOSTIC_END", 20L) : exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/sh", "-c", "d=/mnt/vendor/oplusreserve\necho CMT_RESERVE_DIAGNOSTIC_BEGIN\n/system/bin/timeout 5 /system/bin/df -Pk $d 2>&1 | /system/bin/head -c 360\n/system/bin/timeout 5 /system/bin/df -Pi $d 2>&1 | /system/bin/head -c 360\n/system/bin/timeout 5 /system/bin/stat -f $d 2>&1 | /system/bin/head -c 600\n/system/bin/grep -F \" $d \" /proc/mounts 2>&1 | /system/bin/head -c 360\necho CMT_RESERVE_SSV\n/system/bin/timeout 5 /system/bin/ls -laZ $d/system/ssv 2>&1 | /system/bin/head -c 1600\necho CMT_RESERVE_ROOT\n/system/bin/timeout 5 /system/bin/ls -la $d 2>&1 | /system/bin/head -c 600\necho CMT_RESERVE_DIAGNOSTIC_END"}), 20L, null, 4, null);
                if (strRoot.length() > 4096 || !StringsKt__StringsJVMKt.endsWith(StringsKt.trimEnd(strRoot).toString(), "CMT_RESERVE_DIAGNOSTIC_END", false)) {
                    throw new IllegalStateException("Check failed.");
                }
                String str9 = zBooleanValue ? "existing_root" : "shell";
                objCreateFailure = "CMT_RESERVE_ACCESS " + str9 + "\n" + StringsKt.trimEnd(strRoot).toString() + "\n";
                Throwable thM691exceptionOrNullimpl4 = Result.m691exceptionOrNullimpl(objCreateFailure);
                if (thM691exceptionOrNullimpl4 != null) {
                    String simpleName = thM691exceptionOrNullimpl4.getClass().getSimpleName();
                    List list7 = ErrorReport.files;
                    String message6 = thM691exceptionOrNullimpl4.getMessage();
                    if (message6 == null) {
                        message6 = "";
                    }
                    String str10 = (String) SequencesKt.firstOrNull(StringsKt.lineSequence(ErrorReport.redact$app(message6)));
                    if (str10 == null) {
                        str10 = "";
                    }
                    objCreateFailure = "CMT_RESERVE_UNOBSERVED type=" + simpleName + " " + StringsKt.take(160, str10) + "\n";
                }
                str2 = (String) objCreateFailure;
            }
        } catch (Throwable th12) {
            throw th12;
        }
        return runtimePolicy2.clipDiagnostic(sb.toString()) + str2;
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized String dispatchCommittedWipeReboot(String str, String str2) {
        Object objCreateFailure;
        String str3;
        Object objCreateFailure2;
        String str4;
        String str5;
        Object objCreateFailure3;
        String str6;
        try {
            str.getClass();
            str2.getClass();
            String strJob = job(str);
            if (!UnsignedKt.listOf((Object[]) new Integer[]{0, 2000}).contains(Integer.valueOf(Process.myUid())) || getRootAttemptPending()) {
                throw new IllegalStateException("CMT_REBOOT_NOT_SENT: shell identity or root state invalid");
            }
            RomProfile romProfileAuthenticatedProfile = authenticatedProfile(str2);
            Object obj = null;
            if (romProfileAuthenticatedProfile.isVivo()) {
                File file = new File(strJob);
                if (!InstallCompletion.accepted(romProfileAuthenticatedProfile, file)) {
                    throw new IllegalStateException("CMT_REBOOT_NOT_SENT: vivo_postfix_incomplete");
                }
                if (existingRootReady() && new File(CORE).isFile() && !Files.isSymbolicLink(new File(CORE).toPath())) {
                    String strSha256 = RomProfileKt.sha256(new FileInputStream(new File(CORE)));
                    SetBuilder setBuilder = new SetBuilder();
                    if (Intrinsics.areEqual(getDeployedProfile(), str2)) {
                        String deployedHelperHash = getDeployedHelperHash();
                        Pattern patternCompile = Pattern.compile("[a-f0-9]{64}");
                        patternCompile.getClass();
                        deployedHelperHash.getClass();
                        if (patternCompile.matcher(deployedHelperHash).matches()) {
                            setBuilder.add(getDeployedHelperHash());
                        }
                    }
                    RuntimePackage runtimePackage = this.trustedRuntime;
                    if (runtimePackage != null) {
                        if (!Intrinsics.areEqual(runtimePackage.getProfile().hash, str2)) {
                            runtimePackage = null;
                        }
                        if (runtimePackage != null) {
                            String name = file.getName();
                            name.getClass();
                            String strDeploymentHelperHash = runtimePackage.deploymentHelperHash("reboot", name);
                            if (strDeploymentHelperHash != null) {
                                Pattern patternCompile2 = Pattern.compile("[a-f0-9]{64}");
                                patternCompile2.getClass();
                                if (!patternCompile2.matcher(strDeploymentHelperHash).matches()) {
                                    strDeploymentHelperHash = null;
                                }
                                if (strDeploymentHelperHash != null) {
                                    setBuilder.add(strDeploymentHelperHash);
                                }
                            }
                        }
                    }
                    if (TuplesKt.build(setBuilder).backing.containsKey(strSha256)) {
                        try {
                            Companion.getClass();
                            List list = PrivilegedRootTransport.TCP_CLIENTS;
                            String strRoot = root(Trace.quote(CORE) + " reboot-check " + Companion.quote(strJob), REBOOT_TIMEOUT_SECONDS);
                            Iterator it = StringsKt.lineSequence(strRoot).iterator();
                            Object obj2 = null;
                            while (true) {
                                LinesIterator linesIterator = (LinesIterator) it;
                                if (!linesIterator.hasNext()) {
                                    break;
                                }
                                Object next = linesIterator.next();
                                if (!StringsKt.isBlank((String) next)) {
                                    obj2 = next;
                                }
                            }
                            String str7 = (String) obj2;
                            if (!CollectionsKt.contains((romProfileAuthenticatedProfile.getVivoRegionSwitch() && romProfileAuthenticatedProfile.wipeData) ? ArraysKt.toSet(new String[]{"normal", "recovery"}) : TuplesKt.setOf("normal"), str7)) {
                                if (str7 == null) {
                                    str7 = "missing";
                                }
                                throw new IllegalStateException(("CMT_REBOOT_NOT_SENT: unexpected reboot mode for Vivo: " + str7).toString());
                            }
                            Companion.getClass();
                            String strRebootCommand$app = Companion.rebootCommand$app(strRoot);
                            String currentBootId = readCurrentBootId();
                            Pattern patternCompile3 = Pattern.compile("[a-f0-9]{8}(?:-[a-f0-9]{4}){3}-[a-f0-9]{12}");
                            patternCompile3.getClass();
                            currentBootId.getClass();
                            String str8 = patternCompile3.matcher(currentBootId).matches() ? currentBootId : null;
                            List list2 = TemporaryRootCleanup.persistentLaunchers;
                            try {
                                root(TemporaryRootCleanup.hardPurgeForPlayIntegrityScript(str8, false, true) + "\n" + strRebootCommand$app, 30L);
                                str6 = "Đã gửi lệnh khởi động lại; đang chờ thiết bị phản hồi";
                            } catch (IOException unused) {
                                str6 = "Kênh root đóng trước xác nhận; kiểm tra máy, không tự gửi lại lệnh reboot.";
                            }
                            return str6;
                        } catch (Exception e) {
                            throw new IllegalStateException("CMT_REBOOT_NOT_SENT: " + e.getMessage(), e);
                        }
                    }
                }
                String currentBootId2 = readCurrentBootId();
                Pattern patternCompile4 = Pattern.compile("[a-f0-9]{8}(?:-[a-f0-9]{4}){3}-[a-f0-9]{12}");
                patternCompile4.getClass();
                currentBootId2.getClass();
                String str9 = patternCompile4.matcher(currentBootId2).matches() ? currentBootId2 : null;
                try {
                    List list3 = TemporaryRootCleanup.persistentLaunchers;
                    exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/sh", "-c", TemporaryRootCleanup.hardPurgeForPlayIntegrityScript(str9, true, true)}), 30L, null, 4, null);
                } catch (Throwable th) {
                    ResultKt.createFailure(th);
                }
                try {
                    objCreateFailure3 = exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/svc", "power", "reboot", "--no-wait"}), 10L, null, 4, null);
                } catch (Throwable th2) {
                    try {
                        objCreateFailure3 = ResultKt.createFailure(th2);
                    } catch (IOException unused2) {
                        str5 = "Kênh kết nối đóng khi máy bắt đầu khởi động lại; chờ máy tự vào Recovery.";
                    }
                }
                if (objCreateFailure3 instanceof Result.Failure) {
                    exec$default(this, UnsignedKt.listOf("/system/bin/reboot"), 10L, null, 4, null);
                }
                str5 = "Đã gửi lệnh khởi động lại; đang chờ thiết bị phản hồi";
                return str5;
            }
            File file2 = new File(strJob, "done");
            File file3 = new File(strJob, "install.commit.json");
            Path path = file2.toPath();
            LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
            if (Files.isRegularFile(path, linkOption) && Files.isRegularFile(file3.toPath(), linkOption)) {
                long length = file3.length();
                if (1 <= length && length < 16385) {
                    try {
                        objCreateFailure = new JSONObject(FilesKt.readText(file3, Charsets.UTF_8));
                    } catch (Throwable th3) {
                        objCreateFailure = ResultKt.createFailure(th3);
                    }
                    boolean z = objCreateFailure instanceof Result.Failure;
                    Object obj3 = objCreateFailure;
                    if (z) {
                        obj3 = null;
                    }
                    JSONObject jSONObject = (JSONObject) obj3;
                    if (jSONObject == null || !Intrinsics.areEqual(jSONObject.optString("phase"), "INSTALL_COMMITTED") || !Intrinsics.areEqual(jSONObject.optString("profileSha256"), str2)) {
                        throw new IllegalStateException("CMT_REBOOT_NOT_SENT: install commit receipt missing or mismatched");
                    }
                    if (!romProfileAuthenticatedProfile.getOemEngine() || romProfileAuthenticatedProfile.getDevicePolicy()) {
                        throw new IllegalStateException("CMT_REBOOT_NOT_SENT: unsupported profile for wipe fallback");
                    }
                    if (existingRootReady() && new File(CORE).isFile() && !Files.isSymbolicLink(new File(CORE).toPath())) {
                        String strSha257 = RomProfileKt.sha256(new FileInputStream(new File(CORE)));
                        SetBuilder setBuilder2 = new SetBuilder();
                        if (Intrinsics.areEqual(getDeployedProfile(), str2)) {
                            String deployedHelperHash2 = getDeployedHelperHash();
                            Pattern patternCompile5 = Pattern.compile("[a-f0-9]{64}");
                            patternCompile5.getClass();
                            deployedHelperHash2.getClass();
                            if (patternCompile5.matcher(deployedHelperHash2).matches()) {
                                setBuilder2.add(getDeployedHelperHash());
                            }
                        }
                        RuntimePackage runtimePackage2 = this.trustedRuntime;
                        if (runtimePackage2 != null) {
                            if (!Intrinsics.areEqual(runtimePackage2.getProfile().hash, str2)) {
                                runtimePackage2 = null;
                            }
                            if (runtimePackage2 != null) {
                                String name2 = new File(strJob).getName();
                                name2.getClass();
                                String strDeploymentHelperHash2 = runtimePackage2.deploymentHelperHash("reboot", name2);
                                if (strDeploymentHelperHash2 != null) {
                                    Pattern patternCompile6 = Pattern.compile("[a-f0-9]{64}");
                                    patternCompile6.getClass();
                                    if (!patternCompile6.matcher(strDeploymentHelperHash2).matches()) {
                                        strDeploymentHelperHash2 = null;
                                    }
                                    if (strDeploymentHelperHash2 != null) {
                                        setBuilder2.add(strDeploymentHelperHash2);
                                    }
                                }
                            }
                        }
                        String strOptString = jSONObject.optString("helperSha256");
                        strOptString.getClass();
                        Pattern patternCompile7 = Pattern.compile("[a-f0-9]{64}");
                        patternCompile7.getClass();
                        if (!patternCompile7.matcher(strOptString).matches()) {
                            strOptString = null;
                        }
                        if (strOptString != null) {
                            setBuilder2.add(strOptString);
                        }
                        if (TuplesKt.build(setBuilder2).backing.containsKey(strSha257)) {
                            try {
                                Companion.getClass();
                                List list4 = PrivilegedRootTransport.TCP_CLIENTS;
                                String strRoot2 = root(Trace.quote(CORE) + " reboot-check " + Companion.quote(strJob), REBOOT_TIMEOUT_SECONDS);
                                Iterator it2 = StringsKt.lineSequence(strRoot2).iterator();
                                while (true) {
                                    LinesIterator linesIterator2 = (LinesIterator) it2;
                                    if (!linesIterator2.hasNext()) {
                                        break;
                                    }
                                    Object next2 = linesIterator2.next();
                                    if (!StringsKt.isBlank((String) next2)) {
                                        obj = next2;
                                    }
                                }
                                if (!Intrinsics.areEqual(obj, "recovery")) {
                                    throw new IllegalStateException("CMT_REBOOT_NOT_SENT: expected recovery reboot mode");
                                }
                                Companion.getClass();
                                try {
                                    root(Companion.rebootCommand$app(strRoot2), 20L);
                                    str4 = "Đã gửi lệnh khởi động lại; đang chờ thiết bị phản hồi";
                                } catch (IOException unused3) {
                                    str4 = "Kênh root đóng trước xác nhận; kiểm tra máy, không tự gửi lại lệnh reboot.";
                                }
                                return str4;
                            } catch (Exception e2) {
                                throw new IllegalStateException("CMT_REBOOT_NOT_SENT: " + e2.getMessage(), e2);
                            }
                        }
                    }
                    try {
                        objCreateFailure2 = exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/svc", "power", "reboot", "--no-wait"}), 10L, null, 4, null);
                    } catch (Throwable th4) {
                        try {
                            objCreateFailure2 = ResultKt.createFailure(th4);
                        } catch (IOException unused4) {
                            str3 = "Kênh kết nối đóng khi máy bắt đầu khởi động lại; chờ máy tự vào Recovery.";
                        }
                    }
                    if (objCreateFailure2 instanceof Result.Failure) {
                        exec$default(this, UnsignedKt.listOf("/system/bin/reboot"), 10L, null, 4, null);
                    }
                    str3 = "Đã gửi lệnh khởi động lại vào Recovery (khôi phục cài đặt gốc); đang chờ thiết bị phản hồi";
                    return str3;
                }
            }
            throw new IllegalStateException("CMT_REBOOT_NOT_SENT: install commit receipt missing or mismatched");
            throw th;
        } catch (Throwable th5) {
            throw th5;
        }
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized String dispatchPreWriteRootRestart(String str) throws Throwable {
        Throwable th;
        ShellBridge shellBridge;
        Object objCreateFailure;
        String str2;
        Object objCreateFailure2;
        try {
            try {
                str.getClass();
                if (!UnsignedKt.listOf((Object[]) new Integer[]{0, 2000}).contains(Integer.valueOf(Process.myUid()))) {
                    throw new IllegalStateException("CMT_REBOOT_NOT_SENT: shell identity invalid");
                }
                if (StringsKt.isBlank(str)) {
                    try {
                        str = getDeployedJob();
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                if (!StringsKt.isBlank(str)) {
                    File file = new File(job(str));
                    if (!new File(file, "write.started").exists() && !new File(file, "done").exists()) {
                        Regex regex = SessionLedger.HEX64;
                        if (!SessionLedger.isOemEngineOwned$default(SessionLedger.scanDiskFacts(file))) {
                            try {
                                SimUpgrade simUpgrade = WorkerObservation.Companion;
                                String path = file.getPath();
                                path.getClass();
                                String strWorkerStatus = workerStatus(path);
                                simUpgrade.getClass();
                                objCreateFailure2 = SimUpgrade.parse(strWorkerStatus);
                            } catch (Throwable th3) {
                                objCreateFailure2 = ResultKt.createFailure(th3);
                            }
                            if (objCreateFailure2 instanceof Result.Failure) {
                                objCreateFailure2 = null;
                            }
                            if (CollectionsKt.contains(ArraysKt.toSet(new WorkerObservation[]{WorkerObservation.RUNNING_THIS_JOB, WorkerObservation.RUNNING_OTHER_JOB}), (WorkerObservation) objCreateFailure2)) {
                                throw new IllegalStateException("CMT_REBOOT_NOT_SENT: worker active");
                            }
                        }
                    }
                    throw new IllegalStateException("CMT_REBOOT_NOT_SENT: session already started");
                }
                restoreExSystemServiceBeforeReboot();
                try {
                    shellBridge = this;
                    try {
                        objCreateFailure = exec$default(shellBridge, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/svc", "power", "reboot", "--no-wait"}), 10L, null, 4, null);
                    } catch (Throwable th4) {
                        th = th4;
                        try {
                            objCreateFailure = ResultKt.createFailure(th);
                        } catch (IOException unused) {
                            str2 = "Đã gửi lệnh khởi động lại; đang chờ thiết bị khởi động lại";
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    shellBridge = this;
                }
                if (objCreateFailure instanceof Result.Failure) {
                    exec$default(shellBridge, UnsignedKt.listOf("/system/bin/reboot"), 10L, null, 4, null);
                }
                str2 = "Đã gửi lệnh khởi động lại để làm sạch trạng thái chuẩn bị hệ thống";
                return str2;
            } catch (Throwable th6) {
                th = th6;
                th = th;
            }
        } catch (Throwable th7) {
            th = th7;
        }
        throw th;
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized String dispatchPreWriteStagedReboot(String str) {
        Object objCreateFailure;
        Object objCreateFailure2;
        String str2;
        try {
            str.getClass();
            boolean zContains = false;
            if (!UnsignedKt.listOf((Object[]) new Integer[]{0, 2000}).contains(Integer.valueOf(Process.myUid())) || getRootAttemptPending()) {
                throw new IllegalStateException("CMT_REBOOT_NOT_SENT: shell identity or root state invalid");
            }
            if (!StringsKt.isBlank(str)) {
                File file = new File(job(str));
                if (!new File(file, "write.started").exists() && !new File(file, "done").exists()) {
                    Regex regex = SessionLedger.HEX64;
                    if (!SessionLedger.isOemEngineOwned$default(SessionLedger.scanDiskFacts(file))) {
                    }
                }
                throw new IllegalStateException("CMT_REBOOT_NOT_SENT: session already started");
            }
            try {
                long jClearCallingIdentity = Binder.clearCallingIdentity();
                try {
                    OtaBlock.requireNoPendingStagedSessions();
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                    if (!zContains) {
                        throw new IllegalStateException("CMT_REBOOT_NOT_SENT: no ready staged update");
                    }
                    try {
                        objCreateFailure = inspectPersistentLaunchers();
                    } catch (Throwable th) {
                        objCreateFailure = ResultKt.createFailure(th);
                    }
                    if (objCreateFailure instanceof Result.Failure) {
                        objCreateFailure = null;
                    }
                    List list = (List) objCreateFailure;
                    if (list != null && !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (((Pair) it.next()).second != null) {
                                String str3 = "/data/local/tmp/cmt-finish-" + UUID.randomUUID();
                                Set set = KeepDataFinish.temporarySuHashes;
                                try {
                                    exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/sh", "-c", KeepDataFinish.retireOnlyScript$default(null, null, null, str3, knownPreloadStagingHash(), list)}), 60L, null, 4, null);
                                    break;
                                } catch (Throwable th2) {
                                    ResultKt.createFailure(th2);
                                    break;
                                }
                            }
                        }
                    }
                    restoreExSystemServiceBeforeReboot();
                    try {
                        objCreateFailure2 = exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/svc", "power", "reboot", "--no-wait"}), 10L, null, 4, null);
                    } catch (Throwable th3) {
                        try {
                            objCreateFailure2 = ResultKt.createFailure(th3);
                        } catch (IOException unused) {
                            str2 = "Đã gửi lệnh khởi động lại; đang chờ thiết bị khởi động lại";
                        }
                    }
                    if (objCreateFailure2 instanceof Result.Failure) {
                        exec$default(this, UnsignedKt.listOf("/system/bin/reboot"), 10L, null, 4, null);
                    }
                    str2 = "Đã gửi lệnh khởi động lại để hoàn tất gói cập nhật chờ";
                } catch (Throwable th4) {
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                    throw th4;
                }
            } catch (IllegalStateException e) {
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                zContains = StringsKt.contains(message, "CMT_STAGED_READY", false);
            }
        } catch (Throwable th5) {
            throw th5;
        }
        return str2;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0076  */
    /* JADX WARN: Code duplicated, block: B:27:0x0077  */
    /* JADX WARN: Code duplicated, block: B:30:0x0084  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c1 A[Catch: all -> 0x003e, TryCatch #5 {all -> 0x003e, blocks: (B:4:0x0003, B:6:0x002a, B:8:0x0030, B:11:0x0037, B:22:0x0056, B:24:0x005c, B:28:0x0078, B:34:0x008b, B:39:0x00aa, B:42:0x00b0, B:45:0x00b7, B:46:0x00bb, B:48:0x00c1, B:50:0x00cb, B:38:0x00a6, B:51:0x0102, B:56:0x0125, B:58:0x0129, B:55:0x0121, B:16:0x0041, B:17:0x0045, B:19:0x004b, B:65:0x0140, B:66:0x0155, B:67:0x0156, B:68:0x015d, B:35:0x008e, B:31:0x0086), top: B:81:0x0003, inners: #1, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0129 A[Catch: all -> 0x003e, IOException -> 0x013b, TryCatch #4 {IOException -> 0x013b, blocks: (B:56:0x0125, B:58:0x0129, B:55:0x0121), top: B:79:0x0121 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x00cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:? A[LOOP:0: B:46:0x00bb->B:84:?, LOOP_END, SYNTHETIC] */
    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized String dispatchVerifiedNormalReboot(String str) {
        Object objCreateFailure;
        String str2;
        String currentBootId;
        Pattern patternCompile;
        String strHardPurgeForPlayIntegrityScript;
        Object objCreateFailure2;
        Iterator<T> it;
        try {
            str.getClass();
            job(str);
            if (!UnsignedKt.listOf((Object[]) new Integer[]{0, 2000}).contains(Integer.valueOf(Process.myUid())) || getRootAttemptPending()) {
                throw new IllegalStateException("CMT_REBOOT_NOT_SENT: shell identity or root state invalid");
            }
            try {
                List<Pair> listInspectPersistentLaunchers = inspectPersistentLaunchers();
                try {
                    if (listInspectPersistentLaunchers == null || !listInspectPersistentLaunchers.isEmpty()) {
                        Iterator<T> it2 = listInspectPersistentLaunchers.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (((Pair) it2.next()).second != null) {
                                }
                            }
                            currentBootId = readCurrentBootId();
                            patternCompile = Pattern.compile("[a-f0-9]{8}(?:-[a-f0-9]{4}){3}-[a-f0-9]{12}");
                            patternCompile.getClass();
                            currentBootId.getClass();
                            if (patternCompile.matcher(currentBootId).matches()) {
                                currentBootId = null;
                            }
                            List list = TemporaryRootCleanup.persistentLaunchers;
                            strHardPurgeForPlayIntegrityScript = TemporaryRootCleanup.hardPurgeForPlayIntegrityScript(currentBootId, true, true);
                            if (existingRootReady()) {
                                try {
                                    root(strHardPurgeForPlayIntegrityScript, 30L);
                                } catch (Throwable th) {
                                    ResultKt.createFailure(th);
                                }
                            }
                            try {
                                objCreateFailure2 = exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/sh", "-c", strHardPurgeForPlayIntegrityScript}), 30L, null, 4, null);
                            } catch (Throwable th2) {
                                objCreateFailure2 = ResultKt.createFailure(th2);
                            }
                            if ((objCreateFailure2 instanceof Result.Failure) && (listInspectPersistentLaunchers == null || !listInspectPersistentLaunchers.isEmpty())) {
                                it = listInspectPersistentLaunchers.iterator();
                                while (it.hasNext()) {
                                    if (((Pair) it.next()).second != null) {
                                        String str3 = "/data/local/tmp/cmt-finish-" + UUID.randomUUID();
                                        Set set = KeepDataFinish.temporarySuHashes;
                                        exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/sh", "-c", KeepDataFinish.retireOnlyScript$default(null, null, null, str3, knownPreloadStagingHash(), listInspectPersistentLaunchers)}), 60L, null, 4, null);
                                        break;
                                    }
                                }
                            }
                            restoreExSystemServiceBeforeReboot();
                            objCreateFailure = exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/svc", "power", "reboot", "--no-wait"}), 10L, null, 4, null);
                            if (objCreateFailure instanceof Result.Failure) {
                                exec$default(this, UnsignedKt.listOf("/system/bin/reboot"), 10L, null, 4, null);
                            }
                            str2 = "Đã gửi lệnh khởi động lại; đang chờ thiết bị phản hồi";
                        }
                    }
                    objCreateFailure = exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/svc", "power", "reboot", "--no-wait"}), 10L, null, 4, null);
                } catch (Throwable th3) {
                    try {
                        objCreateFailure = ResultKt.createFailure(th3);
                    } catch (IOException unused) {
                        str2 = "Kênh root đóng trước xác nhận; kiểm tra máy, không tự gửi lại lệnh reboot.";
                    }
                }
                if (hasTmpRootSidecars(true)) {
                    currentBootId = readCurrentBootId();
                    patternCompile = Pattern.compile("[a-f0-9]{8}(?:-[a-f0-9]{4}){3}-[a-f0-9]{12}");
                    patternCompile.getClass();
                    currentBootId.getClass();
                    if (patternCompile.matcher(currentBootId).matches()) {
                        currentBootId = null;
                    }
                    List list2 = TemporaryRootCleanup.persistentLaunchers;
                    strHardPurgeForPlayIntegrityScript = TemporaryRootCleanup.hardPurgeForPlayIntegrityScript(currentBootId, true, true);
                    if (existingRootReady()) {
                        root(strHardPurgeForPlayIntegrityScript, 30L);
                    }
                    objCreateFailure2 = exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/sh", "-c", strHardPurgeForPlayIntegrityScript}), 30L, null, 4, null);
                    if (objCreateFailure2 instanceof Result.Failure) {
                        it = listInspectPersistentLaunchers.iterator();
                        while (it.hasNext()) {
                            if (((Pair) it.next()).second != null) {
                                String str4 = "/data/local/tmp/cmt-finish-" + UUID.randomUUID();
                                Set set2 = KeepDataFinish.temporarySuHashes;
                                exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/sh", "-c", KeepDataFinish.retireOnlyScript$default(null, null, null, str4, knownPreloadStagingHash(), listInspectPersistentLaunchers)}), 60L, null, 4, null);
                                break;
                            }
                        }
                    }
                }
                restoreExSystemServiceBeforeReboot();
                if (objCreateFailure instanceof Result.Failure) {
                    exec$default(this, UnsignedKt.listOf("/system/bin/reboot"), 10L, null, 4, null);
                }
                str2 = "Đã gửi lệnh khởi động lại; đang chờ thiết bị phản hồi";
            } catch (IllegalStateException e) {
                throw new IllegalStateException("CMT_REBOOT_NOT_SENT: " + e.getMessage(), e);
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return str2;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0091  */
    /* JADX WARN: Code duplicated, block: B:15:0x00e0  */
    /* JADX WARN: Instruction removed from duplicated block: B:13:0x0091, please report this as an issue */
    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public String dryRun(String str) throws IOException {
        str.getClass();
        String strJob = job(str);
        RomProfile romProfileDeployedRuntimeProfile = deployedRuntimeProfile();
        if (!romProfileDeployedRuntimeProfile.isVivo()) {
            protectConversionFromOta(strJob);
            if (romProfileDeployedRuntimeProfile.getKeepLab() && romProfileDeployedRuntimeProfile.getPublicOem()) {
                if (romProfileDeployedRuntimeProfile.getOemEngine()) {
                    Companion.getClass();
                    List list = PrivilegedRootTransport.TCP_CLIENTS;
                    if (!Intrinsics.areEqual(StringsKt.trim(root(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m3m("if test -e ", Trace.quote(strJob + "/engine.session"), " || test -e ", Trace.quote(strJob + "/engine.step"), " || test -e "), Trace.quote(strJob + "/write.started"), "; then echo owned; fi"), 20L)).toString(), "owned")) {
                        Companion.getClass();
                        List list2 = PrivilegedRootTransport.TCP_CLIENTS;
                        if (Intrinsics.areEqual(StringsKt.trim(root(ObjectListKt$$ExternalSyntheticOutline0.m("if test -f ", Trace.quote(strJob + "/ota.prepare.ok"), " && test -f ", Trace.quote(strJob + "/prepare.apk.sha"), "; then echo ready; fi"), 20L)).toString(), "ready")) {
                            String str2 = this.apk;
                            String strSha256 = RomProfileKt.sha256(new FileInputStream(new File(this.apk)));
                            String str3 = romProfileDeployedRuntimeProfile.effectiveContractHash;
                            str3.getClass();
                            root(Companion.keepPrewriteObserverRefreshScript$app(strJob, str2, strSha256, str3), 60L);
                        }
                    }
                } else {
                    Companion.getClass();
                    List list3 = PrivilegedRootTransport.TCP_CLIENTS;
                    if (Intrinsics.areEqual(StringsKt.trim(root(ObjectListKt$$ExternalSyntheticOutline0.m("if test -f ", Trace.quote(strJob + "/ota.prepare.ok"), " && test -f ", Trace.quote(strJob + "/prepare.apk.sha"), "; then echo ready; fi"), 20L)).toString(), "ready")) {
                        String str4 = this.apk;
                        String strSha257 = RomProfileKt.sha256(new FileInputStream(new File(this.apk)));
                        String str5 = romProfileDeployedRuntimeProfile.effectiveContractHash;
                        str5.getClass();
                        root(Companion.keepPrewriteObserverRefreshScript$app(strJob, str4, strSha257, str5), 60L);
                    }
                }
            }
        }
        Companion.getClass();
        List list4 = PrivilegedRootTransport.TCP_CLIENTS;
        String strRoot = root(ObjectListKt$$ExternalSyntheticOutline0.m(Trace.quote(CORE), " dry-run ", Companion.quote(strJob)), REBOOT_TIMEOUT_SECONDS);
        if (!romProfileDeployedRuntimeProfile.getVivoZaloAudio() && !romProfileDeployedRuntimeProfile.getVivoDeviceNotice()) {
            return strRoot;
        }
        String currentBootId = readCurrentBootId();
        if (StringsKt.isBlank(currentBootId)) {
            currentBootId = "boot";
        }
        byte[] bytes = currentBootId.concat("\n").getBytes(Charsets.UTF_8);
        bytes.getClass();
        Map mapSingletonMap = Collections.singletonMap("dryrun.boot", bytes);
        mapSingletonMap.getClass();
        writeAppOwnedJobFiles$default(this, strJob, mapSingletonMap, null, 4, null);
        return strRoot;
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized String dumpVivoNvBackup(String str) {
        String strJob;
        str.getClass();
        strJob = job(str);
        if (!deployedRuntimeProfile().isVivo()) {
            throw new IllegalStateException("VIVO_FLOW_REQUIRED");
        }
        if (!Intrinsics.areEqual(strJob, getDeployedJob()) || getRootAttemptPending() || !existingRootReady()) {
            throw new IllegalStateException("CMT_VIVO_BACKUP_ROOT_REQUIRED");
        }
        SimUpgrade simUpgrade = WorkerObservation.Companion;
        String strWorkerStatus = workerStatus(strJob);
        simUpgrade.getClass();
        SimUpgrade.parse(strWorkerStatus).requireIdle();
        prepareRootRuntime();
        Companion.getClass();
        List list = PrivilegedRootTransport.TCP_CLIENTS;
        return root(Trace.quote(CORE) + " vivo-backup-dump " + Companion.quote(strJob), 60L);
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized String dumpVivoStage2NvBackup(String str) {
        String strJob;
        String strVivoRfEnvPrefix;
        try {
            str.getClass();
            strJob = job(str);
            RomProfile romProfileDeployedRuntimeProfile = deployedRuntimeProfile();
            if (!romProfileDeployedRuntimeProfile.getVivoSm31Stage2() && !romProfileDeployedRuntimeProfile.getVivoRfUpgrade() && !romProfileDeployedRuntimeProfile.getVivoPreloadStage2() && !romProfileDeployedRuntimeProfile.getVivoCnCamera()) {
                throw new IllegalStateException("VIVO_V3_STANDALONE_REQUIRED");
            }
            if (!Intrinsics.areEqual(strJob, getDeployedJob()) || getRootAttemptPending() || !existingRootReady()) {
                throw new IllegalStateException("CMT_VIVO_BACKUP_ROOT_REQUIRED");
            }
            SimUpgrade simUpgrade = WorkerObservation.Companion;
            String strWorkerStatus = workerStatus(strJob);
            simUpgrade.getClass();
            SimUpgrade.parse(strWorkerStatus).requireIdle();
            prepareRootRuntime();
            strVivoRfEnvPrefix = vivoRfEnvPrefix(romProfileDeployedRuntimeProfile);
            Companion.getClass();
            List list = PrivilegedRootTransport.TCP_CLIENTS;
        } catch (Throwable th) {
            throw th;
        }
        return root(strVivoRfEnvPrefix + Trace.quote(CORE) + " vivo-backup-dump " + Companion.quote(strJob), 120L);
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public String enginePackageProbe() {
        Object next;
        String str;
        Companion companion = Companion;
        ShellBridge$$ExternalSyntheticLambda1 shellBridge$$ExternalSyntheticLambda1 = new ShellBridge$$ExternalSyntheticLambda1((byte) 0);
        shellBridge$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        ShellBridge$$ExternalSyntheticLambda1 shellBridge$$ExternalSyntheticLambda2 = new ShellBridge$$ExternalSyntheticLambda1((byte) 4);
        shellBridge$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        FileBlockFsAdapter fileBlockFsAdapter = new FileBlockFsAdapter(null, null, null, null, shellBridge$$ExternalSyntheticLambda2, 15);
        companion.getClass();
        HashMap map = new HashMap();
        Recomposer$$ExternalSyntheticLambda4 recomposer$$ExternalSyntheticLambda4 = new Recomposer$$ExternalSyntheticLambda4((byte) 18);
        recomposer$$ExternalSyntheticLambda4.f$0 = map;
        recomposer$$ExternalSyntheticLambda4.f$1 = shellBridge$$ExternalSyntheticLambda1;
        VarHandle.storeStoreFence();
        Regex regex = DeviceIdentityResolver.GETPROP_LINE_REGEX;
        String string = StringsKt.trim((String) recomposer$$ExternalSyntheticLambda4.invoke("ro.boot.prjname")).toString();
        if (string.length() <= 0) {
            String string2 = StringsKt.trim((String) recomposer$$ExternalSyntheticLambda4.invoke("ro.vivo.hardware.version")).toString();
            if (string2.length() == 0) {
                string2 = StringsKt.trim((String) recomposer$$ExternalSyntheticLambda4.invoke("ro.hardware.bbk")).toString();
            }
            String str2 = string2;
            String string3 = StringsKt.trim((String) recomposer$$ExternalSyntheticLambda4.invoke("ro.product.model")).toString();
            String string4 = StringsKt.trim((String) recomposer$$ExternalSyntheticLambda4.invoke("ro.boot.ota_overlay_parts")).toString();
            String string5 = StringsKt.trim((String) recomposer$$ExternalSyntheticLambda4.invoke("ro.boot.oem_name")).toString();
            if (string5.length() == 0) {
                string5 = StringsKt.trim((String) recomposer$$ExternalSyntheticLambda4.invoke("ro.vivo.oem.name")).toString();
            }
            String str3 = string5;
            if (str2.length() == 0) {
                String string6 = StringsKt.trim((String) recomposer$$ExternalSyntheticLambda4.invoke("ro.vivo.product.model")).toString();
                if (string6.length() == 0) {
                    string6 = StringsKt.trim((String) recomposer$$ExternalSyntheticLambda4.invoke("ro.vivo.system.product.model")).toString();
                }
                str = string6;
            } else {
                str = "";
            }
            string = DeviceIdentityResolver.resolveVivoProjectInternal(str2, str, string3, string4, str3, false);
            if (string.length() <= 0) {
                string = StringsKt.trim((String) recomposer$$ExternalSyntheticLambda4.invoke("ro.separate.soft")).toString();
                if (string.length() <= 0 || DeviceIdentityResolver.globalDeviceByFingerprint((String) recomposer$$ExternalSyntheticLambda4.invoke("ro.build.fingerprint")) != null) {
                    string = "";
                }
            }
        }
        Iterator it = OemModelsKt.oemModels.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((OemModel) next).projects.contains(string));
        OemModel oemModel = (OemModel) next;
        if (oemModel == null) {
            Util$$ExternalSyntheticLambda2.m$1("engine_package_device");
            return null;
        }
        SuperLayoutProbe.Result resultProbe = SuperLayoutProbe.probe(fileBlockFsAdapter, oemModel);
        String string7 = new JSONObject().put("sourceFingerprint", recomposer$$ExternalSyntheticLambda4.invoke("ro.build.fingerprint")).putOpt("diskBytes", resultProbe.diskBytes).putOpt("superBytes", resultProbe.superBytes).toString();
        string7.getClass();
        return string7;
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public String factoryIdentityEvidence(String str) {
        str.getClass();
        RomProfile romProfileDeployedRuntimeProfile = deployedRuntimeProfile();
        if (!romProfileDeployedRuntimeProfile.getKeepLab()) {
            Util$$ExternalSyntheticLambda2.m$1("Factory proof requires the signed lab profile");
            return null;
        }
        String string = StringsKt.trim(exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/getprop", "ro.boot.prjname"}), 5L, null, 4, null)).toString();
        ShellBridge$$ExternalSyntheticLambda18 shellBridge$$ExternalSyntheticLambda18 = new ShellBridge$$ExternalSyntheticLambda18((byte) 0);
        shellBridge$$ExternalSyntheticLambda18.f$0 = romProfileDeployedRuntimeProfile;
        shellBridge$$ExternalSyntheticLambda18.f$1 = string;
        shellBridge$$ExternalSyntheticLambda18.f$2 = str;
        VarHandle.storeStoreFence();
        Object objWithFactoryKeyMintRetry = withFactoryKeyMintRetry(shellBridge$$ExternalSyntheticLambda18);
        objWithFactoryKeyMintRetry.getClass();
        return (String) objWithFactoryKeyMintRetry;
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public String finishKeepBoot(String str) {
        str.getClass();
        String strJob = job(str);
        if (!deployedRuntimeProfile().getKeepLab() || !Intrinsics.areEqual(getDeployedPhase(), "postboot") || !existingRootReady()) {
            Util$$ExternalSyntheticLambda2.m$1("Check failed.");
            return null;
        }
        Companion.getClass();
        List list = PrivilegedRootTransport.TCP_CLIENTS;
        return root(ObjectListKt$$ExternalSyntheticOutline0.m(Trace.quote(CORE), " postboot-prepare ", Companion.quote(strJob)), 240L);
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public boolean fullRootAvailable() {
        PrivilegedRootTransport privilegedRootTransport = this.rootTransport;
        if (!privilegedRootTransport.rootOverTcp ? privilegedRootTransport.probeLocalRoot(true) : privilegedRootTransport.probeTcpAgent(true)) {
            return true;
        }
        if (privilegedRootTransport.rootOverTcp && privilegedRootTransport.probeLocalRoot(true)) {
            privilegedRootTransport.rootOverTcp = false;
            return true;
        }
        if (privilegedRootTransport.rootOverTcp || !privilegedRootTransport.probeTcpAgent(true)) {
            return false;
        }
        privilegedRootTransport.rootOverTcp = true;
        return true;
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public boolean hasRecoveryKey() {
        boolean zContainsAlias;
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            synchronized (SimUpgrade.INSTANCE$1) {
                zContainsAlias = SimUpgrade.store().containsAlias("com.devsync.app.access-recovery.v1");
            }
            Binder.restoreCallingIdentity(jClearCallingIdentity);
            return zContainsAlias;
        } catch (Throwable th) {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
            throw th;
        }
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public String identity() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("uid", Process.myUid()).put("pid", Process.myPid()).put("apk", this.apk).put("protocol", 4);
        Regex regex = SessionLedger.HEX64;
        JSONObject jSONObjectPut2 = jSONObjectPut.put("bootStamp", SessionLedger.currentBootStamp());
        PrivilegedRootTransport privilegedRootTransport = this.rootTransport;
        String string = jSONObjectPut2.put("rootPending", (privilegedRootTransport.getAttemptPending() || BundleKt.lockHeld(new File((File) privilegedRootTransport.port.readyAsyncCalls, ".cmtoppo-root.lock")) || ((ShellBridge) privilegedRootTransport.port.runningSyncCalls).ghostkeyRunning()) && !privilegedRootTransport.isReady()).put("deployedPhase", getDeployedPhase()).put("readOnlyObserver", Intrinsics.areEqual(getDeployedPhase(), "observe-worker") || Intrinsics.areEqual(getDeployedPhase(), "boot-check")).put("profileHash", getDeployedProfile()).put("rootHash", getDeployedRootHash()).put("helperHash", getDeployedHelperHash()).toString();
        string.getClass();
        return string;
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public String inspectCompatibility(String str) {
        str.getClass();
        String strJob = job(str);
        if (!deployedRuntimeProfile().getKeepLab()) {
            Util$$ExternalSyntheticLambda2.m$1("Executor protocol 2 required");
            return null;
        }
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            OtaBlock.requireNoPendingStagedSessions();
            Binder.restoreCallingIdentity(jClearCallingIdentity);
            Companion.getClass();
            List list = PrivilegedRootTransport.TCP_CLIENTS;
            return root(ObjectListKt$$ExternalSyntheticOutline0.m(Trace.quote(CORE), " inspect ", Companion.quote(strJob)), REBOOT_TIMEOUT_SECONDS);
        } catch (Throwable th) {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
            throw th;
        }
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public String observeEngineProgress() {
        Object objCreateFailure;
        Object objCreateFailure2;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.engineLivePolledAt = jElapsedRealtime;
        synchronized (this.engineObserverLock) {
            try {
                Process process = this.engineObserverProcess;
                byte b = 1;
                if ((process == null || !process.isAlive()) && new File("/system/bin/update_engine_client").isFile()) {
                    try {
                        objCreateFailure = new ProcessBuilder("/system/bin/runcon", "u:r:shell:s0", "/system/bin/update_engine_client", "--follow").redirectErrorStream(true).start();
                    } catch (Throwable th) {
                        objCreateFailure = ResultKt.createFailure(th);
                    }
                    Object obj = null;
                    if (objCreateFailure instanceof Result.Failure) {
                        objCreateFailure = null;
                    }
                    Process process2 = (Process) objCreateFailure;
                    if (process2 == null) {
                        try {
                            objCreateFailure2 = new ProcessBuilder("/system/bin/update_engine_client", "--follow").redirectErrorStream(true).start();
                        } catch (Throwable th2) {
                            objCreateFailure2 = ResultKt.createFailure(th2);
                        }
                        if (!(objCreateFailure2 instanceof Result.Failure)) {
                            obj = objCreateFailure2;
                        }
                        process2 = (Process) obj;
                    }
                    if (process2 != null) {
                        this.engineObserverProcess = process2;
                        ShellBridge$$ExternalSyntheticLambda10 shellBridge$$ExternalSyntheticLambda10 = new ShellBridge$$ExternalSyntheticLambda10((byte) 0);
                        shellBridge$$ExternalSyntheticLambda10.f$0 = process2;
                        shellBridge$$ExternalSyntheticLambda10.f$1 = this;
                        VarHandle.storeStoreFence();
                        Thread thread = new Thread(shellBridge$$ExternalSyntheticLambda10, "cmt-ue-progress");
                        thread.setDaemon(true);
                        thread.start();
                        ShellBridge$$ExternalSyntheticLambda10 shellBridge$$ExternalSyntheticLambda11 = new ShellBridge$$ExternalSyntheticLambda10(b);
                        shellBridge$$ExternalSyntheticLambda11.f$0 = process2;
                        shellBridge$$ExternalSyntheticLambda11.f$1 = this;
                        VarHandle.storeStoreFence();
                        Thread thread2 = new Thread(shellBridge$$ExternalSyntheticLambda11, "cmt-ue-progress-watchdog");
                        thread2.setDaemon(true);
                        thread2.start();
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        String string = new JSONObject().put("status", this.engineLiveStatus).put("progress", this.engineLiveFraction >= 0.0f ? Double.valueOf(this.engineLiveFraction) : JSONObject.NULL).put("ageMs", this.engineLiveUpdatedAt > 0 ? jElapsedRealtime - this.engineLiveUpdatedAt : -1L).toString();
        string.getClass();
        return string;
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public String observeKeepBoot(String str) throws JSONException {
        Object objCreateFailure;
        JSONObject jSONObject;
        Object objCreateFailure2;
        Object objCreateFailure3;
        Object objCreateFailure4;
        Object objCreateFailure5;
        String str2;
        str.getClass();
        String strJob = job(str);
        RomProfile romProfileDeployedRuntimeProfile = deployedRuntimeProfile();
        boolean keepLab = romProfileDeployedRuntimeProfile.getKeepLab();
        JSONObject jSONObject2 = romProfileDeployedRuntimeProfile.cloneUserPolicy;
        if (!keepLab) {
            Util$$ExternalSyntheticLambda2.m$1("Check failed.");
            return null;
        }
        if (!existingRootReady()) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_POSTBOOT_UNOBSERVED: privileged reader is unavailable");
            return null;
        }
        if (jSONObject2 == null && !romProfileDeployedRuntimeProfile.getTargetBootArt()) {
            Companion.getClass();
            List list = PrivilegedRootTransport.TCP_CLIENTS;
            return root(ObjectListKt$$ExternalSyntheticOutline0.m(Trace.quote(CORE), " postboot ", Companion.quote(strJob)), REBOOT_TIMEOUT_SECONDS);
        }
        if (romProfileDeployedRuntimeProfile.recoveryPolicy != null) {
            try {
                Companion.getClass();
                List list2 = PrivilegedRootTransport.TCP_CLIENTS;
                objCreateFailure = new JSONObject(root(Trace.quote(CORE) + " recovery-status " + Companion.quote(strJob), REBOOT_TIMEOUT_SECONDS));
            } catch (Throwable th) {
                objCreateFailure = ResultKt.createFailure(th);
            }
            if (objCreateFailure instanceof Result.Failure) {
                objCreateFailure = null;
            }
            jSONObject = (JSONObject) objCreateFailure;
        } else {
            jSONObject = null;
        }
        if (jSONObject != null) {
            Companion companion = Companion;
            String str3 = this.apk;
            companion.getClass();
            try {
                objCreateFailure5 = new JSONObject(root(ObjectListKt$$ExternalSyntheticOutline0.m("CLASSPATH=", Companion.quote(str3), " /system/bin/runcon u:r:system_server:s0 /system/bin/app_process /system/bin com.xuannguyen.cmtoppo.core.OtaRecoveryMain inspect"), 30L));
            } catch (Throwable th2) {
                objCreateFailure5 = ResultKt.createFailure(th2);
            }
            if (objCreateFailure5 instanceof Result.Failure) {
                objCreateFailure5 = null;
            }
            JSONObject jSONObject3 = (JSONObject) objCreateFailure5;
            Object objOpt = jSONObject3 != null ? jSONObject3.opt("isCheckpointing") : null;
            if (Intrinsics.areEqual(objOpt, Boolean.TRUE)) {
                str2 = "ACTIVE";
            } else {
                str2 = Intrinsics.areEqual(objOpt, Boolean.FALSE) ? "NO_ACTIVE_CHECKPOINT" : "UNOBSERVED";
            }
            jSONObject.put("userdataCheckpoint", str2);
            jSONObject.put("checkpointCommit", "UNOBSERVED");
        }
        boolean zContains = CollectionsKt.contains(ArraysKt.toSet(new String[]{"SOURCE_BOOTED_DATA_PENDING", "RECONCILE_REQUIRED"}), jSONObject != null ? jSONObject.optString("outcome") : null);
        try {
            if (zContains) {
                JSONObject jSONObjectPut = new JSONObject().put("profileSha256", romProfileDeployedRuntimeProfile.hash).put("contractSha256", romProfileDeployedRuntimeProfile.effectiveContractHash);
                jSONObject.getClass();
                objCreateFailure2 = jSONObjectPut.put("planSha256", jSONObject.getString("planSha256")).put("checks", new JSONObject());
            } else {
                Companion.getClass();
                List list3 = PrivilegedRootTransport.TCP_CLIENTS;
                objCreateFailure2 = new JSONObject(root(Trace.quote(CORE) + " postboot " + Companion.quote(strJob), REBOOT_TIMEOUT_SECONDS));
            }
        } catch (Throwable th3) {
            objCreateFailure2 = ResultKt.createFailure(th3);
        }
        Throwable thM691exceptionOrNullimpl = Result.m691exceptionOrNullimpl(objCreateFailure2);
        if (thM691exceptionOrNullimpl != null) {
            JSONObject jSONObjectPut2 = new JSONObject().put("checks", new JSONObject());
            List list4 = ErrorReport.files;
            String message = thM691exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "";
            }
            objCreateFailure2 = jSONObjectPut2.put("observationError", StringsKt.take(1024, ErrorReport.redact$app(message)));
        }
        JSONObject jSONObject4 = (JSONObject) objCreateFailure2;
        if (jSONObject != null) {
            jSONObject4.put("recovery", jSONObject);
        }
        if (romProfileDeployedRuntimeProfile.getTargetBootArt() && !zContains) {
            Companion companion2 = Companion;
            String str4 = this.apk;
            companion2.getClass();
            try {
                objCreateFailure4 = new JSONObject(root(ErrorCode$EnumUnboxingLocalUtility.m("CLASSPATH=", Companion.quote(str4), " /system/bin/runcon u:r:shell:s0 /system/bin/app_process /system/bin com.xuannguyen.cmtoppo.core.ArtRuntimeMain observe ", Companion.quote(strJob)), 120L));
            } catch (Throwable th4) {
                objCreateFailure4 = ResultKt.createFailure(th4);
            }
            if (!(objCreateFailure4 instanceof Result.Failure)) {
                jSONObject4.put("art", (JSONObject) objCreateFailure4);
            }
            Throwable thM691exceptionOrNullimpl2 = Result.m691exceptionOrNullimpl(objCreateFailure4);
            if (thM691exceptionOrNullimpl2 != null) {
                List list5 = ErrorReport.files;
                String message2 = thM691exceptionOrNullimpl2.getMessage();
                if (message2 == null) {
                    message2 = "";
                }
                jSONObject4.put("artError", StringsKt.take(1024, ErrorReport.redact$app(message2)));
            }
        }
        if (jSONObject2 == null) {
            String string = jSONObject4.toString();
            string.getClass();
            return string;
        }
        Companion companion3 = Companion;
        String str5 = this.apk;
        companion3.getClass();
        try {
            objCreateFailure3 = new JSONObject(root(ErrorCode$EnumUnboxingLocalUtility.m("CLASSPATH=", Companion.quote(str5), " /system/bin/runcon u:r:shell:s0 /system/bin/app_process /system/bin com.xuannguyen.cmtoppo.core.KeepUsersMain observe ", Companion.quote(strJob)), 120L));
        } catch (Throwable th5) {
            objCreateFailure3 = ResultKt.createFailure(th5);
        }
        if (!(objCreateFailure3 instanceof Result.Failure)) {
            jSONObject4.put("users", (JSONObject) objCreateFailure3);
        }
        Throwable thM691exceptionOrNullimpl3 = Result.m691exceptionOrNullimpl(objCreateFailure3);
        if (thM691exceptionOrNullimpl3 != null) {
            List list6 = ErrorReport.files;
            String message3 = thM691exceptionOrNullimpl3.getMessage();
            jSONObject4.put("usersError", StringsKt.take(1024, ErrorReport.redact$app(message3 != null ? message3 : "")));
        }
        String string2 = jSONObject4.toString();
        string2.getClass();
        return string2;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0280 A[Catch: all -> 0x003e, Exception -> 0x009c, TryCatch #0 {Exception -> 0x009c, blocks: (B:15:0x0041, B:22:0x0062, B:27:0x006f, B:32:0x007b, B:36:0x00a0, B:38:0x00c8, B:40:0x00cc, B:44:0x00e0, B:46:0x00fa, B:48:0x010b, B:50:0x0118, B:56:0x0130, B:60:0x014b, B:64:0x0165, B:69:0x0177, B:72:0x018a, B:74:0x01b2, B:76:0x01b7, B:78:0x01c7, B:80:0x01e9, B:83:0x0206, B:90:0x0249, B:97:0x026a, B:99:0x026e, B:104:0x027a, B:106:0x0280, B:109:0x0286, B:111:0x028a, B:115:0x02a7, B:120:0x02b0, B:122:0x02b4, B:124:0x02bf, B:93:0x024f, B:96:0x0255, B:84:0x020e, B:86:0x0237, B:88:0x0242, B:75:0x01b5, B:71:0x017d, B:67:0x016f, B:63:0x0155, B:59:0x013b, B:125:0x02d7, B:126:0x02de, B:18:0x004c, B:20:0x0056, B:127:0x02df, B:128:0x02e6), top: B:137:0x0041, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x0283  */
    /* JADX WARN: Code duplicated, block: B:109:0x0286 A[Catch: all -> 0x003e, Exception -> 0x009c, TryCatch #0 {Exception -> 0x009c, blocks: (B:15:0x0041, B:22:0x0062, B:27:0x006f, B:32:0x007b, B:36:0x00a0, B:38:0x00c8, B:40:0x00cc, B:44:0x00e0, B:46:0x00fa, B:48:0x010b, B:50:0x0118, B:56:0x0130, B:60:0x014b, B:64:0x0165, B:69:0x0177, B:72:0x018a, B:74:0x01b2, B:76:0x01b7, B:78:0x01c7, B:80:0x01e9, B:83:0x0206, B:90:0x0249, B:97:0x026a, B:99:0x026e, B:104:0x027a, B:106:0x0280, B:109:0x0286, B:111:0x028a, B:115:0x02a7, B:120:0x02b0, B:122:0x02b4, B:124:0x02bf, B:93:0x024f, B:96:0x0255, B:84:0x020e, B:86:0x0237, B:88:0x0242, B:75:0x01b5, B:71:0x017d, B:67:0x016f, B:63:0x0155, B:59:0x013b, B:125:0x02d7, B:126:0x02de, B:18:0x004c, B:20:0x0056, B:127:0x02df, B:128:0x02e6), top: B:137:0x0041, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x0289  */
    /* JADX WARN: Code duplicated, block: B:113:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:114:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:119:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:122:0x02b4 A[Catch: all -> 0x003e, Exception -> 0x009c, TryCatch #0 {Exception -> 0x009c, blocks: (B:15:0x0041, B:22:0x0062, B:27:0x006f, B:32:0x007b, B:36:0x00a0, B:38:0x00c8, B:40:0x00cc, B:44:0x00e0, B:46:0x00fa, B:48:0x010b, B:50:0x0118, B:56:0x0130, B:60:0x014b, B:64:0x0165, B:69:0x0177, B:72:0x018a, B:74:0x01b2, B:76:0x01b7, B:78:0x01c7, B:80:0x01e9, B:83:0x0206, B:90:0x0249, B:97:0x026a, B:99:0x026e, B:104:0x027a, B:106:0x0280, B:109:0x0286, B:111:0x028a, B:115:0x02a7, B:120:0x02b0, B:122:0x02b4, B:124:0x02bf, B:93:0x024f, B:96:0x0255, B:84:0x020e, B:86:0x0237, B:88:0x0242, B:75:0x01b5, B:71:0x017d, B:67:0x016f, B:63:0x0155, B:59:0x013b, B:125:0x02d7, B:126:0x02de, B:18:0x004c, B:20:0x0056, B:127:0x02df, B:128:0x02e6), top: B:137:0x0041, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x02be  */
    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized String observeRetainedWorker(String str, String str2, String str3, int i) {
        String string;
        RuntimePackage runtimePackageVerify;
        RomProfile romProfileAuthenticatedProfile;
        String str4;
        RuntimePackage runtimePackage;
        String string2;
        boolean z;
        boolean z2;
        String str5;
        String str6;
        N6RootLifecycle.Paths pathsResolvePaths;
        String str7;
        File file;
        byte[] bArr;
        String str8;
        String str9;
        str.getClass();
        str2.getClass();
        str3.getClass();
        String strJob = job(str);
        if (Intrinsics.areEqual(getDeployedJob(), strJob) && !StringsKt.isBlank(getDeployedProfile()) && !Intrinsics.areEqual(getDeployedPhase(), "observe-worker")) {
            return workerStatus(strJob);
        }
        try {
            if (getDeployedJob().length() != 0 && (!Intrinsics.areEqual(getDeployedJob(), strJob) || !Intrinsics.areEqual(getDeployedPhase(), "observe-worker"))) {
                throw new IllegalStateException("CMT_WORKER_OTHER_DEPLOYMENT");
            }
            if (getRootAttemptPending() || i < 0 || i >= 4194305) {
                throw new IllegalStateException("Check failed.");
            }
            String str10 = !StringsKt.isBlank(str2) ? str2 : null;
            if (str10 != null) {
                Regex regex = RuntimePackage.RELEASE_LABEL;
                byte[] bArrDecode = Base64.getDecoder().decode(BuildConfig.RUNTIME_PUBLIC_KEY);
                bArrDecode.getClass();
                byte[] bArrDecode2 = Base64.getDecoder().decode(BuildConfig.LICENSE_PUBLIC_KEY);
                bArrDecode2.getClass();
                runtimePackageVerify = Trace.verify(str10, bArrDecode, bArrDecode2);
            } else {
                runtimePackageVerify = null;
            }
            Regex regex2 = RetainedWorker.HEX_64;
            byte[] bArr2 = RetainedWorker.read(new File(BASE, "license.wire"), 2048);
            byte[] bArr3 = RetainedWorker.read(new File(BASE, "license.sig"), 512);
            License license = new License(bArr2, bArr3);
            if (runtimePackageVerify == null && ((runtimePackageVerify = this.trustedRuntime) == null || !Intrinsics.areEqual(runtimePackageVerify.getProfile().hash, license.fields.get(2)))) {
                runtimePackageVerify = null;
            }
            String name = new File(strJob).getName();
            name.getClass();
            String strLeasePrefix = RetainedWorker.leasePrefix(license, name, runtimePackageVerify);
            boolean z3 = !strLeasePrefix.equals("license") && !new File(BASE, strLeasePrefix.concat(".wire")).exists() && Intrinsics.areEqual(license.fields.get(4), name) && Intrinsics.areEqual(license.fields.get(8), "root");
            if (z3) {
                strLeasePrefix = "license";
            }
            String str11 = strLeasePrefix;
            if (!str11.equals("license")) {
                bArr2 = RetainedWorker.read(new File(BASE, str11.concat(".wire")), 2048);
            }
            byte[] bArr4 = bArr2;
            if (!str11.equals("license")) {
                bArr3 = RetainedWorker.read(new File(BASE, str11.concat(".sig")), 512);
            }
            byte[] bArr5 = bArr3;
            if (!str11.equals("license")) {
                license = new License(bArr4, bArr5);
            }
            License license2 = license;
            if (runtimePackageVerify == null || (romProfileAuthenticatedProfile = runtimePackageVerify.getProfile()) == null) {
                romProfileAuthenticatedProfile = authenticatedProfile((String) license2.fields.get(2));
            }
            String strSha256 = RomProfileKt.sha256(RetainedWorker.read(new File(CORE), 4194304));
            UeCatalog.KernelRoot kernelRootTrustedUeRoot = trustedUeRoot(new File(strJob), romProfileAuthenticatedProfile.deviceId, (String) license2.fields.get(9));
            String str12 = kernelRootTrustedUeRoot != null ? kernelRootTrustedUeRoot.rootSha256 : romProfileAuthenticatedProfile.rootHash;
            Pair pairDecodePlanSpec = RetainedWorker.decodePlanSpec(str3);
            String str13 = (String) pairDecodePlanSpec.first;
            String str14 = (String) pairDecodePlanSpec.second;
            if (z3) {
                byte[] bArrDecode3 = Base64.getDecoder().decode(BuildConfig.LICENSE_PUBLIC_KEY);
                bArrDecode3.getClass();
                String str15 = romProfileAuthenticatedProfile.hash;
                str4 = str12;
                String strDeviceBinding = deviceBinding();
                long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                if (kernelRootTrustedUeRoot != null) {
                    str9 = kernelRootTrustedUeRoot.rootSha256;
                    str8 = str15;
                    bArr = bArrDecode3;
                } else {
                    bArr = bArrDecode3;
                    str8 = str15;
                    str9 = null;
                }
                RetainedWorker.verifyPreAdmissionRoot(license2, bArr, str8, strDeviceBinding, name, str14, str4, strSha256, jCurrentTimeMillis, runtimePackageVerify, str9);
                runtimePackage = runtimePackageVerify;
                bArr4 = bArr4;
            } else {
                kernelRootTrustedUeRoot = kernelRootTrustedUeRoot;
                str4 = str12;
                RuntimePackage runtimePackage2 = runtimePackageVerify;
                romProfileAuthenticatedProfile = romProfileAuthenticatedProfile;
                byte[] bArrDecode4 = Base64.getDecoder().decode(BuildConfig.LICENSE_PUBLIC_KEY);
                bArrDecode4.getClass();
                RetainedWorker.verify(license2, bArrDecode4, romProfileAuthenticatedProfile.hash, deviceBinding(), name, str13, str4, strSha256, System.currentTimeMillis() / 1000, runtimePackage2, kernelRootTrustedUeRoot != null ? kernelRootTrustedUeRoot.rootSha256 : null);
                runtimePackage = runtimePackage2;
            }
            if (kernelRootTrustedUeRoot != null) {
                string2 = kernelRootTrustedUeRoot.rootKind;
            } else {
                string2 = runtimePackage != null ? runtimePackage.rootKind : null;
                if (string2 == null) {
                    string2 = new JSONObject(new String(romProfileAuthenticatedProfile.raw, Charsets.UTF_8)).getString("rootKind");
                }
            }
            String str16 = string2;
            Regex regex3 = N6RootLifecycle.NC_SOCKET_SU_REGEX;
            if (kernelRootTrustedUeRoot != null) {
                z = true;
                if (kernelRootTrustedUeRoot.singleFirePerBoot) {
                    z2 = true;
                }
                boolean zIsSingleFirePerBoot = N6RootLifecycle.isSingleFirePerBoot(str4, z2);
                if (kernelRootTrustedUeRoot != null) {
                    str5 = kernelRootTrustedUeRoot.n6WorkDir;
                } else {
                    str5 = null;
                }
                if (kernelRootTrustedUeRoot != null) {
                    str6 = kernelRootTrustedUeRoot.n6SuPath;
                } else {
                    str6 = null;
                }
                pathsResolvePaths = N6RootLifecycle.resolvePaths(str16, str4, str5, str6);
                this.trustedRuntime = runtimePackage;
                this.observerPid = i;
                this.observerWireHash = RomProfileKt.sha256(bArr4);
                this.observerSignatureHash = RomProfileKt.sha256(bArr5);
                this.observerLeasePrefix = str11;
                if (z3) {
                    str7 = "root";
                } else {
                    str7 = "";
                }
                this.observerObservedPhase = str7;
                if (z3 || !zIsSingleFirePerBoot) {
                    z = false;
                }
                this.observerSingleFirePerBoot = z;
                if (z3) {
                    file = new File(pathsResolvePaths.workDir, "boot_id");
                } else {
                    file = null;
                }
                this.observerNativeBootFile = file;
                PrivilegedRootTransport privilegedRootTransport = this.rootTransport;
                String str17 = romProfileAuthenticatedProfile.hash;
                str16.getClass();
                privilegedRootTransport.attachRetainedObserver(strJob, str17, str4, strSha256, str16, romProfileAuthenticatedProfile.isVivo());
                string = workerStatus(strJob);
                return string;
            }
            z = true;
            z2 = false;
            boolean zIsSingleFirePerBoot2 = N6RootLifecycle.isSingleFirePerBoot(str4, z2);
            if (kernelRootTrustedUeRoot != null) {
                str5 = kernelRootTrustedUeRoot.n6WorkDir;
            } else {
                str5 = null;
            }
            if (kernelRootTrustedUeRoot != null) {
                str6 = kernelRootTrustedUeRoot.n6SuPath;
            } else {
                str6 = null;
            }
            pathsResolvePaths = N6RootLifecycle.resolvePaths(str16, str4, str5, str6);
            this.trustedRuntime = runtimePackage;
            this.observerPid = i;
            this.observerWireHash = RomProfileKt.sha256(bArr4);
            this.observerSignatureHash = RomProfileKt.sha256(bArr5);
            this.observerLeasePrefix = str11;
            if (z3) {
                str7 = "root";
            } else {
                str7 = "";
            }
            this.observerObservedPhase = str7;
            if (z3) {
                z = false;
            } else {
                z = false;
            }
            this.observerSingleFirePerBoot = z;
            if (z3) {
                file = new File(pathsResolvePaths.workDir, "boot_id");
            } else {
                file = null;
            }
            this.observerNativeBootFile = file;
            PrivilegedRootTransport privilegedRootTransport2 = this.rootTransport;
            String str18 = romProfileAuthenticatedProfile.hash;
            str16.getClass();
            privilegedRootTransport2.attachRetainedObserver(strJob, str18, str4, strSha256, str16, romProfileAuthenticatedProfile.isVivo());
            string = workerStatus(strJob);
            return string;
        } catch (Exception e) {
            JSONObject jSONObjectPut = new JSONObject().put("state", "UNKNOWN").put("cause", "RETAINED_OBSERVER_UNAVAILABLE");
            List list = ErrorReport.files;
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            string = jSONObjectPut.put("detail", StringsKt.take(1500, ErrorReport.redact$app(message))).toString();
            string.getClass();
        }
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge.Stub, android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws Exception {
        boolean zOnTransact;
        parcel.getClass();
        try {
            if (Binder.getCallingUid() != this.ownerUid) {
                throw new SecurityException("Caller is not CMT Oppo");
            }
            HistoricalSessionPolicy historicalSessionPolicy = HistoricalSessionPolicy.INSTANCE;
            if (!HistoricalSessionPolicy.isBinderTransactionAllowedForPhase(i, getDeployedPhase())) {
                throw new IllegalStateException("CMT_BOOT_CHECK_READ_ONLY");
            }
            if (Intrinsics.areEqual(getDeployedPhase(), "observe-worker") && !RetainedWorker.transactionAllowed(i)) {
                throw new IllegalStateException("CMT_WORKER_OBSERVER_READ_ONLY");
            }
            synchronized (this.lifetime) {
                if (this.retiring) {
                    throw new IllegalStateException("Service is being updated");
                }
                this.calls++;
            }
            try {
                if (RetainedWorker.transactionAllowed(i)) {
                    zOnTransact = super.onTransact(i, parcel, parcel2, i2);
                } else {
                    synchronized (this) {
                        if (Intrinsics.areEqual(getDeployedPhase(), "observe-worker")) {
                            throw new IllegalStateException("CMT_WORKER_OBSERVER_READ_ONLY");
                        }
                        if (!HistoricalSessionPolicy.isBinderTransactionAllowedForPhase(i, getDeployedPhase())) {
                            throw new IllegalStateException("CMT_BOOT_CHECK_READ_ONLY");
                        }
                        zOnTransact = super.onTransact(i, parcel, parcel2, i2);
                    }
                }
                synchronized (this.lifetime) {
                    this.calls--;
                }
                return zOnTransact;
            } catch (Throwable th) {
                synchronized (this.lifetime) {
                    this.calls--;
                    throw th;
                }
            }
        } catch (Exception e) {
            if ((e instanceof RuntimeException) || (e instanceof RemoteException)) {
                throw e;
            }
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            throw new IllegalStateException(message, e);
        } catch (LinkageError e2) {
            throw new IllegalStateException(ErrorCode$EnumUnboxingLocalUtility.m("CMT_SHELL_CODE_LOAD_FAILED: ", e2.getClass().getSimpleName(), ": ", e2.getMessage()), e2);
        }
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized ParcelFileDescriptor openEvacuatedRom(String str, long j) {
        Object objCreateFailure;
        str.getClass();
        Pattern patternCompile = Pattern.compile("[a-f0-9]{64}");
        patternCompile.getClass();
        if (!patternCompile.matcher(str).matches() || j <= 0) {
            return null;
        }
        try {
            objCreateFailure = ensureStagingDir("rom");
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = null;
        }
        File file = (File) objCreateFailure;
        if (file == null) {
            return null;
        }
        File file2 = new File(file, str.concat(".zip"));
        if (Files.notExists(file2.toPath(), LinkOption.NOFOLLOW_LINKS)) {
            return null;
        }
        StructStat structStatLstat = Os.lstat(file2.getPath());
        if (OsConstants.S_ISREG(structStatLstat.st_mode) && structStatLstat.st_uid == 2000 && structStatLstat.st_size == j) {
            return ParcelFileDescriptor.open(file2, 268435456);
        }
        return null;
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public String operationQuery(String str) {
        str.getClass();
        String strJob = job(str);
        if (!deployedRuntimeProfile().getKeepLab()) {
            Util$$ExternalSyntheticLambda2.m$1("Executor protocol 2 required");
            return null;
        }
        Companion.getClass();
        List list = PrivilegedRootTransport.TCP_CLIENTS;
        return root(ObjectListKt$$ExternalSyntheticOutline0.m(Trace.quote(CORE), " operation-query ", Companion.quote(strJob)), 15L);
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized String photosAiLabelStatus() throws Throwable {
        ShellBridge shellBridge;
        String string;
        try {
            try {
                try {
                    JSONObject jSONObject = new JSONObject(exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/sh", "-c", photosAiLabelCommand("status")}), 20L, null, 4, null));
                    Integer intOrNull = StringsKt__StringsJVMKt.toIntOrNull(StringsKt.trim(exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/cmd", "settings", "get", "global", "boot_count"}), 5L, null, 4, null)).toString());
                    jSONObject.put("bootCount", intOrNull != null ? intOrNull.intValue() : -1);
                    jSONObject.put("rootReady", (jSONObject.optBoolean("supported") || jSONObject.optBoolean("installed")) && !getRootAttemptPending() && existingRootReady());
                    string = jSONObject.toString();
                    string.getClass();
                } catch (Throwable th) {
                    th = th;
                    shellBridge = this;
                    Throwable th2 = th;
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            shellBridge = this;
        }
        return string;
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public String plan(String str) throws Throwable {
        String strConcat;
        String str2;
        ShellBridge shellBridge = this;
        str.getClass();
        String strJob = job(str);
        RomProfile romProfileDeployedRuntimeProfile = shellBridge.deployedRuntimeProfile();
        HistoricalSessionPolicy historicalSessionPolicy = HistoricalSessionPolicy.INSTANCE;
        String str3 = shellBridge.apk;
        strJob.getClass();
        str3.getClass();
        romProfileDeployedRuntimeProfile.getClass();
        String name = new File(strJob).getName();
        name.getClass();
        String str4 = romProfileDeployedRuntimeProfile.hash;
        if (SimUpgrade.applies(name, str4)) {
            plan$lambda$183(shellBridge, strJob);
            if (Intrinsics.areEqual(new File(strJob).getName(), "4e0ebb8e-e566-488d-a872-2c817b0a3f15")) {
                String strQuote = Pattern.quote(BuildConfig.APPLICATION_ID);
                strQuote.getClass();
                Pattern patternCompile = Pattern.compile("/data/(user/0|data)/" + strQuote + "/no_backup/jobs/[a-f0-9-]{36}");
                patternCompile.getClass();
                if (patternCompile.matcher(strJob).matches()) {
                    Companion.getClass();
                    List list = PrivilegedRootTransport.TCP_CLIENTS;
                    String strQuote2 = Trace.quote(str3);
                    String strQuote3 = Trace.quote(str3);
                    String strQuote4 = Trace.quote(strJob);
                    StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("\n            (\n                set -eu\n                test -f /data/local/tmp/.cmtoppo.lock && test ! -L /data/local/tmp/.cmtoppo.lock\n                exec 8<> /data/local/tmp/.cmtoppo.lock\n                /system/bin/flock -n 0 <&8\n                test \"$(getprop init.svc.update_engine)\" = running\n                state=$(/system/bin/timeout 3 /system/bin/runcon u:r:shell:s0 /system/bin/update_engine_client --follow 2>&1 || true)\n                printf '%s\\n' \"$state\" | grep -Fq 'onStatusUpdate(UPDATE_STATUS_IDLE (0),'\n                if printf '%s\\n' \"$state\" | grep -F 'onStatusUpdate(' | grep -Fv 'onStatusUpdate(UPDATE_STATUS_IDLE (0),'; then exit 1; fi\n                CLASSPATH=", strQuote2, " /system/bin/runcon u:r:shell:s0 /system/bin/app_process /system/bin com.xuannguyen.cmtoppo.core.OtaBlock staged-check\n                CLASSPATH=", strQuote3, " /system/bin/runcon u:r:shell:s0 /system/bin/app_process /system/bin com.xuannguyen.cmtoppo.core.KeepUsersMain prepare-refresh ");
                    sbM3m.append(strQuote4);
                    sbM3m.append("\n            )\n        ");
                    String strPlan$lambda$184 = plan$lambda$184(shellBridge, StringsKt__IndentKt.trimIndent(sbM3m.toString()), 180);
                    SimUpgrade.validateReceiptSummary(new JSONObject((String) SequencesKt.last(StringsKt.lineSequence(StringsKt.trimEnd(strPlan$lambda$184).toString()))), romProfileDeployedRuntimeProfile, RomProfileKt.sha256(new FileInputStream(new File(str3))));
                    strConcat = "CMT_SPACE_PRESERVATION_PREPARED\n".concat(strPlan$lambda$184);
                }
            }
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return null;
        }
        strConcat = null;
        if (strConcat != null) {
            return strConcat;
        }
        String strCheckedPreparation = shellBridge.checkedPreparation(strJob, true);
        if (romProfileDeployedRuntimeProfile.getVivoZaloAudio() || romProfileDeployedRuntimeProfile.getVivoDeviceNotice()) {
            String str5 = romProfileDeployedRuntimeProfile.getVivoDeviceNotice() ? "vivo_device_notice" : "vivo_zalo_audio";
            String str6 = romProfileDeployedRuntimeProfile.getVivoDeviceNotice() ? "global_device_notice" : "global_zalo_audio";
            Companion companion = Companion;
            String strConcat2 = strJob.concat("/source.slot");
            companion.getClass();
            List list2 = PrivilegedRootTransport.TCP_CLIENTS;
            List listLines = StringsKt.lines(shellBridge.root(ObjectListKt$$ExternalSyntheticOutline0.m("set -eu; /system/bin/cat ", Trace.quote(strConcat2), " | /system/bin/tr -d '\\r\\n'; printf '\\n'; /system/bin/cat ", Trace.quote(strJob.concat("/data.policy")), " | /system/bin/tr -d '\\r\\n'; printf '\\n'"), 10L));
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLines));
            Iterator it = listLines.iterator();
            while (it.hasNext()) {
                arrayList.add(StringsKt.trim((String) it.next()).toString());
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((String) obj).length() > 0) {
                    arrayList2.add(obj);
                }
            }
            String str7 = (String) CollectionsKt.getOrNull(0, arrayList2);
            if (str7 == null) {
                str7 = "";
            }
            String lowerCase = StringsKt.trim(str7).toString().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            String str8 = (String) CollectionsKt.getOrNull(1, arrayList2);
            String string = StringsKt.trim(str8 != null ? str8 : "").toString();
            if (!ArraysKt.toSet(new String[]{"a", "b"}).contains(lowerCase)) {
                Util$$ExternalSyntheticLambda2.m((Object) ObjectListKt$$ExternalSyntheticOutline0.m("REFUSED/FAILED: ", str5, "_slot_invalid (", lowerCase, ")"));
                return null;
            }
            if (!Intrinsics.areEqual(string, "keep")) {
                Util$$ExternalSyntheticLambda2.m((Object) ObjectListKt$$ExternalSyntheticOutline0.m("REFUSED/FAILED: ", str5, "_policy_invalid (", string, ")"));
                return null;
            }
            String str9 = str5;
            String str10 = str6;
            String string2 = StringsKt.trim(exec$default(shellBridge, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/getprop", "ro.serialno"}), 5L, null, 4, null)).toString();
            if (StringsKt.isBlank(string2) || string2.equals("unknown")) {
                Util$$ExternalSyntheticLambda2.m((Object) ObjectListKt$$ExternalSyntheticOutline0.m("REFUSED/FAILED: ", str9, "_serial_missing"));
                return null;
            }
            DeviceInfo deviceInfo = DeviceKt.readDeviceInfo(null);
            String str11 = deviceInfo.version;
            String str12 = deviceInfo.fingerprint;
            if (StringsKt.isBlank(str12) || StringsKt.isBlank(str11)) {
                Util$$ExternalSyntheticLambda2.m((Object) ObjectListKt$$ExternalSyntheticOutline0.m("REFUSED/FAILED: ", str9, "_identity_missing"));
                return null;
            }
            String str13 = romProfileDeployedRuntimeProfile.effectiveContractHash;
            if (StringsKt.isBlank(str13)) {
                str13 = str4;
            }
            StringBuilder sbM3m2 = ObjectListKt$$ExternalSyntheticOutline0.m3m("CMT_VIVO_SESSION_1\n", str4, "\n", str13, "\n");
            sbM3m2.append(string2);
            sbM3m2.append("\n");
            sbM3m2.append(lowerCase);
            sbM3m2.append("\nkeep\n");
            String string3 = sbM3m2.toString();
            Charset charset = Charsets.UTF_8;
            byte[] bytes = string3.getBytes(charset);
            bytes.getClass();
            String strSha256 = RomProfileKt.sha256(bytes);
            String str14 = new JSONObject().put("schemaVersion", 2).put("oem", "vivo").put("direction", str10).put("profileSha256", str4).put("hash", strSha256).put("contractSha256", str13).put("sourceFingerprint", str12).put("sourceVersion", str11).put("sourceSlot", lowerCase).put("targetSlot", lowerCase).put("sameSlot", true).put("wipeData", false).put("data", new JSONObject().put("policy", "keep").put("wipe", false)).put("images", new JSONArray()) + "\n";
            String currentBootId = readCurrentBootId();
            if (StringsKt.isBlank(currentBootId)) {
                currentBootId = "boot";
            }
            byte[] bytes2 = string3.getBytes(charset);
            bytes2.getClass();
            Pair pair = new Pair("session.plan", bytes2);
            byte[] bytes3 = strSha256.concat("\n").getBytes(charset);
            bytes3.getClass();
            Pair pair2 = new Pair("session.sha", bytes3);
            byte[] bytes4 = str14.getBytes(charset);
            bytes4.getClass();
            Pair pair3 = new Pair("resolved-session.json", bytes4);
            byte[] bytes5 = currentBootId.concat("\n").getBytes(charset);
            bytes5.getClass();
            Map mapMapOf = MapsKt__MapsKt.mapOf(pair, pair2, pair3, new Pair("probe.boot", bytes5));
            shellBridge = this;
            str2 = strJob;
            writeAppOwnedJobFiles$default(shellBridge, str2, mapMapOf, null, 4, null);
        } else {
            str2 = strJob;
        }
        HistoricalSessionPolicy historicalSessionPolicy2 = HistoricalSessionPolicy.INSTANCE;
        String str15 = shellBridge.apk;
        str15.getClass();
        strCheckedPreparation.getClass();
        String name2 = new File(str2).getName();
        name2.getClass();
        if (BundleKt.prepares(romProfileDeployedRuntimeProfile, name2)) {
            String strQuote5 = Pattern.quote(BuildConfig.APPLICATION_ID);
            strQuote5.getClass();
            Pattern patternCompile2 = Pattern.compile("/data/(user/0|data)/" + strQuote5 + "/no_backup/jobs/[a-f0-9-]{36}");
            patternCompile2.getClass();
            if (!patternCompile2.matcher(str2).matches()) {
                Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                return null;
            }
            Companion.getClass();
            List list3 = PrivilegedRootTransport.TCP_CLIENTS;
            String strPlan$lambda$194 = plan$lambda$194(shellBridge, StringsKt__IndentKt.trimIndent("\n            (\n                set -eu\n                test -f /data/local/tmp/.cmtoppo.lock && test ! -L /data/local/tmp/.cmtoppo.lock\n                exec 8<> /data/local/tmp/.cmtoppo.lock\n                /system/bin/flock -n 0 <&8 || { printf 'CMT_SPACE_PRESERVATION_WORKER_BUSY\\n' >&2; exit 1; }\n                CLASSPATH=" + Trace.quote(str15) + " /system/bin/runcon u:r:shell:s0 /system/bin/app_process /system/bin com.xuannguyen.cmtoppo.core.KeepUsersMain prepare-preservation " + Trace.quote(str2) + "\n            )\n        "), 180);
            JSONObject jSONObject = new JSONObject((String) SequencesKt.last(StringsKt.lineSequence(StringsKt.trimEnd(strPlan$lambda$194).toString())));
            if (!Intrinsics.areEqual(jSONObject.getString("state"), "NOT_REQUIRED")) {
                if (Intrinsics.areEqual(jSONObject.getString("state"), "PREPARATION_ONLY") && jSONObject.getBoolean("backupVerified") && !jSONObject.getBoolean("romWriteAllowed")) {
                    return "CMT_SPACE_PRESERVATION_PREPARED\n".concat(strPlan$lambda$194);
                }
                Util$$ExternalSyntheticLambda2.m$1("CMT_SPACE_PRESERVATION_UNCONFIRMED");
                return null;
            }
        }
        return strCheckedPreparation;
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public String prepareExecution(String str) throws JSONException, IOException {
        LinesIterator linesIterator;
        RomProfile profile;
        str.getClass();
        String strJob = job(str);
        SimUpgrade simUpgrade = WorkerObservation.Companion;
        String strWorkerStatus = workerStatus(strJob);
        simUpgrade.getClass();
        SimUpgrade.parse(strWorkerStatus).requireIdle();
        RomProfile romProfileDeployedRuntimeProfile = deployedRuntimeProfile();
        HistoricalSessionPolicy historicalSessionPolicy = HistoricalSessionPolicy.INSTANCE;
        String str2 = romProfileDeployedRuntimeProfile.hash;
        HistoricalSessionPolicy.requireNotFreshSourceReviewOnly(strJob, str2);
        if (romProfileDeployedRuntimeProfile.getKeepLab()) {
            RuntimePackage runtimePackage = this.trustedRuntime;
            if (Intrinsics.areEqual((runtimePackage == null || (profile = runtimePackage.getProfile()) == null) ? null : profile.hash, str2)) {
                Companion.getClass();
                List list = PrivilegedRootTransport.TCP_CLIENTS;
                Iterator it = StringsKt.lineSequence(root(ObjectListKt$$ExternalSyntheticOutline0.m(Trace.quote(CORE), " identity-check ", Trace.quote(strJob)), 30L)).iterator();
                do {
                    linesIterator = (LinesIterator) it;
                    if (!linesIterator.hasNext()) {
                        Util$$ExternalSyntheticLambda2.m$1("Identity proof is not validated");
                        return null;
                    }
                } while (!Intrinsics.areEqual(StringsKt.trim((String) linesIterator.next()).toString(), "CMT_IDENTITY_PROOF_VALIDATED"));
                if (romProfileDeployedRuntimeProfile.getPublicOem() && Intrinsics.areEqual(romProfileDeployedRuntimeProfile.deviceId, "oppo_pad_mini")) {
                    long jClearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        JSONObject jSONObjectPackageStatus = OtaBlock.packageStatus();
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                        if (jSONObjectPackageStatus.optBoolean("present") && !jSONObjectPackageStatus.optBoolean("packageEnabled", true)) {
                            Companion.getClass();
                            Iterator it2 = Companion.conversionOtaCommands$app(jSONObjectPackageStatus, false, true).iterator();
                            while (it2.hasNext()) {
                                root((String) it2.next(), 15L);
                            }
                            root("/system/bin/runcon u:r:shell:s0 /system/bin/am force-stop --user 0 com.oplus.ota", 15L);
                        }
                    } catch (Throwable th) {
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                        throw th;
                    }
                }
                File file = new File(BASE, "keep-prepare.sh");
                if (Files.isSymbolicLink(file.toPath())) {
                    Util$$ExternalSyntheticLambda2.m$1("Check failed.");
                    return null;
                }
                SimUpgrade simUpgrade2 = JobStore.Companion;
                String str3 = this.apk;
                String deployedHelperHash = getDeployedHelperHash();
                String str4 = romProfileDeployedRuntimeProfile.effectiveContractHash;
                str4.getClass();
                boolean z = romProfileDeployedRuntimeProfile.cloneUserPolicy != null;
                ErrorCode$EnumUnboxingLocalUtility.m(str3, deployedHelperHash, str2);
                for (String str5 : UnsignedKt.listOf((Object[]) new String[]{deployedHelperHash, str2, str4})) {
                    if (!ErrorCode$EnumUnboxingLocalUtility.m727m("[a-f0-9]{64}", str5, str5)) {
                        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                        return null;
                    }
                }
                Companion companion = Companion;
                Class<Companion> cls = Companion.class;
                ServiceClient$post$1 serviceClient$post$1 = new ServiceClient$post$1(1, companion, cls, "quote", "quote(Ljava/lang/String;)Ljava/lang/String;", 0, (byte) 14);
                Object objInvoke = serviceClient$post$1.invoke(strJob);
                Object objInvoke2 = serviceClient$post$1.invoke(str3);
                Object objInvoke3 = serviceClient$post$1.invoke(deployedHelperHash);
                Object objInvoke4 = serviceClient$post$1.invoke(str2);
                Object objInvoke5 = serviceClient$post$1.invoke(str4);
                Object objInvoke6 = serviceClient$post$1.invoke(str2);
                boolean z2 = z;
                Object objInvoke7 = serviceClient$post$1.invoke(str4);
                Object objInvoke8 = serviceClient$post$1.invoke(str2);
                Object objInvoke9 = serviceClient$post$1.invoke(str4);
                String str6 = z2 ? "CLASSPATH=\"$apk\" /system/bin/runcon u:r:shell:s0 /system/bin/app_process /system/bin com.xuannguyen.cmtoppo.core.KeepUsersMain prepare \"$job\"" : "";
                SimUpgrade.atomic(file, StringsKt__IndentKt.trimIndent("\n            set -eu\n            job=" + objInvoke + "\n            apk=" + objInvoke2 + "\n            test \"$(sha256sum /data/local/tmp/cmtoppo-core/cmt-core | cut -d ' ' -f 1)\" = " + objInvoke3 + "\n            test \"$(cat \"$job/profile.sha\")\" = " + objInvoke4 + "\n            test \"$(cat \"$job/effective-contract.sha\")\" = " + objInvoke5 + "\n            uid=$(stat -c '%u' \"$job\")\n            check_idle() {\n              test \"$(getprop init.svc.update_engine)\" = running\n              state=$(/system/bin/timeout 3 /system/bin/runcon u:r:shell:s0 /system/bin/update_engine_client --follow 2>&1 || true)\n              printf '%s\\n' \"$state\" | grep -Fq 'onStatusUpdate(UPDATE_STATUS_IDLE (0),'\n              if printf '%s\\n' \"$state\" | grep -F 'onStatusUpdate(' | grep -Fv 'onStatusUpdate(UPDATE_STATUS_IDLE (0),'; then return 1; fi\n            }\n            for name in ota.before.json ota.after.json ota.prepare.requested ota.prepare.ok prepare.apk prepare.apk.sha; do\n              test ! -L \"$job/$name\"\n              if test -e \"$job/$name\"; then test -f \"$job/$name\"; fi\n            done\n            check_idle\n            CLASSPATH=\"$apk\" /system/bin/runcon u:r:shell:s0 /system/bin/app_process /system/bin com.xuannguyen.cmtoppo.core.OtaBlock staged-check\n            test ! -L \"$job/ota.before.json\" && test ! -L \"$job/ota.prepare.requested\"\n            if test ! -e \"$job/ota.prepare.requested\"; then\n              test ! -e \"$job/ota.before.json\"\n              CLASSPATH=\"$apk\" /system/bin/runcon u:r:shell:s0 /system/bin/app_process /system/bin com.xuannguyen.cmtoppo.core.OtaBlock status > \"$job/ota.before.json\"\n              printf '%s\\n' " + objInvoke6 + " " + objInvoke7 + " \"$(cat \"$job/session.sha\")\" > \"$job/ota.prepare.requested\"\n              chown \"$uid\" \"$job/ota.before.json\" \"$job/ota.prepare.requested\"\n              chmod 600 \"$job/ota.before.json\" \"$job/ota.prepare.requested\"\n              sync\n            fi\n            expected=$(printf '%s\\n' " + objInvoke8 + " " + objInvoke9 + " \"$(cat \"$job/session.sha\")\")\n            test \"$(cat \"$job/ota.prepare.requested\")\" = \"$expected\"\n            CLASSPATH=\"$apk\" /system/bin/runcon u:r:shell:s0 /system/bin/app_process /system/bin com.xuannguyen.cmtoppo.core.OtaBlock block > \"$job/ota.after.json\"\n            /system/bin/runcon u:r:shell:s0 /system/bin/am force-stop --user 0 com.oplus.ota\n            check_idle\n            CLASSPATH=\"$apk\" /system/bin/runcon u:r:shell:s0 /system/bin/app_process /system/bin com.xuannguyen.cmtoppo.core.OtaBlock prepare-check\n            " + str6 + "\n            printf '%s' \"$apk\" > \"$job/prepare.apk\"\n            sha256sum \"$apk\" | cut -d ' ' -f 1 > \"$job/prepare.apk.sha\"\n            printf '%s' " + serviceClient$post$1.invoke(str4) + " > \"$job/ota.prepare.ok\"\n            chown \"$uid\" \"$job/ota.after.json\" \"$job/prepare.apk\" \"$job/prepare.apk.sha\" \"$job/ota.prepare.ok\"\n            chmod 600 \"$job/ota.after.json\" \"$job/prepare.apk\" \"$job/prepare.apk.sha\" \"$job/ota.prepare.ok\"\n            sync\n        ").concat("\n"));
                File fileDeployKeepFinishUtility = deployKeepFinishUtility();
                root(keepFinishLog(CollectionsKt.joinToString$default(UnsignedKt.listOf((Object[]) new String[]{fileDeployKeepFinishUtility.getPath(), strJob, romProfileDeployedRuntimeProfile.hash, keepBootStamp(fileDeployKeepFinishUtility), "-", "prepare"}), " ", null, null, new ServiceClient$post$1(1, companion, cls, "quote", "quote(Ljava/lang/String;)Ljava/lang/String;", 0, (byte) 17), 30), strJob, "keep-prepare.log", true), 180L);
                companion.getClass();
                List list2 = PrivilegedRootTransport.TCP_CLIENTS;
                return root(ObjectListKt$$ExternalSyntheticOutline0.m(Trace.quote(CORE), " dry-run ", Trace.quote(strJob)), REBOOT_TIMEOUT_SECONDS);
            }
        }
        Util$$ExternalSyntheticLambda2.m$1("Signed lab runtime required for preparation");
        return null;
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized String prepareSimEnvironment(String str, boolean z) {
        String str2;
        String strRoot;
        LinesIterator linesIterator;
        try {
            str.getClass();
            String strJob = job(str);
            ZipFile zipFile = new ZipFile(this.apk);
            try {
                ZipEntry entry = zipFile.getEntry("assets/core/v2_x9u_glo16_sim_sms/profile.json");
                if (entry == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                InputStream inputStream = zipFile.getInputStream(entry);
                inputStream.getClass();
                String strSha256 = RomProfileKt.sha256(inputStream);
                if (!strSha256.equals(getDeployedProfile())) {
                    String deployedProfile = getDeployedProfile();
                    Pattern patternCompile = Pattern.compile("[a-f0-9]{64}");
                    patternCompile.getClass();
                    deployedProfile.getClass();
                    if (!patternCompile.matcher(deployedProfile).matches()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    ZipEntry entry2 = zipFile.getEntry("assets/core/sim_sms_legacy_" + getDeployedProfile() + "/profile.json");
                    if (entry2 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    InputStream inputStream2 = zipFile.getInputStream(entry2);
                    inputStream2.getClass();
                    strSha256 = RomProfileKt.sha256(inputStream2);
                }
                zipFile.close();
                if (!Intrinsics.areEqual(strJob, getDeployedJob()) || !strSha256.equals(getDeployedProfile()) || !Intrinsics.areEqual(getDeployedPhase(), "root")) {
                    throw new IllegalStateException("SIM preparation requires its own licensed deployment");
                }
                Companion.getClass();
                String strQuote = Companion.quote(strJob);
                String strTrimIndent = StringsKt__IndentKt.trimIndent("\n            test \"$(cat " + strQuote + "/profile.sha)\" = '" + strSha256 + "' && test \"$(cat " + strQuote + "/data.policy)\" = keep &&\n            test ! -e " + strQuote + "/done && test ! -L " + strQuote + "/done && test ! -e " + strQuote + "/worker.requested && test ! -L " + strQuote + "/worker.requested &&\n            test ! -e " + strQuote + "/sim-done.pending && test ! -L " + strQuote + "/sim-done.pending && test ! -e " + strQuote + "/run.admission.requested && test ! -L " + strQuote + "/run.admission.requested &&\n            test ! -e '/data/local/tmp/cmt-sim-" + new File(strJob).getName() + "/commit.requested' &&\n            test \"$(getprop sys.boot_completed)\" = 1 &&\n            { test -z \"$(getprop ro.boot.snapshot_merge.status)\" || test \"$(getprop ro.boot.snapshot_merge.status)\" = none; } &&\n            test -d /metadata && ls -A /metadata > /dev/null && test ! -L /metadata/ota &&\n            { test ! -e /metadata/ota || { test -d /metadata/ota && ls -A /metadata/ota > /dev/null; }; } &&\n            { test ! -e /metadata/ota/state || { test -f /metadata/ota/state && test ! -L /metadata/ota/state &&\n                { test ! -s /metadata/ota/state || test \"$(od -An -tx1 /metadata/ota/state | tr -d ' \\n')\" = 0800; }; }; } &&\n            { test ! -e /metadata/ota/snapshots || { test -d /metadata/ota/snapshots && test ! -L /metadata/ota/snapshots &&\n                snapshot_files=$(ls -A /metadata/ota/snapshots) && test -z \"$snapshot_files\"; }; } &&\n            test ! -e /metadata/ota/snapshot-boot && test ! -L /metadata/ota/snapshot-boot &&\n            test ! -e /metadata/ota/rollback-indicator && test ! -L /metadata/ota/rollback-indicator &&\n            test ! -e /metadata/ota/forward-merge-indicator && test ! -L /metadata/ota/forward-merge-indicator\n        ");
                if (z) {
                    str2 = "CLASSPATH=" + Companion.quote(this.apk) + " /system/bin/app_process /system/bin " + SimPreparation.class.getName() + " " + strQuote + " '" + strSha256 + "' &&";
                } else {
                    str2 = "";
                }
                try {
                    strRoot = root(StringsKt__IndentKt.trimIndent("\n            exec 0<> /data/local/tmp/.cmtoppo.lock && /system/bin/flock -n 0 &&\n            { " + strTrimIndent + "; } &&\n            { test \"$(getprop init.svc.update_engine)\" = stopped ||\n              { engine_status=$(/system/bin/timeout 3 /system/bin/runcon u:r:shell:s0 /system/bin/update_engine_client --follow 2>&1);\n                echo \"$engine_status\" | grep -Fq 'onStatusUpdate(UPDATE_STATUS_IDLE (0)' &&\n                /system/bin/runcon u:r:init:s0 /system/bin/stop update_engine; }; } &&\n            for cmt_wait in 1 2 3 4 5; do test \"$(getprop init.svc.update_engine)\" = stopped && break; sleep 1; done &&\n            test \"$(getprop init.svc.update_engine)\" = stopped &&\n            { " + strTrimIndent + "; } &&\n            current_slot=$(getprop ro.boot.slot_suffix) &&\n            CLASSPATH=" + Companion.quote(this.apk) + " /system/bin/app_process /system/bin " + SimPreparation.class.getName() + " " + strQuote + " '" + strSha256 + "' refresh-slot \"${current_slot#_}\" &&\n            " + str2 + " echo CMT_SIM_ENVIRONMENT_READY\n        "), 90L);
                    Iterator it = StringsKt.lineSequence(strRoot).iterator();
                    do {
                        linesIterator = (LinesIterator) it;
                        if (!linesIterator.hasNext()) {
                            throw new IllegalStateException(strRoot.toString());
                        }
                    } while (!Intrinsics.areEqual((String) linesIterator.next(), "CMT_SIM_ENVIRONMENT_READY"));
                } catch (Exception e) {
                    throw new IllegalStateException("SIM_PREPARATION_BLOCKED: root verified; pending OTA, active worker or protected session; " + e.getMessage(), e);
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    ResultKt.closeFinally(zipFile, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            throw th3;
        }
        return strRoot;
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized String probe(String str) {
        String strCheckedPreparation;
        str.getClass();
        strCheckedPreparation = checkedPreparation(job(str), false);
        this.rootTransport.cleanupStagedPayloadsIfIdle();
        return strCheckedPreparation;
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized String purgeVivoStage2RootArtifacts(String str) throws Throwable {
        Throwable th;
        Object objCreateFailure;
        try {
            try {
                str.getClass();
                if (!StringsKt.isBlank(str)) {
                    try {
                        job(str);
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                if (!UnsignedKt.listOf((Object[]) new Integer[]{0, 2000}).contains(Integer.valueOf(Process.myUid())) || getRootAttemptPending()) {
                    throw new IllegalStateException("CMT_PLAY_INTEGRITY_PURGE_FAILED: shell identity or root state invalid");
                }
                String currentBootId = readCurrentBootId();
                try {
                    Pattern patternCompile = Pattern.compile("[a-f0-9]{8}(?:-[a-f0-9]{4}){3}-[a-f0-9]{12}");
                    patternCompile.getClass();
                    currentBootId.getClass();
                    if (!patternCompile.matcher(currentBootId).matches()) {
                        currentBootId = null;
                    }
                    List list = TemporaryRootCleanup.persistentLaunchers;
                    String strHardPurgeForPlayIntegrityScript = TemporaryRootCleanup.hardPurgeForPlayIntegrityScript(currentBootId, true, false);
                    Companion companion = Companion;
                    int iMyPid = Process.myPid();
                    companion.getClass();
                    String strBuildPostPurgeRootLockCleanupScript$app = Companion.buildPostPurgeRootLockCleanupScript$app(iMyPid);
                    String str2 = "";
                    if (existingRootReady()) {
                        List list2 = AppSelinuxHealScript.CRITICAL_PACKAGES;
                        try {
                            root(AppSelinuxHealScript.buildRootInvocationCommand$default(true), 15L);
                        } catch (Throwable th3) {
                            ResultKt.createFailure(th3);
                        }
                        try {
                            objCreateFailure = root(strHardPurgeForPlayIntegrityScript + "\n" + strBuildPostPurgeRootLockCleanupScript$app, 30L);
                        } catch (Throwable th4) {
                            objCreateFailure = ResultKt.createFailure(th4);
                        }
                        Throwable thM691exceptionOrNullimpl = Result.m691exceptionOrNullimpl(objCreateFailure);
                        if (thM691exceptionOrNullimpl != null && (objCreateFailure = thM691exceptionOrNullimpl.getMessage()) == null) {
                            objCreateFailure = "";
                        }
                        str2 = (String) objCreateFailure;
                    }
                    releaseAndCleanStaleRootLockAfterPurge();
                    String strExec$default = exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/sh", "-c", strHardPurgeForPlayIntegrityScript}), 30L, null, 4, null);
                    if (!StringsKt.contains(strExec$default, "CMT_PLAY_INTEGRITY_PURGE_CLEAN", false)) {
                        throw new IllegalStateException("CMT_PLAY_INTEGRITY_PURGE_FAILED: ".concat(StringsKt.takeLast(PSKKeyManager.MAX_KEY_LENGTH_BYTES, StringsKt.trim(strExec$default).toString())).toString());
                    }
                    releaseAndCleanStaleRootLockAfterPurge();
                    JSONObject jSONObjectPut = new JSONObject().put("outcome", "CLEAN").put("leftovers", new JSONArray());
                    if (StringsKt.isBlank(str2)) {
                        str2 = strExec$default;
                    }
                    String string = jSONObjectPut.put("detail", StringsKt.takeLast(PSKKeyManager.MAX_KEY_LENGTH_BYTES, StringsKt.trim(str2).toString())).toString();
                    string.getClass();
                    return string;
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
                th = th;
            }
        } catch (Throwable th7) {
            th = th7;
        }
        throw th;
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized String readBootDiagnostic(String str, String str2) {
        String string;
        str.getClass();
        str2.getClass();
        String strJob = job(str);
        if (!Intrinsics.areEqual(getDeployedPhase(), "boot-check") || !Intrinsics.areEqual(strJob, getDeployedJob()) || !str2.equals(this.bootDiagnosticPlan) || getRootAttemptPending()) {
            throw new IllegalStateException("CMT_BOOT_CHECK_BINDING");
        }
        RomProfile romProfileDeployedRuntimeProfile = deployedRuntimeProfile();
        DeviceInfo deviceInfo = DeviceKt.readDeviceInfo(null);
        HistoricalSessionPolicy historicalSessionPolicy = HistoricalSessionPolicy.INSTANCE;
        String deployedHelperHash = getDeployedHelperHash();
        ShellBridge$$ExternalSyntheticLambda3 shellBridge$$ExternalSyntheticLambda3 = new ShellBridge$$ExternalSyntheticLambda3((byte) 2);
        shellBridge$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        if (!((Boolean) HistoricalSessionPolicy.verifyBootDiagnosticSourceAndBuildScript(strJob, str2, deployedHelperHash, romProfileDeployedRuntimeProfile, deviceInfo, shellBridge$$ExternalSyntheticLambda3).first).booleanValue() || !existingRootReady()) {
            throw new IllegalStateException("CMT_BOOT_CHECK_ACCESS_UNAVAILABLE");
        }
        Companion.getClass();
        List list = PrivilegedRootTransport.TCP_CLIENTS;
        String strRoot = root("/system/bin/runcon u:r:update_engine:s0 /system/bin/sh -c ".concat(Trace.quote("set -eu\ntest -f /data/local/tmp/.cmtoppo.lock && test ! -L /data/local/tmp/.cmtoppo.lock\nexec 8< /data/local/tmp/.cmtoppo.lock\n/system/bin/flock -n 0 <&8\necho CMT_BOOT_CHECK_HAL\nversion=$(/system/bin/service call android.hardware.boot.IBootControl/default 16777215)\nprintf '%s\\n' \"$version\"\nprintf '%s\\n' \"$version\" | /system/bin/grep -Eq \"Result: Parcel\\([[:space:]]*00000000[[:space:]]+00000001([[:space:]]|$)\"\nfor args in \"1\" \"2\" \"3\" \"4\" \"6 i32 0\" \"6 i32 1\" \"7 i32 0\" \"7 i32 1\"; do\n    echo \"call=$args\"\n    /system/bin/service call android.hardware.boot.IBootControl/default $args\ndone\necho CMT_BOOT_CHECK_SNAPSHOT\nif test -f /metadata/ota/state && test ! -L /metadata/ota/state; then\n    /system/bin/stat -c 'state_bytes=%s' /metadata/ota/state\n    /system/bin/sha256sum /metadata/ota/state\n    /system/bin/head -c 1024 /metadata/ota/state | /system/bin/base64\nelse echo state_absent; fi\n/system/bin/ls -1A /metadata/ota/snapshots 2>&1 | /system/bin/head -64 || true\necho CMT_BOOT_CHECK_MISC\n/system/bin/dd if=/dev/block/by-name/misc bs=1 skip=2048 count=64 2>/dev/null | /system/bin/base64\necho CMT_BOOT_CHECK_PRELOADER\nfor part in preloader_raw_a preloader_raw_b; do\n    path=/dev/block/by-name/$part\n    if test -b \"$path\"; then\n        bytes=$(/system/bin/blockdev --getsize64 \"$path\")\n        echo \"$part bytes=$bytes\"\n        case \"$bytes\" in ''|*[!0-9]*) exit 1;; esac\n        if test \"$bytes\" -gt 0 && test \"$bytes\" -le 8388608; then /system/bin/sha256sum \"$path\"; else echo size_not_qualified; fi\n    else echo \"$part unavailable\"; fi\ndone\necho CMT_BOOT_CHECK_PSTORE\ncount=0\nfor file in /sys/fs/pstore/console-ramoops* /sys/fs/pstore/dmesg-ramoops*; do\n    if test -f \"$file\" && test ! -L \"$file\"; then\n        echo \"$file\"\n        /system/bin/tail -c 1200 \"$file\" 2>&1 || true\n        count=$((count+1)); test \"$count\" -lt 2 || break\n    fi\ndone\ntest \"$count\" -gt 0 || echo pstore_no_records\necho CMT_BOOT_CHECK_END")), 30L);
        if (StringsKt.contains(strRoot, "CMT_BOOT_CHECK_END", false)) {
            byte[] bytes = strRoot.getBytes(Charsets.UTF_8);
            bytes.getClass();
            if (bytes.length <= 8192) {
                JSONObject jSONObjectPut = new JSONObject().put("schema", 1).put("session", new File(strJob).getName()).put("profileSha256", romProfileDeployedRuntimeProfile.hash).put("planSha256", str2).put("state", "OBSERVED").put("readOnly", true);
                List list2 = ErrorReport.files;
                string = jSONObjectPut.put("observations", ErrorReport.redact$app(strRoot)).toString();
                string.getClass();
            }
        }
        throw new IllegalStateException("CMT_BOOT_CHECK_INCOMPLETE");
        return string;
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized String readDebugAnchor() {
        Object objCreateFailure;
        Object objCreateFailure2;
        Object obj = null;
        try {
            objCreateFailure = ensureStagingDir$default(this, null, 1, null);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        if (!(objCreateFailure instanceof Result.Failure)) {
            obj = objCreateFailure;
        }
        File file = (File) obj;
        if (file == null) {
            return "";
        }
        File file2 = new File(file, "debug-anchor.json");
        if (!Files.isRegularFile(file2.toPath(), LinkOption.NOFOLLOW_LINKS) || file2.length() > 16384) {
            return "";
        }
        try {
            objCreateFailure2 = FilesKt.readText(file2, Charsets.UTF_8);
        } catch (Throwable th2) {
            objCreateFailure2 = ResultKt.createFailure(th2);
        }
        if (objCreateFailure2 instanceof Result.Failure) {
            objCreateFailure2 = "";
        }
        return (String) objCreateFailure2;
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized String readInterruptedWrite(String str, String str2, String str3, String str4, String str5) {
        String string;
        try {
            str.getClass();
            str2.getClass();
            str3.getClass();
            str4.getClass();
            str5.getClass();
            String strJob = job(str);
            Regex regex = RuntimePackage.RELEASE_LABEL;
            byte[] bArrDecode = Base64.getDecoder().decode(BuildConfig.RUNTIME_PUBLIC_KEY);
            bArrDecode.getClass();
            byte[] bArrDecode2 = Base64.getDecoder().decode(BuildConfig.LICENSE_PUBLIC_KEY);
            bArrDecode2.getClass();
            RuntimePackage runtimePackageVerify = Trace.verify(str2, bArrDecode, bArrDecode2);
            HistoricalSessionPolicy historicalSessionPolicy = HistoricalSessionPolicy.INSTANCE;
            HistoricalSessionPolicy.InterruptedObserverHandle interruptedObserverHandleCreateInterruptedWriteObserver = HistoricalSessionPolicy.createInterruptedWriteObserver(strJob, runtimePackageVerify, str3, str4, str5);
            this.writeObserver = null;
            this.inspectableAccess = null;
            JSONObject jSONObjectInspectInterruptedWrite = inspectInterruptedWrite(interruptedObserverHandleCreateInterruptedWriteObserver);
            jSONObjectInspectInterruptedWrite.getClass();
            String name = new File(strJob).getName();
            name.getClass();
            if ((name.equals("408bae7b-792c-4241-b5d2-1165e7e252c3") || name.equals("02a4ce72-44a3-4dd9-a7cf-e7c441c422bd")) && Intrinsics.areEqual(jSONObjectInspectInterruptedWrite.optString("cause"), "EXISTING_ACCESS_UNAVAILABLE")) {
                this.inspectableAccess = interruptedObserverHandleCreateInterruptedWriteObserver;
            }
            if (Intrinsics.areEqual(jSONObjectInspectInterruptedWrite.optString("state"), "IDLE") || (Intrinsics.areEqual(getDeployedJob(), strJob) && Intrinsics.areEqual(getDeployedPhase(), "root"))) {
                this.writeObserver = interruptedObserverHandleCreateInterruptedWriteObserver;
            }
            string = jSONObjectInspectInterruptedWrite.toString();
            string.getClass();
        } catch (Throwable th) {
            throw th;
        }
        return string;
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public String reboot(String str) {
        str.getClass();
        return powerReboot(job(str));
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public String recoveryProof(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            return SimUpgrade.INSTANCE$1.proof(str, str2, deviceBinding(), z);
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized void requireNoPendingStagedSessions() {
        if (!UnsignedKt.listOf((Object[]) new Integer[]{0, 2000}).contains(Integer.valueOf(Process.myUid()))) {
            throw new IllegalStateException("Shell identity invalid");
        }
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            OtaBlock.requireNoPendingStagedSessions();
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        } catch (Throwable th) {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
            throw th;
        }
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized String resetPendingOta(String str) {
        String strRoot;
        CoreEvent coreEvent;
        try {
            str.getClass();
            String strJob = job(str);
            if (!Intrinsics.areEqual(strJob, getDeployedJob()) || !Intrinsics.areEqual(getDeployedPhase(), "ota-reset")) {
                throw new IllegalStateException("OTA reset requires its own licensed deployment");
            }
            prepareRootRuntime();
            Companion.getClass();
            List list = PrivilegedRootTransport.TCP_CLIENTS;
            strRoot = root(Trace.quote(CORE) + " ota-reset " + Companion.quote(strJob), 180L);
            Iterator it = StringsKt.lineSequence(strRoot).iterator();
            do {
                LinesIterator linesIterator = (LinesIterator) it;
                if (!linesIterator.hasNext()) {
                    throw new IllegalStateException(("OTA reset incomplete; keep this session and send a report. " + strRoot).toString());
                }
                coreEvent = DpKt.parse((String) linesIterator.next());
            } while (!Intrinsics.areEqual(coreEvent != null ? coreEvent.phase : null, "ota_reset_complete"));
        } catch (Throwable th) {
            throw th;
        }
        return strRoot;
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public String resolveFactoryIdentity() {
        RomProfile romProfileDeployedRuntimeProfile = deployedRuntimeProfile();
        String string = StringsKt.trim(exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/getprop", "ro.boot.prjname"}), 5L, null, 4, null)).toString();
        ShellBridge$$ExternalSyntheticLambda12 shellBridge$$ExternalSyntheticLambda12 = new ShellBridge$$ExternalSyntheticLambda12((byte) 0);
        shellBridge$$ExternalSyntheticLambda12.f$0 = romProfileDeployedRuntimeProfile;
        shellBridge$$ExternalSyntheticLambda12.f$1 = string;
        VarHandle.storeStoreFence();
        String[] strArr = (String[]) withFactoryKeyMintRetry(shellBridge$$ExternalSyntheticLambda12);
        if (strArr == null) {
            Util$$ExternalSyntheticLambda2.m$1(ErrorCode$EnumUnboxingLocalUtility.m("CMT_FACTORY_IDENTITY_UNCONFIRMED: factory IDs rejected for ", romProfileDeployedRuntimeProfile.deviceId, " project=", string));
            return null;
        }
        return strArr[0] + "\n" + strArr[1] + "\n" + strArr[2] + "\n";
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002a  */
    /* JADX WARN: Code duplicated, block: B:19:0x002f A[Catch: all -> 0x0013, TRY_ENTER, TryCatch #3 {all -> 0x0013, blocks: (B:5:0x000c, B:19:0x002f, B:21:0x0044, B:22:0x0047), top: B:52:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0044 A[Catch: all -> 0x0013, TryCatch #3 {all -> 0x0013, blocks: (B:5:0x000c, B:19:0x002f, B:21:0x0044, B:22:0x0047), top: B:52:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0047 A[Catch: all -> 0x0013, TRY_LEAVE, TryCatch #3 {all -> 0x0013, blocks: (B:5:0x000c, B:19:0x002f, B:21:0x0044, B:22:0x0047), top: B:52:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:24:0x004a  */
    /* JADX WARN: Code duplicated, block: B:47:0x0018 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized boolean restartAfterRootTimeout(String str) throws Throwable {
        Throwable th;
        ShellBridge shellBridge;
        RomProfile profile;
        String str2;
        UeCatalog.KernelRoot kernelRootTrustedUeRoot;
        Object objCreateFailure;
        try {
            try {
                str.getClass();
                String strJob = job(str);
                RuntimePackage runtimePackage = this.trustedRuntime;
                if (runtimePackage == null) {
                    objCreateFailure = authenticatedProfile(getDeployedProfile());
                    if (objCreateFailure instanceof Result.Failure) {
                        objCreateFailure = null;
                    }
                    profile = (RomProfile) objCreateFailure;
                    if (profile != null) {
                        kernelRootTrustedUeRoot = trustedUeRoot(new File(getDeployedJob()), profile.deviceId, getDeployedRootHash());
                        if (kernelRootTrustedUeRoot != null) {
                            str2 = kernelRootTrustedUeRoot.rootSha256;
                        } else {
                            str2 = profile.rootHash;
                        }
                    } else {
                        str2 = "";
                    }
                    shellBridge = this;
                    boolean zRestartAfterTimeout = this.rootTransport.restartAfterTimeout(strJob, profile, str2, new MainActivityKt$App$11$1$2$6$1(0, shellBridge, ShellBridge.class, "restoreExSystemServiceBeforeReboot", "restoreExSystemServiceBeforeReboot()V", 0, (byte) 7));
                    return zRestartAfterTimeout;
                }
                try {
                    profile = runtimePackage.getProfile();
                    if (profile == null) {
                        try {
                            objCreateFailure = authenticatedProfile(getDeployedProfile());
                        } catch (Throwable th2) {
                            objCreateFailure = ResultKt.createFailure(th2);
                        }
                        if (objCreateFailure instanceof Result.Failure) {
                            objCreateFailure = null;
                        }
                        profile = (RomProfile) objCreateFailure;
                    }
                    if (profile != null) {
                        kernelRootTrustedUeRoot = trustedUeRoot(new File(getDeployedJob()), profile.deviceId, getDeployedRootHash());
                        if (kernelRootTrustedUeRoot != null) {
                            str2 = kernelRootTrustedUeRoot.rootSha256;
                        } else {
                            str2 = profile.rootHash;
                        }
                    } else {
                        str2 = "";
                    }
                    shellBridge = this;
                    try {
                        boolean zRestartAfterTimeout2 = this.rootTransport.restartAfterTimeout(strJob, profile, str2, new MainActivityKt$App$11$1$2$6$1(0, shellBridge, ShellBridge.class, "restoreExSystemServiceBeforeReboot", "restoreExSystemServiceBeforeReboot()V", 0, (byte) 7));
                        return zRestartAfterTimeout2;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    shellBridge = this;
                }
            } catch (Throwable th5) {
                th = th5;
                shellBridge = this;
                th = th;
            }
        } catch (Throwable th6) {
            th = th6;
        }
        throw th;
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized String restoreOplusExSystemServicePostboot(boolean z) {
        Object objCreateFailure;
        Object objCreateFailure2;
        Object objCreateFailure3;
        Object objCreateFailure4;
        OplusExSystemServiceRestore.MarkerRecord exSystemServiceMarker = readExSystemServiceMarker();
        if (exSystemServiceMarker == null && !z) {
            String string = new JSONObject().put("outcome", "NOT_APPLICABLE").toString();
            string.getClass();
            return string;
        }
        String string2 = StringsKt.trim(readCurrentBootId()).toString();
        try {
            objCreateFailure = Boolean.valueOf(Intrinsics.areEqual(StringsKt.trim(exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/getprop", "sys.boot_completed"}), 5L, null, 4, null)).toString(), "1"));
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        Object obj = Boolean.FALSE;
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = obj;
        }
        boolean zBooleanValue = ((Boolean) objCreateFailure).booleanValue();
        try {
            objCreateFailure2 = Boolean.valueOf(Intrinsics.areEqual(StringsKt.trim(exec$default(this, UnsignedKt.listOf("/system/bin/getenforce"), 5L, null, 4, null)).toString(), "Enforcing"));
        } catch (Throwable th2) {
            objCreateFailure2 = ResultKt.createFailure(th2);
        }
        Object obj2 = Boolean.FALSE;
        if (objCreateFailure2 instanceof Result.Failure) {
            objCreateFailure2 = obj2;
        }
        boolean zBooleanValue2 = ((Boolean) objCreateFailure2).booleanValue();
        Regex regex = OplusExSystemServiceRestore.UUID_DIR_REGEX;
        Trace traceEvaluatePostboot = OplusExSystemServiceRestore.evaluatePostboot(getDeviceIsVivo(), Process.myUid(), getRootAttemptPending(), ghostkeyRunning(), existingRootReady(), zBooleanValue, zBooleanValue2, string2, exSystemServiceMarker, z);
        if (traceEvaluatePostboot instanceof OplusExSystemServiceRestore$PostbootGate$Skip) {
            String string3 = new JSONObject().put("outcome", "SKIPPED").put("reason", ((OplusExSystemServiceRestore$PostbootGate$Skip) traceEvaluatePostboot).reason).toString();
            string3.getClass();
            return string3;
        }
        if (traceEvaluatePostboot.equals(OplusExSystemServiceRestore$PostbootGate$NotApplicable.INSTANCE)) {
            String string4 = new JSONObject().put("outcome", "NOT_APPLICABLE").toString();
            string4.getClass();
            return string4;
        }
        if (!(traceEvaluatePostboot instanceof OplusExSystemServiceRestore$PostbootGate$Proceed)) {
            throw new StartupException();
        }
        Boolean boolIsExSystemServiceDisabled = isExSystemServiceDisabled();
        if (boolIsExSystemServiceDisabled == null) {
            String string5 = new JSONObject().put("outcome", "SKIPPED").put("reason", "pm_probe_failed").toString();
            string5.getClass();
            return string5;
        }
        if (!boolIsExSystemServiceDisabled.booleanValue()) {
            if (exSystemServiceMarker != null && !Intrinsics.areEqual(exSystemServiceMarker.bootId, string2)) {
                deleteExSystemServiceMarkerIfRegular();
            }
            String string6 = new JSONObject().put("outcome", "ALREADY_ENABLED").put("trigger", ((OplusExSystemServiceRestore$PostbootGate$Proceed) traceEvaluatePostboot).trigger).toString();
            string6.getClass();
            return string6;
        }
        try {
            objCreateFailure3 = exec$default(this, OplusExSystemServiceRestore.ENABLE_ARGV, 10L, null, 4, null);
        } catch (Throwable th3) {
            objCreateFailure3 = ResultKt.createFailure(th3);
        }
        Object obj3 = objCreateFailure3;
        try {
            objCreateFailure4 = exec$default(this, OplusExSystemServiceRestore.START_SCREENSHOT_SERVICE_ARGV, 10L, null, 4, null);
        } catch (Throwable th4) {
            objCreateFailure4 = ResultKt.createFailure(th4);
        }
        if (!Intrinsics.areEqual(isExSystemServiceDisabled(), Boolean.FALSE)) {
            String string7 = new JSONObject().put("outcome", "FAILED").put("trigger", ((OplusExSystemServiceRestore$PostbootGate$Proceed) traceEvaluatePostboot).trigger).put("enableOk", !(obj3 instanceof Result.Failure)).put("serviceStarted", !(objCreateFailure4 instanceof Result.Failure)).toString();
            string7.getClass();
            return string7;
        }
        if (exSystemServiceMarker != null && !Intrinsics.areEqual(exSystemServiceMarker.bootId, string2)) {
            deleteExSystemServiceMarkerIfRegular();
        }
        String string8 = new JSONObject().put("outcome", "RESTORED").put("trigger", ((OplusExSystemServiceRestore$PostbootGate$Proceed) traceEvaluatePostboot).trigger).put("serviceStarted", !(objCreateFailure4 instanceof Result.Failure)).toString();
        string8.getClass();
        return string8;
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public String restoreOta() {
        return unquiesceKeepOta(false);
    }

    public final boolean retireIfIdle() {
        boolean z;
        synchronized (this.lifetime) {
            z = false;
            if (this.calls == 0 && !getRootAttemptPending()) {
                this.retiring = true;
                stopEngineObserver$default(this, false, 1, null);
                z = true;
            }
        }
        return z;
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized String retireKeepRootBeforeReboot(String str, String str2) throws Throwable {
        Throwable th;
        boolean z;
        try {
            try {
                str.getClass();
                str2.getClass();
                String strJob = job(str);
                if (getRootAttemptPending()) {
                    throw new IllegalStateException("CMT_TEMP_ROOT_RETIRE_FAILED: root attempt is still running");
                }
                File file = new File(strJob);
                long jCurrentTimeMillis = System.currentTimeMillis() + 5000;
                while (SimUpgrade.awaitingCommitAutoRetire$default(file)) {
                    try {
                        if (System.currentTimeMillis() >= jCurrentTimeMillis) {
                            break;
                        }
                        Thread.sleep(200L);
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                List<Pair> listInspectPersistentLaunchers = inspectPersistentLaunchers();
                if (listInspectPersistentLaunchers != null && listInspectPersistentLaunchers.isEmpty()) {
                    z = false;
                    break;
                }
                Iterator<T> it = listInspectPersistentLaunchers.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    if (((Pair) it.next()).second != null) {
                        z = true;
                        break;
                    }
                }
                String strKnownPreloadStagingHash = knownPreloadStagingHash();
                boolean z2 = new File(BASE).isDirectory() && !Files.isSymbolicLink(new File(BASE).toPath());
                boolean zHasTmpRootSidecars = hasTmpRootSidecars(false);
                if (!z && strKnownPreloadStagingHash == null && !z2 && !zHasTmpRootSidecars) {
                    try {
                        new File("/data/local/tmp/.cmt-temp-su.sha256").delete();
                    } catch (Throwable th3) {
                        ResultKt.createFailure(th3);
                    }
                    return "CMT_TEMP_ROOT_ALREADY_ARCHIVED";
                }
                String str3 = "/data/local/tmp/cmt-finish-" + UUID.randomUUID();
                if (!existingRootReady() || !Intrinsics.areEqual(getDeployedJob(), strJob) || !Intrinsics.areEqual(getDeployedProfile(), str2) || !new File(CORE).isFile()) {
                    if (!UnsignedKt.listOf((Object[]) new Integer[]{0, 2000}).contains(Integer.valueOf(Process.myUid()))) {
                        throw new IllegalStateException("CMT_TEMP_ROOT_RETIRE_FAILED: shell identity required");
                    }
                    Set set = KeepDataFinish.temporarySuHashes;
                    return exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/sh", "-c", KeepDataFinish.retireOnlyScript$default(null, null, null, str3, strKnownPreloadStagingHash, listInspectPersistentLaunchers)}), 60L, null, 4, null);
                }
                RomProfile romProfileAuthenticatedProfile = authenticatedProfile(str2);
                if (!romProfileAuthenticatedProfile.getCapacityGuard() && !romProfileAuthenticatedProfile.getDevicePolicy()) {
                    Companion.getClass();
                    List list = PrivilegedRootTransport.TCP_CLIENTS;
                    String strRoot = root(Trace.quote(CORE) + " reboot-check " + Companion.quote(strJob), REBOOT_TIMEOUT_SECONDS);
                    Companion.rebootCommand$app(strRoot);
                    Iterator it2 = StringsKt.lineSequence(strRoot).iterator();
                    Object obj = null;
                    while (true) {
                        LinesIterator linesIterator = (LinesIterator) it2;
                        if (!linesIterator.hasNext()) {
                            break;
                        }
                        Object next = linesIterator.next();
                        if (!StringsKt.isBlank((String) next)) {
                            obj = next;
                        }
                    }
                    if (!Intrinsics.areEqual(obj, "normal")) {
                        throw new IllegalStateException("CMT_TEMP_ROOT_RETIRE_FAILED: expected normal reboot mode");
                    }
                }
                prepareKeepIdentity(strJob, "apply");
                String strKeepBootStamp = keepBootStamp(deployKeepFinishUtility());
                Set set2 = KeepDataFinish.temporarySuHashes;
                String deployedHelperHash = getDeployedHelperHash();
                Pattern patternCompile = Pattern.compile("[a-f0-9]{64}");
                patternCompile.getClass();
                deployedHelperHash.getClass();
                if (!patternCompile.matcher(deployedHelperHash).matches()) {
                    deployedHelperHash = null;
                }
                String strRetireOnlyScript$default = KeepDataFinish.retireOnlyScript$default(strJob, deployedHelperHash, strKeepBootStamp, str3, strKnownPreloadStagingHash, listInspectPersistentLaunchers);
                Companion.getClass();
                List list2 = PrivilegedRootTransport.TCP_CLIENTS;
                return root(keepFinishLog("/system/bin/sh -c " + Trace.quote(strRetireOnlyScript$default), strJob, "keep-finish.log", true), 60L);
            } catch (Throwable th4) {
                th = th4;
                th = th;
            }
        } catch (Throwable th5) {
            th = th5;
            th = th;
        }
        throw th;
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized String retirePostbootTemporaryRoot() {
        boolean z;
        String str;
        boolean z2;
        boolean z3;
        Object objCreateFailure;
        String string;
        try {
            if (!getRootAttemptPending() && Process.myUid() == 2000 && !ghostkeyRunning()) {
                List list = TemporaryRootCleanup.persistentLaunchers;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(temporaryLauncher((String) it.next()));
                }
                List list2 = TemporaryRootCleanup.volatileLaunchers;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(temporaryLauncher((String) it2.next()));
                }
                List list3 = TemporaryRootCleanup.persistentLaunchers;
                int iMyUid = Process.myUid();
                boolean zExistingRootReady = existingRootReady();
                boolean z4 = true;
                if (!arrayList2.isEmpty()) {
                    int size = arrayList2.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            z = false;
                            break;
                        }
                        Object obj = arrayList2.get(i);
                        i++;
                        if (!Intrinsics.areEqual(((JSONObject) obj).getString("state"), "ABSENT")) {
                            z = true;
                            break;
                        }
                    }
                } else {
                    z = false;
                    break;
                }
                Object obj2 = null;
                if (iMyUid != 2000) {
                    str = "precondition";
                } else if (zExistingRootReady) {
                    str = "root_active";
                } else {
                    str = z ? "volatile_tmp_active" : null;
                }
                if (str != null) {
                    String string2 = new JSONObject().put("outcome", "SKIPPED").put("reason", str).toString();
                    string2.getClass();
                    return string2;
                }
                int size2 = arrayList.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj3 = arrayList.get(i2);
                    i2++;
                    if (!ArraysKt.toSet(new String[]{"KNOWN", "ABSENT"}).contains(((JSONObject) obj3).getString("state"))) {
                        obj2 = obj3;
                        break;
                    }
                }
                JSONObject jSONObject = (JSONObject) obj2;
                if (jSONObject != null) {
                    String string3 = new JSONObject().put("outcome", "UNKNOWN_SU").put("state", jSONObject.getString("state")).put("path", jSONObject.getString("path")).toString();
                    string3.getClass();
                    return string3;
                }
                List list4 = TemporaryRootCleanup.persistentLaunchers;
                ArrayList arrayListValidatePersistentLaunchers$app = TemporaryRootCleanup.validatePersistentLaunchers$app(arrayList);
                if (!arrayListValidatePersistentLaunchers$app.isEmpty()) {
                    int size3 = arrayListValidatePersistentLaunchers$app.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size3) {
                            z2 = false;
                            break;
                        }
                        Object obj4 = arrayListValidatePersistentLaunchers$app.get(i3);
                        i3++;
                        if (((Pair) obj4).second != null) {
                            z2 = true;
                            break;
                        }
                    }
                } else {
                    z2 = false;
                    break;
                }
                String strKnownPreloadStagingHash = knownPreloadStagingHash();
                boolean z5 = new File(BASE).isDirectory() && !Files.isSymbolicLink(new File(BASE).toPath());
                Path path = new File("/data/local/tmp/pkl").toPath();
                LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
                boolean zIsRegularFile = Files.isRegularFile(path, linkOption);
                boolean zHasTmpRootSidecars = hasTmpRootSidecars(true);
                if (!z2 && strKnownPreloadStagingHash == null && !z5 && !zIsRegularFile && !zHasTmpRootSidecars) {
                    try {
                        new File("/data/local/tmp/.cmt-temp-su.sha256").delete();
                    } catch (Throwable th) {
                        ResultKt.createFailure(th);
                    }
                    String string4 = new JSONObject().put("outcome", "ALREADY_CLEAN").put("movedSu", false).put("movedCore", false).toString();
                    string4.getClass();
                    return string4;
                }
                File file = new File("/data/local/tmp/.cmt-temp-cleanup");
                if (Files.notExists(file.toPath(), linkOption)) {
                    if (!file.mkdir()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    Os.chmod(file.getPath(), 448);
                }
                StructStat structStatLstat = Os.lstat(file.getPath());
                if (!OsConstants.S_ISDIR(structStatLstat.st_mode) || structStatLstat.st_uid != 2000 || (structStatLstat.st_mode & 511) != 448) {
                    throw new IllegalStateException("Invalid ADB cleanup directory");
                }
                String string5 = UUID.randomUUID().toString();
                string5.getClass();
                List list5 = TemporaryRootCleanup.persistentLaunchers;
                String strDirectory = TemporaryRootCleanup.directory(string5);
                File file2 = new File(strDirectory);
                if (!file2.mkdir()) {
                    throw new IllegalStateException("Operation already exists");
                }
                Os.chmod(file2.getPath(), 448);
                String string6 = StringsKt.trim(FilesKt.readText(new File("/proc/sys/kernel/random/boot_id"), Charsets.UTF_8)).toString();
                SimUpgrade simUpgrade = JobStore.Companion;
                SimUpgrade.atomic(new File(file2, "cleanup.sh"), TemporaryRootCleanup.postbootRetireScript$default(string5, string6, strKnownPreloadStagingHash, z5, arrayListValidatePersistentLaunchers$app));
                String strExec$default = exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/sh", strDirectory + "/cleanup.sh"}), 30L, null, 4, null);
                List list6 = TemporaryRootCleanup.persistentLaunchers;
                if (list6 != null && list6.isEmpty()) {
                    z3 = true;
                    break;
                }
                Iterator it3 = list6.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        z3 = true;
                        break;
                    }
                    if (!Intrinsics.areEqual(temporaryLauncher((String) it3.next()).getString("state"), "ABSENT")) {
                        z3 = false;
                        break;
                    }
                }
                if (z3) {
                    try {
                        List list7 = TemporaryRootCleanup.persistentLaunchers;
                        objCreateFailure = exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/sh", "-c", TemporaryRootCleanup.hardPurgeForPlayIntegrityScript(string6, true, false)}), 30L, null, 4, null);
                    } catch (Throwable th2) {
                        objCreateFailure = ResultKt.createFailure(th2);
                    }
                    if (objCreateFailure instanceof Result.Failure) {
                        objCreateFailure = "";
                    }
                    String str2 = (String) objCreateFailure;
                    releaseAndCleanStaleRootLockAfterPurge();
                    if (StringsKt.isBlank(str2)) {
                        string = StringsKt.trim(strExec$default).toString();
                    } else {
                        string = StringsKt.trim(strExec$default).toString() + "\n" + StringsKt.trim(str2).toString();
                    }
                } else {
                    string = StringsKt.trim(strExec$default).toString();
                }
                JSONObject jSONObjectPut = new JSONObject().put("outcome", z3 ? "CLEANED" : "PARTIAL").put("operationId", string5).put("movedSu", z2 && z3);
                if (!z5 || new File(BASE).exists()) {
                    z4 = false;
                }
                String string7 = jSONObjectPut.put("movedCore", z4).put("detail", StringsKt.takeLast(512, string)).toString();
                string7.getClass();
                return string7;
                throw th;
            }
            String string8 = new JSONObject().put("outcome", "SKIPPED").put("reason", "precondition").toString();
            string8.getClass();
            return string8;
        } catch (Throwable th3) {
            throw th3;
        }
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public boolean rootAvailable() {
        return existingRootReady();
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public String rootLog() {
        return this.rootTransport.readRootLogJson();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized String rootOnce(String str) {
        boolean z;
        String strAcquireOnce;
        try {
            str.getClass();
            String strJob = job(str);
            if (Intrinsics.areEqual(strJob, getDeployedJob())) {
                HistoricalSessionPolicy historicalSessionPolicy = HistoricalSessionPolicy.INSTANCE;
                String deployedPhase = getDeployedPhase();
                deployedPhase.getClass();
                boolean z2 = true;
                if (deployedPhase.equals("root") || deployedPhase.equals("boot-check")) {
                    if (this.rootTransport.existingRootOnly) {
                        throw new IllegalStateException("Profile này chỉ dùng quyền root do chủ máy cấp.");
                    }
                    String deployedRootHash = getDeployedRootHash();
                    if (getDeviceIsVivo() || Process.myUid() != 2000) {
                        z = false;
                    } else {
                        Regex regex = OplusExSystemServiceRestore.UUID_DIR_REGEX;
                        deployedRootHash.getClass();
                        if (OplusExSystemServiceRestore.DISABLING_PRELOAD_HASHES.contains(deployedRootHash)) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    if (!z || readExSystemServiceMarker() == null) {
                        z2 = false;
                    }
                    Boolean boolIsExSystemServiceDisabled = (!z || z2) ? null : isExSystemServiceDisabled();
                    try {
                        PrivilegedRootTransport privilegedRootTransport = this.rootTransport;
                        ShellBridge$$ExternalSyntheticLambda8 shellBridge$$ExternalSyntheticLambda8 = new ShellBridge$$ExternalSyntheticLambda8();
                        shellBridge$$ExternalSyntheticLambda8.f$1 = str;
                        shellBridge$$ExternalSyntheticLambda8.f$0 = this;
                        VarHandle.storeStoreFence();
                        strAcquireOnce = privilegedRootTransport.acquireOnce(strJob, shellBridge$$ExternalSyntheticLambda8);
                        if (z && !z2 && Intrinsics.areEqual(boolIsExSystemServiceDisabled, Boolean.FALSE) && OplusExSystemServiceRestore.shouldRecordMarkerAfterRootOnce(deployedRootHash, boolIsExSystemServiceDisabled, isExSystemServiceDisabled())) {
                            try {
                                String name = new File(strJob).getName();
                                name.getClass();
                                recordExSystemServiceMarker(deployedRootHash, name);
                            } catch (Throwable th) {
                                ResultKt.createFailure(th);
                            }
                        }
                    } catch (Throwable th2) {
                        if (z && !z2 && Intrinsics.areEqual(boolIsExSystemServiceDisabled, Boolean.FALSE) && OplusExSystemServiceRestore.shouldRecordMarkerAfterRootOnce(deployedRootHash, boolIsExSystemServiceDisabled, isExSystemServiceDisabled())) {
                            try {
                                String name2 = new File(strJob).getName();
                                name2.getClass();
                                recordExSystemServiceMarker(deployedRootHash, name2);
                            } catch (Throwable th3) {
                                ResultKt.createFailure(th3);
                            }
                        }
                        throw th2;
                    }
                }
            }
            throw new IllegalStateException("Root requires its own licensed deployment");
        } catch (Throwable th4) {
            throw th4;
        }
        return strAcquireOnce;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 18551. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized java.lang.String runVivoDeviceNoticeFix(java.lang.String r25, java.lang.String r26, long r27) {
        /*
            Method dump skipped, instruction units count: 1855
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.core.ShellBridge.runVivoDeviceNoticeFix(java.lang.String, java.lang.String, long):java.lang.String");
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized String runVivoGnssQuickFix() {
        return runVivoGnssQuickFixV3(false, false);
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized String runVivoGnssQuickFixEx(boolean z) {
        return runVivoGnssQuickFixV3(z, false);
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized String runVivoGnssQuickFixV3(boolean z, boolean z2) throws Throwable {
        try {
            try {
                if (!UnsignedKt.listOf((Object[]) new Integer[]{0, 2000}).contains(Integer.valueOf(Process.myUid()))) {
                    throw new IllegalStateException("CMT_VIVO_GNSS_SHELL_REQUIRED");
                }
                Regex regex = VivoGnssQuickFix.PACKAGE_NAME_RE;
                return VivoGnssQuickFix.parseQuickFixOutput(exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/sh", "-c", VivoGnssQuickFix.buildQuickFixScript$default(z, z2)}), 30L, null, 4, null)).toJson();
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0069 A[Catch: all -> 0x0066, TryCatch #1 {all -> 0x0066, blocks: (B:3:0x0001, B:5:0x000e, B:7:0x0014, B:9:0x002e, B:15:0x0056, B:18:0x005d, B:31:0x00af, B:14:0x0052, B:23:0x0069, B:25:0x006d, B:27:0x0077, B:29:0x008e, B:34:0x00df, B:35:0x00e6, B:36:0x00e7, B:37:0x00ee, B:38:0x00ef, B:39:0x00f6, B:40:0x00f7, B:41:0x00fe, B:11:0x0044), top: B:46:0x0001, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x006d A[Catch: all -> 0x0066, TryCatch #1 {all -> 0x0066, blocks: (B:3:0x0001, B:5:0x000e, B:7:0x0014, B:9:0x002e, B:15:0x0056, B:18:0x005d, B:31:0x00af, B:14:0x0052, B:23:0x0069, B:25:0x006d, B:27:0x0077, B:29:0x008e, B:34:0x00df, B:35:0x00e6, B:36:0x00e7, B:37:0x00ee, B:38:0x00ef, B:39:0x00f6, B:40:0x00f7, B:41:0x00fe, B:11:0x0044), top: B:46:0x0001, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0077 A[Catch: all -> 0x0066, TryCatch #1 {all -> 0x0066, blocks: (B:3:0x0001, B:5:0x000e, B:7:0x0014, B:9:0x002e, B:15:0x0056, B:18:0x005d, B:31:0x00af, B:14:0x0052, B:23:0x0069, B:25:0x006d, B:27:0x0077, B:29:0x008e, B:34:0x00df, B:35:0x00e6, B:36:0x00e7, B:37:0x00ee, B:38:0x00ef, B:39:0x00f6, B:40:0x00f7, B:41:0x00fe, B:11:0x0044), top: B:46:0x0001, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x008e A[Catch: all -> 0x0066, TryCatch #1 {all -> 0x0066, blocks: (B:3:0x0001, B:5:0x000e, B:7:0x0014, B:9:0x002e, B:15:0x0056, B:18:0x005d, B:31:0x00af, B:14:0x0052, B:23:0x0069, B:25:0x006d, B:27:0x0077, B:29:0x008e, B:34:0x00df, B:35:0x00e6, B:36:0x00e7, B:37:0x00ee, B:38:0x00ef, B:39:0x00f6, B:40:0x00f7, B:41:0x00fe, B:11:0x0044), top: B:46:0x0001, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00e7 A[Catch: all -> 0x0066, TryCatch #1 {all -> 0x0066, blocks: (B:3:0x0001, B:5:0x000e, B:7:0x0014, B:9:0x002e, B:15:0x0056, B:18:0x005d, B:31:0x00af, B:14:0x0052, B:23:0x0069, B:25:0x006d, B:27:0x0077, B:29:0x008e, B:34:0x00df, B:35:0x00e6, B:36:0x00e7, B:37:0x00ee, B:38:0x00ef, B:39:0x00f6, B:40:0x00f7, B:41:0x00fe, B:11:0x0044), top: B:46:0x0001, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ef A[Catch: all -> 0x0066, TryCatch #1 {all -> 0x0066, blocks: (B:3:0x0001, B:5:0x000e, B:7:0x0014, B:9:0x002e, B:15:0x0056, B:18:0x005d, B:31:0x00af, B:14:0x0052, B:23:0x0069, B:25:0x006d, B:27:0x0077, B:29:0x008e, B:34:0x00df, B:35:0x00e6, B:36:0x00e7, B:37:0x00ee, B:38:0x00ef, B:39:0x00f6, B:40:0x00f7, B:41:0x00fe, B:11:0x0044), top: B:46:0x0001, inners: #0 }] */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ad, code lost:
    
        if (r1.equals(r0.deploymentHelperHash("run", r3)) != false) goto L31;
     */
    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized java.lang.String runVivoPostFix(java.lang.String r5) {
        /*
            Method dump skipped, instruction units count: 257
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.core.ShellBridge.runVivoPostFix(java.lang.String):java.lang.String");
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized String runVivoStage2Sm31(String str) {
        String strJob;
        String strVivoRfEnvPrefix;
        try {
            str.getClass();
            strJob = job(str);
            RomProfile romProfileDeployedRuntimeProfile = deployedRuntimeProfile();
            if (!romProfileDeployedRuntimeProfile.getVivoSm31Stage2() && !romProfileDeployedRuntimeProfile.getVivoRfUpgrade() && !romProfileDeployedRuntimeProfile.getVivoPreloadStage2() && !romProfileDeployedRuntimeProfile.getVivoCnCamera()) {
                throw new IllegalStateException("VIVO_V3_STANDALONE_REQUIRED");
            }
            if (!Intrinsics.areEqual(strJob, getDeployedJob()) || getRootAttemptPending() || !existingRootReady()) {
                throw new IllegalStateException("CMT_VIVO_SM31_ROOT_REQUIRED");
            }
            SimUpgrade simUpgrade = WorkerObservation.Companion;
            String strWorkerStatus = workerStatus(strJob);
            simUpgrade.getClass();
            SimUpgrade.parse(strWorkerStatus).requireIdle();
            prepareRootRuntime();
            strVivoRfEnvPrefix = vivoRfEnvPrefix(romProfileDeployedRuntimeProfile);
            Companion.getClass();
            List list = PrivilegedRootTransport.TCP_CLIENTS;
        } catch (Throwable th) {
            throw th;
        }
        return root(strVivoRfEnvPrefix + Trace.quote(CORE) + " run " + Companion.quote(strJob), 300L);
    }

    /* JADX WARN: Code duplicated, block: B:206:0x04c5 A[Catch: all -> 0x0474, TRY_ENTER, TryCatch #14 {all -> 0x0474, blocks: (B:187:0x0455, B:188:0x0473, B:206:0x04c5, B:208:0x04cd, B:209:0x04d5, B:213:0x050e, B:214:0x0511, B:201:0x048a, B:202:0x04b6, B:203:0x04b7, B:204:0x04c2, B:210:0x04fb), top: B:249:0x0116, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:208:0x04cd A[Catch: all -> 0x0474, TryCatch #14 {all -> 0x0474, blocks: (B:187:0x0455, B:188:0x0473, B:206:0x04c5, B:208:0x04cd, B:209:0x04d5, B:213:0x050e, B:214:0x0511, B:201:0x048a, B:202:0x04b6, B:203:0x04b7, B:204:0x04c2, B:210:0x04fb), top: B:249:0x0116, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:221:0x0520 A[Catch: all -> 0x0077, TRY_LEAVE, TryCatch #16 {all -> 0x0077, blocks: (B:4:0x0011, B:6:0x001a, B:12:0x002a, B:15:0x002f, B:17:0x0033, B:19:0x003f, B:21:0x0045, B:23:0x004b, B:25:0x0059, B:27:0x0065, B:48:0x00b9, B:50:0x00c3, B:52:0x00cf, B:57:0x00d8, B:62:0x00ec, B:63:0x0116, B:170:0x0417, B:172:0x041d, B:177:0x0442, B:169:0x0414, B:219:0x051a, B:221:0x0520, B:227:0x0546, B:226:0x0543, B:218:0x0517, B:30:0x007a, B:31:0x0081, B:33:0x0084, B:35:0x008e, B:37:0x009a, B:39:0x00a0, B:41:0x00a6, B:43:0x00ac, B:45:0x00b2, B:228:0x0547, B:229:0x054e, B:230:0x054f, B:231:0x0556, B:232:0x0557, B:233:0x055e, B:11:0x0026, B:234:0x055f, B:235:0x0566, B:174:0x0427, B:223:0x052a, B:8:0x0020, B:166:0x040f, B:215:0x0512), top: B:252:0x0011, inners: #0, #1, #5, #12, #15 }] */
    /* JADX WARN: Code duplicated, block: B:264:? A[Catch: all -> 0x0474, SYNTHETIC, TRY_LEAVE, TryCatch #14 {all -> 0x0474, blocks: (B:187:0x0455, B:188:0x0473, B:206:0x04c5, B:208:0x04cd, B:209:0x04d5, B:213:0x050e, B:214:0x0511, B:201:0x048a, B:202:0x04b6, B:203:0x04b7, B:204:0x04c2, B:210:0x04fb), top: B:249:0x0116, inners: #10 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r26v0, types: [com.xuannguyen.cmtoppo.core.ShellBridge] */
    /* JADX WARN: Type inference failed for: r27v0, types: [java.lang.CharSequence, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r27v1 */
    /* JADX WARN: Type inference failed for: r27v17 */
    /* JADX WARN: Type inference failed for: r27v18 */
    /* JADX WARN: Type inference failed for: r27v19 */
    /* JADX WARN: Type inference failed for: r27v2 */
    /* JADX WARN: Type inference failed for: r27v20 */
    /* JADX WARN: Type inference failed for: r27v23 */
    /* JADX WARN: Type inference failed for: r27v24 */
    /* JADX WARN: Type inference failed for: r27v26 */
    /* JADX WARN: Type inference failed for: r27v27 */
    /* JADX WARN: Type inference failed for: r27v28 */
    /* JADX WARN: Type inference failed for: r27v29 */
    /* JADX WARN: Type inference failed for: r27v3, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r27v30 */
    /* JADX WARN: Type inference failed for: r27v31 */
    /* JADX WARN: Type inference failed for: r27v7 */
    /* JADX WARN: Type inference failed for: r27v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [long] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized String runVivoZaloAudioFix(String str, boolean z) {
        Object objCreateFailure;
        String str2;
        ?? r27;
        ?? r9;
        Throwable th;
        ?? r28;
        ?? r10;
        File file;
        ?? r29;
        ?? r11;
        Exception exc;
        String message;
        String string;
        File file2;
        File file3;
        String strBuildApplyFromStagedDirScript;
        List list;
        String json;
        ?? r12 = "/system/bin/rm -rf -- ";
        synchronized (this) {
            try {
                str.getClass();
                if (getRootAttemptPending() || !existingRootReady()) {
                    throw new IllegalStateException("CMT_VIVO_ZALO_AUDIO_ROOT_REQUIRED");
                }
                try {
                    objCreateFailure = deployedRuntimeProfile();
                } catch (Throwable th2) {
                    objCreateFailure = ResultKt.createFailure(th2);
                }
                if (objCreateFailure instanceof Result.Failure) {
                    objCreateFailure = null;
                }
                RomProfile romProfile = (RomProfile) objCreateFailure;
                if (romProfile == null) {
                    throw new IllegalStateException("CMT_VIVO_ZALO_AUDIO_UNAUTHENTICATED");
                }
                Set set = VivoZaloAudioFix.TIER_A_DEVICE_IDS;
                if (!VivoZaloAudioFix.TIER_A_DEVICE_IDS.contains(romProfile.deviceId)) {
                    throw new IllegalStateException("CMT_VIVO_ZALO_AUDIO_MODEL_UNSUPPORTED");
                }
                if (!StringsKt.isBlank(str) && romProfile.getVivoZaloAudio()) {
                    String strJob = job(str);
                    if (!Intrinsics.areEqual(strJob, getDeployedJob()) || !Intrinsics.areEqual(getDeployedPhase(), "run")) {
                        throw new IllegalStateException("CMT_VIVO_ZALO_AUDIO_LICENSE_REQUIRED");
                    }
                    SimUpgrade simUpgrade = WorkerObservation.Companion;
                    String strWorkerStatus = workerStatus(strJob);
                    simUpgrade.getClass();
                    SimUpgrade.parse(strWorkerStatus).requireIdle();
                    str2 = strJob;
                } else {
                    if (z || StringsKt.isBlank(getDeployedJob()) || !Intrinsics.areEqual(getDeployedPhase(), "run") || !(romProfile.getVivoSm31Stage2() || romProfile.getVivoPreloadStage2() || romProfile.getVivoRfUpgrade() || romProfile.getVivoCnCamera() || romProfile.getVivoRegionSwitch())) {
                        throw new IllegalStateException("CMT_VIVO_ZALO_AUDIO_HOOK_UNAUTHORIZED");
                    }
                    str2 = null;
                }
                String vivoSocFamily = romProfile.getVivoSocFamily();
                if (StringsKt.isBlank(vivoSocFamily)) {
                    GeneratedDeviceIdentity generatedDeviceIdentity = (GeneratedDeviceIdentity) GeneratedOemPolicy.DEVICE_IDENTITIES.get(romProfile.deviceId);
                    String str3 = generatedDeviceIdentity != null ? generatedDeviceIdentity.socFamily : null;
                    if (str3 == null) {
                        str3 = "";
                    }
                    vivoSocFamily = str3;
                }
                boolean zEquals = StringsKt__StringsJVMKt.equals(vivoSocFamily, "qcom");
                boolean z2 = !zEquals;
                prepareRootRuntime();
                String str4 = z ? "revert" : "apply";
                if (str2 != null) {
                    byte[] bytes = str4.concat("\n").getBytes(Charsets.UTF_8);
                    bytes.getClass();
                    writeAppOwnedJobFiles(str2, MapsKt__MapsKt.mapOf(TuplesKt.to("vivo.zalo_audio.started", bytes)), UnsignedKt.listOf((Object[]) new String[]{"vivo.zalo_audio.failed", "vivo.zalo_audio.ok", "vivo.zalo_audio.finalized.json", "done"}));
                }
                try {
                    String string2 = UUID.randomUUID().toString();
                    string2.getClass();
                    File file4 = new File("/data/local/tmp", ".cmt_zalo_io_".concat(StringsKt__StringsJVMKt.replace$default(string2, "-", "")));
                    try {
                        try {
                            if (Files.isSymbolicLink(file4.toPath())) {
                                throw new IllegalStateException("CMT_VIVO_ZALO_AUDIO_STAGE_SYMLINK");
                            }
                            String absolutePath = file4.getAbsolutePath();
                            absolutePath.getClass();
                            String strRoot = root(VivoZaloAudioFix.buildStageReadSourcesScript(absolutePath, z2), 30L);
                            if (!StringsKt.contains(strRoot, "CMT_ZALO_AUDIO_SOURCES_STAGED:", false)) {
                                throw new IllegalStateException(("REFUSED/FAILED: vivo_zalo_audio_stage_read_failed (" + StringsKt.takeLast(PSKKeyManager.MAX_KEY_LENGTH_BYTES, StringsKt.trim(strRoot).toString()) + ")").toString());
                            }
                            File file5 = new File(file4, "product.txt");
                            Charset charset = Charsets.UTF_8;
                            String string3 = StringsKt.trim(FilesKt.readText(file5, charset)).toString();
                            File file6 = new File(file4, "has_mtk_voip.txt");
                            if (!file6.isFile()) {
                                file6 = null;
                            }
                            if (file6 != null) {
                                try {
                                    string = StringsKt.trim(FilesKt.readText(file6, charset)).toString();
                                } catch (Exception e) {
                                    exc = e;
                                    file3 = file4;
                                    r12 = 10;
                                    str = file3;
                                    if (str2 == null) {
                                        throw exc;
                                    }
                                    List list2 = ErrorReport.files;
                                    message = exc.getMessage();
                                    if (message == null) {
                                        message = exc.getClass().getSimpleName();
                                    }
                                    byte[] bytes2 = (StringsKt.trim(ErrorReport.redact$app(message)).toString() + "\n").getBytes(Charsets.UTF_8);
                                    bytes2.getClass();
                                    try {
                                        writeAppOwnedJobFiles$default(this, str2, MapsKt__MapsKt.mapOf(TuplesKt.to("vivo.zalo_audio.failed", bytes2)), null, 4, null);
                                        throw exc;
                                    } catch (Throwable th3) {
                                        ResultKt.createFailure(th3);
                                        throw exc;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    file2 = file4;
                                    r10 = 10;
                                    r28 = file2;
                                    try {
                                        FilesKt.deleteRecursively(r28);
                                    } catch (Throwable th5) {
                                        ResultKt.createFailure(th5);
                                    }
                                    if (r28.exists()) {
                                    }
                                    try {
                                        Companion companion = Companion;
                                        String absolutePath2 = r28.getAbsolutePath();
                                        absolutePath2.getClass();
                                        companion.getClass();
                                        root("/system/bin/rm -rf -- ".concat(Companion.quote(absolutePath2)), r10);
                                        throw th;
                                    } catch (Throwable th6) {
                                        ResultKt.createFailure(th6);
                                        throw th;
                                    }
                                }
                            } else {
                                string = null;
                            }
                            boolean zAreEqual = Intrinsics.areEqual(string, "1");
                            String text = (!zEquals || zAreEqual) ? FilesKt.readText(new File(file4, "speech.xml"), charset) : "";
                            String text2 = (!zEquals || zAreEqual) ? FilesKt.readText(new File(file4, "voip.xml"), charset) : "";
                            String text3 = FilesKt.readText(new File(file4, "wl.xml"), charset);
                            String text4 = FilesKt.readText(new File(file4, "fc.xml"), charset);
                            File file7 = new File(file4, "has_local_prop.txt");
                            if (!file7.isFile()) {
                                file7 = null;
                            }
                            try {
                                VivoZaloAudioPatchPlan vivoZaloAudioPatchPlanBuildPatchPlanFromXmls = VivoZaloAudioFix.buildPatchPlanFromXmls(string3, text, text2, text3, text4, z2, Intrinsics.areEqual(file7 != null ? StringsKt.trim(FilesKt.readText(file7, charset)).toString() : null, "1") ? FilesKt.readText(new File(file4, "local.prop"), charset) : null);
                                File file8 = new File(file4, "out");
                                if (!file8.mkdir()) {
                                    try {
                                        if (!file8.isDirectory()) {
                                            throw new IllegalStateException("CMT_VIVO_ZALO_AUDIO_STAGE_MKDIR");
                                        }
                                    } catch (Exception e2) {
                                        exc = e2;
                                        str = file4;
                                        r12 = 10;
                                        if (str2 == null) {
                                            throw exc;
                                        }
                                        List list3 = ErrorReport.files;
                                        message = exc.getMessage();
                                        if (message == null) {
                                            message = exc.getClass().getSimpleName();
                                        }
                                        byte[] bytes3 = (StringsKt.trim(ErrorReport.redact$app(message)).toString() + "\n").getBytes(Charsets.UTF_8);
                                        bytes3.getClass();
                                        writeAppOwnedJobFiles$default(this, str2, MapsKt__MapsKt.mapOf(TuplesKt.to("vivo.zalo_audio.failed", bytes3)), null, 4, null);
                                        throw exc;
                                    } catch (Throwable th7) {
                                        th = th7;
                                        r28 = file4;
                                        r10 = 10;
                                        FilesKt.deleteRecursively(r28);
                                        if (r28.exists()) {
                                        }
                                        Companion companion2 = Companion;
                                        String absolutePath3 = r28.getAbsolutePath();
                                        absolutePath3.getClass();
                                        companion2.getClass();
                                        root("/system/bin/rm -rf -- ".concat(Companion.quote(absolutePath3)), r10);
                                        throw th;
                                    }
                                }
                                Os.chmod(file8.getAbsolutePath(), 448);
                                boolean z3 = vivoZaloAudioPatchPlanBuildPatchPlanFromXmls.mtkVoipApplicable;
                                if (z) {
                                    if (z3) {
                                        SimUpgrade simUpgrade2 = JobStore.Companion;
                                        SimUpgrade.atomic(new File(file8, "stock_voip.xml"), vivoZaloAudioPatchPlanBuildPatchPlanFromXmls.stockVoipXml);
                                    }
                                    SimUpgrade simUpgrade3 = JobStore.Companion;
                                    SimUpgrade.atomic(new File(file8, "stock_wl.xml"), vivoZaloAudioPatchPlanBuildPatchPlanFromXmls.stockWhitelistXml);
                                    SimUpgrade.atomic(new File(file8, "stock_fc.xml"), vivoZaloAudioPatchPlanBuildPatchPlanFromXmls.stockFeatureConfigXml);
                                    SimUpgrade.atomic(new File(file8, "stock_local.prop"), vivoZaloAudioPatchPlanBuildPatchPlanFromXmls.revertedLocalProp);
                                    SimUpgrade.atomic(new File(file8, "had_orig_local_prop.txt"), vivoZaloAudioPatchPlanBuildPatchPlanFromXmls.hadOriginalLocalProp ? "1\n" : "0\n");
                                } else {
                                    if (z3) {
                                        SimUpgrade simUpgrade4 = JobStore.Companion;
                                        SimUpgrade.atomic(new File(file8, "VoIPVol_AudioParam.xml"), vivoZaloAudioPatchPlanBuildPatchPlanFromXmls.patchedVoipXml);
                                    }
                                    SimUpgrade simUpgrade5 = JobStore.Companion;
                                    SimUpgrade.atomic(new File(file8, "wl.xml"), vivoZaloAudioPatchPlanBuildPatchPlanFromXmls.patchedWhitelistXml);
                                    SimUpgrade.atomic(new File(file8, "fc.xml"), vivoZaloAudioPatchPlanBuildPatchPlanFromXmls.patchedFeatureConfigXml);
                                    SimUpgrade.atomic(new File(file8, "local.prop"), vivoZaloAudioPatchPlanBuildPatchPlanFromXmls.patchedLocalProp);
                                }
                                if (z) {
                                    String absolutePath4 = file8.getAbsolutePath();
                                    absolutePath4.getClass();
                                    strBuildApplyFromStagedDirScript = VivoZaloAudioFix.buildRevertFromStagedDirScript(absolutePath4, vivoZaloAudioPatchPlanBuildPatchPlanFromXmls.mtkVoipApplicable);
                                } else {
                                    String absolutePath5 = file8.getAbsolutePath();
                                    absolutePath5.getClass();
                                    strBuildApplyFromStagedDirScript = VivoZaloAudioFix.buildApplyFromStagedDirScript(absolutePath5, vivoZaloAudioPatchPlanBuildPatchPlanFromXmls.mtkVoipApplicable);
                                }
                                String strRoot2 = root(strBuildApplyFromStagedDirScript, 45L);
                                String str5 = str4;
                                file = file4;
                                try {
                                    String str6 = strRoot2 + "\n" + exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/sh", "-c", "echo \"===CMT_ZALO_WL_PARCEL===\"\n/system/bin/service call vivoaudiopolicy 32 s16 vivo_audio_policy_speakerphone_without_touch_whitelist 2>&1 || true\necho \"===CMT_ZALO_POM_PARCEL===\"\n/system/bin/service call vivoaudiopolicy 36 s16 persist.vivo.audio.feature.apps.pommode s16 com.zing.zalo 2>&1 || true\necho \"===CMT_ZALO_COLLATERAL_PARCEL===\"\n/system/bin/service call vivoaudiopolicy 7 s16 vivo_audio_policy_speakerphone_permitincall_whitelist 2>&1 || true\necho \"===CMT_ZALO_END===\""}), 15L, null, 4, null);
                                    String str7 = z ? "REVERT" : "APPLY";
                                    String str8 = vivoZaloAudioPatchPlanBuildPatchPlanFromXmls.product;
                                    if (z) {
                                        try {
                                            list = EmptyList.INSTANCE;
                                        } catch (Exception e3) {
                                            exc = e3;
                                            file3 = file;
                                            r12 = 10;
                                            str = file3;
                                            if (str2 == null) {
                                                throw exc;
                                            }
                                            List list4 = ErrorReport.files;
                                            message = exc.getMessage();
                                            if (message == null) {
                                                message = exc.getClass().getSimpleName();
                                            }
                                            byte[] bytes4 = (StringsKt.trim(ErrorReport.redact$app(message)).toString() + "\n").getBytes(Charsets.UTF_8);
                                            bytes4.getClass();
                                            writeAppOwnedJobFiles$default(this, str2, MapsKt__MapsKt.mapOf(TuplesKt.to("vivo.zalo_audio.failed", bytes4)), null, 4, null);
                                            throw exc;
                                        } catch (Throwable th8) {
                                            th = th8;
                                            file2 = file;
                                            r10 = 10;
                                            r28 = file2;
                                            FilesKt.deleteRecursively(r28);
                                            if (r28.exists()) {
                                            }
                                            Companion companion3 = Companion;
                                            String absolutePath6 = r28.getAbsolutePath();
                                            absolutePath6.getClass();
                                            companion3.getClass();
                                            root("/system/bin/rm -rf -- ".concat(Companion.quote(absolutePath6)), r10);
                                            throw th;
                                        }
                                    } else {
                                        list = vivoZaloAudioPatchPlanBuildPatchPlanFromXmls.patchedVoipParamIds;
                                    }
                                    VivoZaloAudioFixResult verifyOutput$default = VivoZaloAudioFix.parseVerifyOutput$default(str6, str7, str8, list, vivoZaloAudioPatchPlanBuildPatchPlanFromXmls.warnings, 32);
                                    if (!verifyOutput$default.getAllPassed()) {
                                        throw new IllegalStateException(("REFUSED/FAILED: vivo_zalo_audio_verify_failed (" + verifyOutput$default.toJson() + ")").toString());
                                    }
                                    if (str2 != null) {
                                        JSONObject jSONObjectPut = new JSONObject().put("schema", 1).put("verified", true).put("mode", str5).put("product", vivoZaloAudioPatchPlanBuildPatchPlanFromXmls.product).put("mtkVoipApplicable", vivoZaloAudioPatchPlanBuildPatchPlanFromXmls.mtkVoipApplicable);
                                        Object obj = verifyOutput$default.telecomVideoSpeakerPropPersisted;
                                        if (obj == null) {
                                            obj = JSONObject.NULL;
                                        }
                                        String str9 = jSONObjectPut.put("telecomVideoSpeakerPropPersisted", obj).put("voipPatchedIds", new JSONArray(z ? EmptyList.INSTANCE : vivoZaloAudioPatchPlanBuildPatchPlanFromXmls.patchedVoipParamIds)).put("halReloadObserved", verifyOutput$default.halReloadObserved).put("rootPurged", false) + "\n";
                                        byte[] bytes5 = str9.getBytes(charset);
                                        bytes5.getClass();
                                        Pair pair = TuplesKt.to("vivo.zalo_audio.ok", bytes5);
                                        byte[] bytes6 = ("INSTALL_COMMITTED; vivo_zalo_audio_ok; mode=" + str5 + "\n").getBytes(charset);
                                        bytes6.getClass();
                                        writeAppOwnedJobFiles(str2, MapsKt__MapsKt.mapOf(pair, TuplesKt.to("done", bytes6)), UnsignedKt.listOf("vivo.zalo_audio.failed"));
                                    }
                                    json = verifyOutput$default.toJson();
                                    try {
                                        FilesKt.deleteRecursively(file);
                                    } catch (Throwable th9) {
                                        ResultKt.createFailure(th9);
                                    }
                                    if (file.exists() || Files.isSymbolicLink(file.toPath())) {
                                        try {
                                            Companion companion4 = Companion;
                                            String absolutePath7 = file.getAbsolutePath();
                                            absolutePath7.getClass();
                                            companion4.getClass();
                                            root("/system/bin/rm -rf -- ".concat(Companion.quote(absolutePath7)), 10L);
                                        } catch (Throwable th10) {
                                            ResultKt.createFailure(th10);
                                        }
                                    }
                                } catch (Exception e4) {
                                    e = e4;
                                    r11 = 10;
                                    r29 = file;
                                    exc = e;
                                    r12 = r11;
                                    str = r29;
                                    if (str2 == null) {
                                        throw exc;
                                    }
                                    List list5 = ErrorReport.files;
                                    message = exc.getMessage();
                                    if (message == null) {
                                        message = exc.getClass().getSimpleName();
                                    }
                                    byte[] bytes7 = (StringsKt.trim(ErrorReport.redact$app(message)).toString() + "\n").getBytes(Charsets.UTF_8);
                                    bytes7.getClass();
                                    writeAppOwnedJobFiles$default(this, str2, MapsKt__MapsKt.mapOf(TuplesKt.to("vivo.zalo_audio.failed", bytes7)), null, 4, null);
                                    throw exc;
                                } catch (Throwable th11) {
                                    th = th11;
                                    r9 = 10;
                                    r27 = file;
                                    th = th;
                                    r10 = r9;
                                    r28 = r27;
                                    FilesKt.deleteRecursively(r28);
                                    if (r28.exists()) {
                                    }
                                    Companion companion5 = Companion;
                                    String absolutePath8 = r28.getAbsolutePath();
                                    absolutePath8.getClass();
                                    companion5.getClass();
                                    root("/system/bin/rm -rf -- ".concat(Companion.quote(absolutePath8)), r10);
                                    throw th;
                                }
                            } catch (Exception e5) {
                                e = e5;
                                r29 = file4;
                                r11 = 10;
                                exc = e;
                                r12 = r11;
                                str = r29;
                            } catch (Throwable th12) {
                                th = th12;
                                r27 = file4;
                                r9 = 10;
                                th = th;
                                r10 = r9;
                                r28 = r27;
                                FilesKt.deleteRecursively(r28);
                                if (r28.exists()) {
                                }
                                Companion companion6 = Companion;
                                String absolutePath9 = r28.getAbsolutePath();
                                absolutePath9.getClass();
                                companion6.getClass();
                                root("/system/bin/rm -rf -- ".concat(Companion.quote(absolutePath9)), r10);
                                throw th;
                            }
                            throw th;
                        } catch (Exception e6) {
                            e = e6;
                            r11 = r12;
                            r29 = str;
                        }
                    } catch (Exception e7) {
                        e = e7;
                        file = file4;
                    } catch (Throwable th13) {
                        th = th13;
                        file = file4;
                    }
                    r11 = 10;
                    r29 = file;
                    exc = e;
                    r12 = r11;
                    str = r29;
                    if (str2 == null) {
                        throw exc;
                    }
                    List list6 = ErrorReport.files;
                    message = exc.getMessage();
                    if (message == null) {
                        message = exc.getClass().getSimpleName();
                    }
                    byte[] bytes8 = (StringsKt.trim(ErrorReport.redact$app(message)).toString() + "\n").getBytes(Charsets.UTF_8);
                    bytes8.getClass();
                    writeAppOwnedJobFiles$default(this, str2, MapsKt__MapsKt.mapOf(TuplesKt.to("vivo.zalo_audio.failed", bytes8)), null, 4, null);
                    throw exc;
                } catch (Throwable th14) {
                    th = th14;
                    r9 = r12;
                    r27 = str;
                    th = th;
                    r10 = r9;
                    r28 = r27;
                    FilesKt.deleteRecursively(r28);
                    if (r28.exists() && !Files.isSymbolicLink(r28.toPath())) {
                        throw th;
                    }
                    Companion companion7 = Companion;
                    String absolutePath10 = r28.getAbsolutePath();
                    absolutePath10.getClass();
                    companion7.getClass();
                    root("/system/bin/rm -rf -- ".concat(Companion.quote(absolutePath10)), r10);
                    throw th;
                }
            } catch (Throwable th15) {
                throw th15;
            }
        }
        return json;
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public boolean running(String str) throws JSONException {
        str.getClass();
        SimUpgrade simUpgrade = WorkerObservation.Companion;
        String strWorkerStatus = workerStatus(str);
        simUpgrade.getClass();
        int iOrdinal = SimUpgrade.parse(strWorkerStatus).ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return true;
            }
            Util$$ExternalSyntheticLambda2.m$1("CMT_ROOT_PROBE_UNCONFIRMED: worker status unknown or another job is active");
        }
        return false;
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public String simLockStatus() {
        String string = new JSONObject().put("simState", StringsKt.trim(exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/getprop", "gsm.sim.state"}), 5L, null, 4, null)).toString()).put("regionLock", StringsKt.trim(exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/getprop", "persist.sys.oplus.radio.globalregionlock"}), 5L, null, 4, null)).toString()).put("operatorLock", StringsKt.trim(exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/getprop", "persist.sys.oplus.simlockoperator"}), 5L, null, 4, null)).toString()).put("subsidyLock", StringsKt.trim(exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/getprop", "persist.subsidylock.lockstatus"}), 5L, null, 4, null)).toString()).toString();
        string.getClass();
        return string;
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public String simUpgradeStatus() {
        Object objCreateFailure;
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            boolean z = true;
            if (Intrinsics.areEqual(StringsKt.trim(exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/getprop", "ro.boot.prjname"}), 5L, null, 4, null)).toString(), "26015")) {
                JSONObject jSONObjectPut = new JSONObject().put("bootId", StringsKt.trim(FilesKt.readText(new File("/proc/sys/kernel/random/boot_id"), Charsets.UTF_8)).toString()).put("updateEngineRunning", Intrinsics.areEqual(StringsKt.trim(exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/getprop", "init.svc.update_engine"}), 5L, null, 4, null)).toString(), "running")).put("selinuxEnforcing", Intrinsics.areEqual(StringsKt.trim(exec$default(this, UnsignedKt.listOf("/system/bin/getenforce"), 5L, null, 4, null)).toString(), "Enforcing")).put("attestationDevice", StringsKt.trim(exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/getprop", "ro.product.device_for_attestation"}), 5L, null, 4, null)).toString()).put("attestationProduct", StringsKt.trim(exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/getprop", "ro.product.name_for_attestation"}), 5L, null, 4, null)).toString()).put("attestationModel", StringsKt.trim(exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/getprop", "ro.product.model_for_attestation"}), 5L, null, 4, null)).toString());
                for (Triple triple : UnsignedKt.listOf((Object[]) new Triple[]{new Triple("super", "size", "superBytes"), new Triple("userdata", "start", "userdataStartBytes")})) {
                    String str = (String) triple.first;
                    String str2 = (String) triple.second;
                    String str3 = (String) triple.third;
                    try {
                        jSONObjectPut.put(str3, simUpgradeStatus$blockValue(this, str, str2));
                    } catch (Exception e) {
                        jSONObjectPut.put(str3 + "Error", StringsKt.take(1024, e.getClass().getSimpleName() + ": " + e.getMessage()));
                    }
                }
                try {
                    JSONObject jSONObjectStatus = OtaBlock.status();
                    if (!jSONObjectStatus.optBoolean("present") || jSONObjectStatus.optBoolean("blocked")) {
                        z = false;
                    }
                    jSONObjectPut.put("otaAvailable", z);
                } catch (Exception e2) {
                    jSONObjectPut.put("otaStatusError", StringsKt.take(1024, e2.getClass().getSimpleName() + ": " + e2.getMessage()));
                }
                try {
                    objCreateFailure = StringsKt.take(4096, exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/sh", "-c", "ls -ldZ /data/local/tmp/su /data/local/tmp/cmtoppo-core 2>&1; if test -f /data/local/tmp/su && test ! -L /data/local/tmp/su; then stat -c '%u:%g:%a:%h:%s' /data/local/tmp/su; sha256sum /data/local/tmp/su; fi; true"}), 5L, null, 4, null));
                } catch (Throwable th) {
                    objCreateFailure = ResultKt.createFailure(th);
                }
                Throwable thM691exceptionOrNullimpl = Result.m691exceptionOrNullimpl(objCreateFailure);
                if (thM691exceptionOrNullimpl != null) {
                    objCreateFailure = StringsKt.take(1024, thM691exceptionOrNullimpl.getClass().getSimpleName() + ": " + thM691exceptionOrNullimpl.getMessage());
                }
                jSONObjectPut.put("temporaryRoot", objCreateFailure);
                String string = jSONObjectPut.toString();
                string.getClass();
                Binder.restoreCallingIdentity(jClearCallingIdentity);
                return string;
            }
            if (!StringsKt.contains(exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/service", "check", "package"}), 5L, null, 4, null), "Service package: found", false)) {
                throw new IllegalStateException("Package service is not ready");
            }
            String strExec$default = exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/pm", "list", "packages", "com.oplus.ota"}), 15L, null, 4, null);
            Iterator it = StringsKt.lineSequence(strExec$default).iterator();
            while (true) {
                LinesIterator linesIterator = (LinesIterator) it;
                if (!linesIterator.hasNext()) {
                    JSONObject jSONObjectStatus2 = OtaBlock.status();
                    JSONObject jSONObjectPut2 = new JSONObject().put("otaBlocked", jSONObjectStatus2.optBoolean("blocked")).put("otaApkSha256", jSONObjectStatus2.optString("apkSha256")).put("otaConfigSha256", jSONObjectStatus2.optString("configSha256")).put("servicesSha256", RomProfileKt.sha256(new FileInputStream(new File("/system/framework/oplus-services.jar")))).put("pluginSha256", RomProfileKt.sha256(new FileInputStream(new File("/system_ext/framework/subsys-channel-lock-plugin.jar"))));
                    Iterator it2 = StringsKt.lineSequence(strExec$default).iterator();
                    while (true) {
                        LinesIterator linesIterator2 = (LinesIterator) it2;
                        if (!linesIterator2.hasNext()) {
                            break;
                        }
                        if (Intrinsics.areEqual(StringsKt.trim((String) linesIterator2.next()).toString(), "package:com.oplus.ota")) {
                            z = false;
                            break;
                        }
                    }
                    String string2 = jSONObjectPut2.put("otaAbsent", z).put("simState", StringsKt.trim(exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/getprop", "gsm.sim.state"}), 5L, null, 4, null)).toString()).put("network", StringsKt.trim(exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/getprop", "gsm.operator.alpha"}), 5L, null, 4, null)).toString()).toString();
                    string2.getClass();
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                    return string2;
                }
                String str4 = (String) linesIterator.next();
                if (!StringsKt.isBlank(str4) && !StringsKt__StringsJVMKt.startsWith(str4, "package:", false)) {
                    throw new IllegalStateException("Package status is not ready");
                }
            }
        } catch (Throwable th2) {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
            throw th2;
        }
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public String stageEvacuatedRom(ParcelFileDescriptor parcelFileDescriptor, String str, long j) {
        parcelFileDescriptor.getClass();
        str.getClass();
        Pattern patternCompile = Pattern.compile("[a-f0-9]{64}");
        patternCompile.getClass();
        if (!patternCompile.matcher(str).matches() || 1 > j || j >= 68719476737L) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        synchronized (this.evacuationLock) {
            File fileEnsureStagingDir = ensureStagingDir("rom");
            File file = new File(fileEnsureStagingDir, str.concat(".zip"));
            File file2 = new File(fileEnsureStagingDir, str.concat(".tmp"));
            file2.delete();
            boolean committed = false;
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        byte[] bArr = new byte[1048576];
                        long j2 = 0;
                        do {
                            int i = autoCloseInputStream.read(bArr);
                            if (i >= 0) {
                                messageDigest.update(bArr, 0, i);
                                fileOutputStream.write(bArr, 0, i);
                                j2 += (long) i;
                            } else {
                                fileOutputStream.getFD().sync();
                                fileOutputStream.close();
                                autoCloseInputStream.close();
                                byte[] bArrDigest = messageDigest.digest();
                                bArrDigest.getClass();
                                StringBuilder sb = new StringBuilder();
                                sb.append((CharSequence) "");
                                int i2 = 0;
                                for (byte b : bArrDigest) {
                                    i2++;
                                    if (i2 > 1) {
                                        sb.append((CharSequence) "");
                                    }
                                    sb.append(stageEvacuatedRom$lambda$406(b));
                                }
                                sb.append((CharSequence) "");
                                String string = sb.toString();
                                if (j2 != j || !string.equals(str)) {
                                    throw new IllegalStateException("EVAC_HASH_MISMATCH");
                                }
                                Os.chmod(file2.getPath(), 384);
                                if (!file2.renameTo(file)) {
                                    throw new IllegalStateException("Check failed.");
                                }
                                committed = true;
                                return "OK";
                            }
                        } while (j2 <= j);
                        throw new IllegalStateException("EVAC_SIZE_EXCEEDED");
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            ResultKt.closeFinally(fileOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        ResultKt.closeFinally(autoCloseInputStream, th3);
                        throw th4;
                    }
                }
            } finally {
                if (!committed) {
                    file2.delete();
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00a4 A[Catch: all -> 0x002f, TryCatch #0 {, blocks: (B:4:0x000f, B:11:0x0032, B:13:0x0036, B:15:0x003a, B:19:0x0043, B:21:0x004e, B:38:0x016f, B:24:0x00a4, B:26:0x00aa, B:28:0x00b3, B:30:0x00b9, B:32:0x00fd, B:33:0x0126, B:35:0x012f, B:37:0x0145), top: B:43:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00aa A[Catch: all -> 0x002f, TryCatch #0 {, blocks: (B:4:0x000f, B:11:0x0032, B:13:0x0036, B:15:0x003a, B:19:0x0043, B:21:0x004e, B:38:0x016f, B:24:0x00a4, B:26:0x00aa, B:28:0x00b3, B:30:0x00b9, B:32:0x00fd, B:33:0x0126, B:35:0x012f, B:37:0x0145), top: B:43:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00fd A[Catch: all -> 0x002f, TryCatch #0 {, blocks: (B:4:0x000f, B:11:0x0032, B:13:0x0036, B:15:0x003a, B:19:0x0043, B:21:0x004e, B:38:0x016f, B:24:0x00a4, B:26:0x00aa, B:28:0x00b3, B:30:0x00b9, B:32:0x00fd, B:33:0x0126, B:35:0x012f, B:37:0x0145), top: B:43:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:35:0x012f A[Catch: all -> 0x002f, TryCatch #0 {, blocks: (B:4:0x000f, B:11:0x0032, B:13:0x0036, B:15:0x003a, B:19:0x0043, B:21:0x004e, B:38:0x016f, B:24:0x00a4, B:26:0x00aa, B:28:0x00b3, B:30:0x00b9, B:32:0x00fd, B:33:0x0126, B:35:0x012f, B:37:0x0145), top: B:43:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:45:0x016f A[EDGE_INSN: B:45:0x016f->B:38:0x016f BREAK  A[LOOP:0: B:33:0x0126->B:47:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0145 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:? A[LOOP:0: B:33:0x0126->B:47:?, LOOP_END, SYNTHETIC] */
    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized String start(String str) {
        String strConcat;
        Iterator it;
        LinesIterator linesIterator;
        RuntimePolicy runtimePolicy;
        str.getClass();
        stopEngineObserver(true);
        String strJob = job(str);
        RomProfile romProfileDeployedRuntimeProfile = deployedRuntimeProfile();
        HistoricalSessionPolicy historicalSessionPolicy = HistoricalSessionPolicy.INSTANCE;
        HistoricalSessionPolicy.requireNotFreshSourceReviewOnly(strJob, romProfileDeployedRuntimeProfile.hash);
        if (running(strJob)) {
            return "Worker đang chạy; đã kết nối lại";
        }
        RuntimePackage runtimePackage = this.trustedRuntime;
        prepareKeepIdentity(strJob, (runtimePackage == null || (runtimePolicy = runtimePackage.policy) == null || !runtimePolicy.factoryIdentityFromApp) ? "check" : "apply");
        if (romProfileDeployedRuntimeProfile.getOemEngine()) {
            Companion companion = Companion;
            String strConcat2 = strJob.concat("/engine.session");
            companion.getClass();
            List list = PrivilegedRootTransport.TCP_CLIENTS;
            if (!Intrinsics.areEqual(StringsKt.trim(root("if test -e " + Trace.quote(strConcat2) + " || test -e " + Trace.quote(strJob.concat("/engine.step")) + " || test -e " + Trace.quote(strJob.concat("/write.started")) + "; then echo owned; fi", 20L)).toString(), "owned")) {
                if (!romProfileDeployedRuntimeProfile.isVivo()) {
                    protectConversionFromOta(strJob);
                    if (romProfileDeployedRuntimeProfile.getKeepLab() && romProfileDeployedRuntimeProfile.getPublicOem()) {
                        Companion companion2 = Companion;
                        strConcat = strJob.concat("/ota.prepare.ok");
                        companion2.getClass();
                        List list2 = PrivilegedRootTransport.TCP_CLIENTS;
                        if (Intrinsics.areEqual(StringsKt.trim(root("if test -f " + Trace.quote(strConcat) + " && test -f " + Trace.quote(strJob.concat("/prepare.apk.sha")) + "; then echo ready; fi", 20L)).toString(), "ready")) {
                            String str2 = this.apk;
                            String strSha256 = RomProfileKt.sha256(new FileInputStream(new File(this.apk)));
                            String str3 = romProfileDeployedRuntimeProfile.effectiveContractHash;
                            str3.getClass();
                            it = StringsKt.lineSequence(root(Companion.keepPrewriteObserverRefreshScript$app(strJob, str2, strSha256, str3), 60L)).iterator();
                            while (true) {
                                linesIterator = (LinesIterator) it;
                                if (!linesIterator.hasNext()) {
                                    break;
                                }
                                if (Intrinsics.areEqual(StringsKt.trim((String) linesIterator.next()).toString(), "CMT_PAD_MINI_DRYRUN_NEEDED")) {
                                    Companion.getClass();
                                    List list3 = PrivilegedRootTransport.TCP_CLIENTS;
                                    root(Trace.quote(CORE) + " dry-run " + Trace.quote(strJob), REBOOT_TIMEOUT_SECONDS);
                                    break;
                                }
                            }
                        }
                    }
                }
            }
        } else if (!romProfileDeployedRuntimeProfile.isVivo()) {
            protectConversionFromOta(strJob);
            if (romProfileDeployedRuntimeProfile.getKeepLab()) {
                Companion companion3 = Companion;
                strConcat = strJob.concat("/ota.prepare.ok");
                companion3.getClass();
                List list4 = PrivilegedRootTransport.TCP_CLIENTS;
                if (Intrinsics.areEqual(StringsKt.trim(root("if test -f " + Trace.quote(strConcat) + " && test -f " + Trace.quote(strJob.concat("/prepare.apk.sha")) + "; then echo ready; fi", 20L)).toString(), "ready")) {
                    String str4 = this.apk;
                    String strSha257 = RomProfileKt.sha256(new FileInputStream(new File(this.apk)));
                    String str5 = romProfileDeployedRuntimeProfile.effectiveContractHash;
                    str5.getClass();
                    it = StringsKt.lineSequence(root(Companion.keepPrewriteObserverRefreshScript$app(strJob, str4, strSha257, str5), 60L)).iterator();
                    while (true) {
                        linesIterator = (LinesIterator) it;
                        if (!linesIterator.hasNext()) {
                            break;
                            break;
                        }
                        if (Intrinsics.areEqual(StringsKt.trim((String) linesIterator.next()).toString(), "CMT_PAD_MINI_DRYRUN_NEEDED")) {
                            Companion.getClass();
                            List list5 = PrivilegedRootTransport.TCP_CLIENTS;
                            root(Trace.quote(CORE) + " dry-run " + Trace.quote(strJob), REBOOT_TIMEOUT_SECONDS);
                            break;
                        }
                    }
                }
            }
        }
        return this.rootTransport.launchDetachedWorker(strJob, romProfileDeployedRuntimeProfile.isVivo());
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized String supportAssessment(String str) {
        try {
            str.getClass();
            if (Process.myUid() != 2000) {
                throw new IllegalStateException("Support helper is unprivileged");
            }
            RuntimePackage runtimePackage = this.trustedRuntime;
            if (runtimePackage == null) {
                throw new IllegalStateException("Required value was null.");
            }
            int i = 0;
            this.keyFailureDiagnostic = StringsKt.contains(str, "CMT_KEY_GENERATION", false) || StringsKt.contains(str, "CMT_KEY_OPERATION", false);
            this.secondaryUserFailureDiagnostic = StringsKt.contains(str, "CMT_USERS_UNSUPPORTED", false) || StringsKt.contains(str, "CMT_USERS_SYSTEM_SPACE_", false) || StringsKt.contains(str, "CMT_SPACE_PRESERVATION_", false) || StringsKt.contains(str, "CMT_SPACE_BACKUP_", false);
            this.x10LayoutFailureDiagnostic = Intrinsics.areEqual(runtimePackage.getProfile().id, "v2_x10_cn116_glo103_keep") && StringsKt.contains(str, "Keep geometry changed; userdata must not move", false);
            RomProfile profile = runtimePackage.getProfile();
            profile.getClass();
            this.x10pmLayoutFailureDiagnostic = Intrinsics.areEqual(profile.hash, "f7a4fb7c23ca27439e676faf667896d89e37a9e405be875334179ea6be5088e0") && StringsKt.contains(str, "Keep geometry changed; userdata must not move", false);
            this.reserveFailureDiagnostic = Trace.matches(runtimePackage.getProfile().id, str);
            if (this.keyFailureDiagnostic) {
                this.supportDecision = ResultKt.parse("{\"protocol\":1,\"code\":\"KEYSTORE_UNAVAILABLE\",\"action\":\"send_report\",\"checks\":[\"identity\",\"network\"]}");
                return "{\"protocol\":1,\"code\":\"KEYSTORE_UNAVAILABLE\",\"action\":\"send_report\",\"checks\":[\"identity\",\"network\"]}";
            }
            byte[] bArr = runtimePackage.supportAgent;
            if (bArr == null) {
                throw new IllegalStateException("Required value was null.");
            }
            File file = new File("/data/local/tmp/cmtoppo-support");
            if (Files.isSymbolicLink(file.toPath())) {
                throw new IllegalStateException("Check failed.");
            }
            if (!file.exists() && !file.mkdir()) {
                throw new IllegalStateException("Check failed.");
            }
            File file2 = new File(file, RomProfileKt.sha256(bArr));
            if (Files.isSymbolicLink(file2.toPath())) {
                throw new IllegalStateException("Check failed.");
            }
            if (!file2.exists()) {
                SimUpgrade simUpgrade = JobStore.Companion;
                SimUpgrade.atomic(file2, bArr);
            }
            if (!RomProfileKt.sha256(new FileInputStream(file2)).equals(RomProfileKt.sha256(bArr)) || !file2.setExecutable(true, true)) {
                throw new IllegalStateException("Check failed.");
            }
            Process processStart = new ProcessBuilder(file2.getPath(), "assess").redirectErrorStream(true).start();
            try {
                OutputStream outputStream = processStart.getOutputStream();
                try {
                    byte[] bytes = str.getBytes(Charsets.UTF_8);
                    bytes.getClass();
                    List listTake = ArraysKt.take(bytes);
                    byte[] bArr2 = new byte[listTake.size()];
                    Iterator it = listTake.iterator();
                    while (it.hasNext()) {
                        bArr2[i] = ((Number) it.next()).byteValue();
                        i++;
                    }
                    outputStream.write(bArr2);
                    outputStream.close();
                    final byte[][] outBuf = new byte[1][];
                    final IOException[] readErr = new IOException[1];
                    Thread drainer = new Thread(new Runnable() {
                        @Override
                        public void run() {
                            try {
                                InputStream inputStream = processStart.getInputStream();
                                try {
                                    outBuf[0] = inputStream.readNBytes(4097);
                                } finally {
                                    inputStream.close();
                                }
                            } catch (IOException e) {
                                readErr[0] = e;
                            }
                        }
                    }, "cmt-support-drain");
                    drainer.start();
                    if (!processStart.waitFor(5L, TimeUnit.SECONDS) || processStart.exitValue() != 0) {
                        processStart.destroyForcibly();
                        throw new IllegalStateException("Support helper timeout");
                    }
                    try {
                        drainer.join(2000L);
                    } catch (InterruptedException unusedJoin) {
                        Thread.currentThread().interrupt();
                    }
                    if (readErr[0] != null) {
                        throw readErr[0];
                    }
                    byte[] nBytes = outBuf[0] != null ? outBuf[0] : new byte[0];
                    if (nBytes.length > 4096) {
                        throw new IllegalStateException("Check failed.");
                    }
                    String str2 = new String(nBytes, Charsets.UTF_8);
                    this.supportDecision = ResultKt.parse(str2);
                    processStart.destroyForcibly();
                    return str2;
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        ResultKt.closeFinally(outputStream, th3);
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                processStart.destroyForcibly();
                throw th5;
            }
        } catch (Throwable th6) {
            throw th6;
        }
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized String syncKeepDisplay(String str, String str2, String str3) {
        LinesIterator linesIterator;
        String string;
        try {
            str.getClass();
            str2.getClass();
            str3.getClass();
            String strJob = job(str);
            RomProfile romProfileAuthenticatedProfile = authenticatedProfile(str2);
            romProfileAuthenticatedProfile.getClass();
            if (romProfileAuthenticatedProfile.getModern() && ((!romProfileAuthenticatedProfile.wipeData || romProfileAuthenticatedProfile.optionalWipe) && !romProfileAuthenticatedProfile.getSameSlot() && !romProfileAuthenticatedProfile.copiesDevice && romProfileAuthenticatedProfile.targetFingerprint.length() > 0)) {
                Pattern patternCompile = Pattern.compile("[A-Z][A-Z0-9]+_\\d+\\.\\d+\\.\\d+\\.\\d+\\([A-Za-z0-9]+\\)");
                patternCompile.getClass();
                String str4 = romProfileAuthenticatedProfile.targetVersion;
                str4.getClass();
                if (patternCompile.matcher(str4).matches()) {
                    Pattern patternCompile2 = Pattern.compile("[a-f0-9]{64}");
                    patternCompile2.getClass();
                    if (patternCompile2.matcher(str3).matches()) {
                        if (getRootAttemptPending() || !existingRootReady()) {
                            throw new IllegalStateException("CMT_DISPLAY_UNOBSERVED: reconnect existing root after boot");
                        }
                        File file = new File(BASE);
                        if (!file.exists() && !file.mkdir()) {
                            throw new IllegalStateException("Check failed.");
                        }
                        StructStat structStatLstat = Os.lstat(file.getPath());
                        if (!OsConstants.S_ISDIR(structStatLstat.st_mode) || structStatLstat.st_uid != 2000) {
                            throw new IllegalStateException("Display utility directory owner/type changed");
                        }
                        File fileDeployKeepFinishUtility = deployKeepFinishUtility();
                        String strKeepBootStamp = keepBootStamp(fileDeployKeepFinishUtility);
                        String strRoot = root(CollectionsKt.joinToString$default(UnsignedKt.listOf((Object[]) new String[]{fileDeployKeepFinishUtility.getPath(), strJob, romProfileAuthenticatedProfile.hash, strKeepBootStamp, "-", "display", romProfileAuthenticatedProfile.targetFingerprint, romProfileAuthenticatedProfile.targetVersion, str3}), " ", null, null, new ServiceClient$post$1(1, Companion, Companion.class, "quote", "quote(Ljava/lang/String;)Ljava/lang/String;", 0, (byte) 21), 30), 30L);
                        Iterator it = StringsKt.lineSequence(strRoot).iterator();
                        do {
                            linesIterator = (LinesIterator) it;
                            if (!linesIterator.hasNext()) {
                                throw new IllegalStateException(("Display outcome unconfirmed: " + StringsKt.takeLast(1024, strRoot)).toString());
                            }
                        } while (!Intrinsics.areEqual((String) linesIterator.next(), "CMT_KEEP_DISPLAY_VERIFIED"));
                        string = new JSONObject().put("schema", 1).put("outcome", "VERIFIED").put("profileSha256", romProfileAuthenticatedProfile.hash).put("planSha256", str3).put("targetFingerprint", romProfileAuthenticatedProfile.targetFingerprint).put("targetVersion", romProfileAuthenticatedProfile.targetVersion).put("boot", strKeepBootStamp).toString();
                        string.getClass();
                    }
                }
            }
            throw new IllegalStateException("Check failed.");
        } catch (Throwable th) {
            throw th;
        }
        return string;
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized String syncKeepDisplayPreboot(String str, String str2) {
        String string;
        try {
            str.getClass();
            str2.getClass();
            String strJob = job(str);
            RomProfile romProfileAuthenticatedProfile = authenticatedProfile(str2);
            romProfileAuthenticatedProfile.getClass();
            if (!romProfileAuthenticatedProfile.prebootDisplaySyncFor(true)) {
                throw new IllegalStateException(("Preboot display sync does not apply to " + romProfileAuthenticatedProfile.id).toString());
            }
            if (getRootAttemptPending() || !existingRootReady()) {
                throw new IllegalStateException("CMT_DISPLAY_UNOBSERVED: existing root channel is unavailable");
            }
            File file = new File(BASE);
            if (!file.exists() && !file.mkdir()) {
                throw new IllegalStateException("Check failed.");
            }
            StructStat structStatLstat = Os.lstat(file.getPath());
            if (!OsConstants.S_ISDIR(structStatLstat.st_mode) || structStatLstat.st_uid != 2000) {
                throw new IllegalStateException("Display utility directory owner/type changed");
            }
            File fileDeployKeepFinishUtility = deployKeepFinishUtility();
            string = runPrebootDisplaySync(strJob, romProfileAuthenticatedProfile, fileDeployKeepFinishUtility, keepBootStamp(fileDeployKeepFinishUtility)).toString();
            string.getClass();
        } catch (Throwable th) {
            throw th;
        }
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0141  */
    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized String temporaryRootStatus(String str) {
        boolean z;
        String string;
        JSONObject jSONObjectTemporaryRootStatus$record;
        int i;
        try {
            str.getClass();
            String string2 = StringsKt.trim(FilesKt.readText(new File("/proc/sys/kernel/random/boot_id"), Charsets.UTF_8)).toString();
            ArrayList arrayList = TemporaryRootCleanup.launchers;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList));
            int size = arrayList.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                arrayList2.add(temporaryLauncher((String) obj));
            }
            List listTake = CollectionsKt.take(arrayList2, TemporaryRootCleanup.persistentLaunchers.size());
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listTake));
            Iterator it = listTake.iterator();
            while (it.hasNext()) {
                arrayList3.add(((JSONObject) it.next()).getString("state"));
            }
            boolean z2 = true;
            JSONObject jSONObjectPut = new JSONObject().put("schema", 1).put("boot", string2).put("launchers", new JSONArray((Collection) arrayList2)).put("selinux", StringsKt.trim(exec$default(this, UnsignedKt.listOf("/system/bin/getenforce"), 5L, null, 4, null)).toString()).put("verifiedBoot", StringsKt.trim(exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/getprop", "ro.boot.verifiedbootstate"}), 5L, null, 4, null)).toString()).put("bootloaderLocked", Intrinsics.areEqual(StringsKt.trim(exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/getprop", "ro.boot.flash.locked"}), 5L, null, 4, null)).toString(), "1"));
            if (getRootAttemptPending() || Process.myUid() != 2000) {
                z = false;
            } else {
                if (!arrayList3.isEmpty()) {
                    int size2 = arrayList3.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size2) {
                            Object obj2 = arrayList3.get(i4);
                            i4++;
                            if (!ArraysKt.toSet(new String[]{"KNOWN", "ABSENT"}).contains((String) obj2)) {
                            }
                        }
                        z = false;
                    }
                }
                if (Files.isWritable(new File("/data/local/tmp").toPath())) {
                    z = true;
                } else {
                    z = false;
                }
            }
            jSONObjectPut.put("canClean", z).put("mode", "adb_only").put("privilegedChecks", "UNOBSERVED");
            if (str.length() > 0) {
                List list = TemporaryRootCleanup.persistentLaunchers;
                File file = new File(TemporaryRootCleanup.directory(str));
                Path path = file.toPath();
                LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
                if (Files.notExists(path, linkOption)) {
                    TemporaryRootCleanup.directory(str);
                    file = new File("/data/local/cmt-temp-report-".concat(str));
                }
                JSONObject jSONObjectTemporaryRootStatus$record2 = temporaryRootStatus$record(file, "intent.json");
                if (!Intrinsics.areEqual(jSONObjectTemporaryRootStatus$record2.getString("operationId"), str)) {
                    throw new IllegalStateException("Check failed.");
                }
                if (Files.notExists(new File(file, "power.json").toPath(), linkOption)) {
                    jSONObjectTemporaryRootStatus$record = null;
                } else {
                    jSONObjectTemporaryRootStatus$record = temporaryRootStatus$record(file, "power.json");
                    if (!Intrinsics.areEqual(jSONObjectTemporaryRootStatus$record.getString("boot"), jSONObjectTemporaryRootStatus$record2.getString("boot")) || !Intrinsics.areEqual(jSONObjectTemporaryRootStatus$record.getString("operationId"), str) || !Intrinsics.areEqual(jSONObjectTemporaryRootStatus$record.getString("outcome"), "REQUESTED")) {
                        throw new IllegalStateException("Check failed.");
                    }
                }
                jSONObjectPut.put("operationId", str).put("intent", jSONObjectTemporaryRootStatus$record2).put("power", jSONObjectTemporaryRootStatus$record);
                boolean zAreEqual = Intrinsics.areEqual(string2, jSONObjectTemporaryRootStatus$record2.getString("boot"));
                boolean z3 = !zAreEqual;
                if (Files.notExists(new File(file, "files.json").toPath(), linkOption)) {
                    i = 0;
                } else {
                    i = temporaryRootStatus$record(file, "files.json").getInt("skipped");
                    if (i < 0) {
                        throw new IllegalStateException("Check failed.");
                    }
                }
                jSONObjectPut.put("completed", (zAreEqual || jSONObjectTemporaryRootStatus$record == null) ? false : true).put("skipped", i);
                if (jSONObjectTemporaryRootStatus$record == null) {
                    z2 = false;
                }
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2));
                int size3 = arrayList2.size();
                while (i2 < size3) {
                    Object obj3 = arrayList2.get(i2);
                    i2++;
                    arrayList4.add(((JSONObject) obj3).getString("state"));
                }
                jSONObjectPut.put("phase", TemporaryRootCleanup.observedPhase(z3, z2, arrayList4, Intrinsics.areEqual(jSONObjectPut.getString("selinux"), "Enforcing"), i));
                File file2 = new File(file, "cleanup.log");
                if (Files.isRegularFile(file2.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                    RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "r");
                    try {
                        long length = randomAccessFile.length() - 16384;
                        if (length < 0) {
                            length = 0;
                        }
                        randomAccessFile.seek(length);
                        byte[] bArr = new byte[(int) (randomAccessFile.length() - randomAccessFile.getFilePointer())];
                        randomAccessFile.readFully(bArr);
                        String str2 = new String(bArr, Charsets.UTF_8);
                        randomAccessFile.close();
                        jSONObjectPut.put("log", str2);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            ResultKt.closeFinally(randomAccessFile, th);
                            throw th2;
                        }
                    }
                }
            }
            string = jSONObjectPut.toString();
            string.getClass();
        } catch (Throwable th3) {
            throw th3;
        }
        return string;
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized void trustRuntime(String str) {
        try {
            str.getClass();
            RuntimePackage runtimePackageVerify = null;
            this.supportDecision = null;
            this.keyFailureDiagnostic = false;
            this.secondaryUserFailureDiagnostic = false;
            this.x10LayoutFailureDiagnostic = false;
            this.x10pmLayoutFailureDiagnostic = false;
            this.reserveFailureDiagnostic = false;
            if (str.length() <= 0) {
                str = null;
            }
            if (str != null) {
                Regex regex = RuntimePackage.RELEASE_LABEL;
                byte[] bArrDecode = Base64.getDecoder().decode(BuildConfig.RUNTIME_PUBLIC_KEY);
                bArrDecode.getClass();
                byte[] bArrDecode2 = Base64.getDecoder().decode(BuildConfig.LICENSE_PUBLIC_KEY);
                bArrDecode2.getClass();
                runtimePackageVerify = Trace.verify(str, bArrDecode, bArrDecode2);
            }
            this.trustedRuntime = runtimePackageVerify;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public void trustRuntimeFile(ParcelFileDescriptor parcelFileDescriptor) {
        parcelFileDescriptor.getClass();
        trustRuntime(readEnvelope(parcelFileDescriptor, 6291456));
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized void trustUeCatalog(String str) {
        str.getClass();
        if (str.length() != 0 && UeCatalog.enabled("ue")) {
            Regex regex = RuntimePackage.RELEASE_LABEL;
            String strUnipc = Trace.unipc(33554432, str);
            byte[] bArrDecode = Base64.getDecoder().decode(BuildConfig.UE_CATALOG_PUBLIC_KEY);
            bArrDecode.getClass();
            Instant instantNow = Instant.now();
            instantNow.getClass();
            this.trustedKernelRoots = UeCatalog.open(strUnipc, bArrDecode, ArraysKt.toSet(new String[]{"cmtopus-ue-runtime", "cmtopus-ue-runtime-lite"}), instantNow, 0L).kernelRoots;
            return;
        }
        this.trustedKernelRoots = EmptyList.INSTANCE;
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public void trustUeCatalogFile(ParcelFileDescriptor parcelFileDescriptor) {
        parcelFileDescriptor.getClass();
        trustUeCatalog(readEnvelope(parcelFileDescriptor, 33554432));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized String unquiesceKeepOta(boolean z) throws Throwable {
        ShellBridge shellBridge;
        Throwable th;
        Object next;
        long jOptLong;
        boolean zContains;
        String str;
        try {
            try {
                boolean zExistingRootReady = existingRootReady();
                if (!zExistingRootReady) {
                    try {
                        if (Process.myUid() != 2000) {
                            throw new IllegalStateException("CMT_OTA_RESTORE_UNOBSERVED: privileged or shell channel unavailable");
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        shellBridge = this;
                    }
                    throw th;
                }
                try {
                    shellBridge = this;
                    String string = StringsKt.trim(exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/getprop", "ro.boot.prjname"}), 5L, null, 4, null)).toString();
                    Iterator it = OemModelsKt.oemModels.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!((OemModel) next).projects.contains(string));
                    if (next == null) {
                        throw new IllegalStateException("ota_restore_device");
                    }
                    OemModel oemModel = (OemModel) next;
                    if (zExistingRootReady) {
                        jOptLong = Long.parseLong((String) CollectionsKt.last(StringsKt.lines(StringsKt.trim(shellBridge.root("/system/bin/blockdev --getsize64 /dev/block/by-name/super", 15L)).toString())));
                    } else {
                        jOptLong = new JSONObject(shellBridge.enginePackageProbe()).optLong("superBytes", -1L);
                        if (jOptLong <= 0) {
                            throw new IllegalStateException("CMT_OTA_RESTORE_UNOBSERVED: superBytes unavailable");
                        }
                    }
                    long j = jOptLong;
                    KeepCompletion$OtaRestoreScope keepCompletion$OtaRestoreScope = z ? KeepCompletion$OtaRestoreScope.GLOBAL_TARGET : KeepCompletion$OtaRestoreScope.CN_STOCK;
                    try {
                        Companion.getClass();
                        int iOrdinal = keepCompletion$OtaRestoreScope.ordinal();
                        int i = 0;
                        Object[] objArr = 0;
                        if (iOrdinal != 0) {
                            if (iOrdinal == 1) {
                                zContains = oemModel.superToGlobal.contains(Long.valueOf(j));
                            } else {
                                ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$1();
                            }
                        } else if (oemModel.capacity) {
                            Comparable comparableMaxOrNull = CollectionsKt.maxOrNull(oemModel.getSupers());
                            comparableMaxOrNull.getClass();
                            zContains = j == ((Number) comparableMaxOrNull).longValue();
                        } else {
                            zContains = oemModel.superToCn.contains(Long.valueOf(j));
                        }
                        if (!zContains) {
                            String string2 = new JSONObject().put("outcome", "KEPT_BLOCKED").put("superBytes", j).toString();
                            string2.getClass();
                            return string2;
                        }
                        JSONObject jSONObjectUnquiesceKeepOta$state = unquiesceKeepOta$state();
                        ArrayList arrayListOtaRestoreCommands$app = Companion.otaRestoreCommands$app(jSONObjectUnquiesceKeepOta$state);
                        if (zExistingRootReady) {
                            int size = arrayListOtaRestoreCommands$app.size();
                            while (i < size) {
                                Object obj = arrayListOtaRestoreCommands$app.get(i);
                                i++;
                                shellBridge.root((String) obj, 15L);
                            }
                        } else {
                            JSONObject jSONObject = jSONObjectUnquiesceKeepOta$state.getJSONObject("componentStates");
                            Iterator<String> itKeys = jSONObject.keys();
                            itKeys.getClass();
                            Sequence sequenceAsSequence = SequencesKt.asSequence(itKeys);
                            ShellBridge$$ExternalSyntheticLambda0 shellBridge$$ExternalSyntheticLambda0 = new ShellBridge$$ExternalSyntheticLambda0(objArr == true ? 1 : 0);
                            shellBridge$$ExternalSyntheticLambda0.f$0 = jSONObject;
                            VarHandle.storeStoreFence();
                            Iterator it2 = SequencesKt.toList(SequencesKt.sorted(new FilteringSequence(sequenceAsSequence, true, shellBridge$$ExternalSyntheticLambda0))).iterator();
                            while (it2.hasNext()) {
                                exec$default(shellBridge, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/cmd", "package", "default-state", "--user", "0", "com.oplus.ota/" + ((String) it2.next())}), 15L, null, 4, null);
                            }
                        }
                        Companion companion = Companion;
                        JSONObject jSONObjectUnquiesceKeepOta$state2 = unquiesceKeepOta$state();
                        companion.getClass();
                        int size2 = Companion.otaRestoreCommands$app(jSONObjectUnquiesceKeepOta$state2).size();
                        JSONObject jSONObject2 = new JSONObject();
                        if (size2 > 0) {
                            str = "INCOMPLETE";
                        } else {
                            str = arrayListOtaRestoreCommands$app.isEmpty() ? "NOT_BLOCKED" : "RESTORED";
                        }
                        String string3 = jSONObject2.put("outcome", str).put("reset", arrayListOtaRestoreCommands$app.size()).put("remaining", size2).put("superBytes", j).toString();
                        string3.getClass();
                        return string3;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    shellBridge = this;
                    th = th;
                }
            } catch (Throwable th5) {
                th = th5;
                shellBridge = this;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized String verifyVivoDeviceNoticeFix() throws Throwable {
        ShellBridge shellBridge;
        try {
            try {
                if (!UnsignedKt.listOf((Object[]) new Integer[]{0, 2000}).contains(Integer.valueOf(Process.myUid()))) {
                    throw new IllegalStateException("CMT_VIVO_DEVICE_NOTICE_SHELL_REQUIRED");
                }
                VivoOfficialDynAssetSpec vivoOfficialDynAssetSpec = VivoDeviceNoticeFix.PD2547_17176_DYN_SPEC;
                shellBridge = this;
                VivoDeviceNoticeFixResult verifyOutput$default = VivoDeviceNoticeFix.parseVerifyOutput$default(exec$default(shellBridge, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/sh", "-c", "echo \"===CMT_NOTICE_PROPS===\"\necho \"boot_completed=$(/system/bin/getprop sys.boot_completed | /system/bin/tr -d '\\r\\n')\"\necho \"uptime_raw=$(/system/bin/cat /proc/uptime 2>/dev/null | /system/bin/awk '{print $1}' || true)\"\necho \"slot_suffix=$(/system/bin/getprop ro.boot.slot_suffix | /system/bin/tr -d '\\r\\n')\"\necho \"verifiedbootstate=$(/system/bin/getprop ro.boot.verifiedbootstate | /system/bin/tr -d '\\r\\n')\"\necho \"flash_locked=$(/system/bin/getprop ro.boot.flash.locked | /system/bin/tr -d '\\r\\n')\"\necho \"enforce=$(/system/bin/getenforce 2>/dev/null | /system/bin/tr -d '\\r\\n' || true)\"\necho \"dyn_verity=$(/system/bin/getprop ro.vivo.dyn.veritystate | /system/bin/tr -d '\\r\\n')\"\necho \"unlock_state=$(/system/bin/settings get global system_unlock_state 2>/dev/null | /system/bin/tr -d '\\r\\n' || true)\"\necho \"sim_state=$(/system/bin/getprop gsm.sim.state | /system/bin/tr -d '\\r\\n')\"\necho \"u_debug=$(/system/bin/getprop persist.sys.u.debug | /system/bin/tr -d '\\r\\n')\"\necho \"u_version=$(/system/bin/getprop persist.sys.u.version | /system/bin/tr -d '\\r\\n')\"\necho \"u_full_version=$(/system/bin/getprop persist.sys.u.full.version | /system/bin/tr -d '\\r\\n')\"\necho \"u_vgc=$(/system/bin/getprop persist.u.vgc.customize | /system/bin/tr -d '\\r\\n')\"\necho \"u_smart=$(/system/bin/getprop persist.sys.updater.smart.on | /system/bin/tr -d '\\r\\n')\"\necho \"u_silent=$(/system/bin/getprop persist.sys.updater.silent | /system/bin/tr -d '\\r\\n')\"\necho \"u_server_addr=$(/system/bin/getprop persist.sys.u.server.addr | /system/bin/tr -d '\\r\\n')\"\necho \"u_model=$(/system/bin/getprop persist.sys.u.model | /system/bin/tr -d '\\r\\n')\"\necho \"===CMT_NOTICE_MOUNT===\"\n/system/bin/mount 2>/dev/null | /system/bin/grep \"/system/dyn\" || true\necho \"===CMT_NOTICE_DYN_PROP===\"\nif [ -r /system/dyn/dyn.prop ]; then /system/bin/cat /system/dyn/dyn.prop 2>/dev/null || true; fi\necho \"===CMT_NOTICE_NOTIF===\"\n/system/bin/dumpsys notification --noredact 2>/dev/null | /system/bin/grep -E \"Notification List:|Enqueued Notification List:|Snoozed|Archive \\(|Archived|Notification History|Notification Preferences|Ranking Config|NotificationRecord\\(|StatusBarNotification\\(\" | /system/bin/head -n 300 || true\necho \"===CMT_NOTICE_ACT===\"\n/system/bin/dumpsys activity activities 2>/dev/null | /system/bin/grep -i \"RequestRecovery\" | /system/bin/head -n 20 || true\necho \"===CMT_NOTICE_END===\""}), 20L, null, 4, null), null, 124);
                if (verifyOutput$default.bootCompleted && verifyOutput$default.getDynVerityEnforcing() && verifyOutput$default.systemDynMountedErofsRo) {
                    Boolean bool = verifyOutput$default.notice10011Present;
                    Boolean bool2 = Boolean.FALSE;
                    if (Intrinsics.areEqual(bool, bool2) && Intrinsics.areEqual(verifyOutput$default.notice10012Present, bool2) && Intrinsics.areEqual(verifyOutput$default.requestRecoveryPresent, bool2) && verifyOutput$default.otaPropsApplied && !Intrinsics.areEqual(verifyOutput$default.systemUnlockState, "0")) {
                        try {
                            exec$default(shellBridge, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/settings", "put", "global", "system_unlock_state", "0"}), 10L, null, 4, null);
                        } catch (Throwable th) {
                            ResultKt.createFailure(th);
                        }
                        try {
                            Thread.sleep(300L);
                        } catch (Throwable th2) {
                            ResultKt.createFailure(th2);
                        }
                        VivoOfficialDynAssetSpec vivoOfficialDynAssetSpec2 = VivoDeviceNoticeFix.PD2547_17176_DYN_SPEC;
                        verifyOutput$default = VivoDeviceNoticeFix.parseVerifyOutput$default(exec$default(shellBridge, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/sh", "-c", "echo \"===CMT_NOTICE_PROPS===\"\necho \"boot_completed=$(/system/bin/getprop sys.boot_completed | /system/bin/tr -d '\\r\\n')\"\necho \"uptime_raw=$(/system/bin/cat /proc/uptime 2>/dev/null | /system/bin/awk '{print $1}' || true)\"\necho \"slot_suffix=$(/system/bin/getprop ro.boot.slot_suffix | /system/bin/tr -d '\\r\\n')\"\necho \"verifiedbootstate=$(/system/bin/getprop ro.boot.verifiedbootstate | /system/bin/tr -d '\\r\\n')\"\necho \"flash_locked=$(/system/bin/getprop ro.boot.flash.locked | /system/bin/tr -d '\\r\\n')\"\necho \"enforce=$(/system/bin/getenforce 2>/dev/null | /system/bin/tr -d '\\r\\n' || true)\"\necho \"dyn_verity=$(/system/bin/getprop ro.vivo.dyn.veritystate | /system/bin/tr -d '\\r\\n')\"\necho \"unlock_state=$(/system/bin/settings get global system_unlock_state 2>/dev/null | /system/bin/tr -d '\\r\\n' || true)\"\necho \"sim_state=$(/system/bin/getprop gsm.sim.state | /system/bin/tr -d '\\r\\n')\"\necho \"u_debug=$(/system/bin/getprop persist.sys.u.debug | /system/bin/tr -d '\\r\\n')\"\necho \"u_version=$(/system/bin/getprop persist.sys.u.version | /system/bin/tr -d '\\r\\n')\"\necho \"u_full_version=$(/system/bin/getprop persist.sys.u.full.version | /system/bin/tr -d '\\r\\n')\"\necho \"u_vgc=$(/system/bin/getprop persist.u.vgc.customize | /system/bin/tr -d '\\r\\n')\"\necho \"u_smart=$(/system/bin/getprop persist.sys.updater.smart.on | /system/bin/tr -d '\\r\\n')\"\necho \"u_silent=$(/system/bin/getprop persist.sys.updater.silent | /system/bin/tr -d '\\r\\n')\"\necho \"u_server_addr=$(/system/bin/getprop persist.sys.u.server.addr | /system/bin/tr -d '\\r\\n')\"\necho \"u_model=$(/system/bin/getprop persist.sys.u.model | /system/bin/tr -d '\\r\\n')\"\necho \"===CMT_NOTICE_MOUNT===\"\n/system/bin/mount 2>/dev/null | /system/bin/grep \"/system/dyn\" || true\necho \"===CMT_NOTICE_DYN_PROP===\"\nif [ -r /system/dyn/dyn.prop ]; then /system/bin/cat /system/dyn/dyn.prop 2>/dev/null || true; fi\necho \"===CMT_NOTICE_NOTIF===\"\n/system/bin/dumpsys notification --noredact 2>/dev/null | /system/bin/grep -E \"Notification List:|Enqueued Notification List:|Snoozed|Archive \\(|Archived|Notification History|Notification Preferences|Ranking Config|NotificationRecord\\(|StatusBarNotification\\(\" | /system/bin/head -n 300 || true\necho \"===CMT_NOTICE_ACT===\"\n/system/bin/dumpsys activity activities 2>/dev/null | /system/bin/grep -i \"RequestRecovery\" | /system/bin/head -n 20 || true\necho \"===CMT_NOTICE_END===\""}), 20L, null, 4, null), CollectionsKt.plus(verifyOutput$default.warnings, "system_unlock_state_cleared_postboot"), 60);
                    }
                }
                String json = verifyOutput$default.toJson();
                return json;
            } catch (Throwable th3) {
                th = th3;
                shellBridge = this;
                Throwable th4 = th;
                throw th4;
            }
        } catch (Throwable th5) {
            th = th5;
            Throwable th6 = th;
            throw th6;
        }
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized String verifyVivoRfPostboot(String str) throws Throwable {
        try {
            try {
                str.getClass();
                if (!UnsignedKt.listOf((Object[]) new Integer[]{0, 2000}).contains(Integer.valueOf(Process.myUid()))) {
                    throw new IllegalStateException("CMT_VIVO_POSTBOOT_VERIFY_SHELL_REQUIRED");
                }
                Regex regex = VivoRfPostbootVerifier.VOICE_REG_RE;
                return VivoRfPostbootVerifier.parse(exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/sh", "-c", "printf 'sim_operator=%s\\n' \"$(/system/bin/getprop gsm.sim.operator.numeric 2>/dev/null)\"\n/system/bin/dumpsys telephony.registry 2>/dev/null | grep -E 'mVoiceRegState=|mDataRegState=|CellIdentityLte|CellIdentityNr|vopsSupport=' | head -n 40 || true\n/system/bin/dumpsys activity service TelephonyDebugService 2>/dev/null | grep -E 'mImsMmTelRegistrationState|IMS_REGISTERED|vopsSupport=|CellIdentityLte|CellIdentityNr' | head -n 30 || true\nCONN_OUT=\"$(/system/bin/dumpsys connectivity 2>/dev/null | grep -E 'NetworkAgentInfo|DSRS-|DSRM-|Recovered: false' | head -n 45 || true)\"\nprintf '%s\\n' \"$CONN_OUT\"\nINET_IF=\"$(printf '%s\\n' \"$CONN_OUT\" | grep 'NetworkAgentInfo' | grep -E 'TRANSPORT_CELLULAR|Transports: CELLULAR' | grep -v 'extra: ims' | grep 'INTERNET' | sed -n 's/.*InterfaceName: \\([a-zA-Z0-9_.-]*\\).*/\\1/p' | head -n 1)\"\nif [ -n \"$INET_IF\" ]; then\n    printf 'cmt_inet_ping_iface=%s\\n' \"$INET_IF\"\n    /system/bin/ping -c 4 -i 0.2 -W 1 -I \"$INET_IF\" 1.1.1.1 2>/dev/null | grep 'packet loss' || true\nfi\n/system/bin/logcat -b radio -d -t 240 2>/dev/null | grep -E '\\+EDMFAPP:|\\+ERAT:|\\+E5GOPT:|\\+CIREG:' | tail -n 35 || true"}), 15L, null, 4, null), str).toJson();
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized String verifyVivoStage2Postboot() throws Throwable {
        try {
            try {
                if (!UnsignedKt.listOf((Object[]) new Integer[]{0, 2000}).contains(Integer.valueOf(Process.myUid()))) {
                    throw new IllegalStateException("CMT_VIVO_POSTBOOT_VERIFY_SHELL_REQUIRED");
                }
                return ResultKt.m694parse(exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/sh", "-c", StringsKt__IndentKt.trimIndent("\n            printf 'overseas=%s\\n' \"$(/system/bin/getprop ro.vivo.product.overseas 2>/dev/null)\"\n            printf 'vbstate=%s\\n' \"$(/system/bin/getprop ro.boot.verifiedbootstate 2>/dev/null)\"\n            printf 'vbmeta_state=%s\\n' \"$(/system/bin/getprop ro.boot.vbmeta.device_state 2>/dev/null)\"\n            printf 'flash_locked=%s\\n' \"$(/system/bin/getprop ro.boot.flash.locked 2>/dev/null)\"\n            printf 'customize_passed=%s\\n' \"$(/system/bin/getprop ro.vendor.seed.customize.passed 2>/dev/null)\"\n            printf 'oem_reserved_passed=%s\\n' \"$(/system/bin/getprop ro.vendor.seed.oem_reserved.passed 2>/dev/null)\"\n            printf 'corrupted_icon=%s\\n' \"$(/system/bin/getprop ro.vendor.seed.cust.corrupted_icon 2>/dev/null)\"\n            printf 'customize_ctx=%s\\n' \"$(/system/bin/getprop -Z ro.vendor.seed.customize.passed 2>/dev/null)\"\n            printf 'oem_reserved_ctx=%s\\n' \"$(/system/bin/getprop -Z ro.vendor.seed.oem_reserved.passed 2>/dev/null)\"\n            printf 'corrupted_icon_ctx=%s\\n' \"$(/system/bin/getprop -Z ro.vendor.seed.cust.corrupted_icon 2>/dev/null)\"\n            printf 'preload_cust_ver=%s\\n' \"$(/system/bin/getprop ro.preload.cust.version 2>/dev/null)\"\n            printf 'customize_bbk=%s\\n' \"$(/system/bin/getprop ro.product.customize.bbk 2>/dev/null)\"\n            printf 'vivo_oem_name=%s\\n' \"$(/system/bin/getprop ro.vivo.oem.name 2>/dev/null)\"\n            printf 'camera_country=%s\\n' \"$(/system/bin/getprop debug.camera.country.code 2>/dev/null)\"\n            printf 'md1_status=%s\\n' \"$(/system/bin/getprop vendor.mtk.md1.status 2>/dev/null)\"\n            printf 'baseband=%s\\n' \"$(/system/bin/getprop gsm.version.baseband 2>/dev/null)\"\n            printf 'selinux=%s\\n' \"$(/system/bin/getenforce 2>/dev/null || true)\"\n            notif_hits=$(/system/bin/dumpsys notification --noredact 2>/dev/null | grep 'NotificationRecord' | grep -E '([R]equestRecovery|([[:space:]|,(]|^)(id|channel)=[1]001[12]([^0-9]|$))' | wc -l | tr -d ' ')\n            log_hits=$(/system/bin/logcat -d -t 400 2>/dev/null | grep -v ' adbd[[:space:]]*:' | grep -E '([R]equestRecovery|([s]eed|[v]ivo|err|code|alert|notif).*([^0-9(]|^)[1]0012([^0-9)]|$))' | wc -l | tr -d ' ')\n            hits=$(( ${notif_hits:-0} + ${log_hits:-0} ))\n            printf 'recovery_hits=%s\\n' \"${hits:-0}\"\n            leftovers=\"\"\n            for p in " + CollectionsKt.joinToString$default(CollectionsKt.distinct(TemporaryRootCleanup.playIntegrityFixedPurgePaths), " ", null, null, null, 62) + " /data/local/tmp/.k[0-9]* /data/local/tmp/.sc[0-9]* /data/local/tmp/cmt-finish-*; do\n              if test -e \"$p\" && test ! -L \"$p\"; then\n                if test -z \"$leftovers\"; then leftovers=\"$p\"; else leftovers=\"$leftovers,$p\"; fi\n              fi\n            done\n            printf 'root_leftovers=%s\\n' \"$leftovers\"\n            sms_err_hits=$(/system/bin/logcat -d -b radio -t 400 2>/dev/null | grep -E '(RESULT_SMS_DATABASE_ERROR|SMS_ERROR_GENERIC|addTrackerToRawTable.*SQLite)' | wc -l | tr -d ' ')\n            printf 'sms_err_hits=%s\\n' \"${sms_err_hits:-0}\"\n        ")}), 20L, null, 4, null)).toJson();
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized String verifyVivoZaloAudioFix() throws Throwable {
        try {
            try {
                if (!UnsignedKt.listOf((Object[]) new Integer[]{0, 2000}).contains(Integer.valueOf(Process.myUid()))) {
                    throw new IllegalStateException("CMT_VIVO_ZALO_AUDIO_SHELL_REQUIRED");
                }
                Set set = VivoZaloAudioFix.TIER_A_DEVICE_IDS;
                return VivoZaloAudioFix.parseVerifyOutput$default(exec$default(this, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/sh", "-c", "echo \"===CMT_ZALO_WL_PARCEL===\"\n/system/bin/service call vivoaudiopolicy 32 s16 vivo_audio_policy_speakerphone_without_touch_whitelist 2>&1 || true\necho \"===CMT_ZALO_POM_PARCEL===\"\n/system/bin/service call vivoaudiopolicy 36 s16 persist.vivo.audio.feature.apps.pommode s16 com.zing.zalo 2>&1 || true\necho \"===CMT_ZALO_COLLATERAL_PARCEL===\"\n/system/bin/service call vivoaudiopolicy 7 s16 vivo_audio_policy_speakerphone_permitincall_whitelist 2>&1 || true\necho \"===CMT_ZALO_END===\""}), 15L, null, 4, null), "VERIFY", null, null, null, 60).toJson();
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public String workerStatus(String str) throws JSONException {
        str.getClass();
        String strJob = job(str);
        HistoricalSessionPolicy.InterruptedObserverHandle interruptedObserverHandle = this.writeObserver;
        if (interruptedObserverHandle != null) {
            if (!Intrinsics.areEqual(interruptedObserverHandle.path, strJob) || (Intrinsics.areEqual(getDeployedJob(), strJob) && Intrinsics.areEqual(getDeployedPhase(), "run"))) {
                interruptedObserverHandle = null;
            }
            if (interruptedObserverHandle != null) {
                String string = inspectInterruptedWrite(interruptedObserverHandle).toString();
                string.getClass();
                return string;
            }
        }
        if (!Intrinsics.areEqual(getDeployedJob(), strJob) || StringsKt.isBlank(getDeployedProfile())) {
            String string2 = new JSONObject().put("state", "UNKNOWN").put("cause", "SESSION_NOT_DEPLOYED").toString();
            string2.getClass();
            return string2;
        }
        try {
            if (Intrinsics.areEqual(getDeployedPhase(), "observe-worker")) {
                return retainedWorkerStatus(strJob);
            }
            if (!existingRootReady()) {
                String string3 = new JSONObject().put("state", "UNKNOWN").put("cause", "ROOT_PROBE_UNCONFIRMED").toString();
                string3.getClass();
                return string3;
            }
            if (deployedRuntimeProfile().getKeepLab()) {
                SimUpgrade simUpgrade = WorkerObservation.Companion;
                Companion.getClass();
                List list = PrivilegedRootTransport.TCP_CLIENTS;
                String strRoot = root(Trace.quote(CORE) + " worker-status " + Companion.quote(strJob), 10L);
                simUpgrade.getClass();
                return SimUpgrade.parse(strRoot).name();
            }
            Companion.getClass();
            List list2 = PrivilegedRootTransport.TCP_CLIENTS;
            String string4 = StringsKt.trim(root(Trace.quote(CORE) + " running " + Companion.quote(strJob), 10L)).toString();
            if (Intrinsics.areEqual(string4, "0")) {
                return "IDLE";
            }
            return Intrinsics.areEqual(string4, "1") ? "RUNNING_THIS_JOB" : "UNKNOWN";
        } catch (Exception e) {
            JSONObject jSONObjectPut = ErrorCode$EnumUnboxingLocalUtility.m724m("state", "UNKNOWN").put("cause", e.getClass().getSimpleName());
            List list3 = ErrorReport.files;
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            String string5 = jSONObjectPut.put("detail", StringsKt.takeLast(4096, ErrorReport.redact$app(message))).toString();
            string5.getClass();
            return string5;
        }
    }

    @Override // com.xuannguyen.cmtoppo.core.IShellBridge
    public synchronized void writeDebugAnchor(String str) {
        str.getClass();
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        bytes.getClass();
        int length = bytes.length;
        if (1 > length || length >= 16385) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        File file = new File(ensureStagingDir$default(this, null, 1, null), "debug-anchor.json");
        SimUpgrade simUpgrade = JobStore.Companion;
        SimUpgrade.atomic(file, str);
        Os.chmod(file.getPath(), 384);
    }
}
