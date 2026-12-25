package com.xuannguyen.cmtoppo.core;

import kotlin.Pair;
import kotlin.UnsignedKt;
import kotlin.collections.ReversedListReadOnly;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public abstract class UeEngineProgress {
    public static final Regex STATUS_LINE = new Regex("onStatusUpdate\\(UPDATE_STATUS_([A-Z_]+)\\s*\\(\\d+\\),\\s*([0-9]+(?:\\.[0-9]+)?)\\)");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x0059 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x00ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00ae  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static int overallPercent(int i, String str, String str2, Float f) {
        int iFloatValue;
        if (StringsKt__StringsJVMKt.startsWith(str, "engine_cancel", false)) {
            return 0;
        }
        int iCoerceIn = UnsignedKt.coerceIn(i, 0, 100);
        switch (str.hashCode()) {
            case -2032236924:
                if (str.equals("engine_installing")) {
                    Float fValueOf = f != null ? Float.valueOf(UnsignedKt.coerceIn(f.floatValue(), 0.0f, 1.0f)) : null;
                    if (str2 != null) {
                        switch (str2) {
                            case "FINALIZING":
                                iFloatValue = ((int) ((fValueOf != null ? fValueOf.floatValue() : 0.0f) * 6.0f)) + 88;
                                break;
                            case "UPDATED_NEED_REBOOT":
                                iFloatValue = 94;
                                break;
                            case "DOWNLOADING":
                                iFloatValue = ((int) ((fValueOf != null ? fValueOf.floatValue() : 0.0f) * 83.0f)) + 5;
                                break;
                            case "VERIFYING":
                                iFloatValue = ((int) ((fValueOf != null ? fValueOf.floatValue() : 0.0f) * 6.0f)) + 88;
                                break;
                            default:
                                iFloatValue = 5;
                                break;
                        }
                    } else {
                        iFloatValue = 5;
                    }
                    return Math.max(iCoerceIn, UnsignedKt.coerceIn(iFloatValue, 5, 94));
                }
                return iCoerceIn;
            case -1651926260:
                if (str.equals("engine_verifying")) {
                    return Math.max(iCoerceIn, 3);
                }
                return iCoerceIn;
            case -891470067:
                if (str.equals("engine_activating")) {
                    return Math.max(iCoerceIn, 98);
                }
                return iCoerceIn;
            case 72991165:
                if (str.equals("engine_installed")) {
                    return Math.max(iCoerceIn, 95);
                }
                return iCoerceIn;
            case 248337428:
                if (str.equals("engine_activated")) {
                    return 100;
                }
                return iCoerceIn;
            default:
                return iCoerceIn;
        }
    }

    public static Pair parseCallbackLine(String str) {
        Float fValueOf;
        str.getClass();
        MatcherMatchResult matcherMatchResultFind$default = Regex.find$default(STATUS_LINE, str);
        if (matcherMatchResultFind$default == null) {
            return null;
        }
        String str2 = (String) ((ReversedListReadOnly) matcherMatchResultFind$default.getGroupValues()).get(1);
        String str3 = (String) ((ReversedListReadOnly) matcherMatchResultFind$default.getGroupValues()).get(2);
        str3.getClass();
        try {
            fValueOf = StringsKt__StringNumberConversionsJVMKt.isValidFloat$StringsKt__StringNumberConversionsJVMKt(str3) ? Float.valueOf(Float.parseFloat(str3)) : null;
        } catch (NumberFormatException unused) {
        }
        if (fValueOf == null) {
            return null;
        }
        float fFloatValue = fValueOf.floatValue();
        if (Float.isNaN(fFloatValue) || fFloatValue < 0.0f || fFloatValue > 1.0f) {
            return null;
        }
        return new Pair(str2, fValueOf);
    }
}
