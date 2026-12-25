package com.xuannguyen.cmtoppo.lab;

import kotlin.ResultKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class PostbootReadiness {
    public static final /* synthetic */ PostbootReadiness[] $VALUES;
    public static final PostbootReadiness ArmedHandsFree;
    public static final PostbootReadiness ArmedNeedsUnlock;
    public static final PostbootReadiness Disabled;
    public static final PostbootReadiness NeedsPermissionMonitoringOff;

    static {
        PostbootReadiness postbootReadiness = new PostbootReadiness("Disabled", 0);
        Disabled = postbootReadiness;
        PostbootReadiness postbootReadiness2 = new PostbootReadiness("ArmedHandsFree", 1);
        ArmedHandsFree = postbootReadiness2;
        PostbootReadiness postbootReadiness3 = new PostbootReadiness("ArmedNeedsUnlock", 2);
        ArmedNeedsUnlock = postbootReadiness3;
        PostbootReadiness postbootReadiness4 = new PostbootReadiness("NeedsPermissionMonitoringOff", 3);
        NeedsPermissionMonitoringOff = postbootReadiness4;
        PostbootReadiness[] postbootReadinessArr = {postbootReadiness, postbootReadiness2, postbootReadiness3, postbootReadiness4};
        $VALUES = postbootReadinessArr;
        ResultKt.enumEntries(postbootReadinessArr);
    }

    public static PostbootReadiness valueOf(String str) {
        return (PostbootReadiness) Enum.valueOf(PostbootReadiness.class, str);
    }

    public static PostbootReadiness[] values() {
        return (PostbootReadiness[]) $VALUES.clone();
    }
}
