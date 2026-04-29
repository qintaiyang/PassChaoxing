package io.noties.markwon;

import android.content.Context;
import android.widget.TextView;
import androidx.annotation.NonNull;
import io.noties.markwon.AbstractC34197e;
import io.noties.markwon.C34216g;
import io.noties.markwon.C34312l;
import io.noties.markwon.C34315o;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.commonmark.parser.Parser;
import w30.C41116a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.noties.markwon.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C34215f implements AbstractC34197e.a {

    /* renamed from: a */
    public final Context f129700a;

    /* renamed from: d */
    public AbstractC34197e.b f129703d;

    /* renamed from: b */
    public final List<InterfaceC34296i> f129701b = new ArrayList(3);

    /* renamed from: c */
    public TextView.BufferType f129702c = TextView.BufferType.SPANNABLE;

    /* renamed from: e */
    public boolean f129704e = true;

    @NonNull
    /* renamed from: f */
    public static List<InterfaceC34296i> m137601f(@NonNull List<InterfaceC34296i> list) {
        return new C34325w(list).m137817f();
    }

    @Override // io.noties.markwon.AbstractC34197e.a
    @NonNull
    /* renamed from: a */
    public AbstractC34197e.a mo137483a(@NonNull InterfaceC34296i interfaceC34296i) {
        this.f129701b.add(interfaceC34296i);
        return this;
    }

    @Override // io.noties.markwon.AbstractC34197e.a
    @NonNull
    public AbstractC34197e build() {
        if (this.f129701b.isEmpty()) {
            throw new IllegalStateException("No plugins were added to this builder. Use #usePlugin method to add them");
        }
        List<InterfaceC34296i> listM137601f = m137601f(this.f129701b);
        Parser.Builder builder = new Parser.Builder();
        C41116a.a aVarM166218k = C41116a.m166218k(this.f129700a);
        C34216g.b bVar = new C34216g.b();
        C34315o.a aVar = new C34315o.a();
        C34312l.a aVar2 = new C34312l.a();
        for (InterfaceC34296i interfaceC34296i : listM137601f) {
            interfaceC34296i.mo134977f(builder);
            interfaceC34296i.mo135046h(aVarM166218k);
            interfaceC34296i.mo289g(bVar);
            interfaceC34296i.mo288d(aVar);
            interfaceC34296i.mo137401e(aVar2);
        }
        C34216g c34216gM137618i = bVar.m137618i(aVarM166218k.m166259A(), aVar2.build());
        return new C34217h(this.f129702c, this.f129703d, builder.build(), AbstractC34314n.m137783b(aVar, c34216gM137618i), c34216gM137618i, Collections.unmodifiableList(listM137601f), this.f129704e);
    }

    @Override // io.noties.markwon.AbstractC34197e.a
    @NonNull
    /* renamed from: c */
    public AbstractC34197e.a mo137485c(@NonNull TextView.BufferType bufferType) {
        this.f129702c = bufferType;
        return this;
    }

    @Override // io.noties.markwon.AbstractC34197e.a
    @NonNull
    /* renamed from: d */
    public AbstractC34197e.a mo137486d(@NonNull AbstractC34197e.b bVar) {
        this.f129703d = bVar;
        return this;
    }

    @Override // io.noties.markwon.AbstractC34197e.a
    @NonNull
    /* renamed from: e */
    public AbstractC34197e.a mo137487e(boolean z11) {
        this.f129704e = z11;
        return this;
    }

    public C34215f(@NonNull Context context) {
        this.f129700a = context;
    }

    @Override // io.noties.markwon.AbstractC34197e.a
    @NonNull
    /* renamed from: b */
    public AbstractC34197e.a mo137484b(@NonNull Iterable<? extends InterfaceC34296i> iterable) {
        for (InterfaceC34296i interfaceC34296i : iterable) {
            interfaceC34296i.getClass();
            this.f129701b.add(interfaceC34296i);
        }
        return this;
    }
}
