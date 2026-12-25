package com.xuannguyen.cmtoppo.ui;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import com.xuannguyen.cmtoppo.service.Access;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class PaymentStepSlice {
    public Access access;
    public boolean accessRecoveryBlocked;
    public String accessRecoveryNotice;
    public boolean activationBusy;
    public boolean activationForegroundBusy;
    public boolean activationPending;
    public boolean activationPolling;
    public boolean canCreateQr;
    public boolean canCreateUsdt;
    public boolean canRequest;
    public boolean canSubmitUsdt;
    public String catalogError;
    public boolean catalogLoading;
    public boolean commercialPaymentAvailable;
    public boolean connectionReady;
    public boolean hasUsdtClaim;
    public boolean isIntl;
    public Long offerAmount;
    public String offerCurrency;
    public boolean offerPaused;
    public String orderId;
    public boolean ownerApprovalOnly;
    public boolean packageReady;
    public String paymentCheckError;
    public long paymentCheckedAt;
    public String profileId;
    public boolean qrExpired;
    public String qrUrl;
    public boolean recoveryAvailable;
    public boolean renewable;
    public String requestId;
    public boolean requestOnly;
    public boolean running;
    public String sessionId;
    public boolean supported;
    public boolean writesEnabled;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PaymentStepSlice)) {
            return false;
        }
        PaymentStepSlice paymentStepSlice = (PaymentStepSlice) obj;
        return Intrinsics.areEqual(this.sessionId, paymentStepSlice.sessionId) && Intrinsics.areEqual(this.profileId, paymentStepSlice.profileId) && this.access == paymentStepSlice.access && this.isIntl == paymentStepSlice.isIntl && this.requestOnly == paymentStepSlice.requestOnly && this.commercialPaymentAvailable == paymentStepSlice.commercialPaymentAvailable && this.activationBusy == paymentStepSlice.activationBusy && this.activationPolling == paymentStepSlice.activationPolling && this.activationForegroundBusy == paymentStepSlice.activationForegroundBusy && this.running == paymentStepSlice.running && this.connectionReady == paymentStepSlice.connectionReady && this.supported == paymentStepSlice.supported && this.writesEnabled == paymentStepSlice.writesEnabled && this.packageReady == paymentStepSlice.packageReady && this.catalogLoading == paymentStepSlice.catalogLoading && Intrinsics.areEqual(this.catalogError, paymentStepSlice.catalogError) && this.accessRecoveryBlocked == paymentStepSlice.accessRecoveryBlocked && Intrinsics.areEqual(this.accessRecoveryNotice, paymentStepSlice.accessRecoveryNotice) && this.recoveryAvailable == paymentStepSlice.recoveryAvailable && this.paymentCheckedAt == paymentStepSlice.paymentCheckedAt && Intrinsics.areEqual(this.paymentCheckError, paymentStepSlice.paymentCheckError) && this.canCreateQr == paymentStepSlice.canCreateQr && this.canCreateUsdt == paymentStepSlice.canCreateUsdt && this.canSubmitUsdt == paymentStepSlice.canSubmitUsdt && this.orderId.equals(paymentStepSlice.orderId) && this.qrUrl.equals(paymentStepSlice.qrUrl) && this.qrExpired == paymentStepSlice.qrExpired && this.requestId.equals(paymentStepSlice.requestId) && this.canRequest == paymentStepSlice.canRequest && this.renewable == paymentStepSlice.renewable && this.activationPending == paymentStepSlice.activationPending && this.ownerApprovalOnly == paymentStepSlice.ownerApprovalOnly && this.hasUsdtClaim == paymentStepSlice.hasUsdtClaim && Intrinsics.areEqual(this.offerAmount, paymentStepSlice.offerAmount) && this.offerCurrency.equals(paymentStepSlice.offerCurrency) && this.offerPaused == paymentStepSlice.offerPaused;
    }

    public final int hashCode() {
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.paymentCheckedAt, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((this.access.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(this.sessionId.hashCode() * 31, 31, this.profileId)) * 31, 31, this.isIntl), 31, this.requestOnly), 31, this.commercialPaymentAvailable), 31, this.activationBusy), 31, this.activationPolling), 31, this.activationForegroundBusy), 31, this.running), 31, this.connectionReady), 31, this.supported), 31, this.writesEnabled), 31, this.packageReady), 31, this.catalogLoading), 31, this.catalogError), 31, this.accessRecoveryBlocked), 31, this.accessRecoveryNotice), 31, this.recoveryAvailable), 31), 31, this.paymentCheckError), 31, this.canCreateQr), 31, this.canCreateUsdt), 31, this.canSubmitUsdt), 31, this.orderId), 31, this.qrUrl), 31, this.qrExpired), 31, this.requestId), 31, this.canRequest), 31, this.renewable), 31, this.activationPending), 31, this.ownerApprovalOnly), 31, this.hasUsdtClaim);
        Long l = this.offerAmount;
        return Boolean.hashCode(this.offerPaused) + ObjectListKt$$ExternalSyntheticOutline0.m((iM + (l == null ? 0 : l.hashCode())) * 31, 31, this.offerCurrency);
    }

    public final String toString() {
        String str = this.sessionId;
        String str2 = this.profileId;
        Access access = this.access;
        boolean z = this.isIntl;
        boolean z2 = this.requestOnly;
        boolean z3 = this.commercialPaymentAvailable;
        boolean z4 = this.activationBusy;
        boolean z5 = this.activationPolling;
        boolean z6 = this.activationForegroundBusy;
        boolean z7 = this.running;
        boolean z8 = this.connectionReady;
        boolean z9 = this.supported;
        boolean z10 = this.writesEnabled;
        boolean z11 = this.packageReady;
        boolean z12 = this.catalogLoading;
        String str3 = this.catalogError;
        boolean z13 = this.accessRecoveryBlocked;
        String str4 = this.accessRecoveryNotice;
        boolean z14 = this.recoveryAvailable;
        long j = this.paymentCheckedAt;
        String str5 = this.paymentCheckError;
        boolean z15 = this.canCreateQr;
        boolean z16 = this.canCreateUsdt;
        boolean z17 = this.canSubmitUsdt;
        String str6 = this.orderId;
        String str7 = this.qrUrl;
        boolean z18 = this.qrExpired;
        String str8 = this.requestId;
        boolean z19 = this.canRequest;
        boolean z20 = this.renewable;
        boolean z21 = this.activationPending;
        boolean z22 = this.ownerApprovalOnly;
        boolean z23 = this.hasUsdtClaim;
        Long l = this.offerAmount;
        String str9 = this.offerCurrency;
        boolean z24 = this.offerPaused;
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("PaymentStepSlice(sessionId=", str, ", profileId=", str2, ", access=");
        sbM3m.append(access);
        sbM3m.append(", isIntl=");
        sbM3m.append(z);
        sbM3m.append(", requestOnly=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, z2, ", commercialPaymentAvailable=", z3, ", activationBusy=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, z4, ", activationPolling=", z5, ", activationForegroundBusy=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, z6, ", running=", z7, ", connectionReady=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, z8, ", supported=", z9, ", writesEnabled=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, z10, ", packageReady=", z11, ", catalogLoading=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, z12, ", catalogError=", str3, ", accessRecoveryBlocked=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, z13, ", accessRecoveryNotice=", str4, ", recoveryAvailable=");
        sbM3m.append(z14);
        sbM3m.append(", paymentCheckedAt=");
        sbM3m.append(j);
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, ", paymentCheckError=", str5, ", canCreateQr=", z15);
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, ", canCreateUsdt=", z16, ", canSubmitUsdt=", z17);
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, ", orderId=", str6, ", qrUrl=", str7);
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, ", qrExpired=", z18, ", requestId=", str8);
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, ", canRequest=", z19, ", renewable=", z20);
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, ", activationPending=", z21, ", ownerApprovalOnly=", z22);
        sbM3m.append(", hasUsdtClaim=");
        sbM3m.append(z23);
        sbM3m.append(", offerAmount=");
        sbM3m.append(l);
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, ", offerCurrency=", str9, ", offerPaused=", z24);
        sbM3m.append(")");
        return sbM3m.toString();
    }
}
