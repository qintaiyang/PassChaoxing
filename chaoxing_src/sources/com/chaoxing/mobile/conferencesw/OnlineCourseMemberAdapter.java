package com.chaoxing.mobile.conferencesw;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.conferencehx.LessonMember;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.conferencesw.bean.MeetRole;
import com.chaoxing.mobile.conferencesw.bean.MeetingBean;
import com.chaoxing.mobile.conferencesw.bean.RecordData;
import com.chaoxing.mobile.conferencesw.view.MicStatusView;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.manager.C24197p;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26103i;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.yanzhenjie.recyclerview.SwipeRecyclerView2;
import io.agora.rtc2.IRtcEngineEventHandler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p693js.C35189c;
import p985ud.C40496a;
import p985ud.InterfaceC40497b;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class OnlineCourseMemberAdapter extends RecyclerView.Adapter<ViewOnClickListenerC11195i> {

    /* renamed from: r */
    public static final int f37875r = 1008;

    /* renamed from: s */
    public static final int f37876s = 1009;

    /* renamed from: a */
    public Context f37877a;

    /* renamed from: b */
    public SwipeRecyclerView2 f37878b;

    /* renamed from: f */
    public UserStatusData f37882f;

    /* renamed from: h */
    public String f37884h;

    /* renamed from: i */
    public Comparator<UserStatusData> f37885i;

    /* renamed from: j */
    public InterfaceC11194h f37886j;

    /* renamed from: m */
    public InterfaceC11193g f37889m;

    /* renamed from: n */
    public List<String> f37890n;

    /* renamed from: c */
    public List<UserStatusData> f37879c = Collections.synchronizedList(new ArrayList());

    /* renamed from: d */
    public List<UserStatusData> f37880d = Collections.synchronizedList(new ArrayList());

    /* renamed from: e */
    public List<ContactPersonInfo> f37881e = Collections.synchronizedList(new ArrayList());

    /* renamed from: g */
    public Boolean f37883g = Boolean.FALSE;

    /* renamed from: k */
    public long f37887k = -1;

    /* renamed from: l */
    public int f37888l = 0;

    /* renamed from: o */
    public Handler f37891o = new HandlerC11187a(Looper.getMainLooper());

    /* renamed from: p */
    public String f37892p = OnlineCourseMemberAdapter.class.getSimpleName();

    /* renamed from: q */
    public final InterfaceC40498c<ArrayList<UserStatusData>> f37893q = new C11189c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.OnlineCourseMemberAdapter$a */
    public class HandlerC11187a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC11187a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.what == 1008 && OnlineCourseMemberAdapter.this.f37887k > 0) {
                OnlineCourseMemberAdapter.this.f37887k = 0L;
                if (OnlineCourseMemberAdapter.this.f37888l == 2) {
                    OnlineCourseMemberAdapter.this.m42853Q(true);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                } else if (OnlineCourseMemberAdapter.this.f37888l == 1) {
                    OnlineCourseMemberAdapter.this.m42863a0(true);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                } else {
                    if (OnlineCourseMemberAdapter.this.f37888l == 3) {
                        OnlineCourseMemberAdapter.this.m42854R(true);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    OnlineCourseMemberAdapter.this.m42855S();
                }
            }
            if (msg.what == 1009) {
                OnlineCourseMemberAdapter.this.m42864b0(false, false);
            }
            sendEmptyMessageDelayed(1008, 1000L);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.OnlineCourseMemberAdapter$b */
    public class C11188b implements InterfaceC40499d<ArrayList<UserStatusData>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f37894a;

        public C11188b(final boolean val$isDelayRefresh) {
            this.f37894a = val$isDelayRefresh;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(ArrayList<UserStatusData> mUserStatusDatas) {
            if (OnlineCourseMemberAdapter.this.f37888l != 1) {
                C6335d.m22919d().mo22909i(OnlineCourseMemberAdapter.this.f37892p, "fxa tab != 1");
                return;
            }
            AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
            String str = OnlineCourseMemberAdapter.this.f37892p;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("fxa mUserStatusDatas->");
            sb2.append(mUserStatusDatas == null ? 0 : mUserStatusDatas.size());
            abstractC6346oM22919d.mo22909i(str, sb2.toString());
            if (mUserStatusDatas != null) {
                if (OnlineCourseMemberAdapter.this.f37883g.booleanValue()) {
                    OnlineCourseMemberAdapter onlineCourseMemberAdapter = OnlineCourseMemberAdapter.this;
                    onlineCourseMemberAdapter.m42847J(onlineCourseMemberAdapter.f37884h, mUserStatusDatas);
                    return;
                }
                OnlineCourseMemberAdapter.this.f37879c.clear();
                OnlineCourseMemberAdapter.this.f37880d.clear();
                OnlineCourseMemberAdapter.this.f37880d.addAll(mUserStatusDatas);
                OnlineCourseMemberAdapter.this.f37879c.addAll(OnlineCourseMemberAdapter.this.f37880d);
                if (OnlineCourseMemberAdapter.this.f37889m != null) {
                    OnlineCourseMemberAdapter.this.f37889m.mo41638E2(OnlineCourseMemberAdapter.this.f37879c.size());
                }
                if (this.f37894a) {
                    OnlineCourseMemberAdapter.this.notifyDataSetChanged();
                    return;
                }
                OnlineCourseMemberAdapter.this.f37887k = -1L;
                OnlineCourseMemberAdapter.this.f37891o.removeMessages(1008);
                OnlineCourseMemberAdapter.this.notifyDataSetChanged();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.OnlineCourseMemberAdapter$c */
    public class C11189c implements InterfaceC40498c<ArrayList<UserStatusData>> {
        public C11189c() {
        }

        /* renamed from: a */
        public ArrayList<UserStatusData> m42868a() {
            int size;
            ContactPersonInfo contactPersonInfoM139873P;
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList<UserStatusData> arrayList = new ArrayList<>();
            List<ContactPersonInfo> listM43576O = C11350s1.m43545A().m43576O();
            AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
            String str = OnlineCourseMemberAdapter.this.f37892p;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("fxa setWaitingMembers contactPersonInfos->");
            if (listM43576O == null) {
                size = 0;
            } else {
                size = listM43576O.size();
            }
            sb2.append(size);
            abstractC6346oM22919d.mo22909i(str, sb2.toString());
            if (listM43576O != null) {
                for (ContactPersonInfo contactPersonInfo : listM43576O) {
                    if (TextUtils.isEmpty(contactPersonInfo.getName()) && (contactPersonInfoM139873P = C35189c.m139842N(OnlineCourseMemberAdapter.this.f37877a).m139873P(contactPersonInfo.getPuid())) != null) {
                        contactPersonInfo.setPic(contactPersonInfoM139873P.getPic());
                        contactPersonInfo.setName(contactPersonInfoM139873P.getName());
                        contactPersonInfo.setNick(contactPersonInfoM139873P.getNick());
                    }
                    UserStatusData userStatusData = new UserStatusData();
                    userStatusData.mUid = C26103i.m106649t(contactPersonInfo.getPuid());
                    userStatusData.setRole(C11350s1.m43547D(contactPersonInfo.getPuid()));
                    userStatusData.setPuid(contactPersonInfo.getPuid());
                    LessonMember lessonMember = new LessonMember();
                    lessonMember.setUsername(contactPersonInfo.getShowName());
                    lessonMember.setPic(contactPersonInfo.getPic());
                    lessonMember.setPuid(contactPersonInfo.getPuid());
                    lessonMember.setName(contactPersonInfo.getName());
                    lessonMember.setAudioOff(0);
                    lessonMember.setVideoOff(0);
                    userStatusData.setLessonMember(lessonMember);
                    arrayList.add(userStatusData);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ ArrayList<UserStatusData> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList<UserStatusData> arrayListM42868a = m42868a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayListM42868a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.OnlineCourseMemberAdapter$d */
    public class C11190d implements InterfaceC40499d<ArrayList<UserStatusData>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f37897a;

        public C11190d(final boolean val$isDelayRefresh) {
            this.f37897a = val$isDelayRefresh;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(ArrayList<UserStatusData> mUserStatusDatas) {
            if (OnlineCourseMemberAdapter.this.f37888l == 2 && mUserStatusDatas != null) {
                if (OnlineCourseMemberAdapter.this.f37883g.booleanValue()) {
                    OnlineCourseMemberAdapter onlineCourseMemberAdapter = OnlineCourseMemberAdapter.this;
                    onlineCourseMemberAdapter.m42847J(onlineCourseMemberAdapter.f37884h, mUserStatusDatas);
                    return;
                }
                OnlineCourseMemberAdapter.this.f37879c.clear();
                OnlineCourseMemberAdapter.this.f37880d.clear();
                OnlineCourseMemberAdapter.this.f37880d.addAll(mUserStatusDatas);
                OnlineCourseMemberAdapter.this.f37879c.addAll(OnlineCourseMemberAdapter.this.f37880d);
                if (OnlineCourseMemberAdapter.this.f37889m != null) {
                    OnlineCourseMemberAdapter.this.f37889m.mo41639G4(OnlineCourseMemberAdapter.this.f37879c.size());
                }
                OnlineCourseMemberAdapter.this.m42832d0();
                if (this.f37897a) {
                    OnlineCourseMemberAdapter.this.notifyDataSetChanged();
                    return;
                }
                OnlineCourseMemberAdapter.this.f37887k = -1L;
                OnlineCourseMemberAdapter.this.f37891o.removeMessages(1008);
                OnlineCourseMemberAdapter.this.notifyDataSetChanged();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.OnlineCourseMemberAdapter$e */
    public class C11191e implements InterfaceC40498c<ArrayList<UserStatusData>> {
        public C11191e() {
        }

        /* renamed from: a */
        public ArrayList<UserStatusData> m42870a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList<UserStatusData> arrayList = new ArrayList<>();
            for (ContactPersonInfo contactPersonInfo : OnlineCourseMemberAdapter.this.f37881e) {
                if (C11350s1.m43545A().m43570I(C26103i.m106649t(contactPersonInfo.getPuid())) == null && !C11350s1.m43545A().m43610t(contactPersonInfo.getPuid())) {
                    UserStatusData userStatusData = new UserStatusData();
                    userStatusData.mUid = C26103i.m106649t(contactPersonInfo.getPuid());
                    userStatusData.setRole(C11350s1.m43547D(contactPersonInfo.getPuid()));
                    userStatusData.setPuid(contactPersonInfo.getPuid());
                    LessonMember lessonMember = new LessonMember();
                    lessonMember.setUsername(contactPersonInfo.getShowName());
                    lessonMember.setPic(contactPersonInfo.getPic());
                    lessonMember.setPuid(contactPersonInfo.getPuid());
                    lessonMember.setName(contactPersonInfo.getName());
                    lessonMember.setAudioOff(0);
                    lessonMember.setVideoOff(0);
                    userStatusData.setLessonMember(lessonMember);
                    arrayList.add(userStatusData);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ ArrayList<UserStatusData> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList<UserStatusData> arrayListM42870a = m42870a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayListM42870a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.OnlineCourseMemberAdapter$f */
    public class C11192f implements Observer<List<UserStatusData>> {
        public C11192f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<UserStatusData> userStatusData) {
            if (OnlineCourseMemberAdapter.this.f37883g.booleanValue()) {
                OnlineCourseMemberAdapter onlineCourseMemberAdapter = OnlineCourseMemberAdapter.this;
                onlineCourseMemberAdapter.m42847J(onlineCourseMemberAdapter.f37884h, userStatusData);
                return;
            }
            OnlineCourseMemberAdapter.this.f37880d.clear();
            OnlineCourseMemberAdapter.this.f37880d.addAll(userStatusData);
            OnlineCourseMemberAdapter.this.f37882f = C11350s1.m43545A().m43568B();
            if (OnlineCourseMemberAdapter.this.f37882f == null) {
                C11350s1.m43545A().m43616w().removeObserver(this);
                C6335d.m22919d().m23008u().mo22909i(OnlineCourseMemberAdapter.this.f37892p, "加载成员列表失败...");
                ((Activity) OnlineCourseMemberAdapter.this.f37877a).finish();
                return;
            }
            if (OnlineCourseMemberAdapter.this.f37886j != null) {
                OnlineCourseMemberAdapter.this.f37886j.mo41660s1(false);
            }
            if (OnlineCourseMemberAdapter.this.f37887k != -1) {
                OnlineCourseMemberAdapter.m42835p(OnlineCourseMemberAdapter.this);
            } else {
                OnlineCourseMemberAdapter.this.f37887k = 1L;
                OnlineCourseMemberAdapter.this.f37891o.sendEmptyMessage(1008);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.OnlineCourseMemberAdapter$g */
    public interface InterfaceC11193g {
        /* renamed from: E2 */
        void mo41638E2(int count);

        /* renamed from: G4 */
        void mo41639G4(int count);

        /* renamed from: g6 */
        void mo41656g6(int count);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.OnlineCourseMemberAdapter$h */
    public interface InterfaceC11194h {
        /* renamed from: s1 */
        void mo41660s1(boolean isTrue);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.OnlineCourseMemberAdapter$i */
    public class ViewOnClickListenerC11195i extends RecyclerView.ViewHolder implements View.OnClickListener {

        /* renamed from: a */
        public TextView f37901a;

        /* renamed from: b */
        public TextView f37902b;

        /* renamed from: c */
        public View f37903c;

        /* renamed from: d */
        public RoundedImageView f37904d;

        /* renamed from: e */
        public ImageView f37905e;

        /* renamed from: f */
        public ImageView f37906f;

        /* renamed from: g */
        public MicStatusView f37907g;

        /* renamed from: h */
        public ImageView f37908h;

        /* renamed from: i */
        public LinearLayout f37909i;

        /* renamed from: j */
        public TextView f37910j;

        /* renamed from: k */
        public TextView f37911k;

        /* renamed from: l */
        public LiveData<ContactPersonInfo> f37912l;

        /* renamed from: m */
        public ViewGroup f37913m;

        /* renamed from: n */
        public UserStatusData f37914n;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.OnlineCourseMemberAdapter$i$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ UserStatusData f37916a;

            public a(final UserStatusData val$userStatusData) {
                this.f37916a = val$userStatusData;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                String str = this.f37916a.mUid + "";
                if (!TextUtils.isEmpty(str)) {
                    v11.getContext().startActivity(C24702w.m101054a(v11.getContext(), str));
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.OnlineCourseMemberAdapter$i$b */
        public class b implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ UserStatusData f37918a;

            public b(final UserStatusData val$userStatusData) {
                this.f37918a = val$userStatusData;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                String str = this.f37918a.mUid + "";
                if (!TextUtils.isEmpty(str)) {
                    v11.getContext().startActivity(C24702w.m101054a(v11.getContext(), str));
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.conferencesw.OnlineCourseMemberAdapter$i$c */
        public class c implements Observer<UserStatusData> {
            public c() {
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(@Nullable UserStatusData uStatusData) {
                IRtcEngineEventHandler.AudioVolumeInfo audioVolumeInfo;
                if (ViewOnClickListenerC11195i.this.f37914n.mUid != uStatusData.mUid) {
                    return;
                }
                C6335d.m22919d().mo22905d(OnlineCourseMemberAdapter.this.f37892p, "-----updateAvaterBg()----onChanged-----");
                ViewOnClickListenerC11195i.this.m42876r(uStatusData);
                if (uStatusData.containStatus(2) || (audioVolumeInfo = uStatusData.getAudioVolumeInfo()) == null || audioVolumeInfo.volume < LessonOnlineManager.m41732W3(OnlineCourseMemberAdapter.this.f37877a).m41847D3()) {
                    ViewOnClickListenerC11195i.this.f37903c.setBackgroundResource(0);
                } else {
                    ViewOnClickListenerC11195i.this.f37903c.setBackgroundResource(C8207R.drawable.bg_lesson_member_avater);
                }
                if (uStatusData.containStatus(1)) {
                    ViewOnClickListenerC11195i.this.f37908h.setImageResource(C8207R.mipmap.ic_online_course_no_camera_2);
                } else {
                    ViewOnClickListenerC11195i.this.f37908h.setImageResource(C8207R.mipmap.ic_online_course_camera_2);
                }
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.conferencesw.OnlineCourseMemberAdapter$i$d */
        public class d implements Observer<ContactPersonInfo> {

            /* renamed from: a */
            public final /* synthetic */ boolean f37921a;

            public d(final boolean val$userNameEmpty) {
                this.f37921a = val$userNameEmpty;
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(@Nullable ContactPersonInfo personInfo) {
                C6335d.m22919d().mo22905d(OnlineCourseMemberAdapter.this.f37892p, "-----loadPersonInfo()----onChanged-----");
                if (personInfo != null) {
                    if (!TextUtils.equals(personInfo.getPuid(), ViewOnClickListenerC11195i.this.f37914n.getPuid())) {
                        return;
                    }
                    C26119y.m106942q(OnlineCourseMemberAdapter.this.f37877a, personInfo.getPic(), ViewOnClickListenerC11195i.this.f37904d, C25727R.drawable.icon_user_head_portrait);
                    if (this.f37921a) {
                        if (ViewOnClickListenerC11195i.this.f37914n.getLessonMember() != null) {
                            ViewOnClickListenerC11195i.this.f37914n.getLessonMember().setUsername(personInfo.getName());
                            ViewOnClickListenerC11195i.this.f37914n.getLessonMember().setName(personInfo.getName());
                        } else {
                            ViewOnClickListenerC11195i.this.f37914n.setLessonMember(C11350s1.m43545A().m43612u(personInfo));
                        }
                        ViewOnClickListenerC11195i.this.f37901a.setText(personInfo.getShowName());
                    } else {
                        C6335d.m22919d().mo22905d(OnlineCourseMemberAdapter.this.f37892p, "loadPersonInfo userNameEmpty false");
                    }
                }
                ViewOnClickListenerC11195i.this.f37912l.removeObserver(this);
            }
        }

        public ViewOnClickListenerC11195i(View view) {
            super(view);
            this.f37901a = (TextView) this.itemView.findViewById(C8207R.id.tv_name);
            this.f37902b = (TextView) this.itemView.findViewById(C8207R.id.tv_role);
            this.f37903c = this.itemView.findViewById(C8207R.id.rl_avatar);
            this.f37904d = (RoundedImageView) this.itemView.findViewById(C8207R.id.iv_avatar);
            this.f37905e = (ImageView) this.itemView.findViewById(C8207R.id.iv_screen_share);
            this.f37906f = (ImageView) this.itemView.findViewById(C8207R.id.iv_record_status);
            this.f37907g = (MicStatusView) this.itemView.findViewById(C8207R.id.iv_voice);
            this.f37908h = (ImageView) this.itemView.findViewById(C8207R.id.iv_camera);
            this.f37913m = (ViewGroup) this.itemView.findViewById(C8207R.id.rl_call);
            this.f37909i = (LinearLayout) this.itemView.findViewById(C8207R.id.ll_waitingRoom);
            this.f37910j = (TextView) this.itemView.findViewById(C8207R.id.tv_move_in_class);
            this.f37911k = (TextView) this.itemView.findViewById(C8207R.id.tv_move_out_class);
        }

        /* renamed from: q */
        public final void m42880q(int action) {
            LessonOnlineManager.m41732W3(OnlineCourseMemberAdapter.this.f37877a).m41985U5(this.f37914n.getUid(), this.f37914n.getLessonMember() == null ? "" : this.f37914n.getLessonMember().getUsername(), action);
        }

        /* renamed from: l */
        private void m42874l() {
            C6335d.m22919d().mo22909i(OnlineCourseMemberAdapter.this.f37892p, "-----appendIcon()----");
            if (this.f37914n.getRole() == MeetRole.SPECTATOR) {
                this.f37901a.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.icon_lesson_audit, 0);
                this.f37901a.setCompoundDrawablePadding(10);
            } else {
                this.f37901a.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                this.f37901a.setCompoundDrawablePadding(0);
            }
        }

        /* renamed from: m */
        private void m42875m() {
            boolean zIsEmpty;
            C6335d.m22919d().mo22905d(OnlineCourseMemberAdapter.this.f37892p, "-----loadPersonInfo()----");
            String str = this.f37914n.mUid + "";
            if (this.f37914n.getLessonMember() != null) {
                String username = this.f37914n.getLessonMember().getUsername();
                zIsEmpty = TextUtils.isEmpty(username);
                this.f37901a.setText(username);
                C26119y.m106942q(OnlineCourseMemberAdapter.this.f37877a, this.f37914n.getLessonMember().getPic(), this.f37904d, C25727R.drawable.icon_user_head_portrait);
            } else {
                this.f37901a.setText(str);
                this.f37904d.setImageResource(C25727R.drawable.icon_user_head_portrait);
                zIsEmpty = true;
            }
            m42874l();
            LiveData<ContactPersonInfo> liveData = this.f37912l;
            if (liveData != null) {
                liveData.removeObservers((LifecycleOwner) OnlineCourseMemberAdapter.this.f37877a);
            }
            LiveData<ContactPersonInfo> liveDataM98589n = C24197p.m98584k(OnlineCourseMemberAdapter.this.f37877a).m98589n(str);
            this.f37912l = liveDataM98589n;
            liveDataM98589n.observe((LifecycleOwner) OnlineCourseMemberAdapter.this.f37877a, new d(zIsEmpty));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: r */
        public void m42876r(UserStatusData userStatusData) {
            boolean z11;
            C6335d.m22919d().mo22905d(OnlineCourseMemberAdapter.this.f37892p, "-----setRole----");
            if (userStatusData.getUid() == C11350s1.m43545A().f38513i) {
                z11 = true;
            } else {
                z11 = false;
            }
            MeetRole role = userStatusData.getRole();
            this.f37902b.setVisibility(8);
            StringBuilder sb2 = new StringBuilder();
            if (z11) {
                this.f37902b.setVisibility(0);
                sb2.append(OnlineCourseMemberAdapter.this.f37877a.getResources().getString(C8207R.string.course_online_course_me));
                if (C11350s1.m43557a0(role)) {
                    sb2.append(",");
                }
            }
            if (C11350s1.m43563i0(role)) {
                sb2.append(OnlineCourseMemberAdapter.this.f37877a.getResources().getString(C8207R.string.course_online_teacher));
                this.f37902b.setVisibility(0);
            } else if (role == MeetRole.ASSISTANT || role == MeetRole.ASS_SPECTATOR) {
                sb2.append(OnlineCourseMemberAdapter.this.f37877a.getResources().getString(C8207R.string.course_online_assistant));
                this.f37902b.setVisibility(0);
            }
            if (userStatusData.containStatus(8)) {
                this.f37913m.setVisibility(0);
                if (!TextUtils.isEmpty(sb2)) {
                    sb2.append(" ");
                }
                sb2.append(OnlineCourseMemberAdapter.this.f37877a.getResources().getString(C8207R.string.course_online_calling));
                this.f37902b.setVisibility(0);
            } else {
                if (TextUtils.isEmpty(sb2)) {
                    this.f37902b.setVisibility(8);
                }
                this.f37913m.setVisibility(8);
            }
            this.f37902b.setText(sb2.toString());
        }

        /* renamed from: n */
        public final void m42877n() {
            if (C11350s1.m43545A().f38513i == this.f37914n.getUid()) {
                if (this.f37914n.containStatus(1)) {
                    LessonOnlineManager.m41732W3(OnlineCourseMemberAdapter.this.f37877a).m42020Y6(OnlineCourseMemberAdapter.this.f37877a);
                    return;
                } else {
                    LessonOnlineManager.m41732W3(OnlineCourseMemberAdapter.this.f37877a).m42108i6(!this.f37914n.containStatus(1));
                    return;
                }
            }
            if (C11350s1.m43565m(C11350s1.m43545A().m43568B(), this.f37914n)) {
                if (this.f37914n.containStatus(1)) {
                    LessonOnlineManager.m41732W3(OnlineCourseMemberAdapter.this.f37877a).m41986U6(this.f37914n.getUid());
                } else {
                    LessonOnlineManager.m41732W3(OnlineCourseMemberAdapter.this.f37877a).m42126k6(this.f37914n.getUid());
                }
            }
        }

        /* renamed from: o */
        public final void m42878o() {
            if (C11350s1.m43545A().f38513i == this.f37914n.getUid()) {
                LessonOnlineManager.m41732W3(OnlineCourseMemberAdapter.this.f37877a).m42067da();
            } else if (C11350s1.m43565m(C11350s1.m43545A().m43568B(), this.f37914n) && this.f37914n.containStatus(4)) {
                LessonOnlineManager.m41732W3(OnlineCourseMemberAdapter.this.f37877a).m42157o2(this.f37914n.getUid() + C11350s1.f38502r);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11 == this.f37907g) {
                m42879p();
            } else if (v11 == this.f37908h) {
                m42877n();
            } else if (v11 == this.f37905e) {
                m42878o();
            } else if (v11 == this.f37910j) {
                m42880q(1);
            } else if (v11 == this.f37911k) {
                m42880q(0);
            }
            NBSActionInstrumentation.onClickEventExit();
        }

        /* renamed from: p */
        public final void m42879p() {
            if (C11350s1.m43545A().f38513i == this.f37914n.getUid()) {
                C6335d.m22919d().m23008u().mo22909i(OnlineCourseMemberAdapter.this.f37892p, "voice onClickVoiceBtn");
                LessonOnlineManager.m41732W3(OnlineCourseMemberAdapter.this.f37877a).m42099h6(!this.f37914n.containStatus(2), false);
            } else if (C11350s1.m43565m(C11350s1.m43545A().m43568B(), this.f37914n)) {
                if (this.f37914n.containStatus(2)) {
                    LessonOnlineManager.m41732W3(OnlineCourseMemberAdapter.this.f37877a).m41994V6(this.f37914n.getUid());
                } else {
                    LessonOnlineManager.m41732W3(OnlineCourseMemberAdapter.this.f37877a).m42135l6(this.f37914n.getUid());
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:56:0x014c  */
        /* renamed from: s */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void m42881s(UserStatusData userStatusData) {
            boolean z11;
            boolean z12;
            int i11;
            RecordData recordData;
            C6335d.m22919d().mo22909i(OnlineCourseMemberAdapter.this.f37892p, "-----setUserStatusData----");
            this.f37914n = userStatusData;
            boolean z13 = true;
            if (userStatusData.getUid() == C11350s1.m43545A().f38513i) {
                z11 = true;
            } else {
                z11 = false;
            }
            m42875m();
            m42876r(userStatusData);
            this.f37908h.setOnClickListener(this);
            this.f37907g.setOnClickListener(this);
            this.f37910j.setOnClickListener(this);
            this.f37911k.setOnClickListener(this);
            MicStatusView micStatusView = this.f37907g;
            if (!z11 && !C11350s1.m43565m(OnlineCourseMemberAdapter.this.f37882f, userStatusData)) {
                z12 = false;
            } else {
                z12 = true;
            }
            micStatusView.setNomalStaus(z12);
            this.f37907g.setUserId(userStatusData.getUid());
            if (userStatusData.containStatus(1)) {
                this.f37908h.setImageResource(C8207R.mipmap.ic_online_course_no_camera_2);
            } else {
                this.f37908h.setImageResource(C8207R.mipmap.ic_online_course_camera_2);
            }
            if (OnlineCourseMemberAdapter.this.f37888l != 2 && OnlineCourseMemberAdapter.this.f37888l != 1) {
                this.f37907g.setVisibility(0);
                this.f37908h.setVisibility(0);
                this.f37909i.setVisibility(8);
            } else {
                this.f37907g.setVisibility(8);
                this.f37908h.setVisibility(8);
                if (OnlineCourseMemberAdapter.this.f37888l == 1) {
                    this.f37909i.setVisibility(0);
                } else {
                    this.f37909i.setVisibility(8);
                }
            }
            ImageView imageView = this.f37908h;
            if (!z11 && !C11350s1.m43565m(OnlineCourseMemberAdapter.this.f37882f, userStatusData)) {
                z13 = false;
            }
            C6784m.m24770f(imageView, z13);
            this.f37905e.setOnClickListener(this);
            if (userStatusData.containStatus(4) && (OnlineCourseMemberAdapter.this.f37888l == 0 || OnlineCourseMemberAdapter.this.f37888l == 3)) {
                this.f37905e.setImageResource(C8207R.mipmap.ic_lesson_member_screen_share_2);
                this.f37905e.setVisibility(0);
            } else {
                this.f37905e.setVisibility(8);
            }
            MeetingBean meetingBeanM42159o4 = LessonOnlineManager.m41729V3().m42159o4();
            if (meetingBeanM42159o4 != null && (recordData = meetingBeanM42159o4.recordData) != null) {
                int i12 = recordData.recordStatus;
                String str = recordData.recordPuid;
                if (i12 != 0 && TextUtils.equals(str, userStatusData.getPuid())) {
                    this.f37906f.setImageResource(C8207R.drawable.ic_course_member_recording);
                    this.f37906f.setVisibility(0);
                } else {
                    this.f37906f.setVisibility(8);
                    i11 = LessonOnlineManager.m41729V3().f37230a0;
                    String str2 = LessonOnlineManager.m41729V3().f37198K0;
                    if (i11 == 0) {
                        this.f37906f.setVisibility(8);
                    }
                }
            } else {
                i11 = LessonOnlineManager.m41729V3().f37230a0;
                String str22 = LessonOnlineManager.m41729V3().f37198K0;
                if (i11 == 0 && TextUtils.equals(str22, userStatusData.getPuid())) {
                    this.f37906f.setImageResource(C8207R.drawable.ic_course_member_recording);
                    this.f37906f.setVisibility(0);
                } else {
                    this.f37906f.setVisibility(8);
                }
            }
            if (OnlineCourseMemberAdapter.this.f37888l != 0 && OnlineCourseMemberAdapter.this.f37888l != 3) {
                this.f37903c.setBackgroundResource(0);
            } else {
                m42882t();
            }
            this.f37903c.setOnClickListener(new a(userStatusData));
            this.f37901a.setOnClickListener(new b(userStatusData));
        }

        /* renamed from: t */
        public final void m42882t() {
            C6335d.m22919d().mo22905d(OnlineCourseMemberAdapter.this.f37892p, "-----updateAvaterBg()----");
            UserStatusData userStatusData = this.f37914n;
            if (userStatusData != null) {
                userStatusData.getLiveDataStatus().observe((LifecycleOwner) OnlineCourseMemberAdapter.this.f37877a, new c());
            }
        }
    }

    /* renamed from: a0 */
    public final void m42863a0(boolean isDelayRefresh) {
        m42864b0(isDelayRefresh, true);
    }

    /* renamed from: L */
    private boolean m42831L() {
        SwipeRecyclerView2 swipeRecyclerView2 = this.f37878b;
        return swipeRecyclerView2 != null && swipeRecyclerView2.m131444m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d0 */
    public boolean m42832d0() {
        if (this.f37885i == null) {
            this.f37885i = new LessonOnlineManager.C11077x4(null);
        }
        int i11 = 0;
        while (true) {
            int i12 = i11 + 1;
            if (i11 >= 5) {
                return false;
            }
            try {
                Collections.sort(this.f37879c, this.f37885i);
                return true;
            } catch (Exception e11) {
                e11.printStackTrace();
                i11 = i12;
            }
        }
    }

    /* renamed from: p */
    public static /* synthetic */ long m42835p(OnlineCourseMemberAdapter onlineCourseMemberAdapter) {
        long j11 = onlineCourseMemberAdapter.f37887k;
        onlineCourseMemberAdapter.f37887k = 1 + j11;
        return j11;
    }

    /* renamed from: I */
    public final void m42846I() {
        int i11 = 0;
        for (ContactPersonInfo contactPersonInfo : this.f37881e) {
            if (C11350s1.m43545A().m43570I(C26103i.m106649t(contactPersonInfo.getPuid())) == null && !C11350s1.m43545A().m43610t(contactPersonInfo.getPuid())) {
                i11++;
            }
        }
        InterfaceC11193g interfaceC11193g = this.f37889m;
        if (interfaceC11193g != null) {
            interfaceC11193g.mo41639G4(i11);
        }
    }

    /* renamed from: J */
    public void m42847J(String kw2, List<UserStatusData> mStatusDatas) {
        if (mStatusDatas == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(mStatusDatas);
        if (!arrayList2.isEmpty()) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                UserStatusData userStatusData = (UserStatusData) it.next();
                if (userStatusData.getLessonMember() != null) {
                    String username = userStatusData.getLessonMember().getUsername();
                    if (!TextUtils.isEmpty(kw2) && username.contains(kw2)) {
                        arrayList.add(userStatusData);
                    }
                }
            }
        }
        if (TextUtils.isEmpty(kw2) || !arrayList.isEmpty()) {
            InterfaceC11194h interfaceC11194h = this.f37886j;
            if (interfaceC11194h != null) {
                interfaceC11194h.mo41660s1(false);
            }
        } else {
            InterfaceC11194h interfaceC11194h2 = this.f37886j;
            if (interfaceC11194h2 != null) {
                interfaceC11194h2.mo41660s1(true);
            }
        }
        this.f37879c.clear();
        this.f37880d.clear();
        this.f37880d.addAll(arrayList);
        this.f37879c.addAll(this.f37880d);
        m42832d0();
        this.f37891o.removeMessages(1008);
        this.f37887k = -1L;
        notifyDataSetChanged();
    }

    /* renamed from: K */
    public UserStatusData m42848K(int position) {
        List<UserStatusData> list = this.f37879c;
        if (list == null) {
            return null;
        }
        return list.get(position);
    }

    /* renamed from: M */
    public final boolean m42849M(String puid) {
        List<String> list = this.f37890n;
        return list != null && list.contains(puid);
    }

    /* renamed from: N */
    public void m42850N(@NonNull ViewOnClickListenerC11195i holder, int position) {
        holder.m42881s(this.f37879c.get(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: O, reason: merged with bridge method [inline-methods] */
    public ViewOnClickListenerC11195i onCreateViewHolder(ViewGroup parent, int viewType) {
        return new ViewOnClickListenerC11195i(LayoutInflater.from(this.f37877a).inflate(C8207R.layout.fragment_lesson_member_item, (ViewGroup) null));
    }

    /* renamed from: P */
    public void m42852P() {
        Handler handler = this.f37891o;
        if (handler != null) {
            handler.removeMessages(1008);
        }
    }

    /* renamed from: T */
    public void m42856T(List<ContactPersonInfo> contactPersonInfos) {
        this.f37881e = contactPersonInfos;
        int i11 = this.f37888l;
        if (i11 == 2) {
            m42853Q(false);
            return;
        }
        if (i11 == 1) {
            m42863a0(false);
        } else if (i11 == 3) {
            m42854R(false);
        } else {
            m42846I();
        }
    }

    /* renamed from: U */
    public void m42857U(String kw2) {
        this.f37884h = kw2;
        if (this.f37883g.booleanValue()) {
            int i11 = this.f37888l;
            if (i11 == 2) {
                m42853Q(false);
                return;
            }
            if (i11 == 1) {
                m42863a0(false);
            } else if (i11 == 3) {
                m42854R(false);
            } else {
                m42847J(kw2, C11350s1.m43545A().m43573L());
            }
        }
    }

    /* renamed from: V */
    public void m42858V(int tab) {
        this.f37888l = tab;
        if (tab == 2) {
            m42853Q(false);
            return;
        }
        if (tab == 1) {
            m42863a0(false);
        } else if (tab == 3) {
            m42854R(false);
        } else {
            m42855S();
        }
    }

    /* renamed from: W */
    public void m42859W(InterfaceC11193g onMemberCountListener) {
        this.f37889m = onMemberCountListener;
    }

    /* renamed from: X */
    public void m42860X(InterfaceC11194h onSearchListener) {
        this.f37886j = onSearchListener;
    }

    /* renamed from: Z */
    public void m42862Z(List<String> speekPuids) {
        this.f37890n = speekPuids;
    }

    /* renamed from: e0 */
    public void m42866e0() {
        Handler handler = this.f37891o;
        if (handler == null) {
            return;
        }
        handler.removeMessages(1009);
        this.f37891o.sendEmptyMessageDelayed(1009, 500L);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<UserStatusData> list = this.f37879c;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OnlineCourseMemberAdapter(Context context, SwipeRecyclerView2 swipeRecyclerView) {
        this.f37877a = context;
        this.f37878b = swipeRecyclerView;
        C11350s1.m43545A().m43616w().observe((LifecycleOwner) context, new C11192f());
    }

    /* renamed from: Q */
    public final void m42853Q(boolean isDelayRefresh) {
        if (m42831L()) {
            return;
        }
        this.f37879c.clear();
        notifyDataSetChanged();
        C40496a.m164886b().mo31222a(new C11191e()).mo31204a((LifecycleOwner) this.f37877a, new C11190d(isDelayRefresh));
    }

    /* renamed from: R */
    public final void m42854R(boolean isDelayRefresh) {
        if (m42831L()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (UserStatusData userStatusData : new ArrayList(C11350s1.m43545A().m43573L())) {
            if (userStatusData.getRole() == MeetRole.SPECTATOR) {
                arrayList.add(userStatusData);
            }
        }
        if (this.f37883g.booleanValue()) {
            m42847J(this.f37884h, arrayList);
            return;
        }
        this.f37879c.clear();
        this.f37880d.clear();
        this.f37880d.addAll(arrayList);
        this.f37879c.addAll(this.f37880d);
        m42832d0();
        InterfaceC11193g interfaceC11193g = this.f37889m;
        if (interfaceC11193g != null) {
            interfaceC11193g.mo41656g6(this.f37879c.size());
        }
        InterfaceC11194h interfaceC11194h = this.f37886j;
        if (interfaceC11194h != null) {
            interfaceC11194h.mo41660s1(false);
        }
        if (isDelayRefresh) {
            notifyDataSetChanged();
            return;
        }
        this.f37891o.removeMessages(1008);
        this.f37887k = -1L;
        notifyDataSetChanged();
    }

    /* renamed from: S */
    public final void m42855S() {
        if (!m42831L()) {
            ArrayList arrayList = new ArrayList();
            for (UserStatusData userStatusData : new ArrayList(C11350s1.m43545A().m43573L())) {
                if (userStatusData.getRole() != MeetRole.SPECTATOR) {
                    arrayList.add(userStatusData);
                }
            }
            if (this.f37883g.booleanValue()) {
                m42847J(this.f37884h, arrayList);
                return;
            }
            this.f37879c.clear();
            this.f37880d.clear();
            this.f37880d.addAll(arrayList);
            this.f37879c.addAll(this.f37880d);
            m42846I();
            if (!m42832d0()) {
                return;
            }
            InterfaceC11194h interfaceC11194h = this.f37886j;
            if (interfaceC11194h != null) {
                interfaceC11194h.mo41660s1(false);
            }
            this.f37891o.removeMessages(1008);
            this.f37887k = -1L;
            notifyDataSetChanged();
        }
    }

    /* renamed from: Y */
    public void m42861Y(Boolean searchMode) {
        C6335d.m22919d().mo22909i(this.f37892p, "-----setSearchMode----");
        this.f37883g = searchMode;
        if (searchMode.booleanValue()) {
            this.f37879c.clear();
            this.f37880d.clear();
            this.f37891o.removeMessages(1008);
            this.f37887k = -1L;
            notifyDataSetChanged();
            return;
        }
        this.f37884h = "";
        int i11 = this.f37888l;
        if (i11 == 2) {
            m42853Q(false);
            return;
        }
        if (i11 == 1) {
            m42863a0(false);
        } else if (i11 == 3) {
            m42854R(false);
        } else {
            m42855S();
        }
    }

    /* renamed from: b0 */
    public void m42864b0(boolean isDelayRefresh, boolean clear) {
        InterfaceC40497b interfaceC40497bM31223b;
        if (m42831L()) {
            return;
        }
        if (clear) {
            this.f37879c.clear();
            notifyDataSetChanged();
            interfaceC40497bM31223b = C40496a.m164886b().mo31222a(this.f37893q);
        } else {
            C6335d.m22919d().m23008u().mo22909i(this.f37892p, "fxa setWaitingMembers by executors");
            interfaceC40497bM31223b = C40496a.m164885a().m31223b(this.f37893q, new ThreadPoolExecutor(2, 2, 120L, TimeUnit.SECONDS, new LinkedBlockingQueue()));
        }
        interfaceC40497bM31223b.mo31204a((LifecycleOwner) this.f37877a, new C11188b(isDelayRefresh));
    }

    /* renamed from: c0 */
    public void m42865c0() {
        if (!m42831L() && this.f37888l != 1) {
            m42832d0();
            notifyDataSetChanged();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        m42850N((ViewOnClickListenerC11195i) holder, position);
    }
}
