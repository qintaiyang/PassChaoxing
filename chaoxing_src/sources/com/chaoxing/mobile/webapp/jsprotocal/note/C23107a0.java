package com.chaoxing.mobile.webapp.jsprotocal.note;

import android.app.Activity;
import android.content.Intent;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.bean.SubjectSettings;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.dao.C17335g;
import com.chaoxing.mobile.note.p238ui.CreateNoteActivity;
import com.chaoxing.mobile.note.util.C18590h;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p294to.TData;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import de.C32518b;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p548ek.C32825f;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_WRITE_READNOTE")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.note.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23107a0 extends AbstractC22898a {

    /* renamed from: n */
    public static final int f85258n = 1004;

    /* renamed from: k */
    public C17334f f85259k;

    /* renamed from: l */
    public C17335g f85260l;

    /* renamed from: m */
    public String f85261m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.note.a0$a */
    public class a implements Observer<C32518b<TData<NoteBook>>> {

        /* renamed from: a */
        public final /* synthetic */ String f85262a;

        public a(final String val$value) {
            this.f85262a = val$value;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoteBook>> tDataApiResponse) {
            if (tDataApiResponse.m132376g() && !C26119y.m106919e0(C23107a0.this.f84530a)) {
                C23107a0.this.m92625J(this.f85262a, tDataApiResponse.f125855c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.note.a0$b */
    public class b implements Observer<NoteBook> {

        /* renamed from: a */
        public final /* synthetic */ String f85264a;

        public b(final String val$value) {
            this.f85264a = val$value;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(NoteBook noteBook) {
            C23107a0.this.m92624H(this.f85264a, noteBook);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.note.a0$c */
    public class c implements Observer<NoteBook> {

        /* renamed from: a */
        public final /* synthetic */ String f85266a;

        public c(final String val$value) {
            this.f85266a = val$value;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(NoteBook noteBook) {
            C23107a0.this.m92624H(this.f85266a, noteBook);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.note.a0$d */
    public class d implements Observer<List<Note>> {
        public d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<Note> list) {
            int i11 = (list == null || list.isEmpty()) ? 0 : 1;
            C23107a0.this.m91917r("CLIENT_NOTE_CHECK_DRAFT", "{\"has_draft\":" + i11 + C37850f.f139769d);
        }
    }

    /* renamed from: H */
    public void m92624H(String value, NoteBook noteBook) {
        SubjectSettings settings;
        Attachment attachmentM51862w = C13449m.m51862w(value, 3);
        if (attachmentM51862w == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(attachmentM51862w);
        Intent intent = new Intent(this.f84530a, (Class<?>) CreateNoteActivity.class);
        intent.putExtra("listAttachment", arrayList);
        intent.putExtra("noteBook", noteBook);
        intent.putExtra("showNoteDetail", true);
        intent.putExtra("useNewEditor", true);
        if (attachmentM51862w.getAtt_subject() == null || (settings = attachmentM51862w.getAtt_subject().getSettings()) == null) {
            return;
        }
        String otherConfig = settings.getOtherConfig();
        if (C26117w.m106867s(otherConfig)) {
            return;
        }
        try {
            String strOptString = new JSONObject(otherConfig).optString("id", "");
            this.f85261m = strOptString;
            if (C26117w.m106867s(strOptString)) {
                return;
            }
            intent.putExtra("releateId", strOptString);
            intent.putExtra(C10883e.f36843a, C10883e.f36836T);
            intent.putExtra("isSaveDraft", true);
            intent.putExtra("isShowSaveDraftPmt", false);
            intent.putExtra("isReadNoteDraft", true);
            m91910k().startActivityForResult(intent, 1004);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: I */
    private void m92623I(final String value) {
        C18590h.m73078c((LifecycleOwner) this.f84530a, 11, "", new a(value));
    }

    /* renamed from: J */
    public void m92625J(String value, TData<NoteBook> data) {
        NoteBook data2;
        if (data == null || data.getResult() != 1) {
            data2 = null;
        } else {
            data2 = data.getData();
            if (data2 != null) {
                C32825f.m133578j().m133580B(this.f84530a.getApplicationContext(), data2, true).observe((LifecycleOwner) this.f84530a, new b(value));
                return;
            }
        }
        if (data2 == null) {
            C32825f.m133578j().m133591i(this.f84530a.getApplicationContext(), "").observe((LifecycleOwner) this.f84530a, new c(value));
        } else {
            m92624H(value, data2);
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        if (requestCode == 1004) {
            if (!C26117w.m106867s(this.f85261m)) {
                C32825f.m133578j().m133595n(this.f84530a.getApplicationContext(), this.f85261m).observe((LifecycleOwner) this.f84530a, new d());
                return;
            }
            m91917r("CLIENT_NOTE_CHECK_DRAFT", "{\"has_draft\":0" + C37850f.f139769d);
        }
    }

    public C23107a0(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85261m = "";
        this.f85259k = C17334f.m67173u(this.f84530a);
        this.f85260l = C17335g.m67238p(this.f84530a);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C26117w.m106865q(value)) {
            return;
        }
        m92623I(value);
    }
}
