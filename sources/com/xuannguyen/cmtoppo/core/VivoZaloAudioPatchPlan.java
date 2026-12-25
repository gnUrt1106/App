package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.List;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoZaloAudioPatchPlan {
    public boolean hadOriginalLocalProp;
    public boolean mtkVoipApplicable;
    public String patchedFeatureConfigXml;
    public String patchedLocalProp;
    public List patchedVoipParamIds;
    public String patchedVoipXml;
    public String patchedWhitelistXml;
    public String product;
    public String revertedLocalProp;
    public String speechDlGain;
    public String stockFeatureConfigXml;
    public String stockVoipXml;
    public String stockWhitelistXml;
    public ArrayList warnings;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoZaloAudioPatchPlan)) {
            return false;
        }
        VivoZaloAudioPatchPlan vivoZaloAudioPatchPlan = (VivoZaloAudioPatchPlan) obj;
        return this.product.equals(vivoZaloAudioPatchPlan.product) && this.speechDlGain.equals(vivoZaloAudioPatchPlan.speechDlGain) && this.patchedVoipParamIds.equals(vivoZaloAudioPatchPlan.patchedVoipParamIds) && this.patchedVoipXml.equals(vivoZaloAudioPatchPlan.patchedVoipXml) && this.stockVoipXml.equals(vivoZaloAudioPatchPlan.stockVoipXml) && this.patchedWhitelistXml.equals(vivoZaloAudioPatchPlan.patchedWhitelistXml) && this.stockWhitelistXml.equals(vivoZaloAudioPatchPlan.stockWhitelistXml) && this.patchedFeatureConfigXml.equals(vivoZaloAudioPatchPlan.patchedFeatureConfigXml) && this.stockFeatureConfigXml.equals(vivoZaloAudioPatchPlan.stockFeatureConfigXml) && this.warnings.equals(vivoZaloAudioPatchPlan.warnings) && this.mtkVoipApplicable == vivoZaloAudioPatchPlan.mtkVoipApplicable && this.patchedLocalProp.equals(vivoZaloAudioPatchPlan.patchedLocalProp) && this.revertedLocalProp.equals(vivoZaloAudioPatchPlan.revertedLocalProp) && this.hadOriginalLocalProp == vivoZaloAudioPatchPlan.hadOriginalLocalProp;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.hadOriginalLocalProp) + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((this.warnings.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.patchedVoipParamIds, ObjectListKt$$ExternalSyntheticOutline0.m(this.product.hashCode() * 31, 31, this.speechDlGain), 31), 31, this.patchedVoipXml), 31, this.stockVoipXml), 31, this.patchedWhitelistXml), 31, this.stockWhitelistXml), 31, this.patchedFeatureConfigXml), 31, this.stockFeatureConfigXml)) * 31, 31, this.mtkVoipApplicable), 31, this.patchedLocalProp), 31, this.revertedLocalProp);
    }

    public final String toString() {
        String str = this.product;
        String str2 = this.speechDlGain;
        List list = this.patchedVoipParamIds;
        String str3 = this.patchedVoipXml;
        String str4 = this.stockVoipXml;
        String str5 = this.patchedWhitelistXml;
        String str6 = this.stockWhitelistXml;
        String str7 = this.patchedFeatureConfigXml;
        String str8 = this.stockFeatureConfigXml;
        ArrayList arrayList = this.warnings;
        boolean z = this.mtkVoipApplicable;
        String str9 = this.patchedLocalProp;
        String str10 = this.revertedLocalProp;
        boolean z2 = this.hadOriginalLocalProp;
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("VivoZaloAudioPatchPlan(product=", str, ", speechDlGain=", str2, ", patchedVoipParamIds=");
        sbM3m.append(list);
        sbM3m.append(", patchedVoipXml=");
        sbM3m.append(str3);
        sbM3m.append(", stockVoipXml=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, str4, ", patchedWhitelistXml=", str5, ", stockWhitelistXml=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, str6, ", patchedFeatureConfigXml=", str7, ", stockFeatureConfigXml=");
        sbM3m.append(str8);
        sbM3m.append(", warnings=");
        sbM3m.append(arrayList);
        sbM3m.append(", mtkVoipApplicable=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, z, ", patchedLocalProp=", str9, ", revertedLocalProp=");
        sbM3m.append(str10);
        sbM3m.append(", hadOriginalLocalProp=");
        sbM3m.append(z2);
        sbM3m.append(")");
        return sbM3m.toString();
    }
}
