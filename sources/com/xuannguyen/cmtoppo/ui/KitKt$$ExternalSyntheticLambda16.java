package com.xuannguyen.cmtoppo.ui;

import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$$ExternalSyntheticLambda9;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.SizeKt;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KitKt$$ExternalSyntheticLambda16 implements Function3 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ boolean f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ KitKt$$ExternalSyntheticLambda16(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.$r8$classId;
        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                boolean z = this.f$0;
                String str = (String) this.f$1;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((RowScope) obj).getClass();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (composerImpl.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                    if (z) {
                        composerImpl.startReplaceGroup(-1521807161);
                        IconKt.m225Iconww6aTOc(SizeKt.getWarning(), null, androidx.compose.foundation.layout.SizeKt.m132size3ABfNKs(OffsetKt.m122paddingqDBjuR0$default(Modifier.Companion.$$INSTANCE, 0.0f, 0.0f, 8.0f, 0.0f, 11), 20.0f), 0L, composerImpl, 432, 8);
                    } else {
                        composerImpl.startReplaceGroup(61653125);
                    }
                    composerImpl.end(false);
                    Object objRememberedValue = composerImpl.rememberedValue();
                    if (objRememberedValue == neverEqualPolicy) {
                        objRememberedValue = new KitKt$$ExternalSyntheticLambda0((byte) 13);
                        composerImpl.updateRememberedValue(objRememberedValue);
                    }
                    AnimatedContentKt.AnimatedContent(str, null, (Function1) objRememberedValue, null, "cta", null, KitKt.lambda$1313164039, composerImpl, 1597824, 42);
                } else {
                    composerImpl.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            default:
                Function0 function0 = (Function0) this.f$1;
                boolean z2 = this.f$0;
                Modifier modifier = (Modifier) obj;
                ((Integer) obj3).getClass();
                ComposerImpl composerImpl2 = (ComposerImpl) ((Composer) obj2);
                composerImpl2.startReplaceGroup(-196777734);
                long j = ((TextSelectionColors) composerImpl2.consume(TextSelectionColorsKt.LocalTextSelectionColors)).handleColor;
                boolean zChanged = composerImpl2.changed(j) | composerImpl2.changed(function0) | composerImpl2.changed(z2);
                Object objRememberedValue2 = composerImpl2.rememberedValue();
                Object obj4 = objRememberedValue2;
                if (zChanged || objRememberedValue2 == neverEqualPolicy) {
                    AndroidSelectionHandles_androidKt$$ExternalSyntheticLambda9 androidSelectionHandles_androidKt$$ExternalSyntheticLambda9 = new AndroidSelectionHandles_androidKt$$ExternalSyntheticLambda9();
                    androidSelectionHandles_androidKt$$ExternalSyntheticLambda9.f$0 = j;
                    androidSelectionHandles_androidKt$$ExternalSyntheticLambda9.f$1 = function0;
                    androidSelectionHandles_androidKt$$ExternalSyntheticLambda9.f$2 = z2;
                    VarHandle.storeStoreFence();
                    composerImpl2.updateRememberedValue(androidSelectionHandles_androidKt$$ExternalSyntheticLambda9);
                    obj4 = androidSelectionHandles_androidKt$$ExternalSyntheticLambda9;
                }
                Modifier modifierDrawWithCache = ClipKt.drawWithCache(modifier, (Function1) obj4);
                composerImpl2.end(false);
                return modifierDrawWithCache;
        }
    }
}
