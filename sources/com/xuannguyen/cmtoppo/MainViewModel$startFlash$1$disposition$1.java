package com.xuannguyen.cmtoppo;

import com.xuannguyen.cmtoppo.core.FlashFailureDisposition;
import com.xuannguyen.cmtoppo.core.FlashLaunchCoordinator;
import com.xuannguyen.cmtoppo.core.LedgerQuery;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.SessionLedger;
import com.xuannguyen.cmtoppo.core.SimPreparation;
import com.xuannguyen.cmtoppo.core.WorkerObservation;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainViewModel$startFlash$1$disposition$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Exception $e;
    public final /* synthetic */ int $failureBootCount;
    public final /* synthetic */ String $failureBootStamp;
    public final /* synthetic */ boolean $failurePendingWorker;
    public final /* synthetic */ RomProfile $failureProfile;
    public final /* synthetic */ String $failureSlot;
    public final /* synthetic */ boolean $failureVivoPreKSuccess;
    public final /* synthetic */ boolean $failureWipeData;
    public final /* synthetic */ File $j;
    public final /* synthetic */ String $rawFailure;
    public final /* synthetic */ MainViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$startFlash$1$disposition$1(File file, RomProfile romProfile, String str, int i, String str2, MainViewModel mainViewModel, boolean z, boolean z2, boolean z3, Exception exc, String str3, Continuation continuation) {
        super(2, continuation);
        this.$j = file;
        this.$failureProfile = romProfile;
        this.$failureSlot = str;
        this.$failureBootCount = i;
        this.$failureBootStamp = str2;
        this.this$0 = mainViewModel;
        this.$failureWipeData = z;
        this.$failurePendingWorker = z2;
        this.$failureVivoPreKSuccess = z3;
        this.$e = exc;
        this.$rawFailure = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MainViewModel$startFlash$1$disposition$1(this.$j, this.$failureProfile, this.$failureSlot, this.$failureBootCount, this.$failureBootStamp, this.this$0, this.$failureWipeData, this.$failurePendingWorker, this.$failureVivoPreKSuccess, this.$e, this.$rawFailure, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MainViewModel$startFlash$1$disposition$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006c  */
    /* JADX WARN: Code duplicated, block: B:49:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:54:0x00da  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:64:0x0112  */
    /* JADX WARN: Code duplicated, block: B:93:0x011c A[SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        boolean z;
        Object objCreateFailure;
        Object objCreateFailure2;
        List list;
        Iterator it;
        Object objCreateFailure3;
        Object obj2;
        Object objCreateFailure4;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        ResultKt.throwOnFailure(obj);
        List list2 = FlashLaunchCoordinator.VIVO_POST_WRITE_MARKERS;
        boolean z2 = this.this$0.ue;
        String message = this.$e.getMessage();
        if (message == null) {
            message = "";
        }
        String str = this.$failureSlot;
        String str2 = this.$failureBootStamp;
        String str3 = this.$rawFailure;
        ErrorCode$EnumUnboxingLocalUtility.m(str, str2, str3);
        boolean z3 = false;
        File file = this.$j;
        RomProfile romProfile = this.$failureProfile;
        if (!z2 || (!(romProfile.getPublicOem() || romProfile.getSuperSync()) || this.$failureWipeData)) {
            z = false;
        } else {
            try {
                objCreateFailure4 = Boolean.valueOf(!Files.notExists(new File(file, "worker.requested").toPath(), LinkOption.NOFOLLOW_LINKS));
            } catch (Throwable th) {
                objCreateFailure4 = ResultKt.createFailure(th);
            }
            Object obj3 = Boolean.FALSE;
            if (objCreateFailure4 instanceof Result.Failure) {
                objCreateFailure4 = obj3;
            }
            if (((Boolean) objCreateFailure4).booleanValue()) {
                z = false;
            } else {
                z = true;
            }
        }
        boolean z4 = romProfile.getSimUpgrade() && SimPreparation.INSTANCE.sourceChanged(message) && !this.$failurePendingWorker;
        if (romProfile.isVivo() && Intrinsics.areEqual(romProfile.deliveryFormat, "raw_zip") && StringsKt.contains(str3, "vivo_package_integrity", false)) {
            if (!this.$failureVivoPreKSuccess) {
                try {
                    objCreateFailure2 = Boolean.valueOf(!Files.notExists(new File(file, "vivo.outer.staged").toPath(), LinkOption.NOFOLLOW_LINKS));
                } catch (Throwable th2) {
                    objCreateFailure2 = ResultKt.createFailure(th2);
                }
                Object obj4 = Boolean.FALSE;
                if (objCreateFailure2 instanceof Result.Failure) {
                    objCreateFailure2 = obj4;
                }
                if (((Boolean) objCreateFailure2).booleanValue()) {
                    list = FlashLaunchCoordinator.VIVO_POST_WRITE_MARKERS;
                    if (list == null || !list.isEmpty()) {
                        it = list.iterator();
                        do {
                            if (!it.hasNext()) {
                                new File(file, "vivo.outer.staged").delete();
                                new File(file, "engine.step").delete();
                                new File(file, "worker.requested").delete();
                                z3 = true;
                                break;
                            }
                            String str4 = (String) it.next();
                            str4.getClass();
                            try {
                                objCreateFailure3 = Boolean.valueOf(!Files.notExists(new File(file, str4).toPath(), LinkOption.NOFOLLOW_LINKS));
                            } catch (Throwable th3) {
                                objCreateFailure3 = ResultKt.createFailure(th3);
                            }
                            obj2 = Boolean.FALSE;
                            if (objCreateFailure3 instanceof Result.Failure) {
                                objCreateFailure3 = obj2;
                            }
                        } while (!((Boolean) objCreateFailure3).booleanValue());
                    } else {
                        new File(file, "vivo.outer.staged").delete();
                        new File(file, "engine.step").delete();
                        new File(file, "worker.requested").delete();
                        z3 = true;
                        break;
                    }
                }
            } else {
                list = FlashLaunchCoordinator.VIVO_POST_WRITE_MARKERS;
                if (list == null) {
                    it = list.iterator();
                    do {
                        if (!it.hasNext()) {
                            new File(file, "vivo.outer.staged").delete();
                            new File(file, "engine.step").delete();
                            new File(file, "worker.requested").delete();
                            z3 = true;
                            break;
                        }
                        String str5 = (String) it.next();
                        str5.getClass();
                        objCreateFailure3 = Boolean.valueOf(!Files.notExists(new File(file, str5).toPath(), LinkOption.NOFOLLOW_LINKS));
                        obj2 = Boolean.FALSE;
                        if (objCreateFailure3 instanceof Result.Failure) {
                            objCreateFailure3 = obj2;
                        }
                    } while (!((Boolean) objCreateFailure3).booleanValue());
                } else {
                    it = list.iterator();
                    do {
                        if (!it.hasNext()) {
                            new File(file, "vivo.outer.staged").delete();
                            new File(file, "engine.step").delete();
                            new File(file, "worker.requested").delete();
                            z3 = true;
                            break;
                        }
                        String str6 = (String) it.next();
                        str6.getClass();
                        objCreateFailure3 = Boolean.valueOf(!Files.notExists(new File(file, str6).toPath(), LinkOption.NOFOLLOW_LINKS));
                        obj2 = Boolean.FALSE;
                        if (objCreateFailure3 instanceof Result.Failure) {
                            objCreateFailure3 = obj2;
                        }
                    } while (!((Boolean) objCreateFailure3).booleanValue());
                }
            }
        }
        Regex regex = SessionLedger.HEX64;
        WorkerObservation workerObservation = WorkerObservation.UNKNOWN;
        boolean z5 = z;
        boolean z6 = z3;
        boolean zIsRetryableAbortOrReboot = SessionLedger.project(SessionLedger.scanDiskFacts(file), new LedgerQuery(romProfile, str, this.$failureBootCount, str2, null, workerObservation, false, null, null, 4048)).cleanRecovery.isRetryableAbortOrReboot();
        try {
            objCreateFailure = Boolean.valueOf(!Files.notExists(new File(file, "worker.requested").toPath(), LinkOption.NOFOLLOW_LINKS));
        } catch (Throwable th4) {
            objCreateFailure = ResultKt.createFailure(th4);
        }
        Object obj5 = Boolean.FALSE;
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = obj5;
        }
        if (!((Boolean) objCreateFailure).booleanValue() || zIsRetryableAbortOrReboot) {
            workerObservation = WorkerObservation.IDLE;
        }
        FlashFailureDisposition flashFailureDisposition = new FlashFailureDisposition();
        flashFailureDisposition.eligibleForPreWriteKeepRefusal = z5;
        flashFailureDisposition.simSourceChangedReset = z4;
        flashFailureDisposition.cleanedStagedVivoOuter = z6;
        flashFailureDisposition.nextWorkerObservation = workerObservation;
        VarHandle.storeStoreFence();
        return flashFailureDisposition;
    }
}
