package p977u4;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import com.chaoxing.aicommon.http.ServerException;
import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicBoolean;
import p956t4.C40175r;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39532e;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u4.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40436b<T> implements InterfaceC39532e<T, LiveData<C40175r<T>>> {

    /* renamed from: a */
    public final Type f147636a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: u4.b$a */
    public class a extends LiveData<C40175r<T>> {

        /* renamed from: a */
        public final AtomicBoolean f147637a = new AtomicBoolean(false);

        /* renamed from: b */
        public final /* synthetic */ InterfaceC39530d f147638b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: u4.b$a$a, reason: collision with other inner class name */
        public class C42320a implements InterfaceC39534f<T> {
            public C42320a() {
            }

            @Override // retrofit2.InterfaceC39534f
            /* renamed from: a */
            public void mo848a(@NonNull InterfaceC39530d<T> call, @NonNull Throwable t11) {
                a.this.postValue(C40175r.m163303d(t11));
            }

            @Override // retrofit2.InterfaceC39534f
            /* renamed from: b */
            public void mo849b(@NonNull InterfaceC39530d<T> call, @NonNull C39533e0<T> response) {
                if (response.m160417g()) {
                    a.this.postValue(C40175r.m163304g(response.m160419i(), response.m160413a()));
                } else {
                    a.this.postValue(C40175r.m163302c(response.m160419i(), new ServerException(response.m160414b())));
                }
            }
        }

        public a(final InterfaceC39530d val$call) {
            this.f147638b = val$call;
        }

        @Override // androidx.lifecycle.LiveData
        public void onActive() {
            super.onActive();
            if (this.f147637a.compareAndSet(false, true)) {
                this.f147638b.mo160392i(new C42320a());
            }
        }
    }

    @Override // retrofit2.InterfaceC39532e
    @NonNull
    /* renamed from: a */
    public Type mo135157a() {
        return this.f147636a;
    }

    @Override // retrofit2.InterfaceC39532e
    @NonNull
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public LiveData<C40175r<T>> mo135158b(@NonNull InterfaceC39530d<T> call) {
        return new a(call);
    }

    public C40436b(@NonNull Type responseType) {
        this.f147636a = responseType;
    }
}
