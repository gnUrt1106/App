package com.xuannguyen.cmtoppo.core;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public abstract class VivoNvBackupLookup {

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class Found extends VivoNvBackupLookup {
        public VivoRestoredBackup backup;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Found) && this.backup.equals(((Found) obj).backup);
        }

        public final int hashCode() {
            return this.backup.hashCode();
        }

        public final String toString() {
            return "Found(backup=" + this.backup + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class NotFound extends VivoNvBackupLookup {
        public static final NotFound INSTANCE = new NotFound();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof NotFound);
        }

        public final int hashCode() {
            return -101469933;
        }

        public final String toString() {
            return "NotFound";
        }
    }
}
