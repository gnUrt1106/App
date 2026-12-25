package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.contextmenu.ContextMenuColors;
import androidx.compose.foundation.contextmenu.ContextMenuUiKt;
import androidx.compose.foundation.lazy.LazyListItemProviderImpl;
import androidx.compose.foundation.lazy.layout.LazyLayoutKt;
import androidx.compose.foundation.lazy.layout.LazySaveableStateHolder;
import androidx.compose.foundation.text.TextLinkScope;
import androidx.compose.foundation.text.contextmenu.internal.DefaultTextContextMenuDropdownProvider_androidKt;
import androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProvider;
import androidx.compose.foundation.text.contextmenu.provider.TextContextMenuDataProvider;
import androidx.compose.foundation.text.selection.OffsetProvider;
import androidx.compose.foundation.text.selection.SimpleLayoutKt;
import androidx.compose.material3.TooltipStateImpl;
import androidx.compose.material3.internal.LayoutUtilKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.saveable.SaveableStateHolderImpl;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.RectKt;
import com.xuannguyen.cmtoppo.Check;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda357 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ int f$3;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda357(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                WorkflowState workflowState = (WorkflowState) this.f$0;
                Check check = (Check) this.f$1;
                Function1 function1 = (Function1) this.f$2;
                int i = this.f$3;
                ((Integer) obj2).getClass();
                WorkflowUiKt.CheckRow(workflowState, check, function1, (Composer) obj, Updater.updateChangedFlags(i | 1));
                break;
            case 1:
                ContextMenuColors contextMenuColors = (ContextMenuColors) this.f$0;
                Modifier modifier = (Modifier) this.f$1;
                ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) this.f$2;
                int i2 = this.f$3;
                ((Integer) obj2).getClass();
                ContextMenuUiKt.ContextMenuColumn(contextMenuColors, modifier, composableLambdaImpl, (Composer) obj, Updater.updateChangedFlags(i2 | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                LazyLayoutKt.m145SkippableItemJVlU9Rs((LazyListItemProviderImpl) this.f$0, this.f$1, this.f$3, this.f$2, (Composer) obj, Updater.updateChangedFlags(1));
                break;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                LazySaveableStateHolder lazySaveableStateHolder = (LazySaveableStateHolder) this.f$0;
                Object obj3 = this.f$1;
                ComposableLambdaImpl composableLambdaImpl2 = (ComposableLambdaImpl) this.f$2;
                int i3 = this.f$3;
                ((Integer) obj2).getClass();
                lazySaveableStateHolder.SaveableStateProvider(obj3, composableLambdaImpl2, (Composer) obj, Updater.updateChangedFlags(i3 | 1));
                break;
            case 4:
                TextLinkScope textLinkScope = (TextLinkScope) this.f$0;
                Object[] objArr = (Object[]) this.f$1;
                Function1 function2 = (Function1) this.f$2;
                int i4 = this.f$3;
                ((Integer) obj2).getClass();
                textLinkScope.StyleAnnotation(objArr, function2, (Composer) obj, Updater.updateChangedFlags(i4 | 1));
                break;
            case 5:
                BasicTextContextMenuProvider.SessionImpl sessionImpl = (BasicTextContextMenuProvider.SessionImpl) this.f$0;
                TextContextMenuDataProvider textContextMenuDataProvider = (TextContextMenuDataProvider) this.f$1;
                Function0 function0 = (Function0) this.f$2;
                int i5 = this.f$3;
                ((Integer) obj2).getClass();
                DefaultTextContextMenuDropdownProvider_androidKt.OpenContextMenu(sessionImpl, textContextMenuDataProvider, function0, (Composer) obj, Updater.updateChangedFlags(i5 | 1));
                break;
            case 6:
                Modifier modifier2 = (Modifier) this.f$0;
                ProvidableCompositionLocal providableCompositionLocal = (ProvidableCompositionLocal) this.f$1;
                ComposableLambdaImpl composableLambdaImpl3 = (ComposableLambdaImpl) this.f$2;
                int i6 = this.f$3;
                ((Integer) obj2).getClass();
                RectKt.ProvideBasicTextContextMenu(modifier2, providableCompositionLocal, composableLambdaImpl3, (Composer) obj, Updater.updateChangedFlags(i6 | 1));
                break;
            case 7:
                OffsetProvider offsetProvider = (OffsetProvider) this.f$0;
                Alignment alignment = (Alignment) this.f$1;
                ComposableLambdaImpl composableLambdaImpl4 = (ComposableLambdaImpl) this.f$2;
                int i7 = this.f$3;
                ((Integer) obj2).getClass();
                SimpleLayoutKt.HandlePopup(offsetProvider, alignment, composableLambdaImpl4, (Composer) obj, Updater.updateChangedFlags(i7 | 1));
                break;
            case 8:
                TooltipStateImpl tooltipStateImpl = (TooltipStateImpl) this.f$0;
                MutableState mutableState = (MutableState) this.f$1;
                ComposableLambdaImpl composableLambdaImpl5 = (ComposableLambdaImpl) this.f$2;
                int i8 = this.f$3;
                ((Integer) obj2).getClass();
                LayoutUtilKt.WrappedAnchor(tooltipStateImpl, mutableState, composableLambdaImpl5, (Composer) obj, Updater.updateChangedFlags(i8 | 1));
                break;
            case 9:
                ComposableLambdaImpl composableLambdaImpl6 = (ComposableLambdaImpl) this.f$0;
                Object obj4 = this.f$1;
                Object obj5 = this.f$2;
                int i9 = this.f$3;
                ((Integer) obj2).getClass();
                composableLambdaImpl6.invoke(obj4, obj5, (Composer) obj, Updater.updateChangedFlags(i9) | 1);
                break;
            default:
                SaveableStateHolderImpl saveableStateHolderImpl = (SaveableStateHolderImpl) this.f$0;
                Object obj6 = this.f$1;
                ComposableLambdaImpl composableLambdaImpl7 = (ComposableLambdaImpl) this.f$2;
                int i10 = this.f$3;
                ((Integer) obj2).getClass();
                saveableStateHolderImpl.SaveableStateProvider(obj6, composableLambdaImpl7, (Composer) obj, Updater.updateChangedFlags(i10 | 1));
                break;
        }
        return unit;
    }
}
