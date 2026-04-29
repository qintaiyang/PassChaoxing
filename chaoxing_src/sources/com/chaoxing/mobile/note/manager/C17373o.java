package com.chaoxing.mobile.note.manager;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.chaoxing.libhtmleditor.manager.C7690g;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8280a;
import com.chaoxing.mobile.common.C10880b;
import com.chaoxing.mobile.note.C17353h;
import com.chaoxing.mobile.note.ContentItems;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.dao.C17335g;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import dk.C32602a;
import dk.C32604b;
import dk.C32615m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONArray;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.manager.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17373o extends C10880b {

    /* renamed from: e */
    public static C17373o f62264e = null;

    /* renamed from: f */
    public static String f62265f = "hasDealNoteAttachment";

    /* renamed from: g */
    public static boolean f62266g;

    /* renamed from: b */
    public C17337i f62267b;

    /* renamed from: c */
    public C17334f f62268c;

    /* renamed from: d */
    public boolean f62269d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.manager.o$a */
    public class a implements InterfaceC40499d<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC40499d f62270a;

        /* renamed from: b */
        public final /* synthetic */ String f62271b;

        public a(final InterfaceC40499d val$callback, final String val$noteCid) {
            this.f62270a = val$callback;
            this.f62271b = val$noteCid;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<String> result) {
            if (result == null) {
                InterfaceC40499d interfaceC40499d = this.f62270a;
                if (interfaceC40499d != null) {
                    interfaceC40499d.onComplete(result);
                    return;
                }
                return;
            }
            if (result.getResult() == 1) {
                C32615m c32615m = new C32615m();
                c32615m.m132580b(this.f62271b);
                EventBus.getDefault().post(c32615m);
                C32602a c32602a = new C32602a();
                c32602a.m132542b(this.f62271b);
                EventBus.getDefault().post(c32602a);
            }
            EventBus.getDefault().post(new C32604b(this.f62271b, result));
            InterfaceC40499d interfaceC40499d2 = this.f62270a;
            if (interfaceC40499d2 != null) {
                interfaceC40499d2.onComplete(result);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            InterfaceC40499d interfaceC40499d = this.f62270a;
            if (interfaceC40499d != null) {
                interfaceC40499d.onError(throwable);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.manager.o$b */
    public class b implements InterfaceC40499d<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC40499d f62273a;

        /* renamed from: b */
        public final /* synthetic */ Note f62274b;

        public b(final InterfaceC40499d val$callback, final Note val$note) {
            this.f62273a = val$callback;
            this.f62274b = val$note;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<String> result) {
            if (result == null) {
                InterfaceC40499d interfaceC40499d = this.f62273a;
                if (interfaceC40499d != null) {
                    interfaceC40499d.onComplete(result);
                    return;
                }
                return;
            }
            if (result.getResult() == 1) {
                C32615m c32615m = new C32615m();
                c32615m.m132580b(this.f62274b.getCid());
                EventBus.getDefault().post(c32615m);
                C32602a c32602a = new C32602a();
                c32602a.m132542b(this.f62274b.getCid());
                EventBus.getDefault().post(c32602a);
            }
            EventBus.getDefault().post(new C32604b(this.f62274b.getCid(), result));
            InterfaceC40499d interfaceC40499d2 = this.f62273a;
            if (interfaceC40499d2 != null) {
                interfaceC40499d2.onComplete(result);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            InterfaceC40499d interfaceC40499d = this.f62273a;
            if (interfaceC40499d != null) {
                interfaceC40499d.onError(throwable);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.manager.o$c */
    public class c implements InterfaceC40499d<Object> {
        public c() {
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object o11) {
            C22775j0.m91369h(C17373o.this.f36805a, "HASDEALNOTEATTACHMENT" + AccountManager.m97946E().m97969F().getPuid(), 1);
            C17373o.this.f62269d = false;
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            C22775j0.m91369h(C17373o.this.f36805a, "HASDEALNOTEATTACHMENT" + AccountManager.m97946E().m97969F().getPuid(), 1);
            C17373o.this.f62269d = false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.manager.o$d */
    public class d implements InterfaceC40498c<Object> {
        public d() {
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C17373o.this.f62269d = true;
            List<Note> listM67327n = C17337i.m67293t(C17373o.this.f36805a).m67327n();
            if (listM67327n != null && !listM67327n.isEmpty()) {
                for (Note note : listM67327n) {
                    ArrayList<Attachment> attachment = note.getAttachment();
                    if (attachment != null && !attachment.isEmpty() && TextUtils.isEmpty(note.getAttachTitles())) {
                        JSONArray jSONArray = new JSONArray();
                        Iterator<Attachment> it = attachment.iterator();
                        while (it.hasNext()) {
                            String strM31747b = C8280a.m31747b(it.next());
                            if (!TextUtils.isEmpty(strM31747b)) {
                                jSONArray.put(strM31747b);
                            }
                        }
                        if (jSONArray.length() > 0) {
                            note.setAttachTitles(jSONArray.toString());
                            C17337i.m67293t(C17373o.this.f36805a).m67313X(note);
                        }
                    }
                }
            }
            List<Note> listM67264n = C17335g.m67238p(C17373o.this.f36805a).m67264n();
            if (listM67264n != null && !listM67264n.isEmpty()) {
                for (Note note2 : listM67264n) {
                    ArrayList<Attachment> attachment2 = note2.getAttachment();
                    if (attachment2 != null && !attachment2.isEmpty() && TextUtils.isEmpty(note2.getAttachTitles())) {
                        JSONArray jSONArray2 = new JSONArray();
                        Iterator<Attachment> it2 = attachment2.iterator();
                        while (it2.hasNext()) {
                            String strM31747b2 = C8280a.m31747b(it2.next());
                            if (!TextUtils.isEmpty(strM31747b2)) {
                                jSONArray2.put(strM31747b2);
                            }
                        }
                        if (jSONArray2.length() > 0) {
                            note2.setAttachTitles(jSONArray2.toString());
                            C17335g.m67238p(C17373o.this.f36805a).m67255R(note2);
                        }
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* renamed from: q */
    public List<Note> m67585q(String kw2) {
        return m67586r(kw2, null);
    }

    /* renamed from: t */
    public List<NoteBook> m67588t(String kw2) {
        return m67589u(kw2, null);
    }

    /* renamed from: x */
    public void m67592x() {
        m67593y(null);
    }

    /* renamed from: n */
    public static synchronized C17373o m67576n(Context context) {
        try {
            if (f62264e == null) {
                f62264e = new C17373o(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f62264e;
    }

    /* renamed from: h */
    public final void m67577h() {
        C7690g.m29186T(this.f36805a).m29214D(1000L);
    }

    /* renamed from: i */
    public void m67578i(Note note, InterfaceC40499d<TData<String>> callback) {
        new C17364f(this.f36805a).m67499m(new b(callback, note), note);
    }

    /* renamed from: j */
    public void m67579j(String noteCid, InterfaceC40499d<TData<String>> callback) {
        new C17375q(this.f36805a).m67635n(new a(callback, noteCid), noteCid);
    }

    /* renamed from: k */
    public void m67580k(String noteBookCid, InterfaceC40499d<TData<String>> callback) {
        new C17368j(this.f36805a).m67539c(callback, noteBookCid);
    }

    /* renamed from: m */
    public final void m67582m() {
        C17374p.m67600h(this.f36805a).m67614r(null);
    }

    /* renamed from: p */
    public boolean m67584p() {
        return C17374p.m67600h(this.f36805a).m67613p();
    }

    /* renamed from: r */
    public List<Note> m67586r(String kw2, NoteBook mNoteBook) {
        List<Note> listM67309T = this.f62267b.m67309T(kw2, mNoteBook);
        if (listM67309T == null) {
            return null;
        }
        for (int size = listM67309T.size() - 1; size >= 0; size--) {
            Note note = listM67309T.get(size);
            if ((TextUtils.isEmpty(note.getTitle()) || !note.getTitle().contains(kw2)) && (TextUtils.isEmpty(note.getAttachTitles()) || !note.getAttachTitles().contains(kw2))) {
                ContentItems contentItems = new ContentItems(this.f36805a);
                contentItems.setContentText(note.getContent());
                String txtContentText = contentItems.getTxtContentText();
                if (TextUtils.isEmpty(txtContentText) || !txtContentText.contains(kw2)) {
                    listM67309T.remove(size);
                }
            }
        }
        return listM67309T;
    }

    /* renamed from: u */
    public List<NoteBook> m67589u(String kw2, NoteBook mNoteBook) {
        List<NoteBook> listM67202f0 = this.f62268c.m67202f0(kw2, mNoteBook);
        if (listM67202f0 == null) {
            return null;
        }
        if (!listM67202f0.isEmpty()) {
            for (NoteBook noteBook : listM67202f0) {
                int iM67181H = this.f62268c.m67181H(noteBook.getCid());
                List<NoteBook> listM67230x = this.f62268c.m67230x(noteBook.getCid());
                if (listM67230x != null && !listM67230x.isEmpty()) {
                    Iterator<NoteBook> it = listM67230x.iterator();
                    while (it.hasNext()) {
                        iM67181H += it.next().getNumCount();
                    }
                }
                noteBook.setNumCount(iM67181H);
            }
        }
        return listM67202f0;
    }

    /* renamed from: v */
    public List<NoteBook> m67590v(String kw2, NoteBook mNoteBook) {
        return mNoteBook == null ? m67589u(kw2, mNoteBook) : this.f62268c.m67204g0(mNoteBook.getCid(), kw2);
    }

    /* renamed from: y */
    public void m67593y(InterfaceC40499d callback) {
        C17367i.m67527f(this.f36805a).m67531h(callback);
    }

    public C17373o(Context mContext) {
        super(mContext);
        this.f62269d = false;
        this.f62268c = C17334f.m67173u(mContext);
        this.f62267b = C17337i.m67293t(mContext);
    }

    /* renamed from: l */
    public void m67581l() {
        if (AccountManager.m97946E().m98013d0()) {
            int iM91364c = C22775j0.m91364c(this.f36805a, "HASDEALNOTEATTACHMENT" + AccountManager.m97946E().m97969F().getPuid(), 0);
            if (!this.f62269d && iM91364c != 1) {
                C40496a.m164886b().mo31222a(new d()).mo31205b(new c());
            }
        }
    }

    /* renamed from: o */
    public void m67583o(InterfaceC40499d<Integer> jobCallback) {
        m67577h();
        C17353h.m67404p(this.f36805a).m67411r();
        m67581l();
        C17366h.m67516g(this.f36805a).m67519f(jobCallback);
    }

    /* renamed from: s */
    public List<Note> m67587s(String kw2, NoteBook noteBook) throws SQLiteException {
        if (TextUtils.isEmpty(kw2)) {
            return null;
        }
        if (noteBook != null && !TextUtils.isEmpty(noteBook.getCid())) {
            List<NoteBook> listM67193V = this.f62268c.m67193V(noteBook.getCid(), false);
            if (listM67193V != null && !listM67193V.isEmpty()) {
                listM67193V.add(0, noteBook);
                ArrayList arrayList = new ArrayList();
                Iterator<NoteBook> it = listM67193V.iterator();
                while (it.hasNext()) {
                    List<Note> listM67586r = m67586r(kw2, it.next());
                    if (listM67586r != null && !listM67586r.isEmpty()) {
                        arrayList.addAll(listM67586r);
                    }
                }
                return arrayList;
            }
            return m67586r(kw2, noteBook);
        }
        return m67586r(kw2, null);
    }

    /* renamed from: w */
    public void m67591w() {
        if (TextUtils.isEmpty(AccountManager.m97946E().m97969F().getUid())) {
            return;
        }
        m67582m();
    }
}
