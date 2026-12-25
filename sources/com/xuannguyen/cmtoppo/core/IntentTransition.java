package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public interface IntentTransition {

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class Applied implements IntentTransition {
        public final boolean invalidatePackageReady;
        public final boolean resetPrechecks;
        public final ReversibleFlowUi ui;

        public Applied(ReversibleFlowUi reversibleFlowUi, boolean z, boolean z2) {
            this.ui = reversibleFlowUi;
            this.invalidatePackageReady = z;
            this.resetPrechecks = z2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Applied)) {
                return false;
            }
            Applied applied = (Applied) obj;
            return Intrinsics.areEqual(this.ui, applied.ui) && this.invalidatePackageReady == applied.invalidatePackageReady && this.resetPrechecks == applied.resetPrechecks;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.resetPrechecks) + ObjectListKt$$ExternalSyntheticOutline0.m(this.ui.hashCode() * 31, 31, this.invalidatePackageReady);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Applied(ui=");
            sb.append(this.ui);
            sb.append(", invalidatePackageReady=");
            sb.append(this.invalidatePackageReady);
            sb.append(", resetPrechecks=");
            return ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.resetPrechecks, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class Ignored implements IntentTransition {
        public static final Ignored INSTANCE = new Ignored();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Ignored);
        }

        public final int hashCode() {
            return -1509325137;
        }

        public final String toString() {
            return "Ignored";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class Rejected implements IntentTransition {
        public Throwable cause;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Rejected) && this.cause.equals(((Rejected) obj).cause);
        }

        public final int hashCode() {
            return this.cause.hashCode();
        }

        public final String toString() {
            return "Rejected(cause=" + this.cause + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class RequiresFreshProfileJob implements IntentTransition {
        public RomProfile targetProfile;

        public RequiresFreshProfileJob(RomProfile romProfile) {
            romProfile.getClass();
            this.targetProfile = romProfile;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RequiresFreshProfileJob) && Intrinsics.areEqual(this.targetProfile, ((RequiresFreshProfileJob) obj).targetProfile);
        }

        public final int hashCode() {
            return this.targetProfile.hashCode();
        }

        public final String toString() {
            return "RequiresFreshProfileJob(targetProfile=" + this.targetProfile + ")";
        }
    }
}
