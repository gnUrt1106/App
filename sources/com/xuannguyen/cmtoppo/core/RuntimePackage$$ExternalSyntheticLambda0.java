package com.xuannguyen.cmtoppo.core;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RuntimePackage$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ RuntimePackage f$0;

    public /* synthetic */ RuntimePackage$$ExternalSyntheticLambda0(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws JSONException {
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                RuntimePackage runtimePackage = this.f$0;
                return new RomProfile(runtimePackage.asset("profile.json"), null, runtimePackage, null, null, 26);
            case 1:
                return new JSONObject(new String(this.f$0.asset("assets.json"), Charsets.UTF_8));
            default:
                JSONArray jSONArrayOptJSONArray = this.f$0.data.optJSONArray("enginePackages");
                if (jSONArrayOptJSONArray == null) {
                    return EmptyList.INSTANCE;
                }
                IntRange intRangeUntil = UnsignedKt.until(0, jSONArrayOptJSONArray.length());
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil));
                Iterator it = intRangeUntil.iterator();
                while (true) {
                    IntProgressionIterator intProgressionIterator = (IntProgressionIterator) it;
                    if (!intProgressionIterator.hasNext) {
                        return arrayList;
                    }
                    JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(intProgressionIterator.nextInt());
                    jSONObject.getClass();
                    arrayList.add(new EnginePackage(jSONObject, false));
                }
                break;
        }
    }
}
