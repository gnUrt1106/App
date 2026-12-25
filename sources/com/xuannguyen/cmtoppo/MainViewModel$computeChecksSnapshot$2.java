package com.xuannguyen.cmtoppo;

import android.app.Application;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.EnginePackage;
import com.xuannguyen.cmtoppo.core.JobStore;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.RuntimePackage;
import com.xuannguyen.cmtoppo.core.UeCatalog;
import com.xuannguyen.cmtoppo.download.RomSource;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainViewModel$computeChecksSnapshot$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ DeviceInfo $device;
    public final /* synthetic */ boolean $liveRootSnapshot;
    public final /* synthetic */ boolean $localPrep;
    public final /* synthetic */ boolean $probed;
    public final /* synthetic */ boolean $ready;
    public final /* synthetic */ boolean $replaceable;
    public final /* synthetic */ List $rootsSnapshot;
    public final /* synthetic */ RomProfile $selected;
    public final /* synthetic */ File $session;
    public final /* synthetic */ boolean $targetWipe;
    public /* synthetic */ Object L$0;
    public final /* synthetic */ MainViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$computeChecksSnapshot$2(RomProfile romProfile, boolean z, boolean z2, File file, DeviceInfo deviceInfo, MainViewModel mainViewModel, boolean z3, List list, boolean z4, boolean z5, boolean z6, Continuation continuation) {
        super(2, continuation);
        this.$selected = romProfile;
        this.$localPrep = z;
        this.$ready = z2;
        this.$session = file;
        this.$device = deviceInfo;
        this.this$0 = mainViewModel;
        this.$replaceable = z3;
        this.$rootsSnapshot = list;
        this.$liveRootSnapshot = z4;
        this.$probed = z5;
        this.$targetWipe = z6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MainViewModel$computeChecksSnapshot$2 mainViewModel$computeChecksSnapshot$2 = new MainViewModel$computeChecksSnapshot$2(this.$selected, this.$localPrep, this.$ready, this.$session, this.$device, this.this$0, this.$replaceable, this.$rootsSnapshot, this.$liveRootSnapshot, this.$probed, this.$targetWipe, continuation);
        mainViewModel$computeChecksSnapshot$2.L$0 = obj;
        return mainViewModel$computeChecksSnapshot$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MainViewModel$computeChecksSnapshot$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:105:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:107:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:110:0x01de  */
    /* JADX WARN: Code duplicated, block: B:111:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:114:0x0204  */
    /* JADX WARN: Code duplicated, block: B:115:0x0207  */
    /* JADX WARN: Code duplicated, block: B:118:0x0249  */
    /* JADX WARN: Code duplicated, block: B:119:0x024b  */
    /* JADX WARN: Code duplicated, block: B:123:0x0277  */
    /* JADX WARN: Code duplicated, block: B:126:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:127:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:131:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:136:0x0314  */
    /* JADX WARN: Code duplicated, block: B:54:0x00de  */
    /* JADX WARN: Code duplicated, block: B:90:0x013b  */
    /* JADX WARN: Code duplicated, block: B:96:0x01a0  */
    /* JADX WARN: Instruction removed from duplicated block: B:119:0x024b, please report this as an issue */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        int iBatteryLevel;
        int iMinimumBattery;
        boolean z4;
        long jRequiredStorageBytes$default;
        boolean z5;
        boolean z6;
        int i;
        boolean z7;
        long jFreeBytes;
        boolean z8;
        String str2;
        boolean z9;
        int i2;
        ArrayList arrayList;
        Object objCreateFailure;
        boolean zMatchesUe;
        List enginePackages;
        Object next;
        Object objCreateFailure2;
        RomSource romSource;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        ResultKt.throwOnFailure(obj);
        RomProfile romProfile = this.$selected;
        boolean z10 = romProfile.copiesDevice;
        DeviceInfo deviceInfo = this.$device;
        long jLongValue = 0;
        MainViewModel mainViewModel = this.this$0;
        if (!z10 && !this.$localPrep && !this.$ready) {
            RuntimePackage runtimePackage = romProfile.runtime;
            if (runtimePackage == null || (enginePackages = runtimePackage.getEnginePackages()) == null) {
                UeCatalog.LiteRuntime liteRuntime = romProfile.ueLite;
                enginePackages = liteRuntime != null ? liteRuntime.enginePackages : null;
            }
            if (enginePackages == null) {
                enginePackages = EmptyList.INSTANCE;
            }
            Iterator it = enginePackages.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((EnginePackage) next).matches(deviceInfo, this.$targetWipe, null, null));
            EnginePackage enginePackage = (EnginePackage) next;
            if (enginePackage == null || (romSource = enginePackage.archive) == null) {
                try {
                    objCreateFailure2 = new Long(UnsignedKt.load(mainViewModel.app, romProfile).bytes);
                } catch (Throwable th) {
                    objCreateFailure2 = ResultKt.createFailure(th);
                }
                Object l = new Long(0L);
                if (objCreateFailure2 instanceof Result.Failure) {
                    objCreateFailure2 = l;
                }
                jLongValue = ((Number) objCreateFailure2).longValue();
            } else {
                jLongValue = romSource.bytes;
            }
        }
        JobStore jobStore = mainViewModel.sessionStateStore.jobStore(romProfile);
        boolean z11 = mainViewModel.ue;
        Regex regex = MainViewModelKt.TICKET_CODE_REGEX;
        deviceInfo.getClass();
        String str3 = deviceInfo.kernel;
        String str4 = deviceInfo.version;
        String str5 = deviceInfo.projectId;
        String str6 = deviceInfo.fingerprint;
        boolean z12 = this.$liveRootSnapshot;
        List list = this.$rootsSnapshot;
        long j = jLongValue;
        boolean z13 = this.$replaceable;
        File file = this.$session;
        if (file != null) {
            try {
                objCreateFailure = Boolean.valueOf(!Files.notExists(new File(file, "done").toPath(), LinkOption.NOFOLLOW_LINKS));
            } catch (Throwable th2) {
                objCreateFailure = ResultKt.createFailure(th2);
            }
            Object obj2 = Boolean.FALSE;
            z = z13;
            if (objCreateFailure instanceof Result.Failure) {
                objCreateFailure = obj2;
            }
            if (!((Boolean) objCreateFailure).booleanValue()) {
                if (!jobStore.sourceMatches(file, deviceInfo)) {
                    z2 = true;
                } else if (!z) {
                    if (!z11) {
                        zMatchesUe = romProfile.matches(str6, str3, str4, str5);
                    } else if ((romProfile.getOemEngine() || romProfile.getSuperSync()) && ((list == null || list.isEmpty()) && !z12)) {
                        boolean z14 = !romProfile.isVivo() || ResultKt.vivoDeviceAdmittedForProfile(deviceInfo, romProfile, false);
                        if (!romProfile.runtimeReady || !z14 || !romProfile.recognizesUe$app(str6, str4, str5)) {
                            z2 = true;
                        }
                    } else {
                        zMatchesUe = ResultKt.matchesUe(romProfile, deviceInfo, list, z12, false);
                    }
                    z2 = !zMatchesUe;
                }
            }
            Application application = mainViewModel.app;
            boolean connectionReady = mainViewModel.getConnectionReady();
            if (file != null || z) {
                z3 = true;
            } else {
                z3 = false;
            }
            Regex regex2 = DeviceKt.PARTITION_DATE_REGEX;
            application.getClass();
            str = deviceInfo.slot;
            iBatteryLevel = DeviceKt.batteryLevel(application);
            iMinimumBattery = DeviceKt.minimumBattery(romProfile.id);
            boolean z15 = z3;
            boolean z16 = this.$ready;
            z4 = z2;
            jRequiredStorageBytes$default = DeviceKt.requiredStorageBytes$default(romProfile, z16, j, null, this.$localPrep, 8);
            CheckKind checkKind = CheckKind.Device;
            boolean zMatchesUe2 = ResultKt.matchesUe(romProfile, deviceInfo, list, z12, z15);
            str4.getClass();
            Check check = new Check(checkKind, zMatchesUe2, new UiText(0, (List) null, str4, 11), false);
            CheckKind checkKind2 = CheckKind.Kernel;
            if (ResultKt.acceptsUeKernel(romProfile, deviceInfo, list, z12) || !DeviceKt.kernelPageSizeAllowed(deviceInfo.pageSize, romProfile)) {
                z5 = false;
            } else {
                z5 = true;
            }
            str3.getClass();
            Check check2 = new Check(checkKind2, z5, new UiText(0, (List) null, str3, 11), false);
            CheckKind checkKind3 = CheckKind.Boot;
            if (DeviceKt.bootStateAllowed(deviceInfo, romProfile) || !deviceInfo.bootCompleted) {
                z6 = false;
            } else {
                z6 = true;
            }
            if (DeviceKt.allowUnlockedBoot(romProfile)) {
                i = R.string.check_boot_realme_detail;
            } else {
                i = R.string.check_boot_detail;
            }
            Check check3 = new Check(checkKind3, z6, UiTextKt.text(i, new Object[0]), false);
            CheckKind checkKind4 = CheckKind.Battery;
            if (iBatteryLevel >= iMinimumBattery) {
                z7 = true;
            } else {
                z7 = false;
            }
            Check check4 = new Check(checkKind4, z7, UiTextKt.text(R.string.check_battery_detail, Integer.valueOf(iBatteryLevel), Integer.valueOf(iMinimumBattery)), false);
            jFreeBytes = DeviceKt.freeBytes(application);
            CheckKind checkKind5 = CheckKind.Storage;
            if (jFreeBytes >= jRequiredStorageBytes$default) {
                z8 = true;
            } else {
                z8 = false;
            }
            Check check5 = new Check(checkKind5, z8, UiTextKt.text(R.string.check_storage_detail, Double.valueOf(jFreeBytes / 1.0E9d), Double.valueOf(jRequiredStorageBytes$default / 1.0E9d)), false);
            CheckKind checkKind6 = CheckKind.Slot;
            boolean zContains = UnsignedKt.listOf((Object[]) new String[]{"A", "B"}).contains(str);
            if (romProfile.getSameSlot()) {
                str2 = str;
            } else {
                str2 = str + " → " + deviceInfo.getOtherSlot();
            }
            str2.getClass();
            Check check6 = new Check(checkKind6, zContains, new UiText(0, (List) null, str2, 11), false);
            CheckKind checkKind7 = CheckKind.Rom;
            if (!z10) {
                str4 = romProfile.targetVersion;
            }
            str4.getClass();
            Check check7 = new Check(checkKind7, z16, new UiText(0, (List) null, str4, 11), false);
            Check check8 = new Check(CheckKind.Connection, connectionReady, UiTextKt.text(R.string.check_connection_detail, new Object[0]), false);
            CheckKind checkKind8 = CheckKind.Root;
            z9 = this.$probed;
            if (z9) {
                i2 = R.string.check_root_verified;
            } else {
                i2 = R.string.check_root_pending;
            }
            List<Check> listListOf = UnsignedKt.listOf((Object[]) new Check[]{check, check2, check3, check4, check5, check6, check7, check8, new Check(checkKind8, z9, UiTextKt.text(i2, new Object[0]), !z9), new Check(CheckKind.Snapshot, false, UiTextKt.text(R.string.check_snapshot_detail, new Object[0]), true)});
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf));
            for (Check checkCopy$default : listListOf) {
                if (!z4 && checkCopy$default.kind == CheckKind.Device) {
                    checkCopy$default = Check.copy$default(checkCopy$default, false, UiTextKt.text(R.string.error_session_source_changed, new Object[0]), 9);
                }
                arrayList.add(checkCopy$default);
            }
            MainViewModel.ChecksSnapshot checksSnapshot = new MainViewModel.ChecksSnapshot();
            checksSnapshot.archiveBytes = j;
            checksSnapshot.sourceChanged = z4;
            checksSnapshot.conditions = arrayList;
            VarHandle.storeStoreFence();
            return checksSnapshot;
        }
        z = z13;
        z2 = false;
        Application application2 = mainViewModel.app;
        boolean connectionReady2 = mainViewModel.getConnectionReady();
        if (file != null) {
            z3 = true;
        } else {
            z3 = true;
        }
        Regex regex3 = DeviceKt.PARTITION_DATE_REGEX;
        application2.getClass();
        str = deviceInfo.slot;
        iBatteryLevel = DeviceKt.batteryLevel(application2);
        iMinimumBattery = DeviceKt.minimumBattery(romProfile.id);
        boolean z17 = z3;
        boolean z18 = this.$ready;
        z4 = z2;
        jRequiredStorageBytes$default = DeviceKt.requiredStorageBytes$default(romProfile, z18, j, null, this.$localPrep, 8);
        CheckKind checkKind9 = CheckKind.Device;
        boolean zMatchesUe3 = ResultKt.matchesUe(romProfile, deviceInfo, list, z12, z17);
        str4.getClass();
        Check check9 = new Check(checkKind9, zMatchesUe3, new UiText(0, (List) null, str4, 11), false);
        CheckKind checkKind10 = CheckKind.Kernel;
        if (ResultKt.acceptsUeKernel(romProfile, deviceInfo, list, z12)) {
            z5 = false;
        } else {
            z5 = false;
        }
        str3.getClass();
        Check check10 = new Check(checkKind10, z5, new UiText(0, (List) null, str3, 11), false);
        CheckKind checkKind11 = CheckKind.Boot;
        if (DeviceKt.bootStateAllowed(deviceInfo, romProfile)) {
            z6 = false;
        } else {
            z6 = false;
        }
        if (DeviceKt.allowUnlockedBoot(romProfile)) {
            i = R.string.check_boot_realme_detail;
        } else {
            i = R.string.check_boot_detail;
        }
        Check check11 = new Check(checkKind11, z6, UiTextKt.text(i, new Object[0]), false);
        CheckKind checkKind12 = CheckKind.Battery;
        if (iBatteryLevel >= iMinimumBattery) {
            z7 = true;
        } else {
            z7 = false;
        }
        Check check12 = new Check(checkKind12, z7, UiTextKt.text(R.string.check_battery_detail, Integer.valueOf(iBatteryLevel), Integer.valueOf(iMinimumBattery)), false);
        jFreeBytes = DeviceKt.freeBytes(application2);
        CheckKind checkKind13 = CheckKind.Storage;
        if (jFreeBytes >= jRequiredStorageBytes$default) {
            z8 = true;
        } else {
            z8 = false;
        }
        Check check13 = new Check(checkKind13, z8, UiTextKt.text(R.string.check_storage_detail, Double.valueOf(jFreeBytes / 1.0E9d), Double.valueOf(jRequiredStorageBytes$default / 1.0E9d)), false);
        CheckKind checkKind14 = CheckKind.Slot;
        boolean zContains2 = UnsignedKt.listOf((Object[]) new String[]{"A", "B"}).contains(str);
        if (romProfile.getSameSlot()) {
            str2 = str;
        } else {
            str2 = str + " → " + deviceInfo.getOtherSlot();
        }
        str2.getClass();
        Check check14 = new Check(checkKind14, zContains2, new UiText(0, (List) null, str2, 11), false);
        CheckKind checkKind15 = CheckKind.Rom;
        if (!z10) {
            str4 = romProfile.targetVersion;
        }
        str4.getClass();
        Check check15 = new Check(checkKind15, z18, new UiText(0, (List) null, str4, 11), false);
        Check check16 = new Check(CheckKind.Connection, connectionReady2, UiTextKt.text(R.string.check_connection_detail, new Object[0]), false);
        CheckKind checkKind16 = CheckKind.Root;
        z9 = this.$probed;
        if (z9) {
            i2 = R.string.check_root_verified;
        } else {
            i2 = R.string.check_root_pending;
        }
        List<Check> listListOf2 = UnsignedKt.listOf((Object[]) new Check[]{check9, check10, check11, check12, check13, check14, check15, check16, new Check(checkKind16, z9, UiTextKt.text(i2, new Object[0]), !z9), new Check(CheckKind.Snapshot, false, UiTextKt.text(R.string.check_snapshot_detail, new Object[0]), true)});
        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf2));
        while (r0.hasNext()) {
            if (!z4) {
            }
            arrayList.add(checkCopy$default);
        }
        MainViewModel.ChecksSnapshot checksSnapshot2 = new MainViewModel.ChecksSnapshot();
        checksSnapshot2.archiveBytes = j;
        checksSnapshot2.sourceChanged = z4;
        checksSnapshot2.conditions = arrayList;
        VarHandle.storeStoreFence();
        return checksSnapshot2;
    }
}
