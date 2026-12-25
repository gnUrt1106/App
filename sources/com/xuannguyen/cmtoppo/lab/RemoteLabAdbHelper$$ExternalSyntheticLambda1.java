package com.xuannguyen.cmtoppo.lab;

import android.net.nsd.NsdManager;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RemoteLabAdbHelper$$ExternalSyntheticLambda1 implements Closeable {
    public /* synthetic */ AtomicBoolean f$0;
    public /* synthetic */ ArrayList f$1;
    public /* synthetic */ ArrayList f$2;
    public /* synthetic */ NsdManager f$3;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        AtomicBoolean atomicBoolean = this.f$0;
        ArrayList arrayList = this.f$1;
        ArrayList arrayList2 = this.f$2;
        NsdManager nsdManager = this.f$3;
        int i = 0;
        if (atomicBoolean.compareAndSet(false, true)) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                try {
                    nsdManager.stopServiceDiscovery((NsdManager.DiscoveryListener) obj);
                } catch (Throwable th) {
                    ResultKt.createFailure(th);
                }
            }
            synchronized (arrayList2) {
                try {
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj2 = arrayList2.get(i);
                        i++;
                        try {
                            nsdManager.unregisterServiceInfoCallback((NsdManager.ServiceInfoCallback) obj2);
                        } catch (Throwable th2) {
                            ResultKt.createFailure(th2);
                        }
                    }
                    arrayList2.clear();
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }
}
