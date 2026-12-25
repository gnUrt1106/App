package com.xuannguyen.cmtoppo.core;

import android.content.AttributionSource;
import android.content.ComponentName;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Process;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.system.StructStat;
import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import androidx.compose.ui.unit.DpKt;
import androidx.core.os.BundleKt;
import com.xuannguyen.cmtoppo.DeviceInfo;
import com.xuannguyen.cmtoppo.DeviceKt;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.VarHandle;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.PosixFilePermissions;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class KeepUsersMain {
    public static final String LAUNCHER_CLASS = "com.xuannguyen.cmtoppo.MainActivity";
    private static final String PACKAGE = "com.devsync.app";
    public static final KeepUsersMain INSTANCE = new KeepUsersMain();
    private static final Regex HEX64 = new Regex("[a-f0-9]{64}");
    public static final int $stable = 8;

    private KeepUsersMain() {
    }

    private final JSONObject binding(File file, RomProfile romProfile) {
        return ErrorCode$EnumUnboxingLocalUtility.m(1, "schema").put("session", file.getName()).put("profileSha256", romProfile.hash).put("contractSha256", romProfile.effectiveContractHash).put("planSha256", StringsKt.trim(read$default(this, file, "session.sha", 0L, 4, null)).toString()).put("probeApkSha256", StringsKt.trim(read$default(this, file, "users.apk.sha", 0L, 4, null)).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String command$lambda$4(Process process) {
        InputStream inputStream = process.getInputStream();
        try {
            byte[] nBytes = inputStream.readNBytes(65537);
            nBytes.getClass();
            String str = new String(nBytes, Charsets.UTF_8);
            ResultKt.closeFinally(inputStream, (Throwable) null);
            return str;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                ResultKt.closeFinally(inputStream, th);
                throw th2;
            }
        }
    }

    private final void hideOwnedLauncher(File file, int i) throws IllegalAccessException, JSONException, NoSuchMethodException, ErrnoException, InvocationTargetException {
        ComponentName componentNameOwnedLauncherComponent$app$default = ownedLauncherComponent$app$default(this, null, 1, null);
        Object objInvoke = Class.forName("android.app.AppGlobals").getMethod("getPackageManager", null).invoke(null, null);
        Method method = Class.forName("android.content.pm.IPackageManager").getMethod("getComponentEnabledSetting", ComponentName.class, Integer.TYPE);
        String strM = ObjectListKt$$ExternalSyntheticOutline0.m("users.", i, ".launcher.json");
        File file2 = new File(file, strM);
        Object objInvoke2 = method.invoke(objInvoke, componentNameOwnedLauncherComponent$app$default, Integer.valueOf(i));
        objInvoke2.getClass();
        Integer num = (Integer) objInvoke2;
        int iIntValue = num.intValue();
        if (!file2.exists()) {
            if (iIntValue != 0) {
                Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_LAUNCHER_STATE_CHANGED");
                return;
            } else {
                JSONObject jSONObjectPut = new JSONObject().put("userId", i).put("before", 0).put("after", 2).put("state", "INTENT");
                jSONObjectPut.getClass();
                save(file, strM, jSONObjectPut);
            }
        }
        JSONObject jSONObject = new JSONObject(read$default(this, file, strM, 0L, 4, null));
        List list = KeepProfileProof.hashes;
        if (995 > i || i >= 1000 || jSONObject.getInt("userId") != i || jSONObject.getInt("before") != 0 || jSONObject.getInt("after") != 2 || !ArraysKt.toSet(new String[]{"INTENT", "COMMITTED"}).contains(jSONObject.getString("state"))) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_LAUNCHER_OUTCOME_UNKNOWN");
            return;
        }
        if (!ArraysKt.toSet(new Integer[]{0, 2}).contains(num)) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_LAUNCHER_STATE_CHANGED");
            return;
        }
        if (iIntValue == 0) {
            command$app("/system/bin/pm", "disable", "--user", String.valueOf(i), ownedLauncherTarget$app$default(this, null, 1, null));
        }
        Object objInvoke3 = method.invoke(objInvoke, componentNameOwnedLauncherComponent$app$default, Integer.valueOf(i));
        objInvoke3.getClass();
        if (((Integer) objInvoke3).intValue() != 2) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_LAUNCHER_STATE_CHANGED");
        } else {
            if (Intrinsics.areEqual(jSONObject.getString("state"), "COMMITTED")) {
                return;
            }
            JSONObject jSONObjectPut2 = jSONObject.put("state", "COMMITTED");
            jSONObjectPut2.getClass();
            save(file, strM, jSONObjectPut2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:139:0x03e8 A[Catch: Exception -> 0x02b4, TryCatch #5 {Exception -> 0x02b4, blocks: (B:100:0x02be, B:139:0x03e8, B:141:0x03fb, B:144:0x0405, B:145:0x0409, B:147:0x0410, B:151:0x042a, B:153:0x042e, B:158:0x044a, B:104:0x02ce, B:107:0x02d5, B:109:0x02f3, B:112:0x02fb, B:117:0x032c, B:119:0x0330, B:114:0x0318, B:116:0x031e, B:120:0x033e, B:123:0x0349, B:124:0x034e, B:127:0x0357, B:128:0x035c, B:131:0x0365, B:132:0x03bf, B:134:0x03c6, B:135:0x03d5, B:136:0x03dd, B:160:0x044e, B:91:0x0274, B:93:0x027c, B:95:0x0287, B:163:0x045e, B:165:0x046d, B:167:0x0477, B:169:0x0481, B:170:0x049c, B:179:0x04b0, B:180:0x04b7, B:181:0x04b8, B:182:0x04c3, B:185:0x04cb, B:186:0x04d6, B:187:0x04d7, B:188:0x04e2, B:84:0x0259), top: B:244:0x00df, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x03fb A[Catch: Exception -> 0x02b4, TryCatch #5 {Exception -> 0x02b4, blocks: (B:100:0x02be, B:139:0x03e8, B:141:0x03fb, B:144:0x0405, B:145:0x0409, B:147:0x0410, B:151:0x042a, B:153:0x042e, B:158:0x044a, B:104:0x02ce, B:107:0x02d5, B:109:0x02f3, B:112:0x02fb, B:117:0x032c, B:119:0x0330, B:114:0x0318, B:116:0x031e, B:120:0x033e, B:123:0x0349, B:124:0x034e, B:127:0x0357, B:128:0x035c, B:131:0x0365, B:132:0x03bf, B:134:0x03c6, B:135:0x03d5, B:136:0x03dd, B:160:0x044e, B:91:0x0274, B:93:0x027c, B:95:0x0287, B:163:0x045e, B:165:0x046d, B:167:0x0477, B:169:0x0481, B:170:0x049c, B:179:0x04b0, B:180:0x04b7, B:181:0x04b8, B:182:0x04c3, B:185:0x04cb, B:186:0x04d6, B:187:0x04d7, B:188:0x04e2, B:84:0x0259), top: B:244:0x00df, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x0405 A[Catch: Exception -> 0x02b4, TryCatch #5 {Exception -> 0x02b4, blocks: (B:100:0x02be, B:139:0x03e8, B:141:0x03fb, B:144:0x0405, B:145:0x0409, B:147:0x0410, B:151:0x042a, B:153:0x042e, B:158:0x044a, B:104:0x02ce, B:107:0x02d5, B:109:0x02f3, B:112:0x02fb, B:117:0x032c, B:119:0x0330, B:114:0x0318, B:116:0x031e, B:120:0x033e, B:123:0x0349, B:124:0x034e, B:127:0x0357, B:128:0x035c, B:131:0x0365, B:132:0x03bf, B:134:0x03c6, B:135:0x03d5, B:136:0x03dd, B:160:0x044e, B:91:0x0274, B:93:0x027c, B:95:0x0287, B:163:0x045e, B:165:0x046d, B:167:0x0477, B:169:0x0481, B:170:0x049c, B:179:0x04b0, B:180:0x04b7, B:181:0x04b8, B:182:0x04c3, B:185:0x04cb, B:186:0x04d6, B:187:0x04d7, B:188:0x04e2, B:84:0x0259), top: B:244:0x00df, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x0410 A[Catch: Exception -> 0x02b4, TryCatch #5 {Exception -> 0x02b4, blocks: (B:100:0x02be, B:139:0x03e8, B:141:0x03fb, B:144:0x0405, B:145:0x0409, B:147:0x0410, B:151:0x042a, B:153:0x042e, B:158:0x044a, B:104:0x02ce, B:107:0x02d5, B:109:0x02f3, B:112:0x02fb, B:117:0x032c, B:119:0x0330, B:114:0x0318, B:116:0x031e, B:120:0x033e, B:123:0x0349, B:124:0x034e, B:127:0x0357, B:128:0x035c, B:131:0x0365, B:132:0x03bf, B:134:0x03c6, B:135:0x03d5, B:136:0x03dd, B:160:0x044e, B:91:0x0274, B:93:0x027c, B:95:0x0287, B:163:0x045e, B:165:0x046d, B:167:0x0477, B:169:0x0481, B:170:0x049c, B:179:0x04b0, B:180:0x04b7, B:181:0x04b8, B:182:0x04c3, B:185:0x04cb, B:186:0x04d6, B:187:0x04d7, B:188:0x04e2, B:84:0x0259), top: B:244:0x00df, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:150:0x0429  */
    /* JADX WARN: Code duplicated, block: B:153:0x042e A[Catch: Exception -> 0x02b4, TryCatch #5 {Exception -> 0x02b4, blocks: (B:100:0x02be, B:139:0x03e8, B:141:0x03fb, B:144:0x0405, B:145:0x0409, B:147:0x0410, B:151:0x042a, B:153:0x042e, B:158:0x044a, B:104:0x02ce, B:107:0x02d5, B:109:0x02f3, B:112:0x02fb, B:117:0x032c, B:119:0x0330, B:114:0x0318, B:116:0x031e, B:120:0x033e, B:123:0x0349, B:124:0x034e, B:127:0x0357, B:128:0x035c, B:131:0x0365, B:132:0x03bf, B:134:0x03c6, B:135:0x03d5, B:136:0x03dd, B:160:0x044e, B:91:0x0274, B:93:0x027c, B:95:0x0287, B:163:0x045e, B:165:0x046d, B:167:0x0477, B:169:0x0481, B:170:0x049c, B:179:0x04b0, B:180:0x04b7, B:181:0x04b8, B:182:0x04c3, B:185:0x04cb, B:186:0x04d6, B:187:0x04d7, B:188:0x04e2, B:84:0x0259), top: B:244:0x00df, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x0447  */
    /* JADX WARN: Code duplicated, block: B:208:0x0545  */
    /* JADX WARN: Code duplicated, block: B:209:0x0547  */
    /* JADX WARN: Code duplicated, block: B:212:0x0553  */
    /* JADX WARN: Code duplicated, block: B:214:0x056a  */
    /* JADX WARN: Code duplicated, block: B:217:0x0579  */
    /* JADX WARN: Code duplicated, block: B:218:0x057e  */
    /* JADX WARN: Code duplicated, block: B:221:0x0582  */
    /* JADX WARN: Code duplicated, block: B:223:0x058c  */
    /* JADX WARN: Code duplicated, block: B:226:0x059d  */
    /* JADX WARN: Code duplicated, block: B:230:0x05b2  */
    /* JADX WARN: Code duplicated, block: B:231:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:234:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:252:0x0429 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:253:0x0427 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:? A[LOOP:0: B:145:0x0409->B:254:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v66, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6, types: [com.xuannguyen.cmtoppo.core.KeepUsersMain] */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v16 */
    /* JADX WARN: Type inference failed for: r21v17 */
    /* JADX WARN: Type inference failed for: r21v18, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r21v19 */
    /* JADX WARN: Type inference failed for: r21v20 */
    /* JADX WARN: Type inference failed for: r21v5 */
    /* JADX WARN: Type inference failed for: r21v6 */
    /* JADX WARN: Type inference failed for: r21v7 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.lang.String] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: NullPointerException in pass: ProcessVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getUseList()" because "ssaVar" is null
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.processBlock(ProcessVariables.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:93)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.removeUnusedResults(ProcessVariables.java:73)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.visit(ProcessVariables.java:48)
        */
    public static final void main(java.lang.String[] r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1520
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.core.KeepUsersMain.main(java.lang.String[]):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit main$lambda$76(RomProfile romProfile, File file) throws IOException {
        DeviceInfo deviceInfo = DeviceKt.readDeviceInfo(null);
        KeepUsersMain keepUsersMain = INSTANCE;
        file.getClass();
        String string = StringsKt.trim(keepUsersMain.read(file, "source.slot", 16L)).toString();
        romProfile.getClass();
        string.getClass();
        if (ArraysKt.toSet(new String[]{"a", "b"}).contains(string) && StringsKt__StringsJVMKt.equals(deviceInfo.slot, string) && deviceInfo.bootCompleted && DeviceKt.bootStateAllowed(deviceInfo, romProfile) && romProfile.matches(deviceInfo.fingerprint, deviceInfo.kernel, deviceInfo.version, deviceInfo.projectId)) {
            reply$default(keepUsersMain, keepUsersMain.refreshPreservation(file, romProfile, Integer.parseInt(StringsKt.trim(keepUsersMain.command$app("/system/bin/settings", "get", "global", "boot_count")).toString())), null, 2, null);
            return Unit.INSTANCE;
        }
        Util$$ExternalSyntheticLambda2.m$1("CMT_SPACE_REFRESH_SOURCE_BOOT");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit main$lambda$78(File file, boolean z, RomProfile romProfile) throws IOException {
        DeviceInfo deviceInfo = DeviceKt.readDeviceInfo(null);
        String str = deviceInfo.fingerprint;
        boolean z2 = deviceInfo.bootCompleted;
        KeepUsersMain keepUsersMain = INSTANCE;
        file.getClass();
        String string = StringsKt.trim(keepUsersMain.read(file, "source.slot", 16L)).toString();
        boolean z3 = !z && ArraysKt.toSet(new String[]{"a", "b"}).contains(string) && deviceInfo.getOtherSlot().equalsIgnoreCase(string) && z2 && DeviceKt.bootStateAllowed(deviceInfo, romProfile) && Intrinsics.areEqual(str, romProfile.targetFingerprint);
        if (!z3) {
            romProfile.getClass();
            string.getClass();
            if (!ArraysKt.toSet(new String[]{"a", "b"}).contains(string) || !StringsKt__StringsJVMKt.equals(deviceInfo.slot, string) || !z2 || !DeviceKt.bootStateAllowed(deviceInfo, romProfile) || !romProfile.matches(str, deviceInfo.kernel, deviceInfo.version, deviceInfo.projectId)) {
                Util$$ExternalSyntheticLambda2.m$1("CMT_SPACE_PRESERVATION_SOURCE_BOOT");
                return null;
            }
        }
        reply$default(keepUsersMain, keepUsersMain.preservation(file, romProfile, z, z3), null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean main$lambda$79(String str) {
        str.getClass();
        return !StringsKt.isBlank(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable main$lambda$84(Throwable th) {
        th.getClass();
        return th.getCause();
    }

    private final String nonce() {
        byte[] bArr = new byte[32];
        new SecureRandom().nextBytes(bArr);
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i = 0;
        for (byte b : bArr) {
            i++;
            if (i > 1) {
                sb.append((CharSequence) "");
            }
            sb.append(nonce$lambda$1(b));
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    private static final CharSequence nonce$lambda$1(byte b) {
        return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(b & 255)}, 1));
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 22671. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    private final org.json.JSONObject observe(java.io.File r60, com.xuannguyen.cmtoppo.core.RomProfile r61, org.json.JSONObject r62) throws org.json.JSONException, android.system.ErrnoException {
        /*
            Method dump skipped, instruction units count: 2267
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.core.KeepUsersMain.observe(java.io.File, com.xuannguyen.cmtoppo.core.RomProfile, org.json.JSONObject):org.json.JSONObject");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable observe$lambda$72(Throwable th) {
        th.getClass();
        return th.getCause();
    }

    public static /* synthetic */ ComponentName ownedLauncherComponent$app$default(KeepUsersMain keepUsersMain, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "com.devsync.app";
        }
        return keepUsersMain.ownedLauncherComponent$app(str);
    }

    public static /* synthetic */ String ownedLauncherTarget$app$default(KeepUsersMain keepUsersMain, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "com.devsync.app";
        }
        return keepUsersMain.ownedLauncherTarget$app(str);
    }

    private final void prepare(File file, RomProfile romProfile, JSONObject jSONObject, String str) throws Throwable {
        JSONObject jSONObject2;
        RomProfile romProfile2;
        Object objCreateFailure;
        Regex regex = SessionLedger.HEX64;
        LedgerVerdict ledgerVerdictProject = SessionLedger.project(SessionLedger.scanDiskFacts(file), new LedgerQuery(romProfile, null, 0, null, "", null, false, null, null, 4078));
        if (ledgerVerdictProject.crossedWriteBoundary || ledgerVerdictProject.hasWorkerRequested) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_PREPARE_AFTER_WRITE");
            return;
        }
        JSONObject jSONObjectBinding = binding(file, romProfile);
        if (!ErrorCode$EnumUnboxingLocalUtility.m725m(file, "users.before.json")) {
            JSONObject jSONObjectPut = new JSONObject(jSONObjectBinding.toString()).put("snapshot", jSONObject).put("classification", str);
            jSONObjectPut.getClass();
            save(file, "users.before.json", jSONObjectPut);
        }
        JSONObject jSONObject3 = new JSONObject(read(file, "users.before.json", 2097152L));
        jSONObjectBinding.getClass();
        requireBinding(jSONObject3, jSONObjectBinding);
        OemDormantSecondary oemDormantSecondary = OemDormantSecondary.INSTANCE;
        boolean zApplies = OemDormantSecondary.applies(romProfile);
        boolean zApplies2 = OemDormantSecondary.applies(romProfile);
        boolean zApplies3 = OemDormantSecondary.applies(romProfile);
        JSONObject jSONObject4 = jSONObject3.getJSONObject("snapshot");
        Set set = KeepUserPolicy.STOPPED_SECONDARY_TYPES;
        jSONObject4.getClass();
        if (KeepUserPolicy.stable(jSONObject4).equals(KeepUserPolicy.stable(jSONObject))) {
            jSONObject2 = jSONObject;
            romProfile2 = romProfile;
        } else {
            romProfile2 = romProfile;
            jSONObject2 = jSONObject;
            if (!allowPreWritePackageDrift$app(file, romProfile, zApplies, jSONObject4, jSONObject)) {
                Util$$ExternalSyntheticLambda2.m((Object) ObjectListKt$$ExternalSyntheticOutline0.m("CMT_USERS_SOURCE_CHANGED (", KeepUserPolicy.diffSummary(jSONObject4, jSONObject2), ")"));
                return;
            }
        }
        HistoricalSessionPolicy historicalSessionPolicy = HistoricalSessionPolicy.INSTANCE;
        String name = file.getName();
        name.getClass();
        prepareProofs(file, jSONObject2, jSONObjectBinding, "users", HistoricalSessionPolicy.isArchivedSpaceTrial(romProfile2, name), romProfile2.dormantSecondaryTrial);
        JSONObject jSONObject5 = jSONObject2;
        if (zApplies && OemDormantSecondary.hasDormantUser(jSONObject5)) {
            List listListOf = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "write.started", "quarantine.requested", "done"});
            if (!listListOf.isEmpty()) {
                Iterator it = listListOf.iterator();
                while (it.hasNext()) {
                    if (ErrorCode$EnumUnboxingLocalUtility.m725m(file, (String) it.next())) {
                        Util$$ExternalSyntheticLambda2.m$1("CMT_SPACE_PRESERVATION_WRITE_PENDING");
                        return;
                    }
                }
            }
            Integer numDormantUserId = OemDormantSecondary.dormantUserId(jSONObject5);
            if (numDormantUserId == null) {
                Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_UNSUPPORTED");
                return;
            }
            int iIntValue = numDormantUserId.intValue();
            ArrayList arrayListRootsForUser = BundleKt.rootsForUser(iIntValue);
            Path path = Paths.get(ObjectListKt$$ExternalSyntheticOutline0.m("/data/system/users/", iIntValue, "/settings_secure.xml"), new String[0]);
            path.getClass();
            JSONArray jSONArray = jSONObject5.getJSONArray("users");
            IntRange intRangeUntil = UnsignedKt.until(0, jSONArray.length());
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil));
            Iterator it2 = intRangeUntil.iterator();
            while (true) {
                IntProgressionIterator intProgressionIterator = (IntProgressionIterator) it2;
                if (!intProgressionIterator.hasNext) {
                    break;
                } else {
                    ErrorCode$EnumUnboxingLocalUtility.m(intProgressionIterator, jSONArray, arrayList);
                }
            }
            int size = arrayList.size();
            Object obj = null;
            int i = 0;
            boolean z = false;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                arrayList = arrayList;
                if (((JSONObject) obj2).getInt("id") == iIntValue) {
                    if (z) {
                        Util$$ExternalSyntheticLambda2.m("Collection contains more than one matching element.");
                        return;
                    } else {
                        obj = obj2;
                        z = true;
                    }
                }
            }
            if (!z) {
                ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m("Collection contains no element matching the predicate.");
                return;
            }
            JSONObject jSONObject6 = (JSONObject) obj;
            jSONObject6.getClass();
            OemDormantSecondary.requireDormant(jSONObject6);
            String string = jSONObject6.getJSONObject("dormantEvidence").getJSONObject("deBaseline").getString("sha256");
            File file2 = new File(file, "preservation-private");
            Path path2 = file2.toPath();
            LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
            if (Files.notExists(path2, linkOption)) {
                Files.createDirectory(file2.toPath(), PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rwx------")));
                OemDormantSecondary.syncPermissionsAndOwner(file2, file, true);
            }
            Object attribute = Files.getAttribute(file2.toPath(), "unix:mode", linkOption);
            attribute.getClass();
            int iIntValue2 = ((Number) attribute).intValue();
            if (!Files.isDirectory(file2.toPath(), linkOption) || (iIntValue2 & 63) != 0 || (OemDormantSecondary.isAndroidRoot() && Os.lstat(file2.getPath()).st_uid != Os.stat(file.getPath()).st_uid)) {
                Util$$ExternalSyntheticLambda2.m$1("CMT_SPACE_BACKUP_DIRECTORY");
                return;
            }
            File file3 = new File(file2, iIntValue == 10 ? "user10.zip" : ObjectListKt$$ExternalSyntheticOutline0.m("user", iIntValue, ".zip"));
            if (Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file, "preservation.backup.json"), linkOption)) {
                JSONObject jSONObjectInspect = PrivateTreeBackup.inspect(arrayListRootsForUser);
                if (!PrivateTreeBackup.fingerprint(jSONObjectInspect).equals(string)) {
                    Util$$ExternalSyntheticLambda2.m$1("CMT_SPACE_PRESERVATION_SOURCE_CHANGED");
                    return;
                }
                JSONObject jSONObjectCreate = PrivateTreeBackup.create(arrayListRootsForUser, file3.toPath(), jSONObjectBinding, jSONObjectInspect);
                OemDormantSecondary.syncPermissionsAndOwner(file3, file, false);
                JSONObject jSONObjectPut2 = new JSONObject(jSONObjectBinding.toString()).put("backup", jSONObjectCreate).put("snapshot", jSONObject5);
                jSONObjectPut2.getClass();
                OemDormantSecondary.saveRecord(file, "preservation.backup.json", jSONObjectPut2);
            }
            JSONObject record$default = OemDormantSecondary.readRecord$default(oemDormantSecondary, file);
            OemDormantSecondary.requireBinding(record$default, jSONObjectBinding);
            JSONObject jSONObject7 = record$default.getJSONObject("backup");
            JSONObject jSONObjectVerify = PrivateTreeBackup.verify(file3.toPath(), jSONObject7, jSONObjectBinding);
            JSONObject jSONObjectInspect2 = PrivateTreeBackup.inspect(arrayListRootsForUser);
            if (!Intrinsics.areEqual(jSONObject7.getString("treeSha256"), PrivateTreeBackup.fingerprint(jSONObjectInspect2))) {
                try {
                    objCreateFailure = Boolean.valueOf(PrivateTreeBackup.matchesSecureSettingsIds(file3.toPath(), jSONObjectVerify, jSONObjectInspect2, path));
                } catch (Throwable th) {
                    objCreateFailure = ResultKt.createFailure(th);
                }
                Object obj3 = Boolean.FALSE;
                if (objCreateFailure instanceof Result.Failure) {
                    objCreateFailure = obj3;
                }
                if (!((Boolean) objCreateFailure).booleanValue()) {
                    Util$$ExternalSyntheticLambda2.m$1("CMT_SPACE_PRESERVATION_SOURCE_CHANGED");
                    return;
                }
            }
            Set set2 = KeepUserPolicy.STOPPED_SECONDARY_TYPES;
            JSONObject jSONObject8 = record$default.getJSONObject("snapshot");
            jSONObject8.getClass();
            if (!KeepUserPolicy.stable(jSONObject8).equals(KeepUserPolicy.stable(jSONObject5))) {
                Util$$ExternalSyntheticLambda2.m$1("CMT_SPACE_PRESERVATION_SOURCE_CHANGED");
                return;
            } else {
                JSONObject jSONObjectPut3 = new JSONObject(jSONObjectBinding.toString()).put("backup", jSONObject7).put("preservedUser", iIntValue).put("scope", "DE data and user metadata; not a complete device or key backup");
                jSONObjectPut3.getClass();
                OemDormantSecondary.saveRecord(file, "preservation.backup.summary.json", jSONObjectPut3);
            }
        } else {
            zApplies2 = zApplies2;
        }
        JSONObject jSONObjectSnapshot$default = snapshot$default(this, file, romProfile, false, 4, null);
        JSONObject jSONObject9 = romProfile.cloneUserPolicy;
        if (jSONObject9 == null) {
            Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
            return;
        }
        KeepUserPolicy.classify(jSONObjectSnapshot$default, jSONObject9, zApplies, zApplies2, zApplies3);
        if (!KeepUserPolicy.stable(jSONObject5).equals(KeepUserPolicy.stable(jSONObjectSnapshot$default)) && !allowPreWritePackageDrift$app(file, romProfile, zApplies, jSONObject5, jSONObjectSnapshot$default)) {
            Util$$ExternalSyntheticLambda2.m((Object) ObjectListKt$$ExternalSyntheticOutline0.m("CMT_USERS_CHANGED_DURING_PREPARE (", KeepUserPolicy.diffSummary(jSONObject5, jSONObjectSnapshot$default), ")"));
            return;
        }
        JSONObject jSONObjectPut4 = new JSONObject(jSONObjectBinding.toString()).put("snapshot", jSONObjectSnapshot$default).put("classification", str);
        byte[] bytes = KeepUserPolicy.stable(jSONObjectSnapshot$default).getBytes(Charsets.UTF_8);
        bytes.getClass();
        JSONObject jSONObjectPut5 = jSONObjectPut4.put("inventorySha256", RomProfileKt.sha256(bytes));
        jSONObjectPut5.getClass();
        save(file, "users.prepared.json", jSONObjectPut5);
    }

    private final void prepareProofs(File file, JSONObject jSONObject, JSONObject jSONObject2, String str, boolean z, JSONObject jSONObject3) throws JSONException, IllegalAccessException, InterruptedException, NoSuchMethodException, IOException, ErrnoException, InvocationTargetException {
        JSONObject jSONObject4;
        String str2;
        KeepUsersMain keepUsersMain;
        int i;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        JSONObject jSONObject5;
        String str8;
        String str9;
        JSONObject jSONObjectPut;
        JSONObject jSONObject6;
        KeepUsersMain keepUsersMain2;
        String str10;
        KeepUsersMain keepUsersMain3 = this;
        JSONObject jSONObject7 = jSONObject2;
        JSONObject jSONObject8 = jSONObject3;
        int i2 = Integer.parseInt(StringsKt.trim(keepUsersMain3.command$app("/system/bin/settings", "get", "global", "boot_count")).toString());
        if (z) {
            HistoricalSessionPolicy historicalSessionPolicy = HistoricalSessionPolicy.INSTANCE;
            String name = file.getName();
            name.getClass();
            LinkedHashMap linkedHashMap = DormantSecondaryAdmission.original;
            JSONObject jSONObjectPut2 = DpKt.applies(jSONObject8) ? DpKt.sourceBinding().put("session", "9aa16818-799f-4fbe-996b-3e78d5083d1b") : DormantSecondaryAdmission.binding(name);
            jSONObjectPut2.getClass();
            jSONObject4 = jSONObjectPut2;
        } else {
            jSONObject4 = jSONObject7;
        }
        Set set = KeepUserPolicy.STOPPED_SECONDARY_TYPES;
        ArrayList arrayListRequiredUsers = KeepUserPolicy.requiredUsers(jSONObject);
        int size = arrayListRequiredUsers.size();
        int i3 = 0;
        while (i3 < size) {
            int i4 = i3 + 1;
            int iIntValue = ((Number) arrayListRequiredUsers.get(i3)).intValue();
            JSONObject jSONObjectState = keepUsersMain3.state(jSONObject, iIntValue);
            if (!jSONObjectState.getBoolean("unlocked")) {
                Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_UNLOCK_REQUIRED");
                return;
            }
            String str11 = str + "." + iIntValue + ".intent.json";
            String str12 = str + "." + iIntValue + ".proof.json";
            boolean z2 = true;
            if (z) {
                HistoricalSessionPolicy historicalSessionPolicy2 = HistoricalSessionPolicy.INSTANCE;
                String string = jSONObject7.getString("probeApkSha256");
                string.getClass();
                JSONObject jSONObjectArchivedProbeRequest = HistoricalSessionPolicy.archivedProbeRequest(file, iIntValue, string, jSONObject8);
                str2 = "userId";
                i = iIntValue;
                str3 = "probeApkSha256";
                str4 = "serial";
                str5 = str11;
                str6 = "sourceBoot";
                str9 = "installedByCmt";
                str7 = "nonce";
                jSONObjectPut = jSONObjectArchivedProbeRequest;
                jSONObject5 = jSONObjectState;
                keepUsersMain = this;
                str8 = "cmtInstalled";
            } else if (ErrorCode$EnumUnboxingLocalUtility.m725m(file, str11)) {
                str5 = str11;
                str2 = "userId";
                str6 = "sourceBoot";
                i = iIntValue;
                str3 = "probeApkSha256";
                str4 = "serial";
                str7 = "nonce";
                keepUsersMain = this;
                jSONObject5 = jSONObjectState;
                str8 = "cmtInstalled";
                jSONObjectPut = new JSONObject(read$default(keepUsersMain, file, str5, 0L, 4, null));
                str9 = "installedByCmt";
            } else {
                str2 = "userId";
                keepUsersMain = this;
                i = iIntValue;
                str3 = "probeApkSha256";
                str4 = "serial";
                str5 = str11;
                str6 = "sourceBoot";
                str7 = "nonce";
                jSONObject5 = jSONObjectState;
                str8 = "cmtInstalled";
                str9 = "installedByCmt";
                jSONObjectPut = new JSONObject(jSONObject2.toString()).put(str2, i).put(str4, jSONObject5.getLong(str4)).put(str6, i2).put(str7, keepUsersMain.nonce()).put(str9, !jSONObject5.getBoolean(str8) || (995 <= i && i < 1000 && new File(file, ObjectListKt$$ExternalSyntheticOutline0.m("users.", i, ".launcher.json")).exists()));
            }
            jSONObjectPut.getClass();
            JSONObject jSONObject9 = jSONObject4;
            keepUsersMain.requireBinding(jSONObjectPut, jSONObject9);
            if (jSONObjectPut.getLong(str4) != jSONObject5.getLong(str4) || (!z && jSONObjectPut.getInt(str6) != i2)) {
                Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_PREPARE_BOOT_CHANGED");
                return;
            }
            if (jSONObjectPut.getInt(str2) != i) {
                Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_PROOF_UID");
                return;
            }
            List list = KeepProfileProof.hashes;
            boolean z3 = jSONObject5.getBoolean(str8);
            jSONObject7 = jSONObject2;
            String string2 = jSONObject7.getString(str3);
            JSONObject jSONObject10 = null;
            if (!z) {
                string2 = null;
            }
            KeepProfileProof.validateBinding(jSONObjectPut);
            if (string2 != null && !Intrinsics.areEqual(jSONObjectPut.getString("observerApkSha256"), string2)) {
                Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_PROBE_CODE_CHANGED");
                return;
            }
            if (z3) {
                z2 = false;
            } else if (!jSONObjectPut.getBoolean(str9) || jSONObjectPut.getInt(str2) == 0) {
                Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_PROBE_REMOVED");
                return;
            }
            if (!ErrorCode$EnumUnboxingLocalUtility.m725m(file, str5)) {
                keepUsersMain.save(file, str5, jSONObjectPut);
            }
            if (z2) {
                keepUsersMain.command$app("/system/bin/cmd", "package", "install-existing", "--user", String.valueOf(i), "com.devsync.app");
            }
            if (jSONObjectPut.getBoolean(str9)) {
                keepUsersMain.hideOwnedLauncher(file, i);
            }
            JSONObject jSONObjectPut3 = new JSONObject(jSONObjectPut.toString()).put(str7, keepUsersMain.nonce());
            if (z) {
                HistoricalSessionPolicy historicalSessionPolicy3 = HistoricalSessionPolicy.INSTANCE;
                jSONObject6 = jSONObject3;
                jSONObject10 = HistoricalSessionPolicy.archivedExpectedProof(file, i, jSONObject6);
                keepUsersMain2 = keepUsersMain;
                str10 = str12;
            } else {
                jSONObject6 = jSONObject3;
                File file2 = new File(file, str12);
                if (!file2.exists()) {
                    file2 = null;
                }
                if (file2 != null) {
                    str10 = str12;
                    keepUsersMain2 = this;
                    jSONObject10 = new JSONObject(read$default(INSTANCE, file, str10, 0L, 4, null));
                } else {
                    keepUsersMain2 = keepUsersMain;
                    str10 = str12;
                }
            }
            String str13 = jSONObject10 == null ? "prepare" : "observe";
            jSONObjectPut3.getClass();
            JSONObject jSONObjectProbe = keepUsersMain2.probe(str13, jSONObjectPut3);
            KeepProfileProof.verify(jSONObjectPut3, jSONObjectProbe, jSONObject10);
            if (!new File(file, str10).exists()) {
                keepUsersMain2.save(file, str10, jSONObjectProbe);
            }
            keepUsersMain3 = keepUsersMain2;
            jSONObject8 = jSONObject6;
            arrayListRequiredUsers = arrayListRequiredUsers;
            size = size;
            i3 = i4;
            jSONObject4 = jSONObject9;
        }
    }

    public static /* synthetic */ void prepareProofs$default(KeepUsersMain keepUsersMain, File file, JSONObject jSONObject, JSONObject jSONObject2, String str, boolean z, JSONObject jSONObject3, int i, Object obj) throws JSONException, IllegalAccessException, InterruptedException, NoSuchMethodException, IOException, ErrnoException, InvocationTargetException {
        if ((i & 16) != 0) {
            z = false;
        }
        boolean z2 = z;
        if ((i & 32) != 0) {
            jSONObject3 = null;
        }
        keepUsersMain.prepareProofs(file, jSONObject, jSONObject2, str, z2, jSONObject3);
    }

    /* JADX WARN: Code duplicated, block: B:57:0x013c  */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004c, code lost:
    
        if (androidx.core.os.BundleKt.needsReview(r29, r5) != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b1, code lost:
    
        if (r2.entries.containsKey("users.prepared.json") == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0109, code lost:
    
        if (r10 > r11.getInt("sourceBoot")) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final org.json.JSONObject preservation(java.io.File r28, com.xuannguyen.cmtoppo.core.RomProfile r29, boolean r30, boolean r31) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1064
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.core.KeepUsersMain.preservation(java.io.File, com.xuannguyen.cmtoppo.core.RomProfile, boolean, boolean):org.json.JSONObject");
    }

    private final Pair preservationSnapshot(File file, RomProfile romProfile, boolean z, boolean z2) throws JSONException, ClassNotFoundException {
        Pair pair;
        String str = romProfile.packageRetentionPolicy;
        str.getClass();
        JSONObject jSONObjectCollect$default = SimUpgrade.collect$default(2, str);
        JSONArray jSONArray = jSONObjectCollect$default.getJSONArray("users");
        IntRange intRangeUntil = UnsignedKt.until(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil));
        Iterator it = intRangeUntil.iterator();
        while (true) {
            IntProgressionIterator intProgressionIterator = (IntProgressionIterator) it;
            if (!intProgressionIterator.hasNext) {
                break;
            }
            ErrorCode$EnumUnboxingLocalUtility.m(intProgressionIterator, jSONArray, arrayList);
        }
        int size = arrayList.size();
        Object obj = null;
        boolean z3 = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                if (!z3) {
                    break;
                }
                break;
            }
            Object obj2 = arrayList.get(i);
            i++;
            if (((JSONObject) obj2).getInt("id") == 10) {
                if (!z3) {
                    z3 = true;
                    obj = obj2;
                }
            }
            obj = null;
            break;
        }
        JSONObject jSONObject = (JSONObject) obj;
        if (jSONObject != null || !z2) {
            if (jSONObject == null) {
                Util$$ExternalSyntheticLambda2.m$1("CMT_SPACE_PRESERVATION_IDENTITY_CHANGED");
                return null;
            }
            JSONObject jSONObjectDescribe = DpKt.describe(10);
            if (!z2 || !jSONObjectDescribe.getJSONObject("identity").optBoolean("initialized")) {
                jSONObject.put("preservationEvidence", jSONObjectDescribe);
                if (!z && Intrinsics.areEqual(romProfile.id, "v2_x9pro_glo17_102_full_keep")) {
                    BundleKt.requireDormant(jSONObject, true);
                }
                HistoricalSessionPolicy historicalSessionPolicy = HistoricalSessionPolicy.INSTANCE;
                String str2 = romProfile.hash;
                String name = file.getName();
                name.getClass();
                str2.getClass();
                if (str2.equals("5f81e870a3f5aa32f9f897593ea22ab7619065ab1f8df0ccd23d2771f8407df5")) {
                    pair = new Pair(name.equals("0474cca1-3b7c-423b-86ae-428851778d95") ? null : "070c6ab85914370a1c7e6e32ea7376f98a620eb6259a1d3eea4bfedc6764ce08", 1);
                } else {
                    pair = str2.equals("6f2dda3719b1e895b86761a998bfbb842dccfdf4f54ff48665d444cac575e2a3") ? new Pair("2968c43c22e02aec51c9c69700be78cea5d3aa109634be0c4bc2aece05f721a8", 2) : null;
                }
                if (pair != null) {
                    Object obj3 = pair.first;
                    if (!z || (obj3 != null && !Intrinsics.areEqual(DpKt.deDigest().getString("sha256"), obj3))) {
                        Util$$ExternalSyntheticLambda2.m$1("CMT_SPACE_PRESERVATION_SOURCE_CHANGED");
                        return null;
                    }
                }
                JSONObject jSONObject2 = romProfile.cloneUserPolicy;
                if (jSONObject2 != null) {
                    BundleKt.classify(jSONObjectCollect$default, jSONObject2, z, pair != null ? ((Number) pair.second).intValue() : 0);
                    return new Pair(jSONObjectCollect$default, PrivateTreeBackup.inspect(BundleKt.rootsForUser(10)));
                }
                Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
                return null;
            }
        }
        return null;
    }

    public static /* synthetic */ Pair preservationSnapshot$default(KeepUsersMain keepUsersMain, File file, RomProfile romProfile, boolean z, boolean z2, int i, Object obj) {
        if ((i & 8) != 0) {
            z2 = false;
        }
        return keepUsersMain.preservationSnapshot(file, romProfile, z, z2);
    }

    private final JSONObject probe(String str, JSONObject jSONObject) throws JSONException, IllegalAccessException, InterruptedException, NoSuchMethodException, InvocationTargetException {
        KeepProfileProof.validateBinding(jSONObject);
        int i = jSONObject.getInt("userId");
        Object objInvoke = Class.forName("android.app.ActivityManager").getMethod("getService", null).invoke(null, null);
        Method method = objInvoke.getClass().getMethod("getContentProviderExternal", String.class, Integer.TYPE, IBinder.class, String.class);
        Object objInvoke2 = null;
        for (int i2 = 0; i2 < 10; i2++) {
            objInvoke2 = method.invoke(objInvoke, "com.devsync.app.keep-profile-probe", Integer.valueOf(i), null, "com.devsync.app.keep-profile-probe");
            if (objInvoke2 != null) {
                break;
            }
            if (i2 < 9) {
                Thread.sleep(300L);
            }
        }
        if (objInvoke2 == null) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_PROVIDER_UNAVAILABLE");
            return null;
        }
        try {
            Object obj = objInvoke2.getClass().getField("provider").get(objInvoke2);
            Object objInvoke3 = obj.getClass().getMethod("call", AttributionSource.class, String.class, String.class, String.class, Bundle.class).invoke(obj, new AttributionSource.Builder(Process.myUid()).setPackageName(Process.myUid() == 2000 ? "com.android.shell" : "root").build(), "com.devsync.app.keep-profile-probe", str, jSONObject.toString(), null);
            objInvoke3.getClass();
            String string = ((Bundle) objInvoke3).getString("result");
            if (string == null) {
                throw new IllegalStateException("Required value was null.");
            }
            JSONObject jSONObject2 = new JSONObject(string);
            objInvoke.getClass().getMethod("removeContentProviderExternal", String.class, IBinder.class).invoke(objInvoke, "com.devsync.app.keep-profile-probe", null);
            return jSONObject2;
        } catch (Throwable th) {
            objInvoke.getClass().getMethod("removeContentProviderExternal", String.class, IBinder.class).invoke(objInvoke, "com.devsync.app.keep-profile-probe", null);
            throw th;
        }
    }

    private final String read(File file, String str, long j) throws ErrnoException {
        File file2 = new File(file, str);
        StructStat structStatLstat = Os.lstat(file2.getPath());
        if (OsConstants.S_ISREG(structStatLstat.st_mode) && structStatLstat.st_nlink == 1) {
            long j2 = structStatLstat.st_size;
            if (1 <= j2 && j2 <= j) {
                return FilesKt.readText(file2, Charsets.UTF_8);
            }
        }
        Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_RECORD_UNREADABLE");
        return null;
    }

    public static /* synthetic */ String read$default(KeepUsersMain keepUsersMain, File file, String str, long j, int i, Object obj) {
        if ((i & 4) != 0) {
            j = 65536;
        }
        return keepUsersMain.read(file, str, j);
    }

    private final JSONObject refreshPreservation(File file, RomProfile romProfile, int i) throws Throwable {
        JSONArray jSONArray;
        HistoricalSessionPolicy historicalSessionPolicy = HistoricalSessionPolicy.INSTANCE;
        HistoricalSessionPolicy.requireFreshSourceRefreshReady(file, romProfile, i);
        JSONObject jSONObjectBinding = binding(file, romProfile);
        JSONObject jSONObjectRefreshPreservation$collect = refreshPreservation$collect(romProfile);
        JSONObject jSONObject = new JSONObject(read(file, "preservation.backup.json", 2097152L)).getJSONObject("snapshot");
        Set set = KeepUserPolicy.STOPPED_SECONDARY_TYPES;
        jSONObject.getClass();
        int i2 = 0;
        KeepUserPolicy.requireSameIdentity(jSONObject, jSONObjectRefreshPreservation$collect, false);
        JSONArray jSONArray2 = jSONObject.getJSONArray("users");
        int length = jSONArray2.length();
        int i3 = 0;
        while (i3 < length) {
            JSONObject jSONObject2 = jSONArray2.getJSONObject(i3);
            JSONObject jSONObjectState = state(jSONObjectRefreshPreservation$collect, jSONObject2.getInt("id"));
            JSONArray jSONArray3 = jSONObjectState.getJSONArray("protectedPackageIdentities");
            IntRange intRangeUntil = UnsignedKt.until(i2, jSONArray3.length());
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil));
            Iterator it = intRangeUntil.iterator();
            while (true) {
                IntProgressionIterator intProgressionIterator = (IntProgressionIterator) it;
                jSONArray = jSONArray2;
                if (intProgressionIterator.hasNext) {
                    arrayList.add(jSONArray3.getString(intProgressionIterator.nextInt()));
                    jSONArray2 = jSONArray;
                }
            }
            Set set2 = CollectionsKt.toSet(arrayList);
            Set set3 = KeepUserPolicy.STOPPED_SECONDARY_TYPES;
            KeepUserPolicy.requirePrivatePackageRow(jSONObject2, jSONObjectState, set2);
            i3++;
            jSONArray2 = jSONArray;
            i2 = 0;
        }
        File file2 = new File(file, "preservation-private");
        StructStat structStatLstat = Os.lstat(file2.getPath());
        if (!OsConstants.S_ISDIR(structStatLstat.st_mode) || (structStatLstat.st_mode & 63) != 0 || structStatLstat.st_uid != Os.stat(file.getPath()).st_uid) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_SPACE_BACKUP_DIRECTORY");
            return null;
        }
        File file3 = new File(file2, "refresh");
        Path path = file3.toPath();
        LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
        if (Files.notExists(path, linkOption)) {
            Files.createDirectory(file3.toPath(), PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rwx------")));
            Os.chown(file3.getPath(), Os.stat(file.getPath()).st_uid, -1);
        }
        StructStat structStatLstat2 = Os.lstat(file3.getPath());
        if (!OsConstants.S_ISDIR(structStatLstat2.st_mode) || (structStatLstat2.st_mode & 63) != 0 || structStatLstat2.st_uid != Os.stat(file.getPath()).st_uid) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_SPACE_BACKUP_DIRECTORY");
            return null;
        }
        if (Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file, "preservation-private/refresh/binding.json"), linkOption)) {
            JSONObject jSONObjectPut = new JSONObject().put("ownerBinding", jSONObjectBinding).put("sourceBoot", i).put("probeSession", UUID.randomUUID().toString());
            jSONObjectPut.getClass();
            save(file, "preservation-private/refresh/binding.json", jSONObjectPut);
        }
        JSONObject jSONObject3 = new JSONObject(read(file, "preservation-private/refresh/binding.json", 16384L));
        JSONObject jSONObject4 = jSONObject3.getJSONObject("ownerBinding");
        jSONObject4.getClass();
        jSONObjectBinding.getClass();
        requireBinding(jSONObject4, jSONObjectBinding);
        if (jSONObject3.getInt("sourceBoot") != i) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_SPACE_REFRESH_BINDING");
            return null;
        }
        String string = jSONObject3.getString("probeSession");
        if (Intrinsics.areEqual(string, file.getName()) || !ErrorCode$EnumUnboxingLocalUtility.m$1(string, "[a-f0-9]{8}(-[a-f0-9]{4}){3}-[a-f0-9]{12}", string)) {
            Util$$ExternalSyntheticLambda2.m$1("Check failed.");
            return null;
        }
        JSONObject jSONObjectPut2 = new JSONObject(jSONObjectBinding.toString()).put("session", string);
        JSONObject jSONObjectInspect = PrivateTreeBackup.inspect(BundleKt.rootsForUser(10));
        File file4 = new File(file3, "user10.zip");
        if (Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file, "preservation-private/refresh/backup.json"), linkOption)) {
            JSONObject jSONObjectCreate = PrivateTreeBackup.create(BundleKt.rootsForUser(10), file4.toPath(), jSONObjectBinding, jSONObjectInspect);
            Os.chown(file4.getPath(), structStatLstat2.st_uid, -1);
            JSONObject jSONObjectPut3 = new JSONObject(jSONObjectBinding.toString()).put("backup", jSONObjectCreate).put("snapshot", jSONObjectRefreshPreservation$collect);
            jSONObjectPut3.getClass();
            save(file, "preservation-private/refresh/backup.json", jSONObjectPut3);
        }
        JSONObject jSONObject5 = new JSONObject(read(file, "preservation-private/refresh/backup.json", 2097152L));
        requireBinding(jSONObject5, jSONObjectBinding);
        JSONObject jSONObject6 = jSONObject5.getJSONObject("backup");
        PrivateTreeBackup.verify(file4.toPath(), jSONObject6, jSONObjectBinding);
        if (Intrinsics.areEqual(jSONObject6.getString("treeSha256"), PrivateTreeBackup.fingerprint(jSONObjectInspect))) {
            Set set4 = KeepUserPolicy.STOPPED_SECONDARY_TYPES;
            JSONObject jSONObject7 = jSONObject5.getJSONObject("snapshot");
            jSONObject7.getClass();
            if (KeepUserPolicy.stable(jSONObject7).equals(KeepUserPolicy.stable(jSONObjectRefreshPreservation$collect))) {
                jSONObjectPut2.getClass();
                prepareProofs$default(this, file, jSONObjectRefreshPreservation$collect, jSONObjectPut2, "preservation-private/refresh/users", false, null, 48, null);
                JSONObject jSONObjectRefreshPreservation$collect2 = refreshPreservation$collect(romProfile);
                if (KeepUserPolicy.stable(jSONObjectRefreshPreservation$collect).equals(KeepUserPolicy.stable(jSONObjectRefreshPreservation$collect2)) && Intrinsics.areEqual(jSONObject6.getString("treeSha256"), PrivateTreeBackup.fingerprint(PrivateTreeBackup.inspect(BundleKt.rootsForUser(10)))) && Integer.parseInt(StringsKt.trim(command$app("/system/bin/settings", "get", "global", "boot_count")).toString()) == i) {
                    DeviceInfo deviceInfo = DeviceKt.readDeviceInfo(null);
                    if (ArraysKt.toSet(new String[]{"a", "b"}).contains("a") && StringsKt__StringsJVMKt.equals(deviceInfo.slot, "a") && deviceInfo.bootCompleted && DeviceKt.bootStateAllowed(deviceInfo, romProfile) && romProfile.matches(deviceInfo.fingerprint, deviceInfo.kernel, deviceInfo.version, deviceInfo.projectId)) {
                        HistoricalSessionPolicy historicalSessionPolicy2 = HistoricalSessionPolicy.INSTANCE;
                        HistoricalSessionPolicy.requireFreshSourceRefreshReady(file, romProfile, i);
                        JSONArray jSONArray4 = new JSONArray();
                        ArrayList arrayListRequiredUsers = KeepUserPolicy.requiredUsers(jSONObjectRefreshPreservation$collect2);
                        int size = arrayListRequiredUsers.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj = arrayListRequiredUsers.get(i4);
                            i4++;
                            jSONArray4.put(new JSONObject().put("id", ((Number) obj).intValue()).put("state", "VERIFIED"));
                        }
                        JSONObject jSONObjectPut4 = new JSONObject(jSONObjectBinding.toString()).put("state", "PREPARATION_ONLY").put("sourceBoot", i).put("probeSession", string).put("basis", "FRESH_SOURCE_BASELINE").put("originalProbeContinuity", false).put("originalArchiveSha256", "799707e92be7e14edd1fbab935a85d0868efb0fbb12d81d4074f0f8fc3304fe6").put("backupVerified", true).put("archiveSha256", jSONObject6.getString("sha256")).put("archiveBytes", jSONObject6.getLong("bytes")).put("deTreeSha256", jSONObject6.getString("treeSha256")).put("protectedUsers", jSONArray4).put("dataRetentionAccepted", false).put("romWriteAllowed", false);
                        jSONObjectPut4.getClass();
                        save(file, "preservation.refresh.prepared.json", jSONObjectPut4);
                        return jSONObjectPut4;
                    }
                }
                Util$$ExternalSyntheticLambda2.m$1("CMT_SPACE_REFRESH_SOURCE_CHANGED");
                return null;
            }
        }
        Util$$ExternalSyntheticLambda2.m$1("CMT_SPACE_REFRESH_SOURCE_CHANGED");
        return null;
    }

    private static final JSONObject refreshPreservation$collect(RomProfile romProfile) throws JSONException {
        String str = romProfile.packageRetentionPolicy;
        str.getClass();
        JSONObject jSONObjectCollect$default = SimUpgrade.collect$default(2, str);
        INSTANCE.state(jSONObjectCollect$default, 10).put("preservationEvidence", DpKt.describe(10));
        JSONObject jSONObject = romProfile.cloneUserPolicy;
        if (jSONObject == null) {
            Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
            return null;
        }
        BundleKt.classify(jSONObjectCollect$default, jSONObject, true, 2);
        Set set = KeepUserPolicy.STOPPED_SECONDARY_TYPES;
        if (KeepUserPolicy.requiredUsers(jSONObjectCollect$default).equals(UnsignedKt.listOf((Object[]) new Integer[]{0, 999}))) {
            return jSONObjectCollect$default;
        }
        Util$$ExternalSyntheticLambda2.m$1("CMT_SPACE_REFRESH_USERS");
        return null;
    }

    private final void reply(Object obj, FileDescriptor fileDescriptor) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(fileDescriptor);
        byte[] bytes = (obj + "\n").getBytes(Charsets.UTF_8);
        bytes.getClass();
        fileOutputStream.write(bytes);
    }

    public static /* synthetic */ void reply$default(KeepUsersMain keepUsersMain, Object obj, FileDescriptor fileDescriptor, int i, Object obj2) throws IOException {
        if ((i & 2) != 0) {
            fileDescriptor = FileDescriptor.out;
            fileDescriptor.getClass();
        }
        keepUsersMain.reply(obj, fileDescriptor);
    }

    private final void requireBinding(JSONObject jSONObject, JSONObject jSONObject2) {
        for (String str : UnsignedKt.listOf((Object[]) new String[]{"session", "profileSha256", "contractSha256", "planSha256", "probeApkSha256"})) {
            if (!Intrinsics.areEqual(jSONObject.getString(str), jSONObject2.getString(str))) {
                Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_SESSION_CHANGED");
                return;
            }
        }
    }

    private final void save(File file, String str, JSONObject jSONObject) throws ErrnoException {
        File file2 = new File(file, str);
        if (Files.isSymbolicLink(file2.toPath())) {
            Util$$ExternalSyntheticLambda2.m$1("Check failed.");
            return;
        }
        SimUpgrade simUpgrade = JobStore.Companion;
        String string = jSONObject.toString();
        string.getClass();
        SimUpgrade.atomic(file2, string);
        Os.chown(file2.getPath(), Os.stat(file.getPath()).st_uid, -1);
        Os.chmod(file2.getPath(), 384);
    }

    private final JSONObject snapshot(File file, RomProfile romProfile, boolean z) throws IllegalAccessException, JSONException, NoSuchMethodException, ClassNotFoundException, IOException, ErrnoException, InvocationTargetException {
        String str;
        String str2;
        Object obj;
        String str3;
        String str4;
        String str5;
        String str6;
        JSONObject jSONObject;
        JSONArray jSONArray;
        int i;
        String str7;
        String str8;
        String str9;
        Object obj2;
        int i2;
        String str10;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        Object objCreateFailure;
        JSONObject jSONObject2 = romProfile.dormantSecondaryTrial;
        String str11 = romProfile.systemSpacePolicy;
        if (jSONObject2 != null && !Intrinsics.areEqual(file.getName(), jSONObject2.getString("session"))) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_DORMANT_WRONG_SESSION");
            return null;
        }
        HistoricalSessionPolicy historicalSessionPolicy = HistoricalSessionPolicy.INSTANCE;
        String name = file.getName();
        name.getClass();
        String str12 = romProfile.hash;
        str12.getClass();
        boolean zGlo = DormantSecondaryAdmission.glo(name, str12);
        String str13 = romProfile.packageRetentionPolicy;
        str13.getClass();
        JSONObject jSONObjectCollect = SimUpgrade.collect(str13, (str11 == null || zGlo) ? false : true);
        String str14 = "sha256";
        String str15 = "preservationEvidence";
        if (zGlo) {
            if (!Intrinsics.areEqual(str11, "oplus_system_space_same_build_v1")) {
                Util$$ExternalSyntheticLambda2.m$1("Check failed.");
                return null;
            }
            JSONObject jSONObjectState = state(jSONObjectCollect, 10);
            jSONObjectState.getClass();
            DormantSecondaryAdmission.requireArchive(file);
            jSONObjectState.put("preservationEvidence", DpKt.describe(10));
            BundleKt.requireDormant(jSONObjectState, true);
            jSONObjectState.put("dormantEvidence", new JSONObject().put("deBaseline", new JSONObject().put("sha256", DormantSecondaryAdmission.checkedTree(file, "1ddb9b775e6ebf0aa37d9c883f10f67459c14821d0bfac31acb1a558c3da14b7"))));
            jSONObjectState.put("systemSpace", SimUpgrade.collect(10));
        }
        JSONObject jSONObject3 = romProfile.dormantSecondaryTrial;
        String str16 = "user";
        String str17 = "id";
        if (jSONObject3 != null) {
            KeepUsersMain keepUsersMain = INSTANCE;
            str3 = "systemSpace";
            JSONObject jSONObjectState2 = keepUsersMain.state(jSONObjectCollect, 10);
            jSONObjectState2.getClass();
            if (DormantSecondaryAdmission.applies(jSONObject3)) {
                str2 = "CMT_SPACE_ADMISSION_DE_CHANGED";
                if (DpKt.applies(jSONObject3)) {
                    DpKt.requireArchive(file, jSONObject3);
                    jSONObjectState2.put("preservationEvidence", DpKt.describe(10));
                    BundleKt.requireDormantState(jSONObjectState2, 10);
                    if (jSONObjectState2.getInt("unknownDataDirectories") != 2) {
                        Util$$ExternalSyntheticLambda2.m$1("CMT_SPACE_PRESERVATION_PACKAGES_CHANGED");
                        return null;
                    }
                    String str18 = Build.FINGERPRINT;
                    int i3 = Integer.parseInt(StringsKt.trim(keepUsersMain.command$app("/system/bin/settings", "get", "global", "boot_count")).toString());
                    Object objInvoke = Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, "ro.boot.slot_suffix");
                    if ((!Intrinsics.areEqual(str18, "OPPO/PKB110/OP5A3DL1:16/BP2A.250605.015/V.4a3be04-252ed6e-253767f:user/release-keys") || i3 != 69 || !Intrinsics.areEqual(objInvoke, "_a")) && (!Intrinsics.areEqual(str18, "OPPO/CPH2651IN/OP5AA5L1:17/CP2A.260605.016/V.R4T3.a868a5_1c1fdb1_1bf956a:user/release-keys") || i3 <= 69 || !Intrinsics.areEqual(objInvoke, "_b"))) {
                        Util$$ExternalSyntheticLambda2.m$1("CMT_SPACE_FRESH_BOOT");
                        return null;
                    }
                    if (!PrivateTreeBackup.fingerprint(PrivateTreeBackup.inspect(BundleKt.rootsForUser(10))).equals("6ebe847ee1e9b45b7224fe66aac7db9b5e4459042a9d8238e931392aab28919d")) {
                        Util$$ExternalSyntheticLambda2.m$1(str2);
                        return null;
                    }
                    if (!PrivateTreeBackup.fingerprint(PrivateTreeBackup.inspect(BundleKt.rootsForUser(10))).equals("6ebe847ee1e9b45b7224fe66aac7db9b5e4459042a9d8238e931392aab28919d")) {
                        Util$$ExternalSyntheticLambda2.m$1(str2);
                        return null;
                    }
                    jSONObjectState2.put("dormantEvidence", new JSONObject().put("observation", jSONObjectState2.getJSONObject("preservationEvidence")).put("deBaseline", new JSONObject().put("sha256", "6ebe847ee1e9b45b7224fe66aac7db9b5e4459042a9d8238e931392aab28919d")));
                } else {
                    DormantSecondaryAdmission.requireArchive(file, jSONObject3);
                    jSONObjectState2.put("preservationEvidence", DpKt.describe(10));
                    if (DormantSecondaryAdmission.x8(jSONObject3)) {
                        BundleKt.requireDormantState(jSONObjectState2, 10);
                        if (jSONObjectState2.getInt("unknownDataDirectories") != (DormantSecondaryAdmission.x8Cn16(jSONObject3) ? 2 : 1)) {
                            Util$$ExternalSyntheticLambda2.m$1("CMT_SPACE_PRESERVATION_PACKAGES_CHANGED");
                            return null;
                        }
                    } else {
                        BundleKt.requireDormant(jSONObjectState2, false);
                    }
                    String string = jSONObject3.getString("deTreeSha256");
                    string.getClass();
                    jSONObjectState2.put("dormantEvidence", new JSONObject().put("observation", jSONObjectState2.getJSONObject("preservationEvidence")).put("deBaseline", new JSONObject().put("sha256", DormantSecondaryAdmission.checkedTree(file, string))));
                }
                str4 = "deBaseline";
                str5 = "dormantEvidence";
                str6 = "flags";
                obj = "android.os.usertype.full.SECONDARY";
                str = "initialized";
            } else {
                str2 = "CMT_SPACE_ADMISSION_DE_CHANGED";
                JSONObject jSONObjectState3 = keepUsersMain.state(jSONObjectCollect, 10);
                if (Process.myUid() != 0) {
                    throw new SecurityException("Existing root required");
                }
                Object objService = DpKt.service("user", "android.os.IUserManager");
                Class<?> cls = Class.forName("android.os.IUserManager");
                Class cls2 = Integer.TYPE;
                Object objInvoke2 = cls.getMethod("getUserInfo", cls2).invoke(objService, 10);
                if (objInvoke2 == null || objInvoke2.getClass().getField("id").getInt(objInvoke2) != 10 || objInvoke2.getClass().getField("serialNumber").getInt(objInvoke2) != 1000 || !"android.os.usertype.full.SECONDARY".equals(objInvoke2.getClass().getField("userType").get(objInvoke2))) {
                    Util$$ExternalSyntheticLambda2.m$1("CMT_DORMANT_IDENTITY_CHANGED");
                    return null;
                }
                str6 = "flags";
                JSONObject jSONObjectPut = new JSONObject().put(str6, objInvoke2.getClass().getField(str6).getInt(objInvoke2));
                str = "initialized";
                jSONObjectPut.put(str, objInvoke2.getClass().getMethod("isInitialized", null).invoke(objInvoke2, null));
                jSONObjectPut.put("running", cls.getMethod("isUserRunning", cls2).invoke(objService, 10));
                jSONObjectPut.put("unlocked", cls.getMethod("isUserUnlocked", cls2).invoke(objService, 10));
                Class<?> cls3 = Class.forName("com.oplus.multiuser.OplusMultiUserManager");
                obj = "android.os.usertype.full.SECONDARY";
                Object objInvoke3 = cls3.getMethod("getInstance", null).invoke(null, null);
                jSONObjectPut.put("oemSystemCloneUserId", cls3.getMethod("getMultiSystemUserId", null).invoke(objInvoke3, null));
                jSONObjectPut.put("oemIsSystemClone10", cls3.getMethod("isMultiSystemUserId", cls2).invoke(objInvoke3, 10));
                jSONObjectPut.put("credentialAbsent", Class.forName("com.android.internal.widget.ILockSettings").getMethod("getCredentialType", cls2).invoke(DpKt.service("lock_settings", "com.android.internal.widget.ILockSettings"), 10).equals(Class.forName("com.android.internal.widget.LockPatternUtils").getField("CREDENTIAL_TYPE_NONE").get(null)));
                JSONObject jSONObject4 = new JSONObject();
                String[] strArr = {"/data/user/10", "/data/system_ce/10", "/data/misc_ce/10", "/data/vendor_ce/10", "/data/media/10"};
                for (int i4 = 0; i4 < 5; i4++) {
                    String str19 = strArr[i4];
                    jSONObject4.put(str19, DpKt.cePath(str19));
                }
                jSONObjectPut.put("cePaths", jSONObject4);
                if (!Boolean.FALSE.equals(jSONObjectPut.get("running"))) {
                    Util$$ExternalSyntheticLambda2.m$1("CMT_DORMANT_RUNNING");
                    return null;
                }
                if (jSONObjectPut.getBoolean(str) || jSONObjectPut.getBoolean("unlocked") || !jSONObjectPut.getBoolean("credentialAbsent") || jSONObjectPut.getInt(str6) != 536871936 || jSONObjectPut.getInt("oemSystemCloneUserId") != 10 || !jSONObjectPut.getBoolean("oemIsSystemClone10")) {
                    Util$$ExternalSyntheticLambda2.m$1("CMT_DORMANT_STATE_CHANGED");
                    return null;
                }
                String[] strArr2 = {"/data/user/10", "/data/system_ce/10", "/data/misc_ce/10", "/data/vendor_ce/10", "/data/media/10"};
                for (int i5 = 0; i5 < 5; i5++) {
                    if (!jSONObject4.getJSONObject(strArr2[i5]).getString("state").equals("ABSENT")) {
                        Util$$ExternalSyntheticLambda2.m$1("CMT_DORMANT_CE_CHANGED");
                        return null;
                    }
                }
                str4 = "deBaseline";
                jSONObjectPut.put(str4, DpKt.deDigest());
                if (!Boolean.FALSE.equals(cls.getMethod("isUserRunning", cls2).invoke(objService, 10))) {
                    Util$$ExternalSyntheticLambda2.m$1("CMT_DORMANT_RUNNING");
                    return null;
                }
                str5 = "dormantEvidence";
                jSONObjectState3.put(str5, jSONObjectPut);
            }
        } else {
            str = "initialized";
            str2 = "CMT_SPACE_ADMISSION_DE_CHANGED";
            obj = "android.os.usertype.full.SECONDARY";
            str3 = "systemSpace";
            str4 = "deBaseline";
            str5 = "dormantEvidence";
            str6 = "flags";
        }
        OemDormantSecondary oemDormantSecondary = OemDormantSecondary.INSTANCE;
        if (!OemDormantSecondary.applies(romProfile) && !OemDormantSecondary.applies(romProfile)) {
            return jSONObjectCollect;
        }
        JSONObject jSONObject5 = jSONObjectCollect;
        JSONArray jSONArray2 = jSONObject5.getJSONArray("users");
        int length = jSONArray2.length();
        int i6 = 0;
        while (i6 < length) {
            JSONObject jSONObject6 = jSONArray2.getJSONObject(i6);
            String str20 = str17;
            int i7 = jSONObject6.getInt(str20);
            if (DpKt.isCandidateId(i7)) {
                obj2 = obj;
                if (Intrinsics.areEqual(jSONObject6.optString("type"), obj2)) {
                    OemDormantSecondary oemDormantSecondary2 = OemDormantSecondary.INSTANCE;
                    if (OemDormantSecondary.applies(romProfile)) {
                        JSONObject jSONObjectBinding = binding(file, romProfile);
                        jSONObjectBinding.getClass();
                        ArrayList arrayListRootsForUser = BundleKt.rootsForUser(jSONObject6.getInt(str20));
                        jSONObject = jSONObject5;
                        jSONArray = jSONArray2;
                        i = length;
                        Path path = Paths.get(ObjectListKt$$ExternalSyntheticOutline0.m("/data/system/users/", jSONObject6.getInt(str20), "/settings_secure.xml"), new String[0]);
                        path.getClass();
                        int i8 = jSONObject6.getInt(str20);
                        if (Intrinsics.areEqual(jSONObject6.optString("type"), "android.os.usertype.full.GUEST")) {
                            str9 = str15;
                            i2 = i6;
                        } else {
                            JSONObject jSONObjectDescribe = DpKt.describe(jSONObject6.getInt(str20));
                            str9 = str15;
                            jSONObject6.put(str9, jSONObjectDescribe);
                            i2 = i6;
                            JSONObject jSONObjectOptJSONObject3 = jSONObjectDescribe.optJSONObject("identity");
                            if (jSONObjectOptJSONObject3 == null || !jSONObjectOptJSONObject3.optBoolean(str)) {
                                if (!DpKt.isCredentialedUninitializedOemObservation(jSONObject6) && (jSONObjectOptJSONObject2 = jSONObjectDescribe.optJSONObject("oem")) != null) {
                                    str16 = str16;
                                    if (jSONObjectOptJSONObject2.optInt(str16, -1) == i8 && jSONObjectOptJSONObject2.optBoolean("confirmed")) {
                                        JSONObject jSONObjectInspect = PrivateTreeBackup.inspect(arrayListRootsForUser);
                                        String strFingerprint = PrivateTreeBackup.fingerprint(jSONObjectInspect);
                                        obj2 = obj2;
                                        str20 = str20;
                                        str = str;
                                        if (!Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file, "preservation.backup.json"), LinkOption.NOFOLLOW_LINKS)) {
                                            str14 = str14;
                                            JSONObject record$default = OemDormantSecondary.readRecord$default(oemDormantSecondary2, file);
                                            OemDormantSecondary.requireBinding(record$default, jSONObjectBinding);
                                            JSONObject jSONObject7 = record$default.getJSONObject("backup");
                                            String strOptString = jSONObject7.optString("file");
                                            str10 = str6;
                                            Regex regex = OemDormantSecondary.ARCHIVE_NAME_RE;
                                            strOptString.getClass();
                                            String strM = regex.matches(strOptString) ? strOptString : null;
                                            if (strM == null) {
                                                strM = i8 == 10 ? "user10.zip" : ObjectListKt$$ExternalSyntheticOutline0.m(str16, i8, ".zip");
                                            }
                                            Path path2 = new File(file, "preservation-private/".concat(strM)).toPath();
                                            JSONObject jSONObjectVerify = PrivateTreeBackup.verify(path2, jSONObject7, jSONObjectBinding);
                                            String string2 = jSONObject7.getString("treeSha256");
                                            if (z) {
                                                jSONObject6.put(str5, new JSONObject().put(str4, new JSONObject().put(str14, strFingerprint)));
                                            } else if (strFingerprint.equals(string2)) {
                                                str2 = str2;
                                                jSONObject6.put(str5, new JSONObject().put(str4, new JSONObject().put(str14, strFingerprint)));
                                            } else {
                                                try {
                                                    objCreateFailure = Boolean.valueOf(PrivateTreeBackup.matchesSecureSettingsIds(path2, jSONObjectVerify, jSONObjectInspect, path));
                                                } catch (Throwable th) {
                                                    objCreateFailure = ResultKt.createFailure(th);
                                                }
                                                Object obj3 = Boolean.FALSE;
                                                if (objCreateFailure instanceof Result.Failure) {
                                                    objCreateFailure = obj3;
                                                }
                                                if (!((Boolean) objCreateFailure).booleanValue()) {
                                                    JSONObject jSONObjectPut2 = PrivateTreeBackup.difference(jSONObjectVerify, jSONObjectInspect).put("check", str2);
                                                    jSONObjectPut2.getClass();
                                                    OemDormantSecondary.saveRecord(file, "preservation.de-diagnostic.json", jSONObjectPut2);
                                                    ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$2(jSONObjectPut2, "CMT_SPACE_ADMISSION_DE_CHANGED ");
                                                    return null;
                                                }
                                                if (!PrivateTreeBackup.fingerprint(PrivateTreeBackup.inspect(arrayListRootsForUser)).equals(strFingerprint)) {
                                                    Util$$ExternalSyntheticLambda2.m$1(str2);
                                                    return null;
                                                }
                                                jSONObject6.put(str5, new JSONObject().put(str4, new JSONObject().put(str14, string2)));
                                            }
                                        } else {
                                            if (z) {
                                                Util$$ExternalSyntheticLambda2.m$1("CMT_SPACE_ADMISSION_RECORD");
                                                return null;
                                            }
                                            str14 = str14;
                                            jSONObject6.put(str5, new JSONObject().put(str4, new JSONObject().put(str14, strFingerprint)));
                                            str10 = str6;
                                        }
                                        str2 = str2;
                                    } else {
                                        str = str;
                                        str20 = str20;
                                        str2 = str2;
                                        str10 = str6;
                                    }
                                }
                            }
                        }
                        str10 = str6;
                    } else {
                        str = str;
                        jSONObject = jSONObject5;
                        jSONArray = jSONArray2;
                        i = length;
                        str20 = str20;
                        str2 = str2;
                        str16 = str16;
                        str9 = str15;
                        i2 = i6;
                        obj2 = obj2;
                        str14 = str14;
                        str10 = str6;
                        jSONObject6.put(str9, DpKt.describe(i7));
                    }
                    OemDormantSecondary oemDormantSecondary3 = OemDormantSecondary.INSTANCE;
                    if (OemDormantSecondary.applies(romProfile) && DpKt.isPreservableOemObservation(jSONObject6) && (jSONObjectOptJSONObject = jSONObject6.optJSONObject(str9)) != null && DpKt.isPreservableOemObservation(jSONObject6)) {
                        JSONObject jSONObject8 = jSONObjectOptJSONObject.getJSONObject("identity");
                        str6 = str10;
                        jSONObject6.put(str6, jSONObject8.getInt(str6));
                        str = str;
                        jSONObject6.put(str, jSONObject8.getBoolean(str));
                        str7 = str20;
                        str8 = str3;
                        jSONObject6.put(str8, SimUpgrade.collect(jSONObject6.getInt(str7)));
                    } else {
                        str8 = str3;
                        str6 = str10;
                        str7 = str20;
                        str = str;
                    }
                } else {
                    jSONObject = jSONObject5;
                    jSONArray = jSONArray2;
                    i = length;
                    str7 = str20;
                    str8 = str3;
                    str2 = str2;
                    str16 = str16;
                    str9 = str15;
                    i2 = i6;
                    obj2 = obj2;
                    str14 = str14;
                }
            } else {
                jSONObject = jSONObject5;
                jSONArray = jSONArray2;
                i = length;
                str7 = str20;
                str8 = str3;
                str14 = str14;
                str2 = str2;
                str16 = str16;
                str9 = str15;
                obj2 = obj;
                i2 = i6;
            }
            i6 = i2 + 1;
            str2 = str2;
            str17 = str7;
            str3 = str8;
            str15 = str9;
            str14 = str14;
            jSONArray2 = jSONArray;
            length = i;
            obj = obj2;
            jSONObject5 = jSONObject;
            str16 = str16;
        }
        return jSONObject5;
    }

    public static /* synthetic */ JSONObject snapshot$default(KeepUsersMain keepUsersMain, File file, RomProfile romProfile, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return keepUsersMain.snapshot(file, romProfile, z);
    }

    private final JSONObject state(JSONObject jSONObject, int i) throws JSONException {
        JSONArray jSONArray = jSONObject.getJSONArray("users");
        boolean z = false;
        IntRange intRangeUntil = UnsignedKt.until(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil));
        Iterator it = intRangeUntil.iterator();
        while (true) {
            IntProgressionIterator intProgressionIterator = (IntProgressionIterator) it;
            if (!intProgressionIterator.hasNext) {
                break;
            }
            ErrorCode$EnumUnboxingLocalUtility.m(intProgressionIterator, jSONArray, arrayList);
        }
        int size = arrayList.size();
        Object obj = null;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            if (((JSONObject) obj2).getInt("id") == i) {
                if (z) {
                    Util$$ExternalSyntheticLambda2.m("Collection contains more than one matching element.");
                    return null;
                }
                z = true;
                obj = obj2;
            }
        }
        if (z) {
            return (JSONObject) obj;
        }
        ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m("Collection contains no element matching the predicate.");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00c8  */
    private final JSONObject systemSpaceEvidence(JSONObject jSONObject, boolean z) throws JSONException {
        Object objCreateFailure;
        String str;
        String message;
        Object objCreateFailure2;
        Integer numSecondaryCandidateId = DpKt.secondaryCandidateId(jSONObject);
        if (numSecondaryCandidateId == null) {
            JSONObject jSONObjectPut = new JSONObject().put("secondaryUser", "absent");
            jSONObjectPut.getClass();
            return jSONObjectPut;
        }
        int iIntValue = numSecondaryCandidateId.intValue();
        JSONArray jSONArray = jSONObject.getJSONArray("users");
        boolean z2 = false;
        IntRange intRangeUntil = UnsignedKt.until(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil));
        Iterator it = intRangeUntil.iterator();
        while (true) {
            IntProgressionIterator intProgressionIterator = (IntProgressionIterator) it;
            if (!intProgressionIterator.hasNext) {
                break;
            }
            ErrorCode$EnumUnboxingLocalUtility.m(intProgressionIterator, jSONArray, arrayList);
        }
        int size = arrayList.size();
        Object obj = null;
        boolean z3 = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                if (!z3) {
                    break;
                }
                break;
            }
            Object obj2 = arrayList.get(i);
            i++;
            if (((JSONObject) obj2).getInt("id") == iIntValue) {
                if (!z3) {
                    z3 = true;
                    obj = obj2;
                }
            }
            obj = null;
            break;
        }
        JSONObject jSONObject2 = (JSONObject) obj;
        if (jSONObject2 == null) {
            JSONObject jSONObjectPut2 = new JSONObject().put("secondaryUser", "absent");
            jSONObjectPut2.getClass();
            return jSONObjectPut2;
        }
        try {
            objCreateFailure = SimUpgrade.collect(iIntValue);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        JSONObject jSONObject3 = (JSONObject) (objCreateFailure instanceof Result.Failure ? null : objCreateFailure);
        JSONObject jSONObjectPut3 = new JSONObject().put("secondaryUser", "present").put("secondaryUserId", iIntValue).put("type", jSONObject2.getString("type")).put("oemIdentity", jSONObject3 != null ? "confirmed" : "unverified");
        if (jSONObject3 != null) {
            str = "PASSED";
        } else {
            Throwable thM691exceptionOrNullimpl = Result.m691exceptionOrNullimpl(objCreateFailure);
            if (thM691exceptionOrNullimpl == null || (message = thM691exceptionOrNullimpl.getMessage()) == null) {
                str = "UNOBSERVED";
            } else {
                String str2 = ErrorCode$EnumUnboxingLocalUtility.m726m("CMT_USERS_SYSTEM_SPACE_[A-Z_]+", message) ? message : null;
                if (str2 == null) {
                    str = "UNOBSERVED";
                } else {
                    str = str2;
                }
            }
        }
        JSONObject jSONObjectPut4 = jSONObjectPut3.put("oemStorageCheck", str).put("running", jSONObject2.getBoolean("running")).put("unlocked", jSONObject2.getBoolean("unlocked")).put("metadataMatches", jSONObject2.getBoolean("metadataMatches"));
        if (jSONObject3 != null) {
            jSONObjectPut4.put("storageSha256", jSONObject3.getString("storageSha256"));
        }
        if (!z) {
            jSONObjectPut4.getClass();
            return jSONObjectPut4;
        }
        jSONObjectPut4.put("parent", jSONObject2.getInt("parent")).put("unknownDataDirectories", jSONObject2.getInt("unknownDataDirectories")).put("privatePackages", jSONObject2.getInt("privatePackages")).put("retainedPackages", jSONObject2.getInt("retainedPackages")).put("dataDirectoriesSha256", jSONObject2.getString("dataDirectoriesSha256")).put("privatePackagesSha256", jSONObject2.getString("privatePackagesSha256"));
        try {
            objCreateFailure2 = DpKt.diagnose(iIntValue);
        } catch (Throwable th2) {
            objCreateFailure2 = ResultKt.createFailure(th2);
        }
        if (Result.m691exceptionOrNullimpl(objCreateFailure2) != null) {
            JSONObject jSONObjectPut5 = jSONObjectPut4.put("userObservation", "UNOBSERVED");
            jSONObjectPut5.getClass();
            return jSONObjectPut5;
        }
        JSONObject jSONObject4 = (JSONObject) objCreateFailure2;
        JSONObject jSONObject5 = jSONObject4.getJSONObject("identity");
        if (jSONObject5.optBoolean("present") && jSONObject5.optInt("id", -1) == iIntValue && jSONObject5.optLong("userSerialNumber", -1L) == jSONObject2.getLong("serial") && Intrinsics.areEqual(jSONObject5.optString("type"), jSONObject2.getString("type")) && jSONObject5.optInt("parent", 0) == jSONObject2.getInt("parent")) {
            z2 = true;
        }
        jSONObject4.put("matchesInventory", z2);
        JSONObject jSONObjectPut6 = jSONObjectPut4.put("userObservation", jSONObject4);
        jSONObjectPut6.getClass();
        return jSONObjectPut6;
    }

    private final void verify(File file, RomProfile romProfile, JSONObject jSONObject) throws JSONException, IllegalAccessException, NoSuchMethodException, IOException, ErrnoException, InvocationTargetException {
        JSONObject jSONObject2;
        int i;
        String str;
        JSONObject jSONObject3;
        KeepUsersMain keepUsersMain = this;
        File file2 = file;
        RomProfile romProfile2 = romProfile;
        JSONObject jSONObjectBinding = binding(file, romProfile);
        String str2 = "users.prepared.json";
        JSONObject jSONObject4 = new JSONObject(keepUsersMain.read(file2, "users.prepared.json", 2097152L));
        jSONObjectBinding.getClass();
        boolean zRequireBindingAllowingPriorObserver$app = keepUsersMain.requireBindingAllowingPriorObserver$app(file2, jSONObject4, jSONObjectBinding);
        OemDormantSecondary oemDormantSecondary = OemDormantSecondary.INSTANCE;
        boolean zApplies = OemDormantSecondary.applies(romProfile2);
        JSONObject jSONObject5 = romProfile2.dormantSecondaryTrial;
        boolean zApplies2 = OemDormantSecondary.applies(romProfile2);
        boolean zApplies3 = OemDormantSecondary.applies(romProfile2);
        JSONObject jSONObject6 = jSONObject4.getJSONObject("snapshot");
        Set set = KeepUserPolicy.STOPPED_SECONDARY_TYPES;
        jSONObject6.getClass();
        JSONObject jSONObject7 = romProfile2.cloneUserPolicy;
        if (jSONObject7 == null) {
            Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
            return;
        }
        KeepUserPolicy.classify(jSONObject6, jSONObject7, zApplies, zApplies2, zApplies3);
        if (zApplies && (OemDormantSecondary.hasDormantUser(jSONObject6) || OemDormantSecondary.hasDormantUser(jSONObject))) {
            oemDormantSecondary.requireBackupVerified(file2, jSONObjectBinding);
        }
        Integer numPreservedUserId = DpKt.preservedUserId(jSONObject6);
        if (numPreservedUserId == null) {
            numPreservedUserId = DpKt.preservedUserId(jSONObject);
        }
        if (zApplies2 && numPreservedUserId != null) {
            JSONObject jSONObjectState = keepUsersMain.state(jSONObject, numPreservedUserId.intValue());
            jSONObjectState.getClass();
            DpKt.requireInitialized(jSONObjectState);
        }
        String str3 = "inventorySha256";
        String string = jSONObject4.getString("inventorySha256");
        byte[] bytes = KeepUserPolicy.stable(jSONObject6).getBytes(Charsets.UTF_8);
        bytes.getClass();
        if (!Intrinsics.areEqual(string, RomProfileKt.sha256(bytes))) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_RECEIPT_CHANGED");
            return;
        }
        boolean zEquals = KeepUserPolicy.stable(jSONObject6).equals(KeepUserPolicy.stable(jSONObject));
        if (zEquals) {
            jSONObject2 = jSONObject;
        } else {
            boolean zAllowPreWritePackageDrift$app = keepUsersMain.allowPreWritePackageDrift$app(file2, romProfile2, zApplies, jSONObject6, jSONObject);
            jSONObject2 = jSONObject;
            if (!zAllowPreWritePackageDrift$app) {
                Util$$ExternalSyntheticLambda2.m((Object) ObjectListKt$$ExternalSyntheticOutline0.m("CMT_USERS_CHANGED_BEFORE_WRITE (", KeepUserPolicy.diffSummary(jSONObject6, jSONObject2), ")"));
                return;
            }
        }
        ArrayList arrayListRequiredUsers = KeepUserPolicy.requiredUsers(jSONObject2);
        int size = arrayListRequiredUsers.size();
        int i2 = 0;
        while (i2 < size) {
            int i3 = i2 + 1;
            int iIntValue = ((Number) arrayListRequiredUsers.get(i2)).intValue();
            if (!keepUsersMain.state(jSONObject2, iIntValue).getBoolean("unlocked")) {
                Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_UNLOCK_REQUIRED");
                return;
            }
            HistoricalSessionPolicy historicalSessionPolicy = HistoricalSessionPolicy.INSTANCE;
            String name = file2.getName();
            name.getClass();
            boolean zIsArchivedSpaceTrial = HistoricalSessionPolicy.isArchivedSpaceTrial(romProfile2, name);
            if (zIsArchivedSpaceTrial) {
                String string2 = jSONObject4.getString("probeApkSha256");
                string2.getClass();
                jSONObject3 = HistoricalSessionPolicy.archivedProbeRequest(file2, iIntValue, string2, jSONObject5);
                i = iIntValue;
                str = "probeApkSha256";
                keepUsersMain = this;
            } else {
                i = iIntValue;
                str = "probeApkSha256";
                keepUsersMain = this;
                file2 = file;
                jSONObject3 = new JSONObject(read$default(keepUsersMain, file2, ObjectListKt$$ExternalSyntheticOutline0.m("users.", iIntValue, ".intent.json"), 0L, 4, null));
            }
            JSONObject jSONObjectPut = jSONObject3.put("nonce", keepUsersMain.nonce());
            if (zIsArchivedSpaceTrial) {
                jSONObjectPut.getClass();
                DormantSecondaryAdmission.requireOriginal(jSONObjectPut);
                if (!Intrinsics.areEqual(jSONObjectPut.getString("observerApkSha256"), jSONObject4.getString(str))) {
                    Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_PROBE_CODE_CHANGED");
                    return;
                }
            } else if (zRequireBindingAllowingPriorObserver$app) {
                if (!Intrinsics.areEqual(jSONObjectPut.getString(str), jSONObject4.getString(str))) {
                    Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_PROBE_CODE_CHANGED");
                    return;
                }
                jSONObjectPut.put("updatedObserverApkSha256", jSONObjectBinding.getString(str));
                if (995 <= i && i < 1000 && new File(file2, ObjectListKt$$ExternalSyntheticOutline0.m("users.", i, ".launcher.json")).exists()) {
                    keepUsersMain.hideOwnedLauncher(file2, i);
                }
            }
            if (jSONObjectPut.getInt("userId") != i) {
                Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_PROOF_UID");
                return;
            }
            JSONObject jSONObjectArchivedExpectedProof = zIsArchivedSpaceTrial ? HistoricalSessionPolicy.archivedExpectedProof(file2, i, jSONObject5) : new JSONObject(read$default(keepUsersMain, file2, ObjectListKt$$ExternalSyntheticOutline0.m("users.", i, ".proof.json"), 0L, 4, null));
            List list = KeepProfileProof.hashes;
            KeepProfileProof.verify(jSONObjectPut, keepUsersMain.probe("observe", jSONObjectPut), jSONObjectArchivedExpectedProof);
            romProfile2 = romProfile;
            jSONObject2 = jSONObject;
            i2 = i3;
            zEquals = zEquals;
            str2 = str2;
            arrayListRequiredUsers = arrayListRequiredUsers;
            size = size;
            zRequireBindingAllowingPriorObserver$app = zRequireBindingAllowingPriorObserver$app;
            str3 = str3;
        }
        JSONObject jSONObject8 = jSONObject2;
        String str4 = str2;
        String str5 = str3;
        if (zEquals) {
            return;
        }
        JSONObject jSONObjectPut2 = new JSONObject(jSONObject4.toString()).put("snapshot", jSONObject8);
        Set set2 = KeepUserPolicy.STOPPED_SECONDARY_TYPES;
        byte[] bytes2 = KeepUserPolicy.stable(jSONObject8).getBytes(Charsets.UTF_8);
        bytes2.getClass();
        JSONObject jSONObjectPut3 = jSONObjectPut2.put(str5, RomProfileKt.sha256(bytes2));
        jSONObjectPut3.getClass();
        keepUsersMain.save(file2, str4, jSONObjectPut3);
    }

    public final boolean allowPreWritePackageDrift$app(File file, RomProfile romProfile, boolean z, JSONObject jSONObject, JSONObject jSONObject2) {
        file.getClass();
        romProfile.getClass();
        jSONObject.getClass();
        jSONObject2.getClass();
        Regex regex = SessionLedger.HEX64;
        LedgerVerdict ledgerVerdictProject = SessionLedger.project(SessionLedger.scanDiskFacts(file), new LedgerQuery(romProfile, null, 0, null, "", null, false, null, null, 4078));
        if (ledgerVerdictProject.crossedWriteBoundary || ledgerVerdictProject.hasPreflightOk) {
            return false;
        }
        HistoricalSessionPolicy historicalSessionPolicy = HistoricalSessionPolicy.INSTANCE;
        String name = file.getName();
        name.getClass();
        if (HistoricalSessionPolicy.isArchivedSpaceTrial(romProfile, name)) {
            return false;
        }
        if (z) {
            OemDormantSecondary oemDormantSecondary = OemDormantSecondary.INSTANCE;
            if (OemDormantSecondary.hasDormantUser(jSONObject) || OemDormantSecondary.hasDormantUser(jSONObject2)) {
                return false;
            }
        }
        Set set = KeepUserPolicy.STOPPED_SECONDARY_TYPES;
        return KeepUserPolicy.structural(jSONObject).equals(KeepUserPolicy.structural(jSONObject2));
    }

    public final String command$app(String... strArr) {
        strArr.getClass();
        Process processStart = new ProcessBuilder((String[]) Arrays.copyOf(strArr, strArr.length)).redirectErrorStream(true).start();
        KeepUsersMain$$ExternalSyntheticLambda5 keepUsersMain$$ExternalSyntheticLambda5 = new KeepUsersMain$$ExternalSyntheticLambda5();
        keepUsersMain$$ExternalSyntheticLambda5.f$0 = processStart;
        VarHandle.storeStoreFence();
        CompletableFuture completableFutureSupplyAsync = CompletableFuture.supplyAsync(keepUsersMain$$ExternalSyntheticLambda5);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (!processStart.waitFor(30L, timeUnit)) {
            processStart.destroyForcibly();
            Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_COMMAND_UNKNOWN");
            return null;
        }
        String str = (String) completableFutureSupplyAsync.get(5L, timeUnit);
        String str2 = strArr.length == 0 ? null : strArr[0];
        String strSubstringAfterLast$default = str2 != null ? StringsKt.substringAfterLast$default(str2, '/') : null;
        if (strSubstringAfterLast$default == null) {
            strSubstringAfterLast$default = "";
        }
        if (str.length() <= 65536 && processStart.exitValue() == 0) {
            return str;
        }
        throw new IllegalStateException(("CMT_USERS_COMMAND_FAILED cmd=" + strSubstringAfterLast$default + " exit=" + processStart.exitValue() + " len=" + str.length()).toString());
    }

    public final ComponentName ownedLauncherComponent$app(String str) {
        str.getClass();
        return new ComponentName(str, LAUNCHER_CLASS);
    }

    public final String ownedLauncherTarget$app(String str) {
        str.getClass();
        return str.concat("/com.xuannguyen.cmtoppo.MainActivity");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0099  */
    public final boolean priorObserverApk$app(File file, String str, String str2) {
        Object objCreateFailure;
        boolean z;
        file.getClass();
        str.getClass();
        str2.getClass();
        if (str.equals(str2)) {
            return false;
        }
        Regex regex = HEX64;
        if (!regex.matches(str) || !regex.matches(str2)) {
            return false;
        }
        File file2 = new File(file, "users.apk.sha.before-".concat(str));
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        bytes.getClass();
        List<File> listListOf = UnsignedKt.listOf((Object[]) new File[]{file2, new File(file, "users.apk.sha.before-".concat(RomProfileKt.sha256(bytes)))});
        if (listListOf.isEmpty()) {
            return false;
        }
        for (File file3 : listListOf) {
            try {
                if (Files.isRegularFile(file3.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                    long length = file3.length();
                    if (64 > length || length >= 129 || !Intrinsics.areEqual(StringsKt.trim(FilesKt.readText(file3, Charsets.UTF_8)).toString(), str)) {
                        z = false;
                    } else {
                        z = true;
                    }
                } else {
                    z = false;
                }
                objCreateFailure = Boolean.valueOf(z);
            } catch (Throwable th) {
                objCreateFailure = ResultKt.createFailure(th);
            }
            Object obj = Boolean.FALSE;
            if (objCreateFailure instanceof Result.Failure) {
                objCreateFailure = obj;
            }
            if (((Boolean) objCreateFailure).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public final boolean requireBindingAllowingPriorObserver$app(File file, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        file.getClass();
        jSONObject.getClass();
        jSONObject2.getClass();
        for (String str : UnsignedKt.listOf((Object[]) new String[]{"session", "profileSha256", "contractSha256", "planSha256"})) {
            if (!Intrinsics.areEqual(jSONObject.getString(str), jSONObject2.getString(str))) {
                Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_SESSION_CHANGED");
                return false;
            }
        }
        String string = jSONObject.getString("probeApkSha256");
        String string2 = jSONObject2.getString("probeApkSha256");
        if (Intrinsics.areEqual(string, string2)) {
            return false;
        }
        string.getClass();
        string2.getClass();
        if (priorObserverApk$app(file, string, string2)) {
            return true;
        }
        Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_SESSION_CHANGED");
        return false;
    }
}
