package com.xuannguyen.cmtoppo.service;

import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class KeyGenerationFailure extends IllegalStateException {
    public static final Regex internalCodeSuffix = new Regex("\\(public error code: ([0-9]+) internal Keystore code: (-?[0-9]+)\\)\\z");
    public boolean keyMintNotProvisioned;
    public Integer publicCode;
    public Integer retryPolicy;
    public boolean transientFailure;
    public boolean transportFailure;

    public final Long retryDelayMillis(int i) {
        Integer num;
        if (i == 0) {
            return (this.transportFailure || (this.transientFailure && (num = this.retryPolicy) != null && num.intValue() == 2)) ? 5000L : null;
        }
        return null;
    }
}
