package com.xuannguyen.cmtoppo;

import java.io.File;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainViewModel$activate$4 extends SuspendLambda implements Function2 {
    public final /* synthetic */ String $action;
    public final /* synthetic */ boolean $deferredSuperSyncPrepare;
    public final /* synthetic */ File $initialJob;
    public final /* synthetic */ boolean $manual;
    public final /* synthetic */ String $network;
    public final /* synthetic */ Function0 $onRecovered;
    public final /* synthetic */ String $orderId;
    public final /* synthetic */ long $requestStarted;
    public final /* synthetic */ String $secret;
    public final /* synthetic */ String $txId;
    public Serializable L$0;
    public Object L$1;
    public Object L$2;
    public Unit L$4;
    public byte label;
    public final /* synthetic */ MainViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$activate$4(boolean z, String str, MainViewModel mainViewModel, File file, Function0 function0, String str2, String str3, boolean z2, String str4, String str5, long j, Continuation continuation) {
        super(2, continuation);
        this.$deferredSuperSyncPrepare = z;
        this.$action = str;
        this.this$0 = mainViewModel;
        this.$initialJob = file;
        this.$onRecovered = function0;
        this.$orderId = str2;
        this.$secret = str3;
        this.$manual = z2;
        this.$network = str4;
        this.$txId = str5;
        this.$requestStarted = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MainViewModel$activate$4(this.$deferredSuperSyncPrepare, this.$action, this.this$0, this.$initialJob, this.$onRecovered, this.$orderId, this.$secret, this.$manual, this.$network, this.$txId, this.$requestStarted, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MainViewModel$activate$4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:121:0x030b  */
    /* JADX WARN: Code duplicated, block: B:122:0x030d A[Catch: all -> 0x0065, Exception -> 0x006a, PHI: r0 r9 r18 r27 r28 r29
      0x030d: PHI (r0v45 java.io.File) = (r0v42 java.io.File), (r0v47 java.io.File) binds: [B:120:0x0309, B:66:0x01e7] A[DONT_GENERATE, DONT_INLINE]
      0x030d: PHI (r9v24 java.lang.Object) = (r9v23 java.lang.Object), (r9v27 java.lang.Object) binds: [B:120:0x0309, B:66:0x01e7] A[DONT_GENERATE, DONT_INLINE]
      0x030d: PHI (r18v8 java.lang.String) = (r18v6 java.lang.String), (r18v9 java.lang.String) binds: [B:120:0x0309, B:66:0x01e7] A[DONT_GENERATE, DONT_INLINE]
      0x030d: PHI (r27v8 java.lang.String) = (r27v6 java.lang.String), (r27v9 java.lang.String) binds: [B:120:0x0309, B:66:0x01e7] A[DONT_GENERATE, DONT_INLINE]
      0x030d: PHI (r28v7 java.lang.String) = (r28v5 java.lang.String), (r28v8 java.lang.String) binds: [B:120:0x0309, B:66:0x01e7] A[DONT_GENERATE, DONT_INLINE]
      0x030d: PHI (r29v7 java.lang.String) = (r29v5 java.lang.String), (r29v8 java.lang.String) binds: [B:120:0x0309, B:66:0x01e7] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {all -> 0x0065, blocks: (B:9:0x0055, B:18:0x0080, B:21:0x009f, B:24:0x00bf, B:27:0x00db, B:30:0x00f9, B:33:0x010e, B:42:0x014e, B:192:0x04ab, B:45:0x0163, B:48:0x0176, B:52:0x018b, B:56:0x01a6, B:151:0x03a0, B:153:0x03a8, B:160:0x03cb, B:162:0x03d9, B:165:0x03ea, B:166:0x03f9, B:167:0x03fa, B:59:0x01b9, B:141:0x036e, B:148:0x0390, B:62:0x01d0, B:125:0x0320, B:130:0x0334, B:132:0x033a, B:134:0x033f, B:136:0x0345, B:138:0x0353, B:128:0x0329, B:129:0x0333, B:65:0x01e4, B:122:0x030d, B:68:0x01f7, B:119:0x02f4, B:69:0x0204, B:85:0x025d, B:90:0x0271, B:92:0x027f, B:94:0x0287, B:96:0x028d, B:98:0x02a0, B:103:0x02af, B:105:0x02bc, B:107:0x02c2, B:116:0x02e6, B:110:0x02c9, B:111:0x02cd, B:113:0x02d3, B:70:0x0212, B:82:0x023c, B:88:0x026d, B:74:0x021b, B:78:0x0230), top: B:395:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x031e  */
    /* JADX WARN: Code duplicated, block: B:125:0x0320 A[Catch: all -> 0x0065, Exception -> 0x006a, PHI: r0 r9 r13 r18 r27 r28 r29
      0x0320: PHI (r0v49 java.io.File) = (r0v45 java.io.File), (r0v54 java.io.File) binds: [B:123:0x031c, B:63:0x01d3] A[DONT_GENERATE, DONT_INLINE]
      0x0320: PHI (r9v36 java.lang.Object) = (r9v26 java.lang.Object), (r9v39 java.lang.Object) binds: [B:123:0x031c, B:63:0x01d3] A[DONT_GENERATE, DONT_INLINE]
      0x0320: PHI (r13v20 int A[IMMUTABLE_TYPE]) = (r13v17 int), (r13v21 int) binds: [B:123:0x031c, B:63:0x01d3] A[DONT_GENERATE, DONT_INLINE]
      0x0320: PHI (r18v11 java.lang.String) = (r18v8 java.lang.String), (r18v12 java.lang.String) binds: [B:123:0x031c, B:63:0x01d3] A[DONT_GENERATE, DONT_INLINE]
      0x0320: PHI (r27v11 java.lang.String) = (r27v8 java.lang.String), (r27v12 java.lang.String) binds: [B:123:0x031c, B:63:0x01d3] A[DONT_GENERATE, DONT_INLINE]
      0x0320: PHI (r28v10 java.lang.String) = (r28v7 java.lang.String), (r28v11 java.lang.String) binds: [B:123:0x031c, B:63:0x01d3] A[DONT_GENERATE, DONT_INLINE]
      0x0320: PHI (r29v10 java.lang.String) = (r29v7 java.lang.String), (r29v11 java.lang.String) binds: [B:123:0x031c, B:63:0x01d3] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {all -> 0x0065, blocks: (B:9:0x0055, B:18:0x0080, B:21:0x009f, B:24:0x00bf, B:27:0x00db, B:30:0x00f9, B:33:0x010e, B:42:0x014e, B:192:0x04ab, B:45:0x0163, B:48:0x0176, B:52:0x018b, B:56:0x01a6, B:151:0x03a0, B:153:0x03a8, B:160:0x03cb, B:162:0x03d9, B:165:0x03ea, B:166:0x03f9, B:167:0x03fa, B:59:0x01b9, B:141:0x036e, B:148:0x0390, B:62:0x01d0, B:125:0x0320, B:130:0x0334, B:132:0x033a, B:134:0x033f, B:136:0x0345, B:138:0x0353, B:128:0x0329, B:129:0x0333, B:65:0x01e4, B:122:0x030d, B:68:0x01f7, B:119:0x02f4, B:69:0x0204, B:85:0x025d, B:90:0x0271, B:92:0x027f, B:94:0x0287, B:96:0x028d, B:98:0x02a0, B:103:0x02af, B:105:0x02bc, B:107:0x02c2, B:116:0x02e6, B:110:0x02c9, B:111:0x02cd, B:113:0x02d3, B:70:0x0212, B:82:0x023c, B:88:0x026d, B:74:0x021b, B:78:0x0230), top: B:395:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x0328  */
    /* JADX WARN: Code duplicated, block: B:128:0x0329 A[Catch: all -> 0x0065, Exception -> 0x006a, TryCatch #3 {all -> 0x0065, blocks: (B:9:0x0055, B:18:0x0080, B:21:0x009f, B:24:0x00bf, B:27:0x00db, B:30:0x00f9, B:33:0x010e, B:42:0x014e, B:192:0x04ab, B:45:0x0163, B:48:0x0176, B:52:0x018b, B:56:0x01a6, B:151:0x03a0, B:153:0x03a8, B:160:0x03cb, B:162:0x03d9, B:165:0x03ea, B:166:0x03f9, B:167:0x03fa, B:59:0x01b9, B:141:0x036e, B:148:0x0390, B:62:0x01d0, B:125:0x0320, B:130:0x0334, B:132:0x033a, B:134:0x033f, B:136:0x0345, B:138:0x0353, B:128:0x0329, B:129:0x0333, B:65:0x01e4, B:122:0x030d, B:68:0x01f7, B:119:0x02f4, B:69:0x0204, B:85:0x025d, B:90:0x0271, B:92:0x027f, B:94:0x0287, B:96:0x028d, B:98:0x02a0, B:103:0x02af, B:105:0x02bc, B:107:0x02c2, B:116:0x02e6, B:110:0x02c9, B:111:0x02cd, B:113:0x02d3, B:70:0x0212, B:82:0x023c, B:88:0x026d, B:74:0x021b, B:78:0x0230), top: B:395:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x0334 A[Catch: all -> 0x0065, Exception -> 0x0753, PHI: r0 r18 r27 r28 r29
      0x0334: PHI (r0v48 java.io.File) = 
      (r0v38 java.io.File)
      (r0v38 java.io.File)
      (r0v38 java.io.File)
      (r0v38 java.io.File)
      (r0v38 java.io.File)
      (r0v49 java.io.File)
     binds: [B:91:0x027d, B:93:0x0285, B:95:0x028b, B:102:0x02ad, B:104:0x02ba, B:127:0x0328] A[DONT_GENERATE, DONT_INLINE]
      0x0334: PHI (r18v10 java.lang.String) = 
      (r18v3 java.lang.String)
      (r18v3 java.lang.String)
      (r18v3 java.lang.String)
      (r18v3 java.lang.String)
      (r18v3 java.lang.String)
      (r18v11 java.lang.String)
     binds: [B:91:0x027d, B:93:0x0285, B:95:0x028b, B:102:0x02ad, B:104:0x02ba, B:127:0x0328] A[DONT_GENERATE, DONT_INLINE]
      0x0334: PHI (r27v10 java.lang.String) = 
      (r27v3 java.lang.String)
      (r27v3 java.lang.String)
      (r27v3 java.lang.String)
      (r27v3 java.lang.String)
      (r27v3 java.lang.String)
      (r27v11 java.lang.String)
     binds: [B:91:0x027d, B:93:0x0285, B:95:0x028b, B:102:0x02ad, B:104:0x02ba, B:127:0x0328] A[DONT_GENERATE, DONT_INLINE]
      0x0334: PHI (r28v9 java.lang.String) = 
      (r28v2 java.lang.String)
      (r28v2 java.lang.String)
      (r28v2 java.lang.String)
      (r28v2 java.lang.String)
      (r28v2 java.lang.String)
      (r28v10 java.lang.String)
     binds: [B:91:0x027d, B:93:0x0285, B:95:0x028b, B:102:0x02ad, B:104:0x02ba, B:127:0x0328] A[DONT_GENERATE, DONT_INLINE]
      0x0334: PHI (r29v9 java.lang.String) = 
      (r29v2 java.lang.String)
      (r29v2 java.lang.String)
      (r29v2 java.lang.String)
      (r29v2 java.lang.String)
      (r29v2 java.lang.String)
      (r29v10 java.lang.String)
     binds: [B:91:0x027d, B:93:0x0285, B:95:0x028b, B:102:0x02ad, B:104:0x02ba, B:127:0x0328] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x0065, blocks: (B:9:0x0055, B:18:0x0080, B:21:0x009f, B:24:0x00bf, B:27:0x00db, B:30:0x00f9, B:33:0x010e, B:42:0x014e, B:192:0x04ab, B:45:0x0163, B:48:0x0176, B:52:0x018b, B:56:0x01a6, B:151:0x03a0, B:153:0x03a8, B:160:0x03cb, B:162:0x03d9, B:165:0x03ea, B:166:0x03f9, B:167:0x03fa, B:59:0x01b9, B:141:0x036e, B:148:0x0390, B:62:0x01d0, B:125:0x0320, B:130:0x0334, B:132:0x033a, B:134:0x033f, B:136:0x0345, B:138:0x0353, B:128:0x0329, B:129:0x0333, B:65:0x01e4, B:122:0x030d, B:68:0x01f7, B:119:0x02f4, B:69:0x0204, B:85:0x025d, B:90:0x0271, B:92:0x027f, B:94:0x0287, B:96:0x028d, B:98:0x02a0, B:103:0x02af, B:105:0x02bc, B:107:0x02c2, B:116:0x02e6, B:110:0x02c9, B:111:0x02cd, B:113:0x02d3, B:70:0x0212, B:82:0x023c, B:88:0x026d, B:74:0x021b, B:78:0x0230), top: B:395:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:132:0x033a A[Catch: all -> 0x0065, Exception -> 0x006a, TRY_ENTER, TryCatch #3 {all -> 0x0065, blocks: (B:9:0x0055, B:18:0x0080, B:21:0x009f, B:24:0x00bf, B:27:0x00db, B:30:0x00f9, B:33:0x010e, B:42:0x014e, B:192:0x04ab, B:45:0x0163, B:48:0x0176, B:52:0x018b, B:56:0x01a6, B:151:0x03a0, B:153:0x03a8, B:160:0x03cb, B:162:0x03d9, B:165:0x03ea, B:166:0x03f9, B:167:0x03fa, B:59:0x01b9, B:141:0x036e, B:148:0x0390, B:62:0x01d0, B:125:0x0320, B:130:0x0334, B:132:0x033a, B:134:0x033f, B:136:0x0345, B:138:0x0353, B:128:0x0329, B:129:0x0333, B:65:0x01e4, B:122:0x030d, B:68:0x01f7, B:119:0x02f4, B:69:0x0204, B:85:0x025d, B:90:0x0271, B:92:0x027f, B:94:0x0287, B:96:0x028d, B:98:0x02a0, B:103:0x02af, B:105:0x02bc, B:107:0x02c2, B:116:0x02e6, B:110:0x02c9, B:111:0x02cd, B:113:0x02d3, B:70:0x0212, B:82:0x023c, B:88:0x026d, B:74:0x021b, B:78:0x0230), top: B:395:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x0372  */
    /* JADX WARN: Code duplicated, block: B:147:0x038f  */
    /* JADX WARN: Code duplicated, block: B:150:0x039e  */
    /* JADX WARN: Code duplicated, block: B:151:0x03a0 A[Catch: all -> 0x0065, Exception -> 0x006a, PHI: r0 r9 r18 r27 r28 r29
      0x03a0: PHI (r0v91 java.io.File) = (r0v55 java.io.File), (r0v97 java.io.File) binds: [B:149:0x039c, B:57:0x01a9] A[DONT_GENERATE, DONT_INLINE]
      0x03a0: PHI (r9v45 java.lang.Object) = (r9v42 java.lang.Object), (r9v49 java.lang.Object) binds: [B:149:0x039c, B:57:0x01a9] A[DONT_GENERATE, DONT_INLINE]
      0x03a0: PHI (r18v17 java.lang.String) = (r18v13 java.lang.String), (r18v18 java.lang.String) binds: [B:149:0x039c, B:57:0x01a9] A[DONT_GENERATE, DONT_INLINE]
      0x03a0: PHI (r27v16 java.lang.String) = (r27v13 java.lang.String), (r27v17 java.lang.String) binds: [B:149:0x039c, B:57:0x01a9] A[DONT_GENERATE, DONT_INLINE]
      0x03a0: PHI (r28v15 java.lang.String) = (r28v12 java.lang.String), (r28v16 java.lang.String) binds: [B:149:0x039c, B:57:0x01a9] A[DONT_GENERATE, DONT_INLINE]
      0x03a0: PHI (r29v15 java.lang.String) = (r29v12 java.lang.String), (r29v16 java.lang.String) binds: [B:149:0x039c, B:57:0x01a9] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {all -> 0x0065, blocks: (B:9:0x0055, B:18:0x0080, B:21:0x009f, B:24:0x00bf, B:27:0x00db, B:30:0x00f9, B:33:0x010e, B:42:0x014e, B:192:0x04ab, B:45:0x0163, B:48:0x0176, B:52:0x018b, B:56:0x01a6, B:151:0x03a0, B:153:0x03a8, B:160:0x03cb, B:162:0x03d9, B:165:0x03ea, B:166:0x03f9, B:167:0x03fa, B:59:0x01b9, B:141:0x036e, B:148:0x0390, B:62:0x01d0, B:125:0x0320, B:130:0x0334, B:132:0x033a, B:134:0x033f, B:136:0x0345, B:138:0x0353, B:128:0x0329, B:129:0x0333, B:65:0x01e4, B:122:0x030d, B:68:0x01f7, B:119:0x02f4, B:69:0x0204, B:85:0x025d, B:90:0x0271, B:92:0x027f, B:94:0x0287, B:96:0x028d, B:98:0x02a0, B:103:0x02af, B:105:0x02bc, B:107:0x02c2, B:116:0x02e6, B:110:0x02c9, B:111:0x02cd, B:113:0x02d3, B:70:0x0212, B:82:0x023c, B:88:0x026d, B:74:0x021b, B:78:0x0230), top: B:395:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:153:0x03a8 A[Catch: all -> 0x0065, Exception -> 0x006a, TRY_LEAVE, TryCatch #3 {all -> 0x0065, blocks: (B:9:0x0055, B:18:0x0080, B:21:0x009f, B:24:0x00bf, B:27:0x00db, B:30:0x00f9, B:33:0x010e, B:42:0x014e, B:192:0x04ab, B:45:0x0163, B:48:0x0176, B:52:0x018b, B:56:0x01a6, B:151:0x03a0, B:153:0x03a8, B:160:0x03cb, B:162:0x03d9, B:165:0x03ea, B:166:0x03f9, B:167:0x03fa, B:59:0x01b9, B:141:0x036e, B:148:0x0390, B:62:0x01d0, B:125:0x0320, B:130:0x0334, B:132:0x033a, B:134:0x033f, B:136:0x0345, B:138:0x0353, B:128:0x0329, B:129:0x0333, B:65:0x01e4, B:122:0x030d, B:68:0x01f7, B:119:0x02f4, B:69:0x0204, B:85:0x025d, B:90:0x0271, B:92:0x027f, B:94:0x0287, B:96:0x028d, B:98:0x02a0, B:103:0x02af, B:105:0x02bc, B:107:0x02c2, B:116:0x02e6, B:110:0x02c9, B:111:0x02cd, B:113:0x02d3, B:70:0x0212, B:82:0x023c, B:88:0x026d, B:74:0x021b, B:78:0x0230), top: B:395:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:156:0x03b0 A[PHI: r0 r18 r27 r28 r29
      0x03b0: PHI (r0v61 java.io.File) = (r0v48 java.io.File), (r0v48 java.io.File), (r0v48 java.io.File), (r0v48 java.io.File), (r0v91 java.io.File) binds: [B:131:0x0338, B:133:0x033d, B:135:0x0343, B:137:0x0351, B:154:0x03ac] A[DONT_GENERATE, DONT_INLINE]
      0x03b0: PHI (r18v15 java.lang.String) = 
      (r18v10 java.lang.String)
      (r18v10 java.lang.String)
      (r18v10 java.lang.String)
      (r18v10 java.lang.String)
      (r18v17 java.lang.String)
     binds: [B:131:0x0338, B:133:0x033d, B:135:0x0343, B:137:0x0351, B:154:0x03ac] A[DONT_GENERATE, DONT_INLINE]
      0x03b0: PHI (r27v15 java.lang.String) = 
      (r27v10 java.lang.String)
      (r27v10 java.lang.String)
      (r27v10 java.lang.String)
      (r27v10 java.lang.String)
      (r27v16 java.lang.String)
     binds: [B:131:0x0338, B:133:0x033d, B:135:0x0343, B:137:0x0351, B:154:0x03ac] A[DONT_GENERATE, DONT_INLINE]
      0x03b0: PHI (r28v14 java.lang.String) = 
      (r28v9 java.lang.String)
      (r28v9 java.lang.String)
      (r28v9 java.lang.String)
      (r28v9 java.lang.String)
      (r28v15 java.lang.String)
     binds: [B:131:0x0338, B:133:0x033d, B:135:0x0343, B:137:0x0351, B:154:0x03ac] A[DONT_GENERATE, DONT_INLINE]
      0x03b0: PHI (r29v14 java.lang.String) = 
      (r29v9 java.lang.String)
      (r29v9 java.lang.String)
      (r29v9 java.lang.String)
      (r29v9 java.lang.String)
      (r29v15 java.lang.String)
     binds: [B:131:0x0338, B:133:0x033d, B:135:0x0343, B:137:0x0351, B:154:0x03ac] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:162:0x03d9 A[Catch: all -> 0x0065, Exception -> 0x006a, TRY_ENTER, TryCatch #3 {all -> 0x0065, blocks: (B:9:0x0055, B:18:0x0080, B:21:0x009f, B:24:0x00bf, B:27:0x00db, B:30:0x00f9, B:33:0x010e, B:42:0x014e, B:192:0x04ab, B:45:0x0163, B:48:0x0176, B:52:0x018b, B:56:0x01a6, B:151:0x03a0, B:153:0x03a8, B:160:0x03cb, B:162:0x03d9, B:165:0x03ea, B:166:0x03f9, B:167:0x03fa, B:59:0x01b9, B:141:0x036e, B:148:0x0390, B:62:0x01d0, B:125:0x0320, B:130:0x0334, B:132:0x033a, B:134:0x033f, B:136:0x0345, B:138:0x0353, B:128:0x0329, B:129:0x0333, B:65:0x01e4, B:122:0x030d, B:68:0x01f7, B:119:0x02f4, B:69:0x0204, B:85:0x025d, B:90:0x0271, B:92:0x027f, B:94:0x0287, B:96:0x028d, B:98:0x02a0, B:103:0x02af, B:105:0x02bc, B:107:0x02c2, B:116:0x02e6, B:110:0x02c9, B:111:0x02cd, B:113:0x02d3, B:70:0x0212, B:82:0x023c, B:88:0x026d, B:74:0x021b, B:78:0x0230), top: B:395:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x0406 A[Catch: all -> 0x04e4, Exception -> 0x04e7, TryCatch #28 {Exception -> 0x04e7, all -> 0x04e4, blocks: (B:188:0x0495, B:190:0x049d, B:183:0x0472, B:185:0x0482, B:180:0x0445, B:177:0x0428, B:169:0x0400, B:171:0x0406, B:173:0x040b), top: B:424:0x0400 }] */
    /* JADX WARN: Code duplicated, block: B:173:0x040b A[Catch: all -> 0x04e4, Exception -> 0x04e7, TryCatch #28 {Exception -> 0x04e7, all -> 0x04e4, blocks: (B:188:0x0495, B:190:0x049d, B:183:0x0472, B:185:0x0482, B:180:0x0445, B:177:0x0428, B:169:0x0400, B:171:0x0406, B:173:0x040b), top: B:424:0x0400 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x0425  */
    /* JADX WARN: Code duplicated, block: B:176:0x0427  */
    /* JADX WARN: Code duplicated, block: B:179:0x0443  */
    /* JADX WARN: Code duplicated, block: B:182:0x0470  */
    /* JADX WARN: Code duplicated, block: B:183:0x0472 A[Catch: all -> 0x04e4, Exception -> 0x04e7, PHI: r0 r4 r5 r29
      0x0472: PHI (r0v110 java.lang.Object) = (r0v107 java.lang.Object), (r0v121 java.lang.Object) binds: [B:181:0x046e, B:46:0x0166] A[DONT_GENERATE, DONT_INLINE]
      0x0472: PHI (r4v26 com.xuannguyen.cmtoppo.core.IShellBridge) = (r4v23 com.xuannguyen.cmtoppo.core.IShellBridge), (r4v30 com.xuannguyen.cmtoppo.core.IShellBridge) binds: [B:181:0x046e, B:46:0x0166] A[DONT_GENERATE, DONT_INLINE]
      0x0472: PHI (r5v18 java.io.File) = (r5v16 java.io.File), (r5v19 java.io.File) binds: [B:181:0x046e, B:46:0x0166] A[DONT_GENERATE, DONT_INLINE]
      0x0472: PHI (r29v21 java.lang.String) = (r29v19 java.lang.String), (r29v22 java.lang.String) binds: [B:181:0x046e, B:46:0x0166] A[DONT_GENERATE, DONT_INLINE], TryCatch #28 {Exception -> 0x04e7, all -> 0x04e4, blocks: (B:188:0x0495, B:190:0x049d, B:183:0x0472, B:185:0x0482, B:180:0x0445, B:177:0x0428, B:169:0x0400, B:171:0x0406, B:173:0x040b), top: B:424:0x0400 }] */
    /* JADX WARN: Code duplicated, block: B:185:0x0482 A[Catch: all -> 0x04e4, Exception -> 0x04e7, TryCatch #28 {Exception -> 0x04e7, all -> 0x04e4, blocks: (B:188:0x0495, B:190:0x049d, B:183:0x0472, B:185:0x0482, B:180:0x0445, B:177:0x0428, B:169:0x0400, B:171:0x0406, B:173:0x040b), top: B:424:0x0400 }] */
    /* JADX WARN: Code duplicated, block: B:187:0x0493  */
    /* JADX WARN: Code duplicated, block: B:188:0x0495 A[Catch: all -> 0x04e4, Exception -> 0x04e7, PHI: r0 r29
      0x0495: PHI (r0v124 java.lang.Object) = (r0v116 java.lang.Object), (r0v140 java.lang.Object) binds: [B:186:0x0491, B:43:0x0151] A[DONT_GENERATE, DONT_INLINE]
      0x0495: PHI (r29v23 java.lang.String) = (r29v21 java.lang.String), (r29v24 java.lang.String) binds: [B:186:0x0491, B:43:0x0151] A[DONT_GENERATE, DONT_INLINE], TryCatch #28 {Exception -> 0x04e7, all -> 0x04e4, blocks: (B:188:0x0495, B:190:0x049d, B:183:0x0472, B:185:0x0482, B:180:0x0445, B:177:0x0428, B:169:0x0400, B:171:0x0406, B:173:0x040b), top: B:424:0x0400 }] */
    /* JADX WARN: Code duplicated, block: B:190:0x049d A[Catch: all -> 0x04e4, Exception -> 0x04e7, TRY_LEAVE, TryCatch #28 {Exception -> 0x04e7, all -> 0x04e4, blocks: (B:188:0x0495, B:190:0x049d, B:183:0x0472, B:185:0x0482, B:180:0x0445, B:177:0x0428, B:169:0x0400, B:171:0x0406, B:173:0x040b), top: B:424:0x0400 }] */
    /* JADX WARN: Code duplicated, block: B:192:0x04ab A[Catch: all -> 0x0065, Exception -> 0x006a, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x0065, blocks: (B:9:0x0055, B:18:0x0080, B:21:0x009f, B:24:0x00bf, B:27:0x00db, B:30:0x00f9, B:33:0x010e, B:42:0x014e, B:192:0x04ab, B:45:0x0163, B:48:0x0176, B:52:0x018b, B:56:0x01a6, B:151:0x03a0, B:153:0x03a8, B:160:0x03cb, B:162:0x03d9, B:165:0x03ea, B:166:0x03f9, B:167:0x03fa, B:59:0x01b9, B:141:0x036e, B:148:0x0390, B:62:0x01d0, B:125:0x0320, B:130:0x0334, B:132:0x033a, B:134:0x033f, B:136:0x0345, B:138:0x0353, B:128:0x0329, B:129:0x0333, B:65:0x01e4, B:122:0x030d, B:68:0x01f7, B:119:0x02f4, B:69:0x0204, B:85:0x025d, B:90:0x0271, B:92:0x027f, B:94:0x0287, B:96:0x028d, B:98:0x02a0, B:103:0x02af, B:105:0x02bc, B:107:0x02c2, B:116:0x02e6, B:110:0x02c9, B:111:0x02cd, B:113:0x02d3, B:70:0x0212, B:82:0x023c, B:88:0x026d, B:74:0x021b, B:78:0x0230), top: B:395:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:199:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:210:0x04ea A[Catch: all -> 0x04e0, Exception -> 0x04e2, TryCatch #29 {Exception -> 0x04e2, all -> 0x04e0, blocks: (B:200:0x04d8, B:201:0x04df, B:210:0x04ea, B:211:0x04f2), top: B:395:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:213:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:215:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:227:0x0534  */
    /* JADX WARN: Code duplicated, block: B:228:0x0536 A[Catch: all -> 0x053d, Exception -> 0x0542, ServiceFailure -> 0x0549, PHI: r0 r3 r7 r9 r12 r13 r14 r15 r22 r31 r32 r36
      0x0536: PHI (r0v155 java.lang.Object) = (r0v85 java.lang.Object), (r0v159 java.lang.Object) binds: [B:226:0x0532, B:34:0x0111] A[DONT_GENERATE, DONT_INLINE]
      0x0536: PHI (r3v42 java.lang.String) = (r3v27 java.lang.String), (r3v44 java.lang.String) binds: [B:226:0x0532, B:34:0x0111] A[DONT_GENERATE, DONT_INLINE]
      0x0536: PHI (r7v7 boolean) = (r7v3 boolean), (r7v8 boolean) binds: [B:226:0x0532, B:34:0x0111] A[DONT_GENERATE, DONT_INLINE]
      0x0536: PHI (r9v53 java.io.File) = (r9v44 java.io.File), (r9v55 java.io.File) binds: [B:226:0x0532, B:34:0x0111] A[DONT_GENERATE, DONT_INLINE]
      0x0536: PHI (r12v9 java.lang.String) = (r12v5 java.lang.String), (r12v11 java.lang.String) binds: [B:226:0x0532, B:34:0x0111] A[DONT_GENERATE, DONT_INLINE]
      0x0536: PHI (r13v36 java.lang.String) = (r13v31 java.lang.String), (r13v0 java.lang.String) binds: [B:226:0x0532, B:34:0x0111] A[DONT_GENERATE, DONT_INLINE]
      0x0536: PHI (r14v29 java.lang.String) = (r14v17 java.lang.String), (r14v0 java.lang.String) binds: [B:226:0x0532, B:34:0x0111] A[DONT_GENERATE, DONT_INLINE]
      0x0536: PHI (r15v23 java.lang.String) = (r28v14 java.lang.String), (r15v0 java.lang.String) binds: [B:226:0x0532, B:34:0x0111] A[DONT_GENERATE, DONT_INLINE]
      0x0536: PHI (r22v16 java.lang.String) = (r22v7 java.lang.String), (r22v17 java.lang.String) binds: [B:226:0x0532, B:34:0x0111] A[DONT_GENERATE, DONT_INLINE]
      0x0536: PHI (r31v23 kotlin.Unit) = (r31v15 kotlin.Unit), (r31v25 kotlin.Unit) binds: [B:226:0x0532, B:34:0x0111] A[DONT_GENERATE, DONT_INLINE]
      0x0536: PHI (r32v6 java.lang.Object) = (r32v2 java.lang.Object), (r32v8 java.lang.Object) binds: [B:226:0x0532, B:34:0x0111] A[DONT_GENERATE, DONT_INLINE]
      0x0536: PHI (r36v12 com.xuannguyen.cmtoppo.MainViewModel) = (r36v6 com.xuannguyen.cmtoppo.MainViewModel), (r36v14 com.xuannguyen.cmtoppo.MainViewModel) binds: [B:226:0x0532, B:34:0x0111] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #14 {all -> 0x053d, blocks: (B:228:0x0536, B:254:0x0580, B:256:0x058a, B:258:0x0598, B:260:0x059e, B:262:0x05a6, B:264:0x05ac, B:225:0x052b), top: B:395:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:256:0x058a A[Catch: all -> 0x053d, Exception -> 0x0749, TryCatch #14 {all -> 0x053d, blocks: (B:228:0x0536, B:254:0x0580, B:256:0x058a, B:258:0x0598, B:260:0x059e, B:262:0x05a6, B:264:0x05ac, B:225:0x052b), top: B:395:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:279:0x05e1 A[Catch: all -> 0x05db, Exception -> 0x0744, TRY_ENTER, TRY_LEAVE, TryCatch #26 {all -> 0x05db, blocks: (B:266:0x05b4, B:268:0x05b8, B:270:0x05bc, B:279:0x05e1), top: B:421:0x05b4 }] */
    /* JADX WARN: Code duplicated, block: B:283:0x05f2  */
    /* JADX WARN: Code duplicated, block: B:284:0x05f4  */
    /* JADX WARN: Code duplicated, block: B:289:0x0609 A[Catch: all -> 0x0630, Exception -> 0x0633, TryCatch #7 {Exception -> 0x0633, blocks: (B:312:0x06a5, B:320:0x06b3, B:292:0x062d, B:287:0x05fd, B:289:0x0609), top: B:400:0x05fd }] */
    /* JADX WARN: Code duplicated, block: B:291:0x062b  */
    /* JADX WARN: Code duplicated, block: B:292:0x062d A[Catch: all -> 0x0630, Exception -> 0x0633, PHI: r0 r4 r5 r9 r15 r22 r31 r32
      0x062d: PHI (r0v173 java.lang.Object) = (r0v168 java.lang.Object), (r0v181 java.lang.Object) binds: [B:290:0x0629, B:25:0x00c2] A[DONT_GENERATE, DONT_INLINE]
      0x062d: PHI (r4v48 ??) = (r4v81 ??), (r4v49 ??) binds: [B:290:0x0629, B:25:0x00c2] A[DONT_GENERATE, DONT_INLINE]
      0x062d: PHI (r5v40 ??) = (r5v60 ??), (r5v41 ??) binds: [B:290:0x0629, B:25:0x00c2] A[DONT_GENERATE, DONT_INLINE]
      0x062d: PHI (r9v59 java.io.File) = (r9v57 java.io.File), (r9v60 java.io.File) binds: [B:290:0x0629, B:25:0x00c2] A[DONT_GENERATE, DONT_INLINE]
      0x062d: PHI (r15v26 java.lang.String) = (r15v25 java.lang.String), (r15v0 java.lang.String) binds: [B:290:0x0629, B:25:0x00c2] A[DONT_GENERATE, DONT_INLINE]
      0x062d: PHI (r22v22 java.lang.String) = (r22v20 java.lang.String), (r22v23 java.lang.String) binds: [B:290:0x0629, B:25:0x00c2] A[DONT_GENERATE, DONT_INLINE]
      0x062d: PHI (r31v30 kotlin.Unit) = (r31v28 kotlin.Unit), (r31v31 kotlin.Unit) binds: [B:290:0x0629, B:25:0x00c2] A[DONT_GENERATE, DONT_INLINE]
      0x062d: PHI (r32v13 java.lang.Object) = (r32v11 java.lang.Object), (r32v14 java.lang.Object) binds: [B:290:0x0629, B:25:0x00c2] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #7 {Exception -> 0x0633, blocks: (B:312:0x06a5, B:320:0x06b3, B:292:0x062d, B:287:0x05fd, B:289:0x0609), top: B:400:0x05fd }] */
    /* JADX WARN: Code duplicated, block: B:298:0x0638 A[Catch: all -> 0x0630, Exception -> 0x073d, TRY_ENTER, TryCatch #8 {all -> 0x0630, blocks: (B:309:0x0697, B:310:0x0699, B:312:0x06a5, B:315:0x06a9, B:320:0x06b3, B:323:0x06b9, B:330:0x06d0, B:332:0x06fc, B:334:0x070d, B:336:0x0712, B:338:0x0718, B:363:0x0771, B:366:0x0779, B:368:0x077d, B:370:0x078a, B:372:0x07a5, B:382:0x07f8, B:384:0x07fe, B:371:0x078f, B:373:0x07ae, B:375:0x07b4, B:377:0x07b8, B:380:0x07ca, B:381:0x07f1, B:304:0x066b, B:306:0x0673, B:350:0x0743, B:301:0x0656, B:292:0x062d, B:285:0x05f9, B:287:0x05fd, B:289:0x0609, B:298:0x0638, B:281:0x05ec, B:356:0x0752, B:361:0x0761, B:362:0x0770), top: B:395:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:300:0x0654  */
    /* JADX WARN: Code duplicated, block: B:301:0x0656 A[Catch: all -> 0x0630, Exception -> 0x073d, PHI: r0 r3 r4 r5 r7 r9 r12 r13 r14 r15 r22 r31 r32
      0x0656: PHI (r0v182 java.lang.Object) = (r0v170 java.lang.Object), (r0v189 java.lang.Object) binds: [B:299:0x0652, B:22:0x00a2] A[DONT_GENERATE, DONT_INLINE]
      0x0656: PHI (r3v50 com.xuannguyen.cmtoppo.service.ServiceFailure) = (r3v47 com.xuannguyen.cmtoppo.service.ServiceFailure), (r3v51 com.xuannguyen.cmtoppo.service.ServiceFailure) binds: [B:299:0x0652, B:22:0x00a2] A[DONT_GENERATE, DONT_INLINE]
      0x0656: PHI (r4v50 ??) = (r4v80 ??), (r4v53 ??) binds: [B:299:0x0652, B:22:0x00a2] A[DONT_GENERATE, DONT_INLINE]
      0x0656: PHI (r5v42 ??) = (r5v59 ??), (r5v43 ??) binds: [B:299:0x0652, B:22:0x00a2] A[DONT_GENERATE, DONT_INLINE]
      0x0656: PHI (r7v13 boolean) = (r7v11 boolean), (r7v14 boolean) binds: [B:299:0x0652, B:22:0x00a2] A[DONT_GENERATE, DONT_INLINE]
      0x0656: PHI (r9v61 java.io.File) = (r9v57 java.io.File), (r9v62 java.io.File) binds: [B:299:0x0652, B:22:0x00a2] A[DONT_GENERATE, DONT_INLINE]
      0x0656: PHI (r12v16 java.lang.String) = (r12v14 java.lang.String), (r12v17 java.lang.String) binds: [B:299:0x0652, B:22:0x00a2] A[DONT_GENERATE, DONT_INLINE]
      0x0656: PHI (r13v39 java.lang.String) = (r13v38 java.lang.String), (r13v0 java.lang.String) binds: [B:299:0x0652, B:22:0x00a2] A[DONT_GENERATE, DONT_INLINE]
      0x0656: PHI (r14v32 java.lang.String) = (r14v31 java.lang.String), (r14v0 java.lang.String) binds: [B:299:0x0652, B:22:0x00a2] A[DONT_GENERATE, DONT_INLINE]
      0x0656: PHI (r15v27 java.lang.String) = (r15v25 java.lang.String), (r15v0 java.lang.String) binds: [B:299:0x0652, B:22:0x00a2] A[DONT_GENERATE, DONT_INLINE]
      0x0656: PHI (r22v24 java.lang.String) = (r22v20 java.lang.String), (r22v25 java.lang.String) binds: [B:299:0x0652, B:22:0x00a2] A[DONT_GENERATE, DONT_INLINE]
      0x0656: PHI (r31v32 kotlin.Unit) = (r31v28 kotlin.Unit), (r31v33 kotlin.Unit) binds: [B:299:0x0652, B:22:0x00a2] A[DONT_GENERATE, DONT_INLINE]
      0x0656: PHI (r32v15 java.lang.Object) = (r32v11 java.lang.Object), (r32v16 java.lang.Object) binds: [B:299:0x0652, B:22:0x00a2] A[DONT_GENERATE, DONT_INLINE], TryCatch #8 {all -> 0x0630, blocks: (B:309:0x0697, B:310:0x0699, B:312:0x06a5, B:315:0x06a9, B:320:0x06b3, B:323:0x06b9, B:330:0x06d0, B:332:0x06fc, B:334:0x070d, B:336:0x0712, B:338:0x0718, B:363:0x0771, B:366:0x0779, B:368:0x077d, B:370:0x078a, B:372:0x07a5, B:382:0x07f8, B:384:0x07fe, B:371:0x078f, B:373:0x07ae, B:375:0x07b4, B:377:0x07b8, B:380:0x07ca, B:381:0x07f1, B:304:0x066b, B:306:0x0673, B:350:0x0743, B:301:0x0656, B:292:0x062d, B:285:0x05f9, B:287:0x05fd, B:289:0x0609, B:298:0x0638, B:281:0x05ec, B:356:0x0752, B:361:0x0761, B:362:0x0770), top: B:395:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:303:0x0669  */
    /* JADX WARN: Code duplicated, block: B:304:0x066b A[Catch: all -> 0x0630, Exception -> 0x073d, PHI: r0 r3 r4 r5 r9 r12 r13 r14 r15 r22 r31 r32
      0x066b: PHI (r0v190 java.lang.Object) = (r0v184 java.lang.Object), (r0v201 java.lang.Object) binds: [B:302:0x0667, B:19:0x0083] A[DONT_GENERATE, DONT_INLINE]
      0x066b: PHI (r3v52 com.xuannguyen.cmtoppo.service.ServiceFailure) = (r3v50 com.xuannguyen.cmtoppo.service.ServiceFailure), (r3v54 com.xuannguyen.cmtoppo.service.ServiceFailure) binds: [B:302:0x0667, B:19:0x0083] A[DONT_GENERATE, DONT_INLINE]
      0x066b: PHI (r4v54 ??) = (r4v79 ??), (r4v57 ??) binds: [B:302:0x0667, B:19:0x0083] A[DONT_GENERATE, DONT_INLINE]
      0x066b: PHI (r5v44 ??) = (r5v58 ??), (r5v45 ??) binds: [B:302:0x0667, B:19:0x0083] A[DONT_GENERATE, DONT_INLINE]
      0x066b: PHI (r9v63 java.io.File) = (r9v61 java.io.File), (r9v64 java.io.File) binds: [B:302:0x0667, B:19:0x0083] A[DONT_GENERATE, DONT_INLINE]
      0x066b: PHI (r12v18 java.lang.String) = (r12v16 java.lang.String), (r12v19 java.lang.String) binds: [B:302:0x0667, B:19:0x0083] A[DONT_GENERATE, DONT_INLINE]
      0x066b: PHI (r13v40 java.lang.String) = (r13v39 java.lang.String), (r13v0 java.lang.String) binds: [B:302:0x0667, B:19:0x0083] A[DONT_GENERATE, DONT_INLINE]
      0x066b: PHI (r14v33 java.lang.String) = (r14v32 java.lang.String), (r14v0 java.lang.String) binds: [B:302:0x0667, B:19:0x0083] A[DONT_GENERATE, DONT_INLINE]
      0x066b: PHI (r15v28 java.lang.String) = (r15v27 java.lang.String), (r15v0 java.lang.String) binds: [B:302:0x0667, B:19:0x0083] A[DONT_GENERATE, DONT_INLINE]
      0x066b: PHI (r22v26 java.lang.String) = (r22v24 java.lang.String), (r22v27 java.lang.String) binds: [B:302:0x0667, B:19:0x0083] A[DONT_GENERATE, DONT_INLINE]
      0x066b: PHI (r31v34 kotlin.Unit) = (r31v32 kotlin.Unit), (r31v35 kotlin.Unit) binds: [B:302:0x0667, B:19:0x0083] A[DONT_GENERATE, DONT_INLINE]
      0x066b: PHI (r32v17 java.lang.Object) = (r32v15 java.lang.Object), (r32v18 java.lang.Object) binds: [B:302:0x0667, B:19:0x0083] A[DONT_GENERATE, DONT_INLINE], TryCatch #8 {all -> 0x0630, blocks: (B:309:0x0697, B:310:0x0699, B:312:0x06a5, B:315:0x06a9, B:320:0x06b3, B:323:0x06b9, B:330:0x06d0, B:332:0x06fc, B:334:0x070d, B:336:0x0712, B:338:0x0718, B:363:0x0771, B:366:0x0779, B:368:0x077d, B:370:0x078a, B:372:0x07a5, B:382:0x07f8, B:384:0x07fe, B:371:0x078f, B:373:0x07ae, B:375:0x07b4, B:377:0x07b8, B:380:0x07ca, B:381:0x07f1, B:304:0x066b, B:306:0x0673, B:350:0x0743, B:301:0x0656, B:292:0x062d, B:285:0x05f9, B:287:0x05fd, B:289:0x0609, B:298:0x0638, B:281:0x05ec, B:356:0x0752, B:361:0x0761, B:362:0x0770), top: B:395:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:306:0x0673 A[Catch: all -> 0x0630, Exception -> 0x073d, TryCatch #8 {all -> 0x0630, blocks: (B:309:0x0697, B:310:0x0699, B:312:0x06a5, B:315:0x06a9, B:320:0x06b3, B:323:0x06b9, B:330:0x06d0, B:332:0x06fc, B:334:0x070d, B:336:0x0712, B:338:0x0718, B:363:0x0771, B:366:0x0779, B:368:0x077d, B:370:0x078a, B:372:0x07a5, B:382:0x07f8, B:384:0x07fe, B:371:0x078f, B:373:0x07ae, B:375:0x07b4, B:377:0x07b8, B:380:0x07ca, B:381:0x07f1, B:304:0x066b, B:306:0x0673, B:350:0x0743, B:301:0x0656, B:292:0x062d, B:285:0x05f9, B:287:0x05fd, B:289:0x0609, B:298:0x0638, B:281:0x05ec, B:356:0x0752, B:361:0x0761, B:362:0x0770), top: B:395:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:308:0x0695  */
    /* JADX WARN: Code duplicated, block: B:309:0x0697 A[Catch: all -> 0x0630, Exception -> 0x073d, PHI: r0 r4 r5 r9 r15 r22 r31 r32
      0x0697: PHI (r0v215 java.lang.Object) = (r0v196 java.lang.Object), (r0v223 java.lang.Object) binds: [B:307:0x0693, B:10:0x0058] A[DONT_GENERATE, DONT_INLINE]
      0x0697: PHI (r4v63 ??) = (r4v65 ??), (r4v64 ??) binds: [B:307:0x0693, B:10:0x0058] A[DONT_GENERATE, DONT_INLINE]
      0x0697: PHI (r5v49 ??) = (r5v52 ??), (r5v50 ??) binds: [B:307:0x0693, B:10:0x0058] A[DONT_GENERATE, DONT_INLINE]
      0x0697: PHI (r9v66 java.io.File) = (r9v63 java.io.File), (r9v67 java.io.File) binds: [B:307:0x0693, B:10:0x0058] A[DONT_GENERATE, DONT_INLINE]
      0x0697: PHI (r15v34 java.lang.String) = (r15v28 java.lang.String), (r15v0 java.lang.String) binds: [B:307:0x0693, B:10:0x0058] A[DONT_GENERATE, DONT_INLINE]
      0x0697: PHI (r22v31 java.lang.String) = (r22v26 java.lang.String), (r22v32 java.lang.String) binds: [B:307:0x0693, B:10:0x0058] A[DONT_GENERATE, DONT_INLINE]
      0x0697: PHI (r31v39 kotlin.Unit) = (r31v34 kotlin.Unit), (r31v40 kotlin.Unit) binds: [B:307:0x0693, B:10:0x0058] A[DONT_GENERATE, DONT_INLINE]
      0x0697: PHI (r32v20 java.lang.Object) = (r32v17 java.lang.Object), (r32v21 java.lang.Object) binds: [B:307:0x0693, B:10:0x0058] A[DONT_GENERATE, DONT_INLINE], TryCatch #8 {all -> 0x0630, blocks: (B:309:0x0697, B:310:0x0699, B:312:0x06a5, B:315:0x06a9, B:320:0x06b3, B:323:0x06b9, B:330:0x06d0, B:332:0x06fc, B:334:0x070d, B:336:0x0712, B:338:0x0718, B:363:0x0771, B:366:0x0779, B:368:0x077d, B:370:0x078a, B:372:0x07a5, B:382:0x07f8, B:384:0x07fe, B:371:0x078f, B:373:0x07ae, B:375:0x07b4, B:377:0x07b8, B:380:0x07ca, B:381:0x07f1, B:304:0x066b, B:306:0x0673, B:350:0x0743, B:301:0x0656, B:292:0x062d, B:285:0x05f9, B:287:0x05fd, B:289:0x0609, B:298:0x0638, B:281:0x05ec, B:356:0x0752, B:361:0x0761, B:362:0x0770), top: B:395:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:312:0x06a5 A[Catch: all -> 0x0630, Exception -> 0x0633, TRY_ENTER, TRY_LEAVE, TryCatch #7 {Exception -> 0x0633, blocks: (B:312:0x06a5, B:320:0x06b3, B:292:0x062d, B:287:0x05fd, B:289:0x0609), top: B:400:0x05fd }] */
    /* JADX WARN: Code duplicated, block: B:314:0x06a8  */
    /* JADX WARN: Code duplicated, block: B:318:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:320:0x06b3 A[Catch: all -> 0x0630, Exception -> 0x0633, TRY_ENTER, TRY_LEAVE, TryCatch #7 {Exception -> 0x0633, blocks: (B:312:0x06a5, B:320:0x06b3, B:292:0x062d, B:287:0x05fd, B:289:0x0609), top: B:400:0x05fd }] */
    /* JADX WARN: Code duplicated, block: B:322:0x06b8  */
    /* JADX WARN: Code duplicated, block: B:325:0x06ca  */
    /* JADX WARN: Code duplicated, block: B:326:0x06cb  */
    /* JADX WARN: Code duplicated, block: B:328:0x06ce  */
    /* JADX WARN: Code duplicated, block: B:329:0x06cf  */
    /* JADX WARN: Code duplicated, block: B:338:0x0718 A[Catch: all -> 0x0630, Exception -> 0x071c, TRY_LEAVE, TryCatch #8 {all -> 0x0630, blocks: (B:309:0x0697, B:310:0x0699, B:312:0x06a5, B:315:0x06a9, B:320:0x06b3, B:323:0x06b9, B:330:0x06d0, B:332:0x06fc, B:334:0x070d, B:336:0x0712, B:338:0x0718, B:363:0x0771, B:366:0x0779, B:368:0x077d, B:370:0x078a, B:372:0x07a5, B:382:0x07f8, B:384:0x07fe, B:371:0x078f, B:373:0x07ae, B:375:0x07b4, B:377:0x07b8, B:380:0x07ca, B:381:0x07f1, B:304:0x066b, B:306:0x0673, B:350:0x0743, B:301:0x0656, B:292:0x062d, B:285:0x05f9, B:287:0x05fd, B:289:0x0609, B:298:0x0638, B:281:0x05ec, B:356:0x0752, B:361:0x0761, B:362:0x0770), top: B:395:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:349:0x0741  */
    /* JADX WARN: Code duplicated, block: B:361:0x0761 A[Catch: all -> 0x0630, Exception -> 0x071c, TryCatch #8 {all -> 0x0630, blocks: (B:309:0x0697, B:310:0x0699, B:312:0x06a5, B:315:0x06a9, B:320:0x06b3, B:323:0x06b9, B:330:0x06d0, B:332:0x06fc, B:334:0x070d, B:336:0x0712, B:338:0x0718, B:363:0x0771, B:366:0x0779, B:368:0x077d, B:370:0x078a, B:372:0x07a5, B:382:0x07f8, B:384:0x07fe, B:371:0x078f, B:373:0x07ae, B:375:0x07b4, B:377:0x07b8, B:380:0x07ca, B:381:0x07f1, B:304:0x066b, B:306:0x0673, B:350:0x0743, B:301:0x0656, B:292:0x062d, B:285:0x05f9, B:287:0x05fd, B:289:0x0609, B:298:0x0638, B:281:0x05ec, B:356:0x0752, B:361:0x0761, B:362:0x0770), top: B:395:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:366:0x0779 A[Catch: all -> 0x0630, TRY_ENTER, TryCatch #8 {all -> 0x0630, blocks: (B:309:0x0697, B:310:0x0699, B:312:0x06a5, B:315:0x06a9, B:320:0x06b3, B:323:0x06b9, B:330:0x06d0, B:332:0x06fc, B:334:0x070d, B:336:0x0712, B:338:0x0718, B:363:0x0771, B:366:0x0779, B:368:0x077d, B:370:0x078a, B:372:0x07a5, B:382:0x07f8, B:384:0x07fe, B:371:0x078f, B:373:0x07ae, B:375:0x07b4, B:377:0x07b8, B:380:0x07ca, B:381:0x07f1, B:304:0x066b, B:306:0x0673, B:350:0x0743, B:301:0x0656, B:292:0x062d, B:285:0x05f9, B:287:0x05fd, B:289:0x0609, B:298:0x0638, B:281:0x05ec, B:356:0x0752, B:361:0x0761, B:362:0x0770), top: B:395:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:368:0x077d A[Catch: all -> 0x0630, TryCatch #8 {all -> 0x0630, blocks: (B:309:0x0697, B:310:0x0699, B:312:0x06a5, B:315:0x06a9, B:320:0x06b3, B:323:0x06b9, B:330:0x06d0, B:332:0x06fc, B:334:0x070d, B:336:0x0712, B:338:0x0718, B:363:0x0771, B:366:0x0779, B:368:0x077d, B:370:0x078a, B:372:0x07a5, B:382:0x07f8, B:384:0x07fe, B:371:0x078f, B:373:0x07ae, B:375:0x07b4, B:377:0x07b8, B:380:0x07ca, B:381:0x07f1, B:304:0x066b, B:306:0x0673, B:350:0x0743, B:301:0x0656, B:292:0x062d, B:285:0x05f9, B:287:0x05fd, B:289:0x0609, B:298:0x0638, B:281:0x05ec, B:356:0x0752, B:361:0x0761, B:362:0x0770), top: B:395:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:371:0x078f A[Catch: all -> 0x0630, TryCatch #8 {all -> 0x0630, blocks: (B:309:0x0697, B:310:0x0699, B:312:0x06a5, B:315:0x06a9, B:320:0x06b3, B:323:0x06b9, B:330:0x06d0, B:332:0x06fc, B:334:0x070d, B:336:0x0712, B:338:0x0718, B:363:0x0771, B:366:0x0779, B:368:0x077d, B:370:0x078a, B:372:0x07a5, B:382:0x07f8, B:384:0x07fe, B:371:0x078f, B:373:0x07ae, B:375:0x07b4, B:377:0x07b8, B:380:0x07ca, B:381:0x07f1, B:304:0x066b, B:306:0x0673, B:350:0x0743, B:301:0x0656, B:292:0x062d, B:285:0x05f9, B:287:0x05fd, B:289:0x0609, B:298:0x0638, B:281:0x05ec, B:356:0x0752, B:361:0x0761, B:362:0x0770), top: B:395:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:373:0x07ae A[Catch: all -> 0x0630, TryCatch #8 {all -> 0x0630, blocks: (B:309:0x0697, B:310:0x0699, B:312:0x06a5, B:315:0x06a9, B:320:0x06b3, B:323:0x06b9, B:330:0x06d0, B:332:0x06fc, B:334:0x070d, B:336:0x0712, B:338:0x0718, B:363:0x0771, B:366:0x0779, B:368:0x077d, B:370:0x078a, B:372:0x07a5, B:382:0x07f8, B:384:0x07fe, B:371:0x078f, B:373:0x07ae, B:375:0x07b4, B:377:0x07b8, B:380:0x07ca, B:381:0x07f1, B:304:0x066b, B:306:0x0673, B:350:0x0743, B:301:0x0656, B:292:0x062d, B:285:0x05f9, B:287:0x05fd, B:289:0x0609, B:298:0x0638, B:281:0x05ec, B:356:0x0752, B:361:0x0761, B:362:0x0770), top: B:395:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:375:0x07b4 A[Catch: all -> 0x0630, TryCatch #8 {all -> 0x0630, blocks: (B:309:0x0697, B:310:0x0699, B:312:0x06a5, B:315:0x06a9, B:320:0x06b3, B:323:0x06b9, B:330:0x06d0, B:332:0x06fc, B:334:0x070d, B:336:0x0712, B:338:0x0718, B:363:0x0771, B:366:0x0779, B:368:0x077d, B:370:0x078a, B:372:0x07a5, B:382:0x07f8, B:384:0x07fe, B:371:0x078f, B:373:0x07ae, B:375:0x07b4, B:377:0x07b8, B:380:0x07ca, B:381:0x07f1, B:304:0x066b, B:306:0x0673, B:350:0x0743, B:301:0x0656, B:292:0x062d, B:285:0x05f9, B:287:0x05fd, B:289:0x0609, B:298:0x0638, B:281:0x05ec, B:356:0x0752, B:361:0x0761, B:362:0x0770), top: B:395:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:381:0x07f1 A[Catch: all -> 0x0630, TryCatch #8 {all -> 0x0630, blocks: (B:309:0x0697, B:310:0x0699, B:312:0x06a5, B:315:0x06a9, B:320:0x06b3, B:323:0x06b9, B:330:0x06d0, B:332:0x06fc, B:334:0x070d, B:336:0x0712, B:338:0x0718, B:363:0x0771, B:366:0x0779, B:368:0x077d, B:370:0x078a, B:372:0x07a5, B:382:0x07f8, B:384:0x07fe, B:371:0x078f, B:373:0x07ae, B:375:0x07b4, B:377:0x07b8, B:380:0x07ca, B:381:0x07f1, B:304:0x066b, B:306:0x0673, B:350:0x0743, B:301:0x0656, B:292:0x062d, B:285:0x05f9, B:287:0x05fd, B:289:0x0609, B:298:0x0638, B:281:0x05ec, B:356:0x0752, B:361:0x0761, B:362:0x0770), top: B:395:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:384:0x07fe A[Catch: all -> 0x0630, TRY_LEAVE, TryCatch #8 {all -> 0x0630, blocks: (B:309:0x0697, B:310:0x0699, B:312:0x06a5, B:315:0x06a9, B:320:0x06b3, B:323:0x06b9, B:330:0x06d0, B:332:0x06fc, B:334:0x070d, B:336:0x0712, B:338:0x0718, B:363:0x0771, B:366:0x0779, B:368:0x077d, B:370:0x078a, B:372:0x07a5, B:382:0x07f8, B:384:0x07fe, B:371:0x078f, B:373:0x07ae, B:375:0x07b4, B:377:0x07b8, B:380:0x07ca, B:381:0x07f1, B:304:0x066b, B:306:0x0673, B:350:0x0743, B:301:0x0656, B:292:0x062d, B:285:0x05f9, B:287:0x05fd, B:289:0x0609, B:298:0x0638, B:281:0x05ec, B:356:0x0752, B:361:0x0761, B:362:0x0770), top: B:395:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:391:0x0830 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:400:0x05fd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:424:0x0400 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:431:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:432:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:433:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0181 A[PHI: r0 r4 r5 r18 r28 r29
      0x0181: PHI (r0v105 com.xuannguyen.cmtoppo.core.IShellBridge) = (r0v101 com.xuannguyen.cmtoppo.core.IShellBridge), (r0v109 com.xuannguyen.cmtoppo.core.IShellBridge) binds: [B:178:0x0441, B:49:0x0179] A[DONT_GENERATE, DONT_INLINE]
      0x0181: PHI (r4v22 java.io.File) = (r4v20 java.io.File), (r4v25 java.io.File) binds: [B:178:0x0441, B:49:0x0179] A[DONT_GENERATE, DONT_INLINE]
      0x0181: PHI (r5v15 java.lang.Object) = (r5v14 java.lang.Object), (r5v17 java.lang.Object) binds: [B:178:0x0441, B:49:0x0179] A[DONT_GENERATE, DONT_INLINE]
      0x0181: PHI (r18v21 java.lang.String) = (r18v19 java.lang.String), (r18v22 java.lang.String) binds: [B:178:0x0441, B:49:0x0179] A[DONT_GENERATE, DONT_INLINE]
      0x0181: PHI (r28v19 java.lang.String) = (r28v17 java.lang.String), (r28v20 java.lang.String) binds: [B:178:0x0441, B:49:0x0179] A[DONT_GENERATE, DONT_INLINE]
      0x0181: PHI (r29v19 java.lang.String) = (r29v17 java.lang.String), (r29v20 java.lang.String) binds: [B:178:0x0441, B:49:0x0179] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:82:0x023c A[Catch: all -> 0x0065, Exception -> 0x006a, TRY_ENTER, TryCatch #3 {all -> 0x0065, blocks: (B:9:0x0055, B:18:0x0080, B:21:0x009f, B:24:0x00bf, B:27:0x00db, B:30:0x00f9, B:33:0x010e, B:42:0x014e, B:192:0x04ab, B:45:0x0163, B:48:0x0176, B:52:0x018b, B:56:0x01a6, B:151:0x03a0, B:153:0x03a8, B:160:0x03cb, B:162:0x03d9, B:165:0x03ea, B:166:0x03f9, B:167:0x03fa, B:59:0x01b9, B:141:0x036e, B:148:0x0390, B:62:0x01d0, B:125:0x0320, B:130:0x0334, B:132:0x033a, B:134:0x033f, B:136:0x0345, B:138:0x0353, B:128:0x0329, B:129:0x0333, B:65:0x01e4, B:122:0x030d, B:68:0x01f7, B:119:0x02f4, B:69:0x0204, B:85:0x025d, B:90:0x0271, B:92:0x027f, B:94:0x0287, B:96:0x028d, B:98:0x02a0, B:103:0x02af, B:105:0x02bc, B:107:0x02c2, B:116:0x02e6, B:110:0x02c9, B:111:0x02cd, B:113:0x02d3, B:70:0x0212, B:82:0x023c, B:88:0x026d, B:74:0x021b, B:78:0x0230), top: B:395:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x025b  */
    /* JADX WARN: Code duplicated, block: B:85:0x025d A[Catch: all -> 0x0065, Exception -> 0x006a, PHI: r0 r27
      0x025d: PHI (r0v39 java.lang.Object) = (r0v37 java.lang.Object), (r0v41 java.lang.Object) binds: [B:83:0x0259, B:69:0x0204] A[DONT_GENERATE, DONT_INLINE]
      0x025d: PHI (r27v4 java.lang.String) = (r13v0 java.lang.String), (r27v5 java.lang.String) binds: [B:83:0x0259, B:69:0x0204] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #3 {all -> 0x0065, blocks: (B:9:0x0055, B:18:0x0080, B:21:0x009f, B:24:0x00bf, B:27:0x00db, B:30:0x00f9, B:33:0x010e, B:42:0x014e, B:192:0x04ab, B:45:0x0163, B:48:0x0176, B:52:0x018b, B:56:0x01a6, B:151:0x03a0, B:153:0x03a8, B:160:0x03cb, B:162:0x03d9, B:165:0x03ea, B:166:0x03f9, B:167:0x03fa, B:59:0x01b9, B:141:0x036e, B:148:0x0390, B:62:0x01d0, B:125:0x0320, B:130:0x0334, B:132:0x033a, B:134:0x033f, B:136:0x0345, B:138:0x0353, B:128:0x0329, B:129:0x0333, B:65:0x01e4, B:122:0x030d, B:68:0x01f7, B:119:0x02f4, B:69:0x0204, B:85:0x025d, B:90:0x0271, B:92:0x027f, B:94:0x0287, B:96:0x028d, B:98:0x02a0, B:103:0x02af, B:105:0x02bc, B:107:0x02c2, B:116:0x02e6, B:110:0x02c9, B:111:0x02cd, B:113:0x02d3, B:70:0x0212, B:82:0x023c, B:88:0x026d, B:74:0x021b, B:78:0x0230), top: B:395:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0267  */
    /* JADX WARN: Code duplicated, block: B:92:0x027f A[Catch: all -> 0x0065, Exception -> 0x006a, TRY_ENTER, TryCatch #3 {all -> 0x0065, blocks: (B:9:0x0055, B:18:0x0080, B:21:0x009f, B:24:0x00bf, B:27:0x00db, B:30:0x00f9, B:33:0x010e, B:42:0x014e, B:192:0x04ab, B:45:0x0163, B:48:0x0176, B:52:0x018b, B:56:0x01a6, B:151:0x03a0, B:153:0x03a8, B:160:0x03cb, B:162:0x03d9, B:165:0x03ea, B:166:0x03f9, B:167:0x03fa, B:59:0x01b9, B:141:0x036e, B:148:0x0390, B:62:0x01d0, B:125:0x0320, B:130:0x0334, B:132:0x033a, B:134:0x033f, B:136:0x0345, B:138:0x0353, B:128:0x0329, B:129:0x0333, B:65:0x01e4, B:122:0x030d, B:68:0x01f7, B:119:0x02f4, B:69:0x0204, B:85:0x025d, B:90:0x0271, B:92:0x027f, B:94:0x0287, B:96:0x028d, B:98:0x02a0, B:103:0x02af, B:105:0x02bc, B:107:0x02c2, B:116:0x02e6, B:110:0x02c9, B:111:0x02cd, B:113:0x02d3, B:70:0x0212, B:82:0x023c, B:88:0x026d, B:74:0x021b, B:78:0x0230), top: B:395:0x0032 }] */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0387, code lost:
    
        if (r12.refreshUiDiskSnapshot(r35) == r2) goto L391;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x03c7, code lost:
    
        if (r12.refreshUiDiskSnapshot(r35) == r2) goto L391;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x04c6, code lost:
    
        if (r12.refreshUiDiskSnapshot(r35) == r2) goto L391;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10, types: [com.xuannguyen.cmtoppo.MainViewModel] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v38, types: [com.xuannguyen.cmtoppo.MainViewModel] */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v43 */
    /* JADX WARN: Type inference failed for: r4v44, types: [com.xuannguyen.cmtoppo.MainViewModel] */
    /* JADX WARN: Type inference failed for: r4v47 */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Type inference failed for: r4v49 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v50, types: [com.xuannguyen.cmtoppo.MainViewModel] */
    /* JADX WARN: Type inference failed for: r4v53 */
    /* JADX WARN: Type inference failed for: r4v54 */
    /* JADX WARN: Type inference failed for: r4v57 */
    /* JADX WARN: Type inference failed for: r4v58 */
    /* JADX WARN: Type inference failed for: r4v59 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r4v62, types: [com.xuannguyen.cmtoppo.MainViewModel] */
    /* JADX WARN: Type inference failed for: r4v63 */
    /* JADX WARN: Type inference failed for: r4v64 */
    /* JADX WARN: Type inference failed for: r4v65 */
    /* JADX WARN: Type inference failed for: r4v66 */
    /* JADX WARN: Type inference failed for: r4v67 */
    /* JADX WARN: Type inference failed for: r4v68 */
    /* JADX WARN: Type inference failed for: r4v69 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v70 */
    /* JADX WARN: Type inference failed for: r4v71 */
    /* JADX WARN: Type inference failed for: r4v72 */
    /* JADX WARN: Type inference failed for: r4v73 */
    /* JADX WARN: Type inference failed for: r4v74 */
    /* JADX WARN: Type inference failed for: r4v75 */
    /* JADX WARN: Type inference failed for: r4v76 */
    /* JADX WARN: Type inference failed for: r4v77 */
    /* JADX WARN: Type inference failed for: r4v78 */
    /* JADX WARN: Type inference failed for: r4v79 */
    /* JADX WARN: Type inference failed for: r4v8, types: [com.xuannguyen.cmtoppo.MainViewModel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v80 */
    /* JADX WARN: Type inference failed for: r4v81 */
    /* JADX WARN: Type inference failed for: r4v82 */
    /* JADX WARN: Type inference failed for: r4v83 */
    /* JADX WARN: Type inference failed for: r4v84 */
    /* JADX WARN: Type inference failed for: r4v85 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r5v44 */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v48, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v49 */
    /* JADX WARN: Type inference failed for: r5v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v50 */
    /* JADX WARN: Type inference failed for: r5v51 */
    /* JADX WARN: Type inference failed for: r5v52 */
    /* JADX WARN: Type inference failed for: r5v53 */
    /* JADX WARN: Type inference failed for: r5v54 */
    /* JADX WARN: Type inference failed for: r5v55 */
    /* JADX WARN: Type inference failed for: r5v56 */
    /* JADX WARN: Type inference failed for: r5v57 */
    /* JADX WARN: Type inference failed for: r5v58 */
    /* JADX WARN: Type inference failed for: r5v59 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v60 */
    /* JADX WARN: Type inference failed for: r5v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r36) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2152
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.MainViewModel$activate$4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
