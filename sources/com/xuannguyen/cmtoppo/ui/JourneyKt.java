package com.xuannguyen.cmtoppo.ui;

import com.xuannguyen.cmtoppo.Screen;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.service.Access;
import com.xuannguyen.cmtoppo.service.ServiceOffer;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public abstract class JourneyKt {
    public static final List ueSteps = UnsignedKt.listOf((Object[]) new Journey[]{Journey.Choose, Journey.Connection, Journey.Download, Journey.Activate, Journey.Install, Journey.Restart});

    public static final CustomerGoal customerGoal(RomProfile romProfile, boolean z) {
        Set of;
        romProfile.getClass();
        romProfile.getClass();
        String str = romProfile.flow;
        boolean z2 = romProfile.wipeData;
        if (!z2 && ((!Intrinsics.areEqual(romProfile.deviceId, "find_x10") || !Intrinsics.areEqual(str, "global_repair")) && (romProfile.getSimLockUpgrade() || romProfile.getSimUpgrade() || romProfile.copiesDevice || romProfile.getDevicePolicy() || romProfile.getCapacityGuard() || Intrinsics.areEqual(str, "global_repair") || (romProfile.getSourceRegion().equals(romProfile.getTargetRegion()) && Intrinsics.areEqual(romProfile.sourceVersion, romProfile.targetVersion))))) {
            of = TuplesKt.setOf(CustomerGoal.Repair);
        } else if (romProfile.optionalWipe) {
            of = ArraysKt.toSet(new CustomerGoal[]{CustomerGoal.Keep, CustomerGoal.Wipe});
        } else {
            of = z2 ? TuplesKt.setOf(CustomerGoal.Wipe) : TuplesKt.setOf(CustomerGoal.Keep);
        }
        Set set = of;
        Object obj = null;
        if (set instanceof List) {
            List list = (List) set;
            if (list.size() == 1) {
                obj = list.get(0);
            }
        } else {
            Iterator it = set.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                if (!it.hasNext()) {
                    obj = next;
                }
            }
        }
        CustomerGoal customerGoal = (CustomerGoal) obj;
        if (customerGoal == null) {
            return z ? CustomerGoal.Wipe : CustomerGoal.Keep;
        }
        return customerGoal;
    }

    public static final InstallStage installStage(WorkflowState workflowState) {
        if (workflowState.dryRunPassed) {
            return InstallStage.DryRun;
        }
        if (workflowState.getRunning() && (workflowState.screen == Screen.Flash || workflowState.workerRunning)) {
            return InstallStage.Running;
        }
        if (workflowState.startedSession) {
            return InstallStage.Resume;
        }
        if (workflowState.preservationReviewPending) {
            return InstallStage.PreservationReview;
        }
        return (!workflowState.rootProbed || (workflowState.profile.getModern() && !workflowState.hasPlan)) ? InstallStage.Prepare : InstallStage.Confirm;
    }

    public static final boolean shouldAutoInitOrder(Journey journey, int i, WorkflowState workflowState, boolean z) {
        journey.getClass();
        if (journey != Journey.Activate || i != 0 || StringsKt.isBlank(workflowState.sessionId)) {
            return false;
        }
        if (!(workflowState.isIntl() && workflowState.getCanCreateUsdt()) && (workflowState.isIntl() || !workflowState.getCanCreateQr())) {
            return false;
        }
        ServiceOffer serviceOfferOfferFor = workflowState.offerFor(workflowState.profile.id);
        return (serviceOfferOfferFor == null || !serviceOfferOfferFor.paused || workflowState.isVivoCnCameraRollbackAllowedUnderPause()) && workflowState.access == Access.None && workflowState.serviceReceipt == null && !workflowState.startedSession && !workflowState.completedSession && !z;
    }
}
