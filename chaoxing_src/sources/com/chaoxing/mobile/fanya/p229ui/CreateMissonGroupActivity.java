package com.chaoxing.mobile.fanya.p229ui;

import android.content.Context;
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
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.MissionGroup;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.HashMap;
import org.json.JSONObject;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CreateMissonGroupActivity extends BaseActivity implements View.OnClickListener, DataLoader.OnCompleteListener {

    /* renamed from: j */
    public static final int f43857j = 65513;

    /* renamed from: a */
    public EditText f43858a;

    /* renamed from: b */
    public ImageView f43859b;

    /* renamed from: c */
    public TextView f43860c;

    /* renamed from: d */
    public Button f43861d;

    /* renamed from: e */
    public Button f43862e;

    /* renamed from: f */
    public View f43863f;

    /* renamed from: g */
    public Course f43864g;

    /* renamed from: h */
    public Group f43865h;

    /* renamed from: i */
    public int f43866i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CreateMissonGroupActivity$a */
    public class C12803a implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public HashMap<String, String> f43867a;

        public C12803a(HashMap<String, String> fields) {
            this.f43867a = fields;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            CreateMissonGroupActivity.this.f43863f.setVisibility(8);
            CreateMissonGroupActivity.this.getSupportLoaderManager().destroyLoader(loader.getId());
            CreateMissonGroupActivity.this.m49541a5(loader, data);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            args.putSerializable("fieldsMap", this.f43867a);
            DataLoader dataLoader = new DataLoader(CreateMissonGroupActivity.this, args);
            dataLoader.setOnCompleteListener(CreateMissonGroupActivity.this);
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CreateMissonGroupActivity$b */
    public class C12804b implements TextWatcher {
        public C12804b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            if (C26117w.m106865q(s11.toString())) {
                CreateMissonGroupActivity.this.f43859b.setVisibility(8);
            } else {
                CreateMissonGroupActivity.this.f43859b.setVisibility(0);
            }
            CreateMissonGroupActivity.this.m49539c5();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* renamed from: b5 */
    private void m49538b5() {
        ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c5 */
    public void m49539c5() {
        this.f43862e.setText(C8207R.string.oprate_ok);
        if (this.f43858a.getText().length() > 0) {
            this.f43862e.setTextColor(Color.parseColor(WheelView.f45509w));
            this.f43862e.setVisibility(0);
        } else {
            this.f43862e.setTextColor(Color.parseColor("#999999"));
            this.f43862e.setVisibility(0);
        }
    }

    private void initView() {
        this.f43858a = (EditText) findViewById(C8207R.id.et_name);
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f43861d = button;
        button.setOnClickListener(this);
        Button button2 = (Button) findViewById(C8207R.id.btnRight);
        this.f43862e = button2;
        button2.setOnClickListener(this);
        ImageView imageView = (ImageView) findViewById(C8207R.id.iv_delete);
        this.f43859b = imageView;
        imageView.setVisibility(8);
        this.f43859b.setOnClickListener(this);
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        this.f43860c = textView;
        textView.setText(getString(C8207R.string.message_new_group));
        this.f43863f = findViewById(C8207R.id.viewLoading);
        this.f43862e.setVisibility(0);
        this.f43862e.setText(C8207R.string.oprate_ok);
        this.f43862e.setTextColor(Color.parseColor("#999999"));
        this.f43858a.addTextChangedListener(new C12804b());
    }

    /* renamed from: e5 */
    private void m49540e5() {
        String str;
        getSupportLoaderManager().destroyLoader(65513);
        Bundle bundle = new Bundle();
        HashMap map = new HashMap();
        map.put("name", this.f43858a.getText().toString().trim());
        if (!C26117w.m106865q(AccountManager.m97946E().m97969F().getPuid())) {
            map.put("uid", AccountManager.m97946E().m97969F().getPuid());
        }
        if (this.f43866i == 0) {
            map.put("courseId", this.f43864g.f23564id);
            str = String.format(C40492a.m164784j(), new Object[0]);
        } else {
            map.put("groupId", this.f43865h.getId());
            str = String.format(C40492a.m164779i(), new Object[0]);
        }
        bundle.putString("apiUrl", str);
        getSupportLoaderManager().initLoader(65513, bundle, new C12803a(map));
        this.f43863f.setVisibility(0);
    }

    /* renamed from: a5 */
    public final void m49541a5(Loader<Result> loader, Result result) {
        if (result.getStatus() == 1) {
            Intent intent = new Intent();
            intent.putExtra("data", (MissionGroup) result.getData());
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
            m49540e5();
            m49538b5();
        } else if (id2 == C8207R.id.iv_delete) {
            this.f43858a.setText("");
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
    public void onCompleteInBackground(Context context, int loaderId, Result result) {
        if (loaderId != 65513) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(result.getRawData());
            int iOptInt = jSONObject.optInt("status");
            if (iOptInt == 1) {
                MissionGroup missionGroup = new MissionGroup();
                String strOptString = jSONObject.optString("messages");
                String strOptString2 = jSONObject.optString("name");
                String strOptString3 = jSONObject.optString("id");
                missionGroup.setName(strOptString2);
                missionGroup.setId(strOptString3);
                result.setStatus(iOptInt);
                result.setMessage(strOptString);
                result.setData(missionGroup);
                return;
            }
            String strOptString4 = jSONObject.optString("messages");
            result.setStatus(iOptInt);
            result.setMessage(strOptString4);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_create_misson_group);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            int i11 = extras.getInt("type");
            this.f43866i = i11;
            if (i11 == 0) {
                this.f43864g = (Course) extras.getParcelable("course");
            } else {
                this.f43865h = (Group) extras.getParcelable("group");
            }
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
