package com.chaoxing.fanya.aphone.p212ui.course;

import android.app.LoaderManager;
import android.content.Context;
import android.content.Intent;
import android.content.Loader;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.reminder.C23932R;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DataLoader;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import org.json.JSONObject;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class TeacherDataFolderActivity extends BaseActivity implements TextWatcher, View.OnClickListener {

    /* renamed from: u */
    public static final String f23197u = "TeacherDataFolderActivity";

    /* renamed from: v */
    public static final int f23198v = 1;

    /* renamed from: w */
    public static final int f23199w = 2;

    /* renamed from: a */
    public Button f23200a;

    /* renamed from: b */
    public Button f23201b;

    /* renamed from: c */
    public TextView f23202c;

    /* renamed from: d */
    public EditText f23203d;

    /* renamed from: e */
    public ImageView f23204e;

    /* renamed from: f */
    public RadioGroup f23205f;

    /* renamed from: g */
    public RelativeLayout f23206g;

    /* renamed from: h */
    public RelativeLayout f23207h;

    /* renamed from: i */
    public RelativeLayout f23208i;

    /* renamed from: j */
    public View f23209j;

    /* renamed from: k */
    public String f23210k;

    /* renamed from: l */
    public boolean f23211l;

    /* renamed from: m */
    public String f23212m;

    /* renamed from: n */
    public String f23213n;

    /* renamed from: o */
    public String f23214o;

    /* renamed from: p */
    public String f23215p;

    /* renamed from: q */
    public Resource f23216q;

    /* renamed from: r */
    public boolean f23217r;

    /* renamed from: s */
    public String f23218s;

    /* renamed from: t */
    public DataLoader.OnCompleteListener f23219t = new C7309a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherDataFolderActivity$a */
    public class C7309a implements DataLoader.OnCompleteListener {
        public C7309a() {
        }

        @Override // com.fanzhou.loader.DataLoader.OnCompleteListener
        public void onCompleteInBackground(int loaderId, Result result) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherDataFolderActivity$b */
    public class C7310b implements LoaderManager.LoaderCallbacks<Result> {
        public C7310b() {
        }

        public /* synthetic */ C7310b(TeacherDataFolderActivity teacherDataFolderActivity, C7309a c7309a) {
            this();
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            TeacherDataFolderActivity.this.getLoaderManager().destroyLoader(loader.getId());
            TeacherDataFolderActivity.this.f23209j.setVisibility(8);
            if (C26117w.m106867s(data.getRawData())) {
                return;
            }
            try {
                if (loader.getId() == 1) {
                    TeacherDataFolderActivity.this.m27117f5(data.getRawData());
                } else if (loader.getId() == 2) {
                    TeacherDataFolderActivity.this.m27118g5(data.getRawData());
                }
            } catch (Exception e11) {
                C6335d.m22919d().mo22908e(TeacherDataFolderActivity.f23197u, (String) null, e11);
            }
            TeacherDataFolderActivity.this.m27113l5();
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(TeacherDataFolderActivity.this.m27116e5(), args);
            dataLoader.setOnCompleteListener(TeacherDataFolderActivity.this.f23219t);
            return dataLoader;
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l5 */
    public void m27113l5() {
        if (this.f23211l) {
            m27114n5();
            Intent intent = new Intent();
            intent.putExtra("name", this.f23210k);
            setResult(-1, intent);
            finish();
            return;
        }
        Intent intent2 = new Intent();
        intent2.putExtra("name", this.f23210k);
        intent2.putExtra("currentResource", this.f23216q);
        setResult(-1, intent2);
        finish();
    }

    /* renamed from: n5 */
    private void m27114n5() {
        LocalBroadcastManager.getInstance(this).sendBroadcast(new Intent("com.chaoxing.teachercourse.resource.change"));
    }

    /* renamed from: c5 */
    public void m27115c5() {
        this.f23209j.setVisibility(0);
        getLoaderManager().destroyLoader(1);
        String strM164662G2 = C40492a.m164662G2(this.f23212m, this.f23210k, this.f23215p, this.f23214o, this.f23218s);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM164662G2);
        getLoaderManager().initLoader(1, bundle, new C7310b(this, null));
    }

    /* renamed from: f5 */
    public final void m27117f5(String json) {
        try {
            if (new JSONObject(json).getInt("result") == 1) {
                C6518a.m23606k(m27116e5(), "创建成功").m23623s();
            } else {
                C6518a.m23606k(m27116e5(), "创建失败").m23623s();
            }
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f23197u, (String) null, e11);
        }
    }

    /* renamed from: g5 */
    public final void m27118g5(String json) {
        try {
            if (new JSONObject(json).getInt("result") == 1) {
                C6518a.m23606k(m27116e5(), "重命名成功").m23623s();
            } else {
                C6518a.m23606k(m27116e5(), "重命名失败").m23623s();
            }
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f23197u, (String) null, e11);
        }
    }

    /* renamed from: i5 */
    public final boolean m27119i5() {
        return !C26117w.m106867s(this.f23210k);
    }

    /* renamed from: j5 */
    public void m27120j5() {
        this.f23209j.setVisibility(0);
        getLoaderManager().destroyLoader(2);
        String strM164694O2 = C40492a.m164694O2(this.f23212m, this.f23213n, this.f23210k, this.f23218s, this.f23217r);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM164694O2);
        getLoaderManager().initLoader(2, bundle, new C7310b(this, null));
    }

    /* renamed from: q5 */
    public final void m27121q5() {
        this.f23205f.setVisibility(this.f23217r ? 0 : 8);
        if (C26117w.m106852d("-2", this.f23218s)) {
            this.f23205f.check(C8207R.id.rbPersonal);
        } else if (C26117w.m106852d("-1", this.f23218s)) {
            this.f23205f.check(C8207R.id.rbPrivate);
        } else {
            this.f23205f.check(C8207R.id.rbPublic);
        }
    }

    /* renamed from: h5 */
    private void m27112h5() {
        Intent intent = getIntent();
        this.f23212m = intent.getStringExtra("courseId");
        this.f23215p = intent.getStringExtra("courseName");
        this.f23214o = intent.getStringExtra("rootId");
        this.f23213n = intent.getStringExtra("dataId");
        this.f23216q = (Resource) intent.getParcelableExtra("currentResource");
        this.f23211l = intent.getBooleanExtra("isRename", this.f23211l);
        this.f23210k = intent.getStringExtra("name");
        boolean booleanExtra = intent.getBooleanExtra("isFolder", this.f23217r);
        this.f23217r = booleanExtra;
        if (booleanExtra) {
            String stringExtra = intent.getStringExtra("isOpen");
            this.f23218s = stringExtra;
            if (C26117w.m106865q(stringExtra)) {
                this.f23218s = "0";
            }
        }
        this.f23200a = (Button) findViewById(C8207R.id.btnLeft);
        this.f23201b = (Button) findViewById(C8207R.id.btnRight);
        this.f23202c = (TextView) findViewById(C8207R.id.tvTitle);
        this.f23203d = (EditText) findViewById(C8207R.id.editName);
        this.f23204e = (ImageView) findViewById(C8207R.id.iv_delete);
        this.f23205f = (RadioGroup) findViewById(C8207R.id.rgFolderType);
        this.f23206g = (RelativeLayout) findViewById(C8207R.id.rl_private);
        this.f23207h = (RelativeLayout) findViewById(C8207R.id.rl_public);
        this.f23208i = (RelativeLayout) findViewById(C8207R.id.rl_personal);
        View viewFindViewById = findViewById(C8207R.id.pbWait);
        this.f23209j = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f23203d.addTextChangedListener(this);
        this.f23200a.setOnClickListener(this);
        this.f23201b.setOnClickListener(this);
        this.f23207h.setOnClickListener(this);
        this.f23208i.setOnClickListener(this);
        this.f23206g.setOnClickListener(this);
        this.f23204e.setOnClickListener(this);
        if (this.f23211l) {
            this.f23202c.setText(getResources().getString(C8207R.string.common_modify));
        } else {
            this.f23202c.setText(getResources().getString(C8207R.string.public_new_folder));
        }
        this.f23201b.setVisibility(0);
        this.f23201b.setClickable(false);
        if (!C26117w.m106867s(this.f23210k)) {
            this.f23203d.setText(this.f23210k);
            this.f23203d.setSelection(this.f23210k.length());
            this.f23201b.setClickable(true);
        } else {
            this.f23201b.setClickable(false);
            this.f23204e.setVisibility(8);
        }
        this.f23201b.setText(getResources().getString(C8207R.string.bookCollections_OK));
        m27121q5();
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s11) {
        String strTrim = s11.toString().trim();
        this.f23210k = strTrim;
        if (!C26117w.m106867s(strTrim)) {
            this.f23201b.setClickable(true);
            this.f23201b.setTextColor(getResources().getColor(C23932R.color.chaoxingBlue));
            this.f23204e.setVisibility(0);
        } else {
            this.f23201b.setClickable(false);
            this.f23201b.setTextColor(getResources().getColor(C25727R.color.color_999999));
            this.f23204e.setVisibility(8);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f23200a) {
            onBackPressed();
        } else if (v11 == this.f23201b) {
            if (m27119i5()) {
                if (this.f23211l) {
                    m27120j5();
                } else {
                    m27115c5();
                }
            }
        } else if (v11 == this.f23204e) {
            this.f23203d.setText("");
        } else if (v11 == this.f23206g) {
            this.f23218s = "-1";
            this.f23205f.check(C8207R.id.rbPrivate);
        } else if (v11 == this.f23207h) {
            this.f23218s = "0";
            this.f23205f.check(C8207R.id.rbPublic);
        } else if (v11 == this.f23208i) {
            this.f23218s = "-2";
            this.f23205f.check(C8207R.id.rbPersonal);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_teacher_data_folder);
        m27112h5();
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

    /* renamed from: e5 */
    public Context m27116e5() {
        return this;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s11, int start, int before, int count) {
    }
}
