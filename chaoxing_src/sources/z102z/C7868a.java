package z102z;

import android.text.TextUtils;
import android.util.Base64;
import anet.channel.request.Request;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: z102z.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7868a extends Thread {

    /* renamed from: f */
    private String f24553f;

    /* renamed from: a */
    private int f24548a = 20000;

    /* renamed from: b */
    private a f24549b = null;

    /* renamed from: c */
    private volatile boolean f24550c = false;

    /* renamed from: d */
    private URL f24551d = null;

    /* renamed from: e */
    private ArrayList<byte[]> f24552e = new ArrayList<>();

    /* renamed from: g */
    private Object f24554g = null;

    /* renamed from: h */
    private int f24555h = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z102z.a$a */
    public interface a {
        /* renamed from: a */
        void mo25543a(C7868a c7868a, byte[] bArr);

        void onError(SpeechError speechError);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    private void m25954c() throws Throwable {
        HttpURLConnection httpURLConnection;
        InputStream inputStream = null;
        Object[] objArr = 0;
        InputStream inputStream2 = null;
        Object[] objArr2 = 0;
        try {
        } catch (Throwable th) {
            th = th;
        }
        try {
            try {
                DebugLog.LogD("Start connect server");
                httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(this.f24551d.openConnection());
                try {
                    httpURLConnection.setConnectTimeout(this.f24548a);
                    httpURLConnection.setReadTimeout(this.f24548a);
                    httpURLConnection.setRequestMethod(Request.Method.GET);
                    int responseCode = httpURLConnection.getResponseCode();
                    DebugLog.LogD("responseCode = " + responseCode);
                    if (200 == responseCode) {
                        inputStream2 = httpURLConnection.getInputStream();
                        m25953b(m25951a(inputStream2));
                    } else {
                        DebugLog.LogD("MscHttpRequest connect error:" + responseCode);
                        m25950a(new SpeechError(Math.abs(responseCode) + 12000));
                    }
                    if (inputStream2 != null) {
                        inputStream2.close();
                    }
                } catch (Exception e10) {
                    e = e10;
                    DebugLog.LogE(e);
                    DebugLog.LogD("MscHttpRequest error:" + e.toString());
                    m25950a(new SpeechError(IjkMediaPlayer.FFP_PROP_INT64_VIDEO_DECODER));
                    if (0 != 0) {
                        (objArr2 == true ? 1 : 0).close();
                    }
                    if (httpURLConnection == null) {
                        return;
                    }
                    httpURLConnection.disconnect();
                }
            } catch (Exception unused) {
                return;
            }
        } catch (Exception e11) {
            e = e11;
            httpURLConnection = null;
        } catch (Throwable th2) {
            th = th2;
            if (0 != 0) {
                try {
                    inputStream.close();
                } catch (Exception unused2) {
                    throw th;
                }
            }
            if (0 != 0) {
                (objArr == true ? 1 : 0).disconnect();
            }
            throw th;
        }
        httpURLConnection.disconnect();
    }

    /* renamed from: a */
    public void m25956a(int i9) {
        this.f24555h = i9;
    }

    /* renamed from: b */
    public void m25961b(int i9) {
        this.f24548a = i9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public void m25962d() throws Throwable {
        HttpURLConnection httpURLConnection;
        InputStream inputStream = null;
        Object[] objArr = 0;
        InputStream inputStream2 = null;
        Object[] objArr2 = 0;
        try {
        } catch (Throwable th) {
            th = th;
        }
        try {
            try {
                DebugLog.LogD("MscHttpRequest start Post");
                httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(this.f24551d.openConnection());
                try {
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.setUseCaches(false);
                    httpURLConnection.setRequestMethod(Request.Method.POST);
                    httpURLConnection.setConnectTimeout(this.f24548a);
                    httpURLConnection.setReadTimeout(this.f24548a);
                    httpURLConnection.setRequestProperty("Content-length", "" + m25952b());
                    httpURLConnection.setRequestProperty("Connection", "Keep-Alive");
                    httpURLConnection.setRequestProperty("Charset", "utf-8");
                    httpURLConnection.setRequestProperty("Content-Type", "application/x-gzip");
                    if (!TextUtils.isEmpty(this.f24553f)) {
                        httpURLConnection.setRequestProperty("X-Par", Base64.encodeToString(this.f24553f.getBytes(), 2));
                    }
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    Iterator<byte[]> it = this.f24552e.iterator();
                    while (it.hasNext()) {
                        outputStream.write(it.next());
                    }
                    outputStream.flush();
                    outputStream.close();
                    int responseCode = httpURLConnection.getResponseCode();
                    if (200 == responseCode) {
                        inputStream2 = httpURLConnection.getInputStream();
                        m25953b(m25951a(inputStream2));
                    } else {
                        DebugLog.LogD("Http Request Failed." + responseCode);
                        m25950a(new SpeechError(responseCode + 12000));
                    }
                    if (inputStream2 != null) {
                        inputStream2.close();
                    }
                } catch (Exception e10) {
                    e = e10;
                    m25950a(new SpeechError(IjkMediaPlayer.FFP_PROP_INT64_VIDEO_DECODER));
                    DebugLog.LogD("MscHttpRequest error:" + e.toString());
                    if (0 != 0) {
                        (objArr2 == true ? 1 : 0).close();
                    }
                    if (httpURLConnection == null) {
                        return;
                    }
                    httpURLConnection.disconnect();
                }
            } catch (Exception unused) {
                return;
            }
        } catch (Exception e11) {
            e = e11;
            httpURLConnection = null;
        } catch (Throwable th2) {
            th = th2;
            if (0 != 0) {
                try {
                    inputStream.close();
                } catch (Exception unused2) {
                    throw th;
                }
            }
            if (0 != 0) {
                (objArr == true ? 1 : 0).disconnect();
            }
            throw th;
        }
        httpURLConnection.disconnect();
    }

    /* renamed from: b */
    private void m25953b(byte[] bArr) {
        if (this.f24549b == null || this.f24550c) {
            return;
        }
        this.f24549b.mo25543a(this, bArr);
    }

    /* renamed from: a */
    public void m25957a(String str, String str2, byte[] bArr) {
        this.f24552e.clear();
        m25960a(bArr);
        try {
            this.f24551d = m25949a(str, str2);
        } catch (MalformedURLException e10) {
            DebugLog.LogE(e10);
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws Throwable {
        if (this.f24555h == 1) {
            m25962d();
        } else {
            m25954c();
        }
    }

    /* renamed from: b */
    private int m25952b() {
        int length = 0;
        for (int i9 = 0; i9 < this.f24552e.size(); i9++) {
            length += this.f24552e.get(i9).length;
        }
        return length;
    }

    /* renamed from: a */
    public void m25958a(String str, String str2, byte[] bArr, String str3) {
        this.f24553f = str3;
        m25957a(str, str2, bArr);
    }

    /* renamed from: a */
    public void m25959a(a aVar) {
        this.f24549b = aVar;
        start();
    }

    /* renamed from: a */
    public static URL m25949a(String str, String str2) throws MalformedURLException {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (!str.endsWith("?")) {
                str = str + "?";
            }
            str = str + str2;
        }
        return new URL(str);
    }

    /* renamed from: a */
    public void m25955a() {
        this.f24550c = true;
    }

    /* renamed from: a */
    private byte[] m25951a(InputStream inputStream) throws IOException {
        int i9;
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (!this.f24550c && (i9 = bufferedInputStream.read(bArr, 0, 1024)) != -1) {
            byteArrayOutputStream.write(bArr, 0, i9);
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: a */
    public void m25960a(byte[] bArr) {
        if (bArr != null) {
            this.f24552e.add(bArr);
        }
    }

    /* renamed from: a */
    private void m25950a(SpeechError speechError) {
        if (this.f24549b == null || this.f24550c) {
            return;
        }
        this.f24549b.onError(speechError);
    }
}
