package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.UiText;
import com.xuannguyen.cmtoppo.UiTextKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class CoreEvent {
    public long done;
    public String image;
    public String phase;
    public int pid;
    public long time;
    public long total;

    public final UiText displaySummary(boolean z, boolean z2, boolean z3) {
        String str = this.phase;
        if (z3 && Intrinsics.areEqual(str, "vivo_rf_upgrade_at")) {
            return UiTextKt.text(R.string.vivo_event_rf_revert_at, new Object[0]);
        }
        if (z3 && Intrinsics.areEqual(str, "vivo_rf_upgrade_done")) {
            return UiTextKt.text(R.string.vivo_event_rf_revert_done, new Object[0]);
        }
        if (z2) {
            return getLabel();
        }
        if (!z) {
            String str2 = this.image;
            return (StringsKt.isBlank(str2) || ArraysKt.toSet(new String[]{"vivo_rf_autotune_stage", "vivo_cn_camera"}).contains(str)) ? getLabel() : UiTextKt.text(R.string.event_image, getLabel(), str2);
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -867130499) {
            if (iHashCode != -208405204) {
                if (iHashCode == 1603008732 && str.equals("writing")) {
                    return UiTextKt.text(R.string.sim_writing, new Object[0]);
                }
            } else if (str.equals("image_verified")) {
                return UiTextKt.text(R.string.sim_image_verified, new Object[0]);
            }
        } else if (str.equals("readback")) {
            return UiTextKt.text(R.string.sim_verifying, new Object[0]);
        }
        return getLabel();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoreEvent)) {
            return false;
        }
        CoreEvent coreEvent = (CoreEvent) obj;
        return Intrinsics.areEqual(this.phase, coreEvent.phase) && Intrinsics.areEqual(this.image, coreEvent.image) && this.done == coreEvent.done && this.total == coreEvent.total && this.time == coreEvent.time && this.pid == coreEvent.pid;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0048, code lost:
    
        if (r10.equals("checking_source") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
    
        if (r10.equals("reading_source") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005a, code lost:
    
        if (r10.equals("checking_images") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0063, code lost:
    
        if (r10.equals("readback") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0066, code lost:
    
        r2 = r2;
        r10 = java.lang.Double.valueOf(r2 / 1000000.0d);
        r4 = java.lang.Double.valueOf(r0 / 1000000.0d);
        r2 = r2 * 100.0d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007f, code lost:
    
        if (r0 >= 1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0081, code lost:
    
        r0 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x009a, code lost:
    
        return com.xuannguyen.cmtoppo.UiTextKt.text(com.devsync.app.R.string.event_bytes, r10, r4, java.lang.Integer.valueOf(kotlin.UnsignedKt.coerceIn((int) (r2 / r0), 0, 100)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a1, code lost:
    
        if (r10.equals("verifying") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00bf, code lost:
    
        return com.xuannguyen.cmtoppo.UiTextKt.text(com.devsync.app.R.string.event_partitions, java.lang.Long.valueOf(r2), java.lang.Long.valueOf(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0016, code lost:
    
        if (r10.equals("writing") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0020, code lost:
    
        if (r10.equals("hashing") == false) goto L35;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.xuannguyen.cmtoppo.UiText getDetail() {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.core.CoreEvent.getDetail():com.xuannguyen.cmtoppo.UiText");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x01e5, code lost:
    
        if (r6.equals("vivo_nv_backup_verified") == false) goto L434;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0253, code lost:
    
        if (r6.equals("vivo_done") == false) goto L434;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x02c1, code lost:
    
        if (r6.equals("vivo_post_fix_rf_upgrade") == false) goto L434;
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x0406, code lost:
    
        if (r6.equals("vivo_post_fix_started") == false) goto L434;
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x0449, code lost:
    
        if (r6.equals("sim_restoring") == false) goto L434;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x0456, code lost:
    
        return com.xuannguyen.cmtoppo.UiTextKt.text(com.devsync.app.R.string.sim_restoring, new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x0471, code lost:
    
        if (r6.equals("vivo_stage") == false) goto L434;
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x04f3, code lost:
    
        if (r6.equals("vivo_post_fix") == false) goto L434;
     */
    /* JADX WARN: Code restructure failed: missing block: B:331:0x0500, code lost:
    
        return com.xuannguyen.cmtoppo.UiTextKt.text(com.devsync.app.R.string.vivo_event_postfix_started, new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:353:0x0557, code lost:
    
        if (r6.equals("vivo_post_fix_passed") == false) goto L434;
     */
    /* JADX WARN: Code restructure failed: missing block: B:356:0x0564, code lost:
    
        return com.xuannguyen.cmtoppo.UiTextKt.text(com.devsync.app.R.string.vivo_event_postfix_passed, new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:403:0x061f, code lost:
    
        if (r6.equals("vivo_staging") == false) goto L434;
     */
    /* JADX WARN: Code restructure failed: missing block: B:406:0x062c, code lost:
    
        return com.xuannguyen.cmtoppo.UiTextKt.text(com.devsync.app.R.string.vivo_event_staging, new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:413:0x0646, code lost:
    
        if (r6.equals("vivo_nv_backup") == false) goto L434;
     */
    /* JADX WARN: Code restructure failed: missing block: B:416:0x0652, code lost:
    
        return com.xuannguyen.cmtoppo.UiTextKt.text(com.devsync.app.R.string.vivo_event_nv_backup, new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:433:0x068f, code lost:
    
        if (r6.equals("vivo_rf_upgrade_at") == false) goto L434;
     */
    /* JADX WARN: Code restructure failed: missing block: B:437:0x06a6, code lost:
    
        return com.xuannguyen.cmtoppo.UiTextKt.text(com.devsync.app.R.string.vivo_event_rf_at, new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001d, code lost:
    
        if (r6.equals("sim_rollback") == false) goto L434;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
    
        if (r6.equals("sim_restored") == false) goto L434;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.xuannguyen.cmtoppo.UiText getLabel() {
        /*
            Method dump skipped, instruction units count: 2064
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.core.CoreEvent.getLabel():com.xuannguyen.cmtoppo.UiText");
    }

    public final int hashCode() {
        return Integer.hashCode(this.pid) + ObjectListKt$$ExternalSyntheticOutline0.m(this.time, ObjectListKt$$ExternalSyntheticOutline0.m(this.total, ObjectListKt$$ExternalSyntheticOutline0.m(this.done, ObjectListKt$$ExternalSyntheticOutline0.m(this.phase.hashCode() * 31, 31, this.image), 31), 31), 31);
    }

    public final String toString() {
        String str = this.phase;
        String str2 = this.image;
        long j = this.done;
        long j2 = this.total;
        long j3 = this.time;
        int i = this.pid;
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("CoreEvent(phase=", str, ", image=", str2, ", done=");
        sbM3m.append(j);
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, ", total=", j2, ", time=");
        sbM3m.append(j3);
        sbM3m.append(", pid=");
        sbM3m.append(i);
        sbM3m.append(")");
        return sbM3m.toString();
    }
}
