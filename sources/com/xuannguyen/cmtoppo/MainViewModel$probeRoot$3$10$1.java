package com.xuannguyen.cmtoppo;

import android.app.Application;
import android.os.UserManager;
import androidx.core.os.BundleKt;
import com.xuannguyen.cmtoppo.core.ErrorReport;
import com.xuannguyen.cmtoppo.core.JobStore;
import com.xuannguyen.cmtoppo.core.JobStore$$ExternalSyntheticLambda7;
import com.xuannguyen.cmtoppo.core.KeepLabAcceptance;
import com.xuannguyen.cmtoppo.core.KeepUserAcceptance;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.RuntimeStore;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.SimUpgrade;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainViewModel$probeRoot$3$10$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ File $j;
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object L$0;
    public final /* synthetic */ MainViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$probeRoot$3$10$1(MainViewModel mainViewModel, File file, Object obj, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 1;
        this.this$0 = mainViewModel;
        this.$j = file;
        this.L$0 = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        File file = this.$j;
        MainViewModel mainViewModel = this.this$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                MainViewModel$probeRoot$3$10$1 mainViewModel$probeRoot$3$10$1 = new MainViewModel$probeRoot$3$10$1(mainViewModel, file, continuation, (byte) 0);
                mainViewModel$probeRoot$3$10$1.L$0 = obj;
                return mainViewModel$probeRoot$3$10$1;
            case 1:
                return new MainViewModel$probeRoot$3$10$1(mainViewModel, file, this.L$0, continuation);
            default:
                MainViewModel$probeRoot$3$10$1 mainViewModel$probeRoot$3$10$2 = new MainViewModel$probeRoot$3$10$1(mainViewModel, file, continuation, (byte) 2);
                mainViewModel$probeRoot$3$10$2.L$0 = obj;
                return mainViewModel$probeRoot$3$10$2;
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
                return ((MainViewModel$probeRoot$3$10$1) create(coroutineScope, continuation)).invokeSuspend(unit);
            case 1:
                ((MainViewModel$probeRoot$3$10$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                return unit;
            default:
                return ((MainViewModel$probeRoot$3$10$1) create(coroutineScope, continuation)).invokeSuspend(unit);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:102:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:105:0x0222  */
    /* JADX WARN: Code duplicated, block: B:107:0x0226  */
    /* JADX WARN: Code duplicated, block: B:108:0x022b  */
    /* JADX WARN: Code duplicated, block: B:110:0x022e  */
    /* JADX WARN: Code duplicated, block: B:111:0x0233  */
    /* JADX WARN: Code duplicated, block: B:119:0x0250  */
    /* JADX WARN: Code duplicated, block: B:121:0x0253 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x0255  */
    /* JADX WARN: Code duplicated, block: B:123:0x025a  */
    /* JADX WARN: Code duplicated, block: B:126:0x0263  */
    /* JADX WARN: Code duplicated, block: B:127:0x026a  */
    /* JADX WARN: Code duplicated, block: B:129:0x0272  */
    /* JADX WARN: Code duplicated, block: B:131:0x027a  */
    /* JADX WARN: Code duplicated, block: B:134:0x0284  */
    /* JADX WARN: Code duplicated, block: B:135:0x0299  */
    /* JADX WARN: Code duplicated, block: B:138:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:142:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:150:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:152:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:153:0x0302  */
    /* JADX WARN: Code duplicated, block: B:155:0x0305  */
    /* JADX WARN: Code duplicated, block: B:170:0x032e  */
    /* JADX WARN: Code duplicated, block: B:171:0x0330  */
    /* JADX WARN: Code duplicated, block: B:174:0x0335  */
    /* JADX WARN: Code duplicated, block: B:176:0x0339  */
    /* JADX WARN: Code duplicated, block: B:177:0x033e  */
    /* JADX WARN: Code duplicated, block: B:179:0x0344  */
    /* JADX WARN: Code duplicated, block: B:183:0x0368 A[LOOP:6: B:181:0x035f->B:183:0x0368, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:186:0x0379  */
    /* JADX WARN: Code duplicated, block: B:190:0x0393  */
    /* JADX WARN: Code duplicated, block: B:196:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:197:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:201:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:206:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:211:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:214:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:216:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:217:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:219:0x0407  */
    /* JADX WARN: Code duplicated, block: B:221:0x040b  */
    /* JADX WARN: Code duplicated, block: B:223:0x0412  */
    /* JADX WARN: Code duplicated, block: B:227:0x0422  */
    /* JADX WARN: Code duplicated, block: B:229:0x0429  */
    /* JADX WARN: Code duplicated, block: B:232:0x043f  */
    /* JADX WARN: Code duplicated, block: B:234:0x0445 A[PHI: r21
      0x0445: PHI (r21v4 java.lang.String) = (r6v1 java.lang.String), (r21v2 java.lang.String) binds: [B:233:0x0443, B:309:0x0445] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:235:0x0448  */
    /* JADX WARN: Code duplicated, block: B:237:0x044f  */
    /* JADX WARN: Code duplicated, block: B:240:0x0466 A[LOOP:5: B:236:0x044d->B:240:0x0466, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:250:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:252:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:253:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:256:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:258:0x04be  */
    /* JADX WARN: Code duplicated, block: B:260:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:280:0x0317 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:296:0x01bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:306:0x043f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:307:0x043b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:308:? A[LOOP:4: B:228:0x0427->B:308:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:309:0x0445 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:310:0x0463 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:311:0x036e A[EDGE_INSN: B:311:0x036e->B:184:0x036e BREAK  A[LOOP:6: B:181:0x035f->B:183:0x0368], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:312:0x03a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:313:0x039b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:314:0x0391 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:315:0x038f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x018c  */
    /* JADX WARN: Code duplicated, block: B:91:0x019d  */
    /* JADX WARN: Code duplicated, block: B:93:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:97:0x01cf A[LOOP:2: B:96:0x01cd->B:97:0x01cf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:98:0x01db  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objCreateFailure;
        String str;
        String str2;
        Object objCreateFailure2;
        Object obj2;
        Unit unit;
        File file;
        boolean z;
        Object obj3;
        String str3;
        String str4;
        int i;
        JSONObject jSONObjectPut;
        String str5;
        String str6;
        Object obj4;
        File file2;
        Object objCreateFailure3;
        Object obj5;
        JSONObject jSONObject;
        JSONArray jSONArray;
        ArrayList arrayList;
        Iterator it;
        IntProgressionIterator intProgressionIterator;
        Object obj6;
        int size;
        int i2;
        boolean z2;
        Object obj7;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        String strOptString;
        String strOptString2;
        String strOptString3;
        Throwable thM691exceptionOrNullimpl;
        String message;
        String str7;
        Object obj8;
        JSONObject jSONObjectOptJSONObject;
        Iterable iterableListOf;
        ArrayList arrayListPlus;
        String str8;
        int size2;
        int i3;
        Object obj9;
        String str9;
        String str10;
        JSONObject jSONObjectOptJSONObject2;
        String strOptString4;
        int size3;
        int i4;
        Object obj10;
        Throwable thM691exceptionOrNullimpl2;
        String message2;
        JSONObject jSONObjectOptJSONObject3;
        String strOptString5;
        boolean z3;
        String str11;
        String strOptString6;
        ArrayList arrayList2;
        int size4;
        int i5;
        JSONObject jSONObjectOptJSONObject4;
        String strOptString7;
        Object objCreateFailure4;
        byte b = this.$r8$classId;
        File file3 = this.$j;
        Unit unit2 = Unit.INSTANCE;
        MainViewModel mainViewModel = this.this$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                try {
                    JobStore store = mainViewModel.getStore();
                    int i6 = mainViewModel.bootCount;
                    JobStore$$ExternalSyntheticLambda7 jobStore$$ExternalSyntheticLambda7 = new JobStore$$ExternalSyntheticLambda7((byte) 2);
                    jobStore$$ExternalSyntheticLambda7.f$2 = i6;
                    jobStore$$ExternalSyntheticLambda7.f$1 = file3;
                    jobStore$$ExternalSyntheticLambda7.f$0 = store;
                    VarHandle.storeStoreFence();
                    JobStore.withLock(file3, jobStore$$ExternalSyntheticLambda7);
                    objCreateFailure = unit2;
                } catch (Throwable th) {
                    objCreateFailure = ResultKt.createFailure(th);
                }
                Throwable thM691exceptionOrNullimpl3 = Result.m691exceptionOrNullimpl(objCreateFailure);
                if (thM691exceptionOrNullimpl3 != null) {
                    try {
                        JobStore.log$default(mainViewModel.getStore(), file3, "ART_RESTART_MARKER_SAVE_FAILED ".concat(thM691exceptionOrNullimpl3.getClass().getSimpleName()), null, 8);
                    } catch (Throwable th2) {
                        ResultKt.createFailure(th2);
                    }
                    break;
                }
                return Result.m690boximpl(objCreateFailure);
            case 1:
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                List list = KeepLabAcceptance.required;
                Application application = mainViewModel.app;
                RomProfile profile = mainViewModel.getProfile();
                Object obj11 = this.L$0;
                JSONObject jSONObject4 = (JSONObject) (obj11 instanceof Result.Failure ? null : obj11);
                Throwable thM691exceptionOrNullimpl4 = Result.m691exceptionOrNullimpl(obj11);
                String message3 = thM691exceptionOrNullimpl4 != null ? thM691exceptionOrNullimpl4.getMessage() : null;
                application.getClass();
                file3.getClass();
                profile.getClass();
                String str12 = profile.effectiveContractHash;
                String str13 = profile.hash;
                List listRequired = KeepLabAcceptance.required(profile.getTargetBootArt());
                JSONObject jSONObject5 = new JSONObject();
                Iterator it2 = listRequired.iterator();
                while (true) {
                    str = "FAILED";
                    str2 = "PASSED";
                    String str14 = "UNOBSERVED";
                    if (!it2.hasNext()) {
                        break;
                    }
                    String str15 = (String) it2.next();
                    if (jSONObject4 != null && (jSONObjectOptJSONObject4 = jSONObject4.optJSONObject("checks")) != null && (strOptString7 = jSONObjectOptJSONObject4.optString(str15)) != null) {
                        if (!ArraysKt.toSet(new String[]{"PASSED", "FAILED"}).contains(strOptString7)) {
                            strOptString7 = null;
                        }
                        if (strOptString7 != null) {
                            str14 = strOptString7;
                        }
                    }
                    jSONObject5.put(str15, str14);
                }
                boolean z4 = profile.cloneUserPolicy != null;
                boolean zIsUserUnlocked = ((UserManager) application.getSystemService(UserManager.class)).isUserUnlocked();
                jSONObject5.put("ce_user_0", zIsUserUnlocked ? "PASSED" : "UNOBSERVED");
                if (!z4 && zIsUserUnlocked) {
                    try {
                        str12.getClass();
                        BundleKt.check(file3, str13, str12);
                    } catch (Throwable th3) {
                        objCreateFailure2 = ResultKt.createFailure(th3);
                    }
                    break;
                }
                objCreateFailure2 = unit2;
                if (!zIsUserUnlocked || z4) {
                    obj2 = "UNOBSERVED";
                    unit = unit2;
                } else {
                    unit = unit2;
                    obj2 = !(objCreateFailure2 instanceof Result.Failure) ? "PASSED" : "FAILED";
                }
                String str16 = message3;
                String str17 = "existing_key";
                jSONObject5.put("canary", obj2).put("existing_key", obj2);
                String strM = ErrorCode$EnumUnboxingLocalUtility.m(new File(file3, "session.sha"), Charsets.UTF_8);
                if (Intrinsics.areEqual(jSONObject4 != null ? jSONObject4.optString("profileSha256") : null, str13)) {
                    file = file3;
                    if (Intrinsics.areEqual(jSONObject4.optString("contractSha256"), str12) && Intrinsics.areEqual(jSONObject4.optString("planSha256"), strM)) {
                        z = true;
                    }
                    if (z) {
                        obj3 = objCreateFailure2;
                        str3 = "existing_key";
                        str4 = "FAILED";
                    } else {
                        arrayList2 = new ArrayList();
                        for (Object obj12 : listRequired) {
                            Object obj13 = objCreateFailure2;
                            String str18 = str;
                            String str19 = str17;
                            if (!ArraysKt.toSet(new String[]{"ce_user_0", "canary", str17}).contains((String) obj12)) {
                                arrayList2.add(obj12);
                            }
                            objCreateFailure2 = obj13;
                            str = str18;
                            str17 = str19;
                        }
                        obj3 = objCreateFailure2;
                        str3 = str17;
                        str4 = str;
                        size4 = arrayList2.size();
                        i5 = 0;
                        while (i5 < size4) {
                            Object obj14 = arrayList2.get(i5);
                            i5++;
                            jSONObject5.put((String) obj14, "UNOBSERVED");
                        }
                    }
                    JSONObject jSONObject6 = new JSONObject();
                    if (z4) {
                        i = 3;
                    } else {
                        i = 2;
                    }
                    jSONObjectPut = jSONObject6.put("schema", i).put("profileSha256", str13).put("contractSha256", str12).put("planSha256", strM).put("checks", jSONObject5).put("observedAt", System.currentTimeMillis()).put("integrity", "UNOBSERVED").put("ota", "UNOBSERVED");
                    if (profile.getTargetBootArt()) {
                        if (jSONObject4 != null) {
                            jSONObjectOptJSONObject3 = jSONObject4.optJSONObject("art");
                        } else {
                            jSONObjectOptJSONObject3 = null;
                        }
                        if (jSONObjectOptJSONObject3 != null) {
                            strOptString5 = jSONObjectOptJSONObject3.optString("profileSha256");
                        } else {
                            strOptString5 = null;
                        }
                        if (!Intrinsics.areEqual(strOptString5, str13) && Intrinsics.areEqual(jSONObjectOptJSONObject3.optString("contractSha256"), str12) && Intrinsics.areEqual(jSONObjectOptJSONObject3.optString("planSha256"), strM)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            if (jSONObjectOptJSONObject3 != null) {
                                strOptString6 = jSONObjectOptJSONObject3.optString("outcome");
                            } else {
                                strOptString6 = null;
                            }
                            if (Intrinsics.areEqual(strOptString6, "ART_BOOT_READY")) {
                                str5 = "UNOBSERVED";
                                str11 = "PASSED";
                                str6 = str4;
                            } else {
                                str6 = str4;
                                if (Intrinsics.areEqual(strOptString6, str6)) {
                                    str5 = "UNOBSERVED";
                                    str11 = str6;
                                }
                            }
                            jSONObject5.put("art_boot_ready", str11);
                            if (z3) {
                                jSONObjectOptJSONObject3.getClass();
                                JSONObject jSONObject7 = new JSONObject(jSONObjectOptJSONObject3.toString());
                                jSONObject7.remove("facts");
                                jSONObjectPut.put("art", jSONObject7);
                            }
                        } else {
                            str6 = str4;
                        }
                        str11 = "UNOBSERVED";
                        str5 = str11;
                        jSONObject5.put("art_boot_ready", str11);
                        if (z3) {
                            jSONObjectOptJSONObject3.getClass();
                            JSONObject jSONObject8 = new JSONObject(jSONObjectOptJSONObject3.toString());
                            jSONObject8.remove("facts");
                            jSONObjectPut.put("art", jSONObject8);
                        }
                    } else {
                        str5 = "UNOBSERVED";
                        str6 = str4;
                    }
                    if (str16 != null) {
                        List list2 = ErrorReport.files;
                        jSONObjectPut.put("observationError", StringsKt.take(2048, ErrorReport.redact$app(str16)));
                    }
                    for (String str20 : UnsignedKt.listOf((Object[]) new String[]{"observationError", "usersError", "artError"})) {
                        if (jSONObject4 != null && jSONObject4.has(str20)) {
                            List list3 = ErrorReport.files;
                            String strOptString8 = jSONObject4.optString(str20);
                            strOptString8.getClass();
                            jSONObjectPut.put(str20, StringsKt.take(2048, ErrorReport.redact$app(strOptString8)));
                        }
                    }
                    obj4 = obj3;
                    if (obj4 instanceof Result.Failure) {
                        List list4 = ErrorReport.files;
                        thM691exceptionOrNullimpl2 = Result.m691exceptionOrNullimpl(obj4);
                        if (thM691exceptionOrNullimpl2 != null) {
                            message2 = thM691exceptionOrNullimpl2.getMessage();
                        } else {
                            message2 = null;
                        }
                        if (message2 == null) {
                            message2 = "";
                        }
                        jSONObjectPut.put("canaryError", StringsKt.take(2048, ErrorReport.redact$app(message2)));
                    }
                    if (z4) {
                        try {
                            str12.getClass();
                            file2 = file;
                            try {
                                objCreateFailure3 = KeepLabAcceptance.preparedUsers$app(file2, str13, str12, strM);
                                while (true) {
                                    intProgressionIterator = (IntProgressionIterator) it;
                                    obj6 = objCreateFailure3;
                                    if (intProgressionIterator.hasNext) {
                                        break;
                                    }
                                    ErrorCode$EnumUnboxingLocalUtility.m(intProgressionIterator, jSONArray, arrayList);
                                    objCreateFailure3 = obj6;
                                }
                                while (true) {
                                    if (i2 < size) {
                                        if (z2) {
                                            break;
                                        }
                                        break;
                                    }
                                    obj8 = arrayList.get(i2);
                                    size = size;
                                    i2++;
                                    if (((JSONObject) obj8).getInt("id") != 0) {
                                        if (z2) {
                                            obj7 = obj8;
                                            z2 = true;
                                        }
                                    }
                                    obj7 = null;
                                    break;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                objCreateFailure3 = ResultKt.createFailure(th);
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            file2 = file;
                        }
                        if (objCreateFailure3 instanceof Result.Failure) {
                            obj5 = null;
                        } else {
                            obj5 = objCreateFailure3;
                        }
                        jSONObject = (JSONObject) obj5;
                        if (jSONObject != null) {
                            List list5 = KeepUserAcceptance.regular;
                            if (jSONObject4 != null) {
                                jSONObjectOptJSONObject = jSONObject4.optJSONObject("users");
                            } else {
                                jSONObjectOptJSONObject = null;
                            }
                            jSONArray = KeepUserAcceptance.normalize(jSONObject, jSONObjectOptJSONObject);
                        } else {
                            jSONArray = new JSONArray();
                        }
                        IntRange intRangeUntil = UnsignedKt.until(0, jSONArray.length());
                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil));
                        it = intRangeUntil.iterator();
                        size = arrayList.size();
                        i2 = 0;
                        z2 = false;
                        obj7 = null;
                        jSONObject2 = (JSONObject) obj7;
                        if (jSONObject2 != null) {
                            jSONObject3 = jSONObject2.getJSONObject("checks");
                        } else {
                            jSONObject3 = null;
                        }
                        if (jSONObject3 != null || (strOptString = jSONObject3.optString("ce")) == null) {
                            strOptString = str5;
                        }
                        JSONObject jSONObjectPut2 = jSONObject5.put("ce_user_0", strOptString);
                        if (jSONObject3 != null || (strOptString2 = jSONObject3.optString("canary")) == null) {
                            strOptString2 = str5;
                        }
                        JSONObject jSONObjectPut3 = jSONObjectPut2.put("canary", strOptString2);
                        String str21 = str3;
                        if (jSONObject3 != null || (strOptString3 = jSONObject3.optString(str21)) == null) {
                            strOptString3 = str5;
                        }
                        jSONObjectPut3.put(str21, strOptString3).put("users", KeepUserAcceptance.state(jSONArray));
                        jSONObjectPut.put("users", jSONArray);
                        thM691exceptionOrNullimpl = Result.m691exceptionOrNullimpl(obj6);
                        if (thM691exceptionOrNullimpl != null) {
                            List list6 = ErrorReport.files;
                            message = thM691exceptionOrNullimpl.getMessage();
                            if (message == null) {
                                str7 = "";
                            } else {
                                str7 = message;
                            }
                            jSONObjectPut.put("userObservationError", StringsKt.take(512, ErrorReport.redact$app(str7)));
                        }
                    } else {
                        file2 = file;
                    }
                    if (z4) {
                        iterableListOf = UnsignedKt.listOf("users");
                    } else {
                        iterableListOf = EmptyList.INSTANCE;
                    }
                    arrayListPlus = CollectionsKt.plus((Collection) listRequired, iterableListOf);
                    str8 = "RECOVERY_REQUIRED";
                    if (arrayListPlus.isEmpty()) {
                        size3 = arrayListPlus.size();
                        i4 = 0;
                        while (true) {
                            if (i4 < size3) {
                                obj10 = arrayListPlus.get(i4);
                                i4++;
                                if (Intrinsics.areEqual(jSONObject5.optString((String) obj10), str6)) {
                                    str10 = "RECOVERY_REQUIRED";
                                    str9 = "PASSED";
                                }
                            } else if (arrayListPlus.isEmpty()) {
                                str9 = str2;
                                str10 = "POSTBOOT_ACCEPTED";
                            } else {
                                size2 = arrayListPlus.size();
                                i3 = 0;
                                while (true) {
                                    if (i3 < size2) {
                                        obj9 = arrayListPlus.get(i3);
                                        i3++;
                                        str9 = str2;
                                        if (Intrinsics.areEqual(jSONObject5.optString((String) obj9), str9)) {
                                            str2 = str9;
                                        } else {
                                            str10 = "POSTBOOT_PENDING";
                                        }
                                    } else {
                                        str9 = str2;
                                        str10 = "POSTBOOT_ACCEPTED";
                                    }
                                }
                            }
                        }
                    } else if (arrayListPlus.isEmpty()) {
                        str9 = str2;
                        str10 = "POSTBOOT_ACCEPTED";
                    } else {
                        size2 = arrayListPlus.size();
                        i3 = 0;
                        while (true) {
                            if (i3 < size2) {
                                obj9 = arrayListPlus.get(i3);
                                i3++;
                                str9 = str2;
                                if (Intrinsics.areEqual(jSONObject5.optString((String) obj9), str9)) {
                                    str10 = "POSTBOOT_PENDING";
                                } else {
                                    str2 = str9;
                                }
                            } else {
                                str9 = str2;
                                str10 = "POSTBOOT_ACCEPTED";
                            }
                        }
                    }
                    jSONObjectPut.put("phase", str10);
                    if (profile.recoveryPolicy != null && z && jSONObject4 != null && (jSONObjectOptJSONObject2 = jSONObject4.optJSONObject("recovery")) != null) {
                        SimUpgrade simUpgrade = JobStore.Companion;
                        File file4 = new File(file2, "recovery-status.json");
                        String string = jSONObjectOptJSONObject2.toString();
                        string.getClass();
                        SimUpgrade.atomic(file4, string);
                        jSONObjectPut.put("recovery", jSONObjectOptJSONObject2);
                        if (Intrinsics.areEqual(jSONObjectOptJSONObject2.optString("outcome"), "SOURCE_BOOTED_DATA_PENDING")) {
                            strOptString4 = jSONObject5.optString("users");
                            if (Intrinsics.areEqual(strOptString4, str9)) {
                                str8 = "SOURCE_RECOVERED";
                            } else if (!Intrinsics.areEqual(strOptString4, str6)) {
                                str8 = "ROLLBACK_DATA_PENDING";
                            }
                            jSONObjectPut.put("phase", str8);
                        } else if (Intrinsics.areEqual(jSONObjectOptJSONObject2.optString("outcome"), "RECONCILE_REQUIRED")) {
                            jSONObjectPut.put("phase", "RECOVERY_REQUIRED");
                        }
                    }
                    SimUpgrade simUpgrade2 = JobStore.Companion;
                    ErrorCode$EnumUnboxingLocalUtility.m(new File(file2, "postboot.json"), jSONObjectPut);
                    return unit;
                }
                file = file3;
                z = false;
                if (z) {
                    arrayList2 = new ArrayList();
                    while (r25.hasNext()) {
                        Object obj15 = objCreateFailure2;
                        String str110 = str;
                        String str111 = str17;
                        if (!ArraysKt.toSet(new String[]{"ce_user_0", "canary", str17}).contains((String) obj12)) {
                            arrayList2.add(obj12);
                        }
                        objCreateFailure2 = obj15;
                        str = str110;
                        str17 = str111;
                    }
                    obj3 = objCreateFailure2;
                    str3 = str17;
                    str4 = str;
                    size4 = arrayList2.size();
                    i5 = 0;
                    while (i5 < size4) {
                        Object obj16 = arrayList2.get(i5);
                        i5++;
                        jSONObject5.put((String) obj16, "UNOBSERVED");
                    }
                } else {
                    obj3 = objCreateFailure2;
                    str3 = "existing_key";
                    str4 = "FAILED";
                }
                JSONObject jSONObject9 = new JSONObject();
                if (z4) {
                    i = 3;
                } else {
                    i = 2;
                }
                jSONObjectPut = jSONObject9.put("schema", i).put("profileSha256", str13).put("contractSha256", str12).put("planSha256", strM).put("checks", jSONObject5).put("observedAt", System.currentTimeMillis()).put("integrity", "UNOBSERVED").put("ota", "UNOBSERVED");
                if (profile.getTargetBootArt()) {
                    if (jSONObject4 != null) {
                        jSONObjectOptJSONObject3 = jSONObject4.optJSONObject("art");
                    } else {
                        jSONObjectOptJSONObject3 = null;
                    }
                    if (jSONObjectOptJSONObject3 != null) {
                        strOptString5 = jSONObjectOptJSONObject3.optString("profileSha256");
                    } else {
                        strOptString5 = null;
                    }
                    if (!Intrinsics.areEqual(strOptString5, str13)) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        if (jSONObjectOptJSONObject3 != null) {
                            strOptString6 = jSONObjectOptJSONObject3.optString("outcome");
                        } else {
                            strOptString6 = null;
                        }
                        if (Intrinsics.areEqual(strOptString6, "ART_BOOT_READY")) {
                            str5 = "UNOBSERVED";
                            str11 = "PASSED";
                            str6 = str4;
                        } else {
                            str6 = str4;
                            if (Intrinsics.areEqual(strOptString6, str6)) {
                                str5 = "UNOBSERVED";
                                str11 = str6;
                            }
                        }
                        jSONObject5.put("art_boot_ready", str11);
                        if (z3) {
                            jSONObjectOptJSONObject3.getClass();
                            JSONObject jSONObject10 = new JSONObject(jSONObjectOptJSONObject3.toString());
                            jSONObject10.remove("facts");
                            jSONObjectPut.put("art", jSONObject10);
                        }
                    } else {
                        str6 = str4;
                    }
                    str11 = "UNOBSERVED";
                    str5 = str11;
                    jSONObject5.put("art_boot_ready", str11);
                    if (z3) {
                        jSONObjectOptJSONObject3.getClass();
                        JSONObject jSONObject11 = new JSONObject(jSONObjectOptJSONObject3.toString());
                        jSONObject11.remove("facts");
                        jSONObjectPut.put("art", jSONObject11);
                    }
                } else {
                    str5 = "UNOBSERVED";
                    str6 = str4;
                }
                if (str16 != null) {
                    List list7 = ErrorReport.files;
                    jSONObjectPut.put("observationError", StringsKt.take(2048, ErrorReport.redact$app(str16)));
                }
                while (r0.hasNext()) {
                    if (jSONObject4 != null) {
                        List list8 = ErrorReport.files;
                        String strOptString9 = jSONObject4.optString(str20);
                        strOptString9.getClass();
                        jSONObjectPut.put(str20, StringsKt.take(2048, ErrorReport.redact$app(strOptString9)));
                    }
                }
                obj4 = obj3;
                if (obj4 instanceof Result.Failure) {
                    List list9 = ErrorReport.files;
                    thM691exceptionOrNullimpl2 = Result.m691exceptionOrNullimpl(obj4);
                    if (thM691exceptionOrNullimpl2 != null) {
                        message2 = thM691exceptionOrNullimpl2.getMessage();
                    } else {
                        message2 = null;
                    }
                    if (message2 == null) {
                        message2 = "";
                    }
                    jSONObjectPut.put("canaryError", StringsKt.take(2048, ErrorReport.redact$app(message2)));
                }
                if (z4) {
                    str12.getClass();
                    file2 = file;
                    objCreateFailure3 = KeepLabAcceptance.preparedUsers$app(file2, str13, str12, strM);
                    if (objCreateFailure3 instanceof Result.Failure) {
                        obj5 = null;
                    } else {
                        obj5 = objCreateFailure3;
                    }
                    jSONObject = (JSONObject) obj5;
                    if (jSONObject != null) {
                        List list10 = KeepUserAcceptance.regular;
                        if (jSONObject4 != null) {
                            jSONObjectOptJSONObject = jSONObject4.optJSONObject("users");
                        } else {
                            jSONObjectOptJSONObject = null;
                        }
                        jSONArray = KeepUserAcceptance.normalize(jSONObject, jSONObjectOptJSONObject);
                    } else {
                        jSONArray = new JSONArray();
                    }
                    IntRange intRangeUntil2 = UnsignedKt.until(0, jSONArray.length());
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil2));
                    it = intRangeUntil2.iterator();
                    while (true) {
                        intProgressionIterator = (IntProgressionIterator) it;
                        obj6 = objCreateFailure3;
                        if (intProgressionIterator.hasNext) {
                            break;
                            break;
                        }
                        ErrorCode$EnumUnboxingLocalUtility.m(intProgressionIterator, jSONArray, arrayList);
                        objCreateFailure3 = obj6;
                    }
                    size = arrayList.size();
                    i2 = 0;
                    z2 = false;
                    obj7 = null;
                    while (true) {
                        if (i2 < size) {
                            if (z2) {
                                break;
                            }
                            break;
                        }
                        obj8 = arrayList.get(i2);
                        size = size;
                        i2++;
                        if (((JSONObject) obj8).getInt("id") != 0) {
                            if (z2) {
                                obj7 = obj8;
                                z2 = true;
                            }
                        }
                        obj7 = null;
                        break;
                    }
                    jSONObject2 = (JSONObject) obj7;
                    if (jSONObject2 != null) {
                        jSONObject3 = jSONObject2.getJSONObject("checks");
                    } else {
                        jSONObject3 = null;
                    }
                    if (jSONObject3 != null) {
                        strOptString = str5;
                    } else {
                        strOptString = str5;
                    }
                    JSONObject jSONObjectPut4 = jSONObject5.put("ce_user_0", strOptString);
                    if (jSONObject3 != null) {
                        strOptString2 = str5;
                    } else {
                        strOptString2 = str5;
                    }
                    JSONObject jSONObjectPut5 = jSONObjectPut4.put("canary", strOptString2);
                    String str22 = str3;
                    if (jSONObject3 != null) {
                        strOptString3 = str5;
                    } else {
                        strOptString3 = str5;
                    }
                    jSONObjectPut5.put(str22, strOptString3).put("users", KeepUserAcceptance.state(jSONArray));
                    jSONObjectPut.put("users", jSONArray);
                    thM691exceptionOrNullimpl = Result.m691exceptionOrNullimpl(obj6);
                    if (thM691exceptionOrNullimpl != null) {
                        List list11 = ErrorReport.files;
                        message = thM691exceptionOrNullimpl.getMessage();
                        if (message == null) {
                            str7 = "";
                        } else {
                            str7 = message;
                        }
                        jSONObjectPut.put("userObservationError", StringsKt.take(512, ErrorReport.redact$app(str7)));
                    }
                } else {
                    file2 = file;
                }
                if (z4) {
                    iterableListOf = UnsignedKt.listOf("users");
                } else {
                    iterableListOf = EmptyList.INSTANCE;
                }
                arrayListPlus = CollectionsKt.plus((Collection) listRequired, iterableListOf);
                str8 = "RECOVERY_REQUIRED";
                if (arrayListPlus.isEmpty()) {
                    size3 = arrayListPlus.size();
                    i4 = 0;
                    while (true) {
                        if (i4 < size3) {
                            obj10 = arrayListPlus.get(i4);
                            i4++;
                            if (Intrinsics.areEqual(jSONObject5.optString((String) obj10), str6)) {
                                str10 = "RECOVERY_REQUIRED";
                                str9 = "PASSED";
                            }
                        } else if (arrayListPlus.isEmpty()) {
                            str9 = str2;
                            str10 = "POSTBOOT_ACCEPTED";
                        } else {
                            size2 = arrayListPlus.size();
                            i3 = 0;
                            while (true) {
                                if (i3 < size2) {
                                    obj9 = arrayListPlus.get(i3);
                                    i3++;
                                    str9 = str2;
                                    if (Intrinsics.areEqual(jSONObject5.optString((String) obj9), str9)) {
                                        str10 = "POSTBOOT_PENDING";
                                    } else {
                                        str2 = str9;
                                    }
                                } else {
                                    str9 = str2;
                                    str10 = "POSTBOOT_ACCEPTED";
                                }
                            }
                        }
                    }
                } else if (arrayListPlus.isEmpty()) {
                    str9 = str2;
                    str10 = "POSTBOOT_ACCEPTED";
                } else {
                    size2 = arrayListPlus.size();
                    i3 = 0;
                    while (true) {
                        if (i3 < size2) {
                            obj9 = arrayListPlus.get(i3);
                            i3++;
                            str9 = str2;
                            if (Intrinsics.areEqual(jSONObject5.optString((String) obj9), str9)) {
                                str10 = "POSTBOOT_PENDING";
                            } else {
                                str2 = str9;
                            }
                        } else {
                            str9 = str2;
                            str10 = "POSTBOOT_ACCEPTED";
                        }
                    }
                }
                jSONObjectPut.put("phase", str10);
                if (profile.recoveryPolicy != null) {
                    SimUpgrade simUpgrade3 = JobStore.Companion;
                    File file5 = new File(file2, "recovery-status.json");
                    String string2 = jSONObjectOptJSONObject2.toString();
                    string2.getClass();
                    SimUpgrade.atomic(file5, string2);
                    jSONObjectPut.put("recovery", jSONObjectOptJSONObject2);
                    if (Intrinsics.areEqual(jSONObjectOptJSONObject2.optString("outcome"), "SOURCE_BOOTED_DATA_PENDING")) {
                        strOptString4 = jSONObject5.optString("users");
                        if (Intrinsics.areEqual(strOptString4, str9)) {
                            str8 = "SOURCE_RECOVERED";
                        } else if (!Intrinsics.areEqual(strOptString4, str6)) {
                            str8 = "ROLLBACK_DATA_PENDING";
                        }
                        jSONObjectPut.put("phase", str8);
                    } else if (Intrinsics.areEqual(jSONObjectOptJSONObject2.optString("outcome"), "RECONCILE_REQUIRED")) {
                        jSONObjectPut.put("phase", "RECOVERY_REQUIRED");
                    }
                }
                SimUpgrade simUpgrade4 = JobStore.Companion;
                ErrorCode$EnumUnboxingLocalUtility.m(new File(file2, "postboot.json"), jSONObjectPut);
                return unit;
            default:
                CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                File file6 = this.$j;
                try {
                    RuntimeStore runtimeStore = mainViewModel.getRuntimeStore();
                    RomProfile profile2 = mainViewModel.getProfile();
                    MainViewModel$$ExternalSyntheticLambda8 mainViewModel$$ExternalSyntheticLambda8 = new MainViewModel$$ExternalSyntheticLambda8((byte) 21);
                    mainViewModel$$ExternalSyntheticLambda8.f$0 = mainViewModel;
                    VarHandle.storeStoreFence();
                    objCreateFailure4 = RuntimeStore.refreshSessionHelper$default(runtimeStore, file6, profile2, mainViewModel$$ExternalSyntheticLambda8, (mainViewModel.getProfile().runtime != null || mainViewModel.getProfile().copiesDevice || mainViewModel.getProfile().getSimUpgrade() || mainViewModel.getProfile().getSuperSync()) ? null : UnsignedKt.load(mainViewModel.app, mainViewModel.getProfile()), false, 48);
                    break;
                } catch (Throwable th6) {
                    objCreateFailure4 = ResultKt.createFailure(th6);
                }
                if (objCreateFailure4 instanceof Result.Failure) {
                    return null;
                }
                return objCreateFailure4;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MainViewModel$probeRoot$3$10$1(MainViewModel mainViewModel, File file, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.this$0 = mainViewModel;
        this.$j = file;
    }
}
