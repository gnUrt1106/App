package com.xuannguyen.cmtoppo.ui.theme;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.material3.Typography;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontListFontFamily;
import androidx.compose.ui.text.font.FontVariation$SettingInt;
import androidx.compose.ui.text.font.FontVariation$Settings;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.font.ResourceFont;
import androidx.compose.ui.text.internal.InlineClassHelperKt;
import androidx.tracing.Trace;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public abstract class TypeKt {
    public static final FontListFontFamily Inter;
    public static final Typography Typography;

    static {
        List listListOf = UnsignedKt.listOf((Object[]) new Integer[]{400, 500, 600, 700});
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf));
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            FontWeight fontWeight = new FontWeight(iIntValue);
            if (1 > iIntValue || iIntValue >= 1001) {
                InlineClassHelperKt.throwIllegalArgumentException("'wght' value must be in [1, 1000]. Actual: " + iIntValue);
            }
            FontVariation$SettingInt fontVariation$SettingInt = new FontVariation$SettingInt();
            fontVariation$SettingInt.value = iIntValue;
            VarHandle.storeStoreFence();
            FontVariation$SettingInt[] fontVariation$SettingIntArr = {fontVariation$SettingInt};
            FontVariation$Settings fontVariation$Settings = new FontVariation$Settings();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            FontVariation$SettingInt fontVariation$SettingInt2 = fontVariation$SettingIntArr[0];
            String axisName = fontVariation$SettingInt2.getAxisName();
            Object arrayList2 = linkedHashMap.get(axisName);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(axisName, arrayList2);
            }
            ((List) arrayList2).add(fontVariation$SettingInt2);
            ArrayList arrayList3 = new ArrayList();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str = (String) entry.getKey();
                List list = (List) entry.getValue();
                if (list.size() != 1) {
                    StringBuilder sb = new StringBuilder("'");
                    sb.append(str);
                    sb.append("' must be unique. Actual [ [");
                    Util$$ExternalSyntheticLambda2.m$1((Object) ObjectListKt$$ExternalSyntheticOutline0.m(sb, CollectionsKt.joinToString$default(list, null, null, null, null, 63), ']'));
                    return;
                }
                CollectionsKt__MutableCollectionsKt.addAll(list, arrayList3);
            }
            ArrayList arrayList4 = new ArrayList(arrayList3);
            fontVariation$Settings.settings = arrayList4;
            int size = arrayList4.size();
            for (int i = 0; i < size; i++) {
                ((FontVariation$SettingInt) arrayList4.get(i)).getClass();
            }
            VarHandle.storeStoreFence();
            ResourceFont resourceFont = new ResourceFont();
            resourceFont.weight = fontWeight;
            resourceFont.variationSettings = fontVariation$Settings;
            VarHandle.storeStoreFence();
            arrayList.add(resourceFont);
        }
        FontListFontFamily fontListFontFamily = new FontListFontFamily();
        fontListFontFamily.fonts = arrayList;
        if (arrayList.isEmpty()) {
            InlineClassHelperKt.throwIllegalStateException("At least one font should be passed to FontFamily");
        }
        VarHandle.storeStoreFence();
        Inter = fontListFontFamily;
        TextStyle textStyleStyle = style(48, 52, 700, -1.0d);
        TextStyle textStyleStyle2 = style(40, 46, 700, -0.8d);
        TextStyle textStyleStyle3 = style(34, 40, 700, -0.7d);
        TextStyle textStyleStyle4 = style(32, 38, 700, -0.6d);
        TextStyle textStyleStyle5 = style(28, 34, 700, -0.5d);
        TextStyle textStyleStyle6 = style(24, 30, 700, -0.4d);
        TextStyle textStyleStyle7 = style(22, 28, 600, -0.3d);
        TextStyle textStyleStyle8 = style(17, 22, 600, -0.2d);
        TextStyle textStyleStyle9 = style(15, 20, 600, -0.1d);
        TextStyle textStyleStyle10 = style(17, 24, 400, -0.2d);
        TextStyle textStyleStyle11 = style(15, 20, 400, -0.1d);
        TextStyle textStyleStyle12 = style(13, 18, 400, 0.0d);
        TextStyle textStyleStyle13 = style(17, 22, 600, -0.2d);
        TextStyle textStyleStyle14 = style(13, 18, 500, 0.0d);
        TextStyle textStyleStyle15 = style(12, 16, 600, 0.6d);
        Typography = new Typography(textStyleStyle, textStyleStyle2, textStyleStyle3, textStyleStyle4, textStyleStyle5, textStyleStyle6, textStyleStyle7, textStyleStyle8, textStyleStyle9, textStyleStyle10, textStyleStyle11, textStyleStyle12, textStyleStyle13, textStyleStyle14, textStyleStyle15, textStyleStyle, textStyleStyle2, textStyleStyle3, textStyleStyle4, textStyleStyle5, textStyleStyle6, textStyleStyle7, textStyleStyle8, textStyleStyle9, textStyleStyle10, textStyleStyle11, textStyleStyle12, textStyleStyle13, textStyleStyle14, textStyleStyle15);
    }

    public static final TextStyle style(int i, int i2, int i3, double d) {
        long sp = Trace.getSp(i);
        long sp2 = Trace.getSp(i2);
        return new TextStyle(0L, sp, new FontWeight(i3), Inter, Trace.getSp(d), 0, sp2, 16645977);
    }
}
