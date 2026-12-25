package com.xuannguyen.cmtoppo;

import androidx.compose.material.ripple.AndroidRippleNode;
import androidx.compose.ui.platform.AndroidPlatformTextInputSession;
import androidx.compose.ui.platform.InputMethodSession;
import androidx.compose.ui.window.PopupLayout;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferedChannel;
import org.conscrypt.FileClientSessionCache;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainActivityKt$App$3$1 extends SuspendLambda implements Function2 {
    public Object $lifecycle;
    public final /* synthetic */ byte $r8$classId;
    public Object $vm;
    public boolean label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MainActivityKt$App$3$1(MainViewModel mainViewModel, Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$vm = mainViewModel;
        this.$lifecycle = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                return new MainActivityKt$App$3$1(this.$lifecycle, this.$vm, continuation, (byte) 0);
            case 1:
                return new MainActivityKt$App$3$1(this.$lifecycle, this.$vm, continuation, (byte) 1);
            case 2:
                return new MainActivityKt$App$3$1(this.$lifecycle, this.$vm, continuation, (byte) 2);
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                MainActivityKt$App$3$1 mainActivityKt$App$3$1 = new MainActivityKt$App$3$1((BufferedChannel) this.$vm, continuation, (byte) 3);
                mainActivityKt$App$3$1.$lifecycle = obj;
                return mainActivityKt$App$3$1;
            case 4:
                return new MainActivityKt$App$3$1(this.$lifecycle, this.$vm, continuation, (byte) 4);
            case 5:
                return new MainActivityKt$App$3$1(this.$lifecycle, this.$vm, continuation, (byte) 5);
            case 6:
                return new MainActivityKt$App$3$1(this.$lifecycle, this.$vm, continuation, (byte) 6);
            case 7:
                return new MainActivityKt$App$3$1(this.$lifecycle, this.$vm, continuation, (byte) 7);
            case 8:
                return new MainActivityKt$App$3$1(this.$lifecycle, this.$vm, continuation, (byte) 8);
            case 9:
                return new MainActivityKt$App$3$1(this.$lifecycle, this.$vm, continuation, (byte) 9);
            case 10:
                return new MainActivityKt$App$3$1(this.$lifecycle, this.$vm, continuation, (byte) 10);
            case 11:
                MainActivityKt$App$3$1 mainActivityKt$App$3$2 = new MainActivityKt$App$3$1((AndroidRippleNode) this.$vm, continuation, (byte) 11);
                mainActivityKt$App$3$2.$lifecycle = obj;
                return mainActivityKt$App$3$2;
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                return new MainActivityKt$App$3$1(this.$lifecycle, this.$vm, continuation, (byte) 12);
            case 13:
                return new MainActivityKt$App$3$1(this.$lifecycle, this.$vm, continuation, (byte) 13);
            case 14:
                return new MainActivityKt$App$3$1(this.$lifecycle, this.$vm, continuation, (byte) 14);
            case 15:
                return new MainActivityKt$App$3$1(this.$lifecycle, this.$vm, continuation, (byte) 15);
            case 16:
                MainActivityKt$App$3$1 mainActivityKt$App$3$3 = new MainActivityKt$App$3$1((AndroidPlatformTextInputSession) this.$vm, continuation, (byte) 16);
                mainActivityKt$App$3$3.$lifecycle = obj;
                return mainActivityKt$App$3$3;
            case 17:
                return new MainActivityKt$App$3$1(this.$lifecycle, this.$vm, continuation, (byte) 17);
            case 18:
                return new MainActivityKt$App$3$1(this.$lifecycle, this.$vm, continuation, (byte) 18);
            case 19:
                return new MainActivityKt$App$3$1(this.$lifecycle, this.$vm, continuation, (byte) 19);
            case 20:
                MainActivityKt$App$3$1 mainActivityKt$App$3$4 = new MainActivityKt$App$3$1((PopupLayout) this.$vm, continuation, (byte) 20);
                mainActivityKt$App$3$4.$lifecycle = obj;
                return mainActivityKt$App$3$4;
            case 21:
                MainActivityKt$App$3$1 mainActivityKt$App$3$5 = new MainActivityKt$App$3$1((Function2) this.$vm, continuation, (byte) 21);
                mainActivityKt$App$3$5.$lifecycle = obj;
                return mainActivityKt$App$3$5;
            case 22:
                return new MainActivityKt$App$3$1((MainViewModel) this.$lifecycle, continuation);
            case 23:
                return new MainActivityKt$App$3$1((MainViewModel) this.$vm, this.$lifecycle, continuation, (byte) 23);
            case 24:
                return new MainActivityKt$App$3$1((MainViewModel) this.$vm, continuation, (byte) 24);
            case 25:
                return new MainActivityKt$App$3$1((MainViewModel) this.$vm, this.$lifecycle, continuation, (byte) 25);
            case 26:
                return new MainActivityKt$App$3$1((MainViewModel) this.$vm, this.$lifecycle, continuation, (byte) 26);
            case 27:
                return new MainActivityKt$App$3$1((MainViewModel) this.$vm, this.$lifecycle, continuation, (byte) 27);
            case 28:
                return new MainActivityKt$App$3$1((MainViewModel) this.$vm, this.$lifecycle, continuation, (byte) 28);
            default:
                return new MainActivityKt$App$3$1((MainViewModel) this.$vm, this.$lifecycle, continuation, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                return ((MainActivityKt$App$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 1:
                return ((MainActivityKt$App$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 2:
                return ((MainActivityKt$App$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                return ((MainActivityKt$App$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 4:
                return ((MainActivityKt$App$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 5:
                return ((MainActivityKt$App$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 6:
                return ((MainActivityKt$App$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 7:
                return ((MainActivityKt$App$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 8:
                ((MainActivityKt$App$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                return CoroutineSingletons.COROUTINE_SUSPENDED;
            case 9:
                return ((MainActivityKt$App$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 10:
                return ((MainActivityKt$App$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 11:
                return ((MainActivityKt$App$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                return ((MainActivityKt$App$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 13:
                return ((MainActivityKt$App$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 14:
                return ((MainActivityKt$App$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 15:
                return ((MainActivityKt$App$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 16:
                ((MainActivityKt$App$3$1) create((InputMethodSession) obj, (Continuation) obj2)).invokeSuspend(unit);
                return CoroutineSingletons.COROUTINE_SUSPENDED;
            case 17:
                return ((MainActivityKt$App$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 18:
                ((MainActivityKt$App$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                return CoroutineSingletons.COROUTINE_SUSPENDED;
            case 19:
                return ((MainActivityKt$App$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 20:
                return ((MainActivityKt$App$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 21:
                return ((MainActivityKt$App$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 22:
                return ((MainActivityKt$App$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 23:
                return ((MainActivityKt$App$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 24:
                return ((MainActivityKt$App$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 25:
                return ((MainActivityKt$App$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 26:
                return ((MainActivityKt$App$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 27:
                return ((MainActivityKt$App$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 28:
                return ((MainActivityKt$App$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            default:
                return ((MainActivityKt$App$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
        }
    }

    /* JADX WARN: Code duplicated, block: B:200:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:202:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:204:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:208:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:210:0x03ea  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v112 */
    /* JADX WARN: Type inference failed for: r1v113 */
    /* JADX WARN: Type inference failed for: r1v13, types: [kotlinx.coroutines.Job] */
    /* JADX WARN: Type inference failed for: r1v15, types: [kotlinx.coroutines.Job] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:203:0x03cc -> B:205:0x03d0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2108
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.MainActivityKt$App$3$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainActivityKt$App$3$1(MainViewModel mainViewModel, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 22;
        this.$lifecycle = mainViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MainActivityKt$App$3$1(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$lifecycle = obj;
        this.$vm = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MainActivityKt$App$3$1(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$vm = obj;
    }
}
