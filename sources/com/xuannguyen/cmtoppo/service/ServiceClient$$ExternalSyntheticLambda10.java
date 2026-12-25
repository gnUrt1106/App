package com.xuannguyen.cmtoppo.service;

import android.os.ParcelFileDescriptor;
import com.xuannguyen.cmtoppo.core.IShellBridge;
import java.io.File;
import java.io.FileNotFoundException;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ServiceClient$$ExternalSyntheticLambda10 implements Function1 {
    public /* synthetic */ File f$0;
    public /* synthetic */ File f$1;
    public /* synthetic */ File f$2;
    public /* synthetic */ String f$3;
    public /* synthetic */ String f$4;
    public /* synthetic */ String f$5;
    public /* synthetic */ String f$6;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws FileNotFoundException {
        File file = this.f$0;
        File file2 = this.f$1;
        File file3 = this.f$2;
        String str = this.f$3;
        String str2 = this.f$4;
        String str3 = this.f$5;
        String str4 = this.f$6;
        IShellBridge iShellBridge = (IShellBridge) obj;
        iShellBridge.getClass();
        ParcelFileDescriptor parcelFileDescriptorOpen = ParcelFileDescriptor.open(file, 268435456);
        try {
            ParcelFileDescriptor parcelFileDescriptorOpen2 = ParcelFileDescriptor.open(file2, 268435456);
            try {
                String strDeploy = iShellBridge.deploy(parcelFileDescriptorOpen, parcelFileDescriptorOpen2, file3.getAbsolutePath(), str, str2, str3, str4);
                ResultKt.closeFinally(parcelFileDescriptorOpen2, (Throwable) null);
                ResultKt.closeFinally(parcelFileDescriptorOpen, (Throwable) null);
                strDeploy.getClass();
                return strDeploy;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    ResultKt.closeFinally(parcelFileDescriptorOpen2, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                ResultKt.closeFinally(parcelFileDescriptorOpen, th3);
                throw th4;
            }
        }
    }
}
