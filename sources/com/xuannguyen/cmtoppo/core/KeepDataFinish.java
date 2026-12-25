package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import com.xuannguyen.cmtoppo.service.ServiceClient$post$1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.ReversedListReadOnly;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__IndentKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class KeepDataFinish {
    public static final Set temporarySuHashes = ArraysKt.toSet(new String[]{"3109b77e5fed42bac83ec60dbcbbbed7884411dbe199d7befffb0fa9835920d3", "d73804baa7276c997bfb1748972363bd36e724109361708d6d83875a75581428", "cc8f6b8f88cc101ac74c03989128880b5c48ed9d4fc08ced273d768b2086aad5", "8172626391dea87597d7a0ab3eb0ebd9069f8339fc97f8cbb981d5dc724e140f", "56d3f74f6c14a3a123f9c4952b6e4fb979e37789b11b490af3e24393d9c287bb", "58d2aed03c24df296bd3a39a076f1ff3dbbad9c660d327c3bef71533671894d7", "3c8d24dd493620f7dabe6b1ad5d03412466785c2e94a57a4ec09241cd65f6711", "b573b3afea90544f3c80aba4c4dd3d919a46954879bcafeb603c6249d8e010aa"});
    public static final Set knownPreloadStagingHashes = ArraysKt.toSet(new String[]{"eebcfa7c5997c5c929434ef2d7eabf92a0a240f6be26bef6248360bbf904ffd3", "0a53ee60478ebd702da0b973393503911b2b7e227f226da6de90697032295195", "04c3a539c38967fbb47bab04c1a695b46d434287e86fdb1f1453a22659508ac9", "694ec6554c161374c74bbfeb9fa4a186937bcd2916198556805465e83caa2126", "1ec3e5987670fdc0e8446d8545dc328b39e6b920aaf678f555d977cf218a99fc", "c3863077736b6078b4bc8631b21c5547a2976c8e28e6267071a30f0cc182153c", "7d4888356b8010c8e73f5c518933f9ec2e3f8e2558fa7b600fe9f929f2c32836", "6995e11be7357161fb4b9e1da0c5c03df382db4df04b039630d742973f06fe40", "e71e97e8032ec2f80877b0ea3ef2c1c3bbe2e565bb111e6441779543a9be53a1", "f079fabf2905f4ab6b4f6e8c8e5525fafd4dd933f736df2354fc9c5ae3ea1de0", "7721d58e0fc0c787adf0cf90615c98cd8f034697333051df4e14534cd92f0c60", "ed76b9ba34e9d906a041563de1b9c7d0bb0e38b4508ccae67c44db1727d58995", "acf3ab39d7758e20924bd7ffe772f564d354f41a62c2d43596ffbe90603e32c7", "0015eaeca7e9dfb666039fa8dec3716819902f2fa7a173b6afe4a1a1dcfca4f7", "3fab5388cc90cb8dbcf3028468c8d0dc5308c19f2c62ca2c31337d27cc105d37", "ded7604b6aa8b7803ef379a135240f85f5149db2b0919fae67fdab9d079874a8", "0aa328818c5a7ae5124ce6123d76891671afbc28a4139b7e4f686ba160ea54ca", "e89a8260e2eb9442f6142cea24644fd7e5ccc50b568c5849965dc91048aab977", "13122496cc8a268b47449912bf15a3767d2e341d075ee8ae15f18d722a2929ec", "d61c7870c3a50c548aec2f19ec143d5b72705bf5e90de6e443f2ee1c8e9896fa", "4e3a8b2c91e85e8641463c9a033e392f98d1edb579b13f110b5d86614ee94bbf", "3a1d4f44ba9fa907c071f637bf4ed2d2b4f037739899779d3d7b81e3c19f61f9", "5c467cc2696c3b8aaee6143f143a221a1f920cdab2e22d818bccc00b1d07a70b", "6447aa46600fe5b7791549a8f8907e2a52809ec52be14acc110bf325947c7686", "d635a7b0ce2d0b427f31ff1e1b3e94f677dff66aac4507dbd381333f8020e655", "9f439b1cc34d6b23fdbc6d18721c9575b38e06359f1d544692d58d2931018a53", "d2795f8412f8459a793153db13bea1f306339eada8b905df150af8f107cc125b", "607fa8515d90a71e9800e30c58e6fc110410c6d5e11689250bad752e5ceb598c"});
    public static final Regex K_SU_REGEX = new Regex("^/data/local/tmp/\\.((?:k|m)\\d+|v98260)/su$");

    public static String backupNameFor(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -904661489) {
            if (iHashCode != -904631698) {
                if (iHashCode == -238698636 && str.equals("/data/local/tmp/su")) {
                    return "su.disabled";
                }
            } else if (str.equals("/data/local/tmp/.n6g/su")) {
                return "n6g-su.disabled";
            }
        } else if (str.equals("/data/local/tmp/.n6f/su")) {
            return "n6f-su.disabled";
        }
        MatcherMatchResult matcherMatchResultMatchEntire = K_SU_REGEX.matchEntire(str);
        if (matcherMatchResultMatchEntire == null) {
            throw new IllegalStateException("Unsupported persistent launcher path: ".concat(str).toString());
        }
        return ((ReversedListReadOnly) matcherMatchResultMatchEntire.getGroupValues()).get(1) + "-su.disabled";
    }

    public static boolean recognizedSu(String str, int i, long j, String str2) {
        if ((i != 2000 && i != 0) || j != 1) {
            return false;
        }
        if (temporarySuHashes.contains(str)) {
            return true;
        }
        return str2 != null && ErrorCode$EnumUnboxingLocalUtility.m726m("[a-f0-9]{64}", str2) && str.equals(str2);
    }

    public static String retireOnlyScript$default(String str, String str2, String str3, String str4, String str5, List list) throws Throwable {
        String strJoinToString$default;
        list.getClass();
        Throwable th = null;
        if (str2 != null && !ErrorCode$EnumUnboxingLocalUtility.m726m("[a-f0-9]{64}", str2)) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return null;
        }
        if (str3 != null && !validBootStamp(str3)) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return null;
        }
        if (!ErrorCode$EnumUnboxingLocalUtility.m726m("/data/local/tmp/cmt-finish-[a-f0-9-]{36}", str4)) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return null;
        }
        if (str5 != null && !ErrorCode$EnumUnboxingLocalUtility.m726m("[a-f0-9]{64}", str5)) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return null;
        }
        if (!list.isEmpty()) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add((String) ((Pair) it.next()).first);
            }
            if (CollectionsKt.distinct(arrayList).size() == list.size()) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    Pair pair = (Pair) it2.next();
                    String str6 = (String) pair.first;
                    String str7 = (String) pair.second;
                    if (!TemporaryRootCleanup.persistentLaunchers.contains(str6)) {
                        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                        return null;
                    }
                    if (str7 != null && !ErrorCode$EnumUnboxingLocalUtility.m726m("[a-f0-9]{64}", str7)) {
                        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                        return null;
                    }
                }
                ServiceClient$post$1 serviceClient$post$1 = new ServiceClient$post$1(1, ShellBridge.Companion, ShellBridge.Companion.class, "quote", "quote(Ljava/lang/String;)Ljava/lang/String;", 0, (byte) 12);
                String strJoinToString$default2 = CollectionsKt.joinToString$default(UnsignedKt.getIndices(list), "; ", null, null, new RomArchive$$ExternalSyntheticLambda2((byte) 10), 30);
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list));
                int i = 0;
                int i2 = 0;
                for (Object obj : list) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        Throwable th2 = th;
                        UnsignedKt.throwIndexOverflow();
                        throw th2;
                    }
                    String str8 = (String) ((Pair) obj).first;
                    String strBackupNameFor = backupNameFor(str8);
                    StringBuilder sb = new StringBuilder("if test \"${su_moved_");
                    sb.append(i2);
                    sb.append("}\" = 1 && test ! -e \"");
                    sb.append(str8);
                    sb.append("\" && test ! -L \"");
                    ObjectListKt$$ExternalSyntheticOutline0.m(sb, str8, "\"; then mv \"$backup/", strBackupNameFor, "\" \"");
                    sb.append(str8);
                    sb.append("\" || true; fi");
                    arrayList2.add(sb.toString());
                    i2 = i3;
                    th = th;
                }
                Throwable th3 = th;
                String strJoinToString$default3 = CollectionsKt.joinToString$default(arrayList2, "\n", null, null, null, 62);
                if (list.isEmpty()) {
                    strJoinToString$default = "printf 'CMT_TEMP_ROOT_UNKNOWN_OR_ABSENT: preserved\\n'";
                    break;
                }
                Iterator it3 = list.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        strJoinToString$default = "printf 'CMT_TEMP_ROOT_UNKNOWN_OR_ABSENT: preserved\\n'";
                        break;
                    }
                    if (((Pair) it3.next()).second != null) {
                        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list));
                        for (Iterator it4 = list.iterator(); it4.hasNext(); it4 = it4) {
                            Object next = it4.next();
                            int i4 = i + 1;
                            if (i < 0) {
                                UnsignedKt.throwIndexOverflow();
                                throw th3;
                            }
                            Pair pair2 = (Pair) next;
                            String str9 = (String) pair2.first;
                            String str10 = (String) pair2.second;
                            arrayList3.add(str10 == null ? ObjectListKt$$ExternalSyntheticOutline0.m("if test -e \"", str9, "\" || test -L \"", str9, "\"; then exit 1; fi") : StringsKt__IndentKt.trimIndent("\n                    su=" + str9 + "\n                    if test -e \"$su\" || test -L \"$su\"; then\n                      if test -f \"$su\" && test ! -L \"$su\"; then\n                        su_meta=\"$(stat -c '%u:%h' \"$su\" 2>/dev/null || true)\"\n                        if test -n \"$su_meta\"; then\n                          test \"$su_meta\" = 2000:1 || test \"$su_meta\" = 0:1\n                          su_hash=\"$(sha256sum \"$su\" 2>/dev/null | cut -d ' ' -f 1 || true)\"\n                          if test -n \"$su_hash\"; then\n                            test \"$su_hash\" = " + serviceClient$post$1.invoke(str10) + "\n                            if mv \"$su\" \"$backup/" + backupNameFor(str9) + "\" 2>/dev/null; then\n                              su_moved_" + i + "=1\n                              moved_any=1\n                            else\n                              if test -e \"$su\" || test -L \"$su\"; then exit 1; fi\n                            fi\n                          else\n                            if test -e \"$su\" || test -L \"$su\"; then exit 1; fi\n                          fi\n                        else\n                          if test -e \"$su\" || test -L \"$su\"; then exit 1; fi\n                        fi\n                      else\n                        if test -e \"$su\" || test -L \"$su\"; then exit 1; fi\n                      fi\n                    fi\n                    "));
                            i = i4;
                        }
                        strJoinToString$default = CollectionsKt.joinToString$default(arrayList3, "\n", null, null, null, 62);
                        break;
                    }
                }
                Object objInvoke = serviceClient$post$1.invoke(str4);
                Object obj2 = ((Pair) CollectionsKt.first(list)).first;
                String strTrimIndent = str3 != null ? StringsKt__IndentKt.trimIndent("\n            if test -x \"$base/keep-finish\" && test ! -L \"$base/keep-finish\"; then\n              boot_actual=\"$(\"$base/keep-finish\" boot-stamp 2>/dev/null || true)\"\n              if test -n \"$boot_actual\"; then\n                test \"$boot_actual\" = " + serviceClient$post$1.invoke(str3) + "\n              else\n                if test -e \"$base/keep-finish\" || test -L \"$base/keep-finish\"; then exit 1; fi\n              fi\n            fi\n            ") : "";
                String strTrimIndent2 = str2 != null ? StringsKt__IndentKt.trimIndent("\n            if test -d \"$base\" && test ! -L \"$base\" && test -f \"$base/cmt-core\" && test ! -L \"$base/cmt-core\"; then\n              core_hash=\"$(sha256sum \"$base/cmt-core\" 2>/dev/null | cut -d ' ' -f 1 || true)\"\n              if test -n \"$core_hash\"; then\n                test \"$core_hash\" = " + serviceClient$post$1.invoke(str2) + "\n              else\n                if test -e \"$base/cmt-core\" || test -L \"$base/cmt-core\"; then exit 1; fi\n              fi\n            fi\n            ") : "";
                String strTrimIndent3 = str5 == null ? "" : StringsKt__IndentKt.trimIndent("\n            if test -f \"$n6\" && test ! -L \"$n6\" && test \"$(stat -c '%u:%h' \"$n6\" 2>/dev/null || true)\" = 2000:1; then\n              if test \"$(sha256sum \"$n6\" 2>/dev/null | cut -d ' ' -f 1 || true)\" = " + serviceClient$post$1.invoke(str5) + "; then\n                if mv \"$n6\" \"$backup/n6pre.so.disabled\" 2>/dev/null; then\n                  n6_moved=1\n                  moved_any=1\n                else\n                  if test -e \"$n6\" || test -L \"$n6\"; then exit 1; fi\n                fi\n              fi\n            fi\n            ");
                String strTrimIndent4 = str != null ? StringsKt__IndentKt.trimIndent("\n            test ! -L " + serviceClient$post$1.invoke(str.concat("/keep-finish.backup")) + "\n            if test \"$moved_any\" = 1 || test ! -s " + serviceClient$post$1.invoke(str.concat("/keep-finish.backup")) + "; then\n              printf '%s\\n' \"$backup\" > " + serviceClient$post$1.invoke(str.concat("/keep-finish.backup")) + "\n              chmod 644 " + serviceClient$post$1.invoke(str.concat("/keep-finish.backup")) + "\n            fi\n            ") : "";
                String strJoinToString$default4 = CollectionsKt.joinToString$default(TemporaryRootCleanup.n6SidecarPaths, " ", null, null, null, 62);
                StringBuilder sb2 = new StringBuilder("\n            set -eu\n            base=/data/local/tmp/cmtoppo-core\n            backup=");
                sb2.append(objInvoke);
                sb2.append("\n            su=");
                sb2.append(obj2);
                sb2.append("\n            n6=/data/local/tmp/n6pre.so\n            pin=/data/local/tmp/.cmt-temp-su.sha256\n            ");
                ObjectListKt$$ExternalSyntheticOutline0.m(sb2, strTrimIndent, "\n            ", strTrimIndent2, "\n            umask 077\n            mkdir -p \"$backup\"\n            chmod 700 \"$backup\"\n            core_moved=0; n6_moved=0; moved_any=0; ");
                ObjectListKt$$ExternalSyntheticOutline0.m(sb2, strJoinToString$default2, "\n            rollback() {\n              rc=$?\n              trap - EXIT HUP INT TERM\n              ", strJoinToString$default3, "\n              if test \"$n6_moved\" = 1 && test ! -e \"$n6\" && test ! -L \"$n6\"; then mv \"$backup/n6pre.so.disabled\" \"$n6\" || true; fi\n              if test \"$core_moved\" = 1 && test ! -e \"$base\" && test ! -L \"$base\"; then mv \"$backup/cmtoppo-core\" \"$base\" || true; fi\n              printf 'CMT_TEMP_ROOT_RETIRE_FAILED: backup=%s\\n' \"$backup\"\n              test \"$rc\" != 0 || rc=1\n              exit \"$rc\"\n            }\n            trap rollback EXIT HUP INT TERM\n            ");
                ObjectListKt$$ExternalSyntheticOutline0.m(sb2, strJoinToString$default, "\n            ", strTrimIndent3, "\n            if test -f \"$pin\" && test ! -L \"$pin\" && test \"$(stat -c '%u:%h' \"$pin\" 2>/dev/null || true)\" = 2000:1; then rm -f \"$pin\"; fi\n            pkl=/data/local/tmp/pkl\n            if test -f \"$pkl\" && test ! -L \"$pkl\"; then rm -f \"$pkl\" || true; fi\n            if test -d \"$base\" && test ! -L \"$base\"; then\n              if mv \"$base\" \"$backup/cmtoppo-core\" 2>/dev/null; then\n                core_moved=1\n                moved_any=1\n              else\n                if test -e \"$base\" || test -L \"$base\"; then exit 1; fi\n              fi\n            fi\n            ");
                sb2.append(strTrimIndent4);
                sb2.append("\n            sync\n            trap - EXIT HUP INT TERM\n            for sidecar in ");
                sb2.append(strJoinToString$default4);
                sb2.append("; do\n              if test -e \"$sidecar\" && test ! -L \"$sidecar\"; then rm -rf \"$sidecar\" || true; fi\n            done\n            for kdir in /data/local/tmp/.k[0-9]* /data/local/tmp/.m[0-9]*; do\n              if test -e \"$kdir\" && test ! -L \"$kdir\"; then rm -rf \"$kdir\" || true; fi\n            done\n            for sc in /data/local/tmp/.sc[0-9]* /data/local/tmp/.sc_n6cn_*; do\n              if test -f \"$sc\" && test ! -L \"$sc\"; then rm -f \"$sc\" || true; fi\n            done\n            chown -R 2000:2000 \"$backup\" 2>/dev/null || true\n            sync\n            printf 'CMT_TEMP_ROOT_ARCHIVED: %s\\n' \"$backup\"\n            exit 0\n        ");
                return StringsKt__IndentKt.trimIndent(sb2.toString()).concat("\n");
            }
        }
        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
        return null;
    }

    public static boolean validBootStamp(String str) {
        str.getClass();
        Long longOrNull = StringsKt__StringsJVMKt.toLongOrNull(10, StringsKt.removePrefix("btime:", str));
        if (longOrNull == null) {
            return false;
        }
        long jLongValue = longOrNull.longValue();
        if (jLongValue <= 0) {
            return false;
        }
        StringBuilder sb = new StringBuilder("btime:");
        sb.append(jLongValue);
        return str.equals(sb.toString());
    }
}
