package p218g6;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g6.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5909a implements InterfaceC5911c {

    /* renamed from: a */
    public final Map<C5910b<?>, Object> f18524a = new HashMap(3);

    @Override // p218g6.InterfaceC5911c
    /* renamed from: a */
    public void mo19906a() {
        this.f18524a.clear();
    }

    @Override // p218g6.InterfaceC5911c
    /* renamed from: b */
    public <T> T mo19907b(@NonNull C5910b<T> c5910b, @NonNull T t9) {
        T t10 = (T) this.f18524a.get(c5910b);
        return t10 != null ? t10 : t9;
    }

    @Override // p218g6.InterfaceC5911c
    /* renamed from: c */
    public <T> T mo19908c(@NonNull C5910b<T> c5910b) {
        return (T) this.f18524a.get(c5910b);
    }

    @Override // p218g6.InterfaceC5911c
    /* renamed from: d */
    public <T> void mo19909d(@NonNull C5910b<T> prop, @Nullable T value) {
        if (value == null) {
            this.f18524a.remove(prop);
        } else {
            this.f18524a.put(prop, value);
        }
    }

    @Override // p218g6.InterfaceC5911c
    /* renamed from: e */
    public <T> void mo19910e(@NonNull C5910b<T> prop) {
        this.f18524a.remove(prop);
    }

    /* renamed from: f */
    public void m19911f(C5909a props) {
        if (props == null || props.f18524a.isEmpty()) {
            return;
        }
        this.f18524a.putAll(props.f18524a);
    }
}
