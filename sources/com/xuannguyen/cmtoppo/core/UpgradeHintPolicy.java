package com.xuannguyen.cmtoppo.core;

import com.devsync.app.R;
import com.xuannguyen.cmtoppo.DeviceInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class UpgradeHintPolicy {
    public static final Set ROOT_PREPARE_FAILURE_RESOURCES = ArraysKt.toSet(new Integer[]{Integer.valueOf(R.string.sim_root_failed), Integer.valueOf(R.string.error_root_timeout), Integer.valueOf(R.string.error_root_supervisor_failed), Integer.valueOf(R.string.error_root_probe_unconfirmed), Integer.valueOf(R.string.error_root_health_blocked), Integer.valueOf(R.string.error_root_health_reboot)});

    public static CrossRegionDirection crossRegionDirection(RomProfile romProfile) {
        romProfile.getClass();
        if (romProfile.getVivoRfUpgrade() || romProfile.getVivoSm31Stage2() || romProfile.getVivoPreloadStage2() || romProfile.getVivoCnCamera() || romProfile.getVivoZaloAudio() || romProfile.getVivoDeviceNotice() || romProfile.getVivoRegionSwitch() || romProfile.getSimUpgrade() || Intrinsics.areEqual(romProfile.flow, "sim2")) {
            return null;
        }
        String string = StringsKt.trim(romProfile.getSourceRegion()).toString();
        Locale locale = Locale.ROOT;
        String upperCase = string.toUpperCase(locale);
        upperCase.getClass();
        String upperCase2 = StringsKt.trim(romProfile.getTargetRegion()).toString().toUpperCase(locale);
        upperCase2.getClass();
        if (upperCase.equals("CN") && upperCase2.equals("GLO")) {
            return CrossRegionDirection.CN_TO_GLO;
        }
        if (upperCase.equals("GLO") && upperCase2.equals("CN")) {
            return CrossRegionDirection.GLO_TO_CN;
        }
        return null;
    }

    public static String formatDeviceSupportSummary(DeviceInfo deviceInfo, String str) {
        deviceInfo.getClass();
        str.getClass();
        List listListOf = UnsignedKt.listOf((Object[]) new String[]{str, deviceInfo.name, deviceInfo.version, deviceInfo.kernel});
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf));
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.trim((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return CollectionsKt.joinToString$default(arrayList2, " · ", null, null, null, 62);
    }

    public static boolean isRootPrepareFailure(int i, String str) {
        str.getClass();
        return ROOT_PREPARE_FAILURE_RESOURCES.contains(Integer.valueOf(i)) || StringsKt.contains(str, "CMT_P98260_ROOT_FAILED", false) || StringsKt.contains(str, "CMT_ROOT_PROBE_UNCONFIRMED", false) || StringsKt.contains(str, "CMT_ROOT_HEALTH_", false) || StringsKt.contains(str, "kernel_match=0", false) || StringsKt.contains(str, "slide-init-failed", false);
    }
}
