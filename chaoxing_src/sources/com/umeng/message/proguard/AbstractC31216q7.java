package com.umeng.message.proguard;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.SystemClock;
import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.q7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31216q7 {
    /* JADX WARN: Removed duplicated region for block: B:16:0x008b A[Catch: all -> 0x0090, TryCatch #0 {all -> 0x0090, blocks: (B:14:0x0080, B:16:0x008b, B:20:0x0095), top: B:74:0x0080 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0095 A[Catch: all -> 0x0090, TRY_LEAVE, TryCatch #0 {all -> 0x0090, blocks: (B:14:0x0080, B:16:0x008b, B:20:0x0095), top: B:74:0x0080 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009f A[Catch: all -> 0x00ad, TryCatch #9 {all -> 0x00ad, blocks: (B:21:0x0099, B:23:0x009f, B:24:0x00a3, B:26:0x00a9), top: B:91:0x0099 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0162  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static JSONObject m126799a(JSONObject jSONObject, String str, String str2) throws Exception {
        GZIPOutputStream gZIPOutputStream;
        byte[] bArrM126768a;
        OutputStream outputStream;
        InputStream inputStream;
        HttpURLConnection httpURLConnection;
        int responseCode;
        C31295x9 c31295x9;
        String string = jSONObject.toString();
        byte[] bytes = str2.getBytes();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bytes2 = string.getBytes();
        HttpURLConnection httpURLConnection2 = null;
        GZIPInputStream gZIPInputStream = null;
        try {
            gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            try {
                gZIPOutputStream.write(bytes2);
            } catch (Throwable th2) {
                th = th2;
                try {
                    C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("zip"), AbstractC31242t0.m126822a(th.getMessage()));
                    AbstractC31194o7.m126793a(gZIPOutputStream);
                    bArrM126768a = AbstractC31155l1.m126768a(byteArrayOutputStream.toByteArray(), bytes);
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(new URL(str).openConnection());
                    try {
                        httpURLConnection.setRequestMethod("POST");
                        httpURLConnection.setReadTimeout(60000);
                        httpURLConnection.setConnectTimeout(60000);
                        httpURLConnection.addRequestProperty("Content-Type", "application/octet-stream");
                        httpURLConnection.addRequestProperty("appkey", str2);
                        httpURLConnection.setFixedLengthStreamingMode(bArrM126768a.length);
                        httpURLConnection.setDoOutput(true);
                        outputStream = httpURLConnection.getOutputStream();
                        try {
                            outputStream.write(bArrM126768a);
                            responseCode = httpURLConnection.getResponseCode();
                            if (responseCode >= 400) {
                            }
                            byteArrayOutputStream.reset();
                            if (inputStream != null) {
                            }
                            AbstractC31194o7.m126793a(outputStream);
                            try {
                                httpURLConnection.disconnect();
                            } catch (Throwable unused) {
                            }
                            if (responseCode == 200) {
                            }
                            String string2 = byteArrayOutputStream.toString();
                            c31295x9 = C31295x9.f120368d;
                            if (c31295x9.f120369a) {
                            }
                            if (responseCode == 200) {
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            inputStream = null;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        outputStream = null;
                        inputStream = null;
                    }
                } finally {
                }
            }
        } catch (Throwable th5) {
            th = th5;
            gZIPOutputStream = null;
        }
        AbstractC31194o7.m126793a(gZIPOutputStream);
        bArrM126768a = AbstractC31155l1.m126768a(byteArrayOutputStream.toByteArray(), bytes);
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        try {
            httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(new URL(str).openConnection());
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setReadTimeout(60000);
            httpURLConnection.setConnectTimeout(60000);
            httpURLConnection.addRequestProperty("Content-Type", "application/octet-stream");
            httpURLConnection.addRequestProperty("appkey", str2);
            httpURLConnection.setFixedLengthStreamingMode(bArrM126768a.length);
            httpURLConnection.setDoOutput(true);
            outputStream = httpURLConnection.getOutputStream();
            outputStream.write(bArrM126768a);
            responseCode = httpURLConnection.getResponseCode();
            inputStream = responseCode >= 400 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream();
        } catch (Throwable th6) {
            th = th6;
            outputStream = null;
            inputStream = null;
        }
        try {
            byteArrayOutputStream.reset();
            if (inputStream != null) {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i11 = inputStream.read(bArr);
                    if (i11 == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i11);
                }
            }
            AbstractC31194o7.m126793a(outputStream);
            httpURLConnection.disconnect();
            if (responseCode == 200) {
                byte[] bArrM126768a2 = AbstractC31155l1.m126768a(byteArrayOutputStream.toByteArray(), bytes);
                byteArrayOutputStream.reset();
                try {
                    GZIPInputStream gZIPInputStream2 = new GZIPInputStream(new ByteArrayInputStream(bArrM126768a2));
                    try {
                        byte[] bArr2 = new byte[1024];
                        while (true) {
                            int i12 = gZIPInputStream2.read(bArr2);
                            if (i12 == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr2, 0, i12);
                        }
                        AbstractC31194o7.m126793a(gZIPInputStream2);
                    } catch (Throwable th7) {
                        th = th7;
                        gZIPInputStream = gZIPInputStream2;
                        try {
                            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("unzip"), AbstractC31242t0.m126822a(th.getMessage()));
                            String string22 = byteArrayOutputStream.toString();
                            c31295x9 = C31295x9.f120368d;
                            if (c31295x9.f120369a) {
                            }
                            if (responseCode == 200) {
                            }
                        } finally {
                        }
                    }
                } catch (Throwable th8) {
                    th = th8;
                }
            }
            String string222 = byteArrayOutputStream.toString();
            c31295x9 = C31295x9.f120368d;
            if (c31295x9.f120369a) {
                c31295x9.mo2398i(AbstractC31242t0.m126821a("Net"), AbstractC31242t0.m126822a("req: ", str, "\n", string));
                c31295x9.mo2398i(AbstractC31242t0.m126821a("Net"), AbstractC31242t0.m126822a("resp:\n", string222, "\nconsume:", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime2)));
            }
            if (responseCode == 200) {
                return new JSONObject(string222);
            }
            throw new Exception("response code " + responseCode);
        } catch (Throwable th9) {
            th = th9;
            httpURLConnection2 = httpURLConnection;
            AbstractC31194o7.m126793a(outputStream);
            if (httpURLConnection2 != null) {
                try {
                    httpURLConnection2.disconnect();
                } catch (Throwable unused2) {
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x015a  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m126800a(int i11, C31119h9 c31119h9, String str) {
        char c11;
        char c12;
        char c13;
        String str2;
        int i12;
        URL url;
        int responseCode;
        int i13;
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String host = "unknown";
        try {
            c11 = 6;
            try {
                url = new URL(AbstractC31137j5.m126760a(i11, c31119h9, str));
                host = url.getHost();
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            c11 = 6;
        }
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(url.openConnection());
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setConnectTimeout(30000);
            httpURLConnection.setReadTimeout(30000);
            responseCode = httpURLConnection.getResponseCode();
            c12 = 5;
            if (responseCode < 400) {
                try {
                    AbstractC31194o7.m126793a(httpURLConnection.getInputStream());
                } catch (Throwable th4) {
                    th = th4;
                    str2 = "Net";
                    i12 = responseCode;
                    c13 = 4;
                    try {
                        Integer numValueOf = Integer.valueOf(i11);
                        String message = th.getMessage();
                        Long lValueOf = Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime);
                        Object[] objArr = new Object[7];
                        objArr[0] = "evt:";
                        objArr[1] = numValueOf;
                        objArr[2] = " host:" + host;
                        objArr[3] = " error:";
                        objArr[c13] = message;
                        objArr[c12] = " consume:";
                        objArr[c11] = lValueOf;
                        C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a(str2), AbstractC31242t0.m126822a(objArr));
                        if (i12 != 200) {
                        }
                        return false;
                    } finally {
                    }
                }
            } else {
                try {
                    AbstractC31194o7.m126793a(httpURLConnection.getErrorStream());
                } catch (Throwable th5) {
                    th = th5;
                    i13 = responseCode;
                    c13 = 4;
                    str2 = "Net";
                    i12 = i13;
                    Integer numValueOf2 = Integer.valueOf(i11);
                    String message2 = th.getMessage();
                    Long lValueOf2 = Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime);
                    Object[] objArr2 = new Object[7];
                    objArr2[0] = "evt:";
                    objArr2[1] = numValueOf2;
                    objArr2[2] = " host:" + host;
                    objArr2[3] = " error:";
                    objArr2[c13] = message2;
                    objArr2[c12] = " consume:";
                    objArr2[c11] = lValueOf2;
                    C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a(str2), AbstractC31242t0.m126822a(objArr2));
                    if (i12 != 200) {
                        C31132j0.m126755a().getClass();
                        AbstractC31172m7.m126776b(new RunnableC31133j1(c31119h9, i11, i12, host, null));
                    }
                    return false;
                }
            }
            try {
                httpURLConnection.disconnect();
            } catch (Throwable unused) {
            }
            c13 = 4;
            try {
            } catch (Throwable th6) {
                th = th6;
                str2 = "Net";
                i12 = responseCode;
                host = host;
                Integer numValueOf22 = Integer.valueOf(i11);
                String message22 = th.getMessage();
                Long lValueOf22 = Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime);
                Object[] objArr22 = new Object[7];
                objArr22[0] = "evt:";
                objArr22[1] = numValueOf22;
                objArr22[2] = " host:" + host;
                objArr22[3] = " error:";
                objArr22[c13] = message22;
                objArr22[c12] = " consume:";
                objArr22[c11] = lValueOf22;
                C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a(str2), AbstractC31242t0.m126822a(objArr22));
                if (i12 != 200) {
                }
                return false;
            }
        } catch (Throwable th7) {
            th = th7;
            c12 = 5;
            c13 = 4;
            str2 = "Net";
            i12 = -1;
            Integer numValueOf222 = Integer.valueOf(i11);
            String message222 = th.getMessage();
            Long lValueOf222 = Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime);
            Object[] objArr222 = new Object[7];
            objArr222[0] = "evt:";
            objArr222[1] = numValueOf222;
            objArr222[2] = " host:" + host;
            objArr222[3] = " error:";
            objArr222[c13] = message222;
            objArr222[c12] = " consume:";
            objArr222[c11] = lValueOf222;
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a(str2), AbstractC31242t0.m126822a(objArr222));
            if (i12 != 200) {
            }
            return false;
        }
        try {
            C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Net"), AbstractC31242t0.m126822a("evt:", Integer.valueOf(i11), " host:" + host, " code:", Integer.valueOf(responseCode), " consume:", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime)));
        } catch (Throwable th8) {
            th = th8;
            i13 = responseCode;
            str2 = "Net";
            i12 = i13;
            Integer numValueOf2222 = Integer.valueOf(i11);
            String message2222 = th.getMessage();
            Long lValueOf2222 = Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime);
            Object[] objArr2222 = new Object[7];
            objArr2222[0] = "evt:";
            objArr2222[1] = numValueOf2222;
            objArr2222[2] = " host:" + host;
            objArr2222[3] = " error:";
            objArr2222[c13] = message2222;
            objArr2222[c12] = " consume:";
            objArr2222[c11] = lValueOf2222;
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a(str2), AbstractC31242t0.m126822a(objArr2222));
            if (i12 != 200) {
            }
            return false;
        }
        if (responseCode == 200) {
            if (responseCode != 200) {
                C31132j0.m126755a().getClass();
                AbstractC31172m7.m126776b(new RunnableC31133j1(c31119h9, i11, responseCode, host, null));
            }
            return true;
        }
        if (responseCode != 200) {
            C31132j0.m126755a().getClass();
            AbstractC31172m7.m126776b(new RunnableC31133j1(c31119h9, i11, responseCode, host, null));
        }
        return false;
    }

    /* renamed from: a */
    public static Bitmap m126798a(Context context, String str) {
        HttpURLConnection httpURLConnection;
        InputStream inputStream;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Bitmap bitmap = null;
        try {
            httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(new URL(str).openConnection());
            try {
                httpURLConnection.setConnectTimeout(30000);
                httpURLConnection.setReadTimeout(30000);
                inputStream = httpURLConnection.getInputStream();
            } catch (Throwable th2) {
                th = th2;
                inputStream = null;
            }
        } catch (Throwable th3) {
            th = th3;
            httpURLConnection = null;
            inputStream = null;
        }
        try {
            Bitmap bitmapDecodeStream = NBSBitmapFactoryInstrumentation.decodeStream(inputStream);
            if (bitmapDecodeStream != null) {
                Point pointM126814a = AbstractC31231s0.m126814a(context);
                int iMin = Math.min(pointM126814a.x, pointM126814a.y);
                if (bitmapDecodeStream.getWidth() <= iMin || bitmapDecodeStream.getHeight() <= 0) {
                    bitmap = bitmapDecodeStream;
                } else {
                    Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeStream, iMin, (bitmapDecodeStream.getHeight() * iMin) / bitmapDecodeStream.getWidth(), true);
                    bitmapDecodeStream.recycle();
                    bitmap = bitmapCreateScaledBitmap;
                }
            }
            AbstractC31194o7.m126793a(inputStream);
            try {
                httpURLConnection.disconnect();
            } catch (Throwable unused) {
            }
            C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Net"), AbstractC31242t0.m126822a("image download consume:", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime)));
            return bitmap;
        } catch (Throwable th4) {
            th = th4;
            try {
                C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("Net"), AbstractC31242t0.m126822a("image download error:", th.getMessage()));
                AbstractC31194o7.m126793a(inputStream);
                if (httpURLConnection != null) {
                    try {
                        httpURLConnection.disconnect();
                    } catch (Throwable unused2) {
                    }
                }
                C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Net"), AbstractC31242t0.m126822a("image download consume:", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime)));
                return null;
            } catch (Throwable th5) {
                AbstractC31194o7.m126793a(inputStream);
                if (httpURLConnection != null) {
                    try {
                        httpURLConnection.disconnect();
                    } catch (Throwable unused3) {
                    }
                }
                C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Net"), AbstractC31242t0.m126822a("image download consume:", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime)));
                throw th5;
            }
        }
    }
}
