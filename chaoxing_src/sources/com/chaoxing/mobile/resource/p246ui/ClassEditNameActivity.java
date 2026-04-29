package com.chaoxing.mobile.resource.p246ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.vivo.push.PushClientConstants;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ClassEditNameActivity extends BaseActivity {

    /* renamed from: i */
    public static final int f78338i = 65280;

    /* renamed from: a */
    public Clazz f78339a;

    /* renamed from: b */
    public Course f78340b;

    /* renamed from: c */
    public TextView f78341c;

    /* renamed from: d */
    public Button f78342d;

    /* renamed from: e */
    public Button f78343e;

    /* renamed from: f */
    public EditText f78344f;

    /* renamed from: g */
    public View f78345g;

    /* renamed from: h */
    public DataLoader.OnCompleteListener f78346h = new C21311a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.ClassEditNameActivity$a */
    public class C21311a implements DataLoader.OnCompleteListener {
        public C21311a() {
        }

        @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
        public void onCompleteInBackground(Context applicationContext, int loaderId, Result result) {
            DataParser.parseResultStatus(applicationContext, result);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.ClassEditNameActivity$b */
    public class ViewOnClickListenerC21312b implements View.OnClickListener {
        public ViewOnClickListenerC21312b() {
        }

        public /* synthetic */ ViewOnClickListenerC21312b(ClassEditNameActivity classEditNameActivity, C21311a c21311a) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.btnLeft) {
                ClassEditNameActivity.this.onBackPressed();
            } else if (id2 == C8207R.id.btnRight) {
                ClassEditNameActivity.this.m84126g5();
            } else if (id2 == C8207R.id.iv_delete) {
                ClassEditNameActivity.this.f78344f.setText("");
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.ClassEditNameActivity$c */
    public class C21313c implements LoaderManager.LoaderCallbacks<Result> {
        public C21313c() {
        }

        public /* synthetic */ C21313c(ClassEditNameActivity classEditNameActivity, C21311a c21311a) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(@NonNull Loader<Result> loader, Result data) {
            ClassEditNameActivity.this.getSupportLoaderManager().destroyLoader(loader.getId());
            if (data.getStatus() == 1) {
                Intent intent = new Intent();
                intent.putExtra(PushClientConstants.TAG_CLASS_NAME, ClassEditNameActivity.this.f78344f.getText().toString());
                ClassEditNameActivity.this.setResult(-1, intent);
                ClassEditNameActivity classEditNameActivity = ClassEditNameActivity.this;
                C26119y.m106911a0(classEditNameActivity, classEditNameActivity.f78344f);
                ClassEditNameActivity.this.finish();
            }
            C6518a.m23606k(ClassEditNameActivity.this, data.getMessage()).m23623s();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(ClassEditNameActivity.this, args);
            dataLoader.setOnCompleteListener(ClassEditNameActivity.this.f78346h);
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(@NonNull Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.ClassEditNameActivity$d */
    public class C21314d implements TextWatcher {
        public C21314d() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            ClassEditNameActivity.this.m84125f5();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* renamed from: a5 */
    private void m84121a5() {
        C21311a c21311a = null;
        this.f78342d.setOnClickListener(new ViewOnClickListenerC21312b(this, c21311a));
        this.f78343e.setOnClickListener(new ViewOnClickListenerC21312b(this, c21311a));
        this.f78345g.setOnClickListener(new ViewOnClickListenerC21312b(this, c21311a));
        this.f78344f.addTextChangedListener(new C21314d());
    }

    /* renamed from: c5 */
    private void m84123c5() {
        this.f78341c = (TextView) findViewById(C8207R.id.tvTitle);
        this.f78342d = (Button) findViewById(C8207R.id.btnLeft);
        this.f78343e = (Button) findViewById(C8207R.id.btnRight);
        this.f78341c.setText(C8207R.string.course_edit_class_name);
        EditText editText = (EditText) findViewById(C8207R.id.tvClassName);
        this.f78344f = editText;
        editText.requestFocus();
        this.f78344f.setText(this.f78339a.name);
        if (!C26117w.m106867s(this.f78339a.name)) {
            this.f78344f.setSelection(this.f78339a.name.length());
        }
        this.f78345g = findViewById(C8207R.id.iv_delete);
        C26119y.m106951u0(this, this.f78344f);
        m84125f5();
    }

    /* renamed from: e5 */
    public static void m84124e5(Activity activity, Bundle data, int requestCode) {
        Intent intent = new Intent(activity, (Class<?>) ClassEditNameActivity.class);
        intent.putExtras(data);
        activity.startActivityForResult(intent, requestCode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f5 */
    public void m84125f5() {
        this.f78343e.setText(C8207R.string.oprate_ok);
        if (C26117w.m106852d(this.f78344f.getText().toString().trim(), this.f78339a.name) || TextUtils.isEmpty(this.f78344f.getText().toString())) {
            this.f78343e.setTextColor(Color.parseColor("#999999"));
            this.f78343e.setClickable(false);
        } else {
            this.f78343e.setTextColor(Color.parseColor(WheelView.f45509w));
            this.f78343e.setClickable(true);
        }
        this.f78343e.setVisibility(0);
    }

    /* renamed from: b5 */
    private boolean m84122b5() {
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            return false;
        }
        this.f78339a = (Clazz) extras.getParcelable("class");
        Course course = (Course) extras.getParcelable("course");
        this.f78340b = course;
        if (this.f78339a == null || course == null) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g5 */
    public void m84126g5() {
        getSupportLoaderManager().destroyLoader(65280);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", String.format(C40492a.m164855x0(), this.f78340b.f23564id, this.f78339a.f23564id, this.f78344f.getText().toString(), 1));
        getSupportLoaderManager().initLoader(65280, bundle, new C21313c(this, null));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_class_edit_name);
        if (!m84122b5()) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
        } else {
            m84123c5();
            m84121a5();
            NBSAppInstrumentation.activityCreateEndIns();
        }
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
