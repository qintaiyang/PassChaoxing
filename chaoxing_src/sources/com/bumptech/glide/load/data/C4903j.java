package com.bumptech.glide.load.data;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.data.InterfaceC4897d;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;
import p028c4.C2659b;
import p028c4.C2665h;
import p310p3.C6592g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.data.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4903j implements InterfaceC4897d<InputStream> {

    /* renamed from: g */
    public static final String f14094g = "HttpUrlFetcher";

    /* renamed from: h */
    public static final int f14095h = 5;

    /* renamed from: i */
    @VisibleForTesting
    public static final String f14096i = "Location";

    /* renamed from: j */
    @VisibleForTesting
    public static final b f14097j = new a();

    /* renamed from: k */
    @VisibleForTesting
    public static final int f14098k = -1;

    /* renamed from: a */
    public final C6592g f14099a;

    /* renamed from: b */
    public final int f14100b;

    /* renamed from: c */
    public final b f14101c;

    /* renamed from: d */
    public HttpURLConnection f14102d;

    /* renamed from: e */
    public InputStream f14103e;

    /* renamed from: f */
    public volatile boolean f14104f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.data.j$b */
    public interface b {
        /* renamed from: a */
        HttpURLConnection mo14384a(URL url) throws IOException;
    }

    public C4903j(C6592g c6592g, int i9) {
        this(c6592g, i9, f14097j);
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4897d
    public void cancel() {
        this.f14104f = true;
    }

    /* renamed from: d */
    public final HttpURLConnection m14381d(URL url, Map<String, String> map) throws HttpException {
        try {
            HttpURLConnection httpURLConnectionMo14384a = this.f14101c.mo14384a(url);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                httpURLConnectionMo14384a.addRequestProperty(entry.getKey(), entry.getValue());
            }
            httpURLConnectionMo14384a.setConnectTimeout(this.f14100b);
            httpURLConnectionMo14384a.setReadTimeout(this.f14100b);
            httpURLConnectionMo14384a.setUseCaches(false);
            httpURLConnectionMo14384a.setDoInput(true);
            httpURLConnectionMo14384a.setInstanceFollowRedirects(false);
            return httpURLConnectionMo14384a;
        } catch (IOException e10) {
            throw new HttpException("URL.openConnection threw", 0, e10);
        }
    }

    /* renamed from: i */
    public final InputStream m14383i(URL url, int i9, URL url2, Map<String, String> map) throws IOException {
        if (i9 >= 5) {
            throw new HttpException("Too many (> 5) redirects!", -1);
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new HttpException("In re-direct loop", -1);
                }
            } catch (URISyntaxException unused) {
            }
        }
        HttpURLConnection httpURLConnectionM14381d = m14381d(url, map);
        this.f14102d = httpURLConnectionM14381d;
        try {
            httpURLConnectionM14381d.connect();
            this.f14103e = this.f14102d.getInputStream();
            if (this.f14104f) {
                return null;
            }
            int iM14378e = m14378e(this.f14102d);
            if (m14379g(iM14378e)) {
                return m14382f(this.f14102d);
            }
            if (!m14380h(iM14378e)) {
                if (iM14378e == -1) {
                    throw new HttpException(iM14378e);
                }
                try {
                    throw new HttpException(this.f14102d.getResponseMessage(), iM14378e);
                } catch (IOException e10) {
                    throw new HttpException("Failed to get a response message", iM14378e, e10);
                }
            }
            String headerField = this.f14102d.getHeaderField("Location");
            if (TextUtils.isEmpty(headerField)) {
                throw new HttpException("Received empty or null redirect url", iM14378e);
            }
            try {
                URL url3 = new URL(url, headerField);
                mo14363b();
                return m14383i(url3, i9 + 1, url, map);
            } catch (MalformedURLException e11) {
                throw new HttpException("Bad redirect url: " + headerField, iM14378e, e11);
            }
        } catch (IOException e12) {
            throw new HttpException("Failed to connect or obtain data", m14378e(this.f14102d), e12);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.bumptech.glide.load.data.j$a */
    public static class a implements b {
        @Override // com.bumptech.glide.load.data.C4903j.b
        /* renamed from: a */
        public HttpURLConnection mo14384a(URL url) throws IOException {
            return (HttpURLConnection) NBSInstrumentation.openConnection(url.openConnection());
        }
    }

    @VisibleForTesting
    public C4903j(C6592g c6592g, int i9, b bVar) {
        this.f14099a = c6592g;
        this.f14100b = i9;
        this.f14101c = bVar;
    }

    /* renamed from: g */
    public static boolean m14379g(int i9) {
        return i9 / 100 == 2;
    }

    /* renamed from: h */
    public static boolean m14380h(int i9) {
        return i9 / 100 == 3;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4897d
    @NonNull
    /* renamed from: a */
    public Class<InputStream> mo14358a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4897d
    /* renamed from: b */
    public void mo14363b() throws IOException {
        InputStream inputStream = this.f14103e;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f14102d;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f14102d = null;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4897d
    /* renamed from: c */
    public void mo14364c(@NonNull Priority priority, @NonNull InterfaceC4897d.a<? super InputStream> aVar) {
        long jM2131b = C2665h.m2131b();
        try {
            try {
                aVar.mo14370d(m14383i(this.f14099a.m21678i(), 0, null, this.f14099a.m21674e()));
                if (Log.isLoggable(f14094g, 2)) {
                    Log.v(f14094g, "Finished http url fetcher fetch in " + C2665h.m2130a(jM2131b));
                }
            } catch (IOException e10) {
                if (Log.isLoggable(f14094g, 3)) {
                    Log.d(f14094g, "Failed to load data for url", e10);
                }
                aVar.mo14371e(e10);
                if (Log.isLoggable(f14094g, 2)) {
                    Log.v(f14094g, "Finished http url fetcher fetch in " + C2665h.m2130a(jM2131b));
                }
            }
        } catch (Throwable th) {
            if (Log.isLoggable(f14094g, 2)) {
                Log.v(f14094g, "Finished http url fetcher fetch in " + C2665h.m2130a(jM2131b));
            }
            throw th;
        }
    }

    /* renamed from: f */
    public final InputStream m14382f(HttpURLConnection httpURLConnection) throws HttpException {
        try {
            if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
                this.f14103e = C2659b.m2111b(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
            } else {
                if (Log.isLoggable(f14094g, 3)) {
                    Log.d(f14094g, "Got non empty content encoding: " + httpURLConnection.getContentEncoding());
                }
                this.f14103e = httpURLConnection.getInputStream();
            }
            return this.f14103e;
        } catch (IOException e10) {
            throw new HttpException("Failed to obtain InputStream", m14378e(httpURLConnection), e10);
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4897d
    @NonNull
    public DataSource getDataSource() {
        return DataSource.REMOTE;
    }

    /* renamed from: e */
    public static int m14378e(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException e10) {
            if (Log.isLoggable(f14094g, 3)) {
                Log.d(f14094g, "Failed to get a response code", e10);
                return -1;
            }
            return -1;
        }
    }
}
