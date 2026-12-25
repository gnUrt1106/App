package com.xuannguyen.cmtoppo.core;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public interface IShellBridge extends IInterface {
    public static final String DESCRIPTOR = "com.xuannguyen.cmtoppo.core.IShellBridge";

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public static class _Parcel {
        /* JADX INFO: renamed from: -$$Nest$smreadTypedObject, reason: not valid java name */
        public static /* bridge */ /* synthetic */ Object m658$$Nest$smreadTypedObject(Parcel parcel) {
            return readTypedObject(parcel, ParcelFileDescriptor.CREATOR);
        }

        private static <T> T readTypedObject(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void writeTypedObject(Parcel parcel, T t, int i) {
            if (t == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t.writeToParcel(parcel, i);
            }
        }
    }

    String cancelEngine(String str);

    String changePhotosAiLabel(boolean z);

    String cleanTemporaryRoot(String str);

    String cleanupSnapshot(String str);

    void clearEvacuatedRom(String str);

    String deploy(ParcelFileDescriptor parcelFileDescriptor, ParcelFileDescriptor parcelFileDescriptor2, String str, String str2, String str3, String str4, String str5);

    void destroy();

    String deviceBinding();

    String diagnosticSnapshot(String str, String str2, String str3);

    String diagnostics();

    String dispatchCommittedWipeReboot(String str, String str2);

    String dispatchPreWriteRootRestart(String str);

    String dispatchPreWriteStagedReboot(String str);

    String dispatchVerifiedNormalReboot(String str);

    String dryRun(String str);

    String dumpVivoNvBackup(String str);

    String dumpVivoStage2NvBackup(String str);

    String enginePackageProbe();

    String factoryIdentityEvidence(String str);

    String finishKeepBoot(String str);

    boolean fullRootAvailable();

    boolean hasRecoveryKey();

    String identity();

    String inspectCompatibility(String str);

    String observeEngineProgress();

    String observeKeepBoot(String str);

    String observeRetainedWorker(String str, String str2, String str3, int i);

    ParcelFileDescriptor openEvacuatedRom(String str, long j);

    String operationQuery(String str);

    String photosAiLabelStatus();

    String plan(String str);

    String prepareExecution(String str);

    String prepareSimEnvironment(String str, boolean z);

    String probe(String str);

    String purgeVivoStage2RootArtifacts(String str);

    String readBootDiagnostic(String str, String str2);

    String readDebugAnchor();

    String readInterruptedWrite(String str, String str2, String str3, String str4, String str5);

    String reboot(String str);

    String recoveryProof(String str, String str2, boolean z);

    void requireNoPendingStagedSessions();

    String resetPendingOta(String str);

    String resolveFactoryIdentity();

    boolean restartAfterRootTimeout(String str);

    String restoreOplusExSystemServicePostboot(boolean z);

    String restoreOta();

    String retireKeepRootBeforeReboot(String str, String str2);

    String retirePostbootTemporaryRoot();

    boolean rootAvailable();

    String rootLog();

    String rootOnce(String str);

    String runVivoDeviceNoticeFix(String str, String str2, long j);

    String runVivoGnssQuickFix();

    String runVivoGnssQuickFixEx(boolean z);

    String runVivoGnssQuickFixV3(boolean z, boolean z2);

    String runVivoPostFix(String str);

    String runVivoStage2Sm31(String str);

    String runVivoZaloAudioFix(String str, boolean z);

    boolean running(String str);

    String simLockStatus();

    String simUpgradeStatus();

    String stageEvacuatedRom(ParcelFileDescriptor parcelFileDescriptor, String str, long j);

    String start(String str);

    String supportAssessment(String str);

    String syncKeepDisplay(String str, String str2, String str3);

    String syncKeepDisplayPreboot(String str, String str2);

    String temporaryRootStatus(String str);

    void trustRuntime(String str);

    void trustRuntimeFile(ParcelFileDescriptor parcelFileDescriptor);

    void trustUeCatalog(String str);

    void trustUeCatalogFile(ParcelFileDescriptor parcelFileDescriptor);

    String unquiesceKeepOta(boolean z);

    String verifyVivoDeviceNoticeFix();

    String verifyVivoRfPostboot(String str);

    String verifyVivoStage2Postboot();

    String verifyVivoZaloAudioFix();

    String workerStatus(String str);

    void writeDebugAnchor(String str);

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public static class Default implements IShellBridge {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String cancelEngine(String str) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String changePhotosAiLabel(boolean z) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String cleanTemporaryRoot(String str) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String cleanupSnapshot(String str) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String deploy(ParcelFileDescriptor parcelFileDescriptor, ParcelFileDescriptor parcelFileDescriptor2, String str, String str2, String str3, String str4, String str5) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String deviceBinding() {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String diagnosticSnapshot(String str, String str2, String str3) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String diagnostics() {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String dispatchCommittedWipeReboot(String str, String str2) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String dispatchPreWriteRootRestart(String str) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String dispatchPreWriteStagedReboot(String str) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String dispatchVerifiedNormalReboot(String str) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String dryRun(String str) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String dumpVivoNvBackup(String str) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String dumpVivoStage2NvBackup(String str) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String enginePackageProbe() {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String factoryIdentityEvidence(String str) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String finishKeepBoot(String str) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public boolean fullRootAvailable() {
            return false;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public boolean hasRecoveryKey() {
            return false;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String identity() {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String inspectCompatibility(String str) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String observeEngineProgress() {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String observeKeepBoot(String str) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String observeRetainedWorker(String str, String str2, String str3, int i) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public ParcelFileDescriptor openEvacuatedRom(String str, long j) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String operationQuery(String str) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String photosAiLabelStatus() {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String plan(String str) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String prepareExecution(String str) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String prepareSimEnvironment(String str, boolean z) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String probe(String str) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String purgeVivoStage2RootArtifacts(String str) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String readBootDiagnostic(String str, String str2) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String readDebugAnchor() {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String readInterruptedWrite(String str, String str2, String str3, String str4, String str5) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String reboot(String str) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String recoveryProof(String str, String str2, boolean z) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String resetPendingOta(String str) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String resolveFactoryIdentity() {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public boolean restartAfterRootTimeout(String str) {
            return false;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String restoreOplusExSystemServicePostboot(boolean z) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String restoreOta() {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String retireKeepRootBeforeReboot(String str, String str2) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String retirePostbootTemporaryRoot() {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public boolean rootAvailable() {
            return false;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String rootLog() {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String rootOnce(String str) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String runVivoDeviceNoticeFix(String str, String str2, long j) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String runVivoGnssQuickFix() {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String runVivoGnssQuickFixEx(boolean z) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String runVivoGnssQuickFixV3(boolean z, boolean z2) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String runVivoPostFix(String str) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String runVivoStage2Sm31(String str) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String runVivoZaloAudioFix(String str, boolean z) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public boolean running(String str) {
            return false;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String simLockStatus() {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String simUpgradeStatus() {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String stageEvacuatedRom(ParcelFileDescriptor parcelFileDescriptor, String str, long j) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String start(String str) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String supportAssessment(String str) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String syncKeepDisplay(String str, String str2, String str3) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String syncKeepDisplayPreboot(String str, String str2) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String temporaryRootStatus(String str) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String unquiesceKeepOta(boolean z) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String verifyVivoDeviceNoticeFix() {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String verifyVivoRfPostboot(String str) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String verifyVivoStage2Postboot() {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String verifyVivoZaloAudioFix() {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public String workerStatus(String str) {
            return null;
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public void destroy() {
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public void requireNoPendingStagedSessions() {
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public void clearEvacuatedRom(String str) {
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public void trustRuntime(String str) {
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public void trustRuntimeFile(ParcelFileDescriptor parcelFileDescriptor) {
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public void trustUeCatalog(String str) {
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public void trustUeCatalogFile(ParcelFileDescriptor parcelFileDescriptor) {
        }

        @Override // com.xuannguyen.cmtoppo.core.IShellBridge
        public void writeDebugAnchor(String str) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public static abstract class Stub extends Binder implements IShellBridge {
        static final int TRANSACTION_cancelEngine = 42;
        static final int TRANSACTION_changePhotosAiLabel = 36;
        static final int TRANSACTION_cleanTemporaryRoot = 33;
        static final int TRANSACTION_cleanupSnapshot = 13;
        static final int TRANSACTION_clearEvacuatedRom = 51;
        static final int TRANSACTION_deploy = 1;
        static final int TRANSACTION_destroy = 16777115;
        static final int TRANSACTION_deviceBinding = 12;
        static final int TRANSACTION_diagnosticSnapshot = 38;
        static final int TRANSACTION_diagnostics = 10;
        static final int TRANSACTION_dispatchCommittedWipeReboot = 59;
        static final int TRANSACTION_dispatchPreWriteRootRestart = 73;
        static final int TRANSACTION_dispatchPreWriteStagedReboot = 61;
        static final int TRANSACTION_dispatchVerifiedNormalReboot = 55;
        static final int TRANSACTION_dryRun = 4;
        static final int TRANSACTION_dumpVivoNvBackup = 62;
        static final int TRANSACTION_dumpVivoStage2NvBackup = 64;
        static final int TRANSACTION_enginePackageProbe = 41;
        static final int TRANSACTION_factoryIdentityEvidence = 29;
        static final int TRANSACTION_finishKeepBoot = 31;
        static final int TRANSACTION_fullRootAvailable = 75;
        static final int TRANSACTION_hasRecoveryKey = 24;
        static final int TRANSACTION_identity = 14;
        static final int TRANSACTION_inspectCompatibility = 26;
        static final int TRANSACTION_observeEngineProgress = 58;
        static final int TRANSACTION_observeKeepBoot = 30;
        static final int TRANSACTION_observeRetainedWorker = 40;
        static final int TRANSACTION_openEvacuatedRom = 48;
        static final int TRANSACTION_operationQuery = 28;
        static final int TRANSACTION_photosAiLabelStatus = 35;
        static final int TRANSACTION_plan = 9;
        static final int TRANSACTION_prepareExecution = 27;
        static final int TRANSACTION_prepareSimEnvironment = 18;
        static final int TRANSACTION_probe = 3;
        static final int TRANSACTION_purgeVivoStage2RootArtifacts = 66;
        static final int TRANSACTION_readBootDiagnostic = 39;
        static final int TRANSACTION_readDebugAnchor = 50;
        static final int TRANSACTION_readInterruptedWrite = 37;
        static final int TRANSACTION_reboot = 7;
        static final int TRANSACTION_recoveryProof = 23;
        static final int TRANSACTION_requireNoPendingStagedSessions = 60;
        static final int TRANSACTION_resetPendingOta = 19;
        static final int TRANSACTION_resolveFactoryIdentity = 57;
        static final int TRANSACTION_restartAfterRootTimeout = 20;
        static final int TRANSACTION_restoreOplusExSystemServicePostboot = 78;
        static final int TRANSACTION_restoreOta = 43;
        static final int TRANSACTION_retireKeepRootBeforeReboot = 54;
        static final int TRANSACTION_retirePostbootTemporaryRoot = 56;
        static final int TRANSACTION_rootAvailable = 11;
        static final int TRANSACTION_rootLog = 8;
        static final int TRANSACTION_rootOnce = 2;
        static final int TRANSACTION_runVivoDeviceNoticeFix = 77;
        static final int TRANSACTION_runVivoGnssQuickFix = 68;
        static final int TRANSACTION_runVivoGnssQuickFixEx = 70;
        static final int TRANSACTION_runVivoGnssQuickFixV3 = 74;
        static final int TRANSACTION_runVivoPostFix = 63;
        static final int TRANSACTION_runVivoStage2Sm31 = 65;
        static final int TRANSACTION_runVivoZaloAudioFix = 72;
        static final int TRANSACTION_running = 6;
        static final int TRANSACTION_simLockStatus = 17;
        static final int TRANSACTION_simUpgradeStatus = 16;
        static final int TRANSACTION_stageEvacuatedRom = 47;
        static final int TRANSACTION_start = 5;
        static final int TRANSACTION_supportAssessment = 22;
        static final int TRANSACTION_syncKeepDisplay = 34;
        static final int TRANSACTION_syncKeepDisplayPreboot = 52;
        static final int TRANSACTION_temporaryRootStatus = 32;
        static final int TRANSACTION_trustRuntime = 21;
        static final int TRANSACTION_trustRuntimeFile = 45;
        static final int TRANSACTION_trustUeCatalog = 44;
        static final int TRANSACTION_trustUeCatalogFile = 46;
        static final int TRANSACTION_unquiesceKeepOta = 53;
        static final int TRANSACTION_verifyVivoDeviceNoticeFix = 76;
        static final int TRANSACTION_verifyVivoRfPostboot = 69;
        static final int TRANSACTION_verifyVivoStage2Postboot = 67;
        static final int TRANSACTION_verifyVivoZaloAudioFix = 71;
        static final int TRANSACTION_workerStatus = 25;
        static final int TRANSACTION_writeDebugAnchor = 49;

        /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
        public static class Proxy implements IShellBridge {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String cancelEngine(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(Stub.TRANSACTION_cancelEngine, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String changePhotosAiLabel(boolean z) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(Stub.TRANSACTION_changePhotosAiLabel, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String cleanTemporaryRoot(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(Stub.TRANSACTION_cleanTemporaryRoot, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String cleanupSnapshot(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(Stub.TRANSACTION_cleanupSnapshot, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public void clearEvacuatedRom(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(Stub.TRANSACTION_clearEvacuatedRom, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String deploy(ParcelFileDescriptor parcelFileDescriptor, ParcelFileDescriptor parcelFileDescriptor2, String str, String str2, String str3, String str4, String str5) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, parcelFileDescriptor, 0);
                    _Parcel.writeTypedObject(parcelObtain, parcelFileDescriptor2, 0);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeString(str4);
                    parcelObtain.writeString(str5);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public void destroy() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_destroy, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String deviceBinding() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    this.mRemote.transact(12, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String diagnosticSnapshot(String str, String str2, String str3) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    this.mRemote.transact(Stub.TRANSACTION_diagnosticSnapshot, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String diagnostics() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_diagnostics, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String dispatchCommittedWipeReboot(String str, String str2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.mRemote.transact(Stub.TRANSACTION_dispatchCommittedWipeReboot, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String dispatchPreWriteRootRestart(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(Stub.TRANSACTION_dispatchPreWriteRootRestart, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String dispatchPreWriteStagedReboot(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(Stub.TRANSACTION_dispatchPreWriteStagedReboot, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String dispatchVerifiedNormalReboot(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(Stub.TRANSACTION_dispatchVerifiedNormalReboot, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String dryRun(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(Stub.TRANSACTION_dryRun, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String dumpVivoNvBackup(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(Stub.TRANSACTION_dumpVivoNvBackup, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String dumpVivoStage2NvBackup(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(64, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String enginePackageProbe() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_enginePackageProbe, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String factoryIdentityEvidence(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(Stub.TRANSACTION_factoryIdentityEvidence, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String finishKeepBoot(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(Stub.TRANSACTION_finishKeepBoot, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public boolean fullRootAvailable() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_fullRootAvailable, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IShellBridge.DESCRIPTOR;
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public boolean hasRecoveryKey() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_hasRecoveryKey, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String identity() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_identity, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String inspectCompatibility(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(Stub.TRANSACTION_inspectCompatibility, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String observeEngineProgress() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_observeEngineProgress, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String observeKeepBoot(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(Stub.TRANSACTION_observeKeepBoot, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String observeRetainedWorker(String str, String str2, String str3, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(Stub.TRANSACTION_observeRetainedWorker, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public ParcelFileDescriptor openEvacuatedRom(String str, long j) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeLong(j);
                    this.mRemote.transact(Stub.TRANSACTION_openEvacuatedRom, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    Parcelable.Creator creator = ParcelFileDescriptor.CREATOR;
                    return (ParcelFileDescriptor) _Parcel.m658$$Nest$smreadTypedObject(parcelObtain2);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String operationQuery(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(Stub.TRANSACTION_operationQuery, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String photosAiLabelStatus() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_photosAiLabelStatus, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String plan(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(Stub.TRANSACTION_plan, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String prepareExecution(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(Stub.TRANSACTION_prepareExecution, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String prepareSimEnvironment(String str, boolean z) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(Stub.TRANSACTION_prepareSimEnvironment, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String probe(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String purgeVivoStage2RootArtifacts(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(Stub.TRANSACTION_purgeVivoStage2RootArtifacts, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String readBootDiagnostic(String str, String str2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.mRemote.transact(Stub.TRANSACTION_readBootDiagnostic, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String readDebugAnchor() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_readDebugAnchor, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String readInterruptedWrite(String str, String str2, String str3, String str4, String str5) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeString(str4);
                    parcelObtain.writeString(str5);
                    this.mRemote.transact(Stub.TRANSACTION_readInterruptedWrite, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String reboot(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(Stub.TRANSACTION_reboot, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String recoveryProof(String str, String str2, boolean z) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(Stub.TRANSACTION_recoveryProof, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public void requireNoPendingStagedSessions() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_requireNoPendingStagedSessions, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String resetPendingOta(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(Stub.TRANSACTION_resetPendingOta, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String resolveFactoryIdentity() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_resolveFactoryIdentity, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public boolean restartAfterRootTimeout(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(Stub.TRANSACTION_restartAfterRootTimeout, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String restoreOplusExSystemServicePostboot(boolean z) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(Stub.TRANSACTION_restoreOplusExSystemServicePostboot, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String restoreOta() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_restoreOta, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String retireKeepRootBeforeReboot(String str, String str2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.mRemote.transact(Stub.TRANSACTION_retireKeepRootBeforeReboot, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String retirePostbootTemporaryRoot() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_retirePostbootTemporaryRoot, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public boolean rootAvailable() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_rootAvailable, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String rootLog() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    this.mRemote.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String rootOnce(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String runVivoDeviceNoticeFix(String str, String str2, long j) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeLong(j);
                    this.mRemote.transact(Stub.TRANSACTION_runVivoDeviceNoticeFix, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String runVivoGnssQuickFix() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_runVivoGnssQuickFix, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String runVivoGnssQuickFixEx(boolean z) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(Stub.TRANSACTION_runVivoGnssQuickFixEx, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String runVivoGnssQuickFixV3(boolean z, boolean z2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeInt(z ? 1 : 0);
                    parcelObtain.writeInt(z2 ? 1 : 0);
                    this.mRemote.transact(Stub.TRANSACTION_runVivoGnssQuickFixV3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String runVivoPostFix(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(Stub.TRANSACTION_runVivoPostFix, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String runVivoStage2Sm31(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(Stub.TRANSACTION_runVivoStage2Sm31, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String runVivoZaloAudioFix(String str, boolean z) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(Stub.TRANSACTION_runVivoZaloAudioFix, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public boolean running(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(Stub.TRANSACTION_running, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String simLockStatus() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_simLockStatus, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String simUpgradeStatus() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_simUpgradeStatus, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String stageEvacuatedRom(ParcelFileDescriptor parcelFileDescriptor, String str, long j) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, parcelFileDescriptor, 0);
                    parcelObtain.writeString(str);
                    parcelObtain.writeLong(j);
                    this.mRemote.transact(Stub.TRANSACTION_stageEvacuatedRom, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String start(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(Stub.TRANSACTION_start, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String supportAssessment(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(Stub.TRANSACTION_supportAssessment, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String syncKeepDisplay(String str, String str2, String str3) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    this.mRemote.transact(Stub.TRANSACTION_syncKeepDisplay, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String syncKeepDisplayPreboot(String str, String str2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.mRemote.transact(Stub.TRANSACTION_syncKeepDisplayPreboot, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String temporaryRootStatus(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(32, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public void trustRuntime(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(Stub.TRANSACTION_trustRuntime, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public void trustRuntimeFile(ParcelFileDescriptor parcelFileDescriptor) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, parcelFileDescriptor, 0);
                    this.mRemote.transact(Stub.TRANSACTION_trustRuntimeFile, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public void trustUeCatalog(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(Stub.TRANSACTION_trustUeCatalog, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public void trustUeCatalogFile(ParcelFileDescriptor parcelFileDescriptor) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, parcelFileDescriptor, 0);
                    this.mRemote.transact(Stub.TRANSACTION_trustUeCatalogFile, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String unquiesceKeepOta(boolean z) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(Stub.TRANSACTION_unquiesceKeepOta, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String verifyVivoDeviceNoticeFix() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_verifyVivoDeviceNoticeFix, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String verifyVivoRfPostboot(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(Stub.TRANSACTION_verifyVivoRfPostboot, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String verifyVivoStage2Postboot() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_verifyVivoStage2Postboot, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String verifyVivoZaloAudioFix() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_verifyVivoZaloAudioFix, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public String workerStatus(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(Stub.TRANSACTION_workerStatus, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.xuannguyen.cmtoppo.core.IShellBridge
            public void writeDebugAnchor(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellBridge.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(Stub.TRANSACTION_writeDebugAnchor, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IShellBridge.DESCRIPTOR);
        }

        public static IShellBridge asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IShellBridge.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IShellBridge)) ? new Proxy(iBinder) : (IShellBridge) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IShellBridge.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IShellBridge.DESCRIPTOR);
                return true;
            }
            if (i == TRANSACTION_destroy) {
                destroy();
                parcel2.writeNoException();
                return true;
            }
            switch (i) {
                case 1:
                    Parcelable.Creator creator = ParcelFileDescriptor.CREATOR;
                    String strDeploy = deploy((ParcelFileDescriptor) _Parcel.m658$$Nest$smreadTypedObject(parcel), (ParcelFileDescriptor) _Parcel.m658$$Nest$smreadTypedObject(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strDeploy);
                    return true;
                case 2:
                    String strRootOnce = rootOnce(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strRootOnce);
                    return true;
                case 3:
                    String strProbe = probe(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strProbe);
                    return true;
                case TRANSACTION_dryRun /* 4 */:
                    String strDryRun = dryRun(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strDryRun);
                    return true;
                case TRANSACTION_start /* 5 */:
                    String strStart = start(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strStart);
                    return true;
                case TRANSACTION_running /* 6 */:
                    boolean zRunning = running(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(zRunning ? 1 : 0);
                    return true;
                case TRANSACTION_reboot /* 7 */:
                    String strReboot = reboot(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strReboot);
                    return true;
                case 8:
                    String strRootLog = rootLog();
                    parcel2.writeNoException();
                    parcel2.writeString(strRootLog);
                    return true;
                case TRANSACTION_plan /* 9 */:
                    String strPlan = plan(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strPlan);
                    return true;
                case TRANSACTION_diagnostics /* 10 */:
                    String strDiagnostics = diagnostics();
                    parcel2.writeNoException();
                    parcel2.writeString(strDiagnostics);
                    return true;
                case TRANSACTION_rootAvailable /* 11 */:
                    boolean zRootAvailable = rootAvailable();
                    parcel2.writeNoException();
                    parcel2.writeInt(zRootAvailable ? 1 : 0);
                    return true;
                case 12:
                    String strDeviceBinding = deviceBinding();
                    parcel2.writeNoException();
                    parcel2.writeString(strDeviceBinding);
                    return true;
                case TRANSACTION_cleanupSnapshot /* 13 */:
                    String strCleanupSnapshot = cleanupSnapshot(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strCleanupSnapshot);
                    return true;
                case TRANSACTION_identity /* 14 */:
                    String strIdentity = identity();
                    parcel2.writeNoException();
                    parcel2.writeString(strIdentity);
                    return true;
                default:
                    switch (i) {
                        case TRANSACTION_simUpgradeStatus /* 16 */:
                            String strSimUpgradeStatus = simUpgradeStatus();
                            parcel2.writeNoException();
                            parcel2.writeString(strSimUpgradeStatus);
                            return true;
                        case TRANSACTION_simLockStatus /* 17 */:
                            String strSimLockStatus = simLockStatus();
                            parcel2.writeNoException();
                            parcel2.writeString(strSimLockStatus);
                            return true;
                        case TRANSACTION_prepareSimEnvironment /* 18 */:
                            String strPrepareSimEnvironment = prepareSimEnvironment(parcel.readString(), parcel.readInt() != 0);
                            parcel2.writeNoException();
                            parcel2.writeString(strPrepareSimEnvironment);
                            return true;
                        case TRANSACTION_resetPendingOta /* 19 */:
                            String strResetPendingOta = resetPendingOta(parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeString(strResetPendingOta);
                            return true;
                        case TRANSACTION_restartAfterRootTimeout /* 20 */:
                            boolean zRestartAfterRootTimeout = restartAfterRootTimeout(parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeInt(zRestartAfterRootTimeout ? 1 : 0);
                            return true;
                        case TRANSACTION_trustRuntime /* 21 */:
                            trustRuntime(parcel.readString());
                            parcel2.writeNoException();
                            return true;
                        case TRANSACTION_supportAssessment /* 22 */:
                            String strSupportAssessment = supportAssessment(parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeString(strSupportAssessment);
                            return true;
                        case TRANSACTION_recoveryProof /* 23 */:
                            String strRecoveryProof = recoveryProof(parcel.readString(), parcel.readString(), parcel.readInt() != 0);
                            parcel2.writeNoException();
                            parcel2.writeString(strRecoveryProof);
                            return true;
                        case TRANSACTION_hasRecoveryKey /* 24 */:
                            boolean zHasRecoveryKey = hasRecoveryKey();
                            parcel2.writeNoException();
                            parcel2.writeInt(zHasRecoveryKey ? 1 : 0);
                            return true;
                        case TRANSACTION_workerStatus /* 25 */:
                            String strWorkerStatus = workerStatus(parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeString(strWorkerStatus);
                            return true;
                        case TRANSACTION_inspectCompatibility /* 26 */:
                            String strInspectCompatibility = inspectCompatibility(parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeString(strInspectCompatibility);
                            return true;
                        case TRANSACTION_prepareExecution /* 27 */:
                            String strPrepareExecution = prepareExecution(parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeString(strPrepareExecution);
                            return true;
                        case TRANSACTION_operationQuery /* 28 */:
                            String strOperationQuery = operationQuery(parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeString(strOperationQuery);
                            return true;
                        case TRANSACTION_factoryIdentityEvidence /* 29 */:
                            String strFactoryIdentityEvidence = factoryIdentityEvidence(parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeString(strFactoryIdentityEvidence);
                            return true;
                        case TRANSACTION_observeKeepBoot /* 30 */:
                            String strObserveKeepBoot = observeKeepBoot(parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeString(strObserveKeepBoot);
                            return true;
                        case TRANSACTION_finishKeepBoot /* 31 */:
                            String strFinishKeepBoot = finishKeepBoot(parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeString(strFinishKeepBoot);
                            return true;
                        case 32:
                            String strTemporaryRootStatus = temporaryRootStatus(parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeString(strTemporaryRootStatus);
                            return true;
                        case TRANSACTION_cleanTemporaryRoot /* 33 */:
                            String strCleanTemporaryRoot = cleanTemporaryRoot(parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeString(strCleanTemporaryRoot);
                            return true;
                        case TRANSACTION_syncKeepDisplay /* 34 */:
                            String strSyncKeepDisplay = syncKeepDisplay(parcel.readString(), parcel.readString(), parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeString(strSyncKeepDisplay);
                            return true;
                        case TRANSACTION_photosAiLabelStatus /* 35 */:
                            String strPhotosAiLabelStatus = photosAiLabelStatus();
                            parcel2.writeNoException();
                            parcel2.writeString(strPhotosAiLabelStatus);
                            return true;
                        case TRANSACTION_changePhotosAiLabel /* 36 */:
                            String strChangePhotosAiLabel = changePhotosAiLabel(parcel.readInt() != 0);
                            parcel2.writeNoException();
                            parcel2.writeString(strChangePhotosAiLabel);
                            return true;
                        case TRANSACTION_readInterruptedWrite /* 37 */:
                            String interruptedWrite = readInterruptedWrite(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeString(interruptedWrite);
                            return true;
                        case TRANSACTION_diagnosticSnapshot /* 38 */:
                            String strDiagnosticSnapshot = diagnosticSnapshot(parcel.readString(), parcel.readString(), parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeString(strDiagnosticSnapshot);
                            return true;
                        case TRANSACTION_readBootDiagnostic /* 39 */:
                            String bootDiagnostic = readBootDiagnostic(parcel.readString(), parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeString(bootDiagnostic);
                            return true;
                        case TRANSACTION_observeRetainedWorker /* 40 */:
                            String strObserveRetainedWorker = observeRetainedWorker(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt());
                            parcel2.writeNoException();
                            parcel2.writeString(strObserveRetainedWorker);
                            return true;
                        case TRANSACTION_enginePackageProbe /* 41 */:
                            String strEnginePackageProbe = enginePackageProbe();
                            parcel2.writeNoException();
                            parcel2.writeString(strEnginePackageProbe);
                            return true;
                        case TRANSACTION_cancelEngine /* 42 */:
                            String strCancelEngine = cancelEngine(parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeString(strCancelEngine);
                            return true;
                        case TRANSACTION_restoreOta /* 43 */:
                            String strRestoreOta = restoreOta();
                            parcel2.writeNoException();
                            parcel2.writeString(strRestoreOta);
                            return true;
                        case TRANSACTION_trustUeCatalog /* 44 */:
                            trustUeCatalog(parcel.readString());
                            parcel2.writeNoException();
                            return true;
                        case TRANSACTION_trustRuntimeFile /* 45 */:
                            Parcelable.Creator creator2 = ParcelFileDescriptor.CREATOR;
                            trustRuntimeFile((ParcelFileDescriptor) _Parcel.m658$$Nest$smreadTypedObject(parcel));
                            parcel2.writeNoException();
                            return true;
                        case TRANSACTION_trustUeCatalogFile /* 46 */:
                            Parcelable.Creator creator3 = ParcelFileDescriptor.CREATOR;
                            trustUeCatalogFile((ParcelFileDescriptor) _Parcel.m658$$Nest$smreadTypedObject(parcel));
                            parcel2.writeNoException();
                            return true;
                        case TRANSACTION_stageEvacuatedRom /* 47 */:
                            Parcelable.Creator creator4 = ParcelFileDescriptor.CREATOR;
                            String strStageEvacuatedRom = stageEvacuatedRom((ParcelFileDescriptor) _Parcel.m658$$Nest$smreadTypedObject(parcel), parcel.readString(), parcel.readLong());
                            parcel2.writeNoException();
                            parcel2.writeString(strStageEvacuatedRom);
                            return true;
                        case TRANSACTION_openEvacuatedRom /* 48 */:
                            ParcelFileDescriptor parcelFileDescriptorOpenEvacuatedRom = openEvacuatedRom(parcel.readString(), parcel.readLong());
                            parcel2.writeNoException();
                            _Parcel.writeTypedObject(parcel2, parcelFileDescriptorOpenEvacuatedRom, 1);
                            return true;
                        case TRANSACTION_writeDebugAnchor /* 49 */:
                            writeDebugAnchor(parcel.readString());
                            parcel2.writeNoException();
                            return true;
                        case TRANSACTION_readDebugAnchor /* 50 */:
                            String debugAnchor = readDebugAnchor();
                            parcel2.writeNoException();
                            parcel2.writeString(debugAnchor);
                            return true;
                        case TRANSACTION_clearEvacuatedRom /* 51 */:
                            clearEvacuatedRom(parcel.readString());
                            parcel2.writeNoException();
                            return true;
                        case TRANSACTION_syncKeepDisplayPreboot /* 52 */:
                            String strSyncKeepDisplayPreboot = syncKeepDisplayPreboot(parcel.readString(), parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeString(strSyncKeepDisplayPreboot);
                            return true;
                        case TRANSACTION_unquiesceKeepOta /* 53 */:
                            String strUnquiesceKeepOta = unquiesceKeepOta(parcel.readInt() != 0);
                            parcel2.writeNoException();
                            parcel2.writeString(strUnquiesceKeepOta);
                            return true;
                        case TRANSACTION_retireKeepRootBeforeReboot /* 54 */:
                            String strRetireKeepRootBeforeReboot = retireKeepRootBeforeReboot(parcel.readString(), parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeString(strRetireKeepRootBeforeReboot);
                            return true;
                        case TRANSACTION_dispatchVerifiedNormalReboot /* 55 */:
                            String strDispatchVerifiedNormalReboot = dispatchVerifiedNormalReboot(parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeString(strDispatchVerifiedNormalReboot);
                            return true;
                        case TRANSACTION_retirePostbootTemporaryRoot /* 56 */:
                            String strRetirePostbootTemporaryRoot = retirePostbootTemporaryRoot();
                            parcel2.writeNoException();
                            parcel2.writeString(strRetirePostbootTemporaryRoot);
                            return true;
                        case TRANSACTION_resolveFactoryIdentity /* 57 */:
                            String strResolveFactoryIdentity = resolveFactoryIdentity();
                            parcel2.writeNoException();
                            parcel2.writeString(strResolveFactoryIdentity);
                            return true;
                        case TRANSACTION_observeEngineProgress /* 58 */:
                            String strObserveEngineProgress = observeEngineProgress();
                            parcel2.writeNoException();
                            parcel2.writeString(strObserveEngineProgress);
                            return true;
                        case TRANSACTION_dispatchCommittedWipeReboot /* 59 */:
                            String strDispatchCommittedWipeReboot = dispatchCommittedWipeReboot(parcel.readString(), parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeString(strDispatchCommittedWipeReboot);
                            return true;
                        case TRANSACTION_requireNoPendingStagedSessions /* 60 */:
                            requireNoPendingStagedSessions();
                            parcel2.writeNoException();
                            return true;
                        case TRANSACTION_dispatchPreWriteStagedReboot /* 61 */:
                            String strDispatchPreWriteStagedReboot = dispatchPreWriteStagedReboot(parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeString(strDispatchPreWriteStagedReboot);
                            return true;
                        case TRANSACTION_dumpVivoNvBackup /* 62 */:
                            String strDumpVivoNvBackup = dumpVivoNvBackup(parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeString(strDumpVivoNvBackup);
                            return true;
                        case TRANSACTION_runVivoPostFix /* 63 */:
                            String strRunVivoPostFix = runVivoPostFix(parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeString(strRunVivoPostFix);
                            return true;
                        case 64:
                            String strDumpVivoStage2NvBackup = dumpVivoStage2NvBackup(parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeString(strDumpVivoStage2NvBackup);
                            return true;
                        case TRANSACTION_runVivoStage2Sm31 /* 65 */:
                            String strRunVivoStage2Sm31 = runVivoStage2Sm31(parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeString(strRunVivoStage2Sm31);
                            return true;
                        case TRANSACTION_purgeVivoStage2RootArtifacts /* 66 */:
                            String strPurgeVivoStage2RootArtifacts = purgeVivoStage2RootArtifacts(parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeString(strPurgeVivoStage2RootArtifacts);
                            return true;
                        case TRANSACTION_verifyVivoStage2Postboot /* 67 */:
                            String strVerifyVivoStage2Postboot = verifyVivoStage2Postboot();
                            parcel2.writeNoException();
                            parcel2.writeString(strVerifyVivoStage2Postboot);
                            return true;
                        case TRANSACTION_runVivoGnssQuickFix /* 68 */:
                            String strRunVivoGnssQuickFix = runVivoGnssQuickFix();
                            parcel2.writeNoException();
                            parcel2.writeString(strRunVivoGnssQuickFix);
                            return true;
                        case TRANSACTION_verifyVivoRfPostboot /* 69 */:
                            String strVerifyVivoRfPostboot = verifyVivoRfPostboot(parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeString(strVerifyVivoRfPostboot);
                            return true;
                        case TRANSACTION_runVivoGnssQuickFixEx /* 70 */:
                            String strRunVivoGnssQuickFixEx = runVivoGnssQuickFixEx(parcel.readInt() != 0);
                            parcel2.writeNoException();
                            parcel2.writeString(strRunVivoGnssQuickFixEx);
                            return true;
                        case TRANSACTION_verifyVivoZaloAudioFix /* 71 */:
                            String strVerifyVivoZaloAudioFix = verifyVivoZaloAudioFix();
                            parcel2.writeNoException();
                            parcel2.writeString(strVerifyVivoZaloAudioFix);
                            return true;
                        case TRANSACTION_runVivoZaloAudioFix /* 72 */:
                            String strRunVivoZaloAudioFix = runVivoZaloAudioFix(parcel.readString(), parcel.readInt() != 0);
                            parcel2.writeNoException();
                            parcel2.writeString(strRunVivoZaloAudioFix);
                            return true;
                        case TRANSACTION_dispatchPreWriteRootRestart /* 73 */:
                            String strDispatchPreWriteRootRestart = dispatchPreWriteRootRestart(parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeString(strDispatchPreWriteRootRestart);
                            return true;
                        case TRANSACTION_runVivoGnssQuickFixV3 /* 74 */:
                            String strRunVivoGnssQuickFixV3 = runVivoGnssQuickFixV3(parcel.readInt() != 0, parcel.readInt() != 0);
                            parcel2.writeNoException();
                            parcel2.writeString(strRunVivoGnssQuickFixV3);
                            return true;
                        case TRANSACTION_fullRootAvailable /* 75 */:
                            boolean zFullRootAvailable = fullRootAvailable();
                            parcel2.writeNoException();
                            parcel2.writeInt(zFullRootAvailable ? 1 : 0);
                            return true;
                        case TRANSACTION_verifyVivoDeviceNoticeFix /* 76 */:
                            String strVerifyVivoDeviceNoticeFix = verifyVivoDeviceNoticeFix();
                            parcel2.writeNoException();
                            parcel2.writeString(strVerifyVivoDeviceNoticeFix);
                            return true;
                        case TRANSACTION_runVivoDeviceNoticeFix /* 77 */:
                            String strRunVivoDeviceNoticeFix = runVivoDeviceNoticeFix(parcel.readString(), parcel.readString(), parcel.readLong());
                            parcel2.writeNoException();
                            parcel2.writeString(strRunVivoDeviceNoticeFix);
                            return true;
                        case TRANSACTION_restoreOplusExSystemServicePostboot /* 78 */:
                            String strRestoreOplusExSystemServicePostboot = restoreOplusExSystemServicePostboot(parcel.readInt() != 0);
                            parcel2.writeNoException();
                            parcel2.writeString(strRestoreOplusExSystemServicePostboot);
                            return true;
                        default:
                            return super.onTransact(i, parcel, parcel2, i2);
                    }
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
