package com.xuannguyen.cmtoppo;

import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.ErrorReport;
import com.xuannguyen.cmtoppo.core.JobStore;
import com.xuannguyen.cmtoppo.core.LedgerQuery;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.RootLog$$ExternalSyntheticLambda0;
import com.xuannguyen.cmtoppo.core.RuntimePackage;
import com.xuannguyen.cmtoppo.core.SessionLedger;
import com.xuannguyen.cmtoppo.core.ShellBroker;
import com.xuannguyen.cmtoppo.core.SimUpgrade;
import com.xuannguyen.cmtoppo.core.SupportArchive;
import com.xuannguyen.cmtoppo.core.SupportArchive$$ExternalSyntheticLambda2;
import com.xuannguyen.cmtoppo.core.SupportBundle;
import com.xuannguyen.cmtoppo.ui.KitKt$$ExternalSyntheticLambda27;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.lang.invoke.VarHandle;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FileTreeWalk;
import kotlin.io.FileWalkDirection;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.FilteringSequence;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainViewModel$exportLogs$1$warnings$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ JSONObject $boot;
    public final /* synthetic */ File $diagnostic;
    public final /* synthetic */ AppError $failure;
    public final /* synthetic */ File $j;
    public final /* synthetic */ File $out;
    public final /* synthetic */ RomProfile $selected;
    public final /* synthetic */ String $step;
    public /* synthetic */ Object L$0;
    public SupportArchive L$2;
    public File L$3;
    public File L$4;
    public byte label;
    public final /* synthetic */ MainViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$exportLogs$1$warnings$1(File file, File file2, MainViewModel mainViewModel, File file3, RomProfile romProfile, AppError appError, String str, JSONObject jSONObject, Continuation continuation) {
        super(2, continuation);
        this.$diagnostic = file;
        this.$out = file2;
        this.this$0 = mainViewModel;
        this.$j = file3;
        this.$selected = romProfile;
        this.$failure = appError;
        this.$step = str;
        this.$boot = jSONObject;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MainViewModel$exportLogs$1$warnings$1 mainViewModel$exportLogs$1$warnings$1 = new MainViewModel$exportLogs$1$warnings$1(this.$diagnostic, this.$out, this.this$0, this.$j, this.$selected, this.$failure, this.$step, this.$boot, continuation);
        mainViewModel$exportLogs$1$warnings$1.L$0 = obj;
        return mainViewModel$exportLogs$1$warnings$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MainViewModel$exportLogs$1$warnings$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0133 A[Catch: all -> 0x017b, TryCatch #4 {all -> 0x017b, blocks: (B:29:0x00fd, B:30:0x012a, B:32:0x0133, B:34:0x0143, B:36:0x0159, B:39:0x0165, B:41:0x016d, B:52:0x0195, B:54:0x019f, B:57:0x01a9, B:60:0x01c3, B:59:0x01b1, B:46:0x0181, B:49:0x018d, B:62:0x01d3, B:63:0x01da, B:68:0x01df, B:69:0x01e2, B:70:0x01e3, B:71:0x01ea, B:72:0x01eb, B:35:0x0152, B:74:0x020a, B:75:0x022a, B:77:0x0230), top: B:91:0x00fd, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0143 A[Catch: all -> 0x017b, TryCatch #4 {all -> 0x017b, blocks: (B:29:0x00fd, B:30:0x012a, B:32:0x0133, B:34:0x0143, B:36:0x0159, B:39:0x0165, B:41:0x016d, B:52:0x0195, B:54:0x019f, B:57:0x01a9, B:60:0x01c3, B:59:0x01b1, B:46:0x0181, B:49:0x018d, B:62:0x01d3, B:63:0x01da, B:68:0x01df, B:69:0x01e2, B:70:0x01e3, B:71:0x01ea, B:72:0x01eb, B:35:0x0152, B:74:0x020a, B:75:0x022a, B:77:0x0230), top: B:91:0x00fd, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0152 A[Catch: all -> 0x017b, TRY_LEAVE, TryCatch #4 {all -> 0x017b, blocks: (B:29:0x00fd, B:30:0x012a, B:32:0x0133, B:34:0x0143, B:36:0x0159, B:39:0x0165, B:41:0x016d, B:52:0x0195, B:54:0x019f, B:57:0x01a9, B:60:0x01c3, B:59:0x01b1, B:46:0x0181, B:49:0x018d, B:62:0x01d3, B:63:0x01da, B:68:0x01df, B:69:0x01e2, B:70:0x01e3, B:71:0x01ea, B:72:0x01eb, B:35:0x0152, B:74:0x020a, B:75:0x022a, B:77:0x0230), top: B:91:0x00fd, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0163  */
    /* JADX WARN: Code duplicated, block: B:46:0x0181 A[Catch: all -> 0x017b, Exception -> 0x017f, TRY_LEAVE, TryCatch #1 {Exception -> 0x017f, blocks: (B:36:0x0159, B:39:0x0165, B:41:0x016d, B:46:0x0181, B:49:0x018d, B:62:0x01d3, B:63:0x01da, B:68:0x01df, B:69:0x01e2, B:70:0x01e3, B:71:0x01ea), top: B:86:0x0159, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x01b1 A[Catch: all -> 0x017b, TryCatch #4 {all -> 0x017b, blocks: (B:29:0x00fd, B:30:0x012a, B:32:0x0133, B:34:0x0143, B:36:0x0159, B:39:0x0165, B:41:0x016d, B:52:0x0195, B:54:0x019f, B:57:0x01a9, B:60:0x01c3, B:59:0x01b1, B:46:0x0181, B:49:0x018d, B:62:0x01d3, B:63:0x01da, B:68:0x01df, B:69:0x01e2, B:70:0x01e3, B:71:0x01ea, B:72:0x01eb, B:35:0x0152, B:74:0x020a, B:75:0x022a, B:77:0x0230), top: B:91:0x00fd, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x020a A[Catch: all -> 0x017b, TryCatch #4 {all -> 0x017b, blocks: (B:29:0x00fd, B:30:0x012a, B:32:0x0133, B:34:0x0143, B:36:0x0159, B:39:0x0165, B:41:0x016d, B:52:0x0195, B:54:0x019f, B:57:0x01a9, B:60:0x01c3, B:59:0x01b1, B:46:0x0181, B:49:0x018d, B:62:0x01d3, B:63:0x01da, B:68:0x01df, B:69:0x01e2, B:70:0x01e3, B:71:0x01ea, B:72:0x01eb, B:35:0x0152, B:74:0x020a, B:75:0x022a, B:77:0x0230), top: B:91:0x00fd, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0230 A[Catch: all -> 0x017b, TRY_LEAVE, TryCatch #4 {all -> 0x017b, blocks: (B:29:0x00fd, B:30:0x012a, B:32:0x0133, B:34:0x0143, B:36:0x0159, B:39:0x0165, B:41:0x016d, B:52:0x0195, B:54:0x019f, B:57:0x01a9, B:60:0x01c3, B:59:0x01b1, B:46:0x0181, B:49:0x018d, B:62:0x01d3, B:63:0x01da, B:68:0x01df, B:69:0x01e2, B:70:0x01e3, B:71:0x01ea, B:72:0x01eb, B:35:0x0152, B:74:0x020a, B:75:0x022a, B:77:0x0230), top: B:91:0x00fd, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0208 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x01e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x01d3 A[SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objCreateFailure;
        File file;
        Object objCollectReport;
        SupportArchive supportArchive;
        JSONObject jSONObject;
        ArrayList arrayList;
        boolean z;
        ZipOutputStream zipOutputStream;
        Iterator it;
        FilteringSequence.AnonymousClass1 anonymousClass1;
        File file2;
        File fileRelativeTo;
        char c;
        String path;
        FileInputStream fileInputStream;
        byte[] nBytes;
        Object objCollectDiagnostics;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        byte b = this.label;
        MainViewModel mainViewModel = this.this$0;
        File file3 = this.$diagnostic;
        try {
            if (b == 0) {
                ResultKt.throwOnFailure(obj);
                SimUpgrade simUpgrade = JobStore.Companion;
                SimUpgrade.atomic(new File(file3, "device.txt"), DeviceKt.readDeviceInfo(null).toString());
                ShellBroker shellBroker = mainViewModel.broker;
                RuntimePackage runtimePackage = mainViewModel.getProfile().runtime;
                this.L$0 = null;
                this.label = (byte) 1;
                objCollectDiagnostics = shellBroker.collectDiagnostics(runtimePackage, "", this);
                if (objCollectDiagnostics == coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (b == 1) {
                ResultKt.throwOnFailure(obj);
                objCollectDiagnostics = obj;
            } else {
                if (b != 2) {
                    Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                File file4 = this.L$4;
                file3 = this.L$3;
                supportArchive = this.L$2;
                ResultKt.throwOnFailure(obj);
                file = file4;
                objCollectReport = obj;
            }
            jSONObject = (JSONObject) objCollectReport;
            supportArchive.getClass();
            file3.getClass();
            file.getClass();
            arrayList = new ArrayList();
            File parentFile = file.getParentFile();
            parentFile.getClass();
            parentFile.mkdirs();
            Regex regex = SessionLedger.HEX64;
            z = SessionLedger.project(SessionLedger.scanDiskFacts(file3), new LedgerQuery(null, null, 0, null, "", null, false, null, null, 4079)).isOem;
            zipOutputStream = new ZipOutputStream(new FileOutputStream(file));
            try {
                FileWalkDirection fileWalkDirection = FileWalkDirection.TOP_DOWN;
                RootLog$$ExternalSyntheticLambda0 rootLog$$ExternalSyntheticLambda0 = new RootLog$$ExternalSyntheticLambda0((byte) 18);
                KitKt$$ExternalSyntheticLambda27 kitKt$$ExternalSyntheticLambda27 = new KitKt$$ExternalSyntheticLambda27((byte) 18);
                kitKt$$ExternalSyntheticLambda27.f$0 = arrayList;
                kitKt$$ExternalSyntheticLambda27.f$1 = file3;
                VarHandle.storeStoreFence();
                FileTreeWalk fileTreeWalk = new FileTreeWalk(file3, fileWalkDirection, rootLog$$ExternalSyntheticLambda0, kitKt$$ExternalSyntheticLambda27);
                SupportArchive$$ExternalSyntheticLambda2 supportArchive$$ExternalSyntheticLambda2 = new SupportArchive$$ExternalSyntheticLambda2();
                supportArchive$$ExternalSyntheticLambda2.f$0 = z;
                VarHandle.storeStoreFence();
                it = new FilteringSequence(fileTreeWalk, true, supportArchive$$ExternalSyntheticLambda2).iterator();
                while (true) {
                    anonymousClass1 = (FilteringSequence.AnonymousClass1) it;
                    if (anonymousClass1.hasNext()) {
                        if (jSONObject != null) {
                            zipOutputStream.putNextEntry(new ZipEntry("report.json"));
                            String string = jSONObject.toString();
                            string.getClass();
                            byte[] bytes = string.getBytes(Charsets.UTF_8);
                            bytes.getClass();
                            zipOutputStream.write(bytes);
                            zipOutputStream.closeEntry();
                        }
                        if (!arrayList.isEmpty()) {
                            zipOutputStream.putNextEntry(new ZipEntry("_export_warnings.txt"));
                            byte[] bytes2 = CollectionsKt.joinToString$default(arrayList, "\n", null, null, null, 62).getBytes(Charsets.UTF_8);
                            bytes2.getClass();
                            zipOutputStream.write(bytes2);
                            zipOutputStream.closeEntry();
                        }
                        zipOutputStream.close();
                        return arrayList;
                    }
                    file2 = (File) anonymousClass1.next();
                    fileRelativeTo = FilesKt.relativeTo(file2, file3);
                    c = File.separatorChar;
                    if (c != '/') {
                        String path2 = fileRelativeTo.getPath();
                        path2.getClass();
                        path = path2.replace(c, '/');
                        path.getClass();
                    } else {
                        path = fileRelativeTo.getPath();
                        path.getClass();
                    }
                    try {
                        if (!Files.isSymbolicLink(file2.toPath())) {
                            throw new IllegalStateException("Symbolic link excluded");
                        }
                        if (z || !SupportBundle.engineFiles.contains(path)) {
                            fileInputStream = new FileInputStream(file2);
                            try {
                                nBytes = fileInputStream.readNBytes(16777217);
                                fileInputStream.close();
                                if (nBytes.length > 16777216) {
                                    throw new IllegalStateException("File exceeds 16 MiB");
                                }
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    ResultKt.closeFinally(fileInputStream, th);
                                    throw th2;
                                }
                            }
                        } else {
                            nBytes = SupportBundle.engineEvidence(file2).getBytes(Charsets.UTF_8);
                            nBytes.getClass();
                        }
                        List list = ErrorReport.files;
                        String lowerPath = path.toLowerCase(java.util.Locale.ROOT);
                        boolean isTextLike = lowerPath.endsWith(".txt") || lowerPath.endsWith(".log") || lowerPath.endsWith(".json") || lowerPath.endsWith(".wire") || lowerPath.endsWith(".prop") || lowerPath.endsWith(".sh") || lowerPath.endsWith(".xml") || lowerPath.endsWith(".conf") || lowerPath.endsWith(".ini");
                        if (isTextLike || ErrorReport.files.contains(path) || SupportBundle.vivoDiagnosticFiles.contains(path) || (z && SupportBundle.criticalFiles.contains(path))) {
                            Charset charset = Charsets.UTF_8;
                            nBytes = ErrorReport.redact$app(new String(nBytes, charset)).getBytes(charset);
                            nBytes.getClass();
                        }
                        zipOutputStream.putNextEntry(new ZipEntry(path));
                        zipOutputStream.write(nBytes);
                        zipOutputStream.closeEntry();
                    } catch (Exception e) {
                        arrayList.add(path + ": " + e.getMessage());
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    ResultKt.closeFinally(zipOutputStream, th3);
                    throw th4;
                }
            }
            objCreateFailure = (String) objCollectDiagnostics;
        } catch (Throwable th5) {
            objCreateFailure = ResultKt.createFailure(th5);
        }
        Throwable thM691exceptionOrNullimpl = Result.m691exceptionOrNullimpl(objCreateFailure);
        if (thM691exceptionOrNullimpl != null) {
            objCreateFailure = UiTextKt.text(R.string.error_diagnostic, UiTextKt.userText(thM691exceptionOrNullimpl)).resolve(mainViewModel.app);
        }
        SimUpgrade simUpgrade2 = JobStore.Companion;
        SimUpgrade.atomic(new File(file3, "compatibility.txt"), (String) objCreateFailure);
        SupportArchive supportArchive2 = SupportArchive.INSTANCE;
        JSONObject jSONObject2 = this.$boot;
        jSONObject2.getClass();
        this.L$0 = null;
        this.L$2 = supportArchive2;
        this.L$3 = file3;
        file = this.$out;
        this.L$4 = file;
        this.label = (byte) 2;
        objCollectReport = this.this$0.collectReport(this.$j, this.$selected, this.$failure, this.$step, jSONObject2, this);
        if (objCollectReport != coroutineSingletons) {
            supportArchive = supportArchive2;
            jSONObject = (JSONObject) objCollectReport;
            supportArchive.getClass();
            file3.getClass();
            file.getClass();
            arrayList = new ArrayList();
            File parentFile2 = file.getParentFile();
            parentFile2.getClass();
            parentFile2.mkdirs();
            Regex regex2 = SessionLedger.HEX64;
            z = SessionLedger.project(SessionLedger.scanDiskFacts(file3), new LedgerQuery(null, null, 0, null, "", null, false, null, null, 4079)).isOem;
            zipOutputStream = new ZipOutputStream(new FileOutputStream(file));
            FileWalkDirection fileWalkDirection2 = FileWalkDirection.TOP_DOWN;
            RootLog$$ExternalSyntheticLambda0 rootLog$$ExternalSyntheticLambda1 = new RootLog$$ExternalSyntheticLambda0((byte) 18);
            KitKt$$ExternalSyntheticLambda27 kitKt$$ExternalSyntheticLambda28 = new KitKt$$ExternalSyntheticLambda27((byte) 18);
            kitKt$$ExternalSyntheticLambda28.f$0 = arrayList;
            kitKt$$ExternalSyntheticLambda28.f$1 = file3;
            VarHandle.storeStoreFence();
            FileTreeWalk fileTreeWalk2 = new FileTreeWalk(file3, fileWalkDirection2, rootLog$$ExternalSyntheticLambda1, kitKt$$ExternalSyntheticLambda28);
            SupportArchive$$ExternalSyntheticLambda2 supportArchive$$ExternalSyntheticLambda3 = new SupportArchive$$ExternalSyntheticLambda2();
            supportArchive$$ExternalSyntheticLambda3.f$0 = z;
            VarHandle.storeStoreFence();
            it = new FilteringSequence(fileTreeWalk2, true, supportArchive$$ExternalSyntheticLambda3).iterator();
            while (true) {
                anonymousClass1 = (FilteringSequence.AnonymousClass1) it;
                if (anonymousClass1.hasNext()) {
                    if (jSONObject != null) {
                        zipOutputStream.putNextEntry(new ZipEntry("report.json"));
                        String string2 = jSONObject.toString();
                        string2.getClass();
                        byte[] bytes3 = string2.getBytes(Charsets.UTF_8);
                        bytes3.getClass();
                        zipOutputStream.write(bytes3);
                        zipOutputStream.closeEntry();
                    }
                    if (!arrayList.isEmpty()) {
                        zipOutputStream.putNextEntry(new ZipEntry("_export_warnings.txt"));
                        byte[] bytes4 = CollectionsKt.joinToString$default(arrayList, "\n", null, null, null, 62).getBytes(Charsets.UTF_8);
                        bytes4.getClass();
                        zipOutputStream.write(bytes4);
                        zipOutputStream.closeEntry();
                    }
                    zipOutputStream.close();
                    return arrayList;
                }
                file2 = (File) anonymousClass1.next();
                fileRelativeTo = FilesKt.relativeTo(file2, file3);
                c = File.separatorChar;
                if (c != '/') {
                    String path3 = fileRelativeTo.getPath();
                    path3.getClass();
                    path = path3.replace(c, '/');
                    path.getClass();
                } else {
                    path = fileRelativeTo.getPath();
                    path.getClass();
                }
                if (!Files.isSymbolicLink(file2.toPath())) {
                    throw new IllegalStateException("Symbolic link excluded");
                }
                if (z) {
                    fileInputStream = new FileInputStream(file2);
                    nBytes = fileInputStream.readNBytes(16777217);
                    fileInputStream.close();
                    if (nBytes.length > 16777216) {
                        throw new IllegalStateException("File exceeds 16 MiB");
                    }
                } else {
                    fileInputStream = new FileInputStream(file2);
                    nBytes = fileInputStream.readNBytes(16777217);
                    fileInputStream.close();
                    if (nBytes.length > 16777216) {
                        throw new IllegalStateException("File exceeds 16 MiB");
                    }
                }
                List list2 = ErrorReport.files;
                if (ErrorReport.files.contains(path)) {
                    Charset charset2 = Charsets.UTF_8;
                    nBytes = ErrorReport.redact$app(new String(nBytes, charset2)).getBytes(charset2);
                    nBytes.getClass();
                } else {
                    Charset charset3 = Charsets.UTF_8;
                    nBytes = ErrorReport.redact$app(new String(nBytes, charset3)).getBytes(charset3);
                    nBytes.getClass();
                }
                zipOutputStream.putNextEntry(new ZipEntry(path));
                zipOutputStream.write(nBytes);
                zipOutputStream.closeEntry();
            }
        }
        return coroutineSingletons;
    }
}
