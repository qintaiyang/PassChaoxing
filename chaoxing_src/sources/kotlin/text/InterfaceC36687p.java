package kotlin.text;

import j50.InterfaceC35063f;
import java.util.List;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y50.C41568l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.text.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC36687p {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.text.p$a */
    public static final class a {
        @NotNull
        /* renamed from: a */
        public static b m150273a(@NotNull InterfaceC36687p interfaceC36687p) {
            return new b(interfaceC36687p);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.text.p$b */
    public static final class b {

        /* renamed from: a */
        @NotNull
        public final InterfaceC36687p f136519a;

        public b(@NotNull InterfaceC36687p match) {
            C35645f0.m144276p(match, "match");
            this.f136519a = match;
        }

        @NotNull
        /* renamed from: k */
        public final InterfaceC36687p m150284k() {
            return this.f136519a;
        }

        @NotNull
        /* renamed from: l */
        public final List<String> m150285l() {
            return this.f136519a.mo150272c().subList(1, this.f136519a.mo150272c().size());
        }

        @InterfaceC35063f
        /* renamed from: a */
        public final String m150274a() {
            return m150284k().mo150272c().get(1);
        }

        @InterfaceC35063f
        /* renamed from: b */
        public final String m150275b() {
            return m150284k().mo150272c().get(10);
        }

        @InterfaceC35063f
        /* renamed from: c */
        public final String m150276c() {
            return m150284k().mo150272c().get(2);
        }

        @InterfaceC35063f
        /* renamed from: d */
        public final String m150277d() {
            return m150284k().mo150272c().get(3);
        }

        @InterfaceC35063f
        /* renamed from: e */
        public final String m150278e() {
            return m150284k().mo150272c().get(4);
        }

        @InterfaceC35063f
        /* renamed from: f */
        public final String m150279f() {
            return m150284k().mo150272c().get(5);
        }

        @InterfaceC35063f
        /* renamed from: g */
        public final String m150280g() {
            return m150284k().mo150272c().get(6);
        }

        @InterfaceC35063f
        /* renamed from: h */
        public final String m150281h() {
            return m150284k().mo150272c().get(7);
        }

        @InterfaceC35063f
        /* renamed from: i */
        public final String m150282i() {
            return m150284k().mo150272c().get(8);
        }

        @InterfaceC35063f
        /* renamed from: j */
        public final String m150283j() {
            return m150284k().mo150272c().get(9);
        }
    }

    @NotNull
    /* renamed from: a */
    b mo150270a();

    @NotNull
    /* renamed from: b */
    InterfaceC36683n mo150271b();

    @NotNull
    /* renamed from: c */
    List<String> mo150272c();

    @NotNull
    C41568l getRange();

    @NotNull
    String getValue();

    @Nullable
    InterfaceC36687p next();
}
