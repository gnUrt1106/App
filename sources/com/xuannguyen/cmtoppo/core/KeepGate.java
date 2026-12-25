package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import com.xuannguyen.cmtoppo.DeviceInfo;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.ULong;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public abstract class KeepGate {
    public static final Set manifestInjectedPartitions = ArraysKt.toSet(new String[]{"vendor", "odm", "boot"});

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class Cause {
        public static final /* synthetic */ Cause[] $VALUES;
        public static final Cause DeviceState;
        public static final Cause NoTargetValues;
        public static final Cause PhoneUnreadable;

        static {
            Cause cause = new Cause("PhoneUnreadable", 0);
            PhoneUnreadable = cause;
            Cause cause2 = new Cause("NoTargetValues", 1);
            NoTargetValues = cause2;
            Cause cause3 = new Cause("DeviceState", 2);
            DeviceState = cause3;
            Cause[] causeArr = {cause, cause2, cause3};
            $VALUES = causeArr;
            ResultKt.enumEntries(causeArr);
        }

        public static Cause valueOf(String str) {
            return (Cause) Enum.valueOf(Cause.class, str);
        }

        public static Cause[] values() {
            return (Cause[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class Cmp {
        public static final /* synthetic */ Cmp[] $VALUES;
        public static final Cmp Newer;
        public static final Cmp Ok;
        public static final Cmp Unreadable;

        static {
            Cmp cmp = new Cmp("Ok", 0);
            Ok = cmp;
            Cmp cmp2 = new Cmp("Newer", 1);
            Newer = cmp2;
            Cmp cmp3 = new Cmp("Unreadable", 2);
            Unreadable = cmp3;
            Cmp[] cmpArr = {cmp, cmp2, cmp3};
            $VALUES = cmpArr;
            ResultKt.enumEntries(cmpArr);
        }

        public static Cmp valueOf(String str) {
            return (Cmp) Enum.valueOf(Cmp.class, str);
        }

        public static Cmp[] values() {
            return (Cmp[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class Reason {
        public static final /* synthetic */ Reason[] $VALUES;
        public static final Reason Downgrade;
        public static final Reason NotEligible;
        public static final Reason NotVerified;

        static {
            Reason reason = new Reason("Downgrade", 0);
            Downgrade = reason;
            Reason reason2 = new Reason("NotVerified", 1);
            NotVerified = reason2;
            Reason reason3 = new Reason("NotEligible", 2);
            NotEligible = reason3;
            Reason[] reasonArr = {reason, reason2, reason3};
            $VALUES = reasonArr;
            ResultKt.enumEntries(reasonArr);
        }

        public static Reason valueOf(String str) {
            return (Reason) Enum.valueOf(Reason.class, str);
        }

        public static Reason[] values() {
            return (Reason[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public interface Result {

        /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
        public final class Hidden implements Result {
            public final Cause cause;
            public final String detail;
            public final Reason reason;

            public Hidden(Reason reason, String str, Cause cause) {
                this.reason = reason;
                this.detail = str;
                this.cause = cause;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Hidden)) {
                    return false;
                }
                Hidden hidden = (Hidden) obj;
                return this.reason == hidden.reason && Intrinsics.areEqual(this.detail, hidden.detail) && this.cause == hidden.cause;
            }

            public final int hashCode() {
                int iM = ObjectListKt$$ExternalSyntheticOutline0.m(this.reason.hashCode() * 31, 31, this.detail);
                Cause cause = this.cause;
                return iM + (cause == null ? 0 : cause.hashCode());
            }

            public final String toString() {
                return "Hidden(reason=" + this.reason + ", detail=" + this.detail + ", cause=" + this.cause + ")";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
        public final class Possible implements Result {
            public static final Possible INSTANCE = new Possible();
        }
    }

    public static Result check(DeviceInfo deviceInfo, GateTarget gateTarget, boolean z) {
        String strSubstring;
        ULong uLongOrNull;
        deviceInfo.getClass();
        String str = deviceInfo.securityPatch;
        if (!z) {
            return new Result.Hidden(Reason.NotVerified, "direction not in keepVerified", null);
        }
        if (gateTarget == null) {
            return new Result.Hidden(Reason.NotEligible, "package carries no gate values", Cause.NoTargetValues);
        }
        String str2 = gateTarget.securityPatch;
        int i = gateTarget.androidMajor;
        long j = gateTarget.maxTimestamp;
        if (gateTarget.downgrade) {
            return new Result.Hidden(Reason.Downgrade, "package is a declared downgrade", null);
        }
        if (splOk(str2)) {
            long j2 = 0;
            if (j > 0) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                boolean zSplOk = splOk(str);
                String str3 = deviceInfo.securityPatch;
                check$record(arrayList, arrayList2, "security_patch", str3, zSplOk ? str3.compareTo(str2) <= 0 ? Cmp.Ok : Cmp.Newer : Cmp.Unreadable, str2);
                if (zSplOk && str.equals(str2)) {
                    j2 = 86400;
                }
                String str4 = deviceInfo.buildDateUtc;
                long j3 = (-1) - j2;
                long j4 = Long.compareUnsigned(j, j3) <= 0 ? j + j2 : -1L;
                ULong uLongM660decimalJlBESG8 = m660decimalJlBESG8(str4);
                check$record(arrayList, arrayList2, "ro.build.date.utc", str4, uLongM660decimalJlBESG8 != null ? Long.compareUnsigned(uLongM660decimalJlBESG8.data, j4) <= 0 ? Cmp.Ok : Cmp.Newer : Cmp.Unreadable, String.valueOf(j));
                for (Map.Entry entry : gateTarget.partitionTimestamps.entrySet()) {
                    String str5 = (String) entry.getKey();
                    String str6 = (String) entry.getValue();
                    ULong uLongM660decimalJlBESG9 = m660decimalJlBESG8(str6);
                    if (uLongM660decimalJlBESG9 == null) {
                        return new Result.Hidden(Reason.NotEligible, ObjectListKt$$ExternalSyntheticOutline0.m("package partition timestamp malformed: ", str5), Cause.NoTargetValues);
                    }
                    long j5 = uLongM660decimalJlBESG9.data;
                    if (!manifestInjectedPartitions.contains(str5)) {
                        String str7 = (String) deviceInfo.partitionDates.get(str5);
                        if (str7 == null) {
                            str7 = "";
                        }
                        String str8 = str7;
                        String strM = ObjectListKt$$ExternalSyntheticOutline0.m("ro.", str5, ".build.date.utc");
                        long j6 = Long.compareUnsigned(j5, j3) <= 0 ? j5 + j2 : -1L;
                        ULong uLongM660decimalJlBESG10 = m660decimalJlBESG8(str8);
                        check$record(arrayList, arrayList2, strM, str8, uLongM660decimalJlBESG10 != null ? Long.compareUnsigned(uLongM660decimalJlBESG10.data, j6) <= 0 ? Cmp.Ok : Cmp.Newer : Cmp.Unreadable, str6);
                    }
                }
                String str9 = deviceInfo.androidRelease;
                int length = str9.length();
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        strSubstring = str9;
                        break;
                    }
                    char cCharAt = str9.charAt(i2);
                    if ('0' > cCharAt || cCharAt >= ':') {
                        strSubstring = str9.substring(0, i2);
                        break;
                    }
                    i2++;
                }
                if (strSubstring.length() <= 0 || strSubstring.length() >= 8 || !(strSubstring.length() == str9.length() || str9.charAt(strSubstring.length()) == '.')) {
                    uLongOrNull = null;
                } else {
                    uLongOrNull = UnsignedKt.toULongOrNull(strSubstring);
                    if (uLongOrNull == null) {
                        throw new NumberFormatException("Invalid number format: '" + strSubstring + '\'');
                    }
                    uLongOrNull.data = uLongOrNull.data;
                    VarHandle.storeStoreFence();
                }
                check$record(arrayList, arrayList2, "android_major", deviceInfo.androidRelease, uLongOrNull == null ? Cmp.Unreadable : Intrinsics.compare(uLongOrNull.data ^ Long.MIN_VALUE, ((long) i) ^ Long.MIN_VALUE) <= 0 ? Cmp.Ok : Cmp.Newer, String.valueOf(i));
                if (arrayList.isEmpty()) {
                    return !arrayList2.isEmpty() ? new Result.Hidden(Reason.NotEligible, "unreadable: ".concat(CollectionsKt.joinToString$default(arrayList2, "; ", null, null, null, 62)), Cause.PhoneUnreadable) : Result.Possible.INSTANCE;
                }
                return new Result.Hidden(Reason.Downgrade, CollectionsKt.joinToString$default(arrayList, "; ", null, null, null, 62), null);
            }
        }
        return new Result.Hidden(Reason.NotEligible, "package gate values malformed", Cause.NoTargetValues);
    }

    public static final void check$record(ArrayList arrayList, ArrayList arrayList2, String str, String str2, Cmp cmp, String str3) {
        int iOrdinal = cmp.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                arrayList.add(ObjectListKt$$ExternalSyntheticOutline0.m(str, " ", str2, " > ", str3));
                return;
            }
            if (iOrdinal != 2) {
                ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$1();
                return;
            }
            arrayList2.add(str + " '" + str2 + "'");
        }
    }

    /* JADX INFO: renamed from: decimal-JlBESG8, reason: not valid java name */
    public static ULong m660decimalJlBESG8(String str) {
        int length = str.length();
        if (1 > length || length >= 20) {
            str = null;
            break;
        }
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if ('0' > cCharAt || cCharAt >= ':') {
                str = null;
                break;
            }
        }
        if (str != null) {
            return UnsignedKt.toULongOrNull(str);
        }
        return null;
    }

    public static boolean splOk(String str) {
        if (str.length() == 10) {
            int i = 0;
            while (true) {
                if (i >= str.length()) {
                    if (str.charAt(4) != '-' || str.charAt(7) != '-') {
                        break;
                    }
                    return true;
                }
                if (!StringsKt.contains$default("0123456789-", str.charAt(i))) {
                    break;
                }
                i++;
            }
        }
        return false;
    }
}
