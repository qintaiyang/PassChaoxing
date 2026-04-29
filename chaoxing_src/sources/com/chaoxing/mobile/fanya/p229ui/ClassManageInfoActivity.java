package com.chaoxing.mobile.fanya.p229ui;

import ae.C0133a;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import ax.C2815a;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.load.engine.AbstractC5467h;
import com.bumptech.glide.request.C5576h;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.aphone.C6934g;
import com.chaoxing.fanya.aphone.view.DialogC7400c;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.model.ClassManageInfo;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.fanya.model.WeiXinSetting;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.p230ui.TopicImageViewerActivity;
import com.chaoxing.mobile.resource.CourseQrCode;
import com.chaoxing.mobile.study.course.AbstractC22114a;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.mobile.study.model.Data;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26117w;
import com.kyleduo.switchbutton.SwitchButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import de.C32535s;
import ge.C33346i;
import java.io.IOException;
import java.util.ArrayList;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p746lm.InterfaceC37478d;
import p963tb.C40267b;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ClassManageInfoActivity extends BaseActivity {

    /* renamed from: x */
    public static final int f42760x = 65024;

    /* renamed from: a */
    public Clazz f42761a;

    /* renamed from: b */
    public Course f42762b;

    /* renamed from: c */
    public ClassManageInfo f42763c;

    /* renamed from: d */
    public Button f42764d;

    /* renamed from: e */
    public TextView f42765e;

    /* renamed from: f */
    public TextView f42766f;

    /* renamed from: g */
    public TextView f42767g;

    /* renamed from: h */
    public TextView f42768h;

    /* renamed from: i */
    public ImageView f42769i;

    /* renamed from: j */
    public SwitchButton f42770j;

    /* renamed from: k */
    public SwitchButton f42771k;

    /* renamed from: l */
    public SwitchButton f42772l;

    /* renamed from: m */
    public SwitchButton f42773m;

    /* renamed from: n */
    public View f42774n;

    /* renamed from: o */
    public View f42775o;

    /* renamed from: p */
    public boolean f42776p = false;

    /* renamed from: q */
    public Button f42777q;

    /* renamed from: r */
    public TextView f42778r;

    /* renamed from: s */
    public TextView f42779s;

    /* renamed from: t */
    public View f42780t;

    /* renamed from: u */
    public View f42781u;

    /* renamed from: v */
    public CourseQrCode f42782v;

    /* renamed from: w */
    public DialogC7400c f42783w;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageInfoActivity$a */
    public class C12437a extends Thread {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageInfoActivity$a$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ byte[] val$ss;

            public a(final byte[] val$ss) {
                this.val$ss = val$ss;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ComponentCallbacks2C5403c.m17357H(ClassManageInfoActivity.this).mo17582U(C5576h.m18358Y0(AbstractC5467h.f16002b).mo18272H0(true)).mo17510l(this.val$ss).m17547m1(ClassManageInfoActivity.this.f42769i);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C12437a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                ClassManageInfoActivity.this.f42769i.post(new a(C26107m.m106673f(ClassManageInfoActivity.this.f42763c.getClsInviteCodeImg())));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageInfoActivity$b */
    public class C12438b implements Observer<C32518b<CourseBaseResponse>> {
        public C12438b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                ClassManageInfoActivity.this.f42775o.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                ClassManageInfoActivity.this.f42775o.setVisibility(8);
                ClassManageInfoActivity.this.m48143G5(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                ClassManageInfoActivity.this.f42775o.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageInfoActivity$c */
    public class C12439c extends AbstractC22114a<CourseBaseResponse> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageInfoActivity$c$a */
        public class a extends C2815a<CourseBaseResponse> {
            public a() {
            }
        }

        public C12439c(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo25639c(String json) throws IOException {
            return (CourseBaseResponse) C0133a.m638c(json, new a().m2969g());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageInfoActivity$d */
    public class C12440d implements Observer<C32518b<CourseBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ int f42787a;

        public C12440d(final int val$status) {
            this.f42787a = val$status;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                ClassManageInfoActivity.this.f42775o.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                ClassManageInfoActivity.this.f42775o.setVisibility(8);
                ClassManageInfoActivity.this.f42763c.setEnableInvitecode(this.f42787a);
                ClassManageInfoActivity.this.m48140C5(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                ClassManageInfoActivity.this.f42775o.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageInfoActivity$e */
    public class C12441e extends AbstractC22114a<CourseBaseResponse> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageInfoActivity$e$a */
        public class a extends C2815a<CourseBaseResponse> {
            public a() {
            }
        }

        public C12441e(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo25639c(String json) throws IOException {
            return (CourseBaseResponse) C0133a.m638c(json, new a().m2969g());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageInfoActivity$f */
    public class C12442f implements Observer<C32518b<DataModel<CourseQrCode>>> {
        public C12442f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<CourseQrCode>> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    DataModel<CourseQrCode> dataModel = apiResponse.f125855c;
                    if (dataModel != null && dataModel.getData() != null) {
                        ClassManageInfoActivity.this.m48141E5(apiResponse.f125855c.getData());
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageInfoActivity$g */
    public class ViewOnLongClickListenerC12443g implements View.OnLongClickListener {
        public ViewOnLongClickListenerC12443g() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            ClassManageInfoActivity classManageInfoActivity = ClassManageInfoActivity.this;
            C26117w.m106850b(classManageInfoActivity, classManageInfoActivity.f42763c.getClsInviteCode());
            C6518a.m23606k(ClassManageInfoActivity.this, "邀请码已复制到粘贴板").m23623s();
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageInfoActivity$h */
    public class C12444h implements CompoundButton.OnCheckedChangeListener {
        public C12444h() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            ClassManageInfoActivity.this.m48147t5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageInfoActivity$i */
    public class C12445i implements CompoundButton.OnCheckedChangeListener {
        public C12445i() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            ClassManageInfoActivity.this.m48149v5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageInfoActivity$j */
    public class C12446j implements CompoundButton.OnCheckedChangeListener {
        public C12446j() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            ClassManageInfoActivity.this.m48148u5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageInfoActivity$k */
    public class C12447k implements Observer<C32518b<Data<WeiXinSetting>>> {
        public C12447k() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Data<WeiXinSetting>> response) {
            if (!response.m132375f()) {
                if (response.m132376g()) {
                    Data<WeiXinSetting> data = response.f125855c;
                    if (data != null) {
                        if (data.getResult() == 1) {
                            C6518a.m23606k(ClassManageInfoActivity.this, data.getMsg()).m23623s();
                            return;
                        } else {
                            C6518a.m23606k(ClassManageInfoActivity.this, data.getErrorMsg()).m23623s();
                            return;
                        }
                    }
                    return;
                }
                response.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageInfoActivity$l */
    public class C12448l implements Observer<C32518b<Data<WeiXinSetting>>> {
        public C12448l() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Data<WeiXinSetting>> response) {
            WeiXinSetting weiXinSetting;
            if (!response.m132375f()) {
                if (response.m132376g()) {
                    Data<WeiXinSetting> data = response.f125855c;
                    if (data != null && (weiXinSetting = (WeiXinSetting) data.getData()) != null) {
                        ClassManageInfoActivity.this.m48145O5(weiXinSetting);
                        return;
                    }
                    return;
                }
                response.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageInfoActivity$m */
    public class C12449m implements CompoundButton.OnCheckedChangeListener {
        public C12449m() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            ClassManageInfoActivity.this.m48150w5(isChecked);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageInfoActivity$n */
    public class C12450n implements Observer<C32518b<CourseBaseResponse>> {
        public C12450n() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                ClassManageInfoActivity.this.f42775o.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                ClassManageInfoActivity.this.f42775o.setVisibility(8);
                ClassManageInfoActivity.this.m48142F5(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                ClassManageInfoActivity.this.f42775o.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageInfoActivity$o */
    public class C12451o extends AbstractC22114a<CourseBaseResponse> {
        public C12451o(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo25639c(String json) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(json, CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageInfoActivity$p */
    public class ViewOnClickListenerC12452p implements View.OnClickListener {
        public ViewOnClickListenerC12452p() {
        }

        public /* synthetic */ ViewOnClickListenerC12452p(ClassManageInfoActivity classManageInfoActivity, ViewOnLongClickListenerC12443g viewOnLongClickListenerC12443g) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.btnLeft) {
                ClassManageInfoActivity.this.onBackPressed();
            } else if (id2 != C8207R.id.tvEdit && id2 != C8207R.id.ivQRCode) {
                if (id2 == C8207R.id.btnRight) {
                    ClassManageInfoActivity.this.m48152z5();
                } else if (id2 == C8207R.id.rlTopContainer) {
                    ClassManageInfoActivity.this.m48119K5();
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: H5 */
    private void m48116H5() {
        ViewOnLongClickListenerC12443g viewOnLongClickListenerC12443g = null;
        this.f42764d.setOnClickListener(new ViewOnClickListenerC12452p(this, viewOnLongClickListenerC12443g));
        this.f42777q.setOnClickListener(new ViewOnClickListenerC12452p(this, viewOnLongClickListenerC12443g));
        this.f42767g.setOnClickListener(new ViewOnClickListenerC12452p(this, viewOnLongClickListenerC12443g));
        this.f42769i.setOnClickListener(new ViewOnClickListenerC12452p(this, viewOnLongClickListenerC12443g));
        this.f42780t.setOnClickListener(new ViewOnClickListenerC12452p(this, viewOnLongClickListenerC12443g));
        this.f42768h.setOnLongClickListener(new ViewOnLongClickListenerC12443g());
        this.f42770j.setOnCheckedChangeListener(new C12444h());
        this.f42772l.setOnCheckedChangeListener(new C12445i());
        this.f42773m.setOnCheckedChangeListener(new C12446j());
    }

    /* renamed from: J5 */
    public static void m48118J5(Activity activity, Bundle data, int requestCode) {
        Intent intent = new Intent(activity, (Class<?>) ClassManageInfoActivity.class);
        intent.putExtras(data);
        activity.startActivityForResult(intent, requestCode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K5 */
    public void m48119K5() {
        if (this.f42782v != null) {
            m48120R5();
        } else {
            ((InterfaceC37478d) new C33346i().m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154055A(this.f42762b.f23564id, this.f42761a.f23564id, "").observe(this, new C12442f());
        }
    }

    /* renamed from: R5 */
    private void m48120R5() {
        DialogC7400c dialogC7400c = this.f42783w;
        if (dialogC7400c != null && !dialogC7400c.isShowing()) {
            this.f42783w.m27495y(this.f42761a.f23564id);
            this.f42783w.m27494x(this.f42761a.name);
            this.f42783w.show();
            return;
        }
        DialogC7400c dialogC7400c2 = new DialogC7400c(this);
        this.f42783w = dialogC7400c2;
        dialogC7400c2.m27486p(this.f42782v);
        this.f42783w.m27495y(this.f42761a.f23564id);
        this.f42783w.m27494x(this.f42761a.name);
        this.f42783w.m27496z(this.f42762b);
        this.f42783w.m27479A(this.f42762b.name);
        this.f42783w.show();
    }

    private void initView() {
        this.f42764d = (Button) findViewById(C8207R.id.btnLeft);
        this.f42777q = (Button) findViewById(C8207R.id.btnRight);
        this.f42765e = (TextView) findViewById(C8207R.id.tvTitle);
        this.f42766f = (TextView) findViewById(C8207R.id.tvClassName);
        this.f42767g = (TextView) findViewById(C8207R.id.tvEdit);
        this.f42768h = (TextView) findViewById(C8207R.id.tvQRCode);
        this.f42769i = (ImageView) findViewById(C8207R.id.ivQRCode);
        this.f42770j = (SwitchButton) findViewById(C8207R.id.sbAllJoin);
        this.f42771k = (SwitchButton) findViewById(C8207R.id.sbOpenWeiXin);
        this.f42772l = (SwitchButton) findViewById(C8207R.id.sbLookup);
        this.f42773m = (SwitchButton) findViewById(C8207R.id.sbExitClass);
        View viewFindViewById = findViewById(C8207R.id.pbWait);
        this.f42775o = viewFindViewById;
        viewFindViewById.setVisibility(8);
        View viewFindViewById2 = findViewById(C8207R.id.ll_qr_code);
        this.f42774n = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        this.f42778r = (TextView) findViewById(C8207R.id.tvTopClassName);
        this.f42779s = (TextView) findViewById(C8207R.id.tvClassQrcode);
        View viewFindViewById3 = findViewById(C8207R.id.rlTopContainer);
        this.f42780t = viewFindViewById3;
        viewFindViewById3.setVisibility(8);
        View viewFindViewById4 = findViewById(C8207R.id.view_retire);
        this.f42781u = viewFindViewById4;
        viewFindViewById4.setVisibility(8);
    }

    /* renamed from: x5 */
    private void m48138x5(String name) {
        Intent intent = new Intent(this, (Class<?>) CreateClassActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("courseid", this.f42762b.f23564id);
        bundle.putString("clazzid", this.f42761a.f23564id);
        bundle.putString("clazzname", this.f42761a.name);
        bundle.putString("title", getString(C8207R.string.teacher_class_name));
        intent.putExtras(bundle);
        startActivityForResult(intent, 65024);
    }

    /* renamed from: A5 */
    public final void m48139A5() {
        ArrayList arrayList = new ArrayList();
        TopicImage topicImage = new TopicImage();
        topicImage.setImgUrl(this.f42763c.getClsInviteCodeImg());
        arrayList.add(topicImage);
        TopicImageViewerActivity.m60135G5(this, arrayList, 0, false);
    }

    /* renamed from: E5 */
    public final void m48141E5(CourseQrCode data) {
        this.f42782v = data;
        m48120R5();
    }

    /* renamed from: P5 */
    public final void m48146P5() {
        new C12437a().start();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f42776p) {
            Intent intent = new Intent();
            intent.putExtra("classInfo", this.f42763c);
            setResult(-1, intent);
        }
        finish();
    }

    @Override // com.chaoxing.library.app.BaseActivity, com.chaoxing.library.app.swipeback.InterfaceC8124f
    public void onSwipeToCloseBefore() {
        if (this.f42776p) {
            Intent intent = new Intent();
            intent.putExtra("classInfo", this.f42763c);
            setResult(-1, intent);
        }
        super.onSwipeToCloseBefore();
    }

    /* renamed from: t5 */
    public final void m48147t5() {
        int i11 = this.f42763c.getEnableInvitecode() == 0 ? 1 : 0;
        ((InterfaceC37478d) new C33346i().m135176k(new C12441e(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.u
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f45291a.m48147t5();
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154065D0(this.f42761a.f23564id, i11).observe(this, new C12440d(i11));
    }

    /* renamed from: u5 */
    public final void m48148u5() {
        ((InterfaceC37478d) new C33346i().m135176k(new C12451o(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.s
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f45282a.m48148u5();
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154138e0(this.f42762b.f23564id, this.f42761a.f23564id, this.f42763c.getIsretire() == 0 ? 1 : 0).observe(this, new C12450n());
    }

    /* renamed from: v5 */
    public final void m48149v5() {
        ((InterfaceC37478d) new C33346i().m135176k(new C12439c(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.t
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f45286a.m48149v5();
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154081I1(this.f42762b.f23564id, this.f42761a.f23564id, this.f42763c.getReview() == 0 ? 1 : 0).observe(this, new C12438b());
    }

    /* renamed from: I5 */
    private boolean m48117I5() {
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            return false;
        }
        this.f42761a = (Clazz) extras.getParcelable("class");
        this.f42762b = (Course) extras.getParcelable("course");
        ClassManageInfo classManageInfo = (ClassManageInfo) extras.getParcelable("classInfo");
        this.f42763c = classManageInfo;
        if (this.f42761a == null || this.f42762b == null || classManageInfo == null) {
            return false;
        }
        return true;
    }

    private void initData() {
        boolean z11;
        boolean z12;
        boolean z13;
        EventBus.getDefault().register(this);
        this.f42765e.setText(C8207R.string.class_manager_class_info);
        this.f42767g.setText(this.f42763c.getClazzName());
        this.f42768h.setText(this.f42763c.getClsInviteCode());
        SwitchButton switchButton = this.f42770j;
        int i11 = 0;
        if (this.f42763c.getEnableInvitecode() == 1) {
            z11 = true;
        } else {
            z11 = false;
        }
        switchButton.setChecked(z11);
        SwitchButton switchButton2 = this.f42772l;
        if (this.f42763c.getReview() == 1) {
            z12 = true;
        } else {
            z12 = false;
        }
        switchButton2.setChecked(z12);
        SwitchButton switchButton3 = this.f42773m;
        if (this.f42763c.getIsretire() == 1) {
            z13 = true;
        } else {
            z13 = false;
        }
        switchButton3.setChecked(z13);
        View view = this.f42781u;
        if (this.f42763c.getHideRetire() == 1) {
            i11 = 8;
        }
        view.setVisibility(i11);
        this.f42777q.setVisibility(8);
        this.f42777q.setText(C8207R.string.class_manager_activity_report);
        this.f42777q.setTextColor(Color.parseColor(WheelView.f45509w));
        this.f42778r.setText(this.f42763c.getClazzName());
        this.f42779s.setText(this.f42763c.getClsInviteCode());
    }

    /* renamed from: C5 */
    public final void m48140C5(CourseBaseResponse data) {
        if (data.isStatus()) {
            this.f42776p = true;
            C6518a.m23606k(this, "设置成功").m23623s();
        } else {
            C6518a.m23606k(this, data.getMsg()).m23623s();
        }
    }

    /* renamed from: F5 */
    public final void m48142F5(CourseBaseResponse data) {
        if (data.isStatus()) {
            int i11 = 1;
            this.f42776p = true;
            ClassManageInfo classManageInfo = this.f42763c;
            if (classManageInfo.getIsretire() != 0) {
                i11 = 0;
            }
            classManageInfo.setIsretire(i11);
            C6518a.m23606k(this, "设置成功").m23623s();
            return;
        }
        C6518a.m23606k(this, data.getMsg()).m23623s();
    }

    /* renamed from: G5 */
    public final void m48143G5(CourseBaseResponse data) {
        if (data.isStatus()) {
            int i11 = 1;
            this.f42776p = true;
            ClassManageInfo classManageInfo = this.f42763c;
            if (classManageInfo.getReview() != 0) {
                i11 = 0;
            }
            classManageInfo.setReview(i11);
            C6518a.m23606k(this, "设置成功").m23623s();
            return;
        }
        C6518a.m23606k(this, data.getMsg()).m23623s();
    }

    /* renamed from: L5 */
    public final void m48144L5(Result result) {
        if (C26117w.m106865q(result.getRawData())) {
            return;
        }
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(result.getRawData()).optJSONArray("data");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                CourseQrCode courseQrCode = (CourseQrCode) C41243d.m166798a().m107935r(jSONArrayOptJSONArray.get(0).toString(), CourseQrCode.class);
                result.setStatus(1);
                result.setData(courseQrCode);
            } else {
                result.setStatus(0);
                result.setMessage("获取课程二维码出错");
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: O5 */
    public final void m48145O5(WeiXinSetting weiXinSetting) {
        if (weiXinSetting.getConfig() != null && weiXinSetting.getConfig().getPushToWeixin() == 1) {
            this.f42771k.setChecked(true);
        } else {
            this.f42771k.setChecked(false);
        }
        this.f42771k.setOnCheckedChangeListener(new C12449m());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void editClassName(C13224v0 event) {
        String strM50858a = event.m50858a();
        String strM50859b = event.m50859b();
        if (!C26117w.m106867s(strM50859b) && C26117w.m106852d(strM50858a, this.f42761a.f23564id)) {
            this.f42761a.name = strM50859b;
            this.f42778r.setText(strM50859b);
            DialogC7400c dialogC7400c = this.f42783w;
            if (dialogC7400c != null && dialogC7400c.isShowing()) {
                this.f42783w.m27494x(this.f42761a.name);
            }
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_class_manage_info);
        if (!m48117I5()) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        initView();
        initData();
        m48151y5();
        m48116H5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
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

    /* renamed from: w5 */
    public final void m48150w5(boolean z11) {
        ((InterfaceC37478d) C32535s.m132429a().m135168c("https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154073G(this.f42761a.f23564id, z11 ? 1 : 0, AccountManager.m97946E().m97969F().getPuid()).observe(this, new C12447k());
    }

    /* renamed from: y5 */
    public final void m48151y5() {
        ((InterfaceC37478d) C32535s.m132429a().m135168c("https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154179s(this.f42761a.f23564id).observe(this, new C12448l());
    }

    /* renamed from: z5 */
    public final void m48152z5() {
        C6934g.m25647g().m25674q(this, "", 2, C40492a.m164831s1(this.f42761a.f23564id, AccountManager.m97946E().m97969F().getPuid(), this.f42762b.f23564id));
    }
}
