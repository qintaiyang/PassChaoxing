package com.chaoxing.mobile.resource.p246ui;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.DefaultFragmentActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.group.widget.GroupFolder;
import com.chaoxing.mobile.resource.C21096e0;
import com.chaoxing.mobile.resource.C21267t;
import com.chaoxing.mobile.resource.C21586v;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.analytics.MobclickAgent;
import ml.C37773j;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CreateFolderActivity extends DefaultFragmentActivity implements View.OnClickListener {

    /* renamed from: o */
    public static final int f78478o = 0;

    /* renamed from: p */
    public static final int f78479p = 2;

    /* renamed from: q */
    public static final int f78480q = 3;

    /* renamed from: b */
    public InputMethodManager f78482b;

    /* renamed from: c */
    public TextView f78483c;

    /* renamed from: d */
    public Button f78484d;

    /* renamed from: e */
    public EditText f78485e;

    /* renamed from: f */
    public View f78486f;

    /* renamed from: g */
    public Resource f78487g;

    /* renamed from: h */
    public FolderInfo f78488h;

    /* renamed from: i */
    public boolean f78489i;

    /* renamed from: j */
    public GroupFolder f78490j;

    /* renamed from: k */
    public FolderInfo f78491k;

    /* renamed from: l */
    public RadioGroup f78492l;

    /* renamed from: a */
    public final int f78481a = 1;

    /* renamed from: m */
    public int f78493m = 0;

    /* renamed from: n */
    public Handler f78494n = new Handler();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.CreateFolderActivity$a */
    public class C21346a implements RadioGroup.OnCheckedChangeListener {
        public C21346a() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup group, int checkedId) {
            if (checkedId == C8207R.id.rbPrivate) {
                CreateFolderActivity.this.f78493m = 2;
            } else if (checkedId == C8207R.id.rbPublic) {
                CreateFolderActivity.this.f78493m = 0;
            } else if (checkedId == C8207R.id.rbFriend) {
                CreateFolderActivity.this.f78493m = 3;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.CreateFolderActivity$b */
    public class C21347b extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ String f78496a;

        public C21347b(final String val$name) {
            this.f78496a = val$name;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (CreateFolderActivity.this.isFinishing()) {
                return;
            }
            CreateFolderActivity.this.f78484d.setEnabled(true);
            CreateFolderActivity.this.f78486f.setVisibility(8);
            if (obj != null) {
                SparseArray sparseArray = (SparseArray) obj;
                int iKeyAt = sparseArray.keyAt(0);
                String str = (String) sparseArray.get(iKeyAt);
                if (iKeyAt != 1) {
                    C6518a.m23606k(CreateFolderActivity.this, str).m23623s();
                    return;
                }
                CreateFolderActivity.this.m84269c5(str, this.f78496a);
                CreateFolderActivity.this.m84270e5();
                C21586v.m85230F().m85267V(CreateFolderActivity.this.getApplicationContext());
                CreateFolderActivity.this.finish();
            }
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            CreateFolderActivity.this.f78484d.setEnabled(false);
            CreateFolderActivity.this.f78486f.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.CreateFolderActivity$c */
    public class C21348c implements C21586v.d0 {
        public C21348c() {
        }

        @Override // com.chaoxing.mobile.resource.C21586v.d0
        /* renamed from: a */
        public void mo84274a(Context appContext, boolean status, String message) {
            MyAndFriendsSubDataFragment.m84657yc(appContext);
            C21586v.m85231G(CreateFolderActivity.this).m85259N(CreateFolderActivity.this);
        }

        @Override // com.chaoxing.mobile.resource.C21586v.d0
        public void onStart() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.CreateFolderActivity$d */
    public class C21349d implements C21586v.g0 {
        public C21349d() {
        }

        @Override // com.chaoxing.mobile.resource.C21586v.g0
        /* renamed from: a */
        public boolean mo82767a(Resource newResource, Resource oldResource) {
            FolderInfo folderInfo = (FolderInfo) oldResource.getContents();
            folderInfo.setFolderName(CreateFolderActivity.this.f78488h.getFolderName());
            folderInfo.setShareType(CreateFolderActivity.this.f78488h.getShareType());
            oldResource.setContent(C41243d.m166798a().m107913D(folderInfo));
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.CreateFolderActivity$e */
    public class C21350e implements LoaderManager.LoaderCallbacks<TData<GroupFolder>> {
        public C21350e() {
        }

        public /* synthetic */ C21350e(CreateFolderActivity createFolderActivity, C21346a c21346a) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<GroupFolder>> loader, TData<GroupFolder> data) {
            CreateFolderActivity.this.getSupportLoaderManager().destroyLoader(1);
            CreateFolderActivity.this.f78484d.setEnabled(true);
            CreateFolderActivity.this.f78486f.setVisibility(8);
            if (data.getResult() != 1) {
                C6518a.m23606k(CreateFolderActivity.this, data.getErrorMsg()).m23623s();
                return;
            }
            CreateFolderActivity.this.m84270e5();
            Intent intent = new Intent();
            intent.putExtra("groupFolder", data.getData());
            CreateFolderActivity.this.setResult(-1, intent);
            CreateFolderActivity.this.finish();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<GroupFolder>> onCreateLoader(int id2, Bundle args) {
            return new DepDataLoader(CreateFolderActivity.this, args, GroupFolder.class);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<GroupFolder>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.CreateFolderActivity$f */
    public class C21351f implements TextWatcher {
        public C21351f() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            CreateFolderActivity.this.m84273j5();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* renamed from: h5 */
    private void m84266h5() {
        this.f78483c = (TextView) findViewById(C8207R.id.tvTitle);
        EditText editText = (EditText) findViewById(C8207R.id.editGroupName);
        this.f78485e = editText;
        editText.requestFocus();
        View viewFindViewById = findViewById(C8207R.id.pbWait);
        this.f78486f = viewFindViewById;
        viewFindViewById.setVisibility(8);
        Button button = (Button) findViewById(C8207R.id.btnRight);
        this.f78484d = button;
        button.setText(C8207R.string.sure);
        this.f78484d.setTextSize(16.0f);
        this.f78484d.setVisibility(0);
        this.f78484d.setOnClickListener(this);
        ((Button) findViewById(C8207R.id.btnLeft)).setOnClickListener(this);
        ((ImageView) findViewById(C8207R.id.iv_delete)).setOnClickListener(this);
        this.f78485e.addTextChangedListener(new C21351f());
        m84273j5();
    }

    /* renamed from: l5 */
    private void m84267l5() {
        String strTrim = this.f78485e.getText().toString().trim();
        if (C26115u.m106829l(strTrim)) {
            C6518a.m23606k(this, "请输入内容").m23623s();
            return;
        }
        m84270e5();
        FolderInfo folderInfo = this.f78488h;
        if (folderInfo == null && this.f78490j == null) {
            m84272i5(strTrim);
            return;
        }
        String name = this.f78489i ? this.f78490j.getName() : folderInfo.getFolderName();
        if (this.f78489i) {
            if (C26117w.m106852d(strTrim, name)) {
                finish();
                return;
            } else {
                m84272i5(strTrim);
                return;
            }
        }
        if (C26117w.m106852d(strTrim, name) && this.f78488h.getShareType() == this.f78493m) {
            finish();
        } else {
            m84272i5(strTrim);
        }
    }

    /* renamed from: b5 */
    public final void m84268b5(final String name) {
        String strM87035e4;
        C21096e0 c21096e0 = new C21096e0();
        c21096e0.m83250w(true);
        c21096e0.mo890t(new C21347b(name));
        FolderInfo folderInfo = this.f78488h;
        if (folderInfo != null) {
            strM87035e4 = this.f78491k == null ? C21883s.m87035e4(folderInfo.getCfid(), name, this.f78493m, this) : C21883s.m87035e4(folderInfo.getCfid(), name, this.f78488h.getShareType(), this);
        } else if (this.f78491k != null) {
            strM87035e4 = C21883s.m87289v3(this.f78491k.getCfid() + "", name, this);
        } else {
            strM87035e4 = C21883s.m87274u3("", name, this.f78493m, this);
        }
        c21096e0.m106456f(strM87035e4);
    }

    /* renamed from: e5 */
    public void m84270e5() {
        this.f78482b.hideSoftInputFromWindow(this.f78485e.getWindowToken(), 0);
    }

    /* renamed from: g5 */
    public final void m84271g5() {
        if (this.f78491k != null || this.f78489i) {
            FolderInfo folderInfo = this.f78488h;
            if (folderInfo != null) {
                this.f78493m = folderInfo.getShareType();
            }
            findViewById(C8207R.id.rgFolderType).setVisibility(8);
            return;
        }
        RadioGroup radioGroup = (RadioGroup) findViewById(C8207R.id.rgFolderType);
        this.f78492l = radioGroup;
        radioGroup.setVisibility(0);
        FolderInfo folderInfo2 = this.f78488h;
        if (folderInfo2 != null) {
            this.f78493m = folderInfo2.getShareType();
        }
        int i11 = this.f78493m;
        if (i11 == 0) {
            this.f78492l.check(C8207R.id.rbPublic);
        } else if (i11 == 3) {
            this.f78492l.check(C8207R.id.rbFriend);
        } else {
            this.f78492l.check(C8207R.id.rbPrivate);
        }
        this.f78492l.setOnCheckedChangeListener(new C21346a());
        View viewFindViewById = findViewById(C8207R.id.rl_private);
        View viewFindViewById2 = findViewById(C8207R.id.rl_public);
        View viewFindViewById3 = findViewById(C8207R.id.rl_friend);
        viewFindViewById.setOnClickListener(this);
        viewFindViewById2.setOnClickListener(this);
        viewFindViewById3.setOnClickListener(this);
    }

    /* renamed from: i5 */
    public final void m84272i5(final String name) {
        if (!this.f78489i) {
            m84268b5(name);
            return;
        }
        this.f78484d.setEnabled(false);
        this.f78486f.setVisibility(0);
        LoaderManager supportLoaderManager = getSupportLoaderManager();
        supportLoaderManager.destroyLoader(1);
        Bundle bundle = new Bundle();
        GroupFolder groupFolder = this.f78490j;
        bundle.putString("url", groupFolder == null ? C21883s.m87286v0(AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getPuid(), name) : C21883s.m86612B1(groupFolder.getId(), name));
        supportLoaderManager.initLoader(1, bundle, new C21350e(this, null));
    }

    /* renamed from: j5 */
    public final void m84273j5() {
        this.f78484d.setText(C8207R.string.bookCollections_createfolder_save);
        if (this.f78485e.getText().length() > 0) {
            this.f78484d.setTextColor(Color.parseColor(WheelView.f45509w));
            this.f78484d.setVisibility(0);
        } else {
            this.f78484d.setTextColor(Color.parseColor("#999999"));
            this.f78484d.setVisibility(0);
        }
    }

    /* renamed from: f5 */
    private void m84265f5() {
        String folderName;
        Bundle bundleExtra = getIntent().getBundleExtra("args");
        if (bundleExtra != null) {
            this.f78491k = (FolderInfo) bundleExtra.getParcelable("parentFolder");
        }
        this.f78489i = getIntent().getBooleanExtra("isFromGroup", false);
        this.f78490j = (GroupFolder) getIntent().getParcelableExtra("groupFolder");
        if (!this.f78489i) {
            Resource resource = (Resource) getIntent().getParcelableExtra("resFolder");
            this.f78487g = resource;
            if (resource != null) {
                this.f78488h = ResourceClassBridge.m82692k(resource);
            }
        }
        if (this.f78488h == null && this.f78490j == null) {
            this.f78483c.setText(getResources().getString(C8207R.string.create_folder));
        } else {
            this.f78483c.setText(getResources().getString(C8207R.string.note_Rename));
            EditText editText = this.f78485e;
            if (this.f78489i) {
                folderName = this.f78490j.getName();
            } else {
                folderName = this.f78488h.getFolderName();
            }
            editText.setText(folderName);
            EditText editText2 = this.f78485e;
            editText2.setSelection(editText2.getText().length());
        }
        m84271g5();
    }

    /* renamed from: c5 */
    public final void m84269c5(String msg, String name) {
        C37773j c37773jM155402w = C37773j.m155402w(this);
        Resource resourceM83996c = C21267t.m83996c(msg);
        if (resourceM83996c != null) {
            resourceM83996c.setOwner(AccountManager.m97946E().m97969F().getUid());
            resourceM83996c.setUnitId(AccountManager.m97946E().m97969F().getFid());
            FolderInfo folderInfo = this.f78488h;
            if (folderInfo == null) {
                FolderInfo folderInfo2 = this.f78491k;
                if (folderInfo2 != null) {
                    resourceM83996c.setCfid(folderInfo2.getCfid());
                }
                C21586v.m85230F().m85281j0(getApplicationContext(), resourceM83996c, resourceM83996c.getCfid(), new C21348c(), null, null);
                return;
            }
            folderInfo.setFolderName(name);
            int shareType = this.f78488h.getShareType();
            this.f78488h.setShareType(this.f78493m);
            if (c37773jM155402w.m155425z(resourceM83996c)) {
                C21586v.m85231G(this).m85289q0(this.f78487g, new C21349d());
            }
            if (shareType != this.f78493m && this.f78487g != null) {
                C21586v.m85231G(this).m85287p0(this, this.f78487g, this.f78493m);
            }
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
        if (CommonUtils.isFastClick()) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        if (v11.getId() == C8207R.id.btnRight) {
            m84267l5();
            MobclickAgent.onEvent(this, "createFolder");
        } else if (v11.getId() == C8207R.id.iv_delete) {
            this.f78485e.setText("");
        } else if (v11.getId() == C8207R.id.btnLeft) {
            m84270e5();
            finish();
        } else if (v11.getId() == C8207R.id.rl_private) {
            this.f78492l.check(C8207R.id.rbPrivate);
        } else if (v11.getId() == C8207R.id.rl_public) {
            this.f78492l.check(C8207R.id.rbPublic);
        } else if (v11.getId() == C8207R.id.rl_friend) {
            this.f78492l.check(C8207R.id.rbFriend);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        this.f78482b = (InputMethodManager) getApplicationContext().getSystemService("input_method");
        setContentView(C8207R.layout.edite_folder_name);
        m84266h5();
        m84265f5();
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

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
