package io.noties.markwon;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.noties.markwon.InterfaceC34296i;
import io.noties.markwon.core.C34195a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.noties.markwon.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C34325w implements InterfaceC34296i.b {

    /* renamed from: a */
    public final List<InterfaceC34296i> f129840a;

    /* renamed from: b */
    public final List<InterfaceC34296i> f129841b;

    /* renamed from: c */
    public final Set<InterfaceC34296i> f129842c = new HashSet(3);

    /* renamed from: c */
    public final void m137815c(@NonNull InterfaceC34296i interfaceC34296i) {
        if (this.f129841b.contains(interfaceC34296i)) {
            return;
        }
        if (this.f129842c.contains(interfaceC34296i)) {
            throw new IllegalStateException("Cyclic dependency chain found: " + this.f129842c);
        }
        this.f129842c.add(interfaceC34296i);
        interfaceC34296i.mo135771a(this);
        this.f129842c.remove(interfaceC34296i);
        if (this.f129841b.contains(interfaceC34296i)) {
            return;
        }
        if (C34195a.class.isAssignableFrom(interfaceC34296i.getClass())) {
            this.f129841b.add(0, interfaceC34296i);
        } else {
            this.f129841b.add(interfaceC34296i);
        }
    }

    @NonNull
    /* renamed from: e */
    public final <P extends InterfaceC34296i> P m137816e(@NonNull Class<P> cls) {
        P p11 = (P) m137814d(this.f129841b, cls);
        if (p11 != null) {
            return p11;
        }
        P p12 = (P) m137814d(this.f129840a, cls);
        if (p12 != null) {
            m137815c(p12);
            return p12;
        }
        throw new IllegalStateException("Requested plugin is not added: " + cls.getName() + ", plugins: " + this.f129840a);
    }

    @NonNull
    /* renamed from: f */
    public List<InterfaceC34296i> m137817f() {
        Iterator<InterfaceC34296i> it = this.f129840a.iterator();
        while (it.hasNext()) {
            m137815c(it.next());
        }
        return this.f129841b;
    }

    public C34325w(@NonNull List<InterfaceC34296i> list) {
        this.f129840a = list;
        this.f129841b = new ArrayList(list.size());
    }

    @Nullable
    /* renamed from: d */
    public static <P extends InterfaceC34296i> P m137814d(@NonNull List<InterfaceC34296i> list, @NonNull Class<P> cls) {
        Iterator<InterfaceC34296i> it = list.iterator();
        while (it.hasNext()) {
            P p11 = (P) it.next();
            if (cls.isAssignableFrom(p11.getClass())) {
                return p11;
            }
        }
        return null;
    }

    @Override // io.noties.markwon.InterfaceC34296i.b
    @NonNull
    /* renamed from: a */
    public <P extends InterfaceC34296i> P mo137716a(@NonNull Class<P> cls) {
        return (P) m137816e(cls);
    }

    @Override // io.noties.markwon.InterfaceC34296i.b
    /* renamed from: b */
    public <P extends InterfaceC34296i> void mo137717b(@NonNull Class<P> cls, @NonNull InterfaceC34296i.a<? super P> aVar) {
        aVar.m137715a(m137816e(cls));
    }
}
