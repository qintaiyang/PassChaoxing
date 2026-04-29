package p678j9;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import com.chaoxing.android.cxhttp.HttpException;
import com.chaoxing.android.cxhttp.ServerException;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j9.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C35090a {

    /* renamed from: a */
    public final C35092c f132591a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: j9.a$a */
    public class a extends LiveData<C35109t<String>> {

        /* renamed from: a */
        public final AtomicBoolean f132592a = new AtomicBoolean(false);

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: j9.a$a$a, reason: collision with other inner class name */
        public class C42247a implements Callback {
            public C42247a() {
            }

            @Override // okhttp3.Callback
            public void onFailure(@NonNull Call call, @NonNull IOException iOException) {
                a.this.postValue(C35109t.m139284i(null, iOException));
            }

            @Override // okhttp3.Callback
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                String strString;
                if (!response.isSuccessful()) {
                    a.this.postValue(C35109t.m139284i(response, new ServerException(response.code())));
                    return;
                }
                ResponseBody responseBodyBody = response.body();
                if (responseBodyBody != null) {
                    strString = responseBodyBody.string();
                } else {
                    strString = null;
                }
                a.this.postValue(C35109t.m139285p(response, strString));
            }
        }

        public a() {
        }

        @Override // androidx.lifecycle.LiveData
        public void onActive() {
            super.onActive();
            if (this.f132592a.compareAndSet(false, true)) {
                C35090a.this.f132591a.enqueue(new C42247a());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: j9.a$b */
    public class b extends LiveData<C35109t<byte[]>> {

        /* renamed from: a */
        public final AtomicBoolean f132595a = new AtomicBoolean(false);

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: j9.a$b$a */
        public class a implements Callback {
            public a() {
            }

            @Override // okhttp3.Callback
            public void onFailure(@NonNull Call call, @NonNull IOException iOException) {
                b.this.postValue(C35109t.m139284i(null, iOException));
            }

            @Override // okhttp3.Callback
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                byte[] bArrBytes;
                if (!response.isSuccessful()) {
                    b.this.postValue(C35109t.m139284i(response, new ServerException(response.code())));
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
                b.this.postValue(C35109t.m139285p(response, bArrBytes));
            }
        }

        public b() {
        }

        @Override // androidx.lifecycle.LiveData
        public void onActive() {
            super.onActive();
            if (this.f132595a.compareAndSet(false, true)) {
                C35090a.this.f132591a.enqueue(new a());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: j9.a$c */
    public class c extends LiveData<C35109t<Void>> {

        /* renamed from: a */
        public final AtomicBoolean f132598a = new AtomicBoolean(false);

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: j9.a$c$a */
        public class a implements Callback {
            @Override // okhttp3.Callback
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                c.this.postValue(C35109t.m139285p(response, null));
            }

            public a() {
            }

            @Override // okhttp3.Callback
            public void onFailure(@NonNull Call call, @NonNull IOException iOException) {
                c.this.postValue(C35109t.m139284i(null, iOException));
            }
        }

        public c() {
        }

        @Override // androidx.lifecycle.LiveData
        public void onActive() {
            super.onActive();
            if (this.f132598a.compareAndSet(false, true)) {
                C35090a.this.f132591a.enqueue(new a());
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: j9.a$d */
    public class d<T> extends LiveData<C35109t<T>> {

        /* renamed from: a */
        public final AtomicBoolean f132601a = new AtomicBoolean(false);

        /* renamed from: b */
        public final /* synthetic */ InterfaceC35110u f132602b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: j9.a$d$a */
        public class a implements Callback {
            public a() {
            }

            @Override // okhttp3.Callback
            public void onFailure(@NonNull Call call, @NonNull IOException iOException) {
                d.this.postValue(C35109t.m139284i(null, iOException));
            }

            @Override // okhttp3.Callback
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                C35109t c35109tM139284i;
                if (response.isSuccessful()) {
                    ResponseBody responseBodyBody = response.body();
                    if (responseBodyBody != null) {
                        try {
                            c35109tM139284i = C35109t.m139285p(response, d.this.f132602b.mo48250a(responseBodyBody));
                        } catch (RuntimeException e11) {
                            c35109tM139284i = C35109t.m139284i(response, e11);
                        }
                    } else {
                        c35109tM139284i = C35109t.m139284i(response, new HttpException("body is null"));
                    }
                } else {
                    c35109tM139284i = C35109t.m139284i(response, new ServerException(response.code()));
                }
                d.this.postValue(c35109tM139284i);
            }
        }

        public d(InterfaceC35110u interfaceC35110u) {
            this.f132602b = interfaceC35110u;
        }

        @Override // androidx.lifecycle.LiveData
        public void onActive() {
            super.onActive();
            if (this.f132601a.compareAndSet(false, true)) {
                C35090a.this.f132591a.enqueue(new a());
            }
        }
    }

    /* renamed from: b */
    public LiveData<C35109t<byte[]>> m139157b() {
        return new b();
    }

    /* renamed from: c */
    public LiveData<C35109t<Void>> m139158c() {
        return new c();
    }

    /* renamed from: d */
    public <T> LiveData<C35109t<T>> m139159d(@NonNull InterfaceC35110u<T> interfaceC35110u) {
        return new d(interfaceC35110u);
    }

    /* renamed from: e */
    public LiveData<C35109t<String>> m139160e() {
        return new a();
    }

    public C35090a(@NonNull C35092c c35092c) {
        this.f132591a = c35092c;
    }
}
