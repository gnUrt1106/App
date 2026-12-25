package com.xuannguyen.cmtoppo.core;

import androidx.compose.ui.unit.DpKt;
import androidx.emoji2.text.EmojiProcessor;
import com.xuannguyen.cmtoppo.download.RomSource;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.SynchronizedLazyImpl;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RuntimePackage {
    public static final Regex RELEASE_LABEL = new Regex("\\s*\\((?:thử nghiệm|nghiệm thu|trial|experimental)\\)|(?:,\\s*|\\s+|^)(?:thử nghiệm|nghiệm thu|trial|experimental)\\b(?::\\s*)?", RegexOption.IGNORE_CASE);
    public final boolean approvalOnly;
    public final RomSource archive;
    public final String channel;
    public final JSONObject data;
    public final String debugRepairHash;
    public final EmojiProcessor diagnosticHelper;
    public final boolean enabled;
    public final int engine;
    public final SynchronizedLazyImpl enginePackages$delegate;
    public final String envelope;
    public final JSONObject files;
    public final SynchronizedLazyImpl flags$delegate;
    public final String helperRepairHash;
    public final int order;
    public final String packageHash;
    public final RuntimePolicy policy;
    public final boolean preferred;
    public final SynchronizedLazyImpl profile$delegate;
    public final boolean registered;
    public final Set repairs;
    public final long revision;
    public final String rootKind;
    public final boolean rootNeedsMemfd;
    public final byte[] supportAgent;
    public final String targetPreloaderHash;
    public final byte[] wire;

    public RuntimePackage(String str, byte[] bArr, JSONObject jSONObject) throws JSONException {
        RomSource romSource;
        Set set;
        int length;
        String strOptString;
        int length2;
        this.envelope = str;
        this.wire = bArr;
        this.data = jSONObject;
        int i = jSONObject.getInt("engine");
        this.engine = i;
        this.revision = jSONObject.getLong("revision");
        this.enabled = jSONObject.getBoolean("enabled");
        this.channel = jSONObject.optString("channel");
        this.approvalOnly = jSONObject.optBoolean("approvalOnly", false);
        this.packageHash = RomProfileKt.sha256(bArr);
        this.files = jSONObject.getJSONObject("files");
        RuntimePackage$$ExternalSyntheticLambda0 runtimePackage$$ExternalSyntheticLambda0 = new RuntimePackage$$ExternalSyntheticLambda0((byte) 0);
        runtimePackage$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.profile$delegate = new SynchronizedLazyImpl(runtimePackage$$ExternalSyntheticLambda0);
        RuntimePackage$$ExternalSyntheticLambda0 runtimePackage$$ExternalSyntheticLambda1 = new RuntimePackage$$ExternalSyntheticLambda0((byte) 1);
        runtimePackage$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.flags$delegate = new SynchronizedLazyImpl(runtimePackage$$ExternalSyntheticLambda1);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("archive");
        EmojiProcessor emojiProcessor = null;
        if (jSONObjectOptJSONObject != null) {
            String string = jSONObjectOptJSONObject.getString("filename");
            string.getClass();
            long j = jSONObjectOptJSONObject.getLong("bytes");
            String string2 = jSONObjectOptJSONObject.getString("sha256");
            string2.getClass();
            String string3 = jSONObjectOptJSONObject.getString("url");
            string3.getClass();
            romSource = new RomSource(j, string, string2, string3);
        } else {
            romSource = null;
        }
        this.archive = romSource;
        RuntimePackage$$ExternalSyntheticLambda0 runtimePackage$$ExternalSyntheticLambda2 = new RuntimePackage$$ExternalSyntheticLambda0((byte) 2);
        runtimePackage$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.enginePackages$delegate = new SynchronizedLazyImpl(runtimePackage$$ExternalSyntheticLambda2);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("repairFrom");
        if (jSONArrayOptJSONArray == null) {
            set = EmptySet.INSTANCE;
        } else if (i >= 2 && 1 <= (length2 = jSONArrayOptJSONArray.length()) && length2 < 33) {
            IntRange intRangeUntil = UnsignedKt.until(0, jSONArrayOptJSONArray.length());
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil));
            Iterator it = intRangeUntil.iterator();
            while (true) {
                IntProgressionIterator intProgressionIterator = (IntProgressionIterator) it;
                if (!intProgressionIterator.hasNext) {
                    set = CollectionsKt.toSet(arrayList);
                    break;
                }
                String string4 = jSONArrayOptJSONArray.getString(intProgressionIterator.nextInt());
                string4.getClass();
                if (!ErrorCode$EnumUnboxingLocalUtility.m726m("[a-f0-9]{64}", string4)) {
                    Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                    throw null;
                }
                arrayList.add(string4);
            }
        } else {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            throw null;
        }
        this.repairs = set;
        JSONObject jSONObjectOptJSONObject2 = this.data.optJSONObject("helperRepair");
        this.helperRepairHash = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.getString("sha256") : null;
        JSONObject jSONObjectOptJSONObject3 = this.data.optJSONObject("debugRepair");
        this.debugRepairHash = (jSONObjectOptJSONObject3 == null || (strOptString = jSONObjectOptJSONObject3.optString("sha256")) == null || !ErrorCode$EnumUnboxingLocalUtility.m726m("[a-f0-9]{64}", strOptString)) ? null : strOptString;
        String strOptString2 = this.data.optString("preloaderTargetSha256");
        strOptString2.getClass();
        this.targetPreloaderHash = strOptString2.length() <= 0 ? null : strOptString2;
        this.rootKind = this.data.getJSONObject("root").getString("kind");
        this.rootNeedsMemfd = this.data.getJSONObject("root").getBoolean("needsMemfd");
        JSONObject jSONObjectOptJSONObject4 = this.data.optJSONObject("policy");
        jSONObjectOptJSONObject4 = jSONObjectOptJSONObject4 == null ? new JSONObject() : jSONObjectOptJSONObject4;
        JSONObject jSONObjectOptJSONObject5 = this.data.optJSONObject("registration");
        String strOptString3 = jSONObjectOptJSONObject5 != null ? jSONObjectOptJSONObject5.optString("deviceId") : null;
        this.policy = new RuntimePolicy(strOptString3 == null ? "" : strOptString3, jSONObjectOptJSONObject4);
        JSONObject jSONObjectOptJSONObject6 = this.data.optJSONObject("registration");
        this.preferred = jSONObjectOptJSONObject6 != null && jSONObjectOptJSONObject6.optBoolean("preferred", false);
        JSONObject jSONObjectOptJSONObject7 = this.data.optJSONObject("registration");
        this.order = jSONObjectOptJSONObject7 != null ? jSONObjectOptJSONObject7.optInt("order", 0) : 0;
        this.registered = this.data.optJSONObject("registration") != null;
        JSONObject jSONObjectOptJSONObject8 = this.data.optJSONObject("supportAgent");
        this.supportAgent = jSONObjectOptJSONObject8 != null ? Base64.getDecoder().decode(jSONObjectOptJSONObject8.getString("data")) : null;
        JSONObject jSONObjectOptJSONObject9 = this.data.optJSONObject("diagnosticHelper");
        if (jSONObjectOptJSONObject9 != null) {
            EmojiProcessor emojiProcessor2 = new EmojiProcessor();
            byte[] bArrDecode = Base64.getDecoder().decode(jSONObjectOptJSONObject9.getString("data"));
            emojiProcessor2.mSpanFactory = bArrDecode;
            emojiProcessor2.mMetadataRepo = jSONObjectOptJSONObject9.getString("sha256");
            JSONArray jSONArray = jSONObjectOptJSONObject9.getJSONArray("checks");
            int length3 = jSONArray.length();
            if (1 > length3 || length3 >= 9) {
                Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                throw null;
            }
            IntRange intRangeUntil2 = UnsignedKt.until(0, jSONArray.length());
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil2));
            Iterator it2 = intRangeUntil2.iterator();
            while (true) {
                IntProgressionIterator intProgressionIterator2 = (IntProgressionIterator) it2;
                if (!intProgressionIterator2.hasNext) {
                    break;
                } else {
                    arrayList2.add(jSONArray.getString(intProgressionIterator2.nextInt()));
                }
            }
            if (CollectionsKt.distinct(arrayList2).size() == arrayList2.size()) {
                if (!arrayList2.isEmpty()) {
                    int size = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList2.get(i2);
                        i2++;
                        String str2 = (String) obj;
                        if (ErrorCode$EnumUnboxingLocalUtility.m$1(str2, "CMT_[A-Z0-9_]{3,64}", str2)) {
                        }
                    }
                }
                emojiProcessor2.mGlyphChecker = arrayList2;
                if (!ErrorCode$EnumUnboxingLocalUtility.m(jSONObjectOptJSONObject9).equals(ArraysKt.toSet(new String[]{"protocol", "sha256", "data", "checks"}))) {
                    Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                    throw null;
                }
                if (jSONObjectOptJSONObject9.getInt("protocol") != 1 || 1 > (length = bArrDecode.length) || length >= 131073 || bArrDecode.length < 8 || !Arrays.equals(ArraysKt.copyOfRange(0, 4, bArrDecode), new byte[]{100, 101, 120, 10}) || !RomProfileKt.sha256(bArrDecode).equals((String) emojiProcessor2.mMetadataRepo)) {
                    Util$$ExternalSyntheticLambda2.m("CMT_DIAGNOSTIC_INVALID");
                    throw null;
                }
                VarHandle.storeStoreFence();
                emojiProcessor = emojiProcessor2;
            }
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            throw null;
        }
        this.diagnosticHelper = emojiProcessor;
    }

    public final boolean acceptsCancelHelper$app(String str, String str2) {
        str.getClass();
        str2.getClass();
        if (!getX9proUeCancelRepair$app() || !str2.equals(getX9proUeCancelSession$app())) {
            return false;
        }
        if (str.equals(getFlags().getString("cmt-core")) || str.equals(this.helperRepairHash)) {
            return true;
        }
        Triple x9proUeCancelPins = getX9proUeCancelPins();
        x9proUeCancelPins.getClass();
        return ((Set) x9proUeCancelPins.second).contains(str);
    }

    public final byte[] asset(String str) {
        str.getClass();
        if (!ArraysKt.toSet(new String[]{"profile.json", "assets.json", "bundle.json", "snapshot.pb"}).contains(str)) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return null;
        }
        byte[] bArrDecode = Base64.getDecoder().decode(this.files.getString(str));
        bArrDecode.getClass();
        return bArrDecode;
    }

    public final String deploymentHelperHash(String str, String str2) {
        boolean zContains;
        String str3;
        if (getX9proUeCancelRepair$app()) {
            zContains = str.equals("engine-cancel") && str2.equals(getX9proUeCancelSession$app());
        } else {
            zContains = ArraysKt.toSet(new String[]{"root", "run", "ota-reset", "cleanup", "reboot"}).contains(str);
        }
        return (!zContains || (str3 = this.helperRepairHash) == null) ? getFlags().getString("cmt-core") : str3;
    }

    public final boolean eligible(String str) {
        str.getClass();
        return DpKt.eligible(str, this.data.optJSONObject("audience"));
    }

    public final List getEnginePackages() {
        return (List) this.enginePackages$delegate.getValue();
    }

    public final JSONObject getFlags() {
        return (JSONObject) this.flags$delegate.getValue();
    }

    public final boolean getHasDebugRepair() {
        return this.debugRepairHash != null;
    }

    public final boolean getInactivePreloaderRepair$app() {
        JSONObject jSONObjectOptJSONObject = this.data.optJSONObject("helperRepair");
        return Intrinsics.areEqual(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("mode") : null, "x8-inactive-preloader-v1");
    }

    public final boolean getManifestIdentityRepair() {
        JSONObject jSONObjectOptJSONObject = this.data.optJSONObject("helperRepair");
        return Intrinsics.areEqual(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("mode") : null, "manifest-identity-v1");
    }

    public final RomProfile getProfile() {
        return (RomProfile) this.profile$delegate.getValue();
    }

    public final boolean getSharedInactivePreloaderRepair$app() {
        return getInactivePreloaderRepair$app() && this.data.optInt("minClient", 0) >= 401;
    }

    public final boolean getX10GeometryRepair$app() {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONArray jSONArrayOptJSONArray;
        if (this.engine == 3) {
            JSONObject jSONObject = this.data;
            if (jSONObject.optInt("minClient", 0) >= 440 && Intrinsics.areEqual(getProfile().hash, "60e3c79f7e9a0d911b72fd9cf2b56ddb0c82eb60905cb8f880925daf5bb1feea")) {
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("helperRepair");
                if (Intrinsics.areEqual(jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString("mode") : null, "x10-cn116-geometry-v1")) {
                    JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("helperRepair");
                    if (Intrinsics.areEqual(jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optString("from") : null, "5ab40480a2c2bcf278c6846201fdf862667a9802cc0a4853c26765f5c16c1385") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("audience")) != null && jSONObjectOptJSONObject.optInt("percent", -1) == 100 && (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("audience")) != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("installations")) != null && jSONArrayOptJSONArray.length() == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean getX10pmCompactRepair$app() throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        if (this.engine == 3) {
            JSONObject jSONObject = this.data;
            if (jSONObject.optInt("minClient", 0) >= 429 && Intrinsics.areEqual(getProfile().hash, "f7a4fb7c23ca27439e676faf667896d89e37a9e405be875334179ea6be5088e0")) {
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("helperRepair");
                if (Intrinsics.areEqual(jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString("from") : null, "a1d461f7c0bd0f6b9fe9fbd798258bcba4d566b6c6d402dfad9618290b3a19e2") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("audience")) != null && jSONObjectOptJSONObject.optInt("percent", -1) == 0) {
                    JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("helperRepair");
                    if (Intrinsics.areEqual(jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optString("mode") : null, "x10pm-glo106-compact-v1")) {
                        JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("audience");
                        if (!Intrinsics.areEqual((jSONObjectOptJSONObject5 == null || (jSONArrayOptJSONArray2 = jSONObjectOptJSONObject5.optJSONArray("installations")) == null) ? null : jSONArrayOptJSONArray2.toString(), "[\"504867a64572ba8f19ca6c936097297920665ca5f543d9696656df733e9d0a7c\"]")) {
                        }
                        return true;
                    }
                    JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("helperRepair");
                    if (Intrinsics.areEqual(jSONObjectOptJSONObject6 != null ? jSONObjectOptJSONObject6.optString("mode") : null, "x10pm-glo106-compact-v2") && jSONObject.optInt("minClient", 0) >= 436 && ErrorCode$EnumUnboxingLocalUtility.m726m("[a-f0-9]{8}-[a-f0-9]{4}-4[a-f0-9]{3}-[89ab][a-f0-9]{3}-[a-f0-9]{12}", getX10pmRepairSession$app()) && (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("audience")) != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("installations")) != null && jSONArrayOptJSONArray.length() == 1 && (jSONArrayOptJSONArray.opt(0) instanceof String)) {
                        String string = jSONArrayOptJSONArray.getString(0);
                        if (ErrorCode$EnumUnboxingLocalUtility.m$1(string, "[a-f0-9]{64}", string)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final String getX10pmRepairSession$app() {
        JSONObject jSONObject = this.data;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("helperRepair");
        if (Intrinsics.areEqual(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("mode") : null, "x10pm-glo106-compact-v1")) {
            HistoricalSessionPolicy historicalSessionPolicy = HistoricalSessionPolicy.INSTANCE;
            return "42a5a037-93fc-429b-ae21-310365f3077d";
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("helperRepair");
        String strOptString = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("session") : null;
        return strOptString == null ? "" : strOptString;
    }

    public final boolean getX10pmSourceRepair$app() {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONArray jSONArrayOptJSONArray;
        if (this.engine == 3) {
            JSONObject jSONObject = this.data;
            if (jSONObject.optInt("minClient", 0) >= 446 && Intrinsics.areEqual(getProfile().hash, "09f16dbfdc81c0c81b0a6e4d22f2d4a080d72fe7b1f3503d687a280b85973f49")) {
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("helperRepair");
                if (Intrinsics.areEqual(jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString("mode") : null, "x10pm-cn116-source-v1") && jSONObject.optBoolean("approvalOnly") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("audience")) != null && jSONObjectOptJSONObject.optInt("percent", -1) == 100 && (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("audience")) != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("installations")) != null && jSONArrayOptJSONArray.length() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean getX9GeometryRepair$app() throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONArray jSONArrayOptJSONArray;
        if (this.engine == 3) {
            JSONObject jSONObject = this.data;
            if (jSONObject.optInt("minClient", 0) >= 456 && Intrinsics.areEqual(getProfile().hash, "cfafa3af55eedd7a9f5cf990994d67a69aadbef1b62e1aeceaaca33b3aab3d19")) {
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("helperRepair");
                if (Intrinsics.areEqual(jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString("mode") : null, "x9-glo100-geometry-v1")) {
                    JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("helperRepair");
                    if (Intrinsics.areEqual(jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optString("from") : null, "82f845926dddf5f4d325c40ba469600e4fa6cff5eac1a18e152563b6ad4ea3d0")) {
                        JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("helperRepair");
                        String strOptString = jSONObjectOptJSONObject5 != null ? jSONObjectOptJSONObject5.optString("session") : null;
                        if (strOptString == null) {
                            strOptString = "";
                        }
                        if (ErrorCode$EnumUnboxingLocalUtility.m726m("[a-f0-9]{8}-[a-f0-9]{4}-4[a-f0-9]{3}-[89ab][a-f0-9]{3}-[a-f0-9]{12}", strOptString) && (jSONObjectOptJSONObject = jSONObject.optJSONObject("audience")) != null && jSONObjectOptJSONObject.optInt("percent", -1) == 0 && (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("audience")) != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("installations")) != null && jSONArrayOptJSONArray.length() == 1 && (jSONArrayOptJSONArray.opt(0) instanceof String)) {
                            String string = jSONArrayOptJSONArray.getString(0);
                            if (ErrorCode$EnumUnboxingLocalUtility.m$1(string, "[a-f0-9]{64}", string)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean getX9proCnGroupRepair$app() {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONArray jSONArrayOptJSONArray;
        if (this.engine == 3) {
            JSONObject jSONObject = this.data;
            if (jSONObject.optInt("minClient", 0) >= 457 && Intrinsics.areEqual(getProfile().hash, "62f2ce88c1e346a633a9034d7bafe69bf648a54dd3e7142c40787636a6f403a8")) {
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("helperRepair");
                if (Intrinsics.areEqual(jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString("mode") : null, "x9pro-mtk-group-v1")) {
                    JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("helperRepair");
                    if (Intrinsics.areEqual(jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optString("from") : null, "df6da575b8a5c3bce1f266cb41d2599f5d341ada1765bca858cdf2d1f2318c5c")) {
                        JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("helperRepair");
                        if (Intrinsics.areEqual(jSONObjectOptJSONObject5 != null ? jSONObjectOptJSONObject5.optString("sha256") : null, "7fb768839bdf184811fc28fbd8c705efedb3e88eaa156f2f31f5260ba91bc3dd") && jSONObject.optBoolean("approvalOnly") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("audience")) != null && jSONObjectOptJSONObject.optInt("percent", -1) == 0 && (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("audience")) != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("installations")) != null && jSONArrayOptJSONArray.length() == 1) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final Triple getX9proUeCancelPins() {
        JSONObject jSONObjectOptJSONObject = this.data.optJSONObject("helperRepair");
        String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("mode") : null;
        if (Intrinsics.areEqual(strOptString, "x9pro-ue-cancel-v1")) {
            return new Triple("4c3eadace100e3f9269cc0690711f33547e2645bbb632c3e96f1d4ad7236309d", EmptySet.INSTANCE, 463);
        }
        if (Intrinsics.areEqual(strOptString, "x9pro-ue-cancel-v2")) {
            return new Triple("e757b3c35f916d278d17bdbddee972c76e5584b9cdd8116bf74be7df70d8b2d0", TuplesKt.setOf("4c3eadace100e3f9269cc0690711f33547e2645bbb632c3e96f1d4ad7236309d"), 465);
        }
        return null;
    }

    public final boolean getX9proUeCancelRepair$app() throws JSONException {
        Triple x9proUeCancelPins;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONArray jSONArrayOptJSONArray;
        if (this.engine == 3 && (x9proUeCancelPins = getX9proUeCancelPins()) != null) {
            JSONObject jSONObject = this.data;
            if (jSONObject.optInt("minClient", 0) >= ((Number) x9proUeCancelPins.third).intValue() && Intrinsics.areEqual(getProfile().hash, "61d03779dc35d162d2ba29b5f41c5f2d2b06d17ab967c897dbfb8ea33e34594a") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("helperRepair")) != null && ErrorCode$EnumUnboxingLocalUtility.m(jSONObjectOptJSONObject).equals(ArraysKt.toSet(new String[]{"mode", "from", "sha256", "session"})) && Intrinsics.areEqual(jSONObjectOptJSONObject.optString("from"), "466eee7de03b05290fce68aeeada8e860b30c057dc00eb29c047f71641353db6") && Intrinsics.areEqual(jSONObjectOptJSONObject.optString("from"), getFlags().optString("cmt-core"))) {
                String strOptString = jSONObjectOptJSONObject.optString("sha256");
                Triple x9proUeCancelPins2 = getX9proUeCancelPins();
                if (Intrinsics.areEqual(strOptString, x9proUeCancelPins2 != null ? (String) x9proUeCancelPins2.first : null) && ErrorCode$EnumUnboxingLocalUtility.m726m("[a-f0-9]{8}-[a-f0-9]{4}-4[a-f0-9]{3}-[89ab][a-f0-9]{3}-[a-f0-9]{12}", getX9proUeCancelSession$app()) && Intrinsics.areEqual(jSONObject.opt("approvalOnly"), Boolean.TRUE)) {
                    JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("audience");
                    if ((jSONObjectOptJSONObject3 != null ? Intrinsics.areEqual(jSONObjectOptJSONObject3.opt("percent"), 0) : false) && (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("audience")) != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("installations")) != null && jSONArrayOptJSONArray.length() == 1 && (jSONArrayOptJSONArray.opt(0) instanceof String)) {
                        String string = jSONArrayOptJSONArray.getString(0);
                        if (ErrorCode$EnumUnboxingLocalUtility.m$1(string, "[a-f0-9]{64}", string)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final String getX9proUeCancelSession$app() {
        JSONObject jSONObjectOptJSONObject = this.data.optJSONObject("helperRepair");
        String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("session") : null;
        return strOptString == null ? "" : strOptString;
    }

    public final boolean getX9proVstRepair$app() {
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        if (this.engine == 3) {
            JSONObject jSONObject = this.data;
            if (jSONObject.optInt("minClient", 0) >= 451 && Intrinsics.areEqual(getProfile().hash, "74358356fc8e04b6c9640f6e378ff43961a9c66cfd46cf722db7cfdac55c1bc8")) {
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("helperRepair");
                if (Intrinsics.areEqual(jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("mode") : null, "x9pro-vst-placeholder-v1")) {
                    JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("helperRepair");
                    if (Intrinsics.areEqual(jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString("from") : null, "9a804a81202a1863cc1e563ca4ddcc02997a76790346e7ba89290d536adae259")) {
                        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("helperRepair");
                        if (Intrinsics.areEqual(jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optString("sha256") : null, "845c9878cca173ddaed7fadb0d8dd610a79193aea77554ad41251f73533cfb11") && jSONObject.optBoolean("approvalOnly") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("audience")) != null && jSONObjectOptJSONObject.optInt("percent", -1) == 0) {
                            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("audience");
                            int length = (jSONObjectOptJSONObject5 == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject5.optJSONArray("installations")) == null) ? 0 : jSONArrayOptJSONArray.length();
                            if (1 <= length && length < 5) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void verifyBinding(String str, String str2, String str3, String str4, String str5, String str6) {
        str.getClass();
        str2.getClass();
        if ((!getProfile().getOemEngine() && !getProfile().getSuperSync()) || str6 == null) {
            str6 = getProfile().rootHash;
        }
        if (Intrinsics.areEqual(getProfile().hash, str) && Intrinsics.areEqual(str6, str2) && Intrinsics.areEqual(deploymentHelperHash(str4, str5), str3)) {
            return;
        }
        Util$$ExternalSyntheticLambda2.m("Runtime does not match the licensed deployment");
    }
}
