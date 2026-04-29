package com.chaoxing.download;

import android.accounts.NetworkErrorException;
import android.content.Context;
import android.text.TextUtils;
import android.webkit.URLUtil;
import androidx.activity.C0264s;
import bb.C2936a;
import com.chaoxing.download.error.FileAlreadyExistException;
import com.chaoxing.download.error.NoMemoryException;
import com.fanzhou.util.C26107m;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentationHttpClient;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import org.apache.http.Header;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.conn.ConnectTimeoutException;
import org.apache.http.impl.client.DefaultHttpClient;
import p012ab.C0120c;
import p064cb.C3172c;
import p064cb.C3173d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.download.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6858e extends MyAsyncTask<Void, Long, Long> {

    /* renamed from: D */
    public static final int f21472D = 30000;

    /* renamed from: E */
    public static final int f21473E = 102400;

    /* renamed from: F */
    public static final int f21474F = 10;

    /* renamed from: G */
    public static final int f21475G = 0;

    /* renamed from: H */
    public static final int f21476H = 1;

    /* renamed from: I */
    public static final int f21477I = 2;

    /* renamed from: J */
    public static final String f21478J = "DownloadTask";

    /* renamed from: K */
    public static final boolean f21479K = false;

    /* renamed from: L */
    public static final String f21480L = ".temp";

    /* renamed from: A */
    public HttpClient f21481A;

    /* renamed from: B */
    public HttpGet f21482B;

    /* renamed from: C */
    public HttpResponse f21483C;

    /* renamed from: g */
    public String f21484g;

    /* renamed from: h */
    public File f21485h;

    /* renamed from: i */
    public File f21486i;

    /* renamed from: j */
    public String f21487j;

    /* renamed from: k */
    public String f21488k;

    /* renamed from: l */
    public RandomAccessFile f21489l;

    /* renamed from: m */
    public C6856c f21490m;

    /* renamed from: n */
    public Context f21491n;

    /* renamed from: o */
    public long f21492o;

    /* renamed from: p */
    public long f21493p;

    /* renamed from: q */
    public long f21494q;

    /* renamed from: r */
    public long f21495r;

    /* renamed from: s */
    public long f21496s;

    /* renamed from: t */
    public long f21497t;

    /* renamed from: u */
    public long f21498u;

    /* renamed from: v */
    public Throwable f21499v;

    /* renamed from: w */
    public boolean f21500w;

    /* renamed from: x */
    public int f21501x;

    /* renamed from: y */
    public int f21502y;

    /* renamed from: z */
    public Header[] f21503z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.download.e$a */
    public final class a extends RandomAccessFile {

        /* renamed from: a */
        public long f21504a;

        public a(File file, String mode) throws FileNotFoundException {
            super(file, mode);
            this.f21504a = 0L;
        }

        @Override // java.io.RandomAccessFile, java.io.DataOutput
        public void write(byte[] buffer, int offset, int count) throws IOException {
            super.write(buffer, offset, count);
            long j11 = this.f21504a + count;
            this.f21504a = j11;
            C6858e.this.m25039r(Long.valueOf(j11));
        }
    }

    public C6858e(C6858e task) throws MalformedURLException {
        this(task.f21491n, task.f21484g, task.f21487j, task.f21488k, null);
        this.f21490m = task.f21490m;
    }

    @Override // com.chaoxing.download.MyAsyncTask
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public void mo25037p(Long... progress) {
        this.f21492o = progress[0].longValue();
        if (progress.length > 1) {
            long jLongValue = progress[1].longValue();
            this.f21494q = jLongValue;
            if (jLongValue == -1) {
                this.f21490m.mo23745j(this.f21484g, this.f21499v);
                return;
            } else {
                if (this.f21490m.mo23744i(this.f21484g, this.f21491n, this.f21492o + this.f21493p, jLongValue)) {
                    return;
                }
                this.f21502y = 1;
                return;
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f21497t;
        this.f21498u = jCurrentTimeMillis;
        long j11 = this.f21494q;
        if (j11 != 0) {
            this.f21495r = ((this.f21492o + this.f21493p) * 100) / j11;
        }
        long j12 = this.f21492o;
        long j13 = j12 / jCurrentTimeMillis;
        this.f21496s = j13;
        this.f21490m.mo23742g(this.f21484g, this.f21493p + j12, j11, j13);
    }

    /* renamed from: A */
    public long m25106A() {
        return this.f21496s;
    }

    /* renamed from: B */
    public String m25107B() {
        return this.f21484g;
    }

    /* renamed from: C */
    public InterfaceC6842a m25108C() {
        return this.f21490m;
    }

    /* renamed from: D */
    public long m25109D() {
        return this.f21494q;
    }

    /* renamed from: E */
    public long m25110E() {
        return this.f21498u;
    }

    /* renamed from: F */
    public String m25111F() {
        return this.f21487j;
    }

    /* renamed from: G */
    public boolean m25112G() {
        return this.f21500w;
    }

    @Override // com.chaoxing.download.MyAsyncTask
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public void mo25035n(Long result) {
        if (this.f21500w) {
            this.f21490m.mo23738b(this.f21484g);
            return;
        }
        if (result.longValue() == -1 || this.f21499v != null) {
            this.f21490m.mo23745j(this.f21484g, this.f21499v);
            return;
        }
        this.f21486i.renameTo(this.f21485h);
        this.f21490m.mo23739d(this.f21484g);
        C0120c.m598f(this.f21491n.getApplicationContext()).m599a(this.f21484g);
    }

    /* renamed from: J */
    public void m25115J() {
        this.f21490m.m25083k();
    }

    /* renamed from: K */
    public void m25116K(InterfaceC6842a listener) {
        this.f21490m.m25082c(listener);
    }

    /* renamed from: L */
    public void m25117L(HttpClient client) {
        if (this.f21481A != null) {
            m25122t();
        }
        this.f21481A = client;
    }

    /* renamed from: M */
    public void m25118M(int confirmStatus) {
        this.f21502y = confirmStatus;
    }

    /* renamed from: N */
    public final void m25119N() throws IOException {
        if (this.f21483C.getStatusLine().getStatusCode() == 302) {
            String value = this.f21483C.getFirstHeader("Location").getValue();
            this.f21487j = value;
            if (!URLUtil.isValidUrl(value)) {
                URI uri = this.f21482B.getURI();
                this.f21487j = new URL(uri.getScheme(), uri.getHost(), this.f21487j).toString();
            }
            HttpGet httpGet = new HttpGet(this.f21487j);
            this.f21482B = httpGet;
            HttpClient httpClient = this.f21481A;
            HttpResponse httpResponseExecute = !C0264s.m968a(httpClient) ? httpClient.execute(httpGet) : NBSInstrumentationHttpClient.execute(httpClient, httpGet);
            this.f21483C = httpResponseExecute;
            if (httpResponseExecute.getStatusLine().getStatusCode() == 302) {
                m25119N();
            }
        }
    }

    /* renamed from: O */
    public void m25120O(Header[] header) {
        this.f21503z = header;
    }

    public boolean equals(Object o11) {
        if (o11 != null) {
            this.f21484g.equals(((C6858e) o11).m25107B());
        }
        return super.equals(o11);
    }

    public int hashCode() {
        return this.f21484g.hashCode();
    }

    /* renamed from: s */
    public void m25121s(InterfaceC6842a listener) {
        this.f21490m.m25081a(listener);
    }

    /* renamed from: t */
    public final void m25122t() {
        try {
            HttpClient httpClient = this.f21481A;
            if (httpClient instanceof C2936a) {
                ((C2936a) httpClient).m4178d();
            } else if (httpClient instanceof DefaultHttpClient) {
                ((DefaultHttpClient) httpClient).getConnectionManager().shutdown();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: u */
    public long m25123u(InputStream input, RandomAccessFile out) throws NetworkErrorException, IOException {
        int i11;
        if (input == null || out == null) {
            return -1L;
        }
        byte[] bArr = new byte[102400];
        BufferedInputStream bufferedInputStream = new BufferedInputStream(input, 102400);
        try {
            out.seek(this.f21493p);
            C0120c c0120cM598f = C0120c.m598f(this.f21491n.getApplicationContext());
            long jCurrentTimeMillis = -1;
            long j11 = 0;
            while (!this.f21500w && (i11 = bufferedInputStream.read(bArr, 0, 102400)) != -1) {
                out.write(bArr, 0, i11);
                j11 += i11;
                int i12 = this.f21501x;
                if (i12 > 10) {
                    this.f21501x = 0;
                    c0120cM598f.m608k(this.f21484g, j11 + this.f21493p, this.f21494q);
                } else {
                    this.f21501x = i12 + 1;
                }
                if (!C3172c.m5391b(this.f21491n)) {
                    throw new NetworkErrorException("Network blocked.");
                }
                if (this.f21496s != 0) {
                    jCurrentTimeMillis = -1;
                } else if (jCurrentTimeMillis <= 0) {
                    jCurrentTimeMillis = System.currentTimeMillis();
                } else if (System.currentTimeMillis() - jCurrentTimeMillis > 30000) {
                    throw new ConnectTimeoutException("connection time out.");
                }
            }
            c0120cM598f.m608k(this.f21484g, j11 + this.f21493p, this.f21494q);
            m25122t();
            this.f21481A = null;
            out.close();
            bufferedInputStream.close();
            input.close();
            return j11;
        } catch (Throwable th2) {
            m25122t();
            this.f21481A = null;
            out.close();
            bufferedInputStream.close();
            input.close();
            throw th2;
        }
    }

    /* renamed from: w */
    public final long m25125w() throws NetworkErrorException, InterruptedException, FileAlreadyExistException, NoMemoryException, IOException {
        int i11;
        if (!C3172c.m5391b(this.f21491n)) {
            throw new NetworkErrorException("Network blocked.");
        }
        HttpGet httpGet = new HttpGet(this.f21487j);
        this.f21482B = httpGet;
        Header[] headerArr = this.f21503z;
        if (headerArr != null) {
            httpGet.setHeaders(headerArr);
        }
        this.f21482B.addHeader("User-agent", C26107m.f100226a);
        HttpClient httpClient = this.f21481A;
        HttpGet httpGet2 = this.f21482B;
        this.f21483C = !C0264s.m968a(httpClient) ? httpClient.execute(httpGet2) : NBSInstrumentationHttpClient.execute(httpClient, httpGet2);
        m25119N();
        int statusCode = this.f21483C.getStatusLine().getStatusCode();
        if (statusCode != 200 && statusCode != 206) {
            throw new IOException("Download incomplete, " + this.f21483C.getStatusLine().toString());
        }
        long contentLength = this.f21483C.getEntity().getContentLength();
        this.f21494q = contentLength;
        if (contentLength <= 0) {
            return -1L;
        }
        if (this.f21485h.exists() && this.f21494q == this.f21485h.length()) {
            return this.f21494q;
        }
        if (this.f21486i.exists()) {
            long existLen = C0120c.m598f(this.f21491n.getApplicationContext()).m602d(this.f21484g).getExistLen();
            this.f21493p = existLen;
            long j11 = this.f21494q;
            if (existLen == j11) {
                return 0L;
            }
            if (existLen > j11) {
                this.f21493p = 0L;
                this.f21486i.delete();
                this.f21486i.createNewFile();
            }
            this.f21482B.addHeader("Range", "bytes=" + this.f21493p + Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        } else {
            File parentFile = this.f21486i.getParentFile();
            if (!parentFile.exists()) {
                parentFile.mkdirs();
            }
            this.f21486i.createNewFile();
        }
        if (this.f21494q - this.f21493p > C3173d.m5393b(this.f21491n)) {
            throw new NoMemoryException("SD card no memory.");
        }
        m25039r(0L, Long.valueOf(this.f21494q));
        while (true) {
            i11 = this.f21502y;
            if (i11 != 0 || this.f21500w) {
                break;
            }
            try {
                Thread.sleep(1000L);
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
        }
        if (i11 == 2 || this.f21500w) {
            this.f21500w = true;
            return -1L;
        }
        m25039r(0L);
        HttpClient httpClient2 = this.f21481A;
        HttpGet httpGet3 = this.f21482B;
        HttpResponse httpResponseExecute = !C0264s.m968a(httpClient2) ? httpClient2.execute(httpGet3) : NBSInstrumentationHttpClient.execute(httpClient2, httpGet3);
        this.f21483C = httpResponseExecute;
        int statusCode2 = httpResponseExecute.getStatusLine().getStatusCode();
        if (statusCode2 != 200 && statusCode2 != 206) {
            throw new IOException("Download incomplete, " + this.f21483C.getStatusLine().toString());
        }
        this.f21489l = new a(this.f21486i, "rw");
        long jM25123u = m25123u(this.f21483C.getEntity().getContent(), this.f21489l);
        long j12 = this.f21493p + jM25123u;
        long j13 = this.f21494q;
        if (j12 == j13 || j13 == -1 || this.f21500w) {
            return jM25123u;
        }
        throw new IOException("Download incomplete: " + (this.f21493p + jM25123u) + " != " + this.f21494q);
    }

    /* renamed from: x */
    public HttpClient m25126x() {
        return this.f21481A;
    }

    /* renamed from: y */
    public long m25127y() {
        return this.f21495r;
    }

    /* renamed from: z */
    public long m25128z() {
        return this.f21492o + this.f21493p;
    }

    public C6858e(Context context, String url, String path) throws MalformedURLException {
        this(context, null, url, path, null);
    }

    @Override // com.chaoxing.download.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ Long mo25026e(Void[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Long lM25124v = m25124v(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return lM25124v;
    }

    @Override // com.chaoxing.download.MyAsyncTask
    /* renamed from: l */
    public void mo25033l() {
        super.mo25033l();
        this.f21500w = true;
    }

    @Override // com.chaoxing.download.MyAsyncTask
    /* renamed from: o */
    public void mo25036o() {
        this.f21497t = System.currentTimeMillis();
        this.f21490m.mo23740e(this.f21484g);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0016  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Long m25124v(Void... params) {
        long jM25125w;
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            try {
                try {
                    try {
                        try {
                            jM25125w = m25125w();
                            if (this.f21481A != null) {
                                m25122t();
                            }
                        } catch (FileAlreadyExistException e11) {
                            this.f21499v = e11;
                            if (this.f21481A != null) {
                                m25122t();
                            }
                            jM25125w = -1;
                            Long lValueOf = Long.valueOf(jM25125w);
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return lValueOf;
                        }
                    } catch (Throwable th2) {
                        this.f21499v = th2;
                        if (this.f21481A != null) {
                        }
                        jM25125w = -1;
                        Long lValueOf2 = Long.valueOf(jM25125w);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return lValueOf2;
                    }
                } catch (NoMemoryException e12) {
                    this.f21499v = e12;
                    if (this.f21481A != null) {
                    }
                    jM25125w = -1;
                    Long lValueOf22 = Long.valueOf(jM25125w);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return lValueOf22;
                } catch (Exception e13) {
                    this.f21499v = e13;
                    if (this.f21481A != null) {
                    }
                    jM25125w = -1;
                    Long lValueOf222 = Long.valueOf(jM25125w);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return lValueOf222;
                }
            } catch (NetworkErrorException e14) {
                this.f21499v = e14;
                if (this.f21481A != null) {
                }
                jM25125w = -1;
                Long lValueOf2222 = Long.valueOf(jM25125w);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return lValueOf2222;
            } catch (IOException e15) {
                this.f21499v = e15;
                if (this.f21481A != null) {
                }
                jM25125w = -1;
                Long lValueOf22222 = Long.valueOf(jM25125w);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return lValueOf22222;
            }
            Long lValueOf222222 = Long.valueOf(jM25125w);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return lValueOf222222;
        } catch (Throwable th3) {
            if (this.f21481A != null) {
                m25122t();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw th3;
        }
    }

    public C6858e(Context context, String taskId, String url, String path) throws MalformedURLException {
        this(context, taskId, url, path, null);
    }

    public C6858e(Context context, String url, String path, InterfaceC6842a listener) throws MalformedURLException {
        this(context, null, url, path, null);
    }

    public C6858e(Context context, String taskId, String url, String path, InterfaceC6842a listener) throws MalformedURLException {
        this.f21499v = null;
        this.f21500w = false;
        this.f21501x = 0;
        this.f21502y = 0;
        this.f21484g = taskId;
        if (TextUtils.isEmpty(taskId)) {
            this.f21484g = url;
        }
        this.f21487j = url;
        this.f21488k = path;
        this.f21485h = new File(this.f21488k);
        this.f21486i = new File(this.f21485h.getParent(), this.f21485h.getName() + ".temp");
        this.f21491n = context;
        C6856c c6856c = new C6856c();
        this.f21490m = c6856c;
        c6856c.m25081a(listener);
        this.f21481A = C2936a.m4174j(C26107m.f100226a);
    }
}
