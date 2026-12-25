package com.xuannguyen.cmtoppo.lab;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.xuannguyen.cmtoppo.MainViewModel$checkWorker$1;
import com.xuannguyen.cmtoppo.ui.WorkflowState;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RemoteLabUiKt$$ExternalSyntheticLambda21 implements LifecycleEventObserver {
    public /* synthetic */ Context f$0;
    public /* synthetic */ CoroutineScope f$1;
    public /* synthetic */ MutableState f$2;
    public /* synthetic */ MutableState f$3;
    public /* synthetic */ MutableState f$4;
    public /* synthetic */ MutableState f$5;
    public /* synthetic */ MutableState f$6;
    public /* synthetic */ WorkflowState f$7;
    public /* synthetic */ MutableState f$8;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Context context = this.f$0;
        CoroutineScope coroutineScope = this.f$1;
        MutableState mutableState = this.f$2;
        MutableState mutableState2 = this.f$3;
        MutableState mutableState3 = this.f$4;
        MutableState mutableState4 = this.f$5;
        MutableState mutableState5 = this.f$6;
        WorkflowState workflowState = this.f$7;
        MutableState mutableState6 = this.f$8;
        if (event == Lifecycle.Event.ON_RESUME) {
            mutableState.setValue(Boolean.valueOf(RemoteLabAdbHelper.hasLocalNetworkPermission(context)));
            mutableState2.setValue(Boolean.valueOf(RemoteLabAdbHelper.hasNotificationPermission(context)));
            mutableState3.setValue(Boolean.valueOf(RemoteLabAdbHelper.hasWriteSecureSettings(context)));
            mutableState4.setValue(Boolean.valueOf(RemoteLabAdbHelper.isDeviceSecure(context)));
            mutableState5.setValue(RemoteLabUiKt.RemoteSupportScreen$readClipboardCode(context));
            DefaultScheduler defaultScheduler = Dispatchers.Default;
            DelayKt.launch$default(coroutineScope, DefaultIoScheduler.INSTANCE, new MainViewModel$checkWorker$1((Object) context, (Object) workflowState, (Object) mutableState6, (Continuation) null, (byte) 27), 2);
        }
    }
}
