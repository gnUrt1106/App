package com.xuannguyen.cmtoppo;

import com.xuannguyen.cmtoppo.core.IShellBridge;
import com.xuannguyen.cmtoppo.core.JobStore;
import com.xuannguyen.cmtoppo.core.ShellBroker;
import com.xuannguyen.cmtoppo.core.SimUpgrade;
import com.xuannguyen.cmtoppo.service.Access;
import java.io.File;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainViewModel$captureLiveRootRfDiagnosticJson$2$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ File $activeJob;
    public final /* synthetic */ File $diagCacheFile;
    public final /* synthetic */ MainViewModel $this_runCatching;
    public int I$0;
    public int I$1;
    public /* synthetic */ Object L$0;
    public Ref$ObjectRef L$2;
    public Serializable L$3;
    public byte label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$captureLiveRootRfDiagnosticJson$2$1(MainViewModel mainViewModel, File file, File file2, Continuation continuation) {
        super(2, continuation);
        this.$this_runCatching = mainViewModel;
        this.$activeJob = file;
        this.$diagCacheFile = file2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MainViewModel$captureLiveRootRfDiagnosticJson$2$1 mainViewModel$captureLiveRootRfDiagnosticJson$2$1 = new MainViewModel$captureLiveRootRfDiagnosticJson$2$1(this.$this_runCatching, this.$activeJob, this.$diagCacheFile, continuation);
        mainViewModel$captureLiveRootRfDiagnosticJson$2$1.L$0 = obj;
        return mainViewModel$captureLiveRootRfDiagnosticJson$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MainViewModel$captureLiveRootRfDiagnosticJson$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01af A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:45:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:53:0x013a A[Catch: all -> 0x016b, TryCatch #4 {all -> 0x016b, blocks: (B:46:0x00fe, B:51:0x0118, B:53:0x013a, B:57:0x014a, B:59:0x0155, B:61:0x015f, B:76:0x0188, B:79:0x018f, B:84:0x01bc, B:74:0x0183, B:70:0x0177, B:50:0x0115, B:71:0x017a, B:47:0x010c, B:67:0x016e, B:81:0x01af), top: B:105:0x00fe, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0144  */
    /* JADX WARN: Code duplicated, block: B:64:0x0169  */
    /* JADX WARN: Code duplicated, block: B:76:0x0188 A[Catch: all -> 0x016b, TryCatch #4 {all -> 0x016b, blocks: (B:46:0x00fe, B:51:0x0118, B:53:0x013a, B:57:0x014a, B:59:0x0155, B:61:0x015f, B:76:0x0188, B:79:0x018f, B:84:0x01bc, B:74:0x0183, B:70:0x0177, B:50:0x0115, B:71:0x017a, B:47:0x010c, B:67:0x016e, B:81:0x01af), top: B:105:0x00fe, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:89:0x01e0  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objConnect;
        IShellBridge iShellBridge;
        int i;
        Ref$ObjectRef ref$ObjectRef;
        Object objBridge;
        Ref$ObjectRef ref$ObjectRef2;
        Ref$ObjectRef ref$ObjectRef3;
        int i2;
        Ref$ObjectRef ref$ObjectRef4;
        boolean zRootAvailable;
        int i3;
        File file;
        Ref$ObjectRef ref$ObjectRef5;
        Object objEnsureRoot$default;
        int i4;
        Ref$ObjectRef ref$ObjectRef6;
        File file2;
        String str;
        HandlerContext handlerContext;
        MainViewModel.C00462.AnonymousClass1 anonymousClass1;
        String str2;
        long length;
        String string;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        byte b = this.label;
        File file3 = this.$activeJob;
        MainViewModel mainViewModel = this.$this_runCatching;
        if (b == 0) {
            ResultKt.throwOnFailure(obj);
            ShellBroker shellBroker = mainViewModel.broker;
            this.L$0 = coroutineScope;
            this.label = (byte) 1;
            AtomicInteger atomicInteger = ShellBroker.workerSeq;
            objConnect = shellBroker.connect(null, this);
            if (objConnect != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (b == 1) {
            ResultKt.throwOnFailure(obj);
            objConnect = obj;
        } else {
            if (b == 2) {
                int i5 = this.I$0;
                Ref$ObjectRef ref$ObjectRef7 = (Ref$ObjectRef) this.L$3;
                Ref$ObjectRef ref$ObjectRef8 = this.L$2;
                ResultKt.throwOnFailure(obj);
                ref$ObjectRef2 = ref$ObjectRef8;
                ref$ObjectRef = ref$ObjectRef7;
                i = i5;
                objBridge = obj;
                iShellBridge = (IShellBridge) objBridge;
                ref$ObjectRef3 = ref$ObjectRef;
                i2 = i;
                ref$ObjectRef4 = ref$ObjectRef2;
                ref$ObjectRef3.element = iShellBridge;
                zRootAvailable = ((IShellBridge) ref$ObjectRef4.element).rootAvailable();
                i3 = !zRootAvailable ? 1 : 0;
                if (zRootAvailable) {
                    file = file3;
                    File file4 = new File(file, "vivo-rf-request.json");
                    file2 = new File(file, "vivo-rf-diag-report.json");
                    Files.deleteIfExists(file2.toPath());
                    SimUpgrade simUpgrade = JobStore.Companion;
                    SimUpgrade.atomic(file4, "{\"mode\":\"diagnose\"}\n");
                    ((IShellBridge) ref$ObjectRef4.element).dumpVivoStage2NvBackup(file.getAbsolutePath());
                    if (Files.isRegularFile(file2.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                        length = file2.length();
                        if (2 <= length) {
                            str = null;
                        } else {
                            str = null;
                        }
                    } else {
                        str = null;
                    }
                    Files.deleteIfExists(file4.toPath());
                    Files.deleteIfExists(file2.toPath());
                    if (str != null) {
                        SimUpgrade simUpgrade2 = JobStore.Companion;
                        SimUpgrade.atomic(this.$diagCacheFile, str.concat("\n"));
                        mainViewModel.log("VIVO_RF_AI_ROOT_DIAG_CAPTURED bytes=" + str.length());
                    }
                    if (i3 != 0) {
                        ((IShellBridge) ref$ObjectRef4.element).purgeVivoStage2RootArtifacts(file.getAbsolutePath());
                    }
                    if (i3 == 0) {
                        return str;
                    }
                    DefaultScheduler defaultScheduler = Dispatchers.Default;
                    handlerContext = MainDispatcherLoader.dispatcher.immediate;
                    anonymousClass1 = new MainViewModel.C00462.AnonymousClass1(mainViewModel, null, (byte) 2);
                    this.L$0 = null;
                    this.L$2 = null;
                    this.L$3 = str;
                    this.I$0 = i2;
                    this.I$1 = i3;
                    this.label = (byte) 4;
                    if (DelayKt.withContext(handlerContext, anonymousClass1, this) != coroutineSingletons) {
                        str2 = str;
                    }
                } else {
                    IShellBridge iShellBridge2 = (IShellBridge) ref$ObjectRef4.element;
                    this.L$0 = coroutineScope;
                    this.L$2 = ref$ObjectRef4;
                    this.L$3 = ref$ObjectRef4;
                    this.I$0 = i2;
                    this.I$1 = i3;
                    this.label = (byte) 3;
                    file = file3;
                    ref$ObjectRef5 = ref$ObjectRef4;
                    objEnsureRoot$default = MainViewModel.ensureRoot$default(this.$this_runCatching, iShellBridge2, file, null, this, 12);
                    if (objEnsureRoot$default != coroutineSingletons) {
                        i4 = i2;
                        ref$ObjectRef6 = ref$ObjectRef5;
                        ref$ObjectRef4 = ref$ObjectRef6;
                        ref$ObjectRef6.element = objEnsureRoot$default;
                        i2 = i4;
                        File file5 = new File(file, "vivo-rf-request.json");
                        file2 = new File(file, "vivo-rf-diag-report.json");
                        Files.deleteIfExists(file2.toPath());
                        SimUpgrade simUpgrade3 = JobStore.Companion;
                        SimUpgrade.atomic(file5, "{\"mode\":\"diagnose\"}\n");
                        ((IShellBridge) ref$ObjectRef4.element).dumpVivoStage2NvBackup(file.getAbsolutePath());
                        if (Files.isRegularFile(file2.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                            length = file2.length();
                            if (2 <= length) {
                                str = null;
                            } else {
                                str = null;
                            }
                        } else {
                            str = null;
                        }
                        Files.deleteIfExists(file5.toPath());
                        Files.deleteIfExists(file2.toPath());
                        if (str != null) {
                            SimUpgrade simUpgrade4 = JobStore.Companion;
                            SimUpgrade.atomic(this.$diagCacheFile, str.concat("\n"));
                            mainViewModel.log("VIVO_RF_AI_ROOT_DIAG_CAPTURED bytes=" + str.length());
                        }
                        if (i3 != 0) {
                            ((IShellBridge) ref$ObjectRef4.element).purgeVivoStage2RootArtifacts(file.getAbsolutePath());
                        }
                        if (i3 == 0) {
                            return str;
                        }
                        DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                        handlerContext = MainDispatcherLoader.dispatcher.immediate;
                        anonymousClass1 = new MainViewModel.C00462.AnonymousClass1(mainViewModel, null, (byte) 2);
                        this.L$0 = null;
                        this.L$2 = null;
                        this.L$3 = str;
                        this.I$0 = i2;
                        this.I$1 = i3;
                        this.label = (byte) 4;
                        if (DelayKt.withContext(handlerContext, anonymousClass1, this) != coroutineSingletons) {
                            str2 = str;
                        }
                    }
                }
                return coroutineSingletons;
            }
            if (b == 3) {
                int i6 = this.I$1;
                i4 = this.I$0;
                Ref$ObjectRef ref$ObjectRef9 = (Ref$ObjectRef) this.L$3;
                ref$ObjectRef4 = this.L$2;
                ResultKt.throwOnFailure(obj);
                ref$ObjectRef6 = ref$ObjectRef9;
                file = file3;
                i3 = i6;
                objEnsureRoot$default = obj;
                ref$ObjectRef6.element = objEnsureRoot$default;
                i2 = i4;
                try {
                    File file6 = new File(file, "vivo-rf-request.json");
                    file2 = new File(file, "vivo-rf-diag-report.json");
                    try {
                        Files.deleteIfExists(file2.toPath());
                    } catch (Throwable th) {
                        ResultKt.createFailure(th);
                    }
                    SimUpgrade simUpgrade5 = JobStore.Companion;
                    SimUpgrade.atomic(file6, "{\"mode\":\"diagnose\"}\n");
                    ((IShellBridge) ref$ObjectRef4.element).dumpVivoStage2NvBackup(file.getAbsolutePath());
                    if (Files.isRegularFile(file2.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                        length = file2.length();
                        if (2 <= length || length >= 24577) {
                            str = null;
                        } else {
                            mainViewModel.getClass();
                            String fileTextSafely = MainViewModel.readFileTextSafely(file2, 24576);
                            if (fileTextSafely == null || (string = StringsKt.trim(fileTextSafely).toString()) == null || !StringsKt__StringsJVMKt.startsWith(string, "{", false)) {
                                str = null;
                            } else {
                                str = string;
                            }
                        }
                    } else {
                        str = null;
                    }
                    try {
                        Files.deleteIfExists(file6.toPath());
                    } catch (Throwable th2) {
                        ResultKt.createFailure(th2);
                    }
                    try {
                        Files.deleteIfExists(file2.toPath());
                    } catch (Throwable th3) {
                        ResultKt.createFailure(th3);
                    }
                    if (str != null && !StringsKt.isBlank(str)) {
                        SimUpgrade simUpgrade6 = JobStore.Companion;
                        SimUpgrade.atomic(this.$diagCacheFile, str.concat("\n"));
                        mainViewModel.log("VIVO_RF_AI_ROOT_DIAG_CAPTURED bytes=" + str.length());
                    }
                    if (i3 != 0) {
                        try {
                            ((IShellBridge) ref$ObjectRef4.element).purgeVivoStage2RootArtifacts(file.getAbsolutePath());
                        } catch (Throwable th4) {
                            ResultKt.createFailure(th4);
                        }
                    }
                    if (i3 == 0) {
                        return str;
                    }
                    DefaultScheduler defaultScheduler3 = Dispatchers.Default;
                    handlerContext = MainDispatcherLoader.dispatcher.immediate;
                    anonymousClass1 = new MainViewModel.C00462.AnonymousClass1(mainViewModel, null, (byte) 2);
                    this.L$0 = null;
                    this.L$2 = null;
                    this.L$3 = str;
                    this.I$0 = i2;
                    this.I$1 = i3;
                    this.label = (byte) 4;
                    if (DelayKt.withContext(handlerContext, anonymousClass1, this) != coroutineSingletons) {
                        str2 = str;
                    }
                    return coroutineSingletons;
                } catch (Throwable th5) {
                    if (i3 == 0) {
                        throw th5;
                    }
                    DefaultScheduler defaultScheduler4 = Dispatchers.Default;
                    HandlerContext handlerContext2 = MainDispatcherLoader.dispatcher.immediate;
                    MainViewModel.C00462.AnonymousClass1 anonymousClass2 = new MainViewModel.C00462.AnonymousClass1(mainViewModel, null, (byte) 2);
                    this.L$0 = null;
                    this.L$2 = null;
                    this.L$3 = th5;
                    this.I$0 = i2;
                    this.I$1 = i3;
                    this.label = (byte) 5;
                    if (DelayKt.withContext(handlerContext2, anonymousClass2, this) != coroutineSingletons) {
                        throw th5;
                    }
                }
            } else {
                if (b != 4) {
                    if (b != 5) {
                        Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Throwable th6 = (Throwable) this.L$3;
                    ResultKt.throwOnFailure(obj);
                    throw th6;
                }
                str2 = (String) this.L$3;
                ResultKt.throwOnFailure(obj);
            }
        }
        return str2;
        iShellBridge = (IShellBridge) objConnect;
        i = (iShellBridge.rootAvailable() || (mainViewModel.getAccess() == Access.Active && mainViewModel.getPackageReady())) ? 1 : 0;
        if (i == 0) {
            return null;
        }
        ref$ObjectRef = new Ref$ObjectRef();
        if (iShellBridge.rootAvailable()) {
            ref$ObjectRef3 = ref$ObjectRef;
            i2 = i;
            ref$ObjectRef4 = ref$ObjectRef3;
            ref$ObjectRef3.element = iShellBridge;
            zRootAvailable = ((IShellBridge) ref$ObjectRef4.element).rootAvailable();
            i3 = !zRootAvailable ? 1 : 0;
            if (zRootAvailable) {
                IShellBridge iShellBridge3 = (IShellBridge) ref$ObjectRef4.element;
                this.L$0 = coroutineScope;
                this.L$2 = ref$ObjectRef4;
                this.L$3 = ref$ObjectRef4;
                this.I$0 = i2;
                this.I$1 = i3;
                this.label = (byte) 3;
                file = file3;
                ref$ObjectRef5 = ref$ObjectRef4;
                objEnsureRoot$default = MainViewModel.ensureRoot$default(this.$this_runCatching, iShellBridge3, file, null, this, 12);
                if (objEnsureRoot$default != coroutineSingletons) {
                    i4 = i2;
                    ref$ObjectRef6 = ref$ObjectRef5;
                    ref$ObjectRef4 = ref$ObjectRef6;
                    ref$ObjectRef6.element = objEnsureRoot$default;
                    i2 = i4;
                    File file7 = new File(file, "vivo-rf-request.json");
                    file2 = new File(file, "vivo-rf-diag-report.json");
                    Files.deleteIfExists(file2.toPath());
                    SimUpgrade simUpgrade7 = JobStore.Companion;
                    SimUpgrade.atomic(file7, "{\"mode\":\"diagnose\"}\n");
                    ((IShellBridge) ref$ObjectRef4.element).dumpVivoStage2NvBackup(file.getAbsolutePath());
                    if (Files.isRegularFile(file2.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                        length = file2.length();
                        if (2 <= length) {
                            str = null;
                        } else {
                            str = null;
                        }
                    } else {
                        str = null;
                    }
                    Files.deleteIfExists(file7.toPath());
                    Files.deleteIfExists(file2.toPath());
                    if (str != null) {
                        SimUpgrade simUpgrade8 = JobStore.Companion;
                        SimUpgrade.atomic(this.$diagCacheFile, str.concat("\n"));
                        mainViewModel.log("VIVO_RF_AI_ROOT_DIAG_CAPTURED bytes=" + str.length());
                    }
                    if (i3 != 0) {
                        ((IShellBridge) ref$ObjectRef4.element).purgeVivoStage2RootArtifacts(file.getAbsolutePath());
                    }
                    if (i3 == 0) {
                        return str;
                    }
                    DefaultScheduler defaultScheduler5 = Dispatchers.Default;
                    handlerContext = MainDispatcherLoader.dispatcher.immediate;
                    anonymousClass1 = new MainViewModel.C00462.AnonymousClass1(mainViewModel, null, (byte) 2);
                    this.L$0 = null;
                    this.L$2 = null;
                    this.L$3 = str;
                    this.I$0 = i2;
                    this.I$1 = i3;
                    this.label = (byte) 4;
                    if (DelayKt.withContext(handlerContext, anonymousClass1, this) != coroutineSingletons) {
                        str2 = str;
                        return str2;
                    }
                }
            } else {
                file = file3;
                File file8 = new File(file, "vivo-rf-request.json");
                file2 = new File(file, "vivo-rf-diag-report.json");
                Files.deleteIfExists(file2.toPath());
                SimUpgrade simUpgrade9 = JobStore.Companion;
                SimUpgrade.atomic(file8, "{\"mode\":\"diagnose\"}\n");
                ((IShellBridge) ref$ObjectRef4.element).dumpVivoStage2NvBackup(file.getAbsolutePath());
                if (Files.isRegularFile(file2.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                    length = file2.length();
                    if (2 <= length) {
                        str = null;
                    } else {
                        str = null;
                    }
                } else {
                    str = null;
                }
                Files.deleteIfExists(file8.toPath());
                Files.deleteIfExists(file2.toPath());
                if (str != null) {
                    SimUpgrade simUpgrade10 = JobStore.Companion;
                    SimUpgrade.atomic(this.$diagCacheFile, str.concat("\n"));
                    mainViewModel.log("VIVO_RF_AI_ROOT_DIAG_CAPTURED bytes=" + str.length());
                }
                if (i3 != 0) {
                    ((IShellBridge) ref$ObjectRef4.element).purgeVivoStage2RootArtifacts(file.getAbsolutePath());
                }
                if (i3 == 0) {
                    return str;
                }
                DefaultScheduler defaultScheduler6 = Dispatchers.Default;
                handlerContext = MainDispatcherLoader.dispatcher.immediate;
                anonymousClass1 = new MainViewModel.C00462.AnonymousClass1(mainViewModel, null, (byte) 2);
                this.L$0 = null;
                this.L$2 = null;
                this.L$3 = str;
                this.I$0 = i2;
                this.I$1 = i3;
                this.label = (byte) 4;
                if (DelayKt.withContext(handlerContext, anonymousClass1, this) != coroutineSingletons) {
                    str2 = str;
                    return str2;
                }
            }
        } else {
            this.L$0 = coroutineScope;
            this.L$2 = ref$ObjectRef;
            this.L$3 = ref$ObjectRef;
            this.I$0 = i;
            this.label = (byte) 2;
            objBridge = mainViewModel.bridge("root", this);
            if (objBridge != coroutineSingletons) {
                ref$ObjectRef2 = ref$ObjectRef;
                iShellBridge = (IShellBridge) objBridge;
                ref$ObjectRef3 = ref$ObjectRef;
                i2 = i;
                ref$ObjectRef4 = ref$ObjectRef2;
                ref$ObjectRef3.element = iShellBridge;
                zRootAvailable = ((IShellBridge) ref$ObjectRef4.element).rootAvailable();
                i3 = !zRootAvailable ? 1 : 0;
                if (zRootAvailable) {
                    IShellBridge iShellBridge4 = (IShellBridge) ref$ObjectRef4.element;
                    this.L$0 = coroutineScope;
                    this.L$2 = ref$ObjectRef4;
                    this.L$3 = ref$ObjectRef4;
                    this.I$0 = i2;
                    this.I$1 = i3;
                    this.label = (byte) 3;
                    file = file3;
                    ref$ObjectRef5 = ref$ObjectRef4;
                    objEnsureRoot$default = MainViewModel.ensureRoot$default(this.$this_runCatching, iShellBridge4, file, null, this, 12);
                    if (objEnsureRoot$default != coroutineSingletons) {
                        i4 = i2;
                        ref$ObjectRef6 = ref$ObjectRef5;
                        ref$ObjectRef4 = ref$ObjectRef6;
                        ref$ObjectRef6.element = objEnsureRoot$default;
                        i2 = i4;
                        File file9 = new File(file, "vivo-rf-request.json");
                        file2 = new File(file, "vivo-rf-diag-report.json");
                        Files.deleteIfExists(file2.toPath());
                        SimUpgrade simUpgrade11 = JobStore.Companion;
                        SimUpgrade.atomic(file9, "{\"mode\":\"diagnose\"}\n");
                        ((IShellBridge) ref$ObjectRef4.element).dumpVivoStage2NvBackup(file.getAbsolutePath());
                        if (Files.isRegularFile(file2.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                            length = file2.length();
                            if (2 <= length) {
                                str = null;
                            } else {
                                str = null;
                            }
                        } else {
                            str = null;
                        }
                        Files.deleteIfExists(file9.toPath());
                        Files.deleteIfExists(file2.toPath());
                        if (str != null) {
                            SimUpgrade simUpgrade12 = JobStore.Companion;
                            SimUpgrade.atomic(this.$diagCacheFile, str.concat("\n"));
                            mainViewModel.log("VIVO_RF_AI_ROOT_DIAG_CAPTURED bytes=" + str.length());
                        }
                        if (i3 != 0) {
                            ((IShellBridge) ref$ObjectRef4.element).purgeVivoStage2RootArtifacts(file.getAbsolutePath());
                        }
                        if (i3 == 0) {
                            return str;
                        }
                        DefaultScheduler defaultScheduler7 = Dispatchers.Default;
                        handlerContext = MainDispatcherLoader.dispatcher.immediate;
                        anonymousClass1 = new MainViewModel.C00462.AnonymousClass1(mainViewModel, null, (byte) 2);
                        this.L$0 = null;
                        this.L$2 = null;
                        this.L$3 = str;
                        this.I$0 = i2;
                        this.I$1 = i3;
                        this.label = (byte) 4;
                        if (DelayKt.withContext(handlerContext, anonymousClass1, this) != coroutineSingletons) {
                            str2 = str;
                            return str2;
                        }
                    }
                } else {
                    file = file3;
                    File file10 = new File(file, "vivo-rf-request.json");
                    file2 = new File(file, "vivo-rf-diag-report.json");
                    Files.deleteIfExists(file2.toPath());
                    SimUpgrade simUpgrade13 = JobStore.Companion;
                    SimUpgrade.atomic(file10, "{\"mode\":\"diagnose\"}\n");
                    ((IShellBridge) ref$ObjectRef4.element).dumpVivoStage2NvBackup(file.getAbsolutePath());
                    if (Files.isRegularFile(file2.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                        length = file2.length();
                        if (2 <= length) {
                            str = null;
                        } else {
                            str = null;
                        }
                    } else {
                        str = null;
                    }
                    Files.deleteIfExists(file10.toPath());
                    Files.deleteIfExists(file2.toPath());
                    if (str != null) {
                        SimUpgrade simUpgrade14 = JobStore.Companion;
                        SimUpgrade.atomic(this.$diagCacheFile, str.concat("\n"));
                        mainViewModel.log("VIVO_RF_AI_ROOT_DIAG_CAPTURED bytes=" + str.length());
                    }
                    if (i3 != 0) {
                        ((IShellBridge) ref$ObjectRef4.element).purgeVivoStage2RootArtifacts(file.getAbsolutePath());
                    }
                    if (i3 == 0) {
                        return str;
                    }
                    DefaultScheduler defaultScheduler8 = Dispatchers.Default;
                    handlerContext = MainDispatcherLoader.dispatcher.immediate;
                    anonymousClass1 = new MainViewModel.C00462.AnonymousClass1(mainViewModel, null, (byte) 2);
                    this.L$0 = null;
                    this.L$2 = null;
                    this.L$3 = str;
                    this.I$0 = i2;
                    this.I$1 = i3;
                    this.label = (byte) 4;
                    if (DelayKt.withContext(handlerContext, anonymousClass1, this) != coroutineSingletons) {
                        str2 = str;
                        return str2;
                    }
                }
            }
        }
        return coroutineSingletons;
    }
}
