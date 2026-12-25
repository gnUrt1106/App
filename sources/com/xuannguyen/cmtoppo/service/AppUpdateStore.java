package com.xuannguyen.cmtoppo.service;

import androidx.compose.ui.unit.DpKt;
import com.xuannguyen.cmtoppo.core.JobStore$$ExternalSyntheticLambda2;
import com.xuannguyen.cmtoppo.core.RomProfile$$ExternalSyntheticLambda0;
import com.xuannguyen.cmtoppo.download.RangeChunk;
import com.xuannguyen.cmtoppo.download.RomStagingPipeline;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.EmptyList;
import kotlin.io.FilesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import org.conscrypt.BuildConfig;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class AppUpdateStore {
    public static final AtomicBoolean running = new AtomicBoolean(false);
    public File directory;

    public final File apk(AppUpdate appUpdate) {
        appUpdate.getClass();
        return new File(this.directory, appUpdate.sha256.concat(".apk"));
    }

    public final synchronized void clear() {
        File file = this.directory;
        RomProfile$$ExternalSyntheticLambda0 romProfile$$ExternalSyntheticLambda0 = new RomProfile$$ExternalSyntheticLambda0((byte) 2);
        romProfile$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        DpKt.write(file, EmptyList.INSTANCE, romProfile$$ExternalSyntheticLambda0);
    }

    public final synchronized void discardBytes(AppUpdate appUpdate) {
        for (File file : UnsignedKt.listOf((Object[]) new File[]{apk(appUpdate), ranges(appUpdate)})) {
            if (file.exists() && !file.delete()) {
                throw new IllegalStateException("Cannot remove invalid APK cache");
            }
        }
    }

    public final File ranges(AppUpdate appUpdate) {
        return new File(this.directory, appUpdate.sha256.concat(".ranges"));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0089 A[Catch: all -> 0x0087, TryCatch #0 {all -> 0x0087, blocks: (B:3:0x0001, B:8:0x0013, B:12:0x002c, B:14:0x0049, B:16:0x0077, B:29:0x00c0, B:21:0x0089, B:23:0x009c, B:24:0x00a2, B:26:0x00a8, B:27:0x00b4, B:32:0x00db, B:33:0x00e2, B:34:0x00e3, B:35:0x00ea), top: B:38:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x009c A[Catch: all -> 0x0087, TryCatch #0 {all -> 0x0087, blocks: (B:3:0x0001, B:8:0x0013, B:12:0x002c, B:14:0x0049, B:16:0x0077, B:29:0x00c0, B:21:0x0089, B:23:0x009c, B:24:0x00a2, B:26:0x00a8, B:27:0x00b4, B:32:0x00db, B:33:0x00e2, B:34:0x00e3, B:35:0x00ea), top: B:38:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00a8 A[Catch: all -> 0x0087, LOOP:0: B:24:0x00a2->B:26:0x00a8, LOOP_END, TryCatch #0 {all -> 0x0087, blocks: (B:3:0x0001, B:8:0x0013, B:12:0x002c, B:14:0x0049, B:16:0x0077, B:29:0x00c0, B:21:0x0089, B:23:0x009c, B:24:0x00a2, B:26:0x00a8, B:27:0x00b4, B:32:0x00db, B:33:0x00e2, B:34:0x00e3, B:35:0x00ea), top: B:38:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x00be  */
    public final synchronized PendingAppUpdate read() {
        long j;
        RomStagingPipeline.LoadedState loadedStateLoadState$app;
        long remaining;
        long jCoerceIn;
        Iterator it;
        try {
            if (!new File(this.directory, "state.json").isFile()) {
                return null;
            }
            long length = new File(this.directory, "state.json").length();
            if (1 > length || length >= 16385) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            JSONObject jSONObject = new JSONObject(FilesKt.readText(new File(this.directory, "state.json"), Charsets.UTF_8));
            if (jSONObject.getInt("schemaVersion") != 1) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            Regex regex = AppUpdate.APK_HOST_RE;
            JSONObject jSONObject2 = jSONObject.getJSONObject(BuildConfig.BUILD_TYPE);
            jSONObject2.getClass();
            AppUpdate appUpdate = PayloadDelivery.parse(jSONObject2);
            String string = jSONObject.getString("stage");
            string.getClass();
            UpdateStage updateStageValueOf = UpdateStage.valueOf(string);
            if (ArraysKt.toSet(new UpdateStage[]{UpdateStage.Ready, UpdateStage.Installing}).contains(updateStageValueOf)) {
                long length2 = apk(appUpdate).length();
                jCoerceIn = appUpdate.bytes;
                if (length2 != jCoerceIn) {
                    File fileRanges = ranges(appUpdate);
                    File fileApk = apk(appUpdate);
                    j = appUpdate.bytes;
                    loadedStateLoadState$app = ResultKt.loadState$app(fileRanges, fileApk, j, 4);
                    remaining = 0;
                    if (loadedStateLoadState$app != null) {
                        it = loadedStateLoadState$app.chunks.iterator();
                        while (it.hasNext()) {
                            remaining += ((RangeChunk) it.next()).getRemaining();
                        }
                        jCoerceIn = UnsignedKt.coerceIn(j - remaining, 0L, j);
                    } else {
                        jCoerceIn = 0;
                    }
                }
            } else {
                File fileRanges2 = ranges(appUpdate);
                File fileApk2 = apk(appUpdate);
                j = appUpdate.bytes;
                loadedStateLoadState$app = ResultKt.loadState$app(fileRanges2, fileApk2, j, 4);
                remaining = 0;
                if (loadedStateLoadState$app != null) {
                    it = loadedStateLoadState$app.chunks.iterator();
                    while (it.hasNext()) {
                        remaining += ((RangeChunk) it.next()).getRemaining();
                    }
                    jCoerceIn = UnsignedKt.coerceIn(j - remaining, 0L, j);
                } else {
                    jCoerceIn = 0;
                }
            }
            long jCoerceIn2 = UnsignedKt.coerceIn(jCoerceIn, 0L, appUpdate.bytes);
            updateStageValueOf.getClass();
            PendingAppUpdate pendingAppUpdate = new PendingAppUpdate();
            pendingAppUpdate.release = appUpdate;
            pendingAppUpdate.stage = updateStageValueOf;
            pendingAppUpdate.downloaded = jCoerceIn2;
            VarHandle.storeStoreFence();
            return pendingAppUpdate;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized PendingAppUpdate restore() {
        Object objCreateFailure;
        try {
            try {
                objCreateFailure = read();
            } catch (Throwable th) {
                objCreateFailure = ResultKt.createFailure(th);
            }
            if (objCreateFailure instanceof Result.Failure) {
                objCreateFailure = null;
            }
            PendingAppUpdate pendingAppUpdate = (PendingAppUpdate) objCreateFailure;
            if (pendingAppUpdate != null && pendingAppUpdate.release.versionCode > 709 && pendingAppUpdate.stage != UpdateStage.Cancelling) {
                UpdateStage updateStage = UpdateStage.Ready;
                if (!ArraysKt.toSet(new UpdateStage[]{updateStage, UpdateStage.Installing}).contains(pendingAppUpdate.stage) || apk(pendingAppUpdate.release).length() != pendingAppUpdate.release.bytes) {
                    updateStage = UpdateStage.Paused;
                }
                save(pendingAppUpdate.release, updateStage);
                return read();
            }
            clear();
            return null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void save(AppUpdate appUpdate, UpdateStage updateStage) {
        appUpdate.getClass();
        File file = this.directory;
        List listListOf = UnsignedKt.listOf("state.json");
        JobStore$$ExternalSyntheticLambda2 jobStore$$ExternalSyntheticLambda2 = new JobStore$$ExternalSyntheticLambda2((byte) 21);
        jobStore$$ExternalSyntheticLambda2.f$0 = this;
        jobStore$$ExternalSyntheticLambda2.f$1 = appUpdate;
        jobStore$$ExternalSyntheticLambda2.f$2 = updateStage;
        VarHandle.storeStoreFence();
        DpKt.write(file, listListOf, jobStore$$ExternalSyntheticLambda2);
    }
}
