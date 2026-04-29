package p336rx.internal.util;

import d90.C5761n0;
import d90.C5765r;
import d90.C5773z;
import java.util.Queue;
import p336rx.InterfaceC6848f;
import p336rx.InterfaceC7141m;
import p336rx.exceptions.MissingBackpressureException;
import p336rx.internal.operators.NotificationLite;
import p336rx.internal.util.atomic.C7122d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.util.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7134j implements InterfaceC7141m {

    /* renamed from: d */
    public static final int f22337d;

    /* renamed from: a */
    public Queue<Object> f22338a;

    /* renamed from: b */
    public final int f22339b;

    /* renamed from: c */
    public volatile Object f22340c;

    public C7134j(Queue<Object> queue, int i9) {
        this.f22338a = queue;
        this.f22339b = i9;
    }

    /* renamed from: J */
    public void m23770J(Object obj) throws MissingBackpressureException {
        boolean z9;
        boolean z10;
        synchronized (this) {
            try {
                Queue<Object> queue = this.f22338a;
                z9 = true;
                z10 = false;
                if (queue != null) {
                    z10 = !queue.offer(NotificationLite.m23150j(obj));
                    z9 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z9) {
            throw new IllegalStateException("This instance has been unsubscribed and the queue is no longer usable.");
        }
        if (z10) {
            throw new MissingBackpressureException();
        }
    }

    /* renamed from: K */
    public Object m23771K() {
        synchronized (this) {
            try {
                Queue<Object> queue = this.f22338a;
                if (queue == null) {
                    return null;
                }
                Object objPeek = queue.peek();
                Object obj = this.f22340c;
                if (objPeek == null && obj != null && queue.peek() == null) {
                    objPeek = obj;
                }
                return objPeek;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: Q */
    public Object m23772Q() {
        synchronized (this) {
            try {
                Queue<Object> queue = this.f22338a;
                if (queue == null) {
                    return null;
                }
                Object objPoll = queue.poll();
                Object obj = this.f22340c;
                if (objPoll == null && obj != null && queue.peek() == null) {
                    this.f22340c = null;
                    objPoll = obj;
                }
                return objPoll;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: S */
    public synchronized void m23773S() {
    }

    /* renamed from: D */
    public void m23768D() {
        if (this.f22340c == null) {
            this.f22340c = NotificationLite.m23142b();
        }
    }

    /* renamed from: E */
    public void m23769E(Throwable th) {
        if (this.f22340c == null) {
            this.f22340c = NotificationLite.m23143c(th);
        }
    }

    /* renamed from: c */
    public int m23776c() {
        return this.f22339b - m23778e();
    }

    /* renamed from: d */
    public int m23777d() {
        return this.f22339b;
    }

    /* renamed from: e */
    public int m23778e() {
        Queue<Object> queue = this.f22338a;
        if (queue == null) {
            return 0;
        }
        return queue.size();
    }

    @Override // p336rx.InterfaceC7141m
    public boolean isUnsubscribed() {
        return this.f22338a == null;
    }

    /* renamed from: j */
    public boolean m23781j() {
        Queue<Object> queue = this.f22338a;
        return queue == null || queue.isEmpty();
    }

    static {
        int i9;
        if (C7133i.m23764b()) {
            i9 = 16;
        } else {
            i9 = 128;
        }
        String property = System.getProperty("rx.ring-buffer.size");
        if (property != null) {
            try {
                i9 = Integer.parseInt(property);
            } catch (NumberFormatException e10) {
                System.err.println("Failed to set 'rx.buffer.size' with value " + property + " => " + e10.getMessage());
            }
        }
        f22337d = i9;
    }

    /* renamed from: f */
    public static C7134j m23766f() {
        if (C5761n0.m19315f()) {
            return new C7134j(true, f22337d);
        }
        return new C7134j();
    }

    /* renamed from: g */
    public static C7134j m23767g() {
        if (C5761n0.m19315f()) {
            return new C7134j(false, f22337d);
        }
        return new C7134j();
    }

    /* renamed from: a */
    public boolean m23774a(Object obj, InterfaceC6848f interfaceC6848f) {
        return NotificationLite.m23141a(interfaceC6848f, obj);
    }

    /* renamed from: b */
    public Throwable m23775b(Object obj) {
        return NotificationLite.m23144d(obj);
    }

    /* renamed from: h */
    public Object m23779h(Object obj) {
        return NotificationLite.m23145e(obj);
    }

    /* renamed from: i */
    public boolean m23780i(Object obj) {
        return NotificationLite.m23146f(obj);
    }

    /* renamed from: l */
    public boolean m23782l(Object obj) {
        return NotificationLite.m23147g(obj);
    }

    @Override // p336rx.InterfaceC7141m
    public void unsubscribe() {
        m23773S();
    }

    public C7134j(boolean z9, int i9) {
        this.f22338a = z9 ? new C5765r<>(i9) : new C5773z<>(i9);
        this.f22339b = i9;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C7134j() {
        int i9 = f22337d;
        this(new C7122d(i9), i9);
    }
}
