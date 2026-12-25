package com.xuannguyen.cmtoppo.core;

import android.os.SystemClock;
import android.system.Os;
import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.text.MultiParagraph$$ExternalSyntheticLambda0;
import androidx.core.os.BundleKt;
import androidx.tracing.Trace;
import com.xuannguyen.cmtoppo.ErrorState;
import com.xuannguyen.cmtoppo.MainActivityKt$App$11$1$2$6$1;
import com.xuannguyen.cmtoppo.MainViewModel$$ExternalSyntheticLambda3;
import com.xuannguyen.cmtoppo.lab.RemoteLabController$$ExternalSyntheticLambda7;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.lang.invoke.VarHandle;
import java.net.SocketTimeoutException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.UnsignedKt;
import kotlin.collections.AbstractMap$$ExternalSyntheticLambda0;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.ReversedListReadOnly;
import kotlin.collections.builders.ListBuilder;
import kotlin.io.FilesKt;
import kotlin.io.LinesSequence;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.EmptySequence;
import kotlin.sequences.FilteringSequence;
import kotlin.sequences.GeneratorSequence;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.LinesIterator;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.Dispatcher;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.conscrypt.PSKKeyManager;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class PrivilegedRootTransport {
    public static final List ROOTSVC_MARKERS;
    public String activeLocalSuPath;
    public long chainLogBaselineMtime;
    public int chainLogCopied;
    public boolean chainLogFreshRunObserved;
    public long chainLogInitialLength;
    public long chainLogOffset;
    public boolean cve64560;
    public boolean deployedAllowKeepEnvMaterialize;
    public String deployedHelperHash;
    public boolean deployedIsVivoProfile;
    public String deployedJob;
    public boolean deployedKeepLab;
    public String deployedN6SuPath;
    public String deployedN6WorkDir;
    public String deployedPhase;
    public String deployedProfile;
    public String deployedRootHash;
    public String deployedRootKind;
    public boolean deployedSingleFirePerBoot;
    public int deployedUeRootSettleSeconds;
    public boolean existingRootOnly;
    public String lastExtractedCarrierBootId;
    public int n6LogCopied;
    public long n6LogOffset;
    public Object n6cnExecLock;
    public int p98260LogCopied;
    public long p98260LogOffset;
    public String p98260SupervisorStamp;
    public Dispatcher port;
    public volatile ErrorState rootAttempt;
    public long rootBudgetMs;
    public volatile boolean rootNeedsMemfd;
    public boolean rootOverTcp;
    public boolean rootRestartRequested;
    public volatile long rootStartedAt;
    public long rootStartedWallTime;
    public String rootSupervisorStamp;
    public Long runtimeAttemptTimeoutMs;
    public Long runtimeSettleSeconds;
    public Long runtimeTimeoutMs;
    public boolean verifyOwnerRootRoute;
    public static final List TCP_CLIENTS = UnsignedKt.listOf((Object[]) new String[]{"/tmp/subin_cph2841/su", "/tmp/su", "/tmp/subin_cve64560/su"});
    public static final Regex BOOT_UUID_REGEX = new Regex("[a-f0-9]{8}(?:-[a-f0-9]{4}){3}-[a-f0-9]{12}");
    public static final Regex SAFE_TOKEN_REGEX = new Regex("^[A-Za-z0-9_-]+$");
    public static final Regex SAFE_PATH_REGEX = new Regex("^/[A-Za-z0-9._/-]+$");
    public static final Regex SAFE_SHA256_REGEX = new Regex("^[a-f0-9]{64}$");
    public static final Regex SAFE_CODE_REGEX = new Regex("^[a-z0-9_]+$");

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class LocalSuWireAdapter implements RootWireAdapter {
        public final /* synthetic */ byte $r8$classId;
        public String suPath;
        public /* synthetic */ PrivilegedRootTransport this$0;

        public /* synthetic */ LocalSuWireAdapter(byte b) {
            this.$r8$classId = b;
        }

        @Override // com.xuannguyen.cmtoppo.core.PrivilegedRootTransport.RootWireAdapter
        public final String execute(long j, String str) {
            switch (this.$r8$classId) {
                case ShellDaemon.$stable /* 0 */:
                    PrivilegedRootTransport privilegedRootTransport = this.this$0;
                    String strNewToken = PrivilegedRootTransport.newToken();
                    String str2 = privilegedRootTransport.deployedRootHash;
                    boolean zActiveChannelUsesRootSvc = privilegedRootTransport.activeChannelUsesRootSvc(this.suPath);
                    str2.getClass();
                    if (zActiveChannelUsesRootSvc || Trace.preservesStagedTmpPreload(str2)) {
                        str = "unset LD_PRELOAD PMX_SERVE\n".concat(str);
                    }
                    MultiParagraph$$ExternalSyntheticLambda0 multiParagraph$$ExternalSyntheticLambda0 = new MultiParagraph$$ExternalSyntheticLambda0((byte) 2);
                    multiParagraph$$ExternalSyntheticLambda0.f$1 = privilegedRootTransport;
                    multiParagraph$$ExternalSyntheticLambda0.f$2 = this;
                    multiParagraph$$ExternalSyntheticLambda0.f$0 = j;
                    multiParagraph$$ExternalSyntheticLambda0.f$3 = strNewToken;
                    VarHandle.storeStoreFence();
                    return (String) privilegedRootTransport.withSpillableWire(str, strNewToken, false, multiParagraph$$ExternalSyntheticLambda0);
                default:
                    PrivilegedRootTransport privilegedRootTransport2 = this.this$0;
                    String strNewToken2 = PrivilegedRootTransport.newToken();
                    String str3 = privilegedRootTransport2.deployedRootHash;
                    boolean zActiveChannelUsesRootSvc2 = privilegedRootTransport2.activeChannelUsesRootSvc(this.suPath);
                    str3.getClass();
                    if (zActiveChannelUsesRootSvc2 || Trace.preservesStagedTmpPreload(str3)) {
                        str = "unset LD_PRELOAD PMX_SERVE\n".concat(str);
                    }
                    MultiParagraph$$ExternalSyntheticLambda0 multiParagraph$$ExternalSyntheticLambda1 = new MultiParagraph$$ExternalSyntheticLambda0((byte) 3);
                    multiParagraph$$ExternalSyntheticLambda1.f$1 = privilegedRootTransport2;
                    multiParagraph$$ExternalSyntheticLambda1.f$2 = this;
                    multiParagraph$$ExternalSyntheticLambda1.f$0 = j;
                    multiParagraph$$ExternalSyntheticLambda1.f$3 = strNewToken2;
                    VarHandle.storeStoreFence();
                    return (String) privilegedRootTransport2.withSpillableWire(str, strNewToken2, true, multiParagraph$$ExternalSyntheticLambda1);
            }
        }

        @Override // com.xuannguyen.cmtoppo.core.PrivilegedRootTransport.RootWireAdapter
        public final String getLabel() {
            switch (this.$r8$classId) {
                case ShellDaemon.$stable /* 0 */:
                    return "local_su";
                default:
                    return "nc_su";
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class N6CnInitWireAdapter implements RootWireAdapter {
        public final /* synthetic */ byte $r8$classId = 1;

        public N6CnInitWireAdapter() {
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.xuannguyen.cmtoppo.core.PrivilegedRootTransport.RootWireAdapter
        public final String execute(long j, String str) throws ExistingRoot.BeforeSend {
            long jElapsedRealtime;
            long j2;
            String str2;
            String str3;
            long j3;
            Object objCreateFailure;
            int iIndexOf$default;
            String reply$app;
            Object objCreateFailure2;
            switch (this.$r8$classId) {
                case ShellDaemon.$stable /* 0 */:
                    PrivilegedRootTransport privilegedRootTransport = PrivilegedRootTransport.this;
                    synchronized (privilegedRootTransport.n6cnExecLock) {
                        String strNewToken = PrivilegedRootTransport.newToken();
                        File file = new File((File) privilegedRootTransport.port.readyAsyncCalls, ".sc_n6cn_" + strNewToken + ".sh");
                        File file2 = new File((File) privilegedRootTransport.port.readyAsyncCalls, ".sc_n6cn_" + strNewToken + ".out");
                        File file3 = new File((File) privilegedRootTransport.port.runningAsyncCalls, "root_cmd.sh");
                        byte[] bytes = (StringsKt.trimEnd(str, '\n') + "\n").getBytes(Charsets.UTF_8);
                        bytes.getClass();
                        String strSha256 = RomProfileKt.sha256(bytes);
                        try {
                            if (Files.isSymbolicLink(file.toPath())) {
                                throw new IllegalStateException("Check failed.");
                            }
                            if (Files.isSymbolicLink(file2.toPath())) {
                                throw new IllegalStateException("Check failed.");
                            }
                            if (Files.isSymbolicLink(file3.toPath())) {
                                throw new IllegalStateException("Check failed.");
                            }
                            SimUpgrade simUpgrade = JobStore.Companion;
                            SimUpgrade.atomic(file, bytes);
                            try {
                                try {
                                    String path = file.getPath();
                                    path.getClass();
                                    Os.chmod(path, 448);
                                    while (true) {
                                        if (SystemClock.elapsedRealtime() >= jElapsedRealtime) {
                                            j2 = 100;
                                            break;
                                        }
                                        try {
                                            j2 = 100;
                                            try {
                                                objCreateFailure2 = StringsKt.trim(Dispatcher.execShell$default(privilegedRootTransport.port, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/getprop", "init.svc.vivo-fingerprint-sh"}), 3L)).toString();
                                            } catch (Throwable th) {
                                                th = th;
                                                objCreateFailure2 = ResultKt.createFailure(th);
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            j2 = 100;
                                        }
                                        if (objCreateFailure2 instanceof Result.Failure) {
                                            objCreateFailure2 = "";
                                        }
                                        if (!Intrinsics.areEqual((String) objCreateFailure2, "running")) {
                                            break;
                                        }
                                        Thread.sleep(j2);
                                        break;
                                    }
                                    while (true) {
                                        if (SystemClock.elapsedRealtime() >= j3) {
                                            throw new SocketTimeoutException("Root operation deadline; query outcome before retry");
                                        }
                                        if (Files.isRegularFile(file2.toPath(), LinkOption.NOFOLLOW_LINKS) && file2.length() > 0) {
                                            try {
                                                objCreateFailure = FilesKt.readText(file2, Charsets.UTF_8);
                                            } catch (Throwable th3) {
                                                objCreateFailure = ResultKt.createFailure(th3);
                                            }
                                            if (objCreateFailure instanceof Result.Failure) {
                                                objCreateFailure = null;
                                            }
                                            String str4 = (String) objCreateFailure;
                                            if (str4 != null && (iIndexOf$default = StringsKt.indexOf$default(str4, str3, 0, false, 6)) >= 0 && StringsKt.indexOf$default(str4, '\n', iIndexOf$default + str3.length(), 4) >= 0) {
                                                ExistingRoot existingRoot = ExistingRoot.INSTANCE;
                                                byte[] bytes2 = str4.getBytes(Charsets.UTF_8);
                                                bytes2.getClass();
                                                reply$app = ExistingRoot.readReply$app(new ByteArrayInputStream(bytes2), str2, str3, new MainViewModel$$ExternalSyntheticLambda3((byte) 17));
                                                try {
                                                    Files.deleteIfExists(file.toPath());
                                                } catch (Throwable th4) {
                                                    ResultKt.createFailure(th4);
                                                }
                                                try {
                                                    Files.deleteIfExists(file2.toPath());
                                                } catch (Throwable th5) {
                                                    ResultKt.createFailure(th5);
                                                }
                                                try {
                                                    Files.deleteIfExists(file3.toPath());
                                                } catch (Throwable th6) {
                                                    ResultKt.createFailure(th6);
                                                }
                                                break;
                                            }
                                            break;
                                        }
                                        Thread.sleep(j2);
                                    }
                                } catch (Throwable th7) {
                                    ResultKt.createFailure(th7);
                                }
                                String path2 = file3.getPath();
                                path2.getClass();
                                Os.chmod(path2, 493);
                            } catch (Throwable th8) {
                                ResultKt.createFailure(th8);
                            }
                            Files.deleteIfExists(file2.toPath());
                            List list = PrivilegedRootTransport.TCP_CLIENTS;
                            String path3 = file.getPath();
                            path3.getClass();
                            String path4 = file2.getPath();
                            path4.getClass();
                            String path5 = file3.getPath();
                            path5.getClass();
                            String strBuildN6CnRootCmdWrapper = Trace.buildN6CnRootCmdWrapper(path3, strSha256, path4, strNewToken, path5);
                            SimUpgrade simUpgrade2 = JobStore.Companion;
                            SimUpgrade.atomic(file3, strBuildN6CnRootCmdWrapper);
                            jElapsedRealtime = SystemClock.elapsedRealtime() + 3000;
                            Dispatcher.execShell$default(privilegedRootTransport.port, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/setprop", "ctl.start", "vivo-fingerprint-sh"}), 5L);
                            str2 = "\nCMT_BEGIN_" + strNewToken + "\n";
                            str3 = "\nCMT_END_" + strNewToken + ":";
                            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                            long j4 = 1;
                            if (j >= 1) {
                                j4 = j;
                            }
                            j3 = (j4 * 1000) + jElapsedRealtime2;
                            break;
                        } catch (Throwable th9) {
                            try {
                                Files.deleteIfExists(file.toPath());
                            } catch (Throwable th10) {
                                ResultKt.createFailure(th10);
                            }
                            try {
                                Files.deleteIfExists(file2.toPath());
                            } catch (Throwable th11) {
                                ResultKt.createFailure(th11);
                            }
                            try {
                                Files.deleteIfExists(file3.toPath());
                                throw th9;
                            } catch (Throwable th12) {
                                ResultKt.createFailure(th12);
                                throw th9;
                            }
                        }
                        throw th;
                    }
                    return reply$app;
                default:
                    PrivilegedRootTransport privilegedRootTransport2 = PrivilegedRootTransport.this;
                    String strNewToken2 = PrivilegedRootTransport.newToken();
                    try {
                        RemoteLabController$$ExternalSyntheticLambda7 remoteLabController$$ExternalSyntheticLambda7 = new RemoteLabController$$ExternalSyntheticLambda7((byte) 2);
                        remoteLabController$$ExternalSyntheticLambda7.f$0 = privilegedRootTransport2;
                        remoteLabController$$ExternalSyntheticLambda7.f$2 = strNewToken2;
                        remoteLabController$$ExternalSyntheticLambda7.f$1 = j;
                        VarHandle.storeStoreFence();
                        return (String) privilegedRootTransport2.withSpillableWire(str, strNewToken2, false, remoteLabController$$ExternalSyntheticLambda7);
                    } catch (ExistingRoot.BeforeSend e) {
                        if (!privilegedRootTransport2.verifyOwnerRootRoute || !privilegedRootTransport2.probeLocalRoot(privilegedRootTransport2.requiresFullRootCaps())) {
                            throw e;
                        }
                        privilegedRootTransport2.rootOverTcp = false;
                        return privilegedRootTransport2.resolveLocalAdapter().execute(j, str);
                    }
            }
        }

        @Override // com.xuannguyen.cmtoppo.core.PrivilegedRootTransport.RootWireAdapter
        public final String getLabel() {
            switch (this.$r8$classId) {
                case ShellDaemon.$stable /* 0 */:
                    return "n6cn";
                default:
                    return "tcp";
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public interface RootWireAdapter {
        String execute(long j, String str);

        String getLabel();
    }

    static {
        Charset charset = Charsets.US_ASCII;
        byte[] bytes = "PMX_SERVE".getBytes(charset);
        bytes.getClass();
        byte[] bytes2 = "\u0000rootsvc".getBytes(charset);
        bytes2.getClass();
        byte[] bytes3 = "rootsvc\u0000".getBytes(charset);
        bytes3.getClass();
        ROOTSVC_MARKERS = UnsignedKt.listOf((Object[]) new byte[][]{bytes, bytes2, bytes3});
    }

    public static final void awaitAsyncRootChannel$syncAllSupervisorLogs(PrivilegedRootTransport privilegedRootTransport, File file, File file2) {
        N6RootLifecycle.Paths pathsCurrentN6Paths = privilegedRootTransport.currentN6Paths();
        privilegedRootTransport.syncSupervisorRunLog(file, file2, true);
        String str = pathsCurrentN6Paths.runLogFile;
        privilegedRootTransport.syncSupervisorRunLog(new File(str), file2, false);
        String str2 = pathsCurrentN6Paths.chainLogFile;
        if (str2.equals(str)) {
            return;
        }
        File file3 = new File(str2);
        if (privilegedRootTransport.chainLogCopied >= 65536) {
            return;
        }
        try {
            Path path = file3.toPath();
            LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
            if (Files.isRegularFile(path, linkOption)) {
                long millis = Files.getLastModifiedTime(path, linkOption).toMillis();
                long size = Files.size(path);
                long j = privilegedRootTransport.rootStartedWallTime;
                if (j > 0 && millis >= j - 1000) {
                    long j2 = privilegedRootTransport.chainLogBaselineMtime;
                    if (j2 > 0 && millis == j2 && size == privilegedRootTransport.chainLogInitialLength) {
                        return;
                    }
                    long j3 = privilegedRootTransport.chainLogOffset;
                    if (!privilegedRootTransport.chainLogFreshRunObserved) {
                        privilegedRootTransport.chainLogFreshRunObserved = true;
                        if (j2 > 0 && millis != j2) {
                            j3 = 0;
                        }
                    }
                    if (size < j3) {
                        j3 = 0;
                    }
                    if (size <= j3) {
                        privilegedRootTransport.chainLogOffset = j3;
                        return;
                    }
                    RandomAccessFile randomAccessFile = new RandomAccessFile(file3, "r");
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file2, true);
                        boolean z = false;
                        while (j3 < size) {
                            try {
                                int i = privilegedRootTransport.chainLogCopied;
                                if (i >= 65536) {
                                    break;
                                }
                                long j4 = size - j3;
                                long j5 = 65536 - i;
                                if (j4 > j5) {
                                    j4 = j5;
                                }
                                int iMin = Math.min((int) j4, 8192);
                                if (iMin <= 0) {
                                    break;
                                }
                                randomAccessFile.seek(j3);
                                byte[] bArr = new byte[iMin];
                                int i2 = randomAccessFile.read(bArr);
                                if (i2 <= 0) {
                                    break;
                                }
                                j3 += (long) i2;
                                privilegedRootTransport.chainLogOffset = j3;
                                privilegedRootTransport.chainLogCopied += i2;
                                fileOutputStream.write(bArr, 0, i2);
                                z = true;
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    ResultKt.closeFinally(fileOutputStream, th);
                                    throw th2;
                                }
                            }
                        }
                        if (z) {
                            fileOutputStream.getFD().sync();
                        }
                        fileOutputStream.close();
                        randomAccessFile.close();
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            ResultKt.closeFinally(randomAccessFile, th3);
                            throw th4;
                        }
                    }
                }
            }
        } catch (Throwable th5) {
            ResultKt.createFailure(th5);
        }
    }

    public static boolean confirmRootProbe(String str, boolean z) {
        Long l;
        String str2;
        Object objCreateFailure;
        if (!z) {
            ExistingRoot existingRoot = ExistingRoot.INSTANCE;
            return ExistingRoot.confirmed(str);
        }
        ExistingRoot existingRoot2 = ExistingRoot.INSTANCE;
        str.getClass();
        if (ExistingRoot.confirmed(str)) {
            Iterator it = StringsKt.lineSequence(str).iterator();
            do {
                LinesIterator linesIterator = (LinesIterator) it;
                l = null;
                l = null;
                l = null;
                if (!linesIterator.hasNext()) {
                    break;
                }
                MatcherMatchResult matcherMatchResultMatchEntire = ExistingRoot.CAP_EFF_LINE.matchEntire(StringsKt.trim((String) linesIterator.next()).toString());
                if (matcherMatchResultMatchEntire != null && (str2 = (String) ((ReversedListReadOnly) matcherMatchResultMatchEntire.getGroupValues()).get(1)) != null) {
                    try {
                        objCreateFailure = Long.valueOf(Long.parseUnsignedLong(str2, 16));
                    } catch (Throwable th) {
                        objCreateFailure = ResultKt.createFailure(th);
                    }
                    l = (Long) (objCreateFailure instanceof Result.Failure ? null : objCreateFailure);
                }
            } while (l == null);
            if (l != null && (l.longValue() & 2097152) != 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x010c  */
    /* JADX WARN: Code duplicated, block: B:60:0x0117  */
    /* JADX WARN: Code duplicated, block: B:69:0x0197  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ad  */
    public static String execute$default(PrivilegedRootTransport privilegedRootTransport, String str, long j) throws Exception {
        RootWireAdapter rootWireAdapterResolveLocalAdapter;
        Object objCreateFailure;
        boolean z;
        Object obj;
        Object objCreateFailure2;
        Throwable thM691exceptionOrNullimpl;
        Object objConcat;
        boolean zIsBlank;
        CharSequence charSequence;
        Object objCreateFailure3;
        RootWireAdapter rootWireAdapterResolveLocalAdapter2;
        File file = (File) privilegedRootTransport.port.executorServiceOrNull;
        str.getClass();
        boolean z2 = !Intrinsics.areEqual(privilegedRootTransport.deployedPhase, "observe-worker") && privilegedRootTransport.deployedProfile.length() > 0 && privilegedRootTransport.deployedKeepLab;
        File file2 = new File(file, "keep-environment.sh");
        if (z2 && privilegedRootTransport.deployedAllowKeepEnvMaterialize && Files.notExists(file2.toPath(), LinkOption.NOFOLLOW_LINKS)) {
            try {
                Dispatcher.ensureKeepEnvironment();
            } catch (Throwable th) {
                ResultKt.createFailure(th);
            }
        }
        if (z2) {
            String path = file2.getPath();
            path.getClass();
            str = ErrorCode$EnumUnboxingLocalUtility.m(". ", Trace.quote(path), "\n", str);
        }
        try {
            if (privilegedRootTransport.rootOverTcp) {
                N6CnInitWireAdapter n6CnInitWireAdapter = new N6CnInitWireAdapter();
                PrivilegedRootTransport.this = privilegedRootTransport;
                VarHandle.storeStoreFence();
                rootWireAdapterResolveLocalAdapter2 = n6CnInitWireAdapter;
            } else {
                rootWireAdapterResolveLocalAdapter2 = privilegedRootTransport.resolveLocalAdapter();
            }
            return rootWireAdapterResolveLocalAdapter2.execute(j, str);
        } catch (Exception e) {
            if (z2) {
                String message = e.getMessage();
                String path2 = file2.getPath();
                path2.getClass();
                if (message != null && StringsKt.contains(message, path2, false) && (StringsKt.contains(message, "No such file or directory", false) || StringsKt.contains(message, "not found", false))) {
                    if (privilegedRootTransport.rootOverTcp) {
                        N6CnInitWireAdapter n6CnInitWireAdapter2 = new N6CnInitWireAdapter();
                        PrivilegedRootTransport.this = privilegedRootTransport;
                        VarHandle.storeStoreFence();
                        rootWireAdapterResolveLocalAdapter = n6CnInitWireAdapter2;
                    } else {
                        rootWireAdapterResolveLocalAdapter = privilegedRootTransport.resolveLocalAdapter();
                    }
                    Path path3 = file.toPath();
                    Path pathM = ErrorCode$EnumUnboxingLocalUtility.m(file, "cmt-core");
                    Path path4 = file2.toPath();
                    LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
                    boolean zIsDirectory = Files.isDirectory(path3, linkOption);
                    boolean zIsRegularFile = Files.isRegularFile(pathM, linkOption);
                    boolean zIsRegularFile2 = Files.isRegularFile(path4, linkOption);
                    try {
                        try {
                            objCreateFailure3 = Files.readSymbolicLink(new File("/proc/self/ns/mnt").toPath()).toString();
                        } catch (Throwable th2) {
                            objCreateFailure = ResultKt.createFailure(th2);
                            z = objCreateFailure instanceof Result.Failure;
                            obj = objCreateFailure;
                            if (z) {
                                obj = "";
                            }
                            CharSequence charSequence2 = (CharSequence) obj;
                            String str2 = (String) (StringsKt.isBlank(charSequence2) ? "?" : charSequence2);
                            String path5 = file.getPath();
                            path5.getClass();
                            String strQuote = Trace.quote(path5);
                            String path6 = new File(file, "cmt-core").getPath();
                            path6.getClass();
                            String strQuote2 = Trace.quote(path6);
                            String path7 = file2.getPath();
                            path7.getClass();
                            String strQuote3 = Trace.quote(path7);
                            StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("printf 'rootId=%s rootMnt=%s rootBase=%s rootCore=%s rootEnv=%s' \"$(id -u 2>/dev/null || echo ?)\" \"$(readlink /proc/self/ns/mnt 2>/dev/null || echo ?)\" \"$(test -d ", strQuote, " && test ! -L ", strQuote, " && echo 1 || echo 0)\" \"$(test -f ");
                            ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, strQuote2, " && test ! -L ", strQuote2, " && echo 1 || echo 0)\" \"$(test -f ");
                            sbM3m.append(strQuote3);
                            sbM3m.append(" && test ! -L ");
                            sbM3m.append(strQuote3);
                            sbM3m.append(" && echo 1 || echo 0)\"");
                            String string = StringsKt.trim(rootWireAdapterResolveLocalAdapter.execute(5L, sbM3m.toString())).toString();
                            Pattern patternCompile = Pattern.compile("\\s+");
                            patternCompile.getClass();
                            string.getClass();
                            String strReplaceAll = patternCompile.matcher(string).replaceAll(" ");
                            strReplaceAll.getClass();
                            objCreateFailure2 = StringsKt.take(PSKKeyManager.MAX_KEY_LENGTH_BYTES, strReplaceAll);
                            thM691exceptionOrNullimpl = Result.m691exceptionOrNullimpl(objCreateFailure2);
                            objConcat = objCreateFailure2;
                            if (thM691exceptionOrNullimpl != null) {
                                objConcat = "rootProbeErr=".concat(thM691exceptionOrNullimpl.getClass().getSimpleName());
                            }
                            CharSequence charSequence3 = (CharSequence) objConcat;
                            zIsBlank = StringsKt.isBlank(charSequence3);
                            charSequence = charSequence3;
                            if (zIsBlank) {
                                charSequence = "rootProbeErr=empty";
                            }
                            boolean z3 = privilegedRootTransport.deployedAllowKeepEnvMaterialize;
                            String label = rootWireAdapterResolveLocalAdapter.getLabel();
                            StringBuilder sb = new StringBuilder("transport=");
                            sb.append(label);
                            sb.append(" allowMat=");
                            sb.append(z3 ? 1 : 0);
                            sb.append(" shellMnt=");
                            sb.append(str2);
                            sb.append(" shellBase=");
                            sb.append(zIsDirectory ? 1 : 0);
                            sb.append(" shellCore=");
                            ErrorCode$EnumUnboxingLocalUtility.m(sb, zIsRegularFile ? 1 : 0, " shellEnv=", zIsRegularFile2 ? 1 : 0, " ");
                            sb.append((String) charSequence);
                            throw new IllegalStateException(ErrorCode$EnumUnboxingLocalUtility.m("CMT_ROOT_FS_MISMATCH: ", sb.toString(), "; ", e.getMessage()), e);
                        }
                    } catch (Throwable th3) {
                        objCreateFailure3 = ResultKt.createFailure(th3);
                    }
                    boolean z4 = objCreateFailure3 instanceof Result.Failure;
                    Object obj2 = objCreateFailure3;
                    if (z4) {
                        obj2 = "?";
                    }
                    objCreateFailure = StringsKt.trim((String) obj2).toString();
                    z = objCreateFailure instanceof Result.Failure;
                    obj = objCreateFailure;
                    if (z) {
                        obj = "";
                    }
                    CharSequence charSequence4 = (CharSequence) obj;
                    String str3 = (String) (StringsKt.isBlank(charSequence4) ? "?" : charSequence4);
                    String path8 = file.getPath();
                    path8.getClass();
                    String strQuote4 = Trace.quote(path8);
                    String path9 = new File(file, "cmt-core").getPath();
                    path9.getClass();
                    String strQuote5 = Trace.quote(path9);
                    String path10 = file2.getPath();
                    path10.getClass();
                    String strQuote6 = Trace.quote(path10);
                    StringBuilder sbM3m2 = ObjectListKt$$ExternalSyntheticOutline0.m3m("printf 'rootId=%s rootMnt=%s rootBase=%s rootCore=%s rootEnv=%s' \"$(id -u 2>/dev/null || echo ?)\" \"$(readlink /proc/self/ns/mnt 2>/dev/null || echo ?)\" \"$(test -d ", strQuote4, " && test ! -L ", strQuote4, " && echo 1 || echo 0)\" \"$(test -f ");
                    ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m2, strQuote5, " && test ! -L ", strQuote5, " && echo 1 || echo 0)\" \"$(test -f ");
                    sbM3m2.append(strQuote6);
                    sbM3m2.append(" && test ! -L ");
                    sbM3m2.append(strQuote6);
                    sbM3m2.append(" && echo 1 || echo 0)\"");
                    try {
                        String string2 = StringsKt.trim(rootWireAdapterResolveLocalAdapter.execute(5L, sbM3m2.toString())).toString();
                        Pattern patternCompile2 = Pattern.compile("\\s+");
                        patternCompile2.getClass();
                        string2.getClass();
                        String strReplaceAll2 = patternCompile2.matcher(string2).replaceAll(" ");
                        strReplaceAll2.getClass();
                        objCreateFailure2 = StringsKt.take(PSKKeyManager.MAX_KEY_LENGTH_BYTES, strReplaceAll2);
                    } catch (Throwable th4) {
                        objCreateFailure2 = ResultKt.createFailure(th4);
                    }
                    thM691exceptionOrNullimpl = Result.m691exceptionOrNullimpl(objCreateFailure2);
                    objConcat = objCreateFailure2;
                    if (thM691exceptionOrNullimpl != null) {
                        objConcat = "rootProbeErr=".concat(thM691exceptionOrNullimpl.getClass().getSimpleName());
                    }
                    CharSequence charSequence5 = (CharSequence) objConcat;
                    zIsBlank = StringsKt.isBlank(charSequence5);
                    charSequence = charSequence5;
                    if (zIsBlank) {
                        charSequence = "rootProbeErr=empty";
                    }
                    boolean z5 = privilegedRootTransport.deployedAllowKeepEnvMaterialize;
                    String label2 = rootWireAdapterResolveLocalAdapter.getLabel();
                    StringBuilder sb2 = new StringBuilder("transport=");
                    sb2.append(label2);
                    sb2.append(" allowMat=");
                    sb2.append(z5 ? 1 : 0);
                    sb2.append(" shellMnt=");
                    sb2.append(str3);
                    sb2.append(" shellBase=");
                    sb2.append(zIsDirectory ? 1 : 0);
                    sb2.append(" shellCore=");
                    ErrorCode$EnumUnboxingLocalUtility.m(sb2, zIsRegularFile ? 1 : 0, " shellEnv=", zIsRegularFile2 ? 1 : 0, " ");
                    sb2.append((String) charSequence);
                    throw new IllegalStateException(ErrorCode$EnumUnboxingLocalUtility.m("CMT_ROOT_FS_MISMATCH: ", sb2.toString(), "; ", e.getMessage()), e);
                }
            }
            throw e;
        }
    }

    public static long existingLogLength(File file) {
        Object objCreateFailure;
        try {
            Path path = file.toPath();
            objCreateFailure = Long.valueOf(Files.isRegularFile(path, LinkOption.NOFOLLOW_LINKS) ? Files.size(path) : 0L);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = 0L;
        }
        return ((Number) objCreateFailure).longValue();
    }

    public static String newToken() {
        String string = UUID.randomUUID().toString();
        string.getClass();
        return StringsKt__StringsJVMKt.replace$default(string, "-", "");
    }

    /* JADX WARN: Code duplicated, block: B:164:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:81:0x01fb A[Catch: Exception -> 0x020b, TryCatch #4 {Exception -> 0x020b, blocks: (B:77:0x01cc, B:79:0x01e6, B:81:0x01fb, B:84:0x020e, B:85:0x0213, B:90:0x0218, B:91:0x021b, B:78:0x01d1, B:88:0x0216), top: B:274:0x01cc, inners: #10, #12 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x020e A[Catch: Exception -> 0x020b, TryCatch #4 {Exception -> 0x020b, blocks: (B:77:0x01cc, B:79:0x01e6, B:81:0x01fb, B:84:0x020e, B:85:0x0213, B:90:0x0218, B:91:0x021b, B:78:0x01d1, B:88:0x0216), top: B:274:0x01cc, inners: #10, #12 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0229  */
    /* JADX WARN: Instruction removed from duplicated block: B:76:0x01a3, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    public final String acquireOnce(String str, ShellBridge$$ExternalSyntheticLambda8 shellBridge$$ExternalSyntheticLambda8) throws Exception {
        AutoCloseable autoCloseable;
        Object objCreateFailure;
        byte[] bArr;
        File parentFile;
        File file;
        FileOutputStream fileOutputStream;
        long j;
        long jLongValue;
        Object objCreateFailure2;
        Object objCreateFailure3;
        AutoCloseable autoCloseable2;
        AutoCloseable autoCloseable3;
        Throwable th;
        int i;
        AutoCloseable autoCloseable4;
        str.getClass();
        if (str.equals(this.deployedJob)) {
            HistoricalSessionPolicy historicalSessionPolicy = HistoricalSessionPolicy.INSTANCE;
            String str2 = this.deployedPhase;
            str2.getClass();
            if (str2.equals("root") || str2.equals("boot-check")) {
                if (this.existingRootOnly) {
                    Util$$ExternalSyntheticLambda2.m$1("Profile này chỉ dùng quyền root do chủ máy cấp.");
                    return null;
                }
                String str3 = "CMT_ROOT_CHANNEL_REUSED uid=0";
                if (isReady()) {
                    if (!(!this.rootOverTcp ? probeLocalRoot(requiresFullRootCaps()) : probeTcpAgent(requiresFullRootCaps()))) {
                        Util$$ExternalSyntheticLambda2.m$1("CMT_ROOT_RESTART_REQUIRED: primary_root_unready");
                        return null;
                    }
                    prepareRootRuntime();
                    this.rootAttempt = null;
                    return "CMT_ROOT_CHANNEL_REUSED uid=0";
                }
                String currentBootId = ((ShellBridge) this.port.runningSyncCalls).readCurrentBootId();
                N6RootLifecycle.Paths pathsCurrentN6Paths = currentN6Paths();
                File file2 = new File((File) this.port.readyAsyncCalls, ".cmt-n6root-carrier-boot.json");
                Regex regex = N6RootLifecycle.NC_SOCKET_SU_REGEX;
                N6RootLifecycle.requireCarrierBootAllowed(file2, currentBootId, this.deployedSingleFirePerBoot, new File(pathsCurrentN6Paths.workDir, "boot_id"));
                Path path = new File(pathsCurrentN6Paths.suPath).toPath();
                LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
                boolean z = !Files.notExists(path, linkOption);
                if (((Boolean) shellBridge$$ExternalSyntheticLambda8.invoke()).booleanValue()) {
                    Util$$ExternalSyntheticLambda2.m$1("CMT_SPACE_REFRESH_EXISTING_ROOT_REQUIRED");
                    return null;
                }
                boolean zLockHeld = BundleKt.lockHeld(new File((File) this.port.readyAsyncCalls, ".cmtoppo-root.lock"));
                boolean zGhostkeyRunning = ((ShellBridge) this.port.runningSyncCalls).ghostkeyRunning();
                if (getAttemptPending() || zLockHeld || zGhostkeyRunning) {
                    ListBuilder listBuilderCreateListBuilder = UnsignedKt.createListBuilder();
                    if (getAttemptPending()) {
                        listBuilderCreateListBuilder.add("attempt_pending");
                    }
                    if (zLockHeld) {
                        listBuilderCreateListBuilder.add("root_lock_held");
                    }
                    if (zGhostkeyRunning) {
                        listBuilderCreateListBuilder.add("ghostkey_running");
                    }
                    Util$$ExternalSyntheticLambda2.m((Object) "CMT_ROOT_RESTART_REQUIRED: ".concat(CollectionsKt.joinToString$default(UnsignedKt.build(listBuilderCreateListBuilder), ",", null, null, null, 62)));
                    return null;
                }
                if (Intrinsics.areEqual(this.deployedRootKind, "n6root") || RuntimePackageKt.VIVO_N6ROOT_PRELOAD_HASHES.contains(this.deployedRootHash)) {
                    String str4 = this.deployedRootHash;
                    String str5 = pathsCurrentN6Paths.suPath;
                    str4.getClass();
                    if (N6RootLifecycle.NC_SOCKET_SU_REGEX.matches(str5) ? false : !ArraysKt.toSet(new String[]{"ed76b9ba34e9d906a041563de1b9c7d0bb0e38b4508ccae67c44db1727d58995", "acf3ab39d7758e20924bd7ffe772f564d354f41a62c2d43596ffbe90603e32c7", "0aa328818c5a7ae5124ce6123d76891671afbc28a4139b7e4f686ba160ea54ca", "e89a8260e2eb9442f6142cea24644fd7e5ccc50b568c5849965dc91048aab977", "13122496cc8a268b47449912bf15a3767d2e341d075ee8ae15f18d722a2929ec", "d61c7870c3a50c548aec2f19ec143d5b72705bf5e90de6e443f2ee1c8e9896fa", "4e3a8b2c91e85e8641463c9a033e392f98d1edb579b13f110b5d86614ee94bbf", "3a1d4f44ba9fa907c071f637bf4ed2d2b4f037739899779d3d7b81e3c19f61f9", "5c467cc2696c3b8aaee6143f143a221a1f920cdab2e22d818bccc00b1d07a70b", "6447aa46600fe5b7791549a8f8907e2a52809ec52be14acc110bf325947c7686", "d635a7b0ce2d0b427f31ff1e1b3e94f677dff66aac4507dbd381333f8020e655", "d2795f8412f8459a793153db13bea1f306339eada8b905df150af8f107cc125b", "607fa8515d90a71e9800e30c58e6fc110410c6d5e11689250bad752e5ceb598c"}).contains(str4)) {
                        File file3 = new File((File) this.port.readyAsyncCalls, "pkl");
                        AbstractMap$$ExternalSyntheticLambda0 abstractMap$$ExternalSyntheticLambda0 = new AbstractMap$$ExternalSyntheticLambda0((byte) 8);
                        abstractMap$$ExternalSyntheticLambda0.f$0 = this;
                        VarHandle.storeStoreFence();
                        Path path2 = file3.toPath();
                        autoCloseable = null;
                        if (Files.isSymbolicLink(path2)) {
                            Util$$ExternalSyntheticLambda2.m$1("pkl path must not be a symlink");
                            return null;
                        }
                        if (Files.isRegularFile(path2, linkOption)) {
                            try {
                                objCreateFailure = FilesKt.readBytes(file3);
                            } catch (Throwable th2) {
                                objCreateFailure = ResultKt.createFailure(th2);
                            }
                            if (objCreateFailure instanceof Result.Failure) {
                                objCreateFailure = null;
                            }
                            bArr = (byte[]) objCreateFailure;
                        } else {
                            bArr = null;
                        }
                        if (bArr == null || bArr.length == 0 || bArr.length > 4096) {
                            parentFile = file3.getParentFile();
                            if (parentFile != null) {
                                Util$$ExternalSyntheticLambda2.m$1("pkl parent directory missing");
                                return null;
                            }
                            parentFile.mkdirs();
                            file = new File(parentFile, "." + file3.getName() + "." + UUID.randomUUID() + ".tmp");
                            try {
                                fileOutputStream = new FileOutputStream(file);
                                try {
                                    byte[] bytes = "pkl\n".getBytes(Charsets.US_ASCII);
                                    bytes.getClass();
                                    fileOutputStream.write(bytes);
                                    fileOutputStream.getFD().sync();
                                    fileOutputStream.close();
                                    String path3 = file.getPath();
                                    path3.getClass();
                                    Os.chmod(path3, 438);
                                    if (!Files.isSymbolicLink(path2)) {
                                        throw new IllegalStateException("pkl path must not be a symlink");
                                    }
                                    Files.move(file.toPath(), path2, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
                                } catch (Throwable th3) {
                                    try {
                                        throw th3;
                                    } catch (Throwable th4) {
                                        ResultKt.closeFinally(fileOutputStream, th3);
                                        throw th4;
                                    }
                                }
                            } catch (Exception e) {
                                try {
                                    Files.deleteIfExists(file.toPath());
                                    throw e;
                                } catch (Throwable th5) {
                                    ResultKt.createFailure(th5);
                                    throw e;
                                }
                            }
                        } else {
                            int length = bArr.length;
                            int i2 = 0;
                            while (true) {
                                if (i2 < length) {
                                    int i3 = bArr[i2] & 255;
                                    byte[] bArr2 = bArr;
                                    if ((32 <= i3 && i3 < 127) || i3 == 10 || i3 == 13 || i3 == 9) {
                                        i2++;
                                        bArr = bArr2;
                                    } else {
                                        parentFile = file3.getParentFile();
                                        if (parentFile != null) {
                                            Util$$ExternalSyntheticLambda2.m$1("pkl parent directory missing");
                                            return null;
                                        }
                                        parentFile.mkdirs();
                                        file = new File(parentFile, "." + file3.getName() + "." + UUID.randomUUID() + ".tmp");
                                        fileOutputStream = new FileOutputStream(file);
                                        byte[] bytes2 = "pkl\n".getBytes(Charsets.US_ASCII);
                                        bytes2.getClass();
                                        fileOutputStream.write(bytes2);
                                        fileOutputStream.getFD().sync();
                                        fileOutputStream.close();
                                        String path4 = file.getPath();
                                        path4.getClass();
                                        Os.chmod(path4, 438);
                                        if (!Files.isSymbolicLink(path2)) {
                                            throw new IllegalStateException("pkl path must not be a symlink");
                                        }
                                        Files.move(file.toPath(), path2, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
                                    }
                                } else {
                                    abstractMap$$ExternalSyntheticLambda0.invoke(file3);
                                }
                            }
                        }
                    } else {
                        autoCloseable = null;
                    }
                } else {
                    autoCloseable = null;
                }
                File file4 = new File((File) this.port.executorServiceOrNull, "root.log");
                if (Files.isSymbolicLink(file4.toPath())) {
                    Util$$ExternalSyntheticLambda2.m$1("Check failed.");
                    return null;
                }
                File parentFile2 = file4.getParentFile();
                if (parentFile2 != null) {
                    parentFile2.mkdirs();
                }
                FileOutputStream fileOutputStream2 = new FileOutputStream(file4);
                try {
                    fileOutputStream2.getFD().sync();
                    fileOutputStream2.close();
                    if (this.deployedUeRootSettleSeconds > 0) {
                        Long l = this.runtimeSettleSeconds;
                        j = 0;
                        long jMax = Math.max(l != null ? l.longValue() : 0L, this.deployedUeRootSettleSeconds);
                        Long l2 = this.runtimeAttemptTimeoutMs;
                        long jLongValue2 = l2 != null ? l2.longValue() : 600000L;
                        Long l3 = this.runtimeTimeoutMs;
                        jLongValue = Math.max(jLongValue2, (jMax * 1000) + (l3 != null ? l3.longValue() : 600000L));
                    } else {
                        j = 0;
                        Long l4 = this.runtimeAttemptTimeoutMs;
                        jLongValue = l4 != null ? l4.longValue() : 600000L;
                    }
                    this.rootBudgetMs = jLongValue;
                    this.rootRestartRequested = false;
                    this.rootStartedAt = SystemClock.elapsedRealtime();
                    this.rootStartedWallTime = System.currentTimeMillis();
                    this.rootSupervisorStamp = "";
                    N6RootLifecycle.Paths pathsCurrentN6Paths2 = currentN6Paths();
                    this.n6LogOffset = existingLogLength(new File(pathsCurrentN6Paths2.runLogFile));
                    this.n6LogCopied = 0;
                    File file5 = new File(pathsCurrentN6Paths2.chainLogFile);
                    long jExistingLogLength = existingLogLength(file5);
                    this.chainLogInitialLength = jExistingLogLength;
                    this.chainLogOffset = jExistingLogLength;
                    try {
                        Path path5 = file5.toPath();
                        LinkOption linkOption2 = LinkOption.NOFOLLOW_LINKS;
                        objCreateFailure2 = Long.valueOf(Files.isRegularFile(path5, linkOption2) ? Files.getLastModifiedTime(path5, linkOption2).toMillis() : j);
                    } catch (Throwable th6) {
                        objCreateFailure2 = ResultKt.createFailure(th6);
                    }
                    Object objValueOf = Long.valueOf(j);
                    if (objCreateFailure2 instanceof Result.Failure) {
                        objCreateFailure2 = objValueOf;
                    }
                    this.chainLogBaselineMtime = ((Number) objCreateFailure2).longValue();
                    this.chainLogFreshRunObserved = false;
                    this.chainLogCopied = 0;
                    this.p98260SupervisorStamp = "";
                    this.p98260LogOffset = existingLogLength(new File((File) this.port.runningAsyncCalls, ".p98260c/run.log"));
                    this.p98260LogCopied = 0;
                    if (this.cve64560) {
                        try {
                            Process processStart = new ProcessBuilder("/system/bin/logcat", "-v", "brief", "-T", "1", "cve64560:I", "cve98260:I", "n6root:I", "*:S").redirectErrorStream(true).redirectOutput(ProcessBuilder.Redirect.appendTo(file4)).start();
                            ShellBridge$rootTransport$1$$ExternalSyntheticLambda0 shellBridge$rootTransport$1$$ExternalSyntheticLambda0 = new ShellBridge$rootTransport$1$$ExternalSyntheticLambda0();
                            shellBridge$rootTransport$1$$ExternalSyntheticLambda0.f$0 = processStart;
                            VarHandle.storeStoreFence();
                            objCreateFailure3 = shellBridge$rootTransport$1$$ExternalSyntheticLambda0;
                        } catch (Throwable th7) {
                            objCreateFailure3 = ResultKt.createFailure(th7);
                        }
                        if (objCreateFailure3 instanceof Result.Failure) {
                            objCreateFailure3 = autoCloseable;
                        }
                        autoCloseable2 = (AutoCloseable) objCreateFailure3;
                    } else {
                        autoCloseable2 = autoCloseable;
                    }
                    try {
                        if (this.deployedUeRootSettleSeconds > 0) {
                            try {
                                Long l5 = this.runtimeSettleSeconds;
                                if ((l5 != null ? l5.longValue() : j) == j) {
                                    i = this.deployedUeRootSettleSeconds;
                                } else {
                                    i = 0;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                autoCloseable3 = autoCloseable2;
                            }
                        } else {
                            i = 0;
                        }
                        if (i > 0) {
                            long j2 = 1000;
                            long jElapsedRealtime = (((long) i) * 1000) + SystemClock.elapsedRealtime();
                            while (true) {
                                if (!isReady()) {
                                    long jElapsedRealtime2 = jElapsedRealtime - SystemClock.elapsedRealtime();
                                    if (jElapsedRealtime2 <= j) {
                                        autoCloseable4 = autoCloseable2;
                                        FilesKt.appendText$default(file4, "CMT_ROOT_SETTLE_DONE\n");
                                        break;
                                    }
                                    autoCloseable3 = autoCloseable2;
                                    try {
                                        FilesKt.appendText$default(file4, "CMT_ROOT_SETTLE remaining=" + ((jElapsedRealtime2 + 999) / j2) + "\n");
                                        long j3 = j2;
                                        Thread.sleep(Math.min(j3, jElapsedRealtime2));
                                        j2 = j3;
                                        str3 = str3;
                                        autoCloseable2 = autoCloseable3;
                                        autoCloseable = null;
                                    } catch (Throwable th9) {
                                        th = th9;
                                    }
                                } else {
                                    if (!(!this.rootOverTcp ? probeLocalRoot(requiresFullRootCaps()) : probeTcpAgent(requiresFullRootCaps()))) {
                                        throw new IllegalStateException("CMT_ROOT_RESTART_REQUIRED: settle_primary_root_unready");
                                    }
                                    prepareRootRuntime();
                                    this.rootAttempt = autoCloseable;
                                    recordCarrierBootLockIfFired(file2, currentBootId, false);
                                    if (!getAttemptPending()) {
                                        cleanupStagedPayloadsIfIdle();
                                        new File((File) this.port.readyAsyncCalls, "n6pre.so").delete();
                                    }
                                    if (autoCloseable2 != null) {
                                        try {
                                            ObjectListKt$$ExternalSyntheticOutline0.m(autoCloseable2);
                                        } catch (Throwable th10) {
                                            ResultKt.createFailure(th10);
                                        }
                                    }
                                    return str3;
                                }
                                th = th;
                                recordCarrierBootLockIfFired(file2, currentBootId, false);
                                if (!getAttemptPending()) {
                                    cleanupStagedPayloadsIfIdle();
                                    new File((File) this.port.readyAsyncCalls, "n6pre.so").delete();
                                }
                                if (autoCloseable3 == null) {
                                    throw th;
                                }
                                try {
                                    ObjectListKt$$ExternalSyntheticOutline0.m(autoCloseable3);
                                    throw th;
                                } catch (Throwable th11) {
                                    ResultKt.createFailure(th11);
                                    throw th;
                                }
                            }
                        }
                        autoCloseable4 = autoCloseable2;
                        ErrorState errorStateStartRootAttempt = Dispatcher.startRootAttempt(new File((File) this.port.readyAsyncCalls, ".cmtoppo-root.lock"), file4, str);
                        this.rootAttempt = errorStateStartRootAttempt;
                        if (this.cve64560) {
                            String strAwaitAsyncRootChannel = awaitAsyncRootChannel(errorStateStartRootAttempt, file4, z, file2, currentBootId);
                            recordCarrierBootLockIfFired(file2, currentBootId, false);
                            if (!getAttemptPending()) {
                                cleanupStagedPayloadsIfIdle();
                                new File((File) this.port.readyAsyncCalls, "n6pre.so").delete();
                            }
                            if (autoCloseable4 != null) {
                                try {
                                    ObjectListKt$$ExternalSyntheticOutline0.m(autoCloseable4);
                                } catch (Throwable th12) {
                                    ResultKt.createFailure(th12);
                                }
                            }
                            return strAwaitAsyncRootChannel;
                        }
                        long j4 = this.rootStartedAt;
                        long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                        long j5 = this.rootBudgetMs;
                        long j6 = jElapsedRealtime3 - j4;
                        if (j6 < j) {
                            j6 = j;
                        }
                        long j7 = j5 - j6;
                        if (j7 < j) {
                            j7 = j;
                        }
                        if (j7 <= j || !((Process) errorStateStartRootAttempt.revision$delegate).waitFor(j7, TimeUnit.MILLISECONDS)) {
                            throw new IllegalStateException("CMT_ROOT_TIMEOUT");
                        }
                        Regex regex2 = RootLog.ansi;
                        String strFailure = RootLog.failure(readRootLogJson(), this.rootStartedAt, Integer.valueOf(((Process) errorStateStartRootAttempt.revision$delegate).exitValue()));
                        if (strFailure != null) {
                            throw new IllegalStateException(strFailure.toString());
                        }
                        recordCarrierBootLockIfFired(file2, currentBootId, true);
                        prepareRootRuntime();
                        recordSessionSuHashIfCreated(z);
                        this.rootAttempt = null;
                        String strTakeLast = StringsKt.takeLast(131072, FilesKt.readText(file4, Charsets.UTF_8));
                        recordCarrierBootLockIfFired(file2, currentBootId, false);
                        if (!getAttemptPending()) {
                            cleanupStagedPayloadsIfIdle();
                            new File((File) this.port.readyAsyncCalls, "n6pre.so").delete();
                        }
                        if (autoCloseable4 != null) {
                            try {
                                ObjectListKt$$ExternalSyntheticOutline0.m(autoCloseable4);
                            } catch (Throwable th13) {
                                ResultKt.createFailure(th13);
                            }
                        }
                        return strTakeLast;
                    } catch (Throwable th14) {
                        th = th14;
                        autoCloseable3 = autoCloseable2;
                    }
                } catch (Throwable th15) {
                    try {
                        throw th15;
                    } catch (Throwable th16) {
                        ResultKt.closeFinally(fileOutputStream2, th15);
                        throw th16;
                    }
                }
            }
        }
        Util$$ExternalSyntheticLambda2.m$1("Root requires its own licensed deployment");
        return null;
    }

    public final boolean activeChannelUsesRootSvc(String str) {
        Dispatcher dispatcher = this.port;
        if (Trace.preservesStagedTmpPreload(this.deployedRootHash)) {
            return true;
        }
        if (str.equals("n6cn-init-svc:/tmp/root_cmd.sh")) {
            str = null;
        }
        File file = str != null ? new File(str) : null;
        if ((file == null || !Trace.binaryContainsRootSvcMarker$app(file)) && !Trace.binaryContainsRootSvcMarker$app(new File((File) dispatcher.runningAsyncCalls, ".cmtoppo_cve64560.so"))) {
            return !this.existingRootOnly && Trace.binaryContainsRootSvcMarker$app(new File((File) dispatcher.executorServiceOrNull, "x9_fixed.so"));
        }
        return true;
    }

    public final void attachRetainedObserver(String str, String str2, String str3, String str4, String str5, boolean z) {
        str.getClass();
        str2.getClass();
        boolean zEquals = str5.equals("manual");
        this.existingRootOnly = zEquals;
        this.verifyOwnerRootRoute = zEquals;
        this.deployedJob = str;
        this.deployedProfile = str2;
        this.deployedPhase = "observe-worker";
        this.deployedRootHash = str3;
        this.deployedHelperHash = str4;
        this.deployedRootKind = str5;
        this.deployedIsVivoProfile = z;
        this.deployedKeepLab = false;
        this.deployedAllowKeepEnvMaterialize = false;
        Regex regex = N6RootLifecycle.NC_SOCKET_SU_REGEX;
        N6RootLifecycle.Paths pathsResolvePaths = N6RootLifecycle.resolvePaths(str5, str3, null, null);
        this.deployedN6WorkDir = pathsResolvePaths.workDir;
        this.deployedN6SuPath = pathsResolvePaths.suPath;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:107:0x0252  */
    /* JADX WARN: Code duplicated, block: B:110:0x025c  */
    /* JADX WARN: Code duplicated, block: B:112:0x025f  */
    /* JADX WARN: Code duplicated, block: B:114:0x0265  */
    /* JADX WARN: Code duplicated, block: B:116:0x0271  */
    /* JADX WARN: Code duplicated, block: B:125:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:127:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:132:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:133:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:136:0x02da  */
    /* JADX WARN: Code duplicated, block: B:139:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:142:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:145:0x0306  */
    /* JADX WARN: Code duplicated, block: B:148:0x030d  */
    /* JADX WARN: Code duplicated, block: B:150:0x0311  */
    /* JADX WARN: Code duplicated, block: B:153:0x031d  */
    /* JADX WARN: Code duplicated, block: B:154:0x0320  */
    /* JADX WARN: Code duplicated, block: B:159:0x033d  */
    /* JADX WARN: Code duplicated, block: B:161:0x0356  */
    /* JADX WARN: Code duplicated, block: B:170:0x037c  */
    /* JADX WARN: Code duplicated, block: B:173:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:174:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:179:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:188:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:190:0x0411  */
    /* JADX WARN: Code duplicated, block: B:199:0x0437  */
    /* JADX WARN: Code duplicated, block: B:202:0x046e  */
    /* JADX WARN: Code duplicated, block: B:206:0x0489  */
    /* JADX WARN: Code duplicated, block: B:208:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:210:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:214:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:250:0x0575  */
    /* JADX WARN: Code duplicated, block: B:254:0x057f A[LOOP:4: B:224:0x050b->B:254:0x057f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:260:0x059f  */
    /* JADX WARN: Code duplicated, block: B:262:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:264:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:269:0x05f3 A[Catch: all -> 0x05f1, TryCatch #0 {all -> 0x05f1, blocks: (B:266:0x05e1, B:269:0x05f3, B:271:0x05f7, B:272:0x0605, B:273:0x060c), top: B:317:0x05e1 }] */
    /* JADX WARN: Code duplicated, block: B:271:0x05f7 A[Catch: all -> 0x05f1, TryCatch #0 {all -> 0x05f1, blocks: (B:266:0x05e1, B:269:0x05f3, B:271:0x05f7, B:272:0x0605, B:273:0x060c), top: B:317:0x05e1 }] */
    /* JADX WARN: Code duplicated, block: B:272:0x0605 A[Catch: all -> 0x05f1, TryCatch #0 {all -> 0x05f1, blocks: (B:266:0x05e1, B:269:0x05f3, B:271:0x05f7, B:272:0x0605, B:273:0x060c), top: B:317:0x05e1 }] */
    /* JADX WARN: Code duplicated, block: B:277:0x0618  */
    /* JADX WARN: Code duplicated, block: B:280:0x0626  */
    /* JADX WARN: Code duplicated, block: B:283:0x062d  */
    /* JADX WARN: Code duplicated, block: B:284:0x0630  */
    /* JADX WARN: Code duplicated, block: B:287:0x0635  */
    /* JADX WARN: Code duplicated, block: B:289:0x0647  */
    /* JADX WARN: Code duplicated, block: B:290:0x0649  */
    /* JADX WARN: Code duplicated, block: B:293:0x065b  */
    /* JADX WARN: Code duplicated, block: B:303:0x067b  */
    /* JADX WARN: Code duplicated, block: B:305:0x06a0  */
    /* JADX WARN: Code duplicated, block: B:308:0x06b0 A[LOOP:2: B:301:0x0677->B:308:0x06b0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:317:0x05e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:327:0x041b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:333:0x0360 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:347:0x028b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:349:0x03c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:350:0x0328 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:351:0x03c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:352:0x0474 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:353:0x0611 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:355:0x06c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:359:0x06b5 A[EDGE_INSN: B:359:0x06b5->B:310:0x06b5 BREAK  A[LOOP:2: B:301:0x0677->B:308:0x06b0], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:360:0x06b5 A[EDGE_INSN: B:360:0x06b5->B:310:0x06b5 BREAK  A[LOOP:2: B:301:0x0677->B:308:0x06b0], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:361:0x0278 A[EDGE_INSN: B:361:0x0278->B:119:0x0278 BREAK  A[LOOP:1: B:111:0x025d->B:120:0x027a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:363:0x0278 A[EDGE_INSN: B:363:0x0278->B:119:0x0278 BREAK  A[LOOP:1: B:111:0x025d->B:120:0x027a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:364:0x027a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:366:0x06b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:369:0x058c A[EDGE_INSN: B:369:0x058c->B:256:0x058c BREAK  A[LOOP:4: B:224:0x050b->B:254:0x057f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:89:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:91:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:93:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:96:0x0206  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:136:0x02da, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r32v1 */
    /* JADX WARN: Type inference failed for: r32v10 */
    /* JADX WARN: Type inference failed for: r32v11 */
    /* JADX WARN: Type inference failed for: r32v12 */
    /* JADX WARN: Type inference failed for: r32v13 */
    /* JADX WARN: Type inference failed for: r32v15 */
    /* JADX WARN: Type inference failed for: r32v16 */
    /* JADX WARN: Type inference failed for: r32v17 */
    /* JADX WARN: Type inference failed for: r32v18 */
    /* JADX WARN: Type inference failed for: r32v19 */
    /* JADX WARN: Type inference failed for: r32v2 */
    /* JADX WARN: Type inference failed for: r32v21 */
    /* JADX WARN: Type inference failed for: r32v25 */
    /* JADX WARN: Type inference failed for: r32v26 */
    /* JADX WARN: Type inference failed for: r32v27, types: [boolean] */
    /* JADX WARN: Type inference failed for: r32v28 */
    /* JADX WARN: Type inference failed for: r32v29 */
    /* JADX WARN: Type inference failed for: r32v3 */
    /* JADX WARN: Type inference failed for: r32v31 */
    /* JADX WARN: Type inference failed for: r32v32 */
    /* JADX WARN: Type inference failed for: r32v33 */
    /* JADX WARN: Type inference failed for: r32v34 */
    /* JADX WARN: Type inference failed for: r32v35 */
    /* JADX WARN: Type inference failed for: r32v36 */
    /* JADX WARN: Type inference failed for: r32v37 */
    /* JADX WARN: Type inference failed for: r32v38 */
    /* JADX WARN: Type inference failed for: r32v39 */
    /* JADX WARN: Type inference failed for: r32v4 */
    /* JADX WARN: Type inference failed for: r32v40 */
    /* JADX WARN: Type inference failed for: r32v41 */
    /* JADX WARN: Type inference failed for: r32v42 */
    /* JADX WARN: Type inference failed for: r32v43 */
    /* JADX WARN: Type inference failed for: r32v44 */
    /* JADX WARN: Type inference failed for: r32v45 */
    /* JADX WARN: Type inference failed for: r32v46 */
    /* JADX WARN: Type inference failed for: r32v47 */
    /* JADX WARN: Type inference failed for: r32v48 */
    /* JADX WARN: Type inference failed for: r32v49 */
    /* JADX WARN: Type inference failed for: r32v5 */
    /* JADX WARN: Type inference failed for: r32v50 */
    /* JADX WARN: Type inference failed for: r32v51 */
    /* JADX WARN: Type inference failed for: r32v52 */
    /* JADX WARN: Type inference failed for: r32v53 */
    /* JADX WARN: Type inference failed for: r32v54 */
    /* JADX WARN: Type inference failed for: r32v55 */
    /* JADX WARN: Type inference failed for: r32v56 */
    /* JADX WARN: Type inference failed for: r32v57 */
    /* JADX WARN: Type inference failed for: r32v58 */
    /* JADX WARN: Type inference failed for: r32v59 */
    /* JADX WARN: Type inference failed for: r32v6 */
    /* JADX WARN: Type inference failed for: r32v60 */
    /* JADX WARN: Type inference failed for: r32v61 */
    /* JADX WARN: Type inference failed for: r32v62 */
    /* JADX WARN: Type inference failed for: r32v63 */
    /* JADX WARN: Type inference failed for: r32v64 */
    /* JADX WARN: Type inference failed for: r32v65 */
    /* JADX WARN: Type inference failed for: r32v66 */
    /* JADX WARN: Type inference failed for: r32v67 */
    /* JADX WARN: Type inference failed for: r32v7 */
    /* JADX WARN: Type inference failed for: r32v8 */
    /* JADX WARN: Type inference failed for: r32v9 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.util.ArrayList] */
    public final String awaitAsyncRootChannel(ErrorState errorState, File file, boolean z, File file2, String str) throws InterruptedException, IOException {
        String str2;
        ?? r32;
        Object objCreateFailure;
        ?? r33;
        Pair pair;
        int i;
        ?? r12;
        long j;
        long j2;
        ?? r34;
        String strN6RootState;
        String str3;
        ?? r35;
        String str4;
        ?? r36;
        long j3;
        long j4;
        long j5;
        Integer numValueOf;
        String strFailure;
        long jMin;
        long j6;
        String str5;
        boolean z2;
        Object obj;
        String str6;
        ?? r37;
        ?? r38;
        Object objCreateFailure2;
        Object obj2;
        ?? r39;
        ?? r310;
        boolean z3;
        ?? r311;
        ?? r312;
        File file3;
        String strM;
        Dispatcher dispatcher;
        int iHashCode;
        TimeUnit timeUnit;
        int i2;
        String strValueOf;
        long j7;
        String str7;
        String str8;
        int i3;
        ?? IsReady;
        String str9;
        String str10;
        String str11 = "\n";
        String str12 = " slide=";
        File file4 = new File((File) this.port.runningAsyncCalls, ".p98260c/run.log");
        File file5 = new File((File) this.port.runningAsyncCalls, ".p98260c/status");
        long j8 = 0;
        long j9 = 0;
        long j10 = 0;
        while (true) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            awaitAsyncRootChannel$syncAllSupervisorLogs(this, file4, file);
            recordCarrierBootLockIfFired(file2, str, false);
            Regex regex = RootLog.ansi;
            File file6 = file5;
            String strFailure2 = RootLog.failure(readRootLogJson(), this.rootStartedAt, null);
            if (strFailure2 != null && (strFailure2.equals("CMT_ROOT_PROFILE_REJECTED") || !isReady())) {
                Util$$ExternalSyntheticLambda2.m((Object) strFailure2);
                return null;
            }
            long j11 = this.rootStartedAt;
            long j12 = j8;
            long j13 = this.rootBudgetMs;
            long j14 = jElapsedRealtime - j11;
            if (j14 < 0) {
                j14 = 0;
            }
            long j15 = j13 - j14;
            if (j15 < 0) {
                j15 = 0;
            }
            if (j15 <= 0) {
                awaitAsyncRootChannel$syncAllSupervisorLogs(this, file4, file);
                Util$$ExternalSyntheticLambda2.m$1("CMT_ROOT_TIMEOUT");
                return null;
            }
            boolean zIsReady = isReady();
            long j16 = this.rootStartedAt;
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            long j17 = j9;
            long j18 = this.rootBudgetMs;
            long j19 = jElapsedRealtime2 - j16;
            if (j19 < 0) {
                j19 = 0;
            }
            long j20 = j18 - j19;
            if (j20 < 0) {
                j20 = 0;
            }
            if (j20 <= 0) {
                awaitAsyncRootChannel$syncAllSupervisorLogs(this, file4, file);
                Util$$ExternalSyntheticLambda2.m$1("CMT_ROOT_TIMEOUT");
                return null;
            }
            if (zIsReady) {
                awaitAsyncRootChannel$syncAllSupervisorLogs(this, file4, file);
                recordCarrierBootLockIfFired(file2, str, true);
                prepareRootRuntime();
                recordSessionSuHashIfCreated(z);
                this.rootAttempt = null;
                FilesKt.appendText$default(file, "\nCMT_ROOT_CHANNEL_READY uid=0\n");
                return StringsKt.takeLast(131072, FilesKt.readText(file, Charsets.UTF_8));
            }
            try {
                Path path = file6.toPath();
                LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
                if (Files.isRegularFile(path, linkOption)) {
                    long millis = Files.getLastModifiedTime(path, linkOption).toMillis();
                    InputStream inputStreamNewInputStream = Files.newInputStream(path, StandardOpenOption.READ, linkOption);
                    str2 = "CMT_ROOT_TIMEOUT";
                    try {
                        byte[] nBytes = inputStreamNewInputStream.readNBytes(4097);
                        try {
                            inputStreamNewInputStream.close();
                            if (nBytes.length <= 4096 && Files.getLastModifiedTime(path, linkOption).toMillis() == millis) {
                                String str13 = new String(nBytes, Charsets.UTF_8);
                                r36 = "\nCMT_ROOT_CHANNEL_READY uid=0\n";
                                try {
                                    Pair pairP98260Status$app = RootLog.p98260Status$app(str13, millis, this.rootStartedWallTime);
                                    String str14 = millis + ":" + nBytes.length + ":" + (pairP98260Status$app != null ? (String) pairP98260Status$app.first : null) + ":" + (pairP98260Status$app != null ? (String) pairP98260Status$app.second : null);
                                    if (!str14.equals(this.p98260SupervisorStamp)) {
                                        this.p98260SupervisorStamp = str14;
                                        Pair pairP98260Status$app2 = RootLog.p98260Status$app(str13, millis, 1L);
                                        if (pairP98260Status$app2 == null || (str9 = (String) pairP98260Status$app2.first) == null) {
                                            str9 = "UNOBSERVED";
                                        }
                                        if (pairP98260Status$app2 == null || (str10 = (String) pairP98260Status$app2.second) == null) {
                                            str10 = "-";
                                        }
                                        boolean z4 = pairP98260Status$app != null;
                                        FilesKt.appendText$default(file, "\nCMT_P98260_SUPERVISOR state=" + str9 + str12 + str10 + " current=" + z4 + " modifiedAt=" + millis + " requestedAt=" + this.rootStartedWallTime + str11);
                                    }
                                    objCreateFailure = pairP98260Status$app;
                                    r33 = r36;
                                } catch (Throwable th) {
                                    th = th;
                                    r32 = r36;
                                    objCreateFailure = ResultKt.createFailure(th);
                                    r33 = r32;
                                    if (objCreateFailure instanceof Result.Failure) {
                                        objCreateFailure = null;
                                    }
                                    pair = (Pair) objCreateFailure;
                                    i = 20;
                                    if (pair != null) {
                                        j = 250;
                                        str7 = (String) pair.first;
                                        str8 = (String) pair.second;
                                        j2 = 10000;
                                        if (Intrinsics.areEqual(str7, "ROOT")) {
                                            if (j12 == 0) {
                                                j12 = jElapsedRealtime;
                                            }
                                            if (jElapsedRealtime - j12 < 10000) {
                                            }
                                        } else {
                                            j12 = 0;
                                        }
                                        if (Intrinsics.areEqual(str7, "FAILED")) {
                                            i3 = 0;
                                            while (true) {
                                                if (i3 >= i) {
                                                    IsReady = r33;
                                                    break;
                                                }
                                                IsReady = isReady();
                                                if (IsReady != 0) {
                                                    IsReady = r33;
                                                    break;
                                                }
                                                if (!((ShellBridge) this.port.runningSyncCalls).ghostkeyRunning()) {
                                                    IsReady = r33;
                                                } else {
                                                    IsReady = r33;
                                                }
                                                Thread.sleep(250L);
                                                i3++;
                                                i = 20;
                                                IsReady = IsReady;
                                            }
                                            syncSupervisorRunLog(file4, file, true);
                                            if (isReady()) {
                                                prepareRootRuntime();
                                                recordSessionSuHashIfCreated(z);
                                                this.rootAttempt = null;
                                                FilesKt.appendText$default(file, r33);
                                                return StringsKt.takeLast(131072, FilesKt.readText(file, Charsets.UTF_8));
                                            }
                                            if (!((ShellBridge) this.port.runningSyncCalls).ghostkeyRunning()) {
                                                r12 = r33;
                                                r34 = IsReady;
                                                r12 = r33;
                                                r34 = IsReady;
                                                FilesKt.appendText$default(file, ObjectListKt$$ExternalSyntheticOutline0.m("\nCMT_P98260_ROOT_FAILED: supervisor reported failure; provider=", StringsKt.take(12, this.deployedRootHash), str12, str8, " ghostkeyAlive=false\n"));
                                                Util$$ExternalSyntheticLambda2.m$1("CMT_P98260_ROOT_FAILED");
                                                return null;
                                            }
                                        } else {
                                            r12 = r33;
                                            r34 = r33;
                                        }
                                    } else {
                                        r12 = r33;
                                        j = 250;
                                        j2 = 10000;
                                        r34 = r33;
                                    }
                                    r12 = r33;
                                    r34 = IsReady;
                                    r12 = r33;
                                    r34 = IsReady;
                                    r12 = r33;
                                    r34 = IsReady;
                                    strN6RootState = n6RootState(file);
                                    if (strN6RootState != null) {
                                        iHashCode = strN6RootState.hashCode();
                                        str3 = str12;
                                        timeUnit = TimeUnit.SECONDS;
                                        switch (iHashCode) {
                                            case -1404612099:
                                                if (strN6RootState.equals("REBOOTING")) {
                                                    syncSupervisorRunLog(new File(currentN6Paths().runLogFile), file, false);
                                                    if (!isReady()) {
                                                        FilesKt.appendText$default(file, "\nCMT_N6_ROOT_REBOOTING: supervisor rebooting for clean retry\n");
                                                        Util$$ExternalSyntheticLambda2.m$1("CMT_N6_ROOT_REBOOTING");
                                                        return null;
                                                    }
                                                    prepareRootRuntime();
                                                    recordSessionSuHashIfCreated(z);
                                                    this.rootAttempt = null;
                                                    FilesKt.appendText$default(file, r12);
                                                    return StringsKt.takeLast(131072, FilesKt.readText(file, Charsets.UTF_8));
                                                }
                                                break;
                                            case 2342692:
                                                if (strN6RootState.equals("LOST")) {
                                                    for (i2 = 0; i2 < 20; i2++) {
                                                        Thread.sleep(j);
                                                    }
                                                    syncSupervisorRunLog(new File(currentN6Paths().runLogFile), file, false);
                                                    if (isReady()) {
                                                        prepareRootRuntime();
                                                        recordSessionSuHashIfCreated(z);
                                                        this.rootAttempt = null;
                                                        FilesKt.appendText$default(file, r12);
                                                        return StringsKt.takeLast(131072, FilesKt.readText(file, Charsets.UTF_8));
                                                    }
                                                    if (((Process) errorState.revision$delegate).isAlive()) {
                                                        try {
                                                            Process process = (Process) errorState.revision$delegate;
                                                            process.destroyForcibly();
                                                            process.waitFor(2L, timeUnit);
                                                        } catch (Throwable th2) {
                                                            ResultKt.createFailure(th2);
                                                        }
                                                        break;
                                                    }
                                                    boolean zIsAlive = ((Process) errorState.revision$delegate).isAlive();
                                                    strValueOf = zIsAlive ? "pending" : String.valueOf(((Process) errorState.revision$delegate).exitValue());
                                                    FilesKt.appendText$default(file, "\nCMT_N6_ROOT_FAILED: current supervisor reported failure; provider=" + StringsKt.take(12, this.deployedRootHash) + " launcherAlive=" + zIsAlive + " launcherExit=" + strValueOf + str11);
                                                    Util$$ExternalSyntheticLambda2.m$1("CMT_N6_ROOT_FAILED");
                                                    return null;
                                                }
                                                break;
                                            case 2521314:
                                                if (strN6RootState.equals("ROOT")) {
                                                    if (j17 == 0) {
                                                        j17 = jElapsedRealtime;
                                                    }
                                                    if (((Process) errorState.revision$delegate).isAlive()) {
                                                        j7 = 25000;
                                                    } else {
                                                        j7 = j2;
                                                    }
                                                    if (jElapsedRealtime - j17 >= j7) {
                                                        syncSupervisorRunLog(new File(currentN6Paths().runLogFile), file, false);
                                                        if (isReady()) {
                                                            prepareRootRuntime();
                                                            recordSessionSuHashIfCreated(z);
                                                            this.rootAttempt = null;
                                                            FilesKt.appendText$default(file, r12);
                                                            return StringsKt.takeLast(131072, FilesKt.readText(file, Charsets.UTF_8));
                                                        }
                                                        if (((Process) errorState.revision$delegate).isAlive()) {
                                                            try {
                                                                Process process2 = (Process) errorState.revision$delegate;
                                                                process2.destroyForcibly();
                                                                process2.waitFor(2L, timeUnit);
                                                            } catch (Throwable th3) {
                                                                ResultKt.createFailure(th3);
                                                            }
                                                            break;
                                                        }
                                                        boolean zIsAlive2 = ((Process) errorState.revision$delegate).isAlive();
                                                        strValueOf = zIsAlive2 ? "pending" : String.valueOf(((Process) errorState.revision$delegate).exitValue());
                                                        FilesKt.appendText$default(file, "\nCMT_N6_ROOT_FAILED: current supervisor reported failure; provider=" + StringsKt.take(12, this.deployedRootHash) + " launcherAlive=" + zIsAlive2 + " launcherExit=" + strValueOf + str11);
                                                        Util$$ExternalSyntheticLambda2.m$1("CMT_N6_ROOT_FAILED");
                                                        return null;
                                                    }
                                                    j9 = j17;
                                                    r35 = j7;
                                                }
                                                if (this.rootOverTcp) {
                                                    str4 = str11;
                                                    r36 = r35;
                                                } else {
                                                    str4 = str11;
                                                    r36 = r35;
                                                }
                                                long j21 = this.rootStartedAt;
                                                long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                                                long j22 = this.rootBudgetMs;
                                                j3 = jElapsedRealtime3 - j21;
                                                if (j3 < 0) {
                                                    j3 = 0;
                                                }
                                                j4 = j22 - j3;
                                                if (j4 < 0) {
                                                    j5 = 0;
                                                } else {
                                                    j5 = j4;
                                                }
                                                if (j5 > 0) {
                                                    awaitAsyncRootChannel$syncAllSupervisorLogs(this, file4, file);
                                                    Util$$ExternalSyntheticLambda2.m$1(str2);
                                                    return null;
                                                }
                                                Regex regex2 = RootLog.ansi;
                                                String rootLogJson = readRootLogJson();
                                                long j23 = this.rootStartedAt;
                                                if (((Process) errorState.revision$delegate).isAlive()) {
                                                    numValueOf = null;
                                                } else {
                                                    numValueOf = Integer.valueOf(((Process) errorState.revision$delegate).exitValue());
                                                }
                                                strFailure = RootLog.failure(rootLogJson, j23, numValueOf);
                                                if (strFailure == null) {
                                                }
                                                jMin = Math.min(3000L, j5);
                                                j6 = 0;
                                                while (true) {
                                                    if (j6 < jMin) {
                                                        str5 = str4;
                                                        break;
                                                    }
                                                    str5 = str4;
                                                    long jMin2 = Math.min(500L, jMin - j6);
                                                    Thread.sleep(jMin2);
                                                    j6 += jMin2;
                                                    awaitAsyncRootChannel$syncAllSupervisorLogs(this, file4, file);
                                                    if (!CollectionsKt.contains(ArraysKt.toSet(new String[]{"REBOOTING", "FAILED"}), n6RootState(file))) {
                                                        break;
                                                    }
                                                    Regex regex3 = RootLog.ansi;
                                                    if (RootLog.failure(readRootLogJson(), this.rootStartedAt, null) != null) {
                                                        break;
                                                    }
                                                    str4 = str5;
                                                }
                                                str11 = str5;
                                                file5 = file6;
                                                j8 = j12;
                                                str12 = str3;
                                                break;
                                                break;
                                            case 2066319421:
                                                if (strN6RootState.equals("FAILED")) {
                                                    while (i2 < 20) {
                                                        Thread.sleep(j);
                                                    }
                                                    syncSupervisorRunLog(new File(currentN6Paths().runLogFile), file, false);
                                                    if (isReady()) {
                                                        prepareRootRuntime();
                                                        recordSessionSuHashIfCreated(z);
                                                        this.rootAttempt = null;
                                                        FilesKt.appendText$default(file, r12);
                                                        return StringsKt.takeLast(131072, FilesKt.readText(file, Charsets.UTF_8));
                                                    }
                                                    if (((Process) errorState.revision$delegate).isAlive()) {
                                                        Process process3 = (Process) errorState.revision$delegate;
                                                        process3.destroyForcibly();
                                                        process3.waitFor(2L, timeUnit);
                                                        break;
                                                    }
                                                    boolean zIsAlive3 = ((Process) errorState.revision$delegate).isAlive();
                                                    if (zIsAlive3) {
                                                    }
                                                    FilesKt.appendText$default(file, "\nCMT_N6_ROOT_FAILED: current supervisor reported failure; provider=" + StringsKt.take(12, this.deployedRootHash) + " launcherAlive=" + zIsAlive3 + " launcherExit=" + strValueOf + str11);
                                                    Util$$ExternalSyntheticLambda2.m$1("CMT_N6_ROOT_FAILED");
                                                    return null;
                                                }
                                                break;
                                            case 2114565105:
                                                if (strN6RootState.equals("FULLROOT")) {
                                                    if (j17 == 0) {
                                                        j17 = jElapsedRealtime;
                                                    }
                                                    if (((Process) errorState.revision$delegate).isAlive()) {
                                                        j7 = 25000;
                                                    } else {
                                                        j7 = j2;
                                                    }
                                                    if (jElapsedRealtime - j17 >= j7) {
                                                        syncSupervisorRunLog(new File(currentN6Paths().runLogFile), file, false);
                                                        if (isReady()) {
                                                            prepareRootRuntime();
                                                            recordSessionSuHashIfCreated(z);
                                                            this.rootAttempt = null;
                                                            FilesKt.appendText$default(file, r12);
                                                            return StringsKt.takeLast(131072, FilesKt.readText(file, Charsets.UTF_8));
                                                        }
                                                        if (((Process) errorState.revision$delegate).isAlive()) {
                                                            Process process4 = (Process) errorState.revision$delegate;
                                                            process4.destroyForcibly();
                                                            process4.waitFor(2L, timeUnit);
                                                            break;
                                                        }
                                                        boolean zIsAlive4 = ((Process) errorState.revision$delegate).isAlive();
                                                        if (zIsAlive4) {
                                                        }
                                                        FilesKt.appendText$default(file, "\nCMT_N6_ROOT_FAILED: current supervisor reported failure; provider=" + StringsKt.take(12, this.deployedRootHash) + " launcherAlive=" + zIsAlive4 + " launcherExit=" + strValueOf + str11);
                                                        Util$$ExternalSyntheticLambda2.m$1("CMT_N6_ROOT_FAILED");
                                                        return null;
                                                    }
                                                    j9 = j17;
                                                    r35 = j7;
                                                }
                                                if (this.rootOverTcp) {
                                                    str4 = str11;
                                                    r36 = r35;
                                                } else {
                                                    str4 = str11;
                                                    r36 = r35;
                                                }
                                                long j24 = this.rootStartedAt;
                                                long jElapsedRealtime4 = SystemClock.elapsedRealtime();
                                                long j25 = this.rootBudgetMs;
                                                j3 = jElapsedRealtime4 - j24;
                                                if (j3 < 0) {
                                                    j3 = 0;
                                                }
                                                j4 = j25 - j3;
                                                if (j4 < 0) {
                                                    j5 = 0;
                                                } else {
                                                    j5 = j4;
                                                }
                                                if (j5 > 0) {
                                                    awaitAsyncRootChannel$syncAllSupervisorLogs(this, file4, file);
                                                    Util$$ExternalSyntheticLambda2.m$1(str2);
                                                    return null;
                                                }
                                                Regex regex4 = RootLog.ansi;
                                                String rootLogJson2 = readRootLogJson();
                                                long j26 = this.rootStartedAt;
                                                if (((Process) errorState.revision$delegate).isAlive()) {
                                                    numValueOf = null;
                                                } else {
                                                    numValueOf = Integer.valueOf(((Process) errorState.revision$delegate).exitValue());
                                                }
                                                strFailure = RootLog.failure(rootLogJson2, j26, numValueOf);
                                                if (strFailure == null) {
                                                }
                                                jMin = Math.min(3000L, j5);
                                                j6 = 0;
                                                while (true) {
                                                    if (j6 < jMin) {
                                                        str5 = str4;
                                                        break;
                                                        break;
                                                    }
                                                    str5 = str4;
                                                    long jMin3 = Math.min(500L, jMin - j6);
                                                    Thread.sleep(jMin3);
                                                    j6 += jMin3;
                                                    awaitAsyncRootChannel$syncAllSupervisorLogs(this, file4, file);
                                                    if (!CollectionsKt.contains(ArraysKt.toSet(new String[]{"REBOOTING", "FAILED"}), n6RootState(file))) {
                                                        break;
                                                        break;
                                                    }
                                                    Regex regex5 = RootLog.ansi;
                                                    if (RootLog.failure(readRootLogJson(), this.rootStartedAt, null) != null) {
                                                        break;
                                                        break;
                                                    }
                                                    str4 = str5;
                                                }
                                                str11 = str5;
                                                file5 = file6;
                                                j8 = j12;
                                                str12 = str3;
                                                break;
                                                break;
                                        }
                                    } else {
                                        str3 = str12;
                                    }
                                    j9 = 0;
                                    r35 = r34;
                                    if (this.rootOverTcp) {
                                        str4 = str11;
                                        r36 = r35;
                                    } else {
                                        str4 = str11;
                                        r36 = r35;
                                    }
                                    long j27 = this.rootStartedAt;
                                    long jElapsedRealtime5 = SystemClock.elapsedRealtime();
                                    long j28 = this.rootBudgetMs;
                                    j3 = jElapsedRealtime5 - j27;
                                    if (j3 < 0) {
                                        j3 = 0;
                                    }
                                    j4 = j28 - j3;
                                    if (j4 < 0) {
                                        j5 = 0;
                                    } else {
                                        j5 = j4;
                                    }
                                    if (j5 > 0) {
                                        awaitAsyncRootChannel$syncAllSupervisorLogs(this, file4, file);
                                        Util$$ExternalSyntheticLambda2.m$1(str2);
                                        return null;
                                    }
                                    Regex regex6 = RootLog.ansi;
                                    String rootLogJson3 = readRootLogJson();
                                    long j29 = this.rootStartedAt;
                                    if (((Process) errorState.revision$delegate).isAlive()) {
                                        numValueOf = null;
                                    } else {
                                        numValueOf = Integer.valueOf(((Process) errorState.revision$delegate).exitValue());
                                    }
                                    strFailure = RootLog.failure(rootLogJson3, j29, numValueOf);
                                    if (strFailure == null) {
                                    }
                                    jMin = Math.min(3000L, j5);
                                    j6 = 0;
                                    while (true) {
                                        if (j6 < jMin) {
                                            str5 = str4;
                                            break;
                                            break;
                                        }
                                        str5 = str4;
                                        long jMin4 = Math.min(500L, jMin - j6);
                                        Thread.sleep(jMin4);
                                        j6 += jMin4;
                                        awaitAsyncRootChannel$syncAllSupervisorLogs(this, file4, file);
                                        if (!CollectionsKt.contains(ArraysKt.toSet(new String[]{"REBOOTING", "FAILED"}), n6RootState(file))) {
                                            break;
                                            break;
                                        }
                                        Regex regex7 = RootLog.ansi;
                                        if (RootLog.failure(readRootLogJson(), this.rootStartedAt, null) != null) {
                                            break;
                                            break;
                                        }
                                        str4 = str5;
                                    }
                                    str11 = str5;
                                    file5 = file6;
                                    j8 = j12;
                                    str12 = str3;
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            r32 = "\nCMT_ROOT_CHANNEL_READY uid=0\n";
                            objCreateFailure = ResultKt.createFailure(th);
                            r33 = r32;
                        }
                        if (objCreateFailure instanceof Result.Failure) {
                            objCreateFailure = null;
                        }
                        pair = (Pair) objCreateFailure;
                        i = 20;
                        if (pair != null) {
                            j = 250;
                            str7 = (String) pair.first;
                            str8 = (String) pair.second;
                            j2 = 10000;
                            if (Intrinsics.areEqual(str7, "ROOT")) {
                                if (j12 == 0) {
                                    j12 = jElapsedRealtime;
                                }
                                if (jElapsedRealtime - j12 < 10000 && !((ShellBridge) this.port.runningSyncCalls).ghostkeyRunning() && !getAttemptPending()) {
                                    syncSupervisorRunLog(file4, file, true);
                                    if (!isReady()) {
                                        FilesKt.appendText$default(file, ObjectListKt$$ExternalSyntheticOutline0.m("\nCMT_P98260_ROOT_FAILED: supervisor reported failure; provider=", StringsKt.take(12, this.deployedRootHash), str12, str8, " ghostkeyAlive=false\n"));
                                        Util$$ExternalSyntheticLambda2.m$1("CMT_P98260_ROOT_FAILED");
                                        return null;
                                    }
                                    prepareRootRuntime();
                                    recordSessionSuHashIfCreated(z);
                                    this.rootAttempt = null;
                                    FilesKt.appendText$default(file, r33);
                                    return StringsKt.takeLast(131072, FilesKt.readText(file, Charsets.UTF_8));
                                }
                            } else {
                                j12 = 0;
                            }
                            if (Intrinsics.areEqual(str7, "FAILED")) {
                                i3 = 0;
                                while (true) {
                                    if (i3 >= i) {
                                        IsReady = r33;
                                        break;
                                    }
                                    IsReady = isReady();
                                    if (IsReady != 0) {
                                        IsReady = r33;
                                        break;
                                    }
                                    if (!((ShellBridge) this.port.runningSyncCalls).ghostkeyRunning() && !getAttemptPending()) {
                                        IsReady = r33;
                                        break;
                                    }
                                    IsReady = r33;
                                    Thread.sleep(250L);
                                    i3++;
                                    i = 20;
                                    IsReady = IsReady;
                                }
                                syncSupervisorRunLog(file4, file, true);
                                if (isReady()) {
                                    prepareRootRuntime();
                                    recordSessionSuHashIfCreated(z);
                                    this.rootAttempt = null;
                                    FilesKt.appendText$default(file, r33);
                                    return StringsKt.takeLast(131072, FilesKt.readText(file, Charsets.UTF_8));
                                }
                                if (!((ShellBridge) this.port.runningSyncCalls).ghostkeyRunning() && !getAttemptPending()) {
                                    r12 = r33;
                                    r34 = IsReady;
                                    r12 = r33;
                                    r34 = IsReady;
                                    FilesKt.appendText$default(file, ObjectListKt$$ExternalSyntheticOutline0.m("\nCMT_P98260_ROOT_FAILED: supervisor reported failure; provider=", StringsKt.take(12, this.deployedRootHash), str12, str8, " ghostkeyAlive=false\n"));
                                    Util$$ExternalSyntheticLambda2.m$1("CMT_P98260_ROOT_FAILED");
                                    return null;
                                }
                            } else {
                                r12 = r33;
                                r34 = r33;
                            }
                        } else {
                            r12 = r33;
                            j = 250;
                            j2 = 10000;
                            r34 = r33;
                        }
                        r12 = r33;
                        r34 = IsReady;
                        r12 = r33;
                        r34 = IsReady;
                        r12 = r33;
                        r34 = IsReady;
                        strN6RootState = n6RootState(file);
                        if (strN6RootState != null) {
                            iHashCode = strN6RootState.hashCode();
                            str3 = str12;
                            timeUnit = TimeUnit.SECONDS;
                            switch (iHashCode) {
                                case -1404612099:
                                    if (strN6RootState.equals("REBOOTING")) {
                                        syncSupervisorRunLog(new File(currentN6Paths().runLogFile), file, false);
                                        if (!isReady()) {
                                            FilesKt.appendText$default(file, "\nCMT_N6_ROOT_REBOOTING: supervisor rebooting for clean retry\n");
                                            Util$$ExternalSyntheticLambda2.m$1("CMT_N6_ROOT_REBOOTING");
                                            return null;
                                        }
                                        prepareRootRuntime();
                                        recordSessionSuHashIfCreated(z);
                                        this.rootAttempt = null;
                                        FilesKt.appendText$default(file, r12);
                                        return StringsKt.takeLast(131072, FilesKt.readText(file, Charsets.UTF_8));
                                    }
                                    break;
                                case 2342692:
                                    if (strN6RootState.equals("LOST")) {
                                    }
                                    break;
                                case 2521314:
                                    if (strN6RootState.equals("ROOT")) {
                                        if (j17 == 0) {
                                            j17 = jElapsedRealtime;
                                        }
                                        if (((Process) errorState.revision$delegate).isAlive()) {
                                            j7 = 25000;
                                        } else {
                                            j7 = j2;
                                        }
                                        if (jElapsedRealtime - j17 >= j7) {
                                            syncSupervisorRunLog(new File(currentN6Paths().runLogFile), file, false);
                                            if (isReady()) {
                                                prepareRootRuntime();
                                                recordSessionSuHashIfCreated(z);
                                                this.rootAttempt = null;
                                                FilesKt.appendText$default(file, r12);
                                                return StringsKt.takeLast(131072, FilesKt.readText(file, Charsets.UTF_8));
                                            }
                                            if (((Process) errorState.revision$delegate).isAlive()) {
                                                Process process5 = (Process) errorState.revision$delegate;
                                                process5.destroyForcibly();
                                                process5.waitFor(2L, timeUnit);
                                                break;
                                            }
                                            boolean zIsAlive5 = ((Process) errorState.revision$delegate).isAlive();
                                            if (zIsAlive5) {
                                            }
                                            FilesKt.appendText$default(file, "\nCMT_N6_ROOT_FAILED: current supervisor reported failure; provider=" + StringsKt.take(12, this.deployedRootHash) + " launcherAlive=" + zIsAlive5 + " launcherExit=" + strValueOf + str11);
                                            Util$$ExternalSyntheticLambda2.m$1("CMT_N6_ROOT_FAILED");
                                            return null;
                                        }
                                        j9 = j17;
                                        r35 = j7;
                                    }
                                    if (this.rootOverTcp || jElapsedRealtime < j10) {
                                        str4 = str11;
                                        r36 = r35;
                                    } else {
                                        boolean zProbeTcpAgent = probeTcpAgent(requiresFullRootCaps());
                                        if (zProbeTcpAgent) {
                                            str4 = str11;
                                            z2 = zProbeTcpAgent;
                                            str6 = null;
                                            r312 = r35;
                                        } else {
                                            List list = TCP_CLIENTS;
                                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list));
                                            Iterator it = list.iterator();
                                            ?? r313 = r35;
                                            while (it.hasNext()) {
                                                Iterator it2 = it;
                                                arrayList.add(new File((File) this.port.runningAsyncCalls, StringsKt.removePrefix("/tmp/", (String) it.next())).getPath());
                                                it = it2;
                                                r313 = it2;
                                            }
                                            int size = arrayList.size();
                                            int i4 = 0;
                                            ?? r5 = arrayList;
                                            ?? r314 = r313;
                                            while (true) {
                                                if (i4 >= size) {
                                                    str4 = str11;
                                                    z2 = zProbeTcpAgent;
                                                    obj = null;
                                                    break;
                                                }
                                                obj = r5.get(i4);
                                                int i5 = i4 + 1;
                                                String str15 = (String) obj;
                                                try {
                                                    File file7 = new File(str15);
                                                    if (file7.isFile()) {
                                                        r37 = r5;
                                                        try {
                                                            r39 = r37;
                                                            if (RomProfileKt.sha256(new FileInputStream(file7)).equals("2db40816cc9baf701d0acb7e4c70581bdf1c424b318d41053c7426507246e340")) {
                                                                ExistingRoot existingRoot = ExistingRoot.INSTANCE;
                                                                str4 = str11;
                                                                z2 = zProbeTcpAgent;
                                                                try {
                                                                    r310 = r37;
                                                                    if (ExistingRoot.confirmed(Dispatcher.execShell$default(this.port, UnsignedKt.listOf((Object[]) new String[]{str15, "-c", "test \"$(/system/bin/id -u)\" = 0 && printf '\\nCMT_ROOT_UID_0\\n'"}), 5L))) {
                                                                        z3 = true;
                                                                        r311 = r37;
                                                                    }
                                                                    objCreateFailure2 = Boolean.valueOf(z3);
                                                                    r314 = r311;
                                                                } catch (Throwable th5) {
                                                                    th = th5;
                                                                    r38 = r37;
                                                                    objCreateFailure2 = ResultKt.createFailure(th);
                                                                    r314 = r38;
                                                                }
                                                                obj2 = Boolean.FALSE;
                                                                if (objCreateFailure2 instanceof Result.Failure) {
                                                                    objCreateFailure2 = obj2;
                                                                }
                                                                if (((Boolean) objCreateFailure2).booleanValue()) {
                                                                    break;
                                                                }
                                                                str11 = str4;
                                                                i4 = i5;
                                                                r5 = r314;
                                                                zProbeTcpAgent = z2;
                                                                r314 = r314;
                                                            }
                                                            z3 = false;
                                                            r311 = r310;
                                                            objCreateFailure2 = Boolean.valueOf(z3);
                                                            r314 = r311;
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                            str4 = str11;
                                                            z2 = zProbeTcpAgent;
                                                            r38 = r37;
                                                            objCreateFailure2 = ResultKt.createFailure(th);
                                                            r314 = r38;
                                                            obj2 = Boolean.FALSE;
                                                            if (objCreateFailure2 instanceof Result.Failure) {
                                                                objCreateFailure2 = obj2;
                                                            }
                                                            if (((Boolean) objCreateFailure2).booleanValue()) {
                                                                break;
                                                                str6 = (String) obj;
                                                                r312 = r314;
                                                                file3 = new File((File) this.port.readyAsyncCalls, "su");
                                                                r36 = r312;
                                                                if (z2) {
                                                                    r36 = r312;
                                                                    if (file3.isFile()) {
                                                                        if (!RomProfileKt.sha256(new FileInputStream(file3)).equals("d73804baa7276c997bfb1748972363bd36e724109361708d6d83875a75581428")) {
                                                                            Util$$ExternalSyntheticLambda2.m$1("su daemon không đúng hash của kit v3");
                                                                            return null;
                                                                        }
                                                                        j10 = jElapsedRealtime + 60000;
                                                                        FilesKt.appendText$default(file, "\nCMT_ROOT_AGENT_READY: đang mở kênh helper\n");
                                                                        strM = ObjectListKt$$ExternalSyntheticOutline0.m("nohup '", file3.getPath(), "' --daemon > '", new File((File) this.port.executorServiceOrNull, "daemon.log").getPath(), "' 2>&1 < /dev/null &");
                                                                        if (z2) {
                                                                            String strNewToken = newToken();
                                                                            ExistingRoot existingRoot2 = ExistingRoot.INSTANCE;
                                                                            Dispatcher.executeTcpWire(ExistingRoot.commandScript$app(strM, strNewToken), strNewToken, 5L);
                                                                            r36 = r312;
                                                                        } else {
                                                                            dispatcher = this.port;
                                                                            if (str6 == null) {
                                                                                throw new IllegalStateException("Required value was null.");
                                                                            }
                                                                            Dispatcher.execShell$default(dispatcher, UnsignedKt.listOf((Object[]) new String[]{str6, "-c", strM}), 10L);
                                                                            r36 = r312;
                                                                        }
                                                                    }
                                                                } else {
                                                                    r36 = r312;
                                                                    if (file3.isFile()) {
                                                                        if (!RomProfileKt.sha256(new FileInputStream(file3)).equals("d73804baa7276c997bfb1748972363bd36e724109361708d6d83875a75581428")) {
                                                                            Util$$ExternalSyntheticLambda2.m$1("su daemon không đúng hash của kit v3");
                                                                            return null;
                                                                        }
                                                                        j10 = jElapsedRealtime + 60000;
                                                                        FilesKt.appendText$default(file, "\nCMT_ROOT_AGENT_READY: đang mở kênh helper\n");
                                                                        strM = ObjectListKt$$ExternalSyntheticOutline0.m("nohup '", file3.getPath(), "' --daemon > '", new File((File) this.port.executorServiceOrNull, "daemon.log").getPath(), "' 2>&1 < /dev/null &");
                                                                        if (z2) {
                                                                            try {
                                                                                String strNewToken2 = newToken();
                                                                                ExistingRoot existingRoot3 = ExistingRoot.INSTANCE;
                                                                                Dispatcher.executeTcpWire(ExistingRoot.commandScript$app(strM, strNewToken2), strNewToken2, 5L);
                                                                                r36 = r312;
                                                                            } catch (Throwable th7) {
                                                                                ResultKt.createFailure(th7);
                                                                                r36 = r312;
                                                                            }
                                                                        } else {
                                                                            dispatcher = this.port;
                                                                            if (str6 == null) {
                                                                                throw new IllegalStateException("Required value was null.");
                                                                            }
                                                                            Dispatcher.execShell$default(dispatcher, UnsignedKt.listOf((Object[]) new String[]{str6, "-c", strM}), 10L);
                                                                            r36 = r312;
                                                                        }
                                                                    }
                                                                }
                                                                long j210 = this.rootStartedAt;
                                                                long jElapsedRealtime6 = SystemClock.elapsedRealtime();
                                                                long j211 = this.rootBudgetMs;
                                                                j3 = jElapsedRealtime6 - j210;
                                                                if (j3 < 0) {
                                                                    j3 = 0;
                                                                }
                                                                j4 = j211 - j3;
                                                                if (j4 < 0) {
                                                                    j5 = 0;
                                                                } else {
                                                                    j5 = j4;
                                                                }
                                                                if (j5 > 0) {
                                                                    awaitAsyncRootChannel$syncAllSupervisorLogs(this, file4, file);
                                                                    Util$$ExternalSyntheticLambda2.m$1(str2);
                                                                    return null;
                                                                }
                                                                Regex regex8 = RootLog.ansi;
                                                                String rootLogJson4 = readRootLogJson();
                                                                long j212 = this.rootStartedAt;
                                                                if (((Process) errorState.revision$delegate).isAlive()) {
                                                                    numValueOf = null;
                                                                } else {
                                                                    numValueOf = Integer.valueOf(((Process) errorState.revision$delegate).exitValue());
                                                                }
                                                                strFailure = RootLog.failure(rootLogJson4, j212, numValueOf);
                                                                if (strFailure == null) {
                                                                }
                                                                jMin = Math.min(3000L, j5);
                                                                j6 = 0;
                                                                while (true) {
                                                                    if (j6 < jMin) {
                                                                        str5 = str4;
                                                                        break;
                                                                        break;
                                                                    }
                                                                    str5 = str4;
                                                                    long jMin5 = Math.min(500L, jMin - j6);
                                                                    Thread.sleep(jMin5);
                                                                    j6 += jMin5;
                                                                    awaitAsyncRootChannel$syncAllSupervisorLogs(this, file4, file);
                                                                    if (!CollectionsKt.contains(ArraysKt.toSet(new String[]{"REBOOTING", "FAILED"}), n6RootState(file))) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    Regex regex9 = RootLog.ansi;
                                                                    if (RootLog.failure(readRootLogJson(), this.rootStartedAt, null) != null) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    str4 = str5;
                                                                }
                                                                str11 = str5;
                                                                file5 = file6;
                                                                j8 = j12;
                                                                str12 = str3;
                                                            } else {
                                                                str11 = str4;
                                                                i4 = i5;
                                                                r5 = r314;
                                                                zProbeTcpAgent = z2;
                                                                r314 = r314;
                                                            }
                                                        }
                                                        obj2 = Boolean.FALSE;
                                                        if (objCreateFailure2 instanceof Result.Failure) {
                                                            objCreateFailure2 = obj2;
                                                        }
                                                        if (((Boolean) objCreateFailure2).booleanValue()) {
                                                            break;
                                                            break;
                                                        }
                                                        str11 = str4;
                                                        i4 = i5;
                                                        r5 = r314;
                                                        zProbeTcpAgent = z2;
                                                        r314 = r314;
                                                    } else {
                                                        r39 = r5;
                                                    }
                                                    str4 = str11;
                                                    z2 = zProbeTcpAgent;
                                                    r310 = r39;
                                                    z3 = false;
                                                    r311 = r310;
                                                    objCreateFailure2 = Boolean.valueOf(z3);
                                                    r314 = r311;
                                                } catch (Throwable th8) {
                                                    th = th8;
                                                    r37 = r5;
                                                }
                                                obj2 = Boolean.FALSE;
                                                if (objCreateFailure2 instanceof Result.Failure) {
                                                    objCreateFailure2 = obj2;
                                                }
                                                if (((Boolean) objCreateFailure2).booleanValue()) {
                                                    break;
                                                    break;
                                                }
                                                str11 = str4;
                                                i4 = i5;
                                                r5 = r314;
                                                zProbeTcpAgent = z2;
                                                r314 = r314;
                                                break;
                                            }
                                            str6 = (String) obj;
                                            r312 = r314;
                                        }
                                        file3 = new File((File) this.port.readyAsyncCalls, "su");
                                        r36 = r312;
                                        if (z2 || str6 != null) {
                                            r36 = r312;
                                            if (file3.isFile()) {
                                                if (!RomProfileKt.sha256(new FileInputStream(file3)).equals("d73804baa7276c997bfb1748972363bd36e724109361708d6d83875a75581428")) {
                                                    Util$$ExternalSyntheticLambda2.m$1("su daemon không đúng hash của kit v3");
                                                    return null;
                                                }
                                                j10 = jElapsedRealtime + 60000;
                                                FilesKt.appendText$default(file, "\nCMT_ROOT_AGENT_READY: đang mở kênh helper\n");
                                                strM = ObjectListKt$$ExternalSyntheticOutline0.m("nohup '", file3.getPath(), "' --daemon > '", new File((File) this.port.executorServiceOrNull, "daemon.log").getPath(), "' 2>&1 < /dev/null &");
                                                if (z2) {
                                                    String strNewToken3 = newToken();
                                                    ExistingRoot existingRoot4 = ExistingRoot.INSTANCE;
                                                    Dispatcher.executeTcpWire(ExistingRoot.commandScript$app(strM, strNewToken3), strNewToken3, 5L);
                                                    r36 = r312;
                                                } else {
                                                    dispatcher = this.port;
                                                    if (str6 == null) {
                                                        throw new IllegalStateException("Required value was null.");
                                                    }
                                                    Dispatcher.execShell$default(dispatcher, UnsignedKt.listOf((Object[]) new String[]{str6, "-c", strM}), 10L);
                                                    r36 = r312;
                                                }
                                            }
                                        }
                                    }
                                    long j213 = this.rootStartedAt;
                                    long jElapsedRealtime7 = SystemClock.elapsedRealtime();
                                    long j214 = this.rootBudgetMs;
                                    j3 = jElapsedRealtime7 - j213;
                                    if (j3 < 0) {
                                        j3 = 0;
                                    }
                                    j4 = j214 - j3;
                                    if (j4 < 0) {
                                        j5 = 0;
                                    } else {
                                        j5 = j4;
                                    }
                                    if (j5 > 0) {
                                        awaitAsyncRootChannel$syncAllSupervisorLogs(this, file4, file);
                                        Util$$ExternalSyntheticLambda2.m$1(str2);
                                        return null;
                                    }
                                    Regex regex10 = RootLog.ansi;
                                    String rootLogJson5 = readRootLogJson();
                                    long j215 = this.rootStartedAt;
                                    if (((Process) errorState.revision$delegate).isAlive()) {
                                        numValueOf = null;
                                    } else {
                                        numValueOf = Integer.valueOf(((Process) errorState.revision$delegate).exitValue());
                                    }
                                    strFailure = RootLog.failure(rootLogJson5, j215, numValueOf);
                                    if (strFailure == null && (strFailure.equals("CMT_ROOT_PROFILE_REJECTED") || !isReady())) {
                                        Util$$ExternalSyntheticLambda2.m((Object) strFailure);
                                        return null;
                                    }
                                    jMin = Math.min(3000L, j5);
                                    j6 = 0;
                                    while (true) {
                                        if (j6 < jMin) {
                                            str5 = str4;
                                            break;
                                            break;
                                        }
                                        str5 = str4;
                                        long jMin6 = Math.min(500L, jMin - j6);
                                        Thread.sleep(jMin6);
                                        j6 += jMin6;
                                        awaitAsyncRootChannel$syncAllSupervisorLogs(this, file4, file);
                                        if (!CollectionsKt.contains(ArraysKt.toSet(new String[]{"REBOOTING", "FAILED"}), n6RootState(file))) {
                                            break;
                                            break;
                                        }
                                        Regex regex11 = RootLog.ansi;
                                        if (RootLog.failure(readRootLogJson(), this.rootStartedAt, null) != null) {
                                            break;
                                            break;
                                        }
                                        str4 = str5;
                                    }
                                    str11 = str5;
                                    file5 = file6;
                                    j8 = j12;
                                    str12 = str3;
                                    break;
                                    break;
                                case 2066319421:
                                    if (strN6RootState.equals("FAILED")) {
                                    }
                                    break;
                                case 2114565105:
                                    if (strN6RootState.equals("FULLROOT")) {
                                        if (j17 == 0) {
                                            j17 = jElapsedRealtime;
                                        }
                                        if (((Process) errorState.revision$delegate).isAlive()) {
                                            j7 = 25000;
                                        } else {
                                            j7 = j2;
                                        }
                                        if (jElapsedRealtime - j17 >= j7) {
                                            syncSupervisorRunLog(new File(currentN6Paths().runLogFile), file, false);
                                            if (isReady()) {
                                                prepareRootRuntime();
                                                recordSessionSuHashIfCreated(z);
                                                this.rootAttempt = null;
                                                FilesKt.appendText$default(file, r12);
                                                return StringsKt.takeLast(131072, FilesKt.readText(file, Charsets.UTF_8));
                                            }
                                            if (((Process) errorState.revision$delegate).isAlive()) {
                                                Process process6 = (Process) errorState.revision$delegate;
                                                process6.destroyForcibly();
                                                process6.waitFor(2L, timeUnit);
                                                break;
                                            }
                                            boolean zIsAlive6 = ((Process) errorState.revision$delegate).isAlive();
                                            if (zIsAlive6) {
                                            }
                                            FilesKt.appendText$default(file, "\nCMT_N6_ROOT_FAILED: current supervisor reported failure; provider=" + StringsKt.take(12, this.deployedRootHash) + " launcherAlive=" + zIsAlive6 + " launcherExit=" + strValueOf + str11);
                                            Util$$ExternalSyntheticLambda2.m$1("CMT_N6_ROOT_FAILED");
                                            return null;
                                        }
                                        j9 = j17;
                                        r35 = j7;
                                    }
                                    if (this.rootOverTcp) {
                                        str4 = str11;
                                        r36 = r35;
                                    } else {
                                        str4 = str11;
                                        r36 = r35;
                                    }
                                    long j216 = this.rootStartedAt;
                                    long jElapsedRealtime8 = SystemClock.elapsedRealtime();
                                    long j217 = this.rootBudgetMs;
                                    j3 = jElapsedRealtime8 - j216;
                                    if (j3 < 0) {
                                        j3 = 0;
                                    }
                                    j4 = j217 - j3;
                                    if (j4 < 0) {
                                        j5 = 0;
                                    } else {
                                        j5 = j4;
                                    }
                                    if (j5 > 0) {
                                        awaitAsyncRootChannel$syncAllSupervisorLogs(this, file4, file);
                                        Util$$ExternalSyntheticLambda2.m$1(str2);
                                        return null;
                                    }
                                    Regex regex12 = RootLog.ansi;
                                    String rootLogJson6 = readRootLogJson();
                                    long j218 = this.rootStartedAt;
                                    if (((Process) errorState.revision$delegate).isAlive()) {
                                        numValueOf = null;
                                    } else {
                                        numValueOf = Integer.valueOf(((Process) errorState.revision$delegate).exitValue());
                                    }
                                    strFailure = RootLog.failure(rootLogJson6, j218, numValueOf);
                                    if (strFailure == null) {
                                    }
                                    jMin = Math.min(3000L, j5);
                                    j6 = 0;
                                    while (true) {
                                        if (j6 < jMin) {
                                            str5 = str4;
                                            break;
                                            break;
                                        }
                                        str5 = str4;
                                        long jMin7 = Math.min(500L, jMin - j6);
                                        Thread.sleep(jMin7);
                                        j6 += jMin7;
                                        awaitAsyncRootChannel$syncAllSupervisorLogs(this, file4, file);
                                        if (!CollectionsKt.contains(ArraysKt.toSet(new String[]{"REBOOTING", "FAILED"}), n6RootState(file))) {
                                            break;
                                            break;
                                        }
                                        Regex regex13 = RootLog.ansi;
                                        if (RootLog.failure(readRootLogJson(), this.rootStartedAt, null) != null) {
                                            break;
                                            break;
                                        }
                                        str4 = str5;
                                    }
                                    str11 = str5;
                                    file5 = file6;
                                    j8 = j12;
                                    str12 = str3;
                                    break;
                                    break;
                            }
                        } else {
                            str3 = str12;
                        }
                        j9 = 0;
                        r35 = r34;
                        if (this.rootOverTcp) {
                            str4 = str11;
                            r36 = r35;
                        } else {
                            str4 = str11;
                            r36 = r35;
                        }
                        long j219 = this.rootStartedAt;
                        long jElapsedRealtime9 = SystemClock.elapsedRealtime();
                        long j2110 = this.rootBudgetMs;
                        j3 = jElapsedRealtime9 - j219;
                        if (j3 < 0) {
                            j3 = 0;
                        }
                        j4 = j2110 - j3;
                        if (j4 < 0) {
                            j5 = 0;
                        } else {
                            j5 = j4;
                        }
                        if (j5 > 0) {
                            awaitAsyncRootChannel$syncAllSupervisorLogs(this, file4, file);
                            Util$$ExternalSyntheticLambda2.m$1(str2);
                            return null;
                        }
                        Regex regex14 = RootLog.ansi;
                        String rootLogJson7 = readRootLogJson();
                        long j2111 = this.rootStartedAt;
                        if (((Process) errorState.revision$delegate).isAlive()) {
                            numValueOf = null;
                        } else {
                            numValueOf = Integer.valueOf(((Process) errorState.revision$delegate).exitValue());
                        }
                        strFailure = RootLog.failure(rootLogJson7, j2111, numValueOf);
                        if (strFailure == null) {
                        }
                        jMin = Math.min(3000L, j5);
                        j6 = 0;
                        while (true) {
                            if (j6 < jMin) {
                                str5 = str4;
                                break;
                                break;
                            }
                            str5 = str4;
                            long jMin8 = Math.min(500L, jMin - j6);
                            Thread.sleep(jMin8);
                            j6 += jMin8;
                            awaitAsyncRootChannel$syncAllSupervisorLogs(this, file4, file);
                            if (!CollectionsKt.contains(ArraysKt.toSet(new String[]{"REBOOTING", "FAILED"}), n6RootState(file))) {
                                break;
                                break;
                            }
                            Regex regex15 = RootLog.ansi;
                            if (RootLog.failure(readRootLogJson(), this.rootStartedAt, null) != null) {
                                break;
                                break;
                            }
                            str4 = str5;
                        }
                        str11 = str5;
                        file5 = file6;
                        j8 = j12;
                        str12 = str3;
                    } catch (Throwable th9) {
                        r36 = "\nCMT_ROOT_CHANNEL_READY uid=0\n";
                        try {
                            throw th9;
                        } catch (Throwable th10) {
                            ResultKt.closeFinally(inputStreamNewInputStream, th9);
                            throw th10;
                        }
                    }
                } else {
                    str2 = "CMT_ROOT_TIMEOUT";
                }
                r33 = "\nCMT_ROOT_CHANNEL_READY uid=0\n";
                objCreateFailure = null;
            } catch (Throwable th11) {
                th = th11;
                str2 = "CMT_ROOT_TIMEOUT";
            }
            if (objCreateFailure instanceof Result.Failure) {
                objCreateFailure = null;
            }
            pair = (Pair) objCreateFailure;
            i = 20;
            if (pair != null) {
                j = 250;
                str7 = (String) pair.first;
                str8 = (String) pair.second;
                j2 = 10000;
                if (Intrinsics.areEqual(str7, "ROOT")) {
                    if (j12 == 0) {
                        j12 = jElapsedRealtime;
                    }
                    if (jElapsedRealtime - j12 < 10000) {
                    }
                } else {
                    j12 = 0;
                }
                if (Intrinsics.areEqual(str7, "FAILED")) {
                    i3 = 0;
                    while (true) {
                        if (i3 >= i) {
                            IsReady = r33;
                            break;
                        }
                        IsReady = isReady();
                        if (IsReady != 0) {
                            IsReady = r33;
                            break;
                        }
                        if (!((ShellBridge) this.port.runningSyncCalls).ghostkeyRunning()) {
                            IsReady = r33;
                        } else {
                            IsReady = r33;
                        }
                        Thread.sleep(250L);
                        i3++;
                        i = 20;
                        IsReady = IsReady;
                    }
                    syncSupervisorRunLog(file4, file, true);
                    if (isReady()) {
                        prepareRootRuntime();
                        recordSessionSuHashIfCreated(z);
                        this.rootAttempt = null;
                        FilesKt.appendText$default(file, r33);
                        return StringsKt.takeLast(131072, FilesKt.readText(file, Charsets.UTF_8));
                    }
                    if (!((ShellBridge) this.port.runningSyncCalls).ghostkeyRunning()) {
                        r12 = r33;
                        r34 = IsReady;
                        r12 = r33;
                        r34 = IsReady;
                        FilesKt.appendText$default(file, ObjectListKt$$ExternalSyntheticOutline0.m("\nCMT_P98260_ROOT_FAILED: supervisor reported failure; provider=", StringsKt.take(12, this.deployedRootHash), str12, str8, " ghostkeyAlive=false\n"));
                        Util$$ExternalSyntheticLambda2.m$1("CMT_P98260_ROOT_FAILED");
                        return null;
                    }
                } else {
                    r12 = r33;
                    r34 = r33;
                }
            } else {
                r12 = r33;
                j = 250;
                j2 = 10000;
                r34 = r33;
            }
            r12 = r33;
            r34 = IsReady;
            r12 = r33;
            r34 = IsReady;
            r12 = r33;
            r34 = IsReady;
            strN6RootState = n6RootState(file);
            if (strN6RootState != null) {
                iHashCode = strN6RootState.hashCode();
                str3 = str12;
                timeUnit = TimeUnit.SECONDS;
                switch (iHashCode) {
                    case -1404612099:
                        if (strN6RootState.equals("REBOOTING")) {
                            syncSupervisorRunLog(new File(currentN6Paths().runLogFile), file, false);
                            if (!isReady()) {
                                FilesKt.appendText$default(file, "\nCMT_N6_ROOT_REBOOTING: supervisor rebooting for clean retry\n");
                                Util$$ExternalSyntheticLambda2.m$1("CMT_N6_ROOT_REBOOTING");
                                return null;
                            }
                            prepareRootRuntime();
                            recordSessionSuHashIfCreated(z);
                            this.rootAttempt = null;
                            FilesKt.appendText$default(file, r12);
                            return StringsKt.takeLast(131072, FilesKt.readText(file, Charsets.UTF_8));
                        }
                        break;
                    case 2342692:
                        if (strN6RootState.equals("LOST")) {
                        }
                        break;
                    case 2521314:
                        if (strN6RootState.equals("ROOT")) {
                            if (j17 == 0) {
                                j17 = jElapsedRealtime;
                            }
                            if (((Process) errorState.revision$delegate).isAlive()) {
                                j7 = 25000;
                            } else {
                                j7 = j2;
                            }
                            if (jElapsedRealtime - j17 >= j7) {
                                syncSupervisorRunLog(new File(currentN6Paths().runLogFile), file, false);
                                if (isReady()) {
                                    prepareRootRuntime();
                                    recordSessionSuHashIfCreated(z);
                                    this.rootAttempt = null;
                                    FilesKt.appendText$default(file, r12);
                                    return StringsKt.takeLast(131072, FilesKt.readText(file, Charsets.UTF_8));
                                }
                                if (((Process) errorState.revision$delegate).isAlive()) {
                                    Process process7 = (Process) errorState.revision$delegate;
                                    process7.destroyForcibly();
                                    process7.waitFor(2L, timeUnit);
                                    break;
                                }
                                boolean zIsAlive7 = ((Process) errorState.revision$delegate).isAlive();
                                if (zIsAlive7) {
                                }
                                FilesKt.appendText$default(file, "\nCMT_N6_ROOT_FAILED: current supervisor reported failure; provider=" + StringsKt.take(12, this.deployedRootHash) + " launcherAlive=" + zIsAlive7 + " launcherExit=" + strValueOf + str11);
                                Util$$ExternalSyntheticLambda2.m$1("CMT_N6_ROOT_FAILED");
                                return null;
                            }
                            j9 = j17;
                            r35 = j7;
                        }
                        if (this.rootOverTcp) {
                            str4 = str11;
                            r36 = r35;
                        } else {
                            str4 = str11;
                            r36 = r35;
                        }
                        long j2112 = this.rootStartedAt;
                        long jElapsedRealtime10 = SystemClock.elapsedRealtime();
                        long j2113 = this.rootBudgetMs;
                        j3 = jElapsedRealtime10 - j2112;
                        if (j3 < 0) {
                            j3 = 0;
                        }
                        j4 = j2113 - j3;
                        if (j4 < 0) {
                            j5 = 0;
                        } else {
                            j5 = j4;
                        }
                        if (j5 > 0) {
                            awaitAsyncRootChannel$syncAllSupervisorLogs(this, file4, file);
                            Util$$ExternalSyntheticLambda2.m$1(str2);
                            return null;
                        }
                        Regex regex16 = RootLog.ansi;
                        String rootLogJson8 = readRootLogJson();
                        long j2114 = this.rootStartedAt;
                        if (((Process) errorState.revision$delegate).isAlive()) {
                            numValueOf = null;
                        } else {
                            numValueOf = Integer.valueOf(((Process) errorState.revision$delegate).exitValue());
                        }
                        strFailure = RootLog.failure(rootLogJson8, j2114, numValueOf);
                        if (strFailure == null) {
                        }
                        jMin = Math.min(3000L, j5);
                        j6 = 0;
                        while (true) {
                            if (j6 < jMin) {
                                str5 = str4;
                                break;
                                break;
                            }
                            str5 = str4;
                            long jMin9 = Math.min(500L, jMin - j6);
                            Thread.sleep(jMin9);
                            j6 += jMin9;
                            awaitAsyncRootChannel$syncAllSupervisorLogs(this, file4, file);
                            if (!CollectionsKt.contains(ArraysKt.toSet(new String[]{"REBOOTING", "FAILED"}), n6RootState(file))) {
                                break;
                                break;
                            }
                            Regex regex17 = RootLog.ansi;
                            if (RootLog.failure(readRootLogJson(), this.rootStartedAt, null) != null) {
                                break;
                                break;
                            }
                            str4 = str5;
                        }
                        str11 = str5;
                        file5 = file6;
                        j8 = j12;
                        str12 = str3;
                        break;
                        break;
                    case 2066319421:
                        if (strN6RootState.equals("FAILED")) {
                        }
                        break;
                    case 2114565105:
                        if (strN6RootState.equals("FULLROOT")) {
                            if (j17 == 0) {
                                j17 = jElapsedRealtime;
                            }
                            if (((Process) errorState.revision$delegate).isAlive()) {
                                j7 = 25000;
                            } else {
                                j7 = j2;
                            }
                            if (jElapsedRealtime - j17 >= j7) {
                                syncSupervisorRunLog(new File(currentN6Paths().runLogFile), file, false);
                                if (isReady()) {
                                    prepareRootRuntime();
                                    recordSessionSuHashIfCreated(z);
                                    this.rootAttempt = null;
                                    FilesKt.appendText$default(file, r12);
                                    return StringsKt.takeLast(131072, FilesKt.readText(file, Charsets.UTF_8));
                                }
                                if (((Process) errorState.revision$delegate).isAlive()) {
                                    Process process8 = (Process) errorState.revision$delegate;
                                    process8.destroyForcibly();
                                    process8.waitFor(2L, timeUnit);
                                    break;
                                }
                                boolean zIsAlive8 = ((Process) errorState.revision$delegate).isAlive();
                                if (zIsAlive8) {
                                }
                                FilesKt.appendText$default(file, "\nCMT_N6_ROOT_FAILED: current supervisor reported failure; provider=" + StringsKt.take(12, this.deployedRootHash) + " launcherAlive=" + zIsAlive8 + " launcherExit=" + strValueOf + str11);
                                Util$$ExternalSyntheticLambda2.m$1("CMT_N6_ROOT_FAILED");
                                return null;
                            }
                            j9 = j17;
                            r35 = j7;
                        }
                        if (this.rootOverTcp) {
                            str4 = str11;
                            r36 = r35;
                        } else {
                            str4 = str11;
                            r36 = r35;
                        }
                        long j2115 = this.rootStartedAt;
                        long jElapsedRealtime11 = SystemClock.elapsedRealtime();
                        long j2116 = this.rootBudgetMs;
                        j3 = jElapsedRealtime11 - j2115;
                        if (j3 < 0) {
                            j3 = 0;
                        }
                        j4 = j2116 - j3;
                        if (j4 < 0) {
                            j5 = 0;
                        } else {
                            j5 = j4;
                        }
                        if (j5 > 0) {
                            awaitAsyncRootChannel$syncAllSupervisorLogs(this, file4, file);
                            Util$$ExternalSyntheticLambda2.m$1(str2);
                            return null;
                        }
                        Regex regex18 = RootLog.ansi;
                        String rootLogJson9 = readRootLogJson();
                        long j2117 = this.rootStartedAt;
                        if (((Process) errorState.revision$delegate).isAlive()) {
                            numValueOf = null;
                        } else {
                            numValueOf = Integer.valueOf(((Process) errorState.revision$delegate).exitValue());
                        }
                        strFailure = RootLog.failure(rootLogJson9, j2117, numValueOf);
                        if (strFailure == null) {
                        }
                        jMin = Math.min(3000L, j5);
                        j6 = 0;
                        while (true) {
                            if (j6 < jMin) {
                                str5 = str4;
                                break;
                                break;
                            }
                            str5 = str4;
                            long jMin10 = Math.min(500L, jMin - j6);
                            Thread.sleep(jMin10);
                            j6 += jMin10;
                            awaitAsyncRootChannel$syncAllSupervisorLogs(this, file4, file);
                            if (!CollectionsKt.contains(ArraysKt.toSet(new String[]{"REBOOTING", "FAILED"}), n6RootState(file))) {
                                break;
                                break;
                            }
                            Regex regex19 = RootLog.ansi;
                            if (RootLog.failure(readRootLogJson(), this.rootStartedAt, null) != null) {
                                break;
                                break;
                            }
                            str4 = str5;
                        }
                        str11 = str5;
                        file5 = file6;
                        j8 = j12;
                        str12 = str3;
                        break;
                        break;
                }
            } else {
                str3 = str12;
            }
            j9 = 0;
            r35 = r34;
            if (this.rootOverTcp) {
                str4 = str11;
                r36 = r35;
            } else {
                str4 = str11;
                r36 = r35;
            }
            long j2118 = this.rootStartedAt;
            long jElapsedRealtime12 = SystemClock.elapsedRealtime();
            long j2119 = this.rootBudgetMs;
            j3 = jElapsedRealtime12 - j2118;
            if (j3 < 0) {
                j3 = 0;
            }
            j4 = j2119 - j3;
            if (j4 < 0) {
                j5 = 0;
            } else {
                j5 = j4;
            }
            if (j5 > 0) {
                awaitAsyncRootChannel$syncAllSupervisorLogs(this, file4, file);
                Util$$ExternalSyntheticLambda2.m$1(str2);
                return null;
            }
            Regex regex110 = RootLog.ansi;
            String rootLogJson10 = readRootLogJson();
            long j21110 = this.rootStartedAt;
            if (((Process) errorState.revision$delegate).isAlive()) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(((Process) errorState.revision$delegate).exitValue());
            }
            strFailure = RootLog.failure(rootLogJson10, j21110, numValueOf);
            if (strFailure == null) {
            }
            jMin = Math.min(3000L, j5);
            j6 = 0;
            while (true) {
                if (j6 < jMin) {
                    str5 = str4;
                    break;
                    break;
                }
                str5 = str4;
                long jMin11 = Math.min(500L, jMin - j6);
                Thread.sleep(jMin11);
                j6 += jMin11;
                awaitAsyncRootChannel$syncAllSupervisorLogs(this, file4, file);
                if (!CollectionsKt.contains(ArraysKt.toSet(new String[]{"REBOOTING", "FAILED"}), n6RootState(file))) {
                    break;
                    break;
                }
                Regex regex111 = RootLog.ansi;
                if (RootLog.failure(readRootLogJson(), this.rootStartedAt, null) != null) {
                    break;
                    break;
                }
                str4 = str5;
            }
            str11 = str5;
            file5 = file6;
            j8 = j12;
            str12 = str3;
        }
        while (i2 < 20 && !isReady() && (((Process) errorState.revision$delegate).isAlive() || getAttemptPending())) {
            Thread.sleep(j);
        }
        syncSupervisorRunLog(new File(currentN6Paths().runLogFile), file, false);
        if (isReady()) {
            prepareRootRuntime();
            recordSessionSuHashIfCreated(z);
            this.rootAttempt = null;
            FilesKt.appendText$default(file, r12);
            return StringsKt.takeLast(131072, FilesKt.readText(file, Charsets.UTF_8));
        }
        if (((Process) errorState.revision$delegate).isAlive()) {
            Process process9 = (Process) errorState.revision$delegate;
            process9.destroyForcibly();
            process9.waitFor(2L, timeUnit);
        }
        boolean zIsAlive9 = ((Process) errorState.revision$delegate).isAlive();
        if (zIsAlive9) {
        }
        FilesKt.appendText$default(file, "\nCMT_N6_ROOT_FAILED: current supervisor reported failure; provider=" + StringsKt.take(12, this.deployedRootHash) + " launcherAlive=" + zIsAlive9 + " launcherExit=" + strValueOf + str11);
        Util$$ExternalSyntheticLambda2.m$1("CMT_N6_ROOT_FAILED");
        return null;
    }

    public final void cleanupStagedPayloadsIfIdle() {
        Dispatcher dispatcher = this.port;
        if (getAttemptPending()) {
            return;
        }
        String str = this.activeLocalSuPath;
        if (str == null && (str = this.deployedN6SuPath) == null) {
            str = "/data/local/tmp/su";
        }
        boolean zActiveChannelUsesRootSvc = activeChannelUsesRootSvc(str);
        new File((File) dispatcher.executorServiceOrNull, "x9_fixed.so").delete();
        if (zActiveChannelUsesRootSvc) {
            return;
        }
        new File((File) dispatcher.runningAsyncCalls, ".cmtoppo_cve64560.so").delete();
    }

    public final void configureDeployment(RootDeploymentSpec rootDeploymentSpec, String str, boolean z) {
        Object objCreateFailure;
        boolean zProbeTcpAgent;
        validatePendingAttemptBeforeDeploy(rootDeploymentSpec.jobPath, rootDeploymentSpec.profileHash, rootDeploymentSpec.payloadHash);
        boolean z2 = this.rootOverTcp && rootDeploymentSpec.jobPath.equals(this.deployedJob) && Intrinsics.areEqual(rootDeploymentSpec.profileHash, this.deployedProfile) && rootDeploymentSpec.payloadHash.equals(this.deployedRootHash);
        boolean zEquals = rootDeploymentSpec.rootKind.equals("manual");
        this.existingRootOnly = zEquals;
        if (!zEquals) {
            z2 = rootDeploymentSpec.rootKind.equals("async_tcp") || rootDeploymentSpec.payloadHash.equals("f43f0c6d24e5f6fe027be64de58c121ab28fdc9374fab25338b7aabef2e007a8") || z2;
        }
        this.rootOverTcp = z2;
        String str2 = rootDeploymentSpec.rootKind;
        this.deployedRootKind = str2;
        Regex regex = N6RootLifecycle.NC_SOCKET_SU_REGEX;
        N6RootLifecycle.Paths pathsResolvePaths = N6RootLifecycle.resolvePaths(str2, rootDeploymentSpec.payloadHash, rootDeploymentSpec.n6WorkDir, rootDeploymentSpec.n6SuPath);
        this.deployedN6WorkDir = pathsResolvePaths.workDir;
        this.deployedN6SuPath = pathsResolvePaths.suPath;
        if (!rootDeploymentSpec.payloadHash.equals(this.deployedRootHash)) {
            this.activeLocalSuPath = null;
        }
        this.deployedSingleFirePerBoot = N6RootLifecycle.isSingleFirePerBoot(rootDeploymentSpec.payloadHash, rootDeploymentSpec.kernelRootSingleFire);
        if (rootDeploymentSpec.kernelRootMinUptimeSeconds == null) {
            rootDeploymentSpec.rootKind.equals("n6root");
        }
        this.cve64560 = ArraysKt.toSet(new String[]{"async", "async_tcp", "n6root"}).contains(rootDeploymentSpec.rootKind);
        this.rootNeedsMemfd = rootDeploymentSpec.needsMemfd;
        int i = rootDeploymentSpec.ueSettleSeconds;
        this.deployedUeRootSettleSeconds = i;
        this.runtimeAttemptTimeoutMs = rootDeploymentSpec.runtimeAttemptTimeoutMs;
        this.runtimeTimeoutMs = rootDeploymentSpec.runtimeTimeoutMs;
        Long l = rootDeploymentSpec.runtimeSettleSeconds;
        this.runtimeSettleSeconds = l;
        if (i > 0) {
            long jMax = Math.max(l != null ? l.longValue() : 0L, this.deployedUeRootSettleSeconds);
            Long l2 = this.runtimeAttemptTimeoutMs;
            long jLongValue = l2 != null ? l2.longValue() : 600000L;
            Long l3 = this.runtimeTimeoutMs;
            this.rootBudgetMs = Math.max(jLongValue, (jMax * 1000) + (l3 != null ? l3.longValue() : 600000L));
        }
        if (this.deployedSingleFirePerBoot && str.length() > 0) {
            this.lastExtractedCarrierBootId = str;
        }
        this.deployedJob = rootDeploymentSpec.jobPath;
        this.deployedProfile = rootDeploymentSpec.profileHash;
        String str3 = rootDeploymentSpec.phase;
        this.deployedPhase = str3;
        this.deployedRootHash = rootDeploymentSpec.payloadHash;
        this.deployedHelperHash = rootDeploymentSpec.helperHash;
        this.deployedIsVivoProfile = rootDeploymentSpec.isVivoProfile;
        this.deployedKeepLab = rootDeploymentSpec.keepLab;
        this.deployedAllowKeepEnvMaterialize = rootDeploymentSpec.allowKeepEnvMaterialize;
        boolean z3 = zEquals || rootDeploymentSpec.verifyOwnerRootRoute;
        this.verifyOwnerRootRoute = z3;
        if (!z3 || str3.equals("root") || z) {
            return;
        }
        ExistingRoot existingRoot = ExistingRoot.INSTANCE;
        boolean z4 = this.rootOverTcp;
        Iterator it = UnsignedKt.listOf((Object[]) new Boolean[]{Boolean.valueOf(z4), Boolean.valueOf(!z4)}).iterator();
        while (it.hasNext()) {
            boolean zBooleanValue = ((Boolean) it.next()).booleanValue();
            if (zBooleanValue) {
                try {
                    zProbeTcpAgent = probeTcpAgent(requiresFullRootCaps());
                } catch (Throwable th) {
                    objCreateFailure = ResultKt.createFailure(th);
                }
            } else {
                zProbeTcpAgent = probeLocalRoot(requiresFullRootCaps());
            }
            objCreateFailure = Boolean.valueOf(zProbeTcpAgent);
            Object obj = Boolean.FALSE;
            if (objCreateFailure instanceof Result.Failure) {
                objCreateFailure = obj;
            }
            if (((Boolean) objCreateFailure).booleanValue()) {
                this.rootOverTcp = zBooleanValue;
                return;
            }
        }
        Util$$ExternalSyntheticLambda2.m$1("CMT_ROOT_PROBE_UNCONFIRMED: no verified manual root connection");
    }

    public final N6RootLifecycle.Paths currentN6Paths() {
        Regex regex = N6RootLifecycle.NC_SOCKET_SU_REGEX;
        return N6RootLifecycle.resolvePaths(this.deployedRootKind, this.deployedRootHash, this.deployedN6WorkDir, this.deployedN6SuPath);
    }

    public final boolean getAttemptPending() {
        boolean zLockHeld;
        ErrorState errorState = this.rootAttempt;
        if (errorState != null) {
            RootAttempt rootAttempt = (RootAttempt) errorState.active$delegate;
            synchronized (rootAttempt) {
                if (rootAttempt.completed) {
                    zLockHeld = false;
                } else {
                    Process process = (Process) rootAttempt.process;
                    if (process == null || process.isAlive() || !((File) rootAttempt.lockFile).isFile() || Files.isSymbolicLink(((File) rootAttempt.lockFile).toPath())) {
                        zLockHeld = true;
                    } else {
                        zLockHeld = BundleKt.lockHeld((File) rootAttempt.lockFile);
                        if (!zLockHeld) {
                            rootAttempt.completed = true;
                        }
                    }
                }
            }
            if (zLockHeld) {
                return true;
            }
        }
        return false;
    }

    public final boolean isReady() {
        if (!this.rootOverTcp ? probeLocalRoot(requiresFullRootCaps()) : probeTcpAgent(requiresFullRootCaps())) {
            return true;
        }
        if (this.rootOverTcp && probeLocalRoot(requiresFullRootCaps())) {
            this.rootOverTcp = false;
            return true;
        }
        if (this.rootOverTcp || !probeTcpAgent(requiresFullRootCaps())) {
            return false;
        }
        this.rootOverTcp = true;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0028  */
    public final String launchDetachedWorker(String str, boolean z) throws Exception {
        boolean z2;
        execute$default(this, Trace.prepareWorkerLogPrefix(str), 10L);
        boolean z3 = false;
        if (this.rootOverTcp) {
            z2 = false;
        } else {
            String str2 = this.activeLocalSuPath;
            if (str2 == null && (str2 = this.deployedN6SuPath) == null) {
                str2 = "/data/local/tmp/su";
            }
            if (str2.equals("n6cn-init-svc:/tmp/root_cmd.sh")) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        String str3 = z2 ? "CMT_N6CN_DETACHED" : "CMT_WORKER_DETACHED";
        String str4 = z ? "vivo_worker_unexpected_exit" : "worker_unexpected_exit";
        if (!this.rootOverTcp && !z2) {
            String str5 = this.activeLocalSuPath;
            if (activeChannelUsesRootSvc((str5 == null && (str5 = this.deployedN6SuPath) == null) ? "/data/local/tmp/su" : str5)) {
                z3 = true;
            }
        }
        String path = ((File) this.port.readyAsyncCalls).getPath();
        path.getClass();
        Regex regex = SAFE_PATH_REGEX;
        if (!regex.matches("/data/local/tmp/cmtoppo-core/cmt-core")) {
            Util$$ExternalSyntheticLambda2.m("Invalid core path");
            return null;
        }
        if (!regex.matches(str)) {
            Util$$ExternalSyntheticLambda2.m("Invalid jobDir path");
            return null;
        }
        if (!regex.matches("/proc/mounts")) {
            Util$$ExternalSyntheticLambda2.m("Invalid mounts path");
            return null;
        }
        if (!regex.matches(path)) {
            Util$$ExternalSyntheticLambda2.m("Invalid tmp dir");
            return null;
        }
        if (!regex.matches("/system/bin/sh")) {
            Util$$ExternalSyntheticLambda2.m("Invalid sh path");
            return null;
        }
        if (!regex.matches("/system/bin/setsid")) {
            Util$$ExternalSyntheticLambda2.m("Invalid setsid path");
            return null;
        }
        if (!regex.matches("/system/bin/toybox")) {
            Util$$ExternalSyntheticLambda2.m("Invalid toybox path");
            return null;
        }
        if (!regex.matches("/system/bin/sleep")) {
            Util$$ExternalSyntheticLambda2.m("Invalid sleep path");
            return null;
        }
        if (!SAFE_TOKEN_REGEX.matches(str3)) {
            Util$$ExternalSyntheticLambda2.m("Invalid detach tag");
            return null;
        }
        if (!SAFE_CODE_REGEX.matches(str4)) {
            Util$$ExternalSyntheticLambda2.m("Invalid unexpected exit code");
            return null;
        }
        if (!ErrorCode$EnumUnboxingLocalUtility.m726m("^[A-Za-z0-9._-]+$", ".cmt_detached")) {
            Util$$ExternalSyntheticLambda2.m("Invalid tempFilePrefix");
            return null;
        }
        String strConcat = str.concat("/worker.log");
        StringBuilder sb = new StringBuilder();
        sb.append("umask 077\n_cmt_tmpd=$(mktemp -d \"");
        sb.append(path);
        sb.append("/.cmt_detached.XXXXXX\" 2>/dev/null || true)\nif [ -z \"$_cmt_tmpd\" ] || [ ! -d \"$_cmt_tmpd\" ] || [ -L \"$_cmt_tmpd\" ]; then\n  _cmt_tmpd=\"");
        sb.append(path);
        sb.append("\"\nfi\nif [ -r /proc/self/stat ]; then read _cmt_lpid _ < /proc/self/stat; else _cmt_lpid=$(/system/bin/sh -c 'echo $PPID' 2>/dev/null || echo $$); fi\n_cmt_rdy=\"$_cmt_tmpd/.cmt_detached_rdy_${_cmt_lpid}\"\n_cmt_wsh=\"$_cmt_tmpd/.cmt_detached_w_${_cmt_lpid}.sh\"\ntest ! -L \"$_cmt_rdy\" && test ! -L \"$_cmt_wsh\" || exit 1\nrm -f \"$_cmt_rdy\" \"$_cmt_wsh\"\n");
        Trace.appendCgroupMigrationShell(sb, "$_cmt_lpid", "/proc/mounts");
        sb.append("cat << 'CMT_DETACHED_WORKER_EOF' > \"$_cmt_wsh\"\n");
        sb.append("#!");
        sb.append("/system/bin/sh");
        sb.append('\n');
        sb.append("trap '' HUP\n");
        sb.append("for _f in /proc/$$/fd/*; do _n=${_f##*/}; case \"$_n\" in ''|*[!0-9]*) ;; *) if [ \"$_n\" -ge 3 ]; then eval \"exec ${_n}>&-\" 2>/dev/null || true; fi ;; esac; done\n");
        sb.append("_wsh=\"$1\"; _rdy=\"$2\"; _core=\"$3\"; _job=\"$4\"; _mnt=\"$5\"; _sh=\"$6\"\n");
        sb.append("rm -f \"$_wsh\" 2>/dev/null || true\n");
        sb.append("if [ -r /proc/self/stat ]; then read _self _ < /proc/self/stat; else _self=$(\"$_sh\" -c 'echo $PPID' 2>/dev/null || echo $$); fi\n");
        Trace.appendCgroupMigrationShell(sb, "$_self", "$_mnt");
        sb.append("_cg_now=$(tr '\\n' ';' < /proc/self/cgroup 2>/dev/null || echo detached)\n");
        sb.append("printf '");
        sb.append(str3);
        sb.append(" pid=%s cgroup=%s\\n' \"$_self\" \"$_cg_now\"\n");
        sb.append("printf '%s\\n' \"$_self\" > \"$_rdy\"\n");
        if (z3) {
            ObjectListKt$$ExternalSyntheticOutline0.m(sb, "if [ -x \"$_core\" ]; then\n", "  exec \"$_core\" run \"$_job\"\n", "fi\n", "_rc=127\n");
        } else {
            sb.append("\"$_core\" run \"$_job\"\n");
            sb.append("_rc=$?\n");
        }
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, "if [ \"$_rc\" -ne 0 ] && [ ! -s \"$_job/worker.failure\" ] && [ ! -e \"$_job/done\" ] && [ ! -e \"$_job/engine.cancelled\" ]; then\n", "  _own=$(stat -c '%u:%g' \"$_job\" 2>/dev/null || true)\n", "  printf 'REFUSED/FAILED: ", str4);
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, " (rc=%s)\\n' \"$_rc\" > \"$_job/worker.failure.tmp\" &&\n", "  { [ -z \"$_own\" ] || chown \"$_own\" \"$_job/worker.failure.tmp\" 2>/dev/null || true; } &&\n", "  chmod 644 \"$_job/worker.failure.tmp\" 2>/dev/null || true\n", "  mv -f \"$_job/worker.failure.tmp\" \"$_job/worker.failure\" 2>/dev/null || true\n");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, "fi\n", "exit \"$_rc\"\n", "CMT_DETACHED_WORKER_EOF\n", "chmod 700 \"$_cmt_wsh\"\n");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, "if [ -x \"", "/system/bin/setsid", "\" ]; then\n", "  \"");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, "/system/bin/setsid", "\" \"", "/system/bin/sh", "\" \"$_cmt_wsh\" \"$_cmt_wsh\" \"$_cmt_rdy\" \"");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, "/data/local/tmp/cmtoppo-core/cmt-core", "\" \"", str, "\" \"");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, "/proc/mounts", "\" \"", "/system/bin/sh", "\" >> \"");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, strConcat, "\" 2>&1 < /dev/null &\n", "elif [ -x \"", "/system/bin/toybox");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, "\" ]; then\n", "  \"", "/system/bin/toybox", "\" setsid \"");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, "/system/bin/sh", "\" \"$_cmt_wsh\" \"$_cmt_wsh\" \"$_cmt_rdy\" \"", "/data/local/tmp/cmtoppo-core/cmt-core", "\" \"");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, str, "\" \"", "/proc/mounts", "\" \"");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, "/system/bin/sh", "\" >> \"", strConcat, "\" 2>&1 < /dev/null &\n");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, "else\n", "  nohup \"", "/system/bin/sh", "\" \"$_cmt_wsh\" \"$_cmt_wsh\" \"$_cmt_rdy\" \"");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, "/data/local/tmp/cmtoppo-core/cmt-core", "\" \"", str, "\" \"");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, "/proc/mounts", "\" \"", "/system/bin/sh", "\" >> \"");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, strConcat, "\" 2>&1 < /dev/null &\n", "fi\n", "_cmt_i=0\n");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, "while [ ! -s \"$_cmt_rdy\" ] && [ \"$_cmt_i\" -lt 60 ]; do\n", "  if \"", "/system/bin/sleep", "\" 0.05 2>/dev/null; then\n");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, "    _cmt_i=$((_cmt_i + 1))\n", "  else\n", "    \"", "/system/bin/sleep");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, "\" 1 2>/dev/null || sleep 1\n", "    _cmt_i=$((_cmt_i + 10))\n", "  fi\n", "done\n");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, "if [ ! -s \"$_cmt_rdy\" ]; then\n", "  rm -f \"$_cmt_rdy\" \"$_cmt_wsh\"\n", "  if [ \"$_cmt_tmpd\" != \"", path);
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, "\" ]; then rmdir \"$_cmt_tmpd\" 2>/dev/null || true; fi\n", "  printf '", str3, "_TIMEOUT\\n' >&2\n");
        sb.append("  exit 1\n");
        sb.append("fi\n");
        sb.append("rm -f \"$_cmt_rdy\" \"$_cmt_wsh\"\n");
        sb.append("if [ \"$_cmt_tmpd\" != \"");
        sb.append(path);
        sb.append("\" ]; then rmdir \"$_cmt_tmpd\" 2>/dev/null || true; fi\n");
        return execute$default(this, sb.toString(), 20L);
    }

    public final boolean mustForceReextractForDeploy(String str, boolean z) {
        str.getClass();
        Regex regex = N6RootLifecycle.NC_SOCKET_SU_REGEX;
        String str2 = this.lastExtractedCarrierBootId;
        if (!z) {
            return false;
        }
        String string = StringsKt.trim(str).toString();
        return string.length() == 0 || str2 == null || !str2.equals(string);
    }

    /* JADX WARN: Code duplicated, block: B:5:0x0020  */
    public final String n6RootState(File file) {
        Object objCreateFailure;
        String strSupervisorState$app;
        try {
            Path path = new File(currentN6Paths().statusFile).toPath();
            LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
            if (Files.isRegularFile(path, linkOption)) {
                long millis = Files.getLastModifiedTime(path, linkOption).toMillis();
                InputStream inputStreamNewInputStream = Files.newInputStream(path, StandardOpenOption.READ, linkOption);
                try {
                    byte[] nBytes = inputStreamNewInputStream.readNBytes(4097);
                    inputStreamNewInputStream.close();
                    if (nBytes.length > 4096 || Files.getLastModifiedTime(path, linkOption).toMillis() != millis) {
                        objCreateFailure = null;
                    } else {
                        String str = new String(nBytes, Charsets.UTF_8);
                        Regex regex = RootLog.ansi;
                        strSupervisorState$app = RootLog.supervisorState$app(str, millis, this.rootStartedWallTime);
                        String str2 = millis + ":" + nBytes.length + ":" + strSupervisorState$app;
                        if (!str2.equals(this.rootSupervisorStamp)) {
                            this.rootSupervisorStamp = str2;
                            String strSupervisorState$app2 = RootLog.supervisorState$app(str, millis, 1L);
                            if (strSupervisorState$app2 == null) {
                                objCreateFailure = strSupervisorState$app;
                                strSupervisorState$app2 = "UNOBSERVED";
                            }
                            boolean z = strSupervisorState$app != null;
                            FilesKt.appendText$default(file, "\nCMT_ROOT_SUPERVISOR state=" + strSupervisorState$app2 + " current=" + z + " modifiedAt=" + millis + " requestedAt=" + this.rootStartedWallTime + "\n");
                            objCreateFailure = strSupervisorState$app;
                        }
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        ResultKt.closeFinally(inputStreamNewInputStream, th);
                        throw th2;
                    }
                }
            } else {
                objCreateFailure = null;
            }
        } catch (Throwable th3) {
            objCreateFailure = ResultKt.createFailure(th3);
        }
        objCreateFailure = strSupervisorState$app;
        return (String) (objCreateFailure instanceof Result.Failure ? null : objCreateFailure);
    }

    public final void prepareRootRuntime() {
        List<String> listListOf;
        if (this.rootNeedsMemfd) {
            String string = StringsKt.trim(execute$default(this, "cat /proc/sys/kernel/random/boot_id", 10L)).toString();
            if (!BOOT_UUID_REGEX.matches(string)) {
                Util$$ExternalSyntheticLambda2.m$1("Không đọc được boot ID để chuẩn bị bộ nhớ");
                return;
            }
            String string2 = StringsKt.trim(execute$default(this, "test -c /dev/ashmem && stat -c '%t %T' /dev/ashmem", 10L)).toString();
            Pattern patternCompile = Pattern.compile("\\s+");
            patternCompile.getClass();
            string2.getClass();
            Matcher matcher = patternCompile.matcher(string2);
            if (matcher.find()) {
                ArrayList arrayList = new ArrayList(10);
                int iEnd = 0;
                do {
                    arrayList.add(string2.subSequence(iEnd, matcher.start()).toString());
                    iEnd = matcher.end();
                } while (matcher.find());
                arrayList.add(string2.subSequence(iEnd, string2.length()).toString());
                listListOf = arrayList;
            } else {
                listListOf = UnsignedKt.listOf(string2.toString());
            }
            if (listListOf.size() == 2) {
                if (!listListOf.isEmpty()) {
                    for (String str : listListOf) {
                        if (ErrorCode$EnumUnboxingLocalUtility.m727m("[a-fA-F0-9]+", str, str)) {
                        }
                    }
                }
                String strQuote = Trace.quote("/dev/ashmem".concat(string));
                String str2 = (String) listListOf.get(0);
                TuplesKt.checkRadix(16);
                int i = Integer.parseInt(str2, 16);
                String str3 = (String) listListOf.get(1);
                TuplesKt.checkRadix(16);
                int i2 = Integer.parseInt(str3, 16);
                StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("test ! -L ", strQuote, " && { test -e ", strQuote, " || { mknod ");
                sbM3m.append(strQuote);
                sbM3m.append(" c ");
                sbM3m.append(i);
                sbM3m.append(" ");
                sbM3m.append(i2);
                sbM3m.append(" && chmod 666 ");
                sbM3m.append(strQuote);
                sbM3m.append("; }; } && test -c ");
                sbM3m.append(strQuote);
                sbM3m.append(" && stat -c '%t %T' ");
                sbM3m.append(strQuote);
                if (!Intrinsics.areEqual(StringsKt.trim(execute$default(this, sbM3m.toString(), 10L)).toString(), string2)) {
                    Util$$ExternalSyntheticLambda2.m$1("Thiết bị ashmem sau root không khớp");
                    return;
                } else {
                    if (Intrinsics.areEqual(StringsKt.trim(execute$default(this, "/system/bin/runcon u:r:init:s0 /system/bin/setprop sys.use_memfd true && /system/bin/getprop sys.use_memfd", 10L)).toString(), "true")) {
                        return;
                    }
                    Util$$ExternalSyntheticLambda2.m$1("Không thể chuẩn bị bộ nhớ sau khi lấy quyền hệ thống");
                    return;
                }
            }
            Util$$ExternalSyntheticLambda2.m$1("Không xác định được thiết bị ashmem");
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00be  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d2  */
    public final boolean probeLocalRoot(boolean z) {
        Object objCreateFailure;
        Object obj;
        Object objCreateFailure2;
        String strCommandScript$app;
        Object objCreateFailure3;
        Sequence sequence;
        String string;
        String str;
        Dispatcher dispatcher = this.port;
        File file = (File) dispatcher.runningAsyncCalls;
        String str2 = z ? "test \"$(/system/bin/id -u)\" = 0 && printf '\\nCMT_ROOT_UID_0\\n' && /system/bin/grep '^CapEff:' /proc/self/status" : "test \"$(/system/bin/id -u)\" = 0 && printf '\\nCMT_ROOT_UID_0\\n'";
        byte b = 1;
        boolean z2 = Intrinsics.areEqual(this.deployedRootHash, "9f439b1cc34d6b23fdbc6d18721c9575b38e06359f1d544692d58d2931018a53") || Intrinsics.areEqual(this.deployedN6WorkDir, "/data/local/tmp/.n6cn") || Intrinsics.areEqual(this.activeLocalSuPath, "n6cn-init-svc:/tmp/root_cmd.sh");
        boolean z3 = this.deployedRootHash.length() == 0 && ((str = this.deployedN6WorkDir) == null || str.length() == 0);
        if (z2 || z3) {
            Regex regex = N6RootLifecycle.NC_SOCKET_SU_REGEX;
            File file2 = new File(file, "fullroot.ok");
            File file3 = new File(file, ".n6cn/status");
            String strIsN6CnFullRootMarkerReady$safeText = N6RootLifecycle.isN6CnFullRootMarkerReady$safeText(file2);
            if (strIsN6CnFullRootMarkerReady$safeText == null || !StringsKt.contains(strIsN6CnFullRootMarkerReady$safeText, "000001ffffffffff", false)) {
                String strIsN6CnFullRootMarkerReady$safeText2 = N6RootLifecycle.isN6CnFullRootMarkerReady$safeText(file3);
                if (strIsN6CnFullRootMarkerReady$safeText2 != null) {
                    Iterator it = StringsKt.lineSequence(strIsN6CnFullRootMarkerReady$safeText2).iterator();
                    while (true) {
                        LinesIterator linesIterator = (LinesIterator) it;
                        if (linesIterator.hasNext()) {
                            if (!StringsKt__StringsJVMKt.startsWith(StringsKt.trim((String) linesIterator.next()).toString(), "STATE=FULLROOT", false)) {
                            }
                            try {
                                objCreateFailure = Boolean.valueOf(confirmRootProbe(new N6CnInitWireAdapter().execute(10L, str2), z));
                            } catch (Throwable th) {
                                objCreateFailure = ResultKt.createFailure(th);
                            }
                            obj = Boolean.FALSE;
                            if (objCreateFailure instanceof Result.Failure) {
                                objCreateFailure = obj;
                            }
                            if (((Boolean) objCreateFailure).booleanValue()) {
                                this.activeLocalSuPath = "n6cn-init-svc:/tmp/root_cmd.sh";
                                return true;
                            }
                        }
                    }
                }
            } else {
                objCreateFailure = Boolean.valueOf(confirmRootProbe(new N6CnInitWireAdapter().execute(10L, str2), z));
                obj = Boolean.FALSE;
                if (objCreateFailure instanceof Result.Failure) {
                    objCreateFailure = obj;
                }
                if (((Boolean) objCreateFailure).booleanValue()) {
                    this.activeLocalSuPath = "n6cn-init-svc:/tmp/root_cmd.sh";
                    return true;
                }
            }
        }
        Regex regex2 = N6RootLifecycle.NC_SOCKET_SU_REGEX;
        String str3 = this.activeLocalSuPath;
        if (str3 == null) {
            str3 = this.deployedN6SuPath;
        } else {
            if (str3.equals("n6cn-init-svc:/tmp/root_cmd.sh")) {
                str3 = null;
            }
            if (str3 == null) {
                str3 = this.deployedN6SuPath;
            }
        }
        File file4 = (File) dispatcher.readyAsyncCalls;
        ListBuilder listBuilderCreateListBuilder = UnsignedKt.createListBuilder();
        if (str3 != null && (string = StringsKt.trim(str3).toString()) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                listBuilderCreateListBuilder.add(string);
            }
        }
        if (!listBuilderCreateListBuilder.contains("/data/local/tmp/su")) {
            listBuilderCreateListBuilder.add("/data/local/tmp/su");
        }
        if (!listBuilderCreateListBuilder.contains("/data/local/tmp/.n6f/su")) {
            listBuilderCreateListBuilder.add("/data/local/tmp/.n6f/su");
        }
        if (!listBuilderCreateListBuilder.contains("/data/local/tmp/.n6g/su")) {
            listBuilderCreateListBuilder.add("/data/local/tmp/.n6g/su");
        }
        if (!listBuilderCreateListBuilder.contains("/data/local/tmp/.k5/su")) {
            listBuilderCreateListBuilder.add("/data/local/tmp/.k5/su");
        }
        if (!listBuilderCreateListBuilder.contains("/data/local/tmp/.k7/su")) {
            listBuilderCreateListBuilder.add("/data/local/tmp/.k7/su");
        }
        if (!listBuilderCreateListBuilder.contains("/data/local/tmp/.k8/su")) {
            listBuilderCreateListBuilder.add("/data/local/tmp/.k8/su");
        }
        if (!listBuilderCreateListBuilder.contains("/data/local/tmp/.k9/su")) {
            listBuilderCreateListBuilder.add("/data/local/tmp/.k9/su");
        }
        if (!listBuilderCreateListBuilder.contains("/data/local/tmp/.k10/su")) {
            listBuilderCreateListBuilder.add("/data/local/tmp/.k10/su");
        }
        if (!listBuilderCreateListBuilder.contains("/data/local/tmp/.k11/su")) {
            listBuilderCreateListBuilder.add("/data/local/tmp/.k11/su");
        }
        if (!listBuilderCreateListBuilder.contains("/data/local/tmp/.k12/su")) {
            listBuilderCreateListBuilder.add("/data/local/tmp/.k12/su");
        }
        if (!listBuilderCreateListBuilder.contains("/data/local/tmp/.k13/su")) {
            listBuilderCreateListBuilder.add("/data/local/tmp/.k13/su");
        }
        if (!listBuilderCreateListBuilder.contains("/data/local/tmp/.m1/su")) {
            listBuilderCreateListBuilder.add("/data/local/tmp/.m1/su");
        }
        if (!listBuilderCreateListBuilder.contains("/data/local/tmp/.v98260/su")) {
            listBuilderCreateListBuilder.add("/data/local/tmp/.v98260/su");
        }
        List<String> list = EmptyList.INSTANCE;
        if (file4 != null && file4.isDirectory()) {
            try {
                objCreateFailure3 = file4.listFiles();
            } catch (Throwable th2) {
                objCreateFailure3 = ResultKt.createFailure(th2);
            }
            File[] fileArr = (File[]) (objCreateFailure3 instanceof Result.Failure ? null : objCreateFailure3);
            if (fileArr != null) {
                if (fileArr.length == 0) {
                    sequence = EmptySequence.INSTANCE;
                } else {
                    LinesSequence linesSequence = new LinesSequence(b);
                    linesSequence.reader = fileArr;
                    VarHandle.storeStoreFence();
                    sequence = linesSequence;
                }
                FilteringSequence filteringSequence = new FilteringSequence(sequence, true, new RomArchive$$ExternalSyntheticLambda2((byte) 22));
                RuntimeStore$profiles$$inlined$sortedBy$1 runtimeStore$profiles$$inlined$sortedBy$1 = new RuntimeStore$profiles$$inlined$sortedBy$1((byte) 5);
                GeneratorSequence generatorSequence = new GeneratorSequence(b);
                generatorSequence.getInitialValue = filteringSequence;
                generatorSequence.getNextValue = runtimeStore$profiles$$inlined$sortedBy$1;
                VarHandle.storeStoreFence();
                list = SequencesKt.toList(SequencesKt.mapNotNull(generatorSequence, new RomArchive$$ExternalSyntheticLambda2((byte) 23)));
            }
        }
        for (String str4 : list) {
            if (!listBuilderCreateListBuilder.contains(str4)) {
                listBuilderCreateListBuilder.add(str4);
            }
        }
        ListIterator listIterator = UnsignedKt.build(listBuilderCreateListBuilder).listIterator(0);
        while (true) {
            ListBuilder.Itr itr = (ListBuilder.Itr) listIterator;
            if (!itr.hasNext()) {
                return false;
            }
            String str5 = (String) itr.next();
            RegularFileStat regularFileStatStatRegularFile = Dispatcher.statRegularFile(str5);
            if (regularFileStatStatRegularFile != null) {
                Regex regex3 = N6RootLifecycle.NC_SOCKET_SU_REGEX;
                if (N6RootLifecycle.suSizeAllowed(regularFileStatStatRegularFile.size)) {
                    try {
                        String strNewToken = newToken();
                        if (usesNcSocketWire(str5)) {
                            ExistingRoot existingRoot = ExistingRoot.INSTANCE;
                            strCommandScript$app = ExistingRoot.k5InlineCommandScript$app$default(str2, strNewToken);
                        } else {
                            ExistingRoot existingRoot2 = ExistingRoot.INSTANCE;
                            strCommandScript$app = ExistingRoot.commandScript$app(str2, strNewToken);
                        }
                        objCreateFailure2 = Boolean.valueOf(confirmRootProbe(((ShellBridge) dispatcher.runningSyncCalls).exec(UnsignedKt.listOf((Object[]) new String[]{str5, "-c", strCommandScript$app}), 5L, strNewToken), z));
                    } catch (Throwable th3) {
                        objCreateFailure2 = ResultKt.createFailure(th3);
                    }
                    Object obj2 = Boolean.FALSE;
                    if (objCreateFailure2 instanceof Result.Failure) {
                        objCreateFailure2 = obj2;
                    }
                    if (((Boolean) objCreateFailure2).booleanValue()) {
                        this.activeLocalSuPath = str5;
                        return true;
                    }
                } else {
                    continue;
                }
            }
        }
    }

    public final boolean probeTcpAgent(boolean z) {
        Object objCreateFailure;
        String strNewToken = newToken();
        ExistingRoot existingRoot = ExistingRoot.INSTANCE;
        try {
            objCreateFailure = Dispatcher.executeTcpWire(ExistingRoot.commandScript$app(z ? "test \"$(/system/bin/id -u)\" = 0 && printf '\\nCMT_ROOT_UID_0\\n' && /system/bin/grep '^CapEff:' /proc/self/status" : "test \"$(/system/bin/id -u)\" = 0 && printf '\\nCMT_ROOT_UID_0\\n'", strNewToken), strNewToken, 5L);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = null;
        }
        String str = (String) objCreateFailure;
        return str != null && confirmRootProbe(str, z);
    }

    public final String readRootLogJson() throws IOException {
        long j = this.rootStartedAt;
        File file = new File((File) this.port.executorServiceOrNull, "root.log");
        String str = "";
        if (file.isFile()) {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            try {
                long length = randomAccessFile.length();
                long j2 = length - 131072;
                if (j2 < 0) {
                    j2 = 0;
                }
                randomAccessFile.seek(j2);
                byte[] bArr = new byte[(int) (length - randomAccessFile.getFilePointer())];
                int i = randomAccessFile.read(bArr);
                if (i > 0) {
                    str = new String(bArr, 0, i, Charsets.UTF_8);
                }
                randomAccessFile.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    ResultKt.closeFinally(randomAccessFile, th);
                    throw th2;
                }
            }
        }
        String string = new JSONObject().put("startedAt", j).put("output", str).toString();
        string.getClass();
        return string;
    }

    public final void recordCarrierBootLockIfFired(File file, String str, boolean z) {
        if (this.deployedSingleFirePerBoot) {
            N6RootLifecycle.Paths pathsCurrentN6Paths = currentN6Paths();
            Regex regex = N6RootLifecycle.NC_SOCKET_SU_REGEX;
            File file2 = new File(pathsCurrentN6Paths.workDir, "boot_id");
            File file3 = new File(pathsCurrentN6Paths.statusFile);
            boolean z2 = this.deployedSingleFirePerBoot;
            String str2 = this.deployedRootHash;
            str2.getClass();
            if (z2) {
                String string = StringsKt.trim(str).toString();
                if (N6RootLifecycle.BOOT_ID_REGEX.matches(string) && ErrorCode$EnumUnboxingLocalUtility.m726m("^[a-f0-9]{64}$", str2)) {
                    if (!z && !Intrinsics.areEqual(N6RootLifecycle.readNativeCarrierBootId(file2), string)) {
                        File parentFile = file2.getParentFile();
                        if (!Intrinsics.areEqual(parentFile != null ? N6RootLifecycle.readNativeCarrierBootId(new File(parentFile, "cmt_boot_id")) : null, string) && (!Files.isRegularFile(file3.toPath(), LinkOption.NOFOLLOW_LINKS) || file3.length() <= 0)) {
                            return;
                        }
                    }
                    try {
                        N6RootLifecycle.writeCarrierBootRecord$default(file, str, this.deployedRootHash);
                    } catch (Throwable th) {
                        ResultKt.createFailure(th);
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001c  */
    public final void recordSessionSuHashIfCreated(boolean z) {
        Dispatcher dispatcher = this.port;
        if (z || this.existingRootOnly) {
            return;
        }
        String str = this.activeLocalSuPath;
        if (str == null) {
            str = currentN6Paths().suPath;
        } else {
            if (str.equals("n6cn-init-svc:/tmp/root_cmd.sh")) {
                str = null;
            }
            if (str == null) {
                str = currentN6Paths().suPath;
            }
        }
        try {
            RegularFileStat regularFileStatStatRegularFile = Dispatcher.statRegularFile(str);
            if (regularFileStatStatRegularFile != null && ArraysKt.toSet(new Integer[]{0, 2000}).contains(Integer.valueOf(regularFileStatStatRegularFile.uid)) && regularFileStatStatRegularFile.nlink == 1) {
                Regex regex = N6RootLifecycle.NC_SOCKET_SU_REGEX;
                if (N6RootLifecycle.suSizeAllowed(regularFileStatStatRegularFile.size)) {
                    String strSha256 = RomProfileKt.sha256(new FileInputStream(new File(str)));
                    File file = new File((File) dispatcher.readyAsyncCalls, ".cmt-temp-su.sha256");
                    if (Files.isSymbolicLink(file.toPath())) {
                        throw new IllegalStateException("Check failed.");
                    }
                    SimUpgrade simUpgrade = JobStore.Companion;
                    SimUpgrade.atomic(file, strSha256.concat("\n"));
                    String path = file.getPath();
                    path.getClass();
                    Os.chmod(path, 384);
                }
            }
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
    }

    public final boolean requiresFullRootCaps() {
        return Intrinsics.areEqual(this.deployedRootKind, "n6root") || RuntimePackageKt.VIVO_N6ROOT_PRELOAD_HASHES.contains(this.deployedRootHash) || this.deployedIsVivoProfile || ((ShellBridge) this.port.runningSyncCalls).getDeviceIsVivo();
    }

    public final RootWireAdapter resolveLocalAdapter() {
        String str = this.activeLocalSuPath;
        if (str == null && (str = this.deployedN6SuPath) == null) {
            str = "/data/local/tmp/su";
        }
        if (str.equals("n6cn-init-svc:/tmp/root_cmd.sh")) {
            return new N6CnInitWireAdapter();
        }
        if (usesNcSocketWire(str)) {
            LocalSuWireAdapter localSuWireAdapter = new LocalSuWireAdapter((byte) 1);
            localSuWireAdapter.this$0 = this;
            localSuWireAdapter.suPath = str;
            VarHandle.storeStoreFence();
            return localSuWireAdapter;
        }
        LocalSuWireAdapter localSuWireAdapter2 = new LocalSuWireAdapter((byte) 0);
        localSuWireAdapter2.this$0 = this;
        localSuWireAdapter2.suPath = str;
        VarHandle.storeStoreFence();
        return localSuWireAdapter2;
    }

    public final boolean restartAfterTimeout(String str, RomProfile romProfile, String str2, MainActivityKt$App$11$1$2$6$1 mainActivityKt$App$11$1$2$6$1) throws IOException {
        Object objCreateFailure;
        str.getClass();
        str2.getClass();
        if (str.equals(this.deployedJob) && Intrinsics.areEqual(this.deployedPhase, "root") && !this.existingRootOnly && this.rootAttempt != null && this.rootStartedAt > 0 && !this.rootRestartRequested && (romProfile == null || (Intrinsics.areEqual(this.deployedProfile, romProfile.hash) && Intrinsics.areEqual(this.deployedRootHash, str2)))) {
            Regex regex = RootLog.ansi;
            String strFailure = RootLog.failure(readRootLogJson(), this.rootStartedAt, null);
            if (!Intrinsics.areEqual(strFailure, "CMT_ROOT_PROFILE_REJECTED")) {
                long j = this.rootStartedAt;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j2 = this.rootBudgetMs;
                long j3 = jElapsedRealtime - j;
                if (j3 < 0) {
                    j3 = 0;
                }
                long j4 = j2 - j3;
                if (j4 < 0) {
                    j4 = 0;
                }
                boolean z = j4 == 0;
                boolean z2 = romProfile != null && RootLog.rebootsOnFailure(romProfile, strFailure, this.existingRootOnly);
                if ((z || z2) && !isReady() && (!Intrinsics.areEqual(strFailure, "CMT_P98260_ROOT_FAILED") || (!getAttemptPending() && !((ShellBridge) this.port.runningSyncCalls).ghostkeyRunning()))) {
                    this.rootRestartRequested = true;
                    try {
                        mainActivityKt$App$11$1$2$6$1.invoke();
                    } catch (Throwable th) {
                        ResultKt.createFailure(th);
                    }
                    File file = new File((File) this.port.executorServiceOrNull, "root.log");
                    if (z) {
                        strFailure = "timeout";
                    }
                    FilesKt.appendText$default(file, "\nCMT_ROOT_RESTART_REQUESTED reason=" + strFailure + "\n");
                    try {
                        objCreateFailure = Dispatcher.execShell$default(this.port, UnsignedKt.listOf((Object[]) new String[]{"/system/bin/svc", "power", "reboot", "--no-wait"}), 10L);
                    } catch (Throwable th2) {
                        objCreateFailure = ResultKt.createFailure(th2);
                    }
                    if (objCreateFailure instanceof Result.Failure) {
                        try {
                            Dispatcher.execShell$default(this.port, UnsignedKt.listOf("/system/bin/reboot"), 10L);
                        } catch (Throwable th3) {
                            ResultKt.createFailure(th3);
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final void syncSupervisorRunLog(File file, File file2, boolean z) {
        int i = z ? this.p98260LogCopied : this.n6LogCopied;
        if (i >= 32768) {
            return;
        }
        try {
            Path path = file.toPath();
            LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
            if (Files.isRegularFile(path, linkOption)) {
                long millis = Files.getLastModifiedTime(path, linkOption).toMillis();
                long j = this.rootStartedWallTime;
                long j2 = 0;
                if (j > 0 && millis >= j) {
                    long size = Files.size(path);
                    long j3 = z ? this.p98260LogOffset : this.n6LogOffset;
                    if (size >= j3) {
                        j2 = j3;
                    }
                    if (size <= j2) {
                        if (z) {
                            this.p98260LogOffset = j2;
                            return;
                        } else {
                            this.n6LogOffset = j2;
                            return;
                        }
                    }
                    long j4 = size - j2;
                    long j5 = 32768 - i;
                    if (j4 > j5) {
                        j4 = j5;
                    }
                    int iMin = Math.min((int) j4, 8192);
                    if (iMin <= 0) {
                        return;
                    }
                    RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
                    try {
                        randomAccessFile.seek(j2);
                        byte[] bArr = new byte[iMin];
                        int i2 = randomAccessFile.read(bArr);
                        if (i2 > 0) {
                            long j6 = j2 + ((long) i2);
                            if (z) {
                                this.p98260LogOffset = j6;
                                this.p98260LogCopied = i + i2;
                            } else {
                                this.n6LogOffset = j6;
                                this.n6LogCopied = i + i2;
                            }
                            FileOutputStream fileOutputStream = new FileOutputStream(file2, true);
                            try {
                                fileOutputStream.write(bArr, 0, i2);
                                fileOutputStream.getFD().sync();
                                fileOutputStream.close();
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    ResultKt.closeFinally(fileOutputStream, th);
                                    throw th2;
                                }
                            }
                        }
                        randomAccessFile.close();
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            ResultKt.closeFinally(randomAccessFile, th3);
                            throw th4;
                        }
                    }
                }
            }
        } catch (Throwable th5) {
            ResultKt.createFailure(th5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0075  */
    public final boolean usesNcSocketWire(String str) {
        Object objCreateFailure;
        boolean z;
        File file = (File) this.port.readyAsyncCalls;
        Regex regex = N6RootLifecycle.NC_SOCKET_SU_REGEX;
        if (!N6RootLifecycle.NC_SOCKET_SU_REGEX.matches(str)) {
            String path = file.getPath();
            path.getClass();
            String strQuote = Pattern.quote(path);
            strQuote.getClass();
            Pattern patternCompile = Pattern.compile("^" + strQuote + "/\\.((?:k|m)\\d+)/su$");
            patternCompile.getClass();
            if (!patternCompile.matcher(str).matches()) {
                if (!str.equals("/data/local/tmp/su") && !str.equals(new File(file, "su").getPath())) {
                    return false;
                }
                try {
                    File file2 = new File(str);
                    if (Files.isRegularFile(file2.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                        long length = file2.length();
                        if (1 <= length && length < 1025) {
                            String text = FilesKt.readText(file2, Charsets.UTF_8);
                            z = StringsKt__StringsJVMKt.startsWith(text, "#!", false) && StringsKt.contains(text, "nc 127.0.0.1 9999", false);
                        }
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
        }
        return true;
    }

    public final void validatePendingAttemptBeforeDeploy(String str, String str2, String str3) {
        str2.getClass();
        if (getAttemptPending()) {
            if (str.equals(this.deployedJob) && str2.equals(this.deployedProfile) && str3.equals(this.deployedRootHash) && isReady()) {
                this.rootAttempt = null;
            } else {
                Util$$ExternalSyntheticLambda2.m$1("CMT_ROOT_RESTART_REQUIRED: deploy_root_pending");
            }
        }
    }

    public final Object withSpillableWire(String str, String str2, boolean z, Function1 function1) {
        Object objFileCommandScript$app$default;
        ExistingRoot existingRoot = ExistingRoot.INSTANCE;
        Dispatcher dispatcher = this.port;
        String strK5InlineCommandScript$app$default = z ? ExistingRoot.k5InlineCommandScript$app$default(str, str2) : ExistingRoot.commandScript$app(str, str2);
        int i = z ? 3072 : 2048;
        Charset charset = Charsets.UTF_8;
        byte[] bytes = strK5InlineCommandScript$app$default.getBytes(charset);
        bytes.getClass();
        if (bytes.length <= i) {
            return function1.invoke(strK5InlineCommandScript$app$default);
        }
        File file = new File((File) dispatcher.readyAsyncCalls, ObjectListKt$$ExternalSyntheticOutline0.m(z ? ".cmt-k5-" : ".cmt-root-", str2, ".sh"));
        if (!StringsKt__StringsJVMKt.endsWith(str, "\n", false)) {
            str = str.concat("\n");
        }
        byte[] bytes2 = str.getBytes(charset);
        bytes2.getClass();
        String strSha256 = RomProfileKt.sha256(bytes2);
        try {
            if (Files.isSymbolicLink(file.toPath())) {
                throw new IllegalStateException("root script path must not be a symlink");
            }
            SimUpgrade simUpgrade = JobStore.Companion;
            SimUpgrade.atomic(file, bytes2);
            String path = file.getPath();
            path.getClass();
            Os.chmod(path, 384);
            if (z) {
                String path2 = file.getPath();
                path2.getClass();
                objFileCommandScript$app$default = ExistingRoot.k5FileCommandScript$app$default(existingRoot, path2, strSha256, str2);
            } else {
                String path3 = file.getPath();
                path3.getClass();
                objFileCommandScript$app$default = ExistingRoot.fileCommandScript$app$default(existingRoot, path3, strSha256, str2);
            }
            Object objInvoke = function1.invoke(objFileCommandScript$app$default);
            try {
                Files.deleteIfExists(file.toPath());
                return objInvoke;
            } catch (Throwable th) {
                ResultKt.createFailure(th);
                return objInvoke;
            }
        } catch (Throwable th2) {
            try {
                Files.deleteIfExists(file.toPath());
            } catch (Throwable th3) {
                ResultKt.createFailure(th3);
            }
            throw th2;
        }
    }
}
