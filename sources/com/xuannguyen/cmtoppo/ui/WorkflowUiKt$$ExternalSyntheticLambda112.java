package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.MutableState;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda112 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ WorkflowState f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ MutableState f$4;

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
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                WorkflowState workflowState = this.f$0;
                Function1 function1 = this.f$1;
                Function1 function2 = this.f$3;
                MutableState mutableState = this.f$4;
                boolean z = workflowState.connectionReady;
                String str = workflowState.photosAiLabelApproval;
                boolean z2 = workflowState.photosAiLabelReady;
                UiAction uiAction = UiAction.CheckPhotosAiLabel.INSTANCE;
                if (!z) {
                    mutableState.setValue(Boolean.FALSE);
                    JourneyEvent.OpenConnectionForTool openConnectionForTool = new JourneyEvent.OpenConnectionForTool();
                    openConnectionForTool.tool = uiAction;
                    openConnectionForTool.state = workflowState;
                    function1.invoke(openConnectionForTool);
                } else {
                    if (z2 && Intrinsics.areEqual(str, "ACTIVE") && !workflowState.photosAiLabelApplied) {
                        uiAction = UiAction.ApplyPhotosAiLabel.INSTANCE;
                    } else if (z2 && !ArraysKt.toSet(new String[]{"ACTIVE", "PENDING"}).contains(str)) {
                        uiAction = UiAction.RequestPhotosAiLabel.INSTANCE;
                    }
                    function2.invoke(uiAction);
                }
                break;
            default:
                WorkflowState workflowState2 = this.f$0;
                Function1 function3 = this.f$1;
                Function1 function4 = this.f$3;
                MutableState mutableState2 = this.f$4;
                boolean z3 = workflowState2.connectionReady;
                UiAction uiAction2 = UiAction.CheckTemporaryRoot.INSTANCE;
                if (!z3) {
                    mutableState2.setValue(Boolean.FALSE);
                    JourneyEvent.OpenConnectionForTool openConnectionForTool2 = new JourneyEvent.OpenConnectionForTool();
                    openConnectionForTool2.tool = uiAction2;
                    openConnectionForTool2.state = workflowState2;
                    function3.invoke(openConnectionForTool2);
                } else {
                    if (workflowState2.temporaryRootReady) {
                        uiAction2 = UiAction.CleanTemporaryRoot.INSTANCE;
                    }
                    function4.invoke(uiAction2);
                }
                break;
        }
        return unit;
    }
}
