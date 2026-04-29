package p956t4;

import android.util.Pair;
import androidx.annotation.NonNull;
import okhttp3.Interceptor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t4.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC40166i implements InterfaceC40171n {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: t4.i$a */
    public class a extends AbstractC40165h {
        public a(int index) {
            super(index);
        }

        @Override // p956t4.AbstractC40165h
        @NonNull
        /* renamed from: c */
        public Pair<String, String>[] mo163275c() {
            return AbstractC40166i.this.mo158888b();
        }
    }

    @NonNull
    /* renamed from: b */
    public abstract Pair<String, String>[] mo158888b();

    @Override // p956t4.InterfaceC40171n
    @NonNull
    /* renamed from: a */
    public Interceptor mo163276a() {
        return new a(0);
    }
}
