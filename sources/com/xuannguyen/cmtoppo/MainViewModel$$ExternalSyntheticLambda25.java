package com.xuannguyen.cmtoppo;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.Toast;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.saveable.SaveableHolder;
import androidx.compose.runtime.saveable.SaveableStateRegistry;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.core.os.BundleKt;
import androidx.emoji2.text.EmojiProcessor;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.IShellBridge;
import com.xuannguyen.cmtoppo.core.JobStore;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.RuntimePackage;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.SimUpgrade;
import com.xuannguyen.cmtoppo.core.WorkerProbeRequest;
import com.xuannguyen.cmtoppo.lab.RemoteLabProtocol;
import com.xuannguyen.cmtoppo.lab.RemoteLabService;
import com.xuannguyen.cmtoppo.lab.RemoteLabUiKt;
import com.xuannguyen.cmtoppo.service.ServiceClient;
import com.xuannguyen.cmtoppo.service.ServiceReceipt;
import java.io.File;
import java.time.Instant;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import okhttp3.MediaType;
import org.conscrypt.ct.CTConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MainViewModel$$ExternalSyntheticLambda25 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ Object f$3;
    public /* synthetic */ Object f$4;
    public /* synthetic */ Object f$5;

    public /* synthetic */ MainViewModel$$ExternalSyntheticLambda25(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object objCreateFailure;
        byte b = this.$r8$classId;
        boolean z = false;
        Object objCreateFailure2 = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                MainViewModel mainViewModel = (MainViewModel) this.f$0;
                RuntimePackage runtimePackage = (RuntimePackage) this.f$1;
                IShellBridge iShellBridge = (IShellBridge) this.f$2;
                File file = (File) this.f$3;
                String str = (String) this.f$4;
                WorkerProbeRequest workerProbeRequest = (WorkerProbeRequest) this.f$5;
                if (mainViewModel.ueEnvelope) {
                    ErrorState errorState = mainViewModel.ueStore;
                    byte[] ueKey = mainViewModel.getUeKey();
                    ueKey.getClass();
                    Instant instantNow = Instant.now();
                    instantNow.getClass();
                    String strRawCachedRuntime = errorState.rawCachedRuntime(ueKey, instantNow);
                    if (strRawCachedRuntime != null) {
                        try {
                            BundleKt.trustUeCatalogEnvelope(iShellBridge, strRawCachedRuntime);
                            objCreateFailure = objCreateFailure2;
                        } catch (Throwable th) {
                            objCreateFailure = ResultKt.createFailure(th);
                        }
                        Result.m690boximpl(objCreateFailure);
                    }
                }
                if (runtimePackage != null) {
                    String str2 = runtimePackage.envelope;
                    String str3 = str2.length() > 0 ? str2 : null;
                    if (str3 != null) {
                        try {
                            BundleKt.trustRuntimeEnvelope(iShellBridge, str3);
                        } catch (Throwable th2) {
                            objCreateFailure2 = ResultKt.createFailure(th2);
                        }
                        Result.m690boximpl(objCreateFailure2);
                    }
                    break;
                }
                return iShellBridge.observeRetainedWorker(file.getAbsolutePath(), "", str, workerProbeRequest.lastStatusPid);
            case 1:
                SaveableHolder saveableHolder = (SaveableHolder) this.f$0;
                Saver saver = (Saver) this.f$1;
                SaveableStateRegistry saveableStateRegistry = (SaveableStateRegistry) this.f$2;
                String str4 = (String) this.f$4;
                Object obj = this.f$3;
                Object[] objArr = (Object[]) this.f$5;
                boolean z2 = true;
                if (saveableHolder.registry != saveableStateRegistry) {
                    saveableHolder.registry = saveableStateRegistry;
                    z = true;
                }
                if (Intrinsics.areEqual(saveableHolder.key, str4)) {
                    z2 = z;
                } else {
                    saveableHolder.key = str4;
                }
                saveableHolder.saver = saver;
                saveableHolder.value = obj;
                saveableHolder.inputs = objArr;
                EmojiProcessor emojiProcessor = saveableHolder.entry;
                if (emojiProcessor != null && z2) {
                    emojiProcessor.unregister();
                    saveableHolder.entry = null;
                    saveableHolder.register$1();
                }
                return objCreateFailure2;
            case 2:
                HapticFeedback hapticFeedback = (HapticFeedback) this.f$0;
                Context context = (Context) this.f$1;
                MutableState mutableState = (MutableState) this.f$2;
                MutableState mutableState2 = (MutableState) this.f$3;
                MutableState mutableState3 = (MutableState) this.f$4;
                MutableState mutableState4 = (MutableState) this.f$5;
                String strRemoteSupportScreen$readClipboardCode = RemoteLabUiKt.RemoteSupportScreen$readClipboardCode(context);
                mutableState.setValue(strRemoteSupportScreen$readClipboardCode);
                if (strRemoteSupportScreen$readClipboardCode != null) {
                    MediaType mediaType = RemoteLabService.JSON_MEDIA;
                    RemoteLabUiKt.clearError$app();
                    mutableState2.setValue(null);
                    Regex regex = RemoteLabProtocol.DEEP_LINK_CODE_REGEX;
                    mutableState3.setValue((String) RemoteLabProtocol.filterCodeChars(strRemoteSupportScreen$readClipboardCode).first);
                    mutableState4.setValue(Boolean.FALSE);
                    hapticFeedback.mo417performHapticFeedbackCdsT49E(6);
                } else {
                    Toast.makeText(context, R.string.remote_lab_clipboard_no_code, 0).show();
                }
                return objCreateFailure2;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                ServiceClient serviceClient = (ServiceClient) this.f$0;
                File file2 = (File) this.f$3;
                RomProfile romProfile = (RomProfile) this.f$1;
                String str5 = (String) this.f$4;
                String str6 = (String) this.f$2;
                JSONObject jSONObject = (JSONObject) this.f$5;
                try {
                    SimUpgrade simUpgrade = JobStore.Companion;
                    SimUpgrade.log(file2, "SESSION_PROFILE_SYNC_START action=" + str6 + " phase=" + jSONObject.optString("phase") + " profileHash=" + romProfile.hash, true, null);
                    break;
                } catch (Throwable th3) {
                    ResultKt.createFailure(th3);
                }
                return serviceClient.requestOnce(file2, romProfile, str5, "status", new JSONObject(), false, null);
            default:
                ServiceReceipt serviceReceipt = (ServiceReceipt) this.f$0;
                CoroutineScope coroutineScope = (CoroutineScope) this.f$1;
                MutableState mutableState5 = (MutableState) this.f$2;
                MutableState mutableState6 = (MutableState) this.f$3;
                MutableState mutableState7 = (MutableState) this.f$4;
                Context context2 = (Context) this.f$5;
                mutableState5.setValue(Boolean.TRUE);
                mutableState6.setValue(null);
                Bitmap bitmap = (Bitmap) mutableState7.getValue();
                String str7 = serviceReceipt != null ? serviceReceipt.paymentCode : null;
                DelayKt.launch$default(coroutineScope, null, new MainViewModel.C00254(str7 == null ? "" : str7, context2, bitmap, mutableState6, mutableState5, null), 3);
                return objCreateFailure2;
        }
    }
}
