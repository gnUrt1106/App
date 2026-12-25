package com.xuannguyen.cmtoppo;

import android.os.DeadObjectException;
import android.util.Log;
import androidx.compose.ui.platform.WeakCache;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.SaversKt;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.font.FontVariation$SettingInt;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.window.layout.WindowMetricsCalculator;
import com.xuannguyen.cmtoppo.core.ArtRuntimeMain;
import com.xuannguyen.cmtoppo.core.DeviceIdentityResolver;
import com.xuannguyen.cmtoppo.core.ErrorReport;
import com.xuannguyen.cmtoppo.core.IShellBridge;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.VivoMarketSelection;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ReversedListReadOnly;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.conscrypt.FileClientSessionCache;
import org.conscrypt.ct.CTConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UiTextKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ byte $r8$classId;

    public /* synthetic */ UiTextKt$$ExternalSyntheticLambda0(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                Throwable th = (Throwable) obj;
                th.getClass();
                return th.getCause();
            case 1:
                FontVariation$SettingInt fontVariation$SettingInt = (FontVariation$SettingInt) obj;
                return "'" + fontVariation$SettingInt.getAxisName() + "' " + fontVariation$SettingInt.toVariationValue();
            case 2:
                obj.getClass();
                List list = (List) obj;
                Object obj2 = list.get(0);
                WeakCache weakCache = SaversKt.AnnotatedStringSaver;
                Boolean bool = Boolean.FALSE;
                AnnotatedString annotatedString = (Intrinsics.areEqual(obj2, bool) || obj2 == null) ? null : (AnnotatedString) ((Function1) weakCache.referenceQueue).invoke(obj2);
                annotatedString.getClass();
                Object obj3 = list.get(1);
                int i = TextRange.$r8$clinit;
                TextRange textRange = (Intrinsics.areEqual(obj3, bool) || obj3 == null) ? null : (TextRange) ((Function1) SaversKt.TextRangeSaver.referenceQueue).invoke(obj3);
                textRange.getClass();
                return new TextFieldValue(annotatedString, textRange.packedValue, (TextRange) null);
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                WindowMetricsCalculator windowMetricsCalculator = (WindowMetricsCalculator) obj;
                windowMetricsCalculator.getClass();
                return windowMetricsCalculator;
            case 4:
                IShellBridge iShellBridge = (IShellBridge) obj;
                iShellBridge.getClass();
                return iShellBridge.enginePackageProbe();
            case 5:
                IShellBridge iShellBridge2 = (IShellBridge) obj;
                iShellBridge2.getClass();
                return iShellBridge2;
            case 6:
                IShellBridge iShellBridge3 = (IShellBridge) obj;
                iShellBridge3.getClass();
                return new JSONObject(iShellBridge3.restoreOta());
            case 7:
                return (IShellBridge) obj;
            case 8:
                IShellBridge iShellBridge4 = (IShellBridge) obj;
                iShellBridge4.getClass();
                iShellBridge4.requireNoPendingStagedSessions();
                return unit;
            case 9:
                Log.i("CmtAppUpdate", (String) obj);
                return unit;
            case 10:
                return Boolean.valueOf(((Exception) obj) instanceof DeadObjectException);
            case 11:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                ((IShellBridge) obj).requireNoPendingStagedSessions();
                return unit;
            case 13:
                List list2 = ErrorReport.files;
                return ErrorReport.redact$app((String) obj);
            case 14:
                RomProfile romProfile = (RomProfile) obj;
                romProfile.getClass();
                if (romProfile.getVivoCnCamera()) {
                    Map map = VivoMarketSelection.LABELS;
                    Pair pairResolve = VivoMarketSelection.resolve(romProfile, null, null);
                    String str = pairResolve != null ? (String) pairResolve.second : null;
                    if (str != null) {
                        return str;
                    }
                }
                return "";
            case 15:
                String str2 = (String) obj;
                return ErrorCode$EnumUnboxingLocalUtility.m(str2, str2);
            case 16:
                String str3 = (String) obj;
                str3.getClass();
                return Boolean.valueOf(str3.length() > 0);
            case 17:
                MatcherMatchResult matcherMatchResult = (MatcherMatchResult) obj;
                matcherMatchResult.getClass();
                return (String) ((ReversedListReadOnly) matcherMatchResult.getGroupValues()).get(1);
            case 18:
                return ArtRuntimeMain.collect$lambda$28((String) obj);
            case 19:
                return ArtRuntimeMain.main$lambda$38((Throwable) obj);
            case 20:
                MatcherMatchResult matcherMatchResult2 = (MatcherMatchResult) obj;
                matcherMatchResult2.getClass();
                return (String) ((ReversedListReadOnly) matcherMatchResult2.getGroupValues()).get(1);
            case 21:
                JSONObject jSONObject = (JSONObject) obj;
                jSONObject.getClass();
                return jSONObject + "\n";
            case 22:
                String str4 = (String) obj;
                return ErrorCode$EnumUnboxingLocalUtility.m(str4, str4);
            case 23:
                String str5 = (String) obj;
                str5.getClass();
                return Boolean.valueOf(str5.length() > 0);
            case 24:
                String str6 = (String) obj;
                str6.getClass();
                String strQuote = Pattern.quote(str6);
                strQuote.getClass();
                return strQuote;
            case 25:
                String str7 = (String) obj;
                str7.getClass();
                String strQuote2 = Pattern.quote(str7);
                strQuote2.getClass();
                return strQuote2;
            case 26:
                String str8 = (String) obj;
                str8.getClass();
                return Regex.find$default(DeviceIdentityResolver.GETPROP_LINE_REGEX, StringsKt.trim(str8).toString());
            case 27:
                IShellBridge iShellBridge5 = (IShellBridge) obj;
                iShellBridge5.getClass();
                return iShellBridge5.deviceBinding();
            case 28:
                IShellBridge iShellBridge6 = (IShellBridge) obj;
                iShellBridge6.getClass();
                return iShellBridge6.deviceBinding();
            default:
                IShellBridge iShellBridge7 = (IShellBridge) obj;
                iShellBridge7.getClass();
                return iShellBridge7.deviceBinding();
        }
    }
}
