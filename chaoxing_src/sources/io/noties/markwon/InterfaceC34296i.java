package io.noties.markwon;

import android.text.Spanned;
import android.widget.TextView;
import androidx.annotation.NonNull;
import io.noties.markwon.C34216g;
import io.noties.markwon.InterfaceC34311k;
import io.noties.markwon.InterfaceC34313m;
import org.commonmark.node.Node;
import org.commonmark.parser.Parser;
import w30.C41116a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.noties.markwon.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public interface InterfaceC34296i {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.i$a */
    public interface a<P extends InterfaceC34296i> {
        /* renamed from: a */
        void m137715a(@NonNull P p11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.i$b */
    public interface b {
        @NonNull
        /* renamed from: a */
        <P extends InterfaceC34296i> P mo137716a(@NonNull Class<P> cls);

        /* renamed from: b */
        <P extends InterfaceC34296i> void mo137717b(@NonNull Class<P> cls, @NonNull a<? super P> aVar);
    }

    /* renamed from: a */
    void mo135771a(@NonNull b bVar);

    /* renamed from: b */
    void mo137399b(@NonNull Node node);

    /* renamed from: c */
    void mo137400c(@NonNull TextView textView);

    /* renamed from: d */
    void mo288d(@NonNull InterfaceC34313m.b bVar);

    /* renamed from: e */
    void mo137401e(@NonNull InterfaceC34311k.a aVar);

    /* renamed from: f */
    void mo134977f(@NonNull Parser.Builder builder);

    /* renamed from: g */
    void mo289g(@NonNull C34216g.b bVar);

    /* renamed from: h */
    void mo135046h(@NonNull C41116a.a aVar);

    /* renamed from: i */
    void mo290i(@NonNull Node node, @NonNull InterfaceC34313m interfaceC34313m);

    @NonNull
    /* renamed from: j */
    String mo137402j(@NonNull String str);

    /* renamed from: k */
    void mo135772k(@NonNull TextView textView, @NonNull Spanned spanned);
}
