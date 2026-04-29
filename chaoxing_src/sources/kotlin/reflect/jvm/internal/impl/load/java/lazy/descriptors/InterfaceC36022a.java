package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import h60.InterfaceC33575n;
import h60.InterfaceC33579r;
import h60.InterfaceC33584w;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.collections.C35381h0;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC36022a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.a$a */
    public static final class a implements InterfaceC36022a {

        /* renamed from: a */
        @NotNull
        public static final a f134797a = new a();

        @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.InterfaceC36022a
        @Nullable
        /* renamed from: c */
        public InterfaceC33575n mo146086c(@NotNull C36206f name) {
            C35645f0.m144276p(name, "name");
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.InterfaceC36022a
        @Nullable
        /* renamed from: f */
        public InterfaceC33584w mo146089f(@NotNull C36206f name) {
            C35645f0.m144276p(name, "name");
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.InterfaceC36022a
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public List<InterfaceC33579r> mo146088e(@NotNull C36206f name) {
            C35645f0.m144276p(name, "name");
            return C35381h0.m142535J();
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.InterfaceC36022a
        @NotNull
        /* renamed from: a */
        public Set<C36206f> mo146084a() {
            return C35424v1.m143436k();
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.InterfaceC36022a
        @NotNull
        /* renamed from: b */
        public Set<C36206f> mo146085b() {
            return C35424v1.m143436k();
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.InterfaceC36022a
        @NotNull
        /* renamed from: d */
        public Set<C36206f> mo146087d() {
            return C35424v1.m143436k();
        }
    }

    @NotNull
    /* renamed from: a */
    Set<C36206f> mo146084a();

    @NotNull
    /* renamed from: b */
    Set<C36206f> mo146085b();

    @Nullable
    /* renamed from: c */
    InterfaceC33575n mo146086c(@NotNull C36206f c36206f);

    @NotNull
    /* renamed from: d */
    Set<C36206f> mo146087d();

    @NotNull
    /* renamed from: e */
    Collection<InterfaceC33579r> mo146088e(@NotNull C36206f c36206f);

    @Nullable
    /* renamed from: f */
    InterfaceC33584w mo146089f(@NotNull C36206f c36206f);
}
