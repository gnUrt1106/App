package com.xuannguyen.cmtoppo.service;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.util.Set;
import kotlin.collections.ArraysKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class UsdtWallet {
    public static final Set SUPPORTED_NETWORKS = ArraysKt.toSet(new String[]{"TRC20", "BEP20"});
    public String address;
    public String network;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UsdtWallet)) {
            return false;
        }
        UsdtWallet usdtWallet = (UsdtWallet) obj;
        return this.network.equals(usdtWallet.network) && this.address.equals(usdtWallet.address);
    }

    public final int hashCode() {
        return this.address.hashCode() + (this.network.hashCode() * 31);
    }

    public final String toString() {
        return ObjectListKt$$ExternalSyntheticOutline0.m("UsdtWallet(network=", this.network, ", address=", this.address, ")");
    }
}
