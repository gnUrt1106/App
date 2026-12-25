package com.xuannguyen.cmtoppo.service;

import android.content.Context;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.Updater;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ApkInstaller {
    public static boolean attached;
    public static final ParcelableSnapshotMutableState running$delegate = Updater.mutableStateOf$default(Boolean.FALSE);
    public static final ParcelableSnapshotMutableState confirmation$delegate = Updater.mutableStateOf$default(null);
    public static final ParcelableSnapshotMutableState failure$delegate = Updater.mutableStateOf$default("");

    public static boolean getRunning() {
        return ((Boolean) running$delegate.getValue()).booleanValue();
    }

    public static List mySessionsSafe(Context context) {
        Object objCreateFailure;
        try {
            objCreateFailure = context.getPackageManager().getPackageInstaller().getMySessions();
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = EmptyList.INSTANCE;
        }
        return (List) objCreateFailure;
    }

    public static void refresh(Context context) {
        context.getClass();
        running$delegate.setValue(Boolean.valueOf(!mySessionsSafe(context).isEmpty()));
        if (getRunning()) {
            return;
        }
        confirmation$delegate.setValue(null);
    }
}
