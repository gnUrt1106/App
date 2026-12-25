package com.xuannguyen.cmtoppo.service;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import com.xuannguyen.cmtoppo.core.RomProfileKt;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class AppUpdate {
    public static final Regex APK_HOST_RE = new Regex("^(?:[a-z0-9](?:[a-z0-9-]{0,61}[a-z0-9])?\\.)+[a-z]{2,63}$");
    public static final Object etagLock = new Object();
    public static volatile String lastEtag;
    public static volatile AppUpdate lastRelease;
    public static volatile String lastScope;
    public long bytes;
    public String notesEn;
    public String notesVi;
    public String sha256;
    public String url;
    public long versionCode;
    public String versionName;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class ErrorKind {
        public static final /* synthetic */ ErrorKind[] $VALUES;
        public static final ErrorKind DownloadFailed;
        public static final ErrorKind InstallFailed;
        public static final ErrorKind InvalidPackage;
        public static final ErrorKind PrivateCache;
        public static final ErrorKind RomSessionActive;
        public static final ErrorKind SignerMismatch;
        public static final ErrorKind StorageLow;

        static {
            ErrorKind errorKind = new ErrorKind("PrivateCache", 0);
            PrivateCache = errorKind;
            ErrorKind errorKind2 = new ErrorKind("RomSessionActive", 1);
            RomSessionActive = errorKind2;
            ErrorKind errorKind3 = new ErrorKind("StorageLow", 2);
            StorageLow = errorKind3;
            ErrorKind errorKind4 = new ErrorKind("SignerMismatch", 3);
            SignerMismatch = errorKind4;
            ErrorKind errorKind5 = new ErrorKind("InvalidPackage", 4);
            InvalidPackage = errorKind5;
            ErrorKind errorKind6 = new ErrorKind("InstallFailed", 5);
            InstallFailed = errorKind6;
            ErrorKind errorKind7 = new ErrorKind("DownloadFailed", 6);
            DownloadFailed = errorKind7;
            ErrorKind[] errorKindArr = {errorKind, errorKind2, errorKind3, errorKind4, errorKind5, errorKind6, errorKind7};
            $VALUES = errorKindArr;
            ResultKt.enumEntries(errorKindArr);
        }

        public static ErrorKind valueOf(String str) {
            return (ErrorKind) Enum.valueOf(ErrorKind.class, str);
        }

        public static ErrorKind[] values() {
            return (ErrorKind[]) $VALUES.clone();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppUpdate)) {
            return false;
        }
        AppUpdate appUpdate = (AppUpdate) obj;
        return this.versionCode == appUpdate.versionCode && this.versionName.equals(appUpdate.versionName) && this.bytes == appUpdate.bytes && this.sha256.equals(appUpdate.sha256) && this.url.equals(appUpdate.url) && this.notesVi.equals(appUpdate.notesVi) && this.notesEn.equals(appUpdate.notesEn);
    }

    public final int hashCode() {
        return this.notesEn.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.bytes, ObjectListKt$$ExternalSyntheticOutline0.m(Long.hashCode(this.versionCode) * 31, 31, this.versionName), 31), 31, this.sha256), 31, this.url), 31, this.notesVi);
    }

    public final boolean sameArtifact(AppUpdate appUpdate) {
        return this.versionCode == appUpdate.versionCode && this.versionName.equals(appUpdate.versionName) && this.bytes == appUpdate.bytes && this.sha256.equals(appUpdate.sha256) && this.url.equals(appUpdate.url);
    }

    public final JSONObject toJson() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("versionCode", this.versionCode).put("versionName", this.versionName).put("bytes", this.bytes).put("sha256", this.sha256).put("url", this.url).put("notes", new JSONObject().put("vi", this.notesVi).put("en", this.notesEn));
        jSONObjectPut.getClass();
        return jSONObjectPut;
    }

    public final String toString() {
        long j = this.versionCode;
        String str = this.versionName;
        long j2 = this.bytes;
        String str2 = this.sha256;
        String str3 = this.url;
        String str4 = this.notesVi;
        String str5 = this.notesEn;
        StringBuilder sb = new StringBuilder("AppUpdate(versionCode=");
        sb.append(j);
        sb.append(", versionName=");
        sb.append(str);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", bytes=", j2, ", sha256=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, str2, ", url=", str3, ", notesVi=");
        sb.append(str4);
        sb.append(", notesEn=");
        sb.append(str5);
        sb.append(")");
        return sb.toString();
    }

    public final void verify(Context context, File file, Function0 function0) throws PackageManager.NameNotFoundException {
        context.getClass();
        function0.invoke();
        if (file.length() != this.bytes || !RomProfileKt.sha256(new FileInputStream(file)).equals(this.sha256)) {
            Util$$ExternalSyntheticLambda2.m$1("APK_HASH_MISMATCH");
            return;
        }
        function0.invoke();
        PackageManager.PackageInfoFlags packageInfoFlagsOf = PackageManager.PackageInfoFlags.of(134217728L);
        packageInfoFlagsOf.getClass();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), packageInfoFlagsOf);
        packageInfo.getClass();
        PackageInfo packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), packageInfoFlagsOf);
        if (packageArchiveInfo == null) {
            Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
            return;
        }
        if (Intrinsics.areEqual(packageArchiveInfo.packageName, context.getPackageName())) {
            long longVersionCode = packageArchiveInfo.getLongVersionCode();
            long j = this.versionCode;
            if (longVersionCode == j && j > packageInfo.getLongVersionCode() && Intrinsics.areEqual(packageArchiveInfo.versionName, this.versionName)) {
                SigningInfo signingInfo = packageInfo.signingInfo;
                if (signingInfo == null) {
                    Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
                    return;
                }
                SigningInfo signingInfo2 = packageArchiveInfo.signingInfo;
                if (signingInfo2 == null) {
                    Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
                    return;
                }
                Signature[] apkContentsSigners = signingInfo.getApkContentsSigners();
                apkContentsSigners.getClass();
                ArrayList arrayList = new ArrayList(apkContentsSigners.length);
                for (Signature signature : apkContentsSigners) {
                    arrayList.add(signature.toCharsString());
                }
                Set set = CollectionsKt.toSet(arrayList);
                Signature[] apkContentsSigners2 = signingInfo2.getApkContentsSigners();
                apkContentsSigners2.getClass();
                ArrayList arrayList2 = new ArrayList(apkContentsSigners2.length);
                for (Signature signature2 : apkContentsSigners2) {
                    arrayList2.add(signature2.toCharsString());
                }
                Set set2 = CollectionsKt.toSet(arrayList2);
                Signature[] signingCertificateHistory = signingInfo2.getSigningCertificateHistory();
                if (signingCertificateHistory == null) {
                    signingCertificateHistory = new Signature[0];
                }
                ArrayList arrayList3 = new ArrayList(signingCertificateHistory.length);
                for (Signature signature3 : signingCertificateHistory) {
                    arrayList3.add(signature3.toCharsString());
                }
                Set set3 = CollectionsKt.toSet(arrayList3);
                if (set.isEmpty() || set2.isEmpty() || !(set.equals(set2) || (set2.size() == 1 && set3.containsAll(set)))) {
                    Util$$ExternalSyntheticLambda2.m$1("APK_SIGNER_MISMATCH");
                    return;
                } else {
                    function0.invoke();
                    return;
                }
            }
        }
        Util$$ExternalSyntheticLambda2.m$1("APK_VERSION_MISMATCH");
    }
}
