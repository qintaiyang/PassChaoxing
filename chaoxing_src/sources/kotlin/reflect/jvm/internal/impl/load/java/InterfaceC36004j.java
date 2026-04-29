package kotlin.reflect.jvm.internal.impl.load.java;

import h60.InterfaceC33568g;
import h60.InterfaceC33582u;
import java.util.Arrays;
import java.util.Set;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC36004j {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.j$a */
    public static final class a {

        /* renamed from: a */
        @NotNull
        public final C36202b f134650a;

        /* renamed from: b */
        @Nullable
        public final byte[] f134651b;

        /* renamed from: c */
        @Nullable
        public final InterfaceC33568g f134652c;

        public a(@NotNull C36202b classId, @Nullable byte[] bArr, @Nullable InterfaceC33568g interfaceC33568g) {
            C35645f0.m144276p(classId, "classId");
            this.f134650a = classId;
            this.f134651b = bArr;
            this.f134652c = interfaceC33568g;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C35645f0.m144267g(this.f134650a, aVar.f134650a) && C35645f0.m144267g(this.f134651b, aVar.f134651b) && C35645f0.m144267g(this.f134652c, aVar.f134652c);
        }

        @NotNull
        /* renamed from: a */
        public final C36202b m146021a() {
            return this.f134650a;
        }

        public int hashCode() {
            int iHashCode = this.f134650a.hashCode() * 31;
            byte[] bArr = this.f134651b;
            int iHashCode2 = (iHashCode + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
            InterfaceC33568g interfaceC33568g = this.f134652c;
            return iHashCode2 + (interfaceC33568g != null ? interfaceC33568g.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Request(classId=" + this.f134650a + ", previouslyFoundClassFileContent=" + Arrays.toString(this.f134651b) + ", outerClass=" + this.f134652c + ')';
        }

        public /* synthetic */ a(C36202b c36202b, byte[] bArr, InterfaceC33568g interfaceC33568g, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(c36202b, (i11 & 2) != 0 ? null : bArr, (i11 & 4) != 0 ? null : interfaceC33568g);
        }
    }

    @Nullable
    /* renamed from: a */
    Set<String> mo132028a(@NotNull C36203c c36203c);

    @Nullable
    /* renamed from: b */
    InterfaceC33568g mo132029b(@NotNull a aVar);

    @Nullable
    /* renamed from: c */
    InterfaceC33582u mo132030c(@NotNull C36203c c36203c, boolean z11);
}
