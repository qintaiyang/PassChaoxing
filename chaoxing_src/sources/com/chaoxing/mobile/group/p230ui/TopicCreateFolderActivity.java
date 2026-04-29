package com.chaoxing.mobile.group.p230ui;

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
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.bean.CourseGroupClassItem;
import com.chaoxing.mobile.group.topic.C14531c;
import com.chaoxing.mobile.notify.p239ui.NoticeSettingsActivity;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.analytics.MobclickAgent;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicCreateFolderActivity extends BaseActivity implements View.OnClickListener, DataLoader.OnCompleteListener {

    /* renamed from: u */
    public static final int f54352u = 0;

    /* renamed from: v */
    public static final int f54353v = 1;

    /* renamed from: w */
    public static final int f54354w = 2;

    /* renamed from: x */
    public static final int f54355x = 32769;

    /* renamed from: y */
    public static final int f54356y = 61216;

    /* renamed from: z */
    public static final int f54357z = 61217;

    /* renamed from: a */
    public EditText f54358a;

    /* renamed from: b */
    public View f54359b;

    /* renamed from: c */
    public Button f54360c;

    /* renamed from: d */
    public Button f54361d;

    /* renamed from: e */
    public TextView f54362e;

    /* renamed from: f */
    public boolean f54363f;

    /* renamed from: g */
    public InputMethodManager f54364g;

    /* renamed from: h */
    public ImageView f54365h;

    /* renamed from: i */
    public Group f54366i;

    /* renamed from: j */
    public String f54367j;

    /* renamed from: k */
    public TopicFolder f54368k;

    /* renamed from: l */
    public RadioGroup f54369l;

    /* renamed from: m */
    public RelativeLayout f54370m;

    /* renamed from: n */
    public RelativeLayout f54371n;

    /* renamed from: p */
    public int f54373p;

    /* renamed from: q */
    public Resource f54374q;

    /* renamed from: r */
    public boolean f54375r;

    /* renamed from: t */
    public CourseGroupClassItem f54377t;

    /* renamed from: o */
    public int f54372o = 1;

    /* renamed from: s */
    public int f54376s = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicCreateFolderActivity$a */
    public class C15516a implements RadioGroup.OnCheckedChangeListener {
        public C15516a() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup group, int checkedId) {
            if (checkedId == C8207R.id.rbPublic) {
                TopicCreateFolderActivity.this.f54372o = 1;
            } else {
                TopicCreateFolderActivity.this.f54372o = 2;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicCreateFolderActivity$b */
    public class C15517b implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public HashMap<String, String> f54379a;

        /* renamed from: b */
        public String f54380b;

        public C15517b(String name) {
            this.f54380b = name;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            TopicCreateFolderActivity.this.getSupportLoaderManager().destroyLoader(loader.getId());
            TopicCreateFolderActivity.this.f54359b.setVisibility(8);
            int id2 = loader.getId();
            if (id2 == 0) {
                TopicCreateFolderActivity.this.m59987e5(data);
            } else {
                if (id2 != 32769) {
                    return;
                }
                TopicCreateFolderActivity.this.m59988f5(data);
            }
        }

        public C15517b(HashMap<String, String> fieldsMap, String name) {
            this.f54379a = fieldsMap;
            this.f54380b = name;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            if (id2 == 32769) {
                args.putSerializable("fieldsMap", this.f54379a);
                DataLoader dataLoader = new DataLoader(TopicCreateFolderActivity.this, args);
                dataLoader.setOnCompleteListener(TopicCreateFolderActivity.this);
                return dataLoader;
            }
            DataLoader dataLoader2 = new DataLoader(TopicCreateFolderActivity.this, args);
            dataLoader2.setOnCompleteListener(TopicCreateFolderActivity.this);
            return dataLoader2;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicCreateFolderActivity$c */
    public class C15518c implements TextWatcher {
        public C15518c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            int length = s11.toString().trim().length();
            if (length > 100) {
                TopicCreateFolderActivity.this.f54358a.setText(s11.toString().substring(0, 100));
                TopicCreateFolderActivity.this.f54358a.setSelection(100);
                C6518a.m23606k(TopicCreateFolderActivity.this, "最多输入100个字哦").m23623s();
            }
            TopicCreateFolderActivity.this.m59985n5();
            if (length > 0) {
                TopicCreateFolderActivity.this.f54365h.setVisibility(0);
            } else {
                TopicCreateFolderActivity.this.f54365h.setVisibility(4);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* renamed from: i5 */
    private void m59984i5() {
        this.f54360c.setOnClickListener(this);
        this.f54361d.setOnClickListener(this);
        this.f54365h.setOnClickListener(this);
        this.f54370m.setOnClickListener(this);
        this.f54371n.setOnClickListener(this);
    }

    private void initView() {
        EditText editText = (EditText) findViewById(C8207R.id.editGroupName);
        this.f54358a = editText;
        editText.requestFocus();
        this.f54358a.addTextChangedListener(new C15518c());
        View viewFindViewById = findViewById(C8207R.id.pbWait);
        this.f54359b = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f54360c = (Button) findViewById(C8207R.id.btnRight);
        this.f54361d = (Button) findViewById(C8207R.id.btnLeft);
        this.f54362e = (TextView) findViewById(C8207R.id.tvTitle);
        this.f54360c.setTextSize(16.0f);
        this.f54360c.setVisibility(0);
        this.f54365h = (ImageView) findViewById(C8207R.id.iv_delete);
        this.f54369l = (RadioGroup) findViewById(C8207R.id.rgFolderType);
        this.f54370m = (RelativeLayout) findViewById(C8207R.id.rl_public);
        this.f54371n = (RelativeLayout) findViewById(C8207R.id.rl_private);
        m59985n5();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n5 */
    public void m59985n5() {
        this.f54360c.setText(C8207R.string.common_save_en_done);
        if (this.f54358a.getText().length() > 0) {
            this.f54360c.setTextColor(Color.parseColor(WheelView.f45509w));
            this.f54360c.setVisibility(0);
        } else {
            this.f54360c.setTextColor(Color.parseColor("#999999"));
            this.f54360c.setVisibility(0);
        }
    }

    /* renamed from: q5 */
    private void m59986q5() {
        try {
            MobclickAgent.onEvent(this, "createFolder");
            m59989g5();
            String strTrim = this.f54358a.getText().toString().trim();
            if (C26117w.m106867s(strTrim)) {
                C6518a.m23606k(this, "文件夹名字不能为空!!").m23623s();
                return;
            }
            this.f54359b.setVisibility(0);
            LoaderManager supportLoaderManager = getSupportLoaderManager();
            supportLoaderManager.destroyLoader(0);
            Bundle bundle = new Bundle();
            if (this.f54363f) {
                if (this.f54372o == 1) {
                    String strM86659E3 = C21883s.m86659E3(this.f54366i.getId(), this.f54366i.getBbsid(), strTrim, this.f54376s, C14531c.m56036i(this.f54377t, 3));
                    this.f54367j = strM86659E3;
                    bundle.putString("apiUrl", strM86659E3);
                    supportLoaderManager.initLoader(0, bundle, new C15517b(strTrim));
                    return;
                }
                if (AccountManager.m97946E().m98012c0()) {
                    return;
                }
                HashMap map = new HashMap();
                map.put("ownertype", "1");
                map.put("ownerId", this.f54366i.getId());
                map.put(NoticeSettingsActivity.f70939V0, AccountManager.m97946E().m97969F().getPuid());
                map.put("cfname", strTrim);
                map.put("pid", "-1");
                String strM87301w0 = C21883s.m87301w0();
                this.f54367j = strM87301w0;
                bundle.putString("apiUrl", strM87301w0);
                supportLoaderManager.initLoader(32769, bundle, new C15517b(map, strTrim));
                return;
            }
            TopicFolder topicFolder = this.f54368k;
            if (topicFolder != null && strTrim.equals(topicFolder.getName())) {
                finish();
                return;
            }
            if (this.f54375r) {
                HashMap map2 = new HashMap();
                map2.put("ownertype", "1");
                map2.put("ownerId", this.f54366i.getId());
                map2.put("cfname", strTrim);
                map2.put("folderId", ((FolderInfo) this.f54374q.getContents()).getCfid() + "");
                String strM86627C1 = C21883s.m86627C1();
                this.f54367j = strM86627C1;
                bundle.putString("apiUrl", strM86627C1);
                supportLoaderManager.initLoader(32769, bundle, new C15517b(map2, strTrim));
                return;
            }
            String strM86895U8 = C21883s.m86895U8(this, this.f54368k.getFolder_uuid() + "", strTrim, this.f54366i.getBbsid(), this.f54368k.getPid() + "");
            this.f54367j = strM86895U8;
            bundle.putString("apiUrl", strM86895U8);
            supportLoaderManager.initLoader(0, bundle, new C15517b(strTrim));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: g5 */
    public void m59989g5() {
        this.f54364g.hideSoftInputFromWindow(this.f54358a.getWindowToken(), 0);
    }

    /* renamed from: h5 */
    public final void m59990h5() {
        if (!this.f54363f || this.f54373p != 61217) {
            this.f54369l.setVisibility(8);
            return;
        }
        this.f54369l.setVisibility(0);
        if (this.f54372o == 1) {
            this.f54369l.check(C8207R.id.rbPublic);
        } else {
            this.f54369l.check(C8207R.id.rbPrivate);
        }
        this.f54369l.setOnCheckedChangeListener(new C15516a());
    }

    private void initData() {
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f54377t = (CourseGroupClassItem) extras.getParcelable("courseGroupClassInfo");
            this.f54363f = extras.getBoolean("isCreate");
            this.f54366i = (Group) extras.getParcelable(CreateTopicActivityNew.f51311b1);
            this.f54373p = extras.getInt("from");
            if (!this.f54363f) {
                this.f54375r = extras.getBoolean("isResFolder");
                this.f54368k = (TopicFolder) extras.getParcelable("folder");
                this.f54374q = (Resource) extras.getParcelable("topicResFolder");
            } else {
                this.f54376s = extras.getInt("rootFolderId");
            }
        }
        this.f54364g = (InputMethodManager) getApplicationContext().getSystemService("input_method");
        if (this.f54363f) {
            this.f54365h.setVisibility(4);
            this.f54362e.setText(getResources().getString(C8207R.string.topic_create_folder));
            return;
        }
        this.f54362e.setText(getResources().getString(C8207R.string.topic_rename_folder));
        if (this.f54375r) {
            Resource resource = this.f54374q;
            if (resource != null) {
                this.f54358a.setText(((FolderInfo) resource.getContents()).getFolderName());
                EditText editText = this.f54358a;
                editText.setSelection(editText.length());
            }
        } else {
            TopicFolder topicFolder = this.f54368k;
            if (topicFolder != null) {
                this.f54358a.setText(topicFolder.getName());
                EditText editText2 = this.f54358a;
                editText2.setSelection(editText2.length());
            }
        }
        this.f54365h.setVisibility(0);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: e5 */
    public final void m59987e5(Result result) {
        if (result.getStatus() == 1) {
            C6518a.m23606k(this, result.getMessage()).m23623s();
            if (result.getData() != null) {
                Intent intent = new Intent();
                Bundle bundle = new Bundle();
                bundle.putParcelable("topicFolder", (TopicFolder) result.getData());
                bundle.putInt("folderType", 1);
                intent.putExtras(bundle);
                setResult(-1, intent);
                finish();
                return;
            }
            return;
        }
        C6518a.m23606k(this, result.getMessage()).m23623s();
    }

    /* renamed from: f5 */
    public final void m59988f5(Result result) {
        if (result.getStatus() == 1) {
            C6518a.m23606k(this, result.getMessage()).m23623s();
            if (result.getData() != null) {
                Intent intent = new Intent();
                Bundle bundle = new Bundle();
                bundle.putParcelable("topicResFolder", (Resource) result.getData());
                bundle.putInt("folderType", 2);
                intent.putExtras(bundle);
                setResult(-1, intent);
                finish();
                return;
            }
            return;
        }
        C6518a.m23606k(this, result.getMessage()).m23623s();
    }

    /* renamed from: j5 */
    public final void m59991j5(Result result) {
        String rawData = result.getRawData();
        if (C26117w.m106865q(rawData)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            if (jSONObject.optInt("result") == 1) {
                TopicFolder topicFolder = (TopicFolder) C41243d.m166798a().m107935r(jSONObject.getString("data"), TopicFolder.class);
                String strOptString = jSONObject.optString("msg");
                result.setStatus(1);
                result.setData(topicFolder);
                result.setMessage(strOptString);
                return;
            }
            String strOptString2 = jSONObject.optString("errorMsg");
            result.setStatus(0);
            result.setMessage(strOptString2);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: l5 */
    public final void m59992l5(Result result) {
        String rawData = result.getRawData();
        if (C26117w.m106865q(rawData)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            int iOptInt = jSONObject.optInt("result");
            String strOptString = jSONObject.optString("msg");
            if (iOptInt == 1) {
                Resource resource = (Resource) C41243d.m166798a().m107935r(jSONObject.getString("data"), Resource.class);
                result.setStatus(1);
                result.setData(resource);
                result.setMessage(strOptString);
                return;
            }
            String strOptString2 = jSONObject.optString("errorMsg");
            result.setStatus(0);
            result.setMessage(strOptString2);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnLeft) {
            m59989g5();
            finish();
        } else if (id2 == C8207R.id.btnRight) {
            m59986q5();
        } else if (id2 == C8207R.id.iv_delete) {
            this.f54358a.setText("");
        } else if (id2 == C8207R.id.rl_public) {
            this.f54369l.check(C8207R.id.rbPublic);
        } else if (id2 == C8207R.id.rl_private) {
            this.f54369l.check(C8207R.id.rbPrivate);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
    public void onCompleteInBackground(Context context, int loaderId, Result result) {
        if (!C26117w.m106865q(result.getRawData())) {
            if (loaderId != 0) {
                if (loaderId != 32769) {
                    return;
                }
                m59992l5(result);
                return;
            }
            m59991j5(result);
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.topic_folder_create);
        initView();
        initData();
        m59984i5();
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
