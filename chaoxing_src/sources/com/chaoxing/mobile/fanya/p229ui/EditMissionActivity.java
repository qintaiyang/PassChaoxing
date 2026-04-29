package com.chaoxing.mobile.fanya.p229ui;

import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import com.chaoxing.fanya.aphone.p212ui.course.C7376o;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class EditMissionActivity extends BaseActivity {

    /* renamed from: k */
    public static final String f43960k = "编辑分组";

    /* renamed from: l */
    public static final String f43961l = "编辑活动";

    /* renamed from: m */
    public static final int f43962m = 0;

    /* renamed from: n */
    public static final int f43963n = 1;

    /* renamed from: a */
    public TextView f43964a;

    /* renamed from: b */
    public Button f43965b;

    /* renamed from: c */
    public Button f43966c;

    /* renamed from: d */
    public Button f43967d;

    /* renamed from: e */
    public MissionEditFragment f43968e;

    /* renamed from: f */
    public MissionGroupFragment f43969f;

    /* renamed from: g */
    public int f43970g;

    /* renamed from: h */
    public int f43971h;

    /* renamed from: i */
    public View.OnClickListener f43972i = new ViewOnClickListenerC12834a();

    /* renamed from: j */
    public List<String> f43973j = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.EditMissionActivity$a */
    public class ViewOnClickListenerC12834a implements View.OnClickListener {
        public ViewOnClickListenerC12834a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            int id2 = view.getId();
            if (id2 == C8207R.id.btnLeft) {
                EditMissionActivity.this.onBackPressed();
            } else if (id2 == C8207R.id.btnLeft2) {
                if (EditMissionActivity.this.f43970g == 1) {
                    EditMissionActivity.this.m49643g5();
                }
            } else if (id2 == C8207R.id.btnRight) {
                if (EditMissionActivity.this.f43970g == 0) {
                    EditMissionActivity.this.f43969f.m49885D9();
                } else if (EditMissionActivity.this.f43970g == 1) {
                    EditMissionActivity.this.f43968e.m49861u9();
                } else {
                    EditMissionActivity.this.f43969f.m49886q9();
                }
            } else if (id2 == C8207R.id.tvTitle) {
                EditMissionActivity.this.m49648i5(true);
                EditMissionActivity.this.m49649l5();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.EditMissionActivity$b */
    public class C12835b implements C7376o.e {

        /* renamed from: a */
        public final /* synthetic */ C7376o f43975a;

        public C12835b(final C7376o val$pwMenu) {
            this.f43975a = val$pwMenu;
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.C7376o.e
        /* renamed from: a */
        public void mo27103a(int position, String item) {
            this.f43975a.m27419g();
            EditMissionActivity.this.m49646f5(item);
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.C7376o.e
        public void onDismiss() {
            EditMissionActivity.this.m49648i5(false);
        }
    }

    /* renamed from: i5 */
    public final void m49648i5(boolean click) {
        if (click) {
            this.f43964a.setCompoundDrawablePadding(5);
            this.f43964a.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_up, 0);
        } else {
            this.f43964a.setCompoundDrawablePadding(5);
            this.f43964a.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_down, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g5 */
    public void m49643g5() {
        this.f43968e.m49857H9();
        m49647h5();
    }

    private void initView() {
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        this.f43964a = textView;
        textView.setOnClickListener(this.f43972i);
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f43965b = button;
        button.setOnClickListener(this.f43972i);
        Button button2 = (Button) findViewById(C8207R.id.btnLeft2);
        this.f43966c = button2;
        button2.setOnClickListener(this.f43972i);
        Button button3 = (Button) findViewById(C8207R.id.btnRight);
        this.f43967d = button3;
        button3.setOnClickListener(this.f43972i);
        if (this.f43970g != 3) {
            m49648i5(false);
        }
        m49644j5();
        m49647h5();
    }

    /* renamed from: j5 */
    private void m49644j5() {
        int i11 = this.f43970g;
        if (i11 == 0) {
            this.f43964a.setText("编辑分组");
        } else if (i11 == 1) {
            this.f43964a.setText("编辑活动");
        } else {
            this.f43964a.setText(getString(C8207R.string.sub_moveToFolder));
        }
    }

    /* renamed from: f5 */
    public final void m49646f5(String menu) {
        if (C26117w.m106852d("编辑分组", menu)) {
            this.f43970g = 0;
        } else {
            this.f43970g = 1;
        }
        m49644j5();
        m49648i5(false);
        this.f43971h = 0;
        m49645e5(this.f43970g);
        m49647h5();
    }

    /* renamed from: h5 */
    public void m49647h5() {
        int i11 = this.f43970g;
        if (i11 == 0) {
            this.f43966c.setVisibility(8);
            if (!this.f43969f.f44267r) {
                this.f43967d.setVisibility(8);
                return;
            } else {
                this.f43967d.setVisibility(0);
                this.f43967d.setText("完成");
                return;
            }
        }
        if (i11 != 1) {
            this.f43967d.setVisibility(0);
            this.f43967d.setText("新建分组");
            this.f43967d.setTextColor(Color.parseColor(WheelView.f45509w));
        } else if (this.f43968e != null) {
            this.f43967d.setVisibility(0);
            this.f43967d.setText("新建分组");
            this.f43966c.setTextColor(Color.parseColor(WheelView.f45509w));
            this.f43967d.setTextColor(Color.parseColor(WheelView.f45509w));
            if (this.f43968e.m49856E9()) {
                this.f43966c.setVisibility(0);
                this.f43966c.setText(getString(C25727R.string.public_cancel_select_all));
            } else {
                this.f43966c.setVisibility(0);
                this.f43966c.setText(getString(C25727R.string.public_select_all));
            }
        }
    }

    /* renamed from: l5 */
    public final void m49649l5() {
        this.f43973j.clear();
        this.f43973j.add("编辑分组");
        this.f43973j.add("编辑活动");
        C7376o c7376o = new C7376o(this);
        c7376o.m27417e(this, this.f43973j);
        if (this.f43970g == 0) {
            c7376o.m27420h("编辑分组");
        } else {
            c7376o.m27420h("编辑活动");
        }
        c7376o.m27422j(this.f43964a, 49);
        c7376o.m27421i(new C12835b(c7376o));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f43970g != 1) {
            super.onBackPressed();
            return;
        }
        MissionEditFragment missionEditFragment = this.f43968e;
        if (missionEditFragment.f44233r) {
            missionEditFragment.m49860K9();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: e5 */
    public void m49645e5(int editMode) {
        Bundle extras = getIntent().getExtras();
        extras.putInt("editMode", editMode);
        extras.putInt("position", this.f43971h);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        int i11 = this.f43970g;
        if (i11 != 0 && i11 != 3) {
            MissionEditFragment missionEditFragment = new MissionEditFragment();
            this.f43968e = missionEditFragment;
            missionEditFragment.setArguments(extras);
            supportFragmentManager.beginTransaction().replace(C8207R.id.fl_container, this.f43968e).commitAllowingStateLoss();
            return;
        }
        MissionGroupFragment missionGroupFragment = new MissionGroupFragment();
        this.f43969f = missionGroupFragment;
        missionGroupFragment.setArguments(extras);
        supportFragmentManager.beginTransaction().replace(C8207R.id.fl_container, this.f43969f).commitAllowingStateLoss();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_edit_mission);
        Bundle extras = getIntent().getExtras();
        this.f43970g = extras.getInt("editMode");
        this.f43971h = extras.getInt("position");
        m49645e5(this.f43970g);
        initView();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C12265d.m47318b().m47319a();
        super.onDestroy();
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

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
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
