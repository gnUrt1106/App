package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.TestTagKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.JobStore$$ExternalSyntheticLambda2;
import com.xuannguyen.cmtoppo.core.VivoMarketOption;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda292 implements Function3 {
    public /* synthetic */ List f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ WorkflowState f$2;
    public /* synthetic */ String f$3;
    public /* synthetic */ Function1 f$4;
    public /* synthetic */ MutableState f$5;
    public /* synthetic */ boolean f$6;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6, types: [com.xuannguyen.cmtoppo.core.JobStore$$ExternalSyntheticLambda2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r8v2, types: [androidx.compose.runtime.Composer, androidx.compose.runtime.ComposerImpl] */
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String strM;
        List list = this.f$0;
        String str = this.f$1;
        WorkflowState workflowState = this.f$2;
        String str2 = this.f$3;
        Function1 function1 = this.f$4;
        MutableState mutableState = this.f$5;
        boolean z = this.f$6;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((ColumnScopeInstance) obj).getClass();
        ?? r8 = (ComposerImpl) composer;
        if (r8.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            Iterator it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    UnsignedKt.throwIndexOverflow();
                    throw null;
                }
                VivoMarketOption vivoMarketOption = (VivoMarketOption) next;
                if (i > 0) {
                    r8.startReplaceGroup(-1278169706);
                    KitKt.Hairline(null, r8, 0);
                } else {
                    r8.startReplaceGroup(-1167148970);
                }
                r8.end(false);
                String str3 = vivoMarketOption.code;
                boolean zEqualsIgnoreCase = str3.equalsIgnoreCase(str);
                String str4 = z ? vivoMarketOption.labelVi : vivoMarketOption.labelEn;
                Modifier modifierTestTag = TestTagKt.testTag(Modifier.Companion.$$INSTANCE, "ue_vivo_market_chip_".concat(str3));
                boolean z2 = workflowState.getEditable() && !zEqualsIgnoreCase;
                boolean z3 = z;
                if (zEqualsIgnoreCase) {
                    strM = ErrorCode$EnumUnboxingLocalUtility.m((ComposerImpl) r8, -1278157726, R.string.ue_vivo_rs_market_current_tag, (ComposerImpl) r8, false);
                } else {
                    r8.startReplaceGroup(-1278155728);
                    r8.end(false);
                    strM = str3;
                }
                Boolean boolValueOf = Boolean.valueOf(!zEqualsIgnoreCase && str3.equals(str2));
                boolean zChanged = r8.changed(function1) | r8.changed(vivoMarketOption) | r8.changed(mutableState);
                ?? RememberedValue = r8.rememberedValue();
                if (zChanged || RememberedValue == Composer.Companion.Empty) {
                    RememberedValue = new JobStore$$ExternalSyntheticLambda2((byte) 26);
                    RememberedValue.f$0 = function1;
                    RememberedValue.f$1 = vivoMarketOption;
                    RememberedValue.f$2 = mutableState;
                    VarHandle.storeStoreFence();
                    r8.updateRememberedValue(RememberedValue);
                }
                KitKt.m675MenuRowZF1XI0o(str4, modifierTestTag, z2, strM, 0L, null, boolValueOf, 0L, (Function0) RememberedValue, r8, 0, 176);
                it = it;
                i = i2;
                z = z3;
            }
        } else {
            r8.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
