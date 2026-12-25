package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollableKt;
import androidx.compose.foundation.gestures.ScrollableState;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowRowScopeInstance;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1;
import androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1$$ExternalSyntheticLambda0;
import androidx.compose.foundation.text.TextFieldScrollerPosition;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TextKt$$ExternalSyntheticLambda5;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt__DerivedStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.internal.Thread_jvmKt;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.DpKt;
import androidx.compose.ui.unit.LayoutDirection;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.MainViewModel$$ExternalSyntheticLambda31;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import com.xuannguyen.cmtoppo.ui.theme.ShapeKt;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda308 implements Function3 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ boolean f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda308(byte b) {
        this.$r8$classId = b;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d2  */
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean z;
        long j;
        int i;
        byte b = this.$r8$classId;
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                boolean z2 = this.f$0;
                FlashStepSlice flashStepSlice = (FlashStepSlice) this.f$1;
                Function1 function1 = (Function1) this.f$2;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (composerImpl.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                    KitKt.m684SwitchRowcd68TDI(DpKt.stringResource(R.string.backup_confirm, composerImpl), z2, !flashStepSlice.running, TestTagKt.testTag(companion, "backup_confirm"), null, 0L, function1, composerImpl, 3072, 48);
                } else {
                    composerImpl.skipToGroupEnd();
                }
                return unit;
            case 1:
                TextFieldScrollerPosition textFieldScrollerPosition = (TextFieldScrollerPosition) this.f$1;
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = textFieldScrollerPosition.orientation$delegate;
                boolean z3 = this.f$0;
                MutableInteractionSourceImpl mutableInteractionSourceImpl = (MutableInteractionSourceImpl) this.f$2;
                ((Integer) obj3).getClass();
                ComposerImpl composerImpl2 = (ComposerImpl) ((Composer) obj2);
                composerImpl2.startReplaceGroup(-2137546592);
                boolean z4 = ((Orientation) parcelableSnapshotMutableState.getValue()) == Orientation.Vertical || !(composerImpl2.consume(CompositionLocalsKt.LocalLayoutDirection) == LayoutDirection.Rtl);
                boolean zChanged = composerImpl2.changed(textFieldScrollerPosition);
                Object objRememberedValue = composerImpl2.rememberedValue();
                NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                Object obj4 = objRememberedValue;
                if (zChanged || objRememberedValue == neverEqualPolicy) {
                    TextKt$$ExternalSyntheticLambda5 textKt$$ExternalSyntheticLambda5 = new TextKt$$ExternalSyntheticLambda5((byte) 13);
                    textKt$$ExternalSyntheticLambda5.f$0 = textFieldScrollerPosition;
                    VarHandle.storeStoreFence();
                    composerImpl2.updateRememberedValue(textKt$$ExternalSyntheticLambda5);
                    obj4 = textKt$$ExternalSyntheticLambda5;
                }
                MutableState mutableStateRememberUpdatedState = Updater.rememberUpdatedState((Function1) obj4, composerImpl2);
                Object objRememberedValue2 = composerImpl2.rememberedValue();
                if (objRememberedValue2 == neverEqualPolicy) {
                    WorkflowUiKt$$ExternalSyntheticLambda94 workflowUiKt$$ExternalSyntheticLambda94 = new WorkflowUiKt$$ExternalSyntheticLambda94((byte) 1);
                    workflowUiKt$$ExternalSyntheticLambda94.f$0 = mutableStateRememberUpdatedState;
                    VarHandle.storeStoreFence();
                    objRememberedValue2 = MathKt.ScrollableState(workflowUiKt$$ExternalSyntheticLambda94);
                    composerImpl2.updateRememberedValue(objRememberedValue2);
                }
                ScrollableState scrollableState = (ScrollableState) objRememberedValue2;
                boolean zChanged2 = composerImpl2.changed(scrollableState) | composerImpl2.changed(textFieldScrollerPosition);
                Object objRememberedValue3 = composerImpl2.rememberedValue();
                Object obj5 = objRememberedValue3;
                if (zChanged2 || objRememberedValue3 == neverEqualPolicy) {
                    TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1 textFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1 = new TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1();
                    textFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1.$$delegate_0 = scrollableState;
                    TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1$$ExternalSyntheticLambda0 textFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1$$ExternalSyntheticLambda0 = new TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1$$ExternalSyntheticLambda0((byte) 0);
                    textFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1$$ExternalSyntheticLambda0.f$0 = textFieldScrollerPosition;
                    VarHandle.storeStoreFence();
                    textFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1.canScrollForward$delegate = SnapshotStateKt__DerivedStateKt.derivedStateOf(textFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1$$ExternalSyntheticLambda0);
                    TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1$$ExternalSyntheticLambda0 textFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1$$ExternalSyntheticLambda1 = new TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1$$ExternalSyntheticLambda0((byte) 1);
                    textFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1$$ExternalSyntheticLambda1.f$0 = textFieldScrollerPosition;
                    VarHandle.storeStoreFence();
                    textFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1.canScrollBackward$delegate = SnapshotStateKt__DerivedStateKt.derivedStateOf(textFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1$$ExternalSyntheticLambda1);
                    VarHandle.storeStoreFence();
                    composerImpl2.updateRememberedValue(textFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1);
                    obj5 = textFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1;
                }
                Modifier modifierScrollable$default = ScrollableKt.scrollable$default((TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1) obj5, (Orientation) parcelableSnapshotMutableState.getValue(), z3 && textFieldScrollerPosition.maximum$delegate.getFloatValue() != 0.0f, z4, mutableInteractionSourceImpl);
                composerImpl2.end(false);
                return modifierScrollable$default;
            case 2:
                boolean z5 = this.f$0;
                WorkflowState workflowState = (WorkflowState) this.f$1;
                String str = (String) this.f$2;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((FlowRowScopeInstance) obj).getClass();
                ComposerImpl composerImpl3 = (ComposerImpl) composer2;
                if (composerImpl3.shouldExecute((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                    Modifier modifierM122paddingqDBjuR0$default = OffsetKt.m122paddingqDBjuR0$default(Modifier.Companion.$$INSTANCE, 0.0f, 0.0f, 8.0f, 0.0f, 11);
                    RoundedCornerShape roundedCornerShape = ShapeKt.TagShape;
                    long j2 = ColorKt.Canvas;
                    MainViewModel$$ExternalSyntheticLambda31 mainViewModel$$ExternalSyntheticLambda31 = new MainViewModel$$ExternalSyntheticLambda31((byte) 8);
                    mainViewModel$$ExternalSyntheticLambda31.f$0 = str;
                    VarHandle.storeStoreFence();
                    SurfaceKt.m242SurfaceT9BRK9s(modifierM122paddingqDBjuR0$default, roundedCornerShape, j2, 0L, 0.0f, null, Thread_jvmKt.rememberComposableLambda(-1746587404, mainViewModel$$ExternalSyntheticLambda31, composerImpl3), composerImpl3, 12583302, 120);
                    if (z5) {
                        composerImpl3.startReplaceGroup(-750587121);
                        SurfaceKt.m242SurfaceT9BRK9s(null, RoundedCornerShapeKt.CircleShape, ColorKt.WarningContainer, 0L, 0.0f, null, KitKt.lambda$274142329, composerImpl3, 12583296, 121);
                        composerImpl3.end(false);
                    } else {
                        composerImpl3.startReplaceGroup(-749937020);
                        long j3 = workflowState.flashElapsed;
                        if (j3 < 0) {
                            j3 = 0;
                        }
                        String str2 = String.format(Locale.US, "%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j3 / 60), Long.valueOf(j3 % 60)}, 2));
                        RoundedCornerShape roundedCornerShape2 = RoundedCornerShapeKt.CircleShape;
                        long j4 = ColorKt.BrandContainer;
                        MainViewModel$$ExternalSyntheticLambda31 mainViewModel$$ExternalSyntheticLambda32 = new MainViewModel$$ExternalSyntheticLambda31((byte) 9);
                        mainViewModel$$ExternalSyntheticLambda32.f$0 = str2;
                        VarHandle.storeStoreFence();
                        SurfaceKt.m242SurfaceT9BRK9s(null, roundedCornerShape2, j4, 0L, 0.0f, null, Thread_jvmKt.rememberComposableLambda(-1245489968, mainViewModel$$ExternalSyntheticLambda32, composerImpl3), composerImpl3, 12583296, 121);
                        composerImpl3.end(false);
                    }
                } else {
                    composerImpl3.skipToGroupEnd();
                }
                return unit;
            default:
                String str3 = (String) this.f$1;
                boolean z6 = this.f$0;
                MutableState mutableState = (MutableState) this.f$2;
                Composer composer3 = (Composer) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((Function2) obj).getClass();
                ComposerImpl composerImpl4 = (ComposerImpl) composer3;
                if (composerImpl4.shouldExecute((iIntValue3 & 17) != 16, iIntValue3 & 1)) {
                    float f = 1.0f;
                    Modifier modifierM120paddingVpY3zN4$default = OffsetKt.m120paddingVpY3zN4$default(SizeKt.fillMaxWidth(companion, 1.0f), 0.0f, 2.0f, 1);
                    int i2 = 6;
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(8.0f), Alignment.Companion.Top, composerImpl4, 6);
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
                    Updater.m259setimpl(composerImpl4, rowMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    Updater.m259setimpl(composerImpl4, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    Updater.m257initimpl(composerImpl4, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
                    Updater.m258reconcileimpl(composerImpl4, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                    Updater.m259setimpl(composerImpl4, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
                    composerImpl4.startReplaceGroup(1144033917);
                    int i3 = 0;
                    while (i3 < i2) {
                        Character orNull = StringsKt.getOrNull(str3, i3);
                        if (!z6) {
                            z = false;
                        } else if (((Boolean) mutableState.getValue()).booleanValue()) {
                            int length = str3.length();
                            if (length > 5) {
                                length = 5;
                            }
                            if (i3 != length) {
                                if (((Boolean) mutableState.getValue()).booleanValue()) {
                                }
                                z = false;
                            }
                            z = true;
                        } else if (((Boolean) mutableState.getValue()).booleanValue() && str3.length() == 0 && i3 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            j = ColorKt.Brand;
                        } else {
                            j = orNull != null ? ColorKt.Outline : ColorKt.Separator;
                        }
                        long j5 = j;
                        long j6 = (z || orNull != null) ? ColorKt.CanvasSurface : ColorKt.Canvas;
                        Modifier modifierM126height3ABfNKs = SizeKt.m126height3ABfNKs(new LayoutWeightElement(f, true), 50.0f);
                        RoundedCornerShape roundedCornerShape3 = ShapeKt.ControlShape;
                        Modifier modifierM38backgroundbw27NRU = ImageKt.m38backgroundbw27NRU(modifierM126height3ABfNKs, j6, roundedCornerShape3);
                        BorderStroke borderStrokeM36BorderStrokecXLIe8U = ImageKt.m36BorderStrokecXLIe8U(z ? 1.5f : f, j5);
                        Modifier modifierM40borderziNgDLE = ImageKt.m40borderziNgDLE(modifierM38backgroundbw27NRU, borderStrokeM36BorderStrokecXLIe8U.width, borderStrokeM36BorderStrokecXLIe8U.brush, roundedCornerShape3);
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                        int iHashCode2 = Long.hashCode(composerImpl4.compositeKeyHashCode);
                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl4.currentCompositionLocalScope();
                        Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl4, modifierM40borderziNgDLE);
                        ComposeUiNode.Companion.getClass();
                        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$2 = ComposeUiNode.Companion.Constructor;
                        composerImpl4.startReusableNode();
                        if (composerImpl4.inserting) {
                            composerImpl4.createNode(layoutNode$Companion$Constructor$2);
                        } else {
                            composerImpl4.useNode();
                        }
                        Updater.m259setimpl(composerImpl4, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                        Updater.m259setimpl(composerImpl4, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                        Updater.m257initimpl(composerImpl4, Integer.valueOf(iHashCode2), ComposeUiNode.Companion.SetCompositeKeyHash);
                        Updater.m258reconcileimpl(composerImpl4, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                        Updater.m259setimpl(composerImpl4, modifierMaterializeModifier2, ComposeUiNode.Companion.SetModifier);
                        if (orNull != null) {
                            composerImpl4.startReplaceGroup(-280995189);
                            i = 6;
                            TextKt.m246TextNvy7gAk(orNull.toString(), null, z6 ? ColorKt.Ink : ColorKt.Muted, 0L, FontWeight.SemiBold, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl4.consume(TypographyKt.LocalTypography)).titleLarge.merge(WorkflowUiKt.Tabular), composerImpl4, 1572864, 0, 131002);
                            composerImpl4.end(false);
                        } else {
                            i = 6;
                            if (((Boolean) mutableState.getValue()).booleanValue() && i3 == str3.length()) {
                                composerImpl4.startReplaceGroup(-9052633);
                                BoxKt.Box(ImageKt.m38backgroundbw27NRU(SizeKt.m126height3ABfNKs(SizeKt.m136width3ABfNKs(companion, 2.0f), 22.0f), ColorKt.Brand, RoundedCornerShapeKt.CircleShape), composerImpl4, 0);
                            } else {
                                composerImpl4.startReplaceGroup(-604919521);
                            }
                            composerImpl4.end(false);
                        }
                        composerImpl4.end(true);
                        i3++;
                        i2 = i;
                        f = 1.0f;
                    }
                    composerImpl4.end(false);
                    composerImpl4.end(true);
                } else {
                    composerImpl4.skipToGroupEnd();
                }
                return unit;
        }
    }
}
