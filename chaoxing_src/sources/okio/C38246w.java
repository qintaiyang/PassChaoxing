package okio;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: okio.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C38246w extends C38204i1 {

    /* renamed from: a */
    @NotNull
    public C38204i1 f141125a;

    @Override // okio.C38204i1
    public long deadlineNanoTime() {
        return this.f141125a.deadlineNanoTime();
    }

    public C38246w(@NotNull C38204i1 delegate) {
        C35645f0.m144276p(delegate, "delegate");
        this.f141125a = delegate;
    }

    @InterfaceC38925j(name = "delegate")
    @NotNull
    /* renamed from: a */
    public final C38204i1 m157852a() {
        return this.f141125a;
    }

    @NotNull
    /* renamed from: b */
    public final C38246w m157853b(@NotNull C38204i1 delegate) {
        C35645f0.m144276p(delegate, "delegate");
        this.f141125a = delegate;
        return this;
    }

    /* renamed from: c */
    public final /* synthetic */ void m157854c(C38204i1 c38204i1) {
        C35645f0.m144276p(c38204i1, "<set-?>");
        this.f141125a = c38204i1;
    }

    @Override // okio.C38204i1
    @NotNull
    public C38204i1 clearDeadline() {
        return this.f141125a.clearDeadline();
    }

    @Override // okio.C38204i1
    @NotNull
    public C38204i1 clearTimeout() {
        return this.f141125a.clearTimeout();
    }

    @Override // okio.C38204i1
    @NotNull
    public C38204i1 deadlineNanoTime(long j11) {
        return this.f141125a.deadlineNanoTime(j11);
    }

    @Override // okio.C38204i1
    public boolean hasDeadline() {
        return this.f141125a.hasDeadline();
    }

    @Override // okio.C38204i1
    public void throwIfReached() throws IOException {
        this.f141125a.throwIfReached();
    }

    @Override // okio.C38204i1
    @NotNull
    public C38204i1 timeout(long j11, @NotNull TimeUnit unit) {
        C35645f0.m144276p(unit, "unit");
        return this.f141125a.timeout(j11, unit);
    }

    @Override // okio.C38204i1
    public long timeoutNanos() {
        return this.f141125a.timeoutNanos();
    }
}
