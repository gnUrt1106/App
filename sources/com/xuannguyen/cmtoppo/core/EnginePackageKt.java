package com.xuannguyen.cmtoppo.core;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.ReversedListReadOnly;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public abstract class EnginePackageKt {
    public static final char[] DISPLAY_LABEL_TRIM;
    public static final Regex EP_DECIMAL_REGEX;
    public static final Regex EP_FAMILY_REGEX;
    public static final Set EP_FULL_KEYS;
    public static final Regex EP_HEX64_REGEX;
    public static final LinkedHashSet EP_LITE_ALLOWED_KEYS;
    public static final Set EP_LITE_BASE_KEYS;
    public static final Regex EP_MARKET_KEY_REGEX;
    public static final Regex EP_OUTER_ZIP_NAME_REGEX;
    public static final Regex EP_POSITIVE_INT_REGEX;
    public static final Regex EP_PROJECT_REGEX;
    public static final LinkedHashSet EP_RAW_ZIP_FULL_KEYS;
    public static final LinkedHashSet EP_RAW_ZIP_LITE_ALLOWED_KEYS;
    public static final Regex EP_SPL_REGEX;
    public static final Regex EP_VIVO_NOTICE_REGEX;
    public static final LinkedHashSet EP_VIVO_PACKAGE_ALLOWED_KEYS;
    public static final Set EP_VIVO_PACKAGE_REQUIRED_KEYS;
    public static final Regex OPLUS_CN_CODE_REGEX;
    public static final Regex OPLUS_REGION_FAMILY_REGEX;
    public static final Regex VIVO_CN_TARGET_OEM_REGEX;
    public static final Regex VIVO_GLOBAL_TARGET_OEM_REGEX;
    public static final LinkedHashMap VIVO_POLICY_TARGET_REGEXES;
    public static final Set VIVO_RAW_ZIP_INPUTS;
    public static final Set VIVO_RAW_ZIP_SIGNED_INPUTS;
    public static final Regex VIVO_REGION_FAMILY_REGEX;
    public static final Regex VIVO_REJECTED_TARGET_OEM_REGEX;
    public static final Regex VIVO_TARGET_OEM_ASCII_REGEX;
    public static final Regex VIVO_X200P_CN_TARGET_OEM_REGEX;
    public static final Regex VIVO_X200P_GLOBAL_TARGET_OEM_REGEX;
    public static final Regex VIVO_X200_CN_TARGET_OEM_REGEX;
    public static final Regex VIVO_X200_GLOBAL_TARGET_OEM_REGEX;
    public static final Regex VIVO_X300P_CN_TARGET_OEM_REGEX;
    public static final Regex VIVO_X300P_GLOBAL_TARGET_OEM_REGEX;
    public static final Regex VIVO_X300U_CN_TARGET_OEM_REGEX;
    public static final Regex VIVO_X300U_GLOBAL_TARGET_OEM_REGEX;
    public static final Regex VIVO_X300_CN_TARGET_OEM_REGEX;
    public static final Regex VIVO_X300_GLOBAL_TARGET_OEM_REGEX;

    static {
        Set set = ArraysKt.toSet(new String[]{"outer.zip", "payload_properties.txt", "otacerts.zip", "contract.json", "plan.json", "engine.approval"});
        VIVO_RAW_ZIP_INPUTS = set;
        VIVO_RAW_ZIP_SIGNED_INPUTS = SetsKt.minus(set, TuplesKt.setOf("outer.zip"));
        VIVO_GLOBAL_TARGET_OEM_REGEX = new Regex("^PD[0-9A-Z]+(?:BF|DF|EF)_EX_[A-Z0-9]+_NULL_NULL$");
        VIVO_X300U_GLOBAL_TARGET_OEM_REGEX = new Regex("^PD2547BF_EX_[A-Z0-9]+_NULL_NULL$");
        VIVO_X300P_GLOBAL_TARGET_OEM_REGEX = new Regex("^PD2502EF_EX_[A-Z0-9]+_NULL_NULL$");
        VIVO_X300_GLOBAL_TARGET_OEM_REGEX = new Regex("^PD2509DF_EX_[A-Z0-9]+_NULL_NULL$");
        VIVO_X200_GLOBAL_TARGET_OEM_REGEX = new Regex("^PD2415(?:BF|DF)_EX_(?:TH|MY|PH)_NULL_NULL$");
        VIVO_X200P_GLOBAL_TARGET_OEM_REGEX = new Regex("^PD2405BF_EX_(?:TH|MY|PH)_NULL_NULL$");
        VIVO_CN_TARGET_OEM_REGEX = new Regex("^PD[0-9A-Z]+_CN-[A-Z0-9_-]+$");
        VIVO_X300U_CN_TARGET_OEM_REGEX = new Regex("^PD2547[A-Z]?_CN-[A-Z0-9_-]+$");
        VIVO_X300P_CN_TARGET_OEM_REGEX = new Regex("^PD2502[A-Z]?_CN-[A-Z0-9_-]+$");
        VIVO_X300_CN_TARGET_OEM_REGEX = new Regex("^PD2509[A-Z]?_CN-[A-Z0-9_-]+$");
        VIVO_X200_CN_TARGET_OEM_REGEX = new Regex("^PD(?:2415|2419|2458)[A-Z]?_CN-[A-Z0-9_-]+$");
        VIVO_X200P_CN_TARGET_OEM_REGEX = new Regex("^PD2405[A-Z]?_CN-[A-Z0-9_-]+$");
        Pattern.compile("^(?:PD[0-9A-Z]+(?:BF|DF|EF)_EX_[A-Z0-9]+_NULL_NULL|PD[0-9A-Z]+_CN-[A-Z0-9_-]+)$").getClass();
        VIVO_REJECTED_TARGET_OEM_REGEX = new Regex("^PD(?!(?:2602|2609)CF_EX_)[0-9A-Z]+(?:CF|HF|GF|IF|JF)_EX_");
        VIVO_TARGET_OEM_ASCII_REGEX = new Regex("^[A-Za-z0-9_.-]{1,63}$");
        Map map = GeneratedOemPolicy.VIVO_MODEL_POLICIES;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsKt.mapCapacity(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            GeneratedVivoModelPolicy generatedVivoModelPolicy = (GeneratedVivoModelPolicy) entry.getValue();
            linkedHashMap.put(key, new Pair(new Regex(generatedVivoModelPolicy.targetOemPattern), new Regex(generatedVivoModelPolicy.cnTargetOemPattern)));
        }
        VIVO_POLICY_TARGET_REGEXES = linkedHashMap;
        EP_POSITIVE_INT_REGEX = new Regex("[1-9][0-9]*");
        EP_HEX64_REGEX = new Regex("[a-f0-9]{64}");
        EP_PROJECT_REGEX = new Regex("[A-Za-z0-9_-]{1,64}");
        EP_FAMILY_REGEX = new Regex("[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}");
        EP_SPL_REGEX = new Regex("[0-9]{4}-[0-9]{2}-[0-9]{2}");
        EP_DECIMAL_REGEX = new Regex("[1-9][0-9]{0,18}");
        EP_OUTER_ZIP_NAME_REGEX = new Regex("[A-Za-z0-9_.-]+\\.zip");
        EP_MARKET_KEY_REGEX = new Regex("[A-Z0-9]{2,8}");
        Set set2 = ArraysKt.toSet(new String[]{"schema", "archive", "selector", "approvalSha256", "files", "signedFiles"});
        EP_FULL_KEYS = set2;
        EP_RAW_ZIP_FULL_KEYS = SetsKt.plus(set2, ArraysKt.toSet(new String[]{"deliveryFormat", "vivoPackage"}));
        Set set3 = ArraysKt.toSet(new String[]{"schema", "archive", "selector", "approvalSha256", "files"});
        EP_LITE_BASE_KEYS = set3;
        LinkedHashSet linkedHashSet = new LinkedHashSet(MapsKt__MapsKt.mapCapacity(set3.size() + 1));
        linkedHashSet.addAll(set3);
        linkedHashSet.add("protectedPartitions");
        EP_LITE_ALLOWED_KEYS = linkedHashSet;
        EP_RAW_ZIP_LITE_ALLOWED_KEYS = SetsKt.plus(linkedHashSet, ArraysKt.toSet(new String[]{"deliveryFormat", "vivoPackage"}));
        Set set4 = ArraysKt.toSet(new String[]{"outerZipFilename", "payloadOffset", "payloadSize", "targetSecurityPatch", "otacertsPath", "localPropPath", "reservedDev", "reservedOemOffset", "reservedOemSize", "reservedVerifySize", "defaultMarket", "targetMarkets"});
        EP_VIVO_PACKAGE_REQUIRED_KEYS = set4;
        EP_VIVO_PACKAGE_ALLOWED_KEYS = SetsKt.plus(set4, ArraysKt.toSet(new String[]{"direction", "socFamily", "targetArb", "calibrat19Required", "requireFactoryCnAtBkdzj", "cnPreloadMetaOptional", "postRebootOtaNotice", "calibratMode", "advancedMarkets", "avoidOems", "sm31Stage2Required", "targetSlotSha256", "targetSlotSha256Count", "preloadStage2Required", "skipReservedOemWrite", "skipLauncherXml", "removeAvbPkHash", "inlineModem", "allowVendorDyn", "otaOverlayParts", "checkOtaOverlayParts", "bootHardware", "systemDynSha256", "systemDynBytes", "preloadCustVersion", "requireSm31Precheck", "explicitNvSelinuxRelabel"}));
        EP_VIVO_NOTICE_REGEX = new Regex("^[A-Za-z0-9_.-]{1,64}$");
        DISPLAY_LABEL_TRIM = new char[]{' ', '\t', '\n', '\r', 11, '\f', 8206, 8207, 65279};
        OPLUS_REGION_FAMILY_REGEX = new Regex("[^_]+_([0-9]{1,3})\\.([0-9]{1,3})\\.([0-9]{1,3})\\.[0-9]{1,4}\\(([A-Z0-9]{2,24})\\)");
        OPLUS_CN_CODE_REGEX = new Regex("^(?:SP[0-9]{1,4})?CN.*");
        VIVO_REGION_FAMILY_REGEX = new Regex("(PD[A-Z0-9]+?(?:_EX)?)_[A-Z]_([0-9]{1,3})\\.([0-9]{1,3})\\.([0-9]{1,3})\\.[0-9]{1,4}\\.(W[0-9]{2})(?:\\.[A-Za-z0-9_]+)*");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:125:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:138:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:140:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:142:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:143:0x0200  */
    /* JADX WARN: Code duplicated, block: B:146:0x020b  */
    /* JADX WARN: Code duplicated, block: B:148:0x0210  */
    /* JADX WARN: Code duplicated, block: B:151:0x021b  */
    /* JADX WARN: Code duplicated, block: B:152:0x021e  */
    /* JADX WARN: Code duplicated, block: B:155:0x0229  */
    /* JADX WARN: Code duplicated, block: B:156:0x022c  */
    /* JADX WARN: Code duplicated, block: B:159:0x0237  */
    /* JADX WARN: Code duplicated, block: B:160:0x023a  */
    /* JADX WARN: Code duplicated, block: B:163:0x0245  */
    /* JADX WARN: Code duplicated, block: B:164:0x0248 A[PHI: r1 r21
      0x0248: PHI (r1v3 java.lang.String) = 
      (r1v2 java.lang.String)
      (r1v20 java.lang.String)
      (r1v21 java.lang.String)
      (r1v22 java.lang.String)
      (r1v23 java.lang.String)
      (r1v24 java.lang.String)
     binds: [B:142:0x01fb, B:161:0x0242, B:157:0x0234, B:153:0x0226, B:149:0x0218, B:144:0x0208] A[DONT_GENERATE, DONT_INLINE]
      0x0248: PHI (r21v1 java.lang.String) = 
      (r21v0 java.lang.String)
      (r21v4 java.lang.String)
      (r21v5 java.lang.String)
      (r21v6 java.lang.String)
      (r21v7 java.lang.String)
      (r21v8 java.lang.String)
     binds: [B:142:0x01fb, B:161:0x0242, B:157:0x0234, B:153:0x0226, B:149:0x0218, B:144:0x0208] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:166:0x024d  */
    /* JADX WARN: Code duplicated, block: B:169:0x0255  */
    /* JADX WARN: Code duplicated, block: B:172:0x025c  */
    /* JADX WARN: Code duplicated, block: B:173:0x025f  */
    /* JADX WARN: Code duplicated, block: B:176:0x0266  */
    /* JADX WARN: Code duplicated, block: B:177:0x0269  */
    /* JADX WARN: Code duplicated, block: B:180:0x0270  */
    /* JADX WARN: Code duplicated, block: B:181:0x0273  */
    /* JADX WARN: Code duplicated, block: B:184:0x027a  */
    /* JADX WARN: Code duplicated, block: B:185:0x027d  */
    /* JADX WARN: Code duplicated, block: B:188:0x0284  */
    /* JADX WARN: Code duplicated, block: B:189:0x0287  */
    /* JADX WARN: Code duplicated, block: B:191:0x028b  */
    /* JADX WARN: Code duplicated, block: B:193:0x0292  */
    /* JADX WARN: Code duplicated, block: B:194:0x0298  */
    /* JADX WARN: Code duplicated, block: B:198:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:201:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:204:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:207:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:210:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:213:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:216:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:219:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:224:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:227:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:230:0x0300  */
    /* JADX WARN: Code duplicated, block: B:233:0x030d  */
    /* JADX WARN: Code duplicated, block: B:240:0x0325  */
    /* JADX WARN: Code duplicated, block: B:246:0x0334 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:76:0x012d A[PHI: r18
      0x012d: PHI (r18v7 java.lang.String) = 
      (r18v6 java.lang.String)
      (r18v6 java.lang.String)
      (r18v13 java.lang.String)
      (r18v6 java.lang.String)
      (r18v6 java.lang.String)
      (r18v6 java.lang.String)
      (r18v6 java.lang.String)
      (r18v6 java.lang.String)
      (r18v6 java.lang.String)
      (r18v6 java.lang.String)
      (r18v6 java.lang.String)
      (r18v6 java.lang.String)
      (r18v6 java.lang.String)
     binds: [B:73:0x0124, B:75:0x012a, B:117:0x0199, B:113:0x018e, B:110:0x0187, B:100:0x016a, B:97:0x0163, B:94:0x015c, B:91:0x0155, B:88:0x014e, B:85:0x0147, B:82:0x0140, B:78:0x0135] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0187, code lost:
    
        if (r25.equals("global_repair") == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x018e, code lost:
    
        if (r25.equals("region_switch") == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0067, code lost:
    
        if (r25.equals("global_rf_upgrade") == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x029c, code lost:
    
        if (r25.equals("global_rf_upgrade") == false) goto L193;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x029f, code lost:
    
        r2 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x02a7, code lost:
    
        if (r25.equals("global_preload_stage2") == false) goto L193;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x02ae, code lost:
    
        if (r25.equals("cn_to_global") == false) goto L193;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x02b5, code lost:
    
        if (r25.equals("global_sm31_stage2") == false) goto L193;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x02bc, code lost:
    
        if (r25.equals("global_device_notice") == false) goto L193;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x02c3, code lost:
    
        if (r25.equals("global_region_switch") == false) goto L193;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x02ca, code lost:
    
        if (r25.equals("global_zalo_audio") == false) goto L193;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006f, code lost:
    
        if (r25.equals("global_preload_stage2") == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x02f0, code lost:
    
        if (r25.equals("global_repair") == false) goto L238;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x02fd, code lost:
    
        if (r25.equals("region_switch") == false) goto L238;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x030a, code lost:
    
        if (r25.equals(r18) == false) goto L238;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x0317, code lost:
    
        if (r25.equals(r16) == false) goto L238;
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x031e, code lost:
    
        return r1.matches(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0077, code lost:
    
        if (r25.equals("cn_to_global") == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007e, code lost:
    
        if (r25.equals("global_sm31_stage2") == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0085, code lost:
    
        if (r25.equals("global_device_notice") == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008c, code lost:
    
        if (r25.equals("global_region_switch") == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0093, code lost:
    
        if (r25.equals("global_zalo_audio") == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b0, code lost:
    
        if (r25.equals("global_repair") == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b7, code lost:
    
        if (r25.equals("region_switch") == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00c0, code lost:
    
        if (r25.equals(r18) == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00c9, code lost:
    
        if (r25.equals("global_cn_camera") == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00d0, code lost:
    
        return r3.matches(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0135, code lost:
    
        if (r25.equals("global_rf_upgrade") == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0140, code lost:
    
        if (r25.equals("global_preload_stage2") == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0147, code lost:
    
        if (r25.equals("cn_to_global") == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x014e, code lost:
    
        if (r25.equals("global_sm31_stage2") == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0155, code lost:
    
        if (r25.equals("global_device_notice") == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x015c, code lost:
    
        if (r25.equals("global_region_switch") == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0163, code lost:
    
        if (r25.equals("global_zalo_audio") == false) goto L76;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean isValidVivoTargetOem(java.lang.String r24, java.lang.String r25, java.lang.String r26) {
        /*
            Method dump skipped, instruction units count: 1016
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.core.EnginePackageKt.isValidVivoTargetOem(java.lang.String, java.lang.String, java.lang.String):boolean");
    }

    public static final Pair sourceRegionFamily(String str) {
        str.getClass();
        char[] cArr = DISPLAY_LABEL_TRIM;
        String strTrim = StringsKt.trim(str, Arrays.copyOf(cArr, cArr.length));
        MatcherMatchResult matcherMatchResultMatchEntire = OPLUS_REGION_FAMILY_REGEX.matchEntire(strTrim);
        String str2 = "GLO";
        if (matcherMatchResultMatchEntire != null) {
            return new Pair(OPLUS_CN_CODE_REGEX.matches((CharSequence) ((ReversedListReadOnly) matcherMatchResultMatchEntire.getGroupValues()).get(4)) ? "CN" : "GLO", ((ReversedListReadOnly) matcherMatchResultMatchEntire.getGroupValues()).get(1) + "." + ((ReversedListReadOnly) matcherMatchResultMatchEntire.getGroupValues()).get(2) + "." + ((ReversedListReadOnly) matcherMatchResultMatchEntire.getGroupValues()).get(3));
        }
        MatcherMatchResult matcherMatchResultMatchEntire2 = VIVO_REGION_FAMILY_REGEX.matchEntire(strTrim);
        if (matcherMatchResultMatchEntire2 == null) {
            return null;
        }
        String str3 = (String) ((ReversedListReadOnly) matcherMatchResultMatchEntire2.getGroupValues()).get(1);
        String str4 = (String) ((ReversedListReadOnly) matcherMatchResultMatchEntire2.getGroupValues()).get(5);
        if (!StringsKt__StringsJVMKt.endsWith(str3, "_EX", false) && Intrinsics.areEqual(str4, "W10")) {
            str2 = "CN";
        }
        return new Pair(str2, ((ReversedListReadOnly) matcherMatchResultMatchEntire2.getGroupValues()).get(2) + "." + ((ReversedListReadOnly) matcherMatchResultMatchEntire2.getGroupValues()).get(3) + "." + ((ReversedListReadOnly) matcherMatchResultMatchEntire2.getGroupValues()).get(4));
    }
}
