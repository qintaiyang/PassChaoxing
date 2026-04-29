package com.chaoxing.mobile.webapp.jsprotocal.note;

import android.app.Activity;
import android.content.Intent;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import ax.C2815a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.note.InterfaceC17299a;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.dao.C17335g;
import com.chaoxing.mobile.note.p238ui.CreateNoteActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p294to.TData;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import de.C32518b;
import de.C32535s;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p047bk.C2986a;
import p1063wv.C41243d;
import p548ek.C32825f;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_WRITE_NOTE_COMMON")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.note.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23131y extends AbstractC22898a {

    /* renamed from: z */
    public static final int f85308z = 1005;

    /* renamed from: k */
    public boolean f85309k;

    /* renamed from: l */
    public C17334f f85310l;

    /* renamed from: m */
    public C17335g f85311m;

    /* renamed from: n */
    public int f85312n;

    /* renamed from: o */
    public int f85313o;

    /* renamed from: p */
    public int f85314p;

    /* renamed from: q */
    public int f85315q;

    /* renamed from: r */
    public int f85316r;

    /* renamed from: s */
    public String f85317s;

    /* renamed from: t */
    public String f85318t;

    /* renamed from: u */
    public ArrayList<Attachment> f85319u;

    /* renamed from: v */
    public int f85320v;

    /* renamed from: w */
    public int f85321w;

    /* renamed from: x */
    public int f85322x;

    /* renamed from: y */
    public String f85323y;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.note.y$a */
    public class a extends C2815a<ArrayList<Attachment>> {
        public a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.note.y$b */
    public class b implements Observer<C32518b<TData<NoteBook>>> {
        public b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoteBook>> apiResponse) {
            if (apiResponse.m132375f()) {
                C23131y.this.f85309k = true;
                return;
            }
            if (apiResponse.m132376g()) {
                C23131y.this.f85309k = false;
                TData<NoteBook> tData = apiResponse.f125855c;
                if (tData != null) {
                    C23131y.this.m92669J(tData);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                C23131y.this.f85309k = false;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.note.y$c */
    public class c implements Observer<NoteBook> {
        public c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(NoteBook noteBook) {
            C23131y.this.m92668H(noteBook);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.note.y$d */
    public class d implements Observer<NoteBook> {
        public d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(NoteBook noteBook) {
            C23131y.this.m92668H(noteBook);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.note.y$e */
    public class e implements Observer<List<Note>> {
        public e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<Note> list) {
            int i11 = (list == null || list.isEmpty()) ? 0 : 1;
            C23131y.this.m91917r("CLIENT_NOTE_CHECK_DRAFT", "{\"has_draft\":" + i11 + C37850f.f139769d);
        }
    }

    /* renamed from: I */
    private void m92667I(String tag) {
        if (this.f85309k) {
            return;
        }
        ((InterfaceC17299a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC17299a.class)).m66985c(C21883s.m87200p4(this.f85312n + "", tag)).observe(m91910k(), new b());
    }

    /* renamed from: H */
    public void m92668H(NoteBook noteBook) {
        Intent intent = new Intent(this.f84530a, (Class<?>) CreateNoteActivity.class);
        ArrayList<Attachment> arrayList = this.f85319u;
        if (arrayList != null) {
            intent.putExtra("listAttachment", arrayList);
        }
        intent.putExtra("noteBook", noteBook);
        intent.putExtra("showNoteDetail", this.f85320v == 1);
        intent.putExtra("releateId", this.f85317s);
        intent.putExtra("canChangeFolder", this.f85313o == 0);
        intent.putExtra("isSaveDraft", this.f85314p == 0);
        intent.putExtra("isShowSaveDraftPmt", this.f85315q == 0);
        intent.putExtra("isReadNoteDraft", this.f85316r == 1);
        intent.putExtra("needReturnData", this.f85321w == 1);
        intent.putExtra("other", this.f85318t);
        intent.putExtra("useNewEditor", true);
        int i11 = this.f85322x;
        if (i11 > 0) {
            intent.putExtra("resourcesType", i11);
            intent.putExtra("resourcesId", this.f85323y);
        }
        m91910k().startActivityForResult(intent, 1005);
    }

    /* renamed from: J */
    public void m92669J(TData<NoteBook> data) {
        NoteBook data2;
        if (data == null || data.getResult() != 1) {
            data2 = null;
        } else {
            data2 = data.getData();
            if (data2 != null) {
                C32825f.m133578j().m133580B(this.f84530a.getApplicationContext(), data2, true).observe((LifecycleOwner) this.f84530a, new c());
                return;
            }
        }
        if (data2 == null) {
            C32825f.m133578j().m133591i(this.f84530a.getApplicationContext(), "").observe((LifecycleOwner) this.f84530a, new d());
        } else {
            m92668H(data2);
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        if (requestCode == 1005) {
            if (resultCode != -1 || data == null) {
                if (!C26117w.m106867s(this.f85317s)) {
                    C32825f.m133578j().m133595n(this.f84530a.getApplicationContext(), this.f85317s).observe((LifecycleOwner) this.f84530a, new e());
                    return;
                }
                m91917r("CLIENT_NOTE_CHECK_DRAFT", "{\"has_draft\":0" + C37850f.f139769d);
                return;
            }
            Attachment attachment = (Attachment) data.getParcelableExtra("noteAttachment");
            if (attachment == null || attachment.getAtt_note() == null) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("cid", attachment.getAtt_note().getCid());
                jSONObject.put("title", attachment.getAtt_note().getTitle());
                m91916q(jSONObject.toString());
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C26117w.m106865q(value)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            int iOptInt = jSONObject.optInt("type", 0);
            this.f85312n = iOptInt;
            if (iOptInt == 0) {
                return;
            }
            this.f85313o = jSONObject.optInt("changeFile", 0);
            this.f85314p = jSONObject.optInt("saveDarft", 0);
            this.f85315q = jSONObject.optInt("showSaveDraftPmt", 0);
            this.f85316r = jSONObject.optInt("readNoteDraft", 0);
            this.f85317s = jSONObject.optString("releateId", "");
            this.f85320v = jSONObject.optInt("showNoteDetail", 0);
            this.f85321w = jSONObject.optInt("needReturnData", 0);
            String strOptString = jSONObject.optString("quoteInfo", "");
            this.f85318t = jSONObject.optString("other", "");
            String strOptString2 = jSONObject.optString("tag", "");
            this.f85322x = jSONObject.optInt("resourcesType", 0);
            this.f85323y = jSONObject.optString("resourcesId", null);
            if (!C26117w.m106867s(strOptString)) {
                this.f85319u = (ArrayList) C41243d.m166798a().m107936s(strOptString, new a().m2969g());
            }
            m92667I(strOptString2);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public C23131y(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85310l = C17334f.m67173u(this.f84530a);
        this.f85311m = C17335g.m67238p(this.f84530a);
    }
}
