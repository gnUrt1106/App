package com.xuannguyen.cmtoppo.lab;

import android.content.Context;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.MutableState;
import androidx.lifecycle.LifecycleOwner;
import com.xuannguyen.cmtoppo.MainActivityKt$App$lambda$33$lambda$32$$inlined$onDispose$1;
import com.xuannguyen.cmtoppo.ui.WorkflowState;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RemoteLabUiKt$$ExternalSyntheticLambda19 implements Function1 {
    public /* synthetic */ LifecycleOwner f$0;
    public /* synthetic */ Context f$1;
    public /* synthetic */ CoroutineScope f$2;
    public /* synthetic */ MutableState f$3;
    public /* synthetic */ MutableState f$4;
    public /* synthetic */ MutableState f$5;
    public /* synthetic */ MutableState f$6;
    public /* synthetic */ MutableState f$7;
    public /* synthetic */ WorkflowState f$8;
    public /* synthetic */ MutableState f$9;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LifecycleOwner lifecycleOwner = this.f$0;
        Context context = this.f$1;
        CoroutineScope coroutineScope = this.f$2;
        MutableState mutableState = this.f$3;
        MutableState mutableState2 = this.f$4;
        MutableState mutableState3 = this.f$5;
        MutableState mutableState4 = this.f$6;
        MutableState mutableState5 = this.f$7;
        WorkflowState workflowState = this.f$8;
        MutableState mutableState6 = this.f$9;
        ((DisposableEffectScope) obj).getClass();
        RemoteLabUiKt$$ExternalSyntheticLambda21 remoteLabUiKt$$ExternalSyntheticLambda21 = new RemoteLabUiKt$$ExternalSyntheticLambda21();
        remoteLabUiKt$$ExternalSyntheticLambda21.f$0 = context;
        remoteLabUiKt$$ExternalSyntheticLambda21.f$1 = coroutineScope;
        remoteLabUiKt$$ExternalSyntheticLambda21.f$2 = mutableState;
        remoteLabUiKt$$ExternalSyntheticLambda21.f$3 = mutableState2;
        remoteLabUiKt$$ExternalSyntheticLambda21.f$4 = mutableState3;
        remoteLabUiKt$$ExternalSyntheticLambda21.f$5 = mutableState4;
        remoteLabUiKt$$ExternalSyntheticLambda21.f$6 = mutableState5;
        remoteLabUiKt$$ExternalSyntheticLambda21.f$7 = workflowState;
        remoteLabUiKt$$ExternalSyntheticLambda21.f$8 = mutableState6;
        VarHandle.storeStoreFence();
        lifecycleOwner.getLifecycle().addObserver(remoteLabUiKt$$ExternalSyntheticLambda21);
        MainActivityKt$App$lambda$33$lambda$32$$inlined$onDispose$1 mainActivityKt$App$lambda$33$lambda$32$$inlined$onDispose$1 = new MainActivityKt$App$lambda$33$lambda$32$$inlined$onDispose$1((byte) 12);
        mainActivityKt$App$lambda$33$lambda$32$$inlined$onDispose$1.$context$inlined = lifecycleOwner;
        mainActivityKt$App$lambda$33$lambda$32$$inlined$onDispose$1.$observer$inlined = remoteLabUiKt$$ExternalSyntheticLambda21;
        VarHandle.storeStoreFence();
        return mainActivityKt$App$lambda$33$lambda$32$$inlined$onDispose$1;
    }
}
