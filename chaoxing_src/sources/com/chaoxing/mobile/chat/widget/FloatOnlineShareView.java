package com.chaoxing.mobile.chat.widget;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.conferencesw.C11350s1;
import com.chaoxing.mobile.conferencesw.CmdMeetRtcBroadcastScreenActivity;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.conferencesw.UserStatusData;
import com.chaoxing.mobile.conferencesw.bean.AgoraAudioVolumeInfo;
import com.chaoxing.mobile.conferencesw.bean.LessonGroupData;
import com.chaoxing.mobile.conferencesw.bean.TokenInfo;
import com.chaoxing.mobile.conferencesw.view.MainView;
import com.chaoxing.mobile.conferencesw.view.MeetGridItemView;
import com.chaoxing.mobile.conferencesw.view.ZoomView;
import com.chaoxing.mobile.conferenceys.C11442b;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.agora.rtc2.IRtcEngineEventHandler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import p1084xf.C41393l;
import p684jg.C35147f;
import p693js.C35189c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class FloatOnlineShareView extends LinearLayout implements LessonOnlineManager.InterfaceC10943b5, View.OnClickListener {

    /* renamed from: x */
    public static final String f34091x = "FloatOnlineShareView";

    /* renamed from: y */
    public static int f34092y = 1000;

    /* renamed from: z */
    public static final int f34093z = 1008;

    /* renamed from: a */
    public WindowManager f34094a;

    /* renamed from: b */
    public ImageView f34095b;

    /* renamed from: c */
    public RelativeLayout f34096c;

    /* renamed from: d */
    public Comparator<UserStatusData> f34097d;

    /* renamed from: e */
    public WindowManager.LayoutParams f34098e;

    /* renamed from: f */
    public List<String> f34099f;

    /* renamed from: g */
    public List<UserStatusData> f34100g;

    /* renamed from: h */
    public List<UserStatusData> f34101h;

    /* renamed from: i */
    public long f34102i;

    /* renamed from: j */
    public DialogC8106g f34103j;

    /* renamed from: k */
    public Handler f34104k;

    /* renamed from: l */
    public View f34105l;

    /* renamed from: m */
    public ZoomView f34106m;

    /* renamed from: n */
    public C10154d f34107n;

    /* renamed from: o */
    public LiveData<UserStatusData> f34108o;

    /* renamed from: p */
    public Observer f34109p;

    /* renamed from: q */
    public UserStatusData f34110q;

    /* renamed from: r */
    public View f34111r;

    /* renamed from: s */
    public UserStatusData f34112s;

    /* renamed from: t */
    public Observer f34113t;

    /* renamed from: u */
    public int f34114u;

    /* renamed from: v */
    public int f34115v;

    /* renamed from: w */
    public List<AgoraAudioVolumeInfo> f34116w;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum OrientationType {
        ORIENTATION_LANDSCAPE,
        ORIENTATION_PORTRAIT,
        AUTO
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.FloatOnlineShareView$a */
    public class HandlerC10151a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC10151a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.what == FloatOnlineShareView.f34092y) {
                if (FloatOnlineShareView.this.isAttachedToWindow()) {
                    FloatOnlineShareView.this.m38711N();
                }
                sendEmptyMessageDelayed(FloatOnlineShareView.f34092y, C23470c.f86893b);
            } else if (msg.what == 1008) {
                if (FloatOnlineShareView.this.f34102i > 0) {
                    FloatOnlineShareView.this.f34102i = 0L;
                    C6335d.m22919d().mo22909i(FloatOnlineShareView.f34091x, "-----handleMessage----");
                    FloatOnlineShareView.this.m38708I();
                }
                sendEmptyMessageDelayed(1008, 1000L);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.FloatOnlineShareView$b */
    public class C10152b implements ZoomView.InterfaceC11412a {
        public C10152b() {
        }

        @Override // com.chaoxing.mobile.conferencesw.view.ZoomView.InterfaceC11412a
        /* renamed from: b */
        public void mo38746b(float scale) {
            FloatOnlineShareView.this.f34098e.width = (int) (FloatOnlineShareView.this.f34106m.getOriginalWidth() * scale);
            FloatOnlineShareView.this.f34098e.height = (int) (FloatOnlineShareView.this.f34106m.getOriginalHeight() * scale);
            C6335d.m22919d().m23008u().mo22909i(FloatOnlineShareView.f34091x, FloatOnlineShareView.this.f34107n.f34119a + " = scale = windowManagerParams.width = " + FloatOnlineShareView.this.f34098e.width);
            if (FloatOnlineShareView.this.isAttachedToWindow()) {
                FloatOnlineShareView.this.f34094a.updateViewLayout(FloatOnlineShareView.this.f34105l, FloatOnlineShareView.this.f34098e);
            }
        }

        @Override // com.chaoxing.mobile.conferencesw.view.ZoomView.InterfaceC11412a
        /* renamed from: c */
        public void mo38747c() {
            int i11;
            int iM23593b;
            int width;
            int iM23593b2 = (int) C6514d.m23593b(FloatOnlineShareView.this.getContext(), FloatOnlineShareView.this.f34098e.width);
            int iM23593b3 = (int) C6514d.m23593b(FloatOnlineShareView.this.getContext(), FloatOnlineShareView.this.f34098e.height);
            C6335d.m22919d().mo22905d(FloatOnlineShareView.f34091x, iM23593b2 + " = scaleFinish = " + iM23593b3);
            boolean z11 = iM23593b2 < iM23593b3;
            if (iM23593b2 >= iM23593b3) {
                iM23593b2 = iM23593b3;
            }
            float f11 = iM23593b2;
            if (f11 < 105.0f) {
                FloatOnlineShareView.this.f34107n.f34119a = z11 ? 90 : 160;
                FloatOnlineShareView.this.f34107n.f34120b = z11 ? 160 : 90;
            } else if (f11 >= 105.0f && f11 < 135.0f) {
                FloatOnlineShareView.this.f34107n.f34119a = z11 ? 120 : 214;
                FloatOnlineShareView.this.f34107n.f34120b = z11 ? 214 : 120;
            } else if (f11 >= 135.0f && f11 < 175.0f) {
                FloatOnlineShareView.this.f34107n.f34119a = z11 ? 150 : 266;
                FloatOnlineShareView.this.f34107n.f34120b = z11 ? 266 : 150;
            } else if (f11 > 175.0f) {
                if (z11 || (width = C6515e.m23597b(FloatOnlineShareView.this.f34094a).getWidth()) >= FloatOnlineShareView.m38731x(375.0f)) {
                    i11 = 200;
                    iM23593b = 355;
                } else {
                    iM23593b = ((int) C6514d.m23593b(FloatOnlineShareView.this.getContext(), width)) - 20;
                    i11 = (int) (((iM23593b * 1.0f) / 355.0f) * 200.0f);
                }
                FloatOnlineShareView.this.f34107n.f34119a = z11 ? i11 : iM23593b;
                C10154d c10154d = FloatOnlineShareView.this.f34107n;
                if (!z11) {
                    iM23593b = i11;
                }
                c10154d.f34120b = iM23593b;
            }
            FloatOnlineShareView.this.f34098e.width = FloatOnlineShareView.m38731x(FloatOnlineShareView.this.f34107n.f34119a);
            FloatOnlineShareView.this.f34098e.height = FloatOnlineShareView.m38731x(FloatOnlineShareView.this.f34107n.f34120b);
            C6335d.m22919d().m23008u().mo22909i(FloatOnlineShareView.f34091x, FloatOnlineShareView.this.f34107n.f34119a + " = scaleFinish = size = " + FloatOnlineShareView.this.f34107n.f34120b);
            if (FloatOnlineShareView.this.isAttachedToWindow()) {
                FloatOnlineShareView.this.f34094a.updateViewLayout(FloatOnlineShareView.this.f34105l, FloatOnlineShareView.this.f34098e);
                FloatOnlineShareView.this.f34106m.setScale(((FloatOnlineShareView.this.f34098e.width * 1.0f) / FloatOnlineShareView.this.f34106m.getOriginalWidth()) * 1.0f);
            }
        }

        @Override // com.chaoxing.mobile.conferencesw.view.ZoomView.InterfaceC11412a
        /* renamed from: d */
        public void mo38748d(float actionX, float actionY) {
            FloatOnlineShareView.this.f34098e.x = (int) actionX;
            FloatOnlineShareView.this.f34098e.y = (int) actionY;
            C6335d.m22919d().mo22905d(FloatOnlineShareView.f34091x, FloatOnlineShareView.this.f34098e.x + " = translation = " + FloatOnlineShareView.this.f34098e.y);
            if (FloatOnlineShareView.this.isAttachedToWindow()) {
                FloatOnlineShareView.this.f34094a.updateViewLayout(FloatOnlineShareView.this.f34105l, FloatOnlineShareView.this.f34098e);
            }
        }

        @Override // com.chaoxing.mobile.conferencesw.view.ZoomView.InterfaceC11412a
        public void onClick() {
            C6335d.m22919d().m23008u().mo22909i(FloatOnlineShareView.f34091x, " setTranslationListener onClick ");
            FloatOnlineShareView.this.m38737H();
        }

        @Override // com.chaoxing.mobile.conferencesw.view.ZoomView.InterfaceC11412a
        /* renamed from: a */
        public void mo38745a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.FloatOnlineShareView$c */
    public class C10153c implements Observer<UserStatusData> {
        public C10153c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(UserStatusData userStatusData) {
            FloatOnlineShareView.this.setScreenOrientation(userStatusData);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.FloatOnlineShareView$d */
    public static class C10154d {

        /* renamed from: a */
        public int f34119a;

        /* renamed from: b */
        public int f34120b;

        public C10154d(int width, int height) {
            this.f34119a = width;
            this.f34120b = height;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I */
    public void m38708I() {
        ArrayList arrayList = new ArrayList();
        Iterator it = new ArrayList(C11350s1.m43545A().m43573L()).iterator();
        while (it.hasNext()) {
            arrayList.add((UserStatusData) it.next());
        }
        this.f34100g.clear();
        this.f34101h.clear();
        this.f34101h.addAll(arrayList);
        this.f34100g.addAll(this.f34101h);
        if (m38710L()) {
            this.f34104k.removeMessages(1008);
            this.f34102i = -1L;
            m38706C();
        }
    }

    /* renamed from: L */
    private boolean m38710L() {
        if (this.f34097d == null) {
            this.f34097d = new LessonOnlineManager.C11077x4(this.f34099f);
        }
        int i11 = 0;
        while (true) {
            int i12 = i11 + 1;
            if (i11 >= 5) {
                return false;
            }
            try {
                Collections.sort(this.f34100g, this.f34097d);
                return true;
            } catch (Exception e11) {
                e11.printStackTrace();
                i11 = i12;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N */
    public void m38711N() {
        List<AgoraAudioVolumeInfo> list = this.f34116w;
        if (list == null || list.isEmpty()) {
            this.f34099f.clear();
            LessonOnlineManager.m41729V3().m41826A8();
            this.f34104k.removeMessages(f34092y);
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        while (i11 < this.f34116w.size()) {
            AgoraAudioVolumeInfo agoraAudioVolumeInfo = this.f34116w.get(i11);
            if (System.currentTimeMillis() - agoraAudioVolumeInfo.updateTime > C23470c.f86893b) {
                this.f34116w.remove(i11);
                LessonOnlineManager.m41729V3().m42243x8(agoraAudioVolumeInfo.uid);
                i11--;
            } else {
                String str = agoraAudioVolumeInfo.uid + "";
                if (C35189c.m139842N(getContext()).m139873P(str) == null) {
                    new ContactPersonInfo().setUid(str);
                }
                arrayList.add(str);
            }
            i11++;
        }
        this.f34099f.clear();
        this.f34099f.addAll(arrayList);
        m38710L();
        m38706C();
    }

    /* renamed from: b */
    public static /* synthetic */ void m38713b(FloatOnlineShareView floatOnlineShareView, List list) {
        floatOnlineShareView.f34101h.clear();
        floatOnlineShareView.f34101h.addAll(list);
        if (C11350s1.m43545A().m43568B() == null) {
            return;
        }
        long j11 = floatOnlineShareView.f34102i;
        if (j11 != -1) {
            floatOnlineShareView.f34102i = j11 + 1;
        } else {
            floatOnlineShareView.f34102i = 1L;
            floatOnlineShareView.f34104k.sendEmptyMessage(1008);
        }
    }

    /* renamed from: f */
    public static /* synthetic */ void m38717f(FloatOnlineShareView floatOnlineShareView) {
        LiveData<UserStatusData> liveData = floatOnlineShareView.f34108o;
        if (liveData != null) {
            liveData.removeObserver(floatOnlineShareView.f34109p);
        }
        C11350s1.m43545A().m43616w().removeObserver(floatOnlineShareView.f34113t);
        if (floatOnlineShareView.f34098e != null) {
            LessonOnlineManager.m41732W3(floatOnlineShareView.getContext()).m41900J8(floatOnlineShareView.f34098e.x);
            LessonOnlineManager.m41732W3(floatOnlineShareView.getContext()).m41908K8(floatOnlineShareView.f34098e.y);
        } else {
            LessonOnlineManager.m41732W3(floatOnlineShareView.getContext()).m41900J8(-1);
            LessonOnlineManager.m41732W3(floatOnlineShareView.getContext()).m41908K8(-1);
        }
        LessonOnlineManager.m41732W3(floatOnlineShareView.getContext()).f37253i = floatOnlineShareView.f34107n;
        try {
            floatOnlineShareView.f34094a.removeViewImmediate(floatOnlineShareView.f34105l);
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e(f34091x, "close", e11);
        }
    }

    private void setViewSize(UserStatusData userStatusData) {
        if (userStatusData == this.f34110q) {
            return;
        }
        LiveData<UserStatusData> liveData = this.f34108o;
        if (liveData != null) {
            liveData.removeObserver(this.f34109p);
        }
        if (userStatusData == null) {
            return;
        }
        C6335d.m22919d().mo22909i(f34091x, "setViewSize userStatusData = " + userStatusData.getUid());
        if (userStatusData.getScreenLiveDataStatus() != null) {
            LiveData<UserStatusData> screenLiveDataStatus = userStatusData.getScreenLiveDataStatus();
            this.f34108o = screenLiveDataStatus;
            screenLiveDataStatus.observeForever(this.f34109p);
        }
    }

    /* renamed from: z */
    private AgoraAudioVolumeInfo m38732z(int uid) {
        for (AgoraAudioVolumeInfo agoraAudioVolumeInfo : this.f34116w) {
            if (agoraAudioVolumeInfo.uid == uid) {
                return agoraAudioVolumeInfo;
            }
        }
        return null;
    }

    /* renamed from: E */
    public void m38734E(UserStatusData mStatusData, boolean mute) {
        if (mStatusData == null || mStatusData.containStatus(1)) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f34091x, "------muteVideo---------mute===" + mute + "----uid===" + mStatusData.mUid);
        LessonOnlineManager.m41732W3(getContext()).m42121ja(mStatusData.mUid, mute);
    }

    /* renamed from: F */
    public void m38735F() {
        this.f34098e = new WindowManager.LayoutParams();
        C10154d c10154d = LessonOnlineManager.m41732W3(getContext()).f37253i;
        this.f34107n = c10154d;
        if (c10154d == null) {
            this.f34107n = new C10154d(90, 160);
        }
        this.f34114u = LessonOnlineManager.m41732W3(getContext()).m42079f4();
        int iM42088g4 = LessonOnlineManager.m41732W3(getContext()).m42088g4();
        this.f34115v = iM42088g4;
        if (this.f34114u < 0 && iM42088g4 < 0) {
            this.f34114u = C35147f.m139471n(getContext(), this.f34107n.f34119a + 15);
            this.f34115v = C35147f.m139472o(getContext(), 140, true);
        }
        this.f34106m = (ZoomView) this.f34105l.findViewById(C8207R.id.zoom);
        m38739M(this.f34105l);
        m38739M(this.f34106m);
        this.f34095b = (ImageView) this.f34105l.findViewById(C8207R.id.iv_close);
        this.f34096c = (RelativeLayout) this.f34105l.findViewById(C8207R.id.rl_video);
        m38738J();
        this.f34106m.m43836f(this.f34114u, this.f34115v);
        this.f34106m.setTranslationListener(new C10152b());
        m38705B();
    }

    /* renamed from: J */
    public final void m38738J() {
        C10154d c10154d = this.f34107n;
        int i11 = c10154d.f34119a;
        int i12 = c10154d.f34120b;
        if (i11 > i12) {
            this.f34106m.m43835e((90.0f / i12) * 1.0f, (200.0f / i12) * 1.0f);
        } else {
            this.f34106m.m43835e((90.0f / i11) * 1.0f, (200.0f / i11) * 1.0f);
        }
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        View view = this.f34105l;
        return view != null ? view.isAttachedToWindow() : super.isAttachedToWindow();
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    public void onAudioVolumeIndication(final IRtcEngineEventHandler.AudioVolumeInfo[] audioVolumeInfos, int i11) {
        this.f34104k.post(new Runnable() { // from class: com.chaoxing.mobile.chat.widget.h0
            @Override // java.lang.Runnable
            public final void run() {
                FloatOnlineShareView.m38712a(this.f34620a, audioVolumeInfos);
            }
        });
    }

    public void setStatusData(UserStatusData statusData) {
        if (statusData == null) {
            return;
        }
        m38734E(statusData, false);
        if (C11350s1.m43560d0(statusData.mUid)) {
            if (!(this.f34111r instanceof MainView)) {
                MainView mainView = new MainView(getContext());
                this.f34111r = mainView;
                mainView.setBackgroundResource(C8207R.drawable.radius_5900000_10dp);
                ((MainView) this.f34111r).setShowMinium(true);
                this.f34096c.removeAllViews();
                this.f34096c.addView(this.f34111r, new RelativeLayout.LayoutParams(-1, -1));
            }
            ((MainView) this.f34111r).setStatusData(statusData);
            return;
        }
        if (!(this.f34111r instanceof MeetGridItemView)) {
            MeetGridItemView meetGridItemView = new MeetGridItemView(getContext());
            this.f34111r = meetGridItemView;
            meetGridItemView.setBackgroundResource(C8207R.drawable.radius_5900000_10dp);
            ((MeetGridItemView) this.f34111r).setShowMinium(true);
            this.f34096c.removeAllViews();
            this.f34096c.addView(this.f34111r, new RelativeLayout.LayoutParams(-1, -1));
        }
        ((MeetGridItemView) this.f34111r).setStatusData(statusData);
    }

    /* renamed from: u */
    public final void m38741u(UserStatusData userStatusData, OrientationType defaultTpye) {
        View view;
        if (userStatusData == null || (view = this.f34105l) == null) {
            C6335d.m22919d().m23008u().mo22907e(f34091x, " checkVideoLayoutParams = nulll");
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (defaultTpye == OrientationType.ORIENTATION_LANDSCAPE) {
            m38733A(this.f34105l, true);
        } else if (defaultTpye != OrientationType.ORIENTATION_PORTRAIT && userStatusData.getWidth() > userStatusData.getHeight()) {
            m38733A(this.f34105l, true);
        } else {
            m38733A(this.f34105l, false);
        }
        this.f34105l.setLayoutParams(layoutParams);
        WindowManager.LayoutParams layoutParams2 = this.f34098e;
        if (layoutParams2 != null) {
            layoutParams2.width = layoutParams.width;
            layoutParams2.height = layoutParams.height;
            C6335d.m22919d().mo22909i(f34091x, layoutParams.width + " width setViewSize onChanged height = " + layoutParams.height);
            this.f34094a.updateViewLayout(this.f34105l, this.f34098e);
            m38739M(this.f34106m);
        }
    }

    /* renamed from: w */
    public void m38743w() {
        DialogC8106g dialogC8106g = this.f34103j;
        if (dialogC8106g != null) {
            dialogC8106g.dismiss();
        }
    }

    public FloatOnlineShareView(Context context) {
        super(context);
        this.f34094a = null;
        this.f34099f = Collections.synchronizedList(new ArrayList());
        this.f34100g = Collections.synchronizedList(new ArrayList());
        this.f34101h = Collections.synchronizedList(new ArrayList());
        this.f34102i = -1L;
        this.f34104k = new HandlerC10151a(Looper.getMainLooper());
        this.f34109p = new C10153c();
        this.f34113t = new Observer() { // from class: com.chaoxing.mobile.chat.widget.k0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FloatOnlineShareView.m38713b(this.f34639a, (List) obj);
            }
        };
        this.f34114u = -1;
        this.f34115v = -1;
        this.f34116w = Collections.synchronizedList(new ArrayList());
        this.f34105l = LayoutInflater.from(context).inflate(C8207R.layout.float_view_online_share, (ViewGroup) null);
    }

    /* renamed from: B */
    private void m38705B() {
        LessonOnlineManager.m41732W3(getContext()).m42215u7();
        this.f34095b.setOnClickListener(this);
        LessonOnlineManager.m41732W3(getContext()).m42006X1(this);
        this.f34104k.sendEmptyMessage(f34092y);
        C11350s1.m43545A().m43616w().observeForever(this.f34113t);
        this.f34112s = C11350s1.m43545A().m43568B();
    }

    /* renamed from: C */
    private void m38706C() {
        UserStatusData userStatusDataM43568B;
        C6335d.m22919d().mo22905d(f34091x, "initView");
        UserStatusData userStatusDataM43619y = C11350s1.m43545A().m43619y();
        UserStatusData userStatusDataM43569G = C11350s1.m43545A().m43569G();
        if (userStatusDataM43569G != null) {
            setUserStatusDatas(userStatusDataM43569G);
            return;
        }
        if (userStatusDataM43619y != null) {
            setUserStatusDatas(userStatusDataM43619y);
            return;
        }
        if (this.f34100g.size() >= 2) {
            userStatusDataM43568B = this.f34100g.get(1);
        } else if (this.f34100g.size() > 0) {
            userStatusDataM43568B = this.f34100g.get(0);
        } else {
            userStatusDataM43568B = C11350s1.m43545A().m43568B();
        }
        setUserStatusDatas(userStatusDataM43568B);
    }

    /* renamed from: D */
    private void m38707D(int exitClassChat) {
        LessonOnlineManager.m41732W3(getContext()).m41832B5(false, exitClassChat);
        EventBus.getDefault().post(new C41393l());
    }

    /* renamed from: K */
    private void m38709K() {
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null) {
            DialogC8106g dialogC8106g = new DialogC8106g(activityM30980n);
            this.f34103j = dialogC8106g;
            Window window = dialogC8106g.getWindow();
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (Build.VERSION.SDK_INT >= 26) {
                attributes.type = 2038;
            } else {
                attributes.type = 2002;
            }
            window.setAttributes(attributes);
            this.f34103j.m31017B(getContext().getString(C8207R.string.course_online_sure_to_leave));
            this.f34103j.setCancelable(true);
            this.f34103j.m31021F(C8207R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.chat.widget.i0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    dialogInterface.dismiss();
                }
            });
            this.f34103j.m31026K(C8207R.string.course_online_leave, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.chat.widget.j0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    FloatOnlineShareView.m38716e(this.f34625a, dialogInterface, i11);
                }
            }).show();
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m38712a(FloatOnlineShareView floatOnlineShareView, IRtcEngineEventHandler.AudioVolumeInfo[] audioVolumeInfoArr) {
        if (!C26119y.m106919e0(floatOnlineShareView.getContext()) && floatOnlineShareView.isAttachedToWindow() && audioVolumeInfoArr != null && audioVolumeInfoArr.length > 0) {
            for (IRtcEngineEventHandler.AudioVolumeInfo audioVolumeInfo : audioVolumeInfoArr) {
                if (!C11350s1.m43560d0(audioVolumeInfo.uid)) {
                    String str = audioVolumeInfo.uid + "";
                    if (str.length() > 1 && audioVolumeInfo.volume > LessonOnlineManager.m41732W3(floatOnlineShareView.getContext()).m41847D3() && !TextUtils.isEmpty(str)) {
                        AgoraAudioVolumeInfo agoraAudioVolumeInfoM38732z = floatOnlineShareView.m38732z(audioVolumeInfo.uid);
                        if (agoraAudioVolumeInfoM38732z != null) {
                            agoraAudioVolumeInfoM38732z.volume = audioVolumeInfo.volume;
                            agoraAudioVolumeInfoM38732z.updateTime = System.currentTimeMillis();
                        } else {
                            floatOnlineShareView.f34116w.add(new AgoraAudioVolumeInfo(audioVolumeInfo.uid, audioVolumeInfo.volume, System.currentTimeMillis()));
                        }
                    }
                }
            }
        }
    }

    /* renamed from: e */
    public static /* synthetic */ void m38716e(FloatOnlineShareView floatOnlineShareView, DialogInterface dialogInterface, int i11) {
        floatOnlineShareView.getClass();
        dialogInterface.dismiss();
        floatOnlineShareView.m38707D(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScreenOrientation(UserStatusData userStatusData) {
        if (isAttachedToWindow() && userStatusData != null) {
            C6335d.m22919d().mo22909i(f34091x, userStatusData.getUid() + " = setViewSize onChanged = " + userStatusData.getWidth() + " = " + userStatusData.getHeight());
            if (userStatusData.containStatus(1) && !C11350s1.m43560d0(userStatusData.getUid())) {
                m38741u(userStatusData, OrientationType.ORIENTATION_PORTRAIT);
                return;
            } else {
                m38741u(userStatusData, OrientationType.AUTO);
                return;
            }
        }
        C6335d.m22919d().mo22907e(f34091x, isAttachedToWindow() + " width setViewSize onChanged height = ");
    }

    private void setUserStatusDatas(final UserStatusData userStatusData) {
        setViewSize(userStatusData);
        setStatusData(userStatusData);
        if (userStatusData != this.f34110q) {
            if (!isAttachedToWindow()) {
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.chaoxing.mobile.chat.widget.m0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f34641a.setScreenOrientation(userStatusData);
                    }
                }, 500L);
                return;
            }
            setScreenOrientation(userStatusData);
        }
        this.f34110q = userStatusData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x */
    public static int m38731x(float dpValue) {
        return (int) TypedValue.applyDimension(1, dpValue, Resources.getSystem().getDisplayMetrics());
    }

    /* renamed from: A */
    public final ViewGroup.LayoutParams m38733A(@NonNull View view, boolean isLandscape) {
        C6335d.m22919d().m23008u().mo22909i(f34091x, " getViewLayoutParams = " + isLandscape);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (isLandscape) {
            C10154d c10154d = this.f34107n;
            layoutParams.width = m38731x(Math.max(c10154d.f34120b, c10154d.f34119a));
            C10154d c10154d2 = this.f34107n;
            layoutParams.height = m38731x(Math.min(c10154d2.f34120b, c10154d2.f34119a));
        } else {
            C10154d c10154d3 = this.f34107n;
            layoutParams.width = m38731x(Math.min(c10154d3.f34120b, c10154d3.f34119a));
            C10154d c10154d4 = this.f34107n;
            layoutParams.height = m38731x(Math.max(c10154d4.f34120b, c10154d4.f34119a));
        }
        this.f34106m.m43831a(isLandscape);
        return layoutParams;
    }

    /* renamed from: G */
    public final void m38736G() {
        m38744y();
        LessonOnlineManager.m41732W3(getContext()).m41859E7();
    }

    /* renamed from: H */
    public final void m38737H() {
        m38736G();
    }

    /* renamed from: M */
    public final void m38739M(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-2, -2);
        }
        WindowManager.LayoutParams layoutParams2 = this.f34098e;
        layoutParams.width = layoutParams2.width;
        layoutParams.height = layoutParams2.height;
        view.setLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m38706C();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view.getId() == C8207R.id.iv_close) {
            if (C8104e.m30969l().m30985s()) {
                LessonOnlineManager.m41732W3(getContext()).m41859E7();
            } else {
                m38709K();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m38742v();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent event) {
        getParent().requestDisallowInterceptTouchEvent(true);
        if (event.getAction() == 1) {
            m38737H();
        }
        return super.onInterceptTouchEvent(event);
    }

    /* renamed from: t */
    public void m38740t() {
        m38735F();
        C6335d.m22919d().mo22909i(f34091x, "attachView...");
        this.f34094a = (WindowManager) getContext().getApplicationContext().getSystemService("window");
        if (Build.VERSION.SDK_INT >= 26) {
            this.f34098e.type = 2038;
        } else {
            this.f34098e.type = 2002;
        }
        WindowManager.LayoutParams layoutParams = this.f34098e;
        layoutParams.flags = 40;
        layoutParams.gravity = 51;
        layoutParams.x = this.f34114u;
        layoutParams.y = this.f34115v;
        layoutParams.width = (int) C6514d.m23592a(getContext(), this.f34107n.f34119a);
        this.f34098e.height = (int) C6514d.m23592a(getContext(), this.f34107n.f34120b);
        this.f34098e.format = 1;
        try {
            if (this.f34105l.getParent() == null) {
                this.f34094a.addView(this.f34105l, this.f34098e);
            }
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e(f34091x, "attachView... ", e11);
        }
        C6335d.m22919d().mo22905d(f34091x, this.f34098e.width + " attachView.width = " + this.f34098e.height);
    }

    /* renamed from: v */
    public void m38742v() {
        C6335d.m22919d().m23008u().mo22909i(f34091x, "close");
        this.f34110q = null;
        this.f34104k.removeMessages(1008);
        this.f34104k.removeMessages(f34092y);
        LessonOnlineManager.m41732W3(getContext()).m42242x7(this);
        this.f34104k.post(new Runnable() { // from class: com.chaoxing.mobile.chat.widget.l0
            @Override // java.lang.Runnable
            public final void run() {
                FloatOnlineShareView.m38717f(this.f34640a);
            }
        });
    }

    /* renamed from: y */
    public final void m38744y() {
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (LessonOnlineManager.m41729V3().m42159o4() != null && LessonOnlineManager.m41729V3().m42159o4().type == 7) {
            if (activityM30980n != null && !activityM30980n.isFinishing()) {
                Intent intent = new Intent(activityM30980n, (Class<?>) CmdMeetRtcBroadcastScreenActivity.class);
                intent.putExtra("from", TypedValues.Custom.S_FLOAT);
                intent.addFlags(131072);
                activityM30980n.startActivity(intent);
                return;
            }
            Intent intent2 = new Intent(C8104e.m30969l().m30979m(), (Class<?>) CmdMeetRtcBroadcastScreenActivity.class);
            intent2.addFlags(131072);
            intent2.addFlags(268435456);
            intent2.putExtra("from", TypedValues.Custom.S_FLOAT);
            C8104e.m30969l().m30979m().startActivity(intent2);
            return;
        }
        if (activityM30980n != null && !activityM30980n.isFinishing()) {
            C11442b.m43900g(activityM30980n);
        } else {
            C11442b.m43901h(C8104e.m30969l().m30979m());
        }
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: Q2 */
    public void mo33188Q2(int uid) {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: V4 */
    public void mo33191V4(int action) {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: d3 */
    public void mo33198d3(String time) {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    public void onMemberCountUpdated(int count) {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: q7 */
    public void mo33204q7(String id2) {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: z3 */
    public void mo33211z3(String id2) {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: B2 */
    public void mo33182B2() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: H7 */
    public void mo33183H7() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: J6 */
    public void mo33184J6() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: M8 */
    public void mo33185M8() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: N4 */
    public void mo33186N4() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: O3 */
    public void mo33187O3() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: S4 */
    public void mo33189S4() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: S5 */
    public void mo33190S5() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: W */
    public void mo33192W() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: W8 */
    public void mo33193W8() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: X8 */
    public void mo33194X8() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: Z4 */
    public void mo33195Z4() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: b7 */
    public void mo33196b7() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: b8 */
    public void mo33197b8() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: d7 */
    public void mo33199d7() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: k5 */
    public void mo33200k5() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: l6 */
    public void mo33201l6() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: n7 */
    public void mo33202n7() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: p5 */
    public void mo33203p5() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: r5 */
    public void mo33206r5() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: u2 */
    public void mo33207u2() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: u4 */
    public void mo33208u4() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: v2 */
    public void mo33209v2() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: z7 */
    public void mo33212z7() {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: q8 */
    public void mo33205q8(int state, boolean isSelf) {
    }

    @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
    /* renamed from: w7 */
    public void mo33210w7(int role, TokenInfo tokenInfo, LessonGroupData lessonGroupData) {
    }
}
