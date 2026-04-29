package e40;

import a40.AbstractC0085j;
import a40.AbstractC0088m;
import a40.InterfaceC0081f;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.noties.markwon.C34193b0;
import io.noties.markwon.C34216g;
import io.noties.markwon.InterfaceC34313m;
import io.noties.markwon.InterfaceC34326x;
import java.util.Collection;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e40.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC32720h extends AbstractC0088m {
    @Override // a40.AbstractC0088m
    @NonNull
    /* renamed from: b */
    public abstract Collection<String> mo346b();

    @Nullable
    /* renamed from: d */
    public abstract Object mo133091d(@NonNull C34216g c34216g, @NonNull InterfaceC34326x interfaceC34326x, @NonNull InterfaceC0081f interfaceC0081f);

    @Override // a40.AbstractC0088m
    /* renamed from: a */
    public void mo345a(@NonNull InterfaceC34313m interfaceC34313m, @NonNull AbstractC0085j abstractC0085j, @NonNull InterfaceC0081f interfaceC0081f) {
        if (interfaceC0081f.mo304g()) {
            AbstractC0088m.m344c(interfaceC34313m, abstractC0085j, interfaceC0081f.mo301a());
        }
        Object objMo133091d = mo133091d(interfaceC34313m.mo137774g(), interfaceC34313m.mo137771d(), interfaceC0081f);
        if (objMo133091d != null) {
            C34193b0.m137407o(interfaceC34313m.builder(), objMo133091d, interfaceC0081f.start(), interfaceC0081f.end());
        }
    }
}
