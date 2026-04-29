package com.p457uc.crashsdk.p458a;

import com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.REF_AR_DO;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.zip.GZIPOutputStream;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.uc.crashsdk.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C30704b {

    /* renamed from: a */
    private static final int[] f117412a = {126, InterfaceC32369r.f125133A0, 115, 241, 101, 198, 215, 134};

    /* renamed from: b */
    private static final int[] f117413b = {125, 185, 233, REF_AR_DO._TAG, InterfaceC32369r.f125233q0, InterfaceC32369r.f125250w0, InterfaceC32369r.f125141E0, InterfaceC32369r.f125192c1};

    /* renamed from: c */
    private static final int[] f117414c = {238, 185, 233, InterfaceC32369r.f125201f1, InterfaceC32369r.f125233q0, InterfaceC32369r.f125250w0, InterfaceC32369r.f125141E0, 167};

    /* renamed from: a */
    public static String m124551a(String str) throws Throwable {
        FileInputStream fileInputStream;
        File file = new File(str);
        FileInputStream fileInputStream2 = null;
        if (!file.exists()) {
            return null;
        }
        try {
            FileInputStream fileInputStream3 = new FileInputStream(file);
            try {
                byte[] bArr = new byte[(int) file.length()];
                fileInputStream3.read(bArr);
                C30709g.m124595a(fileInputStream3);
                byte[] bArrM124554a = m124554a(bArr, f117412a);
                if (bArrM124554a == null || bArrM124554a.length <= 0) {
                    C30709g.m124595a((Closeable) null);
                    return null;
                }
                int length = bArrM124554a.length - 1;
                String str2 = bArrM124554a[length] == 10 ? new String(bArrM124554a, 0, length) : new String(bArrM124554a);
                C30709g.m124595a((Closeable) null);
                return str2;
            } catch (Exception e11) {
                fileInputStream = fileInputStream3;
                e = e11;
                try {
                    C30709g.m124597a(e);
                    C30709g.m124595a(fileInputStream);
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream2 = fileInputStream;
                    C30709g.m124595a(fileInputStream2);
                    throw th;
                }
            } catch (Throwable th3) {
                fileInputStream2 = fileInputStream3;
                th = th3;
                C30709g.m124595a(fileInputStream2);
                throw th;
            }
        } catch (Exception e12) {
            e = e12;
            fileInputStream = null;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* renamed from: b */
    private static byte[] m124555b(byte[] bArr, int[] iArr) {
        if (bArr != null && iArr != null && iArr.length == 8) {
            int length = bArr.length;
            try {
                byte[] bArr2 = new byte[length + 2];
                byte b11 = 0;
                for (int i11 = 0; i11 < length; i11++) {
                    byte b12 = bArr[i11];
                    bArr2[i11] = (byte) (iArr[i11 % 8] ^ b12);
                    b11 = (byte) (b11 ^ b12);
                }
                bArr2[length] = (byte) (iArr[0] ^ b11);
                bArr2[length + 1] = (byte) (iArr[1] ^ b11);
                return bArr2;
            } catch (Exception e11) {
                C30709g.m124597a(e11);
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        r1 = com.p457uc.crashsdk.p458a.C30709g.m124615e(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008d  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m124552a(String str, String str2, boolean z11) {
        byte[] bArrM124615e;
        String str3;
        boolean z12;
        String str4;
        GZIPOutputStream gZIPOutputStream;
        Throwable th2;
        ByteArrayOutputStream byteArrayOutputStream;
        boolean z13;
        if (z11 && !C30709g.m124602a(str)) {
            File file = new File(str);
            if (file.exists() && file.length() <= 3145728 && bArrM124615e != null && bArrM124615e.length > 0) {
                boolean z14 = true;
                if (z11) {
                    try {
                        byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                            try {
                                gZIPOutputStream.write(bArrM124615e);
                                byteArrayOutputStream.flush();
                                C30709g.m124595a(byteArrayOutputStream);
                            } catch (Throwable th3) {
                                th2 = th3;
                                try {
                                    C30709g.m124597a(th2);
                                    C30709g.m124595a(byteArrayOutputStream);
                                    C30709g.m124595a(gZIPOutputStream);
                                    bArrM124615e = byteArrayOutputStream.toByteArray();
                                    z13 = true;
                                    if (z13) {
                                        str3 = str + str2;
                                        z12 = true;
                                        if (z12) {
                                        }
                                    }
                                    return str;
                                } catch (Throwable th4) {
                                    C30709g.m124595a(byteArrayOutputStream);
                                    C30709g.m124595a(gZIPOutputStream);
                                    throw th4;
                                }
                            }
                        } catch (Throwable th5) {
                            gZIPOutputStream = null;
                            th2 = th5;
                        }
                    } catch (Throwable th6) {
                        gZIPOutputStream = null;
                        th2 = th6;
                        byteArrayOutputStream = null;
                    }
                    C30709g.m124595a(gZIPOutputStream);
                    try {
                        bArrM124615e = byteArrayOutputStream.toByteArray();
                        z13 = true;
                    } catch (Throwable th7) {
                        C30709g.m124597a(th7);
                        z13 = false;
                    }
                    if (z13 && bArrM124615e != null && bArrM124615e.length > 0) {
                        str3 = str + str2;
                        z12 = true;
                    }
                } else {
                    str3 = str;
                    z12 = false;
                }
                if (z12) {
                    if (str3.equals(file.getName())) {
                        str4 = str3 + ".tmp";
                    } else {
                        str4 = str3;
                        z14 = false;
                    }
                    File file2 = new File(str4);
                    if (C30709g.m124601a(file2, bArrM124615e)) {
                        if (z14) {
                            file.delete();
                            file2.renameTo(file);
                        }
                        return str3;
                    }
                }
            }
        }
        return str;
    }

    /* renamed from: a */
    private static byte[] m124554a(byte[] bArr, int[] iArr) {
        if (bArr.length >= 2 && iArr != null && iArr.length == 8) {
            int length = bArr.length;
            int i11 = length - 2;
            try {
                byte[] bArr2 = new byte[i11];
                byte b11 = 0;
                for (int i12 = 0; i12 < i11; i12++) {
                    byte b12 = (byte) (bArr[i12] ^ iArr[i12 % 8]);
                    bArr2[i12] = b12;
                    b11 = (byte) (b11 ^ b12);
                }
                if (bArr[i11] == ((byte) ((iArr[0] ^ b11) & 255)) && bArr[length - 1] == ((byte) ((iArr[1] ^ b11) & 255))) {
                    return bArr2;
                }
                return null;
            } catch (Exception e11) {
                C30709g.m124597a(e11);
            }
        }
        return null;
    }

    /* renamed from: a */
    public static boolean m124553a(String str, String str2) {
        FileOutputStream fileOutputStream;
        try {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
            fileOutputStream = new FileOutputStream(file);
        } catch (Throwable th2) {
            C30709g.m124597a(th2);
            fileOutputStream = null;
        }
        if (fileOutputStream == null) {
            return false;
        }
        byte[] bArrM124555b = m124555b(str2.getBytes(), f117412a);
        if (bArrM124555b == null) {
            return false;
        }
        try {
            fileOutputStream.write(bArrM124555b);
            C30709g.m124595a(fileOutputStream);
            return true;
        } catch (Throwable th3) {
            try {
                C30709g.m124597a(th3);
                return false;
            } finally {
                C30709g.m124595a(fileOutputStream);
            }
        }
    }
}
