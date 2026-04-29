package com.p457uc.crashsdk.p458a;

import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import mt.C37811a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.uc.crashsdk.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30705c {

    /* renamed from: a */
    static final /* synthetic */ boolean f117415a = true;

    /* renamed from: b */
    private static String f117416b = "";

    /* renamed from: a */
    public static byte[] m124563a(byte[] bArr, byte[] bArr2) {
        return m124565a(bArr, bArr2, true, false);
    }

    /* renamed from: b */
    public static byte[] m124567b(byte[] bArr, byte[] bArr2) {
        return m124565a(bArr, bArr2, true, true);
    }

    /* renamed from: a */
    public static byte[] m124564a(byte[] bArr, byte[] bArr2, boolean z11) {
        return m124565a(bArr, bArr2, z11, true);
    }

    /* renamed from: b */
    private static boolean m124566b(File file, String str, String str2) throws Throwable {
        try {
            byte[] bArrM124560a = m124560a(file);
            if (bArrM124560a != null && bArrM124560a.length != 0) {
                return m124558a(bArrM124560a, str, str2);
            }
            return false;
        } catch (Exception e11) {
            C30709g.m124597a(e11);
            return false;
        }
    }

    /* renamed from: a */
    private static byte[] m124565a(byte[] bArr, byte[] bArr2, boolean z11, boolean z12) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        IvParameterSpec ivParameterSpec = new IvParameterSpec(new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0});
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, C37811a.f139583c);
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(z11 ? 1 : 2, secretKeySpec, ivParameterSpec);
        if (!z11) {
            return cipher.doFinal(bArr);
        }
        if (!z12) {
            bArr = m124562a(bArr);
        }
        return cipher.doFinal(bArr);
    }

    /* renamed from: a */
    private static byte[] m124562a(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length + 16];
        int length = bArr.length;
        bArr2[0] = (byte) (length & 255);
        bArr2[1] = (byte) ((length >> 8) & 255);
        bArr2[2] = (byte) ((length >> 16) & 255);
        bArr2[3] = (byte) ((length >> 24) & 255);
        for (int i11 = 4; i11 < 16; i11++) {
            bArr2[i11] = 0;
        }
        System.arraycopy(bArr, 0, bArr2, 16, bArr.length);
        return bArr2;
    }

    /* renamed from: a */
    public static byte[] m124559a() {
        return new byte[]{48, 25, 6, 55};
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] m124561a(String str, byte[] bArr) {
        HttpURLConnection httpURLConnection;
        InputStream inputStream;
        OutputStream outputStream;
        OutputStream outputStream2;
        try {
            httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(new URL(str).openConnection());
        } catch (Throwable unused) {
            httpURLConnection = null;
            inputStream = null;
        }
        try {
            httpURLConnection.setConnectTimeout(5000);
            httpURLConnection.setReadTimeout(5000);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            httpURLConnection.setRequestProperty("Content-Length", String.valueOf(bArr.length));
            outputStream = httpURLConnection.getOutputStream();
            try {
                outputStream.write(bArr);
                if (httpURLConnection.getResponseCode() != 200) {
                    C30709g.m124595a(outputStream);
                    C30709g.m124595a((Closeable) null);
                    C30709g.m124595a((Closeable) null);
                    try {
                        httpURLConnection.disconnect();
                    } catch (Throwable unused2) {
                    }
                    return null;
                }
                inputStream = httpURLConnection.getInputStream();
                try {
                    byte[] bArr2 = new byte[1024];
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(inputStream.available());
                    while (true) {
                        try {
                            int i11 = inputStream.read(bArr2);
                            if (i11 == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr2, 0, i11);
                        } catch (Throwable unused3) {
                            outputStream2 = byteArrayOutputStream;
                            C30709g.m124595a(outputStream);
                            C30709g.m124595a(inputStream);
                            C30709g.m124595a(outputStream2);
                            if (httpURLConnection != null) {
                                try {
                                    httpURLConnection.disconnect();
                                } catch (Throwable unused4) {
                                }
                            }
                            return null;
                        }
                    }
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    C30709g.m124595a(outputStream);
                    C30709g.m124595a(inputStream);
                    C30709g.m124595a(byteArrayOutputStream);
                    try {
                        httpURLConnection.disconnect();
                    } catch (Throwable unused5) {
                    }
                    return byteArray;
                } catch (Throwable unused6) {
                    outputStream2 = null;
                }
            } catch (Throwable unused7) {
                inputStream = null;
                outputStream2 = null;
            }
        } catch (Throwable unused8) {
            inputStream = null;
            outputStream = inputStream;
            outputStream2 = outputStream;
            C30709g.m124595a(outputStream);
            C30709g.m124595a(inputStream);
            C30709g.m124595a(outputStream2);
            if (httpURLConnection != null) {
            }
            return null;
        }
    }

    /* renamed from: a */
    public static void m124556a(byte[] bArr, int i11, byte[] bArr2) {
        if (!f117415a && bArr2.length != 4) {
            throw new AssertionError();
        }
        for (int i12 = 0; i12 < 4; i12++) {
            bArr[i12 + i11] = bArr2[i12];
        }
    }

    /* renamed from: a */
    private static byte[] m124560a(File file) throws Throwable {
        FileInputStream fileInputStream;
        byte[] bArr;
        int length;
        BufferedInputStream bufferedInputStream;
        BufferedInputStream bufferedInputStream2 = null;
        byte[] bArr2 = null;
        bufferedInputStream2 = null;
        bufferedInputStream2 = null;
        bufferedInputStream2 = null;
        try {
            if (!file.isFile()) {
                return null;
            }
            try {
                length = (int) file.length();
                fileInputStream = new FileInputStream(file);
                try {
                    bufferedInputStream = new BufferedInputStream(fileInputStream);
                } catch (Exception e11) {
                    e = e11;
                    bArr = null;
                }
            } catch (Exception e12) {
                e = e12;
                bArr = null;
                fileInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = null;
            }
            try {
                bArr2 = new byte[length];
                int i11 = 0;
                while (i11 < length) {
                    int i12 = bufferedInputStream.read(bArr2, i11, length - i11);
                    if (-1 == i12) {
                        break;
                    }
                    i11 += i12;
                }
                C30709g.m124595a(bufferedInputStream);
                C30709g.m124595a(fileInputStream);
                return bArr2;
            } catch (Exception e13) {
                e = e13;
                byte[] bArr3 = bArr2;
                bufferedInputStream2 = bufferedInputStream;
                bArr = bArr3;
                C30709g.m124606b(e);
                C30709g.m124595a(bufferedInputStream2);
                C30709g.m124595a(fileInputStream);
                return bArr;
            } catch (Throwable th3) {
                th = th3;
                bufferedInputStream2 = bufferedInputStream;
                C30709g.m124595a(bufferedInputStream2);
                C30709g.m124595a(fileInputStream);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* renamed from: a */
    public static boolean m124557a(File file, String str, String str2) {
        for (int i11 = 0; i11 < 2; i11++) {
            if (m124566b(file, str, str2)) {
                return true;
            }
            C30703a.m124545a("crashsdk", "upload try again: " + str);
        }
        return false;
    }

    /* renamed from: a */
    private static boolean m124558a(byte[] bArr, String str, String str2) {
        InputStream inputStream;
        HttpURLConnection httpURLConnection;
        ByteArrayOutputStream byteArrayOutputStream;
        C30703a.m124544a("Uploading to " + str2);
        OutputStream outputStream = null;
        try {
            httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(new URL(str2).openConnection());
            try {
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setReadTimeout(60000);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setUseCaches(false);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("------------izQ290kHh6g3Yn2IeyJCoc\r\n");
                sb2.append("Content-Disposition: form-data; name=\"file\";");
                sb2.append(" filename=\"");
                sb2.append(str);
                sb2.append("\"\r\n");
                sb2.append("Content-Type: application/octet-stream\r\n");
                sb2.append("\r\n");
                int length = sb2.length() + 40 + bArr.length;
                httpURLConnection.setRequestProperty("Content-Type", "multipart/form-data; boundary=----------izQ290kHh6g3Yn2IeyJCoc");
                httpURLConnection.setRequestProperty("Content-Disposition", "form-data; name=\"file\"; filename=" + str);
                httpURLConnection.setRequestProperty("Content-Length", String.valueOf(length));
                OutputStream outputStream2 = httpURLConnection.getOutputStream();
                try {
                    outputStream2.write(sb2.toString().getBytes());
                    outputStream2.write(bArr);
                    outputStream2.write("\r\n------------izQ290kHh6g3Yn2IeyJCoc--\r\n".getBytes());
                    int responseCode = httpURLConnection.getResponseCode();
                    C30703a.m124545a("crashsdk", "Response code: " + responseCode);
                    if (responseCode != 200) {
                        C30709g.m124595a(outputStream2);
                        C30709g.m124595a((Closeable) null);
                        C30709g.m124595a((Closeable) null);
                        try {
                            httpURLConnection.disconnect();
                        } catch (Throwable unused) {
                        }
                        return false;
                    }
                    inputStream = httpURLConnection.getInputStream();
                    try {
                        byte[] bArr2 = new byte[1024];
                        byteArrayOutputStream = new ByteArrayOutputStream(inputStream.available());
                        while (true) {
                            try {
                                int i11 = inputStream.read(bArr2);
                                if (i11 == -1) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArr2, 0, i11);
                            } catch (Throwable th2) {
                                th = th2;
                                outputStream = outputStream2;
                                try {
                                    C30709g.m124606b(th);
                                    if (httpURLConnection != null) {
                                        try {
                                            httpURLConnection.disconnect();
                                        } catch (Throwable unused2) {
                                        }
                                    }
                                    return false;
                                } finally {
                                    C30709g.m124595a(outputStream);
                                    C30709g.m124595a(inputStream);
                                    C30709g.m124595a(byteArrayOutputStream);
                                    if (httpURLConnection != null) {
                                        try {
                                            httpURLConnection.disconnect();
                                        } catch (Throwable unused3) {
                                        }
                                    }
                                }
                            }
                        }
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        if (byteArray != null) {
                            C30703a.m124545a("crashsdk", "Log upload response: " + new String(byteArray));
                            C30709g.m124595a(outputStream2);
                            C30709g.m124595a(inputStream);
                            C30709g.m124595a(byteArrayOutputStream);
                            try {
                                httpURLConnection.disconnect();
                            } catch (Throwable unused4) {
                            }
                            return true;
                        }
                        C30709g.m124595a(outputStream2);
                        C30709g.m124595a(inputStream);
                        C30709g.m124595a(byteArrayOutputStream);
                        try {
                            httpURLConnection.disconnect();
                        } catch (Throwable unused5) {
                        }
                        return false;
                    } catch (Throwable th3) {
                        th = th3;
                        byteArrayOutputStream = null;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    inputStream = null;
                    byteArrayOutputStream = null;
                }
            } catch (Throwable th5) {
                th = th5;
                inputStream = null;
                byteArrayOutputStream = null;
            }
        } catch (Throwable th6) {
            th = th6;
            inputStream = null;
            httpURLConnection = null;
            byteArrayOutputStream = null;
        }
    }
}
