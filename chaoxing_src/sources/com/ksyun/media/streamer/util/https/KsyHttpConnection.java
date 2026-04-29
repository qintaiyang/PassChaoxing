package com.ksyun.media.streamer.util.https;

import android.util.Log;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class KsyHttpConnection {

    /* renamed from: g */
    private KsyHttpResponse f108238g;

    /* renamed from: b */
    private final String f108233b = "KsyHttpClient";

    /* renamed from: c */
    private int f108234c = 0;

    /* renamed from: d */
    private int f108235d = 0;

    /* renamed from: e */
    private HttpURLConnection f108236e = null;

    /* renamed from: f */
    private HttpsURLConnection f108237f = null;

    /* renamed from: h */
    private Thread f108239h = null;

    /* renamed from: i */
    private HttpResponseListener f108240i = null;

    /* renamed from: j */
    private final Object f108241j = new Object();

    /* renamed from: k */
    private final Object f108242k = new Object();

    /* renamed from: l */
    private volatile boolean f108243l = false;

    /* renamed from: a */
    HashMap<String, String> f108232a = new HashMap<>();

    /* renamed from: m */
    private List<String> f108244m = new LinkedList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.ksyun.media.streamer.util.https.KsyHttpConnection$a */
    public class C28452a implements X509TrustManager {
        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
            try {
                x509CertificateArr[0].checkValidity();
            } catch (Exception unused) {
                throw new CertificateException("Certificate not valid or trusted.");
            }
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return null;
        }

        public C28452a() {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
        }
    }

    public void cancelHttpRequest() throws InterruptedException {
        this.f108243l = true;
        Thread thread = this.f108239h;
        if (thread == null || !thread.isAlive()) {
            return;
        }
        this.f108239h.interrupt();
        try {
            this.f108239h.join();
        } catch (InterruptedException e11) {
            e11.printStackTrace();
        }
    }

    public void addHostName(String str) {
        if (this.f108244m.contains(str)) {
            return;
        }
        this.f108244m.add(str);
    }

    public boolean otherHostName(String str) {
        return this.f108244m.contains(str);
    }

    public void performHttpRequest(final String str) {
        Thread thread = new Thread(new Runnable() { // from class: com.ksyun.media.streamer.util.https.KsyHttpConnection.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            /* renamed from: a */
            URL f108245a = null;

            /* renamed from: b */
            BufferedReader f108246b = null;

            /* renamed from: c */
            String f108247c = null;

            /* renamed from: d */
            int f108248d = -1;

            @Override // java.lang.Runnable
            public void run() throws IOException {
                String str2;
                StringBuilder sb2;
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    try {
                        this.f108245a = new URL(str);
                        try {
                        } catch (IOException e11) {
                            e11.printStackTrace();
                            this.f108248d = -1;
                        } catch (Exception e12) {
                            e12.printStackTrace();
                            this.f108248d = -1;
                        }
                    } catch (MalformedURLException e13) {
                        e13.printStackTrace();
                        this.f108248d = -1;
                        KsyHttpConnection.this.f108238g.setResponseCode(this.f108248d);
                        if (!Thread.currentThread().isInterrupted() && KsyHttpConnection.this.f108240i != null) {
                            KsyHttpConnection.this.f108240i.onHttpResponse(KsyHttpConnection.this.f108238g);
                        }
                        BufferedReader bufferedReader = this.f108246b;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e14) {
                                e14.printStackTrace();
                            }
                        }
                        if (KsyHttpConnection.this.f108236e != null) {
                            KsyHttpConnection.this.f108236e.disconnect();
                        }
                        str2 = "KsyHttpClient";
                        sb2 = new StringBuilder();
                    }
                    synchronized (KsyHttpConnection.this.f108241j) {
                        try {
                            if (KsyHttpConnection.this.f108243l) {
                                KsyHttpConnection.this.f108238g.setResponseCode(this.f108248d);
                                if (!Thread.currentThread().isInterrupted() && KsyHttpConnection.this.f108240i != null) {
                                    KsyHttpConnection.this.f108240i.onHttpResponse(KsyHttpConnection.this.f108238g);
                                }
                                BufferedReader bufferedReader2 = this.f108246b;
                                if (bufferedReader2 != null) {
                                    try {
                                        bufferedReader2.close();
                                    } catch (IOException e15) {
                                        e15.printStackTrace();
                                    }
                                }
                                if (KsyHttpConnection.this.f108236e != null) {
                                    KsyHttpConnection.this.f108236e.disconnect();
                                }
                                Log.d("KsyHttpClient", "http response code: " + this.f108248d + " response message : " + this.f108247c);
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                return;
                            }
                            KsyHttpConnection.this.f108236e = (HttpURLConnection) NBSInstrumentation.openConnection(this.f108245a.openConnection());
                            if (KsyHttpConnection.this.f108235d > 0) {
                                KsyHttpConnection.this.f108236e.setConnectTimeout(KsyHttpConnection.this.f108235d);
                            }
                            if (KsyHttpConnection.this.f108234c > 0) {
                                KsyHttpConnection.this.f108236e.setReadTimeout(KsyHttpConnection.this.f108234c);
                            }
                            for (String str3 : KsyHttpConnection.this.f108232a.keySet()) {
                                KsyHttpConnection.this.f108236e.addRequestProperty(str3, KsyHttpConnection.this.f108232a.get(str3));
                            }
                            this.f108247c = KsyHttpConnection.this.f108236e.getResponseMessage();
                            int responseCode = KsyHttpConnection.this.f108236e.getResponseCode();
                            this.f108248d = responseCode;
                            if (responseCode == 200) {
                                KsyHttpConnection.this.f108238g.restResponse();
                                this.f108246b = new BufferedReader(new InputStreamReader(KsyHttpConnection.this.f108236e.getInputStream()));
                                while (true) {
                                    String line = this.f108246b.readLine();
                                    if (line == null) {
                                        break;
                                    } else {
                                        KsyHttpConnection.this.f108238g.appendData(line);
                                    }
                                }
                            } else {
                                this.f108248d = -1;
                            }
                            KsyHttpConnection.this.f108238g.setResponseCode(this.f108248d);
                            if (!Thread.currentThread().isInterrupted() && KsyHttpConnection.this.f108240i != null) {
                                KsyHttpConnection.this.f108240i.onHttpResponse(KsyHttpConnection.this.f108238g);
                            }
                            BufferedReader bufferedReader3 = this.f108246b;
                            if (bufferedReader3 != null) {
                                try {
                                    bufferedReader3.close();
                                } catch (IOException e16) {
                                    e16.printStackTrace();
                                }
                            }
                            if (KsyHttpConnection.this.f108236e != null) {
                                KsyHttpConnection.this.f108236e.disconnect();
                            }
                            str2 = "KsyHttpClient";
                            sb2 = new StringBuilder();
                            sb2.append("http response code: ");
                            sb2.append(this.f108248d);
                            sb2.append(" response message : ");
                            sb2.append(this.f108247c);
                            Log.d(str2, sb2.toString());
                        } finally {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    }
                } catch (Throwable th2) {
                    KsyHttpConnection.this.f108238g.setResponseCode(this.f108248d);
                    if (!Thread.currentThread().isInterrupted() && KsyHttpConnection.this.f108240i != null) {
                        KsyHttpConnection.this.f108240i.onHttpResponse(KsyHttpConnection.this.f108238g);
                    }
                    BufferedReader bufferedReader4 = this.f108246b;
                    if (bufferedReader4 != null) {
                        try {
                            bufferedReader4.close();
                        } catch (IOException e17) {
                            e17.printStackTrace();
                        }
                    }
                    if (KsyHttpConnection.this.f108236e != null) {
                        KsyHttpConnection.this.f108236e.disconnect();
                    }
                    Log.d("KsyHttpClient", "http response code: " + this.f108248d + " response message : " + this.f108247c);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th2;
                }
            }
        });
        this.f108239h = thread;
        thread.start();
    }

    public void performHttpsRequest(final String str) {
        Thread thread = new Thread(new Runnable() { // from class: com.ksyun.media.streamer.util.https.KsyHttpConnection.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            /* renamed from: a */
            int f108251a = -1;

            /* renamed from: b */
            String f108252b = null;

            /* renamed from: c */
            URL f108253c = null;

            /* renamed from: d */
            SSLContext f108254d = null;

            /* renamed from: e */
            BufferedReader f108255e = null;

            @Override // java.lang.Runnable
            public void run() throws IOException {
                HostnameVerifier hostnameVerifier;
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    try {
                        try {
                            this.f108253c = new URL(str);
                            SSLContext sSLContext = SSLContext.getInstance("TLS");
                            this.f108254d = sSLContext;
                            sSLContext.init(null, new TrustManager[]{KsyHttpConnection.this.new C28452a()}, null);
                            HttpsURLConnection.setDefaultSSLSocketFactory(this.f108254d.getSocketFactory());
                            hostnameVerifier = new HostnameVerifier() { // from class: com.ksyun.media.streamer.util.https.KsyHttpConnection.2.1
                                @Override // javax.net.ssl.HostnameVerifier
                                public boolean verify(String str2, SSLSession sSLSession) {
                                    if ("videodev.ksyun.com".equals(str2) || "rtc.vcloud.ks-live.com".equals(str2) || KsyHttpConnection.this.otherHostName(str2)) {
                                        return true;
                                    }
                                    return HttpsURLConnection.getDefaultHostnameVerifier().verify(str2, sSLSession);
                                }
                            };
                        } catch (Throwable th2) {
                            KsyHttpConnection.this.f108238g.setResponseCode(this.f108251a);
                            if (!Thread.currentThread().isInterrupted() && KsyHttpConnection.this.f108240i != null) {
                                KsyHttpConnection.this.f108240i.onHttpResponse(KsyHttpConnection.this.f108238g);
                            }
                            BufferedReader bufferedReader = this.f108255e;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e11) {
                                    e11.printStackTrace();
                                }
                            }
                            if (KsyHttpConnection.this.f108237f != null) {
                                KsyHttpConnection.this.f108237f.disconnect();
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            throw th2;
                        }
                    } catch (IOException e12) {
                        e12.printStackTrace();
                        this.f108251a = -1;
                        KsyHttpConnection.this.f108238g.setResponseCode(this.f108251a);
                        if (!Thread.currentThread().isInterrupted() && KsyHttpConnection.this.f108240i != null) {
                            KsyHttpConnection.this.f108240i.onHttpResponse(KsyHttpConnection.this.f108238g);
                        }
                        BufferedReader bufferedReader2 = this.f108255e;
                        if (bufferedReader2 != null) {
                            try {
                                bufferedReader2.close();
                            } catch (IOException e13) {
                                e13.printStackTrace();
                            }
                        }
                        if (KsyHttpConnection.this.f108237f != null) {
                        }
                    } catch (Exception e14) {
                        e14.printStackTrace();
                        this.f108251a = -1;
                        KsyHttpConnection.this.f108238g.setResponseCode(this.f108251a);
                        if (!Thread.currentThread().isInterrupted() && KsyHttpConnection.this.f108240i != null) {
                            KsyHttpConnection.this.f108240i.onHttpResponse(KsyHttpConnection.this.f108238g);
                        }
                        BufferedReader bufferedReader3 = this.f108255e;
                        if (bufferedReader3 != null) {
                            try {
                                bufferedReader3.close();
                            } catch (IOException e15) {
                                e15.printStackTrace();
                            }
                        }
                        if (KsyHttpConnection.this.f108237f != null) {
                        }
                    }
                } catch (KeyManagementException e16) {
                    e16.printStackTrace();
                    this.f108251a = -1;
                    KsyHttpConnection.this.f108238g.setResponseCode(this.f108251a);
                    if (!Thread.currentThread().isInterrupted() && KsyHttpConnection.this.f108240i != null) {
                        KsyHttpConnection.this.f108240i.onHttpResponse(KsyHttpConnection.this.f108238g);
                    }
                    BufferedReader bufferedReader4 = this.f108255e;
                    if (bufferedReader4 != null) {
                        try {
                            bufferedReader4.close();
                        } catch (IOException e17) {
                            e17.printStackTrace();
                        }
                    }
                    if (KsyHttpConnection.this.f108237f != null) {
                    }
                } catch (NoSuchAlgorithmException e18) {
                    e18.printStackTrace();
                    this.f108251a = -1;
                    KsyHttpConnection.this.f108238g.setResponseCode(this.f108251a);
                    if (!Thread.currentThread().isInterrupted() && KsyHttpConnection.this.f108240i != null) {
                        KsyHttpConnection.this.f108240i.onHttpResponse(KsyHttpConnection.this.f108238g);
                    }
                    BufferedReader bufferedReader5 = this.f108255e;
                    if (bufferedReader5 != null) {
                        try {
                            bufferedReader5.close();
                        } catch (IOException e19) {
                            e19.printStackTrace();
                        }
                    }
                    if (KsyHttpConnection.this.f108237f != null) {
                    }
                }
                synchronized (KsyHttpConnection.this.f108242k) {
                    try {
                        if (!KsyHttpConnection.this.f108243l) {
                            KsyHttpConnection.this.f108237f = (HttpsURLConnection) NBSInstrumentation.openConnection(this.f108253c.openConnection());
                            KsyHttpConnection.this.f108237f.setHostnameVerifier(hostnameVerifier);
                            for (String str2 : KsyHttpConnection.this.f108232a.keySet()) {
                                KsyHttpConnection.this.f108237f.addRequestProperty(str2, KsyHttpConnection.this.f108232a.get(str2));
                            }
                            if (KsyHttpConnection.this.f108235d > 0) {
                                KsyHttpConnection.this.f108237f.setConnectTimeout(KsyHttpConnection.this.f108235d);
                            }
                            if (KsyHttpConnection.this.f108234c > 0) {
                                KsyHttpConnection.this.f108237f.setReadTimeout(KsyHttpConnection.this.f108234c);
                            }
                            this.f108251a = KsyHttpConnection.this.f108237f.getResponseCode();
                            this.f108252b = KsyHttpConnection.this.f108237f.getResponseMessage();
                            if (this.f108251a == 200) {
                                KsyHttpConnection.this.f108238g.restResponse();
                                this.f108255e = new BufferedReader(new InputStreamReader(KsyHttpConnection.this.f108237f.getInputStream()));
                                while (true) {
                                    String line = this.f108255e.readLine();
                                    if (line == null) {
                                        break;
                                    } else {
                                        KsyHttpConnection.this.f108238g.appendData(line);
                                    }
                                }
                            } else {
                                this.f108251a = -1;
                            }
                            KsyHttpConnection.this.f108238g.setResponseCode(this.f108251a);
                            if (!Thread.currentThread().isInterrupted() && KsyHttpConnection.this.f108240i != null) {
                                KsyHttpConnection.this.f108240i.onHttpResponse(KsyHttpConnection.this.f108238g);
                            }
                            BufferedReader bufferedReader6 = this.f108255e;
                            if (bufferedReader6 != null) {
                                try {
                                    bufferedReader6.close();
                                } catch (IOException e21) {
                                    e21.printStackTrace();
                                }
                            }
                            if (KsyHttpConnection.this.f108237f != null) {
                                KsyHttpConnection.this.f108237f.disconnect();
                            }
                            Log.d("KsyHttpClient", "https response code: " + this.f108251a + " response message : " + this.f108252b);
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                        KsyHttpConnection.this.f108238g.setResponseCode(this.f108251a);
                        if (!Thread.currentThread().isInterrupted() && KsyHttpConnection.this.f108240i != null) {
                            KsyHttpConnection.this.f108240i.onHttpResponse(KsyHttpConnection.this.f108238g);
                        }
                        BufferedReader bufferedReader7 = this.f108255e;
                        if (bufferedReader7 != null) {
                            try {
                                bufferedReader7.close();
                            } catch (IOException e22) {
                                e22.printStackTrace();
                            }
                        }
                        if (KsyHttpConnection.this.f108237f != null) {
                            KsyHttpConnection.this.f108237f.disconnect();
                        }
                    } finally {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }
            }
        });
        this.f108239h = thread;
        thread.start();
    }

    public void setConnectTimeout(int i11) {
        this.f108235d = i11;
    }

    public void setListener(HttpResponseListener httpResponseListener) {
        this.f108240i = httpResponseListener;
    }

    public void setRequestProperty(String str, String str2) {
        this.f108232a.put(str, str2);
    }

    public void setTimeout(int i11) {
        this.f108234c = i11;
    }

    public KsyHttpConnection() {
        this.f108238g = null;
        this.f108238g = new KsyHttpResponse();
    }
}
