package com.huawei.hms.device;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.feature.dynamic.p308f.C27341e;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.support.log.common.Base64;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.IOUtils;
import com.huawei.secure.android.common.ssl.util.C27883h;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.device.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27310a {
    /* renamed from: a */
    public static boolean m109782a(X509Certificate x509Certificate, List<X509Certificate> list) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateException, NoSuchProviderException {
        if (list == null || list.size() == 0) {
            return false;
        }
        if (x509Certificate == null) {
            HMSLog.m112534e(C27341e.f103030a, "rootCert is null,verify failed ");
            return false;
        }
        PublicKey publicKey = x509Certificate.getPublicKey();
        for (X509Certificate x509Certificate2 : list) {
            if (x509Certificate2 != null) {
                try {
                    x509Certificate2.checkValidity();
                    x509Certificate2.verify(publicKey);
                    publicKey = x509Certificate2.getPublicKey();
                } catch (InvalidKeyException | NoSuchAlgorithmException | NoSuchProviderException | SignatureException | CertificateException e11) {
                    HMSLog.m112534e(C27341e.f103030a, "verify failed " + e11.getMessage());
                }
            }
            return false;
        }
        return m109784a(list);
    }

    /* renamed from: b */
    public static List<X509Certificate> m109786b(List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(m109777a(it.next()));
        }
        return arrayList;
    }

    /* renamed from: c */
    private static List<String> m109789c(String str) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() <= 1) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList(jSONArray.length());
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                arrayList.add(jSONArray.getString(i11));
            }
            return arrayList;
        } catch (JSONException e11) {
            HMSLog.m112534e(C27341e.f103030a, "Failed to getCertChain: " + e11.getMessage());
            return Collections.EMPTY_LIST;
        }
    }

    /* renamed from: b */
    public static List<X509Certificate> m109785b(String str) {
        return m109786b(m109789c(str));
    }

    /* renamed from: b */
    public static boolean m109788b(X509Certificate x509Certificate, String str, String str2) {
        if (x509Certificate == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        return str2.equals(m109774a(x509Certificate.getSubjectDN().getName(), str));
    }

    /* renamed from: b */
    public static boolean m109787b(X509Certificate x509Certificate, String str) {
        return m109788b(x509Certificate, C27341e.f103033d, str);
    }

    /* renamed from: a */
    public static X509Certificate m109777a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return m109778a(Base64.decode(str));
        } catch (IllegalArgumentException e11) {
            HMSLog.m112534e(C27341e.f103030a, "getCert failed : " + e11.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public static X509Certificate m109778a(byte[] bArr) {
        try {
            return (X509Certificate) CertificateFactory.getInstance(C27341e.f103031b).generateCertificate(new ByteArrayInputStream(bArr));
        } catch (CertificateException e11) {
            HMSLog.m112534e(C27341e.f103030a, "Failed to get cert: " + e11.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    private static String m109774a(String str, String str2) {
        int iIndexOf = str.toUpperCase(Locale.getDefault()).indexOf(str2 + "=");
        if (iIndexOf == -1) {
            return null;
        }
        int iIndexOf2 = str.indexOf(",", iIndexOf);
        if (iIndexOf2 != -1) {
            return str.substring(iIndexOf + str2.length() + 1, iIndexOf2);
        }
        return str.substring(iIndexOf + str2.length() + 1);
    }

    /* renamed from: a */
    public static boolean m109779a(X509Certificate x509Certificate) {
        if (x509Certificate == null || x509Certificate.getBasicConstraints() == -1) {
            return false;
        }
        boolean[] keyUsage = x509Certificate.getKeyUsage();
        if (5 < keyUsage.length) {
            return keyUsage[5];
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m109784a(List<X509Certificate> list) {
        for (int i11 = 0; i11 < list.size() - 1; i11++) {
            if (!m109779a(list.get(i11))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static boolean m109780a(X509Certificate x509Certificate, String str) {
        return m109788b(x509Certificate, C27341e.f103034e, str);
    }

    /* renamed from: a */
    public static boolean m109781a(X509Certificate x509Certificate, String str, String str2) {
        try {
            return m109783a(x509Certificate, str.getBytes("UTF-8"), Base64.decode(str2));
        } catch (UnsupportedEncodingException | IllegalArgumentException e11) {
            HMSLog.m112534e(C27341e.f103030a, " plainText exception: " + e11.getMessage());
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m109783a(X509Certificate x509Certificate, byte[] bArr, byte[] bArr2) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        try {
            Signature signature = Signature.getInstance(x509Certificate.getSigAlgName());
            signature.initVerify(x509Certificate.getPublicKey());
            signature.update(bArr);
            return signature.verify(bArr2);
        } catch (InvalidKeyException | NoSuchAlgorithmException | SignatureException e11) {
            HMSLog.m112534e(C27341e.f103030a, "failed checkSignature : " + e11.getMessage());
            return false;
        }
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0052: MOVE (r1 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:14:0x0052 */
    /* renamed from: a */
    public static X509Certificate m109776a(Context context, String str) throws Throwable {
        InputStream inputStream;
        InputStream inputStreamOpen;
        KeyStore keyStore;
        InputStream inputStream2 = null;
        if (context != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    try {
                        keyStore = KeyStore.getInstance(C27883h.f105430e);
                        inputStreamOpen = context.getAssets().open("hmsrootcas.bks");
                        try {
                            keyStore.load(inputStreamOpen, "".toCharArray());
                        } catch (IOException e11) {
                            e = e11;
                            HMSLog.m112534e(C27341e.f103030a, "exception:" + e.getMessage());
                            IOUtils.closeQuietly(inputStreamOpen);
                            return null;
                        } catch (KeyStoreException e12) {
                            e = e12;
                            HMSLog.m112534e(C27341e.f103030a, "exception:" + e.getMessage());
                            IOUtils.closeQuietly(inputStreamOpen);
                            return null;
                        } catch (NoSuchAlgorithmException e13) {
                            e = e13;
                            HMSLog.m112534e(C27341e.f103030a, "exception:" + e.getMessage());
                            IOUtils.closeQuietly(inputStreamOpen);
                            return null;
                        } catch (CertificateException e14) {
                            e = e14;
                            HMSLog.m112534e(C27341e.f103030a, "exception:" + e.getMessage());
                            IOUtils.closeQuietly(inputStreamOpen);
                            return null;
                        }
                    } catch (IOException e15) {
                        e = e15;
                        inputStreamOpen = null;
                        HMSLog.m112534e(C27341e.f103030a, "exception:" + e.getMessage());
                        IOUtils.closeQuietly(inputStreamOpen);
                        return null;
                    } catch (KeyStoreException e16) {
                        e = e16;
                        inputStreamOpen = null;
                        HMSLog.m112534e(C27341e.f103030a, "exception:" + e.getMessage());
                        IOUtils.closeQuietly(inputStreamOpen);
                        return null;
                    } catch (NoSuchAlgorithmException e17) {
                        e = e17;
                        inputStreamOpen = null;
                        HMSLog.m112534e(C27341e.f103030a, "exception:" + e.getMessage());
                        IOUtils.closeQuietly(inputStreamOpen);
                        return null;
                    } catch (CertificateException e18) {
                        e = e18;
                        inputStreamOpen = null;
                        HMSLog.m112534e(C27341e.f103030a, "exception:" + e.getMessage());
                        IOUtils.closeQuietly(inputStreamOpen);
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        IOUtils.closeQuietly(inputStream2);
                        throw th;
                    }
                    if (!keyStore.containsAlias(str)) {
                        HMSLog.m112534e(C27341e.f103030a, "Not include alias " + str);
                        HMSPackageManager.getInstance(context).setUseOldCertificate(true);
                        IOUtils.closeQuietly(inputStreamOpen);
                        return null;
                    }
                    Certificate certificate = keyStore.getCertificate(str);
                    if (!(certificate instanceof X509Certificate)) {
                        IOUtils.closeQuietly(inputStreamOpen);
                        return null;
                    }
                    X509Certificate x509Certificate = (X509Certificate) certificate;
                    x509Certificate.checkValidity();
                    IOUtils.closeQuietly(inputStreamOpen);
                    return x509Certificate;
                }
            } catch (Throwable th3) {
                th = th3;
                inputStream2 = inputStream;
            }
        }
        HMSLog.m112534e(C27341e.f103030a, "args are error");
        return null;
    }

    /* renamed from: a */
    public static X509Certificate m109775a(Context context) {
        return m109776a(context, C27883h.f105431f);
    }
}
