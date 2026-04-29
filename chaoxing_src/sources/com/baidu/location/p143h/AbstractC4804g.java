package com.baidu.location.p143h;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.location.p135b.C4675c;
import com.baidu.location.p135b.C4692q;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;
import org.apache.http.HttpHeaders;

/* renamed from: com.baidu.location.h.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC4804g {

    /* renamed from: dN */
    public String f11765dN = null;

    /* renamed from: dO */
    public int f11766dO = 1;

    /* renamed from: dP */
    public String f11767dP = null;

    /* renamed from: dQ */
    public byte[] f11768dQ = null;

    /* renamed from: dR */
    public Map<String, Object> f11769dR = null;

    /* renamed from: dS */
    public String f11770dS = null;

    /* renamed from: dT */
    public byte[] f11771dT = null;

    /* renamed from: dU */
    public byte[] f11772dU = null;

    /* renamed from: dV */
    public String f11773dV = null;

    /* renamed from: dW */
    public boolean f11774dW = false;

    /* renamed from: dX */
    public String f11775dX = null;

    /* renamed from: dY */
    public long f11776dY = 0;

    /* renamed from: dM */
    public static int f11763dM = C4793a.f11663f;

    /* renamed from: a */
    private static String f11761a = "10.0.0.172";

    /* renamed from: b */
    private static int f11762b = 80;

    /* renamed from: dZ */
    protected static int f11764dZ = 0;

    /* renamed from: com.baidu.location.h.g$a */
    public static class a implements HostnameVerifier {

        /* renamed from: a */
        private URL f11796a;

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return this.f11796a.getHost().equals(str);
        }

        public a(URL url) {
            this.f11796a = url;
        }
    }

    /* renamed from: a */
    public abstract void mo12653a(boolean z11);

    /* renamed from: b */
    public abstract void mo12654b();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13857a(String str) {
        C4692q c4692qM13112a;
        String str2;
        mo12654b();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f11775dX != null) {
            c4692qM13112a = C4692q.m13112a();
            str2 = this.f11775dX;
        } else {
            c4692qM13112a = C4692q.m13112a();
            str2 = null;
        }
        c4692qM13112a.m13116a(str2);
        C4692q.m13112a().m13117a(this.f11769dR, str, new C4692q.a() { // from class: com.baidu.location.h.g.2
            @Override // com.baidu.location.p135b.C4692q.a
            /* renamed from: a */
            public void mo13118a(int i11, String str3) {
                AbstractC4804g abstractC4804g = AbstractC4804g.this;
                abstractC4804g.f11767dP = null;
                abstractC4804g.mo12653a(false);
            }

            @Override // com.baidu.location.p135b.C4692q.a
            /* renamed from: a */
            public void mo13119a(int i11, String str3, byte[] bArr) {
                AbstractC4804g abstractC4804g;
                boolean z11;
                if (i11 == 200) {
                    AbstractC4804g.this.f11776dY = System.currentTimeMillis() - jCurrentTimeMillis;
                    abstractC4804g = AbstractC4804g.this;
                    abstractC4804g.f11767dP = str3;
                    abstractC4804g.f11768dQ = bArr;
                    z11 = true;
                } else {
                    abstractC4804g = AbstractC4804g.this;
                    abstractC4804g.f11767dP = null;
                    z11 = false;
                }
                abstractC4804g.mo12653a(z11);
            }
        });
    }

    /* renamed from: c */
    public void m13862c(final boolean z11) {
        try {
            new Thread() { // from class: com.baidu.location.h.g.1
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:100:0x0152 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:117:0x0162 A[EDGE_INSN: B:117:0x0162->B:92:0x0162 BREAK  A[LOOP:0: B:3:0x000f->B:91:0x015e], SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:77:0x0143  */
                /* JADX WARN: Removed duplicated region for block: B:91:0x015e A[LOOP:0: B:3:0x000f->B:91:0x015e, LOOP_END] */
                /* JADX WARN: Removed duplicated region for block: B:98:0x0148 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Type inference failed for: r6v0 */
                /* JADX WARN: Type inference failed for: r6v1, types: [java.io.ByteArrayOutputStream] */
                /* JADX WARN: Type inference failed for: r6v7 */
                /* JADX WARN: Type inference failed for: r6v8 */
                @Override // java.lang.Thread, java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void run() throws Throwable {
                    ByteArrayOutputStream byteArrayOutputStream;
                    InputStream inputStream;
                    ?? r62;
                    boolean z12;
                    URL url;
                    HttpsURLConnection httpsURLConnection;
                    InputStream inputStream2;
                    AbstractC4804g abstractC4804g = AbstractC4804g.this;
                    abstractC4804g.f11765dN = C4801d.f11733c;
                    abstractC4804g.mo12654b();
                    int i11 = AbstractC4804g.this.f11766dO;
                    InputStream inputStream3 = null;
                    HttpsURLConnection httpsURLConnection2 = null;
                    while (i11 > 0) {
                        try {
                            HttpsURLConnection.setDefaultSSLSocketFactory(C4806i.m13906k());
                            url = new URL(AbstractC4804g.this.f11765dN);
                            httpsURLConnection = (HttpsURLConnection) NBSInstrumentation.openConnection(url.openConnection());
                        } catch (Exception unused) {
                            inputStream = null;
                        } catch (Throwable th2) {
                            th = th2;
                            byteArrayOutputStream = null;
                        }
                        try {
                            httpsURLConnection.setRequestMethod("GET");
                            httpsURLConnection.setDoInput(true);
                            httpsURLConnection.setDoOutput(true);
                            httpsURLConnection.setUseCaches(false);
                            httpsURLConnection.setConnectTimeout(C4793a.f11658a);
                            httpsURLConnection.setReadTimeout(C4793a.f11658a);
                            httpsURLConnection.setHostnameVerifier(new a(url));
                            httpsURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
                            httpsURLConnection.setRequestProperty(HttpHeaders.ACCEPT_CHARSET, "UTF-8");
                            if (z11) {
                                httpsURLConnection.setRequestProperty(SocializeProtocolConstants.PROTOCOL_KEY_EN, "1");
                            }
                            String str = C4806i.f11874aw;
                            if (str != null) {
                                httpsURLConnection.setRequestProperty("bd-loc-android", str);
                            }
                            if (httpsURLConnection.getResponseCode() == 200) {
                                inputStream2 = httpsURLConnection.getInputStream();
                                try {
                                    String contentEncoding = httpsURLConnection.getContentEncoding();
                                    if (contentEncoding != null && contentEncoding.contains("gzip")) {
                                        inputStream2 = new GZIPInputStream(new BufferedInputStream(inputStream2));
                                    }
                                    Map<String, List<String>> headerFields = httpsURLConnection.getHeaderFields();
                                    if (headerFields != null && headerFields.containsKey(SocializeProtocolConstants.PROTOCOL_KEY_EN)) {
                                        AbstractC4804g.this.f11774dW = true;
                                    }
                                    byteArrayOutputStream = new ByteArrayOutputStream();
                                } catch (Exception unused2) {
                                    inputStream = inputStream2;
                                    httpsURLConnection2 = httpsURLConnection;
                                    r62 = 0;
                                } catch (Throwable th3) {
                                    th = th3;
                                    byteArrayOutputStream = null;
                                }
                                try {
                                    byte[] bArr = new byte[1024];
                                    while (true) {
                                        int i12 = inputStream2.read(bArr);
                                        if (i12 == -1) {
                                            break;
                                        } else {
                                            byteArrayOutputStream.write(bArr, 0, i12);
                                        }
                                    }
                                    inputStream2.close();
                                    byteArrayOutputStream.close();
                                    AbstractC4804g.this.f11767dP = new String(byteArrayOutputStream.toByteArray(), "utf-8");
                                    AbstractC4804g.this.mo12653a(true);
                                    httpsURLConnection.disconnect();
                                    z12 = true;
                                } catch (Exception unused3) {
                                    inputStream = inputStream2;
                                    httpsURLConnection2 = httpsURLConnection;
                                    r62 = byteArrayOutputStream;
                                    if (httpsURLConnection2 != null) {
                                    }
                                    if (inputStream != null) {
                                    }
                                    if (r62 != 0) {
                                    }
                                    z12 = false;
                                    if (z12) {
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    inputStream3 = inputStream2;
                                    httpsURLConnection2 = httpsURLConnection;
                                    if (httpsURLConnection2 != null) {
                                        httpsURLConnection2.disconnect();
                                    }
                                    if (inputStream3 != null) {
                                        try {
                                            inputStream3.close();
                                        } catch (Exception e11) {
                                            e11.printStackTrace();
                                        }
                                    }
                                    if (byteArrayOutputStream == null) {
                                        throw th;
                                    }
                                    try {
                                        byteArrayOutputStream.close();
                                        throw th;
                                    } catch (Exception e12) {
                                        e12.printStackTrace();
                                        throw th;
                                    }
                                }
                            } else {
                                httpsURLConnection.disconnect();
                                inputStream2 = null;
                                byteArrayOutputStream = null;
                                z12 = false;
                            }
                            httpsURLConnection.disconnect();
                            if (inputStream2 != null) {
                                try {
                                    inputStream2.close();
                                } catch (Exception e13) {
                                    e13.printStackTrace();
                                }
                            }
                            if (byteArrayOutputStream != null) {
                                try {
                                    byteArrayOutputStream.close();
                                } catch (Exception e14) {
                                    e14.printStackTrace();
                                }
                            }
                            httpsURLConnection2 = httpsURLConnection;
                        } catch (Exception unused4) {
                            inputStream = null;
                            httpsURLConnection2 = httpsURLConnection;
                            r62 = inputStream;
                            if (httpsURLConnection2 != null) {
                                httpsURLConnection2.disconnect();
                            }
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (Exception e15) {
                                    e15.printStackTrace();
                                }
                            }
                            if (r62 != 0) {
                                try {
                                    r62.close();
                                } catch (Exception e16) {
                                    e16.printStackTrace();
                                }
                            }
                            z12 = false;
                            if (z12) {
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            byteArrayOutputStream = null;
                        }
                        if (z12) {
                            break;
                        } else {
                            i11--;
                        }
                    }
                    if (i11 > 0) {
                        AbstractC4804g.f11764dZ = 0;
                        return;
                    }
                    AbstractC4804g.f11764dZ++;
                    AbstractC4804g abstractC4804g2 = AbstractC4804g.this;
                    abstractC4804g2.f11767dP = null;
                    abstractC4804g2.mo12653a(false);
                }
            }.start();
        } catch (Throwable unused) {
            mo12653a(false);
        }
    }

    /* renamed from: a */
    public void m13858a(ExecutorService executorService) {
        try {
            executorService.execute(new Runnable() { // from class: com.baidu.location.h.g.3
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                /* JADX WARN: Removed duplicated region for block: B:101:0x0135 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:114:0x0141 A[EDGE_INSN: B:114:0x0141->B:86:0x0141 BREAK  A[LOOP:0: B:3:0x0012->B:69:0x011e], SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:69:0x011e A[LOOP:0: B:3:0x0012->B:69:0x011e, LOOP_END] */
                /* JADX WARN: Removed duplicated region for block: B:73:0x0126  */
                /* JADX WARN: Removed duplicated region for block: B:91:0x012b A[EXC_TOP_SPLITTER, SYNTHETIC] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void run() throws Throwable {
                    ByteArrayOutputStream byteArrayOutputStream;
                    InputStream inputStream;
                    boolean z11;
                    InputStream inputStream2;
                    NBSRunnableInstrumentation.preRunMethod(this);
                    AbstractC4804g abstractC4804g = AbstractC4804g.this;
                    abstractC4804g.f11765dN = C4801d.f11733c;
                    abstractC4804g.mo12654b();
                    int i11 = AbstractC4804g.this.f11766dO;
                    InputStream inputStream3 = null;
                    HttpsURLConnection httpsURLConnection = null;
                    while (i11 > 0) {
                        try {
                            HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) NBSInstrumentation.openConnection(new URL(AbstractC4804g.this.f11765dN).openConnection());
                            try {
                                httpsURLConnection2.setRequestMethod("GET");
                                httpsURLConnection2.setDoInput(true);
                                httpsURLConnection2.setDoOutput(true);
                                httpsURLConnection2.setUseCaches(false);
                                httpsURLConnection2.setConnectTimeout(C4793a.f11658a);
                                httpsURLConnection2.setReadTimeout(C4793a.f11658a);
                                httpsURLConnection2.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
                                httpsURLConnection2.setRequestProperty(HttpHeaders.ACCEPT_CHARSET, "UTF-8");
                                String str = C4806i.f11874aw;
                                if (str != null) {
                                    httpsURLConnection2.setRequestProperty("bd-loc-android", str);
                                }
                                if (httpsURLConnection2.getResponseCode() == 200) {
                                    inputStream2 = httpsURLConnection2.getInputStream();
                                    try {
                                        String contentEncoding = httpsURLConnection2.getContentEncoding();
                                        if (contentEncoding != null && contentEncoding.contains("gzip")) {
                                            inputStream2 = new GZIPInputStream(new BufferedInputStream(inputStream2));
                                        }
                                        byteArrayOutputStream = new ByteArrayOutputStream();
                                        try {
                                            byte[] bArr = new byte[1024];
                                            while (true) {
                                                int i12 = inputStream2.read(bArr);
                                                if (i12 == -1) {
                                                    break;
                                                } else {
                                                    byteArrayOutputStream.write(bArr, 0, i12);
                                                }
                                            }
                                            inputStream2.close();
                                            byteArrayOutputStream.close();
                                            AbstractC4804g.this.f11767dP = new String(byteArrayOutputStream.toByteArray(), "utf-8");
                                            AbstractC4804g.this.mo12653a(true);
                                            httpsURLConnection2.disconnect();
                                            z11 = true;
                                        } catch (Exception unused) {
                                            inputStream = inputStream2;
                                            httpsURLConnection = httpsURLConnection2;
                                            try {
                                                Log.d("baidu_location_service", "NetworkCommunicationException!");
                                                if (httpsURLConnection != null) {
                                                    httpsURLConnection.disconnect();
                                                }
                                                if (inputStream != null) {
                                                    try {
                                                        inputStream.close();
                                                    } catch (Exception e11) {
                                                        e11.printStackTrace();
                                                    }
                                                }
                                                if (byteArrayOutputStream != null) {
                                                    try {
                                                        byteArrayOutputStream.close();
                                                    } catch (Exception e12) {
                                                        e12.printStackTrace();
                                                    }
                                                }
                                                z11 = false;
                                                if (!z11) {
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                inputStream3 = inputStream;
                                                if (httpsURLConnection != null) {
                                                    httpsURLConnection.disconnect();
                                                }
                                                if (inputStream3 != null) {
                                                    try {
                                                        inputStream3.close();
                                                    } catch (Exception e13) {
                                                        e13.printStackTrace();
                                                    }
                                                }
                                                if (byteArrayOutputStream != null) {
                                                    try {
                                                        byteArrayOutputStream.close();
                                                    } catch (Exception e14) {
                                                        e14.printStackTrace();
                                                    }
                                                }
                                                NBSRunnableInstrumentation.sufRunMethod(this);
                                                throw th;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            inputStream3 = inputStream2;
                                            httpsURLConnection = httpsURLConnection2;
                                            if (httpsURLConnection != null) {
                                            }
                                            if (inputStream3 != null) {
                                            }
                                            if (byteArrayOutputStream != null) {
                                            }
                                            NBSRunnableInstrumentation.sufRunMethod(this);
                                            throw th;
                                        }
                                    } catch (Exception unused2) {
                                        inputStream = inputStream2;
                                        httpsURLConnection = httpsURLConnection2;
                                        byteArrayOutputStream = null;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        byteArrayOutputStream = null;
                                    }
                                } else {
                                    httpsURLConnection2.disconnect();
                                    inputStream2 = null;
                                    byteArrayOutputStream = null;
                                    z11 = false;
                                }
                                httpsURLConnection2.disconnect();
                                if (inputStream2 != null) {
                                    try {
                                        inputStream2.close();
                                    } catch (Exception e15) {
                                        e15.printStackTrace();
                                    }
                                }
                                if (byteArrayOutputStream != null) {
                                    try {
                                        byteArrayOutputStream.close();
                                    } catch (Exception e16) {
                                        e16.printStackTrace();
                                    }
                                }
                                httpsURLConnection = httpsURLConnection2;
                            } catch (Exception unused3) {
                                byteArrayOutputStream = null;
                                httpsURLConnection = httpsURLConnection2;
                                inputStream = null;
                            } catch (Throwable th5) {
                                th = th5;
                                byteArrayOutputStream = null;
                            }
                        } catch (Exception unused4) {
                            inputStream = null;
                            byteArrayOutputStream = null;
                        } catch (Throwable th6) {
                            th = th6;
                            byteArrayOutputStream = null;
                        }
                        if (!z11) {
                            break;
                        } else {
                            i11--;
                        }
                    }
                    if (i11 <= 0) {
                        AbstractC4804g.f11764dZ++;
                        AbstractC4804g abstractC4804g2 = AbstractC4804g.this;
                        abstractC4804g2.f11767dP = null;
                        abstractC4804g2.mo12653a(false);
                    } else {
                        AbstractC4804g.f11764dZ = 0;
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        } catch (Throwable unused) {
            mo12653a(false);
        }
    }

    /* renamed from: e */
    public void m13863e(final String str) {
        if (C4675c.m12898a().f10777ds == 1) {
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                new Thread(new Runnable() { // from class: com.baidu.location.h.g.6
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        AbstractC4804g.this.m13857a(str);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }).start();
                return;
            } else {
                new Thread(new Runnable() { // from class: com.baidu.location.h.g.7
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        AbstractC4804g.this.m13857a(str);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }).start();
                return;
            }
        }
        try {
            new Thread() { // from class: com.baidu.location.h.g.8
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:107:0x01fd  */
                /* JADX WARN: Removed duplicated region for block: B:126:0x020b A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:132:0x0214 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:136:0x0202 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:156:? A[SYNTHETIC] */
                /* JADX WARN: Type inference failed for: r6v10 */
                /* JADX WARN: Type inference failed for: r6v13 */
                /* JADX WARN: Type inference failed for: r6v18 */
                /* JADX WARN: Type inference failed for: r6v25 */
                /* JADX WARN: Type inference failed for: r6v6 */
                @Override // java.lang.Thread, java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void run() throws Throwable {
                    ByteArrayOutputStream byteArrayOutputStream;
                    InputStream inputStream;
                    OutputStream outputStream;
                    ByteArrayOutputStream byteArrayOutputStream2;
                    HttpsURLConnection httpsURLConnection;
                    ?? r62;
                    AbstractC4804g.this.mo12654b();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    AbstractC4804g.this.f11765dN = str;
                    HttpsURLConnection httpsURLConnection2 = null;
                    InputStream inputStream2 = null;
                    try {
                        try {
                            HttpsURLConnection.setDefaultSSLSocketFactory(C4806i.m13906k());
                            StringBuffer stringBuffer = new StringBuffer();
                            URL url = new URL(AbstractC4804g.this.f11765dN);
                            httpsURLConnection = (HttpsURLConnection) NBSInstrumentation.openConnection(url.openConnection());
                            try {
                                httpsURLConnection.setInstanceFollowRedirects(false);
                                httpsURLConnection.setDoOutput(true);
                                httpsURLConnection.setDoInput(true);
                                httpsURLConnection.setConnectTimeout(C4793a.f11658a);
                                httpsURLConnection.setReadTimeout(C4793a.f11659b);
                                httpsURLConnection.setRequestMethod("POST");
                                httpsURLConnection.setHostnameVerifier(new a(url));
                                httpsURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
                                String str2 = AbstractC4804g.this.f11775dX;
                                if (str2 != null) {
                                    httpsURLConnection.setRequestProperty("alwd", str2);
                                }
                                httpsURLConnection.setRequestProperty("Accept-Encoding", "gzip");
                                String str3 = C4806i.f11874aw;
                                if (str3 != null) {
                                    httpsURLConnection.setRequestProperty("bd-loc-android", str3);
                                }
                                for (Map.Entry<String, Object> entry : AbstractC4804g.this.f11769dR.entrySet()) {
                                    stringBuffer.append(entry.getKey());
                                    stringBuffer.append("=");
                                    stringBuffer.append(entry.getValue());
                                    stringBuffer.append("&");
                                }
                                if (stringBuffer.length() > 0) {
                                    stringBuffer.deleteCharAt(stringBuffer.length() - 1);
                                }
                                outputStream = httpsURLConnection.getOutputStream();
                                try {
                                    outputStream.write(stringBuffer.toString().getBytes());
                                    outputStream.flush();
                                    if (httpsURLConnection.getResponseCode() == 200) {
                                        inputStream = httpsURLConnection.getInputStream();
                                        try {
                                            AbstractC4804g.this.f11776dY = System.currentTimeMillis() - jCurrentTimeMillis;
                                            String contentEncoding = httpsURLConnection.getContentEncoding();
                                            if (contentEncoding != null && contentEncoding.contains("gzip")) {
                                                inputStream = new GZIPInputStream(new BufferedInputStream(inputStream));
                                            }
                                            byteArrayOutputStream2 = new ByteArrayOutputStream();
                                            try {
                                                byte[] bArr = new byte[1024];
                                                while (true) {
                                                    int i11 = inputStream.read(bArr);
                                                    if (i11 == -1) {
                                                        break;
                                                    } else {
                                                        byteArrayOutputStream2.write(bArr, 0, i11);
                                                    }
                                                }
                                                AbstractC4804g.this.f11767dP = new String(byteArrayOutputStream2.toByteArray(), "utf-8");
                                                AbstractC4804g.this.mo12653a(true);
                                                inputStream2 = inputStream;
                                            } catch (Error e11) {
                                                e = e11;
                                                e.printStackTrace();
                                                Log.i("baidu_location_service", "https NetworkCommunicationError!");
                                                AbstractC4804g abstractC4804g = AbstractC4804g.this;
                                                abstractC4804g.f11767dP = null;
                                                abstractC4804g.mo12653a(false);
                                                if (httpsURLConnection != null) {
                                                    httpsURLConnection.disconnect();
                                                }
                                                if (outputStream != null) {
                                                    try {
                                                        outputStream.close();
                                                    } catch (Exception unused) {
                                                        Log.d("baidu_location_service", "close os IOException!");
                                                    }
                                                }
                                                if (inputStream != null) {
                                                    try {
                                                        inputStream.close();
                                                    } catch (Exception unused2) {
                                                        Log.d("baidu_location_service", "close is IOException!");
                                                    }
                                                }
                                                if (byteArrayOutputStream2 == null) {
                                                    return;
                                                }
                                                byteArrayOutputStream2.close();
                                            } catch (Exception e12) {
                                                e = e12;
                                                e.printStackTrace();
                                                Log.i("baidu_location_service", "https NetworkCommunicationException!");
                                                AbstractC4804g abstractC4804g2 = AbstractC4804g.this;
                                                abstractC4804g2.f11767dP = null;
                                                abstractC4804g2.mo12653a(false);
                                                if (httpsURLConnection != null) {
                                                    httpsURLConnection.disconnect();
                                                }
                                                if (outputStream != null) {
                                                    try {
                                                        outputStream.close();
                                                    } catch (Exception unused3) {
                                                        Log.d("baidu_location_service", "close os IOException!");
                                                    }
                                                }
                                                if (inputStream != null) {
                                                    try {
                                                        inputStream.close();
                                                    } catch (Exception unused4) {
                                                        Log.d("baidu_location_service", "close is IOException!");
                                                    }
                                                }
                                                if (byteArrayOutputStream2 == null) {
                                                    return;
                                                }
                                                byteArrayOutputStream2.close();
                                            }
                                        } catch (Error e13) {
                                            e = e13;
                                            byteArrayOutputStream2 = null;
                                        } catch (Exception e14) {
                                            e = e14;
                                            byteArrayOutputStream2 = null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            r62 = 0;
                                            httpsURLConnection2 = httpsURLConnection;
                                            byteArrayOutputStream = r62;
                                            if (httpsURLConnection2 != null) {
                                            }
                                            if (outputStream != null) {
                                            }
                                            if (inputStream != null) {
                                            }
                                            if (byteArrayOutputStream != null) {
                                            }
                                        }
                                    } else {
                                        AbstractC4804g abstractC4804g3 = AbstractC4804g.this;
                                        abstractC4804g3.f11767dP = null;
                                        abstractC4804g3.mo12653a(false);
                                        byteArrayOutputStream2 = null;
                                    }
                                    httpsURLConnection.disconnect();
                                    try {
                                        outputStream.close();
                                    } catch (Exception unused5) {
                                        Log.d("baidu_location_service", "close os IOException!");
                                    }
                                    if (inputStream2 != null) {
                                        try {
                                            inputStream2.close();
                                        } catch (Exception unused6) {
                                            Log.d("baidu_location_service", "close is IOException!");
                                        }
                                    }
                                    if (byteArrayOutputStream2 == null) {
                                        return;
                                    }
                                } catch (Error e15) {
                                    e = e15;
                                    byteArrayOutputStream2 = null;
                                    inputStream = null;
                                } catch (Exception e16) {
                                    e = e16;
                                    byteArrayOutputStream2 = null;
                                    inputStream = null;
                                } catch (Throwable th3) {
                                    th = th3;
                                    r62 = 0;
                                    inputStream = null;
                                }
                            } catch (Error e17) {
                                e = e17;
                                byteArrayOutputStream2 = null;
                                inputStream = null;
                                outputStream = null;
                            } catch (Exception e18) {
                                e = e18;
                                byteArrayOutputStream2 = null;
                                inputStream = null;
                                outputStream = null;
                            } catch (Throwable th4) {
                                th = th4;
                                r62 = 0;
                                inputStream = null;
                                outputStream = null;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            r62 = jCurrentTimeMillis;
                        }
                    } catch (Error e19) {
                        e = e19;
                        byteArrayOutputStream2 = null;
                        inputStream = null;
                        outputStream = null;
                        httpsURLConnection = null;
                    } catch (Exception e21) {
                        e = e21;
                        byteArrayOutputStream2 = null;
                        inputStream = null;
                        outputStream = null;
                        httpsURLConnection = null;
                    } catch (Throwable th6) {
                        th = th6;
                        byteArrayOutputStream = null;
                        inputStream = null;
                        outputStream = null;
                        if (httpsURLConnection2 != null) {
                            httpsURLConnection2.disconnect();
                        }
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (Exception unused7) {
                                Log.d("baidu_location_service", "close os IOException!");
                            }
                        }
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Exception unused8) {
                                Log.d("baidu_location_service", "close is IOException!");
                            }
                        }
                        if (byteArrayOutputStream != null) {
                            throw th;
                        }
                        try {
                            byteArrayOutputStream.close();
                            throw th;
                        } catch (Exception unused9) {
                            Log.d("baidu_location_service", "close baos IOException!");
                            throw th;
                        }
                    }
                    try {
                        byteArrayOutputStream2.close();
                    } catch (Exception unused10) {
                        Log.d("baidu_location_service", "close baos IOException!");
                    }
                }
            }.start();
        } catch (Throwable unused) {
            mo12653a(false);
        }
    }

    /* renamed from: a */
    public void m13859a(ExecutorService executorService, final String str) {
        try {
            executorService.execute(new Runnable() { // from class: com.baidu.location.h.g.9
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:107:0x01da  */
                /* JADX WARN: Removed duplicated region for block: B:122:0x01e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:124:0x0164 A[EXC_TOP_SPLITTER, PHI: r12
  0x0164: PHI (r12v7 ??) = (r12v5 ??), (r12v6 ??), (r12v16 ??) binds: [B:102:0x01d1, B:89:0x01a7, B:68:0x0162] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:126:0x01f1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:130:0x0197 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:132:0x01a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:134:0x01df A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:136:0x01ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:141:0x01c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:80:0x0192  */
                /* JADX WARN: Removed duplicated region for block: B:93:0x01bc  */
                /* JADX WARN: Type inference failed for: r12v1 */
                /* JADX WARN: Type inference failed for: r12v12 */
                /* JADX WARN: Type inference failed for: r12v13 */
                /* JADX WARN: Type inference failed for: r12v15 */
                /* JADX WARN: Type inference failed for: r12v16 */
                /* JADX WARN: Type inference failed for: r12v18 */
                /* JADX WARN: Type inference failed for: r12v19 */
                /* JADX WARN: Type inference failed for: r12v2 */
                /* JADX WARN: Type inference failed for: r12v26 */
                /* JADX WARN: Type inference failed for: r12v27 */
                /* JADX WARN: Type inference failed for: r12v28 */
                /* JADX WARN: Type inference failed for: r12v5 */
                /* JADX WARN: Type inference failed for: r12v6 */
                /* JADX WARN: Type inference failed for: r12v7, types: [java.io.ByteArrayOutputStream] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void run() throws Throwable {
                    InputStream inputStream;
                    OutputStream outputStream;
                    ByteArrayOutputStream byteArrayOutputStream;
                    HttpsURLConnection httpsURLConnection;
                    ?? r12;
                    NBSRunnableInstrumentation.preRunMethod(this);
                    AbstractC4804g.this.mo12654b();
                    AbstractC4804g.this.f11765dN = str;
                    HttpsURLConnection httpsURLConnection2 = null;
                    InputStream inputStream2 = null;
                    try {
                        try {
                            StringBuffer stringBuffer = new StringBuffer();
                            httpsURLConnection = (HttpsURLConnection) NBSInstrumentation.openConnection(new URL(AbstractC4804g.this.f11765dN).openConnection());
                            try {
                                httpsURLConnection.setInstanceFollowRedirects(false);
                                httpsURLConnection.setDoOutput(true);
                                httpsURLConnection.setDoInput(true);
                                httpsURLConnection.setConnectTimeout(C4793a.f11658a);
                                httpsURLConnection.setReadTimeout(C4793a.f11659b);
                                httpsURLConnection.setRequestMethod("POST");
                                httpsURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
                                httpsURLConnection.setRequestProperty("Accept-Encoding", "gzip");
                                String str2 = C4806i.f11874aw;
                                if (str2 != null) {
                                    httpsURLConnection.setRequestProperty("bd-loc-android", str2);
                                }
                                for (Map.Entry<String, Object> entry : AbstractC4804g.this.f11769dR.entrySet()) {
                                    stringBuffer.append(entry.getKey());
                                    stringBuffer.append("=");
                                    stringBuffer.append(entry.getValue());
                                    stringBuffer.append("&");
                                }
                                if (stringBuffer.length() > 0) {
                                    stringBuffer.deleteCharAt(stringBuffer.length() - 1);
                                }
                                outputStream = httpsURLConnection.getOutputStream();
                                try {
                                    outputStream.write(stringBuffer.toString().getBytes());
                                    outputStream.flush();
                                    if (httpsURLConnection.getResponseCode() == 200) {
                                        inputStream = httpsURLConnection.getInputStream();
                                        try {
                                            String contentEncoding = httpsURLConnection.getContentEncoding();
                                            if (contentEncoding != null && contentEncoding.contains("gzip")) {
                                                inputStream = new GZIPInputStream(new BufferedInputStream(inputStream));
                                            }
                                            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                                            try {
                                                byte[] bArr = new byte[1024];
                                                while (true) {
                                                    int i11 = inputStream.read(bArr);
                                                    if (i11 == -1) {
                                                        break;
                                                    } else {
                                                        byteArrayOutputStream2.write(bArr, 0, i11);
                                                    }
                                                }
                                                AbstractC4804g.this.f11767dP = new String(byteArrayOutputStream2.toByteArray(), "utf-8");
                                                AbstractC4804g.this.mo12653a(true);
                                                inputStream2 = inputStream;
                                                r12 = byteArrayOutputStream2;
                                            } catch (Error e11) {
                                                e = e11;
                                                r12 = byteArrayOutputStream2;
                                                e.printStackTrace();
                                                Log.i("baidu_location_service", "https NetworkCommunicationError!");
                                                AbstractC4804g abstractC4804g = AbstractC4804g.this;
                                                abstractC4804g.f11767dP = null;
                                                abstractC4804g.mo12653a(false);
                                                if (httpsURLConnection != null) {
                                                    httpsURLConnection.disconnect();
                                                }
                                                if (outputStream != null) {
                                                    try {
                                                        outputStream.close();
                                                    } catch (Exception unused) {
                                                        Log.d("baidu_location_service", "close os IOException!");
                                                    }
                                                }
                                                if (inputStream != null) {
                                                    try {
                                                        inputStream.close();
                                                    } catch (Exception unused2) {
                                                        Log.d("baidu_location_service", "close is IOException!");
                                                    }
                                                }
                                                if (r12 != 0) {
                                                }
                                                NBSRunnableInstrumentation.sufRunMethod(this);
                                            } catch (Exception e12) {
                                                e = e12;
                                                r12 = byteArrayOutputStream2;
                                                e.printStackTrace();
                                                Log.i("baidu_location_service", "https NetworkCommunicationException!");
                                                AbstractC4804g abstractC4804g2 = AbstractC4804g.this;
                                                abstractC4804g2.f11767dP = null;
                                                abstractC4804g2.mo12653a(false);
                                                if (httpsURLConnection != null) {
                                                    httpsURLConnection.disconnect();
                                                }
                                                if (outputStream != null) {
                                                    try {
                                                        outputStream.close();
                                                    } catch (Exception unused3) {
                                                        Log.d("baidu_location_service", "close os IOException!");
                                                    }
                                                }
                                                if (inputStream != null) {
                                                    try {
                                                        inputStream.close();
                                                    } catch (Exception unused4) {
                                                        Log.d("baidu_location_service", "close is IOException!");
                                                    }
                                                }
                                                if (r12 != 0) {
                                                }
                                                NBSRunnableInstrumentation.sufRunMethod(this);
                                            }
                                        } catch (Error e13) {
                                            e = e13;
                                            r12 = 0;
                                        } catch (Exception e14) {
                                            e = e14;
                                            r12 = 0;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            byteArrayOutputStream = null;
                                            httpsURLConnection2 = httpsURLConnection;
                                            if (httpsURLConnection2 != null) {
                                            }
                                            if (outputStream != null) {
                                            }
                                            if (inputStream != null) {
                                            }
                                            if (byteArrayOutputStream != null) {
                                            }
                                            NBSRunnableInstrumentation.sufRunMethod(this);
                                            throw th;
                                        }
                                    } else {
                                        AbstractC4804g abstractC4804g3 = AbstractC4804g.this;
                                        abstractC4804g3.f11767dP = null;
                                        abstractC4804g3.mo12653a(false);
                                        r12 = 0;
                                    }
                                    httpsURLConnection.disconnect();
                                    try {
                                        outputStream.close();
                                    } catch (Exception unused5) {
                                        Log.d("baidu_location_service", "close os IOException!");
                                    }
                                    if (inputStream2 != null) {
                                        try {
                                            inputStream2.close();
                                        } catch (Exception unused6) {
                                            Log.d("baidu_location_service", "close is IOException!");
                                        }
                                    }
                                } catch (Error e15) {
                                    e = e15;
                                    inputStream = null;
                                    r12 = 0;
                                } catch (Exception e16) {
                                    e = e16;
                                    inputStream = null;
                                    r12 = 0;
                                } catch (Throwable th3) {
                                    th = th3;
                                    inputStream = null;
                                    byteArrayOutputStream = null;
                                }
                            } catch (Error e17) {
                                e = e17;
                                inputStream = null;
                                outputStream = null;
                                r12 = outputStream;
                                e.printStackTrace();
                                Log.i("baidu_location_service", "https NetworkCommunicationError!");
                                AbstractC4804g abstractC4804g4 = AbstractC4804g.this;
                                abstractC4804g4.f11767dP = null;
                                abstractC4804g4.mo12653a(false);
                                if (httpsURLConnection != null) {
                                }
                                if (outputStream != null) {
                                }
                                if (inputStream != null) {
                                }
                                if (r12 != 0) {
                                }
                                NBSRunnableInstrumentation.sufRunMethod(this);
                            } catch (Exception e18) {
                                e = e18;
                                inputStream = null;
                                outputStream = null;
                                r12 = outputStream;
                                e.printStackTrace();
                                Log.i("baidu_location_service", "https NetworkCommunicationException!");
                                AbstractC4804g abstractC4804g22 = AbstractC4804g.this;
                                abstractC4804g22.f11767dP = null;
                                abstractC4804g22.mo12653a(false);
                                if (httpsURLConnection != null) {
                                }
                                if (outputStream != null) {
                                }
                                if (inputStream != null) {
                                }
                                if (r12 != 0) {
                                }
                                NBSRunnableInstrumentation.sufRunMethod(this);
                            } catch (Throwable th4) {
                                th = th4;
                                inputStream = null;
                                outputStream = null;
                                byteArrayOutputStream = null;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                        }
                    } catch (Error e19) {
                        e = e19;
                        inputStream = null;
                        httpsURLConnection = null;
                        outputStream = null;
                    } catch (Exception e21) {
                        e = e21;
                        inputStream = null;
                        httpsURLConnection = null;
                        outputStream = null;
                    } catch (Throwable th6) {
                        th = th6;
                        inputStream = null;
                        outputStream = null;
                        byteArrayOutputStream = null;
                        if (httpsURLConnection2 != null) {
                            httpsURLConnection2.disconnect();
                        }
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (Exception unused7) {
                                Log.d("baidu_location_service", "close os IOException!");
                            }
                        }
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Exception unused8) {
                                Log.d("baidu_location_service", "close is IOException!");
                            }
                        }
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Exception unused9) {
                                Log.d("baidu_location_service", "close baos IOException!");
                            }
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        throw th;
                    }
                    if (r12 != 0) {
                        try {
                            r12.close();
                        } catch (Exception unused10) {
                            Log.d("baidu_location_service", "close baos IOException!");
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        } catch (Throwable unused) {
            mo12653a(false);
        }
    }

    /* renamed from: a */
    public void m13860a(ExecutorService executorService, final boolean z11, final String str) {
        try {
            executorService.execute(new Runnable() { // from class: com.baidu.location.h.g.4
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                /* JADX WARN: Removed duplicated region for block: B:109:0x01e8 A[Catch: Exception -> 0x01c1, TRY_ENTER, TRY_LEAVE, TryCatch #26 {Exception -> 0x01c1, blocks: (B:91:0x01bd, B:109:0x01e8), top: B:159:0x01bd }] */
                /* JADX WARN: Removed duplicated region for block: B:113:0x01ef A[LOOP:0: B:3:0x0022->B:113:0x01ef, LOOP_END] */
                /* JADX WARN: Removed duplicated region for block: B:115:0x01f5  */
                /* JADX WARN: Removed duplicated region for block: B:137:0x01ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:139:0x01b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:141:0x01d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:145:0x01df A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:147:0x020c A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:153:0x01fa A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:155:0x0203 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:159:0x01bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:172:0x0217 A[EDGE_INSN: B:172:0x0217->B:130:0x0217 BREAK  A[LOOP:0: B:3:0x0022->B:113:0x01ef], SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:81:0x01a6  */
                /* JADX WARN: Removed duplicated region for block: B:99:0x01d1  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void run() throws Throwable {
                    OutputStream outputStream;
                    OutputStream outputStream2;
                    ByteArrayOutputStream byteArrayOutputStream;
                    InputStream inputStream;
                    InputStream inputStream2;
                    boolean z12;
                    StringBuffer stringBuffer;
                    HttpsURLConnection httpsURLConnection;
                    OutputStream outputStream3;
                    NBSRunnableInstrumentation.preRunMethod(this);
                    AbstractC4804g abstractC4804g = AbstractC4804g.this;
                    abstractC4804g.f11765dN = C4801d.f11733c;
                    abstractC4804g.mo12654b();
                    int i11 = AbstractC4804g.this.f11766dO;
                    HttpsURLConnection httpsURLConnection2 = null;
                    while (i11 > 0) {
                        try {
                            URL url = new URL(AbstractC4804g.this.f11765dN);
                            stringBuffer = new StringBuffer();
                            for (Map.Entry<String, Object> entry : AbstractC4804g.this.f11769dR.entrySet()) {
                                stringBuffer.append(entry.getKey());
                                stringBuffer.append("=");
                                stringBuffer.append(entry.getValue());
                                stringBuffer.append("&");
                            }
                            if (stringBuffer.length() > 0) {
                                stringBuffer.deleteCharAt(stringBuffer.length() - 1);
                            }
                            httpsURLConnection = (HttpsURLConnection) NBSInstrumentation.openConnection(url.openConnection());
                        } catch (Error unused) {
                        } catch (Exception unused2) {
                        } catch (Throwable th2) {
                            th = th2;
                        }
                        try {
                            httpsURLConnection.setRequestMethod("POST");
                            httpsURLConnection.setDoInput(true);
                            httpsURLConnection.setDoOutput(true);
                            httpsURLConnection.setUseCaches(false);
                            httpsURLConnection.setConnectTimeout(C4793a.f11658a);
                            httpsURLConnection.setReadTimeout(C4793a.f11658a);
                            httpsURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
                            httpsURLConnection.setRequestProperty(HttpHeaders.ACCEPT_CHARSET, "UTF-8");
                            httpsURLConnection.setRequestProperty("Accept-Encoding", "gzip");
                            String str2 = C4806i.f11874aw;
                            if (str2 != null) {
                                httpsURLConnection.setRequestProperty("bd-loc-android", str2);
                            }
                            if (!TextUtils.isEmpty(str)) {
                                httpsURLConnection.setRequestProperty("Host", str);
                            }
                            outputStream3 = httpsURLConnection.getOutputStream();
                        } catch (Error unused3) {
                            httpsURLConnection2 = httpsURLConnection;
                            outputStream = null;
                            inputStream2 = null;
                            byteArrayOutputStream = null;
                            try {
                                Log.d("baidu_location_service", "NetworkCommunicationError!");
                                if (httpsURLConnection2 != null) {
                                }
                                if (outputStream != null) {
                                }
                                if (inputStream2 != null) {
                                }
                                if (byteArrayOutputStream != null) {
                                }
                                z12 = false;
                                if (z12) {
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                inputStream = inputStream2;
                                if (httpsURLConnection2 != null) {
                                    httpsURLConnection2.disconnect();
                                }
                                if (outputStream != null) {
                                    try {
                                        outputStream.close();
                                    } catch (Exception unused4) {
                                        Log.d("baidu_location_service", "close os IOException!");
                                    }
                                }
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Exception unused5) {
                                        Log.d("baidu_location_service", "close is IOException!");
                                    }
                                }
                                if (byteArrayOutputStream != null) {
                                    try {
                                        byteArrayOutputStream.close();
                                    } catch (Exception unused6) {
                                        Log.d("baidu_location_service", "close baos IOException!");
                                    }
                                }
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                throw th;
                            }
                        } catch (Exception unused7) {
                            httpsURLConnection2 = httpsURLConnection;
                            outputStream2 = null;
                            inputStream2 = null;
                            byteArrayOutputStream = null;
                            Log.d("baidu_location_service", "NetworkCommunicationException!");
                            if (httpsURLConnection2 != null) {
                            }
                            if (outputStream2 != null) {
                            }
                            if (inputStream2 != null) {
                            }
                            if (byteArrayOutputStream != null) {
                            }
                            z12 = false;
                            if (z12) {
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            httpsURLConnection2 = httpsURLConnection;
                            outputStream = null;
                            byteArrayOutputStream = null;
                            inputStream = null;
                            if (httpsURLConnection2 != null) {
                            }
                            if (outputStream != null) {
                            }
                            if (inputStream != null) {
                            }
                            if (byteArrayOutputStream != null) {
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            throw th;
                        }
                        try {
                            outputStream3.write(stringBuffer.toString().getBytes());
                            outputStream3.flush();
                            if (httpsURLConnection.getResponseCode() == 200) {
                                inputStream2 = httpsURLConnection.getInputStream();
                                try {
                                    String contentEncoding = httpsURLConnection.getContentEncoding();
                                    if (contentEncoding != null && contentEncoding.contains("gzip")) {
                                        inputStream2 = new GZIPInputStream(new BufferedInputStream(inputStream2));
                                    }
                                    byteArrayOutputStream = new ByteArrayOutputStream();
                                    try {
                                        byte[] bArr = new byte[1024];
                                        while (true) {
                                            int i12 = inputStream2.read(bArr);
                                            if (i12 == -1) {
                                                break;
                                            } else {
                                                byteArrayOutputStream.write(bArr, 0, i12);
                                            }
                                        }
                                        AbstractC4804g.this.f11767dP = new String(byteArrayOutputStream.toByteArray(), "utf-8");
                                        if (z11) {
                                            AbstractC4804g.this.f11771dT = byteArrayOutputStream.toByteArray();
                                        }
                                        AbstractC4804g.this.mo12653a(true);
                                        z12 = true;
                                    } catch (Error unused8) {
                                        outputStream = outputStream3;
                                        httpsURLConnection2 = httpsURLConnection;
                                        Log.d("baidu_location_service", "NetworkCommunicationError!");
                                        if (httpsURLConnection2 != null) {
                                            httpsURLConnection2.disconnect();
                                        }
                                        if (outputStream != null) {
                                            try {
                                                outputStream.close();
                                            } catch (Exception unused9) {
                                                Log.d("baidu_location_service", "close os IOException!");
                                            }
                                        }
                                        if (inputStream2 != null) {
                                            try {
                                                inputStream2.close();
                                            } catch (Exception unused10) {
                                                Log.d("baidu_location_service", "close is IOException!");
                                            }
                                        }
                                        if (byteArrayOutputStream != null) {
                                            try {
                                                byteArrayOutputStream.close();
                                            } catch (Exception unused11) {
                                                Log.d("baidu_location_service", "close baos IOException!");
                                            }
                                        }
                                        z12 = false;
                                        if (z12) {
                                        }
                                    } catch (Exception unused12) {
                                        outputStream2 = outputStream3;
                                        httpsURLConnection2 = httpsURLConnection;
                                        Log.d("baidu_location_service", "NetworkCommunicationException!");
                                        if (httpsURLConnection2 != null) {
                                            httpsURLConnection2.disconnect();
                                        }
                                        if (outputStream2 != null) {
                                            try {
                                                outputStream2.close();
                                            } catch (Exception unused13) {
                                                Log.d("baidu_location_service", "close os IOException!");
                                            }
                                        }
                                        if (inputStream2 != null) {
                                            try {
                                                inputStream2.close();
                                            } catch (Exception unused14) {
                                                Log.d("baidu_location_service", "close is IOException!");
                                            }
                                        }
                                        if (byteArrayOutputStream != null) {
                                            byteArrayOutputStream.close();
                                        }
                                        z12 = false;
                                        if (z12) {
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        outputStream = outputStream3;
                                        httpsURLConnection2 = httpsURLConnection;
                                        inputStream = inputStream2;
                                        if (httpsURLConnection2 != null) {
                                        }
                                        if (outputStream != null) {
                                        }
                                        if (inputStream != null) {
                                        }
                                        if (byteArrayOutputStream != null) {
                                        }
                                        NBSRunnableInstrumentation.sufRunMethod(this);
                                        throw th;
                                    }
                                } catch (Error unused15) {
                                    outputStream = outputStream3;
                                    httpsURLConnection2 = httpsURLConnection;
                                    byteArrayOutputStream = null;
                                    Log.d("baidu_location_service", "NetworkCommunicationError!");
                                    if (httpsURLConnection2 != null) {
                                    }
                                    if (outputStream != null) {
                                    }
                                    if (inputStream2 != null) {
                                    }
                                    if (byteArrayOutputStream != null) {
                                    }
                                    z12 = false;
                                    if (z12) {
                                    }
                                } catch (Exception unused16) {
                                    outputStream2 = outputStream3;
                                    httpsURLConnection2 = httpsURLConnection;
                                    byteArrayOutputStream = null;
                                    Log.d("baidu_location_service", "NetworkCommunicationException!");
                                    if (httpsURLConnection2 != null) {
                                    }
                                    if (outputStream2 != null) {
                                    }
                                    if (inputStream2 != null) {
                                    }
                                    if (byteArrayOutputStream != null) {
                                    }
                                    z12 = false;
                                    if (z12) {
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    outputStream = outputStream3;
                                    httpsURLConnection2 = httpsURLConnection;
                                    inputStream = inputStream2;
                                    byteArrayOutputStream = null;
                                    if (httpsURLConnection2 != null) {
                                    }
                                    if (outputStream != null) {
                                    }
                                    if (inputStream != null) {
                                    }
                                    if (byteArrayOutputStream != null) {
                                    }
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                    throw th;
                                }
                            } else {
                                z12 = false;
                                inputStream2 = null;
                                byteArrayOutputStream = null;
                            }
                            httpsURLConnection.disconnect();
                            try {
                                outputStream3.close();
                            } catch (Exception unused17) {
                                Log.d("baidu_location_service", "close os IOException!");
                            }
                            if (inputStream2 != null) {
                                try {
                                    inputStream2.close();
                                } catch (Exception unused18) {
                                    Log.d("baidu_location_service", "close is IOException!");
                                }
                            }
                            if (byteArrayOutputStream != null) {
                                try {
                                    byteArrayOutputStream.close();
                                } catch (Exception unused19) {
                                    Log.d("baidu_location_service", "close baos IOException!");
                                }
                            }
                            httpsURLConnection2 = httpsURLConnection;
                        } catch (Error unused20) {
                            outputStream = outputStream3;
                            httpsURLConnection2 = httpsURLConnection;
                            inputStream2 = null;
                            byteArrayOutputStream = null;
                            Log.d("baidu_location_service", "NetworkCommunicationError!");
                            if (httpsURLConnection2 != null) {
                            }
                            if (outputStream != null) {
                            }
                            if (inputStream2 != null) {
                            }
                            if (byteArrayOutputStream != null) {
                            }
                            z12 = false;
                            if (z12) {
                            }
                        } catch (Exception unused21) {
                            outputStream2 = outputStream3;
                            httpsURLConnection2 = httpsURLConnection;
                            inputStream2 = null;
                            byteArrayOutputStream = null;
                            Log.d("baidu_location_service", "NetworkCommunicationException!");
                            if (httpsURLConnection2 != null) {
                            }
                            if (outputStream2 != null) {
                            }
                            if (inputStream2 != null) {
                            }
                            if (byteArrayOutputStream != null) {
                            }
                            z12 = false;
                            if (z12) {
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            outputStream = outputStream3;
                            httpsURLConnection2 = httpsURLConnection;
                            byteArrayOutputStream = null;
                            inputStream = null;
                            if (httpsURLConnection2 != null) {
                            }
                            if (outputStream != null) {
                            }
                            if (inputStream != null) {
                            }
                            if (byteArrayOutputStream != null) {
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            throw th;
                        }
                        if (z12) {
                            break;
                        } else {
                            i11--;
                        }
                    }
                    if (i11 <= 0) {
                        AbstractC4804g.f11764dZ++;
                        AbstractC4804g abstractC4804g2 = AbstractC4804g.this;
                        abstractC4804g2.f11767dP = null;
                        abstractC4804g2.mo12653a(false);
                    } else {
                        AbstractC4804g.f11764dZ = 0;
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        } catch (Throwable unused) {
            mo12653a(false);
        }
    }

    /* renamed from: a */
    public void m13861a(final boolean z11, final String str) {
        try {
            new Thread() { // from class: com.baidu.location.h.g.5
                /* JADX WARN: Removed duplicated region for block: B:108:0x01f5 A[Catch: Exception -> 0x01cd, TRY_ENTER, TRY_LEAVE, TryCatch #13 {Exception -> 0x01cd, blocks: (B:90:0x01c9, B:108:0x01f5), top: B:144:0x01c9 }] */
                /* JADX WARN: Removed duplicated region for block: B:112:0x01fc A[LOOP:0: B:3:0x001f->B:112:0x01fc, LOOP_END] */
                /* JADX WARN: Removed duplicated region for block: B:114:0x0202  */
                /* JADX WARN: Removed duplicated region for block: B:134:0x01ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:136:0x0219 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:140:0x01e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:144:0x01c9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:146:0x0207 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:148:0x0210 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:154:0x01b7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:156:0x01c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:169:0x0221 A[EDGE_INSN: B:169:0x0221->B:128:0x0221 BREAK  A[LOOP:0: B:3:0x001f->B:112:0x01fc], SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:172:? A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:80:0x01b2  */
                /* JADX WARN: Removed duplicated region for block: B:98:0x01de  */
                @Override // java.lang.Thread, java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void run() throws Throwable {
                    OutputStream outputStream;
                    OutputStream outputStream2;
                    ByteArrayOutputStream byteArrayOutputStream;
                    InputStream inputStream;
                    InputStream inputStream2;
                    boolean z12;
                    OutputStream outputStream3;
                    AbstractC4804g abstractC4804g = AbstractC4804g.this;
                    abstractC4804g.f11765dN = C4801d.f11733c;
                    abstractC4804g.mo12654b();
                    int i11 = AbstractC4804g.this.f11766dO;
                    HttpsURLConnection httpsURLConnection = null;
                    while (i11 > 0) {
                        try {
                            HttpsURLConnection.setDefaultSSLSocketFactory(C4806i.m13906k());
                            URL url = new URL(AbstractC4804g.this.f11765dN);
                            StringBuffer stringBuffer = new StringBuffer();
                            for (Map.Entry<String, Object> entry : AbstractC4804g.this.f11769dR.entrySet()) {
                                stringBuffer.append(entry.getKey());
                                stringBuffer.append("=");
                                stringBuffer.append(entry.getValue());
                                stringBuffer.append("&");
                            }
                            if (stringBuffer.length() > 0) {
                                stringBuffer.deleteCharAt(stringBuffer.length() - 1);
                            }
                            HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) NBSInstrumentation.openConnection(url.openConnection());
                            try {
                                httpsURLConnection2.setRequestMethod("POST");
                                httpsURLConnection2.setDoInput(true);
                                httpsURLConnection2.setDoOutput(true);
                                httpsURLConnection2.setUseCaches(false);
                                httpsURLConnection2.setConnectTimeout(C4793a.f11658a);
                                httpsURLConnection2.setReadTimeout(C4793a.f11658a);
                                httpsURLConnection2.setHostnameVerifier(new a(url));
                                httpsURLConnection2.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
                                httpsURLConnection2.setRequestProperty(HttpHeaders.ACCEPT_CHARSET, "UTF-8");
                                httpsURLConnection2.setRequestProperty("Accept-Encoding", "gzip");
                                String str2 = C4806i.f11874aw;
                                if (str2 != null) {
                                    httpsURLConnection2.setRequestProperty("bd-loc-android", str2);
                                }
                                if (!TextUtils.isEmpty(str)) {
                                    httpsURLConnection2.setRequestProperty("Host", str);
                                }
                                outputStream3 = httpsURLConnection2.getOutputStream();
                            } catch (Error unused) {
                                httpsURLConnection = httpsURLConnection2;
                                outputStream = null;
                                inputStream2 = null;
                                byteArrayOutputStream = null;
                                try {
                                    Log.d("baidu_location_service", "NetworkCommunicationError!");
                                    if (httpsURLConnection != null) {
                                    }
                                    if (outputStream != null) {
                                    }
                                    if (inputStream2 != null) {
                                    }
                                    if (byteArrayOutputStream != null) {
                                    }
                                    z12 = false;
                                    if (z12) {
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    inputStream = inputStream2;
                                    if (httpsURLConnection != null) {
                                        httpsURLConnection.disconnect();
                                    }
                                    if (outputStream != null) {
                                        try {
                                            outputStream.close();
                                        } catch (Exception unused2) {
                                            Log.d("baidu_location_service", "close os IOException!");
                                        }
                                    }
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                        } catch (Exception unused3) {
                                            Log.d("baidu_location_service", "close is IOException!");
                                        }
                                    }
                                    if (byteArrayOutputStream != null) {
                                        throw th;
                                    }
                                    try {
                                        byteArrayOutputStream.close();
                                        throw th;
                                    } catch (Exception unused4) {
                                        Log.d("baidu_location_service", "close baos IOException!");
                                        throw th;
                                    }
                                }
                            } catch (Exception unused5) {
                                httpsURLConnection = httpsURLConnection2;
                                outputStream2 = null;
                                inputStream2 = null;
                                byteArrayOutputStream = null;
                                Log.d("baidu_location_service", "NetworkCommunicationException!");
                                if (httpsURLConnection != null) {
                                }
                                if (outputStream2 != null) {
                                }
                                if (inputStream2 != null) {
                                }
                                if (byteArrayOutputStream != null) {
                                }
                                z12 = false;
                                if (z12) {
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                httpsURLConnection = httpsURLConnection2;
                                outputStream = null;
                                byteArrayOutputStream = null;
                                inputStream = null;
                                if (httpsURLConnection != null) {
                                }
                                if (outputStream != null) {
                                }
                                if (inputStream != null) {
                                }
                                if (byteArrayOutputStream != null) {
                                }
                            }
                            try {
                                outputStream3.write(stringBuffer.toString().getBytes());
                                outputStream3.flush();
                                if (httpsURLConnection2.getResponseCode() == 200) {
                                    inputStream2 = httpsURLConnection2.getInputStream();
                                    try {
                                        String contentEncoding = httpsURLConnection2.getContentEncoding();
                                        if (contentEncoding != null && contentEncoding.contains("gzip")) {
                                            inputStream2 = new GZIPInputStream(new BufferedInputStream(inputStream2));
                                        }
                                        byteArrayOutputStream = new ByteArrayOutputStream();
                                    } catch (Error unused6) {
                                        outputStream = outputStream3;
                                        httpsURLConnection = httpsURLConnection2;
                                        byteArrayOutputStream = null;
                                        Log.d("baidu_location_service", "NetworkCommunicationError!");
                                        if (httpsURLConnection != null) {
                                            httpsURLConnection.disconnect();
                                        }
                                        if (outputStream != null) {
                                            try {
                                                outputStream.close();
                                            } catch (Exception unused7) {
                                                Log.d("baidu_location_service", "close os IOException!");
                                            }
                                        }
                                        if (inputStream2 != null) {
                                            try {
                                                inputStream2.close();
                                            } catch (Exception unused8) {
                                                Log.d("baidu_location_service", "close is IOException!");
                                            }
                                        }
                                        if (byteArrayOutputStream != null) {
                                            try {
                                                byteArrayOutputStream.close();
                                            } catch (Exception unused9) {
                                                Log.d("baidu_location_service", "close baos IOException!");
                                            }
                                        }
                                        z12 = false;
                                        if (z12) {
                                        }
                                    } catch (Exception unused10) {
                                        outputStream2 = outputStream3;
                                        httpsURLConnection = httpsURLConnection2;
                                        byteArrayOutputStream = null;
                                        Log.d("baidu_location_service", "NetworkCommunicationException!");
                                        if (httpsURLConnection != null) {
                                            httpsURLConnection.disconnect();
                                        }
                                        if (outputStream2 != null) {
                                            try {
                                                outputStream2.close();
                                            } catch (Exception unused11) {
                                                Log.d("baidu_location_service", "close os IOException!");
                                            }
                                        }
                                        if (inputStream2 != null) {
                                            try {
                                                inputStream2.close();
                                            } catch (Exception unused12) {
                                                Log.d("baidu_location_service", "close is IOException!");
                                            }
                                        }
                                        if (byteArrayOutputStream != null) {
                                            byteArrayOutputStream.close();
                                        }
                                        z12 = false;
                                        if (z12) {
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        outputStream = outputStream3;
                                        inputStream = inputStream2;
                                        httpsURLConnection = httpsURLConnection2;
                                        byteArrayOutputStream = null;
                                    }
                                    try {
                                        byte[] bArr = new byte[1024];
                                        while (true) {
                                            int i12 = inputStream2.read(bArr);
                                            if (i12 == -1) {
                                                break;
                                            } else {
                                                byteArrayOutputStream.write(bArr, 0, i12);
                                            }
                                        }
                                        AbstractC4804g.this.f11767dP = new String(byteArrayOutputStream.toByteArray(), "utf-8");
                                        if (z11) {
                                            AbstractC4804g.this.f11771dT = byteArrayOutputStream.toByteArray();
                                        }
                                        AbstractC4804g.this.mo12653a(true);
                                        z12 = true;
                                    } catch (Error unused13) {
                                        outputStream = outputStream3;
                                        httpsURLConnection = httpsURLConnection2;
                                        Log.d("baidu_location_service", "NetworkCommunicationError!");
                                        if (httpsURLConnection != null) {
                                        }
                                        if (outputStream != null) {
                                        }
                                        if (inputStream2 != null) {
                                        }
                                        if (byteArrayOutputStream != null) {
                                        }
                                        z12 = false;
                                        if (z12) {
                                        }
                                    } catch (Exception unused14) {
                                        outputStream2 = outputStream3;
                                        httpsURLConnection = httpsURLConnection2;
                                        Log.d("baidu_location_service", "NetworkCommunicationException!");
                                        if (httpsURLConnection != null) {
                                        }
                                        if (outputStream2 != null) {
                                        }
                                        if (inputStream2 != null) {
                                        }
                                        if (byteArrayOutputStream != null) {
                                        }
                                        z12 = false;
                                        if (z12) {
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        outputStream = outputStream3;
                                        inputStream = inputStream2;
                                        httpsURLConnection = httpsURLConnection2;
                                        if (httpsURLConnection != null) {
                                        }
                                        if (outputStream != null) {
                                        }
                                        if (inputStream != null) {
                                        }
                                        if (byteArrayOutputStream != null) {
                                        }
                                    }
                                } else {
                                    z12 = false;
                                    inputStream2 = null;
                                    byteArrayOutputStream = null;
                                }
                                httpsURLConnection2.disconnect();
                                try {
                                    outputStream3.close();
                                } catch (Exception unused15) {
                                    Log.d("baidu_location_service", "close os IOException!");
                                }
                                if (inputStream2 != null) {
                                    try {
                                        inputStream2.close();
                                    } catch (Exception unused16) {
                                        Log.d("baidu_location_service", "close is IOException!");
                                    }
                                }
                                if (byteArrayOutputStream != null) {
                                    try {
                                        byteArrayOutputStream.close();
                                    } catch (Exception unused17) {
                                        Log.d("baidu_location_service", "close baos IOException!");
                                    }
                                }
                                httpsURLConnection = httpsURLConnection2;
                            } catch (Error unused18) {
                                outputStream = outputStream3;
                                httpsURLConnection = httpsURLConnection2;
                                inputStream2 = null;
                                byteArrayOutputStream = null;
                                Log.d("baidu_location_service", "NetworkCommunicationError!");
                                if (httpsURLConnection != null) {
                                }
                                if (outputStream != null) {
                                }
                                if (inputStream2 != null) {
                                }
                                if (byteArrayOutputStream != null) {
                                }
                                z12 = false;
                                if (z12) {
                                }
                            } catch (Exception unused19) {
                                outputStream2 = outputStream3;
                                httpsURLConnection = httpsURLConnection2;
                                inputStream2 = null;
                                byteArrayOutputStream = null;
                                Log.d("baidu_location_service", "NetworkCommunicationException!");
                                if (httpsURLConnection != null) {
                                }
                                if (outputStream2 != null) {
                                }
                                if (inputStream2 != null) {
                                }
                                if (byteArrayOutputStream != null) {
                                }
                                z12 = false;
                                if (z12) {
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                outputStream = outputStream3;
                                httpsURLConnection = httpsURLConnection2;
                                byteArrayOutputStream = null;
                                inputStream = null;
                                if (httpsURLConnection != null) {
                                }
                                if (outputStream != null) {
                                }
                                if (inputStream != null) {
                                }
                                if (byteArrayOutputStream != null) {
                                }
                            }
                        } catch (Error unused20) {
                        } catch (Exception unused21) {
                        } catch (Throwable th7) {
                            th = th7;
                        }
                        if (z12) {
                            break;
                        } else {
                            i11--;
                        }
                    }
                    if (i11 > 0) {
                        AbstractC4804g.f11764dZ = 0;
                        return;
                    }
                    AbstractC4804g.f11764dZ++;
                    AbstractC4804g abstractC4804g2 = AbstractC4804g.this;
                    abstractC4804g2.f11767dP = null;
                    abstractC4804g2.mo12653a(false);
                }
            }.start();
        } catch (Throwable unused) {
            mo12653a(false);
        }
    }
}
