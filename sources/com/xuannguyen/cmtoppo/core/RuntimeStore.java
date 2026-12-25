package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.unit.DpKt;
import androidx.emoji2.text.flatbuffer.Table;
import androidx.tracing.Trace;
import com.xuannguyen.cmtoppo.download.RomSource;
import java.io.File;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyMap;
import kotlin.collections.EmptySet;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.builders.SetBuilder;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import kotlin.sequences.ConstrainedOnceSequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RuntimeStore {
    public final File current;
    public final File directory;
    public final String installationHash;
    public final byte[] licensePublicKey;
    public final File previous;
    public final byte[] publicKey;
    public final HashMap readCache;
    public final Object readCacheLock;
    public static final Object installationLock = new Object();
    public static final Set DYNAMIC_FLOWS = ArraysKt.toSet(new String[]{"cn_to_global", "global_to_cn", "global_upgrade", "global_repair", "device_policy", "super_sync"});

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class VerifiedFileCache {
        public final long length;
        public final long mtime;
        public final String path;
        public final LinkedHashMap rows;
        public final String sha256;

        public VerifiedFileCache(String str, long j, long j2, String str2, LinkedHashMap linkedHashMap) {
            this.path = str;
            this.mtime = j;
            this.length = j2;
            this.sha256 = str2;
            this.rows = linkedHashMap;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VerifiedFileCache)) {
                return false;
            }
            VerifiedFileCache verifiedFileCache = (VerifiedFileCache) obj;
            return this.path.equals(verifiedFileCache.path) && this.mtime == verifiedFileCache.mtime && this.length == verifiedFileCache.length && this.sha256.equals(verifiedFileCache.sha256) && this.rows.equals(verifiedFileCache.rows);
        }

        public final int hashCode() {
            return this.rows.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.length, ObjectListKt$$ExternalSyntheticOutline0.m(this.mtime, this.path.hashCode() * 31, 31), 31), 31, this.sha256);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("VerifiedFileCache(path=");
            sb.append(this.path);
            sb.append(", mtime=");
            sb.append(this.mtime);
            ErrorCode$EnumUnboxingLocalUtility.m(sb, ", length=", this.length, ", sha256=");
            sb.append(this.sha256);
            sb.append(", rows=");
            sb.append(this.rows);
            sb.append(")");
            return sb.toString();
        }
    }

    public RuntimeStore(File file, byte[] bArr, byte[] bArr2, String str) {
        file.getClass();
        str.getClass();
        this.directory = file;
        this.publicKey = bArr;
        this.licensePublicKey = bArr2;
        this.installationHash = str;
        this.current = new File(file, "current.json");
        this.previous = new File(file, "previous.json");
        this.readCacheLock = new Object();
        this.readCache = new HashMap(4);
    }

    public static boolean admissible(RuntimePackage runtimePackage, List list) {
        Object next;
        RomProfile profile = runtimePackage.getProfile();
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((RomProfile) next).id, profile.id));
        RomProfile romProfile = (RomProfile) next;
        if (romProfile != null) {
            return Intrinsics.areEqual(profile.deviceId, romProfile.deviceId) && Intrinsics.areEqual(profile.flow, romProfile.flow);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            linkedHashSet.add(((RomProfile) it2.next()).deviceId);
        }
        if (Intrinsics.areEqual(runtimePackage.channel, "ue") && (profile.getPublicOem() || profile.getSuperSync())) {
            List list2 = OemModelsKt.oemModels;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2));
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                arrayList.add(((OemModel) it3.next()).id);
            }
            linkedHashSet.addAll(arrayList);
            Iterator it4 = ProfileRegistry.entries.values().iterator();
            while (it4.hasNext()) {
                linkedHashSet.add(((ProfileRegistration) it4.next()).deviceId);
            }
        }
        return runtimePackage.engine >= 2 && runtimePackage.registered && linkedHashSet.contains(profile.deviceId) && DYNAMIC_FLOWS.contains(profile.flow);
    }

    public static boolean hasCompatibleRestageEnginePackage(EnginePackage enginePackage, RuntimePackage runtimePackage) {
        List<EnginePackage> enginePackages = runtimePackage.getEnginePackages();
        if (enginePackages != null && enginePackages.isEmpty()) {
            return false;
        }
        for (EnginePackage enginePackage2 : enginePackages) {
            if (Intrinsics.areEqual(enginePackage2.deliveryFormat, enginePackage.deliveryFormat) && enginePackage2.compatiblePreWriteSyncFor$app(enginePackage) && Intrinsics.areEqual(enginePackage2.selector.getString("dataPolicy"), enginePackage.selector.getString("dataPolicy"))) {
                return true;
            }
        }
        return false;
    }

    public static EnginePackage matchingNextEnginePackage(EnginePackage enginePackage, RuntimePackage runtimePackage) {
        JSONObject payloadFileSpec$app = enginePackage.getPayloadFileSpec$app();
        Object obj = null;
        boolean z = false;
        Object obj2 = null;
        for (Object obj3 : runtimePackage.getEnginePackages()) {
            EnginePackage enginePackage2 = (EnginePackage) obj3;
            if (Intrinsics.areEqual(enginePackage2.deliveryFormat, enginePackage.deliveryFormat)) {
                JSONObject payloadFileSpec$app2 = enginePackage2.getPayloadFileSpec$app();
                if (enginePackage2.compatiblePreWriteSyncFor$app(enginePackage) && Intrinsics.areEqual(enginePackage2.archive, enginePackage.archive) && Intrinsics.areEqual(enginePackage2.selector.getString("dataPolicy"), enginePackage.selector.getString("dataPolicy")) && payloadFileSpec$app2.getLong("bytes") == payloadFileSpec$app.getLong("bytes") && Intrinsics.areEqual(payloadFileSpec$app2.getString("sha256"), payloadFileSpec$app.getString("sha256"))) {
                    if (z) {
                        return (EnginePackage) obj;
                    }
                    z = true;
                    obj2 = obj3;
                }
            }
        }
        if (z) {
            obj = obj2;
        }
        return (EnginePackage) obj;
    }

    public static boolean obsoleteBootChain(RuntimePackage runtimePackage, List list) {
        Object next;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((RomProfile) next).id, runtimePackage.getProfile().id));
        RomProfile romProfile = (RomProfile) next;
        if (romProfile == null || !romProfile.managesTargetPreloader) {
            return false;
        }
        return !runtimePackage.getProfile().managesTargetPreloader || runtimePackage.getProfile().runtimeRevision < romProfile.runtimeRevision;
    }

    public static boolean oemHelperEquivalent(RuntimePackage runtimePackage, RuntimePackage runtimePackage2) {
        boolean zAreEqual;
        if (Intrinsics.areEqual(runtimePackage.channel, "ue") && Intrinsics.areEqual(runtimePackage2.channel, "ue") && (((runtimePackage.getProfile().getPublicOem() && runtimePackage2.getProfile().getPublicOem()) || (runtimePackage.getProfile().getSuperSync() && runtimePackage2.getProfile().getSuperSync())) && Intrinsics.areEqual(runtimePackage2.getProfile().hash, runtimePackage.getProfile().hash))) {
            List enginePackages = runtimePackage.getEnginePackages();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(enginePackages));
            Iterator it = enginePackages.iterator();
            while (it.hasNext()) {
                arrayList.add(Trace.encode(((EnginePackage) it.next()).json));
            }
            List enginePackages2 = runtimePackage2.getEnginePackages();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(enginePackages2));
            Iterator it2 = enginePackages2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Trace.encode(((EnginePackage) it2.next()).json));
            }
            if (arrayList.equals(arrayList2)) {
                Iterator<String> itKeys = runtimePackage.getFlags().keys();
                itKeys.getClass();
                Set set = SequencesKt.toSet(SequencesKt.asSequence(itKeys));
                Iterator<String> itKeys2 = runtimePackage2.getFlags().keys();
                itKeys2.getClass();
                if (set.equals(SequencesKt.toSet(SequencesKt.asSequence(itKeys2)))) {
                    Set<String> set2 = set;
                    if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                        for (String str : set2) {
                            if (Intrinsics.areEqual(str, "cmt-core")) {
                                String strOptString = runtimePackage2.getFlags().optString(str);
                                strOptString.getClass();
                                zAreEqual = ErrorCode$EnumUnboxingLocalUtility.m726m("[a-f0-9]{64}", strOptString);
                            } else if (Intrinsics.areEqual(str, "writeStage")) {
                                zAreEqual = Intrinsics.areEqual(runtimePackage.getFlags().get(str), runtimePackage2.getFlags().get(str)) || (Intrinsics.areEqual(runtimePackage.getFlags().optString(str), "flash_trial") && Intrinsics.areEqual(runtimePackage2.getFlags().optString(str), "accepted"));
                            } else {
                                zAreEqual = Intrinsics.areEqual(runtimePackage.getFlags().get(str), runtimePackage2.getFlags().get(str));
                            }
                            if (!zAreEqual) {
                            }
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean oemHelperUpdate(RuntimePackage runtimePackage, RuntimePackage runtimePackage2) {
        return runtimePackage2.revision > runtimePackage.revision && oemHelperEquivalent(runtimePackage, runtimePackage2);
    }

    public static boolean oemPackagesCompatible(File file, RuntimePackage runtimePackage, RuntimePackage runtimePackage2) {
        Object objCreateFailure;
        if (!runtimePackage2.getProfile().getPublicOem()) {
            return runtimePackage.getEnginePackages().isEmpty() && runtimePackage2.getEnginePackages().isEmpty();
        }
        File file2 = new File(file, "data.policy");
        Path path = file2.toPath();
        LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
        if (!Files.notExists(path, linkOption)) {
            if (Files.isRegularFile(file2.toPath(), linkOption)) {
                long length = file2.length();
                if (1 <= length && length < 17) {
                    String strM = ErrorCode$EnumUnboxingLocalUtility.m(file2, Charsets.UTF_8);
                    if (ArraysKt.toSet(new String[]{"keep", "wipe"}).contains(strM) && (runtimePackage2.getProfile().optionalWipe || Intrinsics.areEqual(strM, "wipe") == runtimePackage2.getProfile().wipeData)) {
                    }
                }
            }
        }
        File file3 = new File(file, "engine-package.json");
        if (Files.notExists(file3.toPath(), linkOption)) {
            if (!runtimePackage.getEnginePackages().isEmpty()) {
                List<EnginePackage> enginePackages = runtimePackage.getEnginePackages();
                if (enginePackages == null || !enginePackages.isEmpty()) {
                    for (EnginePackage enginePackage : enginePackages) {
                        if (matchingNextEnginePackage(enginePackage, runtimePackage2) != null || hasCompatibleRestageEnginePackage(enginePackage, runtimePackage2)) {
                        }
                    }
                }
            }
        } else if (Files.isRegularFile(file3.toPath(), linkOption)) {
            long length2 = file3.length();
            if (1 <= length2 && length2 < 2097153) {
                try {
                    objCreateFailure = new EnginePackage(new JSONObject(FilesKt.readText(file3, Charsets.UTF_8)), false);
                } catch (Throwable th) {
                    objCreateFailure = ResultKt.createFailure(th);
                }
                if (objCreateFailure instanceof Result.Failure) {
                    objCreateFailure = null;
                }
                EnginePackage enginePackage2 = (EnginePackage) objCreateFailure;
                if (enginePackage2 != null) {
                    return matchingNextEnginePackage(enginePackage2, runtimePackage2) != null || hasCompatibleRestageEnginePackage(enginePackage2, runtimePackage2);
                }
            }
        }
    }

    public static List profilesFrom(LinkedHashMap linkedHashMap, List list) {
        int iMapCapacity = MapsKt__MapsKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list));
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iMapCapacity);
        for (Object obj : list) {
            linkedHashMap2.put(((RomProfile) obj).id, obj);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(linkedHashMap2);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            RuntimePackage runtimePackage = (RuntimePackage) entry.getValue();
            if (admissible(runtimePackage, list) && !obsoleteBootChain(runtimePackage, list)) {
                if (runtimePackage.enabled) {
                    linkedHashMap3.put(str, runtimePackage.getProfile());
                } else {
                    linkedHashMap3.remove(str);
                }
            }
        }
        return CollectionsKt.sortedWith(linkedHashMap3.values(), new RuntimeStore$profiles$$inlined$sortedBy$1((byte) 8));
    }

    public static /* synthetic */ RomProfile refreshSessionHelper$default(RuntimeStore runtimeStore, File file, RomProfile romProfile, Function1 function1, RomSource romSource, boolean z, int i) {
        if ((i & 4) != 0) {
            function1 = null;
        }
        if ((i & 8) != 0) {
            romSource = null;
        }
        if ((i & 16) != 0) {
            z = false;
        }
        return runtimeStore.refreshSessionHelper(file, romProfile, function1, romSource, z, (i & 32) == 0);
    }

    public final synchronized List accept(String str, List list) {
        File file;
        List listListOf;
        JobStore$$ExternalSyntheticLambda2 jobStore$$ExternalSyntheticLambda2;
        list.getClass();
        file = this.directory;
        listListOf = UnsignedKt.listOf((Object[]) new String[]{".lock", "current.json", "previous.json", "installation"});
        jobStore$$ExternalSyntheticLambda2 = new JobStore$$ExternalSyntheticLambda2((byte) 18);
        jobStore$$ExternalSyntheticLambda2.f$0 = this;
        jobStore$$ExternalSyntheticLambda2.f$1 = str;
        jobStore$$ExternalSyntheticLambda2.f$2 = list;
        VarHandle.storeStoreFence();
        return (List) DpKt.write(file, listListOf, jobStore$$ExternalSyntheticLambda2);
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0256  */
    public final List acceptLocked(String str, List list) throws JSONException {
        Object objCreateFailure;
        LinkedHashMap linkedHashMapDecode = decode(str);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMapDecode.entrySet()) {
            RuntimePackage runtimePackage = (RuntimePackage) entry.getValue();
            if (runtimePackage.eligible(this.installationHash) && !obsoleteBootChain(runtimePackage, list)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Collection collectionValues = linkedHashMap.values();
        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                if (!admissible((RuntimePackage) it.next(), list)) {
                    Util$$ExternalSyntheticLambda2.m("Runtime needs a newer app");
                    return null;
                }
            }
        }
        Map mapSaved = saved();
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            String str2 = (String) entry2.getKey();
            RuntimePackage runtimePackage2 = (RuntimePackage) entry2.getValue();
            RuntimePackage runtimePackage3 = (RuntimePackage) mapSaved.get(str2);
            if (runtimePackage3 != null) {
                if (!Intrinsics.areEqual(runtimePackage3.channel, runtimePackage2.channel)) {
                    runtimePackage3 = null;
                }
                if (runtimePackage3 != null) {
                    boolean z = false;
                    boolean z2 = runtimePackage3.getHasDebugRepair() && !runtimePackage2.getHasDebugRepair() && Intrinsics.areEqual(runtimePackage3.channel, "ue") && Intrinsics.areEqual(runtimePackage2.channel, "ue") && Intrinsics.areEqual(runtimePackage3.getProfile().hash, runtimePackage2.getProfile().hash) && runtimePackage2.enabled && runtimePackage2.eligible(this.installationHash) && Arrays.equals(runtimePackage2.asset("profile.json"), runtimePackage3.asset("profile.json")) && Intrinsics.areEqual(runtimePackage2.archive, runtimePackage3.archive) && Intrinsics.areEqual(runtimePackage2.rootKind, runtimePackage3.rootKind) && runtimePackage2.rootNeedsMemfd == runtimePackage3.rootNeedsMemfd && oemHelperEquivalent(runtimePackage3, runtimePackage2);
                    long j = runtimePackage2.revision;
                    long j2 = runtimePackage3.revision;
                    if (j < j2 && !z2) {
                        Util$$ExternalSyntheticLambda2.m("Runtime rollback rejected");
                        return null;
                    }
                    if (j == j2 && !Arrays.equals(runtimePackage2.wire, runtimePackage3.wire)) {
                        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                        return null;
                    }
                    if (Intrinsics.areEqual(runtimePackage2.getProfile().hash, runtimePackage3.getProfile().hash)) {
                        Iterator<String> itKeys = runtimePackage3.getFlags().keys();
                        itKeys.getClass();
                        Set set = SequencesKt.toSet(SequencesKt.asSequence(itKeys));
                        if (Intrinsics.areEqual(runtimePackage3.getFlags().optString("writeStage"), "flash_trial") && Intrinsics.areEqual(runtimePackage2.getFlags().optString("writeStage"), "accepted")) {
                            Iterator<String> itKeys2 = runtimePackage2.getFlags().keys();
                            itKeys2.getClass();
                            if (set.equals(SequencesKt.toSet(SequencesKt.asSequence(itKeys2)))) {
                                Set set2 = set;
                                if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                                    Iterator it2 = set2.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            z = true;
                                            break;
                                        }
                                        String str3 = (String) it2.next();
                                        if (!Intrinsics.areEqual(str3, "writeStage") && !Intrinsics.areEqual(runtimePackage3.getFlags().get(str3), runtimePackage2.getFlags().get(str3))) {
                                            break;
                                        }
                                    }
                                } else {
                                    z = true;
                                    break;
                                }
                            }
                        }
                        if (Arrays.equals(runtimePackage2.asset("assets.json"), runtimePackage3.asset("assets.json")) || z || oemHelperUpdate(runtimePackage3, runtimePackage2) || z2) {
                            if (Intrinsics.areEqual(runtimePackage2.archive, runtimePackage3.archive)) {
                                if (Intrinsics.areEqual(runtimePackage2.rootKind, runtimePackage3.rootKind) || runtimePackage2.rootNeedsMemfd != runtimePackage3.rootNeedsMemfd) {
                                }
                            } else if (Intrinsics.areEqual(runtimePackage3.getProfile().id, "v2_x10pm_cn202_glo201_wipe") && Intrinsics.areEqual(runtimePackage3.getProfile().hash, "31d9a38f54052abee3d8f7f87e4f4761c5e2ab3a9bdece0cd6c348745656bf82")) {
                                if (Intrinsics.areEqual(runtimePackage3.archive, new RomSource(12195274628L, "CMTOppo_X10PM_GLO17_201_CN202_Wipe_Lab.zip", "6793db9d5b14954a65a775c12f38ee81512d5e13d22f196cd451c7bae3c10a08", "https://rom.choimaytau.com/6793db9d5b14954a65a775c12f38ee81512d5e13d22f196cd451c7bae3c10a08/CMTOppo_X10PM_GLO17_201_CN202_Wipe_Lab.zip"))) {
                                    if (Intrinsics.areEqual(runtimePackage2.archive, new RomSource(12195273448L, "CMTOppo_X10PM_GLO17_201_CN202_Keep_Lab.zip", "3b804cc695497e08178da35e1ae0cb1451aa446597e1811a87f424c3b6ce9ac1", "https://rom.choimaytau.com/3b804cc695497e08178da35e1ae0cb1451aa446597e1811a87f424c3b6ce9ac1/CMTOppo_X10PM_GLO17_201_CN202_Keep_Lab.zip"))) {
                                        if (Intrinsics.areEqual(runtimePackage2.rootKind, runtimePackage3.rootKind)) {
                                        }
                                    }
                                }
                            }
                        }
                        Util$$ExternalSyntheticLambda2.m("Runtime changes need a new profile hash");
                        return null;
                    }
                    continue;
                } else {
                    continue;
                }
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(mapSaved);
        linkedHashMap2.putAll(linkedHashMap);
        JSONObject jSONObject = new JSONObject();
        Collection collectionValues2 = linkedHashMap2.values();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionValues2));
        Iterator it3 = collectionValues2.iterator();
        while (it3.hasNext()) {
            arrayList.add(new JSONObject(((RuntimePackage) it3.next()).envelope));
        }
        String string = jSONObject.put("items", new JSONArray((Collection) arrayList)).toString();
        string.getClass();
        Charset charset = Charsets.UTF_8;
        byte[] bytes = string.getBytes(charset);
        bytes.getClass();
        if (linkedHashMap2.size() > 128 || bytes.length > 33554432) {
            Util$$ExternalSyntheticLambda2.m("Merged runtime catalog exceeds the cache limit");
            return null;
        }
        if (this.current.isFile() && FilesKt.readText(this.current, charset).equals(string)) {
            return profilesFrom(linkedHashMap2, list);
        }
        this.directory.mkdirs();
        if (this.current.isFile()) {
            try {
                objCreateFailure = read(this.current);
            } catch (Throwable th) {
                objCreateFailure = ResultKt.createFailure(th);
            }
            if (!(objCreateFailure instanceof Result.Failure)) {
                SimUpgrade simUpgrade = JobStore.Companion;
                SimUpgrade.atomic(this.previous, FilesKt.readBytes(this.current));
            }
        }
        SimUpgrade simUpgrade2 = JobStore.Companion;
        SimUpgrade.atomic(this.current, bytes);
        synchronized (this.readCacheLock) {
            HashMap map = this.readCache;
            String absolutePath = this.current.getAbsolutePath();
            String absolutePath2 = this.current.getAbsolutePath();
            absolutePath2.getClass();
            map.put(absolutePath, new VerifiedFileCache(absolutePath2, this.current.lastModified(), bytes.length, RomProfileKt.sha256(bytes), linkedHashMap2));
        }
        return profilesFrom(linkedHashMap2, list);
    }

    public final LinkedHashMap decode(String str) throws JSONException {
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        bytes.getClass();
        if (bytes.length > 33554432) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return null;
        }
        JSONArray jSONArray = new JSONObject(str).getJSONArray("items");
        if (jSONArray.length() > 128) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return null;
        }
        int i = 0;
        IntRange intRangeUntil = UnsignedKt.until(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil));
        Iterator it = intRangeUntil.iterator();
        while (true) {
            IntProgressionIterator intProgressionIterator = (IntProgressionIterator) it;
            if (!intProgressionIterator.hasNext) {
                break;
            }
            int iNextInt = intProgressionIterator.nextInt();
            Regex regex = RuntimePackage.RELEASE_LABEL;
            String string = jSONArray.getJSONObject(iNextInt).toString();
            string.getClass();
            arrayList.add(Trace.verify(string, this.publicKey, this.licensePublicKey));
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList));
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            arrayList2.add(((RuntimePackage) obj).getProfile().id);
        }
        if (CollectionsKt.distinct(arrayList2).size() != arrayList.size()) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return null;
        }
        int iMapCapacity = MapsKt__MapsKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList));
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            linkedHashMap.put(((RuntimePackage) obj2).getProfile().id, obj2);
        }
        return linkedHashMap;
    }

    public final RuntimePackage diagnosticRuntime$app(RomProfile romProfile) {
        RuntimePackage runtimePackage;
        romProfile.getClass();
        RuntimePackage runtimePackage2 = romProfile.runtime;
        if (runtimePackage2 != null && (runtimePackage = (RuntimePackage) saved().get(romProfile.id)) != null && runtimePackage.diagnosticHelper != null && runtimePackage.enabled && runtimePackage.eligible(this.installationHash) && Intrinsics.areEqual(runtimePackage.getProfile().hash, romProfile.hash) && runtimePackage.revision >= runtimePackage2.revision) {
            if (Intrinsics.areEqual(runtimePackage.rootKind, runtimePackage2.rootKind) && runtimePackage.rootNeedsMemfd == runtimePackage2.rootNeedsMemfd && Intrinsics.areEqual(runtimePackage.archive, runtimePackage2.archive)) {
                List<String> listListOf = UnsignedKt.listOf((Object[]) new String[]{"profile.json", "assets.json", "bundle.json", "snapshot.pb"});
                if (!listListOf.isEmpty()) {
                    for (String str : listListOf) {
                        if (Arrays.equals(runtimePackage.asset(str), runtimePackage2.asset(str))) {
                        }
                    }
                }
                return runtimePackage;
            }
            Util$$ExternalSyntheticLambda2.m("CMT_DIAGNOSTIC_RUNTIME_CHANGED");
        }
        return null;
    }

    public final RomProfile pendingUpgrade(File file) {
        if (file != null) {
            File file2 = new File(file, "preload-upgrade.json");
            if (file2.isFile()) {
                if (file2.length() <= 12582912) {
                    String strOptString = new JSONObject(FilesKt.readText(file2, Charsets.UTF_8)).optString("runtime");
                    strOptString.getClass();
                    if (StringsKt.isBlank(strOptString)) {
                        strOptString = null;
                    }
                    if (strOptString != null) {
                        Regex regex = RuntimePackage.RELEASE_LABEL;
                        return Trace.verify(strOptString, this.publicKey, this.licensePublicKey).getProfile();
                    }
                } else {
                    Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                }
            }
        }
        return null;
    }

    public final List profiles(List list) {
        list.getClass();
        Map mapSaved = saved();
        int iMapCapacity = MapsKt__MapsKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list));
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (Object obj : list) {
            linkedHashMap.put(((RomProfile) obj).id, obj);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        for (Map.Entry entry : mapSaved.entrySet()) {
            String str = (String) entry.getKey();
            RuntimePackage runtimePackage = (RuntimePackage) entry.getValue();
            if (admissible(runtimePackage, list) && !obsoleteBootChain(runtimePackage, list)) {
                if (runtimePackage.enabled) {
                    linkedHashMap2.put(str, runtimePackage.getProfile());
                } else {
                    linkedHashMap2.remove(str);
                }
            }
        }
        return CollectionsKt.sortedWith(linkedHashMap2.values(), new RuntimeStore$profiles$$inlined$sortedBy$1((byte) 0));
    }

    public final Map read(File file) throws JSONException, IOException {
        if (!file.isFile()) {
            return EmptyMap.INSTANCE;
        }
        VerifiedFileCache verifiedFileCache = null;
        if (file.length() > 33554432) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return null;
        }
        String absolutePath = file.getAbsolutePath();
        long jLastModified = file.lastModified();
        byte[] bytes = FilesKt.readBytes(file);
        if (bytes.length > 33554432) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return null;
        }
        String strSha256 = RomProfileKt.sha256(bytes);
        synchronized (this.readCacheLock) {
            try {
                VerifiedFileCache verifiedFileCache2 = (VerifiedFileCache) this.readCache.get(absolutePath);
                if (verifiedFileCache2 != null) {
                    if (verifiedFileCache2.mtime == jLastModified && verifiedFileCache2.length == bytes.length && verifiedFileCache2.sha256.equals(strSha256)) {
                        verifiedFileCache = verifiedFileCache2;
                    }
                    if (verifiedFileCache != null) {
                        return verifiedFileCache.rows;
                    }
                }
                LinkedHashMap linkedHashMapDecode = decode(new String(bytes, Charsets.UTF_8));
                synchronized (this.readCacheLock) {
                    HashMap map = this.readCache;
                    absolutePath.getClass();
                    map.put(absolutePath, new VerifiedFileCache(absolutePath, jLastModified, bytes.length, strSha256, linkedHashMapDecode));
                }
                return linkedHashMapDecode;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x023d  */
    /* JADX WARN: Code duplicated, block: B:113:0x0255  */
    /* JADX WARN: Code duplicated, block: B:123:0x0271  */
    /* JADX WARN: Code duplicated, block: B:144:0x0305  */
    /* JADX WARN: Code duplicated, block: B:151:0x0327  */
    /* JADX WARN: Code duplicated, block: B:153:0x032b  */
    /* JADX WARN: Code duplicated, block: B:157:0x0364 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:158:0x0366  */
    /* JADX WARN: Code duplicated, block: B:159:0x0368  */
    /* JADX WARN: Code duplicated, block: B:161:0x036c  */
    /* JADX WARN: Code duplicated, block: B:166:0x0381  */
    /* JADX WARN: Code duplicated, block: B:170:0x0388  */
    /* JADX WARN: Code duplicated, block: B:172:0x0398  */
    /* JADX WARN: Code duplicated, block: B:200:0x042b  */
    /* JADX WARN: Code duplicated, block: B:203:0x0435  */
    /* JADX WARN: Code duplicated, block: B:233:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:235:0x04e0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:236:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:244:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:276:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:279:0x05a6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:288:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:329:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:332:0x06b2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:337:0x06bc  */
    /* JADX WARN: Code duplicated, block: B:340:0x06ca  */
    /* JADX WARN: Code duplicated, block: B:342:0x06ce  */
    /* JADX WARN: Code duplicated, block: B:345:0x06d4  */
    /* JADX WARN: Code duplicated, block: B:350:0x06e0  */
    /* JADX WARN: Code duplicated, block: B:351:0x06e2  */
    /* JADX WARN: Code duplicated, block: B:364:0x070c  */
    /* JADX WARN: Code duplicated, block: B:365:0x070e  */
    /* JADX WARN: Code duplicated, block: B:378:0x073f  */
    /* JADX WARN: Code duplicated, block: B:379:0x0741  */
    /* JADX WARN: Code duplicated, block: B:390:0x0766  */
    /* JADX WARN: Code duplicated, block: B:391:0x0768  */
    /* JADX WARN: Code duplicated, block: B:408:0x07a8  */
    /* JADX WARN: Code duplicated, block: B:411:0x07b2  */
    /* JADX WARN: Code duplicated, block: B:412:0x07b4  */
    /* JADX WARN: Code duplicated, block: B:431:0x07ec  */
    /* JADX WARN: Code duplicated, block: B:433:0x07f2  */
    /* JADX WARN: Code duplicated, block: B:446:0x081a  */
    /* JADX WARN: Code duplicated, block: B:448:0x082a  */
    /* JADX WARN: Code duplicated, block: B:451:0x083a  */
    /* JADX WARN: Code duplicated, block: B:454:0x0844  */
    /* JADX WARN: Code duplicated, block: B:456:0x0856 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:457:0x0858  */
    /* JADX WARN: Code duplicated, block: B:459:0x0862  */
    /* JADX WARN: Code duplicated, block: B:461:0x086a  */
    /* JADX WARN: Code duplicated, block: B:463:0x0872  */
    /* JADX WARN: Code duplicated, block: B:464:0x0874 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:468:0x0889  */
    /* JADX WARN: Code duplicated, block: B:472:0x089b  */
    /* JADX WARN: Code duplicated, block: B:475:0x08a5  */
    /* JADX WARN: Code duplicated, block: B:477:0x08bb A[LOOP:1: B:473:0x089f->B:477:0x08bb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:482:0x08ca  */
    /* JADX WARN: Code duplicated, block: B:483:0x08d5  */
    /* JADX WARN: Code duplicated, block: B:485:0x08db  */
    /* JADX WARN: Code duplicated, block: B:487:0x08eb  */
    /* JADX WARN: Code duplicated, block: B:489:0x08f3  */
    /* JADX WARN: Code duplicated, block: B:495:0x0904 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:496:0x0906 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:498:0x090a  */
    /* JADX WARN: Code duplicated, block: B:500:0x090e  */
    /* JADX WARN: Code duplicated, block: B:504:0x091a  */
    /* JADX WARN: Code duplicated, block: B:505:0x0921  */
    /* JADX WARN: Code duplicated, block: B:512:0x093d  */
    /* JADX WARN: Code duplicated, block: B:515:0x0945  */
    /* JADX WARN: Code duplicated, block: B:517:0x0949  */
    /* JADX WARN: Code duplicated, block: B:520:0x0951  */
    /* JADX WARN: Code duplicated, block: B:522:0x0986  */
    /* JADX WARN: Code duplicated, block: B:525:0x099d  */
    /* JADX WARN: Code duplicated, block: B:527:0x09a5  */
    /* JADX WARN: Code duplicated, block: B:531:0x09b1  */
    /* JADX WARN: Code duplicated, block: B:538:0x09db  */
    /* JADX WARN: Code duplicated, block: B:541:0x09e5  */
    /* JADX WARN: Code duplicated, block: B:543:0x09f5  */
    /* JADX WARN: Code duplicated, block: B:544:0x09f8  */
    /* JADX WARN: Code duplicated, block: B:552:0x0a23  */
    /* JADX WARN: Code duplicated, block: B:553:0x0a26  */
    /* JADX WARN: Code duplicated, block: B:567:0x0a43  */
    /* JADX WARN: Code duplicated, block: B:570:0x0a54  */
    /* JADX WARN: Code duplicated, block: B:573:0x0a5e  */
    /* JADX WARN: Code duplicated, block: B:577:0x0a77  */
    /* JADX WARN: Code duplicated, block: B:580:0x0a98  */
    /* JADX WARN: Code duplicated, block: B:584:0x0ab2  */
    /* JADX WARN: Code duplicated, block: B:587:0x0ac5  */
    /* JADX WARN: Code duplicated, block: B:589:0x0acd  */
    /* JADX WARN: Code duplicated, block: B:591:0x0ad9  */
    /* JADX WARN: Code duplicated, block: B:593:0x0b00  */
    /* JADX WARN: Code duplicated, block: B:595:0x0b11  */
    /* JADX WARN: Code duplicated, block: B:598:0x0b30  */
    /* JADX WARN: Code duplicated, block: B:600:0x0b33  */
    /* JADX WARN: Code duplicated, block: B:601:0x0b38  */
    /* JADX WARN: Code duplicated, block: B:603:0x0b3b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:611:0x0b5c  */
    /* JADX WARN: Code duplicated, block: B:612:0x0b5f  */
    /* JADX WARN: Code duplicated, block: B:614:0x0b65  */
    /* JADX WARN: Code duplicated, block: B:615:0x0b68  */
    /* JADX WARN: Code duplicated, block: B:617:0x0b70  */
    /* JADX WARN: Code duplicated, block: B:619:0x0b79  */
    /* JADX WARN: Code duplicated, block: B:622:0x0b83  */
    /* JADX WARN: Code duplicated, block: B:625:0x0b8d  */
    /* JADX WARN: Code duplicated, block: B:628:0x0ba8 A[LOOP:8: B:623:0x0b87->B:628:0x0ba8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:629:0x0bab  */
    /* JADX WARN: Code duplicated, block: B:631:0x0baf A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:634:0x0bb4  */
    /* JADX WARN: Code duplicated, block: B:648:0x0c3b  */
    /* JADX WARN: Code duplicated, block: B:649:0x0c3e  */
    /* JADX WARN: Code duplicated, block: B:653:0x0c99 A[LOOP:3: B:651:0x0c93->B:653:0x0c99, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:656:0x0cb0  */
    /* JADX WARN: Code duplicated, block: B:658:0x0cca A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:662:0x0ce7 A[LOOP:4: B:660:0x0ce1->B:662:0x0ce7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:666:0x0d09 A[LOOP:5: B:664:0x0d00->B:666:0x0d09, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:671:0x0d4c A[LOOP:6: B:669:0x0d46->B:671:0x0d4c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:673:0x0d6e  */
    /* JADX WARN: Code duplicated, block: B:676:0x0d83  */
    /* JADX WARN: Code duplicated, block: B:678:0x0dc3  */
    /* JADX WARN: Code duplicated, block: B:680:0x0dd3  */
    /* JADX WARN: Code duplicated, block: B:684:0x0df7  */
    /* JADX WARN: Code duplicated, block: B:695:0x0e88 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:697:0x0e8c  */
    /* JADX WARN: Code duplicated, block: B:698:0x0ebc  */
    /* JADX WARN: Code duplicated, block: B:700:0x0ec6  */
    /* JADX WARN: Code duplicated, block: B:703:0x0edc  */
    /* JADX WARN: Code duplicated, block: B:705:0x0ee0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:706:0x0ee2  */
    /* JADX WARN: Code duplicated, block: B:712:0x0ef2  */
    /* JADX WARN: Code duplicated, block: B:713:0x0ef5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:714:0x0ef7  */
    /* JADX WARN: Code duplicated, block: B:715:0x0f1c  */
    /* JADX WARN: Code duplicated, block: B:719:0x0f3c A[LOOP:9: B:717:0x0f36->B:719:0x0f3c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:721:0x0f51  */
    /* JADX WARN: Code duplicated, block: B:728:0x0f75  */
    /* JADX WARN: Code duplicated, block: B:732:0x0f7f  */
    /* JADX WARN: Code duplicated, block: B:738:0x0a2d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:758:0x08be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:767:0x0e12 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:768:0x0e1a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:772:0x0df1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:773:0x0df1 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:778:0x0ba5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:781:0x00ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:782:? A[LOOP:10: B:571:0x0a58->B:782:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:784:0x09cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:787:0x0a19 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:789:? A[LOOP:12: B:539:0x09df->B:789:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:805:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:808:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:811:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:813:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:816:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:818:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:819:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:820:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:821:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:832:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x003c  */
    /* JADX WARN: Instruction removed from duplicated block: B:520:0x0951, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:544:0x09f8, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:697:0x0e8c, please report this as an issue */
    public final RomProfile refreshSessionHelper(File file, RomProfile romProfile, Function1 function1, RomSource romSource, boolean z, boolean z2) throws JSONException, IOException {
        String str;
        JSONObject jSONObject;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        String str2;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        Object obj;
        JSONObject jSONObject2;
        Object obj2;
        String str3;
        String str4;
        String str5;
        boolean z22;
        String str6;
        RomSource romSource2;
        JSONObject jSONObject3;
        Iterator it;
        List<String> listListOf;
        byte[] bArrAsset;
        byte[] bArr;
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        String str7;
        String str8;
        Object objCreateFailure;
        List listListOf2;
        Iterator it2;
        JSONObject jSONObject4;
        String str9;
        RuntimePackage runtimePackage;
        List listListOf3;
        Iterator it3;
        File file2;
        EnginePackage enginePackage;
        EnginePackage enginePackageMatchingNextEnginePackage;
        boolean zIsRegularFile;
        Iterable iterableMinus;
        JSONObject jSONObject5;
        String str10;
        String str11;
        Map linkedHashMap;
        RomSource romSource3;
        boolean zAreEqual;
        Iterator it4;
        Iterator it5;
        File file3;
        long length;
        SetBuilder setBuilder;
        Iterator<String> itKeys;
        Object it6;
        Iterable iterable;
        Iterator it7;
        Iterator it8;
        List listListOf4;
        Iterator it9;
        String str12;
        Iterator it10;
        Object objCreateFailure2;
        Path pathM;
        LinkOption linkOption;
        String name;
        Object objCreateFailure3;
        Object objCreateFailure4;
        Object objCreateFailure5;
        Object objCreateFailure6;
        Object objCreateFailure7;
        Object objCreateFailure8;
        RomProfile romProfile2 = romProfile;
        file.getClass();
        romProfile2.getClass();
        Regex regex = SessionLedger.HEX64;
        boolean zIsOemEngineOwned$default = SessionLedger.isOemEngineOwned$default(SessionLedger.scanDiskFacts(file));
        File file4 = new File(file, "profile.sha");
        Path path = file4.toPath();
        LinkOption linkOption2 = LinkOption.NOFOLLOW_LINKS;
        if (Files.isRegularFile(path, linkOption2)) {
            long length2 = file4.length();
            if (1 > length2 || length2 >= 129) {
                file4 = null;
            }
        } else {
            file4 = null;
        }
        String string = file4 != null ? StringsKt.trim(FilesKt.readText(file4, Charsets.UTF_8)).toString() : null;
        if (string != null && !Intrinsics.areEqual(string, romProfile2.hash) && !zIsOemEngineOwned$default) {
            if (!SessionLedger.project(SessionLedger.scanDiskFacts(file), new LedgerQuery(null, null, 0, null, "", null, false, null, null, 4079)).hasEngineJournal && Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file, "write.started"), linkOption2)) {
                try {
                    objCreateFailure8 = restore(file);
                } catch (Throwable th) {
                    objCreateFailure8 = ResultKt.createFailure(th);
                }
                if (objCreateFailure8 instanceof Result.Failure) {
                    objCreateFailure8 = null;
                }
                RomProfile romProfile3 = (RomProfile) objCreateFailure8;
                if (romProfile3 == null) {
                    return null;
                }
                if (!Intrinsics.areEqual(romProfile3.id, romProfile2.id)) {
                    romProfile3 = null;
                }
                if (romProfile3 == null) {
                    return null;
                }
                romProfile2 = romProfile3;
            }
        }
        String str13 = romProfile2.assetDirectory;
        String str14 = romProfile2.rootHash;
        RuntimePackage runtimePackage2 = romProfile2.runtime;
        String str15 = romProfile2.id;
        String str16 = romProfile2.hash;
        RuntimePackage runtimePackage3 = (RuntimePackage) saved().get(str15);
        if (runtimePackage3 == null) {
            return null;
        }
        boolean z23 = runtimePackage3.rootNeedsMemfd;
        String str17 = runtimePackage3.rootKind;
        JSONObject jSONObject6 = runtimePackage3.data;
        String str18 = runtimePackage3.helperRepairHash;
        RomSource romSource4 = runtimePackage3.archive;
        String str19 = runtimePackage3.channel;
        long j = runtimePackage3.revision;
        boolean z24 = runtimePackage3.enabled;
        String str20 = this.installationHash;
        boolean z25 = false;
        if (z && runtimePackage2 != null && Intrinsics.areEqual(runtimePackage2.channel, "ue") && Intrinsics.areEqual(str19, "ue") && runtimePackage2.getProfile().isVivo() && runtimePackage2.getProfile().getPublicOem() && runtimePackage3.getProfile().isVivo() && runtimePackage3.getProfile().getPublicOem() && z24 && runtimePackage3.eligible(str20)) {
            String str21 = str17;
            jSONObject = jSONObject6;
            if (j <= runtimePackage2.revision || !Intrinsics.areEqual(runtimePackage3.getProfile().hash, str16)) {
                str = str21;
            } else {
                Regex regex2 = SessionLedger.HEX64;
                if (SessionLedger.project(SessionLedger.scanDiskFacts(file), new LedgerQuery(null, null, 0, null, "", null, false, null, null, 4079)).engineCancelled) {
                    str = str21;
                } else {
                    List listListOf5 = UnsignedKt.listOf((Object[]) new String[]{"done", "write.started", "engine.session", "vivo.ue.ksuccess", "vivo.postfix.ok", "vivo.postfix.failed", "vivo.trust.failed"});
                    if (listListOf5.isEmpty()) {
                        str = str21;
                        z3 = oemHelperUpdate(runtimePackage2, runtimePackage3);
                    } else {
                        Iterator it11 = listListOf5.iterator();
                        while (true) {
                            if (it11.hasNext()) {
                                str = str21;
                                if (Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file, (String) it11.next()), LinkOption.NOFOLLOW_LINKS)) {
                                    str21 = str;
                                }
                            } else {
                                str = str21;
                                if (oemHelperUpdate(runtimePackage2, runtimePackage3)) {
                                }
                            }
                        }
                    }
                }
            }
            if (!z2 && runtimePackage2 != null && Intrinsics.areEqual(runtimePackage2.channel, "ue") && Intrinsics.areEqual(str19, "ue") && runtimePackage2.getProfile().isVivo() && runtimePackage3.getProfile().isVivo() && z24 && runtimePackage3.eligible(str20) && j > runtimePackage2.revision && Intrinsics.areEqual(runtimePackage3.getProfile().hash, str16)) {
                Regex regex3 = SessionLedger.HEX64;
                if (!SessionLedger.project(SessionLedger.scanDiskFacts(file), new LedgerQuery(null, null, 0, null, "", null, false, null, null, 4079)).engineCancelled && InstallCompletion.vivoPostFixRetryable(romProfile2, file) && oemHelperUpdate(runtimePackage2, runtimePackage3)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
            } else {
                z4 = false;
            }
            if (romProfile2.getOemEngine() || romProfile2.isVivo()) {
                z5 = false;
            } else {
                Regex regex4 = SessionLedger.HEX64;
                if (SessionLedger.isOemPreUpdateFailedAbort(file)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
            }
            if (!zIsOemEngineOwned$default && !runtimePackage3.getX9proUeCancelRepair$app() && !z3 && !z4 && !z5) {
                return null;
            }
            z6 = z3;
            if (!runtimePackage3.getX9proUeCancelRepair$app()) {
                if (zIsOemEngineOwned$default || runtimePackage2 == null || !z24 || !runtimePackage3.eligible(str20) || !Intrinsics.areEqual(file.getName(), runtimePackage3.getX9proUeCancelSession$app()) || !Files.isRegularFile(ErrorCode$EnumUnboxingLocalUtility.m(file, "write.started"), LinkOption.NOFOLLOW_LINKS)) {
                    return null;
                }
                List listListOf6 = UnsignedKt.listOf((Object[]) new String[]{"engine.switch.requested", "engine.activated", "activated.ok", "done", "install.commit.json"});
                if (!listListOf6.isEmpty()) {
                    Iterator it12 = listListOf6.iterator();
                    while (it12.hasNext()) {
                        if (!Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file, (String) it12.next()), LinkOption.NOFOLLOW_LINKS)) {
                            return null;
                        }
                    }
                }
                Regex regex5 = SessionLedger.HEX64;
                if (SessionLedger.project(SessionLedger.scanDiskFacts(file), new LedgerQuery(null, null, 0, null, "", null, false, null, null, 4079)).engineCancelled) {
                    return null;
                }
            }
            if (!romProfile2.getKeepLab() && str18 == null && Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file, "runtime-package.json"), LinkOption.NOFOLLOW_LINKS)) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (!zIsOemEngineOwned$default) {
                Regex regex6 = SessionLedger.HEX64;
                if (SessionLedger.project(SessionLedger.scanDiskFacts(file), new LedgerQuery(null, null, 0, null, "", null, false, null, null, 4079)).hasEngineJournal && Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file, "write.started"), LinkOption.NOFOLLOW_LINKS)) {
                    z8 = true;
                } else if (z5) {
                    z8 = true;
                } else {
                    z8 = false;
                }
            } else if (z5) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (!z5) {
                z9 = z7;
                z10 = !new File(file, "worker.failure").isFile() && z8;
                if (runtimePackage2 != null) {
                    str2 = "runtime-package.json";
                    z12 = z8;
                    long j2 = runtimePackage2.revision;
                    z11 = z10;
                    if (!Intrinsics.areEqual(runtimePackage2.channel, "ue") && Intrinsics.areEqual(str19, "ue") && (((runtimePackage2.getProfile().getPublicOem() && runtimePackage3.getProfile().getPublicOem()) || (runtimePackage2.getProfile().getSuperSync() && runtimePackage3.getProfile().getSuperSync())) && z24 && runtimePackage3.eligible(str20) && j > j2 && z12)) {
                        Regex regex7 = SessionLedger.HEX64;
                        if (!SessionLedger.project(SessionLedger.scanDiskFacts(file), new LedgerQuery(null, null, 0, null, "", null, false, null, null, 4079)).engineCancelled) {
                            Path pathM2 = ErrorCode$EnumUnboxingLocalUtility.m(file, "done");
                            LinkOption linkOption3 = LinkOption.NOFOLLOW_LINKS;
                            if (Files.notExists(pathM2, linkOption3) && (Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file, "worker.requested"), linkOption3) || (z11 && (runtimePackage3.getHasDebugRepair() || j > j2)))) {
                                z13 = true;
                            }
                        }
                    }
                    if (runtimePackage2 == null && Intrinsics.areEqual(runtimePackage2.channel, "ue") && Intrinsics.areEqual(str19, "ue") && runtimePackage2.getProfile().getSuperSync() && runtimePackage3.getProfile().getSuperSync() && ((runtimePackage2.getProfile().getVivoCnCamera() || runtimePackage2.getProfile().getVivoZaloAudio() || runtimePackage2.getProfile().getVivoDeviceNotice() || runtimePackage2.getProfile().getVivoRfUpgrade() || runtimePackage2.getProfile().getVivoSm31Stage2() || runtimePackage2.getProfile().getVivoPreloadStage2()) && z24 && runtimePackage3.eligible(str20) && j > runtimePackage2.revision)) {
                        Regex regex8 = SessionLedger.HEX64;
                        if (SessionLedger.project(SessionLedger.scanDiskFacts(file), new LedgerQuery(null, null, 0, null, "", null, false, null, null, 4079)).engineCancelled || !Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file, "done"), LinkOption.NOFOLLOW_LINKS)) {
                            z14 = false;
                        } else {
                            z14 = true;
                        }
                    } else {
                        z14 = false;
                    }
                    z15 = ((!z13 || z14) && oemHelperUpdate(runtimePackage2, runtimePackage3)) || z6 || z4;
                    if (runtimePackage2 == null && runtimePackage2.getHasDebugRepair() && !runtimePackage3.getHasDebugRepair()) {
                        z16 = z13;
                        if (Intrinsics.areEqual(runtimePackage2.channel, "ue") && Intrinsics.areEqual(str19, "ue") && (((runtimePackage2.getProfile().getPublicOem() && runtimePackage3.getProfile().getPublicOem()) || (runtimePackage2.getProfile().getSuperSync() && runtimePackage3.getProfile().getSuperSync())) && z24 && runtimePackage3.eligible(str20) && Intrinsics.areEqual(runtimePackage3.getProfile().hash, str16) && z12)) {
                            Regex regex9 = SessionLedger.HEX64;
                            if (!SessionLedger.project(SessionLedger.scanDiskFacts(file), new LedgerQuery(null, null, 0, null, "", null, false, null, null, 4079)).engineCancelled) {
                                Path pathM3 = ErrorCode$EnumUnboxingLocalUtility.m(file, "done");
                                LinkOption linkOption4 = LinkOption.NOFOLLOW_LINKS;
                                if (Files.notExists(pathM3, linkOption4) && ((Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file, "worker.requested"), linkOption4) || z11) && oemHelperEquivalent(runtimePackage2, runtimePackage3))) {
                                    z17 = true;
                                }
                            }
                        }
                        if (z5 && ((z16 || (z14 && (runtimePackage3.getProfile().getVivoCnCamera() || runtimePackage3.getProfile().getVivoZaloAudio() || runtimePackage3.getProfile().getVivoDeviceNotice()))) && !Intrinsics.areEqual(runtimePackage3.getProfile().hash, str16) && Intrinsics.areEqual(str15, runtimePackage3.getProfile().id) && Intrinsics.areEqual(runtimePackage2.getProfile().id, runtimePackage3.getProfile().id) && Intrinsics.areEqual(romProfile2.deviceId, runtimePackage3.getProfile().deviceId) && Intrinsics.areEqual(romProfile2.flow, runtimePackage3.getProfile().flow) && (Intrinsics.areEqual(romSource4, runtimePackage2.archive) || runtimePackage3.getProfile().getVivoCnCamera()))) {
                            z18 = z17;
                            if (Intrinsics.areEqual(runtimePackage3.getProfile().wipeData ? "Xóa toàn bộ dữ liệu qua recovery" : "Giữ dữ liệu", runtimePackage2.getProfile().wipeData ? "Xóa toàn bộ dữ liệu qua recovery" : "Giữ dữ liệu") && runtimePackage3.getProfile().wipeData == runtimePackage2.getProfile().wipeData && runtimePackage3.getProfile().optionalWipe == runtimePackage2.getProfile().optionalWipe) {
                                z20 = z14;
                                z19 = z15;
                                List listListOf7 = UnsignedKt.listOf((Object[]) new String[]{"quarantine.requested", "quarantine.ok", "users.before.json", "users.prepared.json", "preload-upgrade.json"});
                                if (!listListOf7.isEmpty()) {
                                    Iterator it13 = listListOf7.iterator();
                                    while (true) {
                                        if (it13.hasNext()) {
                                            if (!Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file, (String) it13.next()), LinkOption.NOFOLLOW_LINKS)) {
                                            }
                                        } else if (oemPackagesCompatible(file, runtimePackage2, runtimePackage3)) {
                                            z21 = true;
                                        }
                                    }
                                } else if (oemPackagesCompatible(file, runtimePackage2, runtimePackage3)) {
                                    z21 = true;
                                }
                                if (z9 && !z19 && !z18 && !z21 && str18 == null) {
                                    return null;
                                }
                                if (z21 && !Intrinsics.areEqual(runtimePackage3.getProfile().hash, str16)) {
                                    return null;
                                }
                                if (runtimePackage2 != null) {
                                    long j3 = runtimePackage2.revision;
                                    if (z18 && j < j3) {
                                        return null;
                                    }
                                    if (!z9 && j == j3) {
                                        return null;
                                    }
                                }
                                obj = Unit.INSTANCE;
                                if (z9) {
                                    if (z24 || !runtimePackage3.eligible(str20) || !Intrinsics.areEqual(str19, romProfile2.getRuntimeChannel())) {
                                        return null;
                                    }
                                    try {
                                        SimUpgrade.requireObserverRefreshReady$default(JobStore.Companion, file, null, 14);
                                        objCreateFailure7 = obj;
                                    } catch (Throwable th2) {
                                        objCreateFailure7 = ResultKt.createFailure(th2);
                                    }
                                    if (objCreateFailure7 instanceof Result.Failure) {
                                        return null;
                                    }
                                }
                                if (runtimePackage3.getX10pmCompactRepair$app()) {
                                    if (z24 || !runtimePackage3.eligible(str20) || !Intrinsics.areEqual(file.getName(), runtimePackage3.getX10pmRepairSession$app())) {
                                        return null;
                                    }
                                    try {
                                        SimUpgrade simUpgrade = JobStore.Companion;
                                        SimUpgrade.requirePreloadUpgradeReady$default(simUpgrade, file, true, 4);
                                        SimUpgrade.requireObserverRefreshReady$default(simUpgrade, file, null, 14);
                                        objCreateFailure6 = obj;
                                    } catch (Throwable th3) {
                                        objCreateFailure6 = ResultKt.createFailure(th3);
                                    }
                                    if (objCreateFailure6 instanceof Result.Failure) {
                                        return null;
                                    }
                                }
                                if (runtimePackage3.getX10pmSourceRepair$app()) {
                                    if (z24 || !runtimePackage3.eligible(str20)) {
                                        return null;
                                    }
                                    try {
                                        SimUpgrade simUpgrade2 = JobStore.Companion;
                                        SimUpgrade.requirePreloadUpgradeReady$default(simUpgrade2, file, true, 4);
                                        SimUpgrade.requireObserverRefreshReady$default(simUpgrade2, file, null, 14);
                                        objCreateFailure5 = obj;
                                    } catch (Throwable th4) {
                                        objCreateFailure5 = ResultKt.createFailure(th4);
                                    }
                                    if (objCreateFailure5 instanceof Result.Failure) {
                                        return null;
                                    }
                                }
                                if (!runtimePackage3.getX9GeometryRepair$app()) {
                                    jSONObject2 = jSONObject;
                                } else {
                                    if (z24 || !runtimePackage3.eligible(str20)) {
                                        return null;
                                    }
                                    String name2 = file.getName();
                                    jSONObject2 = jSONObject;
                                    JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("helperRepair");
                                    String strOptString2 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("session") : null;
                                    if (strOptString2 == null) {
                                        strOptString2 = "";
                                    }
                                    if (!Intrinsics.areEqual(name2, strOptString2)) {
                                        return null;
                                    }
                                    try {
                                        SimUpgrade simUpgrade3 = JobStore.Companion;
                                        SimUpgrade.requirePreloadUpgradeReady$default(simUpgrade3, file, true, 4);
                                        SimUpgrade.requireObserverRefreshReady$default(simUpgrade3, file, null, 14);
                                        objCreateFailure4 = obj;
                                    } catch (Throwable th5) {
                                        objCreateFailure4 = ResultKt.createFailure(th5);
                                    }
                                    if (objCreateFailure4 instanceof Result.Failure) {
                                        return null;
                                    }
                                }
                                if (runtimePackage3.getX10GeometryRepair$app()) {
                                    if (z24 || !runtimePackage3.eligible(str20)) {
                                        return null;
                                    }
                                    try {
                                        SimUpgrade simUpgrade4 = JobStore.Companion;
                                        SimUpgrade.requirePreloadUpgradeReady$default(simUpgrade4, file, runtimePackage2 != null && runtimePackage2.getX10GeometryRepair$app(), 4);
                                        SimUpgrade.requireObserverRefreshReady$default(simUpgrade4, file, null, 14);
                                        objCreateFailure3 = obj;
                                    } catch (Throwable th6) {
                                        objCreateFailure3 = ResultKt.createFailure(th6);
                                    }
                                    if (objCreateFailure3 instanceof Result.Failure) {
                                        return null;
                                    }
                                }
                                if (runtimePackage3.getInactivePreloaderRepair$app()) {
                                    if (!runtimePackage3.getSharedInactivePreloaderRepair$app()) {
                                        HistoricalSessionPolicy historicalSessionPolicy = HistoricalSessionPolicy.INSTANCE;
                                        name = file.getName();
                                        name.getClass();
                                        if (!HistoricalSessionPolicy.allowsLegacyUnsharedPreloaderRepair(name)) {
                                            return null;
                                        }
                                    }
                                    try {
                                        obj2 = obj;
                                        try {
                                            SimUpgrade.requirePreloadUpgradeReady$default(JobStore.Companion, file, true, 4);
                                            objCreateFailure2 = obj2;
                                        } catch (Throwable th7) {
                                            th = th7;
                                            objCreateFailure2 = ResultKt.createFailure(th);
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                        obj2 = obj;
                                    }
                                    if (objCreateFailure2 instanceof Result.Failure) {
                                        return null;
                                    }
                                    pathM = ErrorCode$EnumUnboxingLocalUtility.m(file, "preloader.requested");
                                    linkOption = LinkOption.NOFOLLOW_LINKS;
                                    if (Files.notExists(pathM, linkOption) || !Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file, "preloader.done"), linkOption)) {
                                        return null;
                                    }
                                } else {
                                    obj2 = obj;
                                }
                                if (z21) {
                                    str3 = "done";
                                    str4 = "write.started";
                                    str5 = "Failed requirement.";
                                    str16 = str16;
                                    z22 = z23;
                                    str6 = str;
                                    if (runtimePackage2 == null) {
                                        Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
                                        return null;
                                    }
                                    if (!Intrinsics.areEqual(romSource4, runtimePackage2.archive) && !runtimePackage3.getProfile().getVivoCnCamera()) {
                                        Util$$ExternalSyntheticLambda2.m(str5);
                                        return null;
                                    }
                                } else {
                                    str5 = "Failed requirement.";
                                    str3 = "done";
                                    if (!Arrays.equals(runtimePackage3.getProfile().raw, romProfile2.raw)) {
                                        Util$$ExternalSyntheticLambda2.m(str5);
                                        return null;
                                    }
                                    if (runtimePackage2 != null) {
                                        str6 = str;
                                        if (Intrinsics.areEqual(str6, runtimePackage2.rootKind)) {
                                            str4 = "write.started";
                                            z22 = z23;
                                            if (z22 == runtimePackage2.rootNeedsMemfd) {
                                                if (Intrinsics.areEqual(romSource4, runtimePackage2.archive)) {
                                                    if (z19 && !z18) {
                                                        if (Arrays.equals(runtimePackage3.asset("assets.json"), runtimePackage2.asset("assets.json"))) {
                                                        }
                                                    }
                                                    listListOf4 = UnsignedKt.listOf((Object[]) new String[]{"snapshot.pb", "bundle.json"});
                                                    if (!listListOf4.isEmpty()) {
                                                        it9 = listListOf4.iterator();
                                                        while (it9.hasNext()) {
                                                            str12 = (String) it9.next();
                                                            it10 = it9;
                                                            if (Arrays.equals(runtimePackage3.asset(str12), runtimePackage2.asset(str12))) {
                                                                it9 = it10;
                                                            }
                                                        }
                                                    }
                                                }
                                                Util$$ExternalSyntheticLambda2.m(str5);
                                                return null;
                                            }
                                        }
                                        Util$$ExternalSyntheticLambda2.m(str5);
                                        return null;
                                    }
                                    str6 = str;
                                    str4 = "write.started";
                                    str16 = str16;
                                    z22 = z23;
                                }
                                if (runtimePackage2 != null || z9) {
                                    if (function1 == null) {
                                        return null;
                                    }
                                    if (!romProfile2.userspaceCow && !runtimePackage3.getManifestIdentityRepair()) {
                                        jSONObjectOptJSONObject = jSONObject2.optJSONObject("helperRepair");
                                        if (jSONObjectOptJSONObject != null) {
                                            strOptString = jSONObjectOptJSONObject.optString("mode");
                                        } else {
                                            strOptString = null;
                                        }
                                        if (Intrinsics.areEqual(strOptString, "physical-write-access-v1")) {
                                        }
                                        Util$$ExternalSyntheticLambda2.m(str5);
                                        return null;
                                    }
                                    if (Intrinsics.areEqual(str6, PayloadRegistry.kinds.get(str14)) && z22 == RuntimePackageKt.payloadNeedsMemfd(str14)) {
                                        if (runtimePackage2 != null || (romSource2 = runtimePackage2.archive) == null) {
                                            romSource2 = romSource;
                                        }
                                        if (!Intrinsics.areEqual(romSource4, romSource2)) {
                                            Util$$ExternalSyntheticLambda2.m(str5);
                                            return null;
                                        }
                                        jSONObject3 = new JSONObject(new String((byte[]) function1.invoke(str13 + "/assets.json"), Charsets.UTF_8));
                                        if (jSONObject3.length() == runtimePackage3.getFlags().length()) {
                                            Iterator<String> itKeys2 = jSONObject3.keys();
                                            itKeys2.getClass();
                                            it = ((ConstrainedOnceSequence) SequencesKt.asSequence(itKeys2)).iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    String str22 = (String) it.next();
                                                    if ((!z9 || !Intrinsics.areEqual(str22, "cmt-core")) && !Intrinsics.areEqual(jSONObject3.get(str22), runtimePackage3.getFlags().get(str22))) {
                                                    }
                                                    jSONObject3 = jSONObject3;
                                                } else {
                                                    listListOf = UnsignedKt.listOf((Object[]) new String[]{"snapshot.pb", "bundle.json"});
                                                    if (!listListOf.isEmpty()) {
                                                        for (String str23 : listListOf) {
                                                            bArrAsset = runtimePackage3.asset(str23);
                                                            if (Intrinsics.areEqual(str23, "bundle.json")) {
                                                                bArr = romProfile2.archiveManifest;
                                                            } else {
                                                                bArr = (byte[]) function1.invoke(str13 + "/" + str23);
                                                            }
                                                            if (!Arrays.equals(bArrAsset, bArr)) {
                                                                Util$$ExternalSyntheticLambda2.m(str5);
                                                                return null;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        Util$$ExternalSyntheticLambda2.m(str5);
                                        return null;
                                    }
                                    Util$$ExternalSyntheticLambda2.m(str5);
                                    return null;
                                }
                                str7 = runtimePackage3.targetPreloaderHash;
                                if (runtimePackage2 != null) {
                                    str8 = runtimePackage2.targetPreloaderHash;
                                } else {
                                    str8 = null;
                                }
                                if (!Intrinsics.areEqual(str7, str8)) {
                                    try {
                                        try {
                                            SimUpgrade.requirePreloadUpgradeReady$default(JobStore.Companion, file, true, 4);
                                            objCreateFailure = obj2;
                                        } catch (Throwable th9) {
                                            th = th9;
                                            objCreateFailure = ResultKt.createFailure(th);
                                        }
                                    } catch (Throwable th10) {
                                        th = th10;
                                    }
                                    if (objCreateFailure instanceof Result.Failure) {
                                        return null;
                                    }
                                    listListOf2 = UnsignedKt.listOf((Object[]) new String[]{"preloader.requested", "preloader.done", "preloader.kept"});
                                    if (!listListOf2.isEmpty()) {
                                        it2 = listListOf2.iterator();
                                        while (it2.hasNext()) {
                                            if (!Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file, (String) it2.next()), LinkOption.NOFOLLOW_LINKS)) {
                                                return null;
                                            }
                                        }
                                    }
                                }
                                String str24 = "session.json";
                                jSONObject4 = new JSONObject(FilesKt.readText(new File(file, "session.json"), Charsets.UTF_8));
                                if (Intrinsics.areEqual(jSONObject4.getString("id"), file.getName()) && Intrinsics.areEqual(jSONObject4.getString("profile"), str15)) {
                                    String str25 = "hash";
                                    str9 = str16;
                                    if (Intrinsics.areEqual(jSONObject4.getString("hash"), str9) && Intrinsics.areEqual(FilesKt.readText(new File(file, "profile.sha"), Charsets.UTF_8), str9)) {
                                        if (z21) {
                                            if (!ErrorCode$EnumUnboxingLocalUtility.m725m(file, str4)) {
                                                Regex regex10 = SessionLedger.HEX64;
                                                if (!SessionLedger.isOemEngineOwned$default(SessionLedger.scanDiskFacts(file))) {
                                                    if (!SessionLedger.project(SessionLedger.scanDiskFacts(file), new LedgerQuery(null, null, 0, null, "", null, false, null, null, 4079)).hasEngineJournal) {
                                                        file2 = new File(file, "engine-package.json");
                                                        if (runtimePackage3.getProfile().getPublicOem() || !Files.isRegularFile(file2.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                                                            enginePackage = null;
                                                        } else {
                                                            enginePackage = new EnginePackage(new JSONObject(FilesKt.readText(file2, Charsets.UTF_8)));
                                                        }
                                                        if (enginePackage != null) {
                                                            enginePackageMatchingNextEnginePackage = matchingNextEnginePackage(enginePackage, runtimePackage3);
                                                        } else {
                                                            enginePackageMatchingNextEnginePackage = null;
                                                        }
                                                        if (enginePackage == null && enginePackageMatchingNextEnginePackage == null && !hasCompatibleRestageEnginePackage(enginePackage, runtimePackage3)) {
                                                            Util$$ExternalSyntheticLambda2.m(str5);
                                                            return null;
                                                        }
                                                        zIsRegularFile = Files.isRegularFile(ErrorCode$EnumUnboxingLocalUtility.m(file, "package.ok"), LinkOption.NOFOLLOW_LINKS);
                                                        if (enginePackageMatchingNextEnginePackage == null) {
                                                            iterableMinus = EmptySet.INSTANCE;
                                                        } else if (enginePackageMatchingNextEnginePackage.isRawZip()) {
                                                            iterableMinus = EnginePackageKt.VIVO_RAW_ZIP_SIGNED_INPUTS;
                                                        } else {
                                                            iterableMinus = SetsKt.minus(SupportBundle.engineInputs);
                                                        }
                                                        if (enginePackageMatchingNextEnginePackage != null) {
                                                            iterable = iterableMinus;
                                                            jSONObject5 = jSONObject4;
                                                            if ((iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                                                                it7 = iterable.iterator();
                                                                while (it7.hasNext()) {
                                                                    it8 = it7;
                                                                    if (Files.isRegularFile(ErrorCode$EnumUnboxingLocalUtility.m(file, (String) it7.next()), LinkOption.NOFOLLOW_LINKS)) {
                                                                        z25 = true;
                                                                        break;
                                                                    }
                                                                    it7 = it8;
                                                                }
                                                            }
                                                        } else {
                                                            jSONObject5 = jSONObject4;
                                                        }
                                                        if (enginePackageMatchingNextEnginePackage == null && (zIsRegularFile || z25)) {
                                                            Iterable iterable2 = iterableMinus;
                                                            linkedHashMap = new LinkedHashMap(UnsignedKt.coerceAtLeast(MapsKt__MapsKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable2)), 16));
                                                            Iterator it14 = iterable2.iterator();
                                                            while (it14.hasNext()) {
                                                                Object next = it14.next();
                                                                String str26 = (String) next;
                                                                Iterator it15 = it14;
                                                                RuntimePackage runtimePackage4 = runtimePackage3;
                                                                byte[] bArrDecode = Base64.getDecoder().decode(enginePackageMatchingNextEnginePackage.signedFiles.getString(str26));
                                                                JSONObject jSONObject7 = enginePackageMatchingNextEnginePackage.files.getJSONObject(str26);
                                                                String str27 = str25;
                                                                String str28 = str24;
                                                                if (bArrDecode.length != jSONObject7.getLong("bytes") || !Intrinsics.areEqual(RomProfileKt.sha256(bArrDecode), jSONObject7.getString("sha256"))) {
                                                                    Util$$ExternalSyntheticLambda2.m(str5);
                                                                    return null;
                                                                }
                                                                linkedHashMap.put(next, bArrDecode);
                                                                it14 = it15;
                                                                str24 = str28;
                                                                str25 = str27;
                                                                runtimePackage3 = runtimePackage4;
                                                            }
                                                            str10 = str25;
                                                            str11 = str24;
                                                            runtimePackage = runtimePackage3;
                                                        } else {
                                                            str10 = "hash";
                                                            str11 = "session.json";
                                                            runtimePackage = runtimePackage3;
                                                            linkedHashMap = EmptyMap.INSTANCE;
                                                        }
                                                        if (runtimePackage2 != null) {
                                                            romSource3 = runtimePackage2.archive;
                                                        } else {
                                                            romSource3 = null;
                                                        }
                                                        zAreEqual = Intrinsics.areEqual(romSource4, romSource3);
                                                        it4 = UnsignedKt.listOf((Object[]) new String[]{"session.plan", "session.sha", "resolved-session.json", "session-receipt.failure", "wipe.authorized", "dryrun.boot", "probe.boot", "identity.wire", "identity.sig", "identity.admitted", "factory.identity", "art-inspect.json", "ota.prepare.requested", "ota.prepare.ok", "ota.before.json", "ota.after.json", "prepare.apk", "prepare.apk.sha", "license.wire", "license.sig", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok", "worker.requested", "worker.failure", "worker.first-failure", "vivo.postfix.failed", "vivo.cn_camera.failed", "vivo.zalo_audio.failed", "vivo.device_notice.failed", "engine.step", "status.json"}).iterator();
                                                        while (it4.hasNext()) {
                                                            Files.deleteIfExists(new File(file, (String) it4.next()).toPath());
                                                        }
                                                        if (!zAreEqual) {
                                                            Files.deleteIfExists(new File(file, "package.ok").toPath());
                                                            Files.deleteIfExists(new File(file, "rom.uri").toPath());
                                                        }
                                                        if (enginePackage != null && enginePackageMatchingNextEnginePackage == null) {
                                                            setBuilder = new SetBuilder();
                                                            setBuilder.addAll(SupportBundle.engineInputs);
                                                            itKeys = enginePackage.files.keys();
                                                            itKeys.getClass();
                                                            while (itKeys.hasNext()) {
                                                                String next2 = itKeys.next();
                                                                next2.getClass();
                                                                setBuilder.add(enginePackage.stagedFileName$app(next2));
                                                            }
                                                            it6 = TuplesKt.build(setBuilder).iterator();
                                                            while (((Table) it6).hasNext()) {
                                                                Files.deleteIfExists(new File(file, (String) ((MapBuilder.KeysItr) it6).next()).toPath());
                                                            }
                                                            Files.deleteIfExists(file2.toPath());
                                                            Files.deleteIfExists(new File(file, "package.ok").toPath());
                                                            Files.deleteIfExists(new File(file, "rom.uri").toPath());
                                                        }
                                                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                                                            String str29 = (String) entry.getKey();
                                                            byte[] bArr2 = (byte[]) entry.getValue();
                                                            SimUpgrade simUpgrade5 = JobStore.Companion;
                                                            File file5 = new File(file, str29);
                                                            bArr2.getClass();
                                                            SimUpgrade.atomic(file5, bArr2);
                                                        }
                                                        if (enginePackageMatchingNextEnginePackage != null) {
                                                            SimUpgrade simUpgrade6 = JobStore.Companion;
                                                            SimUpgrade.atomic(file2, Trace.encode(enginePackageMatchingNextEnginePackage.json));
                                                        }
                                                        if (runtimePackage.getProfile().getKeepLab()) {
                                                            SimUpgrade simUpgrade7 = JobStore.Companion;
                                                            SimUpgrade.atomic(new File(file, "executor.protocol"), "2");
                                                            File file6 = new File(file, "effective-contract.json");
                                                            String str30 = runtimePackage.getProfile().effectiveContract;
                                                            str30.getClass();
                                                            SimUpgrade.atomic(file6, str30);
                                                            File file7 = new File(file, "effective-contract.sha");
                                                            String str31 = runtimePackage.getProfile().effectiveContractHash;
                                                            str31.getClass();
                                                            SimUpgrade.atomic(file7, str31);
                                                            if (runtimePackage.getProfile().getPublicOem() || !Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file, "users.profile.json"), LinkOption.NOFOLLOW_LINKS)) {
                                                                SimUpgrade.atomic(new File(file, "users.profile.json"), runtimePackage.getProfile().raw);
                                                            }
                                                            it5 = UnsignedKt.listOf((Object[]) new String[]{"keep-canary.requested", "keep-canary.json"}).iterator();
                                                            while (it5.hasNext()) {
                                                                file3 = new File(file, (String) it5.next());
                                                                if (Files.isRegularFile(file3.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                                                                    length = file3.length();
                                                                    if (1 > length && length < 4097) {
                                                                        JSONObject jSONObject8 = new JSONObject(FilesKt.readText(file3, Charsets.UTF_8));
                                                                        if (Intrinsics.areEqual(jSONObject8.optString("profileSha256"), str9)) {
                                                                            jSONObject8.put("profileSha256", runtimePackage.getProfile().hash).put("contractSha256", runtimePackage.getProfile().effectiveContractHash);
                                                                            SimUpgrade simUpgrade8 = JobStore.Companion;
                                                                            ErrorCode$EnumUnboxingLocalUtility.m(file3, jSONObject8);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        SimUpgrade simUpgrade9 = JobStore.Companion;
                                                        File file8 = new File(file, str11);
                                                        String string2 = new JSONObject(jSONObject5.toString()).put(str10, runtimePackage.getProfile().hash).toString();
                                                        string2.getClass();
                                                        SimUpgrade.atomic(file8, string2);
                                                        SimUpgrade.atomic(new File(file, "profile.sha"), runtimePackage.getProfile().hash);
                                                        if (zIsRegularFile && zAreEqual) {
                                                            if (enginePackageMatchingNextEnginePackage != null) {
                                                                SimUpgrade.atomic(new File(file, "package.ok"), runtimePackage.getProfile().hash + "\n" + enginePackageMatchingNextEnginePackage.archive.hash + "\n" + enginePackageMatchingNextEnginePackage.approval);
                                                            } else if (!runtimePackage.getProfile().getPublicOem()) {
                                                                SimUpgrade.atomic(new File(file, "package.ok"), runtimePackage.getProfile().hash);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            Util$$ExternalSyntheticLambda2.m(str5);
                                            return null;
                                        }
                                        runtimePackage = runtimePackage3;
                                        if ((z19 || z18) && !ErrorCode$EnumUnboxingLocalUtility.m725m(file, str3) && ((z11 && z12) || z20)) {
                                            if (z5) {
                                                listListOf3 = SessionLedger.OEM_PRE_UPDATE_ABORT_STALE_MARKERS;
                                            } else if (z20) {
                                                listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "worker.first-failure", "vivo.postfix.failed", "vivo.cn_camera.failed", "vivo.zalo_audio.failed", "vivo.device_notice.failed", "engine.step", "status.json", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                                            } else {
                                                listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                                            }
                                            it3 = listListOf3.iterator();
                                            while (it3.hasNext()) {
                                                Files.deleteIfExists(new File(file, (String) it3.next()).toPath());
                                            }
                                            if (z5) {
                                                Regex regex11 = SessionLedger.HEX64;
                                                SessionLedger.clearUnlockedWorkerLease(file);
                                            }
                                        }
                                        SimUpgrade simUpgrade10 = JobStore.Companion;
                                        RuntimePackage runtimePackage5 = runtimePackage;
                                        SimUpgrade.atomic(new File(file, str2), runtimePackage5.envelope);
                                        return runtimePackage5.getProfile();
                                    }
                                }
                                Util$$ExternalSyntheticLambda2.m(str5);
                                return null;
                            }
                            z21 = false;
                            if (z9) {
                            }
                            if (z21) {
                            }
                            if (runtimePackage2 != null) {
                                long j4 = runtimePackage2.revision;
                                if (z18) {
                                }
                                if (!z9) {
                                    return null;
                                }
                            }
                            obj = Unit.INSTANCE;
                            if (z9) {
                                if (z24) {
                                    return null;
                                }
                                return null;
                            }
                            if (runtimePackage3.getX10pmCompactRepair$app()) {
                                if (z24) {
                                    return null;
                                }
                                return null;
                            }
                            if (runtimePackage3.getX10pmSourceRepair$app()) {
                                if (z24) {
                                    return null;
                                }
                                return null;
                            }
                            if (!runtimePackage3.getX9GeometryRepair$app()) {
                                if (z24) {
                                    return null;
                                }
                                return null;
                            }
                            jSONObject2 = jSONObject;
                            if (runtimePackage3.getX10GeometryRepair$app()) {
                                if (z24) {
                                    return null;
                                }
                                return null;
                            }
                            if (runtimePackage3.getInactivePreloaderRepair$app()) {
                                if (!runtimePackage3.getSharedInactivePreloaderRepair$app()) {
                                    HistoricalSessionPolicy historicalSessionPolicy2 = HistoricalSessionPolicy.INSTANCE;
                                    name = file.getName();
                                    name.getClass();
                                    if (!HistoricalSessionPolicy.allowsLegacyUnsharedPreloaderRepair(name)) {
                                        return null;
                                    }
                                }
                                obj2 = obj;
                                SimUpgrade.requirePreloadUpgradeReady$default(JobStore.Companion, file, true, 4);
                                objCreateFailure2 = obj2;
                                if (objCreateFailure2 instanceof Result.Failure) {
                                    return null;
                                }
                                pathM = ErrorCode$EnumUnboxingLocalUtility.m(file, "preloader.requested");
                                linkOption = LinkOption.NOFOLLOW_LINKS;
                                if (Files.notExists(pathM, linkOption)) {
                                    return null;
                                }
                                return null;
                            }
                            obj2 = obj;
                            if (z21) {
                                str5 = "Failed requirement.";
                                str3 = "done";
                                if (!Arrays.equals(runtimePackage3.getProfile().raw, romProfile2.raw)) {
                                    Util$$ExternalSyntheticLambda2.m(str5);
                                    return null;
                                }
                                if (runtimePackage2 != null) {
                                    str6 = str;
                                    if (Intrinsics.areEqual(str6, runtimePackage2.rootKind)) {
                                        str4 = "write.started";
                                        z22 = z23;
                                        if (z22 == runtimePackage2.rootNeedsMemfd) {
                                            if (Intrinsics.areEqual(romSource4, runtimePackage2.archive)) {
                                                if (z19) {
                                                    listListOf4 = UnsignedKt.listOf((Object[]) new String[]{"snapshot.pb", "bundle.json"});
                                                    if (!listListOf4.isEmpty()) {
                                                        it9 = listListOf4.iterator();
                                                        while (it9.hasNext()) {
                                                            str12 = (String) it9.next();
                                                            it10 = it9;
                                                            if (Arrays.equals(runtimePackage3.asset(str12), runtimePackage2.asset(str12))) {
                                                                it9 = it10;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    listListOf4 = UnsignedKt.listOf((Object[]) new String[]{"snapshot.pb", "bundle.json"});
                                                    if (!listListOf4.isEmpty()) {
                                                        it9 = listListOf4.iterator();
                                                        while (it9.hasNext()) {
                                                            str12 = (String) it9.next();
                                                            it10 = it9;
                                                            if (Arrays.equals(runtimePackage3.asset(str12), runtimePackage2.asset(str12))) {
                                                                it9 = it10;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            Util$$ExternalSyntheticLambda2.m(str5);
                                            return null;
                                        }
                                    }
                                    Util$$ExternalSyntheticLambda2.m(str5);
                                    return null;
                                }
                                str6 = str;
                                str4 = "write.started";
                                str16 = str16;
                                z22 = z23;
                            } else {
                                str3 = "done";
                                str4 = "write.started";
                                str5 = "Failed requirement.";
                                str16 = str16;
                                z22 = z23;
                                str6 = str;
                                if (runtimePackage2 == null) {
                                    Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
                                    return null;
                                }
                                if (!Intrinsics.areEqual(romSource4, runtimePackage2.archive)) {
                                    Util$$ExternalSyntheticLambda2.m(str5);
                                    return null;
                                }
                            }
                            if (runtimePackage2 != null) {
                                if (function1 == null) {
                                    return null;
                                }
                                if (!romProfile2.userspaceCow) {
                                    jSONObjectOptJSONObject = jSONObject2.optJSONObject("helperRepair");
                                    if (jSONObjectOptJSONObject != null) {
                                        strOptString = jSONObjectOptJSONObject.optString("mode");
                                    } else {
                                        strOptString = null;
                                    }
                                    if (Intrinsics.areEqual(strOptString, "physical-write-access-v1")) {
                                    }
                                    Util$$ExternalSyntheticLambda2.m(str5);
                                    return null;
                                }
                                if (Intrinsics.areEqual(str6, PayloadRegistry.kinds.get(str14))) {
                                    if (runtimePackage2 != null) {
                                        romSource2 = romSource;
                                    } else {
                                        romSource2 = romSource;
                                    }
                                    if (!Intrinsics.areEqual(romSource4, romSource2)) {
                                        Util$$ExternalSyntheticLambda2.m(str5);
                                        return null;
                                    }
                                    jSONObject3 = new JSONObject(new String((byte[]) function1.invoke(str13 + "/assets.json"), Charsets.UTF_8));
                                    if (jSONObject3.length() == runtimePackage3.getFlags().length()) {
                                        Iterator<String> itKeys3 = jSONObject3.keys();
                                        itKeys3.getClass();
                                        it = ((ConstrainedOnceSequence) SequencesKt.asSequence(itKeys3)).iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                String str210 = (String) it.next();
                                                if (!z9) {
                                                }
                                                jSONObject3 = jSONObject3;
                                            } else {
                                                listListOf = UnsignedKt.listOf((Object[]) new String[]{"snapshot.pb", "bundle.json"});
                                                if (!listListOf.isEmpty()) {
                                                    while (r0.hasNext()) {
                                                        bArrAsset = runtimePackage3.asset(str23);
                                                        if (Intrinsics.areEqual(str23, "bundle.json")) {
                                                            bArr = romProfile2.archiveManifest;
                                                        } else {
                                                            bArr = (byte[]) function1.invoke(str13 + "/" + str23);
                                                        }
                                                        if (!Arrays.equals(bArrAsset, bArr)) {
                                                            Util$$ExternalSyntheticLambda2.m(str5);
                                                            return null;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    Util$$ExternalSyntheticLambda2.m(str5);
                                    return null;
                                }
                                Util$$ExternalSyntheticLambda2.m(str5);
                                return null;
                            }
                            if (function1 == null) {
                                return null;
                            }
                            if (!romProfile2.userspaceCow) {
                                jSONObjectOptJSONObject = jSONObject2.optJSONObject("helperRepair");
                                if (jSONObjectOptJSONObject != null) {
                                    strOptString = jSONObjectOptJSONObject.optString("mode");
                                } else {
                                    strOptString = null;
                                }
                                if (Intrinsics.areEqual(strOptString, "physical-write-access-v1")) {
                                }
                                Util$$ExternalSyntheticLambda2.m(str5);
                                return null;
                            }
                            if (Intrinsics.areEqual(str6, PayloadRegistry.kinds.get(str14))) {
                                if (runtimePackage2 != null) {
                                    romSource2 = romSource;
                                } else {
                                    romSource2 = romSource;
                                }
                                if (!Intrinsics.areEqual(romSource4, romSource2)) {
                                    Util$$ExternalSyntheticLambda2.m(str5);
                                    return null;
                                }
                                jSONObject3 = new JSONObject(new String((byte[]) function1.invoke(str13 + "/assets.json"), Charsets.UTF_8));
                                if (jSONObject3.length() == runtimePackage3.getFlags().length()) {
                                    Iterator<String> itKeys4 = jSONObject3.keys();
                                    itKeys4.getClass();
                                    it = ((ConstrainedOnceSequence) SequencesKt.asSequence(itKeys4)).iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            String str211 = (String) it.next();
                                            if (!z9) {
                                            }
                                            jSONObject3 = jSONObject3;
                                        } else {
                                            listListOf = UnsignedKt.listOf((Object[]) new String[]{"snapshot.pb", "bundle.json"});
                                            if (!listListOf.isEmpty()) {
                                                while (r0.hasNext()) {
                                                    bArrAsset = runtimePackage3.asset(str23);
                                                    if (Intrinsics.areEqual(str23, "bundle.json")) {
                                                        bArr = romProfile2.archiveManifest;
                                                    } else {
                                                        bArr = (byte[]) function1.invoke(str13 + "/" + str23);
                                                    }
                                                    if (!Arrays.equals(bArrAsset, bArr)) {
                                                        Util$$ExternalSyntheticLambda2.m(str5);
                                                        return null;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                Util$$ExternalSyntheticLambda2.m(str5);
                                return null;
                            }
                            Util$$ExternalSyntheticLambda2.m(str5);
                            return null;
                            str7 = runtimePackage3.targetPreloaderHash;
                            if (runtimePackage2 != null) {
                                str8 = runtimePackage2.targetPreloaderHash;
                            } else {
                                str8 = null;
                            }
                            if (!Intrinsics.areEqual(str7, str8)) {
                                SimUpgrade.requirePreloadUpgradeReady$default(JobStore.Companion, file, true, 4);
                                objCreateFailure = obj2;
                                if (objCreateFailure instanceof Result.Failure) {
                                    return null;
                                }
                                listListOf2 = UnsignedKt.listOf((Object[]) new String[]{"preloader.requested", "preloader.done", "preloader.kept"});
                                if (!listListOf2.isEmpty()) {
                                    it2 = listListOf2.iterator();
                                    while (it2.hasNext()) {
                                        if (!Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file, (String) it2.next()), LinkOption.NOFOLLOW_LINKS)) {
                                            return null;
                                        }
                                    }
                                }
                            }
                            String str212 = "session.json";
                            jSONObject4 = new JSONObject(FilesKt.readText(new File(file, "session.json"), Charsets.UTF_8));
                            if (Intrinsics.areEqual(jSONObject4.getString("id"), file.getName())) {
                                String str213 = "hash";
                                str9 = str16;
                                if (Intrinsics.areEqual(jSONObject4.getString("hash"), str9)) {
                                    if (z21) {
                                        if (!ErrorCode$EnumUnboxingLocalUtility.m725m(file, str4)) {
                                            Regex regex12 = SessionLedger.HEX64;
                                            if (!SessionLedger.isOemEngineOwned$default(SessionLedger.scanDiskFacts(file))) {
                                                if (!SessionLedger.project(SessionLedger.scanDiskFacts(file), new LedgerQuery(null, null, 0, null, "", null, false, null, null, 4079)).hasEngineJournal) {
                                                    file2 = new File(file, "engine-package.json");
                                                    if (runtimePackage3.getProfile().getPublicOem()) {
                                                        enginePackage = null;
                                                    } else {
                                                        enginePackage = null;
                                                    }
                                                    if (enginePackage != null) {
                                                        enginePackageMatchingNextEnginePackage = matchingNextEnginePackage(enginePackage, runtimePackage3);
                                                    } else {
                                                        enginePackageMatchingNextEnginePackage = null;
                                                    }
                                                    if (enginePackage == null) {
                                                    }
                                                    zIsRegularFile = Files.isRegularFile(ErrorCode$EnumUnboxingLocalUtility.m(file, "package.ok"), LinkOption.NOFOLLOW_LINKS);
                                                    if (enginePackageMatchingNextEnginePackage == null) {
                                                        iterableMinus = EmptySet.INSTANCE;
                                                    } else if (enginePackageMatchingNextEnginePackage.isRawZip()) {
                                                        iterableMinus = EnginePackageKt.VIVO_RAW_ZIP_SIGNED_INPUTS;
                                                    } else {
                                                        iterableMinus = SetsKt.minus(SupportBundle.engineInputs);
                                                    }
                                                    if (enginePackageMatchingNextEnginePackage != null) {
                                                        iterable = iterableMinus;
                                                        jSONObject5 = jSONObject4;
                                                        if (iterable instanceof Collection) {
                                                            it7 = iterable.iterator();
                                                            while (it7.hasNext()) {
                                                                it8 = it7;
                                                                if (Files.isRegularFile(ErrorCode$EnumUnboxingLocalUtility.m(file, (String) it7.next()), LinkOption.NOFOLLOW_LINKS)) {
                                                                    z25 = true;
                                                                    break;
                                                                }
                                                                it7 = it8;
                                                            }
                                                        } else {
                                                            it7 = iterable.iterator();
                                                            while (it7.hasNext()) {
                                                                it8 = it7;
                                                                if (Files.isRegularFile(ErrorCode$EnumUnboxingLocalUtility.m(file, (String) it7.next()), LinkOption.NOFOLLOW_LINKS)) {
                                                                    z25 = true;
                                                                    break;
                                                                }
                                                                it7 = it8;
                                                            }
                                                        }
                                                    } else {
                                                        jSONObject5 = jSONObject4;
                                                    }
                                                    if (enginePackageMatchingNextEnginePackage == null) {
                                                        str10 = "hash";
                                                        str11 = "session.json";
                                                        runtimePackage = runtimePackage3;
                                                        linkedHashMap = EmptyMap.INSTANCE;
                                                    } else {
                                                        str10 = "hash";
                                                        str11 = "session.json";
                                                        runtimePackage = runtimePackage3;
                                                        linkedHashMap = EmptyMap.INSTANCE;
                                                    }
                                                    if (runtimePackage2 != null) {
                                                        romSource3 = runtimePackage2.archive;
                                                    } else {
                                                        romSource3 = null;
                                                    }
                                                    zAreEqual = Intrinsics.areEqual(romSource4, romSource3);
                                                    it4 = UnsignedKt.listOf((Object[]) new String[]{"session.plan", "session.sha", "resolved-session.json", "session-receipt.failure", "wipe.authorized", "dryrun.boot", "probe.boot", "identity.wire", "identity.sig", "identity.admitted", "factory.identity", "art-inspect.json", "ota.prepare.requested", "ota.prepare.ok", "ota.before.json", "ota.after.json", "prepare.apk", "prepare.apk.sha", "license.wire", "license.sig", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok", "worker.requested", "worker.failure", "worker.first-failure", "vivo.postfix.failed", "vivo.cn_camera.failed", "vivo.zalo_audio.failed", "vivo.device_notice.failed", "engine.step", "status.json"}).iterator();
                                                    while (it4.hasNext()) {
                                                        Files.deleteIfExists(new File(file, (String) it4.next()).toPath());
                                                    }
                                                    if (!zAreEqual) {
                                                        Files.deleteIfExists(new File(file, "package.ok").toPath());
                                                        Files.deleteIfExists(new File(file, "rom.uri").toPath());
                                                    }
                                                    if (enginePackage != null) {
                                                        setBuilder = new SetBuilder();
                                                        setBuilder.addAll(SupportBundle.engineInputs);
                                                        itKeys = enginePackage.files.keys();
                                                        itKeys.getClass();
                                                        while (itKeys.hasNext()) {
                                                            String next3 = itKeys.next();
                                                            next3.getClass();
                                                            setBuilder.add(enginePackage.stagedFileName$app(next3));
                                                        }
                                                        it6 = TuplesKt.build(setBuilder).iterator();
                                                        while (((Table) it6).hasNext()) {
                                                            Files.deleteIfExists(new File(file, (String) ((MapBuilder.KeysItr) it6).next()).toPath());
                                                        }
                                                        Files.deleteIfExists(file2.toPath());
                                                        Files.deleteIfExists(new File(file, "package.ok").toPath());
                                                        Files.deleteIfExists(new File(file, "rom.uri").toPath());
                                                    }
                                                    while (r0.hasNext()) {
                                                        String str214 = (String) entry.getKey();
                                                        byte[] bArr3 = (byte[]) entry.getValue();
                                                        SimUpgrade simUpgrade11 = JobStore.Companion;
                                                        File file9 = new File(file, str214);
                                                        bArr3.getClass();
                                                        SimUpgrade.atomic(file9, bArr3);
                                                    }
                                                    if (enginePackageMatchingNextEnginePackage != null) {
                                                        SimUpgrade simUpgrade12 = JobStore.Companion;
                                                        SimUpgrade.atomic(file2, Trace.encode(enginePackageMatchingNextEnginePackage.json));
                                                    }
                                                    if (runtimePackage.getProfile().getKeepLab()) {
                                                        SimUpgrade simUpgrade13 = JobStore.Companion;
                                                        SimUpgrade.atomic(new File(file, "executor.protocol"), "2");
                                                        File file10 = new File(file, "effective-contract.json");
                                                        String str32 = runtimePackage.getProfile().effectiveContract;
                                                        str32.getClass();
                                                        SimUpgrade.atomic(file10, str32);
                                                        File file11 = new File(file, "effective-contract.sha");
                                                        String str33 = runtimePackage.getProfile().effectiveContractHash;
                                                        str33.getClass();
                                                        SimUpgrade.atomic(file11, str33);
                                                        if (runtimePackage.getProfile().getPublicOem()) {
                                                            SimUpgrade.atomic(new File(file, "users.profile.json"), runtimePackage.getProfile().raw);
                                                        } else {
                                                            SimUpgrade.atomic(new File(file, "users.profile.json"), runtimePackage.getProfile().raw);
                                                        }
                                                        it5 = UnsignedKt.listOf((Object[]) new String[]{"keep-canary.requested", "keep-canary.json"}).iterator();
                                                        while (it5.hasNext()) {
                                                            file3 = new File(file, (String) it5.next());
                                                            if (Files.isRegularFile(file3.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                                                                length = file3.length();
                                                                if (1 > length) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                    SimUpgrade simUpgrade14 = JobStore.Companion;
                                                    File file12 = new File(file, str11);
                                                    String string3 = new JSONObject(jSONObject5.toString()).put(str10, runtimePackage.getProfile().hash).toString();
                                                    string3.getClass();
                                                    SimUpgrade.atomic(file12, string3);
                                                    SimUpgrade.atomic(new File(file, "profile.sha"), runtimePackage.getProfile().hash);
                                                    if (zIsRegularFile) {
                                                        if (enginePackageMatchingNextEnginePackage != null) {
                                                            SimUpgrade.atomic(new File(file, "package.ok"), runtimePackage.getProfile().hash + "\n" + enginePackageMatchingNextEnginePackage.archive.hash + "\n" + enginePackageMatchingNextEnginePackage.approval);
                                                        } else if (!runtimePackage.getProfile().getPublicOem()) {
                                                            SimUpgrade.atomic(new File(file, "package.ok"), runtimePackage.getProfile().hash);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        Util$$ExternalSyntheticLambda2.m(str5);
                                        return null;
                                    }
                                    runtimePackage = runtimePackage3;
                                    if (z19) {
                                        if (z5) {
                                            listListOf3 = SessionLedger.OEM_PRE_UPDATE_ABORT_STALE_MARKERS;
                                        } else if (z20) {
                                            listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "worker.first-failure", "vivo.postfix.failed", "vivo.cn_camera.failed", "vivo.zalo_audio.failed", "vivo.device_notice.failed", "engine.step", "status.json", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                                        } else {
                                            listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                                        }
                                        it3 = listListOf3.iterator();
                                        while (it3.hasNext()) {
                                            Files.deleteIfExists(new File(file, (String) it3.next()).toPath());
                                        }
                                        if (z5) {
                                            Regex regex13 = SessionLedger.HEX64;
                                            SessionLedger.clearUnlockedWorkerLease(file);
                                        }
                                    } else {
                                        if (z5) {
                                            listListOf3 = SessionLedger.OEM_PRE_UPDATE_ABORT_STALE_MARKERS;
                                        } else if (z20) {
                                            listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "worker.first-failure", "vivo.postfix.failed", "vivo.cn_camera.failed", "vivo.zalo_audio.failed", "vivo.device_notice.failed", "engine.step", "status.json", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                                        } else {
                                            listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                                        }
                                        it3 = listListOf3.iterator();
                                        while (it3.hasNext()) {
                                            Files.deleteIfExists(new File(file, (String) it3.next()).toPath());
                                        }
                                        if (z5) {
                                            Regex regex14 = SessionLedger.HEX64;
                                            SessionLedger.clearUnlockedWorkerLease(file);
                                        }
                                    }
                                    SimUpgrade simUpgrade15 = JobStore.Companion;
                                    RuntimePackage runtimePackage6 = runtimePackage;
                                    SimUpgrade.atomic(new File(file, str2), runtimePackage6.envelope);
                                    return runtimePackage6.getProfile();
                                }
                            }
                            Util$$ExternalSyntheticLambda2.m(str5);
                            return null;
                        }
                        z18 = z17;
                        z20 = z14;
                        z19 = z15;
                        z21 = false;
                        if (z9) {
                        }
                        if (z21) {
                        }
                        if (runtimePackage2 != null) {
                            long j5 = runtimePackage2.revision;
                            if (z18) {
                            }
                            if (!z9) {
                                return null;
                            }
                        }
                        obj = Unit.INSTANCE;
                        if (z9) {
                            if (z24) {
                                return null;
                            }
                            return null;
                        }
                        if (runtimePackage3.getX10pmCompactRepair$app()) {
                            if (z24) {
                                return null;
                            }
                            return null;
                        }
                        if (runtimePackage3.getX10pmSourceRepair$app()) {
                            if (z24) {
                                return null;
                            }
                            return null;
                        }
                        if (!runtimePackage3.getX9GeometryRepair$app()) {
                            if (z24) {
                                return null;
                            }
                            return null;
                        }
                        jSONObject2 = jSONObject;
                        if (runtimePackage3.getX10GeometryRepair$app()) {
                            if (z24) {
                                return null;
                            }
                            return null;
                        }
                        if (runtimePackage3.getInactivePreloaderRepair$app()) {
                            if (!runtimePackage3.getSharedInactivePreloaderRepair$app()) {
                                HistoricalSessionPolicy historicalSessionPolicy3 = HistoricalSessionPolicy.INSTANCE;
                                name = file.getName();
                                name.getClass();
                                if (!HistoricalSessionPolicy.allowsLegacyUnsharedPreloaderRepair(name)) {
                                    return null;
                                }
                            }
                            obj2 = obj;
                            SimUpgrade.requirePreloadUpgradeReady$default(JobStore.Companion, file, true, 4);
                            objCreateFailure2 = obj2;
                            if (objCreateFailure2 instanceof Result.Failure) {
                                return null;
                            }
                            pathM = ErrorCode$EnumUnboxingLocalUtility.m(file, "preloader.requested");
                            linkOption = LinkOption.NOFOLLOW_LINKS;
                            if (Files.notExists(pathM, linkOption)) {
                                return null;
                            }
                            return null;
                        }
                        obj2 = obj;
                        if (z21) {
                            str5 = "Failed requirement.";
                            str3 = "done";
                            if (!Arrays.equals(runtimePackage3.getProfile().raw, romProfile2.raw)) {
                                Util$$ExternalSyntheticLambda2.m(str5);
                                return null;
                            }
                            if (runtimePackage2 != null) {
                                str6 = str;
                                if (Intrinsics.areEqual(str6, runtimePackage2.rootKind)) {
                                    str4 = "write.started";
                                    z22 = z23;
                                    if (z22 == runtimePackage2.rootNeedsMemfd) {
                                        if (Intrinsics.areEqual(romSource4, runtimePackage2.archive)) {
                                            if (z19) {
                                                listListOf4 = UnsignedKt.listOf((Object[]) new String[]{"snapshot.pb", "bundle.json"});
                                                if (!listListOf4.isEmpty()) {
                                                    it9 = listListOf4.iterator();
                                                    while (it9.hasNext()) {
                                                        str12 = (String) it9.next();
                                                        it10 = it9;
                                                        if (Arrays.equals(runtimePackage3.asset(str12), runtimePackage2.asset(str12))) {
                                                            it9 = it10;
                                                        }
                                                    }
                                                }
                                            } else {
                                                listListOf4 = UnsignedKt.listOf((Object[]) new String[]{"snapshot.pb", "bundle.json"});
                                                if (!listListOf4.isEmpty()) {
                                                    it9 = listListOf4.iterator();
                                                    while (it9.hasNext()) {
                                                        str12 = (String) it9.next();
                                                        it10 = it9;
                                                        if (Arrays.equals(runtimePackage3.asset(str12), runtimePackage2.asset(str12))) {
                                                            it9 = it10;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        Util$$ExternalSyntheticLambda2.m(str5);
                                        return null;
                                    }
                                }
                                Util$$ExternalSyntheticLambda2.m(str5);
                                return null;
                            }
                            str6 = str;
                            str4 = "write.started";
                            str16 = str16;
                            z22 = z23;
                        } else {
                            str3 = "done";
                            str4 = "write.started";
                            str5 = "Failed requirement.";
                            str16 = str16;
                            z22 = z23;
                            str6 = str;
                            if (runtimePackage2 == null) {
                                Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
                                return null;
                            }
                            if (!Intrinsics.areEqual(romSource4, runtimePackage2.archive)) {
                                Util$$ExternalSyntheticLambda2.m(str5);
                                return null;
                            }
                        }
                        if (runtimePackage2 != null) {
                            if (function1 == null) {
                                return null;
                            }
                            if (!romProfile2.userspaceCow) {
                                jSONObjectOptJSONObject = jSONObject2.optJSONObject("helperRepair");
                                if (jSONObjectOptJSONObject != null) {
                                    strOptString = jSONObjectOptJSONObject.optString("mode");
                                } else {
                                    strOptString = null;
                                }
                                if (Intrinsics.areEqual(strOptString, "physical-write-access-v1")) {
                                }
                                Util$$ExternalSyntheticLambda2.m(str5);
                                return null;
                            }
                            if (Intrinsics.areEqual(str6, PayloadRegistry.kinds.get(str14))) {
                                if (runtimePackage2 != null) {
                                    romSource2 = romSource;
                                } else {
                                    romSource2 = romSource;
                                }
                                if (!Intrinsics.areEqual(romSource4, romSource2)) {
                                    Util$$ExternalSyntheticLambda2.m(str5);
                                    return null;
                                }
                                jSONObject3 = new JSONObject(new String((byte[]) function1.invoke(str13 + "/assets.json"), Charsets.UTF_8));
                                if (jSONObject3.length() == runtimePackage3.getFlags().length()) {
                                    Iterator<String> itKeys5 = jSONObject3.keys();
                                    itKeys5.getClass();
                                    it = ((ConstrainedOnceSequence) SequencesKt.asSequence(itKeys5)).iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            String str215 = (String) it.next();
                                            if (!z9) {
                                            }
                                            jSONObject3 = jSONObject3;
                                        } else {
                                            listListOf = UnsignedKt.listOf((Object[]) new String[]{"snapshot.pb", "bundle.json"});
                                            if (!listListOf.isEmpty()) {
                                                while (r0.hasNext()) {
                                                    bArrAsset = runtimePackage3.asset(str23);
                                                    if (Intrinsics.areEqual(str23, "bundle.json")) {
                                                        bArr = romProfile2.archiveManifest;
                                                    } else {
                                                        bArr = (byte[]) function1.invoke(str13 + "/" + str23);
                                                    }
                                                    if (!Arrays.equals(bArrAsset, bArr)) {
                                                        Util$$ExternalSyntheticLambda2.m(str5);
                                                        return null;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                Util$$ExternalSyntheticLambda2.m(str5);
                                return null;
                            }
                            Util$$ExternalSyntheticLambda2.m(str5);
                            return null;
                        }
                        if (function1 == null) {
                            return null;
                        }
                        if (!romProfile2.userspaceCow) {
                            jSONObjectOptJSONObject = jSONObject2.optJSONObject("helperRepair");
                            if (jSONObjectOptJSONObject != null) {
                                strOptString = jSONObjectOptJSONObject.optString("mode");
                            } else {
                                strOptString = null;
                            }
                            if (Intrinsics.areEqual(strOptString, "physical-write-access-v1")) {
                            }
                            Util$$ExternalSyntheticLambda2.m(str5);
                            return null;
                        }
                        if (Intrinsics.areEqual(str6, PayloadRegistry.kinds.get(str14))) {
                            if (runtimePackage2 != null) {
                                romSource2 = romSource;
                            } else {
                                romSource2 = romSource;
                            }
                            if (!Intrinsics.areEqual(romSource4, romSource2)) {
                                Util$$ExternalSyntheticLambda2.m(str5);
                                return null;
                            }
                            jSONObject3 = new JSONObject(new String((byte[]) function1.invoke(str13 + "/assets.json"), Charsets.UTF_8));
                            if (jSONObject3.length() == runtimePackage3.getFlags().length()) {
                                Iterator<String> itKeys6 = jSONObject3.keys();
                                itKeys6.getClass();
                                it = ((ConstrainedOnceSequence) SequencesKt.asSequence(itKeys6)).iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        String str216 = (String) it.next();
                                        if (!z9) {
                                        }
                                        jSONObject3 = jSONObject3;
                                    } else {
                                        listListOf = UnsignedKt.listOf((Object[]) new String[]{"snapshot.pb", "bundle.json"});
                                        if (!listListOf.isEmpty()) {
                                            while (r0.hasNext()) {
                                                bArrAsset = runtimePackage3.asset(str23);
                                                if (Intrinsics.areEqual(str23, "bundle.json")) {
                                                    bArr = romProfile2.archiveManifest;
                                                } else {
                                                    bArr = (byte[]) function1.invoke(str13 + "/" + str23);
                                                }
                                                if (!Arrays.equals(bArrAsset, bArr)) {
                                                    Util$$ExternalSyntheticLambda2.m(str5);
                                                    return null;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            Util$$ExternalSyntheticLambda2.m(str5);
                            return null;
                        }
                        Util$$ExternalSyntheticLambda2.m(str5);
                        return null;
                        str7 = runtimePackage3.targetPreloaderHash;
                        if (runtimePackage2 != null) {
                            str8 = runtimePackage2.targetPreloaderHash;
                        } else {
                            str8 = null;
                        }
                        if (!Intrinsics.areEqual(str7, str8)) {
                            SimUpgrade.requirePreloadUpgradeReady$default(JobStore.Companion, file, true, 4);
                            objCreateFailure = obj2;
                            if (objCreateFailure instanceof Result.Failure) {
                                return null;
                            }
                            listListOf2 = UnsignedKt.listOf((Object[]) new String[]{"preloader.requested", "preloader.done", "preloader.kept"});
                            if (!listListOf2.isEmpty()) {
                                it2 = listListOf2.iterator();
                                while (it2.hasNext()) {
                                    if (!Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file, (String) it2.next()), LinkOption.NOFOLLOW_LINKS)) {
                                        return null;
                                    }
                                }
                            }
                        }
                        String str217 = "session.json";
                        jSONObject4 = new JSONObject(FilesKt.readText(new File(file, "session.json"), Charsets.UTF_8));
                        if (Intrinsics.areEqual(jSONObject4.getString("id"), file.getName())) {
                            String str218 = "hash";
                            str9 = str16;
                            if (Intrinsics.areEqual(jSONObject4.getString("hash"), str9)) {
                                if (z21) {
                                    if (!ErrorCode$EnumUnboxingLocalUtility.m725m(file, str4)) {
                                        Regex regex15 = SessionLedger.HEX64;
                                        if (!SessionLedger.isOemEngineOwned$default(SessionLedger.scanDiskFacts(file))) {
                                            if (!SessionLedger.project(SessionLedger.scanDiskFacts(file), new LedgerQuery(null, null, 0, null, "", null, false, null, null, 4079)).hasEngineJournal) {
                                                file2 = new File(file, "engine-package.json");
                                                if (runtimePackage3.getProfile().getPublicOem()) {
                                                    enginePackage = null;
                                                } else {
                                                    enginePackage = null;
                                                }
                                                if (enginePackage != null) {
                                                    enginePackageMatchingNextEnginePackage = matchingNextEnginePackage(enginePackage, runtimePackage3);
                                                } else {
                                                    enginePackageMatchingNextEnginePackage = null;
                                                }
                                                if (enginePackage == null) {
                                                }
                                                zIsRegularFile = Files.isRegularFile(ErrorCode$EnumUnboxingLocalUtility.m(file, "package.ok"), LinkOption.NOFOLLOW_LINKS);
                                                if (enginePackageMatchingNextEnginePackage == null) {
                                                    iterableMinus = EmptySet.INSTANCE;
                                                } else if (enginePackageMatchingNextEnginePackage.isRawZip()) {
                                                    iterableMinus = EnginePackageKt.VIVO_RAW_ZIP_SIGNED_INPUTS;
                                                } else {
                                                    iterableMinus = SetsKt.minus(SupportBundle.engineInputs);
                                                }
                                                if (enginePackageMatchingNextEnginePackage != null) {
                                                    iterable = iterableMinus;
                                                    jSONObject5 = jSONObject4;
                                                    if (iterable instanceof Collection) {
                                                        it7 = iterable.iterator();
                                                        while (it7.hasNext()) {
                                                            it8 = it7;
                                                            if (Files.isRegularFile(ErrorCode$EnumUnboxingLocalUtility.m(file, (String) it7.next()), LinkOption.NOFOLLOW_LINKS)) {
                                                                z25 = true;
                                                                break;
                                                            }
                                                            it7 = it8;
                                                        }
                                                    } else {
                                                        it7 = iterable.iterator();
                                                        while (it7.hasNext()) {
                                                            it8 = it7;
                                                            if (Files.isRegularFile(ErrorCode$EnumUnboxingLocalUtility.m(file, (String) it7.next()), LinkOption.NOFOLLOW_LINKS)) {
                                                                z25 = true;
                                                                break;
                                                            }
                                                            it7 = it8;
                                                        }
                                                    }
                                                } else {
                                                    jSONObject5 = jSONObject4;
                                                }
                                                if (enginePackageMatchingNextEnginePackage == null) {
                                                    str10 = "hash";
                                                    str11 = "session.json";
                                                    runtimePackage = runtimePackage3;
                                                    linkedHashMap = EmptyMap.INSTANCE;
                                                } else {
                                                    str10 = "hash";
                                                    str11 = "session.json";
                                                    runtimePackage = runtimePackage3;
                                                    linkedHashMap = EmptyMap.INSTANCE;
                                                }
                                                if (runtimePackage2 != null) {
                                                    romSource3 = runtimePackage2.archive;
                                                } else {
                                                    romSource3 = null;
                                                }
                                                zAreEqual = Intrinsics.areEqual(romSource4, romSource3);
                                                it4 = UnsignedKt.listOf((Object[]) new String[]{"session.plan", "session.sha", "resolved-session.json", "session-receipt.failure", "wipe.authorized", "dryrun.boot", "probe.boot", "identity.wire", "identity.sig", "identity.admitted", "factory.identity", "art-inspect.json", "ota.prepare.requested", "ota.prepare.ok", "ota.before.json", "ota.after.json", "prepare.apk", "prepare.apk.sha", "license.wire", "license.sig", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok", "worker.requested", "worker.failure", "worker.first-failure", "vivo.postfix.failed", "vivo.cn_camera.failed", "vivo.zalo_audio.failed", "vivo.device_notice.failed", "engine.step", "status.json"}).iterator();
                                                while (it4.hasNext()) {
                                                    Files.deleteIfExists(new File(file, (String) it4.next()).toPath());
                                                }
                                                if (!zAreEqual) {
                                                    Files.deleteIfExists(new File(file, "package.ok").toPath());
                                                    Files.deleteIfExists(new File(file, "rom.uri").toPath());
                                                }
                                                if (enginePackage != null) {
                                                    setBuilder = new SetBuilder();
                                                    setBuilder.addAll(SupportBundle.engineInputs);
                                                    itKeys = enginePackage.files.keys();
                                                    itKeys.getClass();
                                                    while (itKeys.hasNext()) {
                                                        String next4 = itKeys.next();
                                                        next4.getClass();
                                                        setBuilder.add(enginePackage.stagedFileName$app(next4));
                                                    }
                                                    it6 = TuplesKt.build(setBuilder).iterator();
                                                    while (((Table) it6).hasNext()) {
                                                        Files.deleteIfExists(new File(file, (String) ((MapBuilder.KeysItr) it6).next()).toPath());
                                                    }
                                                    Files.deleteIfExists(file2.toPath());
                                                    Files.deleteIfExists(new File(file, "package.ok").toPath());
                                                    Files.deleteIfExists(new File(file, "rom.uri").toPath());
                                                }
                                                while (r0.hasNext()) {
                                                    String str219 = (String) entry.getKey();
                                                    byte[] bArr4 = (byte[]) entry.getValue();
                                                    SimUpgrade simUpgrade16 = JobStore.Companion;
                                                    File file13 = new File(file, str219);
                                                    bArr4.getClass();
                                                    SimUpgrade.atomic(file13, bArr4);
                                                }
                                                if (enginePackageMatchingNextEnginePackage != null) {
                                                    SimUpgrade simUpgrade17 = JobStore.Companion;
                                                    SimUpgrade.atomic(file2, Trace.encode(enginePackageMatchingNextEnginePackage.json));
                                                }
                                                if (runtimePackage.getProfile().getKeepLab()) {
                                                    SimUpgrade simUpgrade18 = JobStore.Companion;
                                                    SimUpgrade.atomic(new File(file, "executor.protocol"), "2");
                                                    File file14 = new File(file, "effective-contract.json");
                                                    String str34 = runtimePackage.getProfile().effectiveContract;
                                                    str34.getClass();
                                                    SimUpgrade.atomic(file14, str34);
                                                    File file15 = new File(file, "effective-contract.sha");
                                                    String str35 = runtimePackage.getProfile().effectiveContractHash;
                                                    str35.getClass();
                                                    SimUpgrade.atomic(file15, str35);
                                                    if (runtimePackage.getProfile().getPublicOem()) {
                                                        SimUpgrade.atomic(new File(file, "users.profile.json"), runtimePackage.getProfile().raw);
                                                    } else {
                                                        SimUpgrade.atomic(new File(file, "users.profile.json"), runtimePackage.getProfile().raw);
                                                    }
                                                    it5 = UnsignedKt.listOf((Object[]) new String[]{"keep-canary.requested", "keep-canary.json"}).iterator();
                                                    while (it5.hasNext()) {
                                                        file3 = new File(file, (String) it5.next());
                                                        if (Files.isRegularFile(file3.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                                                            length = file3.length();
                                                            if (1 > length) {
                                                            }
                                                        }
                                                    }
                                                }
                                                SimUpgrade simUpgrade19 = JobStore.Companion;
                                                File file16 = new File(file, str11);
                                                String string4 = new JSONObject(jSONObject5.toString()).put(str10, runtimePackage.getProfile().hash).toString();
                                                string4.getClass();
                                                SimUpgrade.atomic(file16, string4);
                                                SimUpgrade.atomic(new File(file, "profile.sha"), runtimePackage.getProfile().hash);
                                                if (zIsRegularFile) {
                                                    if (enginePackageMatchingNextEnginePackage != null) {
                                                        SimUpgrade.atomic(new File(file, "package.ok"), runtimePackage.getProfile().hash + "\n" + enginePackageMatchingNextEnginePackage.archive.hash + "\n" + enginePackageMatchingNextEnginePackage.approval);
                                                    } else if (!runtimePackage.getProfile().getPublicOem()) {
                                                        SimUpgrade.atomic(new File(file, "package.ok"), runtimePackage.getProfile().hash);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    Util$$ExternalSyntheticLambda2.m(str5);
                                    return null;
                                }
                                runtimePackage = runtimePackage3;
                                if (z19) {
                                    if (z5) {
                                        listListOf3 = SessionLedger.OEM_PRE_UPDATE_ABORT_STALE_MARKERS;
                                    } else if (z20) {
                                        listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "worker.first-failure", "vivo.postfix.failed", "vivo.cn_camera.failed", "vivo.zalo_audio.failed", "vivo.device_notice.failed", "engine.step", "status.json", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                                    } else {
                                        listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                                    }
                                    it3 = listListOf3.iterator();
                                    while (it3.hasNext()) {
                                        Files.deleteIfExists(new File(file, (String) it3.next()).toPath());
                                    }
                                    if (z5) {
                                        Regex regex16 = SessionLedger.HEX64;
                                        SessionLedger.clearUnlockedWorkerLease(file);
                                    }
                                } else {
                                    if (z5) {
                                        listListOf3 = SessionLedger.OEM_PRE_UPDATE_ABORT_STALE_MARKERS;
                                    } else if (z20) {
                                        listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "worker.first-failure", "vivo.postfix.failed", "vivo.cn_camera.failed", "vivo.zalo_audio.failed", "vivo.device_notice.failed", "engine.step", "status.json", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                                    } else {
                                        listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                                    }
                                    it3 = listListOf3.iterator();
                                    while (it3.hasNext()) {
                                        Files.deleteIfExists(new File(file, (String) it3.next()).toPath());
                                    }
                                    if (z5) {
                                        Regex regex17 = SessionLedger.HEX64;
                                        SessionLedger.clearUnlockedWorkerLease(file);
                                    }
                                }
                                SimUpgrade simUpgrade110 = JobStore.Companion;
                                RuntimePackage runtimePackage7 = runtimePackage;
                                SimUpgrade.atomic(new File(file, str2), runtimePackage7.envelope);
                                return runtimePackage7.getProfile();
                            }
                        }
                        Util$$ExternalSyntheticLambda2.m(str5);
                        return null;
                    }
                    z16 = z13;
                    z17 = false;
                    if (z5) {
                        z18 = z17;
                        z20 = z14;
                        z19 = z15;
                        z21 = false;
                    } else {
                        z18 = z17;
                        z20 = z14;
                        z19 = z15;
                        z21 = false;
                    }
                    if (z9) {
                    }
                    if (z21) {
                    }
                    if (runtimePackage2 != null) {
                        long j6 = runtimePackage2.revision;
                        if (z18) {
                        }
                        if (!z9) {
                            return null;
                        }
                    }
                    obj = Unit.INSTANCE;
                    if (z9) {
                        if (z24) {
                            return null;
                        }
                        return null;
                    }
                    if (runtimePackage3.getX10pmCompactRepair$app()) {
                        if (z24) {
                            return null;
                        }
                        return null;
                    }
                    if (runtimePackage3.getX10pmSourceRepair$app()) {
                        if (z24) {
                            return null;
                        }
                        return null;
                    }
                    if (!runtimePackage3.getX9GeometryRepair$app()) {
                        if (z24) {
                            return null;
                        }
                        return null;
                    }
                    jSONObject2 = jSONObject;
                    if (runtimePackage3.getX10GeometryRepair$app()) {
                        if (z24) {
                            return null;
                        }
                        return null;
                    }
                    if (runtimePackage3.getInactivePreloaderRepair$app()) {
                        if (!runtimePackage3.getSharedInactivePreloaderRepair$app()) {
                            HistoricalSessionPolicy historicalSessionPolicy4 = HistoricalSessionPolicy.INSTANCE;
                            name = file.getName();
                            name.getClass();
                            if (!HistoricalSessionPolicy.allowsLegacyUnsharedPreloaderRepair(name)) {
                                return null;
                            }
                        }
                        obj2 = obj;
                        SimUpgrade.requirePreloadUpgradeReady$default(JobStore.Companion, file, true, 4);
                        objCreateFailure2 = obj2;
                        if (objCreateFailure2 instanceof Result.Failure) {
                            return null;
                        }
                        pathM = ErrorCode$EnumUnboxingLocalUtility.m(file, "preloader.requested");
                        linkOption = LinkOption.NOFOLLOW_LINKS;
                        if (Files.notExists(pathM, linkOption)) {
                            return null;
                        }
                        return null;
                    }
                    obj2 = obj;
                    if (z21) {
                        str5 = "Failed requirement.";
                        str3 = "done";
                        if (!Arrays.equals(runtimePackage3.getProfile().raw, romProfile2.raw)) {
                            Util$$ExternalSyntheticLambda2.m(str5);
                            return null;
                        }
                        if (runtimePackage2 != null) {
                            str6 = str;
                            if (Intrinsics.areEqual(str6, runtimePackage2.rootKind)) {
                                str4 = "write.started";
                                z22 = z23;
                                if (z22 == runtimePackage2.rootNeedsMemfd) {
                                    if (Intrinsics.areEqual(romSource4, runtimePackage2.archive)) {
                                        if (z19) {
                                            listListOf4 = UnsignedKt.listOf((Object[]) new String[]{"snapshot.pb", "bundle.json"});
                                            if (!listListOf4.isEmpty()) {
                                                it9 = listListOf4.iterator();
                                                while (it9.hasNext()) {
                                                    str12 = (String) it9.next();
                                                    it10 = it9;
                                                    if (Arrays.equals(runtimePackage3.asset(str12), runtimePackage2.asset(str12))) {
                                                        it9 = it10;
                                                    }
                                                }
                                            }
                                        } else {
                                            listListOf4 = UnsignedKt.listOf((Object[]) new String[]{"snapshot.pb", "bundle.json"});
                                            if (!listListOf4.isEmpty()) {
                                                it9 = listListOf4.iterator();
                                                while (it9.hasNext()) {
                                                    str12 = (String) it9.next();
                                                    it10 = it9;
                                                    if (Arrays.equals(runtimePackage3.asset(str12), runtimePackage2.asset(str12))) {
                                                        it9 = it10;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    Util$$ExternalSyntheticLambda2.m(str5);
                                    return null;
                                }
                            }
                            Util$$ExternalSyntheticLambda2.m(str5);
                            return null;
                        }
                        str6 = str;
                        str4 = "write.started";
                        str16 = str16;
                        z22 = z23;
                    } else {
                        str3 = "done";
                        str4 = "write.started";
                        str5 = "Failed requirement.";
                        str16 = str16;
                        z22 = z23;
                        str6 = str;
                        if (runtimePackage2 == null) {
                            Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
                            return null;
                        }
                        if (!Intrinsics.areEqual(romSource4, runtimePackage2.archive)) {
                            Util$$ExternalSyntheticLambda2.m(str5);
                            return null;
                        }
                    }
                    if (runtimePackage2 != null) {
                        if (function1 == null) {
                            return null;
                        }
                        if (!romProfile2.userspaceCow) {
                            jSONObjectOptJSONObject = jSONObject2.optJSONObject("helperRepair");
                            if (jSONObjectOptJSONObject != null) {
                                strOptString = jSONObjectOptJSONObject.optString("mode");
                            } else {
                                strOptString = null;
                            }
                            if (Intrinsics.areEqual(strOptString, "physical-write-access-v1")) {
                            }
                            Util$$ExternalSyntheticLambda2.m(str5);
                            return null;
                        }
                        if (Intrinsics.areEqual(str6, PayloadRegistry.kinds.get(str14))) {
                            if (runtimePackage2 != null) {
                                romSource2 = romSource;
                            } else {
                                romSource2 = romSource;
                            }
                            if (!Intrinsics.areEqual(romSource4, romSource2)) {
                                Util$$ExternalSyntheticLambda2.m(str5);
                                return null;
                            }
                            jSONObject3 = new JSONObject(new String((byte[]) function1.invoke(str13 + "/assets.json"), Charsets.UTF_8));
                            if (jSONObject3.length() == runtimePackage3.getFlags().length()) {
                                Iterator<String> itKeys7 = jSONObject3.keys();
                                itKeys7.getClass();
                                it = ((ConstrainedOnceSequence) SequencesKt.asSequence(itKeys7)).iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        String str2110 = (String) it.next();
                                        if (!z9) {
                                        }
                                        jSONObject3 = jSONObject3;
                                    } else {
                                        listListOf = UnsignedKt.listOf((Object[]) new String[]{"snapshot.pb", "bundle.json"});
                                        if (!listListOf.isEmpty()) {
                                            while (r0.hasNext()) {
                                                bArrAsset = runtimePackage3.asset(str23);
                                                if (Intrinsics.areEqual(str23, "bundle.json")) {
                                                    bArr = romProfile2.archiveManifest;
                                                } else {
                                                    bArr = (byte[]) function1.invoke(str13 + "/" + str23);
                                                }
                                                if (!Arrays.equals(bArrAsset, bArr)) {
                                                    Util$$ExternalSyntheticLambda2.m(str5);
                                                    return null;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            Util$$ExternalSyntheticLambda2.m(str5);
                            return null;
                        }
                        Util$$ExternalSyntheticLambda2.m(str5);
                        return null;
                    }
                    if (function1 == null) {
                        return null;
                    }
                    if (!romProfile2.userspaceCow) {
                        jSONObjectOptJSONObject = jSONObject2.optJSONObject("helperRepair");
                        if (jSONObjectOptJSONObject != null) {
                            strOptString = jSONObjectOptJSONObject.optString("mode");
                        } else {
                            strOptString = null;
                        }
                        if (Intrinsics.areEqual(strOptString, "physical-write-access-v1")) {
                        }
                        Util$$ExternalSyntheticLambda2.m(str5);
                        return null;
                    }
                    if (Intrinsics.areEqual(str6, PayloadRegistry.kinds.get(str14))) {
                        if (runtimePackage2 != null) {
                            romSource2 = romSource;
                        } else {
                            romSource2 = romSource;
                        }
                        if (!Intrinsics.areEqual(romSource4, romSource2)) {
                            Util$$ExternalSyntheticLambda2.m(str5);
                            return null;
                        }
                        jSONObject3 = new JSONObject(new String((byte[]) function1.invoke(str13 + "/assets.json"), Charsets.UTF_8));
                        if (jSONObject3.length() == runtimePackage3.getFlags().length()) {
                            Iterator<String> itKeys8 = jSONObject3.keys();
                            itKeys8.getClass();
                            it = ((ConstrainedOnceSequence) SequencesKt.asSequence(itKeys8)).iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    String str2111 = (String) it.next();
                                    if (!z9) {
                                    }
                                    jSONObject3 = jSONObject3;
                                } else {
                                    listListOf = UnsignedKt.listOf((Object[]) new String[]{"snapshot.pb", "bundle.json"});
                                    if (!listListOf.isEmpty()) {
                                        while (r0.hasNext()) {
                                            bArrAsset = runtimePackage3.asset(str23);
                                            if (Intrinsics.areEqual(str23, "bundle.json")) {
                                                bArr = romProfile2.archiveManifest;
                                            } else {
                                                bArr = (byte[]) function1.invoke(str13 + "/" + str23);
                                            }
                                            if (!Arrays.equals(bArrAsset, bArr)) {
                                                Util$$ExternalSyntheticLambda2.m(str5);
                                                return null;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        Util$$ExternalSyntheticLambda2.m(str5);
                        return null;
                    }
                    Util$$ExternalSyntheticLambda2.m(str5);
                    return null;
                    str7 = runtimePackage3.targetPreloaderHash;
                    if (runtimePackage2 != null) {
                        str8 = runtimePackage2.targetPreloaderHash;
                    } else {
                        str8 = null;
                    }
                    if (!Intrinsics.areEqual(str7, str8)) {
                        SimUpgrade.requirePreloadUpgradeReady$default(JobStore.Companion, file, true, 4);
                        objCreateFailure = obj2;
                        if (objCreateFailure instanceof Result.Failure) {
                            return null;
                        }
                        listListOf2 = UnsignedKt.listOf((Object[]) new String[]{"preloader.requested", "preloader.done", "preloader.kept"});
                        if (!listListOf2.isEmpty()) {
                            it2 = listListOf2.iterator();
                            while (it2.hasNext()) {
                                if (!Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file, (String) it2.next()), LinkOption.NOFOLLOW_LINKS)) {
                                    return null;
                                }
                            }
                        }
                    }
                    String str2112 = "session.json";
                    jSONObject4 = new JSONObject(FilesKt.readText(new File(file, "session.json"), Charsets.UTF_8));
                    if (Intrinsics.areEqual(jSONObject4.getString("id"), file.getName())) {
                        String str2113 = "hash";
                        str9 = str16;
                        if (Intrinsics.areEqual(jSONObject4.getString("hash"), str9)) {
                            if (z21) {
                                if (!ErrorCode$EnumUnboxingLocalUtility.m725m(file, str4)) {
                                    Regex regex18 = SessionLedger.HEX64;
                                    if (!SessionLedger.isOemEngineOwned$default(SessionLedger.scanDiskFacts(file))) {
                                        if (!SessionLedger.project(SessionLedger.scanDiskFacts(file), new LedgerQuery(null, null, 0, null, "", null, false, null, null, 4079)).hasEngineJournal) {
                                            file2 = new File(file, "engine-package.json");
                                            if (runtimePackage3.getProfile().getPublicOem()) {
                                                enginePackage = null;
                                            } else {
                                                enginePackage = null;
                                            }
                                            if (enginePackage != null) {
                                                enginePackageMatchingNextEnginePackage = matchingNextEnginePackage(enginePackage, runtimePackage3);
                                            } else {
                                                enginePackageMatchingNextEnginePackage = null;
                                            }
                                            if (enginePackage == null) {
                                            }
                                            zIsRegularFile = Files.isRegularFile(ErrorCode$EnumUnboxingLocalUtility.m(file, "package.ok"), LinkOption.NOFOLLOW_LINKS);
                                            if (enginePackageMatchingNextEnginePackage == null) {
                                                iterableMinus = EmptySet.INSTANCE;
                                            } else if (enginePackageMatchingNextEnginePackage.isRawZip()) {
                                                iterableMinus = EnginePackageKt.VIVO_RAW_ZIP_SIGNED_INPUTS;
                                            } else {
                                                iterableMinus = SetsKt.minus(SupportBundle.engineInputs);
                                            }
                                            if (enginePackageMatchingNextEnginePackage != null) {
                                                iterable = iterableMinus;
                                                jSONObject5 = jSONObject4;
                                                if (iterable instanceof Collection) {
                                                    it7 = iterable.iterator();
                                                    while (it7.hasNext()) {
                                                        it8 = it7;
                                                        if (Files.isRegularFile(ErrorCode$EnumUnboxingLocalUtility.m(file, (String) it7.next()), LinkOption.NOFOLLOW_LINKS)) {
                                                            z25 = true;
                                                            break;
                                                        }
                                                        it7 = it8;
                                                    }
                                                } else {
                                                    it7 = iterable.iterator();
                                                    while (it7.hasNext()) {
                                                        it8 = it7;
                                                        if (Files.isRegularFile(ErrorCode$EnumUnboxingLocalUtility.m(file, (String) it7.next()), LinkOption.NOFOLLOW_LINKS)) {
                                                            z25 = true;
                                                            break;
                                                        }
                                                        it7 = it8;
                                                    }
                                                }
                                            } else {
                                                jSONObject5 = jSONObject4;
                                            }
                                            if (enginePackageMatchingNextEnginePackage == null) {
                                                str10 = "hash";
                                                str11 = "session.json";
                                                runtimePackage = runtimePackage3;
                                                linkedHashMap = EmptyMap.INSTANCE;
                                            } else {
                                                str10 = "hash";
                                                str11 = "session.json";
                                                runtimePackage = runtimePackage3;
                                                linkedHashMap = EmptyMap.INSTANCE;
                                            }
                                            if (runtimePackage2 != null) {
                                                romSource3 = runtimePackage2.archive;
                                            } else {
                                                romSource3 = null;
                                            }
                                            zAreEqual = Intrinsics.areEqual(romSource4, romSource3);
                                            it4 = UnsignedKt.listOf((Object[]) new String[]{"session.plan", "session.sha", "resolved-session.json", "session-receipt.failure", "wipe.authorized", "dryrun.boot", "probe.boot", "identity.wire", "identity.sig", "identity.admitted", "factory.identity", "art-inspect.json", "ota.prepare.requested", "ota.prepare.ok", "ota.before.json", "ota.after.json", "prepare.apk", "prepare.apk.sha", "license.wire", "license.sig", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok", "worker.requested", "worker.failure", "worker.first-failure", "vivo.postfix.failed", "vivo.cn_camera.failed", "vivo.zalo_audio.failed", "vivo.device_notice.failed", "engine.step", "status.json"}).iterator();
                                            while (it4.hasNext()) {
                                                Files.deleteIfExists(new File(file, (String) it4.next()).toPath());
                                            }
                                            if (!zAreEqual) {
                                                Files.deleteIfExists(new File(file, "package.ok").toPath());
                                                Files.deleteIfExists(new File(file, "rom.uri").toPath());
                                            }
                                            if (enginePackage != null) {
                                                setBuilder = new SetBuilder();
                                                setBuilder.addAll(SupportBundle.engineInputs);
                                                itKeys = enginePackage.files.keys();
                                                itKeys.getClass();
                                                while (itKeys.hasNext()) {
                                                    String next5 = itKeys.next();
                                                    next5.getClass();
                                                    setBuilder.add(enginePackage.stagedFileName$app(next5));
                                                }
                                                it6 = TuplesKt.build(setBuilder).iterator();
                                                while (((Table) it6).hasNext()) {
                                                    Files.deleteIfExists(new File(file, (String) ((MapBuilder.KeysItr) it6).next()).toPath());
                                                }
                                                Files.deleteIfExists(file2.toPath());
                                                Files.deleteIfExists(new File(file, "package.ok").toPath());
                                                Files.deleteIfExists(new File(file, "rom.uri").toPath());
                                            }
                                            while (r0.hasNext()) {
                                                String str2114 = (String) entry.getKey();
                                                byte[] bArr5 = (byte[]) entry.getValue();
                                                SimUpgrade simUpgrade111 = JobStore.Companion;
                                                File file17 = new File(file, str2114);
                                                bArr5.getClass();
                                                SimUpgrade.atomic(file17, bArr5);
                                            }
                                            if (enginePackageMatchingNextEnginePackage != null) {
                                                SimUpgrade simUpgrade112 = JobStore.Companion;
                                                SimUpgrade.atomic(file2, Trace.encode(enginePackageMatchingNextEnginePackage.json));
                                            }
                                            if (runtimePackage.getProfile().getKeepLab()) {
                                                SimUpgrade simUpgrade113 = JobStore.Companion;
                                                SimUpgrade.atomic(new File(file, "executor.protocol"), "2");
                                                File file18 = new File(file, "effective-contract.json");
                                                String str36 = runtimePackage.getProfile().effectiveContract;
                                                str36.getClass();
                                                SimUpgrade.atomic(file18, str36);
                                                File file19 = new File(file, "effective-contract.sha");
                                                String str37 = runtimePackage.getProfile().effectiveContractHash;
                                                str37.getClass();
                                                SimUpgrade.atomic(file19, str37);
                                                if (runtimePackage.getProfile().getPublicOem()) {
                                                    SimUpgrade.atomic(new File(file, "users.profile.json"), runtimePackage.getProfile().raw);
                                                } else {
                                                    SimUpgrade.atomic(new File(file, "users.profile.json"), runtimePackage.getProfile().raw);
                                                }
                                                it5 = UnsignedKt.listOf((Object[]) new String[]{"keep-canary.requested", "keep-canary.json"}).iterator();
                                                while (it5.hasNext()) {
                                                    file3 = new File(file, (String) it5.next());
                                                    if (Files.isRegularFile(file3.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                                                        length = file3.length();
                                                        if (1 > length) {
                                                        }
                                                    }
                                                }
                                            }
                                            SimUpgrade simUpgrade114 = JobStore.Companion;
                                            File file110 = new File(file, str11);
                                            String string5 = new JSONObject(jSONObject5.toString()).put(str10, runtimePackage.getProfile().hash).toString();
                                            string5.getClass();
                                            SimUpgrade.atomic(file110, string5);
                                            SimUpgrade.atomic(new File(file, "profile.sha"), runtimePackage.getProfile().hash);
                                            if (zIsRegularFile) {
                                                if (enginePackageMatchingNextEnginePackage != null) {
                                                    SimUpgrade.atomic(new File(file, "package.ok"), runtimePackage.getProfile().hash + "\n" + enginePackageMatchingNextEnginePackage.archive.hash + "\n" + enginePackageMatchingNextEnginePackage.approval);
                                                } else if (!runtimePackage.getProfile().getPublicOem()) {
                                                    SimUpgrade.atomic(new File(file, "package.ok"), runtimePackage.getProfile().hash);
                                                }
                                            }
                                        }
                                    }
                                }
                                Util$$ExternalSyntheticLambda2.m(str5);
                                return null;
                            }
                            runtimePackage = runtimePackage3;
                            if (z19) {
                                if (z5) {
                                    listListOf3 = SessionLedger.OEM_PRE_UPDATE_ABORT_STALE_MARKERS;
                                } else if (z20) {
                                    listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "worker.first-failure", "vivo.postfix.failed", "vivo.cn_camera.failed", "vivo.zalo_audio.failed", "vivo.device_notice.failed", "engine.step", "status.json", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                                } else {
                                    listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                                }
                                it3 = listListOf3.iterator();
                                while (it3.hasNext()) {
                                    Files.deleteIfExists(new File(file, (String) it3.next()).toPath());
                                }
                                if (z5) {
                                    Regex regex19 = SessionLedger.HEX64;
                                    SessionLedger.clearUnlockedWorkerLease(file);
                                }
                            } else {
                                if (z5) {
                                    listListOf3 = SessionLedger.OEM_PRE_UPDATE_ABORT_STALE_MARKERS;
                                } else if (z20) {
                                    listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "worker.first-failure", "vivo.postfix.failed", "vivo.cn_camera.failed", "vivo.zalo_audio.failed", "vivo.device_notice.failed", "engine.step", "status.json", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                                } else {
                                    listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                                }
                                it3 = listListOf3.iterator();
                                while (it3.hasNext()) {
                                    Files.deleteIfExists(new File(file, (String) it3.next()).toPath());
                                }
                                if (z5) {
                                    Regex regex110 = SessionLedger.HEX64;
                                    SessionLedger.clearUnlockedWorkerLease(file);
                                }
                            }
                            SimUpgrade simUpgrade115 = JobStore.Companion;
                            RuntimePackage runtimePackage8 = runtimePackage;
                            SimUpgrade.atomic(new File(file, str2), runtimePackage8.envelope);
                            return runtimePackage8.getProfile();
                        }
                    }
                    Util$$ExternalSyntheticLambda2.m(str5);
                    return null;
                }
                z11 = z10;
                str2 = "runtime-package.json";
                z12 = z8;
                z13 = false;
                if (runtimePackage2 == null) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                if (z13) {
                }
                if (runtimePackage2 == null) {
                    z16 = z13;
                    z17 = false;
                } else {
                    z16 = z13;
                    z17 = false;
                }
                if (z5) {
                    z18 = z17;
                    z20 = z14;
                    z19 = z15;
                    z21 = false;
                } else {
                    z18 = z17;
                    z20 = z14;
                    z19 = z15;
                    z21 = false;
                }
                if (z9) {
                }
                if (z21) {
                }
                if (runtimePackage2 != null) {
                    long j7 = runtimePackage2.revision;
                    if (z18) {
                    }
                    if (!z9) {
                        return null;
                    }
                }
                obj = Unit.INSTANCE;
                if (z9) {
                    if (z24) {
                        return null;
                    }
                    return null;
                }
                if (runtimePackage3.getX10pmCompactRepair$app()) {
                    if (z24) {
                        return null;
                    }
                    return null;
                }
                if (runtimePackage3.getX10pmSourceRepair$app()) {
                    if (z24) {
                        return null;
                    }
                    return null;
                }
                if (!runtimePackage3.getX9GeometryRepair$app()) {
                    if (z24) {
                        return null;
                    }
                    return null;
                }
                jSONObject2 = jSONObject;
                if (runtimePackage3.getX10GeometryRepair$app()) {
                    if (z24) {
                        return null;
                    }
                    return null;
                }
                if (runtimePackage3.getInactivePreloaderRepair$app()) {
                    if (!runtimePackage3.getSharedInactivePreloaderRepair$app()) {
                        HistoricalSessionPolicy historicalSessionPolicy5 = HistoricalSessionPolicy.INSTANCE;
                        name = file.getName();
                        name.getClass();
                        if (!HistoricalSessionPolicy.allowsLegacyUnsharedPreloaderRepair(name)) {
                            return null;
                        }
                    }
                    obj2 = obj;
                    SimUpgrade.requirePreloadUpgradeReady$default(JobStore.Companion, file, true, 4);
                    objCreateFailure2 = obj2;
                    if (objCreateFailure2 instanceof Result.Failure) {
                        return null;
                    }
                    pathM = ErrorCode$EnumUnboxingLocalUtility.m(file, "preloader.requested");
                    linkOption = LinkOption.NOFOLLOW_LINKS;
                    if (Files.notExists(pathM, linkOption)) {
                        return null;
                    }
                    return null;
                }
                obj2 = obj;
                if (z21) {
                    str5 = "Failed requirement.";
                    str3 = "done";
                    if (!Arrays.equals(runtimePackage3.getProfile().raw, romProfile2.raw)) {
                        Util$$ExternalSyntheticLambda2.m(str5);
                        return null;
                    }
                    if (runtimePackage2 != null) {
                        str6 = str;
                        if (Intrinsics.areEqual(str6, runtimePackage2.rootKind)) {
                            str4 = "write.started";
                            z22 = z23;
                            if (z22 == runtimePackage2.rootNeedsMemfd) {
                                if (Intrinsics.areEqual(romSource4, runtimePackage2.archive)) {
                                    if (z19) {
                                        listListOf4 = UnsignedKt.listOf((Object[]) new String[]{"snapshot.pb", "bundle.json"});
                                        if (!listListOf4.isEmpty()) {
                                            it9 = listListOf4.iterator();
                                            while (it9.hasNext()) {
                                                str12 = (String) it9.next();
                                                it10 = it9;
                                                if (Arrays.equals(runtimePackage3.asset(str12), runtimePackage2.asset(str12))) {
                                                    it9 = it10;
                                                }
                                            }
                                        }
                                    } else {
                                        listListOf4 = UnsignedKt.listOf((Object[]) new String[]{"snapshot.pb", "bundle.json"});
                                        if (!listListOf4.isEmpty()) {
                                            it9 = listListOf4.iterator();
                                            while (it9.hasNext()) {
                                                str12 = (String) it9.next();
                                                it10 = it9;
                                                if (Arrays.equals(runtimePackage3.asset(str12), runtimePackage2.asset(str12))) {
                                                    it9 = it10;
                                                }
                                            }
                                        }
                                    }
                                }
                                Util$$ExternalSyntheticLambda2.m(str5);
                                return null;
                            }
                        }
                        Util$$ExternalSyntheticLambda2.m(str5);
                        return null;
                    }
                    str6 = str;
                    str4 = "write.started";
                    str16 = str16;
                    z22 = z23;
                } else {
                    str3 = "done";
                    str4 = "write.started";
                    str5 = "Failed requirement.";
                    str16 = str16;
                    z22 = z23;
                    str6 = str;
                    if (runtimePackage2 == null) {
                        Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
                        return null;
                    }
                    if (!Intrinsics.areEqual(romSource4, runtimePackage2.archive)) {
                        Util$$ExternalSyntheticLambda2.m(str5);
                        return null;
                    }
                }
                if (runtimePackage2 != null) {
                    if (function1 == null) {
                        return null;
                    }
                    if (!romProfile2.userspaceCow) {
                        jSONObjectOptJSONObject = jSONObject2.optJSONObject("helperRepair");
                        if (jSONObjectOptJSONObject != null) {
                            strOptString = jSONObjectOptJSONObject.optString("mode");
                        } else {
                            strOptString = null;
                        }
                        if (Intrinsics.areEqual(strOptString, "physical-write-access-v1")) {
                        }
                        Util$$ExternalSyntheticLambda2.m(str5);
                        return null;
                    }
                    if (Intrinsics.areEqual(str6, PayloadRegistry.kinds.get(str14))) {
                        if (runtimePackage2 != null) {
                            romSource2 = romSource;
                        } else {
                            romSource2 = romSource;
                        }
                        if (!Intrinsics.areEqual(romSource4, romSource2)) {
                            Util$$ExternalSyntheticLambda2.m(str5);
                            return null;
                        }
                        jSONObject3 = new JSONObject(new String((byte[]) function1.invoke(str13 + "/assets.json"), Charsets.UTF_8));
                        if (jSONObject3.length() == runtimePackage3.getFlags().length()) {
                            Iterator<String> itKeys9 = jSONObject3.keys();
                            itKeys9.getClass();
                            it = ((ConstrainedOnceSequence) SequencesKt.asSequence(itKeys9)).iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    String str2115 = (String) it.next();
                                    if (!z9) {
                                    }
                                    jSONObject3 = jSONObject3;
                                } else {
                                    listListOf = UnsignedKt.listOf((Object[]) new String[]{"snapshot.pb", "bundle.json"});
                                    if (!listListOf.isEmpty()) {
                                        while (r0.hasNext()) {
                                            bArrAsset = runtimePackage3.asset(str23);
                                            if (Intrinsics.areEqual(str23, "bundle.json")) {
                                                bArr = romProfile2.archiveManifest;
                                            } else {
                                                bArr = (byte[]) function1.invoke(str13 + "/" + str23);
                                            }
                                            if (!Arrays.equals(bArrAsset, bArr)) {
                                                Util$$ExternalSyntheticLambda2.m(str5);
                                                return null;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        Util$$ExternalSyntheticLambda2.m(str5);
                        return null;
                    }
                    Util$$ExternalSyntheticLambda2.m(str5);
                    return null;
                }
                if (function1 == null) {
                    return null;
                }
                if (!romProfile2.userspaceCow) {
                    jSONObjectOptJSONObject = jSONObject2.optJSONObject("helperRepair");
                    if (jSONObjectOptJSONObject != null) {
                        strOptString = jSONObjectOptJSONObject.optString("mode");
                    } else {
                        strOptString = null;
                    }
                    if (Intrinsics.areEqual(strOptString, "physical-write-access-v1")) {
                    }
                    Util$$ExternalSyntheticLambda2.m(str5);
                    return null;
                }
                if (Intrinsics.areEqual(str6, PayloadRegistry.kinds.get(str14))) {
                    if (runtimePackage2 != null) {
                        romSource2 = romSource;
                    } else {
                        romSource2 = romSource;
                    }
                    if (!Intrinsics.areEqual(romSource4, romSource2)) {
                        Util$$ExternalSyntheticLambda2.m(str5);
                        return null;
                    }
                    jSONObject3 = new JSONObject(new String((byte[]) function1.invoke(str13 + "/assets.json"), Charsets.UTF_8));
                    if (jSONObject3.length() == runtimePackage3.getFlags().length()) {
                        Iterator<String> itKeys10 = jSONObject3.keys();
                        itKeys10.getClass();
                        it = ((ConstrainedOnceSequence) SequencesKt.asSequence(itKeys10)).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                String str2116 = (String) it.next();
                                if (!z9) {
                                }
                                jSONObject3 = jSONObject3;
                            } else {
                                listListOf = UnsignedKt.listOf((Object[]) new String[]{"snapshot.pb", "bundle.json"});
                                if (!listListOf.isEmpty()) {
                                    while (r0.hasNext()) {
                                        bArrAsset = runtimePackage3.asset(str23);
                                        if (Intrinsics.areEqual(str23, "bundle.json")) {
                                            bArr = romProfile2.archiveManifest;
                                        } else {
                                            bArr = (byte[]) function1.invoke(str13 + "/" + str23);
                                        }
                                        if (!Arrays.equals(bArrAsset, bArr)) {
                                            Util$$ExternalSyntheticLambda2.m(str5);
                                            return null;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    Util$$ExternalSyntheticLambda2.m(str5);
                    return null;
                }
                Util$$ExternalSyntheticLambda2.m(str5);
                return null;
                str7 = runtimePackage3.targetPreloaderHash;
                if (runtimePackage2 != null) {
                    str8 = runtimePackage2.targetPreloaderHash;
                } else {
                    str8 = null;
                }
                if (!Intrinsics.areEqual(str7, str8)) {
                    SimUpgrade.requirePreloadUpgradeReady$default(JobStore.Companion, file, true, 4);
                    objCreateFailure = obj2;
                    if (objCreateFailure instanceof Result.Failure) {
                        return null;
                    }
                    listListOf2 = UnsignedKt.listOf((Object[]) new String[]{"preloader.requested", "preloader.done", "preloader.kept"});
                    if (!listListOf2.isEmpty()) {
                        it2 = listListOf2.iterator();
                        while (it2.hasNext()) {
                            if (!Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file, (String) it2.next()), LinkOption.NOFOLLOW_LINKS)) {
                                return null;
                            }
                        }
                    }
                }
                String str2117 = "session.json";
                jSONObject4 = new JSONObject(FilesKt.readText(new File(file, "session.json"), Charsets.UTF_8));
                if (Intrinsics.areEqual(jSONObject4.getString("id"), file.getName())) {
                    String str2118 = "hash";
                    str9 = str16;
                    if (Intrinsics.areEqual(jSONObject4.getString("hash"), str9)) {
                        if (z21) {
                            if (!ErrorCode$EnumUnboxingLocalUtility.m725m(file, str4)) {
                                Regex regex111 = SessionLedger.HEX64;
                                if (!SessionLedger.isOemEngineOwned$default(SessionLedger.scanDiskFacts(file))) {
                                    if (!SessionLedger.project(SessionLedger.scanDiskFacts(file), new LedgerQuery(null, null, 0, null, "", null, false, null, null, 4079)).hasEngineJournal) {
                                        file2 = new File(file, "engine-package.json");
                                        if (runtimePackage3.getProfile().getPublicOem()) {
                                            enginePackage = null;
                                        } else {
                                            enginePackage = null;
                                        }
                                        if (enginePackage != null) {
                                            enginePackageMatchingNextEnginePackage = matchingNextEnginePackage(enginePackage, runtimePackage3);
                                        } else {
                                            enginePackageMatchingNextEnginePackage = null;
                                        }
                                        if (enginePackage == null) {
                                        }
                                        zIsRegularFile = Files.isRegularFile(ErrorCode$EnumUnboxingLocalUtility.m(file, "package.ok"), LinkOption.NOFOLLOW_LINKS);
                                        if (enginePackageMatchingNextEnginePackage == null) {
                                            iterableMinus = EmptySet.INSTANCE;
                                        } else if (enginePackageMatchingNextEnginePackage.isRawZip()) {
                                            iterableMinus = EnginePackageKt.VIVO_RAW_ZIP_SIGNED_INPUTS;
                                        } else {
                                            iterableMinus = SetsKt.minus(SupportBundle.engineInputs);
                                        }
                                        if (enginePackageMatchingNextEnginePackage != null) {
                                            iterable = iterableMinus;
                                            jSONObject5 = jSONObject4;
                                            if (iterable instanceof Collection) {
                                                it7 = iterable.iterator();
                                                while (it7.hasNext()) {
                                                    it8 = it7;
                                                    if (Files.isRegularFile(ErrorCode$EnumUnboxingLocalUtility.m(file, (String) it7.next()), LinkOption.NOFOLLOW_LINKS)) {
                                                        z25 = true;
                                                        break;
                                                    }
                                                    it7 = it8;
                                                }
                                            } else {
                                                it7 = iterable.iterator();
                                                while (it7.hasNext()) {
                                                    it8 = it7;
                                                    if (Files.isRegularFile(ErrorCode$EnumUnboxingLocalUtility.m(file, (String) it7.next()), LinkOption.NOFOLLOW_LINKS)) {
                                                        z25 = true;
                                                        break;
                                                    }
                                                    it7 = it8;
                                                }
                                            }
                                        } else {
                                            jSONObject5 = jSONObject4;
                                        }
                                        if (enginePackageMatchingNextEnginePackage == null) {
                                            str10 = "hash";
                                            str11 = "session.json";
                                            runtimePackage = runtimePackage3;
                                            linkedHashMap = EmptyMap.INSTANCE;
                                        } else {
                                            str10 = "hash";
                                            str11 = "session.json";
                                            runtimePackage = runtimePackage3;
                                            linkedHashMap = EmptyMap.INSTANCE;
                                        }
                                        if (runtimePackage2 != null) {
                                            romSource3 = runtimePackage2.archive;
                                        } else {
                                            romSource3 = null;
                                        }
                                        zAreEqual = Intrinsics.areEqual(romSource4, romSource3);
                                        it4 = UnsignedKt.listOf((Object[]) new String[]{"session.plan", "session.sha", "resolved-session.json", "session-receipt.failure", "wipe.authorized", "dryrun.boot", "probe.boot", "identity.wire", "identity.sig", "identity.admitted", "factory.identity", "art-inspect.json", "ota.prepare.requested", "ota.prepare.ok", "ota.before.json", "ota.after.json", "prepare.apk", "prepare.apk.sha", "license.wire", "license.sig", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok", "worker.requested", "worker.failure", "worker.first-failure", "vivo.postfix.failed", "vivo.cn_camera.failed", "vivo.zalo_audio.failed", "vivo.device_notice.failed", "engine.step", "status.json"}).iterator();
                                        while (it4.hasNext()) {
                                            Files.deleteIfExists(new File(file, (String) it4.next()).toPath());
                                        }
                                        if (!zAreEqual) {
                                            Files.deleteIfExists(new File(file, "package.ok").toPath());
                                            Files.deleteIfExists(new File(file, "rom.uri").toPath());
                                        }
                                        if (enginePackage != null) {
                                            setBuilder = new SetBuilder();
                                            setBuilder.addAll(SupportBundle.engineInputs);
                                            itKeys = enginePackage.files.keys();
                                            itKeys.getClass();
                                            while (itKeys.hasNext()) {
                                                String next6 = itKeys.next();
                                                next6.getClass();
                                                setBuilder.add(enginePackage.stagedFileName$app(next6));
                                            }
                                            it6 = TuplesKt.build(setBuilder).iterator();
                                            while (((Table) it6).hasNext()) {
                                                Files.deleteIfExists(new File(file, (String) ((MapBuilder.KeysItr) it6).next()).toPath());
                                            }
                                            Files.deleteIfExists(file2.toPath());
                                            Files.deleteIfExists(new File(file, "package.ok").toPath());
                                            Files.deleteIfExists(new File(file, "rom.uri").toPath());
                                        }
                                        while (r0.hasNext()) {
                                            String str2119 = (String) entry.getKey();
                                            byte[] bArr6 = (byte[]) entry.getValue();
                                            SimUpgrade simUpgrade116 = JobStore.Companion;
                                            File file111 = new File(file, str2119);
                                            bArr6.getClass();
                                            SimUpgrade.atomic(file111, bArr6);
                                        }
                                        if (enginePackageMatchingNextEnginePackage != null) {
                                            SimUpgrade simUpgrade117 = JobStore.Companion;
                                            SimUpgrade.atomic(file2, Trace.encode(enginePackageMatchingNextEnginePackage.json));
                                        }
                                        if (runtimePackage.getProfile().getKeepLab()) {
                                            SimUpgrade simUpgrade118 = JobStore.Companion;
                                            SimUpgrade.atomic(new File(file, "executor.protocol"), "2");
                                            File file112 = new File(file, "effective-contract.json");
                                            String str38 = runtimePackage.getProfile().effectiveContract;
                                            str38.getClass();
                                            SimUpgrade.atomic(file112, str38);
                                            File file113 = new File(file, "effective-contract.sha");
                                            String str39 = runtimePackage.getProfile().effectiveContractHash;
                                            str39.getClass();
                                            SimUpgrade.atomic(file113, str39);
                                            if (runtimePackage.getProfile().getPublicOem()) {
                                                SimUpgrade.atomic(new File(file, "users.profile.json"), runtimePackage.getProfile().raw);
                                            } else {
                                                SimUpgrade.atomic(new File(file, "users.profile.json"), runtimePackage.getProfile().raw);
                                            }
                                            it5 = UnsignedKt.listOf((Object[]) new String[]{"keep-canary.requested", "keep-canary.json"}).iterator();
                                            while (it5.hasNext()) {
                                                file3 = new File(file, (String) it5.next());
                                                if (Files.isRegularFile(file3.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                                                    length = file3.length();
                                                    if (1 > length) {
                                                    }
                                                }
                                            }
                                        }
                                        SimUpgrade simUpgrade119 = JobStore.Companion;
                                        File file114 = new File(file, str11);
                                        String string6 = new JSONObject(jSONObject5.toString()).put(str10, runtimePackage.getProfile().hash).toString();
                                        string6.getClass();
                                        SimUpgrade.atomic(file114, string6);
                                        SimUpgrade.atomic(new File(file, "profile.sha"), runtimePackage.getProfile().hash);
                                        if (zIsRegularFile) {
                                            if (enginePackageMatchingNextEnginePackage != null) {
                                                SimUpgrade.atomic(new File(file, "package.ok"), runtimePackage.getProfile().hash + "\n" + enginePackageMatchingNextEnginePackage.archive.hash + "\n" + enginePackageMatchingNextEnginePackage.approval);
                                            } else if (!runtimePackage.getProfile().getPublicOem()) {
                                                SimUpgrade.atomic(new File(file, "package.ok"), runtimePackage.getProfile().hash);
                                            }
                                        }
                                    }
                                }
                            }
                            Util$$ExternalSyntheticLambda2.m(str5);
                            return null;
                        }
                        runtimePackage = runtimePackage3;
                        if (z19) {
                            if (z5) {
                                listListOf3 = SessionLedger.OEM_PRE_UPDATE_ABORT_STALE_MARKERS;
                            } else if (z20) {
                                listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "worker.first-failure", "vivo.postfix.failed", "vivo.cn_camera.failed", "vivo.zalo_audio.failed", "vivo.device_notice.failed", "engine.step", "status.json", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                            } else {
                                listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                            }
                            it3 = listListOf3.iterator();
                            while (it3.hasNext()) {
                                Files.deleteIfExists(new File(file, (String) it3.next()).toPath());
                            }
                            if (z5) {
                                Regex regex112 = SessionLedger.HEX64;
                                SessionLedger.clearUnlockedWorkerLease(file);
                            }
                        } else {
                            if (z5) {
                                listListOf3 = SessionLedger.OEM_PRE_UPDATE_ABORT_STALE_MARKERS;
                            } else if (z20) {
                                listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "worker.first-failure", "vivo.postfix.failed", "vivo.cn_camera.failed", "vivo.zalo_audio.failed", "vivo.device_notice.failed", "engine.step", "status.json", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                            } else {
                                listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                            }
                            it3 = listListOf3.iterator();
                            while (it3.hasNext()) {
                                Files.deleteIfExists(new File(file, (String) it3.next()).toPath());
                            }
                            if (z5) {
                                Regex regex113 = SessionLedger.HEX64;
                                SessionLedger.clearUnlockedWorkerLease(file);
                            }
                        }
                        SimUpgrade simUpgrade1110 = JobStore.Companion;
                        RuntimePackage runtimePackage9 = runtimePackage;
                        SimUpgrade.atomic(new File(file, str2), runtimePackage9.envelope);
                        return runtimePackage9.getProfile();
                    }
                }
                Util$$ExternalSyntheticLambda2.m(str5);
                return null;
            }
            z9 = z7;
            if (runtimePackage2 != null) {
                str2 = "runtime-package.json";
                z12 = z8;
                long j8 = runtimePackage2.revision;
                z11 = z10;
                if (!Intrinsics.areEqual(runtimePackage2.channel, "ue")) {
                }
                if (runtimePackage2 == null) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                if (z13) {
                }
                if (runtimePackage2 == null) {
                    z16 = z13;
                    z17 = false;
                } else {
                    z16 = z13;
                    z17 = false;
                }
                if (z5) {
                    z18 = z17;
                    z20 = z14;
                    z19 = z15;
                    z21 = false;
                } else {
                    z18 = z17;
                    z20 = z14;
                    z19 = z15;
                    z21 = false;
                }
                if (z9) {
                }
                if (z21) {
                }
                if (runtimePackage2 != null) {
                    long j9 = runtimePackage2.revision;
                    if (z18) {
                    }
                    if (!z9) {
                        return null;
                    }
                }
                obj = Unit.INSTANCE;
                if (z9) {
                    if (z24) {
                        return null;
                    }
                    return null;
                }
                if (runtimePackage3.getX10pmCompactRepair$app()) {
                    if (z24) {
                        return null;
                    }
                    return null;
                }
                if (runtimePackage3.getX10pmSourceRepair$app()) {
                    if (z24) {
                        return null;
                    }
                    return null;
                }
                if (!runtimePackage3.getX9GeometryRepair$app()) {
                    if (z24) {
                        return null;
                    }
                    return null;
                }
                jSONObject2 = jSONObject;
                if (runtimePackage3.getX10GeometryRepair$app()) {
                    if (z24) {
                        return null;
                    }
                    return null;
                }
                if (runtimePackage3.getInactivePreloaderRepair$app()) {
                    if (!runtimePackage3.getSharedInactivePreloaderRepair$app()) {
                        HistoricalSessionPolicy historicalSessionPolicy6 = HistoricalSessionPolicy.INSTANCE;
                        name = file.getName();
                        name.getClass();
                        if (!HistoricalSessionPolicy.allowsLegacyUnsharedPreloaderRepair(name)) {
                            return null;
                        }
                    }
                    obj2 = obj;
                    SimUpgrade.requirePreloadUpgradeReady$default(JobStore.Companion, file, true, 4);
                    objCreateFailure2 = obj2;
                    if (objCreateFailure2 instanceof Result.Failure) {
                        return null;
                    }
                    pathM = ErrorCode$EnumUnboxingLocalUtility.m(file, "preloader.requested");
                    linkOption = LinkOption.NOFOLLOW_LINKS;
                    if (Files.notExists(pathM, linkOption)) {
                        return null;
                    }
                    return null;
                }
                obj2 = obj;
                if (z21) {
                    str5 = "Failed requirement.";
                    str3 = "done";
                    if (!Arrays.equals(runtimePackage3.getProfile().raw, romProfile2.raw)) {
                        Util$$ExternalSyntheticLambda2.m(str5);
                        return null;
                    }
                    if (runtimePackage2 != null) {
                        str6 = str;
                        if (Intrinsics.areEqual(str6, runtimePackage2.rootKind)) {
                            str4 = "write.started";
                            z22 = z23;
                            if (z22 == runtimePackage2.rootNeedsMemfd) {
                                if (Intrinsics.areEqual(romSource4, runtimePackage2.archive)) {
                                    if (z19) {
                                        listListOf4 = UnsignedKt.listOf((Object[]) new String[]{"snapshot.pb", "bundle.json"});
                                        if (!listListOf4.isEmpty()) {
                                            it9 = listListOf4.iterator();
                                            while (it9.hasNext()) {
                                                str12 = (String) it9.next();
                                                it10 = it9;
                                                if (Arrays.equals(runtimePackage3.asset(str12), runtimePackage2.asset(str12))) {
                                                    it9 = it10;
                                                }
                                            }
                                        }
                                    } else {
                                        listListOf4 = UnsignedKt.listOf((Object[]) new String[]{"snapshot.pb", "bundle.json"});
                                        if (!listListOf4.isEmpty()) {
                                            it9 = listListOf4.iterator();
                                            while (it9.hasNext()) {
                                                str12 = (String) it9.next();
                                                it10 = it9;
                                                if (Arrays.equals(runtimePackage3.asset(str12), runtimePackage2.asset(str12))) {
                                                    it9 = it10;
                                                }
                                            }
                                        }
                                    }
                                }
                                Util$$ExternalSyntheticLambda2.m(str5);
                                return null;
                            }
                        }
                        Util$$ExternalSyntheticLambda2.m(str5);
                        return null;
                    }
                    str6 = str;
                    str4 = "write.started";
                    str16 = str16;
                    z22 = z23;
                } else {
                    str3 = "done";
                    str4 = "write.started";
                    str5 = "Failed requirement.";
                    str16 = str16;
                    z22 = z23;
                    str6 = str;
                    if (runtimePackage2 == null) {
                        Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
                        return null;
                    }
                    if (!Intrinsics.areEqual(romSource4, runtimePackage2.archive)) {
                        Util$$ExternalSyntheticLambda2.m(str5);
                        return null;
                    }
                }
                if (runtimePackage2 != null) {
                    if (function1 == null) {
                        return null;
                    }
                    if (!romProfile2.userspaceCow) {
                        jSONObjectOptJSONObject = jSONObject2.optJSONObject("helperRepair");
                        if (jSONObjectOptJSONObject != null) {
                            strOptString = jSONObjectOptJSONObject.optString("mode");
                        } else {
                            strOptString = null;
                        }
                        if (Intrinsics.areEqual(strOptString, "physical-write-access-v1")) {
                        }
                        Util$$ExternalSyntheticLambda2.m(str5);
                        return null;
                    }
                    if (Intrinsics.areEqual(str6, PayloadRegistry.kinds.get(str14))) {
                        if (runtimePackage2 != null) {
                            romSource2 = romSource;
                        } else {
                            romSource2 = romSource;
                        }
                        if (!Intrinsics.areEqual(romSource4, romSource2)) {
                            Util$$ExternalSyntheticLambda2.m(str5);
                            return null;
                        }
                        jSONObject3 = new JSONObject(new String((byte[]) function1.invoke(str13 + "/assets.json"), Charsets.UTF_8));
                        if (jSONObject3.length() == runtimePackage3.getFlags().length()) {
                            Iterator<String> itKeys11 = jSONObject3.keys();
                            itKeys11.getClass();
                            it = ((ConstrainedOnceSequence) SequencesKt.asSequence(itKeys11)).iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    String str21110 = (String) it.next();
                                    if (!z9) {
                                    }
                                    jSONObject3 = jSONObject3;
                                } else {
                                    listListOf = UnsignedKt.listOf((Object[]) new String[]{"snapshot.pb", "bundle.json"});
                                    if (!listListOf.isEmpty()) {
                                        while (r0.hasNext()) {
                                            bArrAsset = runtimePackage3.asset(str23);
                                            if (Intrinsics.areEqual(str23, "bundle.json")) {
                                                bArr = romProfile2.archiveManifest;
                                            } else {
                                                bArr = (byte[]) function1.invoke(str13 + "/" + str23);
                                            }
                                            if (!Arrays.equals(bArrAsset, bArr)) {
                                                Util$$ExternalSyntheticLambda2.m(str5);
                                                return null;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        Util$$ExternalSyntheticLambda2.m(str5);
                        return null;
                    }
                    Util$$ExternalSyntheticLambda2.m(str5);
                    return null;
                }
                if (function1 == null) {
                    return null;
                }
                if (!romProfile2.userspaceCow) {
                    jSONObjectOptJSONObject = jSONObject2.optJSONObject("helperRepair");
                    if (jSONObjectOptJSONObject != null) {
                        strOptString = jSONObjectOptJSONObject.optString("mode");
                    } else {
                        strOptString = null;
                    }
                    if (Intrinsics.areEqual(strOptString, "physical-write-access-v1")) {
                    }
                    Util$$ExternalSyntheticLambda2.m(str5);
                    return null;
                }
                if (Intrinsics.areEqual(str6, PayloadRegistry.kinds.get(str14))) {
                    if (runtimePackage2 != null) {
                        romSource2 = romSource;
                    } else {
                        romSource2 = romSource;
                    }
                    if (!Intrinsics.areEqual(romSource4, romSource2)) {
                        Util$$ExternalSyntheticLambda2.m(str5);
                        return null;
                    }
                    jSONObject3 = new JSONObject(new String((byte[]) function1.invoke(str13 + "/assets.json"), Charsets.UTF_8));
                    if (jSONObject3.length() == runtimePackage3.getFlags().length()) {
                        Iterator<String> itKeys12 = jSONObject3.keys();
                        itKeys12.getClass();
                        it = ((ConstrainedOnceSequence) SequencesKt.asSequence(itKeys12)).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                String str21111 = (String) it.next();
                                if (!z9) {
                                }
                                jSONObject3 = jSONObject3;
                            } else {
                                listListOf = UnsignedKt.listOf((Object[]) new String[]{"snapshot.pb", "bundle.json"});
                                if (!listListOf.isEmpty()) {
                                    while (r0.hasNext()) {
                                        bArrAsset = runtimePackage3.asset(str23);
                                        if (Intrinsics.areEqual(str23, "bundle.json")) {
                                            bArr = romProfile2.archiveManifest;
                                        } else {
                                            bArr = (byte[]) function1.invoke(str13 + "/" + str23);
                                        }
                                        if (!Arrays.equals(bArrAsset, bArr)) {
                                            Util$$ExternalSyntheticLambda2.m(str5);
                                            return null;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    Util$$ExternalSyntheticLambda2.m(str5);
                    return null;
                }
                Util$$ExternalSyntheticLambda2.m(str5);
                return null;
                str7 = runtimePackage3.targetPreloaderHash;
                if (runtimePackage2 != null) {
                    str8 = runtimePackage2.targetPreloaderHash;
                } else {
                    str8 = null;
                }
                if (!Intrinsics.areEqual(str7, str8)) {
                    SimUpgrade.requirePreloadUpgradeReady$default(JobStore.Companion, file, true, 4);
                    objCreateFailure = obj2;
                    if (objCreateFailure instanceof Result.Failure) {
                        return null;
                    }
                    listListOf2 = UnsignedKt.listOf((Object[]) new String[]{"preloader.requested", "preloader.done", "preloader.kept"});
                    if (!listListOf2.isEmpty()) {
                        it2 = listListOf2.iterator();
                        while (it2.hasNext()) {
                            if (!Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file, (String) it2.next()), LinkOption.NOFOLLOW_LINKS)) {
                                return null;
                            }
                        }
                    }
                }
                String str21112 = "session.json";
                jSONObject4 = new JSONObject(FilesKt.readText(new File(file, "session.json"), Charsets.UTF_8));
                if (Intrinsics.areEqual(jSONObject4.getString("id"), file.getName())) {
                    String str21113 = "hash";
                    str9 = str16;
                    if (Intrinsics.areEqual(jSONObject4.getString("hash"), str9)) {
                        if (z21) {
                            if (!ErrorCode$EnumUnboxingLocalUtility.m725m(file, str4)) {
                                Regex regex114 = SessionLedger.HEX64;
                                if (!SessionLedger.isOemEngineOwned$default(SessionLedger.scanDiskFacts(file))) {
                                    if (!SessionLedger.project(SessionLedger.scanDiskFacts(file), new LedgerQuery(null, null, 0, null, "", null, false, null, null, 4079)).hasEngineJournal) {
                                        file2 = new File(file, "engine-package.json");
                                        if (runtimePackage3.getProfile().getPublicOem()) {
                                            enginePackage = null;
                                        } else {
                                            enginePackage = null;
                                        }
                                        if (enginePackage != null) {
                                            enginePackageMatchingNextEnginePackage = matchingNextEnginePackage(enginePackage, runtimePackage3);
                                        } else {
                                            enginePackageMatchingNextEnginePackage = null;
                                        }
                                        if (enginePackage == null) {
                                        }
                                        zIsRegularFile = Files.isRegularFile(ErrorCode$EnumUnboxingLocalUtility.m(file, "package.ok"), LinkOption.NOFOLLOW_LINKS);
                                        if (enginePackageMatchingNextEnginePackage == null) {
                                            iterableMinus = EmptySet.INSTANCE;
                                        } else if (enginePackageMatchingNextEnginePackage.isRawZip()) {
                                            iterableMinus = EnginePackageKt.VIVO_RAW_ZIP_SIGNED_INPUTS;
                                        } else {
                                            iterableMinus = SetsKt.minus(SupportBundle.engineInputs);
                                        }
                                        if (enginePackageMatchingNextEnginePackage != null) {
                                            iterable = iterableMinus;
                                            jSONObject5 = jSONObject4;
                                            if (iterable instanceof Collection) {
                                                it7 = iterable.iterator();
                                                while (it7.hasNext()) {
                                                    it8 = it7;
                                                    if (Files.isRegularFile(ErrorCode$EnumUnboxingLocalUtility.m(file, (String) it7.next()), LinkOption.NOFOLLOW_LINKS)) {
                                                        z25 = true;
                                                        break;
                                                    }
                                                    it7 = it8;
                                                }
                                            } else {
                                                it7 = iterable.iterator();
                                                while (it7.hasNext()) {
                                                    it8 = it7;
                                                    if (Files.isRegularFile(ErrorCode$EnumUnboxingLocalUtility.m(file, (String) it7.next()), LinkOption.NOFOLLOW_LINKS)) {
                                                        z25 = true;
                                                        break;
                                                    }
                                                    it7 = it8;
                                                }
                                            }
                                        } else {
                                            jSONObject5 = jSONObject4;
                                        }
                                        if (enginePackageMatchingNextEnginePackage == null) {
                                            str10 = "hash";
                                            str11 = "session.json";
                                            runtimePackage = runtimePackage3;
                                            linkedHashMap = EmptyMap.INSTANCE;
                                        } else {
                                            str10 = "hash";
                                            str11 = "session.json";
                                            runtimePackage = runtimePackage3;
                                            linkedHashMap = EmptyMap.INSTANCE;
                                        }
                                        if (runtimePackage2 != null) {
                                            romSource3 = runtimePackage2.archive;
                                        } else {
                                            romSource3 = null;
                                        }
                                        zAreEqual = Intrinsics.areEqual(romSource4, romSource3);
                                        it4 = UnsignedKt.listOf((Object[]) new String[]{"session.plan", "session.sha", "resolved-session.json", "session-receipt.failure", "wipe.authorized", "dryrun.boot", "probe.boot", "identity.wire", "identity.sig", "identity.admitted", "factory.identity", "art-inspect.json", "ota.prepare.requested", "ota.prepare.ok", "ota.before.json", "ota.after.json", "prepare.apk", "prepare.apk.sha", "license.wire", "license.sig", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok", "worker.requested", "worker.failure", "worker.first-failure", "vivo.postfix.failed", "vivo.cn_camera.failed", "vivo.zalo_audio.failed", "vivo.device_notice.failed", "engine.step", "status.json"}).iterator();
                                        while (it4.hasNext()) {
                                            Files.deleteIfExists(new File(file, (String) it4.next()).toPath());
                                        }
                                        if (!zAreEqual) {
                                            Files.deleteIfExists(new File(file, "package.ok").toPath());
                                            Files.deleteIfExists(new File(file, "rom.uri").toPath());
                                        }
                                        if (enginePackage != null) {
                                            setBuilder = new SetBuilder();
                                            setBuilder.addAll(SupportBundle.engineInputs);
                                            itKeys = enginePackage.files.keys();
                                            itKeys.getClass();
                                            while (itKeys.hasNext()) {
                                                String next7 = itKeys.next();
                                                next7.getClass();
                                                setBuilder.add(enginePackage.stagedFileName$app(next7));
                                            }
                                            it6 = TuplesKt.build(setBuilder).iterator();
                                            while (((Table) it6).hasNext()) {
                                                Files.deleteIfExists(new File(file, (String) ((MapBuilder.KeysItr) it6).next()).toPath());
                                            }
                                            Files.deleteIfExists(file2.toPath());
                                            Files.deleteIfExists(new File(file, "package.ok").toPath());
                                            Files.deleteIfExists(new File(file, "rom.uri").toPath());
                                        }
                                        while (r0.hasNext()) {
                                            String str21114 = (String) entry.getKey();
                                            byte[] bArr7 = (byte[]) entry.getValue();
                                            SimUpgrade simUpgrade1111 = JobStore.Companion;
                                            File file115 = new File(file, str21114);
                                            bArr7.getClass();
                                            SimUpgrade.atomic(file115, bArr7);
                                        }
                                        if (enginePackageMatchingNextEnginePackage != null) {
                                            SimUpgrade simUpgrade1112 = JobStore.Companion;
                                            SimUpgrade.atomic(file2, Trace.encode(enginePackageMatchingNextEnginePackage.json));
                                        }
                                        if (runtimePackage.getProfile().getKeepLab()) {
                                            SimUpgrade simUpgrade1113 = JobStore.Companion;
                                            SimUpgrade.atomic(new File(file, "executor.protocol"), "2");
                                            File file116 = new File(file, "effective-contract.json");
                                            String str310 = runtimePackage.getProfile().effectiveContract;
                                            str310.getClass();
                                            SimUpgrade.atomic(file116, str310);
                                            File file117 = new File(file, "effective-contract.sha");
                                            String str311 = runtimePackage.getProfile().effectiveContractHash;
                                            str311.getClass();
                                            SimUpgrade.atomic(file117, str311);
                                            if (runtimePackage.getProfile().getPublicOem()) {
                                                SimUpgrade.atomic(new File(file, "users.profile.json"), runtimePackage.getProfile().raw);
                                            } else {
                                                SimUpgrade.atomic(new File(file, "users.profile.json"), runtimePackage.getProfile().raw);
                                            }
                                            it5 = UnsignedKt.listOf((Object[]) new String[]{"keep-canary.requested", "keep-canary.json"}).iterator();
                                            while (it5.hasNext()) {
                                                file3 = new File(file, (String) it5.next());
                                                if (Files.isRegularFile(file3.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                                                    length = file3.length();
                                                    if (1 > length) {
                                                    }
                                                }
                                            }
                                        }
                                        SimUpgrade simUpgrade1114 = JobStore.Companion;
                                        File file118 = new File(file, str11);
                                        String string7 = new JSONObject(jSONObject5.toString()).put(str10, runtimePackage.getProfile().hash).toString();
                                        string7.getClass();
                                        SimUpgrade.atomic(file118, string7);
                                        SimUpgrade.atomic(new File(file, "profile.sha"), runtimePackage.getProfile().hash);
                                        if (zIsRegularFile) {
                                            if (enginePackageMatchingNextEnginePackage != null) {
                                                SimUpgrade.atomic(new File(file, "package.ok"), runtimePackage.getProfile().hash + "\n" + enginePackageMatchingNextEnginePackage.archive.hash + "\n" + enginePackageMatchingNextEnginePackage.approval);
                                            } else if (!runtimePackage.getProfile().getPublicOem()) {
                                                SimUpgrade.atomic(new File(file, "package.ok"), runtimePackage.getProfile().hash);
                                            }
                                        }
                                    }
                                }
                            }
                            Util$$ExternalSyntheticLambda2.m(str5);
                            return null;
                        }
                        runtimePackage = runtimePackage3;
                        if (z19) {
                            if (z5) {
                                listListOf3 = SessionLedger.OEM_PRE_UPDATE_ABORT_STALE_MARKERS;
                            } else if (z20) {
                                listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "worker.first-failure", "vivo.postfix.failed", "vivo.cn_camera.failed", "vivo.zalo_audio.failed", "vivo.device_notice.failed", "engine.step", "status.json", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                            } else {
                                listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                            }
                            it3 = listListOf3.iterator();
                            while (it3.hasNext()) {
                                Files.deleteIfExists(new File(file, (String) it3.next()).toPath());
                            }
                            if (z5) {
                                Regex regex115 = SessionLedger.HEX64;
                                SessionLedger.clearUnlockedWorkerLease(file);
                            }
                        } else {
                            if (z5) {
                                listListOf3 = SessionLedger.OEM_PRE_UPDATE_ABORT_STALE_MARKERS;
                            } else if (z20) {
                                listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "worker.first-failure", "vivo.postfix.failed", "vivo.cn_camera.failed", "vivo.zalo_audio.failed", "vivo.device_notice.failed", "engine.step", "status.json", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                            } else {
                                listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                            }
                            it3 = listListOf3.iterator();
                            while (it3.hasNext()) {
                                Files.deleteIfExists(new File(file, (String) it3.next()).toPath());
                            }
                            if (z5) {
                                Regex regex116 = SessionLedger.HEX64;
                                SessionLedger.clearUnlockedWorkerLease(file);
                            }
                        }
                        SimUpgrade simUpgrade1115 = JobStore.Companion;
                        RuntimePackage runtimePackage10 = runtimePackage;
                        SimUpgrade.atomic(new File(file, str2), runtimePackage10.envelope);
                        return runtimePackage10.getProfile();
                    }
                }
                Util$$ExternalSyntheticLambda2.m(str5);
                return null;
            }
            z11 = z10;
            str2 = "runtime-package.json";
            z12 = z8;
            z13 = false;
            if (runtimePackage2 == null) {
                z14 = false;
            } else {
                z14 = false;
            }
            if (z13) {
            }
            if (runtimePackage2 == null) {
                z16 = z13;
                z17 = false;
            } else {
                z16 = z13;
                z17 = false;
            }
            if (z5) {
                z18 = z17;
                z20 = z14;
                z19 = z15;
                z21 = false;
            } else {
                z18 = z17;
                z20 = z14;
                z19 = z15;
                z21 = false;
            }
            if (z9) {
            }
            if (z21) {
            }
            if (runtimePackage2 != null) {
                long j10 = runtimePackage2.revision;
                if (z18) {
                }
                if (!z9) {
                    return null;
                }
            }
            obj = Unit.INSTANCE;
            if (z9) {
                if (z24) {
                    return null;
                }
                return null;
            }
            if (runtimePackage3.getX10pmCompactRepair$app()) {
                if (z24) {
                    return null;
                }
                return null;
            }
            if (runtimePackage3.getX10pmSourceRepair$app()) {
                if (z24) {
                    return null;
                }
                return null;
            }
            if (!runtimePackage3.getX9GeometryRepair$app()) {
                if (z24) {
                    return null;
                }
                return null;
            }
            jSONObject2 = jSONObject;
            if (runtimePackage3.getX10GeometryRepair$app()) {
                if (z24) {
                    return null;
                }
                return null;
            }
            if (runtimePackage3.getInactivePreloaderRepair$app()) {
                if (!runtimePackage3.getSharedInactivePreloaderRepair$app()) {
                    HistoricalSessionPolicy historicalSessionPolicy7 = HistoricalSessionPolicy.INSTANCE;
                    name = file.getName();
                    name.getClass();
                    if (!HistoricalSessionPolicy.allowsLegacyUnsharedPreloaderRepair(name)) {
                        return null;
                    }
                }
                obj2 = obj;
                SimUpgrade.requirePreloadUpgradeReady$default(JobStore.Companion, file, true, 4);
                objCreateFailure2 = obj2;
                if (objCreateFailure2 instanceof Result.Failure) {
                    return null;
                }
                pathM = ErrorCode$EnumUnboxingLocalUtility.m(file, "preloader.requested");
                linkOption = LinkOption.NOFOLLOW_LINKS;
                if (Files.notExists(pathM, linkOption)) {
                    return null;
                }
                return null;
            }
            obj2 = obj;
            if (z21) {
                str5 = "Failed requirement.";
                str3 = "done";
                if (!Arrays.equals(runtimePackage3.getProfile().raw, romProfile2.raw)) {
                    Util$$ExternalSyntheticLambda2.m(str5);
                    return null;
                }
                if (runtimePackage2 != null) {
                    str6 = str;
                    if (Intrinsics.areEqual(str6, runtimePackage2.rootKind)) {
                        str4 = "write.started";
                        z22 = z23;
                        if (z22 == runtimePackage2.rootNeedsMemfd) {
                            if (Intrinsics.areEqual(romSource4, runtimePackage2.archive)) {
                                if (z19) {
                                    listListOf4 = UnsignedKt.listOf((Object[]) new String[]{"snapshot.pb", "bundle.json"});
                                    if (!listListOf4.isEmpty()) {
                                        it9 = listListOf4.iterator();
                                        while (it9.hasNext()) {
                                            str12 = (String) it9.next();
                                            it10 = it9;
                                            if (Arrays.equals(runtimePackage3.asset(str12), runtimePackage2.asset(str12))) {
                                                it9 = it10;
                                            }
                                        }
                                    }
                                } else {
                                    listListOf4 = UnsignedKt.listOf((Object[]) new String[]{"snapshot.pb", "bundle.json"});
                                    if (!listListOf4.isEmpty()) {
                                        it9 = listListOf4.iterator();
                                        while (it9.hasNext()) {
                                            str12 = (String) it9.next();
                                            it10 = it9;
                                            if (Arrays.equals(runtimePackage3.asset(str12), runtimePackage2.asset(str12))) {
                                                it9 = it10;
                                            }
                                        }
                                    }
                                }
                            }
                            Util$$ExternalSyntheticLambda2.m(str5);
                            return null;
                        }
                    }
                    Util$$ExternalSyntheticLambda2.m(str5);
                    return null;
                }
                str6 = str;
                str4 = "write.started";
                str16 = str16;
                z22 = z23;
            } else {
                str3 = "done";
                str4 = "write.started";
                str5 = "Failed requirement.";
                str16 = str16;
                z22 = z23;
                str6 = str;
                if (runtimePackage2 == null) {
                    Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
                    return null;
                }
                if (!Intrinsics.areEqual(romSource4, runtimePackage2.archive)) {
                    Util$$ExternalSyntheticLambda2.m(str5);
                    return null;
                }
            }
            if (runtimePackage2 != null) {
                if (function1 == null) {
                    return null;
                }
                if (!romProfile2.userspaceCow) {
                    jSONObjectOptJSONObject = jSONObject2.optJSONObject("helperRepair");
                    if (jSONObjectOptJSONObject != null) {
                        strOptString = jSONObjectOptJSONObject.optString("mode");
                    } else {
                        strOptString = null;
                    }
                    if (Intrinsics.areEqual(strOptString, "physical-write-access-v1")) {
                    }
                    Util$$ExternalSyntheticLambda2.m(str5);
                    return null;
                }
                if (Intrinsics.areEqual(str6, PayloadRegistry.kinds.get(str14))) {
                    if (runtimePackage2 != null) {
                        romSource2 = romSource;
                    } else {
                        romSource2 = romSource;
                    }
                    if (!Intrinsics.areEqual(romSource4, romSource2)) {
                        Util$$ExternalSyntheticLambda2.m(str5);
                        return null;
                    }
                    jSONObject3 = new JSONObject(new String((byte[]) function1.invoke(str13 + "/assets.json"), Charsets.UTF_8));
                    if (jSONObject3.length() == runtimePackage3.getFlags().length()) {
                        Iterator<String> itKeys13 = jSONObject3.keys();
                        itKeys13.getClass();
                        it = ((ConstrainedOnceSequence) SequencesKt.asSequence(itKeys13)).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                String str21115 = (String) it.next();
                                if (!z9) {
                                }
                                jSONObject3 = jSONObject3;
                            } else {
                                listListOf = UnsignedKt.listOf((Object[]) new String[]{"snapshot.pb", "bundle.json"});
                                if (!listListOf.isEmpty()) {
                                    while (r0.hasNext()) {
                                        bArrAsset = runtimePackage3.asset(str23);
                                        if (Intrinsics.areEqual(str23, "bundle.json")) {
                                            bArr = romProfile2.archiveManifest;
                                        } else {
                                            bArr = (byte[]) function1.invoke(str13 + "/" + str23);
                                        }
                                        if (!Arrays.equals(bArrAsset, bArr)) {
                                            Util$$ExternalSyntheticLambda2.m(str5);
                                            return null;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    Util$$ExternalSyntheticLambda2.m(str5);
                    return null;
                }
                Util$$ExternalSyntheticLambda2.m(str5);
                return null;
            }
            if (function1 == null) {
                return null;
            }
            if (!romProfile2.userspaceCow) {
                jSONObjectOptJSONObject = jSONObject2.optJSONObject("helperRepair");
                if (jSONObjectOptJSONObject != null) {
                    strOptString = jSONObjectOptJSONObject.optString("mode");
                } else {
                    strOptString = null;
                }
                if (Intrinsics.areEqual(strOptString, "physical-write-access-v1")) {
                }
                Util$$ExternalSyntheticLambda2.m(str5);
                return null;
            }
            if (Intrinsics.areEqual(str6, PayloadRegistry.kinds.get(str14))) {
                if (runtimePackage2 != null) {
                    romSource2 = romSource;
                } else {
                    romSource2 = romSource;
                }
                if (!Intrinsics.areEqual(romSource4, romSource2)) {
                    Util$$ExternalSyntheticLambda2.m(str5);
                    return null;
                }
                jSONObject3 = new JSONObject(new String((byte[]) function1.invoke(str13 + "/assets.json"), Charsets.UTF_8));
                if (jSONObject3.length() == runtimePackage3.getFlags().length()) {
                    Iterator<String> itKeys14 = jSONObject3.keys();
                    itKeys14.getClass();
                    it = ((ConstrainedOnceSequence) SequencesKt.asSequence(itKeys14)).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            String str21116 = (String) it.next();
                            if (!z9) {
                            }
                            jSONObject3 = jSONObject3;
                        } else {
                            listListOf = UnsignedKt.listOf((Object[]) new String[]{"snapshot.pb", "bundle.json"});
                            if (!listListOf.isEmpty()) {
                                while (r0.hasNext()) {
                                    bArrAsset = runtimePackage3.asset(str23);
                                    if (Intrinsics.areEqual(str23, "bundle.json")) {
                                        bArr = romProfile2.archiveManifest;
                                    } else {
                                        bArr = (byte[]) function1.invoke(str13 + "/" + str23);
                                    }
                                    if (!Arrays.equals(bArrAsset, bArr)) {
                                        Util$$ExternalSyntheticLambda2.m(str5);
                                        return null;
                                    }
                                }
                            }
                        }
                    }
                }
                Util$$ExternalSyntheticLambda2.m(str5);
                return null;
            }
            Util$$ExternalSyntheticLambda2.m(str5);
            return null;
            str7 = runtimePackage3.targetPreloaderHash;
            if (runtimePackage2 != null) {
                str8 = runtimePackage2.targetPreloaderHash;
            } else {
                str8 = null;
            }
            if (!Intrinsics.areEqual(str7, str8)) {
                SimUpgrade.requirePreloadUpgradeReady$default(JobStore.Companion, file, true, 4);
                objCreateFailure = obj2;
                if (objCreateFailure instanceof Result.Failure) {
                    return null;
                }
                listListOf2 = UnsignedKt.listOf((Object[]) new String[]{"preloader.requested", "preloader.done", "preloader.kept"});
                if (!listListOf2.isEmpty()) {
                    it2 = listListOf2.iterator();
                    while (it2.hasNext()) {
                        if (!Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file, (String) it2.next()), LinkOption.NOFOLLOW_LINKS)) {
                            return null;
                        }
                    }
                }
            }
            String str21117 = "session.json";
            jSONObject4 = new JSONObject(FilesKt.readText(new File(file, "session.json"), Charsets.UTF_8));
            if (Intrinsics.areEqual(jSONObject4.getString("id"), file.getName())) {
                String str21118 = "hash";
                str9 = str16;
                if (Intrinsics.areEqual(jSONObject4.getString("hash"), str9)) {
                    if (z21) {
                        if (!ErrorCode$EnumUnboxingLocalUtility.m725m(file, str4)) {
                            Regex regex117 = SessionLedger.HEX64;
                            if (!SessionLedger.isOemEngineOwned$default(SessionLedger.scanDiskFacts(file))) {
                                if (!SessionLedger.project(SessionLedger.scanDiskFacts(file), new LedgerQuery(null, null, 0, null, "", null, false, null, null, 4079)).hasEngineJournal) {
                                    file2 = new File(file, "engine-package.json");
                                    if (runtimePackage3.getProfile().getPublicOem()) {
                                        enginePackage = null;
                                    } else {
                                        enginePackage = null;
                                    }
                                    if (enginePackage != null) {
                                        enginePackageMatchingNextEnginePackage = matchingNextEnginePackage(enginePackage, runtimePackage3);
                                    } else {
                                        enginePackageMatchingNextEnginePackage = null;
                                    }
                                    if (enginePackage == null) {
                                    }
                                    zIsRegularFile = Files.isRegularFile(ErrorCode$EnumUnboxingLocalUtility.m(file, "package.ok"), LinkOption.NOFOLLOW_LINKS);
                                    if (enginePackageMatchingNextEnginePackage == null) {
                                        iterableMinus = EmptySet.INSTANCE;
                                    } else if (enginePackageMatchingNextEnginePackage.isRawZip()) {
                                        iterableMinus = EnginePackageKt.VIVO_RAW_ZIP_SIGNED_INPUTS;
                                    } else {
                                        iterableMinus = SetsKt.minus(SupportBundle.engineInputs);
                                    }
                                    if (enginePackageMatchingNextEnginePackage != null) {
                                        iterable = iterableMinus;
                                        jSONObject5 = jSONObject4;
                                        if (iterable instanceof Collection) {
                                            it7 = iterable.iterator();
                                            while (it7.hasNext()) {
                                                it8 = it7;
                                                if (Files.isRegularFile(ErrorCode$EnumUnboxingLocalUtility.m(file, (String) it7.next()), LinkOption.NOFOLLOW_LINKS)) {
                                                    z25 = true;
                                                    break;
                                                }
                                                it7 = it8;
                                            }
                                        } else {
                                            it7 = iterable.iterator();
                                            while (it7.hasNext()) {
                                                it8 = it7;
                                                if (Files.isRegularFile(ErrorCode$EnumUnboxingLocalUtility.m(file, (String) it7.next()), LinkOption.NOFOLLOW_LINKS)) {
                                                    z25 = true;
                                                    break;
                                                }
                                                it7 = it8;
                                            }
                                        }
                                    } else {
                                        jSONObject5 = jSONObject4;
                                    }
                                    if (enginePackageMatchingNextEnginePackage == null) {
                                        str10 = "hash";
                                        str11 = "session.json";
                                        runtimePackage = runtimePackage3;
                                        linkedHashMap = EmptyMap.INSTANCE;
                                    } else {
                                        str10 = "hash";
                                        str11 = "session.json";
                                        runtimePackage = runtimePackage3;
                                        linkedHashMap = EmptyMap.INSTANCE;
                                    }
                                    if (runtimePackage2 != null) {
                                        romSource3 = runtimePackage2.archive;
                                    } else {
                                        romSource3 = null;
                                    }
                                    zAreEqual = Intrinsics.areEqual(romSource4, romSource3);
                                    it4 = UnsignedKt.listOf((Object[]) new String[]{"session.plan", "session.sha", "resolved-session.json", "session-receipt.failure", "wipe.authorized", "dryrun.boot", "probe.boot", "identity.wire", "identity.sig", "identity.admitted", "factory.identity", "art-inspect.json", "ota.prepare.requested", "ota.prepare.ok", "ota.before.json", "ota.after.json", "prepare.apk", "prepare.apk.sha", "license.wire", "license.sig", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok", "worker.requested", "worker.failure", "worker.first-failure", "vivo.postfix.failed", "vivo.cn_camera.failed", "vivo.zalo_audio.failed", "vivo.device_notice.failed", "engine.step", "status.json"}).iterator();
                                    while (it4.hasNext()) {
                                        Files.deleteIfExists(new File(file, (String) it4.next()).toPath());
                                    }
                                    if (!zAreEqual) {
                                        Files.deleteIfExists(new File(file, "package.ok").toPath());
                                        Files.deleteIfExists(new File(file, "rom.uri").toPath());
                                    }
                                    if (enginePackage != null) {
                                        setBuilder = new SetBuilder();
                                        setBuilder.addAll(SupportBundle.engineInputs);
                                        itKeys = enginePackage.files.keys();
                                        itKeys.getClass();
                                        while (itKeys.hasNext()) {
                                            String next8 = itKeys.next();
                                            next8.getClass();
                                            setBuilder.add(enginePackage.stagedFileName$app(next8));
                                        }
                                        it6 = TuplesKt.build(setBuilder).iterator();
                                        while (((Table) it6).hasNext()) {
                                            Files.deleteIfExists(new File(file, (String) ((MapBuilder.KeysItr) it6).next()).toPath());
                                        }
                                        Files.deleteIfExists(file2.toPath());
                                        Files.deleteIfExists(new File(file, "package.ok").toPath());
                                        Files.deleteIfExists(new File(file, "rom.uri").toPath());
                                    }
                                    while (r0.hasNext()) {
                                        String str21119 = (String) entry.getKey();
                                        byte[] bArr8 = (byte[]) entry.getValue();
                                        SimUpgrade simUpgrade1116 = JobStore.Companion;
                                        File file119 = new File(file, str21119);
                                        bArr8.getClass();
                                        SimUpgrade.atomic(file119, bArr8);
                                    }
                                    if (enginePackageMatchingNextEnginePackage != null) {
                                        SimUpgrade simUpgrade1117 = JobStore.Companion;
                                        SimUpgrade.atomic(file2, Trace.encode(enginePackageMatchingNextEnginePackage.json));
                                    }
                                    if (runtimePackage.getProfile().getKeepLab()) {
                                        SimUpgrade simUpgrade1118 = JobStore.Companion;
                                        SimUpgrade.atomic(new File(file, "executor.protocol"), "2");
                                        File file1110 = new File(file, "effective-contract.json");
                                        String str312 = runtimePackage.getProfile().effectiveContract;
                                        str312.getClass();
                                        SimUpgrade.atomic(file1110, str312);
                                        File file1111 = new File(file, "effective-contract.sha");
                                        String str313 = runtimePackage.getProfile().effectiveContractHash;
                                        str313.getClass();
                                        SimUpgrade.atomic(file1111, str313);
                                        if (runtimePackage.getProfile().getPublicOem()) {
                                            SimUpgrade.atomic(new File(file, "users.profile.json"), runtimePackage.getProfile().raw);
                                        } else {
                                            SimUpgrade.atomic(new File(file, "users.profile.json"), runtimePackage.getProfile().raw);
                                        }
                                        it5 = UnsignedKt.listOf((Object[]) new String[]{"keep-canary.requested", "keep-canary.json"}).iterator();
                                        while (it5.hasNext()) {
                                            file3 = new File(file, (String) it5.next());
                                            if (Files.isRegularFile(file3.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                                                length = file3.length();
                                                if (1 > length) {
                                                }
                                            }
                                        }
                                    }
                                    SimUpgrade simUpgrade1119 = JobStore.Companion;
                                    File file1112 = new File(file, str11);
                                    String string8 = new JSONObject(jSONObject5.toString()).put(str10, runtimePackage.getProfile().hash).toString();
                                    string8.getClass();
                                    SimUpgrade.atomic(file1112, string8);
                                    SimUpgrade.atomic(new File(file, "profile.sha"), runtimePackage.getProfile().hash);
                                    if (zIsRegularFile) {
                                        if (enginePackageMatchingNextEnginePackage != null) {
                                            SimUpgrade.atomic(new File(file, "package.ok"), runtimePackage.getProfile().hash + "\n" + enginePackageMatchingNextEnginePackage.archive.hash + "\n" + enginePackageMatchingNextEnginePackage.approval);
                                        } else if (!runtimePackage.getProfile().getPublicOem()) {
                                            SimUpgrade.atomic(new File(file, "package.ok"), runtimePackage.getProfile().hash);
                                        }
                                    }
                                }
                            }
                        }
                        Util$$ExternalSyntheticLambda2.m(str5);
                        return null;
                    }
                    runtimePackage = runtimePackage3;
                    if (z19) {
                        if (z5) {
                            listListOf3 = SessionLedger.OEM_PRE_UPDATE_ABORT_STALE_MARKERS;
                        } else if (z20) {
                            listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "worker.first-failure", "vivo.postfix.failed", "vivo.cn_camera.failed", "vivo.zalo_audio.failed", "vivo.device_notice.failed", "engine.step", "status.json", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                        } else {
                            listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                        }
                        it3 = listListOf3.iterator();
                        while (it3.hasNext()) {
                            Files.deleteIfExists(new File(file, (String) it3.next()).toPath());
                        }
                        if (z5) {
                            Regex regex118 = SessionLedger.HEX64;
                            SessionLedger.clearUnlockedWorkerLease(file);
                        }
                    } else {
                        if (z5) {
                            listListOf3 = SessionLedger.OEM_PRE_UPDATE_ABORT_STALE_MARKERS;
                        } else if (z20) {
                            listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "worker.first-failure", "vivo.postfix.failed", "vivo.cn_camera.failed", "vivo.zalo_audio.failed", "vivo.device_notice.failed", "engine.step", "status.json", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                        } else {
                            listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                        }
                        it3 = listListOf3.iterator();
                        while (it3.hasNext()) {
                            Files.deleteIfExists(new File(file, (String) it3.next()).toPath());
                        }
                        if (z5) {
                            Regex regex119 = SessionLedger.HEX64;
                            SessionLedger.clearUnlockedWorkerLease(file);
                        }
                    }
                    SimUpgrade simUpgrade11110 = JobStore.Companion;
                    RuntimePackage runtimePackage11 = runtimePackage;
                    SimUpgrade.atomic(new File(file, str2), runtimePackage11.envelope);
                    return runtimePackage11.getProfile();
                }
            }
            Util$$ExternalSyntheticLambda2.m(str5);
            return null;
        }
        str = str17;
        jSONObject = jSONObject6;
        if (!z2) {
            z4 = false;
        } else {
            z4 = false;
        }
        if (romProfile2.getOemEngine()) {
            z5 = false;
        } else {
            z5 = false;
        }
        if (!zIsOemEngineOwned$default) {
        }
        z6 = z3;
        if (!runtimePackage3.getX9proUeCancelRepair$app()) {
            return zIsOemEngineOwned$default ? null : null;
        }
        if (!romProfile2.getKeepLab()) {
            z7 = false;
        } else {
            z7 = false;
        }
        if (!zIsOemEngineOwned$default) {
            Regex regex20 = SessionLedger.HEX64;
            if (SessionLedger.project(SessionLedger.scanDiskFacts(file), new LedgerQuery(null, null, 0, null, "", null, false, null, null, 4079)).hasEngineJournal) {
                if (z5) {
                    z8 = true;
                } else {
                    z8 = false;
                }
            } else if (z5) {
                z8 = true;
            } else {
                z8 = false;
            }
        } else if (z5) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (!z5) {
            z9 = z7;
            if (new File(file, "worker.failure").isFile()) {
            }
            if (runtimePackage2 != null) {
                str2 = "runtime-package.json";
                z12 = z8;
                long j11 = runtimePackage2.revision;
                z11 = z10;
                if (!Intrinsics.areEqual(runtimePackage2.channel, "ue")) {
                }
                if (runtimePackage2 == null) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                if (z13) {
                }
                if (runtimePackage2 == null) {
                    z16 = z13;
                    z17 = false;
                } else {
                    z16 = z13;
                    z17 = false;
                }
                if (z5) {
                    z18 = z17;
                    z20 = z14;
                    z19 = z15;
                    z21 = false;
                } else {
                    z18 = z17;
                    z20 = z14;
                    z19 = z15;
                    z21 = false;
                }
                if (z9) {
                }
                if (z21) {
                }
                if (runtimePackage2 != null) {
                    long j12 = runtimePackage2.revision;
                    if (z18) {
                    }
                    if (!z9) {
                        return null;
                    }
                }
                obj = Unit.INSTANCE;
                if (z9) {
                    if (z24) {
                        return null;
                    }
                    return null;
                }
                if (runtimePackage3.getX10pmCompactRepair$app()) {
                    if (z24) {
                        return null;
                    }
                    return null;
                }
                if (runtimePackage3.getX10pmSourceRepair$app()) {
                    if (z24) {
                        return null;
                    }
                    return null;
                }
                if (!runtimePackage3.getX9GeometryRepair$app()) {
                    if (z24) {
                        return null;
                    }
                    return null;
                }
                jSONObject2 = jSONObject;
                if (runtimePackage3.getX10GeometryRepair$app()) {
                    if (z24) {
                        return null;
                    }
                    return null;
                }
                if (runtimePackage3.getInactivePreloaderRepair$app()) {
                    if (!runtimePackage3.getSharedInactivePreloaderRepair$app()) {
                        HistoricalSessionPolicy historicalSessionPolicy8 = HistoricalSessionPolicy.INSTANCE;
                        name = file.getName();
                        name.getClass();
                        if (!HistoricalSessionPolicy.allowsLegacyUnsharedPreloaderRepair(name)) {
                            return null;
                        }
                    }
                    obj2 = obj;
                    SimUpgrade.requirePreloadUpgradeReady$default(JobStore.Companion, file, true, 4);
                    objCreateFailure2 = obj2;
                    if (objCreateFailure2 instanceof Result.Failure) {
                        return null;
                    }
                    pathM = ErrorCode$EnumUnboxingLocalUtility.m(file, "preloader.requested");
                    linkOption = LinkOption.NOFOLLOW_LINKS;
                    if (Files.notExists(pathM, linkOption)) {
                        return null;
                    }
                    return null;
                }
                obj2 = obj;
                if (z21) {
                    str5 = "Failed requirement.";
                    str3 = "done";
                    if (!Arrays.equals(runtimePackage3.getProfile().raw, romProfile2.raw)) {
                        Util$$ExternalSyntheticLambda2.m(str5);
                        return null;
                    }
                    if (runtimePackage2 != null) {
                        str6 = str;
                        if (Intrinsics.areEqual(str6, runtimePackage2.rootKind)) {
                            str4 = "write.started";
                            z22 = z23;
                            if (z22 == runtimePackage2.rootNeedsMemfd) {
                                if (Intrinsics.areEqual(romSource4, runtimePackage2.archive)) {
                                    if (z19) {
                                        listListOf4 = UnsignedKt.listOf((Object[]) new String[]{"snapshot.pb", "bundle.json"});
                                        if (!listListOf4.isEmpty()) {
                                            it9 = listListOf4.iterator();
                                            while (it9.hasNext()) {
                                                str12 = (String) it9.next();
                                                it10 = it9;
                                                if (Arrays.equals(runtimePackage3.asset(str12), runtimePackage2.asset(str12))) {
                                                    it9 = it10;
                                                }
                                            }
                                        }
                                    } else {
                                        listListOf4 = UnsignedKt.listOf((Object[]) new String[]{"snapshot.pb", "bundle.json"});
                                        if (!listListOf4.isEmpty()) {
                                            it9 = listListOf4.iterator();
                                            while (it9.hasNext()) {
                                                str12 = (String) it9.next();
                                                it10 = it9;
                                                if (Arrays.equals(runtimePackage3.asset(str12), runtimePackage2.asset(str12))) {
                                                    it9 = it10;
                                                }
                                            }
                                        }
                                    }
                                }
                                Util$$ExternalSyntheticLambda2.m(str5);
                                return null;
                            }
                        }
                        Util$$ExternalSyntheticLambda2.m(str5);
                        return null;
                    }
                    str6 = str;
                    str4 = "write.started";
                    str16 = str16;
                    z22 = z23;
                } else {
                    str3 = "done";
                    str4 = "write.started";
                    str5 = "Failed requirement.";
                    str16 = str16;
                    z22 = z23;
                    str6 = str;
                    if (runtimePackage2 == null) {
                        Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
                        return null;
                    }
                    if (!Intrinsics.areEqual(romSource4, runtimePackage2.archive)) {
                        Util$$ExternalSyntheticLambda2.m(str5);
                        return null;
                    }
                }
                if (runtimePackage2 != null) {
                    if (function1 == null) {
                        return null;
                    }
                    if (!romProfile2.userspaceCow) {
                        jSONObjectOptJSONObject = jSONObject2.optJSONObject("helperRepair");
                        if (jSONObjectOptJSONObject != null) {
                            strOptString = jSONObjectOptJSONObject.optString("mode");
                        } else {
                            strOptString = null;
                        }
                        if (Intrinsics.areEqual(strOptString, "physical-write-access-v1")) {
                        }
                        Util$$ExternalSyntheticLambda2.m(str5);
                        return null;
                    }
                    if (Intrinsics.areEqual(str6, PayloadRegistry.kinds.get(str14))) {
                        if (runtimePackage2 != null) {
                            romSource2 = romSource;
                        } else {
                            romSource2 = romSource;
                        }
                        if (!Intrinsics.areEqual(romSource4, romSource2)) {
                            Util$$ExternalSyntheticLambda2.m(str5);
                            return null;
                        }
                        jSONObject3 = new JSONObject(new String((byte[]) function1.invoke(str13 + "/assets.json"), Charsets.UTF_8));
                        if (jSONObject3.length() == runtimePackage3.getFlags().length()) {
                            Iterator<String> itKeys15 = jSONObject3.keys();
                            itKeys15.getClass();
                            it = ((ConstrainedOnceSequence) SequencesKt.asSequence(itKeys15)).iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    String str211110 = (String) it.next();
                                    if (!z9) {
                                    }
                                    jSONObject3 = jSONObject3;
                                } else {
                                    listListOf = UnsignedKt.listOf((Object[]) new String[]{"snapshot.pb", "bundle.json"});
                                    if (!listListOf.isEmpty()) {
                                        while (r0.hasNext()) {
                                            bArrAsset = runtimePackage3.asset(str23);
                                            if (Intrinsics.areEqual(str23, "bundle.json")) {
                                                bArr = romProfile2.archiveManifest;
                                            } else {
                                                bArr = (byte[]) function1.invoke(str13 + "/" + str23);
                                            }
                                            if (!Arrays.equals(bArrAsset, bArr)) {
                                                Util$$ExternalSyntheticLambda2.m(str5);
                                                return null;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        Util$$ExternalSyntheticLambda2.m(str5);
                        return null;
                    }
                    Util$$ExternalSyntheticLambda2.m(str5);
                    return null;
                }
                if (function1 == null) {
                    return null;
                }
                if (!romProfile2.userspaceCow) {
                    jSONObjectOptJSONObject = jSONObject2.optJSONObject("helperRepair");
                    if (jSONObjectOptJSONObject != null) {
                        strOptString = jSONObjectOptJSONObject.optString("mode");
                    } else {
                        strOptString = null;
                    }
                    if (Intrinsics.areEqual(strOptString, "physical-write-access-v1")) {
                    }
                    Util$$ExternalSyntheticLambda2.m(str5);
                    return null;
                }
                if (Intrinsics.areEqual(str6, PayloadRegistry.kinds.get(str14))) {
                    if (runtimePackage2 != null) {
                        romSource2 = romSource;
                    } else {
                        romSource2 = romSource;
                    }
                    if (!Intrinsics.areEqual(romSource4, romSource2)) {
                        Util$$ExternalSyntheticLambda2.m(str5);
                        return null;
                    }
                    jSONObject3 = new JSONObject(new String((byte[]) function1.invoke(str13 + "/assets.json"), Charsets.UTF_8));
                    if (jSONObject3.length() == runtimePackage3.getFlags().length()) {
                        Iterator<String> itKeys16 = jSONObject3.keys();
                        itKeys16.getClass();
                        it = ((ConstrainedOnceSequence) SequencesKt.asSequence(itKeys16)).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                String str211111 = (String) it.next();
                                if (!z9) {
                                }
                                jSONObject3 = jSONObject3;
                            } else {
                                listListOf = UnsignedKt.listOf((Object[]) new String[]{"snapshot.pb", "bundle.json"});
                                if (!listListOf.isEmpty()) {
                                    while (r0.hasNext()) {
                                        bArrAsset = runtimePackage3.asset(str23);
                                        if (Intrinsics.areEqual(str23, "bundle.json")) {
                                            bArr = romProfile2.archiveManifest;
                                        } else {
                                            bArr = (byte[]) function1.invoke(str13 + "/" + str23);
                                        }
                                        if (!Arrays.equals(bArrAsset, bArr)) {
                                            Util$$ExternalSyntheticLambda2.m(str5);
                                            return null;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    Util$$ExternalSyntheticLambda2.m(str5);
                    return null;
                }
                Util$$ExternalSyntheticLambda2.m(str5);
                return null;
                str7 = runtimePackage3.targetPreloaderHash;
                if (runtimePackage2 != null) {
                    str8 = runtimePackage2.targetPreloaderHash;
                } else {
                    str8 = null;
                }
                if (!Intrinsics.areEqual(str7, str8)) {
                    SimUpgrade.requirePreloadUpgradeReady$default(JobStore.Companion, file, true, 4);
                    objCreateFailure = obj2;
                    if (objCreateFailure instanceof Result.Failure) {
                        return null;
                    }
                    listListOf2 = UnsignedKt.listOf((Object[]) new String[]{"preloader.requested", "preloader.done", "preloader.kept"});
                    if (!listListOf2.isEmpty()) {
                        it2 = listListOf2.iterator();
                        while (it2.hasNext()) {
                            if (!Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file, (String) it2.next()), LinkOption.NOFOLLOW_LINKS)) {
                                return null;
                            }
                        }
                    }
                }
                String str211112 = "session.json";
                jSONObject4 = new JSONObject(FilesKt.readText(new File(file, "session.json"), Charsets.UTF_8));
                if (Intrinsics.areEqual(jSONObject4.getString("id"), file.getName())) {
                    String str211113 = "hash";
                    str9 = str16;
                    if (Intrinsics.areEqual(jSONObject4.getString("hash"), str9)) {
                        if (z21) {
                            if (!ErrorCode$EnumUnboxingLocalUtility.m725m(file, str4)) {
                                Regex regex1110 = SessionLedger.HEX64;
                                if (!SessionLedger.isOemEngineOwned$default(SessionLedger.scanDiskFacts(file))) {
                                    if (!SessionLedger.project(SessionLedger.scanDiskFacts(file), new LedgerQuery(null, null, 0, null, "", null, false, null, null, 4079)).hasEngineJournal) {
                                        file2 = new File(file, "engine-package.json");
                                        if (runtimePackage3.getProfile().getPublicOem()) {
                                            enginePackage = null;
                                        } else {
                                            enginePackage = null;
                                        }
                                        if (enginePackage != null) {
                                            enginePackageMatchingNextEnginePackage = matchingNextEnginePackage(enginePackage, runtimePackage3);
                                        } else {
                                            enginePackageMatchingNextEnginePackage = null;
                                        }
                                        if (enginePackage == null) {
                                        }
                                        zIsRegularFile = Files.isRegularFile(ErrorCode$EnumUnboxingLocalUtility.m(file, "package.ok"), LinkOption.NOFOLLOW_LINKS);
                                        if (enginePackageMatchingNextEnginePackage == null) {
                                            iterableMinus = EmptySet.INSTANCE;
                                        } else if (enginePackageMatchingNextEnginePackage.isRawZip()) {
                                            iterableMinus = EnginePackageKt.VIVO_RAW_ZIP_SIGNED_INPUTS;
                                        } else {
                                            iterableMinus = SetsKt.minus(SupportBundle.engineInputs);
                                        }
                                        if (enginePackageMatchingNextEnginePackage != null) {
                                            iterable = iterableMinus;
                                            jSONObject5 = jSONObject4;
                                            if (iterable instanceof Collection) {
                                                it7 = iterable.iterator();
                                                while (it7.hasNext()) {
                                                    it8 = it7;
                                                    if (Files.isRegularFile(ErrorCode$EnumUnboxingLocalUtility.m(file, (String) it7.next()), LinkOption.NOFOLLOW_LINKS)) {
                                                        z25 = true;
                                                        break;
                                                    }
                                                    it7 = it8;
                                                }
                                            } else {
                                                it7 = iterable.iterator();
                                                while (it7.hasNext()) {
                                                    it8 = it7;
                                                    if (Files.isRegularFile(ErrorCode$EnumUnboxingLocalUtility.m(file, (String) it7.next()), LinkOption.NOFOLLOW_LINKS)) {
                                                        z25 = true;
                                                        break;
                                                    }
                                                    it7 = it8;
                                                }
                                            }
                                        } else {
                                            jSONObject5 = jSONObject4;
                                        }
                                        if (enginePackageMatchingNextEnginePackage == null) {
                                            str10 = "hash";
                                            str11 = "session.json";
                                            runtimePackage = runtimePackage3;
                                            linkedHashMap = EmptyMap.INSTANCE;
                                        } else {
                                            str10 = "hash";
                                            str11 = "session.json";
                                            runtimePackage = runtimePackage3;
                                            linkedHashMap = EmptyMap.INSTANCE;
                                        }
                                        if (runtimePackage2 != null) {
                                            romSource3 = runtimePackage2.archive;
                                        } else {
                                            romSource3 = null;
                                        }
                                        zAreEqual = Intrinsics.areEqual(romSource4, romSource3);
                                        it4 = UnsignedKt.listOf((Object[]) new String[]{"session.plan", "session.sha", "resolved-session.json", "session-receipt.failure", "wipe.authorized", "dryrun.boot", "probe.boot", "identity.wire", "identity.sig", "identity.admitted", "factory.identity", "art-inspect.json", "ota.prepare.requested", "ota.prepare.ok", "ota.before.json", "ota.after.json", "prepare.apk", "prepare.apk.sha", "license.wire", "license.sig", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok", "worker.requested", "worker.failure", "worker.first-failure", "vivo.postfix.failed", "vivo.cn_camera.failed", "vivo.zalo_audio.failed", "vivo.device_notice.failed", "engine.step", "status.json"}).iterator();
                                        while (it4.hasNext()) {
                                            Files.deleteIfExists(new File(file, (String) it4.next()).toPath());
                                        }
                                        if (!zAreEqual) {
                                            Files.deleteIfExists(new File(file, "package.ok").toPath());
                                            Files.deleteIfExists(new File(file, "rom.uri").toPath());
                                        }
                                        if (enginePackage != null) {
                                            setBuilder = new SetBuilder();
                                            setBuilder.addAll(SupportBundle.engineInputs);
                                            itKeys = enginePackage.files.keys();
                                            itKeys.getClass();
                                            while (itKeys.hasNext()) {
                                                String next9 = itKeys.next();
                                                next9.getClass();
                                                setBuilder.add(enginePackage.stagedFileName$app(next9));
                                            }
                                            it6 = TuplesKt.build(setBuilder).iterator();
                                            while (((Table) it6).hasNext()) {
                                                Files.deleteIfExists(new File(file, (String) ((MapBuilder.KeysItr) it6).next()).toPath());
                                            }
                                            Files.deleteIfExists(file2.toPath());
                                            Files.deleteIfExists(new File(file, "package.ok").toPath());
                                            Files.deleteIfExists(new File(file, "rom.uri").toPath());
                                        }
                                        while (r0.hasNext()) {
                                            String str211114 = (String) entry.getKey();
                                            byte[] bArr9 = (byte[]) entry.getValue();
                                            SimUpgrade simUpgrade11111 = JobStore.Companion;
                                            File file1113 = new File(file, str211114);
                                            bArr9.getClass();
                                            SimUpgrade.atomic(file1113, bArr9);
                                        }
                                        if (enginePackageMatchingNextEnginePackage != null) {
                                            SimUpgrade simUpgrade11112 = JobStore.Companion;
                                            SimUpgrade.atomic(file2, Trace.encode(enginePackageMatchingNextEnginePackage.json));
                                        }
                                        if (runtimePackage.getProfile().getKeepLab()) {
                                            SimUpgrade simUpgrade11113 = JobStore.Companion;
                                            SimUpgrade.atomic(new File(file, "executor.protocol"), "2");
                                            File file1114 = new File(file, "effective-contract.json");
                                            String str314 = runtimePackage.getProfile().effectiveContract;
                                            str314.getClass();
                                            SimUpgrade.atomic(file1114, str314);
                                            File file1115 = new File(file, "effective-contract.sha");
                                            String str315 = runtimePackage.getProfile().effectiveContractHash;
                                            str315.getClass();
                                            SimUpgrade.atomic(file1115, str315);
                                            if (runtimePackage.getProfile().getPublicOem()) {
                                                SimUpgrade.atomic(new File(file, "users.profile.json"), runtimePackage.getProfile().raw);
                                            } else {
                                                SimUpgrade.atomic(new File(file, "users.profile.json"), runtimePackage.getProfile().raw);
                                            }
                                            it5 = UnsignedKt.listOf((Object[]) new String[]{"keep-canary.requested", "keep-canary.json"}).iterator();
                                            while (it5.hasNext()) {
                                                file3 = new File(file, (String) it5.next());
                                                if (Files.isRegularFile(file3.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                                                    length = file3.length();
                                                    if (1 > length) {
                                                    }
                                                }
                                            }
                                        }
                                        SimUpgrade simUpgrade11114 = JobStore.Companion;
                                        File file1116 = new File(file, str11);
                                        String string9 = new JSONObject(jSONObject5.toString()).put(str10, runtimePackage.getProfile().hash).toString();
                                        string9.getClass();
                                        SimUpgrade.atomic(file1116, string9);
                                        SimUpgrade.atomic(new File(file, "profile.sha"), runtimePackage.getProfile().hash);
                                        if (zIsRegularFile) {
                                            if (enginePackageMatchingNextEnginePackage != null) {
                                                SimUpgrade.atomic(new File(file, "package.ok"), runtimePackage.getProfile().hash + "\n" + enginePackageMatchingNextEnginePackage.archive.hash + "\n" + enginePackageMatchingNextEnginePackage.approval);
                                            } else if (!runtimePackage.getProfile().getPublicOem()) {
                                                SimUpgrade.atomic(new File(file, "package.ok"), runtimePackage.getProfile().hash);
                                            }
                                        }
                                    }
                                }
                            }
                            Util$$ExternalSyntheticLambda2.m(str5);
                            return null;
                        }
                        runtimePackage = runtimePackage3;
                        if (z19) {
                            if (z5) {
                                listListOf3 = SessionLedger.OEM_PRE_UPDATE_ABORT_STALE_MARKERS;
                            } else if (z20) {
                                listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "worker.first-failure", "vivo.postfix.failed", "vivo.cn_camera.failed", "vivo.zalo_audio.failed", "vivo.device_notice.failed", "engine.step", "status.json", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                            } else {
                                listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                            }
                            it3 = listListOf3.iterator();
                            while (it3.hasNext()) {
                                Files.deleteIfExists(new File(file, (String) it3.next()).toPath());
                            }
                            if (z5) {
                                Regex regex1111 = SessionLedger.HEX64;
                                SessionLedger.clearUnlockedWorkerLease(file);
                            }
                        } else {
                            if (z5) {
                                listListOf3 = SessionLedger.OEM_PRE_UPDATE_ABORT_STALE_MARKERS;
                            } else if (z20) {
                                listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "worker.first-failure", "vivo.postfix.failed", "vivo.cn_camera.failed", "vivo.zalo_audio.failed", "vivo.device_notice.failed", "engine.step", "status.json", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                            } else {
                                listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                            }
                            it3 = listListOf3.iterator();
                            while (it3.hasNext()) {
                                Files.deleteIfExists(new File(file, (String) it3.next()).toPath());
                            }
                            if (z5) {
                                Regex regex1112 = SessionLedger.HEX64;
                                SessionLedger.clearUnlockedWorkerLease(file);
                            }
                        }
                        SimUpgrade simUpgrade11115 = JobStore.Companion;
                        RuntimePackage runtimePackage12 = runtimePackage;
                        SimUpgrade.atomic(new File(file, str2), runtimePackage12.envelope);
                        return runtimePackage12.getProfile();
                    }
                }
                Util$$ExternalSyntheticLambda2.m(str5);
                return null;
            }
            z11 = z10;
            str2 = "runtime-package.json";
            z12 = z8;
            z13 = false;
            if (runtimePackage2 == null) {
                z14 = false;
            } else {
                z14 = false;
            }
            if (z13) {
            }
            if (runtimePackage2 == null) {
                z16 = z13;
                z17 = false;
            } else {
                z16 = z13;
                z17 = false;
            }
            if (z5) {
                z18 = z17;
                z20 = z14;
                z19 = z15;
                z21 = false;
            } else {
                z18 = z17;
                z20 = z14;
                z19 = z15;
                z21 = false;
            }
            if (z9) {
            }
            if (z21) {
            }
            if (runtimePackage2 != null) {
                long j13 = runtimePackage2.revision;
                if (z18) {
                }
                if (!z9) {
                    return null;
                }
            }
            obj = Unit.INSTANCE;
            if (z9) {
                if (z24) {
                    return null;
                }
                return null;
            }
            if (runtimePackage3.getX10pmCompactRepair$app()) {
                if (z24) {
                    return null;
                }
                return null;
            }
            if (runtimePackage3.getX10pmSourceRepair$app()) {
                if (z24) {
                    return null;
                }
                return null;
            }
            if (!runtimePackage3.getX9GeometryRepair$app()) {
                if (z24) {
                    return null;
                }
                return null;
            }
            jSONObject2 = jSONObject;
            if (runtimePackage3.getX10GeometryRepair$app()) {
                if (z24) {
                    return null;
                }
                return null;
            }
            if (runtimePackage3.getInactivePreloaderRepair$app()) {
                if (!runtimePackage3.getSharedInactivePreloaderRepair$app()) {
                    HistoricalSessionPolicy historicalSessionPolicy9 = HistoricalSessionPolicy.INSTANCE;
                    name = file.getName();
                    name.getClass();
                    if (!HistoricalSessionPolicy.allowsLegacyUnsharedPreloaderRepair(name)) {
                        return null;
                    }
                }
                obj2 = obj;
                SimUpgrade.requirePreloadUpgradeReady$default(JobStore.Companion, file, true, 4);
                objCreateFailure2 = obj2;
                if (objCreateFailure2 instanceof Result.Failure) {
                    return null;
                }
                pathM = ErrorCode$EnumUnboxingLocalUtility.m(file, "preloader.requested");
                linkOption = LinkOption.NOFOLLOW_LINKS;
                if (Files.notExists(pathM, linkOption)) {
                    return null;
                }
                return null;
            }
            obj2 = obj;
            if (z21) {
                str5 = "Failed requirement.";
                str3 = "done";
                if (!Arrays.equals(runtimePackage3.getProfile().raw, romProfile2.raw)) {
                    Util$$ExternalSyntheticLambda2.m(str5);
                    return null;
                }
                if (runtimePackage2 != null) {
                    str6 = str;
                    if (Intrinsics.areEqual(str6, runtimePackage2.rootKind)) {
                        str4 = "write.started";
                        z22 = z23;
                        if (z22 == runtimePackage2.rootNeedsMemfd) {
                            if (Intrinsics.areEqual(romSource4, runtimePackage2.archive)) {
                                if (z19) {
                                    listListOf4 = UnsignedKt.listOf((Object[]) new String[]{"snapshot.pb", "bundle.json"});
                                    if (!listListOf4.isEmpty()) {
                                        it9 = listListOf4.iterator();
                                        while (it9.hasNext()) {
                                            str12 = (String) it9.next();
                                            it10 = it9;
                                            if (Arrays.equals(runtimePackage3.asset(str12), runtimePackage2.asset(str12))) {
                                                it9 = it10;
                                            }
                                        }
                                    }
                                } else {
                                    listListOf4 = UnsignedKt.listOf((Object[]) new String[]{"snapshot.pb", "bundle.json"});
                                    if (!listListOf4.isEmpty()) {
                                        it9 = listListOf4.iterator();
                                        while (it9.hasNext()) {
                                            str12 = (String) it9.next();
                                            it10 = it9;
                                            if (Arrays.equals(runtimePackage3.asset(str12), runtimePackage2.asset(str12))) {
                                                it9 = it10;
                                            }
                                        }
                                    }
                                }
                            }
                            Util$$ExternalSyntheticLambda2.m(str5);
                            return null;
                        }
                    }
                    Util$$ExternalSyntheticLambda2.m(str5);
                    return null;
                }
                str6 = str;
                str4 = "write.started";
                str16 = str16;
                z22 = z23;
            } else {
                str3 = "done";
                str4 = "write.started";
                str5 = "Failed requirement.";
                str16 = str16;
                z22 = z23;
                str6 = str;
                if (runtimePackage2 == null) {
                    Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
                    return null;
                }
                if (!Intrinsics.areEqual(romSource4, runtimePackage2.archive)) {
                    Util$$ExternalSyntheticLambda2.m(str5);
                    return null;
                }
            }
            if (runtimePackage2 != null) {
                if (function1 == null) {
                    return null;
                }
                if (!romProfile2.userspaceCow) {
                    jSONObjectOptJSONObject = jSONObject2.optJSONObject("helperRepair");
                    if (jSONObjectOptJSONObject != null) {
                        strOptString = jSONObjectOptJSONObject.optString("mode");
                    } else {
                        strOptString = null;
                    }
                    if (Intrinsics.areEqual(strOptString, "physical-write-access-v1")) {
                    }
                    Util$$ExternalSyntheticLambda2.m(str5);
                    return null;
                }
                if (Intrinsics.areEqual(str6, PayloadRegistry.kinds.get(str14))) {
                    if (runtimePackage2 != null) {
                        romSource2 = romSource;
                    } else {
                        romSource2 = romSource;
                    }
                    if (!Intrinsics.areEqual(romSource4, romSource2)) {
                        Util$$ExternalSyntheticLambda2.m(str5);
                        return null;
                    }
                    jSONObject3 = new JSONObject(new String((byte[]) function1.invoke(str13 + "/assets.json"), Charsets.UTF_8));
                    if (jSONObject3.length() == runtimePackage3.getFlags().length()) {
                        Iterator<String> itKeys17 = jSONObject3.keys();
                        itKeys17.getClass();
                        it = ((ConstrainedOnceSequence) SequencesKt.asSequence(itKeys17)).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                String str211115 = (String) it.next();
                                if (!z9) {
                                }
                                jSONObject3 = jSONObject3;
                            } else {
                                listListOf = UnsignedKt.listOf((Object[]) new String[]{"snapshot.pb", "bundle.json"});
                                if (!listListOf.isEmpty()) {
                                    while (r0.hasNext()) {
                                        bArrAsset = runtimePackage3.asset(str23);
                                        if (Intrinsics.areEqual(str23, "bundle.json")) {
                                            bArr = romProfile2.archiveManifest;
                                        } else {
                                            bArr = (byte[]) function1.invoke(str13 + "/" + str23);
                                        }
                                        if (!Arrays.equals(bArrAsset, bArr)) {
                                            Util$$ExternalSyntheticLambda2.m(str5);
                                            return null;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    Util$$ExternalSyntheticLambda2.m(str5);
                    return null;
                }
                Util$$ExternalSyntheticLambda2.m(str5);
                return null;
            }
            if (function1 == null) {
                return null;
            }
            if (!romProfile2.userspaceCow) {
                jSONObjectOptJSONObject = jSONObject2.optJSONObject("helperRepair");
                if (jSONObjectOptJSONObject != null) {
                    strOptString = jSONObjectOptJSONObject.optString("mode");
                } else {
                    strOptString = null;
                }
                if (Intrinsics.areEqual(strOptString, "physical-write-access-v1")) {
                }
                Util$$ExternalSyntheticLambda2.m(str5);
                return null;
            }
            if (Intrinsics.areEqual(str6, PayloadRegistry.kinds.get(str14))) {
                if (runtimePackage2 != null) {
                    romSource2 = romSource;
                } else {
                    romSource2 = romSource;
                }
                if (!Intrinsics.areEqual(romSource4, romSource2)) {
                    Util$$ExternalSyntheticLambda2.m(str5);
                    return null;
                }
                jSONObject3 = new JSONObject(new String((byte[]) function1.invoke(str13 + "/assets.json"), Charsets.UTF_8));
                if (jSONObject3.length() == runtimePackage3.getFlags().length()) {
                    Iterator<String> itKeys18 = jSONObject3.keys();
                    itKeys18.getClass();
                    it = ((ConstrainedOnceSequence) SequencesKt.asSequence(itKeys18)).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            String str211116 = (String) it.next();
                            if (!z9) {
                            }
                            jSONObject3 = jSONObject3;
                        } else {
                            listListOf = UnsignedKt.listOf((Object[]) new String[]{"snapshot.pb", "bundle.json"});
                            if (!listListOf.isEmpty()) {
                                while (r0.hasNext()) {
                                    bArrAsset = runtimePackage3.asset(str23);
                                    if (Intrinsics.areEqual(str23, "bundle.json")) {
                                        bArr = romProfile2.archiveManifest;
                                    } else {
                                        bArr = (byte[]) function1.invoke(str13 + "/" + str23);
                                    }
                                    if (!Arrays.equals(bArrAsset, bArr)) {
                                        Util$$ExternalSyntheticLambda2.m(str5);
                                        return null;
                                    }
                                }
                            }
                        }
                    }
                }
                Util$$ExternalSyntheticLambda2.m(str5);
                return null;
            }
            Util$$ExternalSyntheticLambda2.m(str5);
            return null;
            str7 = runtimePackage3.targetPreloaderHash;
            if (runtimePackage2 != null) {
                str8 = runtimePackage2.targetPreloaderHash;
            } else {
                str8 = null;
            }
            if (!Intrinsics.areEqual(str7, str8)) {
                SimUpgrade.requirePreloadUpgradeReady$default(JobStore.Companion, file, true, 4);
                objCreateFailure = obj2;
                if (objCreateFailure instanceof Result.Failure) {
                    return null;
                }
                listListOf2 = UnsignedKt.listOf((Object[]) new String[]{"preloader.requested", "preloader.done", "preloader.kept"});
                if (!listListOf2.isEmpty()) {
                    it2 = listListOf2.iterator();
                    while (it2.hasNext()) {
                        if (!Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file, (String) it2.next()), LinkOption.NOFOLLOW_LINKS)) {
                            return null;
                        }
                    }
                }
            }
            String str211117 = "session.json";
            jSONObject4 = new JSONObject(FilesKt.readText(new File(file, "session.json"), Charsets.UTF_8));
            if (Intrinsics.areEqual(jSONObject4.getString("id"), file.getName())) {
                String str211118 = "hash";
                str9 = str16;
                if (Intrinsics.areEqual(jSONObject4.getString("hash"), str9)) {
                    if (z21) {
                        if (!ErrorCode$EnumUnboxingLocalUtility.m725m(file, str4)) {
                            Regex regex1113 = SessionLedger.HEX64;
                            if (!SessionLedger.isOemEngineOwned$default(SessionLedger.scanDiskFacts(file))) {
                                if (!SessionLedger.project(SessionLedger.scanDiskFacts(file), new LedgerQuery(null, null, 0, null, "", null, false, null, null, 4079)).hasEngineJournal) {
                                    file2 = new File(file, "engine-package.json");
                                    if (runtimePackage3.getProfile().getPublicOem()) {
                                        enginePackage = null;
                                    } else {
                                        enginePackage = null;
                                    }
                                    if (enginePackage != null) {
                                        enginePackageMatchingNextEnginePackage = matchingNextEnginePackage(enginePackage, runtimePackage3);
                                    } else {
                                        enginePackageMatchingNextEnginePackage = null;
                                    }
                                    if (enginePackage == null) {
                                    }
                                    zIsRegularFile = Files.isRegularFile(ErrorCode$EnumUnboxingLocalUtility.m(file, "package.ok"), LinkOption.NOFOLLOW_LINKS);
                                    if (enginePackageMatchingNextEnginePackage == null) {
                                        iterableMinus = EmptySet.INSTANCE;
                                    } else if (enginePackageMatchingNextEnginePackage.isRawZip()) {
                                        iterableMinus = EnginePackageKt.VIVO_RAW_ZIP_SIGNED_INPUTS;
                                    } else {
                                        iterableMinus = SetsKt.minus(SupportBundle.engineInputs);
                                    }
                                    if (enginePackageMatchingNextEnginePackage != null) {
                                        iterable = iterableMinus;
                                        jSONObject5 = jSONObject4;
                                        if (iterable instanceof Collection) {
                                            it7 = iterable.iterator();
                                            while (it7.hasNext()) {
                                                it8 = it7;
                                                if (Files.isRegularFile(ErrorCode$EnumUnboxingLocalUtility.m(file, (String) it7.next()), LinkOption.NOFOLLOW_LINKS)) {
                                                    z25 = true;
                                                    break;
                                                }
                                                it7 = it8;
                                            }
                                        } else {
                                            it7 = iterable.iterator();
                                            while (it7.hasNext()) {
                                                it8 = it7;
                                                if (Files.isRegularFile(ErrorCode$EnumUnboxingLocalUtility.m(file, (String) it7.next()), LinkOption.NOFOLLOW_LINKS)) {
                                                    z25 = true;
                                                    break;
                                                }
                                                it7 = it8;
                                            }
                                        }
                                    } else {
                                        jSONObject5 = jSONObject4;
                                    }
                                    if (enginePackageMatchingNextEnginePackage == null) {
                                        str10 = "hash";
                                        str11 = "session.json";
                                        runtimePackage = runtimePackage3;
                                        linkedHashMap = EmptyMap.INSTANCE;
                                    } else {
                                        str10 = "hash";
                                        str11 = "session.json";
                                        runtimePackage = runtimePackage3;
                                        linkedHashMap = EmptyMap.INSTANCE;
                                    }
                                    if (runtimePackage2 != null) {
                                        romSource3 = runtimePackage2.archive;
                                    } else {
                                        romSource3 = null;
                                    }
                                    zAreEqual = Intrinsics.areEqual(romSource4, romSource3);
                                    it4 = UnsignedKt.listOf((Object[]) new String[]{"session.plan", "session.sha", "resolved-session.json", "session-receipt.failure", "wipe.authorized", "dryrun.boot", "probe.boot", "identity.wire", "identity.sig", "identity.admitted", "factory.identity", "art-inspect.json", "ota.prepare.requested", "ota.prepare.ok", "ota.before.json", "ota.after.json", "prepare.apk", "prepare.apk.sha", "license.wire", "license.sig", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok", "worker.requested", "worker.failure", "worker.first-failure", "vivo.postfix.failed", "vivo.cn_camera.failed", "vivo.zalo_audio.failed", "vivo.device_notice.failed", "engine.step", "status.json"}).iterator();
                                    while (it4.hasNext()) {
                                        Files.deleteIfExists(new File(file, (String) it4.next()).toPath());
                                    }
                                    if (!zAreEqual) {
                                        Files.deleteIfExists(new File(file, "package.ok").toPath());
                                        Files.deleteIfExists(new File(file, "rom.uri").toPath());
                                    }
                                    if (enginePackage != null) {
                                        setBuilder = new SetBuilder();
                                        setBuilder.addAll(SupportBundle.engineInputs);
                                        itKeys = enginePackage.files.keys();
                                        itKeys.getClass();
                                        while (itKeys.hasNext()) {
                                            String next10 = itKeys.next();
                                            next10.getClass();
                                            setBuilder.add(enginePackage.stagedFileName$app(next10));
                                        }
                                        it6 = TuplesKt.build(setBuilder).iterator();
                                        while (((Table) it6).hasNext()) {
                                            Files.deleteIfExists(new File(file, (String) ((MapBuilder.KeysItr) it6).next()).toPath());
                                        }
                                        Files.deleteIfExists(file2.toPath());
                                        Files.deleteIfExists(new File(file, "package.ok").toPath());
                                        Files.deleteIfExists(new File(file, "rom.uri").toPath());
                                    }
                                    while (r0.hasNext()) {
                                        String str211119 = (String) entry.getKey();
                                        byte[] bArr10 = (byte[]) entry.getValue();
                                        SimUpgrade simUpgrade11116 = JobStore.Companion;
                                        File file1117 = new File(file, str211119);
                                        bArr10.getClass();
                                        SimUpgrade.atomic(file1117, bArr10);
                                    }
                                    if (enginePackageMatchingNextEnginePackage != null) {
                                        SimUpgrade simUpgrade11117 = JobStore.Companion;
                                        SimUpgrade.atomic(file2, Trace.encode(enginePackageMatchingNextEnginePackage.json));
                                    }
                                    if (runtimePackage.getProfile().getKeepLab()) {
                                        SimUpgrade simUpgrade11118 = JobStore.Companion;
                                        SimUpgrade.atomic(new File(file, "executor.protocol"), "2");
                                        File file1118 = new File(file, "effective-contract.json");
                                        String str316 = runtimePackage.getProfile().effectiveContract;
                                        str316.getClass();
                                        SimUpgrade.atomic(file1118, str316);
                                        File file1119 = new File(file, "effective-contract.sha");
                                        String str317 = runtimePackage.getProfile().effectiveContractHash;
                                        str317.getClass();
                                        SimUpgrade.atomic(file1119, str317);
                                        if (runtimePackage.getProfile().getPublicOem()) {
                                            SimUpgrade.atomic(new File(file, "users.profile.json"), runtimePackage.getProfile().raw);
                                        } else {
                                            SimUpgrade.atomic(new File(file, "users.profile.json"), runtimePackage.getProfile().raw);
                                        }
                                        it5 = UnsignedKt.listOf((Object[]) new String[]{"keep-canary.requested", "keep-canary.json"}).iterator();
                                        while (it5.hasNext()) {
                                            file3 = new File(file, (String) it5.next());
                                            if (Files.isRegularFile(file3.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                                                length = file3.length();
                                                if (1 > length) {
                                                }
                                            }
                                        }
                                    }
                                    SimUpgrade simUpgrade11119 = JobStore.Companion;
                                    File file11110 = new File(file, str11);
                                    String string10 = new JSONObject(jSONObject5.toString()).put(str10, runtimePackage.getProfile().hash).toString();
                                    string10.getClass();
                                    SimUpgrade.atomic(file11110, string10);
                                    SimUpgrade.atomic(new File(file, "profile.sha"), runtimePackage.getProfile().hash);
                                    if (zIsRegularFile) {
                                        if (enginePackageMatchingNextEnginePackage != null) {
                                            SimUpgrade.atomic(new File(file, "package.ok"), runtimePackage.getProfile().hash + "\n" + enginePackageMatchingNextEnginePackage.archive.hash + "\n" + enginePackageMatchingNextEnginePackage.approval);
                                        } else if (!runtimePackage.getProfile().getPublicOem()) {
                                            SimUpgrade.atomic(new File(file, "package.ok"), runtimePackage.getProfile().hash);
                                        }
                                    }
                                }
                            }
                        }
                        Util$$ExternalSyntheticLambda2.m(str5);
                        return null;
                    }
                    runtimePackage = runtimePackage3;
                    if (z19) {
                        if (z5) {
                            listListOf3 = SessionLedger.OEM_PRE_UPDATE_ABORT_STALE_MARKERS;
                        } else if (z20) {
                            listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "worker.first-failure", "vivo.postfix.failed", "vivo.cn_camera.failed", "vivo.zalo_audio.failed", "vivo.device_notice.failed", "engine.step", "status.json", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                        } else {
                            listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                        }
                        it3 = listListOf3.iterator();
                        while (it3.hasNext()) {
                            Files.deleteIfExists(new File(file, (String) it3.next()).toPath());
                        }
                        if (z5) {
                            Regex regex1114 = SessionLedger.HEX64;
                            SessionLedger.clearUnlockedWorkerLease(file);
                        }
                    } else {
                        if (z5) {
                            listListOf3 = SessionLedger.OEM_PRE_UPDATE_ABORT_STALE_MARKERS;
                        } else if (z20) {
                            listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "worker.first-failure", "vivo.postfix.failed", "vivo.cn_camera.failed", "vivo.zalo_audio.failed", "vivo.device_notice.failed", "engine.step", "status.json", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                        } else {
                            listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                        }
                        it3 = listListOf3.iterator();
                        while (it3.hasNext()) {
                            Files.deleteIfExists(new File(file, (String) it3.next()).toPath());
                        }
                        if (z5) {
                            Regex regex1115 = SessionLedger.HEX64;
                            SessionLedger.clearUnlockedWorkerLease(file);
                        }
                    }
                    SimUpgrade simUpgrade111110 = JobStore.Companion;
                    RuntimePackage runtimePackage13 = runtimePackage;
                    SimUpgrade.atomic(new File(file, str2), runtimePackage13.envelope);
                    return runtimePackage13.getProfile();
                }
            }
            Util$$ExternalSyntheticLambda2.m(str5);
            return null;
        }
        z9 = z7;
        if (runtimePackage2 != null) {
            str2 = "runtime-package.json";
            z12 = z8;
            long j14 = runtimePackage2.revision;
            z11 = z10;
            if (!Intrinsics.areEqual(runtimePackage2.channel, "ue")) {
            }
            if (runtimePackage2 == null) {
                z14 = false;
            } else {
                z14 = false;
            }
            if (z13) {
            }
            if (runtimePackage2 == null) {
                z16 = z13;
                z17 = false;
            } else {
                z16 = z13;
                z17 = false;
            }
            if (z5) {
                z18 = z17;
                z20 = z14;
                z19 = z15;
                z21 = false;
            } else {
                z18 = z17;
                z20 = z14;
                z19 = z15;
                z21 = false;
            }
            if (z9) {
            }
            if (z21) {
            }
            if (runtimePackage2 != null) {
                long j15 = runtimePackage2.revision;
                if (z18) {
                }
                if (!z9) {
                    return null;
                }
            }
            obj = Unit.INSTANCE;
            if (z9) {
                if (z24) {
                    return null;
                }
                return null;
            }
            if (runtimePackage3.getX10pmCompactRepair$app()) {
                if (z24) {
                    return null;
                }
                return null;
            }
            if (runtimePackage3.getX10pmSourceRepair$app()) {
                if (z24) {
                    return null;
                }
                return null;
            }
            if (!runtimePackage3.getX9GeometryRepair$app()) {
                if (z24) {
                    return null;
                }
                return null;
            }
            jSONObject2 = jSONObject;
            if (runtimePackage3.getX10GeometryRepair$app()) {
                if (z24) {
                    return null;
                }
                return null;
            }
            if (runtimePackage3.getInactivePreloaderRepair$app()) {
                if (!runtimePackage3.getSharedInactivePreloaderRepair$app()) {
                    HistoricalSessionPolicy historicalSessionPolicy10 = HistoricalSessionPolicy.INSTANCE;
                    name = file.getName();
                    name.getClass();
                    if (!HistoricalSessionPolicy.allowsLegacyUnsharedPreloaderRepair(name)) {
                        return null;
                    }
                }
                obj2 = obj;
                SimUpgrade.requirePreloadUpgradeReady$default(JobStore.Companion, file, true, 4);
                objCreateFailure2 = obj2;
                if (objCreateFailure2 instanceof Result.Failure) {
                    return null;
                }
                pathM = ErrorCode$EnumUnboxingLocalUtility.m(file, "preloader.requested");
                linkOption = LinkOption.NOFOLLOW_LINKS;
                if (Files.notExists(pathM, linkOption)) {
                    return null;
                }
                return null;
            }
            obj2 = obj;
            if (z21) {
                str5 = "Failed requirement.";
                str3 = "done";
                if (!Arrays.equals(runtimePackage3.getProfile().raw, romProfile2.raw)) {
                    Util$$ExternalSyntheticLambda2.m(str5);
                    return null;
                }
                if (runtimePackage2 != null) {
                    str6 = str;
                    if (Intrinsics.areEqual(str6, runtimePackage2.rootKind)) {
                        str4 = "write.started";
                        z22 = z23;
                        if (z22 == runtimePackage2.rootNeedsMemfd) {
                            if (Intrinsics.areEqual(romSource4, runtimePackage2.archive)) {
                                if (z19) {
                                    listListOf4 = UnsignedKt.listOf((Object[]) new String[]{"snapshot.pb", "bundle.json"});
                                    if (!listListOf4.isEmpty()) {
                                        it9 = listListOf4.iterator();
                                        while (it9.hasNext()) {
                                            str12 = (String) it9.next();
                                            it10 = it9;
                                            if (Arrays.equals(runtimePackage3.asset(str12), runtimePackage2.asset(str12))) {
                                                it9 = it10;
                                            }
                                        }
                                    }
                                } else {
                                    listListOf4 = UnsignedKt.listOf((Object[]) new String[]{"snapshot.pb", "bundle.json"});
                                    if (!listListOf4.isEmpty()) {
                                        it9 = listListOf4.iterator();
                                        while (it9.hasNext()) {
                                            str12 = (String) it9.next();
                                            it10 = it9;
                                            if (Arrays.equals(runtimePackage3.asset(str12), runtimePackage2.asset(str12))) {
                                                it9 = it10;
                                            }
                                        }
                                    }
                                }
                            }
                            Util$$ExternalSyntheticLambda2.m(str5);
                            return null;
                        }
                    }
                    Util$$ExternalSyntheticLambda2.m(str5);
                    return null;
                }
                str6 = str;
                str4 = "write.started";
                str16 = str16;
                z22 = z23;
            } else {
                str3 = "done";
                str4 = "write.started";
                str5 = "Failed requirement.";
                str16 = str16;
                z22 = z23;
                str6 = str;
                if (runtimePackage2 == null) {
                    Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
                    return null;
                }
                if (!Intrinsics.areEqual(romSource4, runtimePackage2.archive)) {
                    Util$$ExternalSyntheticLambda2.m(str5);
                    return null;
                }
            }
            if (runtimePackage2 != null) {
                if (function1 == null) {
                    return null;
                }
                if (!romProfile2.userspaceCow) {
                    jSONObjectOptJSONObject = jSONObject2.optJSONObject("helperRepair");
                    if (jSONObjectOptJSONObject != null) {
                        strOptString = jSONObjectOptJSONObject.optString("mode");
                    } else {
                        strOptString = null;
                    }
                    if (Intrinsics.areEqual(strOptString, "physical-write-access-v1")) {
                    }
                    Util$$ExternalSyntheticLambda2.m(str5);
                    return null;
                }
                if (Intrinsics.areEqual(str6, PayloadRegistry.kinds.get(str14))) {
                    if (runtimePackage2 != null) {
                        romSource2 = romSource;
                    } else {
                        romSource2 = romSource;
                    }
                    if (!Intrinsics.areEqual(romSource4, romSource2)) {
                        Util$$ExternalSyntheticLambda2.m(str5);
                        return null;
                    }
                    jSONObject3 = new JSONObject(new String((byte[]) function1.invoke(str13 + "/assets.json"), Charsets.UTF_8));
                    if (jSONObject3.length() == runtimePackage3.getFlags().length()) {
                        Iterator<String> itKeys19 = jSONObject3.keys();
                        itKeys19.getClass();
                        it = ((ConstrainedOnceSequence) SequencesKt.asSequence(itKeys19)).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                String str2111110 = (String) it.next();
                                if (!z9) {
                                }
                                jSONObject3 = jSONObject3;
                            } else {
                                listListOf = UnsignedKt.listOf((Object[]) new String[]{"snapshot.pb", "bundle.json"});
                                if (!listListOf.isEmpty()) {
                                    while (r0.hasNext()) {
                                        bArrAsset = runtimePackage3.asset(str23);
                                        if (Intrinsics.areEqual(str23, "bundle.json")) {
                                            bArr = romProfile2.archiveManifest;
                                        } else {
                                            bArr = (byte[]) function1.invoke(str13 + "/" + str23);
                                        }
                                        if (!Arrays.equals(bArrAsset, bArr)) {
                                            Util$$ExternalSyntheticLambda2.m(str5);
                                            return null;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    Util$$ExternalSyntheticLambda2.m(str5);
                    return null;
                }
                Util$$ExternalSyntheticLambda2.m(str5);
                return null;
            }
            if (function1 == null) {
                return null;
            }
            if (!romProfile2.userspaceCow) {
                jSONObjectOptJSONObject = jSONObject2.optJSONObject("helperRepair");
                if (jSONObjectOptJSONObject != null) {
                    strOptString = jSONObjectOptJSONObject.optString("mode");
                } else {
                    strOptString = null;
                }
                if (Intrinsics.areEqual(strOptString, "physical-write-access-v1")) {
                }
                Util$$ExternalSyntheticLambda2.m(str5);
                return null;
            }
            if (Intrinsics.areEqual(str6, PayloadRegistry.kinds.get(str14))) {
                if (runtimePackage2 != null) {
                    romSource2 = romSource;
                } else {
                    romSource2 = romSource;
                }
                if (!Intrinsics.areEqual(romSource4, romSource2)) {
                    Util$$ExternalSyntheticLambda2.m(str5);
                    return null;
                }
                jSONObject3 = new JSONObject(new String((byte[]) function1.invoke(str13 + "/assets.json"), Charsets.UTF_8));
                if (jSONObject3.length() == runtimePackage3.getFlags().length()) {
                    Iterator<String> itKeys110 = jSONObject3.keys();
                    itKeys110.getClass();
                    it = ((ConstrainedOnceSequence) SequencesKt.asSequence(itKeys110)).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            String str2111111 = (String) it.next();
                            if (!z9) {
                            }
                            jSONObject3 = jSONObject3;
                        } else {
                            listListOf = UnsignedKt.listOf((Object[]) new String[]{"snapshot.pb", "bundle.json"});
                            if (!listListOf.isEmpty()) {
                                while (r0.hasNext()) {
                                    bArrAsset = runtimePackage3.asset(str23);
                                    if (Intrinsics.areEqual(str23, "bundle.json")) {
                                        bArr = romProfile2.archiveManifest;
                                    } else {
                                        bArr = (byte[]) function1.invoke(str13 + "/" + str23);
                                    }
                                    if (!Arrays.equals(bArrAsset, bArr)) {
                                        Util$$ExternalSyntheticLambda2.m(str5);
                                        return null;
                                    }
                                }
                            }
                        }
                    }
                }
                Util$$ExternalSyntheticLambda2.m(str5);
                return null;
            }
            Util$$ExternalSyntheticLambda2.m(str5);
            return null;
            str7 = runtimePackage3.targetPreloaderHash;
            if (runtimePackage2 != null) {
                str8 = runtimePackage2.targetPreloaderHash;
            } else {
                str8 = null;
            }
            if (!Intrinsics.areEqual(str7, str8)) {
                SimUpgrade.requirePreloadUpgradeReady$default(JobStore.Companion, file, true, 4);
                objCreateFailure = obj2;
                if (objCreateFailure instanceof Result.Failure) {
                    return null;
                }
                listListOf2 = UnsignedKt.listOf((Object[]) new String[]{"preloader.requested", "preloader.done", "preloader.kept"});
                if (!listListOf2.isEmpty()) {
                    it2 = listListOf2.iterator();
                    while (it2.hasNext()) {
                        if (!Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file, (String) it2.next()), LinkOption.NOFOLLOW_LINKS)) {
                            return null;
                        }
                    }
                }
            }
            String str2111112 = "session.json";
            jSONObject4 = new JSONObject(FilesKt.readText(new File(file, "session.json"), Charsets.UTF_8));
            if (Intrinsics.areEqual(jSONObject4.getString("id"), file.getName())) {
                String str2111113 = "hash";
                str9 = str16;
                if (Intrinsics.areEqual(jSONObject4.getString("hash"), str9)) {
                    if (z21) {
                        if (!ErrorCode$EnumUnboxingLocalUtility.m725m(file, str4)) {
                            Regex regex1116 = SessionLedger.HEX64;
                            if (!SessionLedger.isOemEngineOwned$default(SessionLedger.scanDiskFacts(file))) {
                                if (!SessionLedger.project(SessionLedger.scanDiskFacts(file), new LedgerQuery(null, null, 0, null, "", null, false, null, null, 4079)).hasEngineJournal) {
                                    file2 = new File(file, "engine-package.json");
                                    if (runtimePackage3.getProfile().getPublicOem()) {
                                        enginePackage = null;
                                    } else {
                                        enginePackage = null;
                                    }
                                    if (enginePackage != null) {
                                        enginePackageMatchingNextEnginePackage = matchingNextEnginePackage(enginePackage, runtimePackage3);
                                    } else {
                                        enginePackageMatchingNextEnginePackage = null;
                                    }
                                    if (enginePackage == null) {
                                    }
                                    zIsRegularFile = Files.isRegularFile(ErrorCode$EnumUnboxingLocalUtility.m(file, "package.ok"), LinkOption.NOFOLLOW_LINKS);
                                    if (enginePackageMatchingNextEnginePackage == null) {
                                        iterableMinus = EmptySet.INSTANCE;
                                    } else if (enginePackageMatchingNextEnginePackage.isRawZip()) {
                                        iterableMinus = EnginePackageKt.VIVO_RAW_ZIP_SIGNED_INPUTS;
                                    } else {
                                        iterableMinus = SetsKt.minus(SupportBundle.engineInputs);
                                    }
                                    if (enginePackageMatchingNextEnginePackage != null) {
                                        iterable = iterableMinus;
                                        jSONObject5 = jSONObject4;
                                        if (iterable instanceof Collection) {
                                            it7 = iterable.iterator();
                                            while (it7.hasNext()) {
                                                it8 = it7;
                                                if (Files.isRegularFile(ErrorCode$EnumUnboxingLocalUtility.m(file, (String) it7.next()), LinkOption.NOFOLLOW_LINKS)) {
                                                    z25 = true;
                                                    break;
                                                }
                                                it7 = it8;
                                            }
                                        } else {
                                            it7 = iterable.iterator();
                                            while (it7.hasNext()) {
                                                it8 = it7;
                                                if (Files.isRegularFile(ErrorCode$EnumUnboxingLocalUtility.m(file, (String) it7.next()), LinkOption.NOFOLLOW_LINKS)) {
                                                    z25 = true;
                                                    break;
                                                }
                                                it7 = it8;
                                            }
                                        }
                                    } else {
                                        jSONObject5 = jSONObject4;
                                    }
                                    if (enginePackageMatchingNextEnginePackage == null) {
                                        str10 = "hash";
                                        str11 = "session.json";
                                        runtimePackage = runtimePackage3;
                                        linkedHashMap = EmptyMap.INSTANCE;
                                    } else {
                                        str10 = "hash";
                                        str11 = "session.json";
                                        runtimePackage = runtimePackage3;
                                        linkedHashMap = EmptyMap.INSTANCE;
                                    }
                                    if (runtimePackage2 != null) {
                                        romSource3 = runtimePackage2.archive;
                                    } else {
                                        romSource3 = null;
                                    }
                                    zAreEqual = Intrinsics.areEqual(romSource4, romSource3);
                                    it4 = UnsignedKt.listOf((Object[]) new String[]{"session.plan", "session.sha", "resolved-session.json", "session-receipt.failure", "wipe.authorized", "dryrun.boot", "probe.boot", "identity.wire", "identity.sig", "identity.admitted", "factory.identity", "art-inspect.json", "ota.prepare.requested", "ota.prepare.ok", "ota.before.json", "ota.after.json", "prepare.apk", "prepare.apk.sha", "license.wire", "license.sig", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok", "worker.requested", "worker.failure", "worker.first-failure", "vivo.postfix.failed", "vivo.cn_camera.failed", "vivo.zalo_audio.failed", "vivo.device_notice.failed", "engine.step", "status.json"}).iterator();
                                    while (it4.hasNext()) {
                                        Files.deleteIfExists(new File(file, (String) it4.next()).toPath());
                                    }
                                    if (!zAreEqual) {
                                        Files.deleteIfExists(new File(file, "package.ok").toPath());
                                        Files.deleteIfExists(new File(file, "rom.uri").toPath());
                                    }
                                    if (enginePackage != null) {
                                        setBuilder = new SetBuilder();
                                        setBuilder.addAll(SupportBundle.engineInputs);
                                        itKeys = enginePackage.files.keys();
                                        itKeys.getClass();
                                        while (itKeys.hasNext()) {
                                            String next11 = itKeys.next();
                                            next11.getClass();
                                            setBuilder.add(enginePackage.stagedFileName$app(next11));
                                        }
                                        it6 = TuplesKt.build(setBuilder).iterator();
                                        while (((Table) it6).hasNext()) {
                                            Files.deleteIfExists(new File(file, (String) ((MapBuilder.KeysItr) it6).next()).toPath());
                                        }
                                        Files.deleteIfExists(file2.toPath());
                                        Files.deleteIfExists(new File(file, "package.ok").toPath());
                                        Files.deleteIfExists(new File(file, "rom.uri").toPath());
                                    }
                                    while (r0.hasNext()) {
                                        String str2111114 = (String) entry.getKey();
                                        byte[] bArr11 = (byte[]) entry.getValue();
                                        SimUpgrade simUpgrade111111 = JobStore.Companion;
                                        File file11111 = new File(file, str2111114);
                                        bArr11.getClass();
                                        SimUpgrade.atomic(file11111, bArr11);
                                    }
                                    if (enginePackageMatchingNextEnginePackage != null) {
                                        SimUpgrade simUpgrade111112 = JobStore.Companion;
                                        SimUpgrade.atomic(file2, Trace.encode(enginePackageMatchingNextEnginePackage.json));
                                    }
                                    if (runtimePackage.getProfile().getKeepLab()) {
                                        SimUpgrade simUpgrade111113 = JobStore.Companion;
                                        SimUpgrade.atomic(new File(file, "executor.protocol"), "2");
                                        File file11112 = new File(file, "effective-contract.json");
                                        String str318 = runtimePackage.getProfile().effectiveContract;
                                        str318.getClass();
                                        SimUpgrade.atomic(file11112, str318);
                                        File file11113 = new File(file, "effective-contract.sha");
                                        String str319 = runtimePackage.getProfile().effectiveContractHash;
                                        str319.getClass();
                                        SimUpgrade.atomic(file11113, str319);
                                        if (runtimePackage.getProfile().getPublicOem()) {
                                            SimUpgrade.atomic(new File(file, "users.profile.json"), runtimePackage.getProfile().raw);
                                        } else {
                                            SimUpgrade.atomic(new File(file, "users.profile.json"), runtimePackage.getProfile().raw);
                                        }
                                        it5 = UnsignedKt.listOf((Object[]) new String[]{"keep-canary.requested", "keep-canary.json"}).iterator();
                                        while (it5.hasNext()) {
                                            file3 = new File(file, (String) it5.next());
                                            if (Files.isRegularFile(file3.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                                                length = file3.length();
                                                if (1 > length) {
                                                }
                                            }
                                        }
                                    }
                                    SimUpgrade simUpgrade111114 = JobStore.Companion;
                                    File file11114 = new File(file, str11);
                                    String string11 = new JSONObject(jSONObject5.toString()).put(str10, runtimePackage.getProfile().hash).toString();
                                    string11.getClass();
                                    SimUpgrade.atomic(file11114, string11);
                                    SimUpgrade.atomic(new File(file, "profile.sha"), runtimePackage.getProfile().hash);
                                    if (zIsRegularFile) {
                                        if (enginePackageMatchingNextEnginePackage != null) {
                                            SimUpgrade.atomic(new File(file, "package.ok"), runtimePackage.getProfile().hash + "\n" + enginePackageMatchingNextEnginePackage.archive.hash + "\n" + enginePackageMatchingNextEnginePackage.approval);
                                        } else if (!runtimePackage.getProfile().getPublicOem()) {
                                            SimUpgrade.atomic(new File(file, "package.ok"), runtimePackage.getProfile().hash);
                                        }
                                    }
                                }
                            }
                        }
                        Util$$ExternalSyntheticLambda2.m(str5);
                        return null;
                    }
                    runtimePackage = runtimePackage3;
                    if (z19) {
                        if (z5) {
                            listListOf3 = SessionLedger.OEM_PRE_UPDATE_ABORT_STALE_MARKERS;
                        } else if (z20) {
                            listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "worker.first-failure", "vivo.postfix.failed", "vivo.cn_camera.failed", "vivo.zalo_audio.failed", "vivo.device_notice.failed", "engine.step", "status.json", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                        } else {
                            listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                        }
                        it3 = listListOf3.iterator();
                        while (it3.hasNext()) {
                            Files.deleteIfExists(new File(file, (String) it3.next()).toPath());
                        }
                        if (z5) {
                            Regex regex1117 = SessionLedger.HEX64;
                            SessionLedger.clearUnlockedWorkerLease(file);
                        }
                    } else {
                        if (z5) {
                            listListOf3 = SessionLedger.OEM_PRE_UPDATE_ABORT_STALE_MARKERS;
                        } else if (z20) {
                            listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "worker.first-failure", "vivo.postfix.failed", "vivo.cn_camera.failed", "vivo.zalo_audio.failed", "vivo.device_notice.failed", "engine.step", "status.json", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                        } else {
                            listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                        }
                        it3 = listListOf3.iterator();
                        while (it3.hasNext()) {
                            Files.deleteIfExists(new File(file, (String) it3.next()).toPath());
                        }
                        if (z5) {
                            Regex regex1118 = SessionLedger.HEX64;
                            SessionLedger.clearUnlockedWorkerLease(file);
                        }
                    }
                    SimUpgrade simUpgrade111115 = JobStore.Companion;
                    RuntimePackage runtimePackage14 = runtimePackage;
                    SimUpgrade.atomic(new File(file, str2), runtimePackage14.envelope);
                    return runtimePackage14.getProfile();
                }
            }
            Util$$ExternalSyntheticLambda2.m(str5);
            return null;
        }
        z11 = z10;
        str2 = "runtime-package.json";
        z12 = z8;
        z13 = false;
        if (runtimePackage2 == null) {
            z14 = false;
        } else {
            z14 = false;
        }
        if (z13) {
        }
        if (runtimePackage2 == null) {
            z16 = z13;
            z17 = false;
        } else {
            z16 = z13;
            z17 = false;
        }
        if (z5) {
            z18 = z17;
            z20 = z14;
            z19 = z15;
            z21 = false;
        } else {
            z18 = z17;
            z20 = z14;
            z19 = z15;
            z21 = false;
        }
        if (z9) {
        }
        if (z21) {
        }
        if (runtimePackage2 != null) {
            long j16 = runtimePackage2.revision;
            if (z18) {
            }
            if (!z9) {
                return null;
            }
        }
        obj = Unit.INSTANCE;
        if (z9) {
            if (z24) {
                return null;
            }
            return null;
        }
        if (runtimePackage3.getX10pmCompactRepair$app()) {
            if (z24) {
                return null;
            }
            return null;
        }
        if (runtimePackage3.getX10pmSourceRepair$app()) {
            if (z24) {
                return null;
            }
            return null;
        }
        if (!runtimePackage3.getX9GeometryRepair$app()) {
            if (z24) {
                return null;
            }
            return null;
        }
        jSONObject2 = jSONObject;
        if (runtimePackage3.getX10GeometryRepair$app()) {
            if (z24) {
                return null;
            }
            return null;
        }
        if (runtimePackage3.getInactivePreloaderRepair$app()) {
            if (!runtimePackage3.getSharedInactivePreloaderRepair$app()) {
                HistoricalSessionPolicy historicalSessionPolicy11 = HistoricalSessionPolicy.INSTANCE;
                name = file.getName();
                name.getClass();
                if (!HistoricalSessionPolicy.allowsLegacyUnsharedPreloaderRepair(name)) {
                    return null;
                }
            }
            obj2 = obj;
            SimUpgrade.requirePreloadUpgradeReady$default(JobStore.Companion, file, true, 4);
            objCreateFailure2 = obj2;
            if (objCreateFailure2 instanceof Result.Failure) {
                return null;
            }
            pathM = ErrorCode$EnumUnboxingLocalUtility.m(file, "preloader.requested");
            linkOption = LinkOption.NOFOLLOW_LINKS;
            if (Files.notExists(pathM, linkOption)) {
                return null;
            }
            return null;
        }
        obj2 = obj;
        if (z21) {
            str5 = "Failed requirement.";
            str3 = "done";
            if (!Arrays.equals(runtimePackage3.getProfile().raw, romProfile2.raw)) {
                Util$$ExternalSyntheticLambda2.m(str5);
                return null;
            }
            if (runtimePackage2 != null) {
                str6 = str;
                if (Intrinsics.areEqual(str6, runtimePackage2.rootKind)) {
                    str4 = "write.started";
                    z22 = z23;
                    if (z22 == runtimePackage2.rootNeedsMemfd) {
                        if (Intrinsics.areEqual(romSource4, runtimePackage2.archive)) {
                            if (z19) {
                                listListOf4 = UnsignedKt.listOf((Object[]) new String[]{"snapshot.pb", "bundle.json"});
                                if (!listListOf4.isEmpty()) {
                                    it9 = listListOf4.iterator();
                                    while (it9.hasNext()) {
                                        str12 = (String) it9.next();
                                        it10 = it9;
                                        if (Arrays.equals(runtimePackage3.asset(str12), runtimePackage2.asset(str12))) {
                                            it9 = it10;
                                        }
                                    }
                                }
                            } else {
                                listListOf4 = UnsignedKt.listOf((Object[]) new String[]{"snapshot.pb", "bundle.json"});
                                if (!listListOf4.isEmpty()) {
                                    it9 = listListOf4.iterator();
                                    while (it9.hasNext()) {
                                        str12 = (String) it9.next();
                                        it10 = it9;
                                        if (Arrays.equals(runtimePackage3.asset(str12), runtimePackage2.asset(str12))) {
                                            it9 = it10;
                                        }
                                    }
                                }
                            }
                        }
                        Util$$ExternalSyntheticLambda2.m(str5);
                        return null;
                    }
                }
                Util$$ExternalSyntheticLambda2.m(str5);
                return null;
            }
            str6 = str;
            str4 = "write.started";
            str16 = str16;
            z22 = z23;
        } else {
            str3 = "done";
            str4 = "write.started";
            str5 = "Failed requirement.";
            str16 = str16;
            z22 = z23;
            str6 = str;
            if (runtimePackage2 == null) {
                Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
                return null;
            }
            if (!Intrinsics.areEqual(romSource4, runtimePackage2.archive)) {
                Util$$ExternalSyntheticLambda2.m(str5);
                return null;
            }
        }
        if (runtimePackage2 != null) {
            if (function1 == null) {
                return null;
            }
            if (!romProfile2.userspaceCow) {
                jSONObjectOptJSONObject = jSONObject2.optJSONObject("helperRepair");
                if (jSONObjectOptJSONObject != null) {
                    strOptString = jSONObjectOptJSONObject.optString("mode");
                } else {
                    strOptString = null;
                }
                if (Intrinsics.areEqual(strOptString, "physical-write-access-v1")) {
                }
                Util$$ExternalSyntheticLambda2.m(str5);
                return null;
            }
            if (Intrinsics.areEqual(str6, PayloadRegistry.kinds.get(str14))) {
                if (runtimePackage2 != null) {
                    romSource2 = romSource;
                } else {
                    romSource2 = romSource;
                }
                if (!Intrinsics.areEqual(romSource4, romSource2)) {
                    Util$$ExternalSyntheticLambda2.m(str5);
                    return null;
                }
                jSONObject3 = new JSONObject(new String((byte[]) function1.invoke(str13 + "/assets.json"), Charsets.UTF_8));
                if (jSONObject3.length() == runtimePackage3.getFlags().length()) {
                    Iterator<String> itKeys111 = jSONObject3.keys();
                    itKeys111.getClass();
                    it = ((ConstrainedOnceSequence) SequencesKt.asSequence(itKeys111)).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            String str2111115 = (String) it.next();
                            if (!z9) {
                            }
                            jSONObject3 = jSONObject3;
                        } else {
                            listListOf = UnsignedKt.listOf((Object[]) new String[]{"snapshot.pb", "bundle.json"});
                            if (!listListOf.isEmpty()) {
                                while (r0.hasNext()) {
                                    bArrAsset = runtimePackage3.asset(str23);
                                    if (Intrinsics.areEqual(str23, "bundle.json")) {
                                        bArr = romProfile2.archiveManifest;
                                    } else {
                                        bArr = (byte[]) function1.invoke(str13 + "/" + str23);
                                    }
                                    if (!Arrays.equals(bArrAsset, bArr)) {
                                        Util$$ExternalSyntheticLambda2.m(str5);
                                        return null;
                                    }
                                }
                            }
                        }
                    }
                }
                Util$$ExternalSyntheticLambda2.m(str5);
                return null;
            }
            Util$$ExternalSyntheticLambda2.m(str5);
            return null;
        }
        if (function1 == null) {
            return null;
        }
        if (!romProfile2.userspaceCow) {
            jSONObjectOptJSONObject = jSONObject2.optJSONObject("helperRepair");
            if (jSONObjectOptJSONObject != null) {
                strOptString = jSONObjectOptJSONObject.optString("mode");
            } else {
                strOptString = null;
            }
            if (Intrinsics.areEqual(strOptString, "physical-write-access-v1")) {
            }
            Util$$ExternalSyntheticLambda2.m(str5);
            return null;
        }
        if (Intrinsics.areEqual(str6, PayloadRegistry.kinds.get(str14))) {
            if (runtimePackage2 != null) {
                romSource2 = romSource;
            } else {
                romSource2 = romSource;
            }
            if (!Intrinsics.areEqual(romSource4, romSource2)) {
                Util$$ExternalSyntheticLambda2.m(str5);
                return null;
            }
            jSONObject3 = new JSONObject(new String((byte[]) function1.invoke(str13 + "/assets.json"), Charsets.UTF_8));
            if (jSONObject3.length() == runtimePackage3.getFlags().length()) {
                Iterator<String> itKeys112 = jSONObject3.keys();
                itKeys112.getClass();
                it = ((ConstrainedOnceSequence) SequencesKt.asSequence(itKeys112)).iterator();
                while (true) {
                    if (it.hasNext()) {
                        String str2111116 = (String) it.next();
                        if (!z9) {
                        }
                        jSONObject3 = jSONObject3;
                    } else {
                        listListOf = UnsignedKt.listOf((Object[]) new String[]{"snapshot.pb", "bundle.json"});
                        if (!listListOf.isEmpty()) {
                            while (r0.hasNext()) {
                                bArrAsset = runtimePackage3.asset(str23);
                                if (Intrinsics.areEqual(str23, "bundle.json")) {
                                    bArr = romProfile2.archiveManifest;
                                } else {
                                    bArr = (byte[]) function1.invoke(str13 + "/" + str23);
                                }
                                if (!Arrays.equals(bArrAsset, bArr)) {
                                    Util$$ExternalSyntheticLambda2.m(str5);
                                    return null;
                                }
                            }
                        }
                    }
                }
            }
            Util$$ExternalSyntheticLambda2.m(str5);
            return null;
        }
        Util$$ExternalSyntheticLambda2.m(str5);
        return null;
        str7 = runtimePackage3.targetPreloaderHash;
        if (runtimePackage2 != null) {
            str8 = runtimePackage2.targetPreloaderHash;
        } else {
            str8 = null;
        }
        if (!Intrinsics.areEqual(str7, str8)) {
            SimUpgrade.requirePreloadUpgradeReady$default(JobStore.Companion, file, true, 4);
            objCreateFailure = obj2;
            if (objCreateFailure instanceof Result.Failure) {
                return null;
            }
            listListOf2 = UnsignedKt.listOf((Object[]) new String[]{"preloader.requested", "preloader.done", "preloader.kept"});
            if (!listListOf2.isEmpty()) {
                it2 = listListOf2.iterator();
                while (it2.hasNext()) {
                    if (!Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file, (String) it2.next()), LinkOption.NOFOLLOW_LINKS)) {
                        return null;
                    }
                }
            }
        }
        String str2111117 = "session.json";
        jSONObject4 = new JSONObject(FilesKt.readText(new File(file, "session.json"), Charsets.UTF_8));
        if (Intrinsics.areEqual(jSONObject4.getString("id"), file.getName())) {
            String str2111118 = "hash";
            str9 = str16;
            if (Intrinsics.areEqual(jSONObject4.getString("hash"), str9)) {
                if (z21) {
                    if (!ErrorCode$EnumUnboxingLocalUtility.m725m(file, str4)) {
                        Regex regex1119 = SessionLedger.HEX64;
                        if (!SessionLedger.isOemEngineOwned$default(SessionLedger.scanDiskFacts(file))) {
                            if (!SessionLedger.project(SessionLedger.scanDiskFacts(file), new LedgerQuery(null, null, 0, null, "", null, false, null, null, 4079)).hasEngineJournal) {
                                file2 = new File(file, "engine-package.json");
                                if (runtimePackage3.getProfile().getPublicOem()) {
                                    enginePackage = null;
                                } else {
                                    enginePackage = null;
                                }
                                if (enginePackage != null) {
                                    enginePackageMatchingNextEnginePackage = matchingNextEnginePackage(enginePackage, runtimePackage3);
                                } else {
                                    enginePackageMatchingNextEnginePackage = null;
                                }
                                if (enginePackage == null) {
                                }
                                zIsRegularFile = Files.isRegularFile(ErrorCode$EnumUnboxingLocalUtility.m(file, "package.ok"), LinkOption.NOFOLLOW_LINKS);
                                if (enginePackageMatchingNextEnginePackage == null) {
                                    iterableMinus = EmptySet.INSTANCE;
                                } else if (enginePackageMatchingNextEnginePackage.isRawZip()) {
                                    iterableMinus = EnginePackageKt.VIVO_RAW_ZIP_SIGNED_INPUTS;
                                } else {
                                    iterableMinus = SetsKt.minus(SupportBundle.engineInputs);
                                }
                                if (enginePackageMatchingNextEnginePackage != null) {
                                    iterable = iterableMinus;
                                    jSONObject5 = jSONObject4;
                                    if (iterable instanceof Collection) {
                                        it7 = iterable.iterator();
                                        while (it7.hasNext()) {
                                            it8 = it7;
                                            if (Files.isRegularFile(ErrorCode$EnumUnboxingLocalUtility.m(file, (String) it7.next()), LinkOption.NOFOLLOW_LINKS)) {
                                                z25 = true;
                                                break;
                                            }
                                            it7 = it8;
                                        }
                                    } else {
                                        it7 = iterable.iterator();
                                        while (it7.hasNext()) {
                                            it8 = it7;
                                            if (Files.isRegularFile(ErrorCode$EnumUnboxingLocalUtility.m(file, (String) it7.next()), LinkOption.NOFOLLOW_LINKS)) {
                                                z25 = true;
                                                break;
                                            }
                                            it7 = it8;
                                        }
                                    }
                                } else {
                                    jSONObject5 = jSONObject4;
                                }
                                if (enginePackageMatchingNextEnginePackage == null) {
                                    str10 = "hash";
                                    str11 = "session.json";
                                    runtimePackage = runtimePackage3;
                                    linkedHashMap = EmptyMap.INSTANCE;
                                } else {
                                    str10 = "hash";
                                    str11 = "session.json";
                                    runtimePackage = runtimePackage3;
                                    linkedHashMap = EmptyMap.INSTANCE;
                                }
                                if (runtimePackage2 != null) {
                                    romSource3 = runtimePackage2.archive;
                                } else {
                                    romSource3 = null;
                                }
                                zAreEqual = Intrinsics.areEqual(romSource4, romSource3);
                                it4 = UnsignedKt.listOf((Object[]) new String[]{"session.plan", "session.sha", "resolved-session.json", "session-receipt.failure", "wipe.authorized", "dryrun.boot", "probe.boot", "identity.wire", "identity.sig", "identity.admitted", "factory.identity", "art-inspect.json", "ota.prepare.requested", "ota.prepare.ok", "ota.before.json", "ota.after.json", "prepare.apk", "prepare.apk.sha", "license.wire", "license.sig", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok", "worker.requested", "worker.failure", "worker.first-failure", "vivo.postfix.failed", "vivo.cn_camera.failed", "vivo.zalo_audio.failed", "vivo.device_notice.failed", "engine.step", "status.json"}).iterator();
                                while (it4.hasNext()) {
                                    Files.deleteIfExists(new File(file, (String) it4.next()).toPath());
                                }
                                if (!zAreEqual) {
                                    Files.deleteIfExists(new File(file, "package.ok").toPath());
                                    Files.deleteIfExists(new File(file, "rom.uri").toPath());
                                }
                                if (enginePackage != null) {
                                    setBuilder = new SetBuilder();
                                    setBuilder.addAll(SupportBundle.engineInputs);
                                    itKeys = enginePackage.files.keys();
                                    itKeys.getClass();
                                    while (itKeys.hasNext()) {
                                        String next12 = itKeys.next();
                                        next12.getClass();
                                        setBuilder.add(enginePackage.stagedFileName$app(next12));
                                    }
                                    it6 = TuplesKt.build(setBuilder).iterator();
                                    while (((Table) it6).hasNext()) {
                                        Files.deleteIfExists(new File(file, (String) ((MapBuilder.KeysItr) it6).next()).toPath());
                                    }
                                    Files.deleteIfExists(file2.toPath());
                                    Files.deleteIfExists(new File(file, "package.ok").toPath());
                                    Files.deleteIfExists(new File(file, "rom.uri").toPath());
                                }
                                while (r0.hasNext()) {
                                    String str2111119 = (String) entry.getKey();
                                    byte[] bArr12 = (byte[]) entry.getValue();
                                    SimUpgrade simUpgrade111116 = JobStore.Companion;
                                    File file11115 = new File(file, str2111119);
                                    bArr12.getClass();
                                    SimUpgrade.atomic(file11115, bArr12);
                                }
                                if (enginePackageMatchingNextEnginePackage != null) {
                                    SimUpgrade simUpgrade111117 = JobStore.Companion;
                                    SimUpgrade.atomic(file2, Trace.encode(enginePackageMatchingNextEnginePackage.json));
                                }
                                if (runtimePackage.getProfile().getKeepLab()) {
                                    SimUpgrade simUpgrade111118 = JobStore.Companion;
                                    SimUpgrade.atomic(new File(file, "executor.protocol"), "2");
                                    File file11116 = new File(file, "effective-contract.json");
                                    String str3110 = runtimePackage.getProfile().effectiveContract;
                                    str3110.getClass();
                                    SimUpgrade.atomic(file11116, str3110);
                                    File file11117 = new File(file, "effective-contract.sha");
                                    String str3111 = runtimePackage.getProfile().effectiveContractHash;
                                    str3111.getClass();
                                    SimUpgrade.atomic(file11117, str3111);
                                    if (runtimePackage.getProfile().getPublicOem()) {
                                        SimUpgrade.atomic(new File(file, "users.profile.json"), runtimePackage.getProfile().raw);
                                    } else {
                                        SimUpgrade.atomic(new File(file, "users.profile.json"), runtimePackage.getProfile().raw);
                                    }
                                    it5 = UnsignedKt.listOf((Object[]) new String[]{"keep-canary.requested", "keep-canary.json"}).iterator();
                                    while (it5.hasNext()) {
                                        file3 = new File(file, (String) it5.next());
                                        if (Files.isRegularFile(file3.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                                            length = file3.length();
                                            if (1 > length) {
                                            }
                                        }
                                    }
                                }
                                SimUpgrade simUpgrade111119 = JobStore.Companion;
                                File file11118 = new File(file, str11);
                                String string12 = new JSONObject(jSONObject5.toString()).put(str10, runtimePackage.getProfile().hash).toString();
                                string12.getClass();
                                SimUpgrade.atomic(file11118, string12);
                                SimUpgrade.atomic(new File(file, "profile.sha"), runtimePackage.getProfile().hash);
                                if (zIsRegularFile) {
                                    if (enginePackageMatchingNextEnginePackage != null) {
                                        SimUpgrade.atomic(new File(file, "package.ok"), runtimePackage.getProfile().hash + "\n" + enginePackageMatchingNextEnginePackage.archive.hash + "\n" + enginePackageMatchingNextEnginePackage.approval);
                                    } else if (!runtimePackage.getProfile().getPublicOem()) {
                                        SimUpgrade.atomic(new File(file, "package.ok"), runtimePackage.getProfile().hash);
                                    }
                                }
                            }
                        }
                    }
                    Util$$ExternalSyntheticLambda2.m(str5);
                    return null;
                }
                runtimePackage = runtimePackage3;
                if (z19) {
                    if (z5) {
                        listListOf3 = SessionLedger.OEM_PRE_UPDATE_ABORT_STALE_MARKERS;
                    } else if (z20) {
                        listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "worker.first-failure", "vivo.postfix.failed", "vivo.cn_camera.failed", "vivo.zalo_audio.failed", "vivo.device_notice.failed", "engine.step", "status.json", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                    } else {
                        listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                    }
                    it3 = listListOf3.iterator();
                    while (it3.hasNext()) {
                        Files.deleteIfExists(new File(file, (String) it3.next()).toPath());
                    }
                    if (z5) {
                        Regex regex11110 = SessionLedger.HEX64;
                        SessionLedger.clearUnlockedWorkerLease(file);
                    }
                } else {
                    if (z5) {
                        listListOf3 = SessionLedger.OEM_PRE_UPDATE_ABORT_STALE_MARKERS;
                    } else if (z20) {
                        listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "worker.first-failure", "vivo.postfix.failed", "vivo.cn_camera.failed", "vivo.zalo_audio.failed", "vivo.device_notice.failed", "engine.step", "status.json", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                    } else {
                        listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                    }
                    it3 = listListOf3.iterator();
                    while (it3.hasNext()) {
                        Files.deleteIfExists(new File(file, (String) it3.next()).toPath());
                    }
                    if (z5) {
                        Regex regex11111 = SessionLedger.HEX64;
                        SessionLedger.clearUnlockedWorkerLease(file);
                    }
                }
                SimUpgrade simUpgrade1111110 = JobStore.Companion;
                RuntimePackage runtimePackage15 = runtimePackage;
                SimUpgrade.atomic(new File(file, str2), runtimePackage15.envelope);
                return runtimePackage15.getProfile();
            }
        }
        Util$$ExternalSyntheticLambda2.m(str5);
        return null;
    }

    public final RomProfile restore(File file) {
        if (file != null && new File(file, "runtime-package.json").isFile()) {
            if (new File(file, "runtime-package.json").length() <= 6291456) {
                Regex regex = RuntimePackage.RELEASE_LABEL;
                File file2 = new File(file, "runtime-package.json");
                Charset charset = Charsets.UTF_8;
                RuntimePackage runtimePackageVerify = Trace.verify(FilesKt.readText(file2, charset), this.publicKey, this.licensePublicKey);
                JSONObject jSONObject = new JSONObject(FilesKt.readText(new File(file, "session.json"), charset));
                if (!FilesKt.readText(new File(file, "profile.sha"), charset).equals(runtimePackageVerify.getProfile().hash) || !Intrinsics.areEqual(jSONObject.getString("hash"), runtimePackageVerify.getProfile().hash)) {
                    Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                    return null;
                }
                if (Intrinsics.areEqual(jSONObject.getString("id"), file.getName()) && Intrinsics.areEqual(jSONObject.getString("profile"), runtimePackageVerify.getProfile().id)) {
                    return runtimePackageVerify.getProfile();
                }
                Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                return null;
            }
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
        }
        return null;
    }

    public final Map saved() {
        Object objCreateFailure;
        Object objCreateFailure2;
        File file = this.previous;
        File file2 = this.current;
        try {
            if (!file2.isFile()) {
                file2 = file;
            }
            objCreateFailure = read(file2);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        if (Result.m691exceptionOrNullimpl(objCreateFailure) != null) {
            try {
                objCreateFailure2 = read(file);
            } catch (Throwable th2) {
                objCreateFailure2 = ResultKt.createFailure(th2);
            }
            if (objCreateFailure2 instanceof Result.Failure) {
                objCreateFailure2 = EmptyMap.INSTANCE;
            }
            objCreateFailure = (Map) objCreateFailure2;
        }
        return (Map) objCreateFailure;
    }

    public /* synthetic */ RuntimeStore(File file, byte[] bArr, byte[] bArr2) {
        this(file, bArr, bArr2, "");
    }
}
