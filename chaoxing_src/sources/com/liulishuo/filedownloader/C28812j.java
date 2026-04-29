package com.liulishuo.filedownloader;

import androidx.annotation.Nullable;
import com.liulishuo.filedownloader.InterfaceC28803a;
import com.liulishuo.filedownloader.message.MessageSnapshot;
import com.liulishuo.okdownload.C28856i;
import com.liulishuo.okdownload.core.C28829c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.liulishuo.filedownloader.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28812j {

    /* renamed from: b */
    public static final String f108401b = "FileDownloadList";

    /* renamed from: c */
    public static volatile C28812j f108402c;

    /* renamed from: a */
    public final ArrayList<C28807e> f108403a = new ArrayList<>();

    /* renamed from: f */
    public static C28812j m114841f() {
        if (f108402c == null) {
            synchronized (C28812j.class) {
                try {
                    if (f108402c == null) {
                        f108402c = new C28812j();
                    }
                } finally {
                }
            }
        }
        return f108402c;
    }

    /* renamed from: i */
    public static void m114842i(C28812j c28812j) {
        f108402c = c28812j;
    }

    /* renamed from: c */
    public List<C28807e> m114845c(AbstractC28813k abstractC28813k) {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f108403a) {
            try {
                Iterator<C28807e> it = this.f108403a.iterator();
                while (it.hasNext()) {
                    C28807e next = it.next();
                    if (next.getListener() == abstractC28813k && !next.mo114720N()) {
                        next.mo114762R(abstractC28813k.hashCode());
                        arrayList.add(next);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return arrayList;
    }

    @Nullable
    /* renamed from: d */
    public InterfaceC28803a.b m114846d(int i11) {
        synchronized (this.f108403a) {
            try {
                Iterator<C28807e> it = this.f108403a.iterator();
                while (it.hasNext()) {
                    C28807e next = it.next();
                    if (next.mo114769r(i11)) {
                        if (C28856i.m115325l().m115330e().m115155z(((C28807e) next.mo114767p()).m114804i0())) {
                            return next;
                        }
                    }
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: e */
    public List<C28807e> m114847e(AbstractC28813k abstractC28813k) {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f108403a) {
            try {
                Iterator<C28807e> it = this.f108403a.iterator();
                while (it.hasNext()) {
                    C28807e next = it.next();
                    if (next.getListener() != null && next.getListener() == abstractC28813k) {
                        arrayList.add(next);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return arrayList;
    }

    @Deprecated
    /* renamed from: g */
    public boolean m114848g(InterfaceC28803a.b bVar, MessageSnapshot messageSnapshot) {
        if (bVar == null) {
            return false;
        }
        return m114849h((C28807e) bVar.mo114767p());
    }

    /* renamed from: h */
    public boolean m114849h(C28807e c28807e) {
        C28829c.m115075i(f108401b, "remove task: " + c28807e.getId());
        return this.f108403a.remove(c28807e);
    }

    /* renamed from: a */
    public void m114843a(C28807e c28807e) {
        if (c28807e.mo114765d0()) {
            C28829c.m115066F(f108401b, "independent task: " + c28807e.getId() + " has been added to queue");
            return;
        }
        synchronized (this.f108403a) {
            c28807e.mo114764b0();
            c28807e.mo114763T();
            this.f108403a.add(c28807e);
            C28829c.m115075i(f108401b, "add independent task: " + c28807e.getId());
        }
    }

    /* renamed from: b */
    public void m114844b(C28807e c28807e) {
        if (c28807e.mo114765d0()) {
            C28829c.m115066F(f108401b, "queue task: " + c28807e + " has been marked");
            return;
        }
        synchronized (this.f108403a) {
            c28807e.mo114763T();
            c28807e.m114810o0();
            this.f108403a.add(c28807e);
            C28829c.m115075i(f108401b, "add list in all " + c28807e + " " + this.f108403a.size());
        }
    }
}
