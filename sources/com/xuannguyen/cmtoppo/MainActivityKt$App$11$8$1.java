package com.xuannguyen.cmtoppo;

import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MainActivityKt$App$11$8$1 extends FunctionReferenceImpl implements Function3 {
    public final /* synthetic */ byte $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainActivityKt$App$11$8$1(MainViewModel mainViewModel) {
        super(3, mainViewModel, MainViewModel.class, "updateConnectionInput", "updateConnectionInput(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", 0);
        this.$r8$classId = (byte) 0;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        Object obj4 = this.receiver;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                String str = (String) obj;
                String str2 = (String) obj2;
                String str3 = (String) obj3;
                ErrorCode$EnumUnboxingLocalUtility.m(str, str2, str3);
                ((MainViewModel) obj4).updateConnectionInput(str, str2, str3);
                break;
            case 1:
                String str4 = (String) obj;
                String str5 = (String) obj2;
                String str6 = (String) obj3;
                ErrorCode$EnumUnboxingLocalUtility.m(str4, str5, str6);
                ((MainViewModel) obj4).updateConnectionInput(str4, str5, str6);
                break;
            case 2:
                String str7 = (String) obj;
                String str8 = (String) obj2;
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                str7.getClass();
                str8.getClass();
                MainViewModel mainViewModel = (MainViewModel) obj4;
                mainViewModel.getClass();
                mainViewModel.sendSupportRequestChannel(str7, str8, zBooleanValue ? "zalo" : "app");
                break;
            default:
                String str9 = (String) obj;
                String str10 = (String) obj2;
                String str11 = (String) obj3;
                ErrorCode$EnumUnboxingLocalUtility.m(str9, str10, str11);
                ((MainViewModel) obj4).sendSupportRequestChannel(str9, str10, str11);
                break;
        }
        return unit;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MainActivityKt$App$11$8$1(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.$r8$classId = b;
    }
}
