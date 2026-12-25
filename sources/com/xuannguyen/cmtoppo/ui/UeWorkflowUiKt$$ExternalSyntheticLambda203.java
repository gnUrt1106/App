package com.xuannguyen.cmtoppo.ui;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.collection.internal.LruHashMap;
import androidx.compose.foundation.lazy.LazyListMeasuredItem;
import androidx.compose.material3.SheetState;
import androidx.compose.material3.SheetValue;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.emoji2.text.EmojiProcessor;
import androidx.lifecycle.LifecycleOwner;
import com.xuannguyen.cmtoppo.MainActivityKt$App$lambda$33$lambda$32$$inlined$onDispose$1;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda203 implements Function1 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ Object f$3;

    public /* synthetic */ UeWorkflowUiKt$$ExternalSyntheticLambda203(LifecycleOwner lifecycleOwner, boolean z, MutableState mutableState, MutableState mutableState2) {
        this.$r8$classId = (byte) 0;
        this.f$0 = lifecycleOwner;
        this.f$1 = z;
        this.f$2 = mutableState;
        this.f$3 = mutableState2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                LifecycleOwner lifecycleOwner = (LifecycleOwner) this.f$0;
                boolean z = this.f$1;
                MutableState mutableState = (MutableState) this.f$2;
                MutableState mutableState2 = (MutableState) this.f$3;
                ((DisposableEffectScope) obj).getClass();
                UeWorkflowUiKt$$ExternalSyntheticLambda288 ueWorkflowUiKt$$ExternalSyntheticLambda288 = new UeWorkflowUiKt$$ExternalSyntheticLambda288();
                ueWorkflowUiKt$$ExternalSyntheticLambda288.f$0 = z;
                ueWorkflowUiKt$$ExternalSyntheticLambda288.f$1 = mutableState;
                ueWorkflowUiKt$$ExternalSyntheticLambda288.f$2 = mutableState2;
                VarHandle.storeStoreFence();
                lifecycleOwner.getLifecycle().addObserver(ueWorkflowUiKt$$ExternalSyntheticLambda288);
                MainActivityKt$App$lambda$33$lambda$32$$inlined$onDispose$1 mainActivityKt$App$lambda$33$lambda$32$$inlined$onDispose$1 = new MainActivityKt$App$lambda$33$lambda$32$$inlined$onDispose$1((byte) 13);
                mainActivityKt$App$lambda$33$lambda$32$$inlined$onDispose$1.$context$inlined = lifecycleOwner;
                mainActivityKt$App$lambda$33$lambda$32$$inlined$onDispose$1.$observer$inlined = ueWorkflowUiKt$$ExternalSyntheticLambda288;
                VarHandle.storeStoreFence();
                return mainActivityKt$App$lambda$33$lambda$32$$inlined$onDispose$1;
            case 1:
                MutableState mutableState3 = (MutableState) this.f$2;
                ArrayList arrayList = (ArrayList) this.f$0;
                List list = (List) this.f$3;
                boolean z2 = this.f$1;
                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                placementScope.motionFrameOfReferencePlacement = true;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((LazyListMeasuredItem) arrayList.get(i)).place(placementScope, z2);
                }
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((LazyListMeasuredItem) list.get(i2)).place(placementScope, z2);
                }
                placementScope.motionFrameOfReferencePlacement = false;
                mutableState3.getValue();
                return unit;
            case 2:
                Function0 function0 = (Function0) this.f$0;
                boolean z3 = this.f$1;
                AndroidImageBitmap androidImageBitmap = (AndroidImageBitmap) this.f$2;
                BlendModeColorFilter blendModeColorFilter = (BlendModeColorFilter) this.f$3;
                LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) obj;
                layoutNodeDrawScope.drawContent();
                CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.canvasDrawScope;
                if (((Boolean) function0.invoke()).booleanValue()) {
                    if (z3) {
                        long jMo406getCenterF1C5BW0 = canvasDrawScope.mo406getCenterF1C5BW0();
                        EmojiProcessor emojiProcessor = canvasDrawScope.drawContext;
                        long jM644getSizeNHjbRc = emojiProcessor.m644getSizeNHjbRc();
                        emojiProcessor.getCanvas().save();
                        try {
                            ((LruHashMap) emojiProcessor.mSpanFactory).m10scale0AR0LA0(-1.0f, 1.0f, jMo406getCenterF1C5BW0);
                            DrawScope.m397drawImagegbVJVH8$default(layoutNodeDrawScope, androidImageBitmap, blendModeColorFilter);
                        } finally {
                            ObjectListKt$$ExternalSyntheticOutline0.m(emojiProcessor, jM644getSizeNHjbRc);
                        }
                    } else {
                        DrawScope.m397drawImagegbVJVH8$default(layoutNodeDrawScope, androidImageBitmap, blendModeColorFilter);
                    }
                }
                return unit;
            default:
                return new SheetState(this.f$1, (Function0) this.f$0, (Function0) this.f$2, (SheetValue) obj, (Function1) this.f$3);
        }
    }

    public /* synthetic */ UeWorkflowUiKt$$ExternalSyntheticLambda203(byte b) {
        this.$r8$classId = b;
    }
}
