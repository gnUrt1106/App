package com.xuannguyen.cmtoppo.core;

import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.collections.ReversedListReadOnly;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public abstract class UeKernelStatusKt {
    public static final Regex KERNEL_RELEASE_REGEX = new Regex("^(\\d+)\\.(\\d+)\\.(\\d+)(?:-android(\\d+)-(\\d+))?");
    public static final Regex KERNEL_BUILD_REGEX = new Regex("-(abogki|ab)(\\d+)(?:[-.\\s]|$)", RegexOption.IGNORE_CASE);

    public static final int compareVersionParts(List list, List list2) {
        int iMax = Math.max(list.size(), list2.size());
        int i = 0;
        while (i < iMax) {
            int iIntValue = ((Number) ((i < 0 || i >= list.size()) ? 0 : list.get(i))).intValue();
            int iIntValue2 = ((Number) ((i < 0 || i >= list2.size()) ? 0 : list2.get(i))).intValue();
            if (iIntValue != iIntValue2) {
                return Intrinsics.compare(iIntValue, iIntValue2);
            }
            i++;
        }
        return 0;
    }

    public static final boolean isGenericMajorFloor(ArrayList arrayList) {
        if (arrayList.size() < 2) {
            return false;
        }
        List listDrop = CollectionsKt.drop(arrayList, 1);
        if (!listDrop.isEmpty()) {
            Iterator it = listDrop.iterator();
            while (it.hasNext()) {
                if (((Number) it.next()).intValue() != 0) {
                    return false;
                }
            }
        }
        return true;
    }

    public static final ParsedKernelRelease parseKernelRelease(String str) {
        Integer intOrNull;
        String lowerCase;
        String str2;
        String str3;
        String strM = ErrorCode$EnumUnboxingLocalUtility.m(str, str);
        MatcherMatchResult matcherMatchResultFind$default = Regex.find$default(KERNEL_RELEASE_REGEX, strM);
        Long longOrNull = null;
        if (matcherMatchResultFind$default != null && (intOrNull = StringsKt__StringsJVMKt.toIntOrNull((String) ((ReversedListReadOnly) matcherMatchResultFind$default.getGroupValues()).get(1))) != null) {
            int iIntValue = intOrNull.intValue();
            Integer intOrNull2 = StringsKt__StringsJVMKt.toIntOrNull((String) ((ReversedListReadOnly) matcherMatchResultFind$default.getGroupValues()).get(2));
            if (intOrNull2 != null) {
                int iIntValue2 = intOrNull2.intValue();
                Integer intOrNull3 = StringsKt__StringsJVMKt.toIntOrNull((String) ((ReversedListReadOnly) matcherMatchResultFind$default.getGroupValues()).get(3));
                if (intOrNull3 != null) {
                    int iIntValue3 = intOrNull3.intValue();
                    Object obj = ((ReversedListReadOnly) matcherMatchResultFind$default.getGroupValues()).get(4);
                    if (((String) obj).length() <= 0) {
                        obj = null;
                    }
                    String str4 = (String) obj;
                    Integer intOrNull4 = str4 != null ? StringsKt__StringsJVMKt.toIntOrNull(str4) : null;
                    Object obj2 = ((ReversedListReadOnly) matcherMatchResultFind$default.getGroupValues()).get(5);
                    if (((String) obj2).length() <= 0) {
                        obj2 = null;
                    }
                    String str5 = (String) obj2;
                    Integer intOrNull5 = str5 != null ? StringsKt__StringsJVMKt.toIntOrNull(str5) : null;
                    MatcherMatchResult matcherMatchResultFind$default2 = Regex.find$default(KERNEL_BUILD_REGEX, strM);
                    if (matcherMatchResultFind$default2 == null || (str3 = (String) ((ReversedListReadOnly) matcherMatchResultFind$default2.getGroupValues()).get(1)) == null) {
                        lowerCase = null;
                    } else {
                        lowerCase = str3.toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                    }
                    if (matcherMatchResultFind$default2 != null && (str2 = (String) ((ReversedListReadOnly) matcherMatchResultFind$default2.getGroupValues()).get(2)) != null) {
                        longOrNull = StringsKt__StringsJVMKt.toLongOrNull(10, str2);
                    }
                    ParsedKernelRelease parsedKernelRelease = new ParsedKernelRelease();
                    parsedKernelRelease.major = iIntValue;
                    parsedKernelRelease.minor = iIntValue2;
                    parsedKernelRelease.patch = iIntValue3;
                    parsedKernelRelease.androidApi = intOrNull4;
                    parsedKernelRelease.androidGen = intOrNull5;
                    parsedKernelRelease.buildFamily = lowerCase;
                    parsedKernelRelease.buildNumber = longOrNull;
                    VarHandle.storeStoreFence();
                    return parsedKernelRelease;
                }
            }
        }
        return null;
    }

    public static final ArrayList trimWildcardCeiling(List list) {
        if (list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list);
        while (arrayList.size() > 1 && ((Number) CollectionsKt.last(arrayList)).intValue() >= 99) {
            arrayList.remove(arrayList.size() - 1);
        }
        if (arrayList.size() != 1 || list.size() < 2 || ((Number) list.get(1)).intValue() < 99) {
            return arrayList;
        }
        return null;
    }
}
