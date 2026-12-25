package com.xuannguyen.cmtoppo.service;

import java.io.Closeable;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public interface HttpResponse extends Closeable {
    void abort();

    InputStream bodyStream();

    void drainAndClose();

    InputStream errorStream();

    int getCode();

    String header(String str);

    boolean isSuccessful();
}
