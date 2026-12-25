package com.xuannguyen.cmtoppo.core;

import kotlin.ResultKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class FlashPhaseKey {
    public static final /* synthetic */ FlashPhaseKey[] $VALUES;
    public static final FlashPhaseKey CN_CAMERA_APPLYING;
    public static final FlashPhaseKey CN_CAMERA_BACKUP;
    public static final FlashPhaseKey CN_CAMERA_PURGING;
    public static final FlashPhaseKey CN_CAMERA_RESTORING;
    public static final FlashPhaseKey DEVICE_NOTICE_APPLYING;
    public static final FlashPhaseKey DEVICE_NOTICE_PURGING;
    public static final FlashPhaseKey DRY_RUN;
    public static final FlashPhaseKey PRELOAD_STAGE2_APPLYING;
    public static final FlashPhaseKey PRELOAD_STAGE2_BACKUP;
    public static final FlashPhaseKey PRELOAD_STAGE2_PURGING;
    public static final FlashPhaseKey RF_AI_OPTIMIZING;
    public static final FlashPhaseKey RF_APPLYING;
    public static final FlashPhaseKey RF_BACKUP;
    public static final FlashPhaseKey RF_PURGING;
    public static final FlashPhaseKey RF_REVERTING;
    public static final FlashPhaseKey SM31_BACKUP;
    public static final FlashPhaseKey SM31_FETCHING_CALIBRAT;
    public static final FlashPhaseKey SM31_MINTING;
    public static final FlashPhaseKey SM31_PURGING;
    public static final FlashPhaseKey SM31_UPLOADING;
    public static final FlashPhaseKey VIVO_NV_BACKUP;
    public static final FlashPhaseKey VIVO_RESTORE_BACKUP;
    public static final FlashPhaseKey WORKER_START;
    public static final FlashPhaseKey ZALO_AUDIO_APPLYING;
    public static final FlashPhaseKey ZALO_AUDIO_PURGING;
    public static final FlashPhaseKey ZALO_AUDIO_REVERTING;

    static {
        FlashPhaseKey flashPhaseKey = new FlashPhaseKey("DRY_RUN", 0);
        DRY_RUN = flashPhaseKey;
        FlashPhaseKey flashPhaseKey2 = new FlashPhaseKey("WORKER_START", 1);
        WORKER_START = flashPhaseKey2;
        FlashPhaseKey flashPhaseKey3 = new FlashPhaseKey("VIVO_NV_BACKUP", 2);
        VIVO_NV_BACKUP = flashPhaseKey3;
        FlashPhaseKey flashPhaseKey4 = new FlashPhaseKey("VIVO_RESTORE_BACKUP", 3);
        VIVO_RESTORE_BACKUP = flashPhaseKey4;
        FlashPhaseKey flashPhaseKey5 = new FlashPhaseKey("SM31_FETCHING_CALIBRAT", 4);
        SM31_FETCHING_CALIBRAT = flashPhaseKey5;
        FlashPhaseKey flashPhaseKey6 = new FlashPhaseKey("SM31_BACKUP", 5);
        SM31_BACKUP = flashPhaseKey6;
        FlashPhaseKey flashPhaseKey7 = new FlashPhaseKey("SM31_MINTING", 6);
        SM31_MINTING = flashPhaseKey7;
        FlashPhaseKey flashPhaseKey8 = new FlashPhaseKey("SM31_UPLOADING", 7);
        SM31_UPLOADING = flashPhaseKey8;
        FlashPhaseKey flashPhaseKey9 = new FlashPhaseKey("SM31_PURGING", 8);
        SM31_PURGING = flashPhaseKey9;
        FlashPhaseKey flashPhaseKey10 = new FlashPhaseKey("PRELOAD_STAGE2_BACKUP", 9);
        PRELOAD_STAGE2_BACKUP = flashPhaseKey10;
        FlashPhaseKey flashPhaseKey11 = new FlashPhaseKey("PRELOAD_STAGE2_APPLYING", 10);
        PRELOAD_STAGE2_APPLYING = flashPhaseKey11;
        FlashPhaseKey flashPhaseKey12 = new FlashPhaseKey("PRELOAD_STAGE2_PURGING", 11);
        PRELOAD_STAGE2_PURGING = flashPhaseKey12;
        FlashPhaseKey flashPhaseKey13 = new FlashPhaseKey("CN_CAMERA_BACKUP", 12);
        CN_CAMERA_BACKUP = flashPhaseKey13;
        FlashPhaseKey flashPhaseKey14 = new FlashPhaseKey("CN_CAMERA_APPLYING", 13);
        CN_CAMERA_APPLYING = flashPhaseKey14;
        FlashPhaseKey flashPhaseKey15 = new FlashPhaseKey("CN_CAMERA_RESTORING", 14);
        CN_CAMERA_RESTORING = flashPhaseKey15;
        FlashPhaseKey flashPhaseKey16 = new FlashPhaseKey("CN_CAMERA_PURGING", 15);
        CN_CAMERA_PURGING = flashPhaseKey16;
        FlashPhaseKey flashPhaseKey17 = new FlashPhaseKey("ZALO_AUDIO_APPLYING", 16);
        ZALO_AUDIO_APPLYING = flashPhaseKey17;
        FlashPhaseKey flashPhaseKey18 = new FlashPhaseKey("ZALO_AUDIO_REVERTING", 17);
        ZALO_AUDIO_REVERTING = flashPhaseKey18;
        FlashPhaseKey flashPhaseKey19 = new FlashPhaseKey("ZALO_AUDIO_PURGING", 18);
        ZALO_AUDIO_PURGING = flashPhaseKey19;
        FlashPhaseKey flashPhaseKey20 = new FlashPhaseKey("DEVICE_NOTICE_APPLYING", 19);
        DEVICE_NOTICE_APPLYING = flashPhaseKey20;
        FlashPhaseKey flashPhaseKey21 = new FlashPhaseKey("DEVICE_NOTICE_PURGING", 20);
        DEVICE_NOTICE_PURGING = flashPhaseKey21;
        FlashPhaseKey flashPhaseKey22 = new FlashPhaseKey("RF_BACKUP", 21);
        RF_BACKUP = flashPhaseKey22;
        FlashPhaseKey flashPhaseKey23 = new FlashPhaseKey("RF_APPLYING", 22);
        RF_APPLYING = flashPhaseKey23;
        FlashPhaseKey flashPhaseKey24 = new FlashPhaseKey("RF_REVERTING", 23);
        RF_REVERTING = flashPhaseKey24;
        FlashPhaseKey flashPhaseKey25 = new FlashPhaseKey("RF_AI_OPTIMIZING", 24);
        RF_AI_OPTIMIZING = flashPhaseKey25;
        FlashPhaseKey flashPhaseKey26 = new FlashPhaseKey("RF_PURGING", 25);
        RF_PURGING = flashPhaseKey26;
        FlashPhaseKey[] flashPhaseKeyArr = {flashPhaseKey, flashPhaseKey2, flashPhaseKey3, flashPhaseKey4, flashPhaseKey5, flashPhaseKey6, flashPhaseKey7, flashPhaseKey8, flashPhaseKey9, flashPhaseKey10, flashPhaseKey11, flashPhaseKey12, flashPhaseKey13, flashPhaseKey14, flashPhaseKey15, flashPhaseKey16, flashPhaseKey17, flashPhaseKey18, flashPhaseKey19, flashPhaseKey20, flashPhaseKey21, flashPhaseKey22, flashPhaseKey23, flashPhaseKey24, flashPhaseKey25, flashPhaseKey26};
        $VALUES = flashPhaseKeyArr;
        ResultKt.enumEntries(flashPhaseKeyArr);
    }

    public static FlashPhaseKey valueOf(String str) {
        return (FlashPhaseKey) Enum.valueOf(FlashPhaseKey.class, str);
    }

    public static FlashPhaseKey[] values() {
        return (FlashPhaseKey[]) $VALUES.clone();
    }
}
