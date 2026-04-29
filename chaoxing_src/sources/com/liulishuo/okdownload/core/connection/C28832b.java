package com.liulishuo.okdownload.core.connection;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.C28859l;
import com.liulishuo.okdownload.InterfaceC28855h;
import com.liulishuo.okdownload.core.C28829c;
import com.liulishuo.okdownload.core.connection.InterfaceC28831a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.liulishuo.okdownload.core.connection.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28832b implements InterfaceC28831a, InterfaceC28831a.a {

    /* renamed from: f */
    public static final String f108488f = "DownloadUrlConnection";

    /* renamed from: b */
    public URLConnection f108489b;

    /* renamed from: c */
    public a f108490c;

    /* renamed from: d */
    public URL f108491d;

    /* renamed from: e */
    public InterfaceC28855h f108492e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.liulishuo.okdownload.core.connection.b$a */
    public static class a {

        /* renamed from: a */
        public Proxy f108493a;

        /* renamed from: b */
        public Integer f108494b;

        /* renamed from: c */
        public Integer f108495c;

        /* renamed from: e */
        public a m115111e(Proxy proxy) {
            this.f108493a = proxy;
            return this;
        }

        /* renamed from: d */
        public a m115110d(int i11) {
            this.f108495c = Integer.valueOf(i11);
            return this;
        }

        /* renamed from: f */
        public a m115112f(int i11) {
            this.f108494b = Integer.valueOf(i11);
            return this;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.liulishuo.okdownload.core.connection.b$b */
    public static class b implements InterfaceC28831a.b {

        /* renamed from: a */
        public final a f108496a;

        public b() {
            this(null);
        }

        public b(a aVar) {
            this.f108496a = aVar;
        }

        /* renamed from: a */
        public InterfaceC28831a m115113a(URL url) throws IOException {
            return new C28832b(url, this.f108496a);
        }

        @Override // com.liulishuo.okdownload.core.connection.InterfaceC28831a.b
        public InterfaceC28831a create(String str) throws IOException {
            return new C28832b(str, this.f108496a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.liulishuo.okdownload.core.connection.b$c */
    public static final class c implements InterfaceC28855h {

        /* renamed from: a */
        public String f108497a;

        @Override // com.liulishuo.okdownload.InterfaceC28855h
        @Nullable
        /* renamed from: a */
        public String mo115114a() {
            return this.f108497a;
        }

        @Override // com.liulishuo.okdownload.InterfaceC28855h
        /* renamed from: b */
        public void mo115115b(InterfaceC28831a interfaceC28831a, InterfaceC28831a.a aVar, Map<String, List<String>> map) throws IOException {
            C28832b c28832b = (C28832b) interfaceC28831a;
            int i11 = 0;
            for (int responseCode = aVar.getResponseCode(); C28859l.m115347b(responseCode); responseCode = c28832b.getResponseCode()) {
                c28832b.release();
                i11++;
                if (i11 <= 10) {
                    this.f108497a = C28859l.m115346a(aVar, responseCode);
                    c28832b.f108491d = new URL(this.f108497a);
                    c28832b.m115106h();
                    C28829c.m115068b(map, c28832b);
                    c28832b.f108489b.connect();
                } else {
                    throw new ProtocolException("Too many redirect requests: " + i11);
                }
            }
        }
    }

    public C28832b(URLConnection uRLConnection) {
        this(uRLConnection, new c());
    }

    public C28832b(URLConnection uRLConnection, InterfaceC28855h interfaceC28855h) {
        this.f108489b = uRLConnection;
        this.f108491d = uRLConnection.getURL();
        this.f108492e = interfaceC28855h;
    }

    @Override // com.liulishuo.okdownload.core.connection.InterfaceC28831a.a
    /* renamed from: a */
    public String mo115097a() {
        return this.f108492e.mo115114a();
    }

    @Override // com.liulishuo.okdownload.core.connection.InterfaceC28831a
    public void addHeader(String str, String str2) {
        this.f108489b.addRequestProperty(str, str2);
    }

    @Override // com.liulishuo.okdownload.core.connection.InterfaceC28831a.a
    /* renamed from: b */
    public Map<String, List<String>> mo115098b() {
        return this.f108489b.getHeaderFields();
    }

    @Override // com.liulishuo.okdownload.core.connection.InterfaceC28831a.a
    /* renamed from: c */
    public String mo115099c(String str) {
        return this.f108489b.getHeaderField(str);
    }

    @Override // com.liulishuo.okdownload.core.connection.InterfaceC28831a
    /* renamed from: d */
    public boolean mo115100d(@NonNull String str) throws ProtocolException {
        URLConnection uRLConnection = this.f108489b;
        if (!(uRLConnection instanceof HttpURLConnection)) {
            return false;
        }
        ((HttpURLConnection) uRLConnection).setRequestMethod(str);
        return true;
    }

    @Override // com.liulishuo.okdownload.core.connection.InterfaceC28831a
    /* renamed from: e */
    public Map<String, List<String>> mo115101e() {
        return this.f108489b.getRequestProperties();
    }

    @Override // com.liulishuo.okdownload.core.connection.InterfaceC28831a
    /* renamed from: f */
    public String mo115102f(String str) {
        return this.f108489b.getRequestProperty(str);
    }

    @Override // com.liulishuo.okdownload.core.connection.InterfaceC28831a.a
    public InputStream getInputStream() throws IOException {
        return this.f108489b.getInputStream();
    }

    @Override // com.liulishuo.okdownload.core.connection.InterfaceC28831a.a
    public int getResponseCode() throws IOException {
        URLConnection uRLConnection = this.f108489b;
        if (uRLConnection instanceof HttpURLConnection) {
            return ((HttpURLConnection) uRLConnection).getResponseCode();
        }
        return 0;
    }

    /* renamed from: h */
    public void m115106h() throws IOException {
        C28829c.m115075i(f108488f, "config connection for " + this.f108491d);
        a aVar = this.f108490c;
        if (aVar == null || aVar.f108493a == null) {
            this.f108489b = NBSInstrumentation.openConnection(this.f108491d.openConnection());
        } else {
            this.f108489b = NBSInstrumentation.openConnectionWithProxy(this.f108491d.openConnection(this.f108490c.f108493a));
        }
        URLConnection uRLConnection = this.f108489b;
        if (uRLConnection instanceof HttpURLConnection) {
            ((HttpURLConnection) uRLConnection).setInstanceFollowRedirects(false);
        }
        a aVar2 = this.f108490c;
        if (aVar2 != null) {
            if (aVar2.f108494b != null) {
                this.f108489b.setReadTimeout(this.f108490c.f108494b.intValue());
            }
            if (this.f108490c.f108495c != null) {
                this.f108489b.setConnectTimeout(this.f108490c.f108495c.intValue());
            }
        }
    }

    @Override // com.liulishuo.okdownload.core.connection.InterfaceC28831a
    public void release() throws IOException {
        try {
            InputStream inputStream = this.f108489b.getInputStream();
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (IOException unused) {
        }
    }

    @Override // com.liulishuo.okdownload.core.connection.InterfaceC28831a
    public InterfaceC28831a.a execute() throws IOException {
        Map<String, List<String>> mapMo115101e = mo115101e();
        this.f108489b.connect();
        this.f108492e.mo115115b(this, this, mapMo115101e);
        return this;
    }

    public C28832b(String str, a aVar) throws IOException {
        this(new URL(str), aVar);
    }

    public C28832b(URL url, a aVar) throws IOException {
        this(url, aVar, new c());
    }

    public C28832b(URL url, a aVar, InterfaceC28855h interfaceC28855h) throws IOException {
        this.f108490c = aVar;
        this.f108491d = url;
        this.f108492e = interfaceC28855h;
        m115106h();
    }

    public C28832b(String str) throws IOException {
        this(str, (a) null);
    }
}
