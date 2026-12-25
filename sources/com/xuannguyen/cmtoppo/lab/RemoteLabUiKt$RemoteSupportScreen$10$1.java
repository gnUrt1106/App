package com.xuannguyen.cmtoppo.lab;

import android.content.Context;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ViewModelKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RemoteLabUiKt$RemoteSupportScreen$10$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ MutableState $autoResumeAfterReboot$delegate;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ Integer $effectiveConnectPort;
    public final /* synthetic */ String $formattedCode;
    public final /* synthetic */ boolean $inStep2;
    public final /* synthetic */ SoftwareKeyboardController $keyboardController;
    public final /* synthetic */ MutableState $lastAutoSubmittedCode$delegate;
    public final /* synthetic */ LifecycleOwner $lifecycleOwner;
    public final /* synthetic */ MutableState $localNetworkGranted$delegate;
    public final /* synthetic */ MutableState $manualConnectPort$delegate;
    public final /* synthetic */ String $normalizedCode;
    public final /* synthetic */ MutableState $notificationsGranted$delegate;
    public final /* synthetic */ ManagedActivityResultLauncher $permissionLauncher;
    public final /* synthetic */ RemoteLabState $state;
    public boolean label;

    /* JADX INFO: renamed from: com.xuannguyen.cmtoppo.lab.RemoteLabUiKt$RemoteSupportScreen$10$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public final /* synthetic */ MutableState $autoResumeAfterReboot$delegate;
        public final /* synthetic */ Context $context;
        public final /* synthetic */ Integer $effectiveConnectPort;
        public final /* synthetic */ String $formattedCode;
        public final /* synthetic */ boolean $inStep2;
        public final /* synthetic */ SoftwareKeyboardController $keyboardController;
        public final /* synthetic */ MutableState $lastAutoSubmittedCode$delegate;
        public final /* synthetic */ LifecycleOwner $lifecycleOwner;
        public final /* synthetic */ MutableState $localNetworkGranted$delegate;
        public final /* synthetic */ MutableState $manualConnectPort$delegate;
        public final /* synthetic */ String $normalizedCode;
        public final /* synthetic */ MutableState $notificationsGranted$delegate;
        public final /* synthetic */ ManagedActivityResultLauncher $permissionLauncher;
        public final /* synthetic */ RemoteLabState $state;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Context context, ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, SoftwareKeyboardController softwareKeyboardController, LifecycleOwner lifecycleOwner, RemoteLabState remoteLabState, Integer num, String str, String str2, Continuation continuation, boolean z) {
            super(2, continuation);
            this.$inStep2 = z;
            this.$state = remoteLabState;
            this.$normalizedCode = str;
            this.$lifecycleOwner = lifecycleOwner;
            this.$lastAutoSubmittedCode$delegate = mutableState;
            this.$context = context;
            this.$keyboardController = softwareKeyboardController;
            this.$effectiveConnectPort = num;
            this.$formattedCode = str2;
            this.$permissionLauncher = managedActivityResultLauncher;
            this.$localNetworkGranted$delegate = mutableState2;
            this.$notificationsGranted$delegate = mutableState3;
            this.$manualConnectPort$delegate = mutableState4;
            this.$autoResumeAfterReboot$delegate = mutableState5;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$context, this.$permissionLauncher, this.$lastAutoSubmittedCode$delegate, this.$localNetworkGranted$delegate, this.$notificationsGranted$delegate, this.$manualConnectPort$delegate, this.$autoResumeAfterReboot$delegate, this.$keyboardController, this.$lifecycleOwner, this.$state, this.$effectiveConnectPort, this.$normalizedCode, this.$formattedCode, continuation, this.$inStep2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) throws Exception {
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            String str;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            ResultKt.throwOnFailure(obj);
            if (this.$inStep2 && !this.$state.getActive() && (str = this.$normalizedCode) != null && !str.equals((String) this.$lastAutoSubmittedCode$delegate.getValue()) && ((LifecycleRegistry) this.$lifecycleOwner.getLifecycle()).state.compareTo(Lifecycle.State.RESUMED) >= 0) {
                RemoteLabUiKt.RemoteSupportScreen$startSupportSession(this.$normalizedCode, this.$context, this.$keyboardController, this.$effectiveConnectPort, this.$formattedCode, this.$permissionLauncher, this.$localNetworkGranted$delegate, this.$notificationsGranted$delegate, this.$lastAutoSubmittedCode$delegate, this.$manualConnectPort$delegate, this.$autoResumeAfterReboot$delegate);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteLabUiKt$RemoteSupportScreen$10$1(Context context, ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, SoftwareKeyboardController softwareKeyboardController, LifecycleOwner lifecycleOwner, RemoteLabState remoteLabState, Integer num, String str, String str2, Continuation continuation, boolean z) {
        super(2, continuation);
        this.$lifecycleOwner = lifecycleOwner;
        this.$inStep2 = z;
        this.$state = remoteLabState;
        this.$normalizedCode = str;
        this.$lastAutoSubmittedCode$delegate = mutableState;
        this.$context = context;
        this.$keyboardController = softwareKeyboardController;
        this.$effectiveConnectPort = num;
        this.$formattedCode = str2;
        this.$permissionLauncher = managedActivityResultLauncher;
        this.$localNetworkGranted$delegate = mutableState2;
        this.$notificationsGranted$delegate = mutableState3;
        this.$manualConnectPort$delegate = mutableState4;
        this.$autoResumeAfterReboot$delegate = mutableState5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new RemoteLabUiKt$RemoteSupportScreen$10$1(this.$context, this.$permissionLauncher, this.$lastAutoSubmittedCode$delegate, this.$localNetworkGranted$delegate, this.$notificationsGranted$delegate, this.$manualConnectPort$delegate, this.$autoResumeAfterReboot$delegate, this.$keyboardController, this.$lifecycleOwner, this.$state, this.$effectiveConnectPort, this.$normalizedCode, this.$formattedCode, continuation, this.$inStep2);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RemoteLabUiKt$RemoteSupportScreen$10$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        boolean z = this.label;
        if (!z) {
            ResultKt.throwOnFailure(obj);
            Lifecycle lifecycle = this.$lifecycleOwner.getLifecycle();
            Lifecycle.State state = Lifecycle.State.DESTROYED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$context, this.$permissionLauncher, this.$lastAutoSubmittedCode$delegate, this.$localNetworkGranted$delegate, this.$notificationsGranted$delegate, this.$manualConnectPort$delegate, this.$autoResumeAfterReboot$delegate, this.$keyboardController, this.$lifecycleOwner, this.$state, this.$effectiveConnectPort, this.$normalizedCode, this.$formattedCode, null, this.$inStep2);
            this.label = true;
            if (ViewModelKt.repeatOnLifecycle(lifecycle, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (!z) {
                Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
