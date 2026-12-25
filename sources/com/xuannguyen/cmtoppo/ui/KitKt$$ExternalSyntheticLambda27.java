package com.xuannguyen.cmtoppo.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.collection.IntListKt;
import androidx.collection.IntObjectMapKt;
import androidx.collection.MutableIntList;
import androidx.collection.MutableIntObjectMap;
import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.contextmenu.ContextMenuColors;
import androidx.compose.foundation.contextmenu.ContextMenuScope;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.layout.Arrangement$Vertical;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScopeImpl;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.lazy.LazyItemScopeImpl;
import androidx.compose.foundation.lazy.LazyListItemProviderImpl;
import androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1;
import androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1;
import androidx.compose.foundation.lazy.LazyListMeasureResult;
import androidx.compose.foundation.lazy.LazyListMeasuredItem;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.layout.DummyHandle;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory;
import androidx.compose.foundation.lazy.layout.LazyLayoutKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScopeImpl;
import androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState;
import androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItem;
import androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList;
import androidx.compose.foundation.lazy.layout.LazySaveableStateHolder;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextKt$$ExternalSyntheticLambda3;
import androidx.compose.foundation.text.contextmenu.builder.TextContextMenuBuilderScope;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuData;
import androidx.compose.foundation.text.contextmenu.internal.DefaultTextContextMenuDropdownProvider_androidKt;
import androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28;
import androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProvider;
import androidx.compose.foundation.text.contextmenu.provider.TextContextMenuDataProvider;
import androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl;
import androidx.compose.foundation.text.selection.PlatformSelectionBehaviors_androidKt;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.DefaultBasicAlertDialogOverride;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TextKt$$ExternalSyntheticLambda5;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.ComposeNodeLifecycleCallback;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RememberObserverHolder;
import androidx.compose.runtime.ReusableRememberObserverHolder;
import androidx.compose.runtime.SlotWriter;
import androidx.compose.runtime.SnapshotStateKt__DerivedStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.internal.RememberEventDispatcher;
import androidx.compose.runtime.internal.Thread_jvmKt;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotId_jvmKt;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsContext;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayout$1;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.DpKt;
import androidx.compose.ui.unit.IntSize;
import androidx.tracing.Trace;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.MainActivityKt;
import com.xuannguyen.cmtoppo.MainActivityKt$$ExternalSyntheticLambda17;
import com.xuannguyen.cmtoppo.MainActivityKt$$ExternalSyntheticLambda32;
import com.xuannguyen.cmtoppo.MainActivityKt$App$11$1$2$6$1;
import com.xuannguyen.cmtoppo.core.JobStore;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.ShellBridge$$ExternalSyntheticLambda18;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.SimUpgrade;
import com.xuannguyen.cmtoppo.core.VivoRfUnprovisionedVolteSim;
import com.xuannguyen.cmtoppo.lab.RemoteLabUiKt;
import com.xuannguyen.cmtoppo.service.RemoteLabInvite;
import com.xuannguyen.cmtoppo.service.UsdtWallet;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import com.xuannguyen.cmtoppo.ui.theme.ShapeKt;
import java.io.File;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.ranges.IntRange;
import kotlin.text.Regex$$ExternalSyntheticLambda0;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.Cache;
import okhttp3.Dispatcher;
import okhttp3.Headers;
import okhttp3.internal.http.StatusLine;
import org.conscrypt.FileClientSessionCache;
import org.conscrypt.ct.CTConstants;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KitKt$$ExternalSyntheticLambda27 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ KitKt$$ExternalSyntheticLambda27(Object obj, RemoteLabInvite remoteLabInvite, byte b) {
        this.$r8$classId = b;
        this.f$0 = obj;
        this.f$1 = remoteLabInvite;
    }

    private final Object invoke$androidx$compose$material3$DefaultBasicAlertDialogOverride$$ExternalSyntheticLambda0(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        ((DefaultBasicAlertDialogOverride) this.f$0).BasicAlertDialog((Dispatcher) this.f$1, (Composer) obj, Updater.updateChangedFlags(1));
        return Unit.INSTANCE;
    }

    private final Object invoke$androidx$compose$material3$TextKt$$ExternalSyntheticLambda2(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        TextKt.ProvideTextStyle((TextStyle) this.f$0, (ComposableLambdaImpl) this.f$1, (Composer) obj, Updater.updateChangedFlags(1));
        return Unit.INSTANCE;
    }

    private final Object invoke$androidx$compose$runtime$ComposerImplKt$$ExternalSyntheticLambda1(Object obj, Object obj2) {
        RememberEventDispatcher rememberEventDispatcher = (RememberEventDispatcher) this.f$0;
        SlotWriter slotWriter = (SlotWriter) this.f$1;
        int iIntValue = ((Integer) obj).intValue();
        if (obj2 instanceof ComposeNodeLifecycleCallback) {
            rememberEventDispatcher.leaving.add((ComposeNodeLifecycleCallback) obj2);
        } else if (!(obj2 instanceof ReusableRememberObserverHolder)) {
            if (obj2 instanceof RememberObserverHolder) {
                Updater.removeData(slotWriter, iIntValue, obj2);
                rememberEventDispatcher.forgetting((RememberObserverHolder) obj2);
            } else if (obj2 instanceof RecomposeScopeImpl) {
                Updater.removeData(slotWriter, iIntValue, obj2);
                ((RecomposeScopeImpl) obj2).release();
            }
        }
        return Unit.INSTANCE;
    }

    private final Object invoke$com$xuannguyen$cmtoppo$MainActivityKt$$ExternalSyntheticLambda18(Object obj, Object obj2) {
        Object obj3;
        Function1 function1 = (Function1) this.f$0;
        RemoteLabInvite remoteLabInvite = (RemoteLabInvite) this.f$1;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        ComposerImpl composerImpl = (ComposerImpl) composer;
        if (composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            boolean zChanged = composerImpl.changed(function1) | composerImpl.changed(remoteLabInvite);
            Object objRememberedValue = composerImpl.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.Empty) {
                obj3 = objRememberedValue;
                MainActivityKt$$ExternalSyntheticLambda32 mainActivityKt$$ExternalSyntheticLambda32 = new MainActivityKt$$ExternalSyntheticLambda32((byte) 0);
                mainActivityKt$$ExternalSyntheticLambda32.f$0 = function1;
                mainActivityKt$$ExternalSyntheticLambda32.f$1 = remoteLabInvite;
                VarHandle.storeStoreFence();
                composerImpl.updateRememberedValue(mainActivityKt$$ExternalSyntheticLambda32);
                obj3 = mainActivityKt$$ExternalSyntheticLambda32;
            }
            obj3 = objRememberedValue;
            ButtonKt.Button((Function0) obj3, null, false, null, null, null, null, null, null, MainActivityKt.f25lambda$517555389, composerImpl, 805306368, 510);
        } else {
            composerImpl.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private final Object invoke$com$xuannguyen$cmtoppo$MainActivityKt$$ExternalSyntheticLambda19(Object obj, Object obj2) {
        Object obj3;
        MutableState mutableState = (MutableState) this.f$0;
        RemoteLabInvite remoteLabInvite = (RemoteLabInvite) this.f$1;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        ComposerImpl composerImpl = (ComposerImpl) composer;
        if (composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            boolean zChanged = composerImpl.changed(mutableState) | composerImpl.changed(remoteLabInvite);
            Object objRememberedValue = composerImpl.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.Empty) {
                obj3 = objRememberedValue;
                MainActivityKt$$ExternalSyntheticLambda17 mainActivityKt$$ExternalSyntheticLambda17 = new MainActivityKt$$ExternalSyntheticLambda17();
                mainActivityKt$$ExternalSyntheticLambda17.f$0 = remoteLabInvite;
                mainActivityKt$$ExternalSyntheticLambda17.f$1 = mutableState;
                VarHandle.storeStoreFence();
                composerImpl.updateRememberedValue(mainActivityKt$$ExternalSyntheticLambda17);
                obj3 = mainActivityKt$$ExternalSyntheticLambda17;
            }
            obj3 = objRememberedValue;
            ButtonKt.TextButton((Function0) obj3, null, false, null, null, null, MainActivityKt.lambda$425811988, composerImpl, 805306368, 510);
        } else {
            composerImpl.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private final Object invoke$com$xuannguyen$cmtoppo$core$SupportArchive$$ExternalSyntheticLambda1(Object obj, Object obj2) {
        ArrayList arrayList = (ArrayList) this.f$0;
        File file = (File) this.f$1;
        File file2 = (File) obj;
        IOException iOException = (IOException) obj2;
        file2.getClass();
        iOException.getClass();
        arrayList.add(FilesKt.relativeTo(file2, file) + ": " + iOException.getMessage());
        return Unit.INSTANCE;
    }

    private final Object invoke$com$xuannguyen$cmtoppo$lab$RemoteLabUiKt$$ExternalSyntheticLambda68(Object obj, Object obj2) {
        ImageVector imageVector;
        float f;
        Function0 function0 = (Function0) this.f$0;
        Function0 function1 = (Function0) this.f$1;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        ComposerImpl composerImpl = (ComposerImpl) composer;
        if (composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierM118padding3ABfNKs = OffsetKt.m118padding3ABfNKs(companion, 12.0f);
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(8.0f), Alignment.Companion.Start, composerImpl, 6);
            int iHashCode = Long.hashCode(composerImpl.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl, modifierM118padding3ABfNKs);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
            Updater.m259setimpl(composerImpl, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$2 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope, composeUiNode$Companion$SetModifier$2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$3 = ComposeUiNode.Companion.SetCompositeKeyHash;
            Updater.m257initimpl(composerImpl, numValueOf, composeUiNode$Companion$SetModifier$3);
            OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$1 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
            Updater.m258reconcileimpl(composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$4 = ComposeUiNode.Companion.SetModifier;
            Updater.m259setimpl(composerImpl, modifierMaterializeModifier, composeUiNode$Companion$SetModifier$4);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(8.0f), Alignment.Companion.CenterVertically, composerImpl, 54);
            int iHashCode2 = Long.hashCode(composerImpl.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl, companion);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            Updater.m259setimpl(composerImpl, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, composeUiNode$Companion$SetModifier$2);
            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode2, composerImpl, composeUiNode$Companion$SetModifier$3, composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
            Updater.m259setimpl(composerImpl, modifierMaterializeModifier2, composeUiNode$Companion$SetModifier$4);
            ImageVector imageVector2 = SizeKt._notificationsActive;
            if (imageVector2 != null) {
                imageVector = imageVector2;
                f = 18.0f;
            } else {
                ImageVector.Builder builder = new ImageVector.Builder("Rounded.NotificationsActive", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i = VectorKt.$r8$clinit;
                SolidColor solidColor = new SolidColor(Color.Black);
                Headers.Builder builder2 = new Headers.Builder((byte) 1);
                builder2.moveTo(18.0f, 16.0f);
                builder2.verticalLineToRelative(-5.0f);
                builder2.curveToRelative(0.0f, -3.07f, -1.64f, -5.64f, -4.5f, -6.32f);
                builder2.lineTo(13.5f, 4.0f);
                builder2.curveToRelative(0.0f, -0.83f, -0.68f, -1.5f, -1.51f, -1.5f);
                builder2.reflectiveCurveTo(10.5f, 3.17f, 10.5f, 4.0f);
                builder2.verticalLineToRelative(0.68f);
                builder2.curveTo(7.63f, 5.36f, 6.0f, 7.92f, 6.0f, 11.0f);
                builder2.verticalLineToRelative(5.0f);
                builder2.lineToRelative(-1.3f, 1.29f);
                builder2.curveToRelative(-0.63f, 0.63f, -0.19f, 1.71f, 0.7f, 1.71f);
                builder2.horizontalLineToRelative(13.17f);
                builder2.curveToRelative(0.89f, 0.0f, 1.34f, -1.08f, 0.71f, -1.71f);
                builder2.lineTo(18.0f, 16.0f);
                builder2.close();
                builder2.moveTo(11.99f, 22.0f);
                builder2.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                builder2.horizontalLineToRelative(-4.0f);
                builder2.curveToRelative(0.0f, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
                builder2.close();
                builder2.moveTo(6.77f, 4.73f);
                builder2.curveToRelative(0.42f, -0.38f, 0.43f, -1.03f, 0.03f, -1.43f);
                builder2.curveToRelative(-0.38f, -0.38f, -1.0f, -0.39f, -1.39f, -0.02f);
                builder2.curveTo(3.7f, 4.84f, 2.52f, 6.96f, 2.14f, 9.34f);
                builder2.curveToRelative(-0.09f, 0.61f, 0.38f, 1.16f, 1.0f, 1.16f);
                builder2.curveToRelative(0.48f, 0.0f, 0.9f, -0.35f, 0.98f, -0.83f);
                builder2.curveToRelative(0.3f, -1.94f, 1.26f, -3.67f, 2.65f, -4.94f);
                builder2.close();
                builder2.moveTo(18.6f, 3.28f);
                builder2.curveToRelative(-0.4f, -0.37f, -1.02f, -0.36f, -1.4f, 0.02f);
                builder2.curveToRelative(-0.4f, 0.4f, -0.38f, 1.04f, 0.03f, 1.42f);
                builder2.curveToRelative(1.38f, 1.27f, 2.35f, 3.0f, 2.65f, 4.94f);
                builder2.curveToRelative(0.07f, 0.48f, 0.49f, 0.83f, 0.98f, 0.83f);
                builder2.curveToRelative(0.61f, 0.0f, 1.09f, -0.55f, 0.99f, -1.16f);
                builder2.curveToRelative(-0.38f, -2.37f, -1.55f, -4.48f, -3.25f, -6.05f);
                builder2.close();
                builder.m416addPathoIyEayM(builder2.namesAndValues, 0, "", solidColor, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 0.0f, 1.0f, 0.0f);
                ImageVector imageVectorBuild = builder.build();
                SizeKt._notificationsActive = imageVectorBuild;
                imageVector = imageVectorBuild;
                f = 18.0f;
            }
            Modifier modifierM132size3ABfNKs = androidx.compose.foundation.layout.SizeKt.m132size3ABfNKs(companion, f);
            long j = ColorKt.Brand;
            IconKt.m225Iconww6aTOc(imageVector, null, modifierM132size3ABfNKs, j, composerImpl, 3504, 0);
            String strStringResource = DpKt.stringResource(R.string.remote_lab_pair_waiting_title, composerImpl);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
            TextKt.m246TextNvy7gAk(strStringResource, null, j, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).titleSmall, composerImpl, 384, 24960, 110586);
            composerImpl.end(true);
            TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.remote_lab_pair_waiting_steps, composerImpl), null, ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).bodySmall, composerImpl, 384, 0, 131066);
            Modifier modifierFillMaxWidth = androidx.compose.foundation.layout.SizeKt.fillMaxWidth(companion, 1.0f);
            RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(8.0f), Alignment.Companion.Top, composerImpl, 6);
            int iHashCode3 = Long.hashCode(composerImpl.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = composerImpl.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier3 = AbsoluteAlignment.materializeModifier(composerImpl, modifierFillMaxWidth);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            Updater.m259setimpl(composerImpl, rowMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
            Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, composeUiNode$Companion$SetModifier$2);
            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode3, composerImpl, composeUiNode$Companion$SetModifier$3, composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
            Updater.m259setimpl(composerImpl, modifierMaterializeModifier3, composeUiNode$Companion$SetModifier$4);
            RoundedCornerShape roundedCornerShape = ShapeKt.ControlShape;
            PaddingValuesImpl paddingValuesImpl = ButtonDefaults.ContentPadding;
            ButtonKt.Button(function0, androidx.compose.foundation.layout.SizeKt.m128heightInVpY3zN4$default(new LayoutWeightElement(1.0f, true), 48.0f, 0.0f, 2), false, roundedCornerShape, ButtonDefaults.m215buttonColorsro_MJ88(j, ColorKt.OnBrand, 0L, 0L, composerImpl, 12), null, null, new PaddingValuesImpl(12.0f, 0.0f, 12.0f, 0.0f), null, RemoteLabUiKt.lambda$1768946193, composerImpl, 817889280, 356);
            ButtonKt.OutlinedButton(function1, androidx.compose.foundation.layout.SizeKt.m128heightInVpY3zN4$default(companion, 48.0f, 0.0f, 2), false, roundedCornerShape, null, null, new PaddingValuesImpl(14.0f, 0.0f, 14.0f, 0.0f), RemoteLabUiKt.lambda$811204243, composerImpl, 817889328, 372);
            composerImpl.end(true);
            composerImpl.end(true);
        } else {
            composerImpl.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private final Object invoke$com$xuannguyen$cmtoppo$service$ServiceClient$$ExternalSyntheticLambda12(Object obj, Object obj2) throws JSONException, InterruptedException {
        File file = (File) this.f$0;
        String str = (String) this.f$1;
        Exception exc = (Exception) obj;
        long jLongValue = ((Long) obj2).longValue();
        exc.getClass();
        SimUpgrade simUpgrade = JobStore.Companion;
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("PAYLOAD_DOWNLOAD_RETRY phase=", str, " cause=", exc.getClass().getSimpleName(), " waitMs=");
        sbM3m.append(jLongValue);
        SimUpgrade.log(file, sbM3m.toString(), true, null);
        if (jLongValue > 0) {
            Thread.sleep(jLongValue);
        }
        return Unit.INSTANCE;
    }

    private final Object invoke$com$xuannguyen$cmtoppo$ui$ActivationCardKt$$ExternalSyntheticLambda7(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        KitKt.RecoveryForm((WorkflowState) this.f$0, (Function2) this.f$1, (Composer) obj, Updater.updateChangedFlags(1));
        return Unit.INSTANCE;
    }

    private final Object invoke$com$xuannguyen$cmtoppo$ui$UeWorkflowUiKt$$ExternalSyntheticLambda16(Object obj, Object obj2) {
        ScrollState scrollState = (ScrollState) this.f$1;
        List list = (List) this.f$0;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        ComposerImpl composerImpl = (ComposerImpl) composer;
        if (composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            Modifier modifierScroll$default = ImageKt.scroll$default(androidx.compose.foundation.layout.SizeKt.m128heightInVpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth(Modifier.Companion.$$INSTANCE, 1.0f), 0.0f, 190.0f, 1), scrollState, true);
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(5.0f), Alignment.Companion.Start, composerImpl, 6);
            int iHashCode = Long.hashCode(composerImpl.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl, modifierScroll$default);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            Updater.m259setimpl(composerImpl, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            Updater.m257initimpl(composerImpl, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
            Updater.m258reconcileimpl(composerImpl, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
            Updater.m259setimpl(composerImpl, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
            composerImpl.startReplaceGroup(1528373318);
            int i = 0;
            for (Object obj3 : list) {
                int i2 = i + 1;
                if (i < 0) {
                    UnsignedKt.throwIndexOverflow();
                    throw null;
                }
                String str = (String) obj3;
                boolean z = i == list.size() - 1;
                boolean zContains = StringsKt.contains(str, "✓", false);
                TextStyle textStyleMerge = ((Typography) composerImpl.consume(TypographyKt.LocalTypography)).bodySmall.merge(WorkflowUiKt.Tabular);
                FontWeight fontWeight = z ? FontWeight.SemiBold : FontWeight.Normal;
                TextKt.m246TextNvy7gAk(str, null, zContains ? ColorKt.Success : z ? ColorKt.Ink : ColorKt.Muted, 0L, fontWeight, null, 0L, null, 0L, 0, false, 0, 0, textStyleMerge, composerImpl, 0, 0, 131002);
                i = i2;
            }
            composerImpl.end(false);
            composerImpl.end(true);
        } else {
            composerImpl.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private final Object invoke$com$xuannguyen$cmtoppo$ui$UeWorkflowUiKt$$ExternalSyntheticLambda219(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        UeWorkflowUiKt.UeReleaseDetails((RomProfile) this.f$0, (Integer) this.f$1, (Composer) obj, Updater.updateChangedFlags(1));
        return Unit.INSTANCE;
    }

    private final Object invoke$com$xuannguyen$cmtoppo$ui$UeWorkflowUiKt$$ExternalSyntheticLambda233(Object obj, Object obj2) {
        String strStringResource;
        WorkflowState workflowState = (WorkflowState) this.f$0;
        UeCompletionSpec ueCompletionSpec = (UeCompletionSpec) this.f$1;
        Integer num = ueCompletionSpec.titleRes;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        ComposerImpl composerImpl = (ComposerImpl) composer;
        if (composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(androidx.compose.foundation.layout.SizeKt.fillMaxWidth(companion, 1.0f), 18.0f, 22.0f);
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(11.0f), Alignment.Companion.CenterHorizontally, composerImpl, 54);
            int iHashCode = Long.hashCode(composerImpl.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl, modifierM119paddingVpY3zN4);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
            Updater.m259setimpl(composerImpl, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$2 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope, composeUiNode$Companion$SetModifier$2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$3 = ComposeUiNode.Companion.SetCompositeKeyHash;
            Updater.m257initimpl(composerImpl, numValueOf, composeUiNode$Companion$SetModifier$3);
            OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$1 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
            Updater.m258reconcileimpl(composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$4 = ComposeUiNode.Companion.SetModifier;
            Updater.m259setimpl(composerImpl, modifierMaterializeModifier, composeUiNode$Companion$SetModifier$4);
            Modifier modifierM38backgroundbw27NRU = ImageKt.m38backgroundbw27NRU(androidx.compose.foundation.layout.SizeKt.m132size3ABfNKs(companion, 60.0f), ColorKt.SuccessContainer, RoundedCornerShapeKt.CircleShape);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
            int iHashCode2 = Long.hashCode(composerImpl.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl, modifierM38backgroundbw27NRU);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            Updater.m259setimpl(composerImpl, measurePolicyMaybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, composeUiNode$Companion$SetModifier$2);
            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode2, composerImpl, composeUiNode$Companion$SetModifier$3, composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
            Updater.m259setimpl(composerImpl, modifierMaterializeModifier2, composeUiNode$Companion$SetModifier$4);
            IconKt.m225Iconww6aTOc(SizeKt.getCheck(), null, androidx.compose.foundation.layout.SizeKt.m132size3ABfNKs(companion, 30.0f), ColorKt.Success, composerImpl, 3504, 0);
            composerImpl.end(true);
            RomProfile romProfile = workflowState.profile;
            if (romProfile.getVivoSm31Stage2() || romProfile.getVivoRfUpgrade() || romProfile.getVivoPreloadStage2() || romProfile.getVivoCnCamera() || romProfile.getVivoZaloAudio() || romProfile.getVivoDeviceNotice()) {
                composerImpl.startReplaceGroup(1676214941);
                strStringResource = DpKt.stringResource(num.intValue(), composerImpl);
                composerImpl.end(false);
            } else if (romProfile.getVivoRegionSwitch()) {
                composerImpl.startReplaceGroup(1676218561);
                strStringResource = DpKt.stringResource(num.intValue(), new Object[]{UeWorkflowUiKt.ueVivoRegionSwitchRoutePill(workflowState.device, romProfile, workflowState.reversibleFlow.targetMarket, true)}, composerImpl);
                composerImpl.end(false);
            } else {
                composerImpl.startReplaceGroup(1676224423);
                strStringResource = DpKt.stringResource(num.intValue(), new Object[]{UeWorkflowUiKt.ueRegionLabel(romProfile, composerImpl), WorkflowUiKt.versionNumber(romProfile.targetVersion)}, composerImpl);
                composerImpl.end(false);
            }
            String str = strStringResource;
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
            TextKt.m246TextNvy7gAk(str, null, ColorKt.Ink, 0L, FontWeight.Bold, null, 0L, TextAlign.m582boximpl(3), 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).titleLarge, composerImpl, 1573248, 0, 129978);
            TextKt.m246TextNvy7gAk(DpKt.stringResource(ueCompletionSpec.bodyRes, composerImpl), null, ColorKt.Muted, 0L, null, null, 0L, TextAlign.m582boximpl(3), 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).bodyMedium, composerImpl, 384, 0, 130042);
            Modifier modifierFillMaxWidth = androidx.compose.foundation.layout.SizeKt.fillMaxWidth(companion, 1.0f);
            RoundedCornerShape roundedCornerShape = ShapeKt.ControlShape;
            long j = ColorKt.Canvas;
            WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda52 = new WorkflowUiKt$$ExternalSyntheticLambda52((byte) 7);
            workflowUiKt$$ExternalSyntheticLambda52.f$0 = workflowState;
            VarHandle.storeStoreFence();
            SurfaceKt.m242SurfaceT9BRK9s(modifierFillMaxWidth, roundedCornerShape, j, 0L, 0.0f, null, Thread_jvmKt.rememberComposableLambda(-198672499, workflowUiKt$$ExternalSyntheticLambda52, composerImpl), composerImpl, 12583302, 120);
            composerImpl.end(true);
        } else {
            composerImpl.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private final Object invoke$com$xuannguyen$cmtoppo$ui$UeWorkflowUiKt$$ExternalSyntheticLambda279(Object obj, Object obj2) {
        String strStringResource;
        ComposerImpl composerImpl;
        Object obj3;
        List<VivoRfUnprovisionedVolteSim> list = (List) this.f$0;
        Context context = (Context) this.f$1;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
        byte b = 2;
        ComposerImpl composerImpl2 = (ComposerImpl) composer;
        if (composerImpl2.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(companion, 14.0f, 12.0f);
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(8.0f), horizontal, composerImpl2, 6);
            int iHashCode = Long.hashCode(composerImpl2.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl2.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl2, modifierM119paddingVpY3zN4);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
            composerImpl2.startReusableNode();
            if (composerImpl2.inserting) {
                composerImpl2.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl2.useNode();
            }
            Updater.m259setimpl(composerImpl2, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            Updater.m257initimpl(composerImpl2, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
            Updater.m258reconcileimpl(composerImpl2, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
            Updater.m259setimpl(composerImpl2, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
            int i = 6;
            TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_vivo_rf_carrier_volte_hint_title, composerImpl2), null, ColorKt.Brand, 0L, FontWeight.SemiBold, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl2.consume(TypographyKt.LocalTypography)).labelLarge, composerImpl2, 1573248, 0, 131002);
            ComposerImpl composerImpl3 = composerImpl2;
            composerImpl3.startReplaceGroup(1712346353);
            ComposerImpl composerImpl4 = composerImpl3;
            for (VivoRfUnprovisionedVolteSim vivoRfUnprovisionedVolteSim : list) {
                ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(6.0f), horizontal, composerImpl4, i);
                int iHashCode2 = Long.hashCode(composerImpl4.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl4.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl4, companion);
                ComposeUiNode.Companion.getClass();
                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$2 = ComposeUiNode.Companion.Constructor;
                composerImpl4.startReusableNode();
                if (composerImpl4.inserting) {
                    composerImpl4.createNode(layoutNode$Companion$Constructor$2);
                } else {
                    composerImpl4.useNode();
                }
                Updater.m259setimpl(composerImpl4, columnMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
                Updater.m259setimpl(composerImpl4, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                Updater.m257initimpl(composerImpl4, Integer.valueOf(iHashCode2), ComposeUiNode.Companion.SetCompositeKeyHash);
                Updater.m258reconcileimpl(composerImpl4, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                Updater.m259setimpl(composerImpl4, modifierMaterializeModifier2, ComposeUiNode.Companion.SetModifier);
                String str = vivoRfUnprovisionedVolteSim.smsNumber;
                String str2 = vivoRfUnprovisionedVolteSim.carrier;
                int i2 = vivoRfUnprovisionedVolteSim.slot;
                String str3 = vivoRfUnprovisionedVolteSim.smsBody;
                if (StringsKt.isBlank(str) || StringsKt.isBlank(str3)) {
                    composerImpl4.startReplaceGroup(693934162);
                    strStringResource = DpKt.stringResource(R.string.ue_vivo_rf_carrier_volte_hint_body_generic, new Object[]{Integer.valueOf(i2), str2}, composerImpl4);
                    composerImpl4.end(false);
                } else {
                    composerImpl4.startReplaceGroup(693568920);
                    strStringResource = DpKt.stringResource(R.string.ue_vivo_rf_carrier_volte_hint_body_sms, new Object[]{Integer.valueOf(i2), str2, str3, str}, composerImpl4);
                    composerImpl4.end(false);
                }
                ComposerImpl composerImpl5 = composerImpl4;
                TextKt.m246TextNvy7gAk(strStringResource, null, ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl4.consume(TypographyKt.LocalTypography)).bodySmall, composerImpl5, 384, 0, 131066);
                if (StringsKt.isBlank(str) || StringsKt.isBlank(str3)) {
                    ComposerImpl composerImpl6 = composerImpl5;
                    composerImpl6.startReplaceGroup(534162053);
                    composerImpl = composerImpl6;
                } else {
                    composerImpl5.startReplaceGroup(694429604);
                    String strStringResource2 = DpKt.stringResource(R.string.ue_vivo_rf_carrier_volte_sms_btn, new Object[]{str3, str}, composerImpl5);
                    Modifier modifierTestTag = TestTagKt.testTag(companion, "ue_vivo_rf_volte_sms_btn_slot" + i2);
                    long j = ColorKt.CanvasSurface;
                    boolean zChanged = composerImpl5.changed(vivoRfUnprovisionedVolteSim) | composerImpl5.changedInstance(context);
                    Object objRememberedValue = composerImpl5.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.Companion.Empty) {
                        obj3 = objRememberedValue;
                        Regex$$ExternalSyntheticLambda0 regex$$ExternalSyntheticLambda0 = new Regex$$ExternalSyntheticLambda0(b);
                        regex$$ExternalSyntheticLambda0.f$0 = vivoRfUnprovisionedVolteSim;
                        regex$$ExternalSyntheticLambda0.f$1 = context;
                        VarHandle.storeStoreFence();
                        composerImpl5.updateRememberedValue(regex$$ExternalSyntheticLambda0);
                        obj3 = regex$$ExternalSyntheticLambda0;
                    }
                    obj3 = objRememberedValue;
                    KitKt.m679SecondaryButtonfWhpE4E(strStringResource2, modifierTestTag, false, j, null, (Function0) obj3, composerImpl5, 3072, 20);
                    composerImpl = composerImpl5;
                }
                composerImpl.end(false);
                composerImpl.end(true);
                i = 6;
                composerImpl4 = composerImpl;
            }
            composerImpl4.end(false);
            composerImpl4.end(true);
        } else {
            composerImpl2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private final Object invoke$com$xuannguyen$cmtoppo$ui$UeWorkflowUiKt$$ExternalSyntheticLambda341(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        UeWorkflowUiKt.UeSupportSessionBox((String) this.f$0, (Function1) this.f$1, (Composer) obj, Updater.updateChangedFlags(1));
        return Unit.INSTANCE;
    }

    private final Object invoke$com$xuannguyen$cmtoppo$ui$UeWorkflowUiKt$$ExternalSyntheticLambda377(Object obj, Object obj2) {
        WorkflowState workflowState = (WorkflowState) this.f$0;
        MutableState mutableState = (MutableState) this.f$1;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        ComposerImpl composerImpl = (ComposerImpl) composer;
        if (composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            String strStringResource = DpKt.stringResource(R.string.ue_vivo_rf_chat_send_btn, composerImpl);
            Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(Modifier.Companion.$$INSTANCE, 14.0f, 12.0f);
            TextStyle textStyle = ((Typography) composerImpl.consume(TypographyKt.LocalTypography)).labelLarge;
            TextKt.m246TextNvy7gAk(strStringResource, modifierM119paddingVpY3zN4, (StringsKt.isBlank((String) mutableState.getValue()) || workflowState.vivoRfFollowUpBusy) ? ColorKt.Muted : ColorKt.OnBrand, 0L, FontWeight.Bold, null, 0L, null, 0L, 0, false, 0, 0, textStyle, composerImpl, 1572912, 0, 131000);
        } else {
            composerImpl.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private final Object invoke$com$xuannguyen$cmtoppo$ui$UeWorkflowUiKt$$ExternalSyntheticLambda400(Object obj, Object obj2) {
        String strStringResource;
        String str = (String) this.f$0;
        String str2 = ((UsdtWallet) this.f$1).network;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        ComposerImpl composerImpl = (ComposerImpl) composer;
        if (composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (StringsKt.isBlank(str)) {
                composerImpl.startReplaceGroup(-45330480);
                strStringResource = DpKt.stringResource(R.string.usdt_transfer_warning_generic, new Object[]{str2}, composerImpl);
                composerImpl.end(false);
            } else {
                composerImpl.startReplaceGroup(-45334023);
                strStringResource = DpKt.stringResource(R.string.usdt_transfer_warning, new Object[]{str2, str}, composerImpl);
                composerImpl.end(false);
            }
            KitKt.m676Notice3IgeMak(strStringResource, ColorKt.Warning, TestTagKt.testTag(OffsetKt.m118padding3ABfNKs(Modifier.Companion.$$INSTANCE, 10.0f), "usdt_fee_warning"), composerImpl, 432, 0);
        } else {
            composerImpl.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:249:0x06b8  */
    /* JADX WARN: Code duplicated, block: B:259:0x06cf  */
    /* JADX WARN: Code duplicated, block: B:263:0x06df  */
    /* JADX WARN: Code duplicated, block: B:268:0x06f4  */
    /* JADX WARN: Code duplicated, block: B:270:0x0702 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:276:0x0728  */
    /* JADX WARN: Code duplicated, block: B:278:0x072b  */
    /* JADX WARN: Code duplicated, block: B:281:0x073e A[LOOP:4: B:277:0x0729->B:281:0x073e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:282:0x0744  */
    /* JADX WARN: Code duplicated, block: B:285:0x0750 A[LOOP:5: B:285:0x0750->B:293:0x0779, LOOP_START, PHI: r3 r4 r8 r11
      0x0750: PHI (r3v81 androidx.compose.foundation.lazy.LazyListItemProviderImpl) = 
      (r3v26 androidx.compose.foundation.lazy.LazyListItemProviderImpl)
      (r3v82 androidx.compose.foundation.lazy.LazyListItemProviderImpl)
     binds: [B:284:0x074e, B:293:0x0779] A[DONT_GENERATE, DONT_INLINE]
      0x0750: PHI (r4v44 int) = (r4v20 int), (r4v45 int) binds: [B:284:0x074e, B:293:0x0779] A[DONT_GENERATE, DONT_INLINE]
      0x0750: PHI (r8v33 int) = (r8v10 int), (r8v37 int) binds: [B:284:0x074e, B:293:0x0779] A[DONT_GENERATE, DONT_INLINE]
      0x0750: PHI (r11v39 java.util.ArrayList) = (r11v18 java.util.ArrayList), (r11v40 java.util.ArrayList) binds: [B:284:0x074e, B:293:0x0779] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:287:0x075e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:288:0x0760  */
    /* JADX WARN: Code duplicated, block: B:290:0x0772  */
    /* JADX WARN: Code duplicated, block: B:293:0x0779 A[LOOP:5: B:285:0x0750->B:293:0x0779, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:294:0x077e  */
    /* JADX WARN: Code duplicated, block: B:296:0x0782  */
    /* JADX WARN: Code duplicated, block: B:299:0x078d A[LOOP:6: B:298:0x078b->B:299:0x078d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:302:0x07b8  */
    /* JADX WARN: Code duplicated, block: B:304:0x07bb  */
    /* JADX WARN: Code duplicated, block: B:307:0x07cf A[LOOP:7: B:303:0x07b9->B:307:0x07cf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:308:0x07d6  */
    /* JADX WARN: Code duplicated, block: B:315:0x07f6  */
    /* JADX WARN: Code duplicated, block: B:317:0x0802 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:318:0x0804  */
    /* JADX WARN: Code duplicated, block: B:320:0x0817  */
    /* JADX WARN: Code duplicated, block: B:323:0x0824  */
    /* JADX WARN: Code duplicated, block: B:326:0x082f A[LOOP:9: B:325:0x082d->B:326:0x082f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:335:0x085a  */
    /* JADX WARN: Code duplicated, block: B:338:0x086a  */
    /* JADX WARN: Code duplicated, block: B:339:0x086c  */
    /* JADX WARN: Code duplicated, block: B:346:0x0892  */
    /* JADX WARN: Code duplicated, block: B:351:0x089f  */
    /* JADX WARN: Code duplicated, block: B:354:0x08ad A[LOOP:10: B:353:0x08ab->B:354:0x08ad, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:357:0x08be  */
    /* JADX WARN: Code duplicated, block: B:365:0x08f4 A[LOOP:11: B:363:0x08e0->B:365:0x08f4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:366:0x08f9  */
    /* JADX WARN: Code duplicated, block: B:367:0x0901  */
    /* JADX WARN: Code duplicated, block: B:369:0x090a A[LOOP:20: B:368:0x0908->B:369:0x090a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:372:0x0932 A[LOOP:21: B:371:0x0930->B:372:0x0932, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:375:0x0951 A[LOOP:22: B:374:0x094f->B:375:0x0951, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:378:0x0981  */
    /* JADX WARN: Code duplicated, block: B:380:0x0994  */
    /* JADX WARN: Code duplicated, block: B:382:0x09ac  */
    /* JADX WARN: Code duplicated, block: B:384:0x09b3 A[LOOP:12: B:383:0x09b1->B:384:0x09b3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:386:0x09c5  */
    /* JADX WARN: Code duplicated, block: B:389:0x09d2  */
    /* JADX WARN: Code duplicated, block: B:390:0x09d4  */
    /* JADX WARN: Code duplicated, block: B:393:0x09de  */
    /* JADX WARN: Code duplicated, block: B:394:0x09e1  */
    /* JADX WARN: Code duplicated, block: B:397:0x09ea  */
    /* JADX WARN: Code duplicated, block: B:399:0x09ef  */
    /* JADX WARN: Code duplicated, block: B:468:0x0b33  */
    /* JADX WARN: Code duplicated, block: B:470:0x0b3b  */
    /* JADX WARN: Code duplicated, block: B:472:0x0b43  */
    /* JADX WARN: Code duplicated, block: B:473:0x0b4a  */
    /* JADX WARN: Code duplicated, block: B:474:0x0b4c  */
    /* JADX WARN: Code duplicated, block: B:476:0x0b52  */
    /* JADX WARN: Code duplicated, block: B:477:0x0b54  */
    /* JADX WARN: Code duplicated, block: B:480:0x0b5e  */
    /* JADX WARN: Code duplicated, block: B:482:0x0b66  */
    /* JADX WARN: Code duplicated, block: B:484:0x0b6e  */
    /* JADX WARN: Code duplicated, block: B:486:0x0b79  */
    /* JADX WARN: Code duplicated, block: B:487:0x0b7f  */
    /* JADX WARN: Code duplicated, block: B:489:0x0b87  */
    /* JADX WARN: Code duplicated, block: B:494:0x0b96  */
    /* JADX WARN: Code duplicated, block: B:497:0x0bc5  */
    /* JADX WARN: Code duplicated, block: B:498:0x0bca  */
    /* JADX WARN: Code duplicated, block: B:500:0x0bcd  */
    /* JADX WARN: Code duplicated, block: B:501:0x0bd2  */
    /* JADX WARN: Code duplicated, block: B:504:0x0bd9  */
    /* JADX WARN: Code duplicated, block: B:506:0x0bde  */
    /* JADX WARN: Code duplicated, block: B:508:0x0bea  */
    /* JADX WARN: Code duplicated, block: B:583:0x0748 A[EDGE_INSN: B:583:0x0748->B:283:0x0748 BREAK  A[LOOP:4: B:277:0x0729->B:281:0x073e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:584:0x0777 A[EDGE_INSN: B:584:0x0777->B:292:0x0777 BREAK  A[LOOP:5: B:285:0x0750->B:293:0x0779], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:586:0x07db A[EDGE_INSN: B:586:0x07db->B:309:0x07db BREAK  A[LOOP:7: B:303:0x07b9->B:307:0x07cf], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:592:0x0969 A[EDGE_INSN: B:592:0x0969->B:376:0x0969 BREAK  A[LOOP:11: B:363:0x08e0->B:365:0x08f4], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:616:0x06e6 A[ADDED_TO_REGION, EDGE_INSN: B:616:0x06e6->B:265:0x06e6 BREAK  A[LOOP:23: B:267:0x06f2->B:273:0x0710], REMOVE, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v19, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r25v5 */
    /* JADX WARN: Type inference failed for: r25v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r25v7 */
    /* JADX WARN: Type inference failed for: r25v9, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r28v5 */
    /* JADX WARN: Type inference failed for: r41v3 */
    /* JADX WARN: Type inference failed for: r41v4 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v44 */
    /* JADX WARN: Type inference failed for: r8v45 */
    /* JADX WARN: Type inference failed for: r8v46 */
    /* JADX WARN: Type inference failed for: r8v47 */
    /* JADX WARN: Type inference failed for: r9v2, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r9v20, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v21, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v39 */
    /* JADX WARN: Type inference failed for: r9v46 */
    /* JADX WARN: Type inference failed for: r9v47 */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i;
        Object obj3;
        boolean z;
        LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1 lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1;
        LazyLayoutMeasureScopeImpl lazyLayoutMeasureScopeImpl;
        ?? arrayList;
        IntRange intRange;
        LazyListState lazyListState;
        int i2;
        int i3;
        int i4;
        int i5;
        float f;
        float f2;
        float f3;
        float f4;
        int i6;
        float f5;
        int size;
        int i7;
        int i8;
        LazyListMeasuredItem lazyListMeasuredItem;
        int iMax;
        int i9;
        int i10;
        LazyLayoutMeasureScopeImpl lazyLayoutMeasureScopeImpl2;
        ArrayList arrayList2;
        int size2;
        ArrayList arrayList3;
        ?? r9;
        int size3;
        int iMax2;
        int i11;
        int iMin;
        int i12;
        int i13;
        int i14;
        ArrayList arrayList4;
        int size4;
        int i15;
        ?? arrayList5;
        int size5;
        int iMax3;
        int i16;
        boolean z2;
        int iM600constrainWidthK40F9xA;
        int iM599constrainHeightK40F9xA;
        boolean z3;
        boolean z4;
        ArrayList arrayList6;
        int size6;
        int i17;
        int i18;
        ?? r10;
        int size7;
        int i19;
        int i20;
        int size8;
        int i21;
        boolean z5;
        MutableState mutableState;
        LazyListMeasuredItem lazyListMeasuredItem2;
        LazyListItemProviderImpl lazyListItemProviderImpl;
        Object obj4;
        LazyListMeasuredItem lazyListMeasuredItem3;
        int i22;
        LazyListMeasuredItem lazyListMeasuredItem4;
        int i23;
        float f6;
        LazyListMeasuredItem lazyListMeasuredItem5;
        ?? r14;
        Object obj5;
        LazyListMeasuredItem lazyListMeasuredItem6;
        Integer numValueOf;
        LazyListMeasuredItem lazyListMeasuredItem7;
        Integer numValueOf2;
        boolean z6;
        MeasureScope measureScope;
        int iIntValue;
        int iIntValue2;
        int size9;
        int i24;
        ?? r25;
        int i25;
        LazyListMeasureResult lazyListMeasureResult;
        LazyListMeasuredItem lazyListMeasuredItem8;
        LazyListMeasuredItem lazyListMeasuredItem9;
        int i26;
        MutableIntList mutableIntList;
        Object obj6;
        int i27;
        int i28;
        long jM144getMinSizeToFitDisappearingItemsYbymL2g;
        int iM599constrainHeightK40F9xA2;
        int size10;
        int i29;
        int size11;
        int[] iArr;
        int i30;
        int[] iArr2;
        int i31;
        int i32;
        int i33;
        int i34;
        int iIntValue3;
        int i35;
        int iIntValue4;
        int i36;
        TextRange textRangeM551boximpl;
        byte b = this.$r8$classId;
        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                ((Integer) obj2).getClass();
                KitKt.Rows((List) this.f$0, (ComposableLambdaImpl) this.f$1, (Composer) obj, Updater.updateChangedFlags(49));
                return unit;
            case 1:
                ((Integer) obj2).getClass();
                ImageKt.Canvas((Modifier) this.f$0, (Function1) this.f$1, (Composer) obj, Updater.updateChangedFlags(1));
                return unit;
            case 2:
                ((Integer) obj2).getClass();
                ((ContextMenuScope) this.f$0).Content$foundation((ContextMenuColors) this.f$1, (Composer) obj, Updater.updateChangedFlags(1));
                return unit;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                Ref$FloatRef ref$FloatRef = (Ref$FloatRef) this.f$0;
                ScrollScope scrollScope = (ScrollScope) this.f$1;
                float fFloatValue = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                float f7 = ref$FloatRef.element;
                ref$FloatRef.element = scrollScope.scrollBy(fFloatValue - f7) + f7;
                return unit;
            case 4:
                MeasurePolicy measurePolicy = (MeasurePolicy) this.f$0;
                ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) this.f$1;
                SubcomposeMeasureScope subcomposeMeasureScope = (SubcomposeMeasureScope) obj;
                Constraints constraints = (Constraints) obj2;
                long j = constraints.value;
                BoxWithConstraintsScopeImpl boxWithConstraintsScopeImpl = new BoxWithConstraintsScopeImpl();
                boxWithConstraintsScopeImpl.density = subcomposeMeasureScope;
                boxWithConstraintsScopeImpl.constraints = j;
                VarHandle.storeStoreFence();
                KitKt$$ExternalSyntheticLambda27 kitKt$$ExternalSyntheticLambda27 = new KitKt$$ExternalSyntheticLambda27((byte) 5);
                kitKt$$ExternalSyntheticLambda27.f$1 = composableLambdaImpl;
                kitKt$$ExternalSyntheticLambda27.f$0 = boxWithConstraintsScopeImpl;
                VarHandle.storeStoreFence();
                return measurePolicy.mo11measure3p2s80s(subcomposeMeasureScope, subcomposeMeasureScope.subcompose(unit, new ComposableLambdaImpl(-431986394, kitKt$$ExternalSyntheticLambda27, true)), constraints.value);
            case 5:
                ComposableLambdaImpl composableLambdaImpl2 = (ComposableLambdaImpl) this.f$1;
                BoxWithConstraintsScopeImpl boxWithConstraintsScopeImpl2 = (BoxWithConstraintsScopeImpl) this.f$0;
                Composer composer = (Composer) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (composerImpl.shouldExecute((iIntValue5 & 3) != 2, iIntValue5 & 1)) {
                    composableLambdaImpl2.invoke((Object) boxWithConstraintsScopeImpl2, (Object) composerImpl, (Object) 0);
                } else {
                    composerImpl.skipToGroupEnd();
                }
                return unit;
            case 6:
                LazyLayoutItemContentFactory lazyLayoutItemContentFactory = (LazyLayoutItemContentFactory) this.f$0;
                LazyLayoutItemContentFactory.CachedItemContent cachedItemContent = (LazyLayoutItemContentFactory.CachedItemContent) this.f$1;
                Object obj7 = cachedItemContent.key;
                Composer composer2 = (Composer) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (composerImpl2.shouldExecute((iIntValue6 & 3) != 2, iIntValue6 & 1)) {
                    LazyListItemProviderImpl lazyListItemProviderImpl2 = (LazyListItemProviderImpl) lazyLayoutItemContentFactory.itemProvider.invoke();
                    int index = cachedItemContent.index;
                    if (index >= lazyListItemProviderImpl2.getItemCount() || !lazyListItemProviderImpl2.getKey(index).equals(obj7)) {
                        index = lazyListItemProviderImpl2.keyIndexMap.getIndex(obj7);
                        i = -1;
                        if (index != -1) {
                            cachedItemContent.index = index;
                        }
                    } else {
                        i = -1;
                    }
                    if (index != i) {
                        composerImpl2.startReplaceGroup(-1664741271);
                        LazyLayoutKt.m145SkippableItemJVlU9Rs(lazyListItemProviderImpl2, lazyLayoutItemContentFactory.saveableStateHolder, index, obj7, composerImpl2, 0);
                        obj3 = obj7;
                        z = false;
                    } else {
                        obj3 = obj7;
                        z = false;
                        composerImpl2.startReplaceGroup(-1668376610);
                    }
                    composerImpl2.end(z);
                    boolean zChangedInstance = composerImpl2.changedInstance(cachedItemContent);
                    Object objRememberedValue = composerImpl2.rememberedValue();
                    Object obj8 = objRememberedValue;
                    if (zChangedInstance || objRememberedValue == neverEqualPolicy) {
                        TextKt$$ExternalSyntheticLambda5 textKt$$ExternalSyntheticLambda5 = new TextKt$$ExternalSyntheticLambda5((byte) 8);
                        textKt$$ExternalSyntheticLambda5.f$0 = cachedItemContent;
                        VarHandle.storeStoreFence();
                        composerImpl2.updateRememberedValue(textKt$$ExternalSyntheticLambda5);
                        obj8 = textKt$$ExternalSyntheticLambda5;
                    }
                    Updater.DisposableEffect(obj3, (Function1) obj8, composerImpl2);
                } else {
                    composerImpl2.skipToGroupEnd();
                }
                return unit;
            case 7:
                LazyLayoutItemContentFactory lazyLayoutItemContentFactory2 = (LazyLayoutItemContentFactory) this.f$0;
                LazyListKt$rememberLazyListMeasurePolicy$1$1 lazyListKt$rememberLazyListMeasurePolicy$1$1 = (LazyListKt$rememberLazyListMeasurePolicy$1$1) this.f$1;
                SubcomposeMeasureScope subcomposeMeasureScope2 = (SubcomposeMeasureScope) obj;
                LazyLayoutMeasureScopeImpl lazyLayoutMeasureScopeImpl3 = new LazyLayoutMeasureScopeImpl();
                lazyLayoutMeasureScopeImpl3.itemContentFactory = lazyLayoutItemContentFactory2;
                lazyLayoutMeasureScopeImpl3.subcomposeMeasureScope = subcomposeMeasureScope2;
                lazyLayoutMeasureScopeImpl3.itemProvider = (LazyListItemProviderImpl) lazyLayoutItemContentFactory2.itemProvider.invoke();
                IntObjectMapKt.mutableIntObjectMapOf();
                lazyLayoutMeasureScopeImpl3.measurablesCache = new MutableIntObjectMap();
                VarHandle.storeStoreFence();
                long j2 = ((Constraints) obj2).value;
                lazyListKt$rememberLazyListMeasurePolicy$1$1.getClass();
                Arrangement$Vertical arrangement$Vertical = lazyListKt$rememberLazyListMeasurePolicy$1$1.$verticalArrangement;
                PaddingValuesImpl paddingValuesImpl = lazyListKt$rememberLazyListMeasurePolicy$1$1.$contentPadding;
                LazyListState lazyListState2 = lazyListKt$rememberLazyListMeasurePolicy$1$1.$state;
                MutableState mutableState2 = lazyListState2.measurementScopeInvalidator;
                Cache.RealCacheRequest realCacheRequest = lazyListState2.scrollPosition;
                mutableState2.getValue();
                boolean z7 = lazyListState2.hasLookaheadOccurred || subcomposeMeasureScope2.isLookingAhead();
                ImageKt.m41checkScrollableContainerConstraintsK40F9xA(j2, Orientation.Vertical);
                int iMo73roundToPx0680j_4 = subcomposeMeasureScope2.mo73roundToPx0680j_4(paddingValuesImpl.mo107calculateLeftPaddingu2uoSUM(subcomposeMeasureScope2.getLayoutDirection()));
                int iMo73roundToPx0680j_5 = subcomposeMeasureScope2.mo73roundToPx0680j_4(paddingValuesImpl.mo108calculateRightPaddingu2uoSUM(subcomposeMeasureScope2.getLayoutDirection()));
                int iMo73roundToPx0680j_6 = subcomposeMeasureScope2.mo73roundToPx0680j_4(paddingValuesImpl.top);
                int iMo73roundToPx0680j_7 = subcomposeMeasureScope2.mo73roundToPx0680j_4(paddingValuesImpl.bottom) + iMo73roundToPx0680j_6;
                int i37 = iMo73roundToPx0680j_5 + iMo73roundToPx0680j_4;
                int i38 = iMo73roundToPx0680j_7 - iMo73roundToPx0680j_6;
                long jM601offsetNN6EwU = ConstraintsKt.m601offsetNN6EwU(j2, -i37, -iMo73roundToPx0680j_7);
                LazyListItemProviderImpl lazyListItemProviderImpl3 = (LazyListItemProviderImpl) lazyListKt$rememberLazyListMeasurePolicy$1$1.$itemProviderLambda.invoke();
                LazyItemScopeImpl lazyItemScopeImpl = lazyListItemProviderImpl3.itemScope;
                StatusLine statusLine = lazyListItemProviderImpl3.keyIndexMap;
                int iM593getMaxWidthimpl = Constraints.m593getMaxWidthimpl(jM601offsetNN6EwU);
                int iM592getMaxHeightimpl = Constraints.m592getMaxHeightimpl(jM601offsetNN6EwU);
                lazyItemScopeImpl.maxWidthState.setIntValue(iM593getMaxWidthimpl);
                lazyItemScopeImpl.maxHeightState.setIntValue(iM592getMaxHeightimpl);
                if (arrangement$Vertical != null) {
                    int iMo73roundToPx0680j_8 = subcomposeMeasureScope2.mo73roundToPx0680j_4(arrangement$Vertical.mo97getSpacingD9Ej5fM());
                    int itemCount = lazyListItemProviderImpl3.getItemCount();
                    int iM592getMaxHeightimpl2 = Constraints.m592getMaxHeightimpl(j2) - iMo73roundToPx0680j_7;
                    long j3 = (((long) iMo73roundToPx0680j_4) << 32) | (((long) iMo73roundToPx0680j_6) & 4294967295L);
                    BiasAlignment.Horizontal horizontal = lazyListKt$rememberLazyListMeasurePolicy$1$1.$horizontalAlignment;
                    LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1 lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$2 = new LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1();
                    lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$2.$this_LazyLayoutMeasurePolicy = lazyLayoutMeasureScopeImpl3;
                    lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$2.$itemsCount = itemCount;
                    lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$2.$spaceBetweenItems = iMo73roundToPx0680j_8;
                    lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$2.$horizontalAlignment = horizontal;
                    lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$2.$beforeContentPadding = iMo73roundToPx0680j_6;
                    lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$2.$afterContentPadding = i38;
                    lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$2.$visualItemOffset = j3;
                    lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$2.$state = lazyListState2;
                    lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$2.placeablesCache = new MutableIntObjectMap();
                    lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$2.itemProvider = lazyListItemProviderImpl3;
                    lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$2.measureScope = lazyLayoutMeasureScopeImpl3;
                    lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$2.childConstraints = ConstraintsKt.Constraints$default(Constraints.m593getMaxWidthimpl(jM601offsetNN6EwU), Integer.MAX_VALUE, 5);
                    VarHandle.storeStoreFence();
                    Snapshot currentThreadSnapshot = SnapshotId_jvmKt.getCurrentThreadSnapshot();
                    Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
                    Snapshot snapshotMakeCurrentNonObservable = SnapshotId_jvmKt.makeCurrentNonObservable(currentThreadSnapshot);
                    try {
                        int intValue = ((ParcelableSnapshotMutableIntState) realCacheRequest.editor).getIntValue();
                        int iFindIndexByKey = LazyLayoutKt.findIndexByKey(lazyListItemProviderImpl3, realCacheRequest.body, intValue);
                        if (intValue != iFindIndexByKey) {
                            lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$2;
                            ((ParcelableSnapshotMutableIntState) realCacheRequest.editor).setIntValue(iFindIndexByKey);
                            LazyLayoutNearestRangeState lazyLayoutNearestRangeState = (LazyLayoutNearestRangeState) realCacheRequest.this$0;
                            lazyLayoutMeasureScopeImpl = lazyLayoutMeasureScopeImpl3;
                            if (intValue != lazyLayoutNearestRangeState.lastFirstVisibleItem) {
                                lazyLayoutNearestRangeState.lastFirstVisibleItem = intValue;
                                int i39 = (intValue / 30) * 30;
                                lazyLayoutNearestRangeState.value$delegate.setValue(UnsignedKt.until(Math.max(i39 - 100, 0), i39 + 130));
                            }
                        } else {
                            lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$2;
                            lazyLayoutMeasureScopeImpl = lazyLayoutMeasureScopeImpl3;
                        }
                        int intValue2 = ((ParcelableSnapshotMutableIntState) realCacheRequest.cacheOut).getIntValue();
                        SnapshotId_jvmKt.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
                        LazyLayoutPinnedItemList lazyLayoutPinnedItemList = lazyListState2.pinnedItems;
                        LazyLayoutBeyondBoundsInfo lazyLayoutBeyondBoundsInfo = lazyListState2.beyondBoundsInfo;
                        MutableVector mutableVector = lazyLayoutBeyondBoundsInfo.beyondBoundsItems;
                        boolean z8 = mutableVector.size != 0;
                        ?? r11 = EmptyList.INSTANCE;
                        if (z8 || !lazyLayoutPinnedItemList.items.isEmpty()) {
                            arrayList = new ArrayList();
                            if (lazyLayoutBeyondBoundsInfo.beyondBoundsItems.size != 0) {
                                int i40 = mutableVector.size;
                                if (i40 != 0) {
                                    Object[] objArr = mutableVector.content;
                                    int i41 = ((LazyLayoutBeyondBoundsInfo.Interval) objArr[0]).start;
                                    int i42 = 0;
                                    while (i42 < i40) {
                                        int i43 = i42;
                                        int i44 = ((LazyLayoutBeyondBoundsInfo.Interval) objArr[i42]).start;
                                        if (i44 < i41) {
                                            i41 = i44;
                                        }
                                        i42 = i43 + 1;
                                    }
                                    if (i41 < 0) {
                                        InlineClassHelperKt.throwIllegalArgumentException("negative minIndex");
                                    }
                                    int i45 = mutableVector.size;
                                    if (i45 != 0) {
                                        Object[] objArr2 = mutableVector.content;
                                        int i46 = ((LazyLayoutBeyondBoundsInfo.Interval) objArr2[0]).end;
                                        int i47 = 0;
                                        while (i47 < i45) {
                                            Object[] objArr3 = objArr2;
                                            int i48 = ((LazyLayoutBeyondBoundsInfo.Interval) objArr2[i47]).end;
                                            if (i48 > i46) {
                                                i46 = i48;
                                            }
                                            i47++;
                                            objArr2 = objArr3;
                                        }
                                        intRange = new IntRange(i41, Math.min(i46, lazyListItemProviderImpl3.getItemCount() - 1), 1);
                                    } else {
                                        ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m("MutableVector is empty.");
                                    }
                                } else {
                                    ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m("MutableVector is empty.");
                                }
                            } else {
                                intRange = IntRange.EMPTY;
                            }
                            int size12 = lazyLayoutPinnedItemList.items.size();
                            for (int i49 = 0; i49 < size12; i49++) {
                                LazyLayoutPinnableItem lazyLayoutPinnableItem = (LazyLayoutPinnableItem) lazyLayoutPinnedItemList.get(i49);
                                int iFindIndexByKey2 = LazyLayoutKt.findIndexByKey(lazyListItemProviderImpl3, lazyLayoutPinnableItem.key, lazyLayoutPinnableItem.index);
                                int i50 = intRange.first;
                                if ((iFindIndexByKey2 > intRange.last || i50 > iFindIndexByKey2) && iFindIndexByKey2 >= 0 && iFindIndexByKey2 < lazyListItemProviderImpl3.getItemCount()) {
                                    arrayList.add(Integer.valueOf(iFindIndexByKey2));
                                }
                            }
                            int i51 = intRange.first;
                            int i52 = intRange.last;
                            if (i51 <= i52) {
                                while (true) {
                                    arrayList.add(Integer.valueOf(i51));
                                    if (i51 == i52) {
                                        break;
                                    }
                                    i51++;
                                }
                            }
                        } else {
                            intValue2 = intValue2;
                            arrayList = r11;
                            r11 = arrayList;
                        }
                        float fFloatValue2 = (subcomposeMeasureScope2.isLookingAhead() || !z7) ? lazyListState2.scrollToBeConsumed : ((Number) ((AnimationState) lazyListState2._lazyLayoutScrollDeltaBetweenPasses.referenceQueue).value$delegate.getValue()).floatValue();
                        LazyLayoutItemAnimator lazyLayoutItemAnimator = lazyListState2.itemAnimator;
                        boolean zIsLookingAhead = subcomposeMeasureScope2.isLookingAhead();
                        CoroutineScope coroutineScope = lazyListKt$rememberLazyListMeasurePolicy$1$1.$coroutineScope;
                        MutableState mutableState3 = lazyListState2.placementScopeInvalidator;
                        GraphicsContext graphicsContext = lazyListKt$rememberLazyListMeasurePolicy$1$1.$graphicsContext;
                        DummyHandle dummyHandle = lazyListKt$rememberLazyListMeasurePolicy$1$1.$stickyItemsPlacement;
                        if (iMo73roundToPx0680j_6 < 0) {
                            InlineClassHelperKt.throwIllegalArgumentException("invalid beforeContentPadding");
                        }
                        if (i38 < 0) {
                            InlineClassHelperKt.throwIllegalArgumentException("invalid afterContentPadding");
                        }
                        EmptyMap emptyMap = EmptyMap.INSTANCE;
                        float f8 = fFloatValue2;
                        if (itemCount <= 0) {
                            int iM595getMinWidthimpl = Constraints.m595getMinWidthimpl(jM601offsetNN6EwU);
                            int iM594getMinHeightimpl = Constraints.m594getMinHeightimpl(jM601offsetNN6EwU);
                            lazyLayoutItemAnimator.onMeasured(0, iM595getMinWidthimpl, iM594getMinHeightimpl, new ArrayList(), statusLine, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1, zIsLookingAhead, z7, 0, 0, coroutineScope, graphicsContext);
                            LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1 lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$3 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1;
                            if (!zIsLookingAhead) {
                                long jM144getMinSizeToFitDisappearingItemsYbymL2g2 = lazyLayoutItemAnimator.m144getMinSizeToFitDisappearingItemsYbymL2g();
                                if (!IntSize.m621equalsimpl0(jM144getMinSizeToFitDisappearingItemsYbymL2g2, 0L)) {
                                    iM595getMinWidthimpl = ConstraintsKt.m600constrainWidthK40F9xA(jM601offsetNN6EwU, (int) (jM144getMinSizeToFitDisappearingItemsYbymL2g2 >> 32));
                                    iM594getMinHeightimpl = ConstraintsKt.m599constrainHeightK40F9xA(jM601offsetNN6EwU, (int) (jM144getMinSizeToFitDisappearingItemsYbymL2g2 & 4294967295L));
                                }
                            }
                            lazyListMeasureResult = new LazyListMeasureResult(null, 0, false, 0.0f, subcomposeMeasureScope2.layout(ConstraintsKt.m600constrainWidthK40F9xA(j2, iM595getMinWidthimpl + i37), ConstraintsKt.m599constrainHeightK40F9xA(j2, iM594getMinHeightimpl + iMo73roundToPx0680j_7), emptyMap, new BasicTextKt$$ExternalSyntheticLambda3((byte) 10)), 0.0f, false, coroutineScope, lazyLayoutMeasureScopeImpl, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$3.childConstraints, r11, -iMo73roundToPx0680j_6, iM592getMaxHeightimpl2 + i38, 0, Orientation.Vertical, i38, iMo73roundToPx0680j_8);
                            measureScope = subcomposeMeasureScope2;
                            lazyListState = lazyListState2;
                        } else {
                            int i53 = iFindIndexByKey;
                            LazyLayoutMeasureScopeImpl lazyLayoutMeasureScopeImpl4 = lazyLayoutMeasureScopeImpl;
                            LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1 lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$4 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1;
                            if (i53 >= itemCount) {
                                i53 = itemCount - 1;
                                intValue2 = 0;
                            }
                            int iRound = Math.round(f8);
                            int i54 = intValue2 - iRound;
                            if (i53 == 0 && i54 < 0) {
                                iRound += i54;
                                i54 = 0;
                            }
                            ArrayDeque arrayDeque = new ArrayDeque();
                            int i55 = -iMo73roundToPx0680j_6;
                            int i56 = i55 + (iMo73roundToPx0680j_8 < 0 ? iMo73roundToPx0680j_8 : 0);
                            int i57 = i54 + i56;
                            int i58 = i53;
                            int i59 = i57;
                            lazyListState = lazyListState2;
                            int iMax4 = 0;
                            while (i59 < 0 && i58 > 0) {
                                SubcomposeMeasureScope subcomposeMeasureScope3 = subcomposeMeasureScope2;
                                int i60 = i58 - 1;
                                long j4 = jM601offsetNN6EwU;
                                LazyListMeasuredItem lazyListMeasuredItemM139getAndMeasure0kLqBqw = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$4.m139getAndMeasure0kLqBqw(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$4.childConstraints, i60);
                                arrayDeque.add(0, lazyListMeasuredItemM139getAndMeasure0kLqBqw);
                                iMax4 = Math.max(iMax4, lazyListMeasuredItemM139getAndMeasure0kLqBqw.crossAxisSize);
                                i59 += lazyListMeasuredItemM139getAndMeasure0kLqBqw.mainAxisSizeWithSpacings;
                                i58 = i60;
                                subcomposeMeasureScope2 = subcomposeMeasureScope3;
                                jM601offsetNN6EwU = j4;
                            }
                            SubcomposeMeasureScope subcomposeMeasureScope4 = subcomposeMeasureScope2;
                            long j5 = jM601offsetNN6EwU;
                            if (i59 < i56) {
                                iRound -= i56 - i59;
                                i59 = i56;
                            }
                            int i61 = iRound;
                            int i62 = i59 - i56;
                            int i63 = iM592getMaxHeightimpl2 + i38;
                            int i64 = i63 < 0 ? 0 : i63;
                            int i65 = iMax4;
                            int i66 = -i62;
                            int i67 = i58;
                            int i68 = 0;
                            boolean z9 = false;
                            while (i68 < arrayDeque.size) {
                                if (i66 >= i64) {
                                    arrayDeque.removeAt(i68);
                                    z9 = true;
                                } else {
                                    i67++;
                                    i66 += ((LazyListMeasuredItem) arrayDeque.get(i68)).mainAxisSizeWithSpacings;
                                    i68++;
                                }
                            }
                            int iMax5 = i65;
                            int i69 = i67;
                            int i70 = i62;
                            boolean z10 = z9;
                            while (i69 < itemCount && (i66 < i64 || i66 <= 0 || arrayDeque.isEmpty())) {
                                int i71 = i64;
                                EmptyMap emptyMap2 = emptyMap;
                                LazyListMeasuredItem lazyListMeasuredItemM139getAndMeasure0kLqBqw2 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$4.m139getAndMeasure0kLqBqw(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$4.childConstraints, i69);
                                int i72 = lazyListMeasuredItemM139getAndMeasure0kLqBqw2.mainAxisSizeWithSpacings;
                                int i73 = i66 + i72;
                                if (i73 <= i56) {
                                    i36 = i73;
                                    if (i69 != itemCount - 1) {
                                        i70 -= i72;
                                        i58 = i69 + 1;
                                        z10 = true;
                                    }
                                    i69++;
                                    i64 = i71;
                                    i66 = i36;
                                    emptyMap = emptyMap2;
                                } else {
                                    i36 = i73;
                                }
                                int iMax6 = Math.max(iMax5, lazyListMeasuredItemM139getAndMeasure0kLqBqw2.crossAxisSize);
                                arrayDeque.addLast(lazyListMeasuredItemM139getAndMeasure0kLqBqw2);
                                iMax5 = iMax6;
                                i69++;
                                i64 = i71;
                                i66 = i36;
                                emptyMap = emptyMap2;
                            }
                            EmptyMap emptyMap3 = emptyMap;
                            if (i66 < iM592getMaxHeightimpl2) {
                                int i74 = iM592getMaxHeightimpl2 - i66;
                                int i75 = i66 + i74;
                                int i76 = i70 - i74;
                                while (i76 < iMo73roundToPx0680j_6 && i58 > 0) {
                                    int i77 = i75;
                                    int i78 = i58 - 1;
                                    int i79 = i76;
                                    LazyListMeasuredItem lazyListMeasuredItemM139getAndMeasure0kLqBqw3 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$4.m139getAndMeasure0kLqBqw(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$4.childConstraints, i78);
                                    arrayDeque.add(0, lazyListMeasuredItemM139getAndMeasure0kLqBqw3);
                                    iMax5 = Math.max(iMax5, lazyListMeasuredItemM139getAndMeasure0kLqBqw3.crossAxisSize);
                                    i76 = i79 + lazyListMeasuredItemM139getAndMeasure0kLqBqw3.mainAxisSizeWithSpacings;
                                    i58 = i78;
                                    i69 = i69;
                                    i75 = i77;
                                }
                                int i80 = i75;
                                i70 = i76;
                                i2 = i69;
                                i3 = i74 + i61;
                                if (i70 < 0) {
                                    i3 += i70;
                                    i66 = i80 + i70;
                                    i4 = i58;
                                    i5 = 0;
                                } else {
                                    i66 = i80;
                                }
                                int i81 = iMax5;
                                if (Integer.signum(Math.round(f8)) == Integer.signum(i3) || Math.abs(Math.round(f8)) < Math.abs(i3)) {
                                    f = f8;
                                } else {
                                    f = i3;
                                }
                                f2 = f8 - f;
                                f3 = 0.0f;
                                if (zIsLookingAhead && i3 > i61 && f2 <= 0.0f) {
                                    f3 = (i3 - i61) + f2;
                                }
                                f4 = f3;
                                if (i5 < 0) {
                                    InlineClassHelperKt.throwIllegalArgumentException("negative currentFirstItemScrollOffset");
                                }
                                i6 = -i5;
                                LazyListMeasuredItem lazyListMeasuredItem10 = (LazyListMeasuredItem) arrayDeque.first();
                                if (iMo73roundToPx0680j_6 > 0 || iMo73roundToPx0680j_8 < 0) {
                                    f5 = f4;
                                    size = arrayDeque.getSize();
                                    i7 = i6;
                                    i8 = 0;
                                    while (i8 < size) {
                                        int i82 = size;
                                        int i83 = ((LazyListMeasuredItem) arrayDeque.get(i8)).mainAxisSizeWithSpacings;
                                        if (i5 != 0 || i83 > i5 || i8 == arrayDeque.getSize() - 1) {
                                            break;
                                        }
                                        i5 -= i83;
                                        i8++;
                                        lazyListMeasuredItem10 = (LazyListMeasuredItem) arrayDeque.get(i8);
                                        size = i82;
                                    }
                                } else {
                                    f5 = f4;
                                    i7 = i6;
                                }
                                int i84 = i5;
                                lazyListMeasuredItem = lazyListMeasuredItem10;
                                iMax = Math.max(0, i4);
                                i9 = i4 - 1;
                                if (iMax <= i9) {
                                    arrayList2 = null;
                                    while (true) {
                                        if (arrayList2 == null) {
                                            arrayList2 = new ArrayList();
                                        }
                                        i10 = itemCount;
                                        lazyLayoutMeasureScopeImpl2 = lazyLayoutMeasureScopeImpl4;
                                        arrayList2.add(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$4.m139getAndMeasure0kLqBqw(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$4.childConstraints, i9));
                                        if (i9 != iMax) {
                                            break;
                                        }
                                        i9--;
                                        itemCount = i10;
                                        lazyLayoutMeasureScopeImpl4 = lazyLayoutMeasureScopeImpl2;
                                    }
                                } else {
                                    i10 = itemCount;
                                    lazyLayoutMeasureScopeImpl2 = lazyLayoutMeasureScopeImpl4;
                                    arrayList2 = null;
                                }
                                size2 = arrayList.size() - 1;
                                if (size2 >= 0) {
                                    while (true) {
                                        i35 = size2 - 1;
                                        iIntValue4 = ((Number) arrayList.get(size2)).intValue();
                                        if (iIntValue4 >= iMax) {
                                            if (arrayList2 == null) {
                                                arrayList2 = new ArrayList();
                                            }
                                            arrayList2.add(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$4.m139getAndMeasure0kLqBqw(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$4.childConstraints, iIntValue4));
                                        }
                                        if (i35 < 0) {
                                            break;
                                        }
                                        size2 = i35;
                                        lazyListItemProviderImpl3 = lazyListItemProviderImpl3;
                                        iMax = iMax;
                                    }
                                } else {
                                    lazyListItemProviderImpl3 = lazyListItemProviderImpl3;
                                }
                                arrayList3 = arrayList2;
                                r9 = arrayList3;
                                if (arrayList3 == null) {
                                    r9 = r11;
                                }
                                size3 = r9.size();
                                iMax2 = i81;
                                for (i11 = 0; i11 < size3; i11++) {
                                    iMax2 = Math.max(iMax2, ((LazyListMeasuredItem) r9.get(i11)).crossAxisSize);
                                }
                                iMin = Math.min(((LazyListMeasuredItem) CollectionsKt.last(arrayDeque)).index, i10 - 1);
                                i12 = ((LazyListMeasuredItem) CollectionsKt.last(arrayDeque)).index + 1;
                                if (i12 <= iMin) {
                                    arrayList4 = null;
                                    while (true) {
                                        if (arrayList4 == null) {
                                            arrayList4 = new ArrayList();
                                        }
                                        i13 = iMax2;
                                        i14 = i10;
                                        arrayList4.add(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$4.m139getAndMeasure0kLqBqw(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$4.childConstraints, i12));
                                        if (i12 != iMin) {
                                            break;
                                        }
                                        i12++;
                                        iMax2 = i13;
                                        i10 = i14;
                                        arrayList4 = arrayList4;
                                    }
                                } else {
                                    i13 = iMax2;
                                    i14 = i10;
                                    arrayList4 = null;
                                }
                                if (arrayList4 != null && ((LazyListMeasuredItem) CollectionsKt.last(arrayList4)).index > iMin) {
                                    iMin = ((LazyListMeasuredItem) CollectionsKt.last(arrayList4)).index;
                                }
                                size4 = arrayList.size();
                                i15 = 0;
                                arrayList5 = arrayList4;
                                while (i15 < size4) {
                                    iIntValue3 = ((Number) arrayList.get(i15)).intValue();
                                    if (iIntValue3 > iMin) {
                                        if (arrayList5 == 0) {
                                            arrayList5 = new ArrayList();
                                        }
                                        arrayList5.add(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$4.m139getAndMeasure0kLqBqw(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$4.childConstraints, iIntValue3));
                                    } else {
                                        arrayList5 = arrayList5;
                                    }
                                    i15++;
                                    iMin = iMin;
                                    size4 = size4;
                                    arrayList5 = arrayList5;
                                }
                                if (arrayList5 == 0) {
                                    arrayList5 = r11;
                                }
                                size5 = arrayList5.size();
                                iMax3 = i13;
                                for (i16 = 0; i16 < size5; i16++) {
                                    iMax3 = Math.max(iMax3, ((LazyListMeasuredItem) arrayList5.get(i16)).crossAxisSize);
                                }
                                if (!Intrinsics.areEqual(lazyListMeasuredItem, arrayDeque.first()) && r9.isEmpty() && arrayList5.isEmpty()) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                iM600constrainWidthK40F9xA = ConstraintsKt.m600constrainWidthK40F9xA(j5, iMax3);
                                iM599constrainHeightK40F9xA = ConstraintsKt.m599constrainHeightK40F9xA(j5, i66);
                                if (i66 < Math.min(iM599constrainHeightK40F9xA, iM592getMaxHeightimpl2)) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z3 && i7 != 0) {
                                    InlineClassHelperKt.throwIllegalStateException("non-zero itemsScrollOffset");
                                }
                                z4 = z2;
                                int i85 = i66;
                                arrayList6 = new ArrayList(arrayList5.size() + r9.size() + arrayDeque.getSize());
                                if (z3) {
                                    if (r9.isEmpty() || !arrayList5.isEmpty()) {
                                        InlineClassHelperKt.throwIllegalArgumentException("no extra items");
                                    }
                                    size11 = arrayDeque.getSize();
                                    iArr = new int[size11];
                                    for (i30 = 0; i30 < size11; i30++) {
                                        iArr[i30] = ((LazyListMeasuredItem) arrayDeque.get(i30)).size;
                                    }
                                    iArr2 = new int[size11];
                                    if (arrangement$Vertical != null) {
                                        arrangement$Vertical.arrange(lazyLayoutMeasureScopeImpl2, iM599constrainHeightK40F9xA, iArr, iArr2);
                                        IntRange intRange2 = new IntRange(0, size11 - 1, 1);
                                        i31 = intRange2.last;
                                        i32 = intRange2.step;
                                        if ((i32 > 0 && i31 >= 0) || (i32 < 0 && i31 <= 0)) {
                                            i33 = 0;
                                            while (true) {
                                                int i86 = iArr2[i33];
                                                i34 = i32;
                                                LazyListMeasuredItem lazyListMeasuredItem11 = (LazyListMeasuredItem) arrayDeque.get(i33);
                                                lazyListMeasuredItem11.position(i86, iM600constrainWidthK40F9xA, iM599constrainHeightK40F9xA);
                                                arrayList6.add(lazyListMeasuredItem11);
                                                if (i33 == i31) {
                                                    break;
                                                }
                                                i33 += i34;
                                                i32 = i34;
                                            }
                                        }
                                    } else {
                                        InlineClassHelperKt.throwIllegalArgumentExceptionForNullCheck("null verticalArrangement when isVertical == true");
                                        ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$3();
                                    }
                                } else {
                                    size6 = r9.size();
                                    i17 = i7;
                                    i18 = 0;
                                    while (i18 < size6) {
                                        r10 = r9;
                                        int i87 = size6;
                                        LazyListMeasuredItem lazyListMeasuredItem12 = (LazyListMeasuredItem) r10.get(i18);
                                        ?? r28 = r10;
                                        int i88 = i17 - lazyListMeasuredItem12.mainAxisSizeWithSpacings;
                                        lazyListMeasuredItem12.position(i88, iM600constrainWidthK40F9xA, iM599constrainHeightK40F9xA);
                                        arrayList6.add(lazyListMeasuredItem12);
                                        i18++;
                                        i17 = i88;
                                        size6 = i87;
                                        r10 = r28;
                                    }
                                    r10 = r9;
                                    size7 = arrayDeque.getSize();
                                    i19 = i7;
                                    i20 = 0;
                                    while (i20 < size7) {
                                        int i89 = size7;
                                        LazyListMeasuredItem lazyListMeasuredItem13 = (LazyListMeasuredItem) arrayDeque.get(i20);
                                        lazyListMeasuredItem13.position(i19, iM600constrainWidthK40F9xA, iM599constrainHeightK40F9xA);
                                        arrayList6.add(lazyListMeasuredItem13);
                                        i19 += lazyListMeasuredItem13.mainAxisSizeWithSpacings;
                                        i20++;
                                        size7 = i89;
                                    }
                                    size8 = arrayList5.size();
                                    i21 = 0;
                                    while (i21 < size8) {
                                        int i90 = size8;
                                        LazyListMeasuredItem lazyListMeasuredItem14 = (LazyListMeasuredItem) arrayList5.get(i21);
                                        lazyListMeasuredItem14.position(i19, iM600constrainWidthK40F9xA, iM599constrainHeightK40F9xA);
                                        arrayList6.add(lazyListMeasuredItem14);
                                        i19 += lazyListMeasuredItem14.mainAxisSizeWithSpacings;
                                        i21++;
                                        size8 = i90;
                                    }
                                }
                                lazyLayoutItemAnimator.onMeasured((int) f, iM600constrainWidthK40F9xA, iM599constrainHeightK40F9xA, arrayList6, statusLine, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$4, zIsLookingAhead, z7, i84, i85, coroutineScope, graphicsContext);
                                if (zIsLookingAhead) {
                                    z5 = zIsLookingAhead;
                                    mutableState = mutableState3;
                                    lazyListMeasuredItem2 = lazyListMeasuredItem;
                                    lazyListItemProviderImpl = lazyListItemProviderImpl3;
                                } else {
                                    lazyListMeasuredItem2 = lazyListMeasuredItem;
                                    lazyListItemProviderImpl = lazyListItemProviderImpl3;
                                    jM144getMinSizeToFitDisappearingItemsYbymL2g = lazyLayoutItemAnimator.m144getMinSizeToFitDisappearingItemsYbymL2g();
                                    mutableState = mutableState3;
                                    if (!IntSize.m621equalsimpl0(jM144getMinSizeToFitDisappearingItemsYbymL2g, 0L)) {
                                        iM600constrainWidthK40F9xA = ConstraintsKt.m600constrainWidthK40F9xA(j5, Math.max(iM600constrainWidthK40F9xA, (int) (jM144getMinSizeToFitDisappearingItemsYbymL2g >> 32)));
                                        iM599constrainHeightK40F9xA2 = ConstraintsKt.m599constrainHeightK40F9xA(j5, Math.max(iM599constrainHeightK40F9xA, (int) (jM144getMinSizeToFitDisappearingItemsYbymL2g & 4294967295L)));
                                        if (iM599constrainHeightK40F9xA2 != iM599constrainHeightK40F9xA) {
                                            size10 = arrayList6.size();
                                            for (i29 = 0; i29 < size10; i29++) {
                                                z5 = zIsLookingAhead;
                                                LazyListMeasuredItem lazyListMeasuredItem15 = (LazyListMeasuredItem) arrayList6.get(i29);
                                                lazyListMeasuredItem15.mainAxisLayoutSize = iM599constrainHeightK40F9xA2;
                                                lazyListMeasuredItem15.maxMainAxisOffset = lazyListMeasuredItem15.afterContentPadding + iM599constrainHeightK40F9xA2;
                                            }
                                            z5 = zIsLookingAhead;
                                        }
                                        z5 = zIsLookingAhead;
                                        iM599constrainHeightK40F9xA = iM599constrainHeightK40F9xA2;
                                    }
                                }
                                z5 = zIsLookingAhead;
                                if (arrayDeque.isEmpty()) {
                                    obj4 = null;
                                } else {
                                    obj4 = arrayDeque.elementData[arrayDeque.head];
                                }
                                lazyListMeasuredItem3 = (LazyListMeasuredItem) obj4;
                                if (lazyListMeasuredItem3 != null) {
                                    i22 = lazyListMeasuredItem3.index;
                                } else {
                                    i22 = 0;
                                }
                                lazyListMeasuredItem4 = (LazyListMeasuredItem) arrayDeque.lastOrNull();
                                if (lazyListMeasuredItem4 != null) {
                                    i23 = lazyListMeasuredItem4.index;
                                } else {
                                    i23 = 0;
                                }
                                lazyListItemProviderImpl.intervalContent.getClass();
                                MutableIntList mutableIntList2 = IntListKt.EmptyIntList;
                                if (dummyHandle != null || arrayList6.isEmpty() || (i26 = mutableIntList2._size) == 0) {
                                    f6 = f;
                                    lazyListMeasuredItem5 = lazyListMeasuredItem2;
                                    r14 = r11;
                                } else {
                                    if (i23 - i22 < 0 || i26 == 0) {
                                        mutableIntList = mutableIntList2;
                                    } else {
                                        IntRange intRangeUntil = UnsignedKt.until(0, i26);
                                        int i91 = intRangeUntil.first;
                                        int i92 = intRangeUntil.last;
                                        if (i91 <= i92) {
                                            i28 = -1;
                                            while (mutableIntList2.get(i91) <= i22) {
                                                i28 = mutableIntList2.get(i91);
                                                if (i91 == i92) {
                                                    break;
                                                }
                                                i91++;
                                            }
                                            i27 = -1;
                                        } else {
                                            i27 = -1;
                                            i28 = -1;
                                        }
                                        if (i28 == i27) {
                                            mutableIntList = IntListKt.EmptyIntList;
                                        } else {
                                            mutableIntList = new MutableIntList(1);
                                            mutableIntList.add(i28);
                                        }
                                    }
                                    ArrayList arrayList7 = new ArrayList();
                                    ArrayList arrayList8 = new ArrayList(arrayList6.size());
                                    int size13 = arrayList6.size();
                                    int i93 = 0;
                                    while (i93 < size13) {
                                        float f9 = f;
                                        Object obj9 = arrayList6.get(i93);
                                        LazyListMeasuredItem lazyListMeasuredItem16 = lazyListMeasuredItem2;
                                        int i94 = ((LazyListMeasuredItem) obj9).index;
                                        int i95 = size13;
                                        int[] iArr3 = mutableIntList2.content;
                                        int i96 = mutableIntList2._size;
                                        MutableIntList mutableIntList3 = mutableIntList2;
                                        int i97 = 0;
                                        while (i97 < i96) {
                                            int i98 = i97;
                                            if (iArr3[i98] == i94) {
                                                arrayList8.add(obj9);
                                                break;
                                            }
                                            i97 = i98 + 1;
                                        }
                                        i93++;
                                        f = f9;
                                        lazyListMeasuredItem2 = lazyListMeasuredItem16;
                                        size13 = i95;
                                        mutableIntList2 = mutableIntList3;
                                    }
                                    f6 = f;
                                    lazyListMeasuredItem5 = lazyListMeasuredItem2;
                                    int[] iArr4 = mutableIntList.content;
                                    int i99 = mutableIntList._size;
                                    int i100 = 0;
                                    while (i100 < i99) {
                                        int i101 = iArr4[i100];
                                        int size14 = arrayList6.size();
                                        int i102 = i99;
                                        int i103 = 0;
                                        int i104 = 0;
                                        while (true) {
                                            if (i103 >= size14) {
                                                i104 = -1;
                                                break;
                                            }
                                            Object obj10 = arrayList6.get(i103);
                                            int i105 = i103 + 1;
                                            if (((LazyListMeasuredItem) obj10).index == i101) {
                                                break;
                                            }
                                            i104++;
                                            i103 = i105;
                                        }
                                        LazyListMeasuredItem lazyListMeasuredItemM139getAndMeasure0kLqBqw4 = i104 == -1 ? lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$4.m139getAndMeasure0kLqBqw(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$4.childConstraints, i101) : (LazyListMeasuredItem) arrayList6.remove(i104);
                                        int i106 = lazyListMeasuredItemM139getAndMeasure0kLqBqw4.mainAxisSizeWithSpacings;
                                        int iM141getOffsetBjo55l4 = i104 == -1 ? Integer.MIN_VALUE : (int) (lazyListMeasuredItemM139getAndMeasure0kLqBqw4.m141getOffsetBjo55l4(0) & 4294967295L);
                                        int size15 = arrayList8.size();
                                        ArrayList arrayList9 = arrayList7;
                                        int i107 = 0;
                                        while (true) {
                                            if (i107 >= size15) {
                                                obj6 = null;
                                                break;
                                            }
                                            obj6 = arrayList8.get(i107);
                                            int i108 = i107;
                                            if (((LazyListMeasuredItem) obj6).index != i101) {
                                                break;
                                            }
                                            i107 = i108 + 1;
                                        }
                                        LazyListMeasuredItem lazyListMeasuredItem17 = (LazyListMeasuredItem) obj6;
                                        int iM141getOffsetBjo55l5 = lazyListMeasuredItem17 != null ? (int) (lazyListMeasuredItem17.m141getOffsetBjo55l4(0) & 4294967295L) : Integer.MIN_VALUE;
                                        int iMax7 = iM141getOffsetBjo55l4 == Integer.MIN_VALUE ? i55 : Math.max(i55, iM141getOffsetBjo55l4);
                                        if (iM141getOffsetBjo55l5 != Integer.MIN_VALUE) {
                                            iMax7 = Math.min(iMax7, iM141getOffsetBjo55l5 - i106);
                                        }
                                        lazyListMeasuredItemM139getAndMeasure0kLqBqw4.nonScrollableItem = true;
                                        lazyListMeasuredItemM139getAndMeasure0kLqBqw4.position(iMax7, iM600constrainWidthK40F9xA, iM599constrainHeightK40F9xA);
                                        arrayList9.add(lazyListMeasuredItemM139getAndMeasure0kLqBqw4);
                                        i100++;
                                        arrayList8 = arrayList8;
                                        iArr4 = iArr4;
                                        arrayList7 = arrayList9;
                                        i99 = i102;
                                    }
                                    r14 = arrayList7;
                                }
                                if (z4) {
                                    lazyListMeasuredItem9 = (LazyListMeasuredItem) CollectionsKt.firstOrNull((List) arrayList6);
                                    if (lazyListMeasuredItem9 != null) {
                                        numValueOf = Integer.valueOf(lazyListMeasuredItem9.index);
                                    } else {
                                        numValueOf = null;
                                    }
                                } else {
                                    if (arrayDeque.isEmpty()) {
                                        obj5 = null;
                                    } else {
                                        obj5 = arrayDeque.elementData[arrayDeque.head];
                                    }
                                    lazyListMeasuredItem6 = (LazyListMeasuredItem) obj5;
                                    if (lazyListMeasuredItem6 != null) {
                                        numValueOf = Integer.valueOf(lazyListMeasuredItem6.index);
                                    } else {
                                        numValueOf = null;
                                    }
                                }
                                if (z4) {
                                    lazyListMeasuredItem8 = (LazyListMeasuredItem) CollectionsKt.lastOrNull(arrayList6);
                                    if (lazyListMeasuredItem8 != null) {
                                        numValueOf2 = Integer.valueOf(lazyListMeasuredItem8.index);
                                    } else {
                                        numValueOf2 = null;
                                    }
                                } else {
                                    lazyListMeasuredItem7 = (LazyListMeasuredItem) arrayDeque.lastOrNull();
                                    if (lazyListMeasuredItem7 != null) {
                                        numValueOf2 = Integer.valueOf(lazyListMeasuredItem7.index);
                                    } else {
                                        numValueOf2 = null;
                                    }
                                }
                                if (i2 >= i14 || i85 > iM592getMaxHeightimpl2) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                UeWorkflowUiKt$$ExternalSyntheticLambda203 ueWorkflowUiKt$$ExternalSyntheticLambda203 = new UeWorkflowUiKt$$ExternalSyntheticLambda203((byte) 1);
                                ueWorkflowUiKt$$ExternalSyntheticLambda203.f$2 = mutableState;
                                ueWorkflowUiKt$$ExternalSyntheticLambda203.f$0 = arrayList6;
                                ueWorkflowUiKt$$ExternalSyntheticLambda203.f$3 = r14;
                                ueWorkflowUiKt$$ExternalSyntheticLambda203.f$1 = z5;
                                VarHandle.storeStoreFence();
                                measureScope = subcomposeMeasureScope4;
                                MeasureResult measureResultLayout = measureScope.layout(ConstraintsKt.m600constrainWidthK40F9xA(j2, iM600constrainWidthK40F9xA + i37), ConstraintsKt.m599constrainHeightK40F9xA(j2, iM599constrainHeightK40F9xA + iMo73roundToPx0680j_7), emptyMap3, ueWorkflowUiKt$$ExternalSyntheticLambda203);
                                if (numValueOf != null) {
                                    iIntValue = numValueOf.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                if (numValueOf2 != null) {
                                    iIntValue2 = numValueOf2.intValue();
                                } else {
                                    iIntValue2 = 0;
                                }
                                if (arrayList6.isEmpty()) {
                                    r25 = r11;
                                } else {
                                    ArrayList arrayList10 = new ArrayList((Collection) r14);
                                    size9 = arrayList6.size();
                                    for (i24 = 0; i24 < size9; i24++) {
                                        LazyListMeasuredItem lazyListMeasuredItem18 = (LazyListMeasuredItem) arrayList6.get(i24);
                                        i25 = lazyListMeasuredItem18.index;
                                        if (iIntValue > i25 && i25 <= iIntValue2) {
                                            arrayList10.add(lazyListMeasuredItem18);
                                        }
                                    }
                                    CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList10, LazyLayoutKt.LazyLayoutMeasuredItemIndexComparator);
                                    r25 = arrayList10;
                                }
                                lazyListMeasureResult = new LazyListMeasureResult(lazyListMeasuredItem5, i84, z6, f6, measureResultLayout, f5, z10, coroutineScope, lazyLayoutMeasureScopeImpl2, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$4.childConstraints, r25, i55, i63, i14, Orientation.Vertical, i38, iMo73roundToPx0680j_8);
                            } else {
                                i2 = i69;
                                i3 = i61;
                            }
                            i4 = i58;
                            i5 = i70;
                            int i810 = iMax5;
                            if (Integer.signum(Math.round(f8)) == Integer.signum(i3)) {
                                f = f8;
                            } else {
                                f = f8;
                            }
                            f2 = f8 - f;
                            f3 = 0.0f;
                            if (zIsLookingAhead) {
                                f3 = (i3 - i61) + f2;
                            }
                            f4 = f3;
                            if (i5 < 0) {
                                InlineClassHelperKt.throwIllegalArgumentException("negative currentFirstItemScrollOffset");
                            }
                            i6 = -i5;
                            LazyListMeasuredItem lazyListMeasuredItem19 = (LazyListMeasuredItem) arrayDeque.first();
                            if (iMo73roundToPx0680j_6 > 0) {
                                f5 = f4;
                                size = arrayDeque.getSize();
                                i7 = i6;
                                i8 = 0;
                                while (i8 < size) {
                                    int i811 = size;
                                    int i812 = ((LazyListMeasuredItem) arrayDeque.get(i8)).mainAxisSizeWithSpacings;
                                    if (i5 != 0) {
                                        break;
                                        break;
                                    }
                                    break;
                                    break;
                                }
                            }
                            f5 = f4;
                            size = arrayDeque.getSize();
                            i7 = i6;
                            i8 = 0;
                            while (i8 < size) {
                                int i813 = size;
                                int i814 = ((LazyListMeasuredItem) arrayDeque.get(i8)).mainAxisSizeWithSpacings;
                                if (i5 != 0) {
                                    break;
                                }
                                break;
                            }
                            int i815 = i5;
                            lazyListMeasuredItem = lazyListMeasuredItem19;
                            iMax = Math.max(0, i4);
                            i9 = i4 - 1;
                            if (iMax <= i9) {
                                arrayList2 = null;
                                while (true) {
                                    if (arrayList2 == null) {
                                        arrayList2 = new ArrayList();
                                    }
                                    i10 = itemCount;
                                    lazyLayoutMeasureScopeImpl2 = lazyLayoutMeasureScopeImpl4;
                                    arrayList2.add(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$4.m139getAndMeasure0kLqBqw(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$4.childConstraints, i9));
                                    if (i9 != iMax) {
                                        break;
                                        break;
                                    }
                                    i9--;
                                    itemCount = i10;
                                    lazyLayoutMeasureScopeImpl4 = lazyLayoutMeasureScopeImpl2;
                                }
                            } else {
                                i10 = itemCount;
                                lazyLayoutMeasureScopeImpl2 = lazyLayoutMeasureScopeImpl4;
                                arrayList2 = null;
                            }
                            size2 = arrayList.size() - 1;
                            if (size2 >= 0) {
                                while (true) {
                                    i35 = size2 - 1;
                                    iIntValue4 = ((Number) arrayList.get(size2)).intValue();
                                    if (iIntValue4 >= iMax) {
                                        if (arrayList2 == null) {
                                            arrayList2 = new ArrayList();
                                        }
                                        arrayList2.add(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$4.m139getAndMeasure0kLqBqw(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$4.childConstraints, iIntValue4));
                                    }
                                    if (i35 < 0) {
                                        break;
                                        break;
                                    }
                                    size2 = i35;
                                    lazyListItemProviderImpl3 = lazyListItemProviderImpl3;
                                    iMax = iMax;
                                }
                            } else {
                                lazyListItemProviderImpl3 = lazyListItemProviderImpl3;
                            }
                            arrayList3 = arrayList2;
                            r9 = arrayList3;
                            if (arrayList3 == null) {
                                r9 = r11;
                            }
                            size3 = r9.size();
                            iMax2 = i810;
                            while (i11 < size3) {
                                iMax2 = Math.max(iMax2, ((LazyListMeasuredItem) r9.get(i11)).crossAxisSize);
                            }
                            iMin = Math.min(((LazyListMeasuredItem) CollectionsKt.last(arrayDeque)).index, i10 - 1);
                            i12 = ((LazyListMeasuredItem) CollectionsKt.last(arrayDeque)).index + 1;
                            if (i12 <= iMin) {
                                arrayList4 = null;
                                while (true) {
                                    if (arrayList4 == null) {
                                        arrayList4 = new ArrayList();
                                    }
                                    i13 = iMax2;
                                    i14 = i10;
                                    arrayList4.add(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$4.m139getAndMeasure0kLqBqw(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$4.childConstraints, i12));
                                    if (i12 != iMin) {
                                        break;
                                        break;
                                    }
                                    i12++;
                                    iMax2 = i13;
                                    i10 = i14;
                                    arrayList4 = arrayList4;
                                }
                            } else {
                                i13 = iMax2;
                                i14 = i10;
                                arrayList4 = null;
                            }
                            if (arrayList4 != null) {
                                iMin = ((LazyListMeasuredItem) CollectionsKt.last(arrayList4)).index;
                            }
                            size4 = arrayList.size();
                            i15 = 0;
                            arrayList5 = arrayList4;
                            while (i15 < size4) {
                                iIntValue3 = ((Number) arrayList.get(i15)).intValue();
                                if (iIntValue3 > iMin) {
                                    if (arrayList5 == 0) {
                                        arrayList5 = new ArrayList();
                                    }
                                    arrayList5.add(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$4.m139getAndMeasure0kLqBqw(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$4.childConstraints, iIntValue3));
                                } else {
                                    arrayList5 = arrayList5;
                                }
                                i15++;
                                iMin = iMin;
                                size4 = size4;
                                arrayList5 = arrayList5;
                            }
                            if (arrayList5 == 0) {
                                arrayList5 = r11;
                            }
                            size5 = arrayList5.size();
                            iMax3 = i13;
                            while (i16 < size5) {
                                iMax3 = Math.max(iMax3, ((LazyListMeasuredItem) arrayList5.get(i16)).crossAxisSize);
                            }
                            if (!Intrinsics.areEqual(lazyListMeasuredItem, arrayDeque.first())) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            iM600constrainWidthK40F9xA = ConstraintsKt.m600constrainWidthK40F9xA(j5, iMax3);
                            iM599constrainHeightK40F9xA = ConstraintsKt.m599constrainHeightK40F9xA(j5, i66);
                            if (i66 < Math.min(iM599constrainHeightK40F9xA, iM592getMaxHeightimpl2)) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (z3) {
                                InlineClassHelperKt.throwIllegalStateException("non-zero itemsScrollOffset");
                            }
                            z4 = z2;
                            int i816 = i66;
                            arrayList6 = new ArrayList(arrayList5.size() + r9.size() + arrayDeque.getSize());
                            if (z3) {
                                if (r9.isEmpty()) {
                                    InlineClassHelperKt.throwIllegalArgumentException("no extra items");
                                } else {
                                    InlineClassHelperKt.throwIllegalArgumentException("no extra items");
                                }
                                size11 = arrayDeque.getSize();
                                iArr = new int[size11];
                                while (i30 < size11) {
                                    iArr[i30] = ((LazyListMeasuredItem) arrayDeque.get(i30)).size;
                                }
                                iArr2 = new int[size11];
                                if (arrangement$Vertical != null) {
                                    arrangement$Vertical.arrange(lazyLayoutMeasureScopeImpl2, iM599constrainHeightK40F9xA, iArr, iArr2);
                                    IntRange intRange3 = new IntRange(0, size11 - 1, 1);
                                    i31 = intRange3.last;
                                    i32 = intRange3.step;
                                    if (i32 > 0) {
                                        i33 = 0;
                                        while (true) {
                                            int i817 = iArr2[i33];
                                            i34 = i32;
                                            LazyListMeasuredItem lazyListMeasuredItem110 = (LazyListMeasuredItem) arrayDeque.get(i33);
                                            lazyListMeasuredItem110.position(i817, iM600constrainWidthK40F9xA, iM599constrainHeightK40F9xA);
                                            arrayList6.add(lazyListMeasuredItem110);
                                            if (i33 == i31) {
                                                break;
                                                break;
                                            }
                                            i33 += i34;
                                            i32 = i34;
                                        }
                                    } else {
                                        i33 = 0;
                                        while (true) {
                                            int i818 = iArr2[i33];
                                            i34 = i32;
                                            LazyListMeasuredItem lazyListMeasuredItem111 = (LazyListMeasuredItem) arrayDeque.get(i33);
                                            lazyListMeasuredItem111.position(i818, iM600constrainWidthK40F9xA, iM599constrainHeightK40F9xA);
                                            arrayList6.add(lazyListMeasuredItem111);
                                            if (i33 == i31) {
                                                break;
                                                break;
                                            }
                                            i33 += i34;
                                            i32 = i34;
                                        }
                                    }
                                } else {
                                    InlineClassHelperKt.throwIllegalArgumentExceptionForNullCheck("null verticalArrangement when isVertical == true");
                                    ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$3();
                                }
                            } else {
                                size6 = r9.size();
                                i17 = i7;
                                i18 = 0;
                                while (i18 < size6) {
                                    r10 = r9;
                                    int i819 = size6;
                                    LazyListMeasuredItem lazyListMeasuredItem112 = (LazyListMeasuredItem) r10.get(i18);
                                    ?? r29 = r10;
                                    int i820 = i17 - lazyListMeasuredItem112.mainAxisSizeWithSpacings;
                                    lazyListMeasuredItem112.position(i820, iM600constrainWidthK40F9xA, iM599constrainHeightK40F9xA);
                                    arrayList6.add(lazyListMeasuredItem112);
                                    i18++;
                                    i17 = i820;
                                    size6 = i819;
                                    r10 = r29;
                                }
                                r10 = r9;
                                size7 = arrayDeque.getSize();
                                i19 = i7;
                                i20 = 0;
                                while (i20 < size7) {
                                    int i821 = size7;
                                    LazyListMeasuredItem lazyListMeasuredItem113 = (LazyListMeasuredItem) arrayDeque.get(i20);
                                    lazyListMeasuredItem113.position(i19, iM600constrainWidthK40F9xA, iM599constrainHeightK40F9xA);
                                    arrayList6.add(lazyListMeasuredItem113);
                                    i19 += lazyListMeasuredItem113.mainAxisSizeWithSpacings;
                                    i20++;
                                    size7 = i821;
                                }
                                size8 = arrayList5.size();
                                i21 = 0;
                                while (i21 < size8) {
                                    int i910 = size8;
                                    LazyListMeasuredItem lazyListMeasuredItem114 = (LazyListMeasuredItem) arrayList5.get(i21);
                                    lazyListMeasuredItem114.position(i19, iM600constrainWidthK40F9xA, iM599constrainHeightK40F9xA);
                                    arrayList6.add(lazyListMeasuredItem114);
                                    i19 += lazyListMeasuredItem114.mainAxisSizeWithSpacings;
                                    i21++;
                                    size8 = i910;
                                }
                            }
                            lazyLayoutItemAnimator.onMeasured((int) f, iM600constrainWidthK40F9xA, iM599constrainHeightK40F9xA, arrayList6, statusLine, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$4, zIsLookingAhead, z7, i815, i816, coroutineScope, graphicsContext);
                            if (zIsLookingAhead) {
                                lazyListMeasuredItem2 = lazyListMeasuredItem;
                                lazyListItemProviderImpl = lazyListItemProviderImpl3;
                                jM144getMinSizeToFitDisappearingItemsYbymL2g = lazyLayoutItemAnimator.m144getMinSizeToFitDisappearingItemsYbymL2g();
                                mutableState = mutableState3;
                                if (!IntSize.m621equalsimpl0(jM144getMinSizeToFitDisappearingItemsYbymL2g, 0L)) {
                                    iM600constrainWidthK40F9xA = ConstraintsKt.m600constrainWidthK40F9xA(j5, Math.max(iM600constrainWidthK40F9xA, (int) (jM144getMinSizeToFitDisappearingItemsYbymL2g >> 32)));
                                    iM599constrainHeightK40F9xA2 = ConstraintsKt.m599constrainHeightK40F9xA(j5, Math.max(iM599constrainHeightK40F9xA, (int) (jM144getMinSizeToFitDisappearingItemsYbymL2g & 4294967295L)));
                                    if (iM599constrainHeightK40F9xA2 != iM599constrainHeightK40F9xA) {
                                        size10 = arrayList6.size();
                                        while (i29 < size10) {
                                            z5 = zIsLookingAhead;
                                            LazyListMeasuredItem lazyListMeasuredItem115 = (LazyListMeasuredItem) arrayList6.get(i29);
                                            lazyListMeasuredItem115.mainAxisLayoutSize = iM599constrainHeightK40F9xA2;
                                            lazyListMeasuredItem115.maxMainAxisOffset = lazyListMeasuredItem115.afterContentPadding + iM599constrainHeightK40F9xA2;
                                        }
                                        z5 = zIsLookingAhead;
                                    }
                                    z5 = zIsLookingAhead;
                                    iM599constrainHeightK40F9xA = iM599constrainHeightK40F9xA2;
                                }
                            } else {
                                z5 = zIsLookingAhead;
                                mutableState = mutableState3;
                                lazyListMeasuredItem2 = lazyListMeasuredItem;
                                lazyListItemProviderImpl = lazyListItemProviderImpl3;
                            }
                            z5 = zIsLookingAhead;
                            if (arrayDeque.isEmpty()) {
                                obj4 = null;
                            } else {
                                obj4 = arrayDeque.elementData[arrayDeque.head];
                            }
                            lazyListMeasuredItem3 = (LazyListMeasuredItem) obj4;
                            if (lazyListMeasuredItem3 != null) {
                                i22 = lazyListMeasuredItem3.index;
                            } else {
                                i22 = 0;
                            }
                            lazyListMeasuredItem4 = (LazyListMeasuredItem) arrayDeque.lastOrNull();
                            if (lazyListMeasuredItem4 != null) {
                                i23 = lazyListMeasuredItem4.index;
                            } else {
                                i23 = 0;
                            }
                            lazyListItemProviderImpl.intervalContent.getClass();
                            MutableIntList mutableIntList4 = IntListKt.EmptyIntList;
                            if (dummyHandle != null) {
                                f6 = f;
                                lazyListMeasuredItem5 = lazyListMeasuredItem2;
                                r14 = r11;
                            } else {
                                f6 = f;
                                lazyListMeasuredItem5 = lazyListMeasuredItem2;
                                r14 = r11;
                            }
                            if (z4) {
                                lazyListMeasuredItem9 = (LazyListMeasuredItem) CollectionsKt.firstOrNull((List) arrayList6);
                                if (lazyListMeasuredItem9 != null) {
                                    numValueOf = Integer.valueOf(lazyListMeasuredItem9.index);
                                } else {
                                    numValueOf = null;
                                }
                            } else {
                                if (arrayDeque.isEmpty()) {
                                    obj5 = null;
                                } else {
                                    obj5 = arrayDeque.elementData[arrayDeque.head];
                                }
                                lazyListMeasuredItem6 = (LazyListMeasuredItem) obj5;
                                if (lazyListMeasuredItem6 != null) {
                                    numValueOf = Integer.valueOf(lazyListMeasuredItem6.index);
                                } else {
                                    numValueOf = null;
                                }
                            }
                            if (z4) {
                                lazyListMeasuredItem8 = (LazyListMeasuredItem) CollectionsKt.lastOrNull(arrayList6);
                                if (lazyListMeasuredItem8 != null) {
                                    numValueOf2 = Integer.valueOf(lazyListMeasuredItem8.index);
                                } else {
                                    numValueOf2 = null;
                                }
                            } else {
                                lazyListMeasuredItem7 = (LazyListMeasuredItem) arrayDeque.lastOrNull();
                                if (lazyListMeasuredItem7 != null) {
                                    numValueOf2 = Integer.valueOf(lazyListMeasuredItem7.index);
                                } else {
                                    numValueOf2 = null;
                                }
                            }
                            if (i2 >= i14) {
                                z6 = true;
                            } else {
                                z6 = true;
                            }
                            UeWorkflowUiKt$$ExternalSyntheticLambda203 ueWorkflowUiKt$$ExternalSyntheticLambda204 = new UeWorkflowUiKt$$ExternalSyntheticLambda203((byte) 1);
                            ueWorkflowUiKt$$ExternalSyntheticLambda204.f$2 = mutableState;
                            ueWorkflowUiKt$$ExternalSyntheticLambda204.f$0 = arrayList6;
                            ueWorkflowUiKt$$ExternalSyntheticLambda204.f$3 = r14;
                            ueWorkflowUiKt$$ExternalSyntheticLambda204.f$1 = z5;
                            VarHandle.storeStoreFence();
                            measureScope = subcomposeMeasureScope4;
                            MeasureResult measureResultLayout2 = measureScope.layout(ConstraintsKt.m600constrainWidthK40F9xA(j2, iM600constrainWidthK40F9xA + i37), ConstraintsKt.m599constrainHeightK40F9xA(j2, iM599constrainHeightK40F9xA + iMo73roundToPx0680j_7), emptyMap3, ueWorkflowUiKt$$ExternalSyntheticLambda204);
                            if (numValueOf != null) {
                                iIntValue = numValueOf.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            if (numValueOf2 != null) {
                                iIntValue2 = numValueOf2.intValue();
                            } else {
                                iIntValue2 = 0;
                            }
                            if (arrayList6.isEmpty()) {
                                r25 = r11;
                            } else {
                                ArrayList arrayList11 = new ArrayList((Collection) r14);
                                size9 = arrayList6.size();
                                while (i24 < size9) {
                                    LazyListMeasuredItem lazyListMeasuredItem116 = (LazyListMeasuredItem) arrayList6.get(i24);
                                    i25 = lazyListMeasuredItem116.index;
                                    if (iIntValue > i25) {
                                    }
                                }
                                CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList11, LazyLayoutKt.LazyLayoutMeasuredItemIndexComparator);
                                r25 = arrayList11;
                            }
                            lazyListMeasureResult = new LazyListMeasureResult(lazyListMeasuredItem5, i815, z6, f6, measureResultLayout2, f5, z10, coroutineScope, lazyLayoutMeasureScopeImpl2, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$4.childConstraints, r25, i55, i63, i14, Orientation.Vertical, i38, iMo73roundToPx0680j_8);
                        }
                        LazyListMeasureResult lazyListMeasureResult2 = lazyListMeasureResult;
                        lazyListState.applyMeasureResult$foundation(lazyListMeasureResult2, measureScope.isLookingAhead(), false);
                        return lazyListMeasureResult2;
                    } catch (Throwable th) {
                        SnapshotId_jvmKt.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
                        throw th;
                    }
                }
                InlineClassHelperKt.throwIllegalArgumentExceptionForNullCheck("null verticalArrangement when isVertical == true");
                ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$3();
                return null;
            case 8:
                ComposableLambdaImpl composableLambdaImpl3 = (ComposableLambdaImpl) this.f$1;
                LazySaveableStateHolder lazySaveableStateHolder = (LazySaveableStateHolder) this.f$0;
                Composer composer3 = (Composer) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl3 = (ComposerImpl) composer3;
                if (composerImpl3.shouldExecute((iIntValue7 & 3) != 2, iIntValue7 & 1)) {
                    composableLambdaImpl3.invoke((Object) lazySaveableStateHolder, (Object) composerImpl3, (Object) 0);
                } else {
                    composerImpl3.skipToGroupEnd();
                }
                return unit;
            case 9:
                TextContextMenuDataProvider textContextMenuDataProvider = (TextContextMenuDataProvider) this.f$0;
                BasicTextContextMenuProvider.SessionImpl sessionImpl = (BasicTextContextMenuProvider.SessionImpl) this.f$1;
                Composer composer4 = (Composer) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl4 = (ComposerImpl) composer4;
                if (composerImpl4.shouldExecute((iIntValue8 & 3) != 2, iIntValue8 & 1)) {
                    boolean zChanged = composerImpl4.changed(textContextMenuDataProvider);
                    Object objRememberedValue2 = composerImpl4.rememberedValue();
                    if (zChanged || objRememberedValue2 == neverEqualPolicy) {
                        objRememberedValue2 = SnapshotStateKt__DerivedStateKt.derivedStateOf(new MainActivityKt$App$11$1$2$6$1(0, textContextMenuDataProvider, TextContextMenuDataProvider.class, "data", "data()Landroidx/compose/foundation/text/contextmenu/data/TextContextMenuData;", 0, (byte) 4));
                        composerImpl4.updateRememberedValue(objRememberedValue2);
                    }
                    DefaultTextContextMenuDropdownProvider_androidKt.DefaultTextContextMenuDropdown(sessionImpl, (TextContextMenuData) ((State) objRememberedValue2).getValue(), composerImpl4, 0);
                } else {
                    composerImpl4.skipToGroupEnd();
                }
                return unit;
            case 10:
                ((Integer) obj2).getClass();
                DefaultTextContextMenuDropdownProvider_androidKt.DefaultTextContextMenuDropdown((BasicTextContextMenuProvider.SessionImpl) this.f$0, (TextContextMenuData) this.f$1, (Composer) obj, Updater.updateChangedFlags(1));
                return unit;
            case 11:
                ((Integer) obj2).getClass();
                ((TextContextMenuHelperApi28) this.f$0).IconBox((Drawable) this.f$1, (Composer) obj, Updater.updateChangedFlags(49));
                return unit;
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                TextFieldSelectionManager textFieldSelectionManager = (TextFieldSelectionManager) this.f$0;
                CoroutineScope coroutineScope2 = (CoroutineScope) this.f$1;
                TextContextMenuBuilderScope textContextMenuBuilderScope = (TextContextMenuBuilderScope) obj;
                Context context = (Context) obj2;
                boolean editable = textFieldSelectionManager.getEditable();
                AnnotatedString transformedText$foundation = textFieldSelectionManager.getTransformedText$foundation();
                String str = transformedText$foundation != null ? transformedText$foundation.text : null;
                TextRange textRange = textFieldSelectionManager.latestSelection;
                if (textRange != null) {
                    long j6 = textRange.packedValue;
                    OffsetMapping offsetMapping = textFieldSelectionManager.offsetMapping;
                    textRangeM551boximpl = TextRange.m551boximpl(Trace.TextRange(offsetMapping.originalToTransformed((int) (j6 >> 32)), offsetMapping.originalToTransformed((int) (j6 & 4294967295L))));
                } else {
                    textRangeM551boximpl = null;
                }
                PlatformSelectionBehaviorsImpl platformSelectionBehaviorsImpl = textFieldSelectionManager.platformSelectionBehaviors;
                ShellBridge$$ExternalSyntheticLambda18 shellBridge$$ExternalSyntheticLambda18 = new ShellBridge$$ExternalSyntheticLambda18((byte) 9);
                shellBridge$$ExternalSyntheticLambda18.f$0 = textFieldSelectionManager;
                shellBridge$$ExternalSyntheticLambda18.f$1 = coroutineScope2;
                shellBridge$$ExternalSyntheticLambda18.f$2 = context;
                VarHandle.storeStoreFence();
                PlatformSelectionBehaviors_androidKt.m191addPlatformTextContextMenuItems71BSaZU(textContextMenuBuilderScope, context, editable, str, textRangeM551boximpl, platformSelectionBehaviorsImpl, shellBridge$$ExternalSyntheticLambda18);
                return unit;
            case 13:
                return invoke$androidx$compose$material3$DefaultBasicAlertDialogOverride$$ExternalSyntheticLambda0(obj, obj2);
            case 14:
                return invoke$androidx$compose$material3$TextKt$$ExternalSyntheticLambda2(obj, obj2);
            case 15:
                return invoke$androidx$compose$runtime$ComposerImplKt$$ExternalSyntheticLambda1(obj, obj2);
            case 16:
                return invoke$com$xuannguyen$cmtoppo$MainActivityKt$$ExternalSyntheticLambda18(obj, obj2);
            case 17:
                return invoke$com$xuannguyen$cmtoppo$MainActivityKt$$ExternalSyntheticLambda19(obj, obj2);
            case 18:
                return invoke$com$xuannguyen$cmtoppo$core$SupportArchive$$ExternalSyntheticLambda1(obj, obj2);
            case 19:
                return invoke$com$xuannguyen$cmtoppo$lab$RemoteLabUiKt$$ExternalSyntheticLambda68(obj, obj2);
            case 20:
                return invoke$com$xuannguyen$cmtoppo$service$ServiceClient$$ExternalSyntheticLambda12(obj, obj2);
            case 21:
                return invoke$com$xuannguyen$cmtoppo$ui$ActivationCardKt$$ExternalSyntheticLambda7(obj, obj2);
            case 22:
                return invoke$com$xuannguyen$cmtoppo$ui$UeWorkflowUiKt$$ExternalSyntheticLambda16(obj, obj2);
            case 23:
                return invoke$com$xuannguyen$cmtoppo$ui$UeWorkflowUiKt$$ExternalSyntheticLambda219(obj, obj2);
            case 24:
                return invoke$com$xuannguyen$cmtoppo$ui$UeWorkflowUiKt$$ExternalSyntheticLambda233(obj, obj2);
            case 25:
                return invoke$com$xuannguyen$cmtoppo$ui$UeWorkflowUiKt$$ExternalSyntheticLambda279(obj, obj2);
            case 26:
                return invoke$com$xuannguyen$cmtoppo$ui$UeWorkflowUiKt$$ExternalSyntheticLambda341(obj, obj2);
            case 27:
                return invoke$com$xuannguyen$cmtoppo$ui$UeWorkflowUiKt$$ExternalSyntheticLambda377(obj, obj2);
            case 28:
                return invoke$com$xuannguyen$cmtoppo$ui$UeWorkflowUiKt$$ExternalSyntheticLambda400(obj, obj2);
            default:
                Cta cta = (Cta) this.f$0;
                String str2 = (String) this.f$1;
                Composer composer5 = (Composer) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl5 = (ComposerImpl) composer5;
                if (composerImpl5.shouldExecute((iIntValue9 & 3) != 2, iIntValue9 & 1)) {
                    Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(Modifier.Companion.$$INSTANCE, 16.0f, 12.0f);
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                    int iHashCode = Long.hashCode(composerImpl5.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl5.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl5, modifierM119paddingVpY3zN4);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                    composerImpl5.startReusableNode();
                    if (composerImpl5.inserting) {
                        composerImpl5.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl5.useNode();
                    }
                    Updater.m259setimpl(composerImpl5, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    Updater.m259setimpl(composerImpl5, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    Updater.m257initimpl(composerImpl5, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
                    Updater.m258reconcileimpl(composerImpl5, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                    Updater.m259setimpl(composerImpl5, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
                    TextKt.m246TextNvy7gAk(str2, null, cta.enabled ? ColorKt.Ink : ColorKt.Muted, 0L, FontWeight.SemiBold, null, 0L, TextAlign.m582boximpl(3), 0L, 0, false, 0, 0, ((Typography) composerImpl5.consume(TypographyKt.LocalTypography)).labelLarge, composerImpl5, 1572864, 0, 129978);
                    composerImpl5.end(true);
                } else {
                    composerImpl5.skipToGroupEnd();
                }
                return unit;
        }
    }

    public /* synthetic */ KitKt$$ExternalSyntheticLambda27(byte b) {
        this.$r8$classId = b;
    }
}
