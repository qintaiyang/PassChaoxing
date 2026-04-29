package com.chaoxing.mobile.webapp.jsprotocal.group;

import android.app.Activity;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.branch.C14123t;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.mobile.webapp.jsprotocal.C23017d;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = C23017d.f84935h)
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.group.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23049a extends AbstractC22898a {

    /* renamed from: k */
    public C14123t.a f85105k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.group.a$a */
    public class a implements C14123t.a {
        public a() {
        }

        @Override // com.chaoxing.mobile.group.branch.C14123t.a
        /* renamed from: a */
        public void mo34962a(List<Group> selectedGroup) {
            C23049a.this.m92508H(selectedGroup);
        }

        @Override // com.chaoxing.mobile.group.branch.C14123t.a
        /* renamed from: b */
        public void mo34963b(List<Group> selectedGroup, List<Topic> selectedTopic, List<TopicFolder> selectedFolder, List<Group> otherGroup) {
            if (selectedGroup == null || selectedGroup.size() <= 0) {
                return;
            }
            C23049a.this.m92508H(selectedGroup);
        }
    }

    /* renamed from: G */
    public final void m92507G(String json) {
        try {
            int iOptInt = new JSONObject(json).optInt("maxSelectLimitCount");
            C14123t.m54263b().m54276n(this.f85105k);
            C14123t.m54265g(this.f84530a, null, iOptInt);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: H */
    public void m92508H(List<Group> selectedGroup) {
        if (selectedGroup == null) {
            return;
        }
        try {
            String strM107913D = C41243d.m166798a().m107913D(selectedGroup);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("selectInfo", strM107913D);
            m91916q(jSONObject.toString());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C23049a(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85105k = new a();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C26117w.m106865q(value)) {
            return;
        }
        m92507G(value);
    }
}
