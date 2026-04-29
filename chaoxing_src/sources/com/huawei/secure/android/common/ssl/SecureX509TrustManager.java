package com.huawei.secure.android.common.ssl;

import android.content.Context;
import com.huawei.secure.android.common.ssl.util.AbstractC27879d;
import com.huawei.secure.android.common.ssl.util.BksUtil;
import com.huawei.secure.android.common.ssl.util.C27880e;
import com.huawei.secure.android.common.ssl.util.ContextUtil;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SecureX509TrustManager implements X509TrustManager {

    /* renamed from: c */
    private static final String f105353c = "SX509TM";

    /* renamed from: d */
    public static final String f105354d = "hmsrootcas.bks";

    /* renamed from: e */
    private static final String f105355e = "";

    /* renamed from: f */
    private static final String f105356f = "X509";

    /* renamed from: g */
    private static final String f105357g = "bks";

    /* renamed from: h */
    private static final String f105358h = "AndroidCAStore";

    /* renamed from: a */
    protected List<X509TrustManager> f105359a;

    /* renamed from: b */
    private X509Certificate[] f105360b;

    public SecureX509TrustManager(Context context) throws NoSuchAlgorithmException, IOException, CertificateException, KeyStoreException, IllegalArgumentException {
        this(context, false);
    }

    /* renamed from: a */
    private void m112738a() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        C27880e.m112806c(f105353c, "loadSystemCA");
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            KeyStore keyStore = KeyStore.getInstance(f105358h);
            keyStore.load(null, null);
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(f105356f);
            trustManagerFactory.init(keyStore);
            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
            for (TrustManager trustManager : trustManagers) {
                if (trustManager instanceof X509TrustManager) {
                    this.f105359a.add((X509TrustManager) trustManager);
                }
            }
        } catch (IOException | NegativeArraySizeException | OutOfMemoryError | KeyStoreException | NoSuchAlgorithmException | CertificateException e11) {
            C27880e.m112805b(f105353c, "loadSystemCA: exception : " + e11.getMessage());
        }
        C27880e.m112803a(f105353c, "loadSystemCA: cost : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
    }

    public SecureX509TrustManager(Context context, boolean z11) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, IllegalArgumentException {
        this.f105359a = new ArrayList();
        if (context == null) {
            throw new IllegalArgumentException("context is null");
        }
        ContextUtil.setContext(context);
        if (z11) {
            m112738a();
        }
        m112739a(context);
        if (this.f105359a.isEmpty()) {
            throw new CertificateException("X509TrustManager is empty");
        }
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        C27880e.m112806c(f105353c, "checkClientTrusted: ");
        Iterator<X509TrustManager> it = this.f105359a.iterator();
        while (it.hasNext()) {
            try {
                it.next().checkServerTrusted(x509CertificateArr, str);
                return;
            } catch (CertificateException e11) {
                C27880e.m112805b(f105353c, "checkServerTrusted CertificateException" + e11.getMessage());
            }
        }
        throw new CertificateException("checkServerTrusted CertificateException");
    }

    @Override // javax.net.ssl.X509TrustManager
    public X509Certificate[] getAcceptedIssuers() {
        try {
            ArrayList arrayList = new ArrayList();
            Iterator<X509TrustManager> it = this.f105359a.iterator();
            while (it.hasNext()) {
                arrayList.addAll(Arrays.asList(it.next().getAcceptedIssuers()));
            }
            return (X509Certificate[]) arrayList.toArray(new X509Certificate[arrayList.size()]);
        } catch (Exception e11) {
            C27880e.m112805b(f105353c, "getAcceptedIssuers exception : " + e11.getMessage());
            return new X509Certificate[0];
        }
    }

    public X509Certificate[] getChain() {
        return this.f105360b;
    }

    public List<X509TrustManager> getX509TrustManagers() {
        return this.f105359a;
    }

    public void setChain(X509Certificate[] x509CertificateArr) {
        this.f105360b = x509CertificateArr;
    }

    public void setX509TrustManagers(List<X509TrustManager> list) {
        this.f105359a = list;
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        setChain(x509CertificateArr);
        C27880e.m112806c(f105353c, "checkServerTrusted begin,size=" + x509CertificateArr.length + ",authType=" + str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (X509Certificate x509Certificate : x509CertificateArr) {
            C27880e.m112803a(f105353c, "server ca chain: getSubjectDN is :" + x509Certificate.getSubjectDN());
            C27880e.m112803a(f105353c, "IssuerDN :" + x509Certificate.getIssuerDN());
            C27880e.m112803a(f105353c, "SerialNumber : " + x509Certificate.getSerialNumber());
        }
        int size = this.f105359a.size();
        for (int i11 = 0; i11 < size; i11++) {
            try {
                C27880e.m112806c(f105353c, "check server i=" + i11);
                X509TrustManager x509TrustManager = this.f105359a.get(i11);
                X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
                if (acceptedIssuers != null) {
                    C27880e.m112806c(f105353c, "client root ca size=" + acceptedIssuers.length);
                    for (X509Certificate x509Certificate2 : acceptedIssuers) {
                        C27880e.m112803a(f105353c, "client root ca getIssuerDN :" + x509Certificate2.getIssuerDN());
                    }
                }
                x509TrustManager.checkServerTrusted(x509CertificateArr, str);
                C27880e.m112806c(f105353c, "checkServerTrusted end, " + x509CertificateArr[x509CertificateArr.length - 1].getIssuerDN());
                return;
            } catch (CertificateException e11) {
                C27880e.m112805b(f105353c, "checkServerTrusted error :" + e11.getMessage() + " , time : " + i11);
                if (i11 == size - 1) {
                    if (x509CertificateArr.length > 0) {
                        C27880e.m112805b(f105353c, "root ca issuer : " + x509CertificateArr[x509CertificateArr.length - 1].getIssuerDN());
                    }
                    throw e11;
                }
            }
        }
        C27880e.m112803a(f105353c, "checkServerTrusted: cost : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
    }

    public SecureX509TrustManager(InputStream inputStream, String str) throws IOException, IllegalArgumentException {
        this.f105359a = new ArrayList();
        m112741a(inputStream, str);
    }

    public SecureX509TrustManager(String str) throws IllegalArgumentException, FileNotFoundException {
        this(str, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m112739a(Context context) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        C27880e.m112806c(f105353c, "loadBksCA");
        long jCurrentTimeMillis = System.currentTimeMillis();
        InputStream filesBksIS = BksUtil.getFilesBksIS(context);
        if (filesBksIS != null) {
            try {
                C27880e.m112806c(f105353c, "get bks not from assets");
                m112740a(filesBksIS);
            } catch (IOException | OutOfMemoryError | KeyStoreException | NoSuchAlgorithmException | CertificateException e11) {
                C27880e.m112805b(f105353c, "loadBksCA: exception : " + e11.getMessage());
            }
            if (filesBksIS == null) {
                C27880e.m112806c(f105353c, " get bks from assets ");
                m112740a(context.getAssets().open("hmsrootcas.bks"));
            }
        } else if (filesBksIS == null) {
        }
        C27880e.m112803a(f105353c, "loadBksCA: cost : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
    }

    public SecureX509TrustManager(String str, boolean z11) throws Throwable {
        FileInputStream fileInputStream;
        this.f105359a = new ArrayList();
        try {
            fileInputStream = new FileInputStream(str);
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
        }
        try {
            m112741a(fileInputStream, "");
            AbstractC27879d.m112796a((InputStream) fileInputStream);
            if (z11) {
                m112738a();
            }
        } catch (Throwable th3) {
            th = th3;
            AbstractC27879d.m112796a((InputStream) fileInputStream);
            throw th;
        }
    }

    public SecureX509TrustManager(InputStream inputStream, String str, boolean z11) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, IllegalArgumentException {
        this.f105359a = new ArrayList();
        if (z11) {
            m112738a();
        }
        m112741a(inputStream, str);
    }

    /* renamed from: a */
    private void m112740a(InputStream inputStream) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(f105356f);
            KeyStore keyStore = KeyStore.getInstance("bks");
            keyStore.load(inputStream, "".toCharArray());
            trustManagerFactory.init(keyStore);
            for (TrustManager trustManager : trustManagerFactory.getTrustManagers()) {
                if (trustManager instanceof X509TrustManager) {
                    this.f105359a.add((X509TrustManager) trustManager);
                }
            }
        } finally {
            AbstractC27879d.m112796a(inputStream);
        }
    }

    /* renamed from: a */
    private void m112741a(InputStream inputStream, String str) throws IOException {
        if (inputStream != null && str != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                try {
                    TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(f105356f);
                    KeyStore keyStore = KeyStore.getInstance("bks");
                    keyStore.load(inputStream, str.toCharArray());
                    trustManagerFactory.init(keyStore);
                    TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
                    for (TrustManager trustManager : trustManagers) {
                        if (trustManager instanceof X509TrustManager) {
                            this.f105359a.add((X509TrustManager) trustManager);
                        }
                    }
                    AbstractC27879d.m112796a(inputStream);
                } finally {
                    AbstractC27879d.m112796a(inputStream);
                }
            } catch (IOException | NegativeArraySizeException | OutOfMemoryError | KeyStoreException | NoSuchAlgorithmException | CertificateException e11) {
                C27880e.m112805b(f105353c, "loadInputStream: exception : " + e11.getMessage());
            }
            C27880e.m112803a(f105353c, "loadInputStream: cost : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
            return;
        }
        throw new IllegalArgumentException("inputstream or trustPwd is null");
    }
}
