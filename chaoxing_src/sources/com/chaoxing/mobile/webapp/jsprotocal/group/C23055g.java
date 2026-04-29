package com.chaoxing.mobile.webapp.jsprotocal.group;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.branch.AbstractC14121r;
import com.chaoxing.mobile.group.branch.GroupManager;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_GET_USER_GROUPS")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.group.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23055g extends AbstractC22898a {

    /* renamed from: k */
    public Activity f85116k;

    /* renamed from: l */
    public List<Group> f85117l;

    /* renamed from: m */
    public List<Group> f85118m;

    /* renamed from: n */
    public List<Group> f85119n;

    /* renamed from: o */
    public AbstractC14121r f85120o;

    /* renamed from: p */
    public String f85121p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.group.g$b */
    public class b extends AbstractC14121r {
        public b(Context context) {
            super(context);
        }

        @Override // com.chaoxing.mobile.group.branch.AbstractC14121r
        /* renamed from: e */
        public void mo53088e(GroupManager.LoadMode mode, String message) {
            if (C23055g.this.f85116k.isFinishing()) {
                return;
            }
            C23055g c23055g = C23055g.this;
            c23055g.m92518J(c23055g.f85121p);
        }

        @Override // com.chaoxing.mobile.group.branch.AbstractC14121r
        /* renamed from: b */
        public void mo53085b(GroupManager.LoadMode mode) {
        }

        @Override // com.chaoxing.mobile.group.branch.AbstractC14121r
        /* renamed from: d */
        public void mo53087d(GroupManager.LoadMode mode) {
        }

        @Override // com.chaoxing.mobile.group.branch.AbstractC14121r
        /* renamed from: c */
        public void mo53086c(final GroupManager.LoadMode mode, String message) {
        }
    }

    public C23055g(FragmentActivity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85117l = new ArrayList();
        this.f85118m = new ArrayList();
        this.f85119n = new ArrayList();
        this.f85116k = activity;
        this.f85120o = new b(activity);
        GroupManager.m53092I(this.f85116k).m53140l(this.f85120o);
    }

    /* renamed from: K */
    private void m92516K() {
        if (AccountManager.m97946E().m98012c0()) {
            return;
        }
        m92517L();
    }

    /* renamed from: L */
    private void m92517L() {
        if (C33960f.m137131g(GroupManager.m53092I(m91909j()).m53121P().getList())) {
            if (GroupManager.m53094V()) {
                GroupManager.m53092I(m91909j()).m53128Y(m91909j(), GroupManager.LoadMode.SYNC);
                return;
            } else {
                GroupManager.m53092I(m91909j()).m53128Y(m91909j(), GroupManager.LoadMode.LOAD);
                return;
            }
        }
        GroupManager.m53092I(m91909j()).m53128Y(m91909j(), GroupManager.LoadMode.SYNC);
    }

    /* renamed from: J */
    public final void m92518J(String jsonGroup) {
        List<Group> listM53112F = GroupManager.m53092I(m91909j()).m53112F();
        this.f85117l.clear();
        if (listM53112F != null && !listM53112F.isEmpty()) {
            for (int i11 = 0; i11 < listM53112F.size(); i11++) {
                Group group = listM53112F.get(i11);
                if (group != null && group.getIsFolder() != 1) {
                    this.f85117l.add(group);
                }
            }
        }
        if (TextUtils.isEmpty(jsonGroup)) {
            List<Group> list = this.f85117l;
            if (list != null && !list.isEmpty()) {
                m91916q(C41243d.m166798a().m107913D(this.f85117l));
                return;
            }
            return;
        }
        if (jsonGroup.equals("0")) {
            List<Group> list2 = this.f85117l;
            if (list2 != null && !list2.isEmpty()) {
                List<Group> list3 = this.f85118m;
                if (list3 != null && !list3.isEmpty()) {
                    this.f85118m.clear();
                }
                for (Group group2 : this.f85117l) {
                    if (group2.getExtendType() == 0) {
                        this.f85118m.add(group2);
                    }
                }
                m91916q(C41243d.m166798a().m107913D(this.f85118m));
                return;
            }
            return;
        }
        if (jsonGroup.equals("1")) {
            List<Group> list4 = this.f85117l;
            if (list4 != null && !list4.isEmpty()) {
                List<Group> list5 = this.f85119n;
                if (list5 != null && !list5.isEmpty()) {
                    this.f85119n.clear();
                }
                for (Group group3 : this.f85117l) {
                    if (group3.getExtendType() == 1) {
                        this.f85119n.add(group3);
                    }
                }
                m91916q(C41243d.m166798a().m107913D(this.f85119n));
                return;
            }
            return;
        }
        List<Group> list6 = this.f85117l;
        if (list6 != null && !list6.isEmpty()) {
            m91916q(C41243d.m166798a().m107913D(this.f85117l));
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        super.destory();
        GroupManager.m53092I(m91909j()).m53135g0(this.f85120o);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (!C26117w.m106865q(value)) {
            try {
                this.f85121p = new JSONObject(value).optString("extendType");
                if (!C33960f.m137136l(this.f85116k)) {
                    if (!C33960f.m137131g(GroupManager.m53092I(m91909j()).m53121P().getList())) {
                        m92518J(this.f85121p);
                        return;
                    }
                    return;
                }
                m92516K();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }
}
