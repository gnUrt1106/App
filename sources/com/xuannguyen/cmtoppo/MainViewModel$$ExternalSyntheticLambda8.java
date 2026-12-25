package com.xuannguyen.cmtoppo;

import android.net.Uri;
import androidx.compose.runtime.Recomposer$$ExternalSyntheticLambda6;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.viewmodel.internal.CloseableCoroutineScope;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.JobStore;
import com.xuannguyen.cmtoppo.core.LedgerQuery;
import com.xuannguyen.cmtoppo.core.SessionLedger;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.SimUpgrade;
import com.xuannguyen.cmtoppo.ui.Journey;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.VarHandle;
import java.time.Instant;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.text.Regex;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.conscrypt.FileClientSessionCache;
import org.conscrypt.ct.CTConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MainViewModel$$ExternalSyntheticLambda8 implements Function1 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ MainViewModel f$0;

    public /* synthetic */ MainViewModel$$ExternalSyntheticLambda8(MainViewModel mainViewModel) {
        this.$r8$classId = (byte) 0;
        this.f$0 = mainViewModel;
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0270  */
    /* JADX WARN: Code duplicated, block: B:138:0x02c8  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws JSONException, IOException {
        boolean z;
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        Continuation continuation = null;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                MainViewModel mainViewModel = this.f$0;
                String str = (String) obj;
                str.getClass();
                InputStream inputStreamOpen = mainViewModel.app.getAssets().open(str);
                try {
                    inputStreamOpen.getClass();
                    byte[] bytes = UnsignedKt.readBytes(inputStreamOpen);
                    inputStreamOpen.close();
                    return bytes;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        ResultKt.closeFinally(inputStreamOpen, th);
                        throw th2;
                    }
                }
            case 1:
                MainViewModel mainViewModel2 = this.f$0;
                Uri uri = (Uri) obj;
                if (uri != null) {
                    mainViewModel2.getClass();
                    File job = mainViewModel2.getJob();
                    if (job != null) {
                        SimUpgrade simUpgrade = JobStore.Companion;
                        if (SimUpgrade.canRestagePaidPreWritePackage(mainViewModel2.getProfile(), job)) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    if (mainViewModel2.currentSessionView$app().canReplace || z) {
                        if (z || job == null || JobStore.Companion.unstartedReplaceableOrderDraft(job)) {
                            mainViewModel2.setDownloadState(null);
                            mainViewModel2.setOperationBusy(true);
                            mainViewModel2.setError(new UiText(0, (List) null, (String) null, 15));
                            DelayKt.launch$default(ViewModelKt.getViewModelScope(mainViewModel2), null, new MainViewModel$importRom$2(mainViewModel2, job, uri, null), 3);
                        } else {
                            boolean zM725m = ErrorCode$EnumUnboxingLocalUtility.m725m(job, "service.json");
                            boolean zM725m2 = ErrorCode$EnumUnboxingLocalUtility.m725m(job, "done");
                            Regex regex = SessionLedger.HEX64;
                            if (SessionLedger.project(SessionLedger.scanDiskFacts(job), new LedgerQuery(null, null, 0, null, "", null, false, null, null, 4079)).engineCancelled || !zM725m || zM725m2) {
                                mainViewModel2.setDownloadState(null);
                                mainViewModel2.setOperationBusy(true);
                                mainViewModel2.setError(new UiText(0, (List) null, (String) null, 15));
                                DelayKt.launch$default(ViewModelKt.getViewModelScope(mainViewModel2), null, new MainViewModel$importRom$2(mainViewModel2, job, uri, null), 3);
                            } else {
                                mainViewModel2.setError(UiTextKt.text(R.string.error_rom_locked, new Object[0]));
                            }
                        }
                    }
                }
                return unit;
            case 2:
                MainViewModel mainViewModel3 = this.f$0;
                Journey journey = (Journey) obj;
                journey.getClass();
                String strName = journey.name();
                mainViewModel3.getClass();
                strName.getClass();
                mainViewModel3.sendTicket(strName, null);
                return unit;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                MainViewModel mainViewModel4 = this.f$0;
                ((Boolean) obj).booleanValue();
                mainViewModel4.downloadRom();
                return unit;
            case 4:
                MainViewModel mainViewModel5 = this.f$0;
                Uri uri2 = (Uri) obj;
                if (uri2 != null) {
                    mainViewModel5.getClass();
                    File job2 = mainViewModel5.getJob();
                    if (job2 != null) {
                        DelayKt.launch$default(ViewModelKt.getViewModelScope(mainViewModel5), null, new MainViewModel$checkWorker$1(mainViewModel5, job2, uri2, (Continuation) null), 3);
                    }
                }
                return unit;
            case 5:
                MainViewModel mainViewModel6 = this.f$0;
                JSONObject jSONObject = (JSONObject) obj;
                jSONObject.getClass();
                UiText uiTextFromJson = MainActivityKt.fromJson(mainViewModel6.app, jSONObject);
                if (uiTextFromJson.isEmpty()) {
                    return null;
                }
                return uiTextFromJson;
            case 6:
                MainViewModel mainViewModel7 = this.f$0;
                String str2 = (String) obj;
                str2.getClass();
                InputStream inputStreamOpen2 = mainViewModel7.app.getAssets().open(str2);
                try {
                    inputStreamOpen2.getClass();
                    byte[] bytes2 = UnsignedKt.readBytes(inputStreamOpen2);
                    inputStreamOpen2.close();
                    return bytes2;
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        ResultKt.closeFinally(inputStreamOpen2, th3);
                        throw th4;
                    }
                }
            case 7:
                MainViewModel mainViewModel8 = this.f$0;
                UiText uiText = (UiText) obj;
                uiText.getClass();
                Recomposer$$ExternalSyntheticLambda6 recomposer$$ExternalSyntheticLambda6 = new Recomposer$$ExternalSyntheticLambda6((byte) 19);
                recomposer$$ExternalSyntheticLambda6.f$0 = mainViewModel8;
                recomposer$$ExternalSyntheticLambda6.f$1 = uiText;
                VarHandle.storeStoreFence();
                mainViewModel8.postMain(recomposer$$ExternalSyntheticLambda6);
                return unit;
            case 8:
                MainViewModel mainViewModel9 = this.f$0;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                CloseableCoroutineScope viewModelScope = ViewModelKt.getViewModelScope(mainViewModel9);
                DefaultScheduler defaultScheduler = Dispatchers.Default;
                DelayKt.launch$default(viewModelScope, MainDispatcherLoader.dispatcher.immediate, new MainViewModel.AnonymousClass3(mainViewModel9, zBooleanValue, continuation, (byte) 23), 2);
                return unit;
            case 9:
                MainViewModel mainViewModel10 = this.f$0;
                String str3 = (String) obj;
                str3.getClass();
                InputStream inputStreamOpen3 = mainViewModel10.app.getAssets().open(str3);
                inputStreamOpen3.getClass();
                return inputStreamOpen3;
            case 10:
                MainViewModel mainViewModel11 = this.f$0;
                String str4 = (String) obj;
                str4.getClass();
                InputStream inputStreamOpen4 = mainViewModel11.app.getAssets().open(str4);
                try {
                    inputStreamOpen4.getClass();
                    byte[] bytes3 = UnsignedKt.readBytes(inputStreamOpen4);
                    inputStreamOpen4.close();
                    return bytes3;
                } catch (Throwable th5) {
                    try {
                        throw th5;
                    } catch (Throwable th6) {
                        ResultKt.closeFinally(inputStreamOpen4, th5);
                        throw th6;
                    }
                }
            case 11:
                InputStream inputStreamOpen5 = this.f$0.app.getAssets().open((String) obj);
                inputStreamOpen5.getClass();
                return inputStreamOpen5;
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                InputStream inputStreamOpen6 = this.f$0.app.getAssets().open((String) obj);
                try {
                    inputStreamOpen6.getClass();
                    byte[] bytes4 = UnsignedKt.readBytes(inputStreamOpen6);
                    ResultKt.closeFinally(inputStreamOpen6, (Throwable) null);
                    return bytes4;
                } catch (Throwable th7) {
                    try {
                        throw th7;
                    } catch (Throwable th8) {
                        ResultKt.closeFinally(inputStreamOpen6, th7);
                        throw th8;
                    }
                }
            case 13:
                InputStream inputStreamOpen7 = this.f$0.app.getAssets().open((String) obj);
                try {
                    inputStreamOpen7.getClass();
                    byte[] bytes5 = UnsignedKt.readBytes(inputStreamOpen7);
                    ResultKt.closeFinally(inputStreamOpen7, (Throwable) null);
                    return bytes5;
                } catch (Throwable th9) {
                    try {
                        throw th9;
                    } catch (Throwable th10) {
                        ResultKt.closeFinally(inputStreamOpen7, th9);
                        throw th10;
                    }
                }
            case 14:
                MainViewModel mainViewModel12 = this.f$0;
                DelayKt.launch$default(ViewModelKt.getViewModelScope(mainViewModel12), null, new MainViewModel$ensureRoot$2.AnonymousClass22(mainViewModel12, ((Long) obj).longValue(), null, (byte) 1), 3);
                return unit;
            case 15:
                InputStream inputStreamOpen8 = this.f$0.app.getAssets().open((String) obj);
                inputStreamOpen8.getClass();
                return inputStreamOpen8;
            case 16:
                InputStream inputStreamOpen9 = this.f$0.app.getAssets().open((String) obj);
                inputStreamOpen9.getClass();
                return inputStreamOpen9;
            case 17:
                MainViewModel mainViewModel13 = this.f$0;
                String str5 = (String) obj;
                if (!mainViewModel13.ueEnvelope) {
                    return str5;
                }
                ErrorState errorState = mainViewModel13.ueStore;
                byte[] ueKey = mainViewModel13.getUeKey();
                ueKey.getClass();
                Instant instantNow = Instant.now();
                instantNow.getClass();
                return errorState.receive("cmtopus-ue-offers", str5, ueKey, instantNow).itemsJson();
            case 18:
                InputStream inputStreamOpen10 = this.f$0.app.getAssets().open((String) obj);
                try {
                    inputStreamOpen10.getClass();
                    byte[] bytes6 = UnsignedKt.readBytes(inputStreamOpen10);
                    inputStreamOpen10.close();
                    return bytes6;
                } catch (Throwable th11) {
                    try {
                        throw th11;
                    } catch (Throwable th12) {
                        ResultKt.closeFinally(inputStreamOpen10, th11);
                        throw th12;
                    }
                }
            case 19:
                InputStream inputStreamOpen11 = this.f$0.app.getAssets().open((String) obj);
                try {
                    inputStreamOpen11.getClass();
                    byte[] bytes7 = UnsignedKt.readBytes(inputStreamOpen11);
                    inputStreamOpen11.close();
                    return bytes7;
                } catch (Throwable th13) {
                    try {
                        throw th13;
                    } catch (Throwable th14) {
                        ResultKt.closeFinally(inputStreamOpen11, th13);
                        throw th14;
                    }
                }
            case 20:
                InputStream inputStreamOpen12 = this.f$0.app.getAssets().open((String) obj);
                try {
                    inputStreamOpen12.getClass();
                    byte[] bytes8 = UnsignedKt.readBytes(inputStreamOpen12);
                    ResultKt.closeFinally(inputStreamOpen12, (Throwable) null);
                    return bytes8;
                } catch (Throwable th15) {
                    try {
                        throw th15;
                    } catch (Throwable th16) {
                        ResultKt.closeFinally(inputStreamOpen12, th15);
                        throw th16;
                    }
                }
            default:
                InputStream inputStreamOpen13 = this.f$0.app.getAssets().open((String) obj);
                try {
                    inputStreamOpen13.getClass();
                    byte[] bytes9 = UnsignedKt.readBytes(inputStreamOpen13);
                    ResultKt.closeFinally(inputStreamOpen13, (Throwable) null);
                    return bytes9;
                } catch (Throwable th17) {
                    try {
                        throw th17;
                    } catch (Throwable th18) {
                        ResultKt.closeFinally(inputStreamOpen13, th17);
                        throw th18;
                    }
                }
        }
    }

    public /* synthetic */ MainViewModel$$ExternalSyntheticLambda8(byte b) {
        this.$r8$classId = b;
    }
}
