package p956t4;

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
import okio.C38204i1;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t4.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40161d {

    /* renamed from: a */
    public final Call f146402a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: t4.d$a */
    public class a extends LiveData<C40175r<String>> {

        /* renamed from: a */
        public final AtomicBoolean f146403a = new AtomicBoolean(false);

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: t4.d$a$a, reason: collision with other inner class name */
        public class C42318a implements Callback {
            public C42318a() {
            }

            @Override // okhttp3.Callback
            public void onFailure(@NonNull Call call, @NonNull IOException e11) {
                a.this.postValue(C40175r.m163303d(e11));
            }

            @Override // okhttp3.Callback
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                String strString;
                if (!response.isSuccessful()) {
                    a.this.postValue(C40175r.m163302c(response, new ServerException(response.code())));
                    return;
                }
                ResponseBody responseBodyBody = response.body();
                if (responseBodyBody != null) {
                    strString = responseBodyBody.string();
                } else {
                    strString = null;
                }
                a.this.postValue(C40175r.m163304g(response, strString));
            }
        }

        public a() {
        }

        @Override // androidx.lifecycle.LiveData
        public void onActive() {
            super.onActive();
            if (this.f146403a.compareAndSet(false, true)) {
                C40161d.this.m163212d(new C42318a());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: t4.d$b */
    public class b extends LiveData<C40175r<byte[]>> {

        /* renamed from: a */
        public final AtomicBoolean f146406a = new AtomicBoolean(false);

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: t4.d$b$a */
        public class a implements Callback {
            public a() {
            }

            @Override // okhttp3.Callback
            public void onFailure(@NonNull Call call, @NonNull IOException e11) {
                b.this.postValue(C40175r.m163303d(e11));
            }

            @Override // okhttp3.Callback
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                byte[] bArrBytes;
                if (!response.isSuccessful()) {
                    b.this.postValue(C40175r.m163302c(response, new ServerException(response.code())));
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
                b.this.postValue(C40175r.m163304g(response, bArrBytes));
            }
        }

        public b() {
        }

        @Override // androidx.lifecycle.LiveData
        public void onActive() {
            super.onActive();
            if (this.f146406a.compareAndSet(false, true)) {
                C40161d.this.m163212d(new a());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: t4.d$c */
    public class c extends LiveData<C40175r<InputStream>> {

        /* renamed from: a */
        public final AtomicBoolean f146409a = new AtomicBoolean(false);

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: t4.d$c$a */
        public class a implements Callback {
            public a() {
            }

            @Override // okhttp3.Callback
            public void onFailure(@NonNull Call call, @NonNull IOException e11) {
                c.this.postValue(C40175r.m163303d(e11));
            }

            @Override // okhttp3.Callback
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                InputStream inputStreamByteStream;
                if (!response.isSuccessful()) {
                    c.this.postValue(C40175r.m163302c(response, new ServerException(response.code())));
                    return;
                }
                ResponseBody responseBodyBody = response.body();
                if (responseBodyBody != null) {
                    inputStreamByteStream = responseBodyBody.byteStream();
                } else {
                    inputStreamByteStream = null;
                }
                if (inputStreamByteStream != null) {
                    c.this.postValue(C40175r.m163304g(response, inputStreamByteStream));
                } else {
                    c.this.postValue(C40175r.m163302c(response, new HttpException("body is null")));
                }
            }
        }

        public c() {
        }

        @Override // androidx.lifecycle.LiveData
        public void onActive() {
            super.onActive();
            if (this.f146409a.compareAndSet(false, true)) {
                C40161d.this.m163212d(new a());
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: t4.d$d */
    public class d<T> extends LiveData<C40175r<T>> {

        /* renamed from: a */
        public final AtomicBoolean f146412a = new AtomicBoolean(false);

        /* renamed from: b */
        public final /* synthetic */ InterfaceC40176s f146413b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: t4.d$d$a */
        public class a implements Callback {
            public a() {
            }

            @Override // okhttp3.Callback
            public void onFailure(@NonNull Call call, @NonNull IOException e11) {
                d.this.postValue(C40175r.m163303d(e11));
            }

            @Override // okhttp3.Callback
            public void onResponse(@NonNull Call call, @NonNull Response rawResponse) throws IOException {
                C40175r c40175rM163302c;
                if (rawResponse.isSuccessful()) {
                    ResponseBody responseBodyBody = rawResponse.body();
                    if (responseBodyBody != null) {
                        try {
                            c40175rM163302c = C40175r.m163304g(rawResponse, d.this.f146413b.m163310a(responseBodyBody));
                        } catch (RuntimeException e11) {
                            e11.printStackTrace();
                            c40175rM163302c = C40175r.m163302c(rawResponse, e11);
                        }
                    } else {
                        c40175rM163302c = C40175r.m163302c(rawResponse, new HttpException("body is null"));
                    }
                } else {
                    c40175rM163302c = C40175r.m163302c(rawResponse, new ServerException(rawResponse.code()));
                }
                d.this.postValue(c40175rM163302c);
            }
        }

        public d(final InterfaceC40176s val$converter) {
            this.f146413b = val$converter;
        }

        @Override // androidx.lifecycle.LiveData
        public void onActive() {
            super.onActive();
            if (this.f146412a.compareAndSet(false, true)) {
                C40161d.this.m163212d(new a());
            }
        }
    }

    /* renamed from: c */
    public void m163211c() {
        this.f146402a.cancel();
    }

    /* renamed from: d */
    public void m163212d(Callback responseCallback) {
        this.f146402a.enqueue(responseCallback);
    }

    @NonNull
    /* renamed from: e */
    public Response m163213e() throws IOException {
        return this.f146402a.execute();
    }

    /* renamed from: f */
    public boolean m163214f() {
        return this.f146402a.isCanceled();
    }

    /* renamed from: g */
    public boolean m163215g() {
        return this.f146402a.isExecuted();
    }

    /* renamed from: h */
    public LiveData<C40175r<byte[]>> m163216h() {
        return new b();
    }

    /* renamed from: i */
    public <T> LiveData<C40175r<T>> m163217i(@NonNull InterfaceC40176s<T> converter) {
        return new d(converter);
    }

    /* renamed from: j */
    public LiveData<C40175r<InputStream>> m163218j() {
        return new c();
    }

    /* renamed from: k */
    public LiveData<C40175r<String>> m163219k() {
        return new a();
    }

    @NonNull
    /* renamed from: l */
    public Request m163220l() {
        return this.f146402a.request();
    }

    @NonNull
    /* renamed from: o */
    public C38204i1 m163223o() {
        return this.f146402a.timeout();
    }

    public C40161d(@NonNull C40162e client) {
        this.f146402a = client.f146417a.newCall(client.f146418b.f146429a);
    }

    /* renamed from: a */
    public InputStream m163209a() throws IOException {
        Response responseM163213e = m163213e();
        if (responseM163213e.isSuccessful()) {
            ResponseBody responseBodyBody = responseM163213e.body();
            if (responseBodyBody != null) {
                return responseBodyBody.byteStream();
            }
            throw new HttpException("body is null");
        }
        throw new ServerException(responseM163213e.code());
    }

    /* renamed from: b */
    public byte[] m163210b() throws IOException {
        byte[] bArrBytes;
        Response responseM163213e = m163213e();
        try {
            if (responseM163213e.isSuccessful()) {
                ResponseBody responseBodyBody = responseM163213e.body();
                if (responseBodyBody != null) {
                    bArrBytes = responseBodyBody.bytes();
                } else {
                    bArrBytes = null;
                }
                if (bArrBytes == null) {
                    bArrBytes = new byte[0];
                }
                responseM163213e.close();
                return bArrBytes;
            }
            throw new ServerException(responseM163213e.code());
        } catch (Throwable th2) {
            if (responseM163213e != null) {
                try {
                    responseM163213e.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: m */
    public <T> C40175r<T> m163221m(@NonNull InterfaceC40176s<T> converter) {
        C40175r<T> c40175rM163302c;
        try {
            Response responseM163213e = m163213e();
            if (responseM163213e.isSuccessful()) {
                ResponseBody responseBodyBody = responseM163213e.body();
                if (responseBodyBody != null) {
                    try {
                        c40175rM163302c = C40175r.m163304g(responseM163213e, converter.m163310a(responseBodyBody));
                    } catch (RuntimeException e11) {
                        e11.printStackTrace();
                        c40175rM163302c = C40175r.m163302c(responseM163213e, e11);
                    }
                } else {
                    c40175rM163302c = C40175r.m163302c(responseM163213e, new HttpException("body is null"));
                }
            } else {
                c40175rM163302c = C40175r.m163302c(responseM163213e, new ServerException(responseM163213e.code()));
            }
            return c40175rM163302c;
        } catch (Exception e12) {
            return C40175r.m163303d(e12);
        }
    }

    /* renamed from: n */
    public String m163222n() throws IOException {
        String strString;
        Response responseM163213e = m163213e();
        try {
            if (responseM163213e.isSuccessful()) {
                ResponseBody responseBodyBody = responseM163213e.body();
                if (responseBodyBody != null) {
                    strString = responseBodyBody.string();
                } else {
                    strString = null;
                }
                responseM163213e.close();
                return strString;
            }
            throw new ServerException(responseM163213e.code());
        } catch (Throwable th2) {
            if (responseM163213e != null) {
                try {
                    responseM163213e.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }
}
