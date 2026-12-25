package com.xuannguyen.cmtoppo.core;

import android.content.Context;
import android.util.AtomicFile;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.Base64;
import java.util.Date;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.UnsignedKt;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class ShellConnection {
    public final Certificate certificate;
    public final JSONObject data;
    public final AtomicFile file;
    public final PrivateKey privateKey;

    public ShellConnection(Context context) throws CertificateException {
        JSONObject jSONObjectPut;
        context.getClass();
        AtomicFile atomicFile = new AtomicFile(new File(context.getNoBackupFilesDir(), "shell-connection.json"));
        this.file = atomicFile;
        synchronized (ShellConnection.class) {
            if (atomicFile.getBaseFile().exists()) {
                FileInputStream fileInputStreamOpenRead = atomicFile.openRead();
                fileInputStreamOpenRead.getClass();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStreamOpenRead, Charsets.UTF_8), 8192);
                try {
                    String text = UnsignedKt.readText(bufferedReader);
                    bufferedReader.close();
                    jSONObjectPut = new JSONObject(text);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        ResultKt.closeFinally(bufferedReader, th);
                        throw th2;
                    }
                }
            } else {
                KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
                keyPairGenerator.initialize(2048);
                KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
                long jCurrentTimeMillis = System.currentTimeMillis();
                byte[] bArr = X509SelfSignedCert.OID_COMMON_NAME;
                keyPairGenerateKeyPair.getClass();
                JSONObject jSONObjectPut2 = new JSONObject().put("key", Base64.getEncoder().encodeToString(keyPairGenerateKeyPair.getPrivate().getEncoded())).put("certificate", Base64.getEncoder().encodeToString(X509SelfSignedCert.generate$default(keyPairGenerateKeyPair, new Date(jCurrentTimeMillis - 86400000), new Date(jCurrentTimeMillis + 315360000000L)).getEncoded())).put("token", TuplesKt.randomToken()).put("paired", false);
                ServerSocket serverSocket = new ServerSocket(0, 1, InetAddress.getByName("127.0.0.1"));
                try {
                    int localPort = serverSocket.getLocalPort();
                    serverSocket.close();
                    jSONObjectPut = jSONObjectPut2.put("port", localPort);
                    jSONObjectPut.getClass();
                    write(jSONObjectPut);
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        ResultKt.closeFinally(serverSocket, th3);
                        throw th4;
                    }
                }
            }
        }
        this.data = jSONObjectPut;
        this.privateKey = KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(Base64.getDecoder().decode(jSONObjectPut.getString("key"))));
        CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
        byte[] bArrDecode = Base64.getDecoder().decode(jSONObjectPut.getString("certificate"));
        bArrDecode.getClass();
        this.certificate = certificateFactory.generateCertificate(new ByteArrayInputStream(bArrDecode));
    }

    public final void markPaired(boolean z) {
        synchronized (ShellConnection.class) {
            this.data.put("paired", z);
            write(this.data);
        }
    }

    public final void write(JSONObject jSONObject) throws Exception {
        AtomicFile atomicFile = this.file;
        FileOutputStream fileOutputStreamStartWrite = atomicFile.startWrite();
        try {
            String string = jSONObject.toString();
            string.getClass();
            byte[] bytes = string.getBytes(Charsets.UTF_8);
            bytes.getClass();
            fileOutputStreamStartWrite.write(bytes);
            atomicFile.finishWrite(fileOutputStreamStartWrite);
        } catch (Exception e) {
            atomicFile.failWrite(fileOutputStreamStartWrite);
            throw e;
        }
    }
}
