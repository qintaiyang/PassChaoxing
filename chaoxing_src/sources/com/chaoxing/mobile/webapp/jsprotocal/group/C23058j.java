package com.chaoxing.mobile.webapp.jsprotocal.group;

import android.app.Activity;
import android.os.Parcelable;
import bf.C2967t;
import com.chaoxing.mobile.group.bean.LearnCommMenu;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tf.C40280b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_SHOW_MENU")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.group.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23058j extends AbstractC22898a {

    /* renamed from: k */
    public List<Parcelable> f85135k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.group.j$a */
    public class a implements C40280b.g {
        public a() {
        }

        @Override // tf.C40280b.g
        /* renamed from: a */
        public void mo92536a(Parcelable item) {
            try {
                if (item instanceof LearnCommMenu) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(C2967t.f3099j, ((LearnCommMenu) item).getOperateType());
                    C23058j.this.m91916q(jSONObject.toString());
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }

        @Override // tf.C40280b.g
        public void onCancel() {
        }
    }

    /* renamed from: H */
    private void m92534H(String value) {
        if (C26117w.m106865q(value)) {
            return;
        }
        try {
            List<Parcelable> list = this.f85135k;
            if (list != null && list.size() > 0) {
                this.f85135k.clear();
            }
            JSONArray jSONArrayOptJSONArray = new JSONObject(value).optJSONArray("menu");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i11);
                    if (jSONObjectOptJSONObject != null) {
                        LearnCommMenu learnCommMenu = new LearnCommMenu();
                        learnCommMenu.setShowName(jSONObjectOptJSONObject.optString("showName", ""));
                        learnCommMenu.setOperateType(jSONObjectOptJSONObject.optString(C2967t.f3099j, ""));
                        learnCommMenu.setLogoUrl(jSONObjectOptJSONObject.optString("logoUrl", ""));
                        this.f85135k.add(learnCommMenu);
                    }
                }
            }
            List<Parcelable> list2 = this.f85135k;
            if (list2 == null || list2.size() <= 0) {
                return;
            }
            m92535G(this.f85135k);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: G */
    public final void m92535G(List<Parcelable> pList) {
        C40280b c40280b = new C40280b();
        c40280b.m163584g(this.f84530a, pList);
        c40280b.m163593p(m91909j().getWindow().getCurrentFocus());
        c40280b.m163592o(new a());
    }

    public C23058j(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85135k = new ArrayList();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m92534H(value);
    }
}
