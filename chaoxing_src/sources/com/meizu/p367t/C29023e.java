package com.meizu.p367t;

import android.net.TrafficStats;
import anet.channel.request.Request;
import com.android.volley.toolbox.HttpClientStack;
import com.meizu.cloud.pushsdk.util.MinSdkChecker;
import com.meizu.p365r.C29013a;
import com.meizu.p367t.C29029k;
import com.meizu.p371x.C29044g;
import com.meizu.p371x.InterfaceC29040c;
import com.meizu.p371x.InterfaceC29041d;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.meizu.t.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C29023e implements InterfaceC29019a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.t.e$a */
    public class a extends AbstractC29030l {

        /* renamed from: a */
        final /* synthetic */ HttpURLConnection f109264a;

        /* renamed from: b */
        final /* synthetic */ InterfaceC29041d f109265b;

        public a(HttpURLConnection httpURLConnection, InterfaceC29041d interfaceC29041d) {
            this.f109264a = httpURLConnection;
            this.f109265b = interfaceC29041d;
        }

        @Override // com.meizu.p367t.AbstractC29030l
        /* renamed from: f */
        public InterfaceC29041d mo116300f() {
            return this.f109265b;
        }
    }

    /* renamed from: b */
    private HttpURLConnection m116297b(C29027i c29027i) throws IOException {
        URL url = new URL(c29027i.m116362e().toString());
        if (MinSdkChecker.isSupportNotificationChannel()) {
            TrafficStats.setThreadStatsTag(2006537699);
        }
        HttpURLConnection httpURLConnectionM116299a = m116299a(url);
        httpURLConnectionM116299a.setConnectTimeout(60000);
        httpURLConnectionM116299a.setReadTimeout(60000);
        httpURLConnectionM116299a.setUseCaches(false);
        httpURLConnectionM116299a.setDoInput(true);
        return httpURLConnectionM116299a;
    }

    @Override // com.meizu.p367t.InterfaceC29019a
    /* renamed from: a */
    public C29029k mo116271a(C29027i c29027i) throws IOException {
        HttpURLConnection httpURLConnectionM116297b = m116297b(c29027i);
        for (String str : c29027i.m116360c().m116283a()) {
            String strM116358a = c29027i.m116358a(str);
            C29013a.m116173b("current header name " + str + " value " + strM116358a);
            httpURLConnectionM116297b.addRequestProperty(str, strM116358a);
        }
        m116298b(httpURLConnectionM116297b, c29027i);
        return new C29029k.b().m116394a(httpURLConnectionM116297b.getResponseCode()).m116395a(c29027i.m116360c()).m116398a(httpURLConnectionM116297b.getResponseMessage()).m116396a(c29027i).m116397a(m116294a(httpURLConnectionM116297b)).m116399a();
    }

    /* renamed from: a */
    private static AbstractC29030l m116294a(HttpURLConnection httpURLConnection) throws IOException {
        if (httpURLConnection.getDoInput()) {
            return new a(httpURLConnection, C29044g.m116464a(C29044g.m116468a(m116296a(httpURLConnection.getResponseCode()) ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream())));
        }
        return null;
    }

    /* renamed from: b */
    private static void m116298b(HttpURLConnection httpURLConnection, C29027i c29027i) throws IOException {
        int iM116359b = c29027i.m116359b();
        if (iM116359b == 0) {
            httpURLConnection.setRequestMethod("GET");
            return;
        }
        if (iM116359b == 1) {
            httpURLConnection.setRequestMethod("POST");
            m116295a(httpURLConnection, c29027i);
            return;
        }
        if (iM116359b == 2) {
            httpURLConnection.setRequestMethod(Request.Method.PUT);
            m116295a(httpURLConnection, c29027i);
        } else {
            if (iM116359b == 3) {
                httpURLConnection.setRequestMethod(Request.Method.DELETE);
                return;
            }
            if (iM116359b == 4) {
                httpURLConnection.setRequestMethod("HEAD");
            } else {
                if (iM116359b != 5) {
                    throw new IllegalStateException("Unknown method type.");
                }
                httpURLConnection.setRequestMethod(HttpClientStack.HttpPatch.METHOD_NAME);
                m116295a(httpURLConnection, c29027i);
            }
        }
    }

    /* renamed from: a */
    public HttpURLConnection m116299a(URL url) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(url.openConnection());
        httpURLConnection.setInstanceFollowRedirects(HttpURLConnection.getFollowRedirects());
        return httpURLConnection;
    }

    /* renamed from: a */
    private static void m116295a(HttpURLConnection httpURLConnection, C29027i c29027i) throws IOException {
        AbstractC29028j abstractC29028jM116357a = c29027i.m116357a();
        if (abstractC29028jM116357a != null) {
            httpURLConnection.setDoOutput(true);
            httpURLConnection.addRequestProperty("Content-Type", abstractC29028jM116357a.mo116275b().toString());
            InterfaceC29040c interfaceC29040cM116463a = C29044g.m116463a(C29044g.m116465a(httpURLConnection.getOutputStream()));
            abstractC29028jM116357a.mo116274a(interfaceC29040cM116463a);
            interfaceC29040cM116463a.close();
        }
    }

    /* renamed from: a */
    public static boolean m116296a(int i11) {
        return i11 >= 200 && i11 < 300;
    }
}
