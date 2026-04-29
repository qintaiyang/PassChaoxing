package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import kotlin.reflect.jvm.internal.impl.resolve.scopes.C36322d;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.resolve.scopes.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC36321c {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.scopes.c$a */
    public static final class a extends AbstractC36321c {

        /* renamed from: a */
        @NotNull
        public static final a f135709a = new a();

        /* renamed from: b */
        public static final int f135710b;

        static {
            C36322d.a aVar = C36322d.f135712c;
            f135710b = (~(aVar.m148287i() | aVar.m148282d())) & aVar.m148280b();
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36321c
        /* renamed from: a */
        public int mo148264a() {
            return f135710b;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.scopes.c$b */
    public static final class b extends AbstractC36321c {

        /* renamed from: a */
        @NotNull
        public static final b f135711a = new b();

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36321c
        /* renamed from: a */
        public int mo148264a() {
            return 0;
        }
    }

    /* renamed from: a */
    public abstract int mo148264a();

    public String toString() {
        return getClass().getSimpleName();
    }
}
