package p336rx.internal.util;

import java.util.concurrent.atomic.AtomicLong;
import p336rx.InterfaceC6888g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class BackpressureDrainManager extends AtomicLong implements InterfaceC6888g {
    private static final long serialVersionUID = 2826241102729529449L;
    final InterfaceC7093a actual;
    boolean emitting;
    Throwable exception;
    volatile boolean terminated;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.util.BackpressureDrainManager$a */
    public interface InterfaceC7093a {
        boolean accept(Object obj);

        /* renamed from: f */
        void mo23515f(Throwable th);

        Object peek();

        Object poll();
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x003c, code lost:
    
        monitor-enter(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x003d, code lost:
    
        r1 = r13.terminated;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0043, code lost:
    
        if (r5.peek() == null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0045, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0047, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0053, code lost:
    
        if (get() != Long.MAX_VALUE) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0055, code lost:
    
        if (r2 != false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0057, code lost:
    
        if (r1 != false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0059, code lost:
    
        r13.emitting = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x005b, code lost:
    
        monitor-exit(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x005c, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x005f, code lost:
    
        r2 = Long.MAX_VALUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0063, code lost:
    
        r9 = addAndGet(-r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0069, code lost:
    
        if (r9 == 0) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x006b, code lost:
    
        if (r2 != false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x006d, code lost:
    
        if (r1 == false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x006f, code lost:
    
        if (r2 == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0072, code lost:
    
        r2 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0075, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x007c, code lost:
    
        monitor-exit(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x007d, code lost:
    
        throw r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0036 A[Catch: all -> 0x0033, TRY_ENTER, TryCatch #1 {all -> 0x0033, blocks: (B:12:0x0015, B:30:0x003c, B:18:0x0022, B:28:0x0036, B:63:0x007e), top: B:80:0x0015 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void drain() throws Throwable {
        synchronized (this) {
            try {
                if (this.emitting) {
                    return;
                }
                boolean z9 = true;
                this.emitting = true;
                boolean z10 = this.terminated;
                long j9 = get();
                try {
                    InterfaceC7093a interfaceC7093a = this.actual;
                    while (true) {
                        int i9 = 0;
                        while (true) {
                            try {
                                if (j9 > 0 || z10) {
                                    if (!z10) {
                                        Object objPoll = interfaceC7093a.poll();
                                        if (objPoll != null) {
                                            if (interfaceC7093a.accept(objPoll)) {
                                                return;
                                            }
                                            j9--;
                                            i9++;
                                        }
                                    } else if (interfaceC7093a.peek() == null) {
                                        interfaceC7093a.mo23515f(this.exception);
                                        return;
                                    } else if (j9 != 0) {
                                    }
                                }
                                try {
                                    break;
                                } catch (Throwable th) {
                                    th = th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                if (!z9) {
                                    synchronized (this) {
                                        this.emitting = false;
                                    }
                                }
                                throw th;
                            }
                        }
                    }
                    this.emitting = false;
                } catch (Throwable th3) {
                    th = th3;
                    z9 = false;
                }
            } finally {
            }
        }
    }

    public void terminate() {
        this.terminated = true;
    }

    public void terminateAndDrain() throws Throwable {
        this.terminated = true;
        drain();
    }

    public boolean isTerminated() {
        return this.terminated;
    }

    @Override // p336rx.InterfaceC6888g
    public void request(long j9) throws Throwable {
        boolean z9;
        long j10;
        if (j9 == 0) {
            return;
        }
        while (true) {
            long j11 = get();
            boolean z10 = true;
            z9 = j11 == 0;
            if (j11 == Long.MAX_VALUE) {
                break;
            }
            if (j9 == Long.MAX_VALUE) {
                j10 = j9;
            } else {
                j10 = j11 <= Long.MAX_VALUE - j9 ? j11 + j9 : Long.MAX_VALUE;
                z10 = z9;
            }
            if (compareAndSet(j11, j10)) {
                z9 = z10;
                break;
            }
        }
        if (z9) {
            drain();
        }
    }

    public void terminate(Throwable th) {
        if (this.terminated) {
            return;
        }
        this.exception = th;
        this.terminated = true;
    }

    public BackpressureDrainManager(InterfaceC7093a interfaceC7093a) {
        this.actual = interfaceC7093a;
    }

    public void terminateAndDrain(Throwable th) throws Throwable {
        if (this.terminated) {
            return;
        }
        this.exception = th;
        this.terminated = true;
        drain();
    }
}
