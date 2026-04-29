package com.chaoxing.mobile.attention.p216ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attention.model.GroupAction;
import com.chaoxing.mobile.attention.model.GroupActionList;
import com.chaoxing.mobile.attention.p216ui.C8495a;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.bean.TopicArgsBean;
import com.chaoxing.mobile.group.branch.C14108f0;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.p230ui.TopicBodyActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.umeng.analytics.MobclickAgent;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class GroupActionFragment extends AttentionBaseFragment implements View.OnClickListener, C8495a.f {

    /* renamed from: t */
    public static final int f27678t = 65430;

    /* renamed from: u */
    public static final int f27679u = 20;

    /* renamed from: p */
    public List<GroupAction> f27680p;

    /* renamed from: q */
    public C8495a f27681q;

    /* renamed from: r */
    public int f27682r = 1;

    /* renamed from: s */
    public int f27683s = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attention.ui.GroupActionFragment$b */
    public class C8486b implements LoaderManager.LoaderCallbacks<TData<GroupActionList>> {
        public C8486b() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<GroupActionList>> loader, TData<GroupActionList> data) {
            GroupActionFragment.this.f27652g.destroyLoader(GroupActionFragment.f27678t);
            if (data != null) {
                if (data.getResult() == 1) {
                    GroupActionFragment groupActionFragment = GroupActionFragment.this;
                    if (groupActionFragment.f27656k) {
                        groupActionFragment.f27680p.clear();
                    }
                    if (data.getData() != null) {
                        GroupActionFragment.this.f27683s = data.getData().getPageCount();
                        GroupActionFragment.this.f27682r = data.getData().getPage();
                        if (data.getData().getList() != null && !data.getData().getList().isEmpty()) {
                            GroupActionFragment.this.f27680p.addAll(data.getData().getList());
                            GroupActionFragment.this.f27681q.notifyDataSetChanged();
                        }
                    }
                    if (GroupActionFragment.this.f27682r >= GroupActionFragment.this.f27683s) {
                        GroupActionFragment groupActionFragment2 = GroupActionFragment.this;
                        groupActionFragment2.f27660o.m107020f(groupActionFragment2.getString(C8207R.string.list_end));
                    } else {
                        GroupActionFragment.this.f27660o.m107021g();
                    }
                    if (GroupActionFragment.this.f27680p == null || GroupActionFragment.this.f27680p.isEmpty()) {
                        GroupActionFragment.this.f27655j.setVisibility(0);
                        if (!C26117w.m106865q(data.getMsg())) {
                            ((TextView) GroupActionFragment.this.f27655j.findViewById(C8207R.id.tv_no_data_tip)).setText(data.getMsg());
                        }
                    }
                } else {
                    GroupActionFragment.this.f27660o.m107021g();
                    if (GroupActionFragment.this.f27680p == null || GroupActionFragment.this.f27680p.isEmpty()) {
                        GroupActionFragment.this.f27654i.setVisibility(0);
                    }
                    String errorMsg = data.getErrorMsg();
                    if (C26117w.m106865q(errorMsg)) {
                        errorMsg = GroupActionFragment.this.f27650e.getString(C25727R.string.exception_data_get_error);
                    }
                    C6518a.m23606k(GroupActionFragment.this.f27650e, errorMsg).m23623s();
                }
            }
            if (GroupActionFragment.this.f27653h.getVisibility() == 0) {
                GroupActionFragment.this.f27653h.setVisibility(8);
            }
            GroupActionFragment groupActionFragment3 = GroupActionFragment.this;
            if (!groupActionFragment3.f27656k) {
                groupActionFragment3.f27651f.m107074y();
            }
            if (GroupActionFragment.this.f27651f.m107122f()) {
                GroupActionFragment.this.f27651f.m107125i();
                GroupActionFragment.this.f27656k = false;
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<GroupActionList>> onCreateLoader(int id2, Bundle args) {
            return new DepDataLoader(GroupActionFragment.this.f27650e, args, GroupActionList.class);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<GroupActionList>> loader) {
        }
    }

    /* renamed from: s9 */
    public static GroupActionFragment m32143s9(boolean isShowTitle) {
        GroupActionFragment groupActionFragment = new GroupActionFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean("isShowTitle", isShowTitle);
        groupActionFragment.setArguments(bundle);
        return groupActionFragment;
    }

    @Override // com.chaoxing.mobile.attention.p216ui.C8495a.f
    /* renamed from: W5 */
    public void mo32146W5(GroupAction groupAction) {
        Group group = new Group();
        group.setId(groupAction.getCircle().getId() + "");
        Topic topic = new Topic();
        topic.setId(groupAction.getTopic().getId());
        C14108f0.m54197h().m54217p(getActivity(), new TopicArgsBean(group, topic, 2));
        Bundle bundle = new Bundle();
        bundle.putString("groupId", groupAction.getCircle().getId() + "");
        bundle.putLong("topicId", groupAction.getTopic().getId());
        bundle.putInt("from", 2);
        Intent intent = new Intent(getActivity(), (Class<?>) TopicBodyActivity.class);
        intent.putExtra("args", bundle);
        getActivity().startActivity(intent);
    }

    @Override // com.chaoxing.mobile.attention.p216ui.AttentionBaseFragment
    /* renamed from: j9 */
    public void mo32123j9() {
        this.f27680p = new ArrayList();
        C8495a c8495a = new C8495a(this.f27650e, this.f27680p);
        this.f27681q = c8495a;
        c8495a.m32181h(this);
        this.f27651f.setAdapter((BaseAdapter) this.f27681q);
    }

    @Override // com.chaoxing.mobile.attention.p216ui.AttentionBaseFragment
    /* renamed from: k9 */
    public void mo32124k9(View view) {
        this.f27651f.setDividerHeight(0);
        if (!(getArguments() != null ? getArguments().getBoolean("isShowTitle") : false)) {
            this.f27659n.setVisibility(8);
        } else {
            this.f27659n.setVisibility(0);
            this.f27657l.setText(C8207R.string.focus_groupAction);
        }
    }

    @Override // com.chaoxing.mobile.attention.p216ui.AttentionBaseFragment
    /* renamed from: l9 */
    public void mo32125l9() {
        this.f27652g.destroyLoader(f27678t);
        Bundle bundle = new Bundle();
        int i11 = (this.f27680p.isEmpty() || this.f27656k) ? 1 : this.f27682r + 1;
        bundle.putString("url", C21883s.m87320x4(AccountManager.m97946E().m97969F().getUid(), i11, 20));
        if (i11 == 1 && !this.f27656k) {
            this.f27653h.setVisibility(0);
        }
        this.f27654i.setVisibility(8);
        this.f27655j.setVisibility(8);
        this.f27652g.initLoader(f27678t, bundle, new C8486b());
    }

    @Override // com.chaoxing.mobile.attention.p216ui.C8495a.f
    /* renamed from: E3 */
    public void mo32144E3(GroupAction groupAction) {
        C14125v.m54296k(getActivity(), groupAction.getCircle().getId() + "", null, null);
    }

    @Override // com.chaoxing.mobile.attention.p216ui.C8495a.f
    /* renamed from: K0 */
    public void mo32145K0(int uid) {
        startActivity(C24702w.m101055b(getContext(), null, uid + ""));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        MobclickAgent.onEvent(this.f27650e, "getIntoTrend");
    }
}
