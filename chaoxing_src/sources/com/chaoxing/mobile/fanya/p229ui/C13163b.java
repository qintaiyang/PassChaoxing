package com.chaoxing.mobile.fanya.p229ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.loader.app.LoaderManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.persistence.C11563d;
import com.chaoxing.mobile.fanya.C12264c;
import com.chaoxing.mobile.fanya.TaskGroup;
import com.chaoxing.mobile.fanya.TaskGroupResponse;
import com.chaoxing.mobile.fanya.p229ui.ClassSettingGroupListAdapter;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import java.util.ArrayList;
import java.util.List;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.fanya.ui.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C13163b {

    /* renamed from: s */
    public static final int f45109s = 0;

    /* renamed from: t */
    public static final int f45110t = 1;

    /* renamed from: a */
    public SwipeRecyclerView f45111a;

    /* renamed from: b */
    public PopupWindow f45112b;

    /* renamed from: c */
    public TextView f45113c;

    /* renamed from: d */
    public View f45114d;

    /* renamed from: e */
    public EditText f45115e;

    /* renamed from: f */
    public CheckBox f45116f;

    /* renamed from: g */
    public View f45117g;

    /* renamed from: h */
    public ClassSettingGroupListAdapter f45118h;

    /* renamed from: i */
    public TaskGroup f45119i;

    /* renamed from: j */
    public LoaderManager f45120j;

    /* renamed from: k */
    public Activity f45121k;

    /* renamed from: l */
    public Course f45122l;

    /* renamed from: n */
    public Button f45124n;

    /* renamed from: p */
    public TaskGroup f45126p;

    /* renamed from: r */
    public m f45128r;

    /* renamed from: m */
    public boolean f45123m = false;

    /* renamed from: o */
    public List<TaskGroup> f45125o = new ArrayList();

    /* renamed from: q */
    public View.OnTouchListener f45127q = new i();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.b$a */
    public class a implements InterfaceC39534f<Result> {
        public a() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<Result> call, Throwable t11) {
            C13163b.this.f45117g.setVisibility(8);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<Result> call, C39533e0<Result> response) {
            C13163b.this.f45117g.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.b$b */
    public class b implements InterfaceC39534f<Result> {
        public b() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<Result> call, C39533e0<Result> response) {
            Result resultM160413a;
            if (response.m160417g() && (resultM160413a = response.m160413a()) != null) {
                C13163b.this.m50782y(resultM160413a);
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<Result> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.b$c */
    public class c implements ClassSettingGroupListAdapter.InterfaceC12534c {
        public c() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.ClassSettingGroupListAdapter.InterfaceC12534c
        /* renamed from: a */
        public boolean mo48480a(TaskGroup taskGroup) {
            return C13163b.this.f45119i.getId() == taskGroup.getId();
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.ClassSettingGroupListAdapter.InterfaceC12534c
        /* renamed from: b */
        public void mo48481b(int position, TaskGroup taskGroup) {
            C13163b.this.f45119i = taskGroup;
            C13163b.this.f45118h.notifyDataSetChanged();
            C13163b.this.f45115e.setCursorVisible(false);
            C13163b.this.f45116f.setChecked(false);
            C26119y.m106911a0(C13163b.this.f45121k, C13163b.this.f45115e);
            C13163b.this.f45123m = false;
            C13163b.this.f45124n.setEnabled(true);
            C13163b.this.f45124n.setBackgroundResource(C8207R.drawable.btn_blue_bg);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.b$d */
    public class d extends RecyclerView.OnScrollListener {
        public d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            if (C13163b.this.f45123m && newState == 0) {
                C13163b.this.f45115e.requestFocus();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.b$e */
    public class e implements PopupWindow.OnDismissListener {
        public e() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            if (C13163b.this.f45128r != null) {
                C13163b.this.f45128r.mo49210c();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.b$f */
    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C13163b.this.f45128r != null) {
                C13163b.this.f45128r.mo49208a();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.b$g */
    public class g implements CompoundButton.OnCheckedChangeListener {
        public g() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (C13163b.this.f45126p == null) {
                C13163b.this.f45126p = new TaskGroup();
                C13163b.this.f45126p.setId(-1L);
            }
            if (isChecked) {
                C13163b c13163b = C13163b.this;
                c13163b.f45119i = c13163b.f45126p;
            }
            if (C13163b.this.f45119i != null && C13163b.this.f45119i.getId() == -1) {
                C13163b.this.f45116f.setChecked(true);
                C13163b.this.f45118h.notifyDataSetChanged();
            }
            C13163b c13163b2 = C13163b.this;
            c13163b2.m50771F(c13163b2.f45115e.getText());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.b$h */
    public class h implements TextWatcher {
        public h() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            C13163b.this.m50771F(s11);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.b$i */
    public class i implements View.OnTouchListener {
        public i() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            if (event.getAction() == 0) {
                if (C13163b.this.f45126p == null) {
                    C13163b.this.f45126p = new TaskGroup();
                    C13163b.this.f45126p.setId(-1L);
                }
                C13163b c13163b = C13163b.this;
                c13163b.m50771F(c13163b.f45115e.getText());
                C13163b c13163b2 = C13163b.this;
                c13163b2.f45119i = c13163b2.f45126p;
                C13163b.this.f45118h.notifyDataSetChanged();
                C13163b.this.f45116f.setChecked(true);
                C13163b.this.f45115e.setCursorVisible(true);
                C13163b.this.f45115e.setSelection(C13163b.this.f45115e.length());
                C13163b.this.f45115e.requestFocus();
                C26119y.m106951u0(C13163b.this.f45121k, C13163b.this.f45115e);
                C13163b.this.f45123m = true;
                return false;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.b$j */
    public class j implements Observer<C32518b<TaskGroupResponse>> {
        public j() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TaskGroupResponse> apiResponse) {
            if (apiResponse.m132376g()) {
                TaskGroupResponse taskGroupResponse = apiResponse.f125855c;
                if (taskGroupResponse != null && taskGroupResponse.getResult() == 1) {
                    if (apiResponse.f125855c.getData() != null && apiResponse.f125855c.getData() != null) {
                        List<TaskGroup> data = apiResponse.f125855c.getData();
                        C13163b.this.f45125o.clear();
                        C13163b.this.f45125o.addAll(data);
                        if (C13163b.this.f45125o != null && !C13163b.this.f45125o.isEmpty()) {
                            C13163b c13163b = C13163b.this;
                            c13163b.f45119i = (TaskGroup) c13163b.f45125o.get(0);
                        }
                        C13163b.this.f45118h.m48478s(C13163b.this.f45125o);
                        C13163b.this.f45118h.notifyDataSetChanged();
                        C13163b.this.m50783z(1);
                        return;
                    }
                    return;
                }
                List<TaskGroup> listM47297c = C12264c.m47294i(C13163b.this.f45121k).m47297c();
                C13163b.this.f45125o.clear();
                C13163b.this.f45125o.addAll(listM47297c);
                if (C13163b.this.f45125o != null && !C13163b.this.f45125o.isEmpty()) {
                    C13163b c13163b2 = C13163b.this;
                    c13163b2.f45119i = (TaskGroup) c13163b2.f45125o.get(0);
                }
                C13163b.this.f45118h.m48478s(C13163b.this.f45125o);
                C13163b.this.f45118h.notifyDataSetChanged();
                C13163b.this.m50783z(1);
                return;
            }
            if (apiResponse.m132373d()) {
                List<TaskGroup> listM47297c2 = C12264c.m47294i(C13163b.this.f45121k).m47297c();
                C13163b.this.f45125o.clear();
                C13163b.this.f45125o.addAll(listM47297c2);
                if (C13163b.this.f45125o != null && !C13163b.this.f45125o.isEmpty()) {
                    C13163b c13163b3 = C13163b.this;
                    c13163b3.f45119i = (TaskGroup) c13163b3.f45125o.get(0);
                }
                C13163b.this.f45118h.m48478s(C13163b.this.f45125o);
                C13163b.this.f45118h.notifyDataSetChanged();
                C13163b.this.m50783z(1);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.b$k */
    public class k implements InterfaceC39534f<Result> {
        public k() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<Result> call, Throwable t11) {
            C13163b.this.f45117g.setVisibility(8);
            C6518a.m23606k(C8104e.m30969l().m30979m(), "创建分组失败").m23623s();
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<Result> call, C39533e0<Result> response) {
            C13163b.this.f45117g.setVisibility(8);
            if (!response.m160417g()) {
                C6518a.m23606k(C8104e.m30969l().m30979m(), "创建分组失败").m23623s();
            } else if (response.m160413a() != null) {
                C13163b.this.m50778a(response.m160413a());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.b$l */
    public class l implements View.OnClickListener {
        public l() {
        }

        public /* synthetic */ l(C13163b c13163b, c cVar) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C13163b.this.f45119i == null) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (v11.getId() == C8207R.id.btnOk) {
                if (C13163b.this.f45119i.getId() != -1) {
                    C13163b.this.m50772G(0);
                    if (C13163b.this.f45128r != null) {
                        C13163b.this.f45128r.mo49209b(C13163b.this.f45119i);
                        C13163b.this.m50781x();
                    }
                } else {
                    String strTrim = C13163b.this.f45115e.getText().toString().trim();
                    if (!C26117w.m106865q(strTrim)) {
                        C13163b.this.m50780w(strTrim);
                    } else {
                        C6518a.m23605j(C13163b.this.f45121k, C8207R.string.group_name_not_null).m23623s();
                        NBSActionInstrumentation.onClickEventExit();
                        return;
                    }
                }
            } else if (v11.getId() == C8207R.id.emptyView) {
                C13163b.this.m50781x();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.b$m */
    public interface m {
        /* renamed from: a */
        void mo49208a();

        /* renamed from: b */
        void mo49209b(TaskGroup taskGroup);

        /* renamed from: c */
        void mo49210c();
    }

    /* renamed from: A */
    public static void m50746A(Activity context, Bundle bundle, int requestCode) {
        new Intent(context, (Class<?>) SelectClassFragment.class).putExtras(bundle);
        C8107h.m31048c(context, SelectClassFragment.class, bundle, requestCode);
    }

    /* renamed from: G */
    public final void m50772G(int type) {
        this.f45117g.setVisibility(0);
        C11563d.m44343l().m44362u(C21883s.m86637Cb(type, this.f45122l.f23564id, AccountManager.m97946E().m97969F().getPuid(), this.f45119i.getId())).mo160392i(new a());
    }

    /* renamed from: H */
    public void m50773H(m callback) {
        this.f45128r = callback;
    }

    /* renamed from: I */
    public void m50774I(int visibility) {
        this.f45114d.setVisibility(visibility);
    }

    /* renamed from: J */
    public void m50775J(Course mCourse) {
        this.f45122l = mCourse;
    }

    /* renamed from: K */
    public void m50776K(LoaderManager mLoaderManager) {
        this.f45120j = mLoaderManager;
    }

    /* renamed from: L */
    public void m50777L(View parentView) {
        PopupWindow popupWindow = this.f45112b;
        if (popupWindow == null || popupWindow.isShowing()) {
            return;
        }
        this.f45112b.showAtLocation(parentView, 80, 0, 0);
        C6778g.m24682d().m24684b(this.f45112b);
    }

    /* renamed from: v */
    public void m50779v(int classCount) {
        if (classCount <= 0) {
            this.f45113c.setText(C8207R.string.no_class_choose);
            return;
        }
        this.f45113c.setText(classCount + "");
    }

    /* renamed from: w */
    public final void m50780w(String groupName) {
        this.f45117g.setVisibility(0);
        C11563d.m44343l().m44346d(groupName, this.f45122l.f23564id).mo160392i(new k());
    }

    /* renamed from: x */
    public void m50781x() {
        PopupWindow popupWindow = this.f45112b;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.f45112b.dismiss();
    }

    public C13163b(Activity context) {
        m50770E(context);
        this.f45121k = context;
    }

    /* renamed from: B */
    public void m50767B(Context context) {
        C11563d.m44343l().m44360s(this.f45122l.f23564id).observeForever(new j());
    }

    /* renamed from: C */
    public final View m50768C(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.class_activity_setting_footer, (ViewGroup) this.f45111a, false);
        this.f45115e = (EditText) viewInflate.findViewById(C8207R.id.etInputGroup);
        CheckBox checkBox = (CheckBox) viewInflate.findViewById(C8207R.id.cb_selector);
        this.f45116f = checkBox;
        checkBox.setOnCheckedChangeListener(new g());
        this.f45115e.setClickable(true);
        this.f45115e.setOnTouchListener(this.f45127q);
        this.f45115e.addTextChangedListener(new h());
        return viewInflate;
    }

    /* renamed from: D */
    public final View m50769D(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.class_activity_setting_header, (ViewGroup) this.f45111a, false);
        this.f45113c = (TextView) viewInflate.findViewById(C8207R.id.tvArrow);
        View viewFindViewById = viewInflate.findViewById(C8207R.id.rl2ClassList);
        this.f45114d = viewFindViewById;
        viewFindViewById.setOnClickListener(new f());
        return viewInflate;
    }

    /* renamed from: E */
    public void m50770E(Context context) {
        c cVar = null;
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.pw_activity_setting, (ViewGroup) null);
        viewInflate.findViewById(C8207R.id.emptyView).setOnClickListener(new l(this, cVar));
        View viewFindViewById = viewInflate.findViewById(C8207R.id.pbWait);
        this.f45117g = viewFindViewById;
        viewFindViewById.setVisibility(8);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) viewInflate.findViewById(C8207R.id.rvGroup);
        this.f45111a = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(context));
        Button button = (Button) viewInflate.findViewById(C8207R.id.btnOk);
        this.f45124n = button;
        button.setOnClickListener(new l(this, cVar));
        this.f45111a.m131410c(m50769D(context));
        this.f45111a.m131409b(m50768C(context));
        ClassSettingGroupListAdapter classSettingGroupListAdapter = new ClassSettingGroupListAdapter(context);
        this.f45118h = classSettingGroupListAdapter;
        this.f45111a.setAdapter(classSettingGroupListAdapter);
        this.f45118h.m48476q(new c());
        this.f45111a.addOnScrollListener(new d());
        PopupWindow popupWindow = new PopupWindow(context);
        this.f45112b = popupWindow;
        popupWindow.setWidth(-1);
        this.f45112b.setHeight(-2);
        this.f45112b.setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(C8207R.color.trans_50)));
        this.f45112b.setFocusable(true);
        this.f45112b.setOutsideTouchable(true);
        this.f45112b.setOnDismissListener(new e());
        this.f45112b.setContentView(viewInflate);
    }

    /* renamed from: F */
    public final void m50771F(Editable s11) {
        if (s11.length() > 0) {
            this.f45124n.setEnabled(true);
            this.f45124n.setBackgroundResource(C8207R.drawable.btn_blue_bg);
        } else {
            this.f45124n.setEnabled(false);
            this.f45124n.setBackgroundResource(C8207R.drawable.btn_blue_b2e0ff_xml);
        }
    }

    /* renamed from: a */
    public final void m50778a(Result data) {
        if (data.getStatus() == 1) {
            TaskGroup taskGroup = (TaskGroup) data.getData();
            C12264c.m47294i(this.f45121k).m47295a(taskGroup);
            this.f45118h.m48474o(taskGroup);
            this.f45119i = taskGroup;
            this.f45118h.notifyDataSetChanged();
            this.f45125o.add(taskGroup);
            m50772G(0);
            m mVar = this.f45128r;
            if (mVar != null) {
                mVar.mo49209b(this.f45119i);
                m50781x();
            }
            this.f45116f.setChecked(false);
            return;
        }
        C6518a.m23606k(this.f45121k, data.getMessage()).m23623s();
    }

    /* renamed from: y */
    public final void m50782y(Result data) {
        if (data.getStatus() == 1) {
            String str = (String) data.getData();
            List<TaskGroup> listM48475p = this.f45118h.m48475p();
            int i11 = 0;
            while (true) {
                if (i11 >= listM48475p.size()) {
                    break;
                }
                if (C26117w.m106852d(listM48475p.get(i11).getId() + "", str)) {
                    this.f45119i = listM48475p.get(i11);
                    break;
                }
                i11++;
            }
            this.f45118h.notifyDataSetChanged();
        }
    }

    /* renamed from: z */
    public final void m50783z(int type) {
        C11563d.m44343l().m44349g(C21883s.m86637Cb(type, this.f45122l.f23564id, AccountManager.m97946E().m97969F().getPuid(), 0L)).mo160392i(new b());
    }
}
