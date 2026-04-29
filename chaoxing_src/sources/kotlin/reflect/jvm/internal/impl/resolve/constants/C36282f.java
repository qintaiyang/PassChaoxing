package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nClassLiteralValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClassLiteralValue.kt\norg/jetbrains/kotlin/resolve/constants/ClassLiteralValue\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,17:1\n1#2:18\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.resolve.constants.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36282f {

    /* renamed from: a */
    @NotNull
    public final C36202b f135651a;

    /* renamed from: b */
    public final int f135652b;

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C36282f)) {
            return false;
        }
        C36282f c36282f = (C36282f) obj;
        return C35645f0.m144267g(this.f135651a, c36282f.f135651a) && this.f135652b == c36282f.f135652b;
    }

    public C36282f(@NotNull C36202b classId, int i11) {
        C35645f0.m144276p(classId, "classId");
        this.f135651a = classId;
        this.f135652b = i11;
    }

    @NotNull
    /* renamed from: a */
    public final C36202b m148045a() {
        return this.f135651a;
    }

    /* renamed from: b */
    public final int m148046b() {
        return this.f135652b;
    }

    /* renamed from: c */
    public final int m148047c() {
        return this.f135652b;
    }

    @NotNull
    /* renamed from: d */
    public final C36202b m148048d() {
        return this.f135651a;
    }

    public int hashCode() {
        return (this.f135651a.hashCode() * 31) + this.f135652b;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        int i11 = this.f135652b;
        for (int i12 = 0; i12 < i11; i12++) {
            sb2.append("kotlin/Array<");
        }
        sb2.append(this.f135651a);
        int i13 = this.f135652b;
        for (int i14 = 0; i14 < i13; i14++) {
            sb2.append(">");
        }
        String string = sb2.toString();
        C35645f0.m144275o(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
