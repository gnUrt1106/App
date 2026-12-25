package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoZaloAudioFixResult {
    public final String action;
    public final long bbkcoreFeatureBytes;
    public final long bbkcoreWhitelistBytes;
    public final int collateralPermitInCallCount;
    public final String error;
    public final boolean halReloadObserved;
    public final boolean mtkVoipApplicable;
    public final long pommodeZaloMs;
    public final String product;
    public final Boolean telecomVideoSpeakerPropPersisted;
    public final boolean voipOverlayPresent;
    public final List voipPatchedIds;
    public final List warnings;
    public final Boolean whitelistContainsZalo;
    public final int whitelistCount;

    public VivoZaloAudioFixResult(String str, String str2, List list, boolean z, Boolean bool, int i, long j, int i2, boolean z2, long j2, long j3, List list2, String str3, boolean z3, Boolean bool2) {
        this.action = str;
        this.product = str2;
        this.voipPatchedIds = list;
        this.halReloadObserved = z;
        this.whitelistContainsZalo = bool;
        this.whitelistCount = i;
        this.pommodeZaloMs = j;
        this.collateralPermitInCallCount = i2;
        this.voipOverlayPresent = z2;
        this.bbkcoreWhitelistBytes = j2;
        this.bbkcoreFeatureBytes = j3;
        this.warnings = list2;
        this.error = str3;
        this.mtkVoipApplicable = z3;
        this.telecomVideoSpeakerPropPersisted = bool2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoZaloAudioFixResult)) {
            return false;
        }
        VivoZaloAudioFixResult vivoZaloAudioFixResult = (VivoZaloAudioFixResult) obj;
        return this.action.equals(vivoZaloAudioFixResult.action) && this.product.equals(vivoZaloAudioFixResult.product) && this.voipPatchedIds.equals(vivoZaloAudioFixResult.voipPatchedIds) && this.halReloadObserved == vivoZaloAudioFixResult.halReloadObserved && Intrinsics.areEqual(this.whitelistContainsZalo, vivoZaloAudioFixResult.whitelistContainsZalo) && this.whitelistCount == vivoZaloAudioFixResult.whitelistCount && this.pommodeZaloMs == vivoZaloAudioFixResult.pommodeZaloMs && this.collateralPermitInCallCount == vivoZaloAudioFixResult.collateralPermitInCallCount && this.voipOverlayPresent == vivoZaloAudioFixResult.voipOverlayPresent && this.bbkcoreWhitelistBytes == vivoZaloAudioFixResult.bbkcoreWhitelistBytes && this.bbkcoreFeatureBytes == vivoZaloAudioFixResult.bbkcoreFeatureBytes && this.warnings.equals(vivoZaloAudioFixResult.warnings) && this.error.equals(vivoZaloAudioFixResult.error) && this.mtkVoipApplicable == vivoZaloAudioFixResult.mtkVoipApplicable && Intrinsics.areEqual(this.telecomVideoSpeakerPropPersisted, vivoZaloAudioFixResult.telecomVideoSpeakerPropPersisted);
    }

    /* JADX WARN: Code duplicated, block: B:77:0x00cf A[RETURN] */
    public final boolean getAllPassed() {
        if (StringsKt.isBlank(this.error) && this.collateralPermitInCallCount != 0) {
            String upperCase = this.action.toUpperCase(Locale.ROOT);
            upperCase.getClass();
            boolean zEquals = upperCase.equals("APPLY");
            long j = this.bbkcoreFeatureBytes;
            boolean z = this.voipOverlayPresent;
            long j2 = this.pommodeZaloMs;
            long j3 = this.bbkcoreWhitelistBytes;
            Boolean bool = this.telecomVideoSpeakerPropPersisted;
            boolean z2 = this.mtkVoipApplicable;
            Boolean bool2 = this.whitelistContainsZalo;
            if (zEquals) {
                boolean z3 = (!z2 || z) && !Intrinsics.areEqual(bool, Boolean.FALSE) && j3 > 0 && j > 0;
                Boolean bool3 = Boolean.TRUE;
                boolean z4 = Intrinsics.areEqual(bool2, bool3) || (bool2 == null && (this.halReloadObserved || j2 == 3000 || (!z2 && Intrinsics.areEqual(bool, bool3))));
                boolean z5 = j2 <= 0 || j2 == 3000;
                if (z3 && z4 && z5) {
                    return true;
                }
            } else if (upperCase.equals("REVERT")) {
                boolean z6 = (z2 && z) ? false : true;
                Boolean bool4 = Boolean.TRUE;
                boolean z7 = z6 && !Intrinsics.areEqual(bool, bool4) && j3 == 0 && j == 0;
                boolean zAreEqual = Intrinsics.areEqual(bool2, bool4);
                boolean z8 = j2 <= 0 || j2 != 3000;
                if (z7 && !zAreEqual && z8) {
                    return true;
                }
            } else if (bool2 != null || j3 >= 0) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.voipPatchedIds, ObjectListKt$$ExternalSyntheticOutline0.m(this.action.hashCode() * 31, 31, this.product), 31), 31, this.halReloadObserved);
        Boolean bool = this.whitelistContainsZalo;
        int iM2 = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.warnings, ObjectListKt$$ExternalSyntheticOutline0.m(this.bbkcoreFeatureBytes, ObjectListKt$$ExternalSyntheticOutline0.m(this.bbkcoreWhitelistBytes, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.collateralPermitInCallCount, ObjectListKt$$ExternalSyntheticOutline0.m(this.pommodeZaloMs, ObjectListKt$$ExternalSyntheticOutline0.m(this.whitelistCount, (iM + (bool == null ? 0 : bool.hashCode())) * 31, 31), 31), 31), 31, this.voipOverlayPresent), 31), 31), 31), 31, this.error), 31, this.mtkVoipApplicable);
        Boolean bool2 = this.telecomVideoSpeakerPropPersisted;
        return iM2 + (bool2 != null ? bool2.hashCode() : 0);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0059  */
    public final boolean isOptimized() {
        Boolean bool = Boolean.TRUE;
        Boolean bool2 = this.whitelistContainsZalo;
        boolean zAreEqual = Intrinsics.areEqual(bool2, bool);
        int i = this.collateralPermitInCallCount;
        long j = this.pommodeZaloMs;
        Boolean bool3 = this.telecomVideoSpeakerPropPersisted;
        if (zAreEqual) {
            return ((j > 0 && j != 3000) || i == 0 || Intrinsics.areEqual(bool3, Boolean.FALSE)) ? false : true;
        }
        Boolean bool4 = Boolean.FALSE;
        if (Intrinsics.areEqual(bool2, bool4)) {
            return false;
        }
        if (bool2 != null) {
            ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$1();
            return false;
        }
        if (j != 3000) {
            boolean z = this.mtkVoipApplicable;
            boolean z2 = this.halReloadObserved;
            if ((!z || (this.voipOverlayPresent && z2)) && this.bbkcoreWhitelistBytes > 0 && this.bbkcoreFeatureBytes > 0 && (z2 || Intrinsics.areEqual(bool3, bool))) {
                if (i == 0 && !Intrinsics.areEqual(bool3, bool4)) {
                    return true;
                }
            }
        } else if (i == 0) {
        }
        return false;
    }

    public final String toJson() throws JSONException {
        JSONObject jSONObjectPut = ErrorCode$EnumUnboxingLocalUtility.m(1, "schema").put("action", this.action).put("product", this.product).put("voipPatchedIds", new JSONArray((Collection) this.voipPatchedIds)).put("halReloadObserved", this.halReloadObserved);
        Object obj = this.whitelistContainsZalo;
        if (obj == null) {
            obj = JSONObject.NULL;
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("whitelistContainsZalo", obj).put("whitelistCount", this.whitelistCount).put("pommodeZaloMs", this.pommodeZaloMs).put("collateralPermitInCallCount", this.collateralPermitInCallCount).put("voipOverlayPresent", this.voipOverlayPresent).put("bbkcoreWhitelistBytes", this.bbkcoreWhitelistBytes).put("bbkcoreFeatureBytes", this.bbkcoreFeatureBytes).put("mtkVoipApplicable", this.mtkVoipApplicable);
        Object obj2 = this.telecomVideoSpeakerPropPersisted;
        if (obj2 == null) {
            obj2 = JSONObject.NULL;
        }
        String string = jSONObjectPut2.put("telecomVideoSpeakerPropPersisted", obj2).put("warnings", new JSONArray((Collection) this.warnings)).put("error", this.error).put("isOptimized", isOptimized()).put("allPassed", getAllPassed()).toString();
        string.getClass();
        return string;
    }

    public final String toString() {
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("VivoZaloAudioFixResult(action=", this.action, ", product=", this.product, ", voipPatchedIds=");
        sbM3m.append(this.voipPatchedIds);
        sbM3m.append(", halReloadObserved=");
        sbM3m.append(this.halReloadObserved);
        sbM3m.append(", whitelistContainsZalo=");
        sbM3m.append(this.whitelistContainsZalo);
        sbM3m.append(", whitelistCount=");
        sbM3m.append(this.whitelistCount);
        sbM3m.append(", pommodeZaloMs=");
        sbM3m.append(this.pommodeZaloMs);
        sbM3m.append(", collateralPermitInCallCount=");
        sbM3m.append(this.collateralPermitInCallCount);
        sbM3m.append(", voipOverlayPresent=");
        sbM3m.append(this.voipOverlayPresent);
        sbM3m.append(", bbkcoreWhitelistBytes=");
        sbM3m.append(this.bbkcoreWhitelistBytes);
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, ", bbkcoreFeatureBytes=", this.bbkcoreFeatureBytes, ", warnings=");
        sbM3m.append(this.warnings);
        sbM3m.append(", error=");
        sbM3m.append(this.error);
        sbM3m.append(", mtkVoipApplicable=");
        sbM3m.append(this.mtkVoipApplicable);
        sbM3m.append(", telecomVideoSpeakerPropPersisted=");
        sbM3m.append(this.telecomVideoSpeakerPropPersisted);
        sbM3m.append(")");
        return sbM3m.toString();
    }
}
