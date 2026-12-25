package com.xuannguyen.cmtoppo.service;

import java.util.Comparator;
import kotlin.ResultKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class UsdtWallet$Companion$parseList$$inlined$sortedBy$1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ResultKt.compareValues(Integer.valueOf(!((UsdtWallet) obj).network.equals("TRC20") ? 1 : 0), Integer.valueOf(!((UsdtWallet) obj2).network.equals("TRC20") ? 1 : 0));
    }
}
