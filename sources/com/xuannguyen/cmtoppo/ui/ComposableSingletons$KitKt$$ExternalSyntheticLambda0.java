package com.xuannguyen.cmtoppo.ui;

import android.content.Context;
import androidx.compose.animation.AnimatedContentScopeImpl;
import androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl;
import androidx.compose.foundation.text.selection.SelectedTextType;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.TextAlign;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.sync.MutexImpl;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ComposableSingletons$KitKt$$ExternalSyntheticLambda0 implements Function4 {
    public final /* synthetic */ byte $r8$classId;

    public /* synthetic */ ComposableSingletons$KitKt$$ExternalSyntheticLambda0(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                String str = (String) obj2;
                Composer composer = (Composer) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                ((AnimatedContentScopeImpl) obj).getClass();
                str.getClass();
                TextKt.m246TextNvy7gAk(str, null, 0L, 0L, null, null, 0L, TextAlign.m582boximpl(3), 0L, 0, false, 0, 0, ((Typography) ((ComposerImpl) composer).consume(TypographyKt.LocalTypography)).labelLarge, composer, (iIntValue >> 3) & 14, 0, 130046);
                return unit;
            case 1:
                PlatformSelectionBehaviorsImpl platformSelectionBehaviorsImpl = new PlatformSelectionBehaviorsImpl();
                platformSelectionBehaviorsImpl.coroutineContext = (CoroutineContext) obj;
                platformSelectionBehaviorsImpl.context = (Context) obj2;
                platformSelectionBehaviorsImpl.selectedTextType = (SelectedTextType) obj3;
                platformSelectionBehaviorsImpl.localeList = (LocaleList) obj4;
                platformSelectionBehaviorsImpl.mutex = new MutexImpl();
                platformSelectionBehaviorsImpl.textClassificationResult$delegate = Updater.mutableStateOf$default(null);
                platformSelectionBehaviorsImpl.AssistantItemKey = new Object();
                VarHandle.storeStoreFence();
                return platformSelectionBehaviorsImpl;
            default:
                Status status = (Status) obj2;
                int iIntValue2 = ((Integer) obj4).intValue();
                ((AnimatedContentScopeImpl) obj).getClass();
                status.getClass();
                KitKt.m683StatusGlyphuFdPcIQ(status, 22.0f, false, (Composer) obj3, ((iIntValue2 >> 3) & 14) | 48, 4);
                return unit;
        }
    }
}
