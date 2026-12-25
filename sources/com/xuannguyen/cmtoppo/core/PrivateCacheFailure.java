package com.xuannguyen.cmtoppo.core;

import java.io.File;
import java.io.IOException;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class PrivateCacheFailure extends IOException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivateCacheFailure(File file, Exception exc) {
        super(ErrorCode$EnumUnboxingLocalUtility.m("CMT_PRIVATE_CACHE ", file.getName(), ": ", exc.getMessage()), exc);
        file.getClass();
    }
}
