package com.xuannguyen.cmtoppo.ui;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.selection.SimpleLayoutKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.internal.Thread_jvmKt;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusTraversalKt;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayout$1;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.service.ServiceReceipt;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import com.xuannguyen.cmtoppo.ui.theme.ShapeKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.AbstractMap$$ExternalSyntheticLambda0;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda216 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ Object f$4;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda216(ServiceReceipt serviceReceipt, boolean z, MutableState mutableState, Long l, String str) {
        this.$r8$classId = (byte) 2;
        this.f$0 = serviceReceipt;
        this.f$3 = z;
        this.f$1 = mutableState;
        this.f$2 = l;
        this.f$4 = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v56 */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        Object obj3;
        boolean z3;
        int i;
        String str;
        MutableState mutableState;
        int i2;
        int i3;
        ComposerImpl composerImpl;
        String str2;
        ?? r4;
        boolean z4;
        String str3;
        BoxScopeInstance boxScopeInstance;
        boolean z5;
        boolean z6;
        String strM;
        boolean z7;
        boolean z8;
        Object obj4;
        ComposerImpl composerImpl2;
        byte b = this.$r8$classId;
        Object obj5 = Composer.Companion.Empty;
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                RepairStepSlice repairStepSlice = (RepairStepSlice) this.f$0;
                WorkflowState workflowState = (WorkflowState) this.f$1;
                Function1 function1 = (Function1) this.f$2;
                boolean z9 = this.f$3;
                Journey journey = (Journey) this.f$4;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ComposerImpl composerImpl3 = (ComposerImpl) composer;
                if (!composerImpl3.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    WorkflowUiKt.ErrorSummary(repairStepSlice, workflowState, function1, z9, journey != Journey.Connection, composerImpl3, 0);
                }
                break;
            case 1:
                String str4 = (String) this.f$0;
                boolean z10 = this.f$3;
                Function1 function2 = (Function1) this.f$2;
                SoftwareKeyboardController softwareKeyboardController = (SoftwareKeyboardController) this.f$1;
                MutableState mutableState2 = (MutableState) this.f$4;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl4 = (ComposerImpl) composer2;
                if (!composerImpl4.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    composerImpl4.skipToGroupEnd();
                } else {
                    Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(SizeKt.fillMaxWidth(companion, 1.0f), 10.0f, 7.0f);
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(6.0f), Alignment.Companion.CenterVertically, composerImpl4, 54);
                    int iHashCode = Long.hashCode(composerImpl4.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl4.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl4, modifierM119paddingVpY3zN4);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                    composerImpl4.startReusableNode();
                    if (composerImpl4.inserting) {
                        composerImpl4.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl4.useNode();
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
                    Updater.m259setimpl(composerImpl4, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$2 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    Updater.m259setimpl(composerImpl4, persistentCompositionLocalHashMapCurrentCompositionLocalScope, composeUiNode$Companion$SetModifier$2);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$3 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    Updater.m257initimpl(composerImpl4, numValueOf, composeUiNode$Companion$SetModifier$3);
                    OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$1 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
                    Updater.m258reconcileimpl(composerImpl4, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$4 = ComposeUiNode.Companion.SetModifier;
                    LayoutWeightElement layoutWeightElementM = ErrorCode$EnumUnboxingLocalUtility.m(composerImpl4, modifierMaterializeModifier, composeUiNode$Companion$SetModifier$4, 1.0f, true);
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.CenterStart, false);
                    int iHashCode2 = Long.hashCode(composerImpl4.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl4.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl4, layoutWeightElementM);
                    composerImpl4.startReusableNode();
                    if (composerImpl4.inserting) {
                        composerImpl4.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl4.useNode();
                    }
                    Updater.m259setimpl(composerImpl4, measurePolicyMaybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    Updater.m259setimpl(composerImpl4, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, composeUiNode$Companion$SetModifier$2);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode2, composerImpl4, composeUiNode$Companion$SetModifier$3, composerImpl4, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    Updater.m259setimpl(composerImpl4, modifierMaterializeModifier2, composeUiNode$Companion$SetModifier$4);
                    if (str4.length() == 0) {
                        composerImpl4.startReplaceGroup(-900930386);
                        TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_vivo_rf_symptom_placeholder, composerImpl4), null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, ((Typography) composerImpl4.consume(TypographyKt.LocalTypography)).bodySmall, composerImpl4, 384, 24960, 110586);
                        z = false;
                    } else {
                        z = false;
                        composerImpl4.startReplaceGroup(-991181523);
                    }
                    composerImpl4.end(z);
                    Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                    Object objRememberedValue = composerImpl4.rememberedValue();
                    Object obj6 = objRememberedValue;
                    if (objRememberedValue == obj5) {
                        WorkflowUiKt$$ExternalSyntheticLambda94 workflowUiKt$$ExternalSyntheticLambda94 = new WorkflowUiKt$$ExternalSyntheticLambda94((byte) 21);
                        workflowUiKt$$ExternalSyntheticLambda94.f$0 = mutableState2;
                        VarHandle.storeStoreFence();
                        composerImpl4.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda94);
                        obj6 = workflowUiKt$$ExternalSyntheticLambda94;
                    }
                    Modifier modifierTestTag = TestTagKt.testTag(FocusTraversalKt.onFocusChanged(modifierFillMaxWidth, (Function1) obj6), "ue_vivo_rf_symptom_input");
                    TextStyle textStyleM560copyp1EtxEg$default = TextStyle.m560copyp1EtxEg$default(((Typography) composerImpl4.consume(TypographyKt.LocalTypography)).bodySmall, z10 ? ColorKt.Ink : ColorKt.Muted, 0L, null, null, 0L, 0L, null, 16777214);
                    SolidColor solidColor = new SolidColor(ColorKt.Brand);
                    KeyboardOptions keyboardOptions = new KeyboardOptions(0, 7, 119);
                    boolean zChanged = composerImpl4.changed(softwareKeyboardController);
                    Object objRememberedValue2 = composerImpl4.rememberedValue();
                    Object obj7 = objRememberedValue2;
                    if (zChanged || objRememberedValue2 == obj5) {
                        AbstractMap$$ExternalSyntheticLambda0 abstractMap$$ExternalSyntheticLambda0 = new AbstractMap$$ExternalSyntheticLambda0((byte) 16);
                        abstractMap$$ExternalSyntheticLambda0.f$0 = softwareKeyboardController;
                        VarHandle.storeStoreFence();
                        composerImpl4.updateRememberedValue(abstractMap$$ExternalSyntheticLambda0);
                        obj7 = abstractMap$$ExternalSyntheticLambda0;
                    }
                    KeyboardActions keyboardActions = new KeyboardActions((Function1) obj7, null, 62);
                    boolean zChanged2 = composerImpl4.changed(function2);
                    Object objRememberedValue3 = composerImpl4.rememberedValue();
                    Object obj8 = objRememberedValue3;
                    if (zChanged2 || objRememberedValue3 == obj5) {
                        WorkflowUiKt$$ExternalSyntheticLambda19 workflowUiKt$$ExternalSyntheticLambda19 = new WorkflowUiKt$$ExternalSyntheticLambda19((byte) 5);
                        workflowUiKt$$ExternalSyntheticLambda19.f$0 = function2;
                        VarHandle.storeStoreFence();
                        composerImpl4.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda19);
                        obj8 = workflowUiKt$$ExternalSyntheticLambda19;
                    }
                    BasicTextFieldKt.BasicTextField(str4, (Function1) obj8, modifierTestTag, z10, textStyleM560copyp1EtxEg$default, keyboardOptions, keyboardActions, false, 2, 0, null, null, null, solidColor, null, composerImpl4, 806879232, 24576, 48400);
                    composerImpl4.end(true);
                    if (str4.length() <= 0 || !z10) {
                        z2 = false;
                        composerImpl4.startReplaceGroup(404952711);
                    } else {
                        composerImpl4.startReplaceGroup(496493603);
                        boolean zChanged3 = composerImpl4.changed(function2);
                        Object objRememberedValue4 = composerImpl4.rememberedValue();
                        if (zChanged3 || objRememberedValue4 == obj5) {
                            obj3 = objRememberedValue4;
                            UeWorkflowUiKt$$ExternalSyntheticLambda8 ueWorkflowUiKt$$ExternalSyntheticLambda8 = new UeWorkflowUiKt$$ExternalSyntheticLambda8((byte) 10);
                            ueWorkflowUiKt$$ExternalSyntheticLambda8.f$0 = function2;
                            VarHandle.storeStoreFence();
                            composerImpl4.updateRememberedValue(ueWorkflowUiKt$$ExternalSyntheticLambda8);
                            obj3 = ueWorkflowUiKt$$ExternalSyntheticLambda8;
                        }
                        ButtonKt.IconButton((Function0) obj3, null, false, null, null, KitKt.lambda$196195042, composerImpl4, 1572864, 62);
                        z2 = false;
                    }
                    composerImpl4.end(z2);
                    composerImpl4.end(true);
                }
                break;
            default:
                BoxScopeInstance boxScopeInstance2 = OffsetKt.SpaceBetween;
                ServiceReceipt serviceReceipt = (ServiceReceipt) this.f$0;
                boolean z11 = this.f$3;
                MutableState mutableState3 = (MutableState) this.f$1;
                Long l = (Long) this.f$2;
                String str5 = (String) this.f$4;
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
                BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
                ComposerImpl composerImpl5 = (ComposerImpl) composer3;
                if (!composerImpl5.shouldExecute((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                    composerImpl5.skipToGroupEnd();
                } else {
                    Modifier modifierM119paddingVpY3zN5 = OffsetKt.m119paddingVpY3zN4(companion, 14.0f, 12.0f);
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(10.0f), horizontal, composerImpl5, 6);
                    int iHashCode3 = Long.hashCode(composerImpl5.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = composerImpl5.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier3 = AbsoluteAlignment.materializeModifier(composerImpl5, modifierM119paddingVpY3zN5);
                    ComposeUiNode.Companion.getClass();
                    Function0 function0 = ComposeUiNode.Companion.Constructor;
                    composerImpl5.startReusableNode();
                    if (composerImpl5.inserting) {
                        composerImpl5.createNode(function0);
                    } else {
                        composerImpl5.useNode();
                    }
                    Updater.m259setimpl(composerImpl5, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    Updater.m259setimpl(composerImpl5, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    Updater.m257initimpl(composerImpl5, Integer.valueOf(iHashCode3), ComposeUiNode.Companion.SetCompositeKeyHash);
                    Updater.m258reconcileimpl(composerImpl5, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                    Updater.m259setimpl(composerImpl5, modifierMaterializeModifier3, ComposeUiNode.Companion.SetModifier);
                    String str6 = serviceReceipt.paymentCode;
                    String str7 = serviceReceipt.accountNumber;
                    String str8 = serviceReceipt.accountName;
                    String str9 = serviceReceipt.bank;
                    if (StringsKt.isBlank(str6)) {
                        z3 = false;
                        i = 519728292;
                        composerImpl5.startReplaceGroup(519728292);
                        composerImpl5.end(false);
                    } else {
                        composerImpl5.startReplaceGroup(914732307);
                        Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
                        RoundedCornerShape roundedCornerShape = ShapeKt.ControlShape;
                        long j = ColorKt.BrandContainer;
                        UeWorkflowUiKt$$ExternalSyntheticLambda15 ueWorkflowUiKt$$ExternalSyntheticLambda15 = new UeWorkflowUiKt$$ExternalSyntheticLambda15((byte) 2);
                        ueWorkflowUiKt$$ExternalSyntheticLambda15.f$0 = serviceReceipt;
                        VarHandle.storeStoreFence();
                        SurfaceKt.m242SurfaceT9BRK9s(modifierFillMaxWidth2, roundedCornerShape, j, 0L, 0.0f, null, Thread_jvmKt.rememberComposableLambda(-36641036, ueWorkflowUiKt$$ExternalSyntheticLambda15, composerImpl5), composerImpl5, 12583302, 120);
                        z3 = false;
                        composerImpl5.end(false);
                        i = 519728292;
                    }
                    if (StringsKt.isBlank(str9) && StringsKt.isBlank(str7)) {
                        composerImpl5.startReplaceGroup(i);
                        composerImpl5.end(z3);
                        z8 = true;
                        composerImpl2 = composerImpl5;
                    } else {
                        composerImpl5.startReplaceGroup(916305030);
                        List listListOf = UnsignedKt.listOf((Object[]) new String[]{str9, str7});
                        ArrayList arrayList = new ArrayList();
                        Iterator it = listListOf.iterator();
                        while (it.hasNext()) {
                            Iterator it2 = it;
                            Object next = it2.next();
                            if (!StringsKt.isBlank((String) next)) {
                                arrayList.add(next);
                            }
                            it = it2;
                        }
                        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, " · ", null, null, null, 62);
                        if (z11) {
                            str = str8;
                            mutableState = mutableState3;
                            i2 = 0;
                            i3 = 519728292;
                            composerImpl5.startReplaceGroup(519728292);
                            composerImpl5.end(false);
                            composerImpl = composerImpl5;
                        } else {
                            composerImpl5.startReplaceGroup(1415034325);
                            Modifier modifierTestTag2 = TestTagKt.testTag(SizeKt.m128heightInVpY3zN4$default(SizeKt.fillMaxWidth(companion, 1.0f), 48.0f, 0.0f, 2), "bank_details_toggle");
                            Role roleM528boximpl = Role.m528boximpl(0);
                            boolean zChanged4 = composerImpl5.changed(mutableState3);
                            Object objRememberedValue5 = composerImpl5.rememberedValue();
                            if (zChanged4 || objRememberedValue5 == obj5) {
                                obj4 = objRememberedValue5;
                                WorkflowUiKt$$ExternalSyntheticLambda33 workflowUiKt$$ExternalSyntheticLambda33 = new WorkflowUiKt$$ExternalSyntheticLambda33((byte) 4);
                                workflowUiKt$$ExternalSyntheticLambda33.f$0 = mutableState3;
                                VarHandle.storeStoreFence();
                                composerImpl5.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda33);
                                obj4 = workflowUiKt$$ExternalSyntheticLambda33;
                            }
                            Modifier modifierM119paddingVpY3zN6 = OffsetKt.m119paddingVpY3zN4(ImageKt.m44clickableoSLSa3U$default(modifierTestTag2, false, null, roleM528boximpl, (Function0) obj4, 11), 2.0f, 2.0f);
                            RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(boxScopeInstance2, vertical, composerImpl5, 54);
                            int iHashCode4 = Long.hashCode(composerImpl5.compositeKeyHashCode);
                            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = composerImpl5.currentCompositionLocalScope();
                            Modifier modifierMaterializeModifier4 = AbsoluteAlignment.materializeModifier(composerImpl5, modifierM119paddingVpY3zN6);
                            ComposeUiNode.Companion.getClass();
                            Function0 function3 = ComposeUiNode.Companion.Constructor;
                            composerImpl5.startReusableNode();
                            if (composerImpl5.inserting) {
                                composerImpl5.createNode(function3);
                            } else {
                                composerImpl5.useNode();
                            }
                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$5 = ComposeUiNode.Companion.SetMeasurePolicy;
                            Updater.m259setimpl(composerImpl5, rowMeasurePolicy2, composeUiNode$Companion$SetModifier$5);
                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$6 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                            Updater.m259setimpl(composerImpl5, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, composeUiNode$Companion$SetModifier$6);
                            Integer numValueOf2 = Integer.valueOf(iHashCode4);
                            mutableState = mutableState3;
                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$7 = ComposeUiNode.Companion.SetCompositeKeyHash;
                            Updater.m257initimpl(composerImpl5, numValueOf2, composeUiNode$Companion$SetModifier$7);
                            OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$2 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
                            Updater.m258reconcileimpl(composerImpl5, ownerSnapshotObserver$onCommitAffectingLayout$2);
                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$8 = ComposeUiNode.Companion.SetModifier;
                            Modifier modifierM122paddingqDBjuR0$default = OffsetKt.m122paddingqDBjuR0$default(ErrorCode$EnumUnboxingLocalUtility.m(composerImpl5, modifierMaterializeModifier4, composeUiNode$Companion$SetModifier$8, 1.0f, true), 0.0f, 0.0f, 8.0f, 0.0f, 11);
                            ProvidableCompositionLocal providableCompositionLocal = TypographyKt.LocalTypography;
                            TextKt.m246TextNvy7gAk(strJoinToString$default, modifierM122paddingqDBjuR0$default, ColorKt.Ink, 0L, FontWeight.Medium, null, 0L, null, 0L, 2, false, 1, 0, ((Typography) composerImpl5.consume(providableCompositionLocal)).bodyMedium.merge(WorkflowUiKt.Tabular), composerImpl5, 1573248, 24960, 110520);
                            RowMeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(2.0f), vertical, composerImpl5, 54);
                            int iHashCode5 = Long.hashCode(composerImpl5.compositeKeyHashCode);
                            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope5 = composerImpl5.currentCompositionLocalScope();
                            str = str8;
                            Modifier modifierMaterializeModifier5 = AbsoluteAlignment.materializeModifier(composerImpl5, companion);
                            composerImpl5.startReusableNode();
                            if (composerImpl5.inserting) {
                                composerImpl5.createNode(function3);
                            } else {
                                composerImpl5.useNode();
                            }
                            Updater.m259setimpl(composerImpl5, rowMeasurePolicy3, composeUiNode$Companion$SetModifier$5);
                            Updater.m259setimpl(composerImpl5, persistentCompositionLocalHashMapCurrentCompositionLocalScope5, composeUiNode$Companion$SetModifier$6);
                            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode5, composerImpl5, composeUiNode$Companion$SetModifier$7, composerImpl5, ownerSnapshotObserver$onCommitAffectingLayout$2);
                            Updater.m259setimpl(composerImpl5, modifierMaterializeModifier5, composeUiNode$Companion$SetModifier$8);
                            String strStringResource = DpKt.stringResource(((Boolean) mutableState.getValue()).booleanValue() ? R.string.ue_act_bank_collapse : R.string.ue_act_bank_expand, composerImpl5);
                            TextStyle textStyle = ((Typography) composerImpl5.consume(providableCompositionLocal)).labelMedium;
                            FontWeight fontWeight = FontWeight.SemiBold;
                            long j2 = ColorKt.Muted;
                            TextKt.m246TextNvy7gAk(strStringResource, null, j2, 0L, fontWeight, null, 0L, null, 0L, 0, false, 0, 0, textStyle, composerImpl5, 1573248, 0, 131002);
                            IconKt.m225Iconww6aTOc(((Boolean) mutableState.getValue()).booleanValue() ? MathKt.getKeyboardArrowUp() : RectKt.getKeyboardArrowDown(), null, SizeKt.m132size3ABfNKs(companion, 18.0f), j2, composerImpl5, 3504, 0);
                            ComposerImpl composerImpl6 = composerImpl5;
                            composerImpl6.end(true);
                            composerImpl6.end(true);
                            i2 = 0;
                            composerImpl6.end(false);
                            i3 = 519728292;
                            composerImpl = composerImpl6;
                        }
                        if (((Boolean) mutableState.getValue()).booleanValue() || z11) {
                            composerImpl.startReplaceGroup(918650986);
                            KitKt.Hairline(null, composerImpl, i2);
                            if (StringsKt.isBlank(str9)) {
                                str2 = str9;
                                r4 = 0;
                                composerImpl.startReplaceGroup(519728292);
                            } else {
                                composerImpl.startReplaceGroup(918688837);
                                if (StringsKt.isBlank(str)) {
                                    str2 = str9;
                                    strM = str2;
                                } else {
                                    str2 = str9;
                                    strM = ObjectListKt$$ExternalSyntheticOutline0.m(str2, " · ", str);
                                }
                                ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(1.0f), horizontal, composerImpl, 6);
                                int iHashCode6 = Long.hashCode(composerImpl.compositeKeyHashCode);
                                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope6 = composerImpl.currentCompositionLocalScope();
                                Modifier modifierMaterializeModifier6 = AbsoluteAlignment.materializeModifier(composerImpl, companion);
                                ComposeUiNode.Companion.getClass();
                                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$2 = ComposeUiNode.Companion.Constructor;
                                composerImpl.startReusableNode();
                                if (composerImpl.inserting) {
                                    composerImpl.createNode(layoutNode$Companion$Constructor$2);
                                } else {
                                    composerImpl.useNode();
                                }
                                Updater.m259setimpl(composerImpl, columnMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
                                Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope6, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                Updater.m257initimpl(composerImpl, Integer.valueOf(iHashCode6), ComposeUiNode.Companion.SetCompositeKeyHash);
                                Updater.m258reconcileimpl(composerImpl, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                                Updater.m259setimpl(composerImpl, modifierMaterializeModifier6, ComposeUiNode.Companion.SetModifier);
                                String strStringResource2 = DpKt.stringResource(R.string.payment_bank, composerImpl);
                                StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
                                ComposerImpl composerImpl7 = composerImpl;
                                TextKt.m246TextNvy7gAk(strStringResource2, null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).labelSmall, composerImpl7, 384, 0, 131066);
                                TextKt.m246TextNvy7gAk(strM, null, ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).titleSmall, composerImpl7, 384, 0, 131066);
                                composerImpl.end(true);
                                r4 = 0;
                            }
                            composerImpl.end(r4);
                            if (StringsKt.isBlank(str7)) {
                                z4 = r4;
                                str3 = str7;
                                boxScopeInstance = boxScopeInstance2;
                                composerImpl.startReplaceGroup(519728292);
                            } else {
                                composerImpl.startReplaceGroup(919345138);
                                if (StringsKt.isBlank(str2)) {
                                    composerImpl.startReplaceGroup(519728292);
                                } else {
                                    composerImpl.startReplaceGroup(1415130824);
                                    KitKt.Hairline(null, composerImpl, r4);
                                }
                                composerImpl.end(r4);
                                Modifier modifierFillMaxWidth3 = SizeKt.fillMaxWidth(companion, 1.0f);
                                boxScopeInstance = boxScopeInstance2;
                                RowMeasurePolicy rowMeasurePolicy4 = RowKt.rowMeasurePolicy(boxScopeInstance, vertical, composerImpl, 54);
                                int iHashCode7 = Long.hashCode(composerImpl.compositeKeyHashCode);
                                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope7 = composerImpl.currentCompositionLocalScope();
                                Modifier modifierMaterializeModifier7 = AbsoluteAlignment.materializeModifier(composerImpl, modifierFillMaxWidth3);
                                ComposeUiNode.Companion.getClass();
                                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$3 = ComposeUiNode.Companion.Constructor;
                                composerImpl.startReusableNode();
                                if (composerImpl.inserting) {
                                    composerImpl.createNode(layoutNode$Companion$Constructor$3);
                                } else {
                                    composerImpl.useNode();
                                }
                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$9 = ComposeUiNode.Companion.SetMeasurePolicy;
                                Updater.m259setimpl(composerImpl, rowMeasurePolicy4, composeUiNode$Companion$SetModifier$9);
                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$10 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                                Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope7, composeUiNode$Companion$SetModifier$10);
                                Integer numValueOf3 = Integer.valueOf(iHashCode7);
                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$11 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                Updater.m257initimpl(composerImpl, numValueOf3, composeUiNode$Companion$SetModifier$11);
                                OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$3 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
                                Updater.m258reconcileimpl(composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$3);
                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetModifier;
                                Modifier modifierM122paddingqDBjuR0$default2 = OffsetKt.m122paddingqDBjuR0$default(ErrorCode$EnumUnboxingLocalUtility.m(composerImpl, modifierMaterializeModifier7, composeUiNode$Companion$SetModifier$12, 1.0f, true), 0.0f, 0.0f, 10.0f, 0.0f, 11);
                                ColumnMeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(1.0f), horizontal, composerImpl, 6);
                                int iHashCode8 = Long.hashCode(composerImpl.compositeKeyHashCode);
                                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope8 = composerImpl.currentCompositionLocalScope();
                                Modifier modifierMaterializeModifier8 = AbsoluteAlignment.materializeModifier(composerImpl, modifierM122paddingqDBjuR0$default2);
                                composerImpl.startReusableNode();
                                if (composerImpl.inserting) {
                                    composerImpl.createNode(layoutNode$Companion$Constructor$3);
                                } else {
                                    composerImpl.useNode();
                                }
                                Updater.m259setimpl(composerImpl, columnMeasurePolicy3, composeUiNode$Companion$SetModifier$9);
                                Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope8, composeUiNode$Companion$SetModifier$10);
                                ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode8, composerImpl, composeUiNode$Companion$SetModifier$11, composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$3);
                                Updater.m259setimpl(composerImpl, modifierMaterializeModifier8, composeUiNode$Companion$SetModifier$12);
                                TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.payment_account, composerImpl), null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(TypographyKt.LocalTypography)).labelSmall, composerImpl, 384, 0, 131066);
                                UeWorkflowUiKt$$ExternalSyntheticLambda15 ueWorkflowUiKt$$ExternalSyntheticLambda16 = new UeWorkflowUiKt$$ExternalSyntheticLambda15((byte) 3);
                                ueWorkflowUiKt$$ExternalSyntheticLambda16.f$0 = serviceReceipt;
                                VarHandle.storeStoreFence();
                                SimpleLayoutKt.SelectionContainer(null, Thread_jvmKt.rememberComposableLambda(1349097905, ueWorkflowUiKt$$ExternalSyntheticLambda16, composerImpl), composerImpl, 48);
                                composerImpl.end(true);
                                str3 = str7;
                                UeWorkflowUiKt.UeCopyChip(str3, "copy_account_btn", false, composerImpl, 48, 4);
                                composerImpl.end(true);
                                z4 = 0;
                            }
                            composerImpl.end(z4);
                            if (l == null || l.longValue() <= 0 || str5 == null) {
                                z5 = false;
                                composerImpl.startReplaceGroup(519728292);
                            } else {
                                composerImpl.startReplaceGroup(920437516);
                                if (StringsKt.isBlank(str2) && StringsKt.isBlank(str3)) {
                                    composerImpl.startReplaceGroup(519728292);
                                    z6 = false;
                                } else {
                                    z6 = false;
                                    composerImpl.startReplaceGroup(1415167368);
                                    KitKt.Hairline(null, composerImpl, 0);
                                }
                                composerImpl.end(z6);
                                Modifier modifierFillMaxWidth4 = SizeKt.fillMaxWidth(companion, 1.0f);
                                RowMeasurePolicy rowMeasurePolicy5 = RowKt.rowMeasurePolicy(boxScopeInstance, vertical, composerImpl, 54);
                                int iHashCode9 = Long.hashCode(composerImpl.compositeKeyHashCode);
                                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope9 = composerImpl.currentCompositionLocalScope();
                                Modifier modifierMaterializeModifier9 = AbsoluteAlignment.materializeModifier(composerImpl, modifierFillMaxWidth4);
                                ComposeUiNode.Companion.getClass();
                                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$4 = ComposeUiNode.Companion.Constructor;
                                composerImpl.startReusableNode();
                                if (composerImpl.inserting) {
                                    composerImpl.createNode(layoutNode$Companion$Constructor$4);
                                } else {
                                    composerImpl.useNode();
                                }
                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetMeasurePolicy;
                                Updater.m259setimpl(composerImpl, rowMeasurePolicy5, composeUiNode$Companion$SetModifier$13);
                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                                Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope9, composeUiNode$Companion$SetModifier$14);
                                Integer numValueOf4 = Integer.valueOf(iHashCode9);
                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$15 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                Updater.m257initimpl(composerImpl, numValueOf4, composeUiNode$Companion$SetModifier$15);
                                OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$4 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
                                Updater.m258reconcileimpl(composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$4);
                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$16 = ComposeUiNode.Companion.SetModifier;
                                Modifier modifierM122paddingqDBjuR0$default3 = OffsetKt.m122paddingqDBjuR0$default(ErrorCode$EnumUnboxingLocalUtility.m(composerImpl, modifierMaterializeModifier9, composeUiNode$Companion$SetModifier$16, 1.0f, true), 0.0f, 0.0f, 10.0f, 0.0f, 11);
                                ColumnMeasurePolicy columnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(1.0f), horizontal, composerImpl, 6);
                                int iHashCode10 = Long.hashCode(composerImpl.compositeKeyHashCode);
                                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope10 = composerImpl.currentCompositionLocalScope();
                                Modifier modifierMaterializeModifier10 = AbsoluteAlignment.materializeModifier(composerImpl, modifierM122paddingqDBjuR0$default3);
                                composerImpl.startReusableNode();
                                if (composerImpl.inserting) {
                                    composerImpl.createNode(layoutNode$Companion$Constructor$4);
                                } else {
                                    composerImpl.useNode();
                                }
                                Updater.m259setimpl(composerImpl, columnMeasurePolicy4, composeUiNode$Companion$SetModifier$13);
                                Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope10, composeUiNode$Companion$SetModifier$14);
                                ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode10, composerImpl, composeUiNode$Companion$SetModifier$15, composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$4);
                                Updater.m259setimpl(composerImpl, modifierMaterializeModifier10, composeUiNode$Companion$SetModifier$16);
                                String strStringResource3 = DpKt.stringResource(R.string.payment_amount, composerImpl);
                                StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = TypographyKt.LocalTypography;
                                TextKt.m246TextNvy7gAk(strStringResource3, null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal2)).labelSmall, composerImpl, 384, 0, 131066);
                                TextKt.m246TextNvy7gAk(str5, null, ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal2)).titleSmall.merge(WorkflowUiKt.Tabular), composerImpl, 384, 0, 131066);
                                composerImpl.end(true);
                                UeWorkflowUiKt.UeCopyChip(l.toString(), "copy_amount_btn", false, composerImpl, 48, 4);
                                composerImpl.end(true);
                                z5 = false;
                            }
                            composerImpl.end(z5);
                            z7 = z5;
                        } else {
                            composerImpl.startReplaceGroup(i3);
                            z7 = i2;
                        }
                        composerImpl.end(z7);
                        composerImpl.end(z7);
                        z8 = true;
                        composerImpl2 = composerImpl;
                    }
                    composerImpl2.end(z8);
                }
                break;
        }
        return unit;
    }

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda216(byte b) {
        this.$r8$classId = b;
    }
}
