package com.xuannguyen.cmtoppo.download;

import android.content.Context;
import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.BuildConfig;
import com.xuannguyen.cmtoppo.UiText;
import com.xuannguyen.cmtoppo.UiTextKt;
import com.xuannguyen.cmtoppo.core.JobStore;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.RuntimePackage;
import com.xuannguyen.cmtoppo.core.RuntimeStore;
import com.xuannguyen.cmtoppo.core.SimUpgrade;
import java.io.File;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.conscrypt.PSKKeyManager;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class DownloadState {
    public static final Regex HOST_LABEL_RE = new Regex("^[a-z0-9](?:[a-z0-9-]{0,61}[a-z0-9])?$");
    public static final Regex IPV4_RE = new Regex("^\\d+(?:\\.\\d+){3}$");
    public static final List RESERVED_SUFFIXES = UnsignedKt.listOf((Object[]) new String[]{".local", ".internal", ".localhost", ".arpa"});
    public final boolean allowMetered;
    public final long bytesPerSecond;
    public final long done;
    public final String hash;
    public final String jobId;
    public final String message;
    public final List mirrors;
    public final String profile;
    public final RomSource source;
    public final String stage;
    public final long total;
    public final UiText uiMessage;

    public DownloadState(String str, String str2, String str3, String str4, long j, long j2, String str5, long j3, UiText uiText, boolean z, RomSource romSource, List list) {
        str2.getClass();
        str3.getClass();
        this.jobId = str;
        this.profile = str2;
        this.hash = str3;
        this.stage = str4;
        this.done = j;
        this.total = j2;
        this.message = str5;
        this.bytesPerSecond = j3;
        this.uiMessage = uiText;
        this.allowMetered = z;
        this.source = romSource;
        this.mirrors = list;
        if (romSource != null && !Intrinsics.areEqual(romSource.hash, str3)) {
            Util$$ExternalSyntheticLambda2.m("Download source hash changed");
            throw null;
        }
        if (romSource == null || list.isEmpty() || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!UnsignedKt.validDownloadUrl((String) it.next(), this.source.getAllowedHosts(), this.source.hash)) {
                Util$$ExternalSyntheticLambda2.m("Download mirrors contain an untrusted or invalid URL");
                throw null;
            }
        }
    }

    public static DownloadState copy$default(DownloadState downloadState, String str, long j, long j2, long j3, UiText uiText, int i) {
        String str2 = downloadState.jobId;
        String str3 = downloadState.profile;
        String str4 = downloadState.hash;
        String str5 = (i & 8) != 0 ? downloadState.stage : str;
        long j4 = (i & 16) != 0 ? downloadState.done : j;
        long j5 = (i & 32) != 0 ? downloadState.total : j2;
        String str6 = downloadState.message;
        long j6 = (i & 128) != 0 ? downloadState.bytesPerSecond : j3;
        UiText uiText2 = (i & PSKKeyManager.MAX_KEY_LENGTH_BYTES) != 0 ? downloadState.uiMessage : uiText;
        boolean z = (i & 512) != 0 ? downloadState.allowMetered : true;
        RomSource romSource = downloadState.source;
        List list = downloadState.mirrors;
        downloadState.getClass();
        str3.getClass();
        str4.getClass();
        return new DownloadState(str2, str3, str4, str5, j4, j5, str6, j6, uiText2, z, romSource, list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DownloadState)) {
            return false;
        }
        DownloadState downloadState = (DownloadState) obj;
        return this.jobId.equals(downloadState.jobId) && Intrinsics.areEqual(this.profile, downloadState.profile) && Intrinsics.areEqual(this.hash, downloadState.hash) && this.stage.equals(downloadState.stage) && this.done == downloadState.done && this.total == downloadState.total && this.message.equals(downloadState.message) && this.bytesPerSecond == downloadState.bytesPerSecond && Intrinsics.areEqual(this.uiMessage, downloadState.uiMessage) && this.allowMetered == downloadState.allowMetered && Intrinsics.areEqual(this.source, downloadState.source) && this.mirrors.equals(downloadState.mirrors);
    }

    public final boolean getActive() {
        return ArraysKt.toSet(new String[]{"queued", "downloading", "waiting", "waiting_wifi", "verifying", "extracting", "stopping"}).contains(this.stage);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:45:0x0091  */
    public final UiText getDisplayText() {
        int i;
        UiText uiText = this.uiMessage;
        if (uiText != null) {
            return uiText;
        }
        switch (this.stage) {
            case "verifying":
                i = R.string.download_verifying;
                break;
            case "downloading":
                i = R.string.download_running;
                break;
            case "paused":
                i = R.string.download_paused;
                break;
            case "queued":
                i = R.string.download_queued;
                break;
            case "ready":
                i = R.string.download_ready;
                break;
            case "cancelled":
                i = R.string.preparation_canceled;
                break;
            case "extracting":
                i = R.string.download_extracting;
                break;
            case "waiting":
                i = R.string.download_waiting;
                break;
            case "stopping":
                i = R.string.download_stopping;
                break;
            case "waiting_wifi":
                i = R.string.download_waiting_wifi;
                break;
            default:
                i = R.string.download_failed;
                break;
        }
        return UiText.copy$default(UiTextKt.text(i, new Object[0]), 0, null, this.message, null, 11);
    }

    public final List getEffectiveMirrors() {
        List listDistinct = this.mirrors;
        if (listDistinct.isEmpty()) {
            RomSource romSource = this.source;
            listDistinct = romSource != null ? CollectionsKt.distinct(romSource.mirrors) : null;
            if (listDistinct == null) {
                listDistinct = EmptyList.INSTANCE;
            }
        }
        return CollectionsKt.distinct(listDistinct);
    }

    public final boolean getPending() {
        return !ArraysKt.toSet(new String[]{"ready", "cancelled"}).contains(this.stage);
    }

    public final int hashCode() {
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m(this.bytesPerSecond, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.total, ObjectListKt$$ExternalSyntheticOutline0.m(this.done, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.jobId.hashCode() * 31, 31, this.profile), 31, this.hash), 31, this.stage), 31), 31), 31, this.message), 31);
        UiText uiText = this.uiMessage;
        int iM2 = ObjectListKt$$ExternalSyntheticOutline0.m((iM + (uiText == null ? 0 : uiText.hashCode())) * 31, 31, this.allowMetered);
        RomSource romSource = this.source;
        return this.mirrors.hashCode() + ((iM2 + (romSource != null ? romSource.hashCode() : 0)) * 31);
    }

    public final RomSource resolveSource(Context context) {
        RuntimePackage runtimePackage;
        context.getClass();
        RomSource romSource = this.source;
        if (romSource == null) {
            File file = new File(context.getNoBackupFilesDir(), "runtime");
            byte[] bArrDecode = Base64.getDecoder().decode(BuildConfig.RUNTIME_PUBLIC_KEY);
            bArrDecode.getClass();
            byte[] bArrDecode2 = Base64.getDecoder().decode(BuildConfig.LICENSE_PUBLIC_KEY);
            bArrDecode2.getClass();
            RomProfile romProfileRestore = new RuntimeStore(file, bArrDecode, bArrDecode2, "").restore(new File(context.getNoBackupFilesDir(), "jobs/".concat(this.jobId)));
            romSource = (romProfileRestore == null || (runtimePackage = romProfileRestore.runtime) == null) ? null : runtimePackage.archive;
            if (romSource == null) {
                return UnsignedKt.load(context, this.profile, this.hash);
            }
        }
        return romSource;
    }

    public final void save(Context context) throws JSONException {
        context.getClass();
        SimUpgrade simUpgrade = JobStore.Companion;
        File fileStateFile = UnsignedKt.stateFile(context);
        JSONObject jSONObjectPut = new JSONObject().put("job", this.jobId).put("profile", this.profile).put("hash", this.hash).put("stage", this.stage).put("done", this.done).put("total", this.total).put("message", this.message).put("speed", this.bytesPerSecond).put("allowMetered", this.allowMetered);
        UiText uiText = this.uiMessage;
        if (uiText != null) {
            jSONObjectPut.put("uiText", uiText.toJson(context));
        }
        RomSource romSource = this.source;
        if (romSource != null) {
            jSONObjectPut.put("source", romSource.toJson());
        }
        if (getEffectiveMirrors().size() > 1) {
            jSONObjectPut.put("mirrors", new JSONArray((Collection) getEffectiveMirrors()));
        }
        ErrorCode$EnumUnboxingLocalUtility.m(fileStateFile, jSONObjectPut);
    }

    public final String toString() {
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("DownloadState(jobId=", this.jobId, ", profile=", this.profile, ", hash=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, this.hash, ", stage=", this.stage, ", done=");
        sbM3m.append(this.done);
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, ", total=", this.total, ", message=");
        sbM3m.append(this.message);
        sbM3m.append(", bytesPerSecond=");
        sbM3m.append(this.bytesPerSecond);
        sbM3m.append(", uiMessage=");
        sbM3m.append(this.uiMessage);
        sbM3m.append(", allowMetered=");
        sbM3m.append(this.allowMetered);
        sbM3m.append(", source=");
        sbM3m.append(this.source);
        sbM3m.append(", mirrors=");
        sbM3m.append(this.mirrors);
        sbM3m.append(")");
        return sbM3m.toString();
    }
}
