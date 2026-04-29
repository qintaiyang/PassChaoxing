package com.chaoxing.mobile.resource;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.C21586v;
import com.chaoxing.mobile.resource.viewmodel.ResourceEditorViewModel;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26108n;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.analytics.MobclickAgent;
import de.C32518b;
import java.util.HashMap;
import p1063wv.C41243d;
import p1119yd.C41628a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ResourceFolderEditorActivity extends BaseActivity {

    /* renamed from: A */
    public static final String f76931A = "editFolderKey";

    /* renamed from: t */
    public static final int f76932t = 0;

    /* renamed from: u */
    public static final int f76933u = 2;

    /* renamed from: v */
    public static final int f76934v = 3;

    /* renamed from: w */
    public static final String f76935w = "option";

    /* renamed from: x */
    public static final String f76936x = "create";

    /* renamed from: y */
    public static final String f76937y = "edit";

    /* renamed from: z */
    public static final String f76938z = "parentFolderKey";

    /* renamed from: a */
    public CToolbar f76939a;

    /* renamed from: b */
    public EditText f76940b;

    /* renamed from: c */
    public ImageView f76941c;

    /* renamed from: d */
    public RadioGroup f76942d;

    /* renamed from: e */
    public View f76943e;

    /* renamed from: f */
    public RadioButton f76944f;

    /* renamed from: g */
    public View f76945g;

    /* renamed from: h */
    public RadioButton f76946h;

    /* renamed from: i */
    public View f76947i;

    /* renamed from: j */
    public RadioButton f76948j;

    /* renamed from: k */
    public View f76949k;

    /* renamed from: m */
    public String f76951m;

    /* renamed from: n */
    public String f76952n;

    /* renamed from: o */
    public ResourceEditorViewModel f76953o;

    /* renamed from: l */
    public String f76950l = "create";

    /* renamed from: p */
    public CToolbar.InterfaceC8173c f76954p = new C20955b();

    /* renamed from: q */
    public View.OnClickListener f76955q = new ViewOnClickListenerC20956c();

    /* renamed from: r */
    public TextWatcher f76956r = new C20957d();

    /* renamed from: s */
    public RadioGroup.OnCheckedChangeListener f76957s = new C20958e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceFolderEditorActivity$a */
    public class C20954a extends InputFilter.LengthFilter {
        public C20954a(int max) {
            super(max);
        }

        @Override // android.text.InputFilter.LengthFilter, android.text.InputFilter
        public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
            CharSequence charSequenceFilter = super.filter(source, start, end, dest, dstart, dend);
            if (charSequenceFilter == null) {
                return null;
            }
            if (!TextUtils.equals(charSequenceFilter, source)) {
                C6518a.m23606k(ResourceFolderEditorActivity.this, "最多输入16个字哦").m23623s();
            }
            return charSequenceFilter;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceFolderEditorActivity$b */
    public class C20955b implements CToolbar.InterfaceC8173c {
        public C20955b() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == ResourceFolderEditorActivity.this.f76939a.getLeftAction()) {
                ResourceFolderEditorActivity.this.onBackPressed();
            } else if (view == ResourceFolderEditorActivity.this.f76939a.getRightAction()) {
                ResourceFolderEditorActivity.this.m82758u5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ResourceFolderEditorActivity$c */
    public class ViewOnClickListenerC20956c implements View.OnClickListener {
        public ViewOnClickListenerC20956c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CommonUtils.isFastClick()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            int id2 = v11.getId();
            if (id2 == C8207R.id.iv_clear) {
                ResourceFolderEditorActivity.this.f76940b.setText("");
            } else if (id2 != C8207R.id.rb_public && id2 != C8207R.id.rb_private && id2 != C8207R.id.rb_friends) {
                if (id2 == C8207R.id.public_state) {
                    ResourceFolderEditorActivity.this.f76942d.check(C8207R.id.rb_public);
                } else if (id2 == C8207R.id.private_state) {
                    ResourceFolderEditorActivity.this.f76942d.check(C8207R.id.rb_private);
                } else if (id2 == C8207R.id.friends_state) {
                    ResourceFolderEditorActivity.this.f76942d.check(C8207R.id.rb_friends);
                }
            } else {
                ResourceFolderEditorActivity.this.f76942d.check(id2);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceFolderEditorActivity$d */
    public class C20957d implements TextWatcher {
        public C20957d() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            ResourceFolderEditorActivity.this.m82757t5();
            if (s11.toString().trim().length() > 0) {
                ResourceFolderEditorActivity.this.f76941c.setVisibility(0);
            } else {
                ResourceFolderEditorActivity.this.f76941c.setVisibility(8);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceFolderEditorActivity$e */
    public class C20958e implements RadioGroup.OnCheckedChangeListener {
        public C20958e() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup group, int checkedId) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceFolderEditorActivity$f */
    public class C20959f implements Observer<C32518b<Result<Resource>>> {
        public C20959f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result<Resource>> resultApiResponse) {
            if (resultApiResponse.m132375f()) {
                ResourceFolderEditorActivity.this.f76939a.getRightAction().setEnabled(false);
                ResourceFolderEditorActivity.this.f76949k.setVisibility(0);
                return;
            }
            ResourceFolderEditorActivity.this.f76939a.getRightAction().setEnabled(true);
            ResourceFolderEditorActivity.this.f76949k.setVisibility(8);
            if (resultApiResponse.m132376g()) {
                ResourceFolderEditorActivity.this.m82761l5(resultApiResponse.f125855c);
            } else if (resultApiResponse.m132373d()) {
                C6518a.m23606k(ResourceFolderEditorActivity.this, C41628a.m168537a(resultApiResponse.f125856d)).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceFolderEditorActivity$g */
    public class C20960g implements Observer<C32518b<Result<Resource>>> {
        public C20960g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result<Resource>> resultApiResponse) {
            if (resultApiResponse.m132375f()) {
                ResourceFolderEditorActivity.this.f76939a.getRightAction().setEnabled(false);
                ResourceFolderEditorActivity.this.f76949k.setVisibility(0);
                return;
            }
            ResourceFolderEditorActivity.this.f76939a.getRightAction().setEnabled(true);
            ResourceFolderEditorActivity.this.f76949k.setVisibility(8);
            if (resultApiResponse.m132376g()) {
                ResourceFolderEditorActivity.this.m82762n5(resultApiResponse.f125855c);
            } else if (resultApiResponse.m132373d()) {
                C6518a.m23606k(ResourceFolderEditorActivity.this, C41628a.m168537a(resultApiResponse.f125856d)).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceFolderEditorActivity$h */
    public class C20961h implements C21586v.g0 {
        public C20961h() {
        }

        @Override // com.chaoxing.mobile.resource.C21586v.g0
        /* renamed from: a */
        public boolean mo82767a(Resource newResource, Resource oldResource) {
            if (oldResource == null) {
                ResourceFolderEditorActivity.this.finish();
                return false;
            }
            FolderInfo folderInfo = (FolderInfo) oldResource.getContents();
            folderInfo.setFolderName(((FolderInfo) newResource.getContents()).getFolderName());
            folderInfo.setShareType(((FolderInfo) newResource.getContents()).getShareType());
            oldResource.setContent(C41243d.m166798a().m107913D(folderInfo));
            ResourceFolderEditorActivity.this.finish();
            return true;
        }
    }

    /* renamed from: g5 */
    public static void m82755g5(Context context, String parentFolderKey) {
        Intent intent = new Intent(context, (Class<?>) ResourceFolderEditorActivity.class);
        intent.putExtra("option", "create");
        intent.putExtra(f76938z, parentFolderKey);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: j5 */
    public static void m82756j5(Context context, String folderKey) {
        Intent intent = new Intent(context, (Class<?>) ResourceFolderEditorActivity.class);
        intent.putExtra("option", "edit");
        intent.putExtra(f76931A, folderKey);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t5 */
    public void m82757t5() {
        this.f76939a.getRightAction().setActionText(C8207R.string.finish);
        if (m82763q5() || m82764s5()) {
            if (this.f76940b.getText().toString().trim().length() == 0) {
                this.f76939a.getRightAction().setTextColor(-6710887);
                this.f76939a.getRightAction().setEnabled(false);
            } else {
                this.f76939a.getRightAction().setTextColor(-16737793);
                this.f76939a.getRightAction().setEnabled(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u5 */
    public void m82758u5() {
        String strTrim = this.f76940b.getText().toString().trim();
        if (C26115u.m106829l(strTrim)) {
            C6518a.m23606k(this, "请输入内容").m23623s();
            return;
        }
        C8162a.m31301a(getCurrentFocus());
        if (m82763q5()) {
            m82759h5(strTrim);
        } else if (m82764s5()) {
            int checkedRadioButtonId = this.f76942d.getCheckedRadioButtonId();
            m82760i5(strTrim, checkedRadioButtonId == C8207R.id.rb_private ? 2 : checkedRadioButtonId == C8207R.id.rb_friends ? 3 : 0);
        }
    }

    /* renamed from: i5 */
    public final void m82760i5(String name, int shareType) {
        Resource resourceM85251D = C21586v.m85231G(this).m85251D("100000017", this.f76952n);
        if (resourceM85251D == null || (C26117w.m106852d(name, ((FolderInfo) resourceM85251D.getContents()).getFolderName()) && ((FolderInfo) resourceM85251D.getContents()).getShareType() == shareType)) {
            finish();
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("uid", AccountManager.m97946E().m97969F().getUid());
            map.put("cfid", ((FolderInfo) resourceM85251D.getContents()).getCfid() + "");
            map.put("cfname", name);
            if (resourceM85251D.getCfid() == -1) {
                map.put("shareType", shareType + "");
            }
            map.put("version", C26108n.f100229c);
            this.f76939a.getRightAction().setEnabled(false);
            this.f76949k.setVisibility(0);
            this.f76953o.m85326i(map, this.f76952n).observe(this, new C20960g());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: q5 */
    public final boolean m82763q5() {
        return C26117w.m106852d(this.f76950l, "create");
    }

    /* renamed from: s5 */
    public final boolean m82764s5() {
        return C26117w.m106852d(this.f76950l, "edit");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: h5 */
    public final void m82759h5(String name) {
        long cfid;
        int i11;
        try {
            Resource resourceM85251D = C21586v.m85231G(this).m85251D("100000017", this.f76951m);
            if (resourceM85251D != null) {
                cfid = ((FolderInfo) resourceM85251D.getContents()).getCfid();
            } else {
                cfid = -1;
            }
            HashMap map = new HashMap();
            map.put("uid", AccountManager.m97946E().m97969F().getUid());
            map.put("cfname", name);
            if (cfid == -1) {
                int checkedRadioButtonId = this.f76942d.getCheckedRadioButtonId();
                if (checkedRadioButtonId == C8207R.id.rb_private) {
                    i11 = 2;
                } else if (checkedRadioButtonId == C8207R.id.rb_friends) {
                    i11 = 3;
                } else {
                    i11 = 0;
                }
                map.put("shareType", i11 + "");
            } else {
                map.put("pid", cfid + "");
            }
            map.put("version", C26108n.f100229c);
            this.f76953o.m85324g(map).observe(this, new C20959f());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: l5 */
    public final void m82761l5(Result result) {
        if (result.getStatus() == 1) {
            Resource resource = (Resource) result.getData();
            Resource resourceM85251D = C21586v.m85231G(this).m85251D("100000017", this.f76951m);
            if (resourceM85251D != null) {
                resource.setParent(resourceM85251D);
                resourceM85251D.getSubResource().add(0, resource);
                C21586v.m85231G(this).m85266U();
            }
            finish();
            return;
        }
        C6518a.m23606k(this, result.getMessage()).m23623s();
    }

    /* renamed from: n5 */
    public final void m82762n5(Result result) {
        if (result.getStatus() == 1) {
            C21586v.m85231G(this).m85289q0((Resource) result.getData(), new C20961h());
        } else {
            C6518a.m23606k(this, result.getMessage()).m23623s();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        MobclickAgent.onEvent(this, "createFolder");
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_resource_folder_editor);
        this.f76953o = (ResourceEditorViewModel) new ViewModelProvider(this).get(ResourceEditorViewModel.class);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f76950l = extras.getString("option");
            this.f76951m = extras.getString(f76938z);
            this.f76952n = extras.getString(f76931A);
        }
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f76939a = cToolbar;
        cToolbar.setOnActionClickListener(this.f76954p);
        if (m82764s5()) {
            this.f76939a.setTitle(C8207R.string.common_modify);
        } else {
            this.f76939a.setTitle(C8207R.string.public_new_folder);
        }
        EditText editText = (EditText) findViewById(C8207R.id.et_name);
        this.f76940b = editText;
        editText.requestFocus();
        this.f76940b.addTextChangedListener(this.f76956r);
        this.f76940b.setFilters(new InputFilter[]{new C20954a(16)});
        ImageView imageView = (ImageView) findViewById(C8207R.id.iv_clear);
        this.f76941c = imageView;
        imageView.setOnClickListener(this.f76955q);
        RadioGroup radioGroup = (RadioGroup) findViewById(C8207R.id.rg_public_state);
        this.f76942d = radioGroup;
        radioGroup.setOnCheckedChangeListener(this.f76957s);
        this.f76942d.setVisibility(8);
        View viewFindViewById = findViewById(C8207R.id.public_state);
        this.f76943e = viewFindViewById;
        viewFindViewById.setOnClickListener(this.f76955q);
        RadioButton radioButton = (RadioButton) findViewById(C8207R.id.rb_public);
        this.f76944f = radioButton;
        radioButton.setOnClickListener(this.f76955q);
        View viewFindViewById2 = findViewById(C8207R.id.private_state);
        this.f76945g = viewFindViewById2;
        viewFindViewById2.setOnClickListener(this.f76955q);
        RadioButton radioButton2 = (RadioButton) findViewById(C8207R.id.rb_private);
        this.f76946h = radioButton2;
        radioButton2.setOnClickListener(this.f76955q);
        View viewFindViewById3 = findViewById(C8207R.id.friends_state);
        this.f76947i = viewFindViewById3;
        viewFindViewById3.setOnClickListener(this.f76955q);
        RadioButton radioButton3 = (RadioButton) findViewById(C8207R.id.rb_friends);
        this.f76948j = radioButton3;
        radioButton3.setOnClickListener(this.f76955q);
        View viewFindViewById4 = findViewById(C8207R.id.loading_transparent);
        this.f76949k = viewFindViewById4;
        viewFindViewById4.setVisibility(8);
        if (m82763q5()) {
            Resource resourceM85251D = C21586v.m85231G(this).m85251D("100000017", this.f76951m);
            if (resourceM85251D == null || ((FolderInfo) resourceM85251D.getContents()).getCfid() == -1) {
                this.f76942d.setVisibility(0);
            }
            this.f76942d.check(C8207R.id.rb_public);
            this.f76941c.setVisibility(8);
        } else if (m82764s5()) {
            Resource resourceM85251D2 = C21586v.m85231G(this).m85251D("100000017", this.f76952n);
            if (resourceM85251D2 == null || resourceM85251D2.getCfid() == -1) {
                this.f76942d.setVisibility(0);
            }
            this.f76940b.setText(((FolderInfo) resourceM85251D2.getContents()).getFolderName());
            EditText editText2 = this.f76940b;
            editText2.setSelection(editText2.length());
            int shareType = ((FolderInfo) resourceM85251D2.getContents()).getShareType();
            if (shareType == 2) {
                this.f76942d.check(C8207R.id.rb_private);
            } else if (shareType == 3) {
                this.f76942d.check(C8207R.id.rb_friends);
            } else {
                this.f76942d.check(C8207R.id.rb_public);
            }
            this.f76941c.setVisibility(0);
        }
        m82757t5();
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
