package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public interface LeaseProof {

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class Absent implements LeaseProof {
        public static final Absent INSTANCE = new Absent();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Absent);
        }

        public final int hashCode() {
            return -57602525;
        }

        public final String toString() {
            return "Absent";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class LockedLive implements LeaseProof {
        public String bootStamp;
        public String phase;
        public int pid;
        public String profileHash;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LockedLive)) {
                return false;
            }
            LockedLive lockedLive = (LockedLive) obj;
            return Intrinsics.areEqual(this.profileHash, lockedLive.profileHash) && Intrinsics.areEqual(this.phase, lockedLive.phase) && this.pid == lockedLive.pid && Intrinsics.areEqual(this.bootStamp, lockedLive.bootStamp);
        }

        public final int hashCode() {
            return this.bootStamp.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(this.pid, ObjectListKt$$ExternalSyntheticOutline0.m(this.profileHash.hashCode() * 31, 31, this.phase), 31);
        }

        public final String toString() {
            String str = this.profileHash;
            String str2 = this.phase;
            int i = this.pid;
            String str3 = this.bootStamp;
            StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("LockedLive(profileHash=", str, ", phase=", str2, ", pid=");
            sbM3m.append(i);
            sbM3m.append(", bootStamp=");
            sbM3m.append(str3);
            sbM3m.append(")");
            return sbM3m.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class UnlockedExited implements LeaseProof {
        public String bootStamp;
        public String phase;
        public int pid;
        public String profileHash;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UnlockedExited)) {
                return false;
            }
            UnlockedExited unlockedExited = (UnlockedExited) obj;
            return Intrinsics.areEqual(this.profileHash, unlockedExited.profileHash) && Intrinsics.areEqual(this.phase, unlockedExited.phase) && this.pid == unlockedExited.pid && Intrinsics.areEqual(this.bootStamp, unlockedExited.bootStamp);
        }

        public final int hashCode() {
            return this.bootStamp.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(this.pid, ObjectListKt$$ExternalSyntheticOutline0.m(this.profileHash.hashCode() * 31, 31, this.phase), 31);
        }

        public final String toString() {
            String str = this.profileHash;
            String str2 = this.phase;
            int i = this.pid;
            String str3 = this.bootStamp;
            StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("UnlockedExited(profileHash=", str, ", phase=", str2, ", pid=");
            sbM3m.append(i);
            sbM3m.append(", bootStamp=");
            sbM3m.append(str3);
            sbM3m.append(")");
            return sbM3m.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class Unreadable implements LeaseProof {
        public String reason;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Unreadable) && this.reason.equals(((Unreadable) obj).reason);
        }

        public final int hashCode() {
            return this.reason.hashCode();
        }

        public final String toString() {
            return ObjectListKt$$ExternalSyntheticOutline0.m("Unreadable(reason=", this.reason, ")");
        }
    }
}
