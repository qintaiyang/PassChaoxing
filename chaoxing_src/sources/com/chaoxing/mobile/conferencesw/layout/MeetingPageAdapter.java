package com.chaoxing.mobile.conferencesw.layout;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.conferencesw.PageViewData;
import com.chaoxing.mobile.conferencesw.UserStatusData;
import com.chaoxing.mobile.conferencesw.view.MeetGridItemView;
import com.chaoxing.mobile.conferencesw.view.MeetGridView;
import com.chaoxing.mobile.conferencesw.view.MeetMainView;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ga.C33328b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MeetingPageAdapter extends PagerAdapter implements MeetMainView.InterfaceC11393b, MeetMainView.InterfaceC11394c {

    /* renamed from: m */
    public static String f38375m = "MeetingPageAdapter";

    /* renamed from: n */
    public static final int f38376n = 1009;

    /* renamed from: a */
    public List<PageViewData> f38377a;

    /* renamed from: c */
    public InterfaceC11323e f38379c;

    /* renamed from: e */
    public Context f38381e;

    /* renamed from: f */
    public MeetMainView f38382f;

    /* renamed from: j */
    public List<String> f38386j;

    /* renamed from: b */
    public List<PageViewData> f38378b = new ArrayList();

    /* renamed from: d */
    public SparseArray<MeetGridView> f38380d = new SparseArray<>();

    /* renamed from: g */
    public long f38383g = -1;

    /* renamed from: h */
    public int f38384h = 0;

    /* renamed from: i */
    public boolean f38385i = false;

    /* renamed from: k */
    public Handler f38387k = new HandlerC11319a(Looper.getMainLooper());

    /* renamed from: l */
    public View.OnTouchListener f38388l = new ViewOnTouchListenerC11320b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.layout.MeetingPageAdapter$a */
    public class HandlerC11319a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC11319a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.what == 1009 && MeetingPageAdapter.this.f38383g > 0) {
                MeetingPageAdapter.this.f38383g = 0L;
                MeetingPageAdapter.this.f38378b.clear();
                MeetingPageAdapter.this.f38378b.addAll(MeetingPageAdapter.this.f38377a);
                MeetingPageAdapter.super.notifyDataSetChanged();
                if (MeetingPageAdapter.this.f38379c != null) {
                    MeetingPageAdapter.this.f38379c.mo42656h4(MeetingPageAdapter.this.f38378b);
                }
            }
            sendEmptyMessageDelayed(1009, 1000L);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.layout.MeetingPageAdapter$b */
    public class ViewOnTouchListenerC11320b implements View.OnTouchListener {
        public ViewOnTouchListenerC11320b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (MeetingPageAdapter.this.f38379c == null) {
                return false;
            }
            MeetingPageAdapter.this.f38379c.mo42695t3(view, motionEvent);
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.layout.MeetingPageAdapter$c */
    public class C11321c implements MeetGridItemView.InterfaceC11382c {
        public C11321c() {
        }

        @Override // com.chaoxing.mobile.conferencesw.view.MeetGridItemView.InterfaceC11382c
        /* renamed from: a */
        public void mo43420a(UserStatusData statusData) {
            if (statusData != null) {
                if (MeetingPageAdapter.this.f38382f != null) {
                    MeetingPageAdapter.this.f38382f.setExChangeData(statusData);
                }
            } else if (MeetingPageAdapter.this.f38382f != null) {
                MeetingPageAdapter.this.f38382f.setExChangeData(null);
            }
            if (MeetingPageAdapter.this.f38379c == null || !C33328b.m135101a(MeetingPageAdapter.this.f38381e)) {
                return;
            }
            MeetingPageAdapter.this.f38379c.mo42675n2(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.layout.MeetingPageAdapter$d */
    public class C11322d implements MeetGridItemView.InterfaceC11383d {
        public C11322d() {
        }

        @Override // com.chaoxing.mobile.conferencesw.view.MeetGridItemView.InterfaceC11383d
        /* renamed from: H */
        public int mo43421H() {
            if (MeetingPageAdapter.this.f38379c != null) {
                return MeetingPageAdapter.this.f38379c.mo42551H();
            }
            return 0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.layout.MeetingPageAdapter$e */
    public interface InterfaceC11323e {
        /* renamed from: F */
        void mo42541F(UserStatusData statusData);

        /* renamed from: G3 */
        void mo42546G3();

        /* renamed from: H */
        int mo42551H();

        /* renamed from: f3 */
        void mo42647f3();

        /* renamed from: h4 */
        void mo42656h4(List<PageViewData> pageDatas);

        /* renamed from: n2 */
        void mo42675n2(int page);

        /* renamed from: t3 */
        void mo42695t3(View view1, MotionEvent motionEvent);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(Object object) {
        return -2;
    }

    @Override // com.chaoxing.mobile.conferencesw.view.MeetMainView.InterfaceC11394c
    /* renamed from: F */
    public void mo43406F(UserStatusData statusData) {
        InterfaceC11323e interfaceC11323e = this.f38379c;
        if (interfaceC11323e != null) {
            interfaceC11323e.mo42541F(statusData);
        }
    }

    @Override // com.chaoxing.mobile.conferencesw.view.MeetMainView.InterfaceC11394c
    /* renamed from: a */
    public void mo43407a(int uid) {
        PageViewData pageViewData;
        if (this.f38378b != null) {
            for (int i11 = 0; i11 < this.f38378b.size(); i11++) {
                if (i11 != 0 && (pageViewData = this.f38378b.get(i11)) != null && pageViewData.size() > 0) {
                    Iterator<UserStatusData> it = pageViewData.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        UserStatusData next = it.next();
                        if (next != null) {
                            if (TextUtils.equals(next.mUid + "", uid + "")) {
                                InterfaceC11323e interfaceC11323e = this.f38379c;
                                if (interfaceC11323e != null) {
                                    interfaceC11323e.mo42675n2(i11);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // com.chaoxing.mobile.conferencesw.view.MeetMainView.InterfaceC11393b
    /* renamed from: b */
    public void mo43408b() {
        InterfaceC11323e interfaceC11323e = this.f38379c;
        if (interfaceC11323e != null) {
            interfaceC11323e.mo42546G3();
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup container, int position, Object object) {
        if (this.f38379c == null || position >= this.f38378b.size() || position != this.f38379c.mo42551H()) {
            if (position == 0 && this.f38382f != null) {
                C6335d.m22919d().mo22909i(f38375m, "--destroyItem----mMeetMainView---position===" + position);
                container.removeView(this.f38382f);
                return;
            }
            MeetGridView meetGridView = this.f38380d.get(position);
            if (meetGridView != null) {
                container.removeView(meetGridView);
                C6335d.m22919d().mo22909i(f38375m, "--destroyItem--" + meetGridView.toString() + "------position===" + position);
                if (position >= getCount()) {
                    this.f38380d.remove(position);
                }
            }
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.f38378b.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup container, int position) {
        MeetGridView meetGridView;
        View view;
        PageViewData pageViewData = this.f38378b.get(position);
        if (position == 0) {
            C6335d.m22919d().mo22905d(f38375m, "--instantiateItem----mMeetMainView---position===" + position);
            if (this.f38382f == null) {
                MeetMainView meetMainView = new MeetMainView(this.f38381e);
                this.f38382f = meetMainView;
                meetMainView.setOnTouchListener(this.f38388l);
            }
            this.f38382f.setScreenCloseListener(this);
            this.f38382f.setSpeekPuids(this.f38386j);
            this.f38382f.setScrollToOldPositionListener(this);
            this.f38382f.setStatusData(pageViewData.size() > 0 ? pageViewData.get(0) : null);
            view = this.f38382f;
        } else {
            if (position > this.f38380d.size()) {
                meetGridView = new MeetGridView(this.f38381e);
                this.f38380d.put(position, meetGridView);
            } else {
                meetGridView = this.f38380d.get(position);
                if (meetGridView == null) {
                    meetGridView = new MeetGridView(this.f38381e);
                    this.f38380d.put(position, meetGridView);
                }
            }
            C6335d.m22919d().mo22909i(f38375m, "--instantiateItem--" + meetGridView + "------position===" + position);
            meetGridView.setOnTouchListener(this.f38388l);
            meetGridView.setListener(new C11321c());
            meetGridView.setOnGetCurrentPageListener(new C11322d());
            meetGridView.m43754f(pageViewData, position);
            view = meetGridView;
        }
        if (view.getParent() == null) {
            container.addView(view);
        }
        return view;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NonNull View view, @NonNull Object object) {
        return view == object;
    }

    /* renamed from: l */
    public MeetMainView m43409l() {
        return this.f38382f;
    }

    /* renamed from: m */
    public List<PageViewData> m43410m() {
        return this.f38378b;
    }

    /* renamed from: n */
    public boolean m43411n() {
        return this.f38385i;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void notifyDataSetChanged() {
        if (this.f38377a != null) {
            this.f38378b.clear();
            this.f38378b.addAll(this.f38377a);
            super.notifyDataSetChanged();
            InterfaceC11323e interfaceC11323e = this.f38379c;
            if (interfaceC11323e != null) {
                interfaceC11323e.mo42656h4(this.f38378b);
            }
            this.f38387k.removeMessages(1009);
            this.f38383g = -1L;
        }
    }

    /* renamed from: o */
    public void m43412o() {
        if (this.f38377a != null) {
            long j11 = this.f38383g;
            if (j11 != -1) {
                this.f38383g = j11 + 1;
            } else {
                this.f38383g = 1L;
                this.f38387k.sendEmptyMessage(1009);
            }
        }
    }

    /* renamed from: p */
    public void m43413p() {
        Handler handler = this.f38387k;
        if (handler != null) {
            handler.removeMessages(1009);
        }
    }

    /* renamed from: q */
    public void m43414q(boolean createNoteNow) {
        this.f38385i = createNoteNow;
        this.f38382f.setCreateNoteNow(createNoteNow);
    }

    /* renamed from: r */
    public void m43415r(int currentPage) {
        this.f38384h = currentPage;
        if (currentPage == 0) {
            MeetMainView meetMainView = this.f38382f;
            if (meetMainView != null) {
                meetMainView.setCurrentPage(currentPage);
                return;
            }
            return;
        }
        InterfaceC11323e interfaceC11323e = this.f38379c;
        if (interfaceC11323e != null) {
            interfaceC11323e.mo42541F(null);
        }
    }

    /* renamed from: s */
    public void m43416s(List<PageViewData> pageDatas) {
        this.f38377a = pageDatas;
        if (pageDatas != null) {
            this.f38378b.clear();
            this.f38378b.addAll(this.f38377a);
        }
    }

    /* renamed from: t */
    public void m43417t(InterfaceC11323e onMeetingAdapterListener) {
        this.f38379c = onMeetingAdapterListener;
    }

    /* renamed from: u */
    public void m43418u(List<String> speekPuids) {
        this.f38386j = speekPuids;
    }

    /* renamed from: v */
    public void m43419v(int deskTop) {
        this.f38382f.m43765i(deskTop);
    }

    public MeetingPageAdapter(Context context) {
        this.f38381e = context;
    }
}
