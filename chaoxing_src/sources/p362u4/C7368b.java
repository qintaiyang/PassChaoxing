package p362u4;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import com.chaoxing.aicommon.http.ServerException;
import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicBoolean;
import p352t4.C7271r;
import retrofit2.C6807e0;
import retrofit2.InterfaceC6804d;
import retrofit2.InterfaceC6806e;
import retrofit2.InterfaceC6808f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u4.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7368b<T> implements InterfaceC6806e<T, LiveData<C7271r<T>>> {

    /* renamed from: a */
    public final Type f22938a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: u4.b$a */
    public class a extends LiveData<C7271r<T>> {

        /* renamed from: a */
        public final AtomicBoolean f22939a = new AtomicBoolean(false);

        /* renamed from: b */
        public final /* synthetic */ InterfaceC6804d f22940b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: u4.b$a$a, reason: collision with other inner class name */
        public class C8032a implements InterfaceC6808f<T> {
            public C8032a() {
            }

            @Override // retrofit2.InterfaceC6808f
            /* renamed from: a */
            public void mo1968a(@NonNull InterfaceC6804d<T> call, @NonNull Throwable t9) {
                a.this.postValue(C7271r.m24403d(t9));
            }

            @Override // retrofit2.InterfaceC6808f
            /* renamed from: b */
            public void mo1969b(@NonNull InterfaceC6804d<T> call, @NonNull C6807e0<T> response) {
                if (response.m22286g()) {
                    a.this.postValue(C7271r.m24404g(response.m22288i(), response.m22282a()));
                } else {
                    a.this.postValue(C7271r.m24402c(response.m22288i(), new ServerException(response.m22283b())));
                }
            }
        }

        public a(final InterfaceC6804d val$call) {
            this.f22940b = val$call;
        }

        @Override // androidx.lifecycle.LiveData
        public void onActive() {
            super.onActive();
            if (this.f22939a.compareAndSet(false, true)) {
                this.f22940b.mo22261i(new C8032a());
            }
        }
    }

    @Override // retrofit2.InterfaceC6806e
    @NonNull
    /* renamed from: a */
    public Type mo22233a() {
        return this.f22938a;
    }

    @Override // retrofit2.InterfaceC6806e
    @NonNull
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public LiveData<C7271r<T>> mo22234b(@NonNull InterfaceC6804d<T> call) {
        return new a(call);
    }

    public C7368b(@NonNull Type responseType) {
        this.f22938a = responseType;
    }
}
