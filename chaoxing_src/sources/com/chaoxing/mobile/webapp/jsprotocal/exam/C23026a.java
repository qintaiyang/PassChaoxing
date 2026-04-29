package com.chaoxing.mobile.webapp.jsprotocal.exam;

import android.app.Activity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.note.C17353h;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.dao.C17335g;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.note.manager.C17373o;
import com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.List;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;
import p509d9.C32466b;
import p548ek.C32825f;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_CHECK_URL_TYPE")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.exam.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23026a extends AbstractC22898a {

    /* renamed from: p */
    public static final String f85031p = "id_exam_webview";

    /* renamed from: k */
    public int f85032k;

    /* renamed from: l */
    public String f85033l;

    /* renamed from: m */
    public C17335g f85034m;

    /* renamed from: n */
    public C17337i f85035n;

    /* renamed from: o */
    public ViewOnClickListenerC18493b0 f85036o;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.exam.a$a */
    public class a implements Observer<List<Note>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f85037a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f85038b;

        public a(final MediatorLiveData val$mediatorLiveData, final LiveData val$liveData) {
            this.f85037a = val$mediatorLiveData;
            this.f85038b = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<Note> notes) {
            this.f85037a.removeSource(this.f85038b);
            if (notes == null || notes.isEmpty()) {
                this.f85037a.postValue(Boolean.TRUE);
            } else {
                C23026a.this.m92459T(notes.get(0));
                this.f85037a.postValue(Boolean.FALSE);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.exam.a$b */
    public class b implements ViewOnClickListenerC18493b0.a {

        /* renamed from: a */
        public final /* synthetic */ Note f85040a;

        public b(final Note val$note) {
            this.f85040a = val$note;
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: b */
        public void mo54129b() {
            C23026a.this.m92457R(this.f85040a);
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: c */
        public void mo54130c() {
            C23026a.this.m92458S(this.f85040a);
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: a */
        public void mo54128a() {
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: d */
        public void mo54131d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.exam.a$c */
    public class c implements Observer<Void> {

        /* renamed from: a */
        public final /* synthetic */ Note f85042a;

        public c(final Note val$note) {
            this.f85042a = val$note;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Void unused) {
            if (this.f85042a != null) {
                C17353h.m67404p(C23026a.this.f84530a.getApplicationContext()).m67411r();
            }
            C23026a.this.f85032k = 0;
            C23026a.this.f85033l = "";
            C23026a.this.f84530a.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.exam.a$d */
    public class d implements InterfaceC40499d<Note> {
        public d() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Note note) {
            if (note != null) {
                C17373o.m67576n(C23026a.this.f84530a).m67579j(note.getCid(), null);
            }
            C23026a.this.f85032k = 0;
            C23026a.this.f85033l = "";
            C23026a.this.f84530a.finish();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.exam.a$e */
    public class e implements InterfaceC40498c<Note> {

        /* renamed from: a */
        public final /* synthetic */ Note f85045a;

        public e(final Note val$note) {
            this.f85045a = val$note;
        }

        /* renamed from: a */
        public Note m92463a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f85045a.getEditorData();
            C23026a.this.f85034m.m67249L(this.f85045a);
            String string = UUID.randomUUID().toString();
            if (this.f85045a.getEditorData() != null) {
                this.f85045a.getEditorData().setId(string);
                this.f85045a.setEditorId(string);
            }
            this.f85045a.setCid(string);
            this.f85045a.setEditStatus(3);
            C23026a.this.f85035n.m67295F(this.f85045a);
            Note note = this.f85045a;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return note;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Note doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Note noteM92463a = m92463a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteM92463a;
        }
    }

    /* renamed from: Q */
    public LiveData<Boolean> m92456Q() {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        LiveData<List<Note>> liveDataM133595n = C32825f.m133578j().m133595n(this.f84530a.getApplicationContext(), this.f85033l);
        mediatorLiveData.addSource(liveDataM133595n, new a(mediatorLiveData, liveDataM133595n));
        return mediatorLiveData;
    }

    /* renamed from: T */
    public final void m92459T(final Note note) {
        if (this.f85036o == null) {
            ViewOnClickListenerC18493b0 viewOnClickListenerC18493b0 = new ViewOnClickListenerC18493b0(this.f84530a);
            this.f85036o = viewOnClickListenerC18493b0;
            viewOnClickListenerC18493b0.m72532h("是否保存读书笔记？");
            this.f85036o.m72528d(this.f84530a.getString(C8207R.string.note_Save));
        }
        this.f85036o.m72527c(new b(note));
        this.f85036o.showAtLocation(this.f84536g, 80, 0, 0);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a
    /* renamed from: h */
    public LiveData<Boolean> mo91907h() {
        return (this.f85032k != 3 || C26117w.m106867s(this.f85033l)) ? super.mo91907h() : m92456Q();
    }

    public C23026a(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85033l = "";
        this.f85034m = C17335g.m67238p(activity);
        this.f85035n = C17337i.m67293t(this.f84530a);
    }

    /* renamed from: R */
    public final void m92457R(Note note) {
        C40496a.m164886b().mo31222a(new e(note)).mo31204a((LifecycleOwner) this.f84530a, new d());
    }

    /* renamed from: S */
    public void m92458S(Note note) {
        C32825f.m133578j().m133602u(this.f84530a.getApplicationContext(), note, false).observe((LifecycleOwner) this.f84530a, new c(note));
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        super.destory();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (!C26117w.m106865q(value)) {
            WebClient webClient = this.f84533d;
            if (webClient != null) {
                webClient.m106527J(value);
            }
            try {
                JSONObject jSONObject = new JSONObject(value);
                this.f85032k = jSONObject.optInt("urlType");
                this.f85033l = jSONObject.optString("relateId");
                if (this.f85032k == 101 && C32466b.m132284e(m91909j())) {
                    m91909j().setRequestedOrientation(0);
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }
}
