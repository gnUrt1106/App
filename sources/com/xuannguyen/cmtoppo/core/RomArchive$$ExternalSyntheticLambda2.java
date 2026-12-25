package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.tracing.Trace;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.ReversedListReadOnly;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.conscrypt.FileClientSessionCache;
import org.conscrypt.ct.CTConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RomArchive$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ byte $r8$classId;

    public /* synthetic */ RomArchive$$ExternalSyntheticLambda2(byte b) {
        this.$r8$classId = b;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:46:0x0104  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws JSONException {
        Object objCreateFailure;
        Object objCreateFailure2;
        JSONObject jSONObject;
        String str;
        Boolean boolValueOf;
        boolean z = false;
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 1:
                IShellBridge iShellBridge = (IShellBridge) obj;
                iShellBridge.getClass();
                return iShellBridge.deviceBinding();
            case 2:
                IShellBridge iShellBridge2 = (IShellBridge) obj;
                iShellBridge2.getClass();
                return iShellBridge2.deviceBinding();
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                IShellBridge iShellBridge3 = (IShellBridge) obj;
                iShellBridge3.getClass();
                return iShellBridge3.deviceBinding();
            case 4:
                IShellBridge iShellBridge4 = (IShellBridge) obj;
                iShellBridge4.getClass();
                return iShellBridge4.deviceBinding();
            case 5:
                Throwable th = (Throwable) obj;
                th.getClass();
                return th.getCause();
            case 6:
                IShellBridge iShellBridge5 = (IShellBridge) obj;
                iShellBridge5.getClass();
                return iShellBridge5.deviceBinding();
            case 7:
                ((String) obj).getClass();
                return new Object();
            case 8:
                Throwable th2 = (Throwable) obj;
                th2.getClass();
                return th2.getCause();
            case 9:
                Throwable th3 = (Throwable) obj;
                th3.getClass();
                return th3.getCause();
            case 10:
                return ObjectListKt$$ExternalSyntheticOutline0.m("su_moved_", ((Integer) obj).intValue(), "=0");
            case 11:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                String str2 = (String) entry.getKey();
                String str3 = (String) entry.getValue();
                ShellBridge.Companion companion = ShellBridge.Companion;
                str3.getClass();
                companion.getClass();
                List list = PrivilegedRootTransport.TCP_CLIENTS;
                return ObjectListKt$$ExternalSyntheticOutline0.m("export ", str2, "=", Trace.quote(str3), "\n");
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                MatcherMatchResult matcherMatchResult = (MatcherMatchResult) obj;
                matcherMatchResult.getClass();
                return Integer.valueOf(Integer.parseInt((String) ((ReversedListReadOnly) matcherMatchResult.getGroupValues()).get(2)));
            case 13:
                return "\n" + ((JSONObject) obj).getJSONObject("dormantEvidence");
            case 14:
                return "\n" + ((JSONObject) obj).getJSONObject("dormantEvidence");
            case 15:
                JSONObject jSONObject2 = (JSONObject) obj;
                return "\nspace:" + jSONObject2.getString("kind") + ":" + jSONObject2.getJSONObject("systemSpace");
            case 16:
                String string = ((JSONObject) obj).getJSONObject("dormantEvidence").toString();
                string.getClass();
                return string;
            case 17:
                String string2 = ((JSONObject) obj).getJSONObject("dormantEvidence").toString();
                string2.getClass();
                return string2;
            case 18:
                JSONObject jSONObject3 = (JSONObject) obj;
                int i = jSONObject3.getInt("id");
                String string3 = jSONObject3.getString("packageRetentionPolicy");
                Set set = KeepUserPolicy.STOPPED_SECONDARY_TYPES;
                return "\npackages:" + i + ":" + string3 + ":" + new JSONArray((Collection) CollectionsKt.sorted(KeepUserPolicy.protectedPackages(jSONObject3)));
            case 19:
                return Boolean.valueOf(KeepUsersMain.main$lambda$79((String) obj));
            case 20:
                return KeepUsersMain.main$lambda$84((Throwable) obj);
            case 21:
                return KeepUsersMain.observe$lambda$72((Throwable) obj);
            case 22:
                File file = (File) obj;
                Regex regex = N6RootLifecycle.DYNAMIC_DOT_DIR_REGEX;
                String name = file.getName();
                name.getClass();
                if (regex.matches(name) && !Intrinsics.areEqual(file.getName(), ".n6cn")) {
                    try {
                        objCreateFailure = Boolean.valueOf(Files.isDirectory(file.toPath(), LinkOption.NOFOLLOW_LINKS));
                    } catch (Throwable th4) {
                        objCreateFailure = ResultKt.createFailure(th4);
                    }
                    Object obj2 = Boolean.FALSE;
                    if (objCreateFailure instanceof Result.Failure) {
                        objCreateFailure = obj2;
                    }
                    if (((Boolean) objCreateFailure).booleanValue()) {
                        z = true;
                    }
                    break;
                }
                return Boolean.valueOf(z);
            case 23:
                File file2 = new File((File) obj, "su");
                Regex regex2 = N6RootLifecycle.NC_SOCKET_SU_REGEX;
                try {
                    Path path = file2.toPath();
                    if (Files.isRegularFile(path, LinkOption.NOFOLLOW_LINKS) && N6RootLifecycle.suSizeAllowed(Files.size(path))) {
                        z = true;
                    }
                    objCreateFailure2 = Boolean.valueOf(z);
                    break;
                } catch (Throwable th5) {
                    objCreateFailure2 = ResultKt.createFailure(th5);
                }
                Object obj3 = Boolean.FALSE;
                if (objCreateFailure2 instanceof Result.Failure) {
                    objCreateFailure2 = obj3;
                }
                if (((Boolean) objCreateFailure2).booleanValue()) {
                    return file2.getPath();
                }
                return null;
            case 24:
                JSONObject jSONObject4 = (JSONObject) obj;
                int iOptInt = jSONObject4.optInt("id", -1);
                String strOptString = jSONObject4.optString("type");
                strOptString.getClass();
                String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(strOptString, '.');
                if (StringsKt.isBlank(strSubstringAfterLast$default)) {
                    strSubstringAfterLast$default = "?";
                }
                JSONObject jSONObjectOptJSONObject = jSONObject4.optJSONObject("preservationEvidence");
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject("identity") : null;
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject("oem") : null;
                if (jSONObjectOptJSONObject2 == null) {
                    if (jSONObject4.has("flags")) {
                        jSONObject = jSONObject4;
                    } else {
                        jSONObject = null;
                    }
                    if (jSONObject != null) {
                        str = String.format("0x%08x", Arrays.copyOf(new Object[]{Integer.valueOf(jSONObject.getInt("flags"))}, 1));
                    } else {
                        str = null;
                    }
                } else {
                    JSONObject jSONObject5 = jSONObjectOptJSONObject2.has("flags") ? jSONObjectOptJSONObject2 : null;
                    if (jSONObject5 != null) {
                        str = String.format("0x%08x", Arrays.copyOf(new Object[]{Integer.valueOf(jSONObject5.getInt("flags"))}, 1));
                    } else {
                        if (jSONObject4.has("flags")) {
                            jSONObject = jSONObject4;
                        } else {
                            jSONObject = null;
                        }
                        if (jSONObject != null) {
                            str = String.format("0x%08x", Arrays.copyOf(new Object[]{Integer.valueOf(jSONObject.getInt("flags"))}, 1));
                        } else {
                            str = null;
                        }
                    }
                }
                if (jSONObjectOptJSONObject2 == null) {
                    boolValueOf = null;
                } else {
                    if (!jSONObjectOptJSONObject2.has("initialized")) {
                        jSONObjectOptJSONObject2 = null;
                    }
                    if (jSONObjectOptJSONObject2 != null) {
                        boolValueOf = Boolean.valueOf(jSONObjectOptJSONObject2.getBoolean("initialized"));
                    } else {
                        boolValueOf = null;
                    }
                }
                String str4 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optInt("user", -1) + "/" + jSONObjectOptJSONObject3.optBoolean("confirmed") : null;
                StringBuilder sb = new StringBuilder();
                sb.append(iOptInt);
                sb.append(':');
                sb.append(strSubstringAfterLast$default);
                if (str != null) {
                    sb.append(":flags=");
                    sb.append(str);
                }
                if (boolValueOf != null) {
                    sb.append(":init=");
                    sb.append(boolValueOf.booleanValue());
                }
                if (str4 != null) {
                    sb.append(":oem=");
                    sb.append(str4);
                }
                if (jSONObject4.optBoolean("running")) {
                    sb.append(":run");
                }
                if (jSONObject4.optBoolean("partial")) {
                    sb.append(":partial");
                }
                if (jSONObject4.optBoolean("removing")) {
                    sb.append(":removing");
                }
                return sb.toString();
            case 25:
                return OtaRecoveryMain.main$lambda$5((Throwable) obj);
            case 26:
                Throwable th6 = (Throwable) obj;
                th6.getClass();
                return th6.getCause();
            case 27:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 28:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            default:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
        }
    }
}
