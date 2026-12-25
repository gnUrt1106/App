package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import io.github.muntashirakon.adb.AdbAuthenticationFailedException;
import io.github.muntashirakon.adb.AdbPairingRequiredException;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import javax.net.ssl.HttpsURLConnection;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__IndentKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.conscrypt.FileClientSessionCache;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RootLog$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ byte $r8$classId;

    public /* synthetic */ RootLog$$ExternalSyntheticLambda0(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws IOException {
        byte b = this.$r8$classId;
        boolean z = false;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                String str = (String) obj;
                str.getClass();
                return Boolean.valueOf(StringsKt__StringsJVMKt.startsWith(str, "STATE=", false));
            case 1:
            case 2:
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
            case 4:
            case 25:
            case 26:
                ((Long) obj).getClass();
                return unit;
            case 5:
                String str2 = (String) obj;
                return ErrorCode$EnumUnboxingLocalUtility.m(str2, str2);
            case 6:
                String str3 = (String) obj;
                str3.getClass();
                return Boolean.valueOf(str3.length() > 0);
            case 7:
                String str4 = (String) obj;
                str4.getClass();
                return Boolean.valueOf(StringsKt.contains(str4, "onStatusUpdate(", false));
            case 8:
                String str5 = (String) obj;
                str5.getClass();
                return Boolean.valueOf(!StringsKt.isBlank(str5));
            case 9:
                String str6 = (String) obj;
                str6.getClass();
                return Boolean.valueOf(!StringsKt.isBlank(str6));
            case 10:
                return ShellBridge.vivoRfEnvPrefix$lambda$111((Map.Entry) obj);
            case 11:
                return Boolean.valueOf(ShellBridge.authenticatedProfile$lambda$286$lambda$281((ZipEntry) obj));
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                String str7 = (String) obj;
                str7.getClass();
                return Boolean.valueOf(!StringsKt.isBlank(str7));
            case 13:
                Exception exc = (Exception) obj;
                exc.getClass();
                return Boolean.valueOf((exc instanceof AdbAuthenticationFailedException) || (exc instanceof AdbPairingRequiredException));
            case 14:
                Throwable th = (Throwable) obj;
                th.getClass();
                return th.getCause();
            case 15:
                Throwable th2 = (Throwable) obj;
                th2.getClass();
                return th2.getClass().getSimpleName();
            case 16:
                Throwable th3 = (Throwable) obj;
                th3.getClass();
                return th3.getCause();
            case 17:
                String str8 = (String) obj;
                str8.getClass();
                String strQuote = Pattern.quote(str8);
                strQuote.getClass();
                return strQuote;
            case 18:
                File file = (File) obj;
                file.getClass();
                if (!ArraysKt.toSet(new String[]{"images", "sim", "data", "preservation-private"}).contains(file.getName()) && !Files.isSymbolicLink(file.toPath())) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 19:
                return Boolean.valueOf(!Intrinsics.areEqual((String) obj, "worker.first-failure"));
            case 20:
                Pair pair = (Pair) obj;
                pair.getClass();
                String str9 = (String) pair.first;
                List list = TemporaryRootCleanup.persistentLaunchers;
                String strBackupNameFor = TemporaryRootCleanup.backupNameFor(str9, false);
                StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("\n                if test -e \"$backup/", strBackupNameFor, "\" || test -L \"$backup/", strBackupNameFor, "\"; then\n                  if test ! -e \"");
                ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, str9, "\" && test ! -L \"", str9, "\"; then\n                    mv \"$backup/");
                sbM3m.append(strBackupNameFor);
                sbM3m.append("\" \"");
                sbM3m.append(str9);
                sbM3m.append("\" || restored=0\n                  else restored=0; fi\n                fi\n            ");
                return StringsKt__IndentKt.trimIndent(sbM3m.toString());
            case 21:
                String str10 = (String) obj;
                return ErrorCode$EnumUnboxingLocalUtility.m(str10, str10);
            case 22:
                String str11 = (String) obj;
                str11.getClass();
                return str11;
            case 23:
                VivoStage2CheckItem vivoStage2CheckItem = (VivoStage2CheckItem) obj;
                vivoStage2CheckItem.getClass();
                String str12 = vivoStage2CheckItem.observed;
                List list2 = ErrorReport.files;
                String strRedact$app = ErrorReport.redact$app(str12);
                Pattern patternCompile = Pattern.compile("[\\r\\n]+");
                patternCompile.getClass();
                String strReplaceAll = patternCompile.matcher(strRedact$app).replaceAll(" ");
                strReplaceAll.getClass();
                String strReplace = strReplaceAll.replace(',', ';');
                strReplace.getClass();
                String strReplace2 = strReplace.replace(']', ')');
                strReplace2.getClass();
                return ObjectListKt$$ExternalSyntheticOutline0.m(vivoStage2CheckItem.id, "=", StringsKt.take(80, StringsKt.trim(strReplace2).toString()));
            case 24:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 27:
                Throwable th4 = (Throwable) obj;
                th4.getClass();
                return th4.getCause();
            case 28:
                String str13 = (String) obj;
                str13.getClass();
                URLConnection uRLConnectionOpenConnection = new URL(str13).openConnection();
                uRLConnectionOpenConnection.getClass();
                return (HttpsURLConnection) uRLConnectionOpenConnection;
            default:
                Throwable th5 = (Throwable) obj;
                th5.getClass();
                return th5.getCause();
        }
    }
}
