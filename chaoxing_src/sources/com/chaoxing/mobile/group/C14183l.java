package com.chaoxing.mobile.group;

import android.database.Observable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14183l extends Observable<C14185m> {

    /* renamed from: a */
    public static C14183l f48961a;

    /* renamed from: c */
    public void m54787c(Group groupInfo) {
        m54789e(groupInfo, false);
    }

    /* renamed from: a */
    public static C14183l m54785a() {
        if (f48961a == null) {
            synchronized (C14183l.class) {
                try {
                    if (f48961a == null) {
                        f48961a = new C14183l();
                    }
                } finally {
                }
            }
        }
        return f48961a;
    }

    /* renamed from: b */
    public void m54786b() {
        synchronized (((Observable) this).mObservers) {
            try {
                for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                    ((C14185m) ((Observable) this).mObservers.get(size)).m54796b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: d */
    public void m54788d(Group groupInfo, NotifyFrom fromPosition) {
        synchronized (((Observable) this).mObservers) {
            try {
                for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                    ((C14185m) ((Observable) this).mObservers.get(size)).mo54797c(groupInfo, fromPosition);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: e */
    public void m54789e(Group groupInfo, boolean isUpdateLocal) {
        synchronized (((Observable) this).mObservers) {
            try {
                for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                    ((C14185m) ((Observable) this).mObservers.get(size)).m54798d(groupInfo, isUpdateLocal);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: f */
    public void m54790f(Group group) {
        synchronized (((Observable) this).mObservers) {
            try {
                for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                    ((C14185m) ((Observable) this).mObservers.get(size)).m54795a(group);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: g */
    public void m54791g(Group groupInfo) {
        synchronized (((Observable) this).mObservers) {
            try {
                for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                    ((C14185m) ((Observable) this).mObservers.get(size)).mo54799e(groupInfo);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: h */
    public void m54792h(List<Group> list) {
        synchronized (((Observable) this).mObservers) {
            try {
                for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                    ((C14185m) ((Observable) this).mObservers.get(size)).m54800f(list);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
