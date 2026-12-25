package com.xuannguyen.cmtoppo.service;

import android.os.SystemClock;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import androidx.collection.MutableLongObjectMap;
import androidx.compose.foundation.AbstractClickableNode;
import androidx.compose.foundation.AbstractClickableNode$handlePressInteractionRelease$1$1;
import androidx.compose.foundation.AbstractClickableNode$onKeyEvent$1;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.foundation.text.DeadKeyCombiner;
import androidx.compose.foundation.text.KeyCommand;
import androidx.compose.foundation.text.TextFieldKeyInput;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.foundation.text.contextmenu.builder.TextContextMenuBuilderScope;
import androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuGestureNode;
import androidx.compose.foundation.text.contextmenu.provider.TextContextMenuProvider;
import androidx.compose.foundation.text.contextmenu.provider.TextContextMenuProviderKt;
import androidx.compose.foundation.text.selection.TextFieldPreparedSelection;
import androidx.compose.foundation.text.selection.TextPreparedSelectionState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.key.Key_androidKt;
import androidx.compose.ui.node.HitTestResultKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.CommitTextCommand;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.lifecycle.ViewModelKt;
import androidx.tracing.Trace;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.DeviceInfo;
import com.xuannguyen.cmtoppo.DeviceKt;
import com.xuannguyen.cmtoppo.MainViewModel;
import com.xuannguyen.cmtoppo.MainViewModel$selectRescue$1;
import com.xuannguyen.cmtoppo.MainViewModel$sendTicketReply$1;
import com.xuannguyen.cmtoppo.UiText;
import com.xuannguyen.cmtoppo.UiTextKt;
import com.xuannguyen.cmtoppo.core.JobStore;
import com.xuannguyen.cmtoppo.core.JobStore$$ExternalSyntheticLambda4;
import com.xuannguyen.cmtoppo.core.PrivilegedRootTransport;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.ShellBridge;
import com.xuannguyen.cmtoppo.core.ShellBridge$$ExternalSyntheticLambda18;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.SimUpgrade;
import com.xuannguyen.cmtoppo.download.DownloadState;
import com.xuannguyen.cmtoppo.download.RomDownloadJobService;
import com.xuannguyen.cmtoppo.download.RomDownloadService;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DelayKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.conscrypt.FileClientSessionCache;
import org.conscrypt.ct.CTConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ServiceClient$post$1 extends FunctionReferenceImpl implements Function1 {
    public final /* synthetic */ byte $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ServiceClient$post$1(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.$r8$classId = b;
    }

    /* JADX WARN: Code duplicated, block: B:206:0x0597  */
    /* JADX WARN: Code duplicated, block: B:210:0x05a7  */
    /* JADX WARN: Code duplicated, block: B:249:0x0697 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:250:0x0699 A[LOOP:2: B:238:0x0649->B:250:0x0699, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:263:0x069e A[EDGE_INSN: B:263:0x069e->B:251:0x069e BREAK  A[LOOP:2: B:238:0x0649->B:250:0x0699], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CommitTextCommand commitTextCommand;
        KeyCommand keyCommandMo8mapZmokQxo;
        Integer numValueOf;
        Object objCreateFailure;
        File job;
        TicketStatus ticketStatus;
        byte b = this.$r8$classId;
        EmptyList emptyList = EmptyList.INSTANCE;
        boolean z = true;
        char c = 1;
        byte b2 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Unit unit = Unit.INSTANCE;
        Object obj2 = this.receiver;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                ((ServiceClient) obj2).notifyNetworkWait(((Boolean) obj).booleanValue());
                return unit;
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                AbstractClickableNode abstractClickableNode = (AbstractClickableNode) obj2;
                MutableLongObjectMap mutableLongObjectMap = abstractClickableNode.currentKeyPressInteractions;
                if (zBooleanValue) {
                    abstractClickableNode.initializeIndicationAndInteractionSourceIfNeeded();
                } else {
                    if (abstractClickableNode.interactionSource != null) {
                        Object[] objArr3 = mutableLongObjectMap.values;
                        long[] jArr = mutableLongObjectMap.metadata;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i = 0;
                            while (true) {
                                long j = jArr[i];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                                    if (i != length) {
                                        break;
                                        break;
                                    }
                                    i++;
                                    b2 = 0;
                                } else {
                                    int i2 = 8;
                                    int i3 = 8 - ((~(i - length)) >>> 31);
                                    int i4 = b2;
                                    while (i4 < i3) {
                                        if ((j & 255) < 128) {
                                            DelayKt.launch$default(abstractClickableNode.getCoroutineScope(), null, new AbstractClickableNode$onKeyEvent$1(abstractClickableNode, (PressInteraction.Press) objArr3[(i << 3) + i4], objArr2 == true ? 1 : 0, c == true ? 1 : 0), 3);
                                        }
                                        j >>= i2;
                                        i4++;
                                        i2 = i2;
                                    }
                                    if (i3 != i2) {
                                        break;
                                    }
                                    if (i != length) {
                                        break;
                                    }
                                    i++;
                                    b2 = 0;
                                }
                            }
                        }
                        PressInteraction.Press press = abstractClickableNode.indirectPointerPressInteraction;
                        if (press != null) {
                            DelayKt.launch$default(abstractClickableNode.getCoroutineScope(), null, new AbstractClickableNode$onKeyEvent$1(abstractClickableNode, press, objArr == true ? 1 : 0, (byte) 2), 3);
                        }
                    }
                    mutableLongObjectMap.clear();
                    abstractClickableNode.indirectPointerPressInteraction = null;
                    abstractClickableNode.onCancelKeyInput();
                }
                return unit;
            case 2:
                KeyEvent keyEvent = ((androidx.compose.ui.input.key.KeyEvent) obj).nativeKeyEvent;
                TextFieldKeyInput textFieldKeyInput = (TextFieldKeyInput) obj2;
                TextPreparedSelectionState textPreparedSelectionState = textFieldKeyInput.preparedSelectionState;
                boolean z2 = textFieldKeyInput.editable;
                if (keyEvent.getAction() != 0 || Character.isISOControl(keyEvent.getUnicodeChar())) {
                    commitTextCommand = null;
                } else {
                    DeadKeyCombiner deadKeyCombiner = textFieldKeyInput.keyCombiner;
                    deadKeyCombiner.getClass();
                    int unicodeChar = keyEvent.getUnicodeChar();
                    if ((Integer.MIN_VALUE & unicodeChar) != 0) {
                        deadKeyCombiner.deadKeyCode = Integer.valueOf(unicodeChar & Integer.MAX_VALUE);
                        numValueOf = null;
                    } else {
                        Integer num = deadKeyCombiner.deadKeyCode;
                        if (num != null) {
                            deadKeyCombiner.deadKeyCode = null;
                            int deadChar = KeyCharacterMap.getDeadChar(num.intValue(), unicodeChar);
                            Integer numValueOf2 = Integer.valueOf(deadChar);
                            if (deadChar == 0) {
                                numValueOf2 = null;
                            }
                            if (numValueOf2 != null) {
                                unicodeChar = numValueOf2.intValue();
                            }
                            numValueOf = Integer.valueOf(unicodeChar);
                        } else {
                            numValueOf = Integer.valueOf(unicodeChar);
                        }
                    }
                    if (numValueOf != null) {
                        commitTextCommand = new CommitTextCommand(new StringBuilder().appendCodePoint(numValueOf.intValue()).toString(), 1);
                    } else {
                        commitTextCommand = null;
                    }
                }
                if (commitTextCommand != null) {
                    if (z2) {
                        textFieldKeyInput.apply(UnsignedKt.listOf(commitTextCommand));
                        textPreparedSelectionState.cachedX = null;
                    } else {
                        z = false;
                    }
                } else if (Key_androidKt.m421getTypeZmokQxo(keyEvent) != 2 || (keyCommandMo8mapZmokQxo = textFieldKeyInput.keyMapping.mo8mapZmokQxo(keyEvent)) == null || (keyCommandMo8mapZmokQxo.editsText && !z2)) {
                    z = false;
                } else {
                    Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                    ref$BooleanRef.element = true;
                    ShellBridge$$ExternalSyntheticLambda18 shellBridge$$ExternalSyntheticLambda18 = new ShellBridge$$ExternalSyntheticLambda18((byte) 6);
                    shellBridge$$ExternalSyntheticLambda18.f$0 = keyCommandMo8mapZmokQxo;
                    shellBridge$$ExternalSyntheticLambda18.f$1 = textFieldKeyInput;
                    shellBridge$$ExternalSyntheticLambda18.f$2 = ref$BooleanRef;
                    VarHandle.storeStoreFence();
                    TextFieldValue textFieldValue = textFieldKeyInput.value;
                    AnnotatedString annotatedString = textFieldValue.annotatedString;
                    OffsetMapping offsetMapping = textFieldKeyInput.offsetMapping;
                    TextLayoutResultProxy layoutResult = textFieldKeyInput.state.getLayoutResult();
                    long j2 = textFieldValue.selection;
                    TextLayoutResult textLayoutResult = layoutResult != null ? layoutResult.value : null;
                    TextFieldPreparedSelection textFieldPreparedSelection = new TextFieldPreparedSelection();
                    textFieldPreparedSelection.originalText = annotatedString;
                    textFieldPreparedSelection.originalSelection = j2;
                    textFieldPreparedSelection.layoutResult = textLayoutResult;
                    textFieldPreparedSelection.offsetMapping = offsetMapping;
                    textFieldPreparedSelection.state = textPreparedSelectionState;
                    textFieldPreparedSelection.selection = j2;
                    textFieldPreparedSelection.annotatedString = annotatedString;
                    textFieldPreparedSelection.currentValue = textFieldValue;
                    textFieldPreparedSelection.layoutResultProxy = layoutResult;
                    VarHandle.storeStoreFence();
                    shellBridge$$ExternalSyntheticLambda18.invoke(textFieldPreparedSelection);
                    if (!TextRange.m553equalsimpl0(textFieldPreparedSelection.selection, j2) || !Intrinsics.areEqual(annotatedString, annotatedString)) {
                        textFieldKeyInput.onValueChange.invoke(TextFieldValue.m572copy3r_uNRQ$default(textFieldValue, annotatedString, textFieldPreparedSelection.selection, 4));
                    }
                    textFieldKeyInput.undoManager.forceNextSnapshot = true;
                    z = ref$BooleanRef.element;
                }
                return Boolean.valueOf(z);
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                long j3 = ((Offset) obj).packedValue;
                TextContextMenuGestureNode textContextMenuGestureNode = (TextContextMenuGestureNode) obj2;
                textContextMenuGestureNode.getClass();
                TextContextMenuProvider textContextMenuProvider = (TextContextMenuProvider) HitTestResultKt.currentValueOf(textContextMenuGestureNode, TextContextMenuProviderKt.LocalTextContextMenuDropdownProvider);
                if (textContextMenuProvider != null) {
                    TextContextMenuGestureNode.ClickTextContextMenuDataProvider clickTextContextMenuDataProvider = new TextContextMenuGestureNode.ClickTextContextMenuDataProvider();
                    clickTextContextMenuDataProvider.this$0 = textContextMenuGestureNode;
                    clickTextContextMenuDataProvider.localClickOffset = j3;
                    VarHandle.storeStoreFence();
                    DelayKt.launch$default(textContextMenuGestureNode.getCoroutineScope(), null, new AbstractClickableNode$handlePressInteractionRelease$1$1(textContextMenuGestureNode, j3, textContextMenuProvider, clickTextContextMenuDataProvider, (Continuation) null), 3);
                }
                return unit;
            case 4:
                ((TextContextMenuBuilderScope) obj2).filters.add((Function1) obj);
                return unit;
            case 5:
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue2 = bool.booleanValue();
                MainViewModel mainViewModel = (MainViewModel) obj2;
                boolean busy = mainViewModel.getBusy();
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = mainViewModel.vivoArbConfirmed$delegate;
                if (!busy && !mainViewModel.currentSessionView$app().workerBlocked && !mainViewModel.getResumable() && !mainViewModel.getPendingWorker()) {
                    if (mainViewModel.getProfile().getVivoRequiresArbConfirmation()) {
                        File job2 = mainViewModel.getJob();
                        if (job2 != null) {
                            if (zBooleanValue2) {
                                SimUpgrade simUpgrade = JobStore.Companion;
                                RomProfile profile = mainViewModel.getProfile();
                                profile.getClass();
                                if (!profile.getVivoRequiresArbConfirmation()) {
                                    Util$$ExternalSyntheticLambda2.m("vivo_arb_confirm_not_required");
                                    return null;
                                }
                                Integer vivoTargetArb = profile.getVivoTargetArb();
                                if (vivoTargetArb == null) {
                                    Util$$ExternalSyntheticLambda2.m("vivo_target_arb_invalid");
                                    return null;
                                }
                                String string = ErrorCode$EnumUnboxingLocalUtility.m(1, "schema").put("profileHash", profile.hash).put("targetArb", vivoTargetArb.intValue()).put("confirmedAt", System.currentTimeMillis()).toString();
                                string.getClass();
                                SimUpgrade.atomic(new File(job2, "vivo_arb_confirmed.txt"), string.concat("\n"));
                            } else {
                                new File(job2, "vivo_arb_confirmed.txt").delete();
                            }
                            parcelableSnapshotMutableState.setValue(bool);
                            mainViewModel.refreshUiDiskSnapshotNow();
                        }
                    } else {
                        parcelableSnapshotMutableState.setValue(Boolean.TRUE);
                    }
                }
                return unit;
            case 6:
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                MainViewModel mainViewModel2 = (MainViewModel) obj2;
                boolean busy2 = mainViewModel2.getBusy();
                ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = mainViewModel2.vivoSatGpsConfirmedKey$delegate;
                if (!busy2 && !mainViewModel2.currentSessionView$app().workerBlocked && !mainViewModel2.getResumable() && !mainViewModel2.getPendingWorker()) {
                    if (DeviceKt.requiresVivoMtkSatelliteGpsConfirmation(mainViewModel2.getInfo(), mainViewModel2.getProfile())) {
                        File job3 = mainViewModel2.getJob();
                        if (job3 != null) {
                            if (zBooleanValue3) {
                                SimUpgrade simUpgrade2 = JobStore.Companion;
                                DeviceInfo info = mainViewModel2.getInfo();
                                RomProfile profile2 = mainViewModel2.getProfile();
                                info.getClass();
                                profile2.getClass();
                                if (!DeviceKt.requiresVivoMtkSatelliteGpsConfirmation(info, profile2)) {
                                    Util$$ExternalSyntheticLambda2.m("vivo_sat_gps_confirm_not_required");
                                    return null;
                                }
                                String string2 = StringsKt.trim(info.modelCode).toString();
                                Locale locale = Locale.ROOT;
                                String upperCase = string2.toUpperCase(locale);
                                upperCase.getClass();
                                String string3 = new JSONObject().put("schema", 1).put("profileHash", profile2.hash).put("modelCode", upperCase).put("confirmedAt", System.currentTimeMillis()).toString();
                                string3.getClass();
                                SimUpgrade.atomic(new File(job3, "vivo_sat_gps_confirmed.txt"), string3.concat("\n"));
                                String str = mainViewModel2.getProfile().hash;
                                String upperCase2 = StringsKt.trim(mainViewModel2.getInfo().modelCode).toString().toUpperCase(locale);
                                upperCase2.getClass();
                                parcelableSnapshotMutableState2.setValue(str + ":" + upperCase2);
                            } else {
                                new File(job3, "vivo_sat_gps_confirmed.txt").delete();
                                parcelableSnapshotMutableState2.setValue("");
                            }
                            mainViewModel2.refreshUiDiskSnapshotNow();
                        }
                    } else {
                        parcelableSnapshotMutableState2.setValue("");
                    }
                }
                return unit;
            case 7:
                RomProfile romProfile = (RomProfile) obj;
                romProfile.getClass();
                MainViewModel mainViewModel3 = (MainViewModel) obj2;
                mainViewModel3.getClass();
                mainViewModel3.selectProfile(romProfile, true);
                return unit;
            case 8:
                Boolean bool2 = (Boolean) obj;
                boolean zBooleanValue4 = bool2.booleanValue();
                MainViewModel mainViewModel4 = (MainViewModel) obj2;
                if (mainViewModel4.getProfile().optionalWipe && mainViewModel4.currentSessionView$app().canReplace && mainViewModel4.getSelectedWipe() != zBooleanValue4 && (zBooleanValue4 || mainViewModel4.getKeepHidden() == null)) {
                    File job4 = mainViewModel4.getJob();
                    if (job4 != null) {
                        try {
                            JobStore store = mainViewModel4.getStore();
                            JobStore$$ExternalSyntheticLambda4 jobStore$$ExternalSyntheticLambda4 = new JobStore$$ExternalSyntheticLambda4(b2);
                            jobStore$$ExternalSyntheticLambda4.f$0 = store;
                            jobStore$$ExternalSyntheticLambda4.f$1 = job4;
                            jobStore$$ExternalSyntheticLambda4.f$2 = zBooleanValue4;
                            VarHandle.storeStoreFence();
                            objCreateFailure = (File) JobStore.withLock(job4, jobStore$$ExternalSyntheticLambda4);
                        } catch (Throwable th) {
                            objCreateFailure = ResultKt.createFailure(th);
                        }
                    } else {
                        objCreateFailure = null;
                    }
                    Throwable thM691exceptionOrNullimpl = Result.m691exceptionOrNullimpl(objCreateFailure);
                    if (thM691exceptionOrNullimpl != null) {
                        mainViewModel4.setError(UiTextKt.userText(thM691exceptionOrNullimpl));
                    } else {
                        if (!Intrinsics.areEqual(mainViewModel4.getJob(), job4)) {
                            mainViewModel4.setPackageReady(false);
                            mainViewModel4.setDownloadState(null);
                            mainViewModel4.downloadObserved = false;
                            mainViewModel4.setImportName("");
                            mainViewModel4.setImportBytes(null);
                            mainViewModel4.setDryRunPassed(false);
                        }
                        mainViewModel4.selectedWipe$delegate.setValue(bool2);
                        mainViewModel4.setReceipt(null);
                        mainViewModel4.setWipeAccepted(false);
                        mainViewModel4.setRootProbed(false);
                        mainViewModel4.setChecks(emptyList);
                        mainViewModel4.setStatus(UiTextKt.text(!Intrinsics.areEqual(mainViewModel4.getJob(), job4) ? R.string.engine_policy_new_package : R.string.status_policy_changed, new Object[0]));
                        mainViewModel4.refreshUiDiskSnapshotNow();
                    }
                    break;
                }
                return unit;
            case 9:
                Boolean bool3 = (Boolean) obj;
                boolean zBooleanValue5 = bool3.booleanValue();
                MainViewModel mainViewModel5 = (MainViewModel) obj2;
                if (mainViewModel5.currentSessionView$app().rescueEditable && mainViewModel5.getRescueEnabled() != zBooleanValue5) {
                    File job5 = mainViewModel5.getJob();
                    if (job5 == null) {
                        mainViewModel5.rescueEnabled$delegate.setValue(bool3);
                    } else {
                        mainViewModel5.setOperationBusy(true);
                        mainViewModel5.setError(new UiText(0, (List) null, (String) null, 15));
                        mainViewModel5.setReceipt(null);
                        mainViewModel5.setRootProbed(false);
                        mainViewModel5.setWipeAccepted(false);
                        mainViewModel5.setDryRunPassed(false);
                        mainViewModel5.setChecks(emptyList);
                        DelayKt.launch$default(ViewModelKt.getViewModelScope(mainViewModel5), null, new MainViewModel$selectRescue$1(mainViewModel5, job5, zBooleanValue5, null), 3);
                    }
                }
                return unit;
            case 10:
                Boolean bool4 = (Boolean) obj;
                boolean zBooleanValue6 = bool4.booleanValue();
                MainViewModel mainViewModel6 = (MainViewModel) obj2;
                if (!mainViewModel6.getBusy() && !mainViewModel6.currentSessionView$app().workerBlocked && !mainViewModel6.getResumable() && !mainViewModel6.getPendingWorker() && (job = mainViewModel6.getJob()) != null) {
                    String strSessionHash = mainViewModel6.getStore().sessionHash(job);
                    if (strSessionHash == null) {
                        mainViewModel6.setError(UiTextKt.text(R.string.error_plan_before_wipe, new Object[0]));
                    } else {
                        if (zBooleanValue6) {
                            SimUpgrade simUpgrade3 = JobStore.Companion;
                            SimUpgrade.atomic(new File(job, "wipe.authorized"), strSessionHash);
                        } else {
                            new File(job, "wipe.authorized").delete();
                        }
                        mainViewModel6.wipeAccepted$delegate.setValue(bool4);
                    }
                }
                return unit;
            case 11:
                String str2 = (String) obj;
                str2.getClass();
                MainViewModel mainViewModel7 = (MainViewModel) obj2;
                mainViewModel7.getClass();
                ParcelableSnapshotMutableState parcelableSnapshotMutableState3 = mainViewModel7.ticketReplying$delegate;
                SupportTicket ticket = mainViewModel7.getTicket();
                if (ticket != null) {
                    String string4 = StringsKt.trim(str2).toString();
                    if (string4.length() != 0 && !((Boolean) parcelableSnapshotMutableState3.getValue()).booleanValue() && ((ticketStatus = mainViewModel7.getTicketStatus()) == null || ticketStatus.getOpen())) {
                        parcelableSnapshotMutableState3.setValue(Boolean.TRUE);
                        mainViewModel7.ticketReplyError$delegate.setValue(new UiText(0, (List) null, (String) null, 15));
                        DebugSessionHandle debugSession = mainViewModel7.getDebugSession();
                        DelayKt.launch$default(ViewModelKt.getViewModelScope(mainViewModel7), null, new MainViewModel$sendTicketReply$1((debugSession == null || !debugSession.id.equals(ticket.id)) ? null : debugSession, mainViewModel7, ticket, string4, null, (byte) 0), 3);
                    }
                }
                return unit;
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                String str3 = (String) obj;
                str3.getClass();
                ((ShellBridge.Companion) obj2).getClass();
                List list = PrivilegedRootTransport.TCP_CLIENTS;
                return Trace.quote(str3);
            case 13:
                String str4 = (String) obj;
                str4.getClass();
                ((ShellBridge.Companion) obj2).getClass();
                List list2 = PrivilegedRootTransport.TCP_CLIENTS;
                return Trace.quote(str4);
            case 14:
                String str5 = (String) obj;
                str5.getClass();
                ((ShellBridge.Companion) obj2).getClass();
                List list3 = PrivilegedRootTransport.TCP_CLIENTS;
                return Trace.quote(str5);
            case 15:
                String str6 = (String) obj;
                str6.getClass();
                ((ShellBridge.Companion) obj2).getClass();
                List list4 = PrivilegedRootTransport.TCP_CLIENTS;
                return Trace.quote(str6);
            case 16:
                String str7 = (String) obj;
                str7.getClass();
                ((ShellBridge.Companion) obj2).getClass();
                List list5 = PrivilegedRootTransport.TCP_CLIENTS;
                return Trace.quote(str7);
            case 17:
                String str8 = (String) obj;
                str8.getClass();
                ((ShellBridge.Companion) obj2).getClass();
                List list6 = PrivilegedRootTransport.TCP_CLIENTS;
                return Trace.quote(str8);
            case 18:
                String str9 = (String) obj;
                str9.getClass();
                ((ShellBridge.Companion) obj2).getClass();
                List list7 = PrivilegedRootTransport.TCP_CLIENTS;
                return Trace.quote(str9);
            case 19:
                String str10 = (String) obj;
                str10.getClass();
                ((ShellBridge.Companion) obj2).getClass();
                List list8 = PrivilegedRootTransport.TCP_CLIENTS;
                return Trace.quote(str10);
            case 20:
                String str11 = (String) obj;
                str11.getClass();
                ((ShellBridge.Companion) obj2).getClass();
                List list9 = PrivilegedRootTransport.TCP_CLIENTS;
                return Trace.quote(str11);
            case 21:
                String str12 = (String) obj;
                str12.getClass();
                ((ShellBridge.Companion) obj2).getClass();
                List list10 = PrivilegedRootTransport.TCP_CLIENTS;
                return Trace.quote(str12);
            case 22:
                String str13 = (String) obj;
                str13.getClass();
                ((ShellBridge.Companion) obj2).getClass();
                List list11 = PrivilegedRootTransport.TCP_CLIENTS;
                return Trace.quote(str13);
            case 23:
                String str14 = (String) obj;
                str14.getClass();
                ((ShellBridge.Companion) obj2).getClass();
                List list12 = PrivilegedRootTransport.TCP_CLIENTS;
                return Trace.quote(str14);
            case 24:
                long jLongValue = ((Number) obj).longValue();
                RomDownloadJobService romDownloadJobService = (RomDownloadJobService) obj2;
                AtomicBoolean atomicBoolean = RomDownloadJobService.running;
                romDownloadJobService.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime() + jLongValue;
                while (SystemClock.elapsedRealtime() < jElapsedRealtime) {
                    romDownloadJobService.checkStopped();
                    Thread.sleep(250L);
                }
                return unit;
            case 25:
                DownloadState downloadState = (DownloadState) obj;
                downloadState.getClass();
                AtomicBoolean atomicBoolean2 = RomDownloadJobService.running;
                ((RomDownloadJobService) obj2).update(downloadState);
                return unit;
            case 26:
                long jLongValue2 = ((Number) obj).longValue();
                RomDownloadService romDownloadService = (RomDownloadService) obj2;
                AtomicBoolean atomicBoolean3 = RomDownloadService.running;
                romDownloadService.getClass();
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() + jLongValue2;
                while (SystemClock.elapsedRealtime() < jElapsedRealtime2) {
                    romDownloadService.checkStopped();
                    Thread.sleep(250L);
                }
                return unit;
            case 27:
                DownloadState downloadState2 = (DownloadState) obj;
                downloadState2.getClass();
                AtomicBoolean atomicBoolean4 = RomDownloadService.running;
                ((RomDownloadService) obj2).update(downloadState2);
                return unit;
            default:
                ((ServiceClient) obj2).notifyNetworkWait(((Boolean) obj).booleanValue());
                return unit;
        }
    }
}
