package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.ReversedListReadOnly;
import kotlin.collections.SetsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.Charsets;
import kotlin.text.LinesIterator;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public abstract class SuperLayoutProbe {
    public static final LinkedHashMap FALLBACK_DISK_PART_REGEX;
    public static final List FALLBACK_SYS_BLOCK_DISKS;
    public static final Regex WHITESPACE_REGEX = new Regex("\\s+");
    public static final Regex TRAILING_DIGITS_REGEX = new Regex("[0-9]+$");
    public static final Regex DEV_BLOCK_NODE_REGEX = new Regex("^/dev/block/([a-z]+[0-9]+)$");
    public static final Regex BARE_BLOCK_NODE_REGEX = new Regex("^[a-z]+[0-9]+$");
    public static final Regex SD_PART_REGEX = new Regex("^sd[a-z][0-9]+$");
    public static final Regex SD_ABC_DISK_REGEX = new Regex("^sd[abc]$");
    public static final Regex SUPER_DISK_PATH_REGEX = new Regex("^/dev/block/sd[abc][1-9][0-9]*$");

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class Result {
        public Long diskBytes;
        public String diskName;
        public Long superBytes;
        public String superNode;
        public String superPath;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Result)) {
                return false;
            }
            Result result = (Result) obj;
            return Intrinsics.areEqual(this.superNode, result.superNode) && this.superPath.equals(result.superPath) && Intrinsics.areEqual(this.superBytes, result.superBytes) && Intrinsics.areEqual(this.diskName, result.diskName) && Intrinsics.areEqual(this.diskBytes, result.diskBytes);
        }

        public final int hashCode() {
            String str = this.superNode;
            int iM = ObjectListKt$$ExternalSyntheticOutline0.m((str == null ? 0 : str.hashCode()) * 31, 31, this.superPath);
            Long l = this.superBytes;
            int iHashCode = (iM + (l == null ? 0 : l.hashCode())) * 31;
            String str2 = this.diskName;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Long l2 = this.diskBytes;
            return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
        }

        public final String toString() {
            String str = this.superNode;
            String str2 = this.superPath;
            Long l = this.superBytes;
            String str3 = this.diskName;
            Long l2 = this.diskBytes;
            StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("Result(superNode=", str, ", superPath=", str2, ", superBytes=");
            sbM3m.append(l);
            sbM3m.append(", diskName=");
            sbM3m.append(str3);
            sbM3m.append(", diskBytes=");
            sbM3m.append(l2);
            sbM3m.append(")");
            return sbM3m.toString();
        }
    }

    static {
        List listListOf = UnsignedKt.listOf((Object[]) new String[]{"sda", "sdb", "sdc"});
        FALLBACK_SYS_BLOCK_DISKS = listListOf;
        int iMapCapacity = MapsKt__MapsKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf));
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (Object obj : listListOf) {
            linkedHashMap.put(obj, new Regex(ObjectListKt$$ExternalSyntheticOutline0.m("^", (String) obj, "[0-9]+$")));
        }
        FALLBACK_DISK_PART_REGEX = linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x0267  */
    /* JADX WARN: Code duplicated, block: B:130:0x027c  */
    /* JADX WARN: Code duplicated, block: B:136:0x0294 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:137:0x0296  */
    /* JADX WARN: Code duplicated, block: B:138:0x029c  */
    /* JADX WARN: Code duplicated, block: B:141:0x02a6 A[Catch: all -> 0x02b8, TryCatch #0 {all -> 0x02b8, blocks: (B:139:0x029e, B:141:0x02a6, B:142:0x02b0, B:143:0x02b7), top: B:160:0x029e }] */
    /* JADX WARN: Code duplicated, block: B:142:0x02b0 A[Catch: all -> 0x02b8, TryCatch #0 {all -> 0x02b8, blocks: (B:139:0x029e, B:141:0x02a6, B:142:0x02b0, B:143:0x02b7), top: B:160:0x029e }] */
    /* JADX WARN: Code duplicated, block: B:148:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:151:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:156:0x02d6 A[PHI: r0
      0x02d6: PHI (r0v23 java.lang.String) = (r0v22 java.lang.String), (r0v26 java.lang.String) binds: [B:150:0x02c4, B:155:0x02d4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:95:0x0194  */
    public static Result probe(FileBlockFsAdapter fileBlockFsAdapter, OemModel oemModel) {
        Object objCreateFailure;
        String str;
        Long lProbe$readNodeBytes;
        String str2;
        String str3;
        String str4;
        Regex regex;
        String str5;
        String str6;
        String str7;
        String strConcat;
        Object objCreateFailure2;
        String strRemovePrefix;
        String str8;
        String str9;
        Long longOrNull;
        Long l;
        Object objCreateFailure3;
        String str10;
        Pair pair;
        Object obj;
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        String str11 = null;
        try {
            String strResolveByName = fileBlockFsAdapter.resolveByName();
            objCreateFailure = strResolveByName != null ? StringsKt.trim(strResolveByName).toString() : null;
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        if (objCreateFailure instanceof kotlin.Result.Failure) {
            objCreateFailure = null;
        }
        String str12 = (String) objCreateFailure;
        String str13 = "";
        String str14 = str12 == null ? "" : str12;
        Regex regex2 = DEV_BLOCK_NODE_REGEX;
        MatcherMatchResult matcherMatchResultMatchEntire = regex2.matchEntire(str14);
        if (matcherMatchResultMatchEntire == null || (str = (String) ((ReversedListReadOnly) matcherMatchResultMatchEntire.getGroupValues()).get(1)) == null) {
            str = (str14.equals("super") || !BARE_BLOCK_NODE_REGEX.matches(str14)) ? null : str14;
        }
        if (str == null || (lProbe$readNodeBytes = probe$readNodeBytes(fileBlockFsAdapter, ref$BooleanRef, ref$ObjectRef, str)) == null) {
            lProbe$readNodeBytes = null;
            str2 = null;
        } else {
            str2 = str;
        }
        try {
            if (lProbe$readNodeBytes == null) {
                LinkedHashSet linkedHashSetLinkedSetOf = SetsKt.linkedSetOf("sda14");
                for (String str15 : fileBlockFsAdapter.listBlockNodes(null)) {
                    if (SD_PART_REGEX.matches(str15)) {
                        linkedHashSetLinkedSetOf.add(str15);
                    }
                }
                for (String str16 : FALLBACK_SYS_BLOCK_DISKS) {
                    Regex regex3 = (Regex) MapsKt__MapsKt.getValue(FALLBACK_DISK_PART_REGEX, str16);
                    for (String str17 : fileBlockFsAdapter.listBlockNodes(str16)) {
                        if (regex3.matches(str17)) {
                            linkedHashSetLinkedSetOf.add(str17);
                        }
                    }
                }
                Iterator it = linkedHashSetLinkedSetOf.iterator();
                it.getClass();
                String str18 = null;
                while (true) {
                    if (!it.hasNext()) {
                        str10 = str;
                        if (str18 == null) {
                            str3 = null;
                            pair = null;
                            break;
                        }
                        str3 = null;
                        pair = new Pair(str18, null);
                        break;
                    }
                    Object next = it.next();
                    next.getClass();
                    String str19 = (String) next;
                    String strReplace = TRAILING_DIGITS_REGEX.replace(str19, "");
                    str10 = str;
                    List<String> listListOf = UnsignedKt.listOf((Object[]) new String[]{fileBlockFsAdapter.readBlockAttr(str19, "uevent", str11), strReplace.length() > 0 ? fileBlockFsAdapter.readBlockAttr(str19, "uevent", strReplace) : str11});
                    if (!listListOf.isEmpty()) {
                        for (String str20 : listListOf) {
                            if (str20 != null) {
                                Iterator it2 = StringsKt.lineSequence(str20).iterator();
                                while (true) {
                                    LinesIterator linesIterator = (LinesIterator) it2;
                                    if (!linesIterator.hasNext()) {
                                        break;
                                    }
                                    if (Intrinsics.areEqual(StringsKt.trim((String) linesIterator.next()).toString(), "PARTNAME=super")) {
                                        Long lProbe$readNodeBytes2 = probe$readNodeBytes(fileBlockFsAdapter, ref$BooleanRef, ref$ObjectRef, str19);
                                        if (lProbe$readNodeBytes2 == null) {
                                            if (str18 != null) {
                                                break;
                                            }
                                            str18 = str19;
                                            break;
                                        }
                                        pair = new Pair(str19, lProbe$readNodeBytes2);
                                        str3 = null;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    str = str10;
                    str11 = null;
                }
                if (pair != null && ((obj = pair.second) != null || str10 == null)) {
                    lProbe$readNodeBytes = (Long) obj;
                    str4 = (String) pair.first;
                } else if (str10 != null) {
                    str4 = str10;
                }
                regex = SD_ABC_DISK_REGEX;
                int i = 3;
                if (str4 == null || oemModel == null) {
                    str5 = "";
                    str6 = str14;
                } else {
                    String strProbe$procText = probe$procText(ref$BooleanRef, ref$ObjectRef, fileBlockFsAdapter);
                    if (strProbe$procText == null) {
                        str5 = "";
                        str6 = str14;
                        str4 = str3;
                    } else {
                        String strRemovePrefix2 = StringsKt.removePrefix("/dev/block/", oemModel.disk);
                        if (regex.matches(strRemovePrefix2)) {
                            String strQuote = Pattern.quote(strRemovePrefix2);
                            strQuote.getClass();
                            Pattern patternCompile = Pattern.compile("^" + strQuote + "[1-9][0-9]*$");
                            patternCompile.getClass();
                            Set set = CollectionsKt.toSet(oemModel.getSupers());
                            ArrayList arrayList = new ArrayList();
                            Iterator it3 = StringsKt.lineSequence(strProbe$procText).iterator();
                            while (true) {
                                LinesIterator linesIterator2 = (LinesIterator) it3;
                                if (!linesIterator2.hasNext()) {
                                    break;
                                }
                                List listSplit = WHITESPACE_REGEX.split(StringsKt.trim((String) linesIterator2.next()).toString());
                                str13 = str13;
                                if (listSplit.size() == 4) {
                                    CharSequence charSequence = (CharSequence) listSplit.get(i);
                                    charSequence.getClass();
                                    if (patternCompile.matcher(charSequence).matches() && (longOrNull = StringsKt__StringsJVMKt.toLongOrNull((String) listSplit.get(2))) != null) {
                                        long jLongValue = longOrNull.longValue();
                                        if (jLongValue > 0) {
                                            try {
                                                objCreateFailure3 = Long.valueOf(Math.multiplyExact(jLongValue, 1024L));
                                            } catch (Throwable th2) {
                                                objCreateFailure3 = ResultKt.createFailure(th2);
                                            }
                                            if (objCreateFailure3 instanceof kotlin.Result.Failure) {
                                                objCreateFailure3 = null;
                                            }
                                            l = (Long) objCreateFailure3;
                                        } else {
                                            l = null;
                                        }
                                        if (l != null && set.contains(l)) {
                                            arrayList.add(listSplit.get(3));
                                        }
                                        str14 = str14;
                                        i = 3;
                                    }
                                }
                            }
                            str5 = str13;
                            str6 = str14;
                            str4 = (String) CollectionsKt.singleOrNull(arrayList);
                        } else {
                            str5 = "";
                            str6 = str14;
                            str4 = str3;
                        }
                    }
                    lProbe$readNodeBytes = probe$readNodeBytes(fileBlockFsAdapter, ref$BooleanRef, ref$ObjectRef, str4);
                }
                str7 = str4;
                strConcat = str6;
                if (regex2.matches(strConcat) || !Intrinsics.areEqual(str7, StringsKt.substringAfterLast$default(strConcat, '/'))) {
                    if (str7 != null) {
                        strConcat = "/dev/block/".concat(str7);
                    } else {
                        strConcat = str5;
                    }
                }
                if (SUPER_DISK_PATH_REGEX.matches(strConcat)) {
                    throw new IllegalStateException("engine_package_layout");
                }
                objCreateFailure2 = StringsKt.take(3, StringsKt.removePrefix("/dev/block/", strConcat));
                if (objCreateFailure2 instanceof kotlin.Result.Failure) {
                    objCreateFailure2 = null;
                }
                strRemovePrefix = (String) objCreateFailure2;
                if (strRemovePrefix != null) {
                    if (oemModel != null && (str9 = oemModel.disk) != null) {
                        strRemovePrefix = StringsKt.removePrefix("/dev/block/", str9);
                        str8 = regex.matches(strRemovePrefix) ? strRemovePrefix : null;
                    }
                }
                Long lProbe$readNodeBytes3 = probe$readNodeBytes(fileBlockFsAdapter, ref$BooleanRef, ref$ObjectRef, str8);
                Result result = new Result();
                result.superNode = str7;
                result.superPath = strConcat;
                result.superBytes = lProbe$readNodeBytes;
                result.diskName = str8;
                result.diskBytes = lProbe$readNodeBytes3;
                VarHandle.storeStoreFence();
                return result;
            }
            str3 = null;
            if (SUPER_DISK_PATH_REGEX.matches(strConcat)) {
                throw new IllegalStateException("engine_package_layout");
            }
            objCreateFailure2 = StringsKt.take(3, StringsKt.removePrefix("/dev/block/", strConcat));
            if (objCreateFailure2 instanceof kotlin.Result.Failure) {
                objCreateFailure2 = null;
            }
            strRemovePrefix = (String) objCreateFailure2;
            if (strRemovePrefix != null) {
                if (oemModel != null) {
                    strRemovePrefix = StringsKt.removePrefix("/dev/block/", str9);
                    if (regex.matches(strRemovePrefix)) {
                    }
                }
            }
            Long lProbe$readNodeBytes4 = probe$readNodeBytes(fileBlockFsAdapter, ref$BooleanRef, ref$ObjectRef, str8);
            Result result2 = new Result();
            result2.superNode = str7;
            result2.superPath = strConcat;
            result2.superBytes = lProbe$readNodeBytes;
            result2.diskName = str8;
            result2.diskBytes = lProbe$readNodeBytes4;
            VarHandle.storeStoreFence();
            return result2;
        } catch (Throwable th3) {
            objCreateFailure2 = ResultKt.createFailure(th3);
        }
        str4 = str2;
        regex = SD_ABC_DISK_REGEX;
        int i2 = 3;
        if (str4 == null) {
            str5 = "";
            str6 = str14;
        } else {
            str5 = "";
            str6 = str14;
        }
        str7 = str4;
        strConcat = str6;
        if (regex2.matches(strConcat)) {
            if (str7 != null) {
                strConcat = "/dev/block/".concat(str7);
            } else {
                strConcat = str5;
            }
        } else if (str7 != null) {
            strConcat = "/dev/block/".concat(str7);
        } else {
            strConcat = str5;
        }
    }

    public static final String probe$procText(Ref$BooleanRef ref$BooleanRef, Ref$ObjectRef ref$ObjectRef, FileBlockFsAdapter fileBlockFsAdapter) {
        Object objCreateFailure;
        Object objCreateFailure2;
        if (!ref$BooleanRef.element) {
            try {
                try {
                    objCreateFailure = FilesKt.readText(fileBlockFsAdapter.procPartitions, Charsets.UTF_8);
                } catch (Throwable th) {
                    objCreateFailure = ResultKt.createFailure(th);
                }
                if (objCreateFailure instanceof kotlin.Result.Failure) {
                    objCreateFailure = null;
                }
                objCreateFailure2 = (String) objCreateFailure;
            } catch (Throwable th2) {
                objCreateFailure2 = ResultKt.createFailure(th2);
            }
            ref$ObjectRef.element = objCreateFailure2 instanceof kotlin.Result.Failure ? null : objCreateFailure2;
            ref$BooleanRef.element = true;
        }
        return (String) ref$ObjectRef.element;
    }

    public static final Long probe$readNodeBytes(FileBlockFsAdapter fileBlockFsAdapter, Ref$BooleanRef ref$BooleanRef, Ref$ObjectRef ref$ObjectRef, String str) {
        Long longOrNull;
        Object objCreateFailure;
        String string;
        Long longOrNull2;
        Object objCreateFailure2;
        if (str == null || StringsKt.isBlank(str) || StringsKt.contains$default((CharSequence) str, '/')) {
            return null;
        }
        String strReplace = TRAILING_DIGITS_REGEX.replace(str, "");
        ListBuilder listBuilderCreateListBuilder = UnsignedKt.createListBuilder();
        listBuilderCreateListBuilder.add(fileBlockFsAdapter.readBlockAttr(str, "size", null));
        if (strReplace.length() > 0) {
            listBuilderCreateListBuilder.add(fileBlockFsAdapter.readBlockAttr(str, "size", strReplace));
        }
        ListIterator listIterator = UnsignedKt.build(listBuilderCreateListBuilder).listIterator(0);
        while (true) {
            ListBuilder.Itr itr = (ListBuilder.Itr) listIterator;
            if (itr.hasNext()) {
                String str2 = (String) itr.next();
                if (str2 != null && (string = StringsKt.trim(str2).toString()) != null && (longOrNull2 = StringsKt__StringsJVMKt.toLongOrNull(10, string)) != null) {
                    long jLongValue = longOrNull2.longValue();
                    if (jLongValue > 0) {
                        try {
                            objCreateFailure2 = Long.valueOf(Math.multiplyExact(jLongValue, 512L));
                        } catch (Throwable th) {
                            objCreateFailure2 = ResultKt.createFailure(th);
                        }
                        if (objCreateFailure2 instanceof kotlin.Result.Failure) {
                            objCreateFailure2 = null;
                        }
                        Long l = (Long) objCreateFailure2;
                        if (l != null) {
                            return Long.valueOf(l.longValue());
                        }
                    } else {
                        continue;
                    }
                }
            } else {
                String strProbe$procText = probe$procText(ref$BooleanRef, ref$ObjectRef, fileBlockFsAdapter);
                if (strProbe$procText == null || StringsKt.isBlank(str) || StringsKt.contains$default((CharSequence) str, '/')) {
                    return null;
                }
                Iterator it = StringsKt.lineSequence(strProbe$procText).iterator();
                while (true) {
                    LinesIterator linesIterator = (LinesIterator) it;
                    if (!linesIterator.hasNext()) {
                        return null;
                    }
                    List listSplit = WHITESPACE_REGEX.split(StringsKt.trim((String) linesIterator.next()).toString());
                    if (listSplit.size() == 4 && Intrinsics.areEqual(listSplit.get(3), str) && (longOrNull = StringsKt__StringsJVMKt.toLongOrNull((String) listSplit.get(2))) != null) {
                        long jLongValue2 = longOrNull.longValue();
                        if (jLongValue2 > 0) {
                            try {
                                objCreateFailure = Long.valueOf(Math.multiplyExact(jLongValue2, 1024L));
                            } catch (Throwable th2) {
                                objCreateFailure = ResultKt.createFailure(th2);
                            }
                            return (Long) (objCreateFailure instanceof kotlin.Result.Failure ? null : objCreateFailure);
                        }
                    }
                }
            }
        }
    }
}
