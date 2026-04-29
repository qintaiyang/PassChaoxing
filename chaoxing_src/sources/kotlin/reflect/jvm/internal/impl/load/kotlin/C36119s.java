package kotlin.reflect.jvm.internal.impl.load.kotlin;

import k60.InterfaceC35272c;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import m60.AbstractC37673d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38930o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36119s {

    /* renamed from: b */
    @NotNull
    public static final a f135049b = new a(null);

    /* renamed from: a */
    @NotNull
    public final String f135050a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.s$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        @InterfaceC38930o
        @NotNull
        /* renamed from: a */
        public final C36119s m146664a(@NotNull String name, @NotNull String desc) {
            C35645f0.m144276p(name, "name");
            C35645f0.m144276p(desc, "desc");
            return new C36119s(name + '#' + desc, null);
        }

        @InterfaceC38930o
        @NotNull
        /* renamed from: b */
        public final C36119s m146665b(@NotNull AbstractC37673d signature) {
            C35645f0.m144276p(signature, "signature");
            if (signature instanceof AbstractC37673d.b) {
                return m146667d(signature.mo154764c(), signature.mo154763b());
            }
            if (signature instanceof AbstractC37673d.a) {
                return m146664a(signature.mo154764c(), signature.mo154763b());
            }
            throw new NoWhenBranchMatchedException();
        }

        @InterfaceC38930o
        @NotNull
        /* renamed from: c */
        public final C36119s m146666c(@NotNull InterfaceC35272c nameResolver, @NotNull JvmProtoBuf.JvmMethodSignature signature) {
            C35645f0.m144276p(nameResolver, "nameResolver");
            C35645f0.m144276p(signature, "signature");
            return m146667d(nameResolver.getString(signature.getName()), nameResolver.getString(signature.getDesc()));
        }

        @InterfaceC38930o
        @NotNull
        /* renamed from: d */
        public final C36119s m146667d(@NotNull String name, @NotNull String desc) {
            C35645f0.m144276p(name, "name");
            C35645f0.m144276p(desc, "desc");
            return new C36119s(name + desc, null);
        }

        @InterfaceC38930o
        @NotNull
        /* renamed from: e */
        public final C36119s m146668e(@NotNull C36119s signature, int i11) {
            C35645f0.m144276p(signature, "signature");
            return new C36119s(signature.m146663a() + '@' + i11, null);
        }
    }

    public /* synthetic */ C36119s(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C36119s) && C35645f0.m144267g(this.f135050a, ((C36119s) obj).f135050a);
    }

    public C36119s(String str) {
        this.f135050a = str;
    }

    @NotNull
    /* renamed from: a */
    public final String m146663a() {
        return this.f135050a;
    }

    public int hashCode() {
        return this.f135050a.hashCode();
    }

    @NotNull
    public String toString() {
        return "MemberSignature(signature=" + this.f135050a + ')';
    }
}
