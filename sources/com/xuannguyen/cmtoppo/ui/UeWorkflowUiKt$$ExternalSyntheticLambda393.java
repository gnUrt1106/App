package com.xuannguyen.cmtoppo.ui;

import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda393 implements Function1 {
    public /* synthetic */ AndroidImageBitmap f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ boolean f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AndroidImageBitmap androidImageBitmap = this.f$0;
        int i = this.f$1;
        boolean z = this.f$2;
        DrawScope drawScope = (DrawScope) obj;
        drawScope.getClass();
        long width = (((long) androidImageBitmap.bitmap.getWidth()) << 32) | (((long) i) & 4294967295L);
        drawScope.mo389drawImageAZ2fEMs(androidImageBitmap, 0L, width, (1002 & 16) != 0 ? width : (((long) ((int) Float.intBitsToFloat((int) (drawScope.mo407getSizeNHjbRc() & 4294967295L)))) & 4294967295L) | (((long) ((int) Float.intBitsToFloat((int) (drawScope.mo407getSizeNHjbRc() >> 32)))) << 32), (1002 & 32) != 0 ? 1.0f : 0.0f, (1002 & 128) != 0 ? null : null, (1002 & 512) != 0 ? 1 : 0);
        float f = z ? 0.8f : 0.02f;
        float f2 = z ? 0.18f : 0.96f;
        long j = ColorKt.Brand;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawScope.mo407getSizeNHjbRc() >> 32)) * f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawScope.mo407getSizeNHjbRc() & 4294967295L)) * (z ? 0.6f : 0.1f))) & 4294967295L);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (drawScope.mo407getSizeNHjbRc() >> 32)) * f2;
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawScope.mo407getSizeNHjbRc() & 4294967295L)) * (z ? 0.32f : 0.8f))) & 4294967295L);
        float fMo79toPx0680j_4 = drawScope.mo79toPx0680j_4(8.0f);
        drawScope.mo394drawRoundRectuAw5IA(j, (224 & 2) != 0 ? 0L : jFloatToRawIntBits, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(fMo79toPx0680j_4)) << 32) | (((long) Float.floatToRawIntBits(fMo79toPx0680j_4)) & 4294967295L), new Stroke(drawScope.mo79toPx0680j_4(3.0f), 0.0f, 0, 0, 30));
        return Unit.INSTANCE;
    }
}
