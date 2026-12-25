package com.xuannguyen.cmtoppo.ui.theme;

import androidx.compose.ui.graphics.Color;
import com.xuannguyen.cmtoppo.BuildConfig;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ColorKt {
    public static final long Brand;
    public static final long BrandContainer;
    public static final long BrandSoft;
    public static final long Canvas;
    public static final long CanvasSurface;
    public static final long Danger;
    public static final long DangerContainer;
    public static final long Ink;
    public static final long Muted;
    public static final long OnBrand;
    public static final long Outline;
    public static final long Separator;
    public static final long Success;
    public static final long SuccessContainer;
    public static final long Track;
    public static final long Warning;
    public static final long WarningContainer;

    static {
        long jColor = androidx.compose.ui.graphics.ColorKt.Color(BuildConfig.BRAND_PRIMARY_ARGB);
        Brand = jColor;
        OnBrand = androidx.compose.ui.graphics.ColorKt.Color(4294967295L);
        BrandContainer = androidx.compose.ui.graphics.ColorKt.Color(BuildConfig.BRAND_CONTAINER_ARGB);
        Success = androidx.compose.ui.graphics.ColorKt.Color(4280187708L);
        SuccessContainer = androidx.compose.ui.graphics.ColorKt.Color(4293457388L);
        Warning = androidx.compose.ui.graphics.ColorKt.Color(4288305920L);
        WarningContainer = androidx.compose.ui.graphics.ColorKt.Color(4294964448L);
        Danger = androidx.compose.ui.graphics.ColorKt.Color(4289930782L);
        DangerContainer = androidx.compose.ui.graphics.ColorKt.Color(BuildConfig.BRAND_CONTAINER_ARGB);
        Canvas = androidx.compose.ui.graphics.ColorKt.Color(4294111991L);
        CanvasSurface = androidx.compose.ui.graphics.ColorKt.Color(4294967295L);
        Separator = androidx.compose.ui.graphics.ColorKt.Color(4293256682L);
        Outline = androidx.compose.ui.graphics.ColorKt.Color(4291940822L);
        Track = androidx.compose.ui.graphics.ColorKt.Color(4293125096L);
        Muted = androidx.compose.ui.graphics.ColorKt.Color(4285295728L);
        Ink = androidx.compose.ui.graphics.ColorKt.Color(4280032286L);
        BrandSoft = androidx.compose.ui.graphics.ColorKt.Color(Color.m352getRedimpl(jColor), Color.m351getGreenimpl(jColor), Color.m349getBlueimpl(jColor), 0.45f, Color.m350getColorSpaceimpl(jColor));
    }
}
