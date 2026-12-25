package com.xuannguyen.cmtoppo.core;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.FilteringSequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public abstract class RootLog {
    public static final Regex ansi = new Regex("\u001b\\[[0-?]*[ -/]*[@-~]");
    public static final Regex attempt80 = new Regex("(?m)^(?:[VDIWEAF]/[^\\n]*?:\\s*)?ATTEMPT_BEGIN attempt=80(?: |$)");
    public static final Regex exhausted80 = new Regex("(?m)^(?:[VDIWEAF]/[^\\n]*?:\\s*)?PGD_ACTION_MISS tries=80\\s*$");
    public static final Regex supervisorFailed = new Regex("(?m)^CMT_N6_ROOT_FAILED: current supervisor reported failure; provider=[a-f0-9]{12} (?:launcherAlive=false launcherExit=-?[0-9]+|launcherAlive=true launcherExit=pending)$");
    public static final Regex supervisorRebooting = new Regex("(?m)^CMT_N6_ROOT_REBOOTING: supervisor rebooting for clean retry$");
    public static final Regex supervisorRebootingLog = new Regex("(?m)^[VDIWEAF]/n6root\\s*\\([^\\n]*?\\):\\s*definite miss -> rebooting for clean retry\\s*$");
    public static final Regex supervisorParked = new Regex("(?m)^(?:[VDIWEAF]/[^\\n]*?:\\s*)?\\[!\\]\\s+[^\\n]*(?:--\\s*parking without reap\\b|--\\s*holding zombie;\\s*reboot before rerun\\b|;\\s*reboot required\\s*$|--\\s*exiting \\(failed attempt;|fake cred retry exhausted without a plant;\\s*cleaning up\\s*$|child stopped responding after fake cred write;\\s*aborting\\s*$|SELinux write never took effect;\\s*exiting for a fresh attempt\\s*$|park fork failed;\\s*keeping this process alive\\b)");
    public static final Regex chainAlreadyFired = new Regex("(?m)^(?:[VDIWEAF]/[^\\n]*?:\\s*)?\\[-\\]\\s+chain already fired this boot;\\s*reboot first\\s*$");
    public static final Regex supervisorTimeoutFailed = new Regex("(?m)^[VDIWEAF]/n6root\\s*\\([^\\n]*?\\):\\s*timeout/failed\\s*$");
    public static final Regex n6FallbackNoCaps = new Regex("(?m)^(?:[VDIWEAF]/[^\\n]*?:\\s*)?fallback root \\(uid0, no full caps\\):");
    public static final Regex p98260Failed = new Regex("(?m)^CMT_P98260_ROOT_FAILED: supervisor reported failure; provider=[a-f0-9]{12} slide=[A-Za-z0-9x_-]{1,32} ghostkeyAlive=false$");
    public static final Regex supervisorKvToken = new Regex("^[A-Za-z0-9_]+=[A-Za-z0-9._:/-]+$");

    public static String current(long j, String str) {
        Object objCreateFailure;
        str.getClass();
        try {
            JSONObject jSONObject = new JSONObject(str);
            objCreateFailure = jSONObject.getLong("startedAt") < j ? null : jSONObject.getString("output");
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        return (String) (objCreateFailure instanceof Result.Failure ? null : objCreateFailure);
    }

    public static String failure(String str, long j, Integer num) {
        str.getClass();
        String strCurrent = current(j, str);
        if (strCurrent == null) {
            if (num == null || num.intValue() == 0) {
                return null;
            }
            return "Root process failed (exit=" + num + ")";
        }
        Pattern patternCompile = Pattern.compile("(?m)^(?:[VDIWEAF]/[^\\n]*?:\\s*)?TARGET_PROFILE_GATE_FAIL\\b");
        patternCompile.getClass();
        if (patternCompile.matcher(strCurrent).find()) {
            return "CMT_ROOT_PROFILE_REJECTED";
        }
        if (supervisorFailed.containsMatchIn(strCurrent) && !StringsKt.contains(strCurrent, "CMT_ROOT_CHANNEL_READY", false) && !StringsKt.contains(strCurrent, "CMT_ROOT_AGENT_READY", false)) {
            return "CMT_N6_ROOT_FAILED";
        }
        if ((supervisorRebooting.containsMatchIn(strCurrent) || supervisorRebootingLog.containsMatchIn(strCurrent)) && !StringsKt.contains(strCurrent, "CMT_ROOT_CHANNEL_READY", false) && !StringsKt.contains(strCurrent, "CMT_ROOT_AGENT_READY", false)) {
            return "CMT_N6_ROOT_REBOOTING";
        }
        if ((supervisorParked.containsMatchIn(strCurrent) || chainAlreadyFired.containsMatchIn(strCurrent) || supervisorTimeoutFailed.containsMatchIn(strCurrent) || n6FallbackNoCaps.containsMatchIn(strCurrent)) && !StringsKt.contains(strCurrent, "CMT_ROOT_CHANNEL_READY", false) && !StringsKt.contains(strCurrent, "CMT_ROOT_AGENT_READY", false)) {
            return "CMT_N6_ROOT_FAILED";
        }
        if (p98260Failed.containsMatchIn(strCurrent) && !StringsKt.contains(strCurrent, "CMT_ROOT_CHANNEL_READY", false) && !StringsKt.contains(strCurrent, "CMT_ROOT_AGENT_READY", false)) {
            return "CMT_P98260_ROOT_FAILED";
        }
        MatcherMatchResult matcherMatchResultFind$default = Regex.find$default(attempt80, strCurrent);
        if (matcherMatchResultFind$default != null) {
            int i = matcherMatchResultFind$default.getRange().last + 1;
            Regex regex = exhausted80;
            regex.getClass();
            Matcher matcher = regex.nativePattern.matcher(strCurrent);
            matcher.getClass();
            if (ResultKt.findNext(matcher, i, strCurrent) != null && !StringsKt.contains(strCurrent, "CMT_ROOT_CHANNEL_READY", false) && !StringsKt.contains(strCurrent, "CMT_ROOT_AGENT_READY", false)) {
                return "CMT_ROOT_ATTEMPTS_EXHAUSTED";
            }
        }
        if (num == null || num.intValue() == 0) {
            return null;
        }
        return StringsKt.takeLast(4096, strCurrent);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a6  */
    public static Pair p98260Status$app(String str, long j, long j2) {
        String str2;
        if (j2 > 0 && j >= j2 && str.length() <= 4096) {
            List list = SequencesKt.toList(SequencesKt.map(StringsKt.lineSequence(str), RootLog$p98260Status$lines$1.INSTANCE));
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (StringsKt__StringsJVMKt.startsWith((String) obj, "STATE=", false)) {
                    arrayList.add(obj);
                }
            }
            String str3 = (String) CollectionsKt.singleOrNull(arrayList);
            if (str3 != null) {
                String strSubstringAfter = StringsKt.substringAfter(str3, "STATE=", str3);
                if (!ArraysKt.toSet(new String[]{"RUNNING", "EXPLOITING", "ROOT", "FAILED"}).contains(strSubstringAfter)) {
                    strSubstringAfter = null;
                }
                if (strSubstringAfter != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : list) {
                        if (StringsKt__StringsJVMKt.startsWith((String) obj2, "SLIDE=", false)) {
                            arrayList2.add(obj2);
                        }
                    }
                    String str4 = (String) CollectionsKt.singleOrNull(arrayList2);
                    if (str4 != null) {
                        String strSubstringAfter2 = StringsKt.substringAfter(str4, "SLIDE=", str4);
                        str2 = ErrorCode$EnumUnboxingLocalUtility.m726m("[A-Za-z0-9x_-]{1,32}", strSubstringAfter2) ? strSubstringAfter2 : null;
                        if (str2 == null) {
                            str2 = "-";
                        }
                    } else {
                        str2 = "-";
                    }
                    return new Pair(strSubstringAfter, str2);
                }
            }
        }
        return null;
    }

    public static boolean rebootsOnFailure(RomProfile romProfile, String str, boolean z) {
        romProfile.getClass();
        String str2 = romProfile.rootHash;
        if (str == null) {
            return false;
        }
        switch (str.hashCode()) {
            case -632391987:
                return str.equals("CMT_P98260_ROOT_FAILED") && !z;
            case 355993048:
                if (!str.equals("CMT_N6_ROOT_FAILED")) {
                    return false;
                }
                break;
            case 1754409602:
                if (!str.equals("CMT_N6_ROOT_REBOOTING")) {
                    return false;
                }
                break;
            case 2049776600:
                return str.equals("CMT_ROOT_ATTEMPTS_EXHAUSTED") && Intrinsics.areEqual(romProfile.id, "v2_x9pro_cn17_glo17_keep_in_trial") && Intrinsics.areEqual(str2, "3c89c6f357dded17effa1ebf3fc8bf69829ddb740284c1f8e2554ea1c8778e38") && !romProfile.manualRoot;
            default:
                return false;
        }
        if (z) {
            return false;
        }
        if (romProfile.getN6Preload()) {
            return true;
        }
        return (Intrinsics.areEqual(romProfile.deviceId, "oppo_pad_mini") && Intrinsics.areEqual(str2, "0a53ee60478ebd702da0b973393503911b2b7e227f226da6de90697032295195")) || romProfile.getPublicOem() || romProfile.getSuperSync();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0037  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e0 A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    public static String supervisorState$app(String str, long j, long j2) {
        Object next;
        List listListOf;
        String strSubstringAfter;
        if (j2 > 0 && j >= j2 && str.length() <= 4096) {
            int iEnd = 0;
            FilteringSequence.AnonymousClass1 anonymousClass1 = (FilteringSequence.AnonymousClass1) new FilteringSequence(SequencesKt.map(StringsKt.lineSequence(str), RootLog$supervisorState$line$1.INSTANCE), true, new RootLog$$ExternalSyntheticLambda0(0 == true ? 1 : 0)).iterator();
            if (anonymousClass1.hasNext()) {
                next = anonymousClass1.next();
                if (anonymousClass1.hasNext()) {
                    next = null;
                }
            } else {
                next = null;
            }
            String str2 = (String) next;
            if (str2 != null) {
                Pattern patternCompile = Pattern.compile("\\s+");
                patternCompile.getClass();
                Matcher matcher = patternCompile.matcher(str2);
                if (matcher.find()) {
                    ArrayList arrayList = new ArrayList(10);
                    do {
                        arrayList.add(str2.subSequence(iEnd, matcher.start()).toString());
                        iEnd = matcher.end();
                    } while (matcher.find());
                    arrayList.add(str2.subSequence(iEnd, str2.length()).toString());
                    listListOf = arrayList;
                } else {
                    listListOf = UnsignedKt.listOf(str2.toString());
                }
                List listDrop = CollectionsKt.drop(listListOf, 1);
                if (listDrop.isEmpty()) {
                    String str3 = (String) CollectionsKt.first(listListOf);
                    strSubstringAfter = StringsKt.substringAfter(str3, "STATE=", str3);
                    if (ArraysKt.toSet(new String[]{"RUNNING", "ROOT", "FULLROOT", "REBOOTING", "FAILED", "LOST"}).contains(strSubstringAfter)) {
                        return strSubstringAfter;
                    }
                } else {
                    Iterator it = listDrop.iterator();
                    do {
                        if (it.hasNext()) {
                        } else {
                            String str4 = (String) CollectionsKt.first(listListOf);
                            strSubstringAfter = StringsKt.substringAfter(str4, "STATE=", str4);
                            if (ArraysKt.toSet(new String[]{"RUNNING", "ROOT", "FULLROOT", "REBOOTING", "FAILED", "LOST"}).contains(strSubstringAfter)) {
                                return strSubstringAfter;
                            }
                        }
                    } while (supervisorKvToken.matches((String) it.next()));
                }
            }
        }
        return null;
    }

    public static List visibleLines(String str) {
        return CollectionsKt.takeLast(2000, SequencesKt.toList(new FilteringSequence(SequencesKt.map(StringsKt.lineSequence(ansi.replace(str, "")), new RootLog$$ExternalSyntheticLambda0((byte) 5)), true, new RootLog$$ExternalSyntheticLambda0((byte) 6))));
    }
}
