package com.efs.sdk.net;

import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.integrationtesting.IntegrationTestingUtil;
import com.efs.sdk.net.p287a.C25695a;
import com.efs.sdk.net.p287a.C25708e;
import com.efs.sdk.net.p287a.C25709f;
import com.efs.sdk.net.p287a.p288a.C25696a;
import com.efs.sdk.net.p287a.p288a.C25698c;
import com.efs.sdk.net.p287a.p288a.C25700e;
import com.efs.sdk.net.p287a.p288a.C25702g;
import com.efs.sdk.net.p287a.p288a.C25703h;
import com.efs.sdk.net.p287a.p288a.InterfaceC25701f;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.InflaterOutputStream;
import okhttp3.Connection;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import okio.C38239s0;
import okio.InterfaceC38226m;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class OkHttpInterceptor implements Interceptor {

    /* renamed from: a */
    private final InterfaceC25701f f98276a = C25702g.m105108b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.efs.sdk.net.OkHttpInterceptor$a */
    public static class C25690a extends ResponseBody {

        /* renamed from: a */
        private final ResponseBody f98277a;

        /* renamed from: b */
        private final BufferedSource f98278b;

        @Override // okhttp3.ResponseBody
        public final long contentLength() {
            return this.f98277a.contentLength();
        }

        @Override // okhttp3.ResponseBody
        public final MediaType contentType() {
            return this.f98277a.contentType();
        }

        @Override // okhttp3.ResponseBody
        public final BufferedSource source() {
            return this.f98278b;
        }

        public C25690a(ResponseBody responseBody, InputStream inputStream) {
            this.f98277a = responseBody;
            this.f98278b = C38239s0.m157770e(C38239s0.m157786u(inputStream));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.efs.sdk.net.OkHttpInterceptor$b */
    public static class C25691b implements InterfaceC25701f.b {

        /* renamed from: a */
        private final String f98279a;

        /* renamed from: b */
        private final Request f98280b;

        /* renamed from: c */
        private C25703h f98281c;

        @Override // com.efs.sdk.net.p287a.p288a.InterfaceC25701f.c
        /* renamed from: a */
        public final String mo105076a() {
            return this.f98279a;
        }

        @Override // com.efs.sdk.net.p287a.p288a.InterfaceC25701f.b
        /* renamed from: b */
        public final String mo105078b() {
            return this.f98280b.url().toString();
        }

        @Override // com.efs.sdk.net.p287a.p288a.InterfaceC25701f.a
        /* renamed from: a */
        public final String mo105077a(int i11) {
            return this.f98280b.headers().name(i11);
        }

        @Override // com.efs.sdk.net.p287a.p288a.InterfaceC25701f.a
        /* renamed from: b */
        public final String mo105079b(int i11) {
            return this.f98280b.headers().value(i11);
        }

        @Override // com.efs.sdk.net.p287a.p288a.InterfaceC25701f.b
        /* renamed from: c */
        public final String mo105080c() {
            return this.f98280b.method();
        }

        @Override // com.efs.sdk.net.p287a.p288a.InterfaceC25701f.b
        @Nullable
        /* renamed from: d */
        public final byte[] mo105081d() throws IOException {
            RequestBody requestBodyBody = this.f98280b.body();
            if (requestBodyBody == null) {
                return null;
            }
            C25703h c25703h = this.f98281c;
            String strHeader = this.f98280b.header("Content-Encoding");
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            C25696a c25696a = new C25696a("gzip".equals(strHeader) ? C25700e.m105101a(byteArrayOutputStream) : "deflate".equals(strHeader) ? new InflaterOutputStream(byteArrayOutputStream) : byteArrayOutputStream);
            c25703h.f98311c = c25696a;
            c25703h.f98310b = byteArrayOutputStream;
            InterfaceC38226m interfaceC38226mM157769d = C38239s0.m157769d(C38239s0.m157781p(c25696a));
            try {
                requestBodyBody.writeTo(interfaceC38226mM157769d);
                interfaceC38226mM157769d.close();
                C25703h c25703h2 = this.f98281c;
                c25703h2.m105110b();
                return c25703h2.f98310b.toByteArray();
            } catch (Throwable th2) {
                interfaceC38226mM157769d.close();
                throw th2;
            }
        }

        @Override // com.efs.sdk.net.p287a.p288a.InterfaceC25701f.a
        /* renamed from: e */
        public final int mo105082e() {
            return this.f98280b.headers().size();
        }

        public C25691b(String str, Request request, C25703h c25703h) {
            this.f98279a = str;
            this.f98280b = request;
            this.f98281c = c25703h;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.efs.sdk.net.OkHttpInterceptor$c */
    public static class C25692c implements InterfaceC25701f.d {

        /* renamed from: a */
        private final String f98282a;

        /* renamed from: b */
        private final Request f98283b;

        /* renamed from: c */
        private final Response f98284c;

        /* renamed from: d */
        @Nullable
        private final Connection f98285d;

        @Override // com.efs.sdk.net.p287a.p288a.InterfaceC25701f.e
        /* renamed from: a */
        public final String mo105083a() {
            return this.f98282a;
        }

        @Override // com.efs.sdk.net.p287a.p288a.InterfaceC25701f.e
        /* renamed from: b */
        public final int mo105084b() {
            return this.f98284c.code();
        }

        @Override // com.efs.sdk.net.p287a.p288a.InterfaceC25701f.a
        /* renamed from: a */
        public final String mo105077a(int i11) {
            return this.f98284c.headers().name(i11);
        }

        @Override // com.efs.sdk.net.p287a.p288a.InterfaceC25701f.a
        /* renamed from: b */
        public final String mo105079b(int i11) {
            return this.f98284c.headers().value(i11);
        }

        @Override // com.efs.sdk.net.p287a.p288a.InterfaceC25701f.a
        /* renamed from: e */
        public final int mo105082e() {
            return this.f98284c.headers().size();
        }

        public C25692c(String str, Request request, Response response, @Nullable Connection connection) {
            this.f98282a = str;
            this.f98283b = request;
            this.f98284c = response;
            this.f98285d = connection;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003f A[Catch: all -> 0x0037, TryCatch #1 {all -> 0x0037, blocks: (B:10:0x0026, B:13:0x002d, B:17:0x003f, B:19:0x005c, B:21:0x0066, B:18:0x0056), top: B:60:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0056 A[Catch: all -> 0x0037, TryCatch #1 {all -> 0x0037, blocks: (B:10:0x0026, B:13:0x002d, B:17:0x003f, B:19:0x005c, B:21:0x0066, B:18:0x0056), top: B:60:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0066 A[Catch: all -> 0x0037, TryCatch #1 {all -> 0x0037, blocks: (B:10:0x0026, B:13:0x002d, B:17:0x003f, B:19:0x005c, B:21:0x0066, B:18:0x0056), top: B:60:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c0 A[Catch: all -> 0x00bc, TryCatch #2 {all -> 0x00bc, blocks: (B:33:0x00b5, B:39:0x00c0, B:41:0x00c6, B:42:0x00d3, B:44:0x00d9, B:46:0x00e9, B:48:0x00f4, B:50:0x00f8, B:51:0x00fc, B:53:0x0110, B:54:0x0122, B:55:0x012a), top: B:61:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d9 A[Catch: all -> 0x00bc, TryCatch #2 {all -> 0x00bc, blocks: (B:33:0x00b5, B:39:0x00c0, B:41:0x00c6, B:42:0x00d3, B:44:0x00d9, B:46:0x00e9, B:48:0x00f4, B:50:0x00f8, B:51:0x00fc, B:53:0x0110, B:54:0x0122, B:55:0x012a), top: B:61:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0122 A[Catch: all -> 0x00bc, TryCatch #2 {all -> 0x00bc, blocks: (B:33:0x00b5, B:39:0x00c0, B:41:0x00c6, B:42:0x00d3, B:44:0x00d9, B:46:0x00e9, B:48:0x00f4, B:50:0x00f8, B:51:0x00fc, B:53:0x0110, B:54:0x0122, B:55:0x012a), top: B:61:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // okhttp3.Interceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Response intercept(Interceptor.Chain chain) throws IOException {
        C25703h c25703h;
        String str;
        boolean z11;
        C25703h c25703h2;
        boolean zEnableTracer;
        String str2;
        Connection connection;
        MediaType mediaTypeContentType;
        InputStream inputStreamByteStream;
        Request request = chain.request();
        try {
            Log.m104351d("NetTrace-Interceptor", "begin intercept");
            zEnableTracer = NetManager.getNetConfigManager() != null ? NetManager.getNetConfigManager().enableTracer() : false;
            if (zEnableTracer) {
                if (request == null) {
                }
                C25709f c25709fM105114a = C25708e.m105114a(chain.call());
                if (c25709fM105114a == null) {
                }
                Log.m104351d("NetTrace-Interceptor", "intercept request id is ".concat(String.valueOf(str2)));
                C25695a.m105091a().m105093a(str2).f98319c = request.url().toString();
                c25703h2 = new C25703h(this.f98276a, str2);
                this.f98276a.mo105106a(new C25691b(str2, request, c25703h2));
            } else {
                try {
                    if (IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                        if (request == null) {
                            Log.m104351d("NetTrace-Interceptor", "intercept request is " + request.toString());
                        } else {
                            Log.m104351d("NetTrace-Interceptor", "intercept request is null~");
                        }
                        C25709f c25709fM105114a2 = C25708e.m105114a(chain.call());
                        str2 = c25709fM105114a2 == null ? c25709fM105114a2.f98363a : "unknown";
                        try {
                            Log.m104351d("NetTrace-Interceptor", "intercept request id is ".concat(String.valueOf(str2)));
                            C25695a.m105091a().m105093a(str2).f98319c = request.url().toString();
                            c25703h2 = new C25703h(this.f98276a, str2);
                        } catch (Throwable th2) {
                            th = th2;
                            str = str2;
                            z11 = zEnableTracer;
                            c25703h = null;
                        }
                        try {
                            this.f98276a.mo105106a(new C25691b(str2, request, c25703h2));
                        } catch (Throwable th3) {
                            boolean z12 = zEnableTracer;
                            c25703h = c25703h2;
                            th = th3;
                            str = str2;
                            z11 = z12;
                            th.printStackTrace();
                            c25703h2 = c25703h;
                            zEnableTracer = z11;
                            str2 = str;
                            Response responseProceed = chain.proceed(request);
                            if (!zEnableTracer) {
                            }
                            if (c25703h2 != null) {
                            }
                            connection = chain.connection();
                            if (connection == null) {
                            }
                        }
                    } else {
                        Log.m104351d("NetTrace-Interceptor", "net enable is false~");
                        c25703h2 = null;
                        str2 = null;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    str = null;
                    z11 = zEnableTracer;
                    c25703h = null;
                    th.printStackTrace();
                    c25703h2 = c25703h;
                    zEnableTracer = z11;
                    str2 = str;
                    Response responseProceed2 = chain.proceed(request);
                    if (!zEnableTracer) {
                    }
                    if (c25703h2 != null) {
                        c25703h2.m105110b();
                        InterfaceC25701f interfaceC25701f = c25703h2.f98309a;
                        c25703h2.f98310b.size();
                        interfaceC25701f.mo105105a();
                    }
                    connection = chain.connection();
                    if (connection == null) {
                    }
                }
            }
        } catch (Throwable th5) {
            th = th5;
            c25703h = null;
            str = null;
            z11 = false;
        }
        Response responseProceed22 = chain.proceed(request);
        if (!zEnableTracer) {
            try {
                if (!IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                    return responseProceed22;
                }
            } catch (Throwable th6) {
                th6.printStackTrace();
                return responseProceed22;
            }
        }
        if (c25703h2 != null && c25703h2.m105109a()) {
            c25703h2.m105110b();
            InterfaceC25701f interfaceC25701f2 = c25703h2.f98309a;
            c25703h2.f98310b.size();
            interfaceC25701f2.mo105105a();
        }
        connection = chain.connection();
        if (connection == null) {
            throw new IllegalStateException("No connection associated with this request; did you use addInterceptor instead of addNetworkInterceptor?");
        }
        this.f98276a.mo105107a(new C25692c(str2, request, responseProceed22, connection));
        ResponseBody responseBodyBody = responseProceed22.body();
        if (responseBodyBody != null) {
            mediaTypeContentType = responseBodyBody.contentType();
            inputStreamByteStream = responseBodyBody.byteStream();
        } else {
            mediaTypeContentType = null;
            inputStreamByteStream = null;
        }
        InterfaceC25701f interfaceC25701f3 = this.f98276a;
        String string = mediaTypeContentType != null ? mediaTypeContentType.toString() : null;
        String strHeader = responseProceed22.header("Content-Encoding");
        new C25698c(this.f98276a, str2);
        InputStream inputStreamMo105104a = interfaceC25701f3.mo105104a(str2, string, strHeader, inputStreamByteStream);
        return inputStreamMo105104a != null ? responseProceed22.newBuilder().body(new C25690a(responseBodyBody, inputStreamMo105104a)).build() : responseProceed22;
    }
}
