package com.chaoxing.mobile.fanya.p229ui;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioGroup;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.ClassPPT;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.resource.p246ui.ResourceSelectorFragment;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import java.io.IOException;
import jm.C35163c;
import okhttp3.ResponseBody;
import org.greenrobot.eventbus.EventBus;
import p1063wv.C41243d;
import p514df.C32541b0;
import p746lm.InterfaceC37478d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CreatePptFolderActivity extends BaseActivity {

    /* renamed from: q */
    public static final int f43870q = 0;

    /* renamed from: r */
    public static final int f43871r = 1;

    /* renamed from: s */
    public static final int f43872s = 2;

    /* renamed from: t */
    public static final int f43873t = 0;

    /* renamed from: a */
    public CToolbar f43874a;

    /* renamed from: b */
    public EditText f43875b;

    /* renamed from: c */
    public ImageView f43876c;

    /* renamed from: d */
    public RadioGroup f43877d;

    /* renamed from: e */
    public View f43878e;

    /* renamed from: f */
    public View f43879f;

    /* renamed from: g */
    public View f43880g;

    /* renamed from: h */
    public int f43881h;

    /* renamed from: j */
    public ClassPPT f43883j;

    /* renamed from: k */
    public ClassPPT f43884k;

    /* renamed from: l */
    public Course f43885l;

    /* renamed from: m */
    public int f43886m;

    /* renamed from: i */
    public int f43882i = 0;

    /* renamed from: n */
    public TextWatcher f43887n = new C12805a();

    /* renamed from: o */
    public View.OnClickListener f43888o = new ViewOnClickListenerC12806b();

    /* renamed from: p */
    public CToolbar.InterfaceC8173c f43889p = new C12807c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CreatePptFolderActivity$a */
    public class C12805a implements TextWatcher {
        public C12805a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            int length = editable.toString().trim().length();
            if (length > 50) {
                CreatePptFolderActivity.this.f43875b.setText(editable.toString().substring(0, 50));
                CreatePptFolderActivity.this.f43875b.setSelection(50);
                C6518a.m23606k(CreatePptFolderActivity.this, "最多输入50个字哦").m23623s();
            }
            CreatePptFolderActivity.this.m49554q5();
            if (length > 0) {
                CreatePptFolderActivity.this.f43876c.setVisibility(0);
            } else {
                CreatePptFolderActivity.this.f43876c.setVisibility(8);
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
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.CreatePptFolderActivity$b */
    public class ViewOnClickListenerC12806b implements View.OnClickListener {
        public ViewOnClickListenerC12806b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11 == CreatePptFolderActivity.this.f43876c) {
                CreatePptFolderActivity.this.f43875b.setText("");
            } else if (v11.getId() == C8207R.id.private_state) {
                CreatePptFolderActivity.this.f43877d.check(C8207R.id.rb_private);
                CreatePptFolderActivity.this.f43882i = 2;
                C35163c.m139595W();
            } else if (v11.getId() == C8207R.id.share_state) {
                CreatePptFolderActivity.this.f43877d.check(C8207R.id.rb_share);
                CreatePptFolderActivity.this.f43882i = 0;
                C35163c.m139596X();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CreatePptFolderActivity$c */
    public class C12807c implements CToolbar.InterfaceC8173c {
        public C12807c() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == CreatePptFolderActivity.this.f43874a.getLeftAction()) {
                CreatePptFolderActivity.this.onBackPressed();
            } else if (view == CreatePptFolderActivity.this.f43874a.getRightAction()) {
                CreatePptFolderActivity.this.m49555s5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CreatePptFolderActivity$d */
    public class C12808d implements Observer<C32518b<CourseBaseResponse<ClassPPT>>> {
        public C12808d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse<ClassPPT>> apiResponse) {
            if (apiResponse.m132375f()) {
                CreatePptFolderActivity.this.f43880g.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CreatePptFolderActivity.this.m49558l5(apiResponse);
                CreatePptFolderActivity.this.f43880g.setVisibility(8);
            } else if (apiResponse.m132373d()) {
                CreatePptFolderActivity.this.f43880g.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CreatePptFolderActivity$e */
    public class C12809e extends AbstractC33340c<CourseBaseResponse<ClassPPT>> {
        public C12809e() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse<ClassPPT> mo879a(ResponseBody responseBody) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(responseBody.string(), CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CreatePptFolderActivity$f */
    public class C12810f implements Observer<C32518b<CourseBaseResponse<ClassPPT>>> {
        public C12810f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse<ClassPPT>> apiResponse) {
            if (apiResponse.m132375f()) {
                CreatePptFolderActivity.this.f43880g.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CreatePptFolderActivity.this.m49558l5(apiResponse);
                CreatePptFolderActivity.this.f43880g.setVisibility(8);
            } else if (apiResponse.m132373d()) {
                CreatePptFolderActivity.this.f43880g.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CreatePptFolderActivity$g */
    public class C12811g extends AbstractC33340c<CourseBaseResponse<ClassPPT>> {
        public C12811g() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse<ClassPPT> mo879a(ResponseBody responseBody) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(responseBody.string(), CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CreatePptFolderActivity$h */
    public class C12812h implements Observer<C32518b<CourseBaseResponse<ClassPPT>>> {

        /* renamed from: a */
        public final /* synthetic */ String f43897a;

        public C12812h(final String val$name) {
            this.f43897a = val$name;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse<ClassPPT>> apiResponse) {
            if (apiResponse.m132375f()) {
                CreatePptFolderActivity.this.f43880g.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CreatePptFolderActivity.this.m49559n5(apiResponse, this.f43897a);
                CreatePptFolderActivity.this.f43880g.setVisibility(8);
            } else if (apiResponse.m132373d()) {
                CreatePptFolderActivity.this.f43880g.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CreatePptFolderActivity$i */
    public class C12813i extends AbstractC33340c<CourseBaseResponse<ClassPPT>> {
        public C12813i() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse<ClassPPT> mo879a(ResponseBody responseBody) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(responseBody.string(), CourseBaseResponse.class);
        }
    }

    /* renamed from: i5 */
    private void m49553i5() {
        String str;
        String strTrim = this.f43875b.getText().toString().trim();
        if (C26117w.m106867s(strTrim)) {
            C6518a.m23606k(this, "请输入文件夹名称").m23623s();
            return;
        }
        InterfaceC37478d interfaceC37478d = (InterfaceC37478d) C32535s.m132429a().m135176k(new C12809e()).m135168c("https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class);
        String str2 = this.f43885l.f23564id;
        int i11 = this.f43882i;
        if (this.f43883j == null) {
            str = "0";
        } else {
            str = this.f43883j.getAid() + "";
        }
        interfaceC37478d.m154057A1(str2, strTrim, i11, str).observe(this, new C12808d());
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolBar);
        this.f43874a = cToolbar;
        cToolbar.setOnActionClickListener(this.f43889p);
        EditText editText = (EditText) findViewById(C8207R.id.et_name);
        this.f43875b = editText;
        editText.requestFocus();
        this.f43875b.setHint(getResources().getString(C8207R.string.rename_cloud_folder));
        if (this.f43881h == 0) {
            this.f43874a.getTitleView().setText(getResources().getString(C8207R.string.create_folder));
        } else {
            this.f43874a.getTitleView().setText(getResources().getString(C8207R.string.common_modify));
            this.f43875b.setText(this.f43884k.getTitle());
            EditText editText2 = this.f43875b;
            editText2.setSelection(editText2.getText().length());
            this.f43882i = this.f43884k.getShareType();
        }
        ImageView imageView = (ImageView) findViewById(C8207R.id.iv_clear);
        this.f43876c = imageView;
        imageView.setOnClickListener(this.f43888o);
        View viewFindViewById = findViewById(C8207R.id.pbWait);
        this.f43880g = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f43877d = (RadioGroup) findViewById(C8207R.id.rg_public_state);
        this.f43878e = findViewById(C8207R.id.private_state);
        View viewFindViewById2 = findViewById(C8207R.id.share_state);
        this.f43879f = viewFindViewById2;
        viewFindViewById2.setOnClickListener(this.f43888o);
        this.f43878e.setOnClickListener(this.f43888o);
        ClassPPT classPPT = this.f43883j;
        if (classPPT == null || classPPT.getShareType() != 2) {
            this.f43877d.setVisibility(0);
        } else {
            this.f43877d.setVisibility(8);
            this.f43882i = 2;
        }
        if (this.f43882i == 0) {
            this.f43877d.check(C8207R.id.rb_share);
        } else {
            this.f43877d.check(C8207R.id.rb_private);
        }
        this.f43875b.addTextChangedListener(this.f43887n);
        m49554q5();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q5 */
    public void m49554q5() {
        this.f43874a.getRightAction().setText(C8207R.string.finish);
        if (this.f43875b.getText().length() > 0) {
            this.f43874a.getRightAction().setTextColor(Color.parseColor(WheelView.f45509w));
            this.f43874a.getRightAction().setVisibility(0);
            this.f43876c.setVisibility(0);
            this.f43874a.getRightAction().setEnabled(true);
            return;
        }
        this.f43874a.getRightAction().setTextColor(Color.parseColor("#999999"));
        this.f43874a.getRightAction().setVisibility(0);
        this.f43876c.setVisibility(8);
        this.f43874a.getRightAction().setEnabled(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s5 */
    public void m49555s5() {
        if (this.f43881h == 0) {
            m49553i5();
        } else {
            m49557j5();
        }
    }

    /* renamed from: j5 */
    public final void m49557j5() {
        String str;
        String strTrim = this.f43875b.getText().toString().trim();
        if (C26117w.m106867s(strTrim)) {
            C6518a.m23606k(this, "请输入文件夹名称").m23623s();
            return;
        }
        InterfaceC37478d interfaceC37478d = (InterfaceC37478d) C32535s.m132429a().m135176k(new C12813i()).m135168c("https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class);
        String str2 = this.f43884k.getAid() + "";
        int i11 = this.f43882i;
        if (this.f43883j == null) {
            str = "0";
        } else {
            str = this.f43883j.getAid() + "";
        }
        interfaceC37478d.m154139e1(str2, i11, str, strTrim).observe(this, new C12812h(strTrim));
    }

    /* renamed from: l5 */
    public final void m49558l5(C32518b<CourseBaseResponse<ClassPPT>> apiResponse) {
        if (apiResponse.f125855c.getResult() != 1) {
            C6518a.m23606k(this, apiResponse.f125855c.getErrorMsg()).m23623s();
            return;
        }
        EventBus.getDefault().post(new C32541b0(this.f43883j));
        finish();
        C6518a.m23606k(this, apiResponse.f125855c.getMsg()).m23623s();
    }

    /* renamed from: n5 */
    public final void m49559n5(C32518b<CourseBaseResponse<ClassPPT>> apiResponse, String name) {
        if (apiResponse.f125855c.getResult() != 1) {
            C6518a.m23606k(this, apiResponse.f125855c.getErrorMsg()).m23623s();
            return;
        }
        this.f43884k.setShareType(this.f43882i);
        this.f43884k.setTitle(name);
        Intent intent = new Intent();
        intent.putExtra("folder", this.f43884k);
        setResult(-1, intent);
        finish();
        C6518a.m23606k(this, apiResponse.f125855c.getMsg()).m23623s();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: h5 */
    public final void m49556h5(String name) {
        String str;
        InterfaceC37478d interfaceC37478d = (InterfaceC37478d) C32535s.m132429a().m135176k(new C12811g()).m135168c("https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class);
        String str2 = this.f43885l.f23564id;
        int i11 = this.f43882i;
        if (this.f43883j == null) {
            str = "0";
        } else {
            str = this.f43883j.getAid() + "";
        }
        interfaceC37478d.m154057A1(str2, name, i11, str).observe(this, new C12810f());
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_create_ppt_folder);
        this.f43881h = getIntent().getIntExtra("mode", 0);
        this.f43886m = getIntent().getIntExtra(ResourceSelectorFragment.f79081U, ClassPPTFragment.f42943U);
        this.f43883j = (ClassPPT) getIntent().getParcelableExtra("folder");
        this.f43884k = (ClassPPT) getIntent().getParcelableExtra("editItem");
        this.f43885l = (Course) getIntent().getParcelableExtra("course");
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
