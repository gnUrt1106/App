package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowRowScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.service.ServiceReceipt;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda124 implements Function3 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ boolean f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ Object f$3;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda124(boolean z, Function0 function0, ServiceReceipt serviceReceipt, MutableState mutableState) {
        this.$r8$classId = (byte) 2;
        this.f$0 = z;
        this.f$1 = function0;
        this.f$2 = serviceReceipt;
        this.f$3 = mutableState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [androidx.compose.runtime.Composer, androidx.compose.runtime.ComposerImpl] */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r9v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v15, types: [com.xuannguyen.cmtoppo.ui.WorkflowUiKt$$ExternalSyntheticLambda145, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v16 */
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ComposerImpl composerImpl;
        byte b = this.$r8$classId;
        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                boolean z = this.f$0;
                String str = (String) this.f$1;
                Function1 function1 = (Function1) this.f$2;
                MutableState mutableState = (MutableState) this.f$3;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ?? r10 = (ComposerImpl) composer;
                if (r10.shouldExecute((iIntValue & 17) != 16, 1 & iIntValue)) {
                    Iterator it = UnsignedKt.listOf((Object[]) new Pair[]{new Pair("vi", Integer.valueOf(R.string.language_vi)), new Pair("en", Integer.valueOf(R.string.language_en))}).iterator();
                    int i = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            UnsignedKt.throwIndexOverflow();
                            throw null;
                        }
                        Pair pair = (Pair) next;
                        String str2 = (String) pair.first;
                        int iIntValue2 = ((Number) pair.second).intValue();
                        if (i > 0) {
                            r10.startReplaceGroup(-1949131354);
                            KitKt.Hairline(null, r10, 0);
                        } else {
                            r10.startReplaceGroup(-387164026);
                        }
                        r10.end(false);
                        String strStringResource = DpKt.stringResource(iIntValue2, r10);
                        Modifier modifierTestTag = TestTagKt.testTag(Modifier.Companion.$$INSTANCE, "language_" + str2);
                        Boolean boolValueOf = Boolean.valueOf(str.equals(str2));
                        boolean zChanged = r10.changed(function1) | r10.changed(str2);
                        ?? RememberedValue = r10.rememberedValue();
                        if (zChanged || RememberedValue == neverEqualPolicy) {
                            RememberedValue = new WorkflowUiKt$$ExternalSyntheticLambda145((byte) 0);
                            RememberedValue.f$0 = function1;
                            RememberedValue.f$1 = str2;
                            RememberedValue.f$2 = mutableState;
                            VarHandle.storeStoreFence();
                            r10.updateRememberedValue(RememberedValue);
                        }
                        KitKt.m675MenuRowZF1XI0o(strStringResource, modifierTestTag, z, null, 0L, null, boolValueOf, 0L, (Function0) RememberedValue, r10, 0, 184);
                        i = i2;
                    }
                } else {
                    r10.skipToGroupEnd();
                }
                return unit;
            case 1:
                String str3 = (String) this.f$1;
                String str4 = (String) this.f$3;
                boolean z2 = this.f$0;
                Function1 function2 = (Function1) this.f$2;
                Composer composer2 = (Composer) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((FlowRowScopeInstance) obj).getClass();
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (composerImpl2.shouldExecute((iIntValue3 & 17) != 16, 1 & iIntValue3)) {
                    TextKt.m246TextNvy7gAk(str3, OffsetKt.m122paddingqDBjuR0$default(Modifier.Companion.$$INSTANCE, 0.0f, 0.0f, 8.0f, 0.0f, 11), ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl2.consume(TypographyKt.LocalTypography)).titleMedium, composerImpl2, 432, 0, 131064);
                    if (StringsKt.isBlank(str4)) {
                        composerImpl2.startReplaceGroup(-1933069781);
                    } else {
                        composerImpl2.startReplaceGroup(-1893321302);
                        KitKt.m677RepairCopyCodeChipRIQooxk(str4, z2 ? ColorKt.CanvasSurface : ColorKt.BrandContainer, ColorKt.Brand, function2, composerImpl2, 384);
                    }
                    composerImpl2.end(false);
                } else {
                    composerImpl2.skipToGroupEnd();
                }
                return unit;
            default:
                boolean z3 = this.f$0;
                Function0 function0 = (Function0) this.f$1;
                ServiceReceipt serviceReceipt = (ServiceReceipt) this.f$2;
                MutableState mutableState2 = (MutableState) this.f$3;
                Composer composer3 = (Composer) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((FlowRowScopeInstance) obj).getClass();
                ComposerImpl composerImpl3 = (ComposerImpl) composer3;
                if (composerImpl3.shouldExecute((iIntValue4 & 17) != 16, 1 & iIntValue4)) {
                    if (z3) {
                        composerImpl3.startReplaceGroup(-908425498);
                        UeWorkflowUiKt.m688UeTextLinkcf5BqRc(DpKt.stringResource(R.string.recovery_tab, composerImpl3), "recover_order_link", ColorKt.Ink, function0, composerImpl3, 432, 0);
                    } else {
                        composerImpl3.startReplaceGroup(1499819927);
                    }
                    composerImpl3.end(false);
                    if (serviceReceipt != null) {
                        composerImpl3.startReplaceGroup(-908421185);
                        String strStringResource2 = DpKt.stringResource(((Boolean) mutableState2.getValue()).booleanValue() ? R.string.order_details_hide : R.string.order_details, composerImpl3);
                        long j = ColorKt.Ink;
                        boolean zChanged2 = composerImpl3.changed(mutableState2);
                        Object objRememberedValue = composerImpl3.rememberedValue();
                        Object obj4 = objRememberedValue;
                        if (zChanged2 || objRememberedValue == neverEqualPolicy) {
                            WorkflowUiKt$$ExternalSyntheticLambda33 workflowUiKt$$ExternalSyntheticLambda33 = new WorkflowUiKt$$ExternalSyntheticLambda33((byte) 3);
                            workflowUiKt$$ExternalSyntheticLambda33.f$0 = mutableState2;
                            VarHandle.storeStoreFence();
                            composerImpl3.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda33);
                            obj4 = workflowUiKt$$ExternalSyntheticLambda33;
                        }
                        UeWorkflowUiKt.m688UeTextLinkcf5BqRc(strStringResource2, "order_details_toggle", j, (Function0) obj4, composerImpl3, 432, 0);
                        composerImpl = composerImpl3;
                    } else {
                        composerImpl3.startReplaceGroup(1499819927);
                        composerImpl = composerImpl3;
                    }
                    composerImpl.end(false);
                } else {
                    composerImpl3.skipToGroupEnd();
                }
                return unit;
        }
    }

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda124(byte b) {
        this.$r8$classId = b;
    }
}
