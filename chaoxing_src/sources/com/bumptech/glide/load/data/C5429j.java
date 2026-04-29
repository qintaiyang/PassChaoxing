package com.bumptech.glide.load.data;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.data.InterfaceC5423d;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;
import p058c4.C3104b;
import p058c4.C3110h;
import p849p3.C38883g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.data.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5429j implements InterfaceC5423d<InputStream> {

    /* renamed from: g */
    public static final String f15821g = "HttpUrlFetcher";

    /* renamed from: h */
    public static final int f15822h = 5;

    /* renamed from: i */
    @VisibleForTesting
    public static final String f15823i = "Location";

    /* renamed from: j */
    @VisibleForTesting
    public static final b f15824j = new a();

    /* renamed from: k */
    @VisibleForTesting
    public static final int f15825k = -1;

    /* renamed from: a */
    public final C38883g f15826a;

    /* renamed from: b */
    public final int f15827b;

    /* renamed from: c */
    public final b f15828c;

    /* renamed from: d */
    public HttpURLConnection f15829d;

    /* renamed from: e */
    public InputStream f15830e;

    /* renamed from: f */
    public volatile boolean f15831f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.data.j$b */
    public interface b {
        /* renamed from: a */
        HttpURLConnection mo17654a(URL url) throws IOException;
    }

    public C5429j(C38883g c38883g, int i11) {
        this(c38883g, i11, f15824j);
    }

    @Override // com.bumptech.glide.load.data.InterfaceC5423d
    public void cancel() {
        this.f15831f = true;
    }

    /* renamed from: d */
    public final HttpURLConnection m17651d(URL url, Map<String, String> map) throws HttpException {
        try {
            HttpURLConnection httpURLConnectionMo17654a = this.f15828c.mo17654a(url);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                httpURLConnectionMo17654a.addRequestProperty(entry.getKey(), entry.getValue());
            }
            httpURLConnectionMo17654a.setConnectTimeout(this.f15827b);
            httpURLConnectionMo17654a.setReadTimeout(this.f15827b);
            httpURLConnectionMo17654a.setUseCaches(false);
            httpURLConnectionMo17654a.setDoInput(true);
            httpURLConnectionMo17654a.setInstanceFollowRedirects(false);
            return httpURLConnectionMo17654a;
        } catch (IOException e11) {
            throw new HttpException("URL.openConnection threw", 0, e11);
        }
    }

    /* renamed from: i */
    public final InputStream m17653i(URL url, int i11, URL url2, Map<String, String> map) throws IOException {
        if (i11 >= 5) {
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
        HttpURLConnection httpURLConnectionM17651d = m17651d(url, map);
        this.f15829d = httpURLConnectionM17651d;
        try {
            httpURLConnectionM17651d.connect();
            this.f15830e = this.f15829d.getInputStream();
            if (this.f15831f) {
                return null;
            }
            int iM17648e = m17648e(this.f15829d);
            if (m17649g(iM17648e)) {
                return m17652f(this.f15829d);
            }
            if (!m17650h(iM17648e)) {
                if (iM17648e == -1) {
                    throw new HttpException(iM17648e);
                }
                try {
                    throw new HttpException(this.f15829d.getResponseMessage(), iM17648e);
                } catch (IOException e11) {
                    throw new HttpException("Failed to get a response message", iM17648e, e11);
                }
            }
            String headerField = this.f15829d.getHeaderField("Location");
            if (TextUtils.isEmpty(headerField)) {
                throw new HttpException("Received empty or null redirect url", iM17648e);
            }
            try {
                URL url3 = new URL(url, headerField);
                mo17633b();
                return m17653i(url3, i11 + 1, url, map);
            } catch (MalformedURLException e12) {
                throw new HttpException("Bad redirect url: " + headerField, iM17648e, e12);
            }
        } catch (IOException e13) {
            throw new HttpException("Failed to connect or obtain data", m17648e(this.f15829d), e13);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.bumptech.glide.load.data.j$a */
    public static class a implements b {
        @Override // com.bumptech.glide.load.data.C5429j.b
        /* renamed from: a */
        public HttpURLConnection mo17654a(URL url) throws IOException {
            return (HttpURLConnection) NBSInstrumentation.openConnection(url.openConnection());
        }
    }

    @VisibleForTesting
    public C5429j(C38883g c38883g, int i11, b bVar) {
        this.f15826a = c38883g;
        this.f15827b = i11;
        this.f15828c = bVar;
    }

    /* renamed from: g */
    public static boolean m17649g(int i11) {
        return i11 / 100 == 2;
    }

    /* renamed from: h */
    public static boolean m17650h(int i11) {
        return i11 / 100 == 3;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC5423d
    @NonNull
    /* renamed from: a */
    public Class<InputStream> mo17628a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC5423d
    /* renamed from: b */
    public void mo17633b() throws IOException {
        InputStream inputStream = this.f15830e;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f15829d;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f15829d = null;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC5423d
    /* renamed from: c */
    public void mo17634c(@NonNull Priority priority, @NonNull InterfaceC5423d.a<? super InputStream> aVar) {
        long jM5062b = C3110h.m5062b();
        try {
            try {
                aVar.mo17640d(m17653i(this.f15826a.m158784i(), 0, null, this.f15826a.m158780e()));
                if (Log.isLoggable(f15821g, 2)) {
                    Log.v(f15821g, "Finished http url fetcher fetch in " + C3110h.m5061a(jM5062b));
                }
            } catch (IOException e11) {
                if (Log.isLoggable(f15821g, 3)) {
                    Log.d(f15821g, "Failed to load data for url", e11);
                }
                aVar.mo17641e(e11);
                if (Log.isLoggable(f15821g, 2)) {
                    Log.v(f15821g, "Finished http url fetcher fetch in " + C3110h.m5061a(jM5062b));
                }
            }
        } catch (Throwable th2) {
            if (Log.isLoggable(f15821g, 2)) {
                Log.v(f15821g, "Finished http url fetcher fetch in " + C3110h.m5061a(jM5062b));
            }
            throw th2;
        }
    }

    /* renamed from: f */
    public final InputStream m17652f(HttpURLConnection httpURLConnection) throws HttpException {
        try {
            if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
                this.f15830e = C3104b.m5042b(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
            } else {
                if (Log.isLoggable(f15821g, 3)) {
                    Log.d(f15821g, "Got non empty content encoding: " + httpURLConnection.getContentEncoding());
                }
                this.f15830e = httpURLConnection.getInputStream();
            }
            return this.f15830e;
        } catch (IOException e11) {
            throw new HttpException("Failed to obtain InputStream", m17648e(httpURLConnection), e11);
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC5423d
    @NonNull
    public DataSource getDataSource() {
        return DataSource.REMOTE;
    }

    /* renamed from: e */
    public static int m17648e(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException e11) {
            if (Log.isLoggable(f15821g, 3)) {
                Log.d(f15821g, "Failed to get a response code", e11);
                return -1;
            }
            return -1;
        }
    }
}
