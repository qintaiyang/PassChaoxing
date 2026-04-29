package p598g6;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g6.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33257a implements InterfaceC33259c {

    /* renamed from: a */
    public final Map<C33258b<?>, Object> f127701a = new HashMap(3);

    @Override // p598g6.InterfaceC33259c
    /* renamed from: a */
    public void mo134985a() {
        this.f127701a.clear();
    }

    @Override // p598g6.InterfaceC33259c
    /* renamed from: b */
    public <T> T mo134986b(@NonNull C33258b<T> c33258b, @NonNull T t11) {
        T t12 = (T) this.f127701a.get(c33258b);
        return t12 != null ? t12 : t11;
    }

    @Override // p598g6.InterfaceC33259c
    /* renamed from: c */
    public <T> T mo134987c(@NonNull C33258b<T> c33258b) {
        return (T) this.f127701a.get(c33258b);
    }

    @Override // p598g6.InterfaceC33259c
    /* renamed from: d */
    public <T> void mo134988d(@NonNull C33258b<T> prop, @Nullable T value) {
        if (value == null) {
            this.f127701a.remove(prop);
        } else {
            this.f127701a.put(prop, value);
        }
    }

    @Override // p598g6.InterfaceC33259c
    /* renamed from: e */
    public <T> void mo134989e(@NonNull C33258b<T> prop) {
        this.f127701a.remove(prop);
    }

    /* renamed from: f */
    public void m134990f(C33257a props) {
        if (props == null || props.f127701a.isEmpty()) {
            return;
        }
        this.f127701a.putAll(props.f127701a);
    }
}
