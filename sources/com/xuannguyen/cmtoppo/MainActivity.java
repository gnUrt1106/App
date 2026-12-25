package com.xuannguyen.cmtoppo;

import android.app.LocaleManager;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.Process;
import android.os.SystemClock;
import android.service.notification.StatusBarNotification;
import android.telephony.TelephonyManager;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Toast;
import androidx.activity.ComponentActivity;
import androidx.activity.ComponentActivity$$ExternalSyntheticLambda2;
import androidx.activity.EdgeToEdge;
import androidx.activity.EdgeToEdgeApi29;
import androidx.activity.SystemBarStyle;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.Thread_jvmKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.unit.DpKt;
import androidx.lifecycle.ViewModelKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.PaymentOrderMonitor;
import com.xuannguyen.cmtoppo.download.DownloadState;
import com.xuannguyen.cmtoppo.download.RomDownloadService;
import com.xuannguyen.cmtoppo.lab.RemoteLabProtocol;
import com.xuannguyen.cmtoppo.service.Access;
import com.xuannguyen.cmtoppo.service.CrashTelemetry;
import com.xuannguyen.cmtoppo.service.CrashTelemetry$$ExternalSyntheticLambda0;
import com.xuannguyen.cmtoppo.service.CrashTelemetry$$ExternalSyntheticLambda1;
import com.xuannguyen.cmtoppo.service.ServiceReceipt;
import java.io.File;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.StateFlowImpl;
import okhttp3.Request;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainActivity extends ComponentActivity {
    public static final int $stable = 8;
    private final MutableState pendingRemoteLabCode;
    private final MutableState pendingRemoteLabOpen;
    private final Lazy vm$delegate;

    public MainActivity() {
        MainActivity$special$$inlined$viewModels$default$1 mainActivity$special$$inlined$viewModels$default$1 = new MainActivity$special$$inlined$viewModels$default$1(this, (byte) 0);
        ClassReference orCreateKotlinClass = Reflection.getOrCreateKotlinClass(MainViewModel.class);
        MainActivity$special$$inlined$viewModels$default$1 mainActivity$special$$inlined$viewModels$default$2 = new MainActivity$special$$inlined$viewModels$default$1(this, (byte) 1);
        MainActivity$special$$inlined$viewModels$default$1 mainActivity$special$$inlined$viewModels$default$3 = new MainActivity$special$$inlined$viewModels$default$1(this, (byte) 2);
        Request.Builder builder = new Request.Builder();
        builder.url = orCreateKotlinClass;
        builder.method = mainActivity$special$$inlined$viewModels$default$2;
        builder.headers = mainActivity$special$$inlined$viewModels$default$1;
        builder.body = mainActivity$special$$inlined$viewModels$default$3;
        VarHandle.storeStoreFence();
        this.vm$delegate = builder;
        this.pendingRemoteLabCode = Updater.mutableStateOf$default(null);
        this.pendingRemoteLabOpen = Updater.mutableStateOf$default(Boolean.FALSE);
    }

    private final MainViewModel getVm() {
        return (MainViewModel) this.vm$delegate.getValue();
    }

    private final void handleDeepLink(Intent intent) {
        Uri data;
        String host;
        String queryParameter;
        if (intent == null || (data = intent.getData()) == null) {
            return;
        }
        String scheme = data.getScheme();
        String str = "";
        if (scheme == null) {
            scheme = "";
        }
        if (ArraysKt.toSet(new String[]{"cmtoplus", "hypexos"}).contains(scheme) && (host = data.getHost()) != null) {
            int iHashCode = host.hashCode();
            if (iHashCode == -934426579) {
                if (host.equals("resume") && (queryParameter = data.getQueryParameter("slug")) != null) {
                    MainViewModel vm = getVm();
                    vm.getClass();
                    Pattern patternCompile = Pattern.compile("[a-f0-9]{32}");
                    patternCompile.getClass();
                    if (patternCompile.matcher(queryParameter).matches()) {
                        vm.anchorReclaimChecked = false;
                        DelayKt.launch$default(ViewModelKt.getViewModelScope(vm), null, new MainViewModel.C00411(vm, queryParameter, (Continuation) null), 3);
                        return;
                    }
                    return;
                }
                return;
            }
            if (iHashCode == 106893 && host.equals("lab")) {
                String queryParameter2 = data.getQueryParameter("code");
                if (queryParameter2 == null) {
                    String lastPathSegment = data.getLastPathSegment();
                    if (lastPathSegment != null) {
                        str = lastPathSegment;
                    }
                } else {
                    str = queryParameter2;
                }
                Regex regex = RemoteLabProtocol.DEEP_LINK_CODE_REGEX;
                this.pendingRemoteLabCode.setValue(RemoteLabProtocol.normalizeCode(str));
                this.pendingRemoteLabOpen.setValue(Boolean.TRUE);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$3(MainActivity mainActivity, Composer composer, int i) {
        byte b = 1;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        if (composerImpl.shouldExecute((i & 3) != 2, i & 1)) {
            MainActivity$$ExternalSyntheticLambda0 mainActivity$$ExternalSyntheticLambda0 = new MainActivity$$ExternalSyntheticLambda0(b);
            mainActivity$$ExternalSyntheticLambda0.f$0 = mainActivity;
            VarHandle.storeStoreFence();
            TuplesKt.CMTOppoTheme(Thread_jvmKt.rememberComposableLambda(596362421, mainActivity$$ExternalSyntheticLambda0, composerImpl), composerImpl, 6);
        } else {
            composerImpl.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$3$lambda$2(MainActivity mainActivity, Composer composer, int i) {
        Object obj;
        byte b = 2;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        if (composerImpl.shouldExecute((i & 3) != 2, i & 1)) {
            MainViewModel vm = mainActivity.getVm();
            boolean zBooleanValue = ((Boolean) mainActivity.pendingRemoteLabOpen.getValue()).booleanValue();
            String str = (String) mainActivity.pendingRemoteLabCode.getValue();
            boolean zChangedInstance = composerImpl.changedInstance(mainActivity);
            Object objRememberedValue = composerImpl.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.Companion.Empty) {
                obj = objRememberedValue;
                ComponentActivity$$ExternalSyntheticLambda2 componentActivity$$ExternalSyntheticLambda2 = new ComponentActivity$$ExternalSyntheticLambda2(b);
                componentActivity$$ExternalSyntheticLambda2.f$0 = mainActivity;
                VarHandle.storeStoreFence();
                composerImpl.updateRememberedValue(componentActivity$$ExternalSyntheticLambda2);
                obj = componentActivity$$ExternalSyntheticLambda2;
            }
            obj = objRememberedValue;
            MainActivityKt.App(vm, zBooleanValue, str, (Function0) obj, composerImpl, 0);
        } else {
            composerImpl.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$3$lambda$2$lambda$1$lambda$0(MainActivity mainActivity) {
        mainActivity.pendingRemoteLabOpen.setValue(Boolean.FALSE);
        mainActivity.pendingRemoteLabCode.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:170:0x0291  */
    /* JADX WARN: Code duplicated, block: B:213:0x00e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00db  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ed A[EDGE_INSN: B:52:0x00ed->B:54:0x00fa BREAK  A[LOOP:2: B:47:0x00d9->B:53:0x00f7]] */
    /* JADX WARN: Code duplicated, block: B:53:0x00f7 A[LOOP:2: B:47:0x00d9->B:53:0x00f7, LOOP_END] */
    /* JADX WARN: Instruction removed from duplicated block: B:46:0x00c5, please report this as an issue */
    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws JSONException {
        Object objCreateFailure;
        Object objCreateFailure2;
        String str;
        NotificationManager notificationManager;
        int i;
        DownloadState downloadState;
        Object objCreateFailure3;
        Object objCreateFailure4;
        Object objCreateFailure5;
        Object objCreateFailure6;
        Object objCreateFailure7;
        Object objCreateFailure8;
        Object objCreateFailure9;
        Set set;
        String lowerCase;
        super.onCreate(bundle);
        AtomicBoolean atomicBoolean = CrashTelemetry.installed;
        Context applicationContext = getApplicationContext();
        applicationContext.getClass();
        Context applicationContext2 = applicationContext.getApplicationContext();
        if (applicationContext2 != null) {
            applicationContext = applicationContext2;
        }
        try {
            objCreateFailure = applicationContext.getNoBackupFilesDir();
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = null;
        }
        File file = (File) objCreateFailure;
        byte b = 0;
        if (file != null) {
            try {
                str = Build.MODEL;
                if (str == null || StringsKt.isBlank(str)) {
                    objCreateFailure2 = str;
                    objCreateFailure2 = null;
                }
            } catch (Throwable th2) {
                objCreateFailure2 = ResultKt.createFailure(th2);
            }
            objCreateFailure2 = str;
            boolean z = objCreateFailure2 instanceof Result.Failure;
            Object obj = objCreateFailure2;
            if (z) {
                obj = null;
            }
            String str2 = (String) obj;
            if (str2 == null) {
                str2 = "unknown";
            }
            int i2 = Build.VERSION.SDK_INT;
            if (CrashTelemetry.installed.compareAndSet(false, true)) {
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                CrashTelemetry$$ExternalSyntheticLambda1 crashTelemetry$$ExternalSyntheticLambda1 = new CrashTelemetry$$ExternalSyntheticLambda1();
                crashTelemetry$$ExternalSyntheticLambda1.f$1 = "ue";
                crashTelemetry$$ExternalSyntheticLambda1.f$2 = str2;
                crashTelemetry$$ExternalSyntheticLambda1.f$3 = i2;
                crashTelemetry$$ExternalSyntheticLambda1.f$4 = file;
                crashTelemetry$$ExternalSyntheticLambda1.f$5 = defaultUncaughtExceptionHandler;
                VarHandle.storeStoreFence();
                Thread.setDefaultUncaughtExceptionHandler(crashTelemetry$$ExternalSyntheticLambda1);
            }
            File file2 = new File(file, "pending-crash.json");
            if (file2.isFile()) {
                CrashTelemetry$$ExternalSyntheticLambda0 crashTelemetry$$ExternalSyntheticLambda0 = new CrashTelemetry$$ExternalSyntheticLambda0(b);
                crashTelemetry$$ExternalSyntheticLambda0.f$0 = file2;
                crashTelemetry$$ExternalSyntheticLambda0.f$1 = BuildConfig.SERVICE_URL;
                VarHandle.storeStoreFence();
                Thread thread = new Thread(crashTelemetry$$ExternalSyntheticLambda0, "cmt-crash-telemetry");
                thread.setDaemon(true);
                thread.start();
            }
        }
        if (Process.myUid() / 100000 != 0) {
            Toast.makeText(this, R.string.keep_profile_owner_only, 1).show();
            finish();
            return;
        }
        if (RomDownloadService.running.get()) {
            TuplesKt.ensureChannels$app(this);
            notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
            StatusBarNotification[] activeNotifications = notificationManager.getActiveNotifications();
            activeNotifications.getClass();
            for (StatusBarNotification statusBarNotification : activeNotifications) {
                if (statusBarNotification.getId() == 410) {
                    Regex regex = DownloadState.HOST_LABEL_RE;
                    downloadState = UnsignedKt.read(this);
                    if (downloadState != null) {
                        break;
                    }
                    AtomicBoolean atomicBoolean2 = RomDownloadService.running;
                    notificationManager.notify(410, TuplesKt.notification$app(this, downloadState));
                    break;
                }
            }
        } else {
            Regex regex2 = DownloadState.HOST_LABEL_RE;
            if (UnsignedKt.stateFile(this).isFile()) {
                TuplesKt.ensureChannels$app(this);
                notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
                StatusBarNotification[] activeNotifications2 = notificationManager.getActiveNotifications();
                activeNotifications2.getClass();
                while (i < r6) {
                    if (statusBarNotification.getId() == 410) {
                        Regex regex3 = DownloadState.HOST_LABEL_RE;
                        downloadState = UnsignedKt.read(this);
                        if (downloadState != null) {
                            break;
                        }
                        AtomicBoolean atomicBoolean3 = RomDownloadService.running;
                        notificationManager.notify(410, TuplesKt.notification$app(this, downloadState));
                        break;
                    }
                }
            }
        }
        Set set2 = AppLocalePolicy.VIETNAM_TIMEZONES;
        SharedPreferences sharedPreferences = getSharedPreferences("ui", 0);
        if (!sharedPreferences.getBoolean("locale_defaulted", false)) {
            sharedPreferences.edit().putBoolean("locale_defaulted", true).apply();
            LocaleManager localeManager = (LocaleManager) getSystemService(LocaleManager.class);
            if (localeManager != null && localeManager.getApplicationLocales().isEmpty()) {
                try {
                    objCreateFailure3 = localeManager.getSystemLocales();
                } catch (Throwable th3) {
                    objCreateFailure3 = ResultKt.createFailure(th3);
                }
                if (objCreateFailure3 instanceof Result.Failure) {
                    objCreateFailure3 = null;
                }
                LocaleList localeList = (LocaleList) objCreateFailure3;
                ListBuilder listBuilderCreateListBuilder = UnsignedKt.createListBuilder();
                if (localeList != null) {
                    int size = localeList.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        Locale locale = localeList.get(i3);
                        String languageTag = locale != null ? locale.toLanguageTag() : null;
                        if (languageTag == null) {
                            languageTag = "";
                        }
                        String string = StringsKt.trim(languageTag).toString();
                        if (string.length() > 0) {
                            listBuilderCreateListBuilder.add(string);
                        }
                    }
                }
                ListBuilder listBuilderBuild = UnsignedKt.build(listBuilderCreateListBuilder);
                try {
                    objCreateFailure4 = (TelephonyManager) getSystemService(TelephonyManager.class);
                } catch (Throwable th4) {
                    objCreateFailure4 = ResultKt.createFailure(th4);
                }
                if (objCreateFailure4 instanceof Result.Failure) {
                    objCreateFailure4 = null;
                }
                TelephonyManager telephonyManager = (TelephonyManager) objCreateFailure4;
                if (telephonyManager != null) {
                    try {
                        objCreateFailure5 = telephonyManager.getSimCountryIso();
                    } catch (Throwable th5) {
                        objCreateFailure5 = ResultKt.createFailure(th5);
                    }
                } else {
                    objCreateFailure5 = null;
                }
                if (objCreateFailure5 == null) {
                    objCreateFailure5 = "";
                }
                if (objCreateFailure5 instanceof Result.Failure) {
                    objCreateFailure5 = "";
                }
                String str3 = (String) objCreateFailure5;
                if (telephonyManager != null) {
                    try {
                        objCreateFailure6 = telephonyManager.getNetworkCountryIso();
                    } catch (Throwable th6) {
                        objCreateFailure6 = ResultKt.createFailure(th6);
                    }
                } else {
                    objCreateFailure6 = null;
                }
                if (objCreateFailure6 == null) {
                    objCreateFailure6 = "";
                }
                if (objCreateFailure6 instanceof Result.Failure) {
                    objCreateFailure6 = "";
                }
                String str4 = (String) objCreateFailure6;
                if (telephonyManager != null) {
                    try {
                        objCreateFailure7 = telephonyManager.getSimOperator();
                    } catch (Throwable th7) {
                        objCreateFailure7 = ResultKt.createFailure(th7);
                    }
                } else {
                    objCreateFailure7 = null;
                }
                if (objCreateFailure7 == null) {
                    objCreateFailure7 = "";
                }
                if (objCreateFailure7 instanceof Result.Failure) {
                    objCreateFailure7 = "";
                }
                String str5 = (String) objCreateFailure7;
                if (telephonyManager != null) {
                    try {
                        objCreateFailure8 = telephonyManager.getNetworkOperator();
                    } catch (Throwable th8) {
                        objCreateFailure8 = ResultKt.createFailure(th8);
                    }
                } else {
                    objCreateFailure8 = null;
                }
                if (objCreateFailure8 == null) {
                    objCreateFailure8 = "";
                }
                if (objCreateFailure8 instanceof Result.Failure) {
                    objCreateFailure8 = "";
                }
                String str6 = (String) objCreateFailure8;
                String systemProperty = AppLocalePolicy.readSystemProperty("gsm.sim.operator.iso-country");
                String systemProperty2 = AppLocalePolicy.readSystemProperty("gsm.operator.iso-country");
                String systemProperty3 = AppLocalePolicy.readSystemProperty("gsm.sim.operator.numeric");
                String systemProperty4 = AppLocalePolicy.readSystemProperty("gsm.operator.numeric");
                try {
                    objCreateFailure9 = TimeZone.getDefault().getID();
                    if (objCreateFailure9 == null) {
                        objCreateFailure9 = "";
                    }
                } catch (Throwable th9) {
                    objCreateFailure9 = ResultKt.createFailure(th9);
                }
                String str7 = (String) (objCreateFailure9 instanceof Result.Failure ? "" : objCreateFailure9);
                String strJoinSignalTokens = AppLocalePolicy.joinSignalTokens(str3, systemProperty);
                String strJoinSignalTokens2 = AppLocalePolicy.joinSignalTokens(str4, systemProperty2);
                String strJoinSignalTokens3 = AppLocalePolicy.joinSignalTokens(str5, systemProperty3);
                String strJoinSignalTokens4 = AppLocalePolicy.joinSignalTokens(str6, systemProperty4);
                listBuilderBuild.getClass();
                String str8 = "vi";
                if (!listBuilderBuild.isEmpty()) {
                    ListIterator listIterator = listBuilderBuild.listIterator(0);
                    while (true) {
                        ListBuilder.Itr itr = (ListBuilder.Itr) listIterator;
                        if (itr.hasNext()) {
                            if (AppLocalePolicy.primaryLanguageSubtag((String) itr.next()).equals("vi")) {
                            }
                        } else if (!AppLocalePolicy.hasVietnamCountryIso(strJoinSignalTokens)) {
                            set = AppLocalePolicy.VIETNAM_TIMEZONES;
                            String string2 = StringsKt.trim(str7).toString();
                            Locale locale2 = Locale.ROOT;
                            locale2.getClass();
                            lowerCase = string2.toLowerCase(locale2);
                            lowerCase.getClass();
                            if (!set.contains(lowerCase)) {
                                str8 = "en";
                            }
                        }
                    }
                } else if (!AppLocalePolicy.hasVietnamCountryIso(strJoinSignalTokens) && !AppLocalePolicy.hasVietnamCountryIso(strJoinSignalTokens2) && !AppLocalePolicy.hasVietnamMcc(strJoinSignalTokens3) && !AppLocalePolicy.hasVietnamMcc(strJoinSignalTokens4)) {
                    set = AppLocalePolicy.VIETNAM_TIMEZONES;
                    String string3 = StringsKt.trim(str7).toString();
                    Locale locale3 = Locale.ROOT;
                    locale3.getClass();
                    lowerCase = string3.toLowerCase(locale3);
                    lowerCase.getClass();
                    if (!set.contains(lowerCase)) {
                        str8 = "en";
                    }
                }
                localeManager.setApplicationLocales(LocaleList.forLanguageTags(str8));
            }
        }
        SystemBarStyle systemBarStyle = new SystemBarStyle();
        VarHandle.storeStoreFence();
        SystemBarStyle systemBarStyle2 = new SystemBarStyle();
        VarHandle.storeStoreFence();
        int i4 = EdgeToEdge.$r8$clinit;
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        decorView.getResources().getClass();
        decorView.getResources().getClass();
        EdgeToEdgeApi29 edgeToEdgeApi29 = new EdgeToEdgeApi29();
        Window window = getWindow();
        window.getClass();
        boolean isNight = (decorView.getResources().getConfiguration().uiMode & 48) == 32;
        edgeToEdgeApi29.setUp(systemBarStyle, systemBarStyle2, window, decorView, isNight, isNight);
        handleDeepLink(getIntent());
        MainActivity$$ExternalSyntheticLambda0 mainActivity$$ExternalSyntheticLambda0 = new MainActivity$$ExternalSyntheticLambda0(b);
        mainActivity$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        ComposableLambdaImpl composableLambdaImpl = new ComposableLambdaImpl(432458569, mainActivity$$ExternalSyntheticLambda0, true);
        ViewGroup.LayoutParams layoutParams = ComponentActivityKt.DefaultActivityContentLayoutParams;
        View childAt = ((ViewGroup) getWindow().getDecorView().findViewById(android.R.id.content)).getChildAt(0);
        ComposeView composeView = childAt instanceof ComposeView ? (ComposeView) childAt : null;
        if (composeView != null) {
            composeView.setParentCompositionContext(null);
            composeView.setContent(composableLambdaImpl);
            return;
        }
        ComposeView composeView2 = new ComposeView(this);
        composeView2.content = Updater.mutableStateOf$default(null);
        VarHandle.storeStoreFence();
        composeView2.setParentCompositionContext(null);
        composeView2.setContent(composableLambdaImpl);
        View decorView2 = getWindow().getDecorView();
        if (ViewModelKt.m646get(decorView2) == null) {
            decorView2.setTag(R.id.view_tree_lifecycle_owner, this);
        }
        if (ViewModelKt.get(decorView2) == null) {
            decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
        }
        if (DpKt.get(decorView2) == null) {
            decorView2.setTag(R.id.view_tree_saved_state_registry_owner, this);
        }
        setContentView(composeView2, ComponentActivityKt.DefaultActivityContentLayoutParams);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        handleDeepLink(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.Activity
    public void onResume() throws JSONException, IOException {
        ServiceReceipt serviceReceipt;
        super.onResume();
        if (Process.myUid() / 100000 == 0) {
            MainViewModel vm = getVm();
            StateFlowImpl stateFlowImpl = vm.inForeground;
            Boolean bool = Boolean.TRUE;
            stateFlowImpl.getClass();
            Continuation continuation = null;
            stateFlowImpl.updateState(null, bool);
            vm.bootElapsedMillis$delegate.setLongValue(SystemClock.elapsedRealtime());
            if (!vm.ue || vm.startupHydrated) {
                vm.prepareConnection();
                boolean z = false;
                z = false;
                z = false;
                if (vm.currentSessionView$app().canUpdateApp) {
                    DelayKt.launch$default(ViewModelKt.getViewModelScope(vm), null, new MainViewModel$checkAppUpdate$1(vm, z, continuation, z ? (byte) 1 : (byte) 0), 3);
                }
                DelayKt.launch$default(ViewModelKt.getViewModelScope(vm), null, new MainViewModel$refreshDeviceAndCatalog$1(vm, false, null), 3);
                Object[] objArr = vm.getServiceReceipt() != null && (vm.getAccess() == Access.Pending || ((serviceReceipt = vm.getServiceReceipt()) != null && serviceReceipt.activationPending));
                PaymentOrderMonitor paymentOrderMonitor = (PaymentOrderMonitor) vm.paymentOrderMonitor$delegate.getValue();
                if (!vm.getBusy() && !vm.currentSessionView$app().workerBlocked && !vm.getActivationBusy()) {
                    z = true;
                }
                long jLongValue = ((Number) paymentOrderMonitor.clockMs.invoke()).longValue();
                if (objArr == true && z) {
                    synchronized (paymentOrderMonitor.lock) {
                        long j = paymentOrderMonitor.lastStatusCheckAtMs;
                        if ((j == Long.MIN_VALUE ? Long.MAX_VALUE : jLongValue - j) < 5000) {
                            return;
                        }
                        paymentOrderMonitor.lastStatusCheckAtMs = jLongValue;
                        paymentOrderMonitor.lastPaymentPollAtMs = jLongValue;
                        MainViewModel.activate$default(vm, "status", null, null, null, null, null, 126);
                    }
                }
            }
        }
    }

    @Override // android.app.Activity
    public void onStop() {
        if (Process.myUid() / 100000 == 0) {
            MainViewModel vm = getVm();
            StateFlowImpl stateFlowImpl = vm.inForeground;
            Boolean bool = Boolean.FALSE;
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, bool);
            vm.broker.stopDiscovery();
        }
        super.onStop();
    }
}
