package com.xuannguyen.cmtoppo.core;

import android.content.ComponentName;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.content.res.XmlResourceParser;
import android.os.Process;
import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class OtaBlock {
    static final String CONFIG = "/system_ext/etc/sysconfig/cmt-ota-block.xml";
    static final String PACKAGE = "com.oplus.ota";

    public static void add(TreeSet<String> treeSet, TreeSet<String> treeSet2, ComponentInfo[] componentInfoArr) {
        if (componentInfoArr != null) {
            for (ComponentInfo componentInfo : componentInfoArr) {
                if (!PACKAGE.equals(componentInfo.packageName)) {
                    throw new SecurityException("Unexpected OTA component package");
                }
                treeSet.add(componentInfo.name);
                if (componentInfo.enabled) {
                    treeSet2.add(componentInfo.name);
                }
            }
        }
    }

    private static JSONObject apply(boolean z, boolean z2) throws IllegalAccessException, JSONException, ClassNotFoundException, InvocationTargetException {
        JSONObject jSONObject;
        TreeSet<String> treeSet;
        if (z && Process.myUid() != 0) {
            throw new SecurityException("Root required to block OTA");
        }
        Class<?> cls = Class.forName("android.content.pm.IPackageManager");
        JSONObject jSONObject2 = null;
        Object objInvoke = Class.forName("android.app.AppGlobals").getMethod("getPackageManager", null).invoke(null, null);
        Class cls2 = Long.TYPE;
        Class cls3 = Integer.TYPE;
        PackageInfo packageInfo = (PackageInfo) cls.getMethod("getPackageInfo", String.class, cls2, cls3).invoke(objInvoke, PACKAGE, 527L, 0);
        if (packageInfo == null) {
            if (!z) {
                return new JSONObject().put("present", false).put("blocked", true);
            }
            Util$$ExternalSyntheticLambda2.m$1("OTA absent");
            return null;
        }
        TreeSet treeSet2 = new TreeSet();
        TreeSet treeSet3 = new TreeSet();
        add(treeSet2, treeSet3, packageInfo.activities);
        add(treeSet2, treeSet3, packageInfo.receivers);
        add(treeSet2, treeSet3, packageInfo.services);
        add(treeSet2, treeSet3, packageInfo.providers);
        if (treeSet2.isEmpty() || !(z2 || packageInfo.applicationInfo.enabled)) {
            Util$$ExternalSyntheticLambda2.m$1("OTA application resources are unavailable");
            return null;
        }
        if (z) {
            ArrayList arrayList = new ArrayList();
            Iterator it = treeSet2.iterator();
            while (it.hasNext()) {
                arrayList.add(new PackageManager.ComponentEnabledSetting(new ComponentName(PACKAGE, (String) it.next()), 2, 1));
                jSONObject2 = jSONObject2;
                treeSet2 = treeSet2;
            }
            jSONObject = jSONObject2;
            treeSet = treeSet2;
            cls.getMethod("setComponentEnabledSettings", List.class, cls3, String.class).invoke(objInvoke, arrayList, 0, "com.android.shell");
        } else {
            jSONObject = null;
            treeSet = treeSet2;
        }
        JSONObject jSONObject3 = new JSONObject();
        boolean z3 = true;
        for (String str : treeSet) {
            int iIntValue = ((Integer) cls.getMethod("getComponentEnabledSetting", ComponentName.class, cls3).invoke(objInvoke, new ComponentName(PACKAGE, str), 0)).intValue();
            jSONObject3.put(str, iIntValue);
            z3 &= iIntValue == 2 || (iIntValue == 0 && !treeSet3.contains(str));
        }
        if (!z || z3) {
            return new JSONObject().put("present", true).put("packageEnabled", packageInfo.applicationInfo.enabled).put("blocked", z3 || (z2 && !packageInfo.applicationInfo.enabled)).put("components", treeSet.size()).put("componentStates", jSONObject3).put("componentNames", new JSONArray((Collection) treeSet)).put("apkSha256", hash(Path.of(packageInfo.applicationInfo.sourceDir, new String[0]))).put("configSha256", Files.isRegularFile(Path.of(CONFIG, new String[0]), LinkOption.NOFOLLOW_LINKS) ? hash(Path.of(CONFIG, new String[0])) : "");
        }
        Util$$ExternalSyntheticLambda2.m$1("OTA component blocking incomplete");
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0102 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0100  */
    private static String config(Path path) {
        StringBuilder sb;
        if (!Files.isRegularFile(path, LinkOption.NOFOLLOW_LINKS) || Files.size(path) > 134217728) {
            Util$$ExternalSyntheticLambda2.m("Invalid OTA APK");
            return null;
        }
        TreeSet<String> treeSet = new TreeSet();
        AssetManager assetManager = (AssetManager) AssetManager.class.getConstructor(null).newInstance(null);
        try {
            int iIntValue = ((Integer) AssetManager.class.getMethod("addAssetPath", String.class).invoke(assetManager, path.toString())).intValue();
            if (iIntValue == 0) {
                throw new IllegalArgumentException("Cannot open OTA APK");
            }
            XmlResourceParser xmlResourceParserOpenXmlResourceParser = assetManager.openXmlResourceParser(iIntValue, "AndroidManifest.xml");
            boolean z = false;
            boolean z2 = false;
            while (true) {
                try {
                    int next = xmlResourceParserOpenXmlResourceParser.next();
                    if (next == 1) {
                        if (!z || !z2 || treeSet.isEmpty()) {
                            throw new IllegalArgumentException("OTA components missing");
                        }
                        xmlResourceParserOpenXmlResourceParser.close();
                        assetManager.close();
                        StringBuilder sb2 = new StringBuilder("<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<permissions>\n  <component-override package=\"com.oplus.ota\">\n");
                        for (String str : treeSet) {
                            sb2.append("    <component class=\"");
                            sb2.append(str);
                            sb2.append("\" enabled=\"false\" />\n");
                        }
                        sb2.append("  </component-override>\n</permissions>\n");
                        return sb2.toString();
                    }
                    if (next == 2) {
                        if (xmlResourceParserOpenXmlResourceParser.getDepth() == 1) {
                            if (!xmlResourceParserOpenXmlResourceParser.getName().equals("manifest") || !PACKAGE.equals(xmlResourceParserOpenXmlResourceParser.getAttributeValue(null, "package"))) {
                                throw new SecurityException("Unexpected OTA APK package");
                            }
                            z = true;
                        } else if (xmlResourceParserOpenXmlResourceParser.getDepth() == 2 && xmlResourceParserOpenXmlResourceParser.getName().equals("application")) {
                            z2 = true;
                        } else if (z2 && xmlResourceParserOpenXmlResourceParser.getDepth() == 3 && List.of("activity", "activity-alias", "receiver", "service", "provider").contains(xmlResourceParserOpenXmlResourceParser.getName())) {
                            String attributeValue = xmlResourceParserOpenXmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "name");
                            if (attributeValue == null || !attributeValue.matches("\\.?[A-Za-z_$][A-Za-z0-9_$.]*")) {
                                throw new SecurityException("Invalid OTA component name");
                            }
                            if (attributeValue.startsWith(".")) {
                                sb = new StringBuilder();
                                sb.append(PACKAGE);
                            } else {
                                if (!attributeValue.contains(".")) {
                                    sb = new StringBuilder();
                                    sb.append("com.oplus.ota.");
                                }
                                if (treeSet.add(attributeValue)) {
                                    throw new SecurityException("Duplicate OTA component");
                                }
                            }
                            sb.append(attributeValue);
                            attributeValue = sb.toString();
                            if (treeSet.add(attributeValue)) {
                                throw new SecurityException("Duplicate OTA component");
                            }
                        }
                    }
                } catch (Throwable th) {
                    if (xmlResourceParserOpenXmlResourceParser != null) {
                        try {
                            xmlResourceParserOpenXmlResourceParser.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            if (assetManager != null) {
                try {
                    assetManager.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
            }
            throw th3;
        }
    }

    private static String hash(Path path) throws NoSuchAlgorithmException, IOException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        InputStream inputStreamNewInputStream = Files.newInputStream(path, new OpenOption[0]);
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

    private static boolean isApexSession(PackageInstaller.SessionInfo sessionInfo) {
        try {
            Object obj = sessionInfo.getClass().getField("isApex").get(sessionInfo);
            if (obj instanceof Boolean) {
                return ((Boolean) obj).booleanValue();
            }
        } catch (NoSuchFieldException unused) {
        } catch (Throwable unused2) {
            return true;
        }
        try {
            Object objInvoke = sessionInfo.getClass().getMethod("isApex", null).invoke(sessionInfo, null);
            if (objInvoke instanceof Boolean) {
                return ((Boolean) objInvoke).booleanValue();
            }
        } catch (NoSuchMethodException unused3) {
        } catch (Throwable unused4) {
            return true;
        }
        String appPackageName = sessionInfo.getAppPackageName();
        return appPackageName != null && (appPackageName.endsWith(".apex") || appPackageName.contains(".apex."));
    }

    private static boolean isDormantColorOsSotaAppSession(PackageInstaller.SessionInfo sessionInfo, Map<Integer, PackageInstaller.SessionInfo> map, String str) {
        String appPackageName;
        int[] childSessionIds;
        if ("done".equalsIgnoreCase(str) && sessionInfo.isMultiPackage() && sessionInfo.isStagedSessionReady() && sessionInfo.isCommitted() && sessionInfo.isSealed() && "com.oplus.sau".equals(sessionInfo.getInstallerPackageName()) && sessionInfo.getInstallerUid() == 1000 && !isApexSession(sessionInfo) && (appPackageName = sessionInfo.getAppPackageName()) != null && appPackageName.startsWith("sota_app-")) {
            String strSubstring = appPackageName.substring(9);
            if (!strSubstring.isEmpty() && !strSubstring.endsWith(".apex") && !strSubstring.contains(".apex.") && (childSessionIds = sessionInfo.getChildSessionIds()) != null && childSessionIds.length != 0) {
                for (int i : childSessionIds) {
                    PackageInstaller.SessionInfo sessionInfo2 = map.get(Integer.valueOf(i));
                    if (sessionInfo2 == null || sessionInfo2.getParentSessionId() != sessionInfo.getSessionId() || sessionInfo2.isStagedSessionApplied() || sessionInfo2.isStagedSessionFailed() || !sessionInfo2.isCommitted() || !sessionInfo2.isSealed() || !"com.oplus.sau".equals(sessionInfo2.getInstallerPackageName()) || sessionInfo2.getInstallerUid() != 1000 || isApexSession(sessionInfo2)) {
                        return false;
                    }
                    String appPackageName2 = sessionInfo2.getAppPackageName();
                    if (appPackageName2 != null && !appPackageName2.equals(strSubstring)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static void main(String[] strArr) {
        try {
            if (strArr.length != 1 || (!strArr[0].equals("staged-check") && !strArr[0].equals("prepare-check"))) {
                if (strArr.length == 3 && strArr[0].equals("config")) {
                    Files.write(Path.of(strArr[2], new String[0]), config(Path.of(strArr[1], new String[0])).getBytes(StandardCharsets.UTF_8), StandardOpenOption.CREATE_NEW);
                    return;
                }
                if (strArr.length == 1 && strArr[0].equals("package-status")) {
                    System.out.println(packageStatus());
                    return;
                }
                if (strArr.length == 1 && strArr[0].equals("unquiesce")) {
                    System.out.println(unquiesce());
                    return;
                } else {
                    if (strArr.length != 1 || (!strArr[0].equals("block") && !strArr[0].equals("status"))) {
                        throw new IllegalArgumentException("block or status");
                    }
                    System.out.println(apply(strArr[0].equals("block"), false));
                    return;
                }
            }
            requireNoPendingStagedSessions();
            if (strArr[0].equals("prepare-check") && !status().getBoolean("blocked")) {
                throw new IllegalStateException("OTA protection changed");
            }
            System.out.println("CMT_OTA_PREPARE_CHECKED");
        } catch (Exception e) {
            e.printStackTrace(System.err);
            System.exit(1);
        }
    }

    public static JSONObject packageStatus() {
        return apply(false, true);
    }

    private static String readSotaAppState() {
        try {
            Object objInvoke = Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, "persist.sys.sota.state", "none");
            return objInvoke == null ? "none" : objInvoke.toString();
        } catch (Throwable unused) {
            return "none";
        }
    }

    public static void requireNoPendingStagedSessions() throws IllegalAccessException, InvocationTargetException {
        Object objInvoke = Class.forName("android.content.pm.IPackageInstaller").getMethod("getStagedSessions", null).invoke(Class.forName("android.content.pm.IPackageManager").getMethod("getPackageInstaller", null).invoke(Class.forName("android.app.AppGlobals").getMethod("getPackageManager", null).invoke(null, null), null), null);
        List<PackageInstaller.SessionInfo> list = (List) objInvoke.getClass().getMethod("getList", null).invoke(objInvoke, null);
        HashMap map = new HashMap();
        for (PackageInstaller.SessionInfo sessionInfo : list) {
            if (map.put(Integer.valueOf(sessionInfo.getSessionId()), sessionInfo) != null) {
                throw new IllegalStateException("CMT_STAGED_UNRESOLVED duplicate=" + sessionInfo.getSessionId());
            }
        }
        Iterator it = map.values().iterator();
        while (true) {
            int i = 0;
            if (it.hasNext()) {
                PackageInstaller.SessionInfo sessionInfo2 = (PackageInstaller.SessionInfo) it.next();
                if (sessionInfo2.getParentSessionId() >= 0) {
                    PackageInstaller.SessionInfo sessionInfo3 = (PackageInstaller.SessionInfo) map.get(Integer.valueOf(sessionInfo2.getParentSessionId()));
                    if (sessionInfo3 != null) {
                        int[] childSessionIds = sessionInfo3.getChildSessionIds();
                        int length = childSessionIds.length;
                        int i2 = 0;
                        while (i < length) {
                            if (childSessionIds[i] == sessionInfo2.getSessionId()) {
                                i2 = 1;
                            }
                            i++;
                        }
                        i = i2;
                    }
                    if (sessionInfo3 == null || sessionInfo3.getParentSessionId() >= 0 || !sessionInfo3.isMultiPackage() || i == 0) {
                        throw new IllegalStateException("CMT_STAGED_UNRESOLVED child=" + sessionInfo2.getSessionId() + " parent=" + sessionInfo2.getParentSessionId());
                    }
                }
            } else {
                String sotaAppState = readSotaAppState();
                Iterator it2 = map.values().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        return;
                    }
                    PackageInstaller.SessionInfo sessionInfo4 = (PackageInstaller.SessionInfo) it2.next();
                    if (sessionInfo4.getParentSessionId() < 0 && !sessionInfo4.isStagedSessionApplied() && !sessionInfo4.isStagedSessionFailed()) {
                        TreeSet treeSet = new TreeSet();
                        if (sessionInfo4.getAppPackageName() != null) {
                            treeSet.add(sessionInfo4.getAppPackageName());
                        }
                        int[] childSessionIds2 = sessionInfo4.getChildSessionIds();
                        int length2 = childSessionIds2.length;
                        int i3 = 0;
                        boolean z = false;
                        while (true) {
                            if (i3 >= length2) {
                                if (isDormantColorOsSotaAppSession(sessionInfo4, map, sotaAppState) || (!stagingBusy(sessionInfo4) && !z)) {
                                    break;
                                }
                                throw new IllegalStateException((sessionInfo4.isStagedSessionReady() ? "CMT_STAGED_READY" : "CMT_STAGED_PREPARING") + " id=" + sessionInfo4.getSessionId() + " packages=" + treeSet + " committed=" + sessionInfo4.isCommitted() + " sealed=" + sessionInfo4.isSealed() + " active=" + sessionInfo4.isActive() + " childBusy=" + z);
                            }
                            int i4 = childSessionIds2[i3];
                            PackageInstaller.SessionInfo sessionInfo5 = (PackageInstaller.SessionInfo) map.get(Integer.valueOf(i4));
                            if (sessionInfo5 == null || sessionInfo5.getParentSessionId() != sessionInfo4.getSessionId()) {
                                StringBuilder sbM2m = ObjectListKt$$ExternalSyntheticOutline0.m2m("CMT_STAGED_UNRESOLVED child=", i4, " parent=");
                                sbM2m.append(sessionInfo4.getSessionId());
                                throw new IllegalStateException(sbM2m.toString());
                            }
                            if (treeSet.size() < 4 && sessionInfo5.getAppPackageName() != null) {
                                treeSet.add(sessionInfo5.getAppPackageName());
                            }
                            z |= (sessionInfo5.isStagedSessionApplied() || sessionInfo5.isStagedSessionFailed() || !stagingBusy(sessionInfo5)) ? false : true;
                            i3++;
                        }
                    }
                }
            }
        }
    }

    private static boolean stagingBusy(PackageInstaller.SessionInfo sessionInfo) {
        return sessionInfo.isStagedSessionReady() || sessionInfo.isCommitted() || sessionInfo.isSealed() || sessionInfo.isActive();
    }

    public static JSONObject status() {
        return apply(false, false);
    }

    public static JSONObject unquiesce() throws IllegalAccessException, ClassNotFoundException, InvocationTargetException {
        boolean z;
        Class<?> cls = Class.forName("android.content.pm.IPackageManager");
        Object objInvoke = Class.forName("android.app.AppGlobals").getMethod("getPackageManager", null).invoke(null, null);
        Class cls2 = Long.TYPE;
        Class cls3 = Integer.TYPE;
        PackageInfo packageInfo = (PackageInfo) cls.getMethod("getPackageInfo", String.class, cls2, cls3).invoke(objInvoke, PACKAGE, 527L, 0);
        String str = "NOT_BLOCKED";
        if (packageInfo == null) {
            return new JSONObject().put("outcome", "NOT_BLOCKED").put("reset", 0).put("remaining", 0);
        }
        TreeSet<String> treeSet = new TreeSet();
        TreeSet treeSet2 = new TreeSet();
        add(treeSet, treeSet2, packageInfo.activities);
        add(treeSet, treeSet2, packageInfo.receivers);
        add(treeSet, treeSet2, packageInfo.services);
        add(treeSet, treeSet2, packageInfo.providers);
        ArrayList arrayList = new ArrayList();
        for (String str2 : treeSet) {
            if (((Integer) cls.getMethod("getComponentEnabledSetting", ComponentName.class, cls3).invoke(objInvoke, new ComponentName(PACKAGE, str2), 0)).intValue() == 2) {
                z = false;
                arrayList.add(new PackageManager.ComponentEnabledSetting(new ComponentName(PACKAGE, str2), 0, 1));
            } else {
                z = false;
            }
            str = str;
        }
        String str3 = str;
        int i = 0;
        if (!arrayList.isEmpty()) {
            cls.getMethod("setComponentEnabledSettings", List.class, cls3, String.class).invoke(objInvoke, arrayList, 0, "com.android.shell");
        }
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            if (((Integer) cls.getMethod("getComponentEnabledSetting", ComponentName.class, cls3).invoke(objInvoke, new ComponentName(PACKAGE, (String) it.next()), 0)).intValue() == 2) {
                i++;
            }
        }
        return ErrorCode$EnumUnboxingLocalUtility.m724m("outcome", i > 0 ? "INCOMPLETE" : arrayList.isEmpty() ? str3 : "RESTORED").put("reset", arrayList.size()).put("remaining", i);
    }
}
