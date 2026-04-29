package com.tencent.aai.task.net.networktime;

import com.alibaba.android.arouter.utils.C3734b;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.aai.log.AAILogger;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.aai.task.net.networktime.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30303a {

    /* renamed from: b */
    public InterfaceC30304b f115360b;

    /* renamed from: a */
    public final String f115359a = getClass().getSimpleName();

    /* renamed from: c */
    public final ExecutorService f115361c = Executors.newSingleThreadExecutor();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.tencent.aai.task.net.networktime.a$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            long j11;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(new URL("https://asr.cloud.tencent.com/server_time").openConnection());
                    httpURLConnection.setRequestMethod("GET");
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                    StringBuilder sb2 = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        } else {
                            sb2.append(line);
                        }
                    }
                    String string = sb2.toString();
                    httpURLConnection.disconnect();
                    if (string.contains(C3734b.f7400h)) {
                        string = string.replace(C3734b.f7400h, "");
                    }
                    try {
                        j11 = Long.parseLong(string) / 1000;
                    } catch (NumberFormatException unused) {
                        j11 = 0;
                    }
                    AAILogger.m122611d(C30303a.this.f115359a, "run: timeTamp=" + j11 + ",nowTime=" + System.currentTimeMillis());
                    if (C30303a.this.f115360b != null) {
                        C30303a.this.f115360b.mo122603a(j11);
                    }
                } catch (IOException e11) {
                    if (C30303a.this.f115360b != null) {
                        C30303a.this.f115360b.mo122603a(0L);
                    }
                    AAILogger.m122612e(C30303a.this.f115359a, "Failed to synchronize server time" + e11.toString());
                }
            } catch (MalformedURLException e12) {
                if (C30303a.this.f115360b != null) {
                    C30303a.this.f115360b.mo122603a(0L);
                }
                AAILogger.m122612e(C30303a.this.f115359a, "Failed to synchronize server time" + e12.toString());
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public void m122751a() {
        this.f115361c.execute(new a());
    }

    /* renamed from: b */
    public void m122753b() {
        m122751a();
    }

    /* renamed from: a */
    public void m122752a(InterfaceC30304b interfaceC30304b) {
        this.f115360b = interfaceC30304b;
    }
}
