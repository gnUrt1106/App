package com.xuannguyen.cmtoppo.ui;

import androidx.activity.compose.BackHandlerKt$BackHandler$2$invoke$$inlined$onDispose$1;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotIdSet;
import androidx.compose.runtime.snapshots.SnapshotKt;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import org.conscrypt.FileClientSessionCache;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda19 implements Function1 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Function1 f$0;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda19(Function1 function1, byte b) {
        this.$r8$classId = b;
        this.f$0 = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.$r8$classId;
        Function1 function1 = this.f$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                int iIntValue = ((Integer) obj).intValue();
                JourneyEvent.ConfirmActivationMethod confirmActivationMethod = new JourneyEvent.ConfirmActivationMethod();
                confirmActivationMethod.tab = iIntValue;
                VarHandle.storeStoreFence();
                function1.invoke(confirmActivationMethod);
                if (iIntValue == 0) {
                    function1.invoke(JourneyEvent.MarkOrderInitAttempted.INSTANCE);
                }
                return Unit.INSTANCE;
            case 1:
                Long l = (Long) obj;
                l.getClass();
                return function1.invoke(l);
            case 2:
                Snapshot snapshot = (Snapshot) function1.invoke((SnapshotIdSet) obj);
                synchronized (SnapshotKt.lock) {
                    SnapshotKt.openSnapshots = SnapshotKt.openSnapshots.set(snapshot.getSnapshotId());
                }
                return snapshot;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                String str = (String) obj;
                str.getClass();
                if (str.length() <= 500) {
                    function1.invoke(str);
                }
                return Unit.INSTANCE;
            case 4:
                ((DisposableEffectScope) obj).getClass();
                BackHandlerKt$BackHandler$2$invoke$$inlined$onDispose$1 backHandlerKt$BackHandler$2$invoke$$inlined$onDispose$1 = new BackHandlerKt$BackHandler$2$invoke$$inlined$onDispose$1((byte) 15);
                backHandlerKt$BackHandler$2$invoke$$inlined$onDispose$1.$backCallback$inlined = function1;
                VarHandle.storeStoreFence();
                return backHandlerKt$BackHandler$2$invoke$$inlined$onDispose$1;
            case 5:
                String str2 = (String) obj;
                str2.getClass();
                String strReplace = str2.replace('\n', ' ');
                strReplace.getClass();
                function1.invoke(StringsKt.take(240, strReplace));
                return Unit.INSTANCE;
            case 6:
                String str3 = (String) obj;
                str3.getClass();
                UiAction.SelectVivoMarket selectVivoMarket = new UiAction.SelectVivoMarket();
                selectVivoMarket.market = str3;
                VarHandle.storeStoreFence();
                function1.invoke(selectVivoMarket);
                return Unit.INSTANCE;
            case 7:
                String str4 = (String) obj;
                str4.getClass();
                UiAction.SelectVivoRfMode selectVivoRfMode = new UiAction.SelectVivoRfMode();
                selectVivoRfMode.mode = str4;
                VarHandle.storeStoreFence();
                function1.invoke(selectVivoRfMode);
                return Unit.INSTANCE;
            case 8:
                String str5 = (String) obj;
                str5.getClass();
                UiAction.SetVivoRfUserSymptom setVivoRfUserSymptom = new UiAction.SetVivoRfUserSymptom();
                setVivoRfUserSymptom.symptom = str5;
                VarHandle.storeStoreFence();
                function1.invoke(setVivoRfUserSymptom);
                return Unit.INSTANCE;
            case 9:
                String str6 = (String) obj;
                str6.getClass();
                UiAction.SelectVivoCnCameraMode selectVivoCnCameraMode = new UiAction.SelectVivoCnCameraMode();
                selectVivoCnCameraMode.mode = str6;
                VarHandle.storeStoreFence();
                function1.invoke(selectVivoCnCameraMode);
                return Unit.INSTANCE;
            case 10:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                UiAction.SetVivoZaloAudioRevert setVivoZaloAudioRevert = new UiAction.SetVivoZaloAudioRevert();
                setVivoZaloAudioRevert.revert = zBooleanValue;
                VarHandle.storeStoreFence();
                function1.invoke(setVivoZaloAudioRevert);
                return Unit.INSTANCE;
            case 11:
                function1.invoke(new JourneyEvent.SetBackupConfirmed(((Boolean) obj).booleanValue()));
                return Unit.INSTANCE;
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                ((Boolean) obj).booleanValue();
                function1.invoke(UiAction.ConfirmSimLock.INSTANCE);
                return Unit.INSTANCE;
            default:
                function1.invoke(new JourneyEvent.SetBackupConfirmed(((Boolean) obj).booleanValue()));
                return Unit.INSTANCE;
        }
    }

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda19(byte b) {
        this.$r8$classId = b;
    }
}
