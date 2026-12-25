package com.xuannguyen.cmtoppo;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import com.xuannguyen.cmtoppo.core.ErrorReport;
import com.xuannguyen.cmtoppo.core.PrivateCacheFailure;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.RuntimePackage;
import com.xuannguyen.cmtoppo.core.UeCatalog;
import com.xuannguyen.cmtoppo.service.RuntimeCatalogFetch;
import com.xuannguyen.cmtoppo.service.ServiceClient;
import java.time.Instant;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.conscrypt.PSKKeyManager;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainViewModel$fetchFullRuntimeSingleFlow$outcome$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ boolean $bypassEtag;
    public final /* synthetic */ String $device;
    public final /* synthetic */ long $expectedLiteRev;
    public final /* synthetic */ String $family;
    public final /* synthetic */ String $flowEtagId;
    public final /* synthetic */ String $flowEtagScope;
    public final /* synthetic */ String $region;
    public final /* synthetic */ String $targetId;
    public /* synthetic */ Object L$0;
    public final /* synthetic */ MainViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$fetchFullRuntimeSingleFlow$outcome$1(MainViewModel mainViewModel, long j, boolean z, String str, String str2, String str3, String str4, String str5, String str6, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mainViewModel;
        this.$expectedLiteRev = j;
        this.$bypassEtag = z;
        this.$flowEtagId = str;
        this.$flowEtagScope = str2;
        this.$targetId = str3;
        this.$region = str4;
        this.$device = str5;
        this.$family = str6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MainViewModel$fetchFullRuntimeSingleFlow$outcome$1 mainViewModel$fetchFullRuntimeSingleFlow$outcome$1 = new MainViewModel$fetchFullRuntimeSingleFlow$outcome$1(this.this$0, this.$expectedLiteRev, this.$bypassEtag, this.$flowEtagId, this.$flowEtagScope, this.$targetId, this.$region, this.$device, this.$family, continuation);
        mainViewModel$fetchFullRuntimeSingleFlow$outcome$1.L$0 = obj;
        return mainViewModel$fetchFullRuntimeSingleFlow$outcome$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MainViewModel$fetchFullRuntimeSingleFlow$outcome$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i;
        Object objCreateFailure;
        Object next;
        boolean z;
        Pair pair;
        Pair pair2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        ResultKt.throwOnFailure(obj);
        MainViewModel mainViewModel = this.this$0;
        long j = this.$expectedLiteRev;
        boolean z2 = this.$bypassEtag;
        String str = this.$flowEtagId;
        String str2 = this.$flowEtagScope;
        String str3 = this.$targetId;
        String str4 = this.$region;
        String str5 = this.$device;
        String str6 = this.$family;
        try {
            List listProfiles = mainViewModel.getRuntimeStore().profiles(mainViewModel.bundledProfiles);
            Iterator it = listProfiles.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                RomProfile romProfile = (RomProfile) next;
                if (Intrinsics.areEqual(romProfile.id, str3) && romProfile.runtime != null) {
                    break;
                }
            }
            RomProfile romProfile2 = (RomProfile) next;
            if (romProfile2 != null) {
                RuntimePackage runtimePackage = romProfile2.runtime;
                runtimePackage.getClass();
                if (runtimePackage.revision >= j) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            String strEtag = (z2 || !z) ? null : mainViewModel.ueStore.etag(str, str2);
            ServiceClient serviceClient = mainViewModel.getServiceClient();
            String str7 = mainViewModel.getRuntimeStore().installationHash;
            RomProfile profile = mainViewModel.getProfile();
            serviceClient.getClass();
            str3.getClass();
            str7.getClass();
            i = 0;
            try {
                RuntimeCatalogFetch runtimeCatalogFetchRuntimeCatalogFetch$default = ServiceClient.runtimeCatalogFetch$default(serviceClient, str7, profile, str4, str5, str6, strEtag, str3, 64);
                if (runtimeCatalogFetchRuntimeCatalogFetch$default.notModified && z) {
                    String str8 = runtimeCatalogFetchRuntimeCatalogFetch$default.etag;
                    if (str8 != null) {
                        mainViewModel.ueStore.saveEtag(str, str2, str8);
                    }
                    pair2 = null;
                    pair = null;
                } else {
                    String str9 = runtimeCatalogFetchRuntimeCatalogFetch$default.body;
                    if (str9 == null) {
                        throw new IllegalStateException("Empty single-flow runtime catalog response");
                    }
                    ErrorState errorState = mainViewModel.ueStore;
                    byte[] ueKey = mainViewModel.getUeKey();
                    ueKey.getClass();
                    Instant instantNow = Instant.now();
                    instantNow.getClass();
                    UeCatalog.Accepted acceptedVerifyOnly = errorState.verifyOnly(str9, ueKey, instantNow);
                    pair = !acceptedVerifyOnly.kernelRoots.isEmpty() ? new Pair(new Long(acceptedVerifyOnly.version), acceptedVerifyOnly.kernelRoots) : null;
                    pair2 = !acceptedVerifyOnly.upgradeHints.isEmpty() ? new Pair(new Long(acceptedVerifyOnly.version), acceptedVerifyOnly.upgradeHints) : null;
                    listProfiles = mainViewModel.getRuntimeStore().accept(acceptedVerifyOnly.itemsJson(), mainViewModel.bundledProfiles);
                    mainViewModel.ueStore.saveEtag(str, str2, runtimeCatalogFetchRuntimeCatalogFetch$default.etag);
                }
                List list = listProfiles;
                mainViewModel.lastRuntimeFlowFailure = null;
                objCreateFailure = Result.m690boximpl(new Triple(mainViewModel.mergeUeProfiles(list, mainViewModel.ueLiteRuntimes, mainViewModel.bundledProfiles), pair, pair2));
            } catch (Throwable th) {
                th = th;
                objCreateFailure = ResultKt.createFailure(th);
            }
        } catch (Throwable th2) {
            th = th2;
            i = 0;
        }
        MainViewModel mainViewModel2 = this.this$0;
        String str10 = this.$targetId;
        Throwable thM691exceptionOrNullimpl = Result.m691exceptionOrNullimpl(objCreateFailure);
        if (thM691exceptionOrNullimpl == null) {
            return objCreateFailure;
        }
        if (thM691exceptionOrNullimpl instanceof PrivateCacheFailure) {
            throw thM691exceptionOrNullimpl;
        }
        mainViewModel2.lastRuntimeFlowFailure = thM691exceptionOrNullimpl;
        UiText uiTextText = UiTextKt.text(MainViewModelKt.runtimeCatalogErrorRes(thM691exceptionOrNullimpl), new Object[i]);
        String simpleName = thM691exceptionOrNullimpl.getClass().getSimpleName();
        List list2 = ErrorReport.files;
        String message = thM691exceptionOrNullimpl.getMessage();
        if (message == null) {
            message = "";
        }
        String strTake = StringsKt.take(PSKKeyManager.MAX_KEY_LENGTH_BYTES, ErrorReport.redact$app(message));
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("Runtime flow(", str10, "): ", simpleName, " ");
        sbM3m.append(strTake);
        mainViewModel2.log(UiText.copy$default(uiTextText, 0, null, sbM3m.toString(), null, 11), true);
        return Result.m690boximpl(ResultKt.createFailure(thM691exceptionOrNullimpl));
    }
}
