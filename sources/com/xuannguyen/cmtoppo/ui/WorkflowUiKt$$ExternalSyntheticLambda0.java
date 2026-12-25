package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableLongState;
import androidx.compose.runtime.Updater;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.conscrypt.FileClientSessionCache;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ byte $r8$classId;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda0(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                return Updater.mutableStateOf$default(null);
            case 1:
                return Updater.mutableStateOf$default(Boolean.FALSE);
            case 2:
                return Updater.mutableStateOf$default(Boolean.FALSE);
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                return Updater.mutableStateOf$default(Boolean.FALSE);
            case 4:
                return Updater.mutableStateOf$default(Boolean.FALSE);
            case 5:
                return new ParcelableSnapshotMutableIntState(0);
            case 6:
                return Updater.mutableStateOf$default(Boolean.FALSE);
            case 7:
                return new ParcelableSnapshotMutableIntState(0);
            case 8:
                return Updater.mutableStateOf$default("");
            case 9:
                return Updater.mutableStateOf$default("");
            case 10:
                return Updater.mutableStateOf$default("");
            case 11:
                return Updater.mutableStateOf$default(null);
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                return Updater.mutableStateOf$default(Boolean.FALSE);
            case 13:
                return Updater.mutableStateOf$default(Boolean.FALSE);
            case 14:
                return Unit.INSTANCE;
            case 15:
                return Updater.mutableStateOf$default(Boolean.FALSE);
            case 16:
                return Updater.mutableStateOf$default("");
            case 17:
                return Updater.mutableStateOf$default(Boolean.FALSE);
            case 18:
                return Updater.mutableStateOf$default(Boolean.FALSE);
            case 19:
                return new ParcelableSnapshotMutableLongState(-1L);
            case 20:
                return Updater.mutableStateOf$default(Boolean.FALSE);
            case 21:
                return Updater.mutableStateOf$default(Boolean.FALSE);
            case 22:
                return Updater.mutableStateOf$default(Boolean.FALSE);
            case 23:
                return Updater.mutableStateOf$default("other");
            case 24:
                return Updater.mutableStateOf$default("");
            case 25:
                return Updater.mutableStateOf$default("app");
            default:
                return new ParcelableSnapshotMutableIntState(0);
        }
    }
}
