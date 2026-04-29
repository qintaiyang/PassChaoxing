package je;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.noties.markwon.C34324v;
import io.noties.markwon.InterfaceC34326x;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: je.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C35139a implements InterfaceC34326x {

    /* renamed from: a */
    public final Map<C34324v<?>, Object> f132695a = new HashMap(3);

    @Override // io.noties.markwon.InterfaceC34326x
    /* renamed from: a */
    public void mo137818a() {
        this.f132695a.clear();
    }

    @Override // io.noties.markwon.InterfaceC34326x
    @NonNull
    /* renamed from: b */
    public <T> T mo137819b(@NonNull C34324v<T> c34324v, @NonNull T t11) {
        T t12 = (T) this.f132695a.get(c34324v);
        return t12 != null ? t12 : t11;
    }

    @Override // io.noties.markwon.InterfaceC34326x
    /* renamed from: c */
    public <T> void mo137820c(@NonNull C34324v<T> c34324v, @Nullable T t11) {
        if (t11 == null) {
            this.f132695a.remove(c34324v);
        } else {
            this.f132695a.put(c34324v, t11);
        }
    }

    @Override // io.noties.markwon.InterfaceC34326x
    @Nullable
    /* renamed from: d */
    public <T> T mo137821d(@NonNull C34324v<T> c34324v) {
        return (T) this.f132695a.get(c34324v);
    }

    @Override // io.noties.markwon.InterfaceC34326x
    /* renamed from: e */
    public <T> void mo137822e(@NonNull C34324v<T> c34324v) {
        this.f132695a.remove(c34324v);
    }
}
