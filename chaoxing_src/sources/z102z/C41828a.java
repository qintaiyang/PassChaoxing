package z102z;

import android.text.TextUtils;
import android.util.Base64;
import com.iflytek.cloud.ErrorCode;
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
import org.apache.http.protocol.HTTP;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: z102z.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C41828a extends Thread {

    /* renamed from: f */
    private String f151827f;

    /* renamed from: a */
    private int f151822a = 20000;

    /* renamed from: b */
    private a f151823b = null;

    /* renamed from: c */
    private volatile boolean f151824c = false;

    /* renamed from: d */
    private URL f151825d = null;

    /* renamed from: e */
    private ArrayList<byte[]> f151826e = new ArrayList<>();

    /* renamed from: g */
    private Object f151828g = null;

    /* renamed from: h */
    private int f151829h = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z102z.a$a */
    public interface a {
        /* renamed from: a */
        void mo113266a(C41828a c41828a, byte[] bArr);

        void onError(SpeechError speechError);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    private void m169142c() throws Throwable {
        HttpURLConnection httpURLConnection;
        InputStream inputStream = null;
        Object[] objArr = 0;
        InputStream inputStream2 = null;
        Object[] objArr2 = 0;
        try {
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            try {
                DebugLog.LogD("Start connect server");
                httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(this.f151825d.openConnection());
                try {
                    httpURLConnection.setConnectTimeout(this.f151822a);
                    httpURLConnection.setReadTimeout(this.f151822a);
                    httpURLConnection.setRequestMethod("GET");
                    int responseCode = httpURLConnection.getResponseCode();
                    DebugLog.LogD("responseCode = " + responseCode);
                    if (200 == responseCode) {
                        inputStream2 = httpURLConnection.getInputStream();
                        m169141b(m169139a(inputStream2));
                    } else {
                        DebugLog.LogD("MscHttpRequest connect error:" + responseCode);
                        m169138a(new SpeechError(Math.abs(responseCode) + ErrorCode.MSP_ERROR_HTTP_BASE));
                    }
                    if (inputStream2 != null) {
                        inputStream2.close();
                    }
                } catch (Exception e11) {
                    e = e11;
                    DebugLog.LogE(e);
                    DebugLog.LogD("MscHttpRequest error:" + e.toString());
                    m169138a(new SpeechError(20003));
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
        } catch (Exception e12) {
            e = e12;
            httpURLConnection = null;
        } catch (Throwable th3) {
            th = th3;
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
    public void m169144a(int i11) {
        this.f151829h = i11;
    }

    /* renamed from: b */
    public void m169149b(int i11) {
        this.f151822a = i11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public void m169150d() throws Throwable {
        HttpURLConnection httpURLConnection;
        InputStream inputStream = null;
        Object[] objArr = 0;
        InputStream inputStream2 = null;
        Object[] objArr2 = 0;
        try {
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            try {
                DebugLog.LogD("MscHttpRequest start Post");
                httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(this.f151825d.openConnection());
                try {
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.setUseCaches(false);
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setConnectTimeout(this.f151822a);
                    httpURLConnection.setReadTimeout(this.f151822a);
                    httpURLConnection.setRequestProperty("Content-length", "" + m169140b());
                    httpURLConnection.setRequestProperty("Connection", HTTP.CONN_KEEP_ALIVE);
                    httpURLConnection.setRequestProperty("Charset", "utf-8");
                    httpURLConnection.setRequestProperty("Content-Type", "application/x-gzip");
                    if (!TextUtils.isEmpty(this.f151827f)) {
                        httpURLConnection.setRequestProperty("X-Par", Base64.encodeToString(this.f151827f.getBytes(), 2));
                    }
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    Iterator<byte[]> it = this.f151826e.iterator();
                    while (it.hasNext()) {
                        outputStream.write(it.next());
                    }
                    outputStream.flush();
                    outputStream.close();
                    int responseCode = httpURLConnection.getResponseCode();
                    if (200 == responseCode) {
                        inputStream2 = httpURLConnection.getInputStream();
                        m169141b(m169139a(inputStream2));
                    } else {
                        DebugLog.LogD("Http Request Failed." + responseCode);
                        m169138a(new SpeechError(responseCode + ErrorCode.MSP_ERROR_HTTP_BASE));
                    }
                    if (inputStream2 != null) {
                        inputStream2.close();
                    }
                } catch (Exception e11) {
                    e = e11;
                    m169138a(new SpeechError(20003));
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
        } catch (Exception e12) {
            e = e12;
            httpURLConnection = null;
        } catch (Throwable th3) {
            th = th3;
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
    private void m169141b(byte[] bArr) {
        if (this.f151823b == null || this.f151824c) {
            return;
        }
        this.f151823b.mo113266a(this, bArr);
    }

    /* renamed from: a */
    public void m169145a(String str, String str2, byte[] bArr) {
        this.f151826e.clear();
        m169148a(bArr);
        try {
            this.f151825d = m169137a(str, str2);
        } catch (MalformedURLException e11) {
            DebugLog.LogE(e11);
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws Throwable {
        if (this.f151829h == 1) {
            m169150d();
        } else {
            m169142c();
        }
    }

    /* renamed from: b */
    private int m169140b() {
        int length = 0;
        for (int i11 = 0; i11 < this.f151826e.size(); i11++) {
            length += this.f151826e.get(i11).length;
        }
        return length;
    }

    /* renamed from: a */
    public void m169146a(String str, String str2, byte[] bArr, String str3) {
        this.f151827f = str3;
        m169145a(str, str2, bArr);
    }

    /* renamed from: a */
    public void m169147a(a aVar) {
        this.f151823b = aVar;
        start();
    }

    /* renamed from: a */
    public static URL m169137a(String str, String str2) throws MalformedURLException {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (!str.endsWith("?")) {
                str = str + "?";
            }
            str = str + str2;
        }
        return new URL(str);
    }

    /* renamed from: a */
    public void m169143a() {
        this.f151824c = true;
    }

    /* renamed from: a */
    private byte[] m169139a(InputStream inputStream) throws IOException {
        int i11;
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (!this.f151824c && (i11 = bufferedInputStream.read(bArr, 0, 1024)) != -1) {
            byteArrayOutputStream.write(bArr, 0, i11);
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: a */
    public void m169148a(byte[] bArr) {
        if (bArr != null) {
            this.f151826e.add(bArr);
        }
    }

    /* renamed from: a */
    private void m169138a(SpeechError speechError) {
        if (this.f151823b == null || this.f151824c) {
            return;
        }
        this.f151823b.onError(speechError);
    }
}
