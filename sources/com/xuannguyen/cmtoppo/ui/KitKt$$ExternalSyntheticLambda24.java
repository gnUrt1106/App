package com.xuannguyen.cmtoppo.ui;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.ArcSplineKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScopeImpl;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import com.xuannguyen.cmtoppo.ui.theme.ShapeKt;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KitKt$$ExternalSyntheticLambda24 implements Function3 {
    public /* synthetic */ List f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ boolean f$2;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        List list = this.f$0;
        int i = this.f$1;
        boolean z = this.f$2;
        BoxWithConstraintsScopeImpl boxWithConstraintsScopeImpl = (BoxWithConstraintsScopeImpl) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        boxWithConstraintsScopeImpl.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((ComposerImpl) composer).changed(boxWithConstraintsScopeImpl) ? 4 : 2;
        }
        ComposerImpl composerImpl = (ComposerImpl) composer;
        if (composerImpl.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
            SubcomposeMeasureScope subcomposeMeasureScope = boxWithConstraintsScopeImpl.density;
            long j = boxWithConstraintsScopeImpl.constraints;
            float fMo76toDpu2uoSUM = (Constraints.m589getHasBoundedWidthimpl(j) ? subcomposeMeasureScope.mo76toDpu2uoSUM(Constraints.m593getMaxWidthimpl(j)) : Float.POSITIVE_INFINITY) / list.size();
            Modifier modifierFillMaxHeight = SizeKt.fillMaxHeight(SizeKt.m136width3ABfNKs(OffsetKt.m117offsetVpY3zN4$default(((Dp) AnimateAsStateKt.m15animateDpAsStateAjpBEmI(i * fMo76toDpu2uoSUM, ArcSplineKt.spring$default(0.82f, 400.0f, null, 4), composerImpl, 432, 8).getValue()).value), fMo76toDpu2uoSUM), 1.0f);
            RoundedCornerShape roundedCornerShape = ShapeKt.ControlShape;
            BoxKt.Box(ImageKt.m38backgroundbw27NRU(ClipKt.m267shadows4CzXII$default(modifierFillMaxHeight, 1.0f, roundedCornerShape), z ? ColorKt.CanvasSurface : ColorKt.Canvas, roundedCornerShape), composerImpl, 0);
        } else {
            composerImpl.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
