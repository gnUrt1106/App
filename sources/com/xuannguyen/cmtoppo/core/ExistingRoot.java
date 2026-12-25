package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Base64;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;
import kotlin.text.LinesIterator;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class ExistingRoot {
    public static final ExistingRoot INSTANCE = new ExistingRoot();
    public static final Regex CAP_EFF_LINE = new Regex("^CapEff:\\s*([0-9a-fA-F]{1,16})$");
    public static final Regex K5_SCRIPT_PATH_REGEX = new Regex("^/[A-Za-z0-9._/-]+$");
    public static final Regex K5_SHA256_REGEX = new Regex("^[a-f0-9]{64}$");
    public static final Regex K5_TOKEN_REGEX = new Regex("^[A-Za-z0-9_-]+$");

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class BeforeSend extends IOException {
    }

    public static String commandScript$app(String str, String str2) {
        Base64.Encoder encoder = Base64.getEncoder();
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        bytes.getClass();
        return ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m3m("printf '\\nCMT_BEGIN_", str2, "\\n'; ( test \"$(id -u)\" = 0 || exit 126; printf '%s' '", encoder.encodeToString(bytes), "' | base64 -d | sh ) 2>&1; cmt_rc=$?; printf '\\nCMT_END_"), str2, ":%s\\n' \"$cmt_rc\"\n");
    }

    public static boolean confirmed(String str) {
        LinesIterator linesIterator;
        str.getClass();
        Iterator it = StringsKt.lineSequence(str).iterator();
        do {
            linesIterator = (LinesIterator) it;
            if (!linesIterator.hasNext()) {
                return false;
            }
        } while (!Intrinsics.areEqual(StringsKt.trim((String) linesIterator.next()).toString(), "CMT_ROOT_UID_0"));
        return true;
    }

    public static String fileCommandScript$app$default(ExistingRoot existingRoot, String str, String str2, String str3) {
        if (!K5_TOKEN_REGEX.matches(str3)) {
            Util$$ExternalSyntheticLambda2.m("Invalid root token");
            return null;
        }
        if (!K5_SCRIPT_PATH_REGEX.matches(str)) {
            Util$$ExternalSyntheticLambda2.m("Invalid root script path");
            return null;
        }
        if (!K5_SHA256_REGEX.matches(str2)) {
            Util$$ExternalSyntheticLambda2.m("Invalid root script hash");
            return null;
        }
        String strM = ObjectListKt$$ExternalSyntheticOutline0.m("p=\"", str, "\"; test ! -L \"$p\" && test -f \"$p\" && test \"$(stat -c %h \"$p\")\" = 1 && case \"$(stat -c %u \"$p\")\" in 0|2000) ;; *) exit 126 ;; esac && test \"$(sha256sum \"$p\" | cut -d ' ' -f 1)\" = \"", str2, "\" || exit 126; sh \"$p\"; rc=$?; rm -f \"$p\"; exit $rc");
        Base64.Encoder encoder = Base64.getEncoder();
        byte[] bytes = strM.getBytes(Charsets.UTF_8);
        bytes.getClass();
        return ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m3m("printf '\\nCMT_BEGIN_", str3, "\\n'; ( test \"$(id -u)\" = 0 || exit 126; printf '%s' '", encoder.encodeToString(bytes), "' | base64 -d | sh ) 2>&1; cmt_rc=$?; printf '\\nCMT_END_"), str3, ":%s\\n' \"$cmt_rc\"\n");
    }

    public static String k5FileCommandScript$app$default(ExistingRoot existingRoot, String str, String str2, String str3) {
        if (!K5_TOKEN_REGEX.matches(str3)) {
            Util$$ExternalSyntheticLambda2.m("Invalid k5 token");
            return null;
        }
        if (!K5_SCRIPT_PATH_REGEX.matches(str)) {
            Util$$ExternalSyntheticLambda2.m("Invalid k5 script path");
            return null;
        }
        if (K5_SHA256_REGEX.matches(str2)) {
            return ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m3m("printf '\\nCMT_BEGIN_", str3, "\\n'; ( test \"$(/system/bin/id -u)\" = 0 || exit 126; /system/bin/runcon u:r:shell:s0 /system/bin/timeout 86400 /system/bin/sh -c ", ObjectListKt$$ExternalSyntheticOutline0.m("'", StringsKt__StringsJVMKt.replace$default(ObjectListKt$$ExternalSyntheticOutline0.m("for _f in /proc/$$/fd/*; do _n=${_f##*/}; case \"$_n\" in [3-9]) eval \"exec ${_n}>&-\" 2>/dev/null || true ;; esac; done; p=\"", str, "\"; test ! -L \"$p\" && test -f \"$p\" && test \"$(stat -c %h \"$p\")\" = 1 && case \"$(stat -c %u \"$p\")\" in 0|2000) ;; *) exit 126 ;; esac && test \"$(sha256sum \"$p\" | cut -d \" \" -f 1)\" = \"", str2, "\" || exit 126; /system/bin/sh \"$p\"; rc=$?; rm -f \"$p\"; exit $rc"), "'", "'\\''"), "'"), " ) 2>&1; cmt_rc=$?; printf '\\nCMT_END_"), str3, ":%s\\n' \"$cmt_rc\"");
        }
        Util$$ExternalSyntheticLambda2.m("Invalid k5 script hash");
        return null;
    }

    public static String k5InlineCommandScript$app$default(String str, String str2) {
        if (!K5_TOKEN_REGEX.matches(str2)) {
            Util$$ExternalSyntheticLambda2.m("Invalid k5 token");
            return null;
        }
        Base64.Encoder encoder = Base64.getEncoder();
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        bytes.getClass();
        return ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m3m("printf '\\nCMT_BEGIN_", str2, "\\n'; ( test \"$(/system/bin/id -u)\" = 0 || exit 126; /system/bin/runcon u:r:shell:s0 /system/bin/timeout 86400 /system/bin/sh -c ", ObjectListKt$$ExternalSyntheticOutline0.m("'", StringsKt__StringsJVMKt.replace$default("for _f in /proc/$$/fd/*; do _n=${_f##*/}; case \"$_n\" in [3-9]) eval \"exec ${_n}>&-\" 2>/dev/null || true ;; esac; done; printf %s \"" + encoder.encodeToString(bytes) + "\" | base64 -d | /system/bin/sh", "'", "'\\''"), "'"), " ) 2>&1; cmt_rc=$?; printf '\\nCMT_END_"), str2, ":%s\\n' \"$cmt_rc\"");
    }

    public static String readReply$app(InputStream inputStream, String str, String str2, Function0 function0) throws IOException {
        int iIndexOf;
        inputStream.getClass();
        StringBuilder sb = new StringBuilder();
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
        char[] cArr = new char[4096];
        boolean z = false;
        while (true) {
            function0.invoke();
            int i = inputStreamReader.read(cArr);
            if (i < 0) {
                throw new EOFException("Kênh root đóng trước khi xác nhận kết quả; không tự chạy lại.");
            }
            sb.append(cArr, 0, i);
            if (!z) {
                int iIndexOf2 = sb.indexOf(str);
                if (iIndexOf2 >= 0) {
                    sb.delete(0, str.length() + iIndexOf2);
                    z = true;
                } else if (sb.length() > 262144) {
                    Util$$ExternalSyntheticLambda2.m$1("Root start marker exceeds limit");
                    return null;
                }
            }
            int length = sb.length() - (str2.length() + 131076);
            if (length > 0) {
                if (Character.isLowSurrogate(sb.charAt(length))) {
                    length++;
                }
                sb.delete(0, length);
            }
            int iIndexOf3 = sb.indexOf(str2);
            if (iIndexOf3 >= 0 && (iIndexOf = sb.indexOf("\n", str2.length() + iIndexOf3)) >= 0) {
                String strSubstring = sb.substring(str2.length() + iIndexOf3, iIndexOf);
                strSubstring.getClass();
                Integer intOrNull = StringsKt__StringsJVMKt.toIntOrNull(strSubstring);
                if (intOrNull == null || !new IntRange(0, 255, 1).contains(intOrNull.intValue())) {
                    Util$$ExternalSyntheticLambda2.m$1("Invalid root completion status");
                    return null;
                }
                int i2 = iIndexOf3 - 131072;
                int i3 = i2 >= 0 ? i2 : 0;
                if (i3 > 0 && Character.isLowSurrogate(sb.charAt(i3))) {
                    i3++;
                }
                String strSubstring2 = sb.substring(i3, iIndexOf3);
                if (intOrNull.intValue() == 0) {
                    strSubstring2.getClass();
                    return strSubstring2;
                }
                strSubstring2.getClass();
                String strTakeLast = StringsKt.takeLast(4096, strSubstring2);
                if (StringsKt.isBlank(strTakeLast)) {
                    strTakeLast = "Root command failed (" + intOrNull + ")";
                }
                Util$$ExternalSyntheticLambda2.m((Object) strTakeLast);
                return null;
            }
        }
    }
}
