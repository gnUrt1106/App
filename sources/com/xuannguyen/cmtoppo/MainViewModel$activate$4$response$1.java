package com.xuannguyen.cmtoppo;

import android.content.Context;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.text.TextStyle;
import com.xuannguyen.cmtoppo.core.FlashLaunchOutcome;
import com.xuannguyen.cmtoppo.core.FlashLaunchOutcome$InPlaceCompleted$VivoRfUpgrade;
import com.xuannguyen.cmtoppo.core.IShellBridge;
import com.xuannguyen.cmtoppo.core.JobStore;
import com.xuannguyen.cmtoppo.core.ReversibleFlowSession;
import com.xuannguyen.cmtoppo.core.RfCommitSummary;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.SimUpgrade;
import com.xuannguyen.cmtoppo.core.VivoFlashOrchestrator$RfUpgradeLaunchOutcome$Completed;
import com.xuannguyen.cmtoppo.core.VivoNvBackup;
import com.xuannguyen.cmtoppo.core.VivoVerifiedBomsBundle;
import com.xuannguyen.cmtoppo.lab.RemoteLabAdbHelper;
import com.xuannguyen.cmtoppo.lab.RemoteLabUiKt;
import com.xuannguyen.cmtoppo.service.ServiceClient;
import com.xuannguyen.cmtoppo.ui.JourneyEvent;
import com.xuannguyen.cmtoppo.ui.JourneySnapshot;
import com.xuannguyen.cmtoppo.ui.UiAction;
import com.xuannguyen.cmtoppo.ui.WorkflowState;
import com.xuannguyen.cmtoppo.ui.WorkflowUiKt;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainViewModel$activate$4$response$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Object $boundHash;
    public final /* synthetic */ Object $j;
    public /* synthetic */ Object $orderId;
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ Object $recoveryService;
    public final /* synthetic */ Object $secret;
    public final /* synthetic */ Object this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MainViewModel$activate$4$response$1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.this$0 = obj;
        this.$j = obj2;
        this.$boundHash = obj3;
        this.$orderId = obj4;
        this.$secret = obj5;
        this.$recoveryService = obj6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        Object obj2 = this.$recoveryService;
        Object obj3 = this.$secret;
        Object obj4 = this.$boundHash;
        Object obj5 = this.$j;
        Object obj6 = this.this$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                return new MainViewModel$activate$4$response$1((MainViewModel) obj6, (File) obj5, (String) obj4, (String) this.$orderId, (String) obj3, (IShellBridge) obj2, continuation, (byte) 0);
            case 1:
                MainViewModel$activate$4$response$1 mainViewModel$activate$4$response$1 = new MainViewModel$activate$4$response$1((File) obj5, (MainViewModel) obj6, (FlashLaunchOutcome) obj3, (VivoFlashOrchestrator$RfUpgradeLaunchOutcome$Completed) obj2, (String) obj4, continuation);
                mainViewModel$activate$4$response$1.$orderId = obj;
                return mainViewModel$activate$4$response$1;
            case 2:
                return new MainViewModel$activate$4$response$1((Context) obj6, (Function1) obj5, (MutableState) obj4, (ManagedActivityResultLauncher) this.$orderId, (MutableState) obj3, (MutableState) obj2, continuation, (byte) 2);
            default:
                return new MainViewModel$activate$4$response$1((WorkflowState) obj6, (JourneySnapshot) obj5, (Function1) obj4, (Function1) this.$orderId, (MutableState) obj3, (MutableState) obj2, continuation, (byte) 3);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Exception {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                return ((MainViewModel$activate$4$response$1) create(coroutineScope, continuation)).invokeSuspend(unit);
            case 1:
                return ((MainViewModel$activate$4$response$1) create(coroutineScope, continuation)).invokeSuspend(unit);
            case 2:
                ((MainViewModel$activate$4$response$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                return unit;
            default:
                ((MainViewModel$activate$4$response$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                return unit;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:105:0x0206  */
    /* JADX WARN: Code duplicated, block: B:108:0x0219  */
    /* JADX WARN: Code duplicated, block: B:111:0x0237  */
    /* JADX WARN: Code duplicated, block: B:112:0x0238 A[Catch: all -> 0x0246, TRY_LEAVE, TryCatch #0 {all -> 0x0246, blocks: (B:109:0x021d, B:112:0x0238), top: B:121:0x021d }] */
    /* JADX WARN: Code duplicated, block: B:116:0x024b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x024d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0058  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        int i;
        String str;
        boolean z;
        File file;
        Boolean bool;
        Boolean bool2;
        Object obj2;
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                MainViewModel mainViewModel = (MainViewModel) this.this$0;
                ServiceClient serviceClient = mainViewModel.getServiceClient();
                File file2 = (File) this.$j;
                RomProfile profile = mainViewModel.getProfile();
                String str2 = (String) this.$boundHash;
                JSONObject jSONObjectPut = new JSONObject().put("orderId", (String) this.$orderId).put("recoverySecret", (String) this.$secret);
                jSONObjectPut.getClass();
                return serviceClient.request(file2, profile, str2, "recovery-enroll", jSONObjectPut, true, (IShellBridge) this.$recoveryService);
            case 1:
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                Map map = ReversibleFlowSession.BUILTIN_BOM_CAL_PLANS;
                File file3 = (File) this.$j;
                RomProfile profile2 = ((MainViewModel) this.this$0).getProfile();
                String str3 = ((FlashLaunchOutcome$InPlaceCompleted$VivoRfUpgrade) ((FlashLaunchOutcome) this.$secret)).activeRfMode;
                VivoFlashOrchestrator$RfUpgradeLaunchOutcome$Completed vivoFlashOrchestrator$RfUpgradeLaunchOutcome$Completed = (VivoFlashOrchestrator$RfUpgradeLaunchOutcome$Completed) this.$recoveryService;
                String str4 = vivoFlashOrchestrator$RfUpgradeLaunchOutcome$Completed.mode;
                String str5 = vivoFlashOrchestrator$RfUpgradeLaunchOutcome$Completed.verdict;
                String str6 = (String) ((MainViewModel) this.this$0).vivoRfAiDiagStatus$delegate.getValue();
                String str7 = (String) this.$boundHash;
                VivoVerifiedBomsBundle vivoVerifiedBomsBundle = ((MainViewModel) this.this$0).cachedVerifiedBoms;
                boolean zResolveRfNoRebootRequired = SimUpgrade.resolveRfNoRebootRequired(file3, profile2, str3, str4, str5, str6, str7, vivoVerifiedBomsBundle != null ? vivoVerifiedBomsBundle.wire : null);
                MainViewModel mainViewModel2 = (MainViewModel) this.this$0;
                ReversibleFlowSession reversibleFlowSession = mainViewModel2.reversibleFlowSession;
                FlashLaunchOutcome$InPlaceCompleted$VivoRfUpgrade flashLaunchOutcome$InPlaceCompleted$VivoRfUpgrade = (FlashLaunchOutcome$InPlaceCompleted$VivoRfUpgrade) ((FlashLaunchOutcome) this.$secret);
                File file4 = flashLaunchOutcome$InPlaceCompleted$VivoRfUpgrade.localOriginFile;
                String str8 = flashLaunchOutcome$InPlaceCompleted$VivoRfUpgrade.activeRfMode;
                VivoFlashOrchestrator$RfUpgradeLaunchOutcome$Completed vivoFlashOrchestrator$RfUpgradeLaunchOutcome$Completed2 = (VivoFlashOrchestrator$RfUpgradeLaunchOutcome$Completed) this.$recoveryService;
                String str9 = vivoFlashOrchestrator$RfUpgradeLaunchOutcome$Completed2.mode;
                String str10 = vivoFlashOrchestrator$RfUpgradeLaunchOutcome$Completed2.verdict;
                String str11 = mainViewModel2.getInfo().version;
                String str12 = (String) ((MainViewModel) this.this$0).vivoRfAiDiagStatus$delegate.getValue();
                int rfAppliedRev = ((MainViewModel) this.this$0).reversibleFlowSession.getRfAppliedRev();
                reversibleFlowSession.getClass();
                file4.getClass();
                str8.getClass();
                str11.getClass();
                str12.getClass();
                boolean z2 = str9.equals("revert") || str10.equals("reverted") || str8.equals("revert");
                if (z2) {
                    str9 = "revert";
                } else if (StringsKt.isBlank(str9)) {
                    str9 = str8;
                }
                boolean z3 = ArraysKt.toSet(new String[]{"applied", "mipc_fast_applied", "recipe_applied", "already_optimal"}).contains(str10) || ArraysKt.toSet(new String[]{"VERIFIED_PASS", "AWAITING_USER_VERIFY"}).contains(str12);
                if (z2) {
                    i = 0;
                } else if (z3) {
                    i = 8;
                } else {
                    if (rfAppliedRev < 0) {
                        rfAppliedRev = 0;
                    }
                    i = rfAppliedRev;
                }
                try {
                    VivoNvBackup vivoNvBackup = VivoNvBackup.INSTANCE;
                    str = str9;
                    try {
                        Integer numValueOf = Integer.valueOf(i);
                        int i2 = (z2 || !z3) ? 0 : 1;
                        if (!z2) {
                            if (z3) {
                                bool2 = Boolean.FALSE;
                            } else {
                                bool = null;
                            }
                            VivoNvBackup.writeVivoRfOriginState$default(file4, null, numValueOf, str11, i2, bool, 2);
                            boolean zContains = ArraysKt.toSet(new String[]{"apply_recipe", "diagnose", "ensure_baseline_then_diagnose", "revert"}).contains(str8);
                            z = z2 && zResolveRfNoRebootRequired;
                            RfCommitSummary rfCommitSummary = new RfCommitSummary();
                            rfCommitSummary.isRevert = z2;
                            rfCommitSummary.committedMode = str;
                            rfCommitSummary.appliedRev = i;
                            rfCommitSummary.clearPendingRecipe = zContains;
                            rfCommitSummary.noRebootRequired = z;
                            VarHandle.storeStoreFence();
                            if (z) {
                                File file5 = (File) this.$j;
                                try {
                                    file5.getClass();
                                    file = new File(file5, "target-fingerprint.seen");
                                    if (!Files.notExists(file.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                                        SimUpgrade simUpgrade = JobStore.Companion;
                                        SimUpgrade.atomic(file, String.valueOf(System.currentTimeMillis()));
                                        break;
                                    }
                                } catch (Throwable th) {
                                    ResultKt.createFailure(th);
                                }
                            } else if (z2) {
                                Map map2 = ReversibleFlowSession.BUILTIN_BOM_CAL_PLANS;
                                SimUpgrade.clearPersistedRfAiSummary((File) this.$j);
                            }
                            return rfCommitSummary;
                        }
                        bool2 = Boolean.TRUE;
                        bool = bool2;
                        VivoNvBackup.writeVivoRfOriginState$default(file4, null, numValueOf, str11, i2, bool, 2);
                    } catch (Throwable th2) {
                        th = th2;
                        ResultKt.createFailure(th);
                    }
                    break;
                } catch (Throwable th3) {
                    th = th3;
                    str = str9;
                }
                boolean zContains2 = ArraysKt.toSet(new String[]{"apply_recipe", "diagnose", "ensure_baseline_then_diagnose", "revert"}).contains(str8);
                if (z2) {
                }
                RfCommitSummary rfCommitSummary2 = new RfCommitSummary();
                rfCommitSummary2.isRevert = z2;
                rfCommitSummary2.committedMode = str;
                rfCommitSummary2.appliedRev = i;
                rfCommitSummary2.clearPendingRecipe = zContains2;
                rfCommitSummary2.noRebootRequired = z;
                VarHandle.storeStoreFence();
                if (z) {
                    File file6 = (File) this.$j;
                    file6.getClass();
                    file = new File(file6, "target-fingerprint.seen");
                    if (!Files.notExists(file.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                        SimUpgrade simUpgrade2 = JobStore.Companion;
                        SimUpgrade.atomic(file, String.valueOf(System.currentTimeMillis()));
                        break;
                    }
                } else if (z2) {
                    Map map3 = ReversibleFlowSession.BUILTIN_BOM_CAL_PLANS;
                    SimUpgrade.clearPersistedRfAiSummary((File) this.$j);
                }
                return rfCommitSummary2;
            case 2:
                CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                MutableState mutableState = (MutableState) this.$boundHash;
                Context context = (Context) this.this$0;
                mutableState.setValue(RemoteLabUiKt.RemoteSupportScreen$readClipboardCode(context));
                boolean zHasLocalNetworkPermission = RemoteLabAdbHelper.hasLocalNetworkPermission(context);
                boolean zHasNotificationPermission = RemoteLabAdbHelper.hasNotificationPermission(context);
                if (zHasLocalNetworkPermission && zHasNotificationPermission) {
                    ((Function1) this.$j).invoke(UiAction.PrepareConnection.INSTANCE);
                } else {
                    RemoteLabUiKt.RemoteSupportScreen$requestMissingPermissions(context, (ManagedActivityResultLauncher) this.$orderId, (MutableState) this.$secret, (MutableState) this.$recoveryService, false);
                }
                return Unit.INSTANCE;
            default:
                UiAction.RunVivoGnssQuickFix runVivoGnssQuickFix = UiAction.RunVivoGnssQuickFix.INSTANCE;
                UiAction.RunVivoGnssQuickFixReset runVivoGnssQuickFixReset = UiAction.RunVivoGnssQuickFixReset.INSTANCE;
                UiAction.CheckTemporaryRoot checkTemporaryRoot = UiAction.CheckTemporaryRoot.INSTANCE;
                CoroutineSingletons coroutineSingletons4 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                WorkflowState workflowState = (WorkflowState) this.this$0;
                if (workflowState.connectionReady) {
                    String str13 = ((JourneySnapshot) this.$j).connectForToolName;
                    if (str13 != null) {
                        switch (str13) {
                            case "RunVivoGnssQuickFix":
                                obj2 = runVivoGnssQuickFix;
                                break;
                            case "RunVivoGnssQuickFixReset":
                                obj2 = runVivoGnssQuickFixReset;
                                break;
                            case "CheckTemporaryRoot":
                                obj2 = checkTemporaryRoot;
                                break;
                            case "CheckPhotosAiLabel":
                                obj2 = UiAction.CheckPhotosAiLabel.INSTANCE;
                                break;
                            default:
                                obj2 = null;
                                break;
                        }
                    } else {
                        obj2 = null;
                    }
                    if (obj2 != null) {
                        Function1 function1 = (Function1) this.$boundHash;
                        Function1 function2 = (Function1) this.$orderId;
                        MutableState mutableState2 = (MutableState) this.$secret;
                        MutableState mutableState3 = (MutableState) this.$recoveryService;
                        JourneyEvent.ConsumePendingTool consumePendingTool = new JourneyEvent.ConsumePendingTool();
                        consumePendingTool.state = workflowState;
                        VarHandle.storeStoreFence();
                        function1.invoke(consumePendingTool);
                        if (obj2.equals(checkTemporaryRoot)) {
                            TextStyle textStyle = WorkflowUiKt.Tabular;
                            mutableState2.setValue(Boolean.TRUE);
                        } else if (!obj2.equals(runVivoGnssQuickFix) && !obj2.equals(runVivoGnssQuickFixReset)) {
                            mutableState3.setValue(Boolean.valueOf(true));
                        }
                        function2.invoke(obj2);
                    }
                }
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$activate$4$response$1(File file, MainViewModel mainViewModel, FlashLaunchOutcome flashLaunchOutcome, VivoFlashOrchestrator$RfUpgradeLaunchOutcome$Completed vivoFlashOrchestrator$RfUpgradeLaunchOutcome$Completed, String str, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 1;
        this.$j = file;
        this.this$0 = mainViewModel;
        this.$secret = flashLaunchOutcome;
        this.$recoveryService = vivoFlashOrchestrator$RfUpgradeLaunchOutcome$Completed;
        this.$boundHash = str;
    }
}
