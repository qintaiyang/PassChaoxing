package com.chaoxing.mobile.fanya.p229ui;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import com.chaoxing.fanya.aphone.p212ui.course.C7376o;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.persistence.C11563d;
import com.chaoxing.mobile.fanya.C12264c;
import com.chaoxing.mobile.fanya.ClassTaskItem;
import com.chaoxing.mobile.fanya.TaskGroup;
import com.chaoxing.mobile.fanya.TaskGroupResponse;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class EditTaskActivity extends BaseActivity {

    /* renamed from: l */
    public static final String f43977l = "编辑分组";

    /* renamed from: m */
    public static final String f43978m = "编辑活动";

    /* renamed from: a */
    public TextView f43979a;

    /* renamed from: b */
    public Button f43980b;

    /* renamed from: c */
    public Button f43981c;

    /* renamed from: d */
    public Button f43982d;

    /* renamed from: e */
    public ViewFlipper f43983e;

    /* renamed from: f */
    public TaskEditFragment f43984f;

    /* renamed from: g */
    public TaskGroupFragment f43985g;

    /* renamed from: i */
    public int f43987i;

    /* renamed from: h */
    public int f43986h = 1;

    /* renamed from: j */
    public View.OnClickListener f43988j = new ViewOnClickListenerC12837b();

    /* renamed from: k */
    public List<String> f43989k = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.EditTaskActivity$a */
    public class C12836a implements Observer<C32518b<TaskGroupResponse>> {
        public C12836a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TaskGroupResponse> apiResponse) {
            if (apiResponse.m132376g()) {
                TaskGroupResponse taskGroupResponse = apiResponse.f125855c;
                if (taskGroupResponse != null && taskGroupResponse.getResult() == 1) {
                    if (apiResponse.f125855c.getData() != null && apiResponse.f125855c.getData() != null) {
                        List<TaskGroup> data = apiResponse.f125855c.getData();
                        ArrayList arrayList = new ArrayList();
                        for (TaskGroup taskGroup : data) {
                            ClassTaskItem classTaskItem = new ClassTaskItem();
                            classTaskItem.setGroups(data);
                            classTaskItem.setItemType(ClassTaskItem.ITEM_TYPE_TASK_GROUP);
                            classTaskItem.setTaskGroup(taskGroup);
                            arrayList.add(classTaskItem);
                        }
                        C12264c.m47294i(EditTaskActivity.this).m47304k().put(C12264c.f42137n, arrayList);
                        EditTaskActivity.this.m49663f5();
                        return;
                    }
                    return;
                }
                EditTaskActivity.this.m49663f5();
                return;
            }
            if (apiResponse.m132373d()) {
                EditTaskActivity.this.m49663f5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.EditTaskActivity$b */
    public class ViewOnClickListenerC12837b implements View.OnClickListener {
        public ViewOnClickListenerC12837b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            int id2 = view.getId();
            if (id2 == C8207R.id.btnLeft) {
                EditTaskActivity.this.onBackPressed();
            } else if (id2 == C8207R.id.btnLeft2) {
                if (EditTaskActivity.this.f43987i == 39171) {
                    EditTaskActivity.this.m49658h5();
                }
            } else if (id2 == C8207R.id.btnRight) {
                if (EditTaskActivity.this.f43987i == 39170) {
                    EditTaskActivity.this.f43985g.m50226P9();
                } else if (EditTaskActivity.this.f43987i == 39171) {
                    EditTaskActivity.this.m49662e5();
                } else {
                    EditTaskActivity.this.m49662e5();
                }
            } else if (id2 == C8207R.id.tvTitle) {
                EditTaskActivity.this.m49659l5(true);
                EditTaskActivity.this.f43979a.setEnabled(true);
                EditTaskActivity.this.f43979a.setClickable(true);
                EditTaskActivity.this.m49661s5();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.EditTaskActivity$c */
    public class C12838c implements C7376o.e {

        /* renamed from: a */
        public final /* synthetic */ C7376o f43992a;

        public C12838c(final C7376o val$pwMenu) {
            this.f43992a = val$pwMenu;
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.C7376o.e
        /* renamed from: a */
        public void mo27103a(int position, String item) {
            this.f43992a.m27419g();
            EditTaskActivity.this.m49657g5(item);
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.C7376o.e
        public void onDismiss() {
            EditTaskActivity.this.m49659l5(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l5 */
    public void m49659l5(boolean click) {
        if (click) {
            this.f43979a.setCompoundDrawablePadding(5);
            this.f43979a.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_up, 0);
        } else {
            this.f43979a.setCompoundDrawablePadding(5);
            this.f43979a.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_down, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g5 */
    public void m49657g5(String menu) {
        if (C26117w.m106852d("编辑分组", menu)) {
            this.f43987i = C12264c.f42135l;
        } else {
            this.f43987i = C12264c.f42136m;
        }
        m49660n5();
        m49659l5(false);
        m49666q5();
        m49664i5();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h5 */
    public void m49658h5() {
        this.f43984f.m50190O9();
        m49664i5();
    }

    private void initView() {
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        this.f43979a = textView;
        textView.setOnClickListener(this.f43988j);
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f43980b = button;
        button.setOnClickListener(this.f43988j);
        Button button2 = (Button) findViewById(C8207R.id.btnLeft2);
        this.f43981c = button2;
        button2.setOnClickListener(this.f43988j);
        Button button3 = (Button) findViewById(C8207R.id.btnRight);
        this.f43982d = button3;
        button3.setOnClickListener(this.f43988j);
        this.f43983e = (ViewFlipper) findViewById(C8207R.id.vf_task);
        if (this.f43987i != 39169) {
            m49659l5(false);
            this.f43979a.setEnabled(true);
            this.f43979a.setClickable(true);
        } else {
            this.f43979a.setEnabled(false);
            this.f43979a.setClickable(false);
        }
        m49660n5();
    }

    /* renamed from: n5 */
    private void m49660n5() {
        int i11 = this.f43987i;
        if (i11 == 39170) {
            this.f43979a.setText("编辑分组");
        } else if (i11 == 39171) {
            this.f43979a.setText("编辑活动");
        } else {
            this.f43979a.setText(getString(C8207R.string.sub_moveToFolder));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s5 */
    public void m49661s5() {
        this.f43989k.clear();
        this.f43989k.add("编辑分组");
        this.f43989k.add("编辑活动");
        C7376o c7376o = new C7376o(this);
        c7376o.m27417e(this, this.f43989k);
        if (this.f43987i == 39170) {
            c7376o.m27420h("编辑分组");
        } else {
            c7376o.m27420h("编辑活动");
        }
        c7376o.m27422j(this.f43979a, 49);
        c7376o.m27421i(new C12838c(c7376o));
    }

    /* renamed from: e5 */
    public void m49662e5() {
        TaskGroupFragment taskGroupFragment = this.f43985g;
        if (taskGroupFragment != null) {
            taskGroupFragment.m50216D9();
        }
    }

    /* renamed from: f5 */
    public void m49663f5() {
        Bundle bundle = new Bundle();
        bundle.putInt("editMode", this.f43987i);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        TaskGroupFragment taskGroupFragment = new TaskGroupFragment();
        this.f43985g = taskGroupFragment;
        taskGroupFragment.setArguments(bundle);
        supportFragmentManager.beginTransaction().replace(C8207R.id.fl_task_group, this.f43985g).commitAllowingStateLoss();
        TaskEditFragment taskEditFragment = new TaskEditFragment();
        this.f43984f = taskEditFragment;
        taskEditFragment.setArguments(bundle);
        supportFragmentManager.beginTransaction().replace(C8207R.id.fl_task, this.f43984f).commitAllowingStateLoss();
        m49666q5();
        m49664i5();
    }

    /* renamed from: i5 */
    public void m49664i5() {
        int i11 = this.f43987i;
        if (i11 == 39170) {
            this.f43981c.setVisibility(8);
            if (!this.f43985g.f44677r) {
                this.f43982d.setVisibility(8);
                return;
            }
            this.f43982d.setVisibility(0);
            this.f43982d.setTextColor(Color.parseColor(WheelView.f45509w));
            this.f43982d.setText("完成");
            return;
        }
        if (i11 != 39171) {
            this.f43982d.setVisibility(0);
            this.f43982d.setText("新建分组");
            this.f43982d.setTextColor(Color.parseColor(WheelView.f45509w));
        } else if (this.f43984f != null) {
            this.f43982d.setVisibility(0);
            this.f43982d.setText("新建分组");
            this.f43981c.setTextColor(Color.parseColor(WheelView.f45509w));
            this.f43982d.setTextColor(Color.parseColor(WheelView.f45509w));
            if (this.f43984f.m50189L9()) {
                this.f43981c.setVisibility(0);
                this.f43981c.setText(getString(C25727R.string.public_cancel_select_all));
            } else {
                this.f43981c.setVisibility(0);
                this.f43981c.setText(getString(C25727R.string.public_select_all));
            }
        }
    }

    /* renamed from: j5 */
    public void m49665j5(boolean click) {
        if (click) {
            this.f43981c.setTextColor(Color.parseColor(WheelView.f45509w));
            this.f43981c.setClickable(true);
        } else {
            this.f43981c.setTextColor(Color.parseColor("#999999"));
            this.f43981c.setClickable(false);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f43987i != 39171) {
            super.onBackPressed();
            return;
        }
        TaskEditFragment taskEditFragment = this.f43984f;
        if (taskEditFragment.f44641m) {
            taskEditFragment.m50191P9();
        } else {
            super.onBackPressed();
        }
    }

    /* renamed from: q5 */
    public final void m49666q5() {
        int i11 = this.f43987i;
        if (i11 == 39170 || i11 == 39169) {
            this.f43983e.setDisplayedChild(1);
            this.f43986h = 1;
            this.f43985g.m50222L9();
        } else {
            this.f43983e.setDisplayedChild(0);
            this.f43984f.m50188G9();
            this.f43986h = 0;
        }
    }

    private void initData() {
        String str;
        if (C12264c.m47294i(this).m47301g() == null) {
            str = "";
        } else {
            str = C12264c.m47294i(this).m47301g().f23564id;
        }
        if (C33960f.m137129e(str)) {
            finish();
        } else {
            C11563d.m44343l().m44360s(str).observe(this, new C12836a());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        TaskGroupFragment taskGroupFragment;
        super.onActivityResult(requestCode, resultCode, data);
        int i11 = this.f43986h;
        if (i11 == 0) {
            TaskEditFragment taskEditFragment = this.f43984f;
            if (taskEditFragment != null) {
                taskEditFragment.m50188G9();
                return;
            }
            return;
        }
        if (i11 == 1 && (taskGroupFragment = this.f43985g) != null) {
            taskGroupFragment.m50222L9();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_edit_task);
        this.f43987i = getIntent().getIntExtra("editMode", C12264c.f42135l);
        initView();
        initData();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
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
