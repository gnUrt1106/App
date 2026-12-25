package com.xuannguyen.cmtoppo.ui;

import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.core.AnimationVector2D;
import androidx.compose.animation.core.ArcSplineKt;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.VisibilityThresholdsKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FillNode$$ExternalSyntheticLambda0;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyItemScopeImpl;
import androidx.compose.foundation.lazy.layout.LazyLayoutAnimateItemElement;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.text.HandleState;
import androidx.compose.foundation.text.LongPressTextDragObserverKt$$ExternalSyntheticLambda0;
import androidx.compose.foundation.text.TextFieldDelegateKt;
import androidx.compose.foundation.text.TextFieldSize;
import androidx.compose.foundation.text.input.internal.CoreTextFieldSemanticsModifierNode;
import androidx.compose.foundation.text.selection.SelectionMagnifierKt;
import androidx.compose.foundation.text.selection.SelectionManager;
import androidx.compose.foundation.text.selection.SelectionManager_androidKt$$ExternalSyntheticLambda4;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.Recomposer$$ExternalSyntheticLambda6;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.internal.Thread_jvmKt;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.RulerKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontFamilyResolverImpl;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpKt;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.os.BundleKt;
import androidx.tracing.Trace;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.UiTextKt;
import com.xuannguyen.cmtoppo.core.CrossRegionDirection;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.lab.RemoteLabState;
import com.xuannguyen.cmtoppo.lab.RemoteLabUiKt$$ExternalSyntheticLambda60;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import com.xuannguyen.cmtoppo.ui.theme.ShapeKt;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.AbstractMap$$ExternalSyntheticLambda0;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.sync.MutexImpl;
import kotlinx.coroutines.sync.SemaphoreAndMutexImpl;
import org.conscrypt.FileClientSessionCache;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda222 implements Function3 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda222(byte b) {
        this.$r8$classId = b;
    }

    /* JADX WARN: Code duplicated, block: B:77:0x0323  */
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.$r8$classId;
        byte b2 = 3;
        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        boolean z = true;
        byte b3 = 2;
        byte b4 = 0;
        Unit unit = Unit.INSTANCE;
        Object obj4 = this.f$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) obj4;
                LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                lazyItemScopeImpl.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((ComposerImpl) composer).changed(lazyItemScopeImpl) ? (byte) 4 : (byte) 2;
                }
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (composerImpl.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
                    SpringSpec springSpecSpring$default = ArcSplineKt.spring$default(0.0f, 400.0f, null, 5);
                    Map map = VisibilityThresholdsKt.VisibilityThresholdMap;
                    SpringSpec springSpecSpring$default2 = ArcSplineKt.spring$default(0.0f, 400.0f, IntOffset.m614boximpl(4294967297L), 1);
                    SpringSpec springSpecSpring$default3 = ArcSplineKt.spring$default(0.0f, 400.0f, null, 5);
                    LazyLayoutAnimateItemElement lazyLayoutAnimateItemElement = new LazyLayoutAnimateItemElement();
                    lazyLayoutAnimateItemElement.fadeInSpec = springSpecSpring$default;
                    lazyLayoutAnimateItemElement.placementSpec = springSpecSpring$default2;
                    lazyLayoutAnimateItemElement.fadeOutSpec = springSpecSpring$default3;
                    VarHandle.storeStoreFence();
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                    int iHashCode = Long.hashCode(composerImpl.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl, lazyLayoutAnimateItemElement);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                        composerImpl.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl.useNode();
                    }
                    Updater.m259setimpl(composerImpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    Updater.m257initimpl(composerImpl, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
                    Updater.m258reconcileimpl(composerImpl, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                    Updater.m259setimpl(composerImpl, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
                    composableLambdaImpl.invoke((Object) composerImpl, (Object) 0);
                    composerImpl.end(true);
                } else {
                    composerImpl.skipToGroupEnd();
                }
                return unit;
            case 1:
                ((LongPressTextDragObserverKt$$ExternalSyntheticLambda0) obj4).invoke(Offset.m297boximpl(((PointerInputChange) obj2).position));
                return unit;
            case 2:
                TextStyle textStyle = (TextStyle) obj4;
                ((Integer) obj3).getClass();
                ComposerImpl composerImpl2 = (ComposerImpl) ((Composer) obj2);
                composerImpl2.startReplaceGroup(1582736677);
                Density density = (Density) composerImpl2.consume(CompositionLocalsKt.LocalDensity);
                FontFamily.Resolver resolver = (FontFamily.Resolver) composerImpl2.consume(CompositionLocalsKt.LocalFontFamilyResolver);
                LayoutDirection layoutDirection = (LayoutDirection) composerImpl2.consume(CompositionLocalsKt.LocalLayoutDirection);
                boolean zChanged = composerImpl2.changed(textStyle) | composerImpl2.changed(layoutDirection.ordinal());
                Object objRememberedValue = composerImpl2.rememberedValue();
                if (zChanged || objRememberedValue == neverEqualPolicy) {
                    objRememberedValue = BundleKt.resolveDefaults(textStyle, layoutDirection);
                    composerImpl2.updateRememberedValue(objRememberedValue);
                }
                TextStyle textStyle2 = (TextStyle) objRememberedValue;
                boolean zChanged2 = composerImpl2.changed(resolver) | composerImpl2.changed(textStyle2);
                Object objRememberedValue2 = composerImpl2.rememberedValue();
                if (zChanged2 || objRememberedValue2 == neverEqualPolicy) {
                    SpanStyle spanStyle = textStyle2.spanStyle;
                    FontFamily fontFamily = spanStyle.fontFamily;
                    FontWeight fontWeight = spanStyle.fontWeight;
                    if (fontWeight == null) {
                        fontWeight = FontWeight.Normal;
                    }
                    FontStyle fontStyle = spanStyle.fontStyle;
                    int i = fontStyle != null ? fontStyle.value : 0;
                    FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
                    objRememberedValue2 = ((FontFamilyResolverImpl) resolver).m564resolveDPcqOEQ(fontFamily, fontWeight, i, fontSynthesis != null ? fontSynthesis.value : 65535);
                    composerImpl2.updateRememberedValue(objRememberedValue2);
                }
                State state = (State) objRememberedValue2;
                Object objRememberedValue3 = composerImpl2.rememberedValue();
                Object obj5 = objRememberedValue3;
                if (objRememberedValue3 == neverEqualPolicy) {
                    Object value = state.getValue();
                    TextFieldSize textFieldSize = new TextFieldSize();
                    textFieldSize.layoutDirection = layoutDirection;
                    textFieldSize.density = density;
                    textFieldSize.fontFamilyResolver = resolver;
                    textFieldSize.resolvedStyle = textStyle;
                    textFieldSize.typeface = value;
                    textFieldSize.minSize = TextFieldDelegateKt.computeSizeForDefaultText(textStyle, density, resolver, TextFieldDelegateKt.EmptyTextReplacement, 1);
                    composerImpl2.updateRememberedValue(textFieldSize);
                    obj5 = textFieldSize;
                }
                TextFieldSize textFieldSize2 = (TextFieldSize) obj5;
                Object value2 = state.getValue();
                if (layoutDirection != textFieldSize2.layoutDirection || !Intrinsics.areEqual(density, textFieldSize2.density) || !Intrinsics.areEqual(resolver, textFieldSize2.fontFamilyResolver) || !Intrinsics.areEqual(textStyle2, textFieldSize2.resolvedStyle) || !Intrinsics.areEqual(value2, textFieldSize2.typeface)) {
                    textFieldSize2.layoutDirection = layoutDirection;
                    textFieldSize2.density = density;
                    textFieldSize2.fontFamilyResolver = resolver;
                    textFieldSize2.resolvedStyle = textStyle2;
                    textFieldSize2.typeface = value2;
                    textFieldSize2.minSize = TextFieldDelegateKt.computeSizeForDefaultText(textStyle2, density, resolver, TextFieldDelegateKt.EmptyTextReplacement, 1);
                }
                boolean zChangedInstance = composerImpl2.changedInstance(textFieldSize2);
                Object objRememberedValue4 = composerImpl2.rememberedValue();
                Object obj6 = objRememberedValue4;
                if (zChangedInstance || objRememberedValue4 == neverEqualPolicy) {
                    WorkflowUiKt$$ExternalSyntheticLambda222 workflowUiKt$$ExternalSyntheticLambda222 = new WorkflowUiKt$$ExternalSyntheticLambda222(b2);
                    workflowUiKt$$ExternalSyntheticLambda222.f$0 = textFieldSize2;
                    VarHandle.storeStoreFence();
                    composerImpl2.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda222);
                    obj6 = workflowUiKt$$ExternalSyntheticLambda222;
                }
                Modifier modifierLayout = RulerKt.layout(companion, (Function3) obj6);
                composerImpl2.end(false);
                return modifierLayout;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                Constraints constraints = (Constraints) obj3;
                long j = ((TextFieldSize) obj4).minSize;
                long j2 = constraints.value;
                int iM595getMinWidthimpl = Constraints.m595getMinWidthimpl(j2);
                long j3 = constraints.value;
                Placeable placeableMo431measureBRTryo0 = ((Measurable) obj2).mo431measureBRTryo0(Constraints.m586copyZbe2FdA$default(j2, UnsignedKt.coerceIn((int) (j >> 32), iM595getMinWidthimpl, Constraints.m593getMaxWidthimpl(j3)), 0, UnsignedKt.coerceIn((int) (4294967295L & j), Constraints.m594getMinHeightimpl(j3), Constraints.m592getMaxHeightimpl(j3)), 0, 10));
                int i2 = placeableMo431measureBRTryo0.width;
                int i3 = placeableMo431measureBRTryo0.height;
                FillNode$$ExternalSyntheticLambda0 fillNode$$ExternalSyntheticLambda0 = new FillNode$$ExternalSyntheticLambda0((byte) 6);
                fillNode$$ExternalSyntheticLambda0.f$0 = placeableMo431measureBRTryo0;
                VarHandle.storeStoreFence();
                return ((MeasureScope) obj).layout(i2, i3, EmptyMap.INSTANCE, fillNode$$ExternalSyntheticLambda0);
            case 4:
                CoreTextFieldSemanticsModifierNode coreTextFieldSemanticsModifierNode = (CoreTextFieldSemanticsModifierNode) obj4;
                int iIntValue2 = ((Integer) obj).intValue();
                int iIntValue3 = ((Integer) obj2).intValue();
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                if (!zBooleanValue) {
                    iIntValue2 = coreTextFieldSemanticsModifierNode.offsetMapping.transformedToOriginal(iIntValue2);
                }
                if (!zBooleanValue) {
                    iIntValue3 = coreTextFieldSemanticsModifierNode.offsetMapping.transformedToOriginal(iIntValue3);
                }
                if (coreTextFieldSemanticsModifierNode.enabled) {
                    long j4 = coreTextFieldSemanticsModifierNode.value.selection;
                    int i4 = TextRange.$r8$clinit;
                    if (iIntValue2 == ((int) (j4 >> 32)) && iIntValue3 == ((int) (4294967295L & j4))) {
                        z = false;
                    } else if (Math.min(iIntValue2, iIntValue3) < 0 || Math.max(iIntValue2, iIntValue3) > coreTextFieldSemanticsModifierNode.value.annotatedString.text.length()) {
                        TextFieldSelectionManager textFieldSelectionManager = coreTextFieldSemanticsModifierNode.manager;
                        textFieldSelectionManager.updateFloatingToolbar(false);
                        textFieldSelectionManager.setHandleState(HandleState.None);
                        z = false;
                    } else {
                        if (zBooleanValue || iIntValue2 == iIntValue3) {
                            TextFieldSelectionManager textFieldSelectionManager2 = coreTextFieldSemanticsModifierNode.manager;
                            textFieldSelectionManager2.updateFloatingToolbar(false);
                            textFieldSelectionManager2.setHandleState(HandleState.None);
                        } else {
                            coreTextFieldSemanticsModifierNode.manager.enterSelectionMode$foundation(true);
                        }
                        coreTextFieldSemanticsModifierNode.state.onValueChange.invoke(new TextFieldValue(coreTextFieldSemanticsModifierNode.value.annotatedString, Trace.TextRange(iIntValue2, iIntValue3), (TextRange) null));
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 5:
                SelectionManager selectionManager = (SelectionManager) obj4;
                Modifier modifier = (Modifier) obj;
                ((Integer) obj3).getClass();
                ComposerImpl composerImpl3 = (ComposerImpl) ((Composer) obj2);
                composerImpl3.startReplaceGroup(-1914520728);
                Density density2 = (Density) composerImpl3.consume(CompositionLocalsKt.LocalDensity);
                Object objRememberedValue5 = composerImpl3.rememberedValue();
                if (objRememberedValue5 == neverEqualPolicy) {
                    objRememberedValue5 = Updater.mutableStateOf$default(IntSize.m620boximpl(0L));
                    composerImpl3.updateRememberedValue(objRememberedValue5);
                }
                MutableState mutableState = (MutableState) objRememberedValue5;
                boolean zChangedInstance2 = composerImpl3.changedInstance(selectionManager);
                Object objRememberedValue6 = composerImpl3.rememberedValue();
                Object obj7 = objRememberedValue6;
                if (zChangedInstance2 || objRememberedValue6 == neverEqualPolicy) {
                    Recomposer$$ExternalSyntheticLambda6 recomposer$$ExternalSyntheticLambda6 = new Recomposer$$ExternalSyntheticLambda6((byte) 12);
                    recomposer$$ExternalSyntheticLambda6.f$0 = selectionManager;
                    recomposer$$ExternalSyntheticLambda6.f$1 = mutableState;
                    VarHandle.storeStoreFence();
                    composerImpl3.updateRememberedValue(recomposer$$ExternalSyntheticLambda6);
                    obj7 = recomposer$$ExternalSyntheticLambda6;
                }
                Function0 function0 = (Function0) obj7;
                boolean zChanged3 = composerImpl3.changed(density2);
                Object objRememberedValue7 = composerImpl3.rememberedValue();
                Object obj8 = objRememberedValue7;
                if (zChanged3 || objRememberedValue7 == neverEqualPolicy) {
                    SelectionManager_androidKt$$ExternalSyntheticLambda4 selectionManager_androidKt$$ExternalSyntheticLambda4 = new SelectionManager_androidKt$$ExternalSyntheticLambda4(b4);
                    selectionManager_androidKt$$ExternalSyntheticLambda4.f$0 = density2;
                    selectionManager_androidKt$$ExternalSyntheticLambda4.f$1 = mutableState;
                    VarHandle.storeStoreFence();
                    composerImpl3.updateRememberedValue(selectionManager_androidKt$$ExternalSyntheticLambda4);
                    obj8 = selectionManager_androidKt$$ExternalSyntheticLambda4;
                }
                AnimationVector2D animationVector2D = SelectionMagnifierKt.UnspecifiedAnimationVector2D;
                WorkflowUiKt$$ExternalSyntheticLambda158 workflowUiKt$$ExternalSyntheticLambda158 = new WorkflowUiKt$$ExternalSyntheticLambda158(b2);
                workflowUiKt$$ExternalSyntheticLambda158.f$0 = function0;
                workflowUiKt$$ExternalSyntheticLambda158.f$1 = (Function1) obj8;
                VarHandle.storeStoreFence();
                Modifier modifierComposed$default = AbsoluteAlignment.composed$default(modifier, workflowUiKt$$ExternalSyntheticLambda158);
                composerImpl3.end(false);
                return modifierComposed$default;
            case 6:
                TextFieldSelectionManager textFieldSelectionManager3 = (TextFieldSelectionManager) obj4;
                Modifier modifier2 = (Modifier) obj;
                ((Integer) obj3).getClass();
                ComposerImpl composerImpl4 = (ComposerImpl) ((Composer) obj2);
                composerImpl4.startReplaceGroup(1980580247);
                Density density3 = (Density) composerImpl4.consume(CompositionLocalsKt.LocalDensity);
                Object objRememberedValue8 = composerImpl4.rememberedValue();
                if (objRememberedValue8 == neverEqualPolicy) {
                    objRememberedValue8 = Updater.mutableStateOf$default(IntSize.m620boximpl(0L));
                    composerImpl4.updateRememberedValue(objRememberedValue8);
                }
                MutableState mutableState2 = (MutableState) objRememberedValue8;
                boolean zChangedInstance3 = composerImpl4.changedInstance(textFieldSelectionManager3);
                Object objRememberedValue9 = composerImpl4.rememberedValue();
                Object obj9 = objRememberedValue9;
                if (zChangedInstance3 || objRememberedValue9 == neverEqualPolicy) {
                    Recomposer$$ExternalSyntheticLambda6 recomposer$$ExternalSyntheticLambda7 = new Recomposer$$ExternalSyntheticLambda6((byte) 13);
                    recomposer$$ExternalSyntheticLambda7.f$0 = textFieldSelectionManager3;
                    recomposer$$ExternalSyntheticLambda7.f$1 = mutableState2;
                    VarHandle.storeStoreFence();
                    composerImpl4.updateRememberedValue(recomposer$$ExternalSyntheticLambda7);
                    obj9 = recomposer$$ExternalSyntheticLambda7;
                }
                Function0 function1 = (Function0) obj9;
                boolean zChanged4 = composerImpl4.changed(density3);
                Object objRememberedValue10 = composerImpl4.rememberedValue();
                Object obj10 = objRememberedValue10;
                if (zChanged4 || objRememberedValue10 == neverEqualPolicy) {
                    SelectionManager_androidKt$$ExternalSyntheticLambda4 selectionManager_androidKt$$ExternalSyntheticLambda5 = new SelectionManager_androidKt$$ExternalSyntheticLambda4(b3);
                    selectionManager_androidKt$$ExternalSyntheticLambda5.f$0 = density3;
                    selectionManager_androidKt$$ExternalSyntheticLambda5.f$1 = mutableState2;
                    VarHandle.storeStoreFence();
                    composerImpl4.updateRememberedValue(selectionManager_androidKt$$ExternalSyntheticLambda5);
                    obj10 = selectionManager_androidKt$$ExternalSyntheticLambda5;
                }
                AnimationVector2D animationVector2D2 = SelectionMagnifierKt.UnspecifiedAnimationVector2D;
                WorkflowUiKt$$ExternalSyntheticLambda158 workflowUiKt$$ExternalSyntheticLambda159 = new WorkflowUiKt$$ExternalSyntheticLambda158(b2);
                workflowUiKt$$ExternalSyntheticLambda159.f$0 = function1;
                workflowUiKt$$ExternalSyntheticLambda159.f$1 = (Function1) obj10;
                VarHandle.storeStoreFence();
                Modifier modifierComposed$default2 = AbsoluteAlignment.composed$default(modifier2, workflowUiKt$$ExternalSyntheticLambda159);
                composerImpl4.end(false);
                return modifierComposed$default2;
            case 7:
                String str = (String) obj;
                Long l = (Long) obj2;
                l.getClass();
                Long l2 = (Long) obj3;
                l2.getClass();
                str.getClass();
                ((Function4) obj4).invoke("extracting", l, l2, UiTextKt.text(R.string.download_extract_image, str));
                return unit;
            case 8:
                Composer composer2 = (Composer) obj2;
                ((Integer) obj3).getClass();
                ((AnimatedVisibilityScope) obj).getClass();
                long j5 = ColorKt.Ink;
                RoundedCornerShape roundedCornerShape = ShapeKt.ControlShape;
                Modifier modifierM127heightInVpY3zN4 = SizeKt.m127heightInVpY3zN4(OffsetKt.m122paddingqDBjuR0$default(SizeKt.fillMaxWidth(companion, 1.0f), 0.0f, 8.0f, 0.0f, 0.0f, 13), 64.0f, 160.0f);
                RemoteLabUiKt$$ExternalSyntheticLambda60 remoteLabUiKt$$ExternalSyntheticLambda60 = new RemoteLabUiKt$$ExternalSyntheticLambda60(b3);
                remoteLabUiKt$$ExternalSyntheticLambda60.f$0 = (RemoteLabState) obj4;
                VarHandle.storeStoreFence();
                SurfaceKt.m242SurfaceT9BRK9s(modifierM127heightInVpY3zN4, roundedCornerShape, j5, 0L, 0.0f, null, Thread_jvmKt.rememberComposableLambda(1262134677, remoteLabUiKt$$ExternalSyntheticLambda60, composer2), composer2, 12583302, 120);
                return unit;
            case 9:
                Composer composer3 = (Composer) obj2;
                ((Integer) obj3).getClass();
                ((AnimatedVisibilityScope) obj).getClass();
                Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth(companion, 1.0f), "ue_keep_cross_region_box");
                RoundedCornerShape roundedCornerShape2 = ShapeKt.ControlShape;
                long j6 = ColorKt.CanvasSurface;
                BorderStroke borderStrokeM36BorderStrokecXLIe8U = ImageKt.m36BorderStrokecXLIe8U(1.0f, ColorKt.Separator);
                UeWorkflowUiKt$$ExternalSyntheticLambda104 ueWorkflowUiKt$$ExternalSyntheticLambda104 = new UeWorkflowUiKt$$ExternalSyntheticLambda104(b3);
                ueWorkflowUiKt$$ExternalSyntheticLambda104.f$0 = (CrossRegionDirection) obj4;
                VarHandle.storeStoreFence();
                SurfaceKt.m242SurfaceT9BRK9s(modifierTestTag, roundedCornerShape2, j6, 0L, 0.0f, borderStrokeM36BorderStrokecXLIe8U, Thread_jvmKt.rememberComposableLambda(-1965221893, ueWorkflowUiKt$$ExternalSyntheticLambda104, composer3), composer3, 14156166, 56);
                return unit;
            case 10:
                FlashStepSlice flashStepSlice = (FlashStepSlice) obj4;
                Composer composer4 = (Composer) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl5 = (ComposerImpl) composer4;
                if (composerImpl5.shouldExecute((iIntValue4 & 17) != 16, iIntValue4 & 1)) {
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(flashStepSlice.profileDevicePolicy ? R.string.x10_policy_help : R.string.capacity_prepare_help, composerImpl5), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, composerImpl5, 0, 0, 262142);
                    WorkflowUiKt.Progress(flashStepSlice.progress, DpKt.stringResource(R.string.flash_total_progress, composerImpl5), flashStepSlice.rootBusy || (flashStepSlice.running && flashStepSlice.phaseProgress == null), 0, "capacity_progress", composerImpl5, 24576, 8);
                    if (StringsKt.isBlank(flashStepSlice.status)) {
                        composerImpl5.startReplaceGroup(489574720);
                    } else {
                        composerImpl5.startReplaceGroup(1269174580);
                        TextKt.m246TextNvy7gAk(flashStepSlice.status, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, composerImpl5, 0, 0, 262142);
                    }
                    composerImpl5.end(false);
                } else {
                    composerImpl5.skipToGroupEnd();
                }
                return unit;
            case 11:
                ((AbstractMap$$ExternalSyntheticLambda0) obj4).invoke((Throwable) obj);
                return unit;
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                MutexImpl mutexImpl = (MutexImpl) obj4;
                MutexImpl.owner$volatile$FU.set(mutexImpl, null);
                mutexImpl.unlock(null);
                return unit;
            default:
                ((SemaphoreAndMutexImpl) obj4).release();
                return unit;
        }
    }
}
