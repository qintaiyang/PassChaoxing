package com.chaoxing.download;

import android.accounts.NetworkErrorException;
import android.content.Context;
import android.text.TextUtils;
import androidx.activity.C0264s;
import bb.C2936a;
import com.chaoxing.download.error.FileAlreadyExistException;
import com.chaoxing.download.error.NoMemoryException;
import com.fanzhou.util.C26107m;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentationHttpClient;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.MalformedURLException;
import org.apache.commons.httpclient.cookie.CookiePolicy;
import org.apache.http.HttpResponse;
import org.apache.http.HttpVersion;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.UsernamePasswordCredentials;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.params.HttpClientParams;
import org.apache.http.conn.ConnectTimeoutException;
import org.apache.http.conn.params.ConnManagerParams;
import org.apache.http.conn.params.ConnPerRouteBean;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpProtocolParams;
import p064cb.C3172c;
import p064cb.C3173d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.download.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6860g extends MyAsyncTask<Void, Long, Long> {

    /* renamed from: E */
    public static final int f21507E = 30000;

    /* renamed from: F */
    public static final int f21508F = 8192;

    /* renamed from: G */
    public static final int f21509G = 10;

    /* renamed from: H */
    public static final int f21510H = 0;

    /* renamed from: I */
    public static final int f21511I = 1;

    /* renamed from: J */
    public static final int f21512J = 2;

    /* renamed from: K */
    public static final String f21513K = "DownloadTask";

    /* renamed from: L */
    public static final boolean f21514L = false;

    /* renamed from: M */
    public static final String f21515M = ".temp";

    /* renamed from: N */
    public static final int f21516N = 30000;

    /* renamed from: O */
    public static final int f21517O = 30000;

    /* renamed from: P */
    public static final int f21518P = 60000;

    /* renamed from: Q */
    public static final int f21519Q = 90000;

    /* renamed from: A */
    public HttpResponse f21520A;

    /* renamed from: B */
    public String f21521B;

    /* renamed from: C */
    public String f21522C;

    /* renamed from: D */
    public boolean f21523D;

    /* renamed from: g */
    public String f21524g;

    /* renamed from: h */
    public File f21525h;

    /* renamed from: i */
    public File f21526i;

    /* renamed from: j */
    public String f21527j;

    /* renamed from: k */
    public String f21528k;

    /* renamed from: l */
    public RandomAccessFile f21529l;

    /* renamed from: m */
    public C6856c f21530m;

    /* renamed from: n */
    public Context f21531n;

    /* renamed from: o */
    public long f21532o;

    /* renamed from: p */
    public long f21533p;

    /* renamed from: q */
    public long f21534q;

    /* renamed from: r */
    public long f21535r;

    /* renamed from: s */
    public long f21536s;

    /* renamed from: t */
    public long f21537t;

    /* renamed from: u */
    public Throwable f21538u;

    /* renamed from: v */
    public boolean f21539v;

    /* renamed from: w */
    public int f21540w;

    /* renamed from: x */
    public String f21541x;

    /* renamed from: y */
    public HttpClient f21542y;

    /* renamed from: z */
    public HttpGet f21543z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.download.g$a */
    public final class a extends RandomAccessFile {

        /* renamed from: a */
        public long f21544a;

        public a(File file, String mode) throws FileNotFoundException {
            super(file, mode);
            this.f21544a = 0L;
        }

        @Override // java.io.RandomAccessFile, java.io.DataOutput
        public void write(byte[] buffer, int offset, int count) throws IOException {
            super.write(buffer, offset, count);
            long j11 = this.f21544a + count;
            this.f21544a = j11;
            C6860g.this.m25039r(Long.valueOf(j11));
        }
    }

    public C6860g(C6860g task) throws MalformedURLException {
        this(task.f21531n, task.f21524g, task.f21527j, task.f21528k, null);
        this.f21530m = task.f21530m;
    }

    @Override // com.chaoxing.download.MyAsyncTask
    /* renamed from: M, reason: merged with bridge method [inline-methods] */
    public void mo25037p(Long... progress) {
        this.f21532o = progress[0].longValue();
        if (progress.length > 1) {
            long jLongValue = progress[1].longValue();
            this.f21533p = jLongValue;
            if (jLongValue == -1) {
                this.f21530m.mo23745j(this.f21524g, this.f21538u);
                return;
            } else {
                this.f21530m.mo23744i(this.f21524g, this.f21531n, this.f21532o, jLongValue);
                return;
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f21536s;
        this.f21537t = jCurrentTimeMillis;
        long j11 = this.f21532o;
        long j12 = this.f21533p;
        this.f21534q = (100 * j11) / j12;
        long j13 = j11 / jCurrentTimeMillis;
        this.f21535r = j13;
        this.f21530m.mo23742g(this.f21524g, j11, j12, j13);
    }

    /* renamed from: P */
    private void m25133P() throws IOException {
        if (this.f21520A.getStatusLine().getStatusCode() == 302) {
            this.f21527j = this.f21520A.getFirstHeader("Location").getValue();
            HttpGet httpGet = new HttpGet(this.f21527j);
            HttpClient httpClient = this.f21542y;
            HttpResponse httpResponseExecute = !C0264s.m968a(httpClient) ? httpClient.execute(httpGet) : NBSInstrumentationHttpClient.execute(httpClient, httpGet);
            this.f21520A = httpResponseExecute;
            if (httpResponseExecute.getStatusLine().getStatusCode() == 302) {
                m25133P();
            }
        }
    }

    /* renamed from: t */
    private void m25134t() {
        try {
            HttpClient httpClient = this.f21542y;
            if (httpClient instanceof C2936a) {
                ((C2936a) httpClient).m4178d();
            } else if (httpClient instanceof DefaultHttpClient) {
                ((DefaultHttpClient) httpClient).getConnectionManager().shutdown();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: w */
    private long m25135w() throws NetworkErrorException, FileAlreadyExistException, NoMemoryException, IOException {
        if (!C3172c.m5391b(this.f21531n)) {
            throw new NetworkErrorException("Network blocked.");
        }
        m25150O();
        HttpGet httpGet = new HttpGet(this.f21527j);
        this.f21543z = httpGet;
        HttpClient httpClient = this.f21542y;
        this.f21520A = !C0264s.m968a(httpClient) ? httpClient.execute(httpGet) : NBSInstrumentationHttpClient.execute(httpClient, httpGet);
        m25133P();
        int statusCode = this.f21520A.getStatusLine().getStatusCode();
        if (statusCode != 200 && statusCode != 206) {
            throw new IOException("Download incomplete, " + this.f21520A.getStatusLine().toString());
        }
        this.f21533p = this.f21520A.getEntity().getContentLength();
        if (this.f21525h.exists() && this.f21533p == this.f21525h.length()) {
            throw new FileAlreadyExistException("Output file already exists. Skipping download.");
        }
        if (!this.f21526i.exists()) {
            File parentFile = this.f21526i.getParentFile();
            if (!parentFile.exists()) {
                parentFile.mkdirs();
            }
            this.f21526i.createNewFile();
        }
        if (this.f21533p - this.f21526i.length() > C3173d.m5393b(this.f21531n)) {
            throw new NoMemoryException("SD card no memory.");
        }
        m25039r(0L);
        this.f21529l = new a(this.f21526i, "rw");
        int iM25156u = m25156u(this.f21520A.getEntity().getContent(), this.f21529l);
        long j11 = this.f21533p;
        if (j11 <= 0 || iM25156u == j11 || this.f21539v) {
            return iM25156u;
        }
        throw new IOException("Download incomplete: " + iM25156u + " != " + this.f21533p);
    }

    /* renamed from: A */
    public String m25136A() {
        return this.f21524g;
    }

    /* renamed from: B */
    public InterfaceC6842a m25137B() {
        return this.f21530m;
    }

    /* renamed from: C */
    public String m25138C() {
        return this.f21521B;
    }

    /* renamed from: D */
    public String m25139D() {
        return this.f21522C;
    }

    /* renamed from: E */
    public long m25140E() {
        return this.f21533p;
    }

    /* renamed from: F */
    public long m25141F() {
        return this.f21537t;
    }

    /* renamed from: G */
    public String m25142G() {
        return this.f21527j;
    }

    /* renamed from: H */
    public String m25143H() {
        return this.f21541x;
    }

    /* renamed from: I */
    public final DefaultHttpClient m25144I(String userAgent) {
        String str = this.f21541x;
        if (str != null) {
            userAgent = str;
        } else {
            this.f21541x = C26107m.f100226a;
        }
        BasicHttpParams basicHttpParams = new BasicHttpParams();
        ConnManagerParams.setMaxTotalConnections(basicHttpParams, 64);
        ConnManagerParams.setMaxConnectionsPerRoute(basicHttpParams, new ConnPerRouteBean(32));
        HttpClientParams.setCookiePolicy(basicHttpParams, CookiePolicy.BROWSER_COMPATIBILITY);
        HttpProtocolParams.setVersion(basicHttpParams, HttpVersion.HTTP_1_1);
        HttpProtocolParams.setUserAgent(basicHttpParams, userAgent);
        HttpConnectionParams.setSocketBufferSize(basicHttpParams, 8192);
        HttpConnectionParams.setConnectionTimeout(basicHttpParams, 30000);
        HttpConnectionParams.setLinger(basicHttpParams, 8000);
        HttpConnectionParams.setSoTimeout(basicHttpParams, 30000);
        return new DefaultHttpClient(basicHttpParams);
    }

    /* renamed from: J */
    public boolean m25145J() {
        return this.f21539v;
    }

    /* renamed from: K */
    public boolean m25146K() {
        return this.f21523D;
    }

    @Override // com.chaoxing.download.MyAsyncTask
    /* renamed from: L, reason: merged with bridge method [inline-methods] */
    public void mo25035n(Long result) {
        if (this.f21539v) {
            this.f21530m.mo23738b(this.f21524g);
        } else if (result.longValue() == -1 || this.f21538u != null) {
            this.f21530m.mo23745j(this.f21524g, this.f21538u);
        } else {
            this.f21526i.renameTo(this.f21525h);
            this.f21530m.mo23739d(this.f21524g);
        }
    }

    /* renamed from: N */
    public void m25149N(InterfaceC6842a listener) {
        this.f21530m.m25082c(listener);
    }

    /* renamed from: O */
    public final void m25150O() {
        if (!this.f21523D) {
            this.f21542y = C2936a.m4174j("DownloadTask");
            return;
        }
        DefaultHttpClient defaultHttpClientM25144I = m25144I("DownloadTask");
        this.f21542y = defaultHttpClientM25144I;
        if (this.f21521B != null && this.f21522C != null) {
            defaultHttpClientM25144I.getCredentialsProvider().setCredentials(new AuthScope(null, -1, null), new UsernamePasswordCredentials(this.f21521B, this.f21522C));
        }
        this.f21542y.getParams().setParameter("http.connection.timeout", 60000);
        this.f21542y.getParams().setParameter("http.socket.timeout", 90000);
    }

    /* renamed from: Q */
    public void m25151Q(String loginName) {
        this.f21521B = loginName;
    }

    /* renamed from: R */
    public void m25152R(String loginPw) {
        this.f21522C = loginPw;
    }

    /* renamed from: S */
    public void m25153S(boolean isOpdsDownload) {
        this.f21523D = isOpdsDownload;
    }

    /* renamed from: T */
    public void m25154T(String userAgent) {
        this.f21541x = userAgent;
    }

    public boolean equals(Object o11) {
        if (o11 != null) {
            this.f21524g.equals(((C6860g) o11).m25136A());
        }
        return super.equals(o11);
    }

    public int hashCode() {
        return this.f21524g.hashCode();
    }

    /* renamed from: s */
    public void m25155s(InterfaceC6842a listener) {
        this.f21530m.m25081a(listener);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0081, code lost:
    
        return r10;
     */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int m25156u(InputStream input, RandomAccessFile out) throws NetworkErrorException, IOException {
        int i11;
        if (input == null || out == null) {
            return -1;
        }
        byte[] bArr = new byte[8192];
        BufferedInputStream bufferedInputStream = new BufferedInputStream(input, 8192);
        long jCurrentTimeMillis = -1;
        int i12 = 0;
        while (true) {
            try {
                if (this.f21539v || (i11 = bufferedInputStream.read(bArr, 0, 8192)) == -1) {
                    break;
                }
                out.write(bArr, 0, i11);
                i12 += i11;
                int i13 = this.f21540w;
                if (i13 > 10) {
                    this.f21540w = 0;
                } else {
                    this.f21540w = i13 + 1;
                }
                if (!C3172c.m5391b(this.f21531n)) {
                    throw new NetworkErrorException("Network blocked.");
                }
                if (this.f21535r != 0) {
                    jCurrentTimeMillis = -1;
                } else if (jCurrentTimeMillis <= 0) {
                    jCurrentTimeMillis = System.currentTimeMillis();
                } else if (System.currentTimeMillis() - jCurrentTimeMillis > 30000) {
                    throw new ConnectTimeoutException("connection time out.");
                }
            } finally {
                m25134t();
                this.f21542y = null;
                out.close();
                bufferedInputStream.close();
                input.close();
            }
        }
    }

    /* renamed from: x */
    public long m25158x() {
        return this.f21534q;
    }

    /* renamed from: y */
    public long m25159y() {
        return this.f21532o;
    }

    /* renamed from: z */
    public long m25160z() {
        return this.f21535r;
    }

    public C6860g(Context context, String url, String path) throws MalformedURLException {
        this(context, null, url, path, null);
    }

    @Override // com.chaoxing.download.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ Long mo25026e(Void[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Long lM25157v = m25157v(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return lM25157v;
    }

    @Override // com.chaoxing.download.MyAsyncTask
    /* renamed from: l */
    public void mo25033l() {
        super.mo25033l();
        this.f21539v = true;
    }

    @Override // com.chaoxing.download.MyAsyncTask
    /* renamed from: o */
    public void mo25036o() {
        this.f21536s = System.currentTimeMillis();
        this.f21530m.mo23740e(this.f21524g);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0016  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Long m25157v(Void... params) {
        long jM25135w;
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            try {
                try {
                    try {
                        try {
                            jM25135w = m25135w();
                            if (this.f21542y != null) {
                                m25134t();
                            }
                        } catch (FileAlreadyExistException e11) {
                            this.f21538u = e11;
                            if (this.f21542y != null) {
                                m25134t();
                            }
                            jM25135w = -1;
                            Long lValueOf = Long.valueOf(jM25135w);
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return lValueOf;
                        }
                    } catch (Throwable th2) {
                        this.f21538u = th2;
                        if (this.f21542y != null) {
                        }
                        jM25135w = -1;
                        Long lValueOf2 = Long.valueOf(jM25135w);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return lValueOf2;
                    }
                } catch (NoMemoryException e12) {
                    this.f21538u = e12;
                    if (this.f21542y != null) {
                    }
                    jM25135w = -1;
                    Long lValueOf22 = Long.valueOf(jM25135w);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return lValueOf22;
                } catch (Exception e13) {
                    this.f21538u = e13;
                    if (this.f21542y != null) {
                    }
                    jM25135w = -1;
                    Long lValueOf222 = Long.valueOf(jM25135w);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return lValueOf222;
                }
            } catch (NetworkErrorException e14) {
                this.f21538u = e14;
                if (this.f21542y != null) {
                }
                jM25135w = -1;
                Long lValueOf2222 = Long.valueOf(jM25135w);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return lValueOf2222;
            } catch (IOException e15) {
                this.f21538u = e15;
                if (this.f21542y != null) {
                }
                jM25135w = -1;
                Long lValueOf22222 = Long.valueOf(jM25135w);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return lValueOf22222;
            }
            Long lValueOf222222 = Long.valueOf(jM25135w);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return lValueOf222222;
        } catch (Throwable th3) {
            if (this.f21542y != null) {
                m25134t();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw th3;
        }
    }

    public C6860g(Context context, String taskId, String url, String path) throws MalformedURLException {
        this(context, taskId, url, path, null);
    }

    public C6860g(Context context, String url, String path, InterfaceC6842a listener) throws MalformedURLException {
        this(context, null, url, path, null);
    }

    public C6860g(Context context, String taskId, String url, String path, InterfaceC6842a listener) throws MalformedURLException {
        this.f21538u = null;
        this.f21539v = false;
        this.f21540w = 0;
        this.f21523D = false;
        this.f21524g = taskId;
        if (TextUtils.isEmpty(taskId)) {
            this.f21524g = url;
        }
        this.f21527j = url;
        this.f21528k = path;
        this.f21525h = new File(this.f21528k);
        this.f21526i = new File(this.f21525h.getParent(), this.f21525h.getName() + ".temp");
        this.f21531n = context;
        C6856c c6856c = new C6856c();
        this.f21530m = c6856c;
        c6856c.m25081a(listener);
    }
}
