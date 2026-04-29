package com.chaoxing.reminder.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.EditText;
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
import nr.C38003h;
import p692jr.C35184c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ReminderSearchActivity extends Activity implements View.OnClickListener {

    /* renamed from: a */
    public TextView f90253a;

    /* renamed from: b */
    public TextView f90254b;

    /* renamed from: c */
    public TextView f90255c;

    /* renamed from: d */
    public ImageView f90256d;

    /* renamed from: e */
    public ImageView f90257e;

    /* renamed from: f */
    public EditText f90258f;

    /* renamed from: g */
    public ListView f90259g;

    /* renamed from: h */
    public C38003h f90260h;

    /* renamed from: i */
    public C35184c f90261i;

    /* renamed from: j */
    public ArrayList<RemindBean> f90262j;

    /* renamed from: k */
    public AdapterView.OnItemClickListener f90263k = new C23958a();

    /* renamed from: l */
    public TextView.OnEditorActionListener f90264l = new C23959b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reminder.activity.ReminderSearchActivity$a */
    public class C23958a implements AdapterView.OnItemClickListener {
        public C23958a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) {
            NBSActionInstrumentation.onItemClickEnter(view, i11);
            Intent intent = new Intent(ReminderSearchActivity.this, (Class<?>) RemindDetailActivity.class);
            Bundle bundle = new Bundle();
            bundle.putParcelable("remind", (Parcelable) ReminderSearchActivity.this.f90262j.get(i11));
            intent.putExtras(bundle);
            ReminderSearchActivity.this.startActivity(intent);
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reminder.activity.ReminderSearchActivity$b */
    public class C23959b implements TextView.OnEditorActionListener {
        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
            if (i11 == 3) {
                ((InputMethodManager) ReminderSearchActivity.this.getSystemService("input_method")).hideSoftInputFromWindow(ReminderSearchActivity.this.f90258f.getWindowToken(), 0);
                if (TextUtils.isEmpty(ReminderSearchActivity.this.f90258f.getText().toString().trim())) {
                    C6518a.m23606k(ReminderSearchActivity.this, "请输入检索词").m23623s();
                } else {
                    ReminderSearchActivity reminderSearchActivity = ReminderSearchActivity.this;
                    reminderSearchActivity.m97699d(reminderSearchActivity.f90258f.getText().toString().trim());
                }
            }
            return false;
        }

        public C23959b() {
        }
    }

    /* renamed from: c */
    public void m97698c() {
        this.f90256d = (ImageView) findViewById(C23932R.id.actionbar_iv_left);
        this.f90253a = (TextView) findViewById(C23932R.id.actionbar_tv_mid);
        this.f90254b = (TextView) findViewById(C23932R.id.actionbar_tv_right);
        this.f90257e = (ImageView) findViewById(C23932R.id.actionbar_iv_add);
        this.f90258f = (EditText) findViewById(C23932R.id.search_content_et);
        this.f90259g = (ListView) findViewById(C23932R.id.search_result_lv);
        this.f90255c = (TextView) findViewById(C23932R.id.no_data_hint);
        this.f90256d.setOnClickListener(this);
        this.f90254b.setOnClickListener(this);
        this.f90259g.setOnItemClickListener(this.f90263k);
        this.f90253a.setText(getResources().getString(C23932R.string.remind_search));
        this.f90254b.setVisibility(8);
        this.f90257e.setVisibility(8);
        this.f90258f.setOnEditorActionListener(this.f90264l);
    }

    /* renamed from: d */
    public void m97699d(String str) {
        ArrayList<RemindBean> arrayListM156544m = this.f90260h.m156544m(str);
        this.f90262j = arrayListM156544m;
        this.f90261i.m139789c(arrayListM156544m);
        this.f90261i.notifyDataSetChanged();
        TextView textView = this.f90255c;
        ArrayList<RemindBean> arrayList = this.f90262j;
        textView.setVisibility((arrayList == null || arrayList.size() <= 0) ? 0 : 8);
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
            finish();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        setContentView(C23932R.layout.activity_reminder_search);
        m97698c();
        this.f90260h = new C38003h(this);
        C35184c c35184c = new C35184c(this, this.f90262j);
        this.f90261i = c35184c;
        this.f90259g.setAdapter((ListAdapter) c35184c);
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
