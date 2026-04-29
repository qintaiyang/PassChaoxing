package com.chaoxing.reminder.activity;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.mobile.attachment.bean.RemindBean;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.chaoxing.reminder.C23932R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import nr.C37996a;
import nr.C38002g;
import nr.C38003h;
import nr.C38005j;
import p692jr.C35186e;
import tg.C40304w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RemindBoxActivity extends AppCompatActivity implements View.OnClickListener {

    /* renamed from: a */
    public ImageView f90191a;

    /* renamed from: b */
    public ImageView f90192b;

    /* renamed from: c */
    public TextView f90193c;

    /* renamed from: d */
    public RadioGroup f90194d;

    /* renamed from: e */
    public RadioButton f90195e;

    /* renamed from: f */
    public RadioButton f90196f;

    /* renamed from: g */
    public int f90197g;

    /* renamed from: h */
    public PopupWindow f90198h;

    /* renamed from: i */
    public RelativeLayout f90199i;

    /* renamed from: j */
    public LinearLayout f90200j;

    /* renamed from: k */
    public C38003h f90201k;

    /* renamed from: l */
    public ListView f90202l;

    /* renamed from: n */
    public C35186e f90204n;

    /* renamed from: m */
    public List<RemindBean> f90203m = new ArrayList();

    /* renamed from: o */
    public AdapterView.OnItemClickListener f90205o = new C23944b();

    /* renamed from: p */
    public AdapterView.OnItemLongClickListener f90206p = new C23945c();

    /* renamed from: q */
    public RadioGroup.OnCheckedChangeListener f90207q = new C23946d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reminder.activity.RemindBoxActivity$a */
    public class C23943a implements AbsListView.OnScrollListener {
        public C23943a() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i11) {
            RemindBoxActivity.this.f90204n.mo104103j();
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i11, int i12, int i13) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reminder.activity.RemindBoxActivity$b */
    public class C23944b implements AdapterView.OnItemClickListener {
        public C23944b() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) {
            NBSActionInstrumentation.onItemClickEnter(view, i11);
            Intent intent = new Intent(RemindBoxActivity.this, (Class<?>) RemindDetailActivity.class);
            Bundle bundle = new Bundle();
            bundle.putParcelable("remind", (Parcelable) RemindBoxActivity.this.f90203m.get(i11));
            intent.putExtras(bundle);
            RemindBoxActivity.this.startActivity(intent);
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reminder.activity.RemindBoxActivity$c */
    public class C23945c implements AdapterView.OnItemLongClickListener {
        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i11, long j11) {
            return false;
        }

        public C23945c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reminder.activity.RemindBoxActivity$d */
    public class C23946d implements RadioGroup.OnCheckedChangeListener {
        public C23946d() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i11) {
            if (i11 == C23932R.id.rb_unhappen) {
                RemindBoxActivity.this.f90197g = 0;
            } else if (i11 == C23932R.id.rb_past) {
                RemindBoxActivity.this.f90197g = 1;
            }
            RemindBoxActivity.this.f90204n.mo104103j();
            RemindBoxActivity remindBoxActivity = RemindBoxActivity.this;
            remindBoxActivity.m97688a5(remindBoxActivity.f90197g);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reminder.activity.RemindBoxActivity$e */
    public class DialogInterfaceOnClickListenerC23947e implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC23947e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reminder.activity.RemindBoxActivity$f */
    public class DialogInterfaceOnClickListenerC23948f implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f90213a;

        public DialogInterfaceOnClickListenerC23948f(int i11) {
            this.f90213a = i11;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            RemindBoxActivity.this.m97686W4(this.f90213a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reminder.activity.RemindBoxActivity$g */
    public class C23949g implements Comparator {
        public C23949g() {
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((RemindBean) obj2).getHappenTime().compareTo(((RemindBean) obj).getHappenTime());
        }
    }

    /* renamed from: W4 */
    public void m97686W4(int i11) {
        new C38002g(this).m156520d(this.f90203m.get(i11));
        this.f90203m.remove(i11);
        this.f90204n.notifyDataSetChanged();
    }

    /* renamed from: X4 */
    public void m97687X4(int i11) {
        C38002g c38002g = new C38002g(this);
        if (this.f90203m.get(i11).getRemindTime().longValue() > 0) {
            c38002g.m156529m(new RemindBean(0, Long.valueOf(System.currentTimeMillis()), Long.valueOf(this.f90203m.get(i11).getHappenTime().longValue() + this.f90203m.get(i11).getRemindTime().longValue()), this.f90203m.get(i11).getRemindTime(), this.f90203m.get(i11).getRemindContent(), 0));
        }
        c38002g.m156522f(this.f90203m.get(i11), 1);
        this.f90203m.remove(i11);
        this.f90204n.notifyDataSetChanged();
    }

    /* renamed from: a5 */
    public void m97688a5(int i11) {
        ArrayList<RemindBean> arrayListM156534c = this.f90201k.m156534c(C37996a.f140409d, i11);
        this.f90203m = arrayListM156534c;
        if (arrayListM156534c != null || arrayListM156534c.size() > 0) {
            Collections.sort(this.f90203m, new C23949g());
            if (i11 == 0) {
                Collections.reverse(this.f90203m);
            }
        }
        TextView textView = this.f90193c;
        List<RemindBean> list = this.f90203m;
        textView.setVisibility((list == null || list.size() <= 0) ? 0 : 8);
        this.f90204n.m139798t(this.f90203m);
        this.f90204n.m139797s(i11);
        this.f90204n.notifyDataSetChanged();
    }

    /* renamed from: b5 */
    public void m97689b5() {
        Intent intent = new Intent(this, (Class<?>) GroupEditActivity.class);
        intent.putExtra("happenFlag", this.f90197g);
        startActivity(intent);
    }

    /* renamed from: c5 */
    public void m97690c5() {
        C38005j c38005j = new C38005j(this, C40304w.f146818D);
        if (TextUtils.isEmpty(c38005j.m156571l("account"))) {
            return;
        }
        C37996a.f140409d = c38005j.m156571l("account");
    }

    /* renamed from: e5 */
    public void m97691e5(int i11) {
        new AlertDialog.Builder(this).setTitle("提示").setMessage("真的要删除该提醒吗？").setPositiveButton(C7649b.f24733I, new DialogInterfaceOnClickListenerC23948f(i11)).setNegativeButton(EditorForHtmlFragment.f41743O1, new DialogInterfaceOnClickListenerC23947e()).show();
    }

    public void initView() {
        this.f90191a = (ImageView) findViewById(C23932R.id.iv_back);
        this.f90192b = (ImageView) findViewById(C23932R.id.iv_menu);
        this.f90193c = (TextView) findViewById(C23932R.id.no_remind);
        this.f90202l = (ListView) findViewById(C23932R.id.remind_box_lv);
        this.f90195e = (RadioButton) findViewById(C23932R.id.rb_unhappen);
        this.f90196f = (RadioButton) findViewById(C23932R.id.rb_past);
        this.f90194d = (RadioGroup) findViewById(C23932R.id.action_rg);
        this.f90199i = (RelativeLayout) findViewById(C23932R.id.reminder_search);
        this.f90200j = (LinearLayout) findViewById(C23932R.id.box_lv_container);
        this.f90192b.setOnClickListener(this);
        this.f90191a.setOnClickListener(this);
        this.f90200j.setOnClickListener(this);
        this.f90199i.setOnClickListener(this);
        this.f90202l.setOnItemClickListener(this.f90205o);
        this.f90202l.setOnItemLongClickListener(this.f90206p);
        this.f90194d.setOnCheckedChangeListener(this.f90207q);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C35186e c35186e;
        NBSActionInstrumentation.onClickEventEnter(view);
        int id2 = view.getId();
        if (id2 == C23932R.id.iv_menu) {
            startActivity(new Intent(this, (Class<?>) AddRemindActivity.class));
        } else if (id2 == C23932R.id.iv_back) {
            finish();
        } else if (id2 == C23932R.id.reminder_search) {
            startActivity(new Intent(this, (Class<?>) ReminderSearchActivity.class));
        } else if (id2 == C23932R.id.box_lv_container && (c35186e = this.f90204n) != null) {
            c35186e.mo104103j();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        setContentView(C23932R.layout.activity_remind_box);
        initView();
        m97690c5();
        this.f90201k = new C38003h(this);
        C35186e c35186e = new C35186e(this, this.f90203m);
        this.f90204n = c35186e;
        this.f90202l.setAdapter((ListAdapter) c35186e);
        this.f90202l.setOnScrollListener(new C23943a());
        m97688a5(0);
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        m97688a5(this.f90197g);
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
