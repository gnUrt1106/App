package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.text.selection.SimpleLayoutKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.internal.Thread_jvmKt;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.service.UsdtClaimReceipt;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import java.lang.invoke.VarHandle;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Locale;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda353 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ UsdtClaimReceipt f$0;

    public /* synthetic */ UeWorkflowUiKt$$ExternalSyntheticLambda353(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object objCreateFailure;
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        byte b2 = 1;
        UsdtClaimReceipt usdtClaimReceipt = this.f$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    Modifier modifierM118padding3ABfNKs = OffsetKt.m118padding3ABfNKs(Modifier.Companion.$$INSTANCE, 16.0f);
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(10.0f), Alignment.Companion.Start, composerImpl, 6);
                    int iHashCode = Long.hashCode(composerImpl.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl, modifierM118padding3ABfNKs);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                        composerImpl.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl.useNode();
                    }
                    Updater.m259setimpl(composerImpl, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    Updater.m257initimpl(composerImpl, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
                    Updater.m258reconcileimpl(composerImpl, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                    Updater.m259setimpl(composerImpl, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
                    KitKt.m676Notice3IgeMak(DpKt.stringResource(R.string.usdt_claim_pending_status, composerImpl), ColorKt.Warning, null, composerImpl, 48, 4);
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.usdt_claim_pending_help, composerImpl), null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(TypographyKt.LocalTypography)).bodySmall, composerImpl, 384, 0, 131066);
                    KitKt.Hairline(null, composerImpl, 0);
                    String strStringResource = DpKt.stringResource(R.string.usdt_network_label, composerImpl);
                    String str = usdtClaimReceipt.network;
                    String str2 = usdtClaimReceipt.expiresAt;
                    KitKt.InfoRow(strStringResource, str, composerImpl, 0);
                    UeWorkflowUiKt$$ExternalSyntheticLambda353 ueWorkflowUiKt$$ExternalSyntheticLambda353 = new UeWorkflowUiKt$$ExternalSyntheticLambda353(b2);
                    ueWorkflowUiKt$$ExternalSyntheticLambda353.f$0 = usdtClaimReceipt;
                    VarHandle.storeStoreFence();
                    SimpleLayoutKt.SelectionContainer(null, Thread_jvmKt.rememberComposableLambda(-1783122855, ueWorkflowUiKt$$ExternalSyntheticLambda353, composerImpl), composerImpl, 48);
                    if (StringsKt.isBlank(str2)) {
                        composerImpl.startReplaceGroup(1797238892);
                    } else {
                        composerImpl.startReplaceGroup(-2071408561);
                        Locale localeDisplayLocale = WorkflowUiKt.displayLocale(composerImpl);
                        boolean zChanged = composerImpl.changed(localeDisplayLocale);
                        Object objRememberedValue = composerImpl.rememberedValue();
                        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                        if (zChanged || objRememberedValue == neverEqualPolicy) {
                            objRememberedValue = DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM).withLocale(localeDisplayLocale).withZone(ZoneId.systemDefault());
                            composerImpl.updateRememberedValue(objRememberedValue);
                        }
                        DateTimeFormatter dateTimeFormatter = (DateTimeFormatter) objRememberedValue;
                        boolean zChanged2 = composerImpl.changed(str2) | composerImpl.changed(dateTimeFormatter);
                        Object objRememberedValue2 = composerImpl.rememberedValue();
                        if (zChanged2 || objRememberedValue2 == neverEqualPolicy) {
                            try {
                                objCreateFailure = dateTimeFormatter.format(Instant.parse(str2));
                            } catch (Throwable th) {
                                objCreateFailure = ResultKt.createFailure(th);
                            }
                            Object obj3 = str2;
                            if (!(objCreateFailure instanceof Result.Failure)) {
                                obj3 = objCreateFailure;
                            }
                            objRememberedValue2 = (String) obj3;
                            composerImpl.updateRememberedValue(objRememberedValue2);
                        }
                        String str3 = (String) objRememberedValue2;
                        String strStringResource2 = DpKt.stringResource(R.string.request_deadline, composerImpl);
                        str3.getClass();
                        KitKt.InfoRow(strStringResource2, str3, composerImpl, 0);
                    }
                    composerImpl.end(false);
                    composerImpl.end(true);
                }
                break;
            default:
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (!composerImpl2.shouldExecute((iIntValue2 & 3) != 2, 1 & iIntValue2)) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    KitKt.InfoRow(DpKt.stringResource(R.string.usdt_txid_label, composerImpl2), usdtClaimReceipt.txId, composerImpl2, 0);
                }
                break;
        }
        return unit;
    }
}
