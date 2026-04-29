package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36282f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC36116p {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.p$a */
    public interface a {
        /* renamed from: a */
        void mo146554a();

        /* renamed from: b */
        void mo146547b(@Nullable C36206f c36206f, @NotNull C36202b c36202b, @NotNull C36206f c36206f2);

        @Nullable
        /* renamed from: c */
        a mo146548c(@Nullable C36206f c36206f, @NotNull C36202b c36202b);

        /* renamed from: d */
        void mo146549d(@Nullable C36206f c36206f, @NotNull C36282f c36282f);

        /* renamed from: e */
        void mo146550e(@Nullable C36206f c36206f, @Nullable Object obj);

        @Nullable
        /* renamed from: f */
        b mo146551f(@Nullable C36206f c36206f);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.p$b */
    public interface b {
        /* renamed from: a */
        void mo146556a();

        /* renamed from: b */
        void mo146557b(@Nullable Object obj);

        @Nullable
        /* renamed from: c */
        a mo146558c(@NotNull C36202b c36202b);

        /* renamed from: d */
        void mo146559d(@NotNull C36202b c36202b, @NotNull C36206f c36206f);

        /* renamed from: e */
        void mo146560e(@NotNull C36282f c36282f);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.p$c */
    public interface c {
        /* renamed from: a */
        void mo146485a();

        @Nullable
        /* renamed from: c */
        a mo146486c(@NotNull C36202b c36202b, @NotNull InterfaceC35957t0 interfaceC35957t0);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.p$d */
    public interface d {
        @Nullable
        /* renamed from: a */
        e mo146482a(@NotNull C36206f c36206f, @NotNull String str);

        @Nullable
        /* renamed from: b */
        c mo146483b(@NotNull C36206f c36206f, @NotNull String str, @Nullable Object obj);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.p$e */
    public interface e extends c {
        @Nullable
        /* renamed from: b */
        a mo146484b(int i11, @NotNull C36202b c36202b, @NotNull InterfaceC35957t0 interfaceC35957t0);
    }

    /* renamed from: a */
    void mo132032a(@NotNull d dVar, @Nullable byte[] bArr);

    @NotNull
    /* renamed from: b */
    KotlinClassHeader mo132033b();

    @NotNull
    /* renamed from: c */
    C36202b mo132034c();

    /* renamed from: d */
    void mo132035d(@NotNull c cVar, @Nullable byte[] bArr);

    @NotNull
    String getLocation();
}
