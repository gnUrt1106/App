package com.xuannguyen.cmtoppo.core;

import android.R;
import android.app.RemoteAction;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.textclassifier.TextClassification;
import androidx.collection.MutableScatterMap;
import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.collection.internal.LruHashMap;
import androidx.compose.animation.AnimatedContentKt$AnimatedContent$6$1$5$1$1$invoke$$inlined$onDispose$1;
import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.contextmenu.ContextMenuPopupPositionProviderKt;
import androidx.compose.foundation.contextmenu.ContextMenuScope;
import androidx.compose.foundation.gestures.ContentInViewNode;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollingLogic;
import androidx.compose.foundation.gestures.ScrollingLogic$nestedScrollScope$1;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.text.BasicTextKt$$ExternalSyntheticLambda3;
import androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticLambda9;
import androidx.compose.foundation.text.KeyCommand;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.TextContextMenuItems;
import androidx.compose.foundation.text.TextFieldKeyInput;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.foundation.text.UndoManager;
import androidx.compose.foundation.text.contextmenu.builder.TextContextMenuBuilderScope;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuComponent;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuData;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuItem;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuKeys;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuSeparator;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuTextClassificationItem;
import androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProvider;
import androidx.compose.foundation.text.selection.MouseSelectionObserver;
import androidx.compose.foundation.text.selection.SelectionAdjustment$Companion$$ExternalSyntheticLambda0;
import androidx.compose.foundation.text.selection.SelectionManager_androidKt$$ExternalSyntheticLambda10;
import androidx.compose.foundation.text.selection.SimpleLayoutKt;
import androidx.compose.foundation.text.selection.TextFieldPreparedSelection;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda3;
import androidx.compose.foundation.text.selection.TextPreparedSelectionState;
import androidx.compose.material3.ModalBottomSheetKt$$ExternalSyntheticLambda6;
import androidx.compose.material3.SheetState;
import androidx.compose.material3.SheetState$$ExternalSyntheticLambda1;
import androidx.compose.material3.TooltipKt$animateTooltip$2;
import androidx.compose.material3.TooltipStateImpl;
import androidx.compose.material3.internal.AnchoredDraggableState;
import androidx.compose.material3.internal.DraggableAnchorsNode;
import androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$borderContainerWithId$1;
import androidx.compose.runtime.ComposerKt$$ExternalSyntheticLambda1;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.Recomposer$$ExternalSyntheticLambda6;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.saveable.SaveableStateHolderImpl;
import androidx.compose.runtime.saveable.SaveableStateRegistryWrapper;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPaint;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.platform.DelegatingSoftwareKeyboardController;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import androidx.compose.ui.platform.WeakCache;
import androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$scrollTracker$1;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.CommitTextCommand;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.PasswordVisualTransformation;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.TextInputSession;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextForegroundStyle;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.core.view.MenuHostHelper$$ExternalSyntheticLambda0;
import androidx.emoji2.text.EmojiProcessor;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.xuannguyen.cmtoppo.MainActivityKt$App$lambda$33$lambda$32$$inlined$onDispose$1;
import com.xuannguyen.cmtoppo.lab.DiscoveredAdbPorts;
import com.xuannguyen.cmtoppo.lab.RemoteLabProtocol;
import com.xuannguyen.cmtoppo.lab.RemoteLabUiKt$$ExternalSyntheticLambda47;
import com.xuannguyen.cmtoppo.service.ServiceClient;
import com.xuannguyen.cmtoppo.service.ServiceClient$$ExternalSyntheticLambda11;
import com.xuannguyen.cmtoppo.service.ServiceReceipt;
import com.xuannguyen.cmtoppo.ui.WorkflowState;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.math.MathKt;
import kotlin.reflect.KProperty;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import org.conscrypt.FileClientSessionCache;
import org.conscrypt.ct.CTConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShellBridge$$ExternalSyntheticLambda18 implements Function1 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ ShellBridge$$ExternalSyntheticLambda18(byte b) {
        this.$r8$classId = b;
    }

    private final Object invoke$com$xuannguyen$cmtoppo$service$ServiceClient$$ExternalSyntheticLambda17(Object obj) throws JSONException {
        File file = (File) this.f$2;
        String str = (String) this.f$1;
        RomProfile romProfile = (RomProfile) this.f$0;
        JSONObject jSONObject = (JSONObject) obj;
        jSONObject.getClass();
        ServiceReceipt serviceReceipt = ServiceClient.Companion.parse(jSONObject);
        ServiceClient.Companion.save(file, jSONObject);
        try {
            SimUpgrade simUpgrade = JobStore.Companion;
            SimUpgrade.log(file, "SESSION_PROFILE_SYNC_CONFIRMED action=" + str + " orderId=" + serviceReceipt.orderId + " state=" + serviceReceipt.state + " profileHash=" + romProfile.hash, true, null);
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:405:0x0aa7  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v227 */
    /* JADX WARN: Type inference failed for: r0v228 */
    /* JADX WARN: Type inference failed for: r0v231 */
    /* JADX WARN: Type inference failed for: r0v232 */
    /* JADX WARN: Type inference failed for: r0v237 */
    /* JADX WARN: Type inference failed for: r0v241 */
    /* JADX WARN: Type inference failed for: r0v285, types: [kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r0v291, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r1v112, types: [android.os.Handler] */
    /* JADX WARN: Type inference failed for: r1v84, types: [kotlinx.coroutines.JobSupport, kotlinx.coroutines.StandaloneCoroutine] */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v2, types: [androidx.compose.ui.graphics.Canvas] */
    /* JADX WARN: Type inference failed for: r2v18, types: [androidx.compose.ui.text.AnnotatedString$Range] */
    /* JADX WARN: Type inference failed for: r2v39, types: [androidx.collection.MutableObjectList] */
    /* JADX WARN: Type inference failed for: r2v5, types: [androidx.compose.runtime.MutableState] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Canvas canvas;
        AnnotatedString.Range range;
        Integer previousWordOffset;
        Integer nextWordOffset;
        Integer nextWordOffset2;
        Integer previousWordOffset2;
        TextLayoutResult textLayoutResult;
        TextLayoutResult textLayoutResult2;
        TextLayoutResultProxy textLayoutResultProxy;
        TextLayoutResultProxy textLayoutResultProxy2;
        TextLayoutResult textLayoutResult3;
        TextLayoutResult textLayoutResult4;
        TextLayoutResultProxy textLayoutResultProxy3;
        TextLayoutResultProxy textLayoutResultProxy4;
        Integer nextWordOffset3;
        Integer previousWordOffset3;
        Integer previousWordOffset4;
        Integer nextWordOffset4;
        TextFieldValue textFieldValue;
        WeakCache weakCache;
        TextFieldValue textFieldValue2;
        byte b;
        ComposableLambdaImpl composableLambdaImpl;
        ComposableLambdaImpl composableLambdaImpl2;
        ComposableLambdaImpl composableLambdaImpl3;
        byte b2 = this.$r8$classId;
        byte b3 = 4;
        byte b4 = 2;
        byte b5 = 11;
        byte b6 = 3;
        Continuation continuation = null;
        ?? r13 = 0;
        ?? r14 = 0;
        Unit unit = Unit.INSTANCE;
        byte b7 = 1;
        switch (b2) {
            case ShellDaemon.$stable /* 0 */:
                return ShellBridge.factoryIdentityEvidence$lambda$254((RomProfile) this.f$0, (String) this.f$1, (String) this.f$2, ((Integer) obj).intValue());
            case 1:
                ContentInViewNode contentInViewNode = (ContentInViewNode) this.f$0;
                Job job = (Job) this.f$1;
                ScrollingLogic$nestedScrollScope$1 scrollingLogic$nestedScrollScope$1 = (ScrollingLogic$nestedScrollScope$1) this.f$2;
                float fFloatValue = ((Float) obj).floatValue();
                float f = contentInViewNode.reverseDirection ? 1.0f : -1.0f;
                ScrollingLogic scrollingLogic = contentInViewNode.scrollingLogic;
                long jM89reverseIfNeededMKHz9U = scrollingLogic.m89reverseIfNeededMKHz9U(scrollingLogic.m91toOffsettuRUvjQ(f * fFloatValue));
                ScrollingLogic scrollingLogic2 = scrollingLogic$nestedScrollScope$1.this$0;
                float fM90toFloatk4lQ0M = scrollingLogic.m90toFloatk4lQ0M(scrollingLogic.m89reverseIfNeededMKHz9U(scrollingLogic2.m88performScroll3eAAhYA(scrollingLogic2.outerStateScope, jM89reverseIfNeededMKHz9U, 1))) * f;
                if (Math.abs(fM90toFloatk4lQ0M) < Math.abs(fFloatValue)) {
                    CancellationException cancellationException = new CancellationException("Scroll animation cancelled because scroll was not consumed (" + fM90toFloatk4lQ0M + " < " + fFloatValue + ')');
                    cancellationException.initCause(null);
                    job.cancel(cancellationException);
                }
                return unit;
            case 2:
                Function1 function1 = (Function1) this.f$0;
                ?? r2 = (MutableState) this.f$1;
                MutableState mutableState = (MutableState) this.f$2;
                TextFieldValue textFieldValue3 = (TextFieldValue) obj;
                r2.setValue(textFieldValue3);
                boolean zAreEqual = Intrinsics.areEqual((String) mutableState.getValue(), textFieldValue3.annotatedString.text);
                AnnotatedString annotatedString = textFieldValue3.annotatedString;
                mutableState.setValue(annotatedString.text);
                if (!zAreEqual) {
                    function1.invoke(annotatedString.text);
                }
                return unit;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                LegacyTextFieldState legacyTextFieldState = (LegacyTextFieldState) this.f$0;
                long j = ((TextFieldValue) this.f$1).selection;
                OffsetMapping offsetMapping = (OffsetMapping) this.f$2;
                DrawScope drawScope = (DrawScope) obj;
                TextLayoutResultProxy layoutResult = legacyTextFieldState.getLayoutResult();
                if (layoutResult != null) {
                    Canvas canvas2 = drawScope.getDrawContext().getCanvas();
                    long j2 = ((TextRange) legacyTextFieldState.selectionPreviewHighlightRange$delegate.getValue()).packedValue;
                    long j3 = ((TextRange) legacyTextFieldState.deletionPreviewHighlightRange$delegate.getValue()).packedValue;
                    TextLayoutResult textLayoutResult5 = layoutResult.value;
                    MultiParagraph multiParagraph = textLayoutResult5.multiParagraph;
                    TextLayoutInput textLayoutInput = textLayoutResult5.layoutInput;
                    ?? r21 = 4294967295;
                    AndroidPaint androidPaint = legacyTextFieldState.highlightPaint;
                    long j4 = legacyTextFieldState.selectionBackgroundColor;
                    if (!TextRange.m554getCollapsedimpl(j2)) {
                        androidPaint.m335setColor8_81llA(j4);
                        int iOriginalToTransformed = offsetMapping.originalToTransformed(TextRange.m557getMinimpl(j2));
                        int iOriginalToTransformed2 = offsetMapping.originalToTransformed(TextRange.m556getMaximpl(j2));
                        if (iOriginalToTransformed != iOriginalToTransformed2) {
                            canvas2.drawPath(textLayoutResult5.getPathForRange(iOriginalToTransformed, iOriginalToTransformed2), androidPaint);
                        }
                    } else if (!TextRange.m554getCollapsedimpl(j3)) {
                        Color colorM345boximpl = Color.m345boximpl(textLayoutInput.style.m562getColor0d7_KjU());
                        if (colorM345boximpl.value == 16) {
                            colorM345boximpl = null;
                        }
                        long j5 = colorM345boximpl != null ? colorM345boximpl.value : Color.Black;
                        androidPaint.m335setColor8_81llA(ColorKt.Color(Color.m352getRedimpl(j5), Color.m351getGreenimpl(j5), Color.m349getBlueimpl(j5), Color.m348getAlphaimpl(j5) * 0.2f, Color.m350getColorSpaceimpl(j5)));
                        int iOriginalToTransformed3 = offsetMapping.originalToTransformed(TextRange.m557getMinimpl(j3));
                        int iOriginalToTransformed4 = offsetMapping.originalToTransformed(TextRange.m556getMaximpl(j3));
                        if (iOriginalToTransformed3 != iOriginalToTransformed4) {
                            canvas2.drawPath(textLayoutResult5.getPathForRange(iOriginalToTransformed3, iOriginalToTransformed4), androidPaint);
                        }
                    } else if (!TextRange.m554getCollapsedimpl(j)) {
                        androidPaint.m335setColor8_81llA(j4);
                        int iOriginalToTransformed5 = offsetMapping.originalToTransformed(TextRange.m557getMinimpl(j));
                        int iOriginalToTransformed6 = offsetMapping.originalToTransformed(TextRange.m556getMaximpl(j));
                        if (iOriginalToTransformed5 != iOriginalToTransformed6) {
                            canvas2.drawPath(textLayoutResult5.getPathForRange(iOriginalToTransformed5, iOriginalToTransformed6), androidPaint);
                        }
                    }
                    boolean z = textLayoutResult5.getHasVisualOverflow() && textLayoutInput.overflow != 3;
                    if (z) {
                        long j6 = textLayoutResult5.size;
                        Rect rectM310Recttz77jQw = RectKt.m310Recttz77jQw(0L, (((long) Float.floatToRawIntBits((int) (j6 >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j6 & 4294967295L))) & 4294967295L));
                        canvas2.save();
                        canvas2.mo325clipRectN_I0leg(rectM310Recttz77jQw.left, rectM310Recttz77jQw.top, rectM310Recttz77jQw.right, rectM310Recttz77jQw.bottom, 1);
                    }
                    SpanStyle spanStyle = textLayoutInput.style.spanStyle;
                    TextDecoration textDecoration = spanStyle.textDecoration;
                    TextForegroundStyle textForegroundStyle = spanStyle.textForegroundStyle;
                    if (textDecoration == null) {
                        textDecoration = TextDecoration.None;
                    }
                    TextDecoration textDecoration2 = textDecoration;
                    Shadow shadow = spanStyle.shadow;
                    if (shadow == null) {
                        shadow = Shadow.None;
                    }
                    Shadow shadow2 = shadow;
                    DrawStyle drawStyle = spanStyle.drawStyle;
                    if (drawStyle == null) {
                        drawStyle = Fill.INSTANCE;
                    }
                    DrawStyle drawStyle2 = drawStyle;
                    try {
                        Brush brush = textForegroundStyle.getBrush();
                        TextForegroundStyle.Unspecified unspecified = TextForegroundStyle.Unspecified.INSTANCE;
                        try {
                            if (brush != null) {
                                canvas = canvas2;
                                MultiParagraph.m542painthn5TExg$default(multiParagraph, canvas, brush, textForegroundStyle != unspecified ? textForegroundStyle.getAlpha() : 1.0f, shadow2, textDecoration2, drawStyle2);
                            } else {
                                canvas = canvas2;
                                MultiParagraph.m541paintLG529CI$default(multiParagraph, canvas, textForegroundStyle != unspecified ? textForegroundStyle.mo577getColor0d7_KjU() : Color.Black, shadow2, textDecoration2, drawStyle2);
                            }
                            if (z) {
                                canvas.restore();
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (z) {
                                r21.restore();
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r21 = canvas2;
                    }
                }
                return unit;
            case 4:
                Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) this.f$0;
                ?? r3 = (AnnotatedString.Range) this.f$1;
                SpanStyle spanStyle2 = (SpanStyle) this.f$2;
                AnnotatedString.Range range2 = (AnnotatedString.Range) obj;
                if (ref$BooleanRef.element) {
                    Object obj2 = range2.item;
                    int i = range2.end;
                    int i2 = range2.start;
                    if ((obj2 instanceof SpanStyle) && i2 == r3.start && i == r3.end) {
                        if (spanStyle2 == null) {
                            spanStyle2 = new SpanStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, 65535);
                        }
                        range = new AnnotatedString.Range(i2, i, spanStyle2);
                    } else {
                        range = range2;
                    }
                } else {
                    range = range2;
                }
                ref$BooleanRef.element = r3.equals(range2);
                return range;
            case 5:
                WeakCache weakCache2 = (WeakCache) this.f$0;
                CoreTextFieldKt$$ExternalSyntheticLambda9 coreTextFieldKt$$ExternalSyntheticLambda9 = (CoreTextFieldKt$$ExternalSyntheticLambda9) this.f$1;
                TextInputSession textInputSession = (TextInputSession) ((Ref$ObjectRef) this.f$2).element;
                TextFieldValue textFieldValueApply = weakCache2.apply((List) obj);
                if (textInputSession != null) {
                    textInputSession.updateState(null, textFieldValueApply);
                }
                coreTextFieldKt$$ExternalSyntheticLambda9.invoke(textFieldValueApply);
                return unit;
            case 6:
                KeyCommand keyCommand = (KeyCommand) this.f$0;
                TextFieldKeyInput textFieldKeyInput = (TextFieldKeyInput) this.f$1;
                Ref$BooleanRef ref$BooleanRef2 = (Ref$BooleanRef) this.f$2;
                TextFieldPreparedSelection textFieldPreparedSelection = (TextFieldPreparedSelection) obj;
                switch (keyCommand.ordinal()) {
                    case ShellDaemon.$stable /* 0 */:
                        textFieldPreparedSelection.state.cachedX = null;
                        if (textFieldPreparedSelection.annotatedString.text.length() > 0) {
                            if (TextRange.m554getCollapsedimpl(textFieldPreparedSelection.selection)) {
                                textFieldPreparedSelection.moveCursorLeft();
                            } else {
                                boolean zIsLtr = textFieldPreparedSelection.isLtr();
                                long j7 = textFieldPreparedSelection.selection;
                                if (zIsLtr) {
                                    int iM557getMinimpl = TextRange.m557getMinimpl(j7);
                                    textFieldPreparedSelection.setSelection(iM557getMinimpl, iM557getMinimpl);
                                } else {
                                    int iM556getMaximpl = TextRange.m556getMaximpl(j7);
                                    textFieldPreparedSelection.setSelection(iM556getMaximpl, iM556getMaximpl);
                                }
                            }
                        }
                        break;
                    case 1:
                        textFieldPreparedSelection.state.cachedX = null;
                        if (textFieldPreparedSelection.annotatedString.text.length() > 0) {
                            if (TextRange.m554getCollapsedimpl(textFieldPreparedSelection.selection)) {
                                textFieldPreparedSelection.moveCursorRight();
                            } else {
                                boolean zIsLtr2 = textFieldPreparedSelection.isLtr();
                                long j8 = textFieldPreparedSelection.selection;
                                if (zIsLtr2) {
                                    int iM556getMaximpl2 = TextRange.m556getMaximpl(j8);
                                    textFieldPreparedSelection.setSelection(iM556getMaximpl2, iM556getMaximpl2);
                                } else {
                                    int iM557getMinimpl2 = TextRange.m557getMinimpl(j8);
                                    textFieldPreparedSelection.setSelection(iM557getMinimpl2, iM557getMinimpl2);
                                }
                            }
                        }
                        break;
                    case 2:
                        TextPreparedSelectionState textPreparedSelectionState = textFieldPreparedSelection.state;
                        textPreparedSelectionState.cachedX = null;
                        AnnotatedString annotatedString2 = textFieldPreparedSelection.annotatedString;
                        String str = annotatedString2.text;
                        String str2 = annotatedString2.text;
                        if (str.length() > 0) {
                            if (textFieldPreparedSelection.isLtr()) {
                                textPreparedSelectionState.cachedX = null;
                                if (str2.length() > 0 && (nextWordOffset = textFieldPreparedSelection.getNextWordOffset()) != null) {
                                    int iIntValue = nextWordOffset.intValue();
                                    textFieldPreparedSelection.setSelection(iIntValue, iIntValue);
                                }
                            } else {
                                textPreparedSelectionState.cachedX = null;
                                if (str2.length() > 0 && (previousWordOffset = textFieldPreparedSelection.getPreviousWordOffset()) != null) {
                                    int iIntValue2 = previousWordOffset.intValue();
                                    textFieldPreparedSelection.setSelection(iIntValue2, iIntValue2);
                                }
                            }
                        }
                        break;
                    case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                        TextPreparedSelectionState textPreparedSelectionState2 = textFieldPreparedSelection.state;
                        textPreparedSelectionState2.cachedX = null;
                        AnnotatedString annotatedString3 = textFieldPreparedSelection.annotatedString;
                        String str3 = annotatedString3.text;
                        String str4 = annotatedString3.text;
                        if (str3.length() > 0) {
                            if (textFieldPreparedSelection.isLtr()) {
                                textPreparedSelectionState2.cachedX = null;
                                if (str4.length() > 0 && (previousWordOffset2 = textFieldPreparedSelection.getPreviousWordOffset()) != null) {
                                    int iIntValue3 = previousWordOffset2.intValue();
                                    textFieldPreparedSelection.setSelection(iIntValue3, iIntValue3);
                                }
                            } else {
                                textPreparedSelectionState2.cachedX = null;
                                if (str4.length() > 0 && (nextWordOffset2 = textFieldPreparedSelection.getNextWordOffset()) != null) {
                                    int iIntValue4 = nextWordOffset2.intValue();
                                    textFieldPreparedSelection.setSelection(iIntValue4, iIntValue4);
                                }
                            }
                        }
                        break;
                    case 4:
                        textFieldPreparedSelection.moveCursorNextByParagraph();
                        break;
                    case 5:
                        textFieldPreparedSelection.moveCursorPrevByParagraph();
                        break;
                    case 6:
                        textFieldPreparedSelection.moveCursorToLineStart();
                        break;
                    case 7:
                        textFieldPreparedSelection.moveCursorToLineEnd();
                        break;
                    case 8:
                        textFieldPreparedSelection.state.cachedX = null;
                        if (textFieldPreparedSelection.annotatedString.text.length() > 0) {
                            if (textFieldPreparedSelection.isLtr()) {
                                textFieldPreparedSelection.moveCursorToLineStart();
                            } else {
                                textFieldPreparedSelection.moveCursorToLineEnd();
                            }
                        }
                        break;
                    case 9:
                        textFieldPreparedSelection.state.cachedX = null;
                        if (textFieldPreparedSelection.annotatedString.text.length() > 0) {
                            if (textFieldPreparedSelection.isLtr()) {
                                textFieldPreparedSelection.moveCursorToLineEnd();
                            } else {
                                textFieldPreparedSelection.moveCursorToLineStart();
                            }
                        }
                        break;
                    case 10:
                        if (textFieldPreparedSelection.annotatedString.text.length() > 0 && (textLayoutResult = textFieldPreparedSelection.layoutResult) != null) {
                            int iJumpByLinesOffset = textFieldPreparedSelection.jumpByLinesOffset(textLayoutResult, -1);
                            textFieldPreparedSelection.setSelection(iJumpByLinesOffset, iJumpByLinesOffset);
                        }
                        break;
                    case 11:
                        if (textFieldPreparedSelection.annotatedString.text.length() > 0 && (textLayoutResult2 = textFieldPreparedSelection.layoutResult) != null) {
                            int iJumpByLinesOffset2 = textFieldPreparedSelection.jumpByLinesOffset(textLayoutResult2, 1);
                            textFieldPreparedSelection.setSelection(iJumpByLinesOffset2, iJumpByLinesOffset2);
                        }
                        break;
                    case FileClientSessionCache.MAX_SIZE /* 12 */:
                    case 48:
                        break;
                    case 13:
                        if (textFieldPreparedSelection.annotatedString.text.length() > 0 && (textLayoutResultProxy = textFieldPreparedSelection.layoutResultProxy) != null) {
                            int iJumpByPagesOffset = textFieldPreparedSelection.jumpByPagesOffset(textLayoutResultProxy, -1);
                            textFieldPreparedSelection.setSelection(iJumpByPagesOffset, iJumpByPagesOffset);
                        }
                        break;
                    case 14:
                        if (textFieldPreparedSelection.annotatedString.text.length() > 0 && (textLayoutResultProxy2 = textFieldPreparedSelection.layoutResultProxy) != null) {
                            int iJumpByPagesOffset2 = textFieldPreparedSelection.jumpByPagesOffset(textLayoutResultProxy2, 1);
                            textFieldPreparedSelection.setSelection(iJumpByPagesOffset2, iJumpByPagesOffset2);
                        }
                        break;
                    case 15:
                        textFieldPreparedSelection.state.cachedX = null;
                        if (textFieldPreparedSelection.annotatedString.text.length() > 0) {
                            textFieldPreparedSelection.setSelection(0, 0);
                        }
                        break;
                    case 16:
                        textFieldPreparedSelection.state.cachedX = null;
                        AnnotatedString annotatedString4 = textFieldPreparedSelection.annotatedString;
                        if (annotatedString4.text.length() > 0) {
                            int length = annotatedString4.text.length();
                            textFieldPreparedSelection.setSelection(length, length);
                        }
                        break;
                    case 17:
                        textFieldKeyInput.selectionManager.copy$foundation(false);
                        break;
                    case 18:
                        textFieldKeyInput.selectionManager.paste$foundation();
                        break;
                    case 19:
                        textFieldKeyInput.selectionManager.cut$foundation();
                        break;
                    case 20:
                        List listDeleteIfSelectedOr = textFieldPreparedSelection.deleteIfSelectedOr(new BasicTextKt$$ExternalSyntheticLambda3((byte) 18));
                        if (listDeleteIfSelectedOr != null) {
                            textFieldKeyInput.apply(listDeleteIfSelectedOr);
                        }
                        break;
                    case 21:
                        List listDeleteIfSelectedOr2 = textFieldPreparedSelection.deleteIfSelectedOr(new BasicTextKt$$ExternalSyntheticLambda3((byte) 19));
                        if (listDeleteIfSelectedOr2 != null) {
                            textFieldKeyInput.apply(listDeleteIfSelectedOr2);
                        }
                        break;
                    case 22:
                        List listDeleteIfSelectedOr3 = textFieldPreparedSelection.deleteIfSelectedOr(new BasicTextKt$$ExternalSyntheticLambda3((byte) 20));
                        if (listDeleteIfSelectedOr3 != null) {
                            textFieldKeyInput.apply(listDeleteIfSelectedOr3);
                        }
                        break;
                    case 23:
                        List listDeleteIfSelectedOr4 = textFieldPreparedSelection.deleteIfSelectedOr(new BasicTextKt$$ExternalSyntheticLambda3((byte) 21));
                        if (listDeleteIfSelectedOr4 != null) {
                            textFieldKeyInput.apply(listDeleteIfSelectedOr4);
                        }
                        break;
                    case 24:
                        List listDeleteIfSelectedOr5 = textFieldPreparedSelection.deleteIfSelectedOr(new BasicTextKt$$ExternalSyntheticLambda3((byte) 22));
                        if (listDeleteIfSelectedOr5 != null) {
                            textFieldKeyInput.apply(listDeleteIfSelectedOr5);
                        }
                        break;
                    case 25:
                        List listDeleteIfSelectedOr6 = textFieldPreparedSelection.deleteIfSelectedOr(new BasicTextKt$$ExternalSyntheticLambda3((byte) 23));
                        if (listDeleteIfSelectedOr6 != null) {
                            textFieldKeyInput.apply(listDeleteIfSelectedOr6);
                        }
                        break;
                    case 26:
                        textFieldPreparedSelection.state.cachedX = null;
                        AnnotatedString annotatedString5 = textFieldPreparedSelection.annotatedString;
                        if (annotatedString5.text.length() > 0) {
                            textFieldPreparedSelection.setSelection(0, annotatedString5.text.length());
                        }
                        break;
                    case 27:
                        textFieldPreparedSelection.moveCursorLeft();
                        textFieldPreparedSelection.selectMovement();
                        break;
                    case 28:
                        textFieldPreparedSelection.moveCursorRight();
                        textFieldPreparedSelection.selectMovement();
                        break;
                    case 29:
                        if (textFieldPreparedSelection.annotatedString.text.length() > 0 && (textLayoutResult3 = textFieldPreparedSelection.layoutResult) != null) {
                            int iJumpByLinesOffset3 = textFieldPreparedSelection.jumpByLinesOffset(textLayoutResult3, -1);
                            textFieldPreparedSelection.setSelection(iJumpByLinesOffset3, iJumpByLinesOffset3);
                        }
                        textFieldPreparedSelection.selectMovement();
                        break;
                    case 30:
                        if (textFieldPreparedSelection.annotatedString.text.length() > 0 && (textLayoutResult4 = textFieldPreparedSelection.layoutResult) != null) {
                            int iJumpByLinesOffset4 = textFieldPreparedSelection.jumpByLinesOffset(textLayoutResult4, 1);
                            textFieldPreparedSelection.setSelection(iJumpByLinesOffset4, iJumpByLinesOffset4);
                        }
                        textFieldPreparedSelection.selectMovement();
                        break;
                    case 31:
                        if (textFieldPreparedSelection.annotatedString.text.length() > 0 && (textLayoutResultProxy3 = textFieldPreparedSelection.layoutResultProxy) != null) {
                            int iJumpByPagesOffset3 = textFieldPreparedSelection.jumpByPagesOffset(textLayoutResultProxy3, -1);
                            textFieldPreparedSelection.setSelection(iJumpByPagesOffset3, iJumpByPagesOffset3);
                        }
                        textFieldPreparedSelection.selectMovement();
                        break;
                    case 32:
                        if (textFieldPreparedSelection.annotatedString.text.length() > 0 && (textLayoutResultProxy4 = textFieldPreparedSelection.layoutResultProxy) != null) {
                            int iJumpByPagesOffset4 = textFieldPreparedSelection.jumpByPagesOffset(textLayoutResultProxy4, 1);
                            textFieldPreparedSelection.setSelection(iJumpByPagesOffset4, iJumpByPagesOffset4);
                        }
                        textFieldPreparedSelection.selectMovement();
                        break;
                    case 33:
                        textFieldPreparedSelection.state.cachedX = null;
                        if (textFieldPreparedSelection.annotatedString.text.length() > 0) {
                            textFieldPreparedSelection.setSelection(0, 0);
                        }
                        textFieldPreparedSelection.selectMovement();
                        break;
                    case 34:
                        textFieldPreparedSelection.state.cachedX = null;
                        AnnotatedString annotatedString6 = textFieldPreparedSelection.annotatedString;
                        if (annotatedString6.text.length() > 0) {
                            int length2 = annotatedString6.text.length();
                            textFieldPreparedSelection.setSelection(length2, length2);
                        }
                        textFieldPreparedSelection.selectMovement();
                        break;
                    case 35:
                        TextPreparedSelectionState textPreparedSelectionState3 = textFieldPreparedSelection.state;
                        textPreparedSelectionState3.cachedX = null;
                        AnnotatedString annotatedString7 = textFieldPreparedSelection.annotatedString;
                        String str5 = annotatedString7.text;
                        String str6 = annotatedString7.text;
                        if (str5.length() > 0) {
                            if (textFieldPreparedSelection.isLtr()) {
                                textPreparedSelectionState3.cachedX = null;
                                if (str6.length() > 0 && (previousWordOffset3 = textFieldPreparedSelection.getPreviousWordOffset()) != null) {
                                    int iIntValue5 = previousWordOffset3.intValue();
                                    textFieldPreparedSelection.setSelection(iIntValue5, iIntValue5);
                                }
                            } else {
                                textPreparedSelectionState3.cachedX = null;
                                if (str6.length() > 0 && (nextWordOffset3 = textFieldPreparedSelection.getNextWordOffset()) != null) {
                                    int iIntValue6 = nextWordOffset3.intValue();
                                    textFieldPreparedSelection.setSelection(iIntValue6, iIntValue6);
                                }
                            }
                        }
                        textFieldPreparedSelection.selectMovement();
                        break;
                    case 36:
                        TextPreparedSelectionState textPreparedSelectionState4 = textFieldPreparedSelection.state;
                        textPreparedSelectionState4.cachedX = null;
                        AnnotatedString annotatedString8 = textFieldPreparedSelection.annotatedString;
                        String str7 = annotatedString8.text;
                        String str8 = annotatedString8.text;
                        if (str7.length() > 0) {
                            if (textFieldPreparedSelection.isLtr()) {
                                textPreparedSelectionState4.cachedX = null;
                                if (str8.length() > 0 && (nextWordOffset4 = textFieldPreparedSelection.getNextWordOffset()) != null) {
                                    int iIntValue7 = nextWordOffset4.intValue();
                                    textFieldPreparedSelection.setSelection(iIntValue7, iIntValue7);
                                }
                            } else {
                                textPreparedSelectionState4.cachedX = null;
                                if (str8.length() > 0 && (previousWordOffset4 = textFieldPreparedSelection.getPreviousWordOffset()) != null) {
                                    int iIntValue8 = previousWordOffset4.intValue();
                                    textFieldPreparedSelection.setSelection(iIntValue8, iIntValue8);
                                }
                            }
                        }
                        textFieldPreparedSelection.selectMovement();
                        break;
                    case 37:
                        textFieldPreparedSelection.moveCursorNextByParagraph();
                        textFieldPreparedSelection.selectMovement();
                        break;
                    case 38:
                        textFieldPreparedSelection.moveCursorPrevByParagraph();
                        textFieldPreparedSelection.selectMovement();
                        break;
                    case 39:
                        textFieldPreparedSelection.moveCursorToLineStart();
                        textFieldPreparedSelection.selectMovement();
                        break;
                    case 40:
                        textFieldPreparedSelection.moveCursorToLineEnd();
                        textFieldPreparedSelection.selectMovement();
                        break;
                    case 41:
                        textFieldPreparedSelection.state.cachedX = null;
                        if (textFieldPreparedSelection.annotatedString.text.length() > 0) {
                            if (textFieldPreparedSelection.isLtr()) {
                                textFieldPreparedSelection.moveCursorToLineStart();
                            } else {
                                textFieldPreparedSelection.moveCursorToLineEnd();
                            }
                        }
                        textFieldPreparedSelection.selectMovement();
                        break;
                    case 42:
                        textFieldPreparedSelection.state.cachedX = null;
                        if (textFieldPreparedSelection.annotatedString.text.length() > 0) {
                            if (textFieldPreparedSelection.isLtr()) {
                                textFieldPreparedSelection.moveCursorToLineEnd();
                            } else {
                                textFieldPreparedSelection.moveCursorToLineStart();
                            }
                        }
                        textFieldPreparedSelection.selectMovement();
                        break;
                    case 43:
                        textFieldPreparedSelection.state.cachedX = null;
                        if (textFieldPreparedSelection.annotatedString.text.length() > 0) {
                            long j9 = textFieldPreparedSelection.selection;
                            int i3 = TextRange.$r8$clinit;
                            int i4 = (int) (j9 & 4294967295L);
                            textFieldPreparedSelection.setSelection(i4, i4);
                        }
                        break;
                    case 44:
                        if (textFieldKeyInput.singleLine) {
                            ref$BooleanRef2.element = ((Boolean) textFieldKeyInput.state.onImeActionPerformedWithResult.invoke(ImeAction.m569boximpl(textFieldKeyInput.imeAction))).booleanValue();
                        } else {
                            textFieldKeyInput.apply(UnsignedKt.listOf(new CommitTextCommand("\n", 1)));
                        }
                        break;
                    case 45:
                        if (textFieldKeyInput.singleLine) {
                            ref$BooleanRef2.element = false;
                        } else {
                            textFieldKeyInput.apply(UnsignedKt.listOf(new CommitTextCommand("\t", 1)));
                        }
                        break;
                    case 46:
                        textFieldKeyInput.undoManager.makeSnapshot(TextFieldValue.m572copy3r_uNRQ$default(textFieldPreparedSelection.currentValue, textFieldPreparedSelection.annotatedString, textFieldPreparedSelection.selection, 4));
                        UndoManager undoManager = textFieldKeyInput.undoManager;
                        WeakCache weakCache3 = undoManager.undoStack;
                        if (weakCache3 == null || (weakCache = (WeakCache) weakCache3.values) == null) {
                            textFieldValue = null;
                        } else {
                            undoManager.undoStack = weakCache;
                            undoManager.storedCharacters -= ((TextFieldValue) weakCache3.referenceQueue).annotatedString.text.length();
                            undoManager.redoStack = new WeakCache(undoManager.redoStack, (TextFieldValue) weakCache3.referenceQueue);
                            textFieldValue = (TextFieldValue) weakCache.referenceQueue;
                        }
                        if (textFieldValue != null) {
                            textFieldKeyInput.onValueChange.invoke(textFieldValue);
                        }
                        break;
                    case 47:
                        UndoManager undoManager2 = textFieldKeyInput.undoManager;
                        WeakCache weakCache4 = undoManager2.redoStack;
                        if (weakCache4 != null) {
                            undoManager2.redoStack = (WeakCache) weakCache4.values;
                            TextFieldValue textFieldValue4 = (TextFieldValue) weakCache4.referenceQueue;
                            undoManager2.undoStack = new WeakCache(undoManager2.undoStack, textFieldValue4);
                            undoManager2.storedCharacters = textFieldValue4.annotatedString.text.length() + undoManager2.storedCharacters;
                            textFieldValue2 = (TextFieldValue) weakCache4.referenceQueue;
                        } else {
                            textFieldValue2 = null;
                        }
                        if (textFieldValue2 != null) {
                            textFieldKeyInput.onValueChange.invoke(textFieldValue2);
                        }
                        break;
                    default:
                        ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$1();
                        return null;
                }
                return unit;
            case 7:
                TextContextMenuData textContextMenuData = (TextContextMenuData) this.f$0;
                Context context = (Context) this.f$1;
                BasicTextContextMenuProvider.SessionImpl sessionImpl = (BasicTextContextMenuProvider.SessionImpl) this.f$2;
                ContextMenuScope contextMenuScope = (ContextMenuScope) obj;
                List list = textContextMenuData.components;
                int size = list.size();
                for (int i5 = 0; i5 < size; i5++) {
                    TextContextMenuComponent textContextMenuComponent = (TextContextMenuComponent) list.get(i5);
                    byte b8 = 10;
                    if (textContextMenuComponent instanceof TextContextMenuItem) {
                        ComposerKt$$ExternalSyntheticLambda1 composerKt$$ExternalSyntheticLambda1 = new ComposerKt$$ExternalSyntheticLambda1((byte) 9);
                        TextContextMenuItem textContextMenuItem = (TextContextMenuItem) textContextMenuComponent;
                        composerKt$$ExternalSyntheticLambda1.f$0 = textContextMenuItem;
                        VarHandle.storeStoreFence();
                        if (textContextMenuItem.leadingIcon == 0) {
                            composableLambdaImpl3 = null;
                        } else {
                            TooltipKt$animateTooltip$2 tooltipKt$animateTooltip$2 = new TooltipKt$animateTooltip$2(b7);
                            tooltipKt$animateTooltip$2.$transition = textContextMenuItem;
                            VarHandle.storeStoreFence();
                            composableLambdaImpl3 = new ComposableLambdaImpl(-1930700965, tooltipKt$animateTooltip$2, true);
                        }
                        Recomposer$$ExternalSyntheticLambda6 recomposer$$ExternalSyntheticLambda6 = new Recomposer$$ExternalSyntheticLambda6(b8);
                        recomposer$$ExternalSyntheticLambda6.f$0 = textContextMenuItem;
                        recomposer$$ExternalSyntheticLambda6.f$1 = sessionImpl;
                        VarHandle.storeStoreFence();
                        ContextMenuScope.item$default(contextMenuScope, composerKt$$ExternalSyntheticLambda1, composableLambdaImpl3, recomposer$$ExternalSyntheticLambda6, 6);
                    } else {
                        if (textContextMenuComponent instanceof TextContextMenuTextClassificationItem) {
                            TextContextMenuTextClassificationItem textContextMenuTextClassificationItem = (TextContextMenuTextClassificationItem) textContextMenuComponent;
                            if (context != null) {
                                int i6 = textContextMenuTextClassificationItem.index;
                                TextClassification textClassification = textContextMenuTextClassificationItem.textClassification;
                                if (i6 < 0) {
                                    ComposerKt$$ExternalSyntheticLambda1 composerKt$$ExternalSyntheticLambda2 = new ComposerKt$$ExternalSyntheticLambda1(b8);
                                    composerKt$$ExternalSyntheticLambda2.f$0 = textClassification;
                                    VarHandle.storeStoreFence();
                                    Drawable icon = textClassification.getIcon();
                                    if (icon != null) {
                                        TooltipKt$animateTooltip$2 tooltipKt$animateTooltip$3 = new TooltipKt$animateTooltip$2(b4);
                                        tooltipKt$animateTooltip$3.$transition = icon;
                                        VarHandle.storeStoreFence();
                                        composableLambdaImpl2 = new ComposableLambdaImpl(-1123224187, tooltipKt$animateTooltip$3, true);
                                    } else {
                                        composableLambdaImpl2 = null;
                                    }
                                    Recomposer$$ExternalSyntheticLambda6 recomposer$$ExternalSyntheticLambda7 = new Recomposer$$ExternalSyntheticLambda6((byte) 11);
                                    recomposer$$ExternalSyntheticLambda7.f$0 = context;
                                    recomposer$$ExternalSyntheticLambda7.f$1 = textClassification;
                                    VarHandle.storeStoreFence();
                                    ContextMenuScope.item$default(contextMenuScope, composerKt$$ExternalSyntheticLambda2, composableLambdaImpl2, recomposer$$ExternalSyntheticLambda7, 6);
                                } else {
                                    RemoteAction remoteAction = textClassification.getActions().get(i6);
                                    boolean z2 = i6 == 0;
                                    b = 11;
                                    ComposerKt$$ExternalSyntheticLambda1 composerKt$$ExternalSyntheticLambda3 = new ComposerKt$$ExternalSyntheticLambda1(b);
                                    composerKt$$ExternalSyntheticLambda3.f$0 = remoteAction;
                                    VarHandle.storeStoreFence();
                                    if (z2 || remoteAction.shouldShowIcon()) {
                                        TooltipKt$animateTooltip$2 tooltipKt$animateTooltip$4 = new TooltipKt$animateTooltip$2((byte) 3);
                                        tooltipKt$animateTooltip$4.$transition = remoteAction;
                                        VarHandle.storeStoreFence();
                                        composableLambdaImpl = new ComposableLambdaImpl(-1261173016, tooltipKt$animateTooltip$4, true);
                                    } else {
                                        composableLambdaImpl = null;
                                    }
                                    SheetState$$ExternalSyntheticLambda1 sheetState$$ExternalSyntheticLambda1 = new SheetState$$ExternalSyntheticLambda1((byte) 14);
                                    sheetState$$ExternalSyntheticLambda1.f$0 = remoteAction;
                                    VarHandle.storeStoreFence();
                                    ContextMenuScope.item$default(contextMenuScope, composerKt$$ExternalSyntheticLambda3, composableLambdaImpl, sheetState$$ExternalSyntheticLambda1, 6);
                                }
                            }
                        } else {
                            b = 11;
                            if (textContextMenuComponent instanceof TextContextMenuSeparator) {
                                contextMenuScope.composables.add(ContextMenuPopupPositionProviderKt.f2lambda$1455401925);
                            }
                        }
                    }
                    b = 11;
                }
                return unit;
            case 8:
                MouseSelectionObserver mouseSelectionObserver = (MouseSelectionObserver) this.f$0;
                SelectionAdjustment$Companion$$ExternalSyntheticLambda0 selectionAdjustment$Companion$$ExternalSyntheticLambda0 = (SelectionAdjustment$Companion$$ExternalSyntheticLambda0) this.f$1;
                Ref$BooleanRef ref$BooleanRef3 = (Ref$BooleanRef) this.f$2;
                PointerInputChange pointerInputChange = (PointerInputChange) obj;
                if (mouseSelectionObserver.mo18onDrag3MmeM6k(pointerInputChange.position, selectionAdjustment$Companion$$ExternalSyntheticLambda0)) {
                    pointerInputChange.consume();
                    ref$BooleanRef3.element = true;
                }
                return unit;
            case 9:
                TextFieldSelectionManager textFieldSelectionManager = (TextFieldSelectionManager) this.f$0;
                CoroutineScope coroutineScope = (CoroutineScope) this.f$1;
                Context context2 = (Context) this.f$2;
                TextContextMenuBuilderScope textContextMenuBuilderScope = (TextContextMenuBuilderScope) obj;
                textContextMenuBuilderScope.separator();
                ?? r4 = textContextMenuBuilderScope.components;
                SimpleLayoutKt.addBasicTextFieldTextContextMenuComponents$lambda$0$textFieldSuspendItem(textContextMenuBuilderScope, coroutineScope, context2, TextContextMenuItems.Cut, (TextRange.m554getCollapsedimpl(textFieldSelectionManager.getValue$foundation().selection) || !textFieldSelectionManager.getEditable() || (textFieldSelectionManager.visualTransformation instanceof PasswordVisualTransformation) || textFieldSelectionManager.clipboard == null) ? false : true, new Animatable.C00052(textFieldSelectionManager, continuation, b4));
                SimpleLayoutKt.addBasicTextFieldTextContextMenuComponents$lambda$0$textFieldSuspendItem(textContextMenuBuilderScope, coroutineScope, context2, TextContextMenuItems.Copy, (TextRange.m554getCollapsedimpl(textFieldSelectionManager.getValue$foundation().selection) || (textFieldSelectionManager.visualTransformation instanceof PasswordVisualTransformation) || textFieldSelectionManager.clipboard == null) ? false : true, new Animatable.C00052(textFieldSelectionManager, continuation, b6));
                SimpleLayoutKt.addBasicTextFieldTextContextMenuComponents$lambda$0$textFieldSuspendItem(textContextMenuBuilderScope, coroutineScope, context2, TextContextMenuItems.Paste, textFieldSelectionManager.getEditable() && ((Boolean) textFieldSelectionManager.hasAvailableTextToPaste$delegate.getValue()).booleanValue() && textFieldSelectionManager.clipboard != null, new Animatable.C00052(textFieldSelectionManager, continuation, b3));
                TextContextMenuItems textContextMenuItems = TextContextMenuItems.Cut;
                ?? r0 = TextRange.m555getLengthimpl(textFieldSelectionManager.getValue$foundation().selection) != textFieldSelectionManager.getValue$foundation().annotatedString.text.length();
                TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda3 textFieldSelectionManager_androidKt$$ExternalSyntheticLambda3 = new TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda3(r13 == true ? 1 : 0);
                textFieldSelectionManager_androidKt$$ExternalSyntheticLambda3.f$0 = textFieldSelectionManager;
                VarHandle.storeStoreFence();
                TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda3 textFieldSelectionManager_androidKt$$ExternalSyntheticLambda4 = new TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda3(b7);
                textFieldSelectionManager_androidKt$$ExternalSyntheticLambda4.f$0 = textFieldSelectionManager;
                VarHandle.storeStoreFence();
                Resources resources = context2.getResources();
                SelectionManager_androidKt$$ExternalSyntheticLambda10 selectionManager_androidKt$$ExternalSyntheticLambda10 = new SelectionManager_androidKt$$ExternalSyntheticLambda10((byte) 1);
                selectionManager_androidKt$$ExternalSyntheticLambda10.f$0 = textFieldSelectionManager_androidKt$$ExternalSyntheticLambda4;
                selectionManager_androidKt$$ExternalSyntheticLambda10.f$1 = textFieldSelectionManager_androidKt$$ExternalSyntheticLambda3;
                VarHandle.storeStoreFence();
                if (r0 != false) {
                    String string = resources.getString(R.string.selectAll);
                    TextContextMenuItem textContextMenuItem2 = new TextContextMenuItem(TextContextMenuKeys.SelectAllKey);
                    textContextMenuItem2.label = string;
                    textContextMenuItem2.leadingIcon = R.attr.actionModeSelectAllDrawable;
                    textContextMenuItem2.onClick = selectionManager_androidKt$$ExternalSyntheticLambda10;
                    VarHandle.storeStoreFence();
                    r4.add(textContextMenuItem2);
                }
                TextContextMenuItems textContextMenuItems2 = TextContextMenuItems.Cut;
                ?? r1 = textFieldSelectionManager.getEditable() && TextRange.m554getCollapsedimpl(textFieldSelectionManager.getValue$foundation().selection);
                TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda3 textFieldSelectionManager_androidKt$$ExternalSyntheticLambda5 = new TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda3(b4);
                textFieldSelectionManager_androidKt$$ExternalSyntheticLambda5.f$0 = textFieldSelectionManager;
                VarHandle.storeStoreFence();
                Resources resources2 = context2.getResources();
                SelectionManager_androidKt$$ExternalSyntheticLambda10 selectionManager_androidKt$$ExternalSyntheticLambda11 = new SelectionManager_androidKt$$ExternalSyntheticLambda10((byte) 1);
                selectionManager_androidKt$$ExternalSyntheticLambda11.f$0 = textFieldSelectionManager_androidKt$$ExternalSyntheticLambda5;
                selectionManager_androidKt$$ExternalSyntheticLambda11.f$1 = null;
                VarHandle.storeStoreFence();
                if (r1 != false) {
                    String string2 = resources2.getString(R.string.autofill);
                    TextContextMenuItem textContextMenuItem3 = new TextContextMenuItem(TextContextMenuKeys.AutofillKey);
                    textContextMenuItem3.label = string2;
                    textContextMenuItem3.leadingIcon = 0;
                    textContextMenuItem3.onClick = selectionManager_androidKt$$ExternalSyntheticLambda11;
                    VarHandle.storeStoreFence();
                    r4.add(textContextMenuItem3);
                }
                textContextMenuBuilderScope.separator();
                return unit;
            case 10:
                CoroutineScope coroutineScope2 = (CoroutineScope) this.f$0;
                SheetState sheetState = (SheetState) this.f$1;
                Function0 function0 = (Function0) this.f$2;
                ?? Launch$default = DelayKt.launch$default(coroutineScope2, null, new ComposeScrollCaptureCallback$scrollTracker$1(sheetState, ((Float) obj).floatValue(), null), 3);
                ModalBottomSheetKt$$ExternalSyntheticLambda6 modalBottomSheetKt$$ExternalSyntheticLambda6 = new ModalBottomSheetKt$$ExternalSyntheticLambda6(b7);
                modalBottomSheetKt$$ExternalSyntheticLambda6.f$0 = sheetState;
                modalBottomSheetKt$$ExternalSyntheticLambda6.f$1 = function0;
                VarHandle.storeStoreFence();
                Launch$default.invokeOnCompletion(modalBottomSheetKt$$ExternalSyntheticLambda6);
                return unit;
            case 11:
                TextFieldImplKt$CommonDecorationBox$3$borderContainerWithId$1.AnonymousClass1 anonymousClass1 = (TextFieldImplKt$CommonDecorationBox$3$borderContainerWithId$1.AnonymousClass1) this.f$0;
                PaddingValues paddingValues = (PaddingValues) this.f$1;
                BiasAlignment.Horizontal horizontal = (BiasAlignment.Horizontal) this.f$2;
                LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) obj;
                long j10 = ((Size) anonymousClass1.get()).packedValue;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
                if (fIntBitsToFloat > 0.0f) {
                    float fMo79toPx0680j_4 = layoutNodeDrawScope.mo79toPx0680j_4(4.0f);
                    CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.canvasDrawScope;
                    float fMo79toPx0680j_5 = layoutNodeDrawScope.mo79toPx0680j_4(paddingValues.mo107calculateLeftPaddingu2uoSUM(layoutNodeDrawScope.getLayoutDirection()));
                    float fAlign = horizontal.align(MathKt.roundToInt(fIntBitsToFloat), MathKt.roundToInt((Float.intBitsToFloat((int) (canvasDrawScope.mo407getSizeNHjbRc() >> 32)) - fMo79toPx0680j_5) - layoutNodeDrawScope.mo79toPx0680j_4(paddingValues.mo108calculateRightPaddingu2uoSUM(layoutNodeDrawScope.getLayoutDirection()))), layoutNodeDrawScope.getLayoutDirection()) + fMo79toPx0680j_5;
                    float f2 = fIntBitsToFloat / 2.0f;
                    float f3 = fAlign + f2;
                    float f4 = (f3 - f2) - fMo79toPx0680j_4;
                    float f5 = f4 < 0.0f ? 0.0f : f4;
                    float f6 = f3 + f2 + fMo79toPx0680j_4;
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (canvasDrawScope.mo407getSizeNHjbRc() >> 32));
                    float f7 = f6 > fIntBitsToFloat2 ? fIntBitsToFloat2 : f6;
                    float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j10 & 4294967295L));
                    float f8 = (-fIntBitsToFloat3) / 2.0f;
                    float f9 = fIntBitsToFloat3 / 2.0f;
                    EmojiProcessor emojiProcessor = canvasDrawScope.drawContext;
                    long jM644getSizeNHjbRc = emojiProcessor.m644getSizeNHjbRc();
                    emojiProcessor.getCanvas().save();
                    try {
                        ((EmojiProcessor) ((LruHashMap) emojiProcessor.mSpanFactory).map).getCanvas().mo325clipRectN_I0leg(f5, f8, f7, f9, 0);
                        layoutNodeDrawScope.drawContent();
                    } finally {
                        ObjectListKt$$ExternalSyntheticOutline0.m(emojiProcessor, jM644getSizeNHjbRc);
                    }
                } else {
                    layoutNodeDrawScope.drawContent();
                }
                return unit;
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                String str9 = (String) this.f$1;
                CoroutineScope coroutineScope3 = (CoroutineScope) this.f$0;
                TooltipStateImpl tooltipStateImpl = (TooltipStateImpl) this.f$2;
                Recomposer$$ExternalSyntheticLambda6 recomposer$$ExternalSyntheticLambda8 = new Recomposer$$ExternalSyntheticLambda6((byte) 16);
                recomposer$$ExternalSyntheticLambda8.f$0 = coroutineScope3;
                recomposer$$ExternalSyntheticLambda8.f$1 = tooltipStateImpl;
                VarHandle.storeStoreFence();
                KProperty[] kPropertyArr = SemanticsPropertiesKt.$$delegatedProperties;
                ((SemanticsPropertyReceiver) obj).set(SemanticsActions.OnLongClick, new AccessibilityAction(str9, recomposer$$ExternalSyntheticLambda8));
                return unit;
            case 13:
                MeasureScope measureScope = (MeasureScope) this.f$0;
                DraggableAnchorsNode draggableAnchorsNode = (DraggableAnchorsNode) this.f$1;
                Placeable placeable = (Placeable) this.f$2;
                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                boolean zIsLookingAhead = measureScope.isLookingAhead();
                AnchoredDraggableState anchoredDraggableState = draggableAnchorsNode.state;
                float fPositionOf = zIsLookingAhead ? anchoredDraggableState.getAnchors().positionOf(draggableAnchorsNode.state.targetValue$delegate.getValue()) : anchoredDraggableState.requireOffset();
                Orientation orientation = draggableAnchorsNode.orientation;
                float f10 = orientation == Orientation.Horizontal ? fPositionOf : 0.0f;
                float f11 = orientation == Orientation.Vertical ? fPositionOf : 0.0f;
                placementScope.motionFrameOfReferencePlacement = true;
                Placeable.PlacementScope.place$default(placementScope, placeable, MathKt.roundToInt(f10), MathKt.roundToInt(f11));
                placementScope.motionFrameOfReferencePlacement = false;
                return unit;
            case 14:
                SaveableStateHolderImpl saveableStateHolderImpl = (SaveableStateHolderImpl) this.f$0;
                Object obj3 = this.f$1;
                SaveableStateRegistryWrapper saveableStateRegistryWrapper = (SaveableStateRegistryWrapper) this.f$2;
                MutableScatterMap mutableScatterMap = saveableStateHolderImpl.registries;
                if (mutableScatterMap.contains(obj3)) {
                    ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m("Key ", obj3, " was used multiple times ");
                    return null;
                }
                saveableStateHolderImpl.savedStates.remove(obj3);
                mutableScatterMap.set(obj3, saveableStateRegistryWrapper);
                AnimatedContentKt$AnimatedContent$6$1$5$1$1$invoke$$inlined$onDispose$1 animatedContentKt$AnimatedContent$6$1$5$1$1$invoke$$inlined$onDispose$1 = new AnimatedContentKt$AnimatedContent$6$1$5$1$1$invoke$$inlined$onDispose$1(b7);
                animatedContentKt$AnimatedContent$6$1$5$1$1$invoke$$inlined$onDispose$1.$currentlyVisible$inlined = saveableStateHolderImpl;
                animatedContentKt$AnimatedContent$6$1$5$1$1$invoke$$inlined$onDispose$1.$stateForContent$inlined = obj3;
                animatedContentKt$AnimatedContent$6$1$5$1$1$invoke$$inlined$onDispose$1.$rootScope$inlined = saveableStateRegistryWrapper;
                VarHandle.storeStoreFence();
                return animatedContentKt$AnimatedContent$6$1$5$1$1$invoke$$inlined$onDispose$1;
            case 15:
                LifecycleOwner lifecycleOwner = (LifecycleOwner) this.f$0;
                Lifecycle.Event event = (Lifecycle.Event) this.f$1;
                MutableState mutableState2 = (MutableState) this.f$2;
                MenuHostHelper$$ExternalSyntheticLambda0 menuHostHelper$$ExternalSyntheticLambda0 = new MenuHostHelper$$ExternalSyntheticLambda0(b7);
                menuHostHelper$$ExternalSyntheticLambda0.f$0 = event;
                menuHostHelper$$ExternalSyntheticLambda0.f$1 = mutableState2;
                VarHandle.storeStoreFence();
                lifecycleOwner.getLifecycle().addObserver(menuHostHelper$$ExternalSyntheticLambda0);
                MainActivityKt$App$lambda$33$lambda$32$$inlined$onDispose$1 mainActivityKt$App$lambda$33$lambda$32$$inlined$onDispose$1 = new MainActivityKt$App$lambda$33$lambda$32$$inlined$onDispose$1(b5);
                mainActivityKt$App$lambda$33$lambda$32$$inlined$onDispose$1.$context$inlined = lifecycleOwner;
                mainActivityKt$App$lambda$33$lambda$32$$inlined$onDispose$1.$observer$inlined = menuHostHelper$$ExternalSyntheticLambda0;
                VarHandle.storeStoreFence();
                return mainActivityKt$App$lambda$33$lambda$32$$inlined$onDispose$1;
            case 16:
                ?? r5 = (Handler) this.f$0;
                WorkflowState workflowState = (WorkflowState) this.f$1;
                MutableState mutableState3 = (MutableState) this.f$2;
                DiscoveredAdbPorts discoveredAdbPorts = (DiscoveredAdbPorts) obj;
                discoveredAdbPorts.getClass();
                RemoteLabUiKt$$ExternalSyntheticLambda47 remoteLabUiKt$$ExternalSyntheticLambda47 = new RemoteLabUiKt$$ExternalSyntheticLambda47(r14 == true ? 1 : 0);
                remoteLabUiKt$$ExternalSyntheticLambda47.f$0 = discoveredAdbPorts;
                remoteLabUiKt$$ExternalSyntheticLambda47.f$1 = workflowState;
                remoteLabUiKt$$ExternalSyntheticLambda47.f$2 = mutableState3;
                VarHandle.storeStoreFence();
                r5.post(remoteLabUiKt$$ExternalSyntheticLambda47);
                return unit;
            case 17:
                String str10 = (String) this.f$1;
                SoftwareKeyboardController softwareKeyboardController = (SoftwareKeyboardController) this.f$0;
                ?? r6 = (Function2) this.f$2;
                String str11 = (String) obj;
                str11.getClass();
                Regex regex = RemoteLabProtocol.DEEP_LINK_CODE_REGEX;
                Pair pairFilterCodeChars = RemoteLabProtocol.filterCodeChars(str11);
                String str12 = (String) pairFilterCodeChars.first;
                Boolean bool = (Boolean) pairFilterCodeChars.second;
                bool.getClass();
                if (str10.length() < 8 && str12.length() == 8 && softwareKeyboardController != null) {
                    ((DelegatingSoftwareKeyboardController) softwareKeyboardController).hide();
                }
                r6.invoke(str12, bool);
                return unit;
            case 18:
                Function1 function2 = (Function1) this.f$0;
                String str13 = (String) this.f$1;
                ServiceClient$$ExternalSyntheticLambda11 serviceClient$$ExternalSyntheticLambda11 = (ServiceClient$$ExternalSyntheticLambda11) this.f$2;
                IShellBridge iShellBridge = (IShellBridge) obj;
                iShellBridge.getClass();
                if (Intrinsics.areEqual(function2.invoke(iShellBridge), str13)) {
                    serviceClient$$ExternalSyntheticLambda11.invoke(iShellBridge);
                    return unit;
                }
                Util$$ExternalSyntheticLambda2.m$1("Device binding changed after reconnect");
                return null;
            case 19:
                return invoke$com$xuannguyen$cmtoppo$service$ServiceClient$$ExternalSyntheticLambda17(obj);
            default:
                String str14 = (String) this.f$1;
                SoftwareKeyboardController softwareKeyboardController2 = (SoftwareKeyboardController) this.f$0;
                ?? r7 = (Function1) this.f$2;
                String str15 = (String) obj;
                str15.getClass();
                StringBuilder sb = new StringBuilder();
                int length3 = str15.length();
                for (int i7 = 0; i7 < length3; i7++) {
                    char cCharAt = str15.charAt(i7);
                    if (Character.isDigit(cCharAt)) {
                        sb.append(cCharAt);
                    }
                }
                String strTake = StringsKt.take(6, sb.toString());
                if (str14.length() < 6 && strTake.length() == 6 && softwareKeyboardController2 != null) {
                    ((DelegatingSoftwareKeyboardController) softwareKeyboardController2).hide();
                }
                r7.invoke(strTake);
                return unit;
        }
    }
}
