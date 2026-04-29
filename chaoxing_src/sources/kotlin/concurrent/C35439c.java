package kotlin.concurrent;

import j50.InterfaceC35063f;
import java.util.Date;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.C35487h2;
import kotlin.InterfaceC36762y0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC38925j(name = "TimersKt")
/* renamed from: kotlin.concurrent.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35439c {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nTimer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Timer.kt\nkotlin/concurrent/TimersKt$timerTask$1\n*L\n1#1,148:1\n*E\n"})
    /* renamed from: kotlin.concurrent.c$a */
    public static final class a extends TimerTask {
        final /* synthetic */ InterfaceC39210l<TimerTask, C35487h2> $action;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC39210l<? super TimerTask, C35487h2> interfaceC39210l) {
            this.$action = interfaceC39210l;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            this.$action.invoke(this);
        }
    }

    @InterfaceC35063f
    /* renamed from: a */
    public static final Timer m143490a(String str, boolean z11, long j11, long j12, InterfaceC39210l<? super TimerTask, C35487h2> action) {
        C35645f0.m144276p(action, "action");
        Timer timerM143500k = m143500k(str, z11);
        timerM143500k.scheduleAtFixedRate(new a(action), j11, j12);
        return timerM143500k;
    }

    @InterfaceC35063f
    /* renamed from: b */
    public static final Timer m143491b(String str, boolean z11, Date startAt, long j11, InterfaceC39210l<? super TimerTask, C35487h2> action) {
        C35645f0.m144276p(startAt, "startAt");
        C35645f0.m144276p(action, "action");
        Timer timerM143500k = m143500k(str, z11);
        timerM143500k.scheduleAtFixedRate(new a(action), startAt, j11);
        return timerM143500k;
    }

    /* renamed from: c */
    public static /* synthetic */ Timer m143492c(String str, boolean z11, long j11, long j12, InterfaceC39210l action, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        if ((i11 & 4) != 0) {
            j11 = 0;
        }
        C35645f0.m144276p(action, "action");
        Timer timerM143500k = m143500k(str, z11);
        timerM143500k.scheduleAtFixedRate(new a(action), j11, j12);
        return timerM143500k;
    }

    /* renamed from: d */
    public static /* synthetic */ Timer m143493d(String str, boolean z11, Date startAt, long j11, InterfaceC39210l action, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        C35645f0.m144276p(startAt, "startAt");
        C35645f0.m144276p(action, "action");
        Timer timerM143500k = m143500k(str, z11);
        timerM143500k.scheduleAtFixedRate(new a(action), startAt, j11);
        return timerM143500k;
    }

    @InterfaceC35063f
    /* renamed from: e */
    public static final TimerTask m143494e(Timer timer, long j11, long j12, InterfaceC39210l<? super TimerTask, C35487h2> action) {
        C35645f0.m144276p(timer, "<this>");
        C35645f0.m144276p(action, "action");
        a aVar = new a(action);
        timer.schedule(aVar, j11, j12);
        return aVar;
    }

    @InterfaceC35063f
    /* renamed from: f */
    public static final TimerTask m143495f(Timer timer, long j11, InterfaceC39210l<? super TimerTask, C35487h2> action) {
        C35645f0.m144276p(timer, "<this>");
        C35645f0.m144276p(action, "action");
        a aVar = new a(action);
        timer.schedule(aVar, j11);
        return aVar;
    }

    @InterfaceC35063f
    /* renamed from: g */
    public static final TimerTask m143496g(Timer timer, Date time, long j11, InterfaceC39210l<? super TimerTask, C35487h2> action) {
        C35645f0.m144276p(timer, "<this>");
        C35645f0.m144276p(time, "time");
        C35645f0.m144276p(action, "action");
        a aVar = new a(action);
        timer.schedule(aVar, time, j11);
        return aVar;
    }

    @InterfaceC35063f
    /* renamed from: h */
    public static final TimerTask m143497h(Timer timer, Date time, InterfaceC39210l<? super TimerTask, C35487h2> action) {
        C35645f0.m144276p(timer, "<this>");
        C35645f0.m144276p(time, "time");
        C35645f0.m144276p(action, "action");
        a aVar = new a(action);
        timer.schedule(aVar, time);
        return aVar;
    }

    @InterfaceC35063f
    /* renamed from: i */
    public static final TimerTask m143498i(Timer timer, long j11, long j12, InterfaceC39210l<? super TimerTask, C35487h2> action) {
        C35645f0.m144276p(timer, "<this>");
        C35645f0.m144276p(action, "action");
        a aVar = new a(action);
        timer.scheduleAtFixedRate(aVar, j11, j12);
        return aVar;
    }

    @InterfaceC35063f
    /* renamed from: j */
    public static final TimerTask m143499j(Timer timer, Date time, long j11, InterfaceC39210l<? super TimerTask, C35487h2> action) {
        C35645f0.m144276p(timer, "<this>");
        C35645f0.m144276p(time, "time");
        C35645f0.m144276p(action, "action");
        a aVar = new a(action);
        timer.scheduleAtFixedRate(aVar, time, j11);
        return aVar;
    }

    @InterfaceC36762y0
    @NotNull
    /* renamed from: k */
    public static final Timer m143500k(@Nullable String str, boolean z11) {
        return str == null ? new Timer(z11) : new Timer(str, z11);
    }

    @InterfaceC35063f
    /* renamed from: l */
    public static final Timer m143501l(String str, boolean z11, long j11, long j12, InterfaceC39210l<? super TimerTask, C35487h2> action) {
        C35645f0.m144276p(action, "action");
        Timer timerM143500k = m143500k(str, z11);
        timerM143500k.schedule(new a(action), j11, j12);
        return timerM143500k;
    }

    @InterfaceC35063f
    /* renamed from: m */
    public static final Timer m143502m(String str, boolean z11, Date startAt, long j11, InterfaceC39210l<? super TimerTask, C35487h2> action) {
        C35645f0.m144276p(startAt, "startAt");
        C35645f0.m144276p(action, "action");
        Timer timerM143500k = m143500k(str, z11);
        timerM143500k.schedule(new a(action), startAt, j11);
        return timerM143500k;
    }

    /* renamed from: n */
    public static /* synthetic */ Timer m143503n(String str, boolean z11, long j11, long j12, InterfaceC39210l action, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        if ((i11 & 4) != 0) {
            j11 = 0;
        }
        C35645f0.m144276p(action, "action");
        Timer timerM143500k = m143500k(str, z11);
        timerM143500k.schedule(new a(action), j11, j12);
        return timerM143500k;
    }

    /* renamed from: o */
    public static /* synthetic */ Timer m143504o(String str, boolean z11, Date startAt, long j11, InterfaceC39210l action, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        C35645f0.m144276p(startAt, "startAt");
        C35645f0.m144276p(action, "action");
        Timer timerM143500k = m143500k(str, z11);
        timerM143500k.schedule(new a(action), startAt, j11);
        return timerM143500k;
    }

    @InterfaceC35063f
    /* renamed from: p */
    public static final TimerTask m143505p(InterfaceC39210l<? super TimerTask, C35487h2> action) {
        C35645f0.m144276p(action, "action");
        return new a(action);
    }
}
