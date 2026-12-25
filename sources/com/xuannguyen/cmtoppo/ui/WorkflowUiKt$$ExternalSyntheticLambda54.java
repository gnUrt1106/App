package com.xuannguyen.cmtoppo.ui;

import android.content.Context;
import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.contextmenu.ContextMenuColors;
import androidx.compose.foundation.contextmenu.ContextMenuPopupPositionProviderKt;
import androidx.compose.foundation.contextmenu.ContextMenuScope;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowRowScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.input.internal.CursorAnimationState;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CheckboxKt$$ExternalSyntheticLambda0;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.ThumbNode;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.ComposerKt$$ExternalSyntheticLambda1;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.internal.Thread_jvmKt;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayout$1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.LazyWindowInfo;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.platform.WindowInfo;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.UiText;
import com.xuannguyen.cmtoppo.UiTextKt;
import com.xuannguyen.cmtoppo.core.HistoricalSessionPolicy;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.WorkerObservation;
import com.xuannguyen.cmtoppo.lab.RemoteLabUiKt;
import com.xuannguyen.cmtoppo.service.ServiceReceipt;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import com.xuannguyen.cmtoppo.ui.theme.ShapeKt;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda54 implements Function3 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ Object f$3;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda54(WorkflowState workflowState, String str, Function1 function1, MutableState mutableState) {
        this.$r8$classId = (byte) 0;
        this.f$0 = workflowState;
        this.f$1 = str;
        this.f$2 = function1;
        this.f$3 = mutableState;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x03db  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:30:0x012f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0141  */
    /* JADX WARN: Code duplicated, block: B:40:0x0153  */
    /* JADX WARN: Code duplicated, block: B:42:0x0191  */
    /* JADX WARN: Code duplicated, block: B:58:0x01e7  */
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean z;
        boolean z2;
        Modifier modifier;
        Object obj4;
        boolean z3;
        boolean z4;
        String strFileSize;
        String strStringResource;
        boolean z5;
        boolean z6;
        boolean z7;
        Object obj5;
        int i;
        boolean z8;
        int i2;
        int i3;
        String strM;
        String str;
        byte b = this.$r8$classId;
        byte b2 = 5;
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                WorkflowState workflowState = (WorkflowState) this.f$0;
                String str2 = (String) this.f$1;
                Function1 function1 = (Function1) this.f$2;
                MutableState mutableState = (MutableState) this.f$3;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (composerImpl.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                    boolean z9 = workflowState.languageChangeAllowed && !workflowState.getRunning();
                    Modifier modifierTestTag = TestTagKt.testTag(OffsetKt.m122paddingqDBjuR0$default(OffsetKt.m120paddingVpY3zN4$default(ImageKt.scroll$default(SizeKt.fillMaxWidth(companion, 1.0f), ImageKt.rememberScrollState(composerImpl), true), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 24.0f, 7), "language_sheet");
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(12.0f), Alignment.Companion.Start, composerImpl, 6);
                    int iHashCode = Long.hashCode(composerImpl.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl, modifierTestTag);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                        composerImpl.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl.useNode();
                    }
                    Updater.m259setimpl(composerImpl, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    Updater.m257initimpl(composerImpl, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
                    Updater.m258reconcileimpl(composerImpl, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                    Updater.m259setimpl(composerImpl, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
                    String strStringResource2 = DpKt.stringResource(R.string.language, composerImpl);
                    Object objRememberedValue = composerImpl.rememberedValue();
                    if (objRememberedValue == neverEqualPolicy) {
                        objRememberedValue = new WorkflowUiKt$$ExternalSyntheticLambda83(b2);
                        composerImpl.updateRememberedValue(objRememberedValue);
                    }
                    Modifier modifierSemantics = SemanticsModifierKt.semantics(companion, false, (Function1) objRememberedValue);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
                    TextKt.m246TextNvy7gAk(strStringResource2, modifierSemantics, ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).titleLarge, composerImpl, 384, 0, 131064);
                    WorkflowUiKt$$ExternalSyntheticLambda124 workflowUiKt$$ExternalSyntheticLambda124 = new WorkflowUiKt$$ExternalSyntheticLambda124((byte) 0);
                    workflowUiKt$$ExternalSyntheticLambda124.f$0 = z9;
                    workflowUiKt$$ExternalSyntheticLambda124.f$1 = str2;
                    workflowUiKt$$ExternalSyntheticLambda124.f$2 = function1;
                    workflowUiKt$$ExternalSyntheticLambda124.f$3 = mutableState;
                    VarHandle.storeStoreFence();
                    KitKt.MenuGroup("", Thread_jvmKt.rememberComposableLambda(-1948044551, workflowUiKt$$ExternalSyntheticLambda124, composerImpl), composerImpl, 54);
                    if (z9) {
                        z = false;
                        composerImpl.startReplaceGroup(-1818549107);
                    } else {
                        composerImpl.startReplaceGroup(-1724658911);
                        TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.language_busy, composerImpl), OffsetKt.m120paddingVpY3zN4$default(companion, 4.0f, 0.0f, 2), ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).bodySmall, composerImpl, 432, 0, 131064);
                        z = false;
                    }
                    composerImpl.end(z);
                    composerImpl.end(true);
                } else {
                    composerImpl.skipToGroupEnd();
                }
                return unit;
            case 1:
                Function2 function2 = (Function2) this.f$0;
                ContextMenuScope contextMenuScope = (ContextMenuScope) this.f$1;
                Function3 function3 = (Function3) this.f$2;
                Function0 function0 = (Function0) this.f$3;
                ContextMenuColors contextMenuColors = (ContextMenuColors) obj;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((ComposerImpl) composer2).changed(contextMenuColors) ? 4 : 2;
                }
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (composerImpl2.shouldExecute((iIntValue2 & 19) != 18, iIntValue2 & 1)) {
                    String str3 = (String) function2.invoke(composerImpl2, 0);
                    if (StringsKt.isBlank(str3)) {
                        InlineClassHelperKt.throwIllegalStateException("Label must not be blank");
                    }
                    contextMenuScope.getClass();
                    ContextMenuPopupPositionProviderKt.f3lambda$1571120048.invoke(str3, Boolean.TRUE, contextMenuColors, function3, function0, composerImpl2, Integer.valueOf((iIntValue2 << 9) & 7168));
                } else {
                    composerImpl2.skipToGroupEnd();
                }
                return unit;
            case 2:
                SolidColor solidColor = (SolidColor) this.f$0;
                LegacyTextFieldState legacyTextFieldState = (LegacyTextFieldState) this.f$1;
                TextFieldValue textFieldValue = (TextFieldValue) this.f$2;
                long j = textFieldValue.selection;
                OffsetMapping offsetMapping = (OffsetMapping) this.f$3;
                Modifier modifier2 = (Modifier) obj;
                ((Integer) obj3).getClass();
                ComposerImpl composerImpl3 = (ComposerImpl) ((Composer) obj2);
                composerImpl3.startReplaceGroup(-84507373);
                boolean zBooleanValue = ((Boolean) composerImpl3.consume(CompositionLocalsKt.LocalCursorBlinkEnabled)).booleanValue();
                boolean zChanged = composerImpl3.changed(zBooleanValue);
                Object objRememberedValue2 = composerImpl3.rememberedValue();
                Object obj6 = objRememberedValue2;
                if (zChanged || objRememberedValue2 == neverEqualPolicy) {
                    CursorAnimationState cursorAnimationState = new CursorAnimationState();
                    cursorAnimationState.animate = zBooleanValue;
                    cursorAnimationState.animationJob = new AtomicReference(null);
                    cursorAnimationState.cursorAlpha$delegate = new ParcelableSnapshotMutableFloatState(0.0f);
                    VarHandle.storeStoreFence();
                    composerImpl3.updateRememberedValue(cursorAnimationState);
                    obj6 = cursorAnimationState;
                }
                CursorAnimationState cursorAnimationState2 = (CursorAnimationState) obj6;
                boolean z10 = solidColor.value != 16;
                if (((Boolean) ((LazyWindowInfo) ((WindowInfo) composerImpl3.consume(CompositionLocalsKt.LocalWindowInfo))).isWindowFocused$delegate.getValue()).booleanValue() && legacyTextFieldState.getHasFocus() && TextRange.m554getCollapsedimpl(j) && z10) {
                    composerImpl3.startReplaceGroup(-707487962);
                    AnnotatedString annotatedString = textFieldValue.annotatedString;
                    TextRange textRangeM551boximpl = TextRange.m551boximpl(j);
                    boolean zChangedInstance = composerImpl3.changedInstance(cursorAnimationState2);
                    Object objRememberedValue3 = composerImpl3.rememberedValue();
                    if (zChangedInstance || objRememberedValue3 == neverEqualPolicy) {
                        obj4 = objRememberedValue3;
                        ThumbNode.AnonymousClass1 anonymousClass1 = new ThumbNode.AnonymousClass1(cursorAnimationState2, null, (byte) 6);
                        composerImpl3.updateRememberedValue(anonymousClass1);
                        obj4 = anonymousClass1;
                    }
                    Updater.LaunchedEffect(annotatedString, textRangeM551boximpl, (Function2) obj4, composerImpl3);
                    boolean zChangedInstance2 = composerImpl3.changedInstance(cursorAnimationState2) | composerImpl3.changedInstance(offsetMapping) | composerImpl3.changed(textFieldValue) | composerImpl3.changedInstance(legacyTextFieldState) | composerImpl3.changed(solidColor);
                    Object objRememberedValue4 = composerImpl3.rememberedValue();
                    Object obj7 = objRememberedValue4;
                    if (zChangedInstance2 || objRememberedValue4 == neverEqualPolicy) {
                        WorkflowUiKt$$ExternalSyntheticLambda98 workflowUiKt$$ExternalSyntheticLambda98 = new WorkflowUiKt$$ExternalSyntheticLambda98((byte) 2);
                        workflowUiKt$$ExternalSyntheticLambda98.f$0 = cursorAnimationState2;
                        workflowUiKt$$ExternalSyntheticLambda98.f$1 = offsetMapping;
                        workflowUiKt$$ExternalSyntheticLambda98.f$2 = textFieldValue;
                        workflowUiKt$$ExternalSyntheticLambda98.f$3 = legacyTextFieldState;
                        workflowUiKt$$ExternalSyntheticLambda98.f$4 = solidColor;
                        VarHandle.storeStoreFence();
                        composerImpl3.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda98);
                        obj7 = workflowUiKt$$ExternalSyntheticLambda98;
                    }
                    Modifier modifierDrawWithContent = ClipKt.drawWithContent(modifier2, (Function1) obj7);
                    z2 = false;
                    composerImpl3.end(false);
                    modifier = modifierDrawWithContent;
                } else {
                    z2 = false;
                    composerImpl3.startReplaceGroup(-705473241);
                    composerImpl3.end(false);
                    modifier = companion;
                }
                composerImpl3.end(z2);
                return modifier;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                String str4 = (String) this.f$1;
                Function1 function4 = (Function1) this.f$2;
                Integer num = (Integer) this.f$0;
                Function0 function5 = (Function0) this.f$3;
                Composer composer3 = (Composer) obj2;
                ((Integer) obj3).getClass();
                ((AnimatedVisibilityScope) obj).getClass();
                Modifier modifierM122paddingqDBjuR0$default = OffsetKt.m122paddingqDBjuR0$default(SizeKt.fillMaxWidth(companion, 1.0f), 0.0f, 10.0f, 0.0f, 0.0f, 13);
                ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(8.0f), Alignment.Companion.Start, composer3, 6);
                ComposerImpl composerImpl4 = (ComposerImpl) composer3;
                int iHashCode2 = Long.hashCode(composerImpl4.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl4.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composer3, modifierM122paddingqDBjuR0$default);
                ComposeUiNode.Companion.getClass();
                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$2 = ComposeUiNode.Companion.Constructor;
                ComposerImpl composerImpl5 = (ComposerImpl) composer3;
                composerImpl5.startReusableNode();
                if (composerImpl5.inserting) {
                    composerImpl5.createNode(layoutNode$Companion$Constructor$2);
                } else {
                    composerImpl5.useNode();
                }
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
                Updater.m259setimpl(composer3, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$2 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                Updater.m259setimpl(composer3, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, composeUiNode$Companion$SetModifier$2);
                Integer numValueOf = Integer.valueOf(iHashCode2);
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$3 = ComposeUiNode.Companion.SetCompositeKeyHash;
                Updater.m257initimpl(composer3, numValueOf, composeUiNode$Companion$SetModifier$3);
                OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$1 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
                Updater.m258reconcileimpl(composer3, ownerSnapshotObserver$onCommitAffectingLayout$1);
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$4 = ComposeUiNode.Companion.SetModifier;
                Updater.m259setimpl(composer3, modifierMaterializeModifier2, composeUiNode$Companion$SetModifier$4);
                KitKt.Hairline(null, composer3, 0);
                RoundedCornerShape roundedCornerShape = ShapeKt.ControlShape;
                KeyboardOptions keyboardOptions = new KeyboardOptions(3, 0, 123);
                Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                ComposerKt$$ExternalSyntheticLambda1 composerKt$$ExternalSyntheticLambda1 = new ComposerKt$$ExternalSyntheticLambda1((byte) 25);
                composerKt$$ExternalSyntheticLambda1.f$0 = num;
                VarHandle.storeStoreFence();
                ButtonKt.OutlinedTextField(str4, function4, modifierFillMaxWidth, false, null, RemoteLabUiKt.lambda$1496632597, Thread_jvmKt.rememberComposableLambda(2031914100, composerKt$$ExternalSyntheticLambda1, composer3), null, null, keyboardOptions, null, true, 0, 0, roundedCornerShape, null, composer3, 14156160, 12779520, 6127416);
                Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
                RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.f7End, Alignment.Companion.Top, composer3, 6);
                int iHashCode3 = Long.hashCode(composerImpl5.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = composerImpl5.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier3 = AbsoluteAlignment.materializeModifier(composer3, modifierFillMaxWidth2);
                composerImpl5.startReusableNode();
                if (composerImpl5.inserting) {
                    composerImpl5.createNode(layoutNode$Companion$Constructor$2);
                } else {
                    composerImpl5.useNode();
                }
                Updater.m259setimpl(composer3, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                Updater.m259setimpl(composer3, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, composeUiNode$Companion$SetModifier$2);
                Updater.m257initimpl(composer3, Integer.valueOf(iHashCode3), composeUiNode$Companion$SetModifier$3);
                Updater.m258reconcileimpl(composer3, ownerSnapshotObserver$onCommitAffectingLayout$1);
                Updater.m259setimpl(composer3, modifierMaterializeModifier3, composeUiNode$Companion$SetModifier$4);
                ButtonKt.TextButton(function5, null, false, null, null, new PaddingValuesImpl(8.0f, 2.0f, 8.0f, 2.0f), RemoteLabUiKt.f27lambda$1750868324, composer3, 817889280, 382);
                composerImpl5.end(true);
                composerImpl5.end(true);
                return unit;
            case 4:
                MutableState mutableState2 = (MutableState) this.f$3;
                MutableState mutableState3 = (MutableState) this.f$1;
                WorkflowState workflowState2 = (WorkflowState) this.f$0;
                Function1 function6 = (Function1) this.f$2;
                Composer composer4 = (Composer) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((FlowRowScopeInstance) obj).getClass();
                ComposerImpl composerImpl6 = (ComposerImpl) composer4;
                if (composerImpl6.shouldExecute((iIntValue3 & 17) != 16, iIntValue3 & 1)) {
                    String strStringResource3 = DpKt.stringResource(((Boolean) mutableState2.getValue()).booleanValue() ? R.string.guide_hide : R.string.guide_show, composerImpl6);
                    boolean zChanged2 = composerImpl6.changed(mutableState2);
                    Object objRememberedValue5 = composerImpl6.rememberedValue();
                    Object obj8 = objRememberedValue5;
                    if (zChanged2 || objRememberedValue5 == neverEqualPolicy) {
                        WorkflowUiKt$$ExternalSyntheticLambda33 workflowUiKt$$ExternalSyntheticLambda33 = new WorkflowUiKt$$ExternalSyntheticLambda33((byte) 1);
                        workflowUiKt$$ExternalSyntheticLambda33.f$0 = mutableState2;
                        VarHandle.storeStoreFence();
                        composerImpl6.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda33);
                        obj8 = workflowUiKt$$ExternalSyntheticLambda33;
                    }
                    UeWorkflowUiKt.m688UeTextLinkcf5BqRc(strStringResource3, "toggle_connection_guide", 0L, (Function0) obj8, composerImpl6, 48, 4);
                    RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(12.0f), Alignment.Companion.CenterVertically, composerImpl6, 54);
                    int iHashCode4 = Long.hashCode(composerImpl6.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = composerImpl6.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier4 = AbsoluteAlignment.materializeModifier(composerImpl6, companion);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$3 = ComposeUiNode.Companion.Constructor;
                    composerImpl6.startReusableNode();
                    if (composerImpl6.inserting) {
                        composerImpl6.createNode(layoutNode$Companion$Constructor$3);
                    } else {
                        composerImpl6.useNode();
                    }
                    Updater.m259setimpl(composerImpl6, rowMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
                    Updater.m259setimpl(composerImpl6, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    Updater.m257initimpl(composerImpl6, Integer.valueOf(iHashCode4), ComposeUiNode.Companion.SetCompositeKeyHash);
                    Updater.m258reconcileimpl(composerImpl6, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                    Updater.m259setimpl(composerImpl6, modifierMaterializeModifier4, ComposeUiNode.Companion.SetModifier);
                    String strStringResource4 = DpKt.stringResource(((Boolean) mutableState3.getValue()).booleanValue() ? R.string.ue_conn_manual_port_hide : R.string.ue_conn_manual_port_show, composerImpl6);
                    boolean zChanged3 = composerImpl6.changed(mutableState3);
                    Object objRememberedValue6 = composerImpl6.rememberedValue();
                    Object obj9 = objRememberedValue6;
                    if (zChanged3 || objRememberedValue6 == neverEqualPolicy) {
                        WorkflowUiKt$$ExternalSyntheticLambda33 workflowUiKt$$ExternalSyntheticLambda34 = new WorkflowUiKt$$ExternalSyntheticLambda33((byte) 2);
                        workflowUiKt$$ExternalSyntheticLambda34.f$0 = mutableState3;
                        VarHandle.storeStoreFence();
                        composerImpl6.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda34);
                        obj9 = workflowUiKt$$ExternalSyntheticLambda34;
                    }
                    UeWorkflowUiKt.m688UeTextLinkcf5BqRc(strStringResource4, "manual_ports", 0L, (Function0) obj9, composerImpl6, 48, 4);
                    boolean z11 = workflowState2.connectionBusy || workflowState2.connectionSetup.discovering;
                    String strStringResource5 = DpKt.stringResource(z11 ? R.string.connection_cancel : R.string.connection_search_again, composerImpl6);
                    long j2 = ColorKt.Ink;
                    boolean zChanged4 = composerImpl6.changed(function6) | composerImpl6.changed(z11);
                    Object objRememberedValue7 = composerImpl6.rememberedValue();
                    Object obj10 = objRememberedValue7;
                    if (zChanged4 || objRememberedValue7 == neverEqualPolicy) {
                        CheckboxKt$$ExternalSyntheticLambda0 checkboxKt$$ExternalSyntheticLambda0 = new CheckboxKt$$ExternalSyntheticLambda0((byte) 4);
                        checkboxKt$$ExternalSyntheticLambda0.f$0 = function6;
                        checkboxKt$$ExternalSyntheticLambda0.f$1 = z11;
                        VarHandle.storeStoreFence();
                        composerImpl6.updateRememberedValue(checkboxKt$$ExternalSyntheticLambda0);
                        obj10 = checkboxKt$$ExternalSyntheticLambda0;
                    }
                    UeWorkflowUiKt.m688UeTextLinkcf5BqRc(strStringResource5, null, j2, (Function0) obj10, composerImpl6, 384, 2);
                    composerImpl6.end(true);
                } else {
                    composerImpl6.skipToGroupEnd();
                }
                return unit;
            case 5:
                WorkflowState workflowState3 = (WorkflowState) this.f$0;
                Function0 function7 = (Function0) this.f$1;
                Function1 function8 = (Function1) this.f$2;
                Function1 function9 = (Function1) this.f$3;
                Composer composer5 = (Composer) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl7 = (ComposerImpl) composer5;
                if (composerImpl7.shouldExecute((iIntValue4 & 17) != 16, iIntValue4 & 1)) {
                    ServiceReceipt serviceReceipt = workflowState3.serviceReceipt;
                    boolean z12 = workflowState3.startedSession;
                    if (serviceReceipt != null) {
                        composerImpl7.startReplaceGroup(1197316518);
                        String strStringResource6 = DpKt.stringResource(R.string.recovery_save, composerImpl7);
                        boolean z13 = (workflowState3.getRunning() || z12) ? false : true;
                        boolean zChanged5 = composerImpl7.changed(function7) | composerImpl7.changed(function8);
                        Object objRememberedValue8 = composerImpl7.rememberedValue();
                        Object obj11 = objRememberedValue8;
                        if (zChanged5 || objRememberedValue8 == neverEqualPolicy) {
                            WorkflowUiKt$$ExternalSyntheticLambda115 workflowUiKt$$ExternalSyntheticLambda115 = new WorkflowUiKt$$ExternalSyntheticLambda115((byte) 7);
                            workflowUiKt$$ExternalSyntheticLambda115.f$0 = function7;
                            workflowUiKt$$ExternalSyntheticLambda115.f$1 = function8;
                            VarHandle.storeStoreFence();
                            composerImpl7.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda115);
                            obj11 = workflowUiKt$$ExternalSyntheticLambda115;
                        }
                        KitKt.m675MenuRowZF1XI0o(strStringResource6, null, z13, null, 0L, null, null, 0L, (Function0) obj11, composerImpl7, 0, 250);
                        z3 = false;
                        KitKt.Hairline(null, composerImpl7, 0);
                    } else {
                        z3 = false;
                        composerImpl7.startReplaceGroup(1057182382);
                    }
                    composerImpl7.end(z3);
                    if (workflowState3.getRecoveryAvailable()) {
                        composerImpl7.startReplaceGroup(1197560674);
                        String strStringResource7 = DpKt.stringResource(R.string.recovery_tab, composerImpl7);
                        boolean z14 = (workflowState3.getRunning() || z12) ? false : true;
                        boolean zChanged6 = composerImpl7.changed(function7) | composerImpl7.changed(function9);
                        Object objRememberedValue9 = composerImpl7.rememberedValue();
                        Object obj12 = objRememberedValue9;
                        if (zChanged6 || objRememberedValue9 == neverEqualPolicy) {
                            WorkflowUiKt$$ExternalSyntheticLambda115 workflowUiKt$$ExternalSyntheticLambda116 = new WorkflowUiKt$$ExternalSyntheticLambda115((byte) 8);
                            workflowUiKt$$ExternalSyntheticLambda116.f$0 = function7;
                            workflowUiKt$$ExternalSyntheticLambda116.f$1 = function9;
                            VarHandle.storeStoreFence();
                            composerImpl7.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda116);
                            obj12 = workflowUiKt$$ExternalSyntheticLambda116;
                        }
                        KitKt.m675MenuRowZF1XI0o(strStringResource7, null, z14, null, 0L, null, null, 0L, (Function0) obj12, composerImpl7, 0, 250);
                        z4 = false;
                        KitKt.Hairline(null, composerImpl7, 0);
                    } else {
                        z4 = false;
                        composerImpl7.startReplaceGroup(1057182382);
                    }
                    composerImpl7.end(z4);
                    String strStringResource8 = DpKt.stringResource(R.string.support_copy, composerImpl7);
                    boolean zChanged7 = composerImpl7.changed(function7) | composerImpl7.changed(function8);
                    Object objRememberedValue10 = composerImpl7.rememberedValue();
                    Object obj13 = objRememberedValue10;
                    if (zChanged7 || objRememberedValue10 == neverEqualPolicy) {
                        WorkflowUiKt$$ExternalSyntheticLambda115 workflowUiKt$$ExternalSyntheticLambda117 = new WorkflowUiKt$$ExternalSyntheticLambda115((byte) 9);
                        workflowUiKt$$ExternalSyntheticLambda117.f$0 = function7;
                        workflowUiKt$$ExternalSyntheticLambda117.f$1 = function8;
                        VarHandle.storeStoreFence();
                        composerImpl7.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda117);
                        obj13 = workflowUiKt$$ExternalSyntheticLambda117;
                    }
                    KitKt.m675MenuRowZF1XI0o(strStringResource8, null, false, null, 0L, null, null, 0L, (Function0) obj13, composerImpl7, 0, 254);
                    KitKt.Hairline(null, composerImpl7, 0);
                    String strStringResource9 = DpKt.stringResource(R.string.action_export_log, composerImpl7);
                    Modifier modifierTestTag2 = TestTagKt.testTag(companion, "export_support_menu");
                    boolean z15 = (workflowState3.exporting || workflowState3.reporting || workflowState3.getRunning() || workflowState3.rootBusy) ? false : true;
                    boolean zChanged8 = composerImpl7.changed(function7) | composerImpl7.changed(function8);
                    Object objRememberedValue11 = composerImpl7.rememberedValue();
                    Object obj14 = objRememberedValue11;
                    if (zChanged8 || objRememberedValue11 == neverEqualPolicy) {
                        WorkflowUiKt$$ExternalSyntheticLambda115 workflowUiKt$$ExternalSyntheticLambda118 = new WorkflowUiKt$$ExternalSyntheticLambda115((byte) 10);
                        workflowUiKt$$ExternalSyntheticLambda118.f$0 = function7;
                        workflowUiKt$$ExternalSyntheticLambda118.f$1 = function8;
                        VarHandle.storeStoreFence();
                        composerImpl7.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda118);
                        obj14 = workflowUiKt$$ExternalSyntheticLambda118;
                    }
                    KitKt.m675MenuRowZF1XI0o(strStringResource9, modifierTestTag2, z15, null, 0L, null, null, 0L, (Function0) obj14, composerImpl7, 48, 248);
                } else {
                    composerImpl7.skipToGroupEnd();
                }
                return unit;
            case 6:
                DownloadStepSlice downloadStepSlice = (DownloadStepSlice) this.f$0;
                ElapsedTimerSlice elapsedTimerSlice = (ElapsedTimerSlice) this.f$1;
                Function1 function10 = (Function1) this.f$2;
                Cta cta = (Cta) this.f$3;
                Composer composer6 = (Composer) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl8 = (ComposerImpl) composer6;
                if (composerImpl8.shouldExecute((iIntValue5 & 17) != 16, iIntValue5 & 1)) {
                    String strStringResource10 = DpKt.stringResource(R.string.label_file, composerImpl8);
                    composerImpl8.startReplaceGroup(156914091);
                    String strStringResource11 = downloadStepSlice.importName;
                    String str5 = downloadStepSlice.downloadStage;
                    int i4 = downloadStepSlice.prepStage;
                    long j3 = downloadStepSlice.downloadBytesPerSecond;
                    if (StringsKt.isBlank(strStringResource11)) {
                        strStringResource11 = DpKt.stringResource(R.string.unknown, composerImpl8);
                    }
                    composerImpl8.end(false);
                    KitKt.InfoRow(strStringResource10, strStringResource11, composerImpl8, 0);
                    String strStringResource12 = DpKt.stringResource(R.string.label_file_size, composerImpl8);
                    Long l = downloadStepSlice.importBytes;
                    if (l == null) {
                        composerImpl8.startReplaceGroup(569490798);
                        composerImpl8.end(false);
                        strFileSize = null;
                    } else {
                        composerImpl8.startReplaceGroup(569490799);
                        strFileSize = WorkflowUiKt.fileSize(l.longValue(), composerImpl8, 0);
                        composerImpl8.end(false);
                    }
                    if (strFileSize == null) {
                        strFileSize = ErrorCode$EnumUnboxingLocalUtility.m(composerImpl8, 156918783, R.string.unknown, composerImpl8, false);
                    } else {
                        composerImpl8.startReplaceGroup(156917450);
                        composerImpl8.end(false);
                    }
                    KitKt.InfoRow(strStringResource12, strFileSize, composerImpl8, 0);
                    UiText uiText = downloadStepSlice.downloadDisplayText;
                    UiText uiTextCustomer = uiText != null ? UiTextKt.customer(uiText) : null;
                    if (uiTextCustomer == null) {
                        composerImpl8.startReplaceGroup(569606149);
                        composerImpl8.end(false);
                        strStringResource = null;
                    } else {
                        composerImpl8.startReplaceGroup(156921724);
                        String strResolve = uiTextCustomer.resolve((Context) composerImpl8.consume(AndroidCompositionLocals_androidKt.LocalContext));
                        composerImpl8.end(false);
                        strStringResource = strResolve;
                    }
                    if (strStringResource == null) {
                        composerImpl8.startReplaceGroup(156922897);
                        if (i4 != 1) {
                            i = i4 != 2 ? R.string.status_open_rom : R.string.prepare_stage_extract;
                        } else {
                            i = R.string.prepare_stage_copy;
                        }
                        strStringResource = DpKt.stringResource(i, composerImpl8);
                        z5 = false;
                    } else {
                        z5 = false;
                        composerImpl8.startReplaceGroup(156920665);
                    }
                    composerImpl8.end(z5);
                    WorkflowUiKt.m689FadingTextcf5BqRc(strStringResource, ((Typography) composerImpl8.consume(TypographyKt.LocalTypography)).titleSmall, 0L, null, composerImpl8, 0, 12);
                    WorkflowUiKt.Progress(downloadStepSlice.progress, null, i4 == 0, 0, null, composerImpl8, 0, 26);
                    WorkflowUiKt.PreparationBytesAndEta(elapsedTimerSlice, composerImpl8, 0);
                    if (downloadStepSlice.downloadPending) {
                        composerImpl8.startReplaceGroup(569993495);
                        if (str5.equals("waiting_wifi")) {
                            composerImpl8.startReplaceGroup(156935593);
                            String strStringResource13 = DpKt.stringResource(R.string.download_allow_mobile, composerImpl8);
                            boolean zChanged9 = composerImpl8.changed(function10);
                            Object objRememberedValue12 = composerImpl8.rememberedValue();
                            if (zChanged9 || objRememberedValue12 == neverEqualPolicy) {
                                obj5 = objRememberedValue12;
                                WorkflowUiKt$$ExternalSyntheticLambda39 workflowUiKt$$ExternalSyntheticLambda39 = new WorkflowUiKt$$ExternalSyntheticLambda39((byte) 19);
                                workflowUiKt$$ExternalSyntheticLambda39.f$0 = function10;
                                VarHandle.storeStoreFence();
                                composerImpl8.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda39);
                                obj5 = workflowUiKt$$ExternalSyntheticLambda39;
                            }
                            KitKt.m679SecondaryButtonfWhpE4E(strStringResource13, null, false, 0L, null, (Function0) obj5, composerImpl8, 0, 30);
                            z7 = false;
                        } else {
                            z7 = false;
                            composerImpl8.startReplaceGroup(372022659);
                        }
                        composerImpl8.end(z7);
                        if (str5.equals("downloading")) {
                            if (j3 > 0) {
                                composerImpl8.startReplaceGroup(570234706);
                                String strFileSize2 = WorkflowUiKt.fileSize(j3, composerImpl8, z7 ? 1 : 0);
                                long j4 = downloadStepSlice.downloadTotal - downloadStepSlice.downloadDone;
                                TextKt.m246TextNvy7gAk(ObjectListKt$$ExternalSyntheticOutline0.m(strFileSize2, "/s · ", WorkflowUiKt.remainingText((j4 >= 0 ? j4 : 0L) / j3, composerImpl8)), null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, composerImpl8, 384, 0, 262138);
                                z7 = false;
                            } else {
                                composerImpl8.startReplaceGroup(372022659);
                            }
                        } else {
                            composerImpl8.startReplaceGroup(372022659);
                        }
                        composerImpl8.end(z7);
                        TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.download_background_note, composerImpl8), null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, composerImpl8, 384, 0, 262138);
                        z6 = false;
                        composerImpl8.end(false);
                    } else {
                        composerImpl8.startReplaceGroup(156951705);
                        TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.prepare_note, composerImpl8), null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, composerImpl8, 384, 0, 262138);
                        z6 = false;
                        composerImpl8.end(false);
                    }
                    if (cta == null) {
                        composerImpl8.startReplaceGroup(570614796);
                    } else {
                        composerImpl8.startReplaceGroup(570614797);
                        KitKt.m679SecondaryButtonfWhpE4E(DpKt.stringResource(cta.label, composerImpl8), TestTagKt.testTag(companion, "secondary_cta"), cta.enabled, 0L, null, cta.onClick, composerImpl8, 48, 24);
                        z6 = false;
                    }
                    composerImpl8.end(z6);
                } else {
                    composerImpl8.skipToGroupEnd();
                }
                return unit;
            default:
                WorkflowState workflowState4 = (WorkflowState) this.f$0;
                FlashStepSlice flashStepSlice = (FlashStepSlice) this.f$1;
                ElapsedTimerSlice elapsedTimerSlice2 = (ElapsedTimerSlice) this.f$3;
                Function1 function11 = (Function1) this.f$2;
                Composer composer7 = (Composer) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl9 = (ComposerImpl) composer7;
                if (composerImpl9.shouldExecute((iIntValue6 & 17) != 16, iIntValue6 & 1)) {
                    HistoricalSessionPolicy historicalSessionPolicy = HistoricalSessionPolicy.INSTANCE;
                    String str6 = workflowState4.sessionId;
                    boolean z16 = workflowState4.workerAccessRecovery;
                    WorkerObservation workerObservation = workflowState4.workerObservation;
                    boolean z17 = workflowState4.checking;
                    String str7 = workflowState4.workerCheckFeedback;
                    str6.getClass();
                    if (str6.equals("408bae7b-792c-4241-b5d2-1165e7e252c3")) {
                        composerImpl9.startReplaceGroup(-1087674027);
                        TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.restore_access_help, composerImpl9), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, composerImpl9, 0, 0, 262142);
                    } else {
                        composerImpl9.startReplaceGroup(568157215);
                    }
                    composerImpl9.end(false);
                    if (z17) {
                        z8 = true;
                        strM = ErrorCode$EnumUnboxingLocalUtility.m(composerImpl9, -1087668949, R.string.worker_checking, composerImpl9, false);
                    } else {
                        z8 = true;
                        if (StringsKt.isBlank(str7)) {
                            if (workerObservation == WorkerObservation.RUNNING_OTHER_JOB) {
                                i2 = -1087660849;
                                i3 = R.string.worker_status_other;
                            } else {
                                i2 = -1087657871;
                                i3 = R.string.worker_status_unknown;
                            }
                            strM = ErrorCode$EnumUnboxingLocalUtility.m(composerImpl9, i2, i3, composerImpl9, false);
                        } else {
                            composerImpl9.startReplaceGroup(-1087664842);
                            composerImpl9.end(false);
                            str = str7;
                        }
                        KitKt.m676Notice3IgeMak(str, ColorKt.Warning, null, composerImpl9, 48, 4);
                        if (z16) {
                            composerImpl9.startReplaceGroup(-1087652698);
                            TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.worker_access_recovery_help, composerImpl9), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl9.consume(TypographyKt.LocalTypography)).bodySmall, composerImpl9, 0, 0, 131070);
                        } else {
                            composerImpl9.startReplaceGroup(568157215);
                        }
                        composerImpl9.end(false);
                        if (!z16 || workflowState4.rootBusy) {
                            composerImpl9.startReplaceGroup(-1087646877);
                            WorkflowUiKt.RootWait(flashStepSlice, elapsedTimerSlice2, composerImpl9, 0);
                        } else {
                            composerImpl9.startReplaceGroup(568157215);
                        }
                        composerImpl9.end(false);
                        if (StringsKt.isBlank(workflowState4.bootDiagnosticStatus)) {
                            composerImpl9.startReplaceGroup(568157215);
                        } else {
                            composerImpl9.startReplaceGroup(-1087643251);
                            TextKt.m246TextNvy7gAk(workflowState4.bootDiagnosticStatus, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl9.consume(TypographyKt.LocalTypography)).bodyMedium, composerImpl9, 0, 0, 131070);
                        }
                        composerImpl9.end(false);
                        if (workerObservation == WorkerObservation.UNKNOWN || StringsKt.isBlank(str7)) {
                            composerImpl9.startReplaceGroup(568157215);
                        } else {
                            composerImpl9.startReplaceGroup(-1087635263);
                            String strStringResource14 = DpKt.stringResource(R.string.report_send, composerImpl9);
                            boolean z18 = (workflowState4.reporting || z17) ? false : z8;
                            boolean zChanged10 = composerImpl9.changed(function11);
                            Object objRememberedValue13 = composerImpl9.rememberedValue();
                            Object obj15 = objRememberedValue13;
                            if (zChanged10 || objRememberedValue13 == neverEqualPolicy) {
                                WorkflowUiKt$$ExternalSyntheticLambda39 workflowUiKt$$ExternalSyntheticLambda310 = new WorkflowUiKt$$ExternalSyntheticLambda39((byte) 5);
                                workflowUiKt$$ExternalSyntheticLambda310.f$0 = function11;
                                VarHandle.storeStoreFence();
                                composerImpl9.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda310);
                                obj15 = workflowUiKt$$ExternalSyntheticLambda310;
                            }
                            KitKt.m679SecondaryButtonfWhpE4E(strStringResource14, null, z18, 0L, null, (Function0) obj15, composerImpl9, 0, 26);
                        }
                        composerImpl9.end(false);
                    }
                    str = strM;
                    KitKt.m676Notice3IgeMak(str, ColorKt.Warning, null, composerImpl9, 48, 4);
                    if (z16) {
                        composerImpl9.startReplaceGroup(-1087652698);
                        TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.worker_access_recovery_help, composerImpl9), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl9.consume(TypographyKt.LocalTypography)).bodySmall, composerImpl9, 0, 0, 131070);
                    } else {
                        composerImpl9.startReplaceGroup(568157215);
                    }
                    composerImpl9.end(false);
                    if (z16) {
                        composerImpl9.startReplaceGroup(-1087646877);
                        WorkflowUiKt.RootWait(flashStepSlice, elapsedTimerSlice2, composerImpl9, 0);
                    } else {
                        composerImpl9.startReplaceGroup(-1087646877);
                        WorkflowUiKt.RootWait(flashStepSlice, elapsedTimerSlice2, composerImpl9, 0);
                    }
                    composerImpl9.end(false);
                    if (StringsKt.isBlank(workflowState4.bootDiagnosticStatus)) {
                        composerImpl9.startReplaceGroup(-1087643251);
                        TextKt.m246TextNvy7gAk(workflowState4.bootDiagnosticStatus, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl9.consume(TypographyKt.LocalTypography)).bodyMedium, composerImpl9, 0, 0, 131070);
                    } else {
                        composerImpl9.startReplaceGroup(568157215);
                    }
                    composerImpl9.end(false);
                    if (workerObservation == WorkerObservation.UNKNOWN) {
                        composerImpl9.startReplaceGroup(568157215);
                    } else {
                        composerImpl9.startReplaceGroup(568157215);
                    }
                    composerImpl9.end(false);
                } else {
                    composerImpl9.skipToGroupEnd();
                }
                return unit;
        }
    }

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda54(byte b) {
        this.$r8$classId = b;
    }
}
