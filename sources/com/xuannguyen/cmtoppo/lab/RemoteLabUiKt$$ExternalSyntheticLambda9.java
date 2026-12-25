package com.xuannguyen.cmtoppo.lab;

import android.content.Context;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import com.xuannguyen.cmtoppo.ui.WorkflowState;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RemoteLabUiKt$$ExternalSyntheticLambda9 implements Function2 {
    public /* synthetic */ RemoteLabState f$0;
    public /* synthetic */ WorkflowState f$1;
    public /* synthetic */ MutableState f$10;
    public /* synthetic */ Integer f$11;
    public /* synthetic */ String f$12;
    public /* synthetic */ MutableState f$13;
    public /* synthetic */ MutableState f$14;
    public /* synthetic */ MutableState f$15;
    public /* synthetic */ MutableState f$16;
    public /* synthetic */ MutableState f$17;
    public /* synthetic */ MutableState f$18;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ String f$4;
    public /* synthetic */ Function1 f$5;
    public /* synthetic */ Context f$6;
    public /* synthetic */ ManagedActivityResultLauncher f$7;
    public /* synthetic */ SoftwareKeyboardController f$8;
    public /* synthetic */ MutableState f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object obj3;
        Object obj4;
        RemoteLabState remoteLabState = this.f$0;
        WorkflowState workflowState = this.f$1;
        boolean z = this.f$2;
        boolean z2 = this.f$3;
        String str = this.f$4;
        Function1 function1 = this.f$5;
        Context context = this.f$6;
        ManagedActivityResultLauncher managedActivityResultLauncher = this.f$7;
        SoftwareKeyboardController softwareKeyboardController = this.f$8;
        MutableState mutableState = this.f$9;
        MutableState mutableState2 = this.f$10;
        Integer num = this.f$11;
        String str2 = this.f$12;
        MutableState mutableState3 = this.f$13;
        MutableState mutableState4 = this.f$14;
        MutableState mutableState5 = this.f$15;
        MutableState mutableState6 = this.f$16;
        MutableState mutableState7 = this.f$17;
        MutableState mutableState8 = this.f$18;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        ComposerImpl composerImpl = (ComposerImpl) composer;
        if (composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            boolean zBooleanValue = ((Boolean) mutableState4.getValue()).booleanValue();
            boolean zBooleanValue2 = ((Boolean) mutableState5.getValue()).booleanValue();
            boolean zBooleanValue3 = ((Boolean) mutableState6.getValue()).booleanValue();
            boolean z3 = str != null;
            boolean zChanged = composerImpl.changed(function1);
            Object objRememberedValue = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
            if (zChanged || objRememberedValue == neverEqualPolicy) {
                RemoteLabUiKt$$ExternalSyntheticLambda22 remoteLabUiKt$$ExternalSyntheticLambda22 = new RemoteLabUiKt$$ExternalSyntheticLambda22((byte) 0);
                remoteLabUiKt$$ExternalSyntheticLambda22.f$0 = function1;
                VarHandle.storeStoreFence();
                composerImpl.updateRememberedValue(remoteLabUiKt$$ExternalSyntheticLambda22);
                obj3 = remoteLabUiKt$$ExternalSyntheticLambda22;
            } else {
                obj3 = objRememberedValue;
            }
            Function0 function0 = (Function0) obj3;
            boolean zChangedInstance = composerImpl.changedInstance(context) | composerImpl.changedInstance(managedActivityResultLauncher);
            Object objRememberedValue2 = composerImpl.rememberedValue();
            Object obj5 = objRememberedValue2;
            if (zChangedInstance || objRememberedValue2 == neverEqualPolicy) {
                RemoteLabUiKt$$ExternalSyntheticLambda23 remoteLabUiKt$$ExternalSyntheticLambda23 = new RemoteLabUiKt$$ExternalSyntheticLambda23((byte) 0);
                remoteLabUiKt$$ExternalSyntheticLambda23.f$0 = context;
                remoteLabUiKt$$ExternalSyntheticLambda23.f$1 = managedActivityResultLauncher;
                remoteLabUiKt$$ExternalSyntheticLambda23.f$2 = mutableState4;
                remoteLabUiKt$$ExternalSyntheticLambda23.f$3 = mutableState7;
                VarHandle.storeStoreFence();
                composerImpl.updateRememberedValue(remoteLabUiKt$$ExternalSyntheticLambda23);
                obj5 = remoteLabUiKt$$ExternalSyntheticLambda23;
            }
            Function0 function2 = (Function0) obj5;
            boolean zChangedInstance2 = composerImpl.changedInstance(context) | composerImpl.changedInstance(managedActivityResultLauncher) | composerImpl.changed(function1);
            Object objRememberedValue3 = composerImpl.rememberedValue();
            Object obj6 = objRememberedValue3;
            if (zChangedInstance2 || objRememberedValue3 == neverEqualPolicy) {
                RemoteLabUiKt$$ExternalSyntheticLambda24 remoteLabUiKt$$ExternalSyntheticLambda24 = new RemoteLabUiKt$$ExternalSyntheticLambda24((byte) 0);
                remoteLabUiKt$$ExternalSyntheticLambda24.f$0 = context;
                remoteLabUiKt$$ExternalSyntheticLambda24.f$1 = function1;
                remoteLabUiKt$$ExternalSyntheticLambda24.f$2 = mutableState8;
                remoteLabUiKt$$ExternalSyntheticLambda24.f$3 = managedActivityResultLauncher;
                remoteLabUiKt$$ExternalSyntheticLambda24.f$4 = mutableState4;
                remoteLabUiKt$$ExternalSyntheticLambda24.f$5 = mutableState7;
                VarHandle.storeStoreFence();
                composerImpl.updateRememberedValue(remoteLabUiKt$$ExternalSyntheticLambda24);
                obj6 = remoteLabUiKt$$ExternalSyntheticLambda24;
            }
            Function0 function3 = (Function0) obj6;
            boolean zChanged2 = composerImpl.changed(function1);
            Object objRememberedValue4 = composerImpl.rememberedValue();
            Object obj7 = objRememberedValue4;
            if (zChanged2 || objRememberedValue4 == neverEqualPolicy) {
                RemoteLabUiKt$$ExternalSyntheticLambda22 remoteLabUiKt$$ExternalSyntheticLambda25 = new RemoteLabUiKt$$ExternalSyntheticLambda22((byte) 1);
                remoteLabUiKt$$ExternalSyntheticLambda25.f$0 = function1;
                VarHandle.storeStoreFence();
                composerImpl.updateRememberedValue(remoteLabUiKt$$ExternalSyntheticLambda25);
                obj7 = remoteLabUiKt$$ExternalSyntheticLambda25;
            }
            Function0 function4 = (Function0) obj7;
            boolean zChanged3 = composerImpl.changed(function1);
            Object objRememberedValue5 = composerImpl.rememberedValue();
            if (zChanged3 || objRememberedValue5 == neverEqualPolicy) {
                RemoteLabUiKt$$ExternalSyntheticLambda22 remoteLabUiKt$$ExternalSyntheticLambda26 = new RemoteLabUiKt$$ExternalSyntheticLambda22((byte) 2);
                remoteLabUiKt$$ExternalSyntheticLambda26.f$0 = function1;
                VarHandle.storeStoreFence();
                composerImpl.updateRememberedValue(remoteLabUiKt$$ExternalSyntheticLambda26);
                obj4 = remoteLabUiKt$$ExternalSyntheticLambda26;
            } else {
                obj4 = objRememberedValue5;
            }
            Function0 function5 = (Function0) obj4;
            boolean zChanged4 = composerImpl.changed(str) | composerImpl.changedInstance(context) | composerImpl.changedInstance(managedActivityResultLauncher) | composerImpl.changed(softwareKeyboardController) | composerImpl.changed(mutableState) | composerImpl.changed(mutableState2) | composerImpl.changed(num) | composerImpl.changed(str2) | composerImpl.changed(mutableState3);
            Object objRememberedValue6 = composerImpl.rememberedValue();
            Object obj8 = objRememberedValue6;
            if (zChanged4 || objRememberedValue6 == neverEqualPolicy) {
                RemoteLabUiKt$$ExternalSyntheticLambda27 remoteLabUiKt$$ExternalSyntheticLambda27 = new RemoteLabUiKt$$ExternalSyntheticLambda27((byte) 0);
                remoteLabUiKt$$ExternalSyntheticLambda27.f$0 = str;
                remoteLabUiKt$$ExternalSyntheticLambda27.f$1 = context;
                remoteLabUiKt$$ExternalSyntheticLambda27.f$2 = softwareKeyboardController;
                remoteLabUiKt$$ExternalSyntheticLambda27.f$3 = num;
                remoteLabUiKt$$ExternalSyntheticLambda27.f$4 = str2;
                remoteLabUiKt$$ExternalSyntheticLambda27.f$5 = managedActivityResultLauncher;
                remoteLabUiKt$$ExternalSyntheticLambda27.f$6 = mutableState4;
                remoteLabUiKt$$ExternalSyntheticLambda27.f$7 = mutableState7;
                remoteLabUiKt$$ExternalSyntheticLambda27.f$8 = mutableState;
                remoteLabUiKt$$ExternalSyntheticLambda27.f$9 = mutableState2;
                remoteLabUiKt$$ExternalSyntheticLambda27.f$10 = mutableState3;
                VarHandle.storeStoreFence();
                composerImpl.updateRememberedValue(remoteLabUiKt$$ExternalSyntheticLambda27);
                obj8 = remoteLabUiKt$$ExternalSyntheticLambda27;
            }
            Function0 function6 = (Function0) obj8;
            boolean zChangedInstance3 = composerImpl.changedInstance(context);
            Object objRememberedValue7 = composerImpl.rememberedValue();
            Object obj9 = objRememberedValue7;
            if (zChangedInstance3 || objRememberedValue7 == neverEqualPolicy) {
                RemoteLabUiKt$$ExternalSyntheticLambda2 remoteLabUiKt$$ExternalSyntheticLambda2 = new RemoteLabUiKt$$ExternalSyntheticLambda2((byte) 2);
                remoteLabUiKt$$ExternalSyntheticLambda2.f$0 = context;
                VarHandle.storeStoreFence();
                composerImpl.updateRememberedValue(remoteLabUiKt$$ExternalSyntheticLambda2);
                obj9 = remoteLabUiKt$$ExternalSyntheticLambda2;
            }
            RemoteLabUiKt.RemoteSupportBottomBar(remoteLabState, workflowState, z, zBooleanValue, zBooleanValue2, zBooleanValue3, z2, z3, function0, function2, function3, function4, function5, function6, (Function0) obj9, composerImpl, 8);
        } else {
            composerImpl.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
