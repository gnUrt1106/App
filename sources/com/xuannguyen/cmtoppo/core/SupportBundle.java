package com.xuannguyen.cmtoppo.core;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.FilteringSequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public abstract class SupportBundle {
    public static final List criticalFiles;
    public static final LinkedHashSet engineFiles;
    public static final Set engineInputs;
    public static final Set optionalCompletionFiles;
    public static final List vivoDiagnosticFiles;

    static {
        Set set = ArraysKt.toSet(new String[]{"keep-display-preboot.json", "ota-restore.json", "root-cleanup.json"});
        optionalCompletionFiles = set;
        engineFiles = SetsKt.plus(ArraysKt.toSet(new String[]{"engine.session", "engine.step", "engine.reconcile", "engine.snapshot.before_switch", "engine.verify.log", "engine.update.log", "engine.trust.failed", "engine.cancel.intent", "engine.cancel.boot", "engine.cancel.sent", "engine.cancel.idle", "engine.cancel.reset.requested", "engine.cancel.reset.sent", "engine.cancelled", "operation.engine_cancel"}), set);
        engineInputs = ArraysKt.toSet(new String[]{"payload.bin", "payload-metadata.bin", "payload_properties.txt", "otacerts.zip", "contract.json", "plan.json", "engine.approval"});
        criticalFiles = UnsignedKt.listOf((Object[]) new String[]{"install.commit.json", "operation.install", "operation.verify", "operation.art", "operation.finalize", "operation.activate", "worker.first-failure", "worker-observation.json", "execution.jsonl", "executor.state", "keep-power.json", "recovery.armed.json", "recovery-status.json", "recovery.binding", "recovery.armed.sha", "art-inspect.json", "art-source.json", "art-target-boot.json", "art-postboot.json", "art-run.json", "art-cleanup.json", "art-prepare.log.result.json", "postboot.json", "keep-prepare.log", "operation.postboot_display", "postboot-display.before", "postboot-display.ok", "keep-display.json", "keep-display.intent", "keep-display.ok", "keep-display-preboot.log", "keep-display-preboot.intent", "keep-display-preboot.ok", "users.before.json", "users.prepared.json", "users.after.json", "ota.prepare.requested", "ota.prepare.ok", "ota.before.json", "ota.after.json", "art-service-before.txt", "art-admission-code.sha"});
        vivoDiagnosticFiles = UnsignedKt.listOf((Object[]) new String[]{"vivo.postfix.ok", "vivo.postfix.failed", "vivo.sm31.ok", "vivo.sm31.failed", "vivo.sm31.finalized.json", "vivo-backup-meta.json"});
    }

    /* JADX WARN: Code duplicated, block: B:145:0x0311  */
    /* JADX WARN: Code duplicated, block: B:147:0x0335  */
    /* JADX WARN: Code duplicated, block: B:148:0x0338  */
    /* JADX WARN: Code duplicated, block: B:151:0x0343  */
    /* JADX WARN: Code duplicated, block: B:154:0x036f  */
    /* JADX WARN: Code duplicated, block: B:159:0x037d  */
    /* JADX WARN: Code duplicated, block: B:161:0x0389  */
    /* JADX WARN: Code duplicated, block: B:163:0x0399  */
    /* JADX WARN: Code duplicated, block: B:166:0x03ac A[LOOP:4: B:162:0x0397->B:166:0x03ac, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:218:0x03d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:0x03d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:0x03ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:223:0x03af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:0x03a3 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v29, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14, types: [int] */
    /* JADX WARN: Type inference failed for: r8v31 */
    public static void complete(File file, JSONObject jSONObject) {
        Charset charset;
        byte[] bytes;
        FilteringSequence.AnonymousClass1 anonymousClass1;
        Object next;
        int length;
        Object next2;
        int length2;
        String str;
        String string;
        ?? TakeLast;
        int length3;
        ?? r8;
        Object objSubSequence;
        ArrayList arrayList;
        Iterator it;
        String str2;
        Throwable th;
        Iterator it2;
        int i;
        Object objCreateFailure;
        JSONObject jSONObject2 = jSONObject.getJSONObject("files");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it3 = criticalFiles.iterator();
        while (true) {
            String str3 = "r";
            String str4 = "tail";
            String str5 = "present";
            if (it3.hasNext()) {
                String str6 = (String) it3.next();
                File file2 = file != null ? new File(file, str6) : null;
                String strKind = kind(file2);
                linkedHashMap.put(str6, strKind);
                if (strKind.equals("present")) {
                    try {
                        if (Intrinsics.areEqual(str6, "execution.jsonl")) {
                            i = 48000;
                            it2 = it3;
                        } else {
                            it2 = it3;
                            i = ArraysKt.toSet(new String[]{"art-inspect.json", "art-source.json", "art-target-boot.json", "art-postboot.json"}).contains(str6) ? 65536 : 12000;
                        }
                        try {
                            file2.getClass();
                            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "r");
                            try {
                                long length4 = randomAccessFile.length();
                                if (!ArraysKt.toSet(new String[]{"users.before.json", "users.prepared.json"}).contains(str6)) {
                                    long j = i;
                                    long j2 = length4 - j;
                                    randomAccessFile.seek(j2 < 0 ? 0L : j2);
                                    byte[] bArr = new byte[(int) Math.min(length4, j)];
                                    randomAccessFile.readFully(bArr);
                                    String str7 = new String(bArr, Charsets.UTF_8);
                                    List list = ErrorReport.files;
                                    String strRedact$app = ErrorReport.redact$app(str7);
                                    jSONObject2.put(str6, strRedact$app);
                                    if (length4 <= j) {
                                        str4 = !strRedact$app.equals(str7) ? "redacted" : "full";
                                    }
                                    linkedHashMap.put(str6, str4);
                                } else if (length4 > 2097152) {
                                    linkedHashMap.put(str6, "excluded");
                                } else {
                                    byte[] bArr2 = new byte[(int) length4];
                                    randomAccessFile.readFully(bArr2);
                                    String str8 = new String(bArr2, Charsets.UTF_8);
                                    try {
                                        JSONObject jSONObject3 = new JSONObject(str8);
                                        JSONArray jSONArray = jSONObject3.getJSONObject("snapshot").getJSONArray("users");
                                        int i2 = 0;
                                        boolean z = false;
                                        for (int length5 = jSONArray.length(); i2 < length5; length5 = length5) {
                                            JSONObject jSONObject4 = jSONArray.getJSONObject(i2);
                                            JSONArray jSONArrayOptJSONArray = jSONObject4.optJSONArray("protectedPackageIdentities");
                                            if (jSONArrayOptJSONArray != null) {
                                                JSONObject jSONObjectPut = jSONObject4.put("protectedPackageIdentityCount", jSONArrayOptJSONArray.length());
                                                String string2 = jSONArrayOptJSONArray.toString();
                                                string2.getClass();
                                                byte[] bytes2 = string2.getBytes(Charsets.UTF_8);
                                                bytes2.getClass();
                                                jSONObjectPut.put("protectedPackageIdentitiesSha256", RomProfileKt.sha256(bytes2));
                                                jSONObject4.remove("protectedPackageIdentities");
                                                z = true;
                                            }
                                            i2++;
                                            jSONObject3 = jSONObject3;
                                            jSONArray = jSONArray;
                                        }
                                        objCreateFailure = z ? jSONObject3.toString() : str8;
                                    } catch (Throwable th2) {
                                        objCreateFailure = ResultKt.createFailure(th2);
                                    }
                                    if (Result.m691exceptionOrNullimpl(objCreateFailure) != null) {
                                        objCreateFailure = "[User inventory omitted: unreadable structure]";
                                    }
                                    objCreateFailure.getClass();
                                    List list2 = ErrorReport.files;
                                    String strRedact$app2 = ErrorReport.redact$app((String) objCreateFailure);
                                    jSONObject2.put(str6, strRedact$app2);
                                    linkedHashMap.put(str6, strRedact$app2.equals(str8) ? "full" : "redacted");
                                }
                                randomAccessFile.close();
                            } catch (Throwable th3) {
                                try {
                                    throw th3;
                                } catch (Throwable th4) {
                                    ResultKt.closeFinally(randomAccessFile, th3);
                                    throw th4;
                                }
                            }
                        } catch (IOException unused) {
                            linkedHashMap.put(str6, "unreadable");
                        }
                    } catch (IOException unused2) {
                        it2 = it3;
                    }
                    it3 = it2;
                }
            } else {
                ArrayList arrayList2 = new ArrayList();
                Iterator it4 = vivoDiagnosticFiles.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        String str9 = (String) it4.next();
                        File file3 = file != null ? new File(file, str9) : null;
                        if (kind(file3).equals(str5)) {
                            arrayList2.add(str9);
                            try {
                                file3.getClass();
                                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file3, "r");
                                try {
                                    long length6 = randomAccessFile2.length();
                                    arrayList = arrayList2;
                                    long j3 = length6 - 12000;
                                    try {
                                        randomAccessFile2.seek(j3 < 0 ? 0L : j3);
                                        it = it4;
                                        str2 = str5;
                                        try {
                                            byte[] bArr3 = new byte[(int) Math.min(length6, 12000L)];
                                            randomAccessFile2.readFully(bArr3);
                                            String str10 = new String(bArr3, Charsets.UTF_8);
                                            List list3 = ErrorReport.files;
                                            String strRedact$app3 = ErrorReport.redact$app(str10);
                                            jSONObject2.put(str9, strRedact$app3);
                                            linkedHashMap.put(str9, length6 > 12000 ? "tail" : !strRedact$app3.equals(str10) ? "redacted" : "full");
                                            try {
                                                randomAccessFile2.close();
                                            } catch (IOException unused3) {
                                                linkedHashMap.put(str9, "unreadable");
                                            }
                                            arrayList2 = arrayList;
                                            str5 = str2;
                                            it4 = it;
                                        } catch (Throwable th5) {
                                            th = th5;
                                            th = th;
                                            try {
                                                throw th;
                                            } catch (Throwable th6) {
                                                ResultKt.closeFinally(randomAccessFile2, th);
                                                throw th6;
                                            }
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                        it = it4;
                                        str2 = str5;
                                        th = th;
                                        throw th;
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                    arrayList = arrayList2;
                                }
                            } catch (IOException unused4) {
                                arrayList = arrayList2;
                                it = it4;
                                str2 = str5;
                            }
                        }
                    } else {
                        ArrayList arrayList3 = arrayList2;
                        String str11 = str5;
                        File file4 = file != null ? new File(file, "art-stats.pb") : null;
                        JSONObject jSONObjectPut2 = new JSONObject().put("status", kind(file4));
                        if (Intrinsics.areEqual(jSONObjectPut2.optString("status"), str11)) {
                            try {
                                file4.getClass();
                                FileInputStream fileInputStream = new FileInputStream(file4);
                                try {
                                    try {
                                        byte[] nBytes = fileInputStream.readNBytes(65537);
                                        fileInputStream.close();
                                        if (nBytes.length > 65536) {
                                            jSONObjectPut2.put("status", "oversized").put("bytes", file4.length());
                                            str3 = null;
                                        } else if (nBytes.length == 0) {
                                            str3 = null;
                                            jSONObjectPut2.put("status", "empty").put("bytes", 0);
                                        } else {
                                            str3 = null;
                                            jSONObjectPut2.put("status", "included").put("bytes", nBytes.length).put("sha256", RomProfileKt.sha256(nBytes)).put("encoding", "base64").put("data", Base64.getEncoder().encodeToString(nBytes));
                                        }
                                    } catch (IOException unused5) {
                                        jSONObjectPut2.put("status", "unreadable");
                                        jSONObject.put("reportSchema", 2).put("artStats", jSONObjectPut2);
                                        complete$manifest(arrayList3, file, jSONObject2, linkedHashMap, jSONObject);
                                        while (true) {
                                            String string3 = jSONObject.toString();
                                            string3.getClass();
                                            charset = Charsets.UTF_8;
                                            bytes = string3.getBytes(charset);
                                            bytes.getClass();
                                            if (bytes.length > 262144) {
                                                return;
                                            }
                                            Iterator<String> itKeys = jSONObject2.keys();
                                            itKeys.getClass();
                                            anonymousClass1 = (FilteringSequence.AnonymousClass1) new FilteringSequence(SequencesKt.asSequence(itKeys), true, new RootLog$$ExternalSyntheticLambda0((byte) 19)).iterator();
                                            if (anonymousClass1.hasNext()) {
                                                next = anonymousClass1.next();
                                                if (anonymousClass1.hasNext()) {
                                                    String string4 = jSONObject2.getString((String) next);
                                                    string4.getClass();
                                                    byte[] bytes3 = string4.getBytes(charset);
                                                    bytes3.getClass();
                                                    length = bytes3.length;
                                                    do {
                                                        next2 = anonymousClass1.next();
                                                        String string5 = jSONObject2.getString((String) next2);
                                                        string5.getClass();
                                                        byte[] bytes4 = string5.getBytes(Charsets.UTF_8);
                                                        bytes4.getClass();
                                                        length2 = bytes4.length;
                                                        if (length < length2) {
                                                            next = next2;
                                                            length = length2;
                                                        }
                                                    } while (anonymousClass1.hasNext());
                                                }
                                            } else {
                                                next = null;
                                            }
                                            str = (String) next;
                                            if (str != null) {
                                                Util$$ExternalSyntheticLambda2.m$1("Critical diagnostic evidence exceeds report limit");
                                                return;
                                            }
                                            string = jSONObject2.getString(str);
                                            if (string.length() > 512) {
                                                Util$$ExternalSyntheticLambda2.m$1("Critical diagnostic evidence exceeds report limit");
                                                return;
                                            }
                                            TakeLast = StringsKt.takeLast(string.length() / 2, string);
                                            length3 = TakeLast.length();
                                            r8 = str3;
                                            while (true) {
                                                if (r8 < length3) {
                                                    objSubSequence = "";
                                                    break;
                                                } else {
                                                    if (!Character.isLowSurrogate(TakeLast.charAt(r8))) {
                                                        objSubSequence = TakeLast.subSequence(r8, TakeLast.length());
                                                        break;
                                                    }
                                                    r8++;
                                                }
                                            }
                                            jSONObject2.put(str, "[Earlier log truncated]\n" + objSubSequence.toString());
                                            linkedHashMap.put(str, "tail");
                                            complete$manifest(arrayList3, file, jSONObject2, linkedHashMap, jSONObject);
                                        }
                                    }
                                } catch (Throwable th9) {
                                    str3 = null;
                                    try {
                                        throw th9;
                                    } catch (Throwable th10) {
                                        ResultKt.closeFinally(fileInputStream, th9);
                                        throw th10;
                                    }
                                }
                            } catch (IOException unused6) {
                                str3 = null;
                            }
                        } else {
                            str3 = null;
                        }
                        jSONObject.put("reportSchema", 2).put("artStats", jSONObjectPut2);
                        complete$manifest(arrayList3, file, jSONObject2, linkedHashMap, jSONObject);
                        while (true) {
                            String string6 = jSONObject.toString();
                            string6.getClass();
                            charset = Charsets.UTF_8;
                            bytes = string6.getBytes(charset);
                            bytes.getClass();
                            if (bytes.length > 262144) {
                                return;
                            }
                            Iterator<String> itKeys2 = jSONObject2.keys();
                            itKeys2.getClass();
                            anonymousClass1 = (FilteringSequence.AnonymousClass1) new FilteringSequence(SequencesKt.asSequence(itKeys2), true, new RootLog$$ExternalSyntheticLambda0((byte) 19)).iterator();
                            if (anonymousClass1.hasNext()) {
                                next = null;
                            } else {
                                next = anonymousClass1.next();
                                if (anonymousClass1.hasNext()) {
                                    String string7 = jSONObject2.getString((String) next);
                                    string7.getClass();
                                    byte[] bytes5 = string7.getBytes(charset);
                                    bytes5.getClass();
                                    length = bytes5.length;
                                    do {
                                        next2 = anonymousClass1.next();
                                        String string8 = jSONObject2.getString((String) next2);
                                        string8.getClass();
                                        byte[] bytes6 = string8.getBytes(Charsets.UTF_8);
                                        bytes6.getClass();
                                        length2 = bytes6.length;
                                        if (length < length2) {
                                            next = next2;
                                            length = length2;
                                        }
                                    } while (anonymousClass1.hasNext());
                                }
                            }
                            str = (String) next;
                            if (str != null) {
                                Util$$ExternalSyntheticLambda2.m$1("Critical diagnostic evidence exceeds report limit");
                                return;
                            }
                            string = jSONObject2.getString(str);
                            if (string.length() > 512) {
                                Util$$ExternalSyntheticLambda2.m$1("Critical diagnostic evidence exceeds report limit");
                                return;
                            }
                            TakeLast = StringsKt.takeLast(string.length() / 2, string);
                            length3 = TakeLast.length();
                            r8 = str3;
                            while (true) {
                                if (r8 < length3) {
                                    objSubSequence = "";
                                    break;
                                    break;
                                } else {
                                    if (!Character.isLowSurrogate(TakeLast.charAt(r8))) {
                                        objSubSequence = TakeLast.subSequence(r8, TakeLast.length());
                                        break;
                                        break;
                                    }
                                    r8++;
                                }
                            }
                            jSONObject2.put(str, "[Earlier log truncated]\n" + objSubSequence.toString());
                            linkedHashMap.put(str, "tail");
                            complete$manifest(arrayList3, file, jSONObject2, linkedHashMap, jSONObject);
                        }
                    }
                }
            }
        }
    }

    public static final void complete$manifest(ArrayList arrayList, File file, JSONObject jSONObject, LinkedHashMap linkedHashMap, JSONObject jSONObject2) throws JSONException {
        long length;
        JSONArray jSONArray = new JSONArray();
        for (String str : CollectionsKt.distinct(CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) ErrorReport.files, (Iterable) criticalFiles), (Iterable) arrayList))) {
            File file2 = file != null ? new File(file, str) : null;
            String strOptString = jSONObject.optString(str);
            JSONObject jSONObjectM724m = ErrorCode$EnumUnboxingLocalUtility.m724m("name", str);
            if (kind(file2).equals("present")) {
                file2.getClass();
                length = file2.length();
            } else {
                length = 0;
            }
            JSONObject jSONObjectPut = jSONObjectM724m.put("originalBytes", length);
            strOptString.getClass();
            Charset charset = Charsets.UTF_8;
            byte[] bytes = strOptString.getBytes(charset);
            bytes.getClass();
            JSONObject jSONObjectPut2 = jSONObjectPut.put("includedBytes", bytes.length);
            String strKind = (String) linkedHashMap.get(str);
            if (strKind == null) {
                strKind = jSONObject.has(str) ? "derived" : kind(file2);
            }
            JSONObject jSONObjectPut3 = jSONObjectPut2.put("coverage", strKind);
            if (jSONObject.has(str)) {
                byte[] bytes2 = strOptString.getBytes(charset);
                bytes2.getClass();
                jSONObjectPut3.put("sha256", RomProfileKt.sha256(bytes2));
            }
            jSONArray.put(jSONObjectPut3);
        }
        jSONObject2.put("artifacts", jSONArray);
    }

    public static String engineEvidence(File file) throws IOException {
        if (!kind(file).equals("present")) {
            Util$$ExternalSyntheticLambda2.m$1("Check failed.");
            return null;
        }
        if (Intrinsics.areEqual(file.getName(), "engine.trust.failed")) {
            return "present";
        }
        int i = Intrinsics.areEqual(file.getName(), "engine.update.log") ? 48000 : 12000;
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
            List list = ErrorReport.files;
            String strRedact$app = ErrorReport.redact$app(new String(bArr, Charsets.UTF_8));
            randomAccessFile.close();
            return strRedact$app;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                ResultKt.closeFinally(randomAccessFile, th);
                throw th2;
            }
        }
    }

    public static String kind(File file) {
        if (file == null) {
            return "absent";
        }
        try {
            Path path = file.toPath();
            LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
            if (Files.notExists(path, linkOption)) {
                return "absent";
            }
            if (!Files.isSymbolicLink(file.toPath()) && Files.isRegularFile(file.toPath(), linkOption)) {
                return !Files.isReadable(file.toPath()) ? "unreadable" : "present";
            }
            return "excluded";
        } catch (SecurityException unused) {
            return "unreadable";
        }
    }
}
