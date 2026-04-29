package p678j9;

import android.util.Pair;
import androidx.annotation.NonNull;
import okhttp3.Interceptor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j9.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class AbstractC35099j implements InterfaceC35104o {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: j9.j$a */
    public class a extends AbstractC35098i {
        public a(int i11) {
            super(i11);
        }

        @Override // p678j9.AbstractC35098i
        @NonNull
        /* renamed from: c */
        public Pair<String, String>[] mo139259c() {
            return AbstractC35099j.this.mo132530b();
        }
    }

    @NonNull
    /* renamed from: b */
    public abstract Pair<String, String>[] mo132530b();

    @Override // p678j9.InterfaceC35104o
    @NonNull
    /* renamed from: a */
    public Interceptor mo133492a() {
        return new a(0);
    }
}
