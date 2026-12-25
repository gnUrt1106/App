package com.xuannguyen.cmtoppo;

import com.xuannguyen.cmtoppo.core.HistoricalSessionPolicy;
import com.xuannguyen.cmtoppo.core.JobStore;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import java.io.File;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainViewModel$probeRoot$3 extends SuspendLambda implements Function2 {
    public int I$0;
    public /* synthetic */ Object L$0;
    public Serializable L$1;
    public Object L$2;
    public Unit L$3;
    public boolean Z$0;
    public byte label;
    public final /* synthetic */ MainViewModel this$0;

    /* JADX INFO: renamed from: com.xuannguyen.cmtoppo.MainViewModel$probeRoot$3$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class AnonymousClass3 extends SuspendLambda implements Function2 {
        public final /* synthetic */ File $j;
        public int I$0;
        public long J$0;
        public /* synthetic */ Object L$0;
        public Object L$1;
        public RomProfile L$3;
        public JobStore L$4;
        public HistoricalSessionPolicy.PreservationPlanNotice L$6;
        public byte label;
        public final /* synthetic */ MainViewModel this$0;

        /* JADX INFO: renamed from: com.xuannguyen.cmtoppo.MainViewModel$probeRoot$3$3$6, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
        public final class AnonymousClass6 extends SuspendLambda implements Function2 {
            public final /* synthetic */ RomProfile $activeProfile;
            public final /* synthetic */ File $j;
            public final /* synthetic */ byte $r8$classId;
            public final /* synthetic */ MainViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public /* synthetic */ AnonymousClass6(MainViewModel mainViewModel, File file, RomProfile romProfile, Continuation continuation, byte b) {
                super(2, continuation);
                this.$r8$classId = b;
                this.this$0 = mainViewModel;
                this.$j = file;
                this.$activeProfile = romProfile;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                switch (this.$r8$classId) {
                    case ShellDaemon.$stable /* 0 */:
                        return new AnonymousClass6(this.this$0, this.$j, this.$activeProfile, continuation, (byte) 0);
                    case 1:
                        return new AnonymousClass6(this.this$0, this.$j, this.$activeProfile, continuation, (byte) 1);
                    case 2:
                        return new AnonymousClass6(this.this$0, this.$j, this.$activeProfile, continuation, (byte) 2);
                    case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                        return new AnonymousClass6(this.this$0, this.$j, this.$activeProfile, continuation, (byte) 3);
                    default:
                        return new AnonymousClass6(this.this$0, this.$j, this.$activeProfile, continuation, (byte) 4);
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
                        ((AnonymousClass6) create(coroutineScope, continuation)).invokeSuspend(unit);
                        return unit;
                    case 1:
                        return ((AnonymousClass6) create(coroutineScope, continuation)).invokeSuspend(unit);
                    case 2:
                        return ((AnonymousClass6) create(coroutineScope, continuation)).invokeSuspend(unit);
                    case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                        return ((AnonymousClass6) create(coroutineScope, continuation)).invokeSuspend(unit);
                    default:
                        return ((AnonymousClass6) create(coroutineScope, continuation)).invokeSuspend(unit);
                }
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                byte b = this.$r8$classId;
                RomProfile romProfile = this.$activeProfile;
                File file = this.$j;
                MainViewModel mainViewModel = this.this$0;
                switch (b) {
                    case ShellDaemon.$stable /* 0 */:
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        ResultKt.throwOnFailure(obj);
                        mainViewModel.preservationPrepared$delegate.setValue(new Pair(file.getName(), romProfile.hash));
                        return Unit.INSTANCE;
                    case 1:
                        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                        ResultKt.throwOnFailure(obj);
                        return Boolean.valueOf(mainViewModel.sessionStateStore.isPackageReady(file, romProfile, mainViewModel.isVivoUePreKSuccessReboot(romProfile, file)));
                    case 2:
                        CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                        ResultKt.throwOnFailure(obj);
                        return mainViewModel.clearSupersededOemDownloadState(file, romProfile, mainViewModel.getDownloadState());
                    case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                        CoroutineSingletons coroutineSingletons4 = CoroutineSingletons.COROUTINE_SUSPENDED;
                        ResultKt.throwOnFailure(obj);
                        return Boolean.valueOf(mainViewModel.sessionStateStore.isPackageReady(file, romProfile, mainViewModel.isVivoUePreKSuccessReboot(romProfile, file)));
                    default:
                        CoroutineSingletons coroutineSingletons5 = CoroutineSingletons.COROUTINE_SUSPENDED;
                        ResultKt.throwOnFailure(obj);
                        return Boolean.valueOf(mainViewModel.isPackageReadyCached(romProfile, file));
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(MainViewModel mainViewModel, File file, Continuation continuation) {
            super(2, continuation);
            this.this$0 = mainViewModel;
            this.$j = file;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, this.$j, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:105:0x025a  */
        /* JADX WARN: Code duplicated, block: B:106:0x025b  */
        /* JADX WARN: Code duplicated, block: B:108:0x025e A[Catch: all -> 0x026d, TRY_LEAVE, TryCatch #4 {all -> 0x026d, blocks: (B:103:0x024f, B:108:0x025e), top: B:285:0x024f }] */
        /* JADX WARN: Code duplicated, block: B:112:0x026f  */
        /* JADX WARN: Code duplicated, block: B:116:0x027a  */
        /* JADX WARN: Code duplicated, block: B:119:0x0283  */
        /* JADX WARN: Code duplicated, block: B:127:0x0296  */
        /* JADX WARN: Code duplicated, block: B:130:0x02a4  */
        /* JADX WARN: Code duplicated, block: B:138:0x02bd  */
        /* JADX WARN: Code duplicated, block: B:141:0x02cb  */
        /* JADX WARN: Code duplicated, block: B:147:0x02e1  */
        /* JADX WARN: Code duplicated, block: B:148:0x02e6  */
        /* JADX WARN: Code duplicated, block: B:149:0x02e8  */
        /* JADX WARN: Code duplicated, block: B:152:0x02f7  */
        /* JADX WARN: Code duplicated, block: B:155:0x0314 A[PHI: r0 r3 r8 r9 r21
          0x0314: PHI (r0v102 ??) = (r0v149 ??), (r0v150 ??), (r0v151 ??) binds: [B:151:0x02f5, B:153:0x0310, B:15:0x0091] A[DONT_GENERATE, DONT_INLINE]
          0x0314: PHI (r3v21 com.xuannguyen.cmtoppo.core.IShellBridge) = 
          (r3v20 com.xuannguyen.cmtoppo.core.IShellBridge)
          (r3v20 com.xuannguyen.cmtoppo.core.IShellBridge)
          (r3v26 com.xuannguyen.cmtoppo.core.IShellBridge)
         binds: [B:151:0x02f5, B:153:0x0310, B:15:0x0091] A[DONT_GENERATE, DONT_INLINE]
          0x0314: PHI (r8v28 ??) = (r8v43 ??), (r8v44 ??), (r8v35 ??) binds: [B:151:0x02f5, B:153:0x0310, B:15:0x0091] A[DONT_GENERATE, DONT_INLINE]
          0x0314: PHI (r9v26 com.xuannguyen.cmtoppo.MainViewModel) = 
          (r9v24 com.xuannguyen.cmtoppo.MainViewModel)
          (r9v24 com.xuannguyen.cmtoppo.MainViewModel)
          (r9v27 com.xuannguyen.cmtoppo.MainViewModel)
         binds: [B:151:0x02f5, B:153:0x0310, B:15:0x0091] A[DONT_GENERATE, DONT_INLINE]
          0x0314: PHI (r21v15 java.lang.String) = (r21v13 java.lang.String), (r21v13 java.lang.String), (r21v16 java.lang.String) binds: [B:151:0x02f5, B:153:0x0310, B:15:0x0091] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:157:0x0322  */
        /* JADX WARN: Code duplicated, block: B:159:0x0328  */
        /* JADX WARN: Code duplicated, block: B:161:0x032e  */
        /* JADX WARN: Code duplicated, block: B:165:0x0341  */
        /* JADX WARN: Code duplicated, block: B:167:0x0344  */
        /* JADX WARN: Code duplicated, block: B:170:0x034e  */
        /* JADX WARN: Code duplicated, block: B:174:0x036c  */
        /* JADX WARN: Code duplicated, block: B:177:0x0390  */
        /* JADX WARN: Code duplicated, block: B:178:0x039a  */
        /* JADX WARN: Code duplicated, block: B:17:0x00ad A[PHI: r0 r1 r8 r9 r21
          0x00ad: PHI (r0v80 com.xuannguyen.cmtoppo.core.IShellBridge) = (r0v78 com.xuannguyen.cmtoppo.core.IShellBridge), (r0v101 com.xuannguyen.cmtoppo.core.IShellBridge) binds: [B:98:0x0241, B:16:0x00a0] A[DONT_GENERATE, DONT_INLINE]
          0x00ad: PHI (r1v33 java.lang.Object) = (r1v32 java.lang.Object), (r1v51 java.lang.Object) binds: [B:98:0x0241, B:16:0x00a0] A[DONT_GENERATE, DONT_INLINE]
          0x00ad: PHI (r8v26 kotlin.coroutines.Continuation) = (r8v45 kotlin.coroutines.Continuation), (r8v27 kotlin.coroutines.Continuation) binds: [B:98:0x0241, B:16:0x00a0] A[DONT_GENERATE, DONT_INLINE]
          0x00ad: PHI (r9v24 com.xuannguyen.cmtoppo.MainViewModel) = (r9v22 com.xuannguyen.cmtoppo.MainViewModel), (r9v25 com.xuannguyen.cmtoppo.MainViewModel) binds: [B:98:0x0241, B:16:0x00a0] A[DONT_GENERATE, DONT_INLINE]
          0x00ad: PHI (r21v13 java.lang.String) = (r21v11 java.lang.String), (r21v14 java.lang.String) binds: [B:98:0x0241, B:16:0x00a0] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:181:0x03ad A[Catch: Exception -> 0x0412, TRY_LEAVE, TryCatch #7 {Exception -> 0x0412, blocks: (B:179:0x039c, B:181:0x03ad), top: B:290:0x039c }] */
        /* JADX WARN: Code duplicated, block: B:189:0x03e7  */
        /* JADX WARN: Code duplicated, block: B:190:0x03e9  */
        /* JADX WARN: Code duplicated, block: B:193:0x03ee A[Catch: Exception -> 0x03f3, TryCatch #6 {Exception -> 0x03f3, blocks: (B:191:0x03ea, B:193:0x03ee, B:197:0x03f5, B:187:0x03d0, B:205:0x0417), top: B:289:0x0017 }] */
        /* JADX WARN: Code duplicated, block: B:205:0x0417 A[Catch: Exception -> 0x03f3, TRY_LEAVE, TryCatch #6 {Exception -> 0x03f3, blocks: (B:191:0x03ea, B:193:0x03ee, B:197:0x03f5, B:187:0x03d0, B:205:0x0417), top: B:289:0x0017 }] */
        /* JADX WARN: Code duplicated, block: B:210:0x042d  */
        /* JADX WARN: Code duplicated, block: B:212:0x0435  */
        /* JADX WARN: Code duplicated, block: B:215:0x043d  */
        /* JADX WARN: Code duplicated, block: B:218:0x0465  */
        /* JADX WARN: Code duplicated, block: B:222:0x04b8  */
        /* JADX WARN: Code duplicated, block: B:234:0x04fd  */
        /* JADX WARN: Code duplicated, block: B:235:0x04fe  */
        /* JADX WARN: Code duplicated, block: B:237:0x0501 A[Catch: all -> 0x050e, TRY_LEAVE, TryCatch #8 {all -> 0x050e, blocks: (B:232:0x04f0, B:237:0x0501), top: B:292:0x04f0 }] */
        /* JADX WARN: Code duplicated, block: B:241:0x0510  */
        /* JADX WARN: Code duplicated, block: B:245:0x051b  */
        /* JADX WARN: Code duplicated, block: B:248:0x0520  */
        /* JADX WARN: Code duplicated, block: B:249:0x0523  */
        /* JADX WARN: Code duplicated, block: B:252:0x052a  */
        /* JADX WARN: Code duplicated, block: B:254:0x0532  */
        /* JADX WARN: Code duplicated, block: B:257:0x054e  */
        /* JADX WARN: Code duplicated, block: B:260:0x0572  */
        /* JADX WARN: Code duplicated, block: B:263:0x0594  */
        /* JADX WARN: Code duplicated, block: B:273:0x05e7  */
        /* JADX WARN: Code duplicated, block: B:279:0x04c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:285:0x024f A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:292:0x04f0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:294:0x02b8 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:295:0x02b3 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:298:0x029e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:300:0x02dc A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:301:0x02da A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:302:? A[LOOP:1: B:139:0x02c5->B:302:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:90:0x0201 A[PHI: r21
          0x0201: PHI (r21v6 java.lang.String) = 
          (r21v4 java.lang.String)
          (r21v4 java.lang.String)
          (r21v4 java.lang.String)
          (r21v5 java.lang.String)
          (r21v7 java.lang.String)
         binds: [B:78:0x01c8, B:80:0x01d2, B:84:0x01e7, B:21:0x00d2, B:89:0x01fc] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:93:0x0212  */
        /* JADX WARN: Code duplicated, block: B:97:0x0232 A[PHI: r0 r8 r9 r21
          0x0232: PHI (r0v77 java.lang.Object) = (r0v73 java.lang.Object), (r0v79 java.lang.Object) binds: [B:95:0x022e, B:18:0x00b0] A[DONT_GENERATE, DONT_INLINE]
          0x0232: PHI (r8v24 kotlin.coroutines.Continuation) = (r8v23 kotlin.coroutines.Continuation), (r8v25 kotlin.coroutines.Continuation) binds: [B:95:0x022e, B:18:0x00b0] A[DONT_GENERATE, DONT_INLINE]
          0x0232: PHI (r9v22 com.xuannguyen.cmtoppo.MainViewModel) = (r9v21 com.xuannguyen.cmtoppo.MainViewModel), (r9v23 com.xuannguyen.cmtoppo.MainViewModel) binds: [B:95:0x022e, B:18:0x00b0] A[DONT_GENERATE, DONT_INLINE]
          0x0232: PHI (r21v11 java.lang.String) = (r21v9 java.lang.String), (r21v12 java.lang.String) binds: [B:95:0x022e, B:18:0x00b0] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code restructure failed: missing block: B:265:0x05c8, code lost:
        
            if (r3 == r7) goto L266;
         */
        /* JADX WARN: Code restructure failed: missing block: B:87:0x01f8, code lost:
        
            if (r0 == r7) goto L266;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v102 */
        /* JADX WARN: Type inference failed for: r0v103, types: [com.xuannguyen.cmtoppo.core.SessionStateStore] */
        /* JADX WARN: Type inference failed for: r0v145 */
        /* JADX WARN: Type inference failed for: r0v147 */
        /* JADX WARN: Type inference failed for: r0v148 */
        /* JADX WARN: Type inference failed for: r0v149 */
        /* JADX WARN: Type inference failed for: r0v150 */
        /* JADX WARN: Type inference failed for: r0v151 */
        /* JADX WARN: Type inference failed for: r0v152 */
        /* JADX WARN: Type inference failed for: r0v153 */
        /* JADX WARN: Type inference failed for: r0v154 */
        /* JADX WARN: Type inference failed for: r0v31 */
        /* JADX WARN: Type inference failed for: r0v33, types: [com.xuannguyen.cmtoppo.core.JobStore] */
        /* JADX WARN: Type inference failed for: r0v35, types: [com.xuannguyen.cmtoppo.core.JobStore] */
        /* JADX WARN: Type inference failed for: r0v86 */
        /* JADX WARN: Type inference failed for: r0v87, types: [com.xuannguyen.cmtoppo.core.RomProfile, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r0v90 */
        /* JADX WARN: Type inference failed for: r0v93 */
        /* JADX WARN: Type inference failed for: r0v94, types: [com.xuannguyen.cmtoppo.core.RomProfile] */
        /* JADX WARN: Type inference failed for: r0v95 */
        /* JADX WARN: Type inference failed for: r10v1, types: [com.xuannguyen.cmtoppo.core.RomProfile] */
        /* JADX WARN: Type inference failed for: r10v30 */
        /* JADX WARN: Type inference failed for: r10v32 */
        /* JADX WARN: Type inference failed for: r10v36 */
        /* JADX WARN: Type inference failed for: r10v37 */
        /* JADX WARN: Type inference failed for: r10v38 */
        /* JADX WARN: Type inference failed for: r12v11 */
        /* JADX WARN: Type inference failed for: r12v14 */
        /* JADX WARN: Type inference failed for: r12v15 */
        /* JADX WARN: Type inference failed for: r12v16 */
        /* JADX WARN: Type inference failed for: r12v17 */
        /* JADX WARN: Type inference failed for: r12v18 */
        /* JADX WARN: Type inference failed for: r12v2, types: [com.xuannguyen.cmtoppo.core.IShellBridge, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r12v3 */
        /* JADX WARN: Type inference failed for: r12v7 */
        /* JADX WARN: Type inference failed for: r14v0 */
        /* JADX WARN: Type inference failed for: r14v1 */
        /* JADX WARN: Type inference failed for: r14v10 */
        /* JADX WARN: Type inference failed for: r14v12 */
        /* JADX WARN: Type inference failed for: r14v14 */
        /* JADX WARN: Type inference failed for: r14v16 */
        /* JADX WARN: Type inference failed for: r14v17 */
        /* JADX WARN: Type inference failed for: r14v18 */
        /* JADX WARN: Type inference failed for: r14v2, types: [java.io.File] */
        /* JADX WARN: Type inference failed for: r14v20 */
        /* JADX WARN: Type inference failed for: r14v21 */
        /* JADX WARN: Type inference failed for: r14v22 */
        /* JADX WARN: Type inference failed for: r14v23 */
        /* JADX WARN: Type inference failed for: r14v24 */
        /* JADX WARN: Type inference failed for: r14v25 */
        /* JADX WARN: Type inference failed for: r14v3, types: [java.io.File] */
        /* JADX WARN: Type inference failed for: r14v4 */
        /* JADX WARN: Type inference failed for: r14v5, types: [java.io.File] */
        /* JADX WARN: Type inference failed for: r14v6, types: [java.io.File] */
        /* JADX WARN: Type inference failed for: r19v1, types: [kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r1v15, types: [com.xuannguyen.cmtoppo.core.RomProfile] */
        /* JADX WARN: Type inference failed for: r1v20 */
        /* JADX WARN: Type inference failed for: r1v21, types: [com.xuannguyen.cmtoppo.core.RomProfile] */
        /* JADX WARN: Type inference failed for: r1v22, types: [com.xuannguyen.cmtoppo.core.RomProfile] */
        /* JADX WARN: Type inference failed for: r1v52, types: [com.xuannguyen.cmtoppo.core.RomProfile] */
        /* JADX WARN: Type inference failed for: r1v53 */
        /* JADX WARN: Type inference failed for: r1v58 */
        /* JADX WARN: Type inference failed for: r1v59 */
        /* JADX WARN: Type inference failed for: r1v60 */
        /* JADX WARN: Type inference failed for: r1v61 */
        /* JADX WARN: Type inference failed for: r2v34 */
        /* JADX WARN: Type inference failed for: r2v35, types: [java.io.File] */
        /* JADX WARN: Type inference failed for: r2v56 */
        /* JADX WARN: Type inference failed for: r5v1 */
        /* JADX WARN: Type inference failed for: r5v2, types: [com.xuannguyen.cmtoppo.core.RomProfile] */
        /* JADX WARN: Type inference failed for: r5v28 */
        /* JADX WARN: Type inference failed for: r8v10, types: [com.xuannguyen.cmtoppo.service.ServiceClient] */
        /* JADX WARN: Type inference failed for: r8v2 */
        /* JADX WARN: Type inference failed for: r8v28, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r8v3, types: [com.xuannguyen.cmtoppo.core.JobStore] */
        /* JADX WARN: Type inference failed for: r8v32 */
        /* JADX WARN: Type inference failed for: r8v35 */
        /* JADX WARN: Type inference failed for: r8v4 */
        /* JADX WARN: Type inference failed for: r8v42 */
        /* JADX WARN: Type inference failed for: r8v43 */
        /* JADX WARN: Type inference failed for: r8v44 */
        /* JADX WARN: Type inference failed for: r8v5 */
        /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r9v1, types: [com.xuannguyen.cmtoppo.core.IShellBridge] */
        /* JADX WARN: Type inference failed for: r9v31 */
        /* JADX WARN: Type inference failed for: r9v32 */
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
        public final java.lang.Object invokeSuspend(java.lang.Object r33) throws java.lang.Exception {
            /*
                Method dump skipped, instruction units count: 1550
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.MainViewModel$probeRoot$3.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$probeRoot$3(MainViewModel mainViewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mainViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MainViewModel$probeRoot$3 mainViewModel$probeRoot$3 = new MainViewModel$probeRoot$3(this.this$0, continuation);
        mainViewModel$probeRoot$3.L$0 = obj;
        return mainViewModel$probeRoot$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MainViewModel$probeRoot$3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:114:0x027d A[Catch: all -> 0x003d, TRY_ENTER, TryCatch #3 {all -> 0x003d, blocks: (B:9:0x0036, B:153:0x0359, B:140:0x0302, B:146:0x0329, B:148:0x0337, B:150:0x033d, B:145:0x0326, B:139:0x02fe, B:20:0x006e, B:24:0x0080, B:75:0x01b8, B:77:0x01c8, B:85:0x0202, B:87:0x0206, B:90:0x020e, B:92:0x0218, B:94:0x0222, B:96:0x0228, B:98:0x0234, B:101:0x023b, B:103:0x0241, B:105:0x0247, B:114:0x027d, B:118:0x0285, B:120:0x028d, B:122:0x02ab, B:124:0x02b7, B:121:0x02a7, B:159:0x0378, B:30:0x00a0, B:64:0x0177, B:71:0x019b, B:33:0x00ab, B:61:0x015d, B:36:0x00b2, B:56:0x0141, B:57:0x0143, B:37:0x00b9, B:51:0x0120, B:53:0x012a, B:38:0x00bd, B:41:0x00c4, B:43:0x00e2, B:46:0x0103, B:48:0x0110, B:83:0x01f9, B:84:0x0201, B:142:0x0308), top: B:167:0x0016, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x0283  */
    /* JADX WARN: Code duplicated, block: B:117:0x0284  */
    /* JADX WARN: Code duplicated, block: B:120:0x028d A[Catch: all -> 0x003d, TryCatch #3 {all -> 0x003d, blocks: (B:9:0x0036, B:153:0x0359, B:140:0x0302, B:146:0x0329, B:148:0x0337, B:150:0x033d, B:145:0x0326, B:139:0x02fe, B:20:0x006e, B:24:0x0080, B:75:0x01b8, B:77:0x01c8, B:85:0x0202, B:87:0x0206, B:90:0x020e, B:92:0x0218, B:94:0x0222, B:96:0x0228, B:98:0x0234, B:101:0x023b, B:103:0x0241, B:105:0x0247, B:114:0x027d, B:118:0x0285, B:120:0x028d, B:122:0x02ab, B:124:0x02b7, B:121:0x02a7, B:159:0x0378, B:30:0x00a0, B:64:0x0177, B:71:0x019b, B:33:0x00ab, B:61:0x015d, B:36:0x00b2, B:56:0x0141, B:57:0x0143, B:37:0x00b9, B:51:0x0120, B:53:0x012a, B:38:0x00bd, B:41:0x00c4, B:43:0x00e2, B:46:0x0103, B:48:0x0110, B:83:0x01f9, B:84:0x0201, B:142:0x0308), top: B:167:0x0016, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x02a7 A[Catch: all -> 0x003d, TryCatch #3 {all -> 0x003d, blocks: (B:9:0x0036, B:153:0x0359, B:140:0x0302, B:146:0x0329, B:148:0x0337, B:150:0x033d, B:145:0x0326, B:139:0x02fe, B:20:0x006e, B:24:0x0080, B:75:0x01b8, B:77:0x01c8, B:85:0x0202, B:87:0x0206, B:90:0x020e, B:92:0x0218, B:94:0x0222, B:96:0x0228, B:98:0x0234, B:101:0x023b, B:103:0x0241, B:105:0x0247, B:114:0x027d, B:118:0x0285, B:120:0x028d, B:122:0x02ab, B:124:0x02b7, B:121:0x02a7, B:159:0x0378, B:30:0x00a0, B:64:0x0177, B:71:0x019b, B:33:0x00ab, B:61:0x015d, B:36:0x00b2, B:56:0x0141, B:57:0x0143, B:37:0x00b9, B:51:0x0120, B:53:0x012a, B:38:0x00bd, B:41:0x00c4, B:43:0x00e2, B:46:0x0103, B:48:0x0110, B:83:0x01f9, B:84:0x0201, B:142:0x0308), top: B:167:0x0016, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x02b7 A[Catch: all -> 0x003d, TRY_LEAVE, TryCatch #3 {all -> 0x003d, blocks: (B:9:0x0036, B:153:0x0359, B:140:0x0302, B:146:0x0329, B:148:0x0337, B:150:0x033d, B:145:0x0326, B:139:0x02fe, B:20:0x006e, B:24:0x0080, B:75:0x01b8, B:77:0x01c8, B:85:0x0202, B:87:0x0206, B:90:0x020e, B:92:0x0218, B:94:0x0222, B:96:0x0228, B:98:0x0234, B:101:0x023b, B:103:0x0241, B:105:0x0247, B:114:0x027d, B:118:0x0285, B:120:0x028d, B:122:0x02ab, B:124:0x02b7, B:121:0x02a7, B:159:0x0378, B:30:0x00a0, B:64:0x0177, B:71:0x019b, B:33:0x00ab, B:61:0x015d, B:36:0x00b2, B:56:0x0141, B:57:0x0143, B:37:0x00b9, B:51:0x0120, B:53:0x012a, B:38:0x00bd, B:41:0x00c4, B:43:0x00e2, B:46:0x0103, B:48:0x0110, B:83:0x01f9, B:84:0x0201, B:142:0x0308), top: B:167:0x0016, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x02de  */
    /* JADX WARN: Code duplicated, block: B:128:0x02df A[Catch: all -> 0x02fc, TRY_LEAVE, TryCatch #2 {all -> 0x02fc, blocks: (B:125:0x02c6, B:128:0x02df), top: B:168:0x02c6 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:148:0x0337 A[Catch: all -> 0x003d, TryCatch #3 {all -> 0x003d, blocks: (B:9:0x0036, B:153:0x0359, B:140:0x0302, B:146:0x0329, B:148:0x0337, B:150:0x033d, B:145:0x0326, B:139:0x02fe, B:20:0x006e, B:24:0x0080, B:75:0x01b8, B:77:0x01c8, B:85:0x0202, B:87:0x0206, B:90:0x020e, B:92:0x0218, B:94:0x0222, B:96:0x0228, B:98:0x0234, B:101:0x023b, B:103:0x0241, B:105:0x0247, B:114:0x027d, B:118:0x0285, B:120:0x028d, B:122:0x02ab, B:124:0x02b7, B:121:0x02a7, B:159:0x0378, B:30:0x00a0, B:64:0x0177, B:71:0x019b, B:33:0x00ab, B:61:0x015d, B:36:0x00b2, B:56:0x0141, B:57:0x0143, B:37:0x00b9, B:51:0x0120, B:53:0x012a, B:38:0x00bd, B:41:0x00c4, B:43:0x00e2, B:46:0x0103, B:48:0x0110, B:83:0x01f9, B:84:0x0201, B:142:0x0308), top: B:167:0x0016, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:154:0x0360  */
    /* JADX WARN: Code duplicated, block: B:165:0x0308 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x0103 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00e2 A[Catch: all -> 0x003d, Exception -> 0x0088, TryCatch #1 {Exception -> 0x0088, blocks: (B:24:0x0080, B:75:0x01b8, B:77:0x01c8, B:30:0x00a0, B:64:0x0177, B:71:0x019b, B:33:0x00ab, B:61:0x015d, B:36:0x00b2, B:56:0x0141, B:57:0x0143, B:37:0x00b9, B:51:0x0120, B:53:0x012a, B:38:0x00bd, B:41:0x00c4, B:43:0x00e2, B:46:0x0103, B:48:0x0110, B:83:0x01f9, B:84:0x0201), top: B:167:0x0016, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0110 A[Catch: all -> 0x003d, Exception -> 0x0088, TryCatch #1 {Exception -> 0x0088, blocks: (B:24:0x0080, B:75:0x01b8, B:77:0x01c8, B:30:0x00a0, B:64:0x0177, B:71:0x019b, B:33:0x00ab, B:61:0x015d, B:36:0x00b2, B:56:0x0141, B:57:0x0143, B:37:0x00b9, B:51:0x0120, B:53:0x012a, B:38:0x00bd, B:41:0x00c4, B:43:0x00e2, B:46:0x0103, B:48:0x0110, B:83:0x01f9, B:84:0x0201), top: B:167:0x0016, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x011e A[EDGE_INSN: B:50:0x011e->B:162:0x0390 BREAK  A[LOOP:0: B:41:0x00c4->B:175:?]] */
    /* JADX WARN: Code duplicated, block: B:51:0x0120 A[Catch: all -> 0x003d, Exception -> 0x0088, TryCatch #1 {Exception -> 0x0088, blocks: (B:24:0x0080, B:75:0x01b8, B:77:0x01c8, B:30:0x00a0, B:64:0x0177, B:71:0x019b, B:33:0x00ab, B:61:0x015d, B:36:0x00b2, B:56:0x0141, B:57:0x0143, B:37:0x00b9, B:51:0x0120, B:53:0x012a, B:38:0x00bd, B:41:0x00c4, B:43:0x00e2, B:46:0x0103, B:48:0x0110, B:83:0x01f9, B:84:0x0201), top: B:167:0x0016, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x012a A[Catch: all -> 0x003d, Exception -> 0x0088, TryCatch #1 {Exception -> 0x0088, blocks: (B:24:0x0080, B:75:0x01b8, B:77:0x01c8, B:30:0x00a0, B:64:0x0177, B:71:0x019b, B:33:0x00ab, B:61:0x015d, B:36:0x00b2, B:56:0x0141, B:57:0x0143, B:37:0x00b9, B:51:0x0120, B:53:0x012a, B:38:0x00bd, B:41:0x00c4, B:43:0x00e2, B:46:0x0103, B:48:0x0110, B:83:0x01f9, B:84:0x0201), top: B:167:0x0016, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x013f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0141 A[Catch: all -> 0x003d, Exception -> 0x0088, PHI: r0 r10
      0x0141: PHI (r0v71 boolean) = (r0v69 boolean), (r0v72 boolean) binds: [B:54:0x013d, B:36:0x00b2] A[DONT_GENERATE, DONT_INLINE]
      0x0141: PHI (r10v15 java.lang.Object) = (r10v13 java.lang.Object), (r10v17 java.lang.Object) binds: [B:54:0x013d, B:36:0x00b2] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {Exception -> 0x0088, blocks: (B:24:0x0080, B:75:0x01b8, B:77:0x01c8, B:30:0x00a0, B:64:0x0177, B:71:0x019b, B:33:0x00ab, B:61:0x015d, B:36:0x00b2, B:56:0x0141, B:57:0x0143, B:37:0x00b9, B:51:0x0120, B:53:0x012a, B:38:0x00bd, B:41:0x00c4, B:43:0x00e2, B:46:0x0103, B:48:0x0110, B:83:0x01f9, B:84:0x0201), top: B:167:0x0016, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0143 A[Catch: all -> 0x003d, Exception -> 0x0088, PHI: r0 r10
      0x0143: PHI (r0v70 boolean) = (r0v69 boolean), (r0v71 boolean) binds: [B:52:0x0128, B:56:0x0141] A[DONT_GENERATE, DONT_INLINE]
      0x0143: PHI (r10v14 java.io.File) = (r10v10 java.io.File), (r10v16 java.io.File) binds: [B:52:0x0128, B:56:0x0141] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {Exception -> 0x0088, blocks: (B:24:0x0080, B:75:0x01b8, B:77:0x01c8, B:30:0x00a0, B:64:0x0177, B:71:0x019b, B:33:0x00ab, B:61:0x015d, B:36:0x00b2, B:56:0x0141, B:57:0x0143, B:37:0x00b9, B:51:0x0120, B:53:0x012a, B:38:0x00bd, B:41:0x00c4, B:43:0x00e2, B:46:0x0103, B:48:0x0110, B:83:0x01f9, B:84:0x0201), top: B:167:0x0016, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x015a  */
    /* JADX WARN: Code duplicated, block: B:60:0x015c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0175  */
    /* JADX WARN: Code duplicated, block: B:64:0x0177 A[Catch: all -> 0x003d, Exception -> 0x0088, PHI: r0 r6
      0x0177: PHI (r0v75 boolean) = (r0v73 boolean), (r0v80 boolean) binds: [B:62:0x0173, B:30:0x00a0] A[DONT_GENERATE, DONT_INLINE]
      0x0177: PHI (r6v8 java.io.File) = (r6v5 java.io.File), (r6v10 java.io.File) binds: [B:62:0x0173, B:30:0x00a0] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #1 {Exception -> 0x0088, blocks: (B:24:0x0080, B:75:0x01b8, B:77:0x01c8, B:30:0x00a0, B:64:0x0177, B:71:0x019b, B:33:0x00ab, B:61:0x015d, B:36:0x00b2, B:56:0x0141, B:57:0x0143, B:37:0x00b9, B:51:0x0120, B:53:0x012a, B:38:0x00bd, B:41:0x00c4, B:43:0x00e2, B:46:0x0103, B:48:0x0110, B:83:0x01f9, B:84:0x0201), top: B:167:0x0016, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x017f  */
    /* JADX WARN: Code duplicated, block: B:71:0x019b A[Catch: all -> 0x003d, Exception -> 0x0088, TRY_ENTER, TryCatch #1 {Exception -> 0x0088, blocks: (B:24:0x0080, B:75:0x01b8, B:77:0x01c8, B:30:0x00a0, B:64:0x0177, B:71:0x019b, B:33:0x00ab, B:61:0x015d, B:36:0x00b2, B:56:0x0141, B:57:0x0143, B:37:0x00b9, B:51:0x0120, B:53:0x012a, B:38:0x00bd, B:41:0x00c4, B:43:0x00e2, B:46:0x0103, B:48:0x0110, B:83:0x01f9, B:84:0x0201), top: B:167:0x0016, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:74:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c8 A[Catch: all -> 0x003d, Exception -> 0x0088, TRY_LEAVE, TryCatch #1 {Exception -> 0x0088, blocks: (B:24:0x0080, B:75:0x01b8, B:77:0x01c8, B:30:0x00a0, B:64:0x0177, B:71:0x019b, B:33:0x00ab, B:61:0x015d, B:36:0x00b2, B:56:0x0141, B:57:0x0143, B:37:0x00b9, B:51:0x0120, B:53:0x012a, B:38:0x00bd, B:41:0x00c4, B:43:0x00e2, B:46:0x0103, B:48:0x0110, B:83:0x01f9, B:84:0x0201), top: B:167:0x0016, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01f9 A[Catch: all -> 0x003d, Exception -> 0x0088, TRY_ENTER, TryCatch #1 {Exception -> 0x0088, blocks: (B:24:0x0080, B:75:0x01b8, B:77:0x01c8, B:30:0x00a0, B:64:0x0177, B:71:0x019b, B:33:0x00ab, B:61:0x015d, B:36:0x00b2, B:56:0x0141, B:57:0x0143, B:37:0x00b9, B:51:0x0120, B:53:0x012a, B:38:0x00bd, B:41:0x00c4, B:43:0x00e2, B:46:0x0103, B:48:0x0110, B:83:0x01f9, B:84:0x0201), top: B:167:0x0016, outer: #3 }] */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0275, code lost:
    
        if (r12.refreshUiDiskSnapshot(r21) == r3) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0371, code lost:
    
        if (r12.refreshUiDiskSnapshot(r21) == r3) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x038e, code lost:
    
        if (r12.refreshUiDiskSnapshot(r21) == r3) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0193, code lost:
    
        if (r12.refreshUiDiskSnapshot(r21) == r3) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01f1, code lost:
    
        if (r12.refreshUiDiskSnapshot(r21) == r3) goto L162;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 952
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.MainViewModel$probeRoot$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
