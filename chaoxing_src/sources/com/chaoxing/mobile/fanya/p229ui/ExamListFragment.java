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
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.android.common.utils.DateUtils;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.p217ui.InterfaceC9993y3;
import com.chaoxing.mobile.course.persistence.C11582i0;
import com.chaoxing.mobile.fanya.HomeworkInfo;
import com.chaoxing.mobile.fanya.p229ui.C13236z0;
import com.chaoxing.mobile.group.p230ui.ViewTopicListFooter;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.mobile.study.util.C22674c;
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
import io.noties.markwon.image.C34306j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p1119yd.C41628a;
import p983ub.C40492a;
import p983ub.C40493b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ExamListFragment extends BaseFragment implements View.OnClickListener, InterfaceC9993y3, C13236z0.a {

    /* renamed from: t */
    public static int f43994t = 0;

    /* renamed from: u */
    public static String f43995u = "exam";

    /* renamed from: v */
    public static int f43996v = 222;

    /* renamed from: w */
    public static C25836a f43997w = C25836a.m105597h();

    /* renamed from: x */
    public static final int f43998x = 20;

    /* renamed from: y */
    public static String f43999y;

    /* renamed from: e */
    public SwipeListView f44000e;

    /* renamed from: f */
    public ViewGroup f44001f;

    /* renamed from: g */
    public C13236z0 f44002g;

    /* renamed from: h */
    public int f44003h;

    /* renamed from: j */
    public View f44005j;

    /* renamed from: k */
    public View f44006k;

    /* renamed from: l */
    public TextView f44007l;

    /* renamed from: m */
    public List<HomeworkInfo> f44008m;

    /* renamed from: n */
    public Button f44009n;

    /* renamed from: o */
    public View f44010o;

    /* renamed from: p */
    public String f44011p;

    /* renamed from: q */
    public String f44012q;

    /* renamed from: r */
    public ViewTopicListFooter f44013r;

    /* renamed from: i */
    public int f44004i = 1;

    /* renamed from: s */
    public Handler f44014s = new Handler();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ExamListFragment$a */
    public class C12839a implements Observer<C32518b<Result<Integer>>> {

        /* renamed from: a */
        public final /* synthetic */ String f44015a;

        public C12839a(final String val$workId) {
            this.f44015a = val$workId;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result<Integer>> response) {
            Result<Integer> result;
            if (!response.m132375f() && response.m132376g() && (result = response.f125855c) != null && result.getData() != null) {
                Iterator it = ExamListFragment.this.f44008m.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    HomeworkInfo homeworkInfo = (HomeworkInfo) it.next();
                    if ((homeworkInfo.getId() + "").equals(this.f44015a)) {
                        homeworkInfo.setStatus(result.getData().intValue());
                        break;
                    }
                }
                ExamListFragment.this.f44002g.notifyDataSetChanged();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ExamListFragment$b */
    public class C12840b implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ String f44017a;

        public C12840b(final String val$workId) {
            this.f44017a = val$workId;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            ExamListFragment.this.m49687D9(this.f44017a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ExamListFragment$c */
    public class C12841c implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ HomeworkInfo f44019a;

        public C12841c(final HomeworkInfo val$info) {
            this.f44019a = val$info;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> response) {
            if (response.m132375f()) {
                return;
            }
            Result result = response.f125855c;
            if (result != null && result.getStatus() == 1) {
                ExamListFragment.this.f44008m.remove(this.f44019a);
                ExamListFragment.this.f44002g.notifyDataSetChanged();
            } else {
                C6518a.m23606k(ExamListFragment.this.getActivity(), "删除失败！").m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ExamListFragment$d */
    public class C12842d implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ HomeworkInfo f44021a;

        public C12842d(final HomeworkInfo val$info) {
            this.f44021a = val$info;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            ExamListFragment.this.m49691y9(this.f44021a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ExamListFragment$e */
    public class C12843e implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ HomeworkInfo f44023a;

        public C12843e(final HomeworkInfo val$info) {
            this.f44023a = val$info;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> response) {
            if (response.m132375f()) {
                return;
            }
            Result result = response.f125855c;
            if (result != null && result.getStatus() == 1) {
                this.f44023a.setStatus(2);
                ExamListFragment.this.f44002g.notifyDataSetChanged();
            } else {
                C6518a.m23606k(ExamListFragment.this.getActivity(), "取消提醒失败！").m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ExamListFragment$f */
    public class C12844f implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ HomeworkInfo f44025a;

        public C12844f(final HomeworkInfo val$info) {
            this.f44025a = val$info;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            ExamListFragment.this.m49689G9(this.f44025a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ExamListFragment$g */
    public class C12845g implements AbsListView.OnScrollListener {
        public C12845g() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            if (scrollState == 0 && view.getLastVisiblePosition() == view.getCount() - 1 && ExamListFragment.this.f44013r.getState() == 0 && ExamListFragment.this.f44013r.m61057f()) {
                ExamListFragment.this.f44013r.m61060i();
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ExamListFragment$h */
    public class C12846h implements ViewTopicListFooter.InterfaceC15833c {
        public C12846h() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewTopicListFooter.InterfaceC15833c
        /* renamed from: i */
        public void mo37059i() {
            ExamListFragment.this.m49686C9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.ExamListFragment$i */
    public class ViewOnClickListenerC12847i implements View.OnClickListener {
        public ViewOnClickListenerC12847i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ExamListFragment$j */
    public class C12848j implements Observer<C32518b<TDataListOld<HomeworkInfo>>> {
        public C12848j() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataListOld<HomeworkInfo>> response) {
            if (response.m132375f()) {
                if (ExamListFragment.this.f44003h == 0) {
                    ExamListFragment.this.f44005j.setVisibility(0);
                    ExamListFragment.this.f44007l.setText(ExamListFragment.this.getString(C8207R.string.something_xuexitong_loaddingandwait));
                    return;
                }
                return;
            }
            ExamListFragment.this.f44005j.setVisibility(8);
            if (response.m132376g()) {
                ExamListFragment.this.m49693z9(response.f125855c);
            } else if (response.m132373d()) {
                C6518a.m23606k(ExamListFragment.this.getActivity(), C41628a.m168537a(response.f125856d)).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ExamListFragment$k */
    public class C12849k implements InterfaceC22118e {
        public C12849k() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            ExamListFragment.this.m49686C9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.ExamListFragment$l */
    public class C12850l implements AdapterView.OnItemClickListener {
        public C12850l() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            HomeworkInfo homeworkInfo = (HomeworkInfo) parent.getItemAtPosition(position);
            if (!TextUtils.isEmpty(homeworkInfo.getDotaskurl())) {
                if (homeworkInfo.getClientExam() == 1) {
                    C6518a.m23606k(ExamListFragment.this.getActivity(), "该试卷只允许在电脑客户端考试").m23623s();
                } else if (System.currentTimeMillis() < homeworkInfo.getTaskopentime()) {
                    C6518a.m23606k(ExamListFragment.this.getActivity(), "该考试未开始，\n将于" + DateUtils.getDateTimeStr(homeworkInfo.getTaskopentime()) + "开放").m23623s();
                } else if (homeworkInfo.getFinishstandard() == null) {
                    C6518a.m23606k(ExamListFragment.this.getActivity(), "试卷找不到啦， \n休息一下再来吧").m23623s();
                } else if (!"0".equals(homeworkInfo.getFinishstandard())) {
                    ExamListFragment.this.m49688E9(homeworkInfo);
                } else {
                    Intent intent = new Intent(ExamListFragment.this.getActivity(), (Class<?>) WebAppViewerActivity.class);
                    WebViewerParams webViewerParams = new WebViewerParams();
                    webViewerParams.setTitle(homeworkInfo.getTitle());
                    webViewerParams.setUseClientTool(2);
                    webViewerParams.setUrl(homeworkInfo.getDotaskurl());
                    intent.putExtra("webViewerParams", webViewerParams);
                    String unused = ExamListFragment.f43999y = homeworkInfo.getId() + "";
                    ExamListFragment.this.getActivity().startActivityForResult(intent, ExamListFragment.f43996v);
                }
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ExamListFragment$m */
    public class C12851m implements Observer<C32518b<C40493b>> {

        /* renamed from: a */
        public final /* synthetic */ HomeworkInfo f44033a;

        public C12851m(final HomeworkInfo val$homeworkInfo) {
            this.f44033a = val$homeworkInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<C40493b> response) {
            if (response.m132375f()) {
                ExamListFragment.this.f44006k.setVisibility(0);
            } else {
                ExamListFragment.this.f44006k.setVisibility(8);
                ExamListFragment.this.m49685A9(this.f44033a, response.f125855c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ExamListFragment$n */
    public class C12852n implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ HomeworkInfo f44035a;

        public C12852n(final HomeworkInfo val$homeworkInfo) {
            this.f44035a = val$homeworkInfo;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            ExamListFragment.this.m49688E9(this.f44035a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.ExamListFragment$o */
    public class ViewOnClickListenerC12853o implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f44037a;

        public ViewOnClickListenerC12853o(final PopupWindow val$pw) {
            this.f44037a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f44037a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: C9 */
    public final void m49686C9() {
        this.f44003h = 0;
        List<HomeworkInfo> list = this.f44008m;
        if (list != null) {
            this.f44003h = list.size() / 20;
        }
        C11582i0.m44510l().m44525q(String.format(C40492a.m164753c3(), 0, this.f44012q, f43995u, 20, Integer.valueOf(this.f44003h * 20), Integer.valueOf(this.f44004i)), this, new C12849k()).observe(getViewLifecycleOwner(), new C12848j());
    }

    /* renamed from: B9 */
    private void m49668B9(View view) {
        ((TextView) view.findViewById(C8207R.id.tvTitle)).setText(C8207R.string.course_exam);
        this.f44010o = view.findViewById(C8207R.id.f152666top);
        this.f44000e = (SwipeListView) view.findViewById(C8207R.id.listView);
        this.f44001f = (ViewGroup) view.findViewById(C8207R.id.vg_no_list_tip);
        this.f44013r = new ViewTopicListFooter(getActivity());
        this.f44000e.m107073x(false);
        this.f44000e.addFooterView(this.f44013r);
        this.f44000e.setOnScrollListener(new C12845g());
        this.f44013r.setTopicListFooterListener(new C12846h());
        this.f44000e.m107217F(SwipeListView.f100641V0);
        this.f44005j = view.findViewById(C8207R.id.viewLoading);
        this.f44006k = view.findViewById(C8207R.id.loadingView);
        this.f44007l = (TextView) view.findViewById(C8207R.id.tvLoading);
        Button button = (Button) view.findViewById(C8207R.id.btnLeft);
        button.setVisibility(0);
        Button button2 = (Button) view.findViewById(C8207R.id.btnRight);
        button.setOnClickListener(this);
        button2.setVisibility(0);
        button2.setOnClickListener(this);
        button2.setBackgroundResource(C25727R.drawable.icon_group_add);
        Button button3 = (Button) view.findViewById(C8207R.id.btnRight2);
        this.f44009n = button3;
        button3.setOnClickListener(new ViewOnClickListenerC12847i());
        this.f44009n.setVisibility(0);
        this.f44009n.setBackgroundResource(C25727R.drawable.ic_topic_search);
        button2.setVisibility(8);
        this.f44009n.setVisibility(8);
    }

    /* renamed from: F9 */
    public static ExamListFragment m49669F9(Bundle args) {
        ExamListFragment examListFragment = new ExamListFragment();
        examListFragment.setArguments(args);
        return examListFragment;
    }

    /* renamed from: A9 */
    public final void m49685A9(HomeworkInfo homeworkInfo, C40493b result) {
        if (result == null) {
            C6518a.m23606k(getActivity(), "获取信息失败...").m23623s();
            return;
        }
        if (!result.f147835a) {
            C6518a.m23606k(getActivity(), result.f147837c).m23623s();
            return;
        }
        if (result.f147836b) {
            C22674c.m90871b(getActivity(), homeworkInfo.getTitle(), homeworkInfo.getDotaskurl());
            return;
        }
        String str = String.format("须完成任务点%s方可参加该考试，请继续学习完成规定任务点再来吧！", homeworkInfo.getFinishstandard() + C34306j.f129810a);
        View viewInflate = LayoutInflater.from(getActivity()).inflate(C8207R.layout.pw_exam_tip, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1, true);
        popupWindow.setAnimationStyle(C25727R.style.popup_window);
        popupWindow.showAtLocation(viewInflate.findViewById(C8207R.id.exam_parent), 17, 0, 0);
        C6778g.m24682d().m24684b(popupWindow);
        ((TextView) viewInflate.findViewById(C8207R.id.exam_tip)).setText(str);
        ((Button) viewInflate.findViewById(C8207R.id.exam_know)).setOnClickListener(new ViewOnClickListenerC12853o(popupWindow));
    }

    /* renamed from: G9 */
    public final void m49689G9(final HomeworkInfo info) {
        this.f44000e.m107220N();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        C11582i0.m44510l().m44528t(String.format(C40492a.m164669I1(), puid, info.getId() + ""), this, new C12844f(info)).observe(this, new C12843e(info));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == f43996v) {
            getActivity();
            if (resultCode == -1) {
                m49687D9(f43999y);
                return;
            }
        }
        if (requestCode == 26744) {
            getActivity();
            if (resultCode == -1) {
                m49686C9();
            }
        }
    }

    /* renamed from: y9 */
    public final void m49691y9(final HomeworkInfo info) {
        this.f44000e.m107220N();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        C11582i0.m44510l().m44513d(String.format(C40492a.m164845v0(), puid, info.getId() + ""), this, new C12842d(info)).observe(this, new C12841c(info));
    }

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9993y3, com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: z1 */
    public void mo32498z1(boolean show) {
        if (show) {
            this.f44001f.setVisibility(0);
        } else {
            this.f44001f.setVisibility(8);
        }
    }

    /* renamed from: z9 */
    public final void m49693z9(TDataListOld<HomeworkInfo> data) {
        this.f44013r.m61058g();
        if (!data.isResult()) {
            C6518a.m23606k(getActivity(), "获取考试列表失败！").m23623s();
            return;
        }
        List<HomeworkInfo> data2 = data.getData();
        if (data2 != null) {
            this.f44008m.addAll(data2);
            if (!TextUtils.isEmpty(this.f44011p)) {
                for (int size = this.f44008m.size() - 1; size >= 0; size--) {
                    String title = this.f44008m.get(size).getTitle();
                    if (title == null || !title.contains(this.f44011p)) {
                        this.f44008m.remove(size);
                    }
                }
            }
            this.f44002g.notifyDataSetChanged();
            if (data2.size() < 20) {
                this.f44013r.m61059h(false, false);
            } else {
                this.f44013r.m61059h(true, false);
            }
            if (this.f44008m.isEmpty()) {
                mo32498z1(true);
            }
        }
    }

    /* renamed from: D9 */
    public final void m49687D9(final String workId) {
        C11582i0.m44510l().m44526r(String.format(C40492a.m164753c3(), workId, this.f44012q, f43995u, 20, Integer.valueOf(this.f44003h * 20), Integer.valueOf(this.f44004i)), this, new C12840b(workId)).observe(this, new C12839a(workId));
    }

    /* renamed from: E9 */
    public final void m49688E9(final HomeworkInfo homeworkInfo) {
        C11582i0.m44510l().m44520k(String.format(C40492a.m164640C0(), homeworkInfo.getTaskrefid(), homeworkInfo.getCourseId() + "", homeworkInfo.getClassid() + ""), this, new C12852n(homeworkInfo)).observe(this, new C12851m(homeworkInfo));
    }

    @Override // com.chaoxing.mobile.fanya.p229ui.C13236z0.a
    /* renamed from: i6 */
    public void mo49690i6(HomeworkInfo info) {
        m49691y9(info);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f44011p = arguments.getString("kw");
            this.f44010o.setVisibility(8);
        }
        this.f44008m = new ArrayList();
        C13236z0 c13236z0 = new C13236z0(getActivity(), this.f44008m);
        this.f44002g = c13236z0;
        c13236z0.m50894g(this);
        this.f44000e.setAdapter((BaseAdapter) this.f44002g);
        this.f44000e.setOnItemClickListener(new C12850l());
        this.f44000e.setOpenLongClickMod(false);
        this.f44012q = AccountManager.m97946E().m97969F().getPuid();
        m49686C9();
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
        m49668B9(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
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

    @Override // com.chaoxing.mobile.fanya.p229ui.C13236z0.a
    /* renamed from: z8 */
    public void mo49692z8(HomeworkInfo info) {
        m49689G9(info);
    }
}
