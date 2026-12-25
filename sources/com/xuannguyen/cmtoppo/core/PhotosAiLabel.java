package com.xuannguyen.cmtoppo.core;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Build;
import android.os.IBinder;
import android.os.Looper;
import android.os.Process;
import android.util.TypedValue;
import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class PhotosAiLabel {
    static final String APK_SHA = "f8692bb427934ddf8b06deb2042ce4dea07aeb09915e881f52501dc6498974b2";
    private static final String NAME = "CmtPhotosAiLabel171036";
    public static final String PACKAGE = "com.coloros.gallery3d";
    private static final String[] REGION_PROPERTIES = {"ro.oppo.regionmark", "ro.vendor.oplus.regionmark", "ro.oplus.pipeline.region", "ro.oppo.regionmark"};
    private static final int RESOURCE = 2130903784;

    private static void change(Context context, boolean z) throws IllegalAccessException, JSONException, PackageManager.NameNotFoundException, InstantiationException, ClassNotFoundException, InvocationTargetException {
        JSONObject jSONObjectStatus;
        if (Process.myUid() != 0) {
            throw new SecurityException("CMT_PHOTOS_ROOT_REQUIRED");
        }
        OtaBlock.requireNoPendingStagedSessions();
        if (z) {
            jSONObjectStatus = new JSONObject().put("installed", overlay() != null);
        } else {
            jSONObjectStatus = status(context);
        }
        if (z) {
            if (!jSONObjectStatus.getBoolean("installed")) {
                return;
            }
        } else if (jSONObjectStatus.getBoolean("applied")) {
            return;
        }
        if (!z && !jSONObjectStatus.getBoolean("supported")) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_PHOTOS_UNSUPPORTED");
            return;
        }
        Class<?> cls = Class.forName("android.content.om.OverlayIdentifier");
        Class<?> cls2 = Class.forName("android.content.om.OverlayManagerTransaction");
        Class<?> cls3 = Class.forName("android.content.om.OverlayManagerTransaction$Builder");
        Object objNewInstance = cls3.getConstructor(null).newInstance(null);
        Class cls4 = Integer.TYPE;
        if (z) {
            cls3.getMethod("unregisterFabricatedOverlay", cls).invoke(objNewInstance, identifier());
        } else {
            Class<?> cls5 = Class.forName("android.content.om.FabricatedOverlay");
            Class<?> cls6 = Class.forName("android.content.om.FabricatedOverlay$Builder");
            Object objNewInstance2 = cls6.getConstructor(String.class, String.class, String.class).newInstance(PACKAGE, NAME, PACKAGE);
            cls6.getMethod("setResourceValue", String.class, cls4, cls4).invoke(objNewInstance2, "com.coloros.gallery3d:array/property_regionmark", 16, 0);
            cls3.getMethod("registerFabricatedOverlay", cls5).invoke(objNewInstance, cls6.getMethod("build", null).invoke(objNewInstance2, null));
            cls3.getMethod("setEnabled", cls, Boolean.TYPE, cls4).invoke(objNewInstance, identifier(), Boolean.TRUE, 0);
        }
        Class.forName("android.content.om.IOverlayManager").getMethod("commit", cls2).invoke(service("overlay", "android.content.om.IOverlayManager"), cls3.getMethod("build", null).invoke(objNewInstance, null));
        Class.forName("android.app.IActivityManager").getMethod("forceStopPackage", String.class, cls4).invoke(Class.forName("android.app.ActivityManager").getMethod("getService", null).invoke(null, null), PACKAGE, 0);
    }

    private static String hash(String str) throws NoSuchAlgorithmException, IOException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        InputStream inputStreamNewInputStream = Files.newInputStream(Path.of(str, new String[0]), new OpenOption[0]);
        try {
            byte[] bArr = new byte[65536];
            while (true) {
                int i = inputStreamNewInputStream.read(bArr);
                if (i < 0) {
                    break;
                }
                messageDigest.update(bArr, 0, i);
            }
            inputStreamNewInputStream.close();
            StringBuilder sb = new StringBuilder();
            for (byte b : messageDigest.digest()) {
                sb.append(String.format("%02x", Integer.valueOf(b & 255)));
            }
            return sb.toString();
        } catch (Throwable th) {
            if (inputStreamNewInputStream != null) {
                try {
                    inputStreamNewInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    private static Object identifier() {
        return Class.forName("android.content.om.OverlayIdentifier").getConstructor(String.class, String.class).newInstance(PACKAGE, NAME);
    }

    public static void main(String[] strArr) {
        try {
            if (strArr.length != 1 || !Arrays.asList("status", "apply", "remove").contains(strArr[0])) {
                throw new IllegalArgumentException("status, apply, or remove");
            }
            Looper.prepareMainLooper();
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Context context = (Context) cls.getMethod("getSystemContext", null).invoke(cls.getMethod("systemMain", null).invoke(null, null), null);
            if (!strArr[0].equals("status")) {
                change(context, strArr[0].equals("remove"));
            }
            System.out.println(status(context));
        } catch (Exception e) {
            e.printStackTrace(System.err);
            System.exit(1);
        }
    }

    private static Object overlay() throws IllegalAccessException, InvocationTargetException {
        Object objInvoke = Class.forName("android.content.om.IOverlayManager").getMethod("getOverlayInfoByIdentifier", Class.forName("android.content.om.OverlayIdentifier"), Integer.TYPE).invoke(service("overlay", "android.content.om.IOverlayManager"), identifier(), 0);
        if (objInvoke == null || (PACKAGE.equals(objInvoke.getClass().getField("packageName").get(objInvoke)) && PACKAGE.equals(objInvoke.getClass().getField("targetPackageName").get(objInvoke)) && NAME.equals(objInvoke.getClass().getField("overlayName").get(objInvoke)) && objInvoke.getClass().getField("isFabricated").getBoolean(objInvoke))) {
            return objInvoke;
        }
        throw new SecurityException("Unexpected Photos overlay identity");
    }

    private static String property(String str) {
        return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
    }

    public static boolean qualified(int i, String str, String str2, String str3, long j, String str4) {
        return i == 37 && "CPH2791_17.0.0.102(EX01)".equals(str) && "24081".equals(str2) && "IN".equals(str3) && j == 17010036 && APK_SHA.equals(str4);
    }

    private static Object service(String str, String str2) throws IllegalAccessException, InvocationTargetException {
        Object objInvoke = Class.forName("android.os.ServiceManager").getMethod("getService", String.class).invoke(null, str);
        if (objInvoke == null) {
            Util$$ExternalSyntheticLambda2.m$1(ObjectListKt$$ExternalSyntheticOutline0.m("Android service unavailable: ", str));
            return null;
        }
        return Class.forName(str2 + "$Stub").getMethod("asInterface", IBinder.class).invoke(null, objInvoke);
    }

    private static JSONObject status(Context context) throws IllegalAccessException, JSONException, PackageManager.NameNotFoundException, InvocationTargetException {
        String strProperty = "";
        Object objOverlay = overlay();
        boolean z = false;
        JSONObject jSONObjectPut = new JSONObject().put("boot", new String(Files.readAllBytes(Path.of("/proc/sys/kernel/random/boot_id", new String[0])), StandardCharsets.UTF_8).trim()).put("installed", objOverlay != null).put("supported", false).put("applied", false);
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(PACKAGE, 0);
            jSONObjectPut.put("version", packageInfo.versionName);
            for (String str : REGION_PROPERTIES) {
                strProperty = property(str);
                if (!strProperty.isEmpty()) {
                    break;
                }
            }
            if (qualified(Build.VERSION.SDK_INT, property("ro.build.display.id"), property("ro.boot.prjname"), strProperty, packageInfo.getLongVersionCode(), hash(packageInfo.applicationInfo.sourceDir))) {
                Resources resourcesForApplication = context.getPackageManager().getResourcesForApplication(PACKAGE);
                if (resourcesForApplication.getIdentifier("property_regionmark", "array", PACKAGE) == RESOURCE) {
                    if (objOverlay != null) {
                        try {
                            if (((Boolean) objOverlay.getClass().getMethod("isEnabled", null).invoke(objOverlay, null)).booleanValue()) {
                                TypedValue typedValue = new TypedValue();
                                resourcesForApplication.getValue(RESOURCE, typedValue, false);
                                JSONObject jSONObjectPut2 = jSONObjectPut.put("supported", true);
                                if (typedValue.type == 16 && typedValue.data == 0) {
                                    z = true;
                                }
                                return jSONObjectPut2.put("applied", z);
                            }
                        } catch (Resources.NotFoundException unused) {
                        }
                    }
                    return jSONObjectPut.put("supported", Arrays.equals(resourcesForApplication.getStringArray(RESOURCE), REGION_PROPERTIES));
                }
            }
            return jSONObjectPut;
        } catch (PackageManager.NameNotFoundException unused2) {
            return jSONObjectPut.put("version", "");
        }
    }
}
