package com.chaoxing.mobile.webapp.jsprotocal.note;

import android.app.Activity;
import android.content.Intent;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.p238ui.NoteListResultFragment;
import com.chaoxing.mobile.note.p238ui.ShareNoteListActivity;
import com.chaoxing.mobile.note.util.C18590h;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p294to.TData;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import de.C32518b;
import org.json.JSONException;
import org.json.JSONObject;
import p548ek.C32825f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_NOTE_FOLDER_BYTYPE")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.note.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23123q extends AbstractC22898a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.note.q$a */
    public class a implements Observer<C32518b<TData<NoteBook>>> {

        /* renamed from: a */
        public final /* synthetic */ int f85282a;

        /* renamed from: b */
        public final /* synthetic */ int f85283b;

        public a(final int val$type, final int val$listType) {
            this.f85282a = val$type;
            this.f85283b = val$listType;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoteBook>> tDataApiResponse) {
            TData<NoteBook> tData;
            NoteBook data;
            if (tDataApiResponse.m132376g()) {
                if (!C26119y.m106919e0(C23123q.this.f84530a) && (tData = tDataApiResponse.f125855c) != null && tData.getResult() == 1 && (data = tData.getData()) != null) {
                    C23123q.this.m92654M(this.f85282a, this.f85283b, data);
                    return;
                }
                return;
            }
            tDataApiResponse.m132373d();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.note.q$b */
    public class b implements Observer<NoteBook> {

        /* renamed from: a */
        public final /* synthetic */ int f85285a;

        /* renamed from: b */
        public final /* synthetic */ int f85286b;

        public b(final int val$type, final int val$listType) {
            this.f85285a = val$type;
            this.f85286b = val$listType;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(NoteBook noteBook) {
            int i11 = this.f85285a;
            if (i11 == 3) {
                C22775j0.m91371j(C23123q.this.f84530a, NoteBook.MY_RESUME_CID, noteBook.getCid());
            } else if (i11 == 4) {
                C22775j0.m91371j(C23123q.this.f84530a, NoteBook.MY_WORKS_CID, noteBook.getCid());
            }
            C23123q.this.m92653L(noteBook, this.f85286b);
        }
    }

    /* renamed from: L */
    public final void m92653L(NoteBook noteBook, int listType) {
        if (listType != 1) {
            if (listType == 2) {
                NoteListResultFragment.m70746Ya(this.f84530a, noteBook);
            }
        } else {
            Intent intent = new Intent(this.f84530a, (Class<?>) ShareNoteListActivity.class);
            intent.putExtra("noteBook", noteBook);
            intent.putExtra(C10883e.f36843a, C10883e.f36826J);
            this.f84530a.startActivity(intent);
        }
    }

    /* renamed from: K */
    public final void m92652K(int type, int listType) {
        C18590h.m73078c((LifecycleOwner) this.f84530a, type, "", new a(type, listType));
    }

    public C23123q(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: M */
    public void m92654M(int type, int listType, NoteBook noteBook) {
        C32825f.m133578j().m133580B(this.f84530a.getApplicationContext(), noteBook, true).observe((LifecycleOwner) this.f84530a, new b(type, listType));
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (!C26117w.m106865q(value)) {
            try {
                JSONObject jSONObject = new JSONObject(value);
                int iOptInt = jSONObject.optInt("type");
                int iOptInt2 = jSONObject.optInt("listType", 1);
                if (iOptInt == 0) {
                    return;
                }
                m92652K(iOptInt, iOptInt2);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }
}
