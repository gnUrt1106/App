package com.xuannguyen.cmtoppo;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.xuannguyen.cmtoppo.core.JobStore;
import com.xuannguyen.cmtoppo.core.PersistedVivoRfAiSummary;
import com.xuannguyen.cmtoppo.core.ReversibleFlowSession;
import com.xuannguyen.cmtoppo.core.SimUpgrade;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.coroutines.sync.MutexImpl;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainViewModel$hydrateVivoRfAiSummaryFromDiskIfNeeded$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ File $activeJob;
    public final /* synthetic */ int $currentBootCount;
    public final /* synthetic */ long $startGen;
    public final /* synthetic */ String $targetJobName;
    public boolean label;
    public final /* synthetic */ MainViewModel this$0;

    /* JADX INFO: renamed from: com.xuannguyen.cmtoppo.MainViewModel$hydrateVivoRfAiSummaryFromDiskIfNeeded$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public final /* synthetic */ File $activeJob;
        public final /* synthetic */ int $currentBootCount;
        public int I$0;
        public /* synthetic */ Object L$0;
        public MutexImpl L$1;
        public File L$2;
        public boolean label;
        public final /* synthetic */ MainViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MainViewModel mainViewModel, File file, int i, Continuation continuation) {
            super(2, continuation);
            this.this$0 = mainViewModel;
            this.$activeJob = file;
            this.$currentBootCount = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$activeJob, this.$currentBootCount, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:33:0x009d  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            MutexImpl mutexImpl;
            File file;
            int i;
            int boundedInt;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            boolean z = this.label;
            boolean z2 = true;
            if (!z) {
                ResultKt.throwOnFailure(obj);
                MutexImpl mutexImpl2 = this.this$0.vivoRfAiPersistMutex;
                this.L$0 = coroutineScope;
                this.L$1 = mutexImpl2;
                File file2 = this.$activeJob;
                this.L$2 = file2;
                int i2 = this.$currentBootCount;
                this.I$0 = i2;
                this.label = true;
                if (mutexImpl2.lock(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                mutexImpl = mutexImpl2;
                file = file2;
                i = i2;
            } else {
                if (!z) {
                    Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = this.I$0;
                file = this.L$2;
                mutexImpl = this.L$1;
                ResultKt.throwOnFailure(obj);
            }
            try {
                Map map = ReversibleFlowSession.BUILTIN_BOM_CAL_PLANS;
                PersistedVivoRfAiSummary persistedRfAiSummary = SimUpgrade.readPersistedRfAiSummary(file);
                if (persistedRfAiSummary != null && persistedRfAiSummary.noRebootRequired && TuplesKt.exists(file, "done")) {
                    file.getClass();
                    Path path = new File(file, "target-fingerprint.seen").toPath();
                    LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
                    if (!Files.notExists(path, linkOption) || ((boundedInt = TuplesKt.readBoundedInt(file)) >= 0 && i > boundedInt)) {
                        z2 = false;
                    } else {
                        try {
                            File file3 = new File(file, "target-fingerprint.seen");
                            if (Files.notExists(file3.toPath(), linkOption)) {
                                SimUpgrade simUpgrade = JobStore.Companion;
                                SimUpgrade.atomic(file3, String.valueOf(System.currentTimeMillis()));
                            }
                        } catch (Throwable th) {
                            ResultKt.createFailure(th);
                        }
                    }
                } else {
                    z2 = false;
                }
                Pair pair = new Pair(persistedRfAiSummary, Boolean.valueOf(z2));
                mutexImpl.unlock(null);
                return pair;
            } catch (Throwable th2) {
                mutexImpl.unlock(null);
                throw th2;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$hydrateVivoRfAiSummaryFromDiskIfNeeded$1(MainViewModel mainViewModel, String str, long j, File file, int i, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mainViewModel;
        this.$targetJobName = str;
        this.$startGen = j;
        this.$activeJob = file;
        this.$currentBootCount = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MainViewModel$hydrateVivoRfAiSummaryFromDiskIfNeeded$1(this.this$0, this.$targetJobName, this.$startGen, this.$activeJob, this.$currentBootCount, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MainViewModel$hydrateVivoRfAiSummaryFromDiskIfNeeded$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        MainViewModel mainViewModel = this.this$0;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = mainViewModel.vivoRfEscalationRecommended$delegate;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = mainViewModel.vivoRfAiDiagRound$delegate;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState3 = mainViewModel.vivoRfAiDiagId$delegate;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        boolean z = this.label;
        boolean z2 = true;
        if (!z) {
            ResultKt.throwOnFailure(obj);
            DefaultScheduler defaultScheduler = Dispatchers.Default;
            DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(mainViewModel, this.$activeJob, this.$currentBootCount, null);
            this.label = true;
            obj = DelayKt.withContext(defaultIoScheduler, anonymousClass1, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (!z) {
                Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        Pair pair = (Pair) obj;
        PersistedVivoRfAiSummary persistedVivoRfAiSummary = (PersistedVivoRfAiSummary) pair.first;
        boolean zBooleanValue = ((Boolean) pair.second).booleanValue();
        File job = mainViewModel.getJob();
        boolean zAreEqual = Intrinsics.areEqual(job != null ? job.getName() : null, this.$targetJobName);
        Unit unit = Unit.INSTANCE;
        if (zAreEqual && !mainViewModel.getVivoRfAiDiagRunning() && !mainViewModel.getVivoRfFollowUpBusy() && mainViewModel.vivoRfAiPersistGeneration.get() == this.$startGen) {
            if (!mainViewModel.reversibleFlowSession.getUi().isStockRestore(mainViewModel.getInfo(), mainViewModel.getProfile())) {
                if (persistedVivoRfAiSummary != null) {
                    String str = persistedVivoRfAiSummary.status;
                    parcelableSnapshotMutableState3.setValue(persistedVivoRfAiSummary.diagId);
                    mainViewModel.setVivoRfAiDiagStatus(str);
                    parcelableSnapshotMutableState2.setValue(Integer.valueOf(persistedVivoRfAiSummary.round));
                    mainViewModel.setVivoRfAiDiagCategory(persistedVivoRfAiSummary.vivoRfAiDiagRootCause);
                    mainViewModel.setVivoRfAiDiagSummary(persistedVivoRfAiSummary.vivoRfAiDiagSummary);
                    parcelableSnapshotMutableState.setValue(Boolean.valueOf(persistedVivoRfAiSummary.vivoRfEscalationRecommended));
                    mainViewModel.setVivoRfUnprovisionedVolteSims(persistedVivoRfAiSummary.vivoRfUnprovisionedVolteSims);
                    mainViewModel.setVivoRfChatMessages(persistedVivoRfAiSummary.vivoRfChatMessages);
                    if (!persistedVivoRfAiSummary.canFollowUp && !ArraysKt.toSet(new String[]{"DIAGNOSED_NO_RECIPE", "VERIFIED_PASS", "ROLLED_BACK"}).contains(str)) {
                        z2 = false;
                    }
                    mainViewModel.setVivoRfCanFollowUp(z2);
                    Integer num = new Integer(persistedVivoRfAiSummary.followUpRemaining);
                    Integer num2 = (num.intValue() > 0 || !mainViewModel.getVivoRfCanFollowUp()) ? num : null;
                    mainViewModel.setVivoRfFollowUpRemaining(num2 != null ? num2.intValue() : 6);
                    mainViewModel.setVivoRfTelemetryDegraded(persistedVivoRfAiSummary.rfTelemetryDegraded);
                    if (zBooleanValue) {
                        mainViewModel.refreshUiDiskSnapshotNow();
                        return unit;
                    }
                } else {
                    parcelableSnapshotMutableState3.setValue("");
                    mainViewModel.setVivoRfAiDiagStatus("");
                    parcelableSnapshotMutableState2.setValue(1);
                    mainViewModel.setVivoRfAiDiagCategory("");
                    mainViewModel.setVivoRfAiDiagSummary("");
                    mainViewModel.setVivoRfPendingPrompt(null);
                    parcelableSnapshotMutableState.setValue(Boolean.FALSE);
                    EmptyList emptyList = EmptyList.INSTANCE;
                    mainViewModel.setVivoRfUnprovisionedVolteSims(emptyList);
                    mainViewModel.setVivoRfChatMessages(emptyList);
                    mainViewModel.setVivoRfCanFollowUp(false);
                    mainViewModel.setVivoRfFollowUpRemaining(0);
                    mainViewModel.setVivoRfTelemetryDegraded(false);
                    mainViewModel.vivoRfPostbootResult$delegate.setValue(null);
                }
            }
        }
        return unit;
    }
}
