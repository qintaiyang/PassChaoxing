package com.chaoxing.reminder.activity;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.attachment.bean.RemindBean;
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
import p692jr.C35183b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class GroupEditActivity extends Activity implements View.OnClickListener {

    /* renamed from: a */
    public ImageView f90151a;

    /* renamed from: b */
    public TextView f90152b;

    /* renamed from: c */
    public TextView f90153c;

    /* renamed from: d */
    public ListView f90154d;

    /* renamed from: j */
    public int f90160j;

    /* renamed from: k */
    public boolean f90161k;

    /* renamed from: f */
    public List<RemindBean> f90156f = new ArrayList();

    /* renamed from: g */
    public List<Boolean> f90157g = new ArrayList();

    /* renamed from: e */
    public List<RemindBean> f90155e;

    /* renamed from: h */
    public C35183b f90158h = new C35183b(this, this.f90155e);

    /* renamed from: i */
    public C38003h f90159i = new C38003h(this);

    /* renamed from: l */
    public AdapterView.OnItemClickListener f90162l = new C23936a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reminder.activity.GroupEditActivity$a */
    public class C23936a implements AdapterView.OnItemClickListener {
        public C23936a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) throws Resources.NotFoundException {
            int i12;
            int color;
            String str;
            NBSActionInstrumentation.onItemClickEnter(view, i11);
            CheckBox checkBox = (CheckBox) view.findViewById(C23932R.id.group_edit_item_cb);
            boolean z11 = true;
            checkBox.setChecked(!checkBox.isChecked());
            if (checkBox.isChecked()) {
                GroupEditActivity.this.f90156f.add((RemindBean) GroupEditActivity.this.f90155e.get(i11));
            } else {
                GroupEditActivity.this.f90156f.remove(GroupEditActivity.this.f90155e.get(i11));
            }
            GroupEditActivity.this.f90157g.set(i11, Boolean.valueOf(checkBox.isChecked()));
            GroupEditActivity.this.f90158h.m139784c(GroupEditActivity.this.f90157g);
            GroupEditActivity.this.f90158h.notifyDataSetChanged();
            TextView textView = GroupEditActivity.this.f90153c;
            if (GroupEditActivity.this.f90156f.size() > 0) {
                i12 = C23932R.color.chaoxingBlue;
            } else {
                i12 = C23932R.drawable.shape_line_bg;
            }
            textView.setBackgroundResource(i12);
            TextView textView2 = GroupEditActivity.this.f90153c;
            if (GroupEditActivity.this.f90156f.size() > 0) {
                color = -1;
            } else {
                color = GroupEditActivity.this.getResources().getColor(C23932R.color.timeGrey);
            }
            textView2.setTextColor(color);
            TextView textView3 = GroupEditActivity.this.f90152b;
            if (GroupEditActivity.this.f90156f.size() == GroupEditActivity.this.f90155e.size()) {
                str = "取消全选";
            } else {
                str = "全选";
            }
            textView3.setText(str);
            GroupEditActivity groupEditActivity = GroupEditActivity.this;
            if (groupEditActivity.f90156f.size() != GroupEditActivity.this.f90155e.size()) {
                z11 = false;
            }
            groupEditActivity.f90161k = z11;
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reminder.activity.GroupEditActivity$b */
    public class C23937b implements Comparator {
        public C23937b() {
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((RemindBean) obj2).getHappenTime().compareTo(((RemindBean) obj).getHappenTime());
        }
    }

    /* renamed from: h */
    public final void m97662h() {
        this.f90151a = (ImageView) findViewById(C23932R.id.group_edit_exit);
        this.f90152b = (TextView) findViewById(C23932R.id.group_edit_choose_mode);
        this.f90153c = (TextView) findViewById(C23932R.id.group_edit_delete_tv);
        this.f90154d = (ListView) findViewById(C23932R.id.group_edit_lv);
        this.f90152b.setOnClickListener(this);
        this.f90151a.setOnClickListener(this);
        this.f90153c.setOnClickListener(this);
        this.f90154d.setAdapter((ListAdapter) this.f90158h);
        this.f90154d.setOnItemClickListener(this.f90162l);
    }

    /* renamed from: i */
    public void m97663i(int i11) {
        this.f90155e = this.f90159i.m156534c(C37996a.f140409d, i11);
        this.f90158h.m139785d(i11);
        List<RemindBean> list = this.f90155e;
        if (list != null || list.size() > 0) {
            Collections.sort(this.f90155e, new C23937b());
            if (i11 == 0) {
                Collections.reverse(this.f90155e);
            }
        }
        m97664j();
        this.f90158h.m139786e(this.f90155e);
        this.f90158h.notifyDataSetChanged();
    }

    /* renamed from: j */
    public void m97664j() {
        this.f90152b.setText("全选");
        this.f90153c.setBackgroundResource(C23932R.drawable.shape_line_bg);
        this.f90153c.setTextColor(getResources().getColor(C23932R.color.timeGrey));
        List<RemindBean> list = this.f90155e;
        if (list == null || list.size() <= 0) {
            return;
        }
        for (int i11 = 0; i11 < this.f90155e.size(); i11++) {
            this.f90157g.add(Boolean.FALSE);
        }
        this.f90158h.m139784c(this.f90157g);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        String str;
        int i11;
        int color;
        NBSActionInstrumentation.onClickEventEnter(view);
        int id2 = view.getId();
        if (id2 == C23932R.id.group_edit_exit) {
            finish();
        } else if (id2 == C23932R.id.group_edit_delete_tv) {
            if (this.f90156f.size() <= 0) {
                C6518a.m23606k(this, "请选择删除条目").m23623s();
                NBSActionInstrumentation.onClickEventExit();
                return;
            } else {
                new C38002g(this).m156521e(this.f90156f);
                this.f90155e.removeAll(this.f90156f);
                this.f90157g.clear();
                m97664j();
                this.f90158h.notifyDataSetChanged();
            }
        } else if (id2 == C23932R.id.group_edit_choose_mode) {
            boolean z11 = this.f90161k;
            this.f90161k = !z11;
            TextView textView = this.f90152b;
            if (!z11) {
                str = "取消全选";
            } else {
                str = "全选";
            }
            textView.setText(str);
            int i12 = 0;
            if (this.f90161k) {
                this.f90156f.clear();
                this.f90156f.addAll(this.f90155e);
                while (i12 < this.f90157g.size()) {
                    this.f90157g.set(i12, Boolean.TRUE);
                    i12++;
                }
            } else {
                while (i12 < this.f90157g.size()) {
                    this.f90157g.set(i12, Boolean.FALSE);
                    i12++;
                }
                this.f90156f.clear();
            }
            this.f90158h.m139784c(this.f90157g);
            this.f90158h.notifyDataSetChanged();
            TextView textView2 = this.f90153c;
            if (this.f90156f.size() > 0) {
                i11 = C23932R.color.chaoxingBlue;
            } else {
                i11 = C23932R.drawable.shape_line_bg;
            }
            textView2.setBackgroundResource(i11);
            TextView textView3 = this.f90153c;
            if (this.f90156f.size() > 0) {
                color = -1;
            } else {
                color = getResources().getColor(C23932R.color.timeGrey);
            }
            textView3.setTextColor(color);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        setContentView(C23932R.layout.activity_group_edit);
        m97662h();
        int intExtra = getIntent().getIntExtra("happenFlag", 0);
        this.f90160j = intExtra;
        m97663i(intExtra);
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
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

    @Override // android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
