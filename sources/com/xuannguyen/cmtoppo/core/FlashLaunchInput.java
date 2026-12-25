package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import com.xuannguyen.cmtoppo.DeviceInfo;
import java.io.File;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class FlashLaunchInput {
    public final int bootCount;
    public final boolean cmtopus;
    public final DeviceInfo deviceInfo;
    public final boolean engineOwned;
    public final File job;
    public final Boolean keepLabRuntimeReady;
    public final String knownBootStamp;
    public final boolean pendingWorker;
    public final String preparedProfileHash;
    public final RomProfile profile;
    public final Function0 resolveHelperRunSha256;
    public final Function1 resolveVivoCnCameraFallbackOem;
    public final Function2 resolveVivoTargetOem;
    public final Function2 resolveVivoZaloAudioMode;
    public final boolean resumable;
    public final boolean ue;
    public final String vivoCnCameraFallbackOem;
    public final String vivoCnCameraMode;
    public final boolean vivoCnCameraRollbackOnly;
    public final boolean vivoPreKSuccessReboot;
    public final VivoRfLaunchSpec vivoRfSpec;
    public final String vivoTargetOem;
    public final String vivoZaloAudioMode;
    public final boolean wipeData;
    public final boolean writesEnabled;

    public FlashLaunchInput(File file, RomProfile romProfile, String str, Function0 function0, DeviceInfo deviceInfo, int i, String str2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, Boolean bool, String str3, String str4, String str5, boolean z9, String str6, Function2 function2, Function1 function1, Function2 function3, VivoRfLaunchSpec vivoRfLaunchSpec) {
        str.getClass();
        str2.getClass();
        str4.getClass();
        str6.getClass();
        this.job = file;
        this.profile = romProfile;
        this.preparedProfileHash = str;
        this.resolveHelperRunSha256 = function0;
        this.deviceInfo = deviceInfo;
        this.bootCount = i;
        this.knownBootStamp = str2;
        this.writesEnabled = z;
        this.wipeData = z2;
        this.pendingWorker = z3;
        this.resumable = z4;
        this.engineOwned = z5;
        this.cmtopus = z6;
        this.ue = z7;
        this.vivoPreKSuccessReboot = z8;
        this.keepLabRuntimeReady = bool;
        this.vivoTargetOem = str3;
        this.vivoCnCameraMode = str4;
        this.vivoCnCameraFallbackOem = str5;
        this.vivoCnCameraRollbackOnly = z9;
        this.vivoZaloAudioMode = str6;
        this.resolveVivoTargetOem = function2;
        this.resolveVivoCnCameraFallbackOem = function1;
        this.resolveVivoZaloAudioMode = function3;
        this.vivoRfSpec = vivoRfLaunchSpec;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FlashLaunchInput) {
            FlashLaunchInput flashLaunchInput = (FlashLaunchInput) obj;
            if (this.job.equals(flashLaunchInput.job) && this.profile == flashLaunchInput.profile && Intrinsics.areEqual(this.preparedProfileHash, flashLaunchInput.preparedProfileHash) && this.resolveHelperRunSha256.equals(flashLaunchInput.resolveHelperRunSha256) && this.deviceInfo.equals(flashLaunchInput.deviceInfo) && this.bootCount == flashLaunchInput.bootCount && Intrinsics.areEqual(this.knownBootStamp, flashLaunchInput.knownBootStamp) && this.writesEnabled == flashLaunchInput.writesEnabled && this.wipeData == flashLaunchInput.wipeData && this.pendingWorker == flashLaunchInput.pendingWorker && this.resumable == flashLaunchInput.resumable && this.engineOwned == flashLaunchInput.engineOwned && this.cmtopus == flashLaunchInput.cmtopus && this.ue == flashLaunchInput.ue && this.vivoPreKSuccessReboot == flashLaunchInput.vivoPreKSuccessReboot && Intrinsics.areEqual(this.keepLabRuntimeReady, flashLaunchInput.keepLabRuntimeReady) && Intrinsics.areEqual(this.vivoTargetOem, flashLaunchInput.vivoTargetOem) && Intrinsics.areEqual(this.vivoCnCameraMode, flashLaunchInput.vivoCnCameraMode) && this.vivoCnCameraFallbackOem.equals(flashLaunchInput.vivoCnCameraFallbackOem) && this.vivoCnCameraRollbackOnly == flashLaunchInput.vivoCnCameraRollbackOnly && Intrinsics.areEqual(this.vivoZaloAudioMode, flashLaunchInput.vivoZaloAudioMode) && this.resolveVivoTargetOem.equals(flashLaunchInput.resolveVivoTargetOem) && this.resolveVivoCnCameraFallbackOem.equals(flashLaunchInput.resolveVivoCnCameraFallbackOem) && this.resolveVivoZaloAudioMode.equals(flashLaunchInput.resolveVivoZaloAudioMode) && Intrinsics.areEqual(this.vivoRfSpec, flashLaunchInput.vivoRfSpec)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.bootCount, (this.deviceInfo.hashCode() + ((this.resolveHelperRunSha256.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m((this.profile.hashCode() + (this.job.hashCode() * 31)) * 31, 31, this.preparedProfileHash)) * 31)) * 31, 31), 31, this.knownBootStamp), 31, this.writesEnabled), 31, this.wipeData), 31, this.pendingWorker), 31, this.resumable), 31, this.engineOwned), 31, this.cmtopus), 31, this.ue), 31, this.vivoPreKSuccessReboot);
        Boolean bool = this.keepLabRuntimeReady;
        int iHashCode = (iM + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.vivoTargetOem;
        int iHashCode2 = (this.resolveVivoZaloAudioMode.hashCode() + ((this.resolveVivoCnCameraFallbackOem.hashCode() + ((this.resolveVivoTargetOem.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.vivoCnCameraMode), 31, this.vivoCnCameraFallbackOem), 31, this.vivoCnCameraRollbackOnly), 31, this.vivoZaloAudioMode)) * 31)) * 31)) * 31;
        VivoRfLaunchSpec vivoRfLaunchSpec = this.vivoRfSpec;
        return iHashCode2 + (vivoRfLaunchSpec != null ? vivoRfLaunchSpec.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FlashLaunchInput(job=");
        sb.append(this.job);
        sb.append(", profile=");
        sb.append(this.profile);
        sb.append(", preparedProfileHash=");
        sb.append(this.preparedProfileHash);
        sb.append(", resolveHelperRunSha256=");
        sb.append(this.resolveHelperRunSha256);
        sb.append(", deviceInfo=");
        sb.append(this.deviceInfo);
        sb.append(", bootCount=");
        sb.append(this.bootCount);
        sb.append(", knownBootStamp=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.knownBootStamp, ", writesEnabled=", this.writesEnabled, ", wipeData=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.wipeData, ", pendingWorker=", this.pendingWorker, ", resumable=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.resumable, ", engineOwned=", this.engineOwned, ", cmtopus=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.cmtopus, ", ue=", this.ue, ", vivoPreKSuccessReboot=");
        sb.append(this.vivoPreKSuccessReboot);
        sb.append(", keepLabRuntimeReady=");
        sb.append(this.keepLabRuntimeReady);
        sb.append(", vivoTargetOem=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.vivoTargetOem, ", vivoCnCameraMode=", this.vivoCnCameraMode, ", vivoCnCameraFallbackOem=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.vivoCnCameraFallbackOem, ", vivoCnCameraRollbackOnly=", this.vivoCnCameraRollbackOnly, ", vivoZaloAudioMode=");
        sb.append(this.vivoZaloAudioMode);
        sb.append(", resolveVivoTargetOem=");
        sb.append(this.resolveVivoTargetOem);
        sb.append(", resolveVivoCnCameraFallbackOem=");
        sb.append(this.resolveVivoCnCameraFallbackOem);
        sb.append(", resolveVivoZaloAudioMode=");
        sb.append(this.resolveVivoZaloAudioMode);
        sb.append(", vivoRfSpec=");
        sb.append(this.vivoRfSpec);
        sb.append(")");
        return sb.toString();
    }
}
