package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class GeneratedVivoRfUpgradePolicy {
    public final boolean b28Integrated3Ca;
    public final boolean detectBomXml;
    public final String mode;
    public final String modelCode;
    public final GeneratedVivoRfRestoreVerifyBands restoreVerifyBands;
    public final GeneratedVivoRfStockRestoreMasks stockRestoreMasks;
    public final boolean supportsB28Toggle;

    public GeneratedVivoRfUpgradePolicy(String str, String str2, boolean z, boolean z2, boolean z3, GeneratedVivoRfStockRestoreMasks generatedVivoRfStockRestoreMasks, GeneratedVivoRfRestoreVerifyBands generatedVivoRfRestoreVerifyBands) {
        this.modelCode = str;
        this.mode = str2;
        this.supportsB28Toggle = z;
        this.b28Integrated3Ca = z2;
        this.detectBomXml = z3;
        this.stockRestoreMasks = generatedVivoRfStockRestoreMasks;
        this.restoreVerifyBands = generatedVivoRfRestoreVerifyBands;
    }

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
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GeneratedVivoRfUpgradePolicy)) {
            return false;
        }
        GeneratedVivoRfUpgradePolicy generatedVivoRfUpgradePolicy = (GeneratedVivoRfUpgradePolicy) obj;
        if (!this.modelCode.equals(generatedVivoRfUpgradePolicy.modelCode) || !this.mode.equals(generatedVivoRfUpgradePolicy.mode) || this.supportsB28Toggle != generatedVivoRfUpgradePolicy.supportsB28Toggle || this.b28Integrated3Ca != generatedVivoRfUpgradePolicy.b28Integrated3Ca) {
            return false;
        }
        EmptyList emptyList = EmptyList.INSTANCE;
        return emptyList.equals(emptyList) && emptyList.equals(emptyList) && emptyList.equals(emptyList) && emptyList.equals(emptyList) && this.detectBomXml == generatedVivoRfUpgradePolicy.detectBomXml && Intrinsics.areEqual(this.stockRestoreMasks, generatedVivoRfUpgradePolicy.stockRestoreMasks) && this.restoreVerifyBands.equals(generatedVivoRfUpgradePolicy.restoreVerifyBands);
    }

    public final int hashCode() {
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((((((((((Boolean.hashCode(this.b28Integrated3Ca) + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((((this.mode.hashCode() + (this.modelCode.hashCode() * 31)) * 31) + 40775650) * 31, 31, true), 31, this.supportsB28Toggle)) * 31) + 1) * 31) + 1) * 31) + 1) * 31) + 1) * 31, 31, false), 31, this.detectBomXml);
        GeneratedVivoRfStockRestoreMasks generatedVivoRfStockRestoreMasks = this.stockRestoreMasks;
        return this.restoreVerifyBands.hashCode() + ((iM + (generatedVivoRfStockRestoreMasks != null ? generatedVivoRfStockRestoreMasks.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("GeneratedVivoRfUpgradePolicy(modelCode=", this.modelCode, ", mode=", this.mode, ", phase1Mode=hygiene_only, standaloneEnabled=true, supportsB28Toggle=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, this.supportsB28Toggle, ", b28Integrated3Ca=", this.b28Integrated3Ca, ", umtsDisableBands=");
        EmptyList emptyList = EmptyList.INSTANCE;
        sbM3m.append(emptyList);
        sbM3m.append(", disableLteBands=");
        sbM3m.append(emptyList);
        sbM3m.append(", disableNrSaBands=");
        sbM3m.append(emptyList);
        sbM3m.append(", disableNrEndcBands=");
        sbM3m.append(emptyList);
        sbM3m.append(", lockLteTasAnt0=false, detectBomXml=");
        sbM3m.append(this.detectBomXml);
        sbM3m.append(", stockRestoreMasks=");
        sbM3m.append(this.stockRestoreMasks);
        sbM3m.append(", restoreVerifyBands=");
        sbM3m.append(this.restoreVerifyBands);
        sbM3m.append(")");
        return sbM3m.toString();
    }
}
