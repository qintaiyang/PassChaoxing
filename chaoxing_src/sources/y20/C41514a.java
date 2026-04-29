package y20;

import android.util.Log;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y20.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C41514a {

    /* renamed from: b */
    public static volatile C41514a f150839b;

    /* renamed from: a */
    public final Map<String, b<Object>> f150840a = new HashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y20.a$b */
    public static class b<T> extends MutableLiveData<T> {

        /* renamed from: a */
        public final AtomicBoolean f150841a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: y20.a$b$a */
        public class a implements Observer<T> {

            /* renamed from: a */
            public final /* synthetic */ Observer f150842a;

            public a(Observer observer) {
                this.f150842a = observer;
            }

            @Override // androidx.lifecycle.Observer
            public void onChanged(@Nullable T t11) {
                if (b.this.f150841a.compareAndSet(true, false)) {
                    this.f150842a.onChanged(t11);
                }
            }
        }

        public b() {
            this.f150841a = new AtomicBoolean(false);
        }

        @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
        @MainThread
        public void setValue(@Nullable T t11) {
            this.f150841a.set(true);
            super.setValue(t11);
        }

        @Override // androidx.lifecycle.LiveData
        @MainThread
        public void observe(LifecycleOwner lifecycleOwner, Observer<? super T> observer) {
            if (hasActiveObservers()) {
                Log.w("BusMutableLiveData", "Multiple observers registered but only one will be notified of changes.");
            }
            super.observe(lifecycleOwner, new a(observer));
        }
    }

    /* renamed from: b */
    public synchronized <T> MutableLiveData<T> m167931b(String str, Class<T> cls) {
        try {
            if (!this.f150840a.containsKey(str)) {
                this.f150840a.put(str, new b<>());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f150840a.get(str);
    }

    /* renamed from: a */
    public static C41514a m167930a() {
        if (f150839b == null) {
            synchronized (C41514a.class) {
                try {
                    if (f150839b == null) {
                        f150839b = new C41514a();
                    }
                } finally {
                }
            }
        }
        return f150839b;
    }
}
