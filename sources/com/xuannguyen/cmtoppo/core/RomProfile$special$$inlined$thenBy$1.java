package com.xuannguyen.cmtoppo.core;

import androidx.collection.MutableLongIntMap;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.semantics.SemanticsNode;
import java.util.Comparator;
import java.util.Map;
import kotlin.ResultKt;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RomProfile$special$$inlined$thenBy$1 implements Comparator {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object $this_thenBy;

    public /* synthetic */ RomProfile$special$$inlined$thenBy$1(byte b) {
        this.$r8$classId = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                int iCompare = ((RomProfile$special$$inlined$compareBy$1) this.$this_thenBy).compare(obj, obj2);
                return iCompare != 0 ? iCompare : ResultKt.compareValues((String) obj, (String) obj2);
            case 1:
                long jLongValue = ((Number) obj).longValue();
                MutableLongIntMap mutableLongIntMap = (MutableLongIntMap) this.$this_thenBy;
                return ResultKt.compareValues(Integer.valueOf(mutableLongIntMap.get(jLongValue)), Integer.valueOf(mutableLongIntMap.get(((Number) obj2).longValue())));
            case 2:
                int iCompare2 = ((Comparator) this.$this_thenBy).compare(obj, obj2);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                return LayoutNode.ZComparator.compare(((SemanticsNode) obj).layoutNode, ((SemanticsNode) obj2).layoutNode);
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                int iCompare3 = ((RomProfile$special$$inlined$thenBy$1) this.$this_thenBy).compare(obj, obj2);
                return iCompare3 != 0 ? iCompare3 : ResultKt.compareValues(Integer.valueOf(((SemanticsNode) obj).id), Integer.valueOf(((SemanticsNode) obj2).id));
            case 4:
                int iCompare4 = ((RomProfile$special$$inlined$compareBy$1) this.$this_thenBy).compare(obj, obj2);
                return iCompare4 != 0 ? iCompare4 : ResultKt.compareValues(((UeReleaseGroup) obj).getPrimary().getUeMarket(), ((UeReleaseGroup) obj2).getPrimary().getUeMarket());
            case 5:
                int iCompare5 = ((RomProfile$special$$inlined$thenBy$1) this.$this_thenBy).compare(obj, obj2);
                return iCompare5 != 0 ? iCompare5 : ResultKt.compareValues(((UeReleaseGroup) obj).getPrimary().targetVersion, ((UeReleaseGroup) obj2).getPrimary().targetVersion);
            case 6:
                Integer num = 2;
                int iCompare6 = ((RuntimeStore$profiles$$inlined$sortedBy$1) this.$this_thenBy).compare(obj, obj2);
                if (iCompare6 != 0) {
                    return iCompare6;
                }
                Map map = ProfileRegistry.flowOrder;
                Integer num2 = (Integer) map.get(((RomProfile) obj).flow);
                if (num2 == null) {
                    num2 = num;
                }
                Integer num3 = (Integer) map.get(((RomProfile) obj2).flow);
                return ResultKt.compareValues(num2, num3 != null ? num3 : 2);
            case 7:
                int iCompare7 = ((RomProfile$special$$inlined$thenBy$1) this.$this_thenBy).compare(obj, obj2);
                if (iCompare7 != 0) {
                    return iCompare7;
                }
                ProfileRegistration registration = ((RomProfile) obj).getRegistration();
                boolean z = false;
                Boolean boolValueOf = Boolean.valueOf(registration != null && registration.sortLast);
                ProfileRegistration registration2 = ((RomProfile) obj2).getRegistration();
                if (registration2 != null && registration2.sortLast) {
                    z = true;
                }
                return ResultKt.compareValues(boolValueOf, Boolean.valueOf(z));
            default:
                int iCompare8 = ((RomProfile$special$$inlined$thenBy$1) this.$this_thenBy).compare(obj, obj2);
                return iCompare8 != 0 ? iCompare8 : ResultKt.compareValues(((RomProfile) obj).id, ((RomProfile) obj2).id);
        }
    }
}
