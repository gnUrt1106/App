package com.xuannguyen.cmtoppo.core;

import kotlin.ResultKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoVaultBackupKind {
    public static final /* synthetic */ VivoVaultBackupKind[] $VALUES;
    public static final VivoVaultBackupKind CN_CAMERA;
    public static final VivoVaultBackupKind PRELOAD_STAGE2;
    public static final VivoVaultBackupKind RF_UPGRADE;
    public static final VivoVaultBackupKind STAGE2_PREMINT;
    public static final VivoVaultBackupKind SYSTEM_INSTALL;

    static {
        VivoVaultBackupKind vivoVaultBackupKind = new VivoVaultBackupKind("SYSTEM_INSTALL", 0);
        SYSTEM_INSTALL = vivoVaultBackupKind;
        VivoVaultBackupKind vivoVaultBackupKind2 = new VivoVaultBackupKind("STAGE2_PREMINT", 1);
        STAGE2_PREMINT = vivoVaultBackupKind2;
        VivoVaultBackupKind vivoVaultBackupKind3 = new VivoVaultBackupKind("PRELOAD_STAGE2", 2);
        PRELOAD_STAGE2 = vivoVaultBackupKind3;
        VivoVaultBackupKind vivoVaultBackupKind4 = new VivoVaultBackupKind("CN_CAMERA", 3);
        CN_CAMERA = vivoVaultBackupKind4;
        VivoVaultBackupKind vivoVaultBackupKind5 = new VivoVaultBackupKind("RF_UPGRADE", 4);
        RF_UPGRADE = vivoVaultBackupKind5;
        VivoVaultBackupKind[] vivoVaultBackupKindArr = {vivoVaultBackupKind, vivoVaultBackupKind2, vivoVaultBackupKind3, vivoVaultBackupKind4, vivoVaultBackupKind5};
        $VALUES = vivoVaultBackupKindArr;
        ResultKt.enumEntries(vivoVaultBackupKindArr);
    }

    public static VivoVaultBackupKind valueOf(String str) {
        return (VivoVaultBackupKind) Enum.valueOf(VivoVaultBackupKind.class, str);
    }

    public static VivoVaultBackupKind[] values() {
        return (VivoVaultBackupKind[]) $VALUES.clone();
    }
}
