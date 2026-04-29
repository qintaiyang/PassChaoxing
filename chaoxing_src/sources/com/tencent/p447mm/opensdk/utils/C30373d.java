package com.tencent.p447mm.opensdk.utils;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.tencent.mm.opensdk.utils.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C30373d {

    /* renamed from: D */
    public static Context f115600D;

    /* renamed from: com.tencent.mm.opensdk.utils.d$a */
    public static class a {

        /* renamed from: E */
        public static ThreadPoolExecutor f115601E;

        static {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 9, 30L, TimeUnit.SECONDS, new LinkedBlockingDeque());
            f115601E = threadPoolExecutor;
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        }
    }

    /* renamed from: a */
    private static int m122987a(ContentResolver contentResolver, Uri uri) throws IOException {
        Log.m122980i("MicroMsg.SDK.Util", "getFileSize with content url");
        if (contentResolver == null || uri == null) {
            Log.m122982w("MicroMsg.SDK.Util", "getFileSize fail, resolver or uri is null");
            return 0;
        }
        InputStream inputStream = null;
        try {
            try {
                InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                if (inputStreamOpenInputStream == null) {
                    if (inputStreamOpenInputStream != null) {
                        try {
                            inputStreamOpenInputStream.close();
                        } catch (IOException e11) {
                            Log.m122979e("MicroMsg.SDK.Util", "getFileSize exception: " + e11.getMessage());
                        }
                    }
                    return 0;
                }
                int iAvailable = inputStreamOpenInputStream.available();
                try {
                    inputStreamOpenInputStream.close();
                    return iAvailable;
                } catch (IOException e12) {
                    Log.m122979e("MicroMsg.SDK.Util", "getFileSize exception: " + e12.getMessage());
                    return iAvailable;
                }
            } catch (Throwable th2) {
                if (0 != 0) {
                    try {
                        inputStream.close();
                    } catch (IOException e13) {
                        Log.m122979e("MicroMsg.SDK.Util", "getFileSize exception: " + e13.getMessage());
                    }
                }
                throw th2;
            }
        } catch (Exception e14) {
            Log.m122982w("MicroMsg.SDK.Util", "getFileSize fail, " + e14.getMessage());
            if (0 != 0) {
                try {
                    inputStream.close();
                } catch (IOException e15) {
                    Log.m122979e("MicroMsg.SDK.Util", "getFileSize exception: " + e15.getMessage());
                }
            }
            return 0;
        }
    }

    /* renamed from: b */
    public static ThreadPoolExecutor m122989b() {
        return a.f115601E;
    }

    /* renamed from: c */
    public static int m122992c(String str) {
        if (str != null) {
            try {
                if (str.length() > 0) {
                    return Integer.parseInt(str);
                }
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    public static int getFileSize(String str) {
        if (str == null || str.length() == 0) {
            return 0;
        }
        File file = new File(str);
        if (file.exists()) {
            return (int) file.length();
        }
        if (f115600D != null && str.startsWith("content")) {
            try {
                return m122987a(f115600D.getContentResolver(), Uri.parse(str));
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    /* renamed from: a */
    public static boolean m122988a(int i11) {
        return i11 == 36 || i11 == 46;
    }

    /* renamed from: b */
    public static boolean m122990b(int i11) {
        return i11 == 101;
    }

    /* renamed from: b */
    public static boolean m122991b(String str) {
        return str == null || str.length() <= 0;
    }
}
