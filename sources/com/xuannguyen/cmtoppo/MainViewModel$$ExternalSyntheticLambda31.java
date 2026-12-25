package com.xuannguyen.cmtoppo;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.DpKt;
import androidx.core.os.BundleKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.IShellBridge;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.ui.KitKt;
import com.xuannguyen.cmtoppo.ui.WorkflowUiKt;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MainViewModel$$ExternalSyntheticLambda31 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ String f$0;

    public /* synthetic */ MainViewModel$$ExternalSyntheticLambda31(String str) {
        this.$r8$classId = (byte) 1;
        this.f$0 = str;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws InterruptedException, IOException {
        String strM;
        byte b = this.$r8$classId;
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                String str = this.f$0;
                IShellBridge iShellBridge = (IShellBridge) obj;
                String str2 = (String) obj2;
                iShellBridge.getClass();
                str2.getClass();
                if (str.length() > 0) {
                    BundleKt.trustUeCatalogEnvelope(iShellBridge, str);
                }
                BundleKt.trustRuntimeEnvelope(iShellBridge, str2);
                break;
            case 1:
                String str3 = this.f$0;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    if (str3 == null || StringsKt.isBlank(str3)) {
                        strM = ErrorCode$EnumUnboxingLocalUtility.m(composerImpl, 712463405, R.string.remote_lab_invite_body_generic, composerImpl, false);
                    } else {
                        composerImpl.startReplaceGroup(712319689);
                        strM = DpKt.stringResource(R.string.remote_lab_invite_body, new Object[]{str3}, composerImpl);
                        composerImpl.end(false);
                    }
                    TextKt.m246TextNvy7gAk(strM, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, composerImpl, 0, 0, 262142);
                }
                break;
            case 2:
                String str4 = this.f$0;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (!composerImpl2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    TextKt.m246TextNvy7gAk(str4, OffsetKt.m118padding3ABfNKs(companion, 12.0f), ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl2.consume(TypographyKt.LocalTypography)).bodySmall, composerImpl2, 432, 0, 131064);
                }
                break;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                String str5 = this.f$0;
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl3 = (ComposerImpl) composer3;
                if (!composerImpl3.shouldExecute((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    TextKt.m246TextNvy7gAk(str5, OffsetKt.m118padding3ABfNKs(companion, 12.0f), ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl3.consume(TypographyKt.LocalTypography)).bodyMedium, composerImpl3, 432, 0, 131064);
                }
                break;
            case 4:
                String str6 = this.f$0;
                Composer composer4 = (Composer) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl4 = (ComposerImpl) composer4;
                if (!composerImpl4.shouldExecute((iIntValue4 & 3) != 2, iIntValue4 & 1)) {
                    composerImpl4.skipToGroupEnd();
                } else {
                    TextKt.m246TextNvy7gAk(str6, OffsetKt.m119paddingVpY3zN4(companion, 10.0f, 5.0f), ColorKt.Ink, 0L, FontWeight.SemiBold, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl4.consume(TypographyKt.LocalTypography)).labelSmall, composerImpl4, 1573296, 0, 131000);
                }
                break;
            case 5:
                String str7 = this.f$0;
                Composer composer5 = (Composer) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl5 = (ComposerImpl) composer5;
                if (!composerImpl5.shouldExecute((iIntValue5 & 3) != 2, iIntValue5 & 1)) {
                    composerImpl5.skipToGroupEnd();
                } else {
                    TextKt.m246TextNvy7gAk(str7, null, ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl5.consume(TypographyKt.LocalTypography)).titleMedium, composerImpl5, 384, 0, 131066);
                }
                break;
            case 6:
                String str8 = this.f$0;
                Composer composer6 = (Composer) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl6 = (ComposerImpl) composer6;
                if (!composerImpl6.shouldExecute((iIntValue6 & 3) != 2, iIntValue6 & 1)) {
                    composerImpl6.skipToGroupEnd();
                } else {
                    KitKt.m676Notice3IgeMak(str8, ColorKt.Danger, TestTagKt.testTag(OffsetKt.m118padding3ABfNKs(companion, 10.0f), "usdt_claim_rejected"), composerImpl6, 432, 0);
                }
                break;
            case 7:
                String str9 = this.f$0;
                Composer composer7 = (Composer) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl7 = (ComposerImpl) composer7;
                if (!composerImpl7.shouldExecute((iIntValue7 & 3) != 2, iIntValue7 & 1)) {
                    composerImpl7.skipToGroupEnd();
                } else {
                    TextKt.m246TextNvy7gAk(str9, OffsetKt.m119paddingVpY3zN4(companion, 10.0f, 7.0f), ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl7.consume(TypographyKt.LocalTypography)).bodySmall, composerImpl7, 432, 0, 131064);
                }
                break;
            case 8:
                String str10 = this.f$0;
                Composer composer8 = (Composer) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl8 = (ComposerImpl) composer8;
                if (!composerImpl8.shouldExecute((iIntValue8 & 3) != 2, iIntValue8 & 1)) {
                    composerImpl8.skipToGroupEnd();
                } else {
                    TextKt.m246TextNvy7gAk(str10, OffsetKt.m119paddingVpY3zN4(companion, 10.0f, 5.0f), ColorKt.Ink, 0L, FontWeight.SemiBold, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl8.consume(TypographyKt.LocalTypography)).labelSmall, composerImpl8, 1573296, 0, 131000);
                }
                break;
            default:
                String str11 = this.f$0;
                Composer composer9 = (Composer) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl9 = (ComposerImpl) composer9;
                if (!composerImpl9.shouldExecute((iIntValue9 & 3) != 2, iIntValue9 & 1)) {
                    composerImpl9.skipToGroupEnd();
                } else {
                    TextKt.m246TextNvy7gAk(str11, TestTagKt.testTag(OffsetKt.m119paddingVpY3zN4(companion, 10.0f, 5.0f), "ue_elapsed"), ColorKt.Brand, 0L, FontWeight.Bold, null, 0L, null, 0L, 0, false, 1, 0, ((Typography) composerImpl9.consume(TypographyKt.LocalTypography)).labelMedium.merge(WorkflowUiKt.Tabular), composerImpl9, 1573296, 27648, 106424);
                }
                break;
        }
        return unit;
    }

    public /* synthetic */ MainViewModel$$ExternalSyntheticLambda31(byte b) {
        this.$r8$classId = b;
    }
}
