package com.networkbench.agent.impl.plugin.p422g.p423a;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.plugin.g.a.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29613g {

    /* renamed from: a */
    private static final int f111852a = 65536;

    /* renamed from: a */
    public static String m119120a(String str) throws IOException {
        byte[] bArrM119123b = m119123b(str);
        if (bArrM119123b == null) {
            return null;
        }
        return new String(bArrM119123b);
    }

    /* renamed from: b */
    public static byte[] m119123b(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setConnectTimeout(10000);
        httpURLConnection.setReadTimeout(20000);
        if (httpURLConnection.getResponseCode() != 200) {
            return null;
        }
        int contentLength = httpURLConnection.getContentLength();
        if (contentLength < 0) {
            contentLength = 65536;
        }
        if (contentLength > 65536) {
            return null;
        }
        InputStream inputStream = httpURLConnection.getInputStream();
        byte[] bArr = new byte[65536];
        int i11 = inputStream.read(bArr);
        inputStream.close();
        if (i11 <= 0) {
            return null;
        }
        if (i11 >= 65536) {
            return bArr;
        }
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, 0, bArr2, 0, i11);
        return bArr2;
    }

    /* renamed from: a */
    public static void m119121a(Runnable runnable) {
        new Handler(Looper.getMainLooper()).post(runnable);
    }

    /* renamed from: b */
    public static void m119122b(Runnable runnable) {
        AsyncTask.execute(runnable);
    }
}
