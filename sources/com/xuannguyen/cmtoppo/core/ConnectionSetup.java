package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class ConnectionSetup {
    public final Integer connectPort;
    public final boolean discovering;
    public final boolean manual;
    public final boolean paired;
    public final Integer pairingPort;

    public ConnectionSetup(Integer num, Integer num2, boolean z, boolean z2, boolean z3) {
        this.pairingPort = num;
        this.connectPort = num2;
        this.discovering = z;
        this.manual = z2;
        this.paired = z3;
    }

    public static ConnectionSetup copy$default(ConnectionSetup connectionSetup, Integer num, Integer num2, boolean z, boolean z2, boolean z3, int i) {
        if ((i & 1) != 0) {
            num = connectionSetup.pairingPort;
        }
        Integer num3 = num;
        if ((i & 2) != 0) {
            num2 = connectionSetup.connectPort;
        }
        Integer num4 = num2;
        if ((i & 4) != 0) {
            z = connectionSetup.discovering;
        }
        boolean z4 = z;
        if ((i & 8) != 0) {
            z2 = connectionSetup.manual;
        }
        boolean z5 = z2;
        if ((i & 16) != 0) {
            z3 = connectionSetup.paired;
        }
        connectionSetup.getClass();
        return new ConnectionSetup(num3, num4, z4, z5, z3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConnectionSetup)) {
            return false;
        }
        ConnectionSetup connectionSetup = (ConnectionSetup) obj;
        return Intrinsics.areEqual(this.pairingPort, connectionSetup.pairingPort) && Intrinsics.areEqual(this.connectPort, connectionSetup.connectPort) && this.discovering == connectionSetup.discovering && this.manual == connectionSetup.manual && this.paired == connectionSetup.paired;
    }

    public final int hashCode() {
        Integer num = this.pairingPort;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.connectPort;
        return Boolean.hashCode(this.paired) + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31, 31, this.discovering), 31, this.manual);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ConnectionSetup(pairingPort=");
        sb.append(this.pairingPort);
        sb.append(", connectPort=");
        sb.append(this.connectPort);
        sb.append(", discovering=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.discovering, ", manual=", this.manual, ", paired=");
        return ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.paired, ")");
    }

    public /* synthetic */ ConnectionSetup() {
        this(null, null, false, false, false);
    }
}
