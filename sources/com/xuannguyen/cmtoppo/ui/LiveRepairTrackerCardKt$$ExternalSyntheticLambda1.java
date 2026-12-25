package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Updater;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LiveRepairTrackerCardKt$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ WorkflowState f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ RepairCardDisplayMode f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ int f$6;
    public /* synthetic */ byte f$7;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ LiveRepairTrackerCardKt$$ExternalSyntheticLambda1(WorkflowState workflowState, Function1 function1, Function1 function2, boolean z, RepairCardDisplayMode repairCardDisplayMode, boolean z2, int i, int i2, byte b) {
        this.$r8$classId = b;
        this.f$0 = workflowState;
        this.f$1 = function1;
        this.f$2 = function2;
        this.f$3 = z;
        this.f$4 = repairCardDisplayMode;
        this.f$5 = z2;
        this.f$6 = i;
        this.f$7 = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                WorkflowState workflowState = this.f$0;
                Function1 function1 = this.f$1;
                Function1 function2 = this.f$2;
                boolean z = this.f$3;
                RepairCardDisplayMode repairCardDisplayMode = this.f$4;
                boolean z2 = this.f$5;
                int i = this.f$6;
                byte b2 = this.f$7;
                ((Integer) obj2).getClass();
                KitKt.LiveRepairTrackerCard(workflowState, function1, function2, z, repairCardDisplayMode, z2, (Composer) obj, Updater.updateChangedFlags(i | 1), b2);
                break;
            case 1:
                WorkflowState workflowState2 = this.f$0;
                Function1 function3 = this.f$1;
                Function1 function4 = this.f$2;
                boolean z3 = this.f$3;
                RepairCardDisplayMode repairCardDisplayMode2 = this.f$4;
                boolean z4 = this.f$5;
                int i2 = this.f$6;
                byte b3 = this.f$7;
                ((Integer) obj2).getClass();
                KitKt.LiveRepairTrackerCard(workflowState2, function3, function4, z3, repairCardDisplayMode2, z4, (Composer) obj, Updater.updateChangedFlags(i2 | 1), b3);
                break;
            case 2:
                WorkflowState workflowState3 = this.f$0;
                Function1 function5 = this.f$1;
                Function1 function6 = this.f$2;
                boolean z5 = this.f$3;
                RepairCardDisplayMode repairCardDisplayMode3 = this.f$4;
                boolean z6 = this.f$5;
                int i3 = this.f$6;
                byte b4 = this.f$7;
                ((Integer) obj2).getClass();
                KitKt.LiveRepairTrackerCard(workflowState3, function5, function6, z5, repairCardDisplayMode3, z6, (Composer) obj, Updater.updateChangedFlags(i3 | 1), b4);
                break;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                WorkflowState workflowState4 = this.f$0;
                Function1 function7 = this.f$1;
                Function1 function8 = this.f$2;
                boolean z7 = this.f$3;
                RepairCardDisplayMode repairCardDisplayMode4 = this.f$4;
                boolean z8 = this.f$5;
                int i4 = this.f$6;
                byte b5 = this.f$7;
                ((Integer) obj2).getClass();
                KitKt.LiveRepairTrackerCard(workflowState4, function7, function8, z7, repairCardDisplayMode4, z8, (Composer) obj, Updater.updateChangedFlags(i4 | 1), b5);
                break;
            default:
                WorkflowState workflowState5 = this.f$0;
                Function1 function9 = this.f$1;
                Function1 function10 = this.f$2;
                boolean z9 = this.f$3;
                RepairCardDisplayMode repairCardDisplayMode5 = this.f$4;
                boolean z10 = this.f$5;
                int i5 = this.f$6;
                byte b6 = this.f$7;
                ((Integer) obj2).getClass();
                KitKt.LiveRepairTrackerCard(workflowState5, function9, function10, z9, repairCardDisplayMode5, z10, (Composer) obj, Updater.updateChangedFlags(i5 | 1), b6);
                break;
        }
        return unit;
    }

    public /* synthetic */ LiveRepairTrackerCardKt$$ExternalSyntheticLambda1(byte b) {
        this.$r8$classId = b;
    }
}
