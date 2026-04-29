package com.chaoxing.mobile.fanya.p229ui;

import ae.C0133a;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.Selection;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import ax.C2815a;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.manager.C8698c2;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.fanya.p229ui.CreateClassHelper;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.resource.C21097f;
import com.chaoxing.mobile.resource.CourseQrCode;
import com.chaoxing.mobile.resource.p246ui.CourseQrCodeActivity;
import com.chaoxing.mobile.resource.p246ui.ResourceSelectorFragment;
import com.chaoxing.mobile.study.course.AbstractC22114a;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeManager;
import com.chaoxing.mobile.webapp.jsprotocal.web.C23252g;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.webkit.WebLink;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.vivo.push.PushClientConstants;
import cu.C32300a;
import de.C32518b;
import de.C32535s;
import ge.C33346i;
import ie.C33960f;
import java.io.IOException;
import mh.C37748b;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;
import p746lm.InterfaceC37478d;
import p921rh.C39569b;
import p951t.C40111a;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CreateClassActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: o */
    public static final String f43824o = "CreateClassActivity";

    /* renamed from: p */
    public static final String f43825p = "https://kb.chaoxing.com/res/app/curriculum/classSpaceList.html?from=client";

    /* renamed from: a */
    public CToolbar f43826a;

    /* renamed from: b */
    public EditText f43827b;

    /* renamed from: c */
    public ImageView f43828c;

    /* renamed from: d */
    public TextView f43829d;

    /* renamed from: e */
    public View f43830e;

    /* renamed from: f */
    public String f43831f;

    /* renamed from: g */
    public String f43832g;

    /* renamed from: h */
    public String f43833h;

    /* renamed from: i */
    public String f43834i;

    /* renamed from: j */
    public int f43835j;

    /* renamed from: k */
    public CreateClassHelper f43836k;

    /* renamed from: l */
    public int f43837l = 50;

    /* renamed from: m */
    public TextWatcher f43838m = new C12792b();

    /* renamed from: n */
    public CToolbar.InterfaceC8173c f43839n = new C12793c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CreateClassActivity$a */
    public class C12791a extends AbstractC22114a<Result> {
        public C12791a(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CreateClassActivity$b */
    public class C12792b implements TextWatcher {
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable != null && editable.toString().length() > CreateClassActivity.this.f43837l) {
                int selectionEnd = Selection.getSelectionEnd(editable);
                CreateClassActivity.this.f43827b.setText(editable.toString().substring(0, CreateClassActivity.this.f43837l));
                Editable text = CreateClassActivity.this.f43827b.getText();
                if (selectionEnd > text.length()) {
                    selectionEnd = text.length();
                }
                Selection.setSelection(text, selectionEnd);
                CreateClassActivity createClassActivity = CreateClassActivity.this;
                C6518a.m23606k(createClassActivity, String.format("最多输入%s个文字", Integer.valueOf(createClassActivity.f43837l))).m23623s();
            } else if (C26117w.m106865q(editable.toString())) {
                CreateClassActivity.this.f43828c.setVisibility(8);
            } else {
                CreateClassActivity.this.f43828c.setVisibility(0);
            }
            CreateClassActivity.this.m49494A5();
        }

        public C12792b() {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CreateClassActivity$c */
    public class C12793c implements CToolbar.InterfaceC8173c {
        public C12793c() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == CreateClassActivity.this.f43826a.getLeftAction()) {
                CreateClassActivity.this.finish();
            } else if (view == CreateClassActivity.this.f43826a.getRightAction()) {
                C8162a.m31301a(CreateClassActivity.this.getCurrentFocus());
                CreateClassActivity.this.m49513q5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CreateClassActivity$d */
    public class C12794d implements Observer<C32518b<CourseBaseResponse>> {
        public C12794d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CreateClassActivity.this.f43830e.setVisibility(0);
                CreateClassActivity.this.f43826a.getRightAction().setEnabled(false);
                return;
            }
            if (apiResponse.m132376g()) {
                CreateClassActivity.this.f43830e.setVisibility(8);
                CourseBaseResponse courseBaseResponse = apiResponse.f125855c;
                if (courseBaseResponse != null) {
                    CreateClassActivity.this.m49514s5(courseBaseResponse);
                    return;
                } else {
                    C6518a.m23606k(CreateClassActivity.this, "建班失败").m23623s();
                    CreateClassActivity.this.f43826a.getRightAction().setEnabled(true);
                    return;
                }
            }
            if (apiResponse.m132373d()) {
                CreateClassActivity.this.f43830e.setVisibility(8);
                CreateClassActivity.this.f43826a.getRightAction().setEnabled(true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CreateClassActivity$e */
    public class C12795e extends AbstractC22114a<CourseBaseResponse> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.fanya.ui.CreateClassActivity$e$a */
        public class a extends C2815a<CourseBaseResponse> {
            public a() {
            }
        }

        public C12795e(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo25639c(String json) throws IOException {
            return (CourseBaseResponse) C0133a.m638c(json, new a().m2969g());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CreateClassActivity$f */
    public class C12796f implements Observer<C32518b<Result>> {
        public C12796f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                CreateClassActivity.this.f43830e.setVisibility(0);
                CreateClassActivity.this.f43826a.getRightAction().setEnabled(false);
                return;
            }
            if (apiResponse.m132376g()) {
                CreateClassActivity.this.f43830e.setVisibility(8);
                Result result = apiResponse.f125855c;
                if (result != null) {
                    CreateClassActivity.this.m49518w5(result);
                    return;
                } else {
                    C6518a.m23606k(CreateClassActivity.this, "建班失败").m23623s();
                    CreateClassActivity.this.f43826a.getRightAction().setEnabled(true);
                    return;
                }
            }
            if (apiResponse.m132373d()) {
                CreateClassActivity.this.f43830e.setVisibility(8);
                CreateClassActivity.this.f43826a.getRightAction().setEnabled(true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CreateClassActivity$g */
    public class C12797g extends AbstractC22114a<Result> {
        public C12797g(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CreateClassActivity$h */
    public class DialogInterfaceOnClickListenerC12798h implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC12798h() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            CreateClassActivity.this.m49516u5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CreateClassActivity$i */
    public class DialogInterfaceOnClickListenerC12799i implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f43849a;

        public DialogInterfaceOnClickListenerC12799i(final CustomerDialog val$dialog) {
            this.f43849a = val$dialog;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            this.f43849a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CreateClassActivity$j */
    public class C12800j implements Observer<C32518b<Result>> {
        public C12800j() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                CreateClassActivity.this.f43830e.setVisibility(0);
                CreateClassActivity.this.f43826a.getRightAction().setEnabled(false);
                return;
            }
            if (apiResponse.m132376g()) {
                CreateClassActivity.this.f43830e.setVisibility(8);
                Result result = apiResponse.f125855c;
                if (result != null) {
                    CreateClassActivity.this.m49519y5(result);
                    return;
                } else {
                    C6518a.m23606k(CreateClassActivity.this, "建班失败").m23623s();
                    CreateClassActivity.this.f43826a.getRightAction().setEnabled(true);
                    return;
                }
            }
            if (apiResponse.m132373d()) {
                CreateClassActivity.this.f43830e.setVisibility(8);
                CreateClassActivity.this.f43826a.getRightAction().setEnabled(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A5 */
    public void m49494A5() {
        if (this.f43827b.getText().length() > 0) {
            this.f43826a.getRightAction().setTextColor(Color.parseColor(WheelView.f45509w));
            this.f43826a.getRightAction().setEnabled(true);
        } else {
            this.f43826a.getRightAction().setTextColor(Color.parseColor("#999999"));
            this.f43826a.getRightAction().setEnabled(false);
        }
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.topBar);
        this.f43826a = cToolbar;
        cToolbar.getRightAction().setVisibility(0);
        this.f43826a.setOnActionClickListener(this.f43839n);
        EditText editText = (EditText) findViewById(C8207R.id.et_class_name);
        this.f43827b = editText;
        editText.requestFocus();
        ImageView imageView = (ImageView) findViewById(C8207R.id.iv_delete);
        this.f43828c = imageView;
        imageView.setVisibility(8);
        this.f43829d = (TextView) findViewById(C8207R.id.tv_connect_class_space);
        View viewFindViewById = findViewById(C8207R.id.loading_transparent);
        this.f43830e = viewFindViewById;
        viewFindViewById.setVisibility(8);
        if (!C26117w.m106867s(this.f43834i)) {
            this.f43826a.getTitleView().setText(this.f43834i);
        } else if (this.f43832g == null) {
            this.f43826a.getTitleView().setText(C8207R.string.create_class_title);
        } else {
            this.f43826a.getTitleView().setText(C8207R.string.course_edit_class_name);
        }
        if (this.f43832g == null) {
            this.f43826a.getRightAction().setText(C8207R.string.course_teacher_new_class_ok);
        } else {
            this.f43826a.getRightAction().setText(C8207R.string.commen_Save);
            this.f43827b.setText(this.f43833h);
            if (!C26117w.m106867s(this.f43833h)) {
                this.f43827b.setSelection(this.f43833h.length());
            }
        }
        this.f43828c.setOnClickListener(this);
        this.f43827b.addTextChangedListener(this.f43838m);
        m49494A5();
        m49511C5();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x5 */
    public void m49510x5() {
        String strTrim = this.f43827b.getText().toString().trim();
        if (C26117w.m106865q(strTrim)) {
            C6518a.m23606k(this, "请输入班级名称").m23623s();
        } else {
            ((InterfaceC37478d) new C33346i().m135176k(new C12791a(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.r0
                @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
                /* renamed from: a */
                public final void mo25642a() {
                    this.f45280a.m49510x5();
                }
            })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154202z1(this.f43831f, this.f43832g, strTrim, "1").observe(this, new C12800j());
        }
    }

    /* renamed from: C5 */
    public final void m49511C5() {
        this.f43829d.setText("关联班级空间");
        this.f43829d.setVisibility(this.f43832g == null ? 0 : 8);
        this.f43829d.setOnClickListener(this);
    }

    /* renamed from: E5 */
    public final void m49512E5(String message) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(message);
        customerDialog.m24867L(C8207R.string.confirm, new DialogInterfaceOnClickListenerC12798h());
        customerDialog.m24862G(C8207R.string.cancel, new DialogInterfaceOnClickListenerC12799i(customerDialog));
        customerDialog.show();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        CreateClassHelper createClassHelper = this.f43836k;
        if (createClassHelper != null) {
            createClassHelper.m49531e();
        }
        super.onDestroy();
    }

    @Override // com.chaoxing.library.app.BaseActivity, com.chaoxing.library.app.InterfaceC8100a
    public boolean onReceiveMessage(int what, Bundle message) {
        if (message != null) {
            try {
                JSONObject jSONObject = new JSONObject(message.getString("value"));
                if (C23252g.f85756M.equals(jSONObject.optString("typeflag"))) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(C39569b.a.f143600m);
                    if (jSONObjectOptJSONObject == null) {
                        return true;
                    }
                    String strOptString = jSONObjectOptJSONObject.optString("chatId");
                    String strOptString2 = jSONObjectOptJSONObject.optString(PushClientConstants.TAG_CLASS_NAME);
                    if (C33960f.m137127c(strOptString)) {
                        strOptString = "";
                    }
                    if (C33960f.m137127c(strOptString2)) {
                        strOptString2 = "";
                    }
                    m49517v5(strOptString, strOptString2);
                    return true;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return super.onReceiveMessage(what, message);
    }

    /* renamed from: q5 */
    public final void m49513q5() {
        String strTrim = this.f43827b.getText().toString().trim();
        if (C26117w.m106865q(strTrim)) {
            C6518a.m23606k(this, getString(C8207R.string.class_name_empty)).m23623s();
        } else if (C26117w.m106852d(this.f43833h, strTrim)) {
            finish();
        } else {
            ((InterfaceC37478d) new C33346i().m135176k(new C12795e(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.q0
                @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
                /* renamed from: a */
                public final void mo25642a() {
                    this.f45276a.m49516u5();
                }
            })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154197y(this.f43831f, strTrim).observe(this, new C12794d());
        }
    }

    /* renamed from: t5 */
    public final void m49515t5() {
        WebLink webLink = new WebLink();
        webLink.setUrl(f43825p);
        webLink.setToolbarType(2);
        C32300a.m131644a().m131646b().mo4595a(this, webLink);
    }

    /* renamed from: u5 */
    public final void m49516u5() {
        String strTrim = this.f43827b.getText().toString().trim();
        if (C26117w.m106865q(strTrim)) {
            C6518a.m23606k(this, "请输入班级名称").m23623s();
        } else {
            ((InterfaceC37478d) new C33346i().m135176k(new C12797g(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.s0
                @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
                /* renamed from: a */
                public final void mo25642a() {
                    this.f45283a.m49516u5();
                }
            })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154122Y0(this.f43831f, strTrim, C40111a.f146200j).observe(this, new C12796f());
        }
    }

    /* renamed from: v5 */
    public final void m49517v5(String chatId, final String className) {
        CreateClassHelper createClassHelper = this.f43836k;
        if (createClassHelper != null) {
            createClassHelper.m49530d(this.f43831f, chatId, className, new CreateClassHelper.InterfaceC12802b() { // from class: com.chaoxing.mobile.fanya.ui.t0
                @Override // com.chaoxing.mobile.fanya.p229ui.CreateClassHelper.InterfaceC12802b
                /* renamed from: a */
                public final void mo49533a(Result result) {
                    CreateClassActivity.m49495T4(this.f45287a, className, result);
                }
            });
        }
    }

    /* renamed from: z5 */
    public final void m49520z5(String clazzId, String clazzName, CourseQrCode qrCode) {
        Intent intent = new Intent(this, (Class<?>) CourseQrCodeActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("courseid", this.f43831f);
        bundle.putString("clazzid", clazzId);
        bundle.putString("clazzName", clazzName);
        bundle.putParcelable("ClassQRCode", qrCode);
        bundle.putInt("from", 1);
        bundle.putInt(ResourceSelectorFragment.f79081U, this.f43835j);
        intent.putExtras(bundle);
        startActivity(intent);
        finish();
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m49495T4(CreateClassActivity createClassActivity, String str, Result result) {
        createClassActivity.getClass();
        if (result != null) {
            if (result.getStatus() == 1) {
                Activity activityM30980n = C8104e.m30969l().m30980n();
                if ((activityM30980n instanceof WebAppViewerActivity) && !activityM30980n.isFinishing()) {
                    activityM30980n.finish();
                }
                if (result.getData() instanceof Clazz) {
                    EventBus.getDefault().post(new C37748b(((Clazz) result.getData()).f23564id, str));
                }
                createClassActivity.onBackPressed();
                return;
            }
            C6518a.m23606k(createClassActivity, result.getMessage()).m23623s();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f43828c) {
            this.f43827b.setText("");
        } else if (view == this.f43829d) {
            m49515t5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.layout_create_class);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f43831f = extras.getString("courseid");
            this.f43832g = extras.getString("clazzid");
            this.f43833h = extras.getString("clazzname");
            this.f43834i = extras.getString("title");
            this.f43835j = extras.getInt(ResourceSelectorFragment.f79081U);
        }
        if (this.f43831f == null) {
            finish();
        }
        this.f43836k = new CreateClassHelper();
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

    /* renamed from: s5 */
    public final void m49514s5(CourseBaseResponse data) {
        if (data.isStatus()) {
            if (this.f43832g == null) {
                m49516u5();
                return;
            } else {
                m49510x5();
                return;
            }
        }
        String msg = data.getMsg();
        if (C26117w.m106865q(msg)) {
            msg = getString(C8207R.string.class_name_exit_tip);
        }
        C6518a.m23606k(this, msg).m23623s();
        this.f43826a.getRightAction().setEnabled(true);
    }

    /* renamed from: w5 */
    public final void m49518w5(Result data) {
        String rawData = data.getRawData();
        String str = "建班失败";
        if (C26117w.m106865q(rawData)) {
            String message = data.getMessage();
            if (!C26117w.m106865q(message)) {
                str = message;
            }
            C6518a.m23606k(this, str).m23623s();
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            if (jSONObject.optBoolean("status")) {
                String strOptString = jSONObject.optString("clazzId");
                String strOptString2 = jSONObject.optString("clazzName");
                CourseQrCode courseQrCode = new CourseQrCode();
                courseQrCode.setId(strOptString);
                courseQrCode.setInvitecode(jSONObject.optString(InviteCodeManager.f81663c));
                courseQrCode.setCls2dbcurl(jSONObject.optString("cls2DBCUrl"));
                C21097f.m83252H().m83271K(this, this);
                m49520z5(strOptString, strOptString2, courseQrCode);
                return;
            }
            String strOptString3 = jSONObject.optString("msg");
            if (!C26117w.m106865q(strOptString3)) {
                str = strOptString3;
            }
            C6518a.m23606k(this, str).m23623s();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: y5 */
    public final void m49519y5(Result data) {
        String rawData = data.getRawData();
        if (C26117w.m106865q(rawData)) {
            String message = data.getMessage();
            if (C26117w.m106865q(message)) {
                message = getString(C8207R.string.edit_class_name_fail);
            }
            C6518a.m23606k(this, message).m23623s();
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            if (jSONObject.optBoolean("status")) {
                Intent intent = new Intent();
                String strTrim = this.f43827b.getText().toString().trim();
                intent.putExtra("clazzid", this.f43832g);
                intent.putExtra("clazzname", strTrim);
                setResult(-1, intent);
                EventBus.getDefault().post(new C13224v0(this.f43832g, strTrim));
                C8698c2.m32992l(this).m33009s(this.f43831f);
                C6335d.m22919d().m23008u().mo22909i(f43824o, "editClassNameFinish= " + this.f43832g);
                C21097f.m83252H().m83271K(this, this);
                finish();
                return;
            }
            String strOptString = jSONObject.optString("msg");
            if (C26117w.m106865q(strOptString)) {
                strOptString = getString(C8207R.string.edit_class_name_fail);
            }
            C6518a.m23606k(this, strOptString).m23623s();
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }
}
