package com.chaoxing.http.module;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import androidx.activity.C0264s;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.InterfaceC6758b;
import com.chaoxing.document.Book;
import com.fanzhou.util.C26107m;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSOkHttp3Instrumentation;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import okhttp3.Authenticator;
import okhttp3.Credentials;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Route;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpProtocolParams;
import p584ft.AbstractC33148h;
import p622hc.C33620b;
import p678j9.C35095f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AbstractHttpAsyncService extends Service {

    /* renamed from: d */
    public static final String f23799d = "AbstractHttpAsyncService";

    /* renamed from: e */
    public static String f23800e = "";

    /* renamed from: b */
    public C7487d f23802b;

    /* renamed from: a */
    public ExecutorService f23801a = (ExecutorService) C33620b.m135941a();

    /* renamed from: c */
    public IBinder f23803c = new BinderC7485b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.http.module.AbstractHttpAsyncService$b */
    public class BinderC7485b extends Binder {
        public BinderC7485b() {
        }

        /* renamed from: a */
        public InterfaceC6758b m27853a() {
            C6335d.m22919d().mo22910v(AbstractHttpAsyncService.f23799d, "HttpAsyncClientBinder return process");
            return AbstractHttpAsyncService.this.f23802b;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.http.module.AbstractHttpAsyncService$c */
    public class RunnableC7486c implements Runnable {
        Object attachment;
        InterfaceC6758b.a callback;
        Request request;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        OkHttpClient client = C35095f.m139226h();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.http.module.AbstractHttpAsyncService$c$a */
        public class a implements Authenticator {
            public a() {
            }

            @Override // okhttp3.Authenticator
            @NonNull
            public Request authenticate(@Nullable Route route, @NonNull Response response) throws IOException {
                return response.request().newBuilder().header("Authorization", Credentials.basic(AbstractC33148h.f127440k, AbstractC33148h.f127441l)).build();
            }
        }

        public RunnableC7486c(Request request, Object attachment, InterfaceC6758b.a callback) {
            C6335d.m22919d().mo22910v(AbstractHttpAsyncService.f23799d, "Class HttpRequestDD ");
            this.request = request;
            this.attachment = attachment;
            this.callback = callback;
        }

        private void consumeContent(HttpResponse httpResponse) {
            HttpEntity entity;
            if (httpResponse == null || (entity = httpResponse.getEntity()) == null) {
                return;
            }
            try {
                entity.consumeContent();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            Book book;
            OkHttpClient okHttpClientBuilderInit;
            NBSRunnableInstrumentation.preRunMethod(this);
            C6335d.m22919d().mo22910v(AbstractHttpAsyncService.f23799d, "Class HttpRequestDD run");
            Object obj = this.attachment;
            Response responseExecute = null;
            if (obj != null && (obj instanceof Book)) {
                book = (Book) obj;
            } else {
                book = null;
            }
            if (book != null) {
                if (AbstractC33148h.f127440k != null && AbstractC33148h.f127441l != null) {
                    OkHttpClient.Builder builderAuthenticator = C35095f.m139226h().newBuilder().authenticator(new a());
                    if (!C0264s.m968a(builderAuthenticator)) {
                        okHttpClientBuilderInit = builderAuthenticator.build();
                    } else {
                        okHttpClientBuilderInit = NBSOkHttp3Instrumentation.builderInit(builderAuthenticator);
                    }
                    this.client = okHttpClientBuilderInit;
                }
                BasicHttpParams basicHttpParams = new BasicHttpParams();
                basicHttpParams.setParameter("http.connection.timeout", 60000);
                basicHttpParams.setParameter("http.socket.timeout", 90000);
                HttpProtocolParams.setUserAgent(basicHttpParams, C26107m.f100226a);
                try {
                    C6335d.m22919d().mo22910v(AbstractHttpAsyncService.f23799d, "Class HttpRequestDD run context!=null opds");
                    responseExecute = this.client.newCall(this.request).execute();
                    e = null;
                } catch (IOException e11) {
                    e = e11;
                    e.printStackTrace();
                }
                try {
                    try {
                        if (this.callback != null) {
                            C6335d.m22919d().mo22910v(AbstractHttpAsyncService.f23799d, "Class HttpRequestDD run callback!=null,  callback.callback()");
                            this.callback.mo24569a(responseExecute, this.attachment, e);
                        }
                    } catch (Exception e12) {
                        e12.printStackTrace();
                    }
                } finally {
                }
            } else {
                try {
                    C6335d.m22919d().mo22910v(AbstractHttpAsyncService.f23799d, "Class HttpRequestDD run context!=null");
                    responseExecute = this.client.newCall(this.request).execute();
                    e = null;
                } catch (IOException e13) {
                    e = e13;
                    e.printStackTrace();
                }
                try {
                    try {
                        if (this.callback != null) {
                            C6335d.m22919d().mo22910v(AbstractHttpAsyncService.f23799d, "Class HttpRequestDD run callback!=null,  callback.callback()");
                            this.callback.mo24569a(responseExecute, this.attachment, e);
                        }
                    } catch (Exception e14) {
                        e14.printStackTrace();
                    }
                } finally {
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.http.module.AbstractHttpAsyncService$d */
    public class C7487d implements InterfaceC6758b {

        /* renamed from: a */
        public final OkHttpClient f23806a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.http.module.AbstractHttpAsyncService$d$a */
        public class a implements Callable<Response> {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Request val$request;

            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Response call() throws Exception {
                NBSRunnableInstrumentation.preRunMethod(this);
                Response responseCall2 = call2();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return responseCall2;
            }

            public a(final Request val$request) {
                this.val$request = val$request;
            }

            @Override // java.util.concurrent.Callable
            /* renamed from: call, reason: avoid collision after fix types in other method */
            public Response call2() throws Exception {
                NBSRunnableInstrumentation.preRunMethod(this);
                Response responseExecute = C7487d.this.f23806a.newCall(this.val$request).execute();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return responseExecute;
            }
        }

        public C7487d() {
            this.f23806a = C35095f.m139226h();
        }

        @Override // com.chaoxing.core.InterfaceC6758b
        /* renamed from: a */
        public void mo24566a(Request request, InterfaceC6758b.a callback) {
            mo24568c(request, null, callback);
        }

        @Override // com.chaoxing.core.InterfaceC6758b
        public boolean isReady() {
            return true;
        }

        @Override // com.chaoxing.core.InterfaceC6758b
        /* renamed from: b */
        public Future<Response> mo24567b(Request request) {
            return AbstractHttpAsyncService.this.f23801a.submit(new a(request));
        }

        @Override // com.chaoxing.core.InterfaceC6758b
        /* renamed from: c */
        public void mo24568c(Request request, Object attachment, InterfaceC6758b.a callback) {
            C6335d.m22919d().mo22910v(AbstractHttpAsyncService.f23799d, "Processor----execute.execute(new HttpRequestDD)");
            new Thread(AbstractHttpAsyncService.this.new RunnableC7486c(request, attachment, callback)).start();
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
        String str = f23799d;
        abstractC6346oM22919d.mo22910v(str, "onBind return binder");
        C6335d.m22919d().mo22910v(str, "onBind ACTION " + f23800e);
        return this.f23803c;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        C6335d.m22919d().mo22910v(f23799d, "onCreate");
        this.f23802b = new C7487d();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        C6335d.m22919d().mo22910v(f23799d, "HttpAsyncService is destory.");
    }
}
