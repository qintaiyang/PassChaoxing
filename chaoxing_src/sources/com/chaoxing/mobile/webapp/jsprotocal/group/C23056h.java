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
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_SEARCH_USER_GROUPS")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.group.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23056h extends AbstractC22898a {

    /* renamed from: k */
    public Activity f85123k;

    /* renamed from: l */
    public List<Group> f85124l;

    /* renamed from: m */
    public AbstractC14121r f85125m;

    /* renamed from: n */
    public String f85126n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.group.h$b */
    public class b extends AbstractC14121r {
        public b(Context context) {
            super(context);
        }

        @Override // com.chaoxing.mobile.group.branch.AbstractC14121r
        /* renamed from: e */
        public void mo53088e(GroupManager.LoadMode mode, String message) {
            if (C23056h.this.f85123k.isFinishing()) {
                return;
            }
            C23056h c23056h = C23056h.this;
            c23056h.m92523K(c23056h.f85126n);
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

    /* renamed from: J */
    private void m92522J(String kw2, List<Group> mGroupList) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(mGroupList);
        if (!arrayList2.isEmpty()) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                Group group = (Group) it.next();
                String name = group.getName();
                if (!TextUtils.isEmpty(kw2) && name.contains(kw2)) {
                    arrayList.add(group);
                }
            }
        }
        m91916q(C41243d.m166798a().m107913D(arrayList));
    }

    public C23056h(FragmentActivity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85124l = new ArrayList();
        this.f85123k = activity;
        this.f85125m = new b(activity);
        GroupManager.m53092I(this.f85123k).m53140l(this.f85125m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K */
    public void m92523K(String kw2) {
        List<Group> list;
        List<Group> listM53112F = GroupManager.m53092I(m91909j()).m53112F();
        this.f85124l.clear();
        if (listM53112F != null && !listM53112F.isEmpty()) {
            for (int i11 = 0; i11 < listM53112F.size(); i11++) {
                Group group = listM53112F.get(i11);
                if (group != null && group.getIsFolder() != 1) {
                    this.f85124l.add(group);
                }
            }
        }
        if (TextUtils.isEmpty(kw2) && (list = this.f85124l) != null && !list.isEmpty()) {
            m92522J(kw2, this.f85124l);
        }
    }

    /* renamed from: L */
    private void m92524L() {
        if (AccountManager.m97946E().m98012c0()) {
            return;
        }
        m92525M();
    }

    /* renamed from: M */
    private void m92525M() {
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

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        super.destory();
        GroupManager.m53092I(m91909j()).m53135g0(this.f85125m);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (!C26117w.m106865q(value)) {
            try {
                this.f85126n = new JSONObject(value).optString("keyword");
                if (!C33960f.m137136l(this.f85123k)) {
                    if (!C33960f.m137131g(GroupManager.m53092I(m91909j()).m53121P().getList())) {
                        m92523K(this.f85126n);
                        return;
                    }
                    return;
                }
                m92524L();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }
}
