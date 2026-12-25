package com.xuannguyen.cmtoppo.ui;

import androidx.compose.animation.core.Transition;
import androidx.compose.foundation.text.AnnotatedStringResolveInlineContentKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.text.AnnotatedString;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda170 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ int f$2;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda170(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                ChooseStepSlice chooseStepSlice = (ChooseStepSlice) this.f$0;
                Function1 function1 = (Function1) this.f$1;
                int i = this.f$2;
                ((Integer) obj2).getClass();
                WorkflowUiKt.RescueChoice(chooseStepSlice, function1, (Composer) obj, Updater.updateChangedFlags(i | 1));
                break;
            case 1:
                Transition transition = (Transition) this.f$0;
                Object obj3 = this.f$1;
                int i2 = this.f$2;
                ((Integer) obj2).intValue();
                transition.animateTo$animation_core(obj3, (Composer) obj, Updater.updateChangedFlags(i2 | 1));
                break;
            case 2:
                AnnotatedString annotatedString = (AnnotatedString) this.f$0;
                List list = (List) this.f$1;
                int i3 = this.f$2;
                ((Integer) obj2).getClass();
                AnnotatedStringResolveInlineContentKt.InlineChildren(annotatedString, list, (Composer) obj, Updater.updateChangedFlags(i3 | 1));
                break;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                ProvidedValue providedValue = (ProvidedValue) this.f$0;
                Function2 function2 = (Function2) this.f$1;
                int i4 = this.f$2;
                ((Integer) obj2).intValue();
                Updater.CompositionLocalProvider(providedValue, function2, (Composer) obj, Updater.updateChangedFlags(i4 | 1));
                break;
            case 4:
                ProvidedValue[] providedValueArr = (ProvidedValue[]) this.f$0;
                Function2 function3 = (Function2) this.f$1;
                int i5 = this.f$2;
                ((Integer) obj2).getClass();
                Updater.CompositionLocalProvider(providedValueArr, function3, (Composer) obj, Updater.updateChangedFlags(i5 | 1));
                break;
            case 5:
                ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) this.f$0;
                Object obj4 = this.f$1;
                int i6 = this.f$2;
                ((Integer) obj2).getClass();
                composableLambdaImpl.invoke(obj4, (Composer) obj, Updater.updateChangedFlags(i6) | 1);
                break;
            case 6:
                WorkflowState workflowState = (WorkflowState) this.f$0;
                Function0 function0 = (Function0) this.f$1;
                int i7 = this.f$2;
                ((Integer) obj2).getClass();
                UeWorkflowUiKt.UeVivoRfCmtHistoryCheckCard(workflowState, function0, (Composer) obj, Updater.updateChangedFlags(i7 | 1));
                break;
            case 7:
                WorkflowState workflowState2 = (WorkflowState) this.f$0;
                Journey journey = (Journey) this.f$1;
                int i8 = this.f$2;
                ((Integer) obj2).getClass();
                WorkflowUiKt.StepProgress(workflowState2, journey, (Composer) obj, Updater.updateChangedFlags(i8 | 1));
                break;
            case 8:
                RepairStepSlice repairStepSlice = (RepairStepSlice) this.f$0;
                Function1 function4 = (Function1) this.f$1;
                int i9 = this.f$2;
                ((Integer) obj2).intValue();
                WorkflowUiKt.EngineSupportCard(repairStepSlice, function4, (Composer) obj, Updater.updateChangedFlags(i9 | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                WorkflowUiKt.FlashPhaseList((FlashStepSlice) this.f$0, (List) this.f$1, this.f$2, (Composer) obj, Updater.updateChangedFlags(1));
                break;
        }
        return unit;
    }
}
