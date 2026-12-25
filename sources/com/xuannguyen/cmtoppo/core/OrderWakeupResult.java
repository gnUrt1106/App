package com.xuannguyen.cmtoppo.core;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public interface OrderWakeupResult {

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class Failed implements OrderWakeupResult {
        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Failed);
        }

        public final int hashCode() {
            return 0;
        }

        public final String toString() {
            return "Failed(statusCode=null, retryAfterMs=null)";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class Ok implements OrderWakeupResult {
        public boolean changed;
        public String etag;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Ok)) {
                return false;
            }
            Ok ok = (Ok) obj;
            return this.etag.equals(ok.etag) && this.changed == ok.changed;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.changed) + (this.etag.hashCode() * 31);
        }

        public final String toString() {
            return "Ok(etag=" + this.etag + ", changed=" + this.changed + ")";
        }
    }
}
