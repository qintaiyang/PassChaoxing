package com.iflytek.idata.extension;

import android.text.TextUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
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
import org.json.JSONObject;
import p1003v.C40594b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class z235z extends Thread {

    /* renamed from: a */
    private int f106096a = 20000;

    /* renamed from: b */
    private z895z f106097b = null;

    /* renamed from: c */
    private volatile boolean f106098c = false;

    /* renamed from: d */
    private URL f106099d = null;

    /* renamed from: e */
    private ArrayList<byte[]> f106100e = new ArrayList<>();

    /* renamed from: f */
    private Object f106101f = null;

    /* renamed from: g */
    private int f106102g = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface z895z {
        /* renamed from: a */
        void mo113343a(z235z z235zVar, byte[] bArr);

        /* renamed from: a */
        void mo113344a(Exception exc);
    }

    /* renamed from: c */
    private int m113335c() {
        int length = 0;
        for (int i11 = 0; i11 < this.f106100e.size(); i11++) {
            length += this.f106100e.get(i11).length;
        }
        return length;
    }

    /* renamed from: a */
    public void m113337a(int i11) {
        this.f106102g = i11;
    }

    /* renamed from: b */
    public void m113341b(int i11) {
        this.f106096a = i11;
    }

    /* renamed from: a */
    public void m113339a(String str, String str2, byte[] bArr) {
        this.f106100e.clear();
        m113340a(bArr);
        try {
            this.f106099d = m113329a(str, str2);
        } catch (MalformedURLException e11) {
            C40594b.m165178c("Collector", "url error:" + e11);
        }
    }

    /* renamed from: b */
    public void m113342b(z895z z895zVar) {
        this.f106097b = z895zVar;
        start();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws Throwable {
        if (this.f106102g == 1) {
            m113336a();
        } else {
            m113333b();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0072 A[Catch: Exception -> 0x0075, TRY_LEAVE, TryCatch #4 {Exception -> 0x0075, blocks: (B:26:0x006d, B:28:0x0072), top: B:35:0x006d }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m113333b() throws Throwable {
        HttpURLConnection httpURLConnection;
        InputStream inputStream = null;
        Object[] objArr = 0;
        InputStream inputStream2 = null;
        Object[] objArr2 = 0;
        try {
            try {
                try {
                    httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(this.f106099d.openConnection());
                    try {
                        httpURLConnection.setConnectTimeout(this.f106096a);
                        httpURLConnection.setReadTimeout(this.f106096a);
                        httpURLConnection.setRequestMethod("GET");
                        int responseCode = httpURLConnection.getResponseCode();
                        if (200 == responseCode) {
                            inputStream2 = httpURLConnection.getInputStream();
                            m113334b(m113332a(inputStream2));
                        } else {
                            m113330a(new Exception("HttpRequest Failed: " + responseCode));
                        }
                        if (inputStream2 != null) {
                            inputStream2.close();
                        }
                    } catch (Exception e11) {
                        e = e11;
                        e.printStackTrace();
                        m113330a(e);
                        if (0 != 0) {
                            (objArr2 == true ? 1 : 0).close();
                        }
                        if (httpURLConnection == null) {
                            return;
                        }
                        httpURLConnection.disconnect();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (0 != 0) {
                        try {
                            inputStream.close();
                        } catch (Exception unused) {
                            throw th;
                        }
                    }
                    if (0 != 0) {
                        (objArr == true ? 1 : 0).disconnect();
                    }
                    throw th;
                }
            } catch (Exception e12) {
                e = e12;
                httpURLConnection = null;
            } catch (Throwable th3) {
                th = th3;
                if (0 != 0) {
                }
                if (0 != 0) {
                }
                throw th;
            }
            httpURLConnection.disconnect();
        } catch (Exception unused2) {
        }
    }

    /* renamed from: a */
    public void m113338a(z895z z895zVar) {
        this.f106097b = z895zVar;
    }

    /* renamed from: a */
    public static URL m113329a(String str, String str2) throws MalformedURLException {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (!str.endsWith("?")) {
                str = str + "?";
            }
            str = str + str2;
        }
        C40594b.m165176a("Collector", "url:" + str);
        return new URL(str);
    }

    /* renamed from: a */
    private byte[] m113332a(InputStream inputStream) throws IOException {
        int i11;
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1024);
        byte[] bArr = new byte[1024];
        while (!this.f106098c && (i11 = bufferedInputStream.read(bArr, 0, 1024)) != -1) {
            byteArrayOutputStream.write(bArr, 0, i11);
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: a */
    public void m113340a(byte[] bArr) {
        if (bArr != null) {
            this.f106100e.add(bArr);
        }
    }

    /* renamed from: a */
    private void m113330a(Exception exc) {
        if (this.f106097b == null || this.f106098c) {
            return;
        }
        this.f106097b.mo113344a(exc);
    }

    /* renamed from: b */
    private void m113334b(byte[] bArr) {
        if (this.f106097b == null || this.f106098c) {
            return;
        }
        this.f106097b.mo113343a(this, bArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public void m113336a() throws Throwable {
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
                httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(this.f106099d.openConnection());
                try {
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.setUseCaches(false);
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setConnectTimeout(this.f106096a);
                    httpURLConnection.setReadTimeout(this.f106096a);
                    httpURLConnection.setRequestProperty("Content-length", "" + m113335c());
                    httpURLConnection.setRequestProperty("Connection", HTTP.CONN_KEEP_ALIVE);
                    httpURLConnection.setRequestProperty("Charset", "utf-8");
                    httpURLConnection.setRequestProperty("Content-Type", "application/x-gzip");
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    Iterator<byte[]> it = this.f106100e.iterator();
                    while (it.hasNext()) {
                        outputStream.write(it.next());
                    }
                    outputStream.flush();
                    outputStream.close();
                    int responseCode = httpURLConnection.getResponseCode();
                    if (200 == responseCode) {
                        inputStream2 = httpURLConnection.getInputStream();
                        m113334b(m113332a(inputStream2));
                    } else {
                        m113330a(new Exception("Http Request Failed: " + responseCode));
                    }
                    if (inputStream2 != null) {
                        inputStream2.close();
                    }
                } catch (Exception e11) {
                    e = e11;
                    m113330a(e);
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
    public static boolean m113331a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has(HiAnalyticsConstant.Direction.RESPONSE)) {
                return jSONObject.getJSONObject(HiAnalyticsConstant.Direction.RESPONSE).getInt("code") != 0;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }
}
