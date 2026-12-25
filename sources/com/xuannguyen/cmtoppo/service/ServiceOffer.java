package com.xuannguyen.cmtoppo.service;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.util.List;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceOffer {
    public boolean accessRecovery;
    public long amount;
    public String currency;
    public String id;
    public String pauseMode;
    public boolean paused;
    public boolean qrAvailable;
    public String region;
    public boolean requestAvailable;
    public boolean usdtAvailable;
    public List usdtWallets;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ServiceOffer)) {
            return false;
        }
        ServiceOffer serviceOffer = (ServiceOffer) obj;
        return this.id.equals(serviceOffer.id) && this.amount == serviceOffer.amount && this.qrAvailable == serviceOffer.qrAvailable && this.requestAvailable == serviceOffer.requestAvailable && this.accessRecovery == serviceOffer.accessRecovery && this.region.equals(serviceOffer.region) && this.currency.equals(serviceOffer.currency) && this.usdtAvailable == serviceOffer.usdtAvailable && this.usdtWallets.equals(serviceOffer.usdtWallets) && this.paused == serviceOffer.paused && this.pauseMode.equals(serviceOffer.pauseMode);
    }

    public final boolean getRollbackOnly() {
        return this.paused && this.pauseMode.equals("rollback_only");
    }

    public final int hashCode() {
        return this.pauseMode.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.usdtWallets, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.amount, this.id.hashCode() * 31, 31), 31, this.qrAvailable), 31, this.requestAvailable), 31, this.accessRecovery), 31, this.region), 31, this.currency), 31, this.usdtAvailable), 31), 31, this.paused);
    }

    public final String toString() {
        String str = this.id;
        long j = this.amount;
        boolean z = this.qrAvailable;
        boolean z2 = this.requestAvailable;
        boolean z3 = this.accessRecovery;
        String str2 = this.region;
        String str3 = this.currency;
        boolean z4 = this.usdtAvailable;
        List list = this.usdtWallets;
        boolean z5 = this.paused;
        String str4 = this.pauseMode;
        StringBuilder sb = new StringBuilder("ServiceOffer(id=");
        sb.append(str);
        sb.append(", amount=");
        sb.append(j);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", qrAvailable=", z, ", requestAvailable=", z2);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", accessRecovery=", z3, ", region=", str2);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", currency=", str3, ", usdtAvailable=", z4);
        sb.append(", usdtWallets=");
        sb.append(list);
        sb.append(", paused=");
        sb.append(z5);
        sb.append(", pauseMode=");
        sb.append(str4);
        sb.append(")");
        return sb.toString();
    }
}
