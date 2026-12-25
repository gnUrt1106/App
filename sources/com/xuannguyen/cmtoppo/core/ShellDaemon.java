package com.xuannguyen.cmtoppo.core;

import android.content.AttributionSource;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.Process;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.lang.reflect.InvocationTargetException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class ShellDaemon {
    public static final int $stable = 0;
    public static final ShellDaemon INSTANCE = new ShellDaemon();
    private static final String PACKAGE = "com.devsync.app";

    private ShellDaemon() {
    }

    public static final void main(String[] strArr) {
        int iIntValue;
        strArr.getClass();
        try {
            if (Process.myUid() != 2000) {
                throw new IllegalStateException("Check failed.");
            }
            if (strArr.length == 3) {
                byte b = 0;
                if (ArraysKt.toSet(new String[]{"launch", "serve"}).contains(strArr[0])) {
                    int i = Integer.parseInt(strArr[1]);
                    String str = strArr[2];
                    str.getClass();
                    Integer intOrNull = StringsKt__StringsJVMKt.toIntOrNull(str);
                    if (intOrNull == null || 1 > (iIntValue = intOrNull.intValue()) || iIntValue >= 65536) {
                        intOrNull = null;
                    }
                    if (intOrNull == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    int iIntValue2 = intOrNull.intValue();
                    String property = System.getProperty("java.class.path");
                    property.getClass();
                    if (i < 10000 || !StringsKt__StringsJVMKt.startsWith(property, "/data/app/", false) || !StringsKt__StringsJVMKt.endsWith(property, "/base.apk", false)) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    Object objInvoke = Class.forName("android.app.ActivityThread").getMethod("getPackageManager", null).invoke(null, null);
                    Object objInvoke2 = objInvoke.getClass().getMethod("getPackageUid", String.class, Long.TYPE, Integer.TYPE).invoke(objInvoke, "com.devsync.app", 0L, 0);
                    objInvoke2.getClass();
                    if (i != ((Integer) objInvoke2).intValue()) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    String utf = new DataInputStream(System.in).readUTF();
                    utf.getClass();
                    Pattern patternCompile = Pattern.compile("[a-f0-9]{64}");
                    patternCompile.getClass();
                    if (!patternCompile.matcher(utf).matches()) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    if (Intrinsics.areEqual(strArr[0], "launch")) {
                        DataOutputStream dataOutputStream = new DataOutputStream(new ProcessBuilder("/system/bin/setsid", "/system/bin/app_process", "-Djava.class.path=".concat(property), "/system/bin", "--nice-name=com.devsync.app:shell", INSTANCE.getClass().getName(), "serve", String.valueOf(i), String.valueOf(iIntValue2)).redirectOutput(new File("/dev/null")).redirectError(new File("/dev/null")).start().getOutputStream());
                        try {
                            dataOutputStream.writeUTF(utf);
                            dataOutputStream.close();
                            System.out.println((Object) "CMT_SHELL_STARTED");
                            return;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                ResultKt.closeFinally(dataOutputStream, th);
                                throw th2;
                            }
                        }
                    }
                    Looper.prepareMainLooper();
                    ShellBridge shellBridge = new ShellBridge(i, property);
                    ServerSocket serverSocket = new ServerSocket(iIntValue2, 8, InetAddress.getByName("127.0.0.1"));
                    ShellDaemon$$ExternalSyntheticLambda0 shellDaemon$$ExternalSyntheticLambda0 = new ShellDaemon$$ExternalSyntheticLambda0(b);
                    shellDaemon$$ExternalSyntheticLambda0.f$0 = serverSocket;
                    shellDaemon$$ExternalSyntheticLambda0.f$1 = utf;
                    shellDaemon$$ExternalSyntheticLambda0.f$2 = property;
                    shellDaemon$$ExternalSyntheticLambda0.f$3 = shellBridge;
                    VarHandle.storeStoreFence();
                    new Thread(shellDaemon$$ExternalSyntheticLambda0, "cmt-shell-attach").start();
                    Looper.loop();
                    return;
                }
            }
            throw new IllegalArgumentException("Failed requirement.");
        } catch (Exception e) {
            System.err.println("CMT_SHELL_START_FAILED: ".concat(e.getClass().getSimpleName()));
            System.exit(1);
            throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void main$lambda$4(ServerSocket serverSocket, String str, String str2, ShellBridge shellBridge) throws IOException {
        Object objCreateFailure;
        while (!serverSocket.isClosed()) {
            try {
                objCreateFailure = serverSocket.accept();
            } catch (Throwable th) {
                objCreateFailure = ResultKt.createFailure(th);
            }
            if (objCreateFailure instanceof Result.Failure) {
                objCreateFailure = null;
            }
            Socket socket = (Socket) objCreateFailure;
            if (socket == null) {
                return;
            }
            try {
                ShellDaemon shellDaemon = INSTANCE;
                try {
                    socket.setSoTimeout(2000);
                    DataInputStream dataInputStream = new DataInputStream(socket.getInputStream());
                    String utf = dataInputStream.readUTF();
                    str.getClass();
                    Charset charset = Charsets.UTF_8;
                    byte[] bytes = str.getBytes(charset);
                    bytes.getClass();
                    utf.getClass();
                    byte[] bytes2 = utf.getBytes(charset);
                    bytes2.getClass();
                    if (!MessageDigest.isEqual(bytes, bytes2)) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    String utf2 = dataInputStream.readUTF();
                    utf2.getClass();
                    Pattern patternCompile = Pattern.compile("[a-f0-9]{64}");
                    patternCompile.getClass();
                    if (!patternCompile.matcher(utf2).matches()) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    if (Intrinsics.areEqual(dataInputStream.readUTF(), str2)) {
                        shellDaemon.sendBinder(shellBridge, utf2);
                        new DataOutputStream(socket.getOutputStream()).writeUTF("OK");
                    } else {
                        new DataOutputStream(socket.getOutputStream()).writeUTF("STALE");
                        if (shellBridge.retireIfIdle()) {
                            System.exit(0);
                            throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
                        }
                    }
                    socket.close();
                } catch (Throwable th2) {
                    ResultKt.createFailure(th2);
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    ResultKt.closeFinally(socket, th3);
                    throw th4;
                }
            }
        }
    }

    private final void sendBinder(IBinder iBinder, String str) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        Object objInvoke = Class.forName("android.app.ActivityManager").getMethod("getService", null).invoke(null, null);
        Object objInvoke2 = objInvoke.getClass().getMethod("getContentProviderExternal", String.class, Integer.TYPE, IBinder.class, String.class).invoke(objInvoke, "com.devsync.app.shell", 0, null, "com.devsync.app.shell");
        if (objInvoke2 == null) {
            Util$$ExternalSyntheticLambda2.m$1("Provider unavailable");
            return;
        }
        try {
            Object obj = objInvoke2.getClass().getField("provider").get(objInvoke2);
            Bundle bundle = new Bundle();
            bundle.putBinder("binder", iBinder);
            obj.getClass().getMethod("call", AttributionSource.class, String.class, String.class, String.class, Bundle.class).invoke(obj, new AttributionSource.Builder(2000).setPackageName("com.android.shell").build(), "com.devsync.app.shell", "attach", str, bundle);
        } finally {
            objInvoke.getClass().getMethod("removeContentProviderExternal", String.class, IBinder.class).invoke(objInvoke, "com.devsync.app.shell", null);
        }
    }
}
