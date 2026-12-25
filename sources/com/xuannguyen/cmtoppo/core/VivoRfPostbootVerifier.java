package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.ReversedListReadOnly;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SubSequence;
import kotlin.text.LinesIterator;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public abstract class VivoRfPostbootVerifier {
    public static final Regex CIREG_LOG_RE;
    public static final Regex E5GOPT_LOG_RE;
    public static final Regex ERAT_LOG_RE;
    public static final Regex EXACT_UNPROVISIONED_CIREG_RE;
    public static final Regex IFACE_RE;
    public static final Regex JSON_FIELD_RE;
    public static final Regex PING_LOSS_RE;
    public static final Map VN_CARRIER_VOLTE_SPECS;
    public static final Regex VOPS_RE;
    public static final Regex VOICE_REG_RE = new Regex("mVoiceRegState=([^\\s,}]+)");
    public static final Regex DATA_REG_RE = new Regex("mDataRegState=([^\\s,}]+)");
    public static final Regex LTE_BANDS_RE = new Regex("CellIdentityLte:\\{[^}]*mBands=\\[([0-9,\\s]+)]");
    public static final Regex NR_BANDS_RE = new Regex("CellIdentityNr:\\{[^}]*mBands=\\[([0-9,\\s]+)]");

    static {
        RegexOption regexOption = RegexOption.IGNORE_CASE;
        VOPS_RE = new Regex("vopsSupport=(true|false)", regexOption);
        IFACE_RE = new Regex("InterfaceName:\\s*([A-Za-z0-9_.-]{1,31})");
        PING_LOSS_RE = new Regex("([0-9]+(?:\\.[0-9]+)?)%\\s+packet\\s+loss");
        JSON_FIELD_RE = new Regex("\"(RSRP|rxC0_rsrp|rxC1_rsrp|SINR_10|target_txPwr|fbrx_delta|n1_dis|mmfail_e)\"\\s*:\\s*\"([^\"]*)\"");
        ERAT_LOG_RE = new Regex("\\bAT< \\+ERAT:\\s*([0-9,\\s]+)");
        E5GOPT_LOG_RE = new Regex("\\bAT< \\+E5GOPT:\\s*([0-9]+)");
        CIREG_LOG_RE = new Regex("\\bAT< (\\+CIREG:\\s*[0-9,\\s]+)");
        EXACT_UNPROVISIONED_CIREG_RE = new Regex("^\\+CIREG:\\s*\\d+\\s*,\\s*0(?:\\s*,\\s*0)?$", regexOption);
        VN_CARRIER_VOLTE_SPECS = MapsKt__MapsKt.mapOf(new Pair("45201", new Triple("MobiFone", "999", "DK VOLTE")), new Pair("45202", new Triple("VinaPhone", "888", "HD")), new Pair("45203", new Triple("MVNO VN", "", "")), new Pair("45204", new Triple("Viettel", "191", "HDCALL")), new Pair("45205", new Triple("Vietnamobile", "123", "ON")), new Pair("45206", new Triple("Viettel", "191", "HDCALL")), new Pair("45207", new Triple("Gmobile", "", "")), new Pair("45208", new Triple("iTel", "888", "HD")), new Pair("45209", new Triple("Wintel", "", "")));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:103:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:106:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:109:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:112:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:119:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:123:0x0217 A[LOOP:0: B:121:0x0211->B:123:0x0217, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:127:0x023c  */
    /* JADX WARN: Code duplicated, block: B:132:0x0248  */
    /* JADX WARN: Code duplicated, block: B:135:0x025a  */
    /* JADX WARN: Code duplicated, block: B:136:0x025d  */
    /* JADX WARN: Code duplicated, block: B:13:0x003b  */
    /* JADX WARN: Code duplicated, block: B:142:0x0272  */
    /* JADX WARN: Code duplicated, block: B:146:0x027b  */
    /* JADX WARN: Code duplicated, block: B:152:0x0290  */
    /* JADX WARN: Code duplicated, block: B:159:0x02bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:160:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:161:0x02c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:162:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:164:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:165:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:168:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:171:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:174:0x030a A[LOOP:2: B:172:0x0304->B:174:0x030a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:186:0x034e  */
    /* JADX WARN: Code duplicated, block: B:187:0x0351  */
    /* JADX WARN: Code duplicated, block: B:189:0x0355  */
    /* JADX WARN: Code duplicated, block: B:191:0x035c  */
    /* JADX WARN: Code duplicated, block: B:192:0x035e  */
    /* JADX WARN: Code duplicated, block: B:195:0x0366  */
    /* JADX WARN: Code duplicated, block: B:199:0x0375  */
    /* JADX WARN: Code duplicated, block: B:202:0x0382  */
    /* JADX WARN: Code duplicated, block: B:213:0x039d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:214:0x039f  */
    /* JADX WARN: Code duplicated, block: B:217:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:222:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:225:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:227:0x03de  */
    /* JADX WARN: Code duplicated, block: B:230:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:238:0x040e  */
    /* JADX WARN: Code duplicated, block: B:241:0x0417  */
    /* JADX WARN: Code duplicated, block: B:244:0x0420  */
    /* JADX WARN: Code duplicated, block: B:247:0x0429  */
    /* JADX WARN: Code duplicated, block: B:250:0x0432  */
    /* JADX WARN: Code duplicated, block: B:253:0x043b  */
    /* JADX WARN: Code duplicated, block: B:256:0x0446  */
    /* JADX WARN: Code duplicated, block: B:259:0x0451  */
    /* JADX WARN: Code duplicated, block: B:262:0x045c  */
    /* JADX WARN: Code duplicated, block: B:265:0x046a  */
    /* JADX WARN: Code duplicated, block: B:268:0x047c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0055  */
    /* JADX WARN: Code duplicated, block: B:271:0x048e  */
    /* JADX WARN: Code duplicated, block: B:274:0x0499  */
    /* JADX WARN: Code duplicated, block: B:278:0x04de A[LOOP:3: B:276:0x04d8->B:278:0x04de, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:49:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:61:0x0119  */
    /* JADX WARN: Code duplicated, block: B:63:0x011c  */
    /* JADX WARN: Code duplicated, block: B:68:0x0137  */
    /* JADX WARN: Code duplicated, block: B:70:0x013a  */
    /* JADX WARN: Code duplicated, block: B:72:0x0143  */
    /* JADX WARN: Code duplicated, block: B:83:0x015e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0179  */
    /* JADX WARN: Code duplicated, block: B:91:0x0181  */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0164, code lost:
    
        r8 = "mt6991";
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String buildDiagnosticSnapshotJson(java.lang.String r22, com.xuannguyen.cmtoppo.core.VivoRfPostbootResult r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, boolean r28, boolean r29) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 1288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.core.VivoRfPostbootVerifier.buildDiagnosticSnapshotJson(java.lang.String, com.xuannguyen.cmtoppo.core.VivoRfPostbootResult, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean):java.lang.String");
    }

    public static ArrayList extractUnprovisionedVnVolteSims(String str, String str2, String str3) {
        VivoRfUnprovisionedVolteSim vivoRfUnprovisionedVolteSimResolveVnCarrierVolteSim;
        ErrorCode$EnumUnboxingLocalUtility.m(str, str2, str3);
        List listSplit$default = StringsKt.split$default(str, new char[]{','});
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.trim((String) it.next()).toString());
        }
        List listListOf = UnsignedKt.listOf((Object[]) new String[]{str2, str3});
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < 2; i++) {
            String str4 = (String) CollectionsKt.getOrNull(i, arrayList);
            if (str4 == null) {
                str4 = "";
            }
            if (str4.length() != 0 && isExactUnprovisionedVolteCireg((String) listListOf.get(i)) && (vivoRfUnprovisionedVolteSimResolveVnCarrierVolteSim = resolveVnCarrierVolteSim(i + 1, str4)) != null) {
                arrayList2.add(vivoRfUnprovisionedVolteSimResolveVnCarrierVolteSim);
            }
        }
        return arrayList2;
    }

    public static boolean isExactUnprovisionedVolteCireg(String str) {
        if (str != null) {
            return EXACT_UNPROVISIONED_CIREG_RE.matches(StringsKt.trim(str).toString());
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:244:0x04f4  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static VivoRfPostbootResult parse(String str, String str2) {
        boolean z;
        Boolean bool;
        Integer intOrNull;
        Integer intOrNull2;
        Integer intOrNull3;
        Integer intOrNull4;
        Integer intOrNull5;
        Double dValueOf;
        str.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator it = StringsKt.lineSequence(str).iterator();
        String string = "";
        String str3 = string;
        String str4 = str3;
        String str5 = str4;
        String str6 = str5;
        String strTake = str6;
        String strTake2 = strTake;
        String str7 = strTake2;
        String str8 = str7;
        String str9 = str8;
        String str10 = str9;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        int i = 0;
        int iIntValue = -999;
        int iIntValue2 = -999;
        int iIntValue3 = -999;
        int iIntValue4 = -999;
        int iIntValue5 = -999;
        Boolean bool2 = null;
        Boolean boolValueOf = null;
        int iDoubleValue = -1;
        int iIntValue6 = -1;
        int i2 = -1;
        int i3 = -1;
        while (true) {
            LinesIterator linesIterator = (LinesIterator) it;
            char c = ',';
            if (!linesIterator.hasNext()) {
                break;
            }
            String string2 = StringsKt.trim((String) linesIterator.next()).toString();
            if (StringsKt__StringsJVMKt.startsWith(string2, "sim_operator=", false)) {
                string = StringsKt.trim(StringsKt.removePrefix("sim_operator=", string2)).toString();
            } else if (StringsKt__StringsJVMKt.startsWith(string2, "cmt_inet_ping_iface=", false)) {
                String string3 = StringsKt.trim(StringsKt.removePrefix("cmt_inet_ping_iface=", string2)).toString();
                if (str5.length() == 0) {
                    str5 = string3;
                }
            } else {
                MatcherMatchResult matcherMatchResultFind$default = Regex.find$default(PING_LOSS_RE, string2);
                if (matcherMatchResultFind$default != null) {
                    String str11 = (String) ((ReversedListReadOnly) matcherMatchResultFind$default.getGroupValues()).get(1);
                    str11.getClass();
                    try {
                        dValueOf = StringsKt__StringNumberConversionsJVMKt.isValidFloat$StringsKt__StringNumberConversionsJVMKt(str11) ? Double.valueOf(Double.parseDouble(str11)) : null;
                    } catch (NumberFormatException unused) {
                    }
                    if (dValueOf != null) {
                        iDoubleValue = (int) dValueOf.doubleValue();
                    }
                }
                if (StringsKt.contains(string2, "NetworkAgentInfo", false)) {
                    boolean z5 = StringsKt.contains(string2, "TRANSPORT_WIFI", false) || StringsKt.contains(string2, "Transports: WIFI", false);
                    boolean z6 = StringsKt.contains(string2, "TRANSPORT_CELLULAR", false) || StringsKt.contains(string2, "Transports: CELLULAR", false);
                    if (z5 && StringsKt.contains(string2, "CONNECTED", false)) {
                        z2 = true;
                    } else if (z6) {
                        MatcherMatchResult matcherMatchResultFind$default2 = Regex.find$default(IFACE_RE, string2);
                        String str12 = matcherMatchResultFind$default2 != null ? (String) ((ReversedListReadOnly) matcherMatchResultFind$default2.getGroupValues()).get(1) : null;
                        if (str12 == null) {
                            str12 = "";
                        }
                        boolean z7 = StringsKt.contains(string2, "VALIDATED", false) && !StringsKt.contains(string2, "NOT_VALIDATED", false);
                        boolean z8 = StringsKt.contains(string2, "extra: ims", true) || (StringsKt.contains(string2, "IMS", false) && !StringsKt.contains(string2, "INTERNET", false));
                        boolean z9 = !z8 && (StringsKt.contains(string2, "extra: v-internet", true) || StringsKt.contains(string2, "INTERNET", false));
                        if (str12.length() > 0) {
                            if (z8 && str6.length() == 0) {
                                str6 = str12;
                                z4 = z7;
                            } else if (z9 && str5.length() == 0) {
                                str5 = str12;
                                z3 = z7;
                            }
                        }
                    }
                }
                if (StringsKt.contains(string2, "DSRS-", false) || StringsKt.contains(string2, "DSRM-", false) || StringsKt.contains(string2, "Recovered: false", false)) {
                    i++;
                }
                if (StringsKt.contains(string2, "+EDMFAPP:", false)) {
                    Iterator it2 = Regex.findAll$default(JSON_FIELD_RE, string2).iterator();
                    while (true) {
                        SubSequence.AnonymousClass1 anonymousClass1 = (SubSequence.AnonymousClass1) it2;
                        if (!anonymousClass1.hasNext()) {
                            break;
                        }
                        MatcherMatchResult matcherMatchResult = (MatcherMatchResult) anonymousClass1.next();
                        String str13 = (String) ((ReversedListReadOnly) matcherMatchResult.getGroupValues()).get(1);
                        String string4 = StringsKt.trim((String) ((ReversedListReadOnly) matcherMatchResult.getGroupValues()).get(2)).toString();
                        switch (str13.hashCode()) {
                            case -1482107420:
                                if (str13.equals("SINR_10") && (intOrNull = StringsKt__StringsJVMKt.toIntOrNull(string4)) != null) {
                                    iIntValue4 = intOrNull.intValue();
                                }
                                break;
                            case -1097578542:
                                if (str13.equals("n1_dis") && string4.length() > 0) {
                                    strTake = StringsKt.take(64, string4);
                                }
                                break;
                            case -848006853:
                                if (str13.equals("fbrx_delta")) {
                                    List listSplit$default = StringsKt.split$default(string4, new char[]{','});
                                    ArrayList arrayList = new ArrayList();
                                    Iterator it3 = listSplit$default.iterator();
                                    while (it3.hasNext()) {
                                        Integer intOrNull6 = StringsKt__StringsJVMKt.toIntOrNull(StringsKt.trim((String) it3.next()).toString());
                                        if (intOrNull6 != null) {
                                            arrayList.add(intOrNull6);
                                        }
                                    }
                                    Integer num = (Integer) CollectionsKt.maxOrNull(arrayList);
                                    if (num != null) {
                                        iIntValue6 = num.intValue();
                                    }
                                }
                                break;
                            case -408887317:
                                if (str13.equals("rxC0_rsrp") && (intOrNull2 = StringsKt__StringsJVMKt.toIntOrNull(string4)) != null) {
                                    iIntValue2 = intOrNull2.intValue();
                                }
                                break;
                            case -380258166:
                                if (str13.equals("rxC1_rsrp") && (intOrNull3 = StringsKt__StringsJVMKt.toIntOrNull(string4)) != null) {
                                    iIntValue3 = intOrNull3.intValue();
                                }
                                break;
                            case -196865543:
                                if (str13.equals("target_txPwr") && (intOrNull4 = StringsKt__StringsJVMKt.toIntOrNull(string4)) != null) {
                                    iIntValue5 = intOrNull4.intValue();
                                }
                                break;
                            case 2525247:
                                if (str13.equals("RSRP") && (intOrNull5 = StringsKt__StringsJVMKt.toIntOrNull(string4)) != null) {
                                    iIntValue = intOrNull5.intValue();
                                }
                                break;
                            case 1954408740:
                                if (str13.equals("mmfail_e") && string4.length() > 0) {
                                    strTake2 = StringsKt.take(64, string4);
                                }
                                break;
                        }
                    }
                }
                boolean z10 = (StringsKt.contains(string2, "RILJ", false) && (StringsKt.contains(string2, "[SUB1]", false) || StringsKt.contains(string2, "[1]", false))) || StringsKt.contains(string2, "AT_2", false) || StringsKt.contains(string2, "SIM2", false);
                MatcherMatchResult matcherMatchResultFind$default3 = Regex.find$default(ERAT_LOG_RE, string2);
                if (matcherMatchResultFind$default3 != null) {
                    String strM = ObjectListKt$$ExternalSyntheticOutline0.m("+ERAT: ", StringsKt.trim((String) ((ReversedListReadOnly) matcherMatchResultFind$default3.getGroupValues()).get(1)).toString());
                    if (z10) {
                        str8 = strM;
                    } else {
                        str7 = strM;
                    }
                }
                MatcherMatchResult matcherMatchResultFind$default4 = Regex.find$default(E5GOPT_LOG_RE, string2);
                if (matcherMatchResultFind$default4 != null) {
                    Integer intOrNull7 = StringsKt__StringsJVMKt.toIntOrNull((String) ((ReversedListReadOnly) matcherMatchResultFind$default4.getGroupValues()).get(1));
                    int iIntValue7 = intOrNull7 != null ? intOrNull7.intValue() : -1;
                    if (iIntValue7 >= 0) {
                        if (z10) {
                            i3 = iIntValue7;
                        } else {
                            i2 = iIntValue7;
                        }
                    }
                }
                MatcherMatchResult matcherMatchResultFind$default5 = Regex.find$default(CIREG_LOG_RE, string2);
                if (matcherMatchResultFind$default5 != null) {
                    String string5 = StringsKt.trim((String) ((ReversedListReadOnly) matcherMatchResultFind$default5.getGroupValues()).get(1)).toString();
                    if (z10) {
                        str10 = string5;
                    } else {
                        str9 = string5;
                    }
                }
                MatcherMatchResult matcherMatchResultFind$default6 = Regex.find$default(VOICE_REG_RE, string2);
                if (matcherMatchResultFind$default6 != null) {
                    String str14 = (String) ((ReversedListReadOnly) matcherMatchResultFind$default6.getGroupValues()).get(1);
                    if (str3.length() == 0 || StringsKt.contains(str14, "IN_SERVICE", true)) {
                        str3 = str14;
                    }
                }
                MatcherMatchResult matcherMatchResultFind$default7 = Regex.find$default(DATA_REG_RE, string2);
                if (matcherMatchResultFind$default7 != null) {
                    String str15 = (String) ((ReversedListReadOnly) matcherMatchResultFind$default7.getGroupValues()).get(1);
                    if (str4.length() == 0 || StringsKt.contains(str15, "IN_SERVICE", true)) {
                        str4 = str15;
                    }
                }
                Iterator it4 = Regex.findAll$default(LTE_BANDS_RE, string2).iterator();
                while (true) {
                    SubSequence.AnonymousClass1 anonymousClass2 = (SubSequence.AnonymousClass1) it4;
                    if (!anonymousClass2.hasNext()) {
                        break;
                    }
                    List listSplit$default2 = StringsKt.split$default((CharSequence) ((ReversedListReadOnly) ((MatcherMatchResult) anonymousClass2.next()).getGroupValues()).get(1), new char[]{c});
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it5 = listSplit$default2.iterator();
                    while (it5.hasNext()) {
                        Integer intOrNull8 = StringsKt__StringsJVMKt.toIntOrNull(StringsKt.trim((String) it5.next()).toString());
                        if (intOrNull8 != null) {
                            arrayList2.add(intOrNull8);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList();
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        char c2 = c;
                        Object obj = arrayList2.get(i4);
                        i4++;
                        if (((Number) obj).intValue() > 0) {
                            arrayList3.add(obj);
                        }
                        c = c2;
                    }
                    char c3 = c;
                    int size2 = arrayList3.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj2 = arrayList3.get(i5);
                        i5++;
                        linkedHashSet.add(Integer.valueOf(((Number) obj2).intValue()));
                    }
                    c = c3;
                }
                char c4 = c;
                Iterator it6 = Regex.findAll$default(NR_BANDS_RE, string2).iterator();
                while (true) {
                    SubSequence.AnonymousClass1 anonymousClass3 = (SubSequence.AnonymousClass1) it6;
                    if (!anonymousClass3.hasNext()) {
                        break;
                    }
                    List listSplit$default3 = StringsKt.split$default((CharSequence) ((ReversedListReadOnly) ((MatcherMatchResult) anonymousClass3.next()).getGroupValues()).get(1), new char[]{c4});
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it7 = listSplit$default3.iterator();
                    while (it7.hasNext()) {
                        Integer intOrNull9 = StringsKt__StringsJVMKt.toIntOrNull(StringsKt.trim((String) it7.next()).toString());
                        if (intOrNull9 != null) {
                            arrayList4.add(intOrNull9);
                        }
                    }
                    ArrayList arrayList5 = new ArrayList();
                    int size3 = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size3) {
                        Object obj3 = arrayList4.get(i6);
                        i6++;
                        if (((Number) obj3).intValue() > 0) {
                            arrayList5.add(obj3);
                        }
                    }
                    int size4 = arrayList5.size();
                    int i7 = 0;
                    while (i7 < size4) {
                        Object obj4 = arrayList5.get(i7);
                        i7++;
                        linkedHashSet2.add(Integer.valueOf(((Number) obj4).intValue()));
                    }
                }
                if (StringsKt.contains(string2, "mImsMmTelRegistrationState", true) || StringsKt.contains(string2, "IMS_REGISTERED", false)) {
                    if (StringsKt.contains(string2, "IMS_REGISTERED", true) && !StringsKt.contains(string2, "NOT_REGISTERED", true)) {
                        bool = Boolean.TRUE;
                    } else if (!StringsKt.contains(string2, "NOT_REGISTERED", true)) {
                        bool2 = bool2;
                    } else if (!Intrinsics.areEqual(bool2, Boolean.TRUE)) {
                        bool2 = bool2;
                        bool = Boolean.FALSE;
                    }
                    bool2 = bool;
                } else {
                    bool2 = bool2;
                }
                bool2 = bool2;
                MatcherMatchResult matcherMatchResultFind$default8 = Regex.find$default(VOPS_RE, string2);
                if (matcherMatchResultFind$default8 != null) {
                    boolean zEquals = StringsKt__StringsJVMKt.equals((String) ((ReversedListReadOnly) matcherMatchResultFind$default8.getGroupValues()).get(1), "true");
                    if (boolValueOf == null || zEquals) {
                        boolValueOf = Boolean.valueOf(zEquals);
                    }
                }
            }
        }
        GeneratedVivoRfUpgradePolicy generatedVivoRfUpgradePolicy = (GeneratedVivoRfUpgradePolicy) GeneratedOemPolicy.VIVO_RF_UPGRADE_POLICIES.get(str2);
        EmptyList emptyList = EmptyList.INSTANCE;
        Set set = generatedVivoRfUpgradePolicy != null ? CollectionsKt.toSet(emptyList) : null;
        if (set == null) {
            set = EmptySet.INSTANCE;
        }
        EmptyList emptyList2 = generatedVivoRfUpgradePolicy != null ? emptyList : null;
        if (emptyList2 == null) {
            emptyList2 = emptyList;
        }
        EmptyList emptyList3 = generatedVivoRfUpgradePolicy != null ? emptyList : null;
        if (emptyList3 != null) {
            emptyList = emptyList3;
        }
        Set set2 = CollectionsKt.toSet(CollectionsKt.plus((Collection) emptyList2, (Iterable) emptyList));
        ListBuilder listBuilderCreateListBuilder = UnsignedKt.createListBuilder();
        Iterator it8 = CollectionsKt.sorted(linkedHashSet).iterator();
        while (it8.hasNext()) {
            int iIntValue8 = ((Number) it8.next()).intValue();
            if (set.contains(Integer.valueOf(iIntValue8))) {
                listBuilderCreateListBuilder.add("LTE:" + iIntValue8);
            }
        }
        Iterator it9 = CollectionsKt.sorted(linkedHashSet2).iterator();
        while (it9.hasNext()) {
            int iIntValue9 = ((Number) it9.next()).intValue();
            if (set2.contains(Integer.valueOf(iIntValue9))) {
                listBuilderCreateListBuilder.add("NR:" + iIntValue9);
            }
        }
        ListBuilder listBuilderBuild = UnsignedKt.build(listBuilderCreateListBuilder);
        List listSplit$default4 = StringsKt.split$default(string, new char[]{','});
        if (listSplit$default4.isEmpty()) {
            z = false;
        } else {
            Iterator it10 = listSplit$default4.iterator();
            while (true) {
                if (!it10.hasNext()) {
                    break;
                }
                if (Intrinsics.areEqual(StringsKt.trim((String) it10.next()).toString(), "45205")) {
                    z = true;
                }
            }
            z = false;
        }
        return new VivoRfPostbootResult(str2, string, str3, str4, CollectionsKt.sorted(linkedHashSet), CollectionsKt.sorted(linkedHashSet2), listBuilderBuild, bool2, boolValueOf, z, z2, str5, z3, iDoubleValue, str6, z4, i, iIntValue, iIntValue2, iIntValue3, iIntValue4, iIntValue5, iIntValue6, strTake, strTake2, str7, str8, i2, i3, str9, str10);
    }

    public static VivoRfUnprovisionedVolteSim resolveVnCarrierVolteSim(int i, String str) {
        String strM;
        str.getClass();
        if (1 <= i && i < 3) {
            StringBuilder sb = new StringBuilder();
            int length = str.length();
            for (int i2 = 0; i2 < length; i2++) {
                char cCharAt = str.charAt(i2);
                if (Character.isDigit(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            String strTake = StringsKt.take(6, sb.toString());
            if (StringsKt__StringsJVMKt.startsWith(strTake, "452", false) && strTake.length() >= 5) {
                Triple triple = (Triple) VN_CARRIER_VOLTE_SPECS.get(strTake);
                if (triple == null || (strM = (String) triple.first) == null) {
                    strM = ObjectListKt$$ExternalSyntheticOutline0.m("VN (", strTake, ")");
                }
                String str2 = strM;
                String str3 = triple != null ? (String) triple.second : null;
                String str4 = str3 == null ? "" : str3;
                String str5 = triple != null ? (String) triple.third : null;
                return new VivoRfUnprovisionedVolteSim(i, strTake, str2, str4, str5 == null ? "" : str5);
            }
        }
        return null;
    }
}
