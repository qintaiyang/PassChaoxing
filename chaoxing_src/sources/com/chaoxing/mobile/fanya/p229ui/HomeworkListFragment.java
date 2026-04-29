package com.chaoxing.mobile.fanya.p229ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.android.common.utils.DateUtils;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.p217ui.InterfaceC9993y3;
import com.chaoxing.mobile.course.persistence.C11582i0;
import com.chaoxing.mobile.fanya.HomeworkInfo;
import com.chaoxing.mobile.fanya.p229ui.C13236z0;
import com.chaoxing.mobile.group.p230ui.ViewTopicListFooter;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TDataListOld;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p1119yd.C41628a;
import p684jg.C35149h;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class HomeworkListFragment extends BaseFragment implements View.OnClickListener, InterfaceC9993y3, C13236z0.a {

    /* renamed from: s */
    public static int f44049s = 0;

    /* renamed from: t */
    public static String f44050t = "work";

    /* renamed from: u */
    public static int f44051u = 111;

    /* renamed from: v */
    public static C25836a f44052v = C25836a.m105597h();

    /* renamed from: w */
    public static final int f44053w = 20;

    /* renamed from: x */
    public static String f44054x;

    /* renamed from: e */
    public SwipeListView f44055e;

    /* renamed from: f */
    public ViewGroup f44056f;

    /* renamed from: g */
    public C13236z0 f44057g;

    /* renamed from: h */
    public int f44058h;

    /* renamed from: j */
    public View f44060j;

    /* renamed from: k */
    public TextView f44061k;

    /* renamed from: l */
    public List<HomeworkInfo> f44062l;

    /* renamed from: m */
    public Button f44063m;

    /* renamed from: n */
    public View f44064n;

    /* renamed from: o */
    public String f44065o;

    /* renamed from: p */
    public String f44066p;

    /* renamed from: q */
    public ViewTopicListFooter f44067q;

    /* renamed from: i */
    public int f44059i = 1;

    /* renamed from: r */
    public Handler f44068r = new Handler();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.HomeworkListFragment$a */
    public class C12857a implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ HomeworkInfo f44069a;

        public C12857a(final HomeworkInfo val$info) {
            this.f44069a = val$info;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            HomeworkListFragment.this.m49722v9(this.f44069a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.HomeworkListFragment$b */
    public class C12858b implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ HomeworkInfo f44071a;

        public C12858b(final HomeworkInfo val$info) {
            this.f44071a = val$info;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> response) {
            if (response.m132375f()) {
                return;
            }
            Result result = response.f125855c;
            if (result != null && result.getStatus() == 1) {
                this.f44071a.setStatus(2);
                HomeworkListFragment.this.f44057g.notifyDataSetChanged();
            } else {
                C6518a.m23606k(HomeworkListFragment.this.getActivity(), "取消提醒失败！").m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.HomeworkListFragment$c */
    public class C12859c implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ HomeworkInfo f44073a;

        public C12859c(final HomeworkInfo val$info) {
            this.f44073a = val$info;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            HomeworkListFragment.this.m49709B9(this.f44073a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.HomeworkListFragment$d */
    public class C12860d implements AdapterView.OnItemClickListener {
        public C12860d() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            HomeworkInfo homeworkInfo = (HomeworkInfo) parent.getItemAtPosition(position);
            if (!TextUtils.isEmpty(homeworkInfo.getDotaskurl())) {
                if (System.currentTimeMillis() < homeworkInfo.getTaskopentime()) {
                    C6518a.m23606k(HomeworkListFragment.this.getActivity(), "该作业未开始，\n将于" + DateUtils.getDateTimeStr(homeworkInfo.getTaskopentime()) + "开放").m23623s();
                } else {
                    Intent intent = new Intent(HomeworkListFragment.this.getActivity(), (Class<?>) WebAppViewerActivity.class);
                    WebViewerParams webViewerParams = new WebViewerParams();
                    webViewerParams.setTitle(homeworkInfo.getTitle());
                    webViewerParams.setUseClientTool(2);
                    webViewerParams.setUrl(homeworkInfo.getDotaskurl());
                    intent.putExtra("webViewerParams", webViewerParams);
                    String unused = HomeworkListFragment.f44054x = homeworkInfo.getId() + "";
                    HomeworkListFragment.this.getActivity().startActivityForResult(intent, HomeworkListFragment.f44051u);
                }
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.HomeworkListFragment$e */
    public class C12861e implements AbsListView.OnScrollListener {
        public C12861e() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            if (scrollState == 0 && view.getLastVisiblePosition() == view.getCount() - 1 && HomeworkListFragment.this.f44067q.getState() == 0 && HomeworkListFragment.this.f44067q.m61057f()) {
                HomeworkListFragment.this.f44067q.m61060i();
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.HomeworkListFragment$f */
    public class C12862f implements ViewTopicListFooter.InterfaceC15833c {
        public C12862f() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewTopicListFooter.InterfaceC15833c
        /* renamed from: i */
        public void mo37059i() {
            HomeworkListFragment.this.m49727z9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.HomeworkListFragment$g */
    public class ViewOnClickListenerC12863g implements View.OnClickListener {
        public ViewOnClickListenerC12863g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.HomeworkListFragment$h */
    public class C12864h implements Observer<C32518b<Result<Integer>>> {

        /* renamed from: a */
        public final /* synthetic */ String f44079a;

        public C12864h(final String val$workId) {
            this.f44079a = val$workId;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result<Integer>> response) {
            Result<Integer> result;
            if (!response.m132375f() && response.m132376g() && (result = response.f125855c) != null && result.getData() != null) {
                Iterator it = HomeworkListFragment.this.f44062l.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    HomeworkInfo homeworkInfo = (HomeworkInfo) it.next();
                    if ((homeworkInfo.getId() + "").equals(this.f44079a)) {
                        homeworkInfo.setStatus(result.getData().intValue());
                        break;
                    }
                }
                HomeworkListFragment.this.f44057g.notifyDataSetChanged();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.HomeworkListFragment$i */
    public class C12865i implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ String f44081a;

        public C12865i(final String val$workId) {
            this.f44081a = val$workId;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            HomeworkListFragment.this.m49726y9(this.f44081a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.HomeworkListFragment$j */
    public class C12866j implements Observer<C32518b<TDataListOld<HomeworkInfo>>> {
        public C12866j() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataListOld<HomeworkInfo>> response) {
            if (response.m132375f()) {
                if (HomeworkListFragment.this.f44058h == 0) {
                    HomeworkListFragment.this.f44060j.setVisibility(0);
                    HomeworkListFragment.this.f44061k.setText(HomeworkListFragment.this.getString(C8207R.string.something_xuexitong_loaddingandwait));
                    return;
                }
                return;
            }
            HomeworkListFragment.this.f44060j.setVisibility(8);
            if (response.m132376g()) {
                HomeworkListFragment.this.m49725w9(response.f125855c);
            } else if (response.m132373d()) {
                C6518a.m23606k(HomeworkListFragment.this.getActivity(), C41628a.m168537a(response.f125856d)).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.HomeworkListFragment$k */
    public class C12867k implements InterfaceC22118e {
        public C12867k() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            HomeworkListFragment.this.m49727z9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.HomeworkListFragment$l */
    public class C12868l implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ HomeworkInfo f44085a;

        public C12868l(final HomeworkInfo val$info) {
            this.f44085a = val$info;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> response) {
            if (response.m132375f()) {
                return;
            }
            Result result = response.f125855c;
            if (result != null && result.getStatus() == 1) {
                HomeworkListFragment.this.f44062l.remove(this.f44085a);
                HomeworkListFragment.this.f44057g.notifyDataSetChanged();
            } else {
                C6518a.m23606k(HomeworkListFragment.this.getActivity(), "删除失败！").m23623s();
            }
        }
    }

    /* renamed from: z9 */
    public final void m49727z9() {
        this.f44058h = 0;
        List<HomeworkInfo> list = this.f44062l;
        if (list != null) {
            this.f44058h = list.size() / 20;
        }
        C11582i0.m44510l().m44525q(String.format(C35149h.m139494g(), 0, this.f44066p, f44050t, 20, Integer.valueOf(this.f44058h * 20), Integer.valueOf(this.f44059i)), this, new C12867k()).observe(this, new C12866j());
    }

    /* renamed from: A9 */
    public static HomeworkListFragment m49708A9(Bundle args) {
        HomeworkListFragment homeworkListFragment = new HomeworkListFragment();
        homeworkListFragment.setArguments(args);
        return homeworkListFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B9 */
    public void m49709B9(final HomeworkInfo info) {
        this.f44055e.m107220N();
        C11582i0.m44510l().m44528t(String.format(C40492a.m164845v0(), AccountManager.m97946E().m97969F().getPuid(), Integer.valueOf(info.getId())), this, new C12859c(info)).observe(this, new C12858b(info));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v9 */
    public void m49722v9(HomeworkInfo info) {
        this.f44055e.m107220N();
        C11582i0.m44510l().m44513d(String.format(C40492a.m164845v0(), AccountManager.m97946E().m97969F().getPuid(), Integer.valueOf(info.getId())), this, new C12857a(info)).observe(this, new C12868l(info));
    }

    /* renamed from: x9 */
    private void m49723x9(View view) {
        ((TextView) m49724C9(view, C8207R.id.tvTitle)).setText("作业");
        this.f44064n = m49724C9(view, C8207R.id.f152666top);
        this.f44055e = (SwipeListView) m49724C9(view, C8207R.id.listView);
        this.f44056f = (ViewGroup) m49724C9(view, C8207R.id.vg_no_list_tip);
        this.f44067q = new ViewTopicListFooter(getActivity());
        this.f44055e.m107073x(false);
        this.f44055e.addFooterView(this.f44067q);
        this.f44055e.setOnScrollListener(new C12861e());
        this.f44067q.setTopicListFooterListener(new C12862f());
        this.f44055e.m107217F(SwipeListView.f100641V0);
        this.f44060j = view.findViewById(C8207R.id.viewLoading);
        this.f44061k = (TextView) m49724C9(view, C8207R.id.tvLoading);
        Button button = (Button) m49724C9(view, C8207R.id.btnLeft);
        button.setVisibility(0);
        Button button2 = (Button) m49724C9(view, C8207R.id.btnRight);
        button.setOnClickListener(this);
        button2.setVisibility(0);
        button2.setOnClickListener(this);
        button2.setBackgroundResource(C25727R.drawable.icon_group_add);
        Button button3 = (Button) m49724C9(view, C8207R.id.btnRight2);
        this.f44063m = button3;
        button3.setOnClickListener(new ViewOnClickListenerC12863g());
        this.f44063m.setVisibility(0);
        this.f44063m.setBackgroundResource(C25727R.drawable.ic_topic_search);
        button2.setVisibility(8);
        this.f44063m.setVisibility(8);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == f44051u) {
            getActivity();
            if (resultCode == -1) {
                m49726y9(f44054x);
                return;
            }
        }
        if (requestCode == 26744) {
            getActivity();
            if (resultCode == -1) {
                m49727z9();
            }
        }
    }

    /* renamed from: w9 */
    public final void m49725w9(TDataListOld<HomeworkInfo> data) {
        this.f44067q.m61058g();
        if (!data.isResult()) {
            C6518a.m23606k(getActivity(), "获取作业列表失败！").m23623s();
            return;
        }
        List<HomeworkInfo> data2 = data.getData();
        if (data2 != null) {
            this.f44062l.addAll(data2);
            if (!TextUtils.isEmpty(this.f44065o)) {
                for (int size = this.f44062l.size() - 1; size >= 0; size--) {
                    String title = this.f44062l.get(size).getTitle();
                    if (title == null || !title.contains(this.f44065o)) {
                        this.f44062l.remove(size);
                    }
                }
            }
            this.f44057g.notifyDataSetChanged();
            if (data2.size() < 20) {
                this.f44067q.m61059h(false, false);
            } else {
                this.f44067q.m61059h(true, false);
            }
            if (this.f44062l.isEmpty()) {
                mo32498z1(true);
            }
        }
    }

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9993y3, com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: z1 */
    public void mo32498z1(boolean show) {
        if (show) {
            this.f44056f.setVisibility(0);
        } else {
            this.f44056f.setVisibility(8);
        }
    }

    /* renamed from: C9 */
    public <T extends View> T m49724C9(View view, int i11) {
        return (T) C6783l.m24761k(view, i11);
    }

    @Override // com.chaoxing.mobile.fanya.p229ui.C13236z0.a
    /* renamed from: i6 */
    public void mo49690i6(HomeworkInfo info) {
        m49722v9(info);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f44065o = arguments.getString("kw");
            this.f44064n.setVisibility(8);
        }
        this.f44062l = new ArrayList();
        C13236z0 c13236z0 = new C13236z0(getActivity(), this.f44062l);
        this.f44057g = c13236z0;
        c13236z0.m50894g(this);
        this.f44055e.setAdapter((BaseAdapter) this.f44057g);
        this.f44055e.setOnItemClickListener(new C12860d());
        this.f44055e.setOpenLongClickMod(false);
        this.f44066p = AccountManager.m97946E().m97969F().getPuid();
        m49727z9();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.btnLeft) {
            getActivity().finish();
        } else {
            v11.getId();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_homework, (ViewGroup) null);
        m49723x9(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    /* renamed from: y9 */
    public final void m49726y9(String workId) {
        C11582i0.m44510l().m44526r(String.format(C40492a.m164753c3(), workId, this.f44066p, f44050t, 20, Integer.valueOf(this.f44058h * 20), Integer.valueOf(this.f44059i)), this, new C12865i(workId)).observe(this, new C12864h(workId));
    }

    @Override // com.chaoxing.mobile.fanya.p229ui.C13236z0.a
    /* renamed from: z8 */
    public void mo49692z8(HomeworkInfo info) {
        m49709B9(info);
    }
}
