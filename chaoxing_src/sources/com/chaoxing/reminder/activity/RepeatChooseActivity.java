package com.chaoxing.reminder.activity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.chaoxing.reminder.C23932R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import nr.C37996a;
import p692jr.C35185d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RepeatChooseActivity extends AppCompatActivity implements View.OnClickListener {

    /* renamed from: a */
    public TextView f90267a;

    /* renamed from: b */
    public TextView f90268b;

    /* renamed from: c */
    public ImageView f90269c;

    /* renamed from: d */
    public ImageView f90270d;

    /* renamed from: e */
    public ListView f90271e;

    /* renamed from: f */
    public C35185d f90272f;

    /* renamed from: h */
    public String f90274h;

    /* renamed from: g */
    public Long f90273g = 0L;

    /* renamed from: i */
    public AdapterView.OnItemClickListener f90275i = new C23960a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reminder.activity.RepeatChooseActivity$a */
    public class C23960a implements AdapterView.OnItemClickListener {
        public C23960a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) {
            int i12;
            NBSActionInstrumentation.onItemClickEnter(view, i11);
            for (int i13 = 0; i13 < adapterView.getChildCount(); i13++) {
                View viewFindViewById = adapterView.getChildAt(i13).findViewById(C23932R.id.iv_repeat_choosed);
                if (i13 == i11) {
                    i12 = 0;
                } else {
                    i12 = 8;
                }
                viewFindViewById.setVisibility(i12);
            }
            if (i11 == 0) {
                RepeatChooseActivity.this.f90273g = 0L;
                RepeatChooseActivity repeatChooseActivity = RepeatChooseActivity.this;
                repeatChooseActivity.f90274h = repeatChooseActivity.getResources().getString(C23932R.string.remind_never);
            } else if (1 == i11) {
                RepeatChooseActivity.this.f90273g = C37996a.f140407b;
                RepeatChooseActivity repeatChooseActivity2 = RepeatChooseActivity.this;
                repeatChooseActivity2.f90274h = repeatChooseActivity2.getResources().getString(C23932R.string.remind_everyday);
            } else if (2 == i11) {
                RepeatChooseActivity.this.f90273g = Long.valueOf(C37996a.f140407b.longValue() * 7);
                RepeatChooseActivity repeatChooseActivity3 = RepeatChooseActivity.this;
                repeatChooseActivity3.f90274h = repeatChooseActivity3.getResources().getString(C23932R.string.remind_one_week);
            } else if (3 == i11) {
                RepeatChooseActivity.this.f90273g = Long.valueOf(C37996a.f140407b.longValue() * 14);
                RepeatChooseActivity repeatChooseActivity4 = RepeatChooseActivity.this;
                repeatChooseActivity4.f90274h = repeatChooseActivity4.getResources().getString(C23932R.string.remind_two_weeks);
            } else if (4 == i11) {
                RepeatChooseActivity.this.f90273g = Long.valueOf(C37996a.f140407b.longValue() * 30);
                RepeatChooseActivity repeatChooseActivity5 = RepeatChooseActivity.this;
                repeatChooseActivity5.f90274h = repeatChooseActivity5.getResources().getString(C23932R.string.remind_one_mounth);
            } else if (5 == i11) {
                RepeatChooseActivity.this.f90273g = Long.valueOf(C37996a.f140407b.longValue() * 365);
                RepeatChooseActivity repeatChooseActivity6 = RepeatChooseActivity.this;
                repeatChooseActivity6.f90274h = repeatChooseActivity6.getResources().getString(C23932R.string.remind_one_year);
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    public void initView() {
        this.f90267a = (TextView) findViewById(C23932R.id.actionbar_tv_mid);
        this.f90268b = (TextView) findViewById(C23932R.id.actionbar_tv_right);
        this.f90269c = (ImageView) findViewById(C23932R.id.actionbar_iv_left);
        this.f90270d = (ImageView) findViewById(C23932R.id.actionbar_iv_add);
        this.f90271e = (ListView) findViewById(C23932R.id.repeat_lv);
        this.f90268b.setVisibility(8);
        this.f90270d.setVisibility(8);
        this.f90267a.setText(getResources().getString(C23932R.string.remind_repeat));
        this.f90269c.setOnClickListener(this);
        C35185d c35185d = new C35185d(this);
        this.f90272f = c35185d;
        this.f90271e.setAdapter((ListAdapter) c35185d);
        this.f90271e.setOnItemClickListener(this.f90275i);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    public void onBackPressed() {
        Intent intent = new Intent();
        intent.putExtra("repeatTime", this.f90273g);
        intent.putExtra("repeatName", this.f90274h);
        setResult(-1, intent);
        finish();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view.getId() == C23932R.id.actionbar_iv_left) {
            Intent intent = new Intent();
            intent.putExtra("repeatTime", this.f90273g);
            intent.putExtra("repeatName", this.f90274h);
            setResult(-1, intent);
            finish();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        setContentView(C23932R.layout.activity_repeat_choose);
        this.f90274h = getResources().getString(C23932R.string.remind_never);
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

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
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
