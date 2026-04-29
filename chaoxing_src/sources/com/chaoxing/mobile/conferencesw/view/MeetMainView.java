package com.chaoxing.mobile.conferencesw.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.chaoxing.mobile.conferencesw.C11350s1;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.conferencesw.UserStatusData;
import com.chaoxing.mobile.conferencesw.view.MainView;
import com.chaoxing.mobile.conferencesw.view.MeetGridItemView;
import com.chaoxing.study.account.AccountManager;
import ga.C33328b;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p1084xf.C41389h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MeetMainView extends RelativeLayout {

    /* renamed from: j */
    public static final String f38754j = "MeetMainView";

    /* renamed from: a */
    public MainView f38755a;

    /* renamed from: b */
    public MeetGridItemView f38756b;

    /* renamed from: c */
    public UserStatusData f38757c;

    /* renamed from: d */
    public ViolationPageView f38758d;

    /* renamed from: e */
    public int f38759e;

    /* renamed from: f */
    public boolean f38760f;

    /* renamed from: g */
    public boolean f38761g;

    /* renamed from: h */
    public List<String> f38762h;

    /* renamed from: i */
    public InterfaceC11394c f38763i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.view.MeetMainView$a */
    public class C11392a implements MeetGridItemView.InterfaceC11382c {
        public C11392a() {
        }

        @Override // com.chaoxing.mobile.conferencesw.view.MeetGridItemView.InterfaceC11382c
        /* renamed from: a */
        public void mo43420a(UserStatusData statusData) {
            boolean z11 = true;
            int i11 = 0;
            if (C11350s1.m43545A().m43619y() != null && !C11350s1.m43545A().m43619y().containStatus(1)) {
                i11 = C11350s1.m43545A().m43619y().mUid;
                z11 = false;
            }
            MeetMainView.this.setExChangeData(statusData);
            if (!z11 && MeetMainView.this.f38763i != null) {
                MeetMainView.this.f38763i.mo43407a(i11);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.view.MeetMainView$b */
    public interface InterfaceC11393b {
        /* renamed from: b */
        void mo43408b();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.view.MeetMainView$c */
    public interface InterfaceC11394c {
        /* renamed from: F */
        void mo43406F(UserStatusData statusData);

        /* renamed from: a */
        void mo43407a(int uid);
    }

    public MeetMainView(Context context) {
        super(context);
        this.f38759e = 0;
        this.f38760f = false;
        this.f38761g = false;
        m43761e();
    }

    /* renamed from: d */
    public void m43760d() {
        if (this.f38758d.getParent() != null) {
            ((ViewGroup) this.f38758d.getParent()).removeView(this.f38758d);
        }
        addView(this.f38758d, new RelativeLayout.LayoutParams(-1, -1));
    }

    /* renamed from: e */
    public void m43761e() {
        this.f38755a = new MainView(getContext());
        this.f38756b = new MeetGridItemView(getContext());
        this.f38758d = new ViolationPageView(getContext());
        addView(this.f38755a, new RelativeLayout.LayoutParams(-1, -1));
        this.f38756b.setMainFloat(true);
        this.f38756b.setPage(0);
        this.f38756b.setListener(new C11392a());
    }

    /* renamed from: f */
    public boolean m43762f() {
        return this.f38761g;
    }

    /* renamed from: g */
    public void m43763g() {
        MainView mainView = this.f38755a;
        if (mainView != null) {
            mainView.m43719u();
        }
    }

    public MainView getMainView() {
        return this.f38755a;
    }

    /* renamed from: i */
    public void m43765i(int deskTop) {
        this.f38755a.m43724z(deskTop);
    }

    public void setCreateNoteNow(boolean createNoteNow) {
        this.f38761g = createNoteNow;
        this.f38755a.setCreateNoteNow(createNoteNow);
    }

    public void setCurrentPage(int currentPage) {
        this.f38759e = currentPage;
        if (currentPage != 0 || C11350s1.m43545A().m43619y() == null) {
            return;
        }
        m43764h();
    }

    public void setExChangeData(UserStatusData exChangeData) {
        if (exChangeData != null && !C33328b.m135101a(getContext())) {
            LessonOnlineManager.m41729V3().m41891I7();
            return;
        }
        C11350s1.m43545A().m43609s0(exChangeData);
        if (exChangeData != null) {
            C11350s1.m43545A().m43613u0(true);
        } else {
            C11350s1.m43545A().m43613u0(false);
        }
        m43764h();
    }

    public void setIsFullScreen(boolean isFullScreen) {
        MainView mainView = this.f38755a;
        if (mainView != null) {
            mainView.setIsFullScreen(isFullScreen);
        }
    }

    public void setMainViewListener(MainView.InterfaceC11378g mainViewListener) {
        MainView mainView = this.f38755a;
        if (mainView != null) {
            mainView.setMainViewListener(mainViewListener);
        }
    }

    public void setScreenCloseListener(InterfaceC11393b screenCloseListener) {
        MainView mainView = this.f38755a;
        if (mainView != null) {
            mainView.setScreenCloseListener(screenCloseListener);
        }
    }

    public void setScreenOrientation(int isFullScreen) {
        MainView mainView = this.f38755a;
        if (mainView != null) {
            mainView.setScreenOrientation(isFullScreen);
        }
    }

    public void setScreenSharePersonBottomMargin(int measuredHeight) {
        MainView mainView = this.f38755a;
        if (mainView != null) {
            mainView.setScreenSharePersonBottomMargin(measuredHeight);
        }
    }

    public void setScrollToOldPositionListener(InterfaceC11394c scrollToOldPositionListener) {
        this.f38763i = scrollToOldPositionListener;
    }

    public void setSpeekPuids(List<String> speekPuids) {
        this.f38762h = speekPuids;
        MainView mainView = this.f38755a;
        if (mainView != null) {
            mainView.setSpeekPuids(speekPuids);
        }
    }

    public void setStatusData(UserStatusData statusData) {
        this.f38757c = statusData;
        m43764h();
    }

    /* renamed from: b */
    public void m43758b() {
        boolean z11;
        int childCount = getChildCount();
        if (childCount > 0) {
            z11 = false;
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt != null && childAt != this.f38756b) {
                    removeView(childAt);
                } else if (childAt != null && childAt == this.f38756b) {
                    z11 = true;
                }
            }
        } else {
            z11 = false;
        }
        this.f38756b.setBackgroundResource(0);
        if (!z11) {
            if (this.f38756b.getParent() != null) {
                ((ViewGroup) this.f38756b.getParent()).removeView(this.f38756b);
            }
            addView(this.f38756b, new RelativeLayout.LayoutParams(-1, -1));
        }
    }

    /* renamed from: c */
    public void m43759c() {
        boolean z11;
        int childCount = getChildCount();
        if (childCount > 0) {
            z11 = false;
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt != null && childAt != this.f38755a) {
                    removeView(childAt);
                } else if (childAt != null && childAt == this.f38755a) {
                    z11 = true;
                }
            }
        } else {
            z11 = false;
        }
        this.f38755a.setBackgroundResource(0);
        if (!z11) {
            if (this.f38755a.getParent() != null) {
                ((ViewGroup) this.f38755a.getParent()).removeView(this.f38755a);
            }
            addView(this.f38755a, new RelativeLayout.LayoutParams(-1, -1));
        }
    }

    /* renamed from: h */
    public final void m43764h() {
        UserStatusData userStatusDataM43619y = C11350s1.m43545A().m43619y();
        if (C11350s1.m43545A().m43619y() == null) {
            C11350s1.m43545A().m43613u0(false);
            InterfaceC11394c interfaceC11394c = this.f38763i;
            if (interfaceC11394c != null) {
                interfaceC11394c.mo43406F(null);
            }
            this.f38760f = false;
            this.f38755a.setStatusData(this.f38757c);
            m43759c();
            m43760d();
            return;
        }
        UserStatusData userStatusDataM43571J = C11350s1.m43545A().m43571J(AccountManager.m97946E().m97969F().getPuid());
        if (C11350s1.m43545A().m43587e0()) {
            this.f38760f = true;
            UserStatusData userStatusData = this.f38757c;
            if (userStatusData == null) {
                if (TextUtils.equals(userStatusDataM43619y.mUid + "", AccountManager.m97946E().m97969F().getPuid())) {
                    InterfaceC11394c interfaceC11394c2 = this.f38763i;
                    if (interfaceC11394c2 != null) {
                        interfaceC11394c2.mo43406F(null);
                    }
                } else {
                    InterfaceC11394c interfaceC11394c3 = this.f38763i;
                    if (interfaceC11394c3 != null) {
                        interfaceC11394c3.mo43406F(userStatusDataM43571J);
                    }
                }
            } else if (C11350s1.m43559c0(userStatusData.getUid())) {
                InterfaceC11394c interfaceC11394c4 = this.f38763i;
                if (interfaceC11394c4 != null) {
                    interfaceC11394c4.mo43406F(userStatusDataM43571J);
                }
            } else {
                InterfaceC11394c interfaceC11394c5 = this.f38763i;
                if (interfaceC11394c5 != null) {
                    interfaceC11394c5.mo43406F(this.f38757c);
                }
            }
            this.f38756b.setStatusData(userStatusDataM43619y);
            m43758b();
        } else {
            this.f38760f = false;
            if (userStatusDataM43619y == null) {
                InterfaceC11394c interfaceC11394c6 = this.f38763i;
                if (interfaceC11394c6 != null) {
                    interfaceC11394c6.mo43406F(null);
                }
            } else {
                InterfaceC11394c interfaceC11394c7 = this.f38763i;
                if (interfaceC11394c7 != null) {
                    interfaceC11394c7.mo43406F(userStatusDataM43619y);
                }
            }
            if (userStatusDataM43619y != null) {
                UserStatusData userStatusData2 = this.f38757c;
                if (userStatusData2 == null) {
                    this.f38756b.setStatusData(userStatusDataM43571J);
                    m43758b();
                } else {
                    this.f38755a.setStatusData(userStatusData2);
                    m43759c();
                }
            } else {
                this.f38755a.setStatusData(this.f38757c);
                m43759c();
            }
        }
        m43760d();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBus.getDefault().register(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        EventBus.getDefault().unregister(this);
        super.onDetachedFromWindow();
    }

    @Subscribe
    public void scaleVideoLeave(C41389h event) {
        m43764h();
    }

    public MeetMainView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f38759e = 0;
        this.f38760f = false;
        this.f38761g = false;
        m43761e();
    }
}
