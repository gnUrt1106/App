package com.xuannguyen.cmtoppo.ui;

import androidx.compose.animation.core.AnimationVector2D;
import androidx.compose.foundation.text.selection.SelectionMagnifierKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda328 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ State f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        State state = this.f$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                return Float.valueOf(((Number) state.getValue()).floatValue());
            case 1:
                AnimationVector2D animationVector2D = SelectionMagnifierKt.UnspecifiedAnimationVector2D;
                return Offset.m297boximpl(((Offset) state.getValue()).packedValue);
            case 2:
                return Boolean.valueOf(((Number) state.getValue()).floatValue() > 0.0f);
            default:
                return Boolean.valueOf(((Number) state.getValue()).floatValue() > 0.0f);
        }
    }
}
