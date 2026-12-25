package com.xuannguyen.cmtoppo;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import com.xuannguyen.cmtoppo.core.CmtopusTimeline;
import com.xuannguyen.cmtoppo.core.ErrorReport;
import com.xuannguyen.cmtoppo.core.FlashLaunchCoordinator;
import com.xuannguyen.cmtoppo.core.IShellBridge;
import com.xuannguyen.cmtoppo.core.JobStore;
import com.xuannguyen.cmtoppo.core.RomProfileKt;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.SimUpgrade;
import com.xuannguyen.cmtoppo.core.SupportBundle;
import com.xuannguyen.cmtoppo.core.WorkerObservation;
import java.io.File;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.conscrypt.FileClientSessionCache;
import org.conscrypt.ct.CTConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MainViewModel$$ExternalSyntheticLambda26 implements Function1 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ File f$0;

    public /* synthetic */ MainViewModel$$ExternalSyntheticLambda26(FlashLaunchCoordinator flashLaunchCoordinator, File file, byte b) {
        this.$r8$classId = b;
        this.f$0 = file;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws JSONException {
        Charset charset;
        Object objCreateFailure;
        byte[] bArr;
        Object objCreateFailure2;
        Object objCreateFailure3;
        Object objCreateFailure4;
        byte b = this.$r8$classId;
        File file = this.f$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                int iIntValue = ((Integer) obj).intValue();
                List list = CmtopusTimeline.EVENT_NAMES;
                file.getClass();
                List<String> listListOf = UnsignedKt.listOf((Object[]) new String[]{"engine.verify.log", "engine.update.log"});
                ArrayList arrayList = new ArrayList();
                for (String str : listListOf) {
                    File file2 = new File(file, str);
                    if (!Files.isRegularFile(file2.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                        file2 = null;
                    }
                    if (file2 != null) {
                        try {
                            byte[] bytes = ("== " + str + " ==\n").getBytes(Charsets.UTF_8);
                            bytes.getClass();
                            byte[] bytes2 = FilesKt.readBytes(file2);
                            int length = bytes.length;
                            int length2 = bytes2.length;
                            byte[] bArrCopyOf = Arrays.copyOf(bytes, length + length2);
                            System.arraycopy(bytes2, 0, bArrCopyOf, length, length2);
                            objCreateFailure = bArrCopyOf;
                        } catch (Throwable th) {
                            objCreateFailure = ResultKt.createFailure(th);
                        }
                        boolean z = objCreateFailure instanceof Result.Failure;
                        Object obj2 = objCreateFailure;
                        if (z) {
                            obj2 = null;
                        }
                        bArr = (byte[]) obj2;
                    } else {
                        bArr = null;
                    }
                    if (bArr != null) {
                        arrayList.add(bArr);
                    }
                    break;
                }
                if (arrayList.isEmpty() || iIntValue <= 0) {
                    return null;
                }
                byte[] bArrCopyOf2 = new byte[0];
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    byte[] bArr2 = (byte[]) obj3;
                    bArr2.getClass();
                    int length3 = bArrCopyOf2.length;
                    int length4 = bArr2.length;
                    bArrCopyOf2 = Arrays.copyOf(bArrCopyOf2, length3 + length4);
                    System.arraycopy(bArr2, 0, bArrCopyOf2, length3, length4);
                }
                if (bArrCopyOf2.length == 0) {
                    return null;
                }
                int length5 = bArrCopyOf2.length - iIntValue;
                if (length5 < 0) {
                    length5 = 0;
                }
                while (length5 < bArrCopyOf2.length && (bArrCopyOf2[length5] & 192) == 128) {
                    length5++;
                }
                List list2 = ErrorReport.files;
                String strRedact$app = ErrorReport.redact$app(new String(bArrCopyOf2, length5, bArrCopyOf2.length - length5, Charsets.UTF_8));
                while (true) {
                    charset = Charsets.UTF_8;
                    byte[] bytes3 = strRedact$app.getBytes(charset);
                    bytes3.getClass();
                    if (bytes3.length <= iIntValue) {
                        break;
                    }
                    byte[] bytes4 = strRedact$app.getBytes(charset);
                    bytes4.getClass();
                    int length6 = (bytes4.length - iIntValue) / 4;
                    if (length6 < 1) {
                        length6 = 1;
                    }
                    strRedact$app = StringsKt.drop(length6, strRedact$app);
                }
                byte[] bytes5 = strRedact$app.getBytes(charset);
                bytes5.getClass();
                return new JSONObject().put("text", strRedact$app).put("originalBytes", Math.max(bArrCopyOf2.length, bytes5.length)).put("truncated", length5 > 0 || bytes5.length < bArrCopyOf2.length).put("sha256", RomProfileKt.sha256(bytes5));
            case 1:
                int iIntValue2 = ((Integer) obj).intValue();
                List list3 = CmtopusTimeline.EVENT_NAMES;
                file.getClass();
                JSONObject jSONObject = new JSONObject();
                int iCoerceIn = UnsignedKt.coerceIn(iIntValue2, 0, 65536);
                if (iCoerceIn != 0) {
                    for (String str2 : CmtopusTimeline.FAILURE_DIAGNOSTIC_FILES) {
                        File file3 = new File(file, str2);
                        if (Files.isRegularFile(file3.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                            try {
                                objCreateFailure2 = FilesKt.readBytes(file3);
                            } catch (Throwable th2) {
                                objCreateFailure2 = ResultKt.createFailure(th2);
                            }
                            boolean z2 = objCreateFailure2 instanceof Result.Failure;
                            Object obj4 = objCreateFailure2;
                            if (z2) {
                                obj4 = null;
                            }
                            byte[] bArr3 = (byte[]) obj4;
                            if (bArr3 != null) {
                                if (bArr3.length == 0) {
                                    bArr3 = null;
                                }
                                if (bArr3 != null) {
                                    int length7 = bArr3.length - iCoerceIn;
                                    if (length7 < 0) {
                                        length7 = 0;
                                    }
                                    while (length7 < bArr3.length && (bArr3[length7] & 192) == 128) {
                                        length7++;
                                    }
                                    List list4 = ErrorReport.files;
                                    String strRedact$app2 = ErrorReport.redact$app(new String(bArr3, length7, bArr3.length - length7, Charsets.UTF_8));
                                    while (true) {
                                        Charset charset2 = Charsets.UTF_8;
                                        byte[] bytes6 = strRedact$app2.getBytes(charset2);
                                        bytes6.getClass();
                                        if (bytes6.length <= iCoerceIn) {
                                            break;
                                        }
                                        byte[] bytes7 = strRedact$app2.getBytes(charset2);
                                        bytes7.getClass();
                                        int length8 = (bytes7.length - iCoerceIn) / 4;
                                        if (length8 < 1) {
                                            length8 = 1;
                                        }
                                        strRedact$app2 = StringsKt.drop(length8, strRedact$app2);
                                    }
                                    if (strRedact$app2.length() > 0) {
                                        jSONObject.put(str2, strRedact$app2);
                                    }
                                }
                            }
                            break;
                        }
                    }
                }
                return jSONObject;
            case 2:
                String str3 = (String) obj;
                str3.getClass();
                return str3 + "=" + (new File(file, str3).isFile() ? 1 : 0);
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                String str4 = (String) obj;
                str4.getClass();
                try {
                    Set set = SupportBundle.optionalCompletionFiles;
                    objCreateFailure3 = SupportBundle.engineEvidence(new File(file, str4));
                    break;
                } catch (Throwable th3) {
                    objCreateFailure3 = ResultKt.createFailure(th3);
                }
                boolean z3 = objCreateFailure3 instanceof Result.Failure;
                Object obj5 = objCreateFailure3;
                if (z3) {
                    obj5 = "absent or unreadable";
                }
                String str5 = (String) obj5;
                List list5 = ErrorReport.files;
                return ObjectListKt$$ExternalSyntheticOutline0.m(str4, ":\n", ErrorReport.bounded(str4.equals("engine.update.log") ? 12000 : 2000, str5));
            case 4:
                IShellBridge iShellBridge = (IShellBridge) obj;
                iShellBridge.getClass();
                return iShellBridge.purgeVivoStage2RootArtifacts(file.getAbsolutePath());
            case 5:
                IShellBridge iShellBridge2 = (IShellBridge) obj;
                iShellBridge2.getClass();
                return iShellBridge2.purgeVivoStage2RootArtifacts(file.getAbsolutePath());
            case 6:
                IShellBridge iShellBridge3 = (IShellBridge) obj;
                iShellBridge3.getClass();
                return iShellBridge3.dumpVivoNvBackup(file.getAbsolutePath());
            case 7:
                IShellBridge iShellBridge4 = (IShellBridge) obj;
                iShellBridge4.getClass();
                return iShellBridge4.dryRun(file.getAbsolutePath());
            case 8:
                IShellBridge iShellBridge5 = (IShellBridge) obj;
                iShellBridge5.getClass();
                SimUpgrade simUpgrade = WorkerObservation.Companion;
                try {
                    objCreateFailure4 = iShellBridge5.workerStatus(file.getAbsolutePath());
                    break;
                } catch (Throwable th4) {
                    objCreateFailure4 = ResultKt.createFailure(th4);
                }
                Object obj6 = objCreateFailure4 instanceof Result.Failure ? null : objCreateFailure4;
                simUpgrade.getClass();
                WorkerObservation workerObservation = SimUpgrade.parse((String) obj6);
                if (workerObservation == WorkerObservation.RUNNING_THIS_JOB) {
                    return "Worker đang chạy; đã kết nối lại";
                }
                workerObservation.requireIdle();
                return iShellBridge5.start(file.getAbsolutePath());
            case 9:
                IShellBridge iShellBridge6 = (IShellBridge) obj;
                iShellBridge6.getClass();
                return iShellBridge6.dumpVivoStage2NvBackup(file.getAbsolutePath());
            case 10:
                IShellBridge iShellBridge7 = (IShellBridge) obj;
                iShellBridge7.getClass();
                return iShellBridge7.dryRun(file.getAbsolutePath());
            case 11:
                IShellBridge iShellBridge8 = (IShellBridge) obj;
                iShellBridge8.getClass();
                return iShellBridge8.purgeVivoStage2RootArtifacts(file.getAbsolutePath());
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                IShellBridge iShellBridge9 = (IShellBridge) obj;
                iShellBridge9.getClass();
                return iShellBridge9.dumpVivoStage2NvBackup(file.getAbsolutePath());
            case 13:
                IShellBridge iShellBridge10 = (IShellBridge) obj;
                iShellBridge10.getClass();
                return iShellBridge10.dryRun(file.getAbsolutePath());
            case 14:
                IShellBridge iShellBridge11 = (IShellBridge) obj;
                iShellBridge11.getClass();
                return iShellBridge11.purgeVivoStage2RootArtifacts(file.getAbsolutePath());
            case 15:
                IShellBridge iShellBridge12 = (IShellBridge) obj;
                iShellBridge12.getClass();
                return iShellBridge12.dumpVivoStage2NvBackup(file.getAbsolutePath());
            case 16:
                IShellBridge iShellBridge13 = (IShellBridge) obj;
                iShellBridge13.getClass();
                return iShellBridge13.dryRun(file.getAbsolutePath());
            case 17:
                IShellBridge iShellBridge14 = (IShellBridge) obj;
                iShellBridge14.getClass();
                return iShellBridge14.purgeVivoStage2RootArtifacts(file.getAbsolutePath());
            case 18:
                IShellBridge iShellBridge15 = (IShellBridge) obj;
                iShellBridge15.getClass();
                return iShellBridge15.dryRun(file.getAbsolutePath());
            case 19:
                IShellBridge iShellBridge16 = (IShellBridge) obj;
                iShellBridge16.getClass();
                return iShellBridge16.purgeVivoStage2RootArtifacts(file.getAbsolutePath());
            case 20:
                String str6 = (String) obj;
                str6.getClass();
                try {
                    SimUpgrade simUpgrade2 = JobStore.Companion;
                    SimUpgrade.atomic(file, StringsKt.trim(str6).toString() + "\n");
                    break;
                } catch (Throwable th5) {
                    ResultKt.createFailure(th5);
                }
                return Unit.INSTANCE;
            case 21:
                IShellBridge iShellBridge17 = (IShellBridge) obj;
                iShellBridge17.getClass();
                return iShellBridge17.dumpVivoStage2NvBackup(file.getAbsolutePath());
            case 22:
                IShellBridge iShellBridge18 = (IShellBridge) obj;
                iShellBridge18.getClass();
                return iShellBridge18.dryRun(file.getAbsolutePath());
            case 23:
                IShellBridge iShellBridge19 = (IShellBridge) obj;
                iShellBridge19.getClass();
                return iShellBridge19.dryRun(file.getAbsolutePath());
            case 24:
                IShellBridge iShellBridge20 = (IShellBridge) obj;
                iShellBridge20.getClass();
                return iShellBridge20.dumpVivoStage2NvBackup(file.getAbsolutePath());
            case 25:
                return ((IShellBridge) obj).purgeVivoStage2RootArtifacts(file.getAbsolutePath());
            default:
                String str7 = (String) obj;
                str7.getClass();
                return ErrorCode$EnumUnboxingLocalUtility.m$1(ErrorCode$EnumUnboxingLocalUtility.m(new File(file, str7), Charsets.UTF_8), "\n");
        }
    }

    public /* synthetic */ MainViewModel$$ExternalSyntheticLambda26(byte b) {
        this.$r8$classId = b;
    }

    public /* synthetic */ MainViewModel$$ExternalSyntheticLambda26(File file, byte b) {
        this.$r8$classId = b;
        this.f$0 = file;
    }
}
