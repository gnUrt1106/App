package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import com.xuannguyen.cmtoppo.DeviceInfo;
import java.io.File;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class FlowEnvironment {
    public File activeJob;
    public int bootCount;
    public boolean canReplaceRom;
    public boolean cnCameraRollbackOnlyPaused;
    public DeviceInfo device;
    public boolean explicitProfileChoice;
    public boolean hasPendingRfRecipe;
    public boolean isHomeScreen;
    public boolean jobProgressedContext;
    public Set otaB28Models;
    public RomProfile profile;
    public boolean readDiskTargetOem;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlowEnvironment)) {
            return false;
        }
        FlowEnvironment flowEnvironment = (FlowEnvironment) obj;
        return Intrinsics.areEqual(this.profile, flowEnvironment.profile) && this.device.equals(flowEnvironment.device) && Intrinsics.areEqual(this.activeJob, flowEnvironment.activeJob) && this.isHomeScreen == flowEnvironment.isHomeScreen && this.canReplaceRom == flowEnvironment.canReplaceRom && this.explicitProfileChoice == flowEnvironment.explicitProfileChoice && this.jobProgressedContext == flowEnvironment.jobProgressedContext && this.hasPendingRfRecipe == flowEnvironment.hasPendingRfRecipe && this.otaB28Models.equals(flowEnvironment.otaB28Models) && this.cnCameraRollbackOnlyPaused == flowEnvironment.cnCameraRollbackOnlyPaused && this.readDiskTargetOem == flowEnvironment.readDiskTargetOem && this.bootCount == flowEnvironment.bootCount;
    }

    public final int hashCode() {
        int iHashCode = (this.device.hashCode() + (this.profile.hashCode() * 31)) * 31;
        File file = this.activeJob;
        return Integer.hashCode(this.bootCount) + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((this.otaB28Models.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((iHashCode + (file == null ? 0 : file.hashCode())) * 31, 31, this.isHomeScreen), 31, this.canReplaceRom), 31, this.explicitProfileChoice), 31, this.jobProgressedContext), 31, this.hasPendingRfRecipe)) * 31, 31, this.cnCameraRollbackOnlyPaused), 31, this.readDiskTargetOem);
    }

    public final String toString() {
        RomProfile romProfile = this.profile;
        DeviceInfo deviceInfo = this.device;
        File file = this.activeJob;
        boolean z = this.isHomeScreen;
        boolean z2 = this.canReplaceRom;
        boolean z3 = this.explicitProfileChoice;
        boolean z4 = this.jobProgressedContext;
        boolean z5 = this.hasPendingRfRecipe;
        Set set = this.otaB28Models;
        boolean z6 = this.cnCameraRollbackOnlyPaused;
        boolean z7 = this.readDiskTargetOem;
        int i = this.bootCount;
        StringBuilder sb = new StringBuilder("FlowEnvironment(profile=");
        sb.append(romProfile);
        sb.append(", device=");
        sb.append(deviceInfo);
        sb.append(", activeJob=");
        sb.append(file);
        sb.append(", isHomeScreen=");
        sb.append(z);
        sb.append(", canReplaceRom=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, z2, ", explicitProfileChoice=", z3, ", jobProgressedContext=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, z4, ", hasPendingRfRecipe=", z5, ", otaB28Models=");
        sb.append(set);
        sb.append(", cnCameraRollbackOnlyPaused=");
        sb.append(z6);
        sb.append(", readDiskTargetOem=");
        sb.append(z7);
        sb.append(", bootCount=");
        sb.append(i);
        sb.append(")");
        return sb.toString();
    }
}
