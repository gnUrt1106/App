package com.xuannguyen.cmtoppo.core;

import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.UiTextKt;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.LinesIterator;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class JobStore$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ JobStore f$0;
    public /* synthetic */ File f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ Object f$3;

    public /* synthetic */ JobStore$$ExternalSyntheticLambda3(byte b) {
        this.$r8$classId = b;
    }

    /* JADX WARN: Code duplicated, block: B:134:0x0316  */
    /* JADX WARN: Code duplicated, block: B:149:0x0351  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws IOException {
        boolean z;
        boolean z2;
        Object objCreateFailure;
        Object objCreateFailure2;
        boolean z3;
        boolean z4;
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                JobStore jobStore = this.f$0;
                File file = this.f$1;
                int i = this.f$2;
                String str = (String) this.f$3;
                jobStore.getClass();
                boolean zRebootPending = JobStore.rebootPending(file);
                RomProfile romProfile = jobStore.profile;
                if (zRebootPending) {
                    boolean zPrebootDisplaySyncFor = romProfile.prebootDisplaySyncFor(true);
                    String str2 = romProfile.hash;
                    if (zPrebootDisplaySyncFor && i >= 0 && ArraysKt.toSet(new String[]{"A", "B"}).contains(str)) {
                        File file2 = new File(file, "reboot.pending");
                        File file3 = new File(file, "keep-display-preboot.log");
                        try {
                            List listListOf = UnsignedKt.listOf((Object[]) new File[]{file2, file3});
                            if (!listListOf.isEmpty()) {
                                Iterator it = listListOf.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    File file4 = (File) it.next();
                                    if (Files.isRegularFile(file4.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                                        long length = file4.length();
                                        if (1 > length || length >= 4097) {
                                        }
                                    }
                                    throw new IllegalStateException("Check failed.");
                                }
                            }
                            Charset charset = Charsets.UTF_8;
                            JSONObject jSONObject = new JSONObject(FilesKt.readText(file2, charset));
                            if (Intrinsics.areEqual(jSONObject.getString("profileHash"), str2) && FilesKt.readText(new File(file, "profile.sha"), charset).equals(str2) && jSONObject.getInt("bootCount") == i) {
                                String upperCase = StringsKt.trim(FilesKt.readText(new File(file, "source.slot"), charset)).toString().toUpperCase(Locale.ROOT);
                                upperCase.getClass();
                                if (upperCase.equals(str) && FilesKt.readText(new File(file, "data.policy"), charset).equals("keep") && Files.isRegularFile(new File(file, "done").toPath(), LinkOption.NOFOLLOW_LINKS)) {
                                    long jLastModified = file3.lastModified();
                                    long j = jSONObject.getLong("requestedAt");
                                    if (1 > j || j >= jLastModified) {
                                        z3 = false;
                                    } else {
                                        z3 = false;
                                        if (StringsKt__StringsJVMKt.startsWith((String) SequencesKt.last(StringsKt.lineSequence(StringsKt.trimEnd(FilesKt.readText(file3, charset)).toString())), "REFUSED/FAILED: postboot display build/SOTA differs (", false)) {
                                            List listListOf2 = UnsignedKt.listOf((Object[]) new String[]{"keep-display-preboot.intent", "keep-display-preboot.ok", "keep-finish.backup", "keep-power.json.tmp", "keep-power.json"});
                                            if (!listListOf2.isEmpty()) {
                                                Iterator it2 = listListOf2.iterator();
                                                while (true) {
                                                    if (it2.hasNext()) {
                                                        if (!Files.notExists(new File(file, (String) it2.next()).toPath(), LinkOption.NOFOLLOW_LINKS)) {
                                                        }
                                                    }
                                                }
                                            }
                                            z4 = true;
                                        }
                                    }
                                    z4 = z3;
                                } else {
                                    z3 = false;
                                    z4 = z3;
                                }
                            } else {
                                z3 = false;
                                z4 = z3;
                            }
                            objCreateFailure2 = Boolean.valueOf(z4);
                        } catch (Throwable th) {
                            objCreateFailure2 = ResultKt.createFailure(th);
                        }
                        Object obj = Boolean.FALSE;
                        if (objCreateFailure2 instanceof Result.Failure) {
                            objCreateFailure2 = obj;
                        }
                        boolean zBooleanValue = ((Boolean) objCreateFailure2).booleanValue();
                        if (zBooleanValue) {
                            Files.delete(file2.toPath());
                        }
                        z2 = !zBooleanValue;
                    } else {
                        z2 = true;
                    }
                } else {
                    Path pathM = ErrorCode$EnumUnboxingLocalUtility.m(file, "done");
                    LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
                    if (Files.isRegularFile(pathM, linkOption)) {
                        File file5 = new File(file, "app-log.jsonl");
                        if (Files.isRegularFile(file5.toPath(), linkOption)) {
                            RandomAccessFile randomAccessFile = new RandomAccessFile(file5, "r");
                            try {
                                long length2 = randomAccessFile.length();
                                long j2 = length2 - 131072;
                                if (j2 < 0) {
                                    j2 = 0;
                                }
                                randomAccessFile.seek(j2);
                                byte[] bArr = new byte[(int) Math.min(length2, 131072L)];
                                randomAccessFile.readFully(bArr);
                                String str3 = new String(bArr, Charsets.UTF_8);
                                randomAccessFile.close();
                                Iterator it3 = StringsKt.lineSequence(str3).iterator();
                                while (true) {
                                    LinesIterator linesIterator = (LinesIterator) it3;
                                    if (!linesIterator.hasNext()) {
                                        z = false;
                                        break;
                                    }
                                    String str4 = (String) linesIterator.next();
                                    try {
                                        Set set = ArraysKt.toSet(new String[]{"status_reboot_send", "status_reboot_disconnected"});
                                        JSONObject jSONObjectOptJSONObject = new JSONObject(str4).optJSONObject("uiText");
                                        objCreateFailure = Boolean.valueOf(CollectionsKt.contains(set, jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("key") : null));
                                    } catch (Throwable th2) {
                                        objCreateFailure = ResultKt.createFailure(th2);
                                    }
                                    Object obj2 = Boolean.FALSE;
                                    if (objCreateFailure instanceof Result.Failure) {
                                        objCreateFailure = obj2;
                                    }
                                    if (((Boolean) objCreateFailure).booleanValue()) {
                                        z = true;
                                        break;
                                    }
                                }
                                if (z) {
                                    SimUpgrade simUpgrade = JobStore.Companion;
                                    File file6 = new File(file, "reboot.pending");
                                    String string = new JSONObject().put("profileHash", romProfile.hash).put("legacyLog", true).toString();
                                    string.getClass();
                                    SimUpgrade.atomic(file6, string);
                                }
                                z2 = z;
                            } catch (Throwable th3) {
                                try {
                                    throw th3;
                                } catch (Throwable th4) {
                                    ResultKt.closeFinally(randomAccessFile, th3);
                                    throw th4;
                                }
                            }
                        } else {
                            z2 = false;
                        }
                    } else {
                        z2 = false;
                    }
                }
                return Boolean.valueOf(z2);
            default:
                JobStore jobStore2 = this.f$0;
                File file7 = this.f$1;
                int i2 = this.f$2;
                Function1 function1 = (Function1) this.f$3;
                Map map = ReversibleFlowSession.BUILTIN_BOM_CAL_PLANS;
                RomProfile romProfile2 = jobStore2.profile;
                romProfile2.getClass();
                file7.getClass();
                boolean z5 = romProfile2.getVivoCnCamera() && SimUpgrade.readCnCameraMode(file7) == CnCameraMode.Rollback;
                if ((!romProfile2.getLocalPreparation() && !z5) || !Intrinsics.areEqual(ErrorCode$EnumUnboxingLocalUtility.m(new File(file7, "profile.sha"), Charsets.UTF_8), romProfile2.hash)) {
                    Util$$ExternalSyntheticLambda2.m("prepare_device_source_profile_mismatch");
                    return null;
                }
                jobStore2.clearRetryableFailedAttemptLocked(file7, i2);
                List listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "quarantine.requested", "done"});
                if (!listListOf3.isEmpty()) {
                    Iterator it4 = listListOf3.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            break;
                        }
                        if (ErrorCode$EnumUnboxingLocalUtility.m725m(file7, (String) it4.next())) {
                            Util$$ExternalSyntheticLambda2.m("prepare_device_source_locked");
                            return null;
                        }
                    }
                }
                Files.deleteIfExists(new File(file7, "package.ok").toPath());
                Iterator it5 = romProfile2.replacementAssets.entrySet().iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        jobStore2.markPackageReady(file7);
                        return Unit.INSTANCE;
                    }
                    Map.Entry entry = (Map.Entry) it5.next();
                    String str5 = (String) entry.getKey();
                    String str6 = (String) entry.getValue();
                    Iterator it6 = romProfile2.images.iterator();
                    Object obj3 = null;
                    boolean z6 = false;
                    while (true) {
                        if (it6.hasNext()) {
                            Object next = it6.next();
                            if (Intrinsics.areEqual(((RomImage) next).name, str5)) {
                                if (z6) {
                                    Util$$ExternalSyntheticLambda2.m("Collection contains more than one matching element.");
                                    return null;
                                }
                                obj3 = next;
                                z6 = true;
                            }
                        }
                    }
                    if (!z6) {
                        ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m("Collection contains no element matching the predicate.");
                        return null;
                    }
                    RomImage romImage = (RomImage) obj3;
                    String str7 = romImage.entry;
                    String str8 = romImage.hash;
                    long j3 = romImage.bytes;
                    File file8 = new File(file7, str7);
                    File parentFile = file8.getParentFile();
                    parentFile.getClass();
                    parentFile.mkdirs();
                    if (!file8.isFile() || file8.length() != j3 || !RomProfileKt.sha256(new FileInputStream(file8)).equals(str8)) {
                        File file9 = new File(file8.getParentFile(), ErrorCode$EnumUnboxingLocalUtility.m$1(str5, ".partial"));
                        try {
                            Closeable closeable = (Closeable) function1.invoke(str6);
                            try {
                                InputStream inputStream = (InputStream) closeable;
                                FileOutputStream fileOutputStream = new FileOutputStream(file9);
                                try {
                                    UnsignedKt.copyTo(inputStream, fileOutputStream, 8192);
                                    fileOutputStream.getFD().sync();
                                    fileOutputStream.close();
                                    ResultKt.closeFinally(closeable, (Throwable) null);
                                    if (file9.length() != j3 || !RomProfileKt.sha256(new FileInputStream(file9)).equals(str8)) {
                                        UiTextKt.failText(R.string.error_image_hash, str5);
                                        throw null;
                                    }
                                    if (!file9.renameTo(file8)) {
                                        UiTextKt.failText(R.string.error_image_save, str5);
                                        throw null;
                                    }
                                    file9.delete();
                                } catch (Throwable th5) {
                                    try {
                                        throw th5;
                                    } catch (Throwable th6) {
                                        ResultKt.closeFinally(fileOutputStream, th5);
                                        throw th6;
                                    }
                                }
                            } catch (Throwable th7) {
                                try {
                                    throw th7;
                                } catch (Throwable th8) {
                                    ResultKt.closeFinally(closeable, th7);
                                    throw th8;
                                }
                            }
                        } catch (Throwable th9) {
                            file9.delete();
                            throw th9;
                        }
                    }
                }
                break;
        }
    }
}
