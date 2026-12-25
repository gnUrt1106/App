package com.xuannguyen.cmtoppo.service;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class UsdtClaimReceipt {
    public long amountUsd;
    public String decidedAt;
    public String expiresAt;
    public String id;
    public String network;
    public String rejectNote;
    public String state;
    public String txId;
    public String walletAddress;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UsdtClaimReceipt)) {
            return false;
        }
        UsdtClaimReceipt usdtClaimReceipt = (UsdtClaimReceipt) obj;
        return this.id.equals(usdtClaimReceipt.id) && this.state.equals(usdtClaimReceipt.state) && this.network.equals(usdtClaimReceipt.network) && this.txId.equals(usdtClaimReceipt.txId) && this.walletAddress.equals(usdtClaimReceipt.walletAddress) && this.amountUsd == usdtClaimReceipt.amountUsd && this.expiresAt.equals(usdtClaimReceipt.expiresAt) && this.decidedAt.equals(usdtClaimReceipt.decidedAt) && this.rejectNote.equals(usdtClaimReceipt.rejectNote);
    }

    public final int hashCode() {
        return this.rejectNote.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.amountUsd, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.state), 31, this.network), 31, this.txId), 31, this.walletAddress), 31), 31, this.expiresAt), 31, this.decidedAt);
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.state;
        String str3 = this.network;
        String str4 = this.txId;
        String str5 = this.walletAddress;
        long j = this.amountUsd;
        String str6 = this.expiresAt;
        String str7 = this.decidedAt;
        String str8 = this.rejectNote;
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("UsdtClaimReceipt(id=", str, ", state=", str2, ", network=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, str3, ", txId=", str4, ", walletAddress=");
        sbM3m.append(str5);
        sbM3m.append(", amountUsd=");
        sbM3m.append(j);
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, ", expiresAt=", str6, ", decidedAt=", str7);
        sbM3m.append(", rejectNote=");
        sbM3m.append(str8);
        sbM3m.append(")");
        return sbM3m.toString();
    }
}
