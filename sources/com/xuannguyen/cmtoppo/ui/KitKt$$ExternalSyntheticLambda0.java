package com.xuannguyen.cmtoppo.ui;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentTransitionScopeImpl;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.service.HttpResponse;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.conscrypt.FileClientSessionCache;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KitKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ byte $r8$classId;

    public /* synthetic */ KitKt$$ExternalSyntheticLambda0(byte b) {
        this.$r8$classId = b;
    }

    /* JADX WARN: Code duplicated, block: B:168:0x029d  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CustomerGoal customerGoal;
        Journey journey;
        Object next;
        Object next2;
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                ((SemanticsPropertyReceiver) obj).getClass();
                return unit;
            case 1:
                Throwable th = (Throwable) obj;
                th.getClass();
                return StringsKt.take(1024, th.toString());
            case 2:
                Throwable th2 = (Throwable) obj;
                th2.getClass();
                return th2.getCause();
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                Throwable th3 = (Throwable) obj;
                th3.getClass();
                return th3.getCause();
            case 4:
                Throwable th4 = (Throwable) obj;
                th4.getClass();
                String simpleName = th4.getClass().getSimpleName();
                String message = th4.getMessage();
                return ObjectListKt$$ExternalSyntheticOutline0.m(simpleName, ": ", StringsKt.take(200, message != null ? message : ""));
            case 5:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 6:
                HttpResponse httpResponse = (HttpResponse) obj;
                httpResponse.getClass();
                boolean zIsSuccessful = httpResponse.isSuccessful();
                httpResponse.drainAndClose();
                return Boolean.valueOf(zIsSuccessful);
            case 7:
                ((String) obj).getClass();
                return new Object();
            case 8:
                Throwable th5 = (Throwable) obj;
                th5.getClass();
                return th5.getCause();
            case 9:
                Throwable th6 = (Throwable) obj;
                th6.getClass();
                return th6.getCause();
            case 10:
                Map map = (Map) obj;
                map.getClass();
                Object obj2 = map.get("chose");
                Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
                boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                Object obj3 = map.get("choosing");
                Boolean bool2 = obj3 instanceof Boolean ? (Boolean) obj3 : null;
                boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : false;
                Object obj4 = map.get("basicAccepted");
                Boolean bool3 = obj4 instanceof Boolean ? (Boolean) obj4 : null;
                boolean zBooleanValue3 = bool3 != null ? bool3.booleanValue() : false;
                Object obj5 = map.get("connectForChoice");
                Boolean bool4 = obj5 instanceof Boolean ? (Boolean) obj5 : null;
                boolean zBooleanValue4 = bool4 != null ? bool4.booleanValue() : false;
                Object obj6 = map.get("connectForTool");
                String str = obj6 instanceof String ? (String) obj6 : null;
                Object obj7 = map.get("orderInitAttempted");
                Boolean bool5 = obj7 instanceof Boolean ? (Boolean) obj7 : null;
                boolean zBooleanValue5 = bool5 != null ? bool5.booleanValue() : false;
                Object obj8 = map.get("orderInitRetryCount");
                Integer num = obj8 instanceof Integer ? (Integer) obj8 : null;
                int iIntValue = num != null ? num.intValue() : 0;
                Object obj9 = map.get("backupConfirmed");
                Boolean bool6 = obj9 instanceof Boolean ? (Boolean) obj9 : null;
                boolean zBooleanValue6 = bool6 != null ? bool6.booleanValue() : false;
                Object obj10 = map.get("selectedGoal");
                String str2 = obj10 instanceof String ? (String) obj10 : null;
                if (str2 != null) {
                    Iterator it = CustomerGoal.$ENTRIES.iterator();
                    do {
                        if (!it.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                    } while (!Intrinsics.areEqual(((CustomerGoal) next2).name(), str2));
                    customerGoal = (CustomerGoal) next2;
                } else {
                    customerGoal = null;
                }
                Object obj11 = map.get("pickedProfileHash");
                String str3 = obj11 instanceof String ? (String) obj11 : null;
                Object obj12 = map.get("choiceToConfirm");
                String str4 = obj12 instanceof String ? (String) obj12 : null;
                Object obj13 = map.get("advancedOptions");
                Boolean bool7 = obj13 instanceof Boolean ? (Boolean) obj13 : null;
                boolean zBooleanValue7 = bool7 != null ? bool7.booleanValue() : false;
                Object obj14 = map.get("activationTab");
                Integer num2 = obj14 instanceof Integer ? (Integer) obj14 : null;
                int iIntValue2 = num2 != null ? num2.intValue() : 0;
                Object obj15 = map.get("activationMethodConfirmed");
                Boolean bool8 = obj15 instanceof Boolean ? (Boolean) obj15 : null;
                boolean zBooleanValue8 = bool8 != null ? bool8.booleanValue() : false;
                Object obj16 = map.get("activationTabUserSelected");
                Boolean bool9 = obj16 instanceof Boolean ? (Boolean) obj16 : null;
                boolean zBooleanValue9 = bool9 != null ? bool9.booleanValue() : false;
                Object obj17 = map.get("requestConfirmation");
                Boolean bool10 = obj17 instanceof Boolean ? (Boolean) obj17 : null;
                boolean zBooleanValue10 = bool10 != null ? bool10.booleanValue() : false;
                Object obj18 = map.get("activeStep");
                String str5 = obj18 instanceof String ? (String) obj18 : null;
                if (str5 != null) {
                    Iterator it2 = Journey.$ENTRIES.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!Intrinsics.areEqual(((Journey) next).name(), str5));
                    journey = (Journey) next;
                    if (journey == null) {
                        journey = Journey.Choose;
                    }
                } else {
                    journey = Journey.Choose;
                }
                Journey journey2 = journey;
                Object obj19 = map.get("scopeChoice");
                String str6 = obj19 instanceof String ? (String) obj19 : null;
                String str7 = str6 == null ? "" : str6;
                Object obj20 = map.get("scopeSource");
                String str8 = obj20 instanceof String ? (String) obj20 : null;
                String str9 = str8 == null ? "" : str8;
                Object obj21 = map.get("scopeSession");
                String str10 = obj21 instanceof String ? (String) obj21 : null;
                String str11 = str10 == null ? "" : str10;
                Object obj22 = map.get("scopeProfileHash");
                String str12 = obj22 instanceof String ? (String) obj22 : null;
                String str13 = str12 == null ? "" : str12;
                Object obj23 = map.get("scopeProfileId");
                String str14 = obj23 instanceof String ? (String) obj23 : null;
                String str15 = str14 == null ? "" : str14;
                Object obj24 = map.get("scopeKeepRefusal");
                String str16 = obj24 instanceof String ? (String) obj24 : null;
                String str17 = str16 == null ? "" : str16;
                Object obj25 = map.get("scopeRequestId");
                String str18 = obj25 instanceof String ? (String) obj25 : null;
                return new JourneySnapshot(zBooleanValue, zBooleanValue2, zBooleanValue3, zBooleanValue4, str, zBooleanValue5, iIntValue, zBooleanValue6, customerGoal, str3, str4, zBooleanValue7, iIntValue2, zBooleanValue8, zBooleanValue9, zBooleanValue10, journey2, str7, str9, str11, str13, str15, str17, str18 == null ? "" : str18);
            case 11:
                SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
                semanticsPropertyReceiver.getClass();
                SemanticsPropertiesKt.heading(semanticsPropertyReceiver);
                return unit;
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                SemanticsPropertyReceiver semanticsPropertyReceiver2 = (SemanticsPropertyReceiver) obj;
                semanticsPropertyReceiver2.getClass();
                SemanticsPropertiesKt.heading(semanticsPropertyReceiver2);
                return unit;
            case 13:
                ((AnimatedContentTransitionScopeImpl) obj).getClass();
                return AnimatedContentKt.togetherWith(EnterExitTransitionKt.fadeIn$default(null, 3), EnterExitTransitionKt.fadeOut$default(null, 3));
            case 14:
                ((SemanticsPropertyReceiver) obj).getClass();
                return unit;
            case 15:
                SemanticsPropertyReceiver semanticsPropertyReceiver3 = (SemanticsPropertyReceiver) obj;
                semanticsPropertyReceiver3.getClass();
                SemanticsPropertiesKt.heading(semanticsPropertyReceiver3);
                return unit;
            case 16:
                SemanticsPropertyReceiver semanticsPropertyReceiver4 = (SemanticsPropertyReceiver) obj;
                semanticsPropertyReceiver4.getClass();
                SemanticsPropertiesKt.heading(semanticsPropertyReceiver4);
                return unit;
            case 17:
                SemanticsPropertyReceiver semanticsPropertyReceiver5 = (SemanticsPropertyReceiver) obj;
                semanticsPropertyReceiver5.getClass();
                SemanticsPropertiesKt.heading(semanticsPropertyReceiver5);
                return unit;
            case 18:
                SemanticsPropertyReceiver semanticsPropertyReceiver6 = (SemanticsPropertyReceiver) obj;
                semanticsPropertyReceiver6.getClass();
                SemanticsPropertiesKt.m530setLiveRegionhR3wRGc(semanticsPropertyReceiver6, 0);
                return unit;
            case 19:
                SemanticsPropertyReceiver semanticsPropertyReceiver7 = (SemanticsPropertyReceiver) obj;
                semanticsPropertyReceiver7.getClass();
                SemanticsPropertiesKt.m530setLiveRegionhR3wRGc(semanticsPropertyReceiver7, 0);
                return unit;
            case 20:
                SemanticsPropertyReceiver semanticsPropertyReceiver8 = (SemanticsPropertyReceiver) obj;
                semanticsPropertyReceiver8.getClass();
                SemanticsPropertiesKt.heading(semanticsPropertyReceiver8);
                return unit;
            case 21:
                SemanticsPropertyReceiver semanticsPropertyReceiver9 = (SemanticsPropertyReceiver) obj;
                semanticsPropertyReceiver9.getClass();
                SemanticsPropertiesKt.m530setLiveRegionhR3wRGc(semanticsPropertyReceiver9, 0);
                return unit;
            case 22:
                SemanticsPropertyReceiver semanticsPropertyReceiver10 = (SemanticsPropertyReceiver) obj;
                semanticsPropertyReceiver10.getClass();
                SemanticsPropertiesKt.heading(semanticsPropertyReceiver10);
                return unit;
            case 23:
                SemanticsPropertyReceiver semanticsPropertyReceiver11 = (SemanticsPropertyReceiver) obj;
                semanticsPropertyReceiver11.getClass();
                SemanticsPropertiesKt.heading(semanticsPropertyReceiver11);
                return unit;
            case 24:
                SemanticsPropertyReceiver semanticsPropertyReceiver12 = (SemanticsPropertyReceiver) obj;
                semanticsPropertyReceiver12.getClass();
                SemanticsPropertiesKt.heading(semanticsPropertyReceiver12);
                return unit;
            case 25:
                ((UiAction) obj).getClass();
                return unit;
            case 26:
                ((DrawScope) obj).getClass();
                return unit;
            case 27:
                SemanticsPropertyReceiver semanticsPropertyReceiver13 = (SemanticsPropertyReceiver) obj;
                semanticsPropertyReceiver13.getClass();
                SemanticsPropertiesKt.heading(semanticsPropertyReceiver13);
                return unit;
            case 28:
                SemanticsPropertyReceiver semanticsPropertyReceiver14 = (SemanticsPropertyReceiver) obj;
                semanticsPropertyReceiver14.getClass();
                SemanticsPropertiesKt.heading(semanticsPropertyReceiver14);
                return unit;
            default:
                SemanticsPropertyReceiver semanticsPropertyReceiver15 = (SemanticsPropertyReceiver) obj;
                semanticsPropertyReceiver15.getClass();
                SemanticsPropertiesKt.m530setLiveRegionhR3wRGc(semanticsPropertyReceiver15, 0);
                return unit;
        }
    }
}
