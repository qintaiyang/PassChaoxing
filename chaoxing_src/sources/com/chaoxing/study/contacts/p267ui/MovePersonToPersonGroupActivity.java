package com.chaoxing.study.contacts.p267ui;

import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.common.NoDataTipView;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.PersonGroup;
import com.chaoxing.study.contacts.widget.C24543o;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MovePersonToPersonGroupActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: a */
    public Button f92126a;

    /* renamed from: b */
    public Button f92127b;

    /* renamed from: c */
    public TextView f92128c;

    /* renamed from: d */
    public CheckBox f92129d;

    /* renamed from: e */
    public ListView f92130e;

    /* renamed from: f */
    public C24499z f92131f;

    /* renamed from: g */
    public View f92132g;

    /* renamed from: h */
    public View f92133h;

    /* renamed from: i */
    public NoDataTipView f92134i;

    /* renamed from: j */
    public TextView f92135j;

    /* renamed from: k */
    public Context f92136k;

    /* renamed from: l */
    public C24207u f92137l;

    /* renamed from: m */
    public List<PersonGroup> f92138m = new ArrayList();

    /* renamed from: n */
    public ArrayList<ContactPersonInfo> f92139n = new ArrayList<>();

    /* renamed from: o */
    public PersonGroup f92140o = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.MovePersonToPersonGroupActivity$a */
    public class C24353a implements AdapterView.OnItemClickListener {
        public C24353a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            PersonGroup personGroup = (PersonGroup) MovePersonToPersonGroupActivity.this.f92131f.getItem(position);
            if (personGroup != null) {
                if (MovePersonToPersonGroupActivity.this.f92140o != null) {
                    if (MovePersonToPersonGroupActivity.this.f92140o.getId() != personGroup.getId()) {
                        MovePersonToPersonGroupActivity.this.m99544f5(personGroup);
                    } else {
                        NBSActionInstrumentation.onItemClickExit();
                        return;
                    }
                } else {
                    MovePersonToPersonGroupActivity movePersonToPersonGroupActivity = MovePersonToPersonGroupActivity.this;
                    movePersonToPersonGroupActivity.m99543e5(movePersonToPersonGroupActivity.f92139n, personGroup);
                }
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.MovePersonToPersonGroupActivity$b */
    public class C24354b implements InterfaceC26057a {
        public C24354b() {
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            MovePersonToPersonGroupActivity.this.f92132g.setVisibility(8);
            if (obj == null) {
                return;
            }
            TDataList tDataList = (TDataList) obj;
            if (tDataList.getResult() == 1) {
                MovePersonToPersonGroupActivity.this.setResult(-1);
                MovePersonToPersonGroupActivity.this.finish();
                return;
            }
            String errorMsg = tDataList.getErrorMsg();
            if (C26117w.m106865q(errorMsg)) {
                errorMsg = tDataList.getErrorMsg();
            }
            if (C26117w.m106865q(errorMsg)) {
                errorMsg = "抱歉，添加个人失败~~(>_<)~~，请稍后再试";
            }
            C6518a.m23606k(MovePersonToPersonGroupActivity.this, errorMsg).m23623s();
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            MovePersonToPersonGroupActivity.this.f92132g.setVisibility(0);
            MovePersonToPersonGroupActivity.this.f92135j.setText("正在添加到分组，请稍等...");
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.MovePersonToPersonGroupActivity$c */
    public class C24355c implements InterfaceC26057a {
        public C24355c() {
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            MovePersonToPersonGroupActivity.this.f92132g.setVisibility(8);
            if (obj == null) {
                return;
            }
            TData tData = (TData) obj;
            if (tData.getResult() == 1) {
                MovePersonToPersonGroupActivity.this.setResult(-1);
                MovePersonToPersonGroupActivity.this.finish();
            } else {
                String errorMsg = tData.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "抱歉，移动到分组失败~~(>_<)~~，请稍后再试";
                }
                C6518a.m23606k(MovePersonToPersonGroupActivity.this, errorMsg).m23623s();
            }
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            MovePersonToPersonGroupActivity.this.f92132g.setVisibility(0);
            MovePersonToPersonGroupActivity.this.f92135j.setText("正在移动到分组，请稍等...");
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.MovePersonToPersonGroupActivity$d */
    public class C24356d implements C24543o.c {
        public C24356d() {
        }

        @Override // com.chaoxing.study.contacts.widget.C24543o.c
        /* renamed from: a */
        public void mo99547a() {
            MovePersonToPersonGroupActivity.this.m99545g5();
        }

        @Override // com.chaoxing.study.contacts.widget.C24543o.c
        /* renamed from: b */
        public void mo99548b() {
        }

        @Override // com.chaoxing.study.contacts.widget.C24543o.c
        /* renamed from: c */
        public void mo99549c() {
        }

        @Override // com.chaoxing.study.contacts.widget.C24543o.c
        /* renamed from: d */
        public void mo99550d() {
        }

        @Override // com.chaoxing.study.contacts.widget.C24543o.c
        /* renamed from: e */
        public void mo99551e() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.MovePersonToPersonGroupActivity$e */
    public class C24357e implements InterfaceC26057a {
        public C24357e() {
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            MovePersonToPersonGroupActivity.this.f92132g.setVisibility(8);
            if (obj == null) {
                return;
            }
            TData tData = (TData) obj;
            if (tData.getResult() != 1) {
                String errorMsg = tData.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "抱歉，创建分组失败~~(>_<)~~，请稍后再试";
                }
                C6518a.m23606k(MovePersonToPersonGroupActivity.this.f92136k, errorMsg).m23623s();
                return;
            }
            PersonGroup personGroup = (PersonGroup) tData.getData();
            if (personGroup != null) {
                MovePersonToPersonGroupActivity.this.f92138m.add(personGroup);
                MovePersonToPersonGroupActivity.this.f92131f.notifyDataSetChanged();
            }
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            MovePersonToPersonGroupActivity.this.f92132g.setVisibility(0);
            MovePersonToPersonGroupActivity.this.f92135j.setText("正在创建分组，请稍等...");
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
        }
    }

    private void initView() {
        Button button = (Button) findViewById(C24133R.id.btnLeft);
        this.f92126a = button;
        button.setVisibility(0);
        this.f92126a.setOnClickListener(this);
        this.f92129d = (CheckBox) findViewById(C24133R.id.btnAllSel);
        Button button2 = (Button) findViewById(C24133R.id.btnRight);
        this.f92127b = button2;
        button2.setVisibility(0);
        this.f92127b.setCompoundDrawablesWithIntrinsicBounds(C25727R.drawable.home_menu_left, 0, 0, 0);
        this.f92127b.setOnClickListener(this);
        this.f92128c = (TextView) findViewById(C24133R.id.tvTitle);
        this.f92130e = (ListView) findViewById(C24133R.id.lv_myfriends);
        this.f92132g = findViewById(C24133R.id.pbWait);
        this.f92134i = (NoDataTipView) findViewById(C24133R.id.vg_no_list_tip);
        this.f92135j = (TextView) findViewById(C25727R.id.tvLoading);
        this.f92128c.setText(getString(C25727R.string.pcenter_message_my_Persongroup));
        this.f92132g.setVisibility(8);
        this.f92133h = findViewById(C24133R.id.viewTitleBar);
        C24499z c24499z = new C24499z(this.f92138m, this);
        this.f92131f = c24499z;
        c24499z.m100172f(this.f92140o);
        this.f92130e.setAdapter((ListAdapter) this.f92131f);
        this.f92130e.setOnItemClickListener(new C24353a());
    }

    /* renamed from: e5 */
    public final void m99543e5(List<ContactPersonInfo> list, PersonGroup group) {
        this.f92137l.m98841x("", group.getId() + "", list, new C24354b());
    }

    /* renamed from: f5 */
    public final void m99544f5(PersonGroup group) {
        this.f92137l.m98772C(this.f92140o.getId() + "", group.getId() + "", this.f92139n, new C24355c());
    }

    /* renamed from: g5 */
    public final void m99545g5() {
        this.f92137l.m98779F0(this, new C24357e());
    }

    /* renamed from: h5 */
    public final void m99546h5(View v11, String[] items) {
        C24543o c24543o = new C24543o();
        c24543o.m100368d(new C24356d());
        PopupWindow popupWindowM100367c = c24543o.m100367c(this, items);
        popupWindowM100367c.showAtLocation(v11, 53, (int) C6514d.m23592a(this, 8.0f), (int) C6514d.m23592a(this, 64.0f));
        C6778g.m24682d().m24684b(popupWindowM100367c);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f92127b) {
            m99546h5(this.f92127b, new String[]{getString(C24133R.string.myfriend_createGroup)});
        } else if (v11 == this.f92126a) {
            setResult(0);
            onBackPressed();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        this.f92137l = C24207u.m98746M(this);
        this.f92138m.addAll(C24207u.m98747O());
        setContentView(C24133R.layout.activity_move_friend_to_group);
        this.f92139n = getIntent().getParcelableArrayListExtra("list_person");
        PersonGroup personGroup = (PersonGroup) getIntent().getParcelableExtra("personGroup");
        if (personGroup != null) {
            this.f92140o = this.f92137l.m98803T(personGroup.getId() + "");
        }
        initView();
        this.f92136k = this;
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
