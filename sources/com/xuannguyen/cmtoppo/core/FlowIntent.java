package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public interface FlowIntent {

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class CnCamera implements FlowIntent {
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CnCamera)) {
                return false;
            }
            SimUpgrade simUpgrade = CnCameraMode.Companion;
            return true;
        }

        public final int hashCode() {
            return CnCameraMode.Rollback.hashCode();
        }

        public final String toString() {
            return "CnCamera(mode=" + CnCameraMode.Rollback + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class CnCameraWire implements FlowIntent {
        public String rawMode;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof CnCameraWire) && this.rawMode.equals(((CnCameraWire) obj).rawMode);
        }

        public final int hashCode() {
            return this.rawMode.hashCode();
        }

        public final String toString() {
            return ObjectListKt$$ExternalSyntheticOutline0.m("CnCameraWire(rawMode=", this.rawMode, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class RfWire implements FlowIntent {
        public String rawMode;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RfWire) && this.rawMode.equals(((RfWire) obj).rawMode);
        }

        public final int hashCode() {
            return this.rawMode.hashCode();
        }

        public final String toString() {
            return ObjectListKt$$ExternalSyntheticOutline0.m("RfWire(rawMode=", this.rawMode, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class TargetMarket implements FlowIntent {
        public String marketCode;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof TargetMarket) && this.marketCode.equals(((TargetMarket) obj).marketCode);
        }

        public final int hashCode() {
            return this.marketCode.hashCode();
        }

        public final String toString() {
            return ObjectListKt$$ExternalSyntheticOutline0.m("TargetMarket(marketCode=", this.marketCode, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class ZaloAudioRevert implements FlowIntent {
        public boolean revert;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ZaloAudioRevert) && this.revert == ((ZaloAudioRevert) obj).revert;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.revert);
        }

        public final String toString() {
            return "ZaloAudioRevert(revert=" + this.revert + ")";
        }
    }
}
