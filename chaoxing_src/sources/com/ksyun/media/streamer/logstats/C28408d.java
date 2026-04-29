package com.ksyun.media.streamer.logstats;

import android.content.Context;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Base64;
import com.ksyun.media.streamer.util.StringWrapper;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Calendar;
import java.util.Date;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.ksyun.media.streamer.logstats.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28408d {

    /* renamed from: a */
    private static final String f107938a = "StreamSucessCount";

    /* renamed from: b */
    private static final boolean f107939b = false;

    /* renamed from: c */
    private static final int f107940c = 5000;

    /* renamed from: d */
    private static final int f107941d = 5000;

    /* renamed from: e */
    private static final String f107942e = "http://videodev.ksyun.com:8980/univ/clientcounter";

    /* renamed from: f */
    private Context f107943f;

    /* renamed from: g */
    private StringWrapper f107944g;

    /* renamed from: h */
    private String f107945h;

    /* renamed from: i */
    private String f107946i;

    /* renamed from: j */
    private String f107947j;

    /* renamed from: k */
    private String f107948k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.ksyun.media.streamer.logstats.d$a */
    public class a extends AsyncTask<String, Void, Void> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private a() {
        }

        /* renamed from: a */
        public Void m114461a(String... strArr) throws Throwable {
            HttpURLConnection httpURLConnection;
            Throwable th2;
            C28408d.this.m114455c();
            try {
                httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(new URL(C28408d.this.f107948k).openConnection());
                try {
                    httpURLConnection.setRequestMethod("GET");
                    httpURLConnection.setConnectTimeout(5000);
                    httpURLConnection.setReadTimeout(5000);
                    if (httpURLConnection.getResponseCode() == 200) {
                        C28408d.this.m114452a(httpURLConnection.getInputStream());
                    }
                } catch (Exception unused) {
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    return null;
                } catch (Throwable th3) {
                    th2 = th3;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    throw th2;
                }
            } catch (Exception unused2) {
                httpURLConnection = null;
            } catch (Throwable th4) {
                httpURLConnection = null;
                th2 = th4;
            }
            httpURLConnection.disconnect();
            return null;
        }

        @Override // android.os.AsyncTask
        public /* synthetic */ Void doInBackground(String[] strArr) throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM114461a = m114461a(strArr);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM114461a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m114455c() {
        if (this.f107945h == null) {
            m114456d();
        }
        m114457e();
        this.f107948k = f107942e + "?accesskey=" + this.f107944g.getStringInfo(StringWrapper.COUNT_ACCESS_KEY) + "&expire=" + this.f107947j + "&cont=" + this.f107945h + "&uniqname=" + C28407c.m114434a() + "&signature=" + this.f107946i;
    }

    /* renamed from: d */
    private void m114456d() {
        JSONObject jSONObjectM114382b = C28405a.m114382b(this.f107943f);
        if (jSONObjectM114382b != null) {
            String string = jSONObjectM114382b.toString();
            if (TextUtils.isEmpty(string)) {
                return;
            }
            String strEncodeToString = Base64.encodeToString(string.getBytes(), 2);
            this.f107945h = strEncodeToString;
            try {
                this.f107945h = URLEncoder.encode(strEncodeToString, C28407c.f107931a);
            } catch (UnsupportedEncodingException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: e */
    private void m114457e() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("GET\n");
        sb2.append(String.valueOf(this.f107947j));
        sb2.append("\n");
        sb2.append("cont=" + this.f107945h + "&method=clientcounter&uniqname=" + C28407c.m114434a());
        this.f107946i = C28407c.m114438a(this.f107944g.getStringInfo(StringWrapper.COUNT_SECRET_KEY), sb2.toString());
    }

    /* renamed from: b */
    public Context m114460b() {
        return this.f107943f;
    }

    public C28408d(Context context, StringWrapper stringWrapper) {
        this.f107943f = context;
        this.f107944g = stringWrapper;
    }

    /* renamed from: f */
    private long m114458f() {
        long timeInMillis = (Calendar.getInstance().getTimeInMillis() / 1000) + 600;
        new Date(1000 * timeInMillis);
        return timeInMillis;
    }

    /* renamed from: a */
    public synchronized void m114459a() {
        this.f107947j = String.valueOf(m114458f());
        new a().execute(new String[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m114452a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i11 = inputStream.read(bArr);
            if (i11 != -1) {
                byteArrayOutputStream.write(bArr, 0, i11);
            } else {
                inputStream.close();
                String string = byteArrayOutputStream.toString();
                byteArrayOutputStream.close();
                return string;
            }
        }
    }
}
