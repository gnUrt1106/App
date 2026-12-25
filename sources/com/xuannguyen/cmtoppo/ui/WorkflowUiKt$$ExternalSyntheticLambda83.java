package com.xuannguyen.cmtoppo.ui;

import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentTransitionScopeImpl;
import androidx.compose.animation.ChangeSize;
import androidx.compose.animation.ContentTransform;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransitionImpl;
import androidx.compose.animation.ExitTransitionImpl;
import androidx.compose.animation.Fade;
import androidx.compose.animation.Scale;
import androidx.compose.animation.Slide;
import androidx.compose.animation.TransitionData;
import androidx.compose.animation.core.ArcSplineKt;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.animation.core.TwoWayConverterImpl;
import androidx.compose.animation.core.VisibilityThresholdsKt;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.node.NodeChainKt$fillVector$1;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.IntOffset;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineDispatcher;
import org.conscrypt.FileClientSessionCache;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda83 implements Function1 {
    public final /* synthetic */ byte $r8$classId;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda83(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.$r8$classId;
        byte b2 = 4;
        byte b3 = 3;
        byte b4 = 0;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) obj;
                animatedContentTransitionScopeImpl.getClass();
                int i = ((Journey) animatedContentTransitionScopeImpl.getTargetState()).ordinal() < ((Journey) animatedContentTransitionScopeImpl.getInitialState()).ordinal() ? -1 : 1;
                SpringSpec springSpecSpring$default = ArcSplineKt.spring$default(0.9f, 400.0f, null, 4);
                WorkflowUiKt$$ExternalSyntheticLambda143 workflowUiKt$$ExternalSyntheticLambda143 = new WorkflowUiKt$$ExternalSyntheticLambda143(b4);
                workflowUiKt$$ExternalSyntheticLambda143.f$0 = i;
                VarHandle.storeStoreFence();
                NodeChainKt$fillVector$1 nodeChainKt$fillVector$1 = new NodeChainKt$fillVector$1(workflowUiKt$$ExternalSyntheticLambda143, b3);
                TwoWayConverterImpl twoWayConverterImpl = EnterExitTransitionKt.TransformOriginVectorConverter;
                LinkedHashMap linkedHashMap = null;
                int i2 = 125;
                Fade fade = null;
                ChangeSize changeSize = null;
                Scale scale = null;
                EnterTransitionImpl enterTransitionImplPlus = new EnterTransitionImpl(new TransitionData(fade, new Slide(nodeChainKt$fillVector$1, springSpecSpring$default), changeSize, scale, linkedHashMap, i2)).plus(EnterExitTransitionKt.fadeIn$default(ArcSplineKt.tween$default(260, 60, null, 4), 2));
                TweenSpec tweenSpecTween$default = ArcSplineKt.tween$default(220, 0, null, 6);
                WorkflowUiKt$$ExternalSyntheticLambda143 workflowUiKt$$ExternalSyntheticLambda144 = new WorkflowUiKt$$ExternalSyntheticLambda143((byte) 2);
                workflowUiKt$$ExternalSyntheticLambda144.f$0 = i;
                VarHandle.storeStoreFence();
                ContentTransform contentTransform = AnimatedContentKt.togetherWith(enterTransitionImplPlus, new ExitTransitionImpl(new TransitionData(fade, new Slide(new NodeChainKt$fillVector$1(workflowUiKt$$ExternalSyntheticLambda144, (byte) 5), tweenSpecTween$default), changeSize, scale, linkedHashMap, i2)).plus(EnterExitTransitionKt.fadeOut$default(ArcSplineKt.tween$default(160, 0, null, 6), 2)));
                contentTransform.sizeTransform = AnimatedContentKt.SizeTransform$default(2);
                return contentTransform;
            case 1:
                String str = (String) obj;
                str.getClass();
                return "usdt_network_".concat(str);
            case 2:
                ((String) obj).getClass();
                return unit;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
                semanticsPropertyReceiver.getClass();
                SemanticsPropertiesKt.heading(semanticsPropertyReceiver);
                return unit;
            case 4:
                SemanticsPropertyReceiver semanticsPropertyReceiver2 = (SemanticsPropertyReceiver) obj;
                semanticsPropertyReceiver2.getClass();
                SemanticsPropertiesKt.heading(semanticsPropertyReceiver2);
                return unit;
            case 5:
                SemanticsPropertyReceiver semanticsPropertyReceiver3 = (SemanticsPropertyReceiver) obj;
                semanticsPropertyReceiver3.getClass();
                SemanticsPropertiesKt.heading(semanticsPropertyReceiver3);
                return unit;
            case 6:
                SemanticsPropertyReceiver semanticsPropertyReceiver4 = (SemanticsPropertyReceiver) obj;
                semanticsPropertyReceiver4.getClass();
                KProperty[] kPropertyArr = SemanticsPropertiesKt.$$delegatedProperties;
                semanticsPropertyReceiver4.set(SemanticsProperties.Disabled, unit);
                return unit;
            case 7:
                SemanticsPropertyReceiver semanticsPropertyReceiver5 = (SemanticsPropertyReceiver) obj;
                semanticsPropertyReceiver5.getClass();
                SemanticsPropertiesKt.heading(semanticsPropertyReceiver5);
                return unit;
            case 8:
                SemanticsPropertyReceiver semanticsPropertyReceiver6 = (SemanticsPropertyReceiver) obj;
                semanticsPropertyReceiver6.getClass();
                SemanticsPropertiesKt.heading(semanticsPropertyReceiver6);
                return unit;
            case 9:
                ((UiAction) obj).getClass();
                return unit;
            case 10:
                SemanticsPropertyReceiver semanticsPropertyReceiver7 = (SemanticsPropertyReceiver) obj;
                semanticsPropertyReceiver7.getClass();
                SemanticsPropertiesKt.heading(semanticsPropertyReceiver7);
                return unit;
            case 11:
                SemanticsPropertyReceiver semanticsPropertyReceiver8 = (SemanticsPropertyReceiver) obj;
                semanticsPropertyReceiver8.getClass();
                SemanticsPropertiesKt.heading(semanticsPropertyReceiver8);
                return unit;
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                SemanticsPropertyReceiver semanticsPropertyReceiver9 = (SemanticsPropertyReceiver) obj;
                semanticsPropertyReceiver9.getClass();
                SemanticsPropertiesKt.heading(semanticsPropertyReceiver9);
                return unit;
            case 13:
                SemanticsPropertyReceiver semanticsPropertyReceiver10 = (SemanticsPropertyReceiver) obj;
                semanticsPropertyReceiver10.getClass();
                SemanticsPropertiesKt.m530setLiveRegionhR3wRGc(semanticsPropertyReceiver10, 0);
                return unit;
            case 14:
                SemanticsPropertyReceiver semanticsPropertyReceiver11 = (SemanticsPropertyReceiver) obj;
                semanticsPropertyReceiver11.getClass();
                SemanticsPropertiesKt.m530setLiveRegionhR3wRGc(semanticsPropertyReceiver11, 0);
                return unit;
            case 15:
                ((AnimatedContentTransitionScopeImpl) obj).getClass();
                EnterTransitionImpl enterTransitionImplFadeIn$default = EnterExitTransitionKt.fadeIn$default(null, 3);
                WorkflowUiKt$$ExternalSyntheticLambda83 workflowUiKt$$ExternalSyntheticLambda83 = new WorkflowUiKt$$ExternalSyntheticLambda83((byte) 17);
                Map map = VisibilityThresholdsKt.VisibilityThresholdMap;
                return AnimatedContentKt.togetherWith(enterTransitionImplFadeIn$default.plus(new EnterTransitionImpl(new TransitionData((Fade) null, new Slide(new NodeChainKt$fillVector$1(workflowUiKt$$ExternalSyntheticLambda83, b2), ArcSplineKt.spring$default(0.0f, 400.0f, IntOffset.m614boximpl(4294967297L), 1)), (ChangeSize) null, (Scale) null, (LinkedHashMap) null, 125))), EnterExitTransitionKt.fadeOut$default(null, 3));
            case 16:
                ((DrawScope) obj).getClass();
                return unit;
            case 17:
                return Integer.valueOf(((Integer) obj).intValue() / 3);
            case 18:
                ((AnimatedContentTransitionScopeImpl) obj).getClass();
                return AnimatedContentKt.togetherWith(EnterExitTransitionKt.m13scaleInL8ZKhE$default(ArcSplineKt.spring$default(0.5f, 0.0f, null, 6), 6).plus(EnterExitTransitionKt.fadeIn$default(null, 3)), EnterExitTransitionKt.fadeOut$default(null, 3));
            case 19:
                SemanticsPropertyReceiver semanticsPropertyReceiver12 = (SemanticsPropertyReceiver) obj;
                semanticsPropertyReceiver12.getClass();
                SemanticsPropertiesKt.heading(semanticsPropertyReceiver12);
                return unit;
            case 20:
                return Boolean.valueOf(obj == null);
            default:
                CoroutineContext.Element element = (CoroutineContext.Element) obj;
                if (element instanceof CoroutineDispatcher) {
                    return (CoroutineDispatcher) element;
                }
                return null;
        }
    }
}
