package com.xuannguyen.cmtoppo;

import androidx.tracing.Trace;
import com.xuannguyen.cmtoppo.core.GeneratedDeviceIdentity;
import com.xuannguyen.cmtoppo.core.GeneratedOemPolicy;
import com.xuannguyen.cmtoppo.core.GeneratedX9uSuperSyncSpec;
import com.xuannguyen.cmtoppo.core.ProfileRegistry;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public abstract class X9uSuperSync {
    public static final long CN_SUPER_BYTES;
    public static final LinkedHashSet GLOBAL_PRODUCTS;
    public static final long GLO_SUPER_BYTES;
    public static final Set PROJECTS;
    public static final GeneratedX9uSuperSyncSpec spec;

    static {
        GeneratedX9uSuperSyncSpec generatedX9uSuperSyncSpec = GeneratedOemPolicy.X9U_SUPER_SYNC_SPEC;
        spec = generatedX9uSuperSyncSpec;
        Map map = GeneratedOemPolicy.DEVICE_IDENTITIES;
        generatedX9uSuperSyncSpec.getClass();
        GeneratedDeviceIdentity generatedDeviceIdentity = (GeneratedDeviceIdentity) MapsKt__MapsKt.getValue(map, "find_x9_ultra");
        CN_SUPER_BYTES = 19671285760L;
        GLO_SUPER_BYTES = 20451426304L;
        PROJECTS = CollectionsKt.toSet(generatedDeviceIdentity.canonicalProjectIds);
        GLOBAL_PRODUCTS = generatedDeviceIdentity.primaryGlobalFpProducts;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0011  */
    public static boolean shouldOfferCard(DeviceInfo deviceInfo) {
        boolean zInRange;
        Long l;
        deviceInfo.getClass();
        String str = deviceInfo.fingerprint;
        if (PROJECTS.contains(deviceInfo.projectId)) {
            String str2 = (String) CollectionsKt.getOrNull(1, StringsKt.split$default(str, new char[]{'/'}));
            if (str2 == null) {
                str2 = "";
            }
            if (GLOBAL_PRODUCTS.contains(str2) && !StringsKt__StringsJVMKt.equals(deviceInfo.region, "CN")) {
                List list = ProfileRegistry.chinaProducts;
                if (list == null || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (StringsKt__StringsJVMKt.startsWith(str, (String) it.next(), false)) {
                                zInRange = false;
                            }
                        }
                    }
                }
                String str3 = deviceInfo.version;
                spec.getClass();
                zInRange = Trace.inRange(str3, "16.0.0.0", "17.0.1.999");
            } else {
                zInRange = false;
            }
        } else {
            zInRange = false;
        }
        return zInRange && (l = deviceInfo.superBytes) != null && l.longValue() == CN_SUPER_BYTES;
    }
}
