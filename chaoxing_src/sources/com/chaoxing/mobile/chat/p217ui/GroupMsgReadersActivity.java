package com.chaoxing.mobile.chat.p217ui;

import af.C0139f;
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
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.bean.MsgReadUsers;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.util.C10008c0;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class GroupMsgReadersActivity extends BaseActivity {

    /* renamed from: a */
    public RadioGroup f32251a;

    /* renamed from: b */
    public RadioButton f32252b;

    /* renamed from: c */
    public RadioButton f32253c;

    /* renamed from: d */
    public ViewPager f32254d;

    /* renamed from: e */
    public String f32255e;

    /* renamed from: f */
    public C0139f f32256f;

    /* renamed from: g */
    public GroupMsgUnReadersFragment f32257g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.GroupMsgReadersActivity$a */
    public class ViewOnClickListenerC9662a implements View.OnClickListener {
        public ViewOnClickListenerC9662a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws Resources.NotFoundException {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupMsgReadersActivity.this.f32254d.setCurrentItem(0, false);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.GroupMsgReadersActivity$b */
    public class ViewOnClickListenerC9663b implements View.OnClickListener {
        public ViewOnClickListenerC9663b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws Resources.NotFoundException {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupMsgReadersActivity.this.f32254d.setCurrentItem(1, false);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.GroupMsgReadersActivity$c */
    public class C9664c implements ViewPager.OnPageChangeListener {
        public C9664c() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int position) {
            if (position == 0) {
                GroupMsgReadersActivity.this.f32251a.check(GroupMsgReadersActivity.this.f32252b.getId());
            } else {
                GroupMsgReadersActivity.this.f32251a.check(GroupMsgReadersActivity.this.f32253c.getId());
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
    /* renamed from: com.chaoxing.mobile.chat.ui.GroupMsgReadersActivity$d */
    public class ViewOnClickListenerC9665d implements View.OnClickListener {
        public ViewOnClickListenerC9665d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupMsgReadersActivity.this.finish();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.GroupMsgReadersActivity$e */
    public class C9666e extends FragmentStatePagerAdapter {
        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return 2;
        }

        public C9666e(FragmentManager fm2) {
            super(fm2);
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        public Fragment getItem(int position) {
            if (position == 0) {
                GroupMsgReadersFragment groupMsgReadersFragment = new GroupMsgReadersFragment();
                Bundle extras = GroupMsgReadersActivity.this.getIntent().getExtras();
                extras.putBoolean("read", true);
                groupMsgReadersFragment.setArguments(extras);
                return groupMsgReadersFragment;
            }
            GroupMsgReadersActivity.this.f32257g = new GroupMsgUnReadersFragment();
            Bundle extras2 = GroupMsgReadersActivity.this.getIntent().getExtras();
            extras2.putBoolean("read", false);
            GroupMsgReadersActivity.this.f32257g.setArguments(extras2);
            return GroupMsgReadersActivity.this.f32257g;
        }
    }

    /* renamed from: c5 */
    private void m37199c5() throws Resources.NotFoundException {
        this.f32251a = (RadioGroup) findViewById(C8207R.id.rg_head);
        this.f32252b = (RadioButton) findViewById(C8207R.id.rb_tab_left);
        this.f32253c = (RadioButton) findViewById(C8207R.id.rb_tab_right);
        ViewPager viewPager = (ViewPager) findViewById(C8207R.id.viewpager);
        this.f32254d = viewPager;
        viewPager.setAdapter(new C9666e(getSupportFragmentManager()));
        this.f32252b.setOnClickListener(new ViewOnClickListenerC9662a());
        this.f32253c.setOnClickListener(new ViewOnClickListenerC9663b());
        this.f32254d.addOnPageChangeListener(new C9664c());
        findViewById(C8207R.id.btnLeft).setOnClickListener(new ViewOnClickListenerC9665d());
    }

    /* renamed from: e5 */
    public void m37200e5(int count) {
        this.f32252b.setText("已读(" + count + ")");
    }

    /* renamed from: f5 */
    public void m37201f5(int count) {
        this.f32253c.setText("未读(" + count + ")");
        GroupMsgUnReadersFragment groupMsgUnReadersFragment = this.f32257g;
        if (groupMsgUnReadersFragment != null) {
            groupMsgUnReadersFragment.m37244m9(count > 0 ? 0 : 8);
        }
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
        setContentView(C8207R.layout.activity_group_msg_readers);
        m37199c5();
        String stringExtra = getIntent().getStringExtra("groupId");
        this.f32255e = getIntent().getStringExtra(RemoteMessageConst.MSGID);
        MsgReadUsers msgReadUsersM38188k = C10008c0.m38184i().m38188k(this.f32255e);
        C0139f c0139fM33295m0 = C8717g0.m33295m0(stringExtra);
        this.f32256f = c0139fM33295m0;
        if (c0139fM33295m0 != null && (c0139fM33295m0.m696h() <= 1 || !this.f32256f.m689a().isEmpty() || !this.f32256f.m697i().isEmpty())) {
            int readUserCount = msgReadUsersM38188k.getReadUserCount();
            int size = msgReadUsersM38188k.size() - readUserCount;
            this.f32253c.setText("未读(" + size + ")");
            this.f32252b.setText("已读(" + readUserCount + ")");
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        C6518a.m23606k(this, getString(C8207R.string.fail_to_get_group_chat_info)).m23623s();
        finish();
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
