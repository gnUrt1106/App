package com.xuannguyen.cmtoppo.lab;

import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import java.net.InetAddress;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RemoteLabAdbHelper$discoverPorts$startType$listener$1$onServiceFound$cb$1 implements NsdManager.ServiceInfoCallback {
    public /* synthetic */ AtomicReference $connectPort;
    public /* synthetic */ CountDownLatch $done;
    public /* synthetic */ boolean $isPairing;
    public /* synthetic */ Set $localAddresses;
    public /* synthetic */ AtomicReference $pairingPort;

    @Override // android.net.nsd.NsdManager.ServiceInfoCallback
    public final void onServiceUpdated(NsdServiceInfo nsdServiceInfo) {
        Set set = this.$localAddresses;
        nsdServiceInfo.getClass();
        int port = nsdServiceInfo.getPort();
        if (1 > port || port >= 65536) {
            return;
        }
        if (!set.isEmpty()) {
            List<InetAddress> hostAddresses = nsdServiceInfo.getHostAddresses();
            hostAddresses.getClass();
            if (hostAddresses.isEmpty()) {
                return;
            }
            Iterator<T> it = hostAddresses.iterator();
            while (it.hasNext()) {
                if (set.contains((InetAddress) it.next())) {
                }
            }
            return;
        }
        if (this.$isPairing) {
            this.$pairingPort.compareAndSet(null, Integer.valueOf(nsdServiceInfo.getPort()));
        } else {
            this.$connectPort.compareAndSet(null, Integer.valueOf(nsdServiceInfo.getPort()));
            this.$done.countDown();
        }
    }

    @Override // android.net.nsd.NsdManager.ServiceInfoCallback
    public final void onServiceInfoCallbackUnregistered() {
    }

    @Override // android.net.nsd.NsdManager.ServiceInfoCallback
    public final void onServiceLost() {
    }

    @Override // android.net.nsd.NsdManager.ServiceInfoCallback
    public final void onServiceInfoCallbackRegistrationFailed(int i) {
    }
}
