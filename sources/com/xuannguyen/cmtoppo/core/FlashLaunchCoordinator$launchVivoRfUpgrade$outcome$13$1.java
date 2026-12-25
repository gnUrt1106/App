package com.xuannguyen.cmtoppo.core;

import androidx.compose.animation.core.MutatorMutex$mutate$2;
import androidx.compose.material3.IconKt$$ExternalSyntheticLambda1;
import com.xuannguyen.cmtoppo.DeviceInfo;
import com.xuannguyen.cmtoppo.MainViewModel;
import com.xuannguyen.cmtoppo.MainViewModel$$ExternalSyntheticLambda26;
import com.xuannguyen.cmtoppo.MainViewModel$createFlashLaunchCoordinator$2;
import com.xuannguyen.cmtoppo.service.ServiceClient;
import java.io.File;
import java.io.Serializable;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.UnsignedKt;
import kotlin.collections.AbstractMap$$ExternalSyntheticLambda0;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.DelayKt;
import okhttp3.Dispatcher;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1 {
    public final /* synthetic */ InstallCompletion.VivoRfUpgradeEvidence $baselineEv;
    public final /* synthetic */ Dispatcher $bridge;
    public final /* synthetic */ DeviceInfo $info;
    public final /* synthetic */ File $j;
    public final /* synthetic */ File $localDiagFile;
    public final /* synthetic */ RomProfile $profile;
    public final /* synthetic */ VivoRfLaunchSpec $rfSpec;
    public final /* synthetic */ FlashLaunchCoordinator this$0;

    public FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1(Dispatcher dispatcher, FlashLaunchCoordinator flashLaunchCoordinator, VivoRfLaunchSpec vivoRfLaunchSpec, File file, File file2, DeviceInfo deviceInfo, InstallCompletion.VivoRfUpgradeEvidence vivoRfUpgradeEvidence, RomProfile romProfile) {
        this.$bridge = dispatcher;
        this.this$0 = flashLaunchCoordinator;
        this.$rfSpec = vivoRfLaunchSpec;
        this.$j = file;
        this.$localDiagFile = file2;
        this.$info = deviceInfo;
        this.$baselineEv = vivoRfUpgradeEvidence;
        this.$profile = romProfile;
    }

    /* JADX WARN: Code duplicated, block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0178  */
    /* JADX WARN: Code duplicated, block: B:75:0x017f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0181 A[Catch: all -> 0x00a4, TryCatch #2 {all -> 0x00a4, blocks: (B:70:0x0174, B:73:0x0179, B:76:0x0181, B:80:0x0189, B:81:0x0196, B:83:0x01cb, B:69:0x0170, B:45:0x00f3, B:47:0x00f9, B:49:0x0103, B:54:0x0111, B:60:0x0123, B:44:0x00ef, B:25:0x008b, B:35:0x00a9, B:29:0x009c, B:57:0x0118, B:26:0x0097), top: B:96:0x002b, inners: #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0187  */
    /* JADX WARN: Code duplicated, block: B:79:0x0188  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:85:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:90:0x01dc  */
    public final Serializable captureFreshDiagnosticSnapshot(boolean z, ContinuationImpl continuationImpl) throws Throwable {
        FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1 flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;
        Serializable serializableCreateFailure;
        File file;
        File file2;
        DeviceInfo deviceInfo;
        VivoRfLaunchSpec vivoRfLaunchSpec;
        InstallCompletion.VivoRfUpgradeEvidence vivoRfUpgradeEvidence;
        Dispatcher dispatcher;
        RomProfile romProfile;
        int i;
        Dispatcher dispatcher2;
        RomProfile romProfile2;
        DeviceInfo deviceInfo2;
        String str;
        File file3;
        String str2;
        File file4;
        InstallCompletion.VivoRfUpgradeEvidence vivoRfUpgradeEvidence2;
        VivoRfLaunchSpec vivoRfLaunchSpec2;
        SimUpgrade simUpgrade;
        String string;
        Object objCreateFailure;
        String str3;
        VivoRfPostbootResult vivoRfPostbootResult;
        String boundedText;
        File parentFile;
        boolean z2 = z;
        if (continuationImpl instanceof FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1) {
            flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1 = (FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1) continuationImpl;
            int i2 = flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.label = i2 - Integer.MIN_VALUE;
            } else {
                flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1 = new FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1(this, continuationImpl);
            }
        } else {
            flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1 = new FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1(this, continuationImpl);
        }
        Object objCall = flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.label;
        try {
            try {
                if (i3 == 0) {
                    ResultKt.throwOnFailure(objCall);
                    file = this.$j;
                    file2 = this.$localDiagFile;
                    deviceInfo = this.$info;
                    vivoRfLaunchSpec = this.$rfSpec;
                    vivoRfUpgradeEvidence = this.$baselineEv;
                    Dispatcher dispatcher3 = this.$bridge;
                    RomProfile romProfile3 = this.$profile;
                    File file5 = new File(file, "vivo-rf-request.json");
                    try {
                        new File(file, "vivo-rf-diag-report.json").delete();
                    } catch (Throwable th) {
                        ResultKt.createFailure(th);
                    }
                    String str4 = z2 ? "{\"mode\":\"diagnose\",\"quick_tcp_speed\":true}\n" : "{\"mode\":\"diagnose\"}\n";
                    SimUpgrade simUpgrade2 = JobStore.Companion;
                    SimUpgrade.atomic(file5, str4);
                    try {
                        MainViewModel$$ExternalSyntheticLambda26 mainViewModel$$ExternalSyntheticLambda26 = new MainViewModel$$ExternalSyntheticLambda26((byte) 24);
                        mainViewModel$$ExternalSyntheticLambda26.f$0 = file;
                        VarHandle.storeStoreFence();
                        flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.L$0 = file;
                        flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.L$1 = file2;
                        flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.L$2 = deviceInfo;
                        flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.L$3 = vivoRfLaunchSpec;
                        flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.L$4 = vivoRfUpgradeEvidence;
                        flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.L$5 = dispatcher3;
                        flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.L$6 = romProfile3;
                        flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.L$7 = this;
                        flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.L$9 = null;
                        flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.L$11 = null;
                        flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.Z$0 = z2;
                        flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.I$0 = 0;
                        flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.label = 1;
                        objCall = dispatcher3.call(mainViewModel$$ExternalSyntheticLambda26, flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1);
                        if (objCall != coroutineSingletons) {
                            dispatcher = dispatcher3;
                            romProfile = romProfile3;
                            i = 0;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        dispatcher = dispatcher3;
                        romProfile = romProfile3;
                        i = 0;
                        ResultKt.createFailure(th);
                    }
                    return coroutineSingletons;
                }
                if (i3 != 1) {
                    if (i3 != 2) {
                        Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    simUpgrade = flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.L$11;
                    str2 = flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.L$9;
                    vivoRfUpgradeEvidence2 = flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.L$4;
                    vivoRfLaunchSpec2 = flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.L$3;
                    deviceInfo2 = flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.L$2;
                    file4 = flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.L$1;
                    file3 = flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.L$0;
                    try {
                        ResultKt.throwOnFailure(objCall);
                        str2 = str2;
                        objCall.getClass();
                        simUpgrade.getClass();
                        objCreateFailure = SimUpgrade.fromJson((String) objCall);
                        str3 = str2;
                    } catch (Throwable th3) {
                        th = th3;
                        objCreateFailure = ResultKt.createFailure(th);
                        str3 = str2;
                    }
                    if (objCreateFailure instanceof Result.Failure) {
                        objCreateFailure = null;
                    }
                    vivoRfPostbootResult = (VivoRfPostbootResult) objCreateFailure;
                    boundedText = str3;
                    if (vivoRfPostbootResult != null) {
                        if (str3 == null) {
                            parentFile = file4.getParentFile();
                            if (parentFile == null) {
                                file3 = parentFile;
                            }
                            String name = file4.getName();
                            name.getClass();
                            boundedText = TuplesKt.readBoundedText(file3, name, 24576);
                        }
                        Regex regex = VivoRfPostbootVerifier.VOICE_REG_RE;
                        String str5 = deviceInfo2.projectId;
                        String str6 = deviceInfo2.version;
                        String str7 = deviceInfo2.bootHardware;
                        String str8 = deviceInfo2.baseband;
                        List list = VivoRfDoctorSessionRunner.HEARTBEATS;
                        serializableCreateFailure = VivoRfPostbootVerifier.buildDiagnosticSnapshotJson(boundedText, vivoRfPostbootResult, str5, str6, str7, str8, UnsignedKt.resolveUVersionActive$app(boundedText, str6, deviceInfo2.vivoSysUVersion, ((Number) vivoRfLaunchSpec2.currentAppliedRev.invoke()).intValue(), deviceInfo2.vivoRfAolMipc), vivoRfUpgradeEvidence2.n41FallbackApplied);
                    } else if (str3 != null || StringsKt.isBlank(str3)) {
                        serializableCreateFailure = str3;
                        serializableCreateFailure = null;
                    }
                    serializableCreateFailure = str3;
                    if (serializableCreateFailure instanceof Result.Failure) {
                        return null;
                    }
                    return serializableCreateFailure;
                }
                i = flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.I$0;
                z2 = flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.Z$0;
                romProfile = flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.L$6;
                dispatcher = flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.L$5;
                vivoRfUpgradeEvidence = flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.L$4;
                vivoRfLaunchSpec = flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.L$3;
                deviceInfo = flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.L$2;
                file2 = flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.L$1;
                file = flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.L$0;
                try {
                    ResultKt.throwOnFailure(objCall);
                } catch (Throwable th4) {
                    th = th4;
                    ResultKt.createFailure(th);
                }
                SimUpgrade simUpgrade3 = VivoRfPostbootResult.Companion;
                AbstractMap$$ExternalSyntheticLambda0 abstractMap$$ExternalSyntheticLambda0 = new AbstractMap$$ExternalSyntheticLambda0((byte) 7);
                abstractMap$$ExternalSyntheticLambda0.f$0 = romProfile2;
                VarHandle.storeStoreFence();
                flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.L$0 = file;
                flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.L$1 = file2;
                flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.L$2 = deviceInfo2;
                flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.L$3 = vivoRfLaunchSpec;
                flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.L$4 = vivoRfUpgradeEvidence;
                flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.L$5 = null;
                flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.L$6 = null;
                flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.L$7 = null;
                flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.L$9 = str;
                flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.L$11 = simUpgrade3;
                flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.Z$0 = z2;
                flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.I$0 = i;
                flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1.label = 2;
                Object objCall2 = dispatcher2.call(abstractMap$$ExternalSyntheticLambda0, flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1);
                if (objCall2 != coroutineSingletons) {
                    simUpgrade = simUpgrade3;
                    objCall = objCall2;
                    file3 = file;
                    str2 = str;
                    file4 = file2;
                    vivoRfUpgradeEvidence2 = vivoRfUpgradeEvidence;
                    vivoRfLaunchSpec2 = vivoRfLaunchSpec;
                    objCall.getClass();
                    simUpgrade.getClass();
                    objCreateFailure = SimUpgrade.fromJson((String) objCall);
                    str3 = str2;
                    if (objCreateFailure instanceof Result.Failure) {
                        objCreateFailure = null;
                    }
                    vivoRfPostbootResult = (VivoRfPostbootResult) objCreateFailure;
                    boundedText = str3;
                    if (vivoRfPostbootResult != null) {
                        if (str3 == null) {
                            parentFile = file4.getParentFile();
                            if (parentFile == null) {
                                file3 = parentFile;
                            }
                            String name2 = file4.getName();
                            name2.getClass();
                            boundedText = TuplesKt.readBoundedText(file3, name2, 24576);
                        }
                        Regex regex2 = VivoRfPostbootVerifier.VOICE_REG_RE;
                        String str9 = deviceInfo2.projectId;
                        String str10 = deviceInfo2.version;
                        String str11 = deviceInfo2.bootHardware;
                        String str12 = deviceInfo2.baseband;
                        List list2 = VivoRfDoctorSessionRunner.HEARTBEATS;
                        serializableCreateFailure = VivoRfPostbootVerifier.buildDiagnosticSnapshotJson(boundedText, vivoRfPostbootResult, str9, str10, str11, str12, UnsignedKt.resolveUVersionActive$app(boundedText, str10, deviceInfo2.vivoSysUVersion, ((Number) vivoRfLaunchSpec2.currentAppliedRev.invoke()).intValue(), deviceInfo2.vivoRfAolMipc), vivoRfUpgradeEvidence2.n41FallbackApplied);
                    } else if (str3 != null) {
                        serializableCreateFailure = str3;
                        serializableCreateFailure = null;
                    } else {
                        serializableCreateFailure = str3;
                        serializableCreateFailure = null;
                    }
                    serializableCreateFailure = str3;
                    if (serializableCreateFailure instanceof Result.Failure) {
                        return null;
                    }
                    return serializableCreateFailure;
                }
                return coroutineSingletons;
            } catch (Throwable th5) {
                th = th5;
                file3 = file;
                str2 = str;
                file4 = file2;
                vivoRfUpgradeEvidence2 = vivoRfUpgradeEvidence;
                vivoRfLaunchSpec2 = vivoRfLaunchSpec;
                objCreateFailure = ResultKt.createFailure(th);
                str3 = str2;
            }
            dispatcher2 = dispatcher;
            romProfile2 = romProfile;
            deviceInfo2 = deviceInfo;
            String boundedText2 = TuplesKt.readBoundedText(file, "vivo-rf-diag-report.json", 24576);
            str = (boundedText2 == null || (string = StringsKt.trim(boundedText2).toString()) == null || !StringsKt__StringsJVMKt.startsWith(string, "{", false)) ? null : string;
            if (str != null && !StringsKt.isBlank(str)) {
                try {
                    SimUpgrade simUpgrade4 = JobStore.Companion;
                    SimUpgrade.atomic(file2, str.concat("\n"));
                } catch (Throwable th6) {
                    ResultKt.createFailure(th6);
                }
            }
        } catch (Throwable th7) {
            serializableCreateFailure = ResultKt.createFailure(th7);
        }
    }

    public final void onAiUiUpdate(VivoRfAiUiUpdate vivoRfAiUiUpdate) {
        this.this$0.observer.onVivoRfAiStateChanged(vivoRfAiUiUpdate);
    }

    public final void onLiveLog(String str) throws JSONException {
        str.getClass();
        this.this$0.observer.onVivoRfLiveLog(str);
    }

    public final VivoRfDiagnosisPollResult pollDiagnosisStatus(String str, String str2) {
        str.getClass();
        MainViewModel$createFlashLaunchCoordinator$2 mainViewModel$createFlashLaunchCoordinator$2 = this.this$0.vault;
        VivoRfDiagnosisPollResult vivoRfDiagnosisPollResultPollVivoRfDiagnosisStatus = mainViewModel$createFlashLaunchCoordinator$2.this$0.getServiceClient().pollVivoRfDiagnosisStatus(str, str2);
        if (vivoRfDiagnosisPollResultPollVivoRfDiagnosisStatus == null) {
            return null;
        }
        MainViewModel mainViewModel = mainViewModel$createFlashLaunchCoordinator$2.this$0;
        VivoSignedRfRecipeBundle vivoSignedRfRecipeBundle = vivoRfDiagnosisPollResultPollVivoRfDiagnosisStatus.recipe;
        if (vivoSignedRfRecipeBundle != null) {
            String str3 = vivoSignedRfRecipeBundle.wire;
            String str4 = StringsKt.isBlank(str3) ? null : str3;
            if (str4 != null) {
                mainViewModel.lastObservedAiRecipeWire = str4;
            }
        }
        return vivoRfDiagnosisPollResultPollVivoRfDiagnosisStatus;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006f, code lost:
    
        if (r8 == r1) goto L27;
     */
    /* JADX INFO: renamed from: runStagedRfJob-gIAlu-s, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.io.Serializable m657runStagedRfJobgIAlus(java.lang.String r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.xuannguyen.cmtoppo.core.FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$runStagedRfJob$1
            if (r0 == 0) goto L13
            r0 = r8
            com.xuannguyen.cmtoppo.core.FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$runStagedRfJob$1 r0 = (com.xuannguyen.cmtoppo.core.FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$runStagedRfJob$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.xuannguyen.cmtoppo.core.FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$runStagedRfJob$1 r0 = new com.xuannguyen.cmtoppo.core.FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$runStagedRfJob$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3f
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2f
            okhttp3.Dispatcher r6 = r0.L$1
            com.xuannguyen.cmtoppo.core.FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1 r6 = (com.xuannguyen.cmtoppo.core.FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1) r6
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L75
            goto L72
        L2f:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okhttp3.internal.Util$$ExternalSyntheticLambda2.m$1(r6)
            return r5
        L35:
            int r6 = r0.I$0
            okhttp3.Dispatcher r7 = r0.L$1
            java.lang.String r2 = r0.L$0
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L75
            goto L57
        L3f:
            kotlin.ResultKt.throwOnFailure(r8)
            okhttp3.Dispatcher r6 = r6.$bridge
            r0.L$0 = r7     // Catch: java.lang.Throwable -> L75
            r0.L$1 = r6     // Catch: java.lang.Throwable -> L75
            r8 = 0
            r0.I$0 = r8     // Catch: java.lang.Throwable -> L75
            r0.label = r4     // Catch: java.lang.Throwable -> L75
            java.lang.Object r2 = r6.deployRun(r0)     // Catch: java.lang.Throwable -> L75
            if (r2 != r1) goto L54
            goto L71
        L54:
            r2 = r7
            r7 = r6
            r6 = r8
        L57:
            androidx.compose.material3.IconKt$$ExternalSyntheticLambda1 r8 = new androidx.compose.material3.IconKt$$ExternalSyntheticLambda1     // Catch: java.lang.Throwable -> L75
            r4 = 9
            r8.<init>(r4)     // Catch: java.lang.Throwable -> L75
            r8.f$0 = r2     // Catch: java.lang.Throwable -> L75
            java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.lang.Throwable -> L75
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L75
            r0.L$1 = r5     // Catch: java.lang.Throwable -> L75
            r0.I$0 = r6     // Catch: java.lang.Throwable -> L75
            r0.label = r3     // Catch: java.lang.Throwable -> L75
            java.lang.Object r8 = r7.call(r8, r0)     // Catch: java.lang.Throwable -> L75
            if (r8 != r1) goto L72
        L71:
            return r1
        L72:
            java.lang.String r8 = (java.lang.String) r8     // Catch: java.lang.Throwable -> L75
            return r8
        L75:
            r6 = move-exception
            kotlin.Result$Failure r6 = kotlin.ResultKt.createFailure(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.core.FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1.m657runStagedRfJobgIAlus(java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.io.Serializable");
    }

    public final JSONObject submitDiagnosisVerify(String str, String str2, String str3, VivoSessionLicenseProof vivoSessionLicenseProof) {
        str.getClass();
        str3.getClass();
        return ServiceClient.submitVivoRfDiagnosisVerify$default(this.this$0.vault.this$0.getServiceClient(), str, str2, str3, vivoSessionLicenseProof);
    }

    public final String submitDiagnosticSnapshot(String str, String str2, VivoSessionLicenseProof vivoSessionLicenseProof, boolean z, String str3) {
        return ServiceClient.submitVivoRfDiagnosticSnapshot$default(this.this$0.vault.this$0.getServiceClient(), str, str2, vivoSessionLicenseProof, z, str3, 32);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00bc  */
    public final boolean submitProbeResult(String str, String str2, String str3, VivoSessionLicenseProof vivoSessionLicenseProof) {
        Object objCreateFailure;
        str.getClass();
        str3.getClass();
        ServiceClient serviceClient = this.this$0.vault.this$0.getServiceClient();
        serviceClient.getClass();
        try {
            String string = StringsKt.trim(str).toString();
            Locale locale = Locale.ROOT;
            String lowerCase = string.toLowerCase(locale);
            lowerCase.getClass();
            String lowerCase2 = StringsKt.trim(str2).toString().toLowerCase(locale);
            lowerCase2.getClass();
            String string2 = StringsKt.trim(str3).toString();
            Pattern patternCompile = Pattern.compile("^[0-9a-f]{12}$");
            patternCompile.getClass();
            if (patternCompile.matcher(lowerCase).matches()) {
                Pattern patternCompile2 = Pattern.compile("^[a-f0-9]{64}$");
                patternCompile2.getClass();
                if (!patternCompile2.matcher(lowerCase2).matches() || string2.length() == 0) {
                    objCreateFailure = null;
                } else {
                    byte[] bytes = string2.getBytes(Charsets.UTF_8);
                    bytes.getClass();
                    if (bytes.length >= 24576) {
                        objCreateFailure = null;
                    } else {
                        JSONObject jSONObjectPut = new JSONObject().put("deviceHash", lowerCase2).put("probeResult", new JSONObject(string2));
                        if (vivoSessionLicenseProof != null) {
                            jSONObjectPut.put("licenseWire", vivoSessionLicenseProof.wire);
                            jSONObjectPut.put("licenseSigB64", vivoSessionLicenseProof.signatureB64);
                        }
                        jSONObjectPut.getClass();
                        objCreateFailure = serviceClient.post$app("vivo/rf-diagnose/" + lowerCase + "/probe-result", jSONObjectPut, null);
                    }
                }
            } else {
                objCreateFailure = null;
            }
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        JSONObject jSONObject = (JSONObject) (objCreateFailure instanceof Result.Failure ? null : objCreateFailure);
        return jSONObject != null && jSONObject.optBoolean("ok", false);
    }

    public final JSONObject submitUserReply(String str, String str2, String str3, String str4, boolean z, boolean z2, boolean z3, String str5, VivoSessionLicenseProof vivoSessionLicenseProof) {
        str.getClass();
        str4.getClass();
        return ServiceClient.submitVivoRfUserReply$default(this.this$0.vault.this$0.getServiceClient(), str, str2, str3, str4, z, z2, z3, str5, vivoSessionLicenseProof, false, 512);
    }

    public final VivoRfPostbootResult verifyLiveCellular(String str) {
        Object objInvoke;
        str.getClass();
        IconKt$$ExternalSyntheticLambda1 iconKt$$ExternalSyntheticLambda1 = new IconKt$$ExternalSyntheticLambda1((byte) 10);
        iconKt$$ExternalSyntheticLambda1.f$0 = str;
        VarHandle.storeStoreFence();
        Dispatcher dispatcher = this.$bridge;
        FlashLaunchCoordinator flashLaunchCoordinator = (FlashLaunchCoordinator) dispatcher.runningSyncCalls;
        try {
            objInvoke = iconKt$$ExternalSyntheticLambda1.invoke((IShellBridge) dispatcher.readyAsyncCalls);
        } catch (Throwable th) {
            if (!FlashLaunchCoordinator.isDeadObjectFailure(th)) {
                throw th;
            }
            String str2 = (String) dispatcher.runningAsyncCalls;
            flashLaunchCoordinator.observer.onLog("SHELL_BRIDGE_DEAD_OBJECT_RETRY phase=".concat(str2));
            IShellBridge iShellBridge = (IShellBridge) DelayKt.runBlocking(EmptyCoroutineContext.INSTANCE, new MutatorMutex$mutate$2(flashLaunchCoordinator, str2, dispatcher, null, (byte) 2));
            dispatcher.readyAsyncCalls = iShellBridge;
            objInvoke = iconKt$$ExternalSyntheticLambda1.invoke(iShellBridge);
        }
        String str3 = (String) objInvoke;
        str3.getClass();
        return SimUpgrade.fromJson(str3);
    }
}
