package com.baidu.mshield.p122b.p128f;

import android.content.pm.Signature;
import android.text.TextUtils;
import com.baidu.mshield.p122b.p125c.C4510a;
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
public class C4519b {
    /* renamed from: a */
    public static Certificate[] m12051a(JarFile jarFile, JarEntry jarEntry, byte[] bArr) throws IOException {
        BufferedInputStream bufferedInputStream = null;
        try {
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(jarFile.getInputStream(jarEntry));
            do {
                try {
                } catch (Throwable th) {
                    th = th;
                    bufferedInputStream = bufferedInputStream2;
                    try {
                        C4510a.m12009a(th);
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        return new Certificate[0];
                    } catch (Throwable th2) {
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th2;
                    }
                }
            } while (bufferedInputStream2.read(bArr, 0, bArr.length) != -1);
            Certificate[] certificates = jarEntry != null ? jarEntry.getCertificates() : null;
            try {
                bufferedInputStream2.close();
            } catch (IOException unused3) {
            }
            return certificates;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: a */
    public static PublicKey m12049a(Signature signature) throws IOException {
        ByteArrayInputStream byteArrayInputStream;
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            byteArrayInputStream = new ByteArrayInputStream(signature.toByteArray());
            try {
                PublicKey publicKey = certificateFactory.generateCertificate(byteArrayInputStream).getPublicKey();
                try {
                    byteArrayInputStream.close();
                } catch (IOException unused) {
                }
                return publicKey;
            } catch (Throwable th) {
                th = th;
                try {
                    C4510a.m12009a(th);
                    if (byteArrayInputStream != null) {
                        try {
                            byteArrayInputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    return null;
                } catch (Throwable th2) {
                    if (byteArrayInputStream != null) {
                        try {
                            byteArrayInputStream.close();
                        } catch (IOException unused3) {
                        }
                    }
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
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
    public static PublicKey m12050a(String str) throws IOException {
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
                        Certificate[] certificateArrM12051a = m12051a(jarFile, jarEntryNextElement, bArr);
                        if (certificateArrM12051a != null && certificateArrM12051a.length != 0) {
                            if (certificateArr != null) {
                                int i9 = 0;
                                while (i9 < certificateArr.length) {
                                    int i10 = 0;
                                    while (true) {
                                        if (i10 < certificateArrM12051a.length) {
                                            Certificate certificate = certificateArr[i9];
                                            if (certificate != null && certificate.equals(certificateArrM12051a[i10])) {
                                                break;
                                            }
                                            i10++;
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
                            certificateArr = certificateArrM12051a;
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
