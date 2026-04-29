package p711k9;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import com.chaoxing.android.cxhttp.ServerException;
import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicBoolean;
import p678j9.C35109t;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39532e;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: k9.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C35288b<T> implements InterfaceC39532e<T, LiveData<C35109t<T>>> {

    /* renamed from: a */
    public final Type f133277a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: k9.b$a */
    public class a extends LiveData<C35109t<T>> {

        /* renamed from: a */
        public final AtomicBoolean f133278a = new AtomicBoolean(false);

        /* renamed from: b */
        public final /* synthetic */ InterfaceC39530d f133279b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: k9.b$a$a, reason: collision with other inner class name */
        public class C42250a implements InterfaceC39534f<T> {
            public C42250a() {
            }

            @Override // retrofit2.InterfaceC39534f
            /* renamed from: a */
            public void mo848a(@NonNull InterfaceC39530d<T> interfaceC39530d, @NonNull Throwable th2) {
                a.this.postValue(C35109t.m139284i(null, th2));
            }

            @Override // retrofit2.InterfaceC39534f
            /* renamed from: b */
            public void mo849b(@NonNull InterfaceC39530d<T> interfaceC39530d, @NonNull C39533e0<T> c39533e0) {
                if (c39533e0.m160417g()) {
                    a.this.postValue(C35109t.m139285p(c39533e0.m160419i(), c39533e0.m160413a()));
                } else {
                    a.this.postValue(C35109t.m139284i(c39533e0.m160419i(), new ServerException(c39533e0.m160414b())));
                }
            }
        }

        public a(InterfaceC39530d interfaceC39530d) {
            this.f133279b = interfaceC39530d;
        }

        @Override // androidx.lifecycle.LiveData
        public void onActive() {
            super.onActive();
            if (this.f133278a.compareAndSet(false, true)) {
                this.f133279b.mo160392i(new C42250a());
            }
        }
    }

    @Override // retrofit2.InterfaceC39532e
    @NonNull
    /* renamed from: a */
    public Type mo135157a() {
        return this.f133277a;
    }

    @Override // retrofit2.InterfaceC39532e
    @NonNull
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public LiveData<C35109t<T>> mo135158b(@NonNull InterfaceC39530d<T> interfaceC39530d) {
        return new a(interfaceC39530d);
    }

    public C35288b(@NonNull Type type) {
        this.f133277a = type;
    }
}
