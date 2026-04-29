package e40;

import a40.InterfaceC0081f;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.noties.markwon.C34216g;
import io.noties.markwon.InterfaceC34191a0;
import io.noties.markwon.InterfaceC34326x;
import io.noties.markwon.core.CoreProps;
import java.util.Arrays;
import java.util.Collection;
import org.commonmark.node.Heading;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e40.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C32715c extends AbstractC32720h {
    @Override // e40.AbstractC32720h, a40.AbstractC0088m
    @NonNull
    /* renamed from: b */
    public Collection<String> mo346b() {
        return Arrays.asList("h1", "h2", "h3", "h4", "h5", "h6");
    }

    @Override // e40.AbstractC32720h
    @Nullable
    /* renamed from: d */
    public Object mo133091d(@NonNull C34216g c34216g, @NonNull InterfaceC34326x interfaceC34326x, @NonNull InterfaceC0081f interfaceC0081f) throws NumberFormatException {
        int i11;
        InterfaceC34191a0 interfaceC34191a0Mo137761b = c34216g.m137607f().mo137761b(Heading.class);
        if (interfaceC34191a0Mo137761b == null) {
            return null;
        }
        try {
            i11 = Integer.parseInt(interfaceC0081f.name().substring(1));
        } catch (NumberFormatException e11) {
            e11.printStackTrace();
            i11 = 0;
        }
        if (i11 < 1 || i11 > 6) {
            return null;
        }
        CoreProps.f129595d.m137813h(interfaceC34326x, Integer.valueOf(i11));
        return interfaceC34191a0Mo137761b.mo137403a(c34216g, interfaceC34326x);
    }
}
