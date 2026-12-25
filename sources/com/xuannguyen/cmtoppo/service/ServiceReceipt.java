package com.xuannguyen.cmtoppo.service;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.time.Instant;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceReceipt {
    public String accessGrantId;
    public String accountName;
    public String accountNumber;
    public boolean activationPending;
    public long amount;
    public String bank;
    public long baseAmount;
    public boolean canCreateQr;
    public boolean canCreateUsdt;
    public boolean canRenew;
    public boolean canRequest;
    public boolean canSubmitUsdt;
    public String ctvApproveUrl;
    public String ctvBotUsername;
    public String currency;
    public String deviceCode;
    public String discountReason;
    public String expiresAt;
    public String orderId;
    public boolean ownerApprovalOnly;
    public String paymentCode;
    public String paymentRegion;
    public String profile;
    public String qrExpiresAt;
    public String qrImageUrl;
    public String qrUrl;
    public boolean recoveryEnrolled;
    public String renewedFrom;
    public String requestCode;
    public String requestCodeExpiresAt;
    public String requestExpiresAt;
    public String requestId;
    public String requestNotification;
    public String requestState;
    public String restoredFrom;
    public String source;
    public Access state;
    public UsdtClaimReceipt usdtClaim;
    public List usdtWallets;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ServiceReceipt)) {
            return false;
        }
        ServiceReceipt serviceReceipt = (ServiceReceipt) obj;
        return this.orderId.equals(serviceReceipt.orderId) && this.profile.equals(serviceReceipt.profile) && this.state == serviceReceipt.state && this.source.equals(serviceReceipt.source) && this.expiresAt.equals(serviceReceipt.expiresAt) && this.qrUrl.equals(serviceReceipt.qrUrl) && this.paymentCode.equals(serviceReceipt.paymentCode) && this.amount == serviceReceipt.amount && this.activationPending == serviceReceipt.activationPending && this.requestId.equals(serviceReceipt.requestId) && this.requestState.equals(serviceReceipt.requestState) && this.requestNotification.equals(serviceReceipt.requestNotification) && this.requestExpiresAt.equals(serviceReceipt.requestExpiresAt) && this.canRequest == serviceReceipt.canRequest && this.canCreateQr == serviceReceipt.canCreateQr && this.qrExpiresAt.equals(serviceReceipt.qrExpiresAt) && this.qrImageUrl.equals(serviceReceipt.qrImageUrl) && this.bank.equals(serviceReceipt.bank) && this.accountName.equals(serviceReceipt.accountName) && this.accountNumber.equals(serviceReceipt.accountNumber) && this.requestCode.equals(serviceReceipt.requestCode) && this.requestCodeExpiresAt.equals(serviceReceipt.requestCodeExpiresAt) && this.deviceCode.equals(serviceReceipt.deviceCode) && this.canRenew == serviceReceipt.canRenew && this.renewedFrom.equals(serviceReceipt.renewedFrom) && this.accessGrantId.equals(serviceReceipt.accessGrantId) && this.restoredFrom.equals(serviceReceipt.restoredFrom) && this.recoveryEnrolled == serviceReceipt.recoveryEnrolled && this.ownerApprovalOnly == serviceReceipt.ownerApprovalOnly && this.ctvBotUsername.equals(serviceReceipt.ctvBotUsername) && this.ctvApproveUrl.equals(serviceReceipt.ctvApproveUrl) && this.baseAmount == serviceReceipt.baseAmount && this.discountReason.equals(serviceReceipt.discountReason) && this.paymentRegion.equals(serviceReceipt.paymentRegion) && this.currency.equals(serviceReceipt.currency) && this.usdtWallets.equals(serviceReceipt.usdtWallets) && Intrinsics.areEqual(this.usdtClaim, serviceReceipt.usdtClaim) && this.canCreateUsdt == serviceReceipt.canCreateUsdt && this.canSubmitUsdt == serviceReceipt.canSubmitUsdt;
    }

    public final boolean getRenewable() {
        if (this.state != Access.Expired) {
            return false;
        }
        if (this.canRenew) {
            return true;
        }
        return (this.activationPending || StringsKt.isBlank(this.expiresAt)) ? false : true;
    }

    public final int hashCode() {
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m(this.usdtWallets, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.baseAmount, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.amount, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((this.state.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(this.orderId.hashCode() * 31, 31, this.profile)) * 31, 31, this.source), 31, this.expiresAt), 31, this.qrUrl), 31, this.paymentCode), 31), 31, this.activationPending), 31, this.requestId), 31, this.requestState), 31, this.requestNotification), 31, this.requestExpiresAt), 31, this.canRequest), 31, this.canCreateQr), 31, this.qrExpiresAt), 31, this.qrImageUrl), 31, this.bank), 31, this.accountName), 31, this.accountNumber), 31, this.requestCode), 31, this.requestCodeExpiresAt), 31, this.deviceCode), 31, this.canRenew), 31, this.renewedFrom), 31, this.accessGrantId), 31, this.restoredFrom), 31, this.recoveryEnrolled), 31, this.ownerApprovalOnly), 31, this.ctvBotUsername), 31, this.ctvApproveUrl), 31), 31, this.discountReason), 31, this.paymentRegion), 31, this.currency), 31);
        UsdtClaimReceipt usdtClaimReceipt = this.usdtClaim;
        return Boolean.hashCode(this.canSubmitUsdt) + ObjectListKt$$ExternalSyntheticOutline0.m((iM + (usdtClaimReceipt == null ? 0 : usdtClaimReceipt.hashCode())) * 31, 31, this.canCreateUsdt);
    }

    public final boolean isIntl() {
        return this.paymentRegion.equals("INTL") || this.currency.equals("USD");
    }

    public final boolean qrExpired(long j) {
        Object objCreateFailure;
        String str = this.qrExpiresAt;
        if (isIntl() || StringsKt.isBlank(str)) {
            return false;
        }
        try {
            objCreateFailure = Boolean.valueOf(Instant.parse(str).toEpochMilli() <= j);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        Object obj = Boolean.FALSE;
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = obj;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }

    public final String toString() {
        String str = this.orderId;
        String str2 = this.profile;
        Access access = this.state;
        String str3 = this.source;
        String str4 = this.expiresAt;
        String str5 = this.qrUrl;
        String str6 = this.paymentCode;
        long j = this.amount;
        boolean z = this.activationPending;
        String str7 = this.requestId;
        String str8 = this.requestState;
        String str9 = this.requestNotification;
        String str10 = this.requestExpiresAt;
        boolean z2 = this.canRequest;
        boolean z3 = this.canCreateQr;
        String str11 = this.qrExpiresAt;
        String str12 = this.qrImageUrl;
        String str13 = this.bank;
        String str14 = this.accountName;
        String str15 = this.accountNumber;
        String str16 = this.requestCode;
        String str17 = this.requestCodeExpiresAt;
        String str18 = this.deviceCode;
        boolean z4 = this.canRenew;
        String str19 = this.renewedFrom;
        String str20 = this.accessGrantId;
        String str21 = this.restoredFrom;
        boolean z5 = this.recoveryEnrolled;
        boolean z6 = this.ownerApprovalOnly;
        String str22 = this.ctvBotUsername;
        String str23 = this.ctvApproveUrl;
        long j2 = this.baseAmount;
        String str24 = this.discountReason;
        String str25 = this.paymentRegion;
        String str26 = this.currency;
        List list = this.usdtWallets;
        UsdtClaimReceipt usdtClaimReceipt = this.usdtClaim;
        boolean z7 = this.canCreateUsdt;
        boolean z8 = this.canSubmitUsdt;
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("ServiceReceipt(orderId=", str, ", profile=", str2, ", state=");
        sbM3m.append(access);
        sbM3m.append(", source=");
        sbM3m.append(str3);
        sbM3m.append(", expiresAt=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, str4, ", qrUrl=", str5, ", paymentCode=");
        sbM3m.append(str6);
        sbM3m.append(", amount=");
        sbM3m.append(j);
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, ", activationPending=", z, ", requestId=", str7);
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, ", requestState=", str8, ", requestNotification=", str9);
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, ", requestExpiresAt=", str10, ", canRequest=", z2);
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, ", canCreateQr=", z3, ", qrExpiresAt=", str11);
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, ", qrImageUrl=", str12, ", bank=", str13);
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, ", accountName=", str14, ", accountNumber=", str15);
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, ", requestCode=", str16, ", requestCodeExpiresAt=", str17);
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, ", deviceCode=", str18, ", canRenew=", z4);
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, ", renewedFrom=", str19, ", accessGrantId=", str20);
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, ", restoredFrom=", str21, ", recoveryEnrolled=", z5);
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, ", ownerApprovalOnly=", z6, ", ctvBotUsername=", str22);
        sbM3m.append(", ctvApproveUrl=");
        sbM3m.append(str23);
        sbM3m.append(", baseAmount=");
        sbM3m.append(j2);
        sbM3m.append(", discountReason=");
        sbM3m.append(str24);
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, ", paymentRegion=", str25, ", currency=", str26);
        sbM3m.append(", usdtWallets=");
        sbM3m.append(list);
        sbM3m.append(", usdtClaim=");
        sbM3m.append(usdtClaimReceipt);
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, ", canCreateUsdt=", z7, ", canSubmitUsdt=", z8);
        sbM3m.append(")");
        return sbM3m.toString();
    }
}
