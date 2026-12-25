package com.xuannguyen.cmtoppo.lab;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class DiscoveredAdbPorts {
    public final Integer connectPort;
    public final Integer pairingPort;

    public DiscoveredAdbPorts(Integer num, Integer num2) {
        this.connectPort = num;
        this.pairingPort = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DiscoveredAdbPorts)) {
            return false;
        }
        DiscoveredAdbPorts discoveredAdbPorts = (DiscoveredAdbPorts) obj;
        return Intrinsics.areEqual(this.connectPort, discoveredAdbPorts.connectPort) && Intrinsics.areEqual(this.pairingPort, discoveredAdbPorts.pairingPort);
    }

    public final int hashCode() {
        Integer num = this.connectPort;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.pairingPort;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "DiscoveredAdbPorts(connectPort=" + this.connectPort + ", pairingPort=" + this.pairingPort + ")";
    }
}
