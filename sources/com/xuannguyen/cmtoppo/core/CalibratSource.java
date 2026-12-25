package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public abstract class CalibratSource {

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class OnDeviceFallback extends CalibratSource {
        public final boolean ea56Present;

        public OnDeviceFallback(boolean z) {
            this.ea56Present = z;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof OnDeviceFallback) && this.ea56Present == ((OnDeviceFallback) obj).ea56Present;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.ea56Present);
        }

        public final String toString() {
            return "OnDeviceFallback(ea56Present=" + this.ea56Present + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class Vault extends CalibratSource {
        public String backupId;
        public boolean ea56Present;
        public int fileCount;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Vault)) {
                return false;
            }
            Vault vault = (Vault) obj;
            return this.backupId.equals(vault.backupId) && this.fileCount == vault.fileCount && this.ea56Present == vault.ea56Present;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.ea56Present) + ObjectListKt$$ExternalSyntheticOutline0.m(this.fileCount, this.backupId.hashCode() * 31, 31);
        }

        public final String toString() {
            String str = this.backupId;
            int i = this.fileCount;
            boolean z = this.ea56Present;
            StringBuilder sb = new StringBuilder("Vault(backupId=");
            sb.append(str);
            sb.append(", fileCount=");
            sb.append(i);
            sb.append(", ea56Present=");
            return ObjectListKt$$ExternalSyntheticOutline0.m(sb, z, ")");
        }
    }
}
