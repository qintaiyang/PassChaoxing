package p933rx.internal.util;

import d90.C32496n0;
import d90.C32500r;
import d90.C32508z;
import java.util.Queue;
import p933rx.InterfaceC39631f;
import p933rx.InterfaceC39924m;
import p933rx.exceptions.MissingBackpressureException;
import p933rx.internal.operators.NotificationLite;
import p933rx.internal.util.atomic.C39905d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.util.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C39917j implements InterfaceC39924m {

    /* renamed from: d */
    public static final int f145561d;

    /* renamed from: a */
    public Queue<Object> f145562a;

    /* renamed from: b */
    public final int f145563b;

    /* renamed from: c */
    public volatile Object f145564c;

    public C39917j(Queue<Object> queue, int i11) {
        this.f145562a = queue;
        this.f145563b = i11;
    }

    /* renamed from: J */
    public void m162216J(Object obj) throws MissingBackpressureException {
        boolean z11;
        boolean z12;
        synchronized (this) {
            try {
                Queue<Object> queue = this.f145562a;
                z11 = true;
                z12 = false;
                if (queue != null) {
                    z12 = !queue.offer(NotificationLite.m161596j(obj));
                    z11 = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z11) {
            throw new IllegalStateException("This instance has been unsubscribed and the queue is no longer usable.");
        }
        if (z12) {
            throw new MissingBackpressureException();
        }
    }

    /* renamed from: K */
    public Object m162217K() {
        synchronized (this) {
            try {
                Queue<Object> queue = this.f145562a;
                if (queue == null) {
                    return null;
                }
                Object objPeek = queue.peek();
                Object obj = this.f145564c;
                if (objPeek == null && obj != null && queue.peek() == null) {
                    objPeek = obj;
                }
                return objPeek;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: Q */
    public Object m162218Q() {
        synchronized (this) {
            try {
                Queue<Object> queue = this.f145562a;
                if (queue == null) {
                    return null;
                }
                Object objPoll = queue.poll();
                Object obj = this.f145564c;
                if (objPoll == null && obj != null && queue.peek() == null) {
                    this.f145564c = null;
                    objPoll = obj;
                }
                return objPoll;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: S */
    public synchronized void m162219S() {
    }

    /* renamed from: D */
    public void m162214D() {
        if (this.f145564c == null) {
            this.f145564c = NotificationLite.m161588b();
        }
    }

    /* renamed from: E */
    public void m162215E(Throwable th2) {
        if (this.f145564c == null) {
            this.f145564c = NotificationLite.m161589c(th2);
        }
    }

    /* renamed from: c */
    public int m162222c() {
        return this.f145563b - m162224e();
    }

    /* renamed from: d */
    public int m162223d() {
        return this.f145563b;
    }

    /* renamed from: e */
    public int m162224e() {
        Queue<Object> queue = this.f145562a;
        if (queue == null) {
            return 0;
        }
        return queue.size();
    }

    @Override // p933rx.InterfaceC39924m
    public boolean isUnsubscribed() {
        return this.f145562a == null;
    }

    /* renamed from: j */
    public boolean m162227j() {
        Queue<Object> queue = this.f145562a;
        return queue == null || queue.isEmpty();
    }

    static {
        int i11;
        if (C39916i.m162210b()) {
            i11 = 16;
        } else {
            i11 = 128;
        }
        String property = System.getProperty("rx.ring-buffer.size");
        if (property != null) {
            try {
                i11 = Integer.parseInt(property);
            } catch (NumberFormatException e11) {
                System.err.println("Failed to set 'rx.buffer.size' with value " + property + " => " + e11.getMessage());
            }
        }
        f145561d = i11;
    }

    /* renamed from: f */
    public static C39917j m162212f() {
        if (C32496n0.m132333f()) {
            return new C39917j(true, f145561d);
        }
        return new C39917j();
    }

    /* renamed from: g */
    public static C39917j m162213g() {
        if (C32496n0.m132333f()) {
            return new C39917j(false, f145561d);
        }
        return new C39917j();
    }

    /* renamed from: a */
    public boolean m162220a(Object obj, InterfaceC39631f interfaceC39631f) {
        return NotificationLite.m161587a(interfaceC39631f, obj);
    }

    /* renamed from: b */
    public Throwable m162221b(Object obj) {
        return NotificationLite.m161590d(obj);
    }

    /* renamed from: h */
    public Object m162225h(Object obj) {
        return NotificationLite.m161591e(obj);
    }

    /* renamed from: i */
    public boolean m162226i(Object obj) {
        return NotificationLite.m161592f(obj);
    }

    /* renamed from: l */
    public boolean m162228l(Object obj) {
        return NotificationLite.m161593g(obj);
    }

    @Override // p933rx.InterfaceC39924m
    public void unsubscribe() {
        m162219S();
    }

    public C39917j(boolean z11, int i11) {
        this.f145562a = z11 ? new C32500r<>(i11) : new C32508z<>(i11);
        this.f145563b = i11;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C39917j() {
        int i11 = f145561d;
        this(new C39905d(i11), i11);
    }
}
