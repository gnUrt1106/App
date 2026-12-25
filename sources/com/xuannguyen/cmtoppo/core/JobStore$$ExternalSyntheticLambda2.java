package com.xuannguyen.cmtoppo.core;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.ParcelFileDescriptor;
import androidx.collection.MutableIntObjectMap;
import androidx.collection.MutableObjectIntMap;
import androidx.collection.ObjectIntMapKt;
import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.BringIntoViewSpec;
import androidx.compose.foundation.gestures.ContentInViewNode;
import androidx.compose.foundation.gestures.UpdatableAnimationState;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.lazy.LazyItemScopeImpl;
import androidx.compose.foundation.lazy.LazyListIntervalContent;
import androidx.compose.foundation.lazy.LazyListItemProviderImpl;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.layout.DefaultLazyKey;
import androidx.compose.foundation.lazy.layout.IntervalList$Interval;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo;
import androidx.compose.foundation.lazy.layout.LazyLayoutKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState;
import androidx.compose.foundation.relocation.BringIntoViewResponderNode;
import androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$5$1;
import androidx.compose.material3.SheetState;
import androidx.compose.material3.SheetValue;
import androidx.compose.material3.TooltipStateImpl;
import androidx.compose.runtime.Anchor;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SlotReader;
import androidx.compose.runtime.SlotWriter;
import androidx.compose.runtime.changelist.ChangeList;
import androidx.compose.runtime.changelist.ComposerChangeListWriter;
import androidx.compose.runtime.changelist.OperationErrorContext;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.AtomicInt;
import androidx.compose.runtime.internal.AwaiterQueue$Awaiter;
import androidx.compose.runtime.tooling.ComposeStackTrace;
import androidx.compose.runtime.tooling.ComposeStackTraceFrame;
import androidx.compose.ui.focus.FocusTargetNode$invalidateFocus$1;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import androidx.compose.ui.unit.IntSize;
import androidx.tracing.Trace;
import com.xuannguyen.cmtoppo.DeviceInfo;
import com.xuannguyen.cmtoppo.ErrorState;
import com.xuannguyen.cmtoppo.MainViewModel;
import com.xuannguyen.cmtoppo.UiText;
import com.xuannguyen.cmtoppo.lab.RemoteLabService;
import com.xuannguyen.cmtoppo.lab.RemoteLabState;
import com.xuannguyen.cmtoppo.lab.RemoteLabUiKt;
import com.xuannguyen.cmtoppo.service.AppUpdate;
import com.xuannguyen.cmtoppo.service.AppUpdateStore;
import com.xuannguyen.cmtoppo.service.ServiceClient;
import com.xuannguyen.cmtoppo.service.UpdateStage;
import com.xuannguyen.cmtoppo.service.UsdtWallet;
import com.xuannguyen.cmtoppo.ui.Cta;
import com.xuannguyen.cmtoppo.ui.JourneyEvent;
import com.xuannguyen.cmtoppo.ui.UiAction;
import com.xuannguyen.cmtoppo.ui.VivoRfHistoryEligibility;
import com.xuannguyen.cmtoppo.ui.WorkflowState;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.invoke.VarHandle;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import javax.crypto.spec.OAEPParameterSpec;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http.StatusLine;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.conscrypt.BuildConfig;
import org.conscrypt.FileClientSessionCache;
import org.conscrypt.ct.CTConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class JobStore$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ JobStore$$ExternalSyntheticLambda2(Object obj, Function1 function1, Object obj2, byte b) {
        this.$r8$classId = b;
        this.f$0 = obj;
        this.f$1 = function1;
        this.f$2 = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0345  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object obj;
        Rect rect;
        int i;
        String strReplaceAll;
        List enginePackages;
        byte b = this.$r8$classId;
        byte b2 = 6;
        byte b3 = 2;
        int i2 = 0;
        Unit unit = Unit.INSTANCE;
        Continuation continuation = null;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                JobStore jobStore = (JobStore) this.f$0;
                File file = (File) this.f$1;
                DeviceInfo deviceInfo = (DeviceInfo) this.f$2;
                SimUpgrade simUpgrade = JobStore.Companion;
                File fileCurrent = jobStore.current();
                RomProfile romProfile = jobStore.profile;
                if (Intrinsics.areEqual(fileCurrent, file) && Files.isDirectory(file.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                    File file2 = new File(file, "source.slot");
                    String string = StringsKt.trim(new String(RetainedWorker.read(file2, 8), Charsets.UTF_8)).toString();
                    String lowerCase = deviceInfo.slot.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    if (Intrinsics.areEqual(string, lowerCase)) {
                        return ResultKt.read(romProfile, file);
                    }
                    if (!ArraysKt.toSet(new String[]{"a", "b"}).contains(string)) {
                        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                        return null;
                    }
                    SimUpgrade.requireObserverRefreshReady$default(simUpgrade, file, null, 6);
                    String[] list = file.list();
                    if (list != null) {
                        int length = list.length;
                        int i3 = 0;
                        while (true) {
                            if (i3 >= length) {
                                Regex regex = SessionLedger.HEX64;
                                if (!SessionLedger.project(SessionLedger.scanDiskFacts(file), new LedgerQuery(null, null, 0, null, "", null, false, null, null, 4079)).oemUpdateStarted) {
                                    List listListOf = UnsignedKt.listOf((Object[]) new String[]{"identity.wire", "approved", "approval.pending", "wipe.authorized", "preflight.ok", "dryrun.boot", "wipe.requested", "wipe.ok", "keep.refused", "install.commit.json", "preload-upgrade.json", "reboot.pending", "vivo.stock.cert", "vivo.local_prop.orig", "vivo.reserved256.orig", "vivo.trust.failed", "vivo.postfix.failed", "vivo.postfix.ok", "vivo.outer.staged", "vivo-backup-meta.json", "vivo.region_switch.started", "vivo.region_switch.ok", "vivo.region_switch.failed", "vivo.sm31.started", "vivo.sm31.ok", "vivo.sm31.failed", "vivo.sm31.finalized.json", "vivo.rf_upgrade.started", "vivo.rf_upgrade.ok", "vivo.rf_upgrade.failed", "vivo.preload_stage2.started", "vivo.preload_stage2.ok", "vivo.preload_stage2.failed", "vivo.cn_camera.started", "vivo.cn_camera.ok", "vivo.cn_camera.failed", "vivo.zalo_audio.started", "vivo.zalo_audio.ok", "vivo.zalo_audio.failed", "vivo.device_notice.started", "vivo.device_notice.ok", "vivo.device_notice.failed"});
                                    if (!listListOf.isEmpty()) {
                                        Iterator it = listListOf.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                break;
                                            }
                                            if (!Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file, (String) it.next()), LinkOption.NOFOLLOW_LINKS)) {
                                                Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                                            }
                                            return null;
                                        }
                                    }
                                    Regex regex2 = RetainedWorker.HEX_64;
                                    byte[] bArr = RetainedWorker.read(new File(file, "profile.sha"), 64);
                                    Charset charset = Charsets.UTF_8;
                                    String str = new String(bArr, charset);
                                    String str2 = romProfile.hash;
                                    String str3 = romProfile.id;
                                    if (!str.equals(str2)) {
                                        obj = null;
                                        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                                        break;
                                    }
                                    JSONObject jSONObject = new JSONObject(new String(RetainedWorker.read(new File(file, "session.json"), 4096), charset));
                                    if (!Intrinsics.areEqual(jSONObject.getString("id"), file.getName()) || !Intrinsics.areEqual(jSONObject.getString("profile"), str3) || !Intrinsics.areEqual(jSONObject.getString("hash"), str2)) {
                                        obj = null;
                                        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                                        break;
                                    }
                                    JSONObject jSONObject2 = new JSONObject(new String(RetainedWorker.read(new File(file, "service.json"), 65536), charset));
                                    if (!Intrinsics.areEqual(jSONObject2.getString("sessionId"), file.getName()) || !Intrinsics.areEqual(jSONObject2.getString("profile"), str3) || !Intrinsics.areEqual(jSONObject2.getString("state"), "ACTIVE") || !Intrinsics.areEqual(jSONObject2.get("runIssued"), Boolean.FALSE)) {
                                        obj = null;
                                        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                                        break;
                                    }
                                    File file3 = new File(file, "license.wire");
                                    if (!Files.notExists(file3.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                                        List listSplit$default = StringsKt.split$default(new String(RetainedWorker.read(file3, 4096), charset), new char[]{'\n'});
                                        if (listSplit$default.size() != 12 || !Intrinsics.areEqual(listSplit$default.get(0), "CMT_LICENSE_1") || ((CharSequence) CollectionsKt.last(listSplit$default)).length() != 0 || !Intrinsics.areEqual(listSplit$default.get(2), str2) || !Intrinsics.areEqual(listSplit$default.get(4), file.getName()) || !Intrinsics.areEqual(listSplit$default.get(8), "root")) {
                                            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                                        }
                                        return null;
                                    }
                                    List listListOf2 = UnsignedKt.listOf((Object[]) new String[]{"session.plan", "session.sha", "resolved-session.json", "data.policy"});
                                    if (!listListOf2.isEmpty()) {
                                        Iterator it2 = listListOf2.iterator();
                                        while (true) {
                                            if (!it2.hasNext()) {
                                                break;
                                            }
                                            if (!Files.isRegularFile(ErrorCode$EnumUnboxingLocalUtility.m(file, (String) it2.next()), LinkOption.NOFOLLOW_LINKS)) {
                                                Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                                                return null;
                                            }
                                        }
                                    }
                                    String str4 = deviceInfo.version;
                                    String lowerCase2 = deviceInfo.slot.toLowerCase(Locale.ROOT);
                                    lowerCase2.getClass();
                                    SessionReceipt vivo = ResultKt.parseVivo(file, romProfile, lowerCase2);
                                    String str5 = deviceInfo.fingerprint;
                                    if (StringsKt.isBlank(str5) || !Intrinsics.areEqual(vivo.sourceFingerprint, str5) || StringsKt.isBlank(str4) || !Intrinsics.areEqual(vivo.sourceVersion, str4)) {
                                        obj = null;
                                        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                                        break;
                                    }
                                    SimUpgrade.atomic(file2, lowerCase.concat("\n"));
                                    StringBuilder sb = new StringBuilder("VIVO_PREPARE_SOURCE_SLOT_REFRESH previous=");
                                    sb.append(string);
                                    JobStore.log$default(jobStore, file, ObjectListKt$$ExternalSyntheticOutline0.m(sb, " current=", lowerCase), null, 8);
                                    return ResultKt.read(romProfile, file);
                                }
                                obj = null;
                                Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                                break;
                            }
                            String str6 = list[i3];
                            str6.getClass();
                            if (!StringsKt__StringsJVMKt.startsWith(str6, "engine.", false) || str6.equals("engine.approval")) {
                                i3++;
                            } else {
                                obj = null;
                            }
                        }
                    } else {
                        obj = null;
                    }
                    Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                } else {
                    obj = null;
                    Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                }
                return obj;
            case 1:
                ContentInViewNode contentInViewNode = (ContentInViewNode) this.f$0;
                UpdatableAnimationState updatableAnimationState = (UpdatableAnimationState) this.f$1;
                BringIntoViewSpec bringIntoViewSpec = (BringIntoViewSpec) this.f$2;
                LazyLayoutBeyondBoundsInfo lazyLayoutBeyondBoundsInfo = contentInViewNode.bringIntoViewRequests;
                while (true) {
                    MutableVector mutableVector = lazyLayoutBeyondBoundsInfo.beyondBoundsItems;
                    int i4 = mutableVector.size;
                    if (i4 == 0) {
                        break;
                    }
                    if (i4 == 0) {
                        ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m("MutableVector is empty.");
                        return null;
                    }
                    Rect rect2 = (Rect) ((ContentInViewNode.Request) mutableVector.content[i4 - 1]).currentBounds.invoke();
                    if (!(rect2 == null ? true : ContentInViewNode.m51isMaxVisibleEQwtKw$default(contentInViewNode, rect2, 0L, 0L, 3))) {
                        break;
                    }
                    MutableVector mutableVector2 = lazyLayoutBeyondBoundsInfo.beyondBoundsItems;
                    ((ContentInViewNode.Request) mutableVector2.removeAt(mutableVector2.size - 1)).continuation.resumeWith(unit);
                }
                if (contentInViewNode.trackingFocusedChild && (rect = (Rect) contentInViewNode.getFocusedRect.invoke()) != null && ContentInViewNode.m51isMaxVisibleEQwtKw$default(contentInViewNode, rect, 0L, 0L, 3)) {
                    contentInViewNode.trackingFocusedChild = false;
                }
                updatableAnimationState.value = contentInViewNode.m52calculateScrollDeltaI_oMVgE(bringIntoViewSpec, 0L);
                return unit;
            case 2:
                DerivedSnapshotState derivedSnapshotState = (DerivedSnapshotState) this.f$0;
                LazyListState lazyListState = (LazyListState) this.f$1;
                LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) this.f$2;
                LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) derivedSnapshotState.getValue();
                IntRange intRange = (IntRange) ((LazyLayoutNearestRangeState) lazyListState.scrollPosition.this$0).getValue();
                StatusLine statusLine = new StatusLine((byte) 2);
                StatusLine statusLine2 = lazyListIntervalContent.intervals;
                int i5 = intRange.first;
                if (i5 < 0) {
                    InlineClassHelperKt.throwIllegalStateException("negative nearestRange.first");
                }
                int iMin = Math.min(intRange.last, statusLine2.code - 1);
                if (iMin < i5) {
                    MutableObjectIntMap mutableObjectIntMap = ObjectIntMapKt.EmptyObjectIntMap;
                    mutableObjectIntMap.getClass();
                    statusLine.protocol = mutableObjectIntMap;
                    statusLine.message = new Object[0];
                    statusLine.code = 0;
                } else {
                    int i6 = (iMin - i5) + 1;
                    statusLine.message = new Object[i6];
                    statusLine.code = i5;
                    MutableObjectIntMap mutableObjectIntMap2 = new MutableObjectIntMap(i6);
                    MutableVector mutableVector3 = (MutableVector) statusLine2.protocol;
                    if (i5 < 0 || i5 >= statusLine2.code) {
                        StringBuilder sbM2m = ObjectListKt$$ExternalSyntheticOutline0.m2m("Index ", i5, ", size ");
                        sbM2m.append(statusLine2.code);
                        InlineClassHelperKt.throwIndexOutOfBoundsException(sbM2m.toString());
                    }
                    if (iMin < 0 || iMin >= statusLine2.code) {
                        StringBuilder sbM2m2 = ObjectListKt$$ExternalSyntheticOutline0.m2m("Index ", iMin, ", size ");
                        sbM2m2.append(statusLine2.code);
                        InlineClassHelperKt.throwIndexOutOfBoundsException(sbM2m2.toString());
                    }
                    if (iMin < i5) {
                        InlineClassHelperKt.throwIllegalArgumentException("toIndex (" + iMin + ") should be not smaller than fromIndex (" + i5 + ')');
                    }
                    int iBinarySearch = LazyLayoutKt.binarySearch(i5, mutableVector3);
                    int i7 = ((IntervalList$Interval) mutableVector3.content[iBinarySearch]).startIndex;
                    while (i7 <= iMin) {
                        IntervalList$Interval intervalList$Interval = (IntervalList$Interval) mutableVector3.content[iBinarySearch];
                        ArtPolicy$$ExternalSyntheticLambda4 artPolicy$$ExternalSyntheticLambda4 = (ArtPolicy$$ExternalSyntheticLambda4) intervalList$Interval.value.values;
                        int i8 = intervalList$Interval.startIndex;
                        int iMax = Math.max(i5, i8);
                        int iMin2 = Math.min(iMin, i8);
                        if (iMax <= iMin2) {
                            while (true) {
                                Object defaultLazyKey = artPolicy$$ExternalSyntheticLambda4 != null ? artPolicy$$ExternalSyntheticLambda4.f$0 : new DefaultLazyKey(iMax);
                                mutableObjectIntMap2.set(iMax, defaultLazyKey);
                                ((Object[]) statusLine.message)[iMax - statusLine.code] = defaultLazyKey;
                                if (iMax != iMin2) {
                                    iMax++;
                                }
                            }
                        }
                        i7++;
                        iBinarySearch++;
                    }
                    statusLine.protocol = mutableObjectIntMap2;
                }
                VarHandle.storeStoreFence();
                LazyListItemProviderImpl lazyListItemProviderImpl = new LazyListItemProviderImpl();
                lazyListItemProviderImpl.state = lazyListState;
                lazyListItemProviderImpl.intervalContent = lazyListIntervalContent;
                lazyListItemProviderImpl.itemScope = lazyItemScopeImpl;
                lazyListItemProviderImpl.keyIndexMap = statusLine;
                VarHandle.storeStoreFence();
                return lazyListItemProviderImpl;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                BringIntoViewResponderNode bringIntoViewResponderNode = (BringIntoViewResponderNode) this.f$0;
                Rect rectBringIntoView$localRect = BringIntoViewResponderNode.bringIntoView$localRect(bringIntoViewResponderNode, (NodeCoordinator) this.f$1, (FocusTargetNode$invalidateFocus$1) this.f$2);
                if (rectBringIntoView$localRect == null) {
                    return null;
                }
                ContentInViewNode contentInViewNode2 = bringIntoViewResponderNode.responder;
                if (IntSize.m621equalsimpl0(contentInViewNode2.viewportSize, 0L)) {
                    InlineClassHelperKt.throwIllegalStateException("Expected BringIntoViewRequester to not be used before parents are placed.");
                }
                return rectBringIntoView$localRect.m309translatek4lQ0M(contentInViewNode2.m55relocationOffsetfbGrOKE(rectBringIntoView$localRect, contentInViewNode2.viewportSize, 0L) ^ (-9223372034707292160L));
            case 4:
                SheetState sheetState = (SheetState) this.f$0;
                CoroutineScope coroutineScope = (CoroutineScope) this.f$1;
                SheetState sheetState2 = (SheetState) this.f$2;
                if (((Boolean) sheetState.anchoredDraggableState.confirmValueChange.invoke(SheetValue.Expanded)).booleanValue()) {
                    DelayKt.launch$default(coroutineScope, null, new ModalBottomSheetKt$ModalBottomSheet$5$1(sheetState2, continuation, b2), 3);
                }
                return Boolean.TRUE;
            case 5:
                TooltipStateImpl tooltipStateImpl = (TooltipStateImpl) this.f$0;
                CoroutineScope coroutineScope2 = (CoroutineScope) this.f$1;
                MutableState mutableState = (MutableState) this.f$2;
                if (tooltipStateImpl.isVisible()) {
                    DelayKt.launch$default(coroutineScope2, null, new MainViewModel.C00401(tooltipStateImpl, continuation, b3), 3);
                    mutableState.setValue(Boolean.FALSE);
                }
                return unit;
            case 6:
                ComposerImpl composerImpl = (ComposerImpl) this.f$0;
                ChangeList changeList = (ChangeList) this.f$1;
                SlotReader slotReader = (SlotReader) this.f$2;
                ComposerChangeListWriter composerChangeListWriter = composerImpl.changeListWriter;
                ChangeList changeList2 = composerChangeListWriter.changeList;
                try {
                    composerChangeListWriter.changeList = changeList;
                    SlotReader slotReader2 = composerImpl.reader;
                    int[] iArr = composerImpl.nodeCountOverrides;
                    MutableIntObjectMap mutableIntObjectMap = composerImpl.providerUpdates;
                    composerImpl.nodeCountOverrides = null;
                    composerImpl.providerUpdates = null;
                    try {
                        composerImpl.reader = slotReader;
                        boolean z = composerChangeListWriter.implicitRootStart;
                        try {
                            composerChangeListWriter.implicitRootStart = false;
                            throw null;
                        } catch (Throwable th) {
                            composerChangeListWriter.implicitRootStart = z;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        composerImpl.reader = slotReader2;
                        composerImpl.nodeCountOverrides = iArr;
                        composerImpl.providerUpdates = mutableIntObjectMap;
                        throw th2;
                    }
                } catch (Throwable th3) {
                    composerChangeListWriter.changeList = changeList2;
                    throw th3;
                }
            case 7:
                Anchor anchor = (Anchor) this.f$0;
                SlotWriter slotWriter = (SlotWriter) this.f$1;
                OperationErrorContext operationErrorContext = (OperationErrorContext) this.f$2;
                if (anchor != null) {
                    slotWriter.advanceBy(slotWriter.anchorIndex(anchor) - slotWriter.currentGroup);
                }
                List listBuildTrace = MathKt.buildTrace(slotWriter, null, slotWriter.currentGroup, null);
                ComposeStackTraceFrame composeStackTraceFrame = (ComposeStackTraceFrame) CollectionsKt.lastOrNull(listBuildTrace);
                Integer num = composeStackTraceFrame != null ? composeStackTraceFrame.groupOffset : null;
                List listBuildStackTrace = operationErrorContext.buildStackTrace(num);
                if (num != null && !listBuildStackTrace.isEmpty()) {
                    listBuildStackTrace = CollectionsKt.plus((Collection) UnsignedKt.listOf(new ComposeStackTraceFrame(((ComposeStackTraceFrame) CollectionsKt.first(listBuildStackTrace)).groupKey, null, num)), (Iterable) CollectionsKt.drop(listBuildStackTrace, 1));
                }
                return new ComposeStackTrace(CollectionsKt.plus((Collection) listBuildTrace, (Iterable) listBuildStackTrace));
            case 8:
                AwaiterQueue$Awaiter awaiterQueue$Awaiter = (AwaiterQueue$Awaiter) this.f$0;
                Request.Builder builder = (Request.Builder) this.f$1;
                Ref$IntRef ref$IntRef = (Ref$IntRef) this.f$2;
                awaiterQueue$Awaiter.cancel();
                AtomicInt atomicInt = (AtomicInt) builder.headers;
                int i9 = ref$IntRef.element;
                do {
                    i = atomicInt.get();
                } while (!atomicInt.compareAndSet(i, ((i >>> 27) & 15) == i9 ? i - 1 : i));
                return unit;
            case 9:
                RomProfile romProfile2 = (RomProfile) this.f$0;
                MainViewModel mainViewModel = (MainViewModel) this.f$2;
                File file4 = (File) this.f$1;
                if (Intrinsics.areEqual(romProfile2.hash, mainViewModel.getProfile().hash)) {
                    mainViewModel.refreshUiDiskSnapshotNow();
                }
                mainViewModel.syncVivoArbAndStage2State(file4, romProfile2, false);
                return unit;
            case 10:
                MainViewModel mainViewModel2 = (MainViewModel) this.f$0;
                String str7 = (String) this.f$1;
                String str8 = (String) this.f$2;
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = mainViewModel2.vivoRfLiveLogs$delegate;
                List listTakeLast = CollectionsKt.takeLast(14, (List) parcelableSnapshotMutableState.getValue());
                if (listTakeLast.isEmpty()) {
                    parcelableSnapshotMutableState.setValue(CollectionsKt.takeLast(40, CollectionsKt.plus((List) parcelableSnapshotMutableState.getValue(), str7)));
                } else {
                    Iterator it3 = listTakeLast.iterator();
                    do {
                        if (it3.hasNext()) {
                            String str9 = (String) it3.next();
                            Pattern patternCompile = Pattern.compile("^\\[\\d{2}:\\d{2}]\\s*");
                            patternCompile.getClass();
                            str9.getClass();
                            strReplaceAll = patternCompile.matcher(str9).replaceAll("");
                            strReplaceAll.getClass();
                        } else {
                            parcelableSnapshotMutableState.setValue(CollectionsKt.takeLast(40, CollectionsKt.plus((List) parcelableSnapshotMutableState.getValue(), str7)));
                        }
                    } while (!strReplaceAll.equals(str8));
                }
                return unit;
            case 11:
                MainViewModel mainViewModel3 = (MainViewModel) this.f$0;
                UiText uiText = (UiText) this.f$1;
                FlashPhaseProgress flashPhaseProgress = (FlashPhaseProgress) this.f$2;
                mainViewModel3.setStatus(uiText);
                Integer num2 = flashPhaseProgress.stepIndex;
                if (num2 != null) {
                    mainViewModel3.setFlashStep(Math.max(mainViewModel3.flashStep$delegate.getIntValue(), num2.intValue()));
                }
                Integer num3 = flashPhaseProgress.minPercent;
                if (num3 != null) {
                    int iIntValue = num3.intValue();
                    Integer ueInstallPercent = mainViewModel3.getUeInstallPercent();
                    mainViewModel3.setUeInstallPercent(Integer.valueOf(Math.max(ueInstallPercent != null ? ueInstallPercent.intValue() : 0, iIntValue)));
                    Integer ueInstallPercent2 = mainViewModel3.getUeInstallPercent();
                    float fCoerceIn = UnsignedKt.coerceIn((ueInstallPercent2 != null ? ueInstallPercent2.intValue() : 0) / 100.0f, 0.0f, 1.0f);
                    mainViewModel3.setProgress(fCoerceIn);
                    mainViewModel3.setPhaseProgress(Float.valueOf(fCoerceIn));
                }
                return unit;
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                MainViewModel mainViewModel4 = (MainViewModel) this.f$0;
                List list2 = (List) this.f$1;
                UiText uiText2 = (UiText) this.f$2;
                mainViewModel4.setRootLines(list2);
                if (uiText2 != null) {
                    mainViewModel4.setRootStatus(uiText2);
                }
                return unit;
            case 13:
                MainViewModel mainViewModel5 = (MainViewModel) this.f$0;
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.f$1;
                Ref$ObjectRef ref$ObjectRef2 = (Ref$ObjectRef) this.f$2;
                mainViewModel5.setImportName((String) ref$ObjectRef.element);
                mainViewModel5.setImportBytes((Long) ref$ObjectRef2.element);
                return unit;
            case 14:
                File file5 = (File) this.f$1;
                File file6 = (File) this.f$0;
                String str10 = (String) this.f$2;
                file5.mkdirs();
                SimUpgrade simUpgrade2 = JobStore.Companion;
                SimUpgrade.atomic(file6, str10);
                return unit;
            case 15:
                ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) this.f$1;
                String str11 = (String) this.f$2;
                try {
                    ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream = new ParcelFileDescriptor.AutoCloseOutputStream(parcelFileDescriptor);
                    try {
                        byte[] bytes = str11.getBytes(Charsets.UTF_8);
                        bytes.getClass();
                        autoCloseOutputStream.write(bytes);
                        autoCloseOutputStream.close();
                        return unit;
                    } catch (Throwable th4) {
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            ResultKt.closeFinally(autoCloseOutputStream, th4);
                            throw th5;
                        }
                    }
                } catch (Throwable th6) {
                    ResultKt.createFailure(th6);
                }
                break;
            case 16:
                File file7 = (File) this.f$1;
                JobStore jobStore2 = (JobStore) this.f$0;
                String str12 = (String) this.f$2;
                Regex regex3 = SessionLedger.HEX64;
                if (SessionLedger.project(SessionLedger.scanDiskFacts(file7), new LedgerQuery(jobStore2.profile, null, 0, null, "", null, false, null, null, 4078)).isUnstartedBeforeKeepOrDataPolicyChange()) {
                    file7.getClass();
                    if (!SessionLedger.isOemEngineOwned$default(SessionLedger.scanDiskFacts(file7))) {
                        SimUpgrade simUpgrade3 = JobStore.Companion;
                        SimUpgrade.atomic(new File(file7, "keep.refused"), StringsKt.take(512, str12).concat("\n"));
                        JobStore.log$default(jobStore2, file7, "KEEP_GATE_REFUSED ".concat(str12), null, 8);
                        return unit;
                    }
                }
                Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                return null;
            case 17:
                JobStore jobStore3 = (JobStore) this.f$0;
                File file8 = (File) this.f$1;
                EnginePackage enginePackage = (EnginePackage) this.f$2;
                SimUpgrade simUpgrade4 = JobStore.Companion;
                RomProfile romProfile3 = jobStore3.profile;
                if (romProfile3.getPublicOem()) {
                    Regex regex4 = SessionLedger.HEX64;
                    if (SessionLedger.project(SessionLedger.scanDiskFacts(file8), new LedgerQuery(null, null, 0, null, "", null, false, null, null, 4079)).hasEngineJournal || ErrorCode$EnumUnboxingLocalUtility.m725m(file8, "write.started") || ErrorCode$EnumUnboxingLocalUtility.m725m(file8, "worker.requested")) {
                        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                    } else {
                        String strEncode = Trace.encode(enginePackage.json);
                        RuntimePackage runtimePackage = romProfile3.runtime;
                        if (runtimePackage == null || (enginePackages = runtimePackage.getEnginePackages()) == null || enginePackages.isEmpty()) {
                            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                        } else {
                            Iterator it4 = enginePackages.iterator();
                            while (true) {
                                if (!it4.hasNext()) {
                                    Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                                } else if (Trace.encode(((EnginePackage) it4.next()).json).equals(strEncode)) {
                                    File file9 = new File(file8, "engine-package.json");
                                    if (Files.isSymbolicLink(file9.toPath()) || !(!file9.exists() || FilesKt.readText(file9, Charsets.UTF_8).equals(strEncode) || SimUpgrade.canRestagePaidPreWritePackage(romProfile3, file8))) {
                                        Util$$ExternalSyntheticLambda2.m("engine_package_changed");
                                        break;
                                    }
                                    SimUpgrade.atomic(file9, strEncode);
                                    return unit;
                                }
                            }
                        }
                    }
                } else {
                    Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                }
                return null;
            case 18:
                RuntimeStore runtimeStore = (RuntimeStore) this.f$0;
                String str13 = (String) this.f$1;
                List list3 = (List) this.f$2;
                runtimeStore.directory.mkdirs();
                FileChannel channel = new FileOutputStream(new File(runtimeStore.directory, ".lock"), true).getChannel();
                try {
                    FileLock fileLockLock = channel.lock();
                    try {
                        List listAcceptLocked = runtimeStore.acceptLocked(str13, list3);
                        ResultKt.closeFinally(fileLockLock, (Throwable) null);
                        channel.close();
                        return listAcceptLocked;
                    } catch (Throwable th7) {
                        try {
                            throw th7;
                        } catch (Throwable th8) {
                            ResultKt.closeFinally(fileLockLock, th7);
                            throw th8;
                        }
                    }
                } catch (Throwable th9) {
                    try {
                        throw th9;
                    } catch (Throwable th10) {
                        ResultKt.closeFinally(channel, th9);
                        throw th10;
                    }
                }
            case 19:
                MutableState mutableState2 = (MutableState) this.f$0;
                MutableState mutableState3 = (MutableState) this.f$1;
                MutableState mutableState4 = (MutableState) this.f$2;
                MediaType mediaType = RemoteLabService.JSON_MEDIA;
                RemoteLabUiKt.clearError$app();
                mutableState2.setValue(null);
                mutableState3.setValue("");
                mutableState4.setValue(Boolean.FALSE);
                return unit;
            case 20:
                Context context = (Context) this.f$0;
                Function0 function0 = (Function0) this.f$1;
                if (!((RemoteLabState) ((MutableState) this.f$2).getValue()).getActive()) {
                    MediaType mediaType2 = RemoteLabService.JSON_MEDIA;
                    RemoteLabUiKt.stopPairWatch$app(context);
                }
                function0.invoke();
                return unit;
            case 21:
                AppUpdateStore appUpdateStore = (AppUpdateStore) this.f$0;
                AppUpdate appUpdate = (AppUpdate) this.f$1;
                UpdateStage updateStage = (UpdateStage) this.f$2;
                appUpdateStore.directory.mkdirs();
                SimUpgrade simUpgrade5 = JobStore.Companion;
                File file10 = new File(appUpdateStore.directory, "state.json");
                String string2 = ErrorCode$EnumUnboxingLocalUtility.m(1, "schemaVersion").put(BuildConfig.BUILD_TYPE, appUpdate.toJson()).put("stage", updateStage.name()).toString();
                string2.getClass();
                SimUpgrade.atomic(file10, string2);
                return unit;
            case 22:
                ErrorState errorState = (ErrorState) this.f$0;
                ServiceClient serviceClient = (ServiceClient) this.f$2;
                File file11 = (File) this.f$1;
                OAEPParameterSpec oAEPParameterSpec = (OAEPParameterSpec) errorState.revision$delegate;
                Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWith" + oAEPParameterSpec.getDigestAlgorithm() + "AndMGF1Padding");
                serviceClient.getClass();
                cipher.init(2, ServiceClient.getKeys().getKey(ServiceClient.alias(file11), null), oAEPParameterSpec);
                return cipher.doFinal((byte[]) errorState.active$delegate);
            case 23:
                WorkflowState workflowState = (WorkflowState) this.f$0;
                Function1 function1 = (Function1) this.f$1;
                Function0 function2 = (Function0) this.f$2;
                if (workflowState.appUpdate != null) {
                    function1.invoke(UiAction.UpdateApp.INSTANCE);
                } else {
                    function2.invoke();
                }
                return unit;
            case 24:
                Function1 function3 = (Function1) this.f$0;
                String strTake = (String) this.f$1;
                String str14 = (String) this.f$2;
                strTake.getClass();
                str14.getClass();
                String string3 = StringsKt.trim(str14).toString();
                if (string3.length() != 0) {
                    List listSplit$default2 = StringsKt.split$default(strTake, new char[]{',', ';', '\n'});
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default2));
                    Iterator it5 = listSplit$default2.iterator();
                    while (it5.hasNext()) {
                        arrayList.add(StringsKt.trim((String) it5.next()).toString());
                    }
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj2 = arrayList.get(i10);
                        i10++;
                        if (((String) obj2).length() > 0) {
                            arrayList2.add(obj2);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList(arrayList2);
                    int size2 = arrayList3.size();
                    int i11 = 0;
                    while (true) {
                        if (i11 >= size2) {
                            i2 = -1;
                            break;
                        }
                        Object obj3 = arrayList3.get(i11);
                        i11++;
                        if (StringsKt__StringsJVMKt.equals((String) obj3, string3)) {
                            break;
                        }
                        i2++;
                    }
                    if (i2 >= 0) {
                        arrayList3.remove(i2);
                    } else {
                        arrayList3.add(string3);
                    }
                    strTake = StringsKt.take(240, CollectionsKt.joinToString$default(arrayList3, ", ", null, null, null, 62));
                }
                function3.invoke(strTake);
                return unit;
            case 25:
                String str15 = (String) this.f$0;
                MutableState mutableState5 = (MutableState) this.f$1;
                MutableState mutableState6 = (MutableState) this.f$2;
                Bitmap bitmap = (Bitmap) mutableState5.getValue();
                bitmap.getClass();
                mutableState6.setValue(new Pair(bitmap, str15));
                return unit;
            case 26:
                Function1 function4 = (Function1) this.f$0;
                VivoMarketOption vivoMarketOption = (VivoMarketOption) this.f$1;
                MutableState mutableState7 = (MutableState) this.f$2;
                function4.invoke(vivoMarketOption.code);
                mutableState7.setValue(Boolean.FALSE);
                return unit;
            case 27:
                Function1 function5 = (Function1) this.f$0;
                UsdtWallet usdtWallet = (UsdtWallet) this.f$1;
                MutableState mutableState8 = (MutableState) this.f$2;
                String str16 = usdtWallet.network;
                String string4 = StringsKt.trim((String) mutableState8.getValue()).toString();
                string4.getClass();
                UiAction.SubmitUsdt submitUsdt = new UiAction.SubmitUsdt();
                submitUsdt.network = str16;
                submitUsdt.txId = string4;
                VarHandle.storeStoreFence();
                function5.invoke(submitUsdt);
                return unit;
            case 28:
                WorkflowState workflowState2 = (WorkflowState) this.f$0;
                Function1 function6 = (Function1) this.f$1;
                MutableState mutableState9 = (MutableState) this.f$2;
                boolean z2 = workflowState2.connectionReady;
                UiAction.CheckVivoRfHistory checkVivoRfHistory = UiAction.CheckVivoRfHistory.INSTANCE;
                if (z2 || workflowState2.vivoRfHistoryEligibility == VivoRfHistoryEligibility.Error) {
                    function6.invoke(checkVivoRfHistory);
                } else {
                    function6.invoke(checkVivoRfHistory);
                    mutableState9.setValue(Boolean.TRUE);
                }
                return unit;
            default:
                Cta cta = (Cta) this.f$0;
                Function1 function7 = (Function1) this.f$1;
                WorkflowState workflowState3 = (WorkflowState) this.f$2;
                cta.onClick.invoke();
                function7.invoke(new JourneyEvent.ReopenChoice(workflowState3));
                return unit;
        }
    }

    public /* synthetic */ JobStore$$ExternalSyntheticLambda2(byte b) {
        this.$r8$classId = b;
    }
}
