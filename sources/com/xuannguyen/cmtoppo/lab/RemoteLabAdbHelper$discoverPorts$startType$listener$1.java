package com.xuannguyen.cmtoppo.lab;

import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.ResultKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RemoteLabAdbHelper$discoverPorts$startType$listener$1 implements NsdManager.DiscoveryListener {
    public /* synthetic */ ArrayList $callbacks;
    public /* synthetic */ java.util.concurrent.atomic.AtomicBoolean $closed;
    public /* synthetic */ AtomicReference $connectPort;
    public /* synthetic */ CountDownLatch $done;
    public /* synthetic */ boolean $isPairing;
    public /* synthetic */ Set $localAddresses;
    public /* synthetic */ NsdManager $nsd;
    public /* synthetic */ AtomicReference $pairingPort;

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onDiscoveryStarted(String str) {
        str.getClass();
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onDiscoveryStopped(String str) {
        str.getClass();
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onServiceFound(NsdServiceInfo nsdServiceInfo) {
        nsdServiceInfo.getClass();
        Set set = this.$localAddresses;
        boolean z = this.$isPairing;
        AtomicReference atomicReference = this.$pairingPort;
        AtomicReference atomicReference2 = this.$connectPort;
        CountDownLatch countDownLatch = this.$done;
        RemoteLabAdbHelper$discoverPorts$startType$listener$1$onServiceFound$cb$1 remoteLabAdbHelper$discoverPorts$startType$listener$1$onServiceFound$cb$1 = new RemoteLabAdbHelper$discoverPorts$startType$listener$1$onServiceFound$cb$1();
        remoteLabAdbHelper$discoverPorts$startType$listener$1$onServiceFound$cb$1.$localAddresses = set;
        remoteLabAdbHelper$discoverPorts$startType$listener$1$onServiceFound$cb$1.$isPairing = z;
        remoteLabAdbHelper$discoverPorts$startType$listener$1$onServiceFound$cb$1.$pairingPort = atomicReference;
        remoteLabAdbHelper$discoverPorts$startType$listener$1$onServiceFound$cb$1.$connectPort = atomicReference2;
        remoteLabAdbHelper$discoverPorts$startType$listener$1$onServiceFound$cb$1.$done = countDownLatch;
        VarHandle.storeStoreFence();
        ArrayList arrayList = this.$callbacks;
        synchronized (arrayList) {
            if (this.$closed != null && this.$closed.get()) {
                return;
            }
            arrayList.add(remoteLabAdbHelper$discoverPorts$startType$listener$1$onServiceFound$cb$1);
        }
        try {
            this.$nsd.registerServiceInfoCallback(nsdServiceInfo, RemoteLabAdbHelper.nsdExecutor, remoteLabAdbHelper$discoverPorts$startType$listener$1$onServiceFound$cb$1);
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onServiceLost(NsdServiceInfo nsdServiceInfo) {
        nsdServiceInfo.getClass();
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onStartDiscoveryFailed(String str, int i) {
        str.getClass();
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onStopDiscoveryFailed(String str, int i) {
        str.getClass();
    }
}
