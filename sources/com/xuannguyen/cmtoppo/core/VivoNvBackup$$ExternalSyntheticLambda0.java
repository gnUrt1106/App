package com.xuannguyen.cmtoppo.core;

import java.io.File;
import java.io.FileFilter;
import java.nio.file.Files;
import kotlin.text.StringsKt__StringsJVMKt;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class VivoNvBackup$$ExternalSyntheticLambda0 implements FileFilter {
    public final /* synthetic */ byte $r8$classId;

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                if (!file.isFile()) {
                    return false;
                }
                String name = file.getName();
                name.getClass();
                if (!StringsKt__StringsJVMKt.startsWith(name, "rf_origin_", false)) {
                    return false;
                }
                String name2 = file.getName();
                name2.getClass();
                if (!StringsKt__StringsJVMKt.endsWith(name2, ".json", false)) {
                    return false;
                }
                long length = file.length();
                return 2 <= length && length < 4097;
            case 1:
                return file.isDirectory() && !Files.isSymbolicLink(file.toPath());
            case 2:
                if (!file.isFile()) {
                    return false;
                }
                String name3 = file.getName();
                name3.getClass();
                if (!StringsKt__StringsJVMKt.startsWith(name3, "rf_origin_", false)) {
                    return false;
                }
                String name4 = file.getName();
                name4.getClass();
                if (!StringsKt__StringsJVMKt.endsWith(name4, ".json", false)) {
                    return false;
                }
                long length2 = file.length();
                return 2 <= length2 && length2 < 4097;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                if (!file.isFile()) {
                    return false;
                }
                String name5 = file.getName();
                name5.getClass();
                if (!StringsKt__StringsJVMKt.startsWith(name5, "rf_origin_", false)) {
                    return false;
                }
                String name6 = file.getName();
                name6.getClass();
                if (!StringsKt__StringsJVMKt.endsWith(name6, ".json", false)) {
                    return false;
                }
                long length3 = file.length();
                return 2 <= length3 && length3 < 4097;
            default:
                return file.isDirectory() && !Files.isSymbolicLink(file.toPath());
        }
    }
}
