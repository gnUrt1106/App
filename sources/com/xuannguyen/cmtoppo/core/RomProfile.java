package com.xuannguyen.cmtoppo.core;

import androidx.tracing.Trace;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.SynchronizedLazyImpl;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RomProfile {
    public final List archiveFiles;
    public final byte[] archiveManifest;
    public final JSONObject artPolicy;
    public final boolean artTrial;
    public final String assetDirectory;
    public final JSONObject cloneUserPolicy;
    public final String completionPolicy;
    public final boolean copiesDevice;
    public final long cowBudget;
    public final boolean declaredPrebootDisplaySync;
    public final String deliveryFormat;
    public final String deviceId;
    public final JSONObject dormantSecondaryTrial;
    public final String effectiveContract;
    public final String effectiveContractHash;
    public final Set excludedImages;
    public final int executorProtocol;
    public final String flow;
    public final String hash;
    public final String id;
    public final List images;
    public final boolean isHistorical;
    public final boolean isLiteProfile;
    public final JSONObject json;
    public final String keepDataEngine;
    public final boolean keepLayout;
    public final boolean keepOptionalSourceOki;
    public final Set legacyOtaRestoreDevices;
    public final boolean managesTargetPreloader;
    public final boolean manualRoot;
    public final String oem;
    public final boolean optionalWipe;
    public final String packageRetentionPolicy;
    public final boolean preparationOnly;
    public final boolean preparesArt;
    public final byte[] raw;
    public final JSONObject recoveryPolicy;
    public final String releaseStatus;
    public final Map replacementAssets;
    public final Map replacements;
    public final List rescueImages;
    public final String rescueSetupAsset;
    public final String rescueSetupHash;
    public final byte[] rescueSetupManifest;
    public final long reserve;
    public final Long resizeTargetBytes;
    public final Long resizeTargetGroupBytes;
    public final String rootHash;
    public final String rootLabel;
    public final RuntimePackage runtime;
    public final boolean runtimeReady;
    public final int runtimeRevision;
    public final int schema;
    public final Map simLockPostbootHashes;
    public final byte[] simManifest;
    public final SourceCompatibility sourceCompatibility;
    public final String sourceFingerprint;
    public final String sourceKernel;
    public final List sourceNames;
    public final List sourceSizes;
    public final String sourceVersion;
    public final String systemSpacePolicy;
    public final String targetFingerprint;
    public final String targetVersion;
    public final long totalBytes;
    public final Set ueExtraOtaRestoreDevices;
    public final UeCatalog.LiteRuntime ueLite;
    public final SynchronizedLazyImpl ueSourceCompatibility$delegate;
    public final boolean userspaceCow;
    public final boolean wipeData;
    public static final Map ULTRA_KEEP_PARENTS = MapsKt__MapsKt.mapOf(new Pair("v2_x9u_cn16_glo17_keep", "v2_x9u_cn16_glo17_ota"), new Pair("v2_x9u_cn17_glo17_keep", "v2_x9u_cn17_glo17_ota"), new Pair("v2_x9u_glo16_glo17_keep", "v2_x9u_glo16_glo17_ota"), new Pair("v2_x9u_glo600_glo17_keep", "v2_x9u_glo600_glo17_ota"), new Pair("v2_x9u_glo17_glo17_keep", "v2_x9u_glo17_glo17_ota"), new Pair("v2_x9u_glo16_cn17_keep", "v2_x9u_glo16_cn17"), new Pair("v2_x9u_glo600_cn17_keep", "v2_x9u_glo600_cn17"), new Pair("v2_x9u_glo17_cn17_keep", "v2_x9u_glo17_cn17"), new Pair("v2_x9u_glo16_full17_keep", "v2_x9u_sim_glo17"), new Pair("v2_x9u_glo600_full17_keep", "v2_x9u_glo600_sim_glo17"), new Pair("v2_x9u_glo17_full17_keep", "v2_x9u_glo17_sim_fix"));
    public static final Map X9_SIM2 = MapsKt__MapsKt.mapOf(new Pair("mcf_ota", "e2ddae765fa79fb0b8bb8560b59afc12a571894bb603976a1746274ba2dce42c"), new Pair("modem", "b534baa56b78c76cd55f12544672211a61ee39d7245ad2c563fc1aedd309c13b"), new Pair("lk", "37b41ed1c6d32273d92ce5a9167a785332a320f59d35cef15e8ffd63d80fafb1"));
    public static final Set NEVER_WRITE = ArraysKt.toSet(new String[]{"preloader_raw", "rot_boot_fmc", "rot_boot_fw", "oplusstanvbk", "protect1", "protect2", "nvram", "nvdata", "nvcfg", "persist"});

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:1022:0x15ab  */
    /* JADX WARN: Code duplicated, block: B:1024:0x15b5  */
    /* JADX WARN: Code duplicated, block: B:1026:0x15b9  */
    /* JADX WARN: Code duplicated, block: B:1028:0x15be  */
    /* JADX WARN: Code duplicated, block: B:1030:0x15d2  */
    /* JADX WARN: Code duplicated, block: B:1031:0x15d5  */
    /* JADX WARN: Code duplicated, block: B:1035:0x15de  */
    /* JADX WARN: Code duplicated, block: B:1043:0x1614  */
    /* JADX WARN: Code duplicated, block: B:1048:0x1635  */
    /* JADX WARN: Code duplicated, block: B:1064:0x1662  */
    /* JADX WARN: Code duplicated, block: B:1067:0x166c  */
    /* JADX WARN: Code duplicated, block: B:1072:0x1694  */
    /* JADX WARN: Code duplicated, block: B:1091:0x1719  */
    /* JADX WARN: Code duplicated, block: B:1093:0x172f  */
    /* JADX WARN: Code duplicated, block: B:1095:0x173d  */
    /* JADX WARN: Code duplicated, block: B:1098:0x174e  */
    /* JADX WARN: Code duplicated, block: B:1099:0x175d  */
    /* JADX WARN: Code duplicated, block: B:1102:0x176f  */
    /* JADX WARN: Code duplicated, block: B:1104:0x1779  */
    /* JADX WARN: Code duplicated, block: B:1106:0x178e  */
    /* JADX WARN: Code duplicated, block: B:1335:0x1bae  */
    /* JADX WARN: Code duplicated, block: B:1352:0x1bfb  */
    /* JADX WARN: Code duplicated, block: B:1375:0x1c7c  */
    /* JADX WARN: Code duplicated, block: B:1378:0x1c84  */
    /* JADX WARN: Code duplicated, block: B:1552:0x1fad  */
    /* JADX WARN: Code duplicated, block: B:1555:0x1fcc  */
    /* JADX WARN: Code duplicated, block: B:2280:0x2b70  */
    /* JADX WARN: Code duplicated, block: B:2342:0x2c97  */
    /* JADX WARN: Code duplicated, block: B:2345:0x2cb1  */
    /* JADX WARN: Code duplicated, block: B:2376:0x2d44  */
    /* JADX WARN: Code duplicated, block: B:2378:0x2d4e  */
    /* JADX WARN: Code duplicated, block: B:2447:0x2e7e  */
    /* JADX WARN: Code duplicated, block: B:2449:0x2e89  */
    /* JADX WARN: Code duplicated, block: B:2452:0x2e9b  */
    /* JADX WARN: Code duplicated, block: B:2454:0x2ea5  */
    /* JADX WARN: Code duplicated, block: B:2460:0x2ec5  */
    /* JADX WARN: Code duplicated, block: B:2461:0x2ec8  */
    /* JADX WARN: Code duplicated, block: B:2467:0x2ed5  */
    /* JADX WARN: Code duplicated, block: B:2470:0x2edb  */
    /* JADX WARN: Code duplicated, block: B:2473:0x2ee7  */
    /* JADX WARN: Code duplicated, block: B:2476:0x2ef1  */
    /* JADX WARN: Code duplicated, block: B:2478:0x2f05  */
    /* JADX WARN: Code duplicated, block: B:2483:0x2f14  */
    /* JADX WARN: Code duplicated, block: B:2498:0x2f4d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:2499:0x2f4f  */
    /* JADX WARN: Code duplicated, block: B:2510:0x2f7d  */
    /* JADX WARN: Code duplicated, block: B:2567:0x3087 A[EDGE_INSN: B:2567:0x3087->B:2568:0x3091 BREAK  A[LOOP:16: B:2516:0x2f8d->B:3147:?]] */
    /* JADX WARN: Code duplicated, block: B:2570:0x3095  */
    /* JADX WARN: Code duplicated, block: B:2573:0x309d  */
    /* JADX WARN: Code duplicated, block: B:2576:0x30a7  */
    /* JADX WARN: Code duplicated, block: B:2578:0x30b7  */
    /* JADX WARN: Code duplicated, block: B:2580:0x30d6  */
    /* JADX WARN: Code duplicated, block: B:2582:0x30dc  */
    /* JADX WARN: Code duplicated, block: B:2584:0x30e4  */
    /* JADX WARN: Code duplicated, block: B:2590:0x30f0  */
    /* JADX WARN: Code duplicated, block: B:2592:0x30fa  */
    /* JADX WARN: Code duplicated, block: B:2605:0x3130  */
    /* JADX WARN: Code duplicated, block: B:2618:0x315b  */
    /* JADX WARN: Code duplicated, block: B:2621:0x3166  */
    /* JADX WARN: Code duplicated, block: B:2624:0x316e  */
    /* JADX WARN: Code duplicated, block: B:2626:0x3174  */
    /* JADX WARN: Code duplicated, block: B:2630:0x3192  */
    /* JADX WARN: Code duplicated, block: B:2631:0x3198  */
    /* JADX WARN: Code duplicated, block: B:2634:0x31a0  */
    /* JADX WARN: Code duplicated, block: B:2638:0x31b8  */
    /* JADX WARN: Code duplicated, block: B:2639:0x31bb  */
    /* JADX WARN: Code duplicated, block: B:2640:0x31be  */
    /* JADX WARN: Code duplicated, block: B:2643:0x31cc  */
    /* JADX WARN: Code duplicated, block: B:2645:0x31d2  */
    /* JADX WARN: Code duplicated, block: B:2649:0x31f0  */
    /* JADX WARN: Code duplicated, block: B:2650:0x31f6  */
    /* JADX WARN: Code duplicated, block: B:2653:0x31fe  */
    /* JADX WARN: Code duplicated, block: B:2655:0x3206  */
    /* JADX WARN: Code duplicated, block: B:2665:0x322f  */
    /* JADX WARN: Code duplicated, block: B:2668:0x323d  */
    /* JADX WARN: Code duplicated, block: B:2670:0x3247  */
    /* JADX WARN: Code duplicated, block: B:2703:0x32d7  */
    /* JADX WARN: Code duplicated, block: B:2706:0x32e5  */
    /* JADX WARN: Code duplicated, block: B:2708:0x32eb  */
    /* JADX WARN: Code duplicated, block: B:2712:0x3309  */
    /* JADX WARN: Code duplicated, block: B:2713:0x330f  */
    /* JADX WARN: Code duplicated, block: B:2716:0x3318  */
    /* JADX WARN: Code duplicated, block: B:2721:0x332e  */
    /* JADX WARN: Code duplicated, block: B:2724:0x3336  */
    /* JADX WARN: Code duplicated, block: B:2726:0x3342  */
    /* JADX WARN: Code duplicated, block: B:2727:0x3348  */
    /* JADX WARN: Code duplicated, block: B:2730:0x3351  */
    /* JADX WARN: Code duplicated, block: B:2733:0x335b  */
    /* JADX WARN: Code duplicated, block: B:2736:0x3365  */
    /* JADX WARN: Code duplicated, block: B:2738:0x3372  */
    /* JADX WARN: Code duplicated, block: B:2744:0x3387  */
    /* JADX WARN: Code duplicated, block: B:2765:0x33ec  */
    /* JADX WARN: Code duplicated, block: B:2767:0x33f2  */
    /* JADX WARN: Code duplicated, block: B:2768:0x3413  */
    /* JADX WARN: Code duplicated, block: B:2771:0x3419  */
    /* JADX WARN: Code duplicated, block: B:2776:0x3432  */
    /* JADX WARN: Code duplicated, block: B:2781:0x3442  */
    /* JADX WARN: Code duplicated, block: B:2797:0x3476 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:2798:0x3478  */
    /* JADX WARN: Code duplicated, block: B:2800:0x3486  */
    /* JADX WARN: Code duplicated, block: B:2807:0x3497  */
    /* JADX WARN: Code duplicated, block: B:2809:0x34ab  */
    /* JADX WARN: Code duplicated, block: B:2920:0x36ef  */
    /* JADX WARN: Code duplicated, block: B:2923:0x36fb  */
    /* JADX WARN: Code duplicated, block: B:2932:0x3714  */
    /* JADX WARN: Code duplicated, block: B:2934:0x372a  */
    /* JADX WARN: Code duplicated, block: B:2936:0x3730  */
    /* JADX WARN: Code duplicated, block: B:2938:0x373a  */
    /* JADX WARN: Code duplicated, block: B:2940:0x373e  */
    /* JADX WARN: Code duplicated, block: B:2942:0x3742  */
    /* JADX WARN: Code duplicated, block: B:2944:0x3747  */
    /* JADX WARN: Code duplicated, block: B:2947:0x3750  */
    /* JADX WARN: Code duplicated, block: B:2949:0x375a  */
    /* JADX WARN: Code duplicated, block: B:2951:0x3764  */
    /* JADX WARN: Code duplicated, block: B:2959:0x3780  */
    /* JADX WARN: Code duplicated, block: B:2996:0x37fd  */
    /* JADX WARN: Code duplicated, block: B:2998:0x3801  */
    /* JADX WARN: Code duplicated, block: B:3001:0x380d  */
    /* JADX WARN: Code duplicated, block: B:3003:0x3811  */
    /* JADX WARN: Code duplicated, block: B:3050:0x38d5  */
    /* JADX WARN: Code duplicated, block: B:3052:0x38e7  */
    /* JADX WARN: Code duplicated, block: B:3054:0x38f3  */
    /* JADX WARN: Code duplicated, block: B:3057:0x38fd  */
    /* JADX WARN: Code duplicated, block: B:3060:0x3907  */
    /* JADX WARN: Code duplicated, block: B:3067:0x391e  */
    /* JADX WARN: Code duplicated, block: B:3070:0x3925  */
    /* JADX WARN: Code duplicated, block: B:3073:0x392f  */
    /* JADX WARN: Code duplicated, block: B:3075:0x3941  */
    /* JADX WARN: Code duplicated, block: B:3076:0x3944  */
    /* JADX WARN: Code duplicated, block: B:3082:0x3950  */
    /* JADX WARN: Code duplicated, block: B:3087:0x3964  */
    /* JADX WARN: Code duplicated, block: B:3090:0x3982  */
    /* JADX WARN: Code duplicated, block: B:3115:0x09a5 A[EDGE_INSN: B:3115:0x09a5->B:481:0x09a5 BREAK  A[LOOP:1: B:477:0x0964->B:479:0x096d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:3118:0x0b8f A[EDGE_INSN: B:3118:0x0b8f->B:554:0x0b8f BREAK  A[LOOP:4: B:550:0x0b74->B:552:0x0b7d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:3119:0x0be0 A[EDGE_INSN: B:3119:0x0be0->B:563:0x0be0 BREAK  A[LOOP:5: B:559:0x0bb5->B:561:0x0bbe], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:3120:0x0c44 A[EDGE_INSN: B:3120:0x0c44->B:583:0x0c44 BREAK  A[LOOP:6: B:580:0x0c37->B:582:0x0c40], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:3198:0x394c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:3199:? A[LOOP:28: B:3071:0x3929->B:3199:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:3201:0x3916 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:3202:? A[LOOP:29: B:3058:0x3901->B:3202:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:3203:0x3998 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:3207:0x395e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:3209:0x3992 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:3213:0x3128 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:3214:0x3128 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:3215:0x3128 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:3223:0x3124 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:3247:0x16f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:3248:? A[LOOP:40: B:1065:0x1666->B:3248:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:3298:0x0dbc A[EDGE_INSN: B:3298:0x0dbc->B:613:0x0dbc BREAK  A[LOOP:53: B:615:0x0dde->B:621:0x0e19], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:330:0x06c1  */
    /* JADX WARN: Code duplicated, block: B:38:0x009f  */
    /* JADX WARN: Code duplicated, block: B:399:0x07f5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:448:0x08b3  */
    /* JADX WARN: Code duplicated, block: B:451:0x08c9  */
    /* JADX WARN: Code duplicated, block: B:452:0x08ce  */
    /* JADX WARN: Code duplicated, block: B:454:0x08d2  */
    /* JADX WARN: Code duplicated, block: B:460:0x08ea  */
    /* JADX WARN: Code duplicated, block: B:463:0x0906  */
    /* JADX WARN: Code duplicated, block: B:464:0x0909  */
    /* JADX WARN: Code duplicated, block: B:466:0x090c  */
    /* JADX WARN: Code duplicated, block: B:467:0x0911  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:470:0x091f  */
    /* JADX WARN: Code duplicated, block: B:471:0x0926  */
    /* JADX WARN: Code duplicated, block: B:473:0x092a  */
    /* JADX WARN: Code duplicated, block: B:476:0x093c  */
    /* JADX WARN: Code duplicated, block: B:479:0x096d A[LOOP:1: B:477:0x0964->B:479:0x096d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:480:0x099f  */
    /* JADX WARN: Code duplicated, block: B:483:0x09a9  */
    /* JADX WARN: Code duplicated, block: B:486:0x09b4  */
    /* JADX WARN: Code duplicated, block: B:487:0x09bf  */
    /* JADX WARN: Code duplicated, block: B:490:0x09cb  */
    /* JADX WARN: Code duplicated, block: B:491:0x09d6  */
    /* JADX WARN: Code duplicated, block: B:494:0x09e2  */
    /* JADX WARN: Code duplicated, block: B:497:0x09fc  */
    /* JADX WARN: Code duplicated, block: B:498:0x09ff  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:510:0x0a5e  */
    /* JADX WARN: Code duplicated, block: B:512:0x0a66  */
    /* JADX WARN: Code duplicated, block: B:516:0x0a95  */
    /* JADX WARN: Code duplicated, block: B:522:0x0aba  */
    /* JADX WARN: Code duplicated, block: B:528:0x0acf  */
    /* JADX WARN: Code duplicated, block: B:531:0x0ade  */
    /* JADX WARN: Code duplicated, block: B:534:0x0afa A[LOOP:3: B:532:0x0af4->B:534:0x0afa, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:536:0x0b14  */
    /* JADX WARN: Code duplicated, block: B:538:0x0b18  */
    /* JADX WARN: Code duplicated, block: B:539:0x0b29  */
    /* JADX WARN: Code duplicated, block: B:542:0x0b31  */
    /* JADX WARN: Code duplicated, block: B:543:0x0b35  */
    /* JADX WARN: Code duplicated, block: B:545:0x0b3b  */
    /* JADX WARN: Code duplicated, block: B:546:0x0b50  */
    /* JADX WARN: Code duplicated, block: B:549:0x0b5e  */
    /* JADX WARN: Code duplicated, block: B:552:0x0b7d A[LOOP:4: B:550:0x0b74->B:552:0x0b7d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:553:0x0b8d  */
    /* JADX WARN: Code duplicated, block: B:555:0x0b91  */
    /* JADX WARN: Code duplicated, block: B:558:0x0b9f  */
    /* JADX WARN: Code duplicated, block: B:561:0x0bbe A[LOOP:5: B:559:0x0bb5->B:561:0x0bbe, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:562:0x0bde  */
    /* JADX WARN: Code duplicated, block: B:564:0x0be2  */
    /* JADX WARN: Code duplicated, block: B:567:0x0be8  */
    /* JADX WARN: Code duplicated, block: B:569:0x0bee  */
    /* JADX WARN: Code duplicated, block: B:570:0x0bf1  */
    /* JADX WARN: Code duplicated, block: B:572:0x0bfd  */
    /* JADX WARN: Code duplicated, block: B:575:0x0c07  */
    /* JADX WARN: Code duplicated, block: B:576:0x0c0a  */
    /* JADX WARN: Code duplicated, block: B:579:0x0c21  */
    /* JADX WARN: Code duplicated, block: B:57:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:582:0x0c40 A[LOOP:6: B:580:0x0c37->B:582:0x0c40, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:584:0x0c49  */
    /* JADX WARN: Code duplicated, block: B:587:0x0c57  */
    /* JADX WARN: Code duplicated, block: B:590:0x0c73 A[LOOP:7: B:588:0x0c6d->B:590:0x0c73, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:591:0x0c86  */
    /* JADX WARN: Code duplicated, block: B:593:0x0c8c  */
    /* JADX WARN: Code duplicated, block: B:594:0x0c8f  */
    /* JADX WARN: Code duplicated, block: B:597:0x0d69  */
    /* JADX WARN: Code duplicated, block: B:599:0x0d71  */
    /* JADX WARN: Code duplicated, block: B:602:0x0d7b  */
    /* JADX WARN: Code duplicated, block: B:605:0x0d83 A[PHI: r60
      0x0d83: PHI (r60v15 java.lang.String) = (r60v17 java.lang.String), (r60v18 java.lang.String) binds: [B:604:0x0d81, B:600:0x0d78] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:607:0x0d86  */
    /* JADX WARN: Code duplicated, block: B:609:0x0d8c  */
    /* JADX WARN: Code duplicated, block: B:612:0x0dba  */
    /* JADX WARN: Code duplicated, block: B:614:0x0dc0  */
    /* JADX WARN: Code duplicated, block: B:617:0x0de8  */
    /* JADX WARN: Code duplicated, block: B:619:0x0e10  */
    /* JADX WARN: Code duplicated, block: B:620:0x0e13  */
    /* JADX WARN: Code duplicated, block: B:624:0x0e4c  */
    /* JADX WARN: Code duplicated, block: B:625:0x0e58  */
    /* JADX WARN: Code duplicated, block: B:65:0x0149  */
    /* JADX WARN: Code duplicated, block: B:68:0x014f  */
    /* JADX WARN: Code duplicated, block: B:691:0x0fe4 A[EDGE_INSN: B:691:0x0fe4->B:692:0x0fee BREAK  A[LOOP:47: B:631:0x0e68->B:690:0x0fde], PHI: r28
      0x0fe4: PHI (r28v2 java.lang.String) = (r6v4 java.lang.String), (r6v4 java.lang.String), (r28v4 java.lang.String) binds: [B:626:0x0e5a, B:628:0x0e60, B:3277:0x0fe4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:694:0x0ff4  */
    /* JADX WARN: Code duplicated, block: B:697:0x1005  */
    /* JADX WARN: Code duplicated, block: B:699:0x1009  */
    /* JADX WARN: Code duplicated, block: B:69:0x0156  */
    /* JADX WARN: Code duplicated, block: B:702:0x1015 A[LOOP:46: B:700:0x100f->B:702:0x1015, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:705:0x102a  */
    /* JADX WARN: Code duplicated, block: B:707:0x102e  */
    /* JADX WARN: Code duplicated, block: B:72:0x018e  */
    /* JADX WARN: Code duplicated, block: B:737:0x108e  */
    /* JADX WARN: Code duplicated, block: B:739:0x1092  */
    /* JADX WARN: Code duplicated, block: B:741:0x10cc  */
    /* JADX WARN: Code duplicated, block: B:74:0x0194  */
    /* JADX WARN: Code duplicated, block: B:75:0x0199  */
    /* JADX WARN: Code duplicated, block: B:76:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:78:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:80:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:81:0x0213  */
    /* JADX WARN: Code duplicated, block: B:84:0x0227  */
    /* JADX WARN: Code duplicated, block: B:862:0x12ca  */
    /* JADX WARN: Code duplicated, block: B:89:0x0233  */
    /* JADX WARN: Code duplicated, block: B:975:0x1515  */
    /* JADX WARN: Code duplicated, block: B:976:0x1518  */
    /* JADX WARN: Code duplicated, block: B:979:0x1520  */
    /* JADX WARN: Code duplicated, block: B:981:0x1528  */
    /* JADX WARN: Code duplicated, block: B:982:0x152b  */
    /* JADX WARN: Code duplicated, block: B:985:0x1533  */
    /* JADX WARN: Code duplicated, block: B:986:0x1535  */
    /* JADX WARN: Code duplicated, block: B:989:0x1544  */
    /* JADX WARN: Code restructure failed: missing block: B:1044:0x162e, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r58.json.getJSONObject("device").getJSONArray(r11).toString(), "[\"26015\"]") != false) goto L1049;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1236:0x1a0c, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(new org.json.JSONObject(r58.effectiveContract).getJSONObject("identityLoaders").toString(), r5.toString()) != false) goto L1237;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1597:0x2058, code lost:
    
        if (r3 == 18) goto L1601;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1645:0x2122, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r58.id, "v2_x10_glo103_full_".concat(r58.wipeData ? "wipe" : r5)) != false) goto L1649;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1769:0x236e, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r58.deviceId, r13) != false) goto L1774;
     */
    /* JADX WARN: Code restructure failed: missing block: B:2463:0x2ece, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r3, r10) != false) goto L2468;
     */
    /* JADX WARN: Code restructure failed: missing block: B:2563:0x3080, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5, r3) != false) goto L2568;
     */
    /* JADX WARN: Code restructure failed: missing block: B:2801:0x348c, code lost:
    
        if (r1.longValue() == r4) goto L2805;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x05e2, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6.getString("admission"), (getN6Lab() || !(r58.cloneUserPolicy == null || getPublicCloneUsers())) ? "allowlisted_lab" : "approval_only") != false) goto L297;
     */
    /* JADX WARN: Code restructure failed: missing block: B:419:0x0846, code lost:
    
        if (r6.length() == 0) goto L420;
     */
    /* JADX WARN: Code restructure failed: missing block: B:433:0x0872, code lost:
    
        if (r58.artTrial == false) goto L435;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x022c, code lost:
    
        if (r1 == true) goto L90;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:2578:0x30b7, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:607:0x0d86, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v171, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v175 */
    /* JADX WARN: Type inference failed for: r10v226 */
    /* JADX WARN: Type inference failed for: r10v227 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v156 */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.lang.Iterable, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r15v121 */
    /* JADX WARN: Type inference failed for: r15v122 */
    /* JADX WARN: Type inference failed for: r15v3, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v642 */
    /* JADX WARN: Type inference failed for: r1v643 */
    /* JADX WARN: Type inference failed for: r1v644 */
    /* JADX WARN: Type inference failed for: r1v68 */
    /* JADX WARN: Type inference failed for: r1v69, types: [com.xuannguyen.cmtoppo.core.SourceCompatibility] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r22v1 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v557, types: [kotlin.collections.EmptyMap] */
    /* JADX WARN: Type inference failed for: r2v562, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v584 */
    /* JADX WARN: Type inference failed for: r2v585 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v226 */
    /* JADX WARN: Type inference failed for: r4v228, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v229 */
    /* JADX WARN: Type inference failed for: r4v231, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r6v157 */
    /* JADX WARN: Type inference failed for: r6v158 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r7v54 */
    /* JADX WARN: Type inference failed for: r7v56, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v79 */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v523 */
    /* JADX WARN: Type inference failed for: r9v524 */
    /* JADX WARN: Type inference failed for: r9v525, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v527 */
    /* JADX WARN: Type inference failed for: r9v528 */
    /* JADX WARN: Type inference failed for: r9v529 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public RomProfile(byte[] r59, java.lang.String r60, com.xuannguyen.cmtoppo.core.RuntimePackage r61, com.xuannguyen.cmtoppo.core.UeCatalog.LiteRuntime r62, java.lang.String r63) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 14830
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.core.RomProfile.<init>(byte[], java.lang.String, com.xuannguyen.cmtoppo.core.RuntimePackage, com.xuannguyen.cmtoppo.core.UeCatalog$LiteRuntime, java.lang.String):void");
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004d  */
    /* JADX WARN: Code duplicated, block: B:17:0x0054  */
    /* JADX WARN: Code duplicated, block: B:22:0x006b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0083  */
    /* JADX WARN: Code duplicated, block: B:30:0x0098  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00fe A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:? A[LOOP:0: B:31:0x009c->B:46:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:33:0x00a2, please report this as an issue */
    public final boolean acceptsArchive(String str, String str2, String str3) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        List listStrings;
        Iterator it;
        Pattern patternCompile;
        String strDeviceByProject;
        ErrorCode$EnumUnboxingLocalUtility.m(str, str2, str3);
        SourceCompatibility sourceCompatibility = this.sourceCompatibility;
        if (sourceCompatibility != null) {
            JSONObject jSONObject = sourceCompatibility.policy;
            JSONObject jSONObject2 = sourceCompatibility.source;
            JSONObject jSONObject3 = sourceCompatibility.profile;
            if (sourceCompatibility.family == null && Intrinsics.areEqual(jSONObject3.optString("snapshotBackend"), "oem_update_engine")) {
                String strOptString2 = jSONObject3.optString("exactFingerprint");
                strOptString2.getClass();
                if (!StringsKt.isBlank(strOptString2)) {
                    String strOptString3 = jSONObject2.optString("manifestFingerprint");
                    strOptString3.getClass();
                    if (StringsKt.isBlank(strOptString3)) {
                        String string = jSONObject3.getString("exactFingerprint");
                        string.getClass();
                        if (sourceCompatibility.exactBuildMatches(str, string)) {
                            if (DeviceIdentityResolver.globalDeviceByFingerprint(str) != null) {
                                jSONObjectOptJSONObject = jSONObject.optJSONObject("archive");
                                if (jSONObjectOptJSONObject == null) {
                                    strOptString = jSONObject2.optString("fingerprintBrand", "OPPO");
                                    listStrings = SourceCompatibility.strings("products", jSONObjectOptJSONObject);
                                    if (!listStrings.isEmpty()) {
                                        it = listStrings.iterator();
                                        while (it.hasNext()) {
                                            if (StringsKt__StringsJVMKt.startsWith(str, strOptString + "/" + ((String) it.next()) + "/", false)) {
                                                patternCompile = Pattern.compile("(?<![0-9.])" + jSONObjectOptJSONObject.getString("versionPattern") + "(?![0-9.])");
                                                patternCompile.getClass();
                                                if (patternCompile.matcher(str2).find()) {
                                                    return true;
                                                }
                                            }
                                        }
                                    }
                                } else if (jSONObject.optBoolean("archiveRecognized")) {
                                }
                            } else {
                                jSONObjectOptJSONObject = jSONObject.optJSONObject("archive");
                                if (jSONObjectOptJSONObject == null) {
                                    strOptString = jSONObject2.optString("fingerprintBrand", "OPPO");
                                    listStrings = SourceCompatibility.strings("products", jSONObjectOptJSONObject);
                                    if (!listStrings.isEmpty()) {
                                        it = listStrings.iterator();
                                        while (it.hasNext()) {
                                            if (StringsKt__StringsJVMKt.startsWith(str, strOptString + "/" + ((String) it.next()) + "/", false)) {
                                                patternCompile = Pattern.compile("(?<![0-9.])" + jSONObjectOptJSONObject.getString("versionPattern") + "(?![0-9.])");
                                                patternCompile.getClass();
                                                if (patternCompile.matcher(str2).find()) {
                                                    return true;
                                                }
                                            }
                                        }
                                    }
                                } else if (jSONObject.optBoolean("archiveRecognized")) {
                                }
                            }
                        }
                    } else if (DeviceIdentityResolver.globalDeviceByFingerprint(str) != null) {
                        jSONObjectOptJSONObject = jSONObject.optJSONObject("archive");
                        if (jSONObjectOptJSONObject == null) {
                            strOptString = jSONObject2.optString("fingerprintBrand", "OPPO");
                            listStrings = SourceCompatibility.strings("products", jSONObjectOptJSONObject);
                            if (!listStrings.isEmpty()) {
                                it = listStrings.iterator();
                                while (it.hasNext()) {
                                    if (StringsKt__StringsJVMKt.startsWith(str, strOptString + "/" + ((String) it.next()) + "/", false)) {
                                        patternCompile = Pattern.compile("(?<![0-9.])" + jSONObjectOptJSONObject.getString("versionPattern") + "(?![0-9.])");
                                        patternCompile.getClass();
                                        if (patternCompile.matcher(str2).find()) {
                                            return true;
                                        }
                                    }
                                }
                            }
                        } else if (jSONObject.optBoolean("archiveRecognized")) {
                        }
                    } else {
                        jSONObjectOptJSONObject = jSONObject.optJSONObject("archive");
                        if (jSONObjectOptJSONObject == null) {
                            strOptString = jSONObject2.optString("fingerprintBrand", "OPPO");
                            listStrings = SourceCompatibility.strings("products", jSONObjectOptJSONObject);
                            if (!listStrings.isEmpty()) {
                                it = listStrings.iterator();
                                while (it.hasNext()) {
                                    if (StringsKt__StringsJVMKt.startsWith(str, strOptString + "/" + ((String) it.next()) + "/", false)) {
                                        patternCompile = Pattern.compile("(?<![0-9.])" + jSONObjectOptJSONObject.getString("versionPattern") + "(?![0-9.])");
                                        patternCompile.getClass();
                                        if (patternCompile.matcher(str2).find()) {
                                            return true;
                                        }
                                    }
                                }
                            }
                        } else if (jSONObject.optBoolean("archiveRecognized")) {
                        }
                    }
                } else if (DeviceIdentityResolver.globalDeviceByFingerprint(str) != null) {
                    jSONObjectOptJSONObject = jSONObject.optJSONObject("archive");
                    if (jSONObjectOptJSONObject == null) {
                        strOptString = jSONObject2.optString("fingerprintBrand", "OPPO");
                        listStrings = SourceCompatibility.strings("products", jSONObjectOptJSONObject);
                        if (!listStrings.isEmpty()) {
                            it = listStrings.iterator();
                            while (it.hasNext()) {
                                if (StringsKt__StringsJVMKt.startsWith(str, strOptString + "/" + ((String) it.next()) + "/", false)) {
                                    patternCompile = Pattern.compile("(?<![0-9.])" + jSONObjectOptJSONObject.getString("versionPattern") + "(?![0-9.])");
                                    patternCompile.getClass();
                                    if (patternCompile.matcher(str2).find()) {
                                        return true;
                                    }
                                }
                            }
                        }
                    } else if (jSONObject.optBoolean("archiveRecognized")) {
                    }
                } else {
                    jSONObjectOptJSONObject = jSONObject.optJSONObject("archive");
                    if (jSONObjectOptJSONObject == null) {
                        strOptString = jSONObject2.optString("fingerprintBrand", "OPPO");
                        listStrings = SourceCompatibility.strings("products", jSONObjectOptJSONObject);
                        if (!listStrings.isEmpty()) {
                            it = listStrings.iterator();
                            while (it.hasNext()) {
                                if (StringsKt__StringsJVMKt.startsWith(str, strOptString + "/" + ((String) it.next()) + "/", false)) {
                                    patternCompile = Pattern.compile("(?<![0-9.])" + jSONObjectOptJSONObject.getString("versionPattern") + "(?![0-9.])");
                                    patternCompile.getClass();
                                    if (patternCompile.matcher(str2).find()) {
                                        return true;
                                    }
                                }
                            }
                        }
                    } else if (jSONObject.optBoolean("archiveRecognized")) {
                    }
                }
            } else if ((DeviceIdentityResolver.globalDeviceByFingerprint(str) != null || (strDeviceByProject = DeviceIdentityResolver.deviceByProject(str3)) == null || !(!strDeviceByProject.equals(sourceCompatibility.device.getString("id")))) && !Intrinsics.areEqual(jSONObject3.getString("flow"), "sim2")) {
                jSONObjectOptJSONObject = jSONObject.optJSONObject("archive");
                if (jSONObjectOptJSONObject == null) {
                    if (jSONObject.optBoolean("archiveRecognized") || !sourceCompatibility.recognizes(str, str2, str3)) {
                        break;
                    }
                    return true;
                }
                strOptString = jSONObject2.optString("fingerprintBrand", "OPPO");
                listStrings = SourceCompatibility.strings("products", jSONObjectOptJSONObject);
                if (!listStrings.isEmpty()) {
                    it = listStrings.iterator();
                    while (it.hasNext()) {
                        if (StringsKt__StringsJVMKt.startsWith(str, strOptString + "/" + ((String) it.next()) + "/", false)) {
                            patternCompile = Pattern.compile("(?<![0-9.])" + jSONObjectOptJSONObject.getString("versionPattern") + "(?![0-9.])");
                            patternCompile.getClass();
                            if (patternCompile.matcher(str2).find()) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean acceptsKernel(String str, String str2) {
        str.getClass();
        str2.getClass();
        SourceCompatibility sourceCompatibility = this.sourceCompatibility;
        if (sourceCompatibility != null) {
            return sourceCompatibility.acceptsKernel(str, str2);
        }
        return str.length() > 0 && str.equals(this.sourceKernel);
    }

    public final boolean getApprovalOnlyKeep() {
        return getKeepLab() && Intrinsics.areEqual(this.json.optString("keepDataRelease"), "approval_only_trial");
    }

    public final boolean getBootSetupRequired() {
        JSONObject jSONObjectOptJSONObject;
        SourceCompatibility sourceCompatibility = this.sourceCompatibility;
        return (sourceCompatibility == null || (jSONObjectOptJSONObject = sourceCompatibility.policy.optJSONObject("behavior")) == null || !jSONObjectOptJSONObject.optBoolean("bootSetupRequired", false)) ? false : true;
    }

    public final boolean getCapacityGuard() {
        return Intrinsics.areEqual(this.flow, "capacity_guard");
    }

    public final boolean getDevicePolicy() {
        return Intrinsics.areEqual(this.flow, "device_policy");
    }

    public final List getEngineApprovals$app() {
        boolean publicOem = getPublicOem();
        JSONObject jSONObject = this.json;
        if (!publicOem) {
            return UnsignedKt.listOf(jSONObject.getString("engineApprovalSha256"));
        }
        Set set = OemProfilePolicy.fields;
        return OemProfilePolicy.approvals(jSONObject);
    }

    public final boolean getFamilyKeep() {
        return Intrinsics.areEqual(this.keepDataEngine, "coloros_target_boot_v1");
    }

    public final boolean getInlineCapacityGuard() {
        JSONObject jSONObjectOptJSONObject = this.json.optJSONObject("resize");
        return Intrinsics.areEqual(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("mode") : null, "ota_capacity");
    }

    public final boolean getInstallCommittedCompletion() {
        return Intrinsics.areEqual(this.completionPolicy, "install_committed");
    }

    public final boolean getKeepLab() {
        return this.executorProtocol == 2;
    }

    public final boolean getKeepReserve() {
        Set set = OemProfilePolicy.fields;
        return OemProfilePolicy.keepReserve(this.json);
    }

    public final boolean getLegacyLayoutSession() {
        return (this.resizeTargetBytes == null || getPublicOem()) ? false : true;
    }

    public final boolean getLocalPreparation() {
        if (this.copiesDevice || getCapacityGuard() || getDevicePolicy()) {
            return true;
        }
        return getSuperSync() && !getVivoCnCamera();
    }

    public final boolean getModern() {
        return this.schema == 2;
    }

    public final boolean getN6Lab() {
        return Intrinsics.areEqual(this.json.optString("labChannel"), "n6-trial");
    }

    public final boolean getN6Preload() {
        if (!Intrinsics.areEqual(this.deviceId, "find_n6") || !Intrinsics.areEqual(this.sourceVersion, "PLP110_17.0.0.109(CN01)")) {
            return false;
        }
        JSONObject jSONObject = this.json;
        return Intrinsics.areEqual(jSONObject.getString("rootKind"), "async") && ArraysKt.toSet(new String[]{"eebcfa7c5997c5c929434ef2d7eabf92a0a240f6be26bef6248360bbf904ffd3", "4d43e8ab421b92eb9e4614cdfe92369291f10ccbbf99b2d0f0edde90bf429074"}).contains(this.rootHash) && Intrinsics.areEqual(jSONObject.getString("rootAsset"), "core/n6_preload/x9_fixed.so");
    }

    public final boolean getN6PublicTrial() {
        return Intrinsics.areEqual(this.deviceId, "find_n6") && !getN6Lab() && Intrinsics.areEqual(this.json.optString("releaseStatus"), "approval_only_trial");
    }

    public final boolean getOemEngine() {
        return Intrinsics.areEqual(this.json.optString("snapshotBackend"), "oem_update_engine");
    }

    public final boolean getOemManifestAlias() {
        if (getPublicOem()) {
            String strOptString = this.json.optString("exactFingerprint");
            strOptString.getClass();
            if (StringsKt.isBlank(strOptString)) {
                String str = this.id;
                if ((StringsKt__StringsJVMKt.endsWith(str, "_ue_wipe", false) || StringsKt__StringsJVMKt.endsWith(str, "_ue_keep", false)) && ArraysKt.toSet(new String[]{"find_x8", "find_x8_pro", "find_x9", "find_x9_pro"}).contains(this.deviceId) && getSourceRegion().equals("GLO")) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean getOemReady() {
        List enginePackages;
        boolean zAreEqual = Intrinsics.areEqual(this.json.optString("id"), "v2_x9pro_glo17_102_full_keep");
        UeCatalog.LiteRuntime liteRuntime = this.ueLite;
        RuntimePackage runtimePackage = this.runtime;
        if (zAreEqual) {
            return (runtimePackage == null && liteRuntime == null) ? false : true;
        }
        if (getPublicOem()) {
            if (runtimePackage == null || (enginePackages = runtimePackage.getEnginePackages()) == null) {
                enginePackages = liteRuntime != null ? liteRuntime.enginePackages : null;
            }
            if (enginePackages == null || !(!enginePackages.isEmpty())) {
                return false;
            }
        }
        return true;
    }

    public final boolean getOptionalSourceOki() {
        ProfileRegistration registration = getRegistration();
        boolean z = registration != null && registration.optionalSourceOki;
        JSONObject jSONObject = this.json;
        if (jSONObject.optBoolean("optionalSourceOki", z)) {
            if (this.isLiteProfile ? jSONObject.optBoolean("liteOptionalSourceOki", false) : Intrinsics.areEqual(CollectionsKt.lastOrNull(this.sourceNames), "system_dlkm_oki")) {
                return true;
            }
        }
        return false;
    }

    public final VivoPackageSpec getPrimaryVivoPackage() {
        List enginePackages;
        Object next;
        RuntimePackage runtimePackage = this.runtime;
        if (runtimePackage == null || (enginePackages = runtimePackage.getEnginePackages()) == null) {
            UeCatalog.LiteRuntime liteRuntime = this.ueLite;
            enginePackages = liteRuntime != null ? liteRuntime.enginePackages : null;
        }
        if (enginePackages != null) {
            Iterator it = enginePackages.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((EnginePackage) next).vivoPackage == null);
            EnginePackage enginePackage = (EnginePackage) next;
            if (enginePackage != null) {
                return enginePackage.vivoPackage;
            }
        }
        return null;
    }

    public final boolean getPro16Keep() {
        return RomProfileKt.pro16KeepVersions.containsKey(this.json.getString("id"));
    }

    public final boolean getProtectsConversionFromOta() {
        boolean regionalGlo17 = getRegionalGlo17();
        boolean z = this.wipeData;
        if (regionalGlo17 && z) {
            return true;
        }
        if (getSimLockUpgrade() && !Intrinsics.areEqual(this.sourceVersion, this.targetVersion)) {
            return true;
        }
        String x10Policy = getX10Policy();
        x10Policy.getClass();
        if (x10Policy.length() > 0 || Intrinsics.areEqual(this.id, "v2_padmini_glo16_601_global16_601_cnodm_wipe")) {
            return true;
        }
        String str = this.deviceId;
        if (Intrinsics.areEqual(str, "find_x10") && !getPublicOem() && this.runtimeReady && z) {
            return true;
        }
        if (Intrinsics.areEqual(str, "find_n5") && ArraysKt.toSet(new String[]{"protect", "restore"}).contains(this.json.optString("n5Policy"))) {
            return true;
        }
        return getPublicOem() && getTargetRegion().equals("GLO") && Intrinsics.areEqual(str, "oppo_pad_mini");
    }

    public final boolean getPublicCloneUsers() {
        return this.cloneUserPolicy != null && Intrinsics.areEqual(this.json.optString("keepUserRelease"), "public");
    }

    public final boolean getPublicKeep() {
        return getApprovalOnlyKeep() || getQrKeep();
    }

    public final boolean getPublicOem() {
        JSONObject jSONObjectOptJSONObject = this.json.optJSONObject("enginePolicy");
        return jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optInt("schema") == 2;
    }

    public final boolean getQrKeep() {
        return getKeepLab() && Intrinsics.areEqual(this.json.optString("keepDataRelease"), "qr_public");
    }

    public final boolean getRegionalGlo17() {
        return this.json.has("regionalVariant");
    }

    public final ProfileRegistration getRegistration() {
        Map map = ProfileRegistry.entries;
        return (ProfileRegistration) ProfileRegistry.entries.get(this.id);
    }

    public final boolean getRestoresOta() {
        return restoresOtaFor(true);
    }

    public final String getRuntimeChannel() {
        if (getPublicOem()) {
            return "ue";
        }
        if (getN6Lab()) {
            return "n6-trial";
        }
        if (this.artTrial || !(this.cloneUserPolicy == null || getPublicCloneUsers())) {
            return "x9pro-keep-trial";
        }
        return (!getPublicKeep() && getKeepLab()) ? "x9pro-keep-trial" : "";
    }

    public final boolean getSameSlot() {
        return getSimUpgrade() || getCapacityGuard() || getDevicePolicy() || getSuperSync();
    }

    public final boolean getSeparateFinalVerification() {
        JSONObject jSONObjectOptJSONObject;
        SourceCompatibility sourceCompatibility = this.sourceCompatibility;
        return (sourceCompatibility == null || (jSONObjectOptJSONObject = sourceCompatibility.policy.optJSONObject("behavior")) == null || !jSONObjectOptJSONObject.optBoolean("separateFinalVerification", false)) ? false : true;
    }

    public final boolean getSignedIdentity() {
        if (getKeepLab()) {
            return !getPublicOem() || this.json.getJSONObject("enginePolicy").getJSONObject("baseFields").optInt("executorProtocol", 1) == 2;
        }
        return false;
    }

    public final boolean getSimLockUpgrade() {
        return Intrinsics.areEqual(this.flow, "sim_lock_upgrade");
    }

    public final boolean getSimUpgrade() {
        return Intrinsics.areEqual(this.flow, "sim_sms");
    }

    public final List getSourceFamilies$app() {
        ArrayList arrayList;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject = this.json.optJSONObject("source");
        if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("families")) != null) {
            IntRange intRangeUntil = UnsignedKt.until(0, jSONArrayOptJSONArray.length());
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil));
            Iterator it = intRangeUntil.iterator();
            while (true) {
                IntProgressionIterator intProgressionIterator = (IntProgressionIterator) it;
                if (!intProgressionIterator.hasNext) {
                    break;
                }
                arrayList.add(jSONArrayOptJSONArray.getString(intProgressionIterator.nextInt()));
            }
        } else {
            arrayList = null;
        }
        return arrayList == null ? EmptyList.INSTANCE : arrayList;
    }

    public final String getSourceRegion() {
        String strOptString = this.json.optString("sourceRegion");
        if (StringsKt.isBlank(strOptString)) {
            return StringsKt__StringsJVMKt.startsWith(this.sourceFingerprint, "OPPO/PLG110/", false) ? "CN" : "GLO";
        }
        return strOptString;
    }

    public final boolean getSuperSync() {
        return Intrinsics.areEqual(this.flow, "super_sync");
    }

    public final boolean getTargetBootArt() {
        if (this.artPolicy == null) {
            return this.isLiteProfile && this.json.optBoolean("liteTargetBootArt", false);
        }
        return true;
    }

    public final String getTargetMarket() {
        JSONObject jSONObject = this.json;
        String strOptString = jSONObject.optString("targetMarket");
        if (!StringsKt.isBlank(strOptString)) {
            return strOptString;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("regionalVariant");
        String strOptString2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("region") : null;
        return strOptString2 == null ? "" : strOptString2;
    }

    public final String getTargetRegion() {
        String strOptString = this.json.optString("targetRegion");
        if (StringsKt.isBlank(strOptString)) {
            return StringsKt__StringsJVMKt.startsWith(this.targetFingerprint, "OPPO/PLG110/", false) ? "CN" : "GLO";
        }
        return strOptString;
    }

    public final String getUeMarket() {
        if (!getTargetRegion().equals("GLO")) {
            return "";
        }
        if (!StringsKt.isBlank(getTargetMarket())) {
            return getTargetMarket();
        }
        if (isVivo()) {
            return getVivoDefaultMarket();
        }
        String str = this.targetFingerprint;
        if (!StringsKt.isBlank(RomProfileKt.inferOplusFingerprintMarket(str))) {
            return RomProfileKt.inferOplusFingerprintMarket(str);
        }
        String str2 = this.deviceId;
        if (Intrinsics.areEqual(str2, "oppo_pad_mini") || Intrinsics.areEqual(str2, "oneplus_15") || Intrinsics.areEqual(str2, "oneplus_ace_6t")) {
            return "IN";
        }
        if (Intrinsics.areEqual(str2, "find_n6") || Intrinsics.areEqual(str2, "find_x8_pro")) {
            return "TH";
        }
        return ArraysKt.toSet(new String[]{"find_x8", "find_x9", "find_x9_pro", "find_x10", "find_x10_pro_max", "find_x9_ultra", "find_n3"}).contains(str2) ? "VN" : "";
    }

    public final boolean getUsesUeFlowUi() {
        return getOemEngine() || getVivoInPlaceFlow();
    }

    public final String getVivoBootHardware() {
        JSONObject jSONObjectOptJSONObject;
        String str;
        VivoPackageSpec primaryVivoPackage = getPrimaryVivoPackage();
        if (primaryVivoPackage != null && (str = primaryVivoPackage.bootHardware) != null) {
            return str;
        }
        JSONObject jSONObject = this.json;
        String strOptString = jSONObject.optString("bootHardware");
        if (StringsKt.isBlank(strOptString)) {
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("device");
            String strOptString2 = (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("vivoConfig")) == null) ? null : jSONObjectOptJSONObject.optString("bootHardware");
            if (strOptString2 == null) {
                strOptString2 = "";
            }
            strOptString = strOptString2;
        }
        return StringsKt.trim(strOptString).toString();
    }

    public final boolean getVivoCalibrat19Required() {
        Boolean bool;
        if (getVivoNoCalibratFlow()) {
            return false;
        }
        VivoPackageSpec primaryVivoPackage = getPrimaryVivoPackage();
        if (primaryVivoPackage != null && (bool = primaryVivoPackage.calibrat19Required) != null) {
            return bool.booleanValue();
        }
        JSONObject jSONObject = this.json;
        if (!jSONObject.has("calibrat19Required") || jSONObject.isNull("calibrat19Required")) {
            return ArraysKt.toSet(new String[]{"vivo_x300_pro", "vivo_x300"}).contains(this.deviceId) && getVivoDirection().equals("cn_to_global");
        }
        return jSONObject.optBoolean("calibrat19Required");
    }

    public final String getVivoCalibratMode() {
        JSONObject jSONObjectOptJSONObject;
        String str;
        if (getVivoNoCalibratFlow()) {
            return "none";
        }
        VivoPackageSpec primaryVivoPackage = getPrimaryVivoPackage();
        if (primaryVivoPackage != null && (str = primaryVivoPackage.calibratMode) != null) {
            return str;
        }
        JSONObject jSONObject = this.json;
        String strOptString = jSONObject.optString("calibratMode");
        if (StringsKt.isBlank(strOptString)) {
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("device");
            String strOptString2 = (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("vivoConfig")) == null) ? null : jSONObjectOptJSONObject.optString("calibratMode");
            if (strOptString2 == null) {
                strOptString2 = "";
            }
            strOptString = strOptString2;
        }
        if (!StringsKt.isBlank(strOptString)) {
            return strOptString;
        }
        GeneratedVivoModelPolicy generatedVivoModelPolicy = (GeneratedVivoModelPolicy) GeneratedOemPolicy.VIVO_MODEL_POLICIES.get(this.deviceId);
        if (generatedVivoModelPolicy != null) {
            return generatedVivoModelPolicy.calibratMode;
        }
        return getVivoCalibrat19Required() ? "calibrat19" : "none";
    }

    public final boolean getVivoCnCamera() {
        return isVivo() && getSuperSync() && Intrinsics.areEqual(this.json.optString("snapshotBackend"), "vivo_cn_camera");
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0036  */
    /* JADX WARN: Code duplicated, block: B:24:0x0044  */
    /* JADX WARN: Code duplicated, block: B:27:0x004e  */
    /* JADX WARN: Code duplicated, block: B:29:0x005a  */
    /* JADX WARN: Code duplicated, block: B:30:0x005d  */
    public final String getVivoDefaultMarket() {
        List enginePackages;
        String strOptString;
        GeneratedVivoModelPolicy generatedVivoModelPolicy;
        VivoPackageSpec vivoPackageSpec;
        Object obj = null;
        RuntimePackage runtimePackage = this.runtime;
        if (runtimePackage == null || (enginePackages = runtimePackage.getEnginePackages()) == null) {
            UeCatalog.LiteRuntime liteRuntime = this.ueLite;
            enginePackages = liteRuntime != null ? liteRuntime.enginePackages : null;
        }
        if (enginePackages != null) {
            for (Object obj2 : enginePackages) {
                if (((EnginePackage) obj2).vivoPackage != null) {
                    obj = obj2;
                    break;
                }
            }
            EnginePackage enginePackage = (EnginePackage) obj;
            if (enginePackage == null || (vivoPackageSpec = enginePackage.vivoPackage) == null) {
                strOptString = this.json.optString("defaultMarket");
                if (StringsKt.isBlank(strOptString)) {
                    strOptString = getTargetMarket();
                }
                if (StringsKt.isBlank(strOptString)) {
                    generatedVivoModelPolicy = (GeneratedVivoModelPolicy) GeneratedOemPolicy.VIVO_MODEL_POLICIES.get(this.deviceId);
                    if (generatedVivoModelPolicy != null) {
                        strOptString = generatedVivoModelPolicy.defaultMarket;
                    } else {
                        strOptString = "VN";
                    }
                }
            } else {
                strOptString = vivoPackageSpec.defaultMarket;
            }
        } else {
            strOptString = this.json.optString("defaultMarket");
            if (StringsKt.isBlank(strOptString)) {
                strOptString = getTargetMarket();
            }
            if (StringsKt.isBlank(strOptString)) {
                generatedVivoModelPolicy = (GeneratedVivoModelPolicy) GeneratedOemPolicy.VIVO_MODEL_POLICIES.get(this.deviceId);
                if (generatedVivoModelPolicy != null) {
                    strOptString = generatedVivoModelPolicy.defaultMarket;
                } else {
                    strOptString = "VN";
                }
            }
        }
        Map vivoTargetMarkets = getVivoTargetMarkets();
        return (vivoTargetMarkets.isEmpty() || vivoTargetMarkets.containsKey(strOptString)) ? strOptString : (String) CollectionsKt.first(vivoTargetMarkets.keySet());
    }

    public final boolean getVivoDeviceNotice() {
        return isVivo() && getSuperSync() && Intrinsics.areEqual(this.json.optString("snapshotBackend"), "vivo_device_notice");
    }

    public final boolean getVivoDeviceNoticeWipe() {
        return isVivo() && Intrinsics.areEqual(this.flow, "global_repair") && (StringsKt__StringsJVMKt.endsWith(this.id, "_device_notice_wipe", false) || getVivoDirection().equals("global_repair"));
    }

    public final String getVivoDirection() {
        String str;
        VivoPackageSpec primaryVivoPackage = getPrimaryVivoPackage();
        if (primaryVivoPackage != null && (str = primaryVivoPackage.direction) != null) {
            return str;
        }
        JSONObject jSONObject = this.json;
        String strOptString = jSONObject.optString("direction");
        if (StringsKt.isBlank(strOptString)) {
            strOptString = jSONObject.optString("flow");
        }
        if (StringsKt.isBlank(strOptString)) {
            return getTargetRegion().equals("CN") ? "global_to_cn" : "cn_to_global";
        }
        return strOptString;
    }

    public final boolean getVivoInPlaceFlow() {
        return getVivoRegionSwitch() || getVivoSm31Stage2() || getVivoRfUpgrade() || getVivoPreloadStage2() || getVivoCnCamera() || getVivoZaloAudio() || getVivoDeviceNotice();
    }

    public final boolean getVivoNoCalibratFlow() {
        return getVivoRegionSwitch() || getVivoSm31Stage2() || getVivoRfUpgrade() || getVivoPreloadStage2() || getVivoCnCamera() || getVivoZaloAudio() || getVivoDeviceNotice() || getVivoDeviceNoticeWipe() || ArraysKt.toSet(new String[]{"global_region_switch", "global_sm31_stage2", "global_rf_upgrade", "global_preload_stage2", "global_cn_camera", "global_zalo_audio", "global_device_notice", "global_repair"}).contains(getVivoDirection());
    }

    public final String getVivoPostRebootOtaNotice() {
        String str;
        VivoPackageSpec primaryVivoPackage = getPrimaryVivoPackage();
        return (primaryVivoPackage == null || (str = primaryVivoPackage.postRebootOtaNotice) == null) ? ErrorCode$EnumUnboxingLocalUtility.m("postRebootOtaNotice", this.json) : str;
    }

    public final boolean getVivoPreloadStage2() {
        return isVivo() && getSuperSync() && Intrinsics.areEqual(this.json.optString("snapshotBackend"), "vivo_preload_stage2");
    }

    public final boolean getVivoRegionSwitch() {
        return isVivo() && getSuperSync() && Intrinsics.areEqual(this.json.optString("snapshotBackend"), "vivo_region_switch");
    }

    public final boolean getVivoRequiresArbConfirmation() {
        if (isVivo()) {
            Integer vivoTargetArb = getVivoTargetArb();
            if ((vivoTargetArb != null ? vivoTargetArb.intValue() : 0) >= 4 && ArraysKt.toSet(new String[]{"vivo_x200", "vivo_x200_pro"}).contains(this.deviceId)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x007c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0088  */
    /* JADX WARN: Code duplicated, block: B:42:0x0091  */
    /* JADX WARN: Code duplicated, block: B:44:0x0094  */
    /* JADX WARN: Code duplicated, block: B:46:0x0097  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ce  */
    public final VivoReservedSpec getVivoReservedSpec() {
        String strOptString;
        GeneratedVivoModelPolicy generatedVivoModelPolicy;
        List listListOf;
        List list;
        List enginePackages;
        VivoPackageSpec vivoPackageSpec;
        List listListOf2;
        Object next;
        JSONObject jSONObjectOptJSONObject;
        if (!isVivo()) {
            Util$$ExternalSyntheticLambda2.m("VIVO_FLOW_REQUIRED");
            return null;
        }
        JSONObject jSONObjectOptJSONObject2 = this.json.optJSONObject("device");
        JSONObject jSONObjectOptJSONObject3 = (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("vivoConfig")) == null) ? null : jSONObjectOptJSONObject.optJSONObject("reserved");
        if (jSONObjectOptJSONObject3 != null && (strOptString = jSONObjectOptJSONObject3.optString("expectedPrefix")) != null) {
            String str = !StringsKt.isBlank(strOptString) ? strOptString : null;
            if (str != null) {
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject3.optJSONArray("expectedPrefixes");
                if (jSONArrayOptJSONArray != null) {
                    IntRange intRangeUntil = UnsignedKt.until(0, jSONArrayOptJSONArray.length());
                    ArrayList arrayList = new ArrayList();
                    Iterator it = intRangeUntil.iterator();
                    while (true) {
                        IntProgressionIterator intProgressionIterator = (IntProgressionIterator) it;
                        if (!intProgressionIterator.hasNext) {
                            break;
                        }
                        String strOptString2 = jSONArrayOptJSONArray.optString(intProgressionIterator.nextInt());
                        if (StringsKt.isBlank(strOptString2)) {
                            strOptString2 = null;
                        }
                        if (strOptString2 != null) {
                            arrayList.add(strOptString2);
                        }
                    }
                    boolean zIsEmpty = arrayList.isEmpty();
                    listListOf = arrayList;
                    if (zIsEmpty) {
                        listListOf = null;
                    }
                    if (listListOf == null) {
                        generatedVivoModelPolicy = (GeneratedVivoModelPolicy) GeneratedOemPolicy.VIVO_MODEL_POLICIES.get(this.deviceId);
                        if (generatedVivoModelPolicy != null) {
                            list = generatedVivoModelPolicy.productPrefixes;
                            if (!list.contains(str)) {
                                list = null;
                            }
                            listListOf = list;
                        } else {
                            listListOf = null;
                        }
                        if (listListOf == null) {
                            listListOf = UnsignedKt.listOf(str);
                        }
                    }
                } else {
                    generatedVivoModelPolicy = (GeneratedVivoModelPolicy) GeneratedOemPolicy.VIVO_MODEL_POLICIES.get(this.deviceId);
                    if (generatedVivoModelPolicy != null) {
                        list = generatedVivoModelPolicy.productPrefixes;
                        if (!list.contains(str)) {
                            list = null;
                        }
                        listListOf = list;
                    } else {
                        listListOf = null;
                    }
                    if (listListOf == null) {
                        listListOf = UnsignedKt.listOf(str);
                    }
                }
                List list2 = listListOf;
                RuntimePackage runtimePackage = this.runtime;
                if (runtimePackage == null || (enginePackages = runtimePackage.getEnginePackages()) == null) {
                    UeCatalog.LiteRuntime liteRuntime = this.ueLite;
                    enginePackages = liteRuntime != null ? liteRuntime.enginePackages : null;
                }
                if (enginePackages != null) {
                    Iterator it2 = enginePackages.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (((EnginePackage) next).vivoPackage == null);
                    EnginePackage enginePackage = (EnginePackage) next;
                    if (enginePackage != null) {
                        vivoPackageSpec = enginePackage.vivoPackage;
                    } else {
                        vivoPackageSpec = null;
                    }
                } else {
                    vivoPackageSpec = null;
                }
                if (vivoPackageSpec == null) {
                    long jOptLong = jSONObjectOptJSONObject3.optLong("oemOffset", -1L);
                    int iOptInt = jSONObjectOptJSONObject3.optInt("verifySize", -1);
                    if (0 <= jOptLong && jOptLong < 2147483648L && iOptInt >= 64) {
                        return new VivoReservedSpec((int) jOptLong, iOptInt, str, list2, getVivoSkipReservedOemWrite());
                    }
                    Util$$ExternalSyntheticLambda2.m("vivo_reserved_spec_invalid");
                    return null;
                }
                boolean vivoSkipReservedOemWrite = getVivoSkipReservedOemWrite();
                long j = vivoPackageSpec.reservedOemOffset;
                if (0 > j || j >= 2147483648L) {
                    Util$$ExternalSyntheticLambda2.m("vivo_reserved_bounds");
                    return null;
                }
                int i = (int) j;
                int i2 = vivoPackageSpec.reservedVerifySize;
                if (list2.isEmpty()) {
                    listListOf2 = list2;
                    listListOf2 = UnsignedKt.listOf(str);
                }
                listListOf2 = list2;
                return new VivoReservedSpec(i, i2, str, listListOf2, vivoSkipReservedOemWrite);
            }
        }
        Util$$ExternalSyntheticLambda2.m("vivo_reserved_spec_invalid");
        return null;
    }

    public final boolean getVivoRfUpgrade() {
        return isVivo() && getSuperSync() && Intrinsics.areEqual(this.json.optString("snapshotBackend"), "vivo_rf_upgrade");
    }

    public final boolean getVivoSkipReservedOemWrite() {
        JSONObject jSONObjectOptJSONObject;
        Boolean bool;
        VivoPackageSpec primaryVivoPackage = getPrimaryVivoPackage();
        if (primaryVivoPackage != null && (bool = primaryVivoPackage.skipReservedOemWrite) != null) {
            return bool.booleanValue();
        }
        JSONObject jSONObject = this.json;
        if (jSONObject.has("skipReservedOemWrite") && !jSONObject.isNull("skipReservedOemWrite")) {
            return jSONObject.optBoolean("skipReservedOemWrite");
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("device");
        return (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("vivoConfig")) == null || !jSONObjectOptJSONObject.optBoolean("skipReservedOemWrite", false)) ? false : true;
    }

    public final boolean getVivoSm31Stage2() {
        return isVivo() && getSuperSync() && Intrinsics.areEqual(this.json.optString("snapshotBackend"), "vivo_sm31_stage2");
    }

    public final String getVivoSocFamily() {
        JSONObject jSONObjectOptJSONObject;
        String str;
        VivoPackageSpec primaryVivoPackage = getPrimaryVivoPackage();
        if (primaryVivoPackage != null && (str = primaryVivoPackage.socFamily) != null) {
            return str;
        }
        JSONObject jSONObject = this.json;
        String strOptString = jSONObject.optString("socFamily");
        if (StringsKt.isBlank(strOptString)) {
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("device");
            String strOptString2 = (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("vivoConfig")) == null) ? null : jSONObjectOptJSONObject.optString("socFamily");
            if (strOptString2 == null) {
                strOptString2 = "";
            }
            strOptString = strOptString2;
        }
        if (StringsKt.isBlank(strOptString)) {
            return ArraysKt.toSet(new String[]{"vivo_x300_pro", "vivo_x300", "vivo_x200", "vivo_x200_pro", "vivo_x_fold6", "vivo_x500_pro_max", "vivo_x500_pro", "vivo_x500"}).contains(this.deviceId) ? "mtk" : "qcom";
        }
        return strOptString;
    }

    public final String getVivoSystemDynSha256() {
        JSONObject jSONObjectOptJSONObject;
        String str;
        VivoPackageSpec primaryVivoPackage = getPrimaryVivoPackage();
        if (primaryVivoPackage != null && (str = primaryVivoPackage.systemDynSha256) != null) {
            return str;
        }
        JSONObject jSONObject = this.json;
        String strOptString = jSONObject.optString("systemDynSha256");
        if (StringsKt.isBlank(strOptString)) {
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("device");
            String strOptString2 = (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("vivoConfig")) == null) ? null : jSONObjectOptJSONObject.optString("systemDynSha256");
            if (strOptString2 == null) {
                strOptString2 = "";
            }
            strOptString = strOptString2;
        }
        return StringsKt.trim(strOptString).toString();
    }

    public final Integer getVivoTargetArb() {
        Integer num;
        VivoPackageSpec primaryVivoPackage = getPrimaryVivoPackage();
        if (primaryVivoPackage != null && (num = primaryVivoPackage.targetArb) != null) {
            return num;
        }
        JSONObject jSONObject = this.json;
        if (!jSONObject.has("targetArb") || jSONObject.isNull("targetArb")) {
            return null;
        }
        return Integer.valueOf(jSONObject.optInt("targetArb"));
    }

    public final Map getVivoTargetMarkets() {
        JSONObject jSONObjectOptJSONObject;
        VivoPackageSpec primaryVivoPackage = getPrimaryVivoPackage();
        JSONObject jSONObjectOptJSONObject2 = null;
        if (primaryVivoPackage != null) {
            LinkedHashMap linkedHashMap = primaryVivoPackage.targetMarkets;
            if (linkedHashMap.isEmpty()) {
                linkedHashMap = null;
            }
            if (linkedHashMap != null) {
                return linkedHashMap;
            }
        }
        JSONObject jSONObject = this.json;
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("targetMarkets");
        if (jSONObjectOptJSONObject3 == null) {
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("device");
            if (jSONObjectOptJSONObject4 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject4.optJSONObject("vivoConfig")) != null) {
                jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("targetMarkets");
            }
            if (jSONObjectOptJSONObject2 == null) {
                return EmptyMap.INSTANCE;
            }
            jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        String str = this.deviceId;
        List listUeMarketOrder = Trace.ueMarketOrder(str);
        Iterator<String> itKeys = jSONObjectOptJSONObject3.keys();
        itKeys.getClass();
        List list = SequencesKt.toList(SequencesKt.asSequence(itKeys));
        byte b = 0;
        RomProfile$special$$inlined$compareBy$1 romProfile$special$$inlined$compareBy$1 = new RomProfile$special$$inlined$compareBy$1(b);
        romProfile$special$$inlined$compareBy$1.$order$inlined = listUeMarketOrder;
        VarHandle.storeStoreFence();
        RomProfile$special$$inlined$thenBy$1 romProfile$special$$inlined$thenBy$1 = new RomProfile$special$$inlined$thenBy$1(b);
        romProfile$special$$inlined$thenBy$1.$this_thenBy = romProfile$special$$inlined$compareBy$1;
        VarHandle.storeStoreFence();
        for (String str2 : CollectionsKt.sortedWith(list, romProfile$special$$inlined$thenBy$1)) {
            String strOptString = jSONObjectOptJSONObject3.optString(str2);
            Map map = VivoMarketSelection.LABELS;
            strOptString.getClass();
            if (EnginePackageKt.isValidVivoTargetOem(strOptString, getVivoDirection(), str)) {
                linkedHashMap2.put(str2, strOptString);
            }
        }
        return linkedHashMap2;
    }

    public final boolean getVivoZaloAudio() {
        return isVivo() && getSuperSync() && Intrinsics.areEqual(this.json.optString("snapshotBackend"), "vivo_zalo_audio");
    }

    public final String getX10Policy() {
        return this.json.optString("x10Policy");
    }

    public final boolean getX10WipeTrial() {
        if (!Intrinsics.areEqual(this.deviceId, "find_x10_pro_max")) {
            return false;
        }
        String x10Policy = getX10Policy();
        x10Policy.getClass();
        return x10Policy.length() > 0 && this.wipeData && this.runtimeReady;
    }

    public final boolean isVivo() {
        return Intrinsics.areEqual(this.oem, "vivo");
    }

    public final boolean isVivoDeviceNoticeFamily() {
        return getVivoDeviceNotice() || getVivoDeviceNoticeWipe();
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00fc A[RETURN] */
    public final boolean matches(String str, String str2, String str3, String str4) {
        ArrayList arrayList;
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        SourceCompatibility sourceCompatibility = this.sourceCompatibility;
        if (sourceCompatibility == null) {
            if (this.runtimeReady && recognizes(str, str3, "") && acceptsKernel(str2, str3)) {
                return true;
            }
            return false;
        }
        List list = sourceCompatibility.projects;
        JSONObject jSONObject = sourceCompatibility.source;
        if (sourceCompatibility.profile.optBoolean("runtimeReady", true) && sourceCompatibility.recognizes(str, str3, str4) && sourceCompatibility.acceptsKernel(str2, str3)) {
            MatcherMatchResult matcherMatchResultFind$default = Regex.find$default(RomProfileKt.FIRMWARE_VERSION_REGEX, str3);
            if (matcherMatchResultFind$default != null) {
                List listSplit$default = StringsKt.split$default(matcherMatchResultFind$default.getValue(), new char[]{'.'});
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default));
                Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    ErrorCode$EnumUnboxingLocalUtility.m((String) it.next(), arrayList2);
                }
                arrayList = arrayList2;
            } else {
                arrayList = null;
            }
            String strJoinToString$default = arrayList != null ? CollectionsKt.joinToString$default(arrayList, ".", null, null, null, 62) : null;
            if (sourceCompatibility.family == null && jSONObject.has("verifiedVersions") && !sourceCompatibility.x10pmCn116Alias(str, str3, str4) && !sourceCompatibility.n5Glo302Alias(str, str3, str4) && !sourceCompatibility.n6Cn108Alias(str, str3) && !sourceCompatibility.padMini604Alias(str, str3, str4) && !CollectionsKt.contains(CollectionsKt.plus((Collection) SourceCompatibility.strings("verifiedVersions", jSONObject), (Iterable) SourceCompatibility.strings("verifiedVersions", sourceCompatibility.policy)), strJoinToString$default)) {
                ArrayList arrayList3 = sourceCompatibility.rules;
                if (arrayList3 == null || !arrayList3.isEmpty()) {
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList3.get(i);
                        i++;
                        JSONObject jSONObject2 = (JSONObject) obj;
                        if (!jSONObject2.optBoolean("allowUnlistedVersions") || !sourceCompatibility.versionMatches(str3, jSONObject2)) {
                        }
                    }
                }
            }
            if (list.isEmpty() || list.contains(str4)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004a  */
    public final boolean prebootDisplaySyncFor(boolean z) {
        boolean z2;
        boolean z3;
        if (!this.declaredPrebootDisplaySync) {
            if (z && getOemEngine()) {
                if (!getModern() || (z3 = this.wipeData) || ((z3 && !this.optionalWipe) || getSameSlot() || this.copiesDevice || this.targetFingerprint.length() <= 0)) {
                    z2 = false;
                } else {
                    Pattern patternCompile = Pattern.compile("[A-Z][A-Z0-9]+_\\d+\\.\\d+\\.\\d+\\.\\d+\\([A-Za-z0-9]+\\)");
                    patternCompile.getClass();
                    String str = this.targetVersion;
                    str.getClass();
                    if (patternCompile.matcher(str).matches()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean recognizes(String str, String str2, String str3) {
        ErrorCode$EnumUnboxingLocalUtility.m(str, str2, str3);
        SourceCompatibility sourceCompatibility = this.sourceCompatibility;
        return sourceCompatibility != null ? sourceCompatibility.recognizes(str, str2, str3) : str.equals(this.sourceFingerprint);
    }

    public final boolean recognizesUe$app(String str, String str2, String str3) {
        ErrorCode$EnumUnboxingLocalUtility.m(str, str2, str3);
        SourceCompatibility sourceCompatibility = (SourceCompatibility) this.ueSourceCompatibility$delegate.getValue();
        return sourceCompatibility != null ? sourceCompatibility.recognizes(str, str2, str3) : str.equals(this.sourceFingerprint);
    }

    public final boolean restoresOtaFor(boolean z) {
        Set set = OemProfilePolicy.fields;
        if (OemProfilePolicy.keepRestore(this.json)) {
            return true;
        }
        if (!getPublicOem() || !Intrinsics.areEqual(this.flow, "global_to_cn")) {
            return false;
        }
        Set set2 = this.legacyOtaRestoreDevices;
        String str = this.deviceId;
        if (set2.contains(str)) {
            return true;
        }
        return z && this.ueExtraOtaRestoreDevices.contains(str);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RomProfile(byte[] bArr, String str, RuntimePackage runtimePackage, UeCatalog.LiteRuntime liteRuntime, String str2, int i) {
        str = (i & 2) != 0 ? null : str;
        runtimePackage = (i & 4) != 0 ? null : runtimePackage;
        liteRuntime = (i & 8) != 0 ? null : liteRuntime;
        str2 = (i & 16) != 0 ? null : str2;
        bArr.getClass();
        this(bArr, str, runtimePackage, liteRuntime, str2);
    }
}
