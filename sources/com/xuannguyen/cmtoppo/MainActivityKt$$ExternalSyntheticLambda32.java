package com.xuannguyen.cmtoppo;

import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.service.RemoteLabInvite;
import com.xuannguyen.cmtoppo.ui.UiAction;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MainActivityKt$$ExternalSyntheticLambda32 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ RemoteLabInvite f$1;

    public /* synthetic */ MainActivityKt$$ExternalSyntheticLambda32(Function1 function1, RemoteLabInvite remoteLabInvite) {
        this.$r8$classId = (byte) 1;
        this.f$0 = function1;
        this.f$1 = remoteLabInvite;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                Function1 function1 = this.f$0;
                RemoteLabInvite remoteLabInvite = this.f$1;
                String str = remoteLabInvite.code;
                String str2 = remoteLabInvite.sessionId;
                UiAction.AcceptRemoteLabInvite acceptRemoteLabInvite = new UiAction.AcceptRemoteLabInvite();
                acceptRemoteLabInvite.code = str;
                acceptRemoteLabInvite.sessionId = str2;
                VarHandle.storeStoreFence();
                function1.invoke(acceptRemoteLabInvite);
                break;
            case 1:
                Function1 function2 = this.f$0;
                RemoteLabInvite remoteLabInvite2 = this.f$1;
                String str3 = remoteLabInvite2.code;
                String str4 = remoteLabInvite2.sessionId;
                UiAction.AcceptRemoteLabInvite acceptRemoteLabInvite2 = new UiAction.AcceptRemoteLabInvite();
                acceptRemoteLabInvite2.code = str3;
                acceptRemoteLabInvite2.sessionId = str4;
                VarHandle.storeStoreFence();
                function2.invoke(acceptRemoteLabInvite2);
                break;
            case 2:
                Function1 function3 = this.f$0;
                RemoteLabInvite remoteLabInvite3 = this.f$1;
                String str5 = remoteLabInvite3.code;
                String str6 = remoteLabInvite3.sessionId;
                UiAction.AcceptRemoteLabInvite acceptRemoteLabInvite3 = new UiAction.AcceptRemoteLabInvite();
                acceptRemoteLabInvite3.code = str5;
                acceptRemoteLabInvite3.sessionId = str6;
                VarHandle.storeStoreFence();
                function3.invoke(acceptRemoteLabInvite3);
                break;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                Function1 function4 = this.f$0;
                RemoteLabInvite remoteLabInvite4 = this.f$1;
                String str7 = remoteLabInvite4.code;
                String str8 = remoteLabInvite4.sessionId;
                UiAction.AcceptRemoteLabInvite acceptRemoteLabInvite4 = new UiAction.AcceptRemoteLabInvite();
                acceptRemoteLabInvite4.code = str7;
                acceptRemoteLabInvite4.sessionId = str8;
                VarHandle.storeStoreFence();
                function4.invoke(acceptRemoteLabInvite4);
                break;
            default:
                Function1 function5 = this.f$0;
                RemoteLabInvite remoteLabInvite5 = this.f$1;
                String str9 = remoteLabInvite5.code;
                String str10 = remoteLabInvite5.sessionId;
                UiAction.AcceptRemoteLabInvite acceptRemoteLabInvite5 = new UiAction.AcceptRemoteLabInvite();
                acceptRemoteLabInvite5.code = str9;
                acceptRemoteLabInvite5.sessionId = str10;
                VarHandle.storeStoreFence();
                function5.invoke(acceptRemoteLabInvite5);
                break;
        }
        return unit;
    }
}
