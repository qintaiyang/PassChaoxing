package com.chaoxing.study.contacts.widget;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.bean.CreateDeptData;
import com.chaoxing.study.contacts.viewmodel.ContactAllViewModel;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26119y;
import com.kyleduo.switchbutton.SwitchButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.Date;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class DeptTeamView extends LinearLayout implements View.OnClickListener {

    /* renamed from: a */
    public RelativeLayout f93184a;

    /* renamed from: b */
    public RelativeLayout f93185b;

    /* renamed from: c */
    public RelativeLayout f93186c;

    /* renamed from: d */
    public LinearLayout f93187d;

    /* renamed from: e */
    public SwitchButton f93188e;

    /* renamed from: f */
    public ImageView f93189f;

    /* renamed from: g */
    public TextView f93190g;

    /* renamed from: h */
    public TextView f93191h;

    /* renamed from: i */
    public TextView f93192i;

    /* renamed from: j */
    public TextView f93193j;

    /* renamed from: k */
    public TextView f93194k;

    /* renamed from: l */
    public Context f93195l;

    /* renamed from: m */
    public boolean f93196m;

    /* renamed from: n */
    public ContactAllViewModel f93197n;

    /* renamed from: o */
    public CreateDeptData f93198o;

    /* renamed from: p */
    public InterfaceC24522c f93199p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.widget.DeptTeamView$a */
    public class C24520a implements Observer<TData<CreateDeptData.Deptconfig>> {
        public C24520a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<CreateDeptData.Deptconfig> pDeptconfigTData) {
            if (pDeptconfigTData.getResult() == 1) {
                DeptTeamView.this.f93196m = true;
                DeptTeamView.this.f93188e.setChecked(true);
                DeptTeamView.this.f93187d.setVisibility(0);
                DeptTeamView.this.m100254e(pDeptconfigTData.getData());
                return;
            }
            DeptTeamView.this.f93196m = false;
            DeptTeamView.this.f93188e.setChecked(false);
            DeptTeamView.this.f93187d.setVisibility(8);
            String errorMsg = pDeptconfigTData.getErrorMsg();
            if (TextUtils.isEmpty(errorMsg)) {
                errorMsg = "关闭群二维码失败";
            }
            C6518a.m23606k(DeptTeamView.this.f93195l, errorMsg).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.widget.DeptTeamView$b */
    public class C24521b implements Observer<TData<CreateDeptData.Deptconfig>> {
        public C24521b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<CreateDeptData.Deptconfig> pDeptconfigTData) {
            if (pDeptconfigTData.getResult() == 1) {
                DeptTeamView.this.f93196m = false;
                DeptTeamView.this.f93188e.setChecked(false);
                DeptTeamView.this.f93187d.setVisibility(8);
                return;
            }
            DeptTeamView.this.f93196m = true;
            DeptTeamView.this.f93188e.setChecked(true);
            DeptTeamView.this.f93187d.setVisibility(0);
            String errorMsg = pDeptconfigTData.getErrorMsg();
            if (TextUtils.isEmpty(errorMsg)) {
                errorMsg = "关闭群二维码失败";
            }
            C6518a.m23606k(DeptTeamView.this.f93195l, errorMsg).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.widget.DeptTeamView$c */
    public interface InterfaceC24522c {
        /* renamed from: U2 */
        void mo99177U2();

        /* renamed from: h */
        void mo99178h();
    }

    public DeptTeamView(Context context) {
        super(context);
        this.f93196m = false;
        this.f93195l = context;
        m100253d();
    }

    /* renamed from: c */
    public final void m100252c() {
        if (this.f93198o == null) {
            return;
        }
        this.f93197n.m100191c(this.f93198o.getDeptconfig().getDeptid() + "").observe((LifecycleOwner) this.f93195l, new C24521b());
    }

    /* renamed from: e */
    public final void m100254e(CreateDeptData.Deptconfig imInviteCodeInfo) {
        String strM98171b = "";
        this.f93192i.setText(imInviteCodeInfo != null ? imInviteCodeInfo.getIncode() : "");
        this.f93189f.setImageDrawable(new ColorDrawable(-1));
        if (imInviteCodeInfo != null && imInviteCodeInfo.getConfig() != null) {
            strM98171b = imInviteCodeInfo.getConfig().getCode2url();
        }
        int iM23592a = (int) C6514d.m23592a(this.f93195l, 202.0f);
        if (!TextUtils.isEmpty(strM98171b)) {
            strM98171b = ImageUrlBuilder.m98169l(strM98171b).m98180k(iM23592a).m98177h(ImageUrlBuilder.ResizeMode.C).m98171b();
        }
        C26119y.m106940p(getContext(), strM98171b, this.f93189f);
        SpannableString spannableString = new SpannableString("使用超星客户端首页右上角的扫一扫");
        spannableString.setSpan(new ForegroundColorSpan(-16737793), 2, 7, 33);
        this.f93193j.setText(spannableString);
        m100256g(imInviteCodeInfo != null ? imInviteCodeInfo.getExpiretime() : 0L);
    }

    /* renamed from: f */
    public final void m100255f() {
        if (this.f93198o == null) {
            return;
        }
        this.f93197n.m100204p(this.f93198o.getDeptconfig().getDeptid() + "").observe((LifecycleOwner) this.f93195l, new C24520a());
    }

    /* renamed from: g */
    public void m100256g(long expireTime) {
        new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(expireTime));
    }

    public void setContactAllVewModel(ContactAllViewModel pContactAllVewModel) {
        this.f93197n = pContactAllVewModel;
    }

    public void setCreateDeptData(CreateDeptData createDeptData) {
        this.f93198o = createDeptData;
        CreateDeptData.Deptconfig deptconfig = createDeptData.getDeptconfig();
        setTvLabGroupNameText(createDeptData.getName());
        if (deptconfig == null || deptconfig.getShowqrcode() != 1) {
            this.f93196m = false;
            this.f93188e.setChecked(false);
            this.f93187d.setVisibility(8);
        } else {
            this.f93196m = true;
            this.f93188e.setChecked(true);
            this.f93187d.setVisibility(0);
        }
        m100254e(deptconfig);
    }

    public void setGroupInfoHeaderListener(InterfaceC24522c groupInfoHeaderListener) {
        this.f93199p = groupInfoHeaderListener;
    }

    public void setIsShowText(boolean isShowCount) {
        if (isShowCount) {
            this.f93186c.setVisibility(0);
        } else {
            this.f93186c.setVisibility(8);
        }
    }

    public void setTvLabGroupNameText(String name) {
        this.f93190g.setText(name);
    }

    public void setTvMemberLableText(String tx2) {
        this.f93191h.setText(getResources().getString(C25727R.string.pcenter_contents_member) + Constants.COLON_SEPARATOR + tx2 + getResources().getString(C24133R.string.pcenter_contents_people));
    }

    /* renamed from: d */
    public void m100253d() {
        LayoutInflater.from(getContext()).inflate(C24133R.layout.view_team_info_header, this);
        this.f93187d = (LinearLayout) findViewById(C24133R.id.vgGroupQRCodeDetail);
        this.f93190g = (TextView) findViewById(C24133R.id.tvLabGroupName);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(C24133R.id.rlGroupName);
        this.f93184a = relativeLayout;
        relativeLayout.setOnClickListener(this);
        RelativeLayout relativeLayout2 = (RelativeLayout) findViewById(C24133R.id.rlAddMember);
        this.f93185b = relativeLayout2;
        relativeLayout2.setOnClickListener(this);
        this.f93191h = (TextView) findViewById(C24133R.id.tvMemberLable);
        this.f93186c = (RelativeLayout) findViewById(C24133R.id.rlGroupMember);
        this.f93188e = (SwitchButton) findViewById(C24133R.id.cbGroupQRCode);
        this.f93192i = (TextView) findViewById(C24133R.id.tvInviteCode);
        this.f93188e.setOnClickListener(this);
        this.f93189f = (ImageView) findViewById(C24133R.id.ivGroupQRCode);
        this.f93193j = (TextView) findViewById(C24133R.id.tvQRCodeIntro);
        this.f93194k = (TextView) findViewById(C24133R.id.tvQRCodeInstructions);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View pView) {
        NBSActionInstrumentation.onClickEventEnter(pView);
        int id2 = pView.getId();
        if (id2 == C24133R.id.rlGroupName) {
            InterfaceC24522c interfaceC24522c = this.f93199p;
            if (interfaceC24522c != null) {
                if (this.f93198o == null) {
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
                interfaceC24522c.mo99177U2();
            }
        } else if (id2 == C24133R.id.rlAddMember) {
            InterfaceC24522c interfaceC24522c2 = this.f93199p;
            if (interfaceC24522c2 != null) {
                interfaceC24522c2.mo99178h();
            }
        } else if (id2 == C24133R.id.cbGroupQRCode) {
            if (this.f93196m) {
                m100252c();
            } else {
                m100255f();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    public DeptTeamView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f93196m = false;
        m100253d();
    }
}
