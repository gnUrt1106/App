package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowRowScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.VerticalAlignElement;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.KeepUserStatus;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import com.xuannguyen.cmtoppo.ui.theme.ShapeKt;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda129 implements Function3 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda129(WorkflowState workflowState, String str, Function1 function1) {
        this.$r8$classId = (byte) 2;
        this.f$0 = workflowState;
        this.f$1 = str;
        this.f$2 = function1;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object obj4;
        String strStringResource;
        byte b = this.$r8$classId;
        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                Function3 function3 = (Function3) this.f$0;
                Function3 function4 = (Function3) this.f$1;
                MutableState mutableState = (MutableState) this.f$2;
                String str = (String) obj;
                String str2 = (String) obj2;
                String str3 = (String) obj3;
                str.getClass();
                str2.getClass();
                str3.getClass();
                mutableState.setValue(null);
                if (function3 != null) {
                    function3.invoke(str, str2, str3);
                } else {
                    function4.invoke(str, str2, Boolean.valueOf(!str3.equals("app")));
                }
                return unit;
            case 1:
                String str4 = (String) this.f$0;
                MutableState mutableState2 = (MutableState) this.f$2;
                MutableState mutableState3 = (MutableState) this.f$1;
                FlowRowScopeInstance flowRowScopeInstance = (FlowRowScopeInstance) obj;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
                flowRowScopeInstance.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((ComposerImpl) composer).changed(flowRowScopeInstance) ? 4 : 2;
                }
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (composerImpl.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
                    if (str4 == null) {
                        composerImpl.startReplaceGroup(-1640698925);
                        composerImpl.end(false);
                    } else {
                        composerImpl.startReplaceGroup(-1640698924);
                        TextKt.m246TextNvy7gAk(str4, null, ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(TypographyKt.LocalTypography)).headlineSmall.merge(WorkflowUiKt.Tabular), composerImpl, 384, 0, 131066);
                        composerImpl.end(false);
                    }
                    if (((Boolean) mutableState2.getValue()).booleanValue()) {
                        composerImpl.startReplaceGroup(-1640504647);
                        String strStringResource2 = DpKt.stringResource(R.string.payment_qr_expired, composerImpl);
                        VerticalAlignElement verticalAlignElement = new VerticalAlignElement();
                        verticalAlignElement.alignment = vertical;
                        VarHandle.storeStoreFence();
                        TextKt.m246TextNvy7gAk(strStringResource2, OffsetKt.m119paddingVpY3zN4(ImageKt.m38backgroundbw27NRU(verticalAlignElement, ColorKt.DangerContainer, ShapeKt.TagShape), 8.0f, 3.0f), ColorKt.Danger, 0L, FontWeight.Bold, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(TypographyKt.LocalTypography)).labelSmall, composerImpl, 1573248, 0, 131000);
                        composerImpl.end(false);
                    } else {
                        composerImpl.startReplaceGroup(-1639900147);
                        Long l = (Long) mutableState3.getValue();
                        if (l == null || l.longValue() <= 0) {
                            composerImpl.startReplaceGroup(-2023957628);
                        } else {
                            composerImpl.startReplaceGroup(-1639792360);
                            long jLongValue = l.longValue() / 60;
                            long jLongValue2 = l.longValue() % 60;
                            boolean z = l.longValue() < 120;
                            String strStringResource3 = DpKt.stringResource(R.string.ue_act_timer_left, new Object[]{String.format(Locale.US, "%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(jLongValue), Long.valueOf(jLongValue2)}, 2))}, composerImpl);
                            VerticalAlignElement verticalAlignElement2 = new VerticalAlignElement();
                            verticalAlignElement2.alignment = vertical;
                            VarHandle.storeStoreFence();
                            TextKt.m246TextNvy7gAk(strStringResource3, OffsetKt.m119paddingVpY3zN4(ImageKt.m38backgroundbw27NRU(verticalAlignElement2, z ? ColorKt.DangerContainer : ColorKt.WarningContainer, ShapeKt.TagShape), 8.0f, 3.0f), z ? ColorKt.Danger : ColorKt.Warning, 0L, FontWeight.Bold, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(TypographyKt.LocalTypography)).labelSmall.merge(WorkflowUiKt.Tabular), composerImpl, 1572864, 0, 131000);
                        }
                        composerImpl.end(false);
                        composerImpl.end(false);
                    }
                } else {
                    composerImpl.skipToGroupEnd();
                }
                return unit;
            case 2:
                WorkflowState workflowState = (WorkflowState) this.f$0;
                String str5 = (String) this.f$1;
                Function1 function1 = (Function1) this.f$2;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (composerImpl2.shouldExecute((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_vivo_ota_upgrade_body, new Object[]{workflowState.device.version, str5}, composerImpl2), null, ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl2.consume(TypographyKt.LocalTypography)).bodyMedium, composerImpl2, 384, 0, 131066);
                    String strStringResource4 = DpKt.stringResource(R.string.ue_open_system_update, composerImpl2);
                    long j = ColorKt.CanvasSurface;
                    boolean zChanged = composerImpl2.changed(function1);
                    Object objRememberedValue = composerImpl2.rememberedValue();
                    if (zChanged || objRememberedValue == neverEqualPolicy) {
                        obj4 = objRememberedValue;
                        UeWorkflowUiKt$$ExternalSyntheticLambda8 ueWorkflowUiKt$$ExternalSyntheticLambda8 = new UeWorkflowUiKt$$ExternalSyntheticLambda8((byte) 24);
                        ueWorkflowUiKt$$ExternalSyntheticLambda8.f$0 = function1;
                        VarHandle.storeStoreFence();
                        composerImpl2.updateRememberedValue(ueWorkflowUiKt$$ExternalSyntheticLambda8);
                        obj4 = ueWorkflowUiKt$$ExternalSyntheticLambda8;
                    }
                    KitKt.m679SecondaryButtonfWhpE4E(strStringResource4, null, false, j, null, (Function0) obj4, composerImpl2, 3072, 22);
                    UeWorkflowUiKt.UeSupportChannelsRow(function1, null, false, 0, composerImpl2, 0, 14);
                } else {
                    composerImpl2.skipToGroupEnd();
                }
                return unit;
            default:
                WorkflowState workflowState2 = (WorkflowState) this.f$0;
                Map map = (Map) this.f$1;
                Function1 function2 = (Function1) this.f$2;
                Composer composer3 = (Composer) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl3 = (ComposerImpl) composer3;
                if (composerImpl3.shouldExecute((iIntValue3 & 17) != 16, iIntValue3 & 1)) {
                    composerImpl3.startReplaceGroup(1465469868);
                    Iterator it = workflowState2.keepUsers.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            composerImpl3.end(false);
                            boolean zChanged2 = composerImpl3.changed(function2);
                            Object objRememberedValue2 = composerImpl3.rememberedValue();
                            Object obj5 = objRememberedValue2;
                            if (zChanged2 || objRememberedValue2 == neverEqualPolicy) {
                                WorkflowUiKt$$ExternalSyntheticLambda39 workflowUiKt$$ExternalSyntheticLambda39 = new WorkflowUiKt$$ExternalSyntheticLambda39((byte) 18);
                                workflowUiKt$$ExternalSyntheticLambda39.f$0 = function2;
                                VarHandle.storeStoreFence();
                                composerImpl3.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda39);
                                obj5 = workflowUiKt$$ExternalSyntheticLambda39;
                            }
                            ButtonKt.TextButton((Function0) obj5, null, !workflowState2.busy && workflowState2.connectionReady, null, null, null, KitKt.f72lambda$754493631, composerImpl3, 805306368, 506);
                            break;
                        }
                        KeepUserStatus keepUserStatus = (KeepUserStatus) it.next();
                        if (keepUserStatus.id == 0) {
                            strStringResource = ErrorCode$EnumUnboxingLocalUtility.m(composerImpl3, 1465471429, R.string.keep_user_main, composerImpl3, false);
                        } else {
                            composerImpl3.startReplaceGroup(1465472878);
                            strStringResource = DpKt.stringResource(R.string.keep_user_clone, new Object[]{Integer.valueOf(keepUserStatus.id)}, composerImpl3);
                            composerImpl3.end(false);
                        }
                        TextKt.m246TextNvy7gAk(strStringResource, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl3.consume(TypographyKt.LocalTypography)).titleSmall, composerImpl3, 0, 0, 131070);
                        composerImpl3.startReplaceGroup(1465476376);
                        for (Map.Entry entry : keepUserStatus.checks.entrySet()) {
                            String str6 = (String) entry.getKey();
                            String str7 = (String) entry.getValue();
                            Object obj6 = map.get(str6);
                            if (obj6 == null) {
                                Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
                                return null;
                            }
                            KitKt.InfoRow(DpKt.stringResource(((Number) obj6).intValue(), composerImpl3), DpKt.stringResource(Intrinsics.areEqual(str7, "PASSED") ? R.string.keep_check_passed : Intrinsics.areEqual(str7, "FAILED") ? R.string.keep_check_failed : R.string.keep_check_pending, composerImpl3), composerImpl3, 0);
                        }
                        composerImpl3.end(false);
                        KitKt.Hairline(null, composerImpl3, 0);
                    }
                } else {
                    composerImpl3.skipToGroupEnd();
                }
                return unit;
        }
    }

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda129(byte b) {
        this.$r8$classId = b;
    }
}
