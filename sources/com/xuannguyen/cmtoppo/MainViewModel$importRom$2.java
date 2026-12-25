package com.xuannguyen.cmtoppo;

import android.app.Application;
import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.EnginePackage;
import com.xuannguyen.cmtoppo.core.JobStore;
import com.xuannguyen.cmtoppo.core.JobStore$$ExternalSyntheticLambda2;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.SimUpgrade;
import com.xuannguyen.cmtoppo.download.RomSource;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.invoke.VarHandle;
import java.security.MessageDigest;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainViewModel$importRom$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ File $existingJob;
    public final /* synthetic */ Uri $uri;
    public long J$0;
    public Object L$0;
    public EnginePackage L$1;
    public boolean Z$0;
    public byte label;
    public final /* synthetic */ MainViewModel this$0;

    /* JADX INFO: renamed from: com.xuannguyen.cmtoppo.MainViewModel$importRom$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class AnonymousClass2 extends SuspendLambda implements Function2 {
        public final /* synthetic */ EnginePackage $engine;
        public final /* synthetic */ File $j;
        public final /* synthetic */ long $preparedBytes;
        public final /* synthetic */ Uri $uri;
        public /* synthetic */ Object L$0;
        public final /* synthetic */ MainViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(MainViewModel mainViewModel, EnginePackage enginePackage, File file, Uri uri, long j, Continuation continuation) {
            super(2, continuation);
            this.this$0 = mainViewModel;
            this.$engine = enginePackage;
            this.$j = file;
            this.$uri = uri;
            this.$preparedBytes = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$engine, this.$j, this.$uri, this.$preparedBytes, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) throws Throwable {
            AnonymousClass2 anonymousClass2 = (AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass2.invokeSuspend(unit);
            return unit;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v66, types: [com.xuannguyen.cmtoppo.core.JobStore] */
        /* JADX WARN: Type inference failed for: r0v76, types: [com.xuannguyen.cmtoppo.core.JobStore] */
        /* JADX WARN: Type inference failed for: r11v13, types: [long] */
        /* JADX WARN: Type inference failed for: r11v31, types: [long] */
        /* JADX WARN: Type inference failed for: r14v10 */
        /* JADX WARN: Type inference failed for: r14v17 */
        /* JADX WARN: Type inference failed for: r14v22 */
        /* JADX WARN: Type inference failed for: r14v23 */
        /* JADX WARN: Type inference failed for: r14v25, types: [java.io.File] */
        /* JADX WARN: Type inference failed for: r14v29 */
        /* JADX WARN: Type inference failed for: r14v3, types: [java.io.File, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r14v30 */
        /* JADX WARN: Type inference failed for: r14v31 */
        /* JADX WARN: Type inference failed for: r14v32 */
        /* JADX WARN: Type inference failed for: r14v33 */
        /* JADX WARN: Type inference failed for: r14v4 */
        /* JADX WARN: Type inference failed for: r14v5 */
        /* JADX WARN: Type inference failed for: r14v6, types: [java.io.File] */
        /* JADX WARN: Type inference failed for: r14v7 */
        /* JADX WARN: Type inference failed for: r14v8 */
        /* JADX WARN: Type inference failed for: r14v9, types: [java.io.File] */
        /* JADX WARN: Type inference failed for: r15v4, types: [long] */
        /* JADX WARN: Type inference failed for: r15v5, types: [long] */
        /* JADX WARN: Type inference failed for: r15v8 */
        /* JADX WARN: Type inference failed for: r15v9 */
        /* JADX WARN: Type inference failed for: r16v1, types: [java.io.File] */
        /* JADX WARN: Type inference failed for: r19v5, types: [java.io.File] */
        /* JADX WARN: Type inference failed for: r27v0, types: [long] */
        /* JADX WARN: Type inference failed for: r3v10 */
        /* JADX WARN: Type inference failed for: r3v11 */
        /* JADX WARN: Type inference failed for: r3v12 */
        /* JADX WARN: Type inference failed for: r3v13 */
        /* JADX WARN: Type inference failed for: r3v14 */
        /* JADX WARN: Type inference failed for: r3v15 */
        /* JADX WARN: Type inference failed for: r3v16 */
        /* JADX WARN: Type inference failed for: r3v17 */
        /* JADX WARN: Type inference failed for: r3v18 */
        /* JADX WARN: Type inference failed for: r3v19 */
        /* JADX WARN: Type inference failed for: r3v2, types: [org.json.JSONObject] */
        /* JADX WARN: Type inference failed for: r3v20 */
        /* JADX WARN: Type inference failed for: r3v22 */
        /* JADX WARN: Type inference failed for: r3v24 */
        /* JADX WARN: Type inference failed for: r3v25 */
        /* JADX WARN: Type inference failed for: r3v3 */
        /* JADX WARN: Type inference failed for: r3v4, types: [java.io.File] */
        /* JADX WARN: Type inference failed for: r3v6 */
        /* JADX WARN: Type inference failed for: r3v7 */
        /* JADX WARN: Type inference failed for: r3v8 */
        /* JADX WARN: Type inference failed for: r3v9 */
        /* JADX WARN: Type inference failed for: r5v13 */
        /* JADX WARN: Type inference failed for: r5v15 */
        /* JADX WARN: Type inference failed for: r5v16 */
        /* JADX WARN: Type inference failed for: r5v38 */
        /* JADX WARN: Type inference failed for: r5v39 */
        /* JADX WARN: Type inference failed for: r5v4, types: [java.io.File] */
        /* JADX WARN: Type inference failed for: r5v47 */
        /* JADX WARN: Type inference failed for: r5v48 */
        /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r5v6 */
        /* JADX WARN: Type inference failed for: r6v10 */
        /* JADX WARN: Type inference failed for: r6v16 */
        /* JADX WARN: Type inference failed for: r6v21 */
        /* JADX WARN: Type inference failed for: r6v22 */
        /* JADX WARN: Type inference failed for: r6v23 */
        /* JADX WARN: Type inference failed for: r6v24 */
        /* JADX WARN: Type inference failed for: r6v4 */
        /* JADX WARN: Type inference failed for: r6v5 */
        /* JADX WARN: Type inference failed for: r6v6, types: [com.xuannguyen.cmtoppo.MainViewModel$$ExternalSyntheticLambda34] */
        /* JADX WARN: Type inference failed for: r6v7 */
        /* JADX WARN: Type inference failed for: r6v8 */
        /* JADX WARN: Type inference failed for: r6v9, types: [com.xuannguyen.cmtoppo.MainViewModel$$ExternalSyntheticLambda34] */
        /* JADX WARN: Type inference failed for: r9v13 */
        /* JADX WARN: Type inference failed for: r9v14, types: [long] */
        /* JADX WARN: Type inference failed for: r9v18, types: [long] */
        /* JADX WARN: Type inference failed for: r9v28 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            RomSource romSourceLoad;
            Application application;
            Uri uri;
            MainViewModel mainViewModel;
            MainViewModel$$ExternalSyntheticLambda34 mainViewModel$$ExternalSyntheticLambda34;
            File file;
            MainViewModel$$ExternalSyntheticLambda34 mainViewModel$$ExternalSyntheticLambda35;
            ?? r14;
            ?? r15;
            Throwable th;
            Throwable th2;
            Throwable th3;
            ?? r19;
            RomSource romSource;
            long j = this.$preparedBytes;
            Uri uri2 = this.$uri;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            ResultKt.throwOnFailure(obj);
            MainViewModel$$ExternalSyntheticLambda34 mainViewModel$$ExternalSyntheticLambda36 = new MainViewModel$$ExternalSyntheticLambda34((byte) 1);
            MainViewModel mainViewModel2 = this.this$0;
            mainViewModel$$ExternalSyntheticLambda36.f$1 = mainViewModel2;
            File file2 = this.$j;
            mainViewModel$$ExternalSyntheticLambda36.f$0 = file2;
            VarHandle.storeStoreFence();
            String str = mainViewModel2.getProfile().id;
            String str2 = mainViewModel2.getProfile().hash;
            String str3 = mainViewModel2.getInfo().fingerprint;
            String str4 = mainViewModel2.getInfo().kernel;
            String str5 = mainViewModel2.getInfo().slot;
            Application application2 = mainViewModel2.app;
            long jFreeBytes = DeviceKt.freeBytes(application2);
            StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("IMPORT_START app=1.1.399-ue profile=", str, " profileHash=", str2, " fingerprint=");
            ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, str3, " kernel=", str4, " slot=");
            sbM3m.append(str5);
            sbM3m.append(" freeBytes=");
            sbM3m.append(jFreeBytes);
            mainViewModel$$ExternalSyntheticLambda36.invoke(sbM3m.toString());
            EnginePackage enginePackage = this.$engine;
            if (enginePackage == null || (romSourceLoad = enginePackage.archive) == null) {
                romSourceLoad = UnsignedKt.load(application2, mainViewModel2.getProfile());
            }
            ?? json = romSourceLoad.toJson();
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            String str6 = "";
            ref$ObjectRef.element = "";
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            try {
                ContentResolver contentResolver = application2.getContentResolver();
                application = application2;
                uri = uri2;
                mainViewModel = mainViewModel2;
                mainViewModel$$ExternalSyntheticLambda34 = mainViewModel$$ExternalSyntheticLambda36;
                file = file2;
                try {
                    Cursor cursorQuery = contentResolver.query(uri, new String[]{"_display_name", "_size"}, null, null, null);
                    r14 = file;
                    mainViewModel$$ExternalSyntheticLambda35 = mainViewModel$$ExternalSyntheticLambda34;
                    if (cursorQuery != null) {
                        try {
                            if (cursorQuery.moveToFirst()) {
                                int columnIndex = cursorQuery.getColumnIndex("_display_name");
                                int columnIndex2 = cursorQuery.getColumnIndex("_size");
                                if (columnIndex >= 0) {
                                    String string = cursorQuery.getString(columnIndex);
                                    if (string != null) {
                                        str6 = string;
                                    }
                                    ref$ObjectRef.element = str6;
                                }
                                if (columnIndex2 >= 0 && !cursorQuery.isNull(columnIndex2)) {
                                    Long l = new Long(cursorQuery.getLong(columnIndex2));
                                    if (l.longValue() < 0) {
                                        l = null;
                                    }
                                    ref$ObjectRef2.element = l;
                                }
                            }
                            cursorQuery.close();
                            r14 = file;
                            mainViewModel$$ExternalSyntheticLambda35 = mainViewModel$$ExternalSyntheticLambda34;
                        } catch (Throwable th4) {
                            try {
                                throw th4;
                            } catch (Throwable th5) {
                                ResultKt.closeFinally(cursorQuery, th4);
                                throw th5;
                            }
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                    ResultKt.createFailure(th);
                    r14 = file;
                    mainViewModel$$ExternalSyntheticLambda35 = mainViewModel$$ExternalSyntheticLambda34;
                }
            } catch (Throwable th7) {
                th = th7;
                application = application2;
                uri = uri2;
                mainViewModel = mainViewModel2;
                mainViewModel$$ExternalSyntheticLambda34 = mainViewModel$$ExternalSyntheticLambda36;
                file = file2;
            }
            JobStore$$ExternalSyntheticLambda2 jobStore$$ExternalSyntheticLambda2 = new JobStore$$ExternalSyntheticLambda2((byte) 13);
            jobStore$$ExternalSyntheticLambda2.f$0 = mainViewModel;
            jobStore$$ExternalSyntheticLambda2.f$1 = ref$ObjectRef;
            jobStore$$ExternalSyntheticLambda2.f$2 = ref$ObjectRef2;
            VarHandle.storeStoreFence();
            mainViewModel.postMain(jobStore$$ExternalSyntheticLambda2);
            try {
                application.getContentResolver().takePersistableUriPermission(uri, 1);
            } catch (Throwable th8) {
                ResultKt.createFailure(th8);
            }
            SimUpgrade simUpgrade = JobStore.Companion;
            File file3 = new File((File) r14, "rom.uri");
            String string2 = uri.toString();
            string2.getClass();
            SimUpgrade.atomic(file3, string2);
            ?? file4 = new File(application.getCacheDir(), "rom-import.zip");
            ?? r6 = (enginePackage == null || (romSource = enginePackage.archive) == null) ? mainViewModel.getProfile().totalBytes + 1000000 : romSource.bytes;
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            try {
                try {
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = application.getContentResolver().openFileDescriptor(uri, "r");
                    try {
                        try {
                            if (parcelFileDescriptorOpenFileDescriptor == null) {
                                UiTextKt.failText(R.string.error_rom_unreadable, new Object[0]);
                                throw null;
                            }
                            try {
                                try {
                                    Long l2 = new Long(parcelFileDescriptorOpenFileDescriptor.getStatSize());
                                    if (l2.longValue() < 0) {
                                        l2 = null;
                                    }
                                    if (l2 == null) {
                                        try {
                                            l2 = (Long) ref$ObjectRef2.element;
                                        } catch (Throwable th9) {
                                            th = th9;
                                        }
                                    }
                                    ref$ObjectRef2.element = l2;
                                    Long l3 = new Long(parcelFileDescriptorOpenFileDescriptor.getStatSize());
                                    if (l3.longValue() < 0) {
                                        l3 = null;
                                    }
                                    ?? LongValue = l3 != null ? l3.longValue() : r6;
                                    MainViewModel$importRom$2$2$$ExternalSyntheticLambda3 mainViewModel$importRom$2$2$$ExternalSyntheticLambda3 = new MainViewModel$importRom$2$2$$ExternalSyntheticLambda3((byte) 0);
                                    mainViewModel$importRom$2$2$$ExternalSyntheticLambda3.f$0 = mainViewModel;
                                    mainViewModel$importRom$2$2$$ExternalSyntheticLambda3.f$1 = l2;
                                    mainViewModel$importRom$2$2$$ExternalSyntheticLambda3.f$2 = LongValue;
                                    VarHandle.storeStoreFence();
                                    mainViewModel.postMain(mainViewModel$importRom$2$2$$ExternalSyntheticLambda3);
                                    ?? r16 = LongValue;
                                    ?? r27 = r6;
                                    MainViewModel$$ExternalSyntheticLambda34 mainViewModel$$ExternalSyntheticLambda37 = mainViewModel$$ExternalSyntheticLambda35;
                                    try {
                                        mainViewModel$$ExternalSyntheticLambda37.invoke("COPY_START name=" + ref$ObjectRef.element + " providerBytes=" + l2 + " descriptorBytes=" + parcelFileDescriptorOpenFileDescriptor.getStatSize() + " expectedArchiveBytes=" + json.getLong("bytes") + " expectedArchive=" + json.getString("filename"));
                                        if (1 > r16 || r16 > r27) {
                                            UiTextKt.failText(R.string.error_zip_size, new Object[0]);
                                            throw null;
                                        }
                                        if (DeviceKt.freeBytes(application) < j + mainViewModel.getProfile().cowBudget + mainViewModel.getProfile().reserve + r16) {
                                            UiTextKt.failText(R.string.error_import_storage, new Object[0]);
                                            throw null;
                                        }
                                        ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptorOpenFileDescriptor);
                                        try {
                                            FileOutputStream fileOutputStream = new FileOutputStream((File) file4);
                                            try {
                                                byte[] bArr = new byte[1048576];
                                                long j2 = 0;
                                                ?? r5 = file4;
                                                ?? r17 = r16;
                                                while (true) {
                                                    long j3 = j2;
                                                    file4 = r5;
                                                    while (true) {
                                                        r19 = file4;
                                                        try {
                                                            if (new File((File) r14, "cancel.preparation").exists()) {
                                                                try {
                                                                    UiTextKt.failText(R.string.preparation_canceled, new Object[0]);
                                                                    throw null;
                                                                } catch (Throwable th10) {
                                                                    th = th10;
                                                                }
                                                            } else {
                                                                int i = autoCloseInputStream.read(bArr);
                                                                if (i < 0) {
                                                                    ?? r11 = r17;
                                                                    if (parcelFileDescriptorOpenFileDescriptor.getStatSize() >= 0 && j2 != r11) {
                                                                        UiTextKt.failText(R.string.error_zip_truncated, new Object[0]);
                                                                        throw null;
                                                                    }
                                                                    fileOutputStream.getFD().sync();
                                                                    mainViewModel$$ExternalSyntheticLambda37.invoke("COPY_DONE bytes=" + j2);
                                                                    try {
                                                                        fileOutputStream.close();
                                                                        try {
                                                                            autoCloseInputStream.close();
                                                                            try {
                                                                                parcelFileDescriptorOpenFileDescriptor.close();
                                                                                byte[] bArrDigest = messageDigest.digest();
                                                                                bArrDigest.getClass();
                                                                                String strJoinToString$default = ArraysKt.joinToString$default(bArrDigest, new UiTextKt$$ExternalSyntheticLambda0((byte) 11));
                                                                                mainViewModel$$ExternalSyntheticLambda37.invoke("COPY_SHA256 source=" + strJoinToString$default + " expected=" + json.getString("sha256") + " bytes=" + r19.length());
                                                                                if (!strJoinToString$default.equals(json.getString("sha256"))) {
                                                                                    UiTextKt.failText(R.string.error_zip_hash, new Object[0]);
                                                                                    throw null;
                                                                                }
                                                                                mainViewModel$$ExternalSyntheticLambda37.invoke("EXTRACT_START freeBytes=" + DeviceKt.freeBytes(application));
                                                                                MainViewModel$importRom$2$2$$ExternalSyntheticLambda6 mainViewModel$importRom$2$2$$ExternalSyntheticLambda6 = new MainViewModel$importRom$2$2$$ExternalSyntheticLambda6((byte) 0);
                                                                                mainViewModel$importRom$2$2$$ExternalSyntheticLambda6.f$0 = mainViewModel;
                                                                                mainViewModel$importRom$2$2$$ExternalSyntheticLambda6.f$1 = j;
                                                                                VarHandle.storeStoreFence();
                                                                                mainViewModel.postMain(mainViewModel$importRom$2$2$$ExternalSyntheticLambda6);
                                                                                RomProfile profile = mainViewModel.getProfile();
                                                                                MainViewModel$$ExternalSyntheticLambda4 mainViewModel$$ExternalSyntheticLambda4 = new MainViewModel$$ExternalSyntheticLambda4((byte) 20);
                                                                                mainViewModel$$ExternalSyntheticLambda4.f$0 = mainViewModel;
                                                                                VarHandle.storeStoreFence();
                                                                                MainViewModel$importRom$2$2$$ExternalSyntheticLambda1 mainViewModel$importRom$2$2$$ExternalSyntheticLambda1 = new MainViewModel$importRom$2$2$$ExternalSyntheticLambda1((byte) 1);
                                                                                mainViewModel$importRom$2$2$$ExternalSyntheticLambda1.f$0 = r14;
                                                                                VarHandle.storeStoreFence();
                                                                                MainActivityKt$$ExternalSyntheticLambda12 mainActivityKt$$ExternalSyntheticLambda12 = new MainActivityKt$$ExternalSyntheticLambda12((byte) 1);
                                                                                mainActivityKt$$ExternalSyntheticLambda12.f$0 = mainViewModel;
                                                                                VarHandle.storeStoreFence();
                                                                                profile.getClass();
                                                                                r14.getClass();
                                                                                ?? r18 = r14;
                                                                                r15 = r19;
                                                                                mainViewModel$$ExternalSyntheticLambda35 = mainViewModel$$ExternalSyntheticLambda37;
                                                                                try {
                                                                                    DpKt.prepare(r15, profile, r18, mainViewModel$$ExternalSyntheticLambda4, mainViewModel$importRom$2$2$$ExternalSyntheticLambda1, mainViewModel$$ExternalSyntheticLambda35, true, mainActivityKt$$ExternalSyntheticLambda12);
                                                                                    mainViewModel$$ExternalSyntheticLambda37.invoke("CACHE_CLEANUP deleted=" + r15.delete());
                                                                                    SimUpgrade simUpgrade2 = JobStore.Companion;
                                                                                    if (SimUpgrade.rescueSetupHash(mainViewModel.getProfile(), r18) != null) {
                                                                                        MainViewModel$$ExternalSyntheticLambda4 mainViewModel$$ExternalSyntheticLambda5 = new MainViewModel$$ExternalSyntheticLambda4((byte) 19);
                                                                                        mainViewModel$$ExternalSyntheticLambda5.f$0 = mainViewModel;
                                                                                        VarHandle.storeStoreFence();
                                                                                        mainViewModel.postMain(mainViewModel$$ExternalSyntheticLambda5);
                                                                                        ?? store = mainViewModel.getStore();
                                                                                        InputStream inputStreamOpen = application.getAssets().open(mainViewModel.getProfile().rescueSetupAsset);
                                                                                        inputStreamOpen.getClass();
                                                                                        MainViewModel$importRom$2$2$$ExternalSyntheticLambda1 mainViewModel$importRom$2$2$$ExternalSyntheticLambda2 = new MainViewModel$importRom$2$2$$ExternalSyntheticLambda1((byte) 0);
                                                                                        mainViewModel$importRom$2$2$$ExternalSyntheticLambda2.f$0 = r18;
                                                                                        VarHandle.storeStoreFence();
                                                                                        store.prepareRescue(r18, inputStreamOpen, mainViewModel$importRom$2$2$$ExternalSyntheticLambda2);
                                                                                    }
                                                                                    mainViewModel.getStore().markPackageReady(r18);
                                                                                    mainViewModel.invalidatePackageReadyCache();
                                                                                    mainViewModel.log(UiTextKt.text(R.string.status_package_ready, new Integer(mainViewModel.getProfile().images.size()), mainViewModel.getProfile().targetVersion), false);
                                                                                    return Unit.INSTANCE;
                                                                                } catch (Exception e) {
                                                                                    e = e;
                                                                                    json = r18;
                                                                                    r6 = mainViewModel$$ExternalSyntheticLambda35;
                                                                                    r14 = r15;
                                                                                } catch (Throwable th11) {
                                                                                    th = th11;
                                                                                    r6 = mainViewModel$$ExternalSyntheticLambda35;
                                                                                    r14 = r15;
                                                                                    file4 = "CACHE_CLEANUP deleted=";
                                                                                    r6.invoke(((String) file4) + r14.delete());
                                                                                    throw th;
                                                                                }
                                                                            } catch (Exception e2) {
                                                                                e = e2;
                                                                                json = r14;
                                                                                r14 = r19;
                                                                                r6 = mainViewModel$$ExternalSyntheticLambda37;
                                                                            } catch (Throwable th12) {
                                                                                th = th12;
                                                                                r14 = r19;
                                                                                r6 = mainViewModel$$ExternalSyntheticLambda37;
                                                                                file4 = "CACHE_CLEANUP deleted=";
                                                                                r6.invoke(((String) file4) + r14.delete());
                                                                                throw th;
                                                                            }
                                                                        } catch (Throwable th13) {
                                                                            th = th13;
                                                                        }
                                                                    } catch (Throwable th14) {
                                                                        th = th14;
                                                                        th2 = th;
                                                                        try {
                                                                            throw th2;
                                                                        } catch (Throwable th15) {
                                                                            ResultKt.closeFinally(autoCloseInputStream, th2);
                                                                            throw th15;
                                                                        }
                                                                    }
                                                                    SimUpgrade simUpgrade3 = JobStore.Companion;
                                                                    SimUpgrade.atomic(new File((File) json, "import-error.txt"), TuplesKt.stackTraceToString(e));
                                                                    r6.invoke("IMPORT_ERROR freeBytes=" + DeviceKt.freeBytes(application) + " cacheBytes=" + r14.length() + " type=" + e.getClass().getName() + " message=" + e.getMessage());
                                                                    throw e;
                                                                }
                                                                long j4 = j3;
                                                                j2 += (long) i;
                                                                if (j2 > r27) {
                                                                    UiTextKt.failText(R.string.error_zip_large, new Object[0]);
                                                                    throw null;
                                                                }
                                                                try {
                                                                    fileOutputStream.write(bArr, 0, i);
                                                                    messageDigest.update(bArr, 0, i);
                                                                    if (j2 - j4 >= 67108864) {
                                                                        break;
                                                                    }
                                                                    file4 = r19;
                                                                    j3 = j4;
                                                                } catch (Throwable th16) {
                                                                    th3 = th16;
                                                                }
                                                            }
                                                        } catch (Throwable th17) {
                                                            th = th17;
                                                        }
                                                        th3 = th;
                                                        try {
                                                            throw th3;
                                                        } catch (Throwable th18) {
                                                            try {
                                                                ResultKt.closeFinally(fileOutputStream, th3);
                                                                throw th18;
                                                            } catch (Throwable th19) {
                                                                th = th19;
                                                                th2 = th;
                                                                throw th2;
                                                            }
                                                        }
                                                    }
                                                    fileOutputStream.getFD().sync();
                                                    long jFreeBytes2 = DeviceKt.freeBytes(application);
                                                    long j5 = j + mainViewModel.getProfile().cowBudget + mainViewModel.getProfile().reserve;
                                                    long j6 = r17 - j2;
                                                    if (j6 < 0) {
                                                        j6 = 0;
                                                    }
                                                    if (jFreeBytes2 < j5 + j6) {
                                                        UiTextKt.failText(R.string.error_copy_storage, new Object[0]);
                                                        throw null;
                                                    }
                                                    MainViewModel$importRom$2$2$$ExternalSyntheticLambda4 mainViewModel$importRom$2$2$$ExternalSyntheticLambda4 = new MainViewModel$importRom$2$2$$ExternalSyntheticLambda4();
                                                    mainViewModel$importRom$2$2$$ExternalSyntheticLambda4.f$0 = mainViewModel;
                                                    mainViewModel$importRom$2$2$$ExternalSyntheticLambda4.f$1 = j2;
                                                    ?? r12 = r17;
                                                    mainViewModel$importRom$2$2$$ExternalSyntheticLambda4.f$2 = r12;
                                                    VarHandle.storeStoreFence();
                                                    mainViewModel.postMain(mainViewModel$importRom$2$2$$ExternalSyntheticLambda4);
                                                    r17 = r12;
                                                    r5 = r19;
                                                }
                                            } catch (Throwable th20) {
                                                th = th20;
                                            }
                                        } catch (Throwable th21) {
                                            th = th21;
                                        }
                                    } catch (Throwable th22) {
                                        th = th22;
                                    }
                                } catch (Throwable th23) {
                                    th = th23;
                                }
                            } catch (Throwable th24) {
                                th = th24;
                            }
                            th = th;
                            try {
                                throw th;
                            } catch (Throwable th25) {
                                ResultKt.closeFinally(parcelFileDescriptorOpenFileDescriptor, th);
                                throw th25;
                            }
                        } catch (Exception e3) {
                            e = e3;
                        }
                    } catch (Throwable th26) {
                        th = th26;
                    }
                } catch (Throwable th27) {
                    th = th27;
                    r6.invoke(((String) file4) + r14.delete());
                    throw th;
                }
            } catch (Exception e4) {
                e = e4;
                json = r14;
                r6 = mainViewModel$$ExternalSyntheticLambda35;
                r14 = file4;
            } catch (Throwable th28) {
                th = th28;
                r15 = file4;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$importRom$2(MainViewModel mainViewModel, File file, Uri uri, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mainViewModel;
        this.$existingJob = file;
        this.$uri = uri;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MainViewModel$importRom$2(this.this$0, this.$existingJob, this.$uri, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MainViewModel$importRom$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b3 A[Catch: all -> 0x0033, Exception -> 0x0043, TryCatch #1 {Exception -> 0x0043, blocks: (B:16:0x003e, B:67:0x0180, B:21:0x0050, B:64:0x0152, B:25:0x0060, B:56:0x011d, B:58:0x0121, B:60:0x0126, B:59:0x0124, B:30:0x0076, B:41:0x00a6, B:43:0x00b3, B:45:0x00b9, B:48:0x00c9, B:52:0x0101, B:71:0x0198, B:31:0x007d, B:37:0x008e, B:34:0x0084), top: B:91:0x000e, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0121 A[Catch: all -> 0x0033, Exception -> 0x0043, TryCatch #1 {Exception -> 0x0043, blocks: (B:16:0x003e, B:67:0x0180, B:21:0x0050, B:64:0x0152, B:25:0x0060, B:56:0x011d, B:58:0x0121, B:60:0x0126, B:59:0x0124, B:30:0x0076, B:41:0x00a6, B:43:0x00b3, B:45:0x00b9, B:48:0x00c9, B:52:0x0101, B:71:0x0198, B:31:0x007d, B:37:0x008e, B:34:0x0084), top: B:91:0x000e, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0124 A[Catch: all -> 0x0033, Exception -> 0x0043, TryCatch #1 {Exception -> 0x0043, blocks: (B:16:0x003e, B:67:0x0180, B:21:0x0050, B:64:0x0152, B:25:0x0060, B:56:0x011d, B:58:0x0121, B:60:0x0126, B:59:0x0124, B:30:0x0076, B:41:0x00a6, B:43:0x00b3, B:45:0x00b9, B:48:0x00c9, B:52:0x0101, B:71:0x0198, B:31:0x007d, B:37:0x008e, B:34:0x0084), top: B:91:0x000e, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x014d  */
    /* JADX WARN: Code duplicated, block: B:63:0x014f  */
    /* JADX WARN: Code duplicated, block: B:66:0x017e  */
    /* JADX WARN: Code duplicated, block: B:67:0x0180 A[Catch: all -> 0x0033, Exception -> 0x0043, TRY_LEAVE, TryCatch #1 {Exception -> 0x0043, blocks: (B:16:0x003e, B:67:0x0180, B:21:0x0050, B:64:0x0152, B:25:0x0060, B:56:0x011d, B:58:0x0121, B:60:0x0126, B:59:0x0124, B:30:0x0076, B:41:0x00a6, B:43:0x00b3, B:45:0x00b9, B:48:0x00c9, B:52:0x0101, B:71:0x0198, B:31:0x007d, B:37:0x008e, B:34:0x0084), top: B:91:0x000e, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01fc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:89:0x020e A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objWithContext;
        MainViewModel mainViewModel;
        Object objWithContext2;
        RomProfile romProfile;
        boolean z;
        EnginePackage enginePackage;
        long j;
        boolean z2;
        Object objWithContext3;
        EnginePackage enginePackage2;
        DefaultIoScheduler defaultIoScheduler;
        AnonymousClass2 anonymousClass2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        byte b = this.label;
        Unit unit = Unit.INSTANCE;
        Continuation continuation = null;
        MainViewModel mainViewModel2 = this.this$0;
        try {
            try {
                switch (b) {
                    case ShellDaemon.$stable /* 0 */:
                        ResultKt.throwOnFailure(obj);
                        this.label = (byte) 1;
                        if (mainViewModel2.requireFullRuntimeBound(this) != coroutineSingletons) {
                            DefaultScheduler defaultScheduler = Dispatchers.Default;
                            DefaultIoScheduler defaultIoScheduler2 = DefaultIoScheduler.INSTANCE;
                            MainViewModel.C00462.AnonymousClass1 anonymousClass1 = new MainViewModel.C00462.AnonymousClass1(mainViewModel2, null, (byte) 13);
                            this.L$0 = mainViewModel2;
                            this.label = (byte) 2;
                            objWithContext = DelayKt.withContext(defaultIoScheduler2, anonymousClass1, this);
                            if (objWithContext == coroutineSingletons) {
                                mainViewModel = mainViewModel2;
                                mainViewModel.setInfo((DeviceInfo) objWithContext);
                                if (mainViewModel2.getProfile().copiesDevice && mainViewModel2.getCanPrepareRom() && DeviceKt.bootStateAllowed(mainViewModel2.getInfo(), mainViewModel2.getProfile())) {
                                    mainViewModel2.setScreen(Screen.Prepare);
                                    mainViewModel2.setProgress(0.0f);
                                    mainViewModel2.setRootProbed(false);
                                    mainViewModel2.startPrepStage(0L, 0);
                                    mainViewModel2.setStatus(UiTextKt.text(R.string.status_open_rom, new Object[0]));
                                    mainViewModel2.setImportName("");
                                    mainViewModel2.setImportBytes(null);
                                    mainViewModel2.setDryRunPassed(false);
                                    RomProfile profile = mainViewModel2.getProfile();
                                    boolean z3 = profile.wipeData;
                                    boolean z4 = profile.optionalWipe;
                                    boolean selectedWipe = mainViewModel2.getSelectedWipe();
                                    if (!z4) {
                                        selectedWipe = z3;
                                    }
                                    DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                                    DefaultIoScheduler defaultIoScheduler3 = DefaultIoScheduler.INSTANCE;
                                    MainViewModel$importRom$2$engine$1 mainViewModel$importRom$2$engine$1 = new MainViewModel$importRom$2$engine$1(mainViewModel2, profile, selectedWipe, continuation, (byte) 0);
                                    this.L$0 = profile;
                                    this.Z$0 = selectedWipe;
                                    this.label = (byte) 4;
                                    objWithContext2 = DelayKt.withContext(defaultIoScheduler3, mainViewModel$importRom$2$engine$1, this);
                                    if (objWithContext2 != coroutineSingletons) {
                                        romProfile = profile;
                                        z = selectedWipe;
                                        enginePackage = (EnginePackage) objWithContext2;
                                        if (enginePackage != null) {
                                            j = enginePackage.unpackedBytes;
                                        } else {
                                            j = romProfile.totalBytes;
                                        }
                                        DefaultScheduler defaultScheduler3 = Dispatchers.Default;
                                        DefaultIoScheduler defaultIoScheduler4 = DefaultIoScheduler.INSTANCE;
                                        MainActivityKt$App$2$1 mainActivityKt$App$2$1 = new MainActivityKt$App$2$1(this.$existingJob, romProfile, this.this$0, z, enginePackage, (Continuation) null);
                                        z2 = z;
                                        this.L$0 = null;
                                        this.L$1 = enginePackage;
                                        this.Z$0 = z2;
                                        this.J$0 = j;
                                        this.label = (byte) 5;
                                        objWithContext3 = DelayKt.withContext(defaultIoScheduler4, mainActivityKt$App$2$1, this);
                                        if (objWithContext3 == coroutineSingletons) {
                                            enginePackage2 = enginePackage;
                                            long j2 = j;
                                            File file = (File) objWithContext3;
                                            mainViewModel2.jobReconciler.resetLogCursorSync();
                                            DefaultScheduler defaultScheduler4 = Dispatchers.Default;
                                            defaultIoScheduler = DefaultIoScheduler.INSTANCE;
                                            anonymousClass2 = new AnonymousClass2(this.this$0, enginePackage2, file, this.$uri, j2, null);
                                            this.L$0 = null;
                                            this.L$1 = null;
                                            this.Z$0 = z2;
                                            this.J$0 = j2;
                                            this.label = (byte) 6;
                                            if (DelayKt.withContext(defaultIoScheduler, anonymousClass2, this) != coroutineSingletons) {
                                                mainViewModel2.setPackageReady(true);
                                                mainViewModel2.runChecks();
                                                mainViewModel2.setOperationBusy(false);
                                                this.L$0 = null;
                                                this.L$1 = null;
                                                this.label = (byte) 7;
                                                if (mainViewModel2.refreshUiDiskSnapshot(this) != coroutineSingletons) {
                                                    return unit;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    mainViewModel2.setError(UiTextKt.text(R.string.error_zip_unsupported, new Object[0]));
                                    mainViewModel2.setOperationBusy(false);
                                    this.L$0 = unit;
                                    this.label = (byte) 3;
                                    if (mainViewModel2.refreshUiDiskSnapshot(this) == coroutineSingletons) {
                                        return unit;
                                    }
                                }
                            }
                        }
                        return coroutineSingletons;
                    case 1:
                        ResultKt.throwOnFailure(obj);
                        DefaultScheduler defaultScheduler5 = Dispatchers.Default;
                        DefaultIoScheduler defaultIoScheduler5 = DefaultIoScheduler.INSTANCE;
                        MainViewModel.C00462.AnonymousClass1 anonymousClass3 = new MainViewModel.C00462.AnonymousClass1(mainViewModel2, null, (byte) 13);
                        this.L$0 = mainViewModel2;
                        this.label = (byte) 2;
                        objWithContext = DelayKt.withContext(defaultIoScheduler5, anonymousClass3, this);
                        if (objWithContext == coroutineSingletons) {
                            mainViewModel = mainViewModel2;
                            mainViewModel.setInfo((DeviceInfo) objWithContext);
                            if (mainViewModel2.getProfile().copiesDevice) {
                            }
                            mainViewModel2.setError(UiTextKt.text(R.string.error_zip_unsupported, new Object[0]));
                            mainViewModel2.setOperationBusy(false);
                            this.L$0 = unit;
                            this.label = (byte) 3;
                            if (mainViewModel2.refreshUiDiskSnapshot(this) == coroutineSingletons) {
                                return unit;
                            }
                            break;
                        }
                        return coroutineSingletons;
                    case 2:
                        MainViewModel mainViewModel3 = (MainViewModel) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        mainViewModel = mainViewModel3;
                        objWithContext = obj;
                        mainViewModel.setInfo((DeviceInfo) objWithContext);
                        if (mainViewModel2.getProfile().copiesDevice) {
                            break;
                        }
                        mainViewModel2.setError(UiTextKt.text(R.string.error_zip_unsupported, new Object[0]));
                        mainViewModel2.setOperationBusy(false);
                        this.L$0 = unit;
                        this.label = (byte) 3;
                        if (mainViewModel2.refreshUiDiskSnapshot(this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        return unit;
                    case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                        Unit unit2 = (Unit) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        return unit2;
                    case 4:
                        boolean z5 = this.Z$0;
                        RomProfile romProfile2 = (RomProfile) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        z = z5;
                        romProfile = romProfile2;
                        objWithContext2 = obj;
                        enginePackage = (EnginePackage) objWithContext2;
                        if (enginePackage != null) {
                            j = enginePackage.unpackedBytes;
                        } else {
                            j = romProfile.totalBytes;
                        }
                        DefaultScheduler defaultScheduler6 = Dispatchers.Default;
                        DefaultIoScheduler defaultIoScheduler6 = DefaultIoScheduler.INSTANCE;
                        MainActivityKt$App$2$1 mainActivityKt$App$2$2 = new MainActivityKt$App$2$1(this.$existingJob, romProfile, this.this$0, z, enginePackage, (Continuation) null);
                        z2 = z;
                        this.L$0 = null;
                        this.L$1 = enginePackage;
                        this.Z$0 = z2;
                        this.J$0 = j;
                        this.label = (byte) 5;
                        objWithContext3 = DelayKt.withContext(defaultIoScheduler6, mainActivityKt$App$2$2, this);
                        if (objWithContext3 == coroutineSingletons) {
                            enginePackage2 = enginePackage;
                            long j3 = j;
                            File file2 = (File) objWithContext3;
                            mainViewModel2.jobReconciler.resetLogCursorSync();
                            DefaultScheduler defaultScheduler7 = Dispatchers.Default;
                            defaultIoScheduler = DefaultIoScheduler.INSTANCE;
                            anonymousClass2 = new AnonymousClass2(this.this$0, enginePackage2, file2, this.$uri, j3, null);
                            this.L$0 = null;
                            this.L$1 = null;
                            this.Z$0 = z2;
                            this.J$0 = j3;
                            this.label = (byte) 6;
                            if (DelayKt.withContext(defaultIoScheduler, anonymousClass2, this) != coroutineSingletons) {
                                mainViewModel2.setPackageReady(true);
                                mainViewModel2.runChecks();
                                mainViewModel2.setOperationBusy(false);
                                this.L$0 = null;
                                this.L$1 = null;
                                this.label = (byte) 7;
                                if (mainViewModel2.refreshUiDiskSnapshot(this) != coroutineSingletons) {
                                    return unit;
                                }
                            }
                        }
                        return coroutineSingletons;
                    case 5:
                        j = this.J$0;
                        z2 = this.Z$0;
                        EnginePackage enginePackage3 = this.L$1;
                        ResultKt.throwOnFailure(obj);
                        enginePackage2 = enginePackage3;
                        objWithContext3 = obj;
                        long j4 = j;
                        File file3 = (File) objWithContext3;
                        mainViewModel2.jobReconciler.resetLogCursorSync();
                        DefaultScheduler defaultScheduler8 = Dispatchers.Default;
                        defaultIoScheduler = DefaultIoScheduler.INSTANCE;
                        anonymousClass2 = new AnonymousClass2(this.this$0, enginePackage2, file3, this.$uri, j4, null);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.Z$0 = z2;
                        this.J$0 = j4;
                        this.label = (byte) 6;
                        if (DelayKt.withContext(defaultIoScheduler, anonymousClass2, this) != coroutineSingletons) {
                            mainViewModel2.setPackageReady(true);
                            mainViewModel2.runChecks();
                            mainViewModel2.setOperationBusy(false);
                            this.L$0 = null;
                            this.L$1 = null;
                            this.label = (byte) 7;
                            if (mainViewModel2.refreshUiDiskSnapshot(this) != coroutineSingletons) {
                                return unit;
                            }
                        }
                        return coroutineSingletons;
                    case 6:
                        ResultKt.throwOnFailure(obj);
                        mainViewModel2.setPackageReady(true);
                        mainViewModel2.runChecks();
                        mainViewModel2.setOperationBusy(false);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = (byte) 7;
                        if (mainViewModel2.refreshUiDiskSnapshot(this) != coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        return unit;
                    case 7:
                        ResultKt.throwOnFailure(obj);
                        return unit;
                    case 8:
                        ResultKt.throwOnFailure(obj);
                        mainViewModel2.setScreen(Screen.Home);
                        mainViewModel2.setOperationBusy(false);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = (byte) 9;
                        if (mainViewModel2.refreshUiDiskSnapshot(this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        return unit;
                    case 9:
                        ResultKt.throwOnFailure(obj);
                        return unit;
                    case 10:
                        Throwable th = (Throwable) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        throw th;
                    default:
                        Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            } catch (Exception e) {
                mainViewModel2.setError(UiTextKt.userText(e));
                File job = mainViewModel2.getJob();
                if (job != null && !new File(job, "quarantine.requested").exists()) {
                    DefaultScheduler defaultScheduler9 = Dispatchers.Default;
                    DefaultIoScheduler defaultIoScheduler7 = DefaultIoScheduler.INSTANCE;
                    MainViewModel.C00462.C00042 c00042 = new MainViewModel.C00462.C00042(job, null, (byte) 2);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = (byte) 8;
                    if (DelayKt.withContext(defaultIoScheduler7, c00042, this) == coroutineSingletons) {
                    }
                }
                return coroutineSingletons;
            }
        } catch (Throwable th2) {
            mainViewModel2.setOperationBusy(false);
            this.L$0 = th2;
            this.L$1 = null;
            this.label = (byte) 10;
            if (mainViewModel2.refreshUiDiskSnapshot(this) != coroutineSingletons) {
                throw th2;
            }
        }
    }
}
