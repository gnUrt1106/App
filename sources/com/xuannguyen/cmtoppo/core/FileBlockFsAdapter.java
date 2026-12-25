package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.EmptyList;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class FileBlockFsAdapter {
    public final File byNameSuper;
    public final File procPartitions;
    public final Function1 readlinkOverride;
    public final File sysBlockRoot;
    public final File sysClassBlock;

    static {
        new FileBlockFsAdapter(null, null, null, null, null, 31);
    }

    public FileBlockFsAdapter(File file, File file2, File file3, File file4, ShellBridge$$ExternalSyntheticLambda1 shellBridge$$ExternalSyntheticLambda1, int i) {
        file = (i & 1) != 0 ? new File("/sys/class/block") : file;
        file2 = (i & 2) != 0 ? new File("/sys/block") : file2;
        file3 = (i & 4) != 0 ? new File("/proc/partitions") : file3;
        file4 = (i & 8) != 0 ? new File("/dev/block/by-name/super") : file4;
        shellBridge$$ExternalSyntheticLambda1 = (i & 16) != 0 ? null : shellBridge$$ExternalSyntheticLambda1;
        this.sysClassBlock = file;
        this.sysBlockRoot = file2;
        this.procPartitions = file3;
        this.byNameSuper = file4;
        this.readlinkOverride = shellBridge$$ExternalSyntheticLambda1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r5v1, types: [kotlin.Result$Failure] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.util.ArrayList] */
    public final List listBlockNodes(String str) {
        ?? CreateFailure;
        EmptyList emptyList = EmptyList.INSTANCE;
        try {
            File[] fileArrListFiles = (str == null ? this.sysClassBlock : new File(this.sysBlockRoot, str)).listFiles();
            if (fileArrListFiles != null) {
                CreateFailure = new ArrayList(fileArrListFiles.length);
                for (File file : fileArrListFiles) {
                    CreateFailure.add(file.getName());
                }
            } else {
                CreateFailure = 0;
            }
            if (CreateFailure == 0) {
                CreateFailure = emptyList;
            }
        } catch (Throwable th) {
            CreateFailure = ResultKt.createFailure(th);
        }
        ?? r0 = emptyList;
        if (!(CreateFailure instanceof Result.Failure)) {
            r0 = CreateFailure;
        }
        return (List) r0;
    }

    public final String readBlockAttr(String str, String str2, String str3) {
        File file;
        Object objCreateFailure;
        str.getClass();
        if (str3 == null) {
            file = new File(this.sysClassBlock, ObjectListKt$$ExternalSyntheticOutline0.m(str, "/", str2));
        } else {
            boolean zEquals = str3.equals(str);
            File file2 = this.sysBlockRoot;
            file = zEquals ? new File(file2, ObjectListKt$$ExternalSyntheticOutline0.m(str, "/", str2)) : new File(file2, ObjectListKt$$ExternalSyntheticOutline0.m(str3, "/", str, "/", str2));
        }
        try {
            objCreateFailure = FilesKt.readText(file, Charsets.UTF_8);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = null;
        }
        return (String) objCreateFailure;
    }

    public final String resolveByName() {
        Object objCreateFailure;
        Object objCreateFailure2;
        Path fileName;
        String str;
        String string;
        File file = this.byNameSuper;
        Function1 function1 = this.readlinkOverride;
        if (function1 != null && (str = (String) function1.invoke("super")) != null && (string = StringsKt.trim(str).toString()) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                return string;
            }
        }
        try {
            objCreateFailure = (!Files.isSymbolicLink(file.toPath()) || (fileName = Files.readSymbolicLink(file.toPath()).getFileName()) == null) ? null : fileName.toString();
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = null;
        }
        String str2 = (String) objCreateFailure;
        if (str2 == null || StringsKt.isBlank(str2) || StringsKt.contains$default((CharSequence) str2, '/') || str2.equals("super")) {
            str2 = null;
        }
        if (str2 != null) {
            return str2;
        }
        try {
            objCreateFailure2 = file.exists() ? file.getCanonicalFile().getName() : null;
        } catch (Throwable th2) {
            objCreateFailure2 = ResultKt.createFailure(th2);
        }
        if (objCreateFailure2 instanceof Result.Failure) {
            objCreateFailure2 = null;
        }
        String str3 = (String) objCreateFailure2;
        if (str3 == null || StringsKt.isBlank(str3) || StringsKt.contains$default((CharSequence) str3, '/') || str3.equals("super")) {
            return null;
        }
        return str3;
    }
}
