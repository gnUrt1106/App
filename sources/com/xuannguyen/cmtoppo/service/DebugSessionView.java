package com.xuannguyen.cmtoppo.service;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.List;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class DebugSessionView {
    public DebugActiveFix activeFix;
    public int attempt;
    public DebugAutoGuided autoGuided;
    public String bridgeSlug;
    public String bridgeUrl;
    public int clusterSize;
    public String code;
    public DebugEtaView eta;
    public String etag;
    public String flowId;
    public String id;
    public int phaseIndex;
    public ArrayList progress;
    public Integer queuePosition;
    public RemoteLabInvite remoteLabInvite;
    public long startedAtEpochMs;
    public String state;
    public ArrayList timeline;
    public long updatedAtEpochMs;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DebugSessionView)) {
            return false;
        }
        DebugSessionView debugSessionView = (DebugSessionView) obj;
        return this.id.equals(debugSessionView.id) && this.code.equals(debugSessionView.code) && this.flowId.equals(debugSessionView.flowId) && this.state.equals(debugSessionView.state) && this.attempt == debugSessionView.attempt && this.bridgeUrl.equals(debugSessionView.bridgeUrl) && this.bridgeSlug.equals(debugSessionView.bridgeSlug) && this.etag.equals(debugSessionView.etag) && this.progress.equals(debugSessionView.progress) && Intrinsics.areEqual(this.activeFix, debugSessionView.activeFix) && this.phaseIndex == debugSessionView.phaseIndex && this.startedAtEpochMs == debugSessionView.startedAtEpochMs && this.updatedAtEpochMs == debugSessionView.updatedAtEpochMs && Intrinsics.areEqual(this.queuePosition, debugSessionView.queuePosition) && this.clusterSize == debugSessionView.clusterSize && Intrinsics.areEqual(this.eta, debugSessionView.eta) && Intrinsics.areEqual(this.autoGuided, debugSessionView.autoGuided) && this.timeline.equals(debugSessionView.timeline) && Intrinsics.areEqual(this.remoteLabInvite, debugSessionView.remoteLabInvite);
    }

    public final boolean getFixReady() {
        return ArraysKt.toSet(new String[]{"FIX_READY_TIER1", "FIX_READY_TIER2", "FIX_READY_TIER3"}).contains(this.state);
    }

    public final boolean getTerminal() {
        return ArraysKt.toSet(new String[]{"RESOLVED_COMMITTED", "VERIFIED_BOOTED"}).contains(this.state);
    }

    public final int hashCode() {
        int iHashCode = (this.progress.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.attempt, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.code), 31, this.flowId), 31, this.state), 31), 31, this.bridgeUrl), 31, this.bridgeSlug), 31, this.etag)) * 31;
        DebugActiveFix debugActiveFix = this.activeFix;
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m(this.updatedAtEpochMs, ObjectListKt$$ExternalSyntheticOutline0.m(this.startedAtEpochMs, ObjectListKt$$ExternalSyntheticOutline0.m(this.phaseIndex, (iHashCode + (debugActiveFix == null ? 0 : debugActiveFix.hashCode())) * 31, 31), 31), 31);
        Integer num = this.queuePosition;
        int iM2 = ObjectListKt$$ExternalSyntheticOutline0.m(this.clusterSize, (iM + (num == null ? 0 : num.hashCode())) * 31, 31);
        DebugEtaView debugEtaView = this.eta;
        int iHashCode2 = (iM2 + (debugEtaView == null ? 0 : debugEtaView.hashCode())) * 31;
        DebugAutoGuided debugAutoGuided = this.autoGuided;
        int iHashCode3 = (this.timeline.hashCode() + ((iHashCode2 + (debugAutoGuided == null ? 0 : debugAutoGuided.hashCode())) * 31)) * 31;
        RemoteLabInvite remoteLabInvite = this.remoteLabInvite;
        return iHashCode3 + (remoteLabInvite != null ? remoteLabInvite.hashCode() : 0);
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.code;
        String str3 = this.flowId;
        String str4 = this.state;
        int i = this.attempt;
        String str5 = this.bridgeUrl;
        String str6 = this.bridgeSlug;
        String str7 = this.etag;
        ArrayList arrayList = this.progress;
        DebugActiveFix debugActiveFix = this.activeFix;
        int i2 = this.phaseIndex;
        long j = this.startedAtEpochMs;
        long j2 = this.updatedAtEpochMs;
        Integer num = this.queuePosition;
        int i3 = this.clusterSize;
        DebugEtaView debugEtaView = this.eta;
        DebugAutoGuided debugAutoGuided = this.autoGuided;
        ArrayList arrayList2 = this.timeline;
        RemoteLabInvite remoteLabInvite = this.remoteLabInvite;
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("DebugSessionView(id=", str, ", code=", str2, ", flowId=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, str3, ", state=", str4, ", attempt=");
        sbM3m.append(i);
        sbM3m.append(", bridgeUrl=");
        sbM3m.append(str5);
        sbM3m.append(", bridgeSlug=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, str6, ", etag=", str7, ", progress=");
        sbM3m.append(arrayList);
        sbM3m.append(", activeFix=");
        sbM3m.append(debugActiveFix);
        sbM3m.append(", phaseIndex=");
        sbM3m.append(i2);
        sbM3m.append(", startedAtEpochMs=");
        sbM3m.append(j);
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, ", updatedAtEpochMs=", j2, ", queuePosition=");
        sbM3m.append(num);
        sbM3m.append(", clusterSize=");
        sbM3m.append(i3);
        sbM3m.append(", eta=");
        sbM3m.append(debugEtaView);
        sbM3m.append(", autoGuided=");
        sbM3m.append(debugAutoGuided);
        sbM3m.append(", timeline=");
        sbM3m.append(arrayList2);
        sbM3m.append(", remoteLabInvite=");
        sbM3m.append(remoteLabInvite);
        sbM3m.append(")");
        return sbM3m.toString();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0069  */
    /* JADX WARN: Code duplicated, block: B:37:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x0093  */
    public final TicketStatus toTicketStatus() {
        ArrayList arrayList;
        ArrayList arrayList2 = this.timeline;
        String str = this.state;
        String str2 = "investigating";
        switch (str.hashCode()) {
            case -1554387063:
                if (str.equals("FIX_READY_TIER1")) {
                    str2 = "need_user";
                }
                break;
            case -1554387062:
                if (str.equals("FIX_READY_TIER2")) {
                    str2 = "need_user";
                }
                break;
            case -1554387061:
                if (str.equals("FIX_READY_TIER3")) {
                    str2 = "need_user";
                }
                break;
            case -1402502040:
                if (str.equals("VERIFIED_BOOTED")) {
                    str2 = "resolved";
                }
                break;
            case -1269282165:
                if (str.equals("PENDING_WRITE_APPROVAL")) {
                    str2 = "fixing";
                }
                break;
            case -1093168553:
                if (str.equals("DIAGNOSED_NEEDS_SHIP")) {
                    str2 = "fixing";
                }
                break;
            case -1066939851:
                if (str.equals("AWAITING_REINSTALL")) {
                    str2 = "need_user";
                }
                break;
            case -218438640:
                str.equals("OPEN_DIAGNOSING");
                break;
            case 50302178:
                if (str.equals("COMMITTED_AWAITING_BOOT")) {
                    str2 = "awaiting_boot";
                }
                break;
            case 972868437:
                if (str.equals("AWAITING_RETRY")) {
                    str2 = "need_user";
                }
                break;
            case 1336133610:
                if (str.equals("BUILDING_FIX")) {
                    str2 = "fixing";
                }
                break;
            case 1400444885:
                if (str.equals("RESOLVED_COMMITTED")) {
                    str2 = "resolved";
                }
                break;
            case 1736739552:
                if (str.equals("ESCALATED_HUMAN")) {
                    str2 = "cause_found";
                }
                break;
        }
        String str3 = str2;
        int i = 0;
        if (arrayList2.isEmpty()) {
            ArrayList arrayList3 = this.progress;
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3));
            int size = arrayList3.size();
            while (i < size) {
                Object obj = arrayList3.get(i);
                i++;
                DebugProgressEntry debugProgressEntry = (DebugProgressEntry) obj;
                arrayList.add(new TicketUpdate(debugProgressEntry.atEpochMs, str3, debugProgressEntry.messageVi, "admin"));
            }
        } else {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2));
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                DebugTimelineItem debugTimelineItem = (DebugTimelineItem) obj2;
                arrayList.add(new TicketUpdate(debugTimelineItem.atEpochMs, str3, debugTimelineItem.text, Intrinsics.areEqual(debugTimelineItem.kind, "customer_reply") ? "user" : "admin"));
            }
        }
        boolean zIsEmpty = arrayList.isEmpty();
        List listListOf = arrayList;
        if (zIsEmpty) {
            listListOf = UnsignedKt.listOf(new TicketUpdate(System.currentTimeMillis(), str3, "Đang kết nối phiên tự động sửa lỗi…", "admin"));
        }
        DebugEtaView debugEtaView = this.eta;
        return new TicketStatus(str3, debugEtaView != null ? debugEtaView.targetAtEpochMs : null, listListOf, this.remoteLabInvite, 8);
    }
}
