package com.xuannguyen.cmtoppo;

import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.JobStore;
import com.xuannguyen.cmtoppo.core.JobStore$$ExternalSyntheticLambda8;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import java.io.File;
import java.io.InputStream;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainViewModel$selectRescue$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ boolean $enabled;
    public final /* synthetic */ File $j;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public MainViewModel L$2;
    public byte label;
    public final /* synthetic */ MainViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$selectRescue$1(MainViewModel mainViewModel, File file, boolean z, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mainViewModel;
        this.$j = file;
        this.$enabled = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MainViewModel$selectRescue$1 mainViewModel$selectRescue$1 = new MainViewModel$selectRescue$1(this.this$0, this.$j, this.$enabled, continuation);
        mainViewModel$selectRescue$1.L$0 = obj;
        return mainViewModel$selectRescue$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MainViewModel$selectRescue$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00aa, code lost:
    
        if (r14 == r1) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00ae, code lost:
    
        r13 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0100, code lost:
    
        if (r14 == r1) goto L72;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 354
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.MainViewModel$selectRescue$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.xuannguyen.cmtoppo.MainViewModel$selectRescue$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public boolean $enabled;
        public final /* synthetic */ File $j;
        public final /* synthetic */ byte $r8$classId;
        public final /* synthetic */ MainViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MainViewModel mainViewModel, File file, boolean z, Continuation continuation) {
            super(2, continuation);
            this.$r8$classId = (byte) 0;
            this.this$0 = mainViewModel;
            this.$j = file;
            this.$enabled = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            byte b = this.$r8$classId;
            File file = this.$j;
            MainViewModel mainViewModel = this.this$0;
            switch (b) {
                case ShellDaemon.$stable /* 0 */:
                    return new AnonymousClass1(mainViewModel, file, this.$enabled, continuation);
                case 1:
                    return new AnonymousClass1(mainViewModel, file, continuation, (byte) 1);
                case 2:
                    return new AnonymousClass1(mainViewModel, file, continuation, (byte) 2);
                case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                    return new AnonymousClass1(mainViewModel, file, continuation, (byte) 3);
                case 4:
                    return new AnonymousClass1(mainViewModel, file, continuation, (byte) 4);
                case 5:
                    return new AnonymousClass1(mainViewModel, file, continuation, (byte) 5);
                default:
                    return new AnonymousClass1(mainViewModel, file, continuation, (byte) 6);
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
                    ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(unit);
                    return unit;
                case 1:
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(unit);
                case 2:
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(unit);
                case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(unit);
                case 4:
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(unit);
                case 5:
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(unit);
                default:
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(unit);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objWithContext;
            Object objWithContext2;
            byte b = this.$r8$classId;
            String str = "";
            boolean z = false;
            Object[] objArr = 0;
            boolean z2 = false;
            Unit unit = Unit.INSTANCE;
            File file = this.$j;
            MainViewModel mainViewModel = this.this$0;
            Continuation continuation = null;
            switch (b) {
                case ShellDaemon.$stable /* 0 */:
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    ResultKt.throwOnFailure(obj);
                    JobStore store = mainViewModel.getStore();
                    boolean z3 = this.$enabled;
                    InputStream inputStreamOpen = z3 ? mainViewModel.app.getAssets().open(mainViewModel.getProfile().rescueSetupAsset) : null;
                    try {
                        JobStore$$ExternalSyntheticLambda8 jobStore$$ExternalSyntheticLambda8 = new JobStore$$ExternalSyntheticLambda8(objArr == true ? 1 : 0);
                        jobStore$$ExternalSyntheticLambda8.f$0 = store;
                        jobStore$$ExternalSyntheticLambda8.f$1 = z3;
                        jobStore$$ExternalSyntheticLambda8.f$2 = file;
                        jobStore$$ExternalSyntheticLambda8.f$3 = inputStreamOpen;
                        VarHandle.storeStoreFence();
                        JobStore.withLock(file, jobStore$$ExternalSyntheticLambda8);
                        ResultKt.closeFinally(inputStreamOpen, (Throwable) null);
                        return unit;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            ResultKt.closeFinally(inputStreamOpen, th);
                            throw th2;
                        }
                    }
                case 1:
                    CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z4 = this.$enabled;
                    if (!z4) {
                        ResultKt.throwOnFailure(obj);
                        this.$enabled = true;
                        return mainViewModel.runPrebootFinalizationNow(file, this) == coroutineSingletons2 ? coroutineSingletons2 : unit;
                    }
                    if (z4) {
                        ResultKt.throwOnFailure(obj);
                        return unit;
                    }
                    Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                case 2:
                    CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z5 = this.$enabled;
                    if (!z5) {
                        ResultKt.throwOnFailure(obj);
                        this.$enabled = true;
                        return mainViewModel.syncTimeline(file, true, this) == coroutineSingletons3 ? coroutineSingletons3 : unit;
                    }
                    if (z5) {
                        ResultKt.throwOnFailure(obj);
                        return unit;
                    }
                    Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                    CoroutineSingletons coroutineSingletons4 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z6 = this.$enabled;
                    if (!z6) {
                        ResultKt.throwOnFailure(obj);
                        this.$enabled = true;
                        return mainViewModel.syncTimeline(file, true, this) == coroutineSingletons4 ? coroutineSingletons4 : unit;
                    }
                    if (z6) {
                        ResultKt.throwOnFailure(obj);
                        return unit;
                    }
                    Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                case 4:
                    CoroutineSingletons coroutineSingletons5 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z7 = this.$enabled;
                    try {
                        try {
                            if (!z7) {
                                ResultKt.throwOnFailure(obj);
                                DefaultScheduler defaultScheduler = Dispatchers.Default;
                                DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
                                MainViewModel.C00191.AnonymousClass2 anonymousClass2 = new MainViewModel.C00191.AnonymousClass2(mainViewModel, file, continuation, (byte) 2);
                                this.$enabled = true;
                                if (DelayKt.withContext(defaultIoScheduler, anonymousClass2, this) == coroutineSingletons5) {
                                    return coroutineSingletons5;
                                }
                            } else {
                                if (!z7) {
                                    Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                ResultKt.throwOnFailure(obj);
                            }
                            mainViewModel.setRootProbed(false);
                            mainViewModel.setDryRunPassed(false);
                            mainViewModel.setChecks(EmptyList.INSTANCE);
                            mainViewModel.setStatus(UiTextKt.text(R.string.ota_reset_done, new Object[0]));
                            mainViewModel.log(mainViewModel.getStatus(), false);
                            break;
                        } catch (Exception e) {
                            if (e instanceof CancellationException) {
                                throw e;
                            }
                            UiText uiTextText = UiTextKt.text(R.string.ota_reset_failed, new Object[0]);
                            String message = e.getMessage();
                            mainViewModel.setError(UiText.copy$default(uiTextText, 0, null, message == null ? "" : message, null, 11));
                            String message2 = e.getMessage();
                            if (message2 != null) {
                                str = message2;
                            }
                            mainViewModel.log(str);
                        }
                        mainViewModel.setOperationBusy(false);
                        return unit;
                    } catch (Throwable th3) {
                        mainViewModel.setOperationBusy(false);
                        throw th3;
                    }
                case 5:
                    CoroutineSingletons coroutineSingletons6 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z8 = this.$enabled;
                    try {
                        if (!z8) {
                            ResultKt.throwOnFailure(obj);
                            DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                            DefaultIoScheduler defaultIoScheduler2 = DefaultIoScheduler.INSTANCE;
                            MainViewModel.C00191.AnonymousClass2 anonymousClass3 = new MainViewModel.C00191.AnonymousClass2(mainViewModel, file, continuation, (byte) 3);
                            this.$enabled = true;
                            objWithContext = DelayKt.withContext(defaultIoScheduler2, anonymousClass3, this);
                            if (objWithContext == coroutineSingletons6) {
                                return coroutineSingletons6;
                            }
                        } else {
                            if (!z8) {
                                Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ResultKt.throwOnFailure(obj);
                            objWithContext = obj;
                        }
                        String str2 = (String) objWithContext;
                        mainViewModel.setError(new UiText(0, (List) null, (String) null, 15));
                        mainViewModel.setStatus(UiTextKt.text(R.string.status_reboot_waiting, new Object[0]));
                        str2.getClass();
                        mainViewModel.log(str2);
                        break;
                    } catch (Exception e2) {
                        UiText uiTextText2 = UiTextKt.text(R.string.error_staged_ready, new Object[0]);
                        String message3 = e2.getMessage();
                        mainViewModel.setError(UiText.copy$default(uiTextText2, 0, null, message3 == null ? "" : message3, null, 11));
                        break;
                    } finally {
                        mainViewModel.setOperationBusy(false);
                    }
                    return unit;
                default:
                    CoroutineSingletons coroutineSingletons7 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z9 = this.$enabled;
                    try {
                        if (!z9) {
                            ResultKt.throwOnFailure(obj);
                            mainViewModel.log("ROOT_MANUAL_RESTART_REQUESTED boot=" + mainViewModel.bootCount);
                            DefaultScheduler defaultScheduler3 = Dispatchers.Default;
                            DefaultIoScheduler defaultIoScheduler3 = DefaultIoScheduler.INSTANCE;
                            MainViewModel.C00191.AnonymousClass2 anonymousClass4 = new MainViewModel.C00191.AnonymousClass2(mainViewModel, file, continuation, (byte) 4);
                            this.$enabled = true;
                            objWithContext2 = DelayKt.withContext(defaultIoScheduler3, anonymousClass4, this);
                            if (objWithContext2 == coroutineSingletons7) {
                                return coroutineSingletons7;
                            }
                        } else {
                            if (!z9) {
                                Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ResultKt.throwOnFailure(obj);
                            objWithContext2 = obj;
                        }
                        String str3 = (String) objWithContext2;
                        mainViewModel.setError(new UiText(0, (List) null, (String) null, 15));
                        mainViewModel.setStatus(UiTextKt.text(R.string.error_root_timeout_restarting, new Object[0]));
                        str3.getClass();
                        mainViewModel.log(str3);
                        break;
                    } catch (Exception e3) {
                        UiText uiTextText3 = UiTextKt.text(R.string.error_root_restart_required, new Object[0]);
                        String message4 = e3.getMessage();
                        mainViewModel.setError(UiText.copy$default(uiTextText3, 0, null, message4 == null ? "" : message4, null, 11));
                        String message5 = e3.getMessage();
                        if (message5 != null) {
                            str = message5;
                        }
                        mainViewModel.log("ROOT_MANUAL_RESTART_FAILED ".concat(str));
                        break;
                    } finally {
                        mainViewModel.setOperationBusy(false);
                    }
                    return unit;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(MainViewModel mainViewModel, File file, Continuation continuation, byte b) {
            super(2, continuation);
            this.$r8$classId = b;
            this.this$0 = mainViewModel;
            this.$j = file;
        }
    }
}
