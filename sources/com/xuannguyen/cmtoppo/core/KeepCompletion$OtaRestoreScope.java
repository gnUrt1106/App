package com.xuannguyen.cmtoppo.core;

import kotlin.ResultKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.xuannguyen.cmtoppo.core.KeepCompletion$OtaRestoreScope[], still in use, count: 1, list:
  (r0v1 com.xuannguyen.cmtoppo.core.KeepCompletion$OtaRestoreScope[]) from 0x001a: INVOKE (r0v1 com.xuannguyen.cmtoppo.core.KeepCompletion$OtaRestoreScope[]) STATIC call: kotlin.ResultKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntriesList A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntriesList (m)] (LINE:27)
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
public final class KeepCompletion$OtaRestoreScope {
    CN_STOCK(false),
    GLOBAL_TARGET(true);

    public final boolean globalTarget;

    static {
        ResultKt.enumEntries(keepCompletion$OtaRestoreScopeArr);
    }

    public KeepCompletion$OtaRestoreScope(boolean z) {
        super(str, i);
        this.globalTarget = z;
    }

    public static KeepCompletion$OtaRestoreScope valueOf(String str) {
        return (KeepCompletion$OtaRestoreScope) Enum.valueOf(KeepCompletion$OtaRestoreScope.class, str);
    }

    public static KeepCompletion$OtaRestoreScope[] values() {
        return (KeepCompletion$OtaRestoreScope[]) $VALUES.clone();
    }
}
