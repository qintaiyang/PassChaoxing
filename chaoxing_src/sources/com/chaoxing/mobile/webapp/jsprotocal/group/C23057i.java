package com.chaoxing.mobile.webapp.jsprotocal.group;

import android.R;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.loader.app.LoaderManager;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.branch.C14123t;
import com.chaoxing.mobile.group.p230ui.C15859d2;
import com.chaoxing.mobile.group.p230ui.C15864e2;
import com.chaoxing.mobile.group.p230ui.CreateTopicActivityNew;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import java.util.List;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_ADDTO_GROUP")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.group.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23057i extends AbstractC22898a {

    /* renamed from: n */
    public static final int f85128n = 65365;

    /* renamed from: k */
    public LoaderManager f85129k;

    /* renamed from: l */
    public Group f85130l;

    /* renamed from: m */
    public C14123t.a f85131m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.group.i$a */
    public class a implements C15859d2.b {
        public a() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15859d2.b
        /* renamed from: a */
        public void mo53604a(TData data) {
            C23057i.this.f84533d.m106547q();
            C23057i c23057i = C23057i.this;
            c23057i.m92533M(c23057i.f85130l, data);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15859d2.b
        public void onStart() {
            C23057i.this.f84533d.m106529L("正在加入小组...");
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15859d2.b
        /* renamed from: b */
        public void mo53605b(String failedMessage) {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15859d2.b
        public void onFinish() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15859d2.b
        public void onSuccess() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.group.i$b */
    public class b implements C15864e2.e {
        public b() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15864e2.e
        /* renamed from: a */
        public void mo53606a(TData<String> data) {
            if (C23057i.this.f84533d == null || C23057i.this.m91909j() == null || C23057i.this.m91909j().isFinishing()) {
                return;
            }
            C23057i.this.f84533d.m106547q();
            C23057i c23057i = C23057i.this;
            c23057i.m92533M(c23057i.f85130l, data);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15864e2.e
        /* renamed from: e */
        public void mo53609e(String failedMessage) {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15864e2.e
        /* renamed from: c */
        public void mo53607c() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15864e2.e
        public void onRequestStart() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15864e2.e
        /* renamed from: d */
        public void mo53608d(Group group, String msg) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.group.i$c */
    public class c implements C14123t.a {
        public c() {
        }

        @Override // com.chaoxing.mobile.group.branch.C14123t.a
        /* renamed from: a */
        public void mo34962a(List<Group> selectedGroup) {
            if (!selectedGroup.isEmpty()) {
                Group group = selectedGroup.get(0);
                if (group.getIsFolder() == 1) {
                    group.getId();
                }
            }
        }

        @Override // com.chaoxing.mobile.group.branch.C14123t.a
        /* renamed from: b */
        public void mo34963b(List<Group> selectedGroup, List<Topic> selectedTopic, List<TopicFolder> selectedFolder, List<Group> otherGroup) {
            if (!selectedGroup.isEmpty()) {
                Group group = selectedGroup.get(0);
                if (group.getIsFolder() == 1) {
                    group.getId();
                }
            }
        }
    }

    /* renamed from: N */
    private void m92532N() {
        Group group = this.f85130l;
        if (group == null || group.getId() == null || this.f85130l.getStatus_join() == 1) {
            return;
        }
        C15859d2 c15859d2M61111h = C15859d2.m61111h(this.f84530a, this.f85130l, this.f85129k, 65365);
        c15859d2M61111h.m61116j(new a());
        c15859d2M61111h.m61114f(this.f84530a.getWindow().getDecorView().findViewById(R.id.content).getRootView(), new b());
    }

    /* renamed from: M */
    public final void m92533M(Group group, TData<String> data) {
        try {
            JSONObject jSONObject = new JSONObject();
            int result = data.getResult();
            jSONObject.put("result", data.getResult());
            if (result == 1) {
                jSONObject.put("resultMsg", data.getMsg());
                jSONObject.put("groupId", group.getId());
                jSONObject.put("puid", AccountManager.m97946E().m97969F().getPuid());
                if (!TextUtils.isEmpty(group.getBbsid())) {
                    jSONObject.put("bbsid", group.getBbsid());
                }
            } else {
                jSONObject.put("resultMsg", data.getErrorMsg());
            }
            this.f84533d.m106555y(this.f84532c, jSONObject.toString());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C23057i(FragmentActivity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85131m = new c();
        this.f85129k = activity.getSupportLoaderManager();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        super.destory();
        C14123t.m54263b().m54274l();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (!C26117w.m106865q(value)) {
            C14123t.m54263b().m54276n(this.f85131m);
            try {
                String strOptString = new JSONObject(value).optString(CreateTopicActivityNew.f51311b1);
                if (C26117w.m106865q(strOptString)) {
                    return;
                }
                this.f85130l = (Group) C41243d.m166798a().m107935r(strOptString, Group.class);
                m92532N();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }
}
