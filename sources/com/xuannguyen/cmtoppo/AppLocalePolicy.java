package com.xuannguyen.cmtoppo;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AppLocalePolicy {
    public static final Set VIETNAM_TIMEZONES = ArraysKt.toSet(new String[]{"asia/ho_chi_minh", "asia/saigon", "asia/hanoi"});

    public static String activeUiLanguageTag(String str, String str2) {
        str.getClass();
        if (StringsKt.isBlank(str)) {
            str = str2;
        }
        return primaryLanguageSubtag(str).equals("vi") ? "vi" : "en";
    }

    public static boolean hasVietnamCountryIso(String str) {
        List listSplit$default = StringsKt.split$default(str, new char[]{','});
        if (!listSplit$default.isEmpty()) {
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                if (StringsKt__StringsJVMKt.equals(StringsKt.trim((String) it.next()).toString(), "vn")) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean hasVietnamMcc(String str) {
        List listSplit$default = StringsKt.split$default(str, new char[]{','});
        if (!listSplit$default.isEmpty()) {
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                String string = StringsKt.trim((String) it.next()).toString();
                int length = string.length();
                if (3 <= length && length < 7) {
                    int i = 0;
                    while (true) {
                        if (i >= string.length()) {
                            if (!StringsKt__StringsJVMKt.startsWith(string, "452", false)) {
                                break;
                            }
                            return true;
                        }
                        if (!Character.isDigit(string.charAt(i))) {
                            break;
                        }
                        i++;
                    }
                }
            }
        }
        return false;
    }

    public static String joinSignalTokens(String str, String str2) {
        List listListOf = UnsignedKt.listOf((Object[]) new String[]{StringsKt.trim(str).toString(), StringsKt.trim(str2).toString()});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.joinToString$default(arrayList, ",", null, null, null, 62);
    }

    public static String primaryLanguageSubtag(String str) {
        String lowerCase;
        String str2 = (String) CollectionsKt.firstOrNull(StringsKt.split$default(StringsKt.trim(str).toString(), new char[]{'-', '_'}));
        if (str2 != null) {
            Locale locale = Locale.ROOT;
            locale.getClass();
            lowerCase = str2.toLowerCase(locale);
            lowerCase.getClass();
        } else {
            lowerCase = null;
        }
        return lowerCase == null ? "" : lowerCase;
    }

    public static String readSystemProperty(String str) {
        Object objCreateFailure;
        try {
            Object objInvoke = Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
            objCreateFailure = objInvoke instanceof String ? (String) objInvoke : null;
            if (objCreateFailure == null) {
                objCreateFailure = "";
            }
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        return (String) (objCreateFailure instanceof Result.Failure ? "" : objCreateFailure);
    }
}
