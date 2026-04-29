package com.baidu.mapapi.http;

import com.baidu.mapapi.http.HttpClient;
import com.baidu.mapsdkplatform.comapi.util.PermissionCheck;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AsyncHttpClient {

    /* renamed from: a */
    private int f12351a = 10000;

    /* renamed from: b */
    private int f12352b = 10000;

    /* renamed from: c */
    private ExecutorService f12353c = Executors.newCachedThreadPool();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.http.AsyncHttpClient$a */
    public class C4831a extends AbstractRunnableC4832b {

        /* renamed from: a */
        final /* synthetic */ HttpClient.ProtoResultCallback f12354a;

        /* renamed from: b */
        final /* synthetic */ String f12355b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4831a(HttpClient.ProtoResultCallback protoResultCallback, String str) {
            super(null);
            this.f12354a = protoResultCallback;
            this.f12355b = str;
        }

        @Override // com.baidu.mapapi.http.AsyncHttpClient.AbstractRunnableC4832b
        /* renamed from: a */
        public void mo14222a() throws Throwable {
            HttpClient httpClient = new HttpClient("GET", this.f12354a);
            httpClient.setMaxTimeOut(AsyncHttpClient.this.f12351a);
            httpClient.setReadTimeOut(AsyncHttpClient.this.f12352b);
            httpClient.request(this.f12355b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.mapapi.http.AsyncHttpClient$b */
    public static abstract class AbstractRunnableC4832b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private AbstractRunnableC4832b() {
        }

        /* renamed from: a */
        public abstract void mo14222a();

        public /* synthetic */ AbstractRunnableC4832b(C4831a c4831a) {
            this();
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            mo14222a();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public void get(String str, HttpClient.ProtoResultCallback protoResultCallback) {
        if (str == null) {
            throw new IllegalArgumentException("URI cannot be null");
        }
        this.f12353c.submit(new C4831a(protoResultCallback, str));
    }

    public boolean isAuthorized() {
        int iPermissionCheck = PermissionCheck.permissionCheck();
        if (iPermissionCheck != 0 && iPermissionCheck != 602 && iPermissionCheck != 601) {
            return false;
        }
        return true;
    }
}
