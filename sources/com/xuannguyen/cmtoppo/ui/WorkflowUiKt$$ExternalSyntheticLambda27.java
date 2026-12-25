package com.xuannguyen.cmtoppo.ui;

import android.content.Context;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.internal.Thread_jvmKt;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.MainViewModel$$ExternalSyntheticLambda31;
import com.xuannguyen.cmtoppo.core.JobStore$$ExternalSyntheticLambda2;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.service.UsdtClaimReceipt;
import com.xuannguyen.cmtoppo.service.UsdtWallet;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import com.xuannguyen.cmtoppo.ui.theme.ShapeKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda27 implements Function2 {
    public final /* synthetic */ byte $r8$classId = 1;
    public /* synthetic */ WorkflowState f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ Object f$3;
    public /* synthetic */ Object f$4;
    public /* synthetic */ Object f$5;
    public /* synthetic */ Object f$6;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda27(WorkflowState workflowState, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function3 function5, ChooseStepSlice chooseStepSlice, CustomerGoal customerGoal, Function1 function6, Cta cta, boolean z, String str, boolean z2, boolean z3) {
        this.f$1 = workflowState;
        this.f$2 = function1;
        this.f$3 = function2;
        this.f$4 = function3;
        this.f$5 = function4;
        this.f$6 = function5;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0224  */
    /* JADX WARN: Code duplicated, block: B:61:0x023a  */
    /* JADX WARN: Code duplicated, block: B:65:0x0257  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object obj3;
        NeverEqualPolicy neverEqualPolicy;
        int length;
        boolean z;
        boolean z2;
        boolean zChanged;
        Object obj4;
        String strM;
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        NeverEqualPolicy neverEqualPolicy2 = Composer.Companion.Empty;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                WorkflowState workflowState = this.f$1;
                Function1 function1 = this.f$2;
                Function1 function2 = (Function1) this.f$3;
                Function1 function3 = (Function1) this.f$4;
                Function1 function4 = (Function1) this.f$5;
                Function3 function5 = (Function3) this.f$6;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    composerImpl.startReplaceGroup(-408580519);
                    boolean zChanged2 = composerImpl.changed(function2) | composerImpl.changed(function3);
                    Object objRememberedValue = composerImpl.rememberedValue();
                    if (zChanged2 || objRememberedValue == neverEqualPolicy2) {
                        obj3 = objRememberedValue;
                        WorkflowUiKt$$ExternalSyntheticLambda110 workflowUiKt$$ExternalSyntheticLambda110 = new WorkflowUiKt$$ExternalSyntheticLambda110((byte) 0);
                        workflowUiKt$$ExternalSyntheticLambda110.f$0 = function2;
                        workflowUiKt$$ExternalSyntheticLambda110.f$1 = function3;
                        VarHandle.storeStoreFence();
                        composerImpl.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda110);
                        obj3 = workflowUiKt$$ExternalSyntheticLambda110;
                    }
                    UeWorkflowUiKt.UeChooseScreen(workflowState, function1, (Function1) obj3, function4, function5, false, null, composerImpl, 0, 96);
                    composerImpl.end(false);
                }
                break;
            default:
                UsdtClaimReceipt usdtClaimReceipt = (UsdtClaimReceipt) this.f$3;
                WorkflowState workflowState2 = this.f$1;
                MutableState mutableState = (MutableState) this.f$4;
                Function1 function6 = this.f$2;
                UsdtWallet usdtWallet = (UsdtWallet) this.f$5;
                Context context = (Context) this.f$6;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (!composerImpl2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    Modifier modifierM118padding3ABfNKs = OffsetKt.m118padding3ABfNKs(companion, 16.0f);
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(10.0f), Alignment.Companion.Start, composerImpl2, 6);
                    int iHashCode = Long.hashCode(composerImpl2.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl2.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl2, modifierM118padding3ABfNKs);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                    composerImpl2.startReusableNode();
                    if (composerImpl2.inserting) {
                        composerImpl2.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl2.useNode();
                    }
                    Updater.m259setimpl(composerImpl2, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    Updater.m257initimpl(composerImpl2, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
                    Updater.m258reconcileimpl(composerImpl2, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                    Updater.m259setimpl(composerImpl2, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_act_usdt_txid_card_title, composerImpl2), null, ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl2.consume(TypographyKt.LocalTypography)).titleSmall, composerImpl2, 384, 0, 131066);
                    if (Intrinsics.areEqual(usdtClaimReceipt != null ? usdtClaimReceipt.state : null, "REJECTED")) {
                        composerImpl2.startReplaceGroup(-348413667);
                        if (StringsKt.isBlank(usdtClaimReceipt.rejectNote)) {
                            strM = ErrorCode$EnumUnboxingLocalUtility.m(composerImpl2, -426875170, R.string.usdt_claim_rejected_help, composerImpl2, false);
                        } else {
                            composerImpl2.startReplaceGroup(-426878283);
                            strM = DpKt.stringResource(R.string.usdt_claim_rejected_with_note, new Object[]{usdtClaimReceipt.rejectNote}, composerImpl2);
                            composerImpl2.end(false);
                        }
                        Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                        RoundedCornerShape roundedCornerShape = ShapeKt.ControlShape;
                        long j = ColorKt.DangerContainer;
                        MainViewModel$$ExternalSyntheticLambda31 mainViewModel$$ExternalSyntheticLambda31 = new MainViewModel$$ExternalSyntheticLambda31((byte) 6);
                        mainViewModel$$ExternalSyntheticLambda31.f$0 = strM;
                        VarHandle.storeStoreFence();
                        SurfaceKt.m242SurfaceT9BRK9s(modifierFillMaxWidth, roundedCornerShape, j, 0L, 0.0f, null, Thread_jvmKt.rememberComposableLambda(571450403, mainViewModel$$ExternalSyntheticLambda31, composerImpl2), composerImpl2, 12583302, 120);
                        composerImpl2.end(false);
                    } else {
                        if (Intrinsics.areEqual(usdtClaimReceipt != null ? usdtClaimReceipt.state : null, "EXPIRED")) {
                            composerImpl2.startReplaceGroup(-347883660);
                            SurfaceKt.m242SurfaceT9BRK9s(SizeKt.fillMaxWidth(companion, 1.0f), ShapeKt.ControlShape, ColorKt.WarningContainer, 0L, 0.0f, null, KitKt.f80lambda$874687476, composerImpl2, 12583302, 120);
                        } else {
                            composerImpl2.startReplaceGroup(-775841419);
                        }
                        composerImpl2.end(false);
                    }
                    String str = (String) mutableState.getValue();
                    boolean z3 = !workflowState2.getRunning();
                    KeyboardOptions keyboardOptions = new KeyboardOptions(2, 7, 113);
                    RoundedCornerShape roundedCornerShape2 = ShapeKt.ControlShape;
                    Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth(companion, 1.0f), "usdt_txid_input");
                    boolean zChanged3 = composerImpl2.changed(mutableState);
                    Object objRememberedValue2 = composerImpl2.rememberedValue();
                    if (!zChanged3) {
                        neverEqualPolicy = neverEqualPolicy2;
                        if (objRememberedValue2 == neverEqualPolicy) {
                        }
                        obj = objRememberedValue2;
                        Function1 function7 = (Function1) obj;
                        ComposableLambdaImpl composableLambdaImpl = KitKt.lambda$2080652295;
                        ComposableLambdaImpl composableLambdaImpl2 = KitKt.lambda$1608654886;
                        WorkflowUiKt$$ExternalSyntheticLambda148 workflowUiKt$$ExternalSyntheticLambda148 = new WorkflowUiKt$$ExternalSyntheticLambda148((byte) 16);
                        workflowUiKt$$ExternalSyntheticLambda148.f$0 = workflowState2;
                        workflowUiKt$$ExternalSyntheticLambda148.f$2 = context;
                        workflowUiKt$$ExternalSyntheticLambda148.f$1 = mutableState;
                        VarHandle.storeStoreFence();
                        ButtonKt.OutlinedTextField(str, function7, modifierTestTag, z3, null, composableLambdaImpl, composableLambdaImpl2, Thread_jvmKt.rememberComposableLambda(664660068, workflowUiKt$$ExternalSyntheticLambda148, composerImpl2), null, keyboardOptions, null, true, 0, 0, roundedCornerShape2, null, composerImpl2, 819462528, 12582912, 6126896);
                        String strStringResource = DpKt.stringResource(R.string.usdt_submit_claim, composerImpl2);
                        String str2 = (String) mutableState.getValue();
                        String strM2 = ErrorCode$EnumUnboxingLocalUtility.m(str2, str2);
                        length = strM2.length();
                        if (6 > length && length < 129) {
                            int i = 0;
                            while (true) {
                                if (i >= strM2.length()) {
                                    z = true;
                                    break;
                                }
                                char cCharAt = strM2.charAt(i);
                                if (' ' > cCharAt || cCharAt >= 127) {
                                    z = false;
                                } else {
                                    i++;
                                }
                            }
                        } else {
                            z = false;
                        }
                        if (z || !workflowState2.getCanSubmitUsdt() || workflowState2.getRunning() || workflowState2.activationBusy) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        Modifier modifierTestTag2 = TestTagKt.testTag(companion, "usdt_submit");
                        zChanged = composerImpl2.changed(function6) | composerImpl2.changed(usdtWallet) | composerImpl2.changed(mutableState);
                        Object objRememberedValue3 = composerImpl2.rememberedValue();
                        obj4 = objRememberedValue3;
                        if (zChanged || objRememberedValue3 == neverEqualPolicy) {
                            JobStore$$ExternalSyntheticLambda2 jobStore$$ExternalSyntheticLambda2 = new JobStore$$ExternalSyntheticLambda2((byte) 27);
                            jobStore$$ExternalSyntheticLambda2.f$0 = function6;
                            jobStore$$ExternalSyntheticLambda2.f$1 = usdtWallet;
                            jobStore$$ExternalSyntheticLambda2.f$2 = mutableState;
                            VarHandle.storeStoreFence();
                            composerImpl2.updateRememberedValue(jobStore$$ExternalSyntheticLambda2);
                            obj4 = jobStore$$ExternalSyntheticLambda2;
                        }
                        KitKt.PrimaryButton(strStringResource, z2, modifierTestTag2, false, (Function0) obj4, composerImpl2, 384, 8);
                        composerImpl2.end(true);
                    } else {
                        neverEqualPolicy = neverEqualPolicy2;
                    }
                    obj = objRememberedValue2;
                    WorkflowUiKt$$ExternalSyntheticLambda94 workflowUiKt$$ExternalSyntheticLambda94 = new WorkflowUiKt$$ExternalSyntheticLambda94((byte) 24);
                    workflowUiKt$$ExternalSyntheticLambda94.f$0 = mutableState;
                    VarHandle.storeStoreFence();
                    composerImpl2.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda94);
                    Object obj5 = workflowUiKt$$ExternalSyntheticLambda94;
                    obj5 = objRememberedValue2;
                    Function1 function8 = (Function1) obj5;
                    ComposableLambdaImpl composableLambdaImpl3 = KitKt.lambda$2080652295;
                    ComposableLambdaImpl composableLambdaImpl4 = KitKt.lambda$1608654886;
                    WorkflowUiKt$$ExternalSyntheticLambda148 workflowUiKt$$ExternalSyntheticLambda149 = new WorkflowUiKt$$ExternalSyntheticLambda148((byte) 16);
                    workflowUiKt$$ExternalSyntheticLambda149.f$0 = workflowState2;
                    workflowUiKt$$ExternalSyntheticLambda149.f$2 = context;
                    workflowUiKt$$ExternalSyntheticLambda149.f$1 = mutableState;
                    VarHandle.storeStoreFence();
                    ButtonKt.OutlinedTextField(str, function8, modifierTestTag, z3, null, composableLambdaImpl3, composableLambdaImpl4, Thread_jvmKt.rememberComposableLambda(664660068, workflowUiKt$$ExternalSyntheticLambda149, composerImpl2), null, keyboardOptions, null, true, 0, 0, roundedCornerShape2, null, composerImpl2, 819462528, 12582912, 6126896);
                    String strStringResource2 = DpKt.stringResource(R.string.usdt_submit_claim, composerImpl2);
                    String str3 = (String) mutableState.getValue();
                    String strM3 = ErrorCode$EnumUnboxingLocalUtility.m(str3, str3);
                    length = strM3.length();
                    if (6 > length) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (z) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    Modifier modifierTestTag3 = TestTagKt.testTag(companion, "usdt_submit");
                    zChanged = composerImpl2.changed(function6) | composerImpl2.changed(usdtWallet) | composerImpl2.changed(mutableState);
                    Object objRememberedValue4 = composerImpl2.rememberedValue();
                    obj4 = objRememberedValue4;
                    if (zChanged) {
                        JobStore$$ExternalSyntheticLambda2 jobStore$$ExternalSyntheticLambda3 = new JobStore$$ExternalSyntheticLambda2((byte) 27);
                        jobStore$$ExternalSyntheticLambda3.f$0 = function6;
                        jobStore$$ExternalSyntheticLambda3.f$1 = usdtWallet;
                        jobStore$$ExternalSyntheticLambda3.f$2 = mutableState;
                        VarHandle.storeStoreFence();
                        composerImpl2.updateRememberedValue(jobStore$$ExternalSyntheticLambda3);
                        obj4 = jobStore$$ExternalSyntheticLambda3;
                    } else {
                        JobStore$$ExternalSyntheticLambda2 jobStore$$ExternalSyntheticLambda4 = new JobStore$$ExternalSyntheticLambda2((byte) 27);
                        jobStore$$ExternalSyntheticLambda4.f$0 = function6;
                        jobStore$$ExternalSyntheticLambda4.f$1 = usdtWallet;
                        jobStore$$ExternalSyntheticLambda4.f$2 = mutableState;
                        VarHandle.storeStoreFence();
                        composerImpl2.updateRememberedValue(jobStore$$ExternalSyntheticLambda4);
                        obj4 = jobStore$$ExternalSyntheticLambda4;
                    }
                    KitKt.PrimaryButton(strStringResource2, z2, modifierTestTag3, false, (Function0) obj4, composerImpl2, 384, 8);
                    composerImpl2.end(true);
                }
                break;
        }
        return unit;
    }

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda27() {
    }
}
