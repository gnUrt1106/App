package com.xuannguyen.cmtoppo;

import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.RuntimePackage;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.UeCatalog;
import java.io.File;
import java.util.Comparator;
import kotlin.ResultKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainViewModel$mergeUeProfiles$$inlined$sortedBy$1 implements Comparator {
    public final /* synthetic */ byte $r8$classId;

    public /* synthetic */ MainViewModel$mergeUeProfiles$$inlined$sortedBy$1(byte b) {
        this.$r8$classId = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i;
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                RomProfile romProfile = (RomProfile) obj;
                RuntimePackage runtimePackage = romProfile.runtime;
                int i2 = 0;
                if (runtimePackage != null) {
                    i = runtimePackage.order;
                } else {
                    UeCatalog.LiteRuntime liteRuntime = romProfile.ueLite;
                    i = liteRuntime != null ? liteRuntime.order : 0;
                }
                Integer numValueOf = Integer.valueOf(i);
                RomProfile romProfile2 = (RomProfile) obj2;
                RuntimePackage runtimePackage2 = romProfile2.runtime;
                if (runtimePackage2 != null) {
                    i2 = runtimePackage2.order;
                } else {
                    UeCatalog.LiteRuntime liteRuntime2 = romProfile2.ueLite;
                    if (liteRuntime2 != null) {
                        i2 = liteRuntime2.order;
                    }
                }
                return ResultKt.compareValues(numValueOf, Integer.valueOf(i2));
            default:
                return ResultKt.compareValues(Long.valueOf(((File) obj2).lastModified()), Long.valueOf(((File) obj).lastModified()));
        }
    }
}
