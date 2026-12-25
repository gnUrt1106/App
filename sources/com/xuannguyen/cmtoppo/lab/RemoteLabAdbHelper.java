package com.xuannguyen.cmtoppo.lab;

import android.app.KeyguardManager;
import android.content.Context;
import android.net.nsd.NsdManager;
import android.os.Build;
import android.provider.Settings;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.ShellConnection;
import io.github.muntashirakon.adb.PairingConnectionCtx;
import java.io.Closeable;
import java.lang.invoke.VarHandle;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function1;
import kotlin.text.Charsets;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public abstract class RemoteLabAdbHelper {
    public static final ExecutorService nsdExecutor = Executors.newCachedThreadPool();

    public static int currentBootCount(Context context) {
        Object objCreateFailure;
        try {
            objCreateFailure = Integer.valueOf(Settings.Global.getInt(context.getContentResolver(), "boot_count", -1));
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = -1;
        }
        return ((Number) objCreateFailure).intValue();
    }

    public static DiscoveredAdbPorts discoverPorts(Context context, long j) {
        if (!hasLocalNetworkPermission(context)) {
            return new DiscoveredAdbPorts(null, null);
        }
        NsdManager nsdManager = (NsdManager) context.getSystemService(NsdManager.class);
        if (nsdManager == null) {
            return new DiscoveredAdbPorts(null, null);
        }
        AtomicReference atomicReference = new AtomicReference(null);
        AtomicReference atomicReference2 = new AtomicReference(null);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Set localAddresses = readLocalAddresses();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        AtomicBoolean closed = new AtomicBoolean(false);
        discoverPorts$startType(arrayList, arrayList2, closed, localAddresses, atomicReference2, atomicReference, countDownLatch, nsdManager, "_adb-tls-connect._tcp.", false);
        discoverPorts$startType(arrayList, arrayList2, closed, localAddresses, atomicReference2, atomicReference, countDownLatch, nsdManager, "_adb-tls-pairing._tcp.", true);
        int i = 0;
        try {
            try {
                countDownLatch.await(j, TimeUnit.MILLISECONDS);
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
                        closed.set(true);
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
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                int size3 = arrayList.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj3 = arrayList.get(i3);
                    i3++;
                    try {
                        nsdManager.stopServiceDiscovery((NsdManager.DiscoveryListener) obj3);
                    } catch (Throwable th4) {
                        ResultKt.createFailure(th4);
                    }
                }
                synchronized (arrayList2) {
                    try {
                        closed.set(true);
                        int size4 = arrayList2.size();
                        while (i < size4) {
                            Object obj4 = arrayList2.get(i);
                            i++;
                            try {
                                nsdManager.unregisterServiceInfoCallback((NsdManager.ServiceInfoCallback) obj4);
                            } catch (Throwable th5) {
                                ResultKt.createFailure(th5);
                            }
                        }
                        arrayList2.clear();
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
            }
            return new DiscoveredAdbPorts((Integer) atomicReference.get(), (Integer) atomicReference2.get());
        } catch (Throwable th7) {
            int size5 = arrayList.size();
            int i4 = i;
            while (i4 < size5) {
                int i5 = i4 + 1;
                try {
                    nsdManager.stopServiceDiscovery((NsdManager.DiscoveryListener) arrayList.get(i4));
                } catch (Throwable th8) {
                    ResultKt.createFailure(th8);
                }
                i4 = i5;
            }
            synchronized (arrayList2) {
                try {
                    closed.set(true);
                    int size6 = arrayList2.size();
                    while (i < size6) {
                        Object obj5 = arrayList2.get(i);
                        i++;
                        try {
                            nsdManager.unregisterServiceInfoCallback((NsdManager.ServiceInfoCallback) obj5);
                        } catch (Throwable th9) {
                            ResultKt.createFailure(th9);
                        }
                    }
                    arrayList2.clear();
                    throw th7;
                } catch (Throwable th10) {
                    throw th10;
                }
            }
        }
    }

    public static final void discoverPorts$startType(ArrayList arrayList, ArrayList arrayList2, AtomicBoolean closed, Set set, AtomicReference atomicReference, AtomicReference atomicReference2, CountDownLatch countDownLatch, NsdManager nsdManager, String str, boolean z) {
        RemoteLabAdbHelper$discoverPorts$startType$listener$1 remoteLabAdbHelper$discoverPorts$startType$listener$1 = new RemoteLabAdbHelper$discoverPorts$startType$listener$1();
        remoteLabAdbHelper$discoverPorts$startType$listener$1.$callbacks = arrayList2;
        remoteLabAdbHelper$discoverPorts$startType$listener$1.$closed = closed;
        remoteLabAdbHelper$discoverPorts$startType$listener$1.$localAddresses = set;
        remoteLabAdbHelper$discoverPorts$startType$listener$1.$isPairing = z;
        remoteLabAdbHelper$discoverPorts$startType$listener$1.$pairingPort = atomicReference;
        remoteLabAdbHelper$discoverPorts$startType$listener$1.$connectPort = atomicReference2;
        remoteLabAdbHelper$discoverPorts$startType$listener$1.$done = countDownLatch;
        remoteLabAdbHelper$discoverPorts$startType$listener$1.$nsd = nsdManager;
        VarHandle.storeStoreFence();
        arrayList.add(remoteLabAdbHelper$discoverPorts$startType$listener$1);
        try {
            nsdManager.discoverServices(str, 1, remoteLabAdbHelper$discoverPorts$startType$listener$1);
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
    }

    public static boolean ensureWirelessAdbEnabled(Context context) {
        Object objCreateFailure;
        Object objCreateFailure2;
        try {
            objCreateFailure = Integer.valueOf(Settings.Global.getInt(context.getContentResolver(), "adb_wifi_enabled", 0));
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = 0;
        }
        if (((Number) objCreateFailure).intValue() == 1) {
            return true;
        }
        if (!hasWriteSecureSettings(context)) {
            return false;
        }
        try {
            Settings.Global.putInt(context.getContentResolver(), "adb_wifi_enabled", 1);
            objCreateFailure2 = Boolean.valueOf(Settings.Global.getInt(context.getContentResolver(), "adb_wifi_enabled", 0) == 1);
        } catch (Throwable th2) {
            objCreateFailure2 = ResultKt.createFailure(th2);
        }
        Object obj = Boolean.FALSE;
        if (objCreateFailure2 instanceof Result.Failure) {
            objCreateFailure2 = obj;
        }
        return ((Boolean) objCreateFailure2).booleanValue();
    }

    public static boolean hasLocalNetworkPermission(Context context) {
        context.getClass();
        return Build.VERSION.SDK_INT < 37 || context.checkSelfPermission("android.permission.ACCESS_LOCAL_NETWORK") == 0;
    }

    public static boolean hasNotificationPermission(Context context) {
        context.getClass();
        return context.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0;
    }

    public static boolean hasWriteSecureSettings(Context context) {
        context.getClass();
        return context.checkSelfPermission("android.permission.WRITE_SECURE_SETTINGS") == 0;
    }

    public static boolean isDeviceSecure(Context context) {
        Object objCreateFailure;
        context.getClass();
        try {
            KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService(KeyguardManager.class);
            boolean z = false;
            if (keyguardManager != null && keyguardManager.isDeviceSecure()) {
                z = true;
            }
            objCreateFailure = Boolean.valueOf(z);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        Object obj = Boolean.FALSE;
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = obj;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }

    public static boolean isPaired(Context context) {
        Object objCreateFailure;
        context.getClass();
        try {
            objCreateFailure = Boolean.valueOf(new ShellConnection(context).data.optBoolean("paired"));
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        Object obj = Boolean.FALSE;
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = obj;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }

    public static void pair(int i, Context context, String str) {
        if (!hasLocalNetworkPermission(context)) {
            String string = context.getString(R.string.remote_lab_err_pair_local_network);
            string.getClass();
            Util$$ExternalSyntheticLambda2.m((Object) string);
            return;
        }
        if (1024 > i || i >= 65536) {
            String string2 = context.getString(R.string.remote_lab_err_pair_port_invalid);
            string2.getClass();
            Util$$ExternalSyntheticLambda2.m$1((Object) string2);
            return;
        }
        if (str.length() == 6) {
            for (int i2 = 0; i2 < str.length(); i2++) {
                char cCharAt = str.charAt(i2);
                if ('0' <= cCharAt && cCharAt < ':') {
                }
            }
            ShellConnection shellConnection = new ShellConnection(context);
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            bytes.getClass();
            PairingConnectionCtx pairingConnectionCtx = new PairingConnectionCtx(i, bytes, shellConnection.privateKey, shellConnection.certificate);
            try {
                pairingConnectionCtx.start();
                pairingConnectionCtx.close();
                shellConnection.markPaired(true);
                return;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    ResultKt.closeFinally(pairingConnectionCtx, th);
                    throw th2;
                }
            }
        }
        String string3 = context.getString(R.string.remote_lab_pair_err_code_len);
        string3.getClass();
        Util$$ExternalSyntheticLambda2.m$1((Object) string3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.Result$Failure] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.AbstractCollection, java.util.HashSet] */
    public static Set readLocalAddresses() {
        ?? CreateFailure;
        EmptySet emptySet = EmptySet.INSTANCE;
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            if (networkInterfaces != null) {
                ArrayList list = Collections.list(networkInterfaces);
                list.getClass();
                CreateFailure = new HashSet();
                int size = list.size();
                int i = 0;
                while (i < size) {
                    Object obj = list.get(i);
                    i++;
                    Enumeration<InetAddress> inetAddresses = ((NetworkInterface) obj).getInetAddresses();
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
        } catch (Throwable th) {
            CreateFailure = ResultKt.createFailure(th);
        }
        ?? r0 = emptySet;
        if (!(CreateFailure instanceof Result.Failure)) {
            r0 = CreateFailure;
        }
        return (Set) r0;
    }

    public static Closeable watchPorts(Context context, Function1 function1) {
        context.getClass();
        if (!hasLocalNetworkPermission(context)) {
            function1.invoke(new DiscoveredAdbPorts(null, null));
            return new RemoteLabAdbHelper$$ExternalSyntheticLambda0();
        }
        NsdManager nsdManager = (NsdManager) context.getSystemService(NsdManager.class);
        if (nsdManager == null) {
            return new RemoteLabAdbHelper$$ExternalSyntheticLambda0();
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        AtomicReference atomicReference = new AtomicReference(null);
        AtomicReference atomicReference2 = new AtomicReference(null);
        AtomicReference atomicReference3 = new AtomicReference(EmptySet.INSTANCE);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        watchPorts$startType$17(arrayList, atomicBoolean, atomicReference2, atomicReference, function1, arrayList2, atomicReference3, nsdManager, "_adb-tls-connect._tcp.", false);
        watchPorts$startType$17(arrayList, atomicBoolean, atomicReference2, atomicReference, function1, arrayList2, atomicReference3, nsdManager, "_adb-tls-pairing._tcp.", true);
        RemoteLabAdbHelper$$ExternalSyntheticLambda1 remoteLabAdbHelper$$ExternalSyntheticLambda1 = new RemoteLabAdbHelper$$ExternalSyntheticLambda1();
        remoteLabAdbHelper$$ExternalSyntheticLambda1.f$0 = atomicBoolean;
        remoteLabAdbHelper$$ExternalSyntheticLambda1.f$1 = arrayList;
        remoteLabAdbHelper$$ExternalSyntheticLambda1.f$2 = arrayList2;
        remoteLabAdbHelper$$ExternalSyntheticLambda1.f$3 = nsdManager;
        VarHandle.storeStoreFence();
        return remoteLabAdbHelper$$ExternalSyntheticLambda1;
    }

    public static final void watchPorts$emit(AtomicBoolean atomicBoolean, Function1 function1, AtomicReference atomicReference, AtomicReference atomicReference2) {
        if (atomicBoolean.get()) {
            return;
        }
        function1.invoke(new DiscoveredAdbPorts((Integer) atomicReference.get(), (Integer) atomicReference2.get()));
    }

    public static final void watchPorts$startType$17(ArrayList arrayList, AtomicBoolean atomicBoolean, AtomicReference atomicReference, AtomicReference atomicReference2, Function1 function1, ArrayList arrayList2, AtomicReference atomicReference3, NsdManager nsdManager, String str, boolean z) {
        RemoteLabAdbHelper$watchPorts$startType$listener$1 remoteLabAdbHelper$watchPorts$startType$listener$1 = new RemoteLabAdbHelper$watchPorts$startType$listener$1();
        remoteLabAdbHelper$watchPorts$startType$listener$1.$closed = atomicBoolean;
        remoteLabAdbHelper$watchPorts$startType$listener$1.$isPairing = z;
        remoteLabAdbHelper$watchPorts$startType$listener$1.$pairingPort = atomicReference;
        remoteLabAdbHelper$watchPorts$startType$listener$1.$connectPort = atomicReference2;
        remoteLabAdbHelper$watchPorts$startType$listener$1.$onUpdate = function1;
        remoteLabAdbHelper$watchPorts$startType$listener$1.$callbacks = arrayList2;
        remoteLabAdbHelper$watchPorts$startType$listener$1.$cachedAddresses = atomicReference3;
        remoteLabAdbHelper$watchPorts$startType$listener$1.$nsd = nsdManager;
        VarHandle.storeStoreFence();
        arrayList.add(remoteLabAdbHelper$watchPorts$startType$listener$1);
        try {
            nsdManager.discoverServices(str, 1, remoteLabAdbHelper$watchPorts$startType$listener$1);
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
    }
}
