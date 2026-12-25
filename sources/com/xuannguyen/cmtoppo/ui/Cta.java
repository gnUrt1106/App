package com.xuannguyen.cmtoppo.ui;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class Cta {
    public final boolean danger;
    public final boolean enabled;
    public final boolean hint;
    public final int label;
    public final String labelOverride;
    public final Function0 onClick;
    public final boolean quiet;

    public Cta(int i, boolean z, boolean z2, boolean z3, String str, boolean z4, Function0 function0, int i2) {
        z = (i2 & 2) != 0 ? true : z;
        z2 = (i2 & 4) != 0 ? false : z2;
        z3 = (i2 & 8) != 0 ? false : z3;
        str = (i2 & 16) != 0 ? null : str;
        z4 = (i2 & 32) != 0 ? false : z4;
        function0 = (i2 & 64) != 0 ? new Cta$$ExternalSyntheticLambda0((byte) 0) : function0;
        function0.getClass();
        this.label = i;
        this.enabled = z;
        this.danger = z2;
        this.hint = z3;
        this.labelOverride = str;
        this.quiet = z4;
        this.onClick = function0;
    }
}
