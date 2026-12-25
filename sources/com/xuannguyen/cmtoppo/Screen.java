package com.xuannguyen.cmtoppo;

import kotlin.ResultKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class Screen {
    public static final /* synthetic */ Screen[] $VALUES;
    public static final Screen Check;
    public static final Screen Done;
    public static final Screen Flash;
    public static final Screen Home;
    public static final Screen Prepare;

    static {
        Screen screen = new Screen("Home", 0);
        Home = screen;
        Screen screen2 = new Screen("Check", 1);
        Check = screen2;
        Screen screen3 = new Screen("Flash", 2);
        Flash = screen3;
        Screen screen4 = new Screen("Done", 3);
        Done = screen4;
        Screen screen5 = new Screen("Prepare", 4);
        Prepare = screen5;
        Screen[] screenArr = {screen, screen2, screen3, screen4, screen5};
        $VALUES = screenArr;
        ResultKt.enumEntries(screenArr);
    }

    public static Screen valueOf(String str) {
        return (Screen) Enum.valueOf(Screen.class, str);
    }

    public static Screen[] values() {
        return (Screen[]) $VALUES.clone();
    }
}
