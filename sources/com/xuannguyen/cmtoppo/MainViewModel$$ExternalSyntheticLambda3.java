package com.xuannguyen.cmtoppo;

import android.content.Intent;
import android.os.SystemClock;
import androidx.compose.runtime.Updater;
import com.xuannguyen.cmtoppo.core.ShellBridge;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.service.ApkInstaller;
import com.xuannguyen.cmtoppo.ui.UiAction;
import java.util.Base64;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import org.conscrypt.FileClientSessionCache;
import org.conscrypt.ct.CTConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MainViewModel$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ byte $r8$classId;

    public /* synthetic */ MainViewModel$$ExternalSyntheticLambda3(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object objCreateFailure;
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                return unit;
            case 1:
            case 2:
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                return null;
            case 4:
                throw new IllegalStateException("CompositionLocal LocalLifecycleOwner not present");
            case 5:
                throw new IllegalStateException("CompositionLocal LocalSavedStateRegistryOwner not present");
            case 6:
                return Updater.mutableStateOf$default(UiAction.PrepareConnection.INSTANCE);
            case 7:
                return Updater.mutableStateOf$default(Boolean.FALSE);
            case 8:
                return Updater.mutableStateOf$default(null);
            case 9:
                return Updater.mutableStateOf$default(Boolean.FALSE);
            case 10:
                return Updater.mutableStateOf$default(null);
            case 11:
                return Updater.mutableStateOf$default(null);
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                return (Intent) ApkInstaller.confirmation$delegate.getValue();
            case 13:
                return Boolean.valueOf(!StringsKt.isBlank(BuildConfig.SERVICE_URL));
            case 14:
                return Base64.getDecoder().decode(BuildConfig.UE_CATALOG_PUBLIC_KEY);
            case 15:
                return UnsignedKt.listOf((Object[]) new JSONObject[]{new JSONObject().put("name", "com.android.uprobestats").put("package", "com.android.uprobestats").put("factoryVersion", 360499999L).put("publicKeySha256", "1cb60e0f4f848af2d0a23c367059aaf981a5370bf9886aafa0547d9646152b9a").put("signerSha256", "43e85c904361fbad47b2f3af02763926950a3bfd163be5d7a90c584fce745d6f"), new JSONObject().put("name", "com.android.uprobestats").put("package", "com.google.android.uprobestats").put("factoryVersion", 370549240L).put("publicKeySha256", "8fe0a7eaf1ef987741a51001a1ed5c65ad8dec54010af952dc2367818c064475").put("signerSha256", "280a1b2334e78e84c98e248edd418cc2cc81b75e6e477e032f6a0313f7cc410a")});
            case 16:
                return Long.valueOf(SystemClock.elapsedRealtime());
            case 17:
                return unit;
            case 18:
                return Long.valueOf(System.currentTimeMillis());
            case 19:
                return Boolean.FALSE;
            case 20:
                return Long.valueOf(SystemClock.elapsedRealtime());
            case 21:
            case 22:
            case 23:
            case 24:
                return unit;
            case 25:
                return ShellBridge.deploy$lambda$51();
            case 26:
                try {
                    objCreateFailure = Long.valueOf(SystemClock.elapsedRealtime());
                    break;
                } catch (Throwable th) {
                    objCreateFailure = ResultKt.createFailure(th);
                }
                if (objCreateFailure instanceof Result.Failure) {
                    objCreateFailure = 0L;
                }
                Long l = (Long) (((Number) objCreateFailure).longValue() > 0 ? objCreateFailure : null);
                return Long.valueOf(l != null ? l.longValue() : System.nanoTime() / 1000000);
            case 27:
                return Long.valueOf(System.nanoTime() / 1000000);
            case 28:
            default:
                return unit;
        }
    }
}
