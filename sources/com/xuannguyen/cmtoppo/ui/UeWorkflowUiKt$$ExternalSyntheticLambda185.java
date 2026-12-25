package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Updater;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda185 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ WorkflowState f$0;
    public /* synthetic */ RomProfile f$1;
    public /* synthetic */ Function1 f$2;

    public /* synthetic */ UeWorkflowUiKt$$ExternalSyntheticLambda185(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                ((Integer) obj2).getClass();
                UeWorkflowUiKt.UeVivoMarketRow(this.f$0, this.f$1, this.f$2, (Composer) obj, Updater.updateChangedFlags(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                UeWorkflowUiKt.UeVivoMarketRow(this.f$0, this.f$1, this.f$2, (Composer) obj, Updater.updateChangedFlags(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                UeWorkflowUiKt.UeVivoMarketRow(this.f$0, this.f$1, this.f$2, (Composer) obj, Updater.updateChangedFlags(1));
                break;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                ((Integer) obj2).getClass();
                UeWorkflowUiKt.UeVivoMarketRow(this.f$0, this.f$1, this.f$2, (Composer) obj, Updater.updateChangedFlags(1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                UeWorkflowUiKt.UeVivoRfDeepModeSelector(this.f$0, this.f$1, this.f$2, (Composer) obj, Updater.updateChangedFlags(1));
                break;
            default:
                ((Integer) obj2).getClass();
                UeWorkflowUiKt.UeVivoRfDeepModeSelector(this.f$0, this.f$1, this.f$2, (Composer) obj, Updater.updateChangedFlags(1));
                break;
        }
        return unit;
    }
}
