package com.xuannguyen.cmtoppo.download;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.net.URI;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.collections.builders.SetBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RomSource {
    public final long bytes;
    public final String filename;
    public final String hash;
    public final List mirrors;
    public final String url;

    public RomSource(String str, long j, String str2, String str3, List list) {
        Object objCreateFailure;
        this.filename = str;
        this.bytes = j;
        this.hash = str2;
        this.url = str3;
        this.mirrors = list;
        if (j <= 0 || !ErrorCode$EnumUnboxingLocalUtility.m726m("[a-f0-9]{64}", str2)) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            throw null;
        }
        Regex regex = DownloadState.HOST_LABEL_RE;
        if (!UnsignedKt.validDownloadUrl(str3, EmptySet.INSTANCE, str2)) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            throw null;
        }
        if (list.isEmpty() || !Intrinsics.areEqual(CollectionsKt.first(list), str3)) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            throw null;
        }
        if (list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str4 = (String) it.next();
            Regex regex2 = DownloadState.HOST_LABEL_RE;
            String str5 = this.hash;
            str4.getClass();
            str5.getClass();
            try {
                String host = new URI(StringsKt.trim(str4).toString()).getHost();
                if (host != null) {
                    objCreateFailure = host.toLowerCase(Locale.ROOT);
                    objCreateFailure.getClass();
                } else {
                    objCreateFailure = null;
                }
            } catch (Throwable th) {
                objCreateFailure = ResultKt.createFailure(th);
            }
            String str6 = (String) (objCreateFailure instanceof Result.Failure ? null : objCreateFailure);
            boolean zValidDownloadUrl = false;
            if (str6 != null && UnsignedKt.isSafeMirrorHost$app(str6)) {
                zValidDownloadUrl = UnsignedKt.validDownloadUrl(str4, TuplesKt.setOf(str6), str5);
            }
            if (!zValidDownloadUrl) {
                Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                throw null;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RomSource)) {
            return false;
        }
        RomSource romSource = (RomSource) obj;
        return Intrinsics.areEqual(this.filename, romSource.filename) && this.bytes == romSource.bytes && Intrinsics.areEqual(this.hash, romSource.hash) && Intrinsics.areEqual(this.url, romSource.url) && Intrinsics.areEqual(this.mirrors, romSource.mirrors);
    }

    public final SetBuilder getAllowedHosts() {
        Object objCreateFailure;
        SetBuilder setBuilder = new SetBuilder();
        setBuilder.add("rom.choimaytau.com");
        Iterator it = this.mirrors.iterator();
        while (it.hasNext()) {
            try {
                String host = new URI((String) it.next()).getHost();
                if (host != null) {
                    objCreateFailure = host.toLowerCase(Locale.ROOT);
                    objCreateFailure.getClass();
                } else {
                    objCreateFailure = null;
                }
            } catch (Throwable th) {
                objCreateFailure = ResultKt.createFailure(th);
            }
            if (objCreateFailure instanceof Result.Failure) {
                objCreateFailure = null;
            }
            String str = (String) objCreateFailure;
            if (str != null) {
                Regex regex = DownloadState.HOST_LABEL_RE;
                String str2 = UnsignedKt.isSafeMirrorHost$app(str) ? str : null;
                if (str2 != null) {
                    setBuilder.add(str2);
                }
            }
        }
        return TuplesKt.build(setBuilder);
    }

    public final List getOrderedUrls() {
        return CollectionsKt.distinct(this.mirrors);
    }

    public final int hashCode() {
        return this.mirrors.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.bytes, this.filename.hashCode() * 31, 31), 31, this.hash), 31, this.url);
    }

    public final JSONObject toJson() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("filename", this.filename).put("bytes", this.bytes).put("sha256", this.hash).put("url", this.url);
        List list = this.mirrors;
        if (list.size() > 1) {
            jSONObjectPut.put("mirrors", new JSONArray((Collection) list));
        }
        jSONObjectPut.getClass();
        return jSONObjectPut;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RomSource(filename=");
        sb.append(this.filename);
        sb.append(", bytes=");
        sb.append(this.bytes);
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, ", hash=", this.hash, ", url=", this.url);
        sb.append(", mirrors=");
        sb.append(this.mirrors);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ RomSource(long j, String str, String str2, String str3) {
        this(str, j, str2, str3, UnsignedKt.listOf(str3));
    }
}
