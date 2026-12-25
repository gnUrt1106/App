package com.xuannguyen.cmtoppo.ui;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.MutableState;
import androidx.tracing.Trace;
import com.xuannguyen.cmtoppo.BuildConfig;
import com.xuannguyen.cmtoppo.DeviceInfo;
import com.xuannguyen.cmtoppo.MainViewModel$createFlashLaunchCoordinator$2;
import com.xuannguyen.cmtoppo.MainViewModel$jobReconciler$1;
import com.xuannguyen.cmtoppo.core.EncryptedR2Blob;
import com.xuannguyen.cmtoppo.core.EnginePackage;
import com.xuannguyen.cmtoppo.core.EnginePackageKt;
import com.xuannguyen.cmtoppo.core.FlashLaunchCoordinator;
import com.xuannguyen.cmtoppo.core.HistoricalSessionPolicy;
import com.xuannguyen.cmtoppo.core.JobStore;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.RomProfileKt;
import com.xuannguyen.cmtoppo.core.RuntimePackage;
import com.xuannguyen.cmtoppo.core.RuntimePolicy;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.SimUpgrade;
import com.xuannguyen.cmtoppo.core.SupportBundle;
import com.xuannguyen.cmtoppo.core.UeReleaseGroup;
import com.xuannguyen.cmtoppo.core.VivoNvBackup;
import com.xuannguyen.cmtoppo.core.VivoNvBackupReceipt;
import com.xuannguyen.cmtoppo.core.VivoRfOriginVaultCheck;
import com.xuannguyen.cmtoppo.core.VivoSessionLicenseProof;
import com.xuannguyen.cmtoppo.lab.RemoteLabUiKt$RemoteSupportScreen$5$1;
import com.xuannguyen.cmtoppo.service.HttpRequest;
import com.xuannguyen.cmtoppo.service.ServiceClient;
import com.xuannguyen.cmtoppo.service.ServiceReceipt;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.collections.SetsKt;
import kotlin.collections.builders.MapBuilder;
import kotlin.coroutines.Continuation;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.conscrypt.ct.CTConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda16 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ Object f$3;
    public /* synthetic */ Object f$4;
    public /* synthetic */ Object f$5;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda16(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.$r8$classId = b;
        this.f$1 = obj;
        this.f$2 = obj2;
        this.f$3 = obj3;
        this.f$4 = obj4;
        this.f$5 = obj5;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0353  */
    /* JADX WARN: Code duplicated, block: B:127:0x036b  */
    /* JADX WARN: Code duplicated, block: B:129:0x0377  */
    /* JADX WARN: Code duplicated, block: B:161:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:163:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:166:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:170:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:173:0x050a  */
    /* JADX WARN: Code duplicated, block: B:174:0x051b  */
    /* JADX WARN: Code duplicated, block: B:177:0x0523  */
    /* JADX WARN: Code duplicated, block: B:180:0x0565  */
    /* JADX WARN: Code duplicated, block: B:182:0x0590  */
    /* JADX WARN: Code duplicated, block: B:186:0x059c  */
    /* JADX WARN: Code duplicated, block: B:188:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:191:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:196:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:197:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:260:0x07a2  */
    /* JADX WARN: Code duplicated, block: B:261:0x07a7  */
    /* JADX WARN: Code duplicated, block: B:264:0x07af  */
    /* JADX WARN: Code duplicated, block: B:265:0x07c0  */
    /* JADX WARN: Code duplicated, block: B:268:0x07c8  */
    /* JADX WARN: Code duplicated, block: B:269:0x07d5  */
    /* JADX WARN: Code duplicated, block: B:271:0x07e3  */
    /* JADX WARN: Code duplicated, block: B:274:0x07fb  */
    /* JADX WARN: Code duplicated, block: B:277:0x080c  */
    /* JADX WARN: Code duplicated, block: B:278:0x0811  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:282:0x084a A[LOOP:5: B:280:0x0844->B:282:0x084a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:289:0x0896  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:30:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:388:0x04dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:390:0x04c5 A[SYNTHETIC] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws JSONException, IOException {
        Object obj;
        RomProfile romProfileDefaultProfile;
        Object objCreateFailure;
        Set set;
        boolean zContains;
        String str;
        String str2;
        RomProfile romProfile;
        String str3;
        long j;
        long j2;
        RuntimePackage runtimePackage;
        RomProfile romProfile2;
        JSONObject jSONObject;
        Iterator it;
        JSONObject jSONObject2;
        EnginePackage enginePackage;
        String strM;
        Object obj2;
        String strOptString;
        File file;
        File file2;
        File file3;
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                Journey journey = (Journey) this.f$1;
                WorkflowState workflowState = (WorkflowState) this.f$2;
                boolean z = workflowState.completedSession;
                DeviceInfo deviceInfo = workflowState.device;
                RomProfile romProfile3 = workflowState.profile;
                List list = (List) this.f$3;
                Function1 function1 = (Function1) this.f$4;
                Function1 function2 = (Function1) this.f$5;
                Journey journey2 = Journey.Restart;
                if ((journey == journey2 && z && romProfile3.getVivoCnCamera() && deviceInfo.vivoCnCameraInstalled) || ((journey == journey2 && z && romProfile3.getVivoZaloAudio() && Intrinsics.areEqual(deviceInfo.vivoZaloAudioOptimized, Boolean.TRUE)) || UeWorkflowUiKt.isVivoDeepGnssFlow(romProfile3))) {
                    VivoNvBackup vivoNvBackup = VivoNvBackup.INSTANCE;
                    boolean zIsVivoRfOptimizedOnDevice = VivoNvBackup.isVivoRfOptimizedOnDevice(deviceInfo, workflowState.vivoRfAppliedRev, workflowState.vivoHasRfOriginRecord);
                    Iterator it2 = list.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            obj = null;
                            break;
                        }
                        Object next = it2.next();
                        UeReleaseGroup ueReleaseGroup = (UeReleaseGroup) next;
                        if (!UeWorkflowUiKt.isVivoDeepGnssFlow(ueReleaseGroup.getPrimary()) && (!zIsVivoRfOptimizedOnDevice || !ueReleaseGroup.getPrimary().getVivoRfUpgrade())) {
                            if (!deviceInfo.vivoCnCameraInstalled || !ueReleaseGroup.getPrimary().getVivoCnCamera()) {
                                if (!Intrinsics.areEqual(deviceInfo.vivoZaloAudioOptimized, Boolean.TRUE) || !ueReleaseGroup.getPrimary().getVivoZaloAudio()) {
                                    obj = next;
                                    break;
                                }
                            }
                        }
                    }
                    UeReleaseGroup ueReleaseGroup2 = (UeReleaseGroup) obj;
                    if (ueReleaseGroup2 == null) {
                        ueReleaseGroup2 = (UeReleaseGroup) CollectionsKt.firstOrNull(list);
                    }
                    if (ueReleaseGroup2 != null && (romProfileDefaultProfile = ueReleaseGroup2.defaultProfile()) != null) {
                        function1.invoke(new JourneyEvent.PickProfile(romProfileDefaultProfile.hash, romProfileDefaultProfile.id, true));
                        function2.invoke(romProfileDefaultProfile);
                    }
                }
                function1.invoke(new JourneyEvent.ReopenChoice(workflowState));
                return unit;
            case 1:
                File file4 = (File) this.f$1;
                FlashLaunchCoordinator flashLaunchCoordinator = (FlashLaunchCoordinator) this.f$2;
                RomProfile romProfile4 = (RomProfile) this.f$3;
                String str4 = (String) this.f$4;
                String str5 = (String) this.f$5;
                VivoNvBackup vivoNvBackup2 = VivoNvBackup.INSTANCE;
                VivoSessionLicenseProof sessionLicenseProof = VivoNvBackup.readSessionLicenseProof(file4);
                MainViewModel$createFlashLaunchCoordinator$2 mainViewModel$createFlashLaunchCoordinator$2 = flashLaunchCoordinator.vault;
                MainViewModel$jobReconciler$1 mainViewModel$jobReconciler$1 = flashLaunchCoordinator.observer;
                romProfile4.getClass();
                ServiceClient serviceClient = mainViewModel$createFlashLaunchCoordinator$2.this$0.getServiceClient();
                serviceClient.getClass();
                try {
                    if (!romProfile4.getVivoRfUpgrade()) {
                        throw new IllegalArgumentException("VIVO_RF_UPGRADE_REQUIRED");
                    }
                    ServiceReceipt serviceReceipt = ServiceClient.Companion.read(file4);
                    if (serviceReceipt != null) {
                        String str6 = serviceReceipt.orderId;
                        String str7 = !StringsKt.isBlank(str6) ? str6 : null;
                        if (str7 == null) {
                            objCreateFailure = null;
                        } else {
                            JSONObject jSONObjectPut = new JSONObject().put("deviceHash", str4).put("licenseWire", sessionLicenseProof.wire).put("licenseSigB64", sessionLicenseProof.signatureB64);
                            jSONObjectPut.getClass();
                            RuntimePackage runtimePackage2 = romProfile4.runtime;
                            JSONObject jSONObjectPost$app = serviceClient.post$app("vivo/rf-origin-check", jSONObjectPut, runtimePackage2 != null ? runtimePackage2.policy : null);
                            byte[] bArrDecode = Base64.getDecoder().decode(BuildConfig.LICENSE_PUBLIC_KEY);
                            bArrDecode.getClass();
                            String name = file4.getName();
                            name.getClass();
                            objCreateFailure = VivoNvBackup.verifyAndParseRfOriginVaultResponse(jSONObjectPost$app, bArrDecode, str7, name, str4, romProfile4.hash, System.currentTimeMillis() / 1000);
                        }
                    } else {
                        objCreateFailure = null;
                    }
                    if (objCreateFailure instanceof Result.Failure) {
                        objCreateFailure = null;
                    }
                    VivoRfOriginVaultCheck vivoRfOriginVaultCheck = (VivoRfOriginVaultCheck) objCreateFailure;
                    if (vivoRfOriginVaultCheck == null) {
                        return null;
                    }
                    VivoNvBackupReceipt vivoNvBackupReceipt = vivoRfOriginVaultCheck.receipt;
                    if (vivoRfOriginVaultCheck.found) {
                        mainViewModel$jobReconciler$1.onLog("VIVO_RF_FAST_VAULT_HIT backupId=" + (vivoNvBackupReceipt != null ? vivoNvBackupReceipt.backupId : null) + " mode=" + str5);
                        String strTake = vivoNvBackupReceipt != null ? StringsKt.take(8, vivoNvBackupReceipt.backupId) : null;
                        boolean isViLog = java.util.Locale.getDefault().getLanguage().equals("vi");
                        String idPrefix = strTake == null ? "" : strTake;
                        mainViewModel$jobReconciler$1.onVivoRfLiveLog(isViLog ? "✓ Đã xác nhận bản sao lưu gốc NVRAM an toàn trên Vault CMT (#" + idPrefix + ")." : "✓ Confirmed original NVRAM backup safe in CMT Vault (#" + idPrefix + ").");
                    }
                    return vivoRfOriginVaultCheck;
                } catch (Throwable th) {
                    objCreateFailure = ResultKt.createFailure(th);
                }
                break;
            case 2:
                SimUpgrade simUpgrade = JobStore.Companion;
                JSONObject jSONObject3 = (JSONObject) this.f$1;
                File file5 = (File) this.f$2;
                RomProfile romProfile5 = (RomProfile) this.f$3;
                RomProfile romProfile6 = (RomProfile) this.f$4;
                File file6 = (File) this.f$5;
                if (jSONObject3.optBoolean("serverRejectedDraft")) {
                    if (!jSONObject3.isNull("approval")) {
                        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                        return null;
                    }
                    SimUpgrade.requireRejectedDraft(file5, romProfile5, romProfile6);
                }
                boolean zCurrentCn105BeforeOrder = SimUpgrade.currentCn105BeforeOrder(romProfile5, romProfile6);
                byte[] bArr = romProfile6.raw;
                byte[] bArr2 = romProfile5.raw;
                String str8 = romProfile5.hash;
                String str9 = romProfile6.effectiveContractHash;
                String str10 = romProfile6.effectiveContract;
                JSONObject jSONObject4 = romProfile6.dormantSecondaryTrial;
                RuntimePackage runtimePackage3 = romProfile6.runtime;
                String str11 = romProfile6.hash;
                if (!zCurrentCn105BeforeOrder) {
                    if (runtimePackage3 != null) {
                        set = runtimePackage3.repairs;
                    } else {
                        set = null;
                    }
                    if (set == null) {
                        set = EmptySet.INSTANCE;
                    }
                    zContains = set.contains(str8);
                    HistoricalSessionPolicy historicalSessionPolicy = HistoricalSessionPolicy.INSTANCE;
                    HistoricalSessionPolicy.validateParentProfileForTrialUpgrade(romProfile6, str8);
                    if (jSONObject4 != null || Intrinsics.areEqual(file5.getName(), jSONObject4.getString("session"))) {
                        simUpgrade.requirePreloadUpgradeReady(file5, zContains, jSONObject4);
                        if (str8.equals(jSONObject3.getString("from")) || !SimUpgrade.preloadOnlyChange(romProfile5, romProfile6)) {
                            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                        } else {
                            List listListOf = UnsignedKt.listOf((Object[]) new String[]{str8, str11});
                            File file7 = new File(file5, "profile.sha");
                            Charset charset = Charsets.UTF_8;
                            if (listListOf.contains(FilesKt.readText(file7, charset)) && FilesKt.readText(new File(file5, "source.slot"), charset).equals(jSONObject3.getString("slot")) && FilesKt.readText(new File(file5, "data.policy"), charset).equals(jSONObject3.getString("policy"))) {
                                JSONObject jSONObject5 = jSONObject3.getJSONObject("session");
                                if (Intrinsics.areEqual(jSONObject5.getString("id"), file5.getName()) && Intrinsics.areEqual(jSONObject5.getString("profile"), romProfile6.id) && Intrinsics.areEqual(jSONObject5.getString("hash"), str8)) {
                                    String str12 = "session.json";
                                    JSONObject jSONObject6 = new JSONObject(FilesKt.readText(new File(file5, "session.json"), charset));
                                    if (UnsignedKt.listOf((Object[]) new String[]{str8, str11}).contains(jSONObject6.getString("hash"))) {
                                        jSONObject6.put("hash", str8);
                                        if (!Intrinsics.areEqual(jSONObject6.toString(), jSONObject5.toString())) {
                                            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                                        } else if (romProfile6.getKeepLab() && !(romProfile5.getKeepLab() && Intrinsics.areEqual(StringsKt.trim(FilesKt.readText(new File(file5, "executor.protocol"), charset)).toString(), "2") && UnsignedKt.listOf((Object[]) new String[]{romProfile5.effectiveContract, str10}).contains(FilesKt.readText(new File(file5, "effective-contract.json"), charset)) && UnsignedKt.listOf((Object[]) new String[]{romProfile5.effectiveContractHash, str9}).contains(FilesKt.readText(new File(file5, "effective-contract.sha"), charset)))) {
                                            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                                        } else {
                                            if (romProfile6.getLegacyLayoutSession() || !ErrorCode$EnumUnboxingLocalUtility.m725m(file5, "session.request")) {
                                                if (zContains) {
                                                    romProfile = romProfile5;
                                                    File file8 = new File(file5, "users.profile.json");
                                                    str = "users.profile.json";
                                                    Path path = file8.toPath();
                                                    LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
                                                    str2 = "session.request";
                                                    if (!Files.notExists(path, linkOption)) {
                                                        File file9 = new File(file5, ObjectListKt$$ExternalSyntheticOutline0.m("preload-upgrade-before-", str8, "/users.profile.json"));
                                                        str12 = "session.json";
                                                        String strSha256 = Files.isRegularFile(file8.toPath(), linkOption) ? RomProfileKt.sha256(new FileInputStream(file8)) : "";
                                                        if (romProfile6.getPublicOem()) {
                                                            file3 = file8;
                                                            if (Files.isRegularFile(file8.toPath(), linkOption)) {
                                                                str3 = "effective-contract.sha";
                                                                if (file3.length() == bArr.length && strSha256.equals(str11) && Files.isRegularFile(file9.toPath(), linkOption) && file9.length() == bArr2.length && RomProfileKt.sha256(new FileInputStream(file9)).equals(str8)) {
                                                                    if (jSONObject4 != null) {
                                                                        j = 2097153;
                                                                        if (jSONObject4.optInt("schema") != 2 && Intrinsics.areEqual(jSONObject4.optString("session"), "4e0ebb8e-e566-488d-a872-2c817b0a3f15") && Intrinsics.areEqual(jSONObject4.optString("archiveSha256"), "e615f42634d97715b83920b5339e34b55e7bc0884cbc03a436020bde27da4c25")) {
                                                                            List listListOf2 = UnsignedKt.listOf((Object[]) new String[]{"users.before.json", "identity.wire", "identity.sig", "ota.prepare.requested", "ota.before.json", "ota.after.json"});
                                                                            List listListOf3 = UnsignedKt.listOf((Object[]) new Integer[]{0, 999});
                                                                            ArrayList arrayList = new ArrayList();
                                                                            Iterator it3 = listListOf3.iterator();
                                                                            while (it3.hasNext()) {
                                                                                int iIntValue = ((Number) it3.next()).intValue();
                                                                                CollectionsKt__MutableCollectionsKt.addAll(UnsignedKt.listOf((Object[]) new String[]{ObjectListKt$$ExternalSyntheticOutline0.m("users.", iIntValue, ".intent.json"), ObjectListKt$$ExternalSyntheticOutline0.m("users.", iIntValue, ".proof.json")}), arrayList);
                                                                            }
                                                                            j2 = 1;
                                                                            ArrayList arrayListPlus = CollectionsKt.plus((Collection) listListOf2, (Iterable) arrayList);
                                                                            int size = arrayListPlus.size();
                                                                            int i = 0;
                                                                            while (true) {
                                                                                if (i >= size) {
                                                                                    break;
                                                                                }
                                                                                Object obj3 = arrayListPlus.get(i);
                                                                                i++;
                                                                                String str13 = (String) obj3;
                                                                                File file10 = new File(file5, str13);
                                                                                Path path2 = file10.toPath();
                                                                                LinkOption linkOption2 = LinkOption.NOFOLLOW_LINKS;
                                                                                if (!Files.notExists(path2, linkOption2)) {
                                                                                    if (Files.isRegularFile(file10.toPath(), linkOption2)) {
                                                                                        long length = file10.length();
                                                                                        if (1 <= length && length < 2097153) {
                                                                                            ArrayList arrayList2 = arrayListPlus;
                                                                                            Object attribute = Files.getAttribute(file10.toPath(), "unix:nlink", linkOption2);
                                                                                            attribute.getClass();
                                                                                            if (((Number) attribute).intValue() == 1) {
                                                                                                File file11 = new File(file5, ObjectListKt$$ExternalSyntheticOutline0.m("preservation-private/fresh-admission-before/", str13));
                                                                                                if (Files.notExists(file11.toPath(), linkOption2)) {
                                                                                                    SimUpgrade simUpgrade2 = JobStore.Companion;
                                                                                                    SimUpgrade.atomic(file11, FilesKt.readBytes(file10));
                                                                                                }
                                                                                                if (Files.isRegularFile(file11.toPath(), linkOption2) && Arrays.equals(FilesKt.readBytes(file11), FilesKt.readBytes(file10))) {
                                                                                                    Files.delete(file10.toPath());
                                                                                                    arrayListPlus = arrayList2;
                                                                                                } else {
                                                                                                    Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                                                                                }
                                                                            }
                                                                        }
                                                                        if (zContains) {
                                                                            for (String str14 : UnsignedKt.listOf((Object[]) new String[]{"session.plan", "session.sha", "super.before", "resolved-session.json", "sim-session.json", "worker.failure", "worker.first-failure", "status.json"})) {
                                                                                file = new File(file5, str14);
                                                                                if (file.isFile()) {
                                                                                    file2 = new File(file5, ErrorCode$EnumUnboxingLocalUtility.m("preload-upgrade-before-", str8, "/", str14));
                                                                                    if (!file2.exists()) {
                                                                                        SimUpgrade simUpgrade3 = JobStore.Companion;
                                                                                        File parentFile = file2.getParentFile();
                                                                                        parentFile.getClass();
                                                                                        parentFile.mkdirs();
                                                                                        SimUpgrade.atomic(file2, FilesKt.readBytes(file));
                                                                                    }
                                                                                    Files.delete(file.toPath());
                                                                                }
                                                                            }
                                                                        }
                                                                        if (runtimePackage3 != null) {
                                                                            SimUpgrade simUpgrade4 = JobStore.Companion;
                                                                            runtimePackage = runtimePackage3;
                                                                            SimUpgrade.atomic(new File(file5, "runtime-package.json"), runtimePackage.envelope);
                                                                        } else {
                                                                            runtimePackage = runtimePackage3;
                                                                        }
                                                                        if (romProfile6.getKeepLab()) {
                                                                            SimUpgrade simUpgrade5 = JobStore.Companion;
                                                                            File file12 = new File(file5, "effective-contract.json");
                                                                            str10.getClass();
                                                                            SimUpgrade.atomic(file12, str10);
                                                                            File file13 = new File(file5, str3);
                                                                            str9.getClass();
                                                                            SimUpgrade.atomic(file13, str9);
                                                                        }
                                                                        SimUpgrade simUpgrade6 = JobStore.Companion;
                                                                        File file14 = new File(file5, str12);
                                                                        String string = new JSONObject(jSONObject5.toString()).put("hash", str11).toString();
                                                                        string.getClass();
                                                                        SimUpgrade.atomic(file14, string);
                                                                        if (romProfile6.getLegacyLayoutSession()) {
                                                                            File file15 = new File(file5, str2);
                                                                            String string2 = jSONObject.getString("slot");
                                                                            string2.getClass();
                                                                            String string3 = StringsKt.trim(string2).toString();
                                                                            strOptString = jSONObject5.optString("rescueSetupSha256");
                                                                            strOptString.getClass();
                                                                            if (StringsKt.isBlank(strOptString) || strOptString.equals("none")) {
                                                                                jSONObject = jSONObject3;
                                                                                jSONObject = jSONObject3;
                                                                                strOptString = null;
                                                                            }
                                                                            jSONObject = jSONObject3;
                                                                            romProfile2 = romProfile6;
                                                                            SimUpgrade.atomic(file15, SimUpgrade.ultraRequest(string3, romProfile2, file5, strOptString));
                                                                        } else {
                                                                            romProfile2 = romProfile6;
                                                                            jSONObject = jSONObject3;
                                                                        }
                                                                        SimUpgrade.atomic(new File(file5, "profile.sha"), str11);
                                                                        if (romProfile2.getKeepLab() && romProfile2.getPublicOem()) {
                                                                            SimUpgrade.atomic(new File(file5, str), bArr);
                                                                        }
                                                                        if (!jSONObject.getBoolean("ready")) {
                                                                            if (!zContains && romProfile.getPublicOem() && romProfile2.getPublicOem()) {
                                                                                File file16 = new File(file5, "engine-package.json");
                                                                                Path path3 = file16.toPath();
                                                                                LinkOption linkOption3 = LinkOption.NOFOLLOW_LINKS;
                                                                                if (Files.isRegularFile(path3, linkOption3)) {
                                                                                    long length2 = file16.length();
                                                                                    if (j2 > length2 || length2 >= j) {
                                                                                        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                                                                                    } else {
                                                                                        boolean z2 = false;
                                                                                        EnginePackage enginePackage2 = new EnginePackage(new JSONObject(FilesKt.readText(file16, Charsets.UTF_8)), false);
                                                                                        JSONObject payloadFileSpec$app = enginePackage2.getPayloadFileSpec$app();
                                                                                        File file17 = new File(file5, enginePackage2.stagedFileName$app(enginePackage2.getPayloadFileKey$app()));
                                                                                        if (!Files.isRegularFile(file17.toPath(), linkOption3) || file17.length() != payloadFileSpec$app.getLong("bytes")) {
                                                                                            Util$$ExternalSyntheticLambda2.m("Prepared OEM payload missing");
                                                                                        } else if (runtimePackage != null) {
                                                                                            Iterator it4 = runtimePackage.getEnginePackages().iterator();
                                                                                            Object obj4 = null;
                                                                                            while (true) {
                                                                                                it4 = it4;
                                                                                                if (!it4.hasNext()) {
                                                                                                    jSONObject2 = jSONObject;
                                                                                                    Object obj5 = obj4;
                                                                                                    if (!z2) {
                                                                                                        break;
                                                                                                    }
                                                                                                    obj2 = obj5;
                                                                                                    break;
                                                                                                }
                                                                                                Object next2 = it4.next();
                                                                                                boolean z3 = z2;
                                                                                                EnginePackage enginePackage3 = (EnginePackage) next2;
                                                                                                Object obj6 = obj4;
                                                                                                JSONObject payloadFileSpec$app2 = enginePackage3.getPayloadFileSpec$app();
                                                                                                if (enginePackage3.compatibleRepairFor$app(enginePackage2)) {
                                                                                                    jSONObject2 = jSONObject;
                                                                                                    if (Intrinsics.areEqual(enginePackage3.deliveryFormat, enginePackage2.deliveryFormat) && Intrinsics.areEqual(enginePackage3.archive, enginePackage2.archive) && payloadFileSpec$app2.getLong("bytes") == payloadFileSpec$app.getLong("bytes") && Intrinsics.areEqual(payloadFileSpec$app2.getString("sha256"), payloadFileSpec$app.getString("sha256"))) {
                                                                                                        if (!z3) {
                                                                                                            obj4 = next2;
                                                                                                            jSONObject = jSONObject2;
                                                                                                            z2 = true;
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    jSONObject2 = jSONObject;
                                                                                                }
                                                                                                z2 = z3;
                                                                                                obj4 = obj6;
                                                                                                jSONObject = jSONObject2;
                                                                                                obj2 = null;
                                                                                                break;
                                                                                            }
                                                                                            if (obj2 != null) {
                                                                                                EnginePackage enginePackage4 = (EnginePackage) obj2;
                                                                                                File file18 = new File(file5, "preload-upgrade-before-".concat(str8));
                                                                                                file18.mkdirs();
                                                                                                File file19 = new File(file18, "engine-package.json");
                                                                                                if (Files.notExists(file19.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                                                                                                    SimUpgrade simUpgrade7 = JobStore.Companion;
                                                                                                    SimUpgrade.atomic(file19, FilesKt.readBytes(file16));
                                                                                                }
                                                                                                Iterator it5 = (enginePackage4.isRawZip() ? EnginePackageKt.VIVO_RAW_ZIP_SIGNED_INPUTS : SetsKt.minus(SupportBundle.engineInputs)).iterator();
                                                                                                while (true) {
                                                                                                    if (!it5.hasNext()) {
                                                                                                        SimUpgrade simUpgrade8 = JobStore.Companion;
                                                                                                        SimUpgrade.atomic(file16, Trace.encode(enginePackage4.json));
                                                                                                        break;
                                                                                                    }
                                                                                                    String str15 = (String) it5.next();
                                                                                                    File file20 = new File(file5, str15);
                                                                                                    Path path4 = file20.toPath();
                                                                                                    LinkOption linkOption4 = LinkOption.NOFOLLOW_LINKS;
                                                                                                    if (Files.isRegularFile(path4, linkOption4)) {
                                                                                                        File file21 = new File(file18, str15);
                                                                                                        if (Files.notExists(file21.toPath(), linkOption4)) {
                                                                                                            SimUpgrade simUpgrade9 = JobStore.Companion;
                                                                                                            SimUpgrade.atomic(file21, FilesKt.readBytes(file20));
                                                                                                        }
                                                                                                    }
                                                                                                    byte[] bArrDecode2 = Base64.getDecoder().decode(enginePackage4.signedFiles.getString(str15));
                                                                                                    JSONObject jSONObject7 = enginePackage4.files.getJSONObject(str15);
                                                                                                    File file22 = file18;
                                                                                                    Iterator it6 = it5;
                                                                                                    if (bArrDecode2.length == jSONObject7.getLong("bytes") && RomProfileKt.sha256(bArrDecode2).equals(jSONObject7.getString("sha256"))) {
                                                                                                        SimUpgrade simUpgrade10 = JobStore.Companion;
                                                                                                        SimUpgrade.atomic(new File(file5, str15), bArrDecode2);
                                                                                                        file18 = file22;
                                                                                                        it5 = it6;
                                                                                                    } else {
                                                                                                        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                Util$$ExternalSyntheticLambda2.m("Repaired OEM engine package changed payload or route");
                                                                                            }
                                                                                        } else {
                                                                                            Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                                                                                }
                                                                            } else {
                                                                                jSONObject2 = jSONObject;
                                                                            }
                                                                            if (romProfile2.getPublicOem()) {
                                                                                File parentFile2 = file5.getParentFile();
                                                                                parentFile2.getClass();
                                                                                enginePackage = new JobStore(romProfile2, parentFile2).enginePackage(file5);
                                                                            } else {
                                                                                enginePackage = null;
                                                                            }
                                                                            File file23 = new File(file5, "package.ok");
                                                                            if (enginePackage != null) {
                                                                                strM = ErrorCode$EnumUnboxingLocalUtility.m("\n", enginePackage.archive.hash, "\n", enginePackage.approval);
                                                                            } else {
                                                                                strM = "";
                                                                            }
                                                                            SimUpgrade.atomic(file23, str11.concat(strM));
                                                                            jSONObject = jSONObject2;
                                                                        } else {
                                                                            Files.deleteIfExists(new File(file5, "package.ok").toPath());
                                                                        }
                                                                        if (jSONObject.isNull("approval")) {
                                                                            File file24 = new File(file5, "service.json");
                                                                            String string4 = jSONObject.getJSONObject("approval").toString();
                                                                            string4.getClass();
                                                                            SimUpgrade.atomic(file24, string4);
                                                                        } else if (!Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file5, "service.json"), LinkOption.NOFOLLOW_LINKS)) {
                                                                            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                                                                        }
                                                                        it = UnsignedKt.listOf((Object[]) new String[]{"root.requested", "license.wire", "license.sig", "approved", "approval.pending", "wipe.authorized", "dryrun.boot", "probe.boot", "identity", "engine.identity"}).iterator();
                                                                        while (it.hasNext()) {
                                                                            Files.deleteIfExists(new File(file5, (String) it.next()).toPath());
                                                                        }
                                                                        SimUpgrade simUpgrade11 = JobStore.Companion;
                                                                        SimUpgrade.atomic(new File(file5, ObjectListKt$$ExternalSyntheticOutline0.m("preload-upgrade-", str8, ".done")), FilesKt.readBytes(file6));
                                                                        Files.delete(file6.toPath());
                                                                        return Boolean.TRUE;
                                                                    }
                                                                    j = 2097153;
                                                                    j2 = 1;
                                                                    if (zContains) {
                                                                        while (r0.hasNext()) {
                                                                            file = new File(file5, str14);
                                                                            if (file.isFile()) {
                                                                                file2 = new File(file5, ErrorCode$EnumUnboxingLocalUtility.m("preload-upgrade-before-", str8, "/", str14));
                                                                                if (!file2.exists()) {
                                                                                    SimUpgrade simUpgrade12 = JobStore.Companion;
                                                                                    File parentFile3 = file2.getParentFile();
                                                                                    parentFile3.getClass();
                                                                                    parentFile3.mkdirs();
                                                                                    SimUpgrade.atomic(file2, FilesKt.readBytes(file));
                                                                                }
                                                                                Files.delete(file.toPath());
                                                                            }
                                                                        }
                                                                    }
                                                                    if (runtimePackage3 != null) {
                                                                        SimUpgrade simUpgrade13 = JobStore.Companion;
                                                                        runtimePackage = runtimePackage3;
                                                                        SimUpgrade.atomic(new File(file5, "runtime-package.json"), runtimePackage.envelope);
                                                                    } else {
                                                                        runtimePackage = runtimePackage3;
                                                                    }
                                                                    if (romProfile6.getKeepLab()) {
                                                                        SimUpgrade simUpgrade14 = JobStore.Companion;
                                                                        File file110 = new File(file5, "effective-contract.json");
                                                                        str10.getClass();
                                                                        SimUpgrade.atomic(file110, str10);
                                                                        File file111 = new File(file5, str3);
                                                                        str9.getClass();
                                                                        SimUpgrade.atomic(file111, str9);
                                                                    }
                                                                    SimUpgrade simUpgrade15 = JobStore.Companion;
                                                                    File file112 = new File(file5, str12);
                                                                    String string5 = new JSONObject(jSONObject5.toString()).put("hash", str11).toString();
                                                                    string5.getClass();
                                                                    SimUpgrade.atomic(file112, string5);
                                                                    if (romProfile6.getLegacyLayoutSession()) {
                                                                        File file113 = new File(file5, str2);
                                                                        String string6 = jSONObject.getString("slot");
                                                                        string6.getClass();
                                                                        String string7 = StringsKt.trim(string6).toString();
                                                                        strOptString = jSONObject5.optString("rescueSetupSha256");
                                                                        strOptString.getClass();
                                                                        if (StringsKt.isBlank(strOptString)) {
                                                                            jSONObject = jSONObject3;
                                                                            jSONObject = jSONObject3;
                                                                            strOptString = null;
                                                                        } else {
                                                                            jSONObject = jSONObject3;
                                                                            jSONObject = jSONObject3;
                                                                            strOptString = null;
                                                                        }
                                                                        jSONObject = jSONObject3;
                                                                        romProfile2 = romProfile6;
                                                                        SimUpgrade.atomic(file113, SimUpgrade.ultraRequest(string7, romProfile2, file5, strOptString));
                                                                    } else {
                                                                        romProfile2 = romProfile6;
                                                                        jSONObject = jSONObject3;
                                                                    }
                                                                    SimUpgrade.atomic(new File(file5, "profile.sha"), str11);
                                                                    if (romProfile2.getKeepLab()) {
                                                                        SimUpgrade.atomic(new File(file5, str), bArr);
                                                                    }
                                                                    if (!jSONObject.getBoolean("ready")) {
                                                                        Files.deleteIfExists(new File(file5, "package.ok").toPath());
                                                                    } else if (!zContains) {
                                                                        jSONObject2 = jSONObject;
                                                                        if (romProfile2.getPublicOem()) {
                                                                            File parentFile4 = file5.getParentFile();
                                                                            parentFile4.getClass();
                                                                            enginePackage = new JobStore(romProfile2, parentFile4).enginePackage(file5);
                                                                        } else {
                                                                            enginePackage = null;
                                                                        }
                                                                        File file25 = new File(file5, "package.ok");
                                                                        if (enginePackage != null) {
                                                                            strM = ErrorCode$EnumUnboxingLocalUtility.m("\n", enginePackage.archive.hash, "\n", enginePackage.approval);
                                                                        } else {
                                                                            strM = "";
                                                                        }
                                                                        SimUpgrade.atomic(file25, str11.concat(strM));
                                                                        jSONObject = jSONObject2;
                                                                    } else {
                                                                        jSONObject2 = jSONObject;
                                                                        if (romProfile2.getPublicOem()) {
                                                                            File parentFile5 = file5.getParentFile();
                                                                            parentFile5.getClass();
                                                                            enginePackage = new JobStore(romProfile2, parentFile5).enginePackage(file5);
                                                                        } else {
                                                                            enginePackage = null;
                                                                        }
                                                                        File file26 = new File(file5, "package.ok");
                                                                        if (enginePackage != null) {
                                                                            strM = ErrorCode$EnumUnboxingLocalUtility.m("\n", enginePackage.archive.hash, "\n", enginePackage.approval);
                                                                        } else {
                                                                            strM = "";
                                                                        }
                                                                        SimUpgrade.atomic(file26, str11.concat(strM));
                                                                        jSONObject = jSONObject2;
                                                                    }
                                                                    if (jSONObject.isNull("approval")) {
                                                                        File file27 = new File(file5, "service.json");
                                                                        String string8 = jSONObject.getJSONObject("approval").toString();
                                                                        string8.getClass();
                                                                        SimUpgrade.atomic(file27, string8);
                                                                    } else if (!Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file5, "service.json"), LinkOption.NOFOLLOW_LINKS)) {
                                                                        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                                                                    }
                                                                    it = UnsignedKt.listOf((Object[]) new String[]{"root.requested", "license.wire", "license.sig", "approved", "approval.pending", "wipe.authorized", "dryrun.boot", "probe.boot", "identity", "engine.identity"}).iterator();
                                                                    while (it.hasNext()) {
                                                                        Files.deleteIfExists(new File(file5, (String) it.next()).toPath());
                                                                    }
                                                                    SimUpgrade simUpgrade16 = JobStore.Companion;
                                                                    SimUpgrade.atomic(new File(file5, ObjectListKt$$ExternalSyntheticOutline0.m("preload-upgrade-", str8, ".done")), FilesKt.readBytes(file6));
                                                                    Files.delete(file6.toPath());
                                                                    return Boolean.TRUE;
                                                                }
                                                            }
                                                            if (!Files.isRegularFile(file3.toPath(), linkOption) && file3.length() == bArr2.length && strSha256.equals(str8)) {
                                                                if (Files.notExists(file9.toPath(), linkOption)) {
                                                                    SimUpgrade.atomic(file9, bArr2);
                                                                }
                                                                if (Files.isRegularFile(file9.toPath(), linkOption) && file9.length() == file3.length() && RomProfileKt.sha256(new FileInputStream(file9)).equals(str8)) {
                                                                    Files.delete(file3.toPath());
                                                                    if (jSONObject4 != null) {
                                                                        j = 2097153;
                                                                        if (jSONObject4.optInt("schema") != 2) {
                                                                        }
                                                                    } else {
                                                                        j = 2097153;
                                                                    }
                                                                    j2 = 1;
                                                                    if (zContains) {
                                                                        while (r0.hasNext()) {
                                                                            file = new File(file5, str14);
                                                                            if (file.isFile()) {
                                                                                file2 = new File(file5, ErrorCode$EnumUnboxingLocalUtility.m("preload-upgrade-before-", str8, "/", str14));
                                                                                if (!file2.exists()) {
                                                                                    SimUpgrade simUpgrade17 = JobStore.Companion;
                                                                                    File parentFile6 = file2.getParentFile();
                                                                                    parentFile6.getClass();
                                                                                    parentFile6.mkdirs();
                                                                                    SimUpgrade.atomic(file2, FilesKt.readBytes(file));
                                                                                }
                                                                                Files.delete(file.toPath());
                                                                            }
                                                                        }
                                                                    }
                                                                    if (runtimePackage3 != null) {
                                                                        SimUpgrade simUpgrade18 = JobStore.Companion;
                                                                        runtimePackage = runtimePackage3;
                                                                        SimUpgrade.atomic(new File(file5, "runtime-package.json"), runtimePackage.envelope);
                                                                    } else {
                                                                        runtimePackage = runtimePackage3;
                                                                    }
                                                                    if (romProfile6.getKeepLab()) {
                                                                        SimUpgrade simUpgrade19 = JobStore.Companion;
                                                                        File file114 = new File(file5, "effective-contract.json");
                                                                        str10.getClass();
                                                                        SimUpgrade.atomic(file114, str10);
                                                                        File file115 = new File(file5, str3);
                                                                        str9.getClass();
                                                                        SimUpgrade.atomic(file115, str9);
                                                                    }
                                                                    SimUpgrade simUpgrade110 = JobStore.Companion;
                                                                    File file116 = new File(file5, str12);
                                                                    String string9 = new JSONObject(jSONObject5.toString()).put("hash", str11).toString();
                                                                    string9.getClass();
                                                                    SimUpgrade.atomic(file116, string9);
                                                                    if (romProfile6.getLegacyLayoutSession()) {
                                                                        File file117 = new File(file5, str2);
                                                                        String string10 = jSONObject.getString("slot");
                                                                        string10.getClass();
                                                                        String string11 = StringsKt.trim(string10).toString();
                                                                        strOptString = jSONObject5.optString("rescueSetupSha256");
                                                                        strOptString.getClass();
                                                                        if (StringsKt.isBlank(strOptString)) {
                                                                            jSONObject = jSONObject3;
                                                                            jSONObject = jSONObject3;
                                                                            strOptString = null;
                                                                        } else {
                                                                            jSONObject = jSONObject3;
                                                                            jSONObject = jSONObject3;
                                                                            strOptString = null;
                                                                        }
                                                                        jSONObject = jSONObject3;
                                                                        romProfile2 = romProfile6;
                                                                        SimUpgrade.atomic(file117, SimUpgrade.ultraRequest(string11, romProfile2, file5, strOptString));
                                                                    } else {
                                                                        romProfile2 = romProfile6;
                                                                        jSONObject = jSONObject3;
                                                                    }
                                                                    SimUpgrade.atomic(new File(file5, "profile.sha"), str11);
                                                                    if (romProfile2.getKeepLab()) {
                                                                        SimUpgrade.atomic(new File(file5, str), bArr);
                                                                    }
                                                                    if (!jSONObject.getBoolean("ready")) {
                                                                        Files.deleteIfExists(new File(file5, "package.ok").toPath());
                                                                    } else if (!zContains) {
                                                                        jSONObject2 = jSONObject;
                                                                        if (romProfile2.getPublicOem()) {
                                                                            File parentFile7 = file5.getParentFile();
                                                                            parentFile7.getClass();
                                                                            enginePackage = new JobStore(romProfile2, parentFile7).enginePackage(file5);
                                                                        } else {
                                                                            enginePackage = null;
                                                                        }
                                                                        File file28 = new File(file5, "package.ok");
                                                                        if (enginePackage != null) {
                                                                            strM = ErrorCode$EnumUnboxingLocalUtility.m("\n", enginePackage.archive.hash, "\n", enginePackage.approval);
                                                                        } else {
                                                                            strM = "";
                                                                        }
                                                                        SimUpgrade.atomic(file28, str11.concat(strM));
                                                                        jSONObject = jSONObject2;
                                                                    } else {
                                                                        jSONObject2 = jSONObject;
                                                                        if (romProfile2.getPublicOem()) {
                                                                            File parentFile8 = file5.getParentFile();
                                                                            parentFile8.getClass();
                                                                            enginePackage = new JobStore(romProfile2, parentFile8).enginePackage(file5);
                                                                        } else {
                                                                            enginePackage = null;
                                                                        }
                                                                        File file29 = new File(file5, "package.ok");
                                                                        if (enginePackage != null) {
                                                                            strM = ErrorCode$EnumUnboxingLocalUtility.m("\n", enginePackage.archive.hash, "\n", enginePackage.approval);
                                                                        } else {
                                                                            strM = "";
                                                                        }
                                                                        SimUpgrade.atomic(file29, str11.concat(strM));
                                                                        jSONObject = jSONObject2;
                                                                    }
                                                                    if (jSONObject.isNull("approval")) {
                                                                        File file210 = new File(file5, "service.json");
                                                                        String string12 = jSONObject.getJSONObject("approval").toString();
                                                                        string12.getClass();
                                                                        SimUpgrade.atomic(file210, string12);
                                                                    } else if (!Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file5, "service.json"), LinkOption.NOFOLLOW_LINKS)) {
                                                                        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                                                                    }
                                                                    it = UnsignedKt.listOf((Object[]) new String[]{"root.requested", "license.wire", "license.sig", "approved", "approval.pending", "wipe.authorized", "dryrun.boot", "probe.boot", "identity", "engine.identity"}).iterator();
                                                                    while (it.hasNext()) {
                                                                        Files.deleteIfExists(new File(file5, (String) it.next()).toPath());
                                                                    }
                                                                    SimUpgrade simUpgrade111 = JobStore.Companion;
                                                                    SimUpgrade.atomic(new File(file5, ObjectListKt$$ExternalSyntheticOutline0.m("preload-upgrade-", str8, ".done")), FilesKt.readBytes(file6));
                                                                    Files.delete(file6.toPath());
                                                                    return Boolean.TRUE;
                                                                }
                                                                Util$$ExternalSyntheticLambda2.m("Staged user profile backup changed");
                                                            } else {
                                                                Util$$ExternalSyntheticLambda2.m("Staged user profile changed");
                                                            }
                                                        } else {
                                                            file3 = file8;
                                                        }
                                                        str3 = "effective-contract.sha";
                                                        if (!Files.isRegularFile(file3.toPath(), linkOption)) {
                                                            Util$$ExternalSyntheticLambda2.m("Staged user profile changed");
                                                        } else {
                                                            Util$$ExternalSyntheticLambda2.m("Staged user profile changed");
                                                        }
                                                    }
                                                } else {
                                                    str = "users.profile.json";
                                                    str2 = "session.request";
                                                    romProfile = romProfile5;
                                                }
                                                str3 = "effective-contract.sha";
                                                if (jSONObject4 != null) {
                                                    j = 2097153;
                                                    if (jSONObject4.optInt("schema") != 2) {
                                                    }
                                                } else {
                                                    j = 2097153;
                                                }
                                                j2 = 1;
                                                if (zContains) {
                                                    while (r0.hasNext()) {
                                                        file = new File(file5, str14);
                                                        if (file.isFile()) {
                                                            file2 = new File(file5, ErrorCode$EnumUnboxingLocalUtility.m("preload-upgrade-before-", str8, "/", str14));
                                                            if (!file2.exists()) {
                                                                SimUpgrade simUpgrade112 = JobStore.Companion;
                                                                File parentFile9 = file2.getParentFile();
                                                                parentFile9.getClass();
                                                                parentFile9.mkdirs();
                                                                SimUpgrade.atomic(file2, FilesKt.readBytes(file));
                                                            }
                                                            Files.delete(file.toPath());
                                                        }
                                                    }
                                                }
                                                if (runtimePackage3 != null) {
                                                    SimUpgrade simUpgrade113 = JobStore.Companion;
                                                    runtimePackage = runtimePackage3;
                                                    SimUpgrade.atomic(new File(file5, "runtime-package.json"), runtimePackage.envelope);
                                                } else {
                                                    runtimePackage = runtimePackage3;
                                                }
                                                if (romProfile6.getKeepLab()) {
                                                    SimUpgrade simUpgrade114 = JobStore.Companion;
                                                    File file118 = new File(file5, "effective-contract.json");
                                                    str10.getClass();
                                                    SimUpgrade.atomic(file118, str10);
                                                    File file119 = new File(file5, str3);
                                                    str9.getClass();
                                                    SimUpgrade.atomic(file119, str9);
                                                }
                                                SimUpgrade simUpgrade115 = JobStore.Companion;
                                                File file1110 = new File(file5, str12);
                                                String string13 = new JSONObject(jSONObject5.toString()).put("hash", str11).toString();
                                                string13.getClass();
                                                SimUpgrade.atomic(file1110, string13);
                                                if (romProfile6.getLegacyLayoutSession()) {
                                                    File file1111 = new File(file5, str2);
                                                    String string14 = jSONObject.getString("slot");
                                                    string14.getClass();
                                                    String string15 = StringsKt.trim(string14).toString();
                                                    strOptString = jSONObject5.optString("rescueSetupSha256");
                                                    strOptString.getClass();
                                                    if (StringsKt.isBlank(strOptString)) {
                                                        jSONObject = jSONObject3;
                                                        jSONObject = jSONObject3;
                                                        strOptString = null;
                                                    } else {
                                                        jSONObject = jSONObject3;
                                                        jSONObject = jSONObject3;
                                                        strOptString = null;
                                                    }
                                                    jSONObject = jSONObject3;
                                                    romProfile2 = romProfile6;
                                                    SimUpgrade.atomic(file1111, SimUpgrade.ultraRequest(string15, romProfile2, file5, strOptString));
                                                } else {
                                                    romProfile2 = romProfile6;
                                                    jSONObject = jSONObject3;
                                                }
                                                SimUpgrade.atomic(new File(file5, "profile.sha"), str11);
                                                if (romProfile2.getKeepLab()) {
                                                    SimUpgrade.atomic(new File(file5, str), bArr);
                                                }
                                                if (!jSONObject.getBoolean("ready")) {
                                                    Files.deleteIfExists(new File(file5, "package.ok").toPath());
                                                } else if (!zContains) {
                                                    jSONObject2 = jSONObject;
                                                    if (romProfile2.getPublicOem()) {
                                                        File parentFile10 = file5.getParentFile();
                                                        parentFile10.getClass();
                                                        enginePackage = new JobStore(romProfile2, parentFile10).enginePackage(file5);
                                                    } else {
                                                        enginePackage = null;
                                                    }
                                                    File file211 = new File(file5, "package.ok");
                                                    if (enginePackage != null) {
                                                        strM = ErrorCode$EnumUnboxingLocalUtility.m("\n", enginePackage.archive.hash, "\n", enginePackage.approval);
                                                    } else {
                                                        strM = "";
                                                    }
                                                    SimUpgrade.atomic(file211, str11.concat(strM));
                                                    jSONObject = jSONObject2;
                                                } else {
                                                    jSONObject2 = jSONObject;
                                                    if (romProfile2.getPublicOem()) {
                                                        File parentFile11 = file5.getParentFile();
                                                        parentFile11.getClass();
                                                        enginePackage = new JobStore(romProfile2, parentFile11).enginePackage(file5);
                                                    } else {
                                                        enginePackage = null;
                                                    }
                                                    File file212 = new File(file5, "package.ok");
                                                    if (enginePackage != null) {
                                                        strM = ErrorCode$EnumUnboxingLocalUtility.m("\n", enginePackage.archive.hash, "\n", enginePackage.approval);
                                                    } else {
                                                        strM = "";
                                                    }
                                                    SimUpgrade.atomic(file212, str11.concat(strM));
                                                    jSONObject = jSONObject2;
                                                }
                                                if (jSONObject.isNull("approval")) {
                                                    File file213 = new File(file5, "service.json");
                                                    String string16 = jSONObject.getJSONObject("approval").toString();
                                                    string16.getClass();
                                                    SimUpgrade.atomic(file213, string16);
                                                } else if (!Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file5, "service.json"), LinkOption.NOFOLLOW_LINKS)) {
                                                    Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                                                }
                                                it = UnsignedKt.listOf((Object[]) new String[]{"root.requested", "license.wire", "license.sig", "approved", "approval.pending", "wipe.authorized", "dryrun.boot", "probe.boot", "identity", "engine.identity"}).iterator();
                                                while (it.hasNext()) {
                                                    Files.deleteIfExists(new File(file5, (String) it.next()).toPath());
                                                }
                                                SimUpgrade simUpgrade116 = JobStore.Companion;
                                                SimUpgrade.atomic(new File(file5, ObjectListKt$$ExternalSyntheticOutline0.m("preload-upgrade-", str8, ".done")), FilesKt.readBytes(file6));
                                                Files.delete(file6.toPath());
                                                return Boolean.TRUE;
                                            }
                                            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                                        }
                                    } else {
                                        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                                    }
                                } else {
                                    Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                                }
                            } else {
                                Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                            }
                        }
                    } else {
                        Util$$ExternalSyntheticLambda2.m("CMT_DORMANT_WRONG_SESSION");
                    }
                } else if (jSONObject3.isNull("approval")) {
                    SimUpgrade.requireNoOrder(file5);
                    if (runtimePackage3 != null) {
                        set = runtimePackage3.repairs;
                    } else {
                        set = null;
                    }
                    if (set == null) {
                        set = EmptySet.INSTANCE;
                    }
                    zContains = set.contains(str8);
                    HistoricalSessionPolicy historicalSessionPolicy2 = HistoricalSessionPolicy.INSTANCE;
                    HistoricalSessionPolicy.validateParentProfileForTrialUpgrade(romProfile6, str8);
                    if (jSONObject4 != null) {
                    }
                    simUpgrade.requirePreloadUpgradeReady(file5, zContains, jSONObject4);
                    if (str8.equals(jSONObject3.getString("from"))) {
                        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                    } else {
                        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                    }
                } else {
                    Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                }
                return null;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                String str16 = (String) this.f$1;
                MapBuilder mapBuilder = (MapBuilder) this.f$2;
                EncryptedR2Blob encryptedR2Blob = (EncryptedR2Blob) this.f$3;
                String str17 = (String) this.f$4;
                RuntimePolicy runtimePolicy = (RuntimePolicy) this.f$5;
                return new HttpRequest(str16, "PUT", mapBuilder, encryptedR2Blob.cipherBytes, str17, runtimePolicy != null ? runtimePolicy.apiConnectMs : 15000, 60000, 90000, true);
            default:
                CoroutineScope coroutineScope = (CoroutineScope) this.f$1;
                MutableState mutableState = (MutableState) this.f$2;
                MutableState mutableState2 = (MutableState) this.f$3;
                Context context = (Context) this.f$4;
                Bitmap bitmap = (Bitmap) this.f$5;
                mutableState.setValue(Boolean.TRUE);
                mutableState2.setValue(null);
                DelayKt.launch$default(coroutineScope, null, new RemoteLabUiKt$RemoteSupportScreen$5$1(context, bitmap, mutableState2, mutableState, (Continuation) null), 3);
                return unit;
        }
    }

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda16(byte b) {
        this.$r8$classId = b;
    }
}
