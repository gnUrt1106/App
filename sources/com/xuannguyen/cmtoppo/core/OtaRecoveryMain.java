package com.xuannguyen.cmtoppo.core;

import android.os.IBinder;
import android.os.Process;
import java.io.File;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.util.ArrayList;
import java.util.List;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class OtaRecoveryMain {
    public static final int $stable = 0;
    public static final OtaRecoveryMain INSTANCE = new OtaRecoveryMain();

    private OtaRecoveryMain() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void main(String[] strArr) {
        boolean z;
        strArr.getClass();
        try {
            if (Process.myUid() == 0 && strArr.length == 1) {
                int i = 0;
                if (ArraysKt.toSet(new String[]{"inspect", "require"}).contains(strArr[0])) {
                    Object objInvoke = Class.forName("android.os.ServiceManager").getMethod("getService", String.class).invoke(null, "vold");
                    IBinder iBinder = objInvoke instanceof IBinder ? (IBinder) objInvoke : null;
                    if (iBinder == null) {
                        throw new IllegalStateException("CMT_CHECKPOINT_READER_UNAVAILABLE");
                    }
                    Object objInvoke2 = Class.forName("android.os.IVold$Stub").getMethod("asInterface", IBinder.class).invoke(null, iBinder);
                    Class<?> cls = Class.forName("android.os.IVold");
                    JSONObject jSONObjectPut = new JSONObject().put("schema", 1);
                    for (String str : UnsignedKt.listOf((Object[]) new String[]{"supportsCheckpoint", "supportsFileCheckpoint", "supportsBlockCheckpoint", "isCheckpointing", "needsRollback"})) {
                        int i2 = i;
                        Object objInvoke3 = cls.getMethod(str, null).invoke(objInvoke2, null);
                        objInvoke3.getClass();
                        jSONObjectPut.put(str, ((Boolean) objInvoke3).booleanValue());
                        i = i2;
                    }
                    int i3 = i;
                    ArrayList lines$default = FilesKt.readLines$default(new File("/proc/mounts"));
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(lines$default));
                    int size = lines$default.size();
                    int i4 = i3;
                    while (i4 < size) {
                        Object obj = lines$default.get(i4);
                        i4++;
                        char[] cArr = new char[1];
                        cArr[i3] = ' ';
                        arrayList.add(StringsKt.split$default((String) obj, cArr));
                    }
                    ArrayList arrayList2 = new ArrayList();
                    int size2 = arrayList.size();
                    int i5 = i3;
                    while (i5 < size2) {
                        Object obj2 = arrayList.get(i5);
                        i5++;
                        List list = (List) obj2;
                        int i6 = size2;
                        if (list.size() >= 4 && Intrinsics.areEqual(list.get(1), "/data")) {
                            arrayList2.add(obj2);
                        }
                        size2 = i6;
                    }
                    if (arrayList2.size() != 1 || !Intrinsics.areEqual(((List) CollectionsKt.single(arrayList2)).get(2), "f2fs")) {
                        throw new IllegalStateException("CMT_CHECKPOINT_FILESYSTEM_UNQUALIFIED");
                    }
                    jSONObjectPut.put("filesystem", "f2fs");
                    if (!ArraysKt.toSet(new String[]{"", "0"}).contains(StringsKt.trim(KeepUsersMain.INSTANCE.command$app("/system/bin/getprop", "persist.vold.dont_commit_checkpoint")).toString())) {
                        throw new IllegalStateException("CMT_CHECKPOINT_COMMIT_POLICY_CHANGED");
                    }
                    File file = new File("/metadata/vold/checkpoint");
                    if (Files.notExists(file.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                        z = 1;
                    } else {
                        if (!Files.isSymbolicLink(file.toPath()) && file.isFile()) {
                            long length = file.length();
                            if (1 <= length && length < 129 && Intrinsics.areEqual(StringsKt.trim(FilesKt.readText(file, Charsets.UTF_8)).toString(), "0")) {
                                z = 1;
                            }
                        }
                        z = i3;
                    }
                    jSONObjectPut.put("noQueuedCheckpoint", z);
                    if (Intrinsics.areEqual(strArr[i3], "inspect")) {
                        System.out.println(jSONObjectPut);
                        return;
                    }
                    if (!jSONObjectPut.getBoolean("supportsCheckpoint") || !jSONObjectPut.getBoolean("supportsFileCheckpoint") || jSONObjectPut.getBoolean("isCheckpointing") || jSONObjectPut.getBoolean("needsRollback") || z == 0) {
                        throw new IllegalStateException("CMT_CHECKPOINT_NOT_IDLE_OR_UNSUPPORTED");
                    }
                    System.out.println((Object) "CMT_CHECKPOINT_READY");
                    return;
                }
            }
            throw new IllegalStateException("Check failed.");
        } catch (Exception e) {
            Throwable th = (Throwable) SequencesKt.last(SequencesKt.generateSequence(e, new RomArchive$$ExternalSyntheticLambda2((byte) 25)));
            PrintStream printStream = System.err;
            String simpleName = th.getClass().getSimpleName();
            String message = th.getMessage();
            printStream.println("CMT_CHECKPOINT_UNOBSERVED: " + simpleName + ": " + StringsKt.take(512, message != null ? message : ""));
            System.exit(1);
            throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable main$lambda$5(Throwable th) {
        th.getClass();
        return th.getCause();
    }
}
