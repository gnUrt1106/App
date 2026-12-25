package com.xuannguyen.cmtoppo;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class UserFacingFailure extends IllegalArgumentException {
    public final UiText text;

    /* JADX WARN: Illegal instructions before constructor call */
    public UserFacingFailure(UiText uiText) {
        String str = uiText.raw;
        super(StringsKt.isBlank(str) ? ObjectListKt$$ExternalSyntheticOutline0.m(uiText.resource, "CMT_UI_TEXT_RES:") : str);
        this.text = uiText;
    }
}
