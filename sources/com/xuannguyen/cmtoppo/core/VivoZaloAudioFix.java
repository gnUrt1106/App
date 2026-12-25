package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.ReversedListReadOnly;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;
import kotlin.text.LinesIterator;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__IndentKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONException;
import org.json.JSONObject;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoZaloAudioFix {
    public static final Set TIER_A_DEVICE_IDS = CollectionsKt.toSet(GeneratedOemPolicy.VIVO_ZALO_AUDIO_DEVICES.values());
    public static final Regex SAFE_PROD_RE = new Regex("^[A-Za-z0-9._-]{2,48}$");
    public static final Regex PARCEL_LINE_RE = new Regex("^\\s*0x[0-9a-fA-F]+:\\s+([0-9a-fA-F]{8}(?:\\s+[0-9a-fA-F]{8}){0,3})");
    public static final Regex PARCEL_INLINE_RE = new Regex("Parcel\\(\\s*([0-9a-fA-F]{8}(?:\\s+[0-9a-fA-F]{8}){1,3})\\s*(?:'|\\))");
    public static final Regex PACKAGE_PRINTABLE_RE = new Regex("^[\\x20-\\x7E]{1,128}$");
    public static final List SPEECH_SPK_PRIORITY_PATHS = UnsignedKt.listOf((Object[]) new String[]{"SWB,SPK,GSM", "WB,SPK,GSM", "NB,SPK,GSM", "SPK"});

    public static String buildApplyFromStagedDirScript(String str, boolean z) {
        String strM = ObjectListKt$$ExternalSyntheticOutline0.m("'", StringsKt__StringsJVMKt.replace$default(str, "'", "'\"'\"'"), "'");
        String str2 = z ? "1" : "0";
        List list = AppSelinuxHealScript.CRITICAL_PACKAGES;
        String strBuildRootInvocationCommand$default = AppSelinuxHealScript.buildRootInvocationCommand$default(true);
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("\n            set -eu\n            umask 077\n            STAGE=", strM, "\n            MTK_VOIP=", str2, "\n            VOIP_DIR=\"/data/vendor/audiohal/audio_param\"\n            VOIP_DST=\"$VOIP_DIR/VoIPVol_AudioParam.xml\"\n            WL_DST=\"/data/bbkcore/vivo_audiopolicy_common_whitelist.xml\"\n            FC_DST=\"/data/bbkcore/vivo_audio_feature_config.xml\"\n            PRELOAD_DIR=\"/data/preload\"\n            LP_DST=\"/data/preload/local.prop\"\n            test -d \"$STAGE\" && test ! -L \"$STAGE\"\n            test -f \"$STAGE/wl.xml\" && test ! -L \"$STAGE/wl.xml\"\n            test -f \"$STAGE/fc.xml\" && test ! -L \"$STAGE/fc.xml\"\n            test -f \"$STAGE/local.prop\" && test ! -L \"$STAGE/local.prop\"\n            test -d /data/bbkcore && test ! -L /data/bbkcore\n            T0=$(/system/bin/date '+%m-%d %H:%M:%S.000' 2>/dev/null || echo '')\n            if [ \"$MTK_VOIP\" = \"1\" ]; then\n                test -f \"$STAGE/VoIPVol_AudioParam.xml\" && test ! -L \"$STAGE/VoIPVol_AudioParam.xml\"\n                test ! -L /data/vendor/audiohal\n                if [ ! -d \"$VOIP_DIR\" ]; then\n                    mkdir -p \"$VOIP_DIR\"\n                    chown audioserver:audio \"$VOIP_DIR\"\n                    chmod 0700 \"$VOIP_DIR\"\n                    chcon u:object_r:mtk_audiohal_data_file:s0 \"$VOIP_DIR\"\n                fi\n                test ! -L \"$VOIP_DIR\" && test ! -L \"$VOIP_DST\"\n                if [ ! -f \"$VOIP_DST\" ]; then\n                    : > \"$VOIP_DST\"\n                fi\n                chown audioserver:audio \"$VOIP_DST\"\n                chmod 0660 \"$VOIP_DST\"\n                chcon u:object_r:mtk_audiohal_data_file:s0 \"$VOIP_DST\"\n                cat \"$STAGE/VoIPVol_AudioParam.xml\" > \"$VOIP_DST\"\n            fi\n            for pair in \"wl:$WL_DST\" \"fc:$FC_DST\"; do\n                key=\"${pair%%:*}\"\n                dst=\"${pair#*:}\"\n                test ! -L \"$dst\"\n                if [ ! -f \"$dst\" ]; then\n                    : > \"$dst\"\n                fi\n                chown system:system \"$dst\"\n                chmod 0600 \"$dst\"\n                chcon u:object_r:vivo_data_file:s0 \"$dst\"\n                cat \"$STAGE/$key.xml\" > \"$dst\"\n            done\n            if [ ! -e \"$PRELOAD_DIR\" ]; then\n                mkdir -p \"$PRELOAD_DIR\"\n                chown 1000:1000 \"$PRELOAD_DIR\"\n                chmod 0755 \"$PRELOAD_DIR\"\n                chcon u:object_r:apk_data_file:s0 \"$PRELOAD_DIR\"\n            fi\n            test -d \"$PRELOAD_DIR\" && test ! -L \"$PRELOAD_DIR\"\n            PDIR_ATTR=$(/system/bin/lsattr -d \"$PRELOAD_DIR\" 2>/dev/null | /system/bin/awk '{print $1}' || echo '')\n            case \"$PDIR_ATTR\" in *E*) echo \"CMT_ZALO_PRELOAD_ENCRYPTED:$PRELOAD_DIR\" >&2; exit 14;; esac\n            test ! -L \"$LP_DST\"\n            if [ -f \"$LP_DST\" ]; then\n                LP_ATTR=$(/system/bin/lsattr \"$LP_DST\" 2>/dev/null | /system/bin/awk '{print $1}' || echo '')\n                case \"$LP_ATTR\" in *E*) echo \"CMT_ZALO_LOCAL_PROP_ENCRYPTED:$LP_DST\" >&2; exit 15;; esac\n                LP_INO_BEFORE=$(/system/bin/stat -c '%i' \"$LP_DST\")\n            else\n                : > \"$LP_DST\"\n                LP_INO_BEFORE=$(/system/bin/stat -c '%i' \"$LP_DST\")\n            fi\n            cat \"$STAGE/local.prop\" > \"$LP_DST\"\n            chown 1000:1000 \"$LP_DST\"\n            chmod 0644 \"$LP_DST\"\n            chcon u:object_r:apk_data_file:s0 \"$LP_DST\"\n            LP_INO_AFTER=$(/system/bin/stat -c '%i' \"$LP_DST\")\n            test \"$LP_INO_BEFORE\" = \"$LP_INO_AFTER\"\n            LP_ATTR_AFTER=$(/system/bin/lsattr \"$LP_DST\" 2>/dev/null | /system/bin/awk '{print $1}' || echo '')\n            case \"$LP_ATTR_AFTER\" in *E*) echo \"CMT_ZALO_LOCAL_PROP_ENCRYPTED_AFTER:$LP_DST\" >&2; exit 16;; esac\n            ");
        sbM3m.append(strBuildRootInvocationCommand$default);
        sbM3m.append("\n            sync\n            /system/bin/sleep 1\n            HAL_RELOAD=0\n            if [ \"$MTK_VOIP\" = \"1\" ] && [ -n \"$T0\" ] && /system/bin/timeout 5 /system/bin/logcat -d -T \"$T0\" 2>/dev/null | /system/bin/grep -q 'audioParameterChangedCallback.*VoIPVol'; then\n                HAL_RELOAD=1\n            fi\n            VOIP_PRESENT=0\n            if [ -s \"$VOIP_DST\" ]; then VOIP_PRESENT=1; fi\n            LP_TELECOM_FIX=0\n            if [ -f \"$LP_DST\" ] && /system/bin/grep -Eq '^[[:space:]]*bluetooth\\.sco\\.managed_by_audio[[:space:]]*=[[:space:]]*true[[:space:]]*$' \"$LP_DST\" 2>/dev/null; then\n                LP_TELECOM_FIX=1\n            fi\n            WL_BYTES=$(/system/bin/stat -c '%s' \"$WL_DST\" 2>/dev/null || echo -1)\n            FC_BYTES=$(/system/bin/stat -c '%s' \"$FC_DST\" 2>/dev/null || echo -1)\n            echo \"===CMT_ZALO_DISK===\"\n            echo \"mtk_voip_applicable=$MTK_VOIP\"\n            echo \"voip_overlay=$VOIP_PRESENT\"\n            echo \"local_prop_telecom_fix=$LP_TELECOM_FIX\"\n            echo \"wl_bytes=$WL_BYTES\"\n            echo \"fc_bytes=$FC_BYTES\"\n            echo \"hal_reload=$HAL_RELOAD\"\n            echo \"CMT_ZALO_AUDIO_APPLY_OK\"\n        ");
        return StringsKt__IndentKt.trimIndent(sbM3m.toString());
    }

    public static String buildFeatureConfigXml(String str, Integer num) {
        Object obj;
        String attribute;
        Element documentElement = parseXml$app(str).getDocumentElement();
        if (documentElement == null) {
            Util$$ExternalSyntheticLambda2.m("Missing feature config root");
            return null;
        }
        if (!Intrinsics.areEqual(documentElement.getTagName(), "customlists")) {
            Util$$ExternalSyntheticLambda2.m$1((Object) ObjectListKt$$ExternalSyntheticOutline0.m("Unexpected feature config root tag: ", documentElement.getTagName()));
            return null;
        }
        ArrayList arrayListDirectChildElements = directChildElements(documentElement, "clist");
        int size = arrayListDirectChildElements.size();
        int i = 0;
        int i2 = 0;
        do {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = arrayListDirectChildElements.get(i2);
            i2++;
            attribute = ((Element) obj).getAttribute("name");
            attribute.getClass();
        } while (!Intrinsics.areEqual(StringsKt.trim(attribute).toString(), "persist.vivo.audio.feature.apps.pommode"));
        Element element = (Element) obj;
        if (element == null) {
            Util$$ExternalSyntheticLambda2.m("Missing persist.vivo.audio.feature.apps.pommode in stock feature config XML");
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayListDirectChildElements2 = directChildElements(element, "item");
        int size2 = arrayListDirectChildElements2.size();
        while (i < size2) {
            Object obj2 = arrayListDirectChildElements2.get(i);
            i++;
            Element element2 = (Element) obj2;
            String attribute2 = element2.getAttribute("name");
            attribute2.getClass();
            String string = StringsKt.trim(attribute2).toString();
            String attribute3 = element2.getAttribute("value");
            attribute3.getClass();
            String string2 = StringsKt.trim(attribute3).toString();
            if (string.length() > 0) {
                linkedHashMap.put(string, string2);
            }
        }
        if (num != null) {
            linkedHashMap.put("com.zing.zalo", num.toString());
        }
        StringBuilder sb = new StringBuilder("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n<customlists>\n    <clist name=\"persist.vivo.audio.feature.apps.pommode\">\n");
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            sb.append("        <item name=\"");
            sb.append(escapeXmlAttr(str2));
            sb.append("\" value=\"");
            sb.append(escapeXmlAttr(str3));
            sb.append("\" />\n");
        }
        sb.append("    </clist>\n</customlists>\n");
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:176:0x04a9 A[LOOP:13: B:174:0x04a0->B:176:0x04a9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:260:0x048b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x045c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:271:0x04cf A[EDGE_INSN: B:271:0x04cf->B:177:0x04cf BREAK  A[LOOP:13: B:174:0x04a0->B:176:0x04a9], SYNTHETIC] */
    public static VivoZaloAudioPatchPlan buildPatchPlanFromXmls(String str, String str2, String str3, String str4, String str5, boolean z, String str6) throws TransformerException, SAXException, IOException {
        String str7;
        ArrayList arrayList;
        Integer num;
        boolean z2;
        String strSerializeXml$app;
        String strSerializeXml$app2;
        List list;
        String str8;
        String str9;
        String str10;
        String str11;
        Object obj;
        Object obj2;
        String attribute;
        String string;
        Object obj3;
        Object objCreateFailure;
        ArrayList arrayList2;
        List listDropLast;
        ArrayList arrayList3;
        Iterator it;
        IntProgressionIterator intProgressionIterator;
        Iterator it2;
        String attribute2;
        int iIntValue;
        String strM = ErrorCode$EnumUnboxingLocalUtility.m(str, str);
        if (!SAFE_PROD_RE.matches(strM)) {
            Util$$ExternalSyntheticLambda2.m$1((Object) ObjectListKt$$ExternalSyntheticOutline0.m("Invalid Vivo audio product identifier: '", strM, "'"));
            return null;
        }
        ArrayList arrayList4 = new ArrayList();
        boolean z3 = z || !(StringsKt.isBlank(str2) || StringsKt.isBlank(str3));
        if (z3) {
            Element documentElement = parseXml$app(str2).getDocumentElement();
            String str12 = "Missing AudioParam root";
            if (documentElement == null) {
                Util$$ExternalSyntheticLambda2.m("Missing AudioParam root");
                return null;
            }
            Element element = (Element) CollectionsKt.firstOrNull((List) directChildElements(documentElement, "ParamTree"));
            if (element == null) {
                Util$$ExternalSyntheticLambda2.m("Missing ParamTree in SpeechVol_AudioParam.xml");
                return null;
            }
            Element element2 = (Element) CollectionsKt.firstOrNull((List) directChildElements(documentElement, "ParamUnitPool"));
            if (element2 == null) {
                Util$$ExternalSyntheticLambda2.m("Missing ParamUnitPool in SpeechVol_AudioParam.xml");
                return null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ArrayList arrayListDirectChildElements = directChildElements(element, "Param");
            num = null;
            int size = arrayListDirectChildElements.size();
            int i = 0;
            z2 = false;
            int i2 = 1;
            while (true) {
                str9 = "path";
                str10 = str12;
                if (i >= size) {
                    break;
                }
                Object obj4 = arrayListDirectChildElements.get(i);
                i++;
                int i3 = size;
                Element element3 = (Element) obj4;
                String attribute3 = element3.getAttribute("path");
                attribute3.getClass();
                String string2 = StringsKt.trim(attribute3).toString();
                String attribute4 = element3.getAttribute("param_id");
                attribute4.getClass();
                String string3 = StringsKt.trim(attribute4).toString();
                if (string2.length() > 0 && string3.length() > 0) {
                    linkedHashMap.putIfAbsent(string2, string3);
                }
                str12 = str10;
                size = i3;
            }
            Iterator it3 = SPEECH_SPK_PRIORITY_PATHS.iterator();
            do {
                if (!it3.hasNext()) {
                    str11 = null;
                    break;
                }
                str11 = (String) linkedHashMap.get((String) it3.next());
            } while (str11 == null);
            if (str11 == null) {
                Util$$ExternalSyntheticLambda2.m("No cellular SPK path found in SpeechVol_AudioParam.xml");
                return null;
            }
            ArrayList arrayListDirectChildElements2 = directChildElements(element2, "ParamUnit");
            int size2 = arrayListDirectChildElements2.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size2) {
                    obj = null;
                    break;
                }
                obj = arrayListDirectChildElements2.get(i4);
                i4++;
                ArrayList arrayList5 = arrayListDirectChildElements2;
                String attribute5 = ((Element) obj).getAttribute("param_id");
                attribute5.getClass();
                if (Intrinsics.areEqual(StringsKt.trim(attribute5).toString(), str11)) {
                    break;
                }
                arrayListDirectChildElements2 = arrayList5;
            }
            Element element4 = (Element) obj;
            if (element4 == null) {
                Util$$ExternalSyntheticLambda2.m(ObjectListKt$$ExternalSyntheticOutline0.m("Missing ParamUnit param_id=", str11, " in SpeechVol_AudioParam.xml"));
                return null;
            }
            ArrayList arrayListDirectChildElements3 = directChildElements(element4, "Param");
            int size3 = arrayListDirectChildElements3.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size3) {
                    obj2 = null;
                    break;
                }
                obj2 = arrayListDirectChildElements3.get(i5);
                i5++;
                ArrayList arrayList6 = arrayListDirectChildElements3;
                String attribute6 = ((Element) obj2).getAttribute("name");
                attribute6.getClass();
                if (Intrinsics.areEqual(StringsKt.trim(attribute6).toString(), "dl_gain")) {
                    break;
                }
                arrayListDirectChildElements3 = arrayList6;
            }
            Element element5 = (Element) obj2;
            if (element5 == null || (attribute = element5.getAttribute("value")) == null || (string = StringsKt.trim(attribute).toString()) == null) {
                Util$$ExternalSyntheticLambda2.m("Missing dl_gain in SpeechVol ParamUnit param_id=".concat(str11));
                return null;
            }
            ArrayList gainCsv = parseGainCsv(string);
            if (!gainCsv.isEmpty()) {
                int size4 = gainCsv.size();
                int i6 = 0;
                while (i6 < size4) {
                    Object obj5 = gainCsv.get(i6);
                    int i7 = i6 + 1;
                    int i8 = size4;
                    int iIntValue2 = ((Number) obj5).intValue();
                    if (iIntValue2 < 0 || iIntValue2 >= 65) {
                        Util$$ExternalSyntheticLambda2.m(gainCsv, "SpeechVol dl_gain out of [0, 64] bounds: ");
                        return null;
                    }
                    i6 = i7;
                    size4 = i8;
                }
            }
            int size5 = gainCsv.size() - 1;
            int i9 = 0;
            while (i9 < size5) {
                int i10 = size5;
                int iIntValue3 = ((Number) gainCsv.get(i9)).intValue();
                int i11 = i9 + 1;
                if (iIntValue3 < ((Number) gainCsv.get(i11)).intValue()) {
                    Util$$ExternalSyntheticLambda2.m(gainCsv, "SpeechVol dl_gain is not monotonically non-increasing: ");
                    return null;
                }
                size5 = i10;
                i9 = i11;
            }
            if (((Number) CollectionsKt.last(gainCsv)).intValue() < 0) {
                Util$$ExternalSyntheticLambda2.m(gainCsv, "SpeechVol last dl_gain negative: ");
                return null;
            }
            if (gainCsv.isEmpty()) {
                Util$$ExternalSyntheticLambda2.m("targetGains must not be empty");
                return null;
            }
            Document xml$app = parseXml$app(str3);
            Element documentElement2 = xml$app.getDocumentElement();
            if (documentElement2 == null) {
                Util$$ExternalSyntheticLambda2.m(str10);
                return null;
            }
            Element element6 = (Element) CollectionsKt.firstOrNull((List) directChildElements(documentElement2, "ParamTree"));
            if (element6 == null) {
                Util$$ExternalSyntheticLambda2.m("Missing ParamTree in VoIPVol_AudioParam.xml");
                return null;
            }
            Element element7 = (Element) CollectionsKt.firstOrNull((List) directChildElements(documentElement2, "ParamUnitPool"));
            if (element7 == null) {
                Util$$ExternalSyntheticLambda2.m("Missing ParamUnitPool in VoIPVol_AudioParam.xml");
                return null;
            }
            ArrayList arrayListDirectChildElements4 = directChildElements(element6, "Param");
            ArrayList arrayList7 = new ArrayList();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size6 = arrayListDirectChildElements4.size();
            int i12 = 0;
            while (i12 < size6) {
                size6 = size6;
                Element element8 = (Element) arrayListDirectChildElements4.get(i12);
                String attribute7 = element8.getAttribute(str9);
                attribute7.getClass();
                i12++;
                String string4 = StringsKt.trim(attribute7).toString();
                String attribute8 = element8.getAttribute("param_id");
                attribute8.getClass();
                str9 = str9;
                String string5 = StringsKt.trim(attribute8).toString();
                if (string5.length() != 0) {
                    ArrayList arrayList8 = arrayList4;
                    ArrayList arrayList9 = arrayListDirectChildElements4;
                    char[] cArr = new char[i2];
                    cArr[0] = ',';
                    List listSplit$default = StringsKt.split$default(string4, cArr);
                    ArrayList arrayList10 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default));
                    Iterator it4 = listSplit$default.iterator();
                    while (it4.hasNext()) {
                        arrayList10.add(StringsKt.trim((String) it4.next()).toString());
                    }
                    ArrayList arrayList11 = new ArrayList();
                    int size7 = arrayList10.size();
                    ArrayList arrayList12 = gainCsv;
                    int i13 = 0;
                    while (i13 < size7) {
                        int i14 = size7;
                        Object obj6 = arrayList10.get(i13);
                        i13++;
                        if (((String) obj6).length() > 0) {
                            arrayList11.add(obj6);
                        }
                        size7 = i14;
                    }
                    if (arrayList11.isEmpty() || !Intrinsics.areEqual(CollectionsKt.last(arrayList11), "SPK")) {
                        linkedHashSet.add(string5);
                    } else {
                        arrayList7.add(element8);
                    }
                    arrayListDirectChildElements4 = arrayList9;
                    gainCsv = arrayList12;
                    arrayList4 = arrayList8;
                    i2 = 1;
                }
            }
            ArrayList arrayList13 = arrayList4;
            ArrayList arrayList14 = gainCsv;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            ArrayList arrayListDirectChildElements5 = directChildElements(element7, "ParamUnit");
            int size8 = arrayListDirectChildElements5.size();
            int i15 = 0;
            int i16 = 0;
            while (i16 < size8) {
                Object obj7 = arrayListDirectChildElements5.get(i16);
                i16++;
                Element element9 = (Element) obj7;
                String attribute9 = element9.getAttribute("param_id");
                attribute9.getClass();
                String string6 = StringsKt.trim(attribute9).toString();
                if (string6.length() > 0) {
                    linkedHashMap2.put(string6, element9);
                    Integer intOrNull = StringsKt__StringsJVMKt.toIntOrNull(string6);
                    if (intOrNull != null && (iIntValue = intOrNull.intValue()) > i15) {
                        i15 = iIntValue;
                    }
                }
            }
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            int size9 = arrayList7.size();
            int i17 = 0;
            while (i17 < size9) {
                Object obj8 = arrayList7.get(i17);
                i17++;
                Element element10 = (Element) obj8;
                String attribute10 = element10.getAttribute("param_id");
                attribute10.getClass();
                int i18 = i15;
                String string7 = StringsKt.trim(attribute10).toString();
                size9 = size9;
                Element element11 = (Element) linkedHashMap2.get(string7);
                if (element11 == null) {
                    i15 = i18;
                } else {
                    if (linkedHashSet.contains(string7)) {
                        Object obj9 = linkedHashMap3.get(string7);
                        if (obj9 == null) {
                            int i19 = i18 + 1;
                            String strValueOf = String.valueOf(i19);
                            Node nodeCloneNode = element11.cloneNode(true);
                            nodeCloneNode.getClass();
                            Element element12 = (Element) nodeCloneNode;
                            element12.setAttribute("param_id", strValueOf);
                            element7.appendChild(xml$app.createTextNode("\n    "));
                            element7.appendChild(element12);
                            linkedHashMap2.put(strValueOf, element12);
                            linkedHashMap3.put(string7, strValueOf);
                            i15 = i19;
                            obj9 = strValueOf;
                        } else {
                            i15 = i18;
                        }
                        String str13 = (String) obj9;
                        element10.setAttribute("param_id", str13);
                        linkedHashSet2.add(str13);
                    } else {
                        linkedHashSet = linkedHashSet;
                        i17 = i17;
                        linkedHashSet2.add(string7);
                        i15 = i18;
                    }
                    linkedHashSet = linkedHashSet;
                    i17 = i17;
                }
            }
            ArrayList arrayList15 = new ArrayList();
            Iterator it5 = linkedHashSet2.iterator();
            it5.getClass();
            while (it5.hasNext()) {
                Object next = it5.next();
                next.getClass();
                String str14 = (String) next;
                Element element13 = (Element) linkedHashMap2.get(str14);
                if (element13 != null) {
                    ArrayList arrayListDirectChildElements6 = directChildElements(element13, "Param");
                    int size10 = arrayListDirectChildElements6.size();
                    int i20 = 0;
                    do {
                        if (i20 >= size10) {
                            obj3 = null;
                            break;
                        }
                        obj3 = arrayListDirectChildElements6.get(i20);
                        i20++;
                        attribute2 = ((Element) obj3).getAttribute("name");
                        attribute2.getClass();
                    } while (!Intrinsics.areEqual(StringsKt.trim(attribute2).toString(), "dl_gain"));
                    Element element14 = (Element) obj3;
                    if (element14 != null) {
                        try {
                            String attribute11 = element14.getAttribute("value");
                            attribute11.getClass();
                            objCreateFailure = parseGainCsv(attribute11);
                        } catch (Throwable th) {
                            objCreateFailure = ResultKt.createFailure(th);
                        }
                        if (objCreateFailure instanceof Result.Failure) {
                            objCreateFailure = null;
                        }
                        List list2 = (List) objCreateFailure;
                        if (list2 != null) {
                            if (arrayList14.size() == list2.size() + 1 && arrayList14.size() >= 2 && ((Number) CollectionsKt.last(arrayList14)).intValue() == 0) {
                                arrayList2 = arrayList14;
                                if (((Number) arrayList2.get(arrayList14.size() - 2)).intValue() == 0) {
                                    listDropLast = CollectionsKt.dropLast(arrayList2);
                                }
                                if (list2.size() != listDropLast.size()) {
                                    arrayList13.add("step_count_mismatch:param_id=" + str14 + ":voip=" + list2.size() + ":speech=" + arrayList2.size());
                                    arrayList14 = arrayList2;
                                } else {
                                    ArrayList arrayList16 = arrayList13;
                                    IntRange indices = UnsignedKt.getIndices(list2);
                                    LinkedHashMap linkedHashMap4 = linkedHashMap2;
                                    arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(indices));
                                    it = indices.iterator();
                                    while (true) {
                                        intProgressionIterator = (IntProgressionIterator) it;
                                        it2 = it;
                                        if (intProgressionIterator.hasNext) {
                                            break;
                                        }
                                        int iNextInt = intProgressionIterator.nextInt();
                                        arrayList3.add(Integer.valueOf(Math.min(((Number) list2.get(iNextInt)).intValue(), ((Number) listDropLast.get(iNextInt)).intValue())));
                                        it = it2;
                                    }
                                    element14.setAttribute("value", CollectionsKt.joinToString$default(arrayList3, ",", null, null, null, 62));
                                    arrayList15.add(str14);
                                    linkedHashMap2 = linkedHashMap4;
                                    arrayList14 = arrayList2;
                                    arrayList13 = arrayList16;
                                }
                            } else {
                                arrayList2 = arrayList14;
                            }
                            listDropLast = arrayList2;
                            if (list2.size() != listDropLast.size()) {
                                arrayList13.add("step_count_mismatch:param_id=" + str14 + ":voip=" + list2.size() + ":speech=" + arrayList2.size());
                                arrayList14 = arrayList2;
                            } else {
                                ArrayList arrayList17 = arrayList13;
                                IntRange indices2 = UnsignedKt.getIndices(list2);
                                LinkedHashMap linkedHashMap5 = linkedHashMap2;
                                arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(indices2));
                                it = indices2.iterator();
                                while (true) {
                                    intProgressionIterator = (IntProgressionIterator) it;
                                    it2 = it;
                                    if (intProgressionIterator.hasNext) {
                                        break;
                                        break;
                                    }
                                    int iNextInt2 = intProgressionIterator.nextInt();
                                    arrayList3.add(Integer.valueOf(Math.min(((Number) list2.get(iNextInt2)).intValue(), ((Number) listDropLast.get(iNextInt2)).intValue())));
                                    it = it2;
                                }
                                element14.setAttribute("value", CollectionsKt.joinToString$default(arrayList3, ",", null, null, null, 62));
                                arrayList15.add(str14);
                                linkedHashMap2 = linkedHashMap5;
                                arrayList14 = arrayList2;
                                arrayList13 = arrayList17;
                            }
                        }
                    }
                }
            }
            ArrayList arrayList18 = arrayList14;
            arrayList = arrayList13;
            strSerializeXml$app = serializeXml$app(xml$app);
            if (arrayList15.isEmpty()) {
                Util$$ExternalSyntheticLambda2.m$1((Object) "No physical SPK curve matched in VoIPVol_AudioParam.xml for ".concat(strM));
                return null;
            }
            String strJoinToString$default = CollectionsKt.joinToString$default(arrayList18, ",", null, null, null, 62);
            strSerializeXml$app2 = serializeXml$app(parseXml$app(str3));
            list = arrayList15;
            str8 = strJoinToString$default;
            str7 = strM;
        } else {
            str7 = strM;
            arrayList = arrayList4;
            num = null;
            z2 = false;
            strSerializeXml$app = "";
            strSerializeXml$app2 = "";
            list = EmptyList.INSTANCE;
            str8 = strSerializeXml$app2;
        }
        String strBuildWhitelistXml = buildWhitelistXml(str4, true);
        boolean z4 = z2;
        String strBuildWhitelistXml2 = buildWhitelistXml(str4, z4);
        String strBuildFeatureConfigXml = buildFeatureConfigXml(str5, 3000);
        String strBuildFeatureConfigXml2 = buildFeatureConfigXml(str5, num);
        String strBuildPatchedLocalProp = buildPatchedLocalProp(str6, true);
        String strBuildPatchedLocalProp2 = buildPatchedLocalProp(str6, z4);
        if (str6 != null) {
            z4 = true;
        }
        VivoZaloAudioPatchPlan vivoZaloAudioPatchPlan = new VivoZaloAudioPatchPlan();
        vivoZaloAudioPatchPlan.product = str7;
        vivoZaloAudioPatchPlan.speechDlGain = str8;
        vivoZaloAudioPatchPlan.patchedVoipParamIds = list;
        vivoZaloAudioPatchPlan.patchedVoipXml = strSerializeXml$app;
        vivoZaloAudioPatchPlan.stockVoipXml = strSerializeXml$app2;
        vivoZaloAudioPatchPlan.patchedWhitelistXml = strBuildWhitelistXml;
        vivoZaloAudioPatchPlan.stockWhitelistXml = strBuildWhitelistXml2;
        vivoZaloAudioPatchPlan.patchedFeatureConfigXml = strBuildFeatureConfigXml;
        vivoZaloAudioPatchPlan.stockFeatureConfigXml = strBuildFeatureConfigXml2;
        vivoZaloAudioPatchPlan.warnings = arrayList;
        vivoZaloAudioPatchPlan.mtkVoipApplicable = z3;
        vivoZaloAudioPatchPlan.patchedLocalProp = strBuildPatchedLocalProp;
        vivoZaloAudioPatchPlan.revertedLocalProp = strBuildPatchedLocalProp2;
        vivoZaloAudioPatchPlan.hadOriginalLocalProp = z4;
        VarHandle.storeStoreFence();
        return vivoZaloAudioPatchPlan;
    }

    public static String buildPatchedLocalProp(String str, boolean z) {
        int iIndexOf$default;
        if (str == null) {
            str = "";
        }
        String strReplace = StringsKt__StringsJVMKt.replace$default(str, "\r\n", "\n").replace('\r', '\n');
        strReplace.getClass();
        ArrayList arrayList = new ArrayList();
        for (String str2 : StringsKt.split$default(strReplace, new char[]{'\n'})) {
            String strTrimStart = StringsKt.trimStart(str2, ' ', '\t');
            if (strTrimStart.length() <= 0 || StringsKt__StringsJVMKt.startsWith(strTrimStart, "#", false) || (iIndexOf$default = StringsKt.indexOf$default(strTrimStart, '=', 0, 6)) <= 0 || !Intrinsics.areEqual(StringsKt.trimEnd(strTrimStart.substring(0, iIndexOf$default), ' ', '\t'), "bluetooth.sco.managed_by_audio")) {
                arrayList.add(str2);
            }
        }
        while (!arrayList.isEmpty() && ((CharSequence) CollectionsKt.last(arrayList)).length() == 0) {
            arrayList.remove(arrayList.size() - 1);
        }
        if (z) {
            arrayList.add("bluetooth.sco.managed_by_audio=true");
        }
        return arrayList.isEmpty() ? "" : CollectionsKt.joinToString$default(arrayList, "\n", null, "\n", null, 58);
    }

    public static String buildRevertFromStagedDirScript(String str, boolean z) {
        String strM = ObjectListKt$$ExternalSyntheticOutline0.m("'", StringsKt__StringsJVMKt.replace$default(str, "'", "'\"'\"'"), "'");
        String str2 = z ? "1" : "0";
        List list = AppSelinuxHealScript.CRITICAL_PACKAGES;
        String strBuildRootInvocationCommand$default = AppSelinuxHealScript.buildRootInvocationCommand$default(true);
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("\n            set -eu\n            umask 077\n            STAGE=", strM, "\n            MTK_VOIP=", str2, "\n            VOIP_DIR=\"/data/vendor/audiohal/audio_param\"\n            VOIP_DST=\"$VOIP_DIR/VoIPVol_AudioParam.xml\"\n            WL_DST=\"/data/bbkcore/vivo_audiopolicy_common_whitelist.xml\"\n            FC_DST=\"/data/bbkcore/vivo_audio_feature_config.xml\"\n            LP_DST=\"/data/preload/local.prop\"\n            test -d \"$STAGE\" && test ! -L \"$STAGE\"\n            test -f \"$STAGE/stock_wl.xml\" && test ! -L \"$STAGE/stock_wl.xml\"\n            test -f \"$STAGE/stock_fc.xml\" && test ! -L \"$STAGE/stock_fc.xml\"\n            test -f \"$STAGE/stock_local.prop\" && test ! -L \"$STAGE/stock_local.prop\"\n            test -d /data/bbkcore && test ! -L /data/bbkcore\n            T0=$(/system/bin/date '+%m-%d %H:%M:%S.000' 2>/dev/null || echo '')\n            if [ \"$MTK_VOIP\" = \"1\" ]; then\n                test -f \"$STAGE/stock_voip.xml\" && test ! -L \"$STAGE/stock_voip.xml\"\n                test ! -L /data/vendor/audiohal\n                if [ -d \"$VOIP_DIR\" ]; then\n                    test ! -L \"$VOIP_DIR\" && test ! -L \"$VOIP_DST\"\n                    if [ ! -f \"$VOIP_DST\" ]; then\n                        : > \"$VOIP_DST\"\n                    fi\n                    chown audioserver:audio \"$VOIP_DST\"\n                    chmod 0660 \"$VOIP_DST\"\n                    chcon u:object_r:mtk_audiohal_data_file:s0 \"$VOIP_DST\"\n                    cat \"$STAGE/stock_voip.xml\" > \"$VOIP_DST\"\n                fi\n            fi\n            for pair in \"stock_wl:$WL_DST\" \"stock_fc:$FC_DST\"; do\n                key=\"${pair%%:*}\"\n                dst=\"${pair#*:}\"\n                test ! -L \"$dst\"\n                if [ ! -f \"$dst\" ]; then\n                    : > \"$dst\"\n                fi\n                chown system:system \"$dst\"\n                chmod 0600 \"$dst\"\n                chcon u:object_r:vivo_data_file:s0 \"$dst\"\n                cat \"$STAGE/$key.xml\" > \"$dst\"\n            done\n            if [ -e \"$LP_DST\" ]; then\n                test -f \"$LP_DST\" && test ! -L \"$LP_DST\"\n                HAD_ORIG_LP=\"1\"\n                if [ -f \"$STAGE/had_orig_local_prop.txt\" ]; then\n                    HAD_ORIG_LP=$(/system/bin/tr -d '\\r\\n ' < \"$STAGE/had_orig_local_prop.txt\")\n                fi\n                if [ \"$HAD_ORIG_LP\" = \"0\" ] && [ ! -s \"$STAGE/stock_local.prop\" ]; then\n                    rm -f \"$LP_DST\"\n                else\n                    LP_ATTR=$(/system/bin/lsattr \"$LP_DST\" 2>/dev/null | /system/bin/awk '{print $1}' || echo '')\n                    case \"$LP_ATTR\" in *E*) echo \"CMT_ZALO_LOCAL_PROP_ENCRYPTED:$LP_DST\" >&2; exit 15;; esac\n                    LP_INO_BEFORE=$(/system/bin/stat -c '%i' \"$LP_DST\")\n                    cat \"$STAGE/stock_local.prop\" > \"$LP_DST\"\n                    chown 1000:1000 \"$LP_DST\"\n                    chmod 0644 \"$LP_DST\"\n                    chcon u:object_r:apk_data_file:s0 \"$LP_DST\"\n                    LP_INO_AFTER=$(/system/bin/stat -c '%i' \"$LP_DST\")\n                    test \"$LP_INO_BEFORE\" = \"$LP_INO_AFTER\"\n                fi\n            fi\n            /system/bin/sleep 1\n            if [ \"$MTK_VOIP\" = \"1\" ]; then\n                rm -f \"$VOIP_DST\"\n            fi\n            : > \"$WL_DST\"\n            chown system:system \"$WL_DST\"\n            chmod 0600 \"$WL_DST\"\n            chcon u:object_r:vivo_data_file:s0 \"$WL_DST\"\n            : > \"$FC_DST\"\n            chown system:system \"$FC_DST\"\n            chmod 0600 \"$FC_DST\"\n            chcon u:object_r:vivo_data_file:s0 \"$FC_DST\"\n            ");
        sbM3m.append(strBuildRootInvocationCommand$default);
        sbM3m.append("\n            sync\n            HAL_RELOAD=0\n            if [ \"$MTK_VOIP\" = \"1\" ] && [ -n \"$T0\" ] && /system/bin/timeout 5 /system/bin/logcat -d -T \"$T0\" 2>/dev/null | /system/bin/grep -q 'audioParameterChangedCallback.*VoIPVol'; then\n                HAL_RELOAD=1\n            fi\n            VOIP_PRESENT=0\n            if [ -e \"$VOIP_DST\" ]; then VOIP_PRESENT=1; fi\n            LP_TELECOM_FIX=0\n            if [ -f \"$LP_DST\" ] && /system/bin/grep -Eq '^[[:space:]]*bluetooth\\.sco\\.managed_by_audio[[:space:]]*=[[:space:]]*true[[:space:]]*$' \"$LP_DST\" 2>/dev/null; then\n                LP_TELECOM_FIX=1\n            fi\n            WL_BYTES=$(/system/bin/stat -c '%s' \"$WL_DST\" 2>/dev/null || echo -1)\n            FC_BYTES=$(/system/bin/stat -c '%s' \"$FC_DST\" 2>/dev/null || echo -1)\n            echo \"===CMT_ZALO_DISK===\"\n            echo \"mtk_voip_applicable=$MTK_VOIP\"\n            echo \"voip_overlay=$VOIP_PRESENT\"\n            echo \"local_prop_telecom_fix=$LP_TELECOM_FIX\"\n            echo \"wl_bytes=$WL_BYTES\"\n            echo \"fc_bytes=$FC_BYTES\"\n            echo \"hal_reload=$HAL_RELOAD\"\n            echo \"CMT_ZALO_AUDIO_REVERT_OK\"\n        ");
        return StringsKt__IndentKt.trimIndent(sbM3m.toString());
    }

    public static String buildStageReadSourcesScript(String str, boolean z) {
        return StringsKt__IndentKt.trimIndent("\n            set -eu\n            umask 077\n            STAGE=" + ObjectListKt$$ExternalSyntheticOutline0.m("'", StringsKt__StringsJVMKt.replace$default(str, "'", "'\"'\"'"), "'") + "\n            REQUIRE_MTK=" + (z ? "1" : "0") + "\n            test ! -L \"$STAGE\"\n            mkdir -p \"$STAGE\"\n            PROD=$(/system/bin/tr -d '\\r\\n ' < /sys/kernel/audio-conf/product 2>/dev/null || true)\n            if [ -z \"$PROD\" ] || [ ! -d \"/vendor/etc/$PROD/audio_param\" ]; then\n                PROD=$(/system/bin/getprop ro.vivo.product.model | /system/bin/tr -d '\\r\\n ')\n            fi\n            if [ -z \"$PROD\" ]; then\n                PROD=$(/system/bin/getprop ro.product.model | /system/bin/tr -d '\\r\\n ')\n            fi\n            SPEECH_SRC=\"/vendor/etc/$PROD/audio_param/SpeechVol_AudioParam.xml\"\n            VOIP_SRC=\"/vendor/etc/$PROD/audio_param/VoIPVol_AudioParam.xml\"\n            WL_SRC=\"/system/etc/vivoaudiopolicy/vivo_audiopolicy_common_whitelist.xml\"\n            FC_SRC=\"/system/etc/vivoaudiopolicy/vivo_audio_feature_config.xml\"\n            LP_SRC=\"/data/preload/local.prop\"\n            for f in \"$WL_SRC\" \"$FC_SRC\"; do\n                if [ ! -f \"$f\" ]; then\n                    echo \"CMT_ZALO_SOURCE_MISSING:$f\" >&2\n                    exit 11\n                fi\n            done\n            if [ \"$REQUIRE_MTK\" = \"1\" ]; then\n                for f in \"$SPEECH_SRC\" \"$VOIP_SRC\"; do\n                    if [ ! -f \"$f\" ]; then\n                        echo \"CMT_ZALO_SOURCE_MISSING:$f\" >&2\n                        exit 11\n                    fi\n                done\n            fi\n            printf '%s\\n' \"$PROD\" > \"$STAGE/product.txt\"\n            if [ \"$REQUIRE_MTK\" = \"1\" ] && [ -f \"$SPEECH_SRC\" ] && [ -f \"$VOIP_SRC\" ]; then\n                /system/bin/cat \"$SPEECH_SRC\" > \"$STAGE/speech.xml\"\n                /system/bin/cat \"$VOIP_SRC\" > \"$STAGE/voip.xml\"\n                printf '1\\n' > \"$STAGE/has_mtk_voip.txt\"\n            else\n                printf '0\\n' > \"$STAGE/has_mtk_voip.txt\"\n            fi\n            /system/bin/cat \"$WL_SRC\" > \"$STAGE/wl.xml\"\n            /system/bin/cat \"$FC_SRC\" > \"$STAGE/fc.xml\"\n            if [ -e \"$LP_SRC\" ]; then\n                test -f \"$LP_SRC\" && test ! -L \"$LP_SRC\"\n                /system/bin/cat \"$LP_SRC\" > \"$STAGE/local.prop\"\n                printf '1\\n' > \"$STAGE/has_local_prop.txt\"\n            else\n                printf '0\\n' > \"$STAGE/has_local_prop.txt\"\n            fi\n            /system/bin/chown -R 2000:2000 \"$STAGE\"\n            /system/bin/chmod 0700 \"$STAGE\"\n            /system/bin/chmod 0600 \"$STAGE\"/*\n            echo \"CMT_ZALO_AUDIO_SOURCES_STAGED:$PROD\"\n        ");
    }

    public static String buildWhitelistXml(String str, boolean z) {
        Object obj;
        String attribute;
        Element documentElement = parseXml$app(str).getDocumentElement();
        if (documentElement == null) {
            Util$$ExternalSyntheticLambda2.m("Missing whitelist root");
            return null;
        }
        if (!Intrinsics.areEqual(documentElement.getTagName(), "lists")) {
            Util$$ExternalSyntheticLambda2.m$1((Object) ObjectListKt$$ExternalSyntheticOutline0.m("Unexpected whitelist root tag: ", documentElement.getTagName()));
            return null;
        }
        ArrayList arrayListDirectChildElements = directChildElements(documentElement, "list");
        int size = arrayListDirectChildElements.size();
        int i = 0;
        int i2 = 0;
        do {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = arrayListDirectChildElements.get(i2);
            i2++;
            attribute = ((Element) obj).getAttribute("name");
            attribute.getClass();
        } while (!Intrinsics.areEqual(StringsKt.trim(attribute).toString(), "vivo_audio_policy_speakerphone_without_touch_whitelist"));
        Element element = (Element) obj;
        if (element == null) {
            Util$$ExternalSyntheticLambda2.m("Missing vivo_audio_policy_speakerphone_without_touch_whitelist in stock whitelist XML");
            return null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayListDirectChildElements2 = directChildElements(element, "item");
        int size2 = arrayListDirectChildElements2.size();
        while (i < size2) {
            Object obj2 = arrayListDirectChildElements2.get(i);
            i++;
            String attribute2 = ((Element) obj2).getAttribute("value");
            attribute2.getClass();
            String string = StringsKt.trim(attribute2).toString();
            if (string.length() > 0 && (z || !string.equals("com.zing.zalo"))) {
                linkedHashSet.add(string);
            }
        }
        if (z) {
            linkedHashSet.add("com.zing.zalo");
        }
        StringBuilder sb = new StringBuilder("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n<lists>\n    <list name=\"vivo_audio_policy_speakerphone_without_touch_whitelist\">\n");
        Iterator it = linkedHashSet.iterator();
        it.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            sb.append("        <item value=\"");
            sb.append(escapeXmlAttr((String) next));
            sb.append("\"/>\n");
        }
        sb.append("    </list>\n</lists>\n");
        return sb.toString();
    }

    public static byte[] decodeParcelBytes$app(String str) {
        MatcherMatchResult matcherMatchResultFind$default;
        List listListOf;
        List listListOf2;
        boolean z = true;
        if (StringsKt.contains(str, "Parcel(Error", true) || StringsKt.contains(str, "does not exist", true)) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Iterator it = StringsKt.lineSequence(str).iterator();
        int iEnd = 0;
        boolean z2 = false;
        while (true) {
            LinesIterator linesIterator = (LinesIterator) it;
            if (!linesIterator.hasNext()) {
                if (!z2 && (matcherMatchResultFind$default = Regex.find$default(PARCEL_INLINE_RE, str)) != null) {
                    String string = StringsKt.trim((String) ((ReversedListReadOnly) matcherMatchResultFind$default.getGroupValues()).get(1)).toString();
                    Pattern patternCompile = Pattern.compile("\\s+");
                    patternCompile.getClass();
                    string.getClass();
                    Matcher matcher = patternCompile.matcher(string);
                    if (matcher.find()) {
                        ArrayList arrayList = new ArrayList(10);
                        do {
                            arrayList.add(string.subSequence(iEnd, matcher.start()).toString());
                            iEnd = matcher.end();
                        } while (matcher.find());
                        arrayList.add(string.subSequence(iEnd, string.length()).toString());
                        listListOf = arrayList;
                    } else {
                        listListOf = UnsignedKt.listOf(string.toString());
                    }
                    Iterator it2 = listListOf.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Long longOrNull = StringsKt__StringsJVMKt.toLongOrNull(16, (String) it2.next());
                        if (longOrNull == null) {
                            return null;
                        }
                        int iLongValue = (int) longOrNull.longValue();
                        byteArrayOutputStream.write(iLongValue & 255);
                        byteArrayOutputStream.write((iLongValue >>> 8) & 255);
                        byteArrayOutputStream.write((iLongValue >>> 16) & 255);
                        byteArrayOutputStream.write((iLongValue >>> 24) & 255);
                    }
                } else {
                    z = z2;
                }
                if (!z || byteArrayOutputStream.size() < 8) {
                    return null;
                }
                return byteArrayOutputStream.toByteArray();
            }
            MatcherMatchResult matcherMatchResultFind$default2 = Regex.find$default(PARCEL_LINE_RE, (String) linesIterator.next());
            if (matcherMatchResultFind$default2 != null) {
                String string2 = StringsKt.trim((String) ((ReversedListReadOnly) matcherMatchResultFind$default2.getGroupValues()).get(1)).toString();
                Pattern patternCompile2 = Pattern.compile("\\s+");
                patternCompile2.getClass();
                string2.getClass();
                Matcher matcher2 = patternCompile2.matcher(string2);
                if (matcher2.find()) {
                    ArrayList arrayList2 = new ArrayList(10);
                    int iEnd2 = 0;
                    do {
                        arrayList2.add(string2.subSequence(iEnd2, matcher2.start()).toString());
                        iEnd2 = matcher2.end();
                    } while (matcher2.find());
                    arrayList2.add(string2.subSequence(iEnd2, string2.length()).toString());
                    listListOf2 = arrayList2;
                } else {
                    listListOf2 = UnsignedKt.listOf(string2.toString());
                }
                Iterator it3 = listListOf2.iterator();
                while (it3.hasNext()) {
                    Long longOrNull2 = StringsKt__StringsJVMKt.toLongOrNull(16, (String) it3.next());
                    if (longOrNull2 == null) {
                        return null;
                    }
                    int iLongValue2 = (int) longOrNull2.longValue();
                    byteArrayOutputStream.write(iLongValue2 & 255);
                    byteArrayOutputStream.write((iLongValue2 >>> 8) & 255);
                    byteArrayOutputStream.write((iLongValue2 >>> 16) & 255);
                    byteArrayOutputStream.write((iLongValue2 >>> 24) & 255);
                }
                z2 = true;
            }
        }
    }

    public static ArrayList directChildElements(Element element, String str) {
        ArrayList arrayList = new ArrayList();
        NodeList childNodes = element.getChildNodes();
        int length = childNodes.getLength();
        for (int i = 0; i < length; i++) {
            Node nodeItem = childNodes.item(i);
            if ((nodeItem instanceof Element) && Intrinsics.areEqual(((Element) nodeItem).getTagName(), str)) {
                arrayList.add(nodeItem);
            }
        }
        return arrayList;
    }

    public static String escapeXmlAttr(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\"') {
                sb.append("&quot;");
            } else if (cCharAt == '<') {
                sb.append("&lt;");
            } else if (cCharAt == '>') {
                sb.append("&gt;");
            } else if (cCharAt == '&') {
                sb.append("&amp;");
            } else if (cCharAt != '\'') {
                sb.append(cCharAt);
            } else {
                sb.append("&apos;");
            }
        }
        return sb.toString();
    }

    public static List parseBinderStringList$app(String str, boolean z) {
        int int32LE;
        byte[] bArrDecodeParcelBytes$app = decodeParcelBytes$app(str);
        if (bArrDecodeParcelBytes$app == null) {
            return null;
        }
        int i = 8;
        if (bArrDecodeParcelBytes$app.length < 8) {
            return null;
        }
        if (readInt32LE(0, bArrDecodeParcelBytes$app) != 0) {
            return null;
        }
        int int32LE2 = readInt32LE(4, bArrDecodeParcelBytes$app);
        if (z && int32LE2 == 0) {
            return EmptyList.INSTANCE;
        }
        if (1 > int32LE2 || int32LE2 >= 257) {
            return null;
        }
        ArrayList arrayList = new ArrayList(int32LE2);
        for (int i2 = 0; i2 < int32LE2; i2++) {
            int i3 = i + 4;
            if (i3 > bArrDecodeParcelBytes$app.length || 1 > (int32LE = readInt32LE(i, bArrDecodeParcelBytes$app)) || int32LE >= 129) {
                return null;
            }
            int i4 = int32LE * 2;
            if (i3 + i4 + 2 > bArrDecodeParcelBytes$app.length) {
                return null;
            }
            String str2 = new String(bArrDecodeParcelBytes$app, i3, i4, Charsets.UTF_16LE);
            if (!PACKAGE_PRINTABLE_RE.matches(str2)) {
                return null;
            }
            arrayList.add(str2);
            i = (i4 + 2 + i3 + 3) & (-4);
        }
        return arrayList;
    }

    public static ArrayList parseGainCsv(String str) {
        int i = 0;
        List listSplit$default = StringsKt.split$default(str, new char[]{','});
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.trim((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            Util$$ExternalSyntheticLambda2.m("Empty dl_gain curve");
            return null;
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2));
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            String str2 = (String) obj2;
            Integer intOrNull = StringsKt__StringsJVMKt.toIntOrNull(str2);
            if (intOrNull == null) {
                Util$$ExternalSyntheticLambda2.m("Non-integer dl_gain token: ".concat(str2));
                return null;
            }
            arrayList3.add(intOrNull);
        }
        return arrayList3;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:52:0x011e  */
    public static VivoZaloAudioFixResult parseVerifyOutput$default(String str, String str2, String str3, List list, ArrayList arrayList, int i) {
        long jLongValue;
        Long longOrNull;
        Long longOrNull2;
        Long lValueOf;
        String str4 = (i & 4) != 0 ? "" : str3;
        int i2 = i & 8;
        EmptyList emptyList = EmptyList.INSTANCE;
        List list2 = i2 != 0 ? emptyList : list;
        List list3 = (i & 16) != 0 ? emptyList : arrayList;
        str.getClass();
        list2.getClass();
        Set set = ArraysKt.toSet(new String[]{"===CMT_ZALO_WL_PARCEL===", "===CMT_ZALO_POM_PARCEL===", "===CMT_ZALO_COLLATERAL_PARCEL===", "===CMT_ZALO_DISK==="});
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = StringsKt.lineSequence(str).iterator();
        loop0: while (true) {
            String str5 = null;
            while (true) {
                LinesIterator linesIterator = (LinesIterator) it;
                if (!linesIterator.hasNext()) {
                    break loop0;
                }
                String str6 = (String) linesIterator.next();
                String string = StringsKt.trim(str6).toString();
                if (Intrinsics.areEqual(string, "===CMT_ZALO_END===")) {
                    break;
                }
                if (set.contains(string)) {
                    linkedHashMap.putIfAbsent(string, new StringBuilder());
                    str5 = string;
                } else if (str5 != null) {
                    StringBuilder sb = (StringBuilder) MapsKt__MapsKt.getValue(linkedHashMap, str5);
                    sb.append(str6);
                    sb.append('\n');
                }
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsKt.mapCapacity(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry.getKey(), StringsKt.trim(((StringBuilder) entry.getValue()).toString()).toString());
        }
        String str7 = (String) linkedHashMap2.get("===CMT_ZALO_WL_PARCEL===");
        List binderStringList$app = str7 != null ? parseBinderStringList$app(str7, false) : null;
        String str8 = (String) linkedHashMap2.get("===CMT_ZALO_POM_PARCEL===");
        if (str8 == null) {
            jLongValue = -1;
        } else {
            byte[] bArrDecodeParcelBytes$app = decodeParcelBytes$app(str8);
            if (bArrDecodeParcelBytes$app != null && bArrDecodeParcelBytes$app.length >= 12 && readInt32LE(0, bArrDecodeParcelBytes$app) == 0) {
                long int32LE = ((((long) readInt32LE(8, bArrDecodeParcelBytes$app)) & 4294967295L) << 32) | (((long) readInt32LE(4, bArrDecodeParcelBytes$app)) & 4294967295L);
                if (1 > int32LE || int32LE >= 3600001) {
                    lValueOf = null;
                } else {
                    lValueOf = Long.valueOf(int32LE);
                }
            } else {
                lValueOf = null;
            }
            if (lValueOf != null) {
                jLongValue = lValueOf.longValue();
            } else {
                jLongValue = -1;
            }
        }
        String str9 = (String) linkedHashMap2.get("===CMT_ZALO_COLLATERAL_PARCEL===");
        List binderStringList$app2 = str9 != null ? parseBinderStringList$app(str9, true) : null;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        String str10 = (String) linkedHashMap2.get("===CMT_ZALO_DISK===");
        if (str10 == null) {
            str10 = "";
        }
        Iterator it2 = StringsKt.lineSequence(str10).iterator();
        while (true) {
            LinesIterator linesIterator2 = (LinesIterator) it2;
            if (!linesIterator2.hasNext()) {
                break;
            }
            String str11 = (String) linesIterator2.next();
            int iIndexOf$default = StringsKt.indexOf$default(str11, '=', 0, 6);
            if (iIndexOf$default > 0) {
                linkedHashMap3.put(StringsKt.trim(str11.substring(0, iIndexOf$default)).toString(), StringsKt.trim(str11.substring(iIndexOf$default + 1)).toString());
            }
        }
        boolean zAreEqual = Intrinsics.areEqual(linkedHashMap3.get("voip_overlay"), "1");
        String str12 = (String) linkedHashMap3.get("wl_bytes");
        long jLongValue2 = (str12 == null || (longOrNull2 = StringsKt__StringsJVMKt.toLongOrNull(10, str12)) == null) ? -1L : longOrNull2.longValue();
        String str13 = (String) linkedHashMap3.get("fc_bytes");
        long jLongValue3 = (str13 == null || (longOrNull = StringsKt__StringsJVMKt.toLongOrNull(10, str13)) == null) ? -1L : longOrNull.longValue();
        boolean zAreEqual2 = Intrinsics.areEqual(linkedHashMap3.get("hal_reload"), "1");
        String str14 = (String) linkedHashMap3.get("mtk_voip_applicable");
        boolean z = str14 != null ? !str14.equals("0") : true;
        String str15 = (String) linkedHashMap3.get("local_prop_telecom_fix");
        Boolean boolValueOf = str15 != null ? Boolean.valueOf(str15.equals("1")) : null;
        List list4 = binderStringList$app2;
        return new VivoZaloAudioFixResult(str2, str4, list2, zAreEqual2, binderStringList$app != null ? Boolean.valueOf(binderStringList$app.contains("com.zing.zalo")) : null, binderStringList$app != null ? binderStringList$app.size() : -1, jLongValue, list4 != null ? list4.size() : -1, zAreEqual, jLongValue2, jLongValue3, list3, "", z, boolValueOf);
    }

    public static Document parseXml$app(String str) throws SAXException, IOException {
        String strTrimStart = StringsKt.trimStart(str, 65279, ' ', '\t', '\r', '\n');
        if (strTrimStart.length() <= 0) {
            Util$$ExternalSyntheticLambda2.m("Empty XML input");
            return null;
        }
        DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
        documentBuilderFactoryNewInstance.setNamespaceAware(false);
        documentBuilderFactoryNewInstance.setExpandEntityReferences(false);
        try {
            documentBuilderFactoryNewInstance.setFeature("http://javax.xml.XMLConstants/feature/secure-processing", true);
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
        try {
            documentBuilderFactoryNewInstance.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        } catch (Throwable th2) {
            ResultKt.createFailure(th2);
        }
        try {
            documentBuilderFactoryNewInstance.setFeature("http://xml.org/sax/features/external-general-entities", false);
        } catch (Throwable th3) {
            ResultKt.createFailure(th3);
        }
        try {
            documentBuilderFactoryNewInstance.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
        } catch (Throwable th4) {
            ResultKt.createFailure(th4);
        }
        Document document = documentBuilderFactoryNewInstance.newDocumentBuilder().parse(new InputSource(new StringReader(strTrimStart)));
        document.getClass();
        return document;
    }

    public static int readInt32LE(int i, byte[] bArr) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    public static Boolean resolveEffectiveOptimized(Boolean bool, VivoZaloAudioPersistedState vivoZaloAudioPersistedState, String str, boolean z) {
        if (bool != null) {
            return bool;
        }
        if (vivoZaloAudioPersistedState != null) {
            return Boolean.valueOf(vivoZaloAudioPersistedState.optimized);
        }
        if (str.equalsIgnoreCase("qcom") && z) {
            return Boolean.TRUE;
        }
        return null;
    }

    public static String resolveTierADeviceId(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        String string = StringsKt.trim(str).toString();
        Set set = TIER_A_DEVICE_IDS;
        if (!set.contains(string)) {
            string = null;
        }
        if (string != null) {
            return string;
        }
        String strVivoDeviceId = DeviceIdentityResolver.vivoDeviceId(str2, str3);
        if (strVivoDeviceId == null || !set.contains(strVivoDeviceId)) {
            return null;
        }
        return strVivoDeviceId;
    }

    public static String serializeXml$app(Document document) throws TransformerException {
        Transformer transformerNewTransformer = TransformerFactory.newInstance().newTransformer();
        transformerNewTransformer.setOutputProperty("omit-xml-declaration", "yes");
        transformerNewTransformer.setOutputProperty("encoding", "UTF-8");
        StringWriter stringWriter = new StringWriter();
        transformerNewTransformer.transform(new DOMSource(document), new StreamResult(stringWriter));
        String string = stringWriter.toString();
        string.getClass();
        String strReplace = StringsKt__StringsJVMKt.replace$default(string, "\r\n", "\n").replace('\r', '\n');
        strReplace.getClass();
        return ObjectListKt$$ExternalSyntheticOutline0.m("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n", StringsKt.trimEnd(StringsKt.trimStart(strReplace, '\n')).toString(), "\n");
    }

    public static void writePersistedState(File file, VivoZaloAudioPersistedState vivoZaloAudioPersistedState) throws JSONException {
        if (!file.exists()) {
            file.mkdirs();
        }
        SimUpgrade simUpgrade = JobStore.Companion;
        File file2 = new File(file, "vivo-zalo-audio-state.json");
        JSONObject jSONObjectPut = ErrorCode$EnumUnboxingLocalUtility.m(1, "schema").put("optimized", vivoZaloAudioPersistedState.optimized).put("mode", vivoZaloAudioPersistedState.mode).put("romVersion", vivoZaloAudioPersistedState.romVersion).put("updatedAtMs", vivoZaloAudioPersistedState.updatedAtMs);
        VivoZaloAudioFixResult vivoZaloAudioFixResult = vivoZaloAudioPersistedState.result;
        if (vivoZaloAudioFixResult != null) {
            jSONObjectPut.put("result", new JSONObject(vivoZaloAudioFixResult.toJson()));
        }
        String string = jSONObjectPut.toString();
        string.getClass();
        SimUpgrade.atomic(file2, string.concat("\n"));
    }
}
