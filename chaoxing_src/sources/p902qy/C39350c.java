package p902qy;

import bz.C3035a;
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
/* renamed from: qy.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C39350c implements InterfaceC39349b {

    /* renamed from: c */
    public URLConnection f143093c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: qy.c$a */
    public static class a {

        /* renamed from: a */
        public Proxy f143094a;

        /* renamed from: b */
        public Integer f143095b;

        /* renamed from: c */
        public Integer f143096c;

        /* renamed from: e */
        public a m160100e(Proxy proxy) {
            this.f143094a = proxy;
            return this;
        }

        /* renamed from: d */
        public a m160099d(int i11) {
            this.f143096c = Integer.valueOf(i11);
            return this;
        }

        /* renamed from: f */
        public a m160101f(int i11) {
            this.f143095b = Integer.valueOf(i11);
            return this;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: qy.c$b */
    public static class b implements C3035a.b {

        /* renamed from: a */
        public final a f143097a;

        public b() {
            this(null);
        }

        public b(a aVar) {
            this.f143097a = aVar;
        }

        /* renamed from: a */
        public InterfaceC39349b m160102a(URL url) throws IOException {
            return new C39350c(url, this.f143097a);
        }

        @Override // bz.C3035a.b
        public InterfaceC39349b create(String str) throws IOException {
            return new C39350c(str, this.f143097a);
        }
    }

    public C39350c(String str, a aVar) throws IOException {
        this(new URL(str), aVar);
    }

    @Override // p902qy.InterfaceC39349b
    /* renamed from: f */
    public boolean mo160095f(String str, long j11) {
        return false;
    }

    public C39350c(URL url, a aVar) throws IOException {
        if (aVar == null || aVar.f143094a == null) {
            this.f143093c = NBSInstrumentation.openConnection(url.openConnection());
        } else {
            this.f143093c = NBSInstrumentation.openConnectionWithProxy(url.openConnection(aVar.f143094a));
        }
        URLConnection uRLConnection = this.f143093c;
        if (uRLConnection instanceof HttpURLConnection) {
            ((HttpURLConnection) uRLConnection).setInstanceFollowRedirects(false);
        }
        if (aVar != null) {
            if (aVar.f143095b != null) {
                this.f143093c.setReadTimeout(aVar.f143095b.intValue());
            }
            if (aVar.f143096c != null) {
                this.f143093c.setConnectTimeout(aVar.f143096c.intValue());
            }
        }
    }

    @Override // p902qy.InterfaceC39349b
    /* renamed from: a */
    public void mo160090a() throws IOException {
        try {
            this.f143093c.getInputStream().close();
        } catch (IOException unused) {
        }
    }

    @Override // p902qy.InterfaceC39349b
    public void addHeader(String str, String str2) {
        this.f143093c.addRequestProperty(str, str2);
    }

    @Override // p902qy.InterfaceC39349b
    /* renamed from: b */
    public Map<String, List<String>> mo160091b() {
        return this.f143093c.getHeaderFields();
    }

    @Override // p902qy.InterfaceC39349b
    /* renamed from: c */
    public String mo160092c(String str) {
        return this.f143093c.getHeaderField(str);
    }

    @Override // p902qy.InterfaceC39349b
    /* renamed from: d */
    public boolean mo160093d(String str) throws ProtocolException {
        URLConnection uRLConnection = this.f143093c;
        if (!(uRLConnection instanceof HttpURLConnection)) {
            return false;
        }
        ((HttpURLConnection) uRLConnection).setRequestMethod(str);
        return true;
    }

    @Override // p902qy.InterfaceC39349b
    /* renamed from: e */
    public Map<String, List<String>> mo160094e() {
        return this.f143093c.getRequestProperties();
    }

    @Override // p902qy.InterfaceC39349b
    public void execute() throws IOException {
        this.f143093c.connect();
    }

    @Override // p902qy.InterfaceC39349b
    public InputStream getInputStream() throws IOException {
        return this.f143093c.getInputStream();
    }

    @Override // p902qy.InterfaceC39349b
    public int getResponseCode() throws IOException {
        URLConnection uRLConnection = this.f143093c;
        if (uRLConnection instanceof HttpURLConnection) {
            return ((HttpURLConnection) uRLConnection).getResponseCode();
        }
        return 0;
    }

    public C39350c(String str) throws IOException {
        this(str, (a) null);
    }
}
