package com.xuannguyen.cmtoppo.core;

import kotlin.ResultKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class CrossRegionDirection {
    public static final /* synthetic */ CrossRegionDirection[] $VALUES;
    public static final CrossRegionDirection CN_TO_GLO;
    public static final CrossRegionDirection GLO_TO_CN;

    static {
        CrossRegionDirection crossRegionDirection = new CrossRegionDirection("CN_TO_GLO", 0);
        CN_TO_GLO = crossRegionDirection;
        CrossRegionDirection crossRegionDirection2 = new CrossRegionDirection("GLO_TO_CN", 1);
        GLO_TO_CN = crossRegionDirection2;
        CrossRegionDirection[] crossRegionDirectionArr = {crossRegionDirection, crossRegionDirection2};
        $VALUES = crossRegionDirectionArr;
        ResultKt.enumEntries(crossRegionDirectionArr);
    }

    public static CrossRegionDirection valueOf(String str) {
        return (CrossRegionDirection) Enum.valueOf(CrossRegionDirection.class, str);
    }

    public static CrossRegionDirection[] values() {
        return (CrossRegionDirection[]) $VALUES.clone();
    }
}
