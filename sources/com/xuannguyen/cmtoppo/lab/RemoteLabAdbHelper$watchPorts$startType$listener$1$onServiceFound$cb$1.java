package com.xuannguyen.cmtoppo.lab;

import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import java.net.InetAddress;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RemoteLabAdbHelper$watchPorts$startType$listener$1$onServiceFound$cb$1 implements NsdManager.ServiceInfoCallback {
    public /* synthetic */ AtomicReference $cachedAddresses;
    public /* synthetic */ AtomicBoolean $closed;
    public /* synthetic */ AtomicReference $connectPort;
    public /* synthetic */ boolean $isPairing;
    public /* synthetic */ Function1 $onUpdate;
    public /* synthetic */ AtomicReference $pairingPort;
    public /* synthetic */ NsdServiceInfo $serviceInfo;
    public /* synthetic */ RemoteLabAdbHelper$watchPorts$startType$listener$1 this$0;

    @Override // android.net.nsd.NsdManager.ServiceInfoCallback
    public final void onServiceLost() {
        AtomicReference atomicReference = this.$connectPort;
        AtomicReference atomicReference2 = this.$pairingPort;
        RemoteLabAdbHelper$watchPorts$startType$listener$1 remoteLabAdbHelper$watchPorts$startType$listener$1 = this.this$0;
        AtomicBoolean atomicBoolean = this.$closed;
        if (!atomicBoolean.get() && Intrinsics.areEqual(this.$serviceInfo.getServiceName(), remoteLabAdbHelper$watchPorts$startType$listener$1.activeServiceName)) {
            remoteLabAdbHelper$watchPorts$startType$listener$1.activeServiceName = null;
            if (this.$isPairing) {
                atomicReference2.set(null);
            } else {
                atomicReference.set(null);
            }
            RemoteLabAdbHelper.watchPorts$emit(atomicBoolean, this.$onUpdate, atomicReference, atomicReference2);
        }
    }

    @Override // android.net.nsd.NsdManager.ServiceInfoCallback
    public final void onServiceUpdated(NsdServiceInfo nsdServiceInfo) {
        int port;
        AtomicReference atomicReference = this.$connectPort;
        AtomicReference atomicReference2 = this.$pairingPort;
        AtomicReference atomicReference3 = this.$cachedAddresses;
        nsdServiceInfo.getClass();
        AtomicBoolean atomicBoolean = this.$closed;
        if (!atomicBoolean.get() && 1 <= (port = nsdServiceInfo.getPort()) && port < 65536) {
            Object localAddresses = atomicReference3.get();
            List<InetAddress> hostAddresses = nsdServiceInfo.getHostAddresses();
            hostAddresses.getClass();
            if (!hostAddresses.isEmpty()) {
                Iterator<T> it = hostAddresses.iterator();
                do {
                    if (!it.hasNext()) {
                        localAddresses = RemoteLabAdbHelper.readLocalAddresses();
                        atomicReference3.set(localAddresses);
                        break;
                    }
                } while (!((Set) localAddresses).contains((InetAddress) it.next()));
            } else {
                localAddresses = RemoteLabAdbHelper.readLocalAddresses();
                atomicReference3.set(localAddresses);
                break;
            }
            localAddresses.getClass();
            if (!((Collection) localAddresses).isEmpty()) {
                List<InetAddress> hostAddresses2 = nsdServiceInfo.getHostAddresses();
                hostAddresses2.getClass();
                if (hostAddresses2.isEmpty()) {
                    return;
                }
                Iterator<T> it2 = hostAddresses2.iterator();
                while (it2.hasNext()) {
                    if (((Set) localAddresses).contains((InetAddress) it2.next())) {
                    }
                }
                return;
            }
            this.this$0.activeServiceName = this.$serviceInfo.getServiceName();
            boolean z = this.$isPairing;
            Integer numValueOf = Integer.valueOf(nsdServiceInfo.getPort());
            if (z) {
                atomicReference2.set(numValueOf);
            } else {
                atomicReference.set(numValueOf);
            }
            RemoteLabAdbHelper.watchPorts$emit(atomicBoolean, this.$onUpdate, atomicReference, atomicReference2);
        }
    }

    @Override // android.net.nsd.NsdManager.ServiceInfoCallback
    public final void onServiceInfoCallbackUnregistered() {
    }

    @Override // android.net.nsd.NsdManager.ServiceInfoCallback
    public final void onServiceInfoCallbackRegistrationFailed(int i) {
    }
}
