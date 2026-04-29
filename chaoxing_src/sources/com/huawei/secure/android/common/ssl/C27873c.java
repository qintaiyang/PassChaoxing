package com.huawei.secure.android.common.ssl;

import android.content.Context;
import com.huawei.secure.android.common.ssl.util.C27877b;
import com.huawei.secure.android.common.ssl.util.C27880e;
import com.huawei.secure.android.common.ssl.util.C27883h;
import com.huawei.secure.android.common.ssl.util.ContextUtil;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.X509TrustManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.secure.android.common.ssl.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27873c implements X509TrustManager {

    /* renamed from: c */
    private static final String f105383c = "WebViewX509TrustManger";

    /* renamed from: a */
    private X509Certificate f105384a;

    /* renamed from: b */
    private List<X509TrustManager> f105385b = new ArrayList();

    @Override // javax.net.ssl.X509TrustManager
    public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        C27880e.m112806c(f105383c, "checkClientTrusted");
        if (this.f105385b.isEmpty()) {
            throw new CertificateException("checkClientTrusted CertificateException");
        }
        this.f105385b.get(0).checkClientTrusted(x509CertificateArr, str);
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        C27880e.m112806c(f105383c, "checkServerTrusted");
        boolean zM112780a = false;
        for (int i11 = 0; i11 < x509CertificateArr.length; i11++) {
            C27880e.m112803a(f105383c, "checkServerTrusted " + i11 + " : " + x509CertificateArr[i11].getIssuerDN().getName());
        }
        X509Certificate[] x509CertificateArr2 = new X509Certificate[x509CertificateArr.length];
        for (int i12 = 0; i12 < x509CertificateArr.length; i12++) {
            x509CertificateArr2[i12] = x509CertificateArr[(x509CertificateArr.length - 1) - i12];
        }
        CertificateException e11 = new CertificateException("CBG root CA CertificateException");
        try {
            zM112780a = C27877b.m112780a(this.f105384a, x509CertificateArr2);
        } catch (InvalidKeyException e12) {
            C27880e.m112805b(f105383c, "checkServerTrusted InvalidKeyException: " + e12.getMessage());
        } catch (NoSuchAlgorithmException e13) {
            C27880e.m112805b(f105383c, "checkServerTrusted NoSuchAlgorithmException: " + e13.getMessage());
        } catch (NoSuchProviderException e14) {
            C27880e.m112805b(f105383c, "checkServerTrusted NoSuchProviderException: " + e14.getMessage());
        } catch (SignatureException e15) {
            C27880e.m112805b(f105383c, "checkServerTrusted SignatureException: " + e15.getMessage());
        } catch (CertificateException e16) {
            e11 = e16;
            C27880e.m112805b(f105383c, "checkServerTrusted CertificateException: " + e11.getMessage());
        }
        if (!zM112780a) {
            throw e11;
        }
    }

    @Override // javax.net.ssl.X509TrustManager
    public X509Certificate[] getAcceptedIssuers() {
        try {
            ArrayList arrayList = new ArrayList();
            Iterator<X509TrustManager> it = this.f105385b.iterator();
            while (it.hasNext()) {
                arrayList.addAll(Arrays.asList(it.next().getAcceptedIssuers()));
            }
            return (X509Certificate[]) arrayList.toArray(new X509Certificate[arrayList.size()]);
        } catch (Exception e11) {
            C27880e.m112805b(f105383c, "getAcceptedIssuers exception : " + e11.getMessage());
            return new X509Certificate[0];
        }
    }

    public C27873c(Context context) {
        if (context != null) {
            ContextUtil.setContext(context);
            X509Certificate x509CertificateM112822b = new C27883h(context).m112822b();
            this.f105384a = x509CertificateM112822b;
            if (x509CertificateM112822b != null) {
                return;
            } else {
                throw new NullPointerException("WebViewX509TrustManger cannot get cbg root ca");
            }
        }
        throw new NullPointerException("WebViewX509TrustManger context is null");
    }
}
