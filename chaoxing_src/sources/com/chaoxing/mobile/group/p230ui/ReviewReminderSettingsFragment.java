package com.chaoxing.mobile.group.p230ui;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.RemindListBean;
import com.chaoxing.mobile.group.branch.TopicParseList;
import com.chaoxing.mobile.group.p230ui.ReminderSettingsAdapter;
import com.chaoxing.mobile.group.viewmodel.TopicDetailViewModel;
import com.chaoxing.mobile.group.widget.TopicListFooter;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.ListFooter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ReviewReminderSettingsFragment extends BaseFragment implements View.OnClickListener {

    /* renamed from: D */
    public static final int f53537D = 4065;

    /* renamed from: E */
    public static final int f53538E = 28931;

    /* renamed from: e */
    public Activity f53542e;

    /* renamed from: f */
    public SwipeRecyclerView f53543f;

    /* renamed from: g */
    public View f53544g;

    /* renamed from: h */
    public TextView f53545h;

    /* renamed from: i */
    public View f53546i;

    /* renamed from: j */
    public View f53547j;

    /* renamed from: k */
    public TextView f53548k;

    /* renamed from: l */
    public Button f53549l;

    /* renamed from: m */
    public Button f53550m;

    /* renamed from: n */
    public Button f53551n;

    /* renamed from: o */
    public Button f53552o;

    /* renamed from: p */
    public Button f53553p;

    /* renamed from: q */
    public TopicListFooter f53554q;

    /* renamed from: r */
    public TopicDetailViewModel f53555r;

    /* renamed from: t */
    public ReminderSettingsAdapter f53557t;

    /* renamed from: u */
    public boolean f53558u;

    /* renamed from: v */
    public int f53559v;

    /* renamed from: w */
    public Group f53560w;

    /* renamed from: y */
    public List<RemindListBean> f53562y;

    /* renamed from: s */
    public List<RemindListBean> f53556s = new ArrayList();

    /* renamed from: x */
    public List<RemindListBean> f53561x = new ArrayList();

    /* renamed from: z */
    public String f53563z = "";

    /* renamed from: A */
    public Handler f53539A = new Handler();

    /* renamed from: B */
    public ReminderSettingsAdapter.InterfaceC15294h f53540B = new C15311e();

    /* renamed from: C */
    public ReminderSettingsAdapter.InterfaceC15295i f53541C = new C15312f();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ReviewReminderSettingsFragment$a */
    public class C15307a implements Observer<TData<TopicParseList<RemindListBean>>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.ReviewReminderSettingsFragment$a$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ReviewReminderSettingsFragment.this.m59134R9();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C15307a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<TopicParseList<RemindListBean>> pStringTData) {
            ReviewReminderSettingsFragment.this.f53547j.setVisibility(8);
            if (pStringTData.getResult() != 1) {
                ReviewReminderSettingsFragment.this.f53546i.setVisibility(8);
                ReviewReminderSettingsFragment.this.f53552o.setVisibility(8);
                ReviewReminderSettingsFragment.this.f53544g.setVisibility(0);
                if (TextUtils.isEmpty(pStringTData.getErrorMsg())) {
                    return;
                }
                C6518a.m23606k(ReviewReminderSettingsFragment.this.f53542e, pStringTData.getErrorMsg()).m23623s();
                return;
            }
            if (pStringTData.getData() != null) {
                if (C26117w.m106867s(ReviewReminderSettingsFragment.this.f53563z)) {
                    ReviewReminderSettingsFragment.this.f53556s.clear();
                }
                ReviewReminderSettingsFragment.this.f53563z = pStringTData.getData().getLastValue();
                int lastPage = pStringTData.getData().getLastPage();
                ReviewReminderSettingsFragment.this.f53562y = pStringTData.getData().getList();
                if (ReviewReminderSettingsFragment.this.f53562y == null || ReviewReminderSettingsFragment.this.f53562y.isEmpty()) {
                    ReviewReminderSettingsFragment.this.f53552o.setVisibility(8);
                    ReviewReminderSettingsFragment.this.f53544g.setVisibility(0);
                    ReviewReminderSettingsFragment.this.f53546i.setVisibility(8);
                } else {
                    if (!ReviewReminderSettingsFragment.this.f53558u) {
                        ReviewReminderSettingsFragment.this.f53552o.setVisibility(0);
                    }
                    ReviewReminderSettingsFragment.this.f53544g.setVisibility(8);
                    ReviewReminderSettingsFragment.this.f53556s.addAll(ReviewReminderSettingsFragment.this.f53562y);
                    ReviewReminderSettingsFragment.this.f53546i.setVisibility(0);
                }
                if (ReviewReminderSettingsFragment.this.f53557t != null) {
                    ReviewReminderSettingsFragment.this.f53557t.notifyDataSetChanged();
                }
                if (lastPage != 1) {
                    ReviewReminderSettingsFragment.this.f53554q.setLoadEnable(true);
                    ReviewReminderSettingsFragment.this.f53554q.m61890h();
                } else if (ReviewReminderSettingsFragment.this.f53562y.isEmpty()) {
                    ReviewReminderSettingsFragment.this.f53554q.setLoadEnable(false);
                } else {
                    ReviewReminderSettingsFragment.this.f53554q.setLoadEnable(true);
                    ReviewReminderSettingsFragment.this.f53554q.m61888f();
                }
                ReviewReminderSettingsFragment.this.f53539A.postDelayed(new a(), 100L);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ReviewReminderSettingsFragment$b */
    public class DialogInterfaceOnClickListenerC15308b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f53565a;

        public DialogInterfaceOnClickListenerC15308b(final CustomerDialog val$cd) {
            this.f53565a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f53565a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ReviewReminderSettingsFragment$c */
    public class DialogInterfaceOnClickListenerC15309c implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f53567a;

        public DialogInterfaceOnClickListenerC15309c(final String val$uuids) {
            this.f53567a = val$uuids;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ReviewReminderSettingsFragment.this.m59156I9(this.f53567a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ReviewReminderSettingsFragment$d */
    public class C15310d implements Observer<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ String f53569a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.ReviewReminderSettingsFragment$d$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ReviewReminderSettingsFragment.this.m59134R9();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C15310d(final String val$uuids) {
            this.f53569a = val$uuids;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> pStringTData) {
            ReviewReminderSettingsFragment.this.f53547j.setVisibility(8);
            if (pStringTData.getResult() != 1) {
                if (TextUtils.isEmpty(pStringTData.getErrorMsg())) {
                    return;
                }
                C6518a.m23606k(ReviewReminderSettingsFragment.this.f53542e, pStringTData.getErrorMsg()).m23623s();
                return;
            }
            if (ReviewReminderSettingsFragment.this.f53556s != null && !ReviewReminderSettingsFragment.this.f53556s.isEmpty()) {
                for (int size = ReviewReminderSettingsFragment.this.f53556s.size() - 1; size >= 0; size--) {
                    RemindListBean remindListBean = (RemindListBean) ReviewReminderSettingsFragment.this.f53556s.get(size);
                    if (!ReviewReminderSettingsFragment.this.f53561x.isEmpty()) {
                        for (int i11 = 0; i11 < ReviewReminderSettingsFragment.this.f53561x.size(); i11++) {
                            if (TextUtils.equals(((RemindListBean) ReviewReminderSettingsFragment.this.f53561x.get(i11)).getUuid(), remindListBean.getUuid())) {
                                ReviewReminderSettingsFragment.this.f53556s.remove(remindListBean);
                            }
                        }
                    } else if (TextUtils.equals(this.f53569a, remindListBean.getUuid())) {
                        ReviewReminderSettingsFragment.this.f53556s.remove(remindListBean);
                    }
                }
            }
            if (ReviewReminderSettingsFragment.this.f53557t != null) {
                ReviewReminderSettingsFragment.this.f53557t.notifyDataSetChanged();
            }
            C6518a.m23606k(ReviewReminderSettingsFragment.this.f53542e, pStringTData.getMsg()).m23623s();
            ReviewReminderSettingsFragment.this.m59135S9();
            Intent intent = new Intent();
            intent.putParcelableArrayListExtra("listLabelArray", (ArrayList) ReviewReminderSettingsFragment.this.f53556s);
            ReviewReminderSettingsFragment.this.getActivity().setResult(-1, intent);
            if (ReviewReminderSettingsFragment.this.f53558u) {
                if (ReviewReminderSettingsFragment.this.f53556s.isEmpty()) {
                    ReviewReminderSettingsFragment.this.getActivity().finish();
                }
            } else if (ReviewReminderSettingsFragment.this.f53556s == null || ReviewReminderSettingsFragment.this.f53556s.isEmpty()) {
                ReviewReminderSettingsFragment.this.f53552o.setVisibility(8);
                ReviewReminderSettingsFragment.this.f53544g.setVisibility(0);
            } else {
                ReviewReminderSettingsFragment.this.f53552o.setVisibility(0);
                ReviewReminderSettingsFragment.this.f53544g.setVisibility(8);
            }
            ReviewReminderSettingsFragment.this.f53539A.postDelayed(new a(), 100L);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ReviewReminderSettingsFragment$e */
    public class C15311e implements ReminderSettingsAdapter.InterfaceC15294h {
        @Override // com.chaoxing.mobile.group.p230ui.ReminderSettingsAdapter.InterfaceC15294h
        /* renamed from: b */
        public boolean mo59073b(RemindListBean item) {
            return false;
        }

        @Override // com.chaoxing.mobile.group.p230ui.ReminderSettingsAdapter.InterfaceC15294h
        /* renamed from: c */
        public void mo59074c(TopicFolderListItem itemView, RemindListBean folder) {
            itemView.m60119g(true);
            if (folder == null) {
                return;
            }
            ReviewReminderSettingsFragment.this.m59160P9(folder.getUuid());
        }

        @Override // com.chaoxing.mobile.group.p230ui.ReminderSettingsAdapter.InterfaceC15294h
        /* renamed from: e */
        public void mo59076e(TopicFolderListItem itemView, RemindListBean folder) {
            itemView.m60119g(true);
            ReviewReminderSettingsFragment.this.m59155H9(folder);
        }

        @Override // com.chaoxing.mobile.group.p230ui.ReminderSettingsAdapter.InterfaceC15294h
        /* renamed from: f */
        public boolean mo59077f(RemindListBean item) {
            return false;
        }

        public C15311e() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.ReminderSettingsAdapter.InterfaceC15294h
        /* renamed from: a */
        public void mo59072a(TopicFolderListItem itemView, RemindListBean folder) {
            ReviewReminderSettingsFragment.this.m59133Q9();
        }

        @Override // com.chaoxing.mobile.group.p230ui.ReminderSettingsAdapter.InterfaceC15294h
        /* renamed from: g */
        public void mo59078g(RemindListBean item, View pView) {
            ReviewReminderSettingsFragment.this.m59157J9(item);
        }

        @Override // com.chaoxing.mobile.group.p230ui.ReminderSettingsAdapter.InterfaceC15294h
        /* renamed from: d */
        public void mo59075d(RemindListBean folder, boolean checked) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ReviewReminderSettingsFragment$f */
    public class C15312f implements ReminderSettingsAdapter.InterfaceC15295i {
        public C15312f() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.ReminderSettingsAdapter.InterfaceC15295i
        /* renamed from: a */
        public void mo59079a(boolean selected, RemindListBean resource) {
            if (!selected) {
                Iterator it = ReviewReminderSettingsFragment.this.f53561x.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (C26117w.m106852d(((RemindListBean) it.next()).getUuid() + "", resource.getUuid() + "")) {
                        it.remove();
                        break;
                    }
                }
            } else {
                ReviewReminderSettingsFragment.this.f53561x.add(resource);
            }
            ReviewReminderSettingsFragment.this.m59136T9();
            ReviewReminderSettingsFragment.this.m59135S9();
        }

        @Override // com.chaoxing.mobile.group.p230ui.ReminderSettingsAdapter.InterfaceC15295i
        /* renamed from: b */
        public boolean mo59080b(RemindListBean resource) {
            Iterator it = ReviewReminderSettingsFragment.this.f53561x.iterator();
            while (it.hasNext()) {
                if (C26117w.m106852d(((RemindListBean) it.next()).getUuid() + "", resource.getUuid() + "")) {
                    return true;
                }
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ReviewReminderSettingsFragment$g */
    public class C15313g implements ListFooter.InterfaceC26135b {
        public C15313g() {
        }

        @Override // com.fanzhou.widget.ListFooter.InterfaceC26135b
        /* renamed from: b */
        public void mo26402b() {
            ReviewReminderSettingsFragment.this.m59159O9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ReviewReminderSettingsFragment$h */
    public class C15314h extends RecyclerView.OnScrollListener {
        public C15314h() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int dx2, int dy2) {
            super.onScrolled(recyclerView, dx2, dy2);
            if (!ReviewReminderSettingsFragment.this.f53543f.canScrollVertically(1) && ReviewReminderSettingsFragment.this.f53554q.getStatus() == 0) {
                ReviewReminderSettingsFragment.this.f53554q.m61893k();
            }
            ReviewReminderSettingsFragment.this.f53543f.canScrollVertically(-1);
        }
    }

    /* renamed from: M9 */
    private void m59131M9() {
        this.f53554q.setOnLoadMoreListener(new C15313g());
        this.f53543f.addOnScrollListener(new C15314h());
    }

    /* renamed from: N9 */
    private boolean m59132N9() {
        List<RemindListBean> list = this.f53556s;
        if (list == null || list.isEmpty()) {
            return false;
        }
        for (RemindListBean remindListBean : this.f53556s) {
            for (RemindListBean remindListBean2 : this.f53561x) {
                if (C26117w.m106852d(remindListBean.getUuid() + "", remindListBean2.getUuid() + "")) {
                    if (C26117w.m106852d(remindListBean.getUuid() + "", remindListBean2.getUuid() + "")) {
                        break;
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q9 */
    public void m59133Q9() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("choiceModel", true);
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f53560w);
        bundle.putParcelableArrayList("listTopicTag", (ArrayList) this.f53556s);
        C8107h.m31048c(this.f53542e, ReviewReminderSettingsFragment.class, bundle, 4065);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R9 */
    public void m59134R9() {
        if (this.f53554q.getStatus() == 2) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f53543f.getLayoutManager();
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            if ((this.f53543f.getAdapter().getItemCount() - this.f53543f.getHeaderCount()) - this.f53543f.getFooterCount() <= iFindLastVisibleItemPosition - linearLayoutManager.findFirstVisibleItemPosition() || iFindLastVisibleItemPosition == -1) {
                this.f53554q.setLoadEnable(false);
            } else {
                this.f53554q.setLoadEnable(true);
                this.f53554q.m61888f();
            }
            this.f53557t.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S9 */
    public void m59135S9() {
        if (!this.f53558u) {
            this.f53553p.setVisibility(8);
            return;
        }
        if (this.f53561x.isEmpty()) {
            this.f53553p.setTextColor(Color.parseColor("#B3B3B3"));
            this.f53553p.setBackgroundColor(Color.parseColor("#F5F6F8"));
        } else {
            this.f53553p.setTextColor(-1);
            this.f53553p.setBackgroundColor(Color.parseColor("#3E9CFA"));
        }
        this.f53553p.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T9 */
    public void m59136T9() {
        if (!this.f53558u) {
            this.f53550m.setVisibility(8);
            return;
        }
        if (m59132N9()) {
            this.f53550m.setText(C8207R.string.grouplist_CancelAll);
        } else {
            this.f53550m.setText(C8207R.string.grouplist_SelectAll);
        }
        this.f53550m.setTextColor(Color.parseColor(WheelView.f45509w));
        this.f53550m.setVisibility(0);
    }

    /* renamed from: U9 */
    private void m59137U9() {
        if (this.f53556s == null) {
            return;
        }
        if (m59132N9()) {
            this.f53561x.clear();
        } else {
            this.f53561x.clear();
            this.f53561x.addAll(this.f53556s);
        }
        this.f53557t.notifyDataSetChanged();
        m59136T9();
        m59135S9();
    }

    private void initView(View pView) {
        this.f53546i = pView.findViewById(C8207R.id.ll_cz_hint);
        this.f53548k = (TextView) pView.findViewById(C8207R.id.tvTitle);
        Button button = (Button) pView.findViewById(C8207R.id.btnLeft);
        this.f53549l = button;
        button.setOnClickListener(this);
        Button button2 = (Button) pView.findViewById(C8207R.id.btnLeft2);
        this.f53550m = button2;
        button2.setOnClickListener(this);
        Button button3 = (Button) pView.findViewById(C8207R.id.btnRight);
        this.f53551n = button3;
        button3.setCompoundDrawablesWithIntrinsicBounds(C25727R.drawable.icon_group_add, 0, 0, 0);
        this.f53551n.setOnClickListener(this);
        Button button4 = (Button) pView.findViewById(C8207R.id.btnRight2);
        this.f53552o = button4;
        button4.setText(C8207R.string.common_edit);
        this.f53552o.setOnClickListener(this);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) pView.findViewById(C8207R.id.lvTopic);
        this.f53543f = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(this.f53542e));
        View viewFindViewById = pView.findViewById(C8207R.id.pbWait);
        this.f53547j = viewFindViewById;
        viewFindViewById.setVisibility(8);
        View viewFindViewById2 = pView.findViewById(C8207R.id.ll_no_tag_view);
        this.f53544g = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        TextView textView = (TextView) pView.findViewById(C8207R.id.tv_no_data_tip);
        this.f53545h = textView;
        textView.setOnClickListener(this);
        Button button5 = (Button) pView.findViewById(C8207R.id.btn_delete);
        this.f53553p = button5;
        button5.setOnClickListener(this);
        if (this.f53558u) {
            this.f53548k.setText(C8207R.string.common_batch_edit);
        } else {
            this.f53548k.setText(getString(C8207R.string.Audit_reminder_settings));
        }
        ReminderSettingsAdapter reminderSettingsAdapter = new ReminderSettingsAdapter(this.f53542e, this.f53556s);
        this.f53557t = reminderSettingsAdapter;
        reminderSettingsAdapter.m59067v(this.f53558u);
        if (this.f53558u) {
            this.f53557t.m59070y(this.f53541C);
        }
        this.f53557t.m59069x(this.f53540B);
        this.f53543f.setAdapter(this.f53557t);
        TopicListFooter topicListFooter = new TopicListFooter(getActivity());
        this.f53554q = topicListFooter;
        this.f53543f.m131409b(topicListFooter);
        this.f53554q.setLoadEnable(false);
        this.f53552o.setVisibility(8);
        if (this.f53558u) {
            this.f53551n.setVisibility(8);
        } else {
            this.f53551n.setVisibility(0);
        }
        m59136T9();
        m59135S9();
        m59131M9();
    }

    /* renamed from: H9 */
    public void m59155H9(RemindListBean remindListBean) {
        Intent intent = new Intent(this.f53542e, (Class<?>) CreateNewEmergencyActivity.class);
        intent.putExtra(CreateTopicActivityNew.f51311b1, this.f53560w);
        intent.putExtra("remindListBean", remindListBean);
        startActivityForResult(intent, 28931);
    }

    /* renamed from: L9 */
    public final void m59158L9(List<RemindListBean> pTagInfoList) {
        if (pTagInfoList == null || pTagInfoList.isEmpty()) {
            return;
        }
        this.f53544g.setVisibility(8);
        this.f53556s.addAll(pTagInfoList);
        this.f53557t.notifyDataSetChanged();
    }

    /* renamed from: O9 */
    public final void m59159O9() {
        if (this.f53560w == null) {
            return;
        }
        this.f53547j.setVisibility(0);
        HashMap map = new HashMap();
        map.put("bbsid", this.f53560w.getBbsid());
        map.put("lastValue", this.f53563z);
        this.f53555r.m61634E(map, this.f53560w.getBbsid()).observe(this, new C15307a());
    }

    /* renamed from: P9 */
    public final void m59160P9(String uuids) {
        CustomerDialog customerDialog = new CustomerDialog(this.f53542e);
        customerDialog.m24858C("确认删除？");
        customerDialog.m24864I(getString(C8207R.string.topiclist_code_Cancel), new DialogInterfaceOnClickListenerC15308b(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.topiclist_code_Delete), new DialogInterfaceOnClickListenerC15309c(uuids));
        customerDialog.show();
    }

    /* renamed from: K9 */
    private void m59130K9() {
        m59159O9();
    }

    /* renamed from: I9 */
    public final void m59156I9(String uuids) {
        if (TextUtils.isEmpty(uuids)) {
            return;
        }
        this.f53547j.setVisibility(0);
        HashMap map = new HashMap();
        map.put("bbsid", this.f53560w.getBbsid());
        map.put("uuids", uuids);
        this.f53555r.m61671q(map, this.f53560w.getBbsid()).observe(this, new C15310d(uuids));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1) {
            if (requestCode == 28931 || requestCode == 4065) {
                this.f53563z = "";
                m59159O9();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f53542e = getActivity();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.btnLeft) {
            this.f53542e.onBackPressed();
        } else if (v11.getId() != C8207R.id.btnRight && v11.getId() != C8207R.id.tv_no_data_tip) {
            if (v11.getId() == C8207R.id.btnRight2) {
                m59133Q9();
            } else if (v11.getId() == C8207R.id.btn_delete) {
                List<RemindListBean> list = this.f53561x;
                if (list != null && !list.isEmpty()) {
                    String strSubstring = "";
                    for (int i11 = 0; i11 < this.f53561x.size(); i11++) {
                        strSubstring = strSubstring + this.f53561x.get(i11).getUuid() + ",";
                    }
                    if (!TextUtils.isEmpty(strSubstring)) {
                        strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                    }
                    m59160P9(strSubstring);
                }
            } else if (v11.getId() == C8207R.id.btnLeft2) {
                m59137U9();
            }
        } else {
            m59155H9(null);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_reviewremindersetting_list, (ViewGroup) null);
        this.f53555r = (TopicDetailViewModel) new ViewModelProvider(this).get(TopicDetailViewModel.class);
        Bundle arguments = getArguments();
        this.f53558u = arguments.getBoolean("choiceModel", false);
        this.f53559v = arguments.getInt("from", 0);
        this.f53560w = (Group) arguments.getParcelable(CreateTopicActivityNew.f51311b1);
        initView(viewInflate);
        if (this.f53558u) {
            m59158L9(arguments.getParcelableArrayList("listTopicTag"));
        } else {
            m59130K9();
        }
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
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

    /* renamed from: J9 */
    public final void m59157J9(RemindListBean pItem) {
    }
}
