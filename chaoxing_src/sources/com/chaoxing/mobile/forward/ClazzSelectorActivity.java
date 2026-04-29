package com.chaoxing.mobile.forward;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.chaoxing.core.DefaultFragmentActivity;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.forward.C13439c;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ClazzSelectorActivity extends DefaultFragmentActivity implements View.OnClickListener {

    /* renamed from: a */
    public TextView f45687a;

    /* renamed from: b */
    public Button f45688b;

    /* renamed from: c */
    public Button f45689c;

    /* renamed from: d */
    public Button f45690d;

    /* renamed from: e */
    public ListView f45691e;

    /* renamed from: f */
    public List<Clazz> f45692f;

    /* renamed from: g */
    public Course f45693g;

    /* renamed from: h */
    public C13439c f45694h;

    /* renamed from: i */
    public ArrayList<Clazz> f45695i = new ArrayList<>();

    /* renamed from: j */
    public AdapterView.OnItemClickListener f45696j = new C13290a();

    /* renamed from: k */
    public C13439c.b f45697k = new C13291b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.forward.ClazzSelectorActivity$a */
    public class C13290a implements AdapterView.OnItemClickListener {
        public C13290a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            ((CheckBox) view.findViewById(C8207R.id.cb_selector)).setChecked(!r1.isChecked());
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ClazzSelectorActivity$b */
    public class C13291b implements C13439c.b {
        public C13291b() {
        }

        @Override // com.chaoxing.mobile.forward.C13439c.b
        /* renamed from: a */
        public void mo51193a(boolean selected, Clazz clazz) {
            if (selected) {
                ClazzSelectorActivity.this.f45695i.add(clazz);
            } else {
                ClazzSelectorActivity.this.f45695i.remove(clazz);
            }
            ClazzSelectorActivity.this.m51191W4();
        }

        @Override // com.chaoxing.mobile.forward.C13439c.b
        /* renamed from: b */
        public boolean mo51194b(Clazz clazz) {
            return ClazzSelectorActivity.this.f45695i.contains(clazz);
        }
    }

    /* renamed from: U4 */
    private boolean m51190U4() {
        return this.f45695i.size() > 0 && this.f45695i.size() == this.f45692f.size();
    }

    private void initView() {
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        this.f45687a = textView;
        textView.setText("选择课程");
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f45688b = button;
        button.setOnClickListener(this);
        Button button2 = (Button) findViewById(C8207R.id.btnLeft2);
        this.f45689c = button2;
        button2.setOnClickListener(this);
        Button button3 = (Button) findViewById(C8207R.id.btnRight);
        this.f45690d = button3;
        button3.setOnClickListener(this);
        this.f45690d.setVisibility(8);
        this.f45691e = (ListView) findViewById(C8207R.id.lv_class);
        C13439c c13439c = new C13439c(this, this.f45692f);
        this.f45694h = c13439c;
        c13439c.m51778d(this.f45697k);
        this.f45691e.setOnItemClickListener(this.f45696j);
        this.f45691e.setAdapter((ListAdapter) this.f45694h);
        m51191W4();
    }

    /* renamed from: X4 */
    public final void m51192X4() {
        Intent intent = new Intent();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        Iterator<Clazz> it = this.f45695i.iterator();
        while (it.hasNext()) {
            Clazz clazzCopy = it.next().copy();
            if (clazzCopy != null) {
                clazzCopy.course = null;
                arrayList.add(clazzCopy);
            }
        }
        this.f45693g.clazzList = new ArrayList<>();
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("clazzList", arrayList);
        bundle.putParcelable("course", this.f45693g);
        intent.putExtra("data", bundle);
        intent.putExtras(bundle);
        setResult(-1, intent);
        finish();
    }

    /* renamed from: W4 */
    public final void m51191W4() {
        if (m51190U4()) {
            this.f45689c.setText(getString(C25727R.string.public_cancel_select_all));
            this.f45689c.setTextColor(Color.parseColor(WheelView.f45509w));
            this.f45689c.setVisibility(0);
        } else {
            this.f45689c.setText(getString(C25727R.string.public_select_all));
            this.f45689c.setTextColor(Color.parseColor(WheelView.f45509w));
            this.f45689c.setVisibility(0);
        }
        if (this.f45695i.size() > 0) {
            this.f45690d.setText(getString(C8207R.string.comment_done) + "(" + this.f45695i.size() + ")");
            this.f45690d.setTextColor(Color.parseColor(WheelView.f45509w));
            this.f45690d.setVisibility(0);
            return;
        }
        this.f45690d.setText(getString(C8207R.string.comment_done));
        this.f45690d.setTextColor(Color.parseColor("#999999"));
        this.f45690d.setVisibility(0);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnLeft) {
            onBackPressed();
        } else if (id2 == C8207R.id.btnLeft2) {
            if (m51190U4()) {
                this.f45695i.clear();
                this.f45694h.notifyDataSetChanged();
            } else {
                this.f45695i.clear();
                this.f45695i.addAll(this.f45692f);
                this.f45694h.notifyDataSetChanged();
            }
            m51191W4();
        } else if (id2 == C8207R.id.btnRight && this.f45695i.size() > 0) {
            m51192X4();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_clazz_selector);
        Bundle extras = getIntent().getExtras();
        this.f45693g = (Course) extras.get("course");
        ArrayList parcelableArrayList = extras.getParcelableArrayList("clazzList");
        this.f45692f = parcelableArrayList;
        Iterator it = parcelableArrayList.iterator();
        while (it.hasNext()) {
            ((Clazz) it.next()).course = this.f45693g;
        }
        initView();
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

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
