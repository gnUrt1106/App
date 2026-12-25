package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.tracing.Trace;
import com.xuannguyen.cmtoppo.BuildConfig;
import com.xuannguyen.cmtoppo.DeviceInfo;
import com.xuannguyen.cmtoppo.download.RomSource;
import java.lang.invoke.VarHandle;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public abstract class UeCatalog {
    public static final Regex HEX64 = new Regex("^[a-f0-9]{64}$");
    public static final Set KINDS = ArraysKt.toSet(new String[]{"async", "async_tcp", "x9", "manual", "n6root"});
    public static final Regex TMP_PATH = new Regex("^/data/local/tmp/[A-Za-z0-9._/-]{1,96}$");
    public static final Regex LITE_RELEASE_LABEL = new Regex("\\s*\\((?:thử nghiệm|nghiệm thu|trial|experimental)\\)|(?:,\\s*|\\s+|^)(?:thử nghiệm|nghiệm thu|trial|experimental)\\b(?::\\s*)?", RegexOption.IGNORE_CASE);

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class Accepted {
        public final String currency;
        public final List debug;
        public final Instant expiresAt;
        public final String id;
        public final JSONArray items;
        public final List kernelRoots;
        public final List liteRuntimes;
        public final String region;
        public final List upgradeHints;
        public final JSONArray usdtWallets;
        public final long version;

        public Accepted(String str, long j, Instant instant, JSONArray jSONArray, List list, List list2, String str2, String str3, JSONArray jSONArray2, List list3, List list4) {
            this.id = str;
            this.version = j;
            this.expiresAt = instant;
            this.items = jSONArray;
            this.debug = list;
            this.kernelRoots = list2;
            this.region = str2;
            this.currency = str3;
            this.usdtWallets = jSONArray2;
            this.liteRuntimes = list3;
            this.upgradeHints = list4;
        }

        public final String itemsJson() throws JSONException {
            JSONObject jSONObjectPut = new JSONObject().put("items", this.items);
            String str = this.region;
            if (str != null) {
                jSONObjectPut.put("region", str);
            }
            String str2 = this.currency;
            if (str2 != null) {
                jSONObjectPut.put("currency", str2);
            }
            JSONArray jSONArray = this.usdtWallets;
            if (jSONArray != null) {
                jSONObjectPut.put("usdtWallets", jSONArray);
            }
            String string = jSONObjectPut.toString();
            string.getClass();
            return string;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class Debug {
        public String kind;
        public Instant until;
        public String value;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Debug)) {
                return false;
            }
            Debug debug = (Debug) obj;
            return this.kind.equals(debug.kind) && this.value.equals(debug.value) && this.until.equals(debug.until);
        }

        public final int hashCode() {
            return this.until.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(this.kind.hashCode() * 31, 31, this.value);
        }

        public final String toString() {
            String str = this.kind;
            String str2 = this.value;
            Instant instant = this.until;
            StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("Debug(kind=", str, ", value=", str2, ", until=");
            sbM3m.append(instant);
            sbM3m.append(")");
            return sbM3m.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class KernelRoot {
        public String deviceId;
        public String id;
        public ArrayList kernels;
        public int maxBytes;
        public String n6SuPath;
        public String n6WorkDir;
        public boolean needsMemfd;
        public List products;
        public String region;
        public String rootKind;
        public Integer rootMinUptimeSeconds;
        public Integer rootSettleSeconds;
        public String rootSha256;
        public boolean singleFirePerBoot;
        public String versionMax;
        public String versionMin;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof KernelRoot)) {
                return false;
            }
            KernelRoot kernelRoot = (KernelRoot) obj;
            return this.id.equals(kernelRoot.id) && this.deviceId.equals(kernelRoot.deviceId) && Intrinsics.areEqual(this.region, kernelRoot.region) && this.products.equals(kernelRoot.products) && this.kernels.equals(kernelRoot.kernels) && Intrinsics.areEqual(this.versionMin, kernelRoot.versionMin) && Intrinsics.areEqual(this.versionMax, kernelRoot.versionMax) && this.rootKind.equals(kernelRoot.rootKind) && this.rootSha256.equals(kernelRoot.rootSha256) && this.needsMemfd == kernelRoot.needsMemfd && this.maxBytes == kernelRoot.maxBytes && Intrinsics.areEqual(this.rootMinUptimeSeconds, kernelRoot.rootMinUptimeSeconds) && Intrinsics.areEqual(this.rootSettleSeconds, kernelRoot.rootSettleSeconds) && Intrinsics.areEqual(this.n6WorkDir, kernelRoot.n6WorkDir) && Intrinsics.areEqual(this.n6SuPath, kernelRoot.n6SuPath) && this.singleFirePerBoot == kernelRoot.singleFirePerBoot;
        }

        public final int hashCode() {
            int iM = ObjectListKt$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.deviceId);
            String str = this.region;
            int iHashCode = (this.kernels.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(this.products, (iM + (str == null ? 0 : str.hashCode())) * 31, 31)) * 31;
            String str2 = this.versionMin;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.versionMax;
            int iM2 = ObjectListKt$$ExternalSyntheticOutline0.m(this.maxBytes, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.rootKind), 31, this.rootSha256), 31, this.needsMemfd), 31);
            Integer num = this.rootMinUptimeSeconds;
            int iHashCode3 = (iM2 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.rootSettleSeconds;
            int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
            String str4 = this.n6WorkDir;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.n6SuPath;
            return Boolean.hashCode(this.singleFirePerBoot) + ((iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31);
        }

        public final String toString() {
            String str = this.id;
            String str2 = this.deviceId;
            String str3 = this.region;
            List list = this.products;
            ArrayList arrayList = this.kernels;
            String str4 = this.versionMin;
            String str5 = this.versionMax;
            String str6 = this.rootKind;
            String str7 = this.rootSha256;
            boolean z = this.needsMemfd;
            int i = this.maxBytes;
            Integer num = this.rootMinUptimeSeconds;
            Integer num2 = this.rootSettleSeconds;
            String str8 = this.n6WorkDir;
            String str9 = this.n6SuPath;
            boolean z2 = this.singleFirePerBoot;
            StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("KernelRoot(id=", str, ", deviceId=", str2, ", region=");
            sbM3m.append(str3);
            sbM3m.append(", products=");
            sbM3m.append(list);
            sbM3m.append(", kernels=");
            sbM3m.append(arrayList);
            sbM3m.append(", versionMin=");
            sbM3m.append(str4);
            sbM3m.append(", versionMax=");
            ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, str5, ", rootKind=", str6, ", rootSha256=");
            ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, str7, ", needsMemfd=", z, ", maxBytes=");
            sbM3m.append(i);
            sbM3m.append(", rootMinUptimeSeconds=");
            sbM3m.append(num);
            sbM3m.append(", rootSettleSeconds=");
            sbM3m.append(num2);
            sbM3m.append(", n6WorkDir=");
            sbM3m.append(str8);
            sbM3m.append(", n6SuPath=");
            sbM3m.append(str9);
            sbM3m.append(", singleFirePerBoot=");
            sbM3m.append(z2);
            sbM3m.append(")");
            return sbM3m.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class LiteRuntime {
        public final boolean approvalOnly;
        public final RomSource archive;
        public final String channel;
        public final JSONObject data;
        public final boolean enabled;
        public final int engine;
        public final List enginePackages;
        public final JSONObject flags;
        public final String id;
        public final int minClient;
        public final int order;
        public final RuntimePolicy policy;
        public final boolean preferred;
        public final RomProfile profile;
        public final boolean registered;
        public final long revision;
        public final String rootKind;

        /* JADX WARN: Code restructure failed: missing block: B:77:0x0202, code lost:
        
            if (kotlin.collections.CollectionsKt.sorted(r14).equals(r14.profile.getEngineApprovals$app()) != false) goto L81;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v2 */
        /* JADX WARN: Type inference failed for: r3v3 */
        /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Iterable, java.util.Collection, java.util.List] */
        /* JADX WARN: Type inference failed for: r3v5, types: [kotlin.collections.EmptyList] */
        /* JADX WARN: Type inference failed for: r3v8, types: [java.util.ArrayList] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public LiteRuntime(org.json.JSONObject r15) throws org.json.JSONException {
            /*
                Method dump skipped, instruction units count: 711
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.core.UeCatalog.LiteRuntime.<init>(org.json.JSONObject):void");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class Rejected extends IllegalStateException {
        public final String code;

        public Rejected(String str) {
            super("UE_CATALOG_".concat(str));
            this.code = str;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class UpgradeHint {
        public static final Set ALLOWED = ArraysKt.toSet(new String[]{"id", "deviceId", "region", "products", "mode", "belowVersion", "belowKernels", "rootIds", "targetVersion", "maxSupportedVersion", "supportsKeep", "isTrialHint"});
        public List belowKernels;
        public String belowVersion;
        public String deviceId;
        public String id;
        public boolean isTrialHint;
        public String maxSupportedVersion;
        public String mode;
        public List products;
        public String region;
        public List rootIds;
        public boolean supportsKeep;
        public String targetVersion;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UpgradeHint)) {
                return false;
            }
            UpgradeHint upgradeHint = (UpgradeHint) obj;
            return this.id.equals(upgradeHint.id) && this.deviceId.equals(upgradeHint.deviceId) && this.region.equals(upgradeHint.region) && this.products.equals(upgradeHint.products) && this.mode.equals(upgradeHint.mode) && Intrinsics.areEqual(this.belowVersion, upgradeHint.belowVersion) && this.belowKernels.equals(upgradeHint.belowKernels) && this.rootIds.equals(upgradeHint.rootIds) && Intrinsics.areEqual(this.targetVersion, upgradeHint.targetVersion) && Intrinsics.areEqual(this.maxSupportedVersion, upgradeHint.maxSupportedVersion) && this.supportsKeep == upgradeHint.supportsKeep && this.isTrialHint == upgradeHint.isTrialHint;
        }

        public final int hashCode() {
            int iM = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.products, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.deviceId), 31, this.region), 31), 31, this.mode);
            String str = this.belowVersion;
            return Boolean.hashCode(this.isTrialHint) + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.rootIds, ObjectListKt$$ExternalSyntheticOutline0.m(this.belowKernels, (iM + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31, this.targetVersion), 31, this.maxSupportedVersion), 31, this.supportsKeep);
        }

        public final String toString() {
            String str = this.id;
            String str2 = this.deviceId;
            String str3 = this.region;
            List list = this.products;
            String str4 = this.mode;
            String str5 = this.belowVersion;
            List list2 = this.belowKernels;
            List list3 = this.rootIds;
            String str6 = this.targetVersion;
            String str7 = this.maxSupportedVersion;
            boolean z = this.supportsKeep;
            boolean z2 = this.isTrialHint;
            StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("UpgradeHint(id=", str, ", deviceId=", str2, ", region=");
            sbM3m.append(str3);
            sbM3m.append(", products=");
            sbM3m.append(list);
            sbM3m.append(", mode=");
            ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, str4, ", belowVersion=", str5, ", belowKernels=");
            sbM3m.append(list2);
            sbM3m.append(", rootIds=");
            sbM3m.append(list3);
            sbM3m.append(", targetVersion=");
            ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, str6, ", maxSupportedVersion=", str7, ", supportsKeep=");
            sbM3m.append(z);
            sbM3m.append(", isTrialHint=");
            sbM3m.append(z2);
            sbM3m.append(")");
            return sbM3m.toString();
        }
    }

    public static boolean enabled(String str) {
        return !StringsKt.isBlank(BuildConfig.UE_CATALOG_PUBLIC_KEY) && str.equals("ue");
    }

    public static boolean isSafeTmpPath(String str) {
        if (TMP_PATH.matches(str)) {
            List listSplit$default = StringsKt.split$default(str, new char[]{'/'});
            if (!listSplit$default.isEmpty()) {
                Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual((String) it.next(), "..")) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:218:0x0190 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0188  */
    /* JADX WARN: Code duplicated, block: B:81:0x018d A[Catch: Exception -> 0x038d, Rejected -> 0x0395, TRY_LEAVE, TryCatch #2 {Rejected -> 0x0395, blocks: (B:32:0x00a6, B:34:0x00b6, B:37:0x00c4, B:40:0x00cb, B:41:0x00d0, B:43:0x00d5, B:45:0x00e3, B:47:0x00f5, B:51:0x0105, B:53:0x010f, B:55:0x0117, B:56:0x0128, B:58:0x0130, B:76:0x0184, B:79:0x0189, B:81:0x018d, B:75:0x0180, B:89:0x01a8, B:91:0x01b0, B:96:0x01bb, B:99:0x01c5, B:101:0x01cf, B:102:0x01e5, B:104:0x01ec, B:111:0x0213, B:114:0x021b, B:116:0x0227, B:117:0x023d, B:119:0x0244, B:126:0x026d, B:128:0x0273, B:130:0x0279, B:132:0x027f, B:138:0x02a0, B:140:0x02a6, B:142:0x02ac, B:144:0x02b2, B:150:0x02d3, B:152:0x02d9, B:154:0x02df, B:156:0x02e5, B:158:0x02ee, B:160:0x02fa, B:162:0x0300, B:163:0x0316, B:165:0x031d, B:170:0x033f, B:167:0x0337, B:168:0x033c, B:147:0x02cb, B:148:0x02d0, B:135:0x0298, B:136:0x029d, B:121:0x025f, B:122:0x0264, B:123:0x0265, B:124:0x026a, B:106:0x0205, B:107:0x020a, B:108:0x020b, B:109:0x0210, B:172:0x0351, B:173:0x035a, B:174:0x035b, B:175:0x0364, B:176:0x0365, B:177:0x036e, B:178:0x036f, B:179:0x0378, B:180:0x0379, B:181:0x0382, B:182:0x0383, B:183:0x038c), top: B:203:0x00a6 }] */
    public static Accepted open(String str, byte[] bArr, Set set, Instant instant, long j) {
        byte[] bArrDecode;
        Object objCreateFailure;
        ArrayList arrayList;
        List list;
        List list2;
        String str2;
        String str3;
        List list3;
        Instant instant2;
        String str4;
        JSONArray jSONArray;
        Object objCreateFailure2;
        boolean z;
        Object obj;
        Debug debug;
        String str5 = "MALFORMED";
        try {
            JSONObject jSONObject = new JSONObject(str);
            boolean z2 = jSONObject.has("wireUtf8") && !jSONObject.isNull("wireUtf8");
            try {
                if (!z2) {
                    bArrDecode = Base64.getDecoder().decode(jSONObject.getString("wire"));
                } else {
                    if (!set.contains("cmtopus-ue-runtime-lite")) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    String string = jSONObject.getString("wireUtf8");
                    string.getClass();
                    bArrDecode = string.getBytes(Charsets.UTF_8);
                    bArrDecode.getClass();
                }
                byte[] bArr2 = bArrDecode;
                byte[] bArrDecode2 = Base64.getDecoder().decode(jSONObject.getString("signature"));
                if (bArr2.length > 33554432) {
                    throw new Rejected("TOO_LARGE");
                }
                try {
                    Regex regex = RuntimePackage.RELEASE_LABEL;
                    bArrDecode2.getClass();
                    objCreateFailure = Boolean.valueOf(Trace.verifySignature(bArr2, bArrDecode2, bArr));
                } catch (Throwable th) {
                    objCreateFailure = ResultKt.createFailure(th);
                }
                Object obj2 = Boolean.FALSE;
                if (objCreateFailure instanceof Result.Failure) {
                    objCreateFailure = obj2;
                }
                if (!((Boolean) objCreateFailure).booleanValue()) {
                    throw new Rejected("SIGNATURE");
                }
                try {
                    JSONObject jSONObject2 = new JSONObject(new String(bArr2, Charsets.UTF_8));
                    try {
                        try {
                            try {
                                if (!Intrinsics.areEqual(jSONObject2.opt("schema"), 1)) {
                                    throw new Rejected("SCHEMA");
                                }
                                String strOptString = jSONObject2.optString("catalogId");
                                if (!set.contains(strOptString)) {
                                    throw new Rejected("CATALOG_ID");
                                }
                                if (z2 && !Intrinsics.areEqual(strOptString, "cmtopus-ue-runtime-lite")) {
                                    throw new Rejected("MALFORMED");
                                }
                                if (!Intrinsics.areEqual(jSONObject2.optString("appChannel"), "ue")) {
                                    throw new Rejected("CHANNEL");
                                }
                                Instant instant3 = Instant.parse(jSONObject2.getString("expiresAt"));
                                if (!instant3.isAfter(instant)) {
                                    throw new Rejected("EXPIRED");
                                }
                                long j2 = jSONObject2.getLong("catalogVersion");
                                if (j2 < 1 || j2 < j) {
                                    throw new Rejected("VERSION");
                                }
                                if (jSONObject2.getInt("minAppVersion") > 709) {
                                    throw new Rejected("APP_TOO_OLD");
                                }
                                JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("debug");
                                if (jSONArrayOptJSONArray != null) {
                                    IntRange intRangeUntil = UnsignedKt.until(0, jSONArrayOptJSONArray.length());
                                    arrayList = new ArrayList();
                                    Iterator it = intRangeUntil.iterator();
                                    while (((IntProgressionIterator) it).hasNext) {
                                        try {
                                            JSONObject jSONObject3 = jSONArrayOptJSONArray.getJSONObject(((IntProgressionIterator) it).nextInt());
                                            instant2 = instant3;
                                            try {
                                                String string2 = jSONObject3.getString("kind");
                                                string2.getClass();
                                                jSONArray = jSONArrayOptJSONArray;
                                                try {
                                                    String string3 = jSONObject3.getString("value");
                                                    string3.getClass();
                                                    str4 = str5;
                                                    try {
                                                        Instant instant4 = Instant.parse(jSONObject3.getString("until"));
                                                        instant4.getClass();
                                                        Debug debug2 = new Debug();
                                                        debug2.kind = string2;
                                                        debug2.value = string3;
                                                        debug2.until = instant4;
                                                        VarHandle.storeStoreFence();
                                                        objCreateFailure2 = debug2;
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        objCreateFailure2 = ResultKt.createFailure(th);
                                                    }
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    str4 = str5;
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                                str4 = str5;
                                                jSONArray = jSONArrayOptJSONArray;
                                                objCreateFailure2 = ResultKt.createFailure(th);
                                                z = objCreateFailure2 instanceof Result.Failure;
                                                obj = objCreateFailure2;
                                                if (z) {
                                                    obj = null;
                                                }
                                                debug = (Debug) obj;
                                                if (debug != null) {
                                                    arrayList.add(debug);
                                                }
                                                instant3 = instant2;
                                                jSONArrayOptJSONArray = jSONArray;
                                                str5 = str4;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            instant2 = instant3;
                                        }
                                        z = objCreateFailure2 instanceof Result.Failure;
                                        obj = objCreateFailure2;
                                        if (z) {
                                            obj = null;
                                        }
                                        debug = (Debug) obj;
                                        if (debug != null) {
                                            arrayList.add(debug);
                                        }
                                        instant3 = instant2;
                                        jSONArrayOptJSONArray = jSONArray;
                                        str5 = str4;
                                    }
                                } else {
                                    arrayList = null;
                                }
                                Instant instant5 = instant3;
                                EmptyList emptyList = EmptyList.INSTANCE;
                                List list4 = arrayList == null ? emptyList : arrayList;
                                boolean z3 = Intrinsics.areEqual(strOptString, "cmtopus-ue-runtime") || Intrinsics.areEqual(strOptString, "cmtopus-ue-runtime-lite");
                                if (!jSONObject2.has("kernelRoots")) {
                                    list = emptyList;
                                } else {
                                    if (!z3) {
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                    JSONArray jSONArray2 = jSONObject2.getJSONArray("kernelRoots");
                                    if (jSONArray2.length() > 512) {
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                    IntRange intRangeUntil2 = UnsignedKt.until(0, jSONArray2.length());
                                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil2));
                                    Iterator it2 = intRangeUntil2.iterator();
                                    while (((IntProgressionIterator) it2).hasNext) {
                                        JSONObject jSONObject4 = jSONArray2.getJSONObject(((IntProgressionIterator) it2).nextInt());
                                        jSONObject4.getClass();
                                        arrayList2.add(TuplesKt.fromJson(jSONObject4));
                                    }
                                    list = arrayList2;
                                }
                                if (!jSONObject2.has("upgradeHints")) {
                                    list2 = emptyList;
                                } else {
                                    if (!z3) {
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                    JSONArray jSONArray3 = jSONObject2.getJSONArray("upgradeHints");
                                    if (jSONArray3.length() > 128) {
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                    IntRange intRangeUntil3 = UnsignedKt.until(0, jSONArray3.length());
                                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil3));
                                    Iterator it3 = intRangeUntil3.iterator();
                                    while (((IntProgressionIterator) it3).hasNext) {
                                        int iNextInt = ((IntProgressionIterator) it3).nextInt();
                                        Set set2 = UpgradeHint.ALLOWED;
                                        JSONObject jSONObject5 = jSONArray3.getJSONObject(iNextInt);
                                        jSONObject5.getClass();
                                        arrayList3.add(UnsignedKt.fromJson(jSONObject5));
                                    }
                                    list2 = arrayList3;
                                }
                                if (Intrinsics.areEqual(strOptString, "cmtopus-ue-offers") && jSONObject2.has("region") && !jSONObject2.isNull("region")) {
                                    String string4 = jSONObject2.getString("region");
                                    if (!ArraysKt.toSet(new String[]{"VN", "INTL"}).contains(string4)) {
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                    str2 = string4;
                                } else {
                                    str2 = null;
                                }
                                if (Intrinsics.areEqual(strOptString, "cmtopus-ue-offers") && jSONObject2.has("currency") && !jSONObject2.isNull("currency")) {
                                    String string5 = jSONObject2.getString("currency");
                                    if (!ArraysKt.toSet(new String[]{"VND", "USD"}).contains(string5)) {
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                    str3 = string5;
                                } else {
                                    str3 = null;
                                }
                                JSONArray jSONArray4 = (Intrinsics.areEqual(strOptString, "cmtopus-ue-offers") && jSONObject2.has("usdtWallets") && !jSONObject2.isNull("usdtWallets")) ? jSONObject2.getJSONArray("usdtWallets") : null;
                                JSONArray jSONArray5 = jSONObject2.getJSONArray("items");
                                if (!Intrinsics.areEqual(strOptString, "cmtopus-ue-runtime-lite")) {
                                    list3 = emptyList;
                                } else {
                                    if (jSONArray5.length() > 512) {
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                    IntRange intRangeUntil4 = UnsignedKt.until(0, jSONArray5.length());
                                    ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil4));
                                    Iterator it4 = intRangeUntil4.iterator();
                                    while (((IntProgressionIterator) it4).hasNext) {
                                        JSONObject jSONObject6 = jSONArray5.getJSONObject(((IntProgressionIterator) it4).nextInt());
                                        jSONObject6.getClass();
                                        arrayList4.add(new LiteRuntime(jSONObject6));
                                    }
                                    list3 = arrayList4;
                                }
                                strOptString.getClass();
                                jSONArray5.getClass();
                                return new Accepted(strOptString, j2, instant5, jSONArray5, list4, list, str2, str3, jSONArray4, list3, list2);
                            } catch (Exception unused) {
                                throw new Rejected("MALFORMED");
                            }
                        } catch (Rejected e) {
                            throw e;
                        }
                    } catch (Exception unused2) {
                    }
                } catch (Exception unused3) {
                    throw new Rejected("MALFORMED");
                }
            } catch (Exception unused4) {
                throw new Rejected("MALFORMED");
            }
        } catch (Exception unused5) {
            throw new Rejected("MALFORMED");
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0057  */
    public static KernelRoot resolveRoot(List list, String str, DeviceInfo deviceInfo) {
        Object next;
        String str2;
        String str3;
        String str4;
        list.getClass();
        str.getClass();
        deviceInfo.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            next = it.next();
            KernelRoot kernelRoot = (KernelRoot) next;
            kernelRoot.getClass();
            List list2 = kernelRoot.products;
            String str5 = deviceInfo.version;
            String str6 = deviceInfo.kernel;
            if (kernelRoot.deviceId.equals(str) && str6.length() != 0 && kernelRoot.kernels.contains(str6)) {
                Pair pairSourceRegionFamily = EnginePackageKt.sourceRegionFamily(str5);
                if (pairSourceRegionFamily == null || (str3 = (String) pairSourceRegionFamily.first) == null) {
                    str3 = deviceInfo.region;
                }
                String str7 = str3;
                String str8 = kernelRoot.region;
                if (str8 == null || Intrinsics.areEqual(str7, str8)) {
                    if (list2.isEmpty()) {
                        str2 = str;
                    } else {
                        Regex regex = DeviceIdentityResolver.GETPROP_LINE_REGEX;
                        str2 = str;
                        if (!DeviceIdentityResolver.matchesKernelRootProduct(str2, kernelRoot.region, list2, str7, deviceInfo.fingerprint, deviceInfo.projectId)) {
                            continue;
                        }
                    }
                    String str9 = kernelRoot.versionMin;
                    if (str9 == null || (str4 = kernelRoot.versionMax) == null || Trace.inRange(str5, str9, str4)) {
                        return (KernelRoot) next;
                    }
                } else {
                    str2 = str;
                }
            } else {
                str2 = str;
            }
            str = str2;
        }
        next = null;
        return (KernelRoot) next;
    }

    public static Accepted open(String str, byte[] bArr, String str2, Instant instant, long j) {
        str.getClass();
        str2.getClass();
        return open(str, bArr, TuplesKt.setOf(str2), instant, j);
    }
}
