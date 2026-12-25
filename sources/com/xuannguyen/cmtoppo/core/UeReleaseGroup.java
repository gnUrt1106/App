package com.xuannguyen.cmtoppo.core;

import androidx.tracing.Trace;
import com.xuannguyen.cmtoppo.DeviceInfo;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class UeReleaseGroup {
    public RomProfile keepProfile;
    public String key;
    public RomProfile wipeProfile;

    public final boolean contains(RomProfile romProfile) {
        romProfile.getClass();
        String str = romProfile.hash;
        RomProfile romProfile2 = this.wipeProfile;
        if (Intrinsics.areEqual(romProfile2 != null ? romProfile2.hash : null, str)) {
            return true;
        }
        RomProfile romProfile3 = this.keepProfile;
        return Intrinsics.areEqual(romProfile3 != null ? romProfile3.hash : null, str);
    }

    public final RomProfile defaultProfile() {
        RomProfile romProfile = this.keepProfile;
        if (romProfile != null && romProfile.getVivoDeviceNotice()) {
            return romProfile;
        }
        RomProfile romProfile2 = this.wipeProfile;
        if (romProfile2 != null) {
            return romProfile2;
        }
        if (romProfile != null) {
            return romProfile;
        }
        Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
        return null;
    }

    public final boolean enabled(DeviceInfo deviceInfo, Pair pair) {
        deviceInfo.getClass();
        return getCanWipe() || Intrinsics.areEqual(gate(deviceInfo, pair), KeepGate.Result.Possible.INSTANCE);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UeReleaseGroup)) {
            return false;
        }
        UeReleaseGroup ueReleaseGroup = (UeReleaseGroup) obj;
        return this.key.equals(ueReleaseGroup.key) && Intrinsics.areEqual(this.wipeProfile, ueReleaseGroup.wipeProfile) && Intrinsics.areEqual(this.keepProfile, ueReleaseGroup.keepProfile);
    }

    public final KeepGate.Result gate(DeviceInfo deviceInfo, Pair pair) {
        KeepGate.Result.Hidden hidden;
        deviceInfo.getClass();
        RomProfile romProfile = this.keepProfile;
        if (romProfile == null) {
            return null;
        }
        if (pair != null) {
            if (!Intrinsics.areEqual(pair.first, romProfile.hash)) {
                pair = null;
            }
            if (pair != null && (hidden = (KeepGate.Result.Hidden) pair.second) != null) {
                return hidden;
            }
        }
        return Trace.keepGate(romProfile, deviceInfo, null);
    }

    public final boolean getCanWipe() {
        RomProfile romProfile;
        return this.wipeProfile != null || ((romProfile = this.keepProfile) != null && romProfile.optionalWipe);
    }

    public final RomProfile getPrimary() {
        RomProfile romProfile = this.wipeProfile;
        RomProfile romProfile2 = this.keepProfile;
        if (romProfile2 != null && romProfile2.getVivoDeviceNotice() && romProfile != null && romProfile.getVivoDeviceNoticeWipe()) {
            return romProfile2;
        }
        if (romProfile != null) {
            return romProfile;
        }
        if (romProfile2 != null) {
            return romProfile2;
        }
        Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
        return null;
    }

    public final int hashCode() {
        int iHashCode = this.key.hashCode() * 31;
        RomProfile romProfile = this.wipeProfile;
        int iHashCode2 = (iHashCode + (romProfile == null ? 0 : romProfile.hashCode())) * 31;
        RomProfile romProfile2 = this.keepProfile;
        return iHashCode2 + (romProfile2 != null ? romProfile2.hashCode() : 0);
    }

    public final String toString() {
        return "UeReleaseGroup(key=" + this.key + ", wipeProfile=" + this.wipeProfile + ", keepProfile=" + this.keepProfile + ")";
    }
}
