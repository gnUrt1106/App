package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.layout.Arrangement$Horizontal;
import androidx.compose.foundation.layout.Arrangement$Vertical;
import androidx.compose.foundation.layout.FlowRowOverflow;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda185 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ Object f$4;
    public /* synthetic */ Object f$5;
    public /* synthetic */ Object f$6;
    public /* synthetic */ Object f$8;
    public /* synthetic */ Object f$9;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda185(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws CloneNotSupportedException {
        Object obj3;
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                WorkflowState workflowState = (WorkflowState) this.f$1;
                int i = this.f$2;
                Function1 function1 = (Function1) this.f$4;
                Function1 function2 = (Function1) this.f$5;
                MutableState mutableState = (MutableState) this.f$6;
                ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = (ParcelableSnapshotMutableIntState) this.f$8;
                MutableState mutableState2 = (MutableState) this.f$9;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    composerImpl.startReplaceGroup(-2129634528);
                    int intValue = parcelableSnapshotMutableIntState.getIntValue();
                    Object objRememberedValue = composerImpl.rememberedValue();
                    NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                    if (objRememberedValue == neverEqualPolicy) {
                        obj3 = objRememberedValue;
                        WorkflowUiKt$$ExternalSyntheticLambda94 workflowUiKt$$ExternalSyntheticLambda94 = new WorkflowUiKt$$ExternalSyntheticLambda94((byte) 28);
                        workflowUiKt$$ExternalSyntheticLambda94.f$0 = mutableState2;
                        VarHandle.storeStoreFence();
                        composerImpl.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda94);
                        obj3 = workflowUiKt$$ExternalSyntheticLambda94;
                    }
                    obj3 = objRememberedValue;
                    Function1 function3 = (Function1) obj3;
                    boolean zChanged = composerImpl.changed(mutableState);
                    Object objRememberedValue2 = composerImpl.rememberedValue();
                    Object obj4 = objRememberedValue2;
                    if (zChanged || objRememberedValue2 == neverEqualPolicy) {
                        WorkflowUiKt$$ExternalSyntheticLambda33 workflowUiKt$$ExternalSyntheticLambda33 = new WorkflowUiKt$$ExternalSyntheticLambda33((byte) 26);
                        workflowUiKt$$ExternalSyntheticLambda33.f$0 = mutableState;
                        VarHandle.storeStoreFence();
                        composerImpl.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda33);
                        obj4 = workflowUiKt$$ExternalSyntheticLambda33;
                    }
                    UeWorkflowUiKt.UeActivationCard(workflowState, i, function1, function2, intValue, function3, (Function0) obj4, composerImpl, 1572864);
                    composerImpl.end(false);
                }
                break;
            case 1:
                Modifier modifier = (Modifier) this.f$1;
                Arrangement$Horizontal arrangement$Horizontal = (Arrangement$Horizontal) this.f$4;
                Arrangement$Vertical arrangement$Vertical = (Arrangement$Vertical) this.f$5;
                BiasAlignment.Vertical vertical = (BiasAlignment.Vertical) this.f$6;
                FlowRowOverflow flowRowOverflow = (FlowRowOverflow) this.f$9;
                ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) this.f$8;
                int i2 = this.f$2;
                ((Integer) obj2).getClass();
                OffsetKt.FlowRow(modifier, arrangement$Horizontal, arrangement$Vertical, vertical, flowRowOverflow, composableLambdaImpl, (Composer) obj, Updater.updateChangedFlags(i2 | 1));
                break;
            default:
                ComposableLambdaImpl composableLambdaImpl2 = (ComposableLambdaImpl) this.f$1;
                Object obj5 = this.f$4;
                Boolean bool = (Boolean) this.f$5;
                Object obj6 = this.f$6;
                Object obj7 = this.f$9;
                Object obj8 = this.f$8;
                int i3 = this.f$2;
                ((Integer) obj2).getClass();
                composableLambdaImpl2.invoke(obj5, bool, obj6, obj7, obj8, (Composer) obj, Updater.updateChangedFlags(i3) | 1);
                break;
        }
        return unit;
    }
}
