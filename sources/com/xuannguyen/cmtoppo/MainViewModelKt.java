package com.xuannguyen.cmtoppo;

import com.devsync.app.R;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public abstract class MainViewModelKt {
    public static final Regex TICKET_CODE_REGEX = new Regex("CMT-[A-F0-9]{6}");

    public static final int runtimeCatalogErrorRes(Throwable th) {
        String message = th != null ? th.getMessage() : null;
        if (message == null) {
            message = "";
        }
        return (StringsKt.contains(message, "OEM base recipe changed", false) || StringsKt.contains(message, "Runtime needs a newer app", false) || StringsKt.contains(message, "engine_package_min_client", false) || StringsKt.contains(message, "UE_CATALOG_VERSION", false)) ? R.string.runtime_app_update_required : R.string.catalog_failed;
    }
}
