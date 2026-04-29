package ge;

import androidx.lifecycle.LiveData;
import de.C32518b;
import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicBoolean;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39532e;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: ge.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33343f<R> implements InterfaceC39532e<R, LiveData<C32518b<R>>> {

    /* renamed from: a */
    public final Type f127885a;

    /* renamed from: b */
    public boolean f127886b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ge.f$a */
    public class a extends LiveData<C32518b<R>> {

        /* renamed from: a */
        public AtomicBoolean f127887a = new AtomicBoolean(false);

        /* renamed from: b */
        public final /* synthetic */ InterfaceC39530d f127888b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: ge.f$a$a, reason: collision with other inner class name */
        public class C42230a implements InterfaceC39534f<R> {
            public C42230a() {
            }

            @Override // retrofit2.InterfaceC39534f
            /* renamed from: a */
            public void mo848a(InterfaceC39530d<R> call, Throwable throwable) {
                a.this.postValue(C33347j.m135181l(throwable));
            }

            @Override // retrofit2.InterfaceC39534f
            /* renamed from: b */
            public void mo849b(InterfaceC39530d<R> call, C39533e0<R> response) {
                a aVar = a.this;
                aVar.postValue(C33347j.m135182m(response, C33343f.this.f127886b));
            }
        }

        public a(final InterfaceC39530d val$call) {
            this.f127888b = val$call;
        }

        @Override // androidx.lifecycle.LiveData
        public void onActive() {
            super.onActive();
            if (this.f127887a.compareAndSet(false, true)) {
                setValue(C32518b.m132369h());
                this.f127888b.mo160392i(new C42230a());
            }
        }
    }

    @Override // retrofit2.InterfaceC39532e
    /* renamed from: a */
    public Type mo135157a() {
        return this.f127885a;
    }

    @Override // retrofit2.InterfaceC39532e
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public LiveData<C32518b<R>> mo135158b(final InterfaceC39530d<R> call) {
        return new a(call);
    }

    /* renamed from: e */
    public void m135160e(boolean throwApiDataEmptyException) {
        this.f127886b = throwApiDataEmptyException;
    }

    public C33343f(Type responseType) {
        this.f127885a = responseType;
    }
}
