package com.chaoxing.mobile.conferencesw.view;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.bumptech.glide.load.engine.AbstractC5467h;
import com.bumptech.glide.request.C5576h;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.conferencesw.C11330m;
import com.chaoxing.mobile.conferencesw.C11350s1;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.conferencesw.UserStatusData;
import com.chaoxing.mobile.conferencesw.bean.LessonGroup;
import com.chaoxing.mobile.conferencesw.bean.TokenInfo;
import com.chaoxing.mobile.conferencesw.view.MeetMainView;
import com.chaoxing.mobile.widget.roundedimageview.RoundedImageView;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.manager.C24197p;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p1084xf.C41397p;
import p1084xf.C41402u;
import p584ft.C33147g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MainView extends RelativeLayout {

    /* renamed from: N */
    public static float f38640N = 0.12f;

    /* renamed from: O */
    public static float f38641O = 0.42f;

    /* renamed from: P */
    public static float f38642P = 0.2f;

    /* renamed from: Q */
    public static final int f38643Q = 1007;

    /* renamed from: R */
    public static final int f38644R = 1008;

    /* renamed from: A */
    public int f38645A;

    /* renamed from: B */
    public LiveData<ContactPersonInfo> f38646B;

    /* renamed from: C */
    public long f38647C;

    /* renamed from: D */
    public Observer<List<UserStatusData>> f38648D;

    /* renamed from: E */
    public boolean f38649E;

    /* renamed from: F */
    public boolean f38650F;

    /* renamed from: G */
    public List<String> f38651G;

    /* renamed from: H */
    public int f38652H;

    /* renamed from: I */
    public Handler f38653I;

    /* renamed from: J */
    public int f38654J;

    /* renamed from: K */
    public int f38655K;

    /* renamed from: L */
    public final Observer<UserStatusData> f38656L;

    /* renamed from: M */
    public InterfaceC11378g f38657M;

    /* renamed from: a */
    public String f38658a;

    /* renamed from: b */
    public UserStatusData f38659b;

    /* renamed from: c */
    public RoundedImageView f38660c;

    /* renamed from: d */
    public ScaleRootView f38661d;

    /* renamed from: e */
    public TextView f38662e;

    /* renamed from: f */
    public View f38663f;

    /* renamed from: g */
    public TextView f38664g;

    /* renamed from: h */
    public TextView f38665h;

    /* renamed from: i */
    public LinearLayout f38666i;

    /* renamed from: j */
    public TextView f38667j;

    /* renamed from: k */
    public RelativeLayout f38668k;

    /* renamed from: l */
    public MeetMainView.InterfaceC11393b f38669l;

    /* renamed from: m */
    public View f38670m;

    /* renamed from: n */
    public boolean f38671n;

    /* renamed from: o */
    public int f38672o;

    /* renamed from: p */
    public ImageView f38673p;

    /* renamed from: q */
    public RelativeLayout f38674q;

    /* renamed from: r */
    public MainMemberView f38675r;

    /* renamed from: s */
    public View f38676s;

    /* renamed from: t */
    public View f38677t;

    /* renamed from: u */
    public MeetWaterView f38678u;

    /* renamed from: v */
    public Comparator<UserStatusData> f38679v;

    /* renamed from: w */
    public MeetBlackBoardTextView f38680w;

    /* renamed from: x */
    public MeetBlackBoardTextView f38681x;

    /* renamed from: y */
    public long f38682y;

    /* renamed from: z */
    public ImageView f38683z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.view.MainView$a */
    public class HandlerC11372a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC11372a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.what == 1007 && MainView.this.f38682y > 0) {
                MainView.this.f38682y = 0L;
                MainView.this.m43723y();
            } else if (msg.what == 1008) {
                C6784m.m24779o(MainView.this.f38666i, false);
            }
            sendEmptyMessageDelayed(1007, 1000L);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.view.MainView$b */
    public class ViewOnClickListenerC11373b implements View.OnClickListener {
        public ViewOnClickListenerC11373b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            int i11;
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C33147g.m134601b(500L)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            boolean zM42186r5 = LessonOnlineManager.m41729V3().m42186r5();
            int iM42143m6 = LessonOnlineManager.m41729V3().m42143m6(zM42186r5);
            LessonOnlineManager.m41729V3().m41940O8(!zM42186r5);
            C6335d.m22919d().m23008u().mo22905d(MainView.this.f38658a, "muteScreenShareAudio code->" + iM42143m6 + " enable:" + zM42186r5);
            if (iM42143m6 == 0) {
                MainView.this.m43709A();
                Context context = MainView.this.getContext();
                if (!zM42186r5) {
                    i11 = C8207R.string.course_online_stop_screen_music_open_toast;
                } else {
                    i11 = C8207R.string.course_online_stop_screen_music_close_toast;
                }
                C6518a.m23605j(context, i11).m23618n(17, 0, 0).m23623s();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.view.MainView$c */
    public class ViewOnClickListenerC11374c implements View.OnClickListener {
        public ViewOnClickListenerC11374c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C33147g.m134601b(500L)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (MainView.this.f38669l != null) {
                MainView.this.f38669l.mo43408b();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.view.MainView$d */
    public class C11375d implements Observer<List<UserStatusData>> {
        public C11375d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<UserStatusData> userStatusData) {
            if (MainView.this.f38659b == null || (MainView.this.f38659b != null && C11350s1.m43559c0(MainView.this.f38659b.mUid))) {
                if (MainView.this.f38682y != -1) {
                    MainView.m43701d(MainView.this);
                } else {
                    MainView.this.f38682y = 1L;
                    MainView.this.f38653I.sendEmptyMessage(1007);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.view.MainView$e */
    public class C11376e implements Observer<UserStatusData> {
        public C11376e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(UserStatusData statusData) {
            if (statusData != null) {
                boolean z11 = MainView.this.f38677t != null && MainView.this.f38677t.getVisibility() == 0;
                if (!statusData.containStatus(16)) {
                    if (z11) {
                        C6784m.m24779o(MainView.this.f38677t, false);
                    }
                } else {
                    if (z11) {
                        return;
                    }
                    if (MainView.this.f38677t != null) {
                        TextView textView = (TextView) MainView.this.f38677t.findViewById(C8207R.id.tv_tip);
                        C6784m.m24777m(textView, statusData.getSharePauseTip());
                        C6784m.m24779o(textView, !LessonOnlineManager.m41729V3().f37285s1);
                    }
                    C6784m.m24779o(MainView.this.f38677t, true);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.view.MainView$f */
    public class C11377f implements C24197p.h {

        /* renamed from: a */
        public final /* synthetic */ String f38688a;

        /* renamed from: b */
        public final /* synthetic */ TextView f38689b;

        public C11377f(final String val$puid, final TextView val$textView) {
            this.f38688a = val$puid;
            this.f38689b = val$textView;
        }

        @Override // com.chaoxing.study.contacts.manager.C24197p.h
        /* renamed from: a */
        public void mo40633a() {
            if (!C26119y.m106919e0(MainView.this.getContext()) && TextUtils.equals(this.f38688a, this.f38689b.getTag().toString())) {
                C6784m.m24777m(this.f38689b, this.f38688a);
            }
        }

        @Override // com.chaoxing.study.contacts.manager.C24197p.h
        /* renamed from: b */
        public void mo40634b(ContactPersonInfo personInfo) {
            if (!C26119y.m106919e0(MainView.this.getContext()) && TextUtils.equals(this.f38688a, this.f38689b.getTag().toString())) {
                if (personInfo == null) {
                    personInfo = new ContactPersonInfo();
                    personInfo.setUid(this.f38688a);
                }
                C6784m.m24777m(this.f38689b, personInfo.getShowName());
                C11350s1.m43545A().m43618x0(personInfo);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.view.MainView$g */
    public interface InterfaceC11378g {
        /* renamed from: a */
        void m43727a(boolean show);
    }

    public MainView(Context context) {
        super(context);
        this.f38658a = MainView.class.getSimpleName();
        this.f38671n = false;
        this.f38672o = 0;
        this.f38682y = -1L;
        this.f38645A = 0;
        this.f38649E = false;
        this.f38650F = false;
        this.f38652H = (int) C6514d.m23592a(getContext(), 22.0f);
        this.f38653I = new HandlerC11372a(Looper.getMainLooper());
        this.f38654J = (int) C6514d.m23592a(getContext(), 5.0f);
        this.f38655K = (int) C6514d.m23592a(getContext(), 61.0f);
        this.f38656L = new C11376e();
        m43713o();
    }

    /* renamed from: m */
    public final synchronized void m43711m() {
        this.f38659b.getLiveDataStatus().removeObserver(this.f38656L);
        this.f38659b.getLiveDataStatus().observe((LifecycleOwner) getContext(), this.f38656L);
    }

    /* renamed from: d */
    public static /* synthetic */ long m43701d(MainView mainView) {
        long j11 = mainView.f38682y;
        mainView.f38682y = 1 + j11;
        return j11;
    }

    private void setSharePersonVisible(boolean show) {
        C6784m.m24779o(this.f38666i, show);
        this.f38653I.removeMessages(1008);
        if (show && this.f38671n) {
            this.f38653I.sendEmptyMessageDelayed(1008, C23470c.f86893b);
        }
        InterfaceC11378g interfaceC11378g = this.f38657M;
        if (interfaceC11378g != null) {
            interfaceC11378g.m43727a(show);
        }
    }

    /* renamed from: A */
    public void m43709A() {
        if (this.f38665h != null) {
            boolean zM42186r5 = LessonOnlineManager.m41729V3().m42186r5();
            this.f38665h.setText(zM42186r5 ? C8207R.string.course_online_stop_screen_music_open : C8207R.string.course_online_stop_screen_music_close);
            if (getContext() != null) {
                this.f38665h.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, getContext().getDrawable(zM42186r5 ? C8207R.drawable.icon_open_screen_music_in_lession : C8207R.drawable.icon_close_screen_music_in_lession), (Drawable) null, (Drawable) null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0059 A[PHI: r2
  0x0059: PHI (r2v3 java.lang.String) = (r2v2 java.lang.String), (r2v2 java.lang.String), (r2v11 java.lang.String) binds: [B:12:0x0038, B:14:0x003e, B:16:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    @Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void dealEvent(C41402u event) {
        String str;
        String str2;
        String str3;
        String str4;
        UserStatusData userStatusData = this.f38659b;
        if (userStatusData == null || !C11350s1.m43560d0(userStatusData.mUid) || C11350s1.m43559c0(this.f38659b.mUid)) {
            return;
        }
        int i11 = C11330m.f38439k;
        int i12 = C11330m.f38440l;
        String str5 = C11330m.f38441m;
        int i13 = C11330m.f38442n;
        String str6 = C11330m.f38443o;
        if (i11 <= 0) {
            this.f38678u.setVisibility(8);
            return;
        }
        String name = AccountManager.m97946E().m97969F().getName();
        List<String> list = C11330m.f38444p;
        if (list == null || list.isEmpty()) {
            str = "";
        } else {
            name = C11330m.f38444p.get(0);
            if (C11330m.f38444p.size() >= 2) {
                str = C11330m.f38444p.get(1);
            }
        }
        if (!TextUtils.isEmpty(str5) && i13 == 1) {
            str2 = str5;
            str3 = "";
            str4 = str3;
        } else if (TextUtils.isEmpty(str6) || i13 != 2) {
            str2 = name;
            str3 = str;
            str4 = "";
        } else {
            str4 = str6;
            str2 = "";
            str3 = str2;
        }
        this.f38678u.m43781k(str2, str3, i11, i12, str4);
        this.f38678u.setVisibility(0);
        this.f38678u.setRotation(-45.0f);
    }

    /* renamed from: l */
    public final void m43710l() {
        if (this.f38648D != null) {
            C11350s1.m43545A().m43616w().removeObserver(this.f38648D);
        }
        if (getContext() instanceof LifecycleOwner) {
            C11350s1.m43545A().m43616w().observe((LifecycleOwner) getContext(), this.f38648D);
        } else {
            C11350s1.m43545A().m43616w().observeForever(this.f38648D);
        }
    }

    /* renamed from: n */
    public final void m43712n() {
        RelativeLayout.LayoutParams layoutParams;
        RelativeLayout relativeLayout = this.f38668k;
        if (relativeLayout == null || (layoutParams = (RelativeLayout.LayoutParams) relativeLayout.getLayoutParams()) == null) {
            return;
        }
        if (this.f38650F) {
            layoutParams.topMargin = this.f38652H;
            C6784m.m24779o(this.f38675r, false);
            C6784m.m24779o(this.f38674q, false);
            return;
        }
        this.f38652H = (int) C6514d.m23592a(getContext(), 22.0f);
        C6784m.m24779o(this.f38674q, true);
        if (this.f38672o == 2) {
            layoutParams.topMargin = (int) getResources().getDimension(C8207R.dimen.lesson_blackboard_margin_top_landscape);
            this.f38673p.setBackgroundResource(C8207R.drawable.icon_online_course_table_landscape);
        } else {
            layoutParams.topMargin = (int) getResources().getDimension(C8207R.dimen.lesson_blackboard_margin_top);
            this.f38673p.setBackgroundResource(C8207R.drawable.icon_online_course_table);
        }
    }

    /* renamed from: p */
    public boolean m43714p() {
        return this.f38650F;
    }

    /* renamed from: q */
    public final boolean m43715q(String puid) {
        List<String> list = this.f38651G;
        return list != null && list.contains(puid);
    }

    /* renamed from: r */
    public void m43716r() {
        if (TextUtils.isEmpty(C11330m.f38445q) || C11350s1.m43545A().m43569G() != null) {
            this.f38683z.setImageResource(0);
            this.f38683z.setVisibility(8);
        } else {
            this.f38683z.setVisibility(0);
            C5576h c5576h = new C5576h();
            c5576h.mo18325s(AbstractC5467h.f16001a).mo18272H0(false).mo18308f().mo18338y0(this.f38683z.getDrawable()).mo18339z(new ColorDrawable(0)).mo18259B(new ColorDrawable(0));
            C26119y.m106952v(getContext(), C11330m.f38445q, this.f38683z, c5576h);
        }
    }

    public void setCreateNoteNow(boolean createNoteNow) {
        this.f38650F = createNoteNow;
        m43723y();
    }

    public void setIsFullScreen(boolean isFullScreen) {
        this.f38671n = isFullScreen;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f38666i.getLayoutParams();
        if (isFullScreen) {
            marginLayoutParams.bottomMargin = (int) C6514d.m23592a(getContext(), 5.0f);
        } else {
            marginLayoutParams.bottomMargin = this.f38655K;
        }
        this.f38666i.setLayoutParams(marginLayoutParams);
        setSharePersonVisible(this.f38661d.getVisibility() == 0);
    }

    public void setMainViewListener(InterfaceC11378g mainViewListener) {
        this.f38657M = mainViewListener;
    }

    public void setScreenCloseListener(MeetMainView.InterfaceC11393b screenCloseListener) {
        this.f38669l = screenCloseListener;
    }

    public void setScreenOrientation(int screenOrientation) {
        this.f38672o = screenOrientation;
        m43723y();
    }

    public void setScreenSharePersonBottomMargin(int measuredHeight) {
        int i11 = this.f38654J;
        if (measuredHeight + i11 <= this.f38655K) {
            return;
        }
        this.f38655K = measuredHeight + i11;
        setIsFullScreen(this.f38671n);
    }

    public void setShowMinium(boolean showMinium) {
        this.f38649E = showMinium;
        this.f38661d.setShowMinium(showMinium);
    }

    public void setSpeekPuids(List<String> speekPuids) {
        this.f38651G = speekPuids;
    }

    public void setStatusData(UserStatusData statusData) {
        this.f38659b = statusData;
        m43723y();
    }

    /* renamed from: t */
    public final void m43718t() {
        if (this.f38672o == 2 || this.f38650F) {
            C6784m.m24779o(this.f38675r, false);
        } else {
            C6784m.m24779o(this.f38675r, true);
        }
    }

    /* renamed from: u */
    public void m43719u() {
        View view = this.f38663f;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    /* renamed from: x */
    public final boolean m43722x(List<UserStatusData> userStatusDatas) {
        if (this.f38679v == null) {
            this.f38679v = new Comparator() { // from class: com.chaoxing.mobile.conferencesw.view.f
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return MainView.m43698a(this.f38913a, (UserStatusData) obj, (UserStatusData) obj2);
                }
            };
        }
        int i11 = 0;
        while (true) {
            int i12 = i11 + 1;
            if (i11 >= 5) {
                return false;
            }
            try {
                Collections.sort(userStatusDatas, this.f38679v);
                return true;
            } catch (Exception e11) {
                e11.printStackTrace();
                i11 = i12;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x010f A[PHI: r1
  0x010f: PHI (r1v15 java.lang.String) = (r1v14 java.lang.String), (r1v14 java.lang.String), (r1v20 java.lang.String) binds: [B:34:0x00ee, B:36:0x00f4, B:38:0x0104] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0128  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m43723y() {
        String str;
        String str2;
        String str3;
        String str4;
        this.f38680w.setVisibility(8);
        View view = this.f38677t;
        if (view != null && view.getVisibility() != 8) {
            C6784m.m24779o(this.f38677t, false);
        }
        m43712n();
        UserStatusData userStatusData = this.f38659b;
        if (userStatusData == null || (userStatusData != null && C11350s1.m43559c0(userStatusData.mUid))) {
            m43716r();
            m43721w();
            m43720v();
            this.f38678u.setVisibility(8);
            this.f38663f.setVisibility(8);
            this.f38661d.setVisibility(8);
            this.f38662e.setVisibility(8);
            this.f38668k.setVisibility(0);
            this.f38674q.setVisibility(this.f38650F ? 8 : 0);
            this.f38676s.setVisibility(0);
            this.f38660c.setVisibility(8);
            setSharePersonVisible(false);
            if (this.f38649E) {
                this.f38675r.setVisibility(8);
                UserStatusData userStatusData2 = this.f38659b;
                if (userStatusData2 == null || !C11350s1.m43559c0(userStatusData2.mUid)) {
                    this.f38660c.setVisibility(8);
                } else {
                    this.f38660c.setVisibility(0);
                    C26119y.m106942q(getContext(), AccountManager.m97946E().m97969F().getPic(), this.f38660c, C25727R.drawable.icon_user_head_portrait);
                }
            } else {
                m43718t();
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(C11350s1.m43545A().m43573L());
                m43722x(arrayList);
                this.f38675r.setStatusDatas(arrayList);
            }
            this.f38670m.setBackgroundColor(-8363449);
            return;
        }
        this.f38676s.setVisibility(8);
        this.f38668k.setVisibility(8);
        this.f38674q.setVisibility(8);
        this.f38662e.setVisibility(8);
        this.f38675r.setVisibility(8);
        setSharePersonVisible(false);
        this.f38660c.setVisibility(8);
        this.f38670m.setBackgroundColor(-14078413);
        if (!C11350s1.m43560d0(this.f38659b.mUid)) {
            if (this.f38659b == null) {
                if (this.f38661d.getMeetingSurfaceView() != null) {
                    ScaleRootView scaleRootView = this.f38661d;
                    scaleRootView.removeView(scaleRootView.getMeetingSurfaceView());
                }
                this.f38661d.removeAllViews();
                this.f38661d.setVisibility(8);
                this.f38678u.setVisibility(8);
                return;
            }
            this.f38683z.setImageResource(0);
            this.f38683z.setVisibility(8);
            setSharePersonVisible(false);
            if (this.f38659b.containStatus(1)) {
                if (this.f38661d.getMeetingSurfaceView() != null) {
                    ScaleRootView scaleRootView2 = this.f38661d;
                    scaleRootView2.removeView(scaleRootView2.getMeetingSurfaceView());
                }
                this.f38661d.removeAllViews();
                this.f38661d.setVisibility(8);
            } else {
                this.f38661d.setVisibility(0);
                if (this.f38659b.mView != null) {
                    ViewGroup meetingSurfaceView = this.f38661d.getMeetingSurfaceView();
                    ViewGroup viewGroup = this.f38659b.mView;
                    if (meetingSurfaceView != viewGroup) {
                        if (viewGroup.getParent() != null) {
                            ((ViewGroup) viewGroup.getParent()).removeView(viewGroup);
                        }
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                        layoutParams.gravity = 17;
                        if (this.f38661d.getMeetingSurfaceView() != null) {
                            ScaleRootView scaleRootView3 = this.f38661d;
                            scaleRootView3.removeView(scaleRootView3.getMeetingSurfaceView());
                        }
                        this.f38661d.removeAllViews();
                        this.f38661d.m43819a(viewGroup, layoutParams);
                    }
                }
                this.f38660c.setVisibility(8);
            }
            this.f38678u.setVisibility(8);
            return;
        }
        m43711m();
        m43716r();
        m43721w();
        m43720v();
        if (C11350s1.m43559c0(this.f38659b.mUid)) {
            this.f38663f.setVisibility(0);
            this.f38661d.setVisibility(8);
            this.f38678u.setVisibility(8);
            return;
        }
        this.f38661d.setVisibility(0);
        if (this.f38659b.mView != null) {
            ViewGroup meetingSurfaceView2 = this.f38661d.getMeetingSurfaceView();
            ViewGroup viewGroup2 = this.f38659b.mView;
            if (meetingSurfaceView2 != viewGroup2) {
                if (viewGroup2.getParent() != null) {
                    ((ViewGroup) viewGroup2.getParent()).removeView(viewGroup2);
                }
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
                layoutParams2.gravity = 17;
                if (this.f38661d.getMeetingSurfaceView() != null) {
                    ScaleRootView scaleRootView4 = this.f38661d;
                    scaleRootView4.removeView(scaleRootView4.getMeetingSurfaceView());
                }
                this.f38661d.removeAllViews();
                this.f38661d.m43819a(viewGroup2, layoutParams2);
            }
        }
        int i11 = C11330m.f38439k;
        int i12 = C11330m.f38440l;
        String str5 = C11330m.f38441m;
        int i13 = C11330m.f38442n;
        String str6 = C11330m.f38443o;
        if (i11 > 0) {
            String name = AccountManager.m97946E().m97969F().getName();
            List<String> list = C11330m.f38444p;
            if (list == null || list.isEmpty()) {
                str = "";
                if (TextUtils.isEmpty(str5) && i13 == 1) {
                    str2 = str5;
                    str4 = "";
                    str3 = str4;
                } else if (TextUtils.isEmpty(str6) && i13 == 2) {
                    str3 = str6;
                    str2 = "";
                    str4 = str2;
                } else {
                    str2 = name;
                    str3 = "";
                    str4 = str;
                }
                this.f38678u.m43781k(str2, str4, i11, i12, str3);
                this.f38678u.setVisibility(0);
                this.f38678u.setRotation(-45.0f);
            } else {
                name = C11330m.f38444p.get(0);
                if (C11330m.f38444p.size() >= 2) {
                    str = C11330m.f38444p.get(1);
                }
                if (TextUtils.isEmpty(str5)) {
                    if (TextUtils.isEmpty(str6)) {
                        str2 = name;
                        str3 = "";
                        str4 = str;
                        this.f38678u.m43781k(str2, str4, i11, i12, str3);
                        this.f38678u.setVisibility(0);
                        this.f38678u.setRotation(-45.0f);
                    }
                }
            }
        } else {
            this.f38678u.setVisibility(8);
        }
        if (this.f38649E) {
            setSharePersonVisible(false);
            return;
        }
        m43717s(C11350s1.m43549F(this.f38659b.mUid) + "", this.f38667j);
    }

    /* renamed from: z */
    public void m43724z(int deskTop) {
        RelativeLayout.LayoutParams layoutParams;
        int i11 = this.f38652H + deskTop;
        this.f38652H = i11;
        if (i11 < C6514d.m23592a(getContext(), 22.0f)) {
            this.f38652H = (int) C6514d.m23592a(getContext(), 22.0f);
        }
        if (!this.f38650F || (layoutParams = (RelativeLayout.LayoutParams) this.f38668k.getLayoutParams()) == null) {
            return;
        }
        layoutParams.topMargin = this.f38652H;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0089  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ int m43698a(MainView mainView, UserStatusData userStatusData, UserStatusData userStatusData2) {
        mainView.getClass();
        if (userStatusData.getUid() != C11350s1.m43545A().f38513i) {
            if (userStatusData2.getUid() != C11350s1.m43545A().f38513i) {
                if (mainView.m43715q(userStatusData.getUid() + "")) {
                    if (!mainView.m43715q(userStatusData2.getUid() + "")) {
                        return -1;
                    }
                }
                if (!mainView.m43715q(userStatusData.getUid() + "")) {
                    if (!mainView.m43715q(userStatusData2.getUid() + "")) {
                        if (userStatusData2.getRole() != userStatusData.getRole()) {
                            return Integer.compare(userStatusData.getRole().value, userStatusData2.getRole().value);
                        }
                        boolean zContainStatus = userStatusData.containStatus(4);
                        if (zContainStatus != userStatusData2.containStatus(4)) {
                            if (zContainStatus) {
                                return -1;
                            }
                        } else {
                            boolean zContainStatus2 = userStatusData.containStatus(2);
                            if ((!zContainStatus2) != (!userStatusData2.containStatus(2))) {
                                if (!zContainStatus2) {
                                    return -1;
                                }
                            } else {
                                if (!zContainStatus2) {
                                    return Long.compare(userStatusData2.getStatusChangeTime(2, false), userStatusData.getStatusChangeTime(2, false));
                                }
                                return Long.compare(userStatusData.getJoinTime(), userStatusData2.getJoinTime());
                            }
                        }
                    }
                }
            }
            return 1;
        }
        return -1;
    }

    /* renamed from: o */
    public final void m43713o() {
        LayoutInflater.from(getContext()).inflate(C8207R.layout.meeting_main_page_fragment, this);
        this.f38670m = findViewById(C8207R.id.item);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(C8207R.id.rl_in_lesson);
        this.f38668k = relativeLayout;
        relativeLayout.setVisibility(8);
        this.f38683z = (ImageView) findViewById(C8207R.id.iv_room_bg);
        this.f38680w = (MeetBlackBoardTextView) findViewById(C8207R.id.tv_theme);
        this.f38681x = (MeetBlackBoardTextView) findViewById(C8207R.id.tv_title);
        this.f38673p = (ImageView) findViewById(C8207R.id.iv_in_lesson_bottom);
        RelativeLayout relativeLayout2 = (RelativeLayout) findViewById(C8207R.id.rl_in_lesson_bottom);
        this.f38674q = relativeLayout2;
        relativeLayout2.setVisibility(8);
        View viewFindViewById = findViewById(C8207R.id.iv_in_lesson_top);
        this.f38676s = viewFindViewById;
        viewFindViewById.setVisibility(8);
        View viewFindViewById2 = findViewById(C8207R.id.ll_share_pause);
        this.f38677t = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        this.f38660c = (RoundedImageView) findViewById(C8207R.id.roundImage);
        this.f38661d = (ScaleRootView) findViewById(C8207R.id.rl_surface);
        this.f38662e = (TextView) findViewById(C8207R.id.tv_voice);
        this.f38663f = findViewById(C8207R.id.ll_screen_share);
        this.f38664g = (TextView) findViewById(C8207R.id.tv_share_now);
        this.f38665h = (TextView) findViewById(C8207R.id.tv_share_stop_screen_music);
        this.f38666i = (LinearLayout) findViewById(C8207R.id.ll_screenshare_person);
        this.f38667j = (TextView) findViewById(C8207R.id.tv_screenshare_person);
        MainMemberView mainMemberView = (MainMemberView) findViewById(C8207R.id.mainMemberView);
        this.f38675r = mainMemberView;
        mainMemberView.setVisibility(8);
        MeetWaterView meetWaterView = (MeetWaterView) findViewById(C8207R.id.meetWaterView);
        this.f38678u = meetWaterView;
        meetWaterView.setVisibility(8);
        setSharePersonVisible(false);
        this.f38663f.setVisibility(8);
        this.f38660c.setVisibility(8);
        this.f38662e.setVisibility(8);
        this.f38665h.setOnClickListener(new ViewOnClickListenerC11373b());
        this.f38664g.setOnClickListener(new ViewOnClickListenerC11374c());
        this.f38648D = new C11375d();
        m43710l();
        m43709A();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m43710l();
        EventBus.getDefault().register(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        if (C11350s1.m43545A().m43616w() != null) {
            C11350s1.m43545A().m43616w().removeObserver(this.f38648D);
        }
        EventBus.getDefault().unregister(this);
        this.f38653I.removeCallbacksAndMessages(null);
        UserStatusData userStatusData = this.f38659b;
        if (userStatusData != null) {
            userStatusData.getLiveDataStatus().removeObserver(this.f38656L);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    @Subscribe
    public void onRoomBgChange(C41397p event) {
        m43716r();
    }

    /* renamed from: s */
    public final void m43717s(String puid, TextView textView) {
        textView.setTag(puid);
        C24197p.m98584k(getContext()).m98590o(puid, new C11377f(puid, textView));
    }

    /* renamed from: v */
    public final void m43720v() {
        LessonGroup lessonGroupM42026Z3;
        TokenInfo tokenInfo = LessonOnlineManager.m41732W3(getContext()).f37209Q;
        if (tokenInfo != null && (lessonGroupM42026Z3 = LessonOnlineManager.m41732W3(getContext()).m42026Z3(tokenInfo.getGroupid())) != null) {
            this.f38680w.setText(LessonOnlineManager.m41732W3(getContext()).m41936O4());
            this.f38680w.setVisibility(0);
            this.f38681x.setMaxLines(2);
            this.f38681x.setText(lessonGroupM42026Z3.getGroupName());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0054  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m43721w() {
        String strM42238x3 = LessonOnlineManager.m41732W3(getContext()).m42238x3();
        String strM41944P4 = LessonOnlineManager.m41732W3(getContext()).m41944P4();
        if (!TextUtils.isEmpty(strM41944P4)) {
            if (!TextUtils.equals(strM41944P4, strM42238x3 + "的课堂")) {
                if (!TextUtils.equals(strM41944P4, strM42238x3 + "'s Class")) {
                    this.f38681x.setText(strM41944P4);
                } else {
                    this.f38681x.setText(C8207R.string.course_online_welcome);
                }
            }
        }
        this.f38681x.setMaxLines(3);
    }

    public MainView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f38658a = MainView.class.getSimpleName();
        this.f38671n = false;
        this.f38672o = 0;
        this.f38682y = -1L;
        this.f38645A = 0;
        this.f38649E = false;
        this.f38650F = false;
        this.f38652H = (int) C6514d.m23592a(getContext(), 22.0f);
        this.f38653I = new HandlerC11372a(Looper.getMainLooper());
        this.f38654J = (int) C6514d.m23592a(getContext(), 5.0f);
        this.f38655K = (int) C6514d.m23592a(getContext(), 61.0f);
        this.f38656L = new C11376e();
        m43713o();
    }
}
