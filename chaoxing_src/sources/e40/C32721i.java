package e40;

import a40.AbstractC0085j;
import a40.AbstractC0088m;
import a40.InterfaceC0081f;
import android.text.style.StrikethroughSpan;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.noties.markwon.C34193b0;
import io.noties.markwon.C34216g;
import io.noties.markwon.InterfaceC34191a0;
import io.noties.markwon.InterfaceC34313m;
import java.util.Arrays;
import java.util.Collection;
import org.commonmark.ext.gfm.strikethrough.Strikethrough;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e40.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C32721i extends AbstractC0088m {

    /* renamed from: a */
    public static final boolean f126301a = true;

    @Override // a40.AbstractC0088m
    @NonNull
    /* renamed from: b */
    public Collection<String> mo346b() {
        return Arrays.asList("s", "del");
    }

    @Nullable
    /* renamed from: d */
    public static Object m133096d(@NonNull InterfaceC34313m interfaceC34313m) {
        C34216g c34216gMo137774g = interfaceC34313m.mo137774g();
        InterfaceC34191a0 interfaceC34191a0Mo137761b = c34216gMo137774g.m137607f().mo137761b(Strikethrough.class);
        if (interfaceC34191a0Mo137761b == null) {
            return null;
        }
        return interfaceC34191a0Mo137761b.mo137403a(c34216gMo137774g, interfaceC34313m.mo137771d());
    }

    @Override // a40.AbstractC0088m
    /* renamed from: a */
    public void mo345a(@NonNull InterfaceC34313m interfaceC34313m, @NonNull AbstractC0085j abstractC0085j, @NonNull InterfaceC0081f interfaceC0081f) {
        Object strikethroughSpan;
        if (interfaceC0081f.mo304g()) {
            AbstractC0088m.m344c(interfaceC34313m, abstractC0085j, interfaceC0081f.mo301a());
        }
        C34193b0 c34193b0Builder = interfaceC34313m.builder();
        if (f126301a) {
            strikethroughSpan = m133096d(interfaceC34313m);
        } else {
            strikethroughSpan = new StrikethroughSpan();
        }
        C34193b0.m137407o(c34193b0Builder, strikethroughSpan, interfaceC0081f.start(), interfaceC0081f.end());
    }
}
