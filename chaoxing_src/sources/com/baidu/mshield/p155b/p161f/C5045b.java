package com.baidu.mshield.p155b.p161f;

import android.content.pm.Signature;
import android.text.TextUtils;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.huawei.hms.feature.dynamic.p308f.C27341e;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.util.Enumeration;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.b.f.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5045b {
    /* renamed from: a */
    public static Certificate[] m15332a(JarFile jarFile, JarEntry jarEntry, byte[] bArr) throws IOException {
        BufferedInputStream bufferedInputStream = null;
        try {
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(jarFile.getInputStream(jarEntry));
            do {
                try {
                } catch (Throwable th2) {
                    th = th2;
                    bufferedInputStream = bufferedInputStream2;
                    try {
                        C5036a.m15290a(th);
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        return new Certificate[0];
                    } catch (Throwable th3) {
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th3;
                    }
                }
            } while (bufferedInputStream2.read(bArr, 0, bArr.length) != -1);
            Certificate[] certificates = jarEntry != null ? jarEntry.getCertificates() : null;
            try {
                bufferedInputStream2.close();
            } catch (IOException unused3) {
            }
            return certificates;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* renamed from: a */
    public static PublicKey m15330a(Signature signature) throws IOException {
        ByteArrayInputStream byteArrayInputStream;
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance(C27341e.f103031b);
            byteArrayInputStream = new ByteArrayInputStream(signature.toByteArray());
            try {
                PublicKey publicKey = certificateFactory.generateCertificate(byteArrayInputStream).getPublicKey();
                try {
                    byteArrayInputStream.close();
                } catch (IOException unused) {
                }
                return publicKey;
            } catch (Throwable th2) {
                th = th2;
                try {
                    C5036a.m15290a(th);
                    if (byteArrayInputStream != null) {
                        try {
                            byteArrayInputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    return null;
                } catch (Throwable th3) {
                    if (byteArrayInputStream != null) {
                        try {
                            byteArrayInputStream.close();
                        } catch (IOException unused3) {
                        }
                    }
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            byteArrayInputStream = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0066, code lost:
    
        if (r3.length == r4.length) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0069, code lost:
    
        r6 = r6 + 1;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static PublicKey m15331a(String str) throws IOException {
        JarFile jarFile;
        byte[] bArr;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            bArr = new byte[8192];
            jarFile = new JarFile(str);
        } catch (Throwable unused) {
            jarFile = null;
        }
        try {
            Enumeration<JarEntry> enumerationEntries = jarFile.entries();
            Certificate[] certificateArr = null;
            loop0: while (enumerationEntries.hasMoreElements()) {
                JarEntry jarEntryNextElement = enumerationEntries.nextElement();
                if (!jarEntryNextElement.isDirectory()) {
                    String name = jarEntryNextElement.getName();
                    if (!name.contains("../") && !name.startsWith("META-INF/")) {
                        Certificate[] certificateArrM15332a = m15332a(jarFile, jarEntryNextElement, bArr);
                        if (certificateArrM15332a != null && certificateArrM15332a.length != 0) {
                            if (certificateArr != null) {
                                int i11 = 0;
                                while (i11 < certificateArr.length) {
                                    int i12 = 0;
                                    while (true) {
                                        if (i12 < certificateArrM15332a.length) {
                                            Certificate certificate = certificateArr[i11];
                                            if (certificate != null && certificate.equals(certificateArrM15332a[i12])) {
                                                break;
                                            }
                                            i12++;
                                        } else {
                                            break loop0;
                                        }
                                    }
                                    jarFile.close();
                                    try {
                                        jarFile.close();
                                    } catch (IOException unused2) {
                                    }
                                    return null;
                                }
                            }
                            certificateArr = certificateArrM15332a;
                        }
                        jarFile.close();
                        try {
                            jarFile.close();
                        } catch (IOException unused3) {
                        }
                        return null;
                    }
                }
            }
            if (certificateArr == null || certificateArr.length <= 0) {
                try {
                    jarFile.close();
                } catch (IOException unused4) {
                }
                return null;
            }
            PublicKey publicKey = certificateArr[0].getPublicKey();
            try {
                jarFile.close();
            } catch (IOException unused5) {
            }
            return publicKey;
        } catch (Throwable unused6) {
            if (jarFile != null) {
                try {
                    jarFile.close();
                } catch (IOException unused7) {
                }
            }
            return null;
        }
    }
}
