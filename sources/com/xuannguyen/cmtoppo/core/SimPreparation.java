package com.xuannguyen.cmtoppo.core;

import android.os.Process;
import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import com.xuannguyen.cmtoppo.BuildConfig;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class SimPreparation {
    public static final int $stable = 0;
    public static final SimPreparation INSTANCE = new SimPreparation();

    private SimPreparation() {
    }

    public static final void main(String[] strArr) throws IOException {
        strArr.getClass();
        if (Process.myUid() != 0 || !UnsignedKt.listOf((Object[]) new Integer[]{2, 4}).contains(Integer.valueOf(strArr.length))) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return;
        }
        File file = new File(strArr[0]);
        String path = file.getPath();
        path.getClass();
        String strQuote = Pattern.quote(BuildConfig.APPLICATION_ID);
        strQuote.getClass();
        Pattern patternCompile = Pattern.compile("/data/user/0/" + strQuote + "/no_backup/jobs/[a-f0-9-]{36}");
        patternCompile.getClass();
        if (!patternCompile.matcher(path).matches()) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return;
        }
        String str = strArr[1];
        if (!ErrorCode$EnumUnboxingLocalUtility.m727m("[a-f0-9]{64}", str, str)) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return;
        }
        File file2 = new File(ObjectListKt$$ExternalSyntheticOutline0.m("/data/local/tmp/cmt-sim-", file.getName()));
        if (strArr.length != 4) {
            INSTANCE.archive(file, file2, strArr[1]);
            System.out.println((Object) "CMT_SIM_PREPARATION_ARCHIVED");
        } else if (!Intrinsics.areEqual(strArr[2], "refresh-slot")) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
        } else {
            INSTANCE.refreshUnplannedSlot(file, file2, strArr[1], strArr[3]);
            System.out.println((Object) "CMT_SIM_SLOT_VERIFIED");
        }
    }

    public final void archive(File file, File file2, String str) throws IOException {
        file.getClass();
        file2.getClass();
        str.getClass();
        if (Files.isSymbolicLink(file.toPath()) || Files.isSymbolicLink(file2.toPath())) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return;
        }
        File file3 = new File(file, "profile.sha");
        Charset charset = Charsets.UTF_8;
        if (!FilesKt.readText(file3, charset).equals(str) || !FilesKt.readText(new File(file, "data.policy"), charset).equals("keep")) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return;
        }
        Iterator it = UnsignedKt.listOf((Object[]) new String[]{"done", "worker.requested", "sim-done.pending", "quarantine.requested", "write.started", "run.admission.requested"}).iterator();
        while (it.hasNext()) {
            if (Files.exists(ErrorCode$EnumUnboxingLocalUtility.m(file, (String) it.next()), LinkOption.NOFOLLOW_LINKS)) {
                Util$$ExternalSyntheticLambda2.m("SIM_PREPARATION_STARTED");
                return;
            }
        }
        Iterator it2 = UnsignedKt.listOf((Object[]) new String[]{"commit.requested", "commit.done"}).iterator();
        while (it2.hasNext()) {
            if (Files.exists(ErrorCode$EnumUnboxingLocalUtility.m(file2, (String) it2.next()), LinkOption.NOFOLLOW_LINKS)) {
                Util$$ExternalSyntheticLambda2.m("SIM_PREPARATION_STARTED");
                return;
            }
        }
        List listListOf = UnsignedKt.listOf((Object[]) new String[]{"sim-session.json", "session.sha", "worker.failure", "status.json"});
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf));
        Iterator it3 = listListOf.iterator();
        while (it3.hasNext()) {
            arrayList.add(new File(file, (String) it3.next()));
        }
        int i = 0;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                File file4 = (File) obj;
                if (Files.isSymbolicLink(file4.toPath()) || (file4.exists() && !file4.isFile())) {
                    Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                    return;
                }
            }
        }
        if (file2.exists() && !file2.isDirectory()) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return;
        }
        String str2 = "before-replan-" + UUID.randomUUID();
        if (file2.exists()) {
            Files.move(file2.toPath(), new File(file2.getParentFile(), file2.getName() + "-" + str2).toPath(), StandardCopyOption.ATOMIC_MOVE);
        }
        File file5 = new File(file, str2);
        if (!file5.mkdir()) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return;
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            File file6 = (File) obj2;
            if (file6.exists()) {
                Files.move(file6.toPath(), new File(file5, file6.getName()).toPath(), StandardCopyOption.ATOMIC_MOVE);
            }
        }
    }

    public final Long postbootDelay(int i) {
        long j;
        if (i == 0) {
            j = 0;
        } else if (i == 1) {
            j = 2000;
        } else if (i == 2) {
            j = 4000;
        } else if (i == 3) {
            j = 8000;
        } else {
            if (i != 4) {
                return null;
            }
            j = 16000;
        }
        return Long.valueOf(j);
    }

    public final void refreshUnplannedSlot(File file, File file2, String str, String str2) {
        file.getClass();
        file2.getClass();
        str.getClass();
        str2.getClass();
        if (!UnsignedKt.listOf((Object[]) new String[]{"a", "b"}).contains(str2) || Files.isSymbolicLink(file.toPath()) || Files.isSymbolicLink(file2.toPath())) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return;
        }
        File file3 = new File(file, "profile.sha");
        Charset charset = Charsets.UTF_8;
        if (!FilesKt.readText(file3, charset).equals(str) || !FilesKt.readText(new File(file, "data.policy"), charset).equals("keep")) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return;
        }
        File file4 = new File(file, "source.slot");
        if (Files.isSymbolicLink(file4.toPath()) || !UnsignedKt.listOf((Object[]) new String[]{"a\n", "b\n"}).contains(FilesKt.readText(file4, charset))) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return;
        }
        if (FilesKt.readText(file4, charset).equals(str2.concat("\n"))) {
            return;
        }
        Iterator it = UnsignedKt.listOf((Object[]) new String[]{"done", "worker.requested", "sim-done.pending", "quarantine.requested", "write.started", "run.admission.requested", "sim-session.json", "session.sha"}).iterator();
        while (it.hasNext()) {
            if (Files.exists(ErrorCode$EnumUnboxingLocalUtility.m(file, (String) it.next()), LinkOption.NOFOLLOW_LINKS)) {
                Util$$ExternalSyntheticLambda2.m("SIM_PREPARATION_STARTED");
                return;
            }
        }
        if (file2.exists()) {
            File[] fileArrListFiles = file2.listFiles();
            if (fileArrListFiles != null) {
                for (File file5 : fileArrListFiles) {
                    if (Intrinsics.areEqual(file5.getName(), "journal.jsonl") && file5.isFile() && !Files.isSymbolicLink(file5.toPath())) {
                    }
                }
            }
            Util$$ExternalSyntheticLambda2.m("SIM_PREPARATION_STARTED");
            return;
        }
        File file6 = new File(file, "source.slot.before-refresh");
        if (Files.isSymbolicLink(file6.toPath()) || (file6.exists() && !file6.isFile())) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return;
        }
        if (!file6.exists()) {
            SimUpgrade simUpgrade = JobStore.Companion;
            SimUpgrade.atomic(file6, FilesKt.readText(file4, Charsets.UTF_8));
        }
        SimUpgrade simUpgrade2 = JobStore.Companion;
        SimUpgrade.atomic(file4, str2.concat("\n"));
    }

    public final long requiredBytes(List<Long> list) {
        list.getClass();
        long jLongValue = 0;
        if (!list.isEmpty()) {
            if (!list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    long jLongValue2 = ((Number) it.next()).longValue();
                    if (1 > jLongValue2 || jLongValue2 >= 4294967297L) {
                    }
                }
            }
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                jLongValue += ((Number) it2.next()).longValue();
            }
            return (((Number) CollectionsKt.maxOrThrow(list)).longValue() * 6) + (jLongValue * 2) + 2147483648L;
        }
        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
        return 0L;
    }

    public final boolean sourceChanged(String str) {
        str.getClass();
        List listListOf = UnsignedKt.listOf((Object[]) new String[]{"Source/backup/target changed", "Backup does not match source", "Layout changed before write"});
        if (!listListOf.isEmpty()) {
            Iterator it = listListOf.iterator();
            while (it.hasNext()) {
                if (StringsKt.contains(str, (String) it.next(), false)) {
                    return true;
                }
            }
        }
        return false;
    }
}
