package com.xuannguyen.cmtoppo;

import android.app.Application;
import androidx.compose.ui.node.LayoutNode$$ExternalSyntheticLambda1;
import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda3;
import androidx.core.os.BundleKt;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.viewmodel.internal.CloseableCoroutineScope;
import androidx.tracing.Trace;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.CatalogCoordinator;
import com.xuannguyen.cmtoppo.core.DeviceIdentityResolver;
import com.xuannguyen.cmtoppo.core.EnginePackageKt;
import com.xuannguyen.cmtoppo.core.GeneratedX9uSuperSyncSpec;
import com.xuannguyen.cmtoppo.core.ParsedKernelRelease;
import com.xuannguyen.cmtoppo.core.PaymentOrderMonitor;
import com.xuannguyen.cmtoppo.core.ProfileRegistration;
import com.xuannguyen.cmtoppo.core.ReversibleFlowSession;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.RomProfileKt;
import com.xuannguyen.cmtoppo.core.RuntimePackage;
import com.xuannguyen.cmtoppo.core.RuntimeStore;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.SimUpgrade;
import com.xuannguyen.cmtoppo.core.SourceCompatibility;
import com.xuannguyen.cmtoppo.core.UeCatalog;
import com.xuannguyen.cmtoppo.core.UeKernelMismatch;
import com.xuannguyen.cmtoppo.core.UeKernelMismatchKind;
import com.xuannguyen.cmtoppo.core.UeKernelStatusKt;
import com.xuannguyen.cmtoppo.core.UeKernelStatusKt$$ExternalSyntheticLambda1;
import com.xuannguyen.cmtoppo.core.VivoRfUserReplyCommand;
import com.xuannguyen.cmtoppo.service.Access;
import com.xuannguyen.cmtoppo.service.CmtHttpTransport;
import com.xuannguyen.cmtoppo.service.OkHttpTransportAdapter;
import com.xuannguyen.cmtoppo.service.ServiceClient;
import com.xuannguyen.cmtoppo.service.ServiceReceipt;
import com.xuannguyen.cmtoppo.ui.UeWorkflowUiKt;
import java.io.File;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.sync.MutexImpl;
import okhttp3.Cache;
import okhttp3.ConnectionPool;
import okhttp3.OkHttpClient;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.conscrypt.FileClientSessionCache;
import org.conscrypt.ct.CTConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MainViewModel$$ExternalSyntheticLambda4 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ MainViewModel f$0;

    public /* synthetic */ MainViewModel$$ExternalSyntheticLambda4(MainViewModel mainViewModel, byte b) {
        this.$r8$classId = b;
        this.f$0 = mainViewModel;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x0226  */
    /* JADX WARN: Code duplicated, block: B:253:0x0530  */
    /* JADX WARN: Code duplicated, block: B:262:0x054c  */
    /* JADX WARN: Code duplicated, block: B:275:0x057f  */
    /* JADX WARN: Code duplicated, block: B:462:0x08e2  */
    /* JADX WARN: Code duplicated, block: B:522:0x09f5  */
    /* JADX WARN: Code duplicated, block: B:565:0x0abf  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v3, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v22, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v13, types: [java.lang.Comparable] */
    /* JADX WARN: Type inference failed for: r9v14, types: [java.lang.Comparable] */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    private final Object invoke$com$xuannguyen$cmtoppo$MainViewModel$$ExternalSyntheticLambda7() {
        String str;
        ArrayList arrayList;
        char c;
        String str2;
        char c2;
        ?? arrayList2;
        int i;
        int i2;
        String str3;
        String strJoinToString$default;
        UeKernelMismatch ueKernelMismatch;
        ArrayList arrayListTrimWildcardCeiling;
        ArrayList arrayList3;
        ArrayList arrayList4;
        String str4;
        boolean zContains;
        ArrayList arrayList5;
        String str5;
        String str6;
        String strJoinToString$default2;
        List listTake;
        String strJoinToString$default3;
        ArrayList arrayList6;
        ArrayList arrayListTrimWildcardCeiling2;
        ArrayList arrayList7;
        ArrayList arrayList8;
        ArrayList arrayListTrimWildcardCeiling3;
        String str7;
        String str8;
        String str9;
        String upperCase;
        MainViewModel mainViewModel = this.f$0;
        if (!mainViewModel.ue || !mainViewModel.getUeCatalogLive()) {
            return null;
        }
        List availableProfiles = mainViewModel.getAvailableProfiles();
        if (availableProfiles == null || !availableProfiles.isEmpty()) {
            Iterator it = availableProfiles.iterator();
            while (it.hasNext()) {
                if (ResultKt.matchesUe((RomProfile) it.next(), mainViewModel.getInfo(), mainViewModel.getUeKernelRoots(), mainViewModel.getVivoLiveFullRoot(), true)) {
                    return null;
                }
            }
        }
        ArrayList arrayListSelectableProfiles$default = RomProfileKt.selectableProfiles$default(mainViewModel.getProfiles());
        ArrayList arrayList9 = new ArrayList();
        int size = arrayListSelectableProfiles$default.size();
        int i3 = 0;
        boolean z = false;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayListSelectableProfiles$default.get(i4);
            i4++;
            RomProfile romProfile = (RomProfile) obj;
            if (romProfile.getOemEngine() || romProfile.getSuperSync()) {
                if (!MainViewModel.isCnCameraHiddenForDevice$default(mainViewModel, romProfile)) {
                    if (romProfile.getSuperSync() && !romProfile.getVivoRegionSwitch() && !romProfile.getVivoSm31Stage2() && !romProfile.getVivoRfUpgrade() && !romProfile.getVivoPreloadStage2() && !romProfile.getVivoCnCamera() && !romProfile.getVivoZaloAudio() && !romProfile.getVivoDeviceNotice()) {
                        GeneratedX9uSuperSyncSpec generatedX9uSuperSyncSpec = X9uSuperSync.spec;
                        if (X9uSuperSync.shouldOfferCard(mainViewModel.getInfo())) {
                        }
                    }
                    if (!romProfile.isVivo() || ResultKt.vivoDeviceAdmittedForProfile(mainViewModel.getInfo(), romProfile, true)) {
                        arrayList9.add(obj);
                    }
                }
            }
        }
        ArrayList arrayList10 = new ArrayList();
        int size2 = arrayList9.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj2 = arrayList9.get(i5);
            i5++;
            RomProfile romProfile2 = (RomProfile) obj2;
            if (romProfile2.recognizesUe$app(mainViewModel.getInfo().fingerprint, mainViewModel.getInfo().version, mainViewModel.getInfo().projectId) && !ResultKt.acceptsUeKernel(romProfile2, mainViewModel.getInfo(), mainViewModel.getUeKernelRoots(), mainViewModel.getVivoLiveFullRoot())) {
                arrayList10.add(obj2);
            }
        }
        DeviceInfo info = mainViewModel.getInfo();
        List ueKernelRoots = mainViewModel.getUeKernelRoots();
        Regex regex = UeKernelStatusKt.KERNEL_RELEASE_REGEX;
        info.getClass();
        String str10 = info.version;
        char c3 = '.';
        if (arrayList10.isEmpty()) {
            i = 0;
            c2 = '.';
            c = '/';
            ueKernelMismatch = null;
        } else {
            ArrayList arrayList11 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList10));
            int size3 = arrayList10.size();
            int i6 = 0;
            while (i6 < size3) {
                Object obj3 = arrayList10.get(i6);
                i6++;
                arrayList11.add(((RomProfile) obj3).deviceId);
            }
            Set set = CollectionsKt.toSet(arrayList11);
            Pair pairSourceRegionFamily = EnginePackageKt.sourceRegionFamily(str10);
            if (pairSourceRegionFamily == null || (str = (String) pairSourceRegionFamily.first) == null) {
                str = info.region;
            }
            MatcherMatchResult matcherMatchResultFind$default = Regex.find$default(RomProfileKt.FIRMWARE_VERSION_REGEX, str10);
            if (matcherMatchResultFind$default != null) {
                List listSplit$default = StringsKt.split$default(matcherMatchResultFind$default.getValue(), new char[]{'.'});
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default));
                Iterator it2 = listSplit$default.iterator();
                while (it2.hasNext()) {
                    ErrorCode$EnumUnboxingLocalUtility.m((String) it2.next(), arrayList);
                }
            } else {
                arrayList = null;
            }
            Integer num = arrayList != null ? (Integer) CollectionsKt.firstOrNull((List) arrayList) : null;
            c = '/';
            List listSplit$default2 = StringsKt.split$default(info.fingerprint, new char[]{'/'});
            if (listSplit$default2.size() < 3) {
                listSplit$default2 = null;
            }
            if (listSplit$default2 == null || (str2 = (String) listSplit$default2.get(1)) == null || StringsKt.isBlank(str2)) {
                str2 = null;
            }
            ArrayList arrayList12 = new ArrayList();
            for (Object obj4 : ueKernelRoots) {
                char c4 = c3;
                UeCatalog.KernelRoot kernelRoot = (UeCatalog.KernelRoot) obj4;
                String str11 = kernelRoot.deviceId;
                String str12 = kernelRoot.versionMax;
                if (set.contains(str11) && ((str4 = kernelRoot.region) == null || str4.equalsIgnoreCase(str))) {
                    String str13 = kernelRoot.versionMin;
                    if (str13 == null || str12 == null || num == null) {
                        zContains = true;
                    } else {
                        ArrayList arrayListParts = Trace.parts(str13);
                        Integer num2 = arrayListParts != null ? (Integer) CollectionsKt.firstOrNull((List) arrayListParts) : null;
                        ArrayList arrayListParts2 = Trace.parts(str12);
                        Integer num3 = arrayListParts2 != null ? (Integer) CollectionsKt.firstOrNull((List) arrayListParts2) : null;
                        if (num2 == null || num3 == null) {
                            zContains = true;
                        } else {
                            zContains = new IntRange(num2.intValue(), num3.intValue(), 1).contains(num.intValue());
                        }
                    }
                    if (zContains) {
                        arrayList12.add(obj4);
                    }
                }
                c3 = c4;
            }
            c2 = c3;
            if (str2 != null) {
                arrayList2 = new ArrayList();
                int size4 = arrayList12.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj5 = arrayList12.get(i7);
                    i7++;
                    UeCatalog.KernelRoot kernelRoot2 = (UeCatalog.KernelRoot) obj5;
                    if (kernelRoot2.products.isEmpty() || kernelRoot2.products.contains(str2)) {
                        arrayList2.add(obj5);
                    }
                }
            } else {
                arrayList2 = EmptyList.INSTANCE;
            }
            ?? r15 = arrayList12;
            if (!arrayList2.isEmpty()) {
                r15 = arrayList2;
            }
            ListBuilder listBuilderCreateListBuilder = UnsignedKt.createListBuilder();
            Iterator it3 = r15.iterator();
            while (it3.hasNext()) {
                listBuilderCreateListBuilder.addAll(((UeCatalog.KernelRoot) it3.next()).kernels);
            }
            if (listBuilderCreateListBuilder.isEmpty()) {
                int size5 = arrayList10.size();
                int i8 = 0;
                while (i8 < size5) {
                    Object obj6 = arrayList10.get(i8);
                    i8++;
                    RomProfile romProfile3 = (RomProfile) obj6;
                    if (!StringsKt.isBlank(romProfile3.sourceKernel)) {
                        listBuilderCreateListBuilder.add(romProfile3.sourceKernel);
                    }
                }
            }
            List listDistinct = CollectionsKt.distinct(UnsignedKt.build(listBuilderCreateListBuilder));
            ListBuilder listBuilderCreateListBuilder2 = UnsignedKt.createListBuilder();
            int size6 = arrayList10.size();
            int i9 = 0;
            while (i9 < size6) {
                Object obj7 = arrayList10.get(i9);
                i9++;
                String str14 = ((RomProfile) obj7).sourceVersion;
                str14.getClass();
                MatcherMatchResult matcherMatchResultFind$default2 = Regex.find$default(RomProfileKt.FIRMWARE_VERSION_REGEX, str14);
                if (matcherMatchResultFind$default2 != null) {
                    List listSplit$default3 = StringsKt.split$default(matcherMatchResultFind$default2.getValue(), new char[]{c2});
                    ArrayList arrayList13 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default3));
                    Iterator it4 = listSplit$default3.iterator();
                    while (it4.hasNext()) {
                        ErrorCode$EnumUnboxingLocalUtility.m((String) it4.next(), arrayList13);
                    }
                    arrayList4 = arrayList13;
                } else {
                    arrayList4 = null;
                }
                if (arrayList4 != null && (num == null || Intrinsics.areEqual(CollectionsKt.firstOrNull((List) arrayList4), num))) {
                    listBuilderCreateListBuilder2.add(new Pair(arrayList4, CollectionsKt.joinToString$default(arrayList4, ".", null, null, null, 62)));
                }
            }
            Iterator it5 = r15.iterator();
            while (it5.hasNext()) {
                String str15 = ((UeCatalog.KernelRoot) it5.next()).versionMin;
                if (str15 != null) {
                    MatcherMatchResult matcherMatchResultFind$default3 = Regex.find$default(RomProfileKt.FIRMWARE_VERSION_REGEX, str15);
                    if (matcherMatchResultFind$default3 != null) {
                        List listSplit$default4 = StringsKt.split$default(matcherMatchResultFind$default3.getValue(), new char[]{c2});
                        ArrayList arrayList14 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default4));
                        Iterator it6 = listSplit$default4.iterator();
                        while (it6.hasNext()) {
                            ErrorCode$EnumUnboxingLocalUtility.m((String) it6.next(), arrayList14);
                        }
                        arrayList3 = arrayList14;
                    } else {
                        arrayList3 = null;
                    }
                    if (arrayList3 != null && !UeKernelStatusKt.isGenericMajorFloor(arrayList3) && (num == null || Intrinsics.areEqual(CollectionsKt.firstOrNull((List) arrayList3), num))) {
                        listBuilderCreateListBuilder2.add(new Pair(arrayList3, CollectionsKt.joinToString$default(arrayList3, ".", null, null, null, 62)));
                    }
                }
            }
            ListBuilder listBuilderBuild = UnsignedKt.build(listBuilderCreateListBuilder2);
            SaversKt$$ExternalSyntheticLambda3 saversKt$$ExternalSyntheticLambda3 = new SaversKt$$ExternalSyntheticLambda3((byte) 24);
            UeKernelStatusKt$$ExternalSyntheticLambda1 ueKernelStatusKt$$ExternalSyntheticLambda1 = new UeKernelStatusKt$$ExternalSyntheticLambda1(z ? 1 : 0);
            ueKernelStatusKt$$ExternalSyntheticLambda1.f$0 = saversKt$$ExternalSyntheticLambda3;
            VarHandle.storeStoreFence();
            Pair pair = (Pair) CollectionsKt.minWithOrNull(listBuilderBuild, ueKernelStatusKt$$ExternalSyntheticLambda1);
            SaversKt$$ExternalSyntheticLambda3 saversKt$$ExternalSyntheticLambda4 = new SaversKt$$ExternalSyntheticLambda3((byte) 25);
            UeKernelStatusKt$$ExternalSyntheticLambda1 ueKernelStatusKt$$ExternalSyntheticLambda2 = new UeKernelStatusKt$$ExternalSyntheticLambda1((byte) 3);
            ueKernelStatusKt$$ExternalSyntheticLambda2.f$0 = saversKt$$ExternalSyntheticLambda4;
            VarHandle.storeStoreFence();
            Pair pair2 = (Pair) CollectionsKt.maxWithOrNull(listBuilderBuild, ueKernelStatusKt$$ExternalSyntheticLambda2);
            byte b = (arrayList == null || pair == null || UeKernelStatusKt.compareVersionParts(arrayList, (List) pair.first) >= 0) ? (arrayList == null || pair2 == null || UeKernelStatusKt.compareVersionParts(arrayList, (List) pair2.first) <= 0) ? (byte) 0 : (byte) 1 : (byte) -1;
            ParsedKernelRelease kernelRelease = UeKernelStatusKt.parseKernelRelease(info.kernel);
            ArrayList arrayList15 = new ArrayList();
            Iterator it7 = listDistinct.iterator();
            while (it7.hasNext()) {
                ParsedKernelRelease kernelRelease2 = UeKernelStatusKt.parseKernelRelease((String) it7.next());
                if (kernelRelease2 != null) {
                    arrayList15.add(kernelRelease2);
                }
            }
            if (kernelRelease != null) {
                String str16 = kernelRelease.buildFamily;
                Long l = kernelRelease.buildNumber;
                if (arrayList15.isEmpty()) {
                    i = 0;
                    i2 = i;
                } else {
                    ArrayList arrayList16 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList15));
                    int size7 = arrayList15.size();
                    int i10 = 0;
                    while (i10 < size7) {
                        Object obj8 = arrayList15.get(i10);
                        i10++;
                        arrayList16.add(Integer.valueOf(kernelRelease.compareReleaseTo((ParsedKernelRelease) obj8)));
                    }
                    if (arrayList16.isEmpty()) {
                        i = 0;
                        i2 = -1;
                    } else {
                        int size8 = arrayList16.size();
                        int i11 = 0;
                        while (true) {
                            if (i11 < size8) {
                                Object obj9 = arrayList16.get(i11);
                                i11++;
                                if (((Number) obj9).intValue() >= 0) {
                                    if (arrayList16.isEmpty()) {
                                        i = 0;
                                    } else {
                                        int size9 = arrayList16.size();
                                        int i12 = 0;
                                        while (true) {
                                            if (i12 < size9) {
                                                Object obj10 = arrayList16.get(i12);
                                                i12++;
                                                if (((Number) obj10).intValue() <= 0) {
                                                    if (str16 == null || l == null) {
                                                        i = 0;
                                                    } else {
                                                        ArrayList arrayList17 = new ArrayList();
                                                        int size10 = arrayList15.size();
                                                        int i13 = 0;
                                                        while (i13 < size10) {
                                                            Object obj11 = arrayList15.get(i13);
                                                            i13++;
                                                            int i14 = i3;
                                                            ParsedKernelRelease parsedKernelRelease = (ParsedKernelRelease) obj11;
                                                            if (kernelRelease.compareReleaseTo(parsedKernelRelease) == 0 && Intrinsics.areEqual(parsedKernelRelease.buildFamily, str16) && parsedKernelRelease.buildNumber != null) {
                                                                arrayList17.add(obj11);
                                                            }
                                                            i3 = i14;
                                                        }
                                                        i = i3;
                                                        ArrayList arrayList18 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList17));
                                                        int size11 = arrayList17.size();
                                                        while (i3 < size11) {
                                                            Object obj12 = arrayList17.get(i3);
                                                            i3++;
                                                            Long l2 = ((ParsedKernelRelease) obj12).buildNumber;
                                                            l2.getClass();
                                                            arrayList18.add(l2);
                                                        }
                                                        if (!arrayList18.isEmpty()) {
                                                            long jLongValue = l.longValue();
                                                            Iterator it8 = arrayList18.iterator();
                                                            if (!it8.hasNext()) {
                                                                ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$2();
                                                                return null;
                                                            }
                                                            ?? r9 = (Comparable) it8.next();
                                                            while (it8.hasNext()) {
                                                                Comparable comparable = (Comparable) it8.next();
                                                                if (r9.compareTo(comparable) > 0) {
                                                                    r9 = comparable;
                                                                }
                                                            }
                                                            if (jLongValue < ((Number) r9).longValue()) {
                                                                i2 = -1;
                                                            } else if (l.longValue() > ((Number) CollectionsKt.maxOrThrow(arrayList18)).longValue()) {
                                                            }
                                                        }
                                                    }
                                                    i2 = i;
                                                }
                                            } else {
                                                i = 0;
                                            }
                                        }
                                    }
                                    i2 = 1;
                                }
                            } else {
                                i = 0;
                                i2 = -1;
                            }
                        }
                    }
                }
            } else {
                i = 0;
                i2 = i;
            }
            if (pair == null) {
                str3 = null;
            } else {
                Pair pair3 = (arrayList == null || UeKernelStatusKt.compareVersionParts(arrayList, (List) pair.first) >= 0) ? null : pair;
                if (pair3 != null) {
                    str3 = (String) pair3.second;
                } else {
                    str3 = null;
                }
            }
            if (str3 == null || pair2 == null || (arrayListTrimWildcardCeiling = UeKernelStatusKt.trimWildcardCeiling((List) pair2.first)) == null) {
                strJoinToString$default = null;
            } else {
                ArrayList arrayList19 = (arrayListTrimWildcardCeiling.size() < 2 || UeKernelStatusKt.compareVersionParts(arrayListTrimWildcardCeiling, (List) pair.first) <= 0) ? null : arrayListTrimWildcardCeiling;
                if (arrayList19 != null) {
                    strJoinToString$default = CollectionsKt.joinToString$default(arrayList19, ".", null, null, null, 62);
                } else {
                    strJoinToString$default = null;
                }
            }
            ueKernelMismatch = (i2 <= 0 && (i2 >= 0 ? b < 0 : b <= 0)) ? new UeKernelMismatch(UeKernelMismatchKind.OLDER_NEEDS_OTA, str3, strJoinToString$default, 8) : new UeKernelMismatch(UeKernelMismatchKind.NEWER_AWAITING_SERVER, (String) null, (String) null, 14);
        }
        if (ueKernelMismatch != null) {
            return ueKernelMismatch;
        }
        String str17 = mainViewModel.getInfo().fingerprint;
        String str18 = mainViewModel.getInfo().projectId;
        str17.getClass();
        str18.getClass();
        if (DeviceIdentityResolver.hasManifestMismatch(str17, str18)) {
            return null;
        }
        List<UeCatalog.KernelRoot> ueKernelRoots2 = mainViewModel.getUeKernelRoots();
        ArrayList arrayList20 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(ueKernelRoots2));
        for (UeCatalog.KernelRoot kernelRoot3 : ueKernelRoots2) {
            String str19 = kernelRoot3.deviceId;
            String str20 = kernelRoot3.region;
            if (str20 != null) {
                upperCase = str20.toUpperCase(Locale.ROOT);
                upperCase.getClass();
            } else {
                upperCase = null;
            }
            arrayList20.add(new Pair(str19, upperCase));
        }
        Set set2 = CollectionsKt.toSet(arrayList20);
        List profiles = mainViewModel.getProfiles();
        ArrayList arrayList21 = new ArrayList();
        for (Object obj13 : profiles) {
            RomProfile romProfile4 = (RomProfile) obj13;
            boolean oemEngine = romProfile4.getOemEngine();
            String str21 = romProfile4.deviceId;
            if (oemEngine || romProfile4.getSuperSync()) {
                if (romProfile4.getPublicOem() || romProfile4.getSuperSync()) {
                    if (!romProfile4.getOemReady()) {
                        String upperCase2 = romProfile4.getSourceRegion().toUpperCase(Locale.ROOT);
                        upperCase2.getClass();
                        if (set2.contains(new Pair(str21, upperCase2)) || set2.contains(new Pair(str21, null))) {
                        }
                    }
                    if (!MainViewModel.isCnCameraHiddenForDevice$default(mainViewModel, romProfile4)) {
                        if (romProfile4.getSuperSync() && !romProfile4.getVivoRegionSwitch() && !romProfile4.getVivoSm31Stage2() && !romProfile4.getVivoRfUpgrade() && !romProfile4.getVivoPreloadStage2() && !romProfile4.getVivoCnCamera() && !romProfile4.getVivoZaloAudio() && !romProfile4.getVivoDeviceNotice()) {
                            GeneratedX9uSuperSyncSpec generatedX9uSuperSyncSpec2 = X9uSuperSync.spec;
                            if (X9uSuperSync.shouldOfferCard(mainViewModel.getInfo())) {
                            }
                        }
                        if (!romProfile4.isVivo() || ResultKt.vivoDeviceAdmittedForProfile(mainViewModel.getInfo(), romProfile4, true)) {
                            String str22 = mainViewModel.getInfo().fingerprint;
                            String str23 = mainViewModel.getInfo().version;
                            String str24 = mainViewModel.getInfo().projectId;
                            ErrorCode$EnumUnboxingLocalUtility.m(str22, str23, str24);
                            SourceCompatibility sourceCompatibility = (SourceCompatibility) romProfile4.ueSourceCompatibility$delegate.getValue();
                            if (sourceCompatibility != null) {
                                List list = sourceCompatibility.projects;
                                char[] cArr = EnginePackageKt.DISPLAY_LABEL_TRIM;
                                Pair pairSourceRegionFamily2 = EnginePackageKt.sourceRegionFamily(StringsKt.trim(str23, Arrays.copyOf(cArr, cArr.length)));
                                if (pairSourceRegionFamily2 != null && (str8 = (String) pairSourceRegionFamily2.first) != null) {
                                    Pair pair4 = sourceCompatibility.family;
                                    if (pair4 == null || (str9 = (String) pair4.first) == null) {
                                        str9 = sourceCompatibility.sourceRegion;
                                        if (StringsKt.isBlank(str9)) {
                                            str9 = null;
                                        }
                                        if (str9 == null) {
                                        }
                                    }
                                    if (str8.equalsIgnoreCase(str9) && (list.isEmpty() || list.contains(str24))) {
                                        if (sourceCompatibility.productAllowed(str22, str24) && !romProfile4.recognizesUe$app(mainViewModel.getInfo().fingerprint, mainViewModel.getInfo().version, mainViewModel.getInfo().projectId)) {
                                            arrayList21.add(obj13);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        DeviceInfo info2 = mainViewModel.getInfo();
        List ueKernelRoots3 = mainViewModel.getUeKernelRoots();
        info2.getClass();
        String str25 = info2.version;
        if (arrayList21.isEmpty()) {
            return null;
        }
        str25.getClass();
        MatcherMatchResult matcherMatchResultFind$default4 = Regex.find$default(RomProfileKt.FIRMWARE_VERSION_REGEX, str25);
        if (matcherMatchResultFind$default4 != null) {
            String value = matcherMatchResultFind$default4.getValue();
            char[] cArr2 = new char[1];
            cArr2[i] = c2;
            List listSplit$default5 = StringsKt.split$default(value, cArr2);
            arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default5));
            Iterator it9 = listSplit$default5.iterator();
            while (it9.hasNext()) {
                ErrorCode$EnumUnboxingLocalUtility.m((String) it9.next(), arrayList5);
            }
        } else {
            arrayList5 = null;
        }
        if (arrayList5 == null) {
            return null;
        }
        ArrayList arrayList22 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList21));
        int size12 = arrayList21.size();
        int i15 = i;
        while (i15 < size12) {
            Object obj14 = arrayList21.get(i15);
            i15++;
            arrayList22.add(((RomProfile) obj14).deviceId);
        }
        Set set3 = CollectionsKt.toSet(arrayList22);
        Pair pairSourceRegionFamily3 = EnginePackageKt.sourceRegionFamily(str25);
        if (pairSourceRegionFamily3 == null || (str5 = (String) pairSourceRegionFamily3.first) == null) {
            str5 = info2.region;
        }
        String str26 = info2.fingerprint;
        char[] cArr3 = new char[1];
        cArr3[i] = c;
        List listSplit$default6 = StringsKt.split$default(str26, cArr3);
        if (listSplit$default6.size() < 3) {
            listSplit$default6 = null;
        }
        if (listSplit$default6 == null || (str6 = (String) listSplit$default6.get(1)) == null || StringsKt.isBlank(str6)) {
            str6 = null;
        }
        ArrayList arrayList23 = new ArrayList();
        for (Object obj15 : ueKernelRoots3) {
            UeCatalog.KernelRoot kernelRoot4 = (UeCatalog.KernelRoot) obj15;
            String str27 = kernelRoot4.deviceId;
            List list2 = kernelRoot4.products;
            if (set3.contains(str27) && ((str7 = kernelRoot4.region) == null || str7.equalsIgnoreCase(str5))) {
                if (str6 == null || list2.isEmpty() || list2.contains(str6)) {
                    arrayList23.add(obj15);
                }
            }
        }
        ArrayList arrayList24 = new ArrayList();
        ArrayList arrayList25 = new ArrayList();
        int size13 = arrayList21.size();
        int i16 = i;
        while (i16 < size13) {
            Object obj16 = arrayList21.get(i16);
            i16++;
            RomProfile romProfile5 = (RomProfile) obj16;
            JSONObject jSONObjectOptJSONObject = romProfile5.json.optJSONObject("source");
            String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("versionMin") : null;
            if (strOptString == null) {
                strOptString = "";
            }
            ArrayList arrayListParts3 = Trace.parts(strOptString);
            if (arrayListParts3 != null) {
                if (UeKernelStatusKt.isGenericMajorFloor(arrayListParts3)) {
                    arrayListParts3 = null;
                }
                if (arrayListParts3 != null) {
                    arrayList24.add(arrayListParts3);
                }
            }
            JSONObject jSONObjectOptJSONObject2 = romProfile5.json.optJSONObject("source");
            String strOptString2 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("versionMax") : null;
            ArrayList arrayListParts4 = Trace.parts(strOptString2 != null ? strOptString2 : "");
            if (arrayListParts4 != null && (arrayListTrimWildcardCeiling3 = UeKernelStatusKt.trimWildcardCeiling(arrayListParts4)) != null) {
                if (arrayListTrimWildcardCeiling3.size() < 2) {
                    arrayListTrimWildcardCeiling3 = null;
                }
                if (arrayListTrimWildcardCeiling3 != null) {
                    arrayList25.add(arrayListTrimWildcardCeiling3);
                }
            }
            if (romProfile5.getSourceFamilies$app().isEmpty()) {
                ArrayList arrayListParts5 = Trace.parts(romProfile5.sourceVersion);
                if (arrayListParts5 != null) {
                    arrayList24.add(arrayListParts5);
                    arrayList25.add(arrayListParts5);
                }
            } else {
                Iterator it10 = romProfile5.getSourceFamilies$app().iterator();
                while (it10.hasNext()) {
                    String string = StringsKt.trim((String) it10.next()).toString();
                    char[] cArr4 = new char[1];
                    cArr4[i] = c2;
                    List listSplit$default7 = StringsKt.split$default(string, cArr4);
                    int size14 = listSplit$default7.size();
                    if (2 > size14 || size14 >= 5) {
                        arrayList8 = null;
                    } else {
                        arrayList8 = new ArrayList();
                        Iterator it11 = listSplit$default7.iterator();
                        while (it11.hasNext()) {
                            Integer intOrNull = StringsKt__StringsJVMKt.toIntOrNull((String) it11.next());
                            if (intOrNull != null) {
                                arrayList8.add(intOrNull);
                            }
                        }
                        if (arrayList8.size() != listSplit$default7.size()) {
                            arrayList8 = null;
                        }
                    }
                    if (arrayList8 != null) {
                        arrayList24.add(arrayList8);
                        arrayList25.add(arrayList8);
                    }
                }
            }
        }
        int size15 = arrayList23.size();
        int i17 = i;
        while (i17 < size15) {
            Object obj17 = arrayList23.get(i17);
            i17++;
            UeCatalog.KernelRoot kernelRoot5 = (UeCatalog.KernelRoot) obj17;
            String str28 = kernelRoot5.versionMin;
            if (str28 != null) {
                MatcherMatchResult matcherMatchResultFind$default5 = Regex.find$default(RomProfileKt.FIRMWARE_VERSION_REGEX, str28);
                if (matcherMatchResultFind$default5 != null) {
                    String value2 = matcherMatchResultFind$default5.getValue();
                    char[] cArr5 = new char[1];
                    cArr5[i] = c2;
                    List listSplit$default8 = StringsKt.split$default(value2, cArr5);
                    arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default8));
                    Iterator it12 = listSplit$default8.iterator();
                    while (it12.hasNext()) {
                        ErrorCode$EnumUnboxingLocalUtility.m((String) it12.next(), arrayList7);
                    }
                } else {
                    arrayList7 = null;
                }
                if (arrayList7 != null) {
                    if (UeKernelStatusKt.isGenericMajorFloor(arrayList7)) {
                        arrayList7 = null;
                    }
                    if (arrayList7 != null) {
                        arrayList24.add(arrayList7);
                    }
                }
            }
            String str29 = kernelRoot5.versionMax;
            if (str29 != null) {
                MatcherMatchResult matcherMatchResultFind$default6 = Regex.find$default(RomProfileKt.FIRMWARE_VERSION_REGEX, str29);
                if (matcherMatchResultFind$default6 != null) {
                    String value3 = matcherMatchResultFind$default6.getValue();
                    char[] cArr6 = new char[1];
                    cArr6[i] = c2;
                    List listSplit$default9 = StringsKt.split$default(value3, cArr6);
                    arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default9));
                    Iterator it13 = listSplit$default9.iterator();
                    while (it13.hasNext()) {
                        ErrorCode$EnumUnboxingLocalUtility.m((String) it13.next(), arrayList6);
                    }
                } else {
                    arrayList6 = null;
                }
                if (arrayList6 != null && (arrayListTrimWildcardCeiling2 = UeKernelStatusKt.trimWildcardCeiling(arrayList6)) != null) {
                    if (arrayListTrimWildcardCeiling2.size() < 2) {
                        arrayListTrimWildcardCeiling2 = null;
                    }
                    if (arrayListTrimWildcardCeiling2 != null) {
                        arrayList25.add(arrayListTrimWildcardCeiling2);
                    }
                }
            }
        }
        if (arrayList24.isEmpty() && arrayList25.isEmpty()) {
            return null;
        }
        List list3 = (List) CollectionsKt.minWithOrNull(arrayList24, new LayoutNode$$ExternalSyntheticLambda1((byte) 6));
        List list4 = (List) CollectionsKt.maxWithOrNull(arrayList25, new LayoutNode$$ExternalSyntheticLambda1((byte) 7));
        if (list3 != null && UeKernelStatusKt.compareVersionParts(arrayList5, list3) < 0) {
            String strJoinToString$default4 = CollectionsKt.joinToString$default(list3, ".", null, null, null, 62);
            if (list4 == null) {
                strJoinToString$default3 = null;
            } else {
                List list5 = UeKernelStatusKt.compareVersionParts(list4, list3) > 0 ? list4 : null;
                if (list5 != null) {
                    strJoinToString$default3 = CollectionsKt.joinToString$default(list5, ".", null, null, null, 62);
                } else {
                    strJoinToString$default3 = null;
                }
            }
            return new UeKernelMismatch(UeKernelMismatchKind.OLDER_NEEDS_OTA, strJoinToString$default4, strJoinToString$default3, true);
        }
        if (list4 != null) {
            if (list4.size() < arrayList5.size()) {
                listTake = arrayList5;
                listTake = CollectionsKt.take(arrayList5, list4.size());
            }
            listTake = arrayList5;
            if (UeKernelStatusKt.compareVersionParts(listTake, CollectionsKt.take(list4, listTake.size())) > 0) {
                return new UeKernelMismatch(UeKernelMismatchKind.NEWER_AWAITING_SERVER, (String) null, (String) null, 6);
            }
        }
        ParsedKernelRelease kernelRelease3 = UeKernelStatusKt.parseKernelRelease(info2.kernel);
        ArrayList arrayList26 = new ArrayList();
        int size16 = arrayList23.size();
        int i18 = i;
        while (i18 < size16) {
            Object obj18 = arrayList23.get(i18);
            i18++;
            CollectionsKt__MutableCollectionsKt.addAll(((UeCatalog.KernelRoot) obj18).kernels, arrayList26);
        }
        List listDistinct2 = CollectionsKt.distinct(arrayList26);
        ArrayList arrayList27 = new ArrayList();
        Iterator it14 = listDistinct2.iterator();
        while (it14.hasNext()) {
            ParsedKernelRelease kernelRelease4 = UeKernelStatusKt.parseKernelRelease((String) it14.next());
            if (kernelRelease4 != null) {
                arrayList27.add(kernelRelease4);
            }
        }
        if (kernelRelease3 != null && !arrayList27.isEmpty()) {
            if (!arrayList27.isEmpty()) {
                int size17 = arrayList27.size();
                int i19 = i;
                while (i19 < size17) {
                    Object obj19 = arrayList27.get(i19);
                    i19++;
                    if (kernelRelease3.compareReleaseTo((ParsedKernelRelease) obj19) < 0) {
                    }
                }
            }
            UeKernelMismatchKind ueKernelMismatchKind = UeKernelMismatchKind.OLDER_NEEDS_OTA;
            String strJoinToString$default5 = list3 != null ? CollectionsKt.joinToString$default(list3, ".", null, null, null, 62) : null;
            if (list4 == null) {
                strJoinToString$default2 = null;
            } else {
                List list6 = (list3 == null || UeKernelStatusKt.compareVersionParts(list4, list3) <= 0) ? null : list4;
                if (list6 != null) {
                    strJoinToString$default2 = CollectionsKt.joinToString$default(list6, ".", null, null, null, 62);
                } else {
                    strJoinToString$default2 = null;
                }
            }
            return new UeKernelMismatch(ueKernelMismatchKind, strJoinToString$default5, strJoinToString$default2, true);
        }
        return new UeKernelMismatch(UeKernelMismatchKind.NEWER_AWAITING_SERVER, (String) null, (String) null, 6);
    }

    /* JADX WARN: Code duplicated, block: B:141:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:69:0x014a  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws JSONException, IOException {
        Object objCreateFailure;
        ProfileRegistration registration;
        ServiceReceipt serviceReceipt;
        ProfileRegistration registration2;
        boolean z = true;
        int i = 0;
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                File file = this.f$0.runtimeDir;
                byte[] bArrDecode = Base64.getDecoder().decode(BuildConfig.RUNTIME_PUBLIC_KEY);
                bArrDecode.getClass();
                byte[] bArrDecode2 = Base64.getDecoder().decode(BuildConfig.LICENSE_PUBLIC_KEY);
                bArrDecode2.getClass();
                return new RuntimeStore(file, bArrDecode, bArrDecode2, BundleKt.installation(file));
            case 1:
                MainViewModel mainViewModel = this.f$0;
                Application application = mainViewModel.app;
                application.getClass();
                ServiceClient serviceClient = new ServiceClient();
                serviceClient.app = application;
                ConnectionPool connectionPool = new ConnectionPool();
                connectionPool.delegate = application;
                VarHandle.storeStoreFence();
                serviceClient.networkWaiter = connectionPool;
                try {
                    objCreateFailure = application.getNoBackupFilesDir();
                    break;
                } catch (Throwable th) {
                    objCreateFailure = ResultKt.createFailure(th);
                }
                File file2 = (File) (objCreateFailure instanceof Result.Failure ? null : objCreateFailure);
                if (file2 != null) {
                    OkHttpTransportAdapter okHttpTransportAdapter = CmtHttpTransport.sharedOkHttp;
                    okHttpTransportAdapter.getClass();
                    File file3 = new File(file2, "http-cache");
                    if (!Intrinsics.areEqual(okHttpTransportAdapter.cacheDirectory, file3) || okHttpTransportAdapter.baseClient.cache == null) {
                        synchronized (okHttpTransportAdapter.cacheLock) {
                            try {
                                if (!Intrinsics.areEqual(okHttpTransportAdapter.cacheDirectory, file3) || okHttpTransportAdapter.baseClient.cache == null) {
                                    try {
                                        file3.mkdirs();
                                        Cache cache = new Cache(file3);
                                        OkHttpClient.Builder builderNewBuilder = okHttpTransportAdapter.baseClient.newBuilder();
                                        builderNewBuilder.cache = cache;
                                        okHttpTransportAdapter.baseClient = builderNewBuilder.build();
                                        okHttpTransportAdapter.cacheDirectory = file3;
                                    } catch (Throwable th2) {
                                        ResultKt.createFailure(th2);
                                    }
                                    break;
                                }
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    }
                }
                serviceClient.pendingKeyRecoveries = ConcurrentHashMap.newKeySet();
                serviceClient.usdtCreateLocks = new ConcurrentHashMap();
                serviceClient.usdtCreateRecentCache = new ConcurrentHashMap();
                VarHandle.storeStoreFence();
                MainViewModel$$ExternalSyntheticLambda8 mainViewModel$$ExternalSyntheticLambda8 = new MainViewModel$$ExternalSyntheticLambda8((byte) 8);
                mainViewModel$$ExternalSyntheticLambda8.f$0 = mainViewModel;
                VarHandle.storeStoreFence();
                serviceClient.onNetworkWaitChanged = mainViewModel$$ExternalSyntheticLambda8;
                return serviceClient;
            case 2:
                MainViewModel mainViewModel2 = this.f$0;
                CloseableCoroutineScope viewModelScope = ViewModelKt.getViewModelScope(mainViewModel2);
                MainViewModel$jobReconciler$1 mainViewModel$jobReconciler$1 = new MainViewModel$jobReconciler$1();
                mainViewModel$jobReconciler$1.this$0 = mainViewModel2;
                VarHandle.storeStoreFence();
                MainViewModel$$ExternalSyntheticLambda3 mainViewModel$$ExternalSyntheticLambda3 = new MainViewModel$$ExternalSyntheticLambda3((byte) 16);
                CatalogCoordinator catalogCoordinator = new CatalogCoordinator();
                catalogCoordinator.scope = viewModelScope;
                catalogCoordinator.port = mainViewModel$jobReconciler$1;
                catalogCoordinator.clockMs = mainViewModel$$ExternalSyntheticLambda3;
                catalogCoordinator.lock = new MutexImpl();
                catalogCoordinator.catalogCheckedAtMs = Long.MIN_VALUE;
                catalogCoordinator.appUpdateCheckedAtMs = Long.MIN_VALUE;
                catalogCoordinator.inFlightFlows = new HashMap();
                VarHandle.storeStoreFence();
                return catalogCoordinator;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                MainViewModel mainViewModel3 = this.f$0;
                CloseableCoroutineScope viewModelScope2 = ViewModelKt.getViewModelScope(mainViewModel3);
                MainViewModel$jobReconciler$1 mainViewModel$jobReconciler$2 = new MainViewModel$jobReconciler$1();
                mainViewModel$jobReconciler$2.this$0 = mainViewModel3;
                VarHandle.storeStoreFence();
                StateFlowImpl stateFlowImpl = mainViewModel3.inForeground;
                MainViewModel$$ExternalSyntheticLambda3 mainViewModel$$ExternalSyntheticLambda4 = new MainViewModel$$ExternalSyntheticLambda3((byte) 13);
                MainViewModel$$ExternalSyntheticLambda3 mainViewModel$$ExternalSyntheticLambda5 = new MainViewModel$$ExternalSyntheticLambda3((byte) 20);
                PaymentOrderMonitor.AnonymousClass3 anonymousClass3 = new PaymentOrderMonitor.AnonymousClass3(2, false ? 1 : 0, false ? 1 : 0);
                ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
                threadLocalRandomCurrent.getClass();
                stateFlowImpl.getClass();
                PaymentOrderMonitor paymentOrderMonitor = new PaymentOrderMonitor();
                paymentOrderMonitor.scope = viewModelScope2;
                paymentOrderMonitor.port = mainViewModel$jobReconciler$2;
                paymentOrderMonitor.inForeground = stateFlowImpl;
                paymentOrderMonitor.enabled = mainViewModel$$ExternalSyntheticLambda4;
                paymentOrderMonitor.clockMs = mainViewModel$$ExternalSyntheticLambda5;
                paymentOrderMonitor.delayFn = anonymousClass3;
                paymentOrderMonitor.random = threadLocalRandomCurrent;
                paymentOrderMonitor.lock = new Object();
                paymentOrderMonitor.wakeupOrderId = "";
                paymentOrderMonitor.lastPaymentPollAtMs = Long.MIN_VALUE;
                paymentOrderMonitor.lastStatusCheckAtMs = Long.MIN_VALUE;
                VarHandle.storeStoreFence();
                return paymentOrderMonitor;
            case 4:
                MainViewModel mainViewModel4 = this.f$0;
                if (mainViewModel4.getUeCatalogLive() && mainViewModel4.getInfo().isVivo()) {
                    ArrayList arrayListSelectableProfiles$default = RomProfileKt.selectableProfiles$default(mainViewModel4.getProfiles());
                    if (arrayListSelectableProfiles$default.isEmpty()) {
                        z = false;
                    } else {
                        int size = arrayListSelectableProfiles$default.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 >= size) {
                                break;
                            }
                            Object obj = arrayListSelectableProfiles$default.get(i2);
                            i2++;
                            RomProfile romProfile = (RomProfile) obj;
                            if (romProfile.getModern() && romProfile.getVivoRfUpgrade()) {
                                Map map = UeWorkflowUiKt.VN_CARRIER_VOLTE_SMS_MAP;
                                Map map2 = ReversibleFlowSession.BUILTIN_BOM_CAL_PLANS;
                                if (!SimUpgrade.isDeepGnssFlow(romProfile) && ResultKt.vivoDeviceAdmittedForProfile(mainViewModel4.getInfo(), romProfile, true) && ((registration = romProfile.getRegistration()) == null || !registration.requireKernelForSelection || ResultKt.acceptsUeKernel(romProfile, mainViewModel4.getInfo(), mainViewModel4.getUeKernelRoots(), mainViewModel4.getVivoLiveFullRoot()))) {
                                    if (romProfile.recognizes(mainViewModel4.getInfo().fingerprint, mainViewModel4.getInfo().version, mainViewModel4.getInfo().projectId) || romProfile.acceptsArchive(mainViewModel4.getInfo().fingerprint, mainViewModel4.getInfo().version, mainViewModel4.getInfo().projectId)) {
                                    }
                                }
                            }
                        }
                        z = false;
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 5:
                return Boolean.valueOf(Intrinsics.areEqual(this.f$0.getInfo().projectId, "26015"));
            case 6:
                MainViewModel mainViewModel5 = this.f$0;
                if (mainViewModel5.getAccess() != Access.Pending && ((serviceReceipt = mainViewModel5.getServiceReceipt()) == null || !serviceReceipt.activationPending)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 7:
                MainViewModel mainViewModel6 = this.f$0;
                if (!mainViewModel6.getActivationBusy() && !mainViewModel6.getBusy() && !mainViewModel6.currentSessionView$app().workerBlocked) {
                    MainViewModel.activate$default(mainViewModel6, "status", null, null, null, null, null, 126);
                }
                return Unit.INSTANCE;
            case 8:
                this.f$0.broker.close();
                return Unit.INSTANCE;
            case 9:
                return this.f$0.getUeInstallPercent();
            case 10:
                return this.f$0.getVivoRfAiDiagId();
            case 11:
                return Integer.valueOf(this.f$0.reversibleFlowSession.getRfAppliedRev());
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                return (VivoRfUserReplyCommand) this.f$0.pendingVivoRfUserCommand.getAndSet(null);
            case 13:
                MainViewModel mainViewModel7 = this.f$0;
                RuntimePackage runtimePackage = mainViewModel7.getProfile().runtime;
                if (runtimePackage != null) {
                    Regex regex = RuntimePackage.RELEASE_LABEL;
                    String strDeploymentHelperHash = runtimePackage.deploymentHelperHash("run", "");
                    if (strDeploymentHelperHash != null) {
                        return strDeploymentHelperHash;
                    }
                }
                String string = mainViewModel7.getAssetsJson().getString("cmt-core");
                string.getClass();
                return string;
            case 14:
                MainViewModel mainViewModel8 = this.f$0;
                Boolean bool = mainViewModel8.getInfo().vivoZaloAudioOptimized;
                Boolean bool2 = Boolean.TRUE;
                if (!Intrinsics.areEqual(bool, bool2)) {
                    mainViewModel8.setInfo(DeviceInfo.copy$default(mainViewModel8.getInfo(), null, null, bool2, -1, 3071));
                }
                return Unit.INSTANCE;
            case 15:
                MainViewModel mainViewModel9 = this.f$0;
                EmptyList emptyList = EmptyList.INSTANCE;
                mainViewModel9.vivoRfLiveLogs$delegate.setValue(emptyList);
                mainViewModel9.setVivoRfChatMessages(emptyList);
                mainViewModel9.setVivoRfPendingPrompt(null);
                mainViewModel9.vivoRfVerifySummary$delegate.setValue(null);
                mainViewModel9.setVivoRfUnprovisionedVolteSims(emptyList);
                mainViewModel9.vivoRfVerifyRemainingSec$delegate.setValue(0);
                mainViewModel9.vivoRfQuickRecheckRunning$delegate.setValue(Boolean.FALSE);
                mainViewModel9.setVivoRfFollowUpBusy(false);
                mainViewModel9.setVivoRfCanFollowUp(false);
                mainViewModel9.setVivoRfFollowUpRemaining(0);
                mainViewModel9.setVivoRfTelemetryDegraded(false);
                return Unit.INSTANCE;
            case 16:
                MainViewModel mainViewModel10 = this.f$0;
                if (mainViewModel10.getUeCatalogLive() && mainViewModel10.getInfo().isVivo()) {
                    ArrayList arrayListSelectableProfiles$default2 = RomProfileKt.selectableProfiles$default(mainViewModel10.getProfiles());
                    if (arrayListSelectableProfiles$default2.isEmpty()) {
                        z = false;
                    } else {
                        int size2 = arrayListSelectableProfiles$default2.size();
                        int i3 = 0;
                        while (true) {
                            if (i3 >= size2) {
                                break;
                            }
                            Object obj2 = arrayListSelectableProfiles$default2.get(i3);
                            i3++;
                            RomProfile romProfile2 = (RomProfile) obj2;
                            if (romProfile2.getModern()) {
                                Map map3 = UeWorkflowUiKt.VN_CARRIER_VOLTE_SMS_MAP;
                                Map map4 = ReversibleFlowSession.BUILTIN_BOM_CAL_PLANS;
                                if (SimUpgrade.isDeepGnssFlow(romProfile2) && ResultKt.vivoDeviceAdmittedForProfile(mainViewModel10.getInfo(), romProfile2, true) && ((registration2 = romProfile2.getRegistration()) == null || !registration2.requireKernelForSelection || ResultKt.acceptsUeKernel(romProfile2, mainViewModel10.getInfo(), mainViewModel10.getUeKernelRoots(), mainViewModel10.getVivoLiveFullRoot()))) {
                                    if (romProfile2.recognizes(mainViewModel10.getInfo().fingerprint, mainViewModel10.getInfo().version, mainViewModel10.getInfo().projectId) || romProfile2.acceptsArchive(mainViewModel10.getInfo().fingerprint, mainViewModel10.getInfo().version, mainViewModel10.getInfo().projectId)) {
                                    }
                                }
                            }
                        }
                        z = false;
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 17:
                MainViewModel mainViewModel11 = this.f$0;
                if (!mainViewModel11.getUeCatalogLive()) {
                    return EmptyList.INSTANCE;
                }
                ArrayList arrayListSelectableProfiles$default3 = RomProfileKt.selectableProfiles$default(mainViewModel11.getProfiles());
                ArrayList arrayList = new ArrayList();
                int size3 = arrayListSelectableProfiles$default3.size();
                while (i < size3) {
                    Object obj3 = arrayListSelectableProfiles$default3.get(i);
                    i++;
                    RomProfile romProfile3 = (RomProfile) obj3;
                    if (romProfile3.getModern() && !MainViewModel.isCnCameraHiddenForDevice$default(mainViewModel11, romProfile3)) {
                        if (romProfile3.getSuperSync() && !romProfile3.getVivoRegionSwitch() && !romProfile3.getVivoSm31Stage2() && !romProfile3.getVivoRfUpgrade() && !romProfile3.getVivoPreloadStage2() && !romProfile3.getVivoCnCamera() && !romProfile3.getVivoZaloAudio() && !romProfile3.getVivoDeviceNotice()) {
                            GeneratedX9uSuperSyncSpec generatedX9uSuperSyncSpec = X9uSuperSync.spec;
                            if (X9uSuperSync.shouldOfferCard(mainViewModel11.getInfo())) {
                            }
                        }
                        if (!romProfile3.isVivo() || ResultKt.vivoDeviceAdmittedForProfile(mainViewModel11.getInfo(), romProfile3, true)) {
                            ProfileRegistration registration3 = romProfile3.getRegistration();
                            if (registration3 == null || !registration3.requireKernelForSelection || ResultKt.acceptsUeKernel(romProfile3, mainViewModel11.getInfo(), mainViewModel11.getUeKernelRoots(), mainViewModel11.getVivoLiveFullRoot())) {
                                if (romProfile3.recognizes(mainViewModel11.getInfo().fingerprint, mainViewModel11.getInfo().version, mainViewModel11.getInfo().projectId) || romProfile3.acceptsArchive(mainViewModel11.getInfo().fingerprint, mainViewModel11.getInfo().version, mainViewModel11.getInfo().projectId)) {
                                    arrayList.add(obj3);
                                }
                            }
                        }
                    }
                }
                return arrayList;
            case 18:
                return invoke$com$xuannguyen$cmtoppo$MainViewModel$$ExternalSyntheticLambda7();
            case 19:
                this.f$0.setStatus(UiTextKt.text(R.string.status_prepare_rescue, new Object[0]));
                return Unit.INSTANCE;
            case 20:
                return Long.valueOf(DeviceKt.freeBytes(this.f$0.app));
            case 21:
                this.f$0.setStatus(UiTextKt.text(R.string.status_read_source, new Object[0]));
                return Unit.INSTANCE;
            case 22:
                this.f$0.refreshUiDiskSnapshotNow();
                return Unit.INSTANCE;
            case 23:
                this.f$0.refreshUiDiskSnapshotNow();
                return Unit.INSTANCE;
            default:
                this.f$0.refreshUiDiskSnapshotNow();
                return Unit.INSTANCE;
        }
    }

    public /* synthetic */ MainViewModel$$ExternalSyntheticLambda4(byte b) {
        this.$r8$classId = b;
    }
}
