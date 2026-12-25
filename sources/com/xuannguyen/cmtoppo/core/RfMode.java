package com.xuannguyen.cmtoppo.core;

import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.ResultKt;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.ArrayIterator;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.xuannguyen.cmtoppo.core.RfMode[], still in use, count: 1, list:
  (r0v1 com.xuannguyen.cmtoppo.core.RfMode[]) from 0x0066: INVOKE (r0v2 kotlin.enums.EnumEntriesList) = (r0v1 com.xuannguyen.cmtoppo.core.RfMode[]) STATIC call: kotlin.ResultKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntriesList A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntriesList (m)] (LINE:103)
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RfMode {
    Vn("vn"),
    Roam("roam"),
    B28("b28"),
    NoN41("no_n41"),
    B28NoN41("b28_no_n41"),
    DeepReoptimize("deep_reoptimize"),
    Revert("revert"),
    ApplyRecipe("apply_recipe");

    public static final /* synthetic */ EnumEntriesList $ENTRIES;
    public static final SimUpgrade Companion;
    public final String wire;

    static {
        EnumEntriesList enumEntriesListEnumEntries = ResultKt.enumEntries(rfModeArr);
        $ENTRIES = enumEntriesListEnumEntries;
        Companion = new SimUpgrade();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = enumEntriesListEnumEntries.iterator();
        while (true) {
            ArrayIterator arrayIterator = (ArrayIterator) it;
            if (!arrayIterator.hasNext()) {
                return;
            } else {
                linkedHashSet.add(((RfMode) arrayIterator.next()).wire);
            }
        }
    }

    public RfMode(String str) {
        super(str, i);
        this.wire = str;
    }

    public static RfMode valueOf(String str) {
        return (RfMode) Enum.valueOf(RfMode.class, str);
    }

    public static RfMode[] values() {
        return (RfMode[]) $VALUES.clone();
    }

    public final boolean isDeepExplicit() {
        return this == DeepReoptimize || this == Revert;
    }
}
