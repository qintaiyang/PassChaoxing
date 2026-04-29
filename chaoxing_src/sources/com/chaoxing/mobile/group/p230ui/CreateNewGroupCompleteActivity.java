package com.chaoxing.mobile.group.p230ui;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.C0264s;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.android.common.utils.DateUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.TopicReplyOrder;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.viewmodel.GroupModel;
import com.chaoxing.mobile.group.viewmodel.TopicDetailViewModel;
import com.chaoxing.mobile.group.widget.C16007e;
import com.chaoxing.mobile.mobileoa.approval.C17202j;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import jm.C35164d;
import p20.C38875b;
import p20.C38876c;
import p584ft.C33147g;
import p620ha.C33617e;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CreateNewGroupCompleteActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: v */
    public static final String f51053v = "params";

    /* renamed from: b */
    public CToolbar f51055b;

    /* renamed from: c */
    public Group f51056c;

    /* renamed from: d */
    public View f51057d;

    /* renamed from: e */
    public TextView f51058e;

    /* renamed from: f */
    public ImageView f51059f;

    /* renamed from: g */
    public TextView f51060g;

    /* renamed from: h */
    public TextView f51061h;

    /* renamed from: i */
    public TextView f51062i;

    /* renamed from: j */
    public Button f51063j;

    /* renamed from: k */
    public Params f51064k;

    /* renamed from: l */
    public View f51065l;

    /* renamed from: m */
    public GroupModel f51066m;

    /* renamed from: n */
    public View f51067n;

    /* renamed from: o */
    public CircleImageView f51068o;

    /* renamed from: p */
    public TextView f51069p;

    /* renamed from: q */
    public ImageView f51070q;

    /* renamed from: r */
    public TextView f51071r;

    /* renamed from: s */
    public TopicDetailViewModel f51072s;

    /* renamed from: a */
    public final String f51054a = getClass().getSimpleName();

    /* renamed from: t */
    public CToolbar.InterfaceC8173c f51073t = new C14727b();

    /* renamed from: u */
    public TopicReplyOrder f51074u = new TopicReplyOrder();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Params implements Parcelable {
        public static final Parcelable.Creator<Params> CREATOR = new C14725a();
        public int from;
        public Group group;
        public String groupName;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.CreateNewGroupCompleteActivity$Params$a */
        public class C14725a implements Parcelable.Creator<Params> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Params createFromParcel(Parcel source) {
                return new Params(source);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Params[] newArray(int size) {
                return new Params[size];
            }
        }

        public Params() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public Params(Parcel in2) {
            this.group = (Group) in2.readParcelable(Group.class.getClassLoader());
            this.from = in2.readInt();
            this.groupName = in2.readString();
        }

        public void readFromParcel(Parcel source) {
            this.group = (Group) source.readParcelable(Group.class.getClassLoader());
            this.from = source.readInt();
            this.groupName = source.readString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeParcelable(this.group, flags);
            dest.writeInt(this.from);
            dest.writeString(this.groupName);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateNewGroupCompleteActivity$a */
    public class C14726a implements Observer<C32518b<TData<Group>>> {
        public C14726a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<Group>> apiResponse) {
            String str;
            if (apiResponse.m132376g()) {
                CreateNewGroupCompleteActivity.this.f51057d.setVisibility(8);
                TData<Group> tData = apiResponse.f125855c;
                if (tData != null && tData.getResult() == 1) {
                    C6335d.m22919d().m23008u().mo22905d(CreateNewGroupCompleteActivity.this.f51054a, "getGroupInfo getResult = 1");
                    CreateNewGroupCompleteActivity.this.f51056c = apiResponse.f125855c.getData();
                    if (CreateNewGroupCompleteActivity.this.f51056c != null) {
                        CreateNewGroupCompleteActivity.this.f51058e.setText(CreateNewGroupCompleteActivity.this.f51056c.getInviteCode());
                        String qrcode_img = CreateNewGroupCompleteActivity.this.f51056c.getQrcode_img();
                        C6335d.m22919d().m23008u().mo22905d(CreateNewGroupCompleteActivity.this.f51054a, qrcode_img);
                        CreateNewGroupCompleteActivity createNewGroupCompleteActivity = CreateNewGroupCompleteActivity.this;
                        C26119y.m106940p(createNewGroupCompleteActivity, qrcode_img, createNewGroupCompleteActivity.f51059f);
                        if (!DateUtils.isThisTime(new Date(CreateNewGroupCompleteActivity.this.f51056c.getExpireTime()), C17202j.f61501f)) {
                            str = new SimpleDateFormat("yyyy年MM月dd日", Locale.getDefault()).format(new Date(CreateNewGroupCompleteActivity.this.f51056c.getExpireTime()));
                        } else {
                            str = new SimpleDateFormat("MM月dd日", Locale.getDefault()).format(new Date(CreateNewGroupCompleteActivity.this.f51056c.getExpireTime()));
                        }
                        CreateNewGroupCompleteActivity.this.f51060g.setVisibility(0);
                        CreateNewGroupCompleteActivity.this.f51060g.setText(CreateNewGroupCompleteActivity.this.getString(C8207R.string.invitation_code_valid_before, str));
                        CreateNewGroupCompleteActivity createNewGroupCompleteActivity2 = CreateNewGroupCompleteActivity.this;
                        C26119y.m106942q(createNewGroupCompleteActivity2, createNewGroupCompleteActivity2.f51056c.getLogo(), CreateNewGroupCompleteActivity.this.f51068o, C25727R.drawable.icon_user_head_portrait);
                        CreateNewGroupCompleteActivity.this.f51069p.setText(CreateNewGroupCompleteActivity.this.f51056c.getName() + "");
                        CreateNewGroupCompleteActivity createNewGroupCompleteActivity3 = CreateNewGroupCompleteActivity.this;
                        C26119y.m106942q(createNewGroupCompleteActivity3, qrcode_img, createNewGroupCompleteActivity3.f51070q, C25727R.drawable.icon_user_head_portrait);
                    }
                }
                C6335d.m22919d().m23008u().mo22905d(CreateNewGroupCompleteActivity.this.f51054a, "getGroupInfo isSuccessful");
                return;
            }
            if (apiResponse.m132373d()) {
                CreateNewGroupCompleteActivity.this.f51057d.setVisibility(8);
                C6335d.m22919d().m23008u().mo22905d(CreateNewGroupCompleteActivity.this.f51054a, apiResponse.f125856d.getMessage());
                CreateNewGroupCompleteActivity.this.f51071r.setVisibility(0);
            } else if (apiResponse.m132375f()) {
                CreateNewGroupCompleteActivity.this.f51057d.setVisibility(0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateNewGroupCompleteActivity$b */
    public class C14727b implements CToolbar.InterfaceC8173c {
        public C14727b() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == CreateNewGroupCompleteActivity.this.f51055b.getLeftAction()) {
                CreateNewGroupCompleteActivity.this.onBackPressed();
            } else {
                if (actionView != CreateNewGroupCompleteActivity.this.f51055b.getRightAction() || C33147g.m134601b(500L)) {
                    return;
                }
                CreateNewGroupCompleteActivity.this.m56801v5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateNewGroupCompleteActivity$c */
    public class C14728c implements Observer<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ long f51077a;

        public C14728c(final long val$time) {
            this.f51077a = val$time;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> stringTData) {
            CreateNewGroupCompleteActivity.this.f51057d.setVisibility(8);
            if (stringTData.getResult() == 1) {
                String str = !DateUtils.isThisTime(new Date(this.f51077a), C17202j.f61501f) ? new SimpleDateFormat("yyyy年MM月dd日", Locale.getDefault()).format(new Date(this.f51077a)) : new SimpleDateFormat("MM月dd日", Locale.getDefault()).format(new Date(this.f51077a));
                CreateNewGroupCompleteActivity.this.f51060g.setVisibility(0);
                CreateNewGroupCompleteActivity.this.f51060g.setText(CreateNewGroupCompleteActivity.this.getString(C8207R.string.invitation_code_valid_before, str));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateNewGroupCompleteActivity$d */
    public class C14729d extends C16007e.e {
        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: g */
        public void mo53585g(int id2, int type) {
            C35164d.m139657g(1);
            CreateNewGroupCompleteActivity.this.f51074u.setOrders(0);
            long nowTime = CreateNewGroupCompleteActivity.this.f51056c.getNowTime() + CreateNewGroupCompleteActivity.this.m56809x5(90);
            CreateNewGroupCompleteActivity createNewGroupCompleteActivity = CreateNewGroupCompleteActivity.this;
            createNewGroupCompleteActivity.m56805G5(createNewGroupCompleteActivity.f51056c, nowTime);
        }

        public C14729d() {
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: d */
        public int mo53584d() {
            return C8207R.string.topic_list_qrcode_modification_time90;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateNewGroupCompleteActivity$e */
    public class C14730e extends C16007e.e {
        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: g */
        public void mo53585g(int id2, int type) {
            C35164d.m139657g(2);
            CreateNewGroupCompleteActivity.this.f51074u.setOrders(1);
            long nowTime = CreateNewGroupCompleteActivity.this.f51056c.getNowTime() + CreateNewGroupCompleteActivity.this.m56809x5(180);
            CreateNewGroupCompleteActivity createNewGroupCompleteActivity = CreateNewGroupCompleteActivity.this;
            createNewGroupCompleteActivity.m56805G5(createNewGroupCompleteActivity.f51056c, nowTime);
        }

        public C14730e() {
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: d */
        public int mo53584d() {
            return C8207R.string.topic_list_qrcode_modification_time180;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateNewGroupCompleteActivity$f */
    public class C14731f extends C16007e.e {
        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: g */
        public void mo53585g(int id2, int type) {
            C35164d.m139657g(3);
            CreateNewGroupCompleteActivity.this.f51074u.setOrders(2);
            long nowTime = CreateNewGroupCompleteActivity.this.f51056c.getNowTime() + CreateNewGroupCompleteActivity.this.m56809x5(365);
            CreateNewGroupCompleteActivity createNewGroupCompleteActivity = CreateNewGroupCompleteActivity.this;
            createNewGroupCompleteActivity.m56805G5(createNewGroupCompleteActivity.f51056c, nowTime);
        }

        public C14731f() {
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: d */
        public int mo53584d() {
            return C8207R.string.topic_list_qrcode_modification_time365;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateNewGroupCompleteActivity$g */
    public class C14732g implements InterfaceC40499d<Boolean> {
        public C14732g() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            if (aBoolean.booleanValue()) {
                CreateNewGroupCompleteActivity createNewGroupCompleteActivity = CreateNewGroupCompleteActivity.this;
                C6518a.m23606k(createNewGroupCompleteActivity, createNewGroupCompleteActivity.getString(C8207R.string.preview_image_save)).m23623s();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.CreateNewGroupCompleteActivity$h */
    public class C14733h implements InterfaceC40498c<Boolean> {
        public C14733h() {
        }

        /* renamed from: a */
        public Boolean m56816a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                CreateNewGroupCompleteActivity createNewGroupCompleteActivity = CreateNewGroupCompleteActivity.this;
                C33617e.m135919n(CreateNewGroupCompleteActivity.this, createNewGroupCompleteActivity.m56808u5(createNewGroupCompleteActivity.f51065l));
                Boolean bool = Boolean.TRUE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool;
            } catch (Exception e11) {
                e11.printStackTrace();
                Boolean bool2 = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool2;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM56816a = m56816a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM56816a;
        }
    }

    /* renamed from: x5 */
    public final long m56809x5(int day) {
        return day * 86400000;
    }

    /* renamed from: A5 */
    private void m56781A5(boolean isUpload) {
        if (isUpload) {
            this.f51055b.getRightAction().setEnabled(true);
            this.f51055b.getRightAction().setTextColor(getResources().getColor(C8207R.color.chaoxing_blue));
        } else {
            this.f51055b.getRightAction().setEnabled(false);
            this.f51055b.getRightAction().setTextColor(getResources().getColor(C25727R.color.color_999999));
        }
    }

    /* renamed from: F5 */
    public static void m56783F5(Intent intent, Params params) {
        intent.putExtra("params", params);
    }

    private void init() {
        Params params = this.f51064k;
        if (params == null || TextUtils.isEmpty(params.groupName)) {
            this.f51055b.getTitleView().setText("设置");
        } else {
            this.f51055b.getTitleView().setText(this.f51064k.groupName);
        }
        this.f51055b.getLeftAction().setVisibility(8);
        this.f51055b.getRightAction().setVisibility(0);
        this.f51055b.setOnActionClickListener(this.f51073t);
        this.f51055b.getRightAction().setCompoundDrawablesWithIntrinsicBounds(C8207R.mipmap.public_ic_share_blue_24dp, 0, 0, 0);
        m56781A5(true);
    }

    private void initData() {
        if (this.f51056c != null) {
            m56802w5();
        }
    }

    private void initView() {
        this.f51055b = (CToolbar) findViewById(C8207R.id.title_bar);
        this.f51057d = findViewById(C8207R.id.pbWait);
        this.f51058e = (TextView) findViewById(C8207R.id.tvInvitCode);
        this.f51059f = (ImageView) findViewById(C8207R.id.ivQRCode);
        this.f51060g = (TextView) findViewById(C8207R.id.tv_effectiveTime);
        TextView textView = (TextView) findViewById(C8207R.id.tv_revised_);
        this.f51061h = textView;
        textView.setOnClickListener(this);
        TextView textView2 = (TextView) findViewById(C8207R.id.btn_save_album);
        this.f51062i = textView2;
        textView2.setOnClickListener(this);
        Button button = (Button) findViewById(C8207R.id.btnQuit);
        this.f51063j = button;
        button.setOnClickListener(this);
        View viewFindViewById = findViewById(C8207R.id.ll_buttom_time);
        this.f51067n = viewFindViewById;
        viewFindViewById.setVisibility(0);
        this.f51065l = findViewById(C8207R.id.rl_save_vew);
        this.f51068o = (CircleImageView) findViewById(C8207R.id.iv_group2);
        this.f51069p = (TextView) findViewById(C8207R.id.tv_g_name2);
        this.f51070q = (ImageView) findViewById(C8207R.id.ivQRCode_2);
        TextView textView3 = (TextView) findViewById(C8207R.id.tvReloadQRCode);
        this.f51071r = textView3;
        textView3.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v5 */
    public void m56801v5() {
        if (this.f51056c == null) {
            return;
        }
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(7);
        sourceData.setGroup(this.f51056c);
        C13449m.m51823M(this, sourceData);
    }

    /* renamed from: w5 */
    private void m56802w5() {
        this.f51066m.m61617b(this.f51056c.getBbsid(), this.f51056c.getId(), 256, new HashMap()).observe(this, new C14726a());
    }

    /* renamed from: y5 */
    public static void m56803y5(Activity context, Params params, int requestCode) {
        Intent intent = new Intent(context, (Class<?>) CreateNewGroupCompleteActivity.class);
        intent.putExtra("params", params);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivityForResult(intent, requestCode);
    }

    /* renamed from: G5 */
    public final void m56805G5(Group groupInfo, long time) {
        HashMap map = new HashMap();
        map.put("bbsid", groupInfo.getBbsid());
        map.put("expireTime", time + "");
        this.f51057d.setVisibility(0);
        this.f51072s.m61649T(map, groupInfo.getBbsid()).observe(this, new C14728c(time));
    }

    /* renamed from: H5 */
    public final void m56806H5() {
        C16007e c16007e = new C16007e();
        c16007e.m61924e(1);
        c16007e.m61922c(this.f51074u.getOrders());
        c16007e.m61921b(new C14729d()).m61926a(0).m61931h(getResources().getColor(C8207R.color.color_333333)).m61932i(getResources().getColor(C8207R.color.chaoxing_blue));
        c16007e.m61921b(new C14730e()).m61926a(1).m61931h(getResources().getColor(C8207R.color.color_333333)).m61932i(getResources().getColor(C8207R.color.chaoxing_blue));
        c16007e.m61921b(new C14731f()).m61926a(2).m61931h(getResources().getColor(C8207R.color.color_333333)).m61932i(getResources().getColor(C8207R.color.chaoxing_blue));
        c16007e.m61925f(this, this.f51055b);
    }

    /* renamed from: t5 */
    public final void m56807t5() {
        new C38876c(this).m158744r("android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.group.ui.l
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                CreateNewGroupCompleteActivity.m56784T4(this.f56392a, (C38875b) obj);
            }
        });
    }

    /* renamed from: C5 */
    private void m56782C5() {
        C40496a.m164886b().mo31222a(new C14733h()).mo31204a(this, new C14732g());
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m56784T4(CreateNewGroupCompleteActivity createNewGroupCompleteActivity, C38875b c38875b) {
        createNewGroupCompleteActivity.getClass();
        if (c38875b.f141759b) {
            createNewGroupCompleteActivity.m56782C5();
        } else if (c38875b.f141760c) {
            C6518a.m23605j(createNewGroupCompleteActivity, C8207R.string.public_permission_external_storage_failed).m23623s();
            createNewGroupCompleteActivity.onBackPressed();
        } else {
            C6518a.m23605j(createNewGroupCompleteActivity, C8207R.string.public_permission_external_storage_failed).m23623s();
            createNewGroupCompleteActivity.onBackPressed();
        }
    }

    /* renamed from: E5 */
    public void m56804E5(EditText editText) {
        Editable text = editText.getText();
        if (C0264s.m968a(text)) {
            Selection.setSelection(text, text.length());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btn_save_album) {
            m56807t5();
        } else if (id2 == C8207R.id.btnQuit) {
            startActivity(C14125v.m54292g(this, this.f51056c));
            finish();
        } else if (id2 == C8207R.id.tv_revised_) {
            m56806H5();
        } else if (id2 == C8207R.id.tvReloadQRCode) {
            m56802w5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_create_newgroupcomplete);
        this.f51066m = (GroupModel) new ViewModelProvider(this).get(GroupModel.class);
        initView();
        Params params = (Params) getIntent().getParcelableExtra("params");
        this.f51064k = params;
        if (params != null) {
            this.f51056c = params.group;
        }
        this.f51072s = (TopicDetailViewModel) new ViewModelProvider(this).get(TopicDetailViewModel.class);
        init();
        initData();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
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
    public Bitmap m56808u5(View view) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        view.draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    /* renamed from: z5 */
    public final void m56810z5() {
    }
}
