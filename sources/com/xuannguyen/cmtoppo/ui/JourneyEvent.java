package com.xuannguyen.cmtoppo.ui;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public interface JourneyEvent {

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class AcceptBasics implements JourneyEvent {
        public WorkflowState state;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AcceptBasics) && this.state.equals(((AcceptBasics) obj).state);
        }

        public final int hashCode() {
            return Boolean.hashCode(true) + (this.state.hashCode() * 31);
        }

        public final String toString() {
            return "AcceptBasics(state=" + this.state + ", ueChannel=true)";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class ConfirmActivationMethod implements JourneyEvent {
        public int tab;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ConfirmActivationMethod) && this.tab == ((ConfirmActivationMethod) obj).tab;
        }

        public final int hashCode() {
            return Integer.hashCode(this.tab);
        }

        public final String toString() {
            return ObjectListKt$$ExternalSyntheticOutline0.m("ConfirmActivationMethod(tab=", this.tab, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class ConsumePendingTool implements JourneyEvent {
        public WorkflowState state;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ConsumePendingTool) && this.state.equals(((ConsumePendingTool) obj).state);
        }

        public final int hashCode() {
            return Boolean.hashCode(true) + (this.state.hashCode() * 31);
        }

        public final String toString() {
            return "ConsumePendingTool(state=" + this.state + ", ueChannel=true)";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class DismissChoiceConfirmation implements JourneyEvent {
        public static final DismissChoiceConfirmation INSTANCE = new DismissChoiceConfirmation();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DismissChoiceConfirmation);
        }

        public final int hashCode() {
            return -1018668847;
        }

        public final String toString() {
            return "DismissChoiceConfirmation";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class DismissConnectionOnly implements JourneyEvent {
        public final WorkflowState state;

        public DismissConnectionOnly(WorkflowState workflowState) {
            this.state = workflowState;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof DismissConnectionOnly) && this.state.equals(((DismissConnectionOnly) obj).state);
        }

        public final int hashCode() {
            return Boolean.hashCode(true) + (this.state.hashCode() * 31);
        }

        public final String toString() {
            return "DismissConnectionOnly(state=" + this.state + ", ueChannel=true)";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class DismissRequestConfirmation implements JourneyEvent {
        public static final DismissRequestConfirmation INSTANCE = new DismissRequestConfirmation();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DismissRequestConfirmation);
        }

        public final int hashCode() {
            return -352224407;
        }

        public final String toString() {
            return "DismissRequestConfirmation";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class LeaveChoice implements JourneyEvent {
        public final WorkflowState state;

        public LeaveChoice(WorkflowState workflowState) {
            this.state = workflowState;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof LeaveChoice) && this.state.equals(((LeaveChoice) obj).state);
        }

        public final int hashCode() {
            return Boolean.hashCode(true) + (this.state.hashCode() * 31);
        }

        public final String toString() {
            return "LeaveChoice(state=" + this.state + ", ueChannel=true)";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class MarkOrderInitAttempted implements JourneyEvent {
        public static final MarkOrderInitAttempted INSTANCE = new MarkOrderInitAttempted();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof MarkOrderInitAttempted);
        }

        public final int hashCode() {
            return -1561215126;
        }

        public final String toString() {
            return "MarkOrderInitAttempted";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class NavigateBack implements JourneyEvent {
        public WorkflowState state;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof NavigateBack) && this.state.equals(((NavigateBack) obj).state);
        }

        public final int hashCode() {
            return Boolean.hashCode(true) + (this.state.hashCode() * 31);
        }

        public final String toString() {
            return "NavigateBack(state=" + this.state + ", ueChannel=true)";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class OpenConnectionForChoice implements JourneyEvent {
        public final WorkflowState state;

        public OpenConnectionForChoice(WorkflowState workflowState) {
            this.state = workflowState;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof OpenConnectionForChoice) && this.state.equals(((OpenConnectionForChoice) obj).state);
        }

        public final int hashCode() {
            return Boolean.hashCode(true) + (this.state.hashCode() * 31);
        }

        public final String toString() {
            return "OpenConnectionForChoice(state=" + this.state + ", ueChannel=true)";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class OpenConnectionForTool implements JourneyEvent {
        public WorkflowState state;
        public UiAction tool;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof OpenConnectionForTool)) {
                return false;
            }
            OpenConnectionForTool openConnectionForTool = (OpenConnectionForTool) obj;
            return this.tool.equals(openConnectionForTool.tool) && this.state.equals(openConnectionForTool.state);
        }

        public final int hashCode() {
            return Boolean.hashCode(true) + ((this.state.hashCode() + (this.tool.hashCode() * 31)) * 31);
        }

        public final String toString() {
            return "OpenConnectionForTool(tool=" + this.tool + ", state=" + this.state + ", ueChannel=true)";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class PickProfile implements JourneyEvent {
        public final String profileHash;
        public final String profileId;
        public final boolean ueChannel;

        public PickProfile(String str, String str2, boolean z) {
            str.getClass();
            str2.getClass();
            this.profileHash = str;
            this.profileId = str2;
            this.ueChannel = z;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PickProfile)) {
                return false;
            }
            PickProfile pickProfile = (PickProfile) obj;
            return Intrinsics.areEqual(this.profileHash, pickProfile.profileHash) && Intrinsics.areEqual(this.profileId, pickProfile.profileId) && this.ueChannel == pickProfile.ueChannel;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.ueChannel) + ObjectListKt$$ExternalSyntheticOutline0.m(this.profileHash.hashCode() * 31, 31, this.profileId);
        }

        public final String toString() {
            return ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m3m("PickProfile(profileHash=", this.profileHash, ", profileId=", this.profileId, ", ueChannel="), this.ueChannel, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class ReopenChoice implements JourneyEvent {
        public final WorkflowState state;

        public ReopenChoice(WorkflowState workflowState) {
            this.state = workflowState;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ReopenChoice) && this.state.equals(((ReopenChoice) obj).state);
        }

        public final int hashCode() {
            return Boolean.hashCode(true) + (this.state.hashCode() * 31);
        }

        public final String toString() {
            return "ReopenChoice(state=" + this.state + ", ueChannel=true)";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class RetryOrderInit implements JourneyEvent {
        public static final RetryOrderInit INSTANCE = new RetryOrderInit();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RetryOrderInit);
        }

        public final int hashCode() {
            return 1920422949;
        }

        public final String toString() {
            return "RetryOrderInit";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class SelectActivationTab implements JourneyEvent {
        public final boolean openRequestConfirmation;
        public final int tab;

        public SelectActivationTab(boolean z, int i) {
            this.tab = i;
            this.openRequestConfirmation = z;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SelectActivationTab)) {
                return false;
            }
            SelectActivationTab selectActivationTab = (SelectActivationTab) obj;
            return this.tab == selectActivationTab.tab && this.openRequestConfirmation == selectActivationTab.openRequestConfirmation;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.openRequestConfirmation) + (Integer.hashCode(this.tab) * 31);
        }

        public final String toString() {
            return "SelectActivationTab(tab=" + this.tab + ", openRequestConfirmation=" + this.openRequestConfirmation + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public abstract class SelectGoal implements JourneyEvent {
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class SetBackupConfirmed implements JourneyEvent {
        public final boolean confirmed;

        public SetBackupConfirmed(boolean z) {
            this.confirmed = z;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SetBackupConfirmed) && this.confirmed == ((SetBackupConfirmed) obj).confirmed;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.confirmed);
        }

        public final String toString() {
            return "SetBackupConfirmed(confirmed=" + this.confirmed + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class SyncWorkflow implements JourneyEvent {
        public WorkflowState state;

        public SyncWorkflow(WorkflowState workflowState) {
            this.state = workflowState;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SyncWorkflow) && this.state.equals(((SyncWorkflow) obj).state);
        }

        public final int hashCode() {
            return Boolean.hashCode(true) + (this.state.hashCode() * 31);
        }

        public final String toString() {
            return "SyncWorkflow(state=" + this.state + ", ueChannel=true)";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class ToggleAdvancedOptions implements JourneyEvent {
        public WorkflowState state;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ToggleAdvancedOptions) && this.state.equals(((ToggleAdvancedOptions) obj).state);
        }

        public final int hashCode() {
            return Boolean.hashCode(true) + (this.state.hashCode() * 31);
        }

        public final String toString() {
            return "ToggleAdvancedOptions(state=" + this.state + ", ueChannel=true)";
        }
    }
}
