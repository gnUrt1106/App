package com.xuannguyen.cmtoppo.ui;

import android.content.Context;
import androidx.compose.foundation.layout.FlowRowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.internal.Thread_jvmKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.TestTagKt;
import com.xuannguyen.cmtoppo.MainViewModel$$ExternalSyntheticLambda25;
import com.xuannguyen.cmtoppo.service.ServiceReceipt;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import com.xuannguyen.cmtoppo.ui.theme.ShapeKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda338 implements Function3 {
    public /* synthetic */ MutableState f$0;
    public /* synthetic */ ServiceReceipt f$1;
    public /* synthetic */ CoroutineScope f$2;
    public /* synthetic */ Context f$3;
    public /* synthetic */ WorkflowState f$4;
    public /* synthetic */ Function1 f$5;
    public /* synthetic */ MutableState f$6;
    public /* synthetic */ MutableState f$7;
    public /* synthetic */ MutableState f$8;

    /* JADX WARN: Code duplicated, block: B:24:0x0121  */
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object obj4;
        boolean z;
        Object obj5;
        MutableState mutableState = this.f$0;
        ServiceReceipt serviceReceipt = this.f$1;
        CoroutineScope coroutineScope = this.f$2;
        Context context = this.f$3;
        WorkflowState workflowState = this.f$4;
        Function1 function1 = this.f$5;
        MutableState mutableState2 = this.f$6;
        MutableState mutableState3 = this.f$7;
        MutableState mutableState4 = this.f$8;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((FlowRowScopeInstance) obj).getClass();
        ComposerImpl composerImpl = (ComposerImpl) composer;
        if (composerImpl.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            boolean z2 = !((Boolean) mutableState2.getValue()).booleanValue();
            RoundedCornerShape roundedCornerShape = ShapeKt.ControlShape;
            long j = ColorKt.BrandContainer;
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m128heightInVpY3zN4$default(companion, 48.0f, 0.0f, 2), "qr_save_btn");
            boolean zChanged = composerImpl.changed(mutableState) | composerImpl.changedInstance(serviceReceipt) | composerImpl.changedInstance(coroutineScope) | composerImpl.changedInstance(context);
            Object objRememberedValue = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
            if (zChanged || objRememberedValue == neverEqualPolicy) {
                obj4 = objRememberedValue;
                MainViewModel$$ExternalSyntheticLambda25 mainViewModel$$ExternalSyntheticLambda25 = new MainViewModel$$ExternalSyntheticLambda25((byte) 4);
                mainViewModel$$ExternalSyntheticLambda25.f$0 = serviceReceipt;
                mainViewModel$$ExternalSyntheticLambda25.f$1 = coroutineScope;
                mainViewModel$$ExternalSyntheticLambda25.f$2 = mutableState2;
                mainViewModel$$ExternalSyntheticLambda25.f$3 = mutableState3;
                mainViewModel$$ExternalSyntheticLambda25.f$4 = mutableState;
                mainViewModel$$ExternalSyntheticLambda25.f$5 = context;
                VarHandle.storeStoreFence();
                composerImpl.updateRememberedValue(mainViewModel$$ExternalSyntheticLambda25);
                obj4 = mainViewModel$$ExternalSyntheticLambda25;
            }
            WorkflowUiKt$$ExternalSyntheticLambda45 workflowUiKt$$ExternalSyntheticLambda45 = new WorkflowUiKt$$ExternalSyntheticLambda45((byte) 4);
            workflowUiKt$$ExternalSyntheticLambda45.f$0 = mutableState2;
            VarHandle.storeStoreFence();
            SurfaceKt.m243Surfaceo_FOJdg((Function0) obj4, modifierTestTag, z2, roundedCornerShape, j, 0L, 0.0f, null, null, Thread_jvmKt.rememberComposableLambda(1565469949, workflowUiKt$$ExternalSyntheticLambda45, composerImpl), composerImpl, 24624, 992);
            if (((Long) mutableState4.getValue()) != null) {
                Long l = (Long) mutableState4.getValue();
                l.getClass();
                if (l.longValue() >= 60 || !workflowState.getCanCreateQr()) {
                    z = false;
                    composerImpl.startReplaceGroup(1257770896);
                } else {
                    composerImpl.startReplaceGroup(1648173426);
                    long j2 = ColorKt.Canvas;
                    Modifier modifierTestTag2 = TestTagKt.testTag(SizeKt.m128heightInVpY3zN4$default(companion, 48.0f, 0.0f, 2), "qr_refresh_early");
                    boolean zChanged2 = composerImpl.changed(function1);
                    Object objRememberedValue2 = composerImpl.rememberedValue();
                    if (zChanged2 || objRememberedValue2 == neverEqualPolicy) {
                        obj5 = objRememberedValue2;
                        UeWorkflowUiKt$$ExternalSyntheticLambda8 ueWorkflowUiKt$$ExternalSyntheticLambda8 = new UeWorkflowUiKt$$ExternalSyntheticLambda8((byte) 21);
                        ueWorkflowUiKt$$ExternalSyntheticLambda8.f$0 = function1;
                        VarHandle.storeStoreFence();
                        composerImpl.updateRememberedValue(ueWorkflowUiKt$$ExternalSyntheticLambda8);
                        obj5 = ueWorkflowUiKt$$ExternalSyntheticLambda8;
                    }
                    SurfaceKt.m243Surfaceo_FOJdg((Function0) obj5, modifierTestTag2, false, roundedCornerShape, j2, 0L, 0.0f, null, null, KitKt.f82lambda$974611496, composerImpl, 24624, 996);
                    z = false;
                }
            } else {
                z = false;
                composerImpl.startReplaceGroup(1257770896);
            }
            composerImpl.end(z);
        } else {
            composerImpl.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
