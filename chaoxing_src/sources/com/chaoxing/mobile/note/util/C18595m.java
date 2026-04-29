package com.chaoxing.mobile.note.util;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.dao.C17335g;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.note.manager.C17373o;
import com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.List;
import java.util.UUID;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.util.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18595m {

    /* renamed from: e */
    public static C18595m f67448e;

    /* renamed from: a */
    public int f67449a;

    /* renamed from: b */
    public String f67450b = "";

    /* renamed from: c */
    public ViewOnClickListenerC18493b0 f67451c;

    /* renamed from: d */
    public g f67452d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.m$a */
    public class a implements InterfaceC40499d<List<Note>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f67453a;

        /* renamed from: b */
        public final /* synthetic */ boolean f67454b;

        /* renamed from: c */
        public final /* synthetic */ FragmentActivity f67455c;

        /* renamed from: d */
        public final /* synthetic */ int f67456d;

        public a(final boolean val$isShowSaveDraftPmt, final boolean val$isSave, final FragmentActivity val$context, final int val$type) {
            this.f67453a = val$isShowSaveDraftPmt;
            this.f67454b = val$isSave;
            this.f67455c = val$context;
            this.f67456d = val$type;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<Note> list) {
            if (list == null || list.isEmpty()) {
                if (C18595m.this.f67452d != null) {
                    C18595m.this.f67452d.mo25897a();
                }
            } else {
                if (this.f67453a) {
                    C18595m.this.m73176j(list.get(0), this.f67456d, this.f67455c);
                    return;
                }
                if (this.f67454b) {
                    C18595m.this.m73174h(list.get(0), this.f67455c);
                }
                if (C18595m.this.f67452d != null) {
                    C18595m.this.f67452d.mo25897a();
                }
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.util.m$b */
    public class b implements InterfaceC40498c<List<Note>> {

        /* renamed from: a */
        public final /* synthetic */ FragmentActivity f67458a;

        /* renamed from: b */
        public final /* synthetic */ String f67459b;

        public b(final FragmentActivity val$context, final String val$releateId) {
            this.f67458a = val$context;
            this.f67459b = val$releateId;
        }

        /* renamed from: a */
        public List<Note> m73178a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<Note> listM67267r = C17335g.m67238p(this.f67458a.getApplicationContext()).m67267r(5, this.f67459b);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM67267r;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<Note> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<Note> listM73178a = m73178a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM73178a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.m$c */
    public class c implements ViewOnClickListenerC18493b0.a {

        /* renamed from: a */
        public final /* synthetic */ Context f67461a;

        /* renamed from: b */
        public final /* synthetic */ Note f67462b;

        public c(final Context val$context, final Note val$note) {
            this.f67461a = val$context;
            this.f67462b = val$note;
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: a */
        public void mo54128a() {
            if (C18595m.this.f67452d != null) {
                C18595m.this.f67452d.onCancel();
            }
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: b */
        public void mo54129b() {
            C18595m.this.m73174h(this.f67462b, this.f67461a);
            if (C18595m.this.f67452d != null) {
                C18595m.this.f67452d.mo25898b();
            }
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: c */
        public void mo54130c() {
            C18595m.this.m73172f(this.f67461a, this.f67462b);
            if (C18595m.this.f67452d != null) {
                C18595m.this.f67452d.mo25899c();
            }
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: d */
        public void mo54131d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.util.m$d */
    public class d implements InterfaceC40498c<Note> {

        /* renamed from: a */
        public final /* synthetic */ Context f67464a;

        /* renamed from: b */
        public final /* synthetic */ Note f67465b;

        public d(final Context val$context, final Note val$note) {
            this.f67464a = val$context;
            this.f67465b = val$note;
        }

        /* renamed from: a */
        public Note m73179a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C17335g.m67238p(this.f67464a.getApplicationContext()).m67246I(this.f67465b);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Note doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Note noteM73179a = m73179a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteM73179a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.m$e */
    public class e implements InterfaceC40499d<Note> {

        /* renamed from: a */
        public final /* synthetic */ Context f67467a;

        public e(final Context val$context) {
            this.f67467a = val$context;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Note note) {
            if (C26119y.m106919e0(this.f67467a) || note == null) {
                return;
            }
            C17373o.m67576n(this.f67467a).m67579j(note.getCid(), null);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.util.m$f */
    public class f implements InterfaceC40498c<Note> {

        /* renamed from: a */
        public final /* synthetic */ Note f67469a;

        /* renamed from: b */
        public final /* synthetic */ Context f67470b;

        public f(final Note val$note, final Context val$context) {
            this.f67469a = val$note;
            this.f67470b = val$context;
        }

        /* renamed from: a */
        public Note m73181a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f67469a.getEditorData();
            C17335g.m67238p(this.f67470b.getApplicationContext()).m67246I(this.f67469a);
            String string = UUID.randomUUID().toString();
            if (this.f67469a.getEditorData() != null) {
                this.f67469a.getEditorData().setId(string);
                this.f67469a.setEditorId(string);
            }
            this.f67469a.setCid(string);
            this.f67469a.setEditStatus(3);
            C17337i.m67293t(this.f67470b.getApplicationContext()).m67295F(this.f67469a);
            Note note = this.f67469a;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return note;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Note doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Note noteM73181a = m73181a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteM73181a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.m$g */
    public interface g {
        /* renamed from: a */
        void mo25897a();

        /* renamed from: b */
        void mo25898b();

        /* renamed from: c */
        void mo25899c();

        void onCancel();
    }

    /* renamed from: e */
    public static C18595m m73170e() {
        if (f67448e == null) {
            f67448e = new C18595m();
        }
        return f67448e;
    }

    /* renamed from: g */
    public void m73173g() {
        if (this.f67452d != null) {
            this.f67452d = null;
        }
    }

    /* renamed from: i */
    public void m73175i(g noteDraftPromtListener) {
        this.f67452d = noteDraftPromtListener;
    }

    /* renamed from: d */
    public void m73171d(FragmentActivity context, int type, String releateId, boolean isShowSaveDraftPmt, boolean isSave) {
        if (!C26117w.m106867s(releateId)) {
            C40496a.m164886b().mo31222a(new b(context, releateId)).mo31204a(context, new a(isShowSaveDraftPmt, isSave, context, type));
            return;
        }
        g gVar = this.f67452d;
        if (gVar != null) {
            gVar.mo25897a();
        }
    }

    /* renamed from: f */
    public void m73172f(Context context, Note note) {
        C40496a.m164886b().mo31222a(new d(context, note)).execute();
    }

    /* renamed from: h */
    public final void m73174h(Note note, Context context) {
        C40496a.m164886b().mo31222a(new f(note, context)).mo31205b(new e(context));
    }

    /* renamed from: j */
    public final void m73176j(final Note note, int type, Context context) {
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n == null) {
            return;
        }
        if (this.f67451c == null) {
            ViewOnClickListenerC18493b0 viewOnClickListenerC18493b0 = new ViewOnClickListenerC18493b0(context);
            this.f67451c = viewOnClickListenerC18493b0;
            if (type == 3) {
                viewOnClickListenerC18493b0.m72532h("是否保存读书笔记？");
            } else if (type == 4) {
                viewOnClickListenerC18493b0.m72532h("是否保存课堂笔记？");
            } else {
                viewOnClickListenerC18493b0.m72532h("是否保存笔记？");
            }
            this.f67451c.m72528d(context.getString(C8207R.string.note_Save));
        }
        this.f67451c.m72526b(-50384);
        this.f67451c.m72527c(new c(context, note));
        this.f67451c.showAtLocation(activityM30980n.getWindow().getDecorView(), 80, 0, 0);
    }
}
