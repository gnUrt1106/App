package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import com.xuannguyen.cmtoppo.UiTextKt$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoStage2PostbootResult {
    public final String baseband;
    public final boolean bootloaderLocked;
    public final String cameraCountryCode;
    public final String corruptedIcon;
    public final String customizePassed;
    public final List items;
    public final String md1Status;
    public final String oemReservedPassed;
    public final String overseas;
    public final int recoveryAlertHits;
    public final List rootLeftovers;
    public final String selinux;
    public final int smsIncomingErrorHits;
    public final String verifiedBootState;

    public VivoStage2PostbootResult(List list, String str, String str2, boolean z, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, List list2, int i2) {
        this.items = list;
        this.overseas = str;
        this.verifiedBootState = str2;
        this.bootloaderLocked = z;
        this.customizePassed = str3;
        this.oemReservedPassed = str4;
        this.corruptedIcon = str5;
        this.cameraCountryCode = str6;
        this.md1Status = str7;
        this.baseband = str8;
        this.selinux = str9;
        this.recoveryAlertHits = i;
        this.rootLeftovers = list2;
        this.smsIncomingErrorHits = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoStage2PostbootResult)) {
            return false;
        }
        VivoStage2PostbootResult vivoStage2PostbootResult = (VivoStage2PostbootResult) obj;
        return this.items.equals(vivoStage2PostbootResult.items) && this.overseas.equals(vivoStage2PostbootResult.overseas) && this.verifiedBootState.equals(vivoStage2PostbootResult.verifiedBootState) && this.bootloaderLocked == vivoStage2PostbootResult.bootloaderLocked && this.customizePassed.equals(vivoStage2PostbootResult.customizePassed) && this.oemReservedPassed.equals(vivoStage2PostbootResult.oemReservedPassed) && this.corruptedIcon.equals(vivoStage2PostbootResult.corruptedIcon) && this.cameraCountryCode.equals(vivoStage2PostbootResult.cameraCountryCode) && this.md1Status.equals(vivoStage2PostbootResult.md1Status) && this.baseband.equals(vivoStage2PostbootResult.baseband) && this.selinux.equals(vivoStage2PostbootResult.selinux) && this.recoveryAlertHits == vivoStage2PostbootResult.recoveryAlertHits && this.rootLeftovers.equals(vivoStage2PostbootResult.rootLeftovers) && this.smsIncomingErrorHits == vivoStage2PostbootResult.smsIncomingErrorHits;
    }

    public final boolean getAllPassed() {
        List list = this.items;
        if (list.isEmpty()) {
            return false;
        }
        if (list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!((VivoStage2CheckItem) it.next()).ok) {
                return false;
            }
        }
        return true;
    }

    public final int getPassedCount() {
        List list = this.items;
        int i = 0;
        if (list.isEmpty()) {
            return 0;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((VivoStage2CheckItem) it.next()).ok && (i = i + 1) < 0) {
                UnsignedKt.throwCountOverflow();
                throw null;
            }
        }
        return i;
    }

    public final int hashCode() {
        return Integer.hashCode(this.smsIncomingErrorHits) + ObjectListKt$$ExternalSyntheticOutline0.m(this.rootLeftovers, ObjectListKt$$ExternalSyntheticOutline0.m(this.recoveryAlertHits, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.items.hashCode() * 31, 31, this.overseas), 31, this.verifiedBootState), 31, this.bootloaderLocked), 31, this.customizePassed), 31, this.oemReservedPassed), 31, this.corruptedIcon), 31, this.cameraCountryCode), 31, this.md1Status), 31, this.baseband), 31, this.selinux), 31), 31);
    }

    public final String toDiagnosticLog(UiTextKt$$ExternalSyntheticLambda0 uiTextKt$$ExternalSyntheticLambda0) {
        ArrayList arrayList = new ArrayList();
        List list = this.items;
        for (Object obj : list) {
            if (!((VivoStage2CheckItem) obj).ok) {
                arrayList.add(obj);
            }
        }
        RootLog$$ExternalSyntheticLambda0 rootLog$$ExternalSyntheticLambda0 = new RootLog$$ExternalSyntheticLambda0((byte) 23);
        VarHandle.storeStoreFence();
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, ",", null, null, rootLog$$ExternalSyntheticLambda0, 30);
        String strM = strJoinToString$default.length() > 0 ? ObjectListKt$$ExternalSyntheticOutline0.m(" failed=[", strJoinToString$default, "]") : "";
        int i = this.smsIncomingErrorHits;
        String strM2 = i > 0 ? ObjectListKt$$ExternalSyntheticOutline0.m(i, " smsIncomingErrorHits=") : "";
        int passedCount = getPassedCount();
        int size = list.size();
        boolean allPassed = getAllPassed();
        StringBuilder sbM = ObjectListKt$$ExternalSyntheticOutline0.m("VIVO_STAGE2_POSTBOOT_VERIFY passed=", passedCount, "/", size, " allPassed=");
        sbM.append(allPassed);
        sbM.append(strM);
        sbM.append(strM2);
        return sbM.toString();
    }

    public final String toJson() throws JSONException {
        JSONObject jSONObjectPut = ErrorCode$EnumUnboxingLocalUtility.m(1, "schema").put("allPassed", getAllPassed()).put("passedCount", getPassedCount());
        List<VivoStage2CheckItem> list = this.items;
        JSONObject jSONObjectPut2 = jSONObjectPut.put("totalCount", list.size()).put("overseas", this.overseas).put("verifiedBootState", this.verifiedBootState).put("bootloaderLocked", this.bootloaderLocked).put("customizePassed", this.customizePassed).put("oemReservedPassed", this.oemReservedPassed).put("corruptedIcon", this.corruptedIcon).put("cameraCountryCode", this.cameraCountryCode).put("md1Status", this.md1Status).put("baseband", this.baseband).put("selinux", this.selinux).put("recoveryAlertHits", this.recoveryAlertHits).put("smsIncomingErrorHits", this.smsIncomingErrorHits).put("rootLeftovers", new JSONArray((Collection) this.rootLeftovers));
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list));
        for (VivoStage2CheckItem vivoStage2CheckItem : list) {
            arrayList.add(new JSONObject().put("id", vivoStage2CheckItem.id).put("ok", vivoStage2CheckItem.ok).put("observed", vivoStage2CheckItem.observed));
        }
        String string = jSONObjectPut2.put("items", new JSONArray((Collection) arrayList)).toString();
        string.getClass();
        return string;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VivoStage2PostbootResult(items=");
        sb.append(this.items);
        sb.append(", overseas=");
        sb.append(this.overseas);
        sb.append(", verifiedBootState=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.verifiedBootState, ", bootloaderLocked=", this.bootloaderLocked, ", customizePassed=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.customizePassed, ", oemReservedPassed=", this.oemReservedPassed, ", corruptedIcon=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.corruptedIcon, ", cameraCountryCode=", this.cameraCountryCode, ", md1Status=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.md1Status, ", baseband=", this.baseband, ", selinux=");
        sb.append(this.selinux);
        sb.append(", recoveryAlertHits=");
        sb.append(this.recoveryAlertHits);
        sb.append(", rootLeftovers=");
        sb.append(this.rootLeftovers);
        sb.append(", smsIncomingErrorHits=");
        sb.append(this.smsIncomingErrorHits);
        sb.append(")");
        return sb.toString();
    }
}
