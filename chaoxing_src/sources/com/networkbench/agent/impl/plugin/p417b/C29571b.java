package com.networkbench.agent.impl.plugin.p417b;

import android.text.TextUtils;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.plugin.p422g.p423a.C29608b;
import com.networkbench.agent.impl.plugin.p422g.p423a.C29612f;
import com.networkbench.agent.impl.plugin.p422g.p423a.p424a.C29606c;
import com.networkbench.agent.impl.util.C29680ae;
import com.networkbench.agent.impl.util.C29682ag;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.plugin.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29571b {

    /* renamed from: k */
    protected static InterfaceC29242e f111606k = C29243f.m117462a();

    /* renamed from: a */
    String f111607a;

    /* renamed from: b */
    long f111608b;

    /* renamed from: c */
    String f111609c;

    /* renamed from: d */
    String f111610d;

    /* renamed from: e */
    String f111611e;

    /* renamed from: f */
    long f111612f;

    /* renamed from: g */
    int f111613g;

    /* renamed from: h */
    int f111614h;

    /* renamed from: i */
    int f111615i;

    /* renamed from: j */
    Map<String, List<String>> f111616j = new HashMap();

    /* renamed from: l */
    private String f111617l;

    /* renamed from: a */
    public void m118912a() throws Exception {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f111611e = m118910c();
            m118909b();
            HttpURLConnection httpURLConnectionM118911d = m118911d();
            httpURLConnectionM118911d.setConnectTimeout(30000);
            httpURLConnectionM118911d.setReadTimeout(30000);
            try {
                httpURLConnectionM118911d.connect();
                try {
                    this.f111616j = httpURLConnectionM118911d.getHeaderFields();
                } catch (Throwable unused) {
                    C29245h.m117478e("DownloadPlugin  response  headerFields :   null  ");
                }
                if (httpURLConnectionM118911d.getResponseCode() == 200) {
                    this.f111613g = m118907a(new BufferedInputStream(httpURLConnectionM118911d.getInputStream()));
                } else if (httpURLConnectionM118911d.getResponseCode() >= 400) {
                    this.f111607a = "HTTP statusCode: " + httpURLConnectionM118911d.getResponseCode();
                }
                this.f111615i = C29680ae.m119552b(this.f111611e);
                httpURLConnectionM118911d.disconnect();
                this.f111608b = System.currentTimeMillis() - jCurrentTimeMillis;
            } catch (Throwable th2) {
                this.f111615i = C29680ae.m119552b(this.f111611e);
                httpURLConnectionM118911d.disconnect();
                this.f111608b = System.currentTimeMillis() - jCurrentTimeMillis;
                throw th2;
            }
        } catch (IOException e11) {
            this.f111607a = e11.getMessage();
        }
    }

    /* renamed from: b */
    private void m118909b() throws Exception {
        if (TextUtils.isEmpty(this.f111611e)) {
            return;
        }
        if (C29682ag.m119675m(this.f111611e)) {
            this.f111610d = this.f111611e;
        } else {
            C29608b.m119111a(this.f111611e, new C29612f(), new C29608b.a() { // from class: com.networkbench.agent.impl.plugin.b.b.1
                @Override // com.networkbench.agent.impl.plugin.p422g.p423a.C29608b.a
                /* renamed from: a */
                public void mo118906a(C29608b.b bVar) {
                    if (bVar == null) {
                        return;
                    }
                    C29571b.this.f111607a = bVar.f111831d;
                    C29606c[] c29606cArr = bVar.f111830c;
                    if (c29606cArr == null) {
                        return;
                    }
                    for (C29606c c29606c : c29606cArr) {
                        C29571b.f111606k.mo117454a("record type:" + c29606c.f111819d + ", cname:" + c29606c.f111818c);
                        if (c29606c.f111819d == 1 && TextUtils.isEmpty(C29571b.this.f111610d)) {
                            C29571b c29571b = C29571b.this;
                            c29571b.f111610d = c29606c.f111818c;
                            c29571b.f111612f = bVar.f111829b;
                        }
                        if (c29606c.f111819d == 5) {
                            C29571b.this.f111609c = c29606c.f111818c;
                        }
                    }
                }
            });
        }
    }

    /* renamed from: c */
    private String m118910c() {
        try {
            return new URL(this.f111617l).getHost();
        } catch (Exception e11) {
            f111606k.mo117461e("DownloadPlugin get hostName error: " + e11.getMessage());
            return "";
        }
    }

    /* renamed from: d */
    private HttpURLConnection m118911d() throws IOException {
        return (HttpURLConnection) new URL(this.f111617l).openConnection();
    }

    public String toString() {
        return "VisitDownUrl{urlStr='" + this.f111617l + "', exception='" + this.f111607a + "', networktime=" + this.f111608b + ", cName='" + this.f111609c + "', ip='" + this.f111610d + "', host='" + this.f111611e + "', dnsTime=" + this.f111612f + ", downloadSize=" + this.f111613g + ", limitSize=" + this.f111614h + '}';
    }

    public C29571b(String str, int i11) {
        this.f111617l = str;
        this.f111614h = i11 * 1048576;
        C29245h.m117478e("downloadSizeLimit:" + this.f111614h);
        this.f111607a = "";
        this.f111609c = "";
        this.f111610d = "";
        this.f111611e = "";
        this.f111615i = 0;
    }

    /* renamed from: a */
    private void m118908a(HttpURLConnection httpURLConnection) {
        httpURLConnection.getHeaderFields();
    }

    /* renamed from: a */
    private int m118907a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        do {
            int i11 = inputStream.read(bArr);
            if (i11 == -1) {
                break;
            }
            byteArrayOutputStream.write(bArr, 0, i11);
        } while (byteArrayOutputStream.size() < this.f111614h);
        inputStream.close();
        return byteArrayOutputStream.size();
    }
}
