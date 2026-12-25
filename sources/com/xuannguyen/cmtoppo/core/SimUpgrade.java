package com.xuannguyen.cmtoppo.core;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.Looper;
import android.os.Process;
import android.os.RemoteException;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyInfo;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.system.StructStat;
import androidx.activity.ComponentDialog$$ExternalSyntheticLambda0;
import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.material3.IconKt$$ExternalSyntheticLambda1;
import androidx.compose.runtime.Recomposer$$ExternalSyntheticLambda6;
import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import androidx.core.os.BundleKt;
import androidx.tracing.Trace;
import com.xuannguyen.cmtoppo.BuildConfig;
import com.xuannguyen.cmtoppo.DeviceInfo;
import com.xuannguyen.cmtoppo.MainActivityKt$App$4$1;
import com.xuannguyen.cmtoppo.MainViewModel;
import com.xuannguyen.cmtoppo.MainViewModel$$ExternalSyntheticLambda26;
import com.xuannguyen.cmtoppo.MainViewModel$$ExternalSyntheticLambda31;
import com.xuannguyen.cmtoppo.MainViewModel$$ExternalSyntheticLambda4;
import com.xuannguyen.cmtoppo.MainViewModel$ensureRoot$2$recovered$1;
import com.xuannguyen.cmtoppo.MainViewModel$ensureRoot$2$recovered$3;
import com.xuannguyen.cmtoppo.UiTextKt$$ExternalSyntheticLambda0;
import com.xuannguyen.cmtoppo.download.RomSource;
import com.xuannguyen.cmtoppo.service.ServiceClient$$ExternalSyntheticLambda3;
import com.xuannguyen.cmtoppo.service.ServiceClient$$ExternalSyntheticLambda5;
import com.xuannguyen.cmtoppo.ui.WorkflowUiKt$$ExternalSyntheticLambda16;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.VarHandle;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.charset.Charset;
import java.nio.file.AccessDeniedException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.PosixFilePermission;
import java.security.Key;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Security;
import java.security.Signature;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.spec.ECGenParameterSpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.collections.IndexedValue;
import kotlin.collections.IndexingIterable;
import kotlin.collections.IndexingIterator;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.ReversedListReadOnly;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.enums.EnumEntriesList;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ArrayIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.LinesIterator;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class SimUpgrade {
    public static final SimUpgrade INSTANCE$1 = new SimUpgrade();
    public static final SimUpgrade INSTANCE$2 = new SimUpgrade();
    public static final SimUpgrade INSTANCE$3 = new SimUpgrade();
    public static final SimUpgrade INSTANCE$4 = new SimUpgrade();
    public static final SimUpgrade INSTANCE = new SimUpgrade();

    public static boolean applies(String str, String str2) {
        str2.getClass();
        return str.equals("4e0ebb8e-e566-488d-a872-2c817b0a3f15") && str2.equals("e89de93ecb82a79559deac41a139a2efde1c27660492451925a82ba12329d07b");
    }

    public static void atomic(File file, byte[] bArr) {
        file.getClass();
        bArr.getClass();
        File parentFile = file.getParentFile();
        parentFile.getClass();
        synchronized (monitorFor(file, "file")) {
            parentFile.mkdirs();
            File file2 = new File(parentFile, "." + file.getName() + "." + UUID.randomUUID() + ".tmp");
            try {
                if (file2.createNewFile()) {
                    try {
                        Os.chmod(file2.getPath(), 384);
                    } catch (ErrnoException unusedChmod) {
                    }
                }
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    fileOutputStream.write(bArr);
                    fileOutputStream.getFD().sync();
                    fileOutputStream.close();
                    try {
                        Files.move(file2.toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
                    } catch (AccessDeniedException unused) {
                        SimUpgrade simUpgrade = JobStore.Companion;
                        fallbackNonAtomicMoveOrCopy(file2, file);
                    } catch (AtomicMoveNotSupportedException unused2) {
                        SimUpgrade simUpgrade2 = JobStore.Companion;
                        fallbackNonAtomicMoveOrCopy(file2, file);
                    }
                    byte b = 1;
                    try {
                        FileChannel fileChannelOpen = FileChannel.open(parentFile.toPath(), StandardOpenOption.READ);
                        try {
                            fileChannelOpen.force(true);
                            fileChannelOpen.close();
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                ResultKt.closeFinally(fileChannelOpen, th);
                                throw th2;
                            }
                        }
                    } catch (AccessDeniedException unused3) {
                    }
                    file2.delete();
                    if (Intrinsics.areEqual(file.getName(), "engine-package.json")) {
                        SimUpgrade simUpgrade3 = JobStore.Companion;
                        String strCanonicalKey = canonicalKey(parentFile);
                        Set setKeySet = JobStore.enginePackageCache.keySet();
                        IconKt$$ExternalSyntheticLambda1 iconKt$$ExternalSyntheticLambda1 = new IconKt$$ExternalSyntheticLambda1((byte) 11);
                        iconKt$$ExternalSyntheticLambda1.f$0 = strCanonicalKey;
                        VarHandle.storeStoreFence();
                        ServiceClient$$ExternalSyntheticLambda3 serviceClient$$ExternalSyntheticLambda3 = new ServiceClient$$ExternalSyntheticLambda3(b);
                        serviceClient$$ExternalSyntheticLambda3.f$0 = iconKt$$ExternalSyntheticLambda1;
                        VarHandle.storeStoreFence();
                        setKeySet.removeIf(serviceClient$$ExternalSyntheticLambda3);
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        ResultKt.closeFinally(fileOutputStream, th3);
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                file2.delete();
                throw th5;
            }
        }
    }

    public static Pair attributes(File file) throws IOException, ErrnoException {
        StructStat structStatStat = stat(file);
        if (structStatStat == null) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_METADATA_MISSING");
            return null;
        }
        if (OsConstants.S_ISREG(structStatStat.st_mode) && structStatStat.st_nlink == 1) {
            long j = structStatStat.st_size;
            if (1 <= j && j < 1048577) {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    Object objInvoke = Class.forName("android.util.Xml").getMethod("resolvePullParser", InputStream.class).invoke(null, fileInputStream);
                    objInvoke.getClass();
                    XmlPullParser xmlPullParser = (XmlPullParser) objInvoke;
                    boolean z = false;
                    TreeMap treeMap = new TreeMap();
                    MapsKt__MapsKt.putAll(treeMap, new Pair[0]);
                    TreeSet treeSet = new TreeSet();
                    ArraysKt.toCollection(new Integer[0], treeSet);
                    while (xmlPullParser.next() != 1) {
                        if (xmlPullParser.getEventType() == 2) {
                            if (xmlPullParser.getDepth() == 1) {
                                if (!ArraysKt.toSet(new String[]{"users", "user"}).contains(xmlPullParser.getName())) {
                                    throw new IllegalStateException("Check failed.");
                                }
                                for (String str : UnsignedKt.listOf((Object[]) new String[]{"id", "serialNumber", "type", "profileGroupId", "partial", "preCreated"})) {
                                    String attributeValue = xmlPullParser.getAttributeValue(null, str);
                                    if (attributeValue != null) {
                                        treeMap.put(str, attributeValue);
                                    }
                                }
                                z = true;
                            } else if (xmlPullParser.getDepth() == 2 && Intrinsics.areEqual(xmlPullParser.getName(), "user")) {
                                String attributeValue2 = xmlPullParser.getAttributeValue(null, "id");
                                attributeValue2.getClass();
                                if (!treeSet.add(Integer.valueOf(Integer.parseInt(attributeValue2)))) {
                                    throw new IllegalStateException("CMT_USERS_DUPLICATE_METADATA");
                                }
                            }
                        }
                    }
                    if (!z) {
                        throw new IllegalStateException("Check failed.");
                    }
                    Pair pair = new Pair(treeMap, treeSet);
                    fileInputStream.close();
                    return pair;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        ResultKt.closeFinally(fileInputStream, th);
                        throw th2;
                    }
                }
            }
        }
        Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_METADATA_TYPE");
        return null;
    }

    public static boolean awaitingCommitAutoRetire$default(File file) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        file.getClass();
        if (cleanup(file) != null) {
            return false;
        }
        File file2 = new File(file, "auto-retire-root.v1");
        File file3 = new File(file, "done");
        Path path = file2.toPath();
        LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
        if (!Files.isRegularFile(path, linkOption) || !Files.isRegularFile(file3.toPath(), linkOption)) {
            return false;
        }
        long jLastModified = file3.lastModified();
        if (jLastModified <= 0) {
            return false;
        }
        long j = jCurrentTimeMillis - jLastModified;
        return 0 <= j && j < 8000;
    }

    public static boolean canMutateWire(File file, ReversibleFlowSession$Companion$WireLockSpec reversibleFlowSession$Companion$WireLockSpec) {
        Object objCreateFailure;
        try {
            if (!Files.isDirectory(file.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            Regex regex = SessionLedger.HEX64;
            if (SessionLedger.project(SessionLedger.scanDiskFacts(file), new LedgerQuery(null, null, 0, null, "", null, false, null, null, 4079)).hasEngineJournal) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            ArrayList arrayListPlus = CollectionsKt.plus((Collection) ReversibleFlowSession.BASE_FORBIDDEN_MARKERS, (Iterable) reversibleFlowSession$Companion$WireLockSpec.extraForbiddenMarkers);
            boolean z = true;
            if (!arrayListPlus.isEmpty()) {
                int size = arrayListPlus.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayListPlus.get(i);
                    i++;
                    if (!Files.notExists(new File(file, (String) obj).toPath(), LinkOption.NOFOLLOW_LINKS)) {
                        z = false;
                        break;
                    }
                }
            }
            objCreateFailure = Boolean.valueOf(z);
            Object obj2 = Boolean.FALSE;
            if (objCreateFailure instanceof Result.Failure) {
                objCreateFailure = obj2;
            }
            return ((Boolean) objCreateFailure).booleanValue();
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
    }

    public static boolean canPrepareRootWithoutWorker(File file, int i) {
        Regex regex = SessionLedger.HEX64;
        LedgerVerdict ledgerVerdictProject = SessionLedger.project(SessionLedger.scanDiskFacts(file), new LedgerQuery(null, null, i, null, null, null, false, null, null, 4091));
        if (ArraysKt.toSet(new LedgerStage[]{LedgerStage.UNSTARTED, LedgerStage.PRE_WRITE_RETRYABLE}).contains(ledgerVerdictProject.stage) || ledgerVerdictProject.cleanRecovery.isRetryableAbortOrReboot()) {
            return true;
        }
        return (ledgerVerdictProject.engineOwned || !Intrinsics.areEqual(ledgerVerdictProject.rebootedByBootCount, Boolean.TRUE) || ledgerVerdictProject.worker == WorkerObservation.RUNNING_THIS_JOB) ? false : true;
    }

    public static boolean canRestagePaidPreWritePackage(RomProfile romProfile, File file) {
        Object objCreateFailure;
        File parentFile;
        file.getClass();
        romProfile.getClass();
        try {
            boolean canRestagePaidPackage = false;
            if (romProfile.getPublicOem() && !romProfile.copiesDevice) {
                Regex regex = SessionLedger.HEX64;
                LedgerVerdict ledgerVerdictProject = SessionLedger.project(SessionLedger.scanDiskFacts(file), new LedgerQuery(romProfile, null, 0, null, "", null, false, null, null, 4078));
                String str = romProfile.hash;
                str.getClass();
                if (UnsignedKt.getFacts(ledgerVerdictProject).isDirectory && UnsignedKt.getFacts(ledgerVerdictProject).isRegular("service.json") && Intrinsics.areEqual(UnsignedKt.getFacts(ledgerVerdictProject).profileSha, str) && (parentFile = file.getParentFile()) != null) {
                    JobStore jobStore = new JobStore(romProfile, parentFile);
                    if (Intrinsics.areEqual(jobStore.current(), file) && !jobStore.packageReady(file, false)) {
                        canRestagePaidPackage = ledgerVerdictProject.getCanRestagePaidPackage();
                    }
                }
            }
            objCreateFailure = Boolean.valueOf(canRestagePaidPackage);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        Object obj = Boolean.FALSE;
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = obj;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }

    public static boolean cancelled(File file) {
        file.getClass();
        Regex regex = SessionLedger.HEX64;
        return SessionLedger.project(SessionLedger.scanDiskFacts(file), new LedgerQuery(null, null, 0, null, "", null, false, null, null, 4079)).engineCancelled;
    }

    public static String canonicalKey(File file) {
        Object objCreateFailure;
        try {
            objCreateFailure = file.getCanonicalPath();
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        if (Result.m691exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = file.getAbsolutePath();
        }
        objCreateFailure.getClass();
        return (String) objCreateFailure;
    }

    public static JSONObject cleanup(File file) {
        Object objCreateFailure;
        file.getClass();
        try {
            File file2 = new File(file, "root-cleanup.json");
            if (Files.isRegularFile(file2.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                long length = file2.length();
                if (1 <= length && length < 4097) {
                    objCreateFailure = new JSONObject(FilesKt.readText(file2, Charsets.UTF_8));
                    if (objCreateFailure instanceof Result.Failure) {
                        objCreateFailure = null;
                    }
                    return (JSONObject) objCreateFailure;
                }
            }
            throw new IllegalStateException("Check failed.");
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
    }

    public static KeepCompletion$Cleanup cleanupOf(String str, Throwable th) {
        if (th == null) {
            if (str == null) {
                str = "";
            }
            return StringsKt__StringsJVMKt.startsWith(str, "Kênh root đóng", false) ? KeepCompletion$Cleanup.Unconfirmed : KeepCompletion$Cleanup.Done;
        }
        List<Throwable> list = SequencesKt.toList(SequencesKt.generateSequence(th, new RomArchive$$ExternalSyntheticLambda2((byte) 9)));
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String message = ((Throwable) it.next()).getMessage();
                if (message == null) {
                    message = "";
                }
                if (StringsKt.contains(message, "CMT_TEMP_ROOT", false)) {
                    return KeepCompletion$Cleanup.Failed;
                }
            }
        }
        if (list.isEmpty()) {
            return null;
        }
        for (Throwable th2 : list) {
            if ((th2 instanceof RemoteException) || (th2 instanceof IOException)) {
                return KeepCompletion$Cleanup.Unconfirmed;
            }
        }
        return null;
    }

    public static boolean cleanupSettled(File file) {
        file.getClass();
        JSONObject jSONObjectCleanup = cleanup(file);
        return Intrinsics.areEqual(jSONObjectCleanup != null ? jSONObjectCleanup.optString("outcome") : null, "DONE");
    }

    public static void clearPersistedRfAiSummary(File file) {
        if (file == null) {
            return;
        }
        try {
            Files.deleteIfExists(new File(file, "vivo-rf-ai-summary.json").toPath());
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:140:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:181:0x054d A[PHI: r14 r44
      0x054d: PHI (r14v46 java.util.Set) = (r14v20 java.util.Set), (r14v47 java.util.Set) binds: [B:180:0x054b, B:176:0x052d] A[DONT_GENERATE, DONT_INLINE]
      0x054d: PHI (r44v9 java.lang.Object) = (r44v4 java.lang.Object), (r44v10 java.lang.Object) binds: [B:180:0x054b, B:176:0x052d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:208:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:211:0x0635  */
    /* JADX WARN: Code duplicated, block: B:212:0x0637  */
    /* JADX WARN: Code duplicated, block: B:214:0x063f  */
    /* JADX WARN: Code duplicated, block: B:223:0x0664  */
    /* JADX WARN: Code duplicated, block: B:224:0x0666  */
    /* JADX WARN: Code duplicated, block: B:226:0x066e  */
    /* JADX WARN: Code duplicated, block: B:235:0x06c1 A[LOOP:7: B:234:0x06bf->B:235:0x06c1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:238:0x06fc A[EDGE_INSN: B:238:0x06fc->B:248:0x0725 BREAK  A[LOOP:9: B:240:0x0704->B:247:0x0722], PHI: r44
      0x06fc: PHI (r44v8 java.lang.Object) = (r44v5 java.lang.Object), (r44v6 java.lang.Object) binds: [B:237:0x06fa, B:532:0x06fc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:239:0x0700  */
    /* JADX WARN: Code duplicated, block: B:242:0x070a  */
    /* JADX WARN: Code duplicated, block: B:262:0x07a2  */
    /* JADX WARN: Code duplicated, block: B:408:0x0b95  */
    /* JADX WARN: Code duplicated, block: B:532:0x06fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:541:0x0658 A[EDGE_INSN: B:541:0x0658->B:221:0x0658 BREAK  A[LOOP:11: B:213:0x063d->B:543:0x063d], SYNTHETIC] */
    public static JSONObject collect(String str, boolean z) throws IllegalAccessException, JSONException, NoSuchMethodException, ClassNotFoundException, IOException, ErrnoException, InvocationTargetException {
        Method method;
        String str2;
        String str3;
        Set set;
        String str4;
        Set set2;
        JSONArray jSONArray;
        String str5;
        String str6;
        String str7;
        JSONArray jSONArray2;
        long j;
        JSONArray jSONArray3;
        File file;
        StructStat structStat;
        String str8;
        String strSha256;
        boolean z2;
        int i;
        int i2;
        List list;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i3;
        Object obj;
        Set set3;
        boolean z3;
        boolean z4;
        int size;
        int i4;
        int i5;
        Object obj2;
        int size2;
        int i6;
        int i7;
        Object obj3;
        ArrayList arrayList3;
        int size3;
        int i8;
        Iterator it;
        PackageInfo packageInfo;
        Object obj4;
        boolean z5;
        Object obj5;
        boolean z6;
        int i9;
        str.getClass();
        String str9 = "all_private_v1";
        String str10 = "data_apps_user_v2";
        if (!ArraysKt.toSet(new String[]{"all_private_v1", "data_apps_v1", "data_apps_user_v2"}).contains(str)) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return null;
        }
        if (Process.myUid() != 0) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_ROOT_REQUIRED");
            return null;
        }
        Object objInvoke = Class.forName("android.os.IUserManager$Stub").getMethod("asInterface", IBinder.class).invoke(null, Class.forName("android.os.ServiceManager").getMethod("getService", String.class).invoke(null, "user"));
        String str11 = "Required value was null.";
        if (objInvoke == null) {
            Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
            return null;
        }
        Class<?> cls = Class.forName("android.os.IUserManager");
        Class cls2 = Boolean.TYPE;
        cls2.getClass();
        try {
            method = cls.getMethod("getUsers", cls2);
        } catch (NoSuchMethodException unused) {
            method = cls.getMethod("getUsers", cls2, cls2, cls2);
        }
        Set setUserIds$read = userIds$read(method, objInvoke, false);
        Set setUserIds$read2 = userIds$read(method, objInvoke, true);
        if (!setUserIds$read.containsAll(setUserIds$read2)) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_LIST_INCONSISTENT");
            return null;
        }
        Set set4 = setUserIds$read;
        Set set5 = setUserIds$read2;
        String strCommand$app = KeepUsersMain.INSTANCE.command$app("/system/bin/cmd", "user", "list", "--all", "-v");
        List list2 = SequencesKt.toList(Regex.findAll$default(new Regex("(?m)^([0-9]+) users:$"), strCommand$app));
        if (list2.size() != 1) {
            Util$$ExternalSyntheticLambda2.m$1("Check failed.");
            return null;
        }
        List list3 = SequencesKt.toList(SequencesKt.map(Regex.findAll$default(new Regex("(?m)^([0-9]+): id=([0-9]+), name=.*$"), strCommand$app), new RomArchive$$ExternalSyntheticLambda2((byte) 12)));
        if (list3.size() != Integer.parseInt((String) ((ReversedListReadOnly) ((MatcherMatchResult) CollectionsKt.single(list2)).getGroupValues()).get(1)) || CollectionsKt.distinct(list3).size() != list3.size()) {
            Util$$ExternalSyntheticLambda2.m$1("Check failed.");
            return null;
        }
        List listSorted = CollectionsKt.sorted(list3);
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSorted));
        Iterator it2 = listSorted.iterator();
        while (true) {
            boolean zHasNext = it2.hasNext();
            Class cls3 = Integer.TYPE;
            if (zHasNext) {
                Object objInvoke2 = cls.getMethod("getUserInfo", cls3).invoke(objInvoke, Integer.valueOf(((Number) it2.next()).intValue()));
                if (objInvoke2 == null) {
                    Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_USERINFO_MISSING");
                    return null;
                }
                arrayList4.add(objInvoke2);
            } else {
                int size4 = arrayList4.size();
                if (1 > size4 || size4 >= 17) {
                    Util$$ExternalSyntheticLambda2.m$1("Check failed.");
                    return null;
                }
                ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4));
                int size5 = arrayList4.size();
                int i10 = 0;
                while (true) {
                    str2 = "id";
                    if (i10 >= size5) {
                        break;
                    }
                    Object obj6 = arrayList4.get(i10);
                    i10++;
                    Object obj7 = obj6.getClass().getField("id").get(obj6);
                    obj7.getClass();
                    arrayList5.add((Integer) obj7);
                }
                Set set6 = CollectionsKt.toSet(arrayList5);
                if (!set6.containsAll(set4) || !Intrinsics.areEqual(attributes(new File("/data/system/users/userlist.xml")).second, set6)) {
                    Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_REGISTRY_MISMATCH");
                    return null;
                }
                Object objInvoke3 = Class.forName("android.app.AppGlobals").getMethod("getPackageManager", null).invoke(null, null);
                if (objInvoke3 == null) {
                    Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_PM_UNAVAILABLE");
                    return null;
                }
                JSONArray jSONArray4 = new JSONArray();
                int size6 = arrayList4.size();
                int i11 = 0;
                while (true) {
                    int i12 = 64;
                    String str12 = "/data/system/users/";
                    Class cls4 = cls3;
                    String str13 = ".xml";
                    if (i11 >= size6) {
                        Set set7 = set6;
                        Object obj8 = objInvoke3;
                        String str14 = str11;
                        JSONArray jSONArray5 = jSONArray4;
                        String str15 = str2;
                        JSONArray jSONArray6 = new JSONArray();
                        int i13 = 995;
                        while (true) {
                            if (i13 < 1000) {
                                Set set8 = set7;
                                if (set8.contains(Integer.valueOf(i13))) {
                                    str4 = str12;
                                    set2 = set8;
                                    jSONArray = jSONArray5;
                                    str5 = str13;
                                    str6 = str14;
                                    str7 = str15;
                                    jSONArray2 = jSONArray6;
                                } else {
                                    File file2 = new File(ObjectListKt$$ExternalSyntheticOutline0.m(str12, i13, str13));
                                    StructStat structStatStat = stat(file2);
                                    List listListOf = UnsignedKt.listOf((Object[]) new String[]{"user", "user_de", "system_ce", "system_de", "misc_ce", "misc_de"});
                                    ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf));
                                    Iterator it3 = listListOf.iterator();
                                    while (it3.hasNext()) {
                                        arrayList6.add(new File("/data/" + ((String) it3.next()) + "/" + i13));
                                    }
                                    ArrayList arrayListPlus = CollectionsKt.plus((Collection) arrayList6, (Iterable) UnsignedKt.listOf((Object[]) new File[]{new File(ObjectListKt$$ExternalSyntheticOutline0.m(i13, "/data/misc/vold/user_keys/ce/")), new File(ObjectListKt$$ExternalSyntheticOutline0.m(i13, "/data/misc/vold/user_keys/de/"))}));
                                    File file3 = new File(ObjectListKt$$ExternalSyntheticOutline0.m(i13, str12));
                                    StructStat structStatStat2 = stat(file3);
                                    String str16 = "ABSENT";
                                    if (structStatStat2 != null) {
                                        j = 1;
                                        if (!OsConstants.S_ISDIR(structStatStat2.st_mode) || structStatStat2.st_uid != 1000 || structStatStat2.st_gid != 1000 || (structStatStat2.st_mode & 2) != 0) {
                                            Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_ORPHAN_METADATA_TYPE");
                                            return null;
                                        }
                                        File[] fileArrListFiles = file3.listFiles();
                                        if (fileArrListFiles == null) {
                                            Util$$ExternalSyntheticLambda2.m$1(str14);
                                            return null;
                                        }
                                        List listSortedWith = ArraysKt.sortedWith(fileArrListFiles, new RuntimeStore$profiles$$inlined$sortedBy$1((byte) 3));
                                        if (listSortedWith.size() > i12) {
                                            Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_ORPHAN_METADATA_LIMIT");
                                            return null;
                                        }
                                        ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith));
                                        Iterator it4 = listSortedWith.iterator();
                                        long j2 = 0;
                                        while (true) {
                                            Iterator it5 = it4;
                                            if (!it4.hasNext()) {
                                                jSONArray3 = jSONArray6;
                                                str4 = str12;
                                                file = file2;
                                                set2 = set8;
                                                structStat = structStatStat;
                                                File file4 = file3;
                                                jSONArray = jSONArray5;
                                                str5 = str13;
                                                str8 = str16;
                                                str6 = str14;
                                                StructStat structStatStat3 = stat(file4);
                                                if (structStatStat3 == null) {
                                                    Util$$ExternalSyntheticLambda2.m$1(str6);
                                                    return null;
                                                }
                                                if (structStatStat3.st_dev != structStatStat2.st_dev || structStatStat3.st_ino != structStatStat2.st_ino || structStatStat3.st_mode != structStatStat2.st_mode || structStatStat3.st_uid != structStatStat2.st_uid || structStatStat3.st_gid != structStatStat2.st_gid) {
                                                    break;
                                                }
                                                File[] fileArrListFiles2 = file4.listFiles();
                                                if (fileArrListFiles2 == null) {
                                                    Util$$ExternalSyntheticLambda2.m$1(str6);
                                                    return null;
                                                }
                                                ArrayList arrayList8 = new ArrayList(fileArrListFiles2.length);
                                                for (File file5 : fileArrListFiles2) {
                                                    arrayList8.add(file5.getName());
                                                }
                                                List listSorted2 = CollectionsKt.sorted(arrayList8);
                                                ArrayList arrayList9 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith));
                                                Iterator it6 = listSortedWith.iterator();
                                                while (it6.hasNext()) {
                                                    arrayList9.add(((File) it6.next()).getName());
                                                }
                                                if (!listSorted2.equals(arrayList9)) {
                                                    break;
                                                }
                                                String string = new JSONArray((Collection) UnsignedKt.listOf(Integer.valueOf(structStatStat2.st_mode), Integer.valueOf(structStatStat2.st_uid), Integer.valueOf(structStatStat2.st_gid), new JSONArray((Collection) arrayList7))).toString();
                                                string.getClass();
                                                byte[] bytes = string.getBytes(Charsets.UTF_8);
                                                bytes.getClass();
                                                strSha256 = RomProfileKt.sha256(bytes);
                                                break;
                                            }
                                            File file6 = (File) it5.next();
                                            String str17 = str12;
                                            File file7 = file2;
                                            File file8 = file3;
                                            FileDescriptor fileDescriptorOpen = Os.open(file6.getPath(), OsConstants.O_RDONLY | OsConstants.O_NOFOLLOW | OsConstants.O_NONBLOCK | OsConstants.O_CLOEXEC, 0);
                                            FileInputStream fileInputStream = new FileInputStream(fileDescriptorOpen);
                                            try {
                                                StructStat structStatFstat = Os.fstat(fileDescriptorOpen);
                                                if (OsConstants.S_ISREG(structStatFstat.st_mode)) {
                                                    JSONArray jSONArray7 = jSONArray5;
                                                    String str18 = str13;
                                                    if (structStatFstat.st_nlink == 1 && structStatFstat.st_uid == 1000 && structStatFstat.st_gid == 1000 && (structStatFstat.st_mode & 2) == 0) {
                                                        long j3 = structStatFstat.st_size;
                                                        if (0 <= j3 && j3 < 4194305) {
                                                            j2 += j3;
                                                            if (j2 > 16777216) {
                                                                throw new IllegalStateException("CMT_USERS_ORPHAN_METADATA_LIMIT");
                                                            }
                                                            byte[] nBytes = fileInputStream.readNBytes(((int) j3) + 1);
                                                            StructStat structStatFstat2 = Os.fstat(fileDescriptorOpen);
                                                            StructStat structStatStat4 = stat(file6);
                                                            if (structStatStat4 == null) {
                                                                throw new IllegalStateException(str14);
                                                            }
                                                            Set set9 = set8;
                                                            StructStat structStat2 = structStatStat;
                                                            long length = nBytes.length;
                                                            long j4 = structStatFstat.st_size;
                                                            if (length == j4 && structStatStat4.st_dev == structStatFstat.st_dev && structStatStat4.st_ino == structStatFstat.st_ino && structStatFstat2.st_size == j4 && structStatFstat2.st_mtime == structStatFstat.st_mtime && structStatFstat2.st_ctime == structStatFstat.st_ctime) {
                                                                int i14 = structStatFstat2.st_mode;
                                                                int i15 = structStatFstat.st_mode;
                                                                if (i14 == i15) {
                                                                    int i16 = structStatFstat2.st_uid;
                                                                    int i17 = structStatFstat.st_uid;
                                                                    if (i16 == i17) {
                                                                        int i18 = structStatFstat2.st_gid;
                                                                        JSONArray jSONArray8 = jSONArray6;
                                                                        int i19 = structStatFstat.st_gid;
                                                                        if (i18 == i19) {
                                                                            String str19 = str16;
                                                                            long j5 = structStatFstat2.st_nlink;
                                                                            long j6 = structStatFstat.st_nlink;
                                                                            if (j5 == j6 && structStatStat4.st_mode == i15 && structStatStat4.st_uid == i17 && structStatStat4.st_gid == i19 && structStatStat4.st_nlink == j6 && structStatStat4.st_size == j4) {
                                                                                JSONArray jSONArray9 = new JSONArray((Collection) UnsignedKt.listOf(file6.getName(), Integer.valueOf(structStatFstat.st_mode), Integer.valueOf(structStatFstat.st_uid), Integer.valueOf(structStatFstat.st_gid), Long.valueOf(structStatFstat.st_size), RomProfileKt.sha256(nBytes)));
                                                                                fileInputStream.close();
                                                                                arrayList7.add(jSONArray9);
                                                                                it4 = it5;
                                                                                str12 = str17;
                                                                                file3 = file8;
                                                                                str13 = str18;
                                                                                file2 = file7;
                                                                                jSONArray5 = jSONArray7;
                                                                                set8 = set9;
                                                                                structStatStat = structStat2;
                                                                                jSONArray6 = jSONArray8;
                                                                                str16 = str19;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            throw new IllegalStateException("CMT_USERS_ORPHAN_METADATA_CHANGED");
                                                        }
                                                    }
                                                }
                                                throw new IllegalStateException("CMT_USERS_ORPHAN_METADATA_FILE");
                                            } catch (Throwable th) {
                                                try {
                                                    throw th;
                                                } catch (Throwable th2) {
                                                    ResultKt.closeFinally(fileInputStream, th);
                                                    throw th2;
                                                }
                                            }
                                        }
                                    }
                                    jSONArray3 = jSONArray6;
                                    str4 = str12;
                                    file = file2;
                                    set2 = set8;
                                    structStat = structStatStat;
                                    jSONArray = jSONArray5;
                                    str5 = str13;
                                    strSha256 = "ABSENT";
                                    str8 = strSha256;
                                    str6 = str14;
                                    j = 1;
                                    str7 = str15;
                                    JSONObject jSONObjectPut = ErrorCode$EnumUnboxingLocalUtility.m(i13, str7).put("metadataExists", (structStat == null && strSha256.equals(str8)) ? false : true).put("metadataDirectorySha256", strSha256);
                                    if (structStat != null) {
                                        StructStat structStat3 = structStat;
                                        if (OsConstants.S_ISREG(structStat3.st_mode) && structStat3.st_nlink == j && Intrinsics.areEqual(((Map) attributes(file).first).get(str7), String.valueOf(i13))) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                    } else {
                                        z2 = true;
                                    }
                                    JSONObject jSONObjectPut2 = jSONObjectPut.put("metadataSafe", z2);
                                    List listPackages = packages(i13, obj8, true);
                                    if (!listPackages.isEmpty()) {
                                        Iterator it7 = listPackages.iterator();
                                        i = 0;
                                        while (true) {
                                            if (!it7.hasNext()) {
                                                break;
                                            }
                                            ApplicationInfo applicationInfo = ((PackageInfo) it7.next()).applicationInfo;
                                            if (applicationInfo == null) {
                                                Util$$ExternalSyntheticLambda2.m$1(str6);
                                                return null;
                                            }
                                            if ((applicationInfo.flags & 8388608) != 0 && (i = i + 1) < 0) {
                                                UnsignedKt.throwCountOverflow();
                                                throw null;
                                            }
                                        }
                                    } else {
                                        i = 0;
                                    }
                                    JSONObject jSONObjectPut3 = jSONObjectPut2.put("packages", i);
                                    if (arrayListPlus.isEmpty()) {
                                        i2 = 0;
                                    } else {
                                        int size7 = arrayListPlus.size();
                                        i2 = 0;
                                        int i20 = 0;
                                        while (i20 < size7) {
                                            Object obj9 = arrayListPlus.get(i20);
                                            i20++;
                                            if (stat((File) obj9) != null && (i2 = i2 + 1) < 0) {
                                                UnsignedKt.throwCountOverflow();
                                                throw null;
                                            }
                                        }
                                    }
                                    JSONObject jSONObjectPut4 = jSONObjectPut3.put("dataPaths", i2);
                                    jSONArray2 = jSONArray3;
                                    jSONArray2.put(jSONObjectPut4);
                                }
                                i13++;
                                str14 = str6;
                                str15 = str7;
                                jSONArray6 = jSONArray2;
                                str12 = str4;
                                str13 = str5;
                                jSONArray5 = jSONArray;
                                set7 = set2;
                                i12 = 64;
                            } else {
                                JSONArray jSONArray10 = jSONArray6;
                                JSONArray jSONArray11 = jSONArray5;
                                String str20 = str13;
                                String str21 = str14;
                                Set set10 = set7;
                                File[] fileArrListFiles3 = new File("/data/system/users").listFiles();
                                if (fileArrListFiles3 == null) {
                                    Util$$ExternalSyntheticLambda2.m$1(str21);
                                    return null;
                                }
                                int length2 = fileArrListFiles3.length;
                                int i21 = 0;
                                while (true) {
                                    if (i21 >= length2) {
                                        JSONObject jSONObjectPut5 = new JSONObject().put("schema", 1).put("users", jSONArray11).put("extraClones", jSONArray10);
                                        jSONObjectPut5.getClass();
                                        return jSONObjectPut5;
                                    }
                                    File file9 = fileArrListFiles3[i21];
                                    String name = file9.getName();
                                    if (ErrorCode$EnumUnboxingLocalUtility.m$1(name, "[0-9]+\\.xml", name)) {
                                        String name2 = file9.getName();
                                        name2.getClass();
                                        str3 = str20;
                                        int i22 = Integer.parseInt(StringsKt.removeSuffix(name2, str3));
                                        set = set10;
                                        if (!set.contains(Integer.valueOf(i22))) {
                                            if (995 > i22 || i22 >= 1000) {
                                                Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_UNSUPPORTED_METADATA");
                                                return null;
                                            }
                                        }
                                        i21++;
                                        str20 = str3;
                                        set10 = set;
                                    } else {
                                        str3 = str20;
                                        set = set10;
                                    }
                                    i21++;
                                    str20 = str3;
                                    set10 = set;
                                }
                            }
                        }
                        Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_ORPHAN_METADATA_CHANGED");
                        return null;
                    }
                    int i23 = size6;
                    Object obj10 = arrayList4.get(i11);
                    int i24 = i11 + 1;
                    ArrayList arrayList10 = arrayList4;
                    Object obj11 = obj10.getClass().getField(str2).get(obj10);
                    Integer num = obj11 instanceof Integer ? (Integer) obj11 : null;
                    if (num == null) {
                        Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_FIELD_INVALID");
                        return null;
                    }
                    int iIntValue = num.intValue();
                    String str22 = str11;
                    Object obj12 = obj10.getClass().getField("serialNumber").get(obj10);
                    Set set11 = set6;
                    Number number = obj12 instanceof Number ? (Number) obj12 : null;
                    if (number == null) {
                        Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_FIELD_INVALID");
                        return null;
                    }
                    Set set12 = set4;
                    JSONArray jSONArray12 = jSONArray4;
                    long jLongValue = number.longValue();
                    Object obj13 = obj10.getClass().getField("userType").get(obj10);
                    String str23 = obj13 instanceof String ? (String) obj13 : null;
                    if (str23 == null) {
                        Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_FIELD_INVALID");
                        return null;
                    }
                    Object obj14 = obj10.getClass().getField("profileGroupId").get(obj10);
                    Integer num2 = obj14 instanceof Integer ? (Integer) obj14 : null;
                    if (num2 == null) {
                        Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_FIELD_INVALID");
                        return null;
                    }
                    int iIntValue2 = num2.intValue();
                    Map map = (Map) attributes(new File(ObjectListKt$$ExternalSyntheticOutline0.m("/data/system/users/", iIntValue, ".xml"))).first;
                    List listPackages2 = packages(iIntValue, objInvoke3, true);
                    ArrayList arrayList11 = new ArrayList();
                    Iterator it8 = listPackages2.iterator();
                    while (true) {
                        list = listPackages2;
                        if (!it8.hasNext()) {
                            break;
                        }
                        Map map2 = map;
                        Object next = it8.next();
                        Set set13 = set5;
                        if (!Intrinsics.areEqual(((PackageInfo) next).packageName, BuildConfig.APPLICATION_ID)) {
                            arrayList11.add(next);
                        }
                        map = map2;
                        listPackages2 = list;
                        set5 = set13;
                    }
                    Map map3 = map;
                    Set set14 = set5;
                    Object objInvoke4 = cls.getMethod("isUserUnlocked", cls4).invoke(objInvoke, Integer.valueOf(iIntValue));
                    Boolean bool = objInvoke4 instanceof Boolean ? (Boolean) objInvoke4 : null;
                    if (bool == null) {
                        Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_FIELD_INVALID");
                        return null;
                    }
                    boolean zBooleanValue = bool.booleanValue();
                    String str24 = (iIntValue == 10 && z) ? str10 : str;
                    LinkedHashMap linkedHashMapMembership = str24.equals(str10) ? membership(objInvoke3, iIntValue, arrayList11, zBooleanValue && (10 > iIntValue || iIntValue >= 995)) : null;
                    if (linkedHashMapMembership == null) {
                        arrayList = arrayList11;
                    } else {
                        arrayList = new ArrayList();
                        int size8 = arrayList11.size();
                        int i25 = 0;
                        while (i25 < size8) {
                            int i26 = size8;
                            Object obj15 = arrayList11.get(i25);
                            int i27 = i25 + 1;
                            if (linkedHashMapMembership.containsKey(((PackageInfo) obj15).packageName)) {
                                arrayList.add(obj15);
                            }
                            size8 = i26;
                            i25 = i27;
                        }
                    }
                    ArrayList arrayList12 = new ArrayList();
                    int size9 = arrayList.size();
                    int i28 = 0;
                    while (true) {
                        if (i28 < size9) {
                            int i29 = size9;
                            Object obj16 = arrayList.get(i28);
                            int i30 = i28 + 1;
                            ApplicationInfo applicationInfo2 = ((PackageInfo) obj16).applicationInfo;
                            if (applicationInfo2 == null) {
                                Util$$ExternalSyntheticLambda2.m$1(str22);
                                return null;
                            }
                            if ((applicationInfo2.flags & 129) == 0) {
                                arrayList12.add(obj16);
                            }
                            size9 = i29;
                            i28 = i30;
                        }
                    }
                    List listListOf2 = UnsignedKt.listOf((Object[]) new String[]{"/system/", "/system_ext/", "/product/", "/vendor/", "/odm/", "/apex/", "/my_stock/", "/my_product/", "/my_preload/", "/my_heytap/", "/my_company/", "/my_carrier/", "/my_region/", "/my_bigball/", "/my_engineering/"});
                    if (!str24.equals(str9)) {
                        arrayList2 = new ArrayList();
                        int size10 = arrayList.size();
                        int i31 = 0;
                        while (true) {
                            if (i31 >= size10) {
                                break;
                            }
                            int i32 = size10;
                            Object obj17 = arrayList.get(i31);
                            int i33 = i31 + 1;
                            ApplicationInfo applicationInfo3 = ((PackageInfo) obj17).applicationInfo;
                            if (applicationInfo3 == null) {
                                Util$$ExternalSyntheticLambda2.m$1(str22);
                                return null;
                            }
                            ArrayList arrayList13 = arrayList;
                            String str25 = applicationInfo3.sourceDir;
                            String str26 = str24;
                            String canonicalPath = str25 != null ? new File(str25).getCanonicalPath() : null;
                            if (canonicalPath == null) {
                                if ((applicationInfo3.flags & 129) == 0) {
                                    arrayList2.add(obj17);
                                    break;
                                }
                            } else {
                                if (listListOf2.isEmpty()) {
                                    arrayList2.add(obj17);
                                    break;
                                    break;
                                }
                                Iterator it9 = listListOf2.iterator();
                                while (true) {
                                    if (!it9.hasNext()) {
                                        arrayList2.add(obj17);
                                        break;
                                        break;
                                    }
                                    Iterator it10 = it9;
                                    if (StringsKt__StringsJVMKt.startsWith(canonicalPath, (String) it9.next(), false)) {
                                        break;
                                    }
                                    it9 = it10;
                                }
                            }
                            size10 = i32;
                            i31 = i33;
                            arrayList = arrayList13;
                            str24 = str26;
                        }
                    } else {
                        arrayList2 = arrayList12;
                    }
                    String str27 = str24;
                    ArrayList arrayList14 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list));
                    Iterator it11 = list.iterator();
                    while (it11.hasNext()) {
                        arrayList14.add(((PackageInfo) it11.next()).packageName);
                    }
                    Set set15 = CollectionsKt.toSet(arrayList14);
                    TreeSet treeSet = new TreeSet();
                    ArraysKt.toCollection(new String[0], treeSet);
                    File file10 = new File(ObjectListKt$$ExternalSyntheticOutline0.m(iIntValue, "/data/user_de/"));
                    StructStat structStatStat5 = stat(file10);
                    if (structStatStat5 == null) {
                        i3 = 0;
                    } else {
                        if (!OsConstants.S_ISDIR(structStatStat5.st_mode)) {
                            Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_DATA_TYPE");
                            return null;
                        }
                        File[] fileArrListFiles4 = file10.listFiles();
                        if (fileArrListFiles4 == null) {
                            Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_DATA_UNREADABLE");
                            return null;
                        }
                        int length3 = fileArrListFiles4.length;
                        int i34 = 0;
                        int i35 = 0;
                        while (true) {
                            if (i34 >= length3) {
                                i3 = i35;
                                break;
                            }
                            File file11 = fileArrListFiles4[i34];
                            int i36 = i34;
                            if (Intrinsics.areEqual(file11.getName(), BuildConfig.APPLICATION_ID)) {
                                i9 = length3;
                            } else {
                                String name3 = file11.getName();
                                i9 = length3;
                                if (!ErrorCode$EnumUnboxingLocalUtility.m$1(name3, "[A-Za-z0-9_.]+", name3)) {
                                    Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_DATA_NAME");
                                    return null;
                                }
                                treeSet.add(file11.getName());
                                if (!set15.contains(file11.getName())) {
                                    i35++;
                                }
                            }
                            i34 = i36 + 1;
                            length3 = i9;
                        }
                    }
                    byte[] bytes2 = CollectionsKt.joinToString$default(treeSet, "\n", null, null, null, 62).getBytes(Charsets.UTF_8);
                    bytes2.getClass();
                    String strSha257 = RomProfileKt.sha256(bytes2);
                    JSONObject jSONObjectPut6 = new JSONObject().put(str2, iIntValue).put("serial", jLongValue).put("type", str23).put("parent", iIntValue2);
                    Object obj18 = obj10.getClass().getField("partial").get(obj10);
                    obj18.getClass();
                    JSONObject jSONObjectPut7 = jSONObjectPut6.put("partial", ((Boolean) obj18).booleanValue());
                    Object obj19 = obj10.getClass().getField("preCreated").get(obj10);
                    obj19.getClass();
                    JSONObject jSONObjectPut8 = jSONObjectPut7.put("preCreated", ((Boolean) obj19).booleanValue());
                    if (set12.contains(Integer.valueOf(iIntValue))) {
                        Integer numValueOf = Integer.valueOf(iIntValue);
                        obj = BuildConfig.APPLICATION_ID;
                        set3 = set14;
                        if (!set3.contains(numValueOf)) {
                            z3 = true;
                        }
                        Set set16 = set3;
                        JSONObject jSONObjectPut9 = jSONObjectPut8.put("removing", z3);
                        Object obj20 = obj10.getClass().getField("partial").get(obj10);
                        obj20.getClass();
                        boolean zBooleanValue2 = ((Boolean) obj20).booleanValue();
                        Object obj21 = obj10.getClass().getField("preCreated").get(obj10);
                        obj21.getClass();
                        boolean zBooleanValue3 = ((Boolean) obj21).booleanValue();
                        map3.getClass();
                        String str28 = str2;
                        if (!Intrinsics.areEqual(map3.get(str2), String.valueOf(iIntValue)) && Intrinsics.areEqual(map3.get("serialNumber"), String.valueOf(jLongValue)) && Intrinsics.areEqual(map3.get("type"), str23)) {
                            String str29 = (String) map3.get("partial");
                            if (str29 == null) {
                                str29 = "false";
                            }
                            if (str29.equals(String.valueOf(zBooleanValue2))) {
                                String str30 = (String) map3.get("preCreated");
                                if ((str30 != null ? str30 : "false").equals(String.valueOf(zBooleanValue3))) {
                                    if (iIntValue != 0) {
                                        String str31 = (String) map3.get("profileGroupId");
                                        if (str31 == null) {
                                            str31 = "-10000";
                                        }
                                        if (!str31.equals(String.valueOf(iIntValue2))) {
                                            z4 = false;
                                        }
                                    }
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                            } else {
                                z4 = false;
                            }
                        } else {
                            z4 = false;
                        }
                        JSONObject jSONObjectPut10 = jSONObjectPut9.put("metadataMatches", z4);
                        Object obj22 = objInvoke;
                        Object objInvoke5 = cls.getMethod("isUserRunning", cls4).invoke(obj22, Integer.valueOf(iIntValue));
                        objInvoke5.getClass();
                        JSONObject jSONObjectPut11 = jSONObjectPut10.put("running", ((Boolean) objInvoke5).booleanValue()).put("unlocked", zBooleanValue);
                        if (arrayList12.isEmpty()) {
                            size = arrayList12.size();
                            i4 = 0;
                            i5 = 0;
                            while (true) {
                                if (i5 < size) {
                                    break;
                                }
                                obj2 = arrayList12.get(i5);
                                i5++;
                                if (!collect$installed(linkedHashMapMembership, (PackageInfo) obj2) && (i4 = i4 + 1) < 0) {
                                    UnsignedKt.throwCountOverflow();
                                    throw null;
                                }
                            }
                        } else {
                            i4 = 0;
                        }
                        JSONObject jSONObjectPut12 = jSONObjectPut11.put("privatePackages", i4);
                        if (arrayList12.isEmpty()) {
                            i6 = 0;
                        } else {
                            size2 = arrayList12.size();
                            i6 = 0;
                            i7 = 0;
                            while (i7 < size2) {
                                obj3 = arrayList12.get(i7);
                                i7++;
                                if (collect$installed(linkedHashMapMembership, (PackageInfo) obj3) && (i6 = i6 + 1) < 0) {
                                    UnsignedKt.throwCountOverflow();
                                    throw null;
                                }
                            }
                        }
                        JSONObject jSONObjectPut13 = jSONObjectPut12.put("retainedPackages", i6).put("unknownDataDirectories", i3).put("dataDirectoriesSha256", strSha257).put("sourcePackagesSha256", collect$digest(linkedHashMapMembership, arrayList11, true)).put("privatePackagesSha256", collect$digest(linkedHashMapMembership, arrayList12, false));
                        arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2));
                        size3 = arrayList2.size();
                        i8 = 0;
                        while (i8 < size3) {
                            Object obj23 = arrayList2.get(i8);
                            i8++;
                            PackageInfo packageInfo2 = (PackageInfo) obj23;
                            arrayList3.add(packageIdentity(packageInfo2, collect$installed(linkedHashMapMembership, packageInfo2)));
                        }
                        JSONObject jSONObjectPut14 = jSONObjectPut13.put("protectedPackageIdentities", new JSONArray((Collection) CollectionsKt.sorted(arrayList3))).put("protectedPackageCount", arrayList2.size()).put("packageRetentionPolicy", str27);
                        if (list.isEmpty()) {
                            obj4 = obj;
                            z5 = false;
                            break;
                        }
                        it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                obj4 = obj;
                                z5 = false;
                                break;
                            }
                            packageInfo = (PackageInfo) it.next();
                            obj4 = obj;
                            if (!Intrinsics.areEqual(packageInfo.packageName, obj4) && collect$installed(linkedHashMapMembership, packageInfo)) {
                                z5 = true;
                                break;
                            }
                            obj = obj4;
                        }
                        JSONObject jSONObjectPut15 = jSONObjectPut14.put("cmtInstalled", z5);
                        if (z || iIntValue != 10) {
                            obj5 = objInvoke3;
                        } else {
                            Object obj24 = obj10.getClass().getField("flags").get(obj10);
                            obj24.getClass();
                            JSONObject jSONObjectPut16 = jSONObjectPut15.put("flags", ((Integer) obj24).intValue());
                            Object objInvoke6 = obj10.getClass().getMethod("isInitialized", null).invoke(obj10, null);
                            objInvoke6.getClass();
                            JSONObject jSONObjectPut17 = jSONObjectPut16.put("initialized", ((Boolean) objInvoke6).booleanValue()).put("systemSpace", collect(10));
                            obj5 = objInvoke3;
                            List listPackages3 = packages(iIntValue, obj5, false);
                            if (listPackages3.isEmpty()) {
                                z6 = false;
                                break;
                            }
                            Iterator it12 = listPackages3.iterator();
                            while (true) {
                                if (!it12.hasNext()) {
                                    z6 = false;
                                    break;
                                }
                                if (Intrinsics.areEqual(((PackageInfo) it12.next()).packageName, obj4)) {
                                    z6 = true;
                                    break;
                                }
                            }
                            jSONObjectPut17.put("cmtInstalled", z6);
                        }
                        String string2 = new JSONArray((Collection) UnsignedKt.listOf(str23, Integer.valueOf(iIntValue2), Boolean.valueOf(jSONObjectPut15.getBoolean("preCreated")), collect$digest(linkedHashMapMembership, arrayList11, true), strSha257)).toString();
                        string2.getClass();
                        byte[] bytes3 = string2.getBytes(Charsets.UTF_8);
                        bytes3.getClass();
                        jSONObjectPut15.put("templateSha256", RomProfileKt.sha256(bytes3));
                        jSONArray12.put(jSONObjectPut15);
                        objInvoke3 = obj5;
                        objInvoke = obj22;
                        jSONArray4 = jSONArray12;
                        cls3 = cls4;
                        size6 = i23;
                        arrayList4 = arrayList10;
                        i11 = i24;
                        str11 = str22;
                        set6 = set11;
                        set4 = set12;
                        str10 = str10;
                        set5 = set16;
                        str9 = str9;
                        str2 = str28;
                    } else {
                        obj = BuildConfig.APPLICATION_ID;
                        set3 = set14;
                    }
                    Object obj25 = obj10.getClass().getField("flags").get(obj10);
                    obj25.getClass();
                    if ((((Integer) obj25).intValue() & 64) != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    Set set17 = set3;
                    JSONObject jSONObjectPut18 = jSONObjectPut8.put("removing", z3);
                    Object obj26 = obj10.getClass().getField("partial").get(obj10);
                    obj26.getClass();
                    boolean zBooleanValue4 = ((Boolean) obj26).booleanValue();
                    Object obj27 = obj10.getClass().getField("preCreated").get(obj10);
                    obj27.getClass();
                    boolean zBooleanValue5 = ((Boolean) obj27).booleanValue();
                    map3.getClass();
                    String str210 = str2;
                    if (!Intrinsics.areEqual(map3.get(str2), String.valueOf(iIntValue))) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    JSONObject jSONObjectPut19 = jSONObjectPut18.put("metadataMatches", z4);
                    Object obj28 = objInvoke;
                    Object objInvoke7 = cls.getMethod("isUserRunning", cls4).invoke(obj28, Integer.valueOf(iIntValue));
                    objInvoke7.getClass();
                    JSONObject jSONObjectPut110 = jSONObjectPut19.put("running", ((Boolean) objInvoke7).booleanValue()).put("unlocked", zBooleanValue);
                    if (arrayList12.isEmpty()) {
                        size = arrayList12.size();
                        i4 = 0;
                        i5 = 0;
                        while (true) {
                            if (i5 < size) {
                                break;
                                break;
                            }
                            obj2 = arrayList12.get(i5);
                            i5++;
                            if (!collect$installed(linkedHashMapMembership, (PackageInfo) obj2)) {
                            }
                        }
                    } else {
                        i4 = 0;
                    }
                    JSONObject jSONObjectPut111 = jSONObjectPut110.put("privatePackages", i4);
                    if (arrayList12.isEmpty()) {
                        i6 = 0;
                    } else {
                        size2 = arrayList12.size();
                        i6 = 0;
                        i7 = 0;
                        while (i7 < size2) {
                            obj3 = arrayList12.get(i7);
                            i7++;
                            if (collect$installed(linkedHashMapMembership, (PackageInfo) obj3)) {
                            }
                        }
                    }
                    JSONObject jSONObjectPut112 = jSONObjectPut111.put("retainedPackages", i6).put("unknownDataDirectories", i3).put("dataDirectoriesSha256", strSha257).put("sourcePackagesSha256", collect$digest(linkedHashMapMembership, arrayList11, true)).put("privatePackagesSha256", collect$digest(linkedHashMapMembership, arrayList12, false));
                    arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2));
                    size3 = arrayList2.size();
                    i8 = 0;
                    while (i8 < size3) {
                        Object obj29 = arrayList2.get(i8);
                        i8++;
                        PackageInfo packageInfo3 = (PackageInfo) obj29;
                        arrayList3.add(packageIdentity(packageInfo3, collect$installed(linkedHashMapMembership, packageInfo3)));
                    }
                    JSONObject jSONObjectPut113 = jSONObjectPut112.put("protectedPackageIdentities", new JSONArray((Collection) CollectionsKt.sorted(arrayList3))).put("protectedPackageCount", arrayList2.size()).put("packageRetentionPolicy", str27);
                    if (list.isEmpty()) {
                        obj4 = obj;
                        z5 = false;
                        break;
                    }
                    it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            obj4 = obj;
                            z5 = false;
                            break;
                        }
                        packageInfo = (PackageInfo) it.next();
                        obj4 = obj;
                        if (!Intrinsics.areEqual(packageInfo.packageName, obj4)) {
                        }
                        obj = obj4;
                    }
                    JSONObject jSONObjectPut114 = jSONObjectPut113.put("cmtInstalled", z5);
                    if (z) {
                        obj5 = objInvoke3;
                    } else {
                        obj5 = objInvoke3;
                    }
                    String string3 = new JSONArray((Collection) UnsignedKt.listOf(str23, Integer.valueOf(iIntValue2), Boolean.valueOf(jSONObjectPut114.getBoolean("preCreated")), collect$digest(linkedHashMapMembership, arrayList11, true), strSha257)).toString();
                    string3.getClass();
                    byte[] bytes4 = string3.getBytes(Charsets.UTF_8);
                    bytes4.getClass();
                    jSONObjectPut114.put("templateSha256", RomProfileKt.sha256(bytes4));
                    jSONArray12.put(jSONObjectPut114);
                    objInvoke3 = obj5;
                    objInvoke = obj28;
                    jSONArray4 = jSONArray12;
                    cls3 = cls4;
                    size6 = i23;
                    arrayList4 = arrayList10;
                    i11 = i24;
                    str11 = str22;
                    set6 = set11;
                    set4 = set12;
                    str10 = str10;
                    set5 = set17;
                    str9 = str9;
                    str2 = str210;
                }
            }
        }
    }

    public static /* synthetic */ JSONObject collect$default(int i, String str) {
        if ((i & 1) != 0) {
            str = "all_private_v1";
        }
        return collect(str, false);
    }

    public static final String collect$digest(LinkedHashMap linkedHashMap, ArrayList arrayList, boolean z) {
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            PackageInfo packageInfo = (PackageInfo) obj;
            String str = packageInfo.packageName;
            str.getClass();
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            if (applicationInfo == null) {
                Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
                return null;
            }
            arrayList2.add(new JSONArray((Collection) CollectionsKt.plus((Collection) UnsignedKt.listOf(str, Integer.valueOf(applicationInfo.uid % 100000), Boolean.valueOf(collect$installed(linkedHashMap, packageInfo))), z ? UnsignedKt.listOf(Long.valueOf(packageInfo.getLongVersionCode())) : EmptyList.INSTANCE)));
        }
        String string = new JSONArray((Collection) arrayList2).toString();
        string.getClass();
        byte[] bytes = string.getBytes(Charsets.UTF_8);
        bytes.getClass();
        return RomProfileKt.sha256(bytes);
    }

    public static final boolean collect$installed(Map map, PackageInfo packageInfo) {
        Boolean bool;
        if (map != null && (bool = (Boolean) map.get(packageInfo.packageName)) != null) {
            return bool.booleanValue();
        }
        ApplicationInfo applicationInfo = packageInfo.applicationInfo;
        if (applicationInfo != null) {
            return (applicationInfo.flags & 8388608) != 0;
        }
        Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
        return false;
    }

    public static boolean currentCn105BeforeOrder(RomProfile romProfile, RomProfile romProfile2) {
        romProfile.getClass();
        String str = romProfile.id;
        romProfile2.getClass();
        RuntimePackage runtimePackage = romProfile2.runtime;
        if (runtimePackage != null && Intrinsics.areEqual(str, "v2_x9pro_cn17_105_glo17_102_keep") && Intrinsics.areEqual(romProfile.hash, "7500cb15ccb1199bc630bd48bb63c6dddbf1d89552b325f0d9502780a88f559e") && Intrinsics.areEqual(romProfile2.id, str) && runtimePackage.enabled) {
            String str2 = runtimePackage.channel;
            str2.getClass();
            if (str2.length() == 0 && ((Intrinsics.areEqual(romProfile2.hash, "8d5e8f488adad3f9ff121645e6a8ea799848af3305487289ce70e8bcb39c0042") || runtimePackage.repairs.contains("8d5e8f488adad3f9ff121645e6a8ea799848af3305487289ce70e8bcb39c0042")) && Intrinsics.areEqual(romProfile2.effectiveContractHash, "47641f7dae6208ed47f5a1d5267946f89f6c381c5ea403a15ac7d5a28771e22f"))) {
                RomSource romSource = runtimePackage.archive;
                if (Intrinsics.areEqual(romSource != null ? romSource.hash : null, "fee511699b0947c0eea8e640475b706cc33cbfee6d60024c95a9c84d3408104b")) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String excludedMarketFor(DeviceInfo deviceInfo, RomProfile romProfile) {
        romProfile.getClass();
        if (!romProfile.getVivoRegionSwitch()) {
            return null;
        }
        String str = deviceInfo.firmwareMarket;
        if (StringsKt.isBlank(str)) {
            return null;
        }
        return str;
    }

    public static String extractWireCalPlan(String str, String str2) {
        Object next;
        Object next2;
        String string;
        String lowerCase = null;
        if (str != null && !StringsKt.isBlank(str)) {
            Iterator it = StringsKt.lineSequence(str).iterator();
            while (true) {
                LinesIterator linesIterator = (LinesIterator) it;
                if (!linesIterator.hasNext()) {
                    break;
                }
                String string2 = StringsKt.trim((String) linesIterator.next()).toString();
                if (StringsKt__StringsJVMKt.startsWith(string2, "entry=bom=", false)) {
                    List listSplit$default = StringsKt.split$default(StringsKt.removePrefix("entry=", string2), new char[]{'|'});
                    Iterator it2 = listSplit$default.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!StringsKt__StringsJVMKt.startsWith((String) next, "bom=", false));
                    String str3 = (String) next;
                    String string3 = str3 != null ? StringsKt.trim(StringsKt.removePrefix("bom=", str3)).toString() : null;
                    if (string3 == null) {
                        string3 = "";
                    }
                    if (str2 == null || string3.equalsIgnoreCase(StringsKt.trim(str2).toString())) {
                        Iterator it3 = listSplit$default.iterator();
                        do {
                            if (!it3.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it3.next();
                        } while (!StringsKt__StringsJVMKt.startsWith((String) next2, "cal_plan=", false));
                        String str4 = (String) next2;
                        if (str4 != null && (string = StringsKt.trim(StringsKt.removePrefix("cal_plan=", str4)).toString()) != null) {
                            lowerCase = string.toLowerCase(Locale.ROOT);
                            lowerCase.getClass();
                        }
                        String str5 = lowerCase != null ? lowerCase : "";
                        return StringsKt.isBlank(str5) ? "none" : str5;
                    }
                }
            }
        }
        return null;
    }

    public static void fallbackNonAtomicMoveOrCopy(File file, File file2) throws IOException {
        Path path = file2.toPath();
        if (Files.isSymbolicLink(path)) {
            ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$4(file2, "Refusing to overwrite symlink target: ");
            return;
        }
        try {
            Files.move(file.toPath(), path, StandardCopyOption.REPLACE_EXISTING);
        } catch (AccessDeniedException unused) {
            Files.copy(file.toPath(), path, StandardCopyOption.REPLACE_EXISTING);
            Files.deleteIfExists(file.toPath());
        } catch (AtomicMoveNotSupportedException unused2) {
            Files.copy(file.toPath(), path, StandardCopyOption.REPLACE_EXISTING);
            Files.deleteIfExists(file.toPath());
        }
    }

    public static VivoRfPostbootResult fromJson(String str) {
        List list;
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString("deviceId");
        strOptString.getClass();
        String strOptString2 = jSONObject.optString("simOperatorNumeric");
        strOptString2.getClass();
        String strOptString3 = jSONObject.optString("voiceRegState");
        strOptString3.getClass();
        String strOptString4 = jSONObject.optString("dataRegState");
        strOptString4.getClass();
        List listFromJson$intList = fromJson$intList("activeLteBands", jSONObject);
        List listFromJson$intList2 = fromJson$intList("activeNrBands", jSONObject);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("disabledBandHits");
        if (jSONArrayOptJSONArray == null) {
            list = EmptyList.INSTANCE;
        } else {
            IntRange intRangeUntil = UnsignedKt.until(0, jSONArrayOptJSONArray.length());
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil));
            Iterator it = intRangeUntil.iterator();
            while (true) {
                IntProgressionIterator intProgressionIterator = (IntProgressionIterator) it;
                if (!intProgressionIterator.hasNext) {
                    break;
                }
                arrayList.add(jSONArrayOptJSONArray.getString(intProgressionIterator.nextInt()));
            }
            list = arrayList;
        }
        Boolean boolValueOf = null;
        Boolean boolValueOf2 = (!jSONObject.has("imsRegistered") || jSONObject.isNull("imsRegistered")) ? null : Boolean.valueOf(jSONObject.getBoolean("imsRegistered"));
        if (jSONObject.has("vopsSupported") && !jSONObject.isNull("vopsSupported")) {
            boolValueOf = Boolean.valueOf(jSONObject.getBoolean("vopsSupported"));
        }
        boolean zOptBoolean = jSONObject.optBoolean("vietnamobileDetected", false);
        boolean zOptBoolean2 = jSONObject.optBoolean("wifiUp", false);
        String strOptString5 = jSONObject.optString("inetIface");
        strOptString5.getClass();
        boolean zOptBoolean3 = jSONObject.optBoolean("inetValidated", false);
        int iOptInt = jSONObject.optInt("inetLossPct", -1);
        String strOptString6 = jSONObject.optString("imsIface");
        strOptString6.getClass();
        boolean zOptBoolean4 = jSONObject.optBoolean("imsValidated", false);
        int iOptInt2 = jSONObject.optInt("dsrsStallCount", 0);
        int iOptInt3 = jSONObject.optInt("rsrp", -999);
        int iOptInt4 = jSONObject.optInt("rxC0Rsrp", -999);
        int iOptInt5 = jSONObject.optInt("rxC1Rsrp", -999);
        int iOptInt6 = jSONObject.optInt("sinr10", -999);
        int iOptInt7 = jSONObject.optInt("targetPwr", -999);
        int iOptInt8 = jSONObject.optInt("maxFbrx", -1);
        String strOptString7 = jSONObject.optString("n1Dis");
        strOptString7.getClass();
        String strOptString8 = jSONObject.optString("mmfailE");
        strOptString8.getClass();
        String strOptString9 = jSONObject.optString("eratSim1");
        strOptString9.getClass();
        String strOptString10 = jSONObject.optString("eratSim2");
        strOptString10.getClass();
        int iOptInt9 = jSONObject.optInt("e5goptSim1", -1);
        int iOptInt10 = jSONObject.optInt("e5goptSim2", -1);
        String strOptString11 = jSONObject.optString("ciregSim1");
        strOptString11.getClass();
        String strOptString12 = jSONObject.optString("ciregSim2");
        strOptString12.getClass();
        return new VivoRfPostbootResult(strOptString, strOptString2, strOptString3, strOptString4, listFromJson$intList, listFromJson$intList2, list, boolValueOf2, boolValueOf, zOptBoolean, zOptBoolean2, strOptString5, zOptBoolean3, iOptInt, strOptString6, zOptBoolean4, iOptInt2, iOptInt3, iOptInt4, iOptInt5, iOptInt6, iOptInt7, iOptInt8, strOptString7, strOptString8, strOptString9, strOptString10, iOptInt9, iOptInt10, strOptString11, strOptString12);
    }

    public static final List fromJson$intList(String str, JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            return EmptyList.INSTANCE;
        }
        IntRange intRangeUntil = UnsignedKt.until(0, jSONArrayOptJSONArray.length());
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil));
        Iterator it = intRangeUntil.iterator();
        while (true) {
            IntProgressionIterator intProgressionIterator = (IntProgressionIterator) it;
            if (!intProgressionIterator.hasNext) {
                return arrayList;
            }
            arrayList.add(Integer.valueOf(jSONArrayOptJSONArray.getInt(intProgressionIterator.nextInt())));
        }
    }

    /* JADX INFO: renamed from: fromWire, reason: collision with other method in class */
    public static RfMode m669fromWire(String str) {
        String lowerCase;
        String string;
        Object obj = null;
        if (str == null || (string = StringsKt.trim(str).toString()) == null) {
            lowerCase = null;
        } else {
            lowerCase = string.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        }
        if (lowerCase == null) {
            lowerCase = "";
        }
        EnumEntriesList enumEntriesList = RfMode.$ENTRIES;
        enumEntriesList.getClass();
        ArrayIterator arrayIterator = new ArrayIterator(enumEntriesList);
        while (arrayIterator.hasNext()) {
            Object next = arrayIterator.next();
            if (((RfMode) next).wire.equals(lowerCase)) {
                obj = next;
                break;
            }
        }
        return (RfMode) obj;
    }

    public static CnCameraMode fromWireOrDefault$default(SimUpgrade simUpgrade, String str) {
        CnCameraMode cnCameraMode = CnCameraMode.Install;
        simUpgrade.getClass();
        CnCameraMode cnCameraModeFromWire = fromWire(str);
        return cnCameraModeFromWire == null ? cnCameraMode : cnCameraModeFromWire;
    }

    public static boolean hasLiveFullRootPin(File file) {
        File file2 = new File(file, "live-full-root.pin");
        Path path = file2.toPath();
        LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
        return !Files.notExists(path, linkOption) && Files.isRegularFile(file2.toPath(), linkOption);
    }

    public static boolean hasReceipt(RomProfile romProfile, File file) {
        Object objCreateFailure;
        file.getClass();
        try {
            String name = file.getName();
            name.getClass();
            if (!applies(name, romProfile.hash)) {
                return false;
            }
            if (!Intrinsics.areEqual(StringsKt.trim(text(file, "session.sha", 128)).toString(), "99f87205e467613cbeb829f214066e3d8e9b78d2a27fdffacda14da043828741") || !Intrinsics.areEqual(StringsKt.trim(text(file, "profile.sha", 128)).toString(), "e89de93ecb82a79559deac41a139a2efde1c27660492451925a82ba12329d07b") || !Intrinsics.areEqual(StringsKt.trim(text(file, "effective-contract.sha", 128)).toString(), romProfile.effectiveContractHash) || !Intrinsics.areEqual(StringsKt.trim(text(file, "source.slot", 128)).toString(), "a") || !Intrinsics.areEqual(StringsKt.trim(text(file, "data.policy", 128)).toString(), "keep")) {
                throw new IllegalStateException("Check failed.");
            }
            validateReceiptSummary(new JSONObject(text(file, "preservation.refresh.prepared.json", 16384)), romProfile, StringsKt.trim(text(file, "users.apk.sha", 128)).toString());
            objCreateFailure = Boolean.TRUE;
            Object obj = Boolean.FALSE;
            if (objCreateFailure instanceof Result.Failure) {
                objCreateFailure = obj;
            }
            return ((Boolean) objCreateFailure).booleanValue();
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
    }

    public static boolean isDeepGnssFlow(RomProfile romProfile) {
        romProfile.getClass();
        if (!romProfile.getVivoRfUpgrade()) {
            return false;
        }
        GeneratedVivoRfUpgradePolicy generatedVivoRfUpgradePolicy = (GeneratedVivoRfUpgradePolicy) GeneratedOemPolicy.VIVO_RF_UPGRADE_POLICIES.get(romProfile.deviceId);
        return Intrinsics.areEqual(generatedVivoRfUpgradePolicy != null ? generatedVivoRfUpgradePolicy.mode : null, "gnss_v2");
    }

    public static boolean isFinishedJob(File file) {
        if (ErrorCode$EnumUnboxingLocalUtility.m725m(file, "done")) {
            return true;
        }
        file.getClass();
        Regex regex = SessionLedger.HEX64;
        return SessionLedger.project(SessionLedger.scanDiskFacts(file), new LedgerQuery(null, null, 0, null, "", null, false, null, null, 4079)).engineCancelled;
    }

    public static boolean isFinishedReselectableJob(File file) {
        SimUpgrade simUpgrade = JobStore.Companion;
        return ErrorCode$EnumUnboxingLocalUtility.m725m(file, "done") || cancelled(file) || vivoSm31CleanRollback(file);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007f  */
    public static boolean isVivoArbConfirmed(RomProfile romProfile, File file) {
        Object objCreateFailure;
        file.getClass();
        romProfile.getClass();
        boolean z = true;
        if (!romProfile.getVivoRequiresArbConfirmation()) {
            return true;
        }
        File file2 = new File(file, "vivo_arb_confirmed.txt");
        Path path = file2.toPath();
        LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
        if (Files.notExists(path, linkOption)) {
            return false;
        }
        try {
            if (Files.isRegularFile(file2.toPath(), linkOption)) {
                long length = file2.length();
                if (1 <= length && length < 1025) {
                    JSONObject jSONObject = new JSONObject(FilesKt.readText(file2, Charsets.UTF_8));
                    if (jSONObject.optInt("schema") == 1 && Intrinsics.areEqual(jSONObject.optString("profileHash"), romProfile.hash)) {
                        int iOptInt = jSONObject.optInt("targetArb", -1);
                        Integer vivoTargetArb = romProfile.getVivoTargetArb();
                        if (vivoTargetArb == null) {
                            vivoTargetArb = -2;
                        }
                        if (iOptInt != vivoTargetArb.intValue()) {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    objCreateFailure = Boolean.valueOf(z);
                    Object obj = Boolean.FALSE;
                    if (objCreateFailure instanceof Result.Failure) {
                        objCreateFailure = obj;
                    }
                    return ((Boolean) objCreateFailure).booleanValue();
                }
            }
            throw new IllegalArgumentException("Failed requirement.");
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
    }

    public static boolean keepRefused(File file) {
        file.getClass();
        return Files.isRegularFile(new File(file, "keep.refused").toPath(), LinkOption.NOFOLLOW_LINKS);
    }

    public static void log(File file, String str, boolean z, JSONObject jSONObject) throws JSONException {
        Object objCreateFailure;
        file.getClass();
        str.getClass();
        JSONObject jSONObjectPut = new JSONObject().put("time", System.currentTimeMillis()).put("message", str).put("advanced", z);
        if (jSONObject != null) {
            jSONObjectPut.put("uiText", jSONObject);
        }
        byte[] bytes = (jSONObjectPut + "\n").getBytes(Charsets.UTF_8);
        bytes.getClass();
        Recomposer$$ExternalSyntheticLambda6 recomposer$$ExternalSyntheticLambda6 = new Recomposer$$ExternalSyntheticLambda6((byte) 25);
        recomposer$$ExternalSyntheticLambda6.f$0 = file;
        recomposer$$ExternalSyntheticLambda6.f$1 = bytes;
        VarHandle.storeStoreFence();
        try {
            Looper mainLooper = Looper.getMainLooper();
            objCreateFailure = Boolean.valueOf(mainLooper != null && Looper.myLooper() == mainLooper);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        Object obj = Boolean.FALSE;
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = obj;
        }
        if (!((Boolean) objCreateFailure).booleanValue()) {
            recomposer$$ExternalSyntheticLambda6.invoke();
            return;
        }
        ExecutorService executorService = JobStore.logWriter;
        ComponentDialog$$ExternalSyntheticLambda0 componentDialog$$ExternalSyntheticLambda0 = new ComponentDialog$$ExternalSyntheticLambda0((byte) 12);
        componentDialog$$ExternalSyntheticLambda0.f$0 = recomposer$$ExternalSyntheticLambda6;
        VarHandle.storeStoreFence();
        executorService.execute(componentDialog$$ExternalSyntheticLambda0);
    }

    public static /* synthetic */ void log$default(File file, String str) throws JSONException {
        log(file, str, true, null);
    }

    public static LinkedHashMap membership(Object obj, int i, ArrayList arrayList, boolean z) throws IllegalAccessException, ErrnoException, InvocationTargetException {
        Iterable list;
        int i2 = 0;
        List listPackages = packages(i, obj, false);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listPackages) {
            if (!Intrinsics.areEqual(((PackageInfo) obj2).packageName, BuildConfig.APPLICATION_ID)) {
                arrayList2.add(obj2);
            }
        }
        int iMapCapacity = MapsKt__MapsKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2));
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj3 = arrayList2.get(i3);
            i3++;
            PackageInfo packageInfo = (PackageInfo) obj3;
            String str = packageInfo.packageName;
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            if (applicationInfo == null) {
                Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
                return null;
            }
            linkedHashMap.put(str, Integer.valueOf(applicationInfo.uid));
        }
        int iMapCapacity2 = MapsKt__MapsKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList));
        if (iMapCapacity2 < 16) {
            iMapCapacity2 = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iMapCapacity2);
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj4 = arrayList.get(i4);
            i4++;
            PackageInfo packageInfo2 = (PackageInfo) obj4;
            String str2 = packageInfo2.packageName;
            ApplicationInfo applicationInfo2 = packageInfo2.applicationInfo;
            if (applicationInfo2 == null) {
                Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
                return null;
            }
            linkedHashMap2.put(str2, Integer.valueOf(applicationInfo2.uid));
        }
        List listListOf = z ? UnsignedKt.listOf((Object[]) new String[]{ObjectListKt$$ExternalSyntheticOutline0.m(i, "/data/user_de/"), ObjectListKt$$ExternalSyntheticOutline0.m(i, "/data/user/")}) : UnsignedKt.listOf("/data/user_de/" + i);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            File file = new File((String) it.next());
            StructStat structStatStat = stat(file);
            if (structStatStat == null && !z) {
                list = EmptyList.INSTANCE;
            } else {
                if (structStatStat == null) {
                    Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
                    return null;
                }
                if (!OsConstants.S_ISDIR(structStatStat.st_mode)) {
                    Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_DATA_TYPE");
                    return null;
                }
                String[] list2 = file.list();
                if (list2 == null) {
                    Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_DATA_UNREADABLE");
                    return null;
                }
                list = ArraysKt.toList(list2);
            }
            CollectionsKt__MutableCollectionsKt.addAll(list, arrayList3);
        }
        Set set = CollectionsKt.toSet(arrayList3);
        if (!linkedHashMap.isEmpty()) {
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                Integer num = (Integer) linkedHashMap2.get(entry.getKey());
                int iIntValue = ((Number) entry.getValue()).intValue();
                if (num == null || num.intValue() != iIntValue) {
                    Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_PACKAGE_LIST_CHANGED");
                    return null;
                }
            }
        }
        Set setKeySet = linkedHashMap2.keySet();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj5 : setKeySet) {
            String str3 = (String) obj5;
            if (linkedHashMap.containsKey(str3) || set.contains(str3)) {
                arrayList4.add(obj5);
            }
        }
        int iMapCapacity3 = MapsKt__MapsKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4));
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(iMapCapacity3 >= 16 ? iMapCapacity3 : 16);
        int size3 = arrayList4.size();
        while (i2 < size3) {
            Object obj6 = arrayList4.get(i2);
            i2++;
            linkedHashMap3.put(obj6, Boolean.valueOf(linkedHashMap.containsKey((String) obj6)));
        }
        return linkedHashMap3;
    }

    public static Object monitorFor(File file, String str) {
        ConcurrentHashMap concurrentHashMap = JobStore.lockMonitors;
        String strM = ObjectListKt$$ExternalSyntheticOutline0.m(str, ":", canonicalKey(file));
        RomArchive$$ExternalSyntheticLambda2 romArchive$$ExternalSyntheticLambda2 = new RomArchive$$ExternalSyntheticLambda2((byte) 7);
        ServiceClient$$ExternalSyntheticLambda5 serviceClient$$ExternalSyntheticLambda5 = new ServiceClient$$ExternalSyntheticLambda5((byte) 1);
        serviceClient$$ExternalSyntheticLambda5.f$0 = romArchive$$ExternalSyntheticLambda2;
        VarHandle.storeStoreFence();
        Object objComputeIfAbsent = concurrentHashMap.computeIfAbsent(strM, serviceClient$$ExternalSyntheticLambda5);
        objComputeIfAbsent.getClass();
        return objComputeIfAbsent;
    }

    public static boolean otaRestoreSettled(File file) {
        Object objCreateFailure;
        file.getClass();
        try {
            File file2 = new File(file, "ota-restore.json");
            if (Files.isRegularFile(file2.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                long length = file2.length();
                if (1 <= length && length < 4097) {
                    objCreateFailure = Boolean.valueOf(ArraysKt.toSet(new String[]{"RESTORED", "NOT_BLOCKED"}).contains(new JSONObject(FilesKt.readText(file2, Charsets.UTF_8)).optString("outcome")));
                    Object obj = Boolean.FALSE;
                    if (objCreateFailure instanceof Result.Failure) {
                        objCreateFailure = obj;
                    }
                    return ((Boolean) objCreateFailure).booleanValue();
                }
            }
            throw new IllegalStateException("Check failed.");
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
    }

    public static Set packageIdentities(int i, String str, boolean z) throws IllegalAccessException, ErrnoException, InvocationTargetException {
        Object objInvoke = Class.forName("android.app.AppGlobals").getMethod("getPackageManager", null).invoke(null, null);
        if (objInvoke == null) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_PM_UNAVAILABLE");
            return null;
        }
        List listPackages = packages(i, objInvoke, true);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listPackages) {
            if (!Intrinsics.areEqual(((PackageInfo) obj).packageName, BuildConfig.APPLICATION_ID)) {
                arrayList.add(obj);
            }
        }
        int i2 = 0;
        if (!str.equals("data_apps_user_v2")) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList));
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj2 = arrayList.get(i3);
                i3++;
                PackageInfo packageInfo = (PackageInfo) obj2;
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                if (applicationInfo == null) {
                    Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
                    return null;
                }
                arrayList2.add(packageIdentity(packageInfo, (applicationInfo.flags & 8388608) != 0));
            }
            return CollectionsKt.toSet(arrayList2);
        }
        if (!z) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_UNLOCK_REQUIRED");
            return null;
        }
        LinkedHashMap linkedHashMapMembership = membership(objInvoke, i, arrayList, true);
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList.size();
        while (i2 < size2) {
            Object obj3 = arrayList.get(i2);
            i2++;
            PackageInfo packageInfo2 = (PackageInfo) obj3;
            Boolean bool = (Boolean) linkedHashMapMembership.get(packageInfo2.packageName);
            String strPackageIdentity = bool != null ? packageIdentity(packageInfo2, bool.booleanValue()) : null;
            if (strPackageIdentity != null) {
                arrayList3.add(strPackageIdentity);
            }
        }
        return CollectionsKt.toSet(arrayList3);
    }

    public static String packageIdentity(PackageInfo packageInfo, boolean z) {
        ApplicationInfo applicationInfo = packageInfo.applicationInfo;
        if (applicationInfo == null) {
            Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
            return null;
        }
        String str = packageInfo.packageName;
        str.getClass();
        String string = new JSONArray((Collection) UnsignedKt.listOf(str, Integer.valueOf(applicationInfo.uid % 100000), Boolean.valueOf(z))).toString();
        string.getClass();
        byte[] bytes = string.getBytes(Charsets.UTF_8);
        bytes.getClass();
        return RomProfileKt.sha256(bytes);
    }

    public static List packages(int i, Object obj, boolean z) throws IllegalAccessException, InvocationTargetException {
        Object objInvoke = Class.forName("android.content.pm.IPackageManager").getMethod("getInstalledPackages", Long.TYPE, Integer.TYPE).invoke(obj, Long.valueOf((z ? 8192 : 0) | 512), Integer.valueOf(i));
        if (objInvoke == null) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_PACKAGES_UNREADABLE");
            return null;
        }
        Object objInvoke2 = objInvoke.getClass().getMethod("getList", null).invoke(objInvoke, null);
        List list = objInvoke2 instanceof List ? (List) objInvoke2 : null;
        if (list == null) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_PACKAGES_UNREADABLE");
            return null;
        }
        if (list.size() <= 4096) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((PackageInfo) it.next()).packageName);
            }
            if (CollectionsKt.distinct(arrayList).size() == list.size()) {
                return CollectionsKt.sortedWith(list, new RuntimeStore$profiles$$inlined$sortedBy$1((byte) 4));
            }
        }
        Util$$ExternalSyntheticLambda2.m$1("Check failed.");
        return null;
    }

    public static WorkerObservation parse(String str) {
        Object objCreateFailure;
        Object obj = null;
        String string = str != null ? StringsKt.trim(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (StringsKt__StringsJVMKt.startsWith(string, "{", false)) {
            try {
                objCreateFailure = new JSONObject(string).getString("state");
            } catch (Throwable th) {
                objCreateFailure = ResultKt.createFailure(th);
            }
            if (objCreateFailure instanceof Result.Failure) {
                objCreateFailure = null;
            }
            string = (String) objCreateFailure;
        }
        EnumEntriesList enumEntriesList = WorkerObservation.$ENTRIES;
        enumEntriesList.getClass();
        ArrayIterator arrayIterator = new ArrayIterator(enumEntriesList);
        while (arrayIterator.hasNext()) {
            Object next = arrayIterator.next();
            if (Intrinsics.areEqual(((WorkerObservation) next).name(), string)) {
                obj = next;
                break;
            }
        }
        WorkerObservation workerObservation = (WorkerObservation) obj;
        return workerObservation == null ? WorkerObservation.UNKNOWN : workerObservation;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0083  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a6  */
    public static KeepCompletion$PendingPrebootWork pendingPrebootWork(File file, RomProfile romProfile, boolean z) {
        boolean z2;
        Object objCreateFailure;
        boolean z3;
        Path pathM = ErrorCode$EnumUnboxingLocalUtility.m(file, "done");
        LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
        boolean z4 = false;
        if (!Files.isRegularFile(pathM, linkOption)) {
            return new KeepCompletion$PendingPrebootWork(false, false);
        }
        if (z || !romProfile.prebootDisplaySyncFor(true)) {
            z2 = false;
        } else {
            file.getClass();
            try {
                File file2 = new File(file, "keep-display-preboot.ok");
                if (Files.isRegularFile(file2.toPath(), linkOption)) {
                    long length = file2.length();
                    if (1 <= length && length < 4097) {
                        ArrayList lines$default = FilesKt.readLines$default(file2);
                        if (lines$default.size() >= 2) {
                            CharSequence charSequence = (CharSequence) lines$default.get(0);
                            Pattern patternCompile = Pattern.compile("[a-f0-9]{64}");
                            patternCompile.getClass();
                            charSequence.getClass();
                            if (patternCompile.matcher(charSequence).matches() && Intrinsics.areEqual(lines$default.get(1), romProfile.targetVersion)) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                        } else {
                            z3 = false;
                        }
                        objCreateFailure = Boolean.valueOf(z3);
                        Object obj = Boolean.FALSE;
                        if (objCreateFailure instanceof Result.Failure) {
                            objCreateFailure = obj;
                        }
                        if (((Boolean) objCreateFailure).booleanValue()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                    }
                }
                throw new IllegalStateException("Check failed.");
            } catch (Throwable th) {
                objCreateFailure = ResultKt.createFailure(th);
            }
        }
        if (romProfile.getOemEngine() && !z && ((romProfile.restoresOtaFor(true) || !romProfile.getProtectsConversionFromOta()) && !otaRestoreSettled(file))) {
            z4 = true;
        }
        return new KeepCompletion$PendingPrebootWork(z2, z4);
    }

    /* JADX WARN: Code duplicated, block: B:112:0x02bf A[Catch: all -> 0x05a1, LOOP:6: B:110:0x02b9->B:112:0x02bf, LOOP_END, TryCatch #0 {all -> 0x05a1, blocks: (B:3:0x0056, B:234:0x0596, B:7:0x0062, B:10:0x006c, B:11:0x006e, B:14:0x0078, B:18:0x009b, B:20:0x00a3, B:22:0x00a9, B:25:0x00cf, B:27:0x00d5, B:30:0x00dd, B:32:0x00e1, B:34:0x00eb, B:36:0x0103, B:38:0x0107, B:40:0x0111, B:42:0x011b, B:43:0x0123, B:45:0x0129, B:47:0x0139, B:63:0x0188, B:64:0x018d, B:49:0x013f, B:50:0x0143, B:52:0x0149, B:54:0x0159, B:56:0x0163, B:58:0x016d, B:60:0x0179, B:65:0x018e, B:66:0x0193, B:67:0x0194, B:68:0x0199, B:69:0x019a, B:70:0x019f, B:71:0x01a0, B:72:0x01a5, B:73:0x01a6, B:74:0x01b2, B:77:0x01ba, B:79:0x01d1, B:81:0x01e3, B:83:0x01e9, B:85:0x01ef, B:86:0x0207, B:88:0x020d, B:89:0x0223, B:92:0x0235, B:94:0x023f, B:95:0x024d, B:97:0x0253, B:98:0x026b, B:99:0x027b, B:101:0x0281, B:105:0x0299, B:107:0x02a1, B:109:0x02a9, B:110:0x02b9, B:112:0x02bf, B:113:0x02cd, B:114:0x02db, B:116:0x02e1, B:117:0x02ef, B:119:0x02f9, B:121:0x02ff, B:123:0x0305, B:125:0x0309, B:130:0x0319, B:132:0x0323, B:134:0x0335, B:136:0x033f, B:137:0x0346, B:138:0x034b, B:140:0x0350, B:142:0x0358, B:144:0x036a, B:146:0x0370, B:148:0x037e, B:150:0x0384, B:151:0x038b, B:152:0x0390, B:153:0x0391, B:154:0x0396, B:155:0x0397, B:158:0x039f, B:160:0x03a5, B:162:0x03b5, B:164:0x03c3, B:166:0x03cf, B:167:0x03e6, B:168:0x03eb, B:171:0x03f4, B:173:0x03f8, B:175:0x03fe, B:177:0x0402, B:179:0x040c, B:181:0x0410, B:183:0x0424, B:185:0x042e, B:186:0x0454, B:188:0x045a, B:189:0x0468, B:190:0x0492, B:192:0x0499, B:193:0x04a8, B:195:0x04b3, B:197:0x04c6, B:199:0x04ce, B:201:0x04d4, B:203:0x04e0, B:205:0x04f3, B:207:0x04fb, B:209:0x0512, B:210:0x0516, B:211:0x051b, B:212:0x051c, B:213:0x0521, B:214:0x0522, B:215:0x0529, B:216:0x052a, B:217:0x0531, B:218:0x0532, B:219:0x0537, B:220:0x0538, B:223:0x053e, B:224:0x0554, B:225:0x0559, B:226:0x055a, B:228:0x0568, B:229:0x0578, B:230:0x057f, B:232:0x0582, B:233:0x058a, B:235:0x059b, B:236:0x05a0), top: B:244:0x0056 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x02e1 A[Catch: all -> 0x05a1, LOOP:7: B:114:0x02db->B:116:0x02e1, LOOP_END, TryCatch #0 {all -> 0x05a1, blocks: (B:3:0x0056, B:234:0x0596, B:7:0x0062, B:10:0x006c, B:11:0x006e, B:14:0x0078, B:18:0x009b, B:20:0x00a3, B:22:0x00a9, B:25:0x00cf, B:27:0x00d5, B:30:0x00dd, B:32:0x00e1, B:34:0x00eb, B:36:0x0103, B:38:0x0107, B:40:0x0111, B:42:0x011b, B:43:0x0123, B:45:0x0129, B:47:0x0139, B:63:0x0188, B:64:0x018d, B:49:0x013f, B:50:0x0143, B:52:0x0149, B:54:0x0159, B:56:0x0163, B:58:0x016d, B:60:0x0179, B:65:0x018e, B:66:0x0193, B:67:0x0194, B:68:0x0199, B:69:0x019a, B:70:0x019f, B:71:0x01a0, B:72:0x01a5, B:73:0x01a6, B:74:0x01b2, B:77:0x01ba, B:79:0x01d1, B:81:0x01e3, B:83:0x01e9, B:85:0x01ef, B:86:0x0207, B:88:0x020d, B:89:0x0223, B:92:0x0235, B:94:0x023f, B:95:0x024d, B:97:0x0253, B:98:0x026b, B:99:0x027b, B:101:0x0281, B:105:0x0299, B:107:0x02a1, B:109:0x02a9, B:110:0x02b9, B:112:0x02bf, B:113:0x02cd, B:114:0x02db, B:116:0x02e1, B:117:0x02ef, B:119:0x02f9, B:121:0x02ff, B:123:0x0305, B:125:0x0309, B:130:0x0319, B:132:0x0323, B:134:0x0335, B:136:0x033f, B:137:0x0346, B:138:0x034b, B:140:0x0350, B:142:0x0358, B:144:0x036a, B:146:0x0370, B:148:0x037e, B:150:0x0384, B:151:0x038b, B:152:0x0390, B:153:0x0391, B:154:0x0396, B:155:0x0397, B:158:0x039f, B:160:0x03a5, B:162:0x03b5, B:164:0x03c3, B:166:0x03cf, B:167:0x03e6, B:168:0x03eb, B:171:0x03f4, B:173:0x03f8, B:175:0x03fe, B:177:0x0402, B:179:0x040c, B:181:0x0410, B:183:0x0424, B:185:0x042e, B:186:0x0454, B:188:0x045a, B:189:0x0468, B:190:0x0492, B:192:0x0499, B:193:0x04a8, B:195:0x04b3, B:197:0x04c6, B:199:0x04ce, B:201:0x04d4, B:203:0x04e0, B:205:0x04f3, B:207:0x04fb, B:209:0x0512, B:210:0x0516, B:211:0x051b, B:212:0x051c, B:213:0x0521, B:214:0x0522, B:215:0x0529, B:216:0x052a, B:217:0x0531, B:218:0x0532, B:219:0x0537, B:220:0x0538, B:223:0x053e, B:224:0x0554, B:225:0x0559, B:226:0x055a, B:228:0x0568, B:229:0x0578, B:230:0x057f, B:232:0x0582, B:233:0x058a, B:235:0x059b, B:236:0x05a0), top: B:244:0x0056 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x034c  */
    /* JADX WARN: Code duplicated, block: B:146:0x0370 A[Catch: all -> 0x05a1, TryCatch #0 {all -> 0x05a1, blocks: (B:3:0x0056, B:234:0x0596, B:7:0x0062, B:10:0x006c, B:11:0x006e, B:14:0x0078, B:18:0x009b, B:20:0x00a3, B:22:0x00a9, B:25:0x00cf, B:27:0x00d5, B:30:0x00dd, B:32:0x00e1, B:34:0x00eb, B:36:0x0103, B:38:0x0107, B:40:0x0111, B:42:0x011b, B:43:0x0123, B:45:0x0129, B:47:0x0139, B:63:0x0188, B:64:0x018d, B:49:0x013f, B:50:0x0143, B:52:0x0149, B:54:0x0159, B:56:0x0163, B:58:0x016d, B:60:0x0179, B:65:0x018e, B:66:0x0193, B:67:0x0194, B:68:0x0199, B:69:0x019a, B:70:0x019f, B:71:0x01a0, B:72:0x01a5, B:73:0x01a6, B:74:0x01b2, B:77:0x01ba, B:79:0x01d1, B:81:0x01e3, B:83:0x01e9, B:85:0x01ef, B:86:0x0207, B:88:0x020d, B:89:0x0223, B:92:0x0235, B:94:0x023f, B:95:0x024d, B:97:0x0253, B:98:0x026b, B:99:0x027b, B:101:0x0281, B:105:0x0299, B:107:0x02a1, B:109:0x02a9, B:110:0x02b9, B:112:0x02bf, B:113:0x02cd, B:114:0x02db, B:116:0x02e1, B:117:0x02ef, B:119:0x02f9, B:121:0x02ff, B:123:0x0305, B:125:0x0309, B:130:0x0319, B:132:0x0323, B:134:0x0335, B:136:0x033f, B:137:0x0346, B:138:0x034b, B:140:0x0350, B:142:0x0358, B:144:0x036a, B:146:0x0370, B:148:0x037e, B:150:0x0384, B:151:0x038b, B:152:0x0390, B:153:0x0391, B:154:0x0396, B:155:0x0397, B:158:0x039f, B:160:0x03a5, B:162:0x03b5, B:164:0x03c3, B:166:0x03cf, B:167:0x03e6, B:168:0x03eb, B:171:0x03f4, B:173:0x03f8, B:175:0x03fe, B:177:0x0402, B:179:0x040c, B:181:0x0410, B:183:0x0424, B:185:0x042e, B:186:0x0454, B:188:0x045a, B:189:0x0468, B:190:0x0492, B:192:0x0499, B:193:0x04a8, B:195:0x04b3, B:197:0x04c6, B:199:0x04ce, B:201:0x04d4, B:203:0x04e0, B:205:0x04f3, B:207:0x04fb, B:209:0x0512, B:210:0x0516, B:211:0x051b, B:212:0x051c, B:213:0x0521, B:214:0x0522, B:215:0x0529, B:216:0x052a, B:217:0x0531, B:218:0x0532, B:219:0x0537, B:220:0x0538, B:223:0x053e, B:224:0x0554, B:225:0x0559, B:226:0x055a, B:228:0x0568, B:229:0x0578, B:230:0x057f, B:232:0x0582, B:233:0x058a, B:235:0x059b, B:236:0x05a0), top: B:244:0x0056 }] */
    /* JADX WARN: Code duplicated, block: B:153:0x0391 A[Catch: all -> 0x05a1, TryCatch #0 {all -> 0x05a1, blocks: (B:3:0x0056, B:234:0x0596, B:7:0x0062, B:10:0x006c, B:11:0x006e, B:14:0x0078, B:18:0x009b, B:20:0x00a3, B:22:0x00a9, B:25:0x00cf, B:27:0x00d5, B:30:0x00dd, B:32:0x00e1, B:34:0x00eb, B:36:0x0103, B:38:0x0107, B:40:0x0111, B:42:0x011b, B:43:0x0123, B:45:0x0129, B:47:0x0139, B:63:0x0188, B:64:0x018d, B:49:0x013f, B:50:0x0143, B:52:0x0149, B:54:0x0159, B:56:0x0163, B:58:0x016d, B:60:0x0179, B:65:0x018e, B:66:0x0193, B:67:0x0194, B:68:0x0199, B:69:0x019a, B:70:0x019f, B:71:0x01a0, B:72:0x01a5, B:73:0x01a6, B:74:0x01b2, B:77:0x01ba, B:79:0x01d1, B:81:0x01e3, B:83:0x01e9, B:85:0x01ef, B:86:0x0207, B:88:0x020d, B:89:0x0223, B:92:0x0235, B:94:0x023f, B:95:0x024d, B:97:0x0253, B:98:0x026b, B:99:0x027b, B:101:0x0281, B:105:0x0299, B:107:0x02a1, B:109:0x02a9, B:110:0x02b9, B:112:0x02bf, B:113:0x02cd, B:114:0x02db, B:116:0x02e1, B:117:0x02ef, B:119:0x02f9, B:121:0x02ff, B:123:0x0305, B:125:0x0309, B:130:0x0319, B:132:0x0323, B:134:0x0335, B:136:0x033f, B:137:0x0346, B:138:0x034b, B:140:0x0350, B:142:0x0358, B:144:0x036a, B:146:0x0370, B:148:0x037e, B:150:0x0384, B:151:0x038b, B:152:0x0390, B:153:0x0391, B:154:0x0396, B:155:0x0397, B:158:0x039f, B:160:0x03a5, B:162:0x03b5, B:164:0x03c3, B:166:0x03cf, B:167:0x03e6, B:168:0x03eb, B:171:0x03f4, B:173:0x03f8, B:175:0x03fe, B:177:0x0402, B:179:0x040c, B:181:0x0410, B:183:0x0424, B:185:0x042e, B:186:0x0454, B:188:0x045a, B:189:0x0468, B:190:0x0492, B:192:0x0499, B:193:0x04a8, B:195:0x04b3, B:197:0x04c6, B:199:0x04ce, B:201:0x04d4, B:203:0x04e0, B:205:0x04f3, B:207:0x04fb, B:209:0x0512, B:210:0x0516, B:211:0x051b, B:212:0x051c, B:213:0x0521, B:214:0x0522, B:215:0x0529, B:216:0x052a, B:217:0x0531, B:218:0x0532, B:219:0x0537, B:220:0x0538, B:223:0x053e, B:224:0x0554, B:225:0x0559, B:226:0x055a, B:228:0x0568, B:229:0x0578, B:230:0x057f, B:232:0x0582, B:233:0x058a, B:235:0x059b, B:236:0x05a0), top: B:244:0x0056 }] */
    /* JADX WARN: Code duplicated, block: B:222:0x053c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:223:0x053e A[Catch: all -> 0x05a1, TryCatch #0 {all -> 0x05a1, blocks: (B:3:0x0056, B:234:0x0596, B:7:0x0062, B:10:0x006c, B:11:0x006e, B:14:0x0078, B:18:0x009b, B:20:0x00a3, B:22:0x00a9, B:25:0x00cf, B:27:0x00d5, B:30:0x00dd, B:32:0x00e1, B:34:0x00eb, B:36:0x0103, B:38:0x0107, B:40:0x0111, B:42:0x011b, B:43:0x0123, B:45:0x0129, B:47:0x0139, B:63:0x0188, B:64:0x018d, B:49:0x013f, B:50:0x0143, B:52:0x0149, B:54:0x0159, B:56:0x0163, B:58:0x016d, B:60:0x0179, B:65:0x018e, B:66:0x0193, B:67:0x0194, B:68:0x0199, B:69:0x019a, B:70:0x019f, B:71:0x01a0, B:72:0x01a5, B:73:0x01a6, B:74:0x01b2, B:77:0x01ba, B:79:0x01d1, B:81:0x01e3, B:83:0x01e9, B:85:0x01ef, B:86:0x0207, B:88:0x020d, B:89:0x0223, B:92:0x0235, B:94:0x023f, B:95:0x024d, B:97:0x0253, B:98:0x026b, B:99:0x027b, B:101:0x0281, B:105:0x0299, B:107:0x02a1, B:109:0x02a9, B:110:0x02b9, B:112:0x02bf, B:113:0x02cd, B:114:0x02db, B:116:0x02e1, B:117:0x02ef, B:119:0x02f9, B:121:0x02ff, B:123:0x0305, B:125:0x0309, B:130:0x0319, B:132:0x0323, B:134:0x0335, B:136:0x033f, B:137:0x0346, B:138:0x034b, B:140:0x0350, B:142:0x0358, B:144:0x036a, B:146:0x0370, B:148:0x037e, B:150:0x0384, B:151:0x038b, B:152:0x0390, B:153:0x0391, B:154:0x0396, B:155:0x0397, B:158:0x039f, B:160:0x03a5, B:162:0x03b5, B:164:0x03c3, B:166:0x03cf, B:167:0x03e6, B:168:0x03eb, B:171:0x03f4, B:173:0x03f8, B:175:0x03fe, B:177:0x0402, B:179:0x040c, B:181:0x0410, B:183:0x0424, B:185:0x042e, B:186:0x0454, B:188:0x045a, B:189:0x0468, B:190:0x0492, B:192:0x0499, B:193:0x04a8, B:195:0x04b3, B:197:0x04c6, B:199:0x04ce, B:201:0x04d4, B:203:0x04e0, B:205:0x04f3, B:207:0x04fb, B:209:0x0512, B:210:0x0516, B:211:0x051b, B:212:0x051c, B:213:0x0521, B:214:0x0522, B:215:0x0529, B:216:0x052a, B:217:0x0531, B:218:0x0532, B:219:0x0537, B:220:0x0538, B:223:0x053e, B:224:0x0554, B:225:0x0559, B:226:0x055a, B:228:0x0568, B:229:0x0578, B:230:0x057f, B:232:0x0582, B:233:0x058a, B:235:0x059b, B:236:0x05a0), top: B:244:0x0056 }] */
    /* JADX WARN: Code duplicated, block: B:224:0x0554 A[Catch: all -> 0x05a1, TryCatch #0 {all -> 0x05a1, blocks: (B:3:0x0056, B:234:0x0596, B:7:0x0062, B:10:0x006c, B:11:0x006e, B:14:0x0078, B:18:0x009b, B:20:0x00a3, B:22:0x00a9, B:25:0x00cf, B:27:0x00d5, B:30:0x00dd, B:32:0x00e1, B:34:0x00eb, B:36:0x0103, B:38:0x0107, B:40:0x0111, B:42:0x011b, B:43:0x0123, B:45:0x0129, B:47:0x0139, B:63:0x0188, B:64:0x018d, B:49:0x013f, B:50:0x0143, B:52:0x0149, B:54:0x0159, B:56:0x0163, B:58:0x016d, B:60:0x0179, B:65:0x018e, B:66:0x0193, B:67:0x0194, B:68:0x0199, B:69:0x019a, B:70:0x019f, B:71:0x01a0, B:72:0x01a5, B:73:0x01a6, B:74:0x01b2, B:77:0x01ba, B:79:0x01d1, B:81:0x01e3, B:83:0x01e9, B:85:0x01ef, B:86:0x0207, B:88:0x020d, B:89:0x0223, B:92:0x0235, B:94:0x023f, B:95:0x024d, B:97:0x0253, B:98:0x026b, B:99:0x027b, B:101:0x0281, B:105:0x0299, B:107:0x02a1, B:109:0x02a9, B:110:0x02b9, B:112:0x02bf, B:113:0x02cd, B:114:0x02db, B:116:0x02e1, B:117:0x02ef, B:119:0x02f9, B:121:0x02ff, B:123:0x0305, B:125:0x0309, B:130:0x0319, B:132:0x0323, B:134:0x0335, B:136:0x033f, B:137:0x0346, B:138:0x034b, B:140:0x0350, B:142:0x0358, B:144:0x036a, B:146:0x0370, B:148:0x037e, B:150:0x0384, B:151:0x038b, B:152:0x0390, B:153:0x0391, B:154:0x0396, B:155:0x0397, B:158:0x039f, B:160:0x03a5, B:162:0x03b5, B:164:0x03c3, B:166:0x03cf, B:167:0x03e6, B:168:0x03eb, B:171:0x03f4, B:173:0x03f8, B:175:0x03fe, B:177:0x0402, B:179:0x040c, B:181:0x0410, B:183:0x0424, B:185:0x042e, B:186:0x0454, B:188:0x045a, B:189:0x0468, B:190:0x0492, B:192:0x0499, B:193:0x04a8, B:195:0x04b3, B:197:0x04c6, B:199:0x04ce, B:201:0x04d4, B:203:0x04e0, B:205:0x04f3, B:207:0x04fb, B:209:0x0512, B:210:0x0516, B:211:0x051b, B:212:0x051c, B:213:0x0521, B:214:0x0522, B:215:0x0529, B:216:0x052a, B:217:0x0531, B:218:0x0532, B:219:0x0537, B:220:0x0538, B:223:0x053e, B:224:0x0554, B:225:0x0559, B:226:0x055a, B:228:0x0568, B:229:0x0578, B:230:0x057f, B:232:0x0582, B:233:0x058a, B:235:0x059b, B:236:0x05a0), top: B:244:0x0056 }] */
    /* JADX WARN: Code duplicated, block: B:228:0x0568 A[Catch: all -> 0x05a1, TryCatch #0 {all -> 0x05a1, blocks: (B:3:0x0056, B:234:0x0596, B:7:0x0062, B:10:0x006c, B:11:0x006e, B:14:0x0078, B:18:0x009b, B:20:0x00a3, B:22:0x00a9, B:25:0x00cf, B:27:0x00d5, B:30:0x00dd, B:32:0x00e1, B:34:0x00eb, B:36:0x0103, B:38:0x0107, B:40:0x0111, B:42:0x011b, B:43:0x0123, B:45:0x0129, B:47:0x0139, B:63:0x0188, B:64:0x018d, B:49:0x013f, B:50:0x0143, B:52:0x0149, B:54:0x0159, B:56:0x0163, B:58:0x016d, B:60:0x0179, B:65:0x018e, B:66:0x0193, B:67:0x0194, B:68:0x0199, B:69:0x019a, B:70:0x019f, B:71:0x01a0, B:72:0x01a5, B:73:0x01a6, B:74:0x01b2, B:77:0x01ba, B:79:0x01d1, B:81:0x01e3, B:83:0x01e9, B:85:0x01ef, B:86:0x0207, B:88:0x020d, B:89:0x0223, B:92:0x0235, B:94:0x023f, B:95:0x024d, B:97:0x0253, B:98:0x026b, B:99:0x027b, B:101:0x0281, B:105:0x0299, B:107:0x02a1, B:109:0x02a9, B:110:0x02b9, B:112:0x02bf, B:113:0x02cd, B:114:0x02db, B:116:0x02e1, B:117:0x02ef, B:119:0x02f9, B:121:0x02ff, B:123:0x0305, B:125:0x0309, B:130:0x0319, B:132:0x0323, B:134:0x0335, B:136:0x033f, B:137:0x0346, B:138:0x034b, B:140:0x0350, B:142:0x0358, B:144:0x036a, B:146:0x0370, B:148:0x037e, B:150:0x0384, B:151:0x038b, B:152:0x0390, B:153:0x0391, B:154:0x0396, B:155:0x0397, B:158:0x039f, B:160:0x03a5, B:162:0x03b5, B:164:0x03c3, B:166:0x03cf, B:167:0x03e6, B:168:0x03eb, B:171:0x03f4, B:173:0x03f8, B:175:0x03fe, B:177:0x0402, B:179:0x040c, B:181:0x0410, B:183:0x0424, B:185:0x042e, B:186:0x0454, B:188:0x045a, B:189:0x0468, B:190:0x0492, B:192:0x0499, B:193:0x04a8, B:195:0x04b3, B:197:0x04c6, B:199:0x04ce, B:201:0x04d4, B:203:0x04e0, B:205:0x04f3, B:207:0x04fb, B:209:0x0512, B:210:0x0516, B:211:0x051b, B:212:0x051c, B:213:0x0521, B:214:0x0522, B:215:0x0529, B:216:0x052a, B:217:0x0531, B:218:0x0532, B:219:0x0537, B:220:0x0538, B:223:0x053e, B:224:0x0554, B:225:0x0559, B:226:0x055a, B:228:0x0568, B:229:0x0578, B:230:0x057f, B:232:0x0582, B:233:0x058a, B:235:0x059b, B:236:0x05a0), top: B:244:0x0056 }] */
    /* JADX WARN: Code duplicated, block: B:229:0x0578 A[Catch: all -> 0x05a1, TryCatch #0 {all -> 0x05a1, blocks: (B:3:0x0056, B:234:0x0596, B:7:0x0062, B:10:0x006c, B:11:0x006e, B:14:0x0078, B:18:0x009b, B:20:0x00a3, B:22:0x00a9, B:25:0x00cf, B:27:0x00d5, B:30:0x00dd, B:32:0x00e1, B:34:0x00eb, B:36:0x0103, B:38:0x0107, B:40:0x0111, B:42:0x011b, B:43:0x0123, B:45:0x0129, B:47:0x0139, B:63:0x0188, B:64:0x018d, B:49:0x013f, B:50:0x0143, B:52:0x0149, B:54:0x0159, B:56:0x0163, B:58:0x016d, B:60:0x0179, B:65:0x018e, B:66:0x0193, B:67:0x0194, B:68:0x0199, B:69:0x019a, B:70:0x019f, B:71:0x01a0, B:72:0x01a5, B:73:0x01a6, B:74:0x01b2, B:77:0x01ba, B:79:0x01d1, B:81:0x01e3, B:83:0x01e9, B:85:0x01ef, B:86:0x0207, B:88:0x020d, B:89:0x0223, B:92:0x0235, B:94:0x023f, B:95:0x024d, B:97:0x0253, B:98:0x026b, B:99:0x027b, B:101:0x0281, B:105:0x0299, B:107:0x02a1, B:109:0x02a9, B:110:0x02b9, B:112:0x02bf, B:113:0x02cd, B:114:0x02db, B:116:0x02e1, B:117:0x02ef, B:119:0x02f9, B:121:0x02ff, B:123:0x0305, B:125:0x0309, B:130:0x0319, B:132:0x0323, B:134:0x0335, B:136:0x033f, B:137:0x0346, B:138:0x034b, B:140:0x0350, B:142:0x0358, B:144:0x036a, B:146:0x0370, B:148:0x037e, B:150:0x0384, B:151:0x038b, B:152:0x0390, B:153:0x0391, B:154:0x0396, B:155:0x0397, B:158:0x039f, B:160:0x03a5, B:162:0x03b5, B:164:0x03c3, B:166:0x03cf, B:167:0x03e6, B:168:0x03eb, B:171:0x03f4, B:173:0x03f8, B:175:0x03fe, B:177:0x0402, B:179:0x040c, B:181:0x0410, B:183:0x0424, B:185:0x042e, B:186:0x0454, B:188:0x045a, B:189:0x0468, B:190:0x0492, B:192:0x0499, B:193:0x04a8, B:195:0x04b3, B:197:0x04c6, B:199:0x04ce, B:201:0x04d4, B:203:0x04e0, B:205:0x04f3, B:207:0x04fb, B:209:0x0512, B:210:0x0516, B:211:0x051b, B:212:0x051c, B:213:0x0521, B:214:0x0522, B:215:0x0529, B:216:0x052a, B:217:0x0531, B:218:0x0532, B:219:0x0537, B:220:0x0538, B:223:0x053e, B:224:0x0554, B:225:0x0559, B:226:0x055a, B:228:0x0568, B:229:0x0578, B:230:0x057f, B:232:0x0582, B:233:0x058a, B:235:0x059b, B:236:0x05a0), top: B:244:0x0056 }] */
    public static boolean preloadOnlyChange(RomProfile romProfile, RomProfile romProfile2) {
        Object objCreateFailure;
        String str;
        String str2;
        String str3;
        String str4;
        JSONObject jSONObject;
        romProfile.getClass();
        JSONObject jSONObject2 = romProfile.cloneUserPolicy;
        String str5 = romProfile.rootHash;
        String str6 = romProfile.hash;
        String str7 = romProfile.id;
        romProfile2.getClass();
        String str8 = romProfile2.systemSpacePolicy;
        String str9 = romProfile2.rootHash;
        String str10 = romProfile2.effectiveContract;
        RuntimePackage runtimePackage = romProfile2.runtime;
        String str11 = romProfile2.hash;
        try {
            boolean zAreEqual = true;
            if (!currentCn105BeforeOrder(romProfile, romProfile2)) {
                Set set = runtimePackage != null ? runtimePackage.repairs : null;
                if (set == null) {
                    set = EmptySet.INSTANCE;
                }
                boolean zContains = set.contains(str6);
                if (zContains || ArraysKt.toSet(new String[]{"v2_x10pm_cn114_global106", "v2_x8_glo16_cn500", "v2_x9u_cn16_global602", "v2_x9u_glo16_sim_sms", "v2_cn16_global170102_cnmcf_guard", "v2_glo500_global170102_cnmcf_guard", "v2_glo600_global170102_cnmcf_guard", "v2_glo17_cn170102_restore"}).contains(str7)) {
                    if (Intrinsics.areEqual(str7, romProfile2.id) && !Intrinsics.areEqual(str6, str11)) {
                        byte[] bArr = romProfile.raw;
                        Charset charset = Charsets.UTF_8;
                        JSONObject jSONObject3 = new JSONObject(new String(bArr, charset));
                        JSONObject jSONObject4 = new JSONObject(new String(romProfile2.raw, charset));
                        String str12 = "Required value was null.";
                        if (zContains && romProfile.getPublicOem() && romProfile2.getPublicOem()) {
                            if (runtimePackage == null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            if (!runtimePackage.enabled || runtimePackage.getEnginePackages().isEmpty()) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            Set set2 = OemProfilePolicy.fields;
                            if (!Trace.encode(OemProfilePolicy.base(jSONObject3)).equals(Trace.encode(OemProfilePolicy.base(jSONObject4)))) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            RuntimePackage runtimePackage2 = romProfile.runtime;
                            if (runtimePackage2 != null) {
                                if (!Intrinsics.areEqual(runtimePackage2.channel, runtimePackage.channel) || runtimePackage2.getEnginePackages().isEmpty()) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                for (EnginePackage enginePackage : runtimePackage2.getEnginePackages()) {
                                    JSONObject payloadFileSpec$app = enginePackage.getPayloadFileSpec$app();
                                    List enginePackages = runtimePackage.getEnginePackages();
                                    if (enginePackages == null || !enginePackages.isEmpty()) {
                                        Iterator it = enginePackages.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                EnginePackage enginePackage2 = (EnginePackage) it.next();
                                                JSONObject payloadFileSpec$app2 = enginePackage2.getPayloadFileSpec$app();
                                                if (!enginePackage2.compatibleRepairFor$app(enginePackage) || !Intrinsics.areEqual(enginePackage2.deliveryFormat, enginePackage.deliveryFormat) || !Intrinsics.areEqual(enginePackage2.archive, enginePackage.archive) || payloadFileSpec$app2.getLong("bytes") != payloadFileSpec$app.getLong("bytes") || !Intrinsics.areEqual(payloadFileSpec$app2.getString("sha256"), payloadFileSpec$app.getString("sha256"))) {
                                                }
                                            }
                                        }
                                    }
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                            }
                        } else {
                            for (String str13 : UnsignedKt.listOf((Object[]) new String[]{"rootSha256", "rootAsset", "rootLabel", "rootKind"})) {
                                jSONObject3.put(str13, jSONObject4.get(str13));
                                if (jSONObject4.getJSONObject("source").has(str13)) {
                                    jSONObject3.getJSONObject("source").put(str13, jSONObject4.getJSONObject("source").get(str13));
                                }
                            }
                            if (zContains && romProfile.getKeepLab() && romProfile2.getKeepLab()) {
                                JSONObject jSONObject5 = new JSONObject(romProfile.effectiveContract);
                                JSONObject jSONObject6 = new JSONObject(str10);
                                for (String str14 : UnsignedKt.listOf((Object[]) new String[]{"rootSha256", "rootAsset", "rootLabel", "rootKind"})) {
                                    jSONObject5.getJSONObject("source").put(str14, jSONObject6.getJSONObject("source").get(str14));
                                }
                                if (Intrinsics.areEqual(str6, "7e1eaadc2fb68fcaae33fad6e791b190b8cdefad7b52945acace4bbf23badb93")) {
                                    str = str11;
                                    if (Intrinsics.areEqual(str, "1e8b071f3b3f59ad6023126c914672de5109978d176711e0312b228d5bdc8874")) {
                                        for (String str15 : UnsignedKt.listOf((Object[]) new String[]{"familyProofSha256", "identityLoaders", "sourceFirmware", "targetFirmware"})) {
                                            String str16 = str10;
                                            jSONObject3.put(str15, jSONObject4.get(str15));
                                            str12 = str12;
                                            str10 = str16;
                                        }
                                        str12 = str12;
                                        str2 = str10;
                                        for (String str17 : UnsignedKt.listOf((Object[]) new String[]{"qualificationSha256", "identityLoaders", "sourceFirmware", "targetFirmware"})) {
                                            jSONObject5.put(str17, jSONObject6.get(str17));
                                        }
                                    }
                                    if (Intrinsics.areEqual(str6, "e8e863c61b493c048905efbf6e82026742ad0c6bcf8da6e7af8b17165d4dcfdc") && Intrinsics.areEqual(str, "e06810ed9b7c00b13d2d755a5a9b08053829f3b4855c17b3f89380833d75262e")) {
                                        for (String str18 : UnsignedKt.listOf((Object[]) new String[]{"familyProofSha256", "identityLoaders", "factoryAttestation", "packageRetentionPolicy"})) {
                                            jSONObject3.put(str18, jSONObject4.get(str18));
                                        }
                                        for (String str19 : UnsignedKt.listOf((Object[]) new String[]{"qualificationSha256", "identityLoaders", "identity", "packageRetentionPolicy"})) {
                                            jSONObject5.put(str19, jSONObject6.get(str19));
                                        }
                                    }
                                    if (!Intrinsics.areEqual(str7, "v2_n6_cn17_109_glo17_101_keep") && romProfile.getN6PublicTrial() && romProfile2.getN6PublicTrial()) {
                                        if (romProfile.manualRoot) {
                                            str4 = str5;
                                        } else {
                                            str4 = str5;
                                            if (!Intrinsics.areEqual(str4, "4d43e8ab421b92eb9e4614cdfe92369291f10ccbbf99b2d0f0edde90bf429074")) {
                                                str3 = str9;
                                            }
                                        }
                                        str3 = str9;
                                        if (Intrinsics.areEqual(str3, "eebcfa7c5997c5c929434ef2d7eabf92a0a240f6be26bef6248360bbf904ffd3")) {
                                            String string = jSONObject4.getString("familyProofSha256");
                                            if (!Intrinsics.areEqual(jSONObject5.getString("qualificationSha256"), jSONObject3.getString("familyProofSha256")) || !Intrinsics.areEqual(jSONObject6.getString("qualificationSha256"), string)) {
                                                throw new IllegalArgumentException("Failed requirement.");
                                            }
                                            jSONObject3.put("familyProofSha256", string);
                                            jSONObject5.put("qualificationSha256", string);
                                        }
                                    } else {
                                        str3 = str9;
                                        str4 = str5;
                                    }
                                    if (Intrinsics.areEqual(str7, "v2_x9_glo17_100_full_keep") && Intrinsics.areEqual(jSONObject4.getJSONObject("sourceFirmware").optString("nvPolicy"), "any_binary_byte")) {
                                        if (Intrinsics.areEqual(str4, str3)) {
                                            throw new IllegalArgumentException("Failed requirement.");
                                        }
                                        jSONObject = jSONObject3.getJSONObject("sourceFirmware");
                                        JSONObject jSONObject7 = jSONObject5.getJSONObject("sourceFirmware");
                                        if (!jSONObject.has("nvPolicy") || jSONObject7.has("nvPolicy")) {
                                            throw new IllegalArgumentException("Failed requirement.");
                                        }
                                        jSONObject.put("nvPolicy", "any_binary_byte");
                                        jSONObject7.put("nvPolicy", "any_binary_byte");
                                    }
                                    if (romProfile.getApprovalOnlyKeep() && romProfile2.getQrKeep() && ArraysKt.toSet(new String[]{"v2_x9pro_glo17_102_full_keep", "v2_x9pro_cn17_105_glo17_102_keep"}).contains(str7)) {
                                        if (Intrinsics.areEqual(jSONObject5.getString("admission"), "approval_only") || !Intrinsics.areEqual(jSONObject6.getString("admission"), "payment_or_approval")) {
                                            throw new IllegalArgumentException("Failed requirement.");
                                        }
                                        jSONObject5.put("admission", "payment_or_approval");
                                        jSONObject3.put("keepDataRelease", jSONObject4.getString("keepDataRelease")).put("displayTitle", jSONObject4.getString("displayTitle"));
                                    }
                                    if (str8 != null && romProfile.systemSpacePolicy == null) {
                                        if (Intrinsics.areEqual(str7, "v2_x9pro_glo17_102_full_keep") || romProfile.dormantSecondaryTrial != null || !Intrinsics.areEqual(str8, "oplus_system_space_same_build_v1")) {
                                            throw new IllegalArgumentException("Failed requirement.");
                                        }
                                        if (jSONObject2 == null) {
                                            throw new IllegalStateException(str12);
                                        }
                                        JSONObject jSONObject8 = new JSONObject(jSONObject2.toString());
                                        jSONObject8.put("initializedSystemSpace", "oplus_system_space_same_build_v1");
                                        String strCanonical = ArtPolicy.canonical(jSONObject8);
                                        JSONObject jSONObject9 = romProfile2.cloneUserPolicy;
                                        if (jSONObject9 == null) {
                                            throw new IllegalStateException(str12);
                                        }
                                        if (!Intrinsics.areEqual(strCanonical, ArtPolicy.canonical(jSONObject9))) {
                                            throw new IllegalArgumentException("Failed requirement.");
                                        }
                                        jSONObject3.put("keepUserPolicy", jSONObject4.getJSONObject("keepUserPolicy"));
                                        jSONObject5.put("userPolicy", jSONObject6.getJSONObject("userPolicy")).put("supportedUsers", jSONObject6.getJSONArray("supportedUsers"));
                                        for (String str20 : UnsignedKt.listOf((Object[]) new String[]{"systemSpaceFirmwarePolicy", "systemSpaceEvidenceSha256"})) {
                                            jSONObject5.put(str20, jSONObject6.getString(str20));
                                        }
                                        List listListOf = UnsignedKt.listOf((Object[]) new String[]{"start_system_space", "unlock_system_space", "register_probe_in_system_space"});
                                        JSONArray jSONArray = jSONObject6.getJSONArray("forbiddenOperations");
                                        int i = 0;
                                        IntRange intRangeUntil = UnsignedKt.until(0, jSONArray.length());
                                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil));
                                        Iterator it2 = intRangeUntil.iterator();
                                        while (((IntProgressionIterator) it2).hasNext) {
                                            arrayList.add(jSONArray.getString(((IntProgressionIterator) it2).nextInt()));
                                        }
                                        ArrayList arrayList2 = new ArrayList();
                                        int size = arrayList.size();
                                        while (i < size) {
                                            int i2 = size;
                                            Object obj = arrayList.get(i);
                                            int i3 = i + 1;
                                            if (listListOf.contains((String) obj)) {
                                                arrayList2.add(obj);
                                            }
                                            size = i2;
                                            i = i3;
                                        }
                                        if (arrayList2.equals(listListOf)) {
                                            ArrayList arrayList3 = new ArrayList();
                                            int size2 = arrayList.size();
                                            int i4 = 0;
                                            while (i4 < size2) {
                                                int i5 = size2;
                                                Object obj2 = arrayList.get(i4);
                                                i4++;
                                                ArrayList arrayList4 = arrayList;
                                                if (!listListOf.contains((String) obj2)) {
                                                    arrayList3.add(obj2);
                                                }
                                                size2 = i5;
                                                arrayList = arrayList4;
                                            }
                                            if (Intrinsics.areEqual(new JSONArray((Collection) arrayList3).toString(), jSONObject5.getJSONArray("forbiddenOperations").toString())) {
                                                jSONObject5.put("forbiddenOperations", jSONArray);
                                            }
                                        }
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                    if (romProfile2.dormantSecondaryTrial != null) {
                                        if (jSONObject2 != null) {
                                            throw new IllegalArgumentException("Failed requirement.");
                                        }
                                        jSONObject3.put("keepUserPolicy", jSONObject4.getJSONObject("keepUserPolicy"));
                                        jSONObject5.put("userPolicy", jSONObject6.getJSONObject("userPolicy"));
                                        jSONObject5.put("supportedUsers", jSONObject6.getJSONArray("supportedUsers"));
                                    }
                                    if (Intrinsics.areEqual(ArtPolicy.canonical(jSONObject5), ArtPolicy.canonical(jSONObject6))) {
                                        throw new IllegalArgumentException("Preload repair changed the execution contract");
                                    }
                                    jSONObject3.put("effectiveContract", str2).put("effectiveContractSha256", romProfile2.effectiveContractHash);
                                } else {
                                    str = str11;
                                }
                                str2 = str10;
                                if (Intrinsics.areEqual(str6, "e8e863c61b493c048905efbf6e82026742ad0c6bcf8da6e7af8b17165d4dcfdc")) {
                                    while (r2.hasNext()) {
                                        jSONObject3.put(str18, jSONObject4.get(str18));
                                    }
                                    while (r2.hasNext()) {
                                        jSONObject5.put(str19, jSONObject6.get(str19));
                                    }
                                }
                                if (!Intrinsics.areEqual(str7, "v2_n6_cn17_109_glo17_101_keep")) {
                                    str3 = str9;
                                    str4 = str5;
                                } else {
                                    str3 = str9;
                                    str4 = str5;
                                }
                                if (Intrinsics.areEqual(str7, "v2_x9_glo17_100_full_keep")) {
                                    if (Intrinsics.areEqual(str4, str3)) {
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                    jSONObject = jSONObject3.getJSONObject("sourceFirmware");
                                    JSONObject jSONObject10 = jSONObject5.getJSONObject("sourceFirmware");
                                    if (jSONObject.has("nvPolicy")) {
                                    }
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                if (romProfile.getApprovalOnlyKeep()) {
                                    if (Intrinsics.areEqual(jSONObject5.getString("admission"), "approval_only")) {
                                    }
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                if (str8 != null) {
                                    if (Intrinsics.areEqual(str7, "v2_x9pro_glo17_102_full_keep")) {
                                    }
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                if (romProfile2.dormantSecondaryTrial != null) {
                                    if (jSONObject2 != null) {
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                    jSONObject3.put("keepUserPolicy", jSONObject4.getJSONObject("keepUserPolicy"));
                                    jSONObject5.put("userPolicy", jSONObject6.getJSONObject("userPolicy"));
                                    jSONObject5.put("supportedUsers", jSONObject6.getJSONArray("supportedUsers"));
                                }
                                if (Intrinsics.areEqual(ArtPolicy.canonical(jSONObject5), ArtPolicy.canonical(jSONObject6))) {
                                    throw new IllegalArgumentException("Preload repair changed the execution contract");
                                }
                                jSONObject3.put("effectiveContract", str2).put("effectiveContractSha256", romProfile2.effectiveContractHash);
                            }
                            if (zContains) {
                                jSONObject3.remove("runtimeRevision");
                                jSONObject4.remove("runtimeRevision");
                            }
                            zAreEqual = Intrinsics.areEqual(ArtPolicy.canonical(jSONObject3), ArtPolicy.canonical(jSONObject4));
                        }
                    }
                }
                throw new IllegalArgumentException("Failed requirement.");
            }
            objCreateFailure = Boolean.valueOf(zAreEqual);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        Object obj3 = Boolean.FALSE;
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = obj3;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }

    public static CnCameraMode readCnCameraMode(File file) {
        String jsonModeRaw = readJsonModeRaw(file, ReversibleFlowSession.CN_CAMERA_LOCK_SPEC);
        if (jsonModeRaw == null) {
            return CnCameraMode.Install;
        }
        return ArraysKt.toSet(new String[]{"install", "rollback"}).contains(jsonModeRaw) ? fromWireOrDefault$default(CnCameraMode.Companion, jsonModeRaw) : CnCameraMode.Install;
    }

    public static String readJsonModeRaw(File file, ReversibleFlowSession$Companion$WireLockSpec reversibleFlowSession$Companion$WireLockSpec) {
        Object objCreateFailure;
        if (file != null) {
            File file2 = new File(file, reversibleFlowSession$Companion$WireLockSpec.fileName);
            Path path = file2.toPath();
            LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
            if (!Files.notExists(path, linkOption)) {
                try {
                    if (Files.isRegularFile(file2.toPath(), linkOption)) {
                        long j = reversibleFlowSession$Companion$WireLockSpec.maxBytes;
                        long length = file2.length();
                        if (1 <= length && length <= j) {
                            String strOptString = new JSONObject(FilesKt.readText(file2, Charsets.UTF_8)).optString("mode", "");
                            strOptString.getClass();
                            objCreateFailure = StringsKt.trim(strOptString).toString();
                            return (String) (objCreateFailure instanceof Result.Failure ? null : objCreateFailure);
                        }
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                } catch (Throwable th) {
                    objCreateFailure = ResultKt.createFailure(th);
                }
            }
        }
        return null;
    }

    public static PersistedVivoRfAiSummary readPersistedRfAiSummary(File file) {
        JSONObject boundedJson;
        int iOptInt;
        if (file == null) {
            return null;
        }
        String rfCommittedRawMode = readRfCommittedRawMode(file);
        SimUpgrade simUpgrade = RfMode.Companion;
        if (Intrinsics.areEqual(rfCommittedRawMode, "revert") || (boundedJson = TuplesKt.readBoundedJson(file, "vivo-rf-ai-summary.json", 65536)) == null || boundedJson.optInt("schema", 1) != 1) {
            return null;
        }
        ListBuilder listBuilderCreateListBuilder = UnsignedKt.createListBuilder();
        JSONArray jSONArrayOptJSONArray = boundedJson.optJSONArray("vivoRfUnprovisionedVolteSims");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && 1 <= (iOptInt = jSONObjectOptJSONObject.optInt("slot", 0)) && iOptInt < 3) {
                    String strM = ErrorCode$EnumUnboxingLocalUtility.m("plmn", jSONObjectOptJSONObject);
                    String strM2 = ErrorCode$EnumUnboxingLocalUtility.m("carrier", jSONObjectOptJSONObject);
                    if (strM2.length() != 0 || strM.length() != 0) {
                        if (strM2.length() == 0) {
                            strM2 = ObjectListKt$$ExternalSyntheticOutline0.m(iOptInt, "SIM ");
                        }
                        listBuilderCreateListBuilder.add(new VivoRfUnprovisionedVolteSim(iOptInt, strM, strM2, ErrorCode$EnumUnboxingLocalUtility.m("smsNumber", jSONObjectOptJSONObject), ErrorCode$EnumUnboxingLocalUtility.m("smsBody", jSONObjectOptJSONObject)));
                    }
                }
            }
        }
        ListBuilder listBuilderBuild = UnsignedKt.build(listBuilderCreateListBuilder);
        ListBuilder listBuilderCreateListBuilder2 = UnsignedKt.createListBuilder();
        JSONArray jSONArrayOptJSONArray2 = boundedJson.optJSONArray("vivoRfChatMessages");
        if (jSONArrayOptJSONArray2 != null) {
            int length2 = jSONArrayOptJSONArray2.length();
            for (int i2 = 0; i2 < length2; i2++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i2);
                if (jSONObjectOptJSONObject2 != null) {
                    String strM3 = ErrorCode$EnumUnboxingLocalUtility.m("role", jSONObjectOptJSONObject2);
                    String strM4 = ErrorCode$EnumUnboxingLocalUtility.m("textVi", jSONObjectOptJSONObject2);
                    if (strM3.length() != 0 && strM4.length() != 0) {
                        int iOptInt2 = jSONObjectOptJSONObject2.optInt("round", 1);
                        if (iOptInt2 < 1) {
                            iOptInt2 = 1;
                        }
                        listBuilderCreateListBuilder2.add(new VivoRfChatBubble(strM3, iOptInt2, strM4));
                    }
                }
            }
        }
        ListBuilder listBuilderBuild2 = UnsignedKt.build(listBuilderCreateListBuilder2);
        String strM5 = ErrorCode$EnumUnboxingLocalUtility.m("diagId", boundedJson);
        String strM6 = ErrorCode$EnumUnboxingLocalUtility.m("status", boundedJson);
        int iOptInt3 = boundedJson.optInt("round", 1);
        int i3 = iOptInt3 < 1 ? 1 : iOptInt3;
        String strOptString = boundedJson.optString("vivoRfAiDiagSummary");
        if (StringsKt.isBlank(strOptString)) {
            strOptString = boundedJson.optString("summary");
        }
        String strM7 = ErrorCode$EnumUnboxingLocalUtility.m(strOptString, strOptString);
        String strOptString2 = boundedJson.optString("vivoRfAiDiagRootCause");
        if (StringsKt.isBlank(strOptString2)) {
            strOptString2 = boundedJson.optString("category");
        }
        String strM8 = ErrorCode$EnumUnboxingLocalUtility.m(strOptString2, strOptString2);
        boolean zOptBoolean = boundedJson.optBoolean("vivoRfEscalationRecommended", false);
        boolean zOptBoolean2 = boundedJson.optBoolean("noRebootRequired", false);
        boolean zOptBoolean3 = boundedJson.optBoolean("canFollowUp", false);
        int iOptInt4 = boundedJson.optInt("followUpRemaining", 0);
        int i4 = iOptInt4 < 0 ? 0 : iOptInt4;
        boolean zOptBoolean4 = boundedJson.optBoolean("rfTelemetryDegraded", false);
        String lowerCase = ErrorCode$EnumUnboxingLocalUtility.m("recipeCalPlan", boundedJson).toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return new PersistedVivoRfAiSummary(strM5, strM6, i3, strM7, strM8, listBuilderBuild, zOptBoolean, listBuilderBuild2, zOptBoolean2, zOptBoolean3, i4, zOptBoolean4, lowerCase);
    }

    public static UeCatalog.KernelRoot readPinnedRoot(File file) {
        Object objCreateFailure;
        file.getClass();
        File file2 = new File(file, "root.pin.json");
        Path path = file2.toPath();
        LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
        if (Files.notExists(path, linkOption)) {
            return null;
        }
        try {
            if (Files.isRegularFile(file2.toPath(), linkOption)) {
                long length = file2.length();
                if (1 <= length && length < 16385) {
                    objCreateFailure = TuplesKt.fromJson(new JSONObject(FilesKt.readText(file2, Charsets.UTF_8)));
                    return (UeCatalog.KernelRoot) (objCreateFailure instanceof Result.Failure ? null : objCreateFailure);
                }
            }
            throw new IllegalArgumentException("Failed requirement.");
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
    }

    public static String readRfCommittedRawMode(File file) {
        Object objCreateFailure;
        if (file != null) {
            Iterator it = UnsignedKt.listOf((Object[]) new String[]{"vivo.rf_upgrade.ok", "vivo.rf_upgrade.finalized.json"}).iterator();
            while (it.hasNext()) {
                File file2 = new File(file, (String) it.next());
                if (Files.isRegularFile(file2.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                    long length = file2.length();
                    if (1 <= length && length < 8193) {
                        try {
                            objCreateFailure = new JSONObject(FilesKt.readText(file2, Charsets.UTF_8));
                        } catch (Throwable th) {
                            objCreateFailure = ResultKt.createFailure(th);
                        }
                        if (objCreateFailure instanceof Result.Failure) {
                            objCreateFailure = null;
                        }
                        JSONObject jSONObject = (JSONObject) objCreateFailure;
                        if (jSONObject == null) {
                            continue;
                        } else {
                            String strM = ErrorCode$EnumUnboxingLocalUtility.m("verdict", jSONObject);
                            Locale locale = Locale.ROOT;
                            String lowerCase = strM.toLowerCase(locale);
                            lowerCase.getClass();
                            String strOptString = jSONObject.optString("mode");
                            strOptString.getClass();
                            String lowerCase2 = StringsKt.trim(strOptString).toString().toLowerCase(locale);
                            lowerCase2.getClass();
                            if (lowerCase2.equals("revert") || lowerCase.equals("reverted")) {
                                return "revert";
                            }
                            if (lowerCase2.length() > 0) {
                                return lowerCase2;
                            }
                            if (lowerCase.equals("restored")) {
                                return "restore";
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public static String readTargetOem(File file) {
        Object objCreateFailure;
        if (file != null) {
            File file2 = new File(file, "vivo_target_oem.txt");
            Path path = file2.toPath();
            LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
            if (!Files.notExists(path, linkOption)) {
                try {
                    if (Files.isRegularFile(file2.toPath(), linkOption)) {
                        long j = ReversibleFlowSession.TARGET_OEM_LOCK_SPEC.maxBytes;
                        long length = file2.length();
                        if (1 <= length && length <= j) {
                            String string = StringsKt.trim(FilesKt.readText(file2, Charsets.UTF_8)).toString();
                            Map map = VivoMarketSelection.LABELS;
                            if (!VivoMarketSelection.isValidTargetOem(string, null, null)) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            objCreateFailure = string;
                            return (String) (objCreateFailure instanceof Result.Failure ? null : objCreateFailure);
                        }
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                } catch (Throwable th) {
                    objCreateFailure = ResultKt.createFailure(th);
                }
            }
        }
        return null;
    }

    public static String readVivoSatelliteGpsConfirmedKey(File file) {
        Object objCreateFailure;
        if (file != null) {
            File file2 = new File(file, "vivo_sat_gps_confirmed.txt");
            Path path = file2.toPath();
            LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
            if (!Files.notExists(path, linkOption)) {
                try {
                    if (Files.isRegularFile(file2.toPath(), linkOption)) {
                        long length = file2.length();
                        if (1 <= length && length < 1025) {
                            JSONObject jSONObject = new JSONObject(FilesKt.readText(file2, Charsets.UTF_8));
                            if (jSONObject.optInt("schema") != 1) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            String strOptString = jSONObject.optString("profileHash");
                            strOptString.getClass();
                            String string = StringsKt.trim(strOptString).toString();
                            String strOptString2 = jSONObject.optString("modelCode");
                            strOptString2.getClass();
                            String upperCase = StringsKt.trim(strOptString2).toString().toUpperCase(Locale.ROOT);
                            upperCase.getClass();
                            if (string.length() <= 0 || upperCase.length() <= 0) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            objCreateFailure = string + ":" + upperCase;
                            return (String) (objCreateFailure instanceof Result.Failure ? "" : objCreateFailure);
                        }
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                } catch (Throwable th) {
                    objCreateFailure = ResultKt.createFailure(th);
                }
            }
        }
        return "";
    }

    public static ZaloAudioMode readZaloAudioMode(File file) {
        String jsonModeRaw = readJsonModeRaw(file, ReversibleFlowSession.ZALO_LOCK_SPEC);
        if (jsonModeRaw == null) {
            return ZaloAudioMode.Apply;
        }
        if (!ArraysKt.toSet(new String[]{"apply", "revert"}).contains(jsonModeRaw)) {
            return ZaloAudioMode.Apply;
        }
        SimUpgrade simUpgrade = ZaloAudioMode.Companion;
        ZaloAudioMode zaloAudioMode = ZaloAudioMode.Apply;
        simUpgrade.getClass();
        ZaloAudioMode zaloAudioModeM670fromWire = m670fromWire(jsonModeRaw);
        return zaloAudioModeM670fromWire == null ? zaloAudioMode : zaloAudioModeM670fromWire;
    }

    public static SessionReceipt receipt(RomProfile romProfile, File file) {
        Object objCreateFailure;
        String str;
        JSONArray jSONArray;
        RomProfile romProfile2 = romProfile;
        file.getClass();
        romProfile2.getClass();
        byte[] bArr = romProfile2.simManifest;
        try {
            if (romProfile2.getSimUpgrade()) {
                File file2 = new File(file, "data.policy");
                Charset charset = Charsets.UTF_8;
                if (FilesKt.readText(file2, charset).equals("keep")) {
                    File file3 = new File(file, "sim-session.json");
                    long length = file3.length();
                    if (1 > length || length >= 65536) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    byte[] bytes = FilesKt.readBytes(file3);
                    String strSha256 = RomProfileKt.sha256(bytes);
                    JSONObject jSONObject = new JSONObject(new String(bytes, charset));
                    if (!FilesKt.readText(new File(file, "session.sha"), charset).equals(strSha256) || !Intrinsics.areEqual(jSONObject.getString("profileSha256"), romProfile2.hash)) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    if (jSONObject.getInt("schemaVersion") != 1 || !Intrinsics.areEqual(jSONObject.getString("operation"), "sim_sms") || !Intrinsics.areEqual(jSONObject.getString("packageSha256"), RomProfileKt.sha256(bArr))) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    String string = StringsKt.trim(FilesKt.readText(new File(file, "source.slot"), charset)).toString();
                    if (!UnsignedKt.listOf((Object[]) new String[]{"a", "b"}).contains(string)) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    if (!Intrinsics.areEqual(jSONObject.getString("sourceSlot"), string) || !Intrinsics.areEqual(jSONObject.getString("targetSlot"), string) || jSONObject.getBoolean("wipeData")) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    String string2 = jSONObject.getString("sourceFingerprint");
                    string2.getClass();
                    String string3 = jSONObject.getString("sourceVersion");
                    string3.getClass();
                    if (!romProfile2.recognizes(string2, string3, "")) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    String string4 = jSONObject.getString("deviceHash");
                    string4.getClass();
                    Pattern patternCompile = Pattern.compile("[a-f0-9]{64}");
                    patternCompile.getClass();
                    if (patternCompile.matcher(string4).matches()) {
                        String string5 = jSONObject.getString("layoutSha256");
                        string5.getClass();
                        Pattern patternCompile2 = Pattern.compile("[a-f0-9]{64}");
                        patternCompile2.getClass();
                        if (patternCompile2.matcher(string5).matches()) {
                            List listListOf = UnsignedKt.listOf((Object[]) new String[]{"efisp", "abl_".concat(Intrinsics.areEqual(string, "a") ? "b" : "a"), "abl_" + string, "vendor_boot_" + string, "system_ext_" + string, "system_" + string});
                            JSONArray jSONArray2 = jSONObject.getJSONArray("images");
                            if (jSONArray2.length() != listListOf.size()) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            JSONObject jSONObject2 = new JSONObject(new String(bArr, charset));
                            char c = 2;
                            if (jSONObject2.getInt("schemaVersion") != 2 || !Intrinsics.areEqual(jSONObject.getString("recipe"), jSONObject2.getString("recipe"))) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            List listListOf2 = UnsignedKt.listOf((Object[]) new String[]{"servicesSha256", "pluginSha256"});
                            boolean zAreEqual = Intrinsics.areEqual(jSONObject2.optString("otaPolicy"), "system-components");
                            List listListOf3 = EmptyList.INSTANCE;
                            ArrayList arrayListPlus = CollectionsKt.plus((Collection) listListOf2, (Iterable) ((zAreEqual || jSONObject.getJSONObject("postboot").has("otaApkSha256")) ? UnsignedKt.listOf("otaApkSha256") : listListOf3));
                            if (Intrinsics.areEqual(jSONObject2.optString("otaPolicy"), "system-components")) {
                                listListOf3 = UnsignedKt.listOf("otaConfigSha256");
                            }
                            ArrayList arrayListPlus2 = CollectionsKt.plus((Collection) arrayListPlus, (Iterable) listListOf3);
                            int iMapCapacity = MapsKt__MapsKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListPlus2));
                            if (iMapCapacity < 16) {
                                iMapCapacity = 16;
                            }
                            LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
                            int size = arrayListPlus2.size();
                            int i = 0;
                            while (i < size) {
                                Object obj = arrayListPlus2.get(i);
                                i++;
                                linkedHashMap.put(obj, jSONObject.getJSONObject("postboot").getString((String) obj));
                                c = c;
                            }
                            Collection<String> collectionValues = linkedHashMap.values();
                            if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                                for (String str2 : collectionValues) {
                                    str2.getClass();
                                    Pattern patternCompile3 = Pattern.compile("[a-f0-9]{64}");
                                    patternCompile3.getClass();
                                    if (!patternCompile3.matcher(str2).matches()) {
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                }
                            }
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf));
                            Iterator it = listListOf.iterator();
                            int i2 = 0;
                            while (it.hasNext()) {
                                Object next = it.next();
                                int i3 = i2 + 1;
                                if (i2 < 0) {
                                    UnsignedKt.throwIndexOverflow();
                                    throw null;
                                }
                                String str3 = (String) next;
                                JSONObject jSONObject3 = jSONArray2.getJSONObject(i2);
                                long j = jSONObject3.getLong("bytes");
                                String string6 = jSONObject3.getString("sha256");
                                if (Intrinsics.areEqual(jSONObject3.getString("name"), str3) && j > 0) {
                                    string6.getClass();
                                    Pattern patternCompile4 = Pattern.compile("[a-f0-9]{64}");
                                    patternCompile4.getClass();
                                    if (patternCompile4.matcher(string6).matches()) {
                                        String string7 = jSONObject3.getString("sourceSha256");
                                        string7.getClass();
                                        Pattern patternCompile5 = Pattern.compile("[a-f0-9]{64}");
                                        patternCompile5.getClass();
                                        if (patternCompile5.matcher(string7).matches()) {
                                            List list = romProfile2.images;
                                            Iterator it2 = it;
                                            if (i2 < 3) {
                                                Iterator it3 = list.iterator();
                                                Object obj2 = null;
                                                boolean z = false;
                                                while (it3.hasNext()) {
                                                    Object next2 = it3.next();
                                                    it3 = it3;
                                                    jSONArray2 = jSONArray2;
                                                    if (Intrinsics.areEqual(((RomImage) next2).name, i2 == 0 ? "efisp" : "abl")) {
                                                        if (z) {
                                                            throw new IllegalArgumentException("Collection contains more than one matching element.");
                                                        }
                                                        obj2 = next2;
                                                        z = true;
                                                    }
                                                }
                                                jSONArray = jSONArray2;
                                                if (!z) {
                                                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                                                }
                                                RomImage romImage = (RomImage) obj2;
                                                if (j != romImage.bytes || !string6.equals(romImage.hash)) {
                                                    throw new IllegalArgumentException("Failed requirement.");
                                                }
                                            } else {
                                                jSONArray = jSONArray2;
                                                Iterator it4 = list.iterator();
                                                Object obj3 = null;
                                                boolean z2 = false;
                                                while (it4.hasNext()) {
                                                    Object next3 = it4.next();
                                                    it4 = it4;
                                                    String str4 = ((RomImage) next3).name;
                                                    str3.getClass();
                                                    int length2 = str3.length() - 2;
                                                    boolean z3 = z2;
                                                    if (!Intrinsics.areEqual(str4, StringsKt.take(length2 < 0 ? 0 : length2, str3))) {
                                                        z2 = z3;
                                                    } else {
                                                        if (z3) {
                                                            throw new IllegalArgumentException("Collection contains more than one matching element.");
                                                        }
                                                        obj3 = next3;
                                                        z2 = true;
                                                    }
                                                }
                                                if (!z2) {
                                                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                                                }
                                                RomImage romImage2 = (RomImage) obj3;
                                                if (!Intrinsics.areEqual(romImage2.input, "generated") || j % 4096 != 0 || j > romImage2.capacity) {
                                                    throw new IllegalArgumentException("Failed requirement.");
                                                }
                                            }
                                            arrayList.add(new RomImage(str3, "images/" + str3 + ".img", j, j, string6, i2 >= 4));
                                            romProfile2 = romProfile;
                                            i2 = i3;
                                            it = it2;
                                            strSha256 = strSha256;
                                            jSONArray2 = jSONArray;
                                        }
                                    }
                                }
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            String string8 = jSONObject.getString("sourceVersion");
                            string8.getClass();
                            String string9 = jSONObject.getString("sourceFingerprint");
                            string9.getClass();
                            objCreateFailure = new SessionReceipt(strSha256, false, string8, arrayList, string9, linkedHashMap);
                            Object obj4 = objCreateFailure;
                            return (SessionReceipt) (obj4 instanceof Result.Failure ? null : obj4);
                        }
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
                str = "Failed requirement.";
            } else {
                str = "Failed requirement.";
            }
            throw new IllegalArgumentException(str);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
    }

    public static boolean recognizes(DeviceInfo deviceInfo) {
        deviceInfo.getClass();
        List<String> listListOf = UnsignedKt.listOf((Object[]) new String[]{"CPH2841", "CPH2841IN"});
        if (!listListOf.isEmpty()) {
            for (String str : listListOf) {
                if (StringsKt__StringsJVMKt.startsWith(deviceInfo.fingerprint, "OPPO/" + str + "/", false)) {
                    if (Trace.inRange(deviceInfo.version, "16.0.6.0", "16.0.10.500")) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static void recordCleanup(File file, KeepCompletion$Cleanup keepCompletion$Cleanup, String str) throws JSONException {
        file.getClass();
        str.getClass();
        SimUpgrade simUpgrade = JobStore.Companion;
        File file2 = new File(file, "root-cleanup.json");
        JSONObject jSONObjectM = ErrorCode$EnumUnboxingLocalUtility.m(1, "schema");
        String upperCase = keepCompletion$Cleanup.name().toUpperCase(Locale.ROOT);
        upperCase.getClass();
        JSONObject jSONObjectPut = jSONObjectM.put("outcome", upperCase);
        List list = ErrorReport.files;
        String string = jSONObjectPut.put("detail", StringsKt.take(512, ErrorReport.redact$app(str))).put("at", System.currentTimeMillis()).toString();
        string.getClass();
        atomic(file2, string);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x005d  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cf  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0061, code lost:
    
        if (com.xuannguyen.cmtoppo.core.InstallCompletion.acceptedRecord(r12) == false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean releasePayload(java.io.File r12, boolean r13) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 229
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.core.SimUpgrade.releasePayload(java.io.File, boolean):boolean");
    }

    public static String requestHash(RomProfile romProfile, File file) {
        file.getClass();
        romProfile.getClass();
        boolean z = romProfile.keepLayout;
        File file2 = new File(file, "session.request");
        if (!romProfile.getLegacyLayoutSession()) {
            if (!file2.exists()) {
                return null;
            }
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return null;
        }
        File file3 = new File(file, "session.json");
        Charset charset = Charsets.UTF_8;
        JSONObject jSONObject = new JSONObject(FilesKt.readText(file3, charset));
        if (jSONObject.getInt("schemaVersion") != 3 || !Intrinsics.areEqual(jSONObject.getString("id"), file.getName()) || !Intrinsics.areEqual(jSONObject.getString("profile"), romProfile.id) || !Intrinsics.areEqual(jSONObject.getString("hash"), romProfile.hash)) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return null;
        }
        long j = jSONObject.getLong("resizeTargetSuperBytes");
        Long l = romProfile.resizeTargetBytes;
        if (l != null && j == l.longValue()) {
            long j2 = jSONObject.getLong("resizeTargetGroupBytes");
            Long l2 = romProfile.resizeTargetGroupBytes;
            if (l2 != null && j2 == l2.longValue()) {
                String string = StringsKt.trim(FilesKt.readText(new File(file, "source.slot"), charset)).toString();
                String text = FilesKt.readText(new File(file, "data.policy"), charset);
                if (!UnsignedKt.listOf((Object[]) new String[]{"a", "b"}).contains(string) || ((!text.equals("wipe") || z) && !((romProfile.getSimLockUpgrade() || z) && text.equals("keep")))) {
                    Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                    return null;
                }
                byte[] bytes = ultraRequest(string, romProfile, file, rescueSetupHash(romProfile, file)).getBytes(charset);
                bytes.getClass();
                if (file2.isFile() && file2.length() == bytes.length && Arrays.equals(FilesKt.readBytes(file2), bytes)) {
                    return RomProfileKt.sha256(bytes);
                }
                Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                return null;
            }
        }
        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
        return null;
    }

    public static void requireArtCoverage(Set set, ArrayList arrayList, Set set2, HashSet hashSet) throws IllegalAccessException, InvocationTargetException {
        String[] strArr;
        String[] strArr2;
        Object objInvoke = Class.forName("android.app.AppGlobals").getMethod("getPackageManager", null).invoke(null, null);
        if (objInvoke == null) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_PM_UNAVAILABLE");
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            for (PackageInfo packageInfo : packages(((Number) obj).intValue(), objInvoke, true)) {
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                if (applicationInfo == null) {
                    Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
                    return;
                }
                int i2 = applicationInfo.flags;
                if ((8388608 & i2) != 0 && (i2 & 4) != 0) {
                    String str = packageInfo.packageName;
                    boolean z = (applicationInfo.sourceDir == null && applicationInfo.publicSourceDir == null && ((strArr = applicationInfo.splitSourceDirs) == null || strArr.length == 0) && ((strArr2 = applicationInfo.splitPublicSourceDirs) == null || strArr2.length == 0)) ? false : true;
                    if (!set.contains(str) && !set2.contains(str) && (z || !hashSet.contains(str))) {
                        Util$$ExternalSyntheticLambda2.m((Object) ObjectListKt$$ExternalSyntheticOutline0.m("CMT_USERS_ART_SCOPE_MISSING: ", packageInfo.packageName));
                        return;
                    }
                }
            }
        }
    }

    public static void requireCancelHelper$app(File file, String str, RuntimePackage runtimePackage) {
        Regex regex = RetainedWorker.HEX_64;
        List listLines = StringsKt.lines(StringsKt.trimEnd(new String(RetainedWorker.read(new File(file, "executor.request"), 2048), Charsets.UTF_8)).toString());
        if (runtimePackage != null && runtimePackage.getX9proUeCancelRepair$app()) {
            String name = file.getName();
            name.getClass();
            if (!str.equals(runtimePackage.deploymentHelperHash("engine-cancel", name))) {
                Util$$ExternalSyntheticLambda2.m$1("engine_cancel_original_helper_required");
                return;
            }
        }
        if (listLines.size() == 7 && Intrinsics.areEqual(listLines.get(0), "CMT_EXECUTOR_REQUEST_2")) {
            if (Intrinsics.areEqual(listLines.get(4), str)) {
                return;
            }
            if (runtimePackage != null) {
                String str2 = (String) listLines.get(4);
                String name2 = file.getName();
                name2.getClass();
                if (runtimePackage.acceptsCancelHelper$app(str2, name2)) {
                    String name3 = file.getName();
                    name3.getClass();
                    if (str.equals(runtimePackage.deploymentHelperHash("engine-cancel", name3))) {
                        return;
                    }
                }
            }
        }
        Util$$ExternalSyntheticLambda2.m$1("engine_cancel_original_helper_required");
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005b  */
    public static void requireIdentity(JSONObject jSONObject) {
        JSONObject jSONObject2 = jSONObject.getJSONObject("systemSpace");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("dormantEvidence");
        boolean z = true;
        if (jSONObjectOptJSONObject != null) {
            BundleKt.requireDormant(jSONObject, true);
            if (Intrinsics.areEqual(jSONObjectOptJSONObject.getJSONObject("deBaseline").getString("sha256"), "1ddb9b775e6ebf0aa37d9c883f10f67459c14821d0bfac31acb1a558c3da14b7") && jSONObject2.getInt("designated") == 10 && jSONObject2.getBoolean("confirmed")) {
                return;
            }
            Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_SYSTEM_SPACE_IDENTITY");
            return;
        }
        int i = jSONObject.getInt("id");
        if (jSONObject.getBoolean("initialized")) {
            if (jSONObject.getInt("flags") != 536871952) {
                z = false;
            }
        } else if (jSONObject.getInt("flags") != 536871936) {
            z = false;
        } else {
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("preservationEvidence");
            if (!(jSONObjectOptJSONObject2 != null ? Intrinsics.areEqual(jSONObjectOptJSONObject2.opt("credentialAbsent"), Boolean.FALSE) : false)) {
                z = false;
            }
        }
        if (10 <= i && i < 995 && jSONObject.getLong("serial") >= 0 && Intrinsics.areEqual(jSONObject.getString("type"), "android.os.usertype.full.SECONDARY") && jSONObject.getInt("parent") == -10000 && z && jSONObject.getBoolean("metadataMatches") && !jSONObject.getBoolean("partial") && !jSONObject.getBoolean("removing") && !jSONObject.getBoolean("preCreated") && jSONObject2.getInt("designated") == i && jSONObject2.getBoolean("confirmed")) {
            String string = jSONObject2.getString("storageSha256");
            if (ErrorCode$EnumUnboxingLocalUtility.m$1(string, "[a-f0-9]{64}", string)) {
                return;
            }
        }
        Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_SYSTEM_SPACE_IDENTITY");
    }

    public static void requireNoOrder(File file) {
        List listListOf = UnsignedKt.listOf((Object[]) new String[]{"service.json", "recovery.secret"});
        if (listListOf.isEmpty()) {
            return;
        }
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            if (!Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file, (String) it.next()), LinkOption.NOFOLLOW_LINKS)) {
                Util$$ExternalSyntheticLambda2.m("Preserve a potentially existing order");
                return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0029  */
    /* JADX WARN: Code duplicated, block: B:18:0x0033  */
    /* JADX WARN: Code duplicated, block: B:34:0x008f  */
    /* JADX WARN: Multi-variable type inference failed */
    public static void requireObserverRefreshReady(File file, JSONObject jSONObject, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        int i;
        File file2;
        boolean zEvaluateIncompleteLauncherPrepare;
        file.getClass();
        HistoricalSessionPolicy historicalSessionPolicy = HistoricalSessionPolicy.INSTANCE;
        byte b = 0;
        boolean z5 = DormantSecondaryAdmission.applies(jSONObject) && ErrorCode$EnumUnboxingLocalUtility.m725m(file, "users.before.json");
        if (z5) {
            z3 = false;
        } else {
            Regex regex = SessionLedger.HEX64;
            if (z2) {
                RawJobDiskFacts rawJobDiskFactsScanDiskFacts = SessionLedger.scanDiskFacts(file);
                if (rawJobDiskFactsScanDiskFacts.isDirectory) {
                    zEvaluateIncompleteLauncherPrepare = SessionLedger.evaluateIncompleteLauncherPrepare(file, rawJobDiskFactsScanDiskFacts, true);
                } else {
                    zEvaluateIncompleteLauncherPrepare = false;
                }
            } else {
                zEvaluateIncompleteLauncherPrepare = false;
            }
            if (zEvaluateIncompleteLauncherPrepare) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        requireUnstartedJob(file, true, jSONObject, z, z5, z3);
        if (!z5 && !z3) {
            List listListOf = UnsignedKt.listOf((Object[]) new String[]{"identity.admitted", "ota.prepare.ok", "prepare.apk", "prepare.apk.sha", "users.before.json", "users.prepared.json"});
            if (listListOf.isEmpty()) {
                z4 = Files.isRegularFile(ErrorCode$EnumUnboxingLocalUtility.m(file, "ota.prepare.requested"), LinkOption.NOFOLLOW_LINKS);
            } else {
                Iterator it = listListOf.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (!Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file, (String) it.next()), LinkOption.NOFOLLOW_LINKS)) {
                        }
                    } else if (Files.isRegularFile(ErrorCode$EnumUnboxingLocalUtility.m(file, "ota.prepare.requested"), LinkOption.NOFOLLOW_LINKS)) {
                    }
                }
            }
        }
        Set set = (z5 || z3 || z4) ? ArraysKt.toSet(new String[]{"ota.prepare.requested", "ota.before.json", "ota.after.json"}) : EmptySet.INSTANCE;
        List<String> listListOf2 = UnsignedKt.listOf((Object[]) new String[]{"identity.admitted", "ota.prepare.requested", "ota.prepare.ok", "ota.before.json", "ota.after.json", "prepare.apk", "prepare.apk.sha"});
        if (!listListOf2.isEmpty()) {
            for (String str : listListOf2) {
                if (!set.contains(str) && !Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file, str), LinkOption.NOFOLLOW_LINKS)) {
                    Util$$ExternalSyntheticLambda2.m("Keep preparation already started; keep its APK observer");
                    return;
                }
            }
        }
        if (z5 || z3 || z4) {
            File file3 = new File(file, "ota.prepare.requested");
            List listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"profile.sha", "effective-contract.sha", "session.sha"});
            MainViewModel$$ExternalSyntheticLambda26 mainViewModel$$ExternalSyntheticLambda26 = new MainViewModel$$ExternalSyntheticLambda26((byte) 26);
            mainViewModel$$ExternalSyntheticLambda26.f$0 = file;
            VarHandle.storeStoreFence();
            String strJoinToString$default = CollectionsKt.joinToString$default(listListOf3, "", null, null, mainViewModel$$ExternalSyntheticLambda26, 30);
            if (!Files.isRegularFile(file3.toPath(), LinkOption.NOFOLLOW_LINKS) || file3.length() > 256 || !FilesKt.readText(file3, Charsets.UTF_8).equals(strJoinToString$default)) {
                Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                return;
            }
            Iterator it2 = UnsignedKt.listOf((Object[]) new String[]{"ota.before.json", "ota.after.json"}).iterator();
            while (it2.hasNext()) {
                File file4 = new File(file, (String) it2.next());
                Path path = file4.toPath();
                LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
                if (!Files.notExists(path, linkOption)) {
                    if (Files.isRegularFile(file4.toPath(), linkOption)) {
                        long length = file4.length();
                        if (1 > length || length >= 262145) {
                        }
                    }
                    Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                    return;
                }
            }
        }
        File file5 = new File(file, "identity.wire");
        File file6 = new File(file, "identity.sig");
        Path path2 = file5.toPath();
        LinkOption linkOption2 = LinkOption.NOFOLLOW_LINKS;
        if (Files.notExists(path2, linkOption2)) {
            if (Files.notExists(file6.toPath(), linkOption2)) {
                return;
            }
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return;
        }
        if (Files.isRegularFile(file5.toPath(), linkOption2)) {
            long length2 = file5.length();
            if (1 <= length2 && length2 < 2049 && Files.isRegularFile(file6.toPath(), linkOption2) && file6.length() == 256) {
                List list = SequencesKt.toList(StringsKt.lineSequence(FilesKt.readText(file5, Charsets.UTF_8)));
                if (list.size() == 13 && ((CharSequence) CollectionsKt.last(list)).length() == 0 && CollectionsKt.take(list, 2).equals(UnsignedKt.listOf((Object[]) new String[]{"CMT_IDENTITY_1", file.getName()}))) {
                    List listListOf4 = UnsignedKt.listOf((Object[]) new String[]{"profile.sha", "session.sha", "effective-contract.sha"});
                    RomProfile$$ExternalSyntheticLambda0 romProfile$$ExternalSyntheticLambda0 = new RomProfile$$ExternalSyntheticLambda0((byte) 5);
                    romProfile$$ExternalSyntheticLambda0.f$0 = listListOf4;
                    VarHandle.storeStoreFence();
                    IndexingIterable indexingIterable = new IndexingIterable(b);
                    indexingIterable.iteratorFactory = romProfile$$ExternalSyntheticLambda0;
                    VarHandle.storeStoreFence();
                    if ((indexingIterable instanceof Collection) && ((Collection) indexingIterable).isEmpty()) {
                        return;
                    }
                    Iterator it3 = indexingIterable.iterator();
                    do {
                        IndexingIterator indexingIterator = (IndexingIterator) it3;
                        if (!indexingIterator.iterator.hasNext()) {
                            return;
                        }
                        IndexedValue indexedValue = (IndexedValue) indexingIterator.next();
                        i = indexedValue.index;
                        file2 = new File(file, (String) indexedValue.value);
                        if (!Files.isRegularFile(file2.toPath(), LinkOption.NOFOLLOW_LINKS) || file2.length() != 64) {
                            break;
                        }
                    } while (Intrinsics.areEqual(list.get(i + 2), FilesKt.readText(file2, Charsets.UTF_8)));
                }
                Util$$ExternalSyntheticLambda2.m("Unadmitted identity belongs to a different Keep session");
                return;
            }
        }
        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
    }

    public static void requireObserverRefreshReady$default(SimUpgrade simUpgrade, File file, JSONObject jSONObject, int i) {
        if ((i & 2) != 0) {
            jSONObject = null;
        }
        requireObserverRefreshReady(file, jSONObject, false, (i & 8) != 0);
    }

    public static /* synthetic */ void requirePreloadUpgradeReady$default(SimUpgrade simUpgrade, File file, boolean z, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        simUpgrade.requirePreloadUpgradeReady(file, z, null);
    }

    public static void requireRejectedDraft(File file, RomProfile romProfile, RomProfile romProfile2) {
        RuntimePackage runtimePackage = romProfile2.runtime;
        if (runtimePackage == null) {
            Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
            return;
        }
        if (romProfile.getKeepLab() && romProfile2.getKeepLab() && runtimePackage.enabled) {
            String str = runtimePackage.channel;
            str.getClass();
            if (str.length() == 0 && runtimePackage.repairs.contains(romProfile.hash) && preloadOnlyChange(romProfile, romProfile2)) {
                if (!Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file, "service.json"), LinkOption.NOFOLLOW_LINKS) || Files.isSymbolicLink(new File(file, "recovery.secret").toPath())) {
                    Util$$ExternalSyntheticLambda2.m("Preserve a potentially existing order");
                    return;
                }
                return;
            }
        }
        Util$$ExternalSyntheticLambda2.m("Draft repair must preserve the signed ROM contract");
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0179  */
    /* JADX WARN: Code duplicated, block: B:105:0x0190  */
    /* JADX WARN: Code duplicated, block: B:108:0x019a  */
    /* JADX WARN: Code duplicated, block: B:126:0x01a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:? A[LOOP:1: B:106:0x0194->B:127:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x0115 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x0101 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:68:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:71:0x0107  */
    /* JADX WARN: Code duplicated, block: B:89:0x0148  */
    /* JADX WARN: Code duplicated, block: B:95:0x0169  */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x016e, code lost:
    
        if (r13.equals(r4) != false) goto L101;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void requireUnstartedJob(java.io.File r13, boolean r14, org.json.JSONObject r15, boolean r16, boolean r17, boolean r18) {
        /*
            Method dump skipped, instruction units count: 447
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.core.SimUpgrade.requireUnstartedJob(java.io.File, boolean, org.json.JSONObject, boolean, boolean, boolean):void");
    }

    public static /* synthetic */ void requireUnstartedJob$default(File file, boolean z, JSONObject jSONObject, int i) {
        if ((i & 4) != 0) {
            jSONObject = null;
        }
        requireUnstartedJob(file, z, jSONObject, false, false, false);
    }

    public static boolean rescueChoiceEditable(RomProfile romProfile, File file) {
        Object objCreateFailure;
        file.getClass();
        romProfile.getClass();
        try {
            if (romProfile.rescueSetupHash == null || romProfile.resizeTargetBytes == null) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            File file2 = new File(file, "profile.sha");
            Charset charset = Charsets.UTF_8;
            if (!FilesKt.readText(file2, charset).equals(romProfile.hash)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            Regex regex = SessionLedger.HEX64;
            if (!SessionLedger.project(SessionLedger.scanDiskFacts(file), new LedgerQuery(romProfile, null, 0, null, "", null, false, null, null, 4078)).getCanEditRescueChoiceMarkers()) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            File file3 = new File(file, "license.wire");
            if (file3.exists()) {
                List listSplit$default = StringsKt.split$default(new String(FilesKt.readBytes(file3), charset), new char[]{'\n'});
                if (listSplit$default.size() != 12 || !Intrinsics.areEqual(listSplit$default.get(0), "CMT_LICENSE_1") || ((CharSequence) CollectionsKt.last(listSplit$default)).length() != 0) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                if (!Intrinsics.areEqual(listSplit$default.get(8), "root")) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
            }
            requestHash(romProfile, file);
            objCreateFailure = Boolean.TRUE;
            Object obj = Boolean.FALSE;
            if (objCreateFailure instanceof Result.Failure) {
                objCreateFailure = obj;
            }
            return ((Boolean) objCreateFailure).booleanValue();
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
    }

    public static String rescueSetupHash(RomProfile romProfile, File file) throws IOException {
        file.getClass();
        romProfile.getClass();
        File file2 = new File(file, "rescue.policy");
        File file3 = new File(file, "session.json");
        Charset charset = Charsets.UTF_8;
        String strOptString = new JSONObject(FilesKt.readText(file3, charset)).optString("rescueSetupSha256", "none");
        String str = romProfile.rescueSetupHash;
        if (str != null) {
            if (file2.isFile()) {
                long length = file2.length();
                if (1 <= length && length < 65) {
                    String text = FilesKt.readText(file2, charset);
                    if (!text.equals(strOptString) || (!text.equals("none") && !text.equals(str))) {
                        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                        return null;
                    }
                    if (romProfile.getBootSetupRequired() && !text.equals(str)) {
                        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                        return null;
                    }
                    if (!text.equals("none")) {
                        return text;
                    }
                }
            }
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return null;
        }
        if (file2.exists() || !Intrinsics.areEqual(strOptString, "none")) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return null;
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x0184, code lost:
    
        if (kotlin.collections.ArraysKt.toSet(new java.lang.String[]{"mipc_fast", "already_full"}).contains(r8) == false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x018b, code lost:
    
        if (r7.length() <= 0) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x018d, code lost:
    
        r4 = extractWireCalPlan(r13, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0191, code lost:
    
        if (r4 != null) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0193, code lost:
    
        r4 = (java.lang.String) com.xuannguyen.cmtoppo.core.ReversibleFlowSession.BUILTIN_BOM_CAL_PLANS.get(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x01a0, code lost:
    
        return kotlin.jvm.internal.Intrinsics.areEqual(r4, "none");
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01a7, code lost:
    
        if (r10.equals("gated_skipped") == false) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01b0, code lost:
    
        if (r10.equals("native_global_skipped") != false) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x01b8, code lost:
    
        if (r8.equals("pd2502_v1_repaired_stock") != false) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01ba, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:?, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0142, code lost:
    
        if (r10.equals("probe_completed") == false) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x014c, code lost:
    
        if (r10.equals("diagnosed") == false) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0156, code lost:
    
        if (r10.equals("hygiene_only") == false) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x015f, code lost:
    
        if (r10.equals("mipc_autotuned") == false) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0168, code lost:
    
        if (r10.equals("applied") == false) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0171, code lost:
    
        if (r10.equals("mipc_fast_applied") == false) goto L118;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean resolveRfNoRebootRequired(java.io.File r6, com.xuannguyen.cmtoppo.core.RomProfile r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13) {
        /*
            Method dump skipped, instruction units count: 498
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.core.SimUpgrade.resolveRfNoRebootRequired(java.io.File, com.xuannguyen.cmtoppo.core.RomProfile, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):boolean");
    }

    public static boolean resumePreloadUpgrade(File file, ArrayList arrayList) throws JSONException {
        if (file != null && new File(file, "preload-upgrade.json").isFile()) {
            File file2 = new File(file, "preload-upgrade.json");
            JSONObject jSONObject = new JSONObject(FilesKt.readText(file2, Charsets.UTF_8));
            int size = arrayList.size();
            Object obj = null;
            boolean z = false;
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                if (Intrinsics.areEqual(((RomProfile) obj2).hash, jSONObject.getString("to"))) {
                    if (z) {
                        Util$$ExternalSyntheticLambda2.m("Collection contains more than one matching element.");
                        return false;
                    }
                    z = true;
                    obj = obj2;
                }
            }
            if (z) {
                RomProfile romProfile = (RomProfile) obj;
                String string = jSONObject.getString("profile");
                string.getClass();
                byte[] bytes = string.getBytes(Charsets.UTF_8);
                bytes.getClass();
                RomProfile romProfile2 = new RomProfile(bytes, null, null, null, null, 30);
                File parentFile = file.getParentFile();
                parentFile.getClass();
                new JobStore(romProfile, parentFile);
                WorkflowUiKt$$ExternalSyntheticLambda16 workflowUiKt$$ExternalSyntheticLambda16 = new WorkflowUiKt$$ExternalSyntheticLambda16((byte) 2);
                workflowUiKt$$ExternalSyntheticLambda16.f$1 = jSONObject;
                workflowUiKt$$ExternalSyntheticLambda16.f$2 = file;
                workflowUiKt$$ExternalSyntheticLambda16.f$3 = romProfile2;
                workflowUiKt$$ExternalSyntheticLambda16.f$4 = romProfile;
                workflowUiKt$$ExternalSyntheticLambda16.f$5 = file2;
                VarHandle.storeStoreFence();
                return ((Boolean) JobStore.withLock(file, workflowUiKt$$ExternalSyntheticLambda16)).booleanValue();
            }
            ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m("Collection contains no element matching the predicate.");
        }
        return false;
    }

    public static StructStat stat(File file) throws ErrnoException {
        try {
            return Os.lstat(file.getPath());
        } catch (ErrnoException e) {
            if (e.errno == OsConstants.ENOENT) {
                return null;
            }
            throw e;
        }
    }

    public static KeyStore store() throws IllegalAccessException, NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, InvocationTargetException {
        if (Process.myUid() != 2000) {
            Util$$ExternalSyntheticLambda2.m$1("RECOVERY_SHELL_REQUIRED");
            return null;
        }
        if (Security.getProvider("AndroidKeyStore") == null) {
            Class.forName("android.security.keystore2.AndroidKeyStoreProvider").getMethod("install", null).invoke(null, null);
        }
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        return keyStore;
    }

    public static RomProfile storedProfile(File file, Function1 function1) {
        Object objCreateFailure;
        Object objCreateFailure2;
        String str;
        try {
            if (file == null) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            File file2 = new File(file, "profile.sha");
            Charset charset = Charsets.UTF_8;
            String text = FilesKt.readText(file2, charset);
            Pattern patternCompile = Pattern.compile("[a-f0-9]{64}");
            patternCompile.getClass();
            if (!patternCompile.matcher(text).matches()) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            String strConcat = "core/sim_sms_legacy_".concat(text);
            RomProfile romProfile = new RomProfile((byte[]) function1.invoke(strConcat.concat("/profile.json")), strConcat, null, null, null, 28);
            if (!romProfile.getSimUpgrade() || !Intrinsics.areEqual(romProfile.hash, text)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (new File(file, "done").exists()) {
                SessionReceipt sessionReceiptReceipt = receipt(romProfile, file);
                if (sessionReceiptReceipt != null) {
                    objCreateFailure = romProfile;
                    str = sessionReceiptReceipt.hash;
                } else {
                    objCreateFailure = romProfile;
                    str = null;
                }
                if (!Intrinsics.areEqual(str, FilesKt.readText(new File(file, "done"), charset))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                objCreateFailure = romProfile;
            }
            objCreateFailure = romProfile;
            boolean z = objCreateFailure instanceof Result.Failure;
            Object obj = objCreateFailure;
            if (z) {
                obj = null;
            }
            RomProfile romProfile2 = (RomProfile) obj;
            if (romProfile2 != null) {
                return romProfile2;
            }
            try {
                if (file == null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                File file3 = new File(file, "profile.sha");
                Charset charset2 = Charsets.UTF_8;
                String text2 = FilesKt.readText(file3, charset2);
                Pattern patternCompile2 = Pattern.compile("[a-f0-9]{64}");
                patternCompile2.getClass();
                if (!patternCompile2.matcher(text2).matches()) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                String strConcat2 = "core/session_legacy_".concat(text2);
                RomProfile romProfile3 = new RomProfile((byte[]) function1.invoke(strConcat2.concat("/profile.json")), strConcat2, null, null, null, 28);
                JSONObject jSONObject = new JSONObject(FilesKt.readText(new File(file, "session.json"), charset2));
                if (romProfile3.getSimUpgrade() || !Intrinsics.areEqual(romProfile3.hash, text2) || !Intrinsics.areEqual(jSONObject.getString("hash"), text2)) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                if (!Intrinsics.areEqual(jSONObject.getString("id"), file.getName()) || !Intrinsics.areEqual(jSONObject.getString("profile"), romProfile3.id)) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                objCreateFailure2 = romProfile3;
                return (RomProfile) (objCreateFailure2 instanceof Result.Failure ? null : objCreateFailure2);
            } catch (Throwable th) {
                objCreateFailure2 = ResultKt.createFailure(th);
            }
        } catch (Throwable th2) {
            objCreateFailure = ResultKt.createFailure(th2);
        }
    }

    public static List supportedRfModes(RomProfile romProfile, Set set) {
        romProfile.getClass();
        VivoNvBackup vivoNvBackup = VivoNvBackup.INSTANCE;
        String str = romProfile.deviceId;
        if (VivoNvBackup.isVivoRfDoctorTierADevice(str, "", "", "")) {
            return (Intrinsics.areEqual(str, "vivo_x300") || set.contains("PD2509")) ? UnsignedKt.listOf((Object[]) new RfMode[]{RfMode.Vn, RfMode.B28, RfMode.NoN41, RfMode.B28NoN41}) : UnsignedKt.listOf((Object[]) new RfMode[]{RfMode.Vn, RfMode.NoN41});
        }
        return UnsignedKt.listOf(RfMode.Vn);
    }

    public static String text(File file, String str, int i) throws IOException {
        Path pathM = ErrorCode$EnumUnboxingLocalUtility.m(file, str);
        LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
        if (Files.isRegularFile(pathM, linkOption)) {
            long j = i;
            long size = Files.size(pathM);
            if (1 <= size && size <= j) {
                Object attribute = Files.getAttribute(pathM, "unix:nlink", linkOption);
                attribute.getClass();
                if (((Number) attribute).intValue() == 1) {
                    InputStream inputStreamNewInputStream = Files.newInputStream(pathM, StandardOpenOption.READ, linkOption);
                    try {
                        byte[] nBytes = inputStreamNewInputStream.readNBytes(i + 1);
                        inputStreamNewInputStream.close();
                        if (nBytes.length <= i) {
                            return new String(nBytes, Charsets.UTF_8);
                        }
                        Util$$ExternalSyntheticLambda2.m$1("CMT_SPACE_REFRESH_RECORD");
                        return null;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            ResultKt.closeFinally(inputStreamNewInputStream, th);
                            throw th2;
                        }
                    }
                }
            }
        }
        Util$$ExternalSyntheticLambda2.m$1("CMT_SPACE_REFRESH_RECORD");
        return null;
    }

    public static String ultraRequest(String str, RomProfile romProfile, File file, String str2) throws IOException {
        String name = file.getName();
        String str3 = romProfile.hash;
        String str4 = romProfile.deviceId;
        String text = FilesKt.readText(new File(file, "data.policy"), Charsets.UTF_8);
        Long l = romProfile.resizeTargetBytes;
        if (l == null) {
            Util$$ExternalSyntheticLambda2.m("Required value was null.");
            return null;
        }
        String strValueOf = String.valueOf(l.longValue());
        Long l2 = romProfile.resizeTargetGroupBytes;
        if (l2 == null) {
            Util$$ExternalSyntheticLambda2.m("Required value was null.");
            return null;
        }
        String strValueOf2 = String.valueOf(l2.longValue());
        if (str2 == null) {
            str2 = "none";
        }
        return CollectionsKt.joinToString$default(UnsignedKt.listOf((Object[]) new String[]{"CMT_SESSION_REQUEST_3", name, str3, str4, str, text, strValueOf, strValueOf2, str2}), "\n", null, "\n", null, 58);
    }

    public static final Set userIds$read(Method method, Object obj, boolean z) throws IllegalAccessException, InvocationTargetException {
        Object objInvoke;
        if (method.getParameterCount() == 1) {
            objInvoke = method.invoke(obj, Boolean.valueOf(z));
        } else {
            Boolean bool = Boolean.TRUE;
            objInvoke = method.invoke(obj, bool, Boolean.valueOf(z), bool);
        }
        List list = objInvoke instanceof List ? (List) objInvoke : null;
        if (list == null) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_LIST_UNREADABLE");
            return null;
        }
        int size = list.size();
        if (1 > size || size >= 17) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_LIST_UNREADABLE");
            return null;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list));
        for (Object obj2 : list) {
            if (obj2 == null) {
                Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
                return null;
            }
            Object obj3 = obj2.getClass().getField("id").get(obj2);
            obj3.getClass();
            arrayList.add((Integer) obj3);
        }
        Set set = CollectionsKt.toSet(arrayList);
        if (set.size() == list.size()) {
            Set set2 = set;
            if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                Iterator it = set2.iterator();
                while (it.hasNext()) {
                    if (((Number) it.next()).intValue() >= 0) {
                    }
                }
            }
            return set;
        }
        Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_LIST_INCONSISTENT");
        return null;
    }

    public static void validateReceiptSummary(JSONObject jSONObject, RomProfile romProfile, String str) throws JSONException {
        IntProgressionIterator intProgressionIterator;
        str.getClass();
        if (Intrinsics.areEqual(romProfile.hash, "e89de93ecb82a79559deac41a139a2efde1c27660492451925a82ba12329d07b") && !romProfile.wipeData && ErrorCode$EnumUnboxingLocalUtility.m726m("[a-f0-9]{64}", str)) {
            String string = jSONObject.toString();
            string.getClass();
            byte[] bytes = string.getBytes(Charsets.UTF_8);
            bytes.getClass();
            if (bytes.length <= 16384) {
                if (jSONObject.getInt("schema") == 1 && Intrinsics.areEqual(jSONObject.getString("session"), "4e0ebb8e-e566-488d-a872-2c817b0a3f15") && Intrinsics.areEqual(jSONObject.getString("profileSha256"), "e89de93ecb82a79559deac41a139a2efde1c27660492451925a82ba12329d07b") && Intrinsics.areEqual(jSONObject.getString("planSha256"), "99f87205e467613cbeb829f214066e3d8e9b78d2a27fdffacda14da043828741") && Intrinsics.areEqual(jSONObject.getString("contractSha256"), romProfile.effectiveContractHash) && jSONObject.getInt("sourceBoot") == 69 && Intrinsics.areEqual(jSONObject.getString("state"), "PREPARATION_ONLY") && Intrinsics.areEqual(jSONObject.getString("basis"), "FRESH_SOURCE_BASELINE") && !jSONObject.getBoolean("originalProbeContinuity") && Intrinsics.areEqual(jSONObject.getString("probeApkSha256"), str) && !Intrinsics.areEqual(jSONObject.getString("probeSession"), "4e0ebb8e-e566-488d-a872-2c817b0a3f15")) {
                    String string2 = jSONObject.getString("probeSession");
                    if (ErrorCode$EnumUnboxingLocalUtility.m$1(string2, "[a-f0-9]{8}(-[a-f0-9]{4}){3}-[a-f0-9]{12}", string2)) {
                        String string3 = jSONObject.getString("archiveSha256");
                        if (ErrorCode$EnumUnboxingLocalUtility.m$1(string3, "[a-f0-9]{64}", string3)) {
                            String string4 = jSONObject.getString("deTreeSha256");
                            if (ErrorCode$EnumUnboxingLocalUtility.m$1(string4, "[a-f0-9]{64}", string4)) {
                                long j = jSONObject.getLong("archiveBytes");
                                if (1 <= j && j < 67108865 && Intrinsics.areEqual(jSONObject.getString("originalArchiveSha256"), "799707e92be7e14edd1fbab935a85d0868efb0fbb12d81d4074f0f8fc3304fe6") && jSONObject.getBoolean("backupVerified") && !jSONObject.getBoolean("romWriteAllowed") && !jSONObject.getBoolean("dataRetentionAccepted")) {
                                    JSONArray jSONArray = jSONObject.getJSONArray("protectedUsers");
                                    if (jSONArray.length() == 2) {
                                        IntRange intRangeUntil = UnsignedKt.until(0, jSONArray.length());
                                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil));
                                        Iterator it = intRangeUntil.iterator();
                                        while (true) {
                                            IntProgressionIterator intProgressionIterator2 = (IntProgressionIterator) it;
                                            if (!intProgressionIterator2.hasNext) {
                                                break;
                                            } else {
                                                arrayList.add(Integer.valueOf(jSONArray.getJSONObject(intProgressionIterator2.nextInt()).getInt("id")));
                                            }
                                        }
                                        if (arrayList.equals(UnsignedKt.listOf((Object[]) new Integer[]{0, 999}))) {
                                            Iterable iterableUntil = UnsignedKt.until(0, jSONArray.length());
                                            if ((iterableUntil instanceof Collection) && ((Collection) iterableUntil).isEmpty()) {
                                                return;
                                            }
                                            Iterator it2 = iterableUntil.iterator();
                                            do {
                                                intProgressionIterator = (IntProgressionIterator) it2;
                                                if (!intProgressionIterator.hasNext) {
                                                    return;
                                                }
                                            } while (Intrinsics.areEqual(jSONArray.getJSONObject(intProgressionIterator.nextInt()).getString("state"), "VERIFIED"));
                                        }
                                    }
                                    Util$$ExternalSyntheticLambda2.m$1("Check failed.");
                                    return;
                                }
                            }
                        }
                    }
                }
                Util$$ExternalSyntheticLambda2.m$1("Check failed.");
                return;
            }
        }
        Util$$ExternalSyntheticLambda2.m$1("CMT_SPACE_REFRESH_UNCONFIRMED");
    }

    public static boolean vivoSm31CleanRollback(File file) {
        file.getClass();
        Regex regex = SessionLedger.HEX64;
        return SessionLedger.project(SessionLedger.scanDiskFacts(file), new LedgerQuery(null, null, 0, null, "", null, false, null, null, 4079)).vivoSm31CleanRollback;
    }

    public static void writeCnCameraMode(File file, CnCameraMode cnCameraMode) {
        file.getClass();
        cnCameraMode.getClass();
        writeJsonSchema1Mode(file, ReversibleFlowSession.CN_CAMERA_LOCK_SPEC, cnCameraMode.wire);
    }

    public static void writeJsonSchema1Mode(File file, ReversibleFlowSession$Companion$WireLockSpec reversibleFlowSession$Companion$WireLockSpec, String str) {
        if (!canMutateWire(file, reversibleFlowSession$Companion$WireLockSpec)) {
            Util$$ExternalSyntheticLambda2.m$1((Object) reversibleFlowSession$Companion$WireLockSpec.lockedError);
            return;
        }
        String string = new JSONObject().put("schema", 1).put("mode", str).toString();
        string.getClass();
        SimUpgrade simUpgrade = JobStore.Companion;
        atomic(new File(file, reversibleFlowSession$Companion$WireLockSpec.fileName), string.concat("\n"));
    }

    public static void writePersistedRfAiSummary(File file, PersistedVivoRfAiSummary persistedVivoRfAiSummary) {
        persistedVivoRfAiSummary.getClass();
        if (file == null) {
            return;
        }
        try {
            if (Files.isDirectory(file.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                String rfCommittedRawMode = readRfCommittedRawMode(file);
                SimUpgrade simUpgrade = RfMode.Companion;
                if (Intrinsics.areEqual(rfCommittedRawMode, "revert")) {
                    clearPersistedRfAiSummary(file);
                    return;
                }
                JSONArray jSONArray = new JSONArray();
                for (VivoRfUnprovisionedVolteSim vivoRfUnprovisionedVolteSim : persistedVivoRfAiSummary.vivoRfUnprovisionedVolteSims) {
                    jSONArray.put(new JSONObject().put("slot", vivoRfUnprovisionedVolteSim.slot).put("plmn", vivoRfUnprovisionedVolteSim.plmn).put("carrier", vivoRfUnprovisionedVolteSim.carrier).put("smsNumber", vivoRfUnprovisionedVolteSim.smsNumber).put("smsBody", vivoRfUnprovisionedVolteSim.smsBody));
                }
                JSONArray jSONArray2 = new JSONArray();
                for (VivoRfChatBubble vivoRfChatBubble : CollectionsKt.takeLast(24, persistedVivoRfAiSummary.vivoRfChatMessages)) {
                    jSONArray2.put(new JSONObject().put("role", vivoRfChatBubble.role).put("textVi", vivoRfChatBubble.textVi).put("round", vivoRfChatBubble.round));
                }
                int i = 1;
                JSONObject jSONObjectPut = new JSONObject().put("schema", 1).put("diagId", persistedVivoRfAiSummary.diagId).put("status", persistedVivoRfAiSummary.status);
                int i2 = persistedVivoRfAiSummary.round;
                if (i2 >= 1) {
                    i = i2;
                }
                String string = jSONObjectPut.put("round", i).put("vivoRfAiDiagSummary", persistedVivoRfAiSummary.vivoRfAiDiagSummary).put("vivoRfAiDiagRootCause", persistedVivoRfAiSummary.vivoRfAiDiagRootCause).put("vivoRfEscalationRecommended", persistedVivoRfAiSummary.vivoRfEscalationRecommended).put("canFollowUp", persistedVivoRfAiSummary.canFollowUp).put("followUpRemaining", persistedVivoRfAiSummary.followUpRemaining).put("rfTelemetryDegraded", persistedVivoRfAiSummary.rfTelemetryDegraded).put("noRebootRequired", persistedVivoRfAiSummary.noRebootRequired).put("recipeCalPlan", persistedVivoRfAiSummary.recipeCalPlan).put("vivoRfUnprovisionedVolteSims", jSONArray).put("vivoRfChatMessages", jSONArray2).toString();
                string.getClass();
                SimUpgrade simUpgrade2 = JobStore.Companion;
                atomic(new File(file, "vivo-rf-ai-summary.json"), string + "\n");
            }
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
    }

    public static void writePinnedRoot(File file, UeCatalog.KernelRoot kernelRoot) throws JSONException {
        file.getClass();
        File file2 = new File(file, "root.pin.json");
        String str = kernelRoot.versionMax;
        List list = kernelRoot.products;
        JSONObject jSONObjectPut = new JSONObject().put("id", kernelRoot.id).put("deviceId", kernelRoot.deviceId);
        String str2 = kernelRoot.region;
        if (str2 != null) {
            jSONObjectPut.put("region", str2);
        }
        if (!list.isEmpty()) {
            jSONObjectPut.put("products", new JSONArray((Collection) list));
        }
        jSONObjectPut.put("kernels", new JSONArray((Collection) kernelRoot.kernels));
        String str3 = kernelRoot.versionMin;
        if (str3 != null && str != null) {
            jSONObjectPut.put("versionMin", str3);
            jSONObjectPut.put("versionMax", str);
        }
        jSONObjectPut.put("rootKind", kernelRoot.rootKind);
        jSONObjectPut.put("rootSha256", kernelRoot.rootSha256);
        jSONObjectPut.put("needsMemfd", kernelRoot.needsMemfd);
        jSONObjectPut.put("maxBytes", kernelRoot.maxBytes);
        Integer num = kernelRoot.rootMinUptimeSeconds;
        if (num != null) {
            jSONObjectPut.put("rootMinUptimeSeconds", num.intValue());
        }
        Integer num2 = kernelRoot.rootSettleSeconds;
        if (num2 != null) {
            jSONObjectPut.put("rootSettleSeconds", num2.intValue());
        }
        String str4 = kernelRoot.n6WorkDir;
        if (str4 != null) {
            jSONObjectPut.put("n6WorkDir", str4);
        }
        String str5 = kernelRoot.n6SuPath;
        if (str5 != null) {
            jSONObjectPut.put("n6SuPath", str5);
        }
        if (kernelRoot.singleFirePerBoot) {
            jSONObjectPut.put("singleFirePerBoot", true);
        }
        ErrorCode$EnumUnboxingLocalUtility.m(file2, jSONObjectPut);
    }

    public static void writeRfMode(File file, RfMode rfMode) {
        file.getClass();
        rfMode.getClass();
        writeJsonSchema1Mode(file, ReversibleFlowSession.RF_LOCK_SPEC, rfMode.wire);
    }

    public static void writeTargetOem(File file, String str, Map map) {
        file.getClass();
        str.getClass();
        String string = StringsKt.trim(str).toString();
        Map map2 = VivoMarketSelection.LABELS;
        if (!VivoMarketSelection.isValidTargetOem(string, null, null)) {
            Util$$ExternalSyntheticLambda2.m("invalid_vivo_target_oem");
            return;
        }
        if (!map.values().contains(string)) {
            Util$$ExternalSyntheticLambda2.m("unknown_vivo_target_oem");
            return;
        }
        ReversibleFlowSession$Companion$WireLockSpec reversibleFlowSession$Companion$WireLockSpec = ReversibleFlowSession.TARGET_OEM_LOCK_SPEC;
        if (!canMutateWire(file, reversibleFlowSession$Companion$WireLockSpec)) {
            Util$$ExternalSyntheticLambda2.m$1((Object) reversibleFlowSession$Companion$WireLockSpec.lockedError);
        } else {
            SimUpgrade simUpgrade = JobStore.Companion;
            atomic(new File(file, "vivo_target_oem.txt"), string.concat("\n"));
        }
    }

    public static void writeZaloAudioMode(File file, ZaloAudioMode zaloAudioMode) {
        file.getClass();
        writeJsonSchema1Mode(file, ReversibleFlowSession.ZALO_LOCK_SPEC, zaloAudioMode.wire);
    }

    public boolean canRefreshSource(File file) {
        Object objCreateFailure;
        file.getClass();
        boolean z = false;
        try {
            requirePreloadUpgradeReady(file, false, null);
            requireObserverRefreshReady$default(this, file, null, 14);
            List listListOf = UnsignedKt.listOf((Object[]) new String[]{"service.json", "root.requested", "reboot.pending", "preload-upgrade.json"});
            if (!listListOf.isEmpty()) {
                Iterator it = listListOf.iterator();
                do {
                    if (!it.hasNext()) {
                        z = true;
                        break;
                    }
                } while (Files.notExists(new File(file, (String) it.next()).toPath(), LinkOption.NOFOLLOW_LINKS));
            } else {
                z = true;
                break;
            }
            objCreateFailure = Boolean.valueOf(z);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        Object obj = Boolean.FALSE;
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = obj;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:166|76|77|162|78|79|(1:82)|81|173) */
    /* JADX WARN: Code duplicated, block: B:100:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:107:0x0407  */
    /* JADX WARN: Code duplicated, block: B:109:0x0420  */
    /* JADX WARN: Code duplicated, block: B:112:0x0458  */
    /* JADX WARN: Code duplicated, block: B:114:0x0474 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:115:0x0475  */
    /* JADX WARN: Code duplicated, block: B:116:0x0477 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:131:0x053c  */
    /* JADX WARN: Code duplicated, block: B:132:0x053f  */
    /* JADX WARN: Code duplicated, block: B:134:0x0548 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:135:0x0549 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:136:0x054b  */
    /* JADX WARN: Code duplicated, block: B:138:0x0562  */
    /* JADX WARN: Code duplicated, block: B:142:0x0584  */
    /* JADX WARN: Code duplicated, block: B:144:0x0591  */
    /* JADX WARN: Code duplicated, block: B:151:0x05df  */
    /* JADX WARN: Code duplicated, block: B:153:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:155:0x0618  */
    /* JADX WARN: Code duplicated, block: B:158:0x0625  */
    /* JADX WARN: Code duplicated, block: B:166:0x0321 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x03e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x03e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:? A[LOOP:0: B:98:0x03d3->B:171:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x021e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x021f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0226  */
    /* JADX WARN: Code duplicated, block: B:37:0x022e  */
    /* JADX WARN: Code duplicated, block: B:40:0x024c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0268  */
    /* JADX WARN: Code duplicated, block: B:44:0x0274  */
    /* JADX WARN: Code duplicated, block: B:48:0x029c  */
    /* JADX WARN: Code duplicated, block: B:50:0x02a7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:53:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:57:0x02d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:60:0x02df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:63:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:65:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:68:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:71:0x0300  */
    /* JADX WARN: Code duplicated, block: B:72:0x0305  */
    /* JADX WARN: Code duplicated, block: B:74:0x030a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:82:0x0355 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:93:0x0396  */
    /* JADX WARN: Code duplicated, block: B:95:0x03be  */
    /* JADX WARN: Code duplicated, block: B:97:0x03c2  */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0356, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0357, code lost:
    
        r7 = r19;
        r25 = r12;
        r12 = r6;
        r6 = r15;
        r15 = r25;
        r25 = r1;
        r26 = r5;
        r19 = r8;
        r1 = r14;
        r5 = 0;
        r8 = r3;
        r14 = r4;
        r4 = 0;
        r10 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x036b, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x036c, code lost:
    
        r7 = r19;
        r19 = r8;
        r25 = r10;
        r20 = r14;
        r21 = r15;
        r8 = r3;
        r14 = r4;
        r10 = r5;
        r15 = r12;
        r4 = 0;
        r5 = 0;
        r3 = r2;
        r12 = r6;
        r2 = r1;
        r6 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0382, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0383, code lost:
    
        r3 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0386, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0387, code lost:
    
        r3 = r25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r10v33 */
    /* JADX WARN: Type inference failed for: r10v36, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r10v38 */
    /* JADX WARN: Type inference failed for: r10v40 */
    /* JADX WARN: Type inference failed for: r10v42 */
    /* JADX WARN: Type inference failed for: r10v43 */
    /* JADX WARN: Type inference failed for: r10v44 */
    /* JADX WARN: Type inference failed for: r10v45 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v30, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r11v34, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r11v37 */
    /* JADX WARN: Type inference failed for: r11v44 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v14, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v31 */
    /* JADX WARN: Type inference failed for: r15v32 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r25v20 */
    /* JADX WARN: Type inference failed for: r25v25 */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r28v0, types: [com.xuannguyen.cmtoppo.core.ShellBroker$connect$3$3, kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r8v39 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v6, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:151:0x05df -> B:152:0x05e9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:153:0x05fb -> B:154:0x060c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object connectWithRetry(java.lang.Integer r25, com.xuannguyen.cmtoppo.core.ShellBroker$$ExternalSyntheticLambda1 r26, com.xuannguyen.cmtoppo.core.ShellBroker$connect$3$2 r27, com.xuannguyen.cmtoppo.core.ShellBroker$connect$3$3 r28, com.xuannguyen.cmtoppo.core.ShellBroker$connect$3$4 r29, com.xuannguyen.cmtoppo.core.RootLog$$ExternalSyntheticLambda0 r30, com.xuannguyen.cmtoppo.core.ShellBroker$connect$3$3 r31, com.xuannguyen.cmtoppo.core.ShellConnectPolicy$connectWithRetry$2 r32, kotlin.coroutines.jvm.internal.ContinuationImpl r33) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 1614
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.core.SimUpgrade.connectWithRetry(java.lang.Integer, com.xuannguyen.cmtoppo.core.ShellBroker$$ExternalSyntheticLambda1, com.xuannguyen.cmtoppo.core.ShellBroker$connect$3$2, com.xuannguyen.cmtoppo.core.ShellBroker$connect$3$3, com.xuannguyen.cmtoppo.core.ShellBroker$connect$3$4, com.xuannguyen.cmtoppo.core.RootLog$$ExternalSyntheticLambda0, com.xuannguyen.cmtoppo.core.ShellBroker$connect$3$3, com.xuannguyen.cmtoppo.core.ShellConnectPolicy$connectWithRetry$2, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public synchronized String proof(String str, String str2, String str3, boolean z) {
        PrivateKey privateKey;
        String string;
        str3.getClass();
        if (Process.myUid() != 2000) {
            throw new IllegalStateException("RECOVERY_SHELL_REQUIRED");
        }
        Pattern patternCompile = Pattern.compile("[a-f0-9]{64}");
        patternCompile.getClass();
        if (patternCompile.matcher(str).matches()) {
            Charset charset = Charsets.UTF_8;
            byte[] bytes = str2.getBytes(charset);
            bytes.getClass();
            if (bytes.length <= 4096) {
                JSONArray jSONArray = new JSONArray(str2);
                if (jSONArray.length() == 9) {
                    if (Intrinsics.areEqual(jSONArray.getString(0), "CMT_RECOVERY_1") && ArraysKt.toSet(new String[]{"recovery-enroll", "recovery-restore", "session-create"}).contains(jSONArray.getString(1))) {
                        String string2 = jSONArray.getString(2);
                        string2.getClass();
                        Pattern patternCompile2 = Pattern.compile("[a-f0-9-]{36}");
                        patternCompile2.getClass();
                        if (patternCompile2.matcher(string2).matches() && Intrinsics.areEqual(jSONArray.getString(3), str) && Intrinsics.areEqual(jSONArray.getString(4), str3)) {
                            String string3 = jSONArray.getString(5);
                            string3.getClass();
                            Pattern patternCompile3 = Pattern.compile("v2_[a-z0-9_]{1,76}");
                            patternCompile3.getClass();
                            if (patternCompile3.matcher(string3).matches()) {
                                String string4 = jSONArray.getString(6);
                                string4.getClass();
                                Pattern patternCompile4 = Pattern.compile("[a-f0-9]{64}");
                                patternCompile4.getClass();
                                if (patternCompile4.matcher(string4).matches()) {
                                    String string5 = jSONArray.getString(7);
                                    string5.getClass();
                                    Pattern patternCompile5 = Pattern.compile("[a-f0-9-]{36}");
                                    patternCompile5.getClass();
                                    if (patternCompile5.matcher(string5).matches()) {
                                        String string6 = jSONArray.getString(8);
                                        string6.getClass();
                                        Pattern patternCompile6 = Pattern.compile("[a-f0-9]{64}");
                                        patternCompile6.getClass();
                                        if (patternCompile6.matcher(string6).matches()) {
                                            Path pathOf = Path.of("/data/local/tmp/.com.devsync.app.access-recovery.v1.lock", new String[0]);
                                            FileChannel fileChannelOpen = FileChannel.open(pathOf, StandardOpenOption.CREATE, StandardOpenOption.WRITE, LinkOption.NOFOLLOW_LINKS);
                                            try {
                                                Files.setPosixFilePermissions(pathOf, ArraysKt.toSet(new PosixFilePermission[]{PosixFilePermission.OWNER_READ, PosixFilePermission.OWNER_WRITE}));
                                                FileLock fileLockLock = fileChannelOpen.lock();
                                                try {
                                                    KeyStore keyStoreStore = store();
                                                    if (keyStoreStore.containsAlias("com.devsync.app.access-recovery.v1")) {
                                                        Key key = keyStoreStore.getKey("com.devsync.app.access-recovery.v1", null);
                                                        key.getClass();
                                                        privateKey = (PrivateKey) key;
                                                        if (ArraysKt.toSet(new Integer[]{1, 2}).contains(Integer.valueOf(((KeyInfo) KeyFactory.getInstance("EC", "AndroidKeyStore").getKeySpec(privateKey, KeyInfo.class)).getSecurityLevel())) || privateKey.getEncoded() != null) {
                                                            throw new IllegalStateException("RECOVERY_HARDWARE_REQUIRED");
                                                        }
                                                        Certificate[] certificateChain = keyStoreStore.getCertificateChain("com.devsync.app.access-recovery.v1");
                                                        int length = certificateChain.length;
                                                        if (2 > length || length >= 9) {
                                                            throw new IllegalStateException("RECOVERY_ATTESTATION_REQUIRED");
                                                        }
                                                        byte[] encoded = certificateChain[0].getPublicKey().getEncoded();
                                                        Signature signature = Signature.getInstance("SHA256withECDSA");
                                                        signature.initSign(privateKey);
                                                        byte[] bytes2 = str2.getBytes(charset);
                                                        bytes2.getClass();
                                                        signature.update(bytes2);
                                                        byte[] bArrSign = signature.sign();
                                                        JSONObject jSONObjectPut = new JSONObject().put("available", true).put("version", 1);
                                                        encoded.getClass();
                                                        JSONObject jSONObjectPut2 = jSONObjectPut.put("keyId", RomProfileKt.sha256(encoded)).put("publicKey", Base64.getEncoder().encodeToString(encoded));
                                                        ArrayList arrayList = new ArrayList(certificateChain.length);
                                                        for (Certificate certificate : certificateChain) {
                                                            arrayList.add(Base64.getEncoder().encodeToString(certificate.getEncoded()));
                                                        }
                                                        string = jSONObjectPut2.put("certificates", new JSONArray((Collection) arrayList)).put("message", str2).put("signature", Base64.getEncoder().encodeToString(bArrSign)).toString();
                                                        string.getClass();
                                                        byte[] bytes3 = string.getBytes(Charsets.UTF_8);
                                                        bytes3.getClass();
                                                        if (bytes3.length > 32768) {
                                                            throw new IllegalStateException("Check failed.");
                                                        }
                                                    } else {
                                                        if (z) {
                                                            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC", "AndroidKeyStore");
                                                            KeyGenParameterSpec.Builder digests = new KeyGenParameterSpec.Builder("com.devsync.app.access-recovery.v1", 12).setAlgorithmParameterSpec(new ECGenParameterSpec("secp256r1")).setDigests("SHA-256");
                                                            byte[] bytes4 = str.getBytes(charset);
                                                            bytes4.getClass();
                                                            keyPairGenerator.initialize(digests.setAttestationChallenge(bytes4).build());
                                                            keyPairGenerator.generateKeyPair();
                                                            Key key2 = keyStoreStore.getKey("com.devsync.app.access-recovery.v1", null);
                                                            key2.getClass();
                                                            privateKey = (PrivateKey) key2;
                                                            if (ArraysKt.toSet(new Integer[]{1, 2}).contains(Integer.valueOf(((KeyInfo) KeyFactory.getInstance("EC", "AndroidKeyStore").getKeySpec(privateKey, KeyInfo.class)).getSecurityLevel()))) {
                                                            }
                                                            throw new IllegalStateException("RECOVERY_HARDWARE_REQUIRED");
                                                        }
                                                        string = new JSONObject().put("available", false).toString();
                                                        string.getClass();
                                                    }
                                                    ResultKt.closeFinally(fileLockLock, (Throwable) null);
                                                    fileChannelOpen.close();
                                                } catch (Throwable th) {
                                                    try {
                                                        throw th;
                                                    } catch (Throwable th2) {
                                                        ResultKt.closeFinally(fileLockLock, th);
                                                        throw th2;
                                                    }
                                                }
                                            } catch (Throwable th3) {
                                                try {
                                                    throw th3;
                                                } catch (Throwable th4) {
                                                    ResultKt.closeFinally(fileChannelOpen, th3);
                                                    throw th4;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                throw new IllegalArgumentException("RECOVERY_PROOF_INVALID");
            }
        }
        throw new IllegalArgumentException("Failed requirement.");
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object requestOnce(Object obj, MainViewModel$ensureRoot$2$recovered$1 mainViewModel$ensureRoot$2$recovered$1, UiTextKt$$ExternalSyntheticLambda0 uiTextKt$$ExternalSyntheticLambda0, MainViewModel$ensureRoot$2$recovered$3 mainViewModel$ensureRoot$2$recovered$3, MainActivityKt$App$4$1 mainActivityKt$App$4$1, ContinuationImpl continuationImpl) throws Exception {
        RootChannelRecovery$requestOnce$1 rootChannelRecovery$requestOnce$1;
        Exception exc;
        Function2 function2;
        Object obj2;
        Exception exc2;
        if (continuationImpl instanceof RootChannelRecovery$requestOnce$1) {
            rootChannelRecovery$requestOnce$1 = (RootChannelRecovery$requestOnce$1) continuationImpl;
            int i = rootChannelRecovery$requestOnce$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                rootChannelRecovery$requestOnce$1.label = i - Integer.MIN_VALUE;
            } else {
                rootChannelRecovery$requestOnce$1 = new RootChannelRecovery$requestOnce$1(this, continuationImpl);
            }
        } else {
            rootChannelRecovery$requestOnce$1 = new RootChannelRecovery$requestOnce$1(this, continuationImpl);
        }
        Object obj3 = rootChannelRecovery$requestOnce$1.result;
        Object obj4 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = rootChannelRecovery$requestOnce$1.label;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    Function2 function3 = rootChannelRecovery$requestOnce$1.L$4;
                    MainViewModel$ensureRoot$2$recovered$3 mainViewModel$ensureRoot$2$recovered$4 = rootChannelRecovery$requestOnce$1.L$3;
                    UiTextKt$$ExternalSyntheticLambda0 uiTextKt$$ExternalSyntheticLambda1 = rootChannelRecovery$requestOnce$1.L$2;
                    Object obj5 = rootChannelRecovery$requestOnce$1.L$0;
                    ResultKt.throwOnFailure(obj3);
                    return obj5;
                }
                if (i2 == 2) {
                    exc = rootChannelRecovery$requestOnce$1.L$5;
                    function2 = rootChannelRecovery$requestOnce$1.L$4;
                    ResultKt.throwOnFailure(obj3);
                    rootChannelRecovery$requestOnce$1.L$0 = null;
                    rootChannelRecovery$requestOnce$1.L$2 = null;
                    rootChannelRecovery$requestOnce$1.L$3 = null;
                    rootChannelRecovery$requestOnce$1.L$4 = null;
                    rootChannelRecovery$requestOnce$1.L$5 = exc;
                    rootChannelRecovery$requestOnce$1.L$6 = obj3;
                    rootChannelRecovery$requestOnce$1.label = 3;
                    Object objInvoke = function2.invoke(obj3, rootChannelRecovery$requestOnce$1);
                    if (objInvoke != obj4) {
                        Exception exc3 = exc;
                        obj2 = obj3;
                        obj3 = objInvoke;
                        exc2 = exc3;
                    }
                } else {
                    if (i2 != 3) {
                        Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = rootChannelRecovery$requestOnce$1.L$6;
                    exc2 = rootChannelRecovery$requestOnce$1.L$5;
                    ResultKt.throwOnFailure(obj3);
                }
                if (((Boolean) obj3).booleanValue()) {
                    return obj2;
                }
                throw exc2;
            }
            ResultKt.throwOnFailure(obj3);
            rootChannelRecovery$requestOnce$1.L$0 = obj;
            rootChannelRecovery$requestOnce$1.L$2 = uiTextKt$$ExternalSyntheticLambda0;
            rootChannelRecovery$requestOnce$1.L$3 = mainViewModel$ensureRoot$2$recovered$3;
            rootChannelRecovery$requestOnce$1.L$4 = mainActivityKt$App$4$1;
            rootChannelRecovery$requestOnce$1.label = 1;
            mainViewModel$ensureRoot$2$recovered$1.invoke(obj, rootChannelRecovery$requestOnce$1);
            if (Unit.INSTANCE != obj4) {
                return obj;
            }
        } catch (Exception e) {
            if (!((Boolean) uiTextKt$$ExternalSyntheticLambda0.invoke(e)).booleanValue()) {
                throw e;
            }
            rootChannelRecovery$requestOnce$1.L$0 = null;
            rootChannelRecovery$requestOnce$1.L$2 = null;
            rootChannelRecovery$requestOnce$1.L$3 = null;
            rootChannelRecovery$requestOnce$1.L$4 = mainActivityKt$App$4$1;
            rootChannelRecovery$requestOnce$1.L$5 = e;
            rootChannelRecovery$requestOnce$1.label = 2;
            Object objInvoke2 = mainViewModel$ensureRoot$2$recovered$3.invoke(rootChannelRecovery$requestOnce$1);
            if (objInvoke2 != obj4) {
                exc = e;
                obj3 = objInvoke2;
                function2 = mainActivityKt$App$4$1;
            }
            return obj4;
        }
        return obj4;
    }

    public void requirePreloadUpgradeReady(File file, boolean z, JSONObject jSONObject) {
        file.getClass();
        HistoricalSessionPolicy historicalSessionPolicy = HistoricalSessionPolicy.INSTANCE;
        if (jSONObject != null && jSONObject.optInt("schema") == 2 && Intrinsics.areEqual(jSONObject.optString("session"), "4e0ebb8e-e566-488d-a872-2c817b0a3f15") && Intrinsics.areEqual(jSONObject.optString("archiveSha256"), "e615f42634d97715b83920b5339e34b55e7bc0884cbc03a436020bde27da4c25")) {
            if (z) {
                requireObserverRefreshReady$default(this, file, jSONObject, 12);
                return;
            } else {
                Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                return;
            }
        }
        if (Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file, "identity.wire"), LinkOption.NOFOLLOW_LINKS)) {
            requireUnstartedJob$default(file, z, jSONObject, 56);
        } else {
            Util$$ExternalSyntheticLambda2.m("Session identity already staged; keep its pinned profile");
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00d5  */
    public boolean unstartedReplaceableOrderDraft(File file) {
        Object objCreateFailure;
        boolean z;
        file.getClass();
        try {
            File file2 = new File(file, "service.json");
            if (Files.isRegularFile(file2.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                long length = file2.length();
                if (1 <= length && length < 65537) {
                    JSONObject jSONObject = new JSONObject(FilesKt.readText(file2, Charsets.UTF_8));
                    if (jSONObject.optBoolean("runIssued", false)) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("request");
                    String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("state") : null;
                    String str = "";
                    if (strOptString == null) {
                        strOptString = "";
                    }
                    if (ArraysKt.toSet(new String[]{"PENDING", "APPROVED"}).contains(strOptString)) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("usdtClaim");
                    String strOptString2 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("state") : null;
                    if (strOptString2 != null) {
                        str = strOptString2;
                    }
                    if (str.equals("PENDING")) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    String strOptString3 = jSONObject.optString("state");
                    String strOptString4 = jSONObject.optString("source");
                    long jOptLong = jSONObject.optLong("amount", -1L);
                    String strOptString5 = jSONObject.optString("discountReason");
                    if (ArraysKt.toSet(new String[]{"PAYMENT", "USDT"}).contains(strOptString4) && ArraysKt.toSet(new String[]{"PENDING", "EXPIRED"}).contains(strOptString3)) {
                        if (!jSONObject.isNull("accessGrantId")) {
                            String strOptString6 = jSONObject.optString("accessGrantId");
                            strOptString6.getClass();
                            if (!StringsKt.isBlank(strOptString6)) {
                                z = false;
                            }
                        }
                        z = true;
                    } else {
                        z = false;
                    }
                    boolean z2 = jOptLong == 0 && Intrinsics.areEqual(strOptString5, "prior_activation_free") && ArraysKt.toSet(new String[]{"PENDING", "ACTIVE", "EXPIRED"}).contains(strOptString3);
                    if (!z && !z2) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    List listListOf = UnsignedKt.listOf((Object[]) new String[]{"wipe.authorized", "reboot.pending", "preload-upgrade.json"});
                    if (!listListOf.isEmpty()) {
                        Iterator it = listListOf.iterator();
                        while (it.hasNext()) {
                            if (!Files.notExists(new File(file, (String) it.next()).toPath(), LinkOption.NOFOLLOW_LINKS)) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                        }
                    }
                    if (z2) {
                        requireObserverRefreshReady$default(this, file, null, 6);
                        requireUnstartedJob$default(file, true, null, 60);
                    } else {
                        if (!Files.notExists(new File(file, "root.requested").toPath(), LinkOption.NOFOLLOW_LINKS)) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        requireUnstartedJob$default(file, false, null, 60);
                    }
                    objCreateFailure = Boolean.TRUE;
                    Object obj = Boolean.FALSE;
                    if (objCreateFailure instanceof Result.Failure) {
                        objCreateFailure = obj;
                    }
                    return ((Boolean) objCreateFailure).booleanValue();
                }
            }
            throw new IllegalArgumentException("Failed requirement.");
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v2, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r12v3, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r19v0, types: [com.xuannguyen.cmtoppo.MainViewModel$bridge$17$1, kotlin.jvm.functions.Function1] */
    public Object withWritableShellBridge(String str, MainViewModel.AnonymousClass17.AnonymousClass1 anonymousClass1, MainViewModel$$ExternalSyntheticLambda4 mainViewModel$$ExternalSyntheticLambda4, MainViewModel$$ExternalSyntheticLambda31 mainViewModel$$ExternalSyntheticLambda31, Function1 function1, Continuation continuation) throws Exception {
        KeepCompletion$withWritableShellBridge$1 keepCompletion$withWritableShellBridge$1;
        ?? r12;
        Object obj;
        String str2;
        Function1 function2;
        Function0 function0;
        Function2 function3;
        IShellBridge iShellBridge;
        Object objCreateFailure;
        boolean zBooleanValue;
        Function2 function4;
        Function1 function5;
        boolean z;
        ?? r13;
        boolean z2;
        Function1 function6;
        Function2 function7;
        String str3;
        Function1 function8;
        Function2 function9;
        String str4;
        ?? r14;
        if (continuation instanceof KeepCompletion$withWritableShellBridge$1) {
            keepCompletion$withWritableShellBridge$1 = (KeepCompletion$withWritableShellBridge$1) continuation;
            int i = keepCompletion$withWritableShellBridge$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                keepCompletion$withWritableShellBridge$1.label = i - Integer.MIN_VALUE;
            } else {
                keepCompletion$withWritableShellBridge$1 = new KeepCompletion$withWritableShellBridge$1(this, continuation);
            }
        } else {
            keepCompletion$withWritableShellBridge$1 = new KeepCompletion$withWritableShellBridge$1(this, continuation);
        }
        Object obj2 = keepCompletion$withWritableShellBridge$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = keepCompletion$withWritableShellBridge$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj2);
                keepCompletion$withWritableShellBridge$1.L$0 = str;
                keepCompletion$withWritableShellBridge$1.L$1 = anonymousClass1;
                keepCompletion$withWritableShellBridge$1.L$2 = mainViewModel$$ExternalSyntheticLambda4;
                keepCompletion$withWritableShellBridge$1.L$3 = mainViewModel$$ExternalSyntheticLambda31;
                keepCompletion$withWritableShellBridge$1.L$4 = function1;
                keepCompletion$withWritableShellBridge$1.label = 1;
                Object objInvoke = anonymousClass1.invoke(keepCompletion$withWritableShellBridge$1);
                if (objInvoke != coroutineSingletons) {
                    r12 = anonymousClass1;
                    obj = objInvoke;
                    str2 = str;
                    function2 = function1;
                    function0 = mainViewModel$$ExternalSyntheticLambda4;
                    function3 = mainViewModel$$ExternalSyntheticLambda31;
                }
                return coroutineSingletons;
            }
            if (i2 == 1) {
                Function1 function10 = keepCompletion$withWritableShellBridge$1.L$4;
                function3 = keepCompletion$withWritableShellBridge$1.L$3;
                function0 = keepCompletion$withWritableShellBridge$1.L$2;
                Function1 function11 = keepCompletion$withWritableShellBridge$1.L$1;
                str2 = keepCompletion$withWritableShellBridge$1.L$0;
                ResultKt.throwOnFailure(obj2);
                function2 = function10;
                obj = obj2;
                r12 = function11;
            } else {
                if (i2 != 2) {
                    if (i2 == 3) {
                        function8 = keepCompletion$withWritableShellBridge$1.L$4;
                        function9 = keepCompletion$withWritableShellBridge$1.L$3;
                        str4 = keepCompletion$withWritableShellBridge$1.L$0;
                        ResultKt.throwOnFailure(obj2);
                        IShellBridge iShellBridge2 = (IShellBridge) obj2;
                        function9.invoke(iShellBridge2, str4);
                        return function8.invoke(iShellBridge2);
                    }
                    if (i2 != 4) {
                        Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    function6 = keepCompletion$withWritableShellBridge$1.L$4;
                    function7 = keepCompletion$withWritableShellBridge$1.L$3;
                    str3 = keepCompletion$withWritableShellBridge$1.L$0;
                    ResultKt.throwOnFailure(obj2);
                    IShellBridge iShellBridge3 = (IShellBridge) obj2;
                    function7.invoke(iShellBridge3, str3);
                    return function6.invoke(iShellBridge3);
                }
                z = keepCompletion$withWritableShellBridge$1.Z$0;
                function5 = keepCompletion$withWritableShellBridge$1.L$4;
                function4 = keepCompletion$withWritableShellBridge$1.L$3;
                function0 = keepCompletion$withWritableShellBridge$1.L$2;
                Function1 function12 = keepCompletion$withWritableShellBridge$1.L$1;
                str2 = keepCompletion$withWritableShellBridge$1.L$0;
                ResultKt.throwOnFailure(obj2);
                r14 = function12;
                iShellBridge = (IShellBridge) obj2;
                zBooleanValue = z;
                function2 = function5;
                function3 = function4;
                r13 = r14;
                try {
                    function3.invoke(iShellBridge, str2);
                    try {
                        return function2.invoke(iShellBridge);
                    } catch (Exception e) {
                        e = e;
                        z2 = true;
                        if (e instanceof CancellationException) {
                            throw e;
                        }
                        Iterator it = SequencesKt.generateSequence(e, new RomArchive$$ExternalSyntheticLambda2((byte) 8)).iterator();
                        while (it.hasNext()) {
                            String message = ((Throwable) it.next()).getMessage();
                            if (message == null) {
                                message = "";
                            }
                            if (StringsKt.contains(message, "CMT_WORKER_OBSERVER_READ_ONLY", false) || StringsKt.contains(message, "CMT_BOOT_CHECK_READ_ONLY", false) || StringsKt.contains(message, "CMT_BOOT_DIAGNOSTIC_READ_ONLY", false)) {
                                try {
                                    iShellBridge.destroy();
                                } catch (Throwable th) {
                                    ResultKt.createFailure(th);
                                }
                                function0.invoke();
                                keepCompletion$withWritableShellBridge$1.L$0 = str2;
                                keepCompletion$withWritableShellBridge$1.L$1 = null;
                                keepCompletion$withWritableShellBridge$1.L$2 = null;
                                keepCompletion$withWritableShellBridge$1.L$3 = function3;
                                keepCompletion$withWritableShellBridge$1.L$4 = function2;
                                keepCompletion$withWritableShellBridge$1.Z$0 = zBooleanValue;
                                keepCompletion$withWritableShellBridge$1.label = 3;
                                Object objInvoke2 = r13.invoke(keepCompletion$withWritableShellBridge$1);
                                if (objInvoke2 != coroutineSingletons) {
                                    Function1 function13 = function2;
                                    obj2 = objInvoke2;
                                    function8 = function13;
                                    function9 = function3;
                                    str4 = str2;
                                    IShellBridge iShellBridge4 = (IShellBridge) obj2;
                                    function9.invoke(iShellBridge4, str4);
                                    return function8.invoke(iShellBridge4);
                                }
                                return coroutineSingletons;
                            }
                        }
                        if (z2 || !(e instanceof DeadObjectException)) {
                            throw e;
                        }
                        function0.invoke();
                        keepCompletion$withWritableShellBridge$1.L$0 = str2;
                        keepCompletion$withWritableShellBridge$1.L$1 = null;
                        keepCompletion$withWritableShellBridge$1.L$2 = null;
                        keepCompletion$withWritableShellBridge$1.L$3 = function3;
                        keepCompletion$withWritableShellBridge$1.L$4 = function2;
                        keepCompletion$withWritableShellBridge$1.Z$0 = zBooleanValue;
                        keepCompletion$withWritableShellBridge$1.label = 4;
                        Object objInvoke3 = r13.invoke(keepCompletion$withWritableShellBridge$1);
                        if (objInvoke3 != coroutineSingletons) {
                            Function1 function14 = function2;
                            obj2 = objInvoke3;
                            function6 = function14;
                            function7 = function3;
                            str3 = str2;
                            IShellBridge iShellBridge5 = (IShellBridge) obj2;
                            function7.invoke(iShellBridge5, str3);
                            return function6.invoke(iShellBridge5);
                        }
                        return coroutineSingletons;
                    }
                } catch (Exception e2) {
                    e = e2;
                    z2 = false;
                }
            }
            JSONObject jSONObject = new JSONObject(iShellBridge.identity());
            objCreateFailure = Boolean.valueOf(jSONObject.optBoolean("readOnlyObserver", false) || ArraysKt.toSet(new String[]{"observe-worker", "boot-check"}).contains(jSONObject.optString("deployedPhase")));
        } catch (Throwable th2) {
            objCreateFailure = ResultKt.createFailure(th2);
        }
        iShellBridge = (IShellBridge) obj;
        Object obj3 = Boolean.FALSE;
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = obj3;
        }
        zBooleanValue = ((Boolean) objCreateFailure).booleanValue();
        r13 = r12;
        if (!zBooleanValue) {
            function3.invoke(iShellBridge, str2);
            return function2.invoke(iShellBridge);
        }
        try {
            iShellBridge.destroy();
        } catch (Throwable th3) {
            ResultKt.createFailure(th3);
        }
        function0.invoke();
        keepCompletion$withWritableShellBridge$1.L$0 = str2;
        keepCompletion$withWritableShellBridge$1.L$1 = r12;
        keepCompletion$withWritableShellBridge$1.L$2 = function0;
        keepCompletion$withWritableShellBridge$1.L$3 = function3;
        keepCompletion$withWritableShellBridge$1.L$4 = function2;
        keepCompletion$withWritableShellBridge$1.Z$0 = zBooleanValue;
        keepCompletion$withWritableShellBridge$1.label = 2;
        Object objInvoke4 = r12.invoke(keepCompletion$withWritableShellBridge$1);
        if (objInvoke4 != coroutineSingletons) {
            function4 = function3;
            function5 = function2;
            obj2 = objInvoke4;
            z = zBooleanValue;
            r14 = r12;
            iShellBridge = (IShellBridge) obj2;
            zBooleanValue = z;
            function2 = function5;
            function3 = function4;
            r13 = r14;
            function3.invoke(iShellBridge, str2);
            return function2.invoke(iShellBridge);
        }
        return coroutineSingletons;
    }

    public static CnCameraMode fromWire(String str) {
        String lowerCase;
        String string;
        Object obj = null;
        if (str == null || (string = StringsKt.trim(str).toString()) == null) {
            lowerCase = null;
        } else {
            lowerCase = string.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        }
        if (lowerCase == null) {
            lowerCase = "";
        }
        EnumEntriesList enumEntriesList = CnCameraMode.$ENTRIES;
        enumEntriesList.getClass();
        ArrayIterator arrayIterator = new ArrayIterator(enumEntriesList);
        while (arrayIterator.hasNext()) {
            Object next = arrayIterator.next();
            if (((CnCameraMode) next).wire.equals(lowerCase)) {
                obj = next;
                break;
            }
        }
        return (CnCameraMode) obj;
    }

    /* JADX INFO: renamed from: fromWire, reason: collision with other method in class */
    public static ZaloAudioMode m670fromWire(String str) {
        String lowerCase;
        String string;
        Object obj = null;
        if (str == null || (string = StringsKt.trim(str).toString()) == null) {
            lowerCase = null;
        } else {
            lowerCase = string.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        }
        if (lowerCase == null) {
            lowerCase = "";
        }
        EnumEntriesList enumEntriesList = ZaloAudioMode.$ENTRIES;
        enumEntriesList.getClass();
        ArrayIterator arrayIterator = new ArrayIterator(enumEntriesList);
        while (arrayIterator.hasNext()) {
            Object next = arrayIterator.next();
            if (((ZaloAudioMode) next).wire.equals(lowerCase)) {
                obj = next;
                break;
            }
        }
        return (ZaloAudioMode) obj;
    }

    public static void atomic(File file, String str) {
        file.getClass();
        str.getClass();
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        bytes.getClass();
        atomic(file, bytes);
    }

    public static JSONObject collect(int i) throws IllegalAccessException, JSONException, ClassNotFoundException, ErrnoException, InvocationTargetException {
        StructStat structStatLstat;
        if (10 <= i && i < 995) {
            Class<?> cls = Class.forName("com.oplus.multiuser.OplusMultiUserManager");
            Object objInvoke = cls.getMethod("getInstance", null).invoke(null, null);
            Object objInvoke2 = cls.getMethod("getMultiSystemUserId", null).invoke(objInvoke, null);
            objInvoke2.getClass();
            int iIntValue = ((Integer) objInvoke2).intValue();
            Object objInvoke3 = cls.getMethod("isMultiSystemUserId", Integer.TYPE).invoke(objInvoke, Integer.valueOf(i));
            objInvoke3.getClass();
            boolean zBooleanValue = ((Boolean) objInvoke3).booleanValue();
            if (iIntValue == i && zBooleanValue) {
                JSONArray jSONArray = new JSONArray();
                for (String str : UnsignedKt.listOf((Object[]) new String[]{ObjectListKt$$ExternalSyntheticOutline0.m(i, "/data/user_de/"), ObjectListKt$$ExternalSyntheticOutline0.m(i, "/data/system_de/")})) {
                    try {
                        structStatLstat = Os.lstat(str);
                    } catch (ErrnoException e) {
                        if (e.errno != OsConstants.ENOENT) {
                            throw e;
                        }
                        structStatLstat = null;
                    }
                    if (structStatLstat != null && OsConstants.S_ISDIR(structStatLstat.st_mode)) {
                        jSONArray.put(new JSONArray((Collection) UnsignedKt.listOf(str, Long.valueOf(structStatLstat.st_ino), Integer.valueOf(structStatLstat.st_mode), Integer.valueOf(structStatLstat.st_uid), Integer.valueOf(structStatLstat.st_gid))));
                    } else {
                        Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_SYSTEM_SPACE_STORAGE");
                        return null;
                    }
                }
                JSONObject jSONObjectPut = new JSONObject().put("designated", iIntValue).put("confirmed", zBooleanValue);
                String string = jSONArray.toString();
                string.getClass();
                byte[] bytes = string.getBytes(Charsets.UTF_8);
                bytes.getClass();
                JSONObject jSONObjectPut2 = jSONObjectPut.put("storageSha256", RomProfileKt.sha256(bytes));
                jSONObjectPut2.getClass();
                return jSONObjectPut2;
            }
            Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_SYSTEM_SPACE_IDENTITY");
            return null;
        }
        Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_SYSTEM_SPACE_IDENTITY");
        return null;
    }
}
