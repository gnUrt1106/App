package com.xuannguyen.cmtoppo;

import android.provider.Settings;
import androidx.core.os.BundleKt;
import com.xuannguyen.cmtoppo.core.IShellBridge;
import com.xuannguyen.cmtoppo.core.JobStore;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.RuntimePackage;
import com.xuannguyen.cmtoppo.core.ShellBroker;
import java.io.File;
import java.time.Instant;
import java.util.Locale;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import org.conscrypt.PSKKeyManager;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainViewModel$ensureRoot$2$recovered$3 extends SuspendLambda implements Function1 {
    public final /* synthetic */ String $bootstrapHash;
    public final /* synthetic */ File $j;
    public final /* synthetic */ RomProfile $pinned;
    public final /* synthetic */ Ref$ObjectRef $service;
    public final /* synthetic */ DeviceInfo $source;
    public final /* synthetic */ JobStore $store;
    public final /* synthetic */ RomProfile $targetProfile;
    public boolean label;
    public final /* synthetic */ MainViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$ensureRoot$2$recovered$3(MainViewModel mainViewModel, RomProfile romProfile, RomProfile romProfile2, DeviceInfo deviceInfo, File file, JobStore jobStore, String str, Ref$ObjectRef ref$ObjectRef, Continuation continuation) {
        super(1, continuation);
        this.this$0 = mainViewModel;
        this.$targetProfile = romProfile;
        this.$pinned = romProfile2;
        this.$source = deviceInfo;
        this.$j = file;
        this.$store = jobStore;
        this.$bootstrapHash = str;
        this.$service = ref$ObjectRef;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = this.$bootstrapHash;
        Ref$ObjectRef ref$ObjectRef = this.$service;
        return new MainViewModel$ensureRoot$2$recovered$3(this.this$0, this.$targetProfile, this.$pinned, this.$source, this.$j, this.$store, str, ref$ObjectRef, (Continuation) obj).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        boolean z = this.label;
        if (!z) {
            ResultKt.throwOnFailure(obj);
            this.this$0.log("ROOT_CONNECTION_LOST reconnect=once replay=false");
            this.this$0.broker.close();
            ShellBroker shellBroker = this.this$0.broker;
            this.label = true;
            obj = shellBroker.connect(null, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (!z) {
                Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        MainViewModel mainViewModel = this.this$0;
        RomProfile profile = this.$targetProfile;
        RomProfile romProfile = this.$pinned;
        DeviceInfo deviceInfo = this.$source;
        File file = this.$j;
        JobStore jobStore = this.$store;
        String str = this.$bootstrapHash;
        Ref$ObjectRef ref$ObjectRef = this.$service;
        IShellBridge iShellBridge = (IShellBridge) obj;
        DeviceInfo deviceInfo2 = DeviceKt.readDeviceInfo(null);
        int i = Settings.Global.getInt(mainViewModel.app.getContentResolver(), "boot_count", -1);
        int i2 = mainViewModel.bootCount;
        if (i2 >= 0 && i == i2) {
            if (profile == null) {
                profile = mainViewModel.getProfile();
            }
            if (Intrinsics.areEqual(profile.hash, romProfile.hash) && Intrinsics.areEqual(deviceInfo2.fingerprint, deviceInfo.fingerprint) && Intrinsics.areEqual(deviceInfo2.kernel, deviceInfo.kernel) && Intrinsics.areEqual(deviceInfo2.version, deviceInfo.version) && Intrinsics.areEqual(deviceInfo2.projectId, deviceInfo.projectId) && Intrinsics.areEqual(deviceInfo2.slot, deviceInfo.slot) && DeviceKt.bootStateAllowed(deviceInfo2, romProfile) && deviceInfo2.bootCompleted) {
                String boundedText = TuplesKt.readBoundedText(file, "profile.sha", PSKKeyManager.MAX_KEY_LENGTH_BYTES);
                if (Intrinsics.areEqual(boundedText != null ? StringsKt.trim(boundedText).toString() : null, romProfile.hash)) {
                    String boundedText2 = TuplesKt.readBoundedText(file, "source.slot", 64);
                    String string = boundedText2 != null ? StringsKt.trim(boundedText2).toString() : null;
                    String lowerCase = deviceInfo2.slot.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    if (Intrinsics.areEqual(string, lowerCase) && jobStore.bootstrapHash(file).equals(str)) {
                        if (mainViewModel.ueEnvelope) {
                            ErrorState errorState = mainViewModel.ueStore;
                            byte[] ueKey = mainViewModel.getUeKey();
                            ueKey.getClass();
                            Instant instantNow = Instant.now();
                            instantNow.getClass();
                            String strRawCachedRuntime = errorState.rawCachedRuntime(ueKey, instantNow);
                            if (strRawCachedRuntime != null) {
                                if (strRawCachedRuntime.length() <= 0) {
                                    strRawCachedRuntime = null;
                                }
                                if (strRawCachedRuntime != null) {
                                    BundleKt.trustUeCatalogEnvelope(iShellBridge, strRawCachedRuntime);
                                }
                            }
                        }
                        RuntimePackage runtimePackage = romProfile.runtime;
                        String str2 = runtimePackage != null ? runtimePackage.envelope : null;
                        if (str2 == null) {
                            str2 = "";
                        }
                        BundleKt.trustRuntimeEnvelope(iShellBridge, str2);
                        synchronized (file) {
                            ref$ObjectRef.element = iShellBridge;
                        }
                        return obj;
                    }
                }
            }
        }
        Util$$ExternalSyntheticLambda2.m$1("CMT_ROOT_RESTART_REQUIRED");
        return null;
    }
}
