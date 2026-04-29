package d60;

import g60.InterfaceC33260a;
import g60.InterfaceC33261b;
import h60.InterfaceC33573l;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35959u0;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.AbstractC35941n;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d60.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C32412l implements InterfaceC33261b {

    /* renamed from: a */
    @NotNull
    public static final C32412l f125419a = new C32412l();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: d60.l$a */
    public static final class a implements InterfaceC33260a {

        /* renamed from: b */
        @NotNull
        public final AbstractC35941n f125420b;

        public a(@NotNull AbstractC35941n javaElement) {
            C35645f0.m144276p(javaElement, "javaElement");
            this.f125420b = javaElement;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0
        @NotNull
        /* renamed from: b */
        public InterfaceC35959u0 mo132017b() {
            InterfaceC35959u0 NO_SOURCE_FILE = InterfaceC35959u0.f134544a;
            C35645f0.m144275o(NO_SOURCE_FILE, "NO_SOURCE_FILE");
            return NO_SOURCE_FILE;
        }

        @Override // g60.InterfaceC33260a
        @NotNull
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public AbstractC35941n mo132052c() {
            return this.f125420b;
        }

        @NotNull
        public String toString() {
            return a.class.getName() + ": " + mo132052c();
        }
    }

    @Override // g60.InterfaceC33261b
    @NotNull
    /* renamed from: a */
    public InterfaceC33260a mo132051a(@NotNull InterfaceC33573l javaElement) {
        C35645f0.m144276p(javaElement, "javaElement");
        return new a((AbstractC35941n) javaElement);
    }
}
