package com.xuannguyen.cmtoppo;

import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.view.View;
import android.view.contentcapture.ContentCaptureSession;
import androidx.activity.OnBackPressedDispatcher;
import androidx.collection.MutableScatterSet;
import androidx.compose.foundation.FocusableNode;
import androidx.compose.foundation.text.contextmenu.provider.TextContextMenuDataProvider;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusEventModifierNode;
import androidx.compose.ui.focus.FocusInvalidationManager;
import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.node.HitTestResultKt;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.platform.WeakCache;
import com.xuannguyen.cmtoppo.core.ShellBridge;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.download.DownloadState;
import com.xuannguyen.cmtoppo.download.RomDownloadJobService;
import com.xuannguyen.cmtoppo.download.RomDownloadService;
import com.xuannguyen.cmtoppo.download.RomDownloadService$Companion$StoppedSignal;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.conscrypt.FileClientSessionCache;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MainActivityKt$App$11$1$2$6$1 extends FunctionReferenceImpl implements Function0 {
    public final /* synthetic */ byte $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MainActivityKt$App$11$1$2$6$1(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.$r8$classId = b;
    }

    /* JADX WARN: Code duplicated, block: B:127:0x020a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x020c A[LOOP:4: B:118:0x01dc->B:128:0x020c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:147:0x020f A[EDGE_INSN: B:147:0x020f->B:129:0x020f BREAK  A[LOOP:0: B:70:0x011f->B:80:0x0156], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x020f A[EDGE_INSN: B:164:0x020f->B:129:0x020f BREAK  A[LOOP:4: B:118:0x01dc->B:128:0x020c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0061  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:79:0x0154 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x0156 A[LOOP:0: B:70:0x011f->B:80:0x0156, LOOP_END] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws RomDownloadService$Companion$StoppedSignal {
        NodeChain nodeChain;
        boolean z = true;
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                MainViewModel mainViewModel = (MainViewModel) this.receiver;
                mainViewModel.recoveryDisplay$delegate.setValue("");
                mainViewModel.recoverySaveStatus$delegate.setValue(new UiText(0, (List) null, (String) null, 15));
                return Unit.INSTANCE;
            case 1:
                ((OnBackPressedDispatcher) this.receiver).updateEnabledCallbacks();
                return Unit.INSTANCE;
            case 2:
                ((OnBackPressedDispatcher) this.receiver).updateEnabledCallbacks();
                return Unit.INSTANCE;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                return Boolean.valueOf(((FocusableNode) this.receiver).focusTargetNode.m282requestFocus3ESFkO8(7));
            case 4:
                return ((TextContextMenuDataProvider) this.receiver).data();
            case 5:
                FocusInvalidationManager focusInvalidationManager = (FocusInvalidationManager) this.receiver;
                MutableScatterSet mutableScatterSet = focusInvalidationManager.focusTargetNodes;
                MutableScatterSet mutableScatterSet2 = focusInvalidationManager.focusEventNodes;
                FocusOwnerImpl focusOwnerImpl = focusInvalidationManager.focusOwner;
                FocusTargetNode activeFocusTargetNode = focusOwnerImpl.getActiveFocusTargetNode();
                if (activeFocusTargetNode == null) {
                    Object[] objArr = mutableScatterSet2.elements;
                    long[] jArr = mutableScatterSet2.metadata;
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
                            } else {
                                int i2 = 8 - ((~(i - length)) >>> 31);
                                for (int i3 = 0; i3 < i2; i3++) {
                                    if ((j & 255) < 128) {
                                        ((FocusEventModifierNode) objArr[(i << 3) + i3]).onFocusEvent(FocusStateImpl.Inactive);
                                    }
                                    j >>= 8;
                                }
                                if (i2 != 8) {
                                    break;
                                }
                                if (i != length) {
                                    break;
                                }
                                i++;
                            }
                        }
                    }
                } else if (activeFocusTargetNode.isAttached) {
                    if (mutableScatterSet.contains(activeFocusTargetNode)) {
                        activeFocusTargetNode.invalidateFocus$ui();
                    }
                    FocusStateImpl focusState$1 = activeFocusTargetNode.getFocusState$1();
                    if (!activeFocusTargetNode.node.isAttached) {
                        InlineClassHelperKt.throwIllegalStateException("visitAncestors called on an unattached node");
                    }
                    Modifier.Node node = activeFocusTargetNode.node;
                    LayoutNode layoutNodeRequireLayoutNode = HitTestResultKt.requireLayoutNode(activeFocusTargetNode);
                    int i4 = 0;
                    while (layoutNodeRequireLayoutNode != null) {
                        if ((layoutNodeRequireLayoutNode.nodes.head.aggregateChildKindSet & 5120) != 0) {
                            while (node != null) {
                                int i5 = node.kindSet;
                                if ((i5 & 5120) != 0) {
                                    if ((i5 & 1024) != 0) {
                                        i4++;
                                    }
                                    if ((node instanceof FocusEventModifierNode) && mutableScatterSet2.contains(node)) {
                                        if (i4 <= 1) {
                                            ((FocusEventModifierNode) node).onFocusEvent(focusState$1);
                                        } else {
                                            ((FocusEventModifierNode) node).onFocusEvent(FocusStateImpl.ActiveParent);
                                        }
                                        mutableScatterSet2.remove(node);
                                    }
                                }
                                node = node.parent;
                            }
                        }
                        layoutNodeRequireLayoutNode = layoutNodeRequireLayoutNode.getParent$ui();
                        node = (layoutNodeRequireLayoutNode == null || (nodeChain = layoutNodeRequireLayoutNode.nodes) == null) ? null : nodeChain.tail;
                    }
                    Object[] objArr2 = mutableScatterSet2.elements;
                    long[] jArr2 = mutableScatterSet2.metadata;
                    int length2 = jArr2.length - 2;
                    if (length2 >= 0) {
                        int i6 = 0;
                        while (true) {
                            long j2 = jArr2[i6];
                            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                                if (i6 != length2) {
                                    break;
                                    break;
                                }
                                i6++;
                            } else {
                                int i7 = 8 - ((~(i6 - length2)) >>> 31);
                                for (int i8 = 0; i8 < i7; i8++) {
                                    if ((j2 & 255) < 128) {
                                        ((FocusEventModifierNode) objArr2[(i6 << 3) + i8]).onFocusEvent(FocusStateImpl.Inactive);
                                    }
                                    j2 >>= 8;
                                }
                                if (i7 != 8) {
                                    break;
                                }
                                if (i6 != length2) {
                                    break;
                                }
                                i6++;
                            }
                        }
                    }
                }
                if (focusOwnerImpl.getActiveFocusTargetNode() == null || focusOwnerImpl.rootFocusNode.getFocusState$1() == FocusStateImpl.Inactive) {
                    focusOwnerImpl.clearOwnerFocus();
                }
                mutableScatterSet.clear();
                mutableScatterSet2.clear();
                focusInvalidationManager.isInvalidationScheduled = false;
                return Unit.INSTANCE;
            case 6:
                View view = (View) this.receiver;
                view.setImportantForContentCapture(1);
                ContentCaptureSession contentCaptureSession = view.getContentCaptureSession();
                if (contentCaptureSession == null) {
                    return null;
                }
                WeakCache weakCache = new WeakCache((byte) 21);
                weakCache.values = contentCaptureSession;
                weakCache.referenceQueue = view;
                VarHandle.storeStoreFence();
                return weakCache;
            case 7:
                ((ShellBridge) this.receiver).restoreExSystemServiceBeforeReboot();
                return Unit.INSTANCE;
            case 8:
                RomDownloadJobService romDownloadJobService = (RomDownloadJobService) this.receiver;
                AtomicBoolean atomicBoolean = RomDownloadJobService.running;
                romDownloadJobService.checkStopped();
                return Unit.INSTANCE;
            case 9:
                RomDownloadJobService romDownloadJobService2 = (RomDownloadJobService) this.receiver;
                AtomicBoolean atomicBoolean2 = RomDownloadJobService.running;
                ConnectivityManager connectivityManager = (ConnectivityManager) romDownloadJobService2.getSystemService(ConnectivityManager.class);
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                boolean z2 = networkCapabilities != null && networkCapabilities.hasCapability(16);
                DownloadState downloadState = romDownloadJobService2.state;
                if (downloadState != null) {
                    boolean zIsActiveNetworkMetered = connectivityManager.isActiveNetworkMetered();
                    if (!z2 || (zIsActiveNetworkMetered && !downloadState.allowMetered)) {
                        z = false;
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 10:
                RomDownloadJobService romDownloadJobService3 = (RomDownloadJobService) this.receiver;
                AtomicBoolean atomicBoolean3 = RomDownloadJobService.running;
                ConnectivityManager connectivityManager2 = (ConnectivityManager) romDownloadJobService3.getSystemService(ConnectivityManager.class);
                NetworkCapabilities networkCapabilities2 = connectivityManager2.getNetworkCapabilities(connectivityManager2.getActiveNetwork());
                return Boolean.valueOf(networkCapabilities2 != null && networkCapabilities2.hasCapability(16));
            case 11:
                RomDownloadService romDownloadService = (RomDownloadService) this.receiver;
                AtomicBoolean atomicBoolean4 = RomDownloadService.running;
                romDownloadService.checkStopped();
                return Unit.INSTANCE;
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                RomDownloadService romDownloadService2 = (RomDownloadService) this.receiver;
                AtomicBoolean atomicBoolean5 = RomDownloadService.running;
                ConnectivityManager connectivityManager3 = (ConnectivityManager) romDownloadService2.getSystemService(ConnectivityManager.class);
                NetworkCapabilities networkCapabilities3 = connectivityManager3.getNetworkCapabilities(connectivityManager3.getActiveNetwork());
                boolean z3 = networkCapabilities3 != null && networkCapabilities3.hasCapability(16);
                DownloadState downloadState2 = romDownloadService2.state;
                if (downloadState2 != null) {
                    boolean zIsActiveNetworkMetered2 = connectivityManager3.isActiveNetworkMetered();
                    if (!z3 || (zIsActiveNetworkMetered2 && !downloadState2.allowMetered)) {
                        z = false;
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                RomDownloadService romDownloadService3 = (RomDownloadService) this.receiver;
                AtomicBoolean atomicBoolean6 = RomDownloadService.running;
                ConnectivityManager connectivityManager4 = (ConnectivityManager) romDownloadService3.getSystemService(ConnectivityManager.class);
                NetworkCapabilities networkCapabilities4 = connectivityManager4.getNetworkCapabilities(connectivityManager4.getActiveNetwork());
                return Boolean.valueOf(networkCapabilities4 != null && networkCapabilities4.hasCapability(16));
        }
    }
}
