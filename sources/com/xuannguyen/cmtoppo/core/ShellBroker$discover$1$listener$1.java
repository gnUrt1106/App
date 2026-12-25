package com.xuannguyen.cmtoppo.core;

import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class ShellBroker$discover$1$listener$1 implements NsdManager.DiscoveryListener {
    public /* synthetic */ AtomicReference $cachedAddresses;
    public /* synthetic */ int $epoch;
    public /* synthetic */ boolean $pairing;
    public String localService;
    public /* synthetic */ ShellBroker this$0;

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
        Object objCreateFailure;
        nsdServiceInfo.getClass();
        int i = this.this$0.generation;
        int i2 = this.$epoch;
        if (i != i2) {
            return;
        }
        ShellBroker shellBroker = this.this$0;
        boolean z = this.$pairing;
        AtomicReference atomicReference = this.$cachedAddresses;
        ShellBroker$discover$1$listener$1$onServiceFound$callback$1 shellBroker$discover$1$listener$1$onServiceFound$callback$1 = new ShellBroker$discover$1$listener$1$onServiceFound$callback$1();
        shellBroker$discover$1$listener$1$onServiceFound$callback$1.this$0 = shellBroker;
        shellBroker$discover$1$listener$1$onServiceFound$callback$1.$epoch = i2;
        shellBroker$discover$1$listener$1$onServiceFound$callback$1.$service = nsdServiceInfo;
        shellBroker$discover$1$listener$1$onServiceFound$callback$1.this$1 = this;
        shellBroker$discover$1$listener$1$onServiceFound$callback$1.$pairing = z;
        shellBroker$discover$1$listener$1$onServiceFound$callback$1.$cachedAddresses = atomicReference;
        VarHandle.storeStoreFence();
        synchronized (shellBroker.discoveryLock) {
            if (shellBroker.generation != i2) {
                return;
            }
            shellBroker.resolutions.add(shellBroker$discover$1$listener$1$onServiceFound$callback$1);
            try {
                shellBroker.nsd.registerServiceInfoCallback(nsdServiceInfo, ShellBroker.workers, shellBroker$discover$1$listener$1$onServiceFound$callback$1);
                objCreateFailure = Unit.INSTANCE;
            } catch (Throwable th) {
                objCreateFailure = ResultKt.createFailure(th);
            }
            if (Result.m691exceptionOrNullimpl(objCreateFailure) != null) {
                shellBroker.resolutions.remove(shellBroker$discover$1$listener$1$onServiceFound$callback$1);
            }
        }
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onServiceLost(NsdServiceInfo nsdServiceInfo) {
        Object value;
        nsdServiceInfo.getClass();
        if (this.this$0.generation == this.$epoch && Intrinsics.areEqual(nsdServiceInfo.getServiceName(), this.localService)) {
            StateFlowImpl stateFlowImpl = this.this$0.setup;
            boolean z = this.$pairing;
            do {
                value = stateFlowImpl.getValue();
            } while (!stateFlowImpl.compareAndSet(value, ConnectionSetup.copy$default((ConnectionSetup) value, null, null, false, false, false, z ? 30 : 29)));
        }
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onStartDiscoveryFailed(String str, int i) {
        Object value;
        str.getClass();
        if (this.this$0.generation == this.$epoch) {
            StateFlowImpl stateFlowImpl = this.this$0.setup;
            do {
                value = stateFlowImpl.getValue();
            } while (!stateFlowImpl.compareAndSet(value, ConnectionSetup.copy$default((ConnectionSetup) value, null, null, false, true, false, 23)));
        }
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onStopDiscoveryFailed(String str, int i) {
        str.getClass();
    }
}
