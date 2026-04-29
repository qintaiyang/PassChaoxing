package com.chaoxing.mobile.note;

import android.database.Observable;
import com.chaoxing.mobile.group.NotifyFrom;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17355j extends Observable<C17356k> {

    /* renamed from: a */
    public static C17355j f62152a;

    /* renamed from: a */
    public static C17355j m67430a() {
        if (f62152a == null) {
            synchronized (C17355j.class) {
                try {
                    if (f62152a == null) {
                        f62152a = new C17355j();
                    }
                } finally {
                }
            }
        }
        return f62152a;
    }

    /* renamed from: b */
    public void m67431b() {
        synchronized (((Observable) this).mObservers) {
            try {
                for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                    ((C17356k) ((Observable) this).mObservers.get(size)).m67439c();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: c */
    public void m67432c(NoteInfo note) {
        synchronized (((Observable) this).mObservers) {
            try {
                for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                    ((C17356k) ((Observable) this).mObservers.get(size)).m67437a(note);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: d */
    public void m67433d(NoteInfo note, NotifyFrom position) {
        synchronized (((Observable) this).mObservers) {
            try {
                for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                    ((C17356k) ((Observable) this).mObservers.get(size)).mo67438b(note, position);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: e */
    public void m67434e(boolean isPraising) {
        synchronized (((Observable) this).mObservers) {
            try {
                for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                    ((C17356k) ((Observable) this).mObservers.get(size)).m67440d(isPraising);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: f */
    public void m67435f(boolean isPraising, NotifyFrom position) {
        synchronized (((Observable) this).mObservers) {
            try {
                for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                    ((C17356k) ((Observable) this).mObservers.get(size)).mo67441e(isPraising, position);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: g */
    public void m67436g(boolean isPraising, NotifyFrom position, NoteInfo note) {
        synchronized (((Observable) this).mObservers) {
            try {
                for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                    ((C17356k) ((Observable) this).mObservers.get(size)).m67442f(isPraising, position, note);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
