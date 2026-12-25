package com.xuannguyen.cmtoppo;

import android.content.Context;
import android.view.View;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.Transition;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.foundation.layout.WindowInsetsHolder;
import androidx.compose.foundation.lazy.layout.LazySaveableStateHolder;
import androidx.compose.foundation.text.TextLinkScope;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$obtainResourceIdCache$callbacks$1$1;
import androidx.core.view.MenuHostHelper$$ExternalSyntheticLambda0;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.LifecycleOwner;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.lab.RemoteLabUiKt$$ExternalSyntheticLambda21;
import com.xuannguyen.cmtoppo.ui.UeWorkflowUiKt$$ExternalSyntheticLambda288;
import kotlin.jvm.functions.Function1;
import org.conscrypt.FileClientSessionCache;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainActivityKt$App$lambda$33$lambda$32$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ Object $context$inlined;
    public /* synthetic */ Object $observer$inlined;
    public final /* synthetic */ byte $r8$classId;

    public /* synthetic */ MainActivityKt$App$lambda$33$lambda$32$$inlined$onDispose$1(byte b) {
        this.$r8$classId = b;
    }

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                ((Context) this.$context$inlined).getContentResolver().unregisterContentObserver((MainActivityKt$App$6$1$observer$1) this.$observer$inlined);
                break;
            case 1:
                ((InfiniteTransition) this.$context$inlined)._animations.remove((InfiniteTransition.TransitionAnimationState) this.$observer$inlined);
                break;
            case 2:
                ((Transition) this.$context$inlined)._transitions.remove((Transition) this.$observer$inlined);
                break;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                Transition transition = (Transition) this.$context$inlined;
                Transition.DeferredAnimation.DeferredAnimationData deferredAnimationData = (Transition.DeferredAnimation.DeferredAnimationData) ((Transition.DeferredAnimation) this.$observer$inlined).data$delegate.getValue();
                if (deferredAnimationData != null) {
                    transition._animations.remove(deferredAnimationData.animation);
                }
                break;
            case 4:
                ((Transition) this.$context$inlined)._animations.remove((Transition.TransitionAnimationState) this.$observer$inlined);
                break;
            case 5:
                WindowInsetsHolder windowInsetsHolder = (WindowInsetsHolder) this.$context$inlined;
                View view = (View) this.$observer$inlined;
                int i = windowInsetsHolder.accessCount - 1;
                windowInsetsHolder.accessCount = i;
                if (i == 0) {
                    int i2 = ViewCompat.$r8$clinit;
                    ViewCompat.Api21Impl.setOnApplyWindowInsetsListener(view, null);
                    view.setWindowInsetsAnimationCallback(null);
                    view.removeOnAttachStateChangeListener(windowInsetsHolder.insetsListener);
                }
                break;
            case 6:
                ((LazySaveableStateHolder) this.$context$inlined).previouslyComposedKeys.plusAssign(this.$observer$inlined);
                break;
            case 7:
                MutableState mutableState = (MutableState) this.$context$inlined;
                PressInteraction.Press press = (PressInteraction.Press) mutableState.getValue();
                if (press != null) {
                    PressInteraction.Cancel cancel = new PressInteraction.Cancel(press);
                    MutableInteractionSourceImpl mutableInteractionSourceImpl = (MutableInteractionSourceImpl) this.$observer$inlined;
                    if (mutableInteractionSourceImpl != null) {
                        mutableInteractionSourceImpl.tryEmit(cancel);
                    }
                    mutableState.setValue(null);
                }
                break;
            case 8:
                ((TextLinkScope) this.$context$inlined).annotators.remove((Function1) this.$observer$inlined);
                break;
            case 9:
                ((Context) this.$context$inlined).getApplicationContext().unregisterComponentCallbacks((AndroidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1) this.$observer$inlined);
                break;
            case 10:
                ((Context) this.$context$inlined).getApplicationContext().unregisterComponentCallbacks((AndroidCompositionLocals_androidKt$obtainResourceIdCache$callbacks$1$1) this.$observer$inlined);
                break;
            case 11:
                ((LifecycleOwner) this.$context$inlined).getLifecycle().removeObserver((MenuHostHelper$$ExternalSyntheticLambda0) this.$observer$inlined);
                break;
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                ((LifecycleOwner) this.$context$inlined).getLifecycle().removeObserver((RemoteLabUiKt$$ExternalSyntheticLambda21) this.$observer$inlined);
                break;
            case 13:
                ((LifecycleOwner) this.$context$inlined).getLifecycle().removeObserver((UeWorkflowUiKt$$ExternalSyntheticLambda288) this.$observer$inlined);
                break;
            default:
                ((LifecycleOwner) this.$context$inlined).getLifecycle().removeObserver((MenuHostHelper$$ExternalSyntheticLambda0) this.$observer$inlined);
                break;
        }
    }
}
