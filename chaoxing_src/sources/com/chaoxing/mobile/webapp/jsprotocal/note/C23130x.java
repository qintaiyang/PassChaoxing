package com.chaoxing.mobile.webapp.jsprotocal.note;

import android.app.Activity;
import android.content.Intent;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.note.InterfaceC17299a;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.p238ui.CreateNoteActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p294to.TData;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import de.C32518b;
import de.C32535s;
import org.json.JSONException;
import org.json.JSONObject;
import p047bk.C2986a;
import p548ek.C32825f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_COOPERATE_EDITOR")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.note.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23130x extends AbstractC22898a {

    /* renamed from: r */
    public static final int f85297r = 1004;

    /* renamed from: k */
    public boolean f85298k;

    /* renamed from: l */
    public String f85299l;

    /* renamed from: m */
    public String f85300m;

    /* renamed from: n */
    public boolean f85301n;

    /* renamed from: o */
    public int f85302o;

    /* renamed from: p */
    public int f85303p;

    /* renamed from: q */
    public String f85304q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.note.x$a */
    public class a implements Observer<C32518b<TData<NoteBook>>> {
        public a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoteBook>> apiResponse) {
            if (apiResponse.m132375f()) {
                C23130x.this.f85298k = true;
                return;
            }
            if (apiResponse.m132376g()) {
                C23130x.this.f85298k = false;
                TData<NoteBook> tData = apiResponse.f125855c;
                if (tData != null) {
                    C23130x.this.m92662J(tData);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                C23130x.this.f85298k = false;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.note.x$b */
    public class b implements Observer<NoteBook> {
        public b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(NoteBook noteBook) {
            C23130x.this.m92660H(noteBook);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.note.x$c */
    public class c implements Observer<NoteBook> {
        public c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(NoteBook noteBook) {
            C23130x.this.m92660H(noteBook);
        }
    }

    /* renamed from: H */
    public void m92660H(NoteBook noteBook) {
        Intent intent = new Intent(m91909j(), (Class<?>) CreateNoteActivity.class);
        if (!C26117w.m106867s(this.f85300m)) {
            intent.putExtra("content", this.f85300m);
        }
        if (!C26117w.m106867s(this.f85299l)) {
            intent.putExtra(NewCommonHtmlEditorFragment.f25584f2, this.f85299l);
        }
        intent.putExtra("noteBook", noteBook);
        intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, true);
        intent.putExtra(NewCommonHtmlEditorFragment.f25582e2, this.f85301n);
        intent.putExtra(NewCommonHtmlEditorFragment.f25600q1, this.f85304q);
        intent.putExtra("needReturnData", this.f85303p == 1);
        intent.putExtra("useNewEditor", true);
        m91904D(intent, 1004);
    }

    /* renamed from: I */
    public final void m92661I(String tag) {
        if (this.f85298k) {
            return;
        }
        ((InterfaceC17299a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC17299a.class)).m66985c(C21883s.m87200p4(this.f85302o + "", tag)).observe(m91910k(), new a());
    }

    /* renamed from: J */
    public void m92662J(TData<NoteBook> data) {
        NoteBook data2;
        if (data == null || data.getResult() != 1) {
            data2 = null;
        } else {
            data2 = data.getData();
            if (data2 != null) {
                C32825f.m133578j().m133580B(this.f84530a.getApplicationContext(), data2, true).observe((LifecycleOwner) this.f84530a, new b());
                return;
            }
        }
        if (data2 == null) {
            C32825f.m133578j().m133591i(this.f84530a.getApplicationContext(), NoteBook.SHARE_TO_PERSONAL).observe((LifecycleOwner) this.f84530a, new c());
        } else {
            m92660H(data2);
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        if (requestCode == 1004 && data != null && resultCode == -1) {
            String stringExtra = data.getStringExtra("noteCid");
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("cid", stringExtra);
                m91916q(jSONObject.toString());
            } catch (Exception unused) {
            }
            C6335d.m22919d().mo22909i("CLIENT_OPEN_COOPERATE_EDITOR", stringExtra);
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C26117w.m106867s(value)) {
            m92662J(null);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            this.f85302o = jSONObject.optInt("type", 0);
            String strOptString = jSONObject.optString("tag", "");
            this.f85299l = jSONObject.optString("title");
            this.f85300m = jSONObject.optString("content");
            this.f85301n = jSONObject.optBoolean(NewCommonHtmlEditorFragment.f25582e2);
            this.f85303p = jSONObject.optInt("needReturnData", 1);
            this.f85304q = jSONObject.optString(NewCommonHtmlEditorFragment.f25600q1, "");
            if (this.f85302o > 0) {
                m92661I(strOptString);
            } else {
                m92662J(null);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public C23130x(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }
}
