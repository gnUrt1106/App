package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.MutableState;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda288 implements LifecycleEventObserver {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ MutableState f$1;
    public /* synthetic */ MutableState f$2;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        boolean z = this.f$0;
        MutableState mutableState = this.f$1;
        MutableState mutableState2 = this.f$2;
        if (event == Lifecycle.Event.ON_RESUME) {
            if (((Boolean) mutableState.getValue()).booleanValue() && z) {
                mutableState2.setValue(Boolean.TRUE);
            }
            mutableState.setValue(Boolean.TRUE);
        }
    }
}
