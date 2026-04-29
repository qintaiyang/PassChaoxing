package com.chaoxing.mobile.webapp.jsprotocal.notice;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.util.C18599q;
import com.chaoxing.mobile.notify.p239ui.CreateNoticeEditorActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26119y;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_SEND_SUMMARY")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.notice.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23145m extends AbstractC22898a {

    /* renamed from: k */
    public static final int f85371k = 1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.notice.m$a */
    public class a implements Observer<NoteBook> {

        /* renamed from: a */
        public final /* synthetic */ String f85372a;

        /* renamed from: b */
        public final /* synthetic */ String f85373b;

        public a(final String val$sends, final String val$toccs) {
            this.f85372a = val$sends;
            this.f85373b = val$toccs;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable NoteBook noteBook) {
            if (C26119y.m106919e0(C23145m.this.m91909j())) {
                return;
            }
            String cid = (noteBook == null || TextUtils.equals("-1", noteBook.getCid()) || TextUtils.isEmpty(noteBook.getCid())) ? null : noteBook.getCid();
            Intent intent = new Intent(C23145m.this.f84530a, (Class<?>) CreateNoticeEditorActivity.class);
            if (cid != null) {
                intent.putExtra("noteBookCid", cid);
            }
            intent.putExtra("sends", this.f85372a);
            intent.putExtra("toccs", this.f85373b);
            intent.putExtra(C10883e.f36843a, C10883e.f36870n0);
            C23145m.this.m91910k().startActivityForResult(intent, 1);
        }
    }

    public C23145m(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: H */
    public final void m92706H(String value) {
        if (TextUtils.isEmpty(value)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            C18599q.m73206J(jSONObject.optInt("noteBookType"), this.f84530a, new a(jSONObject.optString("sends"), jSONObject.optString("toccs")));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        super.mo88545a(requestCode, resultCode, data);
        if (requestCode == 1 && resultCode == -1) {
            this.f84533d.m106554x("CLIENT_REFRESH_EVENT");
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m92706H(value);
    }
}
