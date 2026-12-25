package com.xuannguyen.cmtoppo.core;

import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class OemModel {
    public final boolean capacity;
    public final String disk;
    public final String id;
    public final List projects;
    public final Long superStart;
    public final List superToCn;
    public final List superToGlobal;
    public final Long userdataStart;

    public OemModel(String str, List list, List list2, List list3, Long l, Long l2, boolean z, String str2, String str3) {
        this.id = str;
        this.projects = list;
        this.superToGlobal = list2;
        this.superToCn = list3;
        this.superStart = l;
        this.userdataStart = l2;
        this.capacity = z;
        this.disk = str2;
    }

    public final List getSupers() {
        return CollectionsKt.distinct(CollectionsKt.plus((Collection) this.superToGlobal, (Iterable) this.superToCn));
    }
}
