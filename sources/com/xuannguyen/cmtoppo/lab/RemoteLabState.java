package com.xuannguyen.cmtoppo.lab;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.conscrypt.PSKKeyManager;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RemoteLabState {
    public final int activeStreams;
    public final boolean autoResumeAfterReboot;
    public final long bytesFromOperator;
    public final long bytesFromPhone;
    public final String code;
    public final Integer connectPort;
    public final String errorMessage;
    public final long expiresAtMs;
    public final List logs;
    public final boolean needsRepairing;
    public final RemoteLabPhase phase;
    public final PostbootReadiness postbootReadiness;
    public final boolean reconnecting;
    public final String sessionId;
    public final String statusMessage;

    public /* synthetic */ RemoteLabState(RemoteLabPhase remoteLabPhase, String str, boolean z, PostbootReadiness postbootReadiness, String str2, List list, int i) {
        this((i & 1) != 0 ? RemoteLabPhase.Idle : remoteLabPhase, (i & 2) != 0 ? "" : str, "", null, 0L, 0, 0L, 0L, (i & PSKKeyManager.MAX_KEY_LENGTH_BYTES) != 0 ? true : z, (i & 512) != 0 ? PostbootReadiness.Disabled : postbootReadiness, false, false, (i & 4096) != 0 ? "" : str2, "", (i & 16384) != 0 ? EmptyList.INSTANCE : list);
    }

    public static RemoteLabState copy$default(RemoteLabState remoteLabState, RemoteLabPhase remoteLabPhase, String str, String str2, Integer num, long j, int i, long j2, long j3, boolean z, PostbootReadiness postbootReadiness, boolean z2, boolean z3, String str3, String str4, List list, int i2) {
        RemoteLabPhase remoteLabPhase2 = (i2 & 1) != 0 ? remoteLabState.phase : remoteLabPhase;
        String str5 = (i2 & 2) != 0 ? remoteLabState.code : str;
        String str6 = (i2 & 4) != 0 ? remoteLabState.sessionId : str2;
        Integer num2 = (i2 & 8) != 0 ? remoteLabState.connectPort : num;
        long j4 = (i2 & 16) != 0 ? remoteLabState.expiresAtMs : j;
        int i3 = (i2 & 32) != 0 ? remoteLabState.activeStreams : i;
        long j5 = (i2 & 64) != 0 ? remoteLabState.bytesFromPhone : j2;
        long j6 = (i2 & 128) != 0 ? remoteLabState.bytesFromOperator : j3;
        boolean z4 = (i2 & PSKKeyManager.MAX_KEY_LENGTH_BYTES) != 0 ? remoteLabState.autoResumeAfterReboot : z;
        PostbootReadiness postbootReadiness2 = (i2 & 512) != 0 ? remoteLabState.postbootReadiness : postbootReadiness;
        boolean z5 = (i2 & 1024) != 0 ? remoteLabState.reconnecting : z2;
        RemoteLabPhase remoteLabPhase3 = remoteLabPhase2;
        boolean z6 = (i2 & 2048) != 0 ? remoteLabState.needsRepairing : z3;
        String str7 = (i2 & 4096) != 0 ? remoteLabState.statusMessage : str3;
        String str8 = (i2 & 8192) != 0 ? remoteLabState.errorMessage : str4;
        List list2 = (i2 & 16384) != 0 ? remoteLabState.logs : list;
        remoteLabState.getClass();
        remoteLabPhase3.getClass();
        str5.getClass();
        str6.getClass();
        postbootReadiness2.getClass();
        str7.getClass();
        str8.getClass();
        list2.getClass();
        return new RemoteLabState(remoteLabPhase3, str5, str6, num2, j4, i3, j5, j6, z4, postbootReadiness2, z5, z6, str7, str8, list2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RemoteLabState)) {
            return false;
        }
        RemoteLabState remoteLabState = (RemoteLabState) obj;
        return this.phase == remoteLabState.phase && Intrinsics.areEqual(this.code, remoteLabState.code) && Intrinsics.areEqual(this.sessionId, remoteLabState.sessionId) && Intrinsics.areEqual(this.connectPort, remoteLabState.connectPort) && this.expiresAtMs == remoteLabState.expiresAtMs && this.activeStreams == remoteLabState.activeStreams && this.bytesFromPhone == remoteLabState.bytesFromPhone && this.bytesFromOperator == remoteLabState.bytesFromOperator && this.autoResumeAfterReboot == remoteLabState.autoResumeAfterReboot && this.postbootReadiness == remoteLabState.postbootReadiness && this.reconnecting == remoteLabState.reconnecting && this.needsRepairing == remoteLabState.needsRepairing && Intrinsics.areEqual(this.statusMessage, remoteLabState.statusMessage) && Intrinsics.areEqual(this.errorMessage, remoteLabState.errorMessage) && Intrinsics.areEqual(this.logs, remoteLabState.logs);
    }

    public final boolean getActive() {
        RemoteLabPhase remoteLabPhase = RemoteLabPhase.Connecting;
        RemoteLabPhase remoteLabPhase2 = this.phase;
        return remoteLabPhase2 == remoteLabPhase || remoteLabPhase2 == RemoteLabPhase.Connected;
    }

    public final int hashCode() {
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.phase.hashCode() * 31, 31, this.code), 31, this.sessionId);
        Integer num = this.connectPort;
        return this.logs.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((this.postbootReadiness.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.bytesFromOperator, ObjectListKt$$ExternalSyntheticOutline0.m(this.bytesFromPhone, ObjectListKt$$ExternalSyntheticOutline0.m(this.activeStreams, ObjectListKt$$ExternalSyntheticOutline0.m(this.expiresAtMs, (iM + (num == null ? 0 : num.hashCode())) * 31, 31), 31), 31), 31), 31, this.autoResumeAfterReboot)) * 31, 31, this.reconnecting), 31, this.needsRepairing), 31, this.statusMessage), 31, this.errorMessage);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RemoteLabState(phase=");
        sb.append(this.phase);
        sb.append(", code=");
        sb.append(this.code);
        sb.append(", sessionId=");
        sb.append(this.sessionId);
        sb.append(", connectPort=");
        sb.append(this.connectPort);
        sb.append(", expiresAtMs=");
        sb.append(this.expiresAtMs);
        sb.append(", activeStreams=");
        sb.append(this.activeStreams);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", bytesFromPhone=", this.bytesFromPhone, ", bytesFromOperator=");
        sb.append(this.bytesFromOperator);
        sb.append(", autoResumeAfterReboot=");
        sb.append(this.autoResumeAfterReboot);
        sb.append(", postbootReadiness=");
        sb.append(this.postbootReadiness);
        sb.append(", reconnecting=");
        sb.append(this.reconnecting);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", needsRepairing=", this.needsRepairing, ", statusMessage=", this.statusMessage);
        sb.append(", errorMessage=");
        sb.append(this.errorMessage);
        sb.append(", logs=");
        sb.append(this.logs);
        sb.append(")");
        return sb.toString();
    }

    public RemoteLabState(RemoteLabPhase remoteLabPhase, String str, String str2, Integer num, long j, int i, long j2, long j3, boolean z, PostbootReadiness postbootReadiness, boolean z2, boolean z3, String str3, String str4, List list) {
        remoteLabPhase.getClass();
        str.getClass();
        postbootReadiness.getClass();
        str3.getClass();
        list.getClass();
        this.phase = remoteLabPhase;
        this.code = str;
        this.sessionId = str2;
        this.connectPort = num;
        this.expiresAtMs = j;
        this.activeStreams = i;
        this.bytesFromPhone = j2;
        this.bytesFromOperator = j3;
        this.autoResumeAfterReboot = z;
        this.postbootReadiness = postbootReadiness;
        this.reconnecting = z2;
        this.needsRepairing = z3;
        this.statusMessage = str3;
        this.errorMessage = str4;
        this.logs = list;
    }
}
