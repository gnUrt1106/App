package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import com.xuannguyen.cmtoppo.BuildConfig;
import com.xuannguyen.cmtoppo.MainViewModel$$ExternalSyntheticLambda26;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.invoke.VarHandle;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.ReversedListReadOnly;
import kotlin.io.FilesKt;
import kotlin.text.Charsets;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.conscrypt.PSKKeyManager;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class ErrorReport {
    public static final List files = UnsignedKt.listOf((Object[]) new String[]{"app-log.jsonl", "import-error.txt", "download-error.txt", "status.json", "worker.log", "worker.failure", "root-live.log", "keep-identity.log", "keep-finish.log", "keep-finish.backup"});

    public static String bounded(int i, String str) {
        CharSequence charSequenceSubSequence;
        while (true) {
            String strQuote = JSONObject.quote(str);
            strQuote.getClass();
            byte[] bytes = strQuote.getBytes(Charsets.UTF_8);
            bytes.getClass();
            if (bytes.length <= i) {
                return str;
            }
            String strTakeLast = StringsKt.takeLast(str.length() / 2, str);
            int length = strTakeLast.length();
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    charSequenceSubSequence = "";
                    break;
                }
                if (!Character.isLowSurrogate(strTakeLast.charAt(i2))) {
                    charSequenceSubSequence = strTakeLast.subSequence(i2, strTakeLast.length());
                    break;
                }
                i2++;
            }
            str = ObjectListKt$$ExternalSyntheticOutline0.m("[Earlier log truncated]\n", charSequenceSubSequence.toString());
        }
    }

    /* JADX WARN: Code duplicated, block: B:298:0x076e  */
    public static JSONObject collect(File file, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, File file2) throws JSONException {
        Object objCreateFailure;
        byte b;
        String str10;
        String strTake;
        CharSequence charSequenceSubSequence;
        String str11;
        String str12;
        JSONObject jSONObjectPut;
        File file3;
        Object objCreateFailure2;
        Object objCreateFailure3;
        Object objCreateFailure4;
        boolean z;
        String string;
        Object objCreateFailure5;
        String strBounded;
        Object objCreateFailure6;
        String diagnostic;
        String diagnostic2;
        int iEnsureUnicodeCase = UnsignedKt.ensureUnicodeCase(32);
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        JSONObject jSONObject = new JSONObject();
        Iterator it = files.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str13 = (String) it.next();
            if (file2 != null && (diagnostic2 = readDiagnostic(new File(file2, str13), 48000)) != null) {
                jSONObject.put(str13, bounded(StringsKt__StringsJVMKt.startsWith(str13, "keep-", false) ? 4096 : 28000, redact$app(diagnostic2)));
            }
        }
        if (file2 != null && (diagnostic = readDiagnostic(new File(file2, "root-exhausted.log"), 48000)) != null) {
            String strRedact$app = redact$app(diagnostic);
            String strOptString = jSONObject.optString("root-live.log");
            strOptString.getClass();
            if (StringsKt.isBlank(strOptString)) {
                strOptString = "CMT_ROOT_EXHAUSTED_LOG\n".concat(strRedact$app);
            } else if (!strOptString.equals(strRedact$app)) {
                strOptString = bounded(14000, strOptString) + "\n\nCMT_ROOT_EXHAUSTED_LOG\n" + bounded(13000, strRedact$app);
            }
            jSONObject.put("root-live.log", bounded(28000, strOptString));
        }
        String str14 = "worker.log";
        if (file2 != null) {
            for (String str15 : HistoricalSessionPolicy.diagnosticReportFiles) {
                HistoricalSessionPolicy historicalSessionPolicy = HistoricalSessionPolicy.INSTANCE;
                str15.getClass();
                boolean zEquals = str15.equals("boot-diagnostic.json");
                int i = zEquals ? 12000 : 6000;
                String diagnostic3 = readDiagnostic(new File(file2, str15), i);
                if (diagnostic3 != null) {
                    String strOptString2 = jSONObject.optString("worker.log");
                    strOptString2.getClass();
                    String strBounded2 = bounded(zEquals ? 14000 : 18000, strOptString2);
                    String str16 = zEquals ? "CMT_BOOT_DIAGNOSTIC_SUMMARY" : "CMT_SPACE_PRESERVATION_SUMMARY";
                    jSONObject.put("worker.log", strBounded2 + "\n" + str16 + " " + str15 + "\n" + bounded(i, redact$app(diagnostic3)));
                }
            }
        }
        if (file2 != null) {
            File file4 = new File(file2, "session-receipt.failure");
            if (file4.isFile() && !Files.isSymbolicLink(file4.toPath()) && file4.length() <= 4096) {
                try {
                    objCreateFailure6 = FilesKt.readText(file4, Charsets.UTF_8);
                } catch (Throwable th) {
                    objCreateFailure6 = ResultKt.createFailure(th);
                }
                if (objCreateFailure6 instanceof Result.Failure) {
                    objCreateFailure6 = null;
                }
                String str17 = (String) objCreateFailure6;
                if (str17 != null) {
                    jSONObject.put("worker.failure", bounded(28000, jSONObject.optString("worker.failure") + "\nSESSION_RECEIPT_DIAGNOSTIC " + redact$app(str17)));
                }
            }
        }
        if (file2 != null) {
            List<String> listListOf = UnsignedKt.listOf((Object[]) new String[]{"art.prepare.requested", "art.prepare.ok", "art-version.log", "art-prepare.log", "art-cancel.log", "art-compat.log", "art-configure.log", "art-reset-config.log", "art-reset-aborted.log"});
            ArrayList arrayListPlus = CollectionsKt.plus(listListOf, "art-stats.pb");
            if (!arrayListPlus.isEmpty()) {
                int size = arrayListPlus.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayListPlus.get(i2);
                    i2++;
                    if (ErrorCode$EnumUnboxingLocalUtility.m725m(file2, (String) obj)) {
                        StringBuilder sb = new StringBuilder();
                        for (String str18 : listListOf) {
                            String diagnostic4 = readDiagnostic(new File(file2, str18), 6000);
                            sb.append(str18);
                            sb.append(": ");
                            if (diagnostic4 == null || (strBounded = bounded(1800, redact$app(diagnostic4))) == null) {
                                strBounded = "absent or excluded";
                            }
                            sb.append(strBounded);
                            sb.append('\n');
                        }
                        File file5 = new File(file2, "art-stats.pb");
                        if (file5.isFile() && !Files.isSymbolicLink(file5.toPath())) {
                            try {
                                FileInputStream fileInputStream = new FileInputStream(file5);
                                try {
                                    objCreateFailure5 = fileInputStream.readNBytes(4097);
                                    fileInputStream.close();
                                } catch (Throwable th2) {
                                    try {
                                        throw th2;
                                    } catch (Throwable th3) {
                                        ResultKt.closeFinally(fileInputStream, th2);
                                        throw th3;
                                    }
                                }
                            } catch (Throwable th4) {
                                objCreateFailure5 = ResultKt.createFailure(th4);
                            }
                            if (objCreateFailure5 instanceof Result.Failure) {
                                objCreateFailure5 = null;
                            }
                            byte[] bArr = (byte[]) objCreateFailure5;
                            if (bArr == null || bArr.length > 4096) {
                                sb.append("art-stats.pb: unavailable or exceeds 4096 bytes\n");
                            } else {
                                sb.append("art-stats.pb base64=");
                                sb.append(Base64.getEncoder().encodeToString(bArr));
                                sb.append('\n');
                            }
                        }
                        String string2 = sb.toString();
                        String strOptString3 = jSONObject.optString("worker.failure");
                        strOptString3.getClass();
                        jSONObject.put("worker.failure", bounded(4096, strOptString3) + "\nART_PREPARATION_DIAGNOSTIC\n" + bounded(21000, redact$app(string2)));
                        break;
                    }
                }
            }
        }
        if (StringsKt.isBlank(str9)) {
            str10 = "";
            b = 2;
        } else {
            try {
                objCreateFailure = new JSONObject(str9);
            } catch (Throwable th5) {
                objCreateFailure = ResultKt.createFailure(th5);
            }
            b = 2;
            if (objCreateFailure instanceof Result.Failure) {
                objCreateFailure = null;
            }
            JSONObject jSONObject2 = (JSONObject) objCreateFailure;
            RegexOption regexOption = RegexOption.IGNORE_CASE;
            Pattern patternCompile = Pattern.compile("CMT_BOOT_DIAGNOSTIC_BEGIN.*?CMT_BOOT_DIAGNOSTIC_END", iEnsureUnicodeCase);
            patternCompile.getClass();
            String strOptString4 = jSONObject2 != null ? jSONObject2.optString("shellDiagnostics") : null;
            str10 = "";
            String str19 = strOptString4 != null ? strOptString4 : "";
            Matcher matcher = patternCompile.matcher(str19);
            matcher.getClass();
            MatcherMatchResult matcherMatchResultFindNext = ResultKt.findNext(matcher, 0, str19);
            String value = matcherMatchResultFindNext != null ? matcherMatchResultFindNext.getValue() : null;
            if (value != null && !StringsKt.isBlank(value)) {
                String strOptString5 = jSONObject.optString("worker.failure");
                strOptString5.getClass();
                jSONObject.put("worker.failure", bounded(23000, strOptString5) + "\n" + bounded(4000, redact$app(value)));
            }
            Pattern patternCompile2 = Pattern.compile("CMT_KERNEL_DIAGNOSTIC_BEGIN.*?CMT_KERNEL_DIAGNOSTIC_END", iEnsureUnicodeCase);
            patternCompile2.getClass();
            String strOptString6 = jSONObject2 != null ? jSONObject2.optString("shellDiagnostics") : null;
            if (strOptString6 == null) {
                strOptString6 = str10;
            }
            Matcher matcher2 = patternCompile2.matcher(strOptString6);
            matcher2.getClass();
            MatcherMatchResult matcherMatchResultFindNext2 = ResultKt.findNext(matcher2, 0, strOptString6);
            String value2 = matcherMatchResultFindNext2 != null ? matcherMatchResultFindNext2.getValue() : null;
            if (value2 != null && !StringsKt.isBlank(value2)) {
                String strOptString7 = jSONObject.optString("worker.failure");
                strOptString7.getClass();
                jSONObject.put("worker.failure", bounded(12000, strOptString7) + "\n" + bounded(12000, redact$app(value2)));
            }
            Pattern patternCompile3 = Pattern.compile("CMT_FACTORY_DIAGNOSTIC [^\n]*");
            patternCompile3.getClass();
            String strOptString8 = jSONObject2 != null ? jSONObject2.optString("shellDiagnostics") : null;
            if (strOptString8 == null) {
                strOptString8 = str10;
            }
            Matcher matcher3 = patternCompile3.matcher(strOptString8);
            matcher3.getClass();
            MatcherMatchResult matcherMatchResultFindNext3 = ResultKt.findNext(matcher3, 0, strOptString8);
            String value3 = matcherMatchResultFindNext3 != null ? matcherMatchResultFindNext3.getValue() : null;
            if (value3 != null && !StringsKt.isBlank(value3)) {
                String strOptString9 = jSONObject.optString("worker.failure");
                strOptString9.getClass();
                jSONObject.put("worker.failure", bounded(26000, strOptString9) + "\n" + bounded(1024, redact$app(value3)));
            }
            Pattern patternCompile4 = Pattern.compile("CMT_DIAGNOSTIC libraries\\n(.*?)(?=CMT_DIAGNOSTIC |$)", iEnsureUnicodeCase);
            patternCompile4.getClass();
            String strOptString10 = jSONObject2 != null ? jSONObject2.optString("shellDiagnostics") : null;
            if (strOptString10 == null) {
                strOptString10 = str10;
            }
            Matcher matcher4 = patternCompile4.matcher(strOptString10);
            matcher4.getClass();
            MatcherMatchResult matcherMatchResultFindNext4 = ResultKt.findNext(matcher4, 0, strOptString10);
            String str20 = matcherMatchResultFindNext4 != null ? (String) ((ReversedListReadOnly) matcherMatchResultFindNext4.getGroupValues()).get(1) : null;
            if (str20 != null && !StringsKt.isBlank(str20)) {
                String strOptString11 = jSONObject.optString("worker.log");
                strOptString11.getClass();
                jSONObject.put("worker.log", bounded(14000, strOptString11) + "\nRUNTIME_LIBRARIES_DIAGNOSTIC\n" + bounded(12000, redact$app(str20)));
            }
            if (str.equals("v2_x10pm_glo106_glo201_keep") && file != null) {
                Pattern patternCompile5 = Pattern.compile("CMT_X10PM_LAYOUT_BEGIN.*?CMT_X10PM_LAYOUT_END|CMT_X10PM_LAYOUT_UNOBSERVED[^\r\n]*", iEnsureUnicodeCase);
                patternCompile5.getClass();
                String strOptString12 = jSONObject2 != null ? jSONObject2.optString("shellDiagnostics") : null;
                if (strOptString12 == null) {
                    strOptString12 = str10;
                }
                Matcher matcher5 = patternCompile5.matcher(strOptString12);
                matcher5.getClass();
                MatcherMatchResult matcherMatchResultFindNext5 = ResultKt.findNext(matcher5, 0, strOptString12);
                String value4 = matcherMatchResultFindNext5 != null ? matcherMatchResultFindNext5.getValue() : null;
                if (value4 != null) {
                    byte[] bytes = value4.getBytes(Charsets.UTF_8);
                    bytes.getClass();
                    if (bytes.length <= 26000) {
                        String strOptString13 = jSONObject.optString("worker.log");
                        strOptString13.getClass();
                        jSONObject.put("worker.log", bounded(1500, strOptString13) + "\n" + redact$app(value4));
                    }
                }
            }
            Pattern patternCompile6 = Pattern.compile("CMT_DIAGNOSTIC engine\\n(.*?)(?=CMT_DIAGNOSTIC |$)", iEnsureUnicodeCase);
            patternCompile6.getClass();
            String strOptString14 = jSONObject2 != null ? jSONObject2.optString("shellDiagnostics") : null;
            if (strOptString14 == null) {
                strOptString14 = str10;
            }
            Matcher matcher6 = patternCompile6.matcher(strOptString14);
            matcher6.getClass();
            MatcherMatchResult matcherMatchResultFindNext6 = ResultKt.findNext(matcher6, 0, strOptString14);
            String str21 = matcherMatchResultFindNext6 != null ? (String) ((ReversedListReadOnly) matcherMatchResultFindNext6.getGroupValues()).get(1) : null;
            if (str21 != null && !StringsKt.isBlank(str21)) {
                jSONObject.put("worker.log", jSONObject.optString("worker.log") + "\nCMT_DIAGNOSTIC engine\n" + bounded(16000, redact$app(str21)));
            }
            if (jSONObject2 != null && jSONObject2.has("shellDiagnostics")) {
                String strOptString15 = jSONObject2.optString("shellDiagnostics");
                strOptString15.getClass();
                jSONObject2.put("shellDiagnostics", StringsKt.takeLast(4096, strOptString15));
            }
            JSONObject jSONObject3 = new JSONObject();
            if (jSONObject2 == null || (strTake = jSONObject2.toString()) == null) {
                strTake = StringsKt.take(2048, str9);
            }
            JSONObject jSONObjectPut2 = jSONObject3.put("message", redact$app(strTake)).put("advanced", true);
            for (boolean z2 = true; jSONObject2 != null && jSONObject2.has("shellDiagnostics") == z2; z2 = true) {
                String strOptString16 = jSONObject2.optString("shellDiagnostics");
                strOptString16.getClass();
                if (strOptString16.length() <= 0) {
                    break;
                }
                String strQuote = JSONObject.quote(jSONObjectPut2.toString());
                strQuote.getClass();
                byte[] bytes2 = strQuote.getBytes(Charsets.UTF_8);
                bytes2.getClass();
                if (bytes2.length <= 28000) {
                    break;
                }
                String strOptString17 = jSONObject2.optString("shellDiagnostics");
                strOptString17.getClass();
                String strTakeLast = StringsKt.takeLast(strOptString17.length() / 2, strOptString17);
                int length = strTakeLast.length();
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        charSequenceSubSequence = str10;
                        break;
                    }
                    if (!Character.isLowSurrogate(strTakeLast.charAt(i3))) {
                        charSequenceSubSequence = strTakeLast.subSequence(i3, strTakeLast.length());
                        break;
                    }
                    i3++;
                }
                jSONObject2.put("shellDiagnostics", charSequenceSubSequence.toString());
                String string3 = jSONObject2.toString();
                string3.getClass();
                jSONObjectPut2.put("message", redact$app(string3));
            }
            jSONObject.put("app-log.jsonl", bounded(28000, jSONObject.optString("app-log.jsonl") + "\n" + jSONObjectPut2 + "\n"));
        }
        List listListOf2 = UnsignedKt.listOf((Object[]) new String[]{"PKH110", "PKH120", "CPH2671"});
        if (listListOf2.isEmpty()) {
            str11 = "worker.log";
            break;
        }
        Iterator it2 = listListOf2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                str11 = "worker.log";
                break;
            }
            if (StringsKt__StringsJVMKt.startsWith(str2, "OPPO/" + ((String) it2.next()) + "/", false)) {
                JSONObject jSONObject4 = new JSONObject();
                for (String str22 : UnsignedKt.listOf((Object[]) new String[]{"/system/lib64/libsnapshot.so", "/system/lib64/libc++.so", "/system/lib64/libbootloader_message.so", "/system/lib64/liblp.so", "/system/lib64/libfs_mgr_binder.so", "/system/lib64/libprotobuf-cpp-full.so", "/vendor/lib64/libboot_control_qti.so", "/vendor/bin/hw/android.hardware.boot-service.qti"})) {
                    File file6 = new File(str22);
                    try {
                        str12 = str14;
                        try {
                            jSONObjectPut = new JSONObject().put("bytes", file6.length()).put("sha256", RomProfileKt.sha256(new FileInputStream(file6)));
                            jSONObjectPut.getClass();
                        } catch (IOException e) {
                            e = e;
                            jSONObjectPut = new JSONObject().put("unavailable", e.getClass().getSimpleName());
                            jSONObjectPut.getClass();
                        }
                    } catch (IOException e2) {
                        e = e2;
                        str12 = str14;
                    }
                    jSONObject4.put(str22, jSONObjectPut);
                    str14 = str12;
                }
                str11 = str14;
                JSONObject jSONObjectPut3 = new JSONObject().put("message", new JSONObject().put("runtimeLibraries", jSONObject4).toString()).put("advanced", true);
                jSONObject.put("app-log.jsonl", bounded(28000, jSONObject.optString("app-log.jsonl") + "\n" + jSONObjectPut3 + "\n"));
                break;
            }
        }
        if (file2 != null) {
            if (StringsKt__StringsJVMKt.startsWith(str, "v2_vivo_", false)) {
                file3 = file2;
            } else {
                file3 = file2;
                if (!ErrorCode$EnumUnboxingLocalUtility.m725m(file3, "vivo.ue.ksuccess") && !ErrorCode$EnumUnboxingLocalUtility.m725m(file3, "vivo.postfix.failed") && !ErrorCode$EnumUnboxingLocalUtility.m725m(file3, "vivo.postfix.ok") && !ErrorCode$EnumUnboxingLocalUtility.m725m(file3, "vivo.sm31.ok") && !ErrorCode$EnumUnboxingLocalUtility.m725m(file3, "vivo.sm31.failed") && !ErrorCode$EnumUnboxingLocalUtility.m725m(file3, "vivo.trust.failed") && !ErrorCode$EnumUnboxingLocalUtility.m725m(file3, "vivo-backup-meta.json")) {
                    try {
                        File file7 = new File(file3, "engine.step");
                        if (!file7.isFile() || file7.length() > 128) {
                            file7 = null;
                        }
                        if (file7 == null || (string = StringsKt.trim(FilesKt.readText(file7, Charsets.UTF_8)).toString()) == null) {
                            z = false;
                        } else {
                            z = true;
                            if (!StringsKt__StringsJVMKt.startsWith(string, "vivo_", false)) {
                                z = false;
                            }
                        }
                        objCreateFailure4 = Boolean.valueOf(z);
                    } catch (Throwable th6) {
                        objCreateFailure4 = ResultKt.createFailure(th6);
                    }
                    Object obj2 = Boolean.FALSE;
                    if (objCreateFailure4 instanceof Result.Failure) {
                        objCreateFailure4 = obj2;
                    }
                    if (!((Boolean) objCreateFailure4).booleanValue()) {
                        Regex regex = SessionLedger.HEX64;
                        if (SessionLedger.isOemEngineOwned$default(SessionLedger.scanDiskFacts(file3))) {
                            LinkedHashSet linkedHashSet = SupportBundle.engineFiles;
                            ArrayList arrayList = new ArrayList();
                            for (Object obj3 : linkedHashSet) {
                                String str23 = (String) obj3;
                                if ((!StringsKt__StringsJVMKt.startsWith(str23, "engine.cancel", false) && !str23.equals("operation.engine_cancel") && !SupportBundle.optionalCompletionFiles.contains(str23)) || ErrorCode$EnumUnboxingLocalUtility.m725m(file3, str23)) {
                                    arrayList.add(obj3);
                                }
                            }
                            MainViewModel$$ExternalSyntheticLambda26 mainViewModel$$ExternalSyntheticLambda26 = new MainViewModel$$ExternalSyntheticLambda26((byte) 3);
                            mainViewModel$$ExternalSyntheticLambda26.f$0 = file3;
                            VarHandle.storeStoreFence();
                            String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, "\n", null, null, mainViewModel$$ExternalSyntheticLambda26, 30);
                            String strOptString18 = jSONObject.optString(str11);
                            strOptString18.getClass();
                            jSONObject.put(str11, bounded(28000, strOptString18) + "\nCMT_ENGINE_SESSION_EVIDENCE\n" + bounded(28000, strJoinToString$default));
                        }
                    }
                }
            }
            List listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"engine.update.log", "engine.step", "vivo.ue.ksuccess", "vivo.postfix.ok", "vivo.postfix.failed", "vivo.sm31.ok", "vivo.sm31.failed", "vivo.trust.failed"});
            if (!listListOf3.isEmpty()) {
                Iterator it3 = listListOf3.iterator();
                while (it3.hasNext()) {
                    if (new File(file3, (String) it3.next()).isFile()) {
                        try {
                            Set set = SupportBundle.optionalCompletionFiles;
                            objCreateFailure2 = SupportBundle.engineEvidence(new File(file3, "engine.step"));
                        } catch (Throwable th7) {
                            objCreateFailure2 = ResultKt.createFailure(th7);
                        }
                        if (objCreateFailure2 instanceof Result.Failure) {
                            objCreateFailure2 = null;
                        }
                        String str24 = (String) objCreateFailure2;
                        try {
                            Set set2 = SupportBundle.optionalCompletionFiles;
                            objCreateFailure3 = SupportBundle.engineEvidence(new File(file3, "engine.update.log"));
                        } catch (Throwable th8) {
                            objCreateFailure3 = ResultKt.createFailure(th8);
                        }
                        if (objCreateFailure3 instanceof Result.Failure) {
                            objCreateFailure3 = null;
                        }
                        String str25 = (String) objCreateFailure3;
                        List listListOf4 = UnsignedKt.listOf((Object[]) new String[]{"vivo.ue.ksuccess", "vivo.postfix.ok", "vivo.postfix.failed", "vivo.sm31.ok", "vivo.sm31.failed", "vivo.trust.failed"});
                        MainViewModel$$ExternalSyntheticLambda26 mainViewModel$$ExternalSyntheticLambda27 = new MainViewModel$$ExternalSyntheticLambda26(b);
                        mainViewModel$$ExternalSyntheticLambda27.f$0 = file3;
                        VarHandle.storeStoreFence();
                        StringBuilder sb2 = new StringBuilder(CollectionsKt.joinToString$default(listListOf4, " ", null, null, mainViewModel$$ExternalSyntheticLambda27, 30));
                        sb2.append('\n');
                        if (str24 != null && !StringsKt.isBlank(str24)) {
                            sb2.append("engine.step:\n");
                            sb2.append(bounded(512, str24));
                            sb2.append('\n');
                        }
                        if (str25 != null && !StringsKt.isBlank(str25)) {
                            sb2.append("engine.update.log:\n");
                            sb2.append(bounded(12000, str25));
                        }
                        String string4 = sb2.toString();
                        String strOptString19 = jSONObject.optString(str11);
                        strOptString19.getClass();
                        jSONObject.put(str11, bounded(28000, strOptString19) + "\nCMT_VIVO_ENGINE_EVIDENCE\n" + bounded(28000, string4));
                        break;
                    }
                }
            }
        } else {
            file3 = file2;
        }
        JSONObject jSONObjectPut4 = new JSONObject().put("appVersion", BuildConfig.VERSION_NAME).put("profile", str).put("fingerprint", StringsKt.take(512, str2)).put("kernel", StringsKt.take(PSKKeyManager.MAX_KEY_LENGTH_BYTES, str3));
        String name = file != null ? file.getName() : null;
        JSONObject jSONObjectPut5 = jSONObjectPut4.put("sessionId", name == null ? str10 : name).put("error", StringsKt.take(2048, redact$app(str4))).put("files", jSONObject).put("model", StringsKt.take(160, redact$app(str5))).put("romVersion", StringsKt.take(160, redact$app(str6))).put("projectId", StringsKt.take(80, redact$app(str7))).put("workflowStep", StringsKt.take(80, redact$app(str8)));
        Set set3 = SupportBundle.optionalCompletionFiles;
        jSONObjectPut5.getClass();
        SupportBundle.complete(file3, jSONObjectPut5);
        return jSONObjectPut5;
    }

    public static String readDiagnostic(File file, int i) {
        if (!file.isFile() || Files.isSymbolicLink(file.toPath())) {
            return null;
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            try {
                long length = randomAccessFile.length();
                long j = i;
                long j2 = length - j;
                if (j2 < 0) {
                    j2 = 0;
                }
                randomAccessFile.seek(j2);
                byte[] bArr = new byte[(int) Math.min(length, j)];
                randomAccessFile.readFully(bArr);
                String strConcat = (length > j ? "[Earlier log truncated]\n" : "").concat(new String(bArr, Charsets.UTF_8));
                randomAccessFile.close();
                return strConcat;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    ResultKt.closeFinally(randomAccessFile, th);
                    throw th2;
                }
            }
        } catch (IOException unused) {
            return "[Không đọc được file log này]";
        }
    }

    public static String redact$app(String str) {
        str.getClass();
        Pattern patternCompile = Pattern.compile("\\b(?:[a-fA-F0-9]{8}[- ]){5}[a-fA-F0-9]{8}\\b");
        patternCompile.getClass();
        String strReplaceAll = patternCompile.matcher(str).replaceAll("[REDACTED_KEY]");
        strReplaceAll.getClass();
        Pattern patternCompile2 = Pattern.compile("\\b[a-fA-F0-9]{48}\\b");
        patternCompile2.getClass();
        String strReplaceAll2 = patternCompile2.matcher(strReplaceAll).replaceAll("[REDACTED_SECRET]");
        strReplaceAll2.getClass();
        RegexOption regexOption = RegexOption.IGNORE_CASE;
        Pattern patternCompile3 = Pattern.compile("((?:authorization|token|password|recoverySecret|secret|aesKey(?:Hex)?|cipherKey|apiKey|privateKey|cookie|licenseWire|licenseSig|phoneToken|grantToken|key|serial(?:no)?|imei|imsi|iccid)[\"']?\\s*[=:]\\s*[\"']?)[^\\s\"',}]+", UnsignedKt.ensureUnicodeCase(2));
        patternCompile3.getClass();
        String strReplaceAll3 = patternCompile3.matcher(strReplaceAll2).replaceAll("$1[REDACTED]");
        strReplaceAll3.getClass();
        Pattern patternCompile4 = Pattern.compile("((?:aes|cipher|private|secret|token)[_a-z0-9-]*[\"']?\\s*[=:]\\s*[\"']?)[a-fA-F0-9]{64}\\b", UnsignedKt.ensureUnicodeCase(2));
        patternCompile4.getClass();
        String strReplaceAll4 = patternCompile4.matcher(strReplaceAll3).replaceAll("$1[REDACTED_HEX64]");
        strReplaceAll4.getClass();
        return strReplaceAll4;
    }
}
