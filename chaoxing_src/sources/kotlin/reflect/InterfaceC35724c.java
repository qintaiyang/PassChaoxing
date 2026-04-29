package kotlin.reflect;

import j50.InterfaceC35064g;
import java.util.List;
import java.util.Map;
import kotlin.InterfaceC35332b1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC35724c<R> extends InterfaceC35723b {
    R call(@NotNull Object... objArr);

    R callBy(@NotNull Map<KParameter, ? extends Object> map);

    @NotNull
    String getName();

    @NotNull
    List<KParameter> getParameters();

    @NotNull
    InterfaceC36578r getReturnType();

    @NotNull
    List<InterfaceC36579s> getTypeParameters();

    @Nullable
    KVisibility getVisibility();

    boolean isAbstract();

    boolean isFinal();

    boolean isOpen();

    boolean isSuspend();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.c$a */
    public static final class a {
        @InterfaceC35064g
        /* renamed from: a */
        public static /* synthetic */ void m144793a() {
        }

        @InterfaceC35332b1(version = "1.1")
        /* renamed from: b */
        public static /* synthetic */ void m144794b() {
        }

        @InterfaceC35332b1(version = "1.1")
        /* renamed from: c */
        public static /* synthetic */ void m144795c() {
        }

        @InterfaceC35332b1(version = "1.1")
        /* renamed from: d */
        public static /* synthetic */ void m144796d() {
        }

        @InterfaceC35332b1(version = "1.1")
        /* renamed from: e */
        public static /* synthetic */ void m144797e() {
        }

        @InterfaceC35332b1(version = "1.1")
        /* renamed from: f */
        public static /* synthetic */ void m144798f() {
        }

        @InterfaceC35332b1(version = "1.3")
        /* renamed from: g */
        public static /* synthetic */ void m144799g() {
        }
    }
}
