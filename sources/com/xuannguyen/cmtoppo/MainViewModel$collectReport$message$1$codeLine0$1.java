package com.xuannguyen.cmtoppo;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MainViewModel$collectReport$message$1$codeLine0$1 extends FunctionReferenceImpl implements Function1 {
    public static final MainViewModel$collectReport$message$1$codeLine0$1 INSTANCE = new MainViewModel$collectReport$message$1$codeLine0$1(1, StringsKt.class, "trim", "trim(Ljava/lang/String;)Ljava/lang/String;", 1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        return ErrorCode$EnumUnboxingLocalUtility.m(str, str);
    }
}
