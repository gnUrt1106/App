package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.util.ArrayList;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class N6RootLifecycle {
    public static final Regex BOOT_ID_REGEX;
    public static final Regex N6CN_SHA256_REGEX;
    public static final Regex NC_SOCKET_SU_REGEX = new Regex("^/data/local/tmp/\\.((?:k|m)\\d+)/su$");
    public static final Regex K_WORK_DIR_REGEX = new Regex("^/data/local/tmp/\\.(?:k|m)\\d+$");
    public static final Regex DYNAMIC_DOT_DIR_REGEX = new Regex("^\\.[A-Za-z0-9_-]{1,24}$");

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class CarrierBootRecord {
        public String bootId;
        public long firedAtMs;
        public String payloadHash;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CarrierBootRecord)) {
                return false;
            }
            CarrierBootRecord carrierBootRecord = (CarrierBootRecord) obj;
            return Intrinsics.areEqual(this.bootId, carrierBootRecord.bootId) && Intrinsics.areEqual(this.payloadHash, carrierBootRecord.payloadHash) && this.firedAtMs == carrierBootRecord.firedAtMs;
        }

        public final int hashCode() {
            return Long.hashCode(this.firedAtMs) + ObjectListKt$$ExternalSyntheticOutline0.m(this.bootId.hashCode() * 31, 31, this.payloadHash);
        }

        public final String toString() {
            String str = this.bootId;
            String str2 = this.payloadHash;
            long j = this.firedAtMs;
            StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("CarrierBootRecord(bootId=", str, ", payloadHash=", str2, ", firedAtMs=");
            sbM3m.append(j);
            sbM3m.append(")");
            return sbM3m.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class Paths {
        public String chainLogFile;
        public String runLogFile;
        public String statusFile;
        public String suPath;
        public String workDir;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Paths)) {
                return false;
            }
            Paths paths = (Paths) obj;
            return this.workDir.equals(paths.workDir) && this.statusFile.equals(paths.statusFile) && this.runLogFile.equals(paths.runLogFile) && this.suPath.equals(paths.suPath) && this.chainLogFile.equals(paths.chainLogFile);
        }

        public final int hashCode() {
            return this.chainLogFile.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.workDir.hashCode() * 31, 31, this.statusFile), 31, this.runLogFile), 31, this.suPath);
        }

        public final String toString() {
            String str = this.workDir;
            String str2 = this.statusFile;
            String str3 = this.runLogFile;
            String str4 = this.suPath;
            String str5 = this.chainLogFile;
            StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("Paths(workDir=", str, ", statusFile=", str2, ", runLogFile=");
            ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, str3, ", suPath=", str4, ", chainLogFile=");
            return ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, str5, ")");
        }
    }

    static {
        Pattern.compile("^[A-Za-z0-9_-]+$").getClass();
        Pattern.compile("^/[A-Za-z0-9._/-]+$").getClass();
        N6CN_SHA256_REGEX = new Regex("^[a-f0-9]{64}$");
        BOOT_ID_REGEX = new Regex("^[a-f0-9]{8}(?:-[a-f0-9]{4}){3}-[a-f0-9]{12}$");
    }

    /* JADX WARN: Code duplicated, block: B:5:0x0011  */
    public static final String isN6CnFullRootMarkerReady$safeText(File file) {
        Object objCreateFailure;
        try {
            if (Files.isRegularFile(file.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                long length = file.length();
                if (1 > length || length >= 65537) {
                    objCreateFailure = null;
                } else {
                    objCreateFailure = FilesKt.readText(file, Charsets.UTF_8);
                }
            } else {
                objCreateFailure = null;
            }
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        return (String) (objCreateFailure instanceof Result.Failure ? null : objCreateFailure);
    }

    public static boolean isSingleFirePerBoot(String str, boolean z) {
        str.getClass();
        return z || ArraysKt.toSet(new String[]{"ed76b9ba34e9d906a041563de1b9c7d0bb0e38b4508ccae67c44db1727d58995", "acf3ab39d7758e20924bd7ffe772f564d354f41a62c2d43596ffbe90603e32c7", "0aa328818c5a7ae5124ce6123d76891671afbc28a4139b7e4f686ba160ea54ca", "e89a8260e2eb9442f6142cea24644fd7e5ccc50b568c5849965dc91048aab977", "13122496cc8a268b47449912bf15a3767d2e341d075ee8ae15f18d722a2929ec", "d61c7870c3a50c548aec2f19ec143d5b72705bf5e90de6e443f2ee1c8e9896fa", "4e3a8b2c91e85e8641463c9a033e392f98d1edb579b13f110b5d86614ee94bbf", "3a1d4f44ba9fa907c071f637bf4ed2d2b4f037739899779d3d7b81e3c19f61f9", "5c467cc2696c3b8aaee6143f143a221a1f920cdab2e22d818bccc00b1d07a70b", "6447aa46600fe5b7791549a8f8907e2a52809ec52be14acc110bf325947c7686", "d635a7b0ce2d0b427f31ff1e1b3e94f677dff66aac4507dbd381333f8020e655", "9f439b1cc34d6b23fdbc6d18721c9575b38e06359f1d544692d58d2931018a53", "0015eaeca7e9dfb666039fa8dec3716819902f2fa7a173b6afe4a1a1dcfca4f7", "3fab5388cc90cb8dbcf3028468c8d0dc5308c19f2c62ca2c31337d27cc105d37", "ded7604b6aa8b7803ef379a135240f85f5149db2b0919fae67fdab9d079874a8", "04c3a539c38967fbb47bab04c1a695b46d434287e86fdb1f1453a22659508ac9", "694ec6554c161374c74bbfeb9fa4a186937bcd2916198556805465e83caa2126", "1ec3e5987670fdc0e8446d8545dc328b39e6b920aaf678f555d977cf218a99fc", "c3863077736b6078b4bc8631b21c5547a2976c8e28e6267071a30f0cc182153c", "7d4888356b8010c8e73f5c518933f9ec2e3f8e2558fa7b600fe9f929f2c32836", "6995e11be7357161fb4b9e1da0c5c03df382db4df04b039630d742973f06fe40", "e71e97e8032ec2f80877b0ea3ef2c1c3bbe2e565bb111e6441779543a9be53a1"}).contains(str);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0086  */
    public static CarrierBootRecord readCarrierBootRecord(File file) {
        Object objCreateFailure;
        try {
            if (!file.isFile() || Files.isSymbolicLink(file.toPath())) {
                objCreateFailure = null;
            } else {
                long length = file.length();
                if (1 > length || length >= 2049) {
                    objCreateFailure = null;
                } else {
                    JSONObject jSONObject = new JSONObject(FilesKt.readText(file, Charsets.UTF_8));
                    String strOptString = jSONObject.optString("bootId");
                    strOptString.getClass();
                    String string = StringsKt.trim(strOptString).toString();
                    String strOptString2 = jSONObject.optString("payloadHash");
                    strOptString2.getClass();
                    String string2 = StringsKt.trim(strOptString2).toString();
                    long jOptLong = jSONObject.optLong("firedAtMs", 0L);
                    if (BOOT_ID_REGEX.matches(string)) {
                        Pattern patternCompile = Pattern.compile("^[a-f0-9]{64}$");
                        patternCompile.getClass();
                        string2.getClass();
                        if (patternCompile.matcher(string2).matches()) {
                            CarrierBootRecord carrierBootRecord = new CarrierBootRecord();
                            carrierBootRecord.bootId = string;
                            carrierBootRecord.payloadHash = string2;
                            carrierBootRecord.firedAtMs = jOptLong;
                            VarHandle.storeStoreFence();
                            objCreateFailure = carrierBootRecord;
                        } else {
                            objCreateFailure = null;
                        }
                    } else {
                        objCreateFailure = null;
                    }
                }
            }
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        return (CarrierBootRecord) (objCreateFailure instanceof Result.Failure ? null : objCreateFailure);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003b  */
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
    public static String readNativeCarrierBootId(File file) {
        Object objCreateFailure;
        String string;
        file.getClass();
        try {
            if (!file.isFile() || Files.isSymbolicLink(file.toPath())) {
                objCreateFailure = string;
                objCreateFailure = null;
            } else {
                long length = file.length();
                if (1 > length || length >= 129) {
                    objCreateFailure = string;
                    objCreateFailure = null;
                } else {
                    string = StringsKt.trim(FilesKt.readText(file, Charsets.UTF_8)).toString();
                    if (!BOOT_ID_REGEX.matches(string)) {
                        objCreateFailure = string;
                        objCreateFailure = null;
                    }
                }
            }
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        objCreateFailure = string;
        return (String) (objCreateFailure instanceof Result.Failure ? null : objCreateFailure);
    }

    public static void requireCarrierBootAllowed(File file, String str, boolean z, File file2) {
        str.getClass();
        if (z) {
            String string = StringsKt.trim(str).toString();
            if (!BOOT_ID_REGEX.matches(string)) {
                Util$$ExternalSyntheticLambda2.m$1("REFUSED/FAILED: vivo_carrier_boot_locked: bootId unreadable");
                return;
            }
            CarrierBootRecord carrierBootRecord = readCarrierBootRecord(file);
            if (carrierBootRecord != null && Intrinsics.areEqual(carrierBootRecord.bootId, string)) {
                Util$$ExternalSyntheticLambda2.m((Object) ErrorCode$EnumUnboxingLocalUtility.m("REFUSED/FAILED: vivo_carrier_boot_locked: bootId=", string, " payload=", StringsKt.take(12, carrierBootRecord.payloadHash)));
                return;
            }
            if (file2 != null) {
                File parentFile = file2.getParentFile();
                ArrayList arrayListFilterNotNull = ArraysKt.filterNotNull(new File[]{file2, parentFile != null ? new File(parentFile, "cmt_boot_id") : null});
                int size = arrayListFilterNotNull.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayListFilterNotNull.get(i);
                    i++;
                    String nativeCarrierBootId = readNativeCarrierBootId((File) obj);
                    if (nativeCarrierBootId != null && nativeCarrierBootId.equals(string)) {
                        Util$$ExternalSyntheticLambda2.m((Object) ObjectListKt$$ExternalSyntheticOutline0.m("REFUSED/FAILED: vivo_carrier_boot_locked: bootId=", string, " source=native"));
                        return;
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0207  */
    /* JADX WARN: Code duplicated, block: B:14:0x0085  */
    /* JADX WARN: Code duplicated, block: B:15:0x0088  */
    /* JADX WARN: Code duplicated, block: B:17:0x0090  */
    /* JADX WARN: Code duplicated, block: B:181:0x031a  */
    /* JADX WARN: Code duplicated, block: B:18:0x0093  */
    /* JADX WARN: Code duplicated, block: B:20:0x009b  */
    /* JADX WARN: Code duplicated, block: B:21:0x009e  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:99:0x0202  */
    /* JADX WARN: Code duplicated, block: B:9:0x006c  */
    public static Paths resolvePaths(String str, String str2, String str3, String str4) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        String str5;
        String strConcat;
        str2.getClass();
        Object obj5 = "f079fabf2905f4ab6b4f6e8c8e5525fafd4dd933f736df2354fc9c5ae3ea1de0";
        if (str3 == null) {
            obj = "7721d58e0fc0c787adf0cf90615c98cd8f034697333051df4e14534cd92f0c60";
            if (str2.equals("694ec6554c161374c74bbfeb9fa4a186937bcd2916198556805465e83caa2126")) {
                str5 = "/data/local/tmp/.rmx5200";
            } else if (str2.equals("1ec3e5987670fdc0e8446d8545dc328b39e6b920aaf678f555d977cf218a99fc")) {
                str5 = "/data/local/tmp/.pma110";
            } else if (str2.equals("c3863077736b6078b4bc8631b21c5547a2976c8e28e6267071a30f0cc182153c")) {
                str5 = "/data/local/tmp/.opd2515";
            } else if (str2.equals("7d4888356b8010c8e73f5c518933f9ec2e3f8e2558fa7b600fe9f929f2c32836")) {
                str5 = "/data/local/tmp/.rmx5210";
            } else if (!str2.equals("6995e11be7357161fb4b9e1da0c5c03df382db4df04b039630d742973f06fe40") || str2.equals("e71e97e8032ec2f80877b0ea3ef2c1c3bbe2e565bb111e6441779543a9be53a1")) {
                obj2 = "ed76b9ba34e9d906a041563de1b9c7d0bb0e38b4508ccae67c44db1727d58995";
                obj3 = "acf3ab39d7758e20924bd7ffe772f564d354f41a62c2d43596ffbe90603e32c7";
                obj4 = "0aa328818c5a7ae5124ce6123d76891671afbc28a4139b7e4f686ba160ea54ca";
                str5 = "/data/local/tmp/.phn110";
            } else if (str2.equals("6447aa46600fe5b7791549a8f8907e2a52809ec52be14acc110bf325947c7686") || str2.equals("d635a7b0ce2d0b427f31ff1e1b3e94f677dff66aac4507dbd381333f8020e655")) {
                obj2 = "ed76b9ba34e9d906a041563de1b9c7d0bb0e38b4508ccae67c44db1727d58995";
                obj3 = "acf3ab39d7758e20924bd7ffe772f564d354f41a62c2d43596ffbe90603e32c7";
                obj4 = "0aa328818c5a7ae5124ce6123d76891671afbc28a4139b7e4f686ba160ea54ca";
                str5 = "/data/local/tmp/.m1";
            } else if (str2.equals("9f439b1cc34d6b23fdbc6d18721c9575b38e06359f1d544692d58d2931018a53")) {
                obj2 = "ed76b9ba34e9d906a041563de1b9c7d0bb0e38b4508ccae67c44db1727d58995";
                obj3 = "acf3ab39d7758e20924bd7ffe772f564d354f41a62c2d43596ffbe90603e32c7";
                obj4 = "0aa328818c5a7ae5124ce6123d76891671afbc28a4139b7e4f686ba160ea54ca";
                str5 = "/data/local/tmp/.n6cn";
            } else if (str2.equals("d2795f8412f8459a793153db13bea1f306339eada8b905df150af8f107cc125b") || str2.equals("607fa8515d90a71e9800e30c58e6fc110410c6d5e11689250bad752e5ceb598c")) {
                obj2 = "ed76b9ba34e9d906a041563de1b9c7d0bb0e38b4508ccae67c44db1727d58995";
                obj3 = "acf3ab39d7758e20924bd7ffe772f564d354f41a62c2d43596ffbe90603e32c7";
                obj4 = "0aa328818c5a7ae5124ce6123d76891671afbc28a4139b7e4f686ba160ea54ca";
                str5 = "/data/local/tmp/.v98260";
            } else if (str2.equals("5c467cc2696c3b8aaee6143f143a221a1f920cdab2e22d818bccc00b1d07a70b")) {
                obj2 = "ed76b9ba34e9d906a041563de1b9c7d0bb0e38b4508ccae67c44db1727d58995";
                obj3 = "acf3ab39d7758e20924bd7ffe772f564d354f41a62c2d43596ffbe90603e32c7";
                obj4 = "0aa328818c5a7ae5124ce6123d76891671afbc28a4139b7e4f686ba160ea54ca";
                str5 = "/data/local/tmp/.k13";
            } else if (str2.equals("3a1d4f44ba9fa907c071f637bf4ed2d2b4f037739899779d3d7b81e3c19f61f9")) {
                obj2 = "ed76b9ba34e9d906a041563de1b9c7d0bb0e38b4508ccae67c44db1727d58995";
                obj3 = "acf3ab39d7758e20924bd7ffe772f564d354f41a62c2d43596ffbe90603e32c7";
                obj4 = "0aa328818c5a7ae5124ce6123d76891671afbc28a4139b7e4f686ba160ea54ca";
                str5 = "/data/local/tmp/.k12";
            } else if (str2.equals("4e3a8b2c91e85e8641463c9a033e392f98d1edb579b13f110b5d86614ee94bbf")) {
                obj2 = "ed76b9ba34e9d906a041563de1b9c7d0bb0e38b4508ccae67c44db1727d58995";
                obj3 = "acf3ab39d7758e20924bd7ffe772f564d354f41a62c2d43596ffbe90603e32c7";
                obj4 = "0aa328818c5a7ae5124ce6123d76891671afbc28a4139b7e4f686ba160ea54ca";
                str5 = "/data/local/tmp/.k11";
            } else if (str2.equals("13122496cc8a268b47449912bf15a3767d2e341d075ee8ae15f18d722a2929ec") || str2.equals("d61c7870c3a50c548aec2f19ec143d5b72705bf5e90de6e443f2ee1c8e9896fa")) {
                obj2 = "ed76b9ba34e9d906a041563de1b9c7d0bb0e38b4508ccae67c44db1727d58995";
                obj3 = "acf3ab39d7758e20924bd7ffe772f564d354f41a62c2d43596ffbe90603e32c7";
                obj4 = "0aa328818c5a7ae5124ce6123d76891671afbc28a4139b7e4f686ba160ea54ca";
                str5 = "/data/local/tmp/.k10";
            } else if (str2.equals("e89a8260e2eb9442f6142cea24644fd7e5ccc50b568c5849965dc91048aab977")) {
                obj2 = "ed76b9ba34e9d906a041563de1b9c7d0bb0e38b4508ccae67c44db1727d58995";
                obj3 = "acf3ab39d7758e20924bd7ffe772f564d354f41a62c2d43596ffbe90603e32c7";
                obj4 = "0aa328818c5a7ae5124ce6123d76891671afbc28a4139b7e4f686ba160ea54ca";
                str5 = "/data/local/tmp/.k9";
            } else if (str2.equals("0aa328818c5a7ae5124ce6123d76891671afbc28a4139b7e4f686ba160ea54ca")) {
                obj2 = "ed76b9ba34e9d906a041563de1b9c7d0bb0e38b4508ccae67c44db1727d58995";
                obj3 = "acf3ab39d7758e20924bd7ffe772f564d354f41a62c2d43596ffbe90603e32c7";
                obj4 = "0aa328818c5a7ae5124ce6123d76891671afbc28a4139b7e4f686ba160ea54ca";
                str5 = "/data/local/tmp/.k8";
            } else if (str2.equals("acf3ab39d7758e20924bd7ffe772f564d354f41a62c2d43596ffbe90603e32c7")) {
                obj2 = "ed76b9ba34e9d906a041563de1b9c7d0bb0e38b4508ccae67c44db1727d58995";
                obj3 = "acf3ab39d7758e20924bd7ffe772f564d354f41a62c2d43596ffbe90603e32c7";
                obj4 = "0aa328818c5a7ae5124ce6123d76891671afbc28a4139b7e4f686ba160ea54ca";
                str5 = "/data/local/tmp/.k7";
            } else if (str2.equals("ed76b9ba34e9d906a041563de1b9c7d0bb0e38b4508ccae67c44db1727d58995")) {
                obj2 = "ed76b9ba34e9d906a041563de1b9c7d0bb0e38b4508ccae67c44db1727d58995";
                obj3 = "acf3ab39d7758e20924bd7ffe772f564d354f41a62c2d43596ffbe90603e32c7";
                obj4 = "0aa328818c5a7ae5124ce6123d76891671afbc28a4139b7e4f686ba160ea54ca";
                str5 = "/data/local/tmp/.k5";
            } else if (str2.equals(obj)) {
                obj = obj;
                obj2 = "ed76b9ba34e9d906a041563de1b9c7d0bb0e38b4508ccae67c44db1727d58995";
                obj3 = "acf3ab39d7758e20924bd7ffe772f564d354f41a62c2d43596ffbe90603e32c7";
                obj4 = "0aa328818c5a7ae5124ce6123d76891671afbc28a4139b7e4f686ba160ea54ca";
                str5 = "/data/local/tmp/.n6g";
            } else if (str2.equals(obj5)) {
                obj = obj;
                obj5 = obj5;
                obj2 = "ed76b9ba34e9d906a041563de1b9c7d0bb0e38b4508ccae67c44db1727d58995";
                obj3 = "acf3ab39d7758e20924bd7ffe772f564d354f41a62c2d43596ffbe90603e32c7";
                obj4 = "0aa328818c5a7ae5124ce6123d76891671afbc28a4139b7e4f686ba160ea54ca";
                str5 = "/data/local/tmp/.n6f";
            } else {
                obj2 = "ed76b9ba34e9d906a041563de1b9c7d0bb0e38b4508ccae67c44db1727d58995";
                obj3 = "acf3ab39d7758e20924bd7ffe772f564d354f41a62c2d43596ffbe90603e32c7";
                obj4 = "0aa328818c5a7ae5124ce6123d76891671afbc28a4139b7e4f686ba160ea54ca";
                if (ArraysKt.toSet(new String[]{"04c3a539c38967fbb47bab04c1a695b46d434287e86fdb1f1453a22659508ac9", "0015eaeca7e9dfb666039fa8dec3716819902f2fa7a173b6afe4a1a1dcfca4f7", "3fab5388cc90cb8dbcf3028468c8d0dc5308c19f2c62ca2c31337d27cc105d37", "ded7604b6aa8b7803ef379a135240f85f5149db2b0919fae67fdab9d079874a8"}).contains(str2) || Intrinsics.areEqual(str, "n6root")) {
                    obj = obj;
                    obj5 = obj5;
                    obj = obj;
                    obj5 = obj5;
                    str5 = "/data/local/tmp/.n6root";
                } else {
                    obj = obj;
                    obj5 = obj5;
                    str5 = "/tmp/.n6root";
                }
            }
            obj2 = "ed76b9ba34e9d906a041563de1b9c7d0bb0e38b4508ccae67c44db1727d58995";
            obj3 = "acf3ab39d7758e20924bd7ffe772f564d354f41a62c2d43596ffbe90603e32c7";
            obj4 = "0aa328818c5a7ae5124ce6123d76891671afbc28a4139b7e4f686ba160ea54ca";
        } else {
            String str6 = !StringsKt.isBlank(str3) ? str3 : null;
            if (str6 == null) {
                obj = "7721d58e0fc0c787adf0cf90615c98cd8f034697333051df4e14534cd92f0c60";
                if (str2.equals("694ec6554c161374c74bbfeb9fa4a186937bcd2916198556805465e83caa2126")) {
                    str5 = "/data/local/tmp/.rmx5200";
                } else if (str2.equals("1ec3e5987670fdc0e8446d8545dc328b39e6b920aaf678f555d977cf218a99fc")) {
                    str5 = "/data/local/tmp/.pma110";
                } else if (str2.equals("c3863077736b6078b4bc8631b21c5547a2976c8e28e6267071a30f0cc182153c")) {
                    str5 = "/data/local/tmp/.opd2515";
                } else if (str2.equals("7d4888356b8010c8e73f5c518933f9ec2e3f8e2558fa7b600fe9f929f2c32836")) {
                    str5 = "/data/local/tmp/.rmx5210";
                } else if (str2.equals("6995e11be7357161fb4b9e1da0c5c03df382db4df04b039630d742973f06fe40")) {
                    obj2 = "ed76b9ba34e9d906a041563de1b9c7d0bb0e38b4508ccae67c44db1727d58995";
                    obj3 = "acf3ab39d7758e20924bd7ffe772f564d354f41a62c2d43596ffbe90603e32c7";
                    obj4 = "0aa328818c5a7ae5124ce6123d76891671afbc28a4139b7e4f686ba160ea54ca";
                    str5 = "/data/local/tmp/.phn110";
                } else {
                    obj2 = "ed76b9ba34e9d906a041563de1b9c7d0bb0e38b4508ccae67c44db1727d58995";
                    obj3 = "acf3ab39d7758e20924bd7ffe772f564d354f41a62c2d43596ffbe90603e32c7";
                    obj4 = "0aa328818c5a7ae5124ce6123d76891671afbc28a4139b7e4f686ba160ea54ca";
                    str5 = "/data/local/tmp/.phn110";
                }
            } else {
                String str7 = str6;
                obj = "7721d58e0fc0c787adf0cf90615c98cd8f034697333051df4e14534cd92f0c60";
                str5 = str7;
            }
            obj2 = "ed76b9ba34e9d906a041563de1b9c7d0bb0e38b4508ccae67c44db1727d58995";
            obj3 = "acf3ab39d7758e20924bd7ffe772f564d354f41a62c2d43596ffbe90603e32c7";
            obj4 = "0aa328818c5a7ae5124ce6123d76891671afbc28a4139b7e4f686ba160ea54ca";
        }
        boolean z = str2.equals("9f439b1cc34d6b23fdbc6d18721c9575b38e06359f1d544692d58d2931018a53") || str5.equals("/data/local/tmp/.n6cn");
        if (str4 == null) {
            strConcat = "/data/local/tmp/su";
            if (!z) {
                if (!str2.equals("6447aa46600fe5b7791549a8f8907e2a52809ec52be14acc110bf325947c7686") || str2.equals("d635a7b0ce2d0b427f31ff1e1b3e94f677dff66aac4507dbd381333f8020e655") || str5.equals("/data/local/tmp/.m1")) {
                    strConcat = "/data/local/tmp/.m1/su";
                } else if (str2.equals("d2795f8412f8459a793153db13bea1f306339eada8b905df150af8f107cc125b") || str2.equals("607fa8515d90a71e9800e30c58e6fc110410c6d5e11689250bad752e5ceb598c") || str5.equals("/data/local/tmp/.v98260")) {
                    strConcat = "/data/local/tmp/.v98260/su";
                } else if (str2.equals("5c467cc2696c3b8aaee6143f143a221a1f920cdab2e22d818bccc00b1d07a70b") || str5.equals("/data/local/tmp/.k13")) {
                    strConcat = "/data/local/tmp/.k13/su";
                } else if (str2.equals("3a1d4f44ba9fa907c071f637bf4ed2d2b4f037739899779d3d7b81e3c19f61f9") || str5.equals("/data/local/tmp/.k12")) {
                    strConcat = "/data/local/tmp/.k12/su";
                } else if (str2.equals("4e3a8b2c91e85e8641463c9a033e392f98d1edb579b13f110b5d86614ee94bbf") || str5.equals("/data/local/tmp/.k11")) {
                    strConcat = "/data/local/tmp/.k11/su";
                } else if (str2.equals("13122496cc8a268b47449912bf15a3767d2e341d075ee8ae15f18d722a2929ec") || str2.equals("d61c7870c3a50c548aec2f19ec143d5b72705bf5e90de6e443f2ee1c8e9896fa") || str5.equals("/data/local/tmp/.k10")) {
                    strConcat = "/data/local/tmp/.k10/su";
                } else if (str2.equals("e89a8260e2eb9442f6142cea24644fd7e5ccc50b568c5849965dc91048aab977") || str5.equals("/data/local/tmp/.k9")) {
                    strConcat = "/data/local/tmp/.k9/su";
                } else if (str2.equals(obj4) || str5.equals("/data/local/tmp/.k8")) {
                    strConcat = "/data/local/tmp/.k8/su";
                } else if (str2.equals(obj3) || str5.equals("/data/local/tmp/.k7")) {
                    strConcat = "/data/local/tmp/.k7/su";
                } else if (str2.equals(obj2) || str5.equals("/data/local/tmp/.k5")) {
                    strConcat = "/data/local/tmp/.k5/su";
                } else if (K_WORK_DIR_REGEX.matches(str5)) {
                    strConcat = str5.concat("/su");
                } else if (str2.equals(obj) || str5.equals("/data/local/tmp/.n6g")) {
                    strConcat = "/data/local/tmp/.n6g/su";
                } else if (str2.equals(obj5) || str5.equals("/data/local/tmp/.n6f")) {
                    strConcat = "/data/local/tmp/.n6f/su";
                }
            }
        } else {
            strConcat = StringsKt.isBlank(str4) ? null : str4;
            if (strConcat == null) {
                strConcat = "/data/local/tmp/su";
                if (!z) {
                    if (str2.equals("6447aa46600fe5b7791549a8f8907e2a52809ec52be14acc110bf325947c7686")) {
                        strConcat = "/data/local/tmp/.m1/su";
                    } else {
                        strConcat = "/data/local/tmp/.m1/su";
                    }
                }
            }
        }
        String str8 = strConcat;
        String str9 = z ? "/tmp/.n6cn" : str5;
        String strConcat2 = str9.concat("/status");
        String strConcat3 = str9.concat("/run.log");
        String strConcat4 = str9.concat("/chain.log");
        Paths paths = new Paths();
        paths.workDir = str5;
        paths.statusFile = strConcat2;
        paths.runLogFile = strConcat3;
        paths.suPath = str8;
        paths.chainLogFile = strConcat4;
        VarHandle.storeStoreFence();
        return paths;
    }

    public static boolean suSizeAllowed(long j) {
        return 1 <= j && j < 4194305;
    }

    public static boolean usesN6PreStaging(String str, String str2) {
        return str.equals("n6root") || RuntimePackageKt.VIVO_N6ROOT_PRELOAD_HASHES.contains(str2) || ArraysKt.toSet(new String[]{"eebcfa7c5997c5c929434ef2d7eabf92a0a240f6be26bef6248360bbf904ffd3", "0a53ee60478ebd702da0b973393503911b2b7e227f226da6de90697032295195"}).contains(str2);
    }

    public static void writeCarrierBootRecord$default(File file, String str, String str2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strM = ErrorCode$EnumUnboxingLocalUtility.m(str2, str);
        if (!BOOT_ID_REGEX.matches(strM)) {
            Util$$ExternalSyntheticLambda2.m("Invalid boot_id");
            return;
        }
        if (!ErrorCode$EnumUnboxingLocalUtility.m726m("^[a-f0-9]{64}$", str2)) {
            Util$$ExternalSyntheticLambda2.m("Invalid payload hash");
            return;
        }
        String string = new JSONObject().put("bootId", strM).put("payloadHash", str2).put("firedAtMs", jCurrentTimeMillis).toString();
        string.getClass();
        SimUpgrade simUpgrade = JobStore.Companion;
        SimUpgrade.atomic(file, string);
    }
}
