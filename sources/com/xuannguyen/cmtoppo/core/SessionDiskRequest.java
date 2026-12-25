package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import com.xuannguyen.cmtoppo.DeviceInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class SessionDiskRequest {
    public final int bootCount;
    public final DeviceInfo device;
    public final String engineBootStamp;
    public final String localProcBootStamp;
    public final RomProfile profile;
    public final boolean purgeVivoStagingOnCommit;
    public final boolean ueChannel;
    public final List ueKernelRoots;
    public final WorkerObservation workerObservation;

    public SessionDiskRequest(RomProfile romProfile, DeviceInfo deviceInfo, int i, WorkerObservation workerObservation, String str, String str2, boolean z, List list, boolean z2) {
        romProfile.getClass();
        deviceInfo.getClass();
        workerObservation.getClass();
        str.getClass();
        list.getClass();
        this.profile = romProfile;
        this.device = deviceInfo;
        this.bootCount = i;
        this.workerObservation = workerObservation;
        this.engineBootStamp = str;
        this.localProcBootStamp = str2;
        this.ueChannel = z;
        this.ueKernelRoots = list;
        this.purgeVivoStagingOnCommit = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SessionDiskRequest)) {
            return false;
        }
        SessionDiskRequest sessionDiskRequest = (SessionDiskRequest) obj;
        return Intrinsics.areEqual(this.profile, sessionDiskRequest.profile) && Intrinsics.areEqual(this.device, sessionDiskRequest.device) && this.bootCount == sessionDiskRequest.bootCount && this.workerObservation == sessionDiskRequest.workerObservation && Intrinsics.areEqual(this.engineBootStamp, sessionDiskRequest.engineBootStamp) && Intrinsics.areEqual(this.localProcBootStamp, sessionDiskRequest.localProcBootStamp) && this.ueChannel == sessionDiskRequest.ueChannel && Intrinsics.areEqual(this.ueKernelRoots, sessionDiskRequest.ueKernelRoots) && this.purgeVivoStagingOnCommit == sessionDiskRequest.purgeVivoStagingOnCommit;
    }

    public final int hashCode() {
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m((this.workerObservation.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(this.bootCount, (this.device.hashCode() + (this.profile.hashCode() * 31)) * 31, 31)) * 31, 31, this.engineBootStamp);
        String str = this.localProcBootStamp;
        return Boolean.hashCode(this.purgeVivoStagingOnCommit) + ObjectListKt$$ExternalSyntheticOutline0.m(this.ueKernelRoots, ObjectListKt$$ExternalSyntheticOutline0.m((iM + (str == null ? 0 : str.hashCode())) * 31, 31, this.ueChannel), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SessionDiskRequest(profile=");
        sb.append(this.profile);
        sb.append(", device=");
        sb.append(this.device);
        sb.append(", bootCount=");
        sb.append(this.bootCount);
        sb.append(", workerObservation=");
        sb.append(this.workerObservation);
        sb.append(", engineBootStamp=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.engineBootStamp, ", localProcBootStamp=", this.localProcBootStamp, ", ueChannel=");
        sb.append(this.ueChannel);
        sb.append(", ueKernelRoots=");
        sb.append(this.ueKernelRoots);
        sb.append(", purgeVivoStagingOnCommit=");
        return ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.purgeVivoStagingOnCommit, ")");
    }
}
