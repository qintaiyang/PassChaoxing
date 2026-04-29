package kotlinx.coroutines.debug.internal;

import h50.InterfaceC33545c;
import java.util.List;
import kotlin.InterfaceC36762y0;
import kotlin.coroutines.InterfaceC35450i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC36762y0
/* renamed from: kotlinx.coroutines.debug.internal.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36844c {

    /* renamed from: a */
    @NotNull
    public final InterfaceC35450i f136864a;

    /* renamed from: b */
    @Nullable
    public final InterfaceC33545c f136865b;

    /* renamed from: c */
    public final long f136866c;

    /* renamed from: d */
    @NotNull
    public final List<StackTraceElement> f136867d;

    /* renamed from: e */
    @NotNull
    public final String f136868e;

    /* renamed from: f */
    @Nullable
    public final Thread f136869f;

    /* renamed from: g */
    @Nullable
    public final InterfaceC33545c f136870g;

    /* renamed from: h */
    @NotNull
    public final List<StackTraceElement> f136871h;

    @NotNull
    /* renamed from: a */
    public final InterfaceC35450i m151724a() {
        return this.f136864a;
    }

    @Nullable
    /* renamed from: b */
    public final InterfaceC33545c m151725b() {
        return this.f136865b;
    }

    @NotNull
    /* renamed from: c */
    public final List<StackTraceElement> m151726c() {
        return this.f136867d;
    }

    @Nullable
    /* renamed from: d */
    public final InterfaceC33545c m151727d() {
        return this.f136870g;
    }

    @Nullable
    /* renamed from: e */
    public final Thread m151728e() {
        return this.f136869f;
    }

    /* renamed from: f */
    public final long m151729f() {
        return this.f136866c;
    }

    @NotNull
    /* renamed from: g */
    public final String m151730g() {
        return this.f136868e;
    }

    @InterfaceC38925j(name = "lastObservedStackTrace")
    @NotNull
    /* renamed from: h */
    public final List<StackTraceElement> m151731h() {
        return this.f136871h;
    }

    public C36844c(@NotNull DebugCoroutineInfoImpl debugCoroutineInfoImpl, @NotNull InterfaceC35450i interfaceC35450i) {
        this.f136864a = interfaceC35450i;
        this.f136865b = debugCoroutineInfoImpl.m151658d();
        this.f136866c = debugCoroutineInfoImpl.f136838b;
        this.f136867d = debugCoroutineInfoImpl.m151659e();
        this.f136868e = debugCoroutineInfoImpl.m151661g();
        this.f136869f = debugCoroutineInfoImpl.lastObservedThread;
        this.f136870g = debugCoroutineInfoImpl.m151660f();
        this.f136871h = debugCoroutineInfoImpl.m151662h();
    }
}
