package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import com.xuannguyen.cmtoppo.DeviceInfo;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class JobReconcileOutcome {
    public final JobDisposition disposition;
    public final String interruptedWriteCause;
    public final String payloadCleanupWarning;
    public final DeviceInfo refreshedDevice;
    public final List timelineEventsAdded;
    public final long updatedBootElapsedMillis;

    public JobReconcileOutcome(JobDisposition jobDisposition, DeviceInfo deviceInfo, long j, List list, String str, String str2) {
        list.getClass();
        str.getClass();
        this.disposition = jobDisposition;
        this.refreshedDevice = deviceInfo;
        this.updatedBootElapsedMillis = j;
        this.timelineEventsAdded = list;
        this.interruptedWriteCause = str;
        this.payloadCleanupWarning = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JobReconcileOutcome)) {
            return false;
        }
        JobReconcileOutcome jobReconcileOutcome = (JobReconcileOutcome) obj;
        return Intrinsics.areEqual(this.disposition, jobReconcileOutcome.disposition) && Intrinsics.areEqual(this.refreshedDevice, jobReconcileOutcome.refreshedDevice) && this.updatedBootElapsedMillis == jobReconcileOutcome.updatedBootElapsedMillis && Intrinsics.areEqual(this.timelineEventsAdded, jobReconcileOutcome.timelineEventsAdded) && Intrinsics.areEqual(this.interruptedWriteCause, jobReconcileOutcome.interruptedWriteCause) && Intrinsics.areEqual(this.payloadCleanupWarning, jobReconcileOutcome.payloadCleanupWarning);
    }

    public final int hashCode() {
        int iHashCode = this.disposition.hashCode() * 31;
        DeviceInfo deviceInfo = this.refreshedDevice;
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.timelineEventsAdded, ObjectListKt$$ExternalSyntheticOutline0.m(this.updatedBootElapsedMillis, (iHashCode + (deviceInfo == null ? 0 : deviceInfo.hashCode())) * 31, 31), 31), 31, this.interruptedWriteCause);
        String str = this.payloadCleanupWarning;
        return iM + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JobReconcileOutcome(disposition=");
        sb.append(this.disposition);
        sb.append(", refreshedDevice=");
        sb.append(this.refreshedDevice);
        sb.append(", updatedBootElapsedMillis=");
        sb.append(this.updatedBootElapsedMillis);
        sb.append(", timelineEventsAdded=");
        sb.append(this.timelineEventsAdded);
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, ", interruptedWriteCause=", this.interruptedWriteCause, ", payloadCleanupWarning=", this.payloadCleanupWarning);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ JobReconcileOutcome(JobDisposition.NoActiveJob noActiveJob, long j) {
        this(noActiveJob, null, j, EmptyList.INSTANCE, "", null);
    }
}
