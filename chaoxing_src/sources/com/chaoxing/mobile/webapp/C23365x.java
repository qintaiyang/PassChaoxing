package com.chaoxing.mobile.webapp;

import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import java.util.Iterator;
import java.util.Objects;
import java.util.Stack;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.webapp.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23365x {

    /* renamed from: b */
    public static C23365x f86178b;

    /* renamed from: a */
    public final Stack<C23364w> f86179a = new Stack<>();

    /* renamed from: a */
    public void m93660a(WebAppViewerFragment fragment) {
        m93661b(fragment, null);
    }

    /* renamed from: c */
    public static C23365x m93659c() {
        if (f86178b == null) {
            synchronized (C23365x.class) {
                try {
                    if (f86178b == null) {
                        f86178b = new C23365x();
                    }
                } finally {
                }
            }
        }
        return f86178b;
    }

    /* renamed from: d */
    public WebAppViewerFragment m93662d(String id2) {
        Iterator<C23364w> it = this.f86179a.iterator();
        while (it.hasNext()) {
            C23364w next = it.next();
            if (Objects.equals(next.m93651c(), id2)) {
                return next.m93652d();
            }
        }
        return null;
    }

    /* renamed from: e */
    public String m93663e(WebAppViewerFragment fragment) {
        Iterator<C23364w> it = this.f86179a.iterator();
        while (it.hasNext()) {
            C23364w next = it.next();
            if (next.m93652d() == fragment) {
                return next.m93651c();
            }
        }
        return null;
    }

    /* renamed from: f */
    public WebAppViewerFragment m93664f(WebAppViewerFragment fragment) {
        Iterator<C23364w> it = this.f86179a.iterator();
        while (it.hasNext()) {
            C23364w next = it.next();
            if (next.m93652d() == fragment) {
                return next.m93654f().m93652d();
            }
        }
        return null;
    }

    /* renamed from: g */
    public WebAppViewerFragment m93665g(WebAppViewerFragment fragment) {
        Iterator<C23364w> it = this.f86179a.iterator();
        while (it.hasNext()) {
            C23364w next = it.next();
            if (next.m93652d() == fragment) {
                return next.m93654f().m93652d();
            }
        }
        return null;
    }

    /* renamed from: h */
    public void m93666h(WebAppViewerFragment fragment) {
        Iterator<C23364w> it = this.f86179a.iterator();
        while (it.hasNext()) {
            C23364w next = it.next();
            if (next.m93652d() == fragment) {
                C23364w c23364wM93654f = next.m93654f();
                C23364w c23364wM93653e = next.m93653e();
                next.m93657i(null);
                next.m93656h(null);
                if (c23364wM93654f != null) {
                    c23364wM93654f.m93656h(c23364wM93653e);
                }
                if (c23364wM93653e != null) {
                    c23364wM93653e.m93657i(c23364wM93654f);
                }
                next.m93658j(null);
                return;
            }
        }
    }

    /* renamed from: b */
    public void m93661b(WebAppViewerFragment fragment, String pageId) {
        C23364w c23364wPeek;
        C23364w c23364wM93650b = C23364w.m93650b(fragment, pageId);
        if (!this.f86179a.isEmpty()) {
            c23364wPeek = this.f86179a.peek();
        } else {
            c23364wPeek = null;
        }
        if (c23364wPeek != null) {
            c23364wPeek.m93656h(c23364wM93650b);
            c23364wM93650b.m93657i(c23364wPeek);
        }
        this.f86179a.push(c23364wM93650b);
    }
}
