package com.xuannguyen.cmtoppo.ui;

import android.content.Context;
import android.graphics.Paint;
import android.os.Handler;
import androidx.activity.compose.BackHandlerKt$BackHandler$2$invoke$$inlined$onDispose$1;
import androidx.compose.animation.core.Transition$animateTo$lambda$2$0$$inlined$onDispose$1;
import androidx.compose.foundation.gestures.MouseWheelScrollingLogic;
import androidx.compose.foundation.gestures.ScrollingLogic;
import androidx.compose.foundation.lazy.LazyListIntervalContent;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter;
import androidx.compose.foundation.text.input.internal.CursorAnimationState;
import androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifierNode;
import androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.AndroidPaint;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.node.HitTestResultKt;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TextFieldValue;
import com.xuannguyen.cmtoppo.core.ShellBridge$$ExternalSyntheticLambda18;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.lab.RemoteLabAdbHelper;
import com.xuannguyen.cmtoppo.lab.RemoteLabService;
import com.xuannguyen.cmtoppo.lab.RemoteLabUiKt;
import java.io.Closeable;
import java.lang.invoke.VarHandle;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import okhttp3.MediaType;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda98 implements Function1 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ Object f$3;
    public /* synthetic */ Object f$4;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda98(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                String str = (String) this.f$0;
                WorkflowState workflowState = (WorkflowState) this.f$1;
                Function1 function1 = (Function1) this.f$2;
                Function3 function3 = (Function3) this.f$3;
                Function0 function0 = (Function0) this.f$4;
                LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) obj;
                lazyListIntervalContent.getClass();
                WorkflowUiKt$$ExternalSyntheticLambda38 workflowUiKt$$ExternalSyntheticLambda38 = new WorkflowUiKt$$ExternalSyntheticLambda38();
                workflowUiKt$$ExternalSyntheticLambda38.f$1 = str;
                workflowUiKt$$ExternalSyntheticLambda38.f$0 = workflowState;
                workflowUiKt$$ExternalSyntheticLambda38.f$2 = function1;
                workflowUiKt$$ExternalSyntheticLambda38.f$3 = function3;
                workflowUiKt$$ExternalSyntheticLambda38.f$4 = function0;
                VarHandle.storeStoreFence();
                LazyListIntervalContent.item$default(lazyListIntervalContent, null, new ComposableLambdaImpl(718626252, workflowUiKt$$ExternalSyntheticLambda38, true), 3);
                return unit;
            case 1:
                MouseWheelScrollingLogic mouseWheelScrollingLogic = (MouseWheelScrollingLogic) this.f$0;
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.f$1;
                Ref$FloatRef ref$FloatRef = (Ref$FloatRef) this.f$2;
                ScrollingLogic scrollingLogic = (ScrollingLogic) this.f$3;
                Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) this.f$4;
                float fFloatValue = ((Float) obj).floatValue();
                MouseWheelScrollingLogic.MouseWheelScrollDelta mouseWheelScrollDeltaSumOrNull = MouseWheelScrollingLogic.sumOrNull(mouseWheelScrollingLogic.channel);
                if (mouseWheelScrollDeltaSumOrNull != null) {
                    mouseWheelScrollingLogic.trackVelocity(mouseWheelScrollDeltaSumOrNull);
                    MouseWheelScrollingLogic.MouseWheelScrollDelta mouseWheelScrollDeltaPlus = ((MouseWheelScrollingLogic.MouseWheelScrollDelta) ref$ObjectRef.element).plus(mouseWheelScrollDeltaSumOrNull);
                    ref$ObjectRef.element = mouseWheelScrollDeltaPlus;
                    float fM92toSingleAxisDeltaFromAnglek4lQ0M = scrollingLogic.m92toSingleAxisDeltaFromAnglek4lQ0M(scrollingLogic.m89reverseIfNeededMKHz9U(mouseWheelScrollDeltaPlus.value));
                    ref$FloatRef.element = fM92toSingleAxisDeltaFromAnglek4lQ0M;
                    ref$BooleanRef.element = !SizeKt.isLowScrollingDelta(fM92toSingleAxisDeltaFromAnglek4lQ0M - fFloatValue);
                }
                return Boolean.valueOf(mouseWheelScrollDeltaSumOrNull != null);
            case 2:
                CursorAnimationState cursorAnimationState = (CursorAnimationState) this.f$0;
                OffsetMapping offsetMapping = (OffsetMapping) this.f$1;
                TextFieldValue textFieldValue = (TextFieldValue) this.f$2;
                LegacyTextFieldState legacyTextFieldState = (LegacyTextFieldState) this.f$3;
                SolidColor solidColor = (SolidColor) this.f$4;
                LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) obj;
                layoutNodeDrawScope.drawContent();
                CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.canvasDrawScope;
                float floatValue = cursorAnimationState.cursorAlpha$delegate.getFloatValue();
                if (floatValue != 0.0f) {
                    long j = textFieldValue.selection;
                    int i = TextRange.$r8$clinit;
                    int iOriginalToTransformed = offsetMapping.originalToTransformed((int) (j >> 32));
                    TextLayoutResultProxy layoutResult = legacyTextFieldState.getLayoutResult();
                    Rect cursorRect = layoutResult != null ? layoutResult.value.getCursorRect(iOriginalToTransformed) : new Rect(0.0f, 0.0f, 0.0f, 0.0f);
                    float fFloor = (float) Math.floor(layoutNodeDrawScope.mo79toPx0680j_4(2.0f));
                    if (fFloor < 1.0f) {
                        fFloor = 1.0f;
                    }
                    float f = fFloor / 2.0f;
                    float f2 = cursorRect.left + f;
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (canvasDrawScope.mo407getSizeNHjbRc() >> 32)) - f;
                    if (f2 > fIntBitsToFloat) {
                        f2 = fIntBitsToFloat;
                    }
                    if (f2 >= f) {
                        f = f2;
                    }
                    float fFloor2 = ((int) fFloor) % 2 == 1 ? ((float) Math.floor(f)) + 0.5f : (float) Math.rint(f);
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fFloor2)) << 32) | (((long) Float.floatToRawIntBits(cursorRect.top)) & 4294967295L);
                    long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fFloor2)) << 32) | (((long) Float.floatToRawIntBits(cursorRect.bottom)) & 4294967295L);
                    Canvas canvas = canvasDrawScope.drawParams.canvas;
                    AndroidPaint androidPaintPaint = canvasDrawScope.strokePaint;
                    if (androidPaintPaint == null) {
                        androidPaintPaint = ColorKt.Paint();
                        androidPaintPaint.m339setStylek9PVt8s(1);
                        canvasDrawScope.strokePaint = androidPaintPaint;
                    }
                    Paint paint = androidPaintPaint.internalPaint;
                    solidColor.mo343applyToPq9zytI(floatValue, canvasDrawScope.mo407getSizeNHjbRc(), androidPaintPaint);
                    if (!Intrinsics.areEqual(androidPaintPaint.internalColorFilter, null)) {
                        androidPaintPaint.setColorFilter(null);
                    }
                    if (androidPaintPaint._blendMode != 3) {
                        androidPaintPaint.m334setBlendModes9anfk8(3);
                    }
                    if (paint.getStrokeWidth() != fFloor) {
                        androidPaintPaint.setStrokeWidth(fFloor);
                    }
                    if (paint.getStrokeMiter() != 4.0f) {
                        paint.setStrokeMiter(4.0f);
                    }
                    if (androidPaintPaint.m332getStrokeCapKaPHkGw() != 0) {
                        androidPaintPaint.m337setStrokeCapBeK7IIE(0);
                    }
                    if (androidPaintPaint.m333getStrokeJoinLxFBmk8() != 0) {
                        androidPaintPaint.m338setStrokeJoinWw9F2mQ(0);
                    }
                    if (!paint.isFilterBitmap()) {
                        androidPaintPaint.m336setFilterQualityvDHp3xo(1);
                    }
                    canvas.mo330drawLineWko1d7g(jFloatToRawIntBits, jFloatToRawIntBits2, androidPaintPaint);
                }
                return unit;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                TextFieldValue textFieldValue2 = (TextFieldValue) this.f$0;
                AndroidLegacyPlatformTextInputServiceAdapter androidLegacyPlatformTextInputServiceAdapter = (AndroidLegacyPlatformTextInputServiceAdapter) this.f$1;
                ImeOptions imeOptions = (ImeOptions) this.f$3;
                ShellBridge$$ExternalSyntheticLambda18 shellBridge$$ExternalSyntheticLambda18 = (ShellBridge$$ExternalSyntheticLambda18) this.f$4;
                Function1 function2 = (Function1) this.f$2;
                LegacyTextInputMethodRequest legacyTextInputMethodRequest = (LegacyTextInputMethodRequest) obj;
                LegacyAdaptingPlatformTextInputModifierNode legacyAdaptingPlatformTextInputModifierNode = androidLegacyPlatformTextInputServiceAdapter.textInputModifierNode;
                legacyTextInputMethodRequest.state = textFieldValue2;
                legacyTextInputMethodRequest.imeOptions = imeOptions;
                legacyTextInputMethodRequest.onEditCommand = shellBridge$$ExternalSyntheticLambda18;
                legacyTextInputMethodRequest.onImeActionPerformed = function2;
                legacyTextInputMethodRequest.legacyTextFieldState = legacyAdaptingPlatformTextInputModifierNode != null ? legacyAdaptingPlatformTextInputModifierNode.legacyTextFieldState : null;
                legacyTextInputMethodRequest.textFieldSelectionManager = legacyAdaptingPlatformTextInputModifierNode != null ? legacyAdaptingPlatformTextInputModifierNode.textFieldSelectionManager : null;
                legacyTextInputMethodRequest.viewConfiguration = legacyAdaptingPlatformTextInputModifierNode != null ? (ViewConfiguration) HitTestResultKt.currentValueOf(legacyAdaptingPlatformTextInputModifierNode, CompositionLocalsKt.LocalViewConfiguration) : null;
                return unit;
            case 4:
                WorkflowState workflowState2 = (WorkflowState) this.f$1;
                Context context = (Context) this.f$0;
                MutableState mutableState = (MutableState) this.f$2;
                MutableState mutableState2 = (MutableState) this.f$3;
                Handler handler = (Handler) this.f$4;
                ((DisposableEffectScope) obj).getClass();
                if (!((Boolean) mutableState.getValue()).booleanValue()) {
                    mutableState2.setValue(workflowState2.getConnectPort());
                    return new Transition$animateTo$lambda$2$0$$inlined$onDispose$1((byte) 1);
                }
                ExecutorService executorService = RemoteLabAdbHelper.nsdExecutor;
                ShellBridge$$ExternalSyntheticLambda18 shellBridge$$ExternalSyntheticLambda19 = new ShellBridge$$ExternalSyntheticLambda18((byte) 16);
                shellBridge$$ExternalSyntheticLambda19.f$0 = handler;
                shellBridge$$ExternalSyntheticLambda19.f$1 = workflowState2;
                shellBridge$$ExternalSyntheticLambda19.f$2 = mutableState2;
                VarHandle.storeStoreFence();
                Closeable closeableWatchPorts = RemoteLabAdbHelper.watchPorts(context, shellBridge$$ExternalSyntheticLambda19);
                BackHandlerKt$BackHandler$2$invoke$$inlined$onDispose$1 backHandlerKt$BackHandler$2$invoke$$inlined$onDispose$1 = new BackHandlerKt$BackHandler$2$invoke$$inlined$onDispose$1((byte) 14);
                backHandlerKt$BackHandler$2$invoke$$inlined$onDispose$1.$backCallback$inlined = closeableWatchPorts;
                VarHandle.storeStoreFence();
                return backHandlerKt$BackHandler$2$invoke$$inlined$onDispose$1;
            default:
                Context context2 = (Context) this.f$0;
                Function1 function4 = (Function1) this.f$2;
                MutableState mutableState3 = (MutableState) this.f$1;
                MutableState mutableState4 = (MutableState) this.f$3;
                MutableState mutableState5 = (MutableState) this.f$4;
                ((Map) obj).getClass();
                mutableState3.setValue(Boolean.valueOf(RemoteLabAdbHelper.hasLocalNetworkPermission(context2)));
                mutableState4.setValue(Boolean.valueOf(RemoteLabAdbHelper.hasNotificationPermission(context2)));
                if (((Boolean) mutableState3.getValue()).booleanValue()) {
                    function4.invoke(UiAction.PrepareConnection.INSTANCE);
                }
                if (((Boolean) mutableState5.getValue()).booleanValue()) {
                    mutableState5.setValue(Boolean.FALSE);
                    if (((Boolean) mutableState3.getValue()).booleanValue() && ((Boolean) mutableState4.getValue()).booleanValue()) {
                        MediaType mediaType = RemoteLabService.JSON_MEDIA;
                        RemoteLabUiKt.startPairWatch$app(context2);
                        function4.invoke(UiAction.OpenWirelessDebugging.INSTANCE);
                    }
                }
                return unit;
        }
    }
}
