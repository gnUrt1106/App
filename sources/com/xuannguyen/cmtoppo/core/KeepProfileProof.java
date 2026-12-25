package com.xuannguyen.cmtoppo.core;

import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public abstract class KeepProfileProof {
    public static final List hashes = UnsignedKt.listOf((Object[]) new String[]{"profileSha256", "contractSha256", "planSha256", "probeApkSha256"});

    public static String binding(JSONObject jSONObject) {
        validateBinding(jSONObject);
        List listListOf = UnsignedKt.listOf(jSONObject.getString("session"));
        List list = hashes;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(jSONObject.getString((String) it.next()));
        }
        String string = new JSONArray((Collection) CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList), (Iterable) UnsignedKt.listOf(Integer.valueOf(jSONObject.getInt("userId")), Long.valueOf(jSONObject.getLong("serial")), Integer.valueOf(jSONObject.getInt("sourceBoot"))))).toString();
        string.getClass();
        return string;
    }

    public static byte[] challenge(JSONObject jSONObject, String str, String str2) {
        List<String> listListOf = UnsignedKt.listOf((Object[]) new String[]{str, str2});
        if (!listListOf.isEmpty()) {
            for (String str3 : listListOf) {
                if (!ErrorCode$EnumUnboxingLocalUtility.m727m("[a-f0-9]{64}", str3, str3)) {
                    Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                    return null;
                }
            }
        }
        String string = new JSONArray((Collection) UnsignedKt.listOf((Object[]) new String[]{binding(jSONObject), jSONObject.getString("nonce"), str, str2})).toString();
        string.getClass();
        byte[] bytes = string.getBytes(Charsets.UTF_8);
        bytes.getClass();
        return bytes;
    }

    public static void validateBinding(JSONObject jSONObject) {
        jSONObject.getClass();
        if (jSONObject.getInt("schema") == 1) {
            String string = jSONObject.getString("session");
            if (ErrorCode$EnumUnboxingLocalUtility.m$1(string, "[a-f0-9]{8}(-[a-f0-9]{4}){3}-[a-f0-9]{12}", string)) {
                if (!ArraysKt.toSet(new Integer[]{0, 995, 996, 997, 998, 999}).contains(Integer.valueOf(jSONObject.getInt("userId"))) || jSONObject.getLong("serial") < 0 || jSONObject.getInt("sourceBoot") < 0) {
                    Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                    return;
                }
                Iterator it = hashes.iterator();
                while (it.hasNext()) {
                    String string2 = jSONObject.getString((String) it.next());
                    if (!ErrorCode$EnumUnboxingLocalUtility.m$1(string2, "[a-f0-9]{64}", string2)) {
                        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                        return;
                    }
                }
                String string3 = jSONObject.getString("nonce");
                if (ErrorCode$EnumUnboxingLocalUtility.m$1(string3, "[a-f0-9]{64}", string3)) {
                    return;
                }
                Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                return;
            }
        }
        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
    }

    public static void verify(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        jSONObject2.getClass();
        if (jSONObject2.getInt("schema") != 1 || !Intrinsics.areEqual(jSONObject2.getString("binding"), binding(jSONObject)) || !Intrinsics.areEqual(jSONObject2.getString("nonce"), jSONObject.getString("nonce"))) {
            Util$$ExternalSyntheticLambda2.m("CMT_USERS_PROOF_BINDING");
            return;
        }
        if (jSONObject2.getInt("userId") != jSONObject.getInt("userId") || jSONObject2.getLong("serial") != jSONObject.getLong("serial") || jSONObject2.getInt("uid") / 100000 != jSONObject.getInt("userId")) {
            Util$$ExternalSyntheticLambda2.m("CMT_USERS_PROOF_UID");
            return;
        }
        if (!Intrinsics.areEqual(jSONObject2.getString("state"), "READY") || !jSONObject2.getBoolean("unlocked")) {
            Util$$ExternalSyntheticLambda2.m("CMT_USERS_UNLOCK_REQUIRED");
            return;
        }
        Iterator it = UnsignedKt.listOf((Object[]) new String[]{"deSha256", "ceSha256"}).iterator();
        while (it.hasNext()) {
            String string = jSONObject2.getString((String) it.next());
            if (!ErrorCode$EnumUnboxingLocalUtility.m$1(string, "[a-f0-9]{64}", string)) {
                Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                return;
            }
        }
        if (jSONObject3 != null) {
            for (String str : UnsignedKt.listOf((Object[]) new String[]{"binding", "uid", "publicKey", "deSha256", "ceSha256"})) {
                if (!Intrinsics.areEqual(jSONObject2.get(str), jSONObject3.get(str))) {
                    Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_ORIGINAL_PROOF_CHANGED");
                    return;
                }
            }
        }
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(Base64.getDecoder().decode(jSONObject2.getString("publicKey"))));
        Signature signature = Signature.getInstance("SHA256withECDSA");
        signature.initVerify(publicKeyGeneratePublic);
        String string2 = jSONObject2.getString("deSha256");
        string2.getClass();
        String string3 = jSONObject2.getString("ceSha256");
        string3.getClass();
        signature.update(challenge(jSONObject, string2, string3));
        if (signature.verify(Base64.getDecoder().decode(jSONObject2.getString("signature")))) {
            return;
        }
        Util$$ExternalSyntheticLambda2.m("CMT_USERS_KEY_PROOF_INVALID");
    }
}
