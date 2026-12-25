package com.xuannguyen.cmtoppo.service;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceFailure extends IllegalStateException {
    public String code;
    public Long retryAfterMs;
}
