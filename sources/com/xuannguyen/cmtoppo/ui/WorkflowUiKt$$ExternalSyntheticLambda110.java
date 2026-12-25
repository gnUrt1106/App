package com.xuannguyen.cmtoppo.ui;

import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda110 implements Function1 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ Function1 f$1;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda110(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                Function1 function1 = this.f$0;
                Function1 function2 = this.f$1;
                RomProfile romProfile = (RomProfile) obj;
                romProfile.getClass();
                function1.invoke(new JourneyEvent.PickProfile(romProfile.hash, romProfile.id, true));
                function2.invoke(romProfile);
                break;
            case 1:
                Function1 function3 = this.f$0;
                Function1 function4 = this.f$1;
                function3.invoke(obj);
                function4.invoke(obj);
                break;
            case 2:
                Function1 function5 = this.f$0;
                Function1 function6 = this.f$1;
                function5.invoke(obj);
                function6.invoke(obj);
                break;
            default:
                Function1 function7 = this.f$0;
                Function1 function8 = this.f$1;
                RomProfile romProfile2 = (RomProfile) obj;
                romProfile2.getClass();
                function7.invoke(new JourneyEvent.PickProfile(romProfile2.hash, romProfile2.id, true));
                function8.invoke(romProfile2);
                break;
        }
        return unit;
    }
}
