package com.xuannguyen.cmtoppo.lab;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.NetworkRequest;
import android.util.Log;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RemoteLabBootReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Object objCreateFailure;
        boolean zBooleanValue;
        context.getClass();
        if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, "android.intent.action.BOOT_COMPLETED")) {
            Regex regex = RemoteLabLeaseStore.HEX_64_REGEX;
            RemoteLabLease valid$default = RemoteLabLeaseStore.readValid$default(context);
            if (valid$default == null) {
                return;
            }
            try {
                JobScheduler jobScheduler = (JobScheduler) context.getSystemService(JobScheduler.class);
                zBooleanValue = false;
                if (jobScheduler != null) {
                    objCreateFailure = Boolean.valueOf(jobScheduler.schedule(new JobInfo.Builder(7439, new ComponentName(context, (Class<?>) RemoteLabBootJobService.class)).setRequiredNetwork(new NetworkRequest.Builder().addTransportType(1).build()).setOverrideDeadline(45000L).build()) == 1);
                    Object obj = Boolean.FALSE;
                    if (objCreateFailure instanceof Result.Failure) {
                        objCreateFailure = obj;
                    }
                    zBooleanValue = ((Boolean) objCreateFailure).booleanValue();
                }
            } catch (Throwable th) {
                objCreateFailure = ResultKt.createFailure(th);
            }
            Log.i("CMT_REMOTE_LAB", "BOOT_COMPLETED valid lease=" + valid$default.code + " scheduled=" + zBooleanValue);
        }
    }
}
