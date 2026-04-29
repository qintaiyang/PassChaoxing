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
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.notify.p239ui.NoticeSettingsActivity;
import com.chaoxing.mobile.resource.C21081a0;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.HashMap;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ResourceFolderCreatorActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: k */
    public static final int f53518k = 3857;

    /* renamed from: l */
    public static final int f53519l = 3858;

    /* renamed from: m */
    public static final String f53520m = "operation";

    /* renamed from: n */
    public static final String f53521n = "group";

    /* renamed from: o */
    public static final String f53522o = "folder";

    /* renamed from: a */
    public Button f53523a;

    /* renamed from: b */
    public TextView f53524b;

    /* renamed from: c */
    public Button f53525c;

    /* renamed from: d */
    public EditText f53526d;

    /* renamed from: e */
    public ImageButton f53527e;

    /* renamed from: f */
    public View f53528f;

    /* renamed from: g */
    public OperationType f53529g;

    /* renamed from: h */
    public Group f53530h;

    /* renamed from: i */
    public Resource f53531i;

    /* renamed from: j */
    public DataLoader.OnCompleteListener f53532j = new C15305b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum OperationType {
        CREATE,
        EDIT
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ResourceFolderCreatorActivity$a */
    public class C15304a implements TextWatcher {
        public C15304a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            if (s11.toString().trim().length() > 100) {
                ResourceFolderCreatorActivity.this.f53526d.setText(s11.toString().substring(0, 100));
                ResourceFolderCreatorActivity.this.f53526d.setSelection(100);
                C6518a.m23606k(ResourceFolderCreatorActivity.this, "最多输入100个字哦").m23623s();
            }
            ResourceFolderCreatorActivity.this.m59116h5();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ResourceFolderCreatorActivity$b */
    public class C15305b implements DataLoader.OnCompleteListener {
        public C15305b() {
        }

        @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
        public void onCompleteInBackground(Context context, int loaderId, Result result) {
            if (loaderId == 3857 || loaderId == 3858) {
                DataParser.parseObject(context, result, Resource.class);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ResourceFolderCreatorActivity$c */
    public final class C15306c implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public HashMap<String, String> f53535a;

        public C15306c(HashMap<String, String> fieldsMap) {
            this.f53535a = fieldsMap;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            if (id2 != 3857 && id2 != 3858) {
                return null;
            }
            args.putSerializable("fieldsMap", this.f53535a);
            DataLoader dataLoader = new DataLoader(ResourceFolderCreatorActivity.this, args);
            dataLoader.setOnCompleteListener(ResourceFolderCreatorActivity.this.f53532j);
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            int id2 = loader.getId();
            ResourceFolderCreatorActivity.this.getSupportLoaderManager().destroyLoader(id2);
            ResourceFolderCreatorActivity.this.f53528f.setVisibility(8);
            if (id2 == 3857) {
                ResourceFolderCreatorActivity.this.m59118c5(data);
            } else if (id2 == 3858) {
                ResourceFolderCreatorActivity.this.m59119e5(data);
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h5 */
    public void m59116h5() {
        if (this.f53526d.getText().toString().trim().length() > 0) {
            this.f53525c.setText(C8207R.string.common_save_en_done);
            this.f53525c.setTextColor(Color.parseColor(WheelView.f45509w));
            this.f53525c.setEnabled(true);
            this.f53525c.setVisibility(0);
            return;
        }
        this.f53525c.setText(C8207R.string.common_save_en_done);
        this.f53525c.setTextColor(Color.parseColor("#999999"));
        this.f53525c.setEnabled(false);
        this.f53525c.setVisibility(0);
    }

    /* renamed from: i5 */
    private void m59117i5() {
        String strM86627C1;
        int i11;
        try {
            HashMap map = new HashMap();
            if (m59120f5()) {
                map.put("ownertype", "1");
                map.put("ownerId", this.f53530h.getId());
                map.put(NoticeSettingsActivity.f70939V0, AccountManager.m97946E().m97969F().getPuid());
                map.put("cfname", this.f53526d.getText().toString().trim());
                map.put("pid", ((FolderInfo) this.f53531i.getContents()).getCfid() + "");
                map.put("atTop", "0");
                strM86627C1 = C21883s.m87301w0();
                i11 = f53518k;
            } else {
                if (!m59121g5()) {
                    return;
                }
                String content = this.f53531i.getContent();
                if (!C26117w.m106867s(content)) {
                    if (this.f53526d.getText().toString().trim().equals(new JSONObject(content).optString("folderName"))) {
                        finish();
                        return;
                    }
                }
                map.put("ownertype", "1");
                map.put("ownerId", this.f53530h.getId());
                map.put("cfname", this.f53526d.getText().toString().trim());
                map.put("folderId", ((FolderInfo) this.f53531i.getContents()).getCfid() + "");
                strM86627C1 = C21883s.m86627C1();
                i11 = f53519l;
            }
            if (C26117w.m106865q(strM86627C1)) {
                return;
            }
            C26119y.m106911a0(this, this.f53526d);
            Bundle bundle = new Bundle();
            bundle.putString("apiUrl", strM86627C1);
            getSupportLoaderManager().destroyLoader(f53518k);
            this.f53528f.setVisibility(0);
            this.f53525c.setEnabled(false);
            getSupportLoaderManager().initLoader(i11, bundle, new C15306c(map));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    private void initView() {
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f53523a = button;
        button.setOnClickListener(this);
        this.f53524b = (TextView) findViewById(C8207R.id.tvTitle);
        if (m59120f5()) {
            this.f53524b.setText(C8207R.string.topic_create_folder);
        } else if (m59121g5()) {
            this.f53524b.setText(C8207R.string.topic_rename_folder);
        }
        Button button2 = (Button) findViewById(C8207R.id.btnRight);
        this.f53525c = button2;
        button2.setOnClickListener(this);
        ImageButton imageButton = (ImageButton) findViewById(C8207R.id.ibtn_clear);
        this.f53527e = imageButton;
        imageButton.setOnClickListener(this);
        EditText editText = (EditText) findViewById(C8207R.id.et_name);
        this.f53526d = editText;
        editText.requestFocus();
        this.f53526d.addTextChangedListener(new C15304a());
        if (m59121g5()) {
            this.f53526d.setText(C21081a0.m83141a(this.f53531i).getFolderName());
            EditText editText2 = this.f53526d;
            editText2.setSelection(editText2.length());
        }
        View viewFindViewById = findViewById(C8207R.id.pbWait);
        this.f53528f = viewFindViewById;
        viewFindViewById.setVisibility(8);
        m59116h5();
    }

    /* renamed from: c5 */
    public final void m59118c5(Result result) {
        this.f53525c.setEnabled(true);
        if (result.getStatus() != 1) {
            C6518a.m23606k(this, result.getMessage()).m23623s();
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("resourceFolder", (Resource) result.getData());
        setResult(-1, intent);
        finish();
    }

    /* renamed from: e5 */
    public final void m59119e5(Result result) {
        this.f53525c.setEnabled(true);
        if (result.getStatus() != 1) {
            C6518a.m23606k(this, result.getMessage()).m23623s();
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("resourceFolder", (Resource) result.getData());
        setResult(-1, intent);
        finish();
    }

    /* renamed from: f5 */
    public final boolean m59120f5() {
        return OperationType.CREATE == this.f53529g;
    }

    /* renamed from: g5 */
    public final boolean m59121g5() {
        return OperationType.EDIT == this.f53529g;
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
            onBackPressed();
        } else if (id2 == C8207R.id.btnRight) {
            m59117i5();
        } else if (id2 == C8207R.id.ibtn_clear) {
            this.f53526d.setText("");
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_resource_folder_creator);
        Bundle extras = getIntent().getExtras();
        this.f53529g = (OperationType) extras.getSerializable("operation");
        this.f53530h = (Group) extras.getParcelable("group");
        this.f53531i = (Resource) extras.getParcelable("folder");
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
