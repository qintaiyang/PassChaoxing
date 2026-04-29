package com.chaoxing.mobile.resource.p246ui;

import android.content.ClipData;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.load.engine.AbstractC5467h;
import com.bumptech.glide.request.C5576h;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.aphone.C6932e;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.p229ui.ClassTaskActivity;
import com.chaoxing.mobile.fanya.p229ui.CreateClassActivity;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.mobile.resource.CourseQrCode;
import com.chaoxing.mobile.resource.Resource;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import de.C32535s;
import ge.C33346i;
import ie.C33960f;
import mh.C37748b;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p540e9.C32778a;
import p746lm.InterfaceC37478d;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CourseQrCodeActivity extends BaseActivity {

    /* renamed from: A */
    public static final int f78383A = 3;

    /* renamed from: B */
    public static final int f78384B = 30583;

    /* renamed from: C */
    public static final int f78385C = 65280;

    /* renamed from: x */
    public static final int f78386x = 0;

    /* renamed from: y */
    public static final int f78387y = 1;

    /* renamed from: z */
    public static final int f78388z = 2;

    /* renamed from: a */
    public Button f78389a;

    /* renamed from: b */
    public Button f78390b;

    /* renamed from: c */
    public Button f78391c;

    /* renamed from: d */
    public TextView f78392d;

    /* renamed from: e */
    public TextView f78393e;

    /* renamed from: f */
    public RelativeLayout f78394f;

    /* renamed from: g */
    public ImageView f78395g;

    /* renamed from: h */
    public View f78396h;

    /* renamed from: i */
    public TextView f78397i;

    /* renamed from: j */
    public Resource f78398j;

    /* renamed from: k */
    public CourseQrCode f78399k;

    /* renamed from: m */
    public String f78401m;

    /* renamed from: n */
    public String f78402n;

    /* renamed from: o */
    public String f78403o;

    /* renamed from: p */
    public Course f78404p;

    /* renamed from: r */
    public TextView f78406r;

    /* renamed from: s */
    public TextView f78407s;

    /* renamed from: t */
    public View f78408t;

    /* renamed from: u */
    public TextView f78409u;

    /* renamed from: v */
    public int f78410v;

    /* renamed from: l */
    public Handler f78400l = new Handler();

    /* renamed from: q */
    public int f78405q = 0;

    /* renamed from: w */
    public View.OnClickListener f78411w = new ViewOnClickListenerC21325c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.CourseQrCodeActivity$a */
    public class C21323a implements Observer<Course> {
        public C21323a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Course course) {
            if (course != null) {
                CourseQrCodeActivity.this.f78404p = course;
                if (CourseQrCodeActivity.this.f78405q == 2 || CourseQrCodeActivity.this.f78405q == 3) {
                    return;
                }
                CourseQrCodeActivity.this.f78392d.setText(CourseQrCodeActivity.this.f78404p.name);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.CourseQrCodeActivity$b */
    public class C21324b implements Observer<C32518b<DataModel<CourseQrCode>>> {
        public C21324b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<CourseQrCode>> apiResponse) {
            if (apiResponse.m132375f()) {
                CourseQrCodeActivity.this.f78396h.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CourseQrCodeActivity.this.f78396h.setVisibility(8);
                DataModel<CourseQrCode> dataModel = apiResponse.f125855c;
                if (dataModel != null) {
                    CourseQrCodeActivity.this.m84177x5(dataModel.getData());
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CourseQrCodeActivity.this.f78396h.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.CourseQrCodeActivity$c */
    public class ViewOnClickListenerC21325c implements View.OnClickListener {
        public ViewOnClickListenerC21325c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            int id2 = view.getId();
            if (id2 == C8207R.id.btnLeft) {
                CourseQrCodeActivity.this.onBackPressed();
            } else if (id2 == C8207R.id.btnRight) {
                CourseQrCodeActivity.this.m84149I5();
            } else if (id2 == C8207R.id.btn_finish) {
                if (CourseQrCodeActivity.this.f78405q == 1) {
                    EventBus.getDefault().post(new C37748b(CourseQrCodeActivity.this.f78402n, CourseQrCodeActivity.this.f78403o));
                    if (CourseQrCodeActivity.this.f78410v == 30583) {
                        CourseQrCodeActivity.this.m84172E5();
                    } else {
                        CourseQrCodeActivity.this.finish();
                    }
                } else if (CourseQrCodeActivity.this.f78405q == 2 || CourseQrCodeActivity.this.f78405q == 3) {
                    CourseQrCodeActivity.this.m84171C5();
                } else {
                    CourseQrCodeActivity.this.m84176w5();
                }
            } else if (id2 == C8207R.id.tv_invite_code) {
                CourseQrCodeActivity.this.m84175u5();
            } else if (id2 == C8207R.id.tvEditName) {
                CourseQrCodeActivity.this.m84168v5();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.CourseQrCodeActivity$d */
    public class C21326d extends Thread {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.ui.CourseQrCodeActivity$d$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ byte[] val$ss;

            public a(final byte[] val$ss) {
                this.val$ss = val$ss;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (CourseQrCodeActivity.this.isFinishing()) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                ComponentCallbacks2C5403c.m17357H(CourseQrCodeActivity.this).mo17582U(C5576h.m18358Y0(AbstractC5467h.f16002b).mo18272H0(true)).mo17510l(this.val$ss).m17547m1(CourseQrCodeActivity.this.f78395g);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C21326d() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            if (CourseQrCodeActivity.this.isFinishing()) {
                return;
            }
            try {
                CourseQrCodeActivity.this.f78400l.post(new a(C26107m.m106673f(CourseQrCodeActivity.this.f78399k.getCls2dbcurl())));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: H5 */
    private void m84148H5() {
        new C21326d().start();
        this.f78393e.setText(this.f78399k.getInvitecode());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I5 */
    public void m84149I5() {
        CourseQrCode courseQrCode = this.f78399k;
        if (courseQrCode == null) {
            return;
        }
        C13449m.m51832V(this, this.f78404p, courseQrCode);
    }

    private void initView() {
        this.f78392d = (TextView) findViewById(C8207R.id.tvTitle);
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f78389a = button;
        button.setVisibility(0);
        this.f78389a.setOnClickListener(this.f78411w);
        Button button2 = (Button) findViewById(C8207R.id.btnRight);
        this.f78390b = button2;
        button2.setCompoundDrawablesWithIntrinsicBounds(C25727R.drawable.group_shared, 0, 0, 0);
        this.f78390b.setOnClickListener(this.f78411w);
        this.f78390b.setVisibility(0);
        Button button3 = (Button) findViewById(C8207R.id.btn_finish);
        this.f78391c = button3;
        button3.setOnClickListener(this.f78411w);
        TextView textView = (TextView) findViewById(C8207R.id.tv_invite_code);
        this.f78393e = textView;
        textView.setOnClickListener(this.f78411w);
        this.f78395g = (ImageView) findViewById(C8207R.id.ivQRCode);
        this.f78396h = findViewById(C8207R.id.loading);
        this.f78397i = (TextView) findViewById(C8207R.id.tvCreateTip);
        this.f78406r = (TextView) findViewById(C8207R.id.tvClassName);
        TextView textView2 = (TextView) findViewById(C8207R.id.tvEditName);
        this.f78407s = textView2;
        textView2.setOnClickListener(this.f78411w);
        this.f78406r.setVisibility(8);
        this.f78407s.setVisibility(8);
        View viewFindViewById = findViewById(C8207R.id.rl_edit_class_name);
        this.f78408t = viewFindViewById;
        int i11 = this.f78405q;
        if (i11 == 1 || i11 == 2 || i11 == 3) {
            viewFindViewById.setVisibility(8);
        } else {
            viewFindViewById.setVisibility(0);
        }
        this.f78409u = (TextView) findViewById(C8207R.id.tv_invite_tips);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v5 */
    public void m84168v5() {
        Intent intent = new Intent(this, (Class<?>) CreateClassActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("courseid", this.f78404p.f23564id);
        bundle.putString("clazzid", this.f78402n);
        bundle.putString("clazzname", this.f78403o);
        bundle.putString("title", getString(C8207R.string.teacher_class_name));
        intent.putExtras(bundle);
        startActivityForResult(intent, 65280);
    }

    /* renamed from: z5 */
    private void m84169z5() {
        this.f78409u.setText(getResources().getString(C8207R.string.class_code));
        int i11 = this.f78405q;
        if (i11 == 1) {
            if (!C33960f.m137129e(this.f78403o)) {
                this.f78392d.setText(this.f78403o);
            }
            if (this.f78399k != null) {
                m84148H5();
                this.f78390b.setVisibility(0);
            } else {
                this.f78390b.setVisibility(8);
            }
            this.f78392d.setText(this.f78403o);
            this.f78397i.setText(C8207R.string.create_class_success);
            if (C33960f.m137129e(this.f78403o)) {
                return;
            }
            this.f78407s.setText(this.f78403o);
            this.f78406r.setVisibility(0);
            this.f78407s.setVisibility(0);
            return;
        }
        if (i11 != 2 && i11 != 3) {
            m84170A5();
            if (C33960f.m137129e(this.f78403o)) {
                return;
            }
            this.f78407s.setText(this.f78403o);
            this.f78406r.setVisibility(0);
            this.f78407s.setVisibility(0);
            return;
        }
        this.f78409u.setText("邀请码： ");
        this.f78392d.setText("群组");
        if (this.f78399k != null) {
            m84148H5();
            this.f78390b.setVisibility(0);
        } else {
            this.f78390b.setVisibility(8);
        }
        this.f78397i.setText(C8207R.string.create_course_group_success);
        if (C33960f.m137129e(this.f78403o)) {
            return;
        }
        this.f78407s.setText(this.f78403o);
        this.f78406r.setVisibility(0);
        this.f78407s.setVisibility(0);
    }

    /* renamed from: A5 */
    public final void m84170A5() {
        ((InterfaceC37478d) new C33346i().m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154055A(this.f78401m, this.f78402n, "").observe(this, new C21324b());
    }

    /* renamed from: C5 */
    public final void m84171C5() {
        Clazz clazz = new Clazz();
        clazz.f23564id = this.f78402n;
        clazz.name = this.f78403o;
    }

    /* renamed from: E5 */
    public final void m84172E5() {
        String str = this.f78402n;
        Course course = this.f78404p;
        ClassTaskActivity.m48709e8(this, str, course != null ? course.f23564id : "", course != null ? course.name : "", 2);
    }

    /* renamed from: F5 */
    public final void m84173F5() {
        String content = this.f78398j.getContent();
        if (C26117w.m106867s(content)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(content);
            String strOptString = jSONObject.optString("clazzName");
            String strOptString2 = jSONObject.optString("clazzId");
            if (C26117w.m106867s(strOptString2)) {
                return;
            }
            this.f78403o = strOptString;
            this.f78402n = strOptString2;
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: G5 */
    public final Result m84174G5(String rawData) {
        Result result = new Result();
        result.setRawData(rawData);
        if (C26117w.m106865q(rawData)) {
            return result;
        }
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(rawData).optJSONArray("data");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                result.setStatus(0);
                result.setMessage("获取课程二维码出错");
                return result;
            }
            CourseQrCode courseQrCode = (CourseQrCode) C41243d.m166798a().m107935r(jSONArrayOptJSONArray.get(0).toString(), CourseQrCode.class);
            result.setStatus(1);
            result.setData(courseQrCode);
            return result;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return result;
        }
    }

    /* renamed from: w5 */
    public final void m84176w5() {
        new C21234p().m83857i(this, this, this.f78398j);
        finish();
    }

    /* renamed from: x5 */
    public final void m84177x5(CourseQrCode data) {
        if (data == null) {
            this.f78390b.setVisibility(8);
            return;
        }
        this.f78399k = data;
        m84148H5();
        this.f78390b.setVisibility(0);
    }

    /* renamed from: y5 */
    public final void m84178y5() {
        C6932e.m25628j(this, this.f78401m, new C21323a());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Clazz clazz;
        if (requestCode == 65280 && resultCode == -1 && data != null && (clazz = (Clazz) data.getParcelableExtra("clazz")) != null) {
            this.f78407s.setText(clazz.name);
            this.f78392d.setText(clazz.name);
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Resource resource;
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_course_qr_code);
        Intent intent = getIntent();
        if (intent != null) {
            this.f78398j = (Resource) intent.getParcelableExtra("resource");
            this.f78405q = intent.getIntExtra("from", 0);
            this.f78410v = intent.getIntExtra(ResourceSelectorFragment.f79081U, -1);
            int i11 = this.f78405q;
            if (i11 == 1 || i11 == 2 || i11 == 3) {
                this.f78402n = intent.getStringExtra("clazzid");
                this.f78401m = intent.getStringExtra("courseid");
                this.f78403o = intent.getStringExtra("clazzName");
                this.f78399k = (CourseQrCode) intent.getParcelableExtra("ClassQRCode");
            }
        }
        if (this.f78405q != 1 && (resource = this.f78398j) != null && !C26117w.m106865q(resource.getContent())) {
            this.f78401m = ((Course) this.f78398j.getContents()).f23564id;
            m84173F5();
        }
        if (C33960f.m137129e(this.f78401m)) {
            finish();
        }
        m84178y5();
        initView();
        m84169z5();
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

    /* renamed from: u5 */
    public final void m84175u5() {
        C32778a.m133243c(this).m133251i(ClipData.newPlainText(null, this.f78393e.getText().toString()));
        C6518a.m23605j(this, C8207R.string.copy_tip).m23623s();
    }
}
