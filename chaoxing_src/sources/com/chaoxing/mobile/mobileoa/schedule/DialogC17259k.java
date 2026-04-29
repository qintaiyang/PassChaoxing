package com.chaoxing.mobile.mobileoa.schedule;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.mobileoa.schedule.DialogC17260l;
import com.chaoxing.reminder.C23932R;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.analytics.MobclickAgent;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import ie.C33960f;
import java.util.List;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37621c;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.mobileoa.schedule.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DialogC17259k extends Dialog implements View.OnClickListener {

    /* renamed from: a */
    public Context f61654a;

    /* renamed from: b */
    public EditText f61655b;

    /* renamed from: c */
    public EditText f61656c;

    /* renamed from: d */
    public TextView f61657d;

    /* renamed from: e */
    public TextView f61658e;

    /* renamed from: f */
    public Button f61659f;

    /* renamed from: g */
    public ImageView f61660g;

    /* renamed from: h */
    public ImageView f61661h;

    /* renamed from: i */
    public ImageView f61662i;

    /* renamed from: j */
    public ImageView f61663j;

    /* renamed from: k */
    public RelativeLayout f61664k;

    /* renamed from: l */
    public RelativeLayout f61665l;

    /* renamed from: m */
    public RelativeLayout f61666m;

    /* renamed from: n */
    public RelativeLayout f61667n;

    /* renamed from: o */
    public LinearLayout f61668o;

    /* renamed from: p */
    public CheckBox f61669p;

    /* renamed from: q */
    public CheckBox f61670q;

    /* renamed from: r */
    public CheckBox f61671r;

    /* renamed from: s */
    public SwipeRecyclerView f61672s;

    /* renamed from: t */
    public ScheduleLabelRVAdapter f61673t;

    /* renamed from: u */
    public List<ScheduleLabelInfo> f61674u;

    /* renamed from: v */
    public ScheduleInfo f61675v;

    /* renamed from: w */
    public h f61676w;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.k$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            DialogC17259k.this.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.k$b */
    public class b implements DialogC17260l.b {
        public b() {
        }

        @Override // com.chaoxing.mobile.mobileoa.schedule.DialogC17260l.b
        /* renamed from: V0 */
        public void mo66729V0(long j11, boolean z11, long j12) {
            DialogC17259k.this.f61675v.setHappentime(j11);
            DialogC17259k.this.f61675v.setRemindState(z11 ? 1 : 0);
            DialogC17259k.this.f61675v.setRemindtime(j12);
            DialogC17259k.this.f61660g.setImageResource(C8207R.drawable.schedule_edit_calendar_icon_checked);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.k$c */
    public class c implements InterfaceC17251c {
        public c() {
        }

        @Override // com.chaoxing.mobile.mobileoa.schedule.InterfaceC17251c
        /* renamed from: b */
        public void mo66780b(int sid) {
            DialogC17259k.this.f61675v.setLableId(sid);
        }

        @Override // com.chaoxing.mobile.mobileoa.schedule.InterfaceC17251c
        /* renamed from: a */
        public void mo66779a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.k$d */
    public class d implements InterfaceC37626h {
        public d() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f swipeLeftMenu, C37624f swipeRightMenu, int viewType) {
            swipeRightMenu.m154641a(new C37627i(DialogC17259k.this.f61654a).m154664m(Color.parseColor("#F6362D")).m154670s(DialogC17259k.this.f61654a.getResources().getString(C8207R.string.schedule_delete_text)).m154672u(-1).m154674w((int) C6514d.m23594c(DialogC17259k.this.f61654a, 34)).m154677z((int) C6514d.m23592a(DialogC17259k.this.f61654a, 50.0f)).m154666o((int) C6514d.m23592a(DialogC17259k.this.f61654a, 30.0f)));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.k$e */
    public class e implements InterfaceC37623e {
        public e() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int adapterPosition) throws Throwable {
            menuBridge.m154649a();
            if (menuBridge.m154651c() == 0) {
                DialogC17259k dialogC17259k = DialogC17259k.this;
                C17265q.m66891c(dialogC17259k.f61654a, dialogC17259k.f61674u.get(adapterPosition));
                DialogC17259k.this.f61674u.remove(adapterPosition);
                DialogC17259k.this.f61673t.notifyItemRemoved(adapterPosition);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.k$f */
    public class f implements InterfaceC37621c {
        public f() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View itemView, int position) {
            DialogC17259k dialogC17259k = DialogC17259k.this;
            dialogC17259k.f61675v.setLable(dialogC17259k.f61674u.get(position).getLabelname());
            DialogC17259k dialogC17259k2 = DialogC17259k.this;
            dialogC17259k2.f61675v.setLableId(dialogC17259k2.f61674u.get(position).getSid());
            DialogC17259k dialogC17259k3 = DialogC17259k.this;
            dialogC17259k3.f61657d.setText(dialogC17259k3.f61674u.get(position).getLabelname());
            DialogC17259k.this.f61657d.setVisibility(0);
            DialogC17259k.this.f61662i.setImageResource(C8207R.drawable.schedule_lab_icon_checked);
            DialogC17259k.this.f61667n.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.k$g */
    public class g implements TextWatcher {
        public g() {
        }

        public /* synthetic */ g(DialogC17259k dialogC17259k, a aVar) {
            this();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            if (s11.toString().length() > 16) {
                Context context = DialogC17259k.this.f61654a;
                C6518a.m23606k(context, context.getResources().getString(C8207R.string.schedule_max_length_tip)).m23623s();
                s11.delete(16, s11.length());
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.k$h */
    public interface h {
        /* renamed from: P6 */
        void mo66739P6();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.k$i */
    public class i implements TextWatcher {
        public i() {
        }

        public /* synthetic */ i(DialogC17259k dialogC17259k, a aVar) {
            this();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            Resources resources;
            int i11;
            DialogC17259k dialogC17259k = DialogC17259k.this;
            dialogC17259k.f61658e.setBackgroundResource(C26117w.m106865q(dialogC17259k.f61655b.getText().toString()) ? C8207R.drawable.shape_schedule_bt_border_bg : C23932R.drawable.shape_bt_bg);
            DialogC17259k dialogC17259k2 = DialogC17259k.this;
            TextView textView = dialogC17259k2.f61658e;
            if (C26117w.m106865q(dialogC17259k2.f61655b.getText().toString())) {
                resources = DialogC17259k.this.f61654a.getResources();
                i11 = C8207R.color.gray_color;
            } else {
                resources = DialogC17259k.this.f61654a.getResources();
                i11 = C8207R.color.white;
            }
            textView.setTextColor(resources.getColor(i11));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    public DialogC17259k(Context activity) {
        this(activity, C8207R.style.schedule_new_instance_style);
    }

    public DialogC17259k(Context activity, int themeResId) {
        super(activity, themeResId);
        this.f61675v = new ScheduleInfo();
        this.f61654a = activity;
        View viewInflate = LayoutInflater.from(activity).inflate(C8207R.layout.layout_schedule_edit_pop, (ViewGroup) null);
        setContentView(viewInflate);
        m66856c(viewInflate);
    }

    /* renamed from: a */
    public void m66854a() {
        List<ScheduleLabelInfo> listM66838t = C17255g.m66790i(this.f61654a).m66838t(AccountManager.m97946E().m97969F().getUid());
        this.f61674u = listM66838t;
        this.f61673t = new ScheduleLabelRVAdapter(this.f61654a, listM66838t);
        this.f61672s.setLayoutManager(new LinearLayoutManager(this.f61654a));
        this.f61672s.setSwipeMenuCreator(new d());
        this.f61672s.setOnItemMenuClickListener(new e());
        this.f61672s.setOnItemClickListener(new f());
        this.f61672s.setAdapter(this.f61673t);
        this.f61672s.scrollToPosition(this.f61673t.getItemCount() - 1);
    }

    /* renamed from: c */
    public void m66856c(View view) {
        LinearLayout linearLayout = (LinearLayout) view.findViewById(C8207R.id.edit_close_zone);
        this.f61655b = (EditText) view.findViewById(C8207R.id.et_schedule_title);
        this.f61658e = (TextView) view.findViewById(C8207R.id.bt_schedule_ok);
        this.f61660g = (ImageView) view.findViewById(C8207R.id.schedule_calendar_icon);
        this.f61661h = (ImageView) view.findViewById(C8207R.id.schedule_priority_icon);
        this.f61662i = (ImageView) view.findViewById(C8207R.id.schedule_lab_icon);
        this.f61657d = (TextView) view.findViewById(C8207R.id.edit_label_tip);
        this.f61664k = (RelativeLayout) view.findViewById(C8207R.id.schedule_priority_high);
        this.f61665l = (RelativeLayout) view.findViewById(C8207R.id.schedule_priority_mid);
        this.f61666m = (RelativeLayout) view.findViewById(C8207R.id.schedule_priority_no);
        this.f61667n = (RelativeLayout) view.findViewById(C8207R.id.schedule_label_zone);
        this.f61656c = (EditText) view.findViewById(C8207R.id.et_add_schedule_label);
        this.f61659f = (Button) view.findViewById(C8207R.id.add_schedule_label_ok);
        this.f61672s = (SwipeRecyclerView) view.findViewById(C8207R.id.schedule_label_lv);
        this.f61668o = (LinearLayout) view.findViewById(C8207R.id.schedule_priority_zone);
        this.f61669p = (CheckBox) view.findViewById(C8207R.id.priority_high_cb);
        this.f61670q = (CheckBox) view.findViewById(C8207R.id.priority_mid_cb);
        this.f61671r = (CheckBox) view.findViewById(C8207R.id.priority_no_cb);
        this.f61663j = (ImageView) view.findViewById(C8207R.id.edit_delete_label);
        this.f61658e.setOnClickListener(this);
        a aVar = null;
        this.f61655b.addTextChangedListener(new i(this, aVar));
        this.f61656c.addTextChangedListener(new g(this, aVar));
        linearLayout.setOnClickListener(new a());
        this.f61660g.setOnClickListener(this);
        this.f61661h.setOnClickListener(this);
        this.f61662i.setOnClickListener(this);
        this.f61659f.setOnClickListener(this);
        this.f61664k.setOnClickListener(this);
        this.f61665l.setOnClickListener(this);
        this.f61666m.setOnClickListener(this);
        this.f61663j.setOnClickListener(this);
        this.f61657d.setOnClickListener(this);
        this.f61655b.setLongClickable(true);
        m66854a();
        this.f61655b.requestFocus();
    }

    /* renamed from: d */
    public void m66857d() {
        this.f61655b.setText("");
        this.f61669p.setChecked(false);
        this.f61670q.setChecked(false);
        this.f61671r.setChecked(false);
        this.f61661h.setImageResource(C8207R.drawable.schedule_priority_icon_normal);
        this.f61660g.setImageResource(C8207R.drawable.schedule_edit_calendar_icon_normal);
        this.f61662i.setImageResource(C8207R.drawable.schedule_lab_icon_normal);
        this.f61657d.setVisibility(8);
        this.f61663j.setVisibility(8);
        this.f61657d.setTextColor(-16777216);
        this.f61657d.setBackgroundResource(C8207R.drawable.shape_schedule_label_bg_normal);
        this.f61675v = new ScheduleInfo();
    }

    /* renamed from: e */
    public void m66858e() {
        String strTrim = this.f61655b.getText().toString().trim();
        if (C26117w.m106865q(strTrim)) {
            C6518a.m23606k(this.f61654a, getContext().getResources().getString(C8207R.string.schedule_title_empty_tip)).m23623s();
            return;
        }
        this.f61675v.setCreattime(System.currentTimeMillis());
        this.f61675v.setAccount(AccountManager.m97946E().m97969F().getUid());
        this.f61675v.setTitle(strTrim);
        this.f61675v.setContent("");
        if (this.f61675v.getHappentime() == 0) {
            try {
                this.f61675v.setHappentime(C17268t.m66926i(strTrim));
            } catch (Exception unused) {
                this.f61675v.setHappentime(0L);
            }
        }
        C17266r.m66897e(this.f61654a).m66904h(this.f61654a, this.f61675v);
        h hVar = this.f61676w;
        if (hVar != null) {
            hVar.mo66739P6();
        }
        m66857d();
        Context context = this.f61654a;
        C6518a.m23606k(context, context.getResources().getString(C8207R.string.schedule_add_success)).m23623s();
        dismiss();
    }

    /* renamed from: f */
    public void m66859f(h scheduleAddStateListener) {
        this.f61676w = scheduleAddStateListener;
    }

    /* renamed from: b */
    public void m66855b() {
        Window window = getWindow();
        window.setGravity(80);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        window.setAttributes(attributes);
        window.setSoftInputMode(16);
        setCanceledOnTouchOutside(true);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        if (this.f61667n.getVisibility() == 0) {
            this.f61667n.setVisibility(8);
        }
        if (this.f61668o.getVisibility() == 0) {
            this.f61668o.setVisibility(8);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) throws Throwable {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.bt_schedule_ok) {
            MobclickAgent.onEvent(this.f61654a.getApplicationContext(), "addTODO");
            m66858e();
        } else if (id2 == C8207R.id.schedule_calendar_icon) {
            this.f61667n.setVisibility(8);
            this.f61668o.setVisibility(8);
            DialogC17260l dialogC17260l = new DialogC17260l(this.f61654a, this.f61675v);
            dialogC17260l.show();
            dialogC17260l.m66866g(new b());
        } else {
            int i11 = 0;
            if (id2 == C8207R.id.schedule_priority_icon) {
                LinearLayout linearLayout = this.f61668o;
                if (linearLayout.getVisibility() == 0) {
                    i11 = 8;
                }
                linearLayout.setVisibility(i11);
                this.f61667n.setVisibility(8);
            } else if (id2 == C8207R.id.schedule_lab_icon) {
                List<ScheduleLabelInfo> listM66838t = C17255g.m66790i(this.f61654a).m66838t(AccountManager.m97946E().m97969F().getUid());
                this.f61674u = listM66838t;
                this.f61673t.m66761n(listM66838t);
                this.f61672s.setAdapter(this.f61673t);
                RelativeLayout relativeLayout = this.f61667n;
                if (relativeLayout.getVisibility() == 0) {
                    i11 = 8;
                }
                relativeLayout.setVisibility(i11);
                this.f61668o.setVisibility(8);
            } else if (id2 == C8207R.id.schedule_priority_high) {
                this.f61669p.setChecked(true);
                this.f61670q.setChecked(false);
                this.f61671r.setChecked(false);
                this.f61675v.setPriority(2);
                this.f61675v.setPrioritynew(2);
                this.f61675v.setPriorityname("高优先级");
                this.f61668o.setVisibility(8);
                this.f61661h.setImageResource(C8207R.drawable.schedule_edit_priority_high);
            } else if (id2 == C8207R.id.schedule_priority_mid) {
                this.f61670q.setChecked(true);
                this.f61671r.setChecked(false);
                this.f61669p.setChecked(false);
                this.f61675v.setPriority(1);
                this.f61675v.setPrioritynew(1);
                this.f61675v.setPriorityname("中优先级");
                this.f61668o.setVisibility(8);
                this.f61661h.setImageResource(C8207R.drawable.schedule_edit_priority_mid);
            } else if (id2 == C8207R.id.schedule_priority_no) {
                this.f61671r.setChecked(true);
                this.f61669p.setChecked(false);
                this.f61670q.setChecked(false);
                this.f61675v.setPriority(0);
                this.f61675v.setPrioritynew(0);
                this.f61675v.setPriorityname("低优先级");
                this.f61668o.setVisibility(8);
                this.f61661h.setImageResource(C8207R.drawable.schedule_priority_icon_normal);
            } else if (id2 == C8207R.id.add_schedule_label_ok) {
                String string = this.f61656c.getText().toString();
                if (C26117w.m106865q(string)) {
                    Context context = this.f61654a;
                    C6518a.m23606k(context, context.getResources().getString(C8207R.string.schedule_empty_label)).m23623s();
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
                ScheduleLabelInfo scheduleLabelInfoM66837s = C17255g.m66790i(this.f61654a).m66837s(string, AccountManager.m97946E().m97969F().getUid());
                if (scheduleLabelInfoM66837s == null) {
                    ScheduleLabelInfo scheduleLabelInfo = new ScheduleLabelInfo(string);
                    scheduleLabelInfo.setCreattime(System.currentTimeMillis());
                    scheduleLabelInfo.setAccount(AccountManager.m97946E().m97969F().getUid());
                    scheduleLabelInfo.setSid(0);
                    int iM66802L = C17255g.m66790i(this.f61654a).m66802L(scheduleLabelInfo);
                    scheduleLabelInfo.setCid(iM66802L);
                    if (C33960f.m137136l(this.f61654a)) {
                        C17265q.m66889a(getContext(), scheduleLabelInfo, new c());
                    }
                    this.f61675v.setLableId(iM66802L);
                    this.f61675v.setLable(string);
                    this.f61674u.add(new ScheduleLabelInfo(iM66802L, this.f61656c.getText().toString(), System.currentTimeMillis(), AccountManager.m97946E().m97969F().getUid()));
                    this.f61673t.notifyDataSetChanged();
                    this.f61672s.scrollToPosition(this.f61673t.getItemCount() - 1);
                    this.f61657d.setText(string);
                    this.f61657d.setVisibility(0);
                    this.f61656c.setText("");
                    this.f61662i.setImageResource(C8207R.drawable.schedule_lab_icon_checked);
                    this.f61667n.setVisibility(8);
                } else {
                    int iM66832n = C17255g.m66790i(getContext()).m66832n(scheduleLabelInfoM66837s.getCid());
                    if (iM66832n == 3 && scheduleLabelInfoM66837s.getSid() != 0) {
                        C17255g.m66790i(getContext()).m66809S(scheduleLabelInfoM66837s.getCid(), 0);
                    } else if (iM66832n == 3 && scheduleLabelInfoM66837s.getSid() == 0) {
                        C17255g.m66790i(getContext()).m66809S(scheduleLabelInfoM66837s.getCid(), 1);
                    }
                    this.f61675v.setLableId(scheduleLabelInfoM66837s.getSid());
                    this.f61675v.setLable(scheduleLabelInfoM66837s.getLabelname());
                    this.f61657d.setText(string);
                    this.f61657d.setVisibility(0);
                    this.f61656c.setText("");
                    this.f61662i.setImageResource(C8207R.drawable.schedule_lab_icon_checked);
                    this.f61667n.setVisibility(8);
                }
            } else if (id2 == C8207R.id.edit_label_tip) {
                if (this.f61663j.getVisibility() == 8) {
                    this.f61663j.setVisibility(0);
                    this.f61657d.setTextColor(-1);
                    this.f61657d.setBackgroundResource(C8207R.drawable.shape_schedule_label_bg_edit);
                } else {
                    this.f61663j.setVisibility(8);
                    this.f61657d.setTextColor(-16777216);
                    this.f61657d.setBackgroundResource(C8207R.drawable.shape_schedule_label_bg_normal);
                }
            } else if (id2 == C8207R.id.edit_delete_label) {
                this.f61675v.setLable("");
                this.f61675v.setLableId(0);
                this.f61657d.setVisibility(8);
                this.f61657d.setTextColor(-16777216);
                this.f61657d.setBackgroundResource(C8207R.drawable.shape_schedule_label_bg_normal);
                this.f61663j.setVisibility(8);
                this.f61662i.setImageResource(C8207R.drawable.schedule_lab_icon_normal);
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        m66855b();
    }
}
