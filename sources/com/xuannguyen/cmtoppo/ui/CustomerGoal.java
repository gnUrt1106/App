package com.xuannguyen.cmtoppo.ui;

import com.devsync.app.R;
import kotlin.ResultKt;
import kotlin.enums.EnumEntriesList;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.xuannguyen.cmtoppo.ui.CustomerGoal[], still in use, count: 1, list:
  (r0v1 com.xuannguyen.cmtoppo.ui.CustomerGoal[]) from 0x0036: INVOKE (r0v1 com.xuannguyen.cmtoppo.ui.CustomerGoal[]) STATIC call: kotlin.ResultKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntriesList A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntriesList (m), WRAPPED] (LINE:55)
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
public final class CustomerGoal {
    Repair(R.string.goal_repair, R.string.goal_repair_desc),
    Keep(R.string.goal_keep, R.string.goal_keep_desc),
    Wipe(R.string.goal_wipe, R.string.goal_wipe_desc);

    public static final /* synthetic */ EnumEntriesList $ENTRIES;

    static {
        $ENTRIES = ResultKt.enumEntries(customerGoalArr);
    }

    public CustomerGoal(int i, int i2) {
        super(str, i);
    }

    public static CustomerGoal valueOf(String str) {
        return (CustomerGoal) Enum.valueOf(CustomerGoal.class, str);
    }

    public static CustomerGoal[] values() {
        return (CustomerGoal[]) $VALUES.clone();
    }
}
