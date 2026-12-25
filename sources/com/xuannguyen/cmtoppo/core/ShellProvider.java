package com.xuannguyen.cmtoppo.core;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableDeferredImpl;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class ShellProvider extends ContentProvider {
    public static Pair pending;

    @Override // android.content.ContentProvider
    public final Bundle call(String str, String str2, Bundle bundle) {
        str.getClass();
        if (Binder.getCallingUid() != 2000) {
            throw new SecurityException("Only shell may attach");
        }
        if (!str.equals("attach") || bundle == null) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return null;
        }
        synchronized (ShellProvider.class) {
            Pair pair = pending;
            if (pair == null) {
                throw new IllegalStateException("No connection requested");
            }
            if (!Intrinsics.areEqual(str2, pair.first)) {
                throw new IllegalArgumentException("Connection challenge expired");
            }
            IBinder binder = bundle.getBinder("binder");
            if (binder == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            pending = null;
            ((CompletableDeferredImpl) pair.second).makeCompleting$kotlinx_coroutines_core(binder);
        }
        Bundle bundle2 = Bundle.EMPTY;
        bundle2.getClass();
        return bundle2;
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        uri.getClass();
        throw new UnsupportedOperationException();
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        uri.getClass();
        return null;
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        uri.getClass();
        throw new UnsupportedOperationException();
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        uri.getClass();
        return null;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        uri.getClass();
        throw new UnsupportedOperationException();
    }
}
