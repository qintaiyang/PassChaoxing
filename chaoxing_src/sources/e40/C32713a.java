package e40;

import a40.AbstractC0085j;
import a40.AbstractC0088m;
import a40.InterfaceC0081f;
import androidx.annotation.NonNull;
import io.noties.markwon.C34193b0;
import io.noties.markwon.C34216g;
import io.noties.markwon.InterfaceC34191a0;
import io.noties.markwon.InterfaceC34313m;
import java.util.Collection;
import java.util.Collections;
import org.commonmark.node.BlockQuote;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e40.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C32713a extends AbstractC0088m {
    @Override // a40.AbstractC0088m
    @NonNull
    /* renamed from: b */
    public Collection<String> mo346b() {
        return Collections.singleton("blockquote");
    }

    @Override // a40.AbstractC0088m
    /* renamed from: a */
    public void mo345a(@NonNull InterfaceC34313m interfaceC34313m, @NonNull AbstractC0085j abstractC0085j, @NonNull InterfaceC0081f interfaceC0081f) {
        if (interfaceC0081f.mo304g()) {
            AbstractC0088m.m344c(interfaceC34313m, abstractC0085j, interfaceC0081f.mo301a());
        }
        C34216g c34216gMo137774g = interfaceC34313m.mo137774g();
        InterfaceC34191a0 interfaceC34191a0Mo137761b = c34216gMo137774g.m137607f().mo137761b(BlockQuote.class);
        if (interfaceC34191a0Mo137761b != null) {
            C34193b0.m137407o(interfaceC34313m.builder(), interfaceC34191a0Mo137761b.mo137403a(c34216gMo137774g, interfaceC34313m.mo137771d()), interfaceC0081f.start(), interfaceC0081f.end());
        }
    }
}
