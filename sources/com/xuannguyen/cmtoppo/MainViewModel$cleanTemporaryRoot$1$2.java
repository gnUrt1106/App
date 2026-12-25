package com.xuannguyen.cmtoppo;

import android.app.Application;
import androidx.tracing.Trace;
import com.xuannguyen.cmtoppo.core.JobStore;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.RomProfileKt;
import com.xuannguyen.cmtoppo.core.RuntimeStore;
import com.xuannguyen.cmtoppo.core.SessionLedger;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.SimUpgrade;
import com.xuannguyen.cmtoppo.core.UeCatalog;
import com.xuannguyen.cmtoppo.download.DownloadState;
import com.xuannguyen.cmtoppo.download.RomDownloadService;
import com.xuannguyen.cmtoppo.service.AppUpdateStore;
import com.xuannguyen.cmtoppo.service.PayloadDelivery;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.conscrypt.PSKKeyManager;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainViewModel$cleanTemporaryRoot$1$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object L$0;
    public final /* synthetic */ MainViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MainViewModel$cleanTemporaryRoot$1$2(MainViewModel mainViewModel, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.this$0 = mainViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        MainViewModel mainViewModel = this.this$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                MainViewModel$cleanTemporaryRoot$1$2 mainViewModel$cleanTemporaryRoot$1$2 = new MainViewModel$cleanTemporaryRoot$1$2(mainViewModel, continuation, (byte) 0);
                mainViewModel$cleanTemporaryRoot$1$2.L$0 = obj;
                return mainViewModel$cleanTemporaryRoot$1$2;
            case 1:
                MainViewModel$cleanTemporaryRoot$1$2 mainViewModel$cleanTemporaryRoot$1$3 = new MainViewModel$cleanTemporaryRoot$1$2(mainViewModel, continuation, (byte) 1);
                mainViewModel$cleanTemporaryRoot$1$3.L$0 = obj;
                return mainViewModel$cleanTemporaryRoot$1$3;
            default:
                MainViewModel$cleanTemporaryRoot$1$2 mainViewModel$cleanTemporaryRoot$1$4 = new MainViewModel$cleanTemporaryRoot$1$2(mainViewModel, continuation, (byte) 2);
                mainViewModel$cleanTemporaryRoot$1$4.L$0 = obj;
                return mainViewModel$cleanTemporaryRoot$1$4;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                ((MainViewModel$cleanTemporaryRoot$1$2) create(coroutineScope, continuation)).invokeSuspend(unit);
                return unit;
            case 1:
                return ((MainViewModel$cleanTemporaryRoot$1$2) create(coroutineScope, continuation)).invokeSuspend(unit);
            default:
                return ((MainViewModel$cleanTemporaryRoot$1$2) create(coroutineScope, continuation)).invokeSuspend(unit);
        }
    }

    /* JADX WARN: Code duplicated, block: B:131:0x0221  */
    /* JADX WARN: Code duplicated, block: B:157:0x0274  */
    /* JADX WARN: Code duplicated, block: B:196:0x0310  */
    /* JADX WARN: Code duplicated, block: B:29:0x0084  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objCreateFailure;
        JSONObject jSONObject;
        Object objCreateFailure2;
        UeCatalog.Accepted acceptedCached;
        List list;
        Object objCreateFailure3;
        RomProfile romProfile;
        RomProfile romProfile2;
        Result resultM690boximpl;
        Object objCreateFailure4;
        File file;
        Object objCreateFailure5;
        Object obj2;
        Object obj3;
        Object objCreateFailure6;
        Object next;
        int i;
        int i2;
        ArrayList arrayList;
        int i3;
        Object objCreateFailure7;
        List list2;
        byte b = this.$r8$classId;
        MainViewModel mainViewModel = this.this$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                String fileTextSafely = MainViewModel.readFileTextSafely(mainViewModel.temporaryRootReceipt, 24576);
                if (fileTextSafely != null) {
                    try {
                        objCreateFailure = new JSONObject(fileTextSafely);
                    } catch (Throwable th) {
                        objCreateFailure = ResultKt.createFailure(th);
                    }
                    jSONObject = (JSONObject) (objCreateFailure instanceof Result.Failure ? null : objCreateFailure);
                    if (jSONObject == null) {
                        jSONObject = new JSONObject();
                    }
                    break;
                } else {
                    jSONObject = new JSONObject();
                }
                SimUpgrade simUpgrade = JobStore.Companion;
                File file2 = mainViewModel.temporaryRootReceipt;
                String string = jSONObject.put("completed", true).put("notSent", true).toString();
                string.getClass();
                SimUpgrade.atomic(file2, string);
                return Unit.INSTANCE;
            case 1:
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                String fileTextSafely2 = MainViewModel.readFileTextSafely(mainViewModel.photosAiLabelReceipt, 16384);
                if (fileTextSafely2 == null) {
                    return null;
                }
                try {
                    objCreateFailure2 = new JSONObject(fileTextSafely2);
                    break;
                } catch (Throwable th2) {
                    objCreateFailure2 = ResultKt.createFailure(th2);
                }
                return (JSONObject) (objCreateFailure2 instanceof Result.Failure ? null : objCreateFailure2);
            default:
                CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                ErrorState errorState = mainViewModel.ueStore;
                Application application = mainViewModel.app;
                List listLoadProfiles = RomProfileKt.loadProfiles(application);
                DeviceInfo deviceInfoRefreshDeviceInfo = mainViewModel.refreshDeviceInfo();
                Instant instantNow = Instant.now();
                boolean z = mainViewModel.ueEnvelope;
                if (z) {
                    byte[] ueKey = mainViewModel.getUeKey();
                    ueKey.getClass();
                    instantNow.getClass();
                    acceptedCached = errorState.cached("cmtopus-ue-runtime-lite", ueKey, instantNow);
                    if (acceptedCached == null) {
                        byte[] ueKey2 = mainViewModel.getUeKey();
                        ueKey2.getClass();
                        acceptedCached = errorState.cached("cmtopus-ue-runtime", ueKey2, instantNow);
                    }
                } else {
                    acceptedCached = null;
                }
                List list3 = acceptedCached != null ? acceptedCached.liteRuntimes : null;
                List list4 = EmptyList.INSTANCE;
                if (list3 == null) {
                    list3 = list4;
                }
                if (z) {
                    byte[] ueKey3 = mainViewModel.getUeKey();
                    ueKey3.getClass();
                    instantNow.getClass();
                    UeCatalog.Accepted acceptedCached2 = errorState.cached("cmtopus-ue-offers", ueKey3, instantNow);
                    if (acceptedCached2 != null) {
                        try {
                            objCreateFailure7 = PayloadDelivery.parseCatalog(new JSONObject(acceptedCached2.itemsJson()));
                        } catch (Throwable th3) {
                            objCreateFailure7 = ResultKt.createFailure(th3);
                        }
                        if (objCreateFailure7 instanceof Result.Failure) {
                            objCreateFailure7 = null;
                        }
                        list2 = (List) objCreateFailure7;
                    } else {
                        list2 = null;
                    }
                    if (list2 == null) {
                        list = list4;
                    } else {
                        list = list2;
                    }
                    break;
                } else {
                    list = list4;
                }
                List listMergeUeProfiles = mainViewModel.mergeUeProfiles(mainViewModel.getRuntimeStore().profiles(listLoadProfiles), list3, listLoadProfiles);
                File fileCurrent = mainViewModel.sessionStateStore.jobStore((RomProfile) CollectionsKt.first(listLoadProfiles)).current();
                try {
                    objCreateFailure3 = mainViewModel.getRuntimeStore().restore(fileCurrent);
                    break;
                } catch (Throwable th4) {
                    objCreateFailure3 = ResultKt.createFailure(th4);
                }
                Object obj4 = objCreateFailure3;
                List list5 = acceptedCached != null ? acceptedCached.kernelRoots : null;
                if (list5 != null) {
                    list4 = list5;
                }
                RomProfile romProfileStoredProfile = (RomProfile) (obj4 instanceof Result.Failure ? null : obj4);
                if (romProfileStoredProfile == null) {
                    ArrayList arrayListPlus = CollectionsKt.plus((Collection) listMergeUeProfiles, (Iterable) listLoadProfiles);
                    int size = arrayListPlus.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= size) {
                            obj2 = null;
                            break;
                        }
                        obj2 = arrayListPlus.get(i4);
                        i4++;
                        RomProfile romProfile3 = (RomProfile) obj2;
                        if (fileCurrent != null) {
                            String boundedText = TuplesKt.readBoundedText(fileCurrent, "profile.sha", PSKKeyManager.MAX_KEY_LENGTH_BYTES);
                            if (Intrinsics.areEqual(boundedText != null ? StringsKt.trim(boundedText).toString() : null, romProfile3.hash)) {
                                break;
                            }
                        }
                        arrayListPlus = arrayListPlus;
                    }
                    romProfileStoredProfile = (RomProfile) obj2;
                    if (romProfileStoredProfile == null) {
                        SimUpgrade simUpgrade2 = JobStore.Companion;
                        MainViewModel$$ExternalSyntheticLambda8 mainViewModel$$ExternalSyntheticLambda8 = new MainViewModel$$ExternalSyntheticLambda8((byte) 19);
                        mainViewModel$$ExternalSyntheticLambda8.f$0 = mainViewModel;
                        VarHandle.storeStoreFence();
                        romProfileStoredProfile = SimUpgrade.storedProfile(fileCurrent, mainViewModel$$ExternalSyntheticLambda8);
                        if (romProfileStoredProfile == null) {
                            ArrayList arrayListPlus2 = CollectionsKt.plus((Collection) listMergeUeProfiles, (Iterable) listLoadProfiles);
                            int size2 = arrayListPlus2.size();
                            int i5 = 0;
                            while (true) {
                                if (i5 >= size2) {
                                    obj3 = null;
                                    break;
                                }
                                obj3 = arrayListPlus2.get(i5);
                                int i6 = i5 + 1;
                                RomProfile romProfile4 = (RomProfile) obj3;
                                if (fileCurrent != null) {
                                    Regex regex = SessionLedger.HEX64;
                                    arrayList = arrayListPlus2;
                                    File file3 = SessionLedger.isReplaceableBeforeWriteOrEngine(fileCurrent, false) ? fileCurrent : null;
                                    i3 = size2;
                                    if (file3 != null) {
                                        JSONObject boundedJson = TuplesKt.readBoundedJson(file3, "session.json", 16384);
                                        if (Intrinsics.areEqual(boundedJson != null ? boundedJson.optString("profile") : null, romProfile4.id)) {
                                            break;
                                        }
                                    }
                                    arrayListPlus2 = arrayList;
                                    size2 = i3;
                                    i5 = i6;
                                } else {
                                    arrayList = arrayListPlus2;
                                    i3 = size2;
                                }
                                arrayListPlus2 = arrayList;
                                size2 = i3;
                                i5 = i6;
                            }
                            romProfileStoredProfile = (RomProfile) obj3;
                            if (romProfileStoredProfile == null) {
                                ArrayList arrayListSelectableProfiles$1 = RomProfileKt.selectableProfiles$1(listMergeUeProfiles, false);
                                ArrayList arrayList2 = new ArrayList();
                                int size3 = arrayListSelectableProfiles$1.size();
                                int i7 = 0;
                                while (i7 < size3) {
                                    Object obj5 = arrayListSelectableProfiles$1.get(i7);
                                    int i8 = i7 + 1;
                                    ArrayList arrayList3 = arrayListSelectableProfiles$1;
                                    RomProfile romProfile5 = (RomProfile) obj5;
                                    if (romProfile5.getVivoRfUpgrade() || mainViewModel.isCnCameraHiddenForDevice(romProfile5, deviceInfoRefreshDeviceInfo, list, fileCurrent)) {
                                        i = size3;
                                        i2 = i8;
                                    } else {
                                        i = size3;
                                        i2 = i8;
                                        if (ResultKt.matchesUe(romProfile5, deviceInfoRefreshDeviceInfo, list4, mainViewModel.getVivoLiveFullRoot(), true)) {
                                            arrayList2.add(obj5);
                                        }
                                    }
                                    arrayListSelectableProfiles$1 = arrayList3;
                                    size3 = i;
                                    i7 = i2;
                                }
                                romProfileStoredProfile = Trace.ueDefaultProfile$default(arrayList2, deviceInfoRefreshDeviceInfo, 0, false, 28);
                                if (romProfileStoredProfile == null) {
                                    try {
                                        objCreateFailure6 = RomProfileKt.defaultProfile(listMergeUeProfiles.isEmpty() ? listLoadProfiles : listMergeUeProfiles, deviceInfoRefreshDeviceInfo);
                                    } catch (Throwable th5) {
                                        objCreateFailure6 = ResultKt.createFailure(th5);
                                    }
                                    if (Result.m691exceptionOrNullimpl(objCreateFailure6) != null) {
                                        Iterator it = listMergeUeProfiles.iterator();
                                        do {
                                            if (!it.hasNext()) {
                                                next = null;
                                                break;
                                            }
                                            next = it.next();
                                        } while (!((RomProfile) next).getModern());
                                        objCreateFailure6 = (RomProfile) next;
                                        if (objCreateFailure6 == null) {
                                            objCreateFailure6 = (RomProfile) CollectionsKt.first(listLoadProfiles);
                                        }
                                    }
                                    romProfileStoredProfile = (RomProfile) objCreateFailure6;
                                }
                            }
                        }
                    }
                    break;
                }
                RomProfile romProfile6 = romProfileStoredProfile;
                if (fileCurrent != null) {
                    if (RomDownloadService.running.get()) {
                        file = null;
                    } else {
                        Regex regex2 = SessionLedger.HEX64;
                        if (SessionLedger.isReplaceableBeforeWriteOrEngine(fileCurrent, true)) {
                            file = fileCurrent;
                        } else {
                            file = null;
                        }
                    }
                    if (file != null) {
                        try {
                            RuntimeStore runtimeStore = mainViewModel.getRuntimeStore();
                            MainViewModel$$ExternalSyntheticLambda8 mainViewModel$$ExternalSyntheticLambda9 = new MainViewModel$$ExternalSyntheticLambda8((byte) 20);
                            mainViewModel$$ExternalSyntheticLambda9.f$0 = mainViewModel;
                            VarHandle.storeStoreFence();
                            romProfile = romProfile6;
                            try {
                                objCreateFailure5 = RuntimeStore.refreshSessionHelper$default(runtimeStore, file, romProfile, mainViewModel$$ExternalSyntheticLambda9, (romProfile6.runtime != null || romProfile6.copiesDevice || romProfile6.getSimUpgrade() || romProfile6.getSuperSync()) ? null : UnsignedKt.load(application, romProfile6), false, 48);
                            } catch (Throwable th6) {
                                th = th6;
                                objCreateFailure5 = ResultKt.createFailure(th);
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            romProfile = romProfile6;
                        }
                        if (objCreateFailure5 instanceof Result.Failure) {
                            objCreateFailure5 = null;
                        }
                        romProfile2 = (RomProfile) objCreateFailure5;
                        if (romProfile2 != null) {
                            obj4 = romProfile2;
                        }
                    } else {
                        romProfile = romProfile6;
                    }
                    romProfile2 = romProfile;
                    break;
                } else {
                    romProfile = romProfile6;
                    romProfile2 = romProfile;
                }
                if (mainViewModel.updateRestorePending && !AppUpdateStore.running.get()) {
                    try {
                        objCreateFailure4 = mainViewModel.updateStore.restore();
                    } catch (Throwable th8) {
                        objCreateFailure4 = ResultKt.createFailure(th8);
                    }
                    resultM690boximpl = Result.m690boximpl(objCreateFailure4);
                    break;
                } else {
                    resultM690boximpl = null;
                }
                Regex regex3 = DownloadState.HOST_LABEL_RE;
                DownloadState downloadStateClearSupersededOemDownloadState = mainViewModel.clearSupersededOemDownloadState(fileCurrent, romProfile2, UnsignedKt.read(application));
                listMergeUeProfiles.getClass();
                romProfile2.getClass();
                MainViewModel.UeHydrationResult ueHydrationResult = new MainViewModel.UeHydrationResult();
                ueHydrationResult.bundled = listLoadProfiles;
                ueHydrationResult.device = deviceInfoRefreshDeviceInfo;
                ueHydrationResult.cachedRt = acceptedCached;
                ueHydrationResult.cachedLite = list3;
                ueHydrationResult.cachedOffers = list;
                ueHydrationResult.merged = listMergeUeProfiles;
                ueHydrationResult.prevJob = fileCurrent;
                ueHydrationResult.recovery = obj4;
                ueHydrationResult.initialProfile = romProfile2;
                ueHydrationResult.savedUpdate = resultM690boximpl;
                ueHydrationResult.savedDownload = downloadStateClearSupersededOemDownloadState;
                VarHandle.storeStoreFence();
                return ueHydrationResult;
        }
    }
}
