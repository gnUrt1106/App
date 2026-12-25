package com.xuannguyen.cmtoppo.core;

import java.util.Comparator;
import java.util.List;
import kotlin.ResultKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RomProfile$special$$inlined$compareBy$1 implements Comparator {
    public /* synthetic */ List $order$inlined;
    public final /* synthetic */ byte $r8$classId;

    public /* synthetic */ RomProfile$special$$inlined$compareBy$1(byte b) {
        this.$r8$classId = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                List list = this.$order$inlined;
                int iIndexOf = list.indexOf((String) obj);
                Integer numValueOf = iIndexOf >= 0 ? Integer.valueOf(iIndexOf) : Integer.MAX_VALUE;
                int iIndexOf2 = list.indexOf((String) obj2);
                return ResultKt.compareValues(numValueOf, iIndexOf2 >= 0 ? Integer.valueOf(iIndexOf2) : Integer.MAX_VALUE);
            default:
                List list2 = this.$order$inlined;
                int iIndexOf3 = list2.indexOf(((UeReleaseGroup) obj).getPrimary().getUeMarket());
                Integer numValueOf2 = iIndexOf3 >= 0 ? Integer.valueOf(iIndexOf3) : Integer.MAX_VALUE;
                int iIndexOf4 = list2.indexOf(((UeReleaseGroup) obj2).getPrimary().getUeMarket());
                return ResultKt.compareValues(numValueOf2, iIndexOf4 >= 0 ? Integer.valueOf(iIndexOf4) : Integer.MAX_VALUE);
        }
    }
}
