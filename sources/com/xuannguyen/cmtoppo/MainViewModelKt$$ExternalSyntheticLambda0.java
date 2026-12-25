package com.xuannguyen.cmtoppo;

import com.xuannguyen.cmtoppo.core.ReversibleFlowSession;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.SimUpgrade;
import com.xuannguyen.cmtoppo.core.VivoMarketSelection;
import com.xuannguyen.cmtoppo.core.ZaloAudioMode;
import java.io.File;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MainViewModelKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ ReversibleFlowSession f$0;
    public /* synthetic */ File f$1;

    public /* synthetic */ MainViewModelKt$$ExternalSyntheticLambda0(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                ReversibleFlowSession reversibleFlowSession = this.f$0;
                File file = this.f$1;
                RomProfile romProfile = (RomProfile) obj;
                DeviceInfo deviceInfo = (DeviceInfo) obj2;
                romProfile.getClass();
                deviceInfo.getClass();
                if (romProfile.isVivo() && !romProfile.getVivoRfUpgrade() && !romProfile.getVivoSm31Stage2() && !romProfile.getVivoPreloadStage2() && !romProfile.getVivoCnCamera() && !romProfile.getVivoZaloAudio() && !romProfile.getVivoDeviceNotice()) {
                    reversibleFlowSession.getClass();
                    Map map = ReversibleFlowSession.BUILTIN_BOM_CAL_PLANS;
                    String targetOem = SimUpgrade.readTargetOem(file);
                    if (targetOem != null) {
                        return targetOem;
                    }
                    Map map2 = VivoMarketSelection.LABELS;
                    Pair pairResolve = VivoMarketSelection.resolve(romProfile, reversibleFlowSession.getUi().targetMarket, SimUpgrade.excludedMarketFor(deviceInfo, romProfile));
                    if (pairResolve != null) {
                        return (String) pairResolve.second;
                    }
                }
                return null;
            default:
                ReversibleFlowSession reversibleFlowSession2 = this.f$0;
                File file2 = this.f$1;
                RomProfile romProfile2 = (RomProfile) obj;
                DeviceInfo deviceInfo2 = (DeviceInfo) obj2;
                romProfile2.getClass();
                deviceInfo2.getClass();
                if (!romProfile2.getVivoZaloAudio()) {
                    return "apply";
                }
                reversibleFlowSession2.getClass();
                Boolean bool = deviceInfo2.vivoZaloAudioOptimized;
                ZaloAudioMode zaloAudioMode = reversibleFlowSession2.getUi().zaloAudioMode;
                ZaloAudioMode zaloAudioMode2 = ZaloAudioMode.Revert;
                if (zaloAudioMode != zaloAudioMode2 || !Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    Map map3 = ReversibleFlowSession.BUILTIN_BOM_CAL_PLANS;
                    if (SimUpgrade.readZaloAudioMode(file2) != zaloAudioMode2 || !Intrinsics.areEqual(bool, Boolean.TRUE)) {
                        zaloAudioMode2 = ZaloAudioMode.Apply;
                    }
                }
                return zaloAudioMode2.wire;
        }
    }
}
