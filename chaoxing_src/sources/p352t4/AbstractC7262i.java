package p352t4;

import android.util.Pair;
import androidx.annotation.NonNull;
import okhttp3.Interceptor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t4.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC7262i implements InterfaceC7267n {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: t4.i$a */
    public class a extends AbstractC7261h {
        public a(int index) {
            super(index);
        }

        @Override // p352t4.AbstractC7261h
        @NonNull
        /* renamed from: c */
        public Pair<String, String>[] mo24375c() {
            return AbstractC7262i.this.mo21769b();
        }
    }

    @NonNull
    /* renamed from: b */
    public abstract Pair<String, String>[] mo21769b();

    @Override // p352t4.InterfaceC7267n
    @NonNull
    /* renamed from: a */
    public Interceptor mo24376a() {
        return new a(0);
    }
}
