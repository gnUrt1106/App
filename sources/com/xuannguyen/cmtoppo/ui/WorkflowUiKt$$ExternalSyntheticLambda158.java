package com.xuannguyen.cmtoppo.ui;

import android.graphics.Typeface;
import android.text.Spannable;
import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.SuspendAnimationKt$$ExternalSyntheticLambda1;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.FocusableNode$$ExternalSyntheticLambda0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.contextmenu.ContextMenuColors;
import androidx.compose.foundation.contextmenu.ContextMenuScope;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowRowScopeInstance;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.VerticalAlignElement;
import androidx.compose.foundation.lazy.LazyListIntervalContent$$ExternalSyntheticLambda2;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1;
import androidx.compose.foundation.text.selection.SelectionMagnifierKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.SnapshotStateKt__DerivedStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.internal.Thread_jvmKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayout$1;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.android.style.TypefaceSpan;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.MainViewModel$checkWorker$1;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.lab.RemoteLabUiKt;
import com.xuannguyen.cmtoppo.service.UsdtWallet;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import com.xuannguyen.cmtoppo.ui.theme.ShapeKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt$$ExternalSyntheticLambda2;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.conscrypt.FileClientSessionCache;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda158 implements Function3 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda158(byte b) {
        this.$r8$classId = b;
    }

    private final Object invoke$com$xuannguyen$cmtoppo$ui$WorkflowUiKt$$ExternalSyntheticLambda272(Object obj, Object obj2, Object obj3) {
        WorkflowState workflowState = (WorkflowState) this.f$0;
        ElapsedTimerSlice elapsedTimerSlice = (ElapsedTimerSlice) this.f$1;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((ColumnScopeInstance) obj).getClass();
        ComposerImpl composerImpl = (ComposerImpl) composer;
        if (composerImpl.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            TextKt.m246TextNvy7gAk(workflowState.bootDiagnosticStatus, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, composerImpl, 0, 0, 262142);
            if (elapsedTimerSlice.rootBusy) {
                composerImpl.startReplaceGroup(-552282936);
                ProgressIndicatorKt.m235LinearProgressIndicatorrIrjwxo(SizeKt.fillMaxWidth(Modifier.Companion.$$INSTANCE, 1.0f), 0L, 0L, 0, 0.0f, composerImpl, 6, 30);
                WorkflowUiKt.BootDiagnosticElapsedLine(elapsedTimerSlice, composerImpl, 0);
            } else {
                composerImpl.startReplaceGroup(-631911210);
            }
            composerImpl.end(false);
        } else {
            composerImpl.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:214:0x0953  */
    /* JADX WARN: Code duplicated, block: B:219:0x0967  */
    /* JADX WARN: Code duplicated, block: B:241:0x0a46  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r1v5, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r4v3, types: [androidx.compose.runtime.Composer, androidx.compose.runtime.ComposerImpl] */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v8, types: [com.xuannguyen.cmtoppo.ui.WorkflowUiKt$$ExternalSyntheticLambda157, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object obj4;
        boolean z;
        boolean z2;
        int i;
        String strStringResource;
        byte b = this.$r8$classId;
        byte b2 = 11;
        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                List list = (List) this.f$0;
                MutableState mutableState = (MutableState) this.f$1;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((FlowRowScopeInstance) obj).getClass();
                ?? r4 = (ComposerImpl) composer;
                if (r4.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                    Iterator it = list.iterator();
                    int i2 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            Object next = it.next();
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                UnsignedKt.throwIndexOverflow();
                                throw null;
                            }
                            String strStringResource2 = DpKt.stringResource(((Number) next).intValue(), r4);
                            boolean zAreEqual = Intrinsics.areEqual(StringsKt.trim((String) mutableState.getValue()).toString(), strStringResource2);
                            RoundedCornerShape roundedCornerShape = RoundedCornerShapeKt.CircleShape;
                            long j = zAreEqual ? ColorKt.BrandContainer : ColorKt.CanvasSurface;
                            BorderStroke borderStrokeM36BorderStrokecXLIe8U = ImageKt.m36BorderStrokecXLIe8U(1.0f, zAreEqual ? ColorKt.Brand : ColorKt.Separator);
                            Modifier modifierTestTag = TestTagKt.testTag(companion, "support_quick_chip_" + i2);
                            boolean zChanged = r4.changed(mutableState) | r4.changed(strStringResource2);
                            ?? RememberedValue = r4.rememberedValue();
                            if (zChanged || RememberedValue == neverEqualPolicy) {
                                RememberedValue = new WorkflowUiKt$$ExternalSyntheticLambda157((byte) 1);
                                RememberedValue.f$0 = strStringResource2;
                                RememberedValue.f$1 = mutableState;
                                VarHandle.storeStoreFence();
                                r4.updateRememberedValue(RememberedValue);
                            }
                            WorkflowUiKt$$ExternalSyntheticLambda218 workflowUiKt$$ExternalSyntheticLambda218 = new WorkflowUiKt$$ExternalSyntheticLambda218((byte) 0);
                            workflowUiKt$$ExternalSyntheticLambda218.f$0 = zAreEqual;
                            workflowUiKt$$ExternalSyntheticLambda218.f$1 = strStringResource2;
                            VarHandle.storeStoreFence();
                            SurfaceKt.m243Surfaceo_FOJdg((Function0) RememberedValue, modifierTestTag, false, roundedCornerShape, j, 0L, 0.0f, borderStrokeM36BorderStrokecXLIe8U, null, Thread_jvmKt.rememberComposableLambda(491183451, workflowUiKt$$ExternalSyntheticLambda218, r4), r4, 0, 740);
                            i2 = i3;
                        }
                    }
                } else {
                    r4.skipToGroupEnd();
                }
                return unit;
            case 1:
                ?? r1 = (Function1) this.f$0;
                ContextMenuColors contextMenuColors = (ContextMenuColors) this.f$1;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ComposerImpl composerImpl = (ComposerImpl) composer2;
                if (composerImpl.shouldExecute((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                    Object objRememberedValue = composerImpl.rememberedValue();
                    if (objRememberedValue == neverEqualPolicy) {
                        obj4 = objRememberedValue;
                        ContextMenuScope contextMenuScope = new ContextMenuScope();
                        contextMenuScope.composables = new SnapshotStateList();
                        VarHandle.storeStoreFence();
                        composerImpl.updateRememberedValue(contextMenuScope);
                        obj4 = contextMenuScope;
                    }
                    obj4 = objRememberedValue;
                    ContextMenuScope contextMenuScope2 = (ContextMenuScope) obj4;
                    contextMenuScope2.composables.clear();
                    r1.invoke(contextMenuScope2);
                    contextMenuScope2.Content$foundation(contextMenuColors, composerImpl, 0);
                } else {
                    composerImpl.skipToGroupEnd();
                }
                return unit;
            case 2:
                Function1 function1 = (Function1) this.f$0;
                MutableInteractionSourceImpl mutableInteractionSourceImpl = (MutableInteractionSourceImpl) this.f$1;
                ((Integer) obj3).getClass();
                ComposerImpl composerImpl2 = (ComposerImpl) ((Composer) obj2);
                composerImpl2.startReplaceGroup(-102778667);
                Object objRememberedValue2 = composerImpl2.rememberedValue();
                if (objRememberedValue2 == neverEqualPolicy) {
                    objRememberedValue2 = Updater.createCompositionCoroutineScope(composerImpl2);
                    composerImpl2.updateRememberedValue(objRememberedValue2);
                }
                CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue2;
                Object objRememberedValue3 = composerImpl2.rememberedValue();
                if (objRememberedValue3 == neverEqualPolicy) {
                    objRememberedValue3 = Updater.mutableStateOf$default(null);
                    composerImpl2.updateRememberedValue(objRememberedValue3);
                }
                MutableState mutableState2 = (MutableState) objRememberedValue3;
                MutableState mutableStateRememberUpdatedState = Updater.rememberUpdatedState(function1, composerImpl2);
                boolean zChanged2 = composerImpl2.changed(mutableInteractionSourceImpl);
                Object objRememberedValue4 = composerImpl2.rememberedValue();
                Object obj5 = objRememberedValue4;
                if (zChanged2 || objRememberedValue4 == neverEqualPolicy) {
                    FocusableNode$$ExternalSyntheticLambda0 focusableNode$$ExternalSyntheticLambda0 = new FocusableNode$$ExternalSyntheticLambda0((byte) 22);
                    focusableNode$$ExternalSyntheticLambda0.f$1 = mutableState2;
                    focusableNode$$ExternalSyntheticLambda0.f$0 = mutableInteractionSourceImpl;
                    VarHandle.storeStoreFence();
                    composerImpl2.updateRememberedValue(focusableNode$$ExternalSyntheticLambda0);
                    obj5 = focusableNode$$ExternalSyntheticLambda0;
                }
                Updater.DisposableEffect(mutableInteractionSourceImpl, (Function1) obj5, composerImpl2);
                boolean zChangedInstance = composerImpl2.changedInstance(coroutineScope) | composerImpl2.changed(mutableInteractionSourceImpl) | composerImpl2.changed(mutableStateRememberUpdatedState);
                Object objRememberedValue5 = composerImpl2.rememberedValue();
                Object obj6 = objRememberedValue5;
                if (zChangedInstance || objRememberedValue5 == neverEqualPolicy) {
                    TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1 textFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1 = new TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1();
                    textFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1.$scope = coroutineScope;
                    textFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1.$pressedInteraction = mutableState2;
                    textFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1.$interactionSource = mutableInteractionSourceImpl;
                    textFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1.$onTapState = mutableStateRememberUpdatedState;
                    VarHandle.storeStoreFence();
                    composerImpl2.updateRememberedValue(textFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1);
                    obj6 = textFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1;
                }
                Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(companion, mutableInteractionSourceImpl, (PointerInputEventHandler) obj6);
                composerImpl2.end(false);
                return modifierPointerInput;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                Function0 function0 = (Function0) this.f$0;
                Function1 function2 = (Function1) this.f$1;
                ((Integer) obj3).getClass();
                ComposerImpl composerImpl3 = (ComposerImpl) ((Composer) obj2);
                composerImpl3.startReplaceGroup(759876635);
                Object objRememberedValue6 = composerImpl3.rememberedValue();
                if (objRememberedValue6 == neverEqualPolicy) {
                    objRememberedValue6 = SnapshotStateKt__DerivedStateKt.derivedStateOf(function0);
                    composerImpl3.updateRememberedValue(objRememberedValue6);
                }
                State state = (State) objRememberedValue6;
                Object objRememberedValue7 = composerImpl3.rememberedValue();
                if (objRememberedValue7 == neverEqualPolicy) {
                    objRememberedValue7 = new Animatable(Offset.m297boximpl(((Offset) state.getValue()).packedValue), SelectionMagnifierKt.UnspecifiedSafeOffsetVectorConverter, Offset.m297boximpl(SelectionMagnifierKt.OffsetDisplacementThreshold), 8);
                    composerImpl3.updateRememberedValue(objRememberedValue7);
                }
                Animatable animatable = (Animatable) objRememberedValue7;
                boolean zChangedInstance2 = composerImpl3.changedInstance(animatable);
                Object objRememberedValue8 = composerImpl3.rememberedValue();
                if (zChangedInstance2 || objRememberedValue8 == neverEqualPolicy) {
                    objRememberedValue8 = new MainViewModel$checkWorker$1((Object) state, (Object) animatable, (Continuation) null, (byte) 12);
                    composerImpl3.updateRememberedValue(objRememberedValue8);
                }
                Updater.LaunchedEffect(composerImpl3, unit, (Function2) objRememberedValue8);
                AnimationState animationState = animatable.internalState;
                boolean zChanged3 = composerImpl3.changed(animationState);
                Object objRememberedValue9 = composerImpl3.rememberedValue();
                Object obj7 = objRememberedValue9;
                if (zChanged3 || objRememberedValue9 == neverEqualPolicy) {
                    SuspendAnimationKt$$ExternalSyntheticLambda1 suspendAnimationKt$$ExternalSyntheticLambda1 = new SuspendAnimationKt$$ExternalSyntheticLambda1((byte) 2);
                    suspendAnimationKt$$ExternalSyntheticLambda1.f$0 = animationState;
                    VarHandle.storeStoreFence();
                    composerImpl3.updateRememberedValue(suspendAnimationKt$$ExternalSyntheticLambda1);
                    obj7 = suspendAnimationKt$$ExternalSyntheticLambda1;
                }
                Modifier modifier = (Modifier) function2.invoke((Function0) obj7);
                composerImpl3.end(false);
                return modifier;
            case 4:
                Spannable spannable = (Spannable) this.f$0;
                LazyListIntervalContent$$ExternalSyntheticLambda2 lazyListIntervalContent$$ExternalSyntheticLambda2 = (LazyListIntervalContent$$ExternalSyntheticLambda2) this.f$1;
                SpanStyle spanStyle = (SpanStyle) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                int iIntValue4 = ((Integer) obj3).intValue();
                FontFamily fontFamily = spanStyle.fontFamily;
                FontWeight fontWeight = spanStyle.fontWeight;
                if (fontWeight == null) {
                    fontWeight = FontWeight.Normal;
                }
                FontStyle fontStyle = spanStyle.fontStyle;
                FontStyle fontStyleM565boximpl = FontStyle.m565boximpl(fontStyle != null ? fontStyle.value : 0);
                FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
                Typeface typeface = (Typeface) lazyListIntervalContent$$ExternalSyntheticLambda2.invoke(fontFamily, fontWeight, fontStyleM565boximpl, FontSynthesis.m566boximpl(fontSynthesis != null ? fontSynthesis.value : 65535));
                TypefaceSpan typefaceSpan = new TypefaceSpan((byte) 0);
                typefaceSpan.typeface = typeface;
                VarHandle.storeStoreFence();
                spannable.setSpan(typefaceSpan, iIntValue3, iIntValue4, 33);
                return unit;
            case 5:
                String str = (String) this.f$0;
                MutableState mutableState3 = (MutableState) this.f$1;
                Composer composer3 = (Composer) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                BiasAlignment.Vertical vertical = Alignment.Companion.Top;
                ((Function2) obj).getClass();
                ComposerImpl composerImpl4 = (ComposerImpl) composer3;
                if (composerImpl4.shouldExecute((iIntValue5 & 17) != 16, iIntValue5 & 1)) {
                    Modifier modifierM120paddingVpY3zN4$default = OffsetKt.m120paddingVpY3zN4$default(SizeKt.fillMaxWidth(companion, 1.0f), 0.0f, 2.0f, 1);
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.f10Start, Alignment.Companion.CenterVertically, composerImpl4, 48);
                    int iHashCode = Long.hashCode(composerImpl4.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl4.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl4, modifierM120paddingVpY3zN4$default);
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
                    Updater.m259setimpl(composerImpl4, modifierMaterializeModifier, composeUiNode$Companion$SetModifier$4);
                    Modifier modifierWeight$default = RowScope.weight$default();
                    RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(4.0f), vertical, composerImpl4, 6);
                    int iHashCode2 = Long.hashCode(composerImpl4.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl4.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl4, modifierWeight$default);
                    composerImpl4.startReusableNode();
                    if (composerImpl4.inserting) {
                        composerImpl4.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl4.useNode();
                    }
                    Updater.m259setimpl(composerImpl4, rowMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
                    Updater.m259setimpl(composerImpl4, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, composeUiNode$Companion$SetModifier$2);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode2, composerImpl4, composeUiNode$Companion$SetModifier$3, composerImpl4, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    Updater.m259setimpl(composerImpl4, modifierMaterializeModifier2, composeUiNode$Companion$SetModifier$4);
                    composerImpl4.startReplaceGroup(1724501503);
                    int i4 = 0;
                    while (true) {
                        if (i4 >= 4) {
                            break;
                        }
                        Character orNull = StringsKt.getOrNull(str, i4);
                        if (((Boolean) mutableState3.getValue()).booleanValue()) {
                            int length = str.length();
                            if (i4 != (length <= 7 ? length : 7)) {
                                if (((Boolean) mutableState3.getValue()).booleanValue()) {
                                }
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        } else if (((Boolean) mutableState3.getValue()).booleanValue() && str.length() == 0 && i4 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        RemoteLabUiKt.CodeSlotBox(orNull, z2, ((Boolean) mutableState3.getValue()).booleanValue() && i4 == str.length(), RowScope.weight$default(), composerImpl4, 0);
                        i4++;
                    }
                    composerImpl4.end(false);
                    composerImpl4.end(true);
                    TextKt.m246TextNvy7gAk("–", OffsetKt.m120paddingVpY3zN4$default(companion, 8.0f, 0.0f, 2), ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl4.consume(TypographyKt.LocalTypography)).titleMedium, composerImpl4, 438, 0, 131064);
                    Modifier modifierWeight$default2 = RowScope.weight$default();
                    RowMeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(4.0f), vertical, composerImpl4, 6);
                    int iHashCode3 = Long.hashCode(composerImpl4.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = composerImpl4.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier3 = AbsoluteAlignment.materializeModifier(composerImpl4, modifierWeight$default2);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$2 = ComposeUiNode.Companion.Constructor;
                    composerImpl4.startReusableNode();
                    if (composerImpl4.inserting) {
                        composerImpl4.createNode(layoutNode$Companion$Constructor$2);
                    } else {
                        composerImpl4.useNode();
                    }
                    Updater.m259setimpl(composerImpl4, rowMeasurePolicy3, ComposeUiNode.Companion.SetMeasurePolicy);
                    Updater.m259setimpl(composerImpl4, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    Updater.m257initimpl(composerImpl4, Integer.valueOf(iHashCode3), ComposeUiNode.Companion.SetCompositeKeyHash);
                    Updater.m258reconcileimpl(composerImpl4, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                    Updater.m259setimpl(composerImpl4, modifierMaterializeModifier3, ComposeUiNode.Companion.SetModifier);
                    composerImpl4.startReplaceGroup(-1809421101);
                    for (int i5 = 0; i5 < 4; i5++) {
                        int i6 = i5 + 4;
                        Character orNull2 = StringsKt.getOrNull(str, i6);
                        if (((Boolean) mutableState3.getValue()).booleanValue()) {
                            int length2 = str.length();
                            if (length2 > 7) {
                                length2 = 7;
                            }
                            if (i6 == length2) {
                                z = true;
                            } else {
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                        RemoteLabUiKt.CodeSlotBox(orNull2, z, ((Boolean) mutableState3.getValue()).booleanValue() && i6 == str.length(), new LayoutWeightElement(1.0f, true), composerImpl4, 0);
                    }
                    composerImpl4.end(false);
                    composerImpl4.end(true);
                    composerImpl4.end(true);
                } else {
                    composerImpl4.skipToGroupEnd();
                }
                return unit;
            case 6:
                RomProfile romProfile = (RomProfile) this.f$0;
                Integer num = (Integer) this.f$1;
                Composer composer4 = (Composer) obj2;
                ((Integer) obj3).getClass();
                ((AnimatedVisibilityScope) obj).getClass();
                Modifier modifierM122paddingqDBjuR0$default = OffsetKt.m122paddingqDBjuR0$default(Modifier.Companion.$$INSTANCE, 0.0f, 0.0f, 0.0f, 12.0f, 7);
                ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(6.0f), Alignment.Companion.Start, composer4, 6);
                ComposerImpl composerImpl5 = (ComposerImpl) composer4;
                int iHashCode4 = Long.hashCode(composerImpl5.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = composerImpl5.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier4 = AbsoluteAlignment.materializeModifier(composer4, modifierM122paddingqDBjuR0$default);
                ComposeUiNode.Companion.getClass();
                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$3 = ComposeUiNode.Companion.Constructor;
                ComposerImpl composerImpl6 = (ComposerImpl) composer4;
                composerImpl6.startReusableNode();
                if (composerImpl6.inserting) {
                    composerImpl6.createNode(layoutNode$Companion$Constructor$3);
                } else {
                    composerImpl6.useNode();
                }
                Updater.m259setimpl(composer4, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                Updater.m259setimpl(composer4, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                Updater.m257initimpl(composer4, Integer.valueOf(iHashCode4), ComposeUiNode.Companion.SetCompositeKeyHash);
                Updater.m258reconcileimpl(composer4, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                Updater.m259setimpl(composer4, modifierMaterializeModifier4, ComposeUiNode.Companion.SetModifier);
                String strStringResource3 = DpKt.stringResource(R.string.ue_release_build, new Object[]{romProfile.targetVersion}, composer4);
                StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
                TextStyle textStyleMerge = ((Typography) composerImpl6.consume(staticProvidableCompositionLocal)).bodyMedium.merge(WorkflowUiKt.Tabular);
                long j2 = ColorKt.Muted;
                TextKt.m246TextNvy7gAk(strStringResource3, null, j2, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, textStyleMerge, composer4, 384, 0, 131066);
                if (romProfile.getVivoRfUpgrade()) {
                    i = R.string.ue_vivo_rf_card_method;
                } else if (romProfile.getVivoSm31Stage2()) {
                    i = R.string.ue_vivo_sm31_card_method;
                } else if (romProfile.getVivoPreloadStage2()) {
                    i = R.string.ue_vivo_preload_stage2_card_method;
                } else if (romProfile.getVivoCnCamera()) {
                    i = R.string.ue_vivo_cn_camera_card_method;
                } else if (romProfile.getVivoZaloAudio()) {
                    i = R.string.ue_vivo_zalo_audio_card_method;
                } else if (romProfile.getVivoDeviceNotice()) {
                    i = R.string.ue_vivo_device_notice_card_method;
                } else if (romProfile.getVivoRegionSwitch()) {
                    i = R.string.ue_vivo_rs_card_method;
                } else {
                    i = romProfile.isVivo() ? R.string.ue_vivo_card_method : R.string.ue_card_method;
                }
                TextKt.m246TextNvy7gAk(DpKt.stringResource(i, composer4), null, j2, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl6.consume(staticProvidableCompositionLocal)).bodyMedium, composer4, 384, 0, 131066);
                if (num == null) {
                    composerImpl6.startReplaceGroup(1100013856);
                } else {
                    composerImpl6.startReplaceGroup(1100013857);
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(num.intValue(), composer4), null, j2, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl6.consume(staticProvidableCompositionLocal)).bodyMedium, composer4, 384, 0, 131066);
                }
                composerImpl6.end(false);
                composerImpl6.end(true);
                return unit;
            case 7:
                String str2 = (String) this.f$0;
                String str3 = ((UsdtWallet) this.f$1).network;
                FlowRowScopeInstance flowRowScopeInstance = (FlowRowScopeInstance) obj;
                Composer composer5 = (Composer) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                flowRowScopeInstance.getClass();
                if ((iIntValue6 & 6) == 0) {
                    iIntValue6 |= ((ComposerImpl) composer5).changed(flowRowScopeInstance) ? 4 : 2;
                }
                ComposerImpl composerImpl7 = (ComposerImpl) composer5;
                if (composerImpl7.shouldExecute((iIntValue6 & 19) != 18, iIntValue6 & 1)) {
                    if (str2 == null) {
                        composerImpl7.startReplaceGroup(428790601);
                    } else {
                        composerImpl7.startReplaceGroup(428790602);
                        TextKt.m246TextNvy7gAk(str2, null, ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl7.consume(TypographyKt.LocalTypography)).headlineSmall.merge(WorkflowUiKt.Tabular), composerImpl7, 384, 0, 131066);
                    }
                    composerImpl7.end(false);
                    boolean zEquals = str3.equals("TRC20");
                    BiasAlignment.Vertical vertical2 = Alignment.Companion.CenterVertically;
                    VerticalAlignElement verticalAlignElement = new VerticalAlignElement();
                    verticalAlignElement.alignment = vertical2;
                    VarHandle.storeStoreFence();
                    TextKt.m246TextNvy7gAk(str3, OffsetKt.m119paddingVpY3zN4(ImageKt.m38backgroundbw27NRU(verticalAlignElement, zEquals ? ColorKt.SuccessContainer : ColorKt.WarningContainer, ShapeKt.TagShape), 8.0f, 3.0f), zEquals ? ColorKt.Success : ColorKt.Warning, 0L, FontWeight.Bold, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl7.consume(TypographyKt.LocalTypography)).labelSmall, composerImpl7, 1572864, 0, 131000);
                } else {
                    composerImpl7.skipToGroupEnd();
                }
                return unit;
            case 8:
                Function0 function3 = (Function0) this.f$1;
                List list2 = (List) this.f$0;
                Composer composer6 = (Composer) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl8 = (ComposerImpl) composer6;
                if (!composerImpl8.shouldExecute((iIntValue7 & 17) != 16, iIntValue7 & 1)) {
                    composerImpl8.skipToGroupEnd();
                    return unit;
                }
                Modifier modifierTestTag2 = TestTagKt.testTag(OffsetKt.m122paddingqDBjuR0$default(OffsetKt.m120paddingVpY3zN4$default(ImageKt.scroll$default(SizeKt.fillMaxWidth(companion, 1.0f), ImageKt.rememberScrollState(composerImpl8), true), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 24.0f, 7), "ue_x9pro_ota_edition_sheet");
                ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(12.0f), Alignment.Companion.Start, composerImpl8, 6);
                int iHashCode5 = Long.hashCode(composerImpl8.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope5 = composerImpl8.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier5 = AbsoluteAlignment.materializeModifier(composerImpl8, modifierTestTag2);
                ComposeUiNode.Companion.getClass();
                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$4 = ComposeUiNode.Companion.Constructor;
                composerImpl8.startReusableNode();
                if (composerImpl8.inserting) {
                    composerImpl8.createNode(layoutNode$Companion$Constructor$4);
                } else {
                    composerImpl8.useNode();
                }
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$5 = ComposeUiNode.Companion.SetMeasurePolicy;
                Updater.m259setimpl(composerImpl8, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$5);
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$6 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                Updater.m259setimpl(composerImpl8, persistentCompositionLocalHashMapCurrentCompositionLocalScope5, composeUiNode$Companion$SetModifier$6);
                Integer numValueOf2 = Integer.valueOf(iHashCode5);
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$7 = ComposeUiNode.Companion.SetCompositeKeyHash;
                Updater.m257initimpl(composerImpl8, numValueOf2, composeUiNode$Companion$SetModifier$7);
                OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$2 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
                Updater.m258reconcileimpl(composerImpl8, ownerSnapshotObserver$onCommitAffectingLayout$2);
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$8 = ComposeUiNode.Companion.SetModifier;
                Updater.m259setimpl(composerImpl8, modifierMaterializeModifier5, composeUiNode$Companion$SetModifier$8);
                Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                RowMeasurePolicy rowMeasurePolicy4 = RowKt.rowMeasurePolicy(OffsetKt.SpaceBetween, Alignment.Companion.CenterVertically, composerImpl8, 54);
                int iHashCode6 = Long.hashCode(composerImpl8.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope6 = composerImpl8.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier6 = AbsoluteAlignment.materializeModifier(composerImpl8, modifierFillMaxWidth);
                composerImpl8.startReusableNode();
                if (composerImpl8.inserting) {
                    composerImpl8.createNode(layoutNode$Companion$Constructor$4);
                } else {
                    composerImpl8.useNode();
                }
                Updater.m259setimpl(composerImpl8, rowMeasurePolicy4, composeUiNode$Companion$SetModifier$5);
                Updater.m259setimpl(composerImpl8, persistentCompositionLocalHashMapCurrentCompositionLocalScope6, composeUiNode$Companion$SetModifier$6);
                ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode6, composerImpl8, composeUiNode$Companion$SetModifier$7, composerImpl8, ownerSnapshotObserver$onCommitAffectingLayout$2);
                Updater.m259setimpl(composerImpl8, modifierMaterializeModifier6, composeUiNode$Companion$SetModifier$8);
                String strStringResource4 = DpKt.stringResource(R.string.ue_x9pro_ota_edition_title, composerImpl8);
                Modifier modifierM122paddingqDBjuR0$default2 = OffsetKt.m122paddingqDBjuR0$default(new LayoutWeightElement(1.0f, true), 0.0f, 0.0f, 8.0f, 0.0f, 11);
                Object objRememberedValue10 = composerImpl8.rememberedValue();
                if (objRememberedValue10 == neverEqualPolicy) {
                    objRememberedValue10 = new KitKt$$ExternalSyntheticLambda0((byte) 24);
                    composerImpl8.updateRememberedValue(objRememberedValue10);
                }
                Modifier modifierSemantics = SemanticsModifierKt.semantics(modifierM122paddingqDBjuR0$default2, false, (Function1) objRememberedValue10);
                StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = TypographyKt.LocalTypography;
                TextKt.m246TextNvy7gAk(strStringResource4, modifierSemantics, ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl8.consume(staticProvidableCompositionLocal2)).titleLarge, composerImpl8, 384, 0, 131064);
                RoundedCornerShape roundedCornerShape2 = RoundedCornerShapeKt.CircleShape;
                long j3 = ColorKt.WarningContainer;
                SurfaceKt.m242SurfaceT9BRK9s(null, roundedCornerShape2, j3, 0L, 0.0f, null, KitKt.f51lambda$1761707976, composerImpl8, 12583296, 121);
                composerImpl8.end(true);
                String strStringResource5 = DpKt.stringResource(R.string.ue_x9pro_ota_edition_sheet_intro, composerImpl8);
                TextStyle textStyle = ((Typography) composerImpl8.consume(staticProvidableCompositionLocal2)).bodySmall;
                long j4 = ColorKt.Muted;
                TextKt.m246TextNvy7gAk(strStringResource5, null, j4, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, textStyle, composerImpl8, 384, 0, 131066);
                Modifier modifierTestTag3 = TestTagKt.testTag(SizeKt.fillMaxWidth(companion, 1.0f), "ue_x9pro_ota_edition_warnings");
                RoundedCornerShape roundedCornerShape3 = ShapeKt.ControlShape;
                StringsKt__StringsKt$$ExternalSyntheticLambda2 stringsKt__StringsKt$$ExternalSyntheticLambda2 = new StringsKt__StringsKt$$ExternalSyntheticLambda2((byte) 1);
                stringsKt__StringsKt$$ExternalSyntheticLambda2.f$0 = list2;
                VarHandle.storeStoreFence();
                SurfaceKt.m242SurfaceT9BRK9s(modifierTestTag3, roundedCornerShape3, j3, 0L, 0.0f, null, Thread_jvmKt.rememberComposableLambda(-786278692, stringsKt__StringsKt$$ExternalSyntheticLambda2, composerImpl8), composerImpl8, 12583302, 120);
                SurfaceKt.m242SurfaceT9BRK9s(TestTagKt.testTag(SizeKt.fillMaxWidth(companion, 1.0f), "ue_x9pro_ota_edition_recommendation"), roundedCornerShape3, ColorKt.SuccessContainer, 0L, 0.0f, null, KitKt.lambda$586525765, composerImpl8, 12583302, 120);
                TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_x9pro_ota_edition_soon_note, composerImpl8), null, j4, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl8.consume(staticProvidableCompositionLocal2)).bodySmall, composerImpl8, 384, 0, 131066);
                String strStringResource6 = DpKt.stringResource(R.string.ue_x9pro_ota_edition_close_cta, composerImpl8);
                Modifier modifierTestTag4 = TestTagKt.testTag(companion, "ue_x9pro_ota_edition_close");
                boolean zChanged4 = composerImpl8.changed(function3);
                Object objRememberedValue11 = composerImpl8.rememberedValue();
                Object obj8 = objRememberedValue11;
                if (zChanged4 || objRememberedValue11 == neverEqualPolicy) {
                    WorkflowUiKt$$ExternalSyntheticLambda26 workflowUiKt$$ExternalSyntheticLambda26 = new WorkflowUiKt$$ExternalSyntheticLambda26((byte) 11);
                    workflowUiKt$$ExternalSyntheticLambda26.f$0 = function3;
                    VarHandle.storeStoreFence();
                    composerImpl8.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda26);
                    obj8 = workflowUiKt$$ExternalSyntheticLambda26;
                }
                KitKt.PrimaryButton(strStringResource6, true, modifierTestTag4, false, (Function0) obj8, composerImpl8, 432, 8);
                composerImpl8.end(true);
                return unit;
            case 9:
                ChooseStepSlice chooseStepSlice = (ChooseStepSlice) this.f$0;
                Function1 function4 = (Function1) this.f$1;
                Composer composer7 = (Composer) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl9 = (ComposerImpl) composer7;
                if (composerImpl9.shouldExecute((iIntValue8 & 17) != 16, iIntValue8 & 1)) {
                    String strStringResource7 = DpKt.stringResource(R.string.rescue_option, composerImpl9);
                    boolean z3 = chooseStepSlice.rescueEnabled;
                    boolean z4 = chooseStepSlice.rescueEditable;
                    KitKt.m684SwitchRowcd68TDI(strStringResource7, z3, z4 && chooseStepSlice.editable, TestTagKt.testTag(companion, "rescue_option"), DpKt.stringResource(R.string.rescue_description, composerImpl9), 0L, function4, composerImpl9, 3072, 32);
                    if (z4 && chooseStepSlice.hasPlan) {
                        composerImpl9.startReplaceGroup(925335694);
                        TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.rescue_recheck, composerImpl9), null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl9.consume(TypographyKt.LocalTypography)).bodySmall, composerImpl9, 384, 0, 131066);
                    } else {
                        composerImpl9.startReplaceGroup(741445430);
                    }
                    composerImpl9.end(false);
                } else {
                    composerImpl9.skipToGroupEnd();
                }
                return unit;
            case 10:
                RepairStepSlice repairStepSlice = (RepairStepSlice) this.f$0;
                Function1 function5 = (Function1) this.f$1;
                Composer composer8 = (Composer) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl10 = (ComposerImpl) composer8;
                if (composerImpl10.shouldExecute((iIntValue9 & 17) != 16, iIntValue9 & 1)) {
                    Object objRememberedValue12 = composerImpl10.rememberedValue();
                    if (objRememberedValue12 == neverEqualPolicy) {
                        objRememberedValue12 = new WorkflowUiKt$$ExternalSyntheticLambda83(b2);
                        composerImpl10.updateRememberedValue(objRememberedValue12);
                    }
                    Modifier modifierSemantics2 = SemanticsModifierKt.semantics(companion, true, (Function1) objRememberedValue12);
                    RowMeasurePolicy rowMeasurePolicy5 = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(10.0f), Alignment.Companion.CenterVertically, composerImpl10, 54);
                    int iHashCode7 = Long.hashCode(composerImpl10.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope7 = composerImpl10.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier7 = AbsoluteAlignment.materializeModifier(composerImpl10, modifierSemantics2);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$5 = ComposeUiNode.Companion.Constructor;
                    composerImpl10.startReusableNode();
                    if (composerImpl10.inserting) {
                        composerImpl10.createNode(layoutNode$Companion$Constructor$5);
                    } else {
                        composerImpl10.useNode();
                    }
                    Updater.m259setimpl(composerImpl10, rowMeasurePolicy5, ComposeUiNode.Companion.SetMeasurePolicy);
                    Updater.m259setimpl(composerImpl10, persistentCompositionLocalHashMapCurrentCompositionLocalScope7, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    Updater.m257initimpl(composerImpl10, Integer.valueOf(iHashCode7), ComposeUiNode.Companion.SetCompositeKeyHash);
                    Updater.m258reconcileimpl(composerImpl10, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                    Updater.m259setimpl(composerImpl10, modifierMaterializeModifier7, ComposeUiNode.Companion.SetModifier);
                    ImageVector error = RectKt.getError();
                    Modifier modifierM132size3ABfNKs = SizeKt.m132size3ABfNKs(companion, 22.0f);
                    long j5 = ColorKt.Danger;
                    IconKt.m225Iconww6aTOc(error, null, modifierM132size3ABfNKs, j5, composerImpl10, 3504, 0);
                    String strStringResource8 = DpKt.stringResource(R.string.error_title, composerImpl10);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal3 = TypographyKt.LocalTypography;
                    TextKt.m246TextNvy7gAk(strStringResource8, null, j5, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl10.consume(staticProvidableCompositionLocal3)).titleMedium, composerImpl10, 384, 0, 131066);
                    composerImpl10.end(true);
                    composerImpl10.startReplaceGroup(1342580172);
                    String strStringResource9 = repairStepSlice.status;
                    String str4 = repairStepSlice.sessionId;
                    if (StringsKt.isBlank(strStringResource9)) {
                        strStringResource9 = DpKt.stringResource(R.string.customer_install_stopped, composerImpl10);
                    }
                    composerImpl10.end(false);
                    TextKt.m246TextNvy7gAk(strStringResource9, null, ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl10.consume(staticProvidableCompositionLocal3)).bodyMedium, composerImpl10, 384, 0, 131066);
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.engine_preserve, composerImpl10), null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl10.consume(staticProvidableCompositionLocal3)).bodyMedium, composerImpl10, 384, 0, 131066);
                    if (!repairStepSlice.profileUsesUeFlowUi || StringsKt.isBlank(str4)) {
                        composerImpl10.startReplaceGroup(-1542182861);
                    } else {
                        composerImpl10.startReplaceGroup(-1329354035);
                        UeWorkflowUiKt.UeSupportSessionBox(str4, function5, composerImpl10, 0);
                    }
                    composerImpl10.end(false);
                    if (repairStepSlice.engineCancelVisible) {
                        composerImpl10.startReplaceGroup(-1329126092);
                        WorkflowUiKt.ReportButton(repairStepSlice.reporting, repairStepSlice.running, function5, false, composerImpl10, 3072);
                    } else {
                        composerImpl10.startReplaceGroup(-1542182861);
                    }
                    composerImpl10.end(false);
                } else {
                    composerImpl10.skipToGroupEnd();
                }
                return unit;
            case 11:
                ListBuilder listBuilder = (ListBuilder) this.f$0;
                FlashStepSlice flashStepSlice = (FlashStepSlice) this.f$1;
                String str5 = flashStepSlice.profileX10Policy;
                Composer composer9 = (Composer) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl11 = (ComposerImpl) composer9;
                if (composerImpl11.shouldExecute((iIntValue10 & 17) != 16, iIntValue10 & 1)) {
                    KitKt.Rows(listBuilder, KitKt.f39lambda$1321684196, composerImpl11, 48);
                    if (str5.length() <= 0 || flashStepSlice.profileDevicePolicy) {
                        composerImpl11.startReplaceGroup(1161546931);
                    } else {
                        composerImpl11.startReplaceGroup(1331484405);
                        TextKt.m246TextNvy7gAk(DpKt.stringResource(str5.equals("restore") ? R.string.x10_cn_restore_note : R.string.x10_conversion_protection, composerImpl11), null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl11.consume(TypographyKt.LocalTypography)).bodySmall, composerImpl11, 384, 0, 131066);
                    }
                    composerImpl11.end(false);
                    if (flashStepSlice.profileInlineCapacityGuard) {
                        composerImpl11.startReplaceGroup(1331719571);
                        TextKt.m246TextNvy7gAk(DpKt.stringResource(flashStepSlice.profileTargetRegion.equals("CN") ? R.string.x9pro_restore_release_note : R.string.x9pro_ota_release_note, composerImpl11), null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl11.consume(TypographyKt.LocalTypography)).bodySmall, composerImpl11, 384, 0, 131066);
                    } else {
                        composerImpl11.startReplaceGroup(1161546931);
                    }
                    composerImpl11.end(false);
                } else {
                    composerImpl11.skipToGroupEnd();
                }
                return unit;
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                return invoke$com$xuannguyen$cmtoppo$ui$WorkflowUiKt$$ExternalSyntheticLambda272(obj, obj2, obj3);
            default:
                ArrayList arrayList = (ArrayList) this.f$0;
                MutableState mutableState4 = (MutableState) this.f$1;
                Composer composer10 = (Composer) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ((RowScope) obj).getClass();
                ComposerImpl composerImpl12 = (ComposerImpl) composer10;
                if (composerImpl12.shouldExecute((iIntValue11 & 17) != 16, iIntValue11 & 1)) {
                    if (((Boolean) mutableState4.getValue()).booleanValue()) {
                        strStringResource = ErrorCode$EnumUnboxingLocalUtility.m(composerImpl12, -1349553807, R.string.checks_hide_passed, composerImpl12, false);
                    } else {
                        composerImpl12.startReplaceGroup(-1349552226);
                        strStringResource = DpKt.stringResource(R.string.checks_show_passed, new Object[]{Integer.valueOf(arrayList.size())}, composerImpl12);
                        composerImpl12.end(false);
                    }
                    TextKt.m246TextNvy7gAk(strStringResource, null, ColorKt.Brand, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, composerImpl12, 384, 0, 262138);
                } else {
                    composerImpl12.skipToGroupEnd();
                }
                return unit;
        }
    }
}
