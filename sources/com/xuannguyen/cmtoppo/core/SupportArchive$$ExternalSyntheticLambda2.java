package com.xuannguyen.cmtoppo.core;

import java.io.File;
import java.util.Locale;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SupportArchive$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ boolean f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = this.f$0;
        File file = (File) obj;
        file.getClass();
        boolean z2 = false;
        if (file.isFile() && (!z || (!SupportBundle.engineInputs.contains(file.getName()) && !EnginePackageKt.VIVO_RAW_ZIP_INPUTS.contains(file.getName())))) {
            String name = file.getName();
            name.getClass();
            if (!StringsKt__StringsJVMKt.endsWith(name, ".tmp", false) && !SupportArchive.EXCLUDED_EXACT.contains(file.getName())) {
                String name2 = file.getName();
                name2.getClass();
                String lowerCase = name2.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                if (!StringsKt__StringsJVMKt.endsWith(lowerCase, ".zip", false) && !StringsKt__StringsJVMKt.endsWith(lowerCase, ".tgz", false) && !StringsKt__StringsJVMKt.endsWith(lowerCase, ".raw", false) && (!StringsKt__StringsJVMKt.endsWith(lowerCase, ".bin", false) || SupportArchive.PRELOADER_EVIDENCE_BIN.matches(name2))) {
                    z2 = true;
                }
            }
        }
        return Boolean.valueOf(z2);
    }
}
