package com.chaoxing.mobile.attention.p216ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.FragmentContainerActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.SwipeBackFragmentContainerActivity;
import com.chaoxing.mobile.attention.model.SelfAction;
import com.chaoxing.mobile.attention.p216ui.C8496b;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.bean.TopicArgsBean;
import com.chaoxing.mobile.group.branch.C14108f0;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.p230ui.TopicBodyActivity;
import com.chaoxing.mobile.note.p238ui.ShowNoteActivity;
import com.chaoxing.mobile.resource.flower.InterfaceC21118a;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import de.C32535s;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import p047bk.C2986a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SelfActionFragment extends AttentionBaseFragment implements View.OnClickListener, C8496b.i {

    /* renamed from: v */
    public static final int f27685v = 4;

    /* renamed from: w */
    public static final int f27686w = 5;

    /* renamed from: x */
    public static final int f27687x = 20;

    /* renamed from: p */
    public List<SelfAction> f27688p;

    /* renamed from: q */
    public C8496b f27689q;

    /* renamed from: r */
    public int f27690r = 1;

    /* renamed from: s */
    public int f27691s = 0;

    /* renamed from: t */
    public String f27692t;

    /* renamed from: u */
    public String f27693u;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attention.ui.SelfActionFragment$a */
    public class ViewOnClickListenerC8487a implements View.OnClickListener {
        public ViewOnClickListenerC8487a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            SelfActionFragment.this.m32158s9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attention.ui.SelfActionFragment$b */
    public class C8488b implements Observer<C32518b<TDataList<SelfAction>>> {
        public C8488b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataList<SelfAction>> response) {
            if (response.m132376g()) {
                SelfActionFragment.this.m32157q9(response.f125855c);
            } else if (response.m132373d()) {
                SelfActionFragment.this.m32156p9();
            }
        }
    }

    /* renamed from: q9 */
    public void m32157q9(TDataList<SelfAction> data) {
        if (data != null) {
            if (data.getResult() == 1) {
                if (this.f27656k) {
                    this.f27688p.clear();
                }
                if (data.getData() != null) {
                    this.f27691s = data.getData().getPageCount();
                    this.f27690r = data.getData().getPage();
                    if (data.getData().getList() != null && !data.getData().getList().isEmpty()) {
                        this.f27688p.addAll(data.getData().getList());
                        this.f27689q.notifyDataSetChanged();
                    }
                }
                if (this.f27690r >= this.f27691s) {
                    this.f27660o.m107020f(getString(C8207R.string.list_end));
                } else {
                    this.f27660o.m107021g();
                }
                List<SelfAction> list = this.f27688p;
                if (list == null || list.isEmpty()) {
                    this.f27660o.setLoadEnable(false);
                    this.f27655j.setVisibility(0);
                    if (C26117w.m106865q(data.getMsg())) {
                        ((TextView) this.f27655j.findViewById(C8207R.id.tv_no_data_tip)).setText(C8207R.string.focus_selfAction_noData);
                    } else {
                        ((TextView) this.f27655j.findViewById(C8207R.id.tv_no_data_tip)).setText(data.getMsg());
                    }
                }
            } else {
                this.f27660o.m107021g();
                List<SelfAction> list2 = this.f27688p;
                if (list2 == null || list2.isEmpty()) {
                    this.f27654i.setVisibility(0);
                }
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = this.f27650e.getString(C25727R.string.exception_data_get_error);
                }
                C6518a.m23606k(this.f27650e, errorMsg).m23623s();
            }
        }
        if (this.f27653h.getVisibility() == 0) {
            this.f27653h.setVisibility(8);
        }
        if (this.f27651f.m107122f()) {
            this.f27651f.m107125i();
            this.f27656k = false;
        }
    }

    /* renamed from: o9 */
    public static SelfActionFragment m32150o9(boolean isShowTitle) {
        SelfActionFragment selfActionFragment = new SelfActionFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean("isShowTitle", isShowTitle);
        selfActionFragment.setArguments(bundle);
        return selfActionFragment;
    }

    /* renamed from: r9 */
    public static void m32151r9(Activity mActivity, String title, String uid, String puid) {
        Intent intent = new Intent(mActivity, (Class<?>) SwipeBackFragmentContainerActivity.class);
        intent.putExtra(FragmentContainerActivity.f26332b, SelfActionFragment.class.getName());
        Bundle bundle = new Bundle();
        bundle.putBoolean("isShowTitle", true);
        bundle.putString("uid", uid);
        bundle.putString("puid", puid);
        bundle.putString("title", title);
        intent.putExtras(bundle);
        mActivity.startActivity(intent);
    }

    @Override // com.chaoxing.mobile.attention.p216ui.C8496b.i
    /* renamed from: H2 */
    public void mo32152H2(SelfAction selfAction) {
        Topic topic = new Topic();
        topic.setId(selfAction.getTopic().getId());
        Group group = new Group();
        group.setId(selfAction.getCircle().getId() + "");
        C14108f0.m54197h().m54217p(getActivity(), new TopicArgsBean(group, topic, 2));
        Bundle bundle = new Bundle();
        bundle.putString("groupId", selfAction.getCircle().getId() + "");
        bundle.putLong("topicId", selfAction.getTopic().getId());
        bundle.putInt("from", 2);
        Intent intent = new Intent(this.f27650e, (Class<?>) TopicBodyActivity.class);
        intent.putExtra("args", bundle);
        this.f27650e.startActivity(intent);
    }

    @Override // com.chaoxing.mobile.attention.p216ui.C8496b.i
    /* renamed from: X2 */
    public void mo32155X2(SelfAction selfAction) {
        if (C33960f.m137134j(1000L)) {
            return;
        }
        Intent intent = new Intent(this.f27650e, (Class<?>) ShowNoteActivity.class);
        if (selfAction.getNote() == null) {
            return;
        }
        intent.putExtra("noteId", selfAction.getNote().getCid());
        this.f27650e.startActivity(intent);
    }

    @Override // com.chaoxing.mobile.attention.p216ui.AttentionBaseFragment
    /* renamed from: j9 */
    public void mo32123j9() {
        this.f27688p = new ArrayList();
        C8496b c8496b = new C8496b(this.f27650e, this.f27688p);
        this.f27689q = c8496b;
        c8496b.m32191i(this);
        this.f27651f.setAdapter((BaseAdapter) this.f27689q);
    }

    @Override // com.chaoxing.mobile.attention.p216ui.AttentionBaseFragment
    /* renamed from: k9 */
    public void mo32124k9(View view) {
        boolean z11;
        this.f27651f.setDivider(null);
        if (getArguments() != null) {
            z11 = getArguments().getBoolean("isShowTitle");
            this.f27692t = getArguments().getString("uid");
            this.f27693u = getArguments().getString("puid");
        } else {
            z11 = false;
        }
        if (!z11) {
            this.f27659n.setVisibility(8);
            return;
        }
        String string = getArguments().getString("title");
        this.f27659n.setVisibility(0);
        if (C26117w.m106865q(string)) {
            this.f27657l.setText(C8207R.string.focus_selfAction);
        } else {
            this.f27657l.setText(string);
        }
        Button button = (Button) this.f27659n.findViewById(C8207R.id.btnRight);
        button.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.action_chart, 0, 0, 0);
        button.setOnClickListener(new ViewOnClickListenerC8487a());
        button.setVisibility(0);
        view.findViewById(C8207R.id.llRight).setVisibility(0);
    }

    @Override // com.chaoxing.mobile.attention.p216ui.AttentionBaseFragment
    /* renamed from: l9 */
    public void mo32125l9() {
        int i11 = (this.f27688p.isEmpty() || this.f27656k) ? 1 : this.f27690r + 1;
        if (i11 == 1 && !this.f27656k) {
            this.f27653h.setVisibility(0);
        }
        this.f27654i.setVisibility(8);
        this.f27655j.setVisibility(8);
        String puid = AccountManager.m97946E().m97969F().getPuid();
        ((InterfaceC21118a) C32535s.m132434f(C2986a.f3178d).m160426g(InterfaceC21118a.class)).m83421b(puid, this.f27692t, puid, "4,5", i11, 20).observe(this, new C8488b());
    }

    /* renamed from: p9 */
    public final void m32156p9() {
        if (this.f27653h.getVisibility() == 0) {
            this.f27653h.setVisibility(8);
        }
        if (this.f27651f.m107122f()) {
            this.f27651f.m107125i();
            this.f27656k = false;
        }
        this.f27660o.m107021g();
        List<SelfAction> list = this.f27688p;
        if (list == null || list.isEmpty()) {
            this.f27654i.setVisibility(0);
        }
    }

    /* renamed from: s9 */
    public final void m32158s9() {
        Intent intent = new Intent(this.f27650e, (Class<?>) WebAppViewerActivity.class);
        WebViewerParams webViewerParams = new WebViewerParams();
        if (this.f27692t == null) {
            this.f27692t = "";
        }
        if (this.f27693u == null) {
            this.f27693u = "";
        }
        webViewerParams.setUrl(C21883s.m86790N1(this.f27693u, this.f27692t));
        webViewerParams.setTitle("活动热度统计");
        webViewerParams.setUseClientTool(1);
        intent.putExtra("webViewerParams", webViewerParams);
        this.f27650e.startActivity(intent);
    }

    @Override // com.chaoxing.mobile.attention.p216ui.C8496b.i
    /* renamed from: K0 */
    public void mo32153K0(int uid) {
        startActivity(C24702w.m101055b(getContext(), null, uid + ""));
    }

    @Override // com.chaoxing.mobile.attention.p216ui.C8496b.i
    /* renamed from: K7 */
    public void mo32154K7(SelfAction selfAction) {
        C14125v.m54296k(getActivity(), selfAction.getCircle().getId() + "", null, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
    }
}
