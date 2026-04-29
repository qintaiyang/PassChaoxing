package io.noties.markwon;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.noties.markwon.AbstractC34197e;
import io.noties.markwon.core.CoreProps;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import je.C35139a;
import org.commonmark.node.Node;
import org.commonmark.parser.Parser;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.noties.markwon.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C34217h extends AbstractC34197e {

    /* renamed from: a */
    public final TextView.BufferType f129719a;

    /* renamed from: b */
    public final Parser f129720b;

    /* renamed from: c */
    public final AbstractC34314n f129721c;

    /* renamed from: d */
    public final C34216g f129722d;

    /* renamed from: e */
    public final List<InterfaceC34296i> f129723e;

    /* renamed from: f */
    @Nullable
    public final AbstractC34197e.b f129724f;

    /* renamed from: g */
    public final boolean f129725g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.noties.markwon.h$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ TextView val$textView;

        public a(TextView textView) {
            this.val$textView = textView;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Iterator it = C34217h.this.f129723e.iterator();
            while (it.hasNext()) {
                ((InterfaceC34296i) it.next()).mo137400c(this.val$textView);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // io.noties.markwon.AbstractC34197e
    @NonNull
    /* renamed from: c */
    public C34216g mo137473c() {
        return this.f129722d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [io.noties.markwon.i, java.lang.Object] */
    @Override // io.noties.markwon.AbstractC34197e
    @Nullable
    /* renamed from: e */
    public <P extends InterfaceC34296i> P mo137474e(@NonNull Class<P> cls) {
        P p11 = null;
        for (InterfaceC34296i interfaceC34296i : this.f129723e) {
            if (cls.isAssignableFrom(interfaceC34296i.getClass())) {
                p11 = interfaceC34296i;
            }
        }
        return p11;
    }

    @Override // io.noties.markwon.AbstractC34197e
    @NonNull
    /* renamed from: f */
    public List<? extends InterfaceC34296i> mo137475f() {
        return Collections.unmodifiableList(this.f129723e);
    }

    @Override // io.noties.markwon.AbstractC34197e
    @NonNull
    /* renamed from: h */
    public Node mo137477h(@NonNull String str) {
        Iterator<InterfaceC34296i> it = this.f129723e.iterator();
        while (it.hasNext()) {
            str = it.next().mo137402j(str);
        }
        return this.f129720b.parse(str);
    }

    @Override // io.noties.markwon.AbstractC34197e
    @NonNull
    /* renamed from: i */
    public Spanned mo137478i(@NonNull Node node, C35139a c35139a) {
        Iterator<InterfaceC34296i> it = this.f129723e.iterator();
        while (it.hasNext()) {
            it.next().mo137399b(node);
        }
        InterfaceC34313m interfaceC34313mMo137784a = this.f129721c.mo137784a();
        interfaceC34313mMo137784a.mo137771d().mo137820c(CoreProps.f129599h, c35139a);
        node.accept(interfaceC34313mMo137784a);
        Iterator<InterfaceC34296i> it2 = this.f129723e.iterator();
        while (it2.hasNext()) {
            it2.next().mo290i(node, interfaceC34313mMo137784a);
        }
        SpannableStringBuilder spannableStringBuilderM137422q = interfaceC34313mMo137784a.builder().m137422q();
        interfaceC34313mMo137784a.clear();
        return spannableStringBuilderM137422q;
    }

    @Override // io.noties.markwon.AbstractC34197e
    /* renamed from: l */
    public void mo137481l(@NonNull TextView textView, @NonNull Spanned spanned) {
        Iterator<InterfaceC34296i> it = this.f129723e.iterator();
        while (it.hasNext()) {
            it.next().mo135772k(textView, spanned);
        }
        AbstractC34197e.b bVar = this.f129724f;
        if (bVar != null) {
            bVar.mo137488a(textView, spanned, this.f129719a, new a(textView));
            return;
        }
        textView.setText(spanned, this.f129719a);
        Iterator<InterfaceC34296i> it2 = this.f129723e.iterator();
        while (it2.hasNext()) {
            it2.next().mo137400c(textView);
        }
    }

    public C34217h(@NonNull TextView.BufferType bufferType, @Nullable AbstractC34197e.b bVar, @NonNull Parser parser, @NonNull AbstractC34314n abstractC34314n, @NonNull C34216g c34216g, @NonNull List<InterfaceC34296i> list, boolean z11) {
        this.f129719a = bufferType;
        this.f129724f = bVar;
        this.f129720b = parser;
        this.f129721c = abstractC34314n;
        this.f129722d = c34216g;
        this.f129723e = list;
        this.f129725g = z11;
    }

    @Override // io.noties.markwon.AbstractC34197e
    /* renamed from: g */
    public boolean mo137476g(@NonNull Class<? extends InterfaceC34296i> cls) {
        if (mo137474e(cls) != null) {
            return true;
        }
        return false;
    }

    @Override // io.noties.markwon.AbstractC34197e
    @NonNull
    /* renamed from: j */
    public <P extends InterfaceC34296i> P mo137479j(@NonNull Class<P> cls) {
        P p11 = (P) mo137474e(cls);
        if (p11 != null) {
            return p11;
        }
        throw new IllegalStateException(String.format(Locale.US, "Requested plugin `%s` is not registered with this Markwon instance", cls.getName()));
    }

    @Override // io.noties.markwon.AbstractC34197e
    /* renamed from: k */
    public void mo137480k(@NonNull TextView textView, @NonNull String str) {
        mo137481l(textView, mo137482m(str));
    }

    @Override // io.noties.markwon.AbstractC34197e
    @NonNull
    /* renamed from: m */
    public Spanned mo137482m(@NonNull String str) {
        Spanned spannedMo137478i = mo137478i(mo137477h(str), new C35139a());
        if (TextUtils.isEmpty(spannedMo137478i) && this.f129725g && !TextUtils.isEmpty(str)) {
            return new SpannableStringBuilder(str);
        }
        return spannedMo137478i;
    }
}
