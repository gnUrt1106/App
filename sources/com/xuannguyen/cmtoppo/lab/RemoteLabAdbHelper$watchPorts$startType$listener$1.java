package com.xuannguyen.cmtoppo.lab;

import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RemoteLabAdbHelper$watchPorts$startType$listener$1 implements NsdManager.DiscoveryListener {
    public /* synthetic */ AtomicReference $cachedAddresses;
    public /* synthetic */ ArrayList $callbacks;
    public /* synthetic */ AtomicBoolean $closed;
    public /* synthetic */ AtomicReference $connectPort;
    public /* synthetic */ boolean $isPairing;
    public /* synthetic */ NsdManager $nsd;
    public /* synthetic */ Function1 $onUpdate;
    public /* synthetic */ AtomicReference $pairingPort;
    public String activeServiceName;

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
        if (this.$closed.get()) {
            return;
        }
        AtomicBoolean atomicBoolean = this.$closed;
        boolean z = this.$isPairing;
        AtomicReference atomicReference = this.$pairingPort;
        AtomicReference atomicReference2 = this.$connectPort;
        Function1 function1 = this.$onUpdate;
        AtomicReference atomicReference3 = this.$cachedAddresses;
        RemoteLabAdbHelper$watchPorts$startType$listener$1$onServiceFound$cb$1 remoteLabAdbHelper$watchPorts$startType$listener$1$onServiceFound$cb$1 = new RemoteLabAdbHelper$watchPorts$startType$listener$1$onServiceFound$cb$1();
        remoteLabAdbHelper$watchPorts$startType$listener$1$onServiceFound$cb$1.$closed = atomicBoolean;
        remoteLabAdbHelper$watchPorts$startType$listener$1$onServiceFound$cb$1.$serviceInfo = nsdServiceInfo;
        remoteLabAdbHelper$watchPorts$startType$listener$1$onServiceFound$cb$1.this$0 = this;
        remoteLabAdbHelper$watchPorts$startType$listener$1$onServiceFound$cb$1.$isPairing = z;
        remoteLabAdbHelper$watchPorts$startType$listener$1$onServiceFound$cb$1.$pairingPort = atomicReference;
        remoteLabAdbHelper$watchPorts$startType$listener$1$onServiceFound$cb$1.$connectPort = atomicReference2;
        remoteLabAdbHelper$watchPorts$startType$listener$1$onServiceFound$cb$1.$onUpdate = function1;
        remoteLabAdbHelper$watchPorts$startType$listener$1$onServiceFound$cb$1.$cachedAddresses = atomicReference3;
        VarHandle.storeStoreFence();
        ArrayList arrayList = this.$callbacks;
        NsdManager nsdManager = this.$nsd;
        synchronized (arrayList) {
            if (!atomicBoolean.get()) {
                arrayList.add(remoteLabAdbHelper$watchPorts$startType$listener$1$onServiceFound$cb$1);
                try {
                    nsdManager.registerServiceInfoCallback(nsdServiceInfo, RemoteLabAdbHelper.nsdExecutor, remoteLabAdbHelper$watchPorts$startType$listener$1$onServiceFound$cb$1);
                } catch (Throwable th) {
                    ResultKt.createFailure(th);
                }
            }
        }
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onServiceLost(NsdServiceInfo nsdServiceInfo) {
        AtomicReference atomicReference = this.$connectPort;
        AtomicReference atomicReference2 = this.$pairingPort;
        nsdServiceInfo.getClass();
        AtomicBoolean atomicBoolean = this.$closed;
        if (!atomicBoolean.get() && Intrinsics.areEqual(nsdServiceInfo.getServiceName(), this.activeServiceName)) {
            this.activeServiceName = null;
            if (this.$isPairing) {
                atomicReference2.set(null);
            } else {
                atomicReference.set(null);
            }
            RemoteLabAdbHelper.watchPorts$emit(atomicBoolean, this.$onUpdate, atomicReference, atomicReference2);
        }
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
