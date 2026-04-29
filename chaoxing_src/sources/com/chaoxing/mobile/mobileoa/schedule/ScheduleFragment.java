package com.chaoxing.mobile.mobileoa.schedule;

import android.R;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.mobileoa.schedule.DialogC17259k;
import com.chaoxing.mobile.mobileoa.schedule.DialogC17260l;
import com.chaoxing.mobile.mobileoa.schedule.ScheduleRecycleViewAdapter;
import com.chaoxing.mobile.mobileoa.schedule.ViewOnClickListenerC17252d;
import com.chaoxing.mobile.mobileoa.schedule.p237ui.TodoHeaderView;
import com.chaoxing.mobile.mobileoa.schedule.viewmodel.ScheduleListViewModel;
import com.chaoxing.mobile.util.C22766f;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import com.yanzhenjie.recyclerview.widget.DefaultItemDecoration;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import n30.InterfaceC37865b;
import n30.InterfaceC37867d;
import p509d9.InterfaceC32467c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ScheduleFragment extends BaseFragment implements InterfaceC32467c, View.OnClickListener, DialogC17259k.h, ScheduleRecycleViewAdapter.InterfaceC17241d {

    /* renamed from: F */
    public static final int f61541F = 4097;

    /* renamed from: e */
    public ImageView f61547e;

    /* renamed from: f */
    public ImageView f61548f;

    /* renamed from: g */
    public RelativeLayout f61549g;

    /* renamed from: h */
    public View f61550h;

    /* renamed from: i */
    public Button f61551i;

    /* renamed from: j */
    public Button f61552j;

    /* renamed from: k */
    public TextView f61553k;

    /* renamed from: l */
    public TextView f61554l;

    /* renamed from: m */
    public SwipeRecyclerView f61555m;

    /* renamed from: n */
    public SwipeRefreshLayout f61556n;

    /* renamed from: o */
    public ScheduleRecycleViewAdapter f61557o;

    /* renamed from: p */
    public DialogC17259k f61558p;

    /* renamed from: q */
    public ViewOnClickListenerC17252d f61559q;

    /* renamed from: t */
    public ScheduleListViewModel f61562t;

    /* renamed from: u */
    public TodoHeaderView f61563u;

    /* renamed from: r */
    public List<ScheduleInfo> f61560r = new ArrayList();

    /* renamed from: s */
    public int f61561s = 0;

    /* renamed from: v */
    public ViewOnClickListenerC17252d.a f61564v = new C17228j();

    /* renamed from: w */
    public SwipeRefreshLayout.OnRefreshListener f61565w = new C17229k();

    /* renamed from: x */
    public InterfaceC37626h f61566x = new C17231m();

    /* renamed from: y */
    public InterfaceC37623e f61567y = new C17232n();

    /* renamed from: z */
    public InterfaceC37865b f61568z = new C17233o();

    /* renamed from: A */
    public InterfaceC37867d f61542A = new C17234p();

    /* renamed from: B */
    public int f61543B = 0;

    /* renamed from: C */
    public InterfaceC17269u f61544C = new C17224f();

    /* renamed from: D */
    public InterfaceC17269u f61545D = new C17225g();

    /* renamed from: E */
    public InterfaceC17269u f61546E = new C17226h();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.ScheduleFragment$a */
    public class C17219a implements DialogC17260l.b {

        /* renamed from: a */
        public final /* synthetic */ int f61569a;

        public C17219a(final int val$position) {
            this.f61569a = val$position;
        }

        @Override // com.chaoxing.mobile.mobileoa.schedule.DialogC17260l.b
        /* renamed from: V0 */
        public void mo66729V0(long j11, boolean z11, long j12) throws Throwable {
            ScheduleInfo scheduleInfoM66834p = C17255g.m66790i(ScheduleFragment.this.getContext()).m66834p(ScheduleFragment.this.f61560r.get(this.f61569a).getCid());
            if (j11 != 0) {
                ScheduleFragment.this.f61560r.get(this.f61569a).setHappentime(j11);
            }
            ScheduleFragment.this.f61560r.get(this.f61569a).setSid(scheduleInfoM66834p.getSid());
            ScheduleFragment.this.f61560r.get(this.f61569a).setRemindtime(j12);
            ScheduleFragment.this.f61560r.get(this.f61569a).setRemindState(z11 ? 1 : 0);
            ScheduleFragment.this.f61560r.get(this.f61569a).setReadstate(0);
            C17266r.m66897e(ScheduleFragment.this.getContext()).m66905i(ScheduleFragment.this.f61560r.get(this.f61569a));
            ScheduleFragment.this.f61557o.notifyItemChanged(this.f61569a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.ScheduleFragment$b */
    public class DialogInterfaceOnClickListenerC17220b implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC17220b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.ScheduleFragment$c */
    public class DialogInterfaceOnClickListenerC17221c implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f61572a;

        public DialogInterfaceOnClickListenerC17221c(final int val$position) {
            this.f61572a = val$position;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C17266r.m66897e(ScheduleFragment.this.getContext()).m66900c(ScheduleFragment.this.getContext(), ScheduleFragment.this.f61560r.get(this.f61572a));
            ScheduleFragment.this.f61560r.remove(this.f61572a);
            ScheduleFragment.this.f61557o.notifyItemRemoved(this.f61572a);
            ScheduleFragment scheduleFragment = ScheduleFragment.this;
            scheduleFragment.m66750r9(scheduleFragment.f61561s);
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.ScheduleFragment$d */
    public class DialogInterfaceOnClickListenerC17222d implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC17222d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.ScheduleFragment$e */
    public class DialogInterfaceOnClickListenerC17223e implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC17223e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            ScheduleFragment.this.getActivity().finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.ScheduleFragment$f */
    public class C17224f implements InterfaceC17269u {
        public C17224f() {
        }

        @Override // com.chaoxing.mobile.mobileoa.schedule.InterfaceC17269u
        /* renamed from: b */
        public void mo66753b() {
            if (ScheduleFragment.this.isAdded()) {
                C17265q.m66895g(ScheduleFragment.this.getContext(), AccountManager.m97946E().m97969F().getUid(), ScheduleFragment.this.f61545D);
            }
        }

        @Override // com.chaoxing.mobile.mobileoa.schedule.InterfaceC17269u
        /* renamed from: a */
        public void mo66752a() {
            C6335d.m22919d().mo22909i("scheduleOA", "标签推送失败");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.ScheduleFragment$g */
    public class C17225g implements InterfaceC17269u {
        public C17225g() {
        }

        @Override // com.chaoxing.mobile.mobileoa.schedule.InterfaceC17269u
        /* renamed from: a */
        public void mo66752a() {
            C6335d.m22919d().mo22909i("scheduleOA", "待办推送失败");
        }

        @Override // com.chaoxing.mobile.mobileoa.schedule.InterfaceC17269u
        /* renamed from: b */
        public void mo66753b() {
            C6335d.m22919d().mo22909i("scheduleOA", "待办推送成功");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.ScheduleFragment$h */
    public class C17226h implements InterfaceC17269u {
        public C17226h() {
        }

        @Override // com.chaoxing.mobile.mobileoa.schedule.InterfaceC17269u
        /* renamed from: a */
        public void mo66752a() {
            ScheduleFragment.this.f61556n.setRefreshing(false);
        }

        @Override // com.chaoxing.mobile.mobileoa.schedule.InterfaceC17269u
        /* renamed from: b */
        public void mo66753b() {
            ScheduleFragment.this.f61556n.setRefreshing(false);
            if (ScheduleFragment.this.isAdded()) {
                ScheduleFragment scheduleFragment = ScheduleFragment.this;
                scheduleFragment.m66750r9(scheduleFragment.f61561s);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.ScheduleFragment$i */
    public class C17227i implements Observer<List<ScheduleInfo>> {
        public C17227i() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<ScheduleInfo> products) {
            ScheduleFragment.this.f61560r.clear();
            if (products != null) {
                ScheduleFragment.this.f61560r.addAll(products);
            }
            ScheduleFragment.this.f61549g.setVisibility(C22766f.m91330a(products) ? 0 : 8);
            ScheduleFragment.this.f61555m.setLayoutManager(new LinearLayoutManager(ScheduleFragment.this.getContext()));
            ScheduleFragment scheduleFragment = ScheduleFragment.this;
            scheduleFragment.f61557o = new ScheduleRecycleViewAdapter(scheduleFragment, scheduleFragment.f61560r);
            ScheduleFragment scheduleFragment2 = ScheduleFragment.this;
            scheduleFragment2.f61557o.m66763o(scheduleFragment2);
            ScheduleFragment scheduleFragment3 = ScheduleFragment.this;
            scheduleFragment3.f61557o.m66762n(scheduleFragment3.f61560r);
            ScheduleFragment scheduleFragment4 = ScheduleFragment.this;
            scheduleFragment4.f61555m.setAdapter(scheduleFragment4.f61557o);
            C6335d.m22919d().mo22909i("scheduleOA", ScheduleFragment.this.f61560r.size() + "");
            ScheduleFragment scheduleFragment5 = ScheduleFragment.this;
            scheduleFragment5.f61555m.scrollToPosition(scheduleFragment5.f61543B);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.ScheduleFragment$j */
    public class C17228j implements ViewOnClickListenerC17252d.a {
        public C17228j() {
        }

        @Override // com.chaoxing.mobile.mobileoa.schedule.ViewOnClickListenerC17252d.a
        /* renamed from: a */
        public void mo66755a(int selectedSortFlag) {
            ScheduleFragment scheduleFragment = ScheduleFragment.this;
            scheduleFragment.f61561s = selectedSortFlag;
            C22775j0.m91369h(scheduleFragment.getContext(), "ScheduleSortFlag", selectedSortFlag);
            ScheduleFragment scheduleFragment2 = ScheduleFragment.this;
            scheduleFragment2.m66750r9(scheduleFragment2.f61561s);
            ScheduleFragment.this.f61559q.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.ScheduleFragment$k */
    public class C17229k implements SwipeRefreshLayout.OnRefreshListener {
        public C17229k() {
        }

        @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
        public void onRefresh() {
            ScheduleFragment scheduleFragment = ScheduleFragment.this;
            scheduleFragment.f61543B = 0;
            if (C33960f.m137136l(scheduleFragment.getContext())) {
                C17265q.m66893e(ScheduleFragment.this.getContext(), AccountManager.m97946E().m97969F().getUid(), ScheduleFragment.this.f61546E);
            } else {
                ScheduleFragment.this.f61556n.setRefreshing(false);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.ScheduleFragment$l */
    public class C17230l implements C8162a.d {
        @Override // com.chaoxing.library.helper.C8162a.d
        /* renamed from: Y0 */
        public boolean mo31060Y0(Activity activity, boolean isVisible, int heightDiff) {
            return false;
        }

        public C17230l() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.ScheduleFragment$m */
    public class C17231m implements InterfaceC37626h {
        public C17231m() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f swipeLeftMenu, C37624f swipeRightMenu, int position) {
            Resources resources;
            int i11;
            int itemViewType = ScheduleFragment.this.f61557o.getItemViewType(position);
            if (itemViewType != 1) {
                swipeRightMenu.m154641a(new C37627i(ScheduleFragment.this.getContext()).m154664m(Color.parseColor("#F6362D")).m154670s(ScheduleFragment.this.getResources().getString(C8207R.string.schedule_delete_text)).m154672u(-1).m154674w((int) C6514d.m23594c(ScheduleFragment.this.getContext(), 44)).m154677z((int) C6514d.m23592a(ScheduleFragment.this.getContext(), 60.0f)).m154666o((int) C6514d.m23592a(ScheduleFragment.this.getContext(), 50.0f)));
                C37627i c37627iM154664m = new C37627i(ScheduleFragment.this.getContext()).m154664m(Color.parseColor("#f7a923"));
                if (itemViewType == 3) {
                    resources = ScheduleFragment.this.getResources();
                    i11 = C8207R.string.schedule_reminder_title;
                } else {
                    resources = ScheduleFragment.this.getResources();
                    i11 = C8207R.string.schedule_cancle_remind_text;
                }
                C37627i c37627iM154666o = c37627iM154664m.m154670s(resources.getString(i11)).m154672u(-1).m154674w((int) C6514d.m23594c(ScheduleFragment.this.getContext(), 44)).m154677z((int) C6514d.m23592a(ScheduleFragment.this.getContext(), 60.0f)).m154666o((int) C6514d.m23592a(ScheduleFragment.this.getContext(), 50.0f));
                if (itemViewType != 2) {
                    swipeRightMenu.m154641a(c37627iM154666o);
                } else {
                    swipeRightMenu.m154645e(c37627iM154666o);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.ScheduleFragment$n */
    public class C17232n implements InterfaceC37623e {
        public C17232n() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int adapterPosition) throws Throwable {
            menuBridge.m154649a();
            int iM154651c = menuBridge.m154651c();
            if (iM154651c == 0) {
                C17270v.m66931b();
                ScheduleFragment.this.m66742k9(adapterPosition);
                return;
            }
            if (iM154651c == 1) {
                if (ScheduleFragment.this.f61560r.get(adapterPosition).getRemindState() == 1) {
                    ScheduleFragment.this.f61560r.get(adapterPosition).setRemindState(0);
                    ScheduleInfo scheduleInfoM66834p = C17255g.m66790i(ScheduleFragment.this.getContext()).m66834p(ScheduleFragment.this.f61560r.get(adapterPosition).getCid());
                    scheduleInfoM66834p.setRemindState(0);
                    C17266r.m66897e(ScheduleFragment.this.getContext()).m66905i(scheduleInfoM66834p);
                    ScheduleFragment scheduleFragment = ScheduleFragment.this;
                    scheduleFragment.m66750r9(scheduleFragment.f61561s);
                    return;
                }
                ScheduleFragment.this.m66747p9(adapterPosition);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.ScheduleFragment$o */
    public class C17233o implements InterfaceC37865b {
        public C17233o() {
        }

        @Override // n30.InterfaceC37865b
        /* renamed from: a */
        public boolean mo27100a(RecyclerView.ViewHolder srcHolder, RecyclerView.ViewHolder targetHolder) {
            if (srcHolder.getItemViewType() == 1 || targetHolder.getAdapterPosition() == 0) {
                return true;
            }
            int adapterPosition = srcHolder.getAdapterPosition() - 1;
            int adapterPosition2 = targetHolder.getAdapterPosition() - 1;
            if (adapterPosition > adapterPosition2) {
                if (ScheduleFragment.this.f61560r.get(adapterPosition2).getFlag() != 1) {
                    ScheduleFragment.this.f61560r.get(adapterPosition).setDonestate(ScheduleFragment.this.f61560r.get(adapterPosition2).getDonestate());
                } else {
                    ScheduleFragment.this.f61560r.get(adapterPosition).setDonestate(0);
                }
            } else if (ScheduleFragment.this.f61560r.get(adapterPosition2).getFlag() != 1) {
                ScheduleFragment.this.f61560r.get(adapterPosition).setDonestate(ScheduleFragment.this.f61560r.get(adapterPosition2).getDonestate());
            } else {
                ScheduleFragment.this.f61560r.get(adapterPosition).setDonestate(1);
            }
            Collections.swap(ScheduleFragment.this.f61560r, adapterPosition, adapterPosition2);
            ScheduleFragment.this.f61557o.notifyItemMoved(adapterPosition, adapterPosition2);
            return true;
        }

        @Override // n30.InterfaceC37865b
        /* renamed from: b */
        public void mo27101b(RecyclerView.ViewHolder srcHolder) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.ScheduleFragment$p */
    public class C17234p implements InterfaceC37867d {
        public C17234p() {
        }

        @Override // n30.InterfaceC37867d
        /* renamed from: a */
        public void mo27102a(RecyclerView.ViewHolder viewHolder, int actionState) {
            if (actionState == 0) {
                ScheduleFragment.this.m66744n9();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.ScheduleFragment$q */
    public class C17235q implements InterfaceC40498c<Object> {
        public C17235q() {
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (ScheduleFragment.this.isAdded()) {
                for (int i11 = 0; i11 < ScheduleFragment.this.f61560r.size(); i11++) {
                    if (ScheduleFragment.this.f61560r.get(i11).getFlag() != 1) {
                        ScheduleFragment.this.f61560r.get(i11).setSid(C17255g.m66790i(ScheduleFragment.this.getContext()).m66834p(ScheduleFragment.this.f61560r.get(i11).getCid()).getSid());
                        ScheduleFragment.this.f61560r.get(i11).setOrderposition(i11);
                        C17255g.m66790i(ScheduleFragment.this.getContext()).m66820b0(ScheduleFragment.this.f61560r.get(i11));
                        if (ScheduleFragment.this.f61560r.get(i11).getSid() != 0) {
                            C17255g.m66790i(ScheduleFragment.this.getContext()).m66818a0(ScheduleFragment.this.f61560r.get(i11).getCid(), 2);
                        }
                    }
                }
                if (C33960f.m137136l(ScheduleFragment.this.getContext())) {
                    C17265q.m66894f(ScheduleFragment.this.getContext(), AccountManager.m97946E().m97969F().getUid(), ScheduleFragment.this.f61544C);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return true;
    }

    /* renamed from: m9 */
    public static ScheduleFragment m66738m9() {
        return new ScheduleFragment();
    }

    @Override // com.chaoxing.mobile.mobileoa.schedule.DialogC17259k.h
    /* renamed from: P6 */
    public void mo66739P6() {
        m66750r9(this.f61561s);
    }

    public void initView(View rootView) {
        this.f61553k = (TextView) rootView.findViewById(C8207R.id.tvTitle);
        this.f61551i = (Button) rootView.findViewById(C8207R.id.btnLeft);
        this.f61552j = (Button) rootView.findViewById(C8207R.id.btnRight);
        this.f61547e = (ImageView) rootView.findViewById(C8207R.id.schedule_no_data_tips);
        this.f61555m = (SwipeRecyclerView) rootView.findViewById(C8207R.id.schedule_data_rv);
        this.f61550h = rootView.findViewById(C8207R.id.schedule_guide);
        this.f61549g = (RelativeLayout) rootView.findViewById(C8207R.id.rl_no_data_tip);
        this.f61554l = (TextView) rootView.findViewById(C8207R.id.tv_add_span_mid);
        this.f61556n = (SwipeRefreshLayout) rootView.findViewById(C8207R.id.swiperefreshlayout);
        this.f61555m.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f61555m.setSwipeMenuCreator(this.f61566x);
        this.f61555m.setOnItemMenuClickListener(this.f61567y);
        this.f61555m.addItemDecoration(new DefaultItemDecoration(Color.parseColor("#ebebeb")));
        this.f61553k.setText(C8207R.string.schedule_title);
        this.f61551i.setOnClickListener(this);
        this.f61552j.setOnClickListener(this);
        this.f61553k.setOnClickListener(this);
        this.f61554l.setOnClickListener(this);
        this.f61550h.setOnClickListener(this);
        this.f61550h.setVisibility(C22775j0.m91364c(getContext(), "schedule_guide_img_key", 0) == 0 ? 0 : 8);
        this.f61556n.setRefreshing(false);
        this.f61556n.setColorSchemeResources(R.color.holo_blue_light, R.color.holo_red_light, R.color.holo_orange_light);
        this.f61556n.setProgressBackgroundColorSchemeResource(R.color.white);
        this.f61556n.setOnRefreshListener(this.f61565w);
        TodoHeaderView todoHeaderView = new TodoHeaderView(getContext());
        this.f61563u = todoHeaderView;
        this.f61555m.m131410c(todoHeaderView);
        ImageView imageView = (ImageView) rootView.findViewById(C8207R.id.iv_schedule_add);
        this.f61548f = imageView;
        imageView.setOnClickListener(this);
    }

    /* renamed from: k9 */
    public void m66742k9(int position) {
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.m24858C(getResources().getString(C8207R.string.schedule_delete_dialog_tip));
        customerDialog.setCancelable(false);
        customerDialog.m24864I(getResources().getString(C8207R.string.schedule_cancle_text), new DialogInterfaceOnClickListenerC17220b());
        customerDialog.m24869N(getResources().getString(C8207R.string.schedule_text_confirm), new DialogInterfaceOnClickListenerC17221c(position)).show();
    }

    /* renamed from: l9 */
    public void m66743l9() {
        DialogC17259k dialogC17259k = this.f61558p;
        if (dialogC17259k == null || C26117w.m106865q(dialogC17259k.f61655b.getText().toString().trim())) {
            getActivity().finish();
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.m24858C(getResources().getString(C8207R.string.schedule_cancle_dialog_tip_1));
        customerDialog.setCancelable(false);
        customerDialog.m24864I(getResources().getString(C8207R.string.schedule_cancle_text), new DialogInterfaceOnClickListenerC17222d());
        customerDialog.m24869N(getResources().getString(C8207R.string.schedule_text_confirm), new DialogInterfaceOnClickListenerC17223e()).show();
    }

    @Override // com.chaoxing.mobile.mobileoa.schedule.ScheduleRecycleViewAdapter.InterfaceC17241d
    /* renamed from: o2 */
    public void mo66745o2(int position) {
        if (this.f61560r.get(position).getDonestate() == 1) {
            return;
        }
        m66747p9(position);
    }

    /* renamed from: o9 */
    public void m66746o9(int mySortFlag) {
        this.f61555m.setOnItemMoveListener(mySortFlag == 0 ? this.f61568z : null);
        this.f61555m.setOnItemStateChangedListener(mySortFlag == 0 ? this.f61542A : null);
        this.f61555m.setLongPressDragEnabled(mySortFlag == 0);
    }

    /* renamed from: p9 */
    public void m66747p9(int position) {
        DialogC17260l dialogC17260l = new DialogC17260l(getContext(), this.f61560r.get(position));
        dialogC17260l.show();
        dialogC17260l.m66866g(new C17219a(position));
    }

    @Override // com.chaoxing.mobile.mobileoa.schedule.ScheduleRecycleViewAdapter.InterfaceC17241d
    /* renamed from: q6 */
    public void mo66748q6(int position) {
        this.f61543B = position;
        Intent intent = new Intent(getContext(), (Class<?>) ScheduleDetailActivity.class);
        intent.putExtra("scheduleID", this.f61560r.get(position).getCid());
        startActivityForResult(intent, 4097);
    }

    /* renamed from: q9 */
    public void m66749q9() {
        if (this.f61559q == null) {
            ViewOnClickListenerC17252d viewOnClickListenerC17252d = new ViewOnClickListenerC17252d(getActivity());
            this.f61559q = viewOnClickListenerC17252d;
            viewOnClickListenerC17252d.m66781a(this.f61564v);
        }
        this.f61559q.m66783c(this.f61553k);
    }

    @Override // com.chaoxing.mobile.mobileoa.schedule.ScheduleRecycleViewAdapter.InterfaceC17241d
    /* renamed from: a4 */
    public void mo66740a4(int i11, boolean z11) throws Throwable {
        C17270v.m66932c();
        C17249a.m66774a(getContext());
        this.f61560r.get(i11).setDonestate(z11 ? 1 : 0);
        ScheduleInfo scheduleInfoM66834p = C17255g.m66790i(getContext()).m66834p(this.f61560r.get(i11).getCid());
        scheduleInfoM66834p.setDonestate(z11 ? 1 : 0);
        if (this.f61561s == 0) {
            scheduleInfoM66834p.setOrderposition(0);
        }
        scheduleInfoM66834p.setCreattime(System.currentTimeMillis());
        C17266r.m66897e(getContext()).m66905i(scheduleInfoM66834p);
        m66750r9(this.f61561s);
    }

    /* renamed from: j9 */
    public final void m66741j9() {
        C17270v.m66930a();
        if (this.f61558p == null) {
            DialogC17259k dialogC17259k = new DialogC17259k(getActivity());
            this.f61558p = dialogC17259k;
            dialogC17259k.m66859f(this);
        }
        this.f61558p.show();
        C8162a.m31306f(this.f61558p.f61655b, 300);
        C8162a.m31304d(getActivity(), new C17230l());
    }

    /* renamed from: n9 */
    public void m66744n9() {
        C40496a.m164887c().mo31222a(new C17235q()).mo31204a(this, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        m66750r9(this.f61561s);
    }

    @Override // p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        m66743l9();
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnLeft) {
            onBackPressed();
        } else if (id2 == C8207R.id.btnRight) {
            m66749q9();
        } else if (id2 == C8207R.id.schedule_guide) {
            C22775j0.m91369h(getContext(), "schedule_guide_img_key", 1);
            this.f61550h.setVisibility(8);
        } else if (id2 == C8207R.id.tv_add_span_mid || id2 == C8207R.id.iv_schedule_add) {
            m66741j9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_oa_schedule, (ViewGroup) null);
        initView(viewInflate);
        this.f61562t = (ScheduleListViewModel) new ViewModelProvider(this).get(ScheduleListViewModel.class);
        int iM91364c = C22775j0.m91364c(getContext(), "ScheduleSortFlag", 0);
        this.f61561s = iM91364c;
        m66750r9(iM91364c);
        if (C33960f.m137136l(getContext())) {
            C17265q.m66894f(getContext(), AccountManager.m97946E().m97969F().getUid(), this.f61544C);
            C17265q.m66893e(getContext(), AccountManager.m97946E().m97969F().getUid(), this.f61546E);
        }
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        m66750r9(this.f61561s);
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    /* renamed from: r9 */
    public void m66750r9(int mySortFlag) {
        m66746o9(mySortFlag);
        m66751s9(this.f61562t.m66933a(mySortFlag));
    }

    /* renamed from: s9 */
    public final void m66751s9(LiveData<List<ScheduleInfo>> observableProducts) {
        observableProducts.observe(getViewLifecycleOwner(), new C17227i());
    }
}
