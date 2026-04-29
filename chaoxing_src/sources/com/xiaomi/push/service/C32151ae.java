package com.xiaomi.push.service;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C31897bb;
import com.xiaomi.push.C32217w;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.Arrays;
import java.util.Comparator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.xiaomi.push.service.ae */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32151ae {

    /* renamed from: a */
    private static long f123927a;

    /* renamed from: a */
    private static boolean f123928a;

    /* renamed from: b */
    private static long f123929b;

    /* renamed from: a */
    public static b m130746a(Context context, String str, boolean z11) {
        ByteArrayInputStream byteArrayInputStream = null;
        b bVar = new b(null, 0L);
        try {
            try {
                Bitmap bitmapM130751b = m130751b(context, str);
                if (bitmapM130751b != null) {
                    bVar.f123933a = bitmapM130751b;
                    C32217w.m131249a((Closeable) null);
                    return bVar;
                }
                a aVarM130745a = m130745a(str, z11);
                if (aVarM130745a == null) {
                    C32217w.m131249a((Closeable) null);
                    return bVar;
                }
                bVar.f123932a = aVarM130745a.f123930a;
                byte[] bArr = aVarM130745a.f123931a;
                if (bArr != null) {
                    if (z11) {
                        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArr);
                        try {
                            int iM130743a = m130743a(context, byteArrayInputStream2);
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inSampleSize = iM130743a;
                            bVar.f123933a = NBSBitmapFactoryInstrumentation.decodeByteArray(bArr, 0, bArr.length, options);
                            byteArrayInputStream = byteArrayInputStream2;
                        } catch (Exception e11) {
                            e = e11;
                            byteArrayInputStream = byteArrayInputStream2;
                            AbstractC31818b.m128231a(e);
                            C32217w.m131249a((Closeable) byteArrayInputStream);
                            return bVar;
                        } catch (Throwable th2) {
                            th = th2;
                            byteArrayInputStream = byteArrayInputStream2;
                            C32217w.m131249a((Closeable) byteArrayInputStream);
                            throw th;
                        }
                    } else {
                        bVar.f123933a = NBSBitmapFactoryInstrumentation.decodeByteArray(bArr, 0, bArr.length);
                    }
                }
                m130749a(context, aVarM130745a.f123931a, str);
                C32217w.m131249a((Closeable) byteArrayInputStream);
                return bVar;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e12) {
            e = e12;
        }
    }

    /* renamed from: b */
    private static synchronized Bitmap m130751b(Context context, String str) {
        Bitmap bitmap;
        File file;
        FileInputStream fileInputStream = null;
        Bitmap bitmapDecodeStream = null;
        try {
            file = new File(m130747a(context), C31897bb.m128760a(str));
        } catch (Throwable th2) {
            th = th2;
            bitmap = null;
        }
        if (!file.exists()) {
            return null;
        }
        if (System.currentTimeMillis() - file.lastModified() > 1209600000) {
            AbstractC31818b.m128227a("The pic cache has expired.");
            return null;
        }
        FileInputStream fileInputStream2 = new FileInputStream(file);
        try {
            bitmapDecodeStream = NBSBitmapFactoryInstrumentation.decodeStream(fileInputStream2);
            file.setLastModified(System.currentTimeMillis());
            C32217w.m131249a((Closeable) fileInputStream2);
        } catch (Throwable th3) {
            Bitmap bitmap2 = bitmapDecodeStream;
            fileInputStream = fileInputStream2;
            th = th3;
            bitmap = bitmap2;
            try {
                AbstractC31818b.m128241d("Load bmp from cache error: " + th);
                bitmapDecodeStream = bitmap;
                return bitmapDecodeStream;
            } finally {
                C32217w.m131249a((Closeable) fileInputStream);
            }
        }
        return bitmapDecodeStream;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.ae$a */
    public static class a {

        /* renamed from: a */
        int f123930a;

        /* renamed from: a */
        byte[] f123931a;

        public a(byte[] bArr, int i11) {
            this.f123931a = bArr;
            this.f123930a = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.ae$b */
    public static class b {

        /* renamed from: a */
        public long f123932a;

        /* renamed from: a */
        public Bitmap f123933a;

        public b(Bitmap bitmap, long j11) {
            this.f123933a = bitmap;
            this.f123932a = j11;
        }
    }

    /* renamed from: b */
    private static synchronized void m130752b(Context context) {
        File file;
        if (f123928a) {
            return;
        }
        f123927a = 0L;
        f123929b = 0L;
        try {
            file = new File(m130747a(context));
        } catch (Throwable th2) {
            try {
                AbstractC31818b.m128241d("Init pic cache error: " + th2);
                f123928a = true;
            } finally {
                f123928a = true;
                AbstractC31818b.m128236b("Init pic cache finish.");
            }
        }
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    f123927a += file2.length();
                    long j11 = f123929b;
                    if (j11 <= 0) {
                        f123929b = file2.lastModified();
                    } else {
                        f123929b = Math.min(j11, file2.lastModified());
                    }
                }
            }
            f123928a = true;
            AbstractC31818b.m128236b("Init pic cache finish.");
        }
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x00b0: MOVE (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:31:0x00b0 */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00eb A[PHI: r1
  0x00eb: PHI (r1v5 java.net.HttpURLConnection) = (r1v4 java.net.HttpURLConnection), (r1v6 java.net.HttpURLConnection) binds: [B:48:0x00e9, B:52:0x0107] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static a m130745a(String str, boolean z11) throws Throwable {
        HttpURLConnection httpURLConnection;
        InputStream inputStream;
        Closeable closeable;
        Closeable closeable2 = null;
        try {
            try {
                httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(new URL(str).openConnection());
            } catch (Throwable th2) {
                th = th2;
                closeable2 = closeable;
            }
            try {
                httpURLConnection.setConnectTimeout(8000);
                httpURLConnection.setReadTimeout(20000);
                httpURLConnection.setRequestProperty("User-agent", "Mozilla/5.0 (Linux; U;) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/71.0.3578.141 Mobile Safari/537.36 XiaoMi/MiuiBrowser");
                httpURLConnection.connect();
                int contentLength = httpURLConnection.getContentLength();
                if (z11 && contentLength > 102400) {
                    AbstractC31818b.m128227a("Bitmap size is too big, max size is 102400  contentLen size is " + contentLength + " from url " + C31897bb.m128761a(str, 3));
                } else {
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode != 200) {
                        AbstractC31818b.m128227a("Invalid Http Response Code " + responseCode + " received");
                    } else {
                        inputStream = httpURLConnection.getInputStream();
                        try {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            int i11 = z11 ? 102400 : 2048000;
                            byte[] bArr = new byte[1024];
                            while (i11 > 0) {
                                int i12 = inputStream.read(bArr, 0, 1024);
                                if (i12 == -1) {
                                    break;
                                }
                                i11 -= i12;
                                byteArrayOutputStream.write(bArr, 0, i12);
                            }
                            if (i11 <= 0) {
                                AbstractC31818b.m128227a("length 102400 exhausted.");
                                a aVar = new a(null, 102400);
                                C32217w.m131249a((Closeable) inputStream);
                                httpURLConnection.disconnect();
                                return aVar;
                            }
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            a aVar2 = new a(byteArray, byteArray.length);
                            C32217w.m131249a((Closeable) inputStream);
                            httpURLConnection.disconnect();
                            return aVar2;
                        } catch (SocketTimeoutException unused) {
                            AbstractC31818b.m128241d("Connect timeout to " + str);
                            C32217w.m131249a((Closeable) inputStream);
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            return null;
                        } catch (IOException e11) {
                            e = e11;
                            AbstractC31818b.m128231a(e);
                            C32217w.m131249a((Closeable) inputStream);
                            if (httpURLConnection != null) {
                            }
                            return null;
                        }
                    }
                }
                C32217w.m131249a((Closeable) null);
                httpURLConnection.disconnect();
                return null;
            } catch (SocketTimeoutException unused2) {
                inputStream = null;
            } catch (IOException e12) {
                e = e12;
                inputStream = null;
            } catch (Throwable th3) {
                th = th3;
                C32217w.m131249a(closeable2);
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                throw th;
            }
        } catch (SocketTimeoutException unused3) {
            httpURLConnection = null;
            inputStream = null;
        } catch (IOException e13) {
            e = e13;
            httpURLConnection = null;
            inputStream = null;
        } catch (Throwable th4) {
            th = th4;
            httpURLConnection = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* renamed from: a */
    public static Bitmap m130744a(Context context, String str) {
        InputStream inputStreamOpenInputStream;
        InputStream inputStreamOpenInputStream2;
        Uri uri = Uri.parse(str);
        ?? r02 = 0;
        r02 = 0;
        try {
            try {
                inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            } catch (Throwable th2) {
                th = th2;
                r02 = context;
            }
            try {
                int iM130743a = m130743a(context, inputStreamOpenInputStream);
                inputStreamOpenInputStream2 = context.getContentResolver().openInputStream(uri);
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inSampleSize = iM130743a;
                    Bitmap bitmapDecodeStream = NBSBitmapFactoryInstrumentation.decodeStream(inputStreamOpenInputStream2, null, options);
                    C32217w.m131249a((Closeable) inputStreamOpenInputStream2);
                    C32217w.m131249a((Closeable) inputStreamOpenInputStream);
                    return bitmapDecodeStream;
                } catch (IOException e11) {
                    e = e11;
                    AbstractC31818b.m128231a(e);
                    C32217w.m131249a((Closeable) inputStreamOpenInputStream2);
                    C32217w.m131249a((Closeable) inputStreamOpenInputStream);
                    return null;
                }
            } catch (IOException e12) {
                e = e12;
                inputStreamOpenInputStream2 = null;
            } catch (Throwable th3) {
                th = th3;
                C32217w.m131249a((Closeable) r02);
                C32217w.m131249a((Closeable) inputStreamOpenInputStream);
                throw th;
            }
        } catch (IOException e13) {
            e = e13;
            inputStreamOpenInputStream2 = null;
            inputStreamOpenInputStream = null;
        } catch (Throwable th4) {
            th = th4;
            inputStreamOpenInputStream = null;
        }
    }

    /* renamed from: a */
    private static int m130743a(Context context, InputStream inputStream) {
        int i11;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        NBSBitmapFactoryInstrumentation.decodeStream(inputStream, null, options);
        if (options.outWidth != -1 && options.outHeight != -1) {
            int iRound = Math.round((context.getResources().getDisplayMetrics().densityDpi / 160.0f) * 48.0f);
            int i12 = options.outWidth;
            if (i12 <= iRound || (i11 = options.outHeight) <= iRound) {
                return 1;
            }
            return Math.min(i12 / iRound, i11 / iRound);
        }
        AbstractC31818b.m128227a("decode dimension failed for bitmap.");
        return 1;
    }

    /* renamed from: a */
    private static void m130749a(Context context, byte[] bArr, String str) throws Throwable {
        FileOutputStream fileOutputStream;
        File file;
        BufferedOutputStream bufferedOutputStream;
        if (bArr == null) {
            AbstractC31818b.m128227a("cannot save small icon cause bitmap is null");
            return;
        }
        m130748a(context);
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            File file2 = new File(m130747a(context));
            if (!file2.exists()) {
                file2.mkdirs();
            }
            file = new File(file2, C31897bb.m128760a(str));
            if (!file.exists()) {
                file.createNewFile();
            }
            fileOutputStream = new FileOutputStream(file);
            try {
                try {
                    bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                } catch (Exception e11) {
                    e = e11;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e12) {
            e = e12;
            fileOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
        try {
            bufferedOutputStream.write(bArr);
            bufferedOutputStream.flush();
            f123927a += file.length();
            long j11 = f123929b;
            if (j11 <= 0) {
                f123929b = file.lastModified();
            } else {
                f123929b = Math.min(j11, file.lastModified());
            }
            C32217w.m131249a(bufferedOutputStream);
            C32217w.m131249a(fileOutputStream);
        } catch (Exception e13) {
            e = e13;
            bufferedOutputStream2 = bufferedOutputStream;
            AbstractC31818b.m128241d("Save pic error: " + e);
            C32217w.m131249a(bufferedOutputStream2);
            C32217w.m131249a(fileOutputStream);
        } catch (Throwable th4) {
            th = th4;
            bufferedOutputStream2 = bufferedOutputStream;
            C32217w.m131249a(bufferedOutputStream2);
            C32217w.m131249a(fileOutputStream);
            throw th;
        }
    }

    /* renamed from: a */
    private static synchronized void m130748a(Context context) {
        File file;
        long jLastModified;
        m130752b(context);
        if (f123927a >= 62914560 || System.currentTimeMillis() - f123929b >= 1209600000) {
            try {
                file = new File(m130747a(context));
            } catch (Throwable th2) {
                AbstractC31818b.m128241d("Clear pic cache error: " + th2);
            }
            if (!file.exists()) {
                AbstractC31818b.m128227a("The pic cache dir do not exists.");
                return;
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                m130750a(fileArrListFiles);
                long length = f123927a;
                int length2 = fileArrListFiles.length - 1;
                while (true) {
                    if (length2 < 0) {
                        jLastModified = 0;
                        break;
                    }
                    File file2 = fileArrListFiles[length2];
                    if (file2 != null) {
                        if (length <= 31457280 && System.currentTimeMillis() - file2.lastModified() <= 864000000) {
                            jLastModified = file2.lastModified();
                            break;
                        }
                        length -= file2.length();
                        file2.delete();
                    }
                    length2--;
                }
                f123927a = Math.max(length, 0L);
                f123929b = jLastModified;
            } else {
                AbstractC31818b.m128227a("The pic cache file list is null.");
            }
        }
    }

    /* renamed from: a */
    private static void m130750a(File[] fileArr) {
        if (fileArr != null) {
            try {
                if (fileArr.length > 1) {
                    Arrays.sort(fileArr, new Comparator<File>() { // from class: com.xiaomi.push.service.ae.1
                        @Override // java.util.Comparator
                        /* renamed from: a, reason: merged with bridge method [inline-methods] */
                        public int compare(File file, File file2) {
                            if (file == file2) {
                                return 0;
                            }
                            if (file == null) {
                                return 1;
                            }
                            if (file2 == null) {
                                return -1;
                            }
                            long jLastModified = file.lastModified() - file2.lastModified();
                            if (jLastModified == 0) {
                                return 0;
                            }
                            return jLastModified < 0 ? 1 : -1;
                        }
                    });
                }
            } catch (Throwable th2) {
                AbstractC31818b.m128241d("Sort pic cache error: " + th2);
            }
        }
    }

    /* renamed from: a */
    private static String m130747a(Context context) {
        return context.getCacheDir().getPath() + File.separator + "mipush_icon";
    }
}
