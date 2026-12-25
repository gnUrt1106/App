package com.xuannguyen.cmtoppo.core;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.os.Process;
import android.system.ErrnoException;
import android.system.Os;
import android.util.Xml;
import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import com.xuannguyen.cmtoppo.BuildConfig;
import com.xuannguyen.cmtoppo.UiTextKt$$ExternalSyntheticLambda0;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.SynchronizedLazyImpl;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.LinesIterator;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.Headers;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class ArtRuntimeMain {
    public static final int $stable = 0;
    public static final ArtRuntimeMain INSTANCE = new ArtRuntimeMain();

    private ArtRuntimeMain() {
    }

    private final boolean cancelPendingPreRebootJob() throws IOException {
        List listListOf;
        Pair pairJobCommand = jobCommand("get-job-state", "android", "27873781");
        SynchronizedLazyImpl synchronizedLazyImpl = ArtPolicy.glo16UprobestatsAnchors$delegate;
        int iIntValue = ((Number) pairJobCommand.first).intValue();
        String str = (String) pairJobCommand.second;
        str.getClass();
        if (ArtPolicy.jobState(iIntValue, str).equals("BUSY")) {
            Pattern patternCompile = Pattern.compile("\\s+");
            patternCompile.getClass();
            Matcher matcher = patternCompile.matcher(str);
            if (matcher.find()) {
                ArrayList arrayList = new ArrayList(10);
                int iEnd = 0;
                do {
                    arrayList.add(str.subSequence(iEnd, matcher.start()).toString());
                    iEnd = matcher.end();
                } while (matcher.find());
                arrayList.add(str.subSequence(iEnd, str.length()).toString());
                listListOf = arrayList;
            } else {
                listListOf = UnsignedKt.listOf(str.toString());
            }
            Set set = CollectionsKt.toSet(listListOf);
            if (set.contains("pending") && !set.contains("active")) {
                jobCommand("cancel", "android", "27873781");
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0241  */
    private final JSONObject collect(JSONObject jSONObject, boolean z) throws JSONException, IOException {
        Object objCreateFailure;
        JSONArray jSONArrayModules;
        LinkedHashMap linkedHashMap;
        Iterator it;
        String str;
        int i;
        boolean z2;
        String str2;
        Object objCreateFailure2;
        boolean z3;
        String str3;
        Pair pair;
        boolean z4;
        boolean z5;
        z = z;
        try {
            OtaBlock.requireNoPendingStagedSessions();
            objCreateFailure = Unit.INSTANCE;
            while (true) {
                IntProgressionIterator intProgressionIterator = (IntProgressionIterator) it;
                str = "name";
                if (!intProgressionIterator.hasNext) {
                    break;
                }
                JSONObject jSONObject2 = jSONArrayModules.getJSONObject(intProgressionIterator.nextInt());
                linkedHashMap.put(jSONObject2.getString("name"), jSONObject2);
            }
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        Object obj = objCreateFailure;
        String text = FilesKt.readText(new File("/proc/self/mountinfo"), Charsets.UTF_8);
        JSONArray jSONArray = new JSONArray();
        XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
        jSONArrayModules = ArtPolicy.modules(jSONObject, z);
        boolean z6 = false;
        IntRange intRangeUntil = UnsignedKt.until(0, jSONArrayModules.length());
        int iMapCapacity = MapsKt__MapsKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil));
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        linkedHashMap = new LinkedHashMap(iMapCapacity);
        it = intRangeUntil.iterator();
        FileInputStream fileInputStream = new FileInputStream(new File("/apex/apex-info-list.xml"));
        try {
            xmlPullParserNewPullParser.setInput(fileInputStream, "UTF-8");
            while (xmlPullParserNewPullParser.next() != 1) {
                if (xmlPullParserNewPullParser.getEventType() == 2 && Intrinsics.areEqual(xmlPullParserNewPullParser.getName(), "apex-info") && Intrinsics.areEqual(xmlPullParserNewPullParser.getAttributeValue(null, "isActive"), "true")) {
                    String strCollect$lambda$19$attr = collect$lambda$19$attr(xmlPullParserNewPullParser, "moduleName");
                    Pattern patternCompile = Pattern.compile("[A-Za-z0-9_.]+");
                    patternCompile.getClass();
                    strCollect$lambda$19$attr.getClass();
                    if (!patternCompile.matcher(strCollect$lambda$19$attr).matches()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    String strCollect$lambda$19$attr2 = collect$lambda$19$attr(xmlPullParserNewPullParser, "modulePath");
                    long j = Long.parseLong(collect$lambda$19$attr(xmlPullParserNewPullParser, "versionCode"));
                    String strCollect$lambda$19$attr3 = collect$lambda$19$attr(xmlPullParserNewPullParser, "isFactory");
                    strCollect$lambda$19$attr3.getClass();
                    if (strCollect$lambda$19$attr3.equals("true")) {
                        z3 = true;
                    } else {
                        if (!strCollect$lambda$19$attr3.equals("false")) {
                            throw new IllegalArgumentException("The string doesn't represent a boolean value: ".concat(strCollect$lambda$19$attr3));
                        }
                        z3 = z6;
                    }
                    JSONObject jSONObjectPut = new JSONObject().put(str, strCollect$lambda$19$attr).put("version", j).put("updated", !z3);
                    JSONObject jSONObject3 = (JSONObject) linkedHashMap.get(strCollect$lambda$19$attr);
                    if (jSONObject3 != null) {
                        String strCollect$lambda$19$attr4 = collect$lambda$19$attr(xmlPullParserNewPullParser, "preinstalledModulePath");
                        String canonicalPreinstalled = new File(strCollect$lambda$19$attr4).getCanonicalPath();
                        str3 = text;
                        if (!StringsKt__StringsJVMKt.startsWith(canonicalPreinstalled, "/system/", false) && !StringsKt__StringsJVMKt.startsWith(canonicalPreinstalled, "/system_ext/", false) && !StringsKt__StringsJVMKt.startsWith(canonicalPreinstalled, "/product/", false) && !StringsKt__StringsJVMKt.startsWith(canonicalPreinstalled, "/vendor/", false)) {
                            throw new IllegalStateException("CMT_ART_FACTORY_PATH_UNSUPPORTED");
                        }
                        if (!StringsKt__StringsJVMKt.startsWith(strCollect$lambda$19$attr2, "/dev/block/dm-", false) && !StringsKt__StringsJVMKt.startsWith(strCollect$lambda$19$attr2, "/data/apex/", false) && !strCollect$lambda$19$attr2.equals(canonicalPreinstalled)) {
                            throw new IllegalStateException("CMT_ART_MODULE_PATH_UNSUPPORTED");
                        }
                        ZipFile zipFile = new ZipFile(canonicalPreinstalled);
                        try {
                            ZipEntry entry = zipFile.getEntry("apex_pubkey");
                            if (entry == null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            InputStream inputStream = zipFile.getInputStream(entry);
                            try {
                                byte[] nBytes = inputStream.readNBytes(65537);
                                inputStream.close();
                                int length = nBytes.length;
                                if (1 > length || length >= 65537) {
                                    throw new IllegalStateException("Check failed.");
                                }
                                zipFile.close();
                                Iterator it2 = ArtPolicy.sourceTrustCandidates(jSONObject, z, strCollect$lambda$19$attr, jSONObject3).iterator();
                                do {
                                    if (!it2.hasNext()) {
                                        pair = null;
                                        break;
                                    }
                                    String string = ((JSONObject) it2.next()).getString("package");
                                    ArtRuntimeMain artRuntimeMain = INSTANCE;
                                    string.getClass();
                                    PackageInfo packageInfo = artRuntimeMain.packageInfo(string, true);
                                    pair = packageInfo != null ? new Pair(string, packageInfo) : null;
                                } while (pair == null);
                                if (pair == null) {
                                    throw new IllegalStateException("CMT_ART_MODULE_PM_MISSING");
                                }
                                String str4 = (String) pair.first;
                                PackageInfo packageInfo2 = (PackageInfo) pair.second;
                                SigningInfo signingInfo = packageInfo2.signingInfo;
                                if (signingInfo == null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                Signature[] apkContentsSigners = signingInfo.getApkContentsSigners();
                                if (apkContentsSigners.length != 1) {
                                    throw new IllegalStateException("CMT_ART_MODULE_SIGNERS_UNSUPPORTED");
                                }
                                JSONObject jSONObjectPut2 = jSONObjectPut.put("package", str4).put("publicKeySha256", RomProfileKt.sha256(nBytes));
                                int length2 = apkContentsSigners.length;
                                if (length2 == 0) {
                                    throw new NoSuchElementException("Array is empty.");
                                }
                                if (length2 != 1) {
                                    throw new IllegalArgumentException("Array has more than one element.");
                                }
                                byte[] byteArray = apkContentsSigners[0].toByteArray();
                                byteArray.getClass();
                                JSONObject jSONObjectPut3 = jSONObjectPut2.put("signerSha256", RomProfileKt.sha256(byteArray)).put("trustEvidence", "apexd_active_and_package_manager");
                                if (packageInfo2.getLongVersionCode() != j) {
                                    z4 = false;
                                } else {
                                    ApplicationInfo applicationInfo = packageInfo2.applicationInfo;
                                    if (applicationInfo == null) {
                                        throw new IllegalStateException("Required value was null.");
                                    }
                                    if (Intrinsics.areEqual(new File(applicationInfo.sourceDir).getCanonicalPath(), new File(strCollect$lambda$19$attr2).getCanonicalPath())) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                }
                                JSONObject jSONObjectPut4 = jSONObjectPut3.put("pmVerified", z4);
                                ApplicationInfo applicationInfo2 = packageInfo2.applicationInfo;
                                if (applicationInfo2 == null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                JSONObject jSONObjectPut5 = jSONObjectPut4.put("minSdk", applicationInfo2.minSdkVersion);
                                Iterator it3 = StringsKt.lineSequence(str3).iterator();
                                while (true) {
                                    LinesIterator linesIterator = (LinesIterator) it3;
                                    if (!linesIterator.hasNext()) {
                                        z5 = false;
                                        break;
                                    }
                                    if (Intrinsics.areEqual(CollectionsKt.getOrNull(4, StringsKt.split$default((String) linesIterator.next(), new char[]{' '})), "/apex/" + strCollect$lambda$19$attr)) {
                                        z5 = true;
                                        break;
                                    }
                                }
                                jSONObjectPut5.put("mounted", z5);
                            } catch (Throwable th2) {
                                try {
                                    throw th2;
                                } catch (Throwable th3) {
                                    ResultKt.closeFinally(inputStream, th2);
                                    throw th3;
                                }
                            }
                        } catch (Throwable th4) {
                            try {
                                throw th4;
                            } catch (Throwable th5) {
                                ResultKt.closeFinally(zipFile, th4);
                                throw th5;
                            }
                        }
                        try {
                            throw th;
                        } catch (Throwable th6) {
                            ResultKt.closeFinally(fileInputStream, th);
                            throw th6;
                        }
                    }
                    str3 = text;
                    jSONArray.put(jSONObjectPut);
                    xmlPullParserNewPullParser = xmlPullParserNewPullParser;
                    text = str3;
                    linkedHashMap = linkedHashMap;
                    str = str;
                    z6 = false;
                }
            }
            String str5 = text;
            fileInputStream.close();
            String str6 = System.getenv("BOOTCLASSPATH");
            if (str6 == null) {
                Util$$ExternalSyntheticLambda2.m$1("CMT_ART_CLASSPATH_UNAVAILABLE");
                return null;
            }
            List<String> listSplit$default = StringsKt.split$default(str6, new char[]{':'});
            if (!listSplit$default.isEmpty()) {
                for (String str7 : listSplit$default) {
                    if (!StringsKt.startsWith$default(str7, '/') || !new File(str7).isFile()) {
                        Util$$ExternalSyntheticLambda2.m$1("CMT_ART_CLASSPATH_MISSING");
                        return null;
                    }
                }
            }
            String text2 = FilesKt.readText(new File("/linkerconfig/ld.config.txt"), Charsets.UTF_8);
            String strPreRebootJobState = z ? "NOT_REQUIRED" : preRebootJobState();
            JSONObject jSONObject4 = new JSONObject();
            Throwable thM691exceptionOrNullimpl = Result.m691exceptionOrNullimpl(obj);
            if (thM691exceptionOrNullimpl != null) {
                List list = ErrorReport.files;
                String message = thM691exceptionOrNullimpl.getMessage();
                if (message == null) {
                    message = "";
                }
                jSONObject4.put("stagedInspectionError", StringsKt.take(512, ErrorReport.redact$app(message)));
            }
            for (Map.Entry entry2 : MapsKt__MapsKt.mapOf(new Pair("flagsSha256", "/apex/com.android.art/etc/aconfig_flags.pb"), new Pair("setupSha256", "/apex/com.android.art/bin/dexopt_chroot_setup")).entrySet()) {
                String str8 = (String) entry2.getKey();
                try {
                    objCreateFailure2 = RomProfileKt.sha256(new FileInputStream(new File((String) entry2.getValue())));
                } catch (Throwable th7) {
                    objCreateFailure2 = ResultKt.createFailure(th7);
                }
                if (Result.m691exceptionOrNullimpl(objCreateFailure2) != null) {
                    objCreateFailure2 = "UNREADABLE";
                }
                jSONObject4.put(str8, objCreateFailure2);
            }
            List listListOf = UnsignedKt.listOf((Object[]) new String[]{"odsign.key.done", "odsign.verification.done", "odsign.verification.success"});
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf));
            Iterator it4 = listListOf.iterator();
            while (it4.hasNext()) {
                arrayList.add(property((String) it4.next()));
            }
            JSONObject jSONObjectPut6 = ErrorCode$EnumUnboxingLocalUtility.m(1, "schema").put("sdk", Build.VERSION.SDK_INT);
            IntRange intRangeUntil2 = UnsignedKt.until(0, jSONArray.length());
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil2));
            Iterator it5 = intRangeUntil2.iterator();
            while (true) {
                IntProgressionIterator intProgressionIterator2 = (IntProgressionIterator) it5;
                if (!intProgressionIterator2.hasNext) {
                    break;
                }
                ErrorCode$EnumUnboxingLocalUtility.m(intProgressionIterator2, jSONArray, arrayList2);
            }
            JSONObject jSONObjectPut7 = jSONObjectPut6.put("modules", new JSONArray((Collection) CollectionsKt.sortedWith(arrayList2, new RuntimeStore$profiles$$inlined$sortedBy$1((byte) 1))));
            SynchronizedLazyImpl synchronizedLazyImpl = ArtPolicy.glo16UprobestatsAnchors$delegate;
            String strProperty = property("apex.all.ready");
            String strProperty2 = property("apexd.status");
            strProperty.getClass();
            strProperty2.getClass();
            JSONObject jSONObjectPut8 = jSONObjectPut7.put("apexReady", strProperty.equals("true") || ArraysKt.toSet(new String[]{"ready", "activated"}).contains(strProperty2)).put("namespaceReady", StringsKt.contains(text2, "/apex/com.android.art", false) && StringsKt.contains(str6, "/apex/com.android.art/", false));
            String strJoinToString$default = CollectionsKt.joinToString$default(StringsKt.split$default(str6, new char[]{':'}), "\n", null, null, new UiTextKt$$ExternalSyntheticLambda0((byte) 18), 30);
            Charset charset = Charsets.UTF_8;
            byte[] bytes = strJoinToString$default.getBytes(charset);
            bytes.getClass();
            JSONObject jSONObjectPut9 = jSONObjectPut8.put("classpathSha256", RomProfileKt.sha256(bytes));
            byte[] bytes2 = text2.getBytes(charset);
            bytes2.getClass();
            JSONObject jSONObjectPut10 = jSONObjectPut9.put("namespaceSha256", RomProfileKt.sha256(bytes2)).put("noStagedUpdates", !(obj instanceof Result.Failure)).put("preRebootJob", strPreRebootJobState);
            Iterator it6 = StringsKt.lineSequence(str5).iterator();
            while (true) {
                LinesIterator linesIterator2 = (LinesIterator) it6;
                if (!linesIterator2.hasNext()) {
                    i = 0;
                    z2 = false;
                    break;
                }
                String str9 = (String) CollectionsKt.getOrNull(4, StringsKt.split$default((String) linesIterator2.next(), new char[]{' '}));
                if (str9 == null) {
                    str9 = "";
                }
                if (str9.equals("/postinstall") || str9.equals("/mnt/pre_reboot_dexopt")) {
                    i = 0;
                } else {
                    i = 0;
                    if (StringsKt__StringsJVMKt.startsWith(str9, "/mnt/pre_reboot_dexopt/", false)) {
                    }
                }
                z2 = true;
                break;
            }
            JSONObject jSONObjectPut11 = jSONObjectPut10.put("preRebootMount", z2).put("bootCompleted", Intrinsics.areEqual(property("sys.boot_completed"), "1")).put("artBoot", property("init.svc.art_boot"));
            if (arrayList.isEmpty()) {
                str2 = "PASSED";
            } else {
                int size = arrayList.size();
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    Object obj2 = arrayList.get(i);
                    i++;
                    if (!Intrinsics.areEqual((String) obj2, "1")) {
                        str2 = (Intrinsics.areEqual(CollectionsKt.last(arrayList), "0") && Intrinsics.areEqual(arrayList.get(1), "1")) ? "FAILED" : "UNOBSERVED";
                    }
                }
                str2 = "PASSED";
            }
            JSONObject jSONObjectPut12 = jSONObjectPut11.put("odsign", str2).put("diagnostics", jSONObject4);
            jSONObjectPut12.getClass();
            return jSONObjectPut12;
        } catch (Throwable th8) {
            throw th8;
        }
    }

    private static final String collect$lambda$19$attr(XmlPullParser xmlPullParser, String str) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue != null) {
            return attributeValue;
        }
        Util$$ExternalSyntheticLambda2.m$1("CMT_ART_APEX_ATTRIBUTE_MISSING");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence collect$lambda$28(String str) {
        str.getClass();
        return ObjectListKt$$ExternalSyntheticOutline0.m(str, ":", RomProfileKt.sha256(new FileInputStream(new File(str))));
    }

    private final Pair jobCommand(String... strArr) throws IOException {
        Headers.Builder builder = new Headers.Builder(3);
        ArrayList arrayList = builder.namesAndValues;
        arrayList.add("/system/bin/cmd");
        arrayList.add("jobscheduler");
        builder.addSpread(strArr);
        Process processStart = new ProcessBuilder((String[]) arrayList.toArray(new String[arrayList.size()])).redirectErrorStream(true).start();
        try {
            final byte[][] outBuf = new byte[1][];
            final IOException[] readErr = new IOException[1];
            Thread drainer = new Thread(new Runnable() {
                @Override
                public void run() {
                    try {
                        InputStream inputStream = processStart.getInputStream();
                        try {
                            outBuf[0] = inputStream.readNBytes(4097);
                        } finally {
                            inputStream.close();
                        }
                    } catch (IOException e) {
                        readErr[0] = e;
                    }
                }
            }, "cmt-art-drain");
            drainer.start();
            if (!processStart.waitFor(10L, TimeUnit.SECONDS)) {
                processStart.destroyForcibly();
                throw new IllegalStateException("CMT_ART_JOB_STATE_TIMEOUT");
            }
            try {
                drainer.join(2000L);
            } catch (InterruptedException unusedJoin) {
                Thread.currentThread().interrupt();
            }
            if (readErr[0] != null) {
                throw readErr[0];
            }
            byte[] nBytes = outBuf[0] != null ? outBuf[0] : new byte[0];
            nBytes.getClass();
            String str = new String(nBytes, Charsets.UTF_8);
            String string = StringsKt.trim(str).toString();
            if (string.length() > 4096) {
                throw new IllegalStateException("Check failed.");
            }
            Pair pair = new Pair(Integer.valueOf(processStart.exitValue()), string);
            processStart.destroyForcibly();
            return pair;
        } catch (Throwable th3) {
            processStart.destroyForcibly();
            throw th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0188  */
    public static final void main(String[] strArr) {
        String str;
        boolean z;
        Object objCreateFailure;
        String message;
        Object objCreateFailure2;
        Object objCreateFailure3;
        strArr.getClass();
        try {
            if (Process.myUid() != 0) {
                str = "";
                try {
                    if (Process.myUid() != 2000) {
                        throw new IllegalStateException("Check failed.");
                    }
                } catch (Exception e) {
                    e = e;
                }
            } else {
                str = "";
            }
            if (strArr.length != 2 || !ArraysKt.toSet(new String[]{"inspect", "admit", "defer", "require", "observe"}).contains(strArr[0])) {
                throw new IllegalStateException("Check failed.");
            }
            String str2 = strArr[0];
            File file = new File(strArr[1]);
            if (!file.isDirectory() || !Intrinsics.areEqual(file.getCanonicalFile(), file.getAbsoluteFile())) {
                throw new IllegalStateException("Check failed.");
            }
            ArtRuntimeMain artRuntimeMain = INSTANCE;
            String str3 = artRuntimeMain.read(file, "users.profile.json");
            Charset charset = Charsets.UTF_8;
            byte[] bytes = str3.getBytes(charset);
            bytes.getClass();
            RomProfile romProfile = new RomProfile(bytes, null, null, null, null, 30);
            String str4 = romProfile.effectiveContractHash;
            String str5 = romProfile.hash;
            JSONObject jSONObject = romProfile.artPolicy;
            if (jSONObject == null) {
                throw new IllegalStateException("Required value was null.");
            }
            if (!Intrinsics.areEqual(str5, StringsKt.trim(artRuntimeMain.read(file, "profile.sha")).toString()) || !Intrinsics.areEqual(str4, StringsKt.trim(artRuntimeMain.read(file, "effective-contract.sha")).toString())) {
                throw new IllegalStateException("Check failed.");
            }
            JSONObject jSONObjectPut = new JSONObject().put("session", file.getName()).put("profileSha256", str5).put("contractSha256", str4).put("probeApkSha256", StringsKt.trim(artRuntimeMain.read(file, "users.apk.sha")).toString()).put("planSha256", StringsKt.trim(artRuntimeMain.read(file, "session.sha")).toString());
            SynchronizedLazyImpl synchronizedLazyImpl = ArtPolicy.glo16UprobestatsAnchors$delegate;
            byte[] bytes2 = ArtPolicy.canonical(new JSONObject(new String(bytes, charset)).getJSONArray("images")).getBytes(charset);
            bytes2.getClass();
            JSONObject jSONObjectPut2 = jSONObjectPut.put("imageGraphSha256", RomProfileKt.sha256(bytes2));
            String string = jSONObject.getString("cohort");
            string.getClass();
            str2.getClass();
            if (ArraysKt.toSet(new String[]{"inspect", "admit"}).contains(str2) && StringsKt__StringsJVMKt.startsWith(string, "x9pro_", false)) {
                try {
                    objCreateFailure3 = Boolean.valueOf(artRuntimeMain.cancelPendingPreRebootJob());
                } catch (Throwable th) {
                    objCreateFailure3 = ResultKt.createFailure(th);
                }
                Object obj = Boolean.FALSE;
                if (objCreateFailure3 instanceof Result.Failure) {
                    objCreateFailure3 = obj;
                }
                if (((Boolean) objCreateFailure3).booleanValue()) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            try {
                ArtRuntimeMain artRuntimeMain2 = INSTANCE;
                JSONObject jSONObjectCollect = artRuntimeMain2.collect(jSONObject, str2.equals("observe"));
                if (str2.equals("observe")) {
                    JSONObject jSONObjectPackages = artRuntimeMain2.packages(jSONObject);
                    try {
                        objCreateFailure2 = Boolean.valueOf(StringsKt__StringsJVMKt.startsWith(KeepUsersMain.INSTANCE.command$app("/system/bin/pm", "art", "dump", BuildConfig.APPLICATION_ID), "[com.devsync.app]\n", false));
                    } catch (Throwable th2) {
                        objCreateFailure2 = ResultKt.createFailure(th2);
                    }
                    Object obj2 = Boolean.FALSE;
                    if (objCreateFailure2 instanceof Result.Failure) {
                        objCreateFailure2 = obj2;
                    }
                    jSONObjectCollect.put("serviceReady", ((Boolean) objCreateFailure2).booleanValue());
                    JSONObject jSONObjectObservation = ArtPolicy.observation(jSONObject, jSONObjectCollect, jSONObjectPackages);
                    Iterator<String> itKeys = jSONObjectPut2.keys();
                    itKeys.getClass();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObjectObservation.put(next, jSONObjectPut2.get(next));
                    }
                    jSONObjectObservation.put("facts", jSONObjectCollect);
                    INSTANCE.save(file, "art-postboot.json", jSONObjectObservation);
                    System.out.println(jSONObjectObservation);
                    return;
                }
                if (str2.equals("inspect")) {
                    try {
                        ArtPolicy.admit(jSONObject, jSONObjectCollect, false);
                        objCreateFailure = Unit.INSTANCE;
                    } catch (Throwable th3) {
                        objCreateFailure = ResultKt.createFailure(th3);
                    }
                    JSONObject jSONObjectPut3 = new JSONObject(jSONObjectPut2.toString()).put("compatible", !(objCreateFailure instanceof Result.Failure));
                    Throwable thM691exceptionOrNullimpl = Result.m691exceptionOrNullimpl(objCreateFailure);
                    if (thM691exceptionOrNullimpl == null || (message = thM691exceptionOrNullimpl.getMessage()) == null) {
                        message = str;
                    }
                    JSONObject jSONObjectPut4 = jSONObjectPut3.put("reason", message).put("cohort", jSONObject.getString("cohort")).put("mode", "target_boot").put("preRebootJobCancelled", z).put("facts", jSONObjectCollect);
                    ArtRuntimeMain artRuntimeMain3 = INSTANCE;
                    jSONObjectPut4.getClass();
                    artRuntimeMain3.reportInspection(file, jSONObjectPut4);
                    return;
                }
                ArtPolicy.admit(jSONObject, jSONObjectCollect, false);
                JSONObject jSONObjectPut5 = new JSONObject(jSONObjectPut2.toString()).put("schema", 1).put("mode", "target_boot").put("outcome", "DEFERRED_TO_TARGET_BOOT").put("cohort", jSONObject.getString("cohort"));
                JSONObject jSONObject2 = new JSONObject(jSONObjectCollect.toString());
                jSONObject2.remove("diagnostics");
                jSONObject2.remove("observedAt");
                byte[] bytes3 = ArtPolicy.canonical(jSONObject2).getBytes(Charsets.UTF_8);
                bytes3.getClass();
                JSONObject jSONObjectPut6 = jSONObjectPut5.put("factsSha256", RomProfileKt.sha256(bytes3)).put("facts", jSONObjectCollect);
                File file2 = new File(file, "art-source.json");
                if (str2.equals("admit") && !file2.exists()) {
                    List listListOf = UnsignedKt.listOf((Object[]) new String[]{"quarantine.requested", "write.started", "art.prepare.requested", "finalize.requested"});
                    if (!listListOf.isEmpty()) {
                        Iterator it = listListOf.iterator();
                        while (it.hasNext()) {
                            if (new File(file, (String) it.next()).exists()) {
                                throw new IllegalStateException("CMT_ART_ADMISSION_AFTER_WRITE");
                            }
                        }
                    }
                    artRuntimeMain2 = INSTANCE;
                    String name = file2.getName();
                    name.getClass();
                    jSONObjectPut6.getClass();
                    artRuntimeMain2.save(file, name, jSONObjectPut6);
                }
                SynchronizedLazyImpl synchronizedLazyImpl2 = ArtPolicy.glo16UprobestatsAnchors$delegate;
                String name2 = file2.getName();
                name2.getClass();
                ArtPolicy.requireReceipt(new JSONObject(artRuntimeMain2.read(file, name2)), jSONObjectPut2, jSONObjectCollect);
                if (str2.equals("defer")) {
                    if (!new File(file, "verified.ok").isFile() || new File(file, "activate.requested").exists()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (!new File(file, "art-target-boot.json").exists()) {
                        jSONObjectPut6.getClass();
                        artRuntimeMain2.save(file, "art-target-boot.json", jSONObjectPut6);
                    }
                }
                if (ArraysKt.toSet(new String[]{"defer", "require"}).contains(str2)) {
                    ArtPolicy.requireReceipt(new JSONObject(artRuntimeMain2.read(file, "art-target-boot.json")), jSONObjectPut2, jSONObjectCollect);
                }
                System.out.println((Object) "CMT_ART_OK");
                return;
            } catch (Exception e2) {
                if (!str2.equals("observe") && !str2.equals("inspect")) {
                    throw e2;
                }
                JSONObject jSONObjectPut7 = new JSONObject(jSONObjectPut2.toString()).put("schema", 1).put("mode", "target_boot").put("cohort", jSONObject.getString("cohort")).put("outcome", "UNOBSERVED").put("optimization", "UNOBSERVED").put("compatible", false);
                List list = ErrorReport.files;
                String message2 = e2.getMessage();
                if (message2 == null) {
                    message2 = str;
                }
                JSONObject jSONObjectPut8 = jSONObjectPut7.put("reason", StringsKt.take(512, ErrorReport.redact$app(message2)));
                if (!str2.equals("inspect")) {
                    System.out.println(jSONObjectPut8);
                    return;
                }
                ArtRuntimeMain artRuntimeMain4 = INSTANCE;
                jSONObjectPut8.getClass();
                artRuntimeMain4.reportInspection(file, jSONObjectPut8);
                return;
            }
            e = e;
            Throwable th4 = (Throwable) SequencesKt.last(SequencesKt.generateSequence(e, new UiTextKt$$ExternalSyntheticLambda0((byte) 19)));
            PrintStream printStream = System.err;
            List list2 = ErrorReport.files;
            String message3 = th4.getMessage();
            printStream.println("CMT_ART_UNOBSERVED: ".concat(StringsKt.take(512, ErrorReport.redact$app(message3 == null ? str : message3))));
            System.exit(1);
            throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
        } catch (Exception e3) {
            e = e3;
            str = "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable main$lambda$38(Throwable th) {
        th.getClass();
        return th.getCause();
    }

    private final PackageInfo packageInfo(String str, boolean z) throws IllegalAccessException, InvocationTargetException {
        return (PackageInfo) Class.forName("android.content.pm.IPackageManager").getMethod("getPackageInfo", String.class, Long.TYPE, Integer.TYPE).invoke(Class.forName("android.app.AppGlobals").getMethod("getPackageManager", null).invoke(null, null), str, Long.valueOf((z ? 1073741824L : 0L) | 134217728), 0);
    }

    private final JSONObject packages(JSONObject jSONObject) throws JSONException {
        Object objCreateFailure;
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = jSONObject.getJSONArray("requiredPackages");
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            String string = jSONArray.getString(i);
            try {
                string.getClass();
                if (packageInfo(string, false) == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                objCreateFailure = ArtPolicy.packageState(string, KeepUsersMain.INSTANCE.command$app("/system/bin/pm", "art", "dump", string));
            } catch (Throwable th) {
                objCreateFailure = ResultKt.createFailure(th);
            }
            if (Result.m691exceptionOrNullimpl(objCreateFailure) != null) {
                objCreateFailure = "UNOBSERVED";
            }
            jSONObject2.put(string, objCreateFailure);
        }
        return jSONObject2;
    }

    private final String preRebootJobState() throws IOException {
        Pair pairJobCommand = jobCommand("get-job-state", "android", "27873781");
        SynchronizedLazyImpl synchronizedLazyImpl = ArtPolicy.glo16UprobestatsAnchors$delegate;
        return ArtPolicy.jobState(((Number) pairJobCommand.first).intValue(), (String) pairJobCommand.second);
    }

    private final String property(String str) {
        return StringsKt.trim(KeepUsersMain.INSTANCE.command$app("/system/bin/getprop", str)).toString();
    }

    private final String read(File file, String str) {
        File file2 = new File(file, str);
        if (!Files.isSymbolicLink(file2.toPath()) && file2.isFile()) {
            long length = file2.length();
            if (1 <= length && length < 262145) {
                return FilesKt.readText(file2, Charsets.UTF_8);
            }
        }
        Util$$ExternalSyntheticLambda2.m$1("CMT_ART_RECORD_UNREADABLE");
        return null;
    }

    private final void reportInspection(File file, JSONObject jSONObject) throws JSONException, ErrnoException {
        jSONObject.put("inspectionId", UUID.randomUUID().toString());
        save(file, "art-inspect.json", jSONObject);
        System.out.println(new JSONObject().put("compatible", jSONObject.getBoolean("compatible")).put("reason", jSONObject.getString("reason")));
    }

    private final void save(File file, String str, JSONObject jSONObject) throws ErrnoException {
        if (Process.myUid() != 0) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_ART_RECEIPT_WRITER_REQUIRES_EXISTING_ROOT");
            return;
        }
        File file2 = new File(file, str);
        if (Files.isSymbolicLink(file2.toPath())) {
            Util$$ExternalSyntheticLambda2.m$1("Check failed.");
            return;
        }
        SimUpgrade simUpgrade = JobStore.Companion;
        String string = jSONObject.toString();
        string.getClass();
        SimUpgrade.atomic(file2, string);
        Os.chown(file2.getPath(), Os.stat(file.getPath()).st_uid, -1);
        Os.chmod(file2.getPath(), 384);
    }
}
