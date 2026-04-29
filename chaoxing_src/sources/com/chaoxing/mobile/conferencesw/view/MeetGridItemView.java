package com.chaoxing.mobile.conferencesw.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.conferencehx.LessonMember;
import com.chaoxing.mobile.conferencesw.C11350s1;
import com.chaoxing.mobile.conferencesw.UserStatusData;
import com.chaoxing.mobile.conferencesw.bean.MeetRole;
import com.chaoxing.mobile.widget.roundedimageview.RoundedImageView;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.manager.C24197p;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p1084xf.C41392k;
import p1084xf.C41394m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MeetGridItemView extends RelativeLayout {

    /* renamed from: u */
    public static final String f38711u = "MeetGridItemView";

    /* renamed from: a */
    public RoundedImageView f38712a;

    /* renamed from: b */
    public MicStatusWithNameView f38713b;

    /* renamed from: c */
    public MeetSurfaceViewContainer f38714c;

    /* renamed from: d */
    public UserStatusData f38715d;

    /* renamed from: e */
    public Observer<UserStatusData> f38716e;

    /* renamed from: f */
    public ImageView f38717f;

    /* renamed from: g */
    public ImageView f38718g;

    /* renamed from: h */
    public ViewGroup f38719h;

    /* renamed from: i */
    public LiveData<ContactPersonInfo> f38720i;

    /* renamed from: j */
    public long f38721j;

    /* renamed from: k */
    public boolean f38722k;

    /* renamed from: l */
    public InterfaceC11382c f38723l;

    /* renamed from: m */
    public int f38724m;

    /* renamed from: n */
    public int f38725n;

    /* renamed from: o */
    public boolean f38726o;

    /* renamed from: p */
    public InterfaceC11383d f38727p;

    /* renamed from: q */
    public float f38728q;

    /* renamed from: r */
    public float f38729r;

    /* renamed from: s */
    public float f38730s;

    /* renamed from: t */
    public float f38731t;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.view.MeetGridItemView$a */
    public class C11380a implements Observer<UserStatusData> {
        public C11380a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable UserStatusData userStatusData) {
            if (MeetGridItemView.this.f38725n == MeetGridItemView.this.f38724m) {
                MeetGridItemView.this.m43745j();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.view.MeetGridItemView$b */
    public class C11381b implements Observer<ContactPersonInfo> {

        /* renamed from: a */
        public final /* synthetic */ String f38733a;

        public C11381b(final String val$puid) {
            this.f38733a = val$puid;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ContactPersonInfo personInfo) {
            if (MeetGridItemView.this.f38715d == null) {
                return;
            }
            if (personInfo != null) {
                if (TextUtils.equals(personInfo.getPuid(), MeetGridItemView.this.f38715d.getPuid())) {
                    LessonMember lessonMemberM43612u = C11350s1.m43545A().m43612u(personInfo);
                    if (MeetGridItemView.this.f38715d != null) {
                        MeetGridItemView.this.f38715d.setLessonMember(lessonMemberM43612u);
                    }
                    C26119y.m106942q(MeetGridItemView.this.getContext(), lessonMemberM43612u.getPic(), MeetGridItemView.this.f38712a, C25727R.drawable.icon_user_head_portrait);
                    MeetGridItemView.this.f38713b.f38801b.setText(personInfo.getShowName());
                    MeetGridItemView.this.f38720i.removeObserver(this);
                    return;
                }
                return;
            }
            if (TextUtils.equals(this.f38733a, MeetGridItemView.this.f38713b.f38801b.getTag().toString())) {
                ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
                contactPersonInfo.setPuid(this.f38733a);
                contactPersonInfo.setName(this.f38733a);
                C26119y.m106942q(MeetGridItemView.this.getContext(), contactPersonInfo.getPic(), MeetGridItemView.this.f38712a, C25727R.drawable.icon_user_head_portrait);
                MeetGridItemView.this.f38713b.f38801b.setText(contactPersonInfo.getShowName());
                MeetGridItemView.this.f38720i.removeObserver(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.view.MeetGridItemView$c */
    public interface InterfaceC11382c {
        /* renamed from: a */
        void mo43420a(UserStatusData statusData);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.view.MeetGridItemView$d */
    public interface InterfaceC11383d {
        /* renamed from: H */
        int mo43421H();
    }

    public MeetGridItemView(Context context) {
        this(context, null);
    }

    private void setPhoneCalling(UserStatusData mStatusData) {
        if (!mStatusData.containStatus(1) && mStatusData.mView != null && !mStatusData.containStatus(8)) {
            this.f38719h.setVisibility(8);
        } else if (mStatusData.containStatus(8)) {
            this.f38719h.setVisibility(0);
        } else {
            this.f38719h.setVisibility(8);
        }
    }

    /* renamed from: f */
    public final void m43741f(TextView textView) {
        textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.icon_lesson_audit, 0);
        textView.setCompoundDrawablePadding(10);
    }

    /* renamed from: j */
    public void m43745j() {
        setVisibility(0);
        AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
        String str = f38711u;
        abstractC6346oM22919d.mo22905d(str, "updateVideoStatusOnView...uid=" + this.f38715d.mUid + "--isMainFloat===" + this.f38722k + "---isShowMinium==" + this.f38726o);
        setRoleText(this.f38715d);
        if (!this.f38715d.containStatus(1)) {
            UserStatusData userStatusData = this.f38715d;
            if (userStatusData.mView != null && !userStatusData.containStatus(8)) {
                C6335d.m22919d().mo22905d(str, "updateVideoStatusOnView VIDEO =" + this.f38715d.mUid);
                this.f38719h.setVisibility(8);
                this.f38712a.setVisibility(8);
                if (this.f38714c.getMeetingSurfaceView() != this.f38715d.mView) {
                    this.f38714c.m43767b();
                    C6335d.m22919d().mo22905d(str, "------updateVideoStatusOnView---------222222222=--isMainFloat===" + this.f38722k + "---isShowMinium==" + this.f38726o);
                    ViewGroup viewGroup = this.f38715d.mView;
                    if (viewGroup.getParent() != null) {
                        if (viewGroup.getParent() instanceof MeetSurfaceViewContainer) {
                            ((MeetSurfaceViewContainer) viewGroup.getParent()).m43767b();
                        } else if (viewGroup.getParent() instanceof ScaleRootView) {
                            ((ScaleRootView) viewGroup.getParent()).removeView(viewGroup);
                        } else if (viewGroup.getParent() instanceof ViewGroup) {
                            ((ViewGroup) viewGroup.getParent()).removeView(viewGroup);
                        }
                    }
                    this.f38714c.m43766a(viewGroup, new RelativeLayout.LayoutParams(-1, -1));
                }
                this.f38714c.setVisibility(0);
                return;
            }
        }
        C6335d.m22919d().mo22905d(str, "updateVideoStatusOnView Audio =" + this.f38715d.mUid);
        if (this.f38715d.containStatus(8)) {
            this.f38719h.setVisibility(0);
        } else {
            this.f38719h.setVisibility(8);
        }
        this.f38712a.setVisibility(0);
        this.f38714c.setVisibility(8);
    }

    public MeetGridItemView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f38722k = false;
        this.f38726o = false;
        this.f38728q = 0.0f;
        this.f38729r = 0.0f;
        this.f38730s = 0.0f;
        this.f38731t = 0.0f;
        m43742g();
    }

    @Subscribe
    public void dealEvent(C41394m event) {
        int i11 = event.f150595a;
        int i12 = event.f150596b;
        this.f38725n = i12;
        UserStatusData userStatusData = this.f38715d;
        if (userStatusData != null && i11 == userStatusData.mUid && i12 == this.f38724m) {
            C6335d.m22919d().mo22909i(f38711u, "dealEvent");
            m43745j();
        }
    }

    public int getCurrentPage() {
        return this.f38725n;
    }

    public UserStatusData getStatusData() {
        return this.f38715d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        UserStatusData userStatusData = this.f38715d;
        if (userStatusData != null) {
            userStatusData.getLiveDataStatus().removeObserver(this.f38716e);
        }
        EventBus.getDefault().unregister(this);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (this.f38726o) {
            return super.onTouchEvent(event);
        }
        if (event.getAction() != 1) {
            if (event.getAction() == 0) {
                this.f38728q = event.getX();
                this.f38729r = event.getY();
                this.f38730s = 0.0f;
                this.f38731t = 0.0f;
            } else if (event.getAction() == 2) {
                this.f38730s = Math.max(Math.abs(event.getX() - this.f38728q), this.f38730s);
                this.f38731t = Math.max(Math.abs(event.getY() - this.f38729r), this.f38731t);
            }
            return true;
        }
        C6335d.m22919d().mo22909i("setOnTouchListener", "--distaceX==" + this.f38730s + "----distaceY===" + this.f38731t);
        if (Math.abs(this.f38730s) <= 5.0f && Math.abs(this.f38731t) <= 5.0f) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j11 = this.f38721j;
            if (jCurrentTimeMillis - j11 > 1000) {
                this.f38721j = jCurrentTimeMillis;
            } else if (jCurrentTimeMillis - j11 <= 500) {
                if (this.f38723l != null && (this.f38722k || C11350s1.m43545A().m43574M() > 1)) {
                    if (this.f38722k) {
                        this.f38723l.mo43420a(null);
                    } else {
                        this.f38723l.mo43420a(this.f38715d);
                    }
                }
                return true;
            }
        }
        return false;
    }

    public void setCurrentPage(int currentPage) {
        this.f38725n = currentPage;
    }

    public void setListener(InterfaceC11382c listener) {
        this.f38723l = listener;
    }

    public void setMainFloat(boolean mainFloat) {
        this.f38722k = mainFloat;
    }

    public void setOnGetCurrentPageListener(InterfaceC11383d onGetCurrentPageListener) {
        this.f38727p = onGetCurrentPageListener;
    }

    public void setPage(int page) {
        this.f38724m = page;
    }

    public void setShowMinium(boolean showMinium) {
        this.f38726o = showMinium;
    }

    private void setRoleText(UserStatusData mStatusData) {
        MeetRole role = mStatusData.getRole();
        this.f38717f.setVisibility(8);
        this.f38718g.setVisibility(8);
        if (C11350s1.m43563i0(role)) {
            this.f38717f.setVisibility(0);
            this.f38717f.setImageResource(C8207R.drawable.icon_course_order);
            return;
        }
        if (role == MeetRole.ASSISTANT) {
            this.f38717f.setVisibility(0);
            this.f38717f.setImageResource(C8207R.drawable.icon_course_teacher);
        } else if (role == MeetRole.SPECTATOR) {
            this.f38717f.setVisibility(0);
            this.f38717f.setImageResource(C8207R.drawable.icon_lesson_audit_grid_bg);
        } else if (role == MeetRole.ASS_SPECTATOR) {
            this.f38717f.setVisibility(0);
            this.f38717f.setImageResource(C8207R.drawable.icon_course_teacher);
        }
    }

    /* renamed from: g */
    public final void m43742g() {
        LayoutInflater.from(getContext()).inflate(C8207R.layout.meeting_next_page_fragment_item, this);
        this.f38712a = (RoundedImageView) findViewById(C8207R.id.roundImage);
        this.f38713b = (MicStatusWithNameView) findViewById(C8207R.id.vg_mic_name);
        this.f38717f = (ImageView) findViewById(C8207R.id.iv_role);
        this.f38718g = (ImageView) findViewById(C8207R.id.iv_audit);
        this.f38713b.setFrom(2);
        this.f38714c = (MeetSurfaceViewContainer) findViewById(C8207R.id.rl_surface);
        ViewGroup viewGroup = (ViewGroup) findViewById(C8207R.id.rl_call);
        this.f38719h = viewGroup;
        viewGroup.setVisibility(8);
        setBackgroundColor(-14342098);
        this.f38716e = new C11380a();
    }

    /* renamed from: h */
    public final void m43743h() {
        C6335d.m22919d().mo22909i(f38711u, "loadUserData");
        String puid = this.f38715d.getPuid();
        this.f38713b.f38801b.setTag(puid);
        this.f38713b.f38801b.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        this.f38713b.f38801b.setCompoundDrawablePadding(0);
        LiveData<ContactPersonInfo> liveData = this.f38720i;
        if (liveData != null) {
            liveData.removeObservers((LifecycleOwner) getContext());
        }
        LiveData<ContactPersonInfo> liveDataM98589n = C24197p.m98584k(getContext()).m98589n(puid);
        this.f38720i = liveDataM98589n;
        liveDataM98589n.observe((LifecycleOwner) getContext(), new C11381b(puid));
    }

    /* renamed from: i */
    public final void m43744i() {
        C6335d.m22919d().mo22909i(f38711u, "updateUserData");
        LessonMember lessonMember = this.f38715d.getLessonMember();
        if (lessonMember != null && !TextUtils.isEmpty(lessonMember.getUsername())) {
            this.f38713b.f38801b.setText(lessonMember.getUsername());
        }
        m43743h();
    }

    /* renamed from: k */
    public final void m43746k() {
        C6335d.m22919d().mo22909i(f38711u, "updateView");
        if (this.f38715d == null) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        this.f38713b.f38800a.setNomalStaus(true);
        this.f38713b.f38800a.setUserId(this.f38715d.mUid);
        if (getContext() instanceof LifecycleOwner) {
            this.f38715d.getLiveDataStatus().observe((LifecycleOwner) getContext(), this.f38716e);
        } else {
            this.f38715d.getLiveDataStatus().observeForever(this.f38716e);
        }
        InterfaceC11383d interfaceC11383d = this.f38727p;
        if (interfaceC11383d != null) {
            this.f38725n = interfaceC11383d.mo43421H();
        }
        if (this.f38725n == this.f38724m) {
            m43745j();
        }
        m43744i();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBus.getDefault().register(this);
    }

    public void setStatusData(UserStatusData statusData) {
        C6335d.m22919d().mo22909i(f38711u, "setStatusData");
        UserStatusData userStatusData = this.f38715d;
        if (userStatusData != null) {
            userStatusData.getLiveDataStatus().removeObserver(this.f38716e);
        }
        this.f38715d = statusData;
        m43746k();
    }

    @Subscribe
    public void showCurrent(C41392k event) {
        this.f38725n = event.m167654a();
        if (this.f38715d != null && event.m167654a() == this.f38724m) {
            C6335d.m22919d().mo22909i(f38711u, "dealEvent");
            m43745j();
        }
    }
}
