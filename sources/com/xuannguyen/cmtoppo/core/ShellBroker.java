package com.xuannguyen.cmtoppo.core;

import android.content.Context;
import android.net.nsd.NsdManager;
import android.os.Build;
import android.os.IBinder;
import androidx.compose.material3.ThumbNode;
import androidx.compose.runtime.Latch$await$2$2;
import androidx.core.os.BundleKt;
import androidx.core.provider.RequestExecutor$ReplyRunnable;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.MainViewModel$$ExternalSyntheticLambda8;
import com.xuannguyen.cmtoppo.UiText;
import com.xuannguyen.cmtoppo.UiTextKt;
import io.github.muntashirakon.adb.PairingConnectionCtx;
import java.lang.invoke.VarHandle;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.SynchronizedLazyImpl;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.coroutines.sync.MutexImpl;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import org.conscrypt.PSKKeyManager;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class ShellBroker {
    public static final AtomicInteger workerSeq = new AtomicInteger(0);
    public static final ThreadPoolExecutor workers;
    public volatile IShellBridge bridge;
    public Context context;
    public SynchronizedLazyImpl credentials$delegate;
    public volatile ShellBroker$$ExternalSyntheticLambda2 deathRecipient;
    public ArrayList discoveries;
    public Object discoveryLock;
    public StandaloneCoroutine discoveryTimer;
    public volatile int generation;
    public MutexImpl lock;
    public NsdManager nsd;
    public MainViewModel$$ExternalSyntheticLambda8 onConnectionError;
    public CopyOnWriteArrayList resolutions;
    public ContextScope scope;
    public StateFlowImpl setup;

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class ConnectionFailure extends IllegalStateException {
        public UiText text;
    }

    /* JADX INFO: renamed from: com.xuannguyen.cmtoppo.core.ShellBroker$attach$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class AnonymousClass1 extends ContinuationImpl {
        public String L$0;
        public CompletableDeferredImpl L$1;
        public IBinder L$3;
        public IShellBridge L$4;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ShellBroker.this.attach(this);
        }
    }

    /* JADX INFO: renamed from: com.xuannguyen.cmtoppo.core.ShellBroker$collectDiagnostics$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class C00971 extends ContinuationImpl {
        public int I$0;
        public RuntimePackage L$0;
        public String L$1;
        public MutexImpl L$2;
        public int label;
        public /* synthetic */ Object result;

        public C00971(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ShellBroker.this.collectDiagnostics(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.xuannguyen.cmtoppo.core.ShellBroker$connect$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class C00981 extends ContinuationImpl {
        public int I$0;
        public int I$1;
        public Integer L$0;
        public MutexImpl L$1;
        public int label;
        public /* synthetic */ Object result;

        public C00981(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ShellBroker.this.connect(null, this);
        }
    }

    /* JADX INFO: renamed from: com.xuannguyen.cmtoppo.core.ShellBroker$pair$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class C00991 extends ContinuationImpl {
        public int I$0;
        public int I$1;
        public String L$0;
        public MutexImpl L$1;
        public Ref$ObjectRef L$2;
        public int label;
        public /* synthetic */ Object result;

        public C00991(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ShellBroker.this.pair(0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.xuannguyen.cmtoppo.core.ShellBroker$restore$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class C01001 extends ContinuationImpl {
        public int I$0;
        public int I$1;
        public MutexImpl L$0;
        public int label;
        public /* synthetic */ Object result;

        public C01001(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ShellBroker.this.restore(this);
        }
    }

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(8, 8, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(PSKKeyManager.MAX_KEY_LENGTH_BYTES), new JobStore$$ExternalSyntheticLambda1((byte) 1));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        workers = threadPoolExecutor;
    }

    public static /* synthetic */ Object connect$default(ShellBroker shellBroker, Continuation continuation) {
        return shellBroker.connect(null, continuation);
    }

    public static ConnectionFailure failure(int i, String str) {
        UiText uiTextCopy$default = UiText.copy$default(UiTextKt.text(i, new Object[0]), 0, null, "CMT connection: " + str + "; API " + Build.VERSION.SDK_INT, null, 11);
        ConnectionFailure connectionFailure = new ConnectionFailure(uiTextCopy$default.raw);
        connectionFailure.text = uiTextCopy$default;
        VarHandle.storeStoreFence();
        return connectionFailure;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00f9 A[Catch: all -> 0x0061, Exception -> 0x0065, CancellationException -> 0x0068, TRY_LEAVE, TryCatch #11 {CancellationException -> 0x0068, Exception -> 0x0065, all -> 0x0061, blocks: (B:31:0x005c, B:59:0x00ef, B:61:0x00f9, B:64:0x0101), top: B:106:0x005c }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0101 A[Catch: all -> 0x0061, Exception -> 0x0065, CancellationException -> 0x0068, TRY_ENTER, TRY_LEAVE, TryCatch #11 {CancellationException -> 0x0068, Exception -> 0x0065, all -> 0x0061, blocks: (B:31:0x005c, B:59:0x00ef, B:61:0x00f9, B:64:0x0101), top: B:106:0x005c }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0117  */
    /* JADX WARN: Code duplicated, block: B:71:0x0137  */
    /* JADX WARN: Code duplicated, block: B:74:0x0148 A[Catch: all -> 0x003a, CancellationException -> 0x003d, Exception -> 0x0196, TryCatch #5 {all -> 0x003a, blocks: (B:14:0x0035, B:72:0x013c, B:74:0x0148, B:76:0x0150, B:78:0x0164, B:81:0x0186, B:82:0x018d, B:91:0x019e, B:93:0x01a2, B:96:0x01aa, B:88:0x0196), top: B:104:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:93:0x01a2 A[Catch: all -> 0x003a, TRY_LEAVE, TryCatch #5 {all -> 0x003a, blocks: (B:14:0x0035, B:72:0x013c, B:74:0x0148, B:76:0x0150, B:78:0x0164, B:81:0x0186, B:82:0x018d, B:91:0x019e, B:93:0x01a2, B:96:0x01aa, B:88:0x0196), top: B:104:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x01aa A[Catch: all -> 0x003a, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x003a, blocks: (B:14:0x0035, B:72:0x013c, B:74:0x0148, B:76:0x0150, B:78:0x0164, B:81:0x0186, B:82:0x018d, B:91:0x019e, B:93:0x01a2, B:96:0x01aa, B:88:0x0196), top: B:104:0x0027 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.xuannguyen.cmtoppo.core.ShellBroker$attach$1, kotlin.coroutines.jvm.internal.ContinuationImpl] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v7 */
    public final Object attach(ContinuationImpl continuationImpl) throws Throwable {
        String anonymousClass1;
        CompletableDeferredImpl completableDeferredImplCompletableDeferred$default;
        String str;
        String str2;
        CompletableDeferredImpl completableDeferredImpl;
        CompletableDeferredImpl completableDeferredImpl2;
        String str3;
        IBinder iBinder;
        IShellBridge iShellBridgeAsInterface;
        Object objWithTimeout;
        IBinder iBinder2;
        IShellBridge iShellBridge;
        JSONObject jSONObject;
        if (continuationImpl instanceof AnonymousClass1) {
            AnonymousClass1 anonymousClass2 = (AnonymousClass1) continuationImpl;
            int i = anonymousClass2.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass2.label = i - Integer.MIN_VALUE;
                anonymousClass1 = anonymousClass2;
            } else {
                anonymousClass1 = new AnonymousClass1(continuationImpl);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuationImpl);
        }
        Object objWithTimeout2 = anonymousClass1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = anonymousClass1.label;
        byte b = 4;
        Continuation continuation = null;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objWithTimeout2);
                byte[] bArr = new byte[32];
                new SecureRandom().nextBytes(bArr);
                StringBuilder sb = new StringBuilder();
                sb.append((CharSequence) "");
                int length = bArr.length;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length) {
                    byte b2 = bArr[i3];
                    int i5 = i4 + 1;
                    if (i5 > 1) {
                        sb.append((CharSequence) "");
                    }
                    sb.append((CharSequence) String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b2)}, 1)));
                    i3++;
                    i4 = i5;
                }
                sb.append((CharSequence) "");
                String string = sb.toString();
                Pair pair = ShellProvider.pending;
                synchronized (ShellProvider.class) {
                    try {
                        Pair pair2 = ShellProvider.pending;
                        if (pair2 != null && (completableDeferredImpl2 = (CompletableDeferredImpl) pair2.second) != null) {
                            completableDeferredImpl2.cancel(null);
                        }
                        completableDeferredImplCompletableDeferred$default = DelayKt.CompletableDeferred$default();
                        ShellProvider.pending = new Pair(string, completableDeferredImplCompletableDeferred$default);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                try {
                    ShellBroker$connect$3$2 shellBroker$connect$3$2 = new ShellBroker$connect$3$2(this, (Object) string, continuation, b);
                    anonymousClass1.L$0 = string;
                    anonymousClass1.L$1 = completableDeferredImplCompletableDeferred$default;
                    anonymousClass1.label = 1;
                    Object objWithTimeout3 = DelayKt.withTimeout(3000L, shellBroker$connect$3$2, anonymousClass1);
                    if (objWithTimeout3 != coroutineSingletons) {
                        str2 = string;
                        objWithTimeout2 = objWithTimeout3;
                        completableDeferredImpl = completableDeferredImplCompletableDeferred$default;
                        if (!Intrinsics.areEqual((String) objWithTimeout2, "OK")) {
                            Boolean bool = Boolean.FALSE;
                            Pair pair3 = ShellProvider.pending;
                            UnsignedKt.cancel(str2);
                            return bool;
                        }
                        ThumbNode.AnonymousClass1 anonymousClass3 = new ThumbNode.AnonymousClass1(completableDeferredImpl, continuation, (byte) 13);
                        anonymousClass1.L$0 = str2;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.label = 2;
                        objWithTimeout2 = DelayKt.withTimeout(2000L, anonymousClass3, anonymousClass1);
                        if (objWithTimeout2 != coroutineSingletons) {
                            str3 = str2;
                            iBinder = (IBinder) objWithTimeout2;
                            iShellBridgeAsInterface = IShellBridge.Stub.asInterface(iBinder);
                            ShellBroker$connect$3$2 shellBroker$connect$3$3 = new ShellBroker$connect$3$2(this, (Object) iShellBridgeAsInterface, continuation, (byte) 3);
                            anonymousClass1.L$0 = str3;
                            anonymousClass1.L$1 = null;
                            anonymousClass1.L$3 = iBinder;
                            anonymousClass1.L$4 = iShellBridgeAsInterface;
                            anonymousClass1.label = 3;
                            objWithTimeout = DelayKt.withTimeout(2000L, shellBroker$connect$3$3, anonymousClass1);
                            if (objWithTimeout != coroutineSingletons) {
                                String str4 = str3;
                                iBinder2 = iBinder;
                                objWithTimeout2 = objWithTimeout;
                                str = str4;
                                iShellBridge = iShellBridgeAsInterface;
                                jSONObject = (JSONObject) objWithTimeout2;
                                if (jSONObject.getInt("uid") == 2000) {
                                }
                                throw new IllegalStateException("Check failed.");
                            }
                        }
                    }
                    return coroutineSingletons;
                } catch (CancellationException e) {
                    e = e;
                    str = string;
                    if (e instanceof TimeoutCancellationException) {
                        throw e;
                    }
                    Boolean bool2 = Boolean.FALSE;
                    Pair pair4 = ShellProvider.pending;
                    UnsignedKt.cancel(str);
                    return bool2;
                } catch (Exception unused) {
                    str = string;
                    Boolean bool3 = Boolean.FALSE;
                    Pair pair5 = ShellProvider.pending;
                    UnsignedKt.cancel(str);
                    return bool3;
                } catch (Throwable th2) {
                    th = th2;
                    anonymousClass1 = string;
                    Pair pair6 = ShellProvider.pending;
                    UnsignedKt.cancel(anonymousClass1);
                    throw th;
                }
            }
            if (i2 == 1) {
                completableDeferredImpl = anonymousClass1.L$1;
                str2 = anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure(objWithTimeout2);
                    if (!Intrinsics.areEqual((String) objWithTimeout2, "OK")) {
                        Boolean bool4 = Boolean.FALSE;
                        Pair pair7 = ShellProvider.pending;
                        UnsignedKt.cancel(str2);
                        return bool4;
                    }
                    ThumbNode.AnonymousClass1 anonymousClass4 = new ThumbNode.AnonymousClass1(completableDeferredImpl, continuation, (byte) 13);
                    anonymousClass1.L$0 = str2;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 2;
                    objWithTimeout2 = DelayKt.withTimeout(2000L, anonymousClass4, anonymousClass1);
                    if (objWithTimeout2 != coroutineSingletons) {
                        str3 = str2;
                        iBinder = (IBinder) objWithTimeout2;
                        iShellBridgeAsInterface = IShellBridge.Stub.asInterface(iBinder);
                        ShellBroker$connect$3$2 shellBroker$connect$3$4 = new ShellBroker$connect$3$2(this, (Object) iShellBridgeAsInterface, continuation, (byte) 3);
                        anonymousClass1.L$0 = str3;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$3 = iBinder;
                        anonymousClass1.L$4 = iShellBridgeAsInterface;
                        anonymousClass1.label = 3;
                        objWithTimeout = DelayKt.withTimeout(2000L, shellBroker$connect$3$4, anonymousClass1);
                        if (objWithTimeout != coroutineSingletons) {
                            String str5 = str3;
                            iBinder2 = iBinder;
                            objWithTimeout2 = objWithTimeout;
                            str = str5;
                            iShellBridge = iShellBridgeAsInterface;
                            jSONObject = (JSONObject) objWithTimeout2;
                            if (jSONObject.getInt("uid") == 2000) {
                            }
                            throw new IllegalStateException("Check failed.");
                        }
                    }
                    return coroutineSingletons;
                } catch (CancellationException e2) {
                    e = e2;
                    str = str2;
                    if (e instanceof TimeoutCancellationException) {
                        throw e;
                    }
                    Boolean bool5 = Boolean.FALSE;
                    Pair pair8 = ShellProvider.pending;
                    UnsignedKt.cancel(str);
                    return bool5;
                } catch (Exception unused2) {
                    str = str2;
                    Boolean bool6 = Boolean.FALSE;
                    Pair pair9 = ShellProvider.pending;
                    UnsignedKt.cancel(str);
                    return bool6;
                } catch (Throwable th3) {
                    th = th3;
                    anonymousClass1 = str2;
                    Pair pair10 = ShellProvider.pending;
                    UnsignedKt.cancel(anonymousClass1);
                    throw th;
                }
            }
            if (i2 == 2) {
                str3 = anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure(objWithTimeout2);
                    iBinder = (IBinder) objWithTimeout2;
                    iShellBridgeAsInterface = IShellBridge.Stub.asInterface(iBinder);
                    ShellBroker$connect$3$2 shellBroker$connect$3$5 = new ShellBroker$connect$3$2(this, (Object) iShellBridgeAsInterface, continuation, (byte) 3);
                    anonymousClass1.L$0 = str3;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.L$3 = iBinder;
                    anonymousClass1.L$4 = iShellBridgeAsInterface;
                    anonymousClass1.label = 3;
                    objWithTimeout = DelayKt.withTimeout(2000L, shellBroker$connect$3$5, anonymousClass1);
                    if (objWithTimeout != coroutineSingletons) {
                        String str6 = str3;
                        iBinder2 = iBinder;
                        objWithTimeout2 = objWithTimeout;
                        str = str6;
                        iShellBridge = iShellBridgeAsInterface;
                    }
                    return coroutineSingletons;
                } catch (CancellationException e3) {
                    e = e3;
                    str = str3;
                    if (e instanceof TimeoutCancellationException) {
                        throw e;
                    }
                    Boolean bool7 = Boolean.FALSE;
                    Pair pair11 = ShellProvider.pending;
                    UnsignedKt.cancel(str);
                    return bool7;
                } catch (Exception unused3) {
                    str = str3;
                    Boolean bool8 = Boolean.FALSE;
                    Pair pair12 = ShellProvider.pending;
                    UnsignedKt.cancel(str);
                    return bool8;
                } catch (Throwable th4) {
                    th = th4;
                    anonymousClass1 = str3;
                    Pair pair13 = ShellProvider.pending;
                    UnsignedKt.cancel(anonymousClass1);
                    throw th;
                }
            }
            if (i2 != 3) {
                Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            iShellBridge = anonymousClass1.L$4;
            iBinder2 = anonymousClass1.L$3;
            str = anonymousClass1.L$0;
            try {
                ResultKt.throwOnFailure(objWithTimeout2);
            } catch (CancellationException e4) {
                e = e4;
                if (e instanceof TimeoutCancellationException) {
                    throw e;
                }
                Boolean bool9 = Boolean.FALSE;
                Pair pair14 = ShellProvider.pending;
                UnsignedKt.cancel(str);
                return bool9;
            } catch (Exception unused4) {
                Boolean bool10 = Boolean.FALSE;
                Pair pair15 = ShellProvider.pending;
                UnsignedKt.cancel(str);
                return bool10;
            }
            jSONObject = (JSONObject) objWithTimeout2;
            if (jSONObject.getInt("uid") == 2000 || jSONObject.getInt("protocol") != 4 || !Intrinsics.areEqual(jSONObject.getString("apk"), this.context.getApplicationInfo().sourceDir)) {
                throw new IllegalStateException("Check failed.");
            }
            ShellBroker$$ExternalSyntheticLambda2 shellBroker$$ExternalSyntheticLambda2 = new ShellBroker$$ExternalSyntheticLambda2();
            shellBroker$$ExternalSyntheticLambda2.f$0 = this;
            shellBroker$$ExternalSyntheticLambda2.f$1 = iBinder2;
            VarHandle.storeStoreFence();
            this.bridge = iShellBridge;
            this.deathRecipient = shellBroker$$ExternalSyntheticLambda2;
            iBinder2.linkToDeath(shellBroker$$ExternalSyntheticLambda2, 0);
            Boolean boolValueOf = Boolean.valueOf(getReady());
            Pair pair16 = ShellProvider.pending;
            UnsignedKt.cancel(str);
            return boolValueOf;
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public final void close() {
        IShellBridge iShellBridge = this.bridge;
        ShellBroker$$ExternalSyntheticLambda2 shellBroker$$ExternalSyntheticLambda2 = this.deathRecipient;
        this.bridge = null;
        this.deathRecipient = null;
        if (iShellBridge == null || shellBroker$$ExternalSyntheticLambda2 == null) {
            return;
        }
        try {
            iShellBridge.asBinder().unlinkToDeath(shellBroker$$ExternalSyntheticLambda2, 0);
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0084  */
    /* JADX WARN: Code duplicated, block: B:37:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x0093 A[Catch: all -> 0x0032, TRY_LEAVE, TryCatch #0 {all -> 0x0032, blocks: (B:13:0x002e, B:30:0x007c, B:38:0x0093, B:43:0x00ad, B:44:0x00b0, B:47:0x00c0, B:48:0x00c7, B:40:0x00a3), top: B:51:0x002e, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00c0 A[Catch: all -> 0x0032, TRY_ENTER, TryCatch #0 {all -> 0x0032, blocks: (B:13:0x002e, B:30:0x007c, B:38:0x0093, B:43:0x00ad, B:44:0x00b0, B:47:0x00c0, B:48:0x00c7, B:40:0x00a3), top: B:51:0x002e, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object collectDiagnostics(RuntimePackage runtimePackage, String str, ContinuationImpl continuationImpl) throws Throwable {
        C00971 c00971;
        String str2;
        MutexImpl mutexImpl;
        int i;
        MutexImpl mutexImpl2;
        RuntimePackage runtimePackage2;
        String str3;
        if (continuationImpl instanceof C00971) {
            c00971 = (C00971) continuationImpl;
            int i2 = c00971.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c00971.label = i2 - Integer.MIN_VALUE;
            } else {
                c00971 = new C00971(continuationImpl);
            }
        } else {
            c00971 = new C00971(continuationImpl);
        }
        Object objAttach = c00971.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = c00971.label;
        boolean z = false;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objAttach);
                MutexImpl mutexImpl3 = this.lock;
                c00971.L$0 = runtimePackage;
                c00971.L$1 = str;
                c00971.L$2 = mutexImpl3;
                c00971.I$0 = 0;
                c00971.label = 1;
                if (mutexImpl3.lock(c00971) != obj) {
                    str2 = str;
                    mutexImpl = mutexImpl3;
                    i = 0;
                }
                return obj;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutexImpl2 = c00971.L$2;
                str3 = c00971.L$1;
                runtimePackage2 = c00971.L$0;
                try {
                    ResultKt.throwOnFailure(objAttach);
                    if (!((Boolean) objAttach).booleanValue()) {
                        if (!z) {
                            throw new IllegalStateException("CMT service is disconnected");
                        }
                        if (runtimePackage2 != null) {
                            IShellBridge iShellBridge = this.bridge;
                            iShellBridge.getClass();
                            BundleKt.trustRuntimeEnvelope(iShellBridge, runtimePackage2.envelope);
                            if (!StringsKt.isBlank(str3)) {
                                IShellBridge iShellBridge2 = this.bridge;
                                iShellBridge2.getClass();
                                iShellBridge2.supportAssessment(str3);
                            }
                        }
                        IShellBridge iShellBridge3 = this.bridge;
                        iShellBridge3.getClass();
                        String strDiagnostics = iShellBridge3.diagnostics();
                        mutexImpl2.unlock(null);
                        strDiagnostics.getClass();
                        return strDiagnostics;
                    }
                    str2 = str3;
                    mutexImpl = mutexImpl2;
                    runtimePackage = runtimePackage2;
                    runtimePackage2 = runtimePackage;
                    mutexImpl2 = mutexImpl;
                    str3 = str2;
                    z = true;
                    if (!z) {
                        throw new IllegalStateException("CMT service is disconnected");
                    }
                    if (runtimePackage2 != null) {
                        IShellBridge iShellBridge4 = this.bridge;
                        iShellBridge4.getClass();
                        BundleKt.trustRuntimeEnvelope(iShellBridge4, runtimePackage2.envelope);
                        if (!StringsKt.isBlank(str3)) {
                            try {
                                IShellBridge iShellBridge5 = this.bridge;
                                iShellBridge5.getClass();
                                iShellBridge5.supportAssessment(str3);
                            } catch (Throwable th) {
                                ResultKt.createFailure(th);
                            }
                        }
                    }
                    IShellBridge iShellBridge6 = this.bridge;
                    iShellBridge6.getClass();
                    String strDiagnostics2 = iShellBridge6.diagnostics();
                    mutexImpl2.unlock(null);
                    strDiagnostics2.getClass();
                    return strDiagnostics2;
                } catch (Throwable th2) {
                    th = th2;
                }
                th = th2;
                mutexImpl2.unlock(null);
                throw th;
            }
            int i4 = c00971.I$0;
            mutexImpl = c00971.L$2;
            str2 = c00971.L$1;
            RuntimePackage runtimePackage3 = c00971.L$0;
            ResultKt.throwOnFailure(objAttach);
            i = i4;
            runtimePackage = runtimePackage3;
            if (!getReady()) {
                c00971.L$0 = runtimePackage;
                c00971.L$1 = str2;
                c00971.L$2 = mutexImpl;
                c00971.I$0 = i;
                c00971.label = 2;
                objAttach = attach(c00971);
                if (objAttach != obj) {
                    runtimePackage2 = runtimePackage;
                    mutexImpl2 = mutexImpl;
                    str3 = str2;
                    if (!((Boolean) objAttach).booleanValue()) {
                        str2 = str3;
                        mutexImpl = mutexImpl2;
                        runtimePackage = runtimePackage2;
                        runtimePackage2 = runtimePackage;
                        mutexImpl2 = mutexImpl;
                        str3 = str2;
                        z = true;
                    }
                    th = th2;
                    mutexImpl2.unlock(null);
                    throw th;
                }
                return obj;
            }
            runtimePackage2 = runtimePackage;
            mutexImpl2 = mutexImpl;
            str3 = str2;
            z = true;
            if (!z) {
                throw new IllegalStateException("CMT service is disconnected");
            }
            if (runtimePackage2 != null) {
                IShellBridge iShellBridge7 = this.bridge;
                iShellBridge7.getClass();
                BundleKt.trustRuntimeEnvelope(iShellBridge7, runtimePackage2.envelope);
                if (!StringsKt.isBlank(str3)) {
                    IShellBridge iShellBridge8 = this.bridge;
                    iShellBridge8.getClass();
                    iShellBridge8.supportAssessment(str3);
                }
            }
            IShellBridge iShellBridge9 = this.bridge;
            iShellBridge9.getClass();
            String strDiagnostics3 = iShellBridge9.diagnostics();
            mutexImpl2.unlock(null);
            strDiagnostics3.getClass();
            return strDiagnostics3;
        } catch (Throwable th3) {
            th = th3;
            mutexImpl2 = mutexImpl;
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:0x00c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:54:0x00bf A[Catch: all -> 0x011d, TRY_LEAVE, TryCatch #9 {all -> 0x011d, blocks: (B:51:0x00b4, B:54:0x00bf, B:56:0x00c5), top: B:109:0x00b4 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x010f  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:90:0x0160  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x007f, code lost:
    
        if (r0 == null) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, kotlin.coroutines.intrinsics.CoroutineSingletons] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [int] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object connect(java.lang.Integer r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instruction units count: 403
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.core.ShellBroker.connect(java.lang.Integer, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void discover() {
        Object value;
        Object objCreateFailure;
        Object value2;
        synchronized (this.discoveryLock) {
            try {
                if (networkAllowed() && this.discoveries.isEmpty()) {
                    this.generation++;
                    int i = this.generation;
                    AtomicReference atomicReference = new AtomicReference(EmptySet.INSTANCE);
                    StateFlowImpl stateFlowImpl = this.setup;
                    do {
                        value = stateFlowImpl.getValue();
                    } while (!stateFlowImpl.compareAndSet(value, ConnectionSetup.copy$default((ConnectionSetup) value, null, null, true, false, false, 16)));
                    for (Pair pair : UnsignedKt.listOf((Object[]) new Pair[]{new Pair("_adb-tls-pairing._tcp.", Boolean.TRUE), new Pair("_adb-tls-connect._tcp.", Boolean.FALSE)})) {
                        String str = (String) pair.first;
                        boolean zBooleanValue = ((Boolean) pair.second).booleanValue();
                        ShellBroker$discover$1$listener$1 shellBroker$discover$1$listener$1 = new ShellBroker$discover$1$listener$1();
                        shellBroker$discover$1$listener$1.this$0 = this;
                        shellBroker$discover$1$listener$1.$epoch = i;
                        shellBroker$discover$1$listener$1.$pairing = zBooleanValue;
                        shellBroker$discover$1$listener$1.$cachedAddresses = atomicReference;
                        VarHandle.storeStoreFence();
                        this.discoveries.add(shellBroker$discover$1$listener$1);
                        try {
                            this.nsd.discoverServices(str, 1, shellBroker$discover$1$listener$1);
                            objCreateFailure = Unit.INSTANCE;
                        } catch (Throwable th) {
                            objCreateFailure = ResultKt.createFailure(th);
                        }
                        if (Result.m691exceptionOrNullimpl(objCreateFailure) != null) {
                            StateFlowImpl stateFlowImpl2 = this.setup;
                            do {
                                value2 = stateFlowImpl2.getValue();
                            } while (!stateFlowImpl2.compareAndSet(value2, ConnectionSetup.copy$default((ConnectionSetup) value2, null, null, false, true, false, 23)));
                        }
                    }
                    this.discoveryTimer = DelayKt.launch$default(this.scope, null, new ShellBroker$discover$1$4(this, null, (byte) 0), 3);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final ShellConnection getCredentials() {
        return (ShellConnection) this.credentials$delegate.getValue();
    }

    public final boolean getReady() {
        IBinder iBinderAsBinder;
        IShellBridge iShellBridge = this.bridge;
        return (iShellBridge == null || (iBinderAsBinder = iShellBridge.asBinder()) == null || !iBinderAsBinder.pingBinder()) ? false : true;
    }

    public final Object io(Function1 function1, SuspendLambda suspendLambda) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, UnsignedKt.intercepted(suspendLambda));
        cancellableContinuationImpl.initCancellability();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        RequestExecutor$ReplyRunnable requestExecutor$ReplyRunnable = new RequestExecutor$ReplyRunnable();
        requestExecutor$ReplyRunnable.mCallable = function1;
        requestExecutor$ReplyRunnable.mConsumer = cancellableContinuationImpl;
        requestExecutor$ReplyRunnable.mHandler = copyOnWriteArrayList;
        VarHandle.storeStoreFence();
        Future<?> futureSubmit = workers.submit(requestExecutor$ReplyRunnable);
        Latch$await$2$2 latch$await$2$2 = new Latch$await$2$2((byte) 5);
        latch$await$2$2.this$0 = futureSubmit;
        latch$await$2$2.$co = copyOnWriteArrayList;
        VarHandle.storeStoreFence();
        cancellableContinuationImpl.invokeOnCancellation(latch$await$2$2);
        Object result = cancellableContinuationImpl.getResult();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return result;
    }

    public final boolean networkAllowed() {
        return Build.VERSION.SDK_INT < 37 || this.context.checkSelfPermission("android.permission.ACCESS_LOCAL_NETWORK") == 0;
    }

    /* JADX WARN: Code duplicated, block: B:74:0x012e A[Catch: all -> 0x00f9, TryCatch #5 {all -> 0x00f9, blocks: (B:72:0x0109, B:74:0x012e, B:75:0x0130, B:76:0x0151, B:77:0x0152, B:79:0x0156, B:81:0x015c, B:82:0x015e, B:83:0x0177, B:84:0x0178, B:48:0x00cc, B:85:0x0179, B:86:0x0181, B:87:0x0182, B:88:0x0189), top: B:95:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0156 A[Catch: all -> 0x00f9, TryCatch #5 {all -> 0x00f9, blocks: (B:72:0x0109, B:74:0x012e, B:75:0x0130, B:76:0x0151, B:77:0x0152, B:79:0x0156, B:81:0x015c, B:82:0x015e, B:83:0x0177, B:84:0x0178, B:48:0x00cc, B:85:0x0179, B:86:0x0181, B:87:0x0182, B:88:0x0189), top: B:95:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x015c A[Catch: all -> 0x00f9, TryCatch #5 {all -> 0x00f9, blocks: (B:72:0x0109, B:74:0x012e, B:75:0x0130, B:76:0x0151, B:77:0x0152, B:79:0x0156, B:81:0x015c, B:82:0x015e, B:83:0x0177, B:84:0x0178, B:48:0x00cc, B:85:0x0179, B:86:0x0181, B:87:0x0182, B:88:0x0189), top: B:95:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0178 A[Catch: all -> 0x00f9, TryCatch #5 {all -> 0x00f9, blocks: (B:72:0x0109, B:74:0x012e, B:75:0x0130, B:76:0x0151, B:77:0x0152, B:79:0x0156, B:81:0x015c, B:82:0x015e, B:83:0x0177, B:84:0x0178, B:48:0x00cc, B:85:0x0179, B:86:0x0181, B:87:0x0182, B:88:0x0189), top: B:95:0x0030 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v12, types: [kotlinx.coroutines.sync.MutexImpl] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v2, types: [kotlinx.coroutines.sync.MutexImpl] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v6 */
    public final Object pair(int i, String str, ContinuationImpl continuationImpl) throws Throwable {
        C00991 c00991;
        ?? r4;
        ?? r5;
        Object obj;
        int i2;
        MutexImpl mutexImpl;
        int i3;
        int i4;
        String str2;
        int i5;
        Ref$ObjectRef ref$ObjectRef;
        StateFlowImpl stateFlowImpl;
        Object value;
        int i6;
        if (!(continuationImpl instanceof C00991) || ( = (i6 = (c00991 = (C00991) continuationImpl).label) & Integer.MIN_VALUE) == 0) {
            c00991 = new C00991(continuationImpl);
        } else {
            c00991.label = i6 - Integer.MIN_VALUE;
        }
        C00991 c00992 = c00991;
        Object obj2 = c00992.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i7 = c00992.label;
        try {
            if (i7 == 0) {
                ResultKt.throwOnFailure(obj2);
                MutexImpl mutexImpl2 = this.lock;
                c00992.L$0 = str;
                c00992.L$1 = mutexImpl2;
                i2 = i;
                c00992.I$0 = i2;
                c00992.I$1 = 0;
                c00992.label = 1;
                if (mutexImpl2.lock(c00992) != coroutineSingletons) {
                    mutexImpl = mutexImpl2;
                    i3 = 0;
                    i4 = 0;
                    str2 = str;
                }
                return coroutineSingletons;
            }
            if (i7 == 1) {
                int i8 = c00992.I$1;
                i2 = c00992.I$0;
                mutexImpl = c00992.L$1;
                String str3 = c00992.L$0;
                ResultKt.throwOnFailure(obj2);
                i3 = 0;
                str2 = str3;
                i4 = i8;
            } else {
                if (i7 != 2) {
                    Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i5 = c00992.I$0;
                Ref$ObjectRef ref$ObjectRef2 = c00992.L$2;
                MutexImpl mutexImpl3 = c00992.L$1;
                try {
                    ResultKt.throwOnFailure(obj2);
                    r4 = mutexImpl3;
                    try {
                        stateFlowImpl = this.setup;
                        do {
                            value = stateFlowImpl.getValue();
                        } while (!stateFlowImpl.compareAndSet(value, ConnectionSetup.copy$default((ConnectionSetup) value, null, null, false, false, true, 15)));
                        Unit unit = Unit.INSTANCE;
                        r4.unlock(null);
                        return unit;
                    } catch (Throwable th) {
                        th = th;
                    }
                } catch (CancellationException e) {
                    e = e;
                    ref$ObjectRef = ref$ObjectRef2;
                    if (e instanceof TimeoutCancellationException) {
                        throw e;
                    }
                    PairingConnectionCtx pairingConnectionCtx = (PairingConnectionCtx) ref$ObjectRef.element;
                    throw failure(R.string.connection_pair_failed, "pairing timeout; stage=" + (pairingConnectionCtx != null ? pairingConnectionCtx.mStage : "setup") + "; port=" + i5);
                } catch (Exception e2) {
                    e = e2;
                    ref$ObjectRef = ref$ObjectRef2;
                    String strJoinToString$default = SequencesKt.joinToString$default(SequencesKt.take(SequencesKt.generateSequence(e, new RootLog$$ExternalSyntheticLambda0((byte) 14)), 4), "/", new RootLog$$ExternalSyntheticLambda0((byte) 15), 30);
                    PairingConnectionCtx pairingConnectionCtx2 = (PairingConnectionCtx) ref$ObjectRef.element;
                    throw failure(R.string.connection_pair_failed, "pairing stage=" + (pairingConnectionCtx2 != null ? pairingConnectionCtx2.mStage : "setup") + "; port=" + i5 + "; " + strJoinToString$default);
                } catch (Throwable th2) {
                    th = th2;
                    obj = null;
                    r5 = mutexImpl3;
                }
            }
            i5 = i2;
            if (1 <= i5 && i5 < 65536) {
                try {
                    str2.getClass();
                    if (str2.length() == 6) {
                        while (i3 < str2.length()) {
                            char cCharAt = str2.charAt(i3);
                            if ('0' <= cCharAt && cCharAt < ':') {
                                i3++;
                            }
                        }
                        if (!networkAllowed()) {
                            throw new IllegalStateException("Local network permission required");
                        }
                        ref$ObjectRef = new Ref$ObjectRef();
                        try {
                            ShellBroker$pair$2$2 shellBroker$pair$2$2 = new ShellBroker$pair$2$2(this, i5, str2, ref$ObjectRef, null);
                            c00992.L$0 = null;
                            c00992.L$1 = mutexImpl;
                            c00992.L$2 = ref$ObjectRef;
                            c00992.I$0 = i5;
                            c00992.I$1 = i4;
                            c00992.label = 2;
                            MutexImpl mutexImpl4 = mutexImpl;
                            try {
                                if (DelayKt.withTimeout(30000L, shellBroker$pair$2$2, c00992) != coroutineSingletons) {
                                    r4 = mutexImpl4;
                                    stateFlowImpl = this.setup;
                                    do {
                                        value = stateFlowImpl.getValue();
                                    } while (!stateFlowImpl.compareAndSet(value, ConnectionSetup.copy$default((ConnectionSetup) value, null, null, false, false, true, 15)));
                                    Unit unit2 = Unit.INSTANCE;
                                    r4.unlock(null);
                                    return unit2;
                                }
                                return coroutineSingletons;
                            } catch (CancellationException e3) {
                                e = e3;
                                if (e instanceof TimeoutCancellationException) {
                                    throw e;
                                }
                                PairingConnectionCtx pairingConnectionCtx3 = (PairingConnectionCtx) ref$ObjectRef.element;
                                if (pairingConnectionCtx3 != null) {
                                }
                                throw failure(R.string.connection_pair_failed, "pairing timeout; stage=" + (pairingConnectionCtx3 != null ? pairingConnectionCtx3.mStage : "setup") + "; port=" + i5);
                            } catch (Exception e4) {
                                e = e4;
                                String strJoinToString$default2 = SequencesKt.joinToString$default(SequencesKt.take(SequencesKt.generateSequence(e, new RootLog$$ExternalSyntheticLambda0((byte) 14)), 4), "/", new RootLog$$ExternalSyntheticLambda0((byte) 15), 30);
                                PairingConnectionCtx pairingConnectionCtx4 = (PairingConnectionCtx) ref$ObjectRef.element;
                                if (pairingConnectionCtx4 != null) {
                                }
                                throw failure(R.string.connection_pair_failed, "pairing stage=" + (pairingConnectionCtx4 != null ? pairingConnectionCtx4.mStage : "setup") + "; port=" + i5 + "; " + strJoinToString$default2);
                            }
                        } catch (CancellationException e5) {
                            e = e5;
                        } catch (Exception e6) {
                            e = e6;
                        }
                        obj = null;
                        r5 = r4;
                        r5.unlock(obj);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    ?? r6 = mutexImpl;
                    r4 = r6;
                }
            }
            throw new IllegalArgumentException("Failed requirement.");
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b5 A[Catch: all -> 0x0049, TRY_LEAVE, TryCatch #2 {all -> 0x0049, blocks: (B:21:0x0045, B:34:0x0086, B:35:0x008e, B:37:0x00ac, B:40:0x00b5), top: B:57:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object restore(ContinuationImpl continuationImpl) throws Throwable {
        C01001 c01001;
        MutexImpl mutexImpl;
        int i;
        MutexImpl mutexImpl2;
        MutexImpl mutexImpl3;
        boolean zBooleanValue;
        StateFlowImpl stateFlowImpl;
        Object value;
        boolean zBooleanValue2;
        if (continuationImpl instanceof C01001) {
            c01001 = (C01001) continuationImpl;
            int i2 = c01001.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01001.label = i2 - Integer.MIN_VALUE;
            } else {
                c01001 = new C01001(continuationImpl);
            }
        } else {
            c01001 = new C01001(continuationImpl);
        }
        Object objAttach = c01001.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = c01001.label;
        int i4 = 0;
        byte b = 1;
        Continuation continuation = null;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objAttach);
                mutexImpl = this.lock;
                c01001.L$0 = mutexImpl;
                c01001.I$0 = 0;
                c01001.label = 1;
                if (mutexImpl.lock(c01001) != obj) {
                    i = 0;
                }
                return obj;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mutexImpl2 = c01001.L$0;
                    try {
                        ResultKt.throwOnFailure(objAttach);
                        zBooleanValue2 = ((Boolean) objAttach).booleanValue();
                        Boolean boolValueOf = Boolean.valueOf(zBooleanValue2);
                        mutexImpl2.unlock(null);
                        return boolValueOf;
                    } catch (Throwable th) {
                        th = th;
                        mutexImpl2.unlock(null);
                        throw th;
                    }
                }
                i4 = c01001.I$1;
                i = c01001.I$0;
                mutexImpl3 = c01001.L$0;
                try {
                    ResultKt.throwOnFailure(objAttach);
                    zBooleanValue = ((Boolean) objAttach).booleanValue();
                    stateFlowImpl = this.setup;
                    do {
                        value = stateFlowImpl.getValue();
                    } while (!stateFlowImpl.compareAndSet(value, ConnectionSetup.copy$default((ConnectionSetup) value, null, null, false, false, zBooleanValue, 15)));
                    if (!getReady()) {
                        c01001.L$0 = mutexImpl3;
                        c01001.I$0 = i;
                        c01001.I$1 = i4;
                        c01001.label = 3;
                        objAttach = attach(c01001);
                        if (objAttach != obj) {
                            mutexImpl2 = mutexImpl3;
                            zBooleanValue2 = ((Boolean) objAttach).booleanValue();
                        }
                        return obj;
                    }
                    mutexImpl2 = mutexImpl3;
                    zBooleanValue2 = true;
                    Boolean boolValueOf2 = Boolean.valueOf(zBooleanValue2);
                    mutexImpl2.unlock(null);
                    return boolValueOf2;
                } catch (Throwable th2) {
                    th = th2;
                    mutexImpl2 = mutexImpl3;
                    mutexImpl2.unlock(null);
                    throw th;
                }
            }
            i = c01001.I$0;
            MutexImpl mutexImpl4 = c01001.L$0;
            ResultKt.throwOnFailure(objAttach);
            mutexImpl = mutexImpl4;
            DefaultScheduler defaultScheduler = Dispatchers.Default;
            DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
            ShellBroker$connect$3$6$1 shellBroker$connect$3$6$1 = new ShellBroker$connect$3$6$1(this, continuation, b);
            c01001.L$0 = mutexImpl;
            c01001.I$0 = i;
            c01001.I$1 = 0;
            c01001.label = 2;
            Object objWithContext = DelayKt.withContext(defaultIoScheduler, shellBroker$connect$3$6$1, c01001);
            if (objWithContext != obj) {
                mutexImpl3 = mutexImpl;
                objAttach = objWithContext;
                zBooleanValue = ((Boolean) objAttach).booleanValue();
                stateFlowImpl = this.setup;
                do {
                    value = stateFlowImpl.getValue();
                } while (!stateFlowImpl.compareAndSet(value, ConnectionSetup.copy$default((ConnectionSetup) value, null, null, false, false, zBooleanValue, 15)));
                if (!getReady()) {
                    mutexImpl2 = mutexImpl3;
                    zBooleanValue2 = true;
                } else {
                    c01001.L$0 = mutexImpl3;
                    c01001.I$0 = i;
                    c01001.I$1 = i4;
                    c01001.label = 3;
                    objAttach = attach(c01001);
                    if (objAttach != obj) {
                        mutexImpl2 = mutexImpl3;
                        zBooleanValue2 = ((Boolean) objAttach).booleanValue();
                    }
                }
                Boolean boolValueOf3 = Boolean.valueOf(zBooleanValue2);
                mutexImpl2.unlock(null);
                return boolValueOf3;
            }
            return obj;
        } catch (Throwable th3) {
            th = th3;
            mutexImpl2 = mutexImpl;
            mutexImpl2.unlock(null);
            throw th;
        }
    }

    public final void stopDiscovery() {
        Object value;
        synchronized (this.discoveryLock) {
            try {
                this.generation++;
                StandaloneCoroutine standaloneCoroutine = this.discoveryTimer;
                if (standaloneCoroutine != null) {
                    standaloneCoroutine.cancel(null);
                }
                ArrayList arrayList = this.discoveries;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    int i2 = i + 1;
                    try {
                        this.nsd.stopServiceDiscovery((NsdManager.DiscoveryListener) arrayList.get(i));
                    } catch (Throwable th) {
                        ResultKt.createFailure(th);
                    }
                    i = i2;
                }
                this.discoveries.clear();
                List list = CollectionsKt.toList(this.resolutions);
                this.resolutions.clear();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    try {
                        this.nsd.unregisterServiceInfoCallback((NsdManager.ServiceInfoCallback) it.next());
                    } catch (Throwable th2) {
                        ResultKt.createFailure(th2);
                    }
                }
                StateFlowImpl stateFlowImpl = this.setup;
                do {
                    value = stateFlowImpl.getValue();
                } while (!stateFlowImpl.compareAndSet(value, ConnectionSetup.copy$default((ConnectionSetup) value, null, null, false, false, false, 27)));
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
