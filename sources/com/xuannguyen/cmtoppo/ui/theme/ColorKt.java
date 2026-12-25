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
    public static final long DarkBrandContainer;
    public static final long DarkCanvas;
    public static final long DarkCanvasSurface;
    public static final long DarkDangerContainer;
    public static final long DarkInk;
    public static final long DarkMuted;
    public static final long DarkOutline;
    public static final long DarkSeparator;
    public static final long DarkSuccessContainer;
    public static final long DarkTrack;
    public static final long DarkWarningContainer;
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
        // Distinct semantic danger color (#8C1D18) and container (#FFDAD6) separated from Brand (#C8232C / #FDECEC).
        Danger = androidx.compose.ui.graphics.ColorKt.Color(4287372568L);
        DangerContainer = androidx.compose.ui.graphics.ColorKt.Color(4294957782L);
        Canvas = androidx.compose.ui.graphics.ColorKt.Color(4294111991L);
        CanvasSurface = androidx.compose.ui.graphics.ColorKt.Color(4294967295L);
        // WCAG AA/1.4.11 improved contrast tokens for light theme.
        Separator = androidx.compose.ui.graphics.ColorKt.Color(4291282892L);
        Outline = androidx.compose.ui.graphics.ColorKt.Color(4287532691L);
        Track = androidx.compose.ui.graphics.ColorKt.Color(4293125096L);
        Muted = androidx.compose.ui.graphics.ColorKt.Color(4283979868L);
        Ink = androidx.compose.ui.graphics.ColorKt.Color(4280032286L);
        BrandSoft = androidx.compose.ui.graphics.ColorKt.Color(Color.m352getRedimpl(jColor), Color.m351getGreenimpl(jColor), Color.m349getBlueimpl(jColor), 0.65f, Color.m350getColorSpaceimpl(jColor));
        // Dark theme palette tokens ready for CMTOppoTheme darkColorScheme wiring in original Kotlin source.
        DarkCanvas = androidx.compose.ui.graphics.ColorKt.Color(4279308564L);
        DarkCanvasSurface = androidx.compose.ui.graphics.ColorKt.Color(4280032286L);
        DarkInk = androidx.compose.ui.graphics.ColorKt.Color(4294111991L);
        DarkMuted = androidx.compose.ui.graphics.ColorKt.Color(4289638067L);
        DarkOutline = androidx.compose.ui.graphics.ColorKt.Color(4285624694L);
        DarkSeparator = androidx.compose.ui.graphics.ColorKt.Color(4282006074L);
        DarkTrack = androidx.compose.ui.graphics.ColorKt.Color(4282006074L);
        DarkBrandContainer = androidx.compose.ui.graphics.ColorKt.Color(4283635224L);
        DarkDangerContainer = androidx.compose.ui.graphics.ColorKt.Color(4285468428L);
        DarkSuccessContainer = androidx.compose.ui.graphics.ColorKt.Color(4279516440L);
        DarkWarningContainer = androidx.compose.ui.graphics.ColorKt.Color(4282791174L);
    }
}
