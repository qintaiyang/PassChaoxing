package com.chaoxing.mobile.group;

import android.database.Observable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.d0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14133d0 extends Observable<C14166e0> {

    /* renamed from: a */
    public static C14133d0 f48505a;

    /* renamed from: a */
    public static C14133d0 m54344a() {
        if (f48505a == null) {
            synchronized (C14133d0.class) {
                try {
                    if (f48505a == null) {
                        f48505a = new C14133d0();
                    }
                } finally {
                }
            }
        }
        return f48505a;
    }

    /* renamed from: b */
    public void m54345b() {
        synchronized (((Observable) this).mObservers) {
            try {
                for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                    ((C14166e0) ((Observable) this).mObservers.get(size)).m54586a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: c */
    public void m54346c(Topic topic) {
        synchronized (((Observable) this).mObservers) {
            try {
                for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                    ((C14166e0) ((Observable) this).mObservers.get(size)).m54590e(topic);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: d */
    public void m54347d(Topic topic, NotifyFrom position) {
        synchronized (((Observable) this).mObservers) {
            try {
                for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                    ((C14166e0) ((Observable) this).mObservers.get(size)).mo54591f(topic, position);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: e */
    public void m54348e(boolean isPraising) {
        synchronized (((Observable) this).mObservers) {
            try {
                for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                    ((C14166e0) ((Observable) this).mObservers.get(size)).m54587b(isPraising);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: f */
    public void m54349f(boolean isPraising, NotifyFrom position) {
        synchronized (((Observable) this).mObservers) {
            try {
                for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                    ((C14166e0) ((Observable) this).mObservers.get(size)).mo54588c(isPraising, position);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: g */
    public void m54350g(boolean isPraising, NotifyFrom position, Topic topic) {
        synchronized (((Observable) this).mObservers) {
            try {
                for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                    ((C14166e0) ((Observable) this).mObservers.get(size)).mo54589d(isPraising, position, topic);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
