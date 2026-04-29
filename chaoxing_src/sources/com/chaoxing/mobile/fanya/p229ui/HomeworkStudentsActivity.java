package com.chaoxing.mobile.fanya.p229ui;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class HomeworkStudentsActivity extends BaseActivity {

    /* renamed from: a */
    public RadioGroup f44087a;

    /* renamed from: b */
    public RadioButton f44088b;

    /* renamed from: c */
    public RadioButton f44089c;

    /* renamed from: d */
    public ViewPager f44090d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.HomeworkStudentsActivity$a */
    public class C12869a implements ViewPager.OnPageChangeListener {
        public C12869a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int position) {
            if (position == 0) {
                HomeworkStudentsActivity.this.f44087a.check(HomeworkStudentsActivity.this.f44088b.getId());
            } else {
                HomeworkStudentsActivity.this.f44087a.check(HomeworkStudentsActivity.this.f44089c.getId());
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int state) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.HomeworkStudentsActivity$b */
    public class ViewOnClickListenerC12870b implements View.OnClickListener {
        public ViewOnClickListenerC12870b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws Resources.NotFoundException {
            NBSActionInstrumentation.onClickEventEnter(v11);
            HomeworkStudentsActivity.this.f44090d.setCurrentItem(0);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.HomeworkStudentsActivity$c */
    public class ViewOnClickListenerC12871c implements View.OnClickListener {
        public ViewOnClickListenerC12871c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws Resources.NotFoundException {
            NBSActionInstrumentation.onClickEventEnter(v11);
            HomeworkStudentsActivity.this.f44090d.setCurrentItem(1);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.HomeworkStudentsActivity$d */
    public class ViewOnClickListenerC12872d implements View.OnClickListener {
        public ViewOnClickListenerC12872d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            HomeworkStudentsActivity.this.finish();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.HomeworkStudentsActivity$e */
    public class C12873e extends FragmentStatePagerAdapter {
        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return 2;
        }

        public C12873e(FragmentManager fm2) {
            super(fm2);
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        public Fragment getItem(int position) {
            if (position == 0) {
                HomeworkStudentsFragment homeworkStudentsFragment = new HomeworkStudentsFragment();
                Bundle bundle = new Bundle();
                bundle.putInt("students", HomeworkStudentsActivity.this.getIntent().getIntExtra("students", 0));
                bundle.putString("courseid", HomeworkStudentsActivity.this.getIntent().getStringExtra("courseid"));
                bundle.putString("clazzid", HomeworkStudentsActivity.this.getIntent().getStringExtra("clazzid"));
                bundle.putString("knowledgeid", HomeworkStudentsActivity.this.getIntent().getStringExtra("knowledgeid"));
                bundle.putString("jobid", HomeworkStudentsActivity.this.getIntent().getStringExtra("jobid"));
                bundle.putBoolean("finished", true);
                homeworkStudentsFragment.setArguments(bundle);
                return homeworkStudentsFragment;
            }
            HomeworkStudentsFragment homeworkStudentsFragment2 = new HomeworkStudentsFragment();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("students", HomeworkStudentsActivity.this.getIntent().getIntExtra("students", 0));
            bundle2.putString("courseid", HomeworkStudentsActivity.this.getIntent().getStringExtra("courseid"));
            bundle2.putString("clazzid", HomeworkStudentsActivity.this.getIntent().getStringExtra("clazzid"));
            bundle2.putString("knowledgeid", HomeworkStudentsActivity.this.getIntent().getStringExtra("knowledgeid"));
            bundle2.putString("jobid", HomeworkStudentsActivity.this.getIntent().getStringExtra("jobid"));
            bundle2.putBoolean("finished", false);
            homeworkStudentsFragment2.setArguments(bundle2);
            return homeworkStudentsFragment2;
        }
    }

    /* renamed from: a5 */
    private void m49736a5() throws Resources.NotFoundException {
        this.f44087a = (RadioGroup) findViewById(C8207R.id.rg_head);
        this.f44088b = (RadioButton) findViewById(C8207R.id.rb_notice_tab_left);
        this.f44089c = (RadioButton) findViewById(C8207R.id.rb_notice_tab_right);
        ViewPager viewPager = (ViewPager) findViewById(C8207R.id.viewpager);
        this.f44090d = viewPager;
        viewPager.setAdapter(new C12873e(getSupportFragmentManager()));
        this.f44090d.setOnPageChangeListener(new C12869a());
        this.f44088b.setOnClickListener(new ViewOnClickListenerC12870b());
        this.f44089c.setOnClickListener(new ViewOnClickListenerC12871c());
        findViewById(C8207R.id.btnLeft).setOnClickListener(new ViewOnClickListenerC12872d());
    }

    /* renamed from: b5 */
    public void m49737b5(int count) {
        this.f44088b.setText("已完成（" + count + "）");
    }

    /* renamed from: c5 */
    public void m49738c5(int count) {
        this.f44089c.setText("未完成（" + count + "）");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws Resources.NotFoundException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_homework_students);
        m49736a5();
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
