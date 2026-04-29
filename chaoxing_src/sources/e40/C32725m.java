package e40;

import a40.AbstractC0085j;
import a40.AbstractC0088m;
import a40.InterfaceC0081f;
import android.text.style.UnderlineSpan;
import androidx.annotation.NonNull;
import com.umeng.analytics.pro.C30777bt;
import io.noties.markwon.C34193b0;
import io.noties.markwon.InterfaceC34313m;
import java.util.Arrays;
import java.util.Collection;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e40.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C32725m extends AbstractC0088m {
    @Override // a40.AbstractC0088m
    @NonNull
    /* renamed from: b */
    public Collection<String> mo346b() {
        return Arrays.asList(C30777bt.f117964aN, "ins");
    }

    @Override // a40.AbstractC0088m
    /* renamed from: a */
    public void mo345a(@NonNull InterfaceC34313m interfaceC34313m, @NonNull AbstractC0085j abstractC0085j, @NonNull InterfaceC0081f interfaceC0081f) {
        if (interfaceC0081f.mo304g()) {
            AbstractC0088m.m344c(interfaceC34313m, abstractC0085j, interfaceC0081f.mo301a());
        }
        C34193b0.m137407o(interfaceC34313m.builder(), new UnderlineSpan(), interfaceC0081f.start(), interfaceC0081f.end());
    }
}
