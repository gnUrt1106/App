package com.xuannguyen.cmtoppo;

import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.IShellBridge;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.UeCatalog;
import com.xuannguyen.cmtoppo.service.HttpRequest;
import com.xuannguyen.cmtoppo.service.HttpResponse;
import com.xuannguyen.cmtoppo.service.OffersCatalogFetch;
import com.xuannguyen.cmtoppo.service.PayloadDelivery;
import com.xuannguyen.cmtoppo.service.ServiceClient;
import com.xuannguyen.cmtoppo.service.ServiceClient$postOnce$2$bytes$1;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import org.conscrypt.ct.CTConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainViewModel$photosAiLabel$1$result$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Boolean $remove;
    public final /* synthetic */ boolean $request;
    public int I$0;
    public IShellBridge L$0;
    public JSONObject L$1;
    public Ref$ObjectRef L$3;
    public File L$5;
    public RomProfile L$6;
    public byte label;
    public final /* synthetic */ MainViewModel this$0;

    /* JADX INFO: renamed from: com.xuannguyen.cmtoppo.MainViewModel$photosAiLabel$1$result$1$9, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class AnonymousClass9 extends SuspendLambda implements Function2 {
        public final /* synthetic */ String $nextApproval;
        public final /* synthetic */ byte $r8$classId;
        public final /* synthetic */ MainViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass9(MainViewModel mainViewModel, String str, Continuation continuation, byte b) {
            super(2, continuation);
            this.$r8$classId = b;
            this.this$0 = mainViewModel;
            this.$nextApproval = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            byte b = this.$r8$classId;
            String str = this.$nextApproval;
            MainViewModel mainViewModel = this.this$0;
            switch (b) {
                case ShellDaemon.$stable /* 0 */:
                    return new AnonymousClass9(mainViewModel, str, continuation, (byte) 0);
                case 1:
                    return new AnonymousClass9(mainViewModel, str, continuation, (byte) 1);
                case 2:
                    return new AnonymousClass9(mainViewModel, str, continuation, (byte) 2);
                case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                    return new AnonymousClass9(mainViewModel, str, continuation, (byte) 3);
                case 4:
                    return new AnonymousClass9(mainViewModel, str, continuation, (byte) 4);
                default:
                    return new AnonymousClass9(mainViewModel, str, continuation, (byte) 5);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) throws Throwable {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            CoroutineScope coroutineScope = (CoroutineScope) obj;
            Continuation continuation = (Continuation) obj2;
            switch (b) {
                case ShellDaemon.$stable /* 0 */:
                    ((AnonymousClass9) create(coroutineScope, continuation)).invokeSuspend(unit);
                    return unit;
                case 1:
                    return ((AnonymousClass9) create(coroutineScope, continuation)).invokeSuspend(unit);
                case 2:
                    return ((AnonymousClass9) create(coroutineScope, continuation)).invokeSuspend(unit);
                case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                    return ((AnonymousClass9) create(coroutineScope, continuation)).invokeSuspend(unit);
                case 4:
                    return ((AnonymousClass9) create(coroutineScope, continuation)).invokeSuspend(unit);
                default:
                    return ((AnonymousClass9) create(coroutineScope, continuation)).invokeSuspend(unit);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objSingletonMap;
            Object objCreateFailure;
            byte b = this.$r8$classId;
            byte b2 = 1;
            String str = this.$nextApproval;
            MainViewModel mainViewModel = this.this$0;
            switch (b) {
                case ShellDaemon.$stable /* 0 */:
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    ResultKt.throwOnFailure(obj);
                    mainViewModel.photosAiLabelApproval$delegate.setValue(str);
                    return Unit.INSTANCE;
                case 1:
                    CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    ResultKt.throwOnFailure(obj);
                    ServiceClient serviceClient = mainViewModel.getServiceClient();
                    mainViewModel.getProfile();
                    MainViewModel$$ExternalSyntheticLambda8 mainViewModel$$ExternalSyntheticLambda8 = new MainViewModel$$ExternalSyntheticLambda8((byte) 17);
                    mainViewModel$$ExternalSyntheticLambda8.f$0 = mainViewModel;
                    VarHandle.storeStoreFence();
                    serviceClient.getClass();
                    if (!StringsKt__StringsJVMKt.startsWith(BuildConfig.SERVICE_URL, "https://", false)) {
                        UiTextKt.failText(R.string.error_server_config, new Object[0]);
                        throw null;
                    }
                    boolean zEnabled = UeCatalog.enabled("ue");
                    String str2 = StringsKt.trimEnd(BuildConfig.SERVICE_URL, '/') + "/api/cmt/catalog?protocol=2&channel=ue&client=709" + (zEnabled ? "&envelope=1" : "");
                    if (str == null || StringsKt.isBlank(str)) {
                        objSingletonMap = EmptyMap.INSTANCE;
                    } else {
                        objSingletonMap = Collections.singletonMap("If-None-Match", str);
                        objSingletonMap.getClass();
                    }
                    MainActivityKt$$ExternalSyntheticLambda8 mainActivityKt$$ExternalSyntheticLambda8 = new MainActivityKt$$ExternalSyntheticLambda8(b2);
                    mainActivityKt$$ExternalSyntheticLambda8.f$0 = serviceClient;
                    mainActivityKt$$ExternalSyntheticLambda8.f$2 = str2;
                    mainActivityKt$$ExternalSyntheticLambda8.f$3 = objSingletonMap;
                    mainActivityKt$$ExternalSyntheticLambda8.f$4 = str;
                    mainActivityKt$$ExternalSyntheticLambda8.f$1 = zEnabled;
                    mainActivityKt$$ExternalSyntheticLambda8.f$5 = mainViewModel$$ExternalSyntheticLambda8;
                    VarHandle.storeStoreFence();
                    return (OffersCatalogFetch) ServiceClient.retryOnTransientIo$default(serviceClient, mainActivityKt$$ExternalSyntheticLambda8);
                case 2:
                    CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    ResultKt.throwOnFailure(obj);
                    return mainViewModel.ueStore.etag("cmtopus-ue-offers", str);
                case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                    CoroutineSingletons coroutineSingletons4 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    ResultKt.throwOnFailure(obj);
                    return mainViewModel.ueStore.etag("cmtopus-ue-runtime", str);
                case 4:
                    CoroutineSingletons coroutineSingletons5 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    ResultKt.throwOnFailure(obj);
                    return mainViewModel.ueStore.etag("cmtopus-ue-runtime-lite", str);
                default:
                    CoroutineSingletons coroutineSingletons6 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    ResultKt.throwOnFailure(obj);
                    ServiceClient serviceClient2 = mainViewModel.getServiceClient();
                    serviceClient2.getClass();
                    try {
                        if (!StringsKt__StringsJVMKt.startsWith(BuildConfig.SERVICE_URL, "https://", false)) {
                            throw new IllegalStateException("HTTPS_REQUIRED");
                        }
                        String lowerCase = StringsKt.trim(str).toString().toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        Pattern patternCompile = Pattern.compile("^[a-f0-9]{64}$");
                        patternCompile.getClass();
                        if (patternCompile.matcher(lowerCase).matches()) {
                            String str3 = StringsKt.trimEnd(BuildConfig.SERVICE_URL, '/') + "/api/cmt/vivo/rf-eligibility?deviceHash=" + lowerCase;
                            HttpResponse httpResponseExecute = serviceClient2.transportFor(str3).execute(new HttpRequest(str3, "GET", null, null, 4000, 4000, 1180));
                            try {
                                if (httpResponseExecute.isSuccessful()) {
                                    byte[] boundedBytes = PayloadDelivery.readBoundedBytes(httpResponseExecute, 4096, false, ServiceClient$postOnce$2$bytes$1.INSTANCE$1);
                                    if (boundedBytes == null) {
                                        httpResponseExecute.close();
                                    } else {
                                        objCreateFailure = Boolean.valueOf(new JSONObject(new String(boundedBytes, Charsets.UTF_8)).optBoolean("eligible", false));
                                        httpResponseExecute.close();
                                    }
                                } else {
                                    httpResponseExecute.drainAndClose();
                                    httpResponseExecute.close();
                                }
                                objCreateFailure = null;
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    ResultKt.closeFinally(httpResponseExecute, th);
                                    throw th2;
                                }
                            }
                        } else {
                            objCreateFailure = Boolean.FALSE;
                        }
                    } catch (Throwable th3) {
                        objCreateFailure = ResultKt.createFailure(th3);
                    }
                    return (Boolean) (objCreateFailure instanceof Result.Failure ? null : objCreateFailure);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$photosAiLabel$1$result$1(MainViewModel mainViewModel, Boolean bool, boolean z, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mainViewModel;
        this.$remove = bool;
        this.$request = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MainViewModel$photosAiLabel$1$result$1(this.this$0, this.$remove, this.$request, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MainViewModel$photosAiLabel$1$result$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:140:0x0308  */
    /* JADX WARN: Code duplicated, block: B:169:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:170:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:173:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c5  */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0370, code lost:
    
        if (r1 == r9) goto L152;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.xuannguyen.cmtoppo.core.SessionStateStore] */
    /* JADX WARN: Type inference failed for: r11v1, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [com.xuannguyen.cmtoppo.core.IShellBridge, com.xuannguyen.cmtoppo.core.RomProfile, java.io.File, kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r15v10, types: [com.xuannguyen.cmtoppo.core.RomProfile] */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v21 */
    /* JADX WARN: Type inference failed for: r15v23 */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v25 */
    /* JADX WARN: Type inference failed for: r15v32 */
    /* JADX WARN: Type inference failed for: r15v33 */
    /* JADX WARN: Type inference failed for: r15v34 */
    /* JADX WARN: Type inference failed for: r15v35 */
    /* JADX WARN: Type inference failed for: r15v36 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9, types: [com.xuannguyen.cmtoppo.core.RomProfile] */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1, types: [android.content.Context, java.lang.Object, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.xuannguyen.cmtoppo.core.RomProfile] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [com.xuannguyen.cmtoppo.core.RomProfile] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v29, types: [com.xuannguyen.cmtoppo.service.ServiceClient] */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r32) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 961
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.MainViewModel$photosAiLabel$1$result$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
