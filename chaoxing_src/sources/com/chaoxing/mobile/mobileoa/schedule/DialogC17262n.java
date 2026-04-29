package com.chaoxing.mobile.mobileoa.schedule;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.mobileoa.schedule.DialogC17258j;
import com.chaoxing.mobile.util.C22766f;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import com.yanzhenjie.recyclerview.widget.DefaultItemDecoration;
import java.util.ArrayList;
import java.util.List;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37621c;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.mobileoa.schedule.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DialogC17262n extends Dialog implements View.OnClickListener, InterfaceC37621c, InterfaceC37623e, DialogC17258j.b {

    /* renamed from: a */
    public Context f61717a;

    /* renamed from: b */
    public TextView f61718b;

    /* renamed from: c */
    public ImageView f61719c;

    /* renamed from: d */
    public SwipeRecyclerView f61720d;

    /* renamed from: e */
    public ScheduleSwipeLabelRvAdapter f61721e;

    /* renamed from: f */
    public List<ScheduleLabelInfo> f61722f;

    /* renamed from: g */
    public b f61723g;

    /* renamed from: h */
    public int f61724h;

    /* renamed from: i */
    public String f61725i;

    /* renamed from: j */
    public String f61726j;

    /* renamed from: k */
    public InterfaceC37626h f61727k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.n$a */
    public class a implements InterfaceC37626h {
        public a() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f swipeLeftMenu, C37624f swipeRightMenu, int position) {
            if (DialogC17262n.this.f61721e.getItemViewType(position) != 0) {
                swipeRightMenu.m154641a(new C37627i(DialogC17262n.this.f61717a).m154664m(Color.parseColor("#F6362D")).m154670s(DialogC17262n.this.f61717a.getResources().getString(C8207R.string.schedule_delete_text)).m154672u(-1).m154674w((int) C6514d.m23594c(DialogC17262n.this.f61717a, 34)).m154677z((int) C6514d.m23592a(DialogC17262n.this.f61717a, 60.0f)).m154666o((int) C6514d.m23592a(DialogC17262n.this.f61717a, 50.0f)));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.n$b */
    public interface b {
        /* renamed from: b2 */
        void mo66733b2(int labelCId, String label);
    }

    public DialogC17262n(Context context) {
        this(context, C8207R.style.schedule_label_list_style);
    }

    public DialogC17262n(Context context, int themeResId) {
        super(context, themeResId);
        this.f61724h = 0;
        this.f61727k = new a();
        this.f61717a = context;
        View viewInflate = getLayoutInflater().inflate(C8207R.layout.dialog_scheduel_label_check_layout, (ViewGroup) null);
        requestWindowFeature(1);
        setContentView(viewInflate);
        m66876f(viewInflate);
        this.f61726j = AccountManager.m97946E().m97969F().getUid();
    }

    @Override // m30.InterfaceC37621c
    /* renamed from: a */
    public void mo20919a(View itemView, int position) {
        if (this.f61722f.get(position).getCid() == 0) {
            this.f61723g.mo66733b2(0, "");
        } else {
            this.f61723g.mo66733b2(this.f61722f.get(position).getSid(), this.f61722f.get(position).getLabelname());
        }
        dismiss();
    }

    @Override // com.chaoxing.mobile.mobileoa.schedule.DialogC17258j.b
    /* renamed from: b */
    public void mo66853b(ScheduleLabelInfo info, boolean isHas) {
        this.f61723g.mo66733b2(info.getSid(), info.getLabelname());
        this.f61722f.add(1, info);
        this.f61721e.notifyDataSetChanged();
        dismiss();
    }

    /* renamed from: c */
    public final void m66873c() {
        if (Build.VERSION.SDK_INT >= 23) {
            getWindow().addFlags(67108864);
            View decorView = getWindow().getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility());
        }
    }

    /* renamed from: e */
    public void m66875e() {
        ScheduleLabelInfo scheduleLabelInfo = new ScheduleLabelInfo(0, this.f61717a.getResources().getString(C8207R.string.schedule_tip_none), 0L, this.f61726j);
        List<ScheduleLabelInfo> listM66838t = C17255g.m66790i(this.f61717a).m66838t(AccountManager.m97946E().m97969F().getUid());
        this.f61722f = listM66838t;
        if (C22766f.m91330a(listM66838t)) {
            ArrayList arrayList = new ArrayList();
            this.f61722f = arrayList;
            arrayList.add(scheduleLabelInfo);
        } else {
            this.f61722f.add(0, scheduleLabelInfo);
        }
        ScheduleSwipeLabelRvAdapter scheduleSwipeLabelRvAdapter = new ScheduleSwipeLabelRvAdapter(getContext(), this.f61722f);
        this.f61721e = scheduleSwipeLabelRvAdapter;
        scheduleSwipeLabelRvAdapter.m66768o(this.f61724h);
        this.f61721e.m66769p(this.f61725i);
        this.f61720d.setLayoutManager(new LinearLayoutManager(this.f61717a));
        this.f61720d.addItemDecoration(new DefaultItemDecoration(Color.parseColor("#ebebeb")));
        this.f61720d.setSwipeMenuCreator(this.f61727k);
        this.f61720d.setOnItemMenuClickListener(this);
        this.f61720d.setOnItemClickListener(this);
        this.f61720d.setAdapter(this.f61721e);
    }

    /* renamed from: f */
    public void m66876f(View view) {
        this.f61718b = (TextView) view.findViewById(C8207R.id.label_check_back_icon);
        this.f61719c = (ImageView) view.findViewById(C8207R.id.add_label_icon);
        this.f61720d = (SwipeRecyclerView) view.findViewById(C8207R.id.schedule_label_rv);
        this.f61718b.setOnClickListener(this);
        this.f61719c.setOnClickListener(this);
    }

    /* renamed from: g */
    public void m66877g(int checkedLabelId) {
        this.f61724h = checkedLabelId;
    }

    /* renamed from: h */
    public void m66878h(String checkedLabelName) {
        this.f61725i = checkedLabelName;
    }

    /* renamed from: i */
    public void m66879i(b labelCheckedListener) {
        this.f61723g = labelCheckedListener;
    }

    @Override // m30.InterfaceC37623e
    /* renamed from: a7 */
    public void mo23861a7(C37625g menuBridge, int adapterPosition) throws Throwable {
        menuBridge.m154649a();
        if (menuBridge.m154651c() == 0) {
            C17265q.m66891c(this.f61717a, this.f61722f.get(adapterPosition));
            if (C26117w.m106852d(this.f61725i, this.f61722f.get(adapterPosition).getLabelname())) {
                this.f61723g.mo66733b2(0, "");
                this.f61722f.remove(adapterPosition);
                ScheduleSwipeLabelRvAdapter scheduleSwipeLabelRvAdapter = new ScheduleSwipeLabelRvAdapter(getContext(), this.f61722f);
                this.f61721e = scheduleSwipeLabelRvAdapter;
                scheduleSwipeLabelRvAdapter.m66768o(0);
                this.f61721e.m66769p("");
                this.f61720d.setAdapter(this.f61721e);
                return;
            }
            this.f61722f.remove(adapterPosition);
            this.f61721e.notifyItemRemoved(adapterPosition);
        }
    }

    /* renamed from: d */
    public void m66874d() {
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        window.setAttributes(attributes);
        setCanceledOnTouchOutside(true);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.label_check_back_icon) {
            dismiss();
        } else if (id2 == C8207R.id.add_label_icon) {
            DialogC17258j dialogC17258j = new DialogC17258j(this.f61717a);
            dialogC17258j.show();
            dialogC17258j.m66852d(this);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        m66874d();
        m66875e();
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
    }
}
