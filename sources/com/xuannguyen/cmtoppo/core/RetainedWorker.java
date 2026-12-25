package com.xuannguyen.cmtoppo.core;

import com.xuannguyen.cmtoppo.service.License;
import java.io.File;
import java.io.FileInputStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.util.List;
import java.util.UUID;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public abstract class RetainedWorker {
    public static final Regex HEX_64 = new Regex("[a-f0-9]{64}");

    public static boolean cancelRepair(License license, String str, RuntimePackage runtimePackage) {
        List list = license.fields;
        return Intrinsics.areEqual(list.get(8), "engine-cancel") && runtimePackage != null && runtimePackage.acceptsCancelHelper$app((String) list.get(10), str);
    }

    public static Pair decodePlanSpec(String str) {
        int iIndexOf$default = StringsKt.indexOf$default(str, ':', 0, 6);
        if (iIndexOf$default < 0) {
            return new Pair(str, str);
        }
        String strSubstring = str.substring(0, iIndexOf$default);
        String strSubstring2 = str.substring(iIndexOf$default + 1);
        if (StringsKt.isBlank(strSubstring2)) {
            strSubstring2 = strSubstring;
        }
        return new Pair(strSubstring, strSubstring2);
    }

    public static String leasePrefix(License license, String str, RuntimePackage runtimePackage) {
        str.getClass();
        List list = license.fields;
        if (Intrinsics.areEqual(list.get(4), str)) {
            return (Intrinsics.areEqual(list.get(8), "run") || cancelRepair(license, str, runtimePackage)) ? "license" : "retained-run-".concat(str);
        }
        Util$$ExternalSyntheticLambda2.m$1("CMT_WORKER_OTHER_DEPLOYMENT");
        return null;
    }

    public static byte[] read(File file, int i) {
        if (Files.isRegularFile(file.toPath(), LinkOption.NOFOLLOW_LINKS)) {
            long j = i;
            long length = file.length();
            if (1 <= length && length <= j) {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    byte[] nBytes = fileInputStream.readNBytes(i + 1);
                    fileInputStream.close();
                    if (nBytes.length <= i) {
                        return nBytes;
                    }
                    Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                    return null;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        ResultKt.closeFinally(fileInputStream, th);
                        throw th2;
                    }
                }
            }
        }
        Util$$ExternalSyntheticLambda2.m("CMT_WORKER_RECEIPT_UNAVAILABLE");
        return null;
    }

    public static boolean transactionAllowed(int i) {
        return ArraysKt.toSet(new Integer[]{0, 5, 7, 9, 10, 11, 13, 20, 21, 22, 23, 24, 28, 39, 43, 44, 45, 57, 16777114}).contains(Integer.valueOf(i - 1));
    }

    public static void verify(License license, byte[] bArr, String str, String str2, String str3, String str4, String str5, String str6, long j, RuntimePackage runtimePackage, String str7) {
        String string = str6;
        List list = license.fields;
        str.getClass();
        str2.getClass();
        str4.getClass();
        str5.getClass();
        List<String> listListOf = UnsignedKt.listOf((Object[]) new String[]{str, str2, str4, str5, string});
        if (!listListOf.isEmpty()) {
            for (String str8 : listListOf) {
                if (!ErrorCode$EnumUnboxingLocalUtility.m727m("[a-f0-9]{64}", str8, str8)) {
                    Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                    return;
                }
            }
        }
        if (!Intrinsics.areEqual(UUID.fromString(str3).toString(), str3)) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return;
        }
        Long longOrNull = StringsKt__StringsJVMKt.toLongOrNull((String) list.get(7));
        if (longOrNull == null) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_WORKER_RECEIPT_FORMAT");
            return;
        }
        long jLongValue = longOrNull.longValue();
        if (1 > jLongValue || jLongValue > j + 960 || !Intrinsics.areEqual(list.get(10), string)) {
            Util$$ExternalSyntheticLambda2.m("CMT_WORKER_RECEIPT_BINDING");
            return;
        }
        String str9 = cancelRepair(license, str3, runtimePackage) ? "engine-cancel" : "run";
        if (runtimePackage != null) {
            if (str9.equals("engine-cancel")) {
                string = runtimePackage.getFlags().getString("cmt-core");
            }
            string.getClass();
            runtimePackage.verifyBinding(str, str5, string, "run", str3, str7);
        }
        license.verify(bArr, str, str2, str3, str4, str9, str5, jLongValue - 1);
    }

    public static void verifyPreAdmissionRoot(License license, byte[] bArr, String str, String str2, String str3, String str4, String str5, String str6, long j, RuntimePackage runtimePackage, String str7) {
        List list = license.fields;
        str.getClass();
        str2.getClass();
        str4.getClass();
        str5.getClass();
        List<String> listListOf = UnsignedKt.listOf((Object[]) new String[]{str, str2, str4, str5, str6});
        if (!listListOf.isEmpty()) {
            for (String str8 : listListOf) {
                if (!ErrorCode$EnumUnboxingLocalUtility.m727m("[a-f0-9]{64}", str8, str8)) {
                    Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                    return;
                }
            }
        }
        if (!Intrinsics.areEqual(UUID.fromString(str3).toString(), str3)) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return;
        }
        if (!Intrinsics.areEqual(list.get(8), "root")) {
            Util$$ExternalSyntheticLambda2.m("CMT_WORKER_RECEIPT_BINDING");
            return;
        }
        Long longOrNull = StringsKt__StringsJVMKt.toLongOrNull((String) list.get(7));
        if (longOrNull == null) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_WORKER_RECEIPT_FORMAT");
            return;
        }
        long jLongValue = longOrNull.longValue();
        if (1 > jLongValue || jLongValue > j + 960 || !Intrinsics.areEqual(list.get(10), str6)) {
            Util$$ExternalSyntheticLambda2.m("CMT_WORKER_RECEIPT_BINDING");
            return;
        }
        if (runtimePackage != null) {
            runtimePackage.verifyBinding(str, str5, str6, "root", str3, str7);
        }
        license.verify(bArr, str, str2, str3, str4, "root", str5, jLongValue - 1);
    }
}
