package com.chaoxing.mobile.webapp.jsprotocal.security;

import android.util.Base64;
import androidx.annotation.NonNull;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import javax.net.ssl.X509TrustManager;
import p563f2.C32950d;
import p678j9.C35092c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.security.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23206c implements X509TrustManager {

    /* renamed from: d */
    public static final String[] f85614d = {"PUBLIC", "BEGIN", "END", "KEY", "CERTIFICATE", C32950d.f126955a};

    /* renamed from: a */
    public final String f85615a;

    /* renamed from: b */
    public final SslResult f85616b;

    /* renamed from: c */
    public C35092c f85617c;

    @Override // javax.net.ssl.X509TrustManager
    public void checkServerTrusted(X509Certificate[] chain, String authType) throws InvalidKeySpecException {
        PublicKey publicKeyGeneratePublic;
        try {
            try {
                publicKeyGeneratePublic = KeyFactory.getInstance(C32950d.f126955a).generatePublic(new X509EncodedKeySpec(Base64.decode(this.f85615a, 0)));
            } catch (Exception e11) {
                e11.printStackTrace();
                this.f85616b.setRealStatus(6);
                this.f85616b.setExtra("6-1");
                publicKeyGeneratePublic = null;
            }
            if (publicKeyGeneratePublic == null || chain.length <= 0) {
                this.f85616b.setRealStatus(5);
                this.f85616b.setExtra("5-1");
                return;
            }
            for (X509Certificate x509Certificate : chain) {
                if (Arrays.equals(x509Certificate.getPublicKey().getEncoded(), publicKeyGeneratePublic.getEncoded())) {
                    this.f85616b.setRealStatus(1);
                    return;
                }
            }
            this.f85616b.setRealStatus(3);
            this.f85616b.setExtra("3-1");
        } catch (Exception e12) {
            e12.printStackTrace();
            this.f85616b.setRealStatus(3);
            this.f85616b.setExtra("3-2");
        }
    }

    @Override // javax.net.ssl.X509TrustManager
    public X509Certificate[] getAcceptedIssuers() {
        return new X509Certificate[0];
    }

    /* renamed from: a */
    public SslResult m93028a() {
        return this.f85616b;
    }

    /* renamed from: b */
    public void m93029b(C35092c call) {
        this.f85617c = call;
    }

    public C23206c(@NonNull String publicKey) {
        SslResult sslResult = new SslResult();
        this.f85616b = sslResult;
        sslResult.setRealStatus(5);
        String str = "";
        for (String str2 : publicKey.split("\n")) {
            String lowerCase = str2.toLowerCase();
            String[] strArr = f85614d;
            int length = strArr.length;
            int i11 = 0;
            while (true) {
                if (i11 < length) {
                    if (lowerCase.contains(strArr[i11].toLowerCase())) {
                        break;
                    } else {
                        i11++;
                    }
                } else {
                    str = str + str2 + "\n";
                    break;
                }
            }
        }
        this.f85615a = str;
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkClientTrusted(X509Certificate[] chain, String authType) throws CertificateException {
    }
}
