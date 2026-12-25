package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.unit.DpKt;
import androidx.tracing.Trace;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.CompletionBoot;
import com.xuannguyen.cmtoppo.DeviceInfo;
import com.xuannguyen.cmtoppo.DeviceKt;
import com.xuannguyen.cmtoppo.LogLine;
import com.xuannguyen.cmtoppo.UiText;
import com.xuannguyen.cmtoppo.UiTextKt;
import com.xuannguyen.cmtoppo.service.Access;
import com.xuannguyen.cmtoppo.service.ServiceClient;
import com.xuannguyen.cmtoppo.service.ServiceReceipt;
import java.io.File;
import java.io.FileInputStream;
import java.io.RandomAccessFile;
import java.lang.invoke.VarHandle;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileTime;
import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.FilteringSequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.sync.MutexImpl;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.conscrypt.PSKKeyManager;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class SessionStateStore {
    public Object cacheLock;
    public Pair cachedPackageReady;
    public JobStore cachedStore;
    public StoreCacheKey cachedStoreKey;
    public DateTimeFormatter clockFormatter;
    public File jobsRoot;
    public LogTailCursor logCursor;
    public MutexImpl storeMutex;
    public Function1 uiTextDecoder;

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class FileCursor {
        public long committedOffset;
        public final ArrayDeque committedSimple;
        public final ArrayDeque committedTechnical;
        public Object fileKey;
        public String lastEventKey;
        public long lastLength;
        public long lastModified;
        public final Set mappedImages;
        public final List tentativeEntries;
        public int workerPid;

        public FileCursor() {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            ArrayDeque arrayDeque = new ArrayDeque();
            ArrayDeque arrayDeque2 = new ArrayDeque();
            ArrayList arrayList = new ArrayList();
            this.committedOffset = 0L;
            this.lastLength = -1L;
            this.lastModified = -1L;
            this.fileKey = null;
            this.lastEventKey = "";
            this.workerPid = 0;
            this.mappedImages = linkedHashSet;
            this.committedSimple = arrayDeque;
            this.committedTechnical = arrayDeque2;
            this.tentativeEntries = arrayList;
        }

        public final void clear() {
            this.committedOffset = 0L;
            this.lastLength = -1L;
            this.lastModified = -1L;
            this.fileKey = null;
            this.lastEventKey = "";
            this.workerPid = 0;
            this.mappedImages.clear();
            this.committedSimple.clear();
            this.committedTechnical.clear();
            this.tentativeEntries.clear();
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FileCursor)) {
                return false;
            }
            FileCursor fileCursor = (FileCursor) obj;
            return this.committedOffset == fileCursor.committedOffset && this.lastLength == fileCursor.lastLength && this.lastModified == fileCursor.lastModified && Intrinsics.areEqual(this.fileKey, fileCursor.fileKey) && this.lastEventKey.equals(fileCursor.lastEventKey) && this.workerPid == fileCursor.workerPid && this.mappedImages.equals(fileCursor.mappedImages) && this.committedSimple.equals(fileCursor.committedSimple) && this.committedTechnical.equals(fileCursor.committedTechnical) && this.tentativeEntries.equals(fileCursor.tentativeEntries);
        }

        public final int hashCode() {
            int iM = ObjectListKt$$ExternalSyntheticOutline0.m(this.lastModified, ObjectListKt$$ExternalSyntheticOutline0.m(this.lastLength, Long.hashCode(this.committedOffset) * 31, 31), 31);
            Object obj = this.fileKey;
            return this.tentativeEntries.hashCode() + ((this.committedTechnical.hashCode() + ((this.committedSimple.hashCode() + ((this.mappedImages.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(this.workerPid, ObjectListKt$$ExternalSyntheticOutline0.m((iM + (obj == null ? 0 : obj.hashCode())) * 31, 31, this.lastEventKey), 31)) * 31)) * 31)) * 31);
        }

        public final String toString() {
            long j = this.committedOffset;
            long j2 = this.lastLength;
            long j3 = this.lastModified;
            Object obj = this.fileKey;
            String str = this.lastEventKey;
            int i = this.workerPid;
            StringBuilder sb = new StringBuilder("FileCursor(committedOffset=");
            sb.append(j);
            sb.append(", lastLength=");
            sb.append(j2);
            ErrorCode$EnumUnboxingLocalUtility.m(sb, ", lastModified=", j3, ", fileKey=");
            sb.append(obj);
            sb.append(", lastEventKey=");
            sb.append(str);
            sb.append(", workerPid=");
            sb.append(i);
            sb.append(", mappedImages=");
            sb.append(this.mappedImages);
            sb.append(", committedSimple=");
            sb.append(this.committedSimple);
            sb.append(", committedTechnical=");
            sb.append(this.committedTechnical);
            sb.append(", tentativeEntries=");
            sb.append(this.tentativeEntries);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class FileDelta {
        public final long bytesRead;
        public final boolean changed;
        public final List completeLines;
        public final boolean reset;
        public final String trailingIncompleteLine;

        public FileDelta(boolean z, boolean z2, long j, List list, String str) {
            this.changed = z;
            this.reset = z2;
            this.bytesRead = j;
            this.completeLines = list;
            this.trailingIncompleteLine = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FileDelta)) {
                return false;
            }
            FileDelta fileDelta = (FileDelta) obj;
            return this.changed == fileDelta.changed && this.reset == fileDelta.reset && this.bytesRead == fileDelta.bytesRead && this.completeLines.equals(fileDelta.completeLines) && Intrinsics.areEqual(this.trailingIncompleteLine, fileDelta.trailingIncompleteLine);
        }

        public final int hashCode() {
            int iM = ObjectListKt$$ExternalSyntheticOutline0.m(this.completeLines, ObjectListKt$$ExternalSyntheticOutline0.m(this.bytesRead, ObjectListKt$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.changed) * 31, 31, this.reset), 31), 31);
            String str = this.trailingIncompleteLine;
            return iM + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            return "FileDelta(changed=" + this.changed + ", reset=" + this.reset + ", bytesRead=" + this.bytesRead + ", completeLines=" + this.completeLines + ", trailingIncompleteLine=" + this.trailingIncompleteLine + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class LogTailCursor {
        public final FileCursor appCursor;
        public Set lastMappedImages;
        public String lastMappedWorker;
        public List lastRenderedLines;
        public final boolean simUpgrade;
        public final String targetPath;
        public final FileCursor workerCursor;

        public LogTailCursor(String str, boolean z) {
            FileCursor fileCursor = new FileCursor();
            FileCursor fileCursor2 = new FileCursor();
            this.targetPath = str;
            this.simUpgrade = z;
            this.appCursor = fileCursor;
            this.workerCursor = fileCursor2;
            this.lastRenderedLines = EmptyList.INSTANCE;
            this.lastMappedWorker = "";
            this.lastMappedImages = EmptySet.INSTANCE;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LogTailCursor)) {
                return false;
            }
            LogTailCursor logTailCursor = (LogTailCursor) obj;
            return this.targetPath.equals(logTailCursor.targetPath) && this.simUpgrade == logTailCursor.simUpgrade && this.appCursor.equals(logTailCursor.appCursor) && this.workerCursor.equals(logTailCursor.workerCursor) && this.lastRenderedLines.equals(logTailCursor.lastRenderedLines) && this.lastMappedWorker.equals(logTailCursor.lastMappedWorker) && this.lastMappedImages.equals(logTailCursor.lastMappedImages);
        }

        public final int hashCode() {
            return this.lastMappedImages.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.lastRenderedLines, (this.workerCursor.hashCode() + ((this.appCursor.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(this.targetPath.hashCode() * 31, 31, this.simUpgrade)) * 31)) * 31, 31), 31, this.lastMappedWorker);
        }

        public final String toString() {
            return "LogTailCursor(targetPath=" + this.targetPath + ", simUpgrade=" + this.simUpgrade + ", appCursor=" + this.appCursor + ", workerCursor=" + this.workerCursor + ", lastRenderedLines=" + this.lastRenderedLines + ", lastMappedWorker=" + this.lastMappedWorker + ", lastMappedImages=" + this.lastMappedImages + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class PackageReadyCacheKey {
        public long engineLastMod;
        public long engineLength;
        public String jobPath;
        public long packageOkLastMod;
        public long packageOkLength;
        public long payloadLength;
        public String profileHash;
        public String runtimePackageHash;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PackageReadyCacheKey)) {
                return false;
            }
            PackageReadyCacheKey packageReadyCacheKey = (PackageReadyCacheKey) obj;
            return this.jobPath.equals(packageReadyCacheKey.jobPath) && this.engineLastMod == packageReadyCacheKey.engineLastMod && this.engineLength == packageReadyCacheKey.engineLength && this.packageOkLastMod == packageReadyCacheKey.packageOkLastMod && this.packageOkLength == packageReadyCacheKey.packageOkLength && Intrinsics.areEqual(this.profileHash, packageReadyCacheKey.profileHash) && this.runtimePackageHash.equals(packageReadyCacheKey.runtimePackageHash) && this.payloadLength == packageReadyCacheKey.payloadLength;
        }

        public final int hashCode() {
            return Long.hashCode(this.payloadLength) + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.packageOkLength, ObjectListKt$$ExternalSyntheticOutline0.m(this.packageOkLastMod, ObjectListKt$$ExternalSyntheticOutline0.m(this.engineLength, ObjectListKt$$ExternalSyntheticOutline0.m(this.engineLastMod, this.jobPath.hashCode() * 31, 31), 31), 31), 31), 31, this.profileHash), 31, this.runtimePackageHash);
        }

        public final String toString() {
            String str = this.jobPath;
            long j = this.engineLastMod;
            long j2 = this.engineLength;
            long j3 = this.packageOkLastMod;
            long j4 = this.packageOkLength;
            String str2 = this.profileHash;
            String str3 = this.runtimePackageHash;
            long j5 = this.payloadLength;
            StringBuilder sb = new StringBuilder("PackageReadyCacheKey(jobPath=");
            sb.append(str);
            sb.append(", engineLastMod=");
            sb.append(j);
            ErrorCode$EnumUnboxingLocalUtility.m(sb, ", engineLength=", j2, ", packageOkLastMod=");
            sb.append(j3);
            ErrorCode$EnumUnboxingLocalUtility.m(sb, ", packageOkLength=", j4, ", profileHash=");
            ObjectListKt$$ExternalSyntheticOutline0.m(sb, str2, ", runtimePackageHash=", str3, ", payloadLength=");
            sb.append(j5);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class ParsedLogEntry {
        public LogLine line;
        public long timestamp;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ParsedLogEntry)) {
                return false;
            }
            ParsedLogEntry parsedLogEntry = (ParsedLogEntry) obj;
            return this.timestamp == parsedLogEntry.timestamp && this.line.equals(parsedLogEntry.line);
        }

        public final int hashCode() {
            return this.line.hashCode() + (Long.hashCode(this.timestamp) * 31);
        }

        public final String toString() {
            return "ParsedLogEntry(timestamp=" + this.timestamp + ", line=" + this.line + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class StoreCacheKey {
        public long liteRevision;
        public String profileHash;
        public String runtimePackageHash;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StoreCacheKey)) {
                return false;
            }
            StoreCacheKey storeCacheKey = (StoreCacheKey) obj;
            return Intrinsics.areEqual(this.profileHash, storeCacheKey.profileHash) && this.runtimePackageHash.equals(storeCacheKey.runtimePackageHash) && this.liteRevision == storeCacheKey.liteRevision;
        }

        public final int hashCode() {
            return Long.hashCode(this.liteRevision) + ObjectListKt$$ExternalSyntheticOutline0.m(this.profileHash.hashCode() * 31, 31, this.runtimePackageHash);
        }

        public final String toString() {
            String str = this.profileHash;
            String str2 = this.runtimePackageHash;
            long j = this.liteRevision;
            StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("StoreCacheKey(profileHash=", str, ", runtimePackageHash=", str2, ", liteRevision=");
            sbM3m.append(j);
            sbM3m.append(")");
            return sbM3m.toString();
        }
    }

    /* JADX INFO: renamed from: com.xuannguyen.cmtoppo.core.SessionStateStore$readDiskSnapshot$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class AnonymousClass1 extends ContinuationImpl {
        public SessionDiskRequest L$0;
        public MutexImpl L$1;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SessionStateStore.this.readDiskSnapshot(null, this);
        }
    }

    /* JADX INFO: renamed from: com.xuannguyen.cmtoppo.core.SessionStateStore$tailLogs$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class C00961 extends ContinuationImpl {
        public File L$0;
        public MutexImpl L$1;
        public boolean Z$0;
        public int label;
        public /* synthetic */ Object result;

        public C00961(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SessionStateStore.this.tailLogs(null, false, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:288:0x0464  */
    /* JADX WARN: Code duplicated, block: B:369:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:380:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:382:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:383:0x05f2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:384:0x05f4  */
    /* JADX WARN: Code duplicated, block: B:389:0x060c  */
    /* JADX WARN: Code duplicated, block: B:392:0x0614  */
    /* JADX WARN: Code duplicated, block: B:394:0x061e  */
    /* JADX WARN: Code duplicated, block: B:397:0x0625  */
    /* JADX WARN: Code duplicated, block: B:399:0x062a  */
    /* JADX WARN: Code duplicated, block: B:403:0x0632  */
    /* JADX WARN: Code duplicated, block: B:406:0x0639  */
    /* JADX WARN: Code duplicated, block: B:408:0x063d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:420:0x0656  */
    /* JADX WARN: Code duplicated, block: B:422:0x065a  */
    /* JADX WARN: Code duplicated, block: B:445:0x06c8  */
    /* JADX WARN: Code duplicated, block: B:449:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:451:0x06ec  */
    /* JADX WARN: Code duplicated, block: B:455:0x06f8  */
    /* JADX WARN: Code duplicated, block: B:458:0x0703 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:464:0x071f  */
    /* JADX WARN: Code duplicated, block: B:491:0x075c  */
    /* JADX WARN: Code duplicated, block: B:492:0x075f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:493:0x0761  */
    /* JADX WARN: Code duplicated, block: B:494:0x0763  */
    /* JADX WARN: Code duplicated, block: B:497:0x076a  */
    /* JADX WARN: Code duplicated, block: B:500:0x0772  */
    /* JADX WARN: Code duplicated, block: B:503:0x0779  */
    /* JADX WARN: Code duplicated, block: B:506:0x077f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:515:0x0792  */
    /* JADX WARN: Code duplicated, block: B:518:0x0798  */
    /* JADX WARN: Code duplicated, block: B:529:0x07af  */
    /* JADX WARN: Code duplicated, block: B:532:0x07b7  */
    /* JADX WARN: Code duplicated, block: B:538:0x07c4  */
    /* JADX WARN: Code duplicated, block: B:540:0x07c8  */
    /* JADX WARN: Code duplicated, block: B:542:0x07e4  */
    /* JADX WARN: Code duplicated, block: B:549:0x07f3  */
    /* JADX WARN: Code duplicated, block: B:553:0x07ff  */
    /* JADX WARN: Code duplicated, block: B:559:0x080c  */
    /* JADX WARN: Code duplicated, block: B:68:0x010f  */
    public static SessionProjection project(SessionDiskSnapshot sessionDiskSnapshot, SessionLiveState sessionLiveState) {
        String otherSlot;
        String str;
        WorkerObservation workerObservation;
        String str2;
        long j;
        String str3;
        CompletionBoot completionBootVivoCnCameraCompletionBoot;
        boolean z;
        boolean z2;
        boolean z3;
        WorkerObservation workerObservation2;
        boolean z4;
        boolean z5;
        boolean z6;
        String str4;
        boolean z7;
        Pair pair;
        String str5;
        boolean z8;
        Access access;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        String str6;
        Access access2 = sessionLiveState.access;
        boolean z20 = sessionLiveState.checksBusy;
        sessionDiskSnapshot.getClass();
        boolean z21 = sessionDiskSnapshot.vivoPostFixRetryable;
        boolean z22 = sessionDiskSnapshot.engineOwned;
        String str7 = sessionDiskSnapshot.jobName;
        boolean z23 = sessionDiskSnapshot.currentDirDone;
        boolean z24 = sessionDiskSnapshot.hasCurrentDir;
        String str8 = sessionDiskSnapshot.sourceSlot;
        boolean z25 = sessionDiskSnapshot.completedSession;
        boolean z26 = sessionDiskSnapshot.hasJob;
        boolean z27 = sessionLiveState.sessionSourceChanged;
        boolean z28 = sessionLiveState.downloadPending;
        boolean z29 = sessionLiveState.rootBusy;
        boolean z30 = sessionLiveState.activationBusy;
        long j2 = sessionLiveState.bootElapsedMillis;
        boolean z31 = sessionLiveState.busy;
        WorkerObservation workerObservation3 = sessionLiveState.workerObservation;
        RomProfile romProfile = sessionLiveState.profile;
        DeviceInfo deviceInfo = sessionLiveState.device;
        boolean z32 = sessionLiveState.useLiveReceiptOverride;
        SessionReceipt sessionReceipt = sessionLiveState.liveReceipt;
        if (!z32 && sessionReceipt == null) {
            sessionReceipt = sessionDiskSnapshot.receipt;
        }
        Boolean bool = sessionLiveState.livePackageReady;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : sessionDiskSnapshot.packageReady;
        Boolean bool2 = sessionLiveState.liveWipeAccepted;
        boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : sessionDiskSnapshot.wipeAccepted;
        String str9 = str8 == null ? deviceInfo.slot : str8;
        boolean sameSlot = romProfile.getSameSlot();
        String str10 = romProfile.hash;
        boolean z33 = zBooleanValue2;
        boolean z34 = zBooleanValue;
        if (sameSlot) {
            otherSlot = str9;
        } else if (str8 != null) {
            otherSlot = str8.equals("A") ? "B" : "A";
        } else {
            otherSlot = deviceInfo.getOtherSlot();
        }
        if (romProfile.getSuperSync()) {
            if (sessionReceipt == null || (str = sessionReceipt.sourceFingerprint) == null) {
                str = deviceInfo.fingerprint;
            }
        } else if (!romProfile.copiesDevice && !romProfile.getSimUpgrade()) {
            str = romProfile.targetFingerprint;
        } else if (sessionReceipt == null || (str = sessionReceipt.sourceFingerprint) == null) {
            str = romProfile.sourceFingerprint;
        }
        String str11 = str;
        String str12 = sessionReceipt != null ? sessionReceipt.sourceVersion : null;
        SessionReceipt sessionReceipt2 = sessionReceipt;
        String str13 = str12 == null ? "" : str12;
        String str14 = str9;
        JSONObject jSONObject = sessionLiveState.simPostboot;
        DeviceInfo deviceInfo2 = sessionLiveState.device;
        int i = sessionDiskSnapshot.writtenBootCount;
        boolean z35 = i >= 0 && sessionLiveState.bootCount > i;
        String str15 = str10;
        if (romProfile.getSimUpgrade()) {
            File file = sessionDiskSnapshot.jobDir;
            deviceInfo2.getClass();
            try {
                if (file != null) {
                    try {
                        SessionReceipt sessionReceiptReceipt = SimUpgrade.receipt(romProfile, file);
                        if (sessionReceiptReceipt == null) {
                            workerObservation = workerObservation3;
                            completionBootVivoCnCameraCompletionBoot = CompletionBoot.NeedsSupport;
                        } else if (!new File(file, "done").exists() || !z35) {
                            workerObservation = workerObservation3;
                            completionBootVivoCnCameraCompletionBoot = CompletionBoot.AwaitingReboot;
                        } else if (new File(file, "done").length() == 64) {
                            File file2 = new File(file, "done");
                            Charset charset = Charsets.UTF_8;
                            if (FilesKt.readText(file2, charset).equals(sessionReceiptReceipt.hash) && Intrinsics.areEqual(deviceInfo2.fingerprint, sessionReceiptReceipt.sourceFingerprint) && Intrinsics.areEqual(Trace.parts(deviceInfo2.version), Trace.parts(sessionReceiptReceipt.sourceVersion))) {
                                String lowerCase = deviceInfo2.slot.toLowerCase(Locale.ROOT);
                                lowerCase.getClass();
                                workerObservation = workerObservation3;
                                if (lowerCase.equals(StringsKt.trim(FilesKt.readText(new File(file, "source.slot"), charset)).toString())) {
                                    if (!deviceInfo2.bootCompleted || jSONObject == null) {
                                        completionBootVivoCnCameraCompletionBoot = CompletionBoot.StartingTarget;
                                    } else {
                                        Map map = sessionReceiptReceipt.postbootHashes;
                                        if (!map.isEmpty()) {
                                            Iterator it = map.entrySet().iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    Map.Entry entry = (Map.Entry) it.next();
                                                    if (!Intrinsics.areEqual(jSONObject.optString((String) entry.getKey()), (String) entry.getValue())) {
                                                    }
                                                }
                                            }
                                        }
                                        completionBootVivoCnCameraCompletionBoot = (jSONObject.optBoolean("otaAbsent") || jSONObject.optBoolean("otaBlocked")) ? CompletionBoot.BootedTarget : CompletionBoot.NeedsSupport;
                                    }
                                }
                            } else {
                                workerObservation = workerObservation3;
                            }
                            completionBootVivoCnCameraCompletionBoot = CompletionBoot.NeedsSupport;
                        } else {
                            workerObservation = workerObservation3;
                            completionBootVivoCnCameraCompletionBoot = CompletionBoot.NeedsSupport;
                        }
                    } catch (Throwable th) {
                        th = th;
                        workerObservation = workerObservation3;
                        ResultKt.createFailure(th);
                        completionBootVivoCnCameraCompletionBoot = CompletionBoot.NeedsSupport;
                    }
                } else {
                    workerObservation = workerObservation3;
                    completionBootVivoCnCameraCompletionBoot = CompletionBoot.NeedsSupport;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            workerObservation = workerObservation3;
            if (sessionDiskSnapshot.rebootBlocked) {
                completionBootVivoCnCameraCompletionBoot = CompletionBoot.NeedsSupport;
            } else {
                if (!z25 || !sessionDiskSnapshot.fingerprintSeen || ((romProfile.getVivoCnCamera() || romProfile.getVivoZaloAudio() || romProfile.getVivoDeviceNotice()) && !z35)) {
                    if (romProfile.getVivoRegionSwitch()) {
                        String str16 = sessionDiskSnapshot.vivoTargetOem;
                        if (str16 == null) {
                            str16 = sessionLiveState.selectedVivoTargetOem;
                        }
                        Regex regex = DeviceKt.PARTITION_DATE_REGEX;
                        deviceInfo2.getClass();
                        String str17 = deviceInfo2.slot;
                        otherSlot.getClass();
                        str16.getClass();
                        if (z25) {
                            String str18 = otherSlot;
                            if (!UnsignedKt.listOf((Object[]) new String[]{"A", "B"}).contains(str18) || !UnsignedKt.listOf((Object[]) new String[]{"A", "B"}).contains(str17)) {
                                completionBootVivoCnCameraCompletionBoot = CompletionBoot.NeedsSupport;
                            } else if (!Intrinsics.areEqual(str17, str18) && (!z35 || !DeviceKt.vivoPostOtaSlotSwitchAllowed(deviceInfo2, str13))) {
                                completionBootVivoCnCameraCompletionBoot = z35 ? CompletionBoot.NeedsSupport : CompletionBoot.AwaitingReboot;
                            } else if (!deviceInfo2.locked || !deviceInfo2.green) {
                                completionBootVivoCnCameraCompletionBoot = CompletionBoot.NeedsSupport;
                            } else if (!z35) {
                                completionBootVivoCnCameraCompletionBoot = CompletionBoot.AwaitingReboot;
                            } else if (deviceInfo2.bootCompleted) {
                                completionBootVivoCnCameraCompletionBoot = (StringsKt.isBlank(str16) || !StringsKt__StringsJVMKt.equals(StringsKt.trim(deviceInfo2.oemName).toString(), StringsKt.trim(str16).toString())) ? CompletionBoot.NeedsSupport : CompletionBoot.BootedTarget;
                            } else {
                                completionBootVivoCnCameraCompletionBoot = CompletionBoot.StartingTarget;
                            }
                            str2 = str18;
                        } else {
                            completionBootVivoCnCameraCompletionBoot = CompletionBoot.AwaitingReboot;
                        }
                        str3 = str11;
                    } else {
                        str2 = otherSlot;
                        if (romProfile.getVivoSm31Stage2() || romProfile.getVivoRfUpgrade()) {
                            boolean z36 = z35;
                            j = j2;
                            str3 = str11;
                            Regex regex2 = DeviceKt.PARTITION_DATE_REGEX;
                            deviceInfo2.getClass();
                            String str19 = deviceInfo2.slot;
                            str2.getClass();
                            if (!z25) {
                                completionBootVivoCnCameraCompletionBoot = CompletionBoot.AwaitingReboot;
                            } else if (!UnsignedKt.listOf((Object[]) new String[]{"A", "B"}).contains(str2)) {
                                completionBootVivoCnCameraCompletionBoot = CompletionBoot.NeedsSupport;
                            } else if (StringsKt.isBlank(str19)) {
                                completionBootVivoCnCameraCompletionBoot = CompletionBoot.StartingTarget;
                            } else if (!UnsignedKt.listOf((Object[]) new String[]{"A", "B"}).contains(str19)) {
                                completionBootVivoCnCameraCompletionBoot = CompletionBoot.NeedsSupport;
                            } else if (!str19.equals(str2) && (!z36 || !DeviceKt.vivoPostOtaSlotSwitchAllowed(deviceInfo2, str13))) {
                                completionBootVivoCnCameraCompletionBoot = z36 ? CompletionBoot.NeedsSupport : CompletionBoot.AwaitingReboot;
                            } else if (!deviceInfo2.locked || !deviceInfo2.green) {
                                j2 = j;
                                completionBootVivoCnCameraCompletionBoot = CompletionBoot.NeedsSupport;
                            } else if (!z36) {
                                completionBootVivoCnCameraCompletionBoot = CompletionBoot.AwaitingReboot;
                            } else if (!deviceInfo2.bootCompleted) {
                                completionBootVivoCnCameraCompletionBoot = CompletionBoot.StartingTarget;
                            } else if (deviceInfo2.getHasLiveMtkModem()) {
                                j2 = j;
                                completionBootVivoCnCameraCompletionBoot = CompletionBoot.BootedTarget;
                            } else {
                                j2 = j;
                                completionBootVivoCnCameraCompletionBoot = DeviceKt.vivoMtkMd1WarmingUp(deviceInfo2, j2) ? CompletionBoot.StartingTarget : CompletionBoot.NeedsSupport;
                            }
                        } else {
                            j = j2;
                            if (romProfile.getVivoPreloadStage2()) {
                                Regex regex3 = DeviceKt.PARTITION_DATE_REGEX;
                                deviceInfo2.getClass();
                                String str20 = deviceInfo2.slot;
                                str2.getClass();
                                if (!z25) {
                                    completionBootVivoCnCameraCompletionBoot = CompletionBoot.AwaitingReboot;
                                } else if (!UnsignedKt.listOf((Object[]) new String[]{"A", "B"}).contains(str2) || !UnsignedKt.listOf((Object[]) new String[]{"A", "B"}).contains(str20)) {
                                    completionBootVivoCnCameraCompletionBoot = CompletionBoot.NeedsSupport;
                                } else if (!Intrinsics.areEqual(str20, str2) && (!z35 || !DeviceKt.vivoPostOtaSlotSwitchAllowed(deviceInfo2, str13))) {
                                    completionBootVivoCnCameraCompletionBoot = z35 ? CompletionBoot.NeedsSupport : CompletionBoot.AwaitingReboot;
                                } else if (!deviceInfo2.locked || !deviceInfo2.green) {
                                    completionBootVivoCnCameraCompletionBoot = CompletionBoot.NeedsSupport;
                                } else if (!z35) {
                                    completionBootVivoCnCameraCompletionBoot = CompletionBoot.AwaitingReboot;
                                } else if (deviceInfo2.bootCompleted) {
                                    completionBootVivoCnCameraCompletionBoot = (StringsKt__StringsJVMKt.equals(deviceInfo2.vivoOverseas, "yes") || StringsKt__StringsJVMKt.equals(deviceInfo2.region, "GLO")) ? CompletionBoot.BootedTarget : CompletionBoot.NeedsSupport;
                                } else {
                                    completionBootVivoCnCameraCompletionBoot = CompletionBoot.StartingTarget;
                                }
                            } else if (romProfile.getVivoCnCamera()) {
                                completionBootVivoCnCameraCompletionBoot = DeviceKt.vivoCnCameraCompletionBoot(deviceInfo2, z25, z35);
                            } else if (romProfile.getVivoZaloAudio()) {
                                Regex regex4 = DeviceKt.PARTITION_DATE_REGEX;
                                deviceInfo2.getClass();
                                completionBootVivoCnCameraCompletionBoot = DeviceKt.vivoCnCameraCompletionBoot(deviceInfo2, z25, z35);
                            } else {
                                boolean vivoDeviceNotice = romProfile.getVivoDeviceNotice();
                                boolean z37 = sessionDiskSnapshot.completedSession;
                                if (vivoDeviceNotice) {
                                    Regex regex5 = DeviceKt.PARTITION_DATE_REGEX;
                                    deviceInfo2.getClass();
                                    if (!z37) {
                                        completionBootVivoCnCameraCompletionBoot = CompletionBoot.AwaitingReboot;
                                    } else if (!UnsignedKt.listOf((Object[]) new String[]{"A", "B"}).contains(deviceInfo2.slot) || !deviceInfo2.locked || !deviceInfo2.green) {
                                        completionBootVivoCnCameraCompletionBoot = CompletionBoot.NeedsSupport;
                                    } else if (!z35) {
                                        completionBootVivoCnCameraCompletionBoot = CompletionBoot.AwaitingReboot;
                                    } else if (!deviceInfo2.bootCompleted) {
                                        completionBootVivoCnCameraCompletionBoot = CompletionBoot.StartingTarget;
                                    } else if (StringsKt__StringsJVMKt.equals(deviceInfo2.vivoOverseas, "yes") || StringsKt__StringsJVMKt.equals(deviceInfo2.region, "GLO")) {
                                        completionBootVivoCnCameraCompletionBoot = (0 > j || j >= 65000) ? CompletionBoot.BootedTarget : CompletionBoot.StartingTarget;
                                    } else {
                                        completionBootVivoCnCameraCompletionBoot = CompletionBoot.NeedsSupport;
                                    }
                                } else {
                                    CompletionBoot completionBoot = DeviceKt.completionBoot(deviceInfo2, z37, str2, str11, z35, DeviceKt.allowUnlockedBoot(romProfile), romProfile.getDevicePolicy() || romProfile.getSuperSync());
                                    str2 = str2;
                                    str3 = str11;
                                    if (!romProfile.getSimLockUpgrade()) {
                                        String x10Policy = romProfile.getX10Policy();
                                        x10Policy.getClass();
                                        if (x10Policy.length() == 0 || completionBoot != CompletionBoot.BootedTarget) {
                                            completionBootVivoCnCameraCompletionBoot = completionBoot;
                                        } else if (jSONObject == null) {
                                            completionBootVivoCnCameraCompletionBoot = CompletionBoot.StartingTarget;
                                        } else {
                                            boolean zEquals = x10Policy.equals("protect");
                                            long j3 = zEquals ? 22863151104L : 21810380800L;
                                            long j4 = (zEquals ? 22867345408L : 21810380800L) + 4395630592L;
                                            List listListOf = zEquals ? UnsignedKt.listOf((Object[]) new String[]{"OP659FL1", "PMX110", "PMX110"}) : UnsignedKt.listOf((Object[]) new String[]{"", "", ""});
                                            List listListOf2 = UnsignedKt.listOf((Object[]) new String[]{"attestationDevice", "attestationProduct", "attestationModel"});
                                            if (ArraysKt.toSet(new String[]{"protect", "restore"}).contains(x10Policy) && jSONObject.optBoolean("selinuxEnforcing") && jSONObject.optLong("superBytes") == j3 && jSONObject.optLong("userdataStartBytes") == j4 && (zEquals || (jSONObject.optBoolean("otaAvailable") && jSONObject.optBoolean("updateEngineRunning")))) {
                                                ArrayList arrayListZip = CollectionsKt.zip(listListOf2, listListOf);
                                                if (!arrayListZip.isEmpty()) {
                                                    int size = arrayListZip.size();
                                                    int i2 = 0;
                                                    while (true) {
                                                        if (i2 < size) {
                                                            Object obj = arrayListZip.get(i2);
                                                            i2++;
                                                            Pair pair2 = (Pair) obj;
                                                            String str21 = (String) pair2.first;
                                                            String str22 = (String) pair2.second;
                                                            if (!jSONObject.has(str21) || !Intrinsics.areEqual(jSONObject.getString(str21), str22)) {
                                                                completionBootVivoCnCameraCompletionBoot = CompletionBoot.NeedsSupport;
                                                            }
                                                        }
                                                    }
                                                }
                                                completionBootVivoCnCameraCompletionBoot = CompletionBoot.BootedTarget;
                                            } else {
                                                completionBootVivoCnCameraCompletionBoot = CompletionBoot.NeedsSupport;
                                            }
                                        }
                                    } else if (completionBoot != CompletionBoot.BootedTarget) {
                                        completionBootVivoCnCameraCompletionBoot = completionBoot;
                                    } else if (jSONObject == null) {
                                        completionBootVivoCnCameraCompletionBoot = CompletionBoot.StartingTarget;
                                    } else {
                                        Map map2 = romProfile.simLockPostbootHashes;
                                        if (map2.isEmpty()) {
                                            completionBootVivoCnCameraCompletionBoot = (jSONObject.optBoolean("otaBlocked") || jSONObject.optBoolean("otaAbsent")) ? CompletionBoot.NeedsSupport : CompletionBoot.BootedTarget;
                                        } else {
                                            Iterator it2 = map2.entrySet().iterator();
                                            while (true) {
                                                if (it2.hasNext()) {
                                                    Map.Entry entry2 = (Map.Entry) it2.next();
                                                    if (!Intrinsics.areEqual(jSONObject.optString((String) entry2.getKey()), (String) entry2.getValue())) {
                                                    }
                                                } else if (jSONObject.optBoolean("otaBlocked")) {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            str3 = str11;
                        }
                        j2 = j;
                    }
                    if (sessionDiskSnapshot.rebootPendingFile || !ArraysKt.toSet(new CompletionBoot[]{CompletionBoot.AwaitingReboot, CompletionBoot.StartingTarget}).contains(completionBootVivoCnCameraCompletionBoot)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (romProfile.getKeepLab() || !z25 || (sessionDiskSnapshot.installCommitted && (!sessionDiskSnapshot.archivedSpaceTrial || sessionDiskSnapshot.keepDataVerified))) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z24) {
                        z3 = true;
                    } else if (z23) {
                        z3 = sessionDiskSnapshot.currentJobAllowsReplaceWhenNotDone;
                    } else if (z26 || !ArraysKt.toSet(new CompletionBoot[]{CompletionBoot.AwaitingReboot, CompletionBoot.StartingTarget}).contains(completionBootVivoCnCameraCompletionBoot)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!workerObservation.getAllowsPreparation()) {
                        if (sessionDiskSnapshot.getEffectiveCleanRecovery().isRetryableAbortOrReboot()) {
                            workerObservation2 = workerObservation;
                            if (workerObservation2 != WorkerObservation.UNKNOWN) {
                            }
                            if (z30 || sessionLiveState.activationPolling) {
                                z5 = false;
                            } else {
                                z5 = true;
                            }
                            if (!z2 || z || z29 || z28 || z5 || z31 || z4 || sessionDiskSnapshot.resumable || sessionDiskSnapshot.pendingWorker || !z3) {
                                z6 = false;
                            } else {
                                z6 = true;
                            }
                            if (z27 && sessionLiveState.runtimeRecoverySuccess) {
                                if (z26) {
                                    str4 = str15;
                                } else {
                                    List list = sessionLiveState.profiles;
                                    if (list == null || !list.isEmpty()) {
                                        Iterator it3 = list.iterator();
                                        while (true) {
                                            if (it3.hasNext()) {
                                                String str23 = ((RomProfile) it3.next()).hash;
                                                Iterator it4 = it3;
                                                str4 = str15;
                                                if (!Intrinsics.areEqual(str23, str4)) {
                                                    str15 = str4;
                                                    it3 = it4;
                                                }
                                            }
                                        }
                                    }
                                    str4 = str15;
                                    z6 = z6;
                                    z25 = z25;
                                    z4 = z4;
                                }
                                if (sessionLiveState.ueChannel ? ResultKt.matchesUe(romProfile, deviceInfo, sessionLiveState.ueKernelRoots, sessionLiveState.vivoLiveFullRoot, !z26) : romProfile.matches(deviceInfo.fingerprint, deviceInfo.kernel, deviceInfo.version, deviceInfo.projectId)) {
                                    z7 = true;
                                }
                                long jRemainingBootWait = DeviceKt.remainingBootWait(j2, romProfile, sessionDiskSnapshot.pinnedMinUptimeSeconds);
                                pair = sessionLiveState.preservationPrepared;
                                if (pair != null) {
                                    str6 = (String) pair.first;
                                    String str24 = (String) pair.second;
                                    str5 = str7;
                                    if (!Intrinsics.areEqual(str6, str5) && Intrinsics.areEqual(str24, str4)) {
                                        z8 = true;
                                    }
                                    if (!sessionDiskSnapshot.engineResume.getSupportOnly() || z22 || z21) {
                                        access = access2;
                                        z9 = false;
                                    } else {
                                        HistoricalSessionPolicy historicalSessionPolicy = HistoricalSessionPolicy.INSTANCE;
                                        str5.getClass();
                                        str4.getClass();
                                        if ((str5.equals("4e0ebb8e-e566-488d-a872-2c817b0a3f15") && str4.equals("e89de93ecb82a79559deac41a139a2efde1c27660492451925a82ba12329d07b")) || z20 || z27 || z8 || !sessionLiveState.simLockRomAllowed || jRemainingBootWait != 0 || ((sessionLiveState.rescueEnabled && sessionLiveState.sessionSchema != 3) || !z26 || z25 || !z34)) {
                                            access = access2;
                                        } else {
                                            access = access2;
                                            if (access == Access.Active && !z31 && !z4 && sessionLiveState.allOk && (!romProfile.getModern() || sessionReceipt2 != null)) {
                                                z9 = true;
                                            }
                                        }
                                        z9 = false;
                                    }
                                    if (z24) {
                                        z10 = false;
                                    } else if (!z23) {
                                        z10 = sessionDiskSnapshot.currentJobHasActiveMarkersWhenNotDone;
                                    } else if (z26 || completionBootVivoCnCameraCompletionBoot != CompletionBoot.BootedTarget) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    if (sessionDiskSnapshot.interruptedRootMarker || sessionLiveState.rootProbed) {
                                        z11 = false;
                                    } else {
                                        z11 = true;
                                    }
                                    if (!sessionLiveState.operationBusy || z4 || z29 || z30 || z28 || sessionLiveState.downloadServiceRunning || z11 || z10) {
                                        z12 = false;
                                    } else {
                                        z12 = true;
                                    }
                                    boolean z38 = z12;
                                    if (!z2 || sessionLiveState.connectionBusy || z20 || !z38 || sessionLiveState.updateDownloading || sessionLiveState.appUpdateRunning || sessionLiveState.apkInstallerRunning) {
                                        z13 = false;
                                    } else {
                                        z13 = true;
                                    }
                                    if (romProfile.getBootSetupRequired() && romProfile.rescueSetupHash != null && z6 && sessionDiskSnapshot.rescueChoiceEditable) {
                                        z14 = true;
                                    } else {
                                        z14 = false;
                                    }
                                    if (!z22) {
                                        z15 = z14;
                                        z17 = z13;
                                        z16 = z9;
                                        if (!ArraysKt.toSet(new Access[]{Access.Active, Access.None, Access.Pending, Access.Expired}).contains(access) && workerObservation2 == WorkerObservation.UNKNOWN && !sessionDiskSnapshot.bootDiagnosticAttempted && sessionDiskSnapshot.legacyWorkerAccessMatches) {
                                            z18 = true;
                                        }
                                        if (z25 || completionBootVivoCnCameraCompletionBoot != CompletionBoot.AwaitingReboot || z || z31) {
                                            z19 = false;
                                        } else {
                                            z19 = true;
                                        }
                                        ErrorCode$EnumUnboxingLocalUtility.m(str14, str2, str3);
                                        SessionProjection sessionProjection = new SessionProjection();
                                        sessionProjection.disk = sessionDiskSnapshot;
                                        sessionProjection.sourceSlot = str14;
                                        sessionProjection.targetSlot = str2;
                                        sessionProjection.targetFingerprint = str3;
                                        sessionProjection.completionBoot = completionBootVivoCnCameraCompletionBoot;
                                        sessionProjection.rebootPending = z;
                                        sessionProjection.keepPostbootPending = z2;
                                        sessionProjection.canReplace = z6;
                                        sessionProjection.supported = z7;
                                        sessionProjection.bootWaitSeconds = jRemainingBootWait;
                                        sessionProjection.preservationReviewPending = z8;
                                        sessionProjection.packageReady = z34;
                                        sessionProjection.wipeAccepted = z33;
                                        sessionProjection.receipt = sessionReceipt2;
                                        sessionProjection.vivoPostFixRetryable = z21;
                                        sessionProjection.canRun = z16;
                                        sessionProjection.interruptedRoot = z11;
                                        sessionProjection.romAllowsUpdate = z38;
                                        sessionProjection.canUpdateApp = z17;
                                        sessionProjection.rescueEditable = z15;
                                        sessionProjection.workerAccessRecovery = z18;
                                        sessionProjection.workerBlocked = z4;
                                        sessionProjection.isCommittedForRebootScreen = z25;
                                        sessionProjection.canReboot = z19;
                                        VarHandle.storeStoreFence();
                                        return sessionProjection;
                                    }
                                    z15 = z14;
                                    z16 = z9;
                                    z17 = z13;
                                    z18 = false;
                                    if (z25) {
                                        z19 = false;
                                    } else {
                                        z19 = false;
                                    }
                                    ErrorCode$EnumUnboxingLocalUtility.m(str14, str2, str3);
                                    SessionProjection sessionProjection2 = new SessionProjection();
                                    sessionProjection2.disk = sessionDiskSnapshot;
                                    sessionProjection2.sourceSlot = str14;
                                    sessionProjection2.targetSlot = str2;
                                    sessionProjection2.targetFingerprint = str3;
                                    sessionProjection2.completionBoot = completionBootVivoCnCameraCompletionBoot;
                                    sessionProjection2.rebootPending = z;
                                    sessionProjection2.keepPostbootPending = z2;
                                    sessionProjection2.canReplace = z6;
                                    sessionProjection2.supported = z7;
                                    sessionProjection2.bootWaitSeconds = jRemainingBootWait;
                                    sessionProjection2.preservationReviewPending = z8;
                                    sessionProjection2.packageReady = z34;
                                    sessionProjection2.wipeAccepted = z33;
                                    sessionProjection2.receipt = sessionReceipt2;
                                    sessionProjection2.vivoPostFixRetryable = z21;
                                    sessionProjection2.canRun = z16;
                                    sessionProjection2.interruptedRoot = z11;
                                    sessionProjection2.romAllowsUpdate = z38;
                                    sessionProjection2.canUpdateApp = z17;
                                    sessionProjection2.rescueEditable = z15;
                                    sessionProjection2.workerAccessRecovery = z18;
                                    sessionProjection2.workerBlocked = z4;
                                    sessionProjection2.isCommittedForRebootScreen = z25;
                                    sessionProjection2.canReboot = z19;
                                    VarHandle.storeStoreFence();
                                    return sessionProjection2;
                                }
                                str5 = str7;
                                z8 = false;
                                if (sessionDiskSnapshot.engineResume.getSupportOnly()) {
                                    access = access2;
                                    z9 = false;
                                } else {
                                    access = access2;
                                    z9 = false;
                                }
                                if (z24) {
                                    z10 = false;
                                } else if (!z23) {
                                    if (z26) {
                                    }
                                    z10 = true;
                                } else {
                                    z10 = sessionDiskSnapshot.currentJobHasActiveMarkersWhenNotDone;
                                }
                                if (sessionDiskSnapshot.interruptedRootMarker) {
                                    z11 = false;
                                } else {
                                    z11 = false;
                                }
                                if (sessionLiveState.operationBusy) {
                                    z12 = false;
                                } else {
                                    z12 = false;
                                }
                                boolean z39 = z12;
                                if (z2) {
                                    z13 = false;
                                } else {
                                    z13 = false;
                                }
                                if (romProfile.getBootSetupRequired()) {
                                    z14 = false;
                                } else {
                                    z14 = false;
                                }
                                if (!z22) {
                                    z15 = z14;
                                    z17 = z13;
                                    z16 = z9;
                                    if (!ArraysKt.toSet(new Access[]{Access.Active, Access.None, Access.Pending, Access.Expired}).contains(access)) {
                                    }
                                    if (z25) {
                                        z19 = false;
                                    } else {
                                        z19 = false;
                                    }
                                    ErrorCode$EnumUnboxingLocalUtility.m(str14, str2, str3);
                                    SessionProjection sessionProjection3 = new SessionProjection();
                                    sessionProjection3.disk = sessionDiskSnapshot;
                                    sessionProjection3.sourceSlot = str14;
                                    sessionProjection3.targetSlot = str2;
                                    sessionProjection3.targetFingerprint = str3;
                                    sessionProjection3.completionBoot = completionBootVivoCnCameraCompletionBoot;
                                    sessionProjection3.rebootPending = z;
                                    sessionProjection3.keepPostbootPending = z2;
                                    sessionProjection3.canReplace = z6;
                                    sessionProjection3.supported = z7;
                                    sessionProjection3.bootWaitSeconds = jRemainingBootWait;
                                    sessionProjection3.preservationReviewPending = z8;
                                    sessionProjection3.packageReady = z34;
                                    sessionProjection3.wipeAccepted = z33;
                                    sessionProjection3.receipt = sessionReceipt2;
                                    sessionProjection3.vivoPostFixRetryable = z21;
                                    sessionProjection3.canRun = z16;
                                    sessionProjection3.interruptedRoot = z11;
                                    sessionProjection3.romAllowsUpdate = z39;
                                    sessionProjection3.canUpdateApp = z17;
                                    sessionProjection3.rescueEditable = z15;
                                    sessionProjection3.workerAccessRecovery = z18;
                                    sessionProjection3.workerBlocked = z4;
                                    sessionProjection3.isCommittedForRebootScreen = z25;
                                    sessionProjection3.canReboot = z19;
                                    VarHandle.storeStoreFence();
                                    return sessionProjection3;
                                }
                                z15 = z14;
                                z16 = z9;
                                z17 = z13;
                                z18 = false;
                                if (z25) {
                                    z19 = false;
                                } else {
                                    z19 = false;
                                }
                                ErrorCode$EnumUnboxingLocalUtility.m(str14, str2, str3);
                                SessionProjection sessionProjection4 = new SessionProjection();
                                sessionProjection4.disk = sessionDiskSnapshot;
                                sessionProjection4.sourceSlot = str14;
                                sessionProjection4.targetSlot = str2;
                                sessionProjection4.targetFingerprint = str3;
                                sessionProjection4.completionBoot = completionBootVivoCnCameraCompletionBoot;
                                sessionProjection4.rebootPending = z;
                                sessionProjection4.keepPostbootPending = z2;
                                sessionProjection4.canReplace = z6;
                                sessionProjection4.supported = z7;
                                sessionProjection4.bootWaitSeconds = jRemainingBootWait;
                                sessionProjection4.preservationReviewPending = z8;
                                sessionProjection4.packageReady = z34;
                                sessionProjection4.wipeAccepted = z33;
                                sessionProjection4.receipt = sessionReceipt2;
                                sessionProjection4.vivoPostFixRetryable = z21;
                                sessionProjection4.canRun = z16;
                                sessionProjection4.interruptedRoot = z11;
                                sessionProjection4.romAllowsUpdate = z39;
                                sessionProjection4.canUpdateApp = z17;
                                sessionProjection4.rescueEditable = z15;
                                sessionProjection4.workerAccessRecovery = z18;
                                sessionProjection4.workerBlocked = z4;
                                sessionProjection4.isCommittedForRebootScreen = z25;
                                sessionProjection4.canReboot = z19;
                                VarHandle.storeStoreFence();
                                return sessionProjection4;
                            }
                            z6 = z6;
                            z25 = z25;
                            z4 = z4;
                            str4 = str15;
                            z7 = false;
                            long jRemainingBootWait2 = DeviceKt.remainingBootWait(j2, romProfile, sessionDiskSnapshot.pinnedMinUptimeSeconds);
                            pair = sessionLiveState.preservationPrepared;
                            if (pair != null) {
                                str6 = (String) pair.first;
                                String str25 = (String) pair.second;
                                str5 = str7;
                                if (!Intrinsics.areEqual(str6, str5)) {
                                }
                                if (sessionDiskSnapshot.engineResume.getSupportOnly()) {
                                    access = access2;
                                    z9 = false;
                                } else {
                                    access = access2;
                                    z9 = false;
                                }
                                if (z24) {
                                    z10 = false;
                                } else if (!z23) {
                                    if (z26) {
                                    }
                                    z10 = true;
                                } else {
                                    z10 = sessionDiskSnapshot.currentJobHasActiveMarkersWhenNotDone;
                                }
                                if (sessionDiskSnapshot.interruptedRootMarker) {
                                    z11 = false;
                                } else {
                                    z11 = false;
                                }
                                if (sessionLiveState.operationBusy) {
                                    z12 = false;
                                } else {
                                    z12 = false;
                                }
                                boolean z310 = z12;
                                if (z2) {
                                    z13 = false;
                                } else {
                                    z13 = false;
                                }
                                if (romProfile.getBootSetupRequired()) {
                                    z14 = false;
                                } else {
                                    z14 = false;
                                }
                                if (!z22) {
                                    z15 = z14;
                                    z17 = z13;
                                    z16 = z9;
                                    if (!ArraysKt.toSet(new Access[]{Access.Active, Access.None, Access.Pending, Access.Expired}).contains(access)) {
                                    }
                                    if (z25) {
                                        z19 = false;
                                    } else {
                                        z19 = false;
                                    }
                                    ErrorCode$EnumUnboxingLocalUtility.m(str14, str2, str3);
                                    SessionProjection sessionProjection5 = new SessionProjection();
                                    sessionProjection5.disk = sessionDiskSnapshot;
                                    sessionProjection5.sourceSlot = str14;
                                    sessionProjection5.targetSlot = str2;
                                    sessionProjection5.targetFingerprint = str3;
                                    sessionProjection5.completionBoot = completionBootVivoCnCameraCompletionBoot;
                                    sessionProjection5.rebootPending = z;
                                    sessionProjection5.keepPostbootPending = z2;
                                    sessionProjection5.canReplace = z6;
                                    sessionProjection5.supported = z7;
                                    sessionProjection5.bootWaitSeconds = jRemainingBootWait2;
                                    sessionProjection5.preservationReviewPending = z8;
                                    sessionProjection5.packageReady = z34;
                                    sessionProjection5.wipeAccepted = z33;
                                    sessionProjection5.receipt = sessionReceipt2;
                                    sessionProjection5.vivoPostFixRetryable = z21;
                                    sessionProjection5.canRun = z16;
                                    sessionProjection5.interruptedRoot = z11;
                                    sessionProjection5.romAllowsUpdate = z310;
                                    sessionProjection5.canUpdateApp = z17;
                                    sessionProjection5.rescueEditable = z15;
                                    sessionProjection5.workerAccessRecovery = z18;
                                    sessionProjection5.workerBlocked = z4;
                                    sessionProjection5.isCommittedForRebootScreen = z25;
                                    sessionProjection5.canReboot = z19;
                                    VarHandle.storeStoreFence();
                                    return sessionProjection5;
                                }
                                z15 = z14;
                                z16 = z9;
                                z17 = z13;
                                z18 = false;
                                if (z25) {
                                    z19 = false;
                                } else {
                                    z19 = false;
                                }
                                ErrorCode$EnumUnboxingLocalUtility.m(str14, str2, str3);
                                SessionProjection sessionProjection6 = new SessionProjection();
                                sessionProjection6.disk = sessionDiskSnapshot;
                                sessionProjection6.sourceSlot = str14;
                                sessionProjection6.targetSlot = str2;
                                sessionProjection6.targetFingerprint = str3;
                                sessionProjection6.completionBoot = completionBootVivoCnCameraCompletionBoot;
                                sessionProjection6.rebootPending = z;
                                sessionProjection6.keepPostbootPending = z2;
                                sessionProjection6.canReplace = z6;
                                sessionProjection6.supported = z7;
                                sessionProjection6.bootWaitSeconds = jRemainingBootWait2;
                                sessionProjection6.preservationReviewPending = z8;
                                sessionProjection6.packageReady = z34;
                                sessionProjection6.wipeAccepted = z33;
                                sessionProjection6.receipt = sessionReceipt2;
                                sessionProjection6.vivoPostFixRetryable = z21;
                                sessionProjection6.canRun = z16;
                                sessionProjection6.interruptedRoot = z11;
                                sessionProjection6.romAllowsUpdate = z310;
                                sessionProjection6.canUpdateApp = z17;
                                sessionProjection6.rescueEditable = z15;
                                sessionProjection6.workerAccessRecovery = z18;
                                sessionProjection6.workerBlocked = z4;
                                sessionProjection6.isCommittedForRebootScreen = z25;
                                sessionProjection6.canReboot = z19;
                                VarHandle.storeStoreFence();
                                return sessionProjection6;
                            }
                            str5 = str7;
                            z8 = false;
                            if (sessionDiskSnapshot.engineResume.getSupportOnly()) {
                                access = access2;
                                z9 = false;
                            } else {
                                access = access2;
                                z9 = false;
                            }
                            if (z24) {
                                z10 = false;
                            } else if (!z23) {
                                if (z26) {
                                }
                                z10 = true;
                            } else {
                                z10 = sessionDiskSnapshot.currentJobHasActiveMarkersWhenNotDone;
                            }
                            if (sessionDiskSnapshot.interruptedRootMarker) {
                                z11 = false;
                            } else {
                                z11 = false;
                            }
                            if (sessionLiveState.operationBusy) {
                                z12 = false;
                            } else {
                                z12 = false;
                            }
                            boolean z311 = z12;
                            if (z2) {
                                z13 = false;
                            } else {
                                z13 = false;
                            }
                            if (romProfile.getBootSetupRequired()) {
                                z14 = false;
                            } else {
                                z14 = false;
                            }
                            if (!z22) {
                                z15 = z14;
                                z17 = z13;
                                z16 = z9;
                                if (!ArraysKt.toSet(new Access[]{Access.Active, Access.None, Access.Pending, Access.Expired}).contains(access)) {
                                }
                                if (z25) {
                                    z19 = false;
                                } else {
                                    z19 = false;
                                }
                                ErrorCode$EnumUnboxingLocalUtility.m(str14, str2, str3);
                                SessionProjection sessionProjection7 = new SessionProjection();
                                sessionProjection7.disk = sessionDiskSnapshot;
                                sessionProjection7.sourceSlot = str14;
                                sessionProjection7.targetSlot = str2;
                                sessionProjection7.targetFingerprint = str3;
                                sessionProjection7.completionBoot = completionBootVivoCnCameraCompletionBoot;
                                sessionProjection7.rebootPending = z;
                                sessionProjection7.keepPostbootPending = z2;
                                sessionProjection7.canReplace = z6;
                                sessionProjection7.supported = z7;
                                sessionProjection7.bootWaitSeconds = jRemainingBootWait2;
                                sessionProjection7.preservationReviewPending = z8;
                                sessionProjection7.packageReady = z34;
                                sessionProjection7.wipeAccepted = z33;
                                sessionProjection7.receipt = sessionReceipt2;
                                sessionProjection7.vivoPostFixRetryable = z21;
                                sessionProjection7.canRun = z16;
                                sessionProjection7.interruptedRoot = z11;
                                sessionProjection7.romAllowsUpdate = z311;
                                sessionProjection7.canUpdateApp = z17;
                                sessionProjection7.rescueEditable = z15;
                                sessionProjection7.workerAccessRecovery = z18;
                                sessionProjection7.workerBlocked = z4;
                                sessionProjection7.isCommittedForRebootScreen = z25;
                                sessionProjection7.canReboot = z19;
                                VarHandle.storeStoreFence();
                                return sessionProjection7;
                            }
                            z15 = z14;
                            z16 = z9;
                            z17 = z13;
                            z18 = false;
                            if (z25) {
                                z19 = false;
                            } else {
                                z19 = false;
                            }
                            ErrorCode$EnumUnboxingLocalUtility.m(str14, str2, str3);
                            SessionProjection sessionProjection8 = new SessionProjection();
                            sessionProjection8.disk = sessionDiskSnapshot;
                            sessionProjection8.sourceSlot = str14;
                            sessionProjection8.targetSlot = str2;
                            sessionProjection8.targetFingerprint = str3;
                            sessionProjection8.completionBoot = completionBootVivoCnCameraCompletionBoot;
                            sessionProjection8.rebootPending = z;
                            sessionProjection8.keepPostbootPending = z2;
                            sessionProjection8.canReplace = z6;
                            sessionProjection8.supported = z7;
                            sessionProjection8.bootWaitSeconds = jRemainingBootWait2;
                            sessionProjection8.preservationReviewPending = z8;
                            sessionProjection8.packageReady = z34;
                            sessionProjection8.wipeAccepted = z33;
                            sessionProjection8.receipt = sessionReceipt2;
                            sessionProjection8.vivoPostFixRetryable = z21;
                            sessionProjection8.canRun = z16;
                            sessionProjection8.interruptedRoot = z11;
                            sessionProjection8.romAllowsUpdate = z311;
                            sessionProjection8.canUpdateApp = z17;
                            sessionProjection8.rescueEditable = z15;
                            sessionProjection8.workerAccessRecovery = z18;
                            sessionProjection8.workerBlocked = z4;
                            sessionProjection8.isCommittedForRebootScreen = z25;
                            sessionProjection8.canReboot = z19;
                            VarHandle.storeStoreFence();
                            return sessionProjection8;
                        }
                        workerObservation2 = workerObservation;
                        z4 = true;
                        if (z30) {
                            z5 = false;
                        } else {
                            z5 = false;
                        }
                        if (z2) {
                            z6 = false;
                        } else {
                            z6 = false;
                        }
                        if (z27) {
                            z6 = z6;
                            z25 = z25;
                            z4 = z4;
                            str4 = str15;
                            z7 = false;
                        } else {
                            z6 = z6;
                            z25 = z25;
                            z4 = z4;
                            str4 = str15;
                            z7 = false;
                        }
                        long jRemainingBootWait3 = DeviceKt.remainingBootWait(j2, romProfile, sessionDiskSnapshot.pinnedMinUptimeSeconds);
                        pair = sessionLiveState.preservationPrepared;
                        if (pair != null) {
                            str6 = (String) pair.first;
                            String str26 = (String) pair.second;
                            str5 = str7;
                            if (!Intrinsics.areEqual(str6, str5)) {
                            }
                            if (sessionDiskSnapshot.engineResume.getSupportOnly()) {
                                access = access2;
                                z9 = false;
                            } else {
                                access = access2;
                                z9 = false;
                            }
                            if (z24) {
                                z10 = false;
                            } else if (!z23) {
                                if (z26) {
                                }
                                z10 = true;
                            } else {
                                z10 = sessionDiskSnapshot.currentJobHasActiveMarkersWhenNotDone;
                            }
                            if (sessionDiskSnapshot.interruptedRootMarker) {
                                z11 = false;
                            } else {
                                z11 = false;
                            }
                            if (sessionLiveState.operationBusy) {
                                z12 = false;
                            } else {
                                z12 = false;
                            }
                            boolean z312 = z12;
                            if (z2) {
                                z13 = false;
                            } else {
                                z13 = false;
                            }
                            if (romProfile.getBootSetupRequired()) {
                                z14 = false;
                            } else {
                                z14 = false;
                            }
                            if (!z22) {
                                z15 = z14;
                                z17 = z13;
                                z16 = z9;
                                if (!ArraysKt.toSet(new Access[]{Access.Active, Access.None, Access.Pending, Access.Expired}).contains(access)) {
                                }
                                if (z25) {
                                    z19 = false;
                                } else {
                                    z19 = false;
                                }
                                ErrorCode$EnumUnboxingLocalUtility.m(str14, str2, str3);
                                SessionProjection sessionProjection9 = new SessionProjection();
                                sessionProjection9.disk = sessionDiskSnapshot;
                                sessionProjection9.sourceSlot = str14;
                                sessionProjection9.targetSlot = str2;
                                sessionProjection9.targetFingerprint = str3;
                                sessionProjection9.completionBoot = completionBootVivoCnCameraCompletionBoot;
                                sessionProjection9.rebootPending = z;
                                sessionProjection9.keepPostbootPending = z2;
                                sessionProjection9.canReplace = z6;
                                sessionProjection9.supported = z7;
                                sessionProjection9.bootWaitSeconds = jRemainingBootWait3;
                                sessionProjection9.preservationReviewPending = z8;
                                sessionProjection9.packageReady = z34;
                                sessionProjection9.wipeAccepted = z33;
                                sessionProjection9.receipt = sessionReceipt2;
                                sessionProjection9.vivoPostFixRetryable = z21;
                                sessionProjection9.canRun = z16;
                                sessionProjection9.interruptedRoot = z11;
                                sessionProjection9.romAllowsUpdate = z312;
                                sessionProjection9.canUpdateApp = z17;
                                sessionProjection9.rescueEditable = z15;
                                sessionProjection9.workerAccessRecovery = z18;
                                sessionProjection9.workerBlocked = z4;
                                sessionProjection9.isCommittedForRebootScreen = z25;
                                sessionProjection9.canReboot = z19;
                                VarHandle.storeStoreFence();
                                return sessionProjection9;
                            }
                            z15 = z14;
                            z16 = z9;
                            z17 = z13;
                            z18 = false;
                            if (z25) {
                                z19 = false;
                            } else {
                                z19 = false;
                            }
                            ErrorCode$EnumUnboxingLocalUtility.m(str14, str2, str3);
                            SessionProjection sessionProjection10 = new SessionProjection();
                            sessionProjection10.disk = sessionDiskSnapshot;
                            sessionProjection10.sourceSlot = str14;
                            sessionProjection10.targetSlot = str2;
                            sessionProjection10.targetFingerprint = str3;
                            sessionProjection10.completionBoot = completionBootVivoCnCameraCompletionBoot;
                            sessionProjection10.rebootPending = z;
                            sessionProjection10.keepPostbootPending = z2;
                            sessionProjection10.canReplace = z6;
                            sessionProjection10.supported = z7;
                            sessionProjection10.bootWaitSeconds = jRemainingBootWait3;
                            sessionProjection10.preservationReviewPending = z8;
                            sessionProjection10.packageReady = z34;
                            sessionProjection10.wipeAccepted = z33;
                            sessionProjection10.receipt = sessionReceipt2;
                            sessionProjection10.vivoPostFixRetryable = z21;
                            sessionProjection10.canRun = z16;
                            sessionProjection10.interruptedRoot = z11;
                            sessionProjection10.romAllowsUpdate = z312;
                            sessionProjection10.canUpdateApp = z17;
                            sessionProjection10.rescueEditable = z15;
                            sessionProjection10.workerAccessRecovery = z18;
                            sessionProjection10.workerBlocked = z4;
                            sessionProjection10.isCommittedForRebootScreen = z25;
                            sessionProjection10.canReboot = z19;
                            VarHandle.storeStoreFence();
                            return sessionProjection10;
                        }
                        str5 = str7;
                        z8 = false;
                        if (sessionDiskSnapshot.engineResume.getSupportOnly()) {
                            access = access2;
                            z9 = false;
                        } else {
                            access = access2;
                            z9 = false;
                        }
                        if (z24) {
                            z10 = false;
                        } else if (!z23) {
                            if (z26) {
                            }
                            z10 = true;
                        } else {
                            z10 = sessionDiskSnapshot.currentJobHasActiveMarkersWhenNotDone;
                        }
                        if (sessionDiskSnapshot.interruptedRootMarker) {
                            z11 = false;
                        } else {
                            z11 = false;
                        }
                        if (sessionLiveState.operationBusy) {
                            z12 = false;
                        } else {
                            z12 = false;
                        }
                        boolean z313 = z12;
                        if (z2) {
                            z13 = false;
                        } else {
                            z13 = false;
                        }
                        if (romProfile.getBootSetupRequired()) {
                            z14 = false;
                        } else {
                            z14 = false;
                        }
                        if (!z22) {
                            z15 = z14;
                            z17 = z13;
                            z16 = z9;
                            if (!ArraysKt.toSet(new Access[]{Access.Active, Access.None, Access.Pending, Access.Expired}).contains(access)) {
                            }
                            if (z25) {
                                z19 = false;
                            } else {
                                z19 = false;
                            }
                            ErrorCode$EnumUnboxingLocalUtility.m(str14, str2, str3);
                            SessionProjection sessionProjection11 = new SessionProjection();
                            sessionProjection11.disk = sessionDiskSnapshot;
                            sessionProjection11.sourceSlot = str14;
                            sessionProjection11.targetSlot = str2;
                            sessionProjection11.targetFingerprint = str3;
                            sessionProjection11.completionBoot = completionBootVivoCnCameraCompletionBoot;
                            sessionProjection11.rebootPending = z;
                            sessionProjection11.keepPostbootPending = z2;
                            sessionProjection11.canReplace = z6;
                            sessionProjection11.supported = z7;
                            sessionProjection11.bootWaitSeconds = jRemainingBootWait3;
                            sessionProjection11.preservationReviewPending = z8;
                            sessionProjection11.packageReady = z34;
                            sessionProjection11.wipeAccepted = z33;
                            sessionProjection11.receipt = sessionReceipt2;
                            sessionProjection11.vivoPostFixRetryable = z21;
                            sessionProjection11.canRun = z16;
                            sessionProjection11.interruptedRoot = z11;
                            sessionProjection11.romAllowsUpdate = z313;
                            sessionProjection11.canUpdateApp = z17;
                            sessionProjection11.rescueEditable = z15;
                            sessionProjection11.workerAccessRecovery = z18;
                            sessionProjection11.workerBlocked = z4;
                            sessionProjection11.isCommittedForRebootScreen = z25;
                            sessionProjection11.canReboot = z19;
                            VarHandle.storeStoreFence();
                            return sessionProjection11;
                        }
                        z15 = z14;
                        z16 = z9;
                        z17 = z13;
                        z18 = false;
                        if (z25) {
                            z19 = false;
                        } else {
                            z19 = false;
                        }
                        ErrorCode$EnumUnboxingLocalUtility.m(str14, str2, str3);
                        SessionProjection sessionProjection12 = new SessionProjection();
                        sessionProjection12.disk = sessionDiskSnapshot;
                        sessionProjection12.sourceSlot = str14;
                        sessionProjection12.targetSlot = str2;
                        sessionProjection12.targetFingerprint = str3;
                        sessionProjection12.completionBoot = completionBootVivoCnCameraCompletionBoot;
                        sessionProjection12.rebootPending = z;
                        sessionProjection12.keepPostbootPending = z2;
                        sessionProjection12.canReplace = z6;
                        sessionProjection12.supported = z7;
                        sessionProjection12.bootWaitSeconds = jRemainingBootWait3;
                        sessionProjection12.preservationReviewPending = z8;
                        sessionProjection12.packageReady = z34;
                        sessionProjection12.wipeAccepted = z33;
                        sessionProjection12.receipt = sessionReceipt2;
                        sessionProjection12.vivoPostFixRetryable = z21;
                        sessionProjection12.canRun = z16;
                        sessionProjection12.interruptedRoot = z11;
                        sessionProjection12.romAllowsUpdate = z313;
                        sessionProjection12.canUpdateApp = z17;
                        sessionProjection12.rescueEditable = z15;
                        sessionProjection12.workerAccessRecovery = z18;
                        sessionProjection12.workerBlocked = z4;
                        sessionProjection12.isCommittedForRebootScreen = z25;
                        sessionProjection12.canReboot = z19;
                        VarHandle.storeStoreFence();
                        return sessionProjection12;
                    }
                    workerObservation2 = workerObservation;
                    z4 = false;
                    if (z30) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    if (z2) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    if (z27) {
                        z6 = z6;
                        z25 = z25;
                        z4 = z4;
                        str4 = str15;
                        z7 = false;
                    } else {
                        z6 = z6;
                        z25 = z25;
                        z4 = z4;
                        str4 = str15;
                        z7 = false;
                    }
                    long jRemainingBootWait4 = DeviceKt.remainingBootWait(j2, romProfile, sessionDiskSnapshot.pinnedMinUptimeSeconds);
                    pair = sessionLiveState.preservationPrepared;
                    if (pair != null) {
                        str6 = (String) pair.first;
                        String str27 = (String) pair.second;
                        str5 = str7;
                        if (!Intrinsics.areEqual(str6, str5)) {
                        }
                        if (sessionDiskSnapshot.engineResume.getSupportOnly()) {
                            access = access2;
                            z9 = false;
                        } else {
                            access = access2;
                            z9 = false;
                        }
                        if (z24) {
                            z10 = false;
                        } else if (!z23) {
                            if (z26) {
                            }
                            z10 = true;
                        } else {
                            z10 = sessionDiskSnapshot.currentJobHasActiveMarkersWhenNotDone;
                        }
                        if (sessionDiskSnapshot.interruptedRootMarker) {
                            z11 = false;
                        } else {
                            z11 = false;
                        }
                        if (sessionLiveState.operationBusy) {
                            z12 = false;
                        } else {
                            z12 = false;
                        }
                        boolean z314 = z12;
                        if (z2) {
                            z13 = false;
                        } else {
                            z13 = false;
                        }
                        if (romProfile.getBootSetupRequired()) {
                            z14 = false;
                        } else {
                            z14 = false;
                        }
                        if (!z22) {
                            z15 = z14;
                            z17 = z13;
                            z16 = z9;
                            if (!ArraysKt.toSet(new Access[]{Access.Active, Access.None, Access.Pending, Access.Expired}).contains(access)) {
                            }
                            if (z25) {
                                z19 = false;
                            } else {
                                z19 = false;
                            }
                            ErrorCode$EnumUnboxingLocalUtility.m(str14, str2, str3);
                            SessionProjection sessionProjection13 = new SessionProjection();
                            sessionProjection13.disk = sessionDiskSnapshot;
                            sessionProjection13.sourceSlot = str14;
                            sessionProjection13.targetSlot = str2;
                            sessionProjection13.targetFingerprint = str3;
                            sessionProjection13.completionBoot = completionBootVivoCnCameraCompletionBoot;
                            sessionProjection13.rebootPending = z;
                            sessionProjection13.keepPostbootPending = z2;
                            sessionProjection13.canReplace = z6;
                            sessionProjection13.supported = z7;
                            sessionProjection13.bootWaitSeconds = jRemainingBootWait4;
                            sessionProjection13.preservationReviewPending = z8;
                            sessionProjection13.packageReady = z34;
                            sessionProjection13.wipeAccepted = z33;
                            sessionProjection13.receipt = sessionReceipt2;
                            sessionProjection13.vivoPostFixRetryable = z21;
                            sessionProjection13.canRun = z16;
                            sessionProjection13.interruptedRoot = z11;
                            sessionProjection13.romAllowsUpdate = z314;
                            sessionProjection13.canUpdateApp = z17;
                            sessionProjection13.rescueEditable = z15;
                            sessionProjection13.workerAccessRecovery = z18;
                            sessionProjection13.workerBlocked = z4;
                            sessionProjection13.isCommittedForRebootScreen = z25;
                            sessionProjection13.canReboot = z19;
                            VarHandle.storeStoreFence();
                            return sessionProjection13;
                        }
                        z15 = z14;
                        z16 = z9;
                        z17 = z13;
                        z18 = false;
                        if (z25) {
                            z19 = false;
                        } else {
                            z19 = false;
                        }
                        ErrorCode$EnumUnboxingLocalUtility.m(str14, str2, str3);
                        SessionProjection sessionProjection14 = new SessionProjection();
                        sessionProjection14.disk = sessionDiskSnapshot;
                        sessionProjection14.sourceSlot = str14;
                        sessionProjection14.targetSlot = str2;
                        sessionProjection14.targetFingerprint = str3;
                        sessionProjection14.completionBoot = completionBootVivoCnCameraCompletionBoot;
                        sessionProjection14.rebootPending = z;
                        sessionProjection14.keepPostbootPending = z2;
                        sessionProjection14.canReplace = z6;
                        sessionProjection14.supported = z7;
                        sessionProjection14.bootWaitSeconds = jRemainingBootWait4;
                        sessionProjection14.preservationReviewPending = z8;
                        sessionProjection14.packageReady = z34;
                        sessionProjection14.wipeAccepted = z33;
                        sessionProjection14.receipt = sessionReceipt2;
                        sessionProjection14.vivoPostFixRetryable = z21;
                        sessionProjection14.canRun = z16;
                        sessionProjection14.interruptedRoot = z11;
                        sessionProjection14.romAllowsUpdate = z314;
                        sessionProjection14.canUpdateApp = z17;
                        sessionProjection14.rescueEditable = z15;
                        sessionProjection14.workerAccessRecovery = z18;
                        sessionProjection14.workerBlocked = z4;
                        sessionProjection14.isCommittedForRebootScreen = z25;
                        sessionProjection14.canReboot = z19;
                        VarHandle.storeStoreFence();
                        return sessionProjection14;
                    }
                    str5 = str7;
                    z8 = false;
                    if (sessionDiskSnapshot.engineResume.getSupportOnly()) {
                        access = access2;
                        z9 = false;
                    } else {
                        access = access2;
                        z9 = false;
                    }
                    if (z24) {
                        z10 = false;
                    } else if (!z23) {
                        if (z26) {
                        }
                        z10 = true;
                    } else {
                        z10 = sessionDiskSnapshot.currentJobHasActiveMarkersWhenNotDone;
                    }
                    if (sessionDiskSnapshot.interruptedRootMarker) {
                        z11 = false;
                    } else {
                        z11 = false;
                    }
                    if (sessionLiveState.operationBusy) {
                        z12 = false;
                    } else {
                        z12 = false;
                    }
                    boolean z315 = z12;
                    if (z2) {
                        z13 = false;
                    } else {
                        z13 = false;
                    }
                    if (romProfile.getBootSetupRequired()) {
                        z14 = false;
                    } else {
                        z14 = false;
                    }
                    if (!z22) {
                        z15 = z14;
                        z17 = z13;
                        z16 = z9;
                        if (!ArraysKt.toSet(new Access[]{Access.Active, Access.None, Access.Pending, Access.Expired}).contains(access)) {
                        }
                        if (z25) {
                            z19 = false;
                        } else {
                            z19 = false;
                        }
                        ErrorCode$EnumUnboxingLocalUtility.m(str14, str2, str3);
                        SessionProjection sessionProjection15 = new SessionProjection();
                        sessionProjection15.disk = sessionDiskSnapshot;
                        sessionProjection15.sourceSlot = str14;
                        sessionProjection15.targetSlot = str2;
                        sessionProjection15.targetFingerprint = str3;
                        sessionProjection15.completionBoot = completionBootVivoCnCameraCompletionBoot;
                        sessionProjection15.rebootPending = z;
                        sessionProjection15.keepPostbootPending = z2;
                        sessionProjection15.canReplace = z6;
                        sessionProjection15.supported = z7;
                        sessionProjection15.bootWaitSeconds = jRemainingBootWait4;
                        sessionProjection15.preservationReviewPending = z8;
                        sessionProjection15.packageReady = z34;
                        sessionProjection15.wipeAccepted = z33;
                        sessionProjection15.receipt = sessionReceipt2;
                        sessionProjection15.vivoPostFixRetryable = z21;
                        sessionProjection15.canRun = z16;
                        sessionProjection15.interruptedRoot = z11;
                        sessionProjection15.romAllowsUpdate = z315;
                        sessionProjection15.canUpdateApp = z17;
                        sessionProjection15.rescueEditable = z15;
                        sessionProjection15.workerAccessRecovery = z18;
                        sessionProjection15.workerBlocked = z4;
                        sessionProjection15.isCommittedForRebootScreen = z25;
                        sessionProjection15.canReboot = z19;
                        VarHandle.storeStoreFence();
                        return sessionProjection15;
                    }
                    z15 = z14;
                    z16 = z9;
                    z17 = z13;
                    z18 = false;
                    if (z25) {
                        z19 = false;
                    } else {
                        z19 = false;
                    }
                    ErrorCode$EnumUnboxingLocalUtility.m(str14, str2, str3);
                    SessionProjection sessionProjection16 = new SessionProjection();
                    sessionProjection16.disk = sessionDiskSnapshot;
                    sessionProjection16.sourceSlot = str14;
                    sessionProjection16.targetSlot = str2;
                    sessionProjection16.targetFingerprint = str3;
                    sessionProjection16.completionBoot = completionBootVivoCnCameraCompletionBoot;
                    sessionProjection16.rebootPending = z;
                    sessionProjection16.keepPostbootPending = z2;
                    sessionProjection16.canReplace = z6;
                    sessionProjection16.supported = z7;
                    sessionProjection16.bootWaitSeconds = jRemainingBootWait4;
                    sessionProjection16.preservationReviewPending = z8;
                    sessionProjection16.packageReady = z34;
                    sessionProjection16.wipeAccepted = z33;
                    sessionProjection16.receipt = sessionReceipt2;
                    sessionProjection16.vivoPostFixRetryable = z21;
                    sessionProjection16.canRun = z16;
                    sessionProjection16.interruptedRoot = z11;
                    sessionProjection16.romAllowsUpdate = z315;
                    sessionProjection16.canUpdateApp = z17;
                    sessionProjection16.rescueEditable = z15;
                    sessionProjection16.workerAccessRecovery = z18;
                    sessionProjection16.workerBlocked = z4;
                    sessionProjection16.isCommittedForRebootScreen = z25;
                    sessionProjection16.canReboot = z19;
                    VarHandle.storeStoreFence();
                    return sessionProjection16;
                }
                completionBootVivoCnCameraCompletionBoot = CompletionBoot.BootedTarget;
            }
        }
        str2 = otherSlot;
        str3 = str11;
        if (sessionDiskSnapshot.rebootPendingFile) {
            z = false;
        } else {
            z = false;
        }
        if (romProfile.getKeepLab()) {
            z2 = false;
        } else {
            z2 = false;
        }
        if (z24) {
            z3 = true;
        } else if (z23) {
            z3 = sessionDiskSnapshot.currentJobAllowsReplaceWhenNotDone;
        } else if (z26) {
            z3 = true;
        } else {
            z3 = true;
        }
        if (!workerObservation.getAllowsPreparation()) {
            if (sessionDiskSnapshot.getEffectiveCleanRecovery().isRetryableAbortOrReboot()) {
                workerObservation2 = workerObservation;
                if (workerObservation2 != WorkerObservation.UNKNOWN) {
                }
                if (z30) {
                    z5 = false;
                } else {
                    z5 = false;
                }
                if (z2) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                if (z27) {
                    z6 = z6;
                    z25 = z25;
                    z4 = z4;
                    str4 = str15;
                    z7 = false;
                } else {
                    z6 = z6;
                    z25 = z25;
                    z4 = z4;
                    str4 = str15;
                    z7 = false;
                }
                long jRemainingBootWait5 = DeviceKt.remainingBootWait(j2, romProfile, sessionDiskSnapshot.pinnedMinUptimeSeconds);
                pair = sessionLiveState.preservationPrepared;
                if (pair != null) {
                    str6 = (String) pair.first;
                    String str28 = (String) pair.second;
                    str5 = str7;
                    if (!Intrinsics.areEqual(str6, str5)) {
                    }
                    if (sessionDiskSnapshot.engineResume.getSupportOnly()) {
                        access = access2;
                        z9 = false;
                    } else {
                        access = access2;
                        z9 = false;
                    }
                    if (z24) {
                        z10 = false;
                    } else if (!z23) {
                        if (z26) {
                        }
                        z10 = true;
                    } else {
                        z10 = sessionDiskSnapshot.currentJobHasActiveMarkersWhenNotDone;
                    }
                    if (sessionDiskSnapshot.interruptedRootMarker) {
                        z11 = false;
                    } else {
                        z11 = false;
                    }
                    if (sessionLiveState.operationBusy) {
                        z12 = false;
                    } else {
                        z12 = false;
                    }
                    boolean z316 = z12;
                    if (z2) {
                        z13 = false;
                    } else {
                        z13 = false;
                    }
                    if (romProfile.getBootSetupRequired()) {
                        z14 = false;
                    } else {
                        z14 = false;
                    }
                    if (!z22) {
                        z15 = z14;
                        z17 = z13;
                        z16 = z9;
                        if (!ArraysKt.toSet(new Access[]{Access.Active, Access.None, Access.Pending, Access.Expired}).contains(access)) {
                        }
                        if (z25) {
                            z19 = false;
                        } else {
                            z19 = false;
                        }
                        ErrorCode$EnumUnboxingLocalUtility.m(str14, str2, str3);
                        SessionProjection sessionProjection17 = new SessionProjection();
                        sessionProjection17.disk = sessionDiskSnapshot;
                        sessionProjection17.sourceSlot = str14;
                        sessionProjection17.targetSlot = str2;
                        sessionProjection17.targetFingerprint = str3;
                        sessionProjection17.completionBoot = completionBootVivoCnCameraCompletionBoot;
                        sessionProjection17.rebootPending = z;
                        sessionProjection17.keepPostbootPending = z2;
                        sessionProjection17.canReplace = z6;
                        sessionProjection17.supported = z7;
                        sessionProjection17.bootWaitSeconds = jRemainingBootWait5;
                        sessionProjection17.preservationReviewPending = z8;
                        sessionProjection17.packageReady = z34;
                        sessionProjection17.wipeAccepted = z33;
                        sessionProjection17.receipt = sessionReceipt2;
                        sessionProjection17.vivoPostFixRetryable = z21;
                        sessionProjection17.canRun = z16;
                        sessionProjection17.interruptedRoot = z11;
                        sessionProjection17.romAllowsUpdate = z316;
                        sessionProjection17.canUpdateApp = z17;
                        sessionProjection17.rescueEditable = z15;
                        sessionProjection17.workerAccessRecovery = z18;
                        sessionProjection17.workerBlocked = z4;
                        sessionProjection17.isCommittedForRebootScreen = z25;
                        sessionProjection17.canReboot = z19;
                        VarHandle.storeStoreFence();
                        return sessionProjection17;
                    }
                    z15 = z14;
                    z16 = z9;
                    z17 = z13;
                    z18 = false;
                    if (z25) {
                        z19 = false;
                    } else {
                        z19 = false;
                    }
                    ErrorCode$EnumUnboxingLocalUtility.m(str14, str2, str3);
                    SessionProjection sessionProjection18 = new SessionProjection();
                    sessionProjection18.disk = sessionDiskSnapshot;
                    sessionProjection18.sourceSlot = str14;
                    sessionProjection18.targetSlot = str2;
                    sessionProjection18.targetFingerprint = str3;
                    sessionProjection18.completionBoot = completionBootVivoCnCameraCompletionBoot;
                    sessionProjection18.rebootPending = z;
                    sessionProjection18.keepPostbootPending = z2;
                    sessionProjection18.canReplace = z6;
                    sessionProjection18.supported = z7;
                    sessionProjection18.bootWaitSeconds = jRemainingBootWait5;
                    sessionProjection18.preservationReviewPending = z8;
                    sessionProjection18.packageReady = z34;
                    sessionProjection18.wipeAccepted = z33;
                    sessionProjection18.receipt = sessionReceipt2;
                    sessionProjection18.vivoPostFixRetryable = z21;
                    sessionProjection18.canRun = z16;
                    sessionProjection18.interruptedRoot = z11;
                    sessionProjection18.romAllowsUpdate = z316;
                    sessionProjection18.canUpdateApp = z17;
                    sessionProjection18.rescueEditable = z15;
                    sessionProjection18.workerAccessRecovery = z18;
                    sessionProjection18.workerBlocked = z4;
                    sessionProjection18.isCommittedForRebootScreen = z25;
                    sessionProjection18.canReboot = z19;
                    VarHandle.storeStoreFence();
                    return sessionProjection18;
                }
                str5 = str7;
                z8 = false;
                if (sessionDiskSnapshot.engineResume.getSupportOnly()) {
                    access = access2;
                    z9 = false;
                } else {
                    access = access2;
                    z9 = false;
                }
                if (z24) {
                    z10 = false;
                } else if (!z23) {
                    if (z26) {
                    }
                    z10 = true;
                } else {
                    z10 = sessionDiskSnapshot.currentJobHasActiveMarkersWhenNotDone;
                }
                if (sessionDiskSnapshot.interruptedRootMarker) {
                    z11 = false;
                } else {
                    z11 = false;
                }
                if (sessionLiveState.operationBusy) {
                    z12 = false;
                } else {
                    z12 = false;
                }
                boolean z317 = z12;
                if (z2) {
                    z13 = false;
                } else {
                    z13 = false;
                }
                if (romProfile.getBootSetupRequired()) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                if (!z22) {
                    z15 = z14;
                    z17 = z13;
                    z16 = z9;
                    if (!ArraysKt.toSet(new Access[]{Access.Active, Access.None, Access.Pending, Access.Expired}).contains(access)) {
                    }
                    if (z25) {
                        z19 = false;
                    } else {
                        z19 = false;
                    }
                    ErrorCode$EnumUnboxingLocalUtility.m(str14, str2, str3);
                    SessionProjection sessionProjection19 = new SessionProjection();
                    sessionProjection19.disk = sessionDiskSnapshot;
                    sessionProjection19.sourceSlot = str14;
                    sessionProjection19.targetSlot = str2;
                    sessionProjection19.targetFingerprint = str3;
                    sessionProjection19.completionBoot = completionBootVivoCnCameraCompletionBoot;
                    sessionProjection19.rebootPending = z;
                    sessionProjection19.keepPostbootPending = z2;
                    sessionProjection19.canReplace = z6;
                    sessionProjection19.supported = z7;
                    sessionProjection19.bootWaitSeconds = jRemainingBootWait5;
                    sessionProjection19.preservationReviewPending = z8;
                    sessionProjection19.packageReady = z34;
                    sessionProjection19.wipeAccepted = z33;
                    sessionProjection19.receipt = sessionReceipt2;
                    sessionProjection19.vivoPostFixRetryable = z21;
                    sessionProjection19.canRun = z16;
                    sessionProjection19.interruptedRoot = z11;
                    sessionProjection19.romAllowsUpdate = z317;
                    sessionProjection19.canUpdateApp = z17;
                    sessionProjection19.rescueEditable = z15;
                    sessionProjection19.workerAccessRecovery = z18;
                    sessionProjection19.workerBlocked = z4;
                    sessionProjection19.isCommittedForRebootScreen = z25;
                    sessionProjection19.canReboot = z19;
                    VarHandle.storeStoreFence();
                    return sessionProjection19;
                }
                z15 = z14;
                z16 = z9;
                z17 = z13;
                z18 = false;
                if (z25) {
                    z19 = false;
                } else {
                    z19 = false;
                }
                ErrorCode$EnumUnboxingLocalUtility.m(str14, str2, str3);
                SessionProjection sessionProjection110 = new SessionProjection();
                sessionProjection110.disk = sessionDiskSnapshot;
                sessionProjection110.sourceSlot = str14;
                sessionProjection110.targetSlot = str2;
                sessionProjection110.targetFingerprint = str3;
                sessionProjection110.completionBoot = completionBootVivoCnCameraCompletionBoot;
                sessionProjection110.rebootPending = z;
                sessionProjection110.keepPostbootPending = z2;
                sessionProjection110.canReplace = z6;
                sessionProjection110.supported = z7;
                sessionProjection110.bootWaitSeconds = jRemainingBootWait5;
                sessionProjection110.preservationReviewPending = z8;
                sessionProjection110.packageReady = z34;
                sessionProjection110.wipeAccepted = z33;
                sessionProjection110.receipt = sessionReceipt2;
                sessionProjection110.vivoPostFixRetryable = z21;
                sessionProjection110.canRun = z16;
                sessionProjection110.interruptedRoot = z11;
                sessionProjection110.romAllowsUpdate = z317;
                sessionProjection110.canUpdateApp = z17;
                sessionProjection110.rescueEditable = z15;
                sessionProjection110.workerAccessRecovery = z18;
                sessionProjection110.workerBlocked = z4;
                sessionProjection110.isCommittedForRebootScreen = z25;
                sessionProjection110.canReboot = z19;
                VarHandle.storeStoreFence();
                return sessionProjection110;
            }
            workerObservation2 = workerObservation;
            z4 = true;
            if (z30) {
                z5 = false;
            } else {
                z5 = false;
            }
            if (z2) {
                z6 = false;
            } else {
                z6 = false;
            }
            if (z27) {
                z6 = z6;
                z25 = z25;
                z4 = z4;
                str4 = str15;
                z7 = false;
            } else {
                z6 = z6;
                z25 = z25;
                z4 = z4;
                str4 = str15;
                z7 = false;
            }
            long jRemainingBootWait6 = DeviceKt.remainingBootWait(j2, romProfile, sessionDiskSnapshot.pinnedMinUptimeSeconds);
            pair = sessionLiveState.preservationPrepared;
            if (pair != null) {
                str6 = (String) pair.first;
                String str29 = (String) pair.second;
                str5 = str7;
                if (!Intrinsics.areEqual(str6, str5)) {
                }
                if (sessionDiskSnapshot.engineResume.getSupportOnly()) {
                    access = access2;
                    z9 = false;
                } else {
                    access = access2;
                    z9 = false;
                }
                if (z24) {
                    z10 = false;
                } else if (!z23) {
                    if (z26) {
                    }
                    z10 = true;
                } else {
                    z10 = sessionDiskSnapshot.currentJobHasActiveMarkersWhenNotDone;
                }
                if (sessionDiskSnapshot.interruptedRootMarker) {
                    z11 = false;
                } else {
                    z11 = false;
                }
                if (sessionLiveState.operationBusy) {
                    z12 = false;
                } else {
                    z12 = false;
                }
                boolean z318 = z12;
                if (z2) {
                    z13 = false;
                } else {
                    z13 = false;
                }
                if (romProfile.getBootSetupRequired()) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                if (!z22) {
                    z15 = z14;
                    z17 = z13;
                    z16 = z9;
                    if (!ArraysKt.toSet(new Access[]{Access.Active, Access.None, Access.Pending, Access.Expired}).contains(access)) {
                    }
                    if (z25) {
                        z19 = false;
                    } else {
                        z19 = false;
                    }
                    ErrorCode$EnumUnboxingLocalUtility.m(str14, str2, str3);
                    SessionProjection sessionProjection111 = new SessionProjection();
                    sessionProjection111.disk = sessionDiskSnapshot;
                    sessionProjection111.sourceSlot = str14;
                    sessionProjection111.targetSlot = str2;
                    sessionProjection111.targetFingerprint = str3;
                    sessionProjection111.completionBoot = completionBootVivoCnCameraCompletionBoot;
                    sessionProjection111.rebootPending = z;
                    sessionProjection111.keepPostbootPending = z2;
                    sessionProjection111.canReplace = z6;
                    sessionProjection111.supported = z7;
                    sessionProjection111.bootWaitSeconds = jRemainingBootWait6;
                    sessionProjection111.preservationReviewPending = z8;
                    sessionProjection111.packageReady = z34;
                    sessionProjection111.wipeAccepted = z33;
                    sessionProjection111.receipt = sessionReceipt2;
                    sessionProjection111.vivoPostFixRetryable = z21;
                    sessionProjection111.canRun = z16;
                    sessionProjection111.interruptedRoot = z11;
                    sessionProjection111.romAllowsUpdate = z318;
                    sessionProjection111.canUpdateApp = z17;
                    sessionProjection111.rescueEditable = z15;
                    sessionProjection111.workerAccessRecovery = z18;
                    sessionProjection111.workerBlocked = z4;
                    sessionProjection111.isCommittedForRebootScreen = z25;
                    sessionProjection111.canReboot = z19;
                    VarHandle.storeStoreFence();
                    return sessionProjection111;
                }
                z15 = z14;
                z16 = z9;
                z17 = z13;
                z18 = false;
                if (z25) {
                    z19 = false;
                } else {
                    z19 = false;
                }
                ErrorCode$EnumUnboxingLocalUtility.m(str14, str2, str3);
                SessionProjection sessionProjection112 = new SessionProjection();
                sessionProjection112.disk = sessionDiskSnapshot;
                sessionProjection112.sourceSlot = str14;
                sessionProjection112.targetSlot = str2;
                sessionProjection112.targetFingerprint = str3;
                sessionProjection112.completionBoot = completionBootVivoCnCameraCompletionBoot;
                sessionProjection112.rebootPending = z;
                sessionProjection112.keepPostbootPending = z2;
                sessionProjection112.canReplace = z6;
                sessionProjection112.supported = z7;
                sessionProjection112.bootWaitSeconds = jRemainingBootWait6;
                sessionProjection112.preservationReviewPending = z8;
                sessionProjection112.packageReady = z34;
                sessionProjection112.wipeAccepted = z33;
                sessionProjection112.receipt = sessionReceipt2;
                sessionProjection112.vivoPostFixRetryable = z21;
                sessionProjection112.canRun = z16;
                sessionProjection112.interruptedRoot = z11;
                sessionProjection112.romAllowsUpdate = z318;
                sessionProjection112.canUpdateApp = z17;
                sessionProjection112.rescueEditable = z15;
                sessionProjection112.workerAccessRecovery = z18;
                sessionProjection112.workerBlocked = z4;
                sessionProjection112.isCommittedForRebootScreen = z25;
                sessionProjection112.canReboot = z19;
                VarHandle.storeStoreFence();
                return sessionProjection112;
            }
            str5 = str7;
            z8 = false;
            if (sessionDiskSnapshot.engineResume.getSupportOnly()) {
                access = access2;
                z9 = false;
            } else {
                access = access2;
                z9 = false;
            }
            if (z24) {
                z10 = false;
            } else if (!z23) {
                if (z26) {
                }
                z10 = true;
            } else {
                z10 = sessionDiskSnapshot.currentJobHasActiveMarkersWhenNotDone;
            }
            if (sessionDiskSnapshot.interruptedRootMarker) {
                z11 = false;
            } else {
                z11 = false;
            }
            if (sessionLiveState.operationBusy) {
                z12 = false;
            } else {
                z12 = false;
            }
            boolean z319 = z12;
            if (z2) {
                z13 = false;
            } else {
                z13 = false;
            }
            if (romProfile.getBootSetupRequired()) {
                z14 = false;
            } else {
                z14 = false;
            }
            if (!z22) {
                z15 = z14;
                z17 = z13;
                z16 = z9;
                if (!ArraysKt.toSet(new Access[]{Access.Active, Access.None, Access.Pending, Access.Expired}).contains(access)) {
                }
                if (z25) {
                    z19 = false;
                } else {
                    z19 = false;
                }
                ErrorCode$EnumUnboxingLocalUtility.m(str14, str2, str3);
                SessionProjection sessionProjection113 = new SessionProjection();
                sessionProjection113.disk = sessionDiskSnapshot;
                sessionProjection113.sourceSlot = str14;
                sessionProjection113.targetSlot = str2;
                sessionProjection113.targetFingerprint = str3;
                sessionProjection113.completionBoot = completionBootVivoCnCameraCompletionBoot;
                sessionProjection113.rebootPending = z;
                sessionProjection113.keepPostbootPending = z2;
                sessionProjection113.canReplace = z6;
                sessionProjection113.supported = z7;
                sessionProjection113.bootWaitSeconds = jRemainingBootWait6;
                sessionProjection113.preservationReviewPending = z8;
                sessionProjection113.packageReady = z34;
                sessionProjection113.wipeAccepted = z33;
                sessionProjection113.receipt = sessionReceipt2;
                sessionProjection113.vivoPostFixRetryable = z21;
                sessionProjection113.canRun = z16;
                sessionProjection113.interruptedRoot = z11;
                sessionProjection113.romAllowsUpdate = z319;
                sessionProjection113.canUpdateApp = z17;
                sessionProjection113.rescueEditable = z15;
                sessionProjection113.workerAccessRecovery = z18;
                sessionProjection113.workerBlocked = z4;
                sessionProjection113.isCommittedForRebootScreen = z25;
                sessionProjection113.canReboot = z19;
                VarHandle.storeStoreFence();
                return sessionProjection113;
            }
            z15 = z14;
            z16 = z9;
            z17 = z13;
            z18 = false;
            if (z25) {
                z19 = false;
            } else {
                z19 = false;
            }
            ErrorCode$EnumUnboxingLocalUtility.m(str14, str2, str3);
            SessionProjection sessionProjection114 = new SessionProjection();
            sessionProjection114.disk = sessionDiskSnapshot;
            sessionProjection114.sourceSlot = str14;
            sessionProjection114.targetSlot = str2;
            sessionProjection114.targetFingerprint = str3;
            sessionProjection114.completionBoot = completionBootVivoCnCameraCompletionBoot;
            sessionProjection114.rebootPending = z;
            sessionProjection114.keepPostbootPending = z2;
            sessionProjection114.canReplace = z6;
            sessionProjection114.supported = z7;
            sessionProjection114.bootWaitSeconds = jRemainingBootWait6;
            sessionProjection114.preservationReviewPending = z8;
            sessionProjection114.packageReady = z34;
            sessionProjection114.wipeAccepted = z33;
            sessionProjection114.receipt = sessionReceipt2;
            sessionProjection114.vivoPostFixRetryable = z21;
            sessionProjection114.canRun = z16;
            sessionProjection114.interruptedRoot = z11;
            sessionProjection114.romAllowsUpdate = z319;
            sessionProjection114.canUpdateApp = z17;
            sessionProjection114.rescueEditable = z15;
            sessionProjection114.workerAccessRecovery = z18;
            sessionProjection114.workerBlocked = z4;
            sessionProjection114.isCommittedForRebootScreen = z25;
            sessionProjection114.canReboot = z19;
            VarHandle.storeStoreFence();
            return sessionProjection114;
        }
        workerObservation2 = workerObservation;
        z4 = false;
        if (z30) {
            z5 = false;
        } else {
            z5 = false;
        }
        if (z2) {
            z6 = false;
        } else {
            z6 = false;
        }
        if (z27) {
            z6 = z6;
            z25 = z25;
            z4 = z4;
            str4 = str15;
            z7 = false;
        } else {
            z6 = z6;
            z25 = z25;
            z4 = z4;
            str4 = str15;
            z7 = false;
        }
        long jRemainingBootWait7 = DeviceKt.remainingBootWait(j2, romProfile, sessionDiskSnapshot.pinnedMinUptimeSeconds);
        pair = sessionLiveState.preservationPrepared;
        if (pair != null) {
            str6 = (String) pair.first;
            String str210 = (String) pair.second;
            str5 = str7;
            if (!Intrinsics.areEqual(str6, str5)) {
            }
            if (sessionDiskSnapshot.engineResume.getSupportOnly()) {
                access = access2;
                z9 = false;
            } else {
                access = access2;
                z9 = false;
            }
            if (z24) {
                z10 = false;
            } else if (!z23) {
                if (z26) {
                }
                z10 = true;
            } else {
                z10 = sessionDiskSnapshot.currentJobHasActiveMarkersWhenNotDone;
            }
            if (sessionDiskSnapshot.interruptedRootMarker) {
                z11 = false;
            } else {
                z11 = false;
            }
            if (sessionLiveState.operationBusy) {
                z12 = false;
            } else {
                z12 = false;
            }
            boolean z3110 = z12;
            if (z2) {
                z13 = false;
            } else {
                z13 = false;
            }
            if (romProfile.getBootSetupRequired()) {
                z14 = false;
            } else {
                z14 = false;
            }
            if (!z22) {
                z15 = z14;
                z17 = z13;
                z16 = z9;
                if (!ArraysKt.toSet(new Access[]{Access.Active, Access.None, Access.Pending, Access.Expired}).contains(access)) {
                }
                if (z25) {
                    z19 = false;
                } else {
                    z19 = false;
                }
                ErrorCode$EnumUnboxingLocalUtility.m(str14, str2, str3);
                SessionProjection sessionProjection115 = new SessionProjection();
                sessionProjection115.disk = sessionDiskSnapshot;
                sessionProjection115.sourceSlot = str14;
                sessionProjection115.targetSlot = str2;
                sessionProjection115.targetFingerprint = str3;
                sessionProjection115.completionBoot = completionBootVivoCnCameraCompletionBoot;
                sessionProjection115.rebootPending = z;
                sessionProjection115.keepPostbootPending = z2;
                sessionProjection115.canReplace = z6;
                sessionProjection115.supported = z7;
                sessionProjection115.bootWaitSeconds = jRemainingBootWait7;
                sessionProjection115.preservationReviewPending = z8;
                sessionProjection115.packageReady = z34;
                sessionProjection115.wipeAccepted = z33;
                sessionProjection115.receipt = sessionReceipt2;
                sessionProjection115.vivoPostFixRetryable = z21;
                sessionProjection115.canRun = z16;
                sessionProjection115.interruptedRoot = z11;
                sessionProjection115.romAllowsUpdate = z3110;
                sessionProjection115.canUpdateApp = z17;
                sessionProjection115.rescueEditable = z15;
                sessionProjection115.workerAccessRecovery = z18;
                sessionProjection115.workerBlocked = z4;
                sessionProjection115.isCommittedForRebootScreen = z25;
                sessionProjection115.canReboot = z19;
                VarHandle.storeStoreFence();
                return sessionProjection115;
            }
            z15 = z14;
            z16 = z9;
            z17 = z13;
            z18 = false;
            if (z25) {
                z19 = false;
            } else {
                z19 = false;
            }
            ErrorCode$EnumUnboxingLocalUtility.m(str14, str2, str3);
            SessionProjection sessionProjection116 = new SessionProjection();
            sessionProjection116.disk = sessionDiskSnapshot;
            sessionProjection116.sourceSlot = str14;
            sessionProjection116.targetSlot = str2;
            sessionProjection116.targetFingerprint = str3;
            sessionProjection116.completionBoot = completionBootVivoCnCameraCompletionBoot;
            sessionProjection116.rebootPending = z;
            sessionProjection116.keepPostbootPending = z2;
            sessionProjection116.canReplace = z6;
            sessionProjection116.supported = z7;
            sessionProjection116.bootWaitSeconds = jRemainingBootWait7;
            sessionProjection116.preservationReviewPending = z8;
            sessionProjection116.packageReady = z34;
            sessionProjection116.wipeAccepted = z33;
            sessionProjection116.receipt = sessionReceipt2;
            sessionProjection116.vivoPostFixRetryable = z21;
            sessionProjection116.canRun = z16;
            sessionProjection116.interruptedRoot = z11;
            sessionProjection116.romAllowsUpdate = z3110;
            sessionProjection116.canUpdateApp = z17;
            sessionProjection116.rescueEditable = z15;
            sessionProjection116.workerAccessRecovery = z18;
            sessionProjection116.workerBlocked = z4;
            sessionProjection116.isCommittedForRebootScreen = z25;
            sessionProjection116.canReboot = z19;
            VarHandle.storeStoreFence();
            return sessionProjection116;
        }
        str5 = str7;
        z8 = false;
        if (sessionDiskSnapshot.engineResume.getSupportOnly()) {
            access = access2;
            z9 = false;
        } else {
            access = access2;
            z9 = false;
        }
        if (z24) {
            z10 = false;
        } else if (!z23) {
            if (z26) {
            }
            z10 = true;
        } else {
            z10 = sessionDiskSnapshot.currentJobHasActiveMarkersWhenNotDone;
        }
        if (sessionDiskSnapshot.interruptedRootMarker) {
            z11 = false;
        } else {
            z11 = false;
        }
        if (sessionLiveState.operationBusy) {
            z12 = false;
        } else {
            z12 = false;
        }
        boolean z3111 = z12;
        if (z2) {
            z13 = false;
        } else {
            z13 = false;
        }
        if (romProfile.getBootSetupRequired()) {
            z14 = false;
        } else {
            z14 = false;
        }
        if (!z22) {
            z15 = z14;
            z17 = z13;
            z16 = z9;
            if (!ArraysKt.toSet(new Access[]{Access.Active, Access.None, Access.Pending, Access.Expired}).contains(access)) {
            }
            if (z25) {
                z19 = false;
            } else {
                z19 = false;
            }
            ErrorCode$EnumUnboxingLocalUtility.m(str14, str2, str3);
            SessionProjection sessionProjection117 = new SessionProjection();
            sessionProjection117.disk = sessionDiskSnapshot;
            sessionProjection117.sourceSlot = str14;
            sessionProjection117.targetSlot = str2;
            sessionProjection117.targetFingerprint = str3;
            sessionProjection117.completionBoot = completionBootVivoCnCameraCompletionBoot;
            sessionProjection117.rebootPending = z;
            sessionProjection117.keepPostbootPending = z2;
            sessionProjection117.canReplace = z6;
            sessionProjection117.supported = z7;
            sessionProjection117.bootWaitSeconds = jRemainingBootWait7;
            sessionProjection117.preservationReviewPending = z8;
            sessionProjection117.packageReady = z34;
            sessionProjection117.wipeAccepted = z33;
            sessionProjection117.receipt = sessionReceipt2;
            sessionProjection117.vivoPostFixRetryable = z21;
            sessionProjection117.canRun = z16;
            sessionProjection117.interruptedRoot = z11;
            sessionProjection117.romAllowsUpdate = z3111;
            sessionProjection117.canUpdateApp = z17;
            sessionProjection117.rescueEditable = z15;
            sessionProjection117.workerAccessRecovery = z18;
            sessionProjection117.workerBlocked = z4;
            sessionProjection117.isCommittedForRebootScreen = z25;
            sessionProjection117.canReboot = z19;
            VarHandle.storeStoreFence();
            return sessionProjection117;
        }
        z15 = z14;
        z16 = z9;
        z17 = z13;
        z18 = false;
        if (z25) {
            z19 = false;
        } else {
            z19 = false;
        }
        ErrorCode$EnumUnboxingLocalUtility.m(str14, str2, str3);
        SessionProjection sessionProjection118 = new SessionProjection();
        sessionProjection118.disk = sessionDiskSnapshot;
        sessionProjection118.sourceSlot = str14;
        sessionProjection118.targetSlot = str2;
        sessionProjection118.targetFingerprint = str3;
        sessionProjection118.completionBoot = completionBootVivoCnCameraCompletionBoot;
        sessionProjection118.rebootPending = z;
        sessionProjection118.keepPostbootPending = z2;
        sessionProjection118.canReplace = z6;
        sessionProjection118.supported = z7;
        sessionProjection118.bootWaitSeconds = jRemainingBootWait7;
        sessionProjection118.preservationReviewPending = z8;
        sessionProjection118.packageReady = z34;
        sessionProjection118.wipeAccepted = z33;
        sessionProjection118.receipt = sessionReceipt2;
        sessionProjection118.vivoPostFixRetryable = z21;
        sessionProjection118.canRun = z16;
        sessionProjection118.interruptedRoot = z11;
        sessionProjection118.romAllowsUpdate = z3111;
        sessionProjection118.canUpdateApp = z17;
        sessionProjection118.rescueEditable = z15;
        sessionProjection118.workerAccessRecovery = z18;
        sessionProjection118.workerBlocked = z4;
        sessionProjection118.isCommittedForRebootScreen = z25;
        sessionProjection118.canReboot = z19;
        VarHandle.storeStoreFence();
        return sessionProjection118;
    }

    public final void appendEntry(FileCursor fileCursor, ParsedLogEntry parsedLogEntry, boolean z) {
        if (z) {
            fileCursor.tentativeEntries.add(parsedLogEntry);
            return;
        }
        ArrayDeque arrayDeque = parsedLogEntry.line.advanced ? fileCursor.committedTechnical : fileCursor.committedSimple;
        arrayDeque.addLast(parsedLogEntry);
        while (arrayDeque.size > 250) {
            arrayDeque.removeFirst();
        }
    }

    public final void ingestAppLines(List list, FileCursor fileCursor, boolean z, boolean z2) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                JSONObject jSONObject = new JSONObject((String) it.next());
                long j = jSONObject.getLong("time");
                String string = jSONObject.getString("message");
                boolean z3 = jSONObject.getBoolean("advanced");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("uiText");
                UiText uiText = jSONObjectOptJSONObject != null ? (UiText) this.uiTextDecoder.invoke(jSONObjectOptJSONObject) : null;
                string.getClass();
                ingestMessage(j, string, z3, uiText, false, fileCursor, z, z2);
            } catch (Throwable th) {
                ResultKt.createFailure(th);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0045  */
    public final void ingestMessage(long j, String str, boolean z, UiText uiText, boolean z2, FileCursor fileCursor, boolean z3, boolean z4) {
        long jLongValue;
        boolean z5;
        boolean z6 = true;
        Iterator it = new FilteringSequence(StringsKt.lineSequence(str), true, new RootLog$$ExternalSyntheticLambda0((byte) 8)).iterator();
        while (true) {
            FilteringSequence.AnonymousClass1 anonymousClass1 = (FilteringSequence.AnonymousClass1) it;
            if (!anonymousClass1.hasNext()) {
                return;
            }
            String str2 = (String) anonymousClass1.next();
            CoreEvent coreEvent = DpKt.parse(str2);
            if (coreEvent != null) {
                long j2 = coreEvent.time;
                Long lValueOf = Long.valueOf(j2);
                if (j2 <= 0) {
                    lValueOf = null;
                }
                if (lValueOf != null) {
                    jLongValue = lValueOf.longValue();
                } else {
                    jLongValue = j;
                }
            } else {
                jLongValue = j;
            }
            String str3 = jLongValue > 0 ? this.clockFormatter.format(Instant.ofEpochMilli(jLongValue)) : "—";
            if (coreEvent != null) {
                String str4 = coreEvent.image;
                String str5 = coreEvent.phase;
                int i = coreEvent.pid;
                if (z2 && !z4) {
                    int i2 = fileCursor.workerPid;
                    Set set = fileCursor.mappedImages;
                    if (i != i2) {
                        set.clear();
                        fileCursor.workerPid = i;
                    }
                    if (Intrinsics.areEqual(str5, "resume_verified")) {
                        set.add(str4);
                    }
                }
                String str6 = str5 + ":" + str4;
                if (!str6.equals(fileCursor.lastEventKey)) {
                    UiText uiTextDisplaySummary = coreEvent.displaySummary(z3, false, false);
                    str3.getClass();
                    if (!coreEvent.getDetail().isEmpty()) {
                        uiTextDisplaySummary = UiTextKt.text(R.string.event_log, uiTextDisplaySummary, coreEvent.getDetail());
                    }
                    LogLine logLine = new LogLine(str3, uiTextDisplaySummary, false);
                    ParsedLogEntry parsedLogEntry = new ParsedLogEntry();
                    parsedLogEntry.timestamp = jLongValue;
                    parsedLogEntry.line = logLine;
                    VarHandle.storeStoreFence();
                    appendEntry(fileCursor, parsedLogEntry, z4);
                    if (!z4) {
                        fileCursor.lastEventKey = str6;
                    }
                }
                str3.getClass();
                z5 = true;
                LogLine logLine2 = new LogLine(str3, new UiText(0, (List) null, str2, 11), true);
                ParsedLogEntry parsedLogEntry2 = new ParsedLogEntry();
                parsedLogEntry2.timestamp = jLongValue;
                parsedLogEntry2.line = logLine2;
                VarHandle.storeStoreFence();
                appendEntry(fileCursor, parsedLogEntry2, z4);
            } else {
                z5 = z6;
                str3.getClass();
                LogLine logLine3 = new LogLine(str3, uiText == null ? new UiText(0, (List) null, str2, 11) : uiText, (z || uiText == null) ? z5 : false);
                ParsedLogEntry parsedLogEntry3 = new ParsedLogEntry();
                parsedLogEntry3.timestamp = jLongValue;
                parsedLogEntry3.line = logLine3;
                VarHandle.storeStoreFence();
                appendEntry(fileCursor, parsedLogEntry3, z4);
            }
            z6 = z5;
        }
    }

    public final boolean isPackageReady(File file, RomProfile romProfile, boolean z) {
        file.getClass();
        romProfile.getClass();
        File file2 = new File(file, "engine-package.json");
        File file3 = new File(file, "package.ok");
        File file4 = romProfile.isVivo() ? null : new File(file, "payload.bin");
        String absolutePath = file.getAbsolutePath();
        absolutePath.getClass();
        long jLastModified = file2.isFile() ? file2.lastModified() : -1L;
        long length = file2.isFile() ? file2.length() : -1L;
        long jLastModified2 = file3.isFile() ? file3.lastModified() : -1L;
        long length2 = file3.isFile() ? file3.length() : -1L;
        String str = romProfile.hash;
        RuntimePackage runtimePackage = romProfile.runtime;
        String str2 = runtimePackage != null ? runtimePackage.packageHash : null;
        if (str2 == null) {
            str2 = "";
        }
        long length3 = (file4 == null || !file4.isFile()) ? -1L : file4.length();
        str.getClass();
        PackageReadyCacheKey packageReadyCacheKey = new PackageReadyCacheKey();
        packageReadyCacheKey.jobPath = absolutePath;
        packageReadyCacheKey.engineLastMod = jLastModified;
        packageReadyCacheKey.engineLength = length;
        packageReadyCacheKey.packageOkLastMod = jLastModified2;
        packageReadyCacheKey.packageOkLength = length2;
        packageReadyCacheKey.profileHash = str;
        packageReadyCacheKey.runtimePackageHash = str2;
        packageReadyCacheKey.payloadLength = length3;
        VarHandle.storeStoreFence();
        if (!romProfile.isVivo()) {
            synchronized (this.cacheLock) {
                Pair pair = this.cachedPackageReady;
                if (pair != null) {
                    Pair pair2 = Intrinsics.areEqual(pair.first, packageReadyCacheKey) ? pair : null;
                    if (pair2 != null) {
                        return ((Boolean) pair2.second).booleanValue();
                    }
                }
            }
        }
        boolean zPackageReady = jobStore(romProfile).packageReady(file, z);
        if (romProfile.isVivo()) {
            return zPackageReady;
        }
        synchronized (this.cacheLock) {
            this.cachedPackageReady = new Pair(packageReadyCacheKey, Boolean.valueOf(zPackageReady));
        }
        return zPackageReady;
    }

    public final JobStore jobStore(RomProfile romProfile) {
        JobStore jobStore;
        romProfile.getClass();
        String str = romProfile.hash;
        RuntimePackage runtimePackage = romProfile.runtime;
        String str2 = runtimePackage != null ? runtimePackage.packageHash : null;
        if (str2 == null) {
            str2 = "";
        }
        UeCatalog.LiteRuntime liteRuntime = romProfile.ueLite;
        long j = liteRuntime != null ? liteRuntime.revision : -1L;
        str.getClass();
        StoreCacheKey storeCacheKey = new StoreCacheKey();
        storeCacheKey.profileHash = str;
        storeCacheKey.runtimePackageHash = str2;
        storeCacheKey.liteRevision = j;
        VarHandle.storeStoreFence();
        synchronized (this.cacheLock) {
            if (Intrinsics.areEqual(this.cachedStoreKey, storeCacheKey) && (jobStore = this.cachedStore) != null) {
                return jobStore;
            }
            JobStore jobStore2 = new JobStore(romProfile, this.jobsRoot);
            this.cachedStoreKey = storeCacheKey;
            this.cachedStore = jobStore2;
            return jobStore2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object readDiskSnapshot(SessionDiskRequest sessionDiskRequest, ContinuationImpl continuationImpl) {
        AnonymousClass1 anonymousClass1;
        MutexImpl mutexImpl;
        if (continuationImpl instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuationImpl;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuationImpl);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuationImpl);
        }
        Object obj = anonymousClass1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            mutexImpl = this.storeMutex;
            anonymousClass1.L$0 = sessionDiskRequest;
            anonymousClass1.L$1 = mutexImpl;
            anonymousClass1.label = 1;
            if (mutexImpl.lock(anonymousClass1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            MutexImpl mutexImpl2 = anonymousClass1.L$1;
            SessionDiskRequest sessionDiskRequest2 = anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            mutexImpl = mutexImpl2;
            sessionDiskRequest = sessionDiskRequest2;
        }
        try {
            return readDiskSnapshotSync(sessionDiskRequest);
        } finally {
            mutexImpl.unlock(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:103:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:109:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:115:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:118:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:119:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:122:0x0207  */
    /* JADX WARN: Code duplicated, block: B:123:0x020f  */
    /* JADX WARN: Code duplicated, block: B:126:0x0219 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:127:0x021b  */
    /* JADX WARN: Code duplicated, block: B:128:0x021e  */
    /* JADX WARN: Code duplicated, block: B:129:0x0221  */
    /* JADX WARN: Code duplicated, block: B:132:0x0227  */
    /* JADX WARN: Code duplicated, block: B:134:0x0233  */
    /* JADX WARN: Code duplicated, block: B:135:0x023c  */
    /* JADX WARN: Code duplicated, block: B:138:0x0245  */
    /* JADX WARN: Code duplicated, block: B:140:0x024b  */
    /* JADX WARN: Code duplicated, block: B:143:0x026f  */
    /* JADX WARN: Code duplicated, block: B:145:0x0277  */
    /* JADX WARN: Code duplicated, block: B:149:0x0293  */
    /* JADX WARN: Code duplicated, block: B:153:0x02ac A[PHI: r0 r6 r53 r71
      0x02ac: PHI (r0v115 com.xuannguyen.cmtoppo.core.DiskEntryMeta) = (r0v14 com.xuannguyen.cmtoppo.core.DiskEntryMeta), (r0v120 com.xuannguyen.cmtoppo.core.DiskEntryMeta) binds: [B:156:0x02c6, B:152:0x02aa] A[DONT_GENERATE, DONT_INLINE]
      0x02ac: PHI (r6v28 int) = (r6v7 int), (r6v30 int) binds: [B:156:0x02c6, B:152:0x02aa] A[DONT_GENERATE, DONT_INLINE]
      0x02ac: PHI (r53v2 com.xuannguyen.cmtoppo.core.CleanRecovery) = (r53v0 com.xuannguyen.cmtoppo.core.CleanRecovery), (r53v3 com.xuannguyen.cmtoppo.core.CleanRecovery) binds: [B:156:0x02c6, B:152:0x02aa] A[DONT_GENERATE, DONT_INLINE]
      0x02ac: PHI (r71v2 java.lang.String) = (r71v0 java.lang.String), (r71v3 java.lang.String) binds: [B:156:0x02c6, B:152:0x02aa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:155:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:159:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:15:0x0042  */
    /* JADX WARN: Code duplicated, block: B:161:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:164:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:182:0x0361  */
    /* JADX WARN: Code duplicated, block: B:185:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:189:0x03b9 A[Catch: all -> 0x03f1, TRY_ENTER, TryCatch #0 {all -> 0x03f1, blocks: (B:186:0x03a9, B:189:0x03b9, B:193:0x03c7, B:195:0x03e0, B:200:0x03ec, B:203:0x03f3, B:204:0x03f8, B:205:0x03f9, B:206:0x03fe, B:207:0x03ff, B:208:0x0404), top: B:354:0x03a9 }] */
    /* JADX WARN: Code duplicated, block: B:191:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:195:0x03e0 A[Catch: all -> 0x03f1, TryCatch #0 {all -> 0x03f1, blocks: (B:186:0x03a9, B:189:0x03b9, B:193:0x03c7, B:195:0x03e0, B:200:0x03ec, B:203:0x03f3, B:204:0x03f8, B:205:0x03f9, B:206:0x03fe, B:207:0x03ff, B:208:0x0404), top: B:354:0x03a9 }] */
    /* JADX WARN: Code duplicated, block: B:197:0x03e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:198:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:199:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:203:0x03f3 A[Catch: all -> 0x03f1, TryCatch #0 {all -> 0x03f1, blocks: (B:186:0x03a9, B:189:0x03b9, B:193:0x03c7, B:195:0x03e0, B:200:0x03ec, B:203:0x03f3, B:204:0x03f8, B:205:0x03f9, B:206:0x03fe, B:207:0x03ff, B:208:0x0404), top: B:354:0x03a9 }] */
    /* JADX WARN: Code duplicated, block: B:205:0x03f9 A[Catch: all -> 0x03f1, TryCatch #0 {all -> 0x03f1, blocks: (B:186:0x03a9, B:189:0x03b9, B:193:0x03c7, B:195:0x03e0, B:200:0x03ec, B:203:0x03f3, B:204:0x03f8, B:205:0x03f9, B:206:0x03fe, B:207:0x03ff, B:208:0x0404), top: B:354:0x03a9 }] */
    /* JADX WARN: Code duplicated, block: B:212:0x040f  */
    /* JADX WARN: Code duplicated, block: B:216:0x0420  */
    /* JADX WARN: Code duplicated, block: B:219:0x0429  */
    /* JADX WARN: Code duplicated, block: B:221:0x042d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:222:0x042f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:228:0x043e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:230:0x0443  */
    /* JADX WARN: Code duplicated, block: B:233:0x044b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:238:0x0458  */
    /* JADX WARN: Code duplicated, block: B:241:0x046e  */
    /* JADX WARN: Code duplicated, block: B:242:0x0472  */
    /* JADX WARN: Code duplicated, block: B:246:0x049c A[Catch: all -> 0x04b6, TryCatch #2 {all -> 0x04b6, blocks: (B:244:0x0485, B:246:0x049c, B:250:0x04aa, B:253:0x04b8, B:254:0x04bf), top: B:357:0x0485 }] */
    /* JADX WARN: Code duplicated, block: B:248:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:258:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:25:0x005e  */
    /* JADX WARN: Code duplicated, block: B:261:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:265:0x04db  */
    /* JADX WARN: Code duplicated, block: B:269:0x0512  */
    /* JADX WARN: Code duplicated, block: B:270:0x051a  */
    /* JADX WARN: Code duplicated, block: B:272:0x051e  */
    /* JADX WARN: Code duplicated, block: B:273:0x0521  */
    /* JADX WARN: Code duplicated, block: B:282:0x0570  */
    /* JADX WARN: Code duplicated, block: B:285:0x0576  */
    /* JADX WARN: Code duplicated, block: B:288:0x057d  */
    /* JADX WARN: Code duplicated, block: B:291:0x0585 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:292:0x0587  */
    /* JADX WARN: Code duplicated, block: B:294:0x058b  */
    /* JADX WARN: Code duplicated, block: B:297:0x0592  */
    /* JADX WARN: Code duplicated, block: B:300:0x059c  */
    /* JADX WARN: Code duplicated, block: B:306:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:30:0x007a  */
    /* JADX WARN: Code duplicated, block: B:319:0x0606 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:320:0x0608  */
    /* JADX WARN: Code duplicated, block: B:329:0x0632  */
    /* JADX WARN: Code duplicated, block: B:332:0x063c  */
    /* JADX WARN: Code duplicated, block: B:334:0x0646  */
    /* JADX WARN: Code duplicated, block: B:335:0x064d  */
    /* JADX WARN: Code duplicated, block: B:337:0x0651  */
    /* JADX WARN: Code duplicated, block: B:340:0x0659  */
    /* JADX WARN: Code duplicated, block: B:346:0x0672  */
    /* JADX WARN: Code duplicated, block: B:349:0x0679  */
    /* JADX WARN: Code duplicated, block: B:351:0x0680  */
    /* JADX WARN: Code duplicated, block: B:354:0x03a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:355:0x05e6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:357:0x0485 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:358:0x061f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:360:0x0560 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:362:0x05fa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:370:0x05c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:371:0x05c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:374:0x05b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:375:0x05b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:376:? A[LOOP:3: B:298:0x0596->B:376:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:84:0x0181  */
    /* JADX WARN: Code duplicated, block: B:86:0x0190  */
    /* JADX WARN: Code duplicated, block: B:87:0x0193  */
    /* JADX WARN: Code duplicated, block: B:90:0x019d  */
    /* JADX WARN: Code duplicated, block: B:91:0x019f  */
    /* JADX WARN: Code duplicated, block: B:94:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:95:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:98:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:99:0x01b1  */
    public final SessionDiskSnapshot readDiskSnapshotSync(SessionDiskRequest sessionDiskRequest) throws JSONException {
        File file;
        Long lValueOf;
        File file2;
        boolean z;
        boolean z2;
        String str;
        String str2;
        int i;
        CleanRecovery cleanRecovery;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        String targetOem;
        SessionReceipt sessionReceipt;
        String str3;
        boolean z12;
        boolean z13;
        boolean zIsRegular;
        String str4;
        boolean zIsArchivedSpaceTrial;
        String str5;
        long j;
        String str6;
        int i2;
        CleanRecovery cleanRecovery2;
        DiskEntryMeta diskEntryMeta;
        List list;
        int i3;
        Set set;
        LinkOption linkOption;
        File file3;
        Object objCreateFailure;
        Object obj;
        boolean zBooleanValue;
        long length;
        String text;
        Pattern patternCompile;
        int i4;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        Object objCreateFailure2;
        JSONObject jSONObject;
        boolean z18;
        File file4;
        long length2;
        boolean z19;
        JSONObject boundedJson;
        String strOptString;
        String str7;
        boolean zIsVivo;
        File file5;
        Object objCreateFailure3;
        boolean z20;
        String strConcat;
        List list2;
        Iterator it;
        Iterator it2;
        File file6;
        Object objCreateFailure4;
        String str8;
        boolean zCleanupSettled;
        String str9;
        KeepPostbootSummary keepPostbootSummary;
        File file7;
        Object objCreateFailure5;
        String str10;
        String boundedText;
        String boundedText2;
        String string;
        String upperCase;
        LedgerVerdict ledgerVerdictProject;
        boolean z21;
        UeCatalog.KernelRoot kernelRootResolveRoot;
        Integer num;
        sessionDiskRequest.getClass();
        int i5 = sessionDiskRequest.bootCount;
        RomProfile romProfile = sessionDiskRequest.profile;
        DeviceInfo deviceInfo = sessionDiskRequest.device;
        JobStore jobStore = jobStore(romProfile);
        String str11 = romProfile.hash;
        File fileCurrent = jobStore.current();
        boolean z22 = fileCurrent != null;
        if (fileCurrent == null) {
            file = null;
        } else {
            String boundedText3 = TuplesKt.readBoundedText(fileCurrent, "profile.sha", PSKKeyManager.MAX_KEY_LENGTH_BYTES);
            if (Intrinsics.areEqual(boundedText3 != null ? StringsKt.trim(boundedText3).toString() : null, str11)) {
                file = fileCurrent;
            } else {
                file = null;
            }
        }
        if (sessionDiskRequest.ueChannel && (romProfile.getOemEngine() || romProfile.getSuperSync())) {
            if (file != null) {
                SimUpgrade simUpgrade = JobStore.Companion;
                kernelRootResolveRoot = SimUpgrade.readPinnedRoot(file);
                if (kernelRootResolveRoot == null) {
                    Regex regex = UeCatalog.HEX64;
                    kernelRootResolveRoot = UeCatalog.resolveRoot(sessionDiskRequest.ueKernelRoots, romProfile.deviceId, deviceInfo);
                }
            } else {
                Regex regex2 = UeCatalog.HEX64;
                kernelRootResolveRoot = UeCatalog.resolveRoot(sessionDiskRequest.ueKernelRoots, romProfile.deviceId, deviceInfo);
            }
            if (kernelRootResolveRoot == null || (num = kernelRootResolveRoot.rootMinUptimeSeconds) == null) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(num.intValue());
            }
        } else {
            lValueOf = null;
        }
        HistoricalSessionPolicy historicalSessionPolicy = HistoricalSessionPolicy.INSTANCE;
        boolean zIsArchivedSpaceTrial2 = HistoricalSessionPolicy.isArchivedSpaceTrial(romProfile, "");
        if (file == null) {
            if (fileCurrent != null) {
                Regex regex3 = SessionLedger.HEX64;
                ledgerVerdictProject = SessionLedger.project(SessionLedger.scanDiskFacts(fileCurrent), new LedgerQuery(null, deviceInfo.slot, sessionDiskRequest.bootCount, sessionDiskRequest.engineBootStamp, sessionDiskRequest.localProcBootStamp, sessionDiskRequest.workerObservation, false, null, null, 4033));
            } else {
                ledgerVerdictProject = LedgerVerdict.EMPTY;
            }
            if (fileCurrent != null) {
                ledgerVerdictProject.getClass();
                if (UnsignedKt.getFacts(ledgerVerdictProject).isRegular("done")) {
                    z21 = true;
                } else {
                    z21 = false;
                }
            } else {
                z21 = false;
            }
            return new SessionDiskSnapshot(z22, z21, fileCurrent == null || ledgerVerdictProject.allowsReplaceWhenNotDone || jobStore.closedN6WipeDraft(fileCurrent), fileCurrent != null && ledgerVerdictProject.hasActiveMarkersWhenNotDone, lValueOf, zIsArchivedSpaceTrial2, ledgerVerdictProject, -150994975, 536870907);
        }
        boolean z23 = (romProfile.isVivo() || romProfile.getInstallCommittedCompletion()) && InstallCompletion.accepted(romProfile, file);
        if (sessionDiskRequest.purgeVivoStagingOnCommit && romProfile.isVivo() && z23) {
            VivoNvBackup vivoNvBackup = VivoNvBackup.INSTANCE;
            VivoNvBackup.purgeRestoredStaging(file);
        }
        boolean zIsRegularFile = romProfile.isVivo() ? z23 : TuplesKt.isRegularFile(file, "done");
        Regex regex4 = SessionLedger.HEX64;
        File file8 = file;
        LedgerVerdict ledgerVerdictProject2 = SessionLedger.project(SessionLedger.scanDiskFacts(file8), new LedgerQuery(romProfile, deviceInfo.slot, sessionDiskRequest.bootCount, sessionDiskRequest.engineBootStamp, sessionDiskRequest.localProcBootStamp, sessionDiskRequest.workerObservation, false, Boolean.valueOf(zIsRegularFile), romProfile.dormantSecondaryTrial, 3392));
        if (!ledgerVerdictProject2.allowsReplaceWhenNotDone) {
            file2 = file8;
            if (!jobStore.closedN6WipeDraft(file2)) {
                z = false;
            }
            z2 = ledgerVerdictProject2.hasActiveMarkersWhenNotDone;
            str = ledgerVerdictProject2.sourceSlot;
            if (str != null) {
                upperCase = str.toUpperCase(Locale.ROOT);
                upperCase.getClass();
                if (StringsKt.isBlank(upperCase)) {
                    str2 = null;
                } else {
                    str2 = upperCase;
                }
            } else {
                str2 = null;
            }
            i = ledgerVerdictProject2.writtenBootCount;
            cleanRecovery = ledgerVerdictProject2.cleanRecovery;
            if (cleanRecovery == CleanRecovery.VIVO_UE_PRE_KSUCCESS_REBOOT) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (cleanRecovery == CleanRecovery.SM31_CLEAN_ROLLBACK) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (cleanRecovery == CleanRecovery.VIVO_UE_OVERHEAT_ABORT) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (cleanRecovery == CleanRecovery.VIVO_IN_PLACE_REBOOT) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (romProfile.getOemEngine() || !ledgerVerdictProject2.engineOwned) {
                z7 = false;
            } else {
                z7 = true;
            }
            EngineResume engineResume = ledgerVerdictProject2.engineResume;
            z8 = ledgerVerdictProject2.hasWorkerRequested;
            z9 = ledgerVerdictProject2.hasQuarantineRequested;
            z10 = ledgerVerdictProject2.hasRootRequested;
            if (InstallCompletion.vivoPostFixRetryable(romProfile, file2) || engineResume.getSupportOnly()) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (romProfile.isVivo()) {
                SimUpgrade simUpgrade2 = JobStore.Companion;
                Map map = ReversibleFlowSession.BUILTIN_BOM_CAL_PLANS;
                targetOem = SimUpgrade.readTargetOem(file2);
            } else {
                targetOem = null;
            }
            SimUpgrade simUpgrade3 = JobStore.Companion;
            boolean zIsVivoArbConfirmed = SimUpgrade.isVivoArbConfirmed(romProfile, file2);
            boolean zIsPackageReady = isPackageReady(file2, romProfile, z3);
            if (romProfile.getModern()) {
                sessionReceipt = ResultKt.read(romProfile, file2);
            } else {
                sessionReceipt = null;
            }
            if (romProfile.getModern()) {
                str3 = str11;
            } else if (sessionReceipt != null) {
                str3 = sessionReceipt.hash;
            } else {
                str3 = null;
            }
            boolean z24 = z;
            if (str3 != null) {
                z12 = z2;
                boundedText2 = TuplesKt.readBoundedText(file2, "wipe.authorized", PSKKeyManager.MAX_KEY_LENGTH_BYTES);
                if (boundedText2 != null) {
                    string = StringsKt.trim(boundedText2).toString();
                } else {
                    string = null;
                }
                if (Intrinsics.areEqual(string, str3)) {
                    z13 = true;
                }
                ServiceReceipt serviceReceiptRefreshExpiry$default = ServiceClient.Companion.refreshExpiry$default(file2, 6);
                boolean zIsRegular2 = UnsignedKt.getFacts(ledgerVerdictProject2).isRegular("access-recovery.blocked");
                String str12 = UnsignedKt.getFacts(ledgerVerdictProject2).dataPolicy;
                zIsRegular = UnsignedKt.getFacts(ledgerVerdictProject2).isRegular("reboot.blocked");
                if (zIsRegular || (boundedText = TuplesKt.readBoundedText(file2, "reboot.blocked", 4096)) == null) {
                    str4 = "";
                } else {
                    str4 = boundedText;
                }
                String name = file2.getName();
                name.getClass();
                zIsArchivedSpaceTrial = HistoricalSessionPolicy.isArchivedSpaceTrial(romProfile, name);
                str5 = ledgerVerdictProject2.rawStatusJsonText;
                j = 0;
                if (romProfile.getOemEngine() || ledgerVerdictProject2.hasWorkerRequested) {
                    str6 = str5;
                    i2 = i;
                    cleanRecovery2 = cleanRecovery;
                    diskEntryMeta = (DiskEntryMeta) UnsignedKt.getFacts(ledgerVerdictProject2).entries.get("worker.requested");
                    if (diskEntryMeta != null) {
                        j = diskEntryMeta.mtimeMs;
                    }
                } else {
                    str6 = str5;
                    diskEntryMeta = (DiskEntryMeta) UnsignedKt.getFacts(ledgerVerdictProject2).entries.get("engine.session");
                    i2 = i;
                    cleanRecovery2 = cleanRecovery;
                    if (diskEntryMeta != null) {
                        j = diskEntryMeta.mtimeMs;
                    }
                }
                long j2 = j;
                if (sessionReceipt != null || (list = sessionReceipt.images) == null) {
                    list = romProfile.images;
                }
                if (!romProfile.getSimUpgrade() || romProfile.getOemEngine() || romProfile.isVivo() || zIsRegularFile || str6 == null) {
                    i3 = i2;
                    set = EmptySet.INSTANCE;
                } else {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list));
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        arrayList.add(((RomImage) it3.next()).name);
                    }
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    int i6 = 0;
                    while (i6 < size) {
                        int i7 = i2;
                        Object obj2 = arrayList.get(i6);
                        int i8 = i6 + 1;
                        ArrayList arrayList3 = arrayList;
                        RawJobDiskFacts facts = UnsignedKt.getFacts(ledgerVerdictProject2);
                        int i9 = size;
                        String str13 = ((String) obj2) + ".ok";
                        facts.getClass();
                        if (facts.entries.containsKey(str13)) {
                            arrayList2.add(obj2);
                        }
                        i6 = i8;
                        arrayList = arrayList3;
                        size = i9;
                        i2 = i7;
                    }
                    i3 = i2;
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    CollectionsKt.toCollection(arrayList2, linkedHashSet);
                    set = linkedHashSet;
                }
                Set set2 = set;
                String name2 = file2.getName();
                name2.getClass();
                Path path = new File(file2, "target-fingerprint.seen").toPath();
                linkOption = LinkOption.NOFOLLOW_LINKS;
                boolean z25 = !Files.notExists(path, linkOption);
                boolean zRebootPending = JobStore.rebootPending(file2);
                file3 = new File(file2, "art.restart.boot");
                if (!Files.notExists(file3.toPath(), linkOption)) {
                    zBooleanValue = false;
                } else {
                    try {
                        if (Files.isRegularFile(file3.toPath(), linkOption)) {
                            length = file3.length();
                            if (1 <= length && length < 11) {
                                text = FilesKt.readText(file3, Charsets.UTF_8);
                                patternCompile = Pattern.compile("[0-9]{1,10}");
                                patternCompile.getClass();
                                if (patternCompile.matcher(text).matches()) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                i4 = Integer.parseInt(text);
                                if (i4 >= 0) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                if (i5 <= i4) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                                objCreateFailure = Boolean.valueOf(z14);
                                obj = Boolean.TRUE;
                                if (objCreateFailure instanceof Result.Failure) {
                                    objCreateFailure = obj;
                                }
                                zBooleanValue = ((Boolean) objCreateFailure).booleanValue();
                            }
                        }
                        throw new IllegalArgumentException("Failed requirement.");
                    } catch (Throwable th) {
                        objCreateFailure = ResultKt.createFailure(th);
                    }
                }
                boolean z26 = ledgerVerdictProject2.canCancelEngine;
                if (romProfile.getOemEngine() || !KeepLabAcceptance.accepted(romProfile, file2)) {
                    z15 = false;
                } else {
                    z15 = true;
                }
                boolean z27 = ((z8 && !z7) || zIsRegularFile || cleanRecovery2.isActive()) ? false : true;
                if (z9 || zIsRegularFile) {
                    z16 = false;
                } else {
                    z16 = true;
                }
                boolean zCanCleanupSnapshot = jobStore.canCleanupSnapshot(file2);
                if (z10 || !zIsPackageReady || zIsRegularFile || cleanRecovery2.isRetryableAbortOrReboot()) {
                    z17 = false;
                } else {
                    z17 = true;
                }
                SimUpgrade simUpgrade4 = JobStore.Companion;
                boolean zRescueChoiceEditable = SimUpgrade.rescueChoiceEditable(romProfile, file2);
                HistoricalSessionPolicy historicalSessionPolicy2 = HistoricalSessionPolicy.INSTANCE;
                if (Intrinsics.areEqual(file2.getName(), "99559a68-bd62-4096-85de-9340ccd4c2b9")) {
                    z19 = true;
                } else {
                    if (new File(file2, ObjectListKt$$ExternalSyntheticOutline0.m("boot-check-", i5, ".requested")).exists()) {
                        z18 = true;
                    } else {
                        try {
                            file4 = new File(file2, "boot-diagnostic.json");
                            if (Files.isRegularFile(file4.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                                length2 = file4.length();
                                if (1 <= length2 && length2 < 8193) {
                                    objCreateFailure2 = new JSONObject(FilesKt.readText(file4, Charsets.UTF_8));
                                    if (objCreateFailure2 instanceof Result.Failure) {
                                        objCreateFailure2 = null;
                                    }
                                    jSONObject = (JSONObject) objCreateFailure2;
                                    if (jSONObject == null && jSONObject.optInt("boot", -1) == i5) {
                                        z18 = true;
                                    } else {
                                        z18 = false;
                                    }
                                }
                            }
                            throw new IllegalStateException("Check failed.");
                        } catch (Throwable th2) {
                            objCreateFailure2 = ResultKt.createFailure(th2);
                        }
                    }
                    z19 = z18;
                }
                HistoricalSessionPolicy historicalSessionPolicy3 = HistoricalSessionPolicy.INSTANCE;
                String name3 = file2.getName();
                name3.getClass();
                boolean zMatches = Trace.matches(name3, romProfile, deviceInfo, i5);
                boolean z28 = ledgerVerdictProject2.hasProbeBoot;
                boolean z29 = ledgerVerdictProject2.hasEngineJournal;
                RawJobDiskFacts facts2 = UnsignedKt.getFacts(ledgerVerdictProject2);
                facts2.getClass();
                boolean zContainsKey = facts2.entries.containsKey("engine.cancel.intent");
                boolean zIsRegular3 = UnsignedKt.getFacts(ledgerVerdictProject2).isRegular("x9u-verify.json");
                boundedJson = TuplesKt.readBoundedJson(file2, "probe.json", 16384);
                if (boundedJson != null) {
                    strOptString = boundedJson.optString("sourceFingerprint");
                } else {
                    strOptString = null;
                }
                if (strOptString == null) {
                    str7 = "";
                } else {
                    str7 = strOptString;
                }
                RawJobDiskFacts facts3 = UnsignedKt.getFacts(ledgerVerdictProject2);
                facts3.getClass();
                boolean zContainsKey2 = facts3.entries.containsKey("quarantine.ok");
                RawJobDiskFacts facts4 = UnsignedKt.getFacts(ledgerVerdictProject2);
                facts4.getClass();
                boolean zContainsKey3 = facts4.entries.containsKey("verified.ok");
                zIsVivo = romProfile.isVivo();
                List list3 = CmtopusTimeline.EVENT_NAMES;
                file5 = new File(file2, "worker.failure");
                if (Files.isRegularFile(file5.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                    try {
                        objCreateFailure3 = FilesKt.readText(file5, Charsets.UTF_8);
                    } catch (Throwable th3) {
                        objCreateFailure3 = ResultKt.createFailure(th3);
                    }
                    z20 = objCreateFailure3 instanceof Result.Failure;
                    if (z20) {
                        objCreateFailure3 = null;
                    }
                    strConcat = (String) objCreateFailure3;
                    if (strConcat == null) {
                        if (StringsKt.isBlank(strConcat)) {
                            strConcat = null;
                        }
                        if (strConcat == null) {
                            if (z20) {
                                list2 = CmtopusTimeline.POST_WRITE_OR_ADMITTED_MARKERS;
                                if (list2 != null) {
                                    it = list2.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (!Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file2, (String) it.next()), LinkOption.NOFOLLOW_LINKS)) {
                                                strConcat = "REFUSED/FAILED: unreadable_worker_failure";
                                            }
                                        }
                                    }
                                } else {
                                    it = list2.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (!Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file2, (String) it.next()), LinkOption.NOFOLLOW_LINKS)) {
                                                strConcat = "REFUSED/FAILED: unreadable_worker_failure";
                                            }
                                        }
                                    }
                                }
                                it2 = UnsignedKt.listOf((Object[]) new String[]{"worker.failure", "worker.first-failure", "worker.log"}).iterator();
                                while (it2.hasNext()) {
                                    file6 = new File(file2, (String) it2.next());
                                    if (Files.isRegularFile(file6.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                                        new FileInputStream(file6).close();
                                        objCreateFailure4 = Unit.INSTANCE;
                                        if (objCreateFailure4 instanceof Result.Failure) {
                                            file6.delete();
                                        }
                                    }
                                }
                                str8 = null;
                            } else {
                                if (zIsVivo) {
                                    file7 = new File(file2, "vivo.postfix.failed");
                                    if (Files.isRegularFile(file7.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                                        objCreateFailure5 = FilesKt.readText(file7, Charsets.UTF_8);
                                        if (Result.m691exceptionOrNullimpl(objCreateFailure5) != null) {
                                            objCreateFailure5 = "unreadable_vivo_postfix_failed";
                                        }
                                        str10 = (String) objCreateFailure5;
                                        if (!StringsKt.isBlank(str10)) {
                                            strConcat = "REFUSED/FAILED: vivo_postfix_failed\n".concat(str10);
                                        }
                                    }
                                }
                                str8 = null;
                            }
                        }
                        str8 = strConcat;
                    } else if (z20) {
                        list2 = CmtopusTimeline.POST_WRITE_OR_ADMITTED_MARKERS;
                        if (list2 != null || !list2.isEmpty()) {
                            it = list2.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (!Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file2, (String) it.next()), LinkOption.NOFOLLOW_LINKS)) {
                                        strConcat = "REFUSED/FAILED: unreadable_worker_failure";
                                        str8 = strConcat;
                                    }
                                }
                            }
                        }
                        it2 = UnsignedKt.listOf((Object[]) new String[]{"worker.failure", "worker.first-failure", "worker.log"}).iterator();
                        while (it2.hasNext()) {
                            file6 = new File(file2, (String) it2.next());
                            if (Files.isRegularFile(file6.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                                try {
                                    new FileInputStream(file6).close();
                                    objCreateFailure4 = Unit.INSTANCE;
                                } catch (Throwable th4) {
                                    objCreateFailure4 = ResultKt.createFailure(th4);
                                }
                                if (objCreateFailure4 instanceof Result.Failure) {
                                    try {
                                        file6.delete();
                                    } catch (Throwable th5) {
                                        ResultKt.createFailure(th5);
                                    }
                                }
                            }
                        }
                        str8 = null;
                    } else {
                        if (zIsVivo) {
                            file7 = new File(file2, "vivo.postfix.failed");
                            if (Files.isRegularFile(file7.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                                try {
                                    objCreateFailure5 = FilesKt.readText(file7, Charsets.UTF_8);
                                } catch (Throwable th6) {
                                    objCreateFailure5 = ResultKt.createFailure(th6);
                                }
                                if (Result.m691exceptionOrNullimpl(objCreateFailure5) != null) {
                                    objCreateFailure5 = "unreadable_vivo_postfix_failed";
                                }
                                str10 = (String) objCreateFailure5;
                                if (!StringsKt.isBlank(str10)) {
                                    strConcat = "REFUSED/FAILED: vivo_postfix_failed\n".concat(str10);
                                    str8 = strConcat;
                                }
                            }
                        }
                        str8 = null;
                    }
                } else {
                    if (zIsVivo) {
                        file7 = new File(file2, "vivo.postfix.failed");
                        if (Files.isRegularFile(file7.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                            objCreateFailure5 = FilesKt.readText(file7, Charsets.UTF_8);
                            if (Result.m691exceptionOrNullimpl(objCreateFailure5) != null) {
                                objCreateFailure5 = "unreadable_vivo_postfix_failed";
                            }
                            str10 = (String) objCreateFailure5;
                            if (!StringsKt.isBlank(str10)) {
                                strConcat = "REFUSED/FAILED: vivo_postfix_failed\n".concat(str10);
                                str8 = strConcat;
                            }
                        }
                    }
                    str8 = null;
                }
                if (zIsRegularFile) {
                    zCleanupSettled = SimUpgrade.cleanupSettled(file2);
                } else {
                    zCleanupSettled = false;
                }
                boolean zAwaitingCommitAutoRetire$default = zIsRegularFile ? SimUpgrade.awaitingCommitAutoRetire$default(file2) : false;
                if (zIsRegularFile || !romProfile.restoresOtaFor(true)) {
                    str9 = "";
                } else {
                    JSONObject boundedJson2 = TuplesKt.readBoundedJson(file2, "ota-restore.json", 8192);
                    String strOptString2 = boundedJson2 != null ? boundedJson2.optString("outcome") : null;
                    if (strOptString2 == null) {
                        str9 = "";
                    } else {
                        str9 = strOptString2;
                    }
                }
                if (zIsRegularFile) {
                    keepPostbootSummary = TuplesKt.readKeepPostbootSummary(file2, romProfile, zIsArchivedSpaceTrial);
                } else {
                    keepPostbootSummary = new KeepPostbootSummary();
                }
                return new SessionDiskSnapshot(file2, true, zIsRegularFile, z24, z12, true, name2, str2, i3, zIsRegularFile, z25, zIsRegular, zRebootPending, zBooleanValue, z7, engineResume, z26, z23, z15, z27, z16, zCanCleanupSnapshot, z17, zRescueChoiceEditable, lValueOf, z19, zMatches, zIsArchivedSpaceTrial, z11, z4, z5, z3, z6, cleanRecovery2, ledgerVerdictProject2, targetOem, zIsVivoArbConfirmed, zIsPackageReady, z13, sessionReceipt, serviceReceiptRefreshExpiry$default, zIsRegular2, str12, z28, z29, zContainsKey, z8, z9, zIsRegular3, str4, str7, str6, j2, set2, zContainsKey2, zContainsKey3, str8, zCleanupSettled, zAwaitingCommitAutoRetire$default, str9, keepPostbootSummary);
            }
            z12 = z2;
            z13 = false;
            ServiceReceipt serviceReceiptRefreshExpiry$default2 = ServiceClient.Companion.refreshExpiry$default(file2, 6);
            boolean zIsRegular4 = UnsignedKt.getFacts(ledgerVerdictProject2).isRegular("access-recovery.blocked");
            String str14 = UnsignedKt.getFacts(ledgerVerdictProject2).dataPolicy;
            zIsRegular = UnsignedKt.getFacts(ledgerVerdictProject2).isRegular("reboot.blocked");
            if (zIsRegular) {
                str4 = "";
            } else {
                str4 = "";
            }
            String name4 = file2.getName();
            name4.getClass();
            zIsArchivedSpaceTrial = HistoricalSessionPolicy.isArchivedSpaceTrial(romProfile, name4);
            str5 = ledgerVerdictProject2.rawStatusJsonText;
            j = 0;
            if (romProfile.getOemEngine()) {
                str6 = str5;
                i2 = i;
                cleanRecovery2 = cleanRecovery;
                diskEntryMeta = (DiskEntryMeta) UnsignedKt.getFacts(ledgerVerdictProject2).entries.get("worker.requested");
                if (diskEntryMeta != null) {
                    j = diskEntryMeta.mtimeMs;
                }
            } else {
                str6 = str5;
                i2 = i;
                cleanRecovery2 = cleanRecovery;
                diskEntryMeta = (DiskEntryMeta) UnsignedKt.getFacts(ledgerVerdictProject2).entries.get("worker.requested");
                if (diskEntryMeta != null) {
                    j = diskEntryMeta.mtimeMs;
                }
            }
            long j3 = j;
            if (sessionReceipt != null) {
                list = romProfile.images;
            } else {
                list = romProfile.images;
            }
            if (romProfile.getSimUpgrade()) {
                i3 = i2;
                set = EmptySet.INSTANCE;
            } else {
                i3 = i2;
                set = EmptySet.INSTANCE;
            }
            Set set3 = set;
            String name5 = file2.getName();
            name5.getClass();
            Path path2 = new File(file2, "target-fingerprint.seen").toPath();
            linkOption = LinkOption.NOFOLLOW_LINKS;
            boolean z210 = !Files.notExists(path2, linkOption);
            boolean zRebootPending2 = JobStore.rebootPending(file2);
            file3 = new File(file2, "art.restart.boot");
            if (!Files.notExists(file3.toPath(), linkOption)) {
                if (Files.isRegularFile(file3.toPath(), linkOption)) {
                    length = file3.length();
                    if (1 <= length) {
                        text = FilesKt.readText(file3, Charsets.UTF_8);
                        patternCompile = Pattern.compile("[0-9]{1,10}");
                        patternCompile.getClass();
                        if (patternCompile.matcher(text).matches()) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        i4 = Integer.parseInt(text);
                        if (i4 >= 0) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        if (i5 <= i4) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        objCreateFailure = Boolean.valueOf(z14);
                        obj = Boolean.TRUE;
                        if (objCreateFailure instanceof Result.Failure) {
                            objCreateFailure = obj;
                        }
                        zBooleanValue = ((Boolean) objCreateFailure).booleanValue();
                    }
                }
                throw new IllegalArgumentException("Failed requirement.");
            }
            zBooleanValue = false;
            boolean z211 = ledgerVerdictProject2.canCancelEngine;
            if (romProfile.getOemEngine()) {
                z15 = false;
            } else {
                z15 = false;
            }
            if (z8) {
            }
            if (z9) {
                z16 = false;
            } else {
                z16 = false;
            }
            boolean zCanCleanupSnapshot2 = jobStore.canCleanupSnapshot(file2);
            if (z10) {
                z17 = false;
            } else {
                z17 = false;
            }
            SimUpgrade simUpgrade5 = JobStore.Companion;
            boolean zRescueChoiceEditable2 = SimUpgrade.rescueChoiceEditable(romProfile, file2);
            HistoricalSessionPolicy historicalSessionPolicy4 = HistoricalSessionPolicy.INSTANCE;
            if (Intrinsics.areEqual(file2.getName(), "99559a68-bd62-4096-85de-9340ccd4c2b9")) {
                z19 = true;
            } else {
                if (new File(file2, ObjectListKt$$ExternalSyntheticOutline0.m("boot-check-", i5, ".requested")).exists()) {
                    file4 = new File(file2, "boot-diagnostic.json");
                    if (Files.isRegularFile(file4.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                        length2 = file4.length();
                        if (1 <= length2) {
                            objCreateFailure2 = new JSONObject(FilesKt.readText(file4, Charsets.UTF_8));
                            if (objCreateFailure2 instanceof Result.Failure) {
                                objCreateFailure2 = null;
                            }
                            jSONObject = (JSONObject) objCreateFailure2;
                            if (jSONObject == null) {
                            }
                            z18 = false;
                        }
                    }
                    throw new IllegalStateException("Check failed.");
                }
                z18 = true;
                z19 = z18;
            }
            HistoricalSessionPolicy historicalSessionPolicy5 = HistoricalSessionPolicy.INSTANCE;
            String name6 = file2.getName();
            name6.getClass();
            boolean zMatches2 = Trace.matches(name6, romProfile, deviceInfo, i5);
            boolean z212 = ledgerVerdictProject2.hasProbeBoot;
            boolean z213 = ledgerVerdictProject2.hasEngineJournal;
            RawJobDiskFacts facts5 = UnsignedKt.getFacts(ledgerVerdictProject2);
            facts5.getClass();
            boolean zContainsKey4 = facts5.entries.containsKey("engine.cancel.intent");
            boolean zIsRegular5 = UnsignedKt.getFacts(ledgerVerdictProject2).isRegular("x9u-verify.json");
            boundedJson = TuplesKt.readBoundedJson(file2, "probe.json", 16384);
            if (boundedJson != null) {
                strOptString = boundedJson.optString("sourceFingerprint");
            } else {
                strOptString = null;
            }
            if (strOptString == null) {
                str7 = "";
            } else {
                str7 = strOptString;
            }
            RawJobDiskFacts facts6 = UnsignedKt.getFacts(ledgerVerdictProject2);
            facts6.getClass();
            boolean zContainsKey5 = facts6.entries.containsKey("quarantine.ok");
            RawJobDiskFacts facts7 = UnsignedKt.getFacts(ledgerVerdictProject2);
            facts7.getClass();
            boolean zContainsKey6 = facts7.entries.containsKey("verified.ok");
            zIsVivo = romProfile.isVivo();
            List list4 = CmtopusTimeline.EVENT_NAMES;
            file5 = new File(file2, "worker.failure");
            if (Files.isRegularFile(file5.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                objCreateFailure3 = FilesKt.readText(file5, Charsets.UTF_8);
                z20 = objCreateFailure3 instanceof Result.Failure;
                if (z20) {
                    objCreateFailure3 = null;
                }
                strConcat = (String) objCreateFailure3;
                if (strConcat == null) {
                    if (StringsKt.isBlank(strConcat)) {
                        strConcat = null;
                    }
                    if (strConcat == null) {
                        if (z20) {
                            list2 = CmtopusTimeline.POST_WRITE_OR_ADMITTED_MARKERS;
                            if (list2 != null) {
                                it = list2.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (!Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file2, (String) it.next()), LinkOption.NOFOLLOW_LINKS)) {
                                            strConcat = "REFUSED/FAILED: unreadable_worker_failure";
                                        }
                                    }
                                }
                            } else {
                                it = list2.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (!Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file2, (String) it.next()), LinkOption.NOFOLLOW_LINKS)) {
                                            strConcat = "REFUSED/FAILED: unreadable_worker_failure";
                                        }
                                    }
                                }
                            }
                            it2 = UnsignedKt.listOf((Object[]) new String[]{"worker.failure", "worker.first-failure", "worker.log"}).iterator();
                            while (it2.hasNext()) {
                                file6 = new File(file2, (String) it2.next());
                                if (Files.isRegularFile(file6.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                                    new FileInputStream(file6).close();
                                    objCreateFailure4 = Unit.INSTANCE;
                                    if (objCreateFailure4 instanceof Result.Failure) {
                                        file6.delete();
                                    }
                                }
                            }
                            str8 = null;
                        } else {
                            if (zIsVivo) {
                                file7 = new File(file2, "vivo.postfix.failed");
                                if (Files.isRegularFile(file7.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                                    objCreateFailure5 = FilesKt.readText(file7, Charsets.UTF_8);
                                    if (Result.m691exceptionOrNullimpl(objCreateFailure5) != null) {
                                        objCreateFailure5 = "unreadable_vivo_postfix_failed";
                                    }
                                    str10 = (String) objCreateFailure5;
                                    if (!StringsKt.isBlank(str10)) {
                                        strConcat = "REFUSED/FAILED: vivo_postfix_failed\n".concat(str10);
                                    }
                                }
                            }
                            str8 = null;
                        }
                    }
                    str8 = strConcat;
                } else if (z20) {
                    list2 = CmtopusTimeline.POST_WRITE_OR_ADMITTED_MARKERS;
                    if (list2 != null) {
                        it = list2.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (!Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file2, (String) it.next()), LinkOption.NOFOLLOW_LINKS)) {
                                    strConcat = "REFUSED/FAILED: unreadable_worker_failure";
                                    str8 = strConcat;
                                }
                            }
                        }
                    } else {
                        it = list2.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (!Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file2, (String) it.next()), LinkOption.NOFOLLOW_LINKS)) {
                                    strConcat = "REFUSED/FAILED: unreadable_worker_failure";
                                    str8 = strConcat;
                                }
                            }
                        }
                    }
                    it2 = UnsignedKt.listOf((Object[]) new String[]{"worker.failure", "worker.first-failure", "worker.log"}).iterator();
                    while (it2.hasNext()) {
                        file6 = new File(file2, (String) it2.next());
                        if (Files.isRegularFile(file6.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                            new FileInputStream(file6).close();
                            objCreateFailure4 = Unit.INSTANCE;
                            if (objCreateFailure4 instanceof Result.Failure) {
                                file6.delete();
                            }
                        }
                    }
                    str8 = null;
                } else {
                    if (zIsVivo) {
                        file7 = new File(file2, "vivo.postfix.failed");
                        if (Files.isRegularFile(file7.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                            objCreateFailure5 = FilesKt.readText(file7, Charsets.UTF_8);
                            if (Result.m691exceptionOrNullimpl(objCreateFailure5) != null) {
                                objCreateFailure5 = "unreadable_vivo_postfix_failed";
                            }
                            str10 = (String) objCreateFailure5;
                            if (!StringsKt.isBlank(str10)) {
                                strConcat = "REFUSED/FAILED: vivo_postfix_failed\n".concat(str10);
                                str8 = strConcat;
                            }
                        }
                    }
                    str8 = null;
                }
            } else {
                if (zIsVivo) {
                    file7 = new File(file2, "vivo.postfix.failed");
                    if (Files.isRegularFile(file7.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                        objCreateFailure5 = FilesKt.readText(file7, Charsets.UTF_8);
                        if (Result.m691exceptionOrNullimpl(objCreateFailure5) != null) {
                            objCreateFailure5 = "unreadable_vivo_postfix_failed";
                        }
                        str10 = (String) objCreateFailure5;
                        if (!StringsKt.isBlank(str10)) {
                            strConcat = "REFUSED/FAILED: vivo_postfix_failed\n".concat(str10);
                            str8 = strConcat;
                        }
                    }
                }
                str8 = null;
            }
            if (zIsRegularFile) {
                zCleanupSettled = SimUpgrade.cleanupSettled(file2);
            } else {
                zCleanupSettled = false;
            }
            boolean zAwaitingCommitAutoRetire$default2 = zIsRegularFile ? SimUpgrade.awaitingCommitAutoRetire$default(file2) : false;
            if (zIsRegularFile) {
                str9 = "";
            } else {
                str9 = "";
            }
            if (zIsRegularFile) {
                keepPostbootSummary = TuplesKt.readKeepPostbootSummary(file2, romProfile, zIsArchivedSpaceTrial);
            } else {
                keepPostbootSummary = new KeepPostbootSummary();
            }
            return new SessionDiskSnapshot(file2, true, zIsRegularFile, z24, z12, true, name5, str2, i3, zIsRegularFile, z210, zIsRegular, zRebootPending2, zBooleanValue, z7, engineResume, z211, z23, z15, z27, z16, zCanCleanupSnapshot2, z17, zRescueChoiceEditable2, lValueOf, z19, zMatches2, zIsArchivedSpaceTrial, z11, z4, z5, z3, z6, cleanRecovery2, ledgerVerdictProject2, targetOem, zIsVivoArbConfirmed, zIsPackageReady, z13, sessionReceipt, serviceReceiptRefreshExpiry$default2, zIsRegular4, str14, z212, z213, zContainsKey4, z8, z9, zIsRegular5, str4, str7, str6, j3, set3, zContainsKey5, zContainsKey6, str8, zCleanupSettled, zAwaitingCommitAutoRetire$default2, str9, keepPostbootSummary);
        }
        file2 = file8;
        z = true;
        z2 = ledgerVerdictProject2.hasActiveMarkersWhenNotDone;
        str = ledgerVerdictProject2.sourceSlot;
        if (str != null) {
            upperCase = str.toUpperCase(Locale.ROOT);
            upperCase.getClass();
            if (StringsKt.isBlank(upperCase)) {
                str2 = upperCase;
            } else {
                str2 = null;
            }
        } else {
            str2 = null;
        }
        i = ledgerVerdictProject2.writtenBootCount;
        cleanRecovery = ledgerVerdictProject2.cleanRecovery;
        if (cleanRecovery == CleanRecovery.VIVO_UE_PRE_KSUCCESS_REBOOT) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (cleanRecovery == CleanRecovery.SM31_CLEAN_ROLLBACK) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (cleanRecovery == CleanRecovery.VIVO_UE_OVERHEAT_ABORT) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (cleanRecovery == CleanRecovery.VIVO_IN_PLACE_REBOOT) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (romProfile.getOemEngine()) {
            z7 = false;
        } else {
            z7 = false;
        }
        EngineResume engineResume2 = ledgerVerdictProject2.engineResume;
        z8 = ledgerVerdictProject2.hasWorkerRequested;
        z9 = ledgerVerdictProject2.hasQuarantineRequested;
        z10 = ledgerVerdictProject2.hasRootRequested;
        if (InstallCompletion.vivoPostFixRetryable(romProfile, file2)) {
            z11 = false;
        } else {
            z11 = false;
        }
        if (romProfile.isVivo()) {
            SimUpgrade simUpgrade6 = JobStore.Companion;
            Map map2 = ReversibleFlowSession.BUILTIN_BOM_CAL_PLANS;
            targetOem = SimUpgrade.readTargetOem(file2);
        } else {
            targetOem = null;
        }
        SimUpgrade simUpgrade7 = JobStore.Companion;
        boolean zIsVivoArbConfirmed2 = SimUpgrade.isVivoArbConfirmed(romProfile, file2);
        boolean zIsPackageReady2 = isPackageReady(file2, romProfile, z3);
        if (romProfile.getModern()) {
            sessionReceipt = ResultKt.read(romProfile, file2);
        } else {
            sessionReceipt = null;
        }
        if (romProfile.getModern()) {
            str3 = str11;
        } else if (sessionReceipt != null) {
            str3 = sessionReceipt.hash;
        } else {
            str3 = null;
        }
        boolean z214 = z;
        if (str3 != null) {
            z12 = z2;
            boundedText2 = TuplesKt.readBoundedText(file2, "wipe.authorized", PSKKeyManager.MAX_KEY_LENGTH_BYTES);
            if (boundedText2 != null) {
                string = StringsKt.trim(boundedText2).toString();
            } else {
                string = null;
            }
            if (Intrinsics.areEqual(string, str3)) {
                z13 = true;
            }
            ServiceReceipt serviceReceiptRefreshExpiry$default3 = ServiceClient.Companion.refreshExpiry$default(file2, 6);
            boolean zIsRegular6 = UnsignedKt.getFacts(ledgerVerdictProject2).isRegular("access-recovery.blocked");
            String str15 = UnsignedKt.getFacts(ledgerVerdictProject2).dataPolicy;
            zIsRegular = UnsignedKt.getFacts(ledgerVerdictProject2).isRegular("reboot.blocked");
            if (zIsRegular) {
                str4 = "";
            } else {
                str4 = "";
            }
            String name7 = file2.getName();
            name7.getClass();
            zIsArchivedSpaceTrial = HistoricalSessionPolicy.isArchivedSpaceTrial(romProfile, name7);
            str5 = ledgerVerdictProject2.rawStatusJsonText;
            j = 0;
            if (romProfile.getOemEngine()) {
                str6 = str5;
                i2 = i;
                cleanRecovery2 = cleanRecovery;
                diskEntryMeta = (DiskEntryMeta) UnsignedKt.getFacts(ledgerVerdictProject2).entries.get("worker.requested");
                if (diskEntryMeta != null) {
                    j = diskEntryMeta.mtimeMs;
                }
            } else {
                str6 = str5;
                i2 = i;
                cleanRecovery2 = cleanRecovery;
                diskEntryMeta = (DiskEntryMeta) UnsignedKt.getFacts(ledgerVerdictProject2).entries.get("worker.requested");
                if (diskEntryMeta != null) {
                    j = diskEntryMeta.mtimeMs;
                }
            }
            long j4 = j;
            if (sessionReceipt != null) {
                list = romProfile.images;
            } else {
                list = romProfile.images;
            }
            if (romProfile.getSimUpgrade()) {
                i3 = i2;
                set = EmptySet.INSTANCE;
            } else {
                i3 = i2;
                set = EmptySet.INSTANCE;
            }
            Set set4 = set;
            String name8 = file2.getName();
            name8.getClass();
            Path path3 = new File(file2, "target-fingerprint.seen").toPath();
            linkOption = LinkOption.NOFOLLOW_LINKS;
            boolean z215 = !Files.notExists(path3, linkOption);
            boolean zRebootPending3 = JobStore.rebootPending(file2);
            file3 = new File(file2, "art.restart.boot");
            if (!Files.notExists(file3.toPath(), linkOption)) {
                if (Files.isRegularFile(file3.toPath(), linkOption)) {
                    length = file3.length();
                    if (1 <= length) {
                        text = FilesKt.readText(file3, Charsets.UTF_8);
                        patternCompile = Pattern.compile("[0-9]{1,10}");
                        patternCompile.getClass();
                        if (patternCompile.matcher(text).matches()) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        i4 = Integer.parseInt(text);
                        if (i4 >= 0) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        if (i5 <= i4) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        objCreateFailure = Boolean.valueOf(z14);
                        obj = Boolean.TRUE;
                        if (objCreateFailure instanceof Result.Failure) {
                            objCreateFailure = obj;
                        }
                        zBooleanValue = ((Boolean) objCreateFailure).booleanValue();
                    }
                }
                throw new IllegalArgumentException("Failed requirement.");
            }
            zBooleanValue = false;
            boolean z216 = ledgerVerdictProject2.canCancelEngine;
            if (romProfile.getOemEngine()) {
                z15 = false;
            } else {
                z15 = false;
            }
            if (z8) {
            }
            if (z9) {
                z16 = false;
            } else {
                z16 = false;
            }
            boolean zCanCleanupSnapshot3 = jobStore.canCleanupSnapshot(file2);
            if (z10) {
                z17 = false;
            } else {
                z17 = false;
            }
            SimUpgrade simUpgrade8 = JobStore.Companion;
            boolean zRescueChoiceEditable3 = SimUpgrade.rescueChoiceEditable(romProfile, file2);
            HistoricalSessionPolicy historicalSessionPolicy6 = HistoricalSessionPolicy.INSTANCE;
            if (Intrinsics.areEqual(file2.getName(), "99559a68-bd62-4096-85de-9340ccd4c2b9")) {
                z19 = true;
            } else {
                if (new File(file2, ObjectListKt$$ExternalSyntheticOutline0.m("boot-check-", i5, ".requested")).exists()) {
                    file4 = new File(file2, "boot-diagnostic.json");
                    if (Files.isRegularFile(file4.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                        length2 = file4.length();
                        if (1 <= length2) {
                            objCreateFailure2 = new JSONObject(FilesKt.readText(file4, Charsets.UTF_8));
                            if (objCreateFailure2 instanceof Result.Failure) {
                                objCreateFailure2 = null;
                            }
                            jSONObject = (JSONObject) objCreateFailure2;
                            if (jSONObject == null) {
                            }
                            z18 = false;
                        }
                    }
                    throw new IllegalStateException("Check failed.");
                }
                z18 = true;
                z19 = z18;
            }
            HistoricalSessionPolicy historicalSessionPolicy7 = HistoricalSessionPolicy.INSTANCE;
            String name9 = file2.getName();
            name9.getClass();
            boolean zMatches3 = Trace.matches(name9, romProfile, deviceInfo, i5);
            boolean z217 = ledgerVerdictProject2.hasProbeBoot;
            boolean z218 = ledgerVerdictProject2.hasEngineJournal;
            RawJobDiskFacts facts8 = UnsignedKt.getFacts(ledgerVerdictProject2);
            facts8.getClass();
            boolean zContainsKey7 = facts8.entries.containsKey("engine.cancel.intent");
            boolean zIsRegular7 = UnsignedKt.getFacts(ledgerVerdictProject2).isRegular("x9u-verify.json");
            boundedJson = TuplesKt.readBoundedJson(file2, "probe.json", 16384);
            if (boundedJson != null) {
                strOptString = boundedJson.optString("sourceFingerprint");
            } else {
                strOptString = null;
            }
            if (strOptString == null) {
                str7 = "";
            } else {
                str7 = strOptString;
            }
            RawJobDiskFacts facts9 = UnsignedKt.getFacts(ledgerVerdictProject2);
            facts9.getClass();
            boolean zContainsKey8 = facts9.entries.containsKey("quarantine.ok");
            RawJobDiskFacts facts10 = UnsignedKt.getFacts(ledgerVerdictProject2);
            facts10.getClass();
            boolean zContainsKey9 = facts10.entries.containsKey("verified.ok");
            zIsVivo = romProfile.isVivo();
            List list5 = CmtopusTimeline.EVENT_NAMES;
            file5 = new File(file2, "worker.failure");
            if (Files.isRegularFile(file5.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                objCreateFailure3 = FilesKt.readText(file5, Charsets.UTF_8);
                z20 = objCreateFailure3 instanceof Result.Failure;
                if (z20) {
                    objCreateFailure3 = null;
                }
                strConcat = (String) objCreateFailure3;
                if (strConcat == null) {
                    if (StringsKt.isBlank(strConcat)) {
                        strConcat = null;
                    }
                    if (strConcat == null) {
                        if (z20) {
                            list2 = CmtopusTimeline.POST_WRITE_OR_ADMITTED_MARKERS;
                            if (list2 != null) {
                                it = list2.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (!Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file2, (String) it.next()), LinkOption.NOFOLLOW_LINKS)) {
                                            strConcat = "REFUSED/FAILED: unreadable_worker_failure";
                                        }
                                    }
                                }
                            } else {
                                it = list2.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (!Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file2, (String) it.next()), LinkOption.NOFOLLOW_LINKS)) {
                                            strConcat = "REFUSED/FAILED: unreadable_worker_failure";
                                        }
                                    }
                                }
                            }
                            it2 = UnsignedKt.listOf((Object[]) new String[]{"worker.failure", "worker.first-failure", "worker.log"}).iterator();
                            while (it2.hasNext()) {
                                file6 = new File(file2, (String) it2.next());
                                if (Files.isRegularFile(file6.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                                    new FileInputStream(file6).close();
                                    objCreateFailure4 = Unit.INSTANCE;
                                    if (objCreateFailure4 instanceof Result.Failure) {
                                        file6.delete();
                                    }
                                }
                            }
                            str8 = null;
                        } else {
                            if (zIsVivo) {
                                file7 = new File(file2, "vivo.postfix.failed");
                                if (Files.isRegularFile(file7.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                                    objCreateFailure5 = FilesKt.readText(file7, Charsets.UTF_8);
                                    if (Result.m691exceptionOrNullimpl(objCreateFailure5) != null) {
                                        objCreateFailure5 = "unreadable_vivo_postfix_failed";
                                    }
                                    str10 = (String) objCreateFailure5;
                                    if (!StringsKt.isBlank(str10)) {
                                        strConcat = "REFUSED/FAILED: vivo_postfix_failed\n".concat(str10);
                                    }
                                }
                            }
                            str8 = null;
                        }
                    }
                    str8 = strConcat;
                } else if (z20) {
                    list2 = CmtopusTimeline.POST_WRITE_OR_ADMITTED_MARKERS;
                    if (list2 != null) {
                        it = list2.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (!Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file2, (String) it.next()), LinkOption.NOFOLLOW_LINKS)) {
                                    strConcat = "REFUSED/FAILED: unreadable_worker_failure";
                                    str8 = strConcat;
                                }
                            }
                        }
                    } else {
                        it = list2.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (!Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file2, (String) it.next()), LinkOption.NOFOLLOW_LINKS)) {
                                    strConcat = "REFUSED/FAILED: unreadable_worker_failure";
                                    str8 = strConcat;
                                }
                            }
                        }
                    }
                    it2 = UnsignedKt.listOf((Object[]) new String[]{"worker.failure", "worker.first-failure", "worker.log"}).iterator();
                    while (it2.hasNext()) {
                        file6 = new File(file2, (String) it2.next());
                        if (Files.isRegularFile(file6.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                            new FileInputStream(file6).close();
                            objCreateFailure4 = Unit.INSTANCE;
                            if (objCreateFailure4 instanceof Result.Failure) {
                                file6.delete();
                            }
                        }
                    }
                    str8 = null;
                } else {
                    if (zIsVivo) {
                        file7 = new File(file2, "vivo.postfix.failed");
                        if (Files.isRegularFile(file7.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                            objCreateFailure5 = FilesKt.readText(file7, Charsets.UTF_8);
                            if (Result.m691exceptionOrNullimpl(objCreateFailure5) != null) {
                                objCreateFailure5 = "unreadable_vivo_postfix_failed";
                            }
                            str10 = (String) objCreateFailure5;
                            if (!StringsKt.isBlank(str10)) {
                                strConcat = "REFUSED/FAILED: vivo_postfix_failed\n".concat(str10);
                                str8 = strConcat;
                            }
                        }
                    }
                    str8 = null;
                }
            } else {
                if (zIsVivo) {
                    file7 = new File(file2, "vivo.postfix.failed");
                    if (Files.isRegularFile(file7.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                        objCreateFailure5 = FilesKt.readText(file7, Charsets.UTF_8);
                        if (Result.m691exceptionOrNullimpl(objCreateFailure5) != null) {
                            objCreateFailure5 = "unreadable_vivo_postfix_failed";
                        }
                        str10 = (String) objCreateFailure5;
                        if (!StringsKt.isBlank(str10)) {
                            strConcat = "REFUSED/FAILED: vivo_postfix_failed\n".concat(str10);
                            str8 = strConcat;
                        }
                    }
                }
                str8 = null;
            }
            if (zIsRegularFile) {
                zCleanupSettled = SimUpgrade.cleanupSettled(file2);
            } else {
                zCleanupSettled = false;
            }
            boolean zAwaitingCommitAutoRetire$default3 = zIsRegularFile ? SimUpgrade.awaitingCommitAutoRetire$default(file2) : false;
            if (zIsRegularFile) {
                str9 = "";
            } else {
                str9 = "";
            }
            if (zIsRegularFile) {
                keepPostbootSummary = TuplesKt.readKeepPostbootSummary(file2, romProfile, zIsArchivedSpaceTrial);
            } else {
                keepPostbootSummary = new KeepPostbootSummary();
            }
            return new SessionDiskSnapshot(file2, true, zIsRegularFile, z214, z12, true, name8, str2, i3, zIsRegularFile, z215, zIsRegular, zRebootPending3, zBooleanValue, z7, engineResume2, z216, z23, z15, z27, z16, zCanCleanupSnapshot3, z17, zRescueChoiceEditable3, lValueOf, z19, zMatches3, zIsArchivedSpaceTrial, z11, z4, z5, z3, z6, cleanRecovery2, ledgerVerdictProject2, targetOem, zIsVivoArbConfirmed2, zIsPackageReady2, z13, sessionReceipt, serviceReceiptRefreshExpiry$default3, zIsRegular6, str15, z217, z218, zContainsKey7, z8, z9, zIsRegular7, str4, str7, str6, j4, set4, zContainsKey8, zContainsKey9, str8, zCleanupSettled, zAwaitingCommitAutoRetire$default3, str9, keepPostbootSummary);
        }
        z12 = z2;
        z13 = false;
        ServiceReceipt serviceReceiptRefreshExpiry$default4 = ServiceClient.Companion.refreshExpiry$default(file2, 6);
        boolean zIsRegular8 = UnsignedKt.getFacts(ledgerVerdictProject2).isRegular("access-recovery.blocked");
        String str16 = UnsignedKt.getFacts(ledgerVerdictProject2).dataPolicy;
        zIsRegular = UnsignedKt.getFacts(ledgerVerdictProject2).isRegular("reboot.blocked");
        if (zIsRegular) {
            str4 = "";
        } else {
            str4 = "";
        }
        String name10 = file2.getName();
        name10.getClass();
        zIsArchivedSpaceTrial = HistoricalSessionPolicy.isArchivedSpaceTrial(romProfile, name10);
        str5 = ledgerVerdictProject2.rawStatusJsonText;
        j = 0;
        if (romProfile.getOemEngine()) {
            str6 = str5;
            i2 = i;
            cleanRecovery2 = cleanRecovery;
            diskEntryMeta = (DiskEntryMeta) UnsignedKt.getFacts(ledgerVerdictProject2).entries.get("worker.requested");
            if (diskEntryMeta != null) {
                j = diskEntryMeta.mtimeMs;
            }
        } else {
            str6 = str5;
            i2 = i;
            cleanRecovery2 = cleanRecovery;
            diskEntryMeta = (DiskEntryMeta) UnsignedKt.getFacts(ledgerVerdictProject2).entries.get("worker.requested");
            if (diskEntryMeta != null) {
                j = diskEntryMeta.mtimeMs;
            }
        }
        long j5 = j;
        if (sessionReceipt != null) {
            list = romProfile.images;
        } else {
            list = romProfile.images;
        }
        if (romProfile.getSimUpgrade()) {
            i3 = i2;
            set = EmptySet.INSTANCE;
        } else {
            i3 = i2;
            set = EmptySet.INSTANCE;
        }
        Set set5 = set;
        String name11 = file2.getName();
        name11.getClass();
        Path path4 = new File(file2, "target-fingerprint.seen").toPath();
        linkOption = LinkOption.NOFOLLOW_LINKS;
        boolean z219 = !Files.notExists(path4, linkOption);
        boolean zRebootPending4 = JobStore.rebootPending(file2);
        file3 = new File(file2, "art.restart.boot");
        if (!Files.notExists(file3.toPath(), linkOption)) {
            if (Files.isRegularFile(file3.toPath(), linkOption)) {
                length = file3.length();
                if (1 <= length) {
                    text = FilesKt.readText(file3, Charsets.UTF_8);
                    patternCompile = Pattern.compile("[0-9]{1,10}");
                    patternCompile.getClass();
                    if (patternCompile.matcher(text).matches()) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    i4 = Integer.parseInt(text);
                    if (i4 >= 0) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    if (i5 <= i4) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    objCreateFailure = Boolean.valueOf(z14);
                    obj = Boolean.TRUE;
                    if (objCreateFailure instanceof Result.Failure) {
                        objCreateFailure = obj;
                    }
                    zBooleanValue = ((Boolean) objCreateFailure).booleanValue();
                }
            }
            throw new IllegalArgumentException("Failed requirement.");
        }
        zBooleanValue = false;
        boolean z2110 = ledgerVerdictProject2.canCancelEngine;
        if (romProfile.getOemEngine()) {
            z15 = false;
        } else {
            z15 = false;
        }
        if (z8) {
        }
        if (z9) {
            z16 = false;
        } else {
            z16 = false;
        }
        boolean zCanCleanupSnapshot4 = jobStore.canCleanupSnapshot(file2);
        if (z10) {
            z17 = false;
        } else {
            z17 = false;
        }
        SimUpgrade simUpgrade9 = JobStore.Companion;
        boolean zRescueChoiceEditable4 = SimUpgrade.rescueChoiceEditable(romProfile, file2);
        HistoricalSessionPolicy historicalSessionPolicy8 = HistoricalSessionPolicy.INSTANCE;
        if (Intrinsics.areEqual(file2.getName(), "99559a68-bd62-4096-85de-9340ccd4c2b9")) {
            z19 = true;
        } else {
            if (new File(file2, ObjectListKt$$ExternalSyntheticOutline0.m("boot-check-", i5, ".requested")).exists()) {
                file4 = new File(file2, "boot-diagnostic.json");
                if (Files.isRegularFile(file4.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                    length2 = file4.length();
                    if (1 <= length2) {
                        objCreateFailure2 = new JSONObject(FilesKt.readText(file4, Charsets.UTF_8));
                        if (objCreateFailure2 instanceof Result.Failure) {
                            objCreateFailure2 = null;
                        }
                        jSONObject = (JSONObject) objCreateFailure2;
                        if (jSONObject == null) {
                        }
                        z18 = false;
                    }
                }
                throw new IllegalStateException("Check failed.");
            }
            z18 = true;
            z19 = z18;
        }
        HistoricalSessionPolicy historicalSessionPolicy9 = HistoricalSessionPolicy.INSTANCE;
        String name12 = file2.getName();
        name12.getClass();
        boolean zMatches4 = Trace.matches(name12, romProfile, deviceInfo, i5);
        boolean z2111 = ledgerVerdictProject2.hasProbeBoot;
        boolean z2112 = ledgerVerdictProject2.hasEngineJournal;
        RawJobDiskFacts facts11 = UnsignedKt.getFacts(ledgerVerdictProject2);
        facts11.getClass();
        boolean zContainsKey10 = facts11.entries.containsKey("engine.cancel.intent");
        boolean zIsRegular9 = UnsignedKt.getFacts(ledgerVerdictProject2).isRegular("x9u-verify.json");
        boundedJson = TuplesKt.readBoundedJson(file2, "probe.json", 16384);
        if (boundedJson != null) {
            strOptString = boundedJson.optString("sourceFingerprint");
        } else {
            strOptString = null;
        }
        if (strOptString == null) {
            str7 = "";
        } else {
            str7 = strOptString;
        }
        RawJobDiskFacts facts12 = UnsignedKt.getFacts(ledgerVerdictProject2);
        facts12.getClass();
        boolean zContainsKey11 = facts12.entries.containsKey("quarantine.ok");
        RawJobDiskFacts facts13 = UnsignedKt.getFacts(ledgerVerdictProject2);
        facts13.getClass();
        boolean zContainsKey12 = facts13.entries.containsKey("verified.ok");
        zIsVivo = romProfile.isVivo();
        List list6 = CmtopusTimeline.EVENT_NAMES;
        file5 = new File(file2, "worker.failure");
        if (Files.isRegularFile(file5.toPath(), LinkOption.NOFOLLOW_LINKS)) {
            objCreateFailure3 = FilesKt.readText(file5, Charsets.UTF_8);
            z20 = objCreateFailure3 instanceof Result.Failure;
            if (z20) {
                objCreateFailure3 = null;
            }
            strConcat = (String) objCreateFailure3;
            if (strConcat == null) {
                if (StringsKt.isBlank(strConcat)) {
                    strConcat = null;
                }
                if (strConcat == null) {
                    if (z20) {
                        list2 = CmtopusTimeline.POST_WRITE_OR_ADMITTED_MARKERS;
                        if (list2 != null) {
                            it = list2.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (!Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file2, (String) it.next()), LinkOption.NOFOLLOW_LINKS)) {
                                        strConcat = "REFUSED/FAILED: unreadable_worker_failure";
                                    }
                                }
                            }
                        } else {
                            it = list2.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (!Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file2, (String) it.next()), LinkOption.NOFOLLOW_LINKS)) {
                                        strConcat = "REFUSED/FAILED: unreadable_worker_failure";
                                    }
                                }
                            }
                        }
                        it2 = UnsignedKt.listOf((Object[]) new String[]{"worker.failure", "worker.first-failure", "worker.log"}).iterator();
                        while (it2.hasNext()) {
                            file6 = new File(file2, (String) it2.next());
                            if (Files.isRegularFile(file6.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                                new FileInputStream(file6).close();
                                objCreateFailure4 = Unit.INSTANCE;
                                if (objCreateFailure4 instanceof Result.Failure) {
                                    file6.delete();
                                }
                            }
                        }
                        str8 = null;
                    } else {
                        if (zIsVivo) {
                            file7 = new File(file2, "vivo.postfix.failed");
                            if (Files.isRegularFile(file7.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                                objCreateFailure5 = FilesKt.readText(file7, Charsets.UTF_8);
                                if (Result.m691exceptionOrNullimpl(objCreateFailure5) != null) {
                                    objCreateFailure5 = "unreadable_vivo_postfix_failed";
                                }
                                str10 = (String) objCreateFailure5;
                                if (!StringsKt.isBlank(str10)) {
                                    strConcat = "REFUSED/FAILED: vivo_postfix_failed\n".concat(str10);
                                }
                            }
                        }
                        str8 = null;
                    }
                }
                str8 = strConcat;
            } else if (z20) {
                list2 = CmtopusTimeline.POST_WRITE_OR_ADMITTED_MARKERS;
                if (list2 != null) {
                    it = list2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (!Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file2, (String) it.next()), LinkOption.NOFOLLOW_LINKS)) {
                                strConcat = "REFUSED/FAILED: unreadable_worker_failure";
                                str8 = strConcat;
                            }
                        }
                    }
                } else {
                    it = list2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (!Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file2, (String) it.next()), LinkOption.NOFOLLOW_LINKS)) {
                                strConcat = "REFUSED/FAILED: unreadable_worker_failure";
                                str8 = strConcat;
                            }
                        }
                    }
                }
                it2 = UnsignedKt.listOf((Object[]) new String[]{"worker.failure", "worker.first-failure", "worker.log"}).iterator();
                while (it2.hasNext()) {
                    file6 = new File(file2, (String) it2.next());
                    if (Files.isRegularFile(file6.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                        new FileInputStream(file6).close();
                        objCreateFailure4 = Unit.INSTANCE;
                        if (objCreateFailure4 instanceof Result.Failure) {
                            file6.delete();
                        }
                    }
                }
                str8 = null;
            } else {
                if (zIsVivo) {
                    file7 = new File(file2, "vivo.postfix.failed");
                    if (Files.isRegularFile(file7.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                        objCreateFailure5 = FilesKt.readText(file7, Charsets.UTF_8);
                        if (Result.m691exceptionOrNullimpl(objCreateFailure5) != null) {
                            objCreateFailure5 = "unreadable_vivo_postfix_failed";
                        }
                        str10 = (String) objCreateFailure5;
                        if (!StringsKt.isBlank(str10)) {
                            strConcat = "REFUSED/FAILED: vivo_postfix_failed\n".concat(str10);
                            str8 = strConcat;
                        }
                    }
                }
                str8 = null;
            }
        } else {
            if (zIsVivo) {
                file7 = new File(file2, "vivo.postfix.failed");
                if (Files.isRegularFile(file7.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                    objCreateFailure5 = FilesKt.readText(file7, Charsets.UTF_8);
                    if (Result.m691exceptionOrNullimpl(objCreateFailure5) != null) {
                        objCreateFailure5 = "unreadable_vivo_postfix_failed";
                    }
                    str10 = (String) objCreateFailure5;
                    if (!StringsKt.isBlank(str10)) {
                        strConcat = "REFUSED/FAILED: vivo_postfix_failed\n".concat(str10);
                        str8 = strConcat;
                    }
                }
            }
            str8 = null;
        }
        if (zIsRegularFile) {
            zCleanupSettled = SimUpgrade.cleanupSettled(file2);
        } else {
            zCleanupSettled = false;
        }
        boolean zAwaitingCommitAutoRetire$default4 = zIsRegularFile ? SimUpgrade.awaitingCommitAutoRetire$default(file2) : false;
        if (zIsRegularFile) {
            str9 = "";
        } else {
            str9 = "";
        }
        if (zIsRegularFile) {
            keepPostbootSummary = TuplesKt.readKeepPostbootSummary(file2, romProfile, zIsArchivedSpaceTrial);
        } else {
            keepPostbootSummary = new KeepPostbootSummary();
        }
        return new SessionDiskSnapshot(file2, true, zIsRegularFile, z214, z12, true, name11, str2, i3, zIsRegularFile, z219, zIsRegular, zRebootPending4, zBooleanValue, z7, engineResume2, z2110, z23, z15, z27, z16, zCanCleanupSnapshot4, z17, zRescueChoiceEditable4, lValueOf, z19, zMatches4, zIsArchivedSpaceTrial, z11, z4, z5, z3, z6, cleanRecovery2, ledgerVerdictProject2, targetOem, zIsVivoArbConfirmed2, zIsPackageReady2, z13, sessionReceipt, serviceReceiptRefreshExpiry$default4, zIsRegular8, str16, z2111, z2112, zContainsKey10, z8, z9, zIsRegular9, str4, str7, str6, j5, set5, zContainsKey11, zContainsKey12, str8, zCleanupSettled, zAwaitingCommitAutoRetire$default4, str9, keepPostbootSummary);
    }

    /* JADX WARN: Code duplicated, block: B:131:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:139:0x01d6  */
    public final FileDelta readFileDelta(File file, FileCursor fileCursor) {
        Object objCreateFailure;
        boolean z;
        boolean z2;
        long j;
        boolean z3;
        Object objCreateFailure2;
        int i;
        String str;
        List list;
        Object obj;
        Object obj2;
        FileTime fileTimeLastModifiedTime;
        boolean zIsFile = file.isFile();
        EmptyList emptyList = EmptyList.INSTANCE;
        if (!zIsFile) {
            if (fileCursor.committedOffset <= 0 && fileCursor.lastLength <= 0 && fileCursor.tentativeEntries.isEmpty()) {
                return new FileDelta(false, false, 0L, emptyList, null);
            }
            fileCursor.clear();
            return new FileDelta(true, true, 0L, emptyList, null);
        }
        try {
            objCreateFailure = Files.readAttributes(file.toPath(), (Class<Object>) BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = null;
        }
        BasicFileAttributes basicFileAttributes = (BasicFileAttributes) objCreateFailure;
        long size = basicFileAttributes != null ? basicFileAttributes.size() : file.length();
        long jLastModified = (basicFileAttributes == null || (fileTimeLastModifiedTime = basicFileAttributes.lastModifiedTime()) == null) ? file.lastModified() : fileTimeLastModifiedTime.toMillis();
        Object objFileKey = basicFileAttributes != null ? basicFileAttributes.fileKey() : null;
        int i2 = 0;
        boolean z4 = size < fileCursor.committedOffset || !(objFileKey == null || (obj2 = fileCursor.fileKey) == null || objFileKey.equals(obj2));
        if (!z4 && size == fileCursor.lastLength && jLastModified == fileCursor.lastModified && (objFileKey == null || (obj = fileCursor.fileKey) == null || objFileKey.equals(obj))) {
            return new FileDelta(false, false, 0L, emptyList, null);
        }
        if (z4) {
            fileCursor.clear();
            z = true;
        } else {
            z = false;
        }
        if (size == 0) {
            fileCursor.lastLength = 0L;
            fileCursor.lastModified = jLastModified;
            fileCursor.fileKey = objFileKey;
            return new FileDelta(true, z, 0L, emptyList, null);
        }
        long j2 = fileCursor.committedOffset;
        if (size - j2 > 524288) {
            fileCursor.clear();
            long j3 = size - 524288;
            if (j3 < 0) {
                j3 = 0;
            }
            z2 = true;
            j = j3;
            z3 = j3 > 0;
        } else {
            z2 = z;
            j = j2;
            z3 = false;
        }
        long j4 = size - j;
        int i3 = (int) (j4 >= 0 ? j4 : 0L);
        if (i3 == 0) {
            fileCursor.lastLength = size;
            fileCursor.lastModified = jLastModified;
            fileCursor.fileKey = objFileKey;
            return new FileDelta(z2, z2, 0L, emptyList, null);
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            try {
                randomAccessFile.seek(j);
                byte[] bArr = new byte[i3];
                int i4 = 0;
                while (i4 < i3) {
                    int i5 = randomAccessFile.read(bArr, i4, i3 - i4);
                    if (i5 < 0) {
                        break;
                    }
                    i4 += i5;
                }
                byte[] bArrCopyOf = i4 == i3 ? bArr : Arrays.copyOf(bArr, i4);
                randomAccessFile.close();
                objCreateFailure2 = bArrCopyOf;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    ResultKt.closeFinally(randomAccessFile, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            objCreateFailure2 = ResultKt.createFailure(th4);
        }
        if (Result.m691exceptionOrNullimpl(objCreateFailure2) != null) {
            return new FileDelta(false, false, 0L, emptyList, null);
        }
        byte[] bArr2 = (byte[]) objCreateFailure2;
        long length = bArr2.length;
        if (z3) {
            int length2 = bArr2.length;
            int i6 = 0;
            i = -1;
            while (true) {
                if (i6 >= length2) {
                    i6 = -1;
                    break;
                }
                if (10 == bArr2[i6]) {
                    break;
                }
                i6++;
            }
            if (i6 >= 0) {
                i2 = i6 + 1;
            }
        } else {
            i = -1;
        }
        int length3 = bArr2.length - 1;
        if (length3 < 0) {
            length3 = i;
            break;
        }
        while (true) {
            int i7 = length3 - 1;
            if (10 == bArr2[length3]) {
                break;
            }
            if (i7 < 0) {
                length3 = i;
                break;
            }
            length3 = i7;
        }
        if (length3 >= i2) {
            int i8 = length3 + 1;
            Charset charset = Charsets.UTF_8;
            List list2 = SequencesKt.toList(new FilteringSequence(StringsKt.lineSequence(new String(bArr2, i2, i8 - i2, charset)), true, new RootLog$$ExternalSyntheticLambda0((byte) 9)));
            fileCursor.committedOffset = ((long) i8) + j;
            if (i8 < bArr2.length) {
                str = new String(bArr2, i8, bArr2.length - i8, charset);
                if (StringsKt.isBlank(str)) {
                    str = null;
                }
            } else {
                str = null;
            }
            list = list2;
        } else {
            if (i2 < bArr2.length) {
                String str2 = new String(bArr2, i2, bArr2.length - i2, Charsets.UTF_8);
                if (StringsKt.isBlank(str2)) {
                    str = null;
                } else {
                    str = str2;
                }
            } else {
                str = null;
            }
            if (z3 && bArr2.length > 0) {
                fileCursor.committedOffset = j + length;
            }
            list = emptyList;
        }
        String str3 = str;
        fileCursor.lastLength = j + length;
        fileCursor.lastModified = jLastModified;
        fileCursor.fileKey = objFileKey;
        return new FileDelta(true, z2, length, list, str3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object tailLogs(File file, boolean z, ContinuationImpl continuationImpl) {
        C00961 c00961;
        MutexImpl mutexImpl;
        if (continuationImpl instanceof C00961) {
            c00961 = (C00961) continuationImpl;
            int i = c00961.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00961.label = i - Integer.MIN_VALUE;
            } else {
                c00961 = new C00961(continuationImpl);
            }
        } else {
            c00961 = new C00961(continuationImpl);
        }
        Object obj = c00961.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = c00961.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            mutexImpl = this.storeMutex;
            c00961.L$0 = file;
            c00961.L$1 = mutexImpl;
            c00961.Z$0 = z;
            c00961.label = 1;
            if (mutexImpl.lock(c00961) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = c00961.Z$0;
            MutexImpl mutexImpl2 = c00961.L$1;
            File file2 = c00961.L$0;
            ResultKt.throwOnFailure(obj);
            mutexImpl = mutexImpl2;
            file = file2;
        }
        try {
            return tailLogsInternal(file, z);
        } finally {
            mutexImpl.unlock(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final LogTailResult tailLogsInternal(File file, boolean z) {
        Object objCreateFailure;
        long j;
        boolean z2;
        boolean z3;
        boolean z4;
        long j2;
        LogTailResult logTailResult;
        SessionStateStore sessionStateStore = this;
        boolean z5 = z;
        synchronized (sessionStateStore.cacheLock) {
            try {
                try {
                    objCreateFailure = file.getCanonicalPath();
                } catch (Throwable th) {
                    objCreateFailure = ResultKt.createFailure(th);
                }
                if (Result.m691exceptionOrNullimpl(objCreateFailure) != null) {
                    objCreateFailure = file.getAbsolutePath();
                }
                String str = (String) objCreateFailure;
                LogTailCursor logTailCursor = sessionStateStore.logCursor;
                if (logTailCursor == null) {
                    str.getClass();
                    logTailCursor = new LogTailCursor(str, z5);
                    sessionStateStore.logCursor = logTailCursor;
                } else {
                    if (!logTailCursor.targetPath.equals(str) || logTailCursor.simUpgrade != z5) {
                        logTailCursor = null;
                    }
                    if (logTailCursor == null) {
                        str.getClass();
                        logTailCursor = new LogTailCursor(str, z5);
                        sessionStateStore.logCursor = logTailCursor;
                    }
                }
                LogTailCursor logTailCursor2 = logTailCursor;
                File file2 = new File(file, "app-log.jsonl");
                File file3 = new File(file, "worker.log");
                FileDelta fileDelta = sessionStateStore.readFileDelta(file2, logTailCursor2.appCursor);
                boolean z6 = true;
                boolean z7 = false;
                if (fileDelta.changed) {
                    j = fileDelta.bytesRead;
                    if (fileDelta.reset) {
                        logTailCursor2.appCursor.lastEventKey = "";
                    }
                    sessionStateStore.ingestAppLines(fileDelta.completeLines, logTailCursor2.appCursor, z5, false);
                    logTailCursor2.appCursor.tentativeEntries.clear();
                    String str2 = fileDelta.trailingIncompleteLine;
                    if (str2 != null) {
                        sessionStateStore.ingestAppLines(UnsignedKt.listOf(str2), logTailCursor2.appCursor, z5, true);
                    }
                    z2 = true;
                } else {
                    j = 0;
                    z2 = false;
                }
                FileDelta fileDelta2 = sessionStateStore.readFileDelta(file3, logTailCursor2.workerCursor);
                if (fileDelta2.changed) {
                    long j3 = j + fileDelta2.bytesRead;
                    if (fileDelta2.reset) {
                        FileCursor fileCursor = logTailCursor2.workerCursor;
                        fileCursor.lastEventKey = "";
                        fileCursor.workerPid = 0;
                        fileCursor.mappedImages.clear();
                    }
                    List list = fileDelta2.completeLines;
                    FileCursor fileCursor2 = logTailCursor2.workerCursor;
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        sessionStateStore.ingestMessage(0L, (String) it.next(), true, null, true, fileCursor2, z5, z7);
                        sessionStateStore = this;
                        z5 = z;
                        z7 = z7;
                    }
                    z3 = z7;
                    logTailCursor2.workerCursor.tentativeEntries.clear();
                    String str3 = fileDelta2.trailingIncompleteLine;
                    if (str3 != null) {
                        List listListOf = UnsignedKt.listOf(str3);
                        FileCursor fileCursor3 = logTailCursor2.workerCursor;
                        Iterator it2 = listListOf.iterator();
                        while (it2.hasNext()) {
                            boolean z8 = z6;
                            ingestMessage(0L, (String) it2.next(), true, null, true, fileCursor3, z, z8);
                            z6 = z8;
                        }
                    }
                    z4 = z6;
                    j2 = j3;
                } else {
                    z3 = false;
                    z4 = z2;
                    j2 = j;
                }
                if (z4) {
                    FileCursor fileCursor4 = logTailCursor2.appCursor;
                    int size = fileCursor4.committedSimple.size + fileCursor4.committedTechnical.size + fileCursor4.tentativeEntries.size();
                    FileCursor fileCursor5 = logTailCursor2.workerCursor;
                    ArrayList arrayList = new ArrayList(size + fileCursor5.committedSimple.size + fileCursor5.committedTechnical.size + fileCursor5.tentativeEntries.size());
                    arrayList.addAll(logTailCursor2.appCursor.committedSimple);
                    arrayList.addAll(logTailCursor2.appCursor.committedTechnical);
                    arrayList.addAll(logTailCursor2.appCursor.tentativeEntries);
                    arrayList.addAll(logTailCursor2.workerCursor.committedSimple);
                    arrayList.addAll(logTailCursor2.workerCursor.committedTechnical);
                    arrayList.addAll(logTailCursor2.workerCursor.tentativeEntries);
                    List listSortedWith = CollectionsKt.sortedWith(arrayList, new RuntimeStore$profiles$$inlined$sortedBy$1((byte) 9));
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith));
                    Iterator it3 = listSortedWith.iterator();
                    while (it3.hasNext()) {
                        arrayList2.add(((ParsedLogEntry) it3.next()).line);
                    }
                    ArrayList arrayList3 = new ArrayList();
                    int size2 = arrayList2.size();
                    int i = z3;
                    while (i < size2) {
                        Object obj = arrayList2.get(i);
                        i++;
                        if (!((LogLine) obj).advanced) {
                            arrayList3.add(obj);
                        }
                    }
                    Set set = CollectionsKt.toSet(CollectionsKt.takeLast(250, arrayList3));
                    ArrayList arrayList4 = new ArrayList();
                    int size3 = arrayList2.size();
                    int i2 = z3;
                    while (i2 < size3) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        if (((LogLine) obj2).advanced) {
                            arrayList4.add(obj2);
                        }
                    }
                    Set set2 = CollectionsKt.toSet(CollectionsKt.takeLast(250, arrayList4));
                    ArrayList arrayList5 = new ArrayList();
                    int size4 = arrayList2.size();
                    int i3 = z3;
                    while (i3 < size4) {
                        Object obj3 = arrayList2.get(i3);
                        i3++;
                        LogLine logLine = (LogLine) obj3;
                        if (set.contains(logLine) || set2.contains(logLine)) {
                            arrayList5.add(obj3);
                        }
                    }
                    List listDistinct = CollectionsKt.distinct(arrayList5);
                    String str4 = file.getName() + ":" + logTailCursor2.workerCursor.workerPid;
                    Set set3 = CollectionsKt.toSet(logTailCursor2.workerCursor.mappedImages);
                    logTailCursor2.lastRenderedLines = listDistinct;
                    logTailCursor2.lastMappedWorker = str4;
                    logTailCursor2.lastMappedImages = set3;
                    logTailResult = new LogTailResult(listDistinct, str4, set3, true, j2);
                } else {
                    List list2 = logTailCursor2.lastRenderedLines;
                    String str5 = logTailCursor2.lastMappedWorker;
                    if (str5.length() == 0) {
                        str5 = file.getName() + ":" + logTailCursor2.workerCursor.workerPid;
                    }
                    logTailResult = new LogTailResult(list2, str5, logTailCursor2.lastMappedImages, false, 0L);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return logTailResult;
    }
}
