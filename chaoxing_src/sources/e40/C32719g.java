package e40;

import a40.AbstractC0085j;
import a40.AbstractC0088m;
import a40.InterfaceC0081f;
import androidx.annotation.NonNull;
import io.noties.markwon.C34193b0;
import io.noties.markwon.C34216g;
import io.noties.markwon.InterfaceC34191a0;
import io.noties.markwon.InterfaceC34313m;
import io.noties.markwon.InterfaceC34326x;
import io.noties.markwon.core.CoreProps;
import java.util.Arrays;
import java.util.Collection;
import org.commonmark.node.ListItem;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e40.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C32719g extends AbstractC0088m {
    /* renamed from: d */
    public static int m133095d(@NonNull InterfaceC0081f.a aVar) {
        int i11 = 0;
        while (true) {
            aVar = aVar.mo306e();
            if (aVar == null) {
                return i11;
            }
            if ("ul".equals(aVar.name()) || "ol".equals(aVar.name())) {
                i11++;
            }
        }
    }

    @Override // a40.AbstractC0088m
    @NonNull
    /* renamed from: b */
    public Collection<String> mo346b() {
        return Arrays.asList("ol", "ul");
    }

    @Override // a40.AbstractC0088m
    /* renamed from: a */
    public void mo345a(@NonNull InterfaceC34313m interfaceC34313m, @NonNull AbstractC0085j abstractC0085j, @NonNull InterfaceC0081f interfaceC0081f) {
        if (interfaceC0081f.mo304g()) {
            InterfaceC0081f.a aVarMo301a = interfaceC0081f.mo301a();
            boolean zEquals = "ol".equals(aVarMo301a.name());
            boolean zEquals2 = "ul".equals(aVarMo301a.name());
            if (zEquals || zEquals2) {
                C34216g c34216gMo137774g = interfaceC34313m.mo137774g();
                InterfaceC34326x interfaceC34326xMo137771d = interfaceC34313m.mo137771d();
                InterfaceC34191a0 interfaceC34191a0Mo137761b = c34216gMo137774g.m137607f().mo137761b(ListItem.class);
                int iM133095d = m133095d(aVarMo301a);
                int i11 = 1;
                for (InterfaceC0081f.a aVar : aVarMo301a.mo305b()) {
                    AbstractC0088m.m344c(interfaceC34313m, abstractC0085j, aVar);
                    if (interfaceC34191a0Mo137761b != null && "li".equals(aVar.name())) {
                        if (zEquals) {
                            CoreProps.f129592a.m137813h(interfaceC34326xMo137771d, CoreProps.ListItemType.ORDERED);
                            CoreProps.f129594c.m137813h(interfaceC34326xMo137771d, Integer.valueOf(i11));
                            i11++;
                        } else {
                            CoreProps.f129592a.m137813h(interfaceC34326xMo137771d, CoreProps.ListItemType.BULLET);
                            CoreProps.f129593b.m137813h(interfaceC34326xMo137771d, Integer.valueOf(iM133095d));
                        }
                        C34193b0.m137407o(interfaceC34313m.builder(), interfaceC34191a0Mo137761b.mo137403a(c34216gMo137774g, interfaceC34326xMo137771d), aVar.start(), aVar.end());
                    }
                }
            }
        }
    }
}
