package com.chaoxing.mobile.login.personalInfo;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.login.personalInfo.GroupListAdapter;
import com.chaoxing.mobile.main.branch.model.ResponseResult;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.loader.ListData;
import com.fanzhou.util.C26117w;
import com.taobao.accs.common.Constants;
import de.C32518b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p1119yd.C41628a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AddedGroupFragment extends PersonListBaseFragment {

    /* renamed from: o */
    public Account f59696o;

    /* renamed from: p */
    public int f59697p = 1;

    /* renamed from: q */
    public int f59698q = 0;

    /* renamed from: r */
    public List<Group> f59699r = new ArrayList();

    /* renamed from: s */
    public GroupListAdapter.InterfaceC16788c f59700s = new C16785b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.personalInfo.AddedGroupFragment$a */
    public class C16784a implements Observer<C32518b<ResponseResult<ListData<Group>>>> {
        public C16784a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<ResponseResult<ListData<Group>>> response) {
            if (response.m132375f()) {
                if (AddedGroupFragment.this.f59697p == 1) {
                    AddedGroupFragment.this.f59790h.setBackgroundColor(-1);
                    AddedGroupFragment.this.f59790h.setVisibility(0);
                    return;
                }
                return;
            }
            if (response.m132376g()) {
                AddedGroupFragment.this.m65045A9(response.f125855c);
                return;
            }
            if (response.m132373d()) {
                AddedGroupFragment.this.f59790h.setVisibility(8);
                AddedGroupFragment.this.f59791i.m107021g();
                String strM168537a = C41628a.m168537a(response.f125856d);
                if (C26117w.m106865q(strM168537a)) {
                    strM168537a = "小组数据加载失败了";
                }
                C6518a.m23606k(AddedGroupFragment.this.f59794l, strM168537a).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.personalInfo.AddedGroupFragment$b */
    public class C16785b implements GroupListAdapter.InterfaceC16788c {
        public C16785b() {
        }

        @Override // com.chaoxing.mobile.login.personalInfo.GroupListAdapter.InterfaceC16788c
        /* renamed from: a */
        public void mo65052a(Group group) {
            if (CommonUtils.isFastClick(1000L)) {
                return;
            }
            if (group.getStatus_join() == 1 || group.getIsCheck() != 1) {
                C14125v.m54295j(AddedGroupFragment.this.getActivity(), group);
            } else {
                AddedGroupFragment.this.m65127w9(group);
            }
        }

        @Override // com.chaoxing.mobile.login.personalInfo.GroupListAdapter.InterfaceC16788c
        /* renamed from: b */
        public void mo65053b(Group group) {
            AddedGroupFragment.this.m65128y(group);
        }

        @Override // com.chaoxing.mobile.login.personalInfo.GroupListAdapter.InterfaceC16788c
        /* renamed from: c */
        public void mo65054c(Group group) {
            AddedGroupFragment.this.m65126t9(group);
        }
    }

    /* renamed from: A9 */
    public final void m65045A9(ResponseResult data) {
        this.f59790h.setVisibility(8);
        if (data.getResult() != 1) {
            this.f59791i.m107021g();
            String errorMsg = data.getErrorMsg();
            if (C26117w.m106865q(errorMsg)) {
                errorMsg = "小组数据加载失败了";
            }
            C6518a.m23606k(this.f59794l, errorMsg).m23623s();
            return;
        }
        ListData listData = (ListData) data.getData();
        if (listData != null) {
            List list = listData.getList();
            if (list != null && !list.isEmpty()) {
                this.f59699r.addAll(list);
                this.f59795m.notifyDataSetChanged();
            }
            this.f59697p = listData.getPage();
            int pageCount = listData.getPageCount();
            this.f59698q = pageCount;
            if (this.f59697p < pageCount) {
                this.f59791i.m107021g();
                this.f59697p++;
            } else {
                if (!this.f59699r.isEmpty()) {
                    this.f59791i.m107020f(getString(C8207R.string.list_end));
                    return;
                }
                this.f59791i.setLoadEnable(false);
                if (C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), this.f59696o.getPuid())) {
                    this.f59793k.setText(C8207R.string.my_added_group_no);
                } else {
                    this.f59793k.setText(String.format(getString(C8207R.string.ta_added_group_no), m65050z9()));
                }
                this.f59793k.setVisibility(0);
            }
        }
    }

    @Override // com.chaoxing.mobile.login.personalInfo.PersonListBaseFragment
    /* renamed from: p9 */
    public void mo65046p9() {
        GroupListAdapter groupListAdapter = new GroupListAdapter(this.f59794l, this.f59699r);
        groupListAdapter.m65055n(this.f59700s);
        this.f59795m = new HeaderAndFooterViewRecyclerAdapter(groupListAdapter);
    }

    @Override // com.chaoxing.mobile.login.personalInfo.PersonListBaseFragment
    /* renamed from: r9 */
    public void mo65047r9(Group group) {
        if (!this.f59699r.contains(group)) {
            Iterator<Group> it = this.f59699r.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Group next = it.next();
                if (group.getId().equals(next.getId())) {
                    next.setStatus_join(1);
                    break;
                }
            }
        } else {
            group.setStatus_join(1);
        }
        this.f59795m.notifyDataSetChanged();
    }

    @Override // com.chaoxing.mobile.login.personalInfo.PersonListBaseFragment
    /* renamed from: s9 */
    public void mo65048s9() {
        this.f59796n.m65296c(this.f59696o.getPuid(), this.f59697p).observe(this, new C16784a());
    }

    @Override // com.chaoxing.mobile.login.personalInfo.PersonListBaseFragment
    /* renamed from: u9 */
    public void mo65049u9(Group group) {
        if (!this.f59699r.contains(group)) {
            Iterator<Group> it = this.f59699r.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Group next = it.next();
                if (group.getId().equals(next.getId())) {
                    this.f59699r.remove(next);
                    break;
                }
            }
        } else {
            this.f59699r.remove(group);
        }
        this.f59795m.notifyDataSetChanged();
    }

    /* renamed from: z9 */
    public final String m65050z9() {
        return this.f59696o.getSex() == 0 ? "她" : this.f59696o.getSex() == 1 ? "他" : "ta";
    }

    @Override // com.chaoxing.mobile.login.personalInfo.PersonListBaseFragment, com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f59696o = (Account) arguments.getParcelable(Constants.KEY_USER_ID);
            this.f59788f.setText(arguments.getString("title"));
            m65123m9();
        }
    }
}
