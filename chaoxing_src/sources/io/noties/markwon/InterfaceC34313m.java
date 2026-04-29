package io.noties.markwon;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import org.commonmark.node.Node;
import org.commonmark.node.Visitor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.noties.markwon.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public interface InterfaceC34313m extends Visitor {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.m$a */
    public interface a {
        /* renamed from: a */
        void mo137404a(@NonNull InterfaceC34313m interfaceC34313m, @NonNull Node node);

        /* renamed from: b */
        void mo137405b(@NonNull InterfaceC34313m interfaceC34313m, @NonNull Node node);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.m$b */
    public interface b {
        @NonNull
        /* renamed from: a */
        <N extends Node> b mo137780a(@NonNull Class<N> cls, @Nullable c<? super N> cVar);

        @NonNull
        /* renamed from: b */
        InterfaceC34313m mo137781b(@NonNull C34216g c34216g, @NonNull InterfaceC34326x interfaceC34326x);

        @NonNull
        /* renamed from: c */
        b mo137782c(@NonNull a aVar);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.m$c */
    public interface c<N extends Node> {
        /* renamed from: a */
        void mo297a(@NonNull InterfaceC34313m interfaceC34313m, @NonNull N n11);
    }

    /* renamed from: a */
    void mo137768a(int i11, @Nullable Object obj);

    /* renamed from: b */
    <N extends Node> void mo137769b(@NonNull Class<N> cls, int i11);

    @NonNull
    C34193b0 builder();

    /* renamed from: c */
    void mo137770c(@NonNull Node node);

    void clear();

    @NonNull
    /* renamed from: d */
    InterfaceC34326x mo137771d();

    /* renamed from: e */
    <N extends Node> void mo137772e(@NonNull N n11, int i11);

    /* renamed from: f */
    <N extends Node> void mo137773f(@NonNull Class<N> cls, int i11);

    @NonNull
    /* renamed from: g */
    C34216g mo137774g();

    /* renamed from: h */
    void mo137775h();

    /* renamed from: i */
    <N extends Node> void mo137776i(@NonNull N n11, int i11);

    /* renamed from: j */
    boolean mo137777j(@NonNull Node node);

    /* renamed from: k */
    void mo137778k(@NonNull Node node);

    /* renamed from: l */
    void mo137779l();

    int length();

    void visitChildren(@NonNull Node node);
}
