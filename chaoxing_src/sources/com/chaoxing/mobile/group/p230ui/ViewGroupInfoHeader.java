package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.dao.C14147i;
import com.chaoxing.mobile.group.widget.GroupHead;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.Switch;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.text.SimpleDateFormat;
import java.util.Date;
import l30.C37317b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ViewGroupInfoHeader extends RelativeLayout {

    /* renamed from: A */
    public TextView f55453A;

    /* renamed from: B */
    public RelativeLayout f55454B;

    /* renamed from: a */
    public Context f55455a;

    /* renamed from: b */
    public View f55456b;

    /* renamed from: c */
    public int f55457c;

    /* renamed from: d */
    public RelativeLayout f55458d;

    /* renamed from: e */
    public TextView f55459e;

    /* renamed from: f */
    public RelativeLayout f55460f;

    /* renamed from: g */
    public RelativeLayout f55461g;

    /* renamed from: h */
    public TextView f55462h;

    /* renamed from: i */
    public TextView f55463i;

    /* renamed from: j */
    public TextView f55464j;

    /* renamed from: k */
    public TextView f55465k;

    /* renamed from: l */
    public TextView f55466l;

    /* renamed from: m */
    public InterfaceC15783k f55467m;

    /* renamed from: n */
    public C25836a f55468n;

    /* renamed from: o */
    public View f55469o;

    /* renamed from: p */
    public GroupHead f55470p;

    /* renamed from: q */
    public Switch f55471q;

    /* renamed from: r */
    public Switch f55472r;

    /* renamed from: s */
    public C14147i f55473s;

    /* renamed from: t */
    public ImageView f55474t;

    /* renamed from: u */
    public ImageView f55475u;

    /* renamed from: v */
    public Group f55476v;

    /* renamed from: w */
    public int f55477w;

    /* renamed from: x */
    public RelativeLayout f55478x;

    /* renamed from: y */
    public RelativeLayout f55479y;

    /* renamed from: z */
    public TextView f55480z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewGroupInfoHeader$a */
    public class ViewOnClickListenerC15773a implements View.OnClickListener {
        public ViewOnClickListenerC15773a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ViewGroupInfoHeader.this.f55467m != null) {
                ViewGroupInfoHeader.this.f55467m.mo57477c();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ViewGroupInfoHeader$b */
    public class ViewTreeObserverOnGlobalLayoutListenerC15774b implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC15774b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            ViewGroupInfoHeader viewGroupInfoHeader = ViewGroupInfoHeader.this;
            viewGroupInfoHeader.f55457c = viewGroupInfoHeader.getHeight();
            ViewGroupInfoHeader.this.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewGroupInfoHeader$c */
    public class ViewOnClickListenerC15775c implements View.OnClickListener {
        public ViewOnClickListenerC15775c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ViewGroupInfoHeader.this.f55467m != null) {
                ViewGroupInfoHeader.this.f55467m.mo57482q();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewGroupInfoHeader$d */
    public class ViewOnClickListenerC15776d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Group f55484a;

        public ViewOnClickListenerC15776d(final Group val$groupInfo) {
            this.f55484a = val$groupInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ViewGroupInfoHeader.this.f55467m != null) {
                ViewGroupInfoHeader.this.f55467m.mo57480f(this.f55484a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewGroupInfoHeader$e */
    public class ViewOnClickListenerC15777e implements View.OnClickListener {
        public ViewOnClickListenerC15777e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (ViewGroupInfoHeader.this.f55467m != null) {
                ViewGroupInfoHeader.this.f55467m.mo57475a();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewGroupInfoHeader$f */
    public class ViewOnClickListenerC15778f implements View.OnClickListener {
        public ViewOnClickListenerC15778f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C26117w.m106865q(ViewGroupInfoHeader.this.f55476v.getCreaterId())) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            try {
                ViewGroupInfoHeader viewGroupInfoHeader = ViewGroupInfoHeader.this;
                viewGroupInfoHeader.m60975h(Integer.parseInt(viewGroupInfoHeader.f55476v.getCreaterId()));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewGroupInfoHeader$g */
    public class ViewOnClickListenerC15779g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Group f55488a;

        public ViewOnClickListenerC15779g(final Group val$groupInfo) {
            this.f55488a = val$groupInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (this.f55488a.getLogo_img() == null) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            Intent intent = new Intent(ViewGroupInfoHeader.this.f55455a, (Class<?>) UserAvatarViewerActivity.class);
            Bundle bundle = new Bundle();
            bundle.putString("imageUrl", this.f55488a.getLogo_img().getLitimg());
            intent.putExtra("args", bundle);
            ViewGroupInfoHeader.this.f55455a.startActivity(intent);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ViewGroupInfoHeader$h */
    public class C15780h implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ Group f55490a;

        public C15780h(final Group val$groupInfo) {
            this.f55490a = val$groupInfo;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean b11) {
            ViewGroupInfoHeader.this.f55473s.m54437t(this.f55490a.getBbsid(), !b11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewGroupInfoHeader$i */
    public class ViewOnClickListenerC15781i implements View.OnClickListener {
        public ViewOnClickListenerC15781i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (ViewGroupInfoHeader.this.f55467m != null) {
                ViewGroupInfoHeader.this.f55467m.mo57476b();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ViewGroupInfoHeader$j */
    public class C15782j implements CompoundButton.OnCheckedChangeListener {
        public C15782j() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            ViewGroupInfoHeader.this.f55467m.mo57479e(z11 ? 1 : 0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ViewGroupInfoHeader$k */
    public interface InterfaceC15783k {
        /* renamed from: a */
        void mo57475a();

        /* renamed from: b */
        void mo57476b();

        /* renamed from: c */
        void mo57477c();

        /* renamed from: d */
        void mo57478d();

        /* renamed from: e */
        void mo57479e(int permission);

        /* renamed from: f */
        void mo57480f(Group groupInfo);

        /* renamed from: g */
        void mo57481g();

        /* renamed from: q */
        void mo57482q();
    }

    public ViewGroupInfoHeader(Context context) {
        super(context);
        this.f55468n = C25836a.m105597h();
        this.f55473s = C14147i.m54424l(context, AccountManager.m97946E().m97969F().getUid());
        m60973f(context);
    }

    /* renamed from: f */
    public final void m60973f(Context context) {
        this.f55455a = context;
        this.f55456b = LayoutInflater.from(context).inflate(C8207R.layout.view_group_info_header, (ViewGroup) null);
        addView(this.f55456b, new RelativeLayout.LayoutParams(-1, -2));
        m60974g(this.f55456b);
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC15774b());
    }

    /* renamed from: g */
    public final void m60974g(View view) {
        this.f55458d = (RelativeLayout) view.findViewById(C8207R.id.rlGroupName);
        this.f55459e = (TextView) view.findViewById(C8207R.id.tvGroupName);
        this.f55460f = (RelativeLayout) view.findViewById(C8207R.id.rlGroupCreater);
        this.f55462h = (TextView) view.findViewById(C8207R.id.tvGroupCreater);
        this.f55464j = (TextView) view.findViewById(C8207R.id.tvCreateTime);
        this.f55465k = (TextView) view.findViewById(C8207R.id.tvTopicCount);
        this.f55466l = (TextView) view.findViewById(C8207R.id.tvGroupMembers);
        this.f55469o = view.findViewById(C8207R.id.rlGroupAvatar);
        this.f55470p = (GroupHead) view.findViewById(C8207R.id.ivGroupAvatar);
        this.f55461g = (RelativeLayout) view.findViewById(C8207R.id.rlGroupQRCode);
        this.f55463i = (TextView) view.findViewById(C8207R.id.tvLabGroupQRCode);
        this.f55471q = (Switch) view.findViewById(C8207R.id.cbRedHint);
        this.f55453A = (TextView) view.findViewById(C8207R.id.tvAuthenticationMethod);
        ImageView imageView = (ImageView) view.findViewById(C8207R.id.btnInvit);
        this.f55474t = imageView;
        imageView.setVisibility(8);
        ImageView imageView2 = (ImageView) view.findViewById(C8207R.id.btnDelete);
        this.f55475u = imageView2;
        imageView2.setOnClickListener(new ViewOnClickListenerC15775c());
        this.f55478x = (RelativeLayout) view.findViewById(C8207R.id.rlPrivate);
        this.f55472r = (Switch) view.findViewById(C8207R.id.cbPrivate);
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(C8207R.id.rlGroupState);
        this.f55479y = relativeLayout;
        relativeLayout.setVisibility(8);
        this.f55480z = (TextView) view.findViewById(C8207R.id.tvGroupState);
        this.f55454B = (RelativeLayout) view.findViewById(C8207R.id.rlAdmin);
    }

    public int getDelMem() {
        return this.f55477w;
    }

    /* renamed from: i */
    public void m60976i() {
        Group group = this.f55476v;
        if (group == null) {
            return;
        }
        if (group.getLogo_img() == null) {
            this.f55470p.setPhotoList(this.f55476v.getPhotoList());
        } else {
            this.f55470p.setUrl(this.f55476v.getLogo_img().getLitimg());
        }
    }

    public void setBtnDeleteVisiable(boolean isVisiable) {
        this.f55475u.setVisibility(8);
    }

    public void setBtnInvitEnableState(boolean isEnable) {
        this.f55474t.setClickable(isEnable);
        this.f55474t.setImageResource(isEnable ? C8207R.drawable.ic_group_invite : C8207R.drawable.ic_group_invite_disable);
    }

    public void setData(final Group groupInfo) {
        int addMem;
        int modifyExpose;
        if (groupInfo == null) {
            return;
        }
        this.f55476v = groupInfo;
        if (groupInfo.getGroupAuth() == null || groupInfo.getGroupAuth().getModifyName() != 1) {
            this.f55459e.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            this.f55459e.setCompoundDrawablePadding((int) C6514d.m23592a(this.f55455a, 0.0f));
            this.f55458d.setOnClickListener(null);
        } else {
            this.f55459e.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, getResources().getDrawable(C8207R.drawable.ic_right_arrow), (Drawable) null);
            this.f55459e.setCompoundDrawablePadding((int) C6514d.m23592a(this.f55455a, 6.0f));
            this.f55458d.setOnClickListener(new ViewOnClickListenerC15776d(groupInfo));
            this.f55469o.setOnClickListener(new ViewOnClickListenerC15777e());
            if (this.f55476v.getIsCheck() == 1) {
                this.f55453A.setText("需要身份验证");
            } else {
                this.f55453A.setText("允许任何人加入");
            }
        }
        try {
            this.f55459e.setText(groupInfo.getName());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        this.f55460f.setVisibility(8);
        this.f55460f.setOnClickListener(new ViewOnClickListenerC15778f());
        if (groupInfo.getCreateTime() > 0) {
            this.f55464j.setText(new SimpleDateFormat(C37317b.f137893b).format(new Date(groupInfo.getCreateTime())));
        }
        this.f55462h.setText(groupInfo.getCreateRealName());
        this.f55465k.setText(groupInfo.getTopic_Count() + "个");
        if (groupInfo.getMem_count() >= 0) {
            this.f55466l.setText("(" + groupInfo.getMem_count() + "人)");
        }
        if (groupInfo.getLogo_img() == null) {
            this.f55470p.setPhotoList(groupInfo.getPhotoList());
        } else {
            this.f55470p.setUrl(groupInfo.getLogo_img().getLitimg());
        }
        this.f55470p.setOnClickListener(new ViewOnClickListenerC15779g(groupInfo));
        this.f55471q.setChecked(this.f55473s.m54435r(groupInfo.getBbsid()));
        this.f55471q.setOnCheckedChangeListener(new C15780h(groupInfo));
        if (groupInfo.getGroupAuth() != null) {
            addMem = groupInfo.getGroupAuth().getAddMem();
            this.f55477w = groupInfo.getGroupAuth().getDelMem();
            modifyExpose = groupInfo.getGroupAuth().getModifyExpose();
        } else {
            addMem = 0;
            modifyExpose = 0;
        }
        if (addMem == 1) {
            this.f55474t.setVisibility(0);
            this.f55474t.setOnClickListener(new ViewOnClickListenerC15781i());
        } else {
            this.f55474t.setVisibility(8);
        }
        this.f55472r.setOnCheckedChangeListener(null);
        if (modifyExpose == 1) {
            this.f55472r.setChecked(this.f55476v.getIsShow() == 1);
            this.f55472r.setOnCheckedChangeListener(new C15782j());
        } else {
            this.f55478x.setVisibility(8);
            this.f55480z.setText(groupInfo.getIspublicName());
        }
        if (groupInfo.getGroupAuth() == null || groupInfo.getGroupAuth().getShowBarcode() != 1) {
            this.f55461g.setVisibility(8);
            return;
        }
        this.f55461g.setVisibility(0);
        this.f55461g.setOnClickListener(new ViewOnClickListenerC15773a());
        this.f55463i.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, getResources().getDrawable(C8207R.drawable.ic_right_arrow), (Drawable) null);
    }

    public void setGroupAvatar(Bitmap avatar) {
        this.f55470p.setImageBitmap(avatar);
    }

    public void setGroupInfoHeaderListener(InterfaceC15783k groupInfoHeaderListener) {
        this.f55467m = groupInfoHeaderListener;
    }

    /* renamed from: h */
    public void m60975h(int uId) {
        getContext().startActivity(C24702w.m101055b(getContext(), null, uId + ""));
    }

    public ViewGroupInfoHeader(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f55468n = C25836a.m105597h();
        this.f55473s = C14147i.m54424l(context, AccountManager.m97946E().m97969F().getUid());
        m60973f(context);
    }

    public ViewGroupInfoHeader(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f55468n = C25836a.m105597h();
        this.f55473s = C14147i.m54424l(context, AccountManager.m97946E().m97969F().getUid());
        m60973f(context);
    }
}
