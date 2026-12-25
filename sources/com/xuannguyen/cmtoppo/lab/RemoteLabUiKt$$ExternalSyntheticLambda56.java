package com.xuannguyen.cmtoppo.lab;

import android.content.Context;
import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement$SpacedAligned;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TooltipKt$$ExternalSyntheticLambda1;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.internal.Thread_jvmKt;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayout$1;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.Check;
import com.xuannguyen.cmtoppo.CheckKind;
import com.xuannguyen.cmtoppo.DeviceInfo;
import com.xuannguyen.cmtoppo.DeviceKt;
import com.xuannguyen.cmtoppo.UiText;
import com.xuannguyen.cmtoppo.UiTextKt;
import com.xuannguyen.cmtoppo.core.DeviceIdentityResolver;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.ui.KitKt;
import com.xuannguyen.cmtoppo.ui.KitKt$$ExternalSyntheticLambda7;
import com.xuannguyen.cmtoppo.ui.UeWorkflowUiKt;
import com.xuannguyen.cmtoppo.ui.UeWorkflowUiKt$$ExternalSyntheticLambda225;
import com.xuannguyen.cmtoppo.ui.UeWorkflowUiKt$$ExternalSyntheticLambda8;
import com.xuannguyen.cmtoppo.ui.WorkflowState;
import com.xuannguyen.cmtoppo.ui.WorkflowUiKt;
import com.xuannguyen.cmtoppo.ui.WorkflowUiKt$$ExternalSyntheticLambda54;
import com.xuannguyen.cmtoppo.ui.WorkflowUiKt$$ExternalSyntheticLambda72;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import com.xuannguyen.cmtoppo.ui.theme.ShapeKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RemoteLabUiKt$$ExternalSyntheticLambda56 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ Object f$4;
    public /* synthetic */ Object f$5;
    public /* synthetic */ Object f$6;

    public /* synthetic */ RemoteLabUiKt$$ExternalSyntheticLambda56(byte b) {
        this.$r8$classId = b;
    }

    /* JADX WARN: Code duplicated, block: B:136:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:139:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:140:0x0409  */
    /* JADX WARN: Code duplicated, block: B:142:0x0420  */
    /* JADX WARN: Code duplicated, block: B:144:0x042a  */
    /* JADX WARN: Code duplicated, block: B:179:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:75:0x0306  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        boolean z3;
        WorkflowState workflowState;
        int i;
        boolean z4;
        Integer numValueOf;
        Modifier.Companion companion;
        NeverEqualPolicy neverEqualPolicy;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        Object next;
        Object next2;
        boolean z9;
        boolean z10;
        boolean z11;
        Object obj3;
        Context context;
        String strSubstringBefore$default;
        String strSubstringBefore$default2;
        boolean z12;
        String strStringResource;
        UiText uiText;
        UiText uiTextCustomer;
        String strResolve;
        UiText uiText2;
        UiText uiTextCustomer2;
        byte b = this.$r8$classId;
        NeverEqualPolicy neverEqualPolicy2 = Composer.Companion.Empty;
        Unit unit = Unit.INSTANCE;
        Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                String str = (String) this.f$0;
                Function2 function2 = (Function2) this.f$1;
                Function0 function0 = (Function0) this.f$2;
                boolean z13 = this.f$3;
                Function0 function1 = (Function0) this.f$4;
                Function0 function3 = (Function0) this.f$5;
                String str2 = (String) this.f$6;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(companion2, 14.0f, 16.0f);
                    Arrangement$SpacedAligned arrangement$SpacedAlignedM123spacedBy0680j_4 = OffsetKt.m123spacedBy0680j_4(12.0f);
                    BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement$SpacedAlignedM123spacedBy0680j_4, horizontal, composerImpl, 6);
                    int iHashCode = Long.hashCode(composerImpl.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl, modifierM119paddingVpY3zN4);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                        composerImpl.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl.useNode();
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
                    Updater.m259setimpl(composerImpl, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$2 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope, composeUiNode$Companion$SetModifier$2);
                    Integer numValueOf2 = Integer.valueOf(iHashCode);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$3 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    Updater.m257initimpl(composerImpl, numValueOf2, composeUiNode$Companion$SetModifier$3);
                    OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$1 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
                    Updater.m258reconcileimpl(composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$4 = ComposeUiNode.Companion.SetModifier;
                    Updater.m259setimpl(composerImpl, modifierMaterializeModifier, composeUiNode$Companion$SetModifier$4);
                    ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(4.0f), horizontal, composerImpl, 6);
                    int iHashCode2 = Long.hashCode(composerImpl.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl, companion2);
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                        composerImpl.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl.useNode();
                    }
                    Updater.m259setimpl(composerImpl, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
                    Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, composeUiNode$Companion$SetModifier$2);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode2, composerImpl, composeUiNode$Companion$SetModifier$3, composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    Updater.m259setimpl(composerImpl, modifierMaterializeModifier2, composeUiNode$Companion$SetModifier$4);
                    String strStringResource2 = DpKt.stringResource(R.string.remote_lab_code_title, composerImpl);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
                    TextKt.m246TextNvy7gAk(strStringResource2, null, ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).titleMedium, composerImpl, 384, 24576, 114682);
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.remote_lab_code_subtitle, composerImpl), null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).bodySmall, composerImpl, 384, 0, 131066);
                    composerImpl.end(true);
                    RemoteLabUiKt.RemoteCodeEightSlotField(str, function2, function0, composerImpl, 0);
                    if (z13) {
                        composerImpl.startReplaceGroup(1062396898);
                        TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.remote_lab_code_digits_only_hint, composerImpl), null, ColorKt.Warning, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).bodySmall, composerImpl, 384, 0, 131066);
                        z = false;
                    } else {
                        z = false;
                        composerImpl.startReplaceGroup(1015868564);
                    }
                    composerImpl.end(z);
                    Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion2, 1.0f);
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.SpaceBetween, Alignment.Companion.CenterVertically, composerImpl, 54);
                    int iHashCode3 = Long.hashCode(composerImpl.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = composerImpl.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier3 = AbsoluteAlignment.materializeModifier(composerImpl, modifierFillMaxWidth);
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                        composerImpl.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl.useNode();
                    }
                    Updater.m259setimpl(composerImpl, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, composeUiNode$Companion$SetModifier$2);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode3, composerImpl, composeUiNode$Companion$SetModifier$3, composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    Updater.m259setimpl(composerImpl, modifierMaterializeModifier3, composeUiNode$Companion$SetModifier$4);
                    long j = ColorKt.BrandContainer;
                    RoundedCornerShape roundedCornerShape = ShapeKt.ControlShape;
                    Modifier modifierM128heightInVpY3zN4$default = SizeKt.m128heightInVpY3zN4$default(companion2, 48.0f, 0.0f, 2);
                    KitKt$$ExternalSyntheticLambda7 kitKt$$ExternalSyntheticLambda7 = new KitKt$$ExternalSyntheticLambda7((byte) 1);
                    kitKt$$ExternalSyntheticLambda7.f$0 = str2;
                    kitKt$$ExternalSyntheticLambda7.f$1 = str;
                    VarHandle.storeStoreFence();
                    SurfaceKt.m243Surfaceo_FOJdg(function1, modifierM128heightInVpY3zN4$default, false, roundedCornerShape, j, 0L, 0.0f, null, null, Thread_jvmKt.rememberComposableLambda(-1215859651, kitKt$$ExternalSyntheticLambda7, composerImpl), composerImpl, 24624, 996);
                    if (str.length() > 0) {
                        composerImpl.startReplaceGroup(1263059107);
                        ButtonKt.TextButton(function3, SizeKt.m128heightInVpY3zN4$default(companion2, 48.0f, 0.0f, 2), false, null, null, OffsetKt.m111PaddingValuesYgX7TsA$default(8.0f, 2), RemoteLabUiKt.f30lambda$607767606, composerImpl, 817889328, 380);
                        z2 = false;
                    } else {
                        z2 = false;
                        composerImpl.startReplaceGroup(1214519152);
                    }
                    composerImpl.end(z2);
                    composerImpl.end(true);
                    composerImpl.end(true);
                } else {
                    composerImpl.skipToGroupEnd();
                }
                break;
            case 1:
                boolean z14 = this.f$3;
                WorkflowState workflowState2 = (WorkflowState) this.f$0;
                Function1 function4 = (Function1) this.f$6;
                Function3 function5 = (Function3) this.f$1;
                MutableState mutableState = (MutableState) this.f$2;
                MutableState mutableState2 = (MutableState) this.f$4;
                MutableState mutableState3 = (MutableState) this.f$5;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (composerImpl2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    Modifier modifierM119paddingVpY3zN5 = OffsetKt.m119paddingVpY3zN4(companion2, 16.0f, z14 ? 12.0f : 14.0f);
                    ColumnMeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(z14 ? 8.0f : 10.0f), Alignment.Companion.Start, composerImpl2, 0);
                    int iHashCode4 = Long.hashCode(composerImpl2.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = composerImpl2.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier4 = AbsoluteAlignment.materializeModifier(composerImpl2, modifierM119paddingVpY3zN5);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$2 = ComposeUiNode.Companion.Constructor;
                    composerImpl2.startReusableNode();
                    if (composerImpl2.inserting) {
                        composerImpl2.createNode(layoutNode$Companion$Constructor$2);
                    } else {
                        composerImpl2.useNode();
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$5 = ComposeUiNode.Companion.SetMeasurePolicy;
                    Updater.m259setimpl(composerImpl2, columnMeasurePolicy3, composeUiNode$Companion$SetModifier$5);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$6 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, composeUiNode$Companion$SetModifier$6);
                    Integer numValueOf3 = Integer.valueOf(iHashCode4);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$7 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    Updater.m257initimpl(composerImpl2, numValueOf3, composeUiNode$Companion$SetModifier$7);
                    OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$2 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
                    Updater.m258reconcileimpl(composerImpl2, ownerSnapshotObserver$onCommitAffectingLayout$2);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$8 = ComposeUiNode.Companion.SetModifier;
                    Updater.m259setimpl(composerImpl2, modifierMaterializeModifier4, composeUiNode$Companion$SetModifier$8);
                    Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion2, 1.0f);
                    BoxScopeInstance boxScopeInstance = OffsetKt.SpaceBetween;
                    BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
                    RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(boxScopeInstance, vertical, composerImpl2, 54);
                    int iHashCode5 = Long.hashCode(composerImpl2.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope5 = composerImpl2.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier5 = AbsoluteAlignment.materializeModifier(composerImpl2, modifierFillMaxWidth2);
                    composerImpl2.startReusableNode();
                    if (composerImpl2.inserting) {
                        composerImpl2.createNode(layoutNode$Companion$Constructor$2);
                    } else {
                        composerImpl2.useNode();
                    }
                    Updater.m259setimpl(composerImpl2, rowMeasurePolicy2, composeUiNode$Companion$SetModifier$5);
                    Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope5, composeUiNode$Companion$SetModifier$6);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode5, composerImpl2, composeUiNode$Companion$SetModifier$7, composerImpl2, ownerSnapshotObserver$onCommitAffectingLayout$2);
                    Updater.m259setimpl(composerImpl2, modifierMaterializeModifier5, composeUiNode$Companion$SetModifier$8);
                    String strStringResource3 = DpKt.stringResource(R.string.ue_conn_pair_card_title, composerImpl2);
                    Modifier modifierM122paddingqDBjuR0$default = OffsetKt.m122paddingqDBjuR0$default(RowScope.weight$default(), 0.0f, 0.0f, 8.0f, 0.0f, 11);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = TypographyKt.LocalTypography;
                    TextKt.m246TextNvy7gAk(strStringResource3, modifierM122paddingqDBjuR0$default, ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl2.consume(staticProvidableCompositionLocal2)).titleMedium, composerImpl2, 384, 0, 131064);
                    if (z14) {
                        composerImpl2.startReplaceGroup(-1603486224);
                        TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_conn_split_active_pill, composerImpl2), OffsetKt.m119paddingVpY3zN4(ImageKt.m38backgroundbw27NRU(companion2, ColorKt.BrandContainer, RoundedCornerShapeKt.CircleShape), 8.0f, 3.0f), ColorKt.Brand, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl2.consume(staticProvidableCompositionLocal2)).labelSmall, composerImpl2, 384, 0, 131064);
                        z3 = false;
                    } else {
                        z3 = false;
                        composerImpl2.startReplaceGroup(-1948504103);
                    }
                    composerImpl2.end(z3);
                    composerImpl2.end(true);
                    if (z14) {
                        workflowState = workflowState2;
                        i = KitKt.uePair(workflowState.device.oem, ((Boolean) mutableState.getValue()).booleanValue()).splitSub;
                    } else {
                        workflowState = workflowState2;
                        i = R.string.ue_conn_pair_card_sub;
                    }
                    String strStringResource4 = DpKt.stringResource(i, composerImpl2);
                    TextStyle textStyle = ((Typography) composerImpl2.consume(staticProvidableCompositionLocal2)).bodySmall;
                    long j2 = ColorKt.Muted;
                    TextKt.m246TextNvy7gAk(strStringResource4, null, j2, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, textStyle, composerImpl2, 384, 0, 131066);
                    String str3 = workflowState.connectionCode;
                    boolean z15 = workflowState.connectionBusy;
                    boolean z16 = !z15;
                    boolean z17 = !workflowState.getRunning() && workflowState.getCanPair();
                    boolean z18 = !workflowState.getRunning() && !z15 && !((Boolean) mutableState2.getValue()).booleanValue() && StringsKt.isBlank(workflowState.pairingPortInput) && workflowState.getNeedsPairing() && workflowState.connectionCode.length() == 6 && workflowState.connectionSetup.pairingPort != null && workflowState.getCanPair();
                    boolean zChanged = composerImpl2.changed(function4);
                    Object objRememberedValue = composerImpl2.rememberedValue();
                    Object obj4 = objRememberedValue;
                    if (zChanged || objRememberedValue == neverEqualPolicy2) {
                        UeWorkflowUiKt$$ExternalSyntheticLambda8 ueWorkflowUiKt$$ExternalSyntheticLambda8 = new UeWorkflowUiKt$$ExternalSyntheticLambda8((byte) 6);
                        ueWorkflowUiKt$$ExternalSyntheticLambda8.f$0 = function4;
                        VarHandle.storeStoreFence();
                        composerImpl2.updateRememberedValue(ueWorkflowUiKt$$ExternalSyntheticLambda8);
                        obj4 = ueWorkflowUiKt$$ExternalSyntheticLambda8;
                    }
                    Function0 function6 = (Function0) obj4;
                    boolean zChanged2 = composerImpl2.changed(function5) | composerImpl2.changedInstance(workflowState);
                    Object objRememberedValue2 = composerImpl2.rememberedValue();
                    Object obj5 = objRememberedValue2;
                    if (zChanged2 || objRememberedValue2 == neverEqualPolicy2) {
                        UeWorkflowUiKt$$ExternalSyntheticLambda225 ueWorkflowUiKt$$ExternalSyntheticLambda225 = new UeWorkflowUiKt$$ExternalSyntheticLambda225((byte) 0);
                        ueWorkflowUiKt$$ExternalSyntheticLambda225.f$0 = function5;
                        ueWorkflowUiKt$$ExternalSyntheticLambda225.f$1 = workflowState;
                        VarHandle.storeStoreFence();
                        composerImpl2.updateRememberedValue(ueWorkflowUiKt$$ExternalSyntheticLambda225);
                        obj5 = ueWorkflowUiKt$$ExternalSyntheticLambda225;
                    }
                    UeWorkflowUiKt.UeSixDigitCodeField(str3, z16, z17, z18, function6, (Function1) obj5, composerImpl2, 0);
                    UeWorkflowUiKt.UeConnectionFeedbackAndPorts(workflowState, ((Boolean) mutableState2.getValue()).booleanValue(), true, function5, function4, composerImpl2, 384);
                    if (z14) {
                        composerImpl2.startReplaceGroup(1640106655);
                        Modifier modifierM122paddingqDBjuR0$default2 = OffsetKt.m122paddingqDBjuR0$default(SizeKt.fillMaxWidth(companion2, 1.0f), 0.0f, 2.0f, 0.0f, 0.0f, 13);
                        Arrangement$SpacedAligned arrangement$SpacedAlignedM123spacedBy0680j_5 = OffsetKt.m123spacedBy0680j_4(4.0f);
                        WorkflowUiKt$$ExternalSyntheticLambda54 workflowUiKt$$ExternalSyntheticLambda54 = new WorkflowUiKt$$ExternalSyntheticLambda54((byte) 4);
                        workflowUiKt$$ExternalSyntheticLambda54.f$3 = mutableState3;
                        workflowUiKt$$ExternalSyntheticLambda54.f$1 = mutableState2;
                        workflowUiKt$$ExternalSyntheticLambda54.f$0 = workflowState;
                        workflowUiKt$$ExternalSyntheticLambda54.f$2 = function4;
                        VarHandle.storeStoreFence();
                        OffsetKt.FlowRow(modifierM122paddingqDBjuR0$default2, boxScopeInstance, arrangement$SpacedAlignedM123spacedBy0680j_5, null, 0, 0, Thread_jvmKt.rememberComposableLambda(-1209902451, workflowUiKt$$ExternalSyntheticLambda54, composerImpl2), composerImpl2, 1573302, 56);
                        composerImpl2.end(false);
                        z4 = true;
                    } else {
                        composerImpl2.startReplaceGroup(1641265807);
                        Modifier modifierM122paddingqDBjuR0$default3 = OffsetKt.m122paddingqDBjuR0$default(SizeKt.fillMaxWidth(companion2, 1.0f), 0.0f, 2.0f, 0.0f, 0.0f, 13);
                        RowMeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(boxScopeInstance, vertical, composerImpl2, 54);
                        int iHashCode6 = Long.hashCode(composerImpl2.compositeKeyHashCode);
                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope6 = composerImpl2.currentCompositionLocalScope();
                        Modifier modifierMaterializeModifier6 = AbsoluteAlignment.materializeModifier(composerImpl2, modifierM122paddingqDBjuR0$default3);
                        composerImpl2.startReusableNode();
                        if (composerImpl2.inserting) {
                            composerImpl2.createNode(layoutNode$Companion$Constructor$2);
                        } else {
                            composerImpl2.useNode();
                        }
                        Updater.m259setimpl(composerImpl2, rowMeasurePolicy3, composeUiNode$Companion$SetModifier$5);
                        Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope6, composeUiNode$Companion$SetModifier$6);
                        ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode6, composerImpl2, composeUiNode$Companion$SetModifier$7, composerImpl2, ownerSnapshotObserver$onCommitAffectingLayout$2);
                        Updater.m259setimpl(composerImpl2, modifierMaterializeModifier6, composeUiNode$Companion$SetModifier$8);
                        TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_conn_wifi_short, composerImpl2), OffsetKt.m122paddingqDBjuR0$default(RowScope.weight$default(), 0.0f, 0.0f, 8.0f, 0.0f, 11), j2, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl2.consume(staticProvidableCompositionLocal2)).labelSmall, composerImpl2, 384, 0, 131064);
                        String strStringResource5 = DpKt.stringResource(((Boolean) mutableState2.getValue()).booleanValue() ? R.string.ue_conn_manual_port_hide : R.string.ue_conn_manual_port_show, composerImpl2);
                        boolean zChanged3 = composerImpl2.changed(mutableState2);
                        Object objRememberedValue3 = composerImpl2.rememberedValue();
                        Object obj6 = objRememberedValue3;
                        if (zChanged3 || objRememberedValue3 == neverEqualPolicy2) {
                            TooltipKt$$ExternalSyntheticLambda1 tooltipKt$$ExternalSyntheticLambda1 = new TooltipKt$$ExternalSyntheticLambda1((byte) 27);
                            tooltipKt$$ExternalSyntheticLambda1.f$0 = mutableState2;
                            VarHandle.storeStoreFence();
                            composerImpl2.updateRememberedValue(tooltipKt$$ExternalSyntheticLambda1);
                            obj6 = tooltipKt$$ExternalSyntheticLambda1;
                        }
                        UeWorkflowUiKt.m688UeTextLinkcf5BqRc(strStringResource5, "manual_ports", 0L, (Function0) obj6, composerImpl2, 48, 4);
                        z4 = true;
                        composerImpl2.end(true);
                        composerImpl2.end(false);
                    }
                    composerImpl2.end(z4);
                } else {
                    composerImpl2.skipToGroupEnd();
                }
                break;
            default:
                WorkflowState workflowState3 = (WorkflowState) this.f$1;
                boolean z19 = this.f$3;
                Context context2 = (Context) this.f$2;
                Function1 function7 = (Function1) this.f$4;
                String str4 = (String) this.f$0;
                String str5 = (String) this.f$6;
                String str6 = (String) this.f$5;
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                BiasAlignment.Horizontal horizontal2 = Alignment.Companion.Start;
                ComposerImpl composerImpl3 = (ComposerImpl) composer3;
                if (composerImpl3.shouldExecute((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                    Modifier modifierM121paddingqDBjuR0 = OffsetKt.m121paddingqDBjuR0(companion2, 16.0f, 12.0f, 8.0f, 12.0f);
                    ColumnMeasurePolicy columnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(8.0f), horizontal2, composerImpl3, 6);
                    int iHashCode7 = Long.hashCode(composerImpl3.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope7 = composerImpl3.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier7 = AbsoluteAlignment.materializeModifier(composerImpl3, modifierM121paddingqDBjuR0);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$3 = ComposeUiNode.Companion.Constructor;
                    composerImpl3.startReusableNode();
                    if (composerImpl3.inserting) {
                        composerImpl3.createNode(layoutNode$Companion$Constructor$3);
                    } else {
                        composerImpl3.useNode();
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$9 = ComposeUiNode.Companion.SetMeasurePolicy;
                    Updater.m259setimpl(composerImpl3, columnMeasurePolicy4, composeUiNode$Companion$SetModifier$9);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$10 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    Updater.m259setimpl(composerImpl3, persistentCompositionLocalHashMapCurrentCompositionLocalScope7, composeUiNode$Companion$SetModifier$10);
                    Integer numValueOf4 = Integer.valueOf(iHashCode7);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$11 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    Updater.m257initimpl(composerImpl3, numValueOf4, composeUiNode$Companion$SetModifier$11);
                    OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$3 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
                    Updater.m258reconcileimpl(composerImpl3, ownerSnapshotObserver$onCommitAffectingLayout$3);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetModifier;
                    Updater.m259setimpl(composerImpl3, modifierMaterializeModifier7, composeUiNode$Companion$SetModifier$12);
                    Modifier modifierFillMaxWidth3 = SizeKt.fillMaxWidth(companion2, 1.0f);
                    RowMeasurePolicy rowMeasurePolicy4 = RowKt.rowMeasurePolicy(OffsetKt.f10Start, Alignment.Companion.Top, composerImpl3, 48);
                    int iHashCode8 = Long.hashCode(composerImpl3.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope8 = composerImpl3.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier8 = AbsoluteAlignment.materializeModifier(composerImpl3, modifierFillMaxWidth3);
                    composerImpl3.startReusableNode();
                    if (composerImpl3.inserting) {
                        composerImpl3.createNode(layoutNode$Companion$Constructor$3);
                    } else {
                        composerImpl3.useNode();
                    }
                    Updater.m259setimpl(composerImpl3, rowMeasurePolicy4, composeUiNode$Companion$SetModifier$9);
                    Updater.m259setimpl(composerImpl3, persistentCompositionLocalHashMapCurrentCompositionLocalScope8, composeUiNode$Companion$SetModifier$10);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode8, composerImpl3, composeUiNode$Companion$SetModifier$11, composerImpl3, ownerSnapshotObserver$onCommitAffectingLayout$3);
                    LayoutWeightElement layoutWeightElementM = ErrorCode$EnumUnboxingLocalUtility.m(composerImpl3, modifierMaterializeModifier8, composeUiNode$Companion$SetModifier$12, 1.0f, true);
                    ColumnMeasurePolicy columnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(2.0f), horizontal2, composerImpl3, 6);
                    int iHashCode9 = Long.hashCode(composerImpl3.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope9 = composerImpl3.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier9 = AbsoluteAlignment.materializeModifier(composerImpl3, layoutWeightElementM);
                    composerImpl3.startReusableNode();
                    if (composerImpl3.inserting) {
                        composerImpl3.createNode(layoutNode$Companion$Constructor$3);
                    } else {
                        composerImpl3.useNode();
                    }
                    Updater.m259setimpl(composerImpl3, columnMeasurePolicy5, composeUiNode$Companion$SetModifier$9);
                    Updater.m259setimpl(composerImpl3, persistentCompositionLocalHashMapCurrentCompositionLocalScope9, composeUiNode$Companion$SetModifier$10);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode9, composerImpl3, composeUiNode$Companion$SetModifier$11, composerImpl3, ownerSnapshotObserver$onCommitAffectingLayout$3);
                    Updater.m259setimpl(composerImpl3, modifierMaterializeModifier9, composeUiNode$Companion$SetModifier$12);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal3 = TypographyKt.LocalTypography;
                    TextKt.m246TextNvy7gAk(str4, null, ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl3.consume(staticProvidableCompositionLocal3)).titleMedium, composerImpl3, 384, 0, 131066);
                    String strStringResource6 = DpKt.stringResource(R.string.ue_device_running, new Object[]{str5, str6}, composerImpl3);
                    TextStyle textStyleMerge = ((Typography) composerImpl3.consume(staticProvidableCompositionLocal3)).bodyMedium.merge(WorkflowUiKt.Tabular);
                    long j3 = ColorKt.Muted;
                    TextKt.m246TextNvy7gAk(strStringResource6, null, j3, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, textStyleMerge, composerImpl3, 384, 0, 131066);
                    DeviceInfo deviceInfo = workflowState3.device;
                    List list = workflowState3.basicChecks;
                    deviceInfo.getClass();
                    boolean z20 = deviceInfo.vivoCnCameraInstalled;
                    String strStringResource7 = null;
                    if (!deviceInfo.isVivo() || !Intrinsics.areEqual(deviceInfo.region, "GLO")) {
                        numValueOf = null;
                    } else if (z20) {
                        numValueOf = Integer.valueOf(R.string.ue_vivo_camera_edition_cn_short);
                    } else {
                        numValueOf = StringsKt__StringsJVMKt.equals(deviceInfo.cameraCountryCode, "CY") ? Integer.valueOf(R.string.ue_vivo_camera_edition_glo_short) : Integer.valueOf(R.string.ue_vivo_camera_edition_glo_ai_off_short);
                    }
                    if (numValueOf == null) {
                        composerImpl3.startReplaceGroup(77744036);
                        composerImpl3.end(false);
                        companion = companion2;
                    } else {
                        composerImpl3.startReplaceGroup(77744037);
                        String strStringResource8 = DpKt.stringResource(numValueOf.intValue(), composerImpl3);
                        companion = companion2;
                        Modifier modifierTestTag = TestTagKt.testTag(companion, "ue_vivo_camera_ai_status");
                        TextStyle textStyle2 = ((Typography) composerImpl3.consume(staticProvidableCompositionLocal3)).bodySmall;
                        if (z20) {
                            j3 = ColorKt.Success;
                        }
                        TextKt.m246TextNvy7gAk(strStringResource8, modifierTestTag, j3, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, textStyle2, composerImpl3, 48, 0, 131064);
                        composerImpl3.end(false);
                    }
                    composerImpl3.end(true);
                    boolean z21 = (workflowState3.getRunning() || workflowState3.checking || workflowState3.catalogLoading) ? false : true;
                    Modifier modifierTestTag2 = TestTagKt.testTag(SizeKt.m132size3ABfNKs(companion, 48.0f), "ue_refresh_device");
                    boolean zChanged4 = composerImpl3.changed(function7);
                    Object objRememberedValue4 = composerImpl3.rememberedValue();
                    if (!zChanged4) {
                        if (objRememberedValue4 == neverEqualPolicy) {
                        }
                        neverEqualPolicy = neverEqualPolicy2;
                        obj = objRememberedValue4;
                        ButtonKt.IconButton((Function0) obj, modifierTestTag2, z21, null, null, KitKt.lambda$63538304, composerImpl3, 1572912, 56);
                        composerImpl3.end(true);
                        if (deviceInfo.isVivo() || !StringsKt__StringsJVMKt.equals(deviceInfo.vivoOverseas, "yes")) {
                            z5 = false;
                            composerImpl3.startReplaceGroup(975646784);
                        } else {
                            Set set = ArraysKt.toSet(new String[]{"vivo_x200", "vivo_x200_pro"});
                            String str7 = deviceInfo.projectId;
                            str7.getClass();
                            if (CollectionsKt.contains(set, DeviceIdentityResolver.deviceByProject(str7))) {
                                composerImpl3.startReplaceGroup(996778151);
                                boolean hasLiveMtkModem = deviceInfo.getHasLiveMtkModem();
                                Modifier modifierTestTag3 = TestTagKt.testTag(SizeKt.fillMaxWidth(companion, 1.0f), hasLiveMtkModem ? "ue_vivo_sm31_md1_ready" : "ue_vivo_sm31_md1_pending");
                                RoundedCornerShape roundedCornerShape2 = ShapeKt.ControlShape;
                                long j4 = hasLiveMtkModem ? ColorKt.SuccessContainer : ColorKt.WarningContainer;
                                WorkflowUiKt$$ExternalSyntheticLambda72 workflowUiKt$$ExternalSyntheticLambda72 = new WorkflowUiKt$$ExternalSyntheticLambda72((byte) 4);
                                workflowUiKt$$ExternalSyntheticLambda72.f$0 = hasLiveMtkModem;
                                VarHandle.storeStoreFence();
                                SurfaceKt.m242SurfaceT9BRK9s(modifierTestTag3, roundedCornerShape2, j4, 0L, 0.0f, null, Thread_jvmKt.rememberComposableLambda(-578861364, workflowUiKt$$ExternalSyntheticLambda72, composerImpl3), composerImpl3, 12582912, 120);
                                z5 = false;
                            } else {
                                z5 = false;
                                composerImpl3.startReplaceGroup(975646784);
                            }
                        }
                        composerImpl3.end(z5);
                        if (list.isEmpty() && z19) {
                            composerImpl3.startReplaceGroup(997804158);
                            ArrayList arrayList = new ArrayList();
                            for (Object obj7 : list) {
                                if (ArraysKt.toSet(new CheckKind[]{CheckKind.Device, CheckKind.Kernel, CheckKind.Boot, CheckKind.Slot}).contains(((Check) obj7).kind)) {
                                    arrayList.add(obj7);
                                }
                            }
                            if (arrayList.isEmpty()) {
                                z8 = true;
                            } else {
                                int size = arrayList.size();
                                int i2 = 0;
                                while (true) {
                                    if (i2 < size) {
                                        Object obj8 = arrayList.get(i2);
                                        i2++;
                                        if (!((Check) obj8).ok) {
                                            z8 = false;
                                            break;
                                        }
                                    } else {
                                        z8 = true;
                                    }
                                }
                            }
                            Iterator it = list.iterator();
                            do {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                            } while (((Check) next).kind != CheckKind.Storage);
                            Check check = (Check) next;
                            Iterator it2 = list.iterator();
                            do {
                                if (!it2.hasNext()) {
                                    next2 = null;
                                    break;
                                }
                                next2 = it2.next();
                            } while (((Check) next2).kind != CheckKind.Battery);
                            Check check2 = (Check) next2;
                            if (z8 && ((check == null || check.ok) && (check2 == null || check2.ok))) {
                                composerImpl3.startReplaceGroup(998267949);
                                if (check == null || (uiText2 = check.detail) == null || (uiTextCustomer2 = UiTextKt.customer(uiText2)) == null) {
                                    context = context2;
                                } else {
                                    String strResolve2 = uiTextCustomer2.resolve(context);
                                    strSubstringBefore$default = strResolve2 != null ? StringsKt.substringBefore$default(strResolve2, " · ") : null;
                                    if (check2 != null || (uiText = check2.detail) == null || (uiTextCustomer = UiTextKt.customer(uiText)) == null || (strResolve = uiTextCustomer.resolve(context)) == null) {
                                        context = context2;
                                        context = context2;
                                        context = context2;
                                        context = context2;
                                        strSubstringBefore$default2 = null;
                                    } else {
                                        context = context2;
                                        strSubstringBefore$default2 = StringsKt.substringBefore$default(strResolve, " (");
                                    }
                                    String strM = ObjectListKt$$ExternalSyntheticOutline0.m("✓ ", DpKt.stringResource(R.string.ue_compat_ready, composerImpl3));
                                    if (strSubstringBefore$default == null) {
                                        composerImpl3.startReplaceGroup(998643916);
                                        z12 = false;
                                        composerImpl3.end(false);
                                        strStringResource = null;
                                    } else {
                                        z12 = false;
                                        composerImpl3.startReplaceGroup(998643917);
                                        strStringResource = DpKt.stringResource(R.string.ue_compat_free, new Object[]{strSubstringBefore$default}, composerImpl3);
                                        composerImpl3.end(false);
                                    }
                                    if (strSubstringBefore$default2 == null) {
                                        composerImpl3.startReplaceGroup(998734281);
                                    } else {
                                        composerImpl3.startReplaceGroup(998734282);
                                        strStringResource7 = DpKt.stringResource(R.string.ue_compat_battery, new Object[]{strSubstringBefore$default2}, composerImpl3);
                                    }
                                    composerImpl3.end(z12);
                                    TextKt.m246TextNvy7gAk(CollectionsKt.joinToString$default(ArraysKt.filterNotNull(new String[]{strM, strStringResource, strStringResource7}), " · ", null, null, null, 62), null, ColorKt.Success, 0L, FontWeight.SemiBold, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl3.consume(TypographyKt.LocalTypography)).bodyMedium.merge(WorkflowUiKt.Tabular), composerImpl3, 1573248, 0, 131002);
                                    z6 = false;
                                    composerImpl3.end(false);
                                    z7 = true;
                                }
                                context = context2;
                                if (check2 != null) {
                                    context = context2;
                                    context = context2;
                                    context = context2;
                                    context = context2;
                                    strSubstringBefore$default2 = null;
                                } else {
                                    context = context2;
                                    context = context2;
                                    context = context2;
                                    context = context2;
                                    strSubstringBefore$default2 = null;
                                }
                                String strM2 = ObjectListKt$$ExternalSyntheticOutline0.m("✓ ", DpKt.stringResource(R.string.ue_compat_ready, composerImpl3));
                                if (strSubstringBefore$default == null) {
                                    composerImpl3.startReplaceGroup(998643916);
                                    z12 = false;
                                    composerImpl3.end(false);
                                    strStringResource = null;
                                } else {
                                    z12 = false;
                                    composerImpl3.startReplaceGroup(998643917);
                                    strStringResource = DpKt.stringResource(R.string.ue_compat_free, new Object[]{strSubstringBefore$default}, composerImpl3);
                                    composerImpl3.end(false);
                                }
                                if (strSubstringBefore$default2 == null) {
                                    composerImpl3.startReplaceGroup(998734281);
                                } else {
                                    composerImpl3.startReplaceGroup(998734282);
                                    strStringResource7 = DpKt.stringResource(R.string.ue_compat_battery, new Object[]{strSubstringBefore$default2}, composerImpl3);
                                }
                                composerImpl3.end(z12);
                                TextKt.m246TextNvy7gAk(CollectionsKt.joinToString$default(ArraysKt.filterNotNull(new String[]{strM2, strStringResource, strStringResource7}), " · ", null, null, null, 62), null, ColorKt.Success, 0L, FontWeight.SemiBold, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl3.consume(TypographyKt.LocalTypography)).bodyMedium.merge(WorkflowUiKt.Tabular), composerImpl3, 1573248, 0, 131002);
                                z6 = false;
                                composerImpl3.end(false);
                                z7 = true;
                            } else {
                                composerImpl3.startReplaceGroup(999096269);
                                ColumnMeasurePolicy columnMeasurePolicy6 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(6.0f), horizontal2, composerImpl3, 6);
                                int iHashCode10 = Long.hashCode(composerImpl3.compositeKeyHashCode);
                                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope10 = composerImpl3.currentCompositionLocalScope();
                                Modifier modifierMaterializeModifier10 = AbsoluteAlignment.materializeModifier(composerImpl3, companion);
                                ComposeUiNode.Companion.getClass();
                                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$4 = ComposeUiNode.Companion.Constructor;
                                composerImpl3.startReusableNode();
                                if (composerImpl3.inserting) {
                                    composerImpl3.createNode(layoutNode$Companion$Constructor$4);
                                } else {
                                    composerImpl3.useNode();
                                }
                                Updater.m259setimpl(composerImpl3, columnMeasurePolicy6, ComposeUiNode.Companion.SetMeasurePolicy);
                                Updater.m259setimpl(composerImpl3, persistentCompositionLocalHashMapCurrentCompositionLocalScope10, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                Updater.m257initimpl(composerImpl3, Integer.valueOf(iHashCode10), ComposeUiNode.Companion.SetCompositeKeyHash);
                                Updater.m258reconcileimpl(composerImpl3, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                                Updater.m259setimpl(composerImpl3, modifierMaterializeModifier10, ComposeUiNode.Companion.SetModifier);
                                if (z8) {
                                    z9 = false;
                                    composerImpl3.startReplaceGroup(-641677908);
                                } else {
                                    composerImpl3.startReplaceGroup(-618140786);
                                    z9 = false;
                                    UeWorkflowUiKt.UeCheckChip(DpKt.stringResource(R.string.ue_chip_device_check, composerImpl3), false, composerImpl3, 48, 4);
                                }
                                composerImpl3.end(z9);
                                if (check == null || check.ok) {
                                    z10 = false;
                                    composerImpl3.startReplaceGroup(-641677908);
                                } else {
                                    composerImpl3.startReplaceGroup(-617943812);
                                    z10 = false;
                                    UeWorkflowUiKt.UeCheckChip(DpKt.stringResource(R.string.check_storage, composerImpl3) + ": " + UiTextKt.customer(check.detail).resolve(context2), false, composerImpl3, 48, 4);
                                }
                                composerImpl3.end(z10);
                                if (check2 == null || check2.ok) {
                                    z11 = false;
                                    composerImpl3.startReplaceGroup(-641677908);
                                } else {
                                    composerImpl3.startReplaceGroup(-617694603);
                                    z11 = false;
                                    UeWorkflowUiKt.UeCheckChip(DpKt.stringResource(R.string.basic_charge_minimum_help, new Object[]{Integer.valueOf(DeviceKt.minimumBattery(workflowState3.profile.id))}, composerImpl3), true, composerImpl3, 432, 0);
                                }
                                composerImpl3.end(z11);
                                if (check == null || check.ok) {
                                    z6 = false;
                                    composerImpl3.startReplaceGroup(-641677908);
                                } else {
                                    composerImpl3.startReplaceGroup(-617320557);
                                    String strStringResource9 = DpKt.stringResource(R.string.storage_open, composerImpl3);
                                    boolean zChanged5 = composerImpl3.changed(function7);
                                    Object objRememberedValue5 = composerImpl3.rememberedValue();
                                    if (zChanged5 || objRememberedValue5 == neverEqualPolicy) {
                                        obj3 = objRememberedValue5;
                                        UeWorkflowUiKt$$ExternalSyntheticLambda8 ueWorkflowUiKt$$ExternalSyntheticLambda9 = new UeWorkflowUiKt$$ExternalSyntheticLambda8((byte) 3);
                                        ueWorkflowUiKt$$ExternalSyntheticLambda9.f$0 = function7;
                                        VarHandle.storeStoreFence();
                                        composerImpl3.updateRememberedValue(ueWorkflowUiKt$$ExternalSyntheticLambda9);
                                        obj3 = ueWorkflowUiKt$$ExternalSyntheticLambda9;
                                    }
                                    KitKt.m679SecondaryButtonfWhpE4E(strStringResource9, null, false, 0L, null, (Function0) obj3, composerImpl3, 0, 30);
                                    z6 = false;
                                }
                                composerImpl3.end(z6);
                                z7 = true;
                                composerImpl3.end(true);
                                composerImpl3.end(z6);
                            }
                        } else {
                            z6 = false;
                            z7 = true;
                            composerImpl3.startReplaceGroup(975646784);
                        }
                        composerImpl3.end(z6);
                        composerImpl3.end(z7);
                    } else {
                        neverEqualPolicy = neverEqualPolicy2;
                    }
                    neverEqualPolicy = neverEqualPolicy2;
                    obj = objRememberedValue4;
                    UeWorkflowUiKt$$ExternalSyntheticLambda8 ueWorkflowUiKt$$ExternalSyntheticLambda10 = new UeWorkflowUiKt$$ExternalSyntheticLambda8((byte) 2);
                    ueWorkflowUiKt$$ExternalSyntheticLambda10.f$0 = function7;
                    VarHandle.storeStoreFence();
                    composerImpl3.updateRememberedValue(ueWorkflowUiKt$$ExternalSyntheticLambda10);
                    Object obj9 = ueWorkflowUiKt$$ExternalSyntheticLambda10;
                    neverEqualPolicy = neverEqualPolicy2;
                    obj9 = objRememberedValue4;
                    ButtonKt.IconButton((Function0) obj9, modifierTestTag2, z21, null, null, KitKt.lambda$63538304, composerImpl3, 1572912, 56);
                    composerImpl3.end(true);
                    if (deviceInfo.isVivo()) {
                        z5 = false;
                        composerImpl3.startReplaceGroup(975646784);
                    } else {
                        z5 = false;
                        composerImpl3.startReplaceGroup(975646784);
                    }
                    composerImpl3.end(z5);
                    if (list.isEmpty()) {
                        z6 = false;
                        z7 = true;
                        composerImpl3.startReplaceGroup(975646784);
                    } else {
                        z6 = false;
                        z7 = true;
                        composerImpl3.startReplaceGroup(975646784);
                    }
                    composerImpl3.end(z6);
                    composerImpl3.end(z7);
                } else {
                    composerImpl3.skipToGroupEnd();
                }
                break;
        }
        return unit;
    }
}
