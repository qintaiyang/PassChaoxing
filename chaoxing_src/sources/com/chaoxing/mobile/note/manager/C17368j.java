package com.chaoxing.mobile.note.manager;

import android.content.Context;
import android.text.TextUtils;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.dao.C17342n;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p624he.C33627c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.manager.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17368j {

    /* renamed from: a */
    public Context f62243a;

    /* renamed from: b */
    public C17334f f62244b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.manager.j$a */
    public class a implements InterfaceC40498c<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ String[] f62245a;

        public a(final String[] val$params) {
            this.f62245a = val$params;
        }

        /* renamed from: a */
        public TData<String> m67540a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<String> tDataM67538b = C17368j.this.m67538b(this.f62245a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM67538b;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TData<String> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<String> tDataM67540a = m67540a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM67540a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01a7  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TData<String> m67538b(String... params) {
        boolean z11;
        String strM135959g;
        String strOptString = null;
        if (!m67537a()) {
            return null;
        }
        NoteBook noteBookM67176C = this.f62244b.m67176C(params[0]);
        if (noteBookM67176C == null) {
            return null;
        }
        String pcid = noteBookM67176C.getPcid();
        if (TextUtils.isEmpty(pcid)) {
            pcid = "0";
        }
        String str = pcid;
        if (noteBookM67176C.getEditStatus() == 2 && noteBookM67176C.getCanSync() == 1) {
            return null;
        }
        String strM86669Ed = C21883s.m86669Ed(this.f62243a, noteBookM67176C.getCid(), noteBookM67176C.getName(), str, noteBookM67176C.getOpenedState(), noteBookM67176C.getTop(), noteBookM67176C.getSort(), noteBookM67176C.getEditStatus() == 2, noteBookM67176C.getFriendsGroupIds(), noteBookM67176C.getCircleGroupIds(), noteBookM67176C.getVersion(), noteBookM67176C.getIntroduce(), noteBookM67176C.getUsersGroupId(), noteBookM67176C.getDeptIds(), null, noteBookM67176C.getLogo(), noteBookM67176C.getAuthorName(), noteBookM67176C.getCategory());
        try {
            strM135959g = C33627c.m135959g(strM86669Ed);
            C6335d.m22919d().mo22909i("noteBookUpload", "url111==" + strM86669Ed + "---sort=" + noteBookM67176C.getSort());
            AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("response111==");
            sb2.append(strM135959g);
            abstractC6346oM22919d.mo22909i("noteBookUpload", sb2.toString());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (TextUtils.isEmpty(strM135959g)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(strM135959g);
        if (jSONObject.optInt("result", 0) != 1) {
            strOptString = jSONObject.optString("errorMsg");
            z11 = true;
            TData<String> tData = new TData<>();
            if (z11) {
            }
            return tData;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        String strOptString2 = jSONObjectOptJSONObject.optString("action");
        if (TextUtils.isEmpty(strOptString2)) {
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("notebook");
            int iOptInt = jSONObjectOptJSONObject2.optInt("version");
            long jOptLong = jSONObjectOptJSONObject2.optLong("updateTime");
            String strOptString3 = jSONObjectOptJSONObject2.optString("tag");
            if (!TextUtils.isEmpty(strOptString3)) {
                try {
                    String strOptString4 = new JSONObject(strOptString3).optString(C17342n.f61919C);
                    if (!TextUtils.isEmpty(strOptString4)) {
                        noteBookM67176C.setAuthorName(strOptString4);
                    }
                } catch (JSONException unused) {
                }
            }
            noteBookM67176C.setVersion(iOptInt);
            noteBookM67176C.setUpdateTime(jOptLong);
            this.f62244b.m67190S(noteBookM67176C);
        } else if ("update".equals(strOptString2)) {
            NoteBook noteBook = (NoteBook) C41243d.m166798a().m107935r(jSONObjectOptJSONObject.optString("notebook"), NoteBook.class);
            if (noteBook != null && !TextUtils.isEmpty(noteBook.getCid())) {
                String tag = noteBook.getTag();
                if (!TextUtils.isEmpty(tag)) {
                    try {
                        String strOptString5 = new JSONObject(tag).optString(C17342n.f61919C);
                        if (!TextUtils.isEmpty(strOptString5)) {
                            noteBookM67176C.setAuthorName(strOptString5);
                        }
                    } catch (JSONException unused2) {
                    }
                }
                this.f62244b.m67190S(noteBook);
            }
        } else if ("delete".equals(strOptString2)) {
            this.f62244b.m67197a0(noteBookM67176C);
        }
        z11 = false;
        TData<String> tData2 = new TData<>();
        if (z11) {
            tData2.setResult(1);
        } else {
            tData2.setResult(0);
            tData2.setErrorMsg(strOptString);
        }
        return tData2;
    }

    public C17368j(Context context) {
        this.f62243a = context;
        this.f62244b = C17334f.m67173u(context);
    }

    /* renamed from: a */
    public final boolean m67537a() {
        String uid = AccountManager.m97946E().m97969F().getUid();
        if (!TextUtils.isEmpty(uid) && !"guest".equals(uid)) {
            return true;
        }
        return false;
    }

    /* renamed from: c */
    public void m67539c(InterfaceC40499d<TData<String>> callback, String... params) {
        C40496a.m164886b().mo31222a(new a(params)).mo31205b(callback);
    }
}
