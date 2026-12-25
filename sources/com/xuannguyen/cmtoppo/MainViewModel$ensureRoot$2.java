package com.xuannguyen.cmtoppo;

import android.os.SystemClock;
import androidx.compose.foundation.gestures.ScrollingLogic;
import androidx.compose.foundation.gestures.ScrollingLogic$nestedScrollScope$1;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.IShellBridge;
import com.xuannguyen.cmtoppo.core.JobStore;
import com.xuannguyen.cmtoppo.core.JobStore$$ExternalSyntheticLambda12;
import com.xuannguyen.cmtoppo.core.JobStore$$ExternalSyntheticLambda2;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.RootLog;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.SimUpgrade;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ReversedListReadOnly;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainViewModel$ensureRoot$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ boolean $forEngineCancel;
    public final /* synthetic */ IShellBridge $initial;
    public final /* synthetic */ File $j;
    public final /* synthetic */ RomProfile $targetProfile;
    public long J$0;
    public long J$1;
    public /* synthetic */ Object L$0;
    public RomProfile L$1;
    public Object L$11;
    public String L$13;
    public DeviceInfo L$14;
    public Ref$ObjectRef L$15;
    public JobStore L$2;
    public Ref$ObjectRef L$3;
    public AtomicLong L$4;
    public Ref$ObjectRef L$5;
    public AtomicBoolean L$6;
    public Job L$7;
    public Object L$8;
    public Object L$9;
    public boolean Z$0;
    public byte label;
    public final /* synthetic */ MainViewModel this$0;

    /* JADX INFO: renamed from: com.xuannguyen.cmtoppo.MainViewModel$ensureRoot$2$12, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class AnonymousClass12 extends SuspendLambda implements Function2 {
        public final /* synthetic */ File $j;
        public final /* synthetic */ Ref$ObjectRef $lastOutput;
        public final /* synthetic */ AtomicBoolean $readingPayloadRef;
        public final /* synthetic */ AtomicLong $requestedAtRef;
        public final /* synthetic */ String $response;
        public final /* synthetic */ Ref$ObjectRef $service;
        public final /* synthetic */ JobStore $store;
        public /* synthetic */ Object L$0;
        public final /* synthetic */ MainViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass12(JobStore jobStore, File file, String str, AtomicLong atomicLong, MainViewModel mainViewModel, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, AtomicBoolean atomicBoolean, Continuation continuation) {
            super(2, continuation);
            this.$store = jobStore;
            this.$j = file;
            this.$response = str;
            this.$requestedAtRef = atomicLong;
            this.this$0 = mainViewModel;
            this.$service = ref$ObjectRef;
            this.$lastOutput = ref$ObjectRef2;
            this.$readingPayloadRef = atomicBoolean;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass12 anonymousClass12 = new AnonymousClass12(this.$store, this.$j, this.$response, this.$requestedAtRef, this.this$0, this.$service, this.$lastOutput, this.$readingPayloadRef, continuation);
            anonymousClass12.L$0 = obj;
            return anonymousClass12;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass12) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objCreateFailure;
            Object objCreateFailure2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            ResultKt.throwOnFailure(obj);
            try {
                objCreateFailure = new JSONObject(((IShellBridge) this.$service.element).identity()).optString("bootStamp");
            } catch (Throwable th) {
                objCreateFailure = ResultKt.createFailure(th);
            }
            if (objCreateFailure instanceof Result.Failure) {
                objCreateFailure = "";
            }
            String str = (String) objCreateFailure;
            String str2 = this.$response;
            str2.getClass();
            long j = this.$requestedAtRef.get();
            int i = this.this$0.bootCount;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            str.getClass();
            JobStore jobStore = this.$store;
            jobStore.getClass();
            File file = this.$j;
            file.getClass();
            JobStore$$ExternalSyntheticLambda12 jobStore$$ExternalSyntheticLambda12 = new JobStore$$ExternalSyntheticLambda12();
            jobStore$$ExternalSyntheticLambda12.f$0 = file;
            jobStore$$ExternalSyntheticLambda12.f$1 = jobStore;
            jobStore$$ExternalSyntheticLambda12.f$2 = i;
            jobStore$$ExternalSyntheticLambda12.f$3 = j;
            jobStore$$ExternalSyntheticLambda12.f$4 = str2;
            jobStore$$ExternalSyntheticLambda12.f$5 = jElapsedRealtime;
            jobStore$$ExternalSyntheticLambda12.f$6 = str;
            VarHandle.storeStoreFence();
            if (!((Boolean) JobStore.withLock(file, jobStore$$ExternalSyntheticLambda12)).booleanValue()) {
                Util$$ExternalSyntheticLambda2.m$1("CMT_ROOT_RESTART_REQUIRED");
                return null;
            }
            try {
                MainViewModel$ensureRoot$2.invokeSuspend$readProgress(this.$j, this.$requestedAtRef, this.$service, this.$lastOutput, this.$readingPayloadRef, this.this$0);
                objCreateFailure2 = Unit.INSTANCE;
            } catch (Throwable th2) {
                objCreateFailure2 = ResultKt.createFailure(th2);
            }
            return Result.m690boximpl(objCreateFailure2);
        }
    }

    /* JADX INFO: renamed from: com.xuannguyen.cmtoppo.MainViewModel$ensureRoot$2$18, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class AnonymousClass18 extends SuspendLambda implements Function2 {
        public final /* synthetic */ byte $r8$classId;
        public final /* synthetic */ UiText $verifiedStatus;
        public final /* synthetic */ MainViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass18(MainViewModel mainViewModel, UiText uiText, Continuation continuation, byte b) {
            super(2, continuation);
            this.$r8$classId = b;
            this.this$0 = mainViewModel;
            this.$verifiedStatus = uiText;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            byte b = this.$r8$classId;
            UiText uiText = this.$verifiedStatus;
            MainViewModel mainViewModel = this.this$0;
            switch (b) {
                case ShellDaemon.$stable /* 0 */:
                    return new AnonymousClass18(mainViewModel, uiText, continuation, (byte) 0);
                default:
                    return new AnonymousClass18(mainViewModel, uiText, continuation, (byte) 1);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) throws Throwable {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            CoroutineScope coroutineScope = (CoroutineScope) obj;
            Continuation continuation = (Continuation) obj2;
            switch (b) {
                case ShellDaemon.$stable /* 0 */:
                    ((AnonymousClass18) create(coroutineScope, continuation)).invokeSuspend(unit);
                    break;
                default:
                    ((AnonymousClass18) create(coroutineScope, continuation)).invokeSuspend(unit);
                    break;
            }
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            UiText uiText = this.$verifiedStatus;
            MainViewModel mainViewModel = this.this$0;
            switch (b) {
                case ShellDaemon.$stable /* 0 */:
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    ResultKt.throwOnFailure(obj);
                    mainViewModel.setRootProbed(true);
                    mainViewModel.setRootStatus(uiText);
                    break;
                default:
                    CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    ResultKt.throwOnFailure(obj);
                    mainViewModel.setRootStatus(uiText);
                    break;
            }
            return unit;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$ensureRoot$2(RomProfile romProfile, MainViewModel mainViewModel, boolean z, File file, IShellBridge iShellBridge, Continuation continuation) {
        super(2, continuation);
        this.$targetProfile = romProfile;
        this.this$0 = mainViewModel;
        this.$forEngineCancel = z;
        this.$j = file;
        this.$initial = iShellBridge;
    }

    public static final void invokeSuspend$readProgress(File file, AtomicLong atomicLong, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, AtomicBoolean atomicBoolean, MainViewModel mainViewModel) {
        String str;
        synchronized (file) {
            try {
                long j = atomicLong.get();
                if (j == 0) {
                    return;
                }
                Regex regex = RootLog.ansi;
                String strRootLog = ((IShellBridge) ref$ObjectRef.element).rootLog();
                strRootLog.getClass();
                String strCurrent = RootLog.current(j, strRootLog);
                if (strCurrent == null) {
                    return;
                }
                if (strCurrent.equals(ref$ObjectRef2.element)) {
                    return;
                }
                ref$ObjectRef2.element = strCurrent;
                List listVisibleLines = RootLog.visibleLines(strCurrent);
                SimUpgrade simUpgrade = JobStore.Companion;
                SimUpgrade.atomic(new File(file, "root-live.log"), strCurrent);
                boolean z = atomicBoolean.get();
                Object objText = null;
                if (z) {
                    MatcherMatchResult matcherMatchResult = (MatcherMatchResult) SequencesKt.lastOrNull(Regex.findAll$default(new Regex("CMT_ROOT_SETTLE remaining=([0-9]+)"), strCurrent));
                    if (matcherMatchResult != null && (str = (String) ((ReversedListReadOnly) matcherMatchResult.getGroupValues()).get(1)) != null) {
                        objText = StringsKt__StringsJVMKt.toIntOrNull(str);
                    }
                    if (objText == null || StringsKt.contains(strCurrent, "CMT_ROOT_SETTLE_DONE", false)) {
                        objText = (StringsKt.contains(strCurrent, "CMT_ROOT_AGENT_READY", false) || StringsKt.contains(strCurrent, "CMT_ROOT_CHANNEL_READY", false)) ? UiTextKt.text(R.string.status_root_channel, new Object[0]) : UiTextKt.text(R.string.status_root_acquire, new Object[0]);
                    } else {
                        objText = UiTextKt.text(R.string.status_root_settle, objText);
                    }
                }
                JobStore$$ExternalSyntheticLambda2 jobStore$$ExternalSyntheticLambda2 = new JobStore$$ExternalSyntheticLambda2((byte) 12);
                jobStore$$ExternalSyntheticLambda2.f$0 = mainViewModel;
                jobStore$$ExternalSyntheticLambda2.f$1 = listVisibleLines;
                jobStore$$ExternalSyntheticLambda2.f$2 = objText;
                VarHandle.storeStoreFence();
                mainViewModel.postMain(jobStore$$ExternalSyntheticLambda2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MainViewModel$ensureRoot$2 mainViewModel$ensureRoot$2 = new MainViewModel$ensureRoot$2(this.$targetProfile, this.this$0, this.$forEngineCancel, this.$j, this.$initial, continuation);
        mainViewModel$ensureRoot$2.L$0 = obj;
        return mainViewModel$ensureRoot$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MainViewModel$ensureRoot$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 47421. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r52) {
        /*
            Method dump skipped, instruction units count: 4742
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.MainViewModel$ensureRoot$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.xuannguyen.cmtoppo.MainViewModel$ensureRoot$2$22, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class AnonymousClass22 extends SuspendLambda implements Function2 {
        public final /* synthetic */ long $elapsedSecs;
        public final /* synthetic */ byte $r8$classId;
        public /* synthetic */ Object this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass22(MainViewModel mainViewModel, long j, Continuation continuation, byte b) {
            super(2, continuation);
            this.$r8$classId = b;
            this.this$0 = mainViewModel;
            this.$elapsedSecs = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            switch (this.$r8$classId) {
                case ShellDaemon.$stable /* 0 */:
                    return new AnonymousClass22((MainViewModel) this.this$0, this.$elapsedSecs, continuation, (byte) 0);
                case 1:
                    return new AnonymousClass22((MainViewModel) this.this$0, this.$elapsedSecs, continuation, (byte) 1);
                default:
                    AnonymousClass22 anonymousClass22 = new AnonymousClass22(this.$elapsedSecs, continuation);
                    anonymousClass22.this$0 = obj;
                    return anonymousClass22;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) throws Throwable {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            switch (b) {
                case ShellDaemon.$stable /* 0 */:
                    ((AnonymousClass22) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                    break;
                case 1:
                    ((AnonymousClass22) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                    break;
                default:
                    ((AnonymousClass22) create((ScrollingLogic$nestedScrollScope$1) obj, (Continuation) obj2)).invokeSuspend(unit);
                    break;
            }
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            switch (this.$r8$classId) {
                case ShellDaemon.$stable /* 0 */:
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    ResultKt.throwOnFailure(obj);
                    MainViewModel mainViewModel = (MainViewModel) this.this$0;
                    mainViewModel.setRootSeconds(this.$elapsedSecs);
                    mainViewModel.setRootBusy(false);
                    mainViewModel.syncOperationKeepAlive(true);
                    break;
                case 1:
                    CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    ResultKt.throwOnFailure(obj);
                    if (((MainViewModel) this.this$0).getUpdateDownloading() && !((MainViewModel) this.this$0).updateCancelled) {
                        ((MainViewModel) this.this$0).setUpdateDownloadedBytes(this.$elapsedSecs);
                    }
                    break;
                default:
                    CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    ResultKt.throwOnFailure(obj);
                    ScrollingLogic$nestedScrollScope$1 scrollingLogic$nestedScrollScope$1 = (ScrollingLogic$nestedScrollScope$1) this.this$0;
                    long j = this.$elapsedSecs;
                    ScrollingLogic scrollingLogic = scrollingLogic$nestedScrollScope$1.this$0;
                    scrollingLogic.m88performScroll3eAAhYA(scrollingLogic.outerStateScope, j, 1);
                    break;
            }
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass22(long j, Continuation continuation) {
            super(2, continuation);
            this.$r8$classId = (byte) 2;
            this.$elapsedSecs = j;
        }
    }
}
