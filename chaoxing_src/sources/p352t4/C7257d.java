package p352t4;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import com.chaoxing.aicommon.http.HttpException;
import com.chaoxing.aicommon.http.ServerException;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.i1;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t4.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7257d {

    /* renamed from: a */
    public final Call f22743a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: t4.d$a */
    public class a extends LiveData<C7271r<String>> {

        /* renamed from: a */
        public final AtomicBoolean f22744a = new AtomicBoolean(false);

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: t4.d$a$a, reason: collision with other inner class name */
        public class C8030a implements Callback {
            public C8030a() {
            }

            public void onFailure(@NonNull Call call, @NonNull IOException e10) {
                a.this.postValue(C7271r.m24403d(e10));
            }

            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                String strString;
                if (!response.isSuccessful()) {
                    a.this.postValue(C7271r.m24402c(response, new ServerException(response.code())));
                    return;
                }
                ResponseBody responseBodyBody = response.body();
                if (responseBodyBody != null) {
                    strString = responseBodyBody.string();
                } else {
                    strString = null;
                }
                a.this.postValue(C7271r.m24404g(response, strString));
            }
        }

        public a() {
        }

        @Override // androidx.lifecycle.LiveData
        public void onActive() {
            super.onActive();
            if (this.f22744a.compareAndSet(false, true)) {
                C7257d.this.m24312d(new C8030a());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: t4.d$b */
    public class b extends LiveData<C7271r<byte[]>> {

        /* renamed from: a */
        public final AtomicBoolean f22747a = new AtomicBoolean(false);

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: t4.d$b$a */
        public class a implements Callback {
            public a() {
            }

            public void onFailure(@NonNull Call call, @NonNull IOException e10) {
                b.this.postValue(C7271r.m24403d(e10));
            }

            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                byte[] bArrBytes;
                if (!response.isSuccessful()) {
                    b.this.postValue(C7271r.m24402c(response, new ServerException(response.code())));
                    return;
                }
                ResponseBody responseBodyBody = response.body();
                if (responseBodyBody != null) {
                    bArrBytes = responseBodyBody.bytes();
                } else {
                    bArrBytes = null;
                }
                if (bArrBytes == null) {
                    bArrBytes = new byte[0];
                }
                b.this.postValue(C7271r.m24404g(response, bArrBytes));
            }
        }

        public b() {
        }

        @Override // androidx.lifecycle.LiveData
        public void onActive() {
            super.onActive();
            if (this.f22747a.compareAndSet(false, true)) {
                C7257d.this.m24312d(new a());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: t4.d$c */
    public class c extends LiveData<C7271r<InputStream>> {

        /* renamed from: a */
        public final AtomicBoolean f22750a = new AtomicBoolean(false);

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: t4.d$c$a */
        public class a implements Callback {
            public a() {
            }

            public void onFailure(@NonNull Call call, @NonNull IOException e10) {
                c.this.postValue(C7271r.m24403d(e10));
            }

            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                InputStream inputStreamByteStream;
                if (!response.isSuccessful()) {
                    c.this.postValue(C7271r.m24402c(response, new ServerException(response.code())));
                    return;
                }
                ResponseBody responseBodyBody = response.body();
                if (responseBodyBody != null) {
                    inputStreamByteStream = responseBodyBody.byteStream();
                } else {
                    inputStreamByteStream = null;
                }
                if (inputStreamByteStream != null) {
                    c.this.postValue(C7271r.m24404g(response, inputStreamByteStream));
                } else {
                    c.this.postValue(C7271r.m24402c(response, new HttpException("body is null")));
                }
            }
        }

        public c() {
        }

        @Override // androidx.lifecycle.LiveData
        public void onActive() {
            super.onActive();
            if (this.f22750a.compareAndSet(false, true)) {
                C7257d.this.m24312d(new a());
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: t4.d$d */
    public class d<T> extends LiveData<C7271r<T>> {

        /* renamed from: a */
        public final AtomicBoolean f22753a = new AtomicBoolean(false);

        /* renamed from: b */
        public final /* synthetic */ InterfaceC7272s f22754b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: t4.d$d$a */
        public class a implements Callback {
            public a() {
            }

            public void onFailure(@NonNull Call call, @NonNull IOException e10) {
                d.this.postValue(C7271r.m24403d(e10));
            }

            public void onResponse(@NonNull Call call, @NonNull Response rawResponse) throws IOException {
                C7271r c7271rM24402c;
                if (rawResponse.isSuccessful()) {
                    ResponseBody responseBodyBody = rawResponse.body();
                    if (responseBodyBody != null) {
                        try {
                            c7271rM24402c = C7271r.m24404g(rawResponse, d.this.f22754b.m24410a(responseBodyBody));
                        } catch (RuntimeException e10) {
                            e10.printStackTrace();
                            c7271rM24402c = C7271r.m24402c(rawResponse, e10);
                        }
                    } else {
                        c7271rM24402c = C7271r.m24402c(rawResponse, new HttpException("body is null"));
                    }
                } else {
                    c7271rM24402c = C7271r.m24402c(rawResponse, new ServerException(rawResponse.code()));
                }
                d.this.postValue(c7271rM24402c);
            }
        }

        public d(final InterfaceC7272s val$converter) {
            this.f22754b = val$converter;
        }

        @Override // androidx.lifecycle.LiveData
        public void onActive() {
            super.onActive();
            if (this.f22753a.compareAndSet(false, true)) {
                C7257d.this.m24312d(new a());
            }
        }
    }

    /* renamed from: c */
    public void m24311c() {
        this.f22743a.cancel();
    }

    /* renamed from: d */
    public void m24312d(Callback responseCallback) {
        this.f22743a.enqueue(responseCallback);
    }

    @NonNull
    /* renamed from: e */
    public Response m24313e() throws IOException {
        return this.f22743a.execute();
    }

    /* renamed from: f */
    public boolean m24314f() {
        return this.f22743a.isCanceled();
    }

    /* renamed from: g */
    public boolean m24315g() {
        return this.f22743a.isExecuted();
    }

    /* renamed from: h */
    public LiveData<C7271r<byte[]>> m24316h() {
        return new b();
    }

    /* renamed from: i */
    public <T> LiveData<C7271r<T>> m24317i(@NonNull InterfaceC7272s<T> converter) {
        return new d(converter);
    }

    /* renamed from: j */
    public LiveData<C7271r<InputStream>> m24318j() {
        return new c();
    }

    /* renamed from: k */
    public LiveData<C7271r<String>> m24319k() {
        return new a();
    }

    @NonNull
    /* renamed from: l */
    public Request m24320l() {
        return this.f22743a.request();
    }

    @NonNull
    /* renamed from: o */
    public i1 m24323o() {
        return this.f22743a.timeout();
    }

    public C7257d(@NonNull C7258e client) {
        this.f22743a = client.f22758a.newCall(client.f22759b.f22770a);
    }

    /* renamed from: a */
    public InputStream m24309a() throws IOException {
        Response responseM24313e = m24313e();
        if (responseM24313e.isSuccessful()) {
            ResponseBody responseBodyBody = responseM24313e.body();
            if (responseBodyBody != null) {
                return responseBodyBody.byteStream();
            }
            throw new HttpException("body is null");
        }
        throw new ServerException(responseM24313e.code());
    }

    /* renamed from: b */
    public byte[] m24310b() throws IOException {
        byte[] bArrBytes;
        Response responseM24313e = m24313e();
        try {
            if (responseM24313e.isSuccessful()) {
                ResponseBody responseBodyBody = responseM24313e.body();
                if (responseBodyBody != null) {
                    bArrBytes = responseBodyBody.bytes();
                } else {
                    bArrBytes = null;
                }
                if (bArrBytes == null) {
                    bArrBytes = new byte[0];
                }
                responseM24313e.close();
                return bArrBytes;
            }
            throw new ServerException(responseM24313e.code());
        } catch (Throwable th) {
            if (responseM24313e != null) {
                try {
                    responseM24313e.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* renamed from: m */
    public <T> C7271r<T> m24321m(@NonNull InterfaceC7272s<T> converter) {
        C7271r<T> c7271rM24402c;
        try {
            Response responseM24313e = m24313e();
            if (responseM24313e.isSuccessful()) {
                ResponseBody responseBodyBody = responseM24313e.body();
                if (responseBodyBody != null) {
                    try {
                        c7271rM24402c = C7271r.m24404g(responseM24313e, converter.m24410a(responseBodyBody));
                    } catch (RuntimeException e10) {
                        e10.printStackTrace();
                        c7271rM24402c = C7271r.m24402c(responseM24313e, e10);
                    }
                } else {
                    c7271rM24402c = C7271r.m24402c(responseM24313e, new HttpException("body is null"));
                }
            } else {
                c7271rM24402c = C7271r.m24402c(responseM24313e, new ServerException(responseM24313e.code()));
            }
            return c7271rM24402c;
        } catch (Exception e11) {
            return C7271r.m24403d(e11);
        }
    }

    /* renamed from: n */
    public String m24322n() throws IOException {
        String strString;
        Response responseM24313e = m24313e();
        try {
            if (responseM24313e.isSuccessful()) {
                ResponseBody responseBodyBody = responseM24313e.body();
                if (responseBodyBody != null) {
                    strString = responseBodyBody.string();
                } else {
                    strString = null;
                }
                responseM24313e.close();
                return strString;
            }
            throw new ServerException(responseM24313e.code());
        } catch (Throwable th) {
            if (responseM24313e != null) {
                try {
                    responseM24313e.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
