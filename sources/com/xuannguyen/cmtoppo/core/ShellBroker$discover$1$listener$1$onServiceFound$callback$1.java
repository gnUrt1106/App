package com.xuannguyen.cmtoppo.core;

import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class ShellBroker$discover$1$listener$1$onServiceFound$callback$1 implements NsdManager.ServiceInfoCallback {
    public /* synthetic */ AtomicReference $cachedAddresses;
    public /* synthetic */ int $epoch;
    public /* synthetic */ boolean $pairing;
    public /* synthetic */ NsdServiceInfo $service;
    public /* synthetic */ ShellBroker this$0;
    public /* synthetic */ ShellBroker$discover$1$listener$1 this$1;

    @Override // android.net.nsd.NsdManager.ServiceInfoCallback
    public final void onServiceInfoCallbackRegistrationFailed(int i) {
        this.this$0.resolutions.remove(this);
    }

    @Override // android.net.nsd.NsdManager.ServiceInfoCallback
    public final void onServiceInfoCallbackUnregistered() {
        this.this$0.resolutions.remove(this);
    }

    @Override // android.net.nsd.NsdManager.ServiceInfoCallback
    public final void onServiceLost() {
        Object value;
        if (this.this$0.generation == this.$epoch && Intrinsics.areEqual(this.$service.getServiceName(), this.this$1.localService)) {
            StateFlowImpl stateFlowImpl = this.this$0.setup;
            boolean z = this.$pairing;
            do {
                value = stateFlowImpl.getValue();
            } while (!stateFlowImpl.compareAndSet(value, ConnectionSetup.copy$default((ConnectionSetup) value, null, null, false, false, false, z ? 30 : 29)));
        }
        this.this$0.resolutions.remove(this);
        try {
            this.this$0.nsd.unregisterServiceInfoCallback(this);
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0068 A[Catch: all -> 0x0095, TryCatch #0 {all -> 0x0095, blocks: (B:24:0x0062, B:26:0x0068, B:28:0x007b), top: B:65:0x0062 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x007b A[Catch: all -> 0x0095, TRY_LEAVE, TryCatch #0 {all -> 0x0095, blocks: (B:24:0x0062, B:26:0x0068, B:28:0x007b), top: B:65:0x0062 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0097  */
    /* JADX WARN: Code duplicated, block: B:34:0x009a  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:? A[LOOP:3: B:44:0x00bf->B:78:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r3v1, types: [kotlin.Result$Failure] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.util.AbstractCollection, java.util.HashSet] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // android.net.nsd.NsdManager.ServiceInfoCallback
    public final void onServiceUpdated(NsdServiceInfo nsdServiceInfo) {
        EmptySet emptySet;
        ?? CreateFailure;
        ?? r2;
        Set set;
        List<InetAddress> hostAddresses;
        Iterator it;
        Enumeration<NetworkInterface> networkInterfaces;
        ArrayList list;
        int size;
        int i;
        Object value;
        Integer numValueOf;
        boolean z;
        int i2;
        Integer numValueOf2;
        ConnectionSetup connectionSetupCopy$default;
        nsdServiceInfo.getClass();
        if (this.this$0.generation != this.$epoch) {
            this.this$0.resolutions.remove(this);
            try {
                this.this$0.nsd.unregisterServiceInfoCallback(this);
                return;
            } catch (Throwable th) {
                ResultKt.createFailure(th);
                return;
            }
        }
        int port = nsdServiceInfo.getPort();
        if (1 > port || port >= 65536) {
            return;
        }
        Object obj = this.$cachedAddresses.get();
        List<InetAddress> hostAddresses2 = nsdServiceInfo.getHostAddresses();
        hostAddresses2.getClass();
        if (hostAddresses2.isEmpty()) {
            this.this$0.getClass();
            emptySet = EmptySet.INSTANCE;
            try {
                networkInterfaces = NetworkInterface.getNetworkInterfaces();
                if (networkInterfaces != null) {
                    list = Collections.list(networkInterfaces);
                    list.getClass();
                    CreateFailure = new HashSet();
                    size = list.size();
                    i = 0;
                    while (i < size) {
                        Object obj2 = list.get(i);
                        i++;
                        Enumeration<InetAddress> inetAddresses = ((NetworkInterface) obj2).getInetAddresses();
                        inetAddresses.getClass();
                        ArrayList list2 = Collections.list(inetAddresses);
                        list2.getClass();
                        CollectionsKt__MutableCollectionsKt.addAll(list2, CreateFailure);
                    }
                } else {
                    CreateFailure = 0;
                }
                if (CreateFailure == 0) {
                    CreateFailure = emptySet;
                }
            } catch (Throwable th2) {
                CreateFailure = ResultKt.createFailure(th2);
            }
            r2 = emptySet;
            if (!(CreateFailure instanceof Result.Failure)) {
                r2 = CreateFailure;
            }
            set = (Set) r2;
            this.$cachedAddresses.set(set);
            hostAddresses = nsdServiceInfo.getHostAddresses();
            hostAddresses.getClass();
            if (hostAddresses.isEmpty()) {
                return;
            }
            it = hostAddresses.iterator();
            while (it.hasNext()) {
                if (set.contains((InetAddress) it.next())) {
                }
            }
            return;
        }
        Iterator it2 = hostAddresses2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                this.this$0.getClass();
                emptySet = EmptySet.INSTANCE;
                networkInterfaces = NetworkInterface.getNetworkInterfaces();
                if (networkInterfaces != null) {
                    list = Collections.list(networkInterfaces);
                    list.getClass();
                    CreateFailure = new HashSet();
                    size = list.size();
                    i = 0;
                    while (i < size) {
                        Object obj3 = list.get(i);
                        i++;
                        Enumeration<InetAddress> inetAddresses2 = ((NetworkInterface) obj3).getInetAddresses();
                        inetAddresses2.getClass();
                        ArrayList list3 = Collections.list(inetAddresses2);
                        list3.getClass();
                        CollectionsKt__MutableCollectionsKt.addAll(list3, CreateFailure);
                    }
                } else {
                    CreateFailure = 0;
                }
                if (CreateFailure == 0) {
                    CreateFailure = emptySet;
                }
                r2 = emptySet;
                if (!(CreateFailure instanceof Result.Failure)) {
                    r2 = CreateFailure;
                }
                set = (Set) r2;
                this.$cachedAddresses.set(set);
                hostAddresses = nsdServiceInfo.getHostAddresses();
                hostAddresses.getClass();
                if (hostAddresses.isEmpty()) {
                    return;
                }
                it = hostAddresses.iterator();
                while (it.hasNext()) {
                    if (set.contains((InetAddress) it.next())) {
                    }
                }
                return;
            }
            if (((Set) obj).contains((InetAddress) it2.next())) {
            }
        }
        this.this$1.localService = nsdServiceInfo.getServiceName();
        StateFlowImpl stateFlowImpl = this.this$0.setup;
        boolean z2 = this.$pairing;
        do {
            value = stateFlowImpl.getValue();
            ConnectionSetup connectionSetup = (ConnectionSetup) value;
            int port2 = nsdServiceInfo.getPort();
            if (z2) {
                numValueOf2 = Integer.valueOf(port2);
                z = false;
                i2 = 30;
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(port2);
                z = false;
                i2 = 29;
                numValueOf2 = null;
            }
            connectionSetupCopy$default = ConnectionSetup.copy$default(connectionSetup, numValueOf2, numValueOf, false, false, z, i2);
        } while (!stateFlowImpl.compareAndSet(value, ConnectionSetup.copy$default(connectionSetupCopy$default, null, null, false, connectionSetupCopy$default.manual && (connectionSetupCopy$default.pairingPort == null || connectionSetupCopy$default.connectPort == null), false, 23)));
    }
}
