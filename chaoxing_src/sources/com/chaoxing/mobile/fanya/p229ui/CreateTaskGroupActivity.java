package com.chaoxing.mobile.fanya.p229ui;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.persistence.C11563d;
import com.chaoxing.mobile.fanya.C12264c;
import com.chaoxing.mobile.fanya.ClassTaskItem;
import com.chaoxing.mobile.fanya.TaskGroup;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CreateTaskGroupActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: a */
    public EditText f43900a;

    /* renamed from: b */
    public ImageView f43901b;

    /* renamed from: c */
    public TextView f43902c;

    /* renamed from: d */
    public Button f43903d;

    /* renamed from: e */
    public Button f43904e;

    /* renamed from: f */
    public View f43905f;

    /* renamed from: g */
    public Course f43906g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CreateTaskGroupActivity$a */
    public class C12814a implements Observer<C32518b<Result>> {
        public C12814a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> response) {
            if (response.m132375f()) {
                CreateTaskGroupActivity.this.f43905f.setVisibility(0);
                return;
            }
            CreateTaskGroupActivity.this.f43905f.setVisibility(8);
            if (response.m132376g()) {
                CreateTaskGroupActivity.this.m49574b5(response.f125855c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CreateTaskGroupActivity$b */
    public class C12815b implements TextWatcher {
        public C12815b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            String string = s11.toString();
            if (string.length() > 16) {
                CreateTaskGroupActivity.this.f43900a.setText(string.substring(0, 16));
                CreateTaskGroupActivity.this.f43900a.setSelection(16);
                C6518a.m23606k(CreateTaskGroupActivity.this, "最多输入16个字哦").m23623s();
            }
            if (C26117w.m106865q(string)) {
                CreateTaskGroupActivity.this.f43901b.setVisibility(8);
            } else {
                CreateTaskGroupActivity.this.f43901b.setVisibility(0);
            }
            CreateTaskGroupActivity.this.m49572e5();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* renamed from: c5 */
    private void m49571c5() {
        ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e5 */
    public void m49572e5() {
        this.f43904e.setText(C8207R.string.oprate_ok);
        if (this.f43900a.getText().length() > 0) {
            this.f43904e.setTextColor(Color.parseColor(WheelView.f45509w));
            this.f43904e.setVisibility(0);
        } else {
            this.f43904e.setTextColor(Color.parseColor("#999999"));
            this.f43904e.setVisibility(0);
        }
    }

    /* renamed from: f5 */
    private void m49573f5() {
        C11563d.m44343l().m44345c(this.f43900a.getText().toString().trim(), this.f43906g.f23564id).observe(this, new C12814a());
    }

    private void initView() {
        EditText editText = (EditText) findViewById(C8207R.id.et_name);
        this.f43900a = editText;
        editText.requestFocus();
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f43903d = button;
        button.setOnClickListener(this);
        Button button2 = (Button) findViewById(C8207R.id.btnRight);
        this.f43904e = button2;
        button2.setOnClickListener(this);
        ImageView imageView = (ImageView) findViewById(C8207R.id.iv_delete);
        this.f43901b = imageView;
        imageView.setVisibility(8);
        this.f43901b.setOnClickListener(this);
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        this.f43902c = textView;
        textView.setText(getString(C8207R.string.message_new_group));
        this.f43905f = findViewById(C8207R.id.viewLoading);
        this.f43904e.setVisibility(0);
        this.f43904e.setText(C8207R.string.oprate_ok);
        this.f43904e.setTextColor(Color.parseColor("#999999"));
        this.f43900a.addTextChangedListener(new C12815b());
    }

    /* renamed from: b5 */
    public final void m49574b5(Result result) {
        if (result.getStatus() == 1) {
            Intent intent = new Intent();
            TaskGroup taskGroup = (TaskGroup) result.getData();
            C12264c c12264cM47294i = C12264c.m47294i(this);
            Map<Integer, List<ClassTaskItem>> mapM47304k = c12264cM47294i.m47304k();
            Integer num = C12264c.f42137n;
            List<ClassTaskItem> list = mapM47304k.get(num);
            Integer num2 = C12264c.f42138o;
            List<ClassTaskItem> list2 = mapM47304k.get(num2);
            c12264cM47294i.m47314u(false);
            ClassTaskItem classTaskItem = new ClassTaskItem();
            classTaskItem.setItemType(ClassTaskItem.ITEM_TYPE_TASK_GROUP);
            classTaskItem.setTaskGroup(taskGroup);
            list.add(classTaskItem);
            list2.add(classTaskItem);
            mapM47304k.remove(num);
            mapM47304k.remove(num2);
            mapM47304k.put(num, list);
            mapM47304k.put(num2, list2);
            c12264cM47294i.m47315v(mapM47304k);
            setResult(-1, intent);
            finish();
            return;
        }
        C6518a.m23606k(this, result.getMessage()).m23623s();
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
            finish();
        } else if (id2 == C8207R.id.btnRight) {
            m49573f5();
            m49571c5();
        } else if (id2 == C8207R.id.iv_delete) {
            this.f43900a.setText("");
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_create_misson_group);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f43906g = (Course) extras.getParcelable("course");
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
