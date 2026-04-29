package com.chaoxing.mobile.note.manager;

import android.content.Context;
import com.chaoxing.libhtmleditor.dao.C7680b;
import com.chaoxing.mobile.common.C10880b;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.dao.C17335g;
import com.chaoxing.mobile.note.dao.C17337i;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.manager.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17371m extends C10880b {

    /* renamed from: d */
    public static C17371m f62252d;

    /* renamed from: b */
    public ArrayList<InterfaceC40499d> f62253b;

    /* renamed from: c */
    public boolean f62254c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.manager.m$a */
    public class a implements InterfaceC40499d<Void> {
        public a() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Void aVoid) {
            Iterator it = C17371m.this.f62253b.iterator();
            while (it.hasNext()) {
                ((InterfaceC40499d) it.next()).onComplete(aVoid);
            }
            C17371m.this.f62254c = false;
            C17371m.this.f62253b.clear();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            Iterator it = C17371m.this.f62253b.iterator();
            while (it.hasNext()) {
                ((InterfaceC40499d) it.next()).onError(throwable);
            }
            C17371m.this.f62254c = false;
            C17371m.this.f62253b.clear();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.manager.m$b */
    public class b implements InterfaceC40498c<Void> {
        public b() {
        }

        /* renamed from: a */
        public Void m67559a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C17371m.this.f62254c = true;
            List<Note> listM67331r = C17337i.m67293t(C17371m.this.f36805a).m67331r(5);
            if (listM67331r != null && !listM67331r.isEmpty()) {
                for (Note note : listM67331r) {
                    note.getEditorData();
                    String cid = note.getCid();
                    if (!C26117w.m106867s(cid) && cid.startsWith("caogao_")) {
                        note.setCid(cid.replace("caogao_", ""));
                        if (note.getEditorData() != null) {
                            note.getEditorData().setId(note.getCid());
                            note.setEditorId(note.getCid());
                        }
                    }
                    C17335g.m67238p(C17371m.this.f36805a).m67245H(note);
                    C17337i.m67293t(C17371m.this.f36805a).m67306Q(cid);
                }
            }
            C17335g.m67238p(C17371m.this.f36805a).m67258h();
            List<Note> listM67330q = C17337i.m67293t(C17371m.this.f36805a).m67330q();
            if (listM67330q != null && !listM67330q.isEmpty()) {
                for (Note note2 : listM67330q) {
                    if (note2.getEditorData() == null && !C26117w.m106852d(note2.getCid(), note2.getEditorId()) && C7680b.m29062k(C17371m.this.f36805a).m29068j(note2.getCid()) != null) {
                        note2.setEditorId(note2.getCid());
                        C17337i.m67293t(C17371m.this.f36805a).m67315Z(note2, note2.getCid());
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM67559a = m67559a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM67559a;
        }
    }

    /* renamed from: j */
    public static synchronized C17371m m67556j(Context context) {
        try {
            if (f62252d == null) {
                f62252d = new C17371m(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f62252d;
    }

    /* renamed from: k */
    public void m67557k(InterfaceC40499d<Void> jobCallback) {
        this.f62253b.add(jobCallback);
        if (this.f62254c) {
            return;
        }
        C40496a.m164886b().mo31222a(new b()).mo31205b(new a());
    }

    public C17371m(Context mContext) {
        super(mContext);
        this.f62253b = new ArrayList<>();
        this.f62254c = false;
    }
}
