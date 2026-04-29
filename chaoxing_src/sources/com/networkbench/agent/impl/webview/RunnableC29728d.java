package com.networkbench.agent.impl.webview;

import androidx.annotation.RequiresApi;
import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.harvest.InitUrlConnection;
import com.networkbench.agent.impl.harvest.p406a.C29410c;
import com.networkbench.agent.impl.harvest.p409c.AbstractC29433c;
import com.networkbench.agent.impl.harvest.p409c.C29432b;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p414l.C29516b;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29703n;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.webview.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RunnableC29728d implements Runnable {
    /* renamed from: a */
    private boolean m120274a(String str, C29727c c29727c) throws IOException {
        InputStream inputStream;
        AbstractC29433c c29432b = new C29432b();
        boolean z11 = true;
        OutputStream outputStream = null;
        InputStream inputStream2 = null;
        try {
            HttpURLConnection httpURLConnectionConfigureUrlConnectionOfWebView = new InitUrlConnection(null, null, null).configureUrlConnectionOfWebView(c29727c.f112511a);
            if (httpURLConnectionConfigureUrlConnectionOfWebView == null) {
                return false;
            }
            m120272a(httpURLConnectionConfigureUrlConnectionOfWebView, c29727c.f112514d);
            OutputStream outputStream2 = httpURLConnectionConfigureUrlConnectionOfWebView.getOutputStream();
            try {
                m120271a(outputStream2, c29727c.f112513c.getBytes());
                inputStream2 = httpURLConnectionConfigureUrlConnectionOfWebView.getInputStream();
                C29410c c29410c = new C29410c(c29727c.f112511a, true);
                String strM119590a = C29682ag.m119590a(inputStream2);
                C29245h.m117476d("NBSBrowserRunnable slurp :" + strM119590a);
                c29432b = c29410c.mo118344a(strM119590a, c29432b);
                c29432b.m118472a(httpURLConnectionConfigureUrlConnectionOfWebView.getResponseCode());
                if (m120273a(c29432b)) {
                    z11 = false;
                } else {
                    C29245h.m117483j("NBSBrowserRunnable sendbrowserdata  succeed  --> response : " + c29432b.toString());
                    C29245h.m117483j("NBSBrowserRunnable  sendbrowserdata has an error --> dataTime : " + str);
                    C29516b.m118669a().m118671a(str);
                }
                if (outputStream2 != null) {
                    outputStream2.close();
                }
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                return z11;
            } catch (Throwable unused) {
                inputStream = inputStream2;
                outputStream = outputStream2;
                try {
                    c29432b.m118480c("error");
                    c29432b.m118477b(1);
                    return false;
                } finally {
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    if (inputStream != null) {
                        inputStream.close();
                    }
                }
            }
        } catch (Throwable unused2) {
            inputStream = null;
        }
    }

    @Override // java.lang.Runnable
    @RequiresApi(api = 19)
    public void run() {
        C29727c c29727c;
        try {
            if (!C29516b.m118669a().f111325b.get()) {
                try {
                    C29516b.m118669a().f111325b.set(true);
                    Map<String, ?> mapM118673b = C29516b.m118669a().m118673b();
                    for (String str : mapM118673b.keySet()) {
                        String strValueOf = String.valueOf(mapM118673b.get(str));
                        try {
                            c29727c = new C29727c(C29703n.m119810c(strValueOf));
                            C29245h.m117476d("NBSBrowserRunnable  url :  " + c29727c.f112511a);
                            C29245h.m117476d("NBSBrowserRunnable  body :  " + c29727c.f112513c);
                        } catch (Throwable unused) {
                            C29516b.m118669a().m118671a(strValueOf);
                        }
                        if (!m120274a(C29703n.m119810c(str), c29727c)) {
                            C29516b.m118669a().f111325b.set(false);
                            return;
                        }
                    }
                } catch (Throwable unused2) {
                }
                C29516b.m118669a().f111325b.set(false);
            }
        } catch (Throwable th2) {
            C29245h.m117490q("NBSBrowserRunnable   has an error : " + th2.getMessage());
        }
    }

    /* renamed from: a */
    private boolean m120273a(AbstractC29433c abstractC29433c) {
        return abstractC29433c == null || abstractC29433c.m118487g() || !abstractC29433c.m118483d();
    }

    /* renamed from: a */
    private void m120271a(OutputStream outputStream, byte[] bArr) throws Exception {
        outputStream.write(bArr);
        outputStream.flush();
        outputStream.close();
    }

    /* renamed from: a */
    private void m120272a(HttpURLConnection httpURLConnection, Map<String, ?> map) {
        try {
            for (String str : map.keySet()) {
                String strValueOf = String.valueOf(map.get(str));
                httpURLConnection.addRequestProperty(str, strValueOf);
                C29245h.m117476d("setHttpURLConnectionHeader  key : " + str);
                C29245h.m117476d("setHttpURLConnectionHeader  value : " + strValueOf);
            }
            httpURLConnection.addRequestProperty("User-Agent", NBSAgent.getDeviceInformation().initUserHeaderValue());
        } catch (Throwable unused) {
        }
    }
}
