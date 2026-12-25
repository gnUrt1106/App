package com.xuannguyen.cmtoppo.core;

import android.content.pm.PackageInfo;
import java.io.File;
import java.util.Comparator;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.conscrypt.ct.CTConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RuntimeStore$profiles$$inlined$sortedBy$1 implements Comparator {
    public final /* synthetic */ byte $r8$classId;

    public /* synthetic */ RuntimeStore$profiles$$inlined$sortedBy$1(byte b) {
        this.$r8$classId = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3 = 2;
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                RuntimePackage runtimePackage = ((RomProfile) obj).runtime;
                Integer numValueOf = Integer.valueOf(runtimePackage != null ? runtimePackage.order : 0);
                RuntimePackage runtimePackage2 = ((RomProfile) obj2).runtime;
                return ResultKt.compareValues(numValueOf, Integer.valueOf(runtimePackage2 != null ? runtimePackage2.order : 0));
            case 1:
                return ResultKt.compareValues(((JSONObject) obj).getString("name"), ((JSONObject) obj2).getString("name"));
            case 2:
                RomProfile primary = ((UeTargetCard) obj).getDefaultGroup().getPrimary();
                if (primary.getVivoRfUpgrade() || primary.getVivoSm31Stage2() || primary.getVivoPreloadStage2()) {
                    i = 0;
                } else if (primary.isVivoDeviceNoticeFamily()) {
                    i = 1;
                } else if (primary.getVivoCnCamera()) {
                    i = 2;
                } else if (primary.getVivoZaloAudio()) {
                    i = 3;
                } else if (primary.getVivoRegionSwitch()) {
                    i = 4;
                } else {
                    i = Intrinsics.areEqual(primary.flow, "global_to_cn") ? 6 : 5;
                }
                Integer numValueOf2 = Integer.valueOf(i);
                RomProfile primary2 = ((UeTargetCard) obj2).getDefaultGroup().getPrimary();
                if (primary2.getVivoRfUpgrade() || primary2.getVivoSm31Stage2() || primary2.getVivoPreloadStage2()) {
                    i3 = 0;
                } else if (primary2.isVivoDeviceNoticeFamily()) {
                    i3 = 1;
                } else if (!primary2.getVivoCnCamera()) {
                    if (primary2.getVivoZaloAudio()) {
                        i3 = 3;
                    } else if (primary2.getVivoRegionSwitch()) {
                        i3 = 4;
                    } else {
                        i3 = Intrinsics.areEqual(primary2.flow, "global_to_cn") ? 6 : 5;
                    }
                }
                return ResultKt.compareValues(numValueOf2, Integer.valueOf(i3));
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                return ResultKt.compareValues(((File) obj).getName(), ((File) obj2).getName());
            case 4:
                return ResultKt.compareValues(((PackageInfo) obj).packageName, ((PackageInfo) obj2).packageName);
            case 5:
                return ResultKt.compareValues(((File) obj).getName(), ((File) obj2).getName());
            case 6:
                return ResultKt.compareValues(Long.valueOf(((RomImage) obj2).bytes), Long.valueOf(((RomImage) obj).bytes));
            case 7:
                return ResultKt.compareValues(Boolean.valueOf(!((RomProfile) obj).getModern()), Boolean.valueOf(!((RomProfile) obj2).getModern()));
            case 8:
                RuntimePackage runtimePackage3 = ((RomProfile) obj).runtime;
                Integer numValueOf3 = Integer.valueOf(runtimePackage3 != null ? runtimePackage3.order : 0);
                RuntimePackage runtimePackage4 = ((RomProfile) obj2).runtime;
                return ResultKt.compareValues(numValueOf3, Integer.valueOf(runtimePackage4 != null ? runtimePackage4.order : 0));
            case 9:
                return ResultKt.compareValues(Long.valueOf(((SessionStateStore.ParsedLogEntry) obj).timestamp), Long.valueOf(((SessionStateStore.ParsedLogEntry) obj2).timestamp));
            case 10:
                String str = (String) obj;
                if (Intrinsics.areEqual(str, "snapshot")) {
                    i2 = 0;
                } else {
                    i2 = Intrinsics.areEqual(str, "engine") ? 1 : 2;
                }
                Integer numValueOf4 = Integer.valueOf(i2);
                String str2 = (String) obj2;
                if (Intrinsics.areEqual(str2, "snapshot")) {
                    i3 = 0;
                } else if (Intrinsics.areEqual(str2, "engine")) {
                    i3 = 1;
                }
                return ResultKt.compareValues(numValueOf4, Integer.valueOf(i3));
            case 11:
                return ResultKt.compareValues(Long.valueOf(((File) obj2).lastModified()), Long.valueOf(((File) obj).lastModified()));
            default:
                return ResultKt.compareValues(Long.valueOf(((File) obj2).lastModified()), Long.valueOf(((File) obj).lastModified()));
        }
    }
}
