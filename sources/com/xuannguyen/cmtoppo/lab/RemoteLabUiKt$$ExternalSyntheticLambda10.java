package com.xuannguyen.cmtoppo.lab;

import android.content.Context;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeElement;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TooltipKt$$ExternalSyntheticLambda1;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.Recomposer$$ExternalSyntheticLambda6;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayout$1;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.platform.TestTagKt;
import com.xuannguyen.cmtoppo.MainViewModel$$ExternalSyntheticLambda25;
import com.xuannguyen.cmtoppo.core.JobStore$$ExternalSyntheticLambda2;
import com.xuannguyen.cmtoppo.ui.WorkflowState;
import com.xuannguyen.cmtoppo.ui.WorkflowUiKt$$ExternalSyntheticLambda148;
import com.xuannguyen.cmtoppo.ui.WorkflowUiKt$$ExternalSyntheticLambda94;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import com.xuannguyen.cmtoppo.ui.theme.ShapeKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RemoteLabUiKt$$ExternalSyntheticLambda10 implements Function3 {
    public /* synthetic */ RemoteLabState f$0;
    public /* synthetic */ MutableState f$1;
    public /* synthetic */ Function3 f$10;
    public /* synthetic */ Integer f$11;
    public /* synthetic */ MutableState f$12;
    public /* synthetic */ MutableState f$13;
    public /* synthetic */ HapticFeedback f$14;
    public /* synthetic */ SoftwareKeyboardController f$15;
    public /* synthetic */ MutableState f$16;
    public /* synthetic */ String f$17;
    public /* synthetic */ MutableState f$18;
    public /* synthetic */ MutableState f$19;
    public /* synthetic */ Context f$2;
    public /* synthetic */ MutableState f$20;
    public /* synthetic */ MutableState f$21;
    public /* synthetic */ MutableState f$22;
    public /* synthetic */ MutableState f$23;
    public /* synthetic */ MutableState f$24;
    public /* synthetic */ MutableState f$25;
    public /* synthetic */ MutableState f$26;
    public /* synthetic */ MutableState f$27;
    public /* synthetic */ MutableState f$28;
    public /* synthetic */ MutableState f$29;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ MutableState f$30;
    public /* synthetic */ MutableState f$31;
    public /* synthetic */ ParcelableSnapshotMutableIntState f$32;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ String f$5;
    public /* synthetic */ WorkflowState f$6;
    public /* synthetic */ boolean f$7;
    public /* synthetic */ ManagedActivityResultLauncher f$8;
    public /* synthetic */ Function1 f$9;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MutableState mutableState;
        Object obj4;
        Object obj5;
        Object obj6;
        boolean z;
        MutableState mutableState2;
        MutableState mutableState3;
        Object obj7;
        ComposerImpl composerImpl;
        Object obj8;
        RemoteLabState remoteLabState = this.f$0;
        MutableState mutableState4 = this.f$1;
        Context context = this.f$2;
        boolean z2 = this.f$3;
        boolean z3 = this.f$4;
        String str = this.f$5;
        WorkflowState workflowState = this.f$6;
        boolean z4 = this.f$7;
        ManagedActivityResultLauncher managedActivityResultLauncher = this.f$8;
        Function1 function1 = this.f$9;
        Function3 function3 = this.f$10;
        Integer num = this.f$11;
        MutableState mutableState5 = this.f$12;
        MutableState mutableState6 = this.f$13;
        HapticFeedback hapticFeedback = this.f$14;
        SoftwareKeyboardController softwareKeyboardController = this.f$15;
        MutableState mutableState7 = this.f$16;
        String str2 = this.f$17;
        MutableState mutableState8 = this.f$18;
        MutableState mutableState9 = this.f$19;
        MutableState mutableState10 = this.f$20;
        MutableState mutableState11 = this.f$21;
        MutableState mutableState12 = this.f$22;
        MutableState mutableState13 = this.f$23;
        MutableState mutableState14 = this.f$24;
        MutableState mutableState15 = this.f$25;
        MutableState mutableState16 = this.f$26;
        MutableState mutableState17 = this.f$27;
        MutableState mutableState18 = this.f$28;
        MutableState mutableState19 = this.f$29;
        MutableState mutableState20 = this.f$30;
        MutableState mutableState21 = this.f$31;
        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = this.f$32;
        PaddingValues paddingValues = (PaddingValues) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        paddingValues.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((ComposerImpl) composer).changed(paddingValues) ? 4 : 2;
        }
        ComposerImpl composerImpl2 = (ComposerImpl) composer;
        if (composerImpl2.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
            FillElement fillElement = SizeKt.FillWholeMaxSize;
            Modifier modifierConsumeWindowInsets = OffsetKt.consumeWindowInsets(OffsetKt.padding(fillElement, paddingValues), paddingValues);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopCenter, false);
            int iHashCode = Long.hashCode(composerImpl2.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl2.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl2, modifierConsumeWindowInsets);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
            composerImpl2.startReusableNode();
            if (composerImpl2.inserting) {
                composerImpl2.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl2.useNode();
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
            Updater.m259setimpl(composerImpl2, measurePolicyMaybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$2 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope, composeUiNode$Companion$SetModifier$2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$3 = ComposeUiNode.Companion.SetCompositeKeyHash;
            Updater.m257initimpl(composerImpl2, numValueOf, composeUiNode$Companion$SetModifier$3);
            OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$1 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
            Updater.m258reconcileimpl(composerImpl2, ownerSnapshotObserver$onCommitAffectingLayout$1);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$4 = ComposeUiNode.Companion.SetModifier;
            Updater.m259setimpl(composerImpl2, modifierMaterializeModifier, composeUiNode$Companion$SetModifier$4);
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(ImageKt.scroll$default(companion.then(new SizeElement((1 & 1) != 0 ? Float.NaN : 48.0f, 0.0f, (1 & 2) != 0 ? Float.NaN : 640.0f, 0.0f, 10)).then(fillElement), ImageKt.rememberScrollState(composerImpl2), true), 16.0f, 12.0f);
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(12.0f), Alignment.Companion.Start, composerImpl2, 6);
            int iHashCode2 = Long.hashCode(composerImpl2.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl2.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl2, modifierM119paddingVpY3zN4);
            composerImpl2.startReusableNode();
            if (composerImpl2.inserting) {
                composerImpl2.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl2.useNode();
            }
            Updater.m259setimpl(composerImpl2, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, composeUiNode$Companion$SetModifier$2);
            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode2, composerImpl2, composeUiNode$Companion$SetModifier$3, composerImpl2, ownerSnapshotObserver$onCommitAffectingLayout$1);
            Updater.m259setimpl(composerImpl2, modifierMaterializeModifier2, composeUiNode$Companion$SetModifier$4);
            boolean active = remoteLabState.getActive();
            byte b = 10;
            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
            if (active) {
                composerImpl2.startReplaceGroup(793739122);
                boolean zBooleanValue = ((Boolean) mutableState4.getValue()).booleanValue();
                boolean zChanged = composerImpl2.changed(mutableState4);
                Object objRememberedValue = composerImpl2.rememberedValue();
                if (zChanged || objRememberedValue == neverEqualPolicy) {
                    obj8 = objRememberedValue;
                    TooltipKt$$ExternalSyntheticLambda1 tooltipKt$$ExternalSyntheticLambda1 = new TooltipKt$$ExternalSyntheticLambda1(b);
                    tooltipKt$$ExternalSyntheticLambda1.f$0 = mutableState4;
                    VarHandle.storeStoreFence();
                    composerImpl2.updateRememberedValue(tooltipKt$$ExternalSyntheticLambda1);
                    obj8 = tooltipKt$$ExternalSyntheticLambda1;
                }
                Function0 function0 = (Function0) obj8;
                boolean zChangedInstance = composerImpl2.changedInstance(remoteLabState) | composerImpl2.changedInstance(context);
                Object objRememberedValue2 = composerImpl2.rememberedValue();
                Object obj9 = objRememberedValue2;
                if (zChangedInstance || objRememberedValue2 == neverEqualPolicy) {
                    Recomposer$$ExternalSyntheticLambda6 recomposer$$ExternalSyntheticLambda6 = new Recomposer$$ExternalSyntheticLambda6((byte) 29);
                    recomposer$$ExternalSyntheticLambda6.f$0 = remoteLabState;
                    recomposer$$ExternalSyntheticLambda6.f$1 = context;
                    VarHandle.storeStoreFence();
                    composerImpl2.updateRememberedValue(recomposer$$ExternalSyntheticLambda6);
                    obj9 = recomposer$$ExternalSyntheticLambda6;
                }
                RemoteLabUiKt.ActiveSupportBody(remoteLabState, zBooleanValue, function0, (Function0) obj9, composerImpl2, 8);
                ComposerImpl composerImpl3 = composerImpl2;
                composerImpl3.end(false);
                z = true;
                composerImpl = composerImpl3;
            } else {
                byte b2 = 1;
                if (z2) {
                    composerImpl2.startReplaceGroup(796549334);
                    String str3 = (String) mutableState5.getValue();
                    boolean zBooleanValue2 = ((Boolean) mutableState18.getValue()).booleanValue();
                    String str4 = (String) mutableState19.getValue();
                    boolean zBooleanValue3 = ((Boolean) mutableState8.getValue()).booleanValue();
                    boolean zBooleanValue4 = ((Boolean) mutableState20.getValue()).booleanValue();
                    boolean zBooleanValue5 = ((Boolean) mutableState21.getValue()).booleanValue();
                    boolean zBooleanValue6 = ((Boolean) mutableState10.getValue()).booleanValue();
                    String str5 = (String) mutableState7.getValue();
                    boolean zChanged2 = composerImpl2.changed(mutableState5) | composerImpl2.changed(mutableState6);
                    Object objRememberedValue3 = composerImpl2.rememberedValue();
                    if (zChanged2 || objRememberedValue3 == neverEqualPolicy) {
                        WorkflowUiKt$$ExternalSyntheticLambda148 workflowUiKt$$ExternalSyntheticLambda148 = new WorkflowUiKt$$ExternalSyntheticLambda148((byte) 7);
                        workflowUiKt$$ExternalSyntheticLambda148.f$0 = mutableState5;
                        workflowUiKt$$ExternalSyntheticLambda148.f$2 = mutableState6;
                        mutableState = mutableState18;
                        workflowUiKt$$ExternalSyntheticLambda148.f$1 = mutableState;
                        VarHandle.storeStoreFence();
                        composerImpl2.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda148);
                        obj4 = workflowUiKt$$ExternalSyntheticLambda148;
                    } else {
                        mutableState = mutableState18;
                        obj4 = objRememberedValue3;
                    }
                    Function2 function2 = (Function2) obj4;
                    boolean zChangedInstance2 = composerImpl2.changedInstance(context) | composerImpl2.changed(mutableState6) | composerImpl2.changed(mutableState5) | composerImpl2.changedInstance(hapticFeedback);
                    Object objRememberedValue4 = composerImpl2.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue4 == neverEqualPolicy) {
                        MainViewModel$$ExternalSyntheticLambda25 mainViewModel$$ExternalSyntheticLambda25 = new MainViewModel$$ExternalSyntheticLambda25((byte) 2);
                        mainViewModel$$ExternalSyntheticLambda25.f$0 = hapticFeedback;
                        mainViewModel$$ExternalSyntheticLambda25.f$1 = context;
                        mainViewModel$$ExternalSyntheticLambda25.f$2 = mutableState19;
                        mainViewModel$$ExternalSyntheticLambda25.f$3 = mutableState6;
                        mainViewModel$$ExternalSyntheticLambda25.f$4 = mutableState5;
                        mainViewModel$$ExternalSyntheticLambda25.f$5 = mutableState;
                        VarHandle.storeStoreFence();
                        composerImpl2.updateRememberedValue(mainViewModel$$ExternalSyntheticLambda25);
                        obj5 = mainViewModel$$ExternalSyntheticLambda25;
                    } else {
                        obj5 = objRememberedValue4;
                    }
                    Function0 function4 = (Function0) obj5;
                    boolean zChanged3 = composerImpl2.changed(mutableState6) | composerImpl2.changed(mutableState5);
                    Object objRememberedValue5 = composerImpl2.rememberedValue();
                    Object obj10 = objRememberedValue5;
                    if (zChanged3 || objRememberedValue5 == neverEqualPolicy) {
                        JobStore$$ExternalSyntheticLambda2 jobStore$$ExternalSyntheticLambda2 = new JobStore$$ExternalSyntheticLambda2((byte) 19);
                        jobStore$$ExternalSyntheticLambda2.f$0 = mutableState6;
                        jobStore$$ExternalSyntheticLambda2.f$1 = mutableState5;
                        jobStore$$ExternalSyntheticLambda2.f$2 = mutableState;
                        VarHandle.storeStoreFence();
                        composerImpl2.updateRememberedValue(jobStore$$ExternalSyntheticLambda2);
                        obj10 = jobStore$$ExternalSyntheticLambda2;
                    }
                    Function0 function5 = (Function0) obj10;
                    boolean zChanged4 = composerImpl2.changed(str) | composerImpl2.changedInstance(context) | composerImpl2.changedInstance(managedActivityResultLauncher) | composerImpl2.changed(softwareKeyboardController) | composerImpl2.changed(mutableState6) | composerImpl2.changed(mutableState7) | composerImpl2.changed(num) | composerImpl2.changed(str2) | composerImpl2.changed(mutableState8);
                    Object objRememberedValue6 = composerImpl2.rememberedValue();
                    if (zChanged4 || objRememberedValue6 == neverEqualPolicy) {
                        RemoteLabUiKt$$ExternalSyntheticLambda27 remoteLabUiKt$$ExternalSyntheticLambda27 = new RemoteLabUiKt$$ExternalSyntheticLambda27((byte) 1);
                        remoteLabUiKt$$ExternalSyntheticLambda27.f$0 = str;
                        remoteLabUiKt$$ExternalSyntheticLambda27.f$1 = context;
                        remoteLabUiKt$$ExternalSyntheticLambda27.f$2 = softwareKeyboardController;
                        remoteLabUiKt$$ExternalSyntheticLambda27.f$3 = num;
                        remoteLabUiKt$$ExternalSyntheticLambda27.f$4 = str2;
                        remoteLabUiKt$$ExternalSyntheticLambda27.f$5 = managedActivityResultLauncher;
                        remoteLabUiKt$$ExternalSyntheticLambda27.f$6 = mutableState11;
                        remoteLabUiKt$$ExternalSyntheticLambda27.f$7 = mutableState16;
                        remoteLabUiKt$$ExternalSyntheticLambda27.f$8 = mutableState6;
                        remoteLabUiKt$$ExternalSyntheticLambda27.f$9 = mutableState7;
                        remoteLabUiKt$$ExternalSyntheticLambda27.f$10 = mutableState8;
                        VarHandle.storeStoreFence();
                        composerImpl2.updateRememberedValue(remoteLabUiKt$$ExternalSyntheticLambda27);
                        obj6 = remoteLabUiKt$$ExternalSyntheticLambda27;
                    } else {
                        obj6 = objRememberedValue6;
                    }
                    Function0 function6 = (Function0) obj6;
                    boolean zChanged5 = composerImpl2.changed(mutableState9);
                    Object objRememberedValue7 = composerImpl2.rememberedValue();
                    byte b3 = 11;
                    Object obj11 = objRememberedValue7;
                    if (zChanged5 || objRememberedValue7 == neverEqualPolicy) {
                        TooltipKt$$ExternalSyntheticLambda1 tooltipKt$$ExternalSyntheticLambda2 = new TooltipKt$$ExternalSyntheticLambda1(b3);
                        tooltipKt$$ExternalSyntheticLambda2.f$0 = mutableState9;
                        VarHandle.storeStoreFence();
                        composerImpl2.updateRememberedValue(tooltipKt$$ExternalSyntheticLambda2);
                        obj11 = tooltipKt$$ExternalSyntheticLambda2;
                    }
                    Function0 function7 = (Function0) obj11;
                    boolean zChanged6 = composerImpl2.changed(mutableState8);
                    Object objRememberedValue8 = composerImpl2.rememberedValue();
                    Object obj12 = objRememberedValue8;
                    if (zChanged6 || objRememberedValue8 == neverEqualPolicy) {
                        WorkflowUiKt$$ExternalSyntheticLambda94 workflowUiKt$$ExternalSyntheticLambda94 = new WorkflowUiKt$$ExternalSyntheticLambda94((byte) 10);
                        workflowUiKt$$ExternalSyntheticLambda94.f$0 = mutableState8;
                        VarHandle.storeStoreFence();
                        composerImpl2.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda94);
                        obj12 = workflowUiKt$$ExternalSyntheticLambda94;
                    }
                    Function1 function8 = (Function1) obj12;
                    boolean zChanged7 = composerImpl2.changed(mutableState10);
                    Object objRememberedValue9 = composerImpl2.rememberedValue();
                    Object obj13 = objRememberedValue9;
                    if (zChanged7 || objRememberedValue9 == neverEqualPolicy) {
                        TooltipKt$$ExternalSyntheticLambda1 tooltipKt$$ExternalSyntheticLambda3 = new TooltipKt$$ExternalSyntheticLambda1((byte) 12);
                        tooltipKt$$ExternalSyntheticLambda3.f$0 = mutableState10;
                        VarHandle.storeStoreFence();
                        composerImpl2.updateRememberedValue(tooltipKt$$ExternalSyntheticLambda3);
                        obj13 = tooltipKt$$ExternalSyntheticLambda3;
                    }
                    Function0 function9 = (Function0) obj13;
                    boolean zChanged8 = composerImpl2.changed(mutableState7);
                    Object objRememberedValue10 = composerImpl2.rememberedValue();
                    Object obj14 = objRememberedValue10;
                    if (zChanged8 || objRememberedValue10 == neverEqualPolicy) {
                        WorkflowUiKt$$ExternalSyntheticLambda94 workflowUiKt$$ExternalSyntheticLambda95 = new WorkflowUiKt$$ExternalSyntheticLambda94((byte) 11);
                        workflowUiKt$$ExternalSyntheticLambda95.f$0 = mutableState7;
                        VarHandle.storeStoreFence();
                        composerImpl2.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda95);
                        obj14 = workflowUiKt$$ExternalSyntheticLambda95;
                    }
                    Function1 function10 = (Function1) obj14;
                    boolean zChanged9 = composerImpl2.changed(function1);
                    Object objRememberedValue11 = composerImpl2.rememberedValue();
                    Object obj15 = objRememberedValue11;
                    if (zChanged9 || objRememberedValue11 == neverEqualPolicy) {
                        Recomposer$$ExternalSyntheticLambda6 recomposer$$ExternalSyntheticLambda7 = new Recomposer$$ExternalSyntheticLambda6((byte) 28);
                        recomposer$$ExternalSyntheticLambda7.f$0 = function1;
                        recomposer$$ExternalSyntheticLambda7.f$1 = parcelableSnapshotMutableIntState;
                        VarHandle.storeStoreFence();
                        composerImpl2.updateRememberedValue(recomposer$$ExternalSyntheticLambda7);
                        obj15 = recomposer$$ExternalSyntheticLambda7;
                    }
                    RemoteLabUiKt.Step2CodeBody(str3, zBooleanValue2, str4, zBooleanValue3, zBooleanValue4, zBooleanValue5, zBooleanValue6, str5, num, function2, function4, function5, function6, function7, function8, function9, function10, (Function0) obj15, composerImpl2, 0);
                    ComposerImpl composerImpl4 = composerImpl2;
                    composerImpl4.end(false);
                    z = true;
                    composerImpl = composerImpl4;
                } else {
                    composerImpl2.startReplaceGroup(794518555);
                    if (!z3 || str == null) {
                        composerImpl2.startReplaceGroup(767868506);
                    } else {
                        composerImpl2.startReplaceGroup(794558297);
                        Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth(companion, 1.0f), "remote_lab_guided_invite_banner");
                        RoundedCornerShape roundedCornerShape = ShapeKt.ControlShape;
                        long j = ColorKt.BrandContainer;
                        long j2 = ColorKt.Brand;
                        SurfaceKt.m242SurfaceT9BRK9s(modifierTestTag, roundedCornerShape, j, 0L, 0.0f, ImageKt.m36BorderStrokecXLIe8U(1.0f, androidx.compose.ui.graphics.ColorKt.Color(Color.m352getRedimpl(j2), Color.m351getGreenimpl(j2), Color.m349getBlueimpl(j2), 0.32f, Color.m350getColorSpaceimpl(j2))), RemoteLabUiKt.lambda$750774577, composerImpl2, 12583302, 56);
                    }
                    composerImpl2.end(false);
                    boolean zBooleanValue7 = ((Boolean) mutableState11.getValue()).booleanValue();
                    boolean zBooleanValue8 = ((Boolean) mutableState12.getValue()).booleanValue();
                    boolean zBooleanValue9 = ((Boolean) mutableState13.getValue()).booleanValue();
                    String str6 = (String) mutableState14.getValue();
                    boolean zBooleanValue10 = ((Boolean) mutableState15.getValue()).booleanValue();
                    boolean zChangedInstance3 = composerImpl2.changedInstance(context) | composerImpl2.changedInstance(managedActivityResultLauncher);
                    Object objRememberedValue12 = composerImpl2.rememberedValue();
                    if (zChangedInstance3 || objRememberedValue12 == neverEqualPolicy) {
                        RemoteLabUiKt$$ExternalSyntheticLambda23 remoteLabUiKt$$ExternalSyntheticLambda23 = new RemoteLabUiKt$$ExternalSyntheticLambda23(b2);
                        remoteLabUiKt$$ExternalSyntheticLambda23.f$0 = context;
                        remoteLabUiKt$$ExternalSyntheticLambda23.f$1 = managedActivityResultLauncher;
                        mutableState2 = mutableState11;
                        remoteLabUiKt$$ExternalSyntheticLambda23.f$2 = mutableState2;
                        mutableState3 = mutableState16;
                        remoteLabUiKt$$ExternalSyntheticLambda23.f$3 = mutableState3;
                        VarHandle.storeStoreFence();
                        composerImpl2.updateRememberedValue(remoteLabUiKt$$ExternalSyntheticLambda23);
                        obj7 = remoteLabUiKt$$ExternalSyntheticLambda23;
                    } else {
                        mutableState3 = mutableState16;
                        mutableState2 = mutableState11;
                        obj7 = objRememberedValue12;
                    }
                    Function0 function11 = (Function0) obj7;
                    boolean zChangedInstance4 = composerImpl2.changedInstance(context) | composerImpl2.changedInstance(managedActivityResultLauncher) | composerImpl2.changed(function1);
                    Object objRememberedValue13 = composerImpl2.rememberedValue();
                    Object obj16 = objRememberedValue13;
                    if (zChangedInstance4 || objRememberedValue13 == neverEqualPolicy) {
                        RemoteLabUiKt$$ExternalSyntheticLambda24 remoteLabUiKt$$ExternalSyntheticLambda24 = new RemoteLabUiKt$$ExternalSyntheticLambda24(b2);
                        remoteLabUiKt$$ExternalSyntheticLambda24.f$0 = context;
                        remoteLabUiKt$$ExternalSyntheticLambda24.f$1 = function1;
                        remoteLabUiKt$$ExternalSyntheticLambda24.f$2 = mutableState17;
                        remoteLabUiKt$$ExternalSyntheticLambda24.f$3 = managedActivityResultLauncher;
                        remoteLabUiKt$$ExternalSyntheticLambda24.f$4 = mutableState2;
                        remoteLabUiKt$$ExternalSyntheticLambda24.f$5 = mutableState3;
                        VarHandle.storeStoreFence();
                        composerImpl2.updateRememberedValue(remoteLabUiKt$$ExternalSyntheticLambda24);
                        obj16 = remoteLabUiKt$$ExternalSyntheticLambda24;
                    }
                    Function0 function12 = (Function0) obj16;
                    boolean zChangedInstance5 = composerImpl2.changedInstance(context);
                    Object objRememberedValue14 = composerImpl2.rememberedValue();
                    Object obj17 = objRememberedValue14;
                    if (zChangedInstance5 || objRememberedValue14 == neverEqualPolicy) {
                        RemoteLabUiKt$$ExternalSyntheticLambda2 remoteLabUiKt$$ExternalSyntheticLambda2 = new RemoteLabUiKt$$ExternalSyntheticLambda2((byte) 3);
                        remoteLabUiKt$$ExternalSyntheticLambda2.f$0 = context;
                        VarHandle.storeStoreFence();
                        composerImpl2.updateRememberedValue(remoteLabUiKt$$ExternalSyntheticLambda2);
                        obj17 = remoteLabUiKt$$ExternalSyntheticLambda2;
                    }
                    Function0 function13 = (Function0) obj17;
                    boolean zChanged10 = composerImpl2.changed(function1);
                    Object objRememberedValue15 = composerImpl2.rememberedValue();
                    Object obj18 = objRememberedValue15;
                    if (zChanged10 || objRememberedValue15 == neverEqualPolicy) {
                        RemoteLabUiKt$$ExternalSyntheticLambda22 remoteLabUiKt$$ExternalSyntheticLambda22 = new RemoteLabUiKt$$ExternalSyntheticLambda22((byte) 3);
                        remoteLabUiKt$$ExternalSyntheticLambda22.f$0 = function1;
                        VarHandle.storeStoreFence();
                        composerImpl2.updateRememberedValue(remoteLabUiKt$$ExternalSyntheticLambda22);
                        obj18 = remoteLabUiKt$$ExternalSyntheticLambda22;
                    }
                    RemoteLabUiKt.Step1ConnectBody(workflowState, zBooleanValue7, zBooleanValue8, zBooleanValue9, z4, str6, zBooleanValue10, function11, function12, function13, (Function0) obj18, function3, function1, composerImpl2, 0);
                    composerImpl2.end(false);
                    z = true;
                    composerImpl = composerImpl2;
                }
            }
            composerImpl.end(z);
            composerImpl.end(z);
        } else {
            composerImpl2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
