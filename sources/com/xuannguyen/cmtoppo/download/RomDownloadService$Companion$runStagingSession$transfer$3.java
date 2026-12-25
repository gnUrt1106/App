package com.xuannguyen.cmtoppo.download;

import com.xuannguyen.cmtoppo.core.ShellDaemon;
import java.io.File;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RomDownloadService$Companion$runStagingSession$transfer$3 extends FunctionReferenceImpl implements Function1 {
    public final /* synthetic */ File $job;
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ Ref$ObjectRef $store;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RomDownloadService$Companion$runStagingSession$transfer$3(Ref$ObjectRef ref$ObjectRef, File file, byte b) {
        super(1, Intrinsics.Kotlin.class, "log", "runStagingSession$log(Lkotlin/jvm/internal/Ref$ObjectRef;Ljava/io/File;Ljava/lang/String;)V", 0);
        this.$r8$classId = b;
        switch (b) {
            case 1:
                this.$store = ref$ObjectRef;
                this.$job = file;
                super(1, Intrinsics.Kotlin.class, "log", "runStagingSession$log(Lkotlin/jvm/internal/Ref$ObjectRef;Ljava/io/File;Ljava/lang/String;)V", 0);
                break;
            default:
                this.$store = ref$ObjectRef;
                this.$job = file;
                break;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws JSONException {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        File file = this.$job;
        Ref$ObjectRef ref$ObjectRef = this.$store;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                String str = (String) obj;
                str.getClass();
                TuplesKt.runStagingSession$log(ref$ObjectRef, file, str);
                break;
            default:
                String str2 = (String) obj;
                str2.getClass();
                TuplesKt.runStagingSession$log(ref$ObjectRef, file, str2);
                break;
        }
        return unit;
    }
}
