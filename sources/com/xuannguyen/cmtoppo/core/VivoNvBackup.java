package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import com.xuannguyen.cmtoppo.DeviceInfo;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.zip.Deflater;
import java.util.zip.GZIPInputStream;
import java.util.zip.Inflater;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyMap;
import kotlin.collections.builders.MapBuilder;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgressionIterator;
import kotlin.text.Charsets;
import kotlin.text.LinesIterator;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.conscrypt.PSKKeyManager;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoNvBackup {
    public static final Regex BACKUP_ID_RE;
    public static final List CALIBRAT19_FILES;
    public static final Set CALIBRAT19_SET;
    public static final Set DYNAMIC_39_MODES;
    public static final Set FORBIDDEN_REPORT_FILES;
    public static final Regex HEX64;
    public static final VivoNvBackup INSTANCE = new VivoNvBackup();
    public static final List MT6991_39_FILES;
    public static final Set MT6991_39_SET;
    public static final List MT6993_39_FILES;
    public static final Set MT6993_39_SET;
    public static final List MT6995_39_FILES;
    public static final Set MT6995_39_SET;
    public static final Regex STAGE2_RESCUE_OEM_RE;
    public static final Regex UUID_RE;
    public static final Set VIVO_RF_DOCTOR_TIER_A_DEVICE_IDS;
    public static final Set VIVO_RF_DOCTOR_TIER_A_MODELS;

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class OptionalNvramGzInfo {
        public File file;
        public long gzBytes;
        public String gzSha256;
        public Long rawBytes;
        public String rawSha256;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof OptionalNvramGzInfo)) {
                return false;
            }
            OptionalNvramGzInfo optionalNvramGzInfo = (OptionalNvramGzInfo) obj;
            return this.file.equals(optionalNvramGzInfo.file) && this.gzSha256.equals(optionalNvramGzInfo.gzSha256) && this.gzBytes == optionalNvramGzInfo.gzBytes && Intrinsics.areEqual(this.rawSha256, optionalNvramGzInfo.rawSha256) && Intrinsics.areEqual(this.rawBytes, optionalNvramGzInfo.rawBytes);
        }

        public final int hashCode() {
            int iM = ObjectListKt$$ExternalSyntheticOutline0.m(this.gzBytes, ObjectListKt$$ExternalSyntheticOutline0.m(this.file.hashCode() * 31, 31, this.gzSha256), 31);
            String str = this.rawSha256;
            int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
            Long l = this.rawBytes;
            return iHashCode + (l != null ? l.hashCode() : 0);
        }

        public final String toString() {
            return "OptionalNvramGzInfo(file=" + this.file + ", gzSha256=" + this.gzSha256 + ", gzBytes=" + this.gzBytes + ", rawSha256=" + this.rawSha256 + ", rawBytes=" + this.rawBytes + ")";
        }
    }

    static {
        List listListOf = UnsignedKt.listOf((Object[]) new String[]{"NL03_002", "NL04_002", "NL05_003", "NL06_001", "NL0D_001", "NL0E_001", "NL2L_000", "NL59_000", "NL5A_000", "NL5B_000", "EA53_002", "EA54_002", "EA55_003", "EA56_001", "EA59_000", "EA5B_000", "EL89_002", "EL8A_001", "ELDM_000"});
        CALIBRAT19_FILES = listListOf;
        CALIBRAT19_SET = CollectionsKt.toSet(listListOf);
        List list = GeneratedOemPolicy.VIVO_CALIBRAT_MT6991_FILES;
        MT6991_39_FILES = list;
        MT6991_39_SET = CollectionsKt.toSet(list);
        List list2 = GeneratedOemPolicy.VIVO_CALIBRAT_MT6993_FILES;
        MT6993_39_FILES = list2;
        MT6993_39_SET = CollectionsKt.toSet(list2);
        List list3 = GeneratedOemPolicy.VIVO_CALIBRAT_MT6995_FILES;
        MT6995_39_FILES = list3;
        MT6995_39_SET = CollectionsKt.toSet(list3);
        DYNAMIC_39_MODES = ArraysKt.toSet(new String[]{"mt6991_39", "mt6993_39", "mt6995_39"});
        HEX64 = new Regex("^[a-f0-9]{64}$");
        BACKUP_ID_RE = new Regex("^[a-f0-9]{32}$");
        UUID_RE = new Regex("^[a-f0-9]{8}-[a-f0-9]{4}-[a-f0-9]{4}-[a-f0-9]{4}-[a-f0-9]{12}$", RegexOption.IGNORE_CASE);
        STAGE2_RESCUE_OEM_RE = new Regex("^[A-Za-z0-9_.-]{1,63}$");
        FORBIDDEN_REPORT_FILES = ArraysKt.toSet(new String[]{"vivo-reserved.bin", "vivo-local.prop.bak", "vivo-preload-common.prop.bak", "vivo-cn-preload-meta.tgz", "vivo-calibrat19.tgz", "vivo-calibrat19-manifest.json", "vivo-calibrat19-restore.tgz", "vivo-calibrat-orig.tgz", "vivo-sm31-protect_f_md.tgz", "vivo-sm31-protect_s_md.tgz", "vivo-sm31-nvdata_md.tgz", "vivo-nvram.img.gz", "vivo-nv-allfile.tgz", "vivo-nvram.img", "vivo-sm31-backup.json", "SM31_000_minted.bin", "reserved.bin", "local.prop", "protect_f_md.tar", "protect_s_md.tar", "nvdata_md.tar", "protect_f_md.tgz", "protect_s_md.tgz", "nvdata_md.tgz", "vivo-backup-dump.json", "vivo.local_prop.orig", "vivo.reserved256.orig"});
        VIVO_RF_DOCTOR_TIER_A_DEVICE_IDS = ArraysKt.toSet(new String[]{"vivo_x300", "vivo_x300_pro", "vivo_x200", "vivo_x200_pro"});
        VIVO_RF_DOCTOR_TIER_A_MODELS = ArraysKt.toSet(new String[]{"PD2509", "PD2502", "PD2415", "PD2405"});
    }

    public static JSONObject buildPresignRequestBody(String str, String str2, String str3, String str4, List list, VivoSessionLicenseProof vivoSessionLicenseProof) throws JSONException {
        str4.getClass();
        vivoSessionLicenseProof.getClass();
        Regex regex = UUID_RE;
        if (!regex.matches(str)) {
            Util$$ExternalSyntheticLambda2.m("VIVO_BACKUP_INVALID: invalid orderId");
            return null;
        }
        if (!regex.matches(str2)) {
            Util$$ExternalSyntheticLambda2.m("VIVO_BACKUP_INVALID: invalid sessionId");
            return null;
        }
        Regex regex2 = HEX64;
        if (!regex2.matches(str3)) {
            Util$$ExternalSyntheticLambda2.m("VIVO_BACKUP_INVALID: invalid deviceHash");
            return null;
        }
        if (!regex2.matches(str4)) {
            Util$$ExternalSyntheticLambda2.m("VIVO_BACKUP_INVALID: invalid profileHash");
            return null;
        }
        if (list.isEmpty()) {
            Util$$ExternalSyntheticLambda2.m("VIVO_BACKUP_INVALID: empty blobs");
            return null;
        }
        validateSessionLicenseProof(vivoSessionLicenseProof);
        JSONObject jSONObject = new JSONObject();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            EncryptedR2Blob encryptedR2Blob = (EncryptedR2Blob) it.next();
            jSONObject.put(encryptedR2Blob.kind, new JSONObject().put("cipherBytes", encryptedR2Blob.cipherBytes.length).put("cipherSha256", encryptedR2Blob.cipherSha256));
        }
        JSONObject jSONObject2 = new JSONObject();
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        lowerCase.getClass();
        JSONObject jSONObjectPut = jSONObject2.put("orderId", lowerCase);
        String lowerCase2 = str2.toLowerCase(locale);
        lowerCase2.getClass();
        JSONObject jSONObjectPut2 = jSONObjectPut.put("sessionId", lowerCase2).put("deviceHash", str3).put("profileHash", str4).put("licenseWire", vivoSessionLicenseProof.wire).put("licenseSigB64", vivoSessionLicenseProof.signatureB64).put("blobs", jSONObject);
        jSONObjectPut2.getClass();
        return jSONObjectPut2;
    }

    public static final void buildR2BlobsToOffload$addB64(Base64.Decoder decoder, ArrayList arrayList, String str, String str2, String str3) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (str2 == null || str2.length() == 0) {
            return;
        }
        byte[] bArrDecode = decoder.decode(str2);
        if (str3 == null) {
            bArrDecode.getClass();
            str3 = RomProfileKt.sha256(bArrDecode);
        }
        bArrDecode.getClass();
        Pair pairEncryptAes256Gcm$default = encryptAes256Gcm$default(INSTANCE, bArrDecode);
        byte[] bArr = (byte[]) pairEncryptAes256Gcm$default.first;
        arrayList.add(new EncryptedR2Blob(str, bArr, RomProfileKt.sha256(bArr), bArrDecode.length, str3, (String) pairEncryptAes256Gcm$default.second, null, null));
    }

    public static JSONObject buildRequestBody$default(String str, String str2, String str3, String str4, String str5, VivoNvBackupDump vivoNvBackupDump, VivoSessionLicenseProof vivoSessionLicenseProof, String str6, String str7, LinkedHashMap linkedHashMap, boolean z, int i) throws JSONException {
        boolean zMatches;
        Integer num;
        JSONObject jsonOrNull;
        Integer num2 = (i & 128) != 0 ? null : 3;
        boolean z2 = (i & 2048) != 0 ? false : z;
        str4.getClass();
        str5.getClass();
        vivoNvBackupDump.getClass();
        String str8 = vivoNvBackupDump.preloadCommonPropB64;
        boolean z3 = vivoNvBackupDump.origPreloadAbsent;
        String str9 = vivoNvBackupDump.cnPreloadMetaB64;
        String str10 = vivoNvBackupDump.calibrat19ArchiveB64;
        boolean z4 = z2;
        String str11 = vivoNvBackupDump.nvAllFileArchiveB64;
        Integer num3 = num2;
        Map map = vivoNvBackupDump.calibrat19Manifest;
        String str12 = vivoNvBackupDump.sm31MintedB64;
        String str13 = vivoNvBackupDump.calibratMode;
        String str14 = vivoNvBackupDump.nvdataMdArchiveB64;
        String str15 = vivoNvBackupDump.protectSMdArchiveB64;
        String str16 = vivoNvBackupDump.protectFMdArchiveB64;
        vivoSessionLicenseProof.getClass();
        String string = StringsKt.trim(str5).toString();
        Map map2 = map;
        Regex regex = UUID_RE;
        if (!regex.matches(str)) {
            Util$$ExternalSyntheticLambda2.m("VIVO_BACKUP_INVALID: invalid orderId");
            return null;
        }
        if (!regex.matches(str2)) {
            Util$$ExternalSyntheticLambda2.m("VIVO_BACKUP_INVALID: invalid sessionId");
            return null;
        }
        Regex regex2 = HEX64;
        if (!regex2.matches(str3)) {
            Util$$ExternalSyntheticLambda2.m("VIVO_BACKUP_INVALID: invalid deviceHash");
            return null;
        }
        if (!regex2.matches(str4)) {
            Util$$ExternalSyntheticLambda2.m("VIVO_BACKUP_INVALID: invalid profileHash");
            return null;
        }
        boolean zAreEqual = Intrinsics.areEqual(str6, "global_sm31_stage2");
        boolean zAreEqual2 = Intrinsics.areEqual(str6, "global_rf_upgrade");
        boolean zAreEqual3 = Intrinsics.areEqual(str6, "global_preload_stage2");
        boolean zAreEqual4 = Intrinsics.areEqual(str6, "global_cn_camera");
        if (zAreEqual || zAreEqual2 || zAreEqual3 || zAreEqual4) {
            zMatches = STAGE2_RESCUE_OEM_RE.matches(string);
        } else {
            Map map3 = VivoMarketSelection.LABELS;
            zMatches = VivoMarketSelection.isValidTargetOem(string, str6, str7);
        }
        if (!zMatches) {
            Util$$ExternalSyntheticLambda2.m$1((Object) ObjectListKt$$ExternalSyntheticOutline0.m("VIVO_TARGET_OEM_INVALID: ", string));
            return null;
        }
        validateSessionLicenseProof(vivoSessionLicenseProof);
        if (num3 != null) {
            num = num3;
        } else if (str16 != null || str15 != null || str14 != null || str12 != null || zAreEqual || zAreEqual2 || zAreEqual3 || zAreEqual4) {
            num = 3;
        } else {
            num = (!z3 && str8 == null && str9 == null && str10 == null && !CollectionsKt.contains(ArraysKt.toSet(new String[]{"vivo_x300_pro", "vivo_x300", "vivo_x200", "vivo_x200_pro", "vivo_x_fold6", "vivo_x500_pro_max", "vivo_x500_pro", "vivo_x500"}), str7)) ? null : 2;
        }
        if (num != null && !ArraysKt.toSet(new Integer[]{1, 2, 3}).contains(num)) {
            Util$$ExternalSyntheticLambda2.m("VIVO_BACKUP_INVALID: invalid receiptVersion");
            return null;
        }
        Map map4 = linkedHashMap == null ? EmptyMap.INSTANCE : linkedHashMap;
        JSONObject jSONObject = new JSONObject();
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        lowerCase.getClass();
        Integer num4 = num;
        JSONObject jSONObjectPut = jSONObject.put("orderId", lowerCase);
        String lowerCase2 = str2.toLowerCase(locale);
        lowerCase2.getClass();
        JSONObject jSONObjectPut2 = jSONObjectPut.put("sessionId", lowerCase2).put("deviceHash", str3).put("profileHash", str4).put("targetOem", string).put("licenseWire", vivoSessionLicenseProof.wire).put("licenseSigB64", vivoSessionLicenseProof.signatureB64).put("reservedSha256", vivoNvBackupDump.reservedSha256).put("reservedBytes", vivoNvBackupDump.reservedBytes).put("reservedZlibB64", vivoNvBackupDump.reservedZlibB64).put("localPropSha256", vivoNvBackupDump.localPropSha256).put("localPropBytes", vivoNvBackupDump.localPropBytes).put("localPropB64", vivoNvBackupDump.localPropB64);
        if (num4 != null) {
            jSONObjectPut2.put("receiptVersion", num4.intValue());
        }
        if (zAreEqual) {
            jSONObjectPut2.put("direction", "global_sm31_stage2");
        }
        if (zAreEqual2) {
            jSONObjectPut2.put("direction", "global_rf_upgrade");
        }
        if (zAreEqual3) {
            jSONObjectPut2.put("direction", "global_preload_stage2");
        }
        if (zAreEqual4) {
            jSONObjectPut2.put("direction", "global_cn_camera");
        }
        if (z3) {
            jSONObjectPut2.put("origPreloadAbsent", true);
        }
        if (str8 != null) {
            jSONObjectPut2.put("preloadCommonPropB64", str8);
            String str17 = vivoNvBackupDump.preloadCommonSha256;
            if (str17 != null) {
                jSONObjectPut2.put("preloadCommonSha256", str17);
            }
        }
        if (str9 != null) {
            if (!map4.containsKey("cnPreloadMeta")) {
                jSONObjectPut2.put("cnPreloadMetaB64", str9);
            }
            String str18 = vivoNvBackupDump.cnPreloadMetaSha256;
            if (str18 != null) {
                jSONObjectPut2.put("cnPreloadMetaSha256", str18);
            }
        }
        if (str10 != null && map2 != null) {
            if (!map4.containsKey("calibrat19")) {
                jSONObjectPut2.put("calibrat19ArchiveB64", str10);
            }
            String str19 = vivoNvBackupDump.calibrat19Sha256;
            if (str19 != null) {
                jSONObjectPut2.put("calibrat19Sha256", str19);
            }
            if (DYNAMIC_39_MODES.contains(str13)) {
                jSONObjectPut2.put("calibratMode", str13);
            }
            JSONObject jSONObject2 = new JSONObject();
            for (String str20 : (List) calibratFilesForMode(str13).first) {
                Map map5 = map2;
                String str21 = (String) map5.get(str20);
                if (str21 != null) {
                    jSONObject2.put(str20, str21);
                }
                map2 = map5;
            }
            jSONObjectPut2.put("calibrat19Manifest", jSONObject2);
        }
        if (str16 != null) {
            if (!map4.containsKey("protectFMd")) {
                jSONObjectPut2.put("protectFMdArchiveB64", str16);
            }
            String str22 = vivoNvBackupDump.protectFMdSha256;
            if (str22 != null) {
                jSONObjectPut2.put("protectFMdSha256", str22);
            }
        }
        if (str15 != null) {
            if (!map4.containsKey("protectSMd")) {
                jSONObjectPut2.put("protectSMdArchiveB64", str15);
            }
            String str23 = vivoNvBackupDump.protectSMdSha256;
            if (str23 != null) {
                jSONObjectPut2.put("protectSMdSha256", str23);
            }
        }
        if (str14 != null) {
            if (!map4.containsKey("nvdataMd")) {
                jSONObjectPut2.put("nvdataMdArchiveB64", str14);
            }
            String str24 = vivoNvBackupDump.nvdataMdSha256;
            if (str24 != null) {
                jSONObjectPut2.put("nvdataMdSha256", str24);
            }
        }
        if (str11 != null) {
            if (!map4.containsKey("nvAllFile")) {
                jSONObjectPut2.put("nvAllFileArchiveB64", str11);
            }
            String str25 = vivoNvBackupDump.nvAllFileSha256;
            if (str25 != null) {
                jSONObjectPut2.put("nvAllFileSha256", str25);
            }
        }
        if (z4) {
            jSONObjectPut2.put("nvramFallbackDropped", true);
        }
        if (str12 != null) {
            jSONObjectPut2.put("sm31MintedB64", str12);
            String str26 = vivoNvBackupDump.sm31MintedSha256;
            if (str26 != null) {
                jSONObjectPut2.put("sm31MintedSha256", str26);
            }
        }
        if (!map4.isEmpty()) {
            JSONObject jSONObject3 = new JSONObject();
            for (Map.Entry entry : map4.entrySet()) {
                jSONObject3.put((String) entry.getKey(), (JSONObject) entry.getValue());
            }
            jSONObjectPut2.put("r2Blobs", jSONObject3);
        }
        VivoRfAuditMeta vivoRfAuditMeta = vivoNvBackupDump.rfAuditMeta;
        if (vivoRfAuditMeta != null && (jsonOrNull = vivoRfAuditMeta.toJsonOrNull()) != null) {
            jSONObjectPut2.put("rfAuditMeta", jsonOrNull);
        }
        jSONObjectPut2.getClass();
        return jSONObjectPut2;
    }

    public static Pair calibratFilesForMode(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -1069858685) {
            if (iHashCode != -1069799103) {
                if (iHashCode == -1069739521 && str.equals("mt6995_39")) {
                    return new Pair(MT6995_39_FILES, MT6995_39_SET);
                }
            } else if (str.equals("mt6993_39")) {
                return new Pair(MT6993_39_FILES, MT6993_39_SET);
            }
        } else if (str.equals("mt6991_39")) {
            return new Pair(MT6991_39_FILES, MT6991_39_SET);
        }
        return new Pair(CALIBRAT19_FILES, CALIBRAT19_SET);
    }

    public static byte[] compressZlib(byte[] bArr) {
        Deflater deflater = new Deflater(9);
        try {
            deflater.setInput(bArr);
            deflater.finish();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.min(bArr.length, 32768));
            byte[] bArr2 = new byte[16384];
            while (!deflater.finished()) {
                int iDeflate = deflater.deflate(bArr2);
                if (iDeflate != 0) {
                    byteArrayOutputStream.write(bArr2, 0, iDeflate);
                } else if (deflater.needsInput()) {
                    break;
                }
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArray.getClass();
            return byteArray;
        } finally {
            deflater.end();
        }
    }

    public static Pair encryptAes256Gcm$default(VivoNvBackup vivoNvBackup, byte[] bArr) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        SecureRandom secureRandom = new SecureRandom();
        byte[] bArr2 = new byte[32];
        secureRandom.nextBytes(bArr2);
        byte[] bArr3 = new byte[12];
        secureRandom.nextBytes(bArr3);
        if (bArr2.length != 32) {
            Util$$ExternalSyntheticLambda2.m("VIVO_R2_AES_KEY_INVALID");
            return null;
        }
        if (bArr3.length != 12) {
            Util$$ExternalSyntheticLambda2.m("VIVO_R2_AES_IV_INVALID");
            return null;
        }
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, new SecretKeySpec(bArr2, "AES"), new GCMParameterSpec(128, bArr3));
        byte[] bArrDoFinal = cipher.doFinal(bArr);
        byte[] bArr4 = new byte[bArrDoFinal.length + 12];
        System.arraycopy(bArr3, 0, bArr4, 0, 12);
        System.arraycopy(bArrDoFinal, 0, bArr4, 12, bArrDoFinal.length);
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i = 0;
        for (byte b : bArr2) {
            i++;
            if (i > 1) {
                sb.append((CharSequence) "");
            }
            sb.append((CharSequence) String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1)));
        }
        sb.append((CharSequence) "");
        return new Pair(bArr4, sb.toString());
    }

    public static OptionalNvramGzInfo inspectOptionalNvramGz(File file, JSONObject jSONObject) throws IOException {
        String strOptString;
        String strOptString2;
        File file2 = new File(file, "vivo-nvram.img.gz");
        Path path = file2.toPath();
        LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
        Long l = null;
        if (!Files.notExists(path, linkOption) && Files.isRegularFile(path, linkOption)) {
            long length = file2.length();
            if (18 <= length && length < 25165825) {
                byte[] bArr = new byte[2];
                FileInputStream fileInputStream = new FileInputStream(file2);
                try {
                    if (fileInputStream.read(bArr) == 2) {
                        if ((bArr[0] & 255) == 31 && (bArr[1] & 255) == 139) {
                            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                            messageDigest.update(bArr);
                            byte[] bArr2 = new byte[65536];
                            while (true) {
                                int i = fileInputStream.read(bArr2);
                                if (i < 0) {
                                    break;
                                }
                                messageDigest.update(bArr2, 0, i);
                            }
                            byte[] bArrDigest = messageDigest.digest();
                            bArrDigest.getClass();
                            StringBuilder sb = new StringBuilder();
                            sb.append((CharSequence) "");
                            int i2 = 0;
                            for (byte b : bArrDigest) {
                                i2++;
                                if (i2 > 1) {
                                    sb.append((CharSequence) "");
                                }
                                sb.append((CharSequence) String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1)));
                            }
                            sb.append((CharSequence) "");
                            String string = sb.toString();
                            fileInputStream.close();
                            Regex regex = HEX64;
                            if (jSONObject == null || (strOptString = jSONObject.optString("nvramGzSha256")) == null || !regex.matches(strOptString)) {
                                strOptString = null;
                            }
                            if (strOptString == null || strOptString.equals(string)) {
                                if (jSONObject == null || (strOptString2 = jSONObject.optString("nvramRawSha256")) == null || !regex.matches(strOptString2)) {
                                    strOptString2 = null;
                                }
                                if (jSONObject != null) {
                                    long jOptLong = jSONObject.optLong("nvramRawBytes", -1L);
                                    Long lValueOf = Long.valueOf(jOptLong);
                                    if (1 <= jOptLong && jOptLong < 134217729) {
                                        l = lValueOf;
                                    }
                                }
                                OptionalNvramGzInfo optionalNvramGzInfo = new OptionalNvramGzInfo();
                                optionalNvramGzInfo.file = file2;
                                optionalNvramGzInfo.gzSha256 = string;
                                optionalNvramGzInfo.gzBytes = length;
                                optionalNvramGzInfo.rawSha256 = strOptString2;
                                optionalNvramGzInfo.rawBytes = l;
                                VarHandle.storeStoreFence();
                                return optionalNvramGzInfo;
                            }
                        }
                    }
                    fileInputStream.close();
                    return null;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        ResultKt.closeFinally(fileInputStream, th);
                        throw th2;
                    }
                }
            }
        }
        return null;
    }

    public static LinkedHashMap inspectTarGzRegularFiles(byte[] bArr) throws IOException {
        Object next;
        long j;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArr));
        try {
            byte[] bArr2 = new byte[512];
            loop0: while (true) {
                int i = 0;
                int i2 = 0;
                while (i2 < 512) {
                    int i3 = gZIPInputStream.read(bArr2, i2, 512 - i2);
                    if (i3 < 0) {
                        break;
                    }
                    i2 += i3;
                }
                if (i2 < 512) {
                    break;
                }
                int i4 = 0;
                while (true) {
                    if (i4 >= 512) {
                        break loop0;
                    }
                    if (bArr2[i4] == 0) {
                        i4++;
                    }
                }
                Iterator it = UnsignedKt.until(0, 100).iterator();
                do {
                    if (!((IntProgressionIterator) it).hasNext) {
                        next = null;
                        break;
                    }
                    next = ((IntProgressionIterator) it).next();
                } while (bArr2[((Number) next).intValue()] != 0);
                Integer num = (Integer) next;
                int iIntValue = num != null ? num.intValue() : 100;
                Charset charset = Charsets.US_ASCII;
                String strRemovePrefix = StringsKt.removePrefix("./", StringsKt.trim(new String(bArr2, 0, iIntValue, charset)).toString());
                String str = new String(bArr2, 124, 12, charset);
                int length = str.length() - 1;
                int i5 = 0;
                boolean z = false;
                while (i5 <= length) {
                    char cCharAt = str.charAt(!z ? i5 : length);
                    boolean z2 = Intrinsics.compare((int) cCharAt, 32) <= 0 || cCharAt == 0;
                    if (z) {
                        if (!z2) {
                            break;
                        }
                        length--;
                    } else if (z2) {
                        i5++;
                    } else {
                        z = true;
                    }
                }
                String string = str.subSequence(i5, length + 1).toString();
                if (string.length() == 0) {
                    j = 0;
                } else {
                    TuplesKt.checkRadix(8);
                    j = Long.parseLong(string, 8);
                }
                if (0 > j || j >= 8388609) {
                    throw new IllegalArgumentException("VIVO_CALIBRAT19_INVALID: tar entry size invalid");
                }
                char c = (char) bArr2[156];
                int i6 = (int) j;
                byte[] bArr3 = new byte[i6];
                int i7 = 0;
                while (i7 < i6) {
                    int i8 = gZIPInputStream.read(bArr3, i7, i6 - i7);
                    if (i8 < 0) {
                        throw new IllegalArgumentException("VIVO_CALIBRAT19_INVALID: truncated tar entry");
                    }
                    i7 += i8;
                }
                int i9 = (int) ((512 - (j % 512)) % 512);
                while (i < i9) {
                    int i10 = gZIPInputStream.read(new byte[i9 - i]);
                    if (i10 < 0) {
                        break;
                    }
                    i += i10;
                }
                if (c == 0 || c == '0') {
                    String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(strRemovePrefix, '/');
                    if (strSubstringAfterLast$default.length() > 0) {
                        linkedHashMap.put(strSubstringAfterLast$default, new Pair(Long.valueOf(j), RomProfileKt.sha256(bArr3)));
                    }
                }
            }
            gZIPInputStream.close();
            return linkedHashMap;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                ResultKt.closeFinally(gZIPInputStream, th);
                throw th2;
            }
        }
    }

    public static boolean isVivoRfDoctorTierADevice(String str, String str2, String str3, String str4) {
        String lowerCase;
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        String string = StringsKt.trim(str).toString();
        Locale locale = Locale.ROOT;
        String lowerCase2 = string.toLowerCase(locale);
        lowerCase2.getClass();
        Set set = VIVO_RF_DOCTOR_TIER_A_DEVICE_IDS;
        if (set.contains(lowerCase2)) {
            return true;
        }
        String strDeviceByProject = DeviceIdentityResolver.deviceByProject(str3);
        if (strDeviceByProject != null) {
            lowerCase = strDeviceByProject.toLowerCase(locale);
            lowerCase.getClass();
        } else {
            lowerCase = null;
        }
        if (lowerCase != null && set.contains(lowerCase)) {
            return true;
        }
        List listListOf = UnsignedKt.listOf((Object[]) new String[]{str3, str4, str2});
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf));
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            String upperCase = StringsKt.trim((String) it.next()).toString().toUpperCase(Locale.ROOT);
            upperCase.getClass();
            arrayList.add(upperCase);
        }
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                String str5 = (String) obj;
                Set set2 = VIVO_RF_DOCTOR_TIER_A_MODELS;
                if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                    Iterator it2 = set2.iterator();
                    while (it2.hasNext()) {
                        if (StringsKt__StringsJVMKt.startsWith(str5, (String) it2.next(), false)) {
                            return true;
                        }
                    }
                }
            }
        }
        String upperCase2 = StringsKt.trim(str2).toString().toUpperCase(Locale.ROOT);
        upperCase2.getClass();
        return StringsKt__StringsJVMKt.startsWith(upperCase2, "V2509", false) || StringsKt__StringsJVMKt.startsWith(upperCase2, "V2515", false) || StringsKt__StringsJVMKt.startsWith(upperCase2, "V2502", false) || StringsKt__StringsJVMKt.startsWith(upperCase2, "V2514", false) || StringsKt__StringsJVMKt.startsWith(upperCase2, "V2415", false) || StringsKt__StringsJVMKt.startsWith(upperCase2, "V2405", false) || StringsKt__StringsJVMKt.startsWith(upperCase2, "V2413", false);
    }

    public static boolean isVivoRfMipcActiveForCurrentRom(String str, String str2, int i, boolean z) {
        str.getClass();
        str2.getClass();
        if (i < 8) {
            if (!z) {
                return false;
            }
            String string = StringsKt.trim(str2).toString();
            if (string.length() != 0) {
                if (!StringsKt__StringsJVMKt.endsWith(string, ".V999L9", true)) {
                    return false;
                }
                String strNormalizeVivoBaseWVersion$app = normalizeVivoBaseWVersion$app(str);
                String strNormalizeVivoBaseWVersion$app2 = normalizeVivoBaseWVersion$app(string);
                if (strNormalizeVivoBaseWVersion$app.length() != 0 && !strNormalizeVivoBaseWVersion$app.equalsIgnoreCase(strNormalizeVivoBaseWVersion$app2)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean isVivoRfOptimizedOnDevice(DeviceInfo deviceInfo, int i, boolean z) {
        deviceInfo.getClass();
        if (!deviceInfo.isVivo()) {
            return false;
        }
        if (i >= 8) {
            return true;
        }
        if (z || isVivoRfPostFactoryResetApWiped(deviceInfo, i, z)) {
            return false;
        }
        return isVivoRfMipcActiveForCurrentRom(deviceInfo.version, deviceInfo.vivoSysUVersion, i, deviceInfo.vivoRfAolMipc);
    }

    public static boolean isVivoRfPostFactoryResetApWiped(DeviceInfo deviceInfo, int i, boolean z) {
        deviceInfo.getClass();
        boolean z2 = deviceInfo.vivoRfAolMipc;
        return deviceInfo.isVivo() && i < 8 && !z && z2 && Intrinsics.areEqual(deviceInfo.vivoRfApSmart5gDisabled, Boolean.FALSE) && !isVivoRfPostOtaMimoStale(deviceInfo.version, deviceInfo.vivoSysUVersion, i, z2);
    }

    public static boolean isVivoRfPostOtaMimoStale(String str, String str2, int i, boolean z) {
        str.getClass();
        str2.getClass();
        if (i >= 8 || !z) {
            return false;
        }
        String string = StringsKt.trim(str2).toString();
        if (!StringsKt__StringsJVMKt.endsWith(string, ".V999L9", true)) {
            return false;
        }
        String strNormalizeVivoBaseWVersion$app = normalizeVivoBaseWVersion$app(str);
        String strNormalizeVivoBaseWVersion$app2 = normalizeVivoBaseWVersion$app(string);
        return strNormalizeVivoBaseWVersion$app.length() > 0 && strNormalizeVivoBaseWVersion$app2.length() > 0 && !strNormalizeVivoBaseWVersion$app.equalsIgnoreCase(strNormalizeVivoBaseWVersion$app2);
    }

    public static boolean isVivoRfUserRevertedToStock(File file) {
        Object objCreateFailure;
        Object objCreateFailure2;
        try {
            objCreateFailure = file.listFiles(new VivoNvBackup$$ExternalSyntheticLambda0((byte) 0));
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = null;
        }
        File[] fileArr = (File[]) objCreateFailure;
        if (fileArr != null) {
            boolean z = false;
            for (File file2 : fileArr) {
                try {
                    file2.getClass();
                    objCreateFailure2 = new JSONObject(FilesKt.readText(file2, Charsets.UTF_8));
                } catch (Throwable th2) {
                    objCreateFailure2 = ResultKt.createFailure(th2);
                }
                if (objCreateFailure2 instanceof Result.Failure) {
                    objCreateFailure2 = null;
                }
                JSONObject jSONObject = (JSONObject) objCreateFailure2;
                if (jSONObject != null) {
                    if (jSONObject.optInt("rfAppliedRev", 0) < 8 || jSONObject.optInt("aiLoop", 0) < 1) {
                        if (jSONObject.optBoolean("userRevertedToStock", false)) {
                            z = true;
                        }
                    }
                }
            }
            return z;
        }
        return false;
    }

    public static String normalizeVivoBaseWVersion$app(String str) {
        String strSubstring;
        String strM = ErrorCode$EnumUnboxingLocalUtility.m(str, str);
        if (strM.length() == 0) {
            return "";
        }
        int i = 0;
        int iIndexOf$default = StringsKt.indexOf$default(strM, "_EX_A_", 0, true, 2);
        if (iIndexOf$default < 0) {
            int length = strM.length();
            while (true) {
                if (i >= length) {
                    strSubstring = "";
                    break;
                }
                if (Character.isDigit(strM.charAt(i))) {
                    strSubstring = strM.substring(i);
                    break;
                }
                i++;
            }
        } else {
            strSubstring = strM.substring(iIndexOf$default + 6);
        }
        RegexOption regexOption = RegexOption.IGNORE_CASE;
        Pattern patternCompile = Pattern.compile("\\.V[0-9]{3}L[0-9]+$", UnsignedKt.ensureUnicodeCase(2));
        patternCompile.getClass();
        String strReplaceAll = patternCompile.matcher(strSubstring).replaceAll("");
        strReplaceAll.getClass();
        return StringsKt.trim(strReplaceAll).toString();
    }

    public static MapBuilder parseCalibratManifest(String str, String str2) throws JSONException {
        boolean zContains = DYNAMIC_39_MODES.contains(str2);
        Pair pairCalibratFilesForMode = calibratFilesForMode(str2);
        List<String> list = (List) pairCalibratFilesForMode.first;
        Set set = (Set) pairCalibratFilesForMode.second;
        String string = StringsKt.trim(str).toString();
        if (string.length() <= 0) {
            Util$$ExternalSyntheticLambda2.m("VIVO_CALIBRAT19_INVALID: empty manifest");
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean zStartsWith = StringsKt__StringsJVMKt.startsWith(string, "[", false);
        Regex regex = HEX64;
        List list2 = CALIBRAT19_FILES;
        if (zStartsWith) {
            JSONArray jSONArray = new JSONArray(string);
            if (zContains) {
                int size = list.size();
                int length = jSONArray.length();
                if (1 > length || length > size) {
                    Util$$ExternalSyntheticLambda2.m$1((Object) ObjectListKt$$ExternalSyntheticOutline0.m("VIVO_CALIBRAT19_INVALID: expected 1..", list.size(), " manifest entries"));
                    return null;
                }
            } else if (jSONArray.length() != list2.size()) {
                Util$$ExternalSyntheticLambda2.m("VIVO_CALIBRAT19_INVALID: expected 19 manifest entries");
                return null;
            }
            int length2 = jSONArray.length();
            for (int i = 0; i < length2; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                String strM = ErrorCode$EnumUnboxingLocalUtility.m("name", jSONObject);
                String strM2 = ErrorCode$EnumUnboxingLocalUtility.m("sha256", jSONObject);
                long jOptLong = jSONObject.optLong("bytes", -1L);
                if (!set.contains(strM) || linkedHashMap.containsKey(strM)) {
                    Util$$ExternalSyntheticLambda2.m$1((Object) ObjectListKt$$ExternalSyntheticOutline0.m("VIVO_CALIBRAT19_INVALID: invalid entry ", strM));
                    return null;
                }
                if (!regex.matches(strM2) || jOptLong <= 0) {
                    Util$$ExternalSyntheticLambda2.m$1((Object) ObjectListKt$$ExternalSyntheticOutline0.m("VIVO_CALIBRAT19_INVALID: invalid digest or size for ", strM));
                    return null;
                }
                linkedHashMap.put(strM, strM2);
            }
        } else {
            if (!StringsKt__StringsJVMKt.startsWith(string, "{", false)) {
                Util$$ExternalSyntheticLambda2.m("VIVO_CALIBRAT19_INVALID: unsupported manifest JSON");
                return null;
            }
            JSONObject jSONObject2 = new JSONObject(string);
            if (zContains) {
                int size2 = list.size();
                int length3 = jSONObject2.length();
                if (1 > length3 || length3 > size2) {
                    Util$$ExternalSyntheticLambda2.m$1((Object) ObjectListKt$$ExternalSyntheticOutline0.m("VIVO_CALIBRAT19_INVALID: expected 1..", list.size(), " manifest entries"));
                    return null;
                }
            } else if (jSONObject2.length() != list2.size()) {
                Util$$ExternalSyntheticLambda2.m("VIVO_CALIBRAT19_INVALID: expected 19 manifest entries");
                return null;
            }
            Iterator<String> itKeys = jSONObject2.keys();
            itKeys.getClass();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!set.contains(next)) {
                    Util$$ExternalSyntheticLambda2.m$1((Object) ObjectListKt$$ExternalSyntheticOutline0.m("VIVO_CALIBRAT19_INVALID: unexpected entry ", next));
                    return null;
                }
                String strM3 = ErrorCode$EnumUnboxingLocalUtility.m(next, jSONObject2);
                if (!regex.matches(strM3)) {
                    Util$$ExternalSyntheticLambda2.m$1((Object) ObjectListKt$$ExternalSyntheticOutline0.m("VIVO_CALIBRAT19_INVALID: invalid digest for ", next));
                    return null;
                }
                linkedHashMap.put(next, strM3);
            }
        }
        if (zContains) {
            if (!linkedHashMap.isEmpty()) {
                Set setKeySet = linkedHashMap.keySet();
                setKeySet.getClass();
                Set set2 = setKeySet;
                if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                    Iterator it = set2.iterator();
                    while (it.hasNext()) {
                        if (set.contains((String) it.next())) {
                        }
                    }
                }
            }
            Util$$ExternalSyntheticLambda2.m$1((Object) ObjectListKt$$ExternalSyntheticOutline0.m("VIVO_CALIBRAT19_INVALID: invalid ", str2, " manifest"));
            return null;
        }
        if (!Intrinsics.areEqual(linkedHashMap.keySet(), CALIBRAT19_SET)) {
            Util$$ExternalSyntheticLambda2.m("VIVO_CALIBRAT19_INVALID: missing required CALIBRAT filenames");
            return null;
        }
        MapBuilder mapBuilder = new MapBuilder();
        for (String str3 : list) {
            String str4 = (String) linkedHashMap.get(str3);
            if (str4 != null) {
            }
        }
        return mapBuilder.build();
    }

    public static final String parseLookupResponse$optNullableStr(String str, JSONObject jSONObject) {
        if (!jSONObject.has(str) || jSONObject.isNull(str)) {
            return null;
        }
        String strOptString = jSONObject.optString(str);
        strOptString.getClass();
        if (strOptString.length() > 0) {
            return strOptString;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0037  */
    /* JADX WARN: Code duplicated, block: B:16:0x0046  */
    /* JADX WARN: Code duplicated, block: B:18:0x0049  */
    /* JADX WARN: Code duplicated, block: B:19:0x0050  */
    /* JADX WARN: Code duplicated, block: B:31:0x0089  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    public static VivoNvBackupDump preparePreloadStage2BackupPayload(File file, VivoReservedSpec vivoReservedSpec, String str) throws IOException {
        File file2;
        long length;
        JSONObject jSONObject;
        Object next;
        Object next2;
        byte[] bytes;
        int i = vivoReservedSpec.oemOffset;
        file.getClass();
        String string = StringsKt.trim(str).toString();
        if (string == null) {
            file2 = new File(file, "vivo-backup-dump.json");
            if (Files.isRegularFile(file2.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                length = file2.length();
                if (1 <= length || length >= 16385) {
                    file2 = null;
                }
            } else {
                file2 = null;
            }
            if (file2 != null) {
                string = ErrorCode$EnumUnboxingLocalUtility.m(file2, Charsets.UTF_8);
            } else {
                string = null;
            }
        } else {
            if (string.length() <= 0) {
                string = null;
            }
            if (string == null) {
                file2 = new File(file, "vivo-backup-dump.json");
                if (Files.isRegularFile(file2.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                    length = file2.length();
                    if (1 <= length) {
                        file2 = null;
                    } else {
                        file2 = null;
                    }
                } else {
                    file2 = null;
                }
                if (file2 != null) {
                    string = ErrorCode$EnumUnboxingLocalUtility.m(file2, Charsets.UTF_8);
                } else {
                    string = null;
                }
            }
        }
        if (string != null) {
            Iterator it = StringsKt.lineSequence(string).iterator();
            Object obj = null;
            while (true) {
                LinesIterator linesIterator = (LinesIterator) it;
                if (!linesIterator.hasNext()) {
                    break;
                }
                Object next3 = linesIterator.next();
                if (StringsKt__StringsJVMKt.startsWith(StringsKt.trim((String) next3).toString(), "{", false)) {
                    obj = next3;
                }
            }
            String str2 = (String) obj;
            if (str2 != null) {
                jSONObject = new JSONObject(str2);
            } else {
                jSONObject = null;
            }
        } else {
            jSONObject = null;
        }
        Iterator it2 = UnsignedKt.listOf((Object[]) new File[]{new File(file, "vivo-reserved.bin"), new File(file, "reserved.bin")}).iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!Files.isRegularFile(((File) next).toPath(), LinkOption.NOFOLLOW_LINKS));
        File file3 = (File) next;
        if (file3 == null) {
            Util$$ExternalSyntheticLambda2.m("VIVO_RESERVED_INVALID: missing Stage 2 reserved dump");
            return null;
        }
        long j = ((long) i) + ((long) vivoReservedSpec.verifySize);
        long length2 = file3.length();
        if (j > length2 || length2 >= 16777217) {
            Util$$ExternalSyntheticLambda2.m("VIVO_RESERVED_INVALID: out-of-range Stage 2 reserved dump");
            return null;
        }
        byte[] bytes2 = FilesKt.readBytes(file3);
        if (!reservedHeaderMatches(bytes2, vivoReservedSpec)) {
            TuplesKt.checkRadix(16);
            String string2 = Integer.toString(i, 16);
            string2.getClass();
            Util$$ExternalSyntheticLambda2.m$1((Object) "VIVO_RESERVED_HEADER_INVALID: prefix mismatch at 0x".concat(string2));
            return null;
        }
        String strSha256 = RomProfileKt.sha256(bytes2);
        byte[] bArrCompressZlib = compressZlib(bytes2);
        int length3 = bArrCompressZlib.length;
        if (1 > length3 || length3 >= 524289) {
            Util$$ExternalSyntheticLambda2.m$1((Object) ObjectListKt$$ExternalSyntheticOutline0.m("VIVO_RESERVED_INVALID: compressed size ", bArrCompressZlib.length, " exceeds cap 524288"));
            return null;
        }
        Base64.Encoder encoder = Base64.getEncoder();
        Iterator it3 = UnsignedKt.listOf((Object[]) new File[]{new File(file, "vivo-local.prop.bak"), new File(file, "local.prop")}).iterator();
        while (true) {
            if (!it3.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it3.next();
            File file4 = (File) next2;
            if (Files.isRegularFile(file4.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                long length4 = file4.length();
                if (1 <= length4 && length4 < 65537) {
                    break;
                }
            }
        }
        File file5 = (File) next2;
        boolean z = file5 == null || (jSONObject != null && jSONObject.optBoolean("origPreloadAbsent", false));
        if (z) {
            bytes = new byte[0];
        } else {
            if (file5 == null) {
                Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
                return null;
            }
            bytes = FilesKt.readBytes(file5);
        }
        String strSha257 = z ? "e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855" : RomProfileKt.sha256(bytes);
        String strEncodeToString = z ? "" : encoder.encodeToString(bytes);
        long length5 = bytes2.length;
        String strEncodeToString2 = encoder.encodeToString(bArrCompressZlib);
        strEncodeToString2.getClass();
        long length6 = bytes.length;
        strEncodeToString.getClass();
        return new VivoNvBackupDump(strSha256, length5, strEncodeToString2, strSha257, length6, strEncodeToString, z, null, null, null, null, null, null, null, null, "none", false, null, null, null, null, null, null, null, null, null, null, null, null, null, -32896);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0035  */
    /* JADX WARN: Code duplicated, block: B:16:0x0046  */
    /* JADX WARN: Code duplicated, block: B:18:0x0049  */
    /* JADX WARN: Code duplicated, block: B:19:0x0050  */
    /* JADX WARN: Code duplicated, block: B:34:0x0090  */
    /* JADX WARN: Code duplicated, block: B:67:0x0100  */
    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    public static VivoNvBackupDump prepareRfUpgradeBackupPayload(File file, VivoReservedSpec vivoReservedSpec, String str) throws IOException {
        File file2;
        long length;
        Object objCreateFailure;
        Integer numValueOf;
        Object objOpt;
        Object objOpt2;
        file.getClass();
        VivoNvBackupDump vivoNvBackupDumpPrepareStage2PreMintPayload = prepareStage2PreMintPayload(file, vivoReservedSpec, str);
        String string = StringsKt.trim(str).toString();
        VivoRfAuditMeta vivoRfAuditMeta = null;
        if (string == null) {
            file2 = new File(file, "vivo-rf-backup.json");
            if (Files.isRegularFile(file2.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                length = file2.length();
                if (1 <= length || length >= 16385) {
                    file2 = null;
                }
            } else {
                file2 = null;
            }
            if (file2 != null) {
                string = ErrorCode$EnumUnboxingLocalUtility.m(file2, Charsets.UTF_8);
            } else {
                string = null;
            }
        } else {
            if (string.length() <= 0) {
                string = null;
            }
            if (string == null) {
                file2 = new File(file, "vivo-rf-backup.json");
                if (Files.isRegularFile(file2.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                    length = file2.length();
                    if (1 <= length) {
                        file2 = null;
                    } else {
                        file2 = null;
                    }
                } else {
                    file2 = null;
                }
                if (file2 != null) {
                    string = ErrorCode$EnumUnboxingLocalUtility.m(file2, Charsets.UTF_8);
                } else {
                    string = null;
                }
            }
        }
        if (string != null) {
            try {
                Iterator it = StringsKt.lineSequence(string).iterator();
                Object obj = null;
                while (true) {
                    LinesIterator linesIterator = (LinesIterator) it;
                    if (!linesIterator.hasNext()) {
                        break;
                    }
                    Object next = linesIterator.next();
                    if (StringsKt__StringsJVMKt.startsWith(StringsKt.trim((String) next).toString(), "{", false)) {
                        obj = next;
                    }
                }
                String str2 = (String) obj;
                if (str2 != null) {
                    objCreateFailure = new JSONObject(str2);
                } else {
                    objCreateFailure = null;
                }
            } catch (Throwable th) {
                objCreateFailure = ResultKt.createFailure(th);
            }
        } else {
            objCreateFailure = null;
        }
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = null;
        }
        JSONObject jSONObject = (JSONObject) objCreateFailure;
        if (jSONObject != null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("origEpbsehMasks");
            String strM = ErrorCode$EnumUnboxingLocalUtility.m("pcbSet", jSONObject);
            if (strM.length() <= 0 || strM.equals("na")) {
                strM = null;
            }
            String strTake = strM != null ? StringsKt.take(32, strM) : null;
            String strM2 = ErrorCode$EnumUnboxingLocalUtility.m("bomVariant", jSONObject);
            if (strM2.length() <= 0 || strM2.equals("unknown")) {
                strM2 = null;
            }
            String strTake2 = strM2 != null ? StringsKt.take(48, strM2) : null;
            if (!jSONObject.has("missingDeviceNum") || jSONObject.isNull("missingDeviceNum")) {
                numValueOf = null;
            } else {
                int iOptInt = jSONObject.optInt("missingDeviceNum", Integer.MIN_VALUE);
                numValueOf = Integer.valueOf(iOptInt);
                if (-1 > iOptInt || iOptInt >= 129) {
                    numValueOf = null;
                }
            }
            String strM3 = ErrorCode$EnumUnboxingLocalUtility.m("origEtxant", jSONObject);
            if (strM3.length() <= 0) {
                strM3 = null;
            }
            String strTake3 = strM3 != null ? StringsKt.take(128, strM3) : null;
            if (jSONObjectOptJSONObject == null || (objOpt = jSONObjectOptJSONObject.opt("sim0")) == null) {
                objOpt = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.opt("0") : null;
            }
            String strPrepareRfUpgradeBackupPayload$lambda$117$compactMask = prepareRfUpgradeBackupPayload$lambda$117$compactMask(objOpt);
            if (jSONObjectOptJSONObject == null || (objOpt2 = jSONObjectOptJSONObject.opt("sim1")) == null) {
                objOpt2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.opt("1") : null;
            }
            String strPrepareRfUpgradeBackupPayload$lambda$117$compactMask2 = prepareRfUpgradeBackupPayload$lambda$117$compactMask(objOpt2);
            String strM4 = ErrorCode$EnumUnboxingLocalUtility.m("stockNt00Origin", jSONObject);
            if (strM4.length() <= 0 || !ErrorCode$EnumUnboxingLocalUtility.m726m("^[0-9a-fA-F:;]+$", strM4)) {
                strM4 = null;
            }
            String strTake4 = strM4 != null ? StringsKt.take(2048, strM4) : null;
            VivoRfAuditMeta vivoRfAuditMeta2 = new VivoRfAuditMeta();
            vivoRfAuditMeta2.pcbSet = strTake;
            vivoRfAuditMeta2.bomVariant = strTake2;
            vivoRfAuditMeta2.missingDeviceNum = numValueOf;
            vivoRfAuditMeta2.origEtxant = strTake3;
            vivoRfAuditMeta2.origEpbsehSim0 = strPrepareRfUpgradeBackupPayload$lambda$117$compactMask;
            vivoRfAuditMeta2.origEpbsehSim1 = strPrepareRfUpgradeBackupPayload$lambda$117$compactMask2;
            vivoRfAuditMeta2.stockNt00Origin = strTake4;
            VarHandle.storeStoreFence();
            if (vivoRfAuditMeta2.toJsonOrNull() != null) {
                vivoRfAuditMeta = vivoRfAuditMeta2;
            }
        }
        VivoRfAuditMeta vivoRfAuditMeta3 = vivoRfAuditMeta;
        String str3 = vivoNvBackupDumpPrepareStage2PreMintPayload.reservedSha256;
        long j = vivoNvBackupDumpPrepareStage2PreMintPayload.reservedBytes;
        String str4 = vivoNvBackupDumpPrepareStage2PreMintPayload.reservedZlibB64;
        String str5 = vivoNvBackupDumpPrepareStage2PreMintPayload.localPropSha256;
        long j2 = vivoNvBackupDumpPrepareStage2PreMintPayload.localPropBytes;
        String str6 = vivoNvBackupDumpPrepareStage2PreMintPayload.localPropB64;
        boolean z = vivoNvBackupDumpPrepareStage2PreMintPayload.origPreloadAbsent;
        String str7 = vivoNvBackupDumpPrepareStage2PreMintPayload.preloadCommonPropB64;
        String str8 = vivoNvBackupDumpPrepareStage2PreMintPayload.preloadCommonSha256;
        String str9 = vivoNvBackupDumpPrepareStage2PreMintPayload.cnPreloadMetaB64;
        String str10 = vivoNvBackupDumpPrepareStage2PreMintPayload.cnPreloadMetaSha256;
        String str11 = vivoNvBackupDumpPrepareStage2PreMintPayload.calibrat19ArchiveB64;
        String str12 = vivoNvBackupDumpPrepareStage2PreMintPayload.calibrat19Sha256;
        Map map = vivoNvBackupDumpPrepareStage2PreMintPayload.calibrat19Manifest;
        String str13 = vivoNvBackupDumpPrepareStage2PreMintPayload.bkdzjFactoryCnOem;
        boolean z2 = vivoNvBackupDumpPrepareStage2PreMintPayload.ea56Present;
        String str14 = vivoNvBackupDumpPrepareStage2PreMintPayload.protectFMdArchiveB64;
        String str15 = vivoNvBackupDumpPrepareStage2PreMintPayload.protectFMdSha256;
        String str16 = vivoNvBackupDumpPrepareStage2PreMintPayload.protectSMdArchiveB64;
        String str17 = vivoNvBackupDumpPrepareStage2PreMintPayload.protectSMdSha256;
        String str18 = vivoNvBackupDumpPrepareStage2PreMintPayload.nvdataMdArchiveB64;
        String str19 = vivoNvBackupDumpPrepareStage2PreMintPayload.nvdataMdSha256;
        File file3 = vivoNvBackupDumpPrepareStage2PreMintPayload.nvramGzFile;
        String str20 = vivoNvBackupDumpPrepareStage2PreMintPayload.nvramGzSha256;
        Long l = vivoNvBackupDumpPrepareStage2PreMintPayload.nvramGzBytes;
        String str21 = vivoNvBackupDumpPrepareStage2PreMintPayload.nvramRawSha256;
        Long l2 = vivoNvBackupDumpPrepareStage2PreMintPayload.nvramRawBytes;
        String str22 = vivoNvBackupDumpPrepareStage2PreMintPayload.nvAllFileArchiveB64;
        String str23 = vivoNvBackupDumpPrepareStage2PreMintPayload.nvAllFileSha256;
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        return new VivoNvBackupDump(str3, j, str4, str5, j2, str6, z, str7, str8, str9, str10, str11, str12, map, str13, "none", z2, str14, str15, str16, str17, str18, str19, file3, str20, l, str21, l2, str22, str23, null, null, vivoRfAuditMeta3);
    }

    public static final String prepareRfUpgradeBackupPayload$lambda$117$compactMask(Object obj) {
        if (obj instanceof String) {
            String string = StringsKt.trim((String) obj).toString();
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                return StringsKt.take(512, string);
            }
        } else if (obj instanceof JSONObject) {
            List listListOf = UnsignedKt.listOf((Object[]) new String[]{"gsm", "umts", "lte", "nr_sa", "nr_endc"});
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf));
            Iterator it = listListOf.iterator();
            while (it.hasNext()) {
                String strOptString = ((JSONObject) obj).optString((String) it.next());
                strOptString.getClass();
                arrayList.add(StringsKt.trim(strOptString).toString());
            }
            String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, ",", null, null, null, 62);
            int i = 0;
            while (true) {
                if (i >= strJoinToString$default.length()) {
                    strJoinToString$default = null;
                    break;
                }
                if (strJoinToString$default.charAt(i) != ',') {
                    break;
                }
                i++;
            }
            if (strJoinToString$default != null) {
                return StringsKt.take(512, strJoinToString$default);
            }
        }
        return null;
    }

    public static Pair prepareSm31MintedPayload(File file) throws IOException {
        file.getClass();
        File file2 = new File(file, "SM31_000_minted.bin");
        if (!Files.isRegularFile(file2.toPath(), LinkOption.NOFOLLOW_LINKS) || file2.length() != 256) {
            Util$$ExternalSyntheticLambda2.m("VIVO_SM31_INVALID: missing or invalid SM31_000_minted.bin");
            return null;
        }
        byte[] bytes = FilesKt.readBytes(file2);
        validateSm31Bin(bytes);
        return new Pair(Base64.getEncoder().encodeToString(bytes), RomProfileKt.sha256(bytes));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0039  */
    /* JADX WARN: Code duplicated, block: B:16:0x0046  */
    /* JADX WARN: Code duplicated, block: B:18:0x0049  */
    /* JADX WARN: Code duplicated, block: B:19:0x0050  */
    /* JADX WARN: Code duplicated, block: B:21:0x0065  */
    /* JADX WARN: Code duplicated, block: B:26:0x0072  */
    /* JADX WARN: Code duplicated, block: B:28:0x0075  */
    /* JADX WARN: Code duplicated, block: B:29:0x007c  */
    /* JADX WARN: Code duplicated, block: B:31:0x007f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0094  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    public static VivoNvBackupDump prepareStage2PreMintPayload(File file, VivoReservedSpec vivoReservedSpec, String str) throws IOException {
        File file2;
        Path path;
        LinkOption linkOption;
        File file3;
        File file4;
        long length;
        long length2;
        long length3;
        JSONObject jSONObject;
        Object next;
        Object next2;
        int i = vivoReservedSpec.oemOffset;
        file.getClass();
        String string = StringsKt.trim(str).toString();
        if (string == null) {
            file2 = new File(file, "vivo-sm31-backup.json");
            path = file2.toPath();
            linkOption = LinkOption.NOFOLLOW_LINKS;
            if (Files.isRegularFile(path, linkOption)) {
                length3 = file2.length();
                if (1 <= length3 || length3 >= 16385) {
                    file2 = null;
                }
            } else {
                file2 = null;
            }
            if (file2 != null) {
                string = ErrorCode$EnumUnboxingLocalUtility.m(file2, Charsets.UTF_8);
            } else {
                file3 = new File(file, "vivo-rf-backup.json");
                if (Files.isRegularFile(file3.toPath(), linkOption)) {
                    length2 = file3.length();
                    if (1 <= length2 || length2 >= 16385) {
                        file3 = null;
                    }
                } else {
                    file3 = null;
                }
                if (file3 != null) {
                    string = ErrorCode$EnumUnboxingLocalUtility.m(file3, Charsets.UTF_8);
                } else {
                    string = null;
                }
                if (string == null) {
                    file4 = new File(file, "vivo-backup-dump.json");
                    if (Files.isRegularFile(file4.toPath(), linkOption)) {
                        length = file4.length();
                        if (1 <= length || length >= 16385) {
                            file4 = null;
                        }
                    } else {
                        file4 = null;
                    }
                    if (file4 != null) {
                        string = ErrorCode$EnumUnboxingLocalUtility.m(file4, Charsets.UTF_8);
                    } else {
                        string = null;
                    }
                }
            }
        } else {
            if (string.length() <= 0) {
                string = null;
            }
            if (string == null) {
                file2 = new File(file, "vivo-sm31-backup.json");
                path = file2.toPath();
                linkOption = LinkOption.NOFOLLOW_LINKS;
                if (Files.isRegularFile(path, linkOption)) {
                    length3 = file2.length();
                    if (1 <= length3) {
                        file2 = null;
                    } else {
                        file2 = null;
                    }
                } else {
                    file2 = null;
                }
                if (file2 != null) {
                    string = ErrorCode$EnumUnboxingLocalUtility.m(file2, Charsets.UTF_8);
                } else {
                    file3 = new File(file, "vivo-rf-backup.json");
                    if (Files.isRegularFile(file3.toPath(), linkOption)) {
                        length2 = file3.length();
                        if (1 <= length2) {
                            file3 = null;
                        } else {
                            file3 = null;
                        }
                    } else {
                        file3 = null;
                    }
                    if (file3 != null) {
                        string = ErrorCode$EnumUnboxingLocalUtility.m(file3, Charsets.UTF_8);
                    } else {
                        string = null;
                    }
                    if (string == null) {
                        file4 = new File(file, "vivo-backup-dump.json");
                        if (Files.isRegularFile(file4.toPath(), linkOption)) {
                            length = file4.length();
                            if (1 <= length) {
                                file4 = null;
                            } else {
                                file4 = null;
                            }
                        } else {
                            file4 = null;
                        }
                        if (file4 != null) {
                            string = ErrorCode$EnumUnboxingLocalUtility.m(file4, Charsets.UTF_8);
                        } else {
                            string = null;
                        }
                    }
                }
            }
        }
        if (string != null) {
            Iterator it = StringsKt.lineSequence(string).iterator();
            Object obj = null;
            while (true) {
                LinesIterator linesIterator = (LinesIterator) it;
                if (!linesIterator.hasNext()) {
                    break;
                }
                Object next3 = linesIterator.next();
                if (StringsKt__StringsJVMKt.startsWith(StringsKt.trim((String) next3).toString(), "{", false)) {
                    obj = next3;
                }
            }
            String str2 = (String) obj;
            if (str2 != null) {
                jSONObject = new JSONObject(str2);
            } else {
                jSONObject = null;
            }
        } else {
            jSONObject = null;
        }
        Iterator it2 = UnsignedKt.listOf((Object[]) new File[]{new File(file, "vivo-reserved.bin"), new File(file, "reserved.bin")}).iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!Files.isRegularFile(((File) next).toPath(), LinkOption.NOFOLLOW_LINKS));
        File file5 = (File) next;
        if (file5 == null) {
            Util$$ExternalSyntheticLambda2.m("VIVO_RESERVED_INVALID: missing Stage 2 reserved dump");
            return null;
        }
        long j = ((long) i) + ((long) vivoReservedSpec.verifySize);
        long length4 = file5.length();
        if (j > length4 || length4 >= 16777217) {
            Util$$ExternalSyntheticLambda2.m("VIVO_RESERVED_INVALID: out-of-range Stage 2 reserved dump");
            return null;
        }
        byte[] bytes = FilesKt.readBytes(file5);
        if (!reservedHeaderMatches(bytes, vivoReservedSpec)) {
            TuplesKt.checkRadix(16);
            String string2 = Integer.toString(i, 16);
            string2.getClass();
            Util$$ExternalSyntheticLambda2.m$1((Object) "VIVO_RESERVED_HEADER_INVALID: prefix mismatch at 0x".concat(string2));
            return null;
        }
        String strSha256 = RomProfileKt.sha256(bytes);
        byte[] bArrCompressZlib = compressZlib(bytes);
        int length5 = bArrCompressZlib.length;
        if (1 > length5 || length5 >= 524289) {
            Util$$ExternalSyntheticLambda2.m$1((Object) ObjectListKt$$ExternalSyntheticOutline0.m("VIVO_RESERVED_INVALID: compressed size ", bArrCompressZlib.length, " exceeds cap 524288"));
            return null;
        }
        Base64.Encoder encoder = Base64.getEncoder();
        Iterator it3 = UnsignedKt.listOf((Object[]) new File[]{new File(file, "vivo-local.prop.bak"), new File(file, "local.prop")}).iterator();
        while (true) {
            if (!it3.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it3.next();
            File file6 = (File) next2;
            if (Files.isRegularFile(file6.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                long length6 = file6.length();
                if (1 <= length6 && length6 < 65537) {
                    break;
                }
            }
        }
        File file7 = (File) next2;
        boolean z = file7 == null;
        byte[] bytes2 = file7 != null ? FilesKt.readBytes(file7) : new byte[0];
        String strSha257 = z ? "e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855" : RomProfileKt.sha256(bytes2);
        String strEncodeToString = z ? "" : encoder.encodeToString(bytes2);
        JSONObject jSONObject2 = jSONObject;
        Pair pairPrepareStage2PreMintPayload$readArchive = prepareStage2PreMintPayload$readArchive(file, jSONObject2, encoder, "vivo-sm31-protect_f_md.tgz", 2097152, 16777216, "protectFMdSha256");
        String str3 = (String) pairPrepareStage2PreMintPayload$readArchive.first;
        String str4 = (String) pairPrepareStage2PreMintPayload$readArchive.second;
        Pair pairPrepareStage2PreMintPayload$readArchive2 = prepareStage2PreMintPayload$readArchive(file, jSONObject2, encoder, "vivo-sm31-protect_s_md.tgz", 2097152, 16777216, "protectSMdSha256");
        String str5 = (String) pairPrepareStage2PreMintPayload$readArchive2.first;
        String str6 = (String) pairPrepareStage2PreMintPayload$readArchive2.second;
        Pair pairPrepareStage2PreMintPayload$readArchive3 = prepareStage2PreMintPayload$readArchive(file, jSONObject2, encoder, "vivo-sm31-nvdata_md.tgz", 10485760, 33554432, "nvdataMdSha256");
        String str7 = (String) pairPrepareStage2PreMintPayload$readArchive3.first;
        String str8 = (String) pairPrepareStage2PreMintPayload$readArchive3.second;
        boolean zOptBoolean = jSONObject2 != null ? jSONObject2.optBoolean("ea56Present", true) : true;
        OptionalNvramGzInfo optionalNvramGzInfoInspectOptionalNvramGz = inspectOptionalNvramGz(file, jSONObject2);
        long length7 = bytes.length;
        String strEncodeToString2 = encoder.encodeToString(bArrCompressZlib);
        strEncodeToString2.getClass();
        long length8 = bytes2.length;
        strEncodeToString.getClass();
        return new VivoNvBackupDump(strSha256, length7, strEncodeToString2, strSha257, length8, strEncodeToString, z, null, null, null, null, null, null, null, null, "mt6991_39", zOptBoolean, str3, str4, str5, str6, str7, str8, optionalNvramGzInfoInspectOptionalNvramGz != null ? optionalNvramGzInfoInspectOptionalNvramGz.file : null, optionalNvramGzInfoInspectOptionalNvramGz != null ? optionalNvramGzInfoInspectOptionalNvramGz.gzSha256 : null, optionalNvramGzInfoInspectOptionalNvramGz != null ? Long.valueOf(optionalNvramGzInfoInspectOptionalNvramGz.gzBytes) : null, optionalNvramGzInfoInspectOptionalNvramGz != null ? optionalNvramGzInfoInspectOptionalNvramGz.rawSha256 : null, optionalNvramGzInfoInspectOptionalNvramGz != null ? optionalNvramGzInfoInspectOptionalNvramGz.rawBytes : null, null, null, -268402816);
    }

    public static final Pair prepareStage2PreMintPayload$readArchive(File file, JSONObject jSONObject, Base64.Encoder encoder, String str, int i, int i2, String str2) throws IOException {
        String strOptString;
        File file2 = new File(file, str);
        if (Files.isRegularFile(file2.toPath(), LinkOption.NOFOLLOW_LINKS)) {
            long j = i;
            long length = file2.length();
            if (1 <= length && length <= j) {
                byte[] bytes = FilesKt.readBytes(file2);
                validateCompressedArchive(bytes, "VIVO_SM31_BACKUP_INVALID", i2);
                String strSha256 = RomProfileKt.sha256(bytes);
                if (jSONObject == null || (strOptString = jSONObject.optString(str2)) == null || StringsKt.isBlank(strOptString) || strOptString.equals("null")) {
                    strOptString = null;
                }
                if (strOptString == null || strOptString.equals(strSha256)) {
                    return new Pair(encoder.encodeToString(bytes), strSha256);
                }
                Util$$ExternalSyntheticLambda2.m$1((Object) "VIVO_SM31_BACKUP_HASH_MISMATCH: ".concat(str));
                return null;
            }
        }
        Util$$ExternalSyntheticLambda2.m$1((Object) "VIVO_SM31_BACKUP_INVALID: missing or out-of-range ".concat(str));
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:110:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:125:0x0226  */
    /* JADX WARN: Code duplicated, block: B:126:0x0228  */
    /* JADX WARN: Code duplicated, block: B:133:0x023d  */
    /* JADX WARN: Code duplicated, block: B:155:0x0282  */
    /* JADX WARN: Code duplicated, block: B:158:0x029c  */
    /* JADX WARN: Code duplicated, block: B:15:0x0053  */
    /* JADX WARN: Code duplicated, block: B:160:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:173:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:17:0x0068  */
    /* JADX WARN: Code duplicated, block: B:192:0x031d  */
    /* JADX WARN: Code duplicated, block: B:196:0x032c  */
    /* JADX WARN: Code duplicated, block: B:199:0x0367  */
    /* JADX WARN: Code duplicated, block: B:200:0x036b  */
    /* JADX WARN: Code duplicated, block: B:203:0x0373  */
    /* JADX WARN: Code duplicated, block: B:22:0x0077  */
    /* JADX WARN: Code duplicated, block: B:231:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:233:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:234:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:236:0x03ce A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:241:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:247:0x0401  */
    /* JADX WARN: Code duplicated, block: B:24:0x007a  */
    /* JADX WARN: Code duplicated, block: B:251:0x0416  */
    /* JADX WARN: Code duplicated, block: B:258:0x042b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0081  */
    /* JADX WARN: Code duplicated, block: B:260:0x042f  */
    /* JADX WARN: Code duplicated, block: B:266:0x043e  */
    /* JADX WARN: Code duplicated, block: B:277:0x0469  */
    /* JADX WARN: Code duplicated, block: B:301:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:305:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ba  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v21, types: [java.lang.CharSequence, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r11v30 */
    /* JADX WARN: Type inference failed for: r11v32 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v8, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r24v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r25v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r26v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r27v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r29v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r31v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r32v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v11, types: [kotlin.collections.builders.MapBuilder] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r40v0 */
    /* JADX WARN: Type inference failed for: r40v1, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r40v2 */
    /* JADX WARN: Type inference failed for: r41v0 */
    /* JADX WARN: Type inference failed for: r41v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r41v2 */
    /* JADX WARN: Type inference failed for: r42v0 */
    /* JADX WARN: Type inference failed for: r42v1, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r42v2 */
    /* JADX WARN: Type inference failed for: r43v0 */
    /* JADX WARN: Type inference failed for: r43v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r43v2 */
    /* JADX WARN: Type inference failed for: r44v0 */
    /* JADX WARN: Type inference failed for: r44v1, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r44v2 */
    /* JADX WARN: Type inference failed for: r45v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r45v2 */
    /* JADX WARN: Type inference failed for: r45v3 */
    /* JADX WARN: Type inference failed for: r46v0 */
    /* JADX WARN: Type inference failed for: r46v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r46v2 */
    /* JADX WARN: Type inference failed for: r51v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    public static VivoNvBackupDump prepareUploadPayload(File file, VivoReservedSpec vivoReservedSpec, String str, boolean z, String str2) throws JSONException, IOException {
        File file2;
        long length;
        JSONObject jSONObject;
        VivoNvBackupDump vivoNvBackupDump;
        byte[] bytes;
        String strSha256;
        String strEncodeToString;
        File file3;
        Object objEncodeToString;
        Object objSha256;
        File file4;
        Object obj;
        Object obj2;
        Object objEncodeToString2;
        Object objSha257;
        File file5;
        File file6;
        boolean zNotExists;
        ?? r13;
        String str3;
        ?? r6;
        String strOptString;
        int i;
        long length2;
        long length3;
        byte[] bytes2;
        Object objSha258;
        Object obj3;
        Object obj4;
        Object obj5;
        Object objEncodeToString3;
        Object obj6;
        String strOptString2;
        ?? r3;
        byte[] bArrCompressZlib;
        int length4;
        Object obj7;
        boolean zOptBoolean;
        Object obj8;
        ?? r46;
        ?? EncodeToString;
        Object obj9;
        Object obj10;
        Object obj11;
        String strOptString3;
        String strOptString4;
        long length5;
        byte[] bytes3;
        Object obj12;
        String strOptString5;
        long length6;
        byte[] bytes4;
        ?? OptString;
        String strOptString6;
        LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
        int i2 = vivoReservedSpec.oemOffset;
        file.getClass();
        File file7 = new File(file, "vivo-reserved.bin");
        File file8 = new File(file, "vivo-local.prop.bak");
        if (Files.isRegularFile(file7.toPath(), linkOption)) {
            long j = ((long) i2) + ((long) vivoReservedSpec.verifySize);
            long length7 = file7.length();
            if (j <= length7 && length7 < 16777217) {
                String string = StringsKt.trim(str).toString();
                long j2 = 1;
                if (string == null) {
                    file2 = new File(file, "vivo-backup-dump.json");
                    if (Files.isRegularFile(file2.toPath(), linkOption)) {
                        length = file2.length();
                        if (1 <= length || length >= 16385) {
                            file2 = null;
                        }
                    } else {
                        file2 = null;
                    }
                    if (file2 != null) {
                        string = ErrorCode$EnumUnboxingLocalUtility.m(file2, Charsets.UTF_8);
                    } else {
                        string = null;
                    }
                } else {
                    if (string.length() <= 0) {
                        string = null;
                    }
                    if (string == null) {
                        file2 = new File(file, "vivo-backup-dump.json");
                        if (Files.isRegularFile(file2.toPath(), linkOption)) {
                            length = file2.length();
                            if (1 <= length) {
                                file2 = null;
                            } else {
                                file2 = null;
                            }
                        } else {
                            file2 = null;
                        }
                        if (file2 != null) {
                            string = ErrorCode$EnumUnboxingLocalUtility.m(file2, Charsets.UTF_8);
                        } else {
                            string = null;
                        }
                    }
                }
                if (string != null) {
                    Iterator it = StringsKt.lineSequence(string).iterator();
                    Object obj13 = null;
                    while (true) {
                        LinesIterator linesIterator = (LinesIterator) it;
                        if (!linesIterator.hasNext()) {
                            break;
                        }
                        Object next = linesIterator.next();
                        if (StringsKt__StringsJVMKt.startsWith(StringsKt.trim((String) next).toString(), "{", false)) {
                            obj13 = next;
                        }
                    }
                    String str4 = (String) obj13;
                    if (str4 != null) {
                        jSONObject = new JSONObject(str4);
                    } else {
                        jSONObject = null;
                    }
                } else {
                    jSONObject = null;
                }
                boolean z2 = jSONObject != null && jSONObject.optBoolean("origPreloadAbsent", false);
                byte[] bytes5 = FilesKt.readBytes(file7);
                if (!reservedHeaderMatches(bytes5, vivoReservedSpec)) {
                    TuplesKt.checkRadix(16);
                    String string2 = Integer.toString(i2, 16);
                    string2.getClass();
                    Util$$ExternalSyntheticLambda2.m$1((Object) "VIVO_RESERVED_HEADER_INVALID: prefix mismatch at 0x".concat(string2));
                    return null;
                }
                String strSha257 = RomProfileKt.sha256(bytes5);
                Base64.Encoder encoder = Base64.getEncoder();
                if (!z2) {
                    vivoNvBackupDump = null;
                    if (Files.isRegularFile(file8.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                        long length8 = file8.length();
                        if (1 <= length8 && length8 < 65537) {
                            bytes = FilesKt.readBytes(file8);
                            strSha256 = RomProfileKt.sha256(bytes);
                            strEncodeToString = encoder.encodeToString(bytes);
                            strEncodeToString.getClass();
                        }
                    }
                    Util$$ExternalSyntheticLambda2.m("VIVO_LOCAL_PROP_INVALID: missing or out-of-range vivo-local.prop.bak");
                    return null;
                }
                Path path = file8.toPath();
                LinkOption linkOption2 = LinkOption.NOFOLLOW_LINKS;
                vivoNvBackupDump = null;
                if (!Files.notExists(path, linkOption2) && (!Files.isRegularFile(path, linkOption2) || file8.length() != 0)) {
                    Util$$ExternalSyntheticLambda2.m("VIVO_LOCAL_PROP_INVALID: expected absent or empty vivo-local.prop.bak when origPreloadAbsent=true");
                    return null;
                }
                bytes = new byte[0];
                strSha256 = "e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855";
                strEncodeToString = "";
                String str5 = strEncodeToString;
                if (jSONObject != null) {
                    if (jSONObject.has("reservedSha256") && !jSONObject.isNull("reservedSha256") && !Intrinsics.areEqual(jSONObject.getString("reservedSha256"), strSha257)) {
                        Util$$ExternalSyntheticLambda2.m("VIVO_RESERVED_HASH_MISMATCH");
                        return vivoNvBackupDump;
                    }
                    if (jSONObject.has("reservedBytes") && !jSONObject.isNull("reservedBytes")) {
                        if (jSONObject.getLong("reservedBytes") != bytes5.length) {
                            Util$$ExternalSyntheticLambda2.m("VIVO_RESERVED_INVALID");
                            return vivoNvBackupDump;
                        }
                    }
                    if (jSONObject.has("localPropSha256") && !jSONObject.isNull("localPropSha256") && !Intrinsics.areEqual(jSONObject.getString("localPropSha256"), strSha256)) {
                        Util$$ExternalSyntheticLambda2.m("VIVO_LOCAL_PROP_HASH_MISMATCH");
                        return vivoNvBackupDump;
                    }
                    if (jSONObject.has("localPropBytes") && !jSONObject.isNull("localPropBytes")) {
                        if (jSONObject.getLong("localPropBytes") != bytes.length) {
                            Util$$ExternalSyntheticLambda2.m("VIVO_LOCAL_PROP_INVALID");
                            return vivoNvBackupDump;
                        }
                    }
                    file3 = new File(file, "vivo-preload-common.prop.bak");
                    if (!Files.notExists(file3.toPath(), linkOption)) {
                        if (Files.isRegularFile(file3.toPath(), linkOption)) {
                            length6 = file3.length();
                            if (j2 <= length6 && length6 < 65537) {
                                bytes4 = FilesKt.readBytes(file3);
                                objSha256 = RomProfileKt.sha256(bytes4);
                                if (jSONObject == null && (strOptString6 = jSONObject.optString("preloadCommonPropSha256")) != null) {
                                    if (StringsKt.isBlank(strOptString6) || strOptString6.equals("null")) {
                                        OptString = strOptString6;
                                        OptString = vivoNvBackupDump;
                                    }
                                    if (OptString == 0) {
                                        if (jSONObject != null) {
                                            OptString = vivoNvBackupDump;
                                        } else {
                                            OptString = vivoNvBackupDump;
                                        }
                                    }
                                } else if (jSONObject != null || (OptString = jSONObject.optString("preloadCommonSha256")) == 0 || StringsKt.isBlank(OptString) || OptString.equals("null")) {
                                    OptString = vivoNvBackupDump;
                                }
                                if (OptString == 0 && !OptString.equals(objSha256)) {
                                    Util$$ExternalSyntheticLambda2.m("VIVO_PRELOAD_COMMON_HASH_MISMATCH");
                                    return vivoNvBackupDump;
                                }
                                if (jSONObject == null && jSONObject.has("preloadCommonPropBytes") && !jSONObject.isNull("preloadCommonPropBytes") && jSONObject.optLong("preloadCommonPropBytes", -1L) > 0 && jSONObject.getLong("preloadCommonPropBytes") != bytes4.length) {
                                    Util$$ExternalSyntheticLambda2.m("VIVO_PRELOAD_COMMON_INVALID");
                                    return vivoNvBackupDump;
                                }
                                objEncodeToString = encoder.encodeToString(bytes4);
                            }
                        }
                        Util$$ExternalSyntheticLambda2.m("VIVO_PRELOAD_COMMON_INVALID: out-of-range vivo-preload-common.prop.bak");
                        return vivoNvBackupDump;
                    }
                    objEncodeToString = vivoNvBackupDump;
                    objSha256 = objEncodeToString;
                    file4 = new File(file, "vivo-cn-preload-meta.tgz");
                    if (!Files.notExists(file4.toPath(), linkOption)) {
                        if (Files.isRegularFile(file4.toPath(), linkOption)) {
                            length5 = file4.length();
                            if (j2 <= length5 && length5 < 1048577) {
                                bytes3 = FilesKt.readBytes(file4);
                                validateCompressedArchive(bytes3, "VIVO_CN_PRELOAD_META_INVALID", 8388608);
                                objSha257 = RomProfileKt.sha256(bytes3);
                                if (jSONObject != null || (strOptString5 = jSONObject.optString("cnPreloadMetaSha256")) == null || StringsKt.isBlank(strOptString5) || strOptString5.equals("null")) {
                                    obj12 = strOptString5;
                                    obj12 = vivoNvBackupDump;
                                }
                                if (obj12 == null && !obj12.equals(objSha257)) {
                                    Util$$ExternalSyntheticLambda2.m("VIVO_CN_PRELOAD_META_HASH_MISMATCH");
                                    return vivoNvBackupDump;
                                }
                                if (jSONObject == null && jSONObject.has("cnPreloadMetaBytes") && !jSONObject.isNull("cnPreloadMetaBytes")) {
                                    obj = objEncodeToString;
                                    obj2 = objSha256;
                                    if (jSONObject.optLong("cnPreloadMetaBytes", -1L) > 0 && jSONObject.getLong("cnPreloadMetaBytes") != bytes3.length) {
                                        Util$$ExternalSyntheticLambda2.m("VIVO_CN_PRELOAD_META_INVALID");
                                        return vivoNvBackupDump;
                                    }
                                } else {
                                    obj = objEncodeToString;
                                    obj2 = objSha256;
                                }
                                objEncodeToString2 = encoder.encodeToString(bytes3);
                            }
                        }
                        Util$$ExternalSyntheticLambda2.m("VIVO_CN_PRELOAD_META_INVALID: out-of-range vivo-cn-preload-meta.tgz");
                        return vivoNvBackupDump;
                    }
                    obj = objEncodeToString;
                    obj2 = objSha256;
                    objEncodeToString2 = vivoNvBackupDump;
                    objSha257 = objEncodeToString2;
                    file5 = new File(file, "vivo-calibrat19.tgz");
                    file6 = new File(file, "vivo-calibrat19-manifest.json");
                    zNotExists = Files.notExists(file5.toPath(), linkOption);
                    boolean zNotExists2 = Files.notExists(file6.toPath(), linkOption);
                    r13 = DYNAMIC_39_MODES;
                    if (r13.contains(str2)) {
                        str3 = strSha256;
                        r6 = str2;
                    } else {
                        if (!z || str2.equals("calibrat19")) {
                            str3 = strSha256;
                        } else if (zNotExists && zNotExists2) {
                            str3 = strSha256;
                            r6 = "none";
                        } else {
                            str3 = strSha256;
                            if (jSONObject != null && (strOptString = jSONObject.optString("calibratMode")) != null) {
                                if (!strOptString.equals("calibrat19") && !r13.contains(strOptString)) {
                                    r6 = strOptString;
                                    r6 = strOptString;
                                    r6 = vivoNvBackupDump;
                                }
                                if (r6 == 0) {
                                }
                            }
                        }
                        r6 = "calibrat19";
                    }
                    if ((!z || r13.contains(r6) || str2.equals("calibrat19")) && (zNotExists || zNotExists2)) {
                        Util$$ExternalSyntheticLambda2.m("VIVO_CALIBRAT19_REQUIRED: missing vivo-calibrat19.tgz or vivo-calibrat19-manifest.json");
                        return vivoNvBackupDump;
                    }
                    if (zNotExists || !zNotExists2) {
                        if (r13.contains(r6)) {
                            i = 2097152;
                        } else {
                            i = 1048576;
                        }
                        if (!zNotExists && !zNotExists2 && Files.isRegularFile(file5.toPath(), linkOption)) {
                            long j3 = i;
                            length2 = file5.length();
                            if (j2 <= length2 && length2 <= j3 && Files.isRegularFile(file6.toPath(), linkOption)) {
                                length3 = file6.length();
                                if (j2 <= length3 && length3 < 65537) {
                                    bytes2 = FilesKt.readBytes(file5);
                                    validateCompressedArchive(bytes2, "VIVO_CALIBRAT19_INVALID", 8388608);
                                    objSha258 = RomProfileKt.sha256(bytes2);
                                    if (jSONObject != null || (strOptString2 = jSONObject.optString("calibrat19Sha256")) == null || StringsKt.isBlank(strOptString2) || strOptString2.equals("null")) {
                                        obj3 = strOptString2;
                                        obj3 = vivoNvBackupDump;
                                    }
                                    if (obj3 == null && !obj3.equals(objSha258)) {
                                        Util$$ExternalSyntheticLambda2.m("VIVO_CALIBRAT19_HASH_MISMATCH");
                                        return vivoNvBackupDump;
                                    }
                                    if (jSONObject == null && jSONObject.has("calibrat19Bytes") && !jSONObject.isNull("calibrat19Bytes")) {
                                        obj4 = objEncodeToString2;
                                        obj5 = objSha258;
                                        if (jSONObject.optLong("calibrat19Bytes", -1L) > 0 && jSONObject.getLong("calibrat19Bytes") != bytes2.length) {
                                            Util$$ExternalSyntheticLambda2.m("VIVO_CALIBRAT19_INVALID");
                                            return vivoNvBackupDump;
                                        }
                                    } else {
                                        obj4 = objEncodeToString2;
                                        obj5 = objSha258;
                                    }
                                    MapBuilder calibratManifest = parseCalibratManifest(FilesKt.readText(file6, Charsets.UTF_8), r6);
                                    objEncodeToString3 = encoder.encodeToString(bytes2);
                                    obj6 = obj5;
                                    r3 = calibratManifest;
                                }
                            }
                        }
                        Util$$ExternalSyntheticLambda2.m("VIVO_CALIBRAT19_INVALID: incomplete or out-of-range CALIBRAT backup files");
                        return vivoNvBackupDump;
                    }
                    obj4 = objEncodeToString2;
                    objEncodeToString3 = vivoNvBackupDump;
                    Object obj14 = objEncodeToString3;
                    obj6 = obj14;
                    r3 = obj14;
                    bArrCompressZlib = compressZlib(bytes5);
                    length4 = bArrCompressZlib.length;
                    if (1 <= length4 || length4 >= 524289) {
                        Util$$ExternalSyntheticLambda2.m$1((Object) ObjectListKt$$ExternalSyntheticOutline0.m("VIVO_RESERVED_INVALID: compressed size ", bArrCompressZlib.length, " exceeds cap 524288"));
                        return vivoNvBackupDump;
                    }
                    if (jSONObject == null || (strOptString4 = jSONObject.optString("bkdzjFactoryCnOem")) == null || StringsKt.isBlank(strOptString4) || strOptString4.equals("null")) {
                        obj7 = strOptString4;
                        obj7 = vivoNvBackupDump;
                    }
                    if (jSONObject != null) {
                        ?? r14 = (!jSONObject.has("ea56Present") || jSONObject.isNull("ea56Present")) ? vivoNvBackupDump : jSONObject;
                        if (r14 != 0) {
                            zOptBoolean = r14.optBoolean("ea56Present");
                        } else if (r3 == 0) {
                            zOptBoolean = false;
                        } else {
                            zOptBoolean = false;
                        }
                    } else if (r3 == 0 && r3.containsKey("EA56_001")) {
                        zOptBoolean = true;
                    } else {
                        zOptBoolean = false;
                    }
                    OptionalNvramGzInfo optionalNvramGzInfoInspectOptionalNvramGz = inspectOptionalNvramGz(file, jSONObject);
                    ?? r51 = objEncodeToString3;
                    File file9 = new File(file, "vivo-nv-allfile.tgz");
                    if (!Files.notExists(file9.toPath(), linkOption)) {
                        if (Files.isRegularFile(file9.toPath(), linkOption)) {
                            long length9 = file9.length();
                            if (j2 <= length9 && length9 < 6291457) {
                                byte[] bytes6 = FilesKt.readBytes(file9);
                                validateCompressedArchive(bytes6, "VIVO_NV_ALLFILE_INVALID", 33554432);
                                String strSha258 = RomProfileKt.sha256(bytes6);
                                if (jSONObject == null || (strOptString3 = jSONObject.optString("nvAllFileSha256")) == null || StringsKt.isBlank(strOptString3) || strOptString3.equals("null")) {
                                    obj9 = strOptString3;
                                    obj9 = vivoNvBackupDump;
                                }
                                if (obj9 != null && !obj9.equals(strSha258)) {
                                    Util$$ExternalSyntheticLambda2.m("VIVO_NV_ALLFILE_HASH_MISMATCH");
                                    return vivoNvBackupDump;
                                }
                                if (jSONObject == null || !jSONObject.has("nvAllFileBytes") || jSONObject.isNull("nvAllFileBytes")) {
                                    obj10 = obj6;
                                } else {
                                    obj11 = obj6;
                                    if (jSONObject.optLong("nvAllFileBytes", -1L) <= 0) {
                                        obj10 = obj11;
                                    } else if (jSONObject.getLong("nvAllFileBytes") != bytes6.length) {
                                        obj10 = obj11;
                                        Util$$ExternalSyntheticLambda2.m("VIVO_NV_ALLFILE_INVALID");
                                        return vivoNvBackupDump;
                                    }
                                }
                                obj10 = obj11;
                                r46 = strSha258;
                                EncodeToString = encoder.encodeToString(bytes6);
                                obj8 = obj10;
                            }
                        }
                        Util$$ExternalSyntheticLambda2.m("VIVO_NV_ALLFILE_INVALID: out-of-range vivo-nv-allfile.tgz");
                        return vivoNvBackupDump;
                    }
                    obj8 = obj6;
                    VivoNvBackupDump vivoNvBackupDump2 = vivoNvBackupDump;
                    r46 = vivoNvBackupDump2;
                    EncodeToString = vivoNvBackupDump2;
                    ?? r27 = objSha257;
                    long length10 = bytes5.length;
                    String strEncodeToString2 = encoder.encodeToString(bArrCompressZlib);
                    strEncodeToString2.getClass();
                    return new VivoNvBackupDump(strSha257, length10, strEncodeToString2, str3, bytes.length, str5, z2, obj, obj2, obj4, r27, r51, obj8, r3, obj7, r6, zOptBoolean, null, null, null, null, null, null, optionalNvramGzInfoInspectOptionalNvramGz != null ? optionalNvramGzInfoInspectOptionalNvramGz.file : vivoNvBackupDump, optionalNvramGzInfoInspectOptionalNvramGz != null ? optionalNvramGzInfoInspectOptionalNvramGz.gzSha256 : vivoNvBackupDump, optionalNvramGzInfoInspectOptionalNvramGz != null ? Long.valueOf(optionalNvramGzInfoInspectOptionalNvramGz.gzBytes) : vivoNvBackupDump, optionalNvramGzInfoInspectOptionalNvramGz != null ? optionalNvramGzInfoInspectOptionalNvramGz.rawSha256 : vivoNvBackupDump, optionalNvramGzInfoInspectOptionalNvramGz != null ? optionalNvramGzInfoInspectOptionalNvramGz.rawBytes : vivoNvBackupDump, EncodeToString, r46, -1065484288);
                }
                j2 = 1;
                file3 = new File(file, "vivo-preload-common.prop.bak");
                if (!Files.notExists(file3.toPath(), linkOption)) {
                    if (Files.isRegularFile(file3.toPath(), linkOption)) {
                        length6 = file3.length();
                        if (j2 <= length6) {
                            bytes4 = FilesKt.readBytes(file3);
                            objSha256 = RomProfileKt.sha256(bytes4);
                            if (jSONObject == null) {
                                if (jSONObject != null) {
                                    OptString = vivoNvBackupDump;
                                } else {
                                    OptString = vivoNvBackupDump;
                                }
                            } else if (jSONObject != null) {
                                OptString = vivoNvBackupDump;
                            } else {
                                OptString = vivoNvBackupDump;
                            }
                            if (OptString == 0) {
                            }
                            if (jSONObject == null) {
                            }
                            objEncodeToString = encoder.encodeToString(bytes4);
                        }
                    }
                    Util$$ExternalSyntheticLambda2.m("VIVO_PRELOAD_COMMON_INVALID: out-of-range vivo-preload-common.prop.bak");
                    return vivoNvBackupDump;
                }
                objEncodeToString = vivoNvBackupDump;
                objSha256 = objEncodeToString;
                file4 = new File(file, "vivo-cn-preload-meta.tgz");
                if (!Files.notExists(file4.toPath(), linkOption)) {
                    if (Files.isRegularFile(file4.toPath(), linkOption)) {
                        length5 = file4.length();
                        if (j2 <= length5) {
                            bytes3 = FilesKt.readBytes(file4);
                            validateCompressedArchive(bytes3, "VIVO_CN_PRELOAD_META_INVALID", 8388608);
                            objSha257 = RomProfileKt.sha256(bytes3);
                            if (jSONObject != null) {
                                obj12 = strOptString5;
                                obj12 = vivoNvBackupDump;
                            } else {
                                obj12 = strOptString5;
                                obj12 = vivoNvBackupDump;
                            }
                            if (obj12 == null) {
                            }
                            if (jSONObject == null) {
                                obj = objEncodeToString;
                                obj2 = objSha256;
                            } else {
                                obj = objEncodeToString;
                                obj2 = objSha256;
                            }
                            objEncodeToString2 = encoder.encodeToString(bytes3);
                        }
                    }
                    Util$$ExternalSyntheticLambda2.m("VIVO_CN_PRELOAD_META_INVALID: out-of-range vivo-cn-preload-meta.tgz");
                    return vivoNvBackupDump;
                }
                obj = objEncodeToString;
                obj2 = objSha256;
                objEncodeToString2 = vivoNvBackupDump;
                objSha257 = objEncodeToString2;
                file5 = new File(file, "vivo-calibrat19.tgz");
                file6 = new File(file, "vivo-calibrat19-manifest.json");
                zNotExists = Files.notExists(file5.toPath(), linkOption);
                boolean zNotExists3 = Files.notExists(file6.toPath(), linkOption);
                r13 = DYNAMIC_39_MODES;
                if (r13.contains(str2)) {
                    str3 = strSha256;
                    r6 = str2;
                } else if (z) {
                    str3 = strSha256;
                    r6 = "calibrat19";
                } else {
                    str3 = strSha256;
                    r6 = "calibrat19";
                }
                if (z) {
                    Util$$ExternalSyntheticLambda2.m("VIVO_CALIBRAT19_REQUIRED: missing vivo-calibrat19.tgz or vivo-calibrat19-manifest.json");
                    return vivoNvBackupDump;
                }
                Util$$ExternalSyntheticLambda2.m("VIVO_CALIBRAT19_REQUIRED: missing vivo-calibrat19.tgz or vivo-calibrat19-manifest.json");
                return vivoNvBackupDump;
                if (zNotExists) {
                    if (r13.contains(r6)) {
                        i = 2097152;
                    } else {
                        i = 1048576;
                    }
                    if (!zNotExists) {
                        long j4 = i;
                        length2 = file5.length();
                        if (j2 <= length2) {
                            length3 = file6.length();
                            if (j2 <= length3) {
                                bytes2 = FilesKt.readBytes(file5);
                                validateCompressedArchive(bytes2, "VIVO_CALIBRAT19_INVALID", 8388608);
                                objSha258 = RomProfileKt.sha256(bytes2);
                                if (jSONObject != null) {
                                    obj3 = strOptString2;
                                    obj3 = vivoNvBackupDump;
                                } else {
                                    obj3 = strOptString2;
                                    obj3 = vivoNvBackupDump;
                                }
                                if (obj3 == null) {
                                }
                                if (jSONObject == null) {
                                    obj4 = objEncodeToString2;
                                    obj5 = objSha258;
                                } else {
                                    obj4 = objEncodeToString2;
                                    obj5 = objSha258;
                                }
                                MapBuilder calibratManifest2 = parseCalibratManifest(FilesKt.readText(file6, Charsets.UTF_8), r6);
                                objEncodeToString3 = encoder.encodeToString(bytes2);
                                obj6 = obj5;
                                r3 = calibratManifest2;
                            }
                        }
                    }
                    Util$$ExternalSyntheticLambda2.m("VIVO_CALIBRAT19_INVALID: incomplete or out-of-range CALIBRAT backup files");
                    return vivoNvBackupDump;
                }
                if (r13.contains(r6)) {
                    i = 2097152;
                } else {
                    i = 1048576;
                }
                if (!zNotExists) {
                    long j5 = i;
                    length2 = file5.length();
                    if (j2 <= length2) {
                        length3 = file6.length();
                        if (j2 <= length3) {
                            bytes2 = FilesKt.readBytes(file5);
                            validateCompressedArchive(bytes2, "VIVO_CALIBRAT19_INVALID", 8388608);
                            objSha258 = RomProfileKt.sha256(bytes2);
                            if (jSONObject != null) {
                                obj3 = strOptString2;
                                obj3 = vivoNvBackupDump;
                            } else {
                                obj3 = strOptString2;
                                obj3 = vivoNvBackupDump;
                            }
                            if (obj3 == null) {
                            }
                            if (jSONObject == null) {
                                obj4 = objEncodeToString2;
                                obj5 = objSha258;
                            } else {
                                obj4 = objEncodeToString2;
                                obj5 = objSha258;
                            }
                            MapBuilder calibratManifest3 = parseCalibratManifest(FilesKt.readText(file6, Charsets.UTF_8), r6);
                            objEncodeToString3 = encoder.encodeToString(bytes2);
                            obj6 = obj5;
                            r3 = calibratManifest3;
                        }
                    }
                }
                Util$$ExternalSyntheticLambda2.m("VIVO_CALIBRAT19_INVALID: incomplete or out-of-range CALIBRAT backup files");
                return vivoNvBackupDump;
                bArrCompressZlib = compressZlib(bytes5);
                length4 = bArrCompressZlib.length;
                if (1 <= length4) {
                }
                Util$$ExternalSyntheticLambda2.m$1((Object) ObjectListKt$$ExternalSyntheticOutline0.m("VIVO_RESERVED_INVALID: compressed size ", bArrCompressZlib.length, " exceeds cap 524288"));
                return vivoNvBackupDump;
            }
        }
        Util$$ExternalSyntheticLambda2.m("VIVO_RESERVED_INVALID: missing or out-of-range vivo-reserved.bin");
        return null;
    }

    public static void purgeRawDumps(File file) {
        file.getClass();
        Iterator it = UnsignedKt.listOf((Object[]) new String[]{"vivo-reserved.bin", "vivo-local.prop.bak", "vivo-preload-common.prop.bak", "vivo-cn-preload-meta.tgz", "vivo-calibrat19.tgz", "vivo-calibrat19-manifest.json", "vivo-sm31-protect_f_md.tgz", "vivo-sm31-protect_s_md.tgz", "vivo-sm31-nvdata_md.tgz", "vivo-nvram.img.gz", "vivo-nv-allfile.tgz", "vivo-nvram.img", "vivo-sm31-backup.json", "vivo-rf-backup.json", "SM31_000_minted.bin", "reserved.bin", "local.prop", "vivo-backup-dump.json"}).iterator();
        while (it.hasNext()) {
            try {
                try {
                    Files.deleteIfExists(new File(file, (String) it.next()).toPath());
                } catch (Throwable th) {
                    th = th;
                    ResultKt.createFailure(th);
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        try {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    String name = file2.getName();
                    name.getClass();
                    if ((StringsKt__StringsJVMKt.startsWith(name, "vivo-sm31-", false) && StringsKt__StringsJVMKt.endsWith(name, ".tgz", false)) || StringsKt__StringsJVMKt.startsWith(name, "protect_f_md", false) || StringsKt__StringsJVMKt.startsWith(name, "protect_s_md", false) || StringsKt__StringsJVMKt.startsWith(name, "nvdata_md", false)) {
                        Files.deleteIfExists(file2.toPath());
                    }
                }
            }
        } catch (Throwable th3) {
            ResultKt.createFailure(th3);
        }
    }

    public static void purgeRestoredStaging(File file) {
        file.getClass();
        Iterator it = UnsignedKt.listOf((Object[]) new String[]{"vivo-calibrat19-restore.tgz", "vivo-calibrat-orig.tgz", "vivo-cn-preload-meta.tgz", "vivo-preload-common.prop.bak", "vivo-calibrat19-manifest.json", "vivo-rf-request.json", "verified-boms.wire", "verified-boms.sig", "signed-recipe.wire", "signed-recipe.sig", "signed-probe.wire", "signed-probe.sig", "vivo-rf-nt00-origin.txt", "vivo-rf-autotune-report.json", "vivo-rf-diag-report.json", "vivo-rf-recipe-verify.json", "vivo-rf-probe-results.json"}).iterator();
        while (it.hasNext()) {
            try {
                try {
                    File file2 = new File(file, (String) it.next());
                    if (Files.exists(file2.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                        Files.deleteIfExists(file2.toPath());
                    }
                } catch (Throwable th) {
                    th = th;
                    ResultKt.createFailure(th);
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public static VivoSessionLicenseProof readSessionLicenseProof(File file) {
        file.getClass();
        File file2 = new File(file, "license.wire");
        File file3 = new File(file, "license.sig");
        Path path = file2.toPath();
        LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
        if (Files.isRegularFile(path, linkOption)) {
            long length = file2.length();
            if (1 <= length && length < 2048) {
                if (!Files.isRegularFile(file3.toPath(), linkOption) || file3.length() != 256) {
                    Util$$ExternalSyntheticLambda2.m("VIVO_NV_BACKUP_REQUIRED: missing or invalid session license signature");
                    return null;
                }
                String str = new String(FilesKt.readBytes(file2), Charsets.UTF_8);
                validateSessionLicenseWire(str);
                String strEncodeToString = Base64.getEncoder().encodeToString(FilesKt.readBytes(file3));
                strEncodeToString.getClass();
                VivoSessionLicenseProof vivoSessionLicenseProof = new VivoSessionLicenseProof();
                vivoSessionLicenseProof.wire = str;
                vivoSessionLicenseProof.signatureB64 = strEncodeToString;
                VarHandle.storeStoreFence();
                return vivoSessionLicenseProof;
            }
        }
        Util$$ExternalSyntheticLambda2.m("VIVO_NV_BACKUP_REQUIRED: missing session license wire");
        return null;
    }

    public static boolean reservedHeaderMatches(byte[] bArr, VivoReservedSpec vivoReservedSpec) {
        IntProgressionIterator intProgressionIterator;
        List<String> list = vivoReservedSpec.expectedPrefixes;
        int i = vivoReservedSpec.oemOffset;
        if (!list.isEmpty()) {
            for (String str : list) {
                if (str.length() + i <= bArr.length && new String(bArr, i, str.length(), Charsets.US_ASCII).equals(str)) {
                    return true;
                }
            }
        }
        if (vivoReservedSpec.allowAllZeroOem && i + 64 <= bArr.length) {
            Iterable iterableUntil = UnsignedKt.until(0, 64);
            if ((iterableUntil instanceof Collection) && ((Collection) iterableUntil).isEmpty()) {
                return true;
            }
            Iterator it = iterableUntil.iterator();
            do {
                intProgressionIterator = (IntProgressionIterator) it;
                if (!intProgressionIterator.hasNext) {
                    return true;
                }
            } while (bArr[intProgressionIterator.nextInt() + i] == 0);
        }
        return false;
    }

    public static void stageReceiptAndPurgeRawDumps(File file, VivoNvBackupReceipt vivoNvBackupReceipt, boolean z) {
        file.getClass();
        vivoNvBackupReceipt.getClass();
        String str = vivoNvBackupReceipt.targetOem;
        if (!z) {
            try {
                SimUpgrade simUpgrade = JobStore.Companion;
                Map map = ReversibleFlowSession.BUILTIN_BOM_CAL_PLANS;
                String targetOem = SimUpgrade.readTargetOem(file);
                if (targetOem == null) {
                    SimUpgrade.atomic(new File(file, "vivo_target_oem.txt"), str.concat("\n"));
                } else if (!targetOem.equals(str)) {
                    throw new IllegalArgumentException("VIVO_TARGET_OEM_INVALID: pinned target_oem differs from receipt");
                }
            } catch (Throwable th) {
                purgeRawDumps(file);
                throw th;
            }
        }
        SimUpgrade simUpgrade2 = JobStore.Companion;
        File file2 = new File(file, "vivo_nv_backup.wire");
        byte[] bytes = vivoNvBackupReceipt.wire.getBytes(Charsets.UTF_8);
        bytes.getClass();
        SimUpgrade.atomic(file2, bytes);
        SimUpgrade.atomic(new File(file, "vivo_nv_backup.sig"), vivoNvBackupReceipt.signature);
        JSONObject jSONObjectPut = new JSONObject().put("schema", vivoNvBackupReceipt.receiptVersion).put("backupId", vivoNvBackupReceipt.backupId).put("targetOem", str).put("reservedSha256", vivoNvBackupReceipt.reservedSha256).put("reservedBytes", vivoNvBackupReceipt.reservedBytes).put("localPropSha256", vivoNvBackupReceipt.localPropSha256).put("localPropBytes", vivoNvBackupReceipt.localPropBytes).put("origPreloadAbsent", vivoNvBackupReceipt.origPreloadAbsent).put("issuedAt", vivoNvBackupReceipt.issuedAt).put("expiresAt", vivoNvBackupReceipt.expiresAt);
        String str2 = vivoNvBackupReceipt.preloadCommonSha256;
        if (str2 != null) {
            jSONObjectPut.put("preloadCommonSha256", str2);
        }
        String str3 = vivoNvBackupReceipt.cnPreloadMetaSha256;
        if (str3 != null) {
            jSONObjectPut.put("cnPreloadMetaSha256", str3);
        }
        String str4 = vivoNvBackupReceipt.calibrat19Sha256;
        if (str4 != null) {
            jSONObjectPut.put("calibrat19Sha256", str4);
        }
        String str5 = vivoNvBackupReceipt.protectFMdSha256;
        if (str5 != null) {
            jSONObjectPut.put("protectFMdSha256", str5);
        }
        String str6 = vivoNvBackupReceipt.protectSMdSha256;
        if (str6 != null) {
            jSONObjectPut.put("protectSMdSha256", str6);
        }
        String str7 = vivoNvBackupReceipt.nvdataMdSha256;
        if (str7 != null) {
            jSONObjectPut.put("nvdataMdSha256", str7);
        }
        String str8 = vivoNvBackupReceipt.sm31MintedSha256;
        if (str8 != null) {
            jSONObjectPut.put("sm31MintedSha256", str8);
        }
        SimUpgrade.atomic(new File(file, "vivo-backup-meta.json"), jSONObjectPut + "\n");
        purgeRawDumps(file);
    }

    public static CalibratSource.Vault stageStage1CalibratOrig(File file, VivoRestoredBackup vivoRestoredBackup) throws IOException {
        file.getClass();
        String str = vivoRestoredBackup.calibrat19Sha256;
        String str2 = vivoRestoredBackup.calibrat19ArchiveB64;
        if (str2 == null) {
            Util$$ExternalSyntheticLambda2.m("VIVO_CALIBRAT19_INVALID: missing Stage 1 CALIBRAT archive");
            return null;
        }
        MapBuilder mapBuilder = vivoRestoredBackup.calibrat19Manifest;
        if (mapBuilder == null) {
            Util$$ExternalSyntheticLambda2.m("VIVO_CALIBRAT19_INVALID: missing Stage 1 CALIBRAT manifest");
            return null;
        }
        if (!mapBuilder.isEmpty()) {
            Set setKeySet = mapBuilder.keySet();
            if (!setKeySet.isEmpty()) {
                Iterator it = setKeySet.iterator();
                while (it.hasNext()) {
                    if (MT6991_39_SET.contains((String) it.next())) {
                    }
                }
            }
            byte[] bArrDecode = Base64.getDecoder().decode(str2);
            int length = bArrDecode.length;
            if (1 > length || length >= 2097153) {
                Util$$ExternalSyntheticLambda2.m("VIVO_CALIBRAT19_INVALID: archive size out of bounds");
                return null;
            }
            validateCompressedArchive(bArrDecode, "VIVO_CALIBRAT19_INVALID", 8388608);
            if (str != null && !RomProfileKt.sha256(bArrDecode).equals(str)) {
                Util$$ExternalSyntheticLambda2.m("VIVO_CALIBRAT19_HASH_MISMATCH");
                return null;
            }
            LinkedHashMap linkedHashMapInspectTarGzRegularFiles = inspectTarGzRegularFiles(bArrDecode);
            JSONArray jSONArray = new JSONArray();
            for (String str3 : MT6991_39_FILES) {
                String str4 = (String) mapBuilder.get(str3);
                if (str4 != null) {
                    Pair pair = (Pair) linkedHashMapInspectTarGzRegularFiles.get(str3);
                    if (pair == null) {
                        Util$$ExternalSyntheticLambda2.m(ObjectListKt$$ExternalSyntheticOutline0.m("VIVO_CALIBRAT19_INVALID: archive missing ", str3));
                        return null;
                    }
                    long jLongValue = ((Number) pair.first).longValue();
                    String str5 = (String) pair.second;
                    if (jLongValue <= 0 || !Intrinsics.areEqual(str5, str4)) {
                        Util$$ExternalSyntheticLambda2.m$1((Object) ObjectListKt$$ExternalSyntheticOutline0.m("VIVO_CALIBRAT19_HASH_MISMATCH: tar entry mismatch for ", str3));
                        return null;
                    }
                    jSONArray.put(new JSONObject().put("name", str3).put("bytes", jLongValue).put("sha256", str4));
                }
            }
            if (jSONArray.length() != mapBuilder.size) {
                Util$$ExternalSyntheticLambda2.m("VIVO_CALIBRAT19_INVALID: manifest/tar entry count mismatch");
                return null;
            }
            SimUpgrade simUpgrade = JobStore.Companion;
            SimUpgrade.atomic(new File(file, "vivo-calibrat-orig.tgz"), bArrDecode);
            SimUpgrade.atomic(new File(file, "vivo-calibrat19-manifest.json"), jSONArray + "\n");
            String str6 = vivoRestoredBackup.backupId;
            int i = mapBuilder.size;
            boolean zContainsKey = mapBuilder.containsKey("EA56_001");
            CalibratSource.Vault vault = new CalibratSource.Vault();
            vault.backupId = str6;
            vault.fileCount = i;
            vault.ea56Present = zContainsKey;
            VarHandle.storeStoreFence();
            return vault;
        }
        Util$$ExternalSyntheticLambda2.m("VIVO_CALIBRAT19_INVALID: invalid mt6991_39 manifest keys");
        return null;
    }

    public static void validateCompressedArchive(byte[] bArr, String str, int i) {
        if (bArr.length < 2) {
            Util$$ExternalSyntheticLambda2.m$1((Object) str.concat(": archive too short"));
            return;
        }
        int i2 = 0;
        byte b = bArr[0];
        int i3 = b & 255;
        int i4 = bArr[1] & 255;
        boolean z = i3 == 31 && i4 == 139;
        boolean z2 = (b & 15) == 8 && (i3 >>> 4) <= 7 && ((i3 * PSKKeyManager.MAX_KEY_LENGTH_BYTES) + i4) % 31 == 0;
        if (!z && !z2) {
            Util$$ExternalSyntheticLambda2.m$1((Object) str.concat(": invalid archive header"));
            return;
        }
        try {
            byte[] bArr2 = new byte[16384];
            if (!z) {
                Inflater inflater = new Inflater();
                try {
                    inflater.setInput(bArr);
                    while (!inflater.finished()) {
                        int iInflate = inflater.inflate(bArr2);
                        if (iInflate != 0) {
                            i2 += iInflate;
                            if (i2 > i) {
                                throw new IllegalArgumentException((str + ": archive inflated size exceeds cap").toString());
                            }
                        } else if (inflater.needsInput() || inflater.needsDictionary()) {
                            break;
                            break;
                        }
                    }
                    inflater.end();
                    return;
                } catch (Throwable th) {
                    inflater.end();
                    throw th;
                }
            }
            GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArr));
            do {
                try {
                    int i5 = gZIPInputStream.read(bArr2);
                    if (i5 < 0) {
                        gZIPInputStream.close();
                        return;
                    }
                    i2 += i5;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        ResultKt.closeFinally(gZIPInputStream, th2);
                        throw th3;
                    }
                }
            } while (i2 <= i);
            throw new IllegalArgumentException((str + ": archive inflated size exceeds cap").toString());
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e2) {
            throw new IllegalArgumentException(str.concat(": corrupt compressed archive"), e2);
        }
    }

    public static void validateSessionLicenseProof(VivoSessionLicenseProof vivoSessionLicenseProof) {
        validateSessionLicenseWire(vivoSessionLicenseProof.wire);
        try {
            byte[] bArrDecode = Base64.getDecoder().decode(vivoSessionLicenseProof.signatureB64);
            if (bArrDecode.length == 256) {
                return;
            }
            Util$$ExternalSyntheticLambda2.m$1((Object) ObjectListKt$$ExternalSyntheticOutline0.m("PROOF_INVALID: licenseSigB64 decoded length ", bArrDecode.length, " != 256"));
        } catch (Exception e) {
            throw new IllegalArgumentException("PROOF_INVALID: invalid licenseSigB64", e);
        }
    }

    public static void validateSessionLicenseWire(String str) {
        if (str.length() <= 0 || str.length() >= 2048 || StringsKt.contains$default((CharSequence) str, '\r') || !StringsKt__StringsJVMKt.endsWith(str, "\n", false)) {
            Util$$ExternalSyntheticLambda2.m("PROOF_INVALID: malformed licenseWire");
            return;
        }
        List listSplit$default = StringsKt.split$default(StringsKt.removeSuffix(str, "\n"), new char[]{'\n'});
        if (listSplit$default.size() == 11 && Intrinsics.areEqual(listSplit$default.get(0), "CMT_LICENSE_1")) {
            return;
        }
        Util$$ExternalSyntheticLambda2.m("PROOF_INVALID: expected 11-line CMT_LICENSE_1 wire");
    }

    public static void validateSm31Bin(byte[] bArr) {
        if (bArr.length != 256) {
            Util$$ExternalSyntheticLambda2.m$1((Object) ObjectListKt$$ExternalSyntheticOutline0.m(bArr.length, "VIVO_SM31_INVALID: expected 256 bytes, got "));
            return;
        }
        if (bArr[0] != 76 || bArr[1] != 73 || bArr[2] != 68 || bArr[3] != 0 || bArr[4] != 48 || bArr[5] != 48 || bArr[6] != 48 || bArr[7] != 0) {
            Util$$ExternalSyntheticLambda2.m("VIVO_SM31_INVALID: magic header mismatch");
            return;
        }
        if (validateSm31Bin$le32(8, bArr) != 847) {
            Util$$ExternalSyntheticLambda2.m("VIVO_SM31_INVALID: lid != 0x034F");
            return;
        }
        if (validateSm31Bin$le32(12, bArr) != 1) {
            Util$$ExternalSyntheticLambda2.m("VIVO_SM31_INVALID: tot != 1");
            return;
        }
        if (validateSm31Bin$le32(16, bArr) != 16) {
            Util$$ExternalSyntheticLambda2.m("VIVO_SM31_INVALID: rsz != 16");
            return;
        }
        if (validateSm31Bin$le32(20, bArr) != 278696) {
            Util$$ExternalSyntheticLambda2.m("VIVO_SM31_INVALID: attr != 0x000440A8");
        } else {
            if (validateSm31Bin$le32(24, bArr) != 16384) {
                Util$$ExternalSyntheticLambda2.m("VIVO_SM31_INVALID: catg != 0x4000");
                return;
            }
            validateSm31Bin$checkNonSentinel(bArr, 60, 92, "mac");
            validateSm31Bin$checkNonSentinel(bArr, 128, 160, "encrypted_record");
            validateSm31Bin$checkNonSentinel(bArr, 192, PSKKeyManager.MAX_KEY_LENGTH_BYTES, "signature");
        }
    }

    public static final void validateSm31Bin$checkNonSentinel(byte[] bArr, int i, int i2, String str) {
        boolean z;
        boolean z2;
        IntProgressionIterator intProgressionIterator;
        byte[] bArrCopyOfRange = ArraysKt.copyOfRange(i, i2, bArr);
        int length = bArrCopyOfRange.length;
        boolean z3 = false;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                z = true;
                break;
            } else {
                if (bArrCopyOfRange[i3] != 0) {
                    z = false;
                    break;
                }
                i3++;
            }
        }
        int length2 = bArrCopyOfRange.length;
        int i4 = 0;
        while (true) {
            if (i4 >= length2) {
                z2 = true;
                break;
            } else {
                if (bArrCopyOfRange[i4] != -1) {
                    z2 = false;
                    break;
                }
                i4++;
            }
        }
        if (bArrCopyOfRange.length == 32 && (bArrCopyOfRange[0] & 255) == 239 && (bArrCopyOfRange[1] & 255) == 205) {
            Iterable iterableUntil = UnsignedKt.until(2, 32);
            if (!(iterableUntil instanceof Collection) || !((Collection) iterableUntil).isEmpty()) {
                Iterator it = iterableUntil.iterator();
                do {
                    intProgressionIterator = (IntProgressionIterator) it;
                    if (!intProgressionIterator.hasNext) {
                        z3 = true;
                        break;
                    }
                } while (bArrCopyOfRange[intProgressionIterator.nextInt()] == 0);
            } else {
                z3 = true;
                break;
            }
        }
        if (z || z2 || z3) {
            Util$$ExternalSyntheticLambda2.m$1((Object) "VIVO_SM31_INVALID: sentinel bytes in ".concat(str));
        }
    }

    public static final long validateSm31Bin$le32(int i, byte[] bArr) {
        return ((((long) bArr[i + 3]) & 255) << 24) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16);
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    public static VivoNvBackupReceipt verifyAndParseReceipt(JSONObject jSONObject, byte[] bArr, VivoNvBackupExpectation vivoNvBackupExpectation) {
        VivoNvBackupReceipt vivoNvBackupReceipt;
        int i;
        long j;
        long j2;
        boolean z;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        boolean zMatches;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        if (!jSONObject.optBoolean("ok", false)) {
            Util$$ExternalSyntheticLambda2.m("VIVO_NV_BACKUP_REQUIRED: server response not ok");
            return null;
        }
        String strOptString = jSONObject.optString("backupId");
        strOptString.getClass();
        if (!BACKUP_ID_RE.matches(strOptString)) {
            Util$$ExternalSyntheticLambda2.m("VIVO_NV_BACKUP_REQUIRED: invalid backupId");
            return null;
        }
        String strOptString2 = jSONObject.optString("wire");
        String strOptString3 = jSONObject.optString("signatureB64");
        strOptString2.getClass();
        if (strOptString2.length() <= 0 || strOptString2.length() >= 4096 || StringsKt.contains$default((CharSequence) strOptString2, '\r') || !StringsKt__StringsJVMKt.endsWith(strOptString2, "\n", false)) {
            Util$$ExternalSyntheticLambda2.m("VIVO_NV_BACKUP_REQUIRED: malformed wire");
            return null;
        }
        try {
            byte[] bArrDecode = Base64.getDecoder().decode(strOptString3);
            if (bArrDecode.length != 256) {
                Util$$ExternalSyntheticLambda2.m$1((Object) ObjectListKt$$ExternalSyntheticOutline0.m("VIVO_NV_BACKUP_REQUIRED: signature length ", bArrDecode.length, " != 256"));
                return null;
            }
            byte[] bytes = strOptString2.getBytes(Charsets.UTF_8);
            bytes.getClass();
            if (!verifyRsaSha256(bytes, bArrDecode, bArr)) {
                Util$$ExternalSyntheticLambda2.m("VIVO_NV_BACKUP_REQUIRED: RSA signature verification failed");
                return null;
            }
            List listSplit$default = StringsKt.split$default(StringsKt.removeSuffix(strOptString2, "\n"), new char[]{'\n'});
            if (listSplit$default.size() == 12 && Intrinsics.areEqual(listSplit$default.get(0), "CMT_VIVO_NV_BACKUP_1")) {
                i = 1;
                vivoNvBackupReceipt = null;
            } else {
                if (listSplit$default.size() == 16) {
                    vivoNvBackupReceipt = null;
                    if (Intrinsics.areEqual(listSplit$default.get(0), "CMT_VIVO_NV_BACKUP_2")) {
                        i = 2;
                    }
                } else {
                    vivoNvBackupReceipt = null;
                }
                if (listSplit$default.size() != 16 || !Intrinsics.areEqual(listSplit$default.get(0), "CMT_VIVO_NV_BACKUP_3")) {
                    Util$$ExternalSyntheticLambda2.m("VIVO_NV_BACKUP_REQUIRED: expected CMT_VIVO_NV_BACKUP_1/CMT_VIVO_NV_BACKUP_2/CMT_VIVO_NV_BACKUP_3 wire");
                    return vivoNvBackupReceipt;
                }
                i = 3;
            }
            if (vivoNvBackupExpectation.requireV3 && i != 3) {
                Util$$ExternalSyntheticLambda2.m("VIVO_NV_BACKUP_REQUIRED: expected CMT_VIVO_NV_BACKUP_3 receipt");
                return vivoNvBackupReceipt;
            }
            if (vivoNvBackupExpectation.requireV2 && i < 2) {
                Util$$ExternalSyntheticLambda2.m("VIVO_NV_BACKUP_REQUIRED: expected CMT_VIVO_NV_BACKUP_2 receipt");
                return vivoNvBackupReceipt;
            }
            String strVerifyAndParseReceipt$kv = verifyAndParseReceipt$kv(listSplit$default, 1, "order");
            String strVerifyAndParseReceipt$kv2 = verifyAndParseReceipt$kv(listSplit$default, 2, "session");
            String strVerifyAndParseReceipt$kv3 = verifyAndParseReceipt$kv(listSplit$default, 3, "device");
            String strVerifyAndParseReceipt$kv4 = verifyAndParseReceipt$kv(listSplit$default, 4, "profile");
            String strVerifyAndParseReceipt$kv5 = verifyAndParseReceipt$kv(listSplit$default, 5, "target_oem");
            String strVerifyAndParseReceipt$kv6 = verifyAndParseReceipt$kv(listSplit$default, 6, "reserved_sha256");
            Long longOrNull = StringsKt__StringsJVMKt.toLongOrNull(10, verifyAndParseReceipt$kv(listSplit$default, 7, "reserved_bytes"));
            if (longOrNull == null) {
                Util$$ExternalSyntheticLambda2.m("VIVO_NV_BACKUP_REQUIRED: invalid reserved_bytes");
                return vivoNvBackupReceipt;
            }
            long jLongValue = longOrNull.longValue();
            String strVerifyAndParseReceipt$kv7 = verifyAndParseReceipt$kv(listSplit$default, 8, "local_prop_sha256");
            byte[] bArr2 = bArrDecode;
            Long longOrNull2 = StringsKt__StringsJVMKt.toLongOrNull(10, verifyAndParseReceipt$kv(listSplit$default, 9, "local_prop_bytes"));
            if (longOrNull2 == null) {
                Util$$ExternalSyntheticLambda2.m("VIVO_NV_BACKUP_REQUIRED: invalid local_prop_bytes");
                return vivoNvBackupReceipt;
            }
            long jLongValue2 = longOrNull2.longValue();
            Long longOrNull3 = StringsKt__StringsJVMKt.toLongOrNull(10, verifyAndParseReceipt$kv(listSplit$default, 10, "issued_at"));
            if (longOrNull3 == null) {
                Util$$ExternalSyntheticLambda2.m("VIVO_NV_BACKUP_REQUIRED: invalid issued_at");
                return vivoNvBackupReceipt;
            }
            long jLongValue3 = longOrNull3.longValue();
            Long longOrNull4 = StringsKt__StringsJVMKt.toLongOrNull(10, verifyAndParseReceipt$kv(listSplit$default, 11, "expires_at"));
            if (longOrNull4 == null) {
                Util$$ExternalSyntheticLambda2.m("VIVO_NV_BACKUP_REQUIRED: invalid expires_at");
                return vivoNvBackupReceipt;
            }
            long jLongValue4 = longOrNull4.longValue();
            Regex regex = HEX64;
            if (i == 2) {
                String strVerifyAndParseReceipt$kv8 = verifyAndParseReceipt$kv(listSplit$default, 12, "orig_preload_absent");
                if (!strVerifyAndParseReceipt$kv8.equals("0") && !strVerifyAndParseReceipt$kv8.equals("1")) {
                    Util$$ExternalSyntheticLambda2.m("VIVO_NV_BACKUP_REQUIRED: invalid orig_preload_absent");
                    return vivoNvBackupReceipt;
                }
                boolean zEquals = strVerifyAndParseReceipt$kv8.equals("1");
                String strVerifyAndParseReceipt$kv9 = verifyAndParseReceipt$kv(listSplit$default, 13, "preload_common_sha256");
                String strVerifyAndParseReceipt$kv10 = verifyAndParseReceipt$kv(listSplit$default, 14, "cn_preload_meta_sha256");
                String strVerifyAndParseReceipt$kv11 = verifyAndParseReceipt$kv(listSplit$default, 15, "calibrat19_sha256");
                if (!strVerifyAndParseReceipt$kv9.equals("none") && !regex.matches(strVerifyAndParseReceipt$kv9)) {
                    Util$$ExternalSyntheticLambda2.m("VIVO_NV_BACKUP_REQUIRED: invalid preload_common_sha256");
                    return vivoNvBackupReceipt;
                }
                if (!strVerifyAndParseReceipt$kv10.equals("none") && !regex.matches(strVerifyAndParseReceipt$kv10)) {
                    Util$$ExternalSyntheticLambda2.m("VIVO_NV_BACKUP_REQUIRED: invalid cn_preload_meta_sha256");
                    return vivoNvBackupReceipt;
                }
                if (!strVerifyAndParseReceipt$kv11.equals("none") && !regex.matches(strVerifyAndParseReceipt$kv11)) {
                    Util$$ExternalSyntheticLambda2.m("VIVO_NV_BACKUP_REQUIRED: invalid calibrat19_sha256");
                    return vivoNvBackupReceipt;
                }
                boolean zEquals2 = strVerifyAndParseReceipt$kv9.equals("none");
                Object obj5 = strVerifyAndParseReceipt$kv9;
                if (zEquals2) {
                    obj5 = vivoNvBackupReceipt;
                }
                boolean zEquals3 = strVerifyAndParseReceipt$kv10.equals("none");
                Object obj6 = strVerifyAndParseReceipt$kv10;
                if (zEquals3) {
                    obj6 = vivoNvBackupReceipt;
                }
                boolean zEquals4 = strVerifyAndParseReceipt$kv11.equals("none");
                Object obj7 = strVerifyAndParseReceipt$kv11;
                if (zEquals4) {
                    obj7 = vivoNvBackupReceipt;
                }
                if (zEquals != vivoNvBackupExpectation.origPreloadAbsent) {
                    Util$$ExternalSyntheticLambda2.m("VIVO_NV_BACKUP_REQUIRED: orig_preload_absent mismatch");
                    return vivoNvBackupReceipt;
                }
                if (!Intrinsics.areEqual(obj5, vivoNvBackupExpectation.preloadCommonSha256)) {
                    Util$$ExternalSyntheticLambda2.m("VIVO_PRELOAD_COMMON_HASH_MISMATCH: receipt mismatch");
                    return vivoNvBackupReceipt;
                }
                if (!Intrinsics.areEqual(obj6, vivoNvBackupExpectation.cnPreloadMetaSha256)) {
                    Util$$ExternalSyntheticLambda2.m("VIVO_CN_PRELOAD_META_HASH_MISMATCH: receipt mismatch");
                    return vivoNvBackupReceipt;
                }
                if (!Intrinsics.areEqual(obj7, vivoNvBackupExpectation.calibrat19Sha256)) {
                    Util$$ExternalSyntheticLambda2.m("VIVO_CALIBRAT19_HASH_MISMATCH: receipt mismatch");
                    return vivoNvBackupReceipt;
                }
                z = zEquals;
                strOptString = strOptString;
                str = obj7;
                str2 = obj6;
                str3 = obj5;
                j = jLongValue3;
                j2 = jLongValue4;
            } else {
                j = jLongValue3;
                j2 = jLongValue4;
                z = false;
                VivoNvBackupReceipt vivoNvBackupReceipt2 = vivoNvBackupReceipt;
                VivoNvBackupReceipt vivoNvBackupReceipt3 = vivoNvBackupReceipt2;
                str = vivoNvBackupReceipt3;
                str3 = vivoNvBackupReceipt2;
                str2 = vivoNvBackupReceipt3;
            }
            if (i == 3) {
                String strVerifyAndParseReceipt$kv12 = verifyAndParseReceipt$kv(listSplit$default, 12, "protect_f_md_sha256");
                String strVerifyAndParseReceipt$kv13 = verifyAndParseReceipt$kv(listSplit$default, 13, "protect_s_md_sha256");
                String strVerifyAndParseReceipt$kv14 = verifyAndParseReceipt$kv(listSplit$default, 14, "nvdata_md_sha256");
                String strVerifyAndParseReceipt$kv15 = verifyAndParseReceipt$kv(listSplit$default, 15, "sm31_minted_sha256");
                if (!strVerifyAndParseReceipt$kv12.equals("none") && !regex.matches(strVerifyAndParseReceipt$kv12)) {
                    Util$$ExternalSyntheticLambda2.m("VIVO_NV_BACKUP_REQUIRED: invalid protect_f_md_sha256");
                    return vivoNvBackupReceipt;
                }
                if (!strVerifyAndParseReceipt$kv13.equals("none") && !regex.matches(strVerifyAndParseReceipt$kv13)) {
                    Util$$ExternalSyntheticLambda2.m("VIVO_NV_BACKUP_REQUIRED: invalid protect_s_md_sha256");
                    return vivoNvBackupReceipt;
                }
                if (!strVerifyAndParseReceipt$kv14.equals("none") && !regex.matches(strVerifyAndParseReceipt$kv14)) {
                    Util$$ExternalSyntheticLambda2.m("VIVO_NV_BACKUP_REQUIRED: invalid nvdata_md_sha256");
                    return vivoNvBackupReceipt;
                }
                if (!strVerifyAndParseReceipt$kv15.equals("none") && !regex.matches(strVerifyAndParseReceipt$kv15)) {
                    Util$$ExternalSyntheticLambda2.m("VIVO_NV_BACKUP_REQUIRED: invalid sm31_minted_sha256");
                    return vivoNvBackupReceipt;
                }
                if (strVerifyAndParseReceipt$kv12.equals("none") || strVerifyAndParseReceipt$kv12.equals("e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855")) {
                    obj = strVerifyAndParseReceipt$kv12;
                    obj = vivoNvBackupReceipt;
                }
                obj = strVerifyAndParseReceipt$kv12;
                if (strVerifyAndParseReceipt$kv13.equals("none") || strVerifyAndParseReceipt$kv13.equals("e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855")) {
                    obj2 = strVerifyAndParseReceipt$kv13;
                    obj2 = vivoNvBackupReceipt;
                }
                obj2 = strVerifyAndParseReceipt$kv13;
                if (strVerifyAndParseReceipt$kv14.equals("none") || strVerifyAndParseReceipt$kv14.equals("e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855")) {
                    obj3 = strVerifyAndParseReceipt$kv14;
                    obj3 = vivoNvBackupReceipt;
                }
                obj3 = strVerifyAndParseReceipt$kv14;
                if (strVerifyAndParseReceipt$kv15.equals("none") || strVerifyAndParseReceipt$kv15.equals("e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855")) {
                    obj4 = strVerifyAndParseReceipt$kv15;
                    obj4 = vivoNvBackupReceipt;
                }
                obj4 = strVerifyAndParseReceipt$kv15;
                if (!Intrinsics.areEqual(obj, vivoNvBackupExpectation.protectFMdSha256)) {
                    VivoNvBackupReceipt vivoNvBackupReceipt4 = vivoNvBackupReceipt;
                    Util$$ExternalSyntheticLambda2.m("VIVO_SM31_BACKUP_HASH_MISMATCH: protect_f_md mismatch");
                    return vivoNvBackupReceipt4;
                }
                if (!Intrinsics.areEqual(obj2, vivoNvBackupExpectation.protectSMdSha256)) {
                    VivoNvBackupReceipt vivoNvBackupReceipt5 = vivoNvBackupReceipt;
                    Util$$ExternalSyntheticLambda2.m("VIVO_SM31_BACKUP_HASH_MISMATCH: protect_s_md mismatch");
                    return vivoNvBackupReceipt5;
                }
                if (!Intrinsics.areEqual(obj3, vivoNvBackupExpectation.nvdataMdSha256)) {
                    VivoNvBackupReceipt vivoNvBackupReceipt6 = vivoNvBackupReceipt;
                    Util$$ExternalSyntheticLambda2.m("VIVO_SM31_BACKUP_HASH_MISMATCH: nvdata_md mismatch");
                    return vivoNvBackupReceipt6;
                }
                VivoNvBackupReceipt vivoNvBackupReceipt7 = vivoNvBackupReceipt;
                if (!Intrinsics.areEqual(obj4, vivoNvBackupReceipt7)) {
                    Util$$ExternalSyntheticLambda2.m("VIVO_SM31_HASH_MISMATCH: sm31_minted mismatch");
                    return vivoNvBackupReceipt7;
                }
                str4 = obj;
                bArr2 = bArr2;
                str5 = obj2;
                str6 = obj3;
                str7 = obj4;
            } else {
                str4 = 0;
                str5 = 0;
                str6 = 0;
                str7 = 0;
            }
            String str8 = vivoNvBackupExpectation.orderId;
            Locale locale = Locale.ROOT;
            String lowerCase = str8.toLowerCase(locale);
            lowerCase.getClass();
            if (!strVerifyAndParseReceipt$kv.equals(lowerCase)) {
                Util$$ExternalSyntheticLambda2.m("VIVO_NV_BACKUP_REQUIRED: order mismatch");
                return null;
            }
            String lowerCase2 = vivoNvBackupExpectation.sessionId.toLowerCase(locale);
            lowerCase2.getClass();
            if (!strVerifyAndParseReceipt$kv2.equals(lowerCase2)) {
                Util$$ExternalSyntheticLambda2.m("VIVO_NV_BACKUP_REQUIRED: session mismatch");
                return null;
            }
            if (!strVerifyAndParseReceipt$kv3.equals(vivoNvBackupExpectation.deviceHash)) {
                Util$$ExternalSyntheticLambda2.m("VIVO_NV_BACKUP_REQUIRED: device mismatch");
                return null;
            }
            if (!strVerifyAndParseReceipt$kv4.equals(vivoNvBackupExpectation.profileHash)) {
                Util$$ExternalSyntheticLambda2.m("VIVO_NV_BACKUP_REQUIRED: profile mismatch");
                return null;
            }
            if (vivoNvBackupExpectation.allowRescueOem || i == 3) {
                zMatches = STAGE2_RESCUE_OEM_RE.matches(strVerifyAndParseReceipt$kv5);
            } else {
                Map map = VivoMarketSelection.LABELS;
                zMatches = VivoMarketSelection.isValidTargetOem(strVerifyAndParseReceipt$kv5, null, null);
            }
            if (!zMatches || !strVerifyAndParseReceipt$kv5.equals(StringsKt.trim(vivoNvBackupExpectation.targetOem).toString())) {
                Util$$ExternalSyntheticLambda2.m("VIVO_TARGET_OEM_INVALID: receipt target_oem mismatch");
                return null;
            }
            if (!regex.matches(strVerifyAndParseReceipt$kv6) || !strVerifyAndParseReceipt$kv6.equals(vivoNvBackupExpectation.reservedSha256) || jLongValue != vivoNvBackupExpectation.reservedBytes) {
                Util$$ExternalSyntheticLambda2.m("VIVO_RESERVED_HASH_MISMATCH: receipt reserved binding mismatch");
                return null;
            }
            if (!regex.matches(strVerifyAndParseReceipt$kv7) || !strVerifyAndParseReceipt$kv7.equals(vivoNvBackupExpectation.localPropSha256) || jLongValue2 != vivoNvBackupExpectation.localPropBytes) {
                Util$$ExternalSyntheticLambda2.m("VIVO_LOCAL_PROP_HASH_MISMATCH: receipt local.prop binding mismatch");
                return null;
            }
            if (j <= 0 || j2 <= j || j2 <= vivoNvBackupExpectation.nowSeconds) {
                Util$$ExternalSyntheticLambda2.m("VIVO_NV_BACKUP_REQUIRED: receipt expired");
                return null;
            }
            if (!Intrinsics.areEqual(jSONObject.optString("targetOem"), strVerifyAndParseReceipt$kv5)) {
                Util$$ExternalSyntheticLambda2.m("VIVO_NV_BACKUP_REQUIRED: response targetOem mismatch");
                return null;
            }
            if (!Intrinsics.areEqual(jSONObject.optString("reservedSha256"), strVerifyAndParseReceipt$kv6)) {
                Util$$ExternalSyntheticLambda2.m("VIVO_NV_BACKUP_REQUIRED: response reservedSha256 mismatch");
                return null;
            }
            if (!Intrinsics.areEqual(jSONObject.optString("localPropSha256"), strVerifyAndParseReceipt$kv7)) {
                Util$$ExternalSyntheticLambda2.m("VIVO_NV_BACKUP_REQUIRED: response localPropSha256 mismatch");
                return null;
            }
            if (jSONObject.optLong("issuedAt") != j || jSONObject.optLong("expiresAt") != j2) {
                Util$$ExternalSyntheticLambda2.m("VIVO_NV_BACKUP_REQUIRED: response timestamps mismatch");
                return null;
            }
            if (!jSONObject.has("receiptVersion") || jSONObject.isNull("receiptVersion") || jSONObject.getInt("receiptVersion") == i) {
                return new VivoNvBackupReceipt(strOptString, strOptString2, bArr2, strVerifyAndParseReceipt$kv, strVerifyAndParseReceipt$kv2, strVerifyAndParseReceipt$kv3, strVerifyAndParseReceipt$kv4, strVerifyAndParseReceipt$kv5, strVerifyAndParseReceipt$kv6, jLongValue, strVerifyAndParseReceipt$kv7, jLongValue2, j, j2, i, z, str3, str2, str, str4, str5, str6, str7);
            }
            Util$$ExternalSyntheticLambda2.m("VIVO_NV_BACKUP_REQUIRED: response receiptVersion mismatch");
            return null;
        } catch (Exception e) {
            throw new IllegalArgumentException("VIVO_NV_BACKUP_REQUIRED: invalid signatureB64", e);
        }
    }

    public static final String verifyAndParseReceipt$kv(List list, int i, String str) {
        String strConcat = str.concat("=");
        String str2 = (String) list.get(i);
        if (StringsKt__StringsJVMKt.startsWith(str2, strConcat, false) && str2.length() > strConcat.length()) {
            return StringsKt.removePrefix(strConcat, str2);
        }
        Util$$ExternalSyntheticLambda2.m$1((Object) "VIVO_NV_BACKUP_REQUIRED: missing ".concat(str));
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0046  */
    public static VivoRfOriginVaultCheck verifyAndParseRfOriginVaultResponse(JSONObject jSONObject, byte[] bArr, String str, String str2, String str3, String str4, long j) {
        String strTake;
        str4.getClass();
        if (!jSONObject.optBoolean("ok", false)) {
            Util$$ExternalSyntheticLambda2.m("VIVO_NV_BACKUP_REQUIRED: origin check not ok");
            return null;
        }
        boolean zOptBoolean = jSONObject.optBoolean("found", false);
        boolean zOptBoolean2 = jSONObject.optBoolean("hasOriginNvramBackup", zOptBoolean);
        if (!jSONObject.has("stockNt00Origin") || jSONObject.isNull("stockNt00Origin")) {
            strTake = null;
        } else {
            String strM = ErrorCode$EnumUnboxingLocalUtility.m("stockNt00Origin", jSONObject);
            if (strM.length() <= 0 || !ErrorCode$EnumUnboxingLocalUtility.m726m("^[0-9a-fA-F:;]+$", strM)) {
                strM = null;
            }
            if (strM != null) {
                strTake = StringsKt.take(2048, strM);
            } else {
                strTake = null;
            }
        }
        if (!zOptBoolean) {
            return new VivoRfOriginVaultCheck(false, zOptBoolean2, null, strTake);
        }
        String strOptString = jSONObject.optString("backupId");
        String strOptString2 = jSONObject.optString("wire");
        String strOptString3 = jSONObject.optString("signatureB64");
        strOptString.getClass();
        if (BACKUP_ID_RE.matches(strOptString)) {
            strOptString2.getClass();
            if (strOptString2.length() > 0 && strOptString2.length() < 4096 && !StringsKt.contains$default((CharSequence) strOptString2, '\r') && StringsKt__StringsJVMKt.endsWith(strOptString2, "\n", false)) {
                byte[] bArrDecode = Base64.getDecoder().decode(strOptString3);
                if (bArrDecode.length != 256) {
                    Util$$ExternalSyntheticLambda2.m("VIVO_NV_BACKUP_REQUIRED: invalid fast Vault sig");
                    return null;
                }
                byte[] bytes = strOptString2.getBytes(Charsets.UTF_8);
                bytes.getClass();
                if (!verifyRsaSha256(bytes, bArrDecode, bArr)) {
                    Util$$ExternalSyntheticLambda2.m("VIVO_NV_BACKUP_REQUIRED: fast Vault RSA signature failed");
                    return null;
                }
                List listSplit$default = StringsKt.split$default(StringsKt.removeSuffix(strOptString2, "\n"), new char[]{'\n'});
                if (listSplit$default.size() != 16 || !Intrinsics.areEqual(listSplit$default.get(0), "CMT_VIVO_NV_BACKUP_3")) {
                    Util$$ExternalSyntheticLambda2.m("VIVO_NV_BACKUP_REQUIRED: expected CMT_VIVO_NV_BACKUP_3");
                    return null;
                }
                String strVerifyAndParseRfOriginVaultResponse$kv$237 = verifyAndParseRfOriginVaultResponse$kv$237(listSplit$default, 1, "order");
                String strVerifyAndParseRfOriginVaultResponse$kv$238 = verifyAndParseRfOriginVaultResponse$kv$237(listSplit$default, 2, "session");
                String strVerifyAndParseRfOriginVaultResponse$kv$239 = verifyAndParseRfOriginVaultResponse$kv$237(listSplit$default, 3, "device");
                String strVerifyAndParseRfOriginVaultResponse$kv$2310 = verifyAndParseRfOriginVaultResponse$kv$237(listSplit$default, 4, "profile");
                String strVerifyAndParseRfOriginVaultResponse$kv$2311 = verifyAndParseRfOriginVaultResponse$kv$237(listSplit$default, 5, "target_oem");
                String strVerifyAndParseRfOriginVaultResponse$kv$2312 = verifyAndParseRfOriginVaultResponse$kv$237(listSplit$default, 6, "reserved_sha256");
                long j2 = Long.parseLong(verifyAndParseRfOriginVaultResponse$kv$237(listSplit$default, 7, "reserved_bytes"));
                String strVerifyAndParseRfOriginVaultResponse$kv$2313 = verifyAndParseRfOriginVaultResponse$kv$237(listSplit$default, 8, "local_prop_sha256");
                long j3 = Long.parseLong(verifyAndParseRfOriginVaultResponse$kv$237(listSplit$default, 9, "local_prop_bytes"));
                long j4 = Long.parseLong(verifyAndParseRfOriginVaultResponse$kv$237(listSplit$default, 10, "issued_at"));
                long j5 = Long.parseLong(verifyAndParseRfOriginVaultResponse$kv$237(listSplit$default, 11, "expires_at"));
                String strVerifyAndParseRfOriginVaultResponse$kv$2314 = verifyAndParseRfOriginVaultResponse$kv$237(listSplit$default, 12, "protect_f_md_sha256");
                String strVerifyAndParseRfOriginVaultResponse$kv$2315 = verifyAndParseRfOriginVaultResponse$kv$237(listSplit$default, 13, "protect_s_md_sha256");
                String strVerifyAndParseRfOriginVaultResponse$kv$2316 = verifyAndParseRfOriginVaultResponse$kv$237(listSplit$default, 14, "nvdata_md_sha256");
                String strVerifyAndParseRfOriginVaultResponse$kv$2317 = verifyAndParseRfOriginVaultResponse$kv$237(listSplit$default, 15, "sm31_minted_sha256");
                Locale locale = Locale.ROOT;
                String lowerCase = str.toLowerCase(locale);
                lowerCase.getClass();
                if (strVerifyAndParseRfOriginVaultResponse$kv$237.equals(lowerCase)) {
                    String lowerCase2 = str2.toLowerCase(locale);
                    lowerCase2.getClass();
                    if (strVerifyAndParseRfOriginVaultResponse$kv$238.equals(lowerCase2) && strVerifyAndParseRfOriginVaultResponse$kv$239.equals(str3) && strVerifyAndParseRfOriginVaultResponse$kv$2310.equals(str4) && STAGE2_RESCUE_OEM_RE.matches(strVerifyAndParseRfOriginVaultResponse$kv$2311)) {
                        Regex regex = HEX64;
                        if (regex.matches(strVerifyAndParseRfOriginVaultResponse$kv$2312) && regex.matches(strVerifyAndParseRfOriginVaultResponse$kv$2313) && regex.matches(strVerifyAndParseRfOriginVaultResponse$kv$2314) && !strVerifyAndParseRfOriginVaultResponse$kv$2314.equals("e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855") && regex.matches(strVerifyAndParseRfOriginVaultResponse$kv$2315) && !strVerifyAndParseRfOriginVaultResponse$kv$2315.equals("e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855") && regex.matches(strVerifyAndParseRfOriginVaultResponse$kv$2316) && !strVerifyAndParseRfOriginVaultResponse$kv$2316.equals("e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855") && j4 > 0 && j5 > j4 && j5 > j) {
                            return new VivoRfOriginVaultCheck(true, true, new VivoNvBackupReceipt(strOptString, strOptString2, bArrDecode, strVerifyAndParseRfOriginVaultResponse$kv$237, strVerifyAndParseRfOriginVaultResponse$kv$238, strVerifyAndParseRfOriginVaultResponse$kv$239, strVerifyAndParseRfOriginVaultResponse$kv$2310, strVerifyAndParseRfOriginVaultResponse$kv$2311, strVerifyAndParseRfOriginVaultResponse$kv$2312, j2, strVerifyAndParseRfOriginVaultResponse$kv$2313, j3, j4, j5, 3, false, null, null, null, strVerifyAndParseRfOriginVaultResponse$kv$2314, strVerifyAndParseRfOriginVaultResponse$kv$2315, strVerifyAndParseRfOriginVaultResponse$kv$2316, (strVerifyAndParseRfOriginVaultResponse$kv$2317.equals("none") || strVerifyAndParseRfOriginVaultResponse$kv$2317.equals("e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855")) ? null : strVerifyAndParseRfOriginVaultResponse$kv$2317), strTake);
                        }
                    }
                }
                Util$$ExternalSyntheticLambda2.m("VIVO_NV_BACKUP_REQUIRED: fast Vault receipt binding mismatch");
                return null;
            }
        }
        Util$$ExternalSyntheticLambda2.m("VIVO_NV_BACKUP_REQUIRED: malformed fast Vault wire");
        return null;
    }

    public static final String verifyAndParseRfOriginVaultResponse$kv$237(List list, int i, String str) {
        String strConcat = str.concat("=");
        if (StringsKt__StringsJVMKt.startsWith((String) list.get(i), strConcat, false) && ((String) list.get(i)).length() > strConcat.length()) {
            return StringsKt.removePrefix(strConcat, (String) list.get(i));
        }
        Util$$ExternalSyntheticLambda2.m$1((Object) "VIVO_NV_BACKUP_REQUIRED: missing ".concat(str));
        return null;
    }

    public static VivoSignedRfProbeBundle verifyAndParseSignedRfProbe(JSONObject jSONObject, byte[] bArr, String str, long j) {
        long j2;
        Object next;
        String lowerCase;
        Object next2;
        List list;
        Object next3;
        boolean z;
        String string;
        Long longOrNull;
        String string2;
        String lowerCase2 = StringsKt.trim(str).toString().toLowerCase(Locale.ROOT);
        lowerCase2.getClass();
        if (!HEX64.matches(lowerCase2)) {
            Util$$ExternalSyntheticLambda2.m("VIVO_RF_PROBE_INVALID: bad deviceHash");
            return null;
        }
        String strM = ErrorCode$EnumUnboxingLocalUtility.m("probeId", jSONObject);
        int iCoerceIn = UnsignedKt.coerceIn(jSONObject.optInt("step", 1), 1, 16);
        String strM2 = ErrorCode$EnumUnboxingLocalUtility.m("noteVi", jSONObject);
        String strOptString = jSONObject.optString("wire");
        String strOptString2 = jSONObject.optString("signatureB64");
        long j3 = 0;
        long jOptLong = jSONObject.optLong("expiresAt", 0L);
        if (strM.length() > 0) {
            strOptString.getClass();
            if (StringsKt__StringsJVMKt.startsWith(strOptString, "CMT_VIVO_RF_PROBE_1\n", false) && strOptString.length() < 8192 && !StringsKt.contains$default((CharSequence) strOptString, '\r') && StringsKt__StringsJVMKt.endsWith(strOptString, "\n", false)) {
                byte[] bArrDecode = Base64.getDecoder().decode(strOptString2);
                if (bArrDecode.length != 256) {
                    Util$$ExternalSyntheticLambda2.m("VIVO_RF_PROBE_INVALID: bad sig length");
                    return null;
                }
                byte[] bytes = strOptString.getBytes(Charsets.UTF_8);
                bytes.getClass();
                if (!verifyRsaSha256(bytes, bArrDecode, bArr)) {
                    Util$$ExternalSyntheticLambda2.m("VIVO_RF_PROBE_INVALID: RSA signature verification failed");
                    return null;
                }
                List listSplit$default = StringsKt.split$default(StringsKt.removeSuffix(strOptString, "\n"), new char[]{'\n'});
                Iterator it = listSplit$default.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        j2 = j3;
                        next = null;
                        break;
                    }
                    next = it.next();
                    j2 = j3;
                    if (StringsKt__StringsJVMKt.startsWith((String) next, "device_hash=", false)) {
                        break;
                    }
                    j3 = j2;
                }
                String str2 = (String) next;
                if (str2 == null || (string2 = StringsKt.trim(StringsKt.removePrefix("device_hash=", str2)).toString()) == null) {
                    lowerCase = null;
                } else {
                    lowerCase = string2.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                }
                Iterator it2 = listSplit$default.iterator();
                do {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                } while (!StringsKt__StringsJVMKt.startsWith((String) next2, "expires_at=", false));
                String str3 = (String) next2;
                long jLongValue = (str3 == null || (string = StringsKt.trim(StringsKt.removePrefix("expires_at=", str3)).toString()) == null || (longOrNull = StringsKt__StringsJVMKt.toLongOrNull(10, string)) == null) ? j2 : longOrNull.longValue();
                Iterator it3 = listSplit$default.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        list = listSplit$default;
                        next3 = null;
                        break;
                    }
                    next3 = it3.next();
                    list = listSplit$default;
                    if (StringsKt__StringsJVMKt.startsWith((String) next3, "ops=", false)) {
                        break;
                    }
                    listSplit$default = list;
                }
                String str4 = (String) next3;
                String string3 = str4 != null ? StringsKt.trim(StringsKt.removePrefix("ops=", str4)).toString() : null;
                if (string3 == null) {
                    string3 = "";
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    String str5 = string3;
                    long j4 = jLongValue;
                    if (StringsKt__StringsJVMKt.startsWith((String) obj, "cand=label=", false)) {
                        arrayList.add(obj);
                    }
                    string3 = str5;
                    jLongValue = j4;
                }
                String str6 = string3;
                long j5 = jLongValue;
                if (arrayList.isEmpty()) {
                    z = true;
                    break;
                }
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        z = true;
                        break;
                    }
                    Object obj2 = arrayList.get(i);
                    i++;
                    if (!StringsKt.contains((String) obj2, "|epb=AT+EPBSEH=\"00000018\",\"0000000b\",", false)) {
                        z = false;
                        break;
                    }
                }
                int size2 = arrayList.size();
                boolean z2 = true;
                if ((1 > size2 || size2 >= 5) && (!arrayList.isEmpty() || str6.length() <= 0)) {
                    z2 = false;
                }
                if (!Intrinsics.areEqual(lowerCase, lowerCase2) || !z2 || !z || j5 <= j) {
                    Util$$ExternalSyntheticLambda2.m("VIVO_RF_PROBE_INVALID: device_hash mismatch, unsafe 900MHz mask, or expired probe plan");
                    return null;
                }
                int size3 = arrayList.size();
                if (jOptLong <= j2) {
                    jOptLong = j5;
                }
                strM2.getClass();
                VivoSignedRfProbeBundle vivoSignedRfProbeBundle = new VivoSignedRfProbeBundle();
                vivoSignedRfProbeBundle.probeId = strM;
                vivoSignedRfProbeBundle.step = iCoerceIn;
                vivoSignedRfProbeBundle.noteVi = strM2;
                vivoSignedRfProbeBundle.count = size3;
                vivoSignedRfProbeBundle.wire = strOptString;
                vivoSignedRfProbeBundle.signature = bArrDecode;
                vivoSignedRfProbeBundle.expiresAt = jOptLong;
                VarHandle.storeStoreFence();
                return vivoSignedRfProbeBundle;
            }
        }
        Util$$ExternalSyntheticLambda2.m("VIVO_RF_PROBE_INVALID: malformed probe wire");
        return null;
    }

    public static VivoSignedRfRecipeBundle verifyAndParseSignedRfRecipe(JSONObject jSONObject, byte[] bArr, String str, long j) {
        long j2;
        Object next;
        String lowerCase;
        Object next2;
        String string;
        Long longOrNull;
        String string2;
        String lowerCase2 = StringsKt.trim(str).toString().toLowerCase(Locale.ROOT);
        lowerCase2.getClass();
        if (!HEX64.matches(lowerCase2)) {
            Util$$ExternalSyntheticLambda2.m("VIVO_RF_RECIPE_INVALID: bad deviceHash");
            return null;
        }
        String strM = ErrorCode$EnumUnboxingLocalUtility.m("recipeId", jSONObject);
        String strOptString = jSONObject.optString("tier", "A");
        strOptString.getClass();
        String string3 = StringsKt.trim(strOptString).toString();
        String str2 = string3.length() != 0 ? string3 : "A";
        String strM2 = ErrorCode$EnumUnboxingLocalUtility.m("bom", jSONObject);
        String strOptString2 = jSONObject.optString("wire");
        String strOptString3 = jSONObject.optString("signatureB64");
        long j3 = 0;
        long jOptLong = jSONObject.optLong("expiresAt", 0L);
        if (strM.length() > 0) {
            strOptString2.getClass();
            boolean z = false;
            if (StringsKt__StringsJVMKt.startsWith(strOptString2, "CMT_VIVO_RF_RECIPE_1\n", false) && strOptString2.length() < 8192 && !StringsKt.contains$default((CharSequence) strOptString2, '\r') && StringsKt__StringsJVMKt.endsWith(strOptString2, "\n", false)) {
                byte[] bArrDecode = Base64.getDecoder().decode(strOptString3);
                if (bArrDecode.length != 256) {
                    Util$$ExternalSyntheticLambda2.m("VIVO_RF_RECIPE_INVALID: bad sig length");
                    return null;
                }
                byte[] bytes = strOptString2.getBytes(Charsets.UTF_8);
                bytes.getClass();
                if (!verifyRsaSha256(bytes, bArrDecode, bArr)) {
                    Util$$ExternalSyntheticLambda2.m("VIVO_RF_RECIPE_INVALID: RSA signature verification failed");
                    return null;
                }
                List listSplit$default = StringsKt.split$default(StringsKt.removeSuffix(strOptString2, "\n"), new char[]{'\n'});
                Iterator it = listSplit$default.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        j2 = j3;
                        next = null;
                        break;
                    }
                    next = it.next();
                    j2 = j3;
                    if (StringsKt__StringsJVMKt.startsWith((String) next, "device_hash=", false)) {
                        break;
                    }
                    j3 = j2;
                }
                String str3 = (String) next;
                if (str3 == null || (string2 = StringsKt.trim(StringsKt.removePrefix("device_hash=", str3)).toString()) == null) {
                    lowerCase = null;
                } else {
                    lowerCase = string2.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                }
                Iterator it2 = listSplit$default.iterator();
                do {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                } while (!StringsKt__StringsJVMKt.startsWith((String) next2, "expires_at=", false));
                String str4 = (String) next2;
                long jLongValue = (str4 == null || (string = StringsKt.trim(StringsKt.removePrefix("expires_at=", str4)).toString()) == null || (longOrNull = StringsKt__StringsJVMKt.toLongOrNull(10, string)) == null) ? j2 : longOrNull.longValue();
                if (!listSplit$default.isEmpty()) {
                    Iterator it3 = listSplit$default.iterator();
                    while (it3.hasNext()) {
                        if (StringsKt__StringsJVMKt.startsWith((String) it3.next(), "entry=bom=", false)) {
                            z = true;
                            break;
                        }
                    }
                }
                if (!Intrinsics.areEqual(lowerCase, lowerCase2) || !z || jLongValue <= j) {
                    Util$$ExternalSyntheticLambda2.m("VIVO_RF_RECIPE_INVALID: device_hash mismatch or expired recipe");
                    return null;
                }
                if (jOptLong <= j2) {
                    jOptLong = jLongValue;
                }
                strM2.getClass();
                VivoSignedRfRecipeBundle vivoSignedRfRecipeBundle = new VivoSignedRfRecipeBundle();
                vivoSignedRfRecipeBundle.recipeId = strM;
                vivoSignedRfRecipeBundle.tier = str2;
                vivoSignedRfRecipeBundle.bom = strM2;
                vivoSignedRfRecipeBundle.wire = strOptString2;
                vivoSignedRfRecipeBundle.signature = bArrDecode;
                vivoSignedRfRecipeBundle.expiresAt = jOptLong;
                VarHandle.storeStoreFence();
                return vivoSignedRfRecipeBundle;
            }
        }
        Util$$ExternalSyntheticLambda2.m("VIVO_RF_RECIPE_INVALID: malformed recipe wire");
        return null;
    }

    public static VivoVerifiedBomsBundle verifyAndParseVerifiedBomsResponse(JSONObject jSONObject, byte[] bArr) {
        if (!jSONObject.optBoolean("ok", false)) {
            Util$$ExternalSyntheticLambda2.m("VIVO_VERIFIED_BOMS_INVALID: response not ok");
            return null;
        }
        int iOptInt = jSONObject.optInt("version", 0);
        int iOptInt2 = jSONObject.optInt("count", 0);
        if (iOptInt2 < 0) {
            iOptInt2 = 0;
        }
        String strOptString = jSONObject.optString("wire");
        String strOptString2 = jSONObject.optString("signatureB64");
        if (iOptInt >= 1) {
            strOptString.getClass();
            if (StringsKt__StringsJVMKt.startsWith(strOptString, "CMT_VIVO_VERIFIED_BOMS_1\n", false) && strOptString.length() < 32768 && !StringsKt.contains$default((CharSequence) strOptString, '\r') && StringsKt__StringsJVMKt.endsWith(strOptString, "\n", false)) {
                byte[] bArrDecode = Base64.getDecoder().decode(strOptString2);
                if (bArrDecode.length != 256) {
                    Util$$ExternalSyntheticLambda2.m("VIVO_VERIFIED_BOMS_INVALID: bad sig length");
                    return null;
                }
                byte[] bytes = strOptString.getBytes(Charsets.UTF_8);
                bytes.getClass();
                if (!verifyRsaSha256(bytes, bArrDecode, bArr)) {
                    Util$$ExternalSyntheticLambda2.m("VIVO_VERIFIED_BOMS_INVALID: RSA signature verification failed");
                    return null;
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("b28Models");
                if (jSONArrayOptJSONArray != null) {
                    int length = jSONArrayOptJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        String strOptString3 = jSONArrayOptJSONArray.optString(i);
                        strOptString3.getClass();
                        String string = StringsKt.trim(strOptString3).toString();
                        if (ErrorCode$EnumUnboxingLocalUtility.m727m("^PD[0-9]{4}$", string, string)) {
                            linkedHashSet.add(string);
                        }
                    }
                }
                VivoVerifiedBomsBundle vivoVerifiedBomsBundle = new VivoVerifiedBomsBundle();
                vivoVerifiedBomsBundle.version = iOptInt;
                vivoVerifiedBomsBundle.count = iOptInt2;
                vivoVerifiedBomsBundle.b28Models = linkedHashSet;
                vivoVerifiedBomsBundle.wire = strOptString;
                vivoVerifiedBomsBundle.signature = bArrDecode;
                VarHandle.storeStoreFence();
                return vivoVerifiedBomsBundle;
            }
        }
        Util$$ExternalSyntheticLambda2.m("VIVO_VERIFIED_BOMS_INVALID: malformed wire");
        return null;
    }

    public static boolean verifyRsaSha256(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        Object objCreateFailure;
        try {
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(bArr3));
            Signature signature = Signature.getInstance("SHA256withRSA");
            signature.initVerify(publicKeyGeneratePublic);
            signature.update(bArr);
            objCreateFailure = Boolean.valueOf(signature.verify(bArr2));
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        Object obj = Boolean.FALSE;
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = obj;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0032  */
    public static void writeVivoRfOriginState$default(File file, String str, Integer num, String str2, int i, Boolean bool, int i2) throws JSONException {
        Object objCreateFailure;
        File file2;
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 4) != 0) {
            num = null;
        }
        if ((i2 & 8) != 0) {
            str2 = null;
        }
        if ((i2 & 32) != 0) {
            bool = null;
        }
        file.getClass();
        try {
            if (file.isFile()) {
                long length = file.length();
                if (2 > length || length >= 4097) {
                    file2 = null;
                } else {
                    file2 = file;
                }
            } else {
                file2 = null;
            }
            objCreateFailure = file2 != null ? new JSONObject(FilesKt.readText(file2, Charsets.UTF_8)) : null;
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        JSONObject jSONObject = (JSONObject) (objCreateFailure instanceof Result.Failure ? null : objCreateFailure);
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String strOptString = jSONObject.optString("stockNt00Origin");
        strOptString.getClass();
        if (StringsKt.trim(strOptString).toString().length() == 0 && str != null && !StringsKt.isBlank(str)) {
            jSONObject.put("stockNt00Origin", StringsKt.trim(str).toString());
        }
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue < 0) {
                iIntValue = 0;
            }
            jSONObject.put("rfAppliedRev", iIntValue);
            if (iIntValue <= 0) {
                i = 0;
            }
            jSONObject.put("aiLoop", i);
        }
        if (bool != null) {
            jSONObject.put("userRevertedToStock", bool.booleanValue());
        }
        if (str2 != null && !StringsKt.isBlank(str2)) {
            jSONObject.put("romVersion", StringsKt.trim(str2).toString());
        }
        SimUpgrade simUpgrade = JobStore.Companion;
        SimUpgrade.atomic(file, jSONObject + "\n");
    }

    public final ArrayList buildR2BlobsToOffload(VivoNvBackupDump vivoNvBackupDump) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, IOException, InvalidAlgorithmParameterException {
        vivoNvBackupDump.getClass();
        Base64.Decoder decoder = Base64.getDecoder();
        ArrayList arrayList = new ArrayList();
        buildR2BlobsToOffload$addB64(decoder, arrayList, "protectFMd", vivoNvBackupDump.protectFMdArchiveB64, vivoNvBackupDump.protectFMdSha256);
        buildR2BlobsToOffload$addB64(decoder, arrayList, "protectSMd", vivoNvBackupDump.protectSMdArchiveB64, vivoNvBackupDump.protectSMdSha256);
        buildR2BlobsToOffload$addB64(decoder, arrayList, "nvdataMd", vivoNvBackupDump.nvdataMdArchiveB64, vivoNvBackupDump.nvdataMdSha256);
        buildR2BlobsToOffload$addB64(decoder, arrayList, "calibrat19", vivoNvBackupDump.calibrat19ArchiveB64, vivoNvBackupDump.calibrat19Sha256);
        buildR2BlobsToOffload$addB64(decoder, arrayList, "cnPreloadMeta", vivoNvBackupDump.cnPreloadMetaB64, vivoNvBackupDump.cnPreloadMetaSha256);
        buildR2BlobsToOffload$addB64(decoder, arrayList, "nvAllFile", vivoNvBackupDump.nvAllFileArchiveB64, vivoNvBackupDump.nvAllFileSha256);
        File file = vivoNvBackupDump.nvramGzFile;
        if (file != null && Files.isRegularFile(file.toPath(), LinkOption.NOFOLLOW_LINKS)) {
            long length = file.length();
            if (18 <= length && length < 25165825) {
                byte[] bytes = FilesKt.readBytes(file);
                String strSha256 = vivoNvBackupDump.nvramGzSha256;
                if (strSha256 == null) {
                    strSha256 = RomProfileKt.sha256(bytes);
                }
                Pair pairEncryptAes256Gcm$default = encryptAes256Gcm$default(this, bytes);
                byte[] bArr = (byte[]) pairEncryptAes256Gcm$default.first;
                arrayList.add(new EncryptedR2Blob("nvramGz", bArr, RomProfileKt.sha256(bArr), bytes.length, strSha256, (String) pairEncryptAes256Gcm$default.second, vivoNvBackupDump.nvramRawBytes, vivoNvBackupDump.nvramRawSha256));
            }
        }
        return arrayList;
    }
}
