package se;

import android.content.Context;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.chat.manager.C8780s3;
import java.util.HashSet;
import java.util.Iterator;
import pe.InterfaceC38984e;
import pe.InterfaceC38986g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: se.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C40048b implements InterfaceC38984e {

    /* renamed from: c */
    public static volatile C40048b f145977c;

    /* renamed from: b */
    public HashSet<C40051e> f145979b = new HashSet<>();

    /* renamed from: a */
    public Context f145978a = C8104e.m30969l().m30979m();

    /* renamed from: c */
    public static C40048b m162779c() {
        if (f145977c == null) {
            synchronized (C40048b.class) {
                try {
                    if (f145977c == null) {
                        f145977c = new C40048b();
                    }
                } finally {
                }
            }
        }
        return f145977c;
    }

    @Override // pe.InterfaceC38984e, com.chaoxing.mobile.attachment.callback.IAttVoiceManager
    /* renamed from: a */
    public int mo31786a(Attachment attachment, int from, String id2) {
        if (attachment != null) {
            return C8780s3.m34062s(this.f145978a).m34072t(attachment, from, id2);
        }
        return 0;
    }

    @Override // pe.InterfaceC38984e, com.chaoxing.mobile.attachment.callback.IAttVoiceManager
    /* renamed from: b */
    public void mo31787b(Attachment attachment, String id2, int from) {
        C8780s3.m34062s(this.f145978a).m34067A(attachment, id2, from);
    }

    @Override // pe.InterfaceC38984e
    /* renamed from: k */
    public void mo156058k(InterfaceC38986g listener) {
        Iterator<C40051e> it = this.f145979b.iterator();
        while (it.hasNext()) {
            C40051e next = it.next();
            if (next.m162787a() == listener) {
                it.remove();
                C8780s3.m34062s(this.f145978a).m34074z(next);
            }
        }
    }

    @Override // pe.InterfaceC38984e
    /* renamed from: q */
    public void mo156060q(InterfaceC38986g listener) {
        C40051e c40051e = new C40051e(listener);
        this.f145979b.add(c40051e);
        C8780s3.m34062s(this.f145978a).m34071n(c40051e);
    }
}
